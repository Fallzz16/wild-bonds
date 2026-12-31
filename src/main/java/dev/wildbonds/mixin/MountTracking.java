package dev.wildbonds.mixin;

import dev.wildbonds.persistence.GroundMounts;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.network.EntityTrackerEntry;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EntityTrackerEntry.class)
abstract class MountTracking {
    @Shadow @Final private Entity entity;
    @Shadow @Final private int tickInterval;

    @Redirect(method = "tick", at = @At(value = "FIELD",
        target = "Lnet/minecraft/server/network/EntityTrackerEntry;tickInterval:I"))
    private int wildbonds$mountedInterval(EntityTrackerEntry entry) {
        return entity instanceof MobEntity mob && GroundMounts.active(mob) ? 1 : tickInterval;
    }
}
