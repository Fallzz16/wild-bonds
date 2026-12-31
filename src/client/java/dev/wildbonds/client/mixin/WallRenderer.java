package dev.wildbonds.client.mixin;

import dev.wildbonds.client.WallView;
import dev.wildbonds.client.WallGait;
import dev.wildbonds.mount.WallPose;
import dev.wildbonds.mount.DolphinPose;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
abstract class WallRenderer extends net.minecraft.client.render.entity.EntityRenderer<LivingEntity> {
    protected WallRenderer(net.minecraft.client.render.entity.EntityRendererFactory.Context context){super(context);}
    @Inject(method="render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
        at=@At("HEAD"),cancellable=true)
    private void wildbonds$clearView(LivingEntity entity,float yaw,float delta,MatrixStack stack,
            net.minecraft.client.render.VertexConsumerProvider buffers,int light,CallbackInfo ci) {
        if(dev.wildbonds.client.CradleView.hidden(entity)) { ci.cancel(); return; }
        if(dev.wildbonds.client.GreatFliers.draw(entity,delta,stack,buffers,light)){
            super.render(entity,yaw,delta,stack,buffers,light);
            ci.cancel();
            return;
        }
        if (dev.wildbonds.client.ShoulderView.blocked(entity)
                || dev.wildbonds.client.NurseryModels.draw(entity,delta,stack,buffers,light)) ci.cancel();
    }

    @Inject(method="hasLabel(Lnet/minecraft/entity/LivingEntity;)Z",at=@At("HEAD"),cancellable=true)
    private void wildbonds$sceneLabel(LivingEntity entity,org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<Boolean> ci) {
        if(entity instanceof net.minecraft.entity.mob.MobEntity m && dev.wildbonds.client.TrailHud.hideName(m)){
            ci.setReturnValue(false);
            return;
        }
        if(dev.wildbonds.client.CradleView.inHand(entity) || dev.wildbonds.client.BirthView.active() && dev.wildbonds.persistence.FirstSteps.of(entity)!=null)
            ci.setReturnValue(false);
    }

    @Inject(method="setupTransforms", at=@At("HEAD"))
    private void wildbonds$pose(LivingEntity entity, MatrixStack matrices, float time, float bodyYaw,
                                 float delta, float scale, CallbackInfo ci) {
        if(entity instanceof PlayerEntity p)dev.wildbonds.client.SolarRider.turn(p,matrices,bodyYaw,delta);
        if(entity instanceof PlayerEntity) dev.wildbonds.client.ShellView.spin(entity,matrices,delta);
        var birth=dev.wildbonds.persistence.FirstSteps.of(entity);
        if(birth!=null) {
            dev.wildbonds.client.BirthView.watch(entity,birth);
            if(birth.growing()) dev.wildbonds.client.GrowthView.transform(entity,birth,matrices,delta,scale,false);
            else dev.wildbonds.client.BirthView.transform(entity,birth,matrices,delta,scale);
        }
        dev.wildbonds.client.NurseryModels.rest(entity,matrices,delta);
        boolean rider = entity instanceof PlayerEntity;
        var mount = rider ? entity.getVehicle() : entity;
        if(entity instanceof PlayerEntity passenger && mount instanceof net.minecraft.entity.mob.MobEntity vehicle
                && dev.wildbonds.persistence.MountStep.on(entity,vehicle)!=null){
            dev.wildbonds.client.EpicRider.settle(vehicle,passenger,matrices,delta,scale);
            return;
        }
        if(entity instanceof PlayerEntity player && mount instanceof net.minecraft.entity.mob.MobEntity bear
                && dev.wildbonds.mount.FrostFrame.is(bear)){
            dev.wildbonds.client.GlacierModel.follow(player,bear,matrices,delta,bodyYaw,scale);
            return;
        }
        var orientation = DolphinPose.at(mount, delta);
        if (orientation != null) {
            double center = (rider ? DolphinPose.riderPivot(mount, entity) : DolphinPose.pivot(mount)) / scale;
            if(rider && mount instanceof net.minecraft.entity.mob.MobEntity whale && whale.getFirstPassenger()==entity
                    && dev.wildbonds.persistence.Mutation.of(whale)==dev.wildbonds.persistence.Mutation.CACHARONTE){
                // Passenger packets can lag a rapid descent. Track the actual pad at this render fraction.
                var correction=whale.getLerpedPos(delta).add(DolphinPose.neck(whale,orientation,delta))
                        .subtract(entity.getVehicleAttachmentPos(whale)).subtract(entity.getLerpedPos(delta));
                matrices.translate(correction.x/scale,correction.y/scale,correction.z/scale);
            }
            if(rider)matrices.translate(0,DolphinPose.perchShift(mount)/scale,0);
            matrices.translate(0, center, 0);
            matrices.multiply(orientation);
            if (rider && mount instanceof net.minecraft.entity.mob.MobEntity mob
                    && dev.wildbonds.persistence.Mutation.of(mob)==dev.wildbonds.persistence.Mutation.NAUTILARCA) {
                float pull=dev.wildbonds.persistence.Powers.pose(mob,delta);
                matrices.translate(0,-mob.getHeight()*.84*pull/scale,0);
            }
            if(rider && mount instanceof net.minecraft.entity.mob.MobEntity sea)
                dev.wildbonds.client.EpicRider.aquatic(sea,matrices,delta,scale);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(bodyYaw));
            matrices.translate(0, -center, 0);
            return;
        }
        if(rider && mount instanceof net.minecraft.entity.mob.MobEntity ground && WallPose.history(ground)==null){
            float yaw=net.minecraft.util.math.MathHelper.lerpAngleDegrees(delta,ground.prevBodyYaw,ground.bodyYaw);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-yaw));
            dev.wildbonds.client.EpicRider.ground(ground,matrices,delta,scale);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(yaw));
        }
        if (!(mount instanceof net.minecraft.entity.mob.MobEntity spider) || !WallPose.supports(spider)) return;
        WallPose.History h = WallPose.history(spider);
        if (h==null) {
            if (rider || !(spider instanceof SpiderEntity natural)) return;
            var free=WallGait.natural(natural,delta);
            if (free==null) return;
            var shift=free.offset();
            matrices.translate(shift.x/scale,shift.y/scale,shift.z/scale);
            matrices.multiply(free.rotation());
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(bodyYaw));
            return;
        }

        double pivot = rider ? entity.getVehicleAttachmentPos(spider).y / scale : 0;
        if (rider) {
            double lift = h.previous().lift(spider)*(1-delta)+h.current().lift(spider)*delta;
            matrices.translate(0,pivot+lift/scale,0);
        } else {
            Vec3d base = h.previous().point(spider, 0).lerp(h.current().point(spider, 0), delta);
            matrices.translate(base.x / scale, base.y / scale, base.z / scale);
        }
        matrices.multiply(WallView.surface(h, delta));
        if(rider)dev.wildbonds.client.EpicRider.ground(spider,matrices,delta,scale);
        // Compensa o giro de corpo que setupTransforms aplica a seguir.
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(bodyYaw));
        if (rider) matrices.translate(0, -pivot, 0);
    }
}
