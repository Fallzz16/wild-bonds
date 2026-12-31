package dev.wildbonds.client;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Vector3f;

/** As juntas usam a referência da sela. As peças usam o sistema nativo de pixels do ModelPart. */
record FlightSculpture(ModelPart root, Vector3f shoulder, Vector3f wrist, Vector3f neck,
                       Vector3f hip, Vector3f tailBase, float eyeY) {
    void draw(String joint, MatrixStack matrices, VertexConsumer vertices, int light, int overlay) {
        draw(joint,matrices,vertices,light,overlay,-1);
    }
    void draw(String joint, MatrixStack matrices, VertexConsumer vertices, int light, int overlay,int tint) {
        matrices.push();
        matrices.scale(16, -16, -16);
        root.getChild(joint).render(matrices, vertices, light, overlay,tint);
        matrices.pop();
    }
}
