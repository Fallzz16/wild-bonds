package dev.wildbonds.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.*;
import dev.wildbonds.persistence.MountSkills;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.passive.SheepEntity;
import net.minecraft.item.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SheepEntity.class)
abstract class SheepWool {
    @WrapOperation(method="sheared",at=@At(value="INVOKE",
        target="Lnet/minecraft/entity/passive/SheepEntity;dropItem(Lnet/minecraft/item/ItemConvertible;I)Lnet/minecraft/entity/ItemEntity;"))
    private ItemEntity wildbonds$wool(SheepEntity sheep,ItemConvertible item,int count,Operation<ItemEntity> original) {
        if (!MountSkills.valid(sheep)) return original.call(sheep,item,count);
        MountSkills.wool(sheep,new ItemStack(item,count));
        return null;
    }
}
