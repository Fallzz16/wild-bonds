package dev.wildbonds.client;

import dev.wildbonds.client.mixin.*;
import dev.wildbonds.persistence.MountArmor;
import java.util.*;
import net.minecraft.client.model.*;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

/** Encontra uma única vez o cubo do tórax. As placas seguem a cadeia original de juntas. */
final class FittedArmor {
    private static final ModelPart TILE;
    static {
        var data=new ModelData();
        data.getRoot().addChild("tile",ModelPartBuilder.create().uv(0,0).cuboid(-2,-2,-2,4,4,4),ModelTransform.NONE);
        TILE=TexturedModelData.of(data,16,16).createModel().getChild("tile");
    }
    private static final Map<ModelPart,FittedArmor> RELICS=new WeakHashMap<>();
    private final List<ModelPart> joints=new ArrayList<>();
    private ModelPart.Cuboid core;
    private float best;
    FittedArmor(EntityModel<?> model){
        if(model instanceof SinglePartEntityModel<?> root)scan(root.getPart(),new ArrayList<>(),1);
        else if(model instanceof AnimalParts animal)for(var part:animal.wildbonds$body())scan(part,new ArrayList<>(),1);
        else if(model instanceof BipedEntityModel<?> biped)scan(biped.body,new ArrayList<>(),1);
    }
    private FittedArmor(ModelPart torso){scan(torso,new ArrayList<>(),1);}
    static void relic(ModelPart body,MountArmor.Plating gear,MatrixStack s,VertexConsumerProvider buffers,int light){
        if(gear!=null)RELICS.computeIfAbsent(body,FittedArmor::new).render(gear,s,buffers,light);
    }
    private void scan(ModelPart part,List<ModelPart> path,float bias){
        path.add(part);
        var data=(PartCubes)(Object)part;
        for(var box:data.wildbonds$cubes()){
            float score=(box.maxX-box.minX)*(box.maxY-box.minY)*(box.maxZ-box.minZ)*bias;
            if(score>best){best=score;core=box;joints.clear();joints.addAll(path);}
        }
        data.wildbonds$children().forEach((name,child)->{
            if(!name.contains("wing")&&!name.contains("leg")&&!name.contains("tail")&&!name.contains("head"))
                scan(child,path,name.equals("body")||name.equals("torso")?8:bias);
        });
        path.removeLast();
    }
    void render(MountArmor.Plating piece,MatrixStack s,VertexConsumerProvider buffers,int light){
        if(core==null)return;
        int tint=switch(piece.material()){
            case "gold"->0xffffcd48;case "diamond"->0xff59faff;case "netherite"->0xff675666;
            case "dawn"->0xffff8c39;case "tide"->0xff3ad3ae;default->0xffddeaff;
        };
        var v=buffers.getBuffer(RenderLayer.getEntityCutout(Identifier.ofVanilla("textures/block/iron_block.png")));
        s.push();
        for(var joint:joints)joint.rotate(s);
        float w=core.maxX-core.minX,h=core.maxY-core.minY,z=core.maxZ-core.minZ;
        s.translate((core.minX+w*.5f)/16,(core.minY+h*.5f)/16,(core.minZ+z*.46f)/16);
        for(int side:new int[]{-1,1}){
            tile(s,v,light,side*(w*.5f+.33f),0,0,.86f,h*.88f,z*.58f,0xff49382f);
            float step=h*.24f;
            for(int j=0;j<3;j++){
                float pad=.81f+.12f*j;
                tile(s,EdgeMetal.on(v),light,side*(w*.5f+pad),(j-1)*step,0,.58f,step*.96f,z*(.52f-.046f*j),tint);
            }
            for(int end=-1;end<=1;end+=2){
                tile(s,v,light,side*(w*.5f+1.25f),0,end*z*.17f,.15f,h*.09f,z*.055f,0xffffcf71);
            }
            tile(s,v,light,side*(w*.5f+1.36f),step,0,.10f,h*.07f,z*.38f,0xff725032);
        }
        tile(s,v,light,0,-h*.5f-.18f,0,w+.95f,.55f,z*.24f,tint);
        s.pop();
    }
    private static void tile(MatrixStack s,VertexConsumer v,int light,float x,float y,float z,float w,float h,float d,int color){
        s.push();s.translate(x/16,y/16,z/16);s.scale(w/4,h/4,d/4);
        TILE.render(s,v,light,OverlayTexture.DEFAULT_UV,color);s.pop();
    }
}
