package dev.wildbonds.client.mixin;

import dev.wildbonds.client.WallView;
import dev.wildbonds.client.FerrabrasView;
import dev.wildbonds.client.HarvestMotion;
import dev.wildbonds.client.DolphinView;
import dev.wildbonds.mount.WallPose;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
abstract class WallCamera {
    @Shadow @Final private Quaternionf rotation;
    @Shadow @Final private Vector3f horizontalPlane;
    @Shadow @Final private Vector3f verticalPlane;
    @Shadow @Final private Vector3f diagonalPlane;
    @Shadow protected abstract void setPos(Vec3d pos);
    @Shadow protected abstract void setRotation(float yaw,float pitch);
    @Shadow public abstract float getYaw();
    @Shadow public abstract float getPitch();

    // Apenas a câmera recebe o movimento. A direção do jogador e o alvo no servidor não mudam.
    @Inject(method="update", at=@At("RETURN"))
    private void wildbonds$impact(BlockView world,Entity player,boolean third,boolean mirror,float delta,CallbackInfo ci) {
        var shoulder=dev.wildbonds.client.ShoulderView.position((Camera)(Object)this,player,third && !mirror,delta);
        var shell=dev.wildbonds.client.ShellView.camera(player,delta);
        if(shell==null) shell=dev.wildbonds.client.BirthView.camera(player,delta);
        if(shell==null && !third) shell=dev.wildbonds.client.CradleView.camera(player,delta);
        if(shell!=null) {
            setRotation(shell.yaw(),shell.pitch());
            setPos(shell.pos());
            rotation.rotateZ(shell.roll());
            horizontalPlane.set(0,0,-1).rotate(rotation);
            verticalPlane.set(0,1,0).rotate(rotation);
            diagonalPlane.set(-1,0,0).rotate(rotation);
            return;
        }
        if (shoulder!=null) setPos(shoulder);
        if (third) return;
        var entry=FerrabrasView.camera(player,delta);
        if (entry!=null) {
            setRotation(entry.yaw(),entry.pitch());
            setPos(entry.pos());
            return;
        }
        var m=HarvestMotion.view(player);
        float kick=m==null?0:HarvestMotion.cameraKick(m,delta);
        float pitch=0,roll=0;
        if(player.getVehicle() instanceof net.minecraft.entity.mob.MobEntity animal
                && dev.wildbonds.client.GroundGait.supports(animal)) {
            pitch=-2.15f*dev.wildbonds.client.GroundGait.camera(animal,delta,getYaw(),false);
            roll=.044f*dev.wildbonds.client.GroundGait.camera(animal,delta,getYaw(),true);
        }
        if (kick!=0 || pitch!=0) setRotation(getYaw(),getPitch()+kick+pitch);
        if (roll!=0) {
            rotation.rotateZ(roll);
            horizontalPlane.set(0,0,-1).rotate(rotation);
            verticalPlane.set(0,1,0).rotate(rotation);
            diagonalPlane.set(-1,0,0).rotate(rotation);
        }
    }

    // Ajusta a distância desejada antes da verificação nativa das paredes nas duas vistas de F5.
    @ModifyArg(method="update",at=@At(value="INVOKE",
        target="Lnet/minecraft/client/render/Camera;clipToSpace(F)F"),index=0)
    private float wildbonds$distance(float distance) {
        var player=net.minecraft.client.MinecraftClient.getInstance().player;
        if (player==null || !((Object)this instanceof Camera camera) || camera.getFocusedEntity()!=player
                || !(player.getVehicle() instanceof net.minecraft.entity.mob.MobEntity m)) return distance;
        if (dev.wildbonds.persistence.Mutation.of(m)==dev.wildbonds.persistence.Mutation.FERRABRAS)
            return distance*1.66f*m.getScale();
        if (m instanceof net.minecraft.entity.passive.DolphinEntity && dev.wildbonds.persistence.MarineEpic.of(m)!=null)
            return distance*.92f*m.getScale();
        return distance*(1f+.85f*(dev.wildbonds.persistence.BondGrowth.factor(m)-1f));
    }

    // Antes de clipToSpace para preservar os raios de colisão nas duas vistas em terceira pessoa.
    @Inject(method="update", at=@At(value="INVOKE", target="Lnet/minecraft/client/render/Camera;setPos(DDD)V",
        shift=At.Shift.AFTER, ordinal=0))
    private void wildbonds$seated(BlockView world, Entity player, boolean third, boolean mirror,
                                  float delta, CallbackInfo ci) {
        if (!third && player instanceof PlayerEntity) {
            var animal=HarvestMotion.view(player);
            if (animal!=null) {
                setPos(animal.getCameraPosVec(delta));
                return;
            }
        }
        if(player instanceof PlayerEntity rider && player.getVehicle() instanceof net.minecraft.entity.mob.MobEntity horse
                && dev.wildbonds.persistence.Mutation.of(horse)==dev.wildbonds.persistence.Mutation.ALTANEIRO
                && !dev.wildbonds.persistence.Family.natural(horse)){
            double h=dev.wildbonds.client.EpicRider.standing(horse,rider,delta);
            var origin=rider.getCameraPosVec(delta);
            var target=origin.add(0,h,0);
            var hit=world.raycast(new net.minecraft.world.RaycastContext(origin,target,net.minecraft.world.RaycastContext.ShapeType.COLLIDER,
                    net.minecraft.world.RaycastContext.FluidHandling.NONE,player));
            setPos(origin.add(0,Math.max(0,hit.getPos().y-origin.y-.06),0));
        }
        if (!(player instanceof PlayerEntity) || WallPose.history(player.getVehicle()) == null
                && DolphinView.camera(player, delta) == null) return;
        setPos(player.getCameraPosVec(delta));
        if (!third || !mirror) wildbonds$view(player, delta, false, third);
    }

    @Inject(method="update", at=@At(value="INVOKE", target="Lnet/minecraft/client/render/Camera;setRotation(FF)V",
        shift=At.Shift.AFTER, ordinal=1))
    private void wildbonds$front(BlockView world, Entity player, boolean third, boolean mirror,
                                 float delta, CallbackInfo ci) {
        wildbonds$view(player, delta, true, third);
    }

    @Unique
    private void wildbonds$view(Entity player, float delta, boolean mirror, boolean third) {
        Quaternionf q = DolphinView.camera(player, delta);
        if (q == null) q = WallView.camera(player, delta, third && !mirror);
        if (q == null) return;
        rotation.set(q);
        if (mirror) rotation.rotateY((float)Math.PI);
        // Em F5, observar a sela acima da cauda. A mira e a pose do piloto continuam intactas.
        if (third && player.getVehicle() instanceof net.minecraft.entity.passive.DolphinEntity m
                && dev.wildbonds.persistence.MarineEpic.of(m)!=null) rotation.rotateX(-.31f);
        horizontalPlane.set(0, 0, -1).rotate(rotation);
        verticalPlane.set(0, 1, 0).rotate(rotation);
        diagonalPlane.set(-1, 0, 0).rotate(rotation);
    }
}
