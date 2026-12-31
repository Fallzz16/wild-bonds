package dev.wildbonds.client;

import dev.wildbonds.persistence.MountArmor;
import dev.wildbonds.persistence.GroundMounts;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.IronGolemEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.model.IronGolemEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.util.math.RotationAxis;

/** A armadura acompanha os ossos já animados, inclusive durante os golpes de mineração. */
final class GolemArmorLayer extends FeatureRenderer<IronGolemEntity,IronGolemEntityModel<IronGolemEntity>> {
    private static final ModelPart PARTS=GolemPlates.build();
    static final ModelPart GLOVE=PARTS.getChild("glove");
    private static final ModelPart HELM=PARTS.getChild("helm"),TORSO=PARTS.getChild("torso"),
        ARM=PARTS.getChild("arm"),CAP=PARTS.getChild("cap"),BOOT=PARTS.getChild("boot"),
        LONG=PARTS.getChild("spine"),SHORT=PARTS.getChild("thorn");

    private GolemArmorLayer(IronGolemEntityRenderer renderer) { super(renderer); }

    static void register() {
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type,renderer,helper,context)->{
            if (renderer instanceof IronGolemEntityRenderer golem) helper.register(new GolemArmorLayer(golem));
        });
    }

    @Override public void render(MatrixStack matrices,VertexConsumerProvider buffers,int light,IronGolemEntity m,
            float limbAngle,float limbDistance,float delta,float time,float yaw,float pitch) {
        var armor=MountArmor.equipped(m);
        if (armor==null || m.isInvisible() || MutationModels.customEquipment(m)) return;
        var vertices=EdgeMetal.on(buffers.getBuffer(RenderLayer.getEntityCutout(armor.texture)));
        ModelPart root=getContextModel().getPart();
        matrices.push();
        root.rotate(matrices);
        cover(matrices,vertices,light,root.getChild("head"),HELM,0,0);
        matrices.push();
        root.getChild("body").rotate(matrices);
        TORSO.render(matrices,vertices,light,OverlayTexture.DEFAULT_UV);
        spike(matrices,vertices,light,0,.7f,0,47,LONG);
        spike(matrices,vertices,light,-6,1.4f,-13,29,LONG);
        spike(matrices,vertices,light,6,1.4f,13,29,LONG);
        spike(matrices,vertices,light,-3.5f,7.2f,-12,18,SHORT);
        spike(matrices,vertices,light,3.5f,7.2f,12,18,SHORT);
        matrices.pop();

        boolean saddle=GroundMounts.saddled(m);
        arm(matrices,vertices,light,root.getChild("right_arm"),-11,!saddle);
        arm(matrices,vertices,light,root.getChild("left_arm"),11,!saddle);
        var right=root.getChild("right_leg");
        var left=root.getChild("left_leg");
        cover(matrices,GroundGait.armor(m,right,vertices),light,right,BOOT,-.5f,-.5f);
        cover(matrices,GroundGait.armor(m,left,vertices),light,left,BOOT,-.5f,-.5f);
        matrices.pop();
    }

    private static void spike(MatrixStack s,VertexConsumer v,int light,float x,float y,float yaw,float lift,ModelPart spike) {
        s.push();
        s.translate(x/16,y/16,7.35f/16);
        s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(yaw));
        s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(lift));
        spike.render(s,v,light,OverlayTexture.DEFAULT_UV);
        s.pop();
    }

    private static void cover(MatrixStack s,VertexConsumer v,int light,ModelPart joint,ModelPart plate,float x,float z) {
        s.push();
        joint.rotate(s);
        s.translate(x/16,0,z/16);
        plate.render(s,v,light,OverlayTexture.DEFAULT_UV);
        s.pop();
    }

    private static void arm(MatrixStack s,VertexConsumer v,int light,ModelPart joint,float x,boolean high) {
        s.push();
        joint.rotate(s);
        s.translate(x/16,0,0);
        ARM.render(s,v,light,OverlayTexture.DEFAULT_UV);
        if (high) CAP.render(s,v,light,OverlayTexture.DEFAULT_UV);
        s.translate(0,27.5f/16,0);
        GLOVE.render(s,v,light,OverlayTexture.DEFAULT_UV);
        s.pop();
    }
}
