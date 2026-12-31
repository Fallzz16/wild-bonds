package dev.wildbonds.client;

import dev.wildbonds.persistence.Powers;
import dev.wildbonds.persistence.Family;
import dev.wildbonds.persistence.Lineages;

import dev.wildbonds.client.mixin.AnimalParts;
import dev.wildbonds.persistence.GroundMounts;
import dev.wildbonds.persistence.MountArmor;
import dev.wildbonds.persistence.Mutation;
import java.util.EnumMap;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Items;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

/** Reaproveita a pose já calculada pelo renderizador da espécie. Nenhuma junta compartilhada é alterada. */
public final class MutationModels {
    private static final String[] LEGS={"right_hind_leg","left_hind_leg","right_front_leg","left_front_leg",
                                        "right_mid_leg","left_mid_leg"};
    record Skin(ModelPart parts, RenderLayer layer) {}
    private static final EnumMap<Mutation,Skin> SKINS=new EnumMap<>(Mutation.class);

    private static final EnumMap<Mutation,Skin> NATURAL=new EnumMap<>(Mutation.class);
    private static Skin naturalSkin(Mutation form){
        return NATURAL.computeIfAbsent(form,m->{
            var model=switch(m){
                case ALTANEIRO -> SerranoParts.build();
                case GLACIARCA -> MontesParts.build();
                case CORALUME -> MarinhoParts.build();
                default -> throw new IllegalArgumentException(m.id);
            };
            String path=Lineages.variant(m.id).natural();
            var texture=Identifier.of("wildbonds","textures/entity/mutations/"+path+".png");
            return new Skin(MeshFinish.finish(model,texture),PigmentLayer.skin(texture));
        });
    }
    static Skin skin(Mutation form) {
        return SKINS.computeIfAbsent(form, m -> {
            ModelPart parts=switch (m) {
                case NOVELO -> NoveloParts.build();
                case CAPRIAO -> CapriaoParts.build();
                case MALHADO -> MalhadoParts.build();
                case JABUBOI -> JabuboiParts.build();
                case CUPIM -> CupimParts.build();
                case POMPOM -> PompomParts.build();
                case TORRESMO -> TorresmoParts.build();
                case COURACA -> CouracaParts.build();
                case PINTADO -> PintadoParts.build();
                case QUEIXADA -> QueixadaParts.build();
                case FLOCO -> FlocoParts.build();
                case BAMBUI -> BambuiParts.build();
                case QUELINA -> QuelinaParts.build();
                case AMANITA -> AmanitaParts.build();
                case CAMURCA -> CamurcaParts.build();
                case MIMOSO -> MimosoParts.build();
                case GOIABA -> GoiabaParts.build();
                case MERENGUE -> MerengueParts.build();
                case CAGADO -> CagadoParts.build();
                case CANELA -> CanelaParts.build();
                case RUAO -> RuaoParts.build();
                case DOMINO -> DominoParts.build();
                case CASCOTE -> CascoteParts.build();
                case BOREAL -> BorealParts.build();
                case SAMAMBAIA -> SamambaiaParts.build();
                case BISAO -> BisaoParts.build();
                case COGURSO -> CogursoParts.build();
                case DROMURSO -> DromursoParts.build();
                case FUCUDO -> FucudoParts.build();
                case MUSGOSO -> MusgosoParts.build();
                case PELUCIA -> PeluciaParts.build();
                case MALHA -> MalhaParts.build();
                case NAVALHA -> NavalhaParts.build();
                case NEVASCA -> NevascaParts.build();
                case TROTADORA -> TrotadoraParts.build();
                case BARRANCO -> BarrancoParts.build();
                case CARNEIRAO -> CarneiraoParts.build();
                case QUEBRANTA -> QuebrantaParts.build();
                case BRUMOSO -> BrumosoParts.build();
                case GELEIRO -> GeleiroParts.build();
                case ALGODAO -> AlgodaoParts.build();
                case CHIFRUDO -> ChifrudoParts.build();
                case TERRARIO -> TerrarioParts.build();
                case CAMPINO -> CampinoParts.build();
                case JAVARDO -> JavardoParts.build();
                case TONINHA -> ToninhaParts.build();
                case HIPOCAMPO -> HipocampoParts.build();
                case BOTO -> BotoParts.build();
                case ESPUMA -> EspumaParts.build();
                case SARGACO -> SargacoParts.build();
                case BRASINO -> BrasinoParts.build();
                case ALAZUL -> AlazulParts.build();
                case TROVAO -> TrovaoParts.build();
                case FOGUEIRA -> FogueiraParts.build();
                case GELEIRA -> GeleiraParts.build();
                case CARAMELO -> CarameloParts.build();
                case PIMENTA -> PimentaParts.build();
                case GUARDA -> GuardaParts.build();
                case BARRIGUDO -> BarrigudoParts.build();
                case PAQUINHA -> PaquinhaParts.build();
                case FAISCA -> FaiscaParts.build();
                case BIGORNA -> BigornaParts.build();
                case JAVRINA -> JavrinaParts.build();
                case TORRESMINHO -> TorresminhoParts.build();
                case COFRINHO -> CofrinhoParts.build();
                case FERRUGEM -> FerrugemParts.build();
                case SINO -> SinoParts.build();
                case ZANGAO -> ZangaoParts.build();
                case ALPACA -> AlpacaParts.build();
                case TASCO -> TascoParts.build();
                case SUSPIRO -> SuspiroParts.build();
                case TAMARA -> TamaraParts.build();
                case BRASEIRO -> BraseiroParts.build();
                case ZINABRE -> ZinabreParts.build();
                case PORCINI -> PorciniParts.build();
                case TRUFINHA -> TrufinhaParts.build();
                case CARAVANA -> CaravanaParts.build();
                case ORQUIDEA -> OrquideaParts.build();
                case PAVIO -> PavioParts.build();
                case TENAZ -> TenazParts.build();
                case MANGUE -> MangueParts.build();
                case MONTE -> MonteParts.build();
                case BASALTO -> BasaltoParts.build();
                case URUCUM -> UrucumParts.build();
                case JARDINEIRO -> JardineiroParts.build();
                case ESTOPA -> EstopaParts.build();
                case COTA -> CotaParts.build();
                case TRONCO -> TroncoParts.build();
                case CAPUCHO -> CapuchoParts.build();
                case OASIS -> OasisParts.build();
                case CANTEIRO -> CanteiroParts.build();
                case CALDEIRA -> CaldeiraParts.build();
                case ESCUDO -> EscudoParts.build();
                case ARIETE -> ArieteParts.build();
                case MALOCA -> MalocaParts.build();
                case ANEMONA -> AnemonaParts.build();
                case DUNA -> DunaParts.build();
                case REBITE -> RebiteParts.build();
                case MORSA -> MorsaParts.build();
                case QUILHA -> QuilhaParts.build();
                case DROMODONTE -> DromodonteParts.build();
                case FORTALEZA -> FortalezaParts.build();
                case MIRAGEM -> MiragemParts.build();
                case COURACADO -> CouracadoParts.build();
                case MAGMAURO -> MagmauroParts.build();
                case FORNALHA -> FornalhaParts.build();
                case GEISER -> GeiserParts.build();
                case SOLARCA -> SolarcaParts.build();
            case BOIADEIRO -> BoiadeiroParts.build();
                case VELUDO -> VeludoParts.build();
                case DUNARIO -> DunarioParts.build();
                case CERDOSO -> CerdosoParts.build();
                case BAMBURSO -> BambursoParts.build();
                case LANURSO -> LanursoParts.build();
                case CASCURSO -> CascursoParts.build();
                case ROCHEDO -> RochedoParts.build();
                case RUBROMBO -> RubromboParts.build();
                case CORNAMAR -> CornamarParts.build();
                case MARFIM -> MarfimParts.build();
                case FLORONTE -> FloronteParts.build();
                case TRUFAO -> TrufaoParts.build();
                case FIANDEIRA -> FiandeiraParts.build();
                case ARANQUEL -> AranquelParts.build();
                case BASTIAO -> BastiaoParts.build();
                case CABRANHA -> CabranhaParts.build();
                case CORALUME -> CoralumeParts.build();
                case URSABRASA -> UrsabrasaParts.build();
                case ALTANEIRO -> AltaneiroParts.build();
                case MUSGANTE -> MusganteParts.build();
                case ABISSAL -> AbissalParts.build();
                case COLOSSO -> ColossoParts.build();
                case INFEROCINO -> InferocinoParts.build();
                case GLACIARCA -> GlaciarcaParts.build();
                case MICELION -> MicelionParts.build();
                case EREMITA -> EremitaParts.build();
                case FERRABRAS -> FerrabrasParts.build();
                case MOSASSAURO, CACHARONTE, ARACNOLULA, RASGAMAR, NAUTILARCA ->
                    throw new IllegalArgumentException("Modelo marinho separado: " + m.id);
                default -> throw new IllegalArgumentException("Malha hereditária separada: "+m.id);
            };
            var texture=Identifier.of("wildbonds","textures/entity/mutations/"+m.id+".png");
            return new Skin(MeshFinish.finish(parts,texture),PigmentLayer.skin(texture));
        });
    }

    private final boolean natural;
    private final ModelPart parts;
    private final MatrixStack s;
    private VertexConsumer v;
    private final int light,overlay,metal;
    private final boolean saddled, fleece;
    private final Mutation form;
    private final CoatPreview coat;
    private final float active,pulse;
    private final EpicPose epic;
    private final Gaze gaze;
    private final float clock;
    private static final String[] FRONT={"frontRight","frontMiddle","frontLeft"};
    private static final String[] HIND={"hindRight","hindMiddle","hindLeft"};
    private static final String[] FOOT={"legRight","legMiddle","legLeft"};
    private final CompanionMotion.Frame motion;

    private MutationModels(Mutation form,MobEntity m,MatrixStack s,VertexConsumerProvider buffers,int light,int overlay) {
        natural=Family.natural(m)&&Lineages.variant(form.id)!=null;
        var skin=natural?naturalSkin(form):skin(form);
        this.form=form;
        coat=CoatPreview.forEntity(m);
        float delta=net.minecraft.client.MinecraftClient.getInstance().getRenderTickCounter().getTickDelta(false);
        active=Powers.pose(m,delta);
        pulse=active*MathHelper.sin((m.age+delta)*.37f);
        epic=EpicPose.of(m,delta);
        this.motion=CompanionMotion.current(m);
        this.clock=m.age+delta+(m.getUuid().hashCode()&63);
        this.gaze=Gaze.read(m,delta,motion,false);
        this.s=s;
        var buffer=buffers.getBuffer(skin.layer());
        this.v=form==Mutation.FERRABRAS ? buffer : new HybridSurfaces(buffer);
        this.light=light;
        this.overlay=overlay;
        this.parts=skin.parts();
        this.fleece=m instanceof net.minecraft.entity.passive.SheepEntity sheep && !sheep.isSheared();
        this.saddled=m instanceof AbstractHorseEntity horse ? horse.isSaddled() :
            m instanceof net.minecraft.entity.passive.PigEntity pig ? pig.isSaddled() :
            m instanceof net.minecraft.entity.passive.StriderEntity walker ? walker.isSaddled() : GroundMounts.saddled(m);
        var piece=MountArmor.equipped(m);
        metal=piece==null ? horseArmor(m) : switch(piece.material()) {
            case "gold" -> 0xffffca49;
            case "diamond" -> 0xff55ffff;
            case "dawn" -> 0xffffa638;
            case "tide" -> 0xff42d1be;
            case "netherite" -> 0xff796473;
            default -> 0xffeeffff;
        };
    }

    // A camada vanilla usa o corpo do cavalo comum. Ajusta a armadura
    // equipada no inventário do cavalo às placas do próprio híbrido.
    static int horseArmor(MobEntity m) {
        if (m.getType()!=EntityType.HORSE) return 0;
        var stack=m.getEquippedStack(EquipmentSlot.BODY);
        if (stack.isOf(Items.GOLDEN_HORSE_ARMOR)) return 0xffffca49;
        if (stack.isOf(Items.DIAMOND_HORSE_ARMOR)) return 0xff55ffff;
        if (stack.isOf(Items.IRON_HORSE_ARMOR)) return 0xffeeffff;
        if (stack.isOf(Items.LEATHER_HORSE_ARMOR))
            return 0xff000000 | DyedColorComponent.getColor(stack,DyedColorComponent.DEFAULT_COLOR);
        return 0;
    }

    public static boolean replaceHorseArmor(MobEntity m) {
        return !m.isBaby() && !m.isInvisible() && Mutation.of(m)!=null && horseArmor(m)!=0;
    }

    void part(String name) {
        var part=parts.getChild(name);
        if (form!=Mutation.FERRABRAS || active<=0 || !name.equals("frame")) {
            boolean ear=name.equals("earL")||name.equals("earR");
            if(ear){s.push();s.scale(1,coat.ear,1);}
            float emit=0;
            if(form==Mutation.SOLARCA)emit=epic.glow*.9f;
        if(form==Mutation.CORALUME)emit=epic.glow*(name.equals("reef")?1:name.equals("body")?.82f:.48f);
            if(form==Mutation.INFEROCINO||form==Mutation.ABISSAL)emit=epic.glow*.72f;
            int lit=emit>0?LightmapTextureManager.pack(Math.max((light>>4)&15,(int)(15*emit)),(light>>20)&15):light;
            part.render(s,v,lit,coat.overlay(name,overlay),coat.color(name));
            if(ear)s.pop();
            return;
        }
        // Cinco fileiras articuladas. Cada espinho gira com a própria base e a ponta.
        for (int i=FerrabrasParts.CREST;i<FerrabrasParts.CREST+30;i++) part.getChild("facet"+i).visible=false;
        try { part.render(s,v,light,overlay); }
        finally { for (int i=FerrabrasParts.CREST;i<FerrabrasParts.CREST+30;i++) part.getChild("facet"+i).visible=true; }
        for (int row=0;row<5;row++) {
            var base=part.getChild("facet"+(FerrabrasParts.CREST+row*6));
            s.push();
            pivot(0,base.pivotY,base.pivotZ,(2-row)*.103f*active+.014f*pulse,0,0);
            for (int j=0;j<6;j++) part.getChild("facet"+(FerrabrasParts.CREST+row*6+j)).render(s,v,light,overlay);
            s.pop();
        }
    }

    void glow(String name) {
        int tint=0xffffffff;
        if (active>0 && form==Mutation.FERRABRAS) {
            float heat=active*.84f+.15f*pulse;
            tint=0xffff0000 | ((255-(int)(heat*120))<<8) | (255-(int)(heat*200));
        }
        parts.getChild(name).render(s,v,LightmapTextureManager.MAX_LIGHT_COORDINATE,OverlayTexture.DEFAULT_UV,tint);
    }

    void plate(String name) {
        if (metal!=0) parts.getChild(name).render(s,EdgeMetal.on(v),light,overlay,metal);
    }

    private void body() {
        part("body");
        if(parts.hasChild("reef"))part("reef");
        if(parts.hasChild("humps"))part("humps");
        if(fleece && parts.hasChild("fleece")) part("fleece");
        plate("armor");
        if (parts.hasChild("stars")) glow("stars");
        if(form==Mutation.MUSGOSO) plume(1,9,.084f);
        if(form==Mutation.TERRARIO) plume(-15,11,.068f);
        if(parts.hasChild("tail") && form.base!=EntityType.HORSE && form.base!=EntityType.DOLPHIN){
            float y=form.base==EntityType.CAMEL?-9:form.base==EntityType.GOAT?-15:form.base==EntityType.PANDA?-1:1;
            float z=form.base==EntityType.CAMEL?4:form.base==EntityType.HOGLIN?13:form.base==EntityType.PANDA?13:form.base==EntityType.SNIFFER?20:form.base==EntityType.POLAR_BEAR?16:7;
            s.push();
            if(motion!=null) pivot(0,y,z,.10f*motion.step+.08f*motion.drift,.2f*motion.lean,.18f*motion.wave+.12f*motion.flutter);
            part("tail");
            s.pop();
        }
        if (form==Mutation.FLORONTE) plume(-15,8,.047f);
        if (form==Mutation.MUSGANTE) plume(-12,11,.056f);
        if (form==Mutation.EREMITA) plume(-20,10,.118f);
        if (saddled) part("saddle");
    }

    // Rotação em torno da raiz do adorno. Luzes e peças opacas partilham a junta.
    private void pivot(float x,float y,float z,float pitch,float yaw,float roll) {
        s.translate(x/16,y/16,z/16);
        s.multiply(RotationAxis.POSITIVE_Y.rotation(yaw));
        s.multiply(RotationAxis.POSITIVE_Z.rotation(roll));
        s.multiply(RotationAxis.POSITIVE_X.rotation(pitch));
        s.translate(-x/16,-y/16,-z/16);
    }

    private void plume(float y,float z,float flexibility) {
        s.push();
        if (motion!=null) {
            float pitch=flexibility*(motion.drift*.42f-motion.step-motion.land*1.6f);
            float roll=flexibility*(motion.flutter*.6f-motion.shift+motion.lean*1.2f);
            float bloom=switch (form) {
                case MICELION -> .26f*motion.echo+.12f*motion.wave;
                case MUSGANTE -> .15f*motion.echo;
                case EREMITA -> -.18f*motion.echo;
                default -> 0;
            };
            pivot(0,y,z,pitch+bloom,0,roll+.12f*motion.side*motion.signature);
        }
        part("plume");
        if (parts.hasChild("plumeLight")) glow("plumeLight");
        s.pop();
    }

    private void ears(float x,float y,float z) {
        for (int side=-1;side<=1;side+=2) {
            s.push();
            if (motion!=null) {
                float twitch=motion.ear*(side==motion.side?1:-.48f);
                float listen=(motion.look+.68f*motion.echo)*side;
                pivot(side*x,y,z,-.21f*twitch+.25f*motion.sleep,
                    side*(.19f*twitch+.24f*listen-.06f*motion.lean),
                    side*(.24f*twitch+.29f*motion.sleep+.045f*motion.step));
            }
            float listen=gaze.attention();
            float flick=.043f*MathHelper.sin(clock*.156f+side*.95f)*(1-gaze.closed());
            pivot(side*x,y,z,flick-.093f*listen,side*.11f*listen+gaze.x()*.087f,side*flick);
            part(side>0?"earL":"earR");
            s.pop();
        }
    }

    void face() {
        if (parts.hasChild("jewels")){
            s.push();
            if(form==Mutation.ALTANEIRO&&motion!=null)pivot(0,-10,0,-.20f*motion.ride,0,0);
            glow("jewels");s.pop();
        }
        var socket=parts.getChild("socket");
        boolean sideEye=socket.yaw!=0;
        float close=gaze.closed()*(form==Mutation.FERRABRAS?.81f:.95f);
        boolean luminous=!(natural||form.basic);
        // As fileiras auxiliares acompanham a contração da lente principal.
        var extra=parts.getChild("eyes");
        if(!extra.isEmpty()){
            s.push();
            s.translate(0,socket.pivotY*close/16,0);
            s.scale(1,1-close,1);
            if(luminous)glow("eyes");else part("eyes");
            s.pop();
        }
        boolean field=form.base==EntityType.COW||form.base==EntityType.MOOSHROOM||
            form.base==EntityType.PIG||form.base==EntityType.SHEEP||form.base==EntityType.GOAT||
            form.base==EntityType.STRIDER;
        boolean bull=form.base==EntityType.RAVAGER;
        float home=luminous?0:sideEye?-.12f:field?.145f:bull?-.155f:0;
        float travel=luminous?.165f:sideEye||field||bull?.072f:.132f;
        float vertical=luminous||field||bull||sideEye?.037f:.079f;
        for(int sign=-1;sign<=1;sign+=2) {
            s.push();
            if(sign<0)s.scale(-1,1,1);
            socket.rotate(s);
            s.scale(1,1-close,1);
            // O branco se recolhe até virar uma linha escura durante a piscada.
            if(close>.35f){
                int shade=255-(int)(230*MathHelper.clamp((close-.35f)/.53f,0,1));
                parts.getChild("orbit").render(s,v,light,overlay,0xff000000|shade*0x010101);
            }else if(luminous)glow("orbit");else part("orbit");
            if(close<.89f){
                float x=home+sign*travel*gaze.x();
                s.translate(x/16,gaze.y()*vertical/16,0);
                float focus=1+.022f*gaze.attention()-.08f*active;
                s.scale(focus,1,1);
                String pupil=sign>0?"focusL":"focusR";
                if(luminous)glow(pupil);
                else parts.getChild(pupil).render(s,v,light,overlay,coat.filter(sign));
            }
            s.pop();
        }
    }

    // Os dedos têm raízes próprias dentro da pata. O arco segue a junta real da passada.
    void supportedFoot(ModelPart joint,String name,float angle) {
        supportedFoot(joint,name,angle,1);
    }
    private void supportedFoot(ModelPart joint,String name,float angle,float contact) {
        var original=v;
        if (motion!=null && motion.gait!=null)
            v=motion.gait.limb(v,s,GroundGait.index(motion.source,joint),parts.getChild(name),contact);
        try {
            foot(name,motion!=null && motion.gait!=null?motion.gait.toeAngle(joint,angle):angle);
            plate("guard");
        } finally { v=original; }
    }

    private void foot(String limb,float angle) {
        part(limb);
        String[] row=switch(limb){case "front"->FRONT;case "hind"->HIND;default->FOOT;};
        if(!parts.hasChild(row[1]))return;
        float rest=motion==null?0:motion.down;
        float load=motion==null?0:MathHelper.clamp(motion.land+.36f*motion.press,0,1);
        float lift=MathHelper.clamp(-angle,0,1)*(1-rest);
        float weight=MathHelper.clamp(angle,0,1)*(1-rest);
        for(int i=0;i<3;i++){
            var toe=parts.getChild(row[i]);
            float twitch=MathHelper.sin(clock*.124f-.61f*i);
            float bend=-.036f-.017f*twitch-.23f*lift+.058f*weight-.17f*active-.08f*rest;
            float spread=(1-i)*(.026f+.092f*load+.075f*weight+.072f*active+.018f*twitch);
            if(form==Mutation.FERRABRAS) bend*=.57f;
            s.push();
            pivot(toe.pivotX,toe.pivotY,toe.pivotZ,bend,spread,0);
            toe.render(s,v,light,overlay);
            s.pop();
        }
    }

    // Cada gesto é aplicado na raiz da cabeça para levar olhos, elmo e chifres junto.
    private void signature() {
        if (motion==null) return;
        var note=motion.accent;
        var detail=motion.detail();
        if(detail!=null){
            float k=1-.83f*motion.ride;
            s.translate(0,k*(detail.lower+.33f*detail.squeeze)/16,0);
            pivot(0,0,0,.18f*k*detail.lean,0,.23f*k*detail.twist);
        }
        if(note.pitch!=0 || note.yaw!=0 || note.roll!=0)pivot(0,0,0,note.pitch,note.yaw,note.roll);
        if(note.stretch!=0)s.translate(0,0,-note.stretch/16);
        // As aranhas são desenhadas fora do caminho de ModelPart da cabeça.
        if(form.base==EntityType.SPIDER) {
            var hit=motion.action;
            pivot(0,0,0,.16f*hit.brace-.20f*hit.contact+.065f*hit.recover,
                .13f*hit.swingSide()*hit.contact,0);
        }
        float a=motion.signature,b=motion.echo,w=motion.wave,k=motion.side;
        switch (form) {
            case BASTIAO -> pivot(0,0,0,.21f*a-.16f*b,.09f*w,0);      // baixa e ergue a guarda
            case COLOSSO -> pivot(0,0,0,-.13f*b,k*(.31f*a-.3f*b),.085f*w);
            case CABRANHA -> pivot(0,0,0,-.27f*a+.16f*b,.11f*w,.12f*k*b);
            case MICELION -> pivot(0,0,0,.125f*w,-.11f*k*b,.16f*k*a);
            case URSABRASA -> pivot(0,0,0,-.29f*a+.14f*b,.09f*w,-.07f*b);
            case GLACIARCA -> pivot(0,0,0,.09f*b,.32f*k*b,.26f*k*a);
            case ALTANEIRO -> pivot(0,0,0,-.24f*a+.12f*b,.17f*k*b,.07f*w);
            case INFEROCINO -> pivot(0,0,0,.19f*a,.26f*w,.12f*w);
            case MUSGANTE -> pivot(0,0,0,.24f*a+.07f*w,.17f*k*b,0);
            case EREMITA -> pivot(0,0,0,-.21f*b,.34f*k*(a-b),-.1f*k*a);
            case CORALUME -> pivot(0,0,0,-.13f*a,.2f*k*b,.19f*k*a);
            case ABISSAL -> pivot(0,0,0,.19f*a,-.18f*k*b,.08f*w);
            case BOIADEIRO, SOLARCA, DUNARIO -> pivot(0,0,0,-.16f*a+.1f*b,.13f*k*b,.036f*w);
            case VELUDO, CERDOSO -> pivot(0,0,0,.17f*a-.06f*b,.12f*w,-.11f*k*b);
            case LANURSO, BAMBURSO, CASCURSO -> pivot(0,0,0,.11f*b,.18f*k*b,.14f*k*a);
            case ROCHEDO, RUBROMBO -> pivot(0,0,0,.21f*a-.14f*b,k*.14f*b,.04f*w);
            case FLORONTE, TRUFAO -> pivot(0,0,0,.17f*a+.08f*w,.09f*k*b,0);
            case FIANDEIRA, ARANQUEL -> pivot(0,0,0,-.12f*b,.11f*w,.12f*k*a);
            case CORNAMAR, MARFIM -> pivot(0,0,0,-.12f*a,.13f*k*b,.135f*k*a);
            case DROMODONTE -> pivot(0,-4,-3,.14f*a-.09f*b,k*.08f*b,.035f*w);
            case FORTALEZA -> pivot(0,-5,-4,.067f*a,.081f*k*b,.023f*w);
            case MIRAGEM -> pivot(0,-5,-4,-.14f*b,.12f*k*a,.057f*w);
            case MAGMAURO, COURACADO -> pivot(0,0,0,.21f*a-.14f*b,k*.11f*b,.055f*w);
            case GEISER -> pivot(0,0,0,-.13f*a,.12f*k*b,.18f*w);
            case FERRABRAS -> {} // Juntas próprias no FerrabrasModel
            default -> {
                if(form.base==EntityType.RAVAGER) pivot(0,0,0,.21f*a-.14f*b,k*.14f*b,.04f*w);
                else if(form.base==EntityType.SNIFFER) pivot(0,0,0,.17f*a+.08f*w,.09f*k*b,0);
                else if(form.base==EntityType.DOLPHIN) pivot(0,0,0,-.12f*a,.13f*k*b,.135f*k*a);
                else if(form.base==EntityType.GOAT) pivot(0,-7,-6,-.18f*a+.13f*b,.14f*k*b,.12f*w);
                else if(form.base==EntityType.PIG) pivot(0,0,0,.18f*a+.07f*w,-.11f*k*b,.09f*k*a);
                else if(form.base==EntityType.COW) pivot(0,0,0,.19f*a,.15f*k*b,-.07f*w);
                else if(form.base==EntityType.HORSE) pivot(0,0,0,-.15f*a+.1f*b,.12f*k*b,.043f*w);
                else pivot(0,0,0,.11f*b,.16f*k*b,.13f*k*a);
            }
        }
    }

    private void head() {
        signature();
        if(epic!=EpicPose.STILL) pivot(0,0,0,epic.nod,epic.look,epic.cant);
        else if (active>0 && (natural || form.basic)) pivot(0,0,0,-.26f*active+.046f*pulse,0,0);
        part("head");
        if(parts.hasChild("matureHead")){
            s.push();
            if(form==Mutation.ALTANEIRO&&motion!=null)pivot(0,-10,0,-.20f*motion.ride,0,0);
            part("matureHead");s.pop();
        }
        face();
        switch (form) {
            case FIANDEIRA -> ears(4.8f,-3,.6f);
            case CABRANHA -> ears(5,-2.6f,2.5f);
            case MICELION -> ears(4.7f,-1,.5f);
            case ALTANEIRO, BOIADEIRO, VELUDO, DUNARIO, CERDOSO -> ears(2.4f,-10,3);
            case INFEROCINO -> ears(3,-10,2.3f);
            case GLACIARCA, BAMBURSO, LANURSO, CASCURSO -> ears(3.5f,-4,1);
            case URSABRASA -> ears(3.5f,-3,2);
            case MUSGANTE, FLORONTE, TRUFAO -> ears(7,-9,-5);
            case EREMITA -> ears(5,-8,-1.5f);
            default -> {
                if(parts.hasChild("earL")){
                    if(form.base==EntityType.GOAT) ears(3,-9,-5);
                    else if(form.base==EntityType.SNIFFER) ears(7,-9,-5);
                    else if(form.base==EntityType.HORSE) ears(2.4f,-10,3);
                    else if(form.base==EntityType.PANDA) ears(5,-4,0);
                    else if(form.base==EntityType.CAMEL) ears(3,-21,-9);
                    else if(form.base==EntityType.HOGLIN) ears(6,-2,-4);
                    else if(form.base==EntityType.RAVAGER) ears(7,-16,-3);
                    else if(form.base==EntityType.TURTLE) ears(3,-2,-2);
                    else if(form.base==EntityType.SHEEP) ears(3,-3,-1);
                    else if(form.base==EntityType.COW||form.base==EntityType.MOOSHROOM) ears(4,-3,-3);
                    else if(form.base==EntityType.PIG) ears(3,-4,-3);
                    else ears(3.5f,-4,1);
                }
            }
        }
        if (form==Mutation.ABISSAL) {
            s.push();
            if (motion!=null) pivot(0,-4,-1,.098f*motion.drift-.18f*motion.walk+.36f*motion.echo,
                .16f*motion.flutter,.18f*motion.lean+.11f*motion.breath);
            part("lure");
            glow("lureLight");
            s.pop();
        }
        if (parts.hasChild("veil")) {
            s.push();
            if(motion!=null){
                float drift=.061f*motion.flutter+.075f*motion.drift+.052f*motion.wave;
                if(form==Mutation.MIRAGEM) pivot(0,-15,-11,drift,.064f*motion.step,.038f*motion.lean);
                else pivot(0,form==Mutation.GEISER?1:5,-4,drift,.055f*motion.wave,.04f*motion.step);
            }
            part("veil");
            s.pop();
        }
        if (parts.hasChild("mane")) {
            s.push();
            if (motion!=null) pivot(0,-7,5,.046f*motion.flutter-.061f*motion.walk-.17f*motion.echo,
                .081f*motion.lean+.053f*motion.shift,.065f*motion.flutter);
            part("mane");
            if(parts.hasChild("maneLight")) glow("maneLight");
            s.pop();
        }
        plate("helmet");
        if (saddled && parts.hasChild("bridle")) part("bridle");
    }

    private void joint(ModelPart parent,String child,String name) {
        if (!parent.hasChild(child)) return;
        s.push();
        parent.getChild(child).rotate(s);
        part(name);
        if(name.equals("beak") && parts.hasChild("beard"))part("beard");
        s.pop();
    }

    static boolean customEquipment(MobEntity m) {
        var form=Mutation.of(m);
        return form!=null && form.base!=EntityType.SPIDER;
    }

    // Só troca o corpo se a árvore de articulações for compatível com a da espécie.
    public static boolean draw(MobEntity m,EntityModel<?> model,MatrixStack matrices,
                               VertexConsumerProvider buffers,int light,int overlay,float delta) {
        var form=Mutation.of(m);
        if (form==null || form.base==EntityType.SPIDER || m.isBaby() || m.isInvisible()) return false;
        if(form==Mutation.GLACIARCA && !Family.natural(m) && model instanceof AnimalParts animal){
            GlacierModel.adult(m,animal,matrices,buffers,light,overlay,delta);
            return true;
        }
        if(RelicModels.matches(form.id)){
            RelicModels.adult(m,form.id,matrices,buffers,light,overlay,delta);
            return true;
        }
        var line=Lineages.expanded(form.id);
        if(line!=null){
            HeritagePose.adult(line,m,matrices,buffers,light,overlay,delta,null);
            return true;
        }
        var epic = dev.wildbonds.persistence.MarineEpic.of(m);
        if (epic != null) {
            matrices.push();
            // Centro em 3,7/16. O topo do couro em 6,7/16 completa a altura da sela do golfinho.
            matrices.translate(0, 20.3f / 16, 0);
            if (!m.hasPassengers()) {
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(m.getPitch(delta) * .36f));
            }
            MarineModels.draw(epic, m, matrices, buffers, light, overlay, delta);
            matrices.pop();
            return true;
        }
        if (form.base==EntityType.HOGLIN || form.base==EntityType.POLAR_BEAR || form.base==EntityType.HORSE || form.base==EntityType.COW
                || form.base==EntityType.TURTLE || form.base==EntityType.MOOSHROOM || form.base==EntityType.SHEEP
                || form.base==EntityType.PANDA || form.base==EntityType.GOAT || form.base==EntityType.PIG) {
            if (!(model instanceof AnimalParts animal)) return false;
            var heads=animal.wildbonds$heads().iterator();
            var joints=animal.wildbonds$body().iterator();
            if (!heads.hasNext() || !joints.hasNext()) return false;
            var render=new MutationModels(form,m,matrices,buffers,light,overlay);
            matrices.push();
            render.epic.root(matrices,form==Mutation.URSABRASA?12:6);
            render.quadruped(form.base==EntityType.HORSE,heads.next(),joints,m,delta);
            matrices.pop();
            return true;
        }
        if (!(model instanceof SinglePartEntityModel<?> single)) return false;
        ModelPart root=single.getPart();
        if (form.base==EntityType.SNIFFER) {
            if (!root.hasChild("bone") || !root.getChild("bone").hasChild("body")) return false;
        } else if (!root.hasChild("body")) return false;
        if (form.base==EntityType.RAVAGER && !root.hasChild("neck")) return false;
        if (form.base==EntityType.CAMEL && !root.getChild("body").hasChild("head")) return false;
        if (form.base==EntityType.STRIDER && !(root.hasChild("right_leg") && root.hasChild("left_leg"))) return false;
        if (form==Mutation.FERRABRAS && !(root.hasChild("head") && root.hasChild("right_arm")
            && root.hasChild("left_arm") && root.hasChild("right_leg") && root.hasChild("left_leg"))) return false;
        var render=new MutationModels(form,m,matrices,buffers,light,overlay);
        matrices.push();
        root.rotate(matrices);
        render.epic.root(matrices,form.base==EntityType.DOLPHIN?20:2);
        switch (form) {
            case FERRABRAS -> new FerrabrasModel(render,matrices).draw(m,root,delta);
            case DROMODONTE, FORTALEZA, MIRAGEM -> render.camel(root);
            case FORNALHA -> render.furnace(root,m.age+delta);
            case BASTIAO, COLOSSO, ROCHEDO, RUBROMBO,
                 BARRANCO, CARNEIRAO, QUEBRANTA, BRUMOSO, GELEIRO,
                 MANGUE, MONTE, BASALTO -> render.ravager(root,form==Mutation.COLOSSO);
            case CORALUME, ABISSAL, CORNAMAR, MARFIM,
                 TONINHA, HIPOCAMPO, BOTO, ESPUMA, SARGACO,
                 MALOCA, ANEMONA, DUNA, REBITE, MORSA, QUILHA, GEISER -> render.dolphin(root.getChild("body"),m,delta,form==Mutation.ABISSAL);
            case MUSGANTE, EREMITA, FLORONTE, TRUFAO,
                 ALGODAO, CHIFRUDO, TERRARIO, CAMPINO, JAVARDO,
                 URUCUM, JARDINEIRO, TRONCO -> render.sniffer(root.getChild("bone"),form==Mutation.EREMITA);
            default -> throw new IllegalStateException(form.id);
        }
        matrices.pop();
        return true;
    }

    private void quadruped(boolean horse,ModelPart skull,java.util.Iterator<ModelPart> joints,net.minecraft.entity.mob.MobEntity mob,float delta) {
        s.push();
        skull.rotate(s);
        var scene=dev.wildbonds.persistence.FirstSteps.of(mob);
        if(scene!=null && scene.growing()) GrowthView.head(s,scene.time(mob,delta));

        head();
        s.pop();
        var trunk=joints.next();
        s.push();
        if (form.base==EntityType.POLAR_BEAR) BearArmorLayer.align(s,trunk);
        else {
            trunk.rotate(s);
            if (!horse && form.base!=EntityType.GOAT && form.base!=EntityType.HOGLIN) s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90));
        }

        body();
        if (horse && trunk.hasChild("tail")) {
            s.push();
            trunk.getChild("tail").rotate(s);
            pivot(0,0,0,epic.tail,0,.15f*epic.tail);
            part("tail");
            if (parts.hasChild("embers")) glow("embers");
            s.pop();
        }
        s.pop();
        for (int i=0;i<4 && joints.hasNext();i++) {
            s.push();
            var limb=joints.next();
            limb.rotate(s);
            boolean scrape=(form==Mutation.ALTANEIRO && i==0)||(form==Mutation.INFEROCINO && i==2);
            float angle=i<2?epic.hind:epic.fore;
            if(form==Mutation.URSABRASA||scrape||form==Mutation.INFEROCINO && i<2){
                s.translate(0,scrape?-epic.scrape*.085f:0,0);
                pivot(0,0,0,angle,0,(i%2==0?-1:1)*.16f*epic.crest);
            }
            float release=scrape?epic.scrape:form==Mutation.URSABRASA?(i>=2?epic.crest:epic.flight):
                form==Mutation.INFEROCINO&&i<2?Math.abs(epic.hind):0;
            if (horse) s.translate((i%2==0?1:-1)/16f,0,0);
            // As nadadeiras se estendem para fora do pivô, ao contrário das patas verticais.
            if (form.base==EntityType.TURTLE && i%2==0) s.scale(-1,1,1);
            supportedFoot(limb,(i<2) != (form.base==EntityType.HOGLIN)?"hind":"front",limb.pitch,1-release);
            s.pop();
        }
    }

    private void feet(ModelPart root,boolean six) {
        for (int i=0;i<(six?6:4);i++) {
            if (!root.hasChild(LEGS[i])) continue;
            s.push();
            root.getChild(LEGS[i]).rotate(s);
            if(epic.flight>0)pivot(0,0,0,i<2?epic.hind:epic.fore,0,0);
            supportedFoot(root.getChild(LEGS[i]),six?"leg":i<2?"hind":"front",root.getChild(LEGS[i]).pitch,1-epic.flight);
            s.pop();
        }
    }

    private void camel(ModelPart root) {
        s.push();
        var trunk=root.getChild("body");
        trunk.rotate(s);
        body();
        trunk.getChild("head").rotate(s);
        head();
        s.pop();
        feet(root,false);
    }

    private void furnace(ModelPart root,float time) {
        s.push();
        root.getChild("body").rotate(s);
        if(motion!=null) {
            var a=motion.accent;
            pivot(0,0,0,a.pitch*.45f,a.yaw*.55f,a.roll*.4f);
        }
        body();
        face();
        float lift=.075f*MathHelper.sin(time*.13f)+(motion==null?0:.16f*motion.flutter+.1f*motion.step);
        for(int sign=-1;sign<=1;sign+=2){
            s.push();
            pivot(sign*8,0,0,.04f*MathHelper.cos(time*.16f),0,sign*lift);
            part(sign<0?"fanR":"fanL");
            s.pop();
        }
        s.pop();
        for(int sign=-1;sign<=1;sign+=2){
            s.push();
            var joint=root.getChild(sign<0?"right_leg":"left_leg");
            joint.rotate(s);
            supportedFoot(joint,"leg",joint.pitch);
            s.pop();
        }
    }

    private void ravager(ModelPart root,boolean fortress) {
        s.push();
        root.getChild("body").rotate(s);
        s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90));
        body();
        s.pop();
        var neck=root.getChild("neck");
        s.push();
        neck.rotate(s);
        if(epic.crest>0)s.translate(0,.09f*epic.crest,(fortress?-.16f:-.06f)*epic.crest);
        part("neck");
        if (neck.hasChild("head")) {
            neck.getChild("head").rotate(s);
            head();
            for (int side=-1;side<=1;side+=2) {
                s.push();
                s.translate(side*(fortress?10.15f:9.35f)/16,(fortress?-15f:-14f)/16,-8f/16);
                s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-side*(fortress?41-25*epic.crest:16+39*epic.crest)));
                part("horn");
                s.pop();
            }
        }
        s.pop();
        feet(root,false);
    }

    private void dolphin(ModelPart trunk,MobEntity m,float delta,boolean abyss) {
        float time=m.age+delta;
        float swim=motion==null?time*.23f:motion.swim;
        float water=motion==null?(m.isTouchingWater()?1:0):MathHelper.clamp(motion.water,0,1);
        float support=abyss && !dev.wildbonds.persistence.MountSkills.airborne(m)?1-water:0;
        s.push();
        trunk.rotate(s);
        if (support>0) {
            // Compensa a ondulação de nado do modelo base ao firmar as patas.
            s.multiply(RotationAxis.POSITIVE_X.rotation(-trunk.pitch*support));
        }
        body();
        if (trunk.hasChild("head")) {
            s.push();
            trunk.getChild("head").rotate(s);
            head();
            s.pop();
        }
        if (trunk.hasChild("tail")) {
            s.push();
            var tail=trunk.getChild("tail");
            tail.rotate(s);
            part("tail");
            plate("guard");
            if(tail.hasChild("tail_fin")){
                var tip=tail.getChild("tail_fin");
                pivot(tip.pivotX,tip.pivotY,tip.pivotZ,
                    water*(.074f+.081f*active)*MathHelper.sin(swim-1.18f),0,.057f*water*gaze.x());
                joint(tail,"tail_fin","fluke");
            }
            s.pop();
        }
        s.pop();
        if (support>.001f) {
            walkFins(m,delta,support);
            return;
        }
        trunk.rotate(s);
        float power=motion==null?1:(.55f+.82f*motion.travel)*(1-.78f*motion.sleep);
        float trim=motion==null?0:10*motion.vertical-6*motion.surface
            +14*motion.action.brace-9*motion.action.contact;
        power+=active*(abyss?1.4f:.7f);
        float bank=motion==null?0:motion.lean*12;
        if (abyss) {
            // Os quatro pares de nadadeiras percorrem a mesma onda com atraso progressivo.
            for (int i=0;i<4;i++) {
                float wave=MathHelper.sin(swim-i*.93f);
                for (int side=-1;side<=1;side+=2) {
                    s.push();
                    s.translate(side*3.8f/16,-2f/16,(.6f+3.6f*i)/16);
                    s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(side*(8+trim+wave*14*power)+bank));
                    s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-side*(i*12-14+wave*4*power)));
                    float size=1-.105f*i;
                    s.scale(size,size,size);
                    part(side<0?"finR":"finL");
                    s.pop();
                }
            }
            return;
        }
        float beat=12+trim+MathHelper.sin(swim)*11*power+(motion==null?0:29*motion.echo);
        for (int side=-1;side<=1;side+=2) {
            s.push();
            s.translate(side*3.7f/16,-1.5f/16,2f/16);
            s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(side*beat+bank));
            part(side<0?"finR":"finL");
            s.pop();
        }
    }

    // A mesma cadeia de oito apoios da aranha se dobra em nadadeiras durante a imersão.
    private void walkFins(MobEntity m,float delta,float land) {
        var legs=new WallGait.Chain[8];
        WallGait.sample(m).pose(m,delta,legs);
        s.push();
        s.translate(0,1.501,0);
        for (int i=0;i<8;i++) {
            var leg=legs[i];
            double side=(i&1)==0?-1:1;
            double wave=Math.sin((motion==null?(m.age+delta)*.24:motion.swim)-i/2*.93);
            double angle=Math.toRadians(8+wave*12);
            double sweep=Math.toRadians(i/2*12-14+wave*4);
            Vec3d hip=leg.hip();
            Vec3d mid=hip.add(.36*side*Math.cos(sweep),.05-.35*Math.sin(angle),-.36*Math.sin(sweep))
                .lerp(leg.knee(),land);
            Vec3d end=hip.add(.81*side*Math.cos(sweep+.34),-.04-.76*Math.sin(angle),-.81*Math.sin(sweep+.34))
                .lerp(leg.ankle(),land);
            Vec3d tip=hip.add(.98*side*Math.cos(sweep+.53),-.08-.89*Math.sin(angle),-.98*Math.sin(sweep+.53))
                .lerp(leg.tip(),land);
            IronSpiderModel.segment(FinBones.upper,6,hip,mid,1,s,v,light,overlay);
            IronSpiderModel.segment(FinBones.blade,8,mid,end,1,s,v,light,overlay);
            IronSpiderModel.segment(FinBones.claw,3,end,tip,1,s,v,light,overlay);
            s.push();
            s.translate(mid.x,-mid.y,-mid.z);
            FinBones.joint.render(s,v,light,overlay);
            FinBones.light.render(s,v,LightmapTextureManager.MAX_LIGHT_COORDINATE,OverlayTexture.DEFAULT_UV);
            s.pop();
        }
        s.pop();
    }

    private void sniffer(ModelPart bone,boolean camel) {
        bone.rotate(s);
        var trunk=bone.getChild("body");
        s.push();
        trunk.rotate(s);
        body();
        if (trunk.hasChild("head")) {
            var skull=trunk.getChild("head");
            skull.rotate(s);
            // A cabeça e as duas partes do focinho sobem juntas com o pescoço alongado.
            if (camel) s.translate(0,-10f/16,-4f/16);
            head();
            joint(skull,"lower_beak","beak");
            joint(skull,"nose","nose");
        }
        s.pop();
        feet(bone,true);
    }

    // Os híbridos de aranha recebem as mesmas quatro juntas de cada perna.
    static void spider(Mutation form,SpiderEntity spider,WallGait.Chain[] legs,MatrixStack s,VertexConsumerProvider buffers,
                         int light,int overlay,float time,float yaw,float pitch) {
        var line=Lineages.expanded(form.id);
        if(line!=null){
            float delta=net.minecraft.client.MinecraftClient.getInstance().getRenderTickCounter().getTickDelta(false);
            HeritagePose.adult(line,spider,s,buffers,light,overlay,delta,legs);
            return;
        }
        var render=new MutationModels(form,spider,s,buffers,light,overlay);
        float breath=render.motion==null?MathHelper.sin(time*.125f+spider.getId()):render.motion.breath;
        s.push();
        s.translate(0,1.501,0);
        s.push();
        render.epic.root(s,-9);
        render.part("body");
        if (render.saddled) render.part("saddle");
        s.push();
        s.translate(0,(-9.8f-.18f*breath)/16,10.8f/16);
        s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(1.6f*breath));
        if(form==Mutation.CABRANHA)pivotAbdomen(s,render.epic.crest);
        if(form==Mutation.MICELION){
            float w=render.epic.crest;
            s.scale(1+.094f*w,1+.13f*w,1+.056f*w);
            s.multiply(RotationAxis.POSITIVE_Z.rotation(.017f*MathHelper.sin(time*.151f)));
        }
        render.part("abdomen");
        if(render.parts.hasChild("sprouts"))render.part("sprouts");
        render.plate("armor");
        if(render.parts.hasChild("stars")) render.glow("stars");
        if (form==Mutation.MICELION) render.plume(-6,4,.096f);
        s.pop();
        s.push();
        s.translate(0,(-8.65f+.15f*breath)/16,-10.65f/16);
        s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(MathHelper.clamp(yaw*.37f,-19,19)));
        s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(MathHelper.clamp(pitch*.28f,-10,7)));
        render.head();
        s.pop();
        s.pop();
        for (int i=0;i<legs.length;i++) {
            var leg=legs[i];
            float width=i>=6 ? .97f : .83f;
            IronSpiderModel.segment(render.parts.getChild("upper"),8,leg.hip(),leg.knee(),width,s,render.v,light,render.coat.pigment(overlay));
            IronSpiderModel.segment(render.parts.getChild("shin"),12,leg.knee(),leg.ankle(),width,s,render.v,light,render.coat.pigment(overlay));
            IronSpiderModel.segment(render.parts.getChild("toe"),2,leg.ankle(),leg.tip(),width,s,render.v,light,render.coat.pigment(overlay));
            var knee=leg.knee();
            s.push();
            s.translate(knee.x,-knee.y,-knee.z);
            s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(i%2==0?-22:22));
            s.scale(width,width,width);
            render.part("knee");
            render.plate("guard");
            s.pop();
        }
        s.pop();
    }

    private static void pivotAbdomen(MatrixStack s,float shake){
        s.translate(shake*.11f,0,0);
        s.multiply(RotationAxis.POSITIVE_Y.rotation(.31f*shake));
        s.multiply(RotationAxis.POSITIVE_Z.rotation(-.14f*shake));
    }

    static void fists(MobEntity m,MatrixStack s,VertexConsumerProvider.Immediate buffers,
                      int light,HarvestMotion.Beat beat,float delta) {
        var skin=new MutationModels(Mutation.FERRABRAS,m,s,buffers,light,OverlayTexture.DEFAULT_UV);
        new FerrabrasModel(skin,s).hands(beat,m.age+delta);
        buffers.draw(skin(Mutation.FERRABRAS).layer());
    }

    static void charge(Mutation form,MobEntity m,MatrixStack s,VertexConsumerProvider.Immediate buffers,
                       int light,HarvestMotion.Beat beat) {
        var render=new MutationModels(form,m,s,buffers,light,OverlayTexture.DEFAULT_UV);
        float f=beat.force();
        for (int side=-1;side<=1;side+=2) {
            s.push();
            s.translate(side*(.36f-.075f*f)+.038f*beat.sweep(),-.367f+.088f*f,-.49f-.14f*f);
            s.multiply(RotationAxis.POSITIVE_Y.rotation(-side*.15f));
            s.multiply(RotationAxis.POSITIVE_X.rotation(.08f+.33f*f));
            s.scale(-.268f,-.268f,.268f);
            render.part("horn");
            s.pop();
        }
        buffers.draw(skin(form).layer());
    }
}
