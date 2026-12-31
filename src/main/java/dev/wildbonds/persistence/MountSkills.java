package dev.wildbonds.persistence;

import dev.wildbonds.mount.*;
import dev.wildbonds.network.MountAction;
import dev.wildbonds.network.MountAction.*;
import dev.wildbonds.network.ImpactFx;
import java.util.*;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.block.*;
import net.minecraft.entity.*;
import net.minecraft.entity.damage.*;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.*;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.particle.*;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.*;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import net.minecraft.world.GameRules;

public final class MountSkills {
    private MountSkills() {}
    private static final AttachmentType<Long> ALERT = transientKey("low_health_warning");
    private static final AttachmentType<Long> LAST = transientKey("action_limit");
    private static AttachmentType<Long> syncedClock(String name){
        return AttachmentRegistry.<Long>builder().syncWith(PacketCodecs.VAR_LONG,AttachmentSyncPredicate.all())
            .buildAndRegister(Identifier.of("wildbonds",name));
    }
    private static final AttachmentType<Long> NEXT=syncedClock("action_ready");
    public static int actionWait(MobEntity m){
        return (int)Math.max(flightWait(m),Math.max(m.getAttachedOrElse(NEXT,0L),m.getAttachedOrElse(OTHER,0L))-m.getWorld().getTime());
    }
    private static final AttachmentType<Long> FLIGHT_READY=AttachmentRegistry.<Long>builder()
        .syncWith(PacketCodecs.VAR_LONG,AttachmentSyncPredicate.all())
        .buildAndRegister(Identifier.of("wildbonds","flight_skill_ready"));

    public static int flightWait(MobEntity m) {
        return (int)Math.max(0,m.getAttachedOrElse(FLIGHT_READY,0L)-m.getWorld().getTime());
    }

    private static final AttachmentType<Long> OTHER = syncedClock("second_ready");
    private static final AttachmentType<Long> WEB = transientKey("webbed");
    private static final AttachmentType<Long> DASH = transientKey("dash");
    private static final AttachmentType<Vec3d> PREVIOUS = transientKey("previous_position");
    private static final AttachmentType<Boolean> AIR = AttachmentRegistry.<Boolean>builder()
        .syncWith(PacketCodecs.BOOL,AttachmentSyncPredicate.all())
        .buildAndRegister(Identifier.of("wildbonds","dolphin_air"));
    private static final AttachmentType<Long> AIR_UNTIL = transientKey("flight_end");
    private static final AttachmentType<Integer> PACE = AttachmentRegistry.<Integer>builder()
        .syncWith(PacketCodecs.VAR_INT,AttachmentSyncPredicate.all())
        .buildAndRegister(Identifier.of("wildbonds","pace"));
    private static <T> AttachmentType<T> transientKey(String name) {
        return AttachmentRegistry.create(Identifier.of("wildbonds",name));
    }

    // Uma única sequência por montaria. Enquanto aguarda o próximo toque, due é o prazo para retomá-la.
    private record Pending(UUID owner,long due,HarvestPlan plan,boolean secondary,boolean animalView,
                           int blow,boolean waiting) {
        boolean sequence() { return blow>0; }
        Pending pause(long now) {
            return new Pending(owner,now+HarvestPose.RESUME_TICKS,plan,secondary,animalView,blow,true);
        }
    }
    private static final AttachmentType<Pending> PENDING=transientKey("harvest_pending");

    private static void clearWork(MobEntity m) {
        var job=m.getAttached(PENDING);
        if (job==null) return;
        m.removeAttached(PENDING);
        if (!job.sequence() || !(m.getWorld() instanceof ServerWorld world)) return;
        if (job.waiting() || job.blow()>1) world.setBlockBreakingInfo(m.getId(),job.plan().crackPos(),-1);
        var p=world.getServer().getPlayerManager().getPlayer(job.owner());
        if (p!=null && p.getVehicle()==m) ServerPlayNetworking.send(p,new Contact(m.getId(),0));
    }

    private static void impact(ServerPlayerEntity p,MobEntity m) {
        var job=m.getAttached(PENDING);
        if (job==null) return;
        long now=m.getWorld().getTime();
        if (!job.owner().equals(p.getUuid()) || !pilot(p,m) || m.isAiDisabled()
                || p.currentScreenHandler!=p.playerScreenHandler || now>job.due()+(job.waiting()?0:1)
                || (job.sequence() && !job.plan().stillAimed(p,m,job.animalView()))) {
            clearWork(m);
            return;
        }
        if (job.waiting() || now<job.due()) return;
        var work=new Harvest(p,m);
        int total=HarvestPose.blows(MountCargo.level(m));
        if (job.sequence() && job.blow()<total) {
            if (work.tap(job.plan(),job.animalView(),job.blow())) {
                m.setAttached(PENDING,job.pause(now));
                m.getWorld().setBlockBreakingInfo(m.getId(),job.plan().crackPos(),(job.blow()*10-1)/total);
                ServerPlayNetworking.send(p,new Contact(m.getId(),job.blow()));
            } else {
                clearWork(m);
                message(p,"interrupted");
            }
            return;
        }
        m.removeAttached(PENDING);
        if (job.sequence()) m.getWorld().setBlockBreakingInfo(m.getId(),job.plan().crackPos(),-1);
        int changed=work.run(job.plan(),job.secondary(),job.animalView());
        if (job.sequence()) ServerPlayNetworking.send(p,new Contact(m.getId(),changed>0 ? total : 0));
        if (changed>0) work.report();
        else message(p,"interrupted");
    }

    static void register() {
        MountCargo.register();
        Powers.register();
        Talents.register();
        HarvestPose.register();
        PayloadTypeRegistry.playC2S().register(MountAction.ID,MountAction.CODEC);
        PayloadTypeRegistry.playS2C().register(Scan.ID,Scan.CODEC);
        PayloadTypeRegistry.playS2C().register(Strike.ID,Strike.CODEC);
        PayloadTypeRegistry.playS2C().register(Contact.ID,Contact.CODEC);
        PayloadTypeRegistry.playS2C().register(Receipt.ID,Receipt.CODEC);
        ServerTickEvents.START_WORLD_TICK.register(w -> {
            for (var player:w.getPlayers()) {
                if (player.getVehicle() instanceof MobEntity m && SharedRide.pilot(m)==player
                        && m.hasAttached(PENDING)) impact(player,m);
            }
        });
        ServerPlayNetworking.registerGlobalReceiver(MountAction.ID,(request,ctx) ->
            use(ctx.player(),request.action(),request.animalView()));
        ServerTickEvents.END_WORLD_TICK.register(w -> {
            for (var player:w.getPlayers()) {
                if (!(player.getVehicle() instanceof MobEntity m) || SharedRide.pilot(m)!=player) continue;
                boolean active=pilot(player,m);
                HarvestPose.pilot(m,active ? player : null);
                if(active && HarvestPose.of(m)!=null) HarvestPose.sync(m,MountCargo.level(m));
                if (active) { passive(player,m); Powers.tick(player,m); }
            }
        });
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((e,src,amount) -> {
            if (src.isOf(DamageTypes.SWEET_BERRY_BUSH) && e instanceof PandaEntity panda && valid(panda)) return false;
            if (!(e instanceof ServerPlayerEntity p) || !(p.getVehicle() instanceof MobEntity m)
                    || !pilot(p,m)) return true;
            if (m instanceof PandaEntity && src.isOf(DamageTypes.SWEET_BERRY_BUSH)) return false;
            if (m instanceof StriderEntity || m instanceof HoglinEntity)
                return !src.isIn(DamageTypeTags.IS_FIRE);
            return true;
        });
    }

    static boolean supported(MobEntity m) {
        return GroundSeat.forType(m.getType())!=null || m instanceof CamelEntity || m instanceof HorseEntity
            || m instanceof PigEntity || m instanceof StriderEntity;
    }
    public static boolean valid(MobEntity m) {
        var r=m.getAttached(AttachmentStorage.RECORD);
        return r!=null && m.isAlive() && m.getWorld() instanceof ServerWorld w && Bonds.consistent(w,m,r);
    }
    static boolean owns(ServerPlayerEntity p,MobEntity m) {
        return p.isAlive() && !p.isSpectator() && p.getWorld()==m.getWorld() && valid(m)
            && p.getUuid().equals(m.getAttachedOrThrow(AttachmentStorage.RECORD).ownerId());
    }
    static boolean pilot(ServerPlayerEntity p,MobEntity m) {
        return !Family.young(m) && SharedRide.pilot(m)==p && owns(p,m) && (GroundSeat.forType(m.getType())!=null
            ? GroundMounts.saddled(m) : m instanceof Saddleable s && s.isSaddled());
    }
    static void message(ServerPlayerEntity p,String key,Object... args) {
        p.sendMessage(Text.translatable("wildbonds.skill."+key,args),true);
    }

    private static void use(ServerPlayerEntity p,Kind action,boolean animalView) {
        if (!p.isAlive() || p.isSpectator() || p.currentScreenHandler!=p.playerScreenHandler) return;
        long now=p.getWorld().getTime();
        if (action!=Kind.RELEASE && action!=Kind.PUNCH_RELEASE) {
            if (now<p.getAttachedOrElse(LAST,0L)) return;
            p.setAttached(LAST,now+2);
        }
        MobEntity m=p.getVehicle() instanceof MobEntity ridden ? ridden : null;
        if (m!=null && FerrabrasCabin.linking(m)) return;
        if (action==Kind.BAG) {
            if (m==null) m=CompanionOrders.aimed(p);
            if (m==null || !owns(p,m) || m.squaredDistanceTo(p)>64) { message(p,"near"); return; }
            MountCargo.of(m).open(p,m);
            return;
        }
        if (m==null || !pilot(p,m) || m.isAiDisabled() || !supported(m)) { message(p,"ride"); return; }
        if (action==Kind.TALENT) { Talents.use(p,m); return; }
        if (Powers.input(p,m,action)) {
            if (Powers.overload(m) || Mutation.of(m)==Mutation.COLOSSO && Powers.remaining(m)>0) clearWork(m);
            return;
        }
        var pose=HarvestPose.of(m);
        boolean heavy=pose!=null && pose.heavy();
        boolean repeat=action==Kind.REPEAT || action==Kind.REPEAT_SECOND;
        boolean second=action==Kind.SECOND || action==Kind.REPEAT_SECOND;
        var previous=m.getAttached(PENDING);
        if ((repeat && pose==null) || (previous!=null && !previous.waiting())) return;
        // R e Alt + R compartilham o intervalo para que alternar a tecla não acelere as batidas.
        boolean flier=GroundSeat.forType(m.getType())==GroundSeat.AIR;
        var timer=flier ? FLIGHT_READY : second && !heavy ? OTHER : NEXT;
        long left=m.getAttachedOrElse(timer,0L)-now;
        if (left>0) { if (!repeat && !heavy) message(p,"wait",(left+19)/20); return; }
        int lv=MountCargo.level(m);
        String kind=Bonds.species(m);
        if (second && !Set.of("spider","pig","dolphin","ravager","iron_golem").contains(kind)) {
            message(p,"no_second"); return;
        }
        if(flier) {
            if(action!=Kind.MAIN) return;
            boolean used=FlightSkills.use(p,m,kind,lv);
            m.setAttached(timer,now+(used?MountBenefits.cooldown(kind,lv):10));
            return;
        }
        int delay=10;
        switch(kind) {
            case "sniffer" -> {
                Scent.sniff(p,(SnifferEntity)m);
                delay=500-40*lv;
            }
            case "spider" -> {
                if (second) {
                    if (!line(p,m)) return;
                    delay=6;
                } else {
                    if (!attack(p,m,lv)) return;
                    delay=MountBenefits.webDelay(lv);
                }
            }
            case "goat","polar_bear" -> {
                if (!attack(p,m,lv)) return;
                delay=m instanceof GoatEntity?MountBenefits.headbuttDelay(lv):MountBenefits.clawDelay(lv);
            }
            case "sheep" -> {
                var sheep=(SheepEntity)m;
                if (!sheep.isShearable()) { message(p,"wool"); return; }
                sheep.sheared(SoundCategory.PLAYERS);
                delay=20;
            }
            case "dolphin" -> {
                if (!m.isTouchingWater()) { message(p,"water"); return; }
                if (second) {
                    if (m.getFluidHeight(net.minecraft.registry.tag.FluidTags.WATER) > m.getHeight()+.01
                        || !p.getServerWorld().getFluidState(m.getBlockPos().up()).isEmpty()) {
                        message(p,"surface"); return;
                    }
                    var forward=Vec3d.fromPolar(0,p.getYaw()).multiply(.46+.045*lv);
                    var jump=RidingSpace.clip(m,p,GroundSeat.DOLPHIN,forward.add(0,.52+.055*lv,0));
                    if (jump.y<.3) { message(p,"space"); return; }
                    m.setVelocity(jump);
                    m.velocityDirty=true;
                    m.setAttached(AIR,true);
                    m.setAttached(AIR_UNTIL,now+32);
                } else m.setAttached(DASH,now+14+2*lv);
                ImpactFx.at(m,ImpactFx.Kind.SURF,m.getEyePos(),1.1,second?10:14+2*lv);
                m.playSound(SoundEvents.ENTITY_DOLPHIN_JUMP,1,1);
                delay=120-6*lv;
            }
            case "turtle","horse","strider" -> {
                int ticks=20*(2+lv/2);
                var effect=switch(kind){
                    case "horse" -> StatusEffects.SPEED;
                    case "turtle" -> StatusEffects.RESISTANCE;
                    default -> StatusEffects.FIRE_RESISTANCE;
                };
                if(kind.equals("strider")) ticks+=60;
                m.addStatusEffect(new StatusEffectInstance(effect,ticks,0,false,false,true));
                p.addStatusEffect(new StatusEffectInstance(effect,ticks,0,false,false,true));
                if(kind.equals("strider")) { p.extinguish(); m.extinguish(); }
                delay=20*(24-lv);
                p.sendMessage(Text.literal(switch(kind){
                    case "horse" -> "Arrancada";
                    case "turtle" -> "Defesa de casco";
                    default -> "Travessia segura";
                }).append(" • "+ticks/20+" s"),true);
            }
            default -> {
                Harvest work=new Harvest(p,m);
                boolean eyes=animalView && pose!=null;
                boolean resume=previous!=null && previous.sequence() && previous.owner().equals(p.getUuid())
                    && previous.secondary()==second && previous.animalView()==eyes
                    && now<=previous.due() && previous.plan().stillAimed(p,m,eyes);
                if (previous!=null && !resume) clearWork(m);
                // Segurar Alt + R só completa a área ou árvore já escolhida.
                if (action==Kind.REPEAT_SECOND && !resume) return;
                var plan=resume ? previous.plan() : work.plan(second,eyes);
                if (plan==null) {
                    if (!repeat) message(p,second && m instanceof RavagerEntity ? "tree" : "miss."+kind);
                    return;
                }
                boolean breaking=pose!=null && plan.breaksBlocks();
                delay=breaking ? (heavy ? HarvestPose.INTERVAL : HarvestPose.LIGHT_INTERVAL) : switch(kind){
                    case "panda" -> 42-3*lv;
                    case "cow","mooshroom" -> 220-12*lv;
                    default -> 52-3*lv;
                };
                if (pose!=null) {
                    int windup=heavy ? HarvestPose.WINDUP : 3;
                    int blow=resume ? previous.blow()+1 : breaking ? 1 : 0;
                    m.setAttached(PENDING,new Pending(p.getUuid(),now+windup,plan,second,eyes,blow,false));
                    var hit=new Strike(m.getId(),plan.point(),windup,delay,second);
                    ServerPlayNetworking.send(p,hit);
                    for (var observer:PlayerLookup.tracking(m))
                        if (observer!=p) ServerPlayNetworking.send(observer,hit);
                } else {
                    int count=work.run(plan,second,eyes);
                    if (count==0) { message(p,"miss."+kind); return; }
                    message(p,"collect",count);
                }
            }
        }
        m.setAttached(timer,now+delay);
        if (HarvestPose.of(m)==null) p.getServerWorld().spawnParticles(ParticleTypes.SWEEP_ATTACK,m.getX(),m.getEyeY(),m.getZ(),1,0,0,0,0);
    }

    private static boolean attack(ServerPlayerEntity p,MobEntity m,int lv) {
        double reach=m instanceof SpiderEntity?12+lv*2:5+BondGrowth.extraReach(m);
        Vec3d eye=p.getEyePos(), end=p.raycast(reach,1,false).getPos();
        var hit=ProjectileUtil.raycast(p,eye,end,new Box(eye,end).expand(1),
            e -> e instanceof MobEntity && e!=m && e.canHit() && e.isAlive(),eye.squaredDistanceTo(end));
        if (hit==null || !(hit.getEntity() instanceof MobEntity target) || target.hasPassengers()
                || target.hasVehicle() || target.isTeammate(p) || target.isTeammate(m)
                || Bonds.bonded(target) || Bonds.nativeOwner(target)!=null || !p.canSee(target)) {
            message(p,"aim"); return false;
        }
        ServerWorld w=p.getServerWorld();
        if (m instanceof SpiderEntity) {
            Vec3d start=m.getEyePos(), dest=target.getBoundingBox().getCenter();
            ImpactFx.send(m,ImpactFx.Kind.WEB,start,dest,Math.min(2,target.getWidth()+.4),11,null);
            target.setAttached(WEB,w.getTime()+MountBenefits.webTicks(lv));
            target.stopMovement();
            target.setVelocity(0,Math.min(0,target.getVelocity().y),0);
            m.playSound(SoundEvents.ENTITY_SPIDER_AMBIENT,1,1.4f);
        } else if (m instanceof GoatEntity) {
            Vec3d v=Vec3d.fromPolar(0,p.getYaw()).multiply(.72+.16*lv);
            target.addVelocity(v.x,.28+.055*lv,v.z);
            target.velocityDirty=true;
            ImpactFx.at(m,ImpactFx.Kind.BASH,target.getBoundingBox().getCenter(),1.55,7);
            m.playSound(SoundEvents.ENTITY_GOAT_RAM_IMPACT,1,1);
        } else {
            if (!(target instanceof AnimalEntity || target instanceof FishEntity || target instanceof HoglinEntity)
                    || target.isBaby() || !target.damage(p.getDamageSources().playerAttack(p),5+lv)) {
                message(p,"hunt"); return false;
            }
            ImpactFx.at(m,ImpactFx.Kind.CLAWS,target.getBoundingBox().getCenter(),1.3,8);
            m.playSound(SoundEvents.ENTITY_POLAR_BEAR_WARNING,.55f,1);
        }
        return true;
    }

    public static boolean webbed(MobEntity m) {
        if (!m.hasAttached(WEB)) return false;
        if (m.getWorld().getTime()>=m.getAttachedOrThrow(WEB) || m.hasPassengers() || Bonds.bonded(m)) {
            m.removeAttached(WEB);
            return false;
        }
        m.stopMovement();
        m.setJumping(false);
        m.setVelocity(0,Math.min(0,m.getVelocity().y),0);
        if (m.age%5==0 && m.getWorld() instanceof ServerWorld w)
            w.spawnParticles(new BlockStateParticleEffect(ParticleTypes.BLOCK,Blocks.COBWEB.getDefaultState()),
                m.getX(),m.getBodyY(.4),m.getZ(),12,m.getWidth()*.55,.32,m.getWidth()*.55,0);
        return true;
    }

    private static boolean line(ServerPlayerEntity p,MobEntity m) {
        if (SpiderSilk.attached(m)) {
            SpiderSilk.clear(m);
            message(p,"detach");
            return true;
        }
        if (!SpiderSilk.attach(m,p,MountCargo.level(m))) {
            message(p,"anchor");
            return false;
        }
        message(p,"line");
        return true;
    }

    public static void cancelWork(MobEntity m,Entity rider) {
        var job=m.getAttached(PENDING);
        if (job!=null && job.owner().equals(rider.getUuid())) clearWork(m);
        HarvestPose.leave(m,rider);
    }

    public static void release(MobEntity m) {
        Powers.stop(m);
        HarvestPose.pilot(m,null);
        clearWork(m);
        SpiderSilk.clear(m);
        if (m.hasAttached(PREVIOUS)) m.removeAttached(PREVIOUS);
        if (m.hasAttached(DASH)) m.removeAttached(DASH);
        if (m.hasAttached(AIR)) m.removeAttached(AIR);
        if (m.hasAttached(AIR_UNTIL)) m.removeAttached(AIR_UNTIL);
        if (m.hasAttached(PACE)) m.removeAttached(PACE);
    }
    public static boolean airborne(MobEntity m) { return m.getAttachedOrElse(AIR,false); }
    static boolean leaping(MobEntity m) {
        if (!airborne(m)) return false;
        long left=m.getAttachedOrElse(AIR_UNTIL,0L)-m.getWorld().getTime();
        if (left<=0 || m.isOnGround() || m.isInLava() || left<29 && m.isTouchingWater()) {
            m.removeAttached(AIR);
            m.removeAttached(AIR_UNTIL);
            return false;
        }
        return true;
    }
    static boolean dash(MobEntity m) { return m.getAttachedOrElse(DASH,0L)>m.getWorld().getTime(); }

    private static void passive(ServerPlayerEntity p,MobEntity m) {
        int level=MountCargo.level(m);
        if(m.age%10==0 && m.getHealth()<=m.getMaxHealth()*.25f
                && m.getWorld().getTime()>=m.getAttachedOrElse(ALERT,0L)){
            m.setAttached(ALERT,m.getWorld().getTime()+300L);
            p.sendMessage(Text.literal("Vida baixa • ").append(m.getName()).append(" • "+
                Math.round(100*m.getHealth()/m.getMaxHealth())+"%").formatted(net.minecraft.util.Formatting.RED),true);
        }
        if (m instanceof HorseEntity || m instanceof StriderEntity) {
            int pace=m.getAttachedOrElse(PACE,0);
            int max=10+level*5;
            if (m instanceof HorseEntity && m.getWorld().getBlockState(m.getSteppingPos()).isOf(Blocks.DIRT_PATH))
                max+=15;
            if (m instanceof StriderEntity && !m.isInLava()) max=0;
            Vec3d last=m.getAttachedOrElse(PREVIOUS,m.getPos());
            m.setAttached(PREVIOUS,m.getPos());
            int next=m.getPos().subtract(last).horizontalLengthSquared()>.0006
                ? Math.min(max,(pace & 255)+2) : 0;
            int encoded=(level<<8)|next;
            if (pace!=encoded) m.setAttached(PACE,encoded);
            if (m instanceof StriderEntity && m.age%40==0) Scent.debris(p,m);
        }
        if ((m instanceof StriderEntity || m instanceof HoglinEntity) && p.isOnFire()) p.extinguish();
        if (m instanceof TurtleEntity && m.age%10==0) {
            if (p.getAir()<p.getMaxAir()) p.setAir(p.getMaxAir());
            if (p.isSubmergedInWater()) {
                var old=p.getStatusEffect(StatusEffects.NIGHT_VISION);
                if (old==null || !old.isInfinite() && old.getDuration()<=220)
                    p.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION,240,0,true,false,false));
            }
        }
    }
    public static float travelBonus(MobEntity m) { return 1f+(m.getAttachedOrElse(PACE,0)&255)*.01f; }

    public static float jumpBonus(MobEntity m) { return 1f+(m.getAttachedOrElse(PACE,0)>>>8)*.055f; }
    public static void wool(MobEntity m,ItemStack stack) { MountCargo.collect(m,stack,2); }
    public static void pasture(MobEntity m) {
        if (!(m instanceof SheepEntity) || Family.young(m) || FarmWork.busy(m) || (m.age+m.getId())%100!=0 || !valid(m)) return;
        ServerWorld w=(ServerWorld)m.getWorld();
        var player=w.getServer().getPlayerManager().getPlayer(m.getAttachedOrThrow(AttachmentStorage.RECORD).ownerId());
        if (player==null || player.getWorld()!=w || !player.canModifyBlocks()
                || !w.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) return;
        int lv=MountCargo.level(m), r=3+lv;
        for (int i=0;i<12+6*lv;i++) {
            int dx=w.random.nextInt(2*r+1)-r, dz=w.random.nextInt(2*r+1)-r;
            if (dx*dx+dz*dz>r*r) continue;
            var at=m.getBlockPos().add(dx,w.random.nextInt(3)-1,dz);
            if (!w.isChunkLoaded(at)) continue;
            var b=w.getBlockState(at);
            if (b.getBlock() instanceof CropBlock crop && !crop.isMature(b) && WildField.allowed(player,at,b)) {
                w.setBlockState(at,crop.withAge(crop.getAge(b)+1),Block.NOTIFY_LISTENERS);
                w.spawnParticles(ParticleTypes.HAPPY_VILLAGER,at.getX()+.5,at.getY()+.3,at.getZ()+.5,3,.2,.2,.2,0);
                return;
            }
        }
    }
    public static boolean hunt(LivingEntity victim, DamageSource src, ItemStack drop) {
        if (!(src.getAttacker() instanceof ServerPlayerEntity p) || !(p.getVehicle() instanceof PolarBearEntity bear)
                || !pilot(p,bear) || !(victim instanceof MobEntity animal) || Bonds.bonded(animal)
                || Bonds.nativeOwner(animal)!=null) return false;
        var item=drop.getItem();
        boolean meat=item==Items.LEATHER || item==Items.BEEF || item==Items.COOKED_BEEF
            || item==Items.PORKCHOP || item==Items.COOKED_PORKCHOP || item==Items.MUTTON || item==Items.COOKED_MUTTON
            || item==Items.RABBIT || item==Items.COOKED_RABBIT || item==Items.CHICKEN || item==Items.COOKED_CHICKEN
            || item==Items.COD || item==Items.COOKED_COD || item==Items.SALMON || item==Items.COOKED_SALMON
            || item==Items.TROPICAL_FISH || item==Items.PUFFERFISH;
        if (meat) MountCargo.collect(bear,Mutation.of(bear)==Mutation.URSABRASA?WildField.cook(drop):drop,1.5);
        return meat;
    }
}
