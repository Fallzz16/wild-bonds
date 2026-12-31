package dev.wildbonds.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.*;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import dev.wildbonds.persistence.LedgerRecipe;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.CraftingResultSlot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CraftingResultSlot.class)
abstract class LedgerCost {
    // O shift-clique já esvaziou a pilha de saída. Confira a grade antes da primeira retirada.
    @WrapOperation(method="onTakeItem",at=@At(value="INVOKE",target="Lnet/minecraft/inventory/RecipeInputInventory;removeStack(II)Lnet/minecraft/item/ItemStack;"))
    private ItemStack wildbonds$pay(RecipeInputInventory inv,int slot,int count,Operation<ItemStack> original,
                                    @Share("ledger") LocalBooleanRef ledger){
        if(slot==0&&inv.getWidth()==3&&inv.getHeight()==3)
            ledger.set(LedgerRecipe.valid(inv.createRecipeInput()));
        return original.call(inv,slot,ledger.get()?LedgerRecipe.cost(slot):count);
    }
}
