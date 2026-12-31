package dev.wildbonds.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.*;
import dev.wildbonds.persistence.MountSkills;
import java.util.function.Consumer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameterSet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
abstract class HuntLoot {
    @WrapOperation(method="dropLoot",at=@At(value="INVOKE",
        target="Lnet/minecraft/loot/LootTable;generateLoot(Lnet/minecraft/loot/context/LootContextParameterSet;JLjava/util/function/Consumer;)V"))
    private void wildbonds$hunt(LootTable table,LootContextParameterSet context,long seed,Consumer<ItemStack> drop,
            Operation<Void> original,DamageSource source,boolean byPlayer) {
        Consumer<ItemStack> route=stack -> {
            if (!MountSkills.hunt((LivingEntity)(Object)this,source,stack)) drop.accept(stack);
        };
        original.call(table,context,seed,route);
    }
}
