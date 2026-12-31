package dev.wildbonds.client;

import dev.wildbonds.client.mixin.AnimalParts;
import dev.wildbonds.persistence.GroundMounts;
import dev.wildbonds.persistence.MountArmor;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.PolarBearEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.model.PolarBearEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.PolarBearEntity;
import net.minecraft.util.math.RotationAxis;

/** Os flancos acompanham o tronco mesmo quando o urso se ergue sobre as patas traseiras. */
final class BearArmorLayer extends FeatureRenderer<PolarBearEntity,PolarBearEntityModel<PolarBearEntity>> {
    private static final ModelPart PARTS=BearPlates.build();
    private static final ModelPart BODY=PARTS.getChild("body"),HELM=PARTS.getChild("helm"),
        HIND=PARTS.getChild("hind"),FRONT=PARTS.getChild("front"),
        PAD=PARTS.getChild("pad"),BACK=PARTS.getChild("back"),
        LONG=PARTS.getChild("long_spike"),SHORT=PARTS.getChild("short_spike");

    private BearArmorLayer(PolarBearEntityRenderer renderer) { super(renderer); }

    static void register() {
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type,renderer,helper,context)->{
            if (renderer instanceof PolarBearEntityRenderer bear) helper.register(new BearArmorLayer(bear));
        });
    }

    // Remova a transformação de repouso após aplicar a pose atual do tronco.
    static void align(MatrixStack matrices,ModelPart body) {
        body.rotate(matrices);
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90));
        matrices.translate(2f/16,-9f/16,-12f/16);
    }

    @Override public void render(MatrixStack matrices,VertexConsumerProvider buffers,int light,PolarBearEntity bear,
            float limbAngle,float limbDistance,float delta,float time,float yaw,float pitch) {
        var armor=MountArmor.equipped(bear);
        if (armor==null || MutationModels.customEquipment(bear) || bear.isInvisible() || bear.isBaby() || !(getContextModel() instanceof AnimalParts parts)) return;
        var vertices=EdgeMetal.on(buffers.getBuffer(RenderLayer.getEntityCutout(armor.texture)));
        var head=parts.wildbonds$heads().iterator();
        if (head.hasNext()) cover(matrices,vertices,light,head.next(),HELM);
        var joints=parts.wildbonds$body().iterator();
        if (!joints.hasNext()) return;
        matrices.push();
        align(matrices,joints.next());
        BODY.render(matrices,vertices,light,OverlayTexture.DEFAULT_UV);
        (GroundMounts.saddled(bear) ? PAD : BACK).render(matrices,vertices,light,OverlayTexture.DEFAULT_UV);
        for (int sign=-1;sign<=1;sign+=2) {
            spike(matrices,vertices,light,sign*8.25f,7.55f,-10.15f,sign*66,17,LONG);
            spike(matrices,vertices,light,sign*8.38f,13.45f,-4.85f,sign*63,-6,SHORT);
            spike(matrices,vertices,light,sign*9f,8f,7.9f,sign*62,13,LONG);
        }
        matrices.pop();

        // QuadrupedEntityModel entrega primeiro o par traseiro e depois o dianteiro.
        for (int i=0;i<4 && joints.hasNext();i++)
        {
            var joint=joints.next();
            cover(matrices,GroundGait.armor(bear,joint,vertices),light,joint,i<2 ? HIND : FRONT);
        }
    }

    private static void spike(MatrixStack s,VertexConsumer v,int light,float x,float y,float z,float yaw,float lift,ModelPart spike) {
        s.push();
        s.translate(x/16,y/16,z/16);
        s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(yaw));
        s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(lift));
        spike.render(s,v,light,OverlayTexture.DEFAULT_UV);
        s.pop();
    }

    private static void cover(MatrixStack s,VertexConsumer v,int light,ModelPart joint,ModelPart plate) {
        s.push();
        joint.rotate(s);
        plate.render(s,v,light,OverlayTexture.DEFAULT_UV);
        s.pop();
    }
}
