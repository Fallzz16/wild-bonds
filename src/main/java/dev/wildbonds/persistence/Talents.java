package dev.wildbonds.persistence;

import com.mojang.serialization.Codec;
import dev.wildbonds.network.MountAction.*;
import java.util.*;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.CropBlock;
import net.minecraft.entity.*;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;

/** A linhagem vem da entidade, nunca do pacote enviado pelo piloto. */
public final class Talents {
    private static final AttachmentType<Long> READY=AttachmentRegistry.<Long>builder()
        .persistent(Codec.LONG).syncWith(PacketCodecs.VAR_LONG,AttachmentSyncPredicate.all())
        .buildAndRegister(Identifier.of("wildbonds","lineage_ready"));
    private static final AttachmentType<Long> GALLOP=AttachmentRegistry.<Long>builder()
        .syncWith(PacketCodecs.VAR_LONG,AttachmentSyncPredicate.all())
        .buildAndRegister(Identifier.of("wildbonds","lineage_gallop"));
    static void register() {}
    public static int waitTicks(MobEntity m) {
        return (int)Math.max(0,m.getAttachedOrElse(READY,0L)-m.getWorld().getTime());
    }
    static float pace(MobEntity m) {
        return m.getAttachedOrElse(GALLOP,0L)>m.getWorld().getTime()?1.2f:1f;
    }
    public enum Focus {
        L("Marca inimigos","duração dobrada"),
        G("Protege seu grupo","resistência II"),
        F("Queda lenta","duração dobrada"),
        V("Puxa inimigos","atração maior"),
        B("Onda de impacto","+2 de dano"),
        I("Congela a marcha","lentidão IV"),
        N("Envenena inimigos","veneno II"),
        H("Cura suas criaturas","cura dobrada"),
        A("Respiração aquática","duração dobrada"),
        S("Alimenta o piloto","saciedade dobrada");
        final String label,mastery;
        Focus(String label,String mastery){this.label=label;this.mastery=mastery;}
    }
    public record Skill(String name,Focus focus) {
        public String effect(){return focus.label;}
        public String mastery(){return focus.mastery;}
    }
    private static final Map<String,Skill> TABLE=Map.<String,Skill>ofEntries(
        Map.entry("aracnogolem",new Skill("Vigília de aço",Focus.L)),
        Map.entry("bastiao",new Skill("Muralha viva",Focus.G)),
        Map.entry("cabranha",new Skill("Salto de seda",Focus.F)),
        Map.entry("coralume",new Skill("Farol de coral",Focus.L)),
        Map.entry("ursabrasa",new Skill("Garra em brasa",Focus.B)),
        Map.entry("altaneiro",new Skill("Vento do cume",Focus.F)),
        Map.entry("musgante",new Skill("Bosque vivo",Focus.H)),
        Map.entry("abissal",new Skill("Rede abissal",Focus.V)),
        Map.entry("colosso",new Skill("Maré de pedra",Focus.G)),
        Map.entry("inferocino",new Skill("Cavalgada rubra",Focus.B)),
        Map.entry("glaciarca",new Skill("Avalanche",Focus.I)),
        Map.entry("micelion",new Skill("Esporos da noite",Focus.N)),
        Map.entry("eremita",new Skill("Caravana perdida",Focus.L)),
        Map.entry("boiadeiro",new Skill("Volta ao curral",Focus.H)),
        Map.entry("veludo",new Skill("Galope macio",Focus.F)),
        Map.entry("dunario",new Skill("Rota das dunas",Focus.S)),
        Map.entry("cerdoso",new Skill("Trilha do espólio",Focus.L)),
        Map.entry("bamburso",new Skill("Jardim de inverno",Focus.I)),
        Map.entry("lanurso",new Skill("Toca quente",Focus.G)),
        Map.entry("cascurso",new Skill("Calota polar",Focus.I)),
        Map.entry("rochedo",new Skill("Deslizamento",Focus.B)),
        Map.entry("rubrombo",new Skill("Nuvem rubra",Focus.N)),
        Map.entry("cornamar",new Skill("Ressaca",Focus.I)),
        Map.entry("marfim",new Skill("Caça sob o gelo",Focus.L)),
        Map.entry("floronte",new Skill("Florada noturna",Focus.N)),
        Map.entry("trufao",new Skill("Tesouro da terra",Focus.S)),
        Map.entry("fiandeira",new Skill("Casulo protetor",Focus.G)),
        Map.entry("aranquel",new Skill("Teia de pesca",Focus.V)),
        Map.entry("novelo",new Skill("Ninho de lã",Focus.H)),
        Map.entry("capriao",new Skill("Sino do vale",Focus.B)),
        Map.entry("malhado",new Skill("Feira do campo",Focus.S)),
        Map.entry("jabuboi",new Skill("Abrigo do brejo",Focus.G)),
        Map.entry("cupim",new Skill("Parada no oásis",Focus.H)),
        Map.entry("pompom",new Skill("Farnel macio",Focus.S)),
        Map.entry("torresmo",new Skill("Varredura",Focus.B)),
        Map.entry("couraca",new Skill("Cofre de lama",Focus.G)),
        Map.entry("pintado",new Skill("Mesa de fungos",Focus.S)),
        Map.entry("queixada",new Skill("Presas do saque",Focus.B)),
        Map.entry("floco",new Skill("Salto de neve",Focus.F)),
        Map.entry("bambui",new Skill("Broto da serra",Focus.H)),
        Map.entry("quelina",new Skill("Queda de rocha",Focus.F)),
        Map.entry("amanita",new Skill("Chifre de esporos",Focus.N)),
        Map.entry("camurca",new Skill("Trilha da escarpa",Focus.F)),
        Map.entry("mimoso",new Skill("Colo de folhas",Focus.H)),
        Map.entry("goiaba",new Skill("Cesta de frutos",Focus.S)),
        Map.entry("merengue",new Skill("Doce descanso",Focus.G)),
        Map.entry("cagado",new Skill("Horta flutuante",Focus.A)),
        Map.entry("canela",new Skill("Chá de bosque",Focus.H)),
        Map.entry("ruao",new Skill("Trilha de fungos",Focus.N)),
        Map.entry("domino",new Skill("Corrida verde",Focus.S)),
        Map.entry("cascote",new Skill("Travessia",Focus.A)),
        Map.entry("boreal",new Skill("Aurora gelada",Focus.I)),
        Map.entry("samambaia",new Skill("Rota das minas",Focus.L)),
        Map.entry("bisao",new Skill("Berro do norte",Focus.B)),
        Map.entry("cogurso",new Skill("Fungo glacial",Focus.I)),
        Map.entry("dromurso",new Skill("Expedição polar",Focus.S)),
        Map.entry("fucudo",new Skill("Pesca no gelo",Focus.V)),
        Map.entry("musgoso",new Skill("Pegadas na neve",Focus.L)),
        Map.entry("pelucia",new Skill("Berço de seda",Focus.F)),
        Map.entry("malha",new Skill("Rede de socorro",Focus.H)),
        Map.entry("navalha",new Skill("Fio cortante",Focus.B)),
        Map.entry("nevasca",new Skill("Teia de geada",Focus.I)),
        Map.entry("trotadora",new Skill("Laço veloz",Focus.V)),
        Map.entry("barranco",new Skill("Pasto seguro",Focus.H)),
        Map.entry("carneirao",new Skill("Lã de batalha",Focus.G)),
        Map.entry("quebranta",new Skill("Ruptura",Focus.B)),
        Map.entry("brumoso",new Skill("Mata fechada",Focus.V)),
        Map.entry("geleiro",new Skill("Abalo glacial",Focus.I)),
        Map.entry("algodao",new Skill("Manto de pólen",Focus.F)),
        Map.entry("chifrudo",new Skill("Eco da encosta",Focus.L)),
        Map.entry("terrario",new Skill("Gruta inundada",Focus.A)),
        Map.entry("campino",new Skill("Colheita farta",Focus.S)),
        Map.entry("javardo",new Skill("Caça ao veio",Focus.B)),
        Map.entry("toninha",new Skill("Jardim de maré",Focus.H)),
        Map.entry("hipocampo",new Skill("Salto de espuma",Focus.F)),
        Map.entry("boto",new Skill("Arrasto do rio",Focus.V)),
        Map.entry("espuma",new Skill("Boia de lã",Focus.A)),
        Map.entry("sargaco",new Skill("Mapa das marés",Focus.L)),
        Map.entry("brasino",new Skill("Galope de cinzas",Focus.F)),
        Map.entry("alazul",new Skill("Escolta de ferro",Focus.G)),
        Map.entry("trovao",new Skill("Cavalaria",Focus.B)),
        Map.entry("fogueira",new Skill("Choque térmico",Focus.I)),
        Map.entry("geleira",new Skill("Fortim de gelo",Focus.G)),
        Map.entry("caramelo",new Skill("Cesta do deserto",Focus.S)),
        Map.entry("pimenta",new Skill("Horta de cinzas",Focus.H)),
        Map.entry("guarda",new Skill("Cerca de bambu",Focus.G)),
        Map.entry("barrigudo",new Skill("Moita de presas",Focus.V)),
        Map.entry("paquinha",new Skill("Escavação",Focus.L)),
        Map.entry("faisca",new Skill("Fagulha alta",Focus.F)),
        Map.entry("bigorna",new Skill("Martelo sísmico",Focus.B)),
        Map.entry("javrina",new Skill("Carga feroz",Focus.B)),
        Map.entry("torresminho",new Skill("Espólio de lava",Focus.S)),
        Map.entry("cofrinho",new Skill("Cofre ambulante",Focus.G)),
        Map.entry("ferrugem",new Skill("Leite morno",Focus.H)),
        Map.entry("sino",new Skill("Toque de alerta",Focus.L)),
        Map.entry("zangao",new Skill("Investida do rebanho",Focus.B)),
        Map.entry("alpaca",new Skill("Cobertor de viagem",Focus.S)),
        Map.entry("tasco",new Skill("Barreira de lã",Focus.G)),
        Map.entry("suspiro",new Skill("Névoa doce",Focus.N)),
        Map.entry("tamara",new Skill("Banquete da duna",Focus.S)),
        Map.entry("braseiro",new Skill("Fumaça roxa",Focus.N)),
        Map.entry("zinabre",new Skill("Pátina protetora",Focus.G)),
        Map.entry("porcini",new Skill("Presas tóxicas",Focus.N)),
        Map.entry("trufinha",new Skill("Fio de coleta",Focus.V)),
        Map.entry("caravana",new Skill("Trama de areia",Focus.L)),
        Map.entry("orquidea",new Skill("Perfume de caça",Focus.N)),
        Map.entry("pavio",new Skill("Laço de lava",Focus.V)),
        Map.entry("tenaz",new Skill("Armadilha de caça",Focus.B)),
        Map.entry("mangue",new Skill("Redemoinho",Focus.V)),
        Map.entry("monte",new Skill("Pedreira",Focus.B)),
        Map.entry("basalto",new Skill("Erupção",Focus.B)),
        Map.entry("urucum",new Skill("Rastro de magma",Focus.L)),
        Map.entry("jardineiro",new Skill("Estufa de ferro",Focus.H)),
        Map.entry("estopa",new Skill("Cinza leve",Focus.F)),
        Map.entry("cota",new Skill("Malha de guarda",Focus.G)),
        Map.entry("tronco",new Skill("Eco profundo",Focus.V)),
        Map.entry("capucho",new Skill("Bolha de lã",Focus.A)),
        Map.entry("oasis",new Skill("Poço profundo",Focus.A)),
        Map.entry("canteiro",new Skill("Recife de esporos",Focus.N)),
        Map.entry("caldeira",new Skill("Vapor denso",Focus.A)),
        Map.entry("escudo",new Skill("Guarda da ponte",Focus.G)),
        Map.entry("ariete",new Skill("Aríete de maré",Focus.B)),
        Map.entry("maloca",new Skill("Baía tranquila",Focus.H)),
        Map.entry("anemona",new Skill("Água-viva",Focus.N)),
        Map.entry("duna",new Skill("Mergulho na areia",Focus.A)),
        Map.entry("rebite",new Skill("Âncora de aço",Focus.V)),
        Map.entry("morsa",new Skill("Caça de maré",Focus.B)),
        Map.entry("quilha",new Skill("Onda de choque",Focus.V)),
        Map.entry("dromodonte",new Skill("Caravana de guerra",Focus.S)),
        Map.entry("fortaleza",new Skill("Baluarte da duna",Focus.G)),
        Map.entry("miragem",new Skill("Rota da lava",Focus.L)),
        Map.entry("couracado",new Skill("Punho blindado",Focus.B)),
        Map.entry("magmauro",new Skill("Caldeirão",Focus.V)),
        Map.entry("fornalha",new Skill("Escória de ferro",Focus.G)),
    // <linhagens74>
        Map.entry("micelia",new Skill("Dom de Micélia",Focus.I)),
        Map.entry("boiuna",new Skill("Dom de Boiuna",Focus.L)),
        Map.entry("amanital",new Skill("Dom de Amanital",Focus.G)),
        Map.entry("laobo",new Skill("Dom de Lãobo",Focus.I)),
        Map.entry("rosnado",new Skill("Dom de Rosnado",Focus.S)),
        Map.entry("galopim",new Skill("Dom de Galopim",Focus.V)),
        Map.entry("penhasco",new Skill("Dom de Penhasco",Focus.B)),
        Map.entry("cascao",new Skill("Dom de Cascão",Focus.L)),
        Map.entry("dunal",new Skill("Dom de Dunal",Focus.G)),
        Map.entry("musgolobo",new Skill("Dom de Musgolobo",Focus.I)),
        Map.entry("uivamar",new Skill("Dom de Uivamar",Focus.A)),
        Map.entry("neveiro",new Skill("Dom de Neveiro",Focus.V)),
        Map.entry("bicolor",new Skill("Dom de Bicolor",Focus.B)),
        Map.entry("centelha",new Skill("Dom de Centelha",Focus.L)),
        Map.entry("teialobo",new Skill("Dom de Teialobo",Focus.N)),
        Map.entry("sentinela",new Skill("Dom de Sentinela",Focus.B)),
        Map.entry("presa",new Skill("Dom de Presa",Focus.S)),
        Map.entry("alcateia",new Skill("Dom de Alcateia",Focus.B)),
        Map.entry("mimosa",new Skill("Dom de Mimosa",Focus.G)),
        Map.entry("micolino",new Skill("Dom de Micolino",Focus.I)),
        Map.entry("felpudo",new Skill("Dom de Felpudo",Focus.S)),
        Map.entry("rosado",new Skill("Dom de Rosado",Focus.V)),
        Map.entry("felix",new Skill("Dom de Félix",Focus.B)),
        Map.entry("cabrito",new Skill("Dom de Cabrito",Focus.L)),
        Map.entry("quelino",new Skill("Dom de Quelino",Focus.G)),
        Map.entry("areia",new Skill("Dom de Areia",Focus.I)),
        Map.entry("catnip",new Skill("Dom de Catnip",Focus.S)),
        Map.entry("ronromar",new Skill("Dom de Ronromar",Focus.A)),
        Map.entry("nevado",new Skill("Dom de Nevado",Focus.B)),
        Map.entry("xadrez",new Skill("Dom de Xadrez",Focus.L)),
        Map.entry("faulha",new Skill("Dom de Faúlha",Focus.G)),
        Map.entry("gatunha",new Skill("Dom de Gatunha",Focus.N)),
        Map.entry("latao",new Skill("Dom de Latão",Focus.B)),
        Map.entry("javalico",new Skill("Dom de Javaliço",Focus.V)),
        Map.entry("carranca",new Skill("Dom de Carranca",Focus.B)),
        Map.entry("lince",new Skill("Dom de Lince",Focus.L)),
        Map.entry("pintas",new Skill("Dom de Pintas",Focus.I)),
        Map.entry("cantarelo",new Skill("Dom de Cantarelo",Focus.S)),
        Map.entry("novilha",new Skill("Dom de Novilha",Focus.V)),
        Map.entry("goiabada",new Skill("Dom de Goiabada",Focus.B)),
        Map.entry("trote",new Skill("Dom de Trote",Focus.L)),
        Map.entry("rupi",new Skill("Dom de Rupi",Focus.G)),
        Map.entry("litoral",new Skill("Dom de Litoral",Focus.I)),
        Map.entry("vulpes",new Skill("Dom de Vulpes",Focus.S)),
        Map.entry("outono",new Skill("Dom de Outono",Focus.V)),
        Map.entry("rapomar",new Skill("Dom de Rapomar",Focus.A)),
        Map.entry("artica",new Skill("Dom de Ártica",Focus.L)),
        Map.entry("carvao",new Skill("Dom de Carvão",Focus.G)),
        Map.entry("fagulha",new Skill("Dom de Fagulha",Focus.I)),
        Map.entry("seda",new Skill("Dom de Seda",Focus.N)),
        Map.entry("cobre",new Skill("Dom de Cobre",Focus.B)),
        Map.entry("espinho",new Skill("Dom de Espinho",Focus.B)),
        Map.entry("zorra",new Skill("Dom de Zorra",Focus.B)),
        Map.entry("guara",new Skill("Dom de Guará",Focus.G)),
        Map.entry("travesso",new Skill("Dom de Travesso",Focus.I)),
        Map.entry("saltador",new Skill("Dom de Saltador",Focus.S)),
        Map.entry("xampim",new Skill("Dom de Xampim",Focus.V)),
        Map.entry("pompete",new Skill("Dom de Pompete",Focus.B)),
        Map.entry("rosquinha",new Skill("Dom de Rosquinha",Focus.L)),
        Map.entry("lebrao",new Skill("Dom de Lebrão",Focus.G)),
        Map.entry("pirueta",new Skill("Dom de Pirueta",Focus.I)),
        Map.entry("jabulebre",new Skill("Dom de Jabulebre",Focus.S)),
        Map.entry("orelhudo",new Skill("Dom de Orelhudo",Focus.V)),
        Map.entry("brotinho",new Skill("Dom de Brotinho",Focus.B)),
        Map.entry("ondinha",new Skill("Dom de Ondinha",Focus.A)),
        Map.entry("algodinho",new Skill("Dom de Algodinho",Focus.G)),
        Map.entry("pelucio",new Skill("Dom de Pelúcio",Focus.I)),
        Map.entry("brasa",new Skill("Dom de Brasa",Focus.S)),
        Map.entry("rendinha",new Skill("Dom de Rendinha",Focus.N)),
        Map.entry("rebiteiro",new Skill("Dom de Rebiteiro",Focus.B)),
        Map.entry("dentuco",new Skill("Dom de Dentuço",Focus.L)),
        Map.entry("tremor",new Skill("Dom de Tremor",Focus.B)),
        Map.entry("lupino",new Skill("Dom de Lupino",Focus.I)),
        Map.entry("mingau",new Skill("Dom de Mingau",Focus.S)),
        Map.entry("astuto",new Skill("Dom de Astuto",Focus.V)),
        Map.entry("carijo",new Skill("Dom de Carijó",Focus.V)),
        Map.entry("cristela",new Skill("Dom de Cristela",Focus.B)),
        Map.entry("penugem",new Skill("Dom de Penugem",Focus.L)),
        Map.entry("torresmim",new Skill("Dom de Torresmim",Focus.G)),
        Map.entry("hipogalo",new Skill("Dom de Hipogalo",Focus.I)),
        Map.entry("cocorico",new Skill("Dom de Cocorico",Focus.S)),
        Map.entry("casquinha",new Skill("Dom de Casquinha",Focus.V)),
        Map.entry("dromedario",new Skill("Dom de Dromedário",Focus.B)),
        Map.entry("plantula",new Skill("Dom de Plântula",Focus.L)),
        Map.entry("marola",new Skill("Dom de Marola",Focus.A)),
        Map.entry("glacinho",new Skill("Dom de Glacinho",Focus.I)),
        Map.entry("dominica",new Skill("Dom de Dominica",Focus.S)),
        Map.entry("vulcao",new Skill("Dom de Vulcão",Focus.V)),
        Map.entry("tecelao",new Skill("Dom de Tecelão",Focus.N)),
        Map.entry("bule",new Skill("Dom de Bule",Focus.B)),
        Map.entry("cristudo",new Skill("Dom de Cristudo",Focus.G)),
        Map.entry("estrondo",new Skill("Dom de Estrondo",Focus.B)),
        Map.entry("uivador",new Skill("Dom de Uivador",Focus.S)),
        Map.entry("miau",new Skill("Dom de Miau",Focus.V)),
        Map.entry("penedo",new Skill("Dom de Penedo",Focus.B)),
        Map.entry("saltito",new Skill("Dom de Saltito",Focus.L)),
        Map.entry("melado",new Skill("Dom de Melado",Focus.H)),
        Map.entry("esporinha",new Skill("Dom de Esporinha",Focus.H)),
        Map.entry("favo",new Skill("Dom de Favo",Focus.H)),
        Map.entry("melito",new Skill("Dom de Melito",Focus.H)),
        Map.entry("pegaso",new Skill("Dom de Pégaso",Focus.H)),
        Map.entry("ferrao",new Skill("Dom de Ferrão",Focus.H)),
        Map.entry("colmeia",new Skill("Dom de Colmeia",Focus.H)),
        Map.entry("nectar",new Skill("Dom de Néctar",Focus.H)),
        Map.entry("polen",new Skill("Dom de Pólen",Focus.H)),
        Map.entry("espirro",new Skill("Dom de Espirro",Focus.A)),
        Map.entry("geada",new Skill("Dom de Geada",Focus.H)),
        Map.entry("bombom",new Skill("Dom de Bombom",Focus.H)),
        Map.entry("ambar",new Skill("Dom de Âmbar",Focus.H)),
        Map.entry("vespa",new Skill("Dom de Vespa",Focus.N)),
        Map.entry("dourado",new Skill("Dom de Dourado",Focus.H)),
        Map.entry("lanceta",new Skill("Dom de Lanceta",Focus.H)),
        Map.entry("trovim",new Skill("Dom de Trovim",Focus.H)),
        Map.entry("melobo",new Skill("Dom de Melobo",Focus.H)),
        Map.entry("zumbido",new Skill("Dom de Zumbido",Focus.H)),
        Map.entry("melosa",new Skill("Dom de Melosa",Focus.H)),
        Map.entry("dente_de_mel",new Skill("Dom de Dente-de-mel",Focus.H)),
        Map.entry("apiario",new Skill("Dom de Apiário",Focus.H)),
        Map.entry("tatui",new Skill("Dom de Tatuí",Focus.L)),
        Map.entry("chapeu",new Skill("Dom de Chapéu",Focus.G)),
        Map.entry("carretel",new Skill("Dom de Carretel",Focus.I)),
        Map.entry("bolota",new Skill("Dom de Bolota",Focus.S)),
        Map.entry("cascavel",new Skill("Dom de Cascavel",Focus.V)),
        Map.entry("pedregulho",new Skill("Dom de Pedregulho",Focus.B)),
        Map.entry("redoma",new Skill("Dom de Redoma",Focus.L)),
        Map.entry("cantil",new Skill("Dom de Cantil",Focus.G)),
        Map.entry("semente",new Skill("Dom de Semente",Focus.I)),
        Map.entry("arrebento",new Skill("Dom de Arrebento",Focus.A)),
        Map.entry("glacito",new Skill("Dom de Glacito",Focus.V)),
        Map.entry("trufa",new Skill("Dom de Trufa",Focus.B)),
        Map.entry("obsidiana",new Skill("Dom de Obsidiana",Focus.L)),
        Map.entry("armadilha",new Skill("Dom de Armadilha",Focus.N)),
        Map.entry("blindado",new Skill("Dom de Blindado",Focus.B)),
        Map.entry("couracudo",new Skill("Dom de Couraçudo",Focus.S)),
        Map.entry("cataclismo",new Skill("Dom de Cataclismo",Focus.B)),
        Map.entry("guardiao",new Skill("Dom de Guardião",Focus.B)),
        Map.entry("bigode",new Skill("Dom de Bigode",Focus.L)),
        Map.entry("castanha",new Skill("Dom de Castanha",Focus.G)),
        Map.entry("bolinha",new Skill("Dom de Bolinha",Focus.I)),
        Map.entry("casca",new Skill("Dom de Casca",Focus.S)),
        Map.entry("cera",new Skill("Dom de Cera",Focus.H)),
        Map.entry("aramim",new Skill("Dom de Aramim",Focus.F)),
        Map.entry("escarlate",new Skill("Dom de Escarlate",Focus.F)),
        Map.entry("pluma",new Skill("Dom de Pluma",Focus.F)),
        Map.entry("goiabinha",new Skill("Dom de Goiabinha",Focus.F)),
        Map.entry("aralazao",new Skill("Dom de Aralazão",Focus.F)),
        Map.entry("pico",new Skill("Dom de Pico",Focus.F)),
        Map.entry("arrecife",new Skill("Dom de Arrecife",Focus.F)),
        Map.entry("tucano",new Skill("Dom de Tucano",Focus.F)),
        Map.entry("primavera",new Skill("Dom de Primavera",Focus.F)),
        Map.entry("aramar",new Skill("Dom de Aramar",Focus.A)),
        Map.entry("aurora",new Skill("Dom de Aurora",Focus.F)),
        Map.entry("bambuara",new Skill("Dom de Bambuara",Focus.F)),
        Map.entry("fenix",new Skill("Dom de Fênix",Focus.F)),
        Map.entry("aracara",new Skill("Dom de Aracara",Focus.N)),
        Map.entry("araliga",new Skill("Dom de Araliga",Focus.F)),
        Map.entry("arapresa",new Skill("Dom de Arapresa",Focus.F)),
        Map.entry("cacique",new Skill("Dom de Cacique",Focus.F)),
        Map.entry("papalobo",new Skill("Dom de Papalobo",Focus.F)),
        Map.entry("penas",new Skill("Dom de Penas",Focus.F)),
        Map.entry("guariba",new Skill("Dom de Guariba",Focus.F)),
        Map.entry("periquito",new Skill("Dom de Periquito",Focus.F)),
        Map.entry("cacatua",new Skill("Dom de Cacatua",Focus.F)),
        Map.entry("aramel",new Skill("Dom de Aramel",Focus.F)),
        Map.entry("aratu",new Skill("Dom de Aratu",Focus.F)),
        Map.entry("cordilheira",new Skill("Dom de Cordilheira",Focus.I)),
        Map.entry("morchela",new Skill("Dom de Morchela",Focus.S)),
        Map.entry("caxemira",new Skill("Dom de Caxemira",Focus.V)),
        Map.entry("pingo",new Skill("Dom de Pingo",Focus.B)),
        Map.entry("andino",new Skill("Dom de Andino",Focus.L)),
        Map.entry("cume",new Skill("Dom de Cume",Focus.G)),
        Map.entry("coralina",new Skill("Dom de Coralina",Focus.I)),
        Map.entry("cafila",new Skill("Dom de Cáfila",Focus.S)),
        Map.entry("jardim",new Skill("Dom de Jardim",Focus.V)),
        Map.entry("brisa",new Skill("Dom de Brisa",Focus.A)),
        Map.entry("alasca",new Skill("Dom de Alasca",Focus.L)),
        Map.entry("monge",new Skill("Dom de Monge",Focus.G)),
        Map.entry("calor",new Skill("Dom de Calor",Focus.I)),
        Map.entry("fiapo",new Skill("Dom de Fiapo",Focus.N)),
        Map.entry("estanho",new Skill("Dom de Estanho",Focus.B)),
        Map.entry("espora",new Skill("Dom de Espora",Focus.B)),
        Map.entry("cordao",new Skill("Dom de Cordão",Focus.B)),
        Map.entry("aullama",new Skill("Dom de Aullama",Focus.G)),
        Map.entry("linho",new Skill("Dom de Linho",Focus.I)),
        Map.entry("ruiva",new Skill("Dom de Ruiva",Focus.S)),
        Map.entry("velo",new Skill("Dom de Velo",Focus.V)),
        Map.entry("galharda",new Skill("Dom de Galharda",Focus.B)),
        Map.entry("propolis",new Skill("Dom de Própolis",Focus.H)),
        Map.entry("casulo",new Skill("Dom de Casulo",Focus.G)),
        Map.entry("aralhama",new Skill("Dom de Aralhama",Focus.F)),
        Map.entry("malhacao",new Skill("Dom de Malhação",Focus.S)),
        Map.entry("pintarroxa",new Skill("Dom de Pintarroxa",Focus.V)),
        Map.entry("veludoz",new Skill("Dom de Veludoz",Focus.B)),
        Map.entry("roseta",new Skill("Dom de Roseta",Focus.L)),
        Map.entry("jaguara",new Skill("Dom de Jaguara",Focus.G)),
        Map.entry("montara",new Skill("Dom de Montara",Focus.I)),
        Map.entry("jandaia",new Skill("Dom de Jandaia",Focus.S)),
        Map.entry("saara",new Skill("Dom de Saara",Focus.V)),
        Map.entry("selva",new Skill("Dom de Selva",Focus.B)),
        Map.entry("jaguamar",new Skill("Dom de Jaguamar",Focus.A)),
        Map.entry("nival",new Skill("Dom de Nival",Focus.G)),
        Map.entry("yin",new Skill("Dom de Yin",Focus.I)),
        Map.entry("labareda",new Skill("Dom de Labareda",Focus.S)),
        Map.entry("emboscada",new Skill("Dom de Emboscada",Focus.N)),
        Map.entry("bronze",new Skill("Dom de Bronze",Focus.B)),
        Map.entry("feral",new Skill("Dom de Feral",Focus.L)),
        Map.entry("ruina",new Skill("Dom de Ruína",Focus.B)),
        Map.entry("cacador",new Skill("Dom de Caçador",Focus.I)),
        Map.entry("manchinha",new Skill("Dom de Manchinha",Focus.S)),
        Map.entry("rapintada",new Skill("Dom de Rapintada",Focus.V)),
        Map.entry("pulinho",new Skill("Dom de Pulinho",Focus.B)),
        Map.entry("plumagem",new Skill("Dom de Plumagem",Focus.L)),
        Map.entry("abelhara",new Skill("Dom de Abelhara",Focus.H)),
        Map.entry("tatuara",new Skill("Dom de Tatuara",Focus.I)),
        Map.entry("jaguari",new Skill("Dom de Jaguari",Focus.F)),
        Map.entry("suri",new Skill("Dom de Suri",Focus.V)),
        Map.entry("noitinha",new Skill("Dom de Noitinha",Focus.L)),
        Map.entry("morcegal",new Skill("Dom de Morcegal",Focus.L)),
        Map.entry("luar",new Skill("Dom de Luar",Focus.L)),
        Map.entry("morcepor",new Skill("Dom de Morcepor",Focus.L)),
        Map.entry("alado",new Skill("Dom de Alado",Focus.L)),
        Map.entry("abismo",new Skill("Dom de Abismo",Focus.L)),
        Map.entry("crepusculo",new Skill("Dom de Crepúsculo",Focus.L)),
        Map.entry("mirante",new Skill("Dom de Mirante",Focus.L)),
        Map.entry("sombra",new Skill("Dom de Sombra",Focus.L)),
        Map.entry("sonar",new Skill("Dom de Sonar",Focus.A)),
        Map.entry("eclipse",new Skill("Dom de Eclipse",Focus.L)),
        Map.entry("meia_noite",new Skill("Dom de Meia-noite",Focus.L)),
        Map.entry("fumaca",new Skill("Dom de Fumaça",Focus.L)),
        Map.entry("viuva",new Skill("Dom de Viúva",Focus.N)),
        Map.entry("ressonancia",new Skill("Dom de Ressonância",Focus.L)),
        Map.entry("vampiro",new Skill("Dom de Vampiro",Focus.L)),
        Map.entry("terror",new Skill("Dom de Terror",Focus.L)),
        Map.entry("lua",new Skill("Dom de Lua",Focus.L)),
        Map.entry("morce",new Skill("Dom de Morcê",Focus.L)),
        Map.entry("morcefox",new Skill("Dom de Morcefox",Focus.L)),
        Map.entry("vesper",new Skill("Dom de Vesper",Focus.L)),
        Map.entry("asa",new Skill("Dom de Asa",Focus.L)),
        Map.entry("nevoa",new Skill("Dom de Névoa",Focus.H)),
        Map.entry("caverna",new Skill("Dom de Caverna",Focus.L)),
        Map.entry("noturno",new Skill("Dom de Noturno",Focus.F)),
        Map.entry("capuz",new Skill("Dom de Capuz",Focus.L)),
        Map.entry("pantera",new Skill("Dom de Pantera",Focus.L)),
        Map.entry("brejo",new Skill("Dom de Brejo",Focus.B)),
        Map.entry("sapomelo",new Skill("Dom de Sapomelo",Focus.L)),
        Map.entry("nuvem",new Skill("Dom de Nuvem",Focus.G)),
        Map.entry("charco",new Skill("Dom de Charco",Focus.I)),
        Map.entry("pantano",new Skill("Dom de Pântano",Focus.S)),
        Map.entry("salto",new Skill("Dom de Salto",Focus.V)),
        Map.entry("lagoa",new Skill("Dom de Lagoa",Focus.B)),
        Map.entry("oasis_verde",new Skill("Dom de Oásis-verde",Focus.L)),
        Map.entry("vitoria",new Skill("Dom de Vitória",Focus.G)),
        Map.entry("nacar",new Skill("Dom de Nácar",Focus.A)),
        Map.entry("degelo",new Skill("Dom de Degelo",Focus.S)),
        Map.entry("nenufar",new Skill("Dom de Nenúfar",Focus.V)),
        Map.entry("magma",new Skill("Dom de Magma",Focus.B)),
        Map.entry("tarantula",new Skill("Dom de Tarântula",Focus.N)),
        Map.entry("sucata",new Skill("Dom de Sucata",Focus.B)),
        Map.entry("brejal",new Skill("Dom de Brejal",Focus.I)),
        Map.entry("abalo",new Skill("Dom de Abalo",Focus.B)),
        Map.entry("latido",new Skill("Dom de Latido",Focus.V)),
        Map.entry("miado",new Skill("Dom de Miado",Focus.B)),
        Map.entry("fogo_fatuo",new Skill("Dom de Fogo-fátuo",Focus.L)),
        Map.entry("trampolim",new Skill("Dom de Trampolim",Focus.G)),
        Map.entry("girassol",new Skill("Dom de Girassol",Focus.I)),
        Map.entry("melzinho",new Skill("Dom de Melzinho",Focus.H)),
        Map.entry("rolinho",new Skill("Dom de Rolinho",Focus.V)),
        Map.entry("arara",new Skill("Dom de Ararã",Focus.F)),
        Map.entry("lima",new Skill("Dom de Lima",Focus.L)),
        Map.entry("jaguata",new Skill("Dom de Jaguatã",Focus.G)),
        Map.entry("eco",new Skill("Dom de Eco",Focus.L)),
        Map.entry("estalactite",new Skill("Dom de Estalactite",Focus.N)),
        Map.entry("bolor",new Skill("Dom de Bolor",Focus.N)),
        Map.entry("fiacao",new Skill("Dom de Fiação",Focus.N)),
        Map.entry("farpa",new Skill("Dom de Farpa",Focus.N)),
        Map.entry("pesadelo",new Skill("Dom de Pesadelo",Focus.N)),
        Map.entry("agulha",new Skill("Dom de Agulha",Focus.N)),
        Map.entry("caranguejo",new Skill("Dom de Caranguejo",Focus.N)),
        Map.entry("ampulheta",new Skill("Dom de Ampulheta",Focus.N)),
        Map.entry("liquen",new Skill("Dom de Líquen",Focus.N)),
        Map.entry("medusa",new Skill("Dom de Medusa",Focus.A)),
        Map.entry("cristal",new Skill("Dom de Cristal",Focus.N)),
        Map.entry("nanquim",new Skill("Dom de Nanquim",Focus.N)),
        Map.entry("cinzas",new Skill("Dom de Cinzas",Focus.N)),
        Map.entry("tecela",new Skill("Dom de Tecelã",Focus.N)),
        Map.entry("hematita",new Skill("Dom de Hematita",Focus.N)),
        Map.entry("cutelo",new Skill("Dom de Cutelo",Focus.N)),
        Map.entry("ruptura",new Skill("Dom de Ruptura",Focus.N)),
        Map.entry("matilha",new Skill("Dom de Matilha",Focus.N)),
        Map.entry("felina",new Skill("Dom de Felina",Focus.N)),
        Map.entry("furtiva",new Skill("Dom de Furtiva",Focus.N)),
        Map.entry("lebranha",new Skill("Dom de Lebranha",Focus.N)),
        Map.entry("ciscadora",new Skill("Dom de Ciscadora",Focus.N)),
        Map.entry("marimbondo",new Skill("Dom de Marimbondo",Focus.N)),
        Map.entry("carrapato",new Skill("Dom de Carrapato",Focus.N)),
        Map.entry("esmeralda",new Skill("Dom de Esmeralda",Focus.N)),
        Map.entry("cordame",new Skill("Dom de Cordame",Focus.N)),
        Map.entry("jaguaranha",new Skill("Dom de Jaguaranha",Focus.N)),
        Map.entry("penumbra",new Skill("Dom de Penumbra",Focus.N)),
        Map.entry("curare",new Skill("Dom de Curare",Focus.N)),
    // </linhagens74>
    // WB113 begin
        Map.entry("atol",new Skill("Dom de Atol",Focus.H)),
        Map.entry("carminato",new Skill("Dom de Carminato",Focus.A)),
        Map.entry("flutua",new Skill("Dom de Flutuã",Focus.G)),
        Map.entry("porcolote",new Skill("Dom de Porcolote",Focus.G)),
        Map.entry("potro_dagua",new Skill("Dom de Potro-dágua",Focus.A)),
        Map.entry("serraguelra",new Skill("Dom de Serraguelra",Focus.A)),
        Map.entry("cagaxol",new Skill("Dom de Cágaxol",Focus.H)),
        Map.entry("dromeduna",new Skill("Dom de Dromeduna",Focus.A)),
        Map.entry("turfeiro",new Skill("Dom de Turfeiro",Focus.A)),
        Map.entry("axomar",new Skill("Dom de Axomar",Focus.H)),
        Map.entry("geleira_rosa",new Skill("Dom de Geleira-rosa",Focus.H)),
        Map.entry("bambrosa",new Skill("Dom de Bambrosa",Focus.A)),
        Map.entry("caldeirinha",new Skill("Dom de Caldeirinha",Focus.A)),
        Map.entry("branquiar",new Skill("Dom de Branquiar",Focus.A)),
        Map.entry("ferro_lotus",new Skill("Dom de Ferro-lótus",Focus.G)),
        Map.entry("navalote",new Skill("Dom de Navalote",Focus.H)),
        Map.entry("rebentacao",new Skill("Dom de Rebentação",Focus.A)),
        Map.entry("lobolote",new Skill("Dom de Lobolote",Focus.A)),
        Map.entry("mialote",new Skill("Dom de Mialote",Focus.G)),
        Map.entry("rubiguelra",new Skill("Dom de Rubiguelra",Focus.A)),
        Map.entry("pingo_rosa",new Skill("Dom de Pingo-rosa",Focus.A)),
        Map.entry("cristalina",new Skill("Dom de Cristalina",Focus.A)),
        Map.entry("zumbranquia",new Skill("Dom de Zumbrânquia",Focus.H)),
        Map.entry("escamote",new Skill("Dom de Escamote",Focus.H)),
        Map.entry("plumagua",new Skill("Dom de Plumágua",Focus.H)),
        Map.entry("guirlanda",new Skill("Dom de Guirlanda",Focus.G)),
        Map.entry("pintalote",new Skill("Dom de Pintalote",Focus.A)),
        Map.entry("sonolote",new Skill("Dom de Sonolote",Focus.A)),
        Map.entry("anuro",new Skill("Dom de Anuro",Focus.G)),
        Map.entry("veu_de_gruta",new Skill("Dom de Véu-de-gruta",Focus.H)),
        Map.entry("carreiro",new Skill("Dom de Carreiro",Focus.G)),
        Map.entry("boletim",new Skill("Dom de Boletim",Focus.G)),
        Map.entry("veludo_pardo",new Skill("Dom de Veludo-pardo",Focus.G)),
        Map.entry("tranqueira",new Skill("Dom de Tranqueira",Focus.V)),
        Map.entry("almocreve",new Skill("Dom de Almocreve",Focus.G)),
        Map.entry("alpinista",new Skill("Dom de Alpinista",Focus.V)),
        Map.entry("casco_duro",new Skill("Dom de Casco-duro",Focus.G)),
        Map.entry("arrieiro",new Skill("Dom de Arrieiro",Focus.V)),
        Map.entry("raizeiro",new Skill("Dom de Raizeiro",Focus.S)),
        Map.entry("balseiro",new Skill("Dom de Balseiro",Focus.G)),
        Map.entry("nevoeiro",new Skill("Dom de Nevoeiro",Focus.S)),
        Map.entry("mascavo",new Skill("Dom de Mascavo",Focus.V)),
        Map.entry("escoria",new Skill("Dom de Escória",Focus.S)),
        Map.entry("cangalha",new Skill("Dom de Cangalha",Focus.S)),
        Map.entry("tropeiro",new Skill("Dom de Tropeiro",Focus.V)),
        Map.entry("queixudo",new Skill("Dom de Queixudo",Focus.G)),
        Map.entry("pedreira",new Skill("Dom de Pedreira",Focus.S)),
        Map.entry("guardiao_pardo",new Skill("Dom de Guardião-pardo",Focus.G)),
        Map.entry("soneca",new Skill("Dom de Soneca",Focus.S)),
        Map.entry("astucia",new Skill("Dom de Astúcia",Focus.V)),
        Map.entry("lebreiro",new Skill("Dom de Lebreiro",Focus.G)),
        Map.entry("esporim",new Skill("Dom de Esporim",Focus.G)),
        Map.entry("melgueiro",new Skill("Dom de Melgueiro",Focus.S)),
        Map.entry("couraceiro",new Skill("Dom de Couraceiro",Focus.S)),
        Map.entry("cantador",new Skill("Dom de Cantador",Focus.G)),
        Map.entry("serrilha",new Skill("Dom de Serrilha",Focus.S)),
        Map.entry("jaguarete",new Skill("Dom de Jaguarete",Focus.V)),
        Map.entry("cavernoso",new Skill("Dom de Cavernoso",Focus.S)),
        Map.entry("brejinho",new Skill("Dom de Brejinho",Focus.S)),
        Map.entry("tecelao_pardo",new Skill("Dom de Tecelão-pardo",Focus.G)),
        Map.entry("guelreiro",new Skill("Dom de Guelreiro",Focus.S)),
        Map.entry("mugimar",new Skill("Dom de Mugimar",Focus.N)),
        Map.entry("chapeu_marinho",new Skill("Dom de Chapéu-marinho",Focus.I)),
        Map.entry("novemar",new Skill("Dom de Novemar",Focus.I)),
        Map.entry("tinteiro",new Skill("Dom de Tinteiro",Focus.I)),
        Map.entry("hipotinta",new Skill("Dom de Hipotinta",Focus.I)),
        Map.entry("tridente",new Skill("Dom de Tridente",Focus.N)),
        Map.entry("escudo_marinho",new Skill("Dom de Escudo-marinho",Focus.N)),
        Map.entry("reservatorio",new Skill("Dom de Reservatório",Focus.I)),
        Map.entry("lodo_fundo",new Skill("Dom de Lodo-fundo",Focus.I)),
        Map.entry("esguicho",new Skill("Dom de Esguicho",Focus.I)),
        Map.entry("barba_de_gelo",new Skill("Dom de Barba-de-gelo",Focus.N)),
        Map.entry("monge_azul",new Skill("Dom de Monge-azul",Focus.N)),
        Map.entry("fumarola",new Skill("Dom de Fumarola",Focus.A)),
        Map.entry("oitamar",new Skill("Dom de Oitamar",Focus.A)),
        Map.entry("ancora",new Skill("Dom de Âncora",Focus.N)),
        Map.entry("presamar",new Skill("Dom de Presamar",Focus.I)),
        Map.entry("naufragio",new Skill("Dom de Naufrágio",Focus.N)),
        Map.entry("uivo_azul",new Skill("Dom de Uivo-azul",Focus.N)),
        Map.entry("ronrom_de_mar",new Skill("Dom de Ronrom-de-mar",Focus.N)),
        Map.entry("raposepia",new Skill("Dom de Raposépia",Focus.A)),
        Map.entry("orelha_de_mar",new Skill("Dom de Orelha-de-mar",Focus.N)),
        Map.entry("cristamar",new Skill("Dom de Cristamar",Focus.A)),
        Map.entry("mel_de_tinta",new Skill("Dom de Mel-de-tinta",Focus.N)),
        Map.entry("couraca_azul",new Skill("Dom de Couraça-azul",Focus.N)),
        Map.entry("tucamar",new Skill("Dom de Tucamar",Focus.N)),
        Map.entry("borla",new Skill("Dom de Borla",Focus.A)),
        Map.entry("onca_marinha",new Skill("Dom de Onça-marinha",Focus.N)),
        Map.entry("abissino",new Skill("Dom de Abissino",Focus.N)),
        Map.entry("sapotinta",new Skill("Dom de Sapotinta",Focus.I)),
        Map.entry("gruta_marinha",new Skill("Dom de Gruta-marinha",Focus.A)),
        Map.entry("pluma_de_sal",new Skill("Dom de Pluma-de-sal",Focus.I)),
        Map.entry("burramar",new Skill("Dom de Burramar",Focus.I)),
        Map.entry("lucerna",new Skill("Dom de Lucerna",Focus.V)),
        Map.entry("rubiluz",new Skill("Dom de Rubiluz",Focus.L)),
        Map.entry("la_de_lua",new Skill("Dom de Lã-de-lua",Focus.A)),
        Map.entry("opalino",new Skill("Dom de Opalino",Focus.L)),
        Map.entry("mare_alta",new Skill("Dom de Maré-alta",Focus.A)),
        Map.entry("farol",new Skill("Dom de Farol",Focus.L)),
        Map.entry("carapaca_lunar",new Skill("Dom de Carapaça-lunar",Focus.V)),
        Map.entry("miraluz",new Skill("Dom de Miraluz",Focus.L)),
        Map.entry("recife_luz",new Skill("Dom de Recife-luz",Focus.L)),
        Map.entry("douramar",new Skill("Dom de Douramar",Focus.A)),
        Map.entry("borealia",new Skill("Dom de Boreália",Focus.A)),
        Map.entry("mascara_lunar",new Skill("Dom de Máscara-lunar",Focus.V)),
        Map.entry("magmaluz",new Skill("Dom de Magmaluz",Focus.V)),
        Map.entry("oito_luzes",new Skill("Dom de Oito-luzes",Focus.V)),
        Map.entry("estaleiro",new Skill("Dom de Estaleiro",Focus.L)),
        Map.entry("presa_luz",new Skill("Dom de Presa-luz",Focus.A)),
        Map.entry("relampago",new Skill("Dom de Relâmpago",Focus.L)),
        Map.entry("sirilume",new Skill("Dom de Sirilume",Focus.L)),
        Map.entry("olho_de_lua",new Skill("Dom de Olho-de-lua",Focus.A)),
        Map.entry("faguluz",new Skill("Dom de Faguluz",Focus.L)),
        Map.entry("lebre_lunar",new Skill("Dom de Lebre-lunar",Focus.V)),
        Map.entry("facho",new Skill("Dom de Facho",Focus.L)),
        Map.entry("vitral",new Skill("Dom de Vitral",Focus.V)),
        Map.entry("granada",new Skill("Dom de Granada",Focus.A)),
        Map.entry("penas_de_luz",new Skill("Dom de Penas-de-luz",Focus.L)),
        Map.entry("veu_lunar",new Skill("Dom de Véu-lunar",Focus.L)),
        Map.entry("pintaluz",new Skill("Dom de Pintaluz",Focus.L)),
        Map.entry("noctiluca",new Skill("Dom de Noctiluca",Focus.A)),
        Map.entry("pirilampo",new Skill("Dom de Pirilampo",Focus.V)),
        Map.entry("cristal_de_gruta",new Skill("Dom de Cristal-de-gruta",Focus.V)),
        Map.entry("anemona_luz",new Skill("Dom de Anêmona-luz",Focus.A)),
        Map.entry("luarino",new Skill("Dom de Luarino",Focus.V)),
        Map.entry("lusco_fusco",new Skill("Dom de Lusco-fusco",Focus.L)),
        Map.entry("sino_de_vento",new Skill("Dom de Sino-de-vento",Focus.F)),
        Map.entry("amanhecer",new Skill("Dom de Amanhecer",Focus.L)),
        Map.entry("nimbo",new Skill("Dom de Nimbo",Focus.F)),
        Map.entry("assobio",new Skill("Dom de Assobio",Focus.F)),
        Map.entry("zefiro",new Skill("Dom de Zéfiro",Focus.L)),
        Map.entry("cume_azul",new Skill("Dom de Cume-azul",Focus.L)),
        Map.entry("casco_celeste",new Skill("Dom de Casco-celeste",Focus.F)),
        Map.entry("brisa_quente",new Skill("Dom de Brisa-quente",Focus.F)),
        Map.entry("orvalho",new Skill("Dom de Orvalho",Focus.L)),
        Map.entry("canto_de_mar",new Skill("Dom de Canto-de-mar",Focus.L)),
        Map.entry("nevada",new Skill("Dom de Nevada",Focus.L)),
        Map.entry("harmonia",new Skill("Dom de Harmonia",Focus.F)),
        Map.entry("estrela_de_fogo",new Skill("Dom de Estrela-de-fogo",Focus.F)),
        Map.entry("harpista",new Skill("Dom de Harpista",Focus.H)),
        Map.entry("diapasao",new Skill("Dom de Diapasão",Focus.L)),
        Map.entry("clarim",new Skill("Dom de Clarim",Focus.H)),
        Map.entry("estrondo_azul",new Skill("Dom de Estrondo-azul",Focus.L)),
        Map.entry("uivento",new Skill("Dom de Uivento",Focus.L)),
        Map.entry("serenata",new Skill("Dom de Serenata",Focus.F)),
        Map.entry("vulpaluz",new Skill("Dom de Vulpaluz",Focus.H)),
        Map.entry("algodao_do_ceu",new Skill("Dom de Algodão-do-céu",Focus.L)),
        Map.entry("alvorada",new Skill("Dom de Alvorada",Focus.H)),
        Map.entry("zunido",new Skill("Dom de Zunido",Focus.L)),
        Map.entry("casulo_azul",new Skill("Dom de Casulo-azul",Focus.F)),
        Map.entry("arco_iris",new Skill("Dom de Arco-íris",Focus.F)),
        Map.entry("carilhoes",new Skill("Dom de Carilhões",Focus.F)),
        Map.entry("jaguavento",new Skill("Dom de Jaguavento",Focus.L)),
        Map.entry("sussurro",new Skill("Dom de Sussurro",Focus.F)),
        Map.entry("canto_de_chuva",new Skill("Dom de Canto-de-chuva",Focus.H)),
        Map.entry("ressonante",new Skill("Dom de Ressonante",Focus.L)),
        Map.entry("flor_de_vento",new Skill("Dom de Flor-de-vento",Focus.F)),
        Map.entry("mensageiro",new Skill("Dom de Mensageiro",Focus.L)),
        Map.entry("marulho",new Skill("Dom de Marulho",Focus.F)),
        Map.entry("constelacao",new Skill("Dom de Constelação",Focus.H)),
    // WB113 end
        Map.entry("geiser",new Skill("Coluna de vapor",Focus.F))
    );
    public static Skill get(String id){return id==null?null:TABLE.get(id);}
    public static int radius(int level){return 3+level;}
    public static int cooldown(int level,boolean epic){return 48-3*level-(epic?3:0);}
    public static String stats(int level,boolean epic){
        return radius(level)+" blocos • recarga "+cooldown(level,epic)+" s";
    }
    public static String trait(String parent,int lv){
        int seconds=4+lv;
        return switch(parent){
            case "donkey" -> "Resistência por "+seconds+" s";
            case "axolotl" -> "Regeneração por "+seconds+" s";
            case "squid" -> "Tinta enfraquece por "+seconds+" s";
            case "glow_squid" -> "Luz revela alvos por "+seconds+" s";
            case "allay" -> "Coleta itens próximos";
            case "horse" -> "Galope +20% por "+seconds+" s";
            case "spider" -> "Imobiliza por "+(1+lv/2)+" s";
            case "polar_bear" -> "Garras • "+(2+lv)+" de dano";
            case "camel" -> "Pressa por "+seconds+" s";
            case "cow" -> "Cura "+(1+lv)+" de vida";
            case "sheep" -> "Regeneração por "+seconds+" s";
            case "pig" -> "Coleta até "+(4+4*lv)+" itens";
            case "panda" -> "Aduba até "+(1+lv)+" cultivos";
            case "sniffer" -> "Revela minérios por 10 s";
            case "mooshroom" -> "Limpa veneno e fraqueza";
            case "iron_golem" -> "Absorção por "+seconds+" s";
            case "turtle" -> "Resistência por "+seconds+" s";
            case "ravager" -> "Enfraquece por "+seconds+" s";
            case "hoglin" -> "Força por "+seconds+" s";
            case "goat" -> "Empurra inimigos";
            case "dolphin" -> "Visão noturna e fôlego";
            case "strider" -> "Imunidade ao fogo "+seconds+" s";
            case "wolf","ocelot" -> "Marca presas por "+seconds+" s";
            case "cat","bat" -> "Visão noturna";
            case "fox","chicken" -> "Velocidade por "+seconds+" s";
            case "bee","cave_spider" -> "Veneno por "+seconds+" s";
            case "rabbit","frog" -> "Salto por "+seconds+" s";
            case "armadillo","llama" -> "Absorção por "+seconds+" s";
            case "parrot" -> "Queda lenta por "+seconds+" s";
            case "snow_golem" -> "Neve • projéteis de aço e gelo";
            case "skeleton_horse" -> "Ossos • foice e transporte na palma";
            case "zombie_horse" -> "Vigília • imortalidade na idade adulta";
            default -> throw new IllegalArgumentException(parent);
        };
    }
    private static void buff(LivingEntity a,RegistryEntry<StatusEffect> effect,int ticks,int amp){
        a.addStatusEffect(new StatusEffectInstance(effect,ticks,amp,false,false,true));
    }
    private final ServerPlayerEntity pilot;
    private final MobEntity mount;
    private final int level,r,ticks;
    private int collected;
    private final List<MobEntity> targets;
    private Talents(ServerPlayerEntity p,MobEntity m,int lv){
        pilot=p;mount=m;level=lv;r=radius(lv);ticks=20*(4+lv);
        targets=m.getWorld().getEntitiesByClass(MobEntity.class,m.getBoundingBox().expand(r),
            a->a.squaredDistanceTo(m)<=r*r && Powers.enemy(p,m,a) && m.canSee(a))
            .stream().sorted(Comparator.comparingDouble(a->a.squaredDistanceTo(m))).limit(3+lv/2).toList();
    }
    static void use(ServerPlayerEntity p,MobEntity m){
        String id=Powers.form(m);
        Skill skill=get(id);
        int lv=MountCargo.level(m);
        if(skill==null || lv<1 || waitTicks(m)>0) return;
        var pair=Lineages.byId(id);
        boolean epic=Lineages.variant(id)!=null && !Family.natural(m);
        var pulse=new Talents(p,m,lv);
        if(!pulse.apply(pair,skill.focus())){
            p.sendMessage(Text.literal("Sem alvo ao alcance • "+skill.name()),true);
            return;
        }
        m.setAttached(READY,m.getWorld().getTime()+20L*cooldown(lv,epic));
        Powers.ring(p,m.getPos(),pulse.r, switch(skill.focus()){
            case I,A -> ParticleTypes.SNOWFLAKE;
            case H,S,N -> ParticleTypes.HAPPY_VILLAGER;
            case B,V -> ParticleTypes.CRIT;
            default -> ParticleTypes.END_ROD;
        });
        p.sendMessage(Text.literal(skill.name()+" • "+radius(lv)+" blocos"+(pulse.collected>0?" • "+pulse.collected+" itens recolhidos":"")),true);
    }
    private void both(RegistryEntry<StatusEffect> effect,int duration,int amp){
        buff(mount,effect,duration,amp);
        buff(pilot,effect,duration,amp);
    }
    private boolean apply(Lineages.Cross pair,Focus focus){
        boolean master=level>=5;
        int duration=ticks*(master?2:1);
        // Um único golpe evita perder o impacto para a invulnerabilidade das garras.
        int damage=(pair.a().equals("polar_bear")||pair.b().equals("polar_bear")?2+level:0)
            +(focus==Focus.B?master?4:2:0);
        boolean used=parent(pair.a()) | parent(pair.b());
        if(damage>0) for(var a:targets) a.damage(pilot.getDamageSources().playerAttack(pilot),damage);
        switch(focus){
            case F -> both(StatusEffects.SLOW_FALLING,duration,0);
            case A -> both(StatusEffects.WATER_BREATHING,duration,0);
            case S -> {
                if(!pilot.getHungerManager().isNotFull()) return used;
                pilot.getHungerManager().add(master?4:2,.4f);
            }
            case H,G -> {
                if(focus==Focus.G) both(StatusEffects.RESISTANCE,ticks,master?1:0);
                for(var a:mount.getWorld().getEntitiesByClass(MobEntity.class,mount.getBoundingBox().expand(r),
                    e->e.squaredDistanceTo(mount)<=r*r && (focus!=Focus.H || e.getHealth()<e.getMaxHealth()) && (e==mount || mount.canSee(e)) && MountSkills.owns(pilot,e)).stream().limit(2+level).toList()){
                    if(focus==Focus.H) {
                        if(a.getHealth()<a.getMaxHealth() && !(a==mount && (pair.a().equals("cow") || pair.b().equals("cow")))) {
                            a.heal(master?4:2);
                            used=true;
                        }
                    }
                    else buff(a,StatusEffects.RESISTANCE,ticks,master?1:0);
                }
                if(focus==Focus.H) return used;
            }
            default -> {
                for(var a:targets) switch(focus){
                    case L -> buff(a,StatusEffects.GLOWING,duration,0);
                    case I -> buff(a,StatusEffects.SLOWNESS,ticks,master?3:1);
                    case V -> push(a,master?-1.15:-.7);
                    case N -> buff(a,StatusEffects.POISON,ticks,master?1:0);
                    default -> {}
                }
                return used || !targets.isEmpty();
            }
        }
        return true;
    }
    private void push(MobEntity a,double amount){
        a.addVelocity(a.getPos().subtract(mount.getPos()).multiply(1,0,1).normalize().multiply(amount).add(0,.18,0));
        a.velocityDirty=true;
    }
    private boolean parent(String id){
        switch(id){
            case "cat","bat" -> both(StatusEffects.NIGHT_VISION,240+ticks,0);
            case "fox","chicken" -> both(StatusEffects.SPEED,ticks,0);
            case "rabbit","frog" -> both(StatusEffects.JUMP_BOOST,ticks,0);
            case "armadillo","llama" -> both(StatusEffects.ABSORPTION,ticks,0);
            case "parrot" -> both(StatusEffects.SLOW_FALLING,ticks,0);
            case "horse" -> mount.setAttached(GALLOP,mount.getWorld().getTime()+ticks);
            case "camel" -> both(StatusEffects.HASTE,ticks,0);
            case "cow" -> {
                if(pilot.getHealth()>=pilot.getMaxHealth() && mount.getHealth()>=mount.getMaxHealth()) return false;
                pilot.heal(1+level);
                mount.heal(1+level);
            }
            case "sheep","axolotl" -> both(StatusEffects.REGENERATION,ticks,0);
            case "iron_golem" -> both(StatusEffects.ABSORPTION,ticks,0);
            case "turtle","donkey" -> both(StatusEffects.RESISTANCE,ticks,0);
            case "hoglin" -> both(StatusEffects.STRENGTH,ticks,0);
            case "strider" -> both(StatusEffects.FIRE_RESISTANCE,ticks,0);
            case "dolphin" -> {
                buff(pilot,StatusEffects.NIGHT_VISION,240+ticks,0);
                pilot.setAir(pilot.getMaxAir());
                mount.setAir(mount.getMaxAir());
            }
            case "mooshroom" -> {
                boolean cleaned=false;
                for(LivingEntity e:List.of(pilot,mount)){
                    cleaned|=e.removeStatusEffect(StatusEffects.POISON);
                    cleaned|=e.removeStatusEffect(StatusEffects.WEAKNESS);
                }
                return cleaned;
            }
            case "pig","allay" -> {
                collected=WildField.pickup(pilot,mount,r,4+4*level);
                return collected>0;
            }
            case "sniffer","panda" -> {return field(id.equals("sniffer"));}
            default -> {
                for(var a:targets) switch(id){
                    case "squid" -> buff(a,StatusEffects.WEAKNESS,ticks,0);
                    case "wolf","ocelot","glow_squid" -> buff(a,StatusEffects.GLOWING,ticks,0);
                    case "bee","cave_spider" -> buff(a,StatusEffects.POISON,ticks,0);
                    case "goat" -> push(a,.6+.1*level);
                    case "ravager" -> buff(a,StatusEffects.WEAKNESS,ticks,0);
                    case "spider" -> buff(a,StatusEffects.SLOWNESS,20*(1+level/2),9);
                    case "polar_bear" -> {} // dano aplicado em conjunto
                    default -> throw new IllegalArgumentException(id);
                }
                return !targets.isEmpty();
            }
        }
        return true;
    }
    private boolean field(boolean scan){
        var w=pilot.getServerWorld();
        var origin=mount.getBlockPos();
        var marks=new ArrayList<Mark>();
        int grown=0;
        for(var at:BlockPos.iterateOutwards(origin,r,scan?r:3,r)){
            if(at.getSquaredDistance(origin)>r*r || w.isOutOfHeightLimit(at)
                    || !w.isChunkLoaded(at) || !w.getWorldBorder().contains(at)) continue;
            var b=w.getBlockState(at);
            if(scan){
                if(Harvest.ore(b)) marks.add(new Mark(at.toImmutable(),0xffffcb57));
                if(marks.size()>=8+4*level) break;
            }else if(b.getBlock() instanceof CropBlock crop && !crop.isMature(b)){
                var pos=at.toImmutable();
                if(!WildField.allowed(pilot,pos,b)) continue;
                if(!w.setBlockState(pos,crop.withAge(crop.getAge(b)+1),net.minecraft.block.Block.NOTIFY_LISTENERS)) continue;
                Powers.particles(pilot,ParticleTypes.HAPPY_VILLAGER,Vec3d.ofCenter(pos),4,.25);
                if(++grown>=1+level) break;
            }
        }
        if(!marks.isEmpty()) ServerPlayNetworking.send(pilot,new Scan(mount.getId(),marks));
        return grown>0 || !marks.isEmpty();
    }
}
