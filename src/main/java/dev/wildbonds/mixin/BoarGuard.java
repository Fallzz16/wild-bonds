package dev.wildbonds.mixin;

import dev.wildbonds.mount.*;
import dev.wildbonds.persistence.*;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin({HoglinEntity.class,ZoglinEntity.class,RavagerEntity.class,IronGolemEntity.class})
abstract class BoarGuard {
    // Nega também os efeitos secundários dos ataques contra alvos protegidos.
    @Inject(method="tryAttack",at=@At("HEAD"),cancellable=true)
    private void wildbonds$cancel(Entity target,CallbackInfoReturnable<Boolean> cir) {
        if(Bonds.blocked((MobEntity)(Object)this,target)) cir.setReturnValue(false);
    }
}
