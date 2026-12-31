package dev.wildbonds.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.wildbonds.persistence.MountSkills;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({AbstractHorseEntity.class,StriderEntity.class})
abstract class TravelSpeed {
    @ModifyReturnValue(method="getSaddledSpeed",at=@At("RETURN"))
    private float wildbonds$pace(float initial) {
        return initial * MountSkills.travelBonus((MobEntity)(Object)this) * dev.wildbonds.persistence.Powers.pace((MobEntity)(Object)this);
    }
}
