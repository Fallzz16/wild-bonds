package dev.wildbonds.client;

import dev.wildbonds.persistence.Farmstead;
import net.minecraft.client.model.*;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.*;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

public final class CourierBags {
    private static final RenderLayer HIDE=RenderLayer.getEntityCutoutNoCull(Identifier.of("wildbonds","textures/entity/post_bag.png"));
    private static final ModelPart BAG=build();
    private static ModelPart build(){
        var mesh=new ModelData();
        mesh.getRoot().addChild("case",ModelPartBuilder.create()
            .uv(0,0).cuboid(0,-3,-4,3,6,8)
            .uv(0,14).cuboid(-.1f,-3.5f,-4.15f,3.35f,2.8f,8.3f)
            .uv(24,0).cuboid(3.24f,-2,-.9f,.4f,2,2)
            .uv(24,6).cuboid(.2f,-4,-2,1,1,4),ModelTransform.NONE);
        return TexturedModelData.of(mesh,32,32).createModel();
    }
    public static void draw(MobEntity m,MatrixStack s,VertexConsumerProvider out,int light,int overlay,float dt){
        if(!Farmstead.satchel(m)||m.isInvisible()||m.isBaby()||!(m instanceof AbstractHorseEntity||m instanceof CowEntity
            ||m instanceof PigEntity||m instanceof SheepEntity||m instanceof LlamaEntity||m instanceof GoatEntity))return;
        var v=out.getBuffer(HIDE);
        float width=m.getType().getWidth(),height=m.getType().getHeight();
        float unit=Math.min(1,width);
        for(int sign=-1;sign<=1;sign+=2){
            s.push();
            s.translate(sign*width*.38,1.5-height*.62,width*.21);
            s.scale(sign*unit,unit,unit);
            s.multiply(RotationAxis.POSITIVE_X.rotation(.08f*m.limbAnimator.getSpeed(dt)*(float)Math.sin(m.limbAnimator.getPos(dt)+sign)));
            BAG.render(s,v,light,overlay);
            s.pop();
        }
    }
}
