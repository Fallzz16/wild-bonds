package dev.wildbonds.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.wildbonds.persistence.Bonds;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.entity.passive.MooshroomEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MooshroomEntity.class)
abstract class MooshroomBond {
    // A tosquia cria a vaca diretamente e não passa pelo evento de conversão.
    @WrapOperation(method="sheared", at=@At(value="INVOKE",
        target="Lnet/minecraft/world/World;spawnEntity(Lnet/minecraft/entity/Entity;)Z"))
    private boolean wildbonds$keepBond(World world, Entity replacement, Operation<Boolean> spawn) {
        boolean spawned = spawn.call(world, replacement);
        if (spawned && replacement instanceof CowEntity cow) {
            Bonds.transferBond((MooshroomEntity)(Object)this, cow);
        }
        return spawned;
    }
}
