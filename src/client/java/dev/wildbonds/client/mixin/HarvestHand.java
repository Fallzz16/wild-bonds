package dev.wildbonds.client.mixin;

import dev.wildbonds.client.HarvestHands;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
abstract class HarvestHand {
    @Inject(method="renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
        at=@At("HEAD"),cancellable=true)
    private void wildbonds$paws(float delta,MatrixStack matrices,VertexConsumerProvider.Immediate items,
            ClientPlayerEntity player,int light,CallbackInfo ci) {
        if (dev.wildbonds.client.BirthView.active() || dev.wildbonds.client.ShellView.hands(player,delta,matrices,items,light) || dev.wildbonds.client.CradleView.hands(player,delta,matrices,items,light)
                || dev.wildbonds.client.BoardScreen.hands(player,matrices,items,light) || dev.wildbonds.client.SolarRider.hands(player,delta,matrices,items,light) || HarvestHands.draw(player,delta,matrices,items,light)) ci.cancel();
    }
}
