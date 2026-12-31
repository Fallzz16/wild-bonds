package dev.wildbonds.mixin;

import dev.wildbonds.persistence.Bonds;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MobEntity.class)
abstract class TargetGuard {
    @Inject(method="setTarget",at=@At("HEAD"),cancellable=true)
    private void wildbonds$protect(LivingEntity target, CallbackInfo ci) {
        if(Bonds.blocked((MobEntity)(Object)this,target)) ci.cancel();
    }
}
