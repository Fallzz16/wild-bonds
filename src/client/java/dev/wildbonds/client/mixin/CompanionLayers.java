package dev.wildbonds.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.wildbonds.client.CompanionAnimator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(FeatureRenderer.class)
abstract class CompanionLayers {
    // A lã, as coleiras e os mantos têm uma malha extra e podem recalcular a pose nativa.
    @WrapOperation(method="renderModel",at=@At(value="INVOKE",
        target="Lnet/minecraft/client/render/entity/model/EntityModel;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;III)V"))
    private static void wildbonds$follow(EntityModel<?> model,MatrixStack s,VertexConsumer v,int light,
            int overlay,int color,Operation<Void> draw,@Local(argsOnly=true) LivingEntity entity) {
        var saved=CompanionAnimator.layer(entity,model);
        try {
            if (entity instanceof net.minecraft.entity.mob.MobEntity mob)
                v=dev.wildbonds.client.GroundGait.model(mob,model,v);
            draw.call(model,s,v,light,overlay,color);
        } finally {
            if (saved!=null) saved.restore();
        }
    }
}
