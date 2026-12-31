package dev.wildbonds.client.mixin;

import dev.wildbonds.client.WallGait;
import dev.wildbonds.mount.WallPose;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.SpiderEntityModel;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SpiderEntityModel.class)
abstract class WallLegs {
    @Shadow @Final private ModelPart root;
    @Shadow @Final private ModelPart head;
    @Shadow @Final private ModelPart rightHindLeg;
    @Shadow @Final private ModelPart leftHindLeg;
    @Shadow @Final private ModelPart rightMiddleLeg;
    @Shadow @Final private ModelPart leftMiddleLeg;
    @Shadow @Final private ModelPart rightMiddleFrontLeg;
    @Shadow @Final private ModelPart leftMiddleFrontLeg;
    @Shadow @Final private ModelPart rightFrontLeg;
    @Shadow @Final private ModelPart leftFrontLeg;

    @Inject(method="setAngles(Lnet/minecraft/entity/Entity;FFFFF)V", at=@At("TAIL"))
    private void wildbonds$feet(Entity entity, float swing, float amount, float time,
                                 float yaw, float pitch, CallbackInfo ci) {
        boolean articulated = entity instanceof SpiderEntity spider && WallGait.enabled(spider);
        // A raiz é compartilhada pelo corpo e pela camada dos olhos comuns.
        boolean mutant=entity instanceof SpiderEntity s && WallGait.mutant(s);
        if (mutant!=wildbonds$mutant) {
            root.visible=!mutant;
            wildbonds$mutant=mutant;
        }
        // O modelo é compartilhado. Restaure as patas originais quando a camada procedural estiver desativada.
        if (wildbonds$replaced != articulated) {
            wildbonds$replaced = articulated;
            rightHindLeg.visible = leftHindLeg.visible = rightMiddleLeg.visible = leftMiddleLeg.visible =
                rightMiddleFrontLeg.visible = leftMiddleFrontLeg.visible =
                rightFrontLeg.visible = leftFrontLeg.visible = !articulated;
        }
        if (!articulated) return;
        var h=WallPose.history(entity);
        float delta=MathHelper.clamp(time-entity.age,0,1);
        float tilt;
        if (h==null) {
            var pose=WallGait.natural((SpiderEntity)entity,delta);
            if (pose==null) return;
            tilt=1-MathHelper.clamp(pose.rotation().transform(new org.joml.Vector3f(0,1,0)).y,0,1);
        } else {
            tilt=Math.min(1,MathHelper.lerp(delta,Math.abs(h.previous().tilt),Math.abs(h.current().tilt))/90);
        }
        head.yaw *= 1 - tilt;
        head.pitch *= 1 - tilt;
    }

    @Unique private boolean wildbonds$mutant;
    @Unique private boolean wildbonds$replaced;
}
