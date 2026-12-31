package dev.wildbonds.client;

import dev.wildbonds.persistence.Powers;

import dev.wildbonds.persistence.GroundMounts;
import dev.wildbonds.persistence.MountArmor;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import org.joml.Quaternionf;

/** Articulações do Aracnogolem. O modelo usa Y para baixo e a frente em -Z. */
final class IronSpiderModel {
    static final ModelPart PARTS=MeshFinish.finish(IronSpiderParts.build(),texture("body"));
    static final Identifier BODY=texture("body");
    private static final Identifier IRON=texture("iron"),GOLD=texture("gold"),
        DIAMOND=texture("diamond"),NETHERITE=texture("netherite");
    private static final int LIT=LightmapTextureManager.MAX_LIGHT_COORDINATE;

    private static Identifier texture(String name) {
        return Identifier.of("wildbonds","textures/entity/aracnogolem/"+name+".png");
    }

    private static Identifier material(MountArmor.Plating piece) {
        if (piece==null) return BODY;
        return switch (piece.material()) {
            case "diamond" -> DIAMOND;
            case "gold" -> GOLD;
            case "netherite" -> NETHERITE;
            default -> IRON;
        };
    }

    private static void part(String name,MatrixStack s,VertexConsumer v,int light,int overlay) {
        PARTS.getChild(name).render(s,v,light,overlay);
    }

    private static void spike(MatrixStack s,VertexConsumer v,int light,int overlay,
                              float x,float y,float z,float tilt,float roll,float size) {
        s.push();
        s.translate(x/16,y/16,z/16);
        s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(roll));
        s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(tilt));
        s.scale(size,size,size);
        part("spine",s,v,light,overlay);
        s.pop();
    }

    static void crown(float[][] spikes,MatrixStack s,VertexConsumer v,int light,int overlay) {
        for (var a:spikes) spike(s,v,light,overlay,a[0],a[1],a[2],a[3],a[4],a[5]);
    }

    // A piscada contrai cada lente em torno do próprio centro, sem deslocar a máscara.
    private static void amberEye(MatrixStack s,VertexConsumer v,Gaze gaze,float x,float y,float size,float close) {
        s.push();
        s.translate(x/16,y/16,0);
        s.scale(size,size*(1-close),1);
        part("amber",s,v,LIT,OverlayTexture.DEFAULT_UV);
        s.translate(.47f*gaze.x()/16,.24f*gaze.y()/16,0);
        s.scale(.71f,1.29f,1);
        part("amberFocus",s,v,LIT,OverlayTexture.DEFAULT_UV);
        s.pop();
    }

    static void draw(SpiderEntity m,WallGait.Chain[] legs,MatrixStack s,VertexConsumerProvider buffers,
                     int light,int overlay,float time,float yaw,float pitch,float stride) {
        var armor=MountArmor.equipped(m);
        var genes=CoatPreview.forEntity(m);
        var v=new HybridSurfaces(buffers.getBuffer(PigmentLayer.skin(material(armor))));
        boolean armored=armor!=null;
        int enamel=!armored?-1:switch(armor.material()){
            case "dawn" -> 0xffffac58;
            case "tide" -> 0xff65ebde;
            default -> -1;
        };
        var motion=CompanionMotion.current(m);
        float breath=motion==null?MathHelper.sin(time*.121f+m.getId()):motion.breath;
        var pose=EpicPose.of(m,time-m.age);
        float opening=2.43f*pose.fore+.5f+.5f*MathHelper.sin(time*.205f+m.getId());
        var gaze=Gaze.read(m,time-m.age,motion,false);
        float close=.9f*gaze.closed();
        if (motion!=null) {
            opening=opening*(1-.9f*motion.sleep)+.31f*motion.sniff+.87f*motion.signature+.29f*motion.wave
                +1.86f*motion.action.yawn+1.32f*motion.action.brace+.64f*motion.action.contact;
        }
        s.push();
        s.translate(0,1.501,0);
        s.push();pose.root(s,-9);
        PARTS.getChild("chassis").render(s,v,light,genes.pigment(overlay),genes.body());
        part(GroundMounts.saddled(m) ? "saddle" : "bare",s,v,light,overlay);

        s.push();
        s.translate(0,(-9.65f-.21f*breath)/16,10.9f/16);
        s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(1.2f*breath+35*pose.crest+(motion==null?0:-8*motion.echo)));
        PARTS.getChild("hull").render(s,v,light,genes.pigment(overlay),genes.body());
        if (armored) PARTS.getChild("carapace").render(s,EdgeMetal.on(v),light,overlay,enamel);
        part("hot",s,v,LIT,OverlayTexture.DEFAULT_UV);
        crown(IronSpiderParts.DORSAL,s,v,light,overlay);
        s.pop();

        // A cabeça acompanha a mira sem virar as presas para dentro do assento.
        s.push();
        s.translate(0,(-8.65f+.12f*breath)/16,-10.65f/16);
        s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(MathHelper.clamp(yaw*.35f,-18,18)+(motion==null?0:13*motion.side*motion.echo)));
        s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(MathHelper.clamp(pitch*.27f,-8,7)));
        if(motion!=null) {
            s.multiply(RotationAxis.POSITIVE_X.rotation(motion.accent.pitch));
            s.multiply(RotationAxis.POSITIVE_Y.rotation(motion.accent.yaw));
            s.multiply(RotationAxis.POSITIVE_Z.rotation(motion.accent.roll));
        }
        PARTS.getChild("skull").render(s,v,light,genes.pigment(overlay),genes.body());
        if (armored) PARTS.getChild("helmet").render(s,EdgeMetal.on(v),light,overlay,enamel);
        crown(IronSpiderParts.BROW,s,v,light,overlay);
        s.push();
        s.translate(0,-.28f*close/16,0);
        s.scale(1,1-close,1);
        part("lens",s,v,LIT,OverlayTexture.DEFAULT_UV);
        s.translate(1.12f*gaze.x()/16,.39f*gaze.y()/16,0);
        s.scale(1+.16f*gaze.attention(),1,1);
        part("focus",s,v,LIT,OverlayTexture.DEFAULT_UV);
        s.pop();
        for(int side=-1;side<=1;side+=2) {
            amberEye(s,v,gaze,side*4.14f,-1.2f,.93f,close);
            // A lente externa passa logo acima da base da pinça.
            amberEye(s,v,gaze,side*6.20f,-1.02f,.78f,close);
        }
        s.push();
        s.translate(0,2.02f/16,-1.58f/16);
        s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(3+7*opening+4*stride));
        part("jaw",s,v,light,overlay);
        part("maw",s,v,LIT,OverlayTexture.DEFAULT_UV);
        s.pop();
        for (int side=-1;side<=1;side+=2) {
            s.push();
            s.translate(side*5.6f/16,1.56f/16,-3.48f/16);
            s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-side*(3+9*opening+4*stride)));
            float flex=2.4f*MathHelper.sin(time*.19f+side*1.08f)*(1-close);
            s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(3-5*opening+flex));
            s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(side*(3*opening+flex)));
            part(side<0?"claw_r":"claw_l",s,v,light,overlay);
            s.pop();
        }
        s.pop();

        s.pop();
        // A posição da última articulação vem do mesmo contato que sustenta a aranha comum.
        for (int i=0;i<legs.length;i++) {
            var leg=legs[i];
            int side=(i&1)==0 ? -1 : 1;
            float width=i>=6 ? 1.08f : .91f;
            segment(PARTS.getChild("upper"),8,leg.hip(),leg.knee(),width,s,v,light,overlay);
            segment(PARTS.getChild("shin"),12,leg.knee(),leg.ankle(),width,s,v,light,overlay);
            segment(PARTS.getChild("toe"),2,leg.ankle(),leg.tip(),width,s,v,light,overlay);
            var knee=leg.knee();
            s.push();
            s.translate(knee.x,-knee.y,-knee.z);
            s.scale(width,width,width);
            part("knee",s,v,light,overlay);
            if (armored) PARTS.getChild("guard").render(s,EdgeMetal.on(v),light,overlay,enamel);
            spike(s,v,light,overlay,0,-2.87f,0,-19,side*31,i>=6?.73f:.52f);
            s.pop();
        }
        s.pop();
    }

    static void segment(ModelPart part,int length,Vec3d a,Vec3d b,float width,MatrixStack s,
                                VertexConsumer v,int light,int overlay) {
        Vec3d d=b.subtract(a);
        float distance=(float)d.length();
        if (distance<.0001f) return;
        s.push();
        s.translate(a.x,-a.y,-a.z);
        s.multiply(new Quaternionf().rotationY((float)Math.atan2(d.z,d.x))
            .rotateZ((float)Math.atan2(-d.y,d.horizontalLength())));
        s.scale(16*distance/length,width,width);
        part.render(s,v,light,overlay);
        s.pop();
    }
}
