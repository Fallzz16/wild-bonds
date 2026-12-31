package dev.wildbonds.persistence;

import net.minecraft.block.Blocks;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.*;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;

/** Passos de baixa altura para voadores com patas. Sem teleporte nem troca de navegador. */
final class GroundForage {
    private GroundForage(){}
    static boolean canWalk(MobEntity m){
        return m instanceof BatEntity || m instanceof BeeEntity || m instanceof ParrotEntity;
    }
    private static boolean available(MobEntity m){
        return canWalk(m)&&!m.hasPassengers()&&!m.hasVehicle()&&!m.isLeashed()&&!m.isTouchingWater()&&!m.isInLava()
            &&m.hurtTime==0&&m.getTarget()==null&&!m.isOnFire()&&!m.isAiDisabled()
            &&!(m instanceof BatEntity bat&&bat.isRoosting())
            &&!(m instanceof BeeEntity bee&&(bee.hasAngerTime()||bee.hasNectar()||bee.hasFlower()))
            &&!(m instanceof ParrotEntity parrot&&parrot.isInSittingPose());
    }
    private static boolean safe(MobEntity m,BlockPos pos){
        var w=m.getWorld();
        if(!w.isChunkLoaded(pos)||!w.getWorldBorder().contains(pos)||!w.getFluidState(pos).isEmpty())return false;
        var state=w.getBlockState(pos);
        return !state.isOf(Blocks.MAGMA_BLOCK)&&!state.isOf(Blocks.CACTUS)&&!state.isOf(Blocks.POWDER_SNOW)
            &&!(state.getBlock() instanceof net.minecraft.block.CampfireBlock)
            &&state.isSideSolidFullSquare(w,pos,Direction.UP)&&w.getFluidState(pos.up()).isEmpty();
    }
    static boolean path(MobEntity m,Vec3d delta){
        if(delta.horizontalLengthSquared()<.00001)return true;
        Vec3d ahead=m.getPos().add(delta.normalize().multiply(.32+m.getWidth()*.38));
        return safe(m,BlockPos.ofFloored(ahead.x,m.getY()-.08,ahead.z))&&
            m.getWorld().isSpaceEmpty(m,m.getBoundingBox().offset(delta.multiply(2)).contract(.002));
    }
    static boolean idle(MobEntity m){
        if(!canWalk(m)||!Bonds.rules.enabled()||!available(m))return false;
        // Espalha os pousos no tempo. Devolve o controle à IA de voo entre caminhadas.
        int t=Math.floorMod(m.age+37*m.getId(),264);
        if(t>=146)return false;
        float heading=m.getYaw();
        if(t%44==0)heading+=m.getRandom().nextFloat()*76-38;
        return step(m,heading,t<128?.075:0);
    }
    static boolean follow(MobEntity m,Vec3d goal){
        if(!available(m)||Math.abs(m.getY()-goal.y)>1.3||m.squaredDistanceTo(goal)>81)return false;
        Vec3d dir=goal.subtract(m.getPos());
        return step(m,(float)Math.toDegrees(Math.atan2(-dir.x,dir.z)),.16);
    }
    static void settle(MobEntity m){
        if(available(m))step(m,m.getYaw(),0);
    }
    private static boolean step(MobEntity m,float heading,double speed){
        if(!m.isOnGround()){
            var hit=m.getWorld().raycast(new RaycastContext(m.getPos(),m.getPos().add(0,-3.5,0),
                RaycastContext.ShapeType.COLLIDER,RaycastContext.FluidHandling.ANY,m));
            if(hit.getType()!=net.minecraft.util.hit.HitResult.Type.BLOCK || !safe(m,hit.getBlockPos()))return false;
        }else if(!safe(m,m.getBlockPos().down()))return false;
        float yaw=MathHelper.stepUnwrappedAngleTowards(m.getYaw(),heading,12);
        Vec3d v=Vec3d.fromPolar(0,yaw).multiply(m.isOnGround()?speed:0);
        if(!path(m,v)){
            if(speed>.12)return false;
            yaw+=18;v=Vec3d.ZERO;
        }
        m.getNavigation().stop();m.setJumping(false);
        m.setForwardSpeed(0);m.setSidewaysSpeed(0);m.setUpwardSpeed(0);
        m.setYaw(yaw);m.setHeadYaw(yaw);m.setBodyYaw(yaw);
        var move=m.getVelocity().lerp(v,.51);
        m.setVelocity(move.x,m.isOnGround()?-.06:-.16,move.z);m.fallDistance=0;
        return true;
    }
}
