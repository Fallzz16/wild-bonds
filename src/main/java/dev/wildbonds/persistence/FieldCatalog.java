package dev.wildbonds.persistence;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.*;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import java.util.*;

/** Uma única aba. O cliente filtra as pilhas, o servidor resolve a linhagem. */
public final class FieldCatalog {
    private FieldCatalog(){}
    public static ItemGroup group;
    public static final Item BROOD=new Item(new Item.Settings().maxCount(1)){
        @Override public Text getName(ItemStack stack){
            var id=form(stack);
            return id.isEmpty()?Text.literal("Ovo de gestação"):Text.literal("Ovo de gestação • ").append(Text.translatable("entity.wildbonds."+id));
        }
        @Override public void appendTooltip(ItemStack stack,TooltipContext context,List<Text> tip,TooltipType type){
            var line=Lineages.byId(form(stack));
            if(line!=null)tip.add(Text.literal(line.wet()?"Ninho aquático":"Ninho terrestre").formatted(Formatting.AQUA));
            tip.add(Text.literal("Criativo • incuba sem mãe em 30 s").formatted(Formatting.GRAY));
        }
        @Override public ActionResult useOnBlock(ItemUsageContext ctx){
            var player=ctx.getPlayer();
            if(player==null||!player.isCreative()||ctx.getSide()!=net.minecraft.util.math.Direction.UP)return ActionResult.FAIL;
            if(!(player instanceof ServerPlayerEntity p))return ActionResult.SUCCESS;
            var pos=ctx.getBlockPos().up();
            var line=Lineages.byId(form(ctx.getStack()));
            if(line==null||!p.getServerWorld().isInBuildLimit(pos)||!p.canPlaceOn(pos,ctx.getSide(),ctx.getStack())
               ||!p.getServerWorld().canPlayerModifyAt(p,pos))return ActionResult.FAIL;
            return Nursery.demo(p,pos,line);
        }
    };
    public static String form(ItemStack stack){
        if(stack.getItem() instanceof HybridEgg egg)return egg.cross().id();
        if(!stack.isOf(BROOD))return "";
        return stack.getOrDefault(DataComponentTypes.CUSTOM_DATA,NbtComponent.DEFAULT).copyNbt().getString("form");
    }
    public static ItemStack brood(HybridEgg egg){
        var n=new NbtCompound();n.putString("form",egg.cross().id());
        var stack=new ItemStack(BROOD);stack.set(DataComponentTypes.CUSTOM_DATA,NbtComponent.of(n));
        return stack;
    }
    static void register(){
        Registry.register(Registries.ITEM,Identifier.of("wildbonds","ovo_gestacao"),BROOD);
        group=Registry.register(Registries.ITEM_GROUP,Identifier.of("wildbonds","campo"),FabricItemGroup.builder()
            .displayName(Text.literal("Wild Bonds")).icon(()->Atlas.ITEMS[0].getDefaultStack())
            .entries((ctx,out)->{
                for(int i=0;i<=Atlas.VOLUMES;i++)out.add(Atlas.ITEMS[i]);
                out.add(Atlas.ITEMS[18]);
                for(var item:Registries.ITEM){
                    if(!Registries.ITEM.getId(item).getNamespace().equals("wildbonds")||item==BROOD||item instanceof HybridEgg)continue;
                    int index=Arrays.asList(Atlas.ITEMS).indexOf(item);
                    if(index<0||index==19)out.add(item);
                }
                for(var egg:HybridEgg.all())out.add(egg);
                for(var egg:HybridEgg.all())out.add(brood(egg));
            }).build());
    }
}
