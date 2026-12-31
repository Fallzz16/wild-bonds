package dev.wildbonds.persistence;

import java.util.*;
import net.minecraft.item.*;
import static net.minecraft.item.Items.*;

public final class Lineages {
    static final int DAY = 24000;
    /** A versão natural usa os mesmos controles e a mesma linhagem da épica. */
    public record Variant(String epic,String natural,String parent,Item gift) {
        public int cost(){return gift==BLUE_ICE?8:gift==FEATHER?48:24;}
        public String name(boolean common){
            String key=common?natural:epic;
            String label=switch(key){
                case "serrano" -> "Cavalo-serrano";
                case "montes" -> "Urso-montês";
                case "marinho" -> "Golfinho-de-casco";
                default -> Character.toUpperCase(key.charAt(0))+key.substring(1);
            };
            return net.minecraft.text.Text.translatableWithFallback("entity.wildbonds."+key,label).getString();
        }
    }
    public static final List<Variant> VARIANTS=List.of(
        new Variant("glaciarca","montes","polar_bear",BLUE_ICE),
        new Variant("altaneiro","serrano","horse",FEATHER),
        new Variant("coralume","marinho","dolphin",PRISMARINE_SHARD));
    public static Variant variant(String id){
        for(var v:VARIANTS) if(v.epic.equals(id)) return v;
        return null;
    }
    static Variant recipient(String species){
        for(var v:VARIANTS) if(v.parent.equals(species)) return v;
        return null;
    }
    static String offspring(net.minecraft.nbt.NbtCompound baby){
        String id=baby.getString("form");
        var v=variant(id);
        if(v!=null) return v.name(baby.getBoolean("natural"));
        return id.isEmpty()?id:net.minecraft.text.Text.translatableWithFallback("entity.wildbonds."+id,
                switch(id){
                    case "capriao" -> "Caprião";
                    case "couraca" -> "Couraça";
                    case "bambui" -> "Bambuí";
                    case "camurca" -> "Camurça";
                    case "cagado" -> "Cágado";
                    case "ruao" -> "Ruão";
                    case "domino" -> "Dominó";
                    case "bisao" -> "Bisão";
                    case "fucudo" -> "Fuçudo";
                    case "pelucia" -> "Pelúcia";
                    case "carneirao" -> "Carneirão";
                    case "algodao" -> "Algodão";
                    case "terrario" -> "Terrário";
                    case "sargaco" -> "Sargaço";
                    case "couracado" -> "Couraçado";
                    case "geiser" -> "Gêiser";
                    case "trovao" -> "Trovão";
                    case "faisca" -> "Faísca";
                    case "zangao" -> "Zangão";
                    case "tamara" -> "Tâmara";
                    case "orquidea" -> "Orquídea";
                    case "oasis" -> "Oásis";
                    case "ariete" -> "Aríete";
                    case "anemona" -> "Anêmona";
                    case "trufao" -> "Trufão";
                    case "dunario" -> "Dunário";
                    case "bastiao" -> "Bastião";
                    case "micelion" -> "Micélion";
                    default -> Character.toUpperCase(id.charAt(0))+id.substring(1);
                }).getString();
    }
    public record Diet(Item food,int count) {}
    public static final Map<String,Diet> DIETS = Map.ofEntries(
    // <linhagens74dietas>
        Map.entry("wolf",new Diet(BEEF,8)),
        Map.entry("cat",new Diet(COD,6)),
        Map.entry("fox",new Diet(SWEET_BERRIES,8)),
        Map.entry("rabbit",new Diet(CARROT,5)),
        Map.entry("chicken",new Diet(WHEAT_SEEDS,5)),
        Map.entry("bee",new Diet(DANDELION,6)),
        Map.entry("armadillo",new Diet(SPIDER_EYE,8)),
        Map.entry("parrot",new Diet(MELON_SEEDS,7)),
        Map.entry("llama",new Diet(HAY_BLOCK,6)),
        Map.entry("ocelot",new Diet(SALMON,7)),
        Map.entry("bat",new Diet(CHICKEN,8)),
        Map.entry("frog",new Diet(SLIME_BALL,6)),
        Map.entry("cave_spider",new Diet(FERMENTED_SPIDER_EYE,10)),
    // </linhagens74>
    // WB113diet begin
        Map.entry("axolotl",new Diet(TROPICAL_FISH,5)),
        Map.entry("donkey",new Diet(GOLDEN_CARROT,5)),
        Map.entry("squid",new Diet(INK_SAC,6)),
        Map.entry("glow_squid",new Diet(GLOW_INK_SAC,6)),
        Map.entry("allay",new Diet(AMETHYST_SHARD,6)),
    // WB113diet end
        Map.entry("cow",new Diet(WHEAT,6)), Map.entry("mooshroom",new Diet(WHEAT,6)),
        Map.entry("sheep",new Diet(WHEAT,6)), Map.entry("pig",new Diet(CARROT,6)),
        Map.entry("horse",new Diet(GOLDEN_CARROT,4)), Map.entry("goat",new Diet(WHEAT,8)),
        Map.entry("turtle",new Diet(SEAGRASS,8)), Map.entry("camel",new Diet(CACTUS,8)),
        Map.entry("sniffer",new Diet(TORCHFLOWER_SEEDS,4)), Map.entry("dolphin",new Diet(COD,10)),
        Map.entry("polar_bear",new Diet(SALMON,10)), Map.entry("panda",new Diet(BAMBOO,16)),
        Map.entry("strider",new Diet(WARPED_FUNGUS,10)), Map.entry("spider",new Diet(SPIDER_EYE,8)),
        Map.entry("iron_golem",new Diet(IRON_INGOT,9)), Map.entry("hoglin",new Diet(CRIMSON_FUNGUS,16)),
        Map.entry("ravager",new Diet(HAY_BLOCK,20)));
    // Os três convidados só têm uma combinação cada. Não entram na matriz triangular.
    private static final Map<String,Diet> GUESTS=Map.of(
        "snow_golem",new Diet(SNOWBALL,6),"zombie_horse",new Diet(ROTTEN_FLESH,8),
        "skeleton_horse",new Diet(BONE,8));
    public static Diet diet(String id){return DIETS.getOrDefault(id,GUESTS.get(id));}
    public static Item ingredient(String species) {
        return species.equals("mooshroom") ? RED_MUSHROOM : diet(species).food();
    }
    private static final Set<String> NEW_PARENTS=Set.of("wolf","cat","fox","rabbit","chicken","bee","armadillo",
        "parrot","llama","ocelot","bat","frog","cave_spider","axolotl","donkey","squid","glow_squid","allay");
    public static boolean aquaticParent(String id){
        return switch(id){
            case "dolphin","squid","glow_squid","axolotl" -> true;
            default -> false;
        };
    }
    static boolean aquaticParent(net.minecraft.entity.Entity m){
        return m instanceof net.minecraft.entity.passive.DolphinEntity || m instanceof net.minecraft.entity.passive.SquidEntity
            || m instanceof net.minecraft.entity.passive.AxolotlEntity;
    }
    public record Cross(String id,String a,String b,int gestation,int incubation,int growth) {
        public Cross {
            if(diet(a)==null || diet(b)==null) throw new IllegalArgumentException("Pais inválidos em "+id);
        }
        boolean matches(String x,String y) { return a.equals(x)&&b.equals(y)||a.equals(y)&&b.equals(x); }
        // Apenas os pares vanilla da mesma espécie não têm uma forma de filhote.
        public boolean laysEgg(){return !id.isEmpty();}
        public boolean wet(){ return aquaticParent(a) || aquaticParent(b); }
        public boolean expanded(){return NEW_PARENTS.contains(b)||id.equals("micelia");}
        boolean dryBank(net.minecraft.entity.Entity mother){
            return (expanded() && wet() && mother instanceof net.minecraft.entity.mob.MobEntity && !aquaticParent(mother))
                || id.equals("geiser") && mother instanceof net.minecraft.entity.passive.StriderEntity
                || MarineEpic.byId(id) != null && mother instanceof net.minecraft.entity.mob.MobEntity
                    && !(mother instanceof net.minecraft.entity.passive.DolphinEntity);
        }
    }
    public static final List<Cross> ALL = List.of(
        new Cross("aracnogolem","spider","iron_golem",1,2,3),
        new Cross("bastiao","ravager","iron_golem",2,3,4),
        new Cross("cabranha","spider","goat",1,1,2),
        new Cross("coralume","dolphin","turtle",1,2,3),
        new Cross("ursabrasa","polar_bear","hoglin",1,2,3),
        new Cross("altaneiro","horse","goat",1,1,2),
        new Cross("musgante","panda","sniffer",1,1,2),
        new Cross("abissal","spider","dolphin",2,3,4),
        new Cross("colosso","ravager","turtle",2,3,5),
        new Cross("inferocino","hoglin","horse",1,2,3),
        new Cross("glaciarca","polar_bear","goat",1,2,3),
        new Cross("micelion","mooshroom","spider",1,2,3),
        new Cross("eremita","camel","sniffer",1,2,3),
        new Cross("boiadeiro","horse","cow",1,1,2),
        new Cross("veludo","horse","sheep",1,1,2),
        new Cross("dunario","horse","camel",1,1,2),
        new Cross("cerdoso","horse","pig",1,1,2),
        new Cross("bamburso","polar_bear","panda",1,2,3),
        new Cross("lanurso","polar_bear","sheep",1,1,2),
        new Cross("cascurso","polar_bear","turtle",1,2,3),
        new Cross("rochedo","ravager","goat",2,2,3),
        new Cross("rubrombo","ravager","mooshroom",2,2,3),
        new Cross("cornamar","dolphin","goat",1,2,3),
        new Cross("marfim","dolphin","polar_bear",1,2,3),
        new Cross("floronte","sniffer","mooshroom",1,2,3),
        new Cross("trufao","sniffer","pig",1,1,2),
        new Cross("fiandeira","spider","sheep",1,1,2),
        new Cross("aranquel","spider","turtle",1,2,3),
        new Cross("novelo","cow","sheep",1,1,2),
        new Cross("capriao","cow","goat",1,1,2),
        new Cross("malhado","cow","pig",1,1,2),
        new Cross("jabuboi","cow","turtle",1,1,2),
        new Cross("cupim","cow","camel",1,1,2),
        new Cross("pompom","pig","sheep",1,1,2),
        new Cross("torresmo","pig","goat",1,1,2),
        new Cross("couraca","pig","turtle",1,1,2),
        new Cross("pintado","pig","mooshroom",1,1,2),
        new Cross("queixada","pig","hoglin",1,2,3),
        new Cross("floco","goat","sheep",1,1,2),
        new Cross("bambui","goat","panda",1,1,2),
        new Cross("quelina","goat","turtle",1,1,2),
        new Cross("amanita","goat","mooshroom",1,1,2),
        new Cross("camurca","goat","camel",1,1,2),
        new Cross("mimoso","panda","cow",1,1,2),
        new Cross("goiaba","panda","pig",1,1,2),
        new Cross("merengue","panda","sheep",1,1,2),
        new Cross("cagado","panda","turtle",1,1,2),
        new Cross("canela","panda","mooshroom",1,1,2),
        new Cross("ruao","horse","mooshroom",1,1,2),
        new Cross("domino","horse","panda",1,1,2),
        new Cross("cascote","horse","turtle",1,1,2),
        new Cross("boreal","horse","polar_bear",1,2,3),
        new Cross("samambaia","horse","sniffer",1,2,3),
        new Cross("bisao","polar_bear","cow",1,2,3),
        new Cross("cogurso","polar_bear","mooshroom",1,2,3),
        new Cross("dromurso","polar_bear","camel",1,2,3),
        new Cross("fucudo","polar_bear","pig",1,2,3),
        new Cross("musgoso","polar_bear","sniffer",1,2,3),
        new Cross("pelucia","spider","panda",1,1,2),
        new Cross("malha","spider","cow",1,1,2),
        new Cross("navalha","spider","hoglin",1,2,3),
        new Cross("nevasca","spider","polar_bear",1,2,3),
        new Cross("trotadora","spider","horse",1,1,2),
        new Cross("barranco","ravager","cow",2,2,3),
        new Cross("carneirao","ravager","sheep",2,2,3),
        new Cross("quebranta","ravager","hoglin",2,2,3),
        new Cross("brumoso","ravager","panda",2,2,3),
        new Cross("geleiro","ravager","polar_bear",2,2,3),
        new Cross("algodao","sniffer","sheep",1,2,3),
        new Cross("chifrudo","sniffer","goat",1,2,3),
        new Cross("terrario","sniffer","turtle",1,2,3),
        new Cross("campino","sniffer","cow",1,2,3),
        new Cross("javardo","sniffer","hoglin",1,2,3),
        new Cross("toninha","dolphin","panda",1,2,3),
        new Cross("hipocampo","dolphin","horse",1,2,3),
        new Cross("boto","dolphin","pig",1,2,3),
        new Cross("espuma","dolphin","sheep",1,2,3),
        new Cross("sargaco","dolphin","sniffer",1,2,3),
        new Cross("brasino","horse","strider",1,2,3),
        new Cross("alazul","horse","iron_golem",1,2,3),
        new Cross("trovao","horse","ravager",2,2,3),
        new Cross("fogueira","polar_bear","strider",1,2,3),
        new Cross("geleira","polar_bear","iron_golem",1,2,3),
        new Cross("caramelo","panda","camel",1,1,2),
        new Cross("pimenta","panda","strider",1,2,3),
        new Cross("guarda","panda","iron_golem",1,2,3),
        new Cross("barrigudo","panda","hoglin",1,2,3),
        new Cross("paquinha","pig","camel",1,1,2),
        new Cross("faisca","goat","strider",1,2,3),
        new Cross("bigorna","goat","iron_golem",1,2,3),
        new Cross("javrina","goat","hoglin",1,2,3),
        new Cross("torresminho","pig","strider",1,2,3),
        new Cross("cofrinho","pig","iron_golem",1,2,3),
        new Cross("ferrugem","cow","strider",1,2,3),
        new Cross("sino","cow","iron_golem",1,2,3),
        new Cross("zangao","cow","hoglin",1,2,3),
        new Cross("alpaca","sheep","camel",1,1,2),
        new Cross("tasco","sheep","hoglin",1,2,3),
        new Cross("suspiro","mooshroom","sheep",1,1,2),
        new Cross("tamara","mooshroom","camel",1,1,2),
        new Cross("braseiro","mooshroom","strider",1,2,3),
        new Cross("zinabre","mooshroom","iron_golem",1,2,3),
        new Cross("porcini","mooshroom","hoglin",1,2,3),
        new Cross("trufinha","spider","pig",1,1,2),
        new Cross("caravana","spider","camel",1,1,2),
        new Cross("orquidea","spider","sniffer",1,1,2),
        new Cross("pavio","spider","strider",1,2,3),
        new Cross("tenaz","spider","ravager",2,2,3),
        new Cross("mangue","ravager","pig",2,2,3),
        new Cross("monte","ravager","camel",2,2,3),
        new Cross("basalto","ravager","strider",2,2,3),
        new Cross("urucum","sniffer","strider",1,2,3),
        new Cross("jardineiro","sniffer","iron_golem",1,2,3),
        new Cross("estopa","sheep","strider",1,2,3),
        new Cross("cota","sheep","iron_golem",1,2,3),
        new Cross("tronco","sniffer","ravager",2,2,3),
        new Cross("capucho","turtle","sheep",1,1,2),
        new Cross("oasis","turtle","camel",1,1,2),
        new Cross("canteiro","turtle","mooshroom",1,1,2),
        new Cross("caldeira","turtle","strider",1,2,3),
        new Cross("escudo","turtle","iron_golem",1,2,3),
        new Cross("ariete","turtle","hoglin",1,2,3),
        new Cross("maloca","dolphin","cow",1,2,3),
        new Cross("anemona","dolphin","mooshroom",1,2,3),
        new Cross("duna","dolphin","camel",1,2,3),
        new Cross("rebite","dolphin","iron_golem",1,2,3),
        new Cross("morsa","dolphin","hoglin",1,2,3),
        new Cross("quilha","dolphin","ravager",2,2,3),
        new Cross("dromodonte","camel","hoglin",1,2,3),
        new Cross("fortaleza","camel","iron_golem",2,2,3),
        new Cross("miragem","camel","strider",1,2,3),
        new Cross("couracado","hoglin","iron_golem",2,3,4),
        new Cross("magmauro","hoglin","strider",1,2,3),
        new Cross("fornalha","strider","iron_golem",2,3,4),
        new Cross("geiser","dolphin","strider",1,2,3),
    // <linhagens74>
        new Cross("micelia","cow","mooshroom",1,1,2),
        new Cross("boiuna","cow","wolf",1,1,2),
        new Cross("amanital","mooshroom","wolf",1,1,2),
        new Cross("laobo","sheep","wolf",1,1,2),
        new Cross("rosnado","pig","wolf",1,1,2),
        new Cross("galopim","horse","wolf",1,2,3),
        new Cross("penhasco","goat","wolf",1,1,2),
        new Cross("cascao","turtle","wolf",1,1,2),
        new Cross("dunal","camel","wolf",1,2,3),
        new Cross("musgolobo","sniffer","wolf",2,2,3),
        new Cross("uivamar","dolphin","wolf",1,2,3),
        new Cross("neveiro","polar_bear","wolf",1,2,3),
        new Cross("bicolor","panda","wolf",1,2,3),
        new Cross("centelha","strider","wolf",1,1,2),
        new Cross("teialobo","spider","wolf",1,2,3),
        new Cross("sentinela","iron_golem","wolf",2,2,3),
        new Cross("presa","hoglin","wolf",2,2,3),
        new Cross("alcateia","ravager","wolf",2,2,3),
        new Cross("mimosa","cow","cat",1,1,2),
        new Cross("micolino","mooshroom","cat",1,1,2),
        new Cross("felpudo","sheep","cat",1,1,2),
        new Cross("rosado","pig","cat",1,1,2),
        new Cross("felix","horse","cat",1,2,3),
        new Cross("cabrito","goat","cat",1,1,2),
        new Cross("quelino","turtle","cat",1,1,2),
        new Cross("areia","camel","cat",1,2,3),
        new Cross("catnip","sniffer","cat",2,2,3),
        new Cross("ronromar","dolphin","cat",1,2,3),
        new Cross("nevado","polar_bear","cat",1,2,3),
        new Cross("xadrez","panda","cat",1,2,3),
        new Cross("faulha","strider","cat",1,1,2),
        new Cross("gatunha","spider","cat",1,2,3),
        new Cross("latao","iron_golem","cat",2,2,3),
        new Cross("javalico","hoglin","cat",2,2,3),
        new Cross("carranca","ravager","cat",2,2,3),
        new Cross("lince","wolf","cat",1,1,2),
        new Cross("pintas","cow","fox",1,1,2),
        new Cross("cantarelo","mooshroom","fox",1,1,2),
        new Cross("novilha","sheep","fox",1,1,2),
        new Cross("goiabada","pig","fox",1,1,2),
        new Cross("trote","horse","fox",1,2,3),
        new Cross("rupi","goat","fox",1,1,2),
        new Cross("litoral","turtle","fox",1,1,2),
        new Cross("vulpes","camel","fox",1,2,3),
        new Cross("outono","sniffer","fox",2,2,3),
        new Cross("rapomar","dolphin","fox",1,2,3),
        new Cross("artica","polar_bear","fox",1,2,3),
        new Cross("carvao","panda","fox",1,2,3),
        new Cross("fagulha","strider","fox",1,1,2),
        new Cross("seda","spider","fox",1,2,3),
        new Cross("cobre","iron_golem","fox",2,2,3),
        new Cross("espinho","hoglin","fox",2,2,3),
        new Cross("zorra","ravager","fox",2,2,3),
        new Cross("guara","wolf","fox",1,1,2),
        new Cross("travesso","cat","fox",1,1,2),
        new Cross("saltador","cow","rabbit",1,1,2),
        new Cross("xampim","mooshroom","rabbit",1,1,2),
        new Cross("pompete","sheep","rabbit",1,1,2),
        new Cross("rosquinha","pig","rabbit",1,1,2),
        new Cross("lebrao","horse","rabbit",1,2,3),
        new Cross("pirueta","goat","rabbit",1,1,2),
        new Cross("jabulebre","turtle","rabbit",1,1,2),
        new Cross("orelhudo","camel","rabbit",1,2,3),
        new Cross("brotinho","sniffer","rabbit",2,2,3),
        new Cross("ondinha","dolphin","rabbit",1,2,3),
        new Cross("algodinho","polar_bear","rabbit",1,2,3),
        new Cross("pelucio","panda","rabbit",1,2,3),
        new Cross("brasa","strider","rabbit",1,1,2),
        new Cross("rendinha","spider","rabbit",1,2,3),
        new Cross("rebiteiro","iron_golem","rabbit",2,2,3),
        new Cross("dentuco","hoglin","rabbit",2,2,3),
        new Cross("tremor","ravager","rabbit",2,2,3),
        new Cross("lupino","wolf","rabbit",1,1,2),
        new Cross("mingau","cat","rabbit",1,1,2),
        new Cross("astuto","fox","rabbit",1,1,2),
        new Cross("carijo","cow","chicken",1,1,2),
        new Cross("cristela","mooshroom","chicken",1,1,2),
        new Cross("penugem","sheep","chicken",1,1,2),
        new Cross("torresmim","pig","chicken",1,1,2),
        new Cross("hipogalo","horse","chicken",1,2,3),
        new Cross("cocorico","goat","chicken",1,1,2),
        new Cross("casquinha","turtle","chicken",1,1,2),
        new Cross("dromedario","camel","chicken",1,2,3),
        new Cross("plantula","sniffer","chicken",2,2,3),
        new Cross("marola","dolphin","chicken",1,2,3),
        new Cross("glacinho","polar_bear","chicken",1,2,3),
        new Cross("dominica","panda","chicken",1,2,3),
        new Cross("vulcao","strider","chicken",1,1,2),
        new Cross("tecelao","spider","chicken",1,2,3),
        new Cross("bule","iron_golem","chicken",2,2,3),
        new Cross("cristudo","hoglin","chicken",2,2,3),
        new Cross("estrondo","ravager","chicken",2,2,3),
        new Cross("uivador","wolf","chicken",1,1,2),
        new Cross("miau","cat","chicken",1,1,2),
        new Cross("penedo","fox","chicken",1,1,2),
        new Cross("saltito","rabbit","chicken",1,1,2),
        new Cross("melado","cow","bee",1,2,3),
        new Cross("esporinha","mooshroom","bee",1,2,3),
        new Cross("favo","sheep","bee",1,2,3),
        new Cross("melito","pig","bee",1,2,3),
        new Cross("pegaso","horse","bee",1,2,3),
        new Cross("ferrao","goat","bee",1,2,3),
        new Cross("colmeia","turtle","bee",1,2,3),
        new Cross("nectar","camel","bee",1,2,3),
        new Cross("polen","sniffer","bee",2,2,3),
        new Cross("espirro","dolphin","bee",1,2,3),
        new Cross("geada","polar_bear","bee",1,2,3),
        new Cross("bombom","panda","bee",1,2,3),
        new Cross("ambar","strider","bee",1,2,3),
        new Cross("vespa","spider","bee",1,2,3),
        new Cross("dourado","iron_golem","bee",2,2,3),
        new Cross("lanceta","hoglin","bee",2,2,3),
        new Cross("trovim","ravager","bee",2,2,3),
        new Cross("melobo","wolf","bee",1,2,3),
        new Cross("zumbido","cat","bee",1,2,3),
        new Cross("melosa","fox","bee",1,2,3),
        new Cross("dente_de_mel","rabbit","bee",1,2,3),
        new Cross("apiario","chicken","bee",1,2,3),
        new Cross("tatui","cow","armadillo",1,1,2),
        new Cross("chapeu","mooshroom","armadillo",1,1,2),
        new Cross("carretel","sheep","armadillo",1,1,2),
        new Cross("bolota","pig","armadillo",1,1,2),
        new Cross("cascavel","horse","armadillo",1,2,3),
        new Cross("pedregulho","goat","armadillo",1,1,2),
        new Cross("redoma","turtle","armadillo",1,1,2),
        new Cross("cantil","camel","armadillo",1,2,3),
        new Cross("semente","sniffer","armadillo",2,2,3),
        new Cross("arrebento","dolphin","armadillo",1,2,3),
        new Cross("glacito","polar_bear","armadillo",1,2,3),
        new Cross("trufa","panda","armadillo",1,2,3),
        new Cross("obsidiana","strider","armadillo",1,1,2),
        new Cross("armadilha","spider","armadillo",1,2,3),
        new Cross("blindado","iron_golem","armadillo",2,2,3),
        new Cross("couracudo","hoglin","armadillo",2,2,3),
        new Cross("cataclismo","ravager","armadillo",2,2,3),
        new Cross("guardiao","wolf","armadillo",1,1,2),
        new Cross("bigode","cat","armadillo",1,1,2),
        new Cross("castanha","fox","armadillo",1,1,2),
        new Cross("bolinha","rabbit","armadillo",1,1,2),
        new Cross("casca","chicken","armadillo",1,1,2),
        new Cross("cera","bee","armadillo",1,2,3),
        new Cross("aramim","cow","parrot",1,2,3),
        new Cross("escarlate","mooshroom","parrot",1,2,3),
        new Cross("pluma","sheep","parrot",1,2,3),
        new Cross("goiabinha","pig","parrot",1,2,3),
        new Cross("aralazao","horse","parrot",1,2,3),
        new Cross("pico","goat","parrot",1,2,3),
        new Cross("arrecife","turtle","parrot",1,2,3),
        new Cross("tucano","camel","parrot",1,2,3),
        new Cross("primavera","sniffer","parrot",2,2,3),
        new Cross("aramar","dolphin","parrot",1,2,3),
        new Cross("aurora","polar_bear","parrot",1,2,3),
        new Cross("bambuara","panda","parrot",1,2,3),
        new Cross("fenix","strider","parrot",1,2,3),
        new Cross("aracara","spider","parrot",1,2,3),
        new Cross("araliga","iron_golem","parrot",2,2,3),
        new Cross("arapresa","hoglin","parrot",2,2,3),
        new Cross("cacique","ravager","parrot",2,2,3),
        new Cross("papalobo","wolf","parrot",1,2,3),
        new Cross("penas","cat","parrot",1,2,3),
        new Cross("guariba","fox","parrot",1,2,3),
        new Cross("periquito","rabbit","parrot",1,2,3),
        new Cross("cacatua","chicken","parrot",1,2,3),
        new Cross("aramel","bee","parrot",1,2,3),
        new Cross("aratu","armadillo","parrot",1,2,3),
        new Cross("cordilheira","cow","llama",1,1,2),
        new Cross("morchela","mooshroom","llama",1,1,2),
        new Cross("caxemira","sheep","llama",1,1,2),
        new Cross("pingo","pig","llama",1,1,2),
        new Cross("andino","horse","llama",1,2,3),
        new Cross("cume","goat","llama",1,1,2),
        new Cross("coralina","turtle","llama",1,1,2),
        new Cross("cafila","camel","llama",1,2,3),
        new Cross("jardim","sniffer","llama",2,2,3),
        new Cross("brisa","dolphin","llama",1,2,3),
        new Cross("alasca","polar_bear","llama",1,2,3),
        new Cross("monge","panda","llama",1,2,3),
        new Cross("calor","strider","llama",1,1,2),
        new Cross("fiapo","spider","llama",1,2,3),
        new Cross("estanho","iron_golem","llama",2,2,3),
        new Cross("espora","hoglin","llama",2,2,3),
        new Cross("cordao","ravager","llama",2,2,3),
        new Cross("aullama","wolf","llama",1,1,2),
        new Cross("linho","cat","llama",1,1,2),
        new Cross("ruiva","fox","llama",1,1,2),
        new Cross("velo","rabbit","llama",1,1,2),
        new Cross("galharda","chicken","llama",1,1,2),
        new Cross("propolis","bee","llama",1,2,3),
        new Cross("casulo","armadillo","llama",1,1,2),
        new Cross("aralhama","parrot","llama",1,2,3),
        new Cross("malhacao","cow","ocelot",1,1,2),
        new Cross("pintarroxa","mooshroom","ocelot",1,1,2),
        new Cross("veludoz","sheep","ocelot",1,1,2),
        new Cross("roseta","pig","ocelot",1,1,2),
        new Cross("jaguara","horse","ocelot",1,2,3),
        new Cross("montara","goat","ocelot",1,1,2),
        new Cross("jandaia","turtle","ocelot",1,1,2),
        new Cross("saara","camel","ocelot",1,2,3),
        new Cross("selva","sniffer","ocelot",2,2,3),
        new Cross("jaguamar","dolphin","ocelot",1,2,3),
        new Cross("nival","polar_bear","ocelot",1,2,3),
        new Cross("yin","panda","ocelot",1,2,3),
        new Cross("labareda","strider","ocelot",1,1,2),
        new Cross("emboscada","spider","ocelot",1,2,3),
        new Cross("bronze","iron_golem","ocelot",2,2,3),
        new Cross("feral","hoglin","ocelot",2,2,3),
        new Cross("ruina","ravager","ocelot",2,2,3),
        new Cross("cacador","wolf","ocelot",1,1,2),
        new Cross("manchinha","cat","ocelot",1,1,2),
        new Cross("rapintada","fox","ocelot",1,1,2),
        new Cross("pulinho","rabbit","ocelot",1,1,2),
        new Cross("plumagem","chicken","ocelot",1,1,2),
        new Cross("abelhara","bee","ocelot",1,2,3),
        new Cross("tatuara","armadillo","ocelot",1,1,2),
        new Cross("jaguari","parrot","ocelot",1,2,3),
        new Cross("suri","llama","ocelot",1,1,2),
        new Cross("noitinha","cow","bat",1,2,3),
        new Cross("morcegal","mooshroom","bat",1,2,3),
        new Cross("luar","sheep","bat",1,2,3),
        new Cross("morcepor","pig","bat",1,2,3),
        new Cross("alado","horse","bat",1,2,3),
        new Cross("abismo","goat","bat",1,2,3),
        new Cross("crepusculo","turtle","bat",1,2,3),
        new Cross("mirante","camel","bat",1,2,3),
        new Cross("sombra","sniffer","bat",2,2,3),
        new Cross("sonar","dolphin","bat",1,2,3),
        new Cross("eclipse","polar_bear","bat",1,2,3),
        new Cross("meia_noite","panda","bat",1,2,3),
        new Cross("fumaca","strider","bat",1,2,3),
        new Cross("viuva","spider","bat",1,2,3),
        new Cross("ressonancia","iron_golem","bat",2,2,3),
        new Cross("vampiro","hoglin","bat",2,2,3),
        new Cross("terror","ravager","bat",2,2,3),
        new Cross("lua","wolf","bat",1,2,3),
        new Cross("morce","cat","bat",1,2,3),
        new Cross("morcefox","fox","bat",1,2,3),
        new Cross("vesper","rabbit","bat",1,2,3),
        new Cross("asa","chicken","bat",1,2,3),
        new Cross("nevoa","bee","bat",1,2,3),
        new Cross("caverna","armadillo","bat",1,2,3),
        new Cross("noturno","parrot","bat",1,2,3),
        new Cross("capuz","llama","bat",1,2,3),
        new Cross("pantera","ocelot","bat",1,2,3),
        new Cross("brejo","cow","frog",1,1,2),
        new Cross("sapomelo","mooshroom","frog",1,1,2),
        new Cross("nuvem","sheep","frog",1,1,2),
        new Cross("charco","pig","frog",1,1,2),
        new Cross("pantano","horse","frog",1,2,3),
        new Cross("salto","goat","frog",1,1,2),
        new Cross("lagoa","turtle","frog",1,1,2),
        new Cross("oasis_verde","camel","frog",1,2,3),
        new Cross("vitoria","sniffer","frog",2,2,3),
        new Cross("nacar","dolphin","frog",1,2,3),
        new Cross("degelo","polar_bear","frog",1,2,3),
        new Cross("nenufar","panda","frog",1,2,3),
        new Cross("magma","strider","frog",1,1,2),
        new Cross("tarantula","spider","frog",1,2,3),
        new Cross("sucata","iron_golem","frog",2,2,3),
        new Cross("brejal","hoglin","frog",2,2,3),
        new Cross("abalo","ravager","frog",2,2,3),
        new Cross("latido","wolf","frog",1,1,2),
        new Cross("miado","cat","frog",1,1,2),
        new Cross("fogo_fatuo","fox","frog",1,1,2),
        new Cross("trampolim","rabbit","frog",1,1,2),
        new Cross("girassol","chicken","frog",1,1,2),
        new Cross("melzinho","bee","frog",1,2,3),
        new Cross("rolinho","armadillo","frog",1,1,2),
        new Cross("arara","parrot","frog",1,2,3),
        new Cross("lima","llama","frog",1,1,2),
        new Cross("jaguata","ocelot","frog",1,1,2),
        new Cross("eco","bat","frog",1,2,3),
        new Cross("estalactite","cow","cave_spider",2,2,3),
        new Cross("bolor","mooshroom","cave_spider",2,2,3),
        new Cross("fiacao","sheep","cave_spider",2,2,3),
        new Cross("farpa","pig","cave_spider",2,2,3),
        new Cross("pesadelo","horse","cave_spider",2,2,3),
        new Cross("agulha","goat","cave_spider",2,2,3),
        new Cross("caranguejo","turtle","cave_spider",2,2,3),
        new Cross("ampulheta","camel","cave_spider",2,2,3),
        new Cross("liquen","sniffer","cave_spider",2,2,3),
        new Cross("medusa","dolphin","cave_spider",2,2,3),
        new Cross("cristal","polar_bear","cave_spider",2,2,3),
        new Cross("nanquim","panda","cave_spider",2,2,3),
        new Cross("cinzas","strider","cave_spider",2,2,3),
        new Cross("tecela","spider","cave_spider",2,2,3),
        new Cross("hematita","iron_golem","cave_spider",2,2,3),
        new Cross("cutelo","hoglin","cave_spider",2,2,3),
        new Cross("ruptura","ravager","cave_spider",2,2,3),
        new Cross("matilha","wolf","cave_spider",2,2,3),
        new Cross("felina","cat","cave_spider",2,2,3),
        new Cross("furtiva","fox","cave_spider",2,2,3),
        new Cross("lebranha","rabbit","cave_spider",2,2,3),
        new Cross("ciscadora","chicken","cave_spider",2,2,3),
        new Cross("marimbondo","bee","cave_spider",2,2,3),
        new Cross("carrapato","armadillo","cave_spider",2,2,3),
        new Cross("esmeralda","parrot","cave_spider",2,2,3),
        new Cross("cordame","llama","cave_spider",2,2,3),
        new Cross("jaguaranha","ocelot","cave_spider",2,2,3),
        new Cross("penumbra","bat","cave_spider",2,2,3),
        new Cross("curare","frog","cave_spider",2,2,3)
    // </linhagens74>
    // WB113 begin
        ,new Cross("atol","cow","axolotl",1,2,3)
        ,new Cross("carminato","mooshroom","axolotl",1,2,3)
        ,new Cross("flutua","sheep","axolotl",1,2,3)
        ,new Cross("porcolote","pig","axolotl",1,2,3)
        ,new Cross("potro_dagua","horse","axolotl",1,2,3)
        ,new Cross("serraguelra","goat","axolotl",1,2,3)
        ,new Cross("cagaxol","turtle","axolotl",1,2,3)
        ,new Cross("dromeduna","camel","axolotl",1,2,3)
        ,new Cross("turfeiro","sniffer","axolotl",2,2,3)
        ,new Cross("axomar","dolphin","axolotl",1,2,3)
        ,new Cross("geleira_rosa","polar_bear","axolotl",2,2,3)
        ,new Cross("bambrosa","panda","axolotl",1,2,3)
        ,new Cross("caldeirinha","strider","axolotl",1,2,3)
        ,new Cross("branquiar","spider","axolotl",1,2,3)
        ,new Cross("ferro_lotus","iron_golem","axolotl",2,2,3)
        ,new Cross("navalote","hoglin","axolotl",2,2,3)
        ,new Cross("rebentacao","ravager","axolotl",2,2,3)
        ,new Cross("lobolote","wolf","axolotl",1,2,3)
        ,new Cross("mialote","cat","axolotl",1,2,3)
        ,new Cross("rubiguelra","fox","axolotl",1,2,3)
        ,new Cross("pingo_rosa","rabbit","axolotl",1,2,3)
        ,new Cross("cristalina","chicken","axolotl",1,2,3)
        ,new Cross("zumbranquia","bee","axolotl",1,2,3)
        ,new Cross("escamote","armadillo","axolotl",1,2,3)
        ,new Cross("plumagua","parrot","axolotl",1,2,3)
        ,new Cross("guirlanda","llama","axolotl",1,2,3)
        ,new Cross("pintalote","ocelot","axolotl",1,2,3)
        ,new Cross("sonolote","bat","axolotl",1,2,3)
        ,new Cross("anuro","frog","axolotl",1,2,3)
        ,new Cross("veu_de_gruta","cave_spider","axolotl",2,2,3)
        ,new Cross("carreiro","cow","donkey",1,2,3)
        ,new Cross("boletim","mooshroom","donkey",1,2,3)
        ,new Cross("veludo_pardo","sheep","donkey",1,2,3)
        ,new Cross("tranqueira","pig","donkey",1,2,3)
        ,new Cross("almocreve","horse","donkey",1,2,3)
        ,new Cross("alpinista","goat","donkey",1,2,3)
        ,new Cross("casco_duro","turtle","donkey",1,1,2)
        ,new Cross("arrieiro","camel","donkey",1,2,3)
        ,new Cross("raizeiro","sniffer","donkey",2,2,3)
        ,new Cross("balseiro","dolphin","donkey",1,2,3)
        ,new Cross("nevoeiro","polar_bear","donkey",2,2,3)
        ,new Cross("mascavo","panda","donkey",1,2,3)
        ,new Cross("escoria","strider","donkey",1,2,3)
        ,new Cross("cangalha","spider","donkey",1,2,3)
        ,new Cross("tropeiro","iron_golem","donkey",2,2,3)
        ,new Cross("queixudo","hoglin","donkey",2,2,3)
        ,new Cross("pedreira","ravager","donkey",2,2,3)
        ,new Cross("guardiao_pardo","wolf","donkey",1,2,3)
        ,new Cross("soneca","cat","donkey",1,2,3)
        ,new Cross("astucia","fox","donkey",1,2,3)
        ,new Cross("lebreiro","rabbit","donkey",1,1,2)
        ,new Cross("esporim","chicken","donkey",1,2,3)
        ,new Cross("melgueiro","bee","donkey",1,2,3)
        ,new Cross("couraceiro","armadillo","donkey",1,2,3)
        ,new Cross("cantador","parrot","donkey",1,2,3)
        ,new Cross("serrilha","llama","donkey",1,2,3)
        ,new Cross("jaguarete","ocelot","donkey",1,2,3)
        ,new Cross("cavernoso","bat","donkey",1,2,3)
        ,new Cross("brejinho","frog","donkey",1,1,2)
        ,new Cross("tecelao_pardo","cave_spider","donkey",2,2,3)
        ,new Cross("guelreiro","axolotl","donkey",1,2,3)
        ,new Cross("mugimar","cow","squid",1,2,3)
        ,new Cross("chapeu_marinho","mooshroom","squid",1,2,3)
        ,new Cross("novemar","sheep","squid",1,2,3)
        ,new Cross("tinteiro","pig","squid",1,2,3)
        ,new Cross("hipotinta","horse","squid",1,2,3)
        ,new Cross("tridente","goat","squid",1,2,3)
        ,new Cross("escudo_marinho","turtle","squid",1,2,3)
        ,new Cross("reservatorio","camel","squid",1,2,3)
        ,new Cross("lodo_fundo","sniffer","squid",2,2,3)
        ,new Cross("esguicho","dolphin","squid",1,2,3)
        ,new Cross("barba_de_gelo","polar_bear","squid",2,2,3)
        ,new Cross("monge_azul","panda","squid",1,2,3)
        ,new Cross("fumarola","strider","squid",1,2,3)
        ,new Cross("oitamar","spider","squid",1,3,4)
        ,new Cross("ancora","iron_golem","squid",2,2,3)
        ,new Cross("presamar","hoglin","squid",2,2,3)
        ,new Cross("naufragio","ravager","squid",2,2,3)
        ,new Cross("uivo_azul","wolf","squid",1,2,3)
        ,new Cross("ronrom_de_mar","cat","squid",1,2,3)
        ,new Cross("raposepia","fox","squid",1,2,3)
        ,new Cross("orelha_de_mar","rabbit","squid",1,2,3)
        ,new Cross("cristamar","chicken","squid",1,2,3)
        ,new Cross("mel_de_tinta","bee","squid",1,2,3)
        ,new Cross("couraca_azul","armadillo","squid",1,2,3)
        ,new Cross("tucamar","parrot","squid",1,2,3)
        ,new Cross("borla","llama","squid",1,2,3)
        ,new Cross("onca_marinha","ocelot","squid",1,2,3)
        ,new Cross("abissino","bat","squid",1,2,3)
        ,new Cross("sapotinta","frog","squid",1,2,3)
        ,new Cross("gruta_marinha","cave_spider","squid",2,2,3)
        ,new Cross("pluma_de_sal","axolotl","squid",1,2,3)
        ,new Cross("burramar","donkey","squid",1,2,3)
        ,new Cross("lucerna","cow","glow_squid",1,2,3)
        ,new Cross("rubiluz","mooshroom","glow_squid",1,2,3)
        ,new Cross("la_de_lua","sheep","glow_squid",1,2,3)
        ,new Cross("opalino","pig","glow_squid",1,2,3)
        ,new Cross("mare_alta","horse","glow_squid",1,2,3)
        ,new Cross("farol","goat","glow_squid",1,2,3)
        ,new Cross("carapaca_lunar","turtle","glow_squid",1,2,3)
        ,new Cross("miraluz","camel","glow_squid",1,2,3)
        ,new Cross("recife_luz","sniffer","glow_squid",2,2,3)
        ,new Cross("douramar","dolphin","glow_squid",1,2,3)
        ,new Cross("borealia","polar_bear","glow_squid",2,2,3)
        ,new Cross("mascara_lunar","panda","glow_squid",1,2,3)
        ,new Cross("magmaluz","strider","glow_squid",1,2,3)
        ,new Cross("oito_luzes","spider","glow_squid",1,2,3)
        ,new Cross("estaleiro","iron_golem","glow_squid",2,2,3)
        ,new Cross("presa_luz","hoglin","glow_squid",2,2,3)
        ,new Cross("relampago","ravager","glow_squid",2,2,3)
        ,new Cross("sirilume","wolf","glow_squid",1,2,3)
        ,new Cross("olho_de_lua","cat","glow_squid",1,2,3)
        ,new Cross("faguluz","fox","glow_squid",1,2,3)
        ,new Cross("lebre_lunar","rabbit","glow_squid",1,2,3)
        ,new Cross("facho","chicken","glow_squid",1,2,3)
        ,new Cross("vitral","bee","glow_squid",1,2,3)
        ,new Cross("granada","armadillo","glow_squid",1,2,3)
        ,new Cross("penas_de_luz","parrot","glow_squid",1,2,3)
        ,new Cross("veu_lunar","llama","glow_squid",1,2,3)
        ,new Cross("pintaluz","ocelot","glow_squid",1,2,3)
        ,new Cross("noctiluca","bat","glow_squid",1,2,3)
        ,new Cross("pirilampo","frog","glow_squid",1,2,3)
        ,new Cross("cristal_de_gruta","cave_spider","glow_squid",2,2,3)
        ,new Cross("anemona_luz","axolotl","glow_squid",1,2,3)
        ,new Cross("luarino","donkey","glow_squid",1,2,3)
        ,new Cross("lusco_fusco","squid","glow_squid",1,3,4)
        ,new Cross("sino_de_vento","cow","allay",1,2,3)
        ,new Cross("amanhecer","mooshroom","allay",1,2,3)
        ,new Cross("nimbo","sheep","allay",1,2,3)
        ,new Cross("assobio","pig","allay",1,2,3)
        ,new Cross("zefiro","horse","allay",1,2,3)
        ,new Cross("cume_azul","goat","allay",1,2,3)
        ,new Cross("casco_celeste","turtle","allay",1,2,3)
        ,new Cross("brisa_quente","camel","allay",1,2,3)
        ,new Cross("orvalho","sniffer","allay",2,2,3)
        ,new Cross("canto_de_mar","dolphin","allay",1,2,3)
        ,new Cross("nevada","polar_bear","allay",2,2,3)
        ,new Cross("harmonia","panda","allay",1,2,3)
        ,new Cross("estrela_de_fogo","strider","allay",1,2,3)
        ,new Cross("harpista","spider","allay",1,2,3)
        ,new Cross("diapasao","iron_golem","allay",2,2,3)
        ,new Cross("clarim","hoglin","allay",2,2,3)
        ,new Cross("estrondo_azul","ravager","allay",2,2,3)
        ,new Cross("uivento","wolf","allay",1,2,3)
        ,new Cross("serenata","cat","allay",1,2,3)
        ,new Cross("vulpaluz","fox","allay",1,2,3)
        ,new Cross("algodao_do_ceu","rabbit","allay",1,2,3)
        ,new Cross("alvorada","chicken","allay",1,2,3)
        ,new Cross("zunido","bee","allay",1,2,3)
        ,new Cross("casulo_azul","armadillo","allay",1,2,3)
        ,new Cross("arco_iris","parrot","allay",1,2,3)
        ,new Cross("carilhoes","llama","allay",1,2,3)
        ,new Cross("jaguavento","ocelot","allay",1,2,3)
        ,new Cross("sussurro","bat","allay",1,2,3)
        ,new Cross("canto_de_chuva","frog","allay",1,2,3)
        ,new Cross("ressonante","cave_spider","allay",2,2,3)
        ,new Cross("flor_de_vento","axolotl","allay",1,2,3)
        ,new Cross("mensageiro","donkey","allay",1,2,3)
        ,new Cross("marulho","squid","allay",1,3,4)
        ,new Cross("constelacao","glow_squid","allay",1,3,4)
    // WB113 end
        /* Fim da lista */
    );
    public static final List<Cross> EXCLUSIVE=List.of(
        new Cross("nevastro","iron_golem","snow_golem",2,3,5),
        new Cross("vigilia","horse","zombie_horse",2,3,5),
        new Cross("morte","iron_golem","skeleton_horse",2,3,5));
    private static final Map<String,Cross> FORMS=new HashMap<>();
    private static final Map<String,Map<String,Cross>> PAIRS=new HashMap<>();
    static {
        for(String id:DIETS.keySet()) {
            var entries=new HashMap<String,Cross>();
            entries.put(id,new Cross("",id,id,0,0,1));
            PAIRS.put(id,entries);
        }
        for(String id:GUESTS.keySet()) PAIRS.put(id,new HashMap<>());
        for(var pair:java.util.stream.Stream.concat(ALL.stream(),EXCLUSIVE.stream()).toList()) {
            if(FORMS.put(pair.id,pair)!=null || PAIRS.get(pair.a).put(pair.b,pair)!=null
                || PAIRS.get(pair.b).put(pair.a,pair)!=null) throw new IllegalStateException("Cruza duplicada "+pair.id);
        }
    }
    public static Cross expanded(String id) {
        var pair=FORMS.get(id);
        return pair!=null && pair.expanded()?pair:null;
    }
    public static Cross cross(String a,String b) {
        var row=PAIRS.get(a);
        return row==null?null:row.get(b);
    }
    public static final Cross SOLARCA=new Cross("solarca","horse","cow",2,3,4);
    public static Cross byId(String id) {
        if("solarca".equals(id))return SOLARCA;
        var pair=FORMS.get(id);
        if(pair!=null) return pair;
        var epic = MarineEpic.byId(id);
        return epic == null ? null : epic.lineage;
    }
}
