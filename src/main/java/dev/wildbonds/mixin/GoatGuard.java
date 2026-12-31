package dev.wildbonds.mixin;

import dev.wildbonds.persistence.Bonds;
import net.minecraft.entity.ai.brain.MemoryModuleType;
import net.minecraft.entity.passive.GoatEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GoatEntity.class)
abstract class GoatGuard {
    // A investida aplica impulso por fora da verificação normal de dano.
    @Inject(method="mobTick", at=@At("HEAD"))
    private void wildbonds$avoidRamming(CallbackInfo ci) {
        GoatEntity goat = (GoatEntity)(Object)this;
        if (!Bonds.bonded(goat)) return;
        var brain = goat.getBrain();
        if (brain.hasMemoryModule(MemoryModuleType.RAM_TARGET)) brain.forget(MemoryModuleType.RAM_TARGET);
        if (!brain.hasMemoryModule(MemoryModuleType.RAM_COOLDOWN_TICKS)) {
            brain.remember(MemoryModuleType.RAM_COOLDOWN_TICKS, 600);
        }
    }
}
