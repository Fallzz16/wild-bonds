package dev.wildbonds.client;

import java.util.HashMap;
import java.util.Map;

/** O grupo visual prevalece sobre a classe usada pela IA. */
enum GroupStyle {
    ARMADILLO(1.06f,.76f,.94f,"obsidiana guardiao"),
    CAMEL(1.23f,1.26f,.71f,"dromodonte fortaleza miragem dunal areia vulpes orelhudo dromedario cantil cafila saara oasis_verde"),
    CAT(.87f,.92f,1.13f,"mimosa faulha lince bigode"),
    CAVE_SPIDER(.81f,.64f,1.17f,"estalactite bolor fiacao farpa pesadelo agulha caranguejo ampulheta liquen cristal nanquim cinzas tecela hematita cutelo ruptura matilha felina furtiva lebranha ciscadora marimbondo carrapato esmeralda cordame jaguaranha penumbra curare tecelao_pardo ressonante"),
    COW(1.16f,.95f,.77f,"novelo capriao malhado jabuboi cupim ferrugem sino zangao carijo tatui"),
    DOLPHIN(.96f,.76f,1.18f,"coralume abissal cornamar marfim toninha hipocampo boto espuma sargaco maloca anemona duna rebite morsa quilha geiser uivamar ronromar rapomar ondinha marola espirro arrebento aramar brisa jaguamar sonar nacar medusa mosassauro cacharonte rasgamar marinho atol carminato flutua porcolote potro_dagua serraguelra cagaxol dromeduna turfeiro axomar geleira_rosa bambrosa caldeirinha branquiar ferro_lotus navalote rebentacao lobolote mialote rubiguelra pingo_rosa cristalina zumbranquia escamote plumagua guirlanda pintalote sonolote anuro veu_de_gruta balseiro guelreiro mugimar chapeu_marinho novemar tinteiro hipotinta tridente escudo_marinho reservatorio lodo_fundo esguicho barba_de_gelo monge_azul fumarola oitamar ancora presamar naufragio uivo_azul ronrom_de_mar raposepia orelha_de_mar cristamar mel_de_tinta couraca_azul tucamar borla onca_marinha abissino sapotinta gruta_marinha pluma_de_sal burramar lucerna rubiluz la_de_lua opalino mare_alta farol carapaca_lunar miraluz recife_luz douramar borealia mascara_lunar magmaluz oito_luzes estaleiro presa_luz relampago sirilume olho_de_lua faguluz lebre_lunar facho vitral granada penas_de_luz veu_lunar pintaluz noctiluca pirilampo cristal_de_gruta anemona_luz luarino lusco_fusco canto_de_mar flor_de_vento marulho constelacao"),
    FOX(.92f,1.03f,1.08f,"pintas novilha goiabada fagulha guara travesso castanha rapintada"),
    GOAT(.91f,.94f,1.19f,"floco bambui quelina amanita camurca faisca bigorna javrina penhasco cabrito rupi cocorico pedregulho montara"),
    HOGLIN(1.07f,.87f,1.14f,"couracado magmauro presa javalico espinho cristudo couracudo feral"),
    HORSE(1.04f,1.24f,1.03f,"altaneiro inferocino boiadeiro veludo dunario cerdoso ruao domino cascote boreal samambaia brasino alazul trovao galopim felix trote lebrao hipogalo cascavel andino jaguara pantano serrano carreiro boletim veludo_pardo tranqueira almocreve alpinista arrieiro raizeiro nevoeiro mascavo escoria tropeiro queixudo pedreira guardiao_pardo soneca astucia esporim couraceiro serrilha jaguarete"),
    IRON_GOLEM(1.24f,.69f,.82f,"sentinela latao cobre rebiteiro bule blindado bronze"),
    LLAMA(1.01f,1.17f,.89f,"cordilheira morchela caxemira pingo cume jardim alasca monge calor estanho espora cordao aullama linho ruiva velo galharda casulo suri lima"),
    MOOSHROOM(1.18f,.91f,.87f,"suspiro tamara braseiro zinabre porcini micelia amanital micolino cantarelo xampim cristela chapeu pintarroxa"),
    OCELOT(.82f,1.01f,1.24f,"malhacao labareda manchinha tatuara"),
    PANDA(1.21f,.85f,.98f,"bamburso mimoso goiaba merengue cagado canela caramelo pimenta guarda barrigudo bicolor xadrez carvao pelucio dominica trufa yin"),
    PIG(.98f,.94f,1.06f,"pompom torresmo couraca pintado queixada paquinha torresminho cofrinho rosnado rosado torresmim bolota roseta"),
    POLAR_BEAR(1.14f,1.06f,1.12f,"ursabrasa glaciarca lanurso cascurso bisao cogurso dromurso fucudo musgoso fogueira geleira neveiro nevado artica algodinho glacinho glacito nival montes"),
    RABBIT(.78f,.88f,1.18f,"saltador pompete rosquinha pirueta brasa dentuco lupino mingau astuto bolinha pulinho lebreiro"),
    RAVAGER(1.19f,.79f,1.13f,"bastiao colosso rochedo rubrombo barranco carneirao quebranta brumoso geleiro mangue monte basalto alcateia carranca zorra tremor estrondo cataclismo ruina"),
    SHEEP(1.09f,1.02f,.81f,"alpaca tasco estopa cota laobo felpudo penugem carretel veludoz"),
    SNIFFER(1.25f,1.13f,.92f,"musgante eremita floronte trufao algodao chifrudo terrario campino javardo urucum jardineiro tronco musgolobo catnip outono brotinho plantula semente selva vitoria"),
    SPIDER(.94f,.73f,1.07f,"aracnogolem cabranha micelion fiandeira aranquel pelucia malha navalha nevasca trotadora trufinha caravana orquidea pavio tenaz teialobo gatunha seda rendinha tecelao vespa armadilha aracara fiapo emboscada viuva tarantula aracnolula cangalha harpista"),
    STRIDER(1.08f,.83f,1.09f,"fornalha"),
    TURTLE(1.27f,.81f,.68f,"capucho oasis canteiro caldeira escudo ariete cascao quelino litoral jabulebre casquinha redoma coralina jandaia lagoa nautilarca casco_duro"),
    WOLF(.97f,1.07f,1.05f,"boiuna centelha cacador");
    private static final Map<String,GroupStyle> INDEX=new HashMap<>();
    static {
        for(var style:values())for(String id:style.forms.split(" "))
            if(INDEX.put(id,style)!=null)throw new IllegalStateException(id);
    }
    final float duration,reach,force;
    final String forms;
    GroupStyle(float duration,float reach,float force,String forms){
        this.duration=duration;this.reach=reach;this.force=force;this.forms=forms;
    }
    static GroupStyle of(String id){return id==null?null:INDEX.get(id);}
    boolean web(){return this==SPIDER||this==CAVE_SPIDER;}
    boolean water(){return this==DOLPHIN||this==TURTLE;}
    // Cada espécie usa uma cadeia de movimento própria. x conduz, y acompanha e z oscila.
    void accent(FrogClips.Pose v,float x,float y,float z,float s){
        switch(this){
            case ARMADILLO -> {v.advance-=1.36f*x;v.nod+=.26f*x;v.squeeze+=.46f*y;v.twist+=.09f*s*z;}
            case CAMEL -> {v.nod-=.23f*x;v.advance+=1.32f*y;v.cant+=.16f*s*z;v.lean-=.09f*y;}
            case CAT -> {v.lower+=.84f*x;v.lean+=.15f*x;v.look+=.19f*s*y;v.trail+=.36f*z;}
            case CAVE_SPIDER -> {v.open+=.38f*x;v.cant+=.16f*s*z;v.advance+=1.21f*y;v.nod-=.19f*y;}
            case COW -> {v.nod+=.28f*x;v.lean+=.12f*y;v.puff+=.27f*z;v.lower+=.59f*y;}
            case DOLPHIN -> {v.lean+=.22f*z;v.twist+=.33f*s*x;v.trail-=.42f*y;v.advance+=.73f*y;}
            case FOX -> {v.cant+=.23f*s*x;v.look-=.26f*s*y;v.trail+=.48f*z;v.puff+=.43f*y;}
            case GOAT -> {v.nod+=.39f*x-.31f*y;v.lean+=.17f*x;v.advance+=1.16f*y;v.cant+=.12f*s*z;}
            case HOGLIN -> {v.nod-=.31f*y;v.look+=.36f*s*z;v.open+=.26f*x;v.twist-=.16f*s*y;}
            case HORSE -> {v.nod-=.24f*x;v.lower-=.84f*y;v.puff+=.52f*z;v.lean-=.11f*x;v.trail+=.27f*y;}
            case IRON_GOLEM -> {v.lean+=.21f*y;v.twist+=.18f*s*x;v.nod+=.16f*y;v.lower+=.82f*y;v.cant-=.1f*s*z;}
            case LLAMA -> {v.nod-=.32f*x;v.advance+=1.43f*y-.76f*x;v.open+=.34f*y;v.cant+=.16f*s*z;}
            case MOOSHROOM -> {v.nod+=.21f*x;v.twist+=.18f*s*z;v.lower+=.69f*y;v.trail-=.27f*z;}
            case OCELOT -> {v.lower+=.97f*x;v.twist-=.21f*s*y;v.look+=.34f*s*x;v.advance+=1.19f*y;v.trail+=.28f*z;}
            case PANDA -> {v.twist+=.19f*s*x;v.cant-=.29f*s*y;v.squeeze+=.43f*x;v.open+=.22f*(x+z);}
            case PIG -> {v.nod+=.27f*x+.14f*z;v.advance+=.82f*y;v.puff+=.53f*z;v.look+=.18f*s*y;}
            case POLAR_BEAR -> {v.lean-=.16f*x;v.lower-=1.01f*x-.61f*y;v.open+=.41f*y;v.twist+=.15f*s*z;}
            case RABBIT -> {v.puff+=.72f*x-.31f*y;v.squeeze+=.51f*x;v.lower-=.81f*y;v.cant+=.22f*s*z;}
            case RAVAGER -> {v.lean+=.19f*x;v.nod+=.25f*x-.19f*y;v.advance+=1.44f*y;v.twist+=.13f*s*z;}
            case SHEEP -> {v.puff+=.44f*z;v.cant+=.24f*s*z;v.lower+=.68f*x;v.squeeze+=.28f*y;}
            case SNIFFER -> {v.nod+=.33f*x+.12f*z;v.look+=.22f*s*z;v.advance+=1.14f*y;v.lower+=.72f*x;}
            case SPIDER -> {v.open+=.28f*y;v.look+=.27f*s*z;v.lean-=.17f*x;v.trail+=.27f*z;v.advance+=.84f*x;}
            case STRIDER -> {v.twist+=.21f*s*z;v.puff+=.42f*y;v.lean+=.13f*x;v.nod-=.19f*y;}
            case TURTLE -> {v.advance+=1.69f*y-1.62f*x;v.nod+=.21f*x;v.twist+=.11f*s*z;v.open+=.19f*y;}
            case WOLF -> {v.open+=.43f*x;v.puff-=.46f*y;v.nod+=.19f*x-.26f*y;v.trail+=.39f*z;}
        }
    }
}
