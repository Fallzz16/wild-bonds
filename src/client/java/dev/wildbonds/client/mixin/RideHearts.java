package dev.wildbonds.client.mixin;

import dev.wildbonds.client.RideBars;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(InGameHud.class)
abstract class RideHearts {
    @Inject(method="getHeartCount",at=@At("HEAD"),cancellable=true)
    private void wildbonds$bars(LivingEntity vehicle,CallbackInfoReturnable<Integer> cir){
        if(RideBars.replaces(vehicle))cir.setReturnValue(0);
    }
}
