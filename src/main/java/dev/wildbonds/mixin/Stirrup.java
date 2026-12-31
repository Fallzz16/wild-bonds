package dev.wildbonds.mixin;

import dev.wildbonds.persistence.MountStep;
import net.minecraft.entity.*;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(AbstractHorseEntity.class)
abstract class Stirrup {
    @org.spongepowered.asm.mixin.Unique private int wildbonds$takeUp;
    @com.llamalad7.mixinextras.injector.ModifyExpressionValue(method="tickControlled",
        at=@At(value="INVOKE",target="Lnet/minecraft/entity/passive/AbstractHorseEntity;getControlledRotation(Lnet/minecraft/entity/LivingEntity;)Lnet/minecraft/util/math/Vec2f;"))
    private Vec2f wildbonds$firstTurn(Vec2f input) {
        var h=(AbstractHorseEntity)(Object)this;
        if(wildbonds$takeUp<=0 || !MountStep.supported(h))return input;
        float diff=MathHelper.wrapDegrees(input.y-h.getYaw());
        float limit=7+(14-wildbonds$takeUp)*1.45f;
        if(Math.abs(diff)<=limit){wildbonds$takeUp=0;return input;}
        wildbonds$takeUp--;
        return new Vec2f(input.x,h.getYaw()+MathHelper.clamp(diff,-limit,limit));
    }
    @Inject(method="tickControlled",at=@At("HEAD"),cancellable=true)
    private void wildbonds$steady(PlayerEntity p, Vec3d movement,CallbackInfo ci){
        if(MountStep.on(p,(Entity)(Object)this)!=null){
            wildbonds$takeUp=14;
            ci.cancel();
        }
    }
}
