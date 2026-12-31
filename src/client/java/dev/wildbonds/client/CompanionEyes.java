package dev.wildbonds.client;

import dev.wildbonds.persistence.IronSpider;
import dev.wildbonds.persistence.Mutation;
import java.util.Map;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.RotationAxis;
import static net.minecraft.entity.EntityType.*;
import static java.util.Map.entry;

/** Pupilas sobre a área dos olhos originais dos companheiros adultos, em pixels do modelo. */
public final class CompanionEyes {
    private record Socket(float x,float y,float z,float w,float h,int iris,int lid) {}
    private static final Map<EntityType<?>,Socket> EYES=Map.ofEntries(
        entry(COW,       new Socket(3,-.5f,-6,2,1.03f,0xbf7843,0x513b36)),
        entry(MOOSHROOM, new Socket(3,-1,-6,2,2,0xcc824a,0xa73831)),
        entry(PIG,       new Socket(3,-.5f,-8,2,1.03f,0x926056,0xe89f92)),
        entry(SHEEP,     new Socket(2,-1.5f,-6,2,1.03f,0xc2904d,0xb79782)),
        entry(PANDA,     new Socket(3.5f,-.5f,-4,2.07f,1.8f,0x9e6745,0x302a32)),
        entry(POLAR_BEAR,new Socket(2,.5f,-3,1.47f,1.29f,0x5689ad,0xe6e8df)),
        entry(RAVAGER,   new Socket(4,-6.5f,-14,4.04f,1.18f,0x79ac80,0x46403e)),
        entry(IRON_GOLEM,new Socket(2,-6,-5.5f,2,2,0xeb5539,0x8b8679)),
        entry(SPIDER,    new Socket(1,0,-8,1.99f,2,0xe13528,0x33282b)),
        entry(ZOMBIE,    new Socket(2,-3.5f,-4,2,1.05f,0x829648,0x475936)),
        entry(STRIDER,   new Socket(6,3.5f,-8,2,1.05f,0xffad57,0x93342c)),
        entry(HORSE,     new Socket(3,-9.5f,1,2.04f,1.11f,0xae6938,0x4a322e)),
        entry(CAMEL,     new Socket(3.5f,-19.5f,-13.96f,2,1.34f,0xa85a34,0xbd824a)),
        entry(GOAT,      new Socket(2.5f,-1.5f,-1.48f,2.06f,1.06f,0xe3ac54,0xe5dfd0)),
        entry(SNIFFER,   new Socket(6.5f,-2,-8.52f,2.05f,1.06f,0xa48645,0x7a352b)),
        entry(TURTLE,    new Socket(3,1.5f,-1,2,1.05f,0x60b881,0x4a753c)),
        entry(DOLPHIN,   new Socket(4,1.5f,0,2,1.05f,0x4699b1,0x80909b)),
        entry(HOGLIN,    new Socket(6,-3,-8,2,2,0xffcb90,0xb7806c))
    );

    public static void draw(MobEntity m,EntityModel<?> model,MatrixStack s,VertexConsumerProvider buffers,
                            float delta,int light,int overlay) {
        var frame=CompanionMotion.current(m);
        if(frame==null||m.isBaby()||m.isInvisible()||Mutation.of(m)!=null||IronSpider.is(m))return;
        var type=m.getType();
        Socket socket=EYES.get(type);
        if(socket==null)return;
        var rig=CompanionRig.of(model);
        ModelPart head=type==STRIDER?rig.body:rig.head;
        if(head==null||!head.visible||head.hidden)return;
        boolean lateral=type==GOAT||type==HORSE||type==CAMEL||type==DOLPHIN||type==SNIFFER||type==TURTLE;
        boolean farm=type==COW||type==SHEEP||type==PIG||type==STRIDER;
        boolean pale=farm||type==RAVAGER||type==HORSE||type==TURTLE||type==DOLPHIN||type==GOAT;
        boolean bright=type==SPIDER||type==IRON_GOLEM||type==HOGLIN;
        boolean dark=type==ZOMBIE||type==SNIFFER;
        int paper=pale?0xefece3:bright?socket.iris:dark?0x211b1b:NurseryModels.tint(0x211c24,socket.iris,4);
        int ink=type==RAVAGER?0x32663c:type==ZOMBIE?0x0f1613:0x17151b;
        float home=type==RAVAGER||type==STRIDER?-.16f:farm?.15f:lateral&&pale?-.13f:0;
        var gaze=Gaze.read(m,delta,frame,false);
        s.push();
        if(model instanceof SinglePartEntityModel<?> single){
            var root=single.getPart();
            root.rotate(s);
            if(type==SNIFFER && root.hasChild("bone"))root.getChild("bone").rotate(s);
            if((type==DOLPHIN||type==SNIFFER||type==CAMEL)&&rig.body!=null)rig.body.rotate(s);
            if(type==RAVAGER&&rig.neck!=null)rig.neck.rotate(s);
        }
        head.rotate(s);
        if(type==GOAT&&rig.nose!=null){
            rig.nose.rotate(s);
            s.translate(-.5f/16,0,0);
        }
        if(type==HORSE&&head.hasChild("head"))head.getChild("head").rotate(s);
        var v=buffers.getBuffer(NurseryModels.LAYER);
        var genes=CoatPreview.forEntity(m);
        for(int side=-1;side<=1;side+=2){
            s.push();
            s.translate(side*socket.x/16,socket.y/16,socket.z/16);
            if(lateral)s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-90*side));
            if(type==HOGLIN)s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90));
            s.scale(socket.w/16,socket.h/16,1/16f);
            // O pixel de pele cobre o olho original quando a pálpebra desce.
            pixel(s,v,light,overlay,socket.lid,0,0,-.008f,1,1);
            s.scale(1,1-.91f*gaze.closed(),1);
            int shine=type==SPIDER?LightmapTextureManager.MAX_LIGHT_COORDINATE:light;
            int base=NurseryModels.tint(paper,0x201b21,(int)(16*gaze.closed()));
            pixel(s,v,shine,overlay,base,0,0,-.023f,1,1);
            if(gaze.closed()<.93f) {
                // Olhos frontais espelham o repouso. Nos laterais o eixo da mira é espelhado.
                float u=(lateral?home:side*home)+(lateral?side:1)*(pale?.078f:.13f)*gaze.x();
                float h=(pale?.034f:.075f)*gaze.y();
                float width=pale?.52f:bright?.48f:.72f;
                pixel(s,v,light,overlay,NurseryModels.tint(ink,genes.eye(side,ink),7),u,h,-.045f,width*genes.iris,pale?.93f:.84f);
                if(!pale&&!bright&&!dark)
                    pixel(s,v,light,overlay,0xfff3dc,u-.16f,h-.204f,-.064f,.25f,.26f);
            }
            s.pop();
        }
        s.pop();
    }

    private static void pixel(MatrixStack s,VertexConsumer v,int light,int overlay,int color,
                              float x,float y,float z,float w,float h){
        NurseryModels.box(s,v,light,overlay,color|0xff000000,x,y,z,w*2,h*2,.038f);
    }
}
