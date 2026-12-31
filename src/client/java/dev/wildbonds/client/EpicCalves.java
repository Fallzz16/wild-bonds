package dev.wildbonds.client;

import dev.wildbonds.persistence.Mutation;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.*;
import static net.minecraft.util.math.MathHelper.*;

/** Mesmas malhas, pigmentos e UV durante a eclosão, o colo, o passeio e o crescimento.
 * As raízes juvenis recebem a passada e o apoio já calculados pelo berçário. */
final class EpicCalves {
    private final MatrixStack s;
    private final ModelPart root;
    private final int light;
    private final CoatPreview genes;
    private final CompanionMotion.Frame motion;
    private final Gaze eyes;
    private final VertexConsumer ink;
    private VertexConsumer out;
    private final float age,step,speed;
    private final boolean held;

    static boolean draw(String id,MatrixStack s,VertexConsumerProvider provider,int light,float age,float step,float speed,
                        CompanionMotion.Frame motion,Gaze eyes,CoatPreview genes,boolean held){
        Mutation form=switch(id){
            case "solarca" -> Mutation.SOLARCA;
            case "altaneiro" -> Mutation.ALTANEIRO;
            case "inferocino" -> Mutation.INFEROCINO;
            case "coralume" -> Mutation.CORALUME;
            case "abissal" -> Mutation.ABISSAL;
            case "musgante" -> Mutation.MUSGANTE;
            case "eremita" -> Mutation.EREMITA;
            case "bastiao" -> Mutation.BASTIAO;
            case "colosso" -> Mutation.COLOSSO;
            case "cabranha" -> Mutation.CABRANHA;
            case "micelion" -> Mutation.MICELION;
            case "ursabrasa" -> Mutation.URSABRASA;
            default -> null;
        };
        if(form==null&&!id.equals("aracnogolem"))return false;
        var skin=form==null?new MutationModels.Skin(IronSpiderModel.PARTS,PigmentLayer.skin(IronSpiderModel.BODY)):MutationModels.skin(form);
        var cub=new EpicCalves(s,skin,provider,light,age,step,speed,motion,eyes,genes,held);
        float k=switch(id){
            case "bastiao","colosso" -> 3.41f;
            case "musgante","eremita" -> 4.29f;
            case "aracnogolem","cabranha","micelion" -> 5.32f;
            case "coralume","abissal" -> 6.76f;
            default -> 6.25f;
        };
        s.push();s.scale(k,-k,k);
        switch(id){
            case "aracnogolem","cabranha","micelion" -> cub.spider(form==null);
            case "abissal","coralume" -> cub.water(form==Mutation.ABISSAL);
            case "altaneiro","inferocino","solarca" -> cub.foal(form==Mutation.INFEROCINO);
            case "bastiao","colosso" -> cub.ram();
            case "musgante","eremita" -> cub.sniffer(form==Mutation.EREMITA);
            default -> cub.bear();
        }
        s.pop();return true;
    }
    private EpicCalves(MatrixStack s,MutationModels.Skin skin,VertexConsumerProvider provider,int light,float age,
                       float step,float speed,CompanionMotion.Frame motion,Gaze eyes,CoatPreview genes,boolean held){
        this.s=s;root=skin.parts();this.light=light;this.motion=motion;this.eyes=eyes;this.genes=genes;
        this.age=age;this.step=step;this.speed=speed;this.held=held;
        out=ink=new HybridSurfaces(provider.getBuffer(skin.layer()));
    }
    private void at(float x,float y,float z){
        s.push();s.translate(x/16,y/16,z/16);
    }
    private void pitch(float a){s.multiply(RotationAxis.POSITIVE_X.rotation(a));}
    private void show(String id){
        if(root.hasChild(id))root.getChild(id).render(s,out,light,genes.overlay(id,OverlayTexture.DEFAULT_UV),genes.color(id));
    }
    private void face(){
        pitch(eyes==null?0:eyes.y()*.15f);
        if(eyes!=null)s.multiply(RotationAxis.POSITIVE_Y.rotation(.21f*eyes.x()));
        show("head");show("earL");show("earR");show("eyes");
        var socket=root.getChild("socket");
        for(int i=-1;i<=1;i+=2){
            s.push();s.scale(i,1,1);socket.rotate(s);
            s.scale(1,1-.95f*(eyes==null?0:eyes.closed()),1);
            show("orbit");
            if(eyes!=null)s.translate(i*eyes.x()*.008f,eyes.y()*.003f,0);
            show(i>0?"focusL":"focusR");s.pop();
        }
    }
    private void support(int i,float h,float x,float r){
        if(!held&&motion!=null&&motion.gait!=null)
            out=motion.gait.bend(ink,s,i,h/16,0,x/16,0,r/16);
    }
    private void legs(float height,float width,float front,float rear,boolean six){
        int pairs=six?3:2;
        for(int row=0;row<pairs;row++)for(int i=-1;i<=1;i+=2){
            float swing=sin(step+row*PI)*speed*i;
            at(i*width,-height,lerp(row/(float)(pairs-1),front,rear));
            pitch(held?-.55f:.52f*swing);
            int joint=six?(row==1?2:row/2):row;
            support(2*joint+(i>0?1:0),height,0,width*.7f);
            String id=six?"leg":row==0?"front":"hind";
            show(id);
            if(root.hasChild(id+"Middle")){
                show(id+"Right");show(id+"Middle");show(id+"Left");
            }
            out=ink;s.pop();
        }
    }
    private float breath(){return .27f*sin(age*.12f);}
    private void foal(boolean fire){
        legs(10,3.3f,-10,10,false);
        at(0,-14+breath(),6);show("body");
        at(0,-5,5);pitch(.42f);if(fire)show("calfTail");else show("tail");s.pop();s.pop();
        at(0,-20+breath(),-12);pitch(PI/6);face();
        if(fire){show("calfTusks");show("calfMane");}else show("mane");
        s.pop();
    }
    private void bear(){
        legs(10,4.75f,-8,6,false);
        at(0,-24+breath(),0);show("body");s.pop();
        at(0,-14+breath(),-16);face();s.pop();
    }
    private void ram(){
        legs(37,8,-5,18,false);
        at(0,-23+breath(),2);show("body");s.pop();
        at(0,-31+breath(),5.5f);show("neck");
        at(0,16,-17);face();
        for(int i=-1;i<=1;i+=2){
            at(i*9.9f,-14,-8);
            s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-i*28));
            show("horn");s.pop();
        }
        s.pop();s.pop();
    }
    private void sniffer(boolean camel){
        legs(9,7.44f,-13,13,true);
        at(0,-15+breath(),0);show("body");
        if(camel){
            at(0,-4.4f,0);s.scale(1,.63f,1);show("humps");s.pop();
        }else show("plume");
        at(0,camel?-9:0,camel?-26:-21);face();
        at(0,4,-11);show("beak");
        if(camel){at(0,1.53f,0);s.scale(1,.61f,1);show("beard");s.pop();}
        s.pop();at(0,-2,-12);show("nose");s.pop();
        s.pop();s.pop();
    }
    private void water(boolean abyss){
        at(0,-7+breath(),-6);show("body");
        at(0,-4,-3);face();if(abyss){show("lure");show("lureLight");}else show("jewels");s.pop();
        at(0,-3,13);pitch(.18f*sin(age*.22f));show("tail");
        at(0,0,9);show("fluke");s.pop();s.pop();
        for(int side=-1;side<=1;side+=2)for(int i=0;i<(abyss?4:1);i++){
            at(side*4,-2,1+i*3.6f);
            s.multiply(RotationAxis.POSITIVE_Z.rotation(side*(.32f+breath())));
            s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-side*(i*12-14)));
            show(side>0?"finL":"finR");s.pop();
        }
        s.pop();
    }
    private void spider(boolean mech){
        show(mech?"chassis":"body");if(mech)show("bare");
        at(0,-9.65f+breath(),10.8f);show(mech?"hull":"abdomen");
        if(mech){
            show("hot");
            IronSpiderModel.crown(IronSpiderParts.DORSAL,s,ink,light,OverlayTexture.DEFAULT_UV);
        }
        if(root.hasChild("plume")){
            at(0,-1.26f,1);s.scale(.61f,.77f,.61f);show("plume");s.pop();
        }
        s.pop();at(0,-8.65f,-10.65f);
        if(mech){
            show("skull");show("lens");show("focus");
            IronSpiderModel.crown(IronSpiderParts.BROW,s,ink,light,OverlayTexture.DEFAULT_UV);
            at(0,2,-1.58f);show("jaw");show("maw");s.pop();
            for(int i=-1;i<=1;i+=2){at(i*5.6f,1.56f,-3.48f);show(i<0?"claw_r":"claw_l");s.pop();}
        }else face();
        s.pop();
        for(int i=-1;i<=1;i+=2)for(int j=0;j<4;j++){
            at(i*4.65f,-8,4*j-6);
            pitch(held?-.56f:sin(step+j*PI)*speed*i*.52f);
            s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(i*(1.5f-j)*21));
            float span=held?7:11;
            support(j*2+(i>0?1:0),8,i*span,2);
            var knee=new Vec3d(i*7.64/16,3.21/16,0);
            var ankle=new Vec3d(i*span/16,-6.21/16,0);
            segment("upper",8,Vec3d.ZERO,knee);
            segment("shin",12,knee,ankle);
            segment("toe",2,ankle,new Vec3d(i*(span+.66f)/16,-.5,0));
            at(i*7.64f,-3.21f,0);s.scale(.82f,.82f,.82f);show("knee");s.pop();
            out=ink;s.pop();
        }
    }
    private void segment(String id,int length,Vec3d a,Vec3d b){
        IronSpiderModel.segment(root.getChild(id),length,a,b,.83f,s,out,light,genes.pigment(OverlayTexture.DEFAULT_UV));
    }
}
