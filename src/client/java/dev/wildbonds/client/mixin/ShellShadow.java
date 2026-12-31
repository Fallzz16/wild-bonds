package dev.wildbonds.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.wildbonds.client.ShellView;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.world.WorldView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EntityRenderDispatcher.class)
abstract class ShellShadow {
    @WrapOperation(method="render",at=@At(value="INVOKE",target="Lnet/minecraft/client/render/entity/EntityRenderDispatcher;renderShadow(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/entity/Entity;FFLnet/minecraft/world/WorldView;F)V"))
    private void wildbonds$shadow(MatrixStack matrices,VertexConsumerProvider out,Entity entity,
            float opacity,float delta,WorldView world,float radius,Operation<Void> render) {
        var shade=ShellView.shadow(entity,delta);
        if(shade==null) {
            render.call(matrices,out,entity,opacity,delta,world,radius);
            return;
        }
        if(shade.scale()<.08f) return;
        matrices.push();
        try {
            matrices.translate(shade.x(),0,shade.z());
            render.call(matrices,out,entity,opacity*shade.alpha(),delta,world,radius*shade.scale());
        } finally { matrices.pop(); }
    }
}
