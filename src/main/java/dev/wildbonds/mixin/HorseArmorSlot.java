package dev.wildbonds.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.wildbonds.persistence.MountArmor;
import net.minecraft.entity.passive.HorseEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Bloqueia a entrada de uma segunda armadura no inventário nativo. A sela permanece disponível. */
@Mixin(HorseEntity.class)
abstract class HorseArmorSlot {
    @ModifyReturnValue(method="isHorseArmor",at=@At("RETURN"))
    private boolean wildbonds$oneArmor(boolean allowed) {
        return allowed && MountArmor.equipped((HorseEntity)(Object)this)==null;
    }
}
