package dev.wildbonds.mixin;

import dev.wildbonds.mount.*;
import dev.wildbonds.persistence.*;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.passive.DolphinEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;

@Mixin(Entity.class)
abstract class SeatSpace {
    @Inject(method="move",at=@At("HEAD"),cancellable=true)
    private void wildbonds$steady(MovementType source,Vec3d motion,CallbackInfo ci){
        if((Object)this instanceof MobEntity h && h.hasPassengers() && source==MovementType.SELF && MountStep.moving(h)){
            h.setVelocity(Vec3d.ZERO);
            ci.cancel();
        }
    }
    @Inject(method="getPassengerAttachmentPos(Lnet/minecraft/entity/Entity;Lnet/minecraft/entity/EntityDimensions;F)Lnet/minecraft/util/math/Vec3d;",
            at=@At("HEAD"),cancellable=true)
    private void wildbonds$seat(Entity rider,EntityDimensions size,float scale,CallbackInfoReturnable<Vec3d> cir) {
        if((Object)this instanceof PlayerEntity p && Family.young(rider)){
            double angle=Math.toRadians(p.bodyYaw);
            cir.setReturnValue(new Vec3d(-Math.sin(angle)*.48,p.isSneaking()?.67:.9,Math.cos(angle)*.48));
            return;
        }
        if(rider instanceof PlayerEntity && (Object)this instanceof MobEntity m && GroundMounts.saddled(m)) {
            var seat=GroundSeat.forType(m.getType());
            if(seat!=null) cir.setReturnValue(RidingSpace.anchor(m,seat,rider));
        }
    }

    @ModifyExpressionValue(method="adjustMovementForCollisions(Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;",
        at=@At(value="INVOKE",target="Lnet/minecraft/entity/Entity;getStepHeight()F"))
    private float wildbonds$stepHeight(float original) {
        if ((Object)this instanceof MobEntity mob && GroundMounts.active(mob))
            return (!(mob instanceof DolphinEntity) || Mutation.abissal(mob)) && WallPose.get(mob) == null ? Math.max(original, 1.0f) : 0f;
        return original;
    }

    @ModifyExpressionValue(method="adjustMovementForCollisions(Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;",
        at=@At(value="INVOKE",target="Lnet/minecraft/entity/Entity;isOnGround()Z"))
    private boolean wildbonds$stepFromWater(boolean grounded) {
        return grounded || (Object)this instanceof MobEntity mob && GroundMounts.active(mob)
            && mob.isTouchingWater() && !mob.isInLava();
    }

    @Inject(method="adjustMovementForCollisions(Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;",
            at=@At("RETURN"),cancellable=true)
    private void wildbonds$clearance(Vec3d desired,CallbackInfoReturnable<Vec3d> cir) {
        if((Object)this instanceof MobEntity m && m.hasPassengers() && !m.getWorld().isClient) {
            Vec3d allowed=GroundMounts.constrain(m,cir.getReturnValue());
            if(allowed!=cir.getReturnValue()) cir.setReturnValue(allowed);
        }
    }

    @ModifyReturnValue(method="getEyePos", at=@At("RETURN"))
    private Vec3d wildbonds$eyes(Vec3d eye) {
        if ((Object)this instanceof PlayerEntity p && p.getVehicle() instanceof MobEntity spider && WallPose.supports(spider)) {
            WallPose pose = WallPose.get(spider);
            if (pose != null) return eye.add(pose.eyeOffset(p, spider));
        }
        if ((Object)this instanceof PlayerEntity p && p.getVehicle() instanceof MobEntity m && (m instanceof DolphinEntity || GreatFlightForm.active(m))) {
            var q = DolphinPose.at(m, 1);
            if (q != null) return eye.add(DolphinPose.eyeOffset(p, m, q));
        }
        return eye;
    }

    // A respiração original consulta o bloco nos olhos por três coordenadas separadas.
    @ModifyExpressionValue(method="updateSubmergedInWaterState", at=@At(value="INVOKE",
        target="Lnet/minecraft/entity/Entity;getEyeY()D"))
    private double wildbonds$breathY(double y) {
        return (Object)this instanceof PlayerEntity p && p.getVehicle() instanceof DolphinEntity ? p.getEyePos().y : y;
    }

    @ModifyExpressionValue(method="updateSubmergedInWaterState", at=@At(value="INVOKE",
        target="Lnet/minecraft/entity/Entity;getX()D"))
    private double wildbonds$breathX(double x) {
        return (Object)this instanceof PlayerEntity p && p.getVehicle() instanceof DolphinEntity ? p.getEyePos().x : x;
    }

    @ModifyExpressionValue(method="updateSubmergedInWaterState", at=@At(value="INVOKE",
        target="Lnet/minecraft/entity/Entity;getZ()D"))
    private double wildbonds$breathZ(double z) {
        return (Object)this instanceof PlayerEntity p && p.getVehicle() instanceof DolphinEntity ? p.getEyePos().z : z;
    }

    @Inject(method="getCameraPosVec", at=@At("RETURN"), cancellable=true)
    private void wildbonds$cameraOrigin(float delta, CallbackInfoReturnable<Vec3d> cir) {
        if ((Object)this instanceof PlayerEntity p && p.getVehicle() instanceof MobEntity spider && WallPose.supports(spider)) {
            Vec3d offset = WallPose.eyeOffsetAt(p, spider, delta);
            if (offset != Vec3d.ZERO) cir.setReturnValue(cir.getReturnValue().add(offset));
        } else if ((Object)this instanceof PlayerEntity p && p.getVehicle() instanceof MobEntity m && (m instanceof DolphinEntity || GreatFlightForm.active(m))) {
            var q = DolphinPose.at(m, delta);
            if (q != null) cir.setReturnValue(cir.getReturnValue().add(DolphinPose.eyeOffset(p, m, q)));
        }
    }

    @Inject(method="shouldDismountUnderwater", at=@At("HEAD"), cancellable=true)
    private void wildbonds$swimmingPilot(CallbackInfoReturnable<Boolean> cir) {
        if ((Object)this instanceof MobEntity mount && GroundMounts.active(mount)) {
            GroundSeat seat = GroundSeat.forType(mount.getType());
            if (seat != null && seat.swims()) cir.setReturnValue(false);
        }
    }

    @Inject(method="removePassenger",at=@At("TAIL"))
    private void wildbonds$release(Entity rider,CallbackInfo ci) {
        if(rider instanceof PlayerEntity && (Object)this instanceof MobEntity m && !m.getWorld().isClient) {
            GroundMounts.leave(m,rider);
            MountSkills.cancelWork(m,rider);
            if (!m.hasPassengers()) MountSkills.release(m);
        }
    }

    @Inject(method="updatePassengerForDismount",at=@At("HEAD"),cancellable=true)
    private void wildbonds$exit(LivingEntity rider,CallbackInfoReturnable<Vec3d> cir) {
        if((Object)this instanceof PlayerEntity p && Family.young(rider)){
            double angle=Math.toRadians(p.bodyYaw);
            cir.setReturnValue(new Vec3d(-Math.sin(angle)*.48,p.isSneaking()?.67:.9,Math.cos(angle)*.48));
            return;
        }
        if(rider instanceof PlayerEntity && (Object)this instanceof MobEntity m && GroundMounts.saddled(m)) {
            Vec3d pos=RidingSpace.exit(m,rider);
            if(pos!=null) cir.setReturnValue(pos);
        }
    }
}
