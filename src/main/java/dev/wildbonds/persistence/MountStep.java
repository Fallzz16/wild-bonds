package dev.wildbonds.persistence;

import dev.wildbonds.mount.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.CamelEntity;
import net.minecraft.registry.tag.FluidTags;
import dev.wildbonds.network.SaddleInput;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.entity.*;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.*;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.*;
import static net.minecraft.util.math.MathHelper.*;

/** The vehicle owns movement throughout. Ground, stirrup and seat are all in feet coordinates. */
public record MountStep(int mount, long start, int side, Vec3d ground, Vec3d base, Vec3d seat,
                        float from, int to, int duration,float heading) {
    public MountStep(int mount,long start,int side,Vec3d ground,Vec3d base,Vec3d seat,int from,int to,int duration){
        this(mount,start,side,ground,base,seat,from,to,duration,0);
    }
    public static void steady(MobEntity h,MountStep step){
        h.setVelocity(Vec3d.ZERO);
        h.setYaw(step.heading);
        h.setBodyYaw(step.heading);
        h.setHeadYaw(step.heading);
    }
    public static final int END=22;
    private static final PacketCodec<RegistryByteBuf,MountStep> CODEC=PacketCodec.ofStatic((b,s)->{
        b.writeVarInt(s.mount); b.writeVarLong(s.start); b.writeByte(s.side);
        b.writeVec3d(s.ground); b.writeVec3d(s.base); b.writeVec3d(s.seat);
        b.writeFloat(s.from); b.writeByte(s.to); b.writeByte(s.duration); b.writeFloat(s.heading);
    },b->new MountStep(b.readVarInt(),b.readVarLong(),b.readByte(),b.readVec3d(),b.readVec3d(),
        b.readVec3d(),b.readFloat(),b.readByte(),b.readByte(),b.readFloat()));
    private static final AttachmentType<MountStep> STEP=AttachmentRegistry.<MountStep>builder()
        .syncWith(CODEC,AttachmentSyncPredicate.all()).buildAndRegister(Identifier.of("wildbonds","mount_step"));
    private static final AttachmentType<Integer> SIDE=AttachmentRegistry.<Integer>builder()
        .buildAndRegister(Identifier.of("wildbonds","stirrup_side"));
    private static final AttachmentType<Long> RETRY=AttachmentRegistry.<Long>builder()
        .buildAndRegister(Identifier.of("wildbonds","stirrup_retry"));
    private record Request(int mount,long pressed,boolean seeking){}
    private static final AttachmentType<Request> REQUEST=AttachmentRegistry.create(Identifier.of("wildbonds","safe_landing"));
    static boolean seeking(PlayerEntity p,MobEntity h){
        var r=p.getAttached(REQUEST);
        return r!=null && r.mount==h.getId() && r.seeking;
    }
    private static boolean exposed(MobEntity h){
        return WallPose.get(h)!=null || RideForm.of(h).wings() && (Flight.below(h) ||
            !h.getWorld().getBlockCollisions(h,h.getBoundingBox().offset(0,-.12,0)).iterator().hasNext());
    }
    public static boolean nativeMount(MobEntity m) {
        return (m instanceof AbstractHorseEntity || m.getType()==EntityType.PIG || m.getType()==EntityType.STRIDER)
            && (Mutation.of(m)!=null || Atlas.companion(m));
    }
    public static boolean supported(Entity e) {
        return e instanceof MobEntity m && (GroundMounts.saddled(m) || nativeMount(m));
    }
    public static boolean moving(MobEntity m){
        for(var rider:m.getPassengerList())if(on(rider,m)!=null)return true;
        return false;
    }
    public static MountStep of(Entity p){return p.getAttached(STEP);}
    public static MountStep on(Entity rider,Entity h){
        var s=of(rider);
        return s!=null && s.mount==h.getId()?s:null;
    }
    public static boolean gesture(PlayerEntity p,Entity e,Hand hand){
        return hand==Hand.MAIN_HAND && !p.isSneaking() && !p.hasVehicle() && p.getMainHandStack().isEmpty()
            && e instanceof MobEntity m && nativeMount(m) && !m.isBaby()
            && (m instanceof CamelEntity || (m instanceof AbstractHorseEntity horse?horse.isTame():
                m instanceof Saddleable saddle && saddle.isSaddled()));
    }
    public static float ramp(float a,float b,float t){
        float x=clamp((t-a)/(b-a),0,1);
        return x*x*(3-2*x);
    }
    // The world clock can be corrected in either direction by a time packet.
    // Keep the passenger anchor, creature and rider on one monotone local timeline.
    private static long clientTick;
    private static final java.util.Map<MountStep,Clock> clocks=new java.util.WeakHashMap<>();
    public static void advanceClock(){clientTick++;}
    private static final class Clock {
        long tick=clientTick;
        float elapsed, rate=1;
        Clock(long serverAge){elapsed=Math.max(0,serverAge<=3?0:serverAge);}
        float sample(long serverAge,float dt){
            if(clientTick!=tick){
                elapsed+=rate*(clientTick-tick);
                tick=clientTick;
                rate=1+clamp((serverAge-elapsed)*.16f,-.1f,.1f);
            }
            return elapsed+dt*rate;
        }
    }
    public float phase(Entity h,float dt) {
        var world=h.getWorld();
        long age=world.getTime()-start;
        float elapsed=world.isClient?clocks.computeIfAbsent(this,k->new Clock(age)).sample(age,dt):age+dt;
        // Reserve the last samples for weight settling. The network can clear
        // the attachment before the next passenger tick gets to sample its end.
        float settle=from!=0&&from!=END?.5f:Math.min(1.85f,duration*.06f);
        float x=clamp(elapsed/Math.max(1,duration-settle),0,1);
        return lerp(from!=0&&from!=END?travel(0,1,x):x,from,(float)to);
    }
    // Integrate a smooth acceleration/deceleration profile. Most of a large
    // transfer is travelled at a steady pace instead of one very fast midpoint.
    public static float travel(float a,float b,float t){
        float x=clamp((t-a)/(b-a),0,1);
        float u=Math.min(x,1-x), edge=.225f;
        float k=u/edge;
        float y=(u<edge?edge*k*k*k*(1-.5f*k):u-edge*.5f)/(1-edge);
        return x>.5f?1-y:y;
    }
    public boolean down(){return to==0;}
    public boolean high(){return ground.y-base.y>.65;}
    public static Vec3d across(MobEntity h){
        return new Vec3d(1,0,0).rotateY(-h.bodyYaw*RADIANS_PER_DEGREE);
    }
    public Vec3d feet(MobEntity h,Vec3d saddle,float t) {
        return RideForm.of(h).path(this,h,saddle,t);
    }
    public Vec3d anchor(MobEntity h,Entity p,Vec3d normal) {
        var offset=p.getVehicleAttachmentPos(h);
        return feet(h,normal.subtract(offset),phase(h,0)).add(offset);
    }
    private static Box shape(PlayerEntity p,Vec3d v){
        return p.getDimensions(EntityPose.STANDING).getBoxAt(v).contract(.0001);
    }
    private static boolean clear(PlayerEntity p,Box b,boolean wet){
        var w=p.getWorld();
        return RidingSpace.loaded(w,b) && b.minY>=w.getBottomY() && b.maxY<=w.getTopY()
            && w.isSpaceEmpty(p,b) && (wet?!RidingSpace.touchesLava(w,b):!w.containsFluid(b));
    }
    private static boolean firm(PlayerEntity p,Vec3d v){
        var w=p.getWorld(); var b=shape(p,v);
        var block=BlockPos.ofFloored(v.add(0,-.05,0));
        return clear(p,b,false) && w.getFluidState(block).isEmpty()
            && !EntityType.PLAYER.isInvalidSpawn(w.getBlockState(block))
            && w.getBlockCollisions(p,b.offset(0,-.06,0)).iterator().hasNext();
    }
    private static boolean water(MobEntity h){
        return h.isTouchingWater() && RideForm.of(h).aquatic();
    }
    private static boolean supportedAt(PlayerEntity p,MobEntity h,Vec3d v){
        var w=p.getWorld();
        return firm(p,v) || water(h)&&clear(p,shape(p,v),true)
            && (w.getFluidState(BlockPos.ofFloored(v)).isIn(FluidTags.WATER)
             || w.getFluidState(BlockPos.ofFloored(v.add(0,-.18,0))).isIn(FluidTags.WATER));
    }
    private boolean sweep(PlayerEntity p,MobEntity h,float a,float b){
        var rest=h.getPos().add(seat);
        var prev=shape(p,feet(h,rest,a));
        int steps=Math.max(1,(int)Math.ceil(Math.abs(b-a)*2));
        for(int i=1;i<=steps;i++){
            var now=shape(p,feet(h,rest,lerp((float)i/steps,a,b)));
            if(!clear(p,prev.union(now),water(h)))return false;
            prev=now;
        }
        return true;
    }
    private static ActionResult warn(PlayerEntity p,String key){
        p.sendMessage(Text.translatable("wildbonds.stirrup."+key),true);
        return ActionResult.SUCCESS;
    }
    private static MountStep create(PlayerEntity p,MobEntity h,Vec3d floor,int side,boolean exit){
        var seat=h.getPassengerRidingPos(p).subtract(p.getVehicleAttachmentPos(h)).subtract(h.getPos());
        var form=RideForm.of(h);
        int ticks=exit?form.down:form.up;
        double rise=h.getY()+seat.y-floor.y;
        if(form==RideForm.SHELL)ticks=exit?32:rise<=.15?20:39;
        else if(form==RideForm.PALM)ticks=exit?34:37;
        else if(form==RideForm.CROWN)ticks=40;
        else if(form==RideForm.CABIN)ticks=exit?32:37;
        else if(Mutation.of(h)==Mutation.CACHARONTE)ticks=40;
        else if(form.wings())ticks=exit?23:25;
        else {
            // An offset approach and a tall saddle both need real stepping time.
            double distance=floor.subtract(h.getPos().add(seat)).horizontalLength();
            double extra=Math.max(0,distance-h.getWidth()*.5-.55);
            ticks=Math.min(40,ticks+(int)Math.ceil(extra*4+Math.max(0,rise-1.2)*2));
        }
        return new MountStep(h.getId(),h.getWorld().getTime(),side,floor,h.getPos(),seat,
            exit?END:0,exit?0:END,ticks,h.bodyYaw);
    }
    public static ActionResult board(ServerPlayerEntity p,MobEntity h,EntityHitResult hit) {
        return prepare(p,h,hit,false)?ActionResult.SUCCESS:ActionResult.FAIL;
    }
    /** Called only after the appropriate ownership, gear and seat checks. */
    static boolean prepare(ServerPlayerEntity p,MobEntity h,EntityHitResult hit,boolean paired){
        boolean camel=h instanceof CamelEntity && h.getPassengerList().size()==1;
        if(moving(h) || h.hasPassengers()&&!paired&&!camel || of(p)!=null&&!of(p).terminal()){
            warn(p,"busy");return false;
        }
        if(!Approach.inReach(p.getServerWorld(),p,h)||p.hasVehicle()||p.isSleeping()||!supportedAt(p,h,p.getPos())){
            warn(p,"near");return false;
        }
        var form=RideForm.of(h);
        if(form==RideForm.HORSE && !h.getWorld().getBlockCollisions(h,h.getBoundingBox().offset(0,-.06,0)).iterator().hasNext()){
            warn(p,"near");return false;
        }
        var axis=across(h);
        double lateral=p.getPos().subtract(h.getPos()).dotProduct(axis);
        double pick=hit!=null && h.getBoundingBox().expand(.25).contains(hit.getPos())
            ?hit.getPos().subtract(h.getPos()).dotProduct(axis):0;
        int side=(Math.abs(pick)<.15||Math.abs(lateral)<.22?lateral:pick)<0?-1:1;
        if(form==RideForm.PALM)side=1;
        // An opposite-face hit must never drag the rider through the animal.
        if(form!=RideForm.PALM && form!=RideForm.CABIN && side*lateral<-.15)side=-side;
        if((form==RideForm.HORSE && side*lateral<.25) ||
                p.getPos().subtract(h.getPos()).horizontalLength()>Math.max(2.12,h.getWidth()*.72+1.1)){
            warn(p,"near");return false;
        }
        var s=create(p,h,p.getPos(),side,false);
        if(!s.sweep(p,h,0,END)){
            if(form==RideForm.HORSE && !h.hasPassengers()){
                Vec3d move=axis.multiply(-side*.36);
                Box dest=h.getBoundingBox().offset(move);
                var w=h.getWorld();
                if(RidingSpace.loaded(w,dest) && w.isSpaceEmpty(h,dest.union(h.getBoundingBox()))
                        && w.getBlockCollisions(h,dest.offset(0,-.06,0)).iterator().hasNext()
                        && !w.containsFluid(dest.offset(0,-.06,0))) {
                    h.getNavigation().stop(); h.addVelocity(move.multiply(.38));
                }
            }
            warn(p,"blocked");return false;
        }
        if(nativeMount(h))SharedRide.brake(h);
        else h.getNavigation().stop();
        if(h instanceof AbstractHorseEntity horse)horse.setEatingGrass(false);
        p.setAttached(STEP,s);
        if(!p.startRiding(h,paired)){
            p.removeAttached(STEP);warn(p,"busy");return false;
        }
        steady(h,s);
        p.setAttached(SIDE,side);
        p.removeAttached(RETRY);
        p.removeAttached(REQUEST);
        return true;
    }
    private static Vec3d landing(PlayerEntity p,MobEntity h,int side){
        var w=h.getWorld();
        var axis=across(h);
        double forward=h.getPassengerRidingPos(p).subtract(h.getPos()).dotProduct(axis.rotateY(-HALF_PI));
        for(double shift:new double[]{forward,forward-.66,forward+.66,0}) {
            var v=h.getPos().add(axis.multiply(side*(Math.max(h.getWidth()*.5,RideForm.of(h)==RideForm.SHELL?.50*h.getScale():0)+.53))).add(axis.rotateY(-HALF_PI).multiply(shift));
            if(water(h)){
                for(double lift:new double[]{.15,.65,-.25,1.1}){
                    var swim=v.add(0,lift,0);
                    if(!shape(p,swim).intersects(h.getBoundingBox()) && supportedAt(p,h,swim))return swim;
                }
            }
            for(int dy:new int[]{0,1,-1}){
                var pos=BlockPos.ofFloored(v).up(dy);
                if(!w.isChunkLoaded(pos))continue;
                var floor=Dismounting.findRespawnPos(EntityType.PLAYER,w,pos,true);
                if(floor==null)continue;
                var feet=new Vec3d(v.x,floor.y,v.z);
                if(!shape(p,feet).intersects(h.getBoundingBox()) && firm(p,feet))return feet;
            }
        }
        return null;
    }
    public static void exit(ServerPlayerEntity p,MobEntity h){
        long now=h.getWorld().getTime();
        if(p.getVehicle()!=h||!supported(h)||of(p)!=null||moving(h))return;
        if(exposed(h)){
            var request=p.getAttached(REQUEST);
            if(request!=null && request.mount==h.getId() && now-request.pressed>=1 && now-request.pressed<=8){
                p.removeAttached(REQUEST);
                if(clear(p,shape(p,p.getPos()),false)){
                    var at=p.getPos();
                    p.setAttached(STEP,new MountStep(h.getId(),now,1,at,h.getPos(),Vec3d.ZERO,0,0,1));
                    p.stopRiding();
                }else warn(p,"blocked");
                return;
            }
            if(request!=null && request.mount==h.getId() && now-request.pressed<1)return;
            boolean started=GroundMounts.approachFloor(h,p);
            p.setAttached(REQUEST,new Request(h.getId(),now,started));
            warn(p,started?"land":"air");
            return;
        }
        if(p.getAttachedOrElse(RETRY,0L)>now)return;
        p.removeAttached(REQUEST);
        p.setAttached(RETRY,now+10);
        int side=p.getAttachedOrElse(SIDE,1);
        for(int sign:new int[]{side,-side}){
            var v=landing(p,h,sign);
            if(v==null)continue;
            var s=create(p,h,v,sign,true);
            if(s.sweep(p,h,END,0)){
                SharedRide.brake(h);
                steady(h,s);
                p.setAttached(STEP,s);
                return;
            }
        }
        warn(p,"floor");
    }
    private static void release(ServerPlayerEntity p,MobEntity h,MountStep s){
        if(!supportedAt(p,h,s.ground)||shape(p,s.ground).intersects(h.getBoundingBox())){
            Vec3d other=landing(p,h,s.side);
            if(other==null)other=landing(p,h,-s.side);
            if(other==null){p.removeAttached(STEP);warn(p,"floor");return;}
            p.setAttached(STEP,new MountStep(s.mount,s.start,s.side,other,s.base,s.seat,s.from,0,s.duration,s.heading));
        }
        // Leave the terminal frame attached through the passenger-list packet. An observer
        // otherwise sees the native seat again while the detach is still in transit.
        var end=of(p);
        p.setAttached(STEP,new MountStep(end.mount,h.getWorld().getTime(),end.side,end.ground,end.base,end.seat,0,0,1));
        p.stopRiding();
    }
    public static void cancel(ServerPlayerEntity p,boolean rewind) {
        var s=of(p);
        if(s==null||s.terminal())return;
        if(!(p.getVehicle() instanceof MobEntity h)||h.getId()!=s.mount){p.removeAttached(STEP);return;}
        int dest=s.from==END||s.to==END&&s.from!=0?END:0;
        float t=s.phase(h,0);
        if(rewind&&s.from!=0&&s.from!=END)return;
        if(rewind && t!=dest && s.sweep(p,h,t,dest)){
            p.setAttached(STEP,new MountStep(s.mount,h.getWorld().getTime(),s.side,s.ground,s.base,s.seat,
                t,dest,clamp((int)Math.ceil(s.duration*Math.abs(t-dest)/END*.85),4,34),s.heading));
        }else if(dest==0)release(p,h,s);
        else p.removeAttached(STEP);
    }
    private boolean terminal(){return from==0 && to==0;}
    private static void tick(ServerPlayerEntity p,MountStep s) {
        // Damage can interrupt before the tracker flushes, including during the same server tick.
        if(s.terminal()){
            long age=p.getWorld().getTime()-s.start;
            if(age<0 || age>=2 || p.hasVehicle())p.removeAttached(STEP);
            return;
        }
        if(!(p.getVehicle() instanceof MobEntity h) || h.getId()!=s.mount || !p.isAlive() || !h.isAlive()){
            p.removeAttached(STEP);return;
        }
        steady(h,s);
        long elapsed=h.getWorld().getTime()-s.start;
        float t=s.phase(h,0);
        if(elapsed<0||elapsed>40||!supported(h)||h.getPos().squaredDistanceTo(s.base)>1
                || !s.sweep(p,h,t,s.phase(h,1))
                || (s.to==0 || s.from==0) && !supportedAt(p,h,s.ground)
                || (s.from==0 || s.from==END) && !p.canSee(h)){
            boolean reversible=elapsed>=0 && elapsed<=40 && supported(h)
                && h.getPos().squaredDistanceTo(s.base)<.01 && (s.from==0 || s.from==END)
                && (s.from==END || supportedAt(p,h,s.ground));
            cancel(p,reversible);warn(p,"blocked");return;
        }
        if(elapsed==4 && s.from==0)
            h.getWorld().playSound(null,h.getBlockPos(),SoundEvents.ITEM_ARMOR_EQUIP_LEATHER.value(),SoundCategory.PLAYERS,.38f,1.18f);
        if(elapsed>=s.duration){
            if(s.down())release(p,h,s);
            else p.removeAttached(STEP);
            if(s.from==END||s.from==0)
                h.getWorld().playSound(null,p.getBlockPos(),water(h)?SoundEvents.ENTITY_PLAYER_SPLASH:s.down()?p.getSteppingBlockState().getSoundGroup().getStepSound():
                    SoundEvents.ENTITY_HORSE_SADDLE,SoundCategory.PLAYERS,.4f,.94f);
        }
    }
    static void register(){
        SaddleInput.register();
        ServerTickEvents.END_SERVER_TICK.register(server->{
            for(var p:server.getPlayerManager().getPlayerList()){
                var s=of(p);if(s!=null)tick(p,s);
                var r=p.getAttached(REQUEST);
                if(r==null)continue;
                if(!(p.getVehicle() instanceof MobEntity h)||r.mount!=h.getId()){
                    p.removeAttached(REQUEST);continue;
                }
                long age=h.getWorld().getTime()-r.pressed;
                if(age>225 || age<0 || !r.seeking && age>8){
                    p.removeAttached(REQUEST);
                    if(r.seeking)warn(p,"floor");
                }else if(r.seeking && !exposed(h) && age>2 && h.getVelocity().horizontalLength()<.11){
                    p.removeAttached(REQUEST);exit(p,h);
                }else if(r.seeking && age>10 && !GroundMounts.approaching(h)){
                    p.removeAttached(REQUEST);warn(p,"floor");
                }
            }
        });
        ServerLivingEntityEvents.AFTER_DAMAGE.register((e,source,base,taken,shield)->{
            if(taken<=0||shield)return;
            if(e instanceof ServerPlayerEntity p)cancel(p,true);
            else for(var rider:e.getPassengerList())if(rider instanceof ServerPlayerEntity p && on(p,e)!=null)cancel(p,true);
        });
        ServerPlayConnectionEvents.DISCONNECT.register((handler,server)->cancel(handler.player,false));
    }
}
