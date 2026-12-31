package dev.wildbonds.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.wildbonds.persistence.GroundMounts;
import net.minecraft.client.render.entity.IronGolemEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(IronGolemEntityRenderer.class)
abstract class GolemSeat {
    // Evita que o balanço lateral visual afaste o ombro do piloto durante a passada.
    @ModifyExpressionValue(method="setupTransforms(Lnet/minecraft/entity/passive/IronGolemEntity;Lnet/minecraft/client/util/math/MatrixStack;FFFF)V",
        at=@At(value="INVOKE", target="Lnet/minecraft/entity/LimbAnimator;getSpeed()F"))
    private float wildbonds$steady(float original, IronGolemEntity golem, MatrixStack matrices,
                                    float time, float yaw, float delta, float scale) {
        return golem.getFirstPassenger() instanceof PlayerEntity && GroundMounts.saddled(golem) ? 0f : original;
    }
}
