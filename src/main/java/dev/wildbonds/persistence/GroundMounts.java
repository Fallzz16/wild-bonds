package dev.wildbonds.persistence;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import dev.wildbonds.mount.*;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.SnifferEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.*;
import net.minecraft.util.math.*;
import net.minecraft.world.GameRules;
import java.util.UUID;
import org.joml.Quaternionf;
import static dev.wildbonds.persistence.AttachmentStorage.RECORD;
import static dev.wildbonds.persistence.Bonds.*;
import static dev.wildbonds.persistence.Approach.reply;

/** O servidor controla o inventário e o movimento. Os clientes recebem a sela e a orientação visual. */
public final class GroundMounts {
    private GroundMounts() {}
    private static Identifier key(String path) { return Identifier.of("wildbonds",path); }
    static final AttachmentType<ItemStack> SADDLE=AttachmentRegistry.createPersistent(key("saddle"),
        ItemStack.CODEC.validate(s->s.isOf(Items.SADDLE) && s.getCount()==1 ?
            DataResult.success(s) : DataResult.error(()->"Sela inválida")));
    static final AttachmentType<Long> TRAIN_AFTER=AttachmentRegistry.createPersistent(key("train_after"),
        Codec.LONG.validate(t->t>=0 ? DataResult.success(t) : DataResult.error(()->"Tempo inválido")));
    private static final AttachmentType<Boolean> VISIBLE=AttachmentRegistry.<Boolean>builder()
        .syncWith(PacketCodecs.BOOL,AttachmentSyncPredicate.all()).buildAndRegister(key("saddled"));
    private static final AttachmentType<Session> SESSION=AttachmentRegistry.create(key("ground_session"));
    private static final int PANDA_FLOAT_TICKS = 8 * 20;

    private static final class Session {
        final UUID owner;
        final GroundSeat seat;
        final Steering input = new Steering();
        SpiderClimb climb;
        long waterSince = -1;
        boolean dive;
        Quaternionf orientation;
        long requestedPose;
        Flight flight;
        MetalDetector detector;
        Direction tunnel;
        double center;
        long guideUntil;

        Session(UUID owner, GroundSeat seat) {
            this.owner = owner;
            this.seat = seat;
            climb = seat == GroundSeat.SPIDER ? new SpiderClimb() : null;
        }
    }
    static void init() { MountStep.register(); SharedRide.init(); Flight.register(); FerrabrasCabin.register(); WallPose.register(); DolphinPose.register(); SpiderSilk.register(); }

    public static boolean saddled(MobEntity mob) { return mob.getAttachedOrElse(VISIBLE,false); }
    static void loaded(MobEntity mob) {
        if(mob.hasAttached(SADDLE)) mob.setAttached(VISIBLE,true);
    }
    private static ItemStack take(MobEntity mob) {
        mob.removeAttached(VISIBLE);
        return mob.removeAttached(SADDLE);
    }
    static void onDeath(MobEntity mob) {
        if (mob.hasAttached(SESSION)) WallPose.clear(mob);
        FlightGear.drop(mob);
        SpiderSilk.clear(mob);
        DolphinPose.clear(mob);
        if(mob.hasAttached(SADDLE)) {
            ItemStack old=take(mob);
            if(mob.getWorld().getGameRules().getBoolean(GameRules.DO_MOB_LOOT)) mob.dropStack(old);
        }
    }
    static void onConversion(MobEntity from,MobEntity to) {
        if(from.hasAttached(SADDLE)) {
            ItemStack old=take(from);
            // O zoglin conserva o vínculo, mas não tem assento homologado.
            if(GroundSeat.forType(to.getType())==null) from.dropStack(old);
            else { to.setAttached(SADDLE,old); loaded(to); }
        }
    }
    static boolean gesture(PlayerEntity p,MobEntity m,Hand hand) {
        if(hand!=Hand.MAIN_HAND) return false;
        if(MountArmor.gesture(p,m,hand)) return true;
        if(GroundSeat.forType(m.getType())==null) return false;
        var stack=p.getMainHandStack();
        if (!p.isSneaking() && saddled(m) && Mutation.of(m)==Mutation.FERRABRAS
                && FerrabrasCabin.behind(m,p)) return true;
        return stack.isOf(Items.SADDLE) || (saddled(m) &&
            (p.isSneaking() ? stack.isOf(Items.SHEARS) : stack.isEmpty()));
    }

    /** Chamado por Approach somente para o dono já verificado pelo índice. */
    static ActionResult interact(ServerWorld w,PlayerEntity p,MobEntity m,Hand hand,Progress progress,net.minecraft.util.hit.EntityHitResult hit) {
        GroundSeat seat=GroundSeat.forType(m.getType());
        if(hand!=Hand.MAIN_HAND) return ActionResult.PASS;
        ItemStack held=p.getMainHandStack();
        boolean train=p.isSneaking() && Approach.isGift(species(m),held);
        if(FlightGear.small(m) && p.isSneaking() && held.isEmpty() && p instanceof ServerPlayerEntity owner && Approach.eligible(w,p,m)){
            FlightGear.open(owner,m);
            return ActionResult.SUCCESS;
        }
        if(!train && !gesture(p,m,hand)) return ActionResult.PASS;
        if(!Approach.eligible(w,p,m) || p.hasVehicle() || p.isSleeping()) return reply(p,"unavailable");
        if(MountArmor.gesture(p,m,hand)) return MountArmor.interact(p,m);
        if(p.isSneaking() && held.isOf(Items.SHEARS) && m.hasAttached(SADDLE)) {
            p.getInventory().offerOrDrop(take(m));
            return reply(p,"removed");
        }
        if (seat==null && !MountSkills.supported(m) && !(train && Lineages.diet(species(m))!=null)) return ActionResult.PASS;
        if(!train && seat==GroundSeat.AIR && !FlightGear.ready(m)) {
            if(m.hasAttached(FlightGear.WORN) && !GreatFlightForm.active(m)) return reply(p,"flight_room");
            return reply(p,"flight_size");
        }
        if((!train || seat!=GroundSeat.AIR) && seat != null && (!seat.fits(m) || !seat.ready(m))) return reply(p,"rest");
        if (seat == GroundSeat.DOLPHIN && !Mutation.abissal(m) && !m.isTouchingWater()) return reply(p,"habitat.dolphin");
        if(train) {
            if(progress.friendship()>=GroundSeat.MAX_TRAINING) return reply(p,"trained");
            if(!rules.enabled()) return reply(p,"disabled");
            long now=w.getTime(),next=m.getAttachedOrElse(TRAIN_AFTER,0L);
            if(now<next) return reply(p,"wait",(next-now+19)/20);
            int level=progress.friendship()+1;
            int cost=Training.portions(species(m),progress.friendship());
            if(!p.isCreative() && held.getCount()<cost)
                return reply(p,"train_cost",cost,held.getItem().getName(),level);
            m.setAttached(PROGRESS,new Progress(progress.version(),level,progress.carers()));
            Atlas.event(m,"Afinidade "+level);
            m.setAttached(TRAIN_AFTER,now+Training.waitAfter(level,Powers.form(m)!=null));
            CompanionLife.fed(m,held);
            held.decrementUnlessCreative(cost,p);
            if (!BondGrowth.update(m)) return reply(p,"growth_wait",level);
            return reply(p,"growth",level,BondGrowth.label(m));
        }
        if(progress.friendship()<GroundSeat.LEVEL) return reply(p,"level",progress.friendship());
        if(seat==null) return ActionResult.PASS;
        if(held.isOf(Items.SADDLE)) {
            if(m.hasAttached(SADDLE)) return reply(p,"already");
            m.setAttached(SADDLE,held.copyWithCount(1));
            held.decrementUnlessCreative(1,p);
            loaded(m);
            m.playSound(SoundEvents.ENTITY_HORSE_SADDLE,.65f,1.1f);
            return reply(p,"saddle");
        }
        boolean mech=Mutation.of(m)==Mutation.FERRABRAS;
        if(!m.hasAttached(SADDLE) || (!mech && !held.isEmpty()) || p.isSneaking()) return ActionResult.PASS;
        if(mech && !FerrabrasCabin.behind(m,p)) return reply(p,"mech_rear");
        if(!RidingSpace.fits(m,p,seat)) return reply(p,"ceiling");
        Vec3d eye=p.getEyePos();
        if(p instanceof ServerPlayerEntity rider){
            if(!MountStep.prepare(rider,m,hit,false))return ActionResult.SUCCESS;
        }else if(!p.startRiding(m))return reply(p,"unavailable");
        begin(m,p,seat);
        if(mech && p instanceof ServerPlayerEntity pilot) {
            FerrabrasCabin.enter(m,pilot,eye);
            return ActionResult.SUCCESS;
        }
        return reply(p,"riding");
    }

    static void resume(MobEntity m,PlayerEntity p,GroundSeat seat) {
        begin(m,p,seat);
    }
    private static Session begin(MobEntity m,PlayerEntity p,GroundSeat seat) {
        m.stopMovement();
        m.setJumping(false);
        if (m instanceof SnifferEntity sniffer && !sniffer.isDiggingOrSearching())
            sniffer.startState(SnifferEntity.State.IDLING);
        var session=new Session(p.getUuid(),seat);
        if (Mutation.abissal(m)) session.climb=new SpiderClimb();
        if (Mutation.of(m)==Mutation.FERRABRAS) session.detector=new MetalDetector();
        if (seat==GroundSeat.AIR) session.flight=new Flight(m);
        m.setAttached(SESSION,session);
        return session;
    }
    static void passage(MobEntity m,HarvestPlan plan) {
        var session=m.getAttached(SESSION);
        if (session==null || plan.tunnel()==null || !plan.side().getAxis().isHorizontal()) return;
        session.tunnel=plan.side().getOpposite();
        session.center=plan.lateralCenter();
        session.guideUntil=m.getWorld().getTime()+120;
    }

    // Aberturas pares ficam entre dois blocos. Corrija só o meio bloco de desalinhamento
    // ao avançar em linha reta. O piloto pode assumir o controle lateral a qualquer momento.
    private static void align(MobEntity m,Session s,long now) {
        if (s.tunnel==null) return;
        double angle=Math.abs(MathHelper.wrapDegrees(m.getYaw()-s.tunnel.asRotation()));
        boolean alongZ=s.tunnel.getAxis()==Direction.Axis.Z;
        double offset=s.center-(alongZ ? m.getX() : m.getZ());
        if (now>s.guideUntil || angle>10 || Math.abs(offset)>.66 || Math.abs(s.input.side())>.01
                || s.input.forward()<0) {
            s.tunnel=null;
            return;
        }
        if (s.input.forward()<=.01 || !m.isOnGround()) return;
        Vec3d v=m.getVelocity();
        double adjust=Math.clamp(offset*.27,-.09,.09);
        m.setVelocity(alongZ ? adjust : v.x,v.y,alongZ ? v.z : adjust);
    }

    static boolean approachFloor(MobEntity m,PlayerEntity p){
        var s=m.getAttached(SESSION);
        if(s==null||SharedRide.pilot(m)!=p)return false;
        return s.flight!=null?s.flight.land(m,p):s.climb!=null && s.climb.seekFloor(m);
    }
    static boolean approaching(MobEntity m){
        var s=m.getAttached(SESSION);
        return s!=null && (s.flight!=null?s.flight.approaching():s.climb!=null && s.climb.seeking());
    }
    public static void leave(MobEntity m,Entity rider) {
        SharedRide.leave(m,rider);
        Session s=m.getAttached(SESSION);
        if(s!=null && s.owner.equals(rider.getUuid())) {
            if (s.flight!=null) s.flight.release(m);
            if (s.climb != null) WallPose.clear(m);
            if (s.seat == GroundSeat.DOLPHIN) DolphinPose.clear(m);
            FerrabrasCabin.clear(m);
            m.removeAttached(SESSION);
            m.stopMovement();
            m.setJumping(false);
        }
    }
    public static void input(PlayerEntity p,float side,float ahead,boolean jump) {
        if(!(p.getVehicle() instanceof MobEntity m) || SharedRide.pilot(m)!=p) return;
        var s=m.getAttached(SESSION);
        if(s!=null && !FerrabrasCabin.linking(m) && s.owner.equals(p.getUuid()) && p.isAlive() && !p.isSpectator()) {
            boolean swim=s.seat==GroundSeat.DOLPHIN && !Mutation.walking(m);
            s.input.sample(m.getWorld().getTime(),swim?0:side,ahead,jump && !swim);
        }
    }

    static boolean accelerate(MobEntity m,int level) {
        Session session=m.getAttached(SESSION);
        return session!=null && session.flight!=null && session.flight.accelerate(level);
    }

    public static void flightInput(PlayerEntity pilot,int id,int keys) {
        if (!(pilot.getVehicle() instanceof MobEntity m) || m.getId()!=id || m.getFirstPassenger()!=pilot) return;
        Session session=m.getAttached(SESSION);
        if (session!=null && session.flight!=null && session.owner.equals(pilot.getUuid()))
            session.flight.input(m.getWorld().getTime(),keys);
    }

    public static void dive(PlayerEntity pilot, int vehicleId, boolean held) {
        if (!(pilot.getVehicle() instanceof MobEntity mount) || mount.getId() != vehicleId
                || mount.getFirstPassenger() != pilot || !pilot.isAlive() || pilot.isSpectator()) return;
        Session session = mount.getAttached(SESSION);
        if (session != null && (session.seat == GroundSeat.TURTLE || session.seat == GroundSeat.SPIDER)
                && session.owner.equals(pilot.getUuid())) {
            session.dive = held;
        }
    }

    public static void orientDolphin(PlayerEntity pilot, int id, long pose) {
        if (!(pilot.getVehicle() instanceof MobEntity m) || m.getId() != id || m.getFirstPassenger() != pilot
                || !pilot.isAlive() || pilot.isSpectator()
                || !m.isTouchingWater() && !MountSkills.airborne(m) || m.isInLava()) return;
        Session s = m.getAttached(SESSION);
        if (s != null && s.seat == GroundSeat.DOLPHIN && s.owner.equals(pilot.getUuid()))
            s.requestedPose = pose;
    }

    /** Não informa getControllingPassenger ao cliente. A integração física permanece no servidor. */
    public static boolean drive(MobEntity m) {
        if (m.hasPassengers() && SharedRide.waiting(m) && m.getWorld() instanceof ServerWorld) {
            SharedRide.brake(m);
            return true;
        }
        if(!m.hasPassengers() || !(SharedRide.pilot(m) instanceof PlayerEntity p)
            || !(m.getWorld() instanceof ServerWorld w) || !m.hasAttached(SADDLE)) return false;
        var seat=GroundSeat.forType(m.getType());
        if(seat==null) return false;
        var bond=m.getAttached(RECORD);
        if(bond==null || !bond.ownerId().equals(p.getUuid()) || !consistent(w,m,bond)
            || seat==GroundSeat.AIR && !FlightGear.ready(m) || !seat.fits(m) || !p.isAlive() || p.isSpectator() || p.getWorld()!=w
            || m.getAttachedOrElse(PROGRESS,Progress.INITIAL).friendship()<GroundSeat.LEVEL) {
            p.stopRiding();
            return false;
        }
        // Um login pode restaurar a relação nativa antes do primeiro pacote de direção.
        Session session=m.getAttached(SESSION);
        if(session==null || !session.owner.equals(p.getUuid())) session=begin(m,p,seat);
        if(MountStep.moving(m)){
            SharedRide.brake(m);
            if(seat.swims()||seat==GroundSeat.AIR)m.setVelocity(Vec3d.ZERO);
            return true;
        }
        if (session.detector!=null && p instanceof ServerPlayerEntity pilot) {
            session.detector.tick(w,m,pilot);
            FerrabrasCabin.contacts(w,m,pilot);
            if (FerrabrasCabin.linking(m)) {
                m.stopMovement();
                m.setJumping(false);
                m.setForwardSpeed(0);
                m.setSidewaysSpeed(0);
                return true;
            }
            FerrabrasCabin.clear(m);
        }
        if (session.flight!=null) {
            session.flight.tick(m,p);
            return true;
        }
        Steering input=session.input;
        long now=w.getTime();
        input.advance(now);
        float yaw=p.getYaw();
        boolean inWater = m.isTouchingWater() && !m.isInLava();
        boolean leaping=seat==GroundSeat.DOLPHIN && MountSkills.leaping(m);
        boolean land=Mutation.walking(m);
        if(FrostFrame.is(m) && Powers.frostTime(m,0)>=0 && Powers.frostTime(m,0)<FrostFrame.END){
            m.stopMovement();m.setJumping(false);m.setForwardSpeed(0);m.setSidewaysSpeed(0);
            return true;
        }
        boolean ready = seat.ready(m) && Float.isFinite(yaw) && (seat != GroundSeat.DOLPHIN || inWater || land);
        if (seat == GroundSeat.DOLPHIN && !land) {
            if (session.climb!=null) session.climb.submerge(m);
            if (ready || leaping || Powers.breach(m)) swimDolphin(m, p, session, input.fresh(now),leaping);
            else {
                DolphinPose.clear(m);
                session.orientation = null;
                session.requestedPose = 0;
                m.stopMovement();
                m.setJumping(false);
            }
            return true;
        }
        if (land) {
            if (session.orientation!=null) {
                DolphinPose.clear(m);
                session.orientation=null;
                Vec3d drift=m.getVelocity();
                double brake=Math.min(1,.34/Math.max(.001,drift.horizontalLength()));
                m.setVelocity(drift.x*brake,drift.y,drift.z*brake);
            }
            session.requestedPose=0;
            m.setPitch(0);
            seat=GroundSeat.SPIDER;
        }
        if (Powers.steer(m,p,session.climb)) return true;
        if (session.climb!=null) {
            if (MountStep.seeking(p,m) && session.climb.descend(m,p,input))return true;
            if (!land && SpiderSilk.tick(m,p,input,session.dive,session.climb)) return true;
            if (!SpiderSilk.attached(m) && session.climb.update(m,p,input,now)) return true;
        }
        if(ready) {
            float turn = seat == GroundSeat.IRON_GOLEM ? 16f : 32f;
            float angle=MathHelper.stepUnwrappedAngleTowards(m.getYaw(),yaw,turn);
            m.setYaw(angle);
            m.setHeadYaw(angle);
            m.setBodyYaw(angle);
        }
        m.setJumping(false);
        if (ready) align(m,session,now);
        m.setMovementSpeed(seat.speed*Powers.pace(m));
        m.setUpwardSpeed(0);
        m.setForwardSpeed(ready ? input.forward() : 0);
        m.setSidewaysSpeed(ready ? input.side() : 0);
        if (inWater && seat.swims()) {
            swimTurtle(m, session, ready && input.fresh(now));
            return true;
        }
        if (!inWater) session.waterSince = -1;
        else if (session.waterSince < 0) session.waterSince = now;
        if (inWater && seat == GroundSeat.PANDA) {
            long remaining=PANDA_FLOAT_TICKS-(now-session.waterSince);
            if (remaining>0 && remaining<=40 && remaining%6==0) {
                w.spawnParticles(net.minecraft.particle.ParticleTypes.BUBBLE,m.getX(),m.getY()+m.getHeight()*.39,
                    m.getZ(),5,m.getWidth()*.29,.06,m.getWidth()*.29,.04);
            }
            if (now - session.waterSince < PANDA_FLOAT_TICKS) keepPandaPartlySubmerged(m, p, seat);
        } else if (ready && inWater && input.jumpHeld()) {
            Vec3d velocity = m.getVelocity();
            double lift = Math.min(.14, Math.max(0, .14 - velocity.y));
            if (lift > 0 && RidingSpace.clip(m, p, seat, new Vec3d(0, lift, 0)).y == lift) {
                m.setVelocity(velocity.add(0, lift, 0));
            }
        }
        if(input.takeJump(now,ready && m.isOnGround() && !inWater && !m.isInLava())) {
            double lift=Powers.boost(m)?1.34:seat.impulse;
            Vec3d jump=new Vec3d(0,lift,0);
            if(RidingSpace.clip(m,p,seat,jump).y==lift) {
                Vec3d v=m.getVelocity();
                m.setVelocity(v.x,lift,v.z);
                m.velocityDirty=true;
            }
        }
        return true;
    }

    private static void swimDolphin(MobEntity m, PlayerEntity p, Session s, boolean fresh,boolean leaping) {
        if (s.orientation == null) s.orientation = DolphinPose.level(m.bodyYaw);
        if (s.requestedPose != 0) {
            Quaternionf requested = DolphinPose.unpack(s.requestedPose);
            s.requestedPose = 0;
            if (requested != null && DolphinPose.fits(m, p, requested)) s.orientation = requested;
        }
        DolphinPose.publish(m, s.orientation);
        Vec3d forward = DolphinPose.forward(s.orientation);
        float yaw = DolphinPose.yaw(forward, m.getYaw());
        m.setYaw(yaw);
        m.setHeadYaw(yaw);
        m.setBodyYaw(yaw);
        // A rotação completa já é aplicada ao modelo e à sela no cliente.
        m.setPitch(0);
        m.setJumping(false);
        m.setMovementSpeed(0);
        m.setForwardSpeed(0);
        m.setSidewaysSpeed(0);
        m.setUpwardSpeed(0);
        if(Powers.breach(m)){
            double lift=Powers.breachLift(m);
            var velocity=Vec3d.fromPolar(0,yaw).multiply(.18).add(0,lift,0);
            m.setVelocity(RidingSpace.clip(m,p,GroundSeat.DOLPHIN,velocity));
            m.fallDistance=0;m.velocityDirty=true;
            return;
        }
        if (leaping) return;
        double speed = (.65 + .09 * MountCargo.level(m))*Powers.pace(m);
        double drive = fresh ? s.input.forward() : 0;
        if (MountSkills.dash(m) && fresh) drive = 1.4;
        if (Powers.frenzy(m)) {
            if(Powers.braking(m,drive))drive=0;
            else {drive=1; speed*=1.58;}
        }
        if(Mutation.of(m)==Mutation.MOSASSAURO){
            float dash=EpicTiming.window(Powers.huntTime(m,0),-3,1,5,11);
            drive=MathHelper.lerp(dash,drive,1.62);
        }
        Vec3d intent = forward.multiply(drive * speed);
        // Compensa a tendência natural do golfinho de afundar .005 bloco por tick.
        Vec3d v = m.getVelocity();
        if (m.getTarget() == null) v = v.add(0, .005, 0);
        Vec3d glide = v.lerp(intent, .32);
        double rise = Math.max(0, m.getFluidHeight(FluidTags.WATER) - .16);
        // Ao nadar contra uma margem de um bloco, deixe a física subir o último trecho.
        boolean bank=Mutation.abissal(m) && m.horizontalCollision && drive>0 && forward.y>-.2
            && m.getFluidHeight(FluidTags.WATER)<=1.01 && !m.isSubmergedInWater();
        m.setVelocity(glide.x, bank?Math.max(.24,glide.y):Math.min(rise, glide.y), glide.z);
    }

    private static void swimTurtle(MobEntity mob, Session session, boolean pilotReady) {
        Steering input = session.input;
        double speed = .25 + .02 * MountCargo.level(mob);
        double sideways = pilotReady ? input.side() * speed : 0;
        double ahead = pilotReady ? input.forward() * speed : 0;
        Vec3d intent = new Vec3d(sideways, 0, ahead).rotateY(-mob.getYaw() * (float)(Math.PI / 180));
        Vec3d glide = mob.getVelocity().lerp(intent, .28);
        double vertical = 0;
        if (pilotReady && input.jumpHeld()) {
            double depth = mob.getFluidHeight(FluidTags.WATER);
            vertical = Math.clamp(depth - .16, 0, .14);
        } else if (pilotReady && session.dive) {
            vertical = -.12;
        }
        // A viagem aquática original aplica arrasto e colisão à velocidade resultante.
        mob.setForwardSpeed(0);
        mob.setSidewaysSpeed(0);
        mob.setVelocity(glide.x, vertical, glide.z);
    }

    private static void keepPandaPartlySubmerged(MobEntity mob, PlayerEntity pilot, GroundSeat seat) {
        double depth = mob.getFluidHeight(FluidTags.WATER);
        double targetDepth = mob.getHeight() * .55;
        double verticalSpeed = Math.clamp((depth - targetDepth) * .25, -.08, .12);
        Vec3d allowed = RidingSpace.clip(mob, pilot, seat, new Vec3d(0, verticalSpeed, 0));
        Vec3d velocity = mob.getVelocity();
        mob.setVelocity(velocity.x, allowed.y, velocity.z);
    }

    public static boolean active(MobEntity mob) {
        return mob.hasPassengers() && mob.hasAttached(SESSION);
    }
    public static Vec3d constrain(MobEntity m,Vec3d motion) {
        if (m.hasAttached(SESSION) || SharedRide.waiting(m)) {
            GroundSeat seat=GroundSeat.forType(m.getType());
            if (seat!=null) for (var rider:m.getPassengerList())
                if (rider instanceof PlayerEntity p) motion=RidingSpace.clip(m,p,seat,motion);
        }
        return motion;
    }
}
