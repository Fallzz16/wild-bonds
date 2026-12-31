package dev.wildbonds.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.wildbonds.persistence.Bonds;
import dev.wildbonds.persistence.GroundMounts;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.RavagerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RavagerEntity.class)
abstract class RavagerGuard {
    // Não altera a regra mundial. Só suprime a quebra de folhas por este devastador.
    @ModifyExpressionValue(method="tickMovement", at=@At(value="INVOKE",
        target="Lnet/minecraft/world/GameRules;getBoolean(Lnet/minecraft/world/GameRules$Key;)Z"))
    private boolean wildbonds$leaves(boolean allowed) {
        RavagerEntity ravager = (RavagerEntity)(Object)this;
        return allowed && !Bonds.bonded(ravager)
            && !(ravager.getWorld().isClient && GroundMounts.saddled(ravager));
    }

    // O rugido aplica impulso separadamente do dano.
    @Inject(method="knockBack(Lnet/minecraft/entity/Entity;)V", at=@At("HEAD"), cancellable=true)
    private void wildbonds$allies(Entity target, CallbackInfo ci) {
        if (Bonds.blocked((RavagerEntity)(Object)this, target)) ci.cancel();
    }
}
