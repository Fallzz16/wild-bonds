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

@Mixin(ServerPlayerEntity.class)
abstract class PilotInput {
    @Inject(method="updateInput",at=@At("TAIL"))
    private void wildbonds$passInput(float side,float forward,boolean jump,boolean sneak,CallbackInfo ci) {
        GroundMounts.input((ServerPlayerEntity)(Object)this,side,forward,jump);
    }
}
