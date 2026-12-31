package dev.wildbonds.client.mixin;

import dev.wildbonds.client.GroundGait;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ModelPart.class)
abstract class GroundLegs {
    @Inject(method="render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;III)V",
            at=@At("HEAD"),cancellable=true)
    private void wildbonds$ground(MatrixStack s,VertexConsumer v,int light,int overlay,int color,CallbackInfo ci) {
        if (GroundGait.renderLeg((ModelPart)(Object)this,s,v,light,overlay,color)) ci.cancel();
    }
}
