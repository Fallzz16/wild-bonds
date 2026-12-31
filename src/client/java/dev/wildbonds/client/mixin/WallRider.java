package dev.wildbonds.client.mixin;

import dev.wildbonds.client.WallView;
import dev.wildbonds.mount.WallPose;
import dev.wildbonds.mount.DolphinPose;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityModel.class)
abstract class WallRider {
    @org.spongepowered.asm.mixin.Unique private boolean wildbonds$astride;

    @org.spongepowered.asm.mixin.Shadow @org.spongepowered.asm.mixin.Final private boolean thinArms;
    @org.spongepowered.asm.mixin.Unique private dev.wildbonds.client.StirrupJoints wildbonds$joints;
    @Inject(method="getBodyParts",at=@At("RETURN"),cancellable=true)
    private void wildbonds$limbs(org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<Iterable<net.minecraft.client.model.ModelPart>> ci){
        if(wildbonds$astride)ci.setReturnValue(wildbonds$joints.parts(ci.getReturnValue()));
    }

    // Player models are reused across players. Restore the original rig before vanilla computes the next pose.
    @Inject(method="setAngles(Lnet/minecraft/entity/LivingEntity;FFFFF)V", at=@At("HEAD"))
    private void wildbonds$unseat(LivingEntity rider,float swing,float amount,float time,float yaw,float pitch,CallbackInfo ci){
        if(!wildbonds$astride)return;
        var model=(PlayerEntityModel<?>)(Object)this;
        model.body.resetTransform();model.head.resetTransform();
        model.leftLeg.resetTransform();model.rightLeg.resetTransform();
        model.leftArm.resetTransform();model.rightArm.resetTransform();
        wildbonds$astride=false;
    }

    @Inject(method="setAngles(Lnet/minecraft/entity/LivingEntity;FFFFF)V", at=@At("TAIL"))
    private void wildbonds$head(LivingEntity rider, float swing, float amount, float time,
                                 float yaw, float pitch, CallbackInfo ci) {
        if(dev.wildbonds.persistence.MountStep.of(rider)==null && dev.wildbonds.client.GlacierModel.stand(rider,(PlayerEntityModel<?>)(Object)this))return;
        dev.wildbonds.client.ShellView.flail(rider,(PlayerEntityModel<?>)(Object)this,MathHelper.clamp(time-rider.age,0,1));
        if(rider instanceof net.minecraft.entity.player.PlayerEntity p) {
            dev.wildbonds.client.BoardScreen.pose(p,(PlayerEntityModel<?>)(Object)this,time);
            float pet=dev.wildbonds.client.CradleView.caress(p,time);
            if(dev.wildbonds.persistence.Family.carrying(p)!=null) {
                var arms=(PlayerEntityModel<?>)(Object)this;
                arms.leftArm.pitch=arms.rightArm.pitch=-1.08f+.025f*MathHelper.sin(time*.12f);
                arms.leftArm.yaw=.42f; arms.rightArm.yaw=-.42f;
                arms.rightArm.pitch-=.83f*pet;
                arms.rightArm.yaw+=.14f*pet;
                float bend=dev.wildbonds.client.CradleView.crouch(p,time);
                if(bend>0) {
                    arms.body.pitch+=.59f*bend;
                    arms.body.pivotY+=3*bend;
                    arms.jacket.copyTransform(arms.body);
                    arms.head.pivotY+=4*bend;
                    arms.head.pivotZ-=4*bend;
                    arms.hat.copyTransform(arms.head);
                    for(var arm:java.util.List.of(arms.leftArm,arms.rightArm)) {
                        arm.pivotY+=4*bend;
                        arm.pivotZ-=3*bend;
                        arm.pitch+=.56f*bend;
                    }
                }
                arms.leftSleeve.copyTransform(arms.leftArm);
                arms.rightSleeve.copyTransform(arms.rightArm);
            }
        }
        if(dev.wildbonds.client.SolarRider.drawingHands())return;
        if(rider instanceof net.minecraft.entity.player.PlayerEntity player && dev.wildbonds.persistence.MountStep.supported(rider.getVehicle())){
            if(wildbonds$joints==null)wildbonds$joints=new dev.wildbonds.client.StirrupJoints(thinArms);
            dev.wildbonds.client.SolarRider.pose(player,(PlayerEntityModel<?>)(Object)this,MathHelper.clamp(time-rider.age,0,1),wildbonds$joints);
            wildbonds$astride=true;return;
        }
        dev.wildbonds.client.EpicRider.pose(rider,(PlayerEntityModel<?>)(Object)this,MathHelper.clamp(time-rider.age,0,1));
        if (DolphinPose.at(rider.getVehicle(), 1) != null) {
            if(dev.wildbonds.persistence.Mutation.of(rider.getVehicle())==dev.wildbonds.persistence.Mutation.CORALUME)return;
            var model = (PlayerEntityModel<?>)(Object)this;
            model.head.yaw = model.head.pitch = 0;
            model.hat.copyTransform(model.head);
            return;
        }
        WallPose.History history = WallPose.history(rider.getVehicle());
        if (history == null) return;
        float delta = MathHelper.clamp(time - rider.age, 0, 1);
        Vector3f ray = rider.getRotationVec(delta).toVector3f();
        WallView.surface(history, delta).conjugate().transform(ray);
        var model = (PlayerEntityModel<?>)(Object)this;
        model.head.yaw = MathHelper.clamp((float)Math.atan2(-ray.x, ray.z), -1.45f, 1.45f);
        model.head.pitch = (float)-Math.asin(MathHelper.clamp(ray.y, -1, 1));
        model.hat.copyTransform(model.head);
    }
}
