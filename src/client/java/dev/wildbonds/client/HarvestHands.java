package dev.wildbonds.client;

import dev.wildbonds.persistence.Mutation;
import dev.wildbonds.client.mixin.PartCubes;
import dev.wildbonds.mount.HarvestPose;
import dev.wildbonds.persistence.MountArmor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

/** Usa a geometria e a textura ativas do animal, sem mover a câmera durante o golpe. */
public final class HarvestHands {
    private final MatrixStack matrices;
    private final VertexConsumer vertices;
    private final int light;
    private ModelPart armor;

    private HarvestHands(MatrixStack matrices,VertexConsumer vertices,int light) {
        this.matrices=matrices;
        this.vertices=vertices;
        this.light=light;
    }

    public static boolean draw(ClientPlayerEntity player,float delta,MatrixStack matrices,
            VertexConsumerProvider.Immediate buffers,int light) {
        if (FerrabrasView.hands(player,delta,matrices,buffers,light)) return true;
        var m=HarvestMotion.view(player);
        if (m==null || player.isUsingItem()) return false;
        if (player.handSwinging && player.preferredHand!=null && !player.getStackInHand(player.preferredHand).isEmpty())
            return false;
        if (m.isInvisible()) return true;
        var beat=HarvestMotion.beat(m,delta);
        if (beat==null) return false;
        var renderer=MinecraftClient.getInstance().getEntityRenderDispatcher().getRenderer(m);
        if (!(renderer instanceof LivingEntityRenderer<?,?> living)) return false;
        var type=HarvestPose.of(m);
        if (type==null) return false;
        var parts=HarvestMotion.Parts.read(living.getModel(),type);
        if (parts==null) return false;
        matrices.push();
        float recoil=Math.max(0,-beat.force());
        matrices.translate(.016f*beat.glance(),.009f*beat.breath()+.10f*recoil,.12f*recoil);
        if (beat.target()!=null) {
            // Projete a direção do alvo no plano da câmera mesmo se o piloto virar durante a preparação.
            var ray=beat.target().subtract(m.getCameraPosVec(delta)).normalize();
            var left=net.minecraft.util.math.Vec3d.fromPolar(0,player.getYaw()-90);
            var up=player.getRotationVec(delta).crossProduct(left);
            float f=beat.force();
            matrices.translate(-.16*ray.dotProduct(left)*f,.14*ray.dotProduct(up)*f,0);
        }
        var form=Mutation.of(m);
        if (form==Mutation.FERRABRAS) {
            MutationModels.fists(m,matrices,buffers,light,beat,delta);
            matrices.pop();
            return true;
        }
        if (form!=null && type==HarvestPose.RAVAGER) {
            MutationModels.charge(form,m,matrices,buffers,light,beat);
            matrices.pop();
            return true;
        }
        var layer=RenderLayer.getEntityCutoutNoCull(renderer.getTexture(m));
        var hands=new HarvestHands(matrices,buffers.getBuffer(layer),light);
        hands.render(type,parts,beat);
        buffers.draw(layer);
        var armor=MountArmor.equipped(m);
        if (armor!=null) {
            var metal=RenderLayer.getEntityCutout(armor.texture);
            var gloves=new HarvestHands(matrices,buffers.getBuffer(metal),light);
            gloves.armor=type==HarvestPose.GOLEM ? GolemArmorLayer.GLOVE
                : HerdArmorLayer.plates(MountArmor.forType(m.getType())).getChild(switch (type) {
                    case HOGLIN,RAVAGER -> "horn";
                    case PIG -> "muzzle";
                    case MOOSHROOM -> "head";
                    default -> "leg";
                });
            gloves.render(type,parts,beat);
            buffers.draw(metal);
        }
        matrices.pop();
        return true;
    }

    private static ModelPart.Cuboid cube(ModelPart part,int index) {
        if (part==null) return null;
        var cubes=((PartCubes)(Object)part).wildbonds$cubes();
        return index<cubes.size() ? cubes.get(index) : null;
    }

    private void render(HarvestPose type,HarvestMotion.Parts parts,HarvestMotion.Beat beat) {
        float f=beat.force(), sweep=beat.sweep();
        if (type==HarvestPose.GOLEM || type==HarvestPose.PANDA || type==HarvestPose.CAMEL) {
            for (int side=-1;side<=1;side+=2) {
                var limb=cube(side>0 ? parts.right() : parts.left(),0);
                float hit=side>0 ? beat.right() : beat.left();
                float arc=(float)Math.sin(hit*Math.PI);
                boolean paw=type==HarvestPose.PANDA;
                boolean dig=type==HarvestPose.CAMEL;
                float x=side*(.47f+.009f*beat.breath()-(paw?.39f:.27f)*hit+.035f*arc);
                float y=-.36f+side*.009f*beat.glance()+(dig?.09f:.19f)*hit+(dig?.15f:.055f)*arc;
                // A extremidade da pata descreve um arco. A origem do braço fica fora da tela.
                piece(limb,x,y,-.53f-.32f*hit,paw?.20f:dig?.155f:.205f,
                    2.25f-.32f*hit,side*(.26f+.32f*hit),side*(paw?.42f:.16f)*arc,true);
            }
            return;
        }
        var head=parts.head();
        if (head==null) return;
        if (type==HarvestPose.PIG) {
            piece(cube(head,1),.10f*sweep,-.403f+.096f*f,-.55f-.13f*f,.246f,
                -.35f+.46f*f,.25f*sweep,.12f*sweep,false);
            return;
        }
        boolean tusks=type==HarvestPose.HOGLIN;
        boolean cow=type==HarvestPose.MOOSHROOM;
        float shift=cow?.105f*sweep:.035f*sweep;
        if (armor==null || !cow) for (int side=-1;side<=1;side+=2) {
            String name=side>0 ? "right_horn" : "left_horn";
            // Os chifres da coguvaca fazem parte da caixa da cabeça no modelo de quadrúpedes.
            var horn=head.hasChild(name) ? cube(head.getChild(name),0) : cube(head,side>0?1:2);
            float rise=tusks?.19f*f:cow?.055f*f:.09f*f;
            piece(horn,shift+side*(.37f-.053f*f),-.38f+rise,-.55f-.17f*f,
                cow?.060f:tusks?.068f:.091f,tusks?-.8f+.56f*f:-.52f-.52f*f,
                -.08f*side,side*(tusks?-.28f:.21f),false);
        }
        if (armor!=null && !cow) return;
        // A borda superior do focinho fica abaixo do retículo, inclusive no auge da investida.
        piece(cube(head,0),shift,-.55f+.07f*f,-.55f-.12f*f,cow?.39f:.47f,
            .12f+(tusks?-.26f:.26f)*f,.13f*sweep,0,false);
    }

    private void piece(ModelPart.Cuboid box,float x,float y,float z,float width,
                       float pitch,float yaw,float roll,boolean tip) {
        if (box==null || box.maxX<=box.minX) return;
        matrices.push();
        matrices.translate(x,y,z);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotation(yaw));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotation(roll));
        matrices.multiply(RotationAxis.POSITIVE_X.rotation(pitch));
        float scale=width*16/(box.maxX-box.minX);
        matrices.scale(-scale,-scale,scale);
        if (armor==null || armor!=GolemArmorLayer.GLOVE)
            matrices.translate(-(box.minX+box.maxX)/32f,tip ? -box.maxY/16f : -(box.minY+box.maxY)/32f,
                -(box.minZ+box.maxZ)/32f);
        if (armor!=null) armor.render(matrices,vertices,light,OverlayTexture.DEFAULT_UV);
        else box.renderCuboid(matrices.peek(),vertices,light,OverlayTexture.DEFAULT_UV,-1);
        matrices.pop();
    }
}
