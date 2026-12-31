package dev.wildbonds.mixin;

import dev.wildbonds.persistence.Bonds;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
abstract class AttackGuard {
    @ModifyVariable(method="damage",at=@At("HEAD"),argsOnly=true,ordinal=0)
    private float wildbonds$shield(float value,net.minecraft.entity.damage.DamageSource source,float original) {
        return dev.wildbonds.persistence.Powers.damage((LivingEntity)(Object)this,source,value);
    }

    @ModifyVariable(method="takeKnockback",at=@At("HEAD"),argsOnly=true,ordinal=0)
    private double wildbonds$anchor(double amount) {
        return dev.wildbonds.persistence.IronSpider.is((LivingEntity)(Object)this)?amount*.15:amount;
    }

    @com.llamalad7.mixinextras.injector.ModifyExpressionValue(method="travel",at=@At(value="INVOKE",target="Lnet/minecraft/block/Block;getSlipperiness()F"))
    private float wildbonds$traction(float value) {
        return (Object)this instanceof MobEntity m && m.hasPassengers() && dev.wildbonds.persistence.Mutation.of(m)==dev.wildbonds.persistence.Mutation.GLACIARCA ? Math.min(value,.6f) : value;
    }

    @Inject(method="canTarget(Lnet/minecraft/entity/LivingEntity;)Z",at=@At("HEAD"),cancellable=true)
    private void wildbonds$protect(LivingEntity target,CallbackInfoReturnable<Boolean> cir) {
        if((Object)this instanceof MobEntity m && Bonds.blocked(m,target)) cir.setReturnValue(false);
    }
}
