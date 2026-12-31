package dev.wildbonds.client;

import dev.wildbonds.persistence.Mutation;
import dev.wildbonds.persistence.MountArmor;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;

/** Segmentos próprios no material da aranha em uso, acompanhando também os pacotes de recursos. */
final class SpiderLimbs<T extends LivingEntity,M extends EntityModel<T>> extends FeatureRenderer<T,M> {
    static void register() {
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type,renderer,helper,context)->{
            if (type==EntityType.SPIDER || type==EntityType.CAVE_SPIDER) attach(renderer,helper);
        });
    }

    private static <T extends LivingEntity,M extends EntityModel<T>> void attach(
            LivingEntityRenderer<T,M> renderer,LivingEntityFeatureRendererRegistrationCallback.RegistrationHelper helper) {
        helper.register(new SpiderLimbs<>(renderer));
    }

    private final ModelPart shaft;
    private final ModelPart joint;
    private final WallGait.Chain[] legs = new WallGait.Chain[8];
    private final Quaternionf orientation = new Quaternionf();

    private SpiderLimbs(LivingEntityRenderer<T,M> renderer) {
        super(renderer);
        ModelData model = new ModelData();
        var root = model.getRoot();
        root.addChild("segment",ModelPartBuilder.create().uv(18,0).cuboid(0,-1,-1,8,2,2),ModelTransform.NONE);
        root.addChild("knee",ModelPartBuilder.create().uv(24,0).cuboid(-1,-1,-1,2,2,2),ModelTransform.NONE);
        var parts = TexturedModelData.of(model,64,32).createModel();
        shaft = parts.getChild("segment");
        joint = parts.getChild("knee");
    }

    @Override public void render(MatrixStack matrices,VertexConsumerProvider buffers,int light,T entity,
            float limbAngle,float limbDistance,float delta,float time,float yaw,float pitch) {
        if (!(entity instanceof SpiderEntity spider) || !WallGait.enabled(spider)) return;
        WallGait.sample(spider).pose(spider,delta,legs);
        int overlay = LivingEntityRenderer.getOverlay(spider,0);
        if (WallGait.mutant(spider)) {
            var frame=CompanionMotion.current(spider);
            if (frame!=null) {
                var a=frame.action;
                yaw+=16*a.shake+8*a.swingSide()*a.contact;
                pitch+=-29*a.yawn+14*a.stretch-21*a.contact+9*a.brace;
                yaw=yaw*(1-.92f*frame.sleep)+34*frame.look+22*frame.sleep*frame.side+7*frame.twitch;
                pitch=pitch*(1-.92f*frame.sleep)+17*frame.sleep+16*frame.sniff+4*frame.drift+8*frame.nuzzle;
            }
            var form=Mutation.of(spider);
            if (form!=null)
                MutationModels.spider(form,spider,legs,matrices,buffers,light,overlay,time,yaw,pitch);
            else IronSpiderModel.draw(spider,legs,matrices,buffers,light,overlay,time,yaw,pitch,limbDistance);
            return;
        }
        Identifier material=getTexture(entity);
        var vertices = buffers.getBuffer(RenderLayer.getEntityCutoutNoCull(material));
        matrices.push();
        // Em setupTransforms o modelo tem Y para baixo, Z para trás e origem a 1,501 bloco.
        matrices.translate(0,1.501,0);
        matrices.scale(1,-1,-1);
        for (var leg : legs) {
            segment(matrices,vertices,light,overlay,leg.hip(),leg.knee(),1f);
            segment(matrices,vertices,light,overlay,leg.knee(),leg.ankle(),.84f);
            segment(matrices,vertices,light,overlay,leg.ankle(),leg.tip(),.54f);
            matrices.push();
            var knee=leg.knee();
            matrices.translate(knee.x,knee.y,knee.z);
            matrices.scale(1.13f,1.13f,1.13f);
            joint.render(matrices,vertices,light,overlay);
            matrices.pop();
        }
        // Use os mesmos joelhos calculados pelo apoio procedural, inclusive de cabeça para baixo.
        var armor=MountArmor.equipped(spider);
        if (armor!=null) {
            var metal=buffers.getBuffer(RenderLayer.getEntityCutout(armor.texture));
            var guard=HerdArmorLayer.plates(MountArmor.SPIDER).getChild("joint");
            for (var leg:legs) {
                matrices.push();
                var knee=leg.knee();
                matrices.translate(knee.x,knee.y,knee.z);
                guard.render(matrices,metal,light,OverlayTexture.DEFAULT_UV);
                matrices.pop();
            }
        }
        matrices.pop();
    }

    private void segment(MatrixStack matrices, VertexConsumer vertices, int light, int overlay,
                         Vec3d start, Vec3d end, float width) {
        Vec3d d=end.subtract(start);
        float length=(float)d.length();
        if (length<.0001f) return;
        matrices.push();
        matrices.translate(start.x,start.y,start.z);
        orientation.rotationY((float)-Math.atan2(d.z,d.x)).rotateZ((float)Math.atan2(d.y,d.horizontalLength()));
        matrices.multiply(orientation);
        matrices.scale(length*2,width,width);
        shaft.render(matrices,vertices,light,overlay);
        matrices.pop();
    }
}
