package dev.wildbonds.mixin;

import dev.wildbonds.mount.*;
import dev.wildbonds.persistence.*;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(PlayerEntity.class)
abstract class SafeExit {
    @Inject(method="shouldDismount",at=@At("RETURN"),cancellable=true)
    private void wildbonds$room(CallbackInfoReturnable<Boolean> cir) {
        PlayerEntity p=(PlayerEntity)(Object)this;
        if(cir.getReturnValueZ() && p.getVehicle() instanceof net.minecraft.entity.mob.MobEntity h
                && MountStep.supported(h) && h.isAlive() && p.isAlive()){
            if(p instanceof ServerPlayerEntity sp)MountStep.exit(sp,h);
            cir.setReturnValue(false);
            return;
        }
        if(cir.getReturnValueZ() && !p.getWorld().isClient && p.getVehicle() instanceof MobEntity m
                && GroundMounts.active(m) && m.isAlive() && p.isAlive()
                && RidingSpace.exit(m,p)==null) {
            if(p.age%20==0) p.sendMessage(net.minecraft.text.Text.translatable(
                WallPose.get(m)==null ? "wildbonds.bond.no_exit" : "wildbonds.climb.no_exit"),true);
            cir.setReturnValue(false);
        }
    }
}
