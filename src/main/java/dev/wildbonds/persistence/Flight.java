package dev.wildbonds.persistence;

import dev.wildbonds.mount.*;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.BatEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import org.joml.Quaternionf;

public final class Flight {
    private static final AttachmentType<Boolean> UNDER=AttachmentRegistry.<Boolean>builder()
        .syncWith(PacketCodecs.BOOL,AttachmentSyncPredicate.all()).buildAndRegister(Identifier.of("wildbonds","under_perch"));
    private final Quaternionf pose;
    private int keys;
    private long sample=-1, nextSearch;
    private boolean toggle, parked, ceiling;
    private BlockPos support;
    private int approachTicks,boostTicks;

    boolean accelerate(int level) {
        if(support!=null || toggle || (keys&128)==0) return false;
        boostTicks=16+4*level;
        return true;
    }
    private float pitchRate, rollRate, yawRate;

    static void register(){}
    Flight(MobEntity m) {
        pose=DolphinPose.level(m.getYaw());
        if(m instanceof BatEntity bat) bat.setRoosting(false);
        m.removeAttached(UNDER);
    }
    public static boolean below(MobEntity m){return m.getAttachedOrElse(UNDER,false);}
    void input(long tick,int bits){
        if(tick<sample)return;
        sample=tick;
        keys=bits;
        toggle|=(bits&64)!=0;
    }
    private int axis(int positive,int negative){
        return ((keys & positive)!=0?1:0)-((keys & negative)!=0?1:0);
    }
    private void note(PlayerEntity p,String key){
        p.sendMessage(Text.translatable("wildbonds.flight."+key,Text.keybind("key.wildbonds.land")),true);
    }
    void release(MobEntity m){
        m.removeAttached(UNDER);
        DolphinPose.clear(m);
        if(m instanceof BatEntity bat && parked && ceiling) bat.setRoosting(true);
    }
    private Vec3d destination(MobEntity m,BlockPos block,boolean roof) {
        return new Vec3d(block.getX()+.5,roof?block.getY()-m.getHeight()-.004:block.getY()+1.003,block.getZ()+.5);
    }
    private boolean suitable(MobEntity m,PlayerEntity p,BlockPos block,boolean roof){
        var w=m.getWorld();
        if(!w.isChunkLoaded(block) || !w.getBlockState(block).isSideSolidFullSquare(w,block,roof?Direction.DOWN:Direction.UP)
                || !w.getFluidState(block).isEmpty())return false;
        var state=w.getBlockState(block);
        if(state.isOf(net.minecraft.block.Blocks.MAGMA_BLOCK) || state.isOf(net.minecraft.block.Blocks.CACTUS)
                || state.getBlock() instanceof net.minecraft.block.CampfireBlock)return false;
        var offset=destination(m,block,roof).subtract(m.getPos());
        Box animal=m.getBoundingBox().offset(offset);
        var feet=roof ? destination(m,block,true).add(0,-p.getHeight(),0)
            : m.getPos().add(offset).add(0,GreatFlightForm.seatHeight(m),0).subtract(p.getVehicleAttachmentPos(m));
        Box volume=animal.union(p.getDimensions(EntityPose.STANDING).getBoxAt(feet)).contract(.001);
        return w.isRegionLoaded(BlockPos.ofFloored(volume.minX,volume.minY,volume.minZ),BlockPos.ofFloored(volume.maxX,volume.maxY,volume.maxZ))
            && w.getWorldBorder().contains(volume) && w.isSpaceEmpty(m,volume) && !w.containsFluid(volume);
    }
    private boolean find(MobEntity m,PlayerEntity p,boolean roof){
        BlockPos origin=m.getBlockPos();
        double best=Double.POSITIVE_INFINITY;
        for(int dx=-4;dx<=4;dx++) for(int dz=-4;dz<=4;dz++) for(int dy=0;dy<=24;dy++){
            BlockPos b=origin.add(dx,roof?dy:-dy,dz);
            double distance=destination(m,b,roof).squaredDistanceTo(m.getPos());
            if(distance<best && suitable(m,p,b,roof)){support=b;best=distance;}
        }
        if(support==null)return false;
        ceiling=roof;
        approachTicks=0;
        return true;
    }
    boolean land(MobEntity m,PlayerEntity p){
        toggle=false;
        if(support!=null&&!ceiling)return true;
        if(below(m)){
            var above=p.getDimensions(EntityPose.STANDING).getBoxAt(m.getPos().add(0,GreatFlightForm.seatHeight(m),0));
            if(!m.getWorld().isSpaceEmpty(p,above))return false;
        }
        var previous=support;
        support=null;
        if(!find(m,p,false)){
            support=previous;
            return false;
        }
        parked=false;
        m.removeAttached(UNDER);
        return true;
    }
    boolean approaching(){return support!=null;}
    void tick(MobEntity m,PlayerEntity p){
        long now=m.getWorld().getTime();
        if(now-sample>8)keys=0;
        boolean balloon=m.getType()==EntityType.GHAST;
        if(toggle){
            toggle=false;
            boostTicks=0;
            if(support!=null || parked){
                if(parked&&!ceiling&&GroundForage.canWalk(m))pose.set(DolphinPose.level(m.getYaw())).rotateX(-.38f);
                parked=false;support=null;
                note(p,"manual");
            }else if(now>=nextSearch){
                nextSearch=now+12;
                if(!(m instanceof BatEntity && find(m,p,true)) && !find(m,p,false))note(p,"no_site");
                else note(p,"approach");
            }
        }
        // A sela retorna ao dorso apenas quando há espaço para o piloto.
        Vec3d intent=Vec3d.ZERO;
        if(parked&&!ceiling&&GroundForage.canWalk(m)){
            float yaw=m.getYaw()+axis(16,32)*5f+axis(8,4)*3f;
            pose.set(DolphinPose.level(yaw));
            var step=DolphinPose.forward(pose).multiply(axis(1,2)*.16);
            var stride=GroundForage.path(m,step)?step:Vec3d.ZERO;
            intent=new Vec3d(stride.x,-.075,stride.z);
            if(m.isTouchingWater()||(!m.isOnGround()&&m.getY()<support.getY()+.75)){
                support=null;parked=false;intent=new Vec3d(0,.17,0);
            }
        }else if(support!=null){
            if(!suitable(m,p,support,ceiling) || (!parked && ++approachTicks>220)){
                support=null;parked=false;note(p,"no_site");
            }else{
                Vec3d delta=destination(m,support,ceiling).subtract(m.getPos());
                if(ceiling && !below(m)){
                    Box under=p.getDimensions(EntityPose.STANDING).getBoxAt(m.getPos().add(0,-p.getHeight(),0));
                    if(m.getWorld().isSpaceEmpty(p,under))m.setAttached(UNDER,true);
                }
                Quaternionf target=DolphinPose.level(m.getYaw());
                if(ceiling && below(m))target.rotateZ((float)Math.PI);
                pitchRate=yawRate=rollRate=0;
                pose.slerp(target,parked?.32f:.18f);
                intent=delta.multiply(Math.min(.35,.28/Math.max(.01,delta.length())));
                if(!parked && delta.length()<.08){parked=true;note(p,ceiling?"perched":"landed");}
            }
        }else{
            if(below(m)){
                Box above=p.getDimensions(EntityPose.STANDING).getBoxAt(m.getPos().add(0,m.getHeight(),0));
                if(m.getWorld().isSpaceEmpty(p,above)){m.removeAttached(UNDER);ceiling=false;}
            }
            float pitch=axis(1,2), yaw=axis(4,8), roll=axis(16,32);
            pitchRate=MathHelper.lerp(.28f,pitchRate,pitch*2.8f);
            yawRate=MathHelper.lerp(.28f,yawRate,yaw*2.4f);
            rollRate=MathHelper.lerp(.28f,rollRate,roll*5.5f);
            pose.rotateY(yawRate*DolphinPose.RAD);
            if(!balloon)pose.rotateX(pitchRate*DolphinPose.RAD).rotateZ(rollRate*DolphinPose.RAD);
            pose.normalize();
            double speed=balloon?.20:m.getType()==EntityType.PHANTOM?.55:m.getType()==EntityType.PARROT?.41:.30;
            if(boostTicks>0) {
                speed*=1+.48*Math.min(1,boostTicks/7.0);
                boostTicks--;
            }
            if((keys&128)!=0)intent=DolphinPose.forward(pose).multiply(speed);
            if(balloon)intent=intent.add(0,-pitch*.20,0);
        }
        DolphinPose.publish(m,pose);
        float heading=DolphinPose.yaw(DolphinPose.forward(pose),m.getYaw());
        m.setYaw(heading);m.setBodyYaw(heading);m.setHeadYaw(heading);
        m.fallDistance=0;p.fallDistance=0;
        m.setForwardSpeed(0);m.setSidewaysSpeed(0);m.setUpwardSpeed(0);
        m.setVelocity(m.getVelocity().lerp(intent,parked?.8:.32));
    }
}
