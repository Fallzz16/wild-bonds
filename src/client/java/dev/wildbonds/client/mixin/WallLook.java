package dev.wildbonds.client.mixin;

import dev.wildbonds.client.WallView;
import dev.wildbonds.client.HarvestMotion;
import dev.wildbonds.client.DolphinView;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(Entity.class)
abstract class WallLook {
    // O contorno do bloco e a mira de interação saem do mesmo ponto que a câmera.
    @Inject(method="getCameraPosVec", at=@At("HEAD"), cancellable=true)
    private void wildbonds$workEye(float delta, CallbackInfoReturnable<Vec3d> cir) {
        if (!((Object)this instanceof net.minecraft.entity.player.PlayerEntity p)) return;
        var animal=HarvestMotion.view(p);
        if (animal!=null) cir.setReturnValue(animal.getCameraPosVec(delta));
    }

    @Inject(method="changeLookDirection", at=@At("HEAD"), cancellable=true)
    private void wildbonds$mouse(double dx, double dy, CallbackInfo ci) {
        Entity player = (Entity)(Object)this;
        if (dev.wildbonds.client.ShellView.local(player) || DolphinView.moveMouse(player, dx, dy) || WallView.moveMouse(player, dx, dy)) ci.cancel();
    }

    @Inject(method="getRotationVec(F)Lnet/minecraft/util/math/Vec3d;", at=@At("HEAD"), cancellable=true)
    private void wildbonds$ray(float delta, CallbackInfoReturnable<Vec3d> cir) {
        Vec3d sight = WallView.sight((Entity)(Object)this, delta);
        if (sight != null) cir.setReturnValue(sight);
    }
}
