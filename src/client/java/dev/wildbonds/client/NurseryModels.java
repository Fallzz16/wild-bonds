package dev.wildbonds.client;

import dev.wildbonds.persistence.*;
import java.util.*;
import static dev.wildbonds.client.ShellView.bell;
import static dev.wildbonds.client.ShellView.ease;
import net.minecraft.client.model.*;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;

/** Silhuetas juvenis. A carapaça, barbatanas e patas se articulam em torno do tronco. */
public final class NurseryModels {
    // Um cubo sem filhos ou transformação local. A pilha do chamador fica intocada.
    private static final ModelPart.Cuboid BOX=((dev.wildbonds.client.mixin.PartCubes)(Object)boxMesh()).wildbonds$cubes().getFirst();
    private static final ThreadLocal<MatrixStack> SCRATCH=ThreadLocal.withInitial(MatrixStack::new);

    static void box(MatrixStack s,VertexConsumer v,int light,int overlay,int color,
                    float x,float y,float z,float w,float h,float l) {
        // Na escala uniforme preserve inclusive a opção de normalização da matriz de origem.
        if(Math.abs(w)==Math.abs(h) && Math.abs(h)==Math.abs(l)) {
            s.push();
            s.translate(x,y,z);
            s.scale(w,h,l);
            BOX.renderCuboid(s.peek(),v,light,overlay,color);
            s.pop();
            return;
        }
        // Escalas não uniformes sempre ativam a normalização em MatrixStack.scale.
        var work=SCRATCH.get();
        var local=work.peek();
        var parent=s.peek();
        local.getPositionMatrix().set(parent.getPositionMatrix()).translate(x,y,z);
        local.getNormalMatrix().set(parent.getNormalMatrix());
        work.scale(w,h,l);
        BOX.renderCuboid(local,v,light,overlay,color);
    }
    static final RenderLayer LAYER=RenderLayer.getEntityCutoutNoCull(Identifier.ofVanilla("textures/block/white_concrete.png"));
    private static ModelPart boxMesh(){
        var data=new ModelData();
        data.getRoot().addChild("piece",ModelPartBuilder.create().uv(0,0).cuboid(-4,-4,-4,8,8,8),ModelTransform.NONE);
        return TexturedModelData.of(data,32,16).createModel().getChild("piece");
    }
    private final MatrixStack s;
    private VertexConsumer v;
    private final VertexConsumer base;
    private final VertexConsumerProvider buffers;
    private final int light,pattern;
    private final float time;
    private final Gaze gaze;
    private final CompanionMotion.Frame dream;
    private final float sleep;
    private static final int MILK=0xfff2d5, DARK=0x242032;
    private NurseryModels(MatrixStack s,VertexConsumerProvider buffers,int light,float t,int pattern,Gaze gaze,CompanionMotion.Frame dream){
        this.buffers=buffers;
        this.dream=dream;
        sleep=dream==null?0:dream.sleep;
        this.gaze=gaze;
        this.s=s;
        var buffer=buffers.getBuffer(LAYER);
        this.v=base=gaze==null ? buffer : new HybridSurfaces(buffer);
        this.light=light; this.time=t;this.pattern=pattern;
    }
    private void block(int color,double x,double y,double z,double w,double h,double l){
        box(s,v,light,OverlayTexture.DEFAULT_UV,0xff000000|color,(float)x,(float)y,(float)z,
            (float)w*2,(float)h*2,(float)l*2);
    }
    private void joint(double x,double y,double z,double pitch,double roll){
        s.push(); s.translate(x,y,z); s.multiply(RotationAxis.POSITIVE_X.rotation((float)pitch));
        s.multiply(RotationAxis.POSITIVE_Z.rotation((float)roll));
    }
    private float pet=-1,newborn=-100,growing=-1;
    private boolean cap;

    private void hatch(float t) {
        int ink=shellColor();
        if(t<0) {
            float nudge=bell(-35,-24,t)-bell(-25,-15,t)+bell(-15,-6,t);
            float shake=ease(-26,-5,t),squash=.08f*nudge-.25f*bell(-8,0,t);
            float kick=bell(-32,-25,t)+bell(-21,-15,t)+1.4f*bell(-13,-7,t);
            s.translate(0,1.35*kick+.5*Math.abs(nudge),0);
            s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(14*nudge+shake*7*MathHelper.sin(t*1.79f)));
            s.scale(1-squash*.45f,1+squash,1-squash*.45f);
            egg();
            for(int face=0;face<4;face++){
                s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90));
                for(int j=0;j<7;j++) {
                    if(t< -27+8*(j/3)+face*.45) continue;
                    s.push();
                    s.translate(-2.46+j*.82,5.81,-5.67);
                    s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees((j%2==0?-1:1)*32));
                    block(0x66403b,0,0,0,1.1,.23,.12);
                    s.pop();
                }
                if(t>=-9) {
                    block(0x714439,-.37,6.89,-5.69,.25,1.79,.12);
                    block(0x714439,.08,7.73,-5.7,1.17,.25,.12);
                }
            }
            return;
        }
        // Fragmentos com arcos, rotação própria e um segundo salto amortecido.
        for(int i=0;i<14;i++) {
            float u=MathHelper.clamp(t/(15+i%5*2),0,1);
            float decay=1-ease(23+i%5,36+i%5,t);
            if(decay<=0)continue;
            double angle=i*Math.PI*2/14;
            double radius=3.5+(8+i%3*2.65)*(1-(1-u)*(1-u));
            double y=1.05+5*(1-u)+(7+i%4*2.5)*4*u*(1-u)+1.5*bell(21,29,t);
            s.push();
            s.translate(radius*Math.cos(angle),y,radius*Math.sin(angle));
            s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(i*47+u*280));
            s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(u*(i%2==0?360:540)));
            s.scale(decay,decay,decay);
            block(i%5==0?ink:i%2==0?MILK:0xe8be7f,0,0,0,1.65+i%3,.74,2.14);
            s.pop();
        }
    }

    private void hearts(float t) {
        for(int i=0;i<3;i++) {
            float u=(t-62-i*3)/15;
            if(u<=0 || u>=1)continue;
            int side=i%2==0?-1:1;
            float k=(i==2?.013f:.019f)*bell(0,1,u);
            s.push();
            s.translate(side*(.31+.085*u),.44+.35*u+.06*i,-.19);
            s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-side*(9+7*u)));
            s.scale(k,k,k);
            block(0xff6e83,-2,2,0,3,2,1);
            block(0xff6e83,2,2,0,3,2,1);
            block(0xff435e,0,.35,0,8,2.1,1);
            block(0xf62c53,0,-1.37,0,6,1.5,1);
            block(0xe82a51,0,-2.65,0,4,1.1,1);
            block(0xb91b42,0,-3.72,0,2,1.12,1);
            block(0xfff6da,-2,1.82,-.57,1.03,1.04,.2);
            s.pop();
        }
    }

    private void firstLook() {
        float t=newborn;
        float wobble=bell(32,44,t)*MathHelper.sin(t*1.14f);
        s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(11*bell(4,16,t)-12*bell(28,35,t)+14*bell(51,64,t)+9*bell(65,83,t)));
        s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-13*bell(19,29,t)+16*wobble+16*bell(53,65,t)-11*bell(70,85,t)));
        s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(18*bell(20,31,t)-17*bell(32,43,t)));
        if(!deferCap) shellTop(t);
    }
    private boolean deferCap;
    private void shellTop(float t){
        if(!cap || t<19 || t>=49)return;
        float lift=1-ease(19,31,t),off=ease(36,48,t),k=1-ease(43,49,t);
        s.push();
        s.translate(.7+10*off,4.65+19*lift+4*bell(36,44,t)-10*off,0);
        s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-10-200*off+25*lift));
        s.scale(k,k,k);
        block(0xfaf1ce,0,.35,0,6.4,1.31,5.9);
        block(0xfff7e0,0,1.43,0,4.46,1.02,4.33);
        for(int i=0;i<4;i++) {
            s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90));
            block(0xf0d3a0,1.3,-.53,-2.51,1.94,.95,.78);
            block(shellColor(),-.73,.25,-2.98,1.09,.96,.12);
        }
        s.pop();
    }

    // Camadas com cantos recortados. Cada faixa usa o mesmo contorno nos quatro lados.
    private void band(int color,double y,double h,double radius,double flat) {
        block(color,0,y,0,2*flat,h,2*radius);
        for(int side=-1;side<=1;side+=2) {
            double step=(radius-flat)/2;
            block(color,side*(flat+step*.5),y,0,step,h,2*(flat+step));
            block(color,side*(radius-step*.5),y,0,step,h,2*flat);
        }
    }
    private int shellColor() { return pattern==1?0x359d94:pattern==2?0xda6944:0x8864bf; }
    private void egg(){
        int ink=shellColor(),shade=tint(ink,0x362445,6),pastel=tint(ink,0xfff6e3,9);
        band(shade,.49,.98,3.46,1.94);
        band(ink,1.44,.92,4.52,2.37);
        band(pastel,2.38,.96,5.06,2.7);
        band(0xf4cb86,3.24,.76,5.42,2.8);
        band(0xffe3aa,4.45,1.66,5.55,2.85);
        band(0xffefc9,6.53,2.5,5.55,2.85);
        band(0xfff3d9,8.61,1.66,5.06,2.7);
        band(0xfff5df,10.18,1.48,4.54,2.42);
        band(0xfff8e7,11.50,1.16,3.74,2.05);
        band(0xfff9ea,12.56,.96,2.98,1.57);
        band(0xfffdfa,13.37,.66,1.94,1.14);
        for(int i=0;i<4;i++){
            s.push();
            s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(90*i));
            // Pequeno coração de duas cores, lascas na base e reflexo de porcelana.
            block(shade,0,6.63,-5.57,.89,.68,.13);
            block(ink,0,7.13,-5.57,1.92,.63,.14);
            block(ink,0,7.58,-5.57,2.89,.48,.14);
            for(int side=-1;side<=1;side+=2) {
                block(ink,side*.88,8.12,-5.09,1.12,.72,.16);
                block(ink,side*2.24,3.48,-5.49,.85,.85,.18);
                block(pastel,side*2.24,4.08,-5.57,.85,.53,.15);
            }
            block(0xfffaf1,-.97,8.16,-5.19,.49,.45,.09);
            block(0xf8b65c,.22,4.48,-5.57,.67,.67,.14);
            block(0xfffefa,-1.59,10.27,-4.58,.86,1.28,.12);
            block(0xffffff,-1.23,11.46,-3.78,.63,.7,.12);
            block(pastel,1.45,10.24,-4.59,.85,.84,.12);
            s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(45));
            block(ink,0,5.05,-5.92,1.08,1.24,.18);
            block(pastel,0,8.73,-5.54,1.09,1.05,.16);
            block(0xffc75a,0,9.99,-4.98,.64,.62,.15);
            s.pop();
        }
    }
    private record Coat(int fur,int mane,int gem) {}
    // Os dois pais determinam o porte e os detalhes juvenis, mesmo no colo.
    private record Litter(String base,String other,Coat coat) {
        boolean has(String species){return base.equals(species)||other.equals(species);}
    }
    private static final Map<String,Litter> LITTERS=Map.ofEntries(
        Map.entry("novelo",new Litter("cow","sheep",new Coat(0xf0dfbd,0x6b5651,0xb78968))),
        Map.entry("capriao",new Litter("cow","goat",new Coat(0xa66a44,0x473736,0xe8d4a6))),
        Map.entry("malhado",new Litter("cow","pig",new Coat(0xe4ad88,0x673b32,0xe5c4a6))),
        Map.entry("jabuboi",new Litter("cow","turtle",new Coat(0xb59057,0x405d49,0xd2a95d))),
        Map.entry("cupim",new Litter("cow","camel",new Coat(0xc78748,0x5d3b31,0xefc484))),
        Map.entry("pompom",new Litter("pig","sheep",new Coat(0xf4d9c3,0x986452,0xd29a8d))),
        Map.entry("torresmo",new Litter("pig","goat",new Coat(0xac6747,0x503435,0xe4b569))),
        Map.entry("couraca",new Litter("pig","turtle",new Coat(0x8b8e66,0x384941,0xc8a766))),
        Map.entry("pintado",new Litter("pig","mooshroom",new Coat(0xa04336,0x5e3027,0xfce6bd))),
        Map.entry("queixada",new Litter("pig","hoglin",new Coat(0x744942,0x32262d,0xdcb286))),
        Map.entry("floco",new Litter("goat","sheep",new Coat(0xe8e2cf,0x796964,0xb79680))),
        Map.entry("bambui",new Litter("goat","panda",new Coat(0xefe0bd,0x3d3332,0x877054))),
        Map.entry("quelina",new Litter("goat","turtle",new Coat(0xa89b6e,0x415c46,0xe1b775))),
        Map.entry("amanita",new Litter("goat","mooshroom",new Coat(0xb2473a,0x4b2b2c,0xf5daac))),
        Map.entry("camurca",new Litter("goat","camel",new Coat(0xc99a65,0x643a31,0xf1cf90))),
        Map.entry("mimoso",new Litter("panda","cow",new Coat(0xe7dac0,0x564239,0xa87957))),
        Map.entry("goiaba",new Litter("panda","pig",new Coat(0xe2aa90,0x784444,0xf5d2b0))),
        Map.entry("merengue",new Litter("panda","sheep",new Coat(0xf8efd1,0x7b6459,0xcda476))),
        Map.entry("cagado",new Litter("panda","turtle",new Coat(0xbbb88c,0x375b4b,0xd5b360))),
        Map.entry("canela",new Litter("panda","mooshroom",new Coat(0xc76a43,0x633732,0xf4cd92))),
        Map.entry("ruao",new Litter("horse","mooshroom",new Coat(0xa74739,0x502d32,0xf7dcaf))),
        Map.entry("domino",new Litter("horse","panda",new Coat(0xe4ddc9,0x292830,0xa58a70))),
        Map.entry("cascote",new Litter("horse","turtle",new Coat(0x788d70,0x394e40,0xc8a262))),
        Map.entry("boreal",new Litter("horse","polar_bear",new Coat(0xd6dfe3,0x545e6a,0xf5f0d9))),
        Map.entry("samambaia",new Litter("horse","sniffer",new Coat(0x965b41,0x415932,0xcab866))),
        Map.entry("bisao",new Litter("polar_bear","cow",new Coat(0x69473a,0x33292c,0xdbab73))),
        Map.entry("cogurso",new Litter("polar_bear","mooshroom",new Coat(0x86352e,0x48312d,0xf7dec4))),
        Map.entry("dromurso",new Litter("polar_bear","camel",new Coat(0xc49057,0x754733,0xf3d296))),
        Map.entry("fucudo",new Litter("polar_bear","pig",new Coat(0xbd806e,0x62443f,0xe3b996))),
        Map.entry("musgoso",new Litter("polar_bear","sniffer",new Coat(0x855340,0x4b6036,0xc6b65c))),
        Map.entry("pelucia",new Litter("spider","panda",new Coat(0xe7ded1,0x39313b,0xba8b7a))),
        Map.entry("malha",new Litter("spider","cow",new Coat(0xab694a,0x493137,0xebdac2))),
        Map.entry("navalha",new Litter("spider","hoglin",new Coat(0x814241,0x30242d,0xe4bb82))),
        Map.entry("nevasca",new Litter("spider","polar_bear",new Coat(0xe0eced,0x778791,0xa9c7ce))),
        Map.entry("trotadora",new Litter("spider","horse",new Coat(0x986047,0x422c27,0xf3c795))),
        Map.entry("barranco",new Litter("ravager","cow",new Coat(0x775043,0x392824,0xe5c493))),
        Map.entry("carneirao",new Litter("ravager","sheep",new Coat(0xd1bda0,0x504043,0xf2e2b9))),
        Map.entry("quebranta",new Litter("ravager","hoglin",new Coat(0x864a42,0x392830,0xedc494))),
        Map.entry("brumoso",new Litter("ravager","panda",new Coat(0xd7cfbd,0x39353a,0x9a795d))),
        Map.entry("geleiro",new Litter("ravager","polar_bear",new Coat(0xc4d3d3,0x596574,0xf1e8cd))),
        Map.entry("algodao",new Litter("sniffer","sheep",new Coat(0xe3ceb6,0x95735e,0xf5e6cd))),
        Map.entry("chifrudo",new Litter("sniffer","goat",new Coat(0x976b4e,0x514133,0xe1c68b))),
        Map.entry("terrario",new Litter("sniffer","turtle",new Coat(0x92734a,0x456047,0xd9ae5d))),
        Map.entry("campino",new Litter("sniffer","cow",new Coat(0xc6a27b,0x694232,0xefe0c4))),
        Map.entry("javardo",new Litter("sniffer","hoglin",new Coat(0x7a413b,0x3b2b32,0xe2b77c))),
        Map.entry("toninha",new Litter("dolphin","panda",new Coat(0xe4e6de,0x273542,0x718a94))),
        Map.entry("hipocampo",new Litter("dolphin","horse",new Coat(0x4c8282,0x304956,0xe9bc77))),
        Map.entry("boto",new Litter("dolphin","pig",new Coat(0xe2a29b,0x9c595e,0xf2cabb))),
        Map.entry("espuma",new Litter("dolphin","sheep",new Coat(0xc2d5d7,0x566e84,0xf4edd5))),
        Map.entry("sargaco",new Litter("dolphin","sniffer",new Coat(0x658978,0x284f49,0xc6af56))),
        Map.entry("brasino",new Litter("horse","strider",new Coat(0xb45436,0x482a32,0xeda85c))),
        Map.entry("alazul",new Litter("horse","iron_golem",new Coat(0x9caeba,0x37424f,0xc7aa6a))),
        Map.entry("trovao",new Litter("horse","ravager",new Coat(0x57483e,0x252128,0xcfaf7a))),
        Map.entry("fogueira",new Litter("polar_bear","strider",new Coat(0xc66746,0x572c32,0xffc175))),
        Map.entry("geleira",new Litter("polar_bear","iron_golem",new Coat(0xc0d2d5,0x466074,0xcca664))),
        Map.entry("caramelo",new Litter("panda","camel",new Coat(0xda9c5b,0x603e32,0xe9cc95))),
        Map.entry("pimenta",new Litter("panda","strider",new Coat(0xb54231,0x3b232b,0xffb263))),
        Map.entry("guarda",new Litter("panda","iron_golem",new Coat(0xd3d6c6,0x394744,0xb09459))),
        Map.entry("barrigudo",new Litter("panda","hoglin",new Coat(0x965542,0x372e38,0xe9bb8c))),
        Map.entry("paquinha",new Litter("pig","camel",new Coat(0xd89a6c,0x7b4639,0xffdab1))),
        Map.entry("faisca",new Litter("goat","strider",new Coat(0x993d33,0x332639,0xeca947))),
        Map.entry("bigorna",new Litter("goat","iron_golem",new Coat(0x8e9692,0x344550,0xd4b164))),
        Map.entry("javrina",new Litter("goat","hoglin",new Coat(0x8a563e,0x432c29,0xecbb78))),
        Map.entry("torresminho",new Litter("pig","strider",new Coat(0xe47668,0x713131,0xffbd66))),
        Map.entry("cofrinho",new Litter("pig","iron_golem",new Coat(0xb3aba0,0x424655,0xe4b36a))),
        Map.entry("ferrugem",new Litter("cow","strider",new Coat(0xa64c30,0x502a30,0xffc890))),
        Map.entry("sino",new Litter("cow","iron_golem",new Coat(0x9cafa9,0x3d5153,0xdba957))),
        Map.entry("zangao",new Litter("cow","hoglin",new Coat(0x6b3932,0x32232a,0xe1b770))),
        Map.entry("alpaca",new Litter("sheep","camel",new Coat(0xedcf9e,0x814e3e,0xbd8d62))),
        Map.entry("tasco",new Litter("sheep","hoglin",new Coat(0x9b7258,0x512f2e,0xedc888))),
        Map.entry("suspiro",new Litter("mooshroom","sheep",new Coat(0xefc7bd,0xae3840,0xf7e4c9))),
        Map.entry("tamara",new Litter("mooshroom","camel",new Coat(0xb96137,0x863535,0xf1cf8c))),
        Map.entry("braseiro",new Litter("mooshroom","strider",new Coat(0x7d322b,0x3a2027,0xffaf45))),
        Map.entry("zinabre",new Litter("mooshroom","iron_golem",new Coat(0x73a297,0x2c4a4d,0xd99155))),
        Map.entry("porcini",new Litter("mooshroom","hoglin",new Coat(0x934b32,0x563435,0xe7b978))),
        Map.entry("trufinha",new Litter("spider","pig",new Coat(0xe59c91,0x5b3944,0xfae3ca))),
        Map.entry("caravana",new Litter("spider","camel",new Coat(0xc69653,0x634032,0xf4d49c))),
        Map.entry("orquidea",new Litter("spider","sniffer",new Coat(0x778442,0x394930,0xff9fba))),
        Map.entry("pavio",new Litter("spider","strider",new Coat(0xac4434,0x38202c,0xffa940))),
        Map.entry("tenaz",new Litter("spider","ravager",new Coat(0x525463,0x252632,0xd0b17a))),
        Map.entry("mangue",new Litter("ravager","pig",new Coat(0x875753,0x432d31,0xe6ac92))),
        Map.entry("monte",new Litter("ravager","camel",new Coat(0xaf754c,0x57382e,0xd7bd92))),
        Map.entry("basalto",new Litter("ravager","strider",new Coat(0x62383f,0x261f2e,0xee8b47))),
        Map.entry("urucum",new Litter("sniffer","strider",new Coat(0x935136,0x5c2934,0xffb355))),
        Map.entry("jardineiro",new Litter("sniffer","iron_golem",new Coat(0x779587,0x34484a,0xf5d689))),
        Map.entry("estopa",new Litter("sheep","strider",new Coat(0xc45d47,0x552635,0xf5b457))),
        Map.entry("cota",new Litter("sheep","iron_golem",new Coat(0xbec8bf,0x405060,0xcda653))),
        Map.entry("tronco",new Litter("sniffer","ravager",new Coat(0x73503e,0x40422e,0xe6b676))),
        Map.entry("capucho",new Litter("turtle","sheep",new Coat(0xcac596,0x506955,0xfff0ca))),
        Map.entry("oasis",new Litter("turtle","camel",new Coat(0xc6a06b,0x655544,0x78c5b6))),
        Map.entry("canteiro",new Litter("turtle","mooshroom",new Coat(0x879855,0x3e5640,0xcc493d))),
        Map.entry("caldeira",new Litter("turtle","strider",new Coat(0xab4633,0x342935,0xffb24a))),
        Map.entry("escudo",new Litter("turtle","iron_golem",new Coat(0x8eacaa,0x344d58,0xdfb35a))),
        Map.entry("ariete",new Litter("turtle","hoglin",new Coat(0x855044,0x412f36,0xe7c494))),
        Map.entry("maloca",new Litter("dolphin","cow",new Coat(0xeee6d6,0x343040,0xd5a36e))),
        Map.entry("anemona",new Litter("dolphin","mooshroom",new Coat(0xcc6d69,0x753745,0xf9de99))),
        Map.entry("duna",new Litter("dolphin","camel",new Coat(0xcc9866,0x80553f,0xffe1a8))),
        Map.entry("rebite",new Litter("dolphin","iron_golem",new Coat(0x7497a3,0x2d4654,0xdeb967))),
        Map.entry("morsa",new Litter("dolphin","hoglin",new Coat(0x8e6960,0x4a3941,0xf7e2b3))),
        Map.entry("quilha",new Litter("dolphin","ravager",new Coat(0x3f536a,0x1e2938,0x96bbb9))),
        Map.entry("dromodonte",new Litter("camel","hoglin",new Coat(0xae6c44,0x553030,0xf3d09b))),
        Map.entry("fortaleza",new Litter("camel","iron_golem",new Coat(0x9aa9ac,0x374654,0xdbad54))),
        Map.entry("miragem",new Litter("camel","strider",new Coat(0xd5834c,0x783840,0xffda83))),
        Map.entry("couracado",new Litter("hoglin","iron_golem",new Coat(0x819496,0x2e3841,0xd6a24e))),
        Map.entry("magmauro",new Litter("hoglin","strider",new Coat(0x8d3c30,0x342431,0xff9a39))),
        Map.entry("fornalha",new Litter("strider","iron_golem",new Coat(0x60616a,0x252635,0xff9d47))),
        Map.entry("geiser",new Litter("dolphin","strider",new Coat(0x4d9eab,0x244960,0xffc274))));
    private static Coat coat(String id){
        return switch(id){
            case "boiadeiro" -> new Coat(0xaa6041,0x412f2e,0xf4e7cc);
            case "veludo" -> new Coat(0xe7d6b9,0x704e43,0xb59172);
            case "dunario" -> new Coat(0xce9252,0x503932,0xf1ce8e);
            case "cerdoso" -> new Coat(0x875342,0x372932,0xd9a076);
            case "bamburso" -> new Coat(0xede3cb,0x353039,0xa7806b);
            case "lanurso" -> new Coat(0xf4e9d5,0x63534c,0xb99b78);
            case "cascurso" -> new Coat(0xcfb488,0x4a6851,0xc5984e);
            case "rochedo" -> new Coat(0x847772,0x3d3840,0xdbbf98);
            case "rubrombo" -> new Coat(0x833637,0x493337,0xf3ddc8);
            case "cornamar" -> new Coat(0x518498,0x33526d,0xf5e2bf);
            case "marfim" -> new Coat(0xdce9e9,0x526578,0x9cb9cc);
            case "floronte" -> new Coat(0x974539,0x526c3d,0xffce77);
            case "trufao" -> new Coat(0x865347,0x493439,0xe9ae83);
            case "fiandeira" -> new Coat(0xf2e7ce,0x544250,0xba8869);
            case "aranquel" -> new Coat(0x4d8575,0x305545,0xd0a957);
            case "bastiao" -> new Coat(0x7d8994,0x404455,0xffb963);
            case "cabranha" -> new Coat(0xe4d9ca,0x57455d,0xc69aff);
            case "coralume" -> new Coat(0x69d6cd,0x17889a,0xff9383);
            case "ursabrasa" -> new Coat(0x68404a,0x332c41,0xff8741);
            case "altaneiro" -> new Coat(0xffdda6,0x875439,0x8cf9ef);
            case "musgante" -> new Coat(0xffebc3,0x365744,0x9bcd52);
            case "abissal" -> new Coat(0x4267a1,0x232850,0x5afaf6);
            case "colosso" -> new Coat(0x8ba989,0x475748,0xf0c261);
            case "inferocino" -> new Coat(0x77353b,0x342839,0xff652f);
            case "glaciarca" -> new Coat(0xf5fbff,0x749bc5,0x65e5ff);
            case "micelion" -> new Coat(0xd86049,0x5a383c,0xffe1b5);
            case "eremita" -> new Coat(0xd69c60,0x896343,0x93c96b);
            default -> new Coat(0xd7dad7,0x50586a,0xf66542);
        };
    }
    private void mushroom(double x,double y,double z){
        block(MILK,x,y+.8,z,1.2,2,1.2); block(0xe3433d,x,y+2,z,3.6,1.3,3.6);
        block(MILK,x-.6,y+2.7,z-.4,.9,.2,.8);
    }
    // A íris e o reflexo usam a mesma junta. Y positivo para cima nos bebês.
    private void eye(int side,double x,double y,double z,double width,double height,int iris,boolean lateral){
        s.push();
        s.translate(side*x,y,z);
        if(lateral)s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-90*side));
        s.scale((float)width*.92f,(float)height*(lateral?.76f:.87f)*(1-.91f*gaze.closed()),
                lateral?.14f:.42f);
        iris=coat.eye(side,iris);
        int base=lateral?tint(0xede5d5,iris,5):tint(0x211c24,iris,9);
        block(tint(base,0x201c22,(int)(16*gaze.closed())),0,0,0,1,1,1);
        if(gaze.closed()<.93f){
            double aim=lateral?-.115+side*gaze.x()*.079:gaze.x()*.116;
            double up=-gaze.y()*(lateral?.04:.069);
            block(0x19171c,aim,up,-.51,lateral?.59:.73,lateral?.91:.84,.14);
            // Um reflexo quadrado, com a mesma proporção de pixel nos dois eixos.
            block(0xfff6dc,aim-.146,up+.21,-.59,lateral?.2:.29,lateral?.28:.245,.1);
        }
        s.pop();
    }

    // Penugem em dois tons ou pequenas pintas junto à testa. Sem invadir os olhos.
    static int tint(int a,int b,int k){
        int rb=(((a&0xff00ff)*(16-k)+(b&0xff00ff)*k)>>4)&0xff00ff;
        return rb|((((a&0xff00)*(16-k)+(b&0xff00)*k)>>4)&0xff00);
    }

    private void markings(int fur,int accent,boolean sea,boolean fluff){
        int light=tint(fur,MILK,4),lower=tint(fur,accent,6);
        if(fluff){
            joint(.29,3.53,-2.66,-.14,.05*Math.sin(time*.125+pattern));
            block(light,-.44,.17,-.46,1.93,.87,1.52);
            block(fur,.64,.37,-.23,1.18,1.15,1.27);
            s.pop();
        }
        for(int side=-1;side<=1;side+=2){
            double y=1.94+.12*((pattern+side+1)%3);
            block(sea?light:lower,side*2.52,y,-3.55,.98,.42,.19);
            block(sea?light:lower,side*3.33,y+.3,-3.55,.54,.45,.17);
            if(sea)block(light,side*3.98,y-.35,-3.55,.36,.4,.18);
        }
    }

    private void spiderLens(double x,double y,double size,boolean center){
        s.push();
        s.translate(x,y,-3.59);
        s.scale((float)size,(float)size,1);
        block(0x242835,0,0,0,1.12,1.12,.27);
        s.scale(1,1-.9f*gaze.closed(),1);
        block(center?0x13d6df:0xff8028,0,0,-.15,1,1,.14);
        double u=.21*gaze.x(),v=-.115*gaze.y();
        block(center?0x073344:0x431e22,u,v,-.25,.36,.68,.12);
        if(center)block(0xe1ffff,u,v+.205,-.325,.29,.19,.074);
        s.pop();
    }

    private void foalEye(int side,double halfWidth,int iris,boolean mask){
        if(mask){
            block(0x312d34,side*(halfWidth-.09),.18,-1.54,.20,3.59,3.56);
            block(0x312d34,side*(halfWidth-.09),1.98,-1.16,.20,.65,2.41);
        }
        eye(side,halfWidth-.046,.24,-1.88,2.36,1.91,iris,true);
    }

    private void toes(double y,double swing,boolean held,int color){
        for(int i=-1;i<=1;i++){
            double curl=held?.41+.09*Math.sin(time*.18+i):.09+.35*Math.max(0,swing);
            joint(.82*i,y,-1.47,-curl,0);
            s.multiply(RotationAxis.POSITIVE_Y.rotation((float)(-i*.097)));
            block(color,0,0,-.28,.61,.47,.86);
            s.pop();
        }
    }

    private double listen(int side){
        if(pet>=0) return side*(.22+.43*CradleView.stroke(pet-1.5f)+.14*Math.sin(.65*pet+side));
        if(growing>=0) return side*(.48*GrowthView.hiccup(growing)-.56*bell(29,38,growing));
        if(newborn>=0) return side*(.44*bell(14,24,newborn)-.31*bell(28,36,newborn)
            +.32*bell(45,56,newborn)+.28*Math.sin(newborn*1.25)*bell(55,78,newborn));
        return (dream==null?0:side*dream.accent.roll*.74)+side*.17*gaze.attention()+gaze.x()*.12+.065*Math.sin(time*.18+side*1.04);
    }

    // Marcas curtas na garupa e sobre a corcova, na paleta do adulto.
    private void camelCoat(int fur,int mane,int mark,double width,double humpY,double humpZ){
        int tan=tint(fur,mark,7),sable=tint(fur,mane,6);
        for(int side=-1;side<=1;side+=2){
            block(tan,side*(width*.5-.03),-.83,1.17,.19,1.01,2.25);
            block(tan,side*(width*.5-.03),-.31,2.72,.19,.91,1.09);
            block(sable,side*(width*.5-.03),1.86,2.14,.19,.84,2.41);
        }
        block(sable,0,humpY,humpZ,4.5,.72,3.37);
        block(tan,0,humpY+.39,humpZ-.45,1.7,.27,2.16);
    }

    private double breathing(double idle){
        return dream==null?idle:idle*(1-sleep)+dream.breath*sleep*1.35;
    }
    private double swimStroke(double fallback) {
        if(dream==null)return fallback;
        return MathHelper.lerp(dream.water,fallback,Math.sin(dream.swim-.8)*(.46+.8*dream.travel))
            *(1-.85*sleep);
    }
    CoatPreview coat=CoatPreview.ORIGINAL;
    void inheritedTuck(boolean tall,boolean aquatic){
        deferCap=true;
        tuck(tall,aquatic);
        deferCap=false;
    }
    void inheritedShell(){
        if(!cap || newborn<19 || newborn>=49)return;
        v=buffers.getBuffer(LAYER);
        shellTop(newborn);
    }
    private void tuck(boolean tall,boolean aquatic){
        if(pet>=0) {
            s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(13*CradleView.stroke(pet-1)-9*bell(18,30,pet)));
            s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(12*bell(18,36,pet)-13*bell(39,60,pet)+9*bell(58,79,pet)));
            return;
        }
        if(growing>=0) {
            s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(14*GrowthView.hiccup(growing)-13*bell(29,37,growing)));
            s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(13*bell(4,18,growing)-16*bell(18,32,growing)));
            return;
        }
        if(newborn>=0) { firstLook(); return; }
        if(dream==null)return;
        var note=dream.accent;
        float amount=tall?.76f:aquatic?.84f:1;
        s.multiply(RotationAxis.POSITIVE_X.rotation(-amount*note.pitch));
        s.multiply(RotationAxis.POSITIVE_Y.rotation(amount*note.yaw));
        s.multiply(RotationAxis.POSITIVE_Z.rotation(amount*note.roll));
        s.translate(0,0,-note.stretch);
        var a=dream.action;
        if(a.waking>0){
            s.translate(0,.49*a.yawn,-.57*a.stretch);
            s.multiply(RotationAxis.POSITIVE_X.rotation(.31f*a.yawn-.13f*a.stretch));
            s.multiply(RotationAxis.POSITIVE_Y.rotation(.21f*a.shake*dream.side));
            s.multiply(RotationAxis.POSITIVE_Z.rotation(.083f*a.shake));
        }
        if(sleep==0)return;
        float turn=dream.dream==SleepStyle.CURL?.52f:tall?.39f:.24f;
        s.translate(0,-(tall?1.16:.36)*sleep+.15*dream.sigh,.39*sleep);
        s.multiply(RotationAxis.POSITIVE_Y.rotation(dream.side*(turn*sleep+.092f*dream.nuzzle)));
        s.multiply(RotationAxis.POSITIVE_X.rotation((aquatic?-.045f:-.17f)*sleep+.05f*dream.sigh));
        s.multiply(RotationAxis.POSITIVE_Z.rotation(dream.rock+.036f*dream.twitch));
    }
    private void support(int side,int row,double height,double x,double z){
        if(dream!=null && dream.gait!=null)
            v=dream.gait.bend(base,s,2*row+(side>0?1:0),(float)-height,0,(float)x,(float)z,1.15f);
    }
    private void fold(double height,int row,boolean web){
        if(newborn>=0 && !web) {
            float kick=bell(3,16,newborn)+bell(15,30,newborn)+bell(44,56,newborn)+.64f*bell(61,74,newborn);
            s.multiply(RotationAxis.POSITIVE_X.rotation((row==0?1:-1)*.94f*kick));
            return;
        }
        if(dream==null)return;
        float extend=dream.action.stretch;
        if(extend>0) {
            if(web)s.multiply(RotationAxis.POSITIVE_Y.rotation((1.5f-row)*.18f*extend));
            else s.multiply(RotationAxis.POSITIVE_X.rotation((row==0?.26f:-.11f)*extend));
        }
        if(sleep==0)return;
        if(web){
            s.multiply(RotationAxis.POSITIVE_Y.rotation((1.5f-row)*dream.side*.12f*sleep));
            return;
        }
        float angle=(row==0?-1:1)*1.01f*sleep;
        double drop=height*(1-Math.cos(angle))-1.45*Math.abs(Math.sin(angle));
        s.translate(0,-Math.max(0,drop),0);
        s.multiply(RotationAxis.POSITIVE_X.rotation(angle));
    }
    // A pelagem e os escudos pequenos pertencem ao tronco, inclusive durante o colo.
    private void firstBroodCoat(String id,int fur,int mane,int gem,boolean natural){
        int shade=tint(fur,mane,6), lightFur=tint(fur,MILK,5), edge=tint(mane,gem,5);
        for(int side=-1;side<=1;side+=2){
            switch(id){
                case "aracnogolem","bastiao" -> {
                    boolean spider=id.equals("aracnogolem");
                    block(shade,side*3.91,.43,-1.61,1.23,3.73,4.84);
                    for(int j=0;j<3;j++)
                        block(j==1?edge:mane,side*4.52,1.54-j*.91,-1.72+j*.28,.18,.47,2.81);
                    block(spider?gem:lightFur,side*4.51,.87,1.62,.51,1.02,1.04);
                }
                case "cabranha","micelion" -> {
                    block(lightFur,side*3.78,.51,1.91,1.28,3.58,5.22);
                    block(id.equals("cabranha")?MILK:gem,side*4.42,.62,2.01,.16,.71,2.42);
                }
                case "abissal","coralume","colosso" -> {
                    block(shade,side*3.83,1.36,-.21,1.28,2.55,7.05);
                    block(natural?lightFur:gem,side*4.47,.49,-.42,.16,.45,5.19);
                    block(edge,side*4.48,.94,.51,.18,.38,3.33);
                }
                case "ursabrasa","glaciarca" -> {
                    block(shade,side*3.64,.05,-1.93,2.18,4.68,4.56);
                    block(lightFur,side*3.67,.23,-3.03,1.71,4.31,2.38);
                }
                case "inferocino","altaneiro" -> {
                    block(lightFur,side*3.51,.26,-2.31,2.06,4.77,3.92);
                    block(shade,side*3.53,.13,2.56,1.98,4.61,3.54);
                    block(fur,side*4.54,.39,-2.1,.17,2.42,2.75);
                }
                case "eremita","musgante" -> {
                    block(mane,side*3.79,2.11,.15,1.59,2.19,6.31);
                    for(int j=0;j<3;j++)
                        block(tint(gem,fur,j*3),side*4.54,1.72-(j%2)*.38,-2.06+j*2.04,.38,1.09,1.21);
                }
            }
        }
    }

    private Coat inheritedColors(Coat source){
        if(coat==CoatPreview.ORIGINAL)return source;
        int wash=coat.overlay(OverlayTexture.DEFAULT_UV)-OverlayTexture.DEFAULT_UV;
        return new Coat(tint(CoatPreview.multiply(coat.rotate(source.fur),coat.body()),MILK,wash),
            tint(CoatPreview.multiply(coat.rotate(source.mane),coat.extremities()),MILK,wash),
            tint(CoatPreview.multiply(coat.rotate(source.gem),coat.color("tail")),MILK,wash));
    }
    private void baby(String id,float step,float motion,boolean carried,boolean natural,boolean equine){
        if(!natural && EpicCalves.draw(id,s,buffers,light,time,step,motion,dream,gaze,coat,carried))return;
        if(id.equals("glaciarca") && !natural){
            GlacierModel.cub(s,buffers,light,time,step,motion,dream,gaze,coat);
            return;
        }
        if(RelicModels.matches(id)){
            RelicModels.cub(id,s,buffers,light,time,step,motion);
            return;
        }
        var line=Lineages.expanded(id);
        if(line!=null){
            HeritagePose.cub(line,s,buffers,light,dream,gaze,time,step,motion,carried,this);
            return;
        }
        var litter=LITTERS.get(id);
        if(litter!=null){
            calf(litter,inheritedColors(litter.coat),step,motion,carried);
            return;
        }
        var coat=!natural?coat(id):switch(id){
            case "altaneiro" -> new Coat(0xc69763,0x503a30,0x906847);
            case "glaciarca" -> new Coat(0xeee3ce,0x6b594b,0xba9e7d);
            case "coralume" -> new Coat(0x77959e,0x536a43,0x87904f);
            default -> coat(id);
        }; coat=inheritedColors(coat); int fur=coat.fur, mane=coat.mane, gem=coat.gem;
        boolean brood=Mutation.basic(id);
        boolean six=id.equals("floronte")||id.equals("trufao");
        boolean web=switch(id){case "aracnogolem","cabranha","micelion","abissal","fiandeira","aranquel"->true; default->false;};
        boolean swim=id.equals("cornamar")||id.equals("marfim")||id.equals("coralume")||id.equals("abissal");
        boolean hoof=id.equals("boiadeiro")||id.equals("veludo")||id.equals("dunario")||id.equals("cerdoso")||id.equals("altaneiro")||id.equals("inferocino")||id.equals("eremita");
        boolean bear=id.equals("glaciarca")||id.equals("ursabrasa")||id.equals("musgante");
        double breath=breathing(Math.sin(time*.12+(dream==null?0:dream.side))),y=web?4.3:swim?4.6:hoof?6.4:5.4;
        if(!swim||web) for(int side=-1;side<=1;side+=2) for(int j=0;j<(web?4:six?3:2);j++){
            double swing=Math.sin(step+j*Math.PI)*motion*side;
            joint(side*(web?3.2:2.4),y-1,web?j*2.35-2:six?j*3.4-1.7:j*6-1.5,carried?-.56:swing*.52,side*(carried?.32:.04));
            fold(y-1,j,web);
            if(web && brood){
                s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(side*(1.5f-j)*16));
                support(side,j,3.31,side*4,0);
                block(mane,side*2,.54,0,4.35,1.48,1.32);
                block(fur,side*4,-.84,0,1.49,3.74,1.48);
                block(gem,side*4,-2.7,0,1.18,1.21,1.25);
            } else if(web){
                support(side,j,3.32,side*3,0);
                block(mane,side*1.45,.2,0,3.3,1.45,1.4);
                block(fur,side*3,-1,0,1.25,3,1.35);
                block(gem,side*3,-2.72,0,1.05,1.2,1.2);
            } else {
                support(side,j,y-.85,0,-.25);
                block(id.equals("bamburso")?mane:fur,0,-(y-2)*.5,0,2.45,y-2,2.5);
                block(mane,0,1.55-y,-.25,2.6,1.4,3);
                if(bear||id.equals("bamburso")||id.equals("lanurso")||id.equals("cascurso")||
                        id.equals("bastiao")||id.equals("colosso")) toes(1.29-y,swing,carried,gem);
            }
            v=base;
            s.pop();
        }
        s.translate(0,y+breath*.14-(web||swim?.21:y*.31-.99)*sleep,1.6);
        block(fur,0,0,0,8,6,9); block(tint(fur,MILK,9),0,-2.97,-1,6.5,.19,6);
        if(!brood)firstBroodCoat(id,fur,mane,gem,natural);
        if(id.equals("eremita"))camelCoat(fur,mane,gem,8,4.29,2.42);
        if(swim){
            joint(0,0,3.5,.24*swimStroke(Math.sin(time*.22)),0);
            block(natural||brood?fur:mane,0,0,2.2,4,3.5,5);block(natural||brood?fur:gem,0,.3,5.6,8,1.1,2.8);s.pop();
            for(int a=-1;a<=1;a+=2){
                joint(a*3.5,0,.3,0,a*(.35+swimStroke(breath)*.25));block(fur,a*1.7,0,0,4,1.1,3.5);s.pop();
            }
        } else if(brood&&!web){
            joint(0,.8,4,.14*breath,.16*Math.sin(time*.2));
            block(hoof?mane:fur,0,hoof?-1.3:0,1,2.2,hoof?4.6:2.3,2.3);
            s.pop();
        } else if(!brood&&(!natural||hoof)) block(mane,0,0,5.18,hoof?2:3,hoof?5:2.8,1.64);
        if(brood){
            hatchling(id,coat,hoof,swim,web,breath,equine);
            return;
        }
        switch(id){
            case "altaneiro","glaciarca" -> {
                if(natural && hoof){
                    block(mane,0,2.93,0,1.15,.28,8);
                    block(mane,0,3.58,-3.82,1.85,4.8,2);
                }else if(natural){
                    block(MILK,0,.12,-2.72,8.65,6.57,3.55);
                    block(fur,0,0,5,3.2,3,2.4);
                }else ridge(mane,gem);
            }
            case "colosso","coralume" -> {
                block(mane,0,2.3,.6,9,3,9); block(fur,0,4,.6,6.5,1.5,6.5);
                for(int a=-1;a<=1;a+=2) block(gem,a*2,4.9,.6,1.1,.55,4);
                if(natural){
                    block(mane,0,4.9,.6,2.2,.56,5.75);
                    block(mane,0,4.92,.6,6.3,.56,.42);
                }else if(swim){block(gem,0,5.6,2,1,3,1);block(gem,1,6,2,2,1,1);}
            }
            case "aracnogolem","bastiao" -> {
                block(mane,0,2,1,8.6,3,7);
                for(int a=-1;a<=1;a+=2) {block(fur,a*2.1,3.7,1,3.6,1.5,6);block(gem,a*4.3,2,0,.4,1,3);}
            }
            case "micelion" -> {mushroom(-1.8,3,1);mushroom(1.7,3,2.6);}
            case "eremita","musgante" -> {
                block(mane,0,3,.7,7,3,6);block(gem,0,4.6,.7,7.5,1.2,6.5);
                for(int a=-1;a<=1;a+=2){joint(0,5,.5,0,a*.65);block(gem,0,1.4,0,1.4,3,1.2);s.pop();}
            }
            default -> ridge(mane,gem);
        }
        joint(0,hoof?4:1.5,-5.4,.07*breath,Math.sin(time*.054)*.075);
        tuck(hoof,swim);
        block(fur,0,0,0,9,7.5,7);
        for(int cheek=-1;cheek<=1;cheek+=2){
            int under=tint(fur,MILK,4);
            if(bear || id.equals("cabranha")){
                block(under,cheek*4.31,-1.51,-.42,1.55,2.33,3.71);
                block(fur,cheek*4.69,-1.25,-.19,1.02,1.63,2.42);
            }else if(hoof || id.equals("bastiao") || id.equals("colosso")){
                block(tint(fur,mane,4),cheek*4.29,-1.14,.32,1.43,3.46,3.66);
                block(under,cheek*4.58,-2.07,-.33,.97,1.29,2.76);
            }else if(swim || web){
                block(mane,cheek*4.43,-.46,.18,1.12,2.51,3.18);
                block(tint(gem,fur,6),cheek*4.91,-.22,.16,.36,.71,2.39);
            }
        }
        boolean ironSpider=id.equals("aracnogolem");
        if(ironSpider)spiderLens(0,.96,2.59,true);
        else {
            markings(fur,mane,swim,bear);
            if(!natural||hoof) block(natural||pattern!=2?MILK:gem,0,2.6,-3.53,pattern==1?2:1.2,2.2,.15);
        }
        if(natural&&bear) block(MILK,0,-1.64,-4.14,4.92,2.9,2.12);
        if(natural&&hoof) block(MILK,0,-3.68,-4.23,1.25,1.46,1.48);
        block(swim?MILK:fur,0,-1.8,-4.1,4.7,2.5,hoof||swim?4:2);
        if(!swim)block(mane,0,-1.3,hoof?-6.2:-5.12,2.4,1.2,.4);
        for(int a=-1;a<=1;a+=2){
            if(!swim) {
                joint(a*3.6,2.68,.3,0,listen(a));
                block(natural&&bear?fur:mane,0,.92,0,2.2,bear?2.7:3.6,2);
                block(natural&&bear?0xbc977e:0xd49c83,0,1.14,-1.04,1.23,1.5,.31);
                s.pop();
            }
            if(id.equals("musgante"))block(mane,a*2.7,0,-3.6,3.1,3.1,.5);
            if(id.equals("abissal")) block(gem,a*3.6,2,-3.6,1,1,.5);
            if(id.equals("ursabrasa")||id.equals("inferocino")) block(MILK,a*2,-1.7,-5.4,1,2.5,1);
            if(id.equals("micelion")&&a==1) mushroom(1,3.6,.8);
            if(id.equals("cabranha")||id.equals("altaneiro")||id.equals("glaciarca")||id.equals("colosso")||id.equals("bastiao")){
                if(natural){
                    joint(a*2.19,3.23,-1,.48,-a*.21);
                    block(0x826d56,0,.7,0,1.24,1.8,1.32);
                    block(0x5d4d40,0,1.7,0,.91,.7+.16*pattern,.95);
                    s.pop();
                }else{
                    joint(a*2.8,3.2,-1,-.48,-a*(.26+.1*pattern));block(mane,0,1.1,0,1.6,2.6,1.7);
                    block(id.equals("glaciarca")?gem:MILK,0,2.9,0,1.2,1.6,1.25);s.pop();
                }
            }
            if(equine){
                foalEye(a,4.5,natural?0x624032:gem,false);
                continue;
            }
            if(ironSpider){
                spiderLens(a*2.2,1.16,1.02,false);
                spiderLens(a*3.52,.54,1.02,false);
            }else if(bear||id.equals("eremita"))eye(a,3.03,.58,-3.83,2,2.31,gem,false);
            else eye(a,2.65,.05,-3.88,2,2.5,gem,false);
            if(!natural) block(0xff9b90,a*3.34,-1.8,-3.65,1.36,.52,.33);
        }
        s.pop();
    }
    // Cabeça arredondada, cascos curtos e estruturas ainda em formação.
    // Pares 14–135. Todos os volumes são locais ao tronco ou à cabeça já articulada.
    private void juvenileContours(Coat coat,double width,boolean web,boolean swim,boolean shell,
                                  boolean tuft,boolean heavy,boolean tall,boolean iron,boolean forest){
        int fur=coat.fur, shade=tint(fur,coat.mane,6), cream=tint(fur,MILK,5);
        int edge=tint(coat.mane,coat.gem,5);
        double x=width*.5;
        for(int side=-1;side<=1;side+=2){
            if(swim){
                block(fur,side*(x+.18),-.11,-1.68,.75,3.75,4.11);
                for(int i=0;i<3;i++){
                    block(i==0?cream:shade,side*(x+.34-.17*i),-.54+i*.24,-1.76+i*2.17,
                          1.04,1.13-i*.22,2.44);
                }
            }else if(web){
                block(shell?edge:tuft?cream:shade,side*4.19,.68,2.87,1.25,3.72,5.52);
                block(coat.gem,side*4.79,.58,2.9,.23,.69,1.46);
                block(coat.mane,side*3.68,.09,-2.19,1.49,3.32,3.23);
            }else{
                double spread=heavy?.38:0;
                block(heavy?shade:fur,side*(x+.18+spread*.25),.05,-2.73,.92+spread*.5,4.65+spread,3.68);
                block(shade,side*(x+.15+spread*.25),.04,2.64,.81+spread*.5,4.38,3.64);
                if(tall)block(cream,side*2.26,.34,-4.75,1.78,3.64,.83);
                if(shell||iron){
                    for(int j=0;j<3;j++){
                        block(j==1?edge:shade,side*(x+.38+.04*(j%2)),1.78-.26*Math.abs(j-1),-2.47+j*2.72,1.34,2.49,2.87);
                        block(iron?coat.gem:cream,side*(x+.88),.86,-2.32+j*2.72,.51,.52,2.23);
                    }
                }else if(forest){
                    for(int j=0;j<3;j++){
                        block(j==1?shade:edge,side*(x-.02+.04*(j%2)),2.44-j%2*.38,-2.07+2.19*j,1.82,2.51,2.48);
                        block(tint(coat.gem,fur,6),side*(x+.61),1.52-j%2*.38,-1.85+2.19*j,.93,1.38,1.38);
                    }
                }else if(tuft||heavy){
                    block(cream,side*(x+.06),.29,-3.33,1.51,4.37,2.42);
                }
            }
        }
    }
    private void juvenileCheeks(Coat coat,boolean tuft,boolean shell,boolean swim){
        for(int side=-1;side<=1;side+=2){
            int baseTone=tint(coat.fur,coat.mane,shell?9:4);
            block(baseTone,side*4.13,-.73,.58,1.24,swim?2.34:3.12,3.76);
            if(tuft||shell||swim){
                int line=tuft?tint(coat.fur,MILK,5):tint(coat.gem,coat.fur,8);
                block(line,side*4.74,tuft?-1.32:-.71,.48,.14,tuft?1.22:.56,2.83);
            }
        }
    }

    private void hatchling(String id,Coat coat,boolean hoof,boolean swim,boolean web,double breath,boolean equine){
        int fur=coat.fur, mane=coat.mane, mark=coat.gem;
        boolean wideMuzzle=id.endsWith("urso")||id.equals("floronte")||id.equals("trufao");
        boolean pig=id.equals("cerdoso")||id.equals("trufao");
        boolean heavy=id.equals("rochedo")||id.equals("rubrombo");
        boolean fleece=id.equals("lanurso")||id.equals("veludo")||id.equals("fiandeira");
        boolean plated=id.equals("cascurso")||id.equals("aranquel");
        juvenileContours(coat,8,web,swim,plated,fleece||id.endsWith("urso"),heavy,hoof,false,
            id.equals("floronte")||id.equals("trufao"));
        if(hoof) block(fur,0,2.16,-3.5,4.6,5,4);
        if(swim) {
            joint(0,2.25,1.8,.43,0);
            block(fur,0,1.42,0,1.1,3,2.2);s.pop();
        }
        if(web) block(fur,0,.15,3.2,8.3,6,6);
        if(fleece) block(fur,0,.48,web?2.9:.5,9,7.1,web?7:8.7);
        if(pig) for(int z=-2;z<=2;z+=2) block(mark,0,.7,z,8.24,.82,1.12);
        switch(id){
            case "boiadeiro" -> {
                block(MILK,0,.7,-2.4,8.21,4.8,2.5);
                block(MILK,0,-.65,2.68,8.18,2.51,1.7);
            }
            case "bamburso" -> block(mane,0,.02,-2.8,8.35,6.32,2.8);
            case "dunario" -> {
                block(fur,0,3.69,2,5.7,1.82,4.1);
                camelCoat(fur,mane,mark,8,4.72,2);
            }
            case "cascurso","aranquel" -> {
                double z=web?2.6:.41;
                block(mark,0,1.6,z,9.7,1.28,8.4);
                block(mane,0,2.76,z,9.1,2.16,8);
                for(int j=-1;j<=1;j++) block(0x66845c,0,3.84,z+2.33*j,j==0?6.35:5.4,1.15,2.12);
            }
            case "floronte","rubrombo" -> {
                if(!heavy) {
                    block(mane,0,2.75,0,8.35,1.82,9.1);
                    block(mark,.34,3.95,-1.9,2,.73,2);
                }
                mushroom(-1.6,heavy?2.86:3.47,1.95);
                mushroom(1.82,heavy?2.84:3.42,.52);
            }
            case "rochedo","cerdoso","trufao" -> block(mane,0,3.15,0,2,1.37,8.37);
        }
        joint(0,hoof?3.53:swim?.5:1.54,-5,.065*breath,Math.sin(time*.058+pattern)*.089);
        tuck(hoof,swim);
        block(web?mane:fur,0,0,0,9,7.5,7);
        juvenileCheeks(coat,fleece||wideMuzzle,plated,swim);
        if(!web)markings(fur,mane,swim,!fleece&&id.endsWith("urso"));
        if(fleece) block(fur,0,3.47,.1,9.53,1.82,7.4);
        if(hoof) block(mane,0,3.58,.26,2.1,1.62,6.2);
        if(id.equals("boiadeiro")) block(MILK,0,2.51,-3.54,2.16,2.45,.25);
        if(!web){
            double length=swim||hoof?4.4:2.8;
            block(pig?0xe6a08b:MILK,0,-1.76,-3.26,4.39,2.62,length);
            if(!pig&&(!swim||id.equals("marfim"))) block(DARK,0,-1.12,-3.31-length/2,2.4,1,.44);
        }
        for(int a=-1;a<=1;a+=2){
            if(pig) block(DARK,a*.87,-1.5,hoof?-5.5:-4.68,.68,1.17,.32);
            if(id.equals("bamburso")) block(mane,a*2.69,.19,-3.61,3.21,3.6,.4);
            if(!id.equals("cornamar")&&!id.equals("aranquel")){
                joint(a*3.58,2.94,.38,.08*breath,listen(a)-a*(web?.98:hoof?.35:.21));
                block(swim?fur:mane,0,.94,0,2.2,hoof?3.36:2.4,2);
                block(0xc08c78,0,1,-1.03,1.2,1.48,.26);
                s.pop();
            }
            if(heavy||id.equals("lanurso")||id.equals("veludo")||id.equals("cornamar")||id.equals("boiadeiro")){
                joint(a*2.83,3.12,-1.5,id.equals("cornamar")?.85:.16,-a*(id.equals("boiadeiro")?1.08:.46));
                block(0xaf9172,0,1,0,1.55,2.35,1.7);
                block(MILK,0,2.1,0,1.04,.74+.15*pattern,1.1);s.pop();
            }
            if(web){
                block(0x17151c,a*1.38,1.94,-3.62,1.14,1.18-gaze.closed()*.98,.36);
                block(MILK,a*1.49,-1.99,-3.83,1.05,1.65,1);
            }
            if(equine){
                foalEye(a,4.5,0x925637,false);
                continue;
            }
            if(wideMuzzle)eye(a,3.05,.54,-3.85,2,2.32,mark,false);
            else eye(a,2.65,.05,-3.88,2,2.5,mark,false);
            block(0xe8a398,a*3.42,-1.84,-3.62,1.16,.51,.32);
        }
        s.pop();
    }
    // Um lavagante juvenil tem duas pernas, e a própria caixa é a cabeça.
    private void littleFurnace(Coat coat,float step,float stride,boolean held){
        double breath=breathing(Math.sin(time*.13)),sway=Math.sin(time*.09+pattern);
        for(int side=-1;side<=1;side+=2){
            joint(side*2.46,5.65,0,held?-.74:side*Math.sin(step)*stride*.63,side*(held?.33:.06));
            fold(5.65,0,false);
            support(side,0,5.62,0,-.35);
            block(coat.mane,0,-2.14,0,2.27,5.23,2.58);
            block(coat.fur,0,-3.56,0,2.62,2.42,3.16);
            block(coat.gem,0,-4.22,0,2.77,.54,3.23);
            block(DARK,0,-4.99,-.35,3.12,1.25,3.71);
            v=base;
            s.pop();
        }
        joint(0,9.24+.17*breath-1.21*sleep,0,.051*breath,.046*sway);
        tuck(false,false);
        block(coat.fur,0,0,0,10.41,8.44,8.36);
        for(int side=-1;side<=1;side+=2){
            block(tint(coat.mane,coat.fur,6),side*5.17,0,.06,.76,6.16,5.93);
            for(int i=0;i<3;i++)
                block(tint(coat.gem,coat.mane,5),side*5.52,1.45-i*2.11,.12,.19,.37,4.61);
        }
        block(coat.mane,0,-.18,-4.03,9.79,7.11,.62);
        block(0x879095,0,3.46,-3.93,10.71,1.87,1.77);
        block(coat.gem,0,2.47,-4.58,10.07,.47,.51);
        for(int side=-1;side<=1;side+=2){
            eye(side,2.47,.92,-4.39,2.16,2.16,coat.gem,false);
            block(coat.mane,side*3.47,4.53,2.64,2.23,2.33,2.37);
            block(coat.gem,side*3.47,5.64,2.64,2.42,.68,2.53);
            for(int j=0;j<3;j++){
                joint(side*5.05,1.65-j*1.72,0,0,side*(.53-.42*j+.13*breath));
                block(j==1?coat.mane:coat.gem,side*1.37,0,0,3.27,.74,1.22);
                s.pop();
            }
        }
        block(0xe3652d,0,-2.03,-4.36,5.84,1.91,.33);
        block(coat.gem,0,-2.42,-4.57,5.61,.84,.19);
        for(int j=-1;j<=1;j++)block(DARK,j*1.83,-2.03,-4.68,.64,2.31,.29);
        s.pop();
    }

    private void calf(Litter kind,Coat palette,float step,float stride,boolean held){
        if(kind.base.equals("strider")){
            littleFurnace(palette,step,stride,held);
            return;
        }
        boolean camel=kind.base.equals("camel"), boar=kind.base.equals("hoglin");
        int pelt=palette.fur, dark=palette.mane, trim=palette.gem;
        boolean tall=camel||kind.base.equals("horse")||kind.base.equals("goat");
        boolean web=kind.has("spider"), swim=kind.has("dolphin"), wool=kind.has("sheep");
        boolean heavy=kind.has("ravager"), giant=kind.base.equals("sniffer");
        boolean bear=kind.has("polar_bear"), panda=kind.has("panda"), pig=kind.has("pig");
        boolean fungi=kind.has("mooshroom"), bull=kind.has("cow")||fungi;
        boolean tusk=kind.has("hoglin"), horn=kind.has("goat");
        boolean turtle=kind.base.equals("turtle"), iron=kind.has("iron_golem"), ember=kind.has("strider");
        double wave=breathing(Math.sin(time*.112+pattern)),up=turtle?3.73:web?4.23:swim?4.9:camel?7.75:tall?6.35:pig?4.96:5.51;
        int feet=swim||turtle?0:web?4:giant?3:2;
        if(turtle){
            for(int sign=-1;sign<=1;sign+=2){
                for(int j=0;j<2;j++){
                    double beat=held?-.46:.13*wave+Math.sin(step+j*Math.PI)*stride*.17;
                    if(!held && dream!=null)beat+=dream.water*(1-sleep)*
                        (.27*dream.travel*Math.sin(dream.swim-j*1.2)+.12*dream.vertical);
                    joint(sign*(j==0?3.65:2.31),1.21,j==0?-1.43:5.54,0,sign*beat);
                    s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(sign*(j==0?-19:-57)));
                    support(sign,j,1.21,sign*2.27,0);
                    block(pelt,sign*2.27,0,0,j==0?5.94:4.88,1.43,3.25);
                    block(dark,sign*4.48,.08,.27,1.86,1.28,2.92);
                    block(trim,sign*3.36,.7,-.25,.76,.26,2.34);
                    v=base;
                    s.pop();
                }
            }
        }
        for(int side=-1;side<=1;side+=2) for(int j=0;j<feet;j++){
            double phase=step+(j%2)*Math.PI+side*1.57;
            double lift=held?-.57:Math.sin(phase)*stride*.56;
            joint(side*(web?3.35:2.49),up-.93,1.54+(j-(feet-1)*.5)*(web?2.39:giant?3.42:6.05),lift,side*(held?.28:.03));
            fold(up-.93,j,web);
            if(web){
                s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(side*(1.5f-j)*14));
                support(side,j,3.32,side*3.96,0);
                block(dark,side*1.86,.5,0,4,1.48,1.46);
                block(bear?pelt:dark,side*3.94,-.81,0,bear?2:1.56,3.75,1.55);
                block(panda?dark:trim,side*3.96,-2.68,0,1.27,1.27,1.34);
            }else{
                support(side,j,up-.835,0,-.19);
                block(panda?dark:pelt,0,-(up-2)*.5,0,heavy?3.16:2.48,up-1.97,2.6);
                if(wool) block(pelt,0,3.1-up,0,3,1.96,3);
                block(dark,0,1.55-up,-.19,bear||heavy?3.2:2.65,1.43,3.08);
                if(bear||heavy||panda) toes(1.28-up,lift,held,trim);
            }
            v=base;
            s.pop();
        }
        s.translate(0,up+.12*wave-(web||swim||turtle?.18:up*.31-.99)*sleep,1.3);
        double width=turtle?9.73:boar||giant||heavy||panda?9.2:swim?7.2:8.2;
        block(pelt,0,0,0,width,6.19,9.8);
        juvenileContours(palette,width,web,swim,kind.has("turtle"),wool||bear||panda,
            heavy||boar,tall,iron,kind.has("sniffer"));
        block(MILK,0,-3.09,-.64,width-.75,.38,7);
        if(swim){
            joint(0,0,3.84,.24*swimStroke(Math.sin(time*.25)),0);
            block(pelt,0,0,2.28,4.82,3.51,5.47);
            block(panda?dark:pelt,0,.45,5.79,8.7,1.2,3.24);
            if(kind.has("horse"))block(trim,0,1.93,2.28,1,2.21,4.1);
            s.pop();
            for(int sign=-1;sign<=1;sign+=2){
                joint(sign*3.23,0,-.3,0,sign*(.34+.28*swimStroke(wave)));
                block(panda?dark:pelt,sign*1.67,0,0,4.45,1.15,3.78);
                if(kind.has("sniffer"))block(trim,sign*2.47,0,2.27,1.41,.73,3.38);
                s.pop();
            }
            joint(0,2.41,1.47,.41,0);block(panda?dark:pelt,0,.69,0,1.35,3.66,2.4);s.pop();
        }else if(turtle){
            block(pelt,0,-.76,5.84,2.04,1.44,2.19);
        }else if(web){
            block(pelt,0,.35,3.43,9,7.12,6.84);
            if(bear) block(MILK,0,.45,4.25,9.6,6.26,6.2);
        }else{
            joint(0,1.03,4.59,.11*wave,.23*Math.sin(time*.184));
            block(pig?0xe8a390:tall?dark:pelt,0,tall?-1.45:0,1.01,2.27,tall?5:2.31,2.16);
            if(pig) block(0xe8a390,0,.9,2,1.54,1.34,1.27);
            s.pop();
        }
        if(wool||bear||heavy)block(wool?pelt:dark,0,.31,-2.83,width+1.15,7.24,4.87);
        if(panda)block(dark,0,.14,-2.71,width+.41,6.43,3.66);
        if(bull){
            block(MILK,0,.29,2.65,width+.26,2.81,2.63);
            block(MILK,0,-1.13,.94,width+.32,2.56,1.66);
        }
        if(kind.has("turtle")){
            block(trim,0,1.91,.35,10.15,1.2,9.54);
            block(dark,0,2.86,.37,9.54,2.15,9.05);
            for(int j=-1;j<=1;j++) block(turtle?pelt:0x65804f,0,4,.37+j*2.7,6.95-Math.abs(j),1.15,2.55);
        }
        if(kind.has("camel")){
            block(pelt,0,3.06,2.28,6.5,3.59,4.54);
            camelCoat(pelt,dark,trim,width,4.96,2.32);
        }
        if(fungi){
            mushroom(-1.75,turtle?4.46:3.07,2.66);
            mushroom(1.72,turtle?4.48:3.04,.26);
        }
        if(kind.has("sniffer")){
            block(dark,0,3.22,.05,width+.12,1.85,8.12);
            if(!giant||kind.has("turtle")){
                for(int side=-1;side<=1;side+=2){
                    joint(1.13,3.9,2.49,0,side*.62);
                    block(trim,0,1.3,0,1.42,2.66,1.47);s.pop();
                }
            }
        }
        if(iron){
            for(int side=-1;side<=1;side+=2){
                block(dark,side*width*.48,1.03,-2.47,1.52,4.16,4.39);
                block(0x98afb4,side*(width*.48+.32),1.61,-2.47,1.35,3.53,4.13);
                block(trim,side*(width*.48+1.02),1.97,-2.84,.35,1.13,1.22);
            }
            if(giant){mushroom(1.21,3.98,-.79);mushroom(-2.31,4,2.41);}
            if(pig)block(dark,0,3.12,1.71,4,.29,1.09);
        }
        if(ember&&swim){
            for(int side=-1;side<=1;side+=2){
                joint(side*2.08,2.43,2.73,.21,-side*.17);
                block(dark,0,1.22,0,1.91,2.88,2.15);
                block(trim,0,2.59,0,2.06,.79,2.35);
                block(DARK,0,3.03,0,1.31,.15,1.39);
                s.pop();
            }
        }else if(ember)for(int j=0;j<3;j++){
            joint(0,turtle?4.15:3.06,-.65+1.93*j,.49+.07*wave,0);
            block(dark,0,1,0,2.3,2.55-.22*j,1.45);
            block(trim,0,2.16-.13*j,0,1.59,.83,1.34);
            s.pop();
        }
        if(web&&kind.has("sniffer")){
            for(int i=0;i<5;i++){
                joint(0,4.06,3.82,0,0);
                s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(i*72));
                block(trim,0,.14,1.41,1.92,.63,2.14);
                s.pop();
            }
            block(0xffdf7d,0,4.44,3.82,1.66,.71,1.66);
        }
        if(tusk||kind.has("horse")){
            for(int j=0;j<3;j++)block(dark,0,3.69-j*.17,j*2-1,1.88,2.63-j*.38,2.13);
        }
        if(tall)block(pelt,0,2.14,-3.52,4.54,5.12,4.33);
        if(camel){
            block(pelt,0,4.52,-4.1,4.71,5.57,4.89);
            block(MILK,0,4.21,-6.17,3.1,4.21,1.29);
        }
        joint(0,camel?6.59:tall?3.79:swim||turtle?.4:1.48,camel?-6.39:-5.03,.08*wave,.067*Math.sin(time*.071+pattern));
        tuck(tall,swim||turtle);
        block(web&&!bear?dark:pelt,0,0,0,9.13,7.32,7.1);
        juvenileCheeks(palette,wool||bear||panda||giant,iron||kind.has("turtle"),swim);
        if(!web)markings(pelt,dark,swim,(bear||panda)&&!iron&&!tusk&&!wool&&!tall&&!swim);
        if(wool){
            block(pelt,0,3.45,.17,9.71,1.92,7.45);
            block(MILK,-.78,4.44,-.95,3.8,1.51,3.7);
            block(MILK,-1.25,3.26,-3.35,2.91,1.24,1.34);
        }
        if(kind.has("turtle")){
            block(dark,0,3.49,.37,7.25,1.34,5.36);
            block(trim,0,3.32,-2.49,4.37,1.01,1.59);
        }
        if(kind.has("sniffer")&&!giant){
            for(int side=-1;side<=1;side+=2){
                joint(-1.63,3.38,-.48,.3,-side*.71);
                block(side<0?trim:0x70944b,0,1.25,0,1.18,2.65,1.58);
                s.pop();
            }
        }
        if(tusk)for(int j=0;j<3;j++)block(dark,0,4.16+.27*j,j*1.78-1.5,1.57,1.72+.43*j,1.66);
        if(bull&&!web)block(MILK,-2.47,3.53,.48,3.26,.49,3.41);
        if(bear&&!panda)block(MILK,0,-1.09,-3.28,8.86,1.94,1.17);
        if(kind.has("horse"))block(dark,0,3.53,.31,2.25,1.69,6.15);
        if(iron){
            block(0x99aeb3,0,3.57,-1.2,8.26,1.24,4.99);
            block(trim,0,3.24,-3.73,1.49,1.67,.36);
        }
        if(ember){
            for(int sign=-1;sign<=1;sign+=2){
                for(int row=0;row<2;row++){
                    joint(sign*4.14,-.8,-2.61+1.22*row,.1*wave,sign*(.61+.13*wave));
                    block(trim,0,-1.19,0,.75,3.15-row*.5,.74);
                    s.pop();
                }
            }
        }
        if(heavy||horn||bull)block(trim,0,2.49,-3.53,1.3+pattern*.32,2.41,.27);
        if(fungi&&horn)mushroom(-.92,3.46,0);
        double length=camel?4.41:giant?4.2:tall||swim?3.74:3;
        joint(0,-1.46,-3.27,kind.has("sniffer")?.13*Math.sin(time*.33):0,0);
        block(boar?dark:giant?trim:pig?0xe8a493:MILK,0,-.31,-length*.5,boar?5.43:giant?5.91:4.69,2.63,length);
        if(!boar&&!pig&&!bull&&!giant)block(DARK,0,.06,-length,2.17,1.11,.51);
        else for(int sign=-1;sign<=1;sign+=2)block(DARK,sign*1.14,.08,-length,.71,1.16,.37);
        s.pop();
        if(horn&&!swim)block(dark,0,-3.35,-4.13,1.54,1.82,1.31);
        for(int side=-1;side<=1;side+=2){
            if(!swim&&(!turtle||kind.has("camel")||wool)){
                double fall=panda||bear?.37:pig?.81:bull?1.03:wool?1.22:.25;
                joint(side*(bull||pig?4.02:3.78),3.21,.43,.083*wave,listen(side)-side*(fall+.12*wave));
                block(panda?dark:pelt,0,1.13,0,panda||bear?2.98:2.41,tall?3.81:2.95,2.17);
                block(0xd49c83,0,.99,-1.07,1.32,1.63,.25);s.pop();
            }
            if(heavy||horn||bull){
                joint(side*(panda?2.24:2.86),wool?3.88:3.58,-1.87,horn?.58:.08,-side*(horn?.31:bull?.82:.54));
                block(0xa28462,0,1.11,0,heavy?1.97:1.49,horn?3.2:2.46,1.67);
                block(MILK,0,horn?2.91:2.36,0,1.18,.97,1.2);s.pop();
            }
            if(tusk) {
                joint(side*(boar?2.81:2.25),-2.72,camel?-6.34:-5.83,-.32,-side*.35);
                block(MILK,0,.74,0,1.04,2.16,1.07);s.pop();
            }
            if(web){
                block(DARK,side*1.43,1.98,-3.66,1.11,1.18-gaze.closed()*.96,.42);
                block(DARK,side*3.67,1.79,-3.66,.89,.95-gaze.closed()*.73,.42);
                block(MILK,side*1.57,-2.85,-4.68,1.06,1.61,1.27);
            }
            if(camel||boar||kind.base.equals("horse")){
                foalEye(side,4.565,0x925637,panda);
                continue;
            }
            if(panda)block(dark,side*2.64,.16,-3.64,3.42,3.74,.46);
            if(!web&&(giant||kind.base.equals("polar_bear")||kind.base.equals("panda")))
                eye(side,giant?3.29:3.07,.59,-3.92,2,2.24,trim,false);
            else eye(side,2.78,.1,-3.91,2,2.46,trim,false);
            if(!heavy&&!tusk)block(0xe3a08a,side*3.44,-1.84,-3.64,1.17,.51,.29);
        }
        s.pop();
    }
    private void ridge(int mane,int gem){
        for(int j=0;j<3;j++) block(j==1?gem:mane,0,3.2,j*2-1,2,3-j*.5,1.8);
    }
    static void cradle(MobEntity m,float d,MatrixStack s,VertexConsumerProvider buffers,int light,float t,boolean held,float affection) {
        String id=Powers.form(m);
        float unit=MathHelper.clamp(m.getWidth()/14,.032f,.054f);
        var eyes=new Gaze(.39f*bell(16,31,t)-.37f*bell(60,80,t),-.27f*bell(17,33,t),
            Math.max(affection,Math.max(bell(10,17,t),bell(70,76,t))),1);
        var model=new NurseryModels(s,buffers,light,m.age+d,(Family.pose(m)>>4)&3,eyes,null);
        model.coat=CoatPreview.forEntity(m);
        model.pet=t;
        s.push();
        s.scale(unit,unit,unit);
        model.baby(id,t*.71f,bell(6,22,t)+.48f*bell(65,80,t),held,Family.natural(m),m.getType()==net.minecraft.entity.EntityType.HORSE);
        s.pop();
    }

    static void kisses(MatrixStack s,VertexConsumerProvider buffers,float t) {
        var fx=new NurseryModels(s,buffers,0xf000f0,t,0,null,null);
        fx.hearts(t+31);
        fx.hearts(t+9);
    }

    private void sparkles(float t) {
        if(t>37 && t<53) {
            float u=ease(37,53,t);
            for(int i=0;i<16;i++) {
                double a=i*2.4+u,r=.23+.84*u,k=(.34+.08*Math.cos(i))*bell(37,49+i%5,t);
                if(k<=0) continue;
                joint(Math.cos(a)*r,.36+.2*Math.sin(4*a)+.32*u,Math.sin(a)*r,a,a+u);
                block(i%3==0?0xffdeab:0xfff7df,0,0,0,k,k,k);
                s.pop();
            }
        }
        for(int wave=0;wave<3;wave++) {
            boolean big=wave==2;
            for(int i=0;i<(big?15:5);i++) {
                float u=(t-(big?39:10+14*wave)-i%4)/(big?24:11);
                if(u<=0 || u>=1)continue;
                double a=i*2.4+2*u,r=(big?.46:.26)+(big?.68:.2)*u;
                double k=(big?.054:.034)*bell(0,1,u);
                joint(r*Math.cos(a),(big?.48:.32)+.35*u+.25*Math.sin(i*3.7+u*3),r*Math.sin(a),0,2*u-.4);
                int color=i%3==0?0xa3fff0:i%3==1?0xffca55:0xffabe8;
                block(color,0,0,0,k*3,k,k);
                block(color,0,0,0,k*.96,k*4,k*.96);
                block(0xfffbe4,0,0,0,k*1.22,k*1.22,k*1.22);
                s.pop();
            }
        }
        s.push();
        s.translate(0,.37,-.72);
        s.scale(1.75f,1.12f,1);
        hearts(t-11);
        s.pop();
    }

    private static boolean showGrowth(MobEntity m,FirstSteps scene,float d,MatrixStack s,VertexConsumerProvider buffers,int light,int bits) {
        BirthView.watch(m,scene);
        float t=scene.time(m,d);
        if(t>10 && t<94) {
            s.push();
            s.translate(0,GrowthView.lift(scene,t),0);
            s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180-scene.yaw()));
            float size=MathHelper.lerp(ease(30,50,t),1,MathHelper.clamp(Math.max(m.getWidth(),m.getHeight()),.8f,3));
            s.scale(size,size,size);
            new NurseryModels(s,buffers,0xf000f0,t,0,null,null).sparkles(t);
            s.pop();
        }
        if(t>=FirstSteps.CHANGE) return false;
        String id=Powers.form(m);
        if(id==null)return false;
        s.push();
        GrowthView.transform(m,scene,s,d,1,true);
        if(MarineEpic.of(m)!=null) {
            float k=scene.juvenileScale()/m.getScale();
            s.scale(k,k,k);
            MarineModels.baby(m,s,buffers,light,d);
        } else {
            s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180-scene.yaw()));
            float unit=MathHelper.clamp(m.getType().getWidth()*scene.juvenileScale()/14,.032f,.054f);
            s.scale(unit,unit,unit);
            var eyes=new Gaze(.5f*bell(13,23,t),.38f*bell(20,32,t),Math.max(GrowthView.hiccup(t),ease(29,34,t)),1);
            var model=new NurseryModels(s,buffers,light,m.age+d,(bits>>4)&3,eyes,null);
            model.coat=CoatPreview.forEntity(m);
            model.growing=t;
            model.baby(id,t*.84f,GrowthView.hiccup(t)+bell(35,48,t),false,Family.natural(m),m.getType()==net.minecraft.entity.EntityType.HORSE);
        }
        s.pop();
        return true;
    }

    public static boolean draw(LivingEntity e,float delta,MatrixStack s,VertexConsumerProvider buffers,int light){
        int bits=Family.pose(e);
        if(e instanceof MobEntity m) {
            var growth=FirstSteps.of(e);
            if(growth!=null && growth.growing()) return showGrowth(m,growth,delta,s,buffers,light,bits);
        }
        boolean egg=(bits&Family.EGG)!=0;
        if(!egg&&(!Family.young(e)||!(e instanceof MobEntity))) return false;
        String id=egg?null:Powers.form((MobEntity)e);
        if(!egg&&id==null) return false;
        var scene=egg?null:FirstSteps.of(e);
        float birth=scene==null?-100:scene.time(e,delta);
        if(scene!=null) {
            BirthView.watch(e,scene);
            if(birth>62 && birth<83) {
                s.push();
                s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180-scene.yaw()));
                new NurseryModels(s,buffers,0xf000f0,birth,0,null,null).hearts(birth);
                s.pop();
            }
            if(scene.egg() && birth<41) {
                var at=scene.origin().subtract(e.getLerpedPos(delta));
                s.push();
                s.translate(at.x,at.y,at.z);
                s.scale(.061f,.061f,.061f);
                new NurseryModels(s,buffers,light,birth,(bits>>4)&3,null,null).hatch(birth);
                s.pop();
                if(birth<0) return true;
            }
        }
        s.push();
        if(scene!=null) BirthView.transform(e,scene,s,delta,1);
        if (!egg && MarineModels.baby((MobEntity)e, s, buffers, light, delta)) { s.pop();return true; }
        var dream=egg||scene!=null?null:CompanionMotion.read((MobEntity)e,delta);
        if(dream!=null && dream.gait!=null)
            dream.gait.begin((MobEntity)e,new org.joml.Matrix4f(s.peek().getPositionMatrix()),s,delta);
        float t=e.age+delta;
        // Focinhos apontam para -Z no espaço local. No mundo, yaw zero olha para +Z.
        float forward=egg?0f:180f;
        float rotation=forward-MathHelper.lerpAngleDegrees(delta,e.prevBodyYaw,e.bodyYaw);
        if(scene!=null) rotation=MathHelper.lerpAngleDegrees(ease(73,88,birth),180-scene.yaw(),rotation);
        s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotation));
        float unit=egg?.061f:MathHelper.clamp(e.getWidth()/14,.032f,.054f);
        s.scale(unit,unit,unit);
        if(dream!=null && dream.gait!=null){
            s.multiply(RotationAxis.POSITIVE_X.rotation(-.115f*dream.grade));
            s.multiply(RotationAxis.POSITIVE_Z.rotation(-.115f*dream.bank));
        }
        var eyes=egg?null:Gaze.read(e,delta,dream,true,180-rotation);
        if(scene!=null) {
            float closed=Math.max(1-ease(16,23,birth),Math.max(bell(28,34,birth),Math.max(bell(46,55,birth),bell(65,71,birth))));
            eyes=new Gaze(.54f*bell(20,30,birth)-.51f*bell(32,43,birth),-.31f*bell(21,37,birth),closed,1);
        }
        var model=new NurseryModels(s,buffers,light,t,(bits>>4)&3,eyes,dream);
        if(egg) model.egg();
        else {
            model.coat=CoatPreview.forEntity(e);
            model.newborn=birth;
            model.cap=scene!=null && scene.egg() && !scene.wet();
            float stride=scene==null?e.limbAnimator.getSpeed(delta):bell(1,16,birth)+bell(36,54,birth)+.61f*bell(60,77,birth);
            model.baby(id,scene==null?e.limbAnimator.getPos(delta)*.82f:birth*.89f,stride,e.hasVehicle(),Family.natural(e),e.getType()==net.minecraft.entity.EntityType.HORSE);
        }
        s.pop();
        if(!egg && scene==null)SleepLetters.draw((MobEntity)e,dream,delta,s,buffers,light);
        return true;
    }
    private static final Map<LivingEntity,float[]> FALL=new WeakHashMap<>();
    public static void rest(LivingEntity m,MatrixStack s,float delta){
        int pose=Family.pose(m);
        float target=(pose&Family.DOWN)!=0?1:(pose&Family.REST)!=0?.42f:0;
        if(target==0&&!FALL.containsKey(m)) return;
        float t=m.age+delta;
        var f=FALL.computeIfAbsent(m,k->new float[]{0,t});
        float amount=MathHelper.clamp((t-f[1])*.1f,0,1);
        f[0]+=MathHelper.clamp(target-f[0],-amount,amount); f[1]=t;
        if(f[0]==0&&target==0) FALL.remove(m);
        float ease=f[0]*f[0]*(3-2*f[0]);
        s.translate(0,m.getWidth()*.45*ease/m.getScale(),0);
        s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(77*ease));
        s.scale(1,1-.28f*ease,1);
    }
}
