package dev.wildbonds.persistence;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.wildbonds.network.Whistle.*;
import java.util.*;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.fabricmc.fabric.api.event.lifecycle.v1.*;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.entity.*;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import static dev.wildbonds.persistence.AttachmentStorage.RECORD;
import static dev.wildbonds.network.Whistle.PAGE_SIZE;

/** Ordens individuais persistentes. O servidor resolve dono, mira, alcance e navegação. */
public final class CompanionOrders {
    private CompanionOrders() {}
    enum Mode { FREE, CALL, STAY, FOLLOW, GUARD, HOME, PATROL }
    private record Order(UUID owner, Mode mode, Optional<GlobalPos> home) {
        static final Codec<Order> CODEC = RecordCodecBuilder.create(i -> i.group(
            BondRecord.ID.fieldOf("owner").forGetter(Order::owner),
            Codec.STRING.xmap(Mode::valueOf, Mode::name).fieldOf("mode").forGetter(Order::mode),
            GlobalPos.CODEC.optionalFieldOf("home").forGetter(Order::home)
        ).apply(i, Order::new));
    }
    private static final AttachmentType<Order> ORDER = AttachmentRegistry.createPersistent(
        Identifier.of("wildbonds","order"), Order.CODEC);
    private static final AttachmentType<Movement> MOVEMENT = AttachmentRegistry.create(
        Identifier.of("wildbonds","order_motion"));
    private static final AttachmentType<Long> LAST = AttachmentRegistry.create(
        Identifier.of("wildbonds","last_order"));
    private static final Map<ServerWorld, Set<MobEntity>> nativePets = new IdentityHashMap<>();
    private static final Map<ServerWorld, Set<MobEntity>> pursuing = new IdentityHashMap<>();
    private static final AttachmentType<Long> INSPECTED = AttachmentRegistry.create(
        Identifier.of("wildbonds","order_preview_time"));
    // Apenas a busca espacial é compartilhada. Cada guarda ainda avalia
    // relações, alvo atual, distância e permissões de ataque por conta própria.
    private record Nearby(ServerWorld world,long tick,Box area,List<HostileEntity> candidates) {}
    private static final Map<ServerPlayerEntity,Nearby> scans=new IdentityHashMap<>();
    private static final int RANGE = 15 * 16;

    // Só o estágio visual chega ao cliente. O dono, a ordem e os temporizadores ficam no servidor.
    public static final int NONE=0, AWAKE=1, SETTLE=2, REST=3, ALERT=4;
    private static final AttachmentType<Integer> POSTURE=AttachmentRegistry.<Integer>builder()
        .syncWith(PacketCodecs.VAR_INT,AttachmentSyncPredicate.all())
        .buildAndRegister(Identifier.of("wildbonds","companion_posture"));
    private static final AttachmentType<Long> STILL=AttachmentRegistry.create(
        Identifier.of("wildbonds","still_since"));

    // Um carimbo por golpe, inclusive para bichos que só empurram ao fazer guarda.
    private static final AttachmentType<Long> STRIKE=AttachmentRegistry.<Long>builder()
        .syncWith(PacketCodecs.VAR_LONG,AttachmentSyncPredicate.all())
        .buildAndRegister(Identifier.of("wildbonds","companion_strike"));

    public static long lastStrike(MobEntity m) { return m.getAttachedOrElse(STRIKE,-1L); }

    static void strike(MobEntity m) {
        if (posture(m)==NONE || m.isBaby() || Family.young(m)) return;
        long tick=m.getWorld().getTime();
        if (lastStrike(m)==tick) return;
        interruptRest(m);
        m.setAttached(STRIKE,tick);
    }

    private static void melee(DamageSource hit) {
        if (hit.getSource() instanceof MobEntity m && hit.getAttacker()==m
                && (hit.isOf(DamageTypes.MOB_ATTACK) || hit.isOf(DamageTypes.MOB_ATTACK_NO_AGGRO)
                    || hit.isOf(DamageTypes.STING))) strike(m);
    }

    // O cliente só reconhece a oferta para animar o focinho. A interação continua no servidor.
    public static boolean recognizes(MobEntity m,net.minecraft.item.ItemStack item) {
        return !item.isEmpty() && (Approach.isGift(Bonds.species(m),item)
            || m instanceof AnimalEntity animal && animal.isBreedingItem(item));
    }

    public static int posture(MobEntity m) {
        int state=m.getAttachedOrElse(POSTURE,NONE);
        return state>=INVITED?AWAKE:state==PURSUIT?ALERT:state;
    }

    // Etapas transitórias, pelo mesmo canal de postura. Nenhuma ordem nova é gravada no animal.
    public static final int INVITED=6, APPROACH=7, LEAD=8, ANSWER=9, SETTLED=10;
    public static int courtship(MobEntity m) {
        int state=m.getAttachedOrElse(POSTURE,NONE);
        return state>=INVITED?state:0;
    }

    static void courtship(MobEntity m,int stage) {
        int previous=courtship(m);
        if (previous==stage) return;
        if (previous==0) {
            interruptRest(m);
            reset(m);
        } else if (stage==0 && !m.isRemoved()) {
            m.getNavigation().stop();
            m.stopMovement();
            m.setJumping(false);
        }
        m.setAttached(POSTURE,stage==0?AWAKE:stage);
    }

    public static boolean guidePair(MobEntity m) {
        return Breeding.guide(m);
    }

    // Preserva a semântica pública de ALERT. A apresentação diferencia seguir de caçar.
    private static final int PURSUIT=5;
    public static boolean chasing(MobEntity m) {
        return m.getAttachedOrElse(POSTURE,NONE)==PURSUIT;
    }

    // O apoio de repouso depende da anatomia. Não imobiliza a criatura.
    public static boolean restSupport(MobEntity m) {
        if (m.isTouchingWater()) return m instanceof DolphinEntity || m instanceof TurtleEntity;
        if (m.isInLava()) return m instanceof StriderEntity;
        if (m instanceof DolphinEntity && !Mutation.walking(m)) return false;
        if (m instanceof BatEntity bat) {
            if (GreatFlightForm.sunning(m)) return false;
            if (bat.isRoosting() || Flight.below(m)) return true;
        }
        return m.isOnGround() || m instanceof AllayEntity || m instanceof GhastEntity || m instanceof PhantomEntity
            || m instanceof ParrotEntity bird && bird.isInSittingPose();
    }

    public static void interruptRest(MobEntity m) {
        if (m.hasAttached(STILL)) m.removeAttached(STILL);
        int before=posture(m);
        if (before==REST || before==SETTLE) m.setAttached(POSTURE,AWAKE);
    }

    // Chamado no mesmo ponto que a condução. Não controla caminhos, colisões nem a pose da IA.
    public static void animate(MobEntity m) {
        CompanionLife.sample(m);
        int before=posture(m);
        if (!m.hasAttached(RECORD) && Bonds.nativeOwner(m)==null && !IronSpider.is(m) && Mutation.of(m)==null) {
            if (before!=NONE) {
                m.removeAttached(POSTURE);
                m.removeAttached(STILL);
            }
            return;
        }
        Order order=m.getAttached(ORDER);
        Mode mode=order==null?Mode.FREE:order.mode;
        boolean stay=mode==Mode.STAY || m instanceof TameableEntity pet && pet.isInSittingPose();
        boolean alert=mode!=Mode.FREE && mode!=Mode.STAY || m.getTarget()!=null
            || m.hurtTime>0 || m.handSwinging || m.isOnFire() || m.isAttacking();
        boolean moving=m.hasPassengers() || m.hasVehicle() || m.isLeashed() || !restSupport(m)
            || Math.abs(m.getY()-m.prevY)>.038 || m.isSleeping()
            || Math.abs(m.getX()-m.prevX)+Math.abs(m.getZ()-m.prevZ)>.012
            || m.getVelocity().horizontalLengthSquared()>.0004
            || (!stay && !m.getNavigation().isIdle());
        int next=alert?ALERT:AWAKE;
        if (moving || alert) {
            if (m.hasAttached(STILL)) m.removeAttached(STILL);
        } else {
            long now=m.getWorld().getTime();
            long since=m.getAttachedOrCreate(STILL,()->now);
            long elapsed=now-since;
            int phase=Math.floorMod(m.getUuid().hashCode(),81);
            if (elapsed>=(stay ? 220 : 640+phase*2)) next=REST;
            else if (elapsed>=(stay ? 60 : 240+phase)) next=SETTLE;
        }
        if(!moving&&m.getTarget()==null&&m.hurtTime==0&&(mode==Mode.STAY||mode==Mode.FREE||mode==Mode.FOLLOW)&&CompanionLife.sleeping(m))next=REST;
        if(next==ALERT){
            var movement=m.getAttached(MOVEMENT);
            if(m.getTarget()!=null || mode==Mode.GUARD && movement!=null &&
                movement.lastTick>=m.getWorld().getTime()-1 && movement.chasing)next=PURSUIT;
        }
        if (m.getAttachedOrElse(POSTURE,NONE)!=next) m.setAttached(POSTURE,next);
    }

    private static final class Movement {
        long repath, stalledSince, retry, attackAfter, scanAfter, lastTick;
        double best = Double.MAX_VALUE;
        HostileEntity threat;
        boolean chasing;
    }

    public static void register() {
        ServerLivingEntityEvents.AFTER_DAMAGE.register((victim,hit,base,damage,blocked)->melee(hit));
        ServerLivingEntityEvents.AFTER_DEATH.register((victim,hit)->melee(hit));
        PayloadTypeRegistry.playC2S().register(Inspect.ID,Inspect.CODEC);
        PayloadTypeRegistry.playS2C().register(Preview.ID,Preview.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(Inspect.ID,(r,ctx)->preview(ctx.player()));
        PayloadTypeRegistry.playC2S().register(Request.ID, Request.CODEC);
        PayloadTypeRegistry.playS2C().register(Roster.ID, Roster.CODEC);
        PayloadTypeRegistry.playS2C().register(Landing.ID, Landing.CODEC);
        PayloadTypeRegistry.playC2S().register(Hidden.ID, Hidden.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(Request.ID, (r, ctx) -> run(ctx.player(), r));
        ServerPlayNetworking.registerGlobalReceiver(Hidden.ID, (r, ctx) -> SafeRecall.confirm(ctx.player(), r.ticket()));
        ServerEntityEvents.ENTITY_LOAD.register((e, w) -> {
            if (e instanceof MobEntity mob && mob.hasAttached(ORDER)) track(w, mob);
            if (e instanceof TameableEntity || e instanceof AbstractHorseEntity)
                nativePets.computeIfAbsent(w, key -> new LinkedHashSet<>()).add((MobEntity)e);
        });
        ServerEntityEvents.ENTITY_UNLOAD.register((e, w) -> {
            var set = nativePets.get(w);
            if (set != null) set.remove(e);
            var moving = pursuing.get(w);
            if (moving != null) moving.remove(e);
        });
        ServerTickEvents.END_WORLD_TICK.register(CompanionOrders::distant);
        ServerTickEvents.END_SERVER_TICK.register(server->scans.clear());
        ServerWorldEvents.UNLOAD.register((server, w) -> {
            nativePets.remove(w);
            pursuing.remove(w);
        });
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> {
            scans.clear();
            nativePets.clear();
            pursuing.clear();
        });
    }

    private static void track(ServerWorld world, MobEntity mob) {
        Order order = mob.getAttached(ORDER);
        if (order != null && followsOwner(order.mode)) {
            pursuing.computeIfAbsent(world, w -> new LinkedHashSet<>()).add(mob);
        } else if (pursuing.containsKey(world)) {
            pursuing.get(world).remove(mob);
        }
    }

    private static boolean followsOwner(Mode mode) {
        return mode == Mode.CALL || mode == Mode.FOLLOW || mode == Mode.GUARD;
    }

    // Uma entidade carregada pode estar fora da distância de simulação. Não force chunks.
    private static void distant(ServerWorld world) {
        long now = world.getTime();
        if (now % 20 != 0) return;
        for (MobEntity mob : pursuing.getOrDefault(world, Set.of())) {
            if (world.shouldTickEntity(mob.getBlockPos()) || !available(mob)) continue;
            Order order = mob.getAttached(ORDER);
            if (order == null) continue;
            ServerPlayerEntity p = world.getServer().getPlayerManager().getPlayer(order.owner);
            if (p == null || !p.isAlive() || p.isSpectator() || !recalling(mob, p)) continue;
            Movement motion = mob.getAttachedOrCreate(MOVEMENT, Movement::new);
            if (motion.lastTick == 0) motion.lastTick = now;
            if (now - motion.lastTick >= 100 && now >= motion.retry) {
                motion.retry = now + 60;
                SafeRecall.offer(p, mob, now);
            }
        }
    }

    static void transfer(MobEntity from, MobEntity to) {
        Order order = from.getAttached(ORDER);
        if (order != null) {
            to.setAttached(ORDER, order);
            if (to.getWorld() instanceof ServerWorld world) track(world, to);
        }
    }

    private static boolean owned(ServerWorld w, MobEntity mob, UUID owner) {
        if (mob.getWorld() != w || !mob.isAlive() || mob.isRemoved()) return false;
        BondRecord record = mob.getAttached(RECORD);
        return record == null ? owner.equals(Bonds.nativeOwner(mob))
            : owner.equals(record.ownerId()) && Bonds.consistent(w, mob, record);
    }

    static boolean available(MobEntity mob) {
        return mob.isAlive() && !mob.hasPassengers() && !mob.hasVehicle()
            && !mob.isLeashed() && !mob.isAiDisabled();
    }

    static boolean aquatic(MobEntity mob) {
        return Lineages.aquaticParent(mob) || mob instanceof WaterCreatureEntity || mob instanceof TurtleEntity || mob instanceof GuardianEntity;
    }

    private static boolean canCome(MobEntity m, PlayerEntity player) {
        return !aquatic(m) || player.isTouchingWater() && !player.isInLava();
    }

    private static List<MobEntity> loaded(ServerWorld world, UUID owner) {
        List<MobEntity> result = new ArrayList<>();
        for (var entry : WorldBondIndex.of(world).owned(owner)) {
            if (world.getEntity(entry.entity()) instanceof MobEntity m && owned(world, m, owner)) result.add(m);
        }
        for (var m : nativePets.getOrDefault(world, Set.of())) {
            if (!m.hasAttached(RECORD) && owned(world, m, owner)) result.add(m);
        }
        return result;
    }

    static MobEntity aimed(ServerPlayerEntity p) {
        var target=visibleTarget(p);
        return target!=null && owned(p.getServerWorld(),target,p.getUuid()) ? target : null;
    }

    static MobEntity visibleTarget(ServerPlayerEntity p) {
        Vec3d start = p.getEyePos(), step = p.getRotationVec(1).multiply(32);
        Vec3d end = p.raycast(32, 1, false).getPos();
        var hit = ProjectileUtil.raycast(p, start, end, p.getBoundingBox().stretch(step).expand(1),
            e -> e.isAlive() && e.canHit() && !e.isSpectator(), start.squaredDistanceTo(end));
        if (hit != null && hit.getEntity() instanceof MobEntity m
                && p.canSee(m)) return m;
        return null;
    }

    static void message(ServerPlayerEntity player, String key, Object... args) {
        player.sendMessage(Text.translatable("wildbonds.orders." + key, args), true);
    }

    private static void preview(ServerPlayerEntity p) {
        if (!p.isAlive() || p.isSpectator()) return;
        long now=p.getServerWorld().getTime(), last=p.getAttachedOrElse(INSPECTED,-10L);
        if (now>=last && now-last<5) return;
        p.setAttached(INSPECTED,now);
        int call=0,follow=0,stay=0,home=-2;
        for (var m:loaded(p.getServerWorld(),p.getUuid())) if (available(m)) {
            stay++;
            if (canCome(m,p)) {
                follow++;
                if (m.squaredDistanceTo(p)<=RANGE*RANGE) call++;
            }
        }
        var target=aimed(p);
        if (target!=null) {
            var order=target.getAttached(ORDER);
            var pos=order==null || !order.owner.equals(p.getUuid()) ? null : order.home.orElse(null);
            home=pos==null ? -1 : !pos.dimension().equals(p.getWorld().getRegistryKey()) ? -3
                : (int)Math.round(p.getPos().distanceTo(Vec3d.ofBottomCenter(pos.pos())));
        }
        ServerPlayNetworking.send(p,new Preview(call,follow,stay,home));
    }

    private static void run(ServerPlayerEntity player, Request request) {
        if (!player.isAlive() || player.isSpectator()) return;
        ServerWorld world = player.getServerWorld();
        long now = world.getTime();
        long last = player.getAttachedOrElse(LAST, -20L);
        if (now >= last && now - last < 3) return;
        player.setAttached(LAST, now);
        Action action = request.action();
        if (action == Action.LIST) {
            roster(player, request.page());
            return;
        }
        Mode mode = switch (action) {
            case CALL, CALL_ALL -> Mode.CALL;
            case STAY, STAY_ALL -> Mode.STAY;
            case FOLLOW, FOLLOW_ALL -> Mode.FOLLOW;
            case GUARD -> Mode.GUARD;
            case HOME -> Mode.HOME;
            case FREE, SET_HOME -> Mode.FREE;
            default -> throw new IllegalStateException();
        };
        List<MobEntity> targets;
        if (action == Action.CALL || action == Action.STAY || action == Action.CALL_ALL
                || action == Action.FOLLOW_ALL || action == Action.STAY_ALL) {
            targets = loaded(world, player.getUuid());
            targets.removeIf(m -> !available(m) || mode != Mode.STAY && !canCome(m, player)
                || (mode == Mode.CALL || action == Action.STAY) && m.squaredDistanceTo(player) > RANGE * RANGE);
            if (action == Action.CALL || action == Action.STAY) {
                targets.sort(Comparator.comparingDouble(m -> m.squaredDistanceTo(player)));
                if (!targets.isEmpty()) targets = targets.subList(0, 1);
            }
        } else {
            MobEntity mob = aimed(player);
            if (mob == null) { message(player, "aim"); return; }
            if (!available(mob)) { message(player, "busy"); return; }
            if ((mode == Mode.FOLLOW || mode == Mode.GUARD) && !canCome(mob, player)) {
                message(player, "water"); return;
            }
            Order old = mob.getAttached(ORDER);
            if (action == Action.SET_HOME) {
                Mode current = old == null || !old.owner.equals(player.getUuid()) ? Mode.FREE : old.mode;
                var home = Optional.of(GlobalPos.create(world.getRegistryKey(), mob.getBlockPos()));
                if (current == Mode.HOME) assign(mob, new Order(player.getUuid(), Mode.STAY, home));
                else mob.setAttached(ORDER, new Order(player.getUuid(), current, home));
                message(player,"saved",mob.getName(),mob.getBlockPos().toShortString());
                return;
            }
            if (mode == Mode.HOME && (old == null || !old.owner.equals(player.getUuid()) || old.home.isEmpty())) {
                message(player, "no_home"); return;
            }
            if (mode == Mode.HOME && !old.home.get().dimension().equals(world.getRegistryKey())) {
                message(player, "other_world"); return;
            }
            targets = List.of(mob);
        }
        if (targets.isEmpty()) { message(player, "none"); return; }
        for (MobEntity mob : targets) {
            Order old = mob.getAttached(ORDER);
            Optional<GlobalPos> home = old != null && old.owner.equals(player.getUuid()) ? old.home : Optional.empty();
            assign(mob, new Order(player.getUuid(), mode, home));
        }
        message(player, "sent", Text.translatable(action.key()), targets.size());
    }

    static void release(MobEntity m,ServerPlayerEntity p){
        var old=m.getAttached(ORDER);
        assign(m,new Order(p.getUuid(),Mode.FREE,old==null?Optional.empty():old.home));
    }
    static boolean free(MobEntity m){
        var o=m.getAttached(ORDER);
        return o==null||o.mode==Mode.FREE;
    }

    static int route(ServerPlayerEntity p,String action){
        if(!p.isAlive()||p.isSpectator()||!Bonds.rules.enabled())return 0;
        var m=aimed(p);
        if(m==null||!m.hasAttached(RECORD)||!available(m)||Family.hold(m)||courtship(m)!=0||Family.young(m)){
            message(p,"aim");return 0;
        }
        var d=CompanionLife.memory(m);
        String world=p.getWorld().getRegistryKey().getValue().toString();
        var points=d.getLongArray("route");
        var old=m.getAttached(ORDER);
        var home=old!=null&&old.owner.equals(p.getUuid())?old.home:Optional.<GlobalPos>empty();
        String result;
        if(action.equals("limpar_rota")){
            d.remove("route");d.remove("routeDim");d.remove("routeOwner");d.remove("point");
            if(old!=null&&old.mode==Mode.PATROL)assign(m,new Order(p.getUuid(),Mode.FREE,home));
            result="Rota apagada.";
        }else if(points.length>0&&(!world.equals(d.getString("routeDim"))||!p.getUuidAsString().equals(d.getString("routeOwner")))){
            result="Limpe a rota anterior antes de iniciar outra.";
        }else if(action.equals("ponto")){
            var pos=m.getBlockPos();
            if(points.length>=8)result="Limite de oito pontos.";
            else if(points.length>0&&!BlockPos.fromLong(points[points.length-1]).isWithinDistance(pos,32))result="Marque o próximo ponto a até 32 blocos.";
            else if(Arrays.stream(points).anyMatch(v->BlockPos.fromLong(v).isWithinDistance(pos,3)))result="Separe os pontos por três blocos ou mais.";
            else{
                points=Arrays.copyOf(points,points.length+1);
                points[points.length-1]=pos.asLong();
                d.putLongArray("route",points);d.putString("routeDim",world);d.putString("routeOwner",p.getUuidAsString());
                result="Ponto "+points.length+"/8 • "+pos.toShortString();
            }
        }else if(points.length<2)result="Marque pelo menos dois pontos na posição do animal.";
        else{
            d.putInt("point",0);
            m.getAttachedOrCreate(CompanionLife.MOOD,CompanionLife.Mood::new).routeTimeout=0;
            assign(m,new Order(p.getUuid(),Mode.PATROL,home));
            result="Patrulhando • "+points.length+" pontos.";
        }
        p.sendMessage(Text.literal(result),true);
        return 1;
    }

    private static boolean protect(ServerWorld w,MobEntity m,Order order){
        boolean patrol=order!=null&&order.mode==Mode.PATROL;
        boolean border=order!=null&&order.home.isPresent()&&order.home.get().dimension().equals(w.getRegistryKey());
        var s=patrol?m.getAttachedOrCreate(CompanionLife.MOOD,CompanionLife.Mood::new):m.getAttached(CompanionLife.MOOD);
        long now=w.getTime();
        if(s==null||(!patrol&&!border&&s.until<=now)||!Bonds.rules.enabled()||!available(m)||Family.hold(m)
            ||Family.young(m)||courtship(m)>0||m instanceof DolphinEntity&&m.getAir()<1200)return false;
        var r=m.getAttached(RECORD);
        if(r==null||!Bonds.consistent(w,m,r))return false;
        var owner=w.getServer().getPlayerManager().getPlayer(r.ownerId());
        if(border&&!order.owner.equals(r.ownerId()))border=false;
        if((border||patrol)&&now>=s.nextScan&&s.until<=now){
            s.nextScan=now+20;
            var center=patrol?m.getPos():Vec3d.ofBottomCenter(order.home.get().pos());
            if(patrol){
                var points=CompanionLife.memory(m).getLongArray("route");
                double best=Double.MAX_VALUE;
                for(long point:points){
                    var candidate=Vec3d.ofBottomCenter(BlockPos.fromLong(point));
                    if(m.squaredDistanceTo(candidate)<best){center=candidate;best=m.squaredDistanceTo(candidate);}
                }
            }
            int radius=SocialLife.trait(m)==1?10:7;
            if(m.squaredDistanceTo(center)<144){
                var anchor=center;
                var list=w.getEntitiesByClass(HostileEntity.class,m.getBoundingBox().expand(radius),
                    h->h.isAlive()&&!Bonds.blocked(m,h)&&h.squaredDistanceTo(anchor)<radius*radius&&m.canSee(h)
                    &&(owner==null||!h.isTeammate(owner)));
                list.sort(Comparator.comparingDouble(h->h.squaredDistanceTo(m)));
                if(!list.isEmpty()){s.center=center;s.enemy=list.getFirst().getId();s.until=now+60;}
            }
        }
        if(now<s.until&&w.getEntityById(s.enemy) instanceof HostileEntity h&&h.isAlive()&&!Bonds.blocked(m,h)
            &&(owner==null||!h.isTeammate(owner))&&h.squaredDistanceTo(s.center)<121&&m.squaredDistanceTo(h)<256){
            s.nap=0;
            m.getLookControl().lookAt(h,45,40);
            if(m.isInAttackRange(h)&&m.canSee(h)){
                if(now>=s.attackAt){
                    s.attackAt=now+25;
                    if(m.getAttributes().hasAttribute(EntityAttributes.GENERIC_ATTACK_DAMAGE))m.tryAttack(h);
                    else h.takeKnockback(.65,m.getX()-h.getX(),m.getZ()-h.getZ());
                    strike(m);
                }
                m.getLookControl().tick();
                return waitHere(m);
            }
            if(m.age%10==0||m.getNavigation().isIdle()&&m.age%5==0)m.getNavigation().startMovingTo(h,1.2);
            return CompanionLife.move(m);
        }
        if(s.enemy!=-1){s.enemy=-1;s.until=0;m.getNavigation().stop();}
        if(!patrol)return false;
        if(m.age%10==0||s.routeTimeout==0){
            var d=CompanionLife.memory(m);
            long[] points=d.getLongArray("route");
            if(points.length<2||!d.getString("routeDim").equals(w.getRegistryKey().getValue().toString())
                ||!d.getString("routeOwner").equals(r.ownerId().toString())){
                assign(m,new Order(order.owner,Mode.STAY,order.home));return waitHere(m);
            }
            int i=Math.floorMod(d.getInt("point"),points.length);
            if(s.routeTimeout==0)s.routeTimeout=now+400;
            var goal=BlockPos.fromLong(points[i]);
            if(now>=s.routeTimeout||goal.isWithinDistance(m.getPos(),1.6+m.getWidth()*.25)||!w.isChunkLoaded(goal)){
                i=(i+1)%points.length;d.putInt("point",i);s.routeTimeout=now+400;
                goal=BlockPos.fromLong(points[i]);m.getNavigation().stop();
            }
            if(!w.isChunkLoaded(goal))return waitHere(m);
            if(m.getNavigation().isIdle())m.getNavigation().startMovingTo(goal.getX()+.5,goal.getY(),goal.getZ()+.5,.88+SocialLife.energy(m)*.002);
        }
        return CompanionLife.move(m);
    }

    private static final net.minecraft.server.world.ChunkTicketType<Integer> SEARCH=
        net.minecraft.server.world.ChunkTicketType.create("wildbonds_search",Integer::compareTo,400);
    private static final AttachmentType<Long> RESCUE=AttachmentRegistry.create(Identifier.of("wildbonds","rescue"));
    static void rescue(ServerPlayerEntity p,String id){
        if(!Bonds.rules.enabled()||!p.isAlive()||p.isSpectator())return;
        var w=p.getServerWorld();
        long now=w.getTime();
        if(now<p.getAttachedOrElse(RESCUE,0L)){p.sendMessage(Text.literal("Aguarde alguns segundos antes de tentar novamente."),true);return;}
        for(var e:WorldBondIndex.of(w).owned(p.getUuid())){
            if(!e.record().creatureId().toString().equals(id)||e.dead())continue;
            p.setAttached(RESCUE,now+100);
            if(!e.dimension().equals(w.getRegistryKey().getValue().toString())){
                p.sendMessage(Text.literal("Entre na dimensão do animal para resgatá-lo."),true);return;
            }
            var entity=w.getEntity(e.entity());
            if(entity==null){
                var chunk=new ChunkPos(BlockPos.fromLong(e.position()));
                w.getChunkManager().addTicket(SEARCH,chunk,2,p.getId());
                p.sendMessage(Text.literal("Buscando no último local conhecido. Repita o resgate em 5 segundos."),true);return;
            }
            if(!(entity instanceof MobEntity m)||!WorldBondIndex.of(w).matches(m,e.record())||!owned(w,m,p.getUuid())
                ||!available(m)||Family.hold(m)||courtship(m)!=0||m.getTarget()!=null||m.hurtTime>0||m.isOnFire()
                ||m.distanceTo(p)<12||p.hurtTime>0){
                p.sendMessage(Text.literal("Resgate exige um animal livre, longe de combate e a pelo menos 12 blocos."),true);return;
            }
            for(int i=0;i<12;i++)for(int dy:new int[]{0,1,-1,2,-2}){
                var back=Vec3d.fromPolar(0,p.getYaw()).multiply(-1);
                var candidate=p.getPos().add(back.multiply(7+i/4*2)).add(new Vec3d(back.z,0,-back.x).multiply((i%4-1.5)*1.75));
                var feet=Vec3d.ofBottomCenter(BlockPos.ofFloored(candidate).up(dy));
                if(!SafeRecall.safe(p,m,feet))continue;
                var old=m.getAttached(ORDER);
                assign(m,new Order(p.getUuid(),Mode.STAY,old!=null&&old.owner.equals(p.getUuid())?old.home:Optional.empty()));
                m.setVelocity(Vec3d.ZERO);m.fallDistance=0;m.requestTeleport(feet.x,feet.y,feet.z);
                WorldBondIndex.of(w).update(m,e.record(),false);
                p.setAttached(RESCUE,now+1200);
                p.sendMessage(Text.literal("Resgate concluído. Seu animal está atrás de você."),true);return;
            }
            p.sendMessage(Text.literal("Deixe espaço seguro atrás de você, na água para aquáticos."),true);return;
        }
    }

    static int nearby(ServerPlayerEntity p,boolean home){
        if(!p.isAlive()||p.isSpectator()||!Bonds.rules.enabled())return 0;
        var w=p.getServerWorld();
        long now=w.getTime();
        if(now-p.getAttachedOrElse(LAST,-100L)<5)return 0;
        p.setAttached(LAST,now);
        if(home){
            var m=aimed(p);
            if(m==null||!available(m)||Family.hold(m)||courtship(m)!=0){message(p,"aim");return 0;}
            assign(m,new Order(p.getUuid(),Mode.STAY,Optional.of(GlobalPos.create(w.getRegistryKey(),m.getBlockPos()))));
            message(p,"saved",m.getName(),m.getBlockPos().toShortString());
            return 1;
        }
        int count=0;
        for(var m:loaded(w,p.getUuid())){
            if(!available(m)||m.squaredDistanceTo(p)>32*32||!canCome(m,p)||Family.hold(m)||courtship(m)!=0)continue;
            var old=m.getAttached(ORDER);
            assign(m,new Order(p.getUuid(),Mode.CALL,old!=null&&old.owner.equals(p.getUuid())?old.home:Optional.empty()));
            count++;
        }
        p.sendMessage(Text.literal("Chamada em 32 blocos • "+count),true);
        return count;
    }
    private static void reset(MobEntity mob) {
        SafeRecall.cancel(mob);
        mob.removeAttached(MOVEMENT);
        mob.getNavigation().stop();
        mob.stopMovement();
        mob.setJumping(false);
        mob.setTarget(null);
    }

    private static void assign(MobEntity mob, Order order) {
        if(FarmWork.busy(mob)&&!FarmWork.stop(mob,mob.getServer().getPlayerManager().getPlayer(order.owner)))return;
        reset(mob);
        if (order.mode == Mode.FREE && order.home.isEmpty()) mob.removeAttached(ORDER);
        else mob.setAttached(ORDER, order);
        if (mob.getWorld() instanceof ServerWorld world) track(world, mob);
        mob.removeAttached(STILL);
        if (mob instanceof TameableEntity pet) {
            pet.setSitting(order.mode == Mode.STAY);
            pet.setInSittingPose(order.mode == Mode.STAY);
        }
    }

    private static void roster(ServerPlayerEntity p, int page) {
        var world = p.getServerWorld();
        List<Row> rows = new ArrayList<>();
        for (var entry : WorldBondIndex.of(world).owned(p.getUuid())) {
            ServerWorld location = null;
            for (var w : world.getServer().getWorlds()) {
                if (w.getRegistryKey().getValue().toString().equals(entry.dimension())) location = w;
            }
            if (location != null && location.getEntity(entry.entity()) instanceof MobEntity m
                    && owned(location, m, p.getUuid())) {
                rows.add(row(m));
            } else {
                var type = EntityType.get(entry.type()).orElse(null);
                Text name = type == null ? Text.literal(entry.type()) : type.getName();
                if (!entry.name().isEmpty()) name = Text.literal(entry.name());
                rows.add(new Row(name, entry.dimension(), BlockPos.fromLong(entry.position()),
                    entry.health(), entry.max(), Math.min(entry.level(),dev.wildbonds.mount.GroundSeat.MAX_TRAINING), "offline"));
            }
        }
        for (var w : world.getServer().getWorlds()) {
            for (var m : nativePets.getOrDefault(w, Set.of())) {
                if (!m.hasAttached(RECORD) && owned(w, m, p.getUuid())) rows.add(row(m));
            }
        }
        String here=world.getRegistryKey().getValue().toString();
        rows.sort(Comparator.comparingInt((Row row)->row.mode().equals("offline") ? 2 :
            row.dimension().equals(here) ? 0 : 1).thenComparingDouble(row->row.pos().getSquaredDistance(p.getBlockPos())));
        int selected = Math.clamp(page, 0, Math.max(0, (rows.size() - 1) / PAGE_SIZE));
        int start = selected * PAGE_SIZE;
        ServerPlayNetworking.send(p, new Roster(selected, rows.size(),
            rows.subList(start, Math.min(start + PAGE_SIZE, rows.size()))));
    }

    private static Row row(MobEntity m) {
        Order order = m.getAttached(ORDER);
        String mode = order == null ? "free" : order.mode.name().toLowerCase(Locale.ROOT);
        int level = m.hasAttached(RECORD) ? MountCargo.level(m) : 0;
        return new Row(m.getName(), m.getWorld().getRegistryKey().getValue().toString(), m.getBlockPos(),
            m.getHealth(), m.getMaxHealth(), level, mode);
    }

    static double arrivalRange(MobEntity mob) { return 2.6 + mob.getWidth() * .55; }

    static boolean recalling(MobEntity m, ServerPlayerEntity player) {
        Order order = m.getAttached(ORDER);
        return courtship(m)==0 && order != null && order.owner.equals(player.getUuid()) && available(m)
            && !(order.mode==Mode.GUARD && order.home.isPresent() && Mutation.of(m)==Mutation.VIGILIA)
            && owned(player.getServerWorld(), m, player.getUuid()) && canCome(m, player)
            && followsOwner(order.mode) && !(m instanceof TurtleEntity t && (t.hasEgg() || t.isDiggingSand()))
            && !(m instanceof DolphinEntity && m.getAir() < 500);
    }

    public static boolean tick(MobEntity mob) {
        Order order = mob.getAttached(ORDER);
        if(!(mob.getWorld() instanceof ServerWorld world))return false;
        if(order==null||order.mode==Mode.FREE)return (mob.hasAttached(RECORD)&&(protect(world,mob,order)||FarmWork.tick(world,mob)||CompanionLife.idle(world,mob)))||GroundForage.idle(mob);
        if (!available(mob)) {
            if (mob.hasAttached(MOVEMENT)) reset(mob);
            return false;
        }
        if (!owned(world, mob, order.owner)) {
            mob.removeAttached(ORDER);
            track(world, mob);
            reset(mob);
            return false;
        }
        mob.getVisibilityCache().clear();
        if(order.mode==Mode.PATROL)return protect(world,mob,order);
        if (order.mode == Mode.STAY) return waitHere(mob);
        if(order.mode==Mode.GUARD && Mutation.of(mob)==Mutation.VIGILIA && order.home.isPresent()
                && !Family.young(mob)){
            var home=order.home.get();
            if(!home.dimension().equals(world.getRegistryKey())||!world.isChunkLoaded(home.pos()))return waitHere(mob);
            var guard=mob.getAttachedOrCreate(MOVEMENT,Movement::new);
            var center=Vec3d.ofBottomCenter(home.pos());
            long now=world.getTime();
            if((mob.age+mob.getId())%8==0){
                var owner=world.getServer().getPlayerManager().getPlayer(order.owner);
                var target=mob.squaredDistanceTo(center)>18*18?null:
                    world.getEntitiesByClass(HostileEntity.class,new net.minecraft.util.math.Box(center,center).expand(13),
                        h->h.isAlive() && h.squaredDistanceTo(center)<=169 && !Bonds.blocked(mob,h) &&
                        !Bonds.bonded(h) && Bonds.nativeOwner(h)==null && !h.hasVehicle() && !h.hasPassengers()
                        && !mob.isTeammate(h) && (owner==null||!h.isTeammate(owner)) && mob.canSee(h))
                        .stream().min(java.util.Comparator.comparingDouble(h->h.squaredDistanceTo(mob))).orElse(null);
                if(target!=null){
                    mob.getLookControl().lookAt(target,30,30);
                    if(mob.squaredDistanceTo(target)<=9 && now>=guard.attackAfter){
                        guard.attackAfter=now+16;
                        target.damage(mob.getDamageSources().mobAttack(mob),12);
                        target.takeKnockback(.85,mob.getX()-target.getX(),mob.getZ()-target.getZ());
                        strike(mob);
                    }
                    mob.getNavigation().startMovingTo(target,1.26);
                }else if(mob.squaredDistanceTo(center)>4)
                    mob.getNavigation().startMovingTo(center.x,center.y,center.z,1.08);
                else return waitHere(mob);
            }
            mob.getNavigation().tick();
            mob.getMoveControl().tick();
            mob.getLookControl().tick();
            mob.getJumpControl().tick();
            return true;
        }
        if (mob instanceof DolphinEntity && mob.getAir() < 500) return false;
        if (mob instanceof TurtleEntity turtle && (turtle.hasEgg() || turtle.isDiggingSand())) return false;
        ServerPlayerEntity player = world.getServer().getPlayerManager().getPlayer(order.owner);
        boolean goingHome = order.mode == Mode.HOME;
        if (goingHome) {
            if (order.home.isEmpty() || !order.home.get().dimension().equals(world.getRegistryKey()))
                return waitHere(mob);
        } else if (player == null || player.getWorld() != world || !player.isAlive()
                || player.isSpectator() || !canCome(mob, player)) {
            return waitHere(mob);
        }

        Movement motion = mob.getAttachedOrCreate(MOVEMENT, Movement::new);
        long now = world.getTime();
        motion.lastTick = now;
        Vec3d goal = goingHome ? Vec3d.ofBottomCenter(order.home.get().pos()) : player.getPos();
        HostileEntity threat = order.mode == Mode.GUARD ? threat(mob, player, motion, now) : null;
        motion.chasing=threat!=null;
        if (threat != null) {
            SafeRecall.cancel(mob);
            motion.best = Double.MAX_VALUE;
            motion.stalledSince = now;
            goal = threat.getPos();
            if(Mutation.of(mob)==Mutation.NEVASTRO && mob.squaredDistanceTo(threat)>12 &&
                    mob.canSee(threat) && Powers.enemy(player,mob,threat) && now>=motion.attackAfter){
                WinterShot.fireAt(player,mob,threat.getBoundingBox().getCenter());
                motion.attackAfter=now+70;
            }
            if (mob.isInAttackRange(threat) && mob.canSee(threat)) {
                if (now >= motion.attackAfter) {
                    motion.attackAfter = now + 25;
                    if (mob.getAttributes().hasAttribute(EntityAttributes.GENERIC_ATTACK_DAMAGE)) {
                        if (mob.tryAttack(threat)) strike(mob);
                    } else {
                        threat.takeKnockback(.65, mob.getX() - threat.getX(), mob.getZ() - threat.getZ());
                        strike(mob);
                    }
                }
                return waitHere(mob);
            }
        }

        double distance = mob.getPos().distanceTo(goal);
        double stop = goingHome ? 1.65 : arrivalRange(mob);
        if (threat == null && distance <= stop) {
            if (goingHome || order.mode == Mode.CALL) {
                assign(mob, new Order(order.owner, Mode.STAY, order.home));
            } else {
                motion.stalledSince = now;
                motion.best = Double.MAX_VALUE;
            }
            return waitHere(mob);
        }
        if(threat==null && GroundForage.follow(mob,goal))return true;
        if (distance + .65 < motion.best || distance > motion.best + 3) {
            SafeRecall.cancel(mob);
            motion.best = distance;
            motion.stalledSince = now;
        }
        if (now >= motion.repath) {
            motion.repath = now + 12;
            Vec3d target = distance > 14 ? mob.getPos().lerp(goal, 14 / distance) : goal;
            if (world.isChunkLoaded(BlockPos.ofFloored(target)))
                mob.getNavigation().startMovingTo(target.x, target.y, target.z, 1.18);
        }
        if (threat == null && now - motion.stalledSince >= 100 && now >= motion.retry) {
            motion.retry = now + 60;
            motion.best = distance;
            if (!goingHome) SafeRecall.offer(player, mob, now);
            else if (player != null && now - motion.stalledSince < 120) message(player, "home_blocked", mob.getName());
        }
        mob.getNavigation().tick();
        mob.getMoveControl().tick();
        mob.getLookControl().tick();
        mob.getJumpControl().tick();
        if (mob.isTouchingWater() && !aquatic(mob)) mob.setJumping(true);
        return true;
    }

    static boolean canBask(MobEntity m){
        Order order=m.getAttached(ORDER);
        return order==null || order.mode==Mode.FREE || order.mode==Mode.STAY;
    }
    static boolean waitHere(MobEntity mob) {
        GroundForage.settle(mob);
        SafeRecall.cancel(mob);
        if (!mob.getNavigation().isIdle()) mob.getNavigation().stop();
        mob.setForwardSpeed(0);
        mob.setSidewaysSpeed(0);
        mob.setUpwardSpeed(0);
        mob.setJumping(mob.isTouchingWater() && !aquatic(mob));
        if (mob.isTouchingWater() && aquatic(mob)) {
            Vec3d velocity = mob.getVelocity();
            boolean surface = mob instanceof DolphinEntity && mob.getAir() < 1200;
            mob.setVelocity(velocity.x * .6, surface ? .09 : 0, velocity.z * .6);
        }
        return true;
    }

    private static HostileEntity threat(MobEntity mob, ServerPlayerEntity owner, Movement motion, long now) {
        if (now >= motion.scanAfter) {
            motion.scanAfter = now + 10;
            motion.threat=nearestThreat(mob,owner,now);
        }
        return validThreat(mob, owner, motion.threat) ? motion.threat : null;
    }

    static HostileEntity nearestThreat(MobEntity mob,ServerPlayerEntity owner,long now) {
        var w=owner.getServerWorld();
        var area=owner.getBoundingBox().expand(10);
        var scan=scans.get(owner);
        if(scan==null || scan.world!=w || scan.tick!=now || !scan.area.equals(area)) {
            scan=new Nearby(w,now,area,w.getEntitiesByClass(HostileEntity.class,area,h->true));
            scans.put(owner,scan);
        }
        HostileEntity nearest=null;
        double best=Double.POSITIVE_INFINITY;
        for(var h:scan.candidates) {
            double distance=h.squaredDistanceTo(owner);
            if(distance<best && validThreat(mob,owner,h)) {
                best=distance;
                nearest=h;
            }
        }
        return nearest;
    }

    private static boolean validThreat(MobEntity mob, ServerPlayerEntity p, HostileEntity h) {
        return h != null && h.isAlive() && h.getWorld() == p.getWorld() && h != mob
            && h.squaredDistanceTo(p) <= 100 && mob.squaredDistanceTo(p) <= 225
            && !Bonds.blocked(mob, h) && !Bonds.bonded(h) && !h.isTeammate(p)
            && (h.getTarget() == p || p.getAttacker() == h && p.age - p.getLastAttackedTime() < 120);
    }
}
