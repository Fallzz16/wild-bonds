package dev.wildbonds.mixin;

import dev.wildbonds.mount.*;
import dev.wildbonds.persistence.*;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(SpiderEntity.class)
abstract class SpiderGround {
    @Inject(method="tick", at=@At("HEAD"))
    private void wildbonds$sample(CallbackInfo ci) {
        SpiderEntity spider = (SpiderEntity)(Object)this;
        if (spider.getWorld().isClient) WallPose.sample(spider);
    }

    // A subida automática do jogo disputaria o eixo vertical com o piloto.
    @Inject(method="isClimbing",at=@At("HEAD"),cancellable=true)
    private void wildbonds$manualControl(CallbackInfoReturnable<Boolean> cir) {
        SpiderEntity spider=(SpiderEntity)(Object)this;
        if(spider.getFirstPassenger() instanceof PlayerEntity && GroundMounts.saddled(spider))
            cir.setReturnValue(false);
    }
}
