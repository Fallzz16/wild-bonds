package dev.wildbonds.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.wildbonds.persistence.MountSkills;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.HorseEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
abstract class HorseJump {
    @org.spongepowered.asm.mixin.injection.Inject(method="tick",at=@At("TAIL"))
    private void wildbonds$keepBearing(org.spongepowered.asm.mixin.injection.callback.CallbackInfo ci){
        if((Object)this instanceof net.minecraft.entity.mob.MobEntity h && h.hasPassengers()){
            for(var r:h.getPassengerList()){
                var step=dev.wildbonds.persistence.MountStep.on(r,h);
                if(step!=null){dev.wildbonds.persistence.MountStep.steady(h,step);break;}
            }
        }
    }
    @ModifyReturnValue(method="getPassengerRidingPos",at=@At("RETURN"))
    private net.minecraft.util.math.Vec3d wildbonds$mountArc(net.minecraft.util.math.Vec3d original,net.minecraft.entity.Entity rider){
        if((Object)this instanceof net.minecraft.entity.mob.MobEntity h && rider instanceof net.minecraft.entity.player.PlayerEntity){
            if(dev.wildbonds.persistence.MountStep.nativeMount(h) && dev.wildbonds.mount.BackSupport.frame(h)!=null
                    && (h.getFirstPassenger()==null || h.getFirstPassenger()==rider)){
                original=h.getPos().add(0,dev.wildbonds.mount.BackSupport.level(h,0),0);
            }
            var step=dev.wildbonds.persistence.MountStep.on(rider,h);
            if(step!=null)return step.anchor(h,rider,original);
        }
        return original;
    }
    @com.llamalad7.mixinextras.injector.ModifyExpressionValue(method="onDismounted",
        at=@At(value="INVOKE",target="Lnet/minecraft/entity/Entity;updatePassengerForDismount(Lnet/minecraft/entity/LivingEntity;)Lnet/minecraft/util/math/Vec3d;"))
    private net.minecraft.util.math.Vec3d wildbonds$landing(net.minecraft.util.math.Vec3d original,net.minecraft.entity.Entity vehicle){
        var step=dev.wildbonds.persistence.MountStep.on((LivingEntity)(Object)this,vehicle);
        return step!=null&&step.to()==0&&step.from()==0?step.ground():original;
    }
    @ModifyReturnValue(method="getJumpVelocity(F)F",at=@At("RETURN"))
    private float wildbonds$jump(float initial) {
        return (Object)this instanceof HorseEntity horse && horse.hasPassengers()
            ? initial*MountSkills.jumpBonus(horse) : initial;
    }
}
