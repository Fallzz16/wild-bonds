package dev.wildbonds.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.wildbonds.client.CompanionAnimator;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.feature.HorseArmorFeatureRenderer;
import net.minecraft.client.render.entity.model.HorseEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.HorseEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(HorseArmorFeatureRenderer.class)
abstract class HorseLayers {
    @WrapOperation(method="render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/entity/passive/HorseEntity;FFFFFF)V",at=@At(value="INVOKE",
        target="Lnet/minecraft/client/render/entity/model/HorseEntityModel;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;III)V"))
    private void wildbonds$follow(HorseEntityModel<?> model,MatrixStack s,VertexConsumer v,int light,
            int overlay,int color,Operation<Void> draw,@Local(argsOnly=true) HorseEntity entity) {
        var saved=CompanionAnimator.layer(entity,model);
        try {
            draw.call(model,s,dev.wildbonds.client.GroundGait.model(entity,model,v),light,overlay,color);
        } finally {
            if (saved!=null) saved.restore();
        }
    }
}
