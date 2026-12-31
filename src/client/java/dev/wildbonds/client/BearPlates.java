package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado por scripts/bear_art.py em conjunto com os mapas de textura. */
final class BearPlates {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        root.addChild("helm",ModelPartBuilder.create()
            .uv(0,110).cuboid(-4f,-4.4f,-3.75f,8,2,3)
            .uv(0,103).cuboid(-2.5f,-4.6f,-1.5f,5,2,5)
            .uv(60,115).cuboid(-4.5f,-3.25f,-4.1f,9,1,2)
            .uv(116,110).cuboid(-1.5f,-4.65f,-4.4f,3,3,1)
            .uv(114,83).cuboid(-4.35f,-2.65f,-3.3f,1,5,4)
            .uv(22,110).cuboid(-4.54f,1.3f,-2.8f,1,1,4)
            .uv(114,83).cuboid(3.35f,-2.65f,-3.3f,1,5,4)
            .uv(22,110).cuboid(3.54f,1.3f,-2.8f,1,1,4),ModelTransform.NONE);
        root.addChild("body",ModelPartBuilder.create()
            .uv(80,0).cuboid(-6.5f,5.35f,-13.4f,13,10,9)
            .uv(74,83).cuboid(-7f,4.4f,-13.65f,14,4,6)
            .uv(32,110).cuboid(-5f,3.45f,-12.7f,10,1,4)
            .uv(60,110).cuboid(-6.5f,8.35f,-13.9f,13,2,3)
            .uv(20,103).cuboid(-5.5f,10.2f,-13.6f,11,5,2)
            .uv(0,94).cuboid(-3.5f,8.2f,-14.15f,7,8,1)
            .uv(0,0).cuboid(-7.5f,4.6f,2.5f,15,11,11)
            .uv(0,70).cuboid(-7f,3.85f,4.35f,14,4,9)
            .uv(78,94).cuboid(-5f,3.1f,5.0f,10,1,7)
            .uv(0,115).cuboid(-7f,7.7f,11.8f,14,2,2)
            .uv(46,103).cuboid(-6.5f,9.6f,12f,13,5,2)
            .uv(0,94).cuboid(-3.5f,6f,13.4f,7,8,1)
            .uv(52,0).cuboid(5.9f,6.4f,-7.7f,2,8,12)
            .uv(52,0).cuboid(-7.9f,6.4f,-7.7f,2,8,12)
            .uv(46,70).cuboid(6.25f,4.65f,-13.05f,2,7,6)
            .uv(46,70).cuboid(-8.25f,4.65f,-13.05f,2,7,6)
            .uv(16,94).cuboid(6.7f,10.65f,-13.25f,2,2,7)
            .uv(16,94).cuboid(-8.7f,10.65f,-13.25f,2,2,7)
            .uv(34,94).cuboid(6.3f,12.58f,-12.6f,2,3,6)
            .uv(34,94).cuboid(-8.3f,12.58f,-12.6f,2,3,6)
            .uv(76,103).cuboid(6.4f,15.45f,-11.95f,1,1,5)
            .uv(76,103).cuboid(-7.4f,15.45f,-11.95f,1,1,5)
            .uv(0,22).cuboid(6.2f,6.2f,-7.15f,2,5,12)
            .uv(0,22).cuboid(-8.2f,6.2f,-7.15f,2,5,12)
            .uv(78,22).cuboid(6.5f,10.9f,-6.8f,2,4,12)
            .uv(78,22).cuboid(-8.5f,10.9f,-6.8f,2,4,12)
            .uv(62,70).cuboid(6.6f,14.6f,-6.6f,2,1,12)
            .uv(62,70).cuboid(-8.6f,14.6f,-6.6f,2,1,12)
            .uv(80,39).cuboid(7.05f,4.8f,4.4f,2,7,8)
            .uv(80,39).cuboid(-9.05f,4.8f,4.4f,2,7,8)
            .uv(0,83).cuboid(7.3f,10.7f,4.25f,2,2,9)
            .uv(0,83).cuboid(-9.3f,10.7f,4.25f,2,2,9)
            .uv(22,83).cuboid(6.8f,12.6f,4.85f,2,3,8)
            .uv(22,83).cuboid(-8.8f,12.6f,4.85f,2,3,8)
            .uv(112,94).cuboid(7.1f,15.35f,5.2f,1,1,7)
            .uv(112,94).cuboid(-8.1f,15.35f,5.2f,1,1,7),ModelTransform.NONE);
        root.addChild("pad",ModelPartBuilder.create()
            .uv(28,22).cuboid(-6.5f,1.8f,-7.9f,13,5,12)
            .uv(0,55).cuboid(-7f,2.6f,-7.85f,14,3,12),ModelTransform.NONE);
        root.addChild("back",ModelPartBuilder.create()
            .uv(0,39).cuboid(-6.5f,4.15f,-7.95f,13,3,13)
            .uv(32,115).cuboid(-5.5f,3.5f,-7.7f,11,1,3)
            .uv(32,115).cuboid(-5.5f,3.5f,-3.7f,11,1,3)
            .uv(32,115).cuboid(-5.5f,3.5f,0.3f,11,1,3),ModelTransform.NONE);
        root.addChild("long_spike",ModelPartBuilder.create()
            .uv(88,103).cuboid(-2f,-2f,-0.6f,4,4,2)
            .uv(100,103).cuboid(-1.5f,-1.5f,1.4f,3,3,3)
            .uv(82,115).cuboid(-1f,-1f,4.4f,2,2,1)
            .uv(88,115).cuboid(-0.5f,-0.5f,5.4f,1,1,2),ModelTransform.NONE);
        root.addChild("short_spike",ModelPartBuilder.create()
            .uv(88,103).cuboid(-2f,-2f,-0.6f,4,4,2)
            .uv(92,110).cuboid(-1.5f,-1.5f,1.4f,3,3,2)
            .uv(82,115).cuboid(-1f,-1f,3.4f,2,2,1)
            .uv(88,115).cuboid(-0.5f,-0.5f,4.4f,1,1,2),ModelTransform.NONE);
        root.addChild("front",ModelPartBuilder.create()
            .uv(84,55).cuboid(-2.5f,1.35f,-2.5f,5,7,7)
            .uv(90,70).cuboid(-3f,2.12f,-3f,6,5,8)
            .uv(50,94).cuboid(-3f,7.12f,-3.1f,6,1,8)
            .uv(102,110).cuboid(-2.5f,5.8f,-3.4f,5,3,2)
            .uv(116,110).cuboid(-1.5f,2.45f,-3.42f,3,3,1),ModelTransform.NONE);
        root.addChild("hind",ModelPartBuilder.create()
            .uv(52,39).cuboid(-2.5f,1.35f,-2.5f,5,7,9)
            .uv(52,55).cuboid(-3f,2.12f,-3f,6,5,10)
            .uv(42,83).cuboid(-3f,7.12f,-3.1f,6,1,10)
            .uv(102,110).cuboid(-2.5f,5.8f,-3.4f,5,3,2)
            .uv(116,110).cuboid(-1.5f,2.45f,-3.42f,3,3,1),ModelTransform.NONE);
        return TexturedModelData.of(data,128,128).createModel();
    }
}
