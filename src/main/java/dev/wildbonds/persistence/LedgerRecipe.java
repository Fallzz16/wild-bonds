package dev.wildbonds.persistence;

import net.minecraft.item.*;
import net.minecraft.recipe.*;
import net.minecraft.recipe.input.CraftingRecipeInput;
import net.minecraft.recipe.book.CraftingRecipeCategory;
import net.minecraft.registry.*;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

/** A bancada tradicional testa a quantidade antes de liberar o resultado. */
public final class LedgerRecipe extends SpecialCraftingRecipe {
    private static final Item[] GRID={Items.OBSIDIAN,Items.REDSTONE,Items.OBSIDIAN,
        Items.DIAMOND,Items.PAPER,Items.DIAMOND,Items.OBSIDIAN,Items.EMERALD,Items.OBSIDIAN};
    private static final int[] COST={4,1,4,15,1,15,4,25,4};
    public static final RecipeSerializer<LedgerRecipe> SERIALIZER=new SpecialRecipeSerializer<>(LedgerRecipe::new);
    static void register(){
        Registry.register(Registries.RECIPE_SERIALIZER,Identifier.of("wildbonds","prancheta_atualizada"),SERIALIZER);
    }
    public LedgerRecipe(CraftingRecipeCategory category){super(category);}
    public static int cost(int slot){return COST[slot];}
    public static boolean valid(CraftingRecipeInput in){
        if(in.getWidth()!=3||in.getHeight()!=3)return false;
        for(int i=0;i<9;i++){
            var stack=in.getStackInSlot(i);
            if(!stack.isOf(GRID[i])||stack.getCount()<COST[i])return false;
        }
        return true;
    }
    @Override public boolean matches(CraftingRecipeInput in,World w){return valid(in);}
    @Override public boolean fits(int width,int height){return width==3&&height==3;}
    @Override public ItemStack craft(CraftingRecipeInput in,RegistryWrapper.WrapperLookup registry){
        return valid(in)?new ItemStack(Atlas.LEDGER):ItemStack.EMPTY;
    }
    @Override public RecipeSerializer<?> getSerializer(){return SERIALIZER;}
}
