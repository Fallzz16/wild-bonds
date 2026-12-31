package dev.wildbonds.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.wildbonds.persistence.Bonds;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.RavagerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CropBlock.class)
abstract class CropGuard {
    @ModifyExpressionValue(method="onEntityCollision", at=@At(value="INVOKE",
        target="Lnet/minecraft/world/GameRules;getBoolean(Lnet/minecraft/world/GameRules$Key;)Z"))
    private boolean wildbonds$crops(boolean allowed, BlockState state, World world, BlockPos pos, Entity entity) {
        return allowed && !(entity instanceof RavagerEntity ravager && Bonds.bonded(ravager));
    }
}
