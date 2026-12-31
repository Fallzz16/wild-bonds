package dev.wildbonds.client;

import dev.wildbonds.persistence.*;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import java.util.*;

/** Mesmas famílias da animação, inclusive nos híbridos cuja IA usa outro corpo. */
public final class CreativeShelf {
    private CreativeShelf(){}
    public static final String ALL="Tudo", FIELD="Campo", ARMOR="Armaduras", SPAWN="Invocação", NEST="Gestação";
    public static final List<String> pages=new ArrayList<>(List.of(ALL,FIELD,ARMOR,SPAWN,NEST));
    private static final Map<String,String> families=new HashMap<>();
    private static String family(String id){
        if(BatFlight.matches(id))return "Morcegos";
        if(BeeFlight.matches(id))return "Abelhas";
        if(ParrotFlight.matches(id))return "Papagaios";
        if(ChickenMotion.matches(id))return "Galinhas";
        if(FrogLeap.matches(id))return "Sapos";
        if(MarineEpic.byId(id)!=null)return "Abissais";
        var style=GroupStyle.of(id);
        var form=Mutation.byId(id);
        String key=style!=null?style.name():form==null?"SPIDER":Registries.ENTITY_TYPE.getId(form.base).getPath().toUpperCase(Locale.ROOT);
        return switch(key){
            case "SPIDER","CAVE_SPIDER"->"Aracnídeos"; case "HORSE","DONKEY","MULE"->"Equinos";
            case "ARMADILLO"->"Tatus"; case "CAMEL"->"Camelos"; case "CAT","OCELOT"->"Felinos";
            case "COW","MOOSHROOM"->"Bovinos"; case "DOLPHIN"->"Golfinhos"; case "FOX"->"Raposas";
            case "GOAT"->"Cabras"; case "HOGLIN"->"Hoglins"; case "IRON_GOLEM"->"Golens";
            case "LLAMA"->"Lhamas"; case "PANDA"->"Pandas"; case "PIG"->"Porcos";
            case "POLAR_BEAR"->"Ursos"; case "RABBIT"->"Coelhos"; case "RAVAGER"->"Devastadores";
            case "SHEEP"->"Ovelhas"; case "SNIFFER"->"Farejadores"; case "STRIDER"->"Lavapés";
            case "TURTLE"->"Tartarugas"; case "WOLF"->"Lobos"; case "BEE"->"Abelhas";
            case "BAT"->"Morcegos"; case "FROG"->"Sapos"; case "PARROT"->"Papagaios";
            case "CHICKEN"->"Galinhas"; case "SQUID","GLOW_SQUID"->"Lulas"; case "AXOLOTL"->"Axolotes";
            default->Text.translatable("entity.minecraft."+key.toLowerCase(Locale.ROOT)).getString();
        };
    }
    public static String category(ItemStack stack){
        if(stack.getItem() instanceof MountArmor.Plating)return ARMOR;
        String id=FieldCatalog.form(stack);
        return id.isEmpty()?FIELD:families.computeIfAbsent(id,CreativeShelf::family);
    }
    public static final Map<String,Integer> counts=new HashMap<>();
    public static final Map<String,ItemStack> icons=new HashMap<>();
    // Ícones do próprio jogo representam hábitos, recursos e equipamentos das famílias.
    private static Item emblem(String family){
        return switch(family){
            case "Abelhas"->Items.HONEYCOMB; case "Abissais"->Items.NAUTILUS_SHELL;
            case "Aracnídeos"->Items.SPIDER_EYE; case "Bovinos"->Items.MILK_BUCKET;
            case "Cabras"->Items.GOAT_HORN; case "Camelos"->Items.CACTUS;
            case "Coelhos"->Items.RABBIT_FOOT; case "Devastadores"->Items.CROSSBOW;
            case "Equinos"->Items.SADDLE; case "Farejadores"->Items.TORCHFLOWER;
            case "Felinos"->Items.COD; case "Galinhas"->Items.EGG;
            case "Golens"->Items.IRON_INGOT; case "Golfinhos"->Items.SALMON;
            case "Hoglins"->Items.CRIMSON_FUNGUS; case "Lavapés"->Items.WARPED_FUNGUS_ON_A_STICK;
            case "Lhamas"->Items.YELLOW_CARPET; case "Lobos"->Items.BONE;
            case "Morcegos"->Items.POINTED_DRIPSTONE; case "Ovelhas"->Items.SHEARS;
            case "Pandas"->Items.BAMBOO; case "Papagaios"->Items.FEATHER;
            case "Porcos"->Items.CARROT; case "Raposas"->Items.SWEET_BERRIES;
            case "Sapos"->Items.LILY_PAD; case "Tartarugas"->Items.TURTLE_HELMET;
            case "Tatus"->Items.ARMADILLO_SCUTE; case "Ursos"->Items.HONEY_BOTTLE;
            default->null;
        };
    }
    private static void index(String category,ItemStack stack){
        counts.merge(category,1,Integer::sum);
        if(!icons.containsKey(category)){
            var item=emblem(category);
            icons.put(category,item==null?stack:item.getDefaultStack());
        }
    }
    public static Collection<ItemStack> filter(Collection<ItemStack> input,String selected){
        if(pages.size()==5){
            var groups=new TreeSet<String>();
            for(var stack:input)if(stack.getItem() instanceof HybridEgg)groups.add(category(stack));
            pages.addAll(groups);
        }
        counts.clear();icons.clear();
        icons.put(FIELD,Atlas.ITEMS[18].getDefaultStack());
        var result=new ArrayList<ItemStack>();
        var keys=new IdentityHashMap<ItemStack,String>();
        for(var stack:input){
            index(ALL,stack);
            index(category(stack),stack);
            if(stack.getItem() instanceof HybridEgg)index(SPAWN,stack);
            if(stack.isOf(FieldCatalog.BROOD))index(NEST,stack);
            if(selected.equals(ALL)||selected.equals(category(stack))||
                selected.equals(SPAWN)&&stack.getItem() instanceof HybridEgg||
                selected.equals(NEST)&&stack.isOf(FieldCatalog.BROOD)){
                result.add(stack);
                keys.put(stack,(char)(65+pages.indexOf(category(stack)))+FieldCatalog.form(stack));
            }
        }
        // Em cada família o ovo de invocação fica junto ao ovo que incuba.
        result.sort(Comparator.comparing(keys::get));
        return result;
    }
}
