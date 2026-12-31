package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Geometria e UV geradas por scripts/marine_art.py. */
final class MosassauroParts {
    static ModelPart build() {
        var data = new ModelData();
        var root = data.getRoot();
        var body = root.addChild("body", ModelPartBuilder.create(), ModelTransform.NONE);
        var head = root.addChild("head", ModelPartBuilder.create(), ModelTransform.NONE);
        var iris = root.addChild("iris", ModelPartBuilder.create(), ModelTransform.NONE);
        var jaw = root.addChild("jaw", ModelPartBuilder.create(), ModelTransform.NONE);
        var tail = root.addChild("tail", ModelPartBuilder.create(), ModelTransform.NONE);
        var tip = root.addChild("tip", ModelPartBuilder.create(), ModelTransform.NONE);
        var fluke = root.addChild("fluke", ModelPartBuilder.create(), ModelTransform.NONE);
        var finR = root.addChild("finR", ModelPartBuilder.create(), ModelTransform.NONE);
        var finL = root.addChild("finL", ModelPartBuilder.create(), ModelTransform.NONE);
        var saddle = root.addChild("saddle", ModelPartBuilder.create(), ModelTransform.NONE);
        var armor = root.addChild("armor", ModelPartBuilder.create(), ModelTransform.NONE);
        body.addChild("c0", ModelPartBuilder.create().uv(0, 0).cuboid(-16.0f, -13.5f, -41.5f, 32, 27, 83, new Dilation(-3.3f, -3.05f, -8.9f)),
            ModelTransform.of(0f, -0.48f, 1.0f, 0.0f, 0.0f, 0.0f));
        body.addChild("c1", ModelPartBuilder.create().uv(230, 0).cuboid(-13.0f, -4.5f, -40.0f, 26, 9, 80, new Dilation(-2.77f, -1.16f, -8.7f)),
            ModelTransform.of(0f, 7.76f, 0f, 0.0f, 0.0f, 0.0f));
        body.addChild("c2", ModelPartBuilder.create().uv(0, 110).cuboid(-12.0f, -2.5f, -40.0f, 24, 5, 80, new Dilation(-2.65f, -0.48f, -8.6f)),
            ModelTransform.of(0f, -9.26f, 1.0f, 0.0f, 0.0f, 0.0f));
        body.addChild("c3", ModelPartBuilder.create().uv(72, 195).cuboid(-13.5f, -12.0f, -11.0f, 27, 24, 22, new Dilation(-3.07f, -2.7f, -2.3f)),
            ModelTransform.of(0f, -0.5f, 32.4f, -0.05236f, 0.0f, 0.0f));
        body.addChild("c4", ModelPartBuilder.create().uv(170, 195).cuboid(-14.5f, -11.5f, -10.0f, 29, 23, 20, new Dilation(-3.32f, -2.37f, -2.35f)),
            ModelTransform.of(0f, -1.0f, -30.6f, 0.10472f, 0.0f, 0.0f));
        body.addChild("c5", ModelPartBuilder.create().uv(208, 110).cuboid(-1.5f, -2.0f, -38.0f, 3, 4, 76, new Dilation(-0.35f, -0.45f, -8.16f)),
            ModelTransform.of(-11.8f, -7.4f, 0f, 0.0f, 0.0f, 0.506145f));
        body.addChild("c6", ModelPartBuilder.create().uv(208, 110).cuboid(-1.5f, -2.0f, -38.0f, 3, 4, 76, new Dilation(-0.35f, -0.45f, -8.16f)),
            ModelTransform.of(11.8f, -7.4f, 0f, 0.0f, 0.0f, -0.506145f));
        body.addChild("c7", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(-7.02f, -9.38f, -30f, -0.471239f, 0.0f, -0.279253f));
        body.addChild("c8", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(7.02f, -9.38f, -30f, -0.471239f, 0.0f, 0.279253f));
        body.addChild("c9", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(-7.74f, -10.58f, -28.5f, -0.733038f, 0.0f, -0.331613f));
        body.addChild("c10", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(7.74f, -10.58f, -28.5f, -0.733038f, 0.0f, 0.331613f));
        body.addChild("c11", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(-7.02f, -11.06f, -25.0f, -0.471239f, 0.0f, -0.279253f));
        body.addChild("c12", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(7.02f, -11.06f, -25.0f, -0.471239f, 0.0f, 0.279253f));
        body.addChild("c13", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(-7.74f, -12.4f, -23.5f, -0.733038f, 0.0f, -0.331613f));
        body.addChild("c14", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(7.74f, -12.4f, -23.5f, -0.733038f, 0.0f, 0.331613f));
        body.addChild("c15", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(-7.02f, -11.06f, -20f, -0.471239f, 0.0f, -0.279253f));
        body.addChild("c16", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(7.02f, -11.06f, -20f, -0.471239f, 0.0f, 0.279253f));
        body.addChild("c17", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(-7.74f, -12.4f, -18.5f, -0.733038f, 0.0f, -0.331613f));
        body.addChild("c18", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(7.74f, -12.4f, -18.5f, -0.733038f, 0.0f, 0.331613f));
        body.addChild("c19", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(-7.02f, -11.06f, -14.7f, -0.471239f, 0.0f, -0.279253f));
        body.addChild("c20", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(7.02f, -11.06f, -14.7f, -0.471239f, 0.0f, 0.279253f));
        body.addChild("c21", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(-7.74f, -12.4f, -13.2f, -0.733038f, 0.0f, -0.331613f));
        body.addChild("c22", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(7.74f, -12.4f, -13.2f, -0.733038f, 0.0f, 0.331613f));
        body.addChild("c23", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(-7.02f, -11.06f, -9.7f, -0.471239f, 0.0f, -0.279253f));
        body.addChild("c24", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(7.02f, -11.06f, -9.7f, -0.471239f, 0.0f, 0.279253f));
        body.addChild("c25", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(-7.74f, -12.4f, -8.2f, -0.733038f, 0.0f, -0.331613f));
        body.addChild("c26", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(7.74f, -12.4f, -8.2f, -0.733038f, 0.0f, 0.331613f));
        body.addChild("c27", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(-7.02f, -11.06f, 9.8f, -0.471239f, 0.0f, -0.279253f));
        body.addChild("c28", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(7.02f, -11.06f, 9.8f, -0.471239f, 0.0f, 0.279253f));
        body.addChild("c29", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(-7.74f, -12.4f, 11.3f, -0.733038f, 0.0f, -0.331613f));
        body.addChild("c30", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(7.74f, -12.4f, 11.3f, -0.733038f, 0.0f, 0.331613f));
        body.addChild("c31", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(-7.02f, -11.06f, 14.8f, -0.471239f, 0.0f, -0.279253f));
        body.addChild("c32", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(7.02f, -11.06f, 14.8f, -0.471239f, 0.0f, 0.279253f));
        body.addChild("c33", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(-7.74f, -12.4f, 16.3f, -0.733038f, 0.0f, -0.331613f));
        body.addChild("c34", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(7.74f, -12.4f, 16.3f, -0.733038f, 0.0f, 0.331613f));
        body.addChild("c35", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(-7.02f, -11.06f, 19.9f, -0.471239f, 0.0f, -0.279253f));
        body.addChild("c36", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(7.02f, -11.06f, 19.9f, -0.471239f, 0.0f, 0.279253f));
        body.addChild("c37", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(-7.74f, -12.4f, 21.4f, -0.733038f, 0.0f, -0.331613f));
        body.addChild("c38", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(7.74f, -12.4f, 21.4f, -0.733038f, 0.0f, 0.331613f));
        body.addChild("c39", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(-7.02f, -11.06f, 25.0f, -0.471239f, 0.0f, -0.279253f));
        body.addChild("c40", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(7.02f, -11.06f, 25.0f, -0.471239f, 0.0f, 0.279253f));
        body.addChild("c41", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(-7.74f, -12.4f, 26.5f, -0.733038f, 0.0f, -0.331613f));
        body.addChild("c42", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(7.74f, -12.4f, 26.5f, -0.733038f, 0.0f, 0.331613f));
        body.addChild("c43", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(-7.02f, -11.06f, 30f, -0.471239f, 0.0f, -0.279253f));
        body.addChild("c44", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(7.02f, -11.06f, 30f, -0.471239f, 0.0f, 0.279253f));
        body.addChild("c45", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(-7.74f, -12.4f, 31.5f, -0.733038f, 0.0f, -0.331613f));
        body.addChild("c46", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(7.74f, -12.4f, 31.5f, -0.733038f, 0.0f, 0.331613f));
        body.addChild("c47", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(-7.02f, -9.38f, 35.0f, -0.471239f, 0.0f, -0.279253f));
        body.addChild("c48", ModelPartBuilder.create().uv(30, 349).cuboid(-2.5f, -2.0f, -3.5f, 5, 4, 7, new Dilation(-0.65f, -0.27f, -0.93f)),
            ModelTransform.of(7.02f, -9.38f, 35.0f, -0.471239f, 0.0f, 0.279253f));
        body.addChild("c49", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(-7.74f, -10.58f, 36.5f, -0.733038f, 0.0f, -0.331613f));
        body.addChild("c50", ModelPartBuilder.create().uv(284, 349).cuboid(-1.5f, -2.0f, -2.0f, 3, 4, 4, new Dilation(-0.43f, -0.28f, -0.57f)),
            ModelTransform.of(7.74f, -10.58f, 36.5f, -0.733038f, 0.0f, 0.331613f));
        head.addChild("c51", ModelPartBuilder.create().uv(350, 195).cuboid(-15.0f, -9.0f, -11.5f, 30, 18, 23, new Dilation(-3.15f, -1.84f, -2.63f)),
            ModelTransform.of(0f, -2.74f, -39.36f, 0.0f, 0.0f, 0.0f));
        head.addChild("c52", ModelPartBuilder.create().uv(226, 282).cuboid(-11.5f, -3.0f, -9.0f, 23, 6, 18, new Dilation(-2.58f, -0.5f, -1.93f)),
            ModelTransform.of(0f, -8.4f, -40.26f, 0.122173f, 0.0f, 0.0f));
        head.addChild("c53", ModelPartBuilder.create().uv(90, 246).cuboid(-12.5f, -7.0f, -10.0f, 25, 14, 20, new Dilation(-2.69f, -1.69f, -2.11f)),
            ModelTransform.of(0f, -2.72f, -50.8f, 0.10472f, 0.0f, 0.0f));
        head.addChild("c54", ModelPartBuilder.create().uv(0, 282).cuboid(-10.5f, -5.5f, -7.0f, 21, 11, 14, new Dilation(-2.29f, -1.16f, -1.37f)),
            ModelTransform.of(0f, -1.78f, -60.46f, 0.05236f, 0.0f, 0.0f));
        head.addChild("c55", ModelPartBuilder.create().uv(266, 330).cuboid(-9.0f, -4.5f, -3.0f, 18, 9, 6, new Dilation(-1.94f, -0.92f, -0.48f)),
            ModelTransform.of(0f, -1.82f, -66f, 0.0f, 0.0f, 0.0f));
        head.addChild("c56", ModelPartBuilder.create().uv(70, 282).cuboid(-11.5f, -1.5f, -11.0f, 23, 3, 22, new Dilation(-2.38f, -0.48f, -2.21f)),
            ModelTransform.of(0f, 2.36f, -51.08f, 0.0f, 0.0f, 0.0f));
        head.addChild("c57", ModelPartBuilder.create().uv(374, 330).cuboid(-9.5f, -1.0f, -5.5f, 19, 2, 11, new Dilation(-1.87f, -0.13f, -1.11f)),
            ModelTransform.of(0f, 2.3f, -62.8f, 0.0f, 0.0f, 0.0f));
        head.addChild("c58", ModelPartBuilder.create().uv(0, 349).cuboid(-3.0f, -1.5f, -4.5f, 6, 3, 9, new Dilation(-0.69f, -0.26f, -1.01f)),
            ModelTransform.of(-4.56f, -5.72f, -62.48f, 0.139626f, 0.0f, 0.0f));
        head.addChild("c59", ModelPartBuilder.create().uv(0, 349).cuboid(-3.0f, -1.5f, -4.5f, 6, 3, 9, new Dilation(-0.69f, -0.26f, -1.01f)),
            ModelTransform.of(4.56f, -5.72f, -62.48f, 0.139626f, 0.0f, 0.0f));
        head.addChild("c60", ModelPartBuilder.create().uv(384, 349).cuboid(-1.5f, -0.5f, -2.0f, 3, 1, 4, new Dilation(-0.42f, -0.22f, -0.58f)),
            ModelTransform.of(-4.64f, -6.94f, -62.98f, 0.139626f, 0.0f, 0.0f));
        head.addChild("c61", ModelPartBuilder.create().uv(384, 349).cuboid(-1.5f, -0.5f, -2.0f, 3, 1, 4, new Dilation(-0.42f, -0.22f, -0.58f)),
            ModelTransform.of(4.64f, -6.94f, -62.98f, 0.139626f, 0.0f, 0.0f));
        head.addChild("c62", ModelPartBuilder.create().uv(326, 246).cuboid(-3.0f, -7.5f, -6.0f, 6, 15, 12, new Dilation(-0.83f, -1.8f, -1.32f)),
            ModelTransform.of(-10.92f, -3.24f, -37.1f, 0.366519f, -0.191986f, -0.069813f));
        head.addChild("c63", ModelPartBuilder.create().uv(326, 246).cuboid(-3.0f, -7.5f, -6.0f, 6, 15, 12, new Dilation(-0.83f, -1.8f, -1.32f)),
            ModelTransform.of(10.92f, -3.24f, -37.1f, 0.366519f, 0.191986f, 0.069813f));
        head.addChild("c64", ModelPartBuilder.create().uv(182, 307).cuboid(-2.5f, -2.0f, -8.0f, 5, 4, 16, new Dilation(-0.44f, -0.55f, -1.55f)),
            ModelTransform.of(-11.86f, -8.58f, -41.72f, 0.366519f, -0.122173f, -0.139626f));
        head.addChild("c65", ModelPartBuilder.create().uv(182, 307).cuboid(-2.5f, -2.0f, -8.0f, 5, 4, 16, new Dilation(-0.44f, -0.55f, -1.55f)),
            ModelTransform.of(11.86f, -8.58f, -41.72f, 0.366519f, 0.122173f, 0.139626f));
        head.addChild("c66", ModelPartBuilder.create().uv(120, 330).cuboid(-2.0f, -2.5f, -6.0f, 4, 5, 12, new Dilation(-0.49f, -0.71f, -1.36f)),
            ModelTransform.of(-12.26f, -9.14f, -34.84f, 0.575959f, -0.20944f, -0.15708f));
        head.addChild("c67", ModelPartBuilder.create().uv(120, 330).cuboid(-2.0f, -2.5f, -6.0f, 4, 5, 12, new Dilation(-0.49f, -0.71f, -1.36f)),
            ModelTransform.of(12.26f, -9.14f, -34.84f, 0.575959f, 0.20944f, 0.15708f));
        head.addChild("c68", ModelPartBuilder.create().uv(144, 349).cuboid(-1.5f, -1.5f, -3.5f, 3, 3, 7, new Dilation(-0.47f, -0.37f, -0.56f)),
            ModelTransform.of(-13.18f, -12.12f, -31.46f, 0.663225f, -0.20944f, 0.0f));
        head.addChild("c69", ModelPartBuilder.create().uv(144, 349).cuboid(-1.5f, -1.5f, -3.5f, 3, 3, 7, new Dilation(-0.47f, -0.37f, -0.56f)),
            ModelTransform.of(13.18f, -12.12f, -31.46f, 0.663225f, 0.20944f, 0.0f));
        head.addChild("c70", ModelPartBuilder.create().uv(54, 349).cuboid(-1.0f, -2.5f, -3.0f, 2, 5, 6, new Dilation(-0.25f, -0.6003f, -0.7078f)),
            ModelTransform.of(-12.04f, -4.12f, -44.48f, 0.244346f, 0.0f, 0.0f));
        head.addChild("c71", ModelPartBuilder.create().uv(54, 349).cuboid(-1.0f, -2.5f, -3.0f, 2, 5, 6, new Dilation(-0.25f, -0.6003f, -0.7078f)),
            ModelTransform.of(12.04f, -4.12f, -44.48f, 0.244346f, 0.0f, 0.0f));
        head.addChild("c72", ModelPartBuilder.create().uv(164, 349).cuboid(-2.0f, -1.0f, -4.0f, 4, 2, 8, new Dilation(-0.56f, -0.24f, -0.9385f)),
            ModelTransform.of(-11.76f, -6.0354f, -44.24f, 0.314159f, 0.0f, 0.0f));
        head.addChild("c73", ModelPartBuilder.create().uv(164, 349).cuboid(-2.0f, -1.0f, -4.0f, 4, 2, 8, new Dilation(-0.56f, -0.24f, -0.9385f)),
            ModelTransform.of(11.76f, -6.0354f, -44.24f, 0.314159f, 0.0f, 0.0f));
        iris.addChild("c74", ModelPartBuilder.create().uv(272, 349).cuboid(-0.5f, -2.0f, -2.5f, 1, 4, 5, new Dilation(-0.32f, -0.6184f, -0.6788f)),
            ModelTransform.of(-12.816f, 0f, -44.66f, 0.244346f, 0.0f, 0.0f));
        iris.addChild("c75", ModelPartBuilder.create().uv(272, 349).cuboid(-0.5f, -2.0f, -2.5f, 1, 4, 5, new Dilation(-0.32f, -0.6184f, -0.6788f)),
            ModelTransform.of(12.816f, 0f, -44.66f, 0.244346f, 0.0f, 0.0f));
        iris.addChild("c76", ModelPartBuilder.create().uv(406, 349).cuboid(-0.5f, -1.5f, -1.0f, 1, 3, 2, new Dilation(-0.38f, -0.3225f, -0.2307f)),
            ModelTransform.of(-13.05f, 0f, -44.98f, 0.0f, 0.0f, 0.0f));
        iris.addChild("c77", ModelPartBuilder.create().uv(406, 349).cuboid(-0.5f, -1.5f, -1.0f, 1, 3, 2, new Dilation(-0.38f, -0.3225f, -0.2307f)),
            ModelTransform.of(13.05f, 0f, -44.98f, 0.0f, 0.0f, 0.0f));
        iris.addChild("c78", ModelPartBuilder.create().uv(484, 349).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(-0.37f, -0.0761f, -0.0604f)),
            ModelTransform.of(-13.22f, -0.785f, -45.6394f, 0.0f, 0.0f, 0.0f));
        iris.addChild("c79", ModelPartBuilder.create().uv(484, 349).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(-0.37f, -0.0761f, -0.0604f)),
            ModelTransform.of(13.22f, -0.785f, -45.6394f, 0.0f, 0.0f, 0.0f));
        head.addChild("c80", ModelPartBuilder.create().uv(362, 246).cuboid(-3.5f, -5.5f, -8.0f, 7, 11, 16, new Dilation(-0.92f, -1.27f, -1.69f)),
            ModelTransform.of(-10.74f, 0.26f, -38.18f, -0.226893f, -0.15708f, 0.0f));
        head.addChild("c81", ModelPartBuilder.create().uv(362, 246).cuboid(-3.5f, -5.5f, -8.0f, 7, 11, 16, new Dilation(-0.92f, -1.27f, -1.69f)),
            ModelTransform.of(10.74f, 0.26f, -38.18f, -0.226893f, 0.15708f, 0.0f));
        head.addChild("c82", ModelPartBuilder.create().uv(140, 307).cuboid(-2.0f, -2.0f, -8.5f, 4, 4, 17, new Dilation(-0.47f, -0.34f, -1.88f)),
            ModelTransform.of(-11.34f, 2.42f, -40.84f, 0.10472f, -0.20944f, 0.0f));
        head.addChild("c83", ModelPartBuilder.create().uv(140, 307).cuboid(-2.0f, -2.0f, -8.5f, 4, 4, 17, new Dilation(-0.47f, -0.34f, -1.88f)),
            ModelTransform.of(11.34f, 2.42f, -40.84f, 0.10472f, 0.20944f, 0.0f));
        body.addChild("c84", ModelPartBuilder.create().uv(0, 195).cuboid(-4.0f, -11.5f, -14.0f, 8, 23, 28, new Dilation(-0.87f, -2.58f, -2.93f)),
            ModelTransform.of(-10.76f, 0.76f, -23.46f, -0.087266f, -0.122173f, -0.139626f));
        body.addChild("c85", ModelPartBuilder.create().uv(0, 195).cuboid(-4.0f, -11.5f, -14.0f, 8, 23, 28, new Dilation(-0.87f, -2.58f, -2.93f)),
            ModelTransform.of(10.76f, 0.76f, -23.46f, -0.087266f, 0.122173f, 0.139626f));
        body.addChild("c86", ModelPartBuilder.create().uv(152, 330).cuboid(-2.0f, -3.5f, -4.5f, 4, 7, 9, new Dilation(-0.62f, -0.93f, -0.9f)),
            ModelTransform.of(-13.24f, -5.34f, -24.42f, -0.261799f, -0.139626f, -0.244346f));
        body.addChild("c87", ModelPartBuilder.create().uv(152, 330).cuboid(-2.0f, -3.5f, -4.5f, 4, 7, 9, new Dilation(-0.62f, -0.93f, -0.9f)),
            ModelTransform.of(13.24f, -5.34f, -24.42f, -0.261799f, 0.139626f, 0.244346f));
        body.addChild("c88", ModelPartBuilder.create().uv(152, 330).cuboid(-2.0f, -3.5f, -4.5f, 4, 7, 9, new Dilation(-0.62f, -0.93f, -0.9f)),
            ModelTransform.of(-12.5f, -5.34f, -17.56f, -0.261799f, -0.139626f, -0.244346f));
        body.addChild("c89", ModelPartBuilder.create().uv(152, 330).cuboid(-2.0f, -3.5f, -4.5f, 4, 7, 9, new Dilation(-0.62f, -0.93f, -0.9f)),
            ModelTransform.of(12.5f, -5.34f, -17.56f, -0.261799f, 0.139626f, 0.244346f));
        body.addChild("c90", ModelPartBuilder.create().uv(152, 330).cuboid(-2.0f, -3.5f, -4.5f, 4, 7, 9, new Dilation(-0.62f, -0.93f, -0.9f)),
            ModelTransform.of(-11.76f, -5.34f, -10.7f, -0.261799f, -0.139626f, -0.244346f));
        body.addChild("c91", ModelPartBuilder.create().uv(152, 330).cuboid(-2.0f, -3.5f, -4.5f, 4, 7, 9, new Dilation(-0.62f, -0.93f, -0.9f)),
            ModelTransform.of(11.76f, -5.34f, -10.7f, -0.261799f, 0.139626f, 0.244346f));
        head.addChild("c92", ModelPartBuilder.create().uv(70, 349).cuboid(-6.0f, -2.0f, -3.5f, 12, 4, 7, new Dilation(-1.48f, -0.3f, -0.81f)),
            ModelTransform.of(0f, -4.22f, -66.34f, 0.10472f, 0.0f, 0.0f));
        head.addChild("c93", ModelPartBuilder.create().uv(330, 349).cuboid(-1.0f, -2.5f, -1.0f, 2, 5, 2, new Dilation(-0.13f, -0.46f, -0.13f)),
            ModelTransform.of(-5.68f, 3.92f, -65.5f, 0.139626f, 0.0f, 0.10472f));
        head.addChild("c94", ModelPartBuilder.create().uv(330, 349).cuboid(-1.0f, -2.5f, -1.0f, 2, 5, 2, new Dilation(-0.13f, -0.46f, -0.13f)),
            ModelTransform.of(5.68f, 3.92f, -65.5f, 0.139626f, 0.0f, -0.10472f));
        jaw.addChild("c95", ModelPartBuilder.create().uv(408, 246).cuboid(-2.5f, -2.5f, -11.0f, 5, 5, 22, new Dilation(-0.36f, -0.5f, -2.52f)),
            ModelTransform.of(-7.7f, 3.88f, -9.2f, -0.15708f, 0.0f, 0.0f));
        jaw.addChild("c96", ModelPartBuilder.create().uv(408, 246).cuboid(-2.5f, -2.5f, -11.0f, 5, 5, 22, new Dilation(-0.36f, -0.5f, -2.52f)),
            ModelTransform.of(7.7f, 3.88f, -9.2f, -0.15708f, 0.0f, 0.0f));
        jaw.addChild("c97", ModelPartBuilder.create().uv(180, 246).cuboid(-13.0f, -4.0f, -11.0f, 26, 8, 22, new Dilation(-2.71f, -0.9f, -2.39f)),
            ModelTransform.of(0f, 2.76f, -7.3f, -0.05236f, 0.0f, 0.0f));
        jaw.addChild("c98", ModelPartBuilder.create().uv(394, 282).cuboid(-10.5f, -3.5f, -8.0f, 21, 7, 16, new Dilation(-2.3f, -0.94f, -1.55f)),
            ModelTransform.of(0f, 2.3f, -21.1f, 0.0f, 0.0f, 0.0f));
        jaw.addChild("c99", ModelPartBuilder.create().uv(188, 349).cuboid(-9.0f, -3.0f, -2.0f, 18, 6, 4, new Dilation(-2.08f, -0.74f, -0.31f)),
            ModelTransform.of(0f, 2.04f, -27.34f, 0.0f, 0.0f, 0.0f));
        jaw.addChild("c100", ModelPartBuilder.create().uv(0, 307).cuboid(-12.5f, -1.0f, -10.5f, 25, 2, 21, new Dilation(-2.75f, -0.27f, -2.21f)),
            ModelTransform.of(0f, -0.3f, -8.3f, 0.0f, 0.0f, 0.0f));
        jaw.addChild("c101", ModelPartBuilder.create().uv(374, 307).cuboid(-10.0f, -1.0f, -8.5f, 20, 2, 17, new Dilation(-2.11f, -0.39f, -2.01f)),
            ModelTransform.of(0f, -0.44f, -21.68f, 0.0f, 0.0f, 0.0f));
        head.addChild("c102", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.24f, -0.35f, -0.17f)),
            ModelTransform.of(-9.7f, 3.367f, -43.3f, 0.191986f, 0.0f, 0.122173f));
        head.addChild("c103", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.24f, -0.35f, -0.17f)),
            ModelTransform.of(9.7f, 3.367f, -43.3f, 0.191986f, 0.0f, -0.122173f));
        jaw.addChild("c104", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(-8.56f, -1.22f, -5.64f, -0.139626f, 0.0f, 0.0f));
        jaw.addChild("c105", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(8.56f, -1.22f, -5.64f, -0.139626f, 0.0f, 0.0f));
        head.addChild("c106", ModelPartBuilder.create().uv(398, 349).cuboid(-1.0f, -1.5f, -1.0f, 2, 3, 2, new Dilation(-0.24f, -0.22f, -0.17f)),
            ModelTransform.of(-9.7f, 3.2264f, -46.14f, 0.191986f, 0.0f, 0.122173f));
        head.addChild("c107", ModelPartBuilder.create().uv(398, 349).cuboid(-1.0f, -1.5f, -1.0f, 2, 3, 2, new Dilation(-0.24f, -0.22f, -0.17f)),
            ModelTransform.of(9.7f, 3.2264f, -46.14f, 0.191986f, 0.0f, -0.122173f));
        jaw.addChild("c108", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(-8.56f, -1.22f, -8.48f, -0.139626f, 0.0f, 0.0f));
        jaw.addChild("c109", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(8.56f, -1.22f, -8.48f, -0.139626f, 0.0f, 0.0f));
        head.addChild("c110", ModelPartBuilder.create().uv(330, 349).cuboid(-1.0f, -2.5f, -1.0f, 2, 5, 2, new Dilation(-0.24f, -0.58f, -0.17f)),
            ModelTransform.of(-8.92f, 3.4696f, -48.98f, 0.191986f, 0.0f, 0.122173f));
        head.addChild("c111", ModelPartBuilder.create().uv(330, 349).cuboid(-1.0f, -2.5f, -1.0f, 2, 5, 2, new Dilation(-0.24f, -0.58f, -0.17f)),
            ModelTransform.of(8.92f, 3.4696f, -48.98f, 0.191986f, 0.0f, -0.122173f));
        jaw.addChild("c112", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(-7.78f, -1.22f, -11.32f, -0.139626f, 0.0f, 0.0f));
        jaw.addChild("c113", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(7.78f, -1.22f, -11.32f, -0.139626f, 0.0f, 0.0f));
        head.addChild("c114", ModelPartBuilder.create().uv(398, 349).cuboid(-1.0f, -1.5f, -1.0f, 2, 3, 2, new Dilation(-0.24f, -0.21f, -0.17f)),
            ModelTransform.of(-8.92f, 3.2302f, -51.82f, 0.191986f, 0.0f, 0.122173f));
        head.addChild("c115", ModelPartBuilder.create().uv(398, 349).cuboid(-1.0f, -1.5f, -1.0f, 2, 3, 2, new Dilation(-0.24f, -0.21f, -0.17f)),
            ModelTransform.of(8.92f, 3.2302f, -51.82f, 0.191986f, 0.0f, -0.122173f));
        jaw.addChild("c116", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(-7.78f, -1.22f, -14.16f, -0.139626f, 0.0f, 0.0f));
        jaw.addChild("c117", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(7.78f, -1.22f, -14.16f, -0.139626f, 0.0f, 0.0f));
        head.addChild("c118", ModelPartBuilder.create().uv(398, 349).cuboid(-1.0f, -1.5f, -1.0f, 2, 3, 2, new Dilation(-0.24f, -0.43f, -0.17f)),
            ModelTransform.of(-8.92f, 3.1466f, -54.66f, 0.191986f, 0.0f, 0.122173f));
        head.addChild("c119", ModelPartBuilder.create().uv(398, 349).cuboid(-1.0f, -1.5f, -1.0f, 2, 3, 2, new Dilation(-0.24f, -0.43f, -0.17f)),
            ModelTransform.of(8.92f, 3.1466f, -54.66f, 0.191986f, 0.0f, -0.122173f));
        jaw.addChild("c120", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(-7.78f, -1.22f, -17.0f, -0.139626f, 0.0f, 0.0f));
        jaw.addChild("c121", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(7.78f, -1.22f, -17.0f, -0.139626f, 0.0f, 0.0f));
        head.addChild("c122", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.24f, -0.54f, -0.17f)),
            ModelTransform.of(-8.92f, 3.2948f, -57.5f, 0.191986f, 0.0f, 0.122173f));
        head.addChild("c123", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.24f, -0.54f, -0.17f)),
            ModelTransform.of(8.92f, 3.2948f, -57.5f, 0.191986f, 0.0f, -0.122173f));
        jaw.addChild("c124", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(-7.78f, -1.22f, -19.84f, -0.139626f, 0.0f, 0.0f));
        jaw.addChild("c125", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(7.78f, -1.22f, -19.84f, -0.139626f, 0.0f, 0.0f));
        head.addChild("c126", ModelPartBuilder.create().uv(398, 349).cuboid(-1.0f, -1.5f, -1.0f, 2, 3, 2, new Dilation(-0.24f, -0.48f, -0.17f)),
            ModelTransform.of(-7.48f, 3.1276f, -60.34f, 0.191986f, 0.0f, 0.122173f));
        head.addChild("c127", ModelPartBuilder.create().uv(398, 349).cuboid(-1.0f, -1.5f, -1.0f, 2, 3, 2, new Dilation(-0.24f, -0.48f, -0.17f)),
            ModelTransform.of(7.48f, 3.1276f, -60.34f, 0.191986f, 0.0f, -0.122173f));
        jaw.addChild("c128", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(-6.34f, -1.22f, -22.68f, -0.139626f, 0.0f, 0.0f));
        jaw.addChild("c129", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(6.34f, -1.22f, -22.68f, -0.139626f, 0.0f, 0.0f));
        head.addChild("c130", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.24f, -0.25f, -0.17f)),
            ModelTransform.of(-7.48f, 3.405f, -63.18f, 0.191986f, 0.0f, 0.122173f));
        head.addChild("c131", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.24f, -0.25f, -0.17f)),
            ModelTransform.of(7.48f, 3.405f, -63.18f, 0.191986f, 0.0f, -0.122173f));
        jaw.addChild("c132", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(-6.34f, -1.22f, -25.52f, -0.139626f, 0.0f, 0.0f));
        jaw.addChild("c133", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(6.34f, -1.22f, -25.52f, -0.139626f, 0.0f, 0.0f));
        head.addChild("c134", ModelPartBuilder.create().uv(398, 349).cuboid(-1.0f, -1.5f, -1.0f, 2, 3, 2, new Dilation(-0.24f, -0.35f, -0.17f)),
            ModelTransform.of(-7.48f, 3.177f, -66.02f, 0.191986f, 0.0f, 0.122173f));
        head.addChild("c135", ModelPartBuilder.create().uv(398, 349).cuboid(-1.0f, -1.5f, -1.0f, 2, 3, 2, new Dilation(-0.24f, -0.35f, -0.17f)),
            ModelTransform.of(7.48f, 3.177f, -66.02f, 0.191986f, 0.0f, -0.122173f));
        jaw.addChild("c136", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(-6.34f, -1.22f, -28.36f, -0.139626f, 0.0f, 0.0f));
        jaw.addChild("c137", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.32f, -0.58f, -0.33f)),
            ModelTransform.of(6.34f, -1.22f, -28.36f, -0.139626f, 0.0f, 0.0f));
        head.addChild("c138", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.14f, -0.42f, -0.24f)),
            ModelTransform.of(-3.78f, 2.78f, -66.84f, 0.10472f, 0.0f, 0.0f));
        head.addChild("c139", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.14f, -0.42f, -0.24f)),
            ModelTransform.of(3.78f, 2.78f, -66.84f, 0.10472f, 0.0f, 0.0f));
        jaw.addChild("c140", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.28f, -0.62f, -0.34f)),
            ModelTransform.of(-2.24f, -1.06f, -27.7f, -0.122173f, 0.0f, 0.0f));
        jaw.addChild("c141", ModelPartBuilder.create().uv(352, 349).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.28f, -0.62f, -0.34f)),
            ModelTransform.of(2.24f, -1.06f, -27.7f, -0.122173f, 0.0f, 0.0f));
        tail.addChild("c142", ModelPartBuilder.create().uv(366, 110).cuboid(-11.0f, -10.5f, -17.5f, 22, 21, 35, new Dilation(-2.22f, -2.32f, -3.88f)),
            ModelTransform.of(0f, 0.16f, 11.4f, 0.0f, 0.0f, 0.0f));
        tail.addChild("c143", ModelPartBuilder.create().uv(0, 246).cuboid(-7.0f, -2.5f, -15.5f, 14, 5, 31, new Dilation(-1.67f, -0.37f, -3.4f)),
            ModelTransform.of(0f, -7.22f, 10.38f, -0.10472f, 0.0f, 0.0f));
        tip.addChild("c144", ModelPartBuilder.create().uv(268, 195).cuboid(-7.5f, -8.0f, -13.0f, 15, 16, 26, new Dilation(-1.58f, -1.65f, -2.99f)),
            ModelTransform.of(0f, 0.6f, 7.96f, -0.087266f, 0.0f, 0.0f));
        tip.addChild("c145", ModelPartBuilder.create().uv(276, 246).cuboid(-5.0f, -6.5f, -7.5f, 10, 13, 15, new Dilation(-1.05f, -1.48f, -1.55f)),
            ModelTransform.of(0f, 1.4f, 16.5f, -0.069813f, 0.0f, 0.0f));
        tail.addChild("c146", ModelPartBuilder.create().uv(434, 330).cuboid(-2.0f, -2.5f, -4.0f, 4, 5, 8, new Dilation(-0.29f, -0.66f, -0.75f)),
            ModelTransform.of(0f, -8.8f, 2f, -0.401426f, 0.0f, 0.0f));
        tail.addChild("c147", ModelPartBuilder.create().uv(434, 330).cuboid(-2.0f, -2.5f, -4.0f, 4, 5, 8, new Dilation(-0.29f, -0.66f, -0.75f)),
            ModelTransform.of(0f, -8.38f, 8f, -0.401426f, 0.0f, 0.0f));
        tail.addChild("c148", ModelPartBuilder.create().uv(434, 330).cuboid(-2.0f, -2.5f, -4.0f, 4, 5, 8, new Dilation(-0.29f, -0.66f, -0.75f)),
            ModelTransform.of(0f, -7.92f, 14f, -0.401426f, 0.0f, 0.0f));
        tail.addChild("c149", ModelPartBuilder.create().uv(434, 330).cuboid(-2.0f, -2.5f, -4.0f, 4, 5, 8, new Dilation(-0.29f, -0.66f, -0.75f)),
            ModelTransform.of(0f, -7.34f, 20f, -0.401426f, 0.0f, 0.0f));
        tip.addChild("c150", ModelPartBuilder.create().uv(434, 330).cuboid(-2.0f, -2.5f, -4.0f, 4, 5, 8, new Dilation(-0.29f, -0.66f, -0.75f)),
            ModelTransform.of(0f, -5.94f, 2f, -0.401426f, 0.0f, 0.0f));
        tip.addChild("c151", ModelPartBuilder.create().uv(434, 330).cuboid(-2.0f, -2.5f, -4.0f, 4, 5, 8, new Dilation(-0.29f, -0.66f, -0.75f)),
            ModelTransform.of(0f, -5.64f, 8f, -0.401426f, 0.0f, 0.0f));
        fluke.addChild("c152", ModelPartBuilder.create().uv(224, 307).cuboid(-3.0f, -3.0f, -7.0f, 6, 6, 14, new Dilation(-0.49f, -0.556f, -1.35f)),
            ModelTransform.of(0f, -1.664f, 0.635556f, -0.366519f, 0.0f, 0.0f));
        fluke.addChild("c153", ModelPartBuilder.create().uv(178, 330).cuboid(-2.5f, -2.5f, -5.5f, 5, 5, 11, new Dilation(-0.49f, -0.368f, -1.09f)),
            ModelTransform.of(0f, -4.888f, 2.149333f, -0.506145f, 0.0f, 0.0f));
        fluke.addChild("c154", ModelPartBuilder.create().uv(108, 349).cuboid(-2.0f, -2.0f, -3.5f, 4, 4, 7, new Dilation(-0.48f, -0.336f, -0.57f)),
            ModelTransform.of(0f, -7.488f, 4.079111f, -0.628319f, 0.0f, 0.0f));
        fluke.addChild("c155", ModelPartBuilder.create().uv(338, 349).cuboid(-1.5f, -1.5f, -2.0f, 3, 3, 4, new Dilation(-0.42f, -0.148f, -0.33f)),
            ModelTransform.of(0f, -9.776f, 6.043556f, -0.767945f, 0.0f, 0.0f));
        fluke.addChild("c156", ModelPartBuilder.create().uv(308, 282).cuboid(-3.0f, -5.0f, -7.0f, 6, 10, 14, new Dilation(-0.49f, -1.052f, -1.35f)),
            ModelTransform.of(0f, 2.688f, 1.026667f, 0.366519f, 0.0f, 0.0f));
        fluke.addChild("c157", ModelPartBuilder.create().uv(264, 307).cuboid(-2.5f, -4.5f, -5.5f, 5, 9, 11, new Dilation(-0.49f, -1.056f, -1.09f)),
            ModelTransform.of(0f, 7.896f, 3.472f, 0.506145f, 0.0f, 0.0f));
        fluke.addChild("c158", ModelPartBuilder.create().uv(314, 330).cuboid(-2.0f, -3.5f, -3.5f, 4, 7, 7, new Dilation(-0.48f, -0.812f, -0.57f)),
            ModelTransform.of(0f, 12.096f, 6.589333f, 0.628319f, 0.0f, 0.0f));
        fluke.addChild("c159", ModelPartBuilder.create().uv(232, 349).cuboid(-1.5f, -3.0f, -2.0f, 3, 6, 4, new Dilation(-0.42f, -0.816f, -0.33f)),
            ModelTransform.of(0f, 15.792f, 9.762667f, 0.767945f, 0.0f, 0.0f));
        finR.addChild("c160", ModelPartBuilder.create().uv(296, 307).cuboid(-6.5f, -3.0f, -7.0f, 13, 6, 14, new Dilation(-1.22f, -0.51f, -1.55f)),
            ModelTransform.of(-3.74f, 0.0306f, 0f, 0.0f, 0.10472f, 0.0f));
        finR.addChild("c161", ModelPartBuilder.create().uv(74, 330).cuboid(-5.0f, -2.5f, -6.5f, 10, 5, 13, new Dilation(-0.93f, -0.54f, -1.377f)),
            ModelTransform.of(-9.9f, 0.081f, 0.84f, 0.0f, 0.244346f, 0.0f));
        finR.addChild("c162", ModelPartBuilder.create().uv(336, 330).cuboid(-4.5f, -2.0f, -5.0f, 9, 4, 10, new Dilation(-1.09f, -0.43f, -1.2395f)),
            ModelTransform.of(-14.74f, 0.1206f, 2.2f, 0.0f, 0.383972f, 0.0f));
        finR.addChild("c163", ModelPartBuilder.create().uv(246, 349).cuboid(-3.0f, -1.5f, -3.5f, 6, 3, 7, new Dilation(-0.47f, -0.35f, -0.9385f)),
            ModelTransform.of(-18.48f, 0.1512f, 4.18f, 0.0f, 0.523599f, 0.0f));
        finR.addChild("c164", ModelPartBuilder.create().uv(360, 349).cuboid(-2.0f, -1.0f, -2.0f, 4, 2, 4, new Dilation(-0.24f, -0.17f, -0.474f)),
            ModelTransform.of(-20.79f, 0.1701f, 5.72f, 0.0f, 0.593412f, 0.0f));
        finR.addChild("c165", ModelPartBuilder.create().uv(298, 349).cuboid(-6.5f, -2.5f, -1.5f, 13, 5, 3, new Dilation(-1.55f, -0.43f, -0.301f)),
            ModelTransform.of(-9.02f, 0.0738f, -3.379f, 0.0f, 0.226893f, 0.0f));
        finL.addChild("c166", ModelPartBuilder.create().uv(296, 307).cuboid(-6.5f, -3.0f, -7.0f, 13, 6, 14, new Dilation(-1.22f, -0.51f, -1.55f)),
            ModelTransform.of(3.74f, 0.0306f, 0f, 0.0f, -0.10472f, 0.0f));
        finL.addChild("c167", ModelPartBuilder.create().uv(74, 330).cuboid(-5.0f, -2.5f, -6.5f, 10, 5, 13, new Dilation(-0.93f, -0.54f, -1.377f)),
            ModelTransform.of(9.9f, 0.081f, 0.84f, 0.0f, -0.244346f, 0.0f));
        finL.addChild("c168", ModelPartBuilder.create().uv(336, 330).cuboid(-4.5f, -2.0f, -5.0f, 9, 4, 10, new Dilation(-1.09f, -0.43f, -1.2395f)),
            ModelTransform.of(14.74f, 0.1206f, 2.2f, 0.0f, -0.383972f, 0.0f));
        finL.addChild("c169", ModelPartBuilder.create().uv(246, 349).cuboid(-3.0f, -1.5f, -3.5f, 6, 3, 7, new Dilation(-0.47f, -0.35f, -0.9385f)),
            ModelTransform.of(18.48f, 0.1512f, 4.18f, 0.0f, -0.523599f, 0.0f));
        finL.addChild("c170", ModelPartBuilder.create().uv(360, 349).cuboid(-2.0f, -1.0f, -2.0f, 4, 2, 4, new Dilation(-0.24f, -0.17f, -0.474f)),
            ModelTransform.of(20.79f, 0.1701f, 5.72f, 0.0f, -0.593412f, 0.0f));
        finL.addChild("c171", ModelPartBuilder.create().uv(298, 349).cuboid(-6.5f, -2.5f, -1.5f, 13, 5, 3, new Dilation(-1.55f, -0.43f, -0.301f)),
            ModelTransform.of(9.02f, 0.0738f, -3.379f, 0.0f, -0.226893f, 0.0f));
        saddle.addChild("c172", ModelPartBuilder.create().uv(0, 330).cuboid(-10.0f, -1.0f, -8.5f, 20, 2, 17, new Dilation(-2.0f, -0.26f, -1.7f)),
            ModelTransform.of(0f, -11.3f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c173", ModelPartBuilder.create().uv(210, 330).cuboid(-7.0f, -1.0f, -7.0f, 14, 2, 14, new Dilation(-1.35f, -0.35f, -1.37f)),
            ModelTransform.of(0f, -12.28f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c174", ModelPartBuilder.create().uv(458, 330).cuboid(-6.0f, -0.5f, -6.0f, 12, 1, 12, new Dilation(-1.32f, -0.19f, -1.22f)),
            ModelTransform.of(0f, -13.08f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c175", ModelPartBuilder.create().uv(446, 349).cuboid(-6.5f, -1.0f, -1.0f, 13, 2, 2, new Dilation(-1.4f, -0.13f, -0.05f)),
            ModelTransform.of(0f, -13.22f, -4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c176", ModelPartBuilder.create().uv(412, 349).cuboid(-0.5f, -1.0f, -1.5f, 1, 2, 3, new Dilation(-0.04f, -0.16f, -0.48f)),
            ModelTransform.of(-4.74f, -13.3f, -4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c177", ModelPartBuilder.create().uv(412, 349).cuboid(-0.5f, -1.0f, -1.5f, 1, 2, 3, new Dilation(-0.04f, -0.16f, -0.48f)),
            ModelTransform.of(4.74f, -13.3f, -4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c178", ModelPartBuilder.create().uv(446, 349).cuboid(-6.5f, -1.0f, -1.0f, 13, 2, 2, new Dilation(-1.4f, -0.13f, -0.05f)),
            ModelTransform.of(0f, -13.22f, 4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c179", ModelPartBuilder.create().uv(412, 349).cuboid(-0.5f, -1.0f, -1.5f, 1, 2, 3, new Dilation(-0.04f, -0.16f, -0.48f)),
            ModelTransform.of(-4.74f, -13.3f, 4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c180", ModelPartBuilder.create().uv(412, 349).cuboid(-0.5f, -1.0f, -1.5f, 1, 2, 3, new Dilation(-0.04f, -0.16f, -0.48f)),
            ModelTransform.of(4.74f, -13.3f, 4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c181", ModelPartBuilder.create().uv(420, 349).cuboid(-4.5f, -0.5f, -2.0f, 9, 1, 4, new Dilation(-0.83f, 0.07f, -0.34f)),
            ModelTransform.of(-9.43f, -11.14f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c182", ModelPartBuilder.create().uv(420, 349).cuboid(-4.5f, -0.5f, -2.0f, 9, 1, 4, new Dilation(-0.83f, 0.07f, -0.34f)),
            ModelTransform.of(9.43f, -11.14f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c183", ModelPartBuilder.create().uv(462, 246).cuboid(-0.5f, -11.0f, -2.0f, 1, 22, 4, new Dilation(0.08f, -2.28f, -0.35f)),
            ModelTransform.of(-12.86f, -2.5f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c184", ModelPartBuilder.create().uv(462, 246).cuboid(-0.5f, -11.0f, -2.0f, 1, 22, 4, new Dilation(0.08f, -2.28f, -0.35f)),
            ModelTransform.of(12.86f, -2.5f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c185", ModelPartBuilder.create().uv(130, 349).cuboid(-0.5f, -2.5f, -3.0f, 1, 5, 6, new Dilation(-0.05f, -0.47f, -0.76f)),
            ModelTransform.of(-13.5f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c186", ModelPartBuilder.create().uv(130, 349).cuboid(-0.5f, -2.5f, -3.0f, 1, 5, 6, new Dilation(-0.05f, -0.47f, -0.76f)),
            ModelTransform.of(13.5f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c187", ModelPartBuilder.create().uv(376, 349).cuboid(-0.5f, -1.5f, -1.5f, 1, 3, 3, new Dilation(-0.35f, -0.4f, -0.3f)),
            ModelTransform.of(-14.02f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c188", ModelPartBuilder.create().uv(376, 349).cuboid(-0.5f, -1.5f, -1.5f, 1, 3, 3, new Dilation(-0.35f, -0.4f, -0.3f)),
            ModelTransform.of(14.02f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c189", ModelPartBuilder.create().uv(476, 349).cuboid(-0.5f, -0.5f, -1.5f, 1, 1, 3, new Dilation(-0.29f, -0.07f, -0.31f)),
            ModelTransform.of(-14.18f, -2.06f, -0.8f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c190", ModelPartBuilder.create().uv(476, 349).cuboid(-0.5f, -0.5f, -1.5f, 1, 1, 3, new Dilation(-0.29f, -0.07f, -0.31f)),
            ModelTransform.of(14.18f, -2.06f, -0.8f, 0.0f, 0.0f, 0.0f));
        armor.addChild("c191", ModelPartBuilder.create().uv(160, 282).cuboid(-5.5f, -1.5f, -11.0f, 11, 3, 22, new Dilation(-1.1919f, -0.22f, -2.5f)),
            ModelTransform.of(-8.8734f, -10.56f, 2.54f, 0.0f, 0.0f, -0.10472f));
        armor.addChild("c192", ModelPartBuilder.create().uv(160, 282).cuboid(-5.5f, -1.5f, -11.0f, 11, 3, 22, new Dilation(-1.1919f, -0.22f, -2.5f)),
            ModelTransform.of(8.8734f, -10.56f, 2.54f, 0.0f, 0.0f, 0.10472f));
        armor.addChild("c193", ModelPartBuilder.create().uv(92, 307).cuboid(-1.5f, -7.0f, -4.5f, 3, 14, 9, new Dilation(-0.2f, -1.55f, -1.16f)),
            ModelTransform.of(-13.12f, -5.5f, -4.6f, 0.15708f, 0.0f, 0.10472f));
        armor.addChild("c194", ModelPartBuilder.create().uv(92, 307).cuboid(-1.5f, -7.0f, -4.5f, 3, 14, 9, new Dilation(-0.2f, -1.55f, -1.16f)),
            ModelTransform.of(13.12f, -5.5f, -4.6f, 0.15708f, 0.0f, -0.10472f));
        armor.addChild("c195", ModelPartBuilder.create().uv(116, 307).cuboid(-1.5f, -6.5f, -4.5f, 3, 13, 9, new Dilation(-0.2f, -1.55f, -1.16f)),
            ModelTransform.of(-13.252f, -4.8f, 1.58f, 0.15708f, 0.0f, 0.10472f));
        armor.addChild("c196", ModelPartBuilder.create().uv(116, 307).cuboid(-1.5f, -6.5f, -4.5f, 3, 13, 9, new Dilation(-0.2f, -1.55f, -1.16f)),
            ModelTransform.of(13.252f, -4.8f, 1.58f, 0.15708f, 0.0f, -0.10472f));
        armor.addChild("c197", ModelPartBuilder.create().uv(350, 307).cuboid(-1.5f, -5.5f, -4.5f, 3, 11, 9, new Dilation(-0.2f, -1.05f, -1.16f)),
            ModelTransform.of(-13.384f, -4.1f, 7.76f, 0.15708f, 0.0f, 0.10472f));
        armor.addChild("c198", ModelPartBuilder.create().uv(350, 307).cuboid(-1.5f, -5.5f, -4.5f, 3, 11, 9, new Dilation(-0.2f, -1.05f, -1.16f)),
            ModelTransform.of(13.384f, -4.1f, 7.76f, 0.15708f, 0.0f, -0.10472f));
        armor.addChild("c199", ModelPartBuilder.create().uv(348, 282).cuboid(-0.5f, -1.0f, -11.0f, 1, 2, 22, new Dilation(-0.03f, -0.33f, -2.27f)),
            ModelTransform.of(-14.6f, -4.2f, 2.24f, -0.10472f, 0.0f, 0.0f));
        armor.addChild("c200", ModelPartBuilder.create().uv(348, 282).cuboid(-0.5f, -1.0f, -11.0f, 1, 2, 22, new Dilation(-0.03f, -0.33f, -2.27f)),
            ModelTransform.of(14.6f, -4.2f, 2.24f, -0.10472f, 0.0f, 0.0f));
        return TexturedModelData.of(data, 512, 512).createModel();
    }
}
