package dev.wildbonds.mixin;

import dev.wildbonds.persistence.Genome;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnimalEntity.class)
abstract class Offspring {
    @Inject(method="breed(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/entity/passive/AnimalEntity;Lnet/minecraft/entity/passive/PassiveEntity;)V",at=@At("HEAD"))
    private void wildbonds$inherit(ServerWorld world,AnimalEntity mate,PassiveEntity baby,CallbackInfo ci){
        Genome.breed((AnimalEntity)(Object)this,mate,baby);
    }
}
