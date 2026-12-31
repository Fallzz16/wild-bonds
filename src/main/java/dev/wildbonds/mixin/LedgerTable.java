package dev.wildbonds.mixin;
import dev.wildbonds.persistence.LedgerRecipe;
import java.util.Optional;
import net.minecraft.block.CrafterBlock;
import net.minecraft.recipe.*;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CrafterBlock.class)
abstract class LedgerTable {
    // O fabricador automático só desconta uma unidade e ignora quantidades no cache.
    @Inject(method="getCraftingRecipe",at=@At("HEAD"),cancellable=true)
    private static void wildbonds$table(World w,CraftingRecipeInput grid,CallbackInfoReturnable<Optional<RecipeEntry<CraftingRecipe>>> cir){
        if(LedgerRecipe.valid(grid))cir.setReturnValue(Optional.empty());
    }
}
