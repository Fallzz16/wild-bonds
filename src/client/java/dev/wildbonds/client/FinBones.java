package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Articulações terrestres com os mesmos recortes de textura das nadadeiras do Abissal. */
final class FinBones {
    static final ModelPart upper,blade,claw,joint,light;
    static {
        var data=new ModelData();
        var root=data.getRoot();
        root.addChild("upper",ModelPartBuilder.create().uv(234,35).cuboid(0,-1.5f,-1,6,3,2),ModelTransform.NONE);
        root.addChild("joint",ModelPartBuilder.create().uv(170,35).cuboid(-1.5f,-1.5f,-1.5f,3,3,3),ModelTransform.NONE);
        root.addChild("light",ModelPartBuilder.create().uv(132,43).cuboid(-1,-2.4f,-1,2,1,2),ModelTransform.NONE);
        root.addChild("blade",ModelPartBuilder.create().uv(0,43).cuboid(0,-1,-1.5f,8,2,3),ModelTransform.NONE);
        root.addChild("claw",ModelPartBuilder.create().uv(160,43).cuboid(0,-.5f,-.5f,3,1,1),ModelTransform.NONE);
        var bones=TexturedModelData.of(data,256,256).createModel();
        upper=bones.getChild("upper");
        joint=bones.getChild("joint");
        light=bones.getChild("light");
        blade=bones.getChild("blade");
        claw=bones.getChild("claw");
    }
}
