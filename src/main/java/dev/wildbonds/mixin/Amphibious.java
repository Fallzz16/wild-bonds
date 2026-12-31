package dev.wildbonds.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.wildbonds.mount.WallPose;
import dev.wildbonds.persistence.Mutation;
import dev.wildbonds.persistence.MarineEpic;
import net.minecraft.entity.passive.DolphinEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DolphinEntity.class)
abstract class Amphibious {
    // Só altera o ramo que causa ressecamento e pulos aleatórios em terra.
    @ModifyExpressionValue(method="tick",at=@At(value="INVOKE",target="Lnet/minecraft/entity/passive/DolphinEntity;isWet()Z"))
    private boolean wildbonds$adapted(boolean wet) {
        return wet || Mutation.abissal((DolphinEntity)(Object)this);
    }

    @Inject(method="tick",at=@At("HEAD"))
    private void wildbonds$sample(CallbackInfo ci) {
        var mob=(DolphinEntity)(Object)this;
        if (mob.getWorld().isClient) {
            if (Mutation.abissal(mob)) WallPose.sample(mob);
            return;
        }
        var epic = MarineEpic.of(mob);
        if (epic == null || !mob.isSubmergedInWater()) return;
        // Os dois respiradores de ar voltam à superfície. Os demais vivem submersos.
        if (epic != MarineEpic.MOSASSAURO && epic != MarineEpic.CACHARONTE) mob.setAir(mob.getMaxAir());
        else if (mob.age % 3 != 0 && mob.getAir() > 0) mob.setAir(Math.min(mob.getMaxAir(), mob.getAir() + 1));
    }
}
