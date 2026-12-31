package dev.wildbonds.persistence;

import com.mojang.serialization.Codec;
import dev.wildbonds.mount.*;
import dev.wildbonds.network.MountAction.*;
import dev.wildbonds.network.ImpactFx;
import java.util.*;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.block.*;
import net.minecraft.entity.*;
import net.minecraft.entity.damage.*;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.*;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.particle.*;
import net.minecraft.registry.tag.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.World;

/** A recarga pertence ao animal. A execução só existe durante uma sessão válida de pilotagem. */
public final class Powers {
    private static Identifier key(String name) { return Identifier.of("wildbonds","power_"+name); }
    private static AttachmentType<Long> clock(String key) {
        return AttachmentRegistry.<Long>builder().syncWith(PacketCodecs.VAR_LONG,AttachmentSyncPredicate.all())
            .buildAndRegister(key(key));
    }
    private static final AttachmentType<Long> READY=AttachmentRegistry.<Long>builder()
        .persistent(Codec.LONG).syncWith(PacketCodecs.VAR_LONG,AttachmentSyncPredicate.all()).buildAndRegister(key("ready"));
    private static final AttachmentType<Long> START=clock("start"), END=clock("end"), FIST=clock("fist"), WIND=clock("wind");
    private static final AttachmentType<Powers> RUN=AttachmentRegistry.create(key("session"));
    private static final AttachmentType<Long> ICE=AttachmentRegistry.create(key("ice"));
    private static final AttachmentType<Integer> STILL=AttachmentRegistry.create(key("guard"));
    private final String id;
    private final PowerScale scale;
    private final UUID owner;
    private final Set<UUID> struck=new HashSet<>();
    private final Deque<Vec3d> trail=new ArrayDeque<>();
    private long begin,until,punch=-1,next,slamUntil;
    private int flight,charge,level,itemsLeft=24;
    private Map<BlockPos,BlockState> obstacle;
    private SeaHunt hunt;
    private int ramHits, coast;
    private long punchContact=-1;
    private float punchStrength;
    private boolean doublePunch;
    private static final AttachmentType<Long> BEARING=clock("bearing");
    static void point(MobEntity m,double angle){
        m.setAttached(BEARING,Math.round(MathHelper.wrapDegrees(angle-m.bodyYaw)*10));
    }
    public static float bearing(MobEntity m){
        return MathHelper.clamp(-m.getAttachedOrElse(BEARING,0L)*.00174533f,-.74f,.74f);
    }
    private boolean surfaced;
    private long releasedAt=-1;
    private static final AttachmentType<Long> LAUNCH=clock("launch"), SPLASH=clock("splash"), GRIPS=clock("grips"), ROLL=clock("roll");
    public static float rollAge(MobEntity m,float dt){
        return m.hasAttached(ROLL)?m.getWorld().getTime()-m.getAttachedOrThrow(ROLL)+dt:-1;
    }
    public static float age(MobEntity m,float dt){
        if(!m.hasAttached(START)||remaining(m)<=0)return -100;
        return m.getWorld().getTime()-m.getAttachedOrThrow(START)+dt;
    }
    public static float sinceLaunch(MobEntity m,float dt){
        return m.hasAttached(LAUNCH)?m.getWorld().getTime()-m.getAttachedOrThrow(LAUNCH)+dt:-100;
    }
    public static float splash(MobEntity m,float dt){
        return m.hasAttached(SPLASH)?m.getWorld().getTime()-m.getAttachedOrThrow(SPLASH)+dt:-100;
    }
    public static int grips(MobEntity m){return m.getAttachedOrElse(GRIPS,0L).intValue();}
    static void grips(MobEntity m,int mask){if(grips(m)!=mask)m.setAttached(GRIPS,(long)mask);}
    static boolean breach(MobEntity m){
        var run=m.getAttached(RUN);
        return run!=null && run.id.equals("cacharonte") && m.getWorld().getTime()>=run.begin && !m.hasAttached(SPLASH);
    }
    static double breachLift(MobEntity m){
        var run=m.getAttachedOrThrow(RUN);
        long now=m.getWorld().getTime();
        if(!run.surfaced && (!m.isTouchingWater()||!m.getWorld().getFluidState(m.getBlockPos()).isIn(FluidTags.WATER))){
            run.surfaced=true;
            m.setAttached(LAUNCH,now);
        }
        if(!run.surfaced)return now-run.begin<2?.37:.92;
        return Math.max(-1.21,1.08-.115*sinceLaunch(m,0));
    }
    static boolean braking(MobEntity m,double drive){
        var run=m.getAttached(RUN);
        if(run==null)return false;
        run.coast=drive>.02?0:run.coast+1;
        if(drive<0 || run.coast>=4){
            run.finish(m,m.getWorld().getTime());return true;
        }
        return false;
    }
    private long nextRam;
    private float power,force;
    private boolean charging,launched,slam;
    private double peak;
    private Vec3d aim,anchor;
    private MobEntity prey;
    private BlockPos last;
    private Powers(ServerPlayerEntity p,MobEntity m,String form) {
        id=form;
        owner=p.getUuid();
        scale=PowerScale.at(MountCargo.level(m));
        level=scale.level();
        power=scale.strength();
        peak=m.getY();
    }
    public static String form(MobEntity m) {
        if (IronSpider.is(m)) return "aracnogolem";
        var f=Mutation.of(m);
        return f==null?null:f.id;
    }
    public static int remaining(MobEntity m) { return (int)Math.max(0,m.getAttachedOrElse(END,0L)-m.getWorld().getTime()); }
    public static int cooldown(MobEntity m) { return (int)Math.max(0,m.getAttachedOrElse(READY,0L)-m.getWorld().getTime()); }
    public static boolean overload(MobEntity m) { return Mutation.of(m)==Mutation.FERRABRAS && remaining(m)>0; }
    public static boolean bursting(MobEntity m) {
        return m.hasAttached(FIST) && m.getWorld().getTime()-fist(m)<10 && remaining(m)>0;
    }
    public static long fist(MobEntity m) { return m.getAttachedOrElse(FIST,0L); }
    public static float winding(MobEntity m,float delta) {
        return m.hasAttached(WIND)?MathHelper.clamp((m.getWorld().getTime()-m.getAttachedOrThrow(WIND)+delta)/24f,0,1):0;
    }
    public static float frostTime(MobEntity m,float delta) {
        if(!m.hasAttached(START) || remaining(m)<=0 || !FrostFrame.is(m))return -1;
        return m.getWorld().getTime()-m.getAttachedOrThrow(START)+delta;
    }
    public static float huntTime(MobEntity m,float delta) {
        if (!m.hasAttached(START) || remaining(m)<=0) return -9;
        return m.getWorld().getTime()-m.getAttachedOrThrow(START)-8+delta;
    }
    static boolean frenzy(MobEntity m) {
        return Mutation.of(m)==Mutation.RASGAMAR && huntTime(m,0)>=0 && m.isTouchingWater() && m.hasPassengers();
    }
    public static float pose(MobEntity m,float delta) {
        if (!m.hasAttached(START)) return 0;
        float age=m.getWorld().getTime()-m.getAttachedOrThrow(START)+delta;
        float t=MathHelper.clamp(Math.min(age/8,(remaining(m)-delta)/10),0,1);
        return t*t*(3-2*t);
    }
    public static void register() {
        ShellRooms.register();
        WinterShot.register();
        GlacierIce.register();
        ServerLivingEntityEvents.ALLOW_DEATH.register((e,source,amount)->{
            if(e instanceof MobEntity m && Mutation.of(m)==Mutation.VIGILIA && !Family.young(m)
                    && !source.isOf(DamageTypes.GENERIC_KILL)){
                m.setHealth(m.getMaxHealth());
                m.extinguish();
                if(source.isOf(DamageTypes.OUT_OF_WORLD)&&m.getWorld() instanceof ServerWorld w){
                    var pos=w.getTopPosition(net.minecraft.world.Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,m.getBlockPos());
                    m.requestTeleport(pos.getX()+.5,Math.max(pos.getY(),w.getBottomY()+3),pos.getZ()+.5);
                    m.setVelocity(Vec3d.ZERO);m.fallDistance=0;
                }
                return false;
            }
            return true;
        });
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((e,src,a)-> {
            if (src.isOf(DamageTypes.FALL) && e instanceof MobEntity m && m.hasAttached(RUN)) {
                var run=m.getAttachedOrThrow(RUN);
                if (run.id.equals("cabranha") && run.launched || run.slamUntil>0 || run.id.equals("altaneiro")) return false;
            }
            if (!src.isIn(DamageTypeTags.IS_FIRE)) return true;
            if (e instanceof MobEntity m && MountSkills.valid(m))
                return Mutation.of(m)!=Mutation.URSABRASA && Mutation.of(m)!=Mutation.INFEROCINO;
            return !(e instanceof ServerPlayerEntity p && p.getVehicle() instanceof MobEntity m && MountSkills.pilot(p,m)
                && (Mutation.of(m)==Mutation.INFEROCINO || Mutation.of(m)==Mutation.EREMITA));
        });
    }
    public static float damage(LivingEntity e,DamageSource src,float amount) {
        if (!(e instanceof MobEntity m) || m.getWorld().isClient || src.isIn(DamageTypeTags.BYPASSES_INVULNERABILITY)) return amount;
        amount=Physique.resist(m,amount);
        if (m.hasAttached(ICE) && m.getAttachedOrThrow(ICE)>m.getWorld().getTime() && src.getAttacker()!=null) {
            m.removeAttached(ICE);
            return amount*1.5f;
        }
        if (IronSpider.is(m) && src.isOf(DamageTypes.FALL)) return amount*.22f;
        var f=Mutation.of(m);
        if (f==null || !(SharedRide.pilot(m) instanceof ServerPlayerEntity p) || !MountSkills.pilot(p,m)) return amount;
        if (f==Mutation.ABISSAL) return amount*(1-.38f*depth(m));
        if (f==Mutation.EREMITA && src.isIn(DamageTypeTags.IS_FIRE)) return amount*.25f;
        Vec3d pos=src.getPosition();
        if (f==Mutation.BASTIAO) {
            amount*=1-.003125f*m.getAttachedOrElse(STILL,0);
            if (remaining(m)>0 && pos!=null && front(m,pos)>0) return amount*.28f;
        }
        if (f==Mutation.COLOSSO && pos!=null && (pos.y>m.getEyeY() || front(m,pos)<-.35)) return amount*.60f;
        return amount;
    }
    private static double front(MobEntity m,Vec3d pos) {
        return pos.subtract(m.getPos()).multiply(1,0,1).normalize().dotProduct(Vec3d.fromPolar(0,m.getYaw()));
    }
    private static float depth(MobEntity m) {
        return m.isTouchingWater()?MathHelper.clamp((m.getWorld().getSeaLevel()-(float)m.getY())/52,0,1):0;
    }
    public static float pace(MobEntity m) {
        float speed=Talents.pace(m)*basePace(m);
        if(!m.getWorld().isClient&&Bonds.bonded(m)){
            float ride=CompanionLife.memory(m).getFloat("rideFactor");
            if(ride>0)speed*=ride;
        }
        return speed;
    }
    private static float basePace(MobEntity m) {
        var f=Mutation.of(m);
        var epic = MarineEpic.of(m);
        if (epic != null) return epic.pace;
        if (f==Mutation.ABISSAL) return 1+.4f*depth(m);
        if (f==Mutation.ALTANEIRO) return 1+(MountSkills.travelBonus(m)-1)*.6f;
        if (f==Mutation.INFEROCINO) return (m.getWorld().getRegistryKey()==World.NETHER?1.15f:1)*(remaining(m)>0?1.34f:1);
        if (f==Mutation.GLACIARCA && snowy(m)) return 1.45f;
        return 1;
    }
    public static boolean snowy(MobEntity m) {
        var b=m.getWorld().getBlockState(m.getSteppingPos());
        return b.isOf(GlacierIce.BLOCK)||b.isIn(BlockTags.ICE)||b.isIn(BlockTags.SNOW)||m.getWorld().getBlockState(m.getBlockPos()).isIn(BlockTags.SNOW);
    }
    public static String special(MobEntity m) {
        String id=form(m);
        return Mutation.basic(id)?null:id;
    }
    static boolean input(ServerPlayerEntity p,MobEntity m,Kind k) {
        long now=m.getWorld().getTime();
        var run=m.getAttached(RUN);
        if (k==Kind.RELEASE || k==Kind.PUNCH_RELEASE || k==Kind.SLAM) {
            if (run==null || !run.owner.equals(p.getUuid())) return true;
            if (k==Kind.RELEASE && run.charging) run.launch(p,m,now,true);
            if (k==Kind.PUNCH_RELEASE && run.punch>=0 && now<run.until) run.hit(p,m,now,false);
            if (k==Kind.SLAM && overload(m) && run.slamUntil>now && !m.isOnGround()) {
                run.slam=true;
                m.setVelocity(0,-1.6,0);
            }
            return true;
        }
        if (k!=Kind.SPECIAL) {
            if(run!=null && run.id.equals("colosso")) return true;
            if (run==null || !overload(m)) return false;
            if (!run.owner.equals(p.getUuid())) return true;
            if (now>=run.next && now>=run.begin && run.punch<0) {
                if (k==Kind.MAIN) { run.punch=now; m.setAttached(WIND,now); }
                if (k==Kind.SECOND && m.isOnGround()) run.hit(p,m,now,true);
            }
            return true;
        }
        String id=special(m);
        if (id==null || MountCargo.level(m)<1) return true;
        if (run!=null && run.id.equals("inferocino") && now>=run.begin && now<run.until && !run.launched) {
            run.launched=true;
            run.next=now+10;
            m.setAttached(FIST,now);
            run.wave(p,m,5,8,1,ParticleTypes.FLAME);
            return true;
        }
        if(run!=null && run.id.equals("aracnolula") && run.hunt!=null && run.releasedAt<0 && run.hunt.occupied()){
            run.releasedAt=now+12;
            m.setAttached(LAUNCH,run.releasedAt);
            run.until=run.releasedAt+SeaHunt.WAVE+8;
            m.setAttached(END,run.until);
            m.setAttached(READY,run.until+Physique.cooldown(m,(int)run.scale.cooldown(id)));
            return true;
        }
        if (run!=null || cooldown(m)>0) { MountSkills.message(p,"wait",(cooldown(m)+19)/20); return true; }
        if ((id.equals("abissal") || id.equals("coralume") || MarineEpic.of(m) != null) && !m.isTouchingWater()) {
            MountSkills.message(p,"water_only"); return true;
        }
        if(FrostFrame.is(m)){
            var box=FrostFrame.clearance(m,p);
            if(!m.isOnGround() || !m.getWorld().isSpaceEmpty(m,box) || !m.getWorld().getWorldBorder().contains(box)){
                p.sendMessage(Text.translatable("wildbonds.glaciarca.space"),true);
                return true;
            }
        }
        if (id.equals("nautilarca")) {
            if (!ShellRooms.request(p,m)) return true;
            FieldEffects.power(p.getServerWorld(),m,id);
            m.setAttached(START,now);
            m.setAttached(END,now+26);
            return true;
        }
        if(id.equals("solarca")){
            if(!m.isOnGround()){p.sendMessage(Text.literal("Firme os cascos no solo."),true);return true;}
            m.setAttached(START,now);m.setAttached(END,now+42);
            m.setAttached(READY,now+Physique.cooldown(m,420));
            m.playSound(SoundEvents.BLOCK_RESPAWN_ANCHOR_CHARGE,1,.64f);
            return true;
        }
        if (id.equals("nevastro")||id.equals("morte")||id.equals("vigilia")){
            run=new Powers(p,m,id);
            run.begin=now+EpicTiming.impact(id);
            run.until=run.begin+16;
            m.setAttached(RUN,run);
            m.setAttached(START,now);m.setAttached(END,run.until);
            m.setAttached(READY,now+Physique.cooldown(m,id.equals("nevastro")?70:id.equals("morte")?100:480));
            return true;
        }
        run=new Powers(p,m,id);
        if (!run.target(p,m)) { MountSkills.message(p,"power_aim"); return true; }
        m.setAttached(RUN,run);
        m.setAttached(START,now);
        if (id.equals("cabranha")) {
            run.charging=true;
            m.setAttached(WIND,now);
            m.setAttached(END,now+60);
        } else run.launch(p,m,now,false);
        m.playSound(SoundEvents.BLOCK_BEACON_ACTIVATE,.65f,id.equals("ferrabras")?.55f:1.25f);
        return true;
    }
    private boolean target(ServerPlayerEntity p,MobEntity m) {
        if (!id.equals("aracnogolem") && !id.equals("micelion")) return true;
        int reach=12+4*level;
        var ray=p.raycast(reach,1,false);
        Vec3d eye=p.getEyePos(),end=ray.getPos();
        var hit=ProjectileUtil.raycast(p,eye,end,new Box(eye,end).expand(1),e-> e instanceof MobEntity a &&
            enemy(p,m,a) && a.canHit(),eye.squaredDistanceTo(end));
        if (hit==null && ray.getType()==HitResult.Type.MISS) return false;
        prey=hit==null?null:(MobEntity)hit.getEntity();
        anchor=hit==null?end:hit.getPos();
        return true;
    }
    private void launch(ServerPlayerEntity p,MobEntity m,long now,boolean released) {
        if (charging) {
            charge=(int)Math.clamp(now-m.getAttachedOrThrow(WIND),0,24);
            m.removeAttached(WIND);
            charging=false;
        }
        // O pacote de soltura pode chegar depois de END_WORLD_TICK. Reserve o instante zero
        // para a próxima atualização, quando act inicializa a mira e o salto da Cabranha.
        begin=PowerScale.firstTick(m.getAttachedOrThrow(START),now,released);
        if(!id.equals("cabranha") && (!id.equals("glaciarca") || FrostFrame.is(m)))
            begin=m.getAttachedOrThrow(START)+EpicTiming.impact(id);
        m.setAttached(LAUNCH,begin);
        if(id.equals("rasgamar"))m.setAttached(ROLL,begin);
        until=begin+scale.duration(id,m.getWorld().isThundering());
        // The retrieval window is bounded. Timeout frees the targets without firing.
        if(id.equals("aracnolula")){
            m.removeAttached(LAUNCH);
            until=begin+200;
        }
        if(id.equals("cacharonte"))until=begin+100;
        m.setAttached(END,until);
        m.setAttached(READY,until+Physique.cooldown(m,(int)scale.cooldown(id)));
    }
    static void stop(MobEntity m) {
        if (m.hasAttached(STILL)) m.removeAttached(STILL);
        if (!m.hasAttached(RUN) && !m.hasAttached(START)) return;
        m.removeAttached(RUN); m.removeAttached(START); m.removeAttached(END);
        m.removeAttached(WIND); m.removeAttached(FIST);
        m.removeAttached(LAUNCH); m.removeAttached(SPLASH);m.removeAttached(GRIPS);m.removeAttached(BEARING);
    }
    static void tick(ServerPlayerEntity p,MobEntity m) {
        var id=special(m);
        if (id==null) return;
        if (m.isAiDisabled() || FerrabrasCabin.linking(m)) { stop(m); return; }
        WildField.passive(p,m,id);
        if(id.equals("solarca")){
            long tick=m.getWorld().getTime();
            if(tick%100==0&&m.getWorld().isDay()&&m.getWorld().isSkyVisible(m.getBlockPos()))m.heal(1);
            int age=(int)age(m,0);
            if(age>=0&&age<12&&age%3==0)ring(p,m.getPos(),3-age*.18,ParticleTypes.WAX_ON);
            if(age==13||age==23){
                boolean burst=age==13;
                ring(p,m.getPos(),burst?4:7,burst?ParticleTypes.FLAME:ParticleTypes.END_ROD);
                m.playSound(burst?SoundEvents.ENTITY_GENERIC_EXPLODE.value():SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME,.8f,burst?.7f:1.1f);
                for(var enemy:foes(p,m,m.getPos(),burst?4:7)){
                    hurt(p,m,enemy,burst?10:5);push(enemy,m.getPos(),burst?.65:.32,.25);
                    effect(enemy,StatusEffects.GLOWING,100,0);
                }
                if(!burst){
                    effect(p,StatusEffects.ABSORPTION,140,0);
                    for(var ally:m.getWorld().getEntitiesByClass(MobEntity.class,m.getBoundingBox().expand(7),a->a==m||SocialLife.ally(m,a))){
                        if(ally==m||m.canSee(ally)){ally.heal(4);effect(ally,StatusEffects.RESISTANCE,120,0);}
                    }
                }
            }
            return;
        }
        if (id.equals("bastiao")) {
            int count=m.getAttachedOrElse(STILL,0);
            int next=m.getVelocity().horizontalLengthSquared()<.001?Math.min(80,count+1):0;
            if (next!=count) m.setAttached(STILL,next);
        }
        var run=m.getAttached(RUN);
        if (run==null) return;
        long now=m.getWorld().getTime();
        if (!run.owner.equals(p.getUuid())) { stop(m); return; }
        if (run.charging && now-m.getAttachedOrThrow(WIND)>=24) run.launch(p,m,now,false);
        if (run.charging) return;
        if (now<run.begin) {
            if ((id.equals("bastiao")||id.equals("ursabrasa")) && !m.isOnGround()){
                run.refund(m);return;
            }
            if(id.equals("bastiao")||id.equals("ursabrasa")){
                double space=id.equals("ursabrasa")?1.25:1.05;
                if(!wantsSpace(m,p,space)){run.refund(m);return;}
            }
            if(FrostFrame.is(m)){
                if(!m.isOnGround() || !m.getWorld().isSpaceEmpty(m,FrostFrame.clearance(m,p))){
                    run.refund(m);return;
                }
                if(now==run.begin-FrostFrame.IMPACT+FrostFrame.ROAR)
                    m.playSound(SoundEvents.ENTITY_POLAR_BEAR_WARNING,1.65f,.67f);
            }
            if(run.id.equals("coralume")&&m.isTouchingWater()){
                float age=age(m,0);
                var axis=Vec3d.fromPolar(0,m.getYaw());
                var flank=new Vec3d(axis.z,0,-axis.x);
                var at=m.getPos().add(0,m.getHeight(),0).add(axis.multiply(1.05-.142*age));
                for(int side:new int[]{-1,1})particles(p,ParticleTypes.GLOW,at.add(flank.multiply(.42*side)),3,.081);
            }
            if (run.id.equals("abissal") && m.isTouchingWater() && now%2==0) {
                Vec3d light=m.getEyePos().add(Vec3d.fromPolar(0,m.getYaw()).multiply(m.getWidth()));
                particles(p,ParticleTypes.GLOW,light,4,.2);
                for (var e:foes(p,m,light,run.scale.radius()+2)) if (e.isTouchingWater())
                    e.addVelocity(light.subtract(e.getPos()).normalize().multiply(.14));
            }
            return;
        }
        if (now>=run.until) {
            if (id.equals("bastiao")) run.wave(p,m,run.scale.radius(),9,1.4,ParticleTypes.CLOUD);
            if (id.equals("ferrabras")) {
                particles(p,ParticleTypes.CLOUD,m.getEyePos().subtract(Vec3d.fromPolar(0,m.getYaw()).multiply(m.getWidth()/2)),50,1);
                m.playSound(SoundEvents.BLOCK_FIRE_EXTINGUISH,1,.65f);
            }
            stop(m); return;
        }
        if(now==run.begin)FieldEffects.power(p.getServerWorld(),m,id);
        run.act(p,m,(int)(now-run.begin),now);
    }

    private static boolean wantsSpace(MobEntity m,PlayerEntity p,double up){
        var box=RidingSpace.riderBox(m,p,GroundSeat.forType(m.getType())).stretch(0,up*m.getScale(),0);
        return m.getWorld().getWorldBorder().contains(box) && m.getWorld().isSpaceEmpty(p,box);
    }
    private void animate(MobEntity m,int r){
        var kind=switch(id){
            case "aracnogolem" -> ImpactFx.Kind.CABLE;
            case "bastiao" -> ImpactFx.Kind.SHIELD;
            case "cabranha" -> ImpactFx.Kind.LEAP;
            case "coralume" -> ImpactFx.Kind.REEF;
            case "altaneiro" -> ImpactFx.Kind.STORM;
            case "musgante" -> ImpactFx.Kind.BLOOM;
            case "abissal" -> ImpactFx.Kind.VORTEX;
            case "colosso" -> ImpactFx.Kind.RAM;
            case "inferocino" -> ImpactFx.Kind.EMBERS;
            case "glaciarca" -> ImpactFx.Kind.FROST;
            case "micelion" -> ImpactFx.Kind.SPORES;
            case "eremita" -> ImpactFx.Kind.SONAR;
            case "ferrabras" -> ImpactFx.Kind.ENGINE;
            default -> null; // A explosão do Ursabrasa nasce diretamente no impacto.
        };
        if(kind==null) return;
        if(kind==ImpactFx.Kind.SONAR) r=8+2*level;
        if(kind==ImpactFx.Kind.VORTEX) r+=2;
        int duration=switch(kind){
            case CABLE -> 10;
            case BLOOM,SONAR -> 24;
            case LEAP -> 8+charge/3;
            default -> (int)(until-begin);
        };
        ImpactFx.at(m,kind,anchor==null?m.getPos().add(aim):anchor,r,duration);
    }

    private void act(ServerPlayerEntity p,MobEntity m,int t,long now) {
        if(id.equals("nevastro")||id.equals("morte")||id.equals("vigilia")){
            if(launched)return;
            launched=true;
            if(id.equals("nevastro"))WinterShot.launch(p,m);
            else if(id.equals("morte")){
                var look=p.getRotationVec(1).multiply(1,0,1).normalize();
                for(var enemy:foes(p,m,m.getPos(),6)){
                    if(enemy.getPos().subtract(m.getPos()).multiply(1,0,1).normalize().dotProduct(look)<.12)continue;
                    hurt(p,m,enemy,22);push(enemy,m.getPos(),.72,.22);
                    particles(p,ParticleTypes.SWEEP_ATTACK,enemy.getPos().add(0,enemy.getHeight()*.5,0),1,0);
                }
                m.playSound(SoundEvents.ENTITY_PLAYER_ATTACK_SWEEP,1.4f,.55f);
            }else{
                effect(p,StatusEffects.RESISTANCE,120,0);
                ring(p,m.getPos(),2,ParticleTypes.SOUL);
            }
            return;
        }
        var w=p.getServerWorld();
        int r=scale.radius();
        if (t==0) {
            if ((id.equals("aracnogolem") || id.equals("micelion")) && !target(p,m)) { refund(m); return; }
            aim=p.getRotationVec(1).normalize();
            animate(m,r);
            m.playSound(switch(id) {
                case "aracnogolem","ferrabras","bastiao" -> SoundEvents.BLOCK_ANVIL_LAND;
                case "coralume","abissal" -> SoundEvents.ENTITY_DOLPHIN_SPLASH;
                case "colosso","ursabrasa" -> SoundEvents.ENTITY_RAVAGER_ROAR;
                case "glaciarca" -> FrostFrame.is(m)?SoundEvents.BLOCK_GLASS_BREAK:SoundEvents.ENTITY_RAVAGER_ROAR;
                default -> SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME;
            },.65f,.85f);
            if (level>=4) ring(p,m.getPos(),2,ParticleTypes.ELECTRIC_SPARK);
            if (level==5) ring(p,m.getPos(),3,ParticleTypes.END_ROD);
        }
        var epic = MarineEpic.of(m);
        if (epic != null) {
            if(epic==MarineEpic.CACHARONTE){
                if(!m.hasAttached(SPLASH)){
                    boolean reentry=surfaced && sinceLaunch(m,0)>9 && m.isTouchingWater();
                    if(reentry || t>=78 || m.verticalCollision && t>5){
                        m.setAttached(SPLASH,now);
                        until=now+18;m.setAttached(END,until);m.setAttached(READY,until+Physique.cooldown(m,(int)scale.cooldown(id)));
                        if(m.isTouchingWater()){
                            seaImpact(p,m,epic);
                            var at=m.getPos().add(0,.45,0);
                            w.spawnParticles(ParticleTypes.SPLASH,at.x,at.y,at.z,220,2.5,.55,2.5,.78);
                            particles(p,ParticleTypes.EXPLOSION,at,8,1.6);
                            ring(p,at,r,ParticleTypes.BUBBLE_COLUMN_UP);
                            m.playSound(SoundEvents.ENTITY_GENERIC_EXPLODE.value(),1.4f,.54f);
                        }
                    }
                }
                return;
            }
            if (!m.isTouchingWater()) { stop(m); return; }
            if (epic==MarineEpic.ARACNOLULA || epic==MarineEpic.RASGAMAR) {
                if (hunt==null) hunt=new SeaHunt();
                if (epic==MarineEpic.ARACNOLULA) {
                    int clock=releasedAt<0?Math.min(11,t):SeaHunt.THROW+(int)(now-releasedAt);
                    hunt.squid(p,m,clock,level);
                    if(releasedAt<0 && t%16==0)p.sendMessage(Text.translatable("wildbonds.grip",Integer.bitCount(grips(m))),true);
                }
                else hunt.shark(p,m,t,level);
            } else if (t==6) {
                seaImpact(p,m,epic);
                var mouth=m.getBoundingBox().getCenter().add(aim.multiply(2.2*m.getScale()));
                particles(p,ParticleTypes.BUBBLE,mouth,60,.8);
                m.playSound(SoundEvents.ENTITY_GENERIC_EAT,1.5f,.47f);
            }
            return;
        }
        switch(id) {
            case "aracnogolem" -> {
                if (t==0) {
                    ImpactFx.at(m,ImpactFx.Kind.PARRY,anchor,1,5);
                    if (prey!=null && prey.getWidth()*prey.getHeight()<m.getWidth()*m.getHeight()) {
                        Vec3d pull=m.getPos().subtract(prey.getPos());
                        prey.setVelocity(pull.normalize().multiply(Math.min(pull.length()*.18,2.5*power)).add(0,.32,0));
                        prey.velocityDirty=true;
                        if (level>=3) effect(prey,StatusEffects.SLOWNESS,45,3);
                    } else flight=8+level*2;
                }
                if (prey!=null && enemy(p,m,prey) && t<10) {
                    anchor=prey.getBoundingBox().getCenter();
                    if (t==4 || t==7) ImpactFx.at(m,ImpactFx.Kind.CABLE,anchor,1,3);
                    if (flight==0 && t>0 && prey.distanceTo(m)>m.getWidth() && m.canSee(prey))
                        prey.setVelocity(m.getPos().subtract(prey.getPos()).normalize().multiply(1.65*power).add(0,.12,0));
                }
            }
            case "bastiao" -> {
                if(t==0)ring(p,m.getPos(),2.4,ParticleTypes.POOF);
                var normal=Vec3d.fromPolar(0,m.getYaw());
                for (var shot:w.getEntitiesByClass(ProjectileEntity.class,m.getBoundingBox().expand(3),e->
                        e.getOwner() instanceof MobEntity a && enemy(p,m,a) && front(m,e.getPos())>0
                        && e.getVelocity().dotProduct(normal)<0)) {
                    ImpactFx.at(m,ImpactFx.Kind.PARRY,shot.getPos(),1.4,6);
                    shot.discard();
                }
                if (t%6==0) particles(p,ParticleTypes.WAX_OFF,m.getEyePos().add(normal.multiply(m.getWidth()*.6)),9,.8);
            }
            case "cabranha" -> {
                if(t==0)flight=8+charge/3;
                if(prey!=null && m.hasAttached(SPLASH)){
                    if(!enemy(p,m,prey)||prey.squaredDistanceTo(m)>12||!m.canSee(prey)){
                        prey=null;m.removeAttached(SPLASH);return;
                    }
                    if(splash(m,0)<11){
                        var hold=m.getPos().add(aim.multiply(1,0,1).normalize().multiply(m.getWidth()*.5+.68));
                        Vec3d delta=hold.subtract(prey.getPos()).multiply(1,0,1);
                        prey.setVelocity(delta.multiply(Math.min(.42,.39/Math.max(.01,delta.length()))).add(0,prey.getVelocity().y,0));
                        prey.velocityDirty=true;
                    }
                }
            }
            case "coralume" -> {
                if (!m.isTouchingWater()) return;
                if (t%5==0) {
                    for (var a:w.getEntitiesByClass(LivingEntity.class,m.getBoundingBox().expand(r),
                        e->e.squaredDistanceTo(m)<=r*r && e.isAlive() && !e.isSpectator())) {
                        if (a instanceof PlayerEntity || a==m || WildField.friendly(a)) {
                            a.setAir(a.getMaxAir());
                            effect(a,StatusEffects.WATER_BREATHING,40,0);
                            if (level>=3 && t%40==0 && (a==p || a==m || m.canSee(a))) a.heal(power);
                        } else if (a instanceof MobEntity b && enemy(p,m,b) && b.isTouchingWater())
                            push(b,m.getPos(),.46*power,.04);
                    }
                }
            }
            case "ursabrasa" -> {
                if (t==0) {
                    wave(p,m,r,13,1.25,ParticleTypes.FLAME);
                    GlacierIce.cover(p,m,r,GlacierIce.CHAR);
                    ring(p,m.getPos(),2,ParticleTypes.FLAME);
                    if (level>=3) WildField.terrain(p,m,r,true);
                }
            }
            case "altaneiro" -> {
                if(t<20 && t%2==0){
                    var back=m.getPos().subtract(Vec3d.fromPolar(0,m.getYaw()).multiply(1.1));
                    particles(p,ParticleTypes.CLOUD,back,7,.3);
                }
                m.fallDistance=0;
            }
            case "musgante" -> { if (t==0) {
                WildField.spring(p,m,r,level);
                particles(p,ParticleTypes.HAPPY_VILLAGER,m.getEyePos(),34,1.35);
                particles(p,ParticleTypes.GLOW,m.getEyePos(),18,1);
            }}
            case "abissal" -> {
                if (!m.isTouchingWater() || t%3!=0) return;
                particles(p,ParticleTypes.BUBBLE_COLUMN_UP,m.getBoundingBox().getCenter(),t<16?24:9,.82);
                for (var a:foes(p,m,m.getPos(),r+2)) if (a.isTouchingWater()) {
                    Vec3d toward=m.getPos().subtract(a.getPos()).normalize();
                    a.setVelocity(toward.multiply(.52*power).add(toward.z*.36,.04,-toward.x*.36));
                    a.velocityDirty=true;
                    if (level>=3) { effect(a,StatusEffects.SLOWNESS,45,3); a.setTarget(null); }
                    if (t%15==0) hurt(p,m,a,4*power);
                }
                itemsLeft=WildField.gather(m,id,r+2,itemsLeft);
            }
            case "colosso" -> {
                if(obstacle==null) {
                    force=(float)Math.min(1.65,(.52+t*.026+Math.max(0,peak-m.getY())*.12)*power);
                    trample(p,m,force*14);
                    var front=WildField.obstacles(p,m,aim);
                    if(!front.isEmpty()){
                        obstacle=front;
                        nextRam=now;
                        until=now+6L*(HarvestPose.blows(level)-1)+1;
                        m.setAttached(END,until);
                        m.setAttached(READY,until+Physique.cooldown(m,(int)scale.cooldown(id)));
                    }
                }
                if(obstacle!=null) {
                    if(now<nextRam) return;
                    var front=WildField.obstacles(p,m,aim);
                    obstacle.entrySet().removeIf(e->front.get(e.getKey())!=e.getValue());
                    if(obstacle.isEmpty()){ finish(m,now); return; }
                    var point=Vec3d.ofCenter(obstacle.keySet().iterator().next());
                    int total=HarvestPose.blows(level);
                    nextRam=now+6;
                    m.playSound(SoundEvents.BLOCK_STONE_HIT,1,.75f);
                    ImpactFx.at(m,ImpactFx.Kind.RAM,point,1.2,6);
                    p.sendMessage(Text.translatable("wildbonds.work.blows",++ramHits,total),true);
                    if(ramHits<total) return;
                    WildField.clearPath(p,obstacle);
                }
                if (obstacle!=null || t>2 && (m.horizontalCollision || now+1==until)) {
                    wave(p,m,3+force*3,8+force*8,1+force,ParticleTypes.POOF);
                    finish(m,now);
                }
            }
            case "inferocino" -> {
                if (t%3==0) {
                    trail.addLast(m.getPos());
                    if (trail.size()>9) trail.removeFirst();
                    for (var at:trail) {
                        particles(p,ParticleTypes.FLAME,at,3,.32);
                        if (level>=3) for (var a:foes(p,m,at,1.65)) a.setOnFireFor(3);
                    }
                    trample(p,m,12*power);
                }
            }
            case "glaciarca" -> {
                if (t==0) {
                    if(FrostFrame.is(m)){
                        GlacierIce.freeze(p,m,r);
                        m.playSound(SoundEvents.ENTITY_GENERIC_EXPLODE.value(),.85f,.68f);
                        var front=m.getPos().add(Vec3d.fromPolar(0,m.bodyYaw).multiply(m.getScale()*.67));
                        w.spawnParticles(ParticleTypes.SNOWFLAKE,front.x,front.y+.19,front.z,74,.73,.16,.73,.17);
                        w.spawnParticles(ParticleTypes.CLOUD,front.x,front.y+.12,front.z,24,.69,.04,.69,.095);
                    }
                    ring(p,m.getPos(),r,ParticleTypes.SNOWFLAKE);
                    for (var a:foes(p,m,m.getPos(),r)) {
                        int ticks=(int)(90*power);
                        effect(a,StatusEffects.SLOWNESS,ticks,9);
                        effect(a,StatusEffects.WEAKNESS,ticks,4);
                        a.stopMovement();
                        a.setFrozenTicks(Math.min(130,ticks+40));
                        if (level>=3) a.setAttached(ICE,now+ticks);
                    }
                }
                if (t%8==0 && !m.getBlockPos().equals(last)) {
                    WildField.terrain(p,m,t==0?r:3,false);
                    last=m.getBlockPos();
                }
            }
            case "micelion" -> {
                if (t==0) {
                    ring(p,anchor,r,ParticleTypes.SPORE_BLOSSOM_AIR);
                }
                if (t%10==0) {
                    boolean moved=false;
                    for (var a:foes(p,m,anchor,r)) {
                        effect(a,StatusEffects.GLOWING,100,0);
                        effect(a,StatusEffects.SLOWNESS,60,3);
                        if (level>=3) effect(a,StatusEffects.POISON,60,0);
                        moved|=a.getVelocity().horizontalLengthSquared()>.0001;
                        particles(p,ParticleTypes.SPORE_BLOSSOM_AIR,a.getEyePos(),6,.45);
                    }
                    if (moved && t%20==0) MountSkills.message(p,"network",Math.round(m.getPos().distanceTo(anchor)));
                }
            }
            case "eremita" -> { if (t==0) {
                WildField.echo(p,m,level);
                ring(p,m.getPos(),2.8,new BlockStateParticleEffect(ParticleTypes.BLOCK,Blocks.SAND.getDefaultState()));
            }}
            case "ferrabras" -> {
                if (punch>=0 && now-punch>=24) hit(p,m,now,false);
                if(punchContact>=0 && now>=punchContact){
                    punchContact=-1;
                    strike(p,m,doublePunch,punchStrength);
                }
                if (slamUntil!=0) {
                    m.fallDistance=0;
                    if (m.isOnGround() && now+57<slamUntil) return;
                    if (m.isOnGround() || now>=slamUntil) {
                        if (slam && m.isOnGround()) {
                            wave(p,m,r,22,1.5,ParticleTypes.POOF);
                            m.setAttached(FIST,-now);
                        }
                        slamUntil=0;
                        slam=false;
                    }
                }
                if(t%23==0)particles(p,ParticleTypes.CLOUD,m.getEyePos(),6,.78);
            }
        }
    }

    static boolean boost(MobEntity m) {
        var s=m.getAttached(RUN);
        if (s==null || !overload(m) || m.getWorld().getTime()<s.begin) return false;
        s.slamUntil=m.getWorld().getTime()+60;
        return true;
    }
    private void finish(MobEntity m,long now) {
        until=now+1;
        m.setAttached(END,until);
        m.setAttached(READY,until+Physique.cooldown(m,(int)scale.cooldown(id)));
    }
    private void refund(MobEntity m) {
        m.removeAttached(READY);
        stop(m);
    }
    private void hit(ServerPlayerEntity p,MobEntity m,long now,boolean both) {
        float strength=both?power:scale.charge(now-punch);
        punch=-1;
        next=now+(both?28:14);
        m.removeAttached(WIND);
        m.setAttached(FIST,both?-now:now);
        doublePunch=both;
        punchStrength=strength;
        punchContact=Math.min(until-1,now+3);
        if(punchContact<=now){
            punchContact=-1;
            strike(p,m,both,strength);
        }
    }
    private void strike(ServerPlayerEntity p,MobEntity m,boolean both,float strength){
        if (both) wave(p,m,scale.radius(),16,1.2,ParticleTypes.POOF);
        else {
            Vec3d mid=m.getBoundingBox().getCenter(), forward=Vec3d.fromPolar(0,p.getYaw());
            for (var a:foes(p,m,mid,4+m.getWidth()+strength*3)) {
                if (forward.dotProduct(a.getPos().subtract(m.getPos()).multiply(1,0,1).normalize())>.52 && m.canSee(a)) {
                    hurt(p,m,a,26*strength);
                    push(a,m.getPos(),2*strength,.4);
                }
            }
            var contact=mid.add(forward.multiply(2+m.getWidth()));
            ImpactFx.at(m,ImpactFx.Kind.PUNCH,contact,1.3+strength*1.75,10);
            particles(p,ParticleTypes.CRIT,contact,12,.65);
            particles(p,ParticleTypes.ELECTRIC_SPARK,contact,14,.46);
        }
        m.playSound(SoundEvents.ENTITY_IRON_GOLEM_ATTACK,1,both?.55f:1);
    }
    static boolean steer(MobEntity m,PlayerEntity p,SpiderClimb climb) {
        var run=m.getAttached(RUN);
        long now=m.getWorld().getTime();
        if (climb!=null && Mutation.of(m)==Mutation.CABRANHA && (run==null || run.flight<=0)
            && climb.intercept(m,p,false)) return true;
        if(run!=null && now<run.begin && (run.id.equals("ursabrasa")||run.id.equals("bastiao")||run.id.equals("colosso"))){
            m.stopMovement();m.setJumping(false);m.setVelocity(0,m.getVelocity().y,0);return true;
        }
        if (run==null || run.charging || now<run.begin || now>=run.until) return false;
        if (run.slam && run.slamUntil>now && !m.isOnGround()) {
            m.stopMovement();
            m.setVelocity(0,-1.6,0);
            return true;
        }
        if (run.id.equals("bastiao") || run.id.equals("colosso")) {
            m.stopMovement();
            m.setJumping(false);
            if (run.id.equals("bastiao") || run.obstacle!=null) m.setVelocity(0,m.getVelocity().y,0);
            else if (run.aim!=null) m.setVelocity(run.aim.multiply(1,0,1).normalize().multiply(run.force).add(0,m.getVelocity().y,0));
            return true;
        }
        if(run.id.equals("cabranha") && run.prey!=null && splash(m,0)>=0 && splash(m,0)<11){
            m.stopMovement();m.setVelocity(0,m.getVelocity().y,0);return true;
        }
        if (climb==null || run.flight<=0) return false;
        if (!run.launched) {
            SpiderSilk.clear(m);
            if (!climb.launch(m,p)) {
                if (now-run.begin>10) run.refund(m);
                return false;
            }
            run.launched=true;
        } else if (climb.intercept(m,p,true)) { run.flight=0; return true; }
        m.stopMovement();
        m.setJumping(false);
        m.fallDistance=0;
        Vec3d motion;
        if (run.id.equals("cabranha")) {
            motion=run.aim.multiply(.68+run.scale.charge(run.charge)).add(0,.25-.039*(now-run.begin),0);
            if(p instanceof ServerPlayerEntity pilot){
                for(var a:foes(pilot,m,m.getPos(),m.getWidth()*.54+1.61)){
                    if(front(m,a.getPos())<.21 || a.getWidth()>m.getWidth()*1.4)continue;
                    run.prey=a;run.flight=0;
                    m.setAttached(SPLASH,now);
                    run.until=Math.max(run.until,now+15);m.setAttached(END,run.until);
                    m.setAttached(READY,run.until+Physique.cooldown(m,(int)run.scale.cooldown(run.id)));
                    hurt(pilot,m,a,12*run.scale.charge(run.charge));
                    effect(a,StatusEffects.SLOWNESS,14,6);
                    ImpactFx.at(m,ImpactFx.Kind.BASH,a.getBoundingBox().getCenter(),1.2,6);
                    motion=new Vec3d(0,Math.min(0,m.getVelocity().y),0);
                    break;
                }
            }
        } else {
            Vec3d d=run.anchor.subtract(m.getBoundingBox().getCenter());
            if (d.length()<1.45) { run.flight=0; return false; }
            motion=d.normalize().multiply(Math.min(d.length(),2.15*run.power));
        }
        if (motion.y>0) {
            var dest=m.getPos().add(motion);
            double top=m.getY()+WallPose.ceilingHeight(m);
            for (int y=MathHelper.ceil(top-.02);y<=top+motion.y+.02;y++) {
                var roof=BlockPos.ofFloored(dest.x,y,dest.z);
                if (m.getWorld().isChunkLoaded(roof) && m.getWorld().getBlockState(roof).isSolidBlock(m.getWorld(),roof)) {
                    motion=new Vec3d(motion.x,Math.max(0,y-top),motion.z);
                    break;
                }
            }
        }
        run.flight--;
        m.setVelocity(RidingSpace.clip(m,p,GroundSeat.SPIDER,motion));
        m.velocityDirty=true;
        return true;
    }
    private void seaImpact(ServerPlayerEntity pilot, MobEntity mount, MarineEpic epic) {
        int range = epic==MarineEpic.MOSASSAURO?4:scale.radius()+2;
        var center = mount.getBoundingBox().getCenter();
        Vec3d strike=epic==MarineEpic.MOSASSAURO?center.add(aim.multiply(mount.getScale()*2.14)):center;
        var targets = foes(pilot, mount, strike, range).stream().filter(MobEntity::isTouchingWater);
        if (epic == MarineEpic.MOSASSAURO) {
            targets = targets.filter(target ->
                target.getBoundingBox().getCenter().subtract(center).normalize().dotProduct(aim) > .68);
        }
        for (MobEntity target : targets.limit(epic==MarineEpic.CACHARONTE?8:4).toList()) {
            switch (epic) {
                case MOSASSAURO -> {
                    hurt(pilot, mount, target, 26 * power);
                    push(target, center, .14 * power, .08);
                }
                case CACHARONTE -> {
                    hurt(pilot, mount, target, 14 * power);
                    push(target, center, 1.28 * power, .07);
                    effect(target, StatusEffects.WEAKNESS, 60, 0);
                }
            }
        }
    }

    private void trample(ServerPlayerEntity p,MobEntity m,float amount) {
        for (var a:foes(p,m,m.getPos(),m.getWidth()*.6+1.65)) if (struck.add(a.getUuid())) {
            hurt(p,m,a,amount);
            ImpactFx.at(m,ImpactFx.Kind.BASH,a.getBoundingBox().getCenter(),1.2,6);
            push(a,m.getPos(),.94,.33);
        }
    }
    static boolean enemy(ServerPlayerEntity p,MobEntity m,MobEntity a) {
        return a!=m && a instanceof Monster && a.isAlive() && a.getWorld()==m.getWorld() && !a.hasPassengers()
            && !a.hasVehicle() && !a.isTeammate(p) && !a.isTeammate(m) && !Bonds.bonded(a) && Bonds.nativeOwner(a)==null;
    }
    private static List<MobEntity> foes(ServerPlayerEntity p,MobEntity m,Vec3d at,double r) {
        return m.getWorld().getEntitiesByClass(MobEntity.class,new Box(at,at).expand(r),
            a->enemy(p,m,a) && a.getBoundingBox().squaredMagnitude(at)<=r*r && m.canSee(a))
            .stream().sorted(Comparator.comparingDouble(a->a.squaredDistanceTo(at))).limit(6).toList();
    }
    private static void hurt(ServerPlayerEntity p,MobEntity m,MobEntity a,float damage) {
        if (enemy(p,m,a)){
            var d=CompanionLife.memory(m);
            if(a.damage(p.getDamageSources().playerAttack(p),damage*(d.contains("forceFactor")?d.getFloat("forceFactor"):1)))Physique.train(m,1,4);
        }
    }
    private static void push(MobEntity a,Vec3d at,double speed,double rise) {
        a.addVelocity(a.getPos().subtract(at).multiply(1,0,1).normalize().multiply(speed).add(0,rise,0));
        a.velocityDirty=true;
    }
    private void wave(ServerPlayerEntity p,MobEntity m,double r,float damage,double push,ParticleEffect type) {
        ImpactFx.at(m,type==ParticleTypes.FLAME?ImpactFx.Kind.MAGMA:ImpactFx.Kind.TREMOR,m.getPos(),r,14);
        for (var a:foes(p,m,m.getPos(),r)) {
            if (!m.canSee(a)) continue;
            hurt(p,m,a,damage*power);
            push(a,m.getPos(),push*power,.5*power);
            if (type==ParticleTypes.FLAME) a.setOnFireFor(4);
        }
    }
    private static void effect(LivingEntity a,net.minecraft.registry.entry.RegistryEntry<StatusEffect> type,int ticks,int amp) {
        a.addStatusEffect(new StatusEffectInstance(type,ticks,amp,true,false,false));
    }
    static void ring(ServerPlayerEntity p,Vec3d at,double r,ParticleEffect type) {
        int n=Math.clamp((int)(r*5),7,36);
        for (int i=0;i<n;i++) {
            double a=2*Math.PI*i/n;
            particles(p,type,at.add(Math.cos(a)*r,.14,Math.sin(a)*r),2,.055);
        }
    }
    static void particles(ServerPlayerEntity p,ParticleEffect type,Vec3d at,int n,double spread) {
        p.getServerWorld().spawnParticles(type,at.x,at.y,at.z,n,spread,spread,spread,.015);
    }
}
