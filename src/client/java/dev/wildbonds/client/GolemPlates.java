package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado por scripts/golem_art.py em conjunto com os mapas de textura. */
final class GolemPlates {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        root.addChild("helm",ModelPartBuilder.create()
            .uv(70,46).cuboid(-5f,-13.3f,-6f,10,4,9)
            .uv(40,106).cuboid(-3f,-14.3f,-5f,6,1,7)
            .uv(16,122).cuboid(-5.5f,-10.4f,-7f,11,2,2)
            .uv(42,122).cuboid(-1.5f,-11.3f,-7.55f,3,3,1)
            .uv(66,106).cuboid(-4.5f,-9.4f,2.1f,9,6,2)
            .uv(108,46).cuboid(-5.55f,-9.3f,-5.85f,2,6,7)
            .uv(98,96).cuboid(-6.5f,-10.3f,-4f,2,5,4)
            .uv(32,115).cuboid(-5.6f,-8.35f,-6.4f,2,5,1)
            .uv(108,46).cuboid(3.55f,-9.3f,-5.85f,2,6,7)
            .uv(98,96).cuboid(4.5f,-10.3f,-4f,2,5,4)
            .uv(32,115).cuboid(3.6f,-8.35f,-6.4f,2,5,1),ModelTransform.NONE);
        root.addChild("torso",ModelPartBuilder.create()
            .uv(0,0).cuboid(-9.5f,-2.45f,-6.6f,19,13,12)
            .uv(0,106).cuboid(-9f,-1.85f,-7.55f,18,7,2)
            .uv(80,115).cuboid(-8f,5.15f,-7.25f,16,3,2)
            .uv(50,122).cuboid(-8f,8.15f,-7f,16,2,2)
            .uv(0,60).cuboid(-5.5f,10.55f,-4.6f,11,4,9)
            .uv(0,73).cuboid(-6f,10.55f,-5f,12,2,10)
            .uv(86,122).cuboid(-2f,10f,-5.9f,4,3,1)
            .uv(104,106).cuboid(-2.5f,12.55f,-4.85f,5,6,1)
            .uv(0,122).cuboid(-9.1f,-2.4f,-8f,6,3,2)
            .uv(38,115).cuboid(-7f,12.55f,-5.16f,4,4,2)
            .uv(0,122).cuboid(3.1f,-2.4f,-8f,6,3,2)
            .uv(38,115).cuboid(3f,12.55f,-5.16f,4,4,2)
            .uv(34,85).cuboid(-3.5f,-1.15f,-8.7f,7,8,2)
            .uv(0,46).cuboid(-9f,-1.85f,5.3f,18,12,2)
            .uv(26,25).cuboid(-1.5f,-2.85f,5.75f,3,13,2),ModelTransform.NONE);
        root.addChild("spine",ModelPartBuilder.create()
            .uv(0,115).cuboid(-2.5f,-2.5f,-0.75f,5,5,2)
            .uv(88,106).cuboid(-1.5f,-1.5f,1.25f,3,3,5)
            .uv(96,122).cuboid(-0.5f,-0.5f,6.25f,1,1,3),ModelTransform.NONE);
        root.addChild("thorn",ModelPartBuilder.create()
            .uv(0,115).cuboid(-2.5f,-2.5f,-0.75f,5,5,2)
            .uv(50,115).cuboid(-1.5f,-1.5f,1.25f,3,3,3)
            .uv(104,122).cuboid(-0.5f,-0.5f,4.25f,1,1,2),ModelTransform.NONE);
        root.addChild("arm",ModelPartBuilder.create()
            .uv(62,0).cuboid(-2.5f,-2.65f,-3.5f,5,17,7)
            .uv(40,60).cuboid(-3.5f,1.25f,-4.5f,7,4,9)
            .uv(52,85).cuboid(-3f,5.25f,-4f,6,2,8)
            .uv(80,85).cuboid(-3f,10f,-4f,6,2,8),ModelTransform.NONE);
        root.addChild("cap",ModelPartBuilder.create()
            .uv(36,25).cuboid(-4f,-3.75f,-5f,8,5,10)
            .uv(0,96).cuboid(-3.5f,-4.75f,-4.5f,7,1,9)
            .uv(72,60).cuboid(-4.5f,-0.75f,-5.5f,9,2,11)
            .uv(42,122).cuboid(-1.5f,-3.3f,-5.9f,3,3,1),ModelTransform.NONE);
        root.addChild("glove",ModelPartBuilder.create()
            .uv(86,0).cuboid(-3f,-12.85f,-4f,6,13,8)
            .uv(44,73).cuboid(-3.5f,-13.7f,-4.5f,7,3,9)
            .uv(72,25).cuboid(-3.5f,-9.7f,-4.5f,7,6,9)
            .uv(76,73).cuboid(-3.5f,-2.7f,-4.5f,7,3,9)
            .uv(62,115).cuboid(-3f,-2.6f,-5f,6,3,3),ModelTransform.NONE);
        root.addChild("boot",ModelPartBuilder.create()
            .uv(0,25).cuboid(-3.5f,-3f,-3f,7,15,6)
            .uv(40,46).cuboid(-4f,1f,-3.5f,8,7,7)
            .uv(14,115).cuboid(-3.5f,0.5f,-4.6f,7,5,2)
            .uv(32,96).cuboid(-4f,8f,-4f,8,2,8)
            .uv(0,85).cuboid(-4f,10f,-5f,8,2,9)
            .uv(64,96).cuboid(-4f,12f,-5.06f,8,1,9),ModelTransform.NONE);
        return TexturedModelData.of(data,128,128).createModel();
    }
}
