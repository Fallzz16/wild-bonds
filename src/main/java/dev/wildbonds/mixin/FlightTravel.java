package dev.wildbonds.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.*;
import dev.wildbonds.mount.GroundSeat;
import dev.wildbonds.persistence.GroundMounts;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
abstract class FlightTravel {
    @WrapOperation(method="tickMovement",at=@At(value="INVOKE",target="Lnet/minecraft/entity/LivingEntity;travel(Lnet/minecraft/util/math/Vec3d;)V"))
    private void wildbonds$fly(LivingEntity entity,Vec3d input,Operation<Void> original){
        if(entity instanceof MobEntity m && GroundSeat.forType(m.getType())==GroundSeat.AIR && GroundMounts.active(m)){
            m.move(MovementType.SELF,m.getVelocity());
        }else original.call(entity,input);
    }
}
