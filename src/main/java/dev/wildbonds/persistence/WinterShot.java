package dev.wildbonds.persistence;

import java.util.*;
import net.fabricmc.fabric.api.event.lifecycle.v1.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.particle.*;
import net.minecraft.item.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;

/** Granizo com núcleo de aço. O servidor testa o segmento inteiro antes de avançar. */
final class WinterShot {
    private static final List<WinterShot> active=new ArrayList<>();
    private static final ParticleEffect STEEL=new ItemStackParticleEffect(ParticleTypes.ITEM,new ItemStack(Items.IRON_NUGGET));
    private final ServerPlayerEntity owner;
    private final MobEntity mount;
    private final ServerWorld world;
    private Vec3d point,velocity;
    private int age;
    static void register(){
        ServerTickEvents.END_SERVER_TICK.register(s->active.removeIf(WinterShot::step));
        ServerLifecycleEvents.SERVER_STOPPED.register(s->active.clear());
    }
    static void launch(ServerPlayerEntity p,MobEntity m){
        fireAt(p,m,p.raycast(45,1,false).getPos());
    }
    static void fireAt(ServerPlayerEntity p,MobEntity m,Vec3d aim){
        active.add(new WinterShot(p,m,aim));
        m.playSound(SoundEvents.ENTITY_SNOW_GOLEM_SHOOT,1.6f,.48f);
    }
    private WinterShot(ServerPlayerEntity p,MobEntity m,Vec3d aim){
        owner=p;mount=m;world=p.getServerWorld();
        point=m.getPos().add(0,m.getHeight()*.69,0);
        if(m.hasPassengers() && Mutation.of(m)==Mutation.NEVASTRO){
            // Shoulder, arm, wrist and ball at release, in the snow giant's local frame.
            var grip=new org.joml.Matrix4f().translate(0,15.1f,0)
                .rotateY(-.41f).rotateX(.19f)
                .translate(-20,16.8f,.05f).rotateX(-1.48f).rotateZ(-.084f)
                .translate(0,-11,0).rotateX(-.15f).rotateZ(.12f)
                .scale(1.18f).transformPosition(new org.joml.Vector3f(0,-12,10));
            Vec3d hand=m.getPos().add(new Vec3d(grip).multiply(.72*m.getScale()/16)
                .rotateY(-m.bodyYaw*MathHelper.RADIANS_PER_DEGREE));
            var ray=world.raycast(new RaycastContext(point,hand,RaycastContext.ShapeType.COLLIDER,RaycastContext.FluidHandling.NONE,mount));
            if(ray.getType()==HitResult.Type.MISS)point=hand;
        }

        velocity=aim.subtract(point).normalize().multiply(1.32).add(0,.08,0);
    }
    private boolean step(){
        if(!mount.isAlive()||!owner.isAlive()||mount.getWorld()!=world||owner.getWorld()!=world)return true;
        var next=point.add(velocity);
        if(!world.isChunkLoaded(BlockPos.ofFloored(next))||!world.getWorldBorder().contains(BlockPos.ofFloored(next)))return true;
        var wall=world.raycast(new RaycastContext(point,next,RaycastContext.ShapeType.COLLIDER,RaycastContext.FluidHandling.NONE,mount));
        var end=wall.getPos();
        var hit=ProjectileUtil.getEntityCollision(world,mount,point,end,new Box(point,end).expand(.6),
            e->e instanceof MobEntity a && Powers.enemy(owner,mount,a));
        point=hit==null?end:hit.getPos();
        velocity=velocity.add(0,-.023,0);
        Powers.particles(owner,STEEL,point,6,.10);
        Powers.particles(owner,ParticleTypes.SNOWFLAKE,point,10,.16);
        if(hit==null && wall.getType()==HitResult.Type.MISS && ++age<34)return false;
        var origin=point.subtract(velocity.normalize().multiply(.12));
        for(var a:world.getEntitiesByClass(MobEntity.class,new Box(point,point).expand(4.5),
                a->Powers.enemy(owner,mount,a)&&a.getBoundingBox().squaredMagnitude(point)<20.25)){
            if(world.raycast(new RaycastContext(origin,a.getBoundingBox().getCenter(),RaycastContext.ShapeType.COLLIDER,
                RaycastContext.FluidHandling.NONE,mount)).getType()!=HitResult.Type.MISS)continue;
            a.damage(owner.getDamageSources().playerAttack(owner),hit!=null&&hit.getEntity()==a?24:14);
            a.setFrozenTicks(Math.max(a.getFrozenTicks(),160));
            a.addVelocity(a.getPos().subtract(point).normalize().multiply(.95).add(0,.36,0));
            a.velocityDirty=true;
        }
        world.spawnParticles(ParticleTypes.EXPLOSION_EMITTER,point.x,point.y,point.z,1,0,0,0,0);
        Powers.particles(owner,ParticleTypes.SNOWFLAKE,point,90,1.4);
        world.playSound(null,BlockPos.ofFloored(point),SoundEvents.ENTITY_GENERIC_EXPLODE.value(),mount.getSoundCategory(),1.2f,.77f);
        return true;
    }
}
