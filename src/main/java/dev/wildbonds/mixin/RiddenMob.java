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

@Mixin(MobEntity.class)
abstract class RiddenMob {
    @Inject(method="checkDespawn",at=@At("HEAD"),cancellable=true)
    private void wildbonds$recovering(CallbackInfo ci) {
        if ((Family.pose((MobEntity)(Object)this)&Family.DOWN)!=0) ci.cancel();
    }

    @Inject(method="tickNewAi",at=@At("HEAD"),cancellable=true)
    private void wildbonds$steer(CallbackInfo ci) {
        MobEntity mob = (MobEntity)(Object)this;
        if (mob.hasPassengers() && MountStep.moving(mob) && MountStep.nativeMount(mob)) {
            SharedRide.brake(mob);
            ci.cancel();
            return;
        }
        if (Family.hold(mob)) {
            CompanionOrders.interruptRest(mob);
            mob.getNavigation().stop();
            mob.setForwardSpeed(0); mob.setSidewaysSpeed(0); mob.setJumping(false);
            if(!mob.hasVehicle()){
                var v=mob.getVelocity();
                double x=0,z=0;
                if(mob.getLeashHolder() instanceof PlayerEntity p && mob.distanceTo(p)>2.5){
                    var pull=p.getPos().subtract(mob.getPos()).normalize().multiply(.14/Math.max(1,mob.getWidth()));
                    x=pull.x; z=pull.z;
                }
                mob.setVelocity(x,v.y,z);
            }
            ci.cancel();return;
        }
        if (CompanionOrders.guidePair(mob)) {
            ci.cancel();
            return;
        }
        if (mob instanceof net.minecraft.entity.passive.IronGolemEntity) FerrabrasCabin.prompt(mob);
        CompanionOrders.animate(mob);
        BondGrowth.retry(mob);
        MountSkills.pasture(mob);
        if(mob instanceof net.minecraft.entity.passive.BatEntity bat && GreatFlightForm.bask(bat)){ci.cancel();return;}
        if (MountSkills.webbed(mob) || GroundMounts.drive(mob) || CompanionOrders.tick(mob)) ci.cancel();
    }
}
