package dev.wildbonds.client;

import dev.wildbonds.persistence.Lineages;
import java.util.*;
import net.minecraft.client.model.*;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;

/** O adulto e o filhote compartilham o atlas, cada osso conserva seu próprio pivô. */
final class HeritageMesh extends HeritageShape {
    final ModelPart parts;
    final ModelPart[] primaries;
    private Piece mainWing,backWing;
    Piece orbit,pupil;
    // O material sem descarte mostra o mesmo plano pelos dois lados.
    void membrane(boolean rear,net.minecraft.client.util.math.MatrixStack stack,
                  net.minecraft.client.render.VertexConsumer out,int light,int overlay){
        Piece sheet=rear?backWing:mainWing;
        var entry=stack.peek();
        var normal=new org.joml.Vector3f(0,-1,0).mul(entry.getNormalMatrix()).normalize();
        var pos=new org.joml.Vector3f();
        for(int i=0;i<4;i++){
            int x=(i==1||i==2)?sheet.w():0,z=i>=2?sheet.d():0;
            pos.set((sheet.x()-sheet.w()*.5f+x)/16,0,(sheet.z()-sheet.d()*.5f+z)/16)
                .mulPosition(entry.getPositionMatrix());
            out.vertex(pos.x,pos.y,pos.z,-1,(sheet.spot().u()+sheet.d()+x)/512f,
                (sheet.spot().v()+z)/512f,overlay,light,normal.x,normal.y,normal.z);
        }
    }
    final RenderLayer layer;
    private static Atlas atlas(Lineages.Cross pair,boolean young){
        var uv=new Atlas();
        if(young)new HeritageShape(pair.a(),pair.b(),false,uv);
        return uv;
    }
    HeritageMesh(Lineages.Cross pair,boolean young) {
        super(pair.a(),pair.b(),young,atlas(pair,young));
        layer=PigmentLayer.skin(Identifier.of("wildbonds","textures/entity/mutations/"+pair.id()+".png"));
        var data=new ModelData();
        var root=data.getRoot();
        var groups=new HashMap<String,ModelPartData>();
        var relief=new MeshRelief();
        int serial=0;
        int firstFeather=-1;
        for(var p:pieces){
            var bone=groups.computeIfAbsent(p.part(),k->root.addChild(k,ModelPartBuilder.create(),ModelTransform.NONE));
            // Os olhos usam só a face pintada, dobrada sobre a quina do crânio.
            if(p.part().equals("eyes")){orbit=p;continue;}
            if(p.part().equals("iris")){pupil=p;continue;}
            if(has("bee") && p.part().equals("wing")){mainWing=p;continue;}
            if(has("bee") && p.part().equals("rearWing")){backWing=p;continue;}
            int w=p.w(),h=p.h(),d=p.d();
            var fit=relief.fit(p);
            var pos=fit.position();
            var piece=ModelPartBuilder.create().uv(p.spot().u(),p.spot().v()).cuboid(-w*.5f,-h*.5f,-d*.5f,w,h,d,fit.dilation());
            if(firstFeather<0&&p.part().equals("quills"))firstFeather=serial;
            bone.addChild("p"+serial++,piece,ModelTransform.of(pos.x,pos.y,pos.z,p.pitch(),p.yaw(),p.roll()));
        }
        parts=MeshFinish.finish(TexturedModelData.of(data,512,512).createModel(),
            Identifier.of("wildbonds","textures/entity/mutations/"+pair.id()+".png"));
        if((ParrotFlight.matches(pair.id())||ChickenMotion.matches(pair.id()))&&firstFeather>=0){
            primaries=new ModelPart[5];
            for(int i=0;i<5;i++)primaries[i]=parts.getChild("quills").getChild("p"+(firstFeather+i));
        }else primaries=null;
        pieces.clear();
        // As posições já estão incorporadas nos vértices.
        releaseUV();
    }
}
