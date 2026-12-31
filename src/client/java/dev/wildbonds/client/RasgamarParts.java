package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Geometria e UV geradas por scripts/marine_art.py. */
final class RasgamarParts {
    static ModelPart build() {
        var data = new ModelData();
        var root = data.getRoot();
        var body = root.addChild("body", ModelPartBuilder.create(), ModelTransform.NONE);
        var dorsal = root.addChild("dorsal", ModelPartBuilder.create(), ModelTransform.NONE);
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
        body.addChild("c0", ModelPartBuilder.create().uv(0, 0).cuboid(-19.0f, -15.5f, -26.5f, 38, 31, 53, new Dilation(-4.76f, -4.13f, -6.7f)),
            ModelTransform.of(0f, -0.04f, -2.8f, 0.0f, 0.0f, 0.0f));
        body.addChild("c1", ModelPartBuilder.create().uv(182, 0).cuboid(-16.5f, -5.0f, -25.5f, 33, 10, 51, new Dilation(-4.37f, -1.22f, -6.54f)),
            ModelTransform.of(0f, 7.36f, -4.04f, 0.0f, 0.0f, 0.0f));
        body.addChild("c2", ModelPartBuilder.create().uv(0, 84).cuboid(-16.0f, -3.5f, -25.5f, 32, 7, 51, new Dilation(-4.04f, -0.96f, -6.5f)),
            ModelTransform.of(0f, -9.14f, -2f, 0.0f, 0.0f, 0.0f));
        body.addChild("c3", ModelPartBuilder.create().uv(246, 84).cuboid(-15.5f, -12.0f, -11.0f, 31, 24, 22, new Dilation(-3.93f, -3.04f, -2.8f)),
            ModelTransform.of(0f, 0.16f, 17.92f, -0.034907f, 0.0f, 0.0f));
        dorsal.addChild("c4", ModelPartBuilder.create().uv(376, 142).cuboid(-4.0f, -6.0f, -10.0f, 8, 12, 20, new Dilation(-0.92f, -1.65f, -2.55f)),
            ModelTransform.of(0f, -2.38f, 2f, -0.244346f, 0.0f, 0.0f));
        dorsal.addChild("c5", ModelPartBuilder.create().uv(112, 182).cuboid(-3.5f, -7.0f, -8.5f, 7, 14, 17, new Dilation(-0.94f, -1.84f, -2.28f)),
            ModelTransform.of(0f, -8.72f, 3.84f, -0.488692f, 0.0f, 0.0f));
        dorsal.addChild("c6", ModelPartBuilder.create().uv(106, 240).cuboid(-2.5f, -6.0f, -5.0f, 5, 12, 10, new Dilation(-0.71f, -1.38f, -1.2f)),
            ModelTransform.of(0f, -15.68f, 6.92f, -0.593412f, 0.0f, 0.0f));
        dorsal.addChild("c7", ModelPartBuilder.create().uv(84, 282).cuboid(-1.5f, -3.0f, -2.5f, 3, 6, 5, new Dilation(-0.37f, -0.61f, -0.69f)),
            ModelTransform.of(0f, -20.32f, 9.76f, -0.785398f, 0.0f, 0.0f));
        body.addChild("c8", ModelPartBuilder.create().uv(388, 240).cuboid(-3.0f, -2.0f, -7.5f, 6, 4, 15, new Dilation(-0.75f, -0.61f, -2.03f)),
            ModelTransform.of(-10.98f, 7.66f, 18.82f, 0.261799f, -0.418879f, -0.418879f));
        body.addChild("c9", ModelPartBuilder.create().uv(388, 240).cuboid(-3.0f, -2.0f, -7.5f, 6, 4, 15, new Dilation(-0.75f, -0.61f, -2.03f)),
            ModelTransform.of(10.98f, 7.66f, 18.82f, 0.261799f, 0.418879f, 0.418879f));
        body.addChild("c10", ModelPartBuilder.create().uv(200, 263).cuboid(-0.5f, -7.0f, -1.0f, 1, 14, 2, new Dilation(-0.09f, -1.64f, -0.34f)),
            ModelTransform.of(-14.38f, -0.9f, -18.9f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c11", ModelPartBuilder.create().uv(200, 263).cuboid(-0.5f, -7.0f, -1.0f, 1, 14, 2, new Dilation(-0.09f, -1.64f, -0.34f)),
            ModelTransform.of(14.38f, -0.9f, -18.9f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c12", ModelPartBuilder.create().uv(70, 282).cuboid(-0.5f, -5.5f, -0.5f, 1, 11, 1, new Dilation(-0.25f, -1.46f, -0.24f)),
            ModelTransform.of(-14.66f, -0.96f, -18.42f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c13", ModelPartBuilder.create().uv(70, 282).cuboid(-0.5f, -5.5f, -0.5f, 1, 11, 1, new Dilation(-0.25f, -1.46f, -0.24f)),
            ModelTransform.of(14.66f, -0.96f, -18.42f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c14", ModelPartBuilder.create().uv(250, 263).cuboid(-0.5f, -6.5f, -1.0f, 1, 13, 2, new Dilation(-0.09f, -1.62f, -0.34f)),
            ModelTransform.of(-14.38f, -1.2f, -16.32f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c15", ModelPartBuilder.create().uv(250, 263).cuboid(-0.5f, -6.5f, -1.0f, 1, 13, 2, new Dilation(-0.09f, -1.62f, -0.34f)),
            ModelTransform.of(14.38f, -1.2f, -16.32f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c16", ModelPartBuilder.create().uv(74, 282).cuboid(-0.5f, -5.0f, -0.5f, 1, 10, 1, new Dilation(-0.25f, -1.36f, -0.24f)),
            ModelTransform.of(-14.66f, -1.26f, -15.84f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c17", ModelPartBuilder.create().uv(74, 282).cuboid(-0.5f, -5.0f, -0.5f, 1, 10, 1, new Dilation(-0.25f, -1.36f, -0.24f)),
            ModelTransform.of(14.66f, -1.26f, -15.84f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c18", ModelPartBuilder.create().uv(304, 263).cuboid(-0.5f, -6.0f, -1.0f, 1, 12, 2, new Dilation(-0.09f, -1.6f, -0.34f)),
            ModelTransform.of(-14.38f, -1.5f, -13.74f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c19", ModelPartBuilder.create().uv(304, 263).cuboid(-0.5f, -6.0f, -1.0f, 1, 12, 2, new Dilation(-0.09f, -1.6f, -0.34f)),
            ModelTransform.of(14.38f, -1.5f, -13.74f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c20", ModelPartBuilder.create().uv(226, 282).cuboid(-0.5f, -4.5f, -0.5f, 1, 9, 1, new Dilation(-0.25f, -1.26f, -0.24f)),
            ModelTransform.of(-14.66f, -1.56f, -13.26f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c21", ModelPartBuilder.create().uv(226, 282).cuboid(-0.5f, -4.5f, -0.5f, 1, 9, 1, new Dilation(-0.25f, -1.26f, -0.24f)),
            ModelTransform.of(14.66f, -1.56f, -13.26f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c22", ModelPartBuilder.create().uv(488, 263).cuboid(-0.5f, -5.5f, -1.0f, 1, 11, 2, new Dilation(-0.09f, -1.58f, -0.34f)),
            ModelTransform.of(-14.38f, -1.8f, -11.16f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c23", ModelPartBuilder.create().uv(488, 263).cuboid(-0.5f, -5.5f, -1.0f, 1, 11, 2, new Dilation(-0.09f, -1.58f, -0.34f)),
            ModelTransform.of(14.38f, -1.8f, -11.16f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c24", ModelPartBuilder.create().uv(308, 282).cuboid(-0.5f, -4.0f, -0.5f, 1, 8, 1, new Dilation(-0.25f, -1.16f, -0.24f)),
            ModelTransform.of(-14.66f, -1.86f, -10.68f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c25", ModelPartBuilder.create().uv(308, 282).cuboid(-0.5f, -4.0f, -0.5f, 1, 8, 1, new Dilation(-0.25f, -1.16f, -0.24f)),
            ModelTransform.of(14.66f, -1.86f, -10.68f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c26", ModelPartBuilder.create().uv(78, 282).cuboid(-0.5f, -4.5f, -1.0f, 1, 9, 2, new Dilation(-0.09f, -1.06f, -0.34f)),
            ModelTransform.of(-14.38f, -2.1f, -8.58f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c27", ModelPartBuilder.create().uv(78, 282).cuboid(-0.5f, -4.5f, -1.0f, 1, 9, 2, new Dilation(-0.09f, -1.06f, -0.34f)),
            ModelTransform.of(14.38f, -2.1f, -8.58f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c28", ModelPartBuilder.create().uv(312, 282).cuboid(-0.5f, -3.5f, -0.5f, 1, 7, 1, new Dilation(-0.25f, -1.06f, -0.24f)),
            ModelTransform.of(-14.66f, -2.16f, -8.1f, -0.279253f, 0.0f, 0.0f));
        body.addChild("c29", ModelPartBuilder.create().uv(312, 282).cuboid(-0.5f, -3.5f, -0.5f, 1, 7, 1, new Dilation(-0.25f, -1.06f, -0.24f)),
            ModelTransform.of(14.66f, -2.16f, -8.1f, -0.279253f, 0.0f, 0.0f));
        head.addChild("c30", ModelPartBuilder.create().uv(82, 142).cuboid(-18.0f, -9.5f, -10.5f, 36, 19, 21, new Dilation(-4.56f, -2.49f, -2.78f)),
            ModelTransform.of(0f, -3.28f, -26.12f, 0.10472f, 0.0f, 0.0f));
        head.addChild("c31", ModelPartBuilder.create().uv(160, 182).cuboid(-14.0f, -3.5f, -11.5f, 28, 7, 23, new Dilation(-3.46f, -0.83f, -3.11f)),
            ModelTransform.of(0f, -8.08f, -26.24f, 0.191986f, 0.0f, 0.0f));
        head.addChild("c32", ModelPartBuilder.create().uv(272, 142).cuboid(-16.5f, -7.0f, -9.5f, 33, 14, 19, new Dilation(-4.46f, -1.84f, -2.55f)),
            ModelTransform.of(0f, -2.64f, -35.88f, 0.191986f, 0.0f, 0.0f));
        head.addChild("c33", ModelPartBuilder.create().uv(380, 214).cuboid(-13.5f, -5.0f, -6.5f, 27, 10, 13, new Dilation(-3.67f, -1.15f, -1.52f)),
            ModelTransform.of(0f, -1.82f, -42.94f, 0.15708f, 0.0f, 0.0f));
        head.addChild("c34", ModelPartBuilder.create().uv(310, 263).cuboid(-9.0f, -3.5f, -3.5f, 18, 7, 7, new Dilation(-2.48f, -0.81f, -0.73f)),
            ModelTransform.of(0f, -1.3f, -47.98f, 0.122173f, 0.0f, 0.0f));
        head.addChild("c35", ModelPartBuilder.create().uv(496, 282).cuboid(-2.0f, -1.0f, -1.0f, 4, 2, 2, new Dilation(-0.53f, -0.37f, -0.14f)),
            ModelTransform.of(-7.74f, 0.5f, -47.36f, 0.0f, -0.366519f, 0.0f));
        head.addChild("c36", ModelPartBuilder.create().uv(496, 282).cuboid(-2.0f, -1.0f, -1.0f, 4, 2, 2, new Dilation(-0.53f, -0.37f, -0.14f)),
            ModelTransform.of(7.74f, 0.5f, -47.36f, 0.0f, 0.366519f, 0.0f));
        head.addChild("c37", ModelPartBuilder.create().uv(122, 214).cuboid(-2.0f, -5.0f, -7.5f, 4, 10, 15, new Dilation(-0.6f, -1.41f, -1.83f)),
            ModelTransform.of(-12.82f, 2.98f, -26.26f, 0.20944f, 0.087266f, 0.20944f));
        head.addChild("c38", ModelPartBuilder.create().uv(122, 214).cuboid(-2.0f, -5.0f, -7.5f, 4, 10, 15, new Dilation(-0.6f, -1.41f, -1.83f)),
            ModelTransform.of(12.82f, 2.98f, -26.26f, 0.20944f, -0.087266f, -0.20944f));
        head.addChild("c39", ModelPartBuilder.create().uv(430, 240).cuboid(-2.5f, -2.5f, -7.0f, 5, 5, 14, new Dilation(-0.62f, -0.61f, -1.76f)),
            ModelTransform.of(-12.98f, -5.08f, -29.9f, 0.314159f, 0.0f, 0.0f));
        head.addChild("c40", ModelPartBuilder.create().uv(430, 240).cuboid(-2.5f, -2.5f, -7.0f, 5, 5, 14, new Dilation(-0.62f, -0.61f, -1.76f)),
            ModelTransform.of(12.98f, -5.08f, -29.9f, 0.314159f, 0.0f, 0.0f));
        head.addChild("c41", ModelPartBuilder.create().uv(100, 282).cuboid(-1.0f, -2.5f, -3.0f, 2, 5, 6, new Dilation(-0.25f, -0.7576f, -0.8976f)),
            ModelTransform.of(-13.82f, -2.54f, -30.62f, 0.261799f, 0.0f, 0.0f));
        head.addChild("c42", ModelPartBuilder.create().uv(100, 282).cuboid(-1.0f, -2.5f, -3.0f, 2, 5, 6, new Dilation(-0.25f, -0.7576f, -0.8976f)),
            ModelTransform.of(13.82f, -2.54f, -30.62f, 0.261799f, 0.0f, 0.0f));
        head.addChild("c43", ModelPartBuilder.create().uv(230, 282).cuboid(-2.0f, -1.0f, -4.0f, 4, 2, 8, new Dilation(-0.56f, -0.24f, -1.192f)),
            ModelTransform.of(-13.54f, -4.2968f, -30.38f, 0.331613f, 0.0f, 0.0f));
        head.addChild("c44", ModelPartBuilder.create().uv(230, 282).cuboid(-2.0f, -1.0f, -4.0f, 4, 2, 8, new Dilation(-0.56f, -0.24f, -1.192f)),
            ModelTransform.of(13.54f, -4.2968f, -30.38f, 0.331613f, 0.0f, 0.0f));
        iris.addChild("c45", ModelPartBuilder.create().uv(330, 282).cuboid(-0.5f, -1.5f, -2.5f, 1, 3, 5, new Dilation(-0.32f, -0.2328f, -0.8296f)),
            ModelTransform.of(-14.596f, 0f, -30.8f, 0.261799f, 0.0f, 0.0f));
        iris.addChild("c46", ModelPartBuilder.create().uv(330, 282).cuboid(-0.5f, -1.5f, -2.5f, 1, 3, 5, new Dilation(-0.32f, -0.2328f, -0.8296f)),
            ModelTransform.of(14.596f, 0f, -30.8f, 0.261799f, 0.0f, 0.0f));
        iris.addChild("c47", ModelPartBuilder.create().uv(448, 282).cuboid(-0.5f, -1.5f, -1.0f, 1, 3, 2, new Dilation(-0.38f, -0.42f, -0.2944f)),
            ModelTransform.of(-14.83f, 0f, -31.12f, 0.0f, 0.0f, 0.0f));
        iris.addChild("c48", ModelPartBuilder.create().uv(448, 282).cuboid(-0.5f, -1.5f, -1.0f, 1, 3, 2, new Dilation(-0.38f, -0.42f, -0.2944f)),
            ModelTransform.of(14.83f, 0f, -31.12f, 0.0f, 0.0f, 0.0f));
        iris.addChild("c49", ModelPartBuilder.create().uv(8, 295).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(-0.37f, -0.1112f, -0.0968f)),
            ModelTransform.of(-15.0f, -0.72f, -31.7248f, 0.0f, 0.0f, 0.0f));
        iris.addChild("c50", ModelPartBuilder.create().uv(8, 295).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(-0.37f, -0.1112f, -0.0968f)),
            ModelTransform.of(15.0f, -0.72f, -31.7248f, 0.0f, 0.0f, 0.0f));
        body.addChild("c51", ModelPartBuilder.create().uv(166, 84).cuboid(-4.5f, -11.0f, -15.5f, 9, 22, 31, new Dilation(-1.08f, -2.71f, -3.86f)),
            ModelTransform.of(-11.26f, 0.92f, 5.06f, -0.069813f, 0.122173f, -0.087266f));
        body.addChild("c52", ModelPartBuilder.create().uv(166, 84).cuboid(-4.5f, -11.0f, -15.5f, 9, 22, 31, new Dilation(-1.08f, -2.71f, -3.86f)),
            ModelTransform.of(11.26f, 0.92f, 5.06f, -0.069813f, -0.122173f, 0.087266f));
        body.addChild("c53", ModelPartBuilder.create().uv(0, 142).cuboid(-4.0f, -3.5f, -16.5f, 8, 7, 33, new Dilation(-1.09f, -0.96f, -4.19f)),
            ModelTransform.of(-10.4f, 7.74f, 3.64f, -0.069813f, 0.087266f, -0.15708f));
        body.addChild("c54", ModelPartBuilder.create().uv(0, 142).cuboid(-4.0f, -3.5f, -16.5f, 8, 7, 33, new Dilation(-1.09f, -0.96f, -4.19f)),
            ModelTransform.of(10.4f, 7.74f, 3.64f, -0.069813f, -0.087266f, 0.15708f));
        head.addChild("c55", ModelPartBuilder.create().uv(430, 182).cuboid(-3.0f, -5.5f, -7.5f, 6, 11, 15, new Dilation(-0.84f, -1.58f, -2.06f)),
            ModelTransform.of(-11.48f, -0.48f, -32.64f, 0.122173f, -0.20944f, 0.0f));
        head.addChild("c56", ModelPartBuilder.create().uv(430, 182).cuboid(-3.0f, -5.5f, -7.5f, 6, 11, 15, new Dilation(-0.84f, -1.58f, -2.06f)),
            ModelTransform.of(11.48f, -0.48f, -32.64f, 0.122173f, 0.20944f, 0.0f));
        head.addChild("c57", ModelPartBuilder.create().uv(460, 214).cuboid(-2.0f, -1.5f, -10.0f, 4, 3, 20, new Dilation(-0.37f, -0.29f, -2.74f)),
            ModelTransform.of(-11.08f, 3.68f, -31.7f, 0.087266f, -0.122173f, -0.122173f));
        head.addChild("c58", ModelPartBuilder.create().uv(460, 214).cuboid(-2.0f, -1.5f, -10.0f, 4, 3, 20, new Dilation(-0.37f, -0.29f, -2.74f)),
            ModelTransform.of(11.08f, 3.68f, -31.7f, 0.087266f, 0.122173f, 0.122173f));
        head.addChild("c59", ModelPartBuilder.create().uv(316, 282).cuboid(-2.0f, -2.5f, -1.5f, 4, 5, 3, new Dilation(-0.67f, -0.61f, -0.38f)),
            ModelTransform.of(-7.04f, 4.3f, -43.98f, 0.226893f, 0.0f, 0.0f));
        head.addChild("c60", ModelPartBuilder.create().uv(316, 282).cuboid(-2.0f, -2.5f, -1.5f, 4, 5, 3, new Dilation(-0.67f, -0.61f, -0.38f)),
            ModelTransform.of(7.04f, 4.3f, -43.98f, 0.226893f, 0.0f, 0.0f));
        head.addChild("c61", ModelPartBuilder.create().uv(440, 282).cuboid(-1.0f, -1.5f, -1.0f, 2, 3, 2, new Dilation(-0.35f, -0.55f, -0.22f)),
            ModelTransform.of(-7.04f, 6.5f, -43.44f, 0.314159f, 0.0f, 0.0f));
        head.addChild("c62", ModelPartBuilder.create().uv(440, 282).cuboid(-1.0f, -1.5f, -1.0f, 2, 3, 2, new Dilation(-0.35f, -0.55f, -0.22f)),
            ModelTransform.of(7.04f, 6.5f, -43.44f, 0.314159f, 0.0f, 0.0f));
        jaw.addChild("c63", ModelPartBuilder.create().uv(160, 214).cuboid(-3.5f, -3.5f, -9.0f, 7, 7, 18, new Dilation(-0.76f, -0.79f, -2.51f)),
            ModelTransform.of(-9.76f, 4.34f, -11.66f, -0.191986f, -0.174533f, 0.0f));
        jaw.addChild("c64", ModelPartBuilder.create().uv(160, 214).cuboid(-3.5f, -3.5f, -9.0f, 7, 7, 18, new Dilation(-0.76f, -0.79f, -2.51f)),
            ModelTransform.of(9.76f, 4.34f, -11.66f, -0.191986f, 0.174533f, 0.0f));
        head.addChild("c65", ModelPartBuilder.create().uv(306, 182).cuboid(-16.0f, -2.0f, -12.0f, 32, 4, 24, new Dilation(-4.15f, -0.58f, -2.97f)),
            ModelTransform.of(0f, 2.26f, -32.78f, 0.0f, 0.0f, 0.0f));
        head.addChild("c66", ModelPartBuilder.create().uv(116, 282).cuboid(-12.0f, -1.5f, -4.0f, 24, 3, 8, new Dilation(-2.96f, -0.56f, -1.09f)),
            ModelTransform.of(0f, 2.14f, -43.1f, 0.0f, 0.0f, 0.0f));
        jaw.addChild("c67", ModelPartBuilder.create().uv(0, 182).cuboid(-16.5f, -4.5f, -11.5f, 33, 9, 23, new Dilation(-4.24f, -1.03f, -2.88f)),
            ModelTransform.of(0f, 3.28f, -7.02f, 0.017453f, 0.0f, 0.0f));
        jaw.addChild("c68", ModelPartBuilder.create().uv(0, 263).cuboid(-14.0f, -4.0f, -5.5f, 28, 8, 11, new Dilation(-3.71f, -1.06f, -1.28f)),
            ModelTransform.of(0f, 2.78f, -17.08f, -0.10472f, 0.0f, 0.0f));
        jaw.addChild("c69", ModelPartBuilder.create().uv(0, 282).cuboid(-10.5f, -3.5f, -3.0f, 21, 7, 6, new Dilation(-2.9f, -1.07f, -0.78f)),
            ModelTransform.of(0f, 2.14f, -21.48f, -0.15708f, 0.0f, 0.0f));
        jaw.addChild("c70", ModelPartBuilder.create().uv(0, 240).cuboid(-16.0f, -1.0f, -10.5f, 32, 2, 21, new Dilation(-4.17f, -0.17f, -2.63f)),
            ModelTransform.of(0f, -0.32f, -7.56f, 0.0f, 0.0f, 0.0f));
        jaw.addChild("c71", ModelPartBuilder.create().uv(360, 263).cuboid(-13.0f, -1.0f, -6.0f, 26, 2, 12, new Dilation(-3.26f, -0.27f, -1.67f)),
            ModelTransform.of(0f, -0.38f, -17.98f, 0.0f, 0.0f, 0.0f));
        head.addChild("c72", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.47f, -0.64f, -0.34f)),
            ModelTransform.of(-11.78f, 3.32f, -28.68f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c73", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.47f, -0.64f, -0.34f)),
            ModelTransform.of(11.78f, 3.32f, -28.68f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c74", ModelPartBuilder.create().uv(392, 282).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.38f, -0.68f, -0.41f)),
            ModelTransform.of(-11.78f, 5.44f, -28.3f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c75", ModelPartBuilder.create().uv(392, 282).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.38f, -0.68f, -0.41f)),
            ModelTransform.of(11.78f, 5.44f, -28.3f, 0.20944f, 0.0f, 0.0f));
        jaw.addChild("c76", ModelPartBuilder.create().uv(354, 282).cuboid(-1.0f, -2.0f, -1.5f, 2, 4, 3, new Dilation(-0.13f, -0.37f, -0.56f)),
            ModelTransform.of(-10.66f, -1.26f, -7.42f, -0.15708f, 0.0f, 0.0f));
        jaw.addChild("c77", ModelPartBuilder.create().uv(354, 282).cuboid(-1.0f, -2.0f, -1.5f, 2, 4, 3, new Dilation(-0.13f, -0.37f, -0.56f)),
            ModelTransform.of(10.66f, -1.26f, -7.42f, -0.15708f, 0.0f, 0.0f));
        head.addChild("c78", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.47f, -0.64f, -0.34f)),
            ModelTransform.of(-11.78f, 3.32f, -31.54f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c79", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.47f, -0.64f, -0.34f)),
            ModelTransform.of(11.78f, 3.32f, -31.54f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c80", ModelPartBuilder.create().uv(392, 282).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.38f, -0.68f, -0.41f)),
            ModelTransform.of(-11.78f, 5.44f, -31.16f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c81", ModelPartBuilder.create().uv(392, 282).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.38f, -0.68f, -0.41f)),
            ModelTransform.of(11.78f, 5.44f, -31.16f, 0.20944f, 0.0f, 0.0f));
        jaw.addChild("c82", ModelPartBuilder.create().uv(354, 282).cuboid(-1.0f, -2.0f, -1.5f, 2, 4, 3, new Dilation(-0.13f, -0.37f, -0.56f)),
            ModelTransform.of(-10.66f, -1.26f, -10.28f, -0.15708f, 0.0f, 0.0f));
        jaw.addChild("c83", ModelPartBuilder.create().uv(354, 282).cuboid(-1.0f, -2.0f, -1.5f, 2, 4, 3, new Dilation(-0.13f, -0.37f, -0.56f)),
            ModelTransform.of(10.66f, -1.26f, -10.28f, -0.15708f, 0.0f, 0.0f));
        head.addChild("c84", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.47f, -0.64f, -0.34f)),
            ModelTransform.of(-11.78f, 3.32f, -34.4f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c85", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.47f, -0.64f, -0.34f)),
            ModelTransform.of(11.78f, 3.32f, -34.4f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c86", ModelPartBuilder.create().uv(392, 282).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.38f, -0.68f, -0.41f)),
            ModelTransform.of(-11.78f, 5.44f, -34.02f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c87", ModelPartBuilder.create().uv(392, 282).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.38f, -0.68f, -0.41f)),
            ModelTransform.of(11.78f, 5.44f, -34.02f, 0.20944f, 0.0f, 0.0f));
        jaw.addChild("c88", ModelPartBuilder.create().uv(354, 282).cuboid(-1.0f, -2.0f, -1.5f, 2, 4, 3, new Dilation(-0.13f, -0.37f, -0.56f)),
            ModelTransform.of(-10.66f, -1.26f, -13.14f, -0.15708f, 0.0f, 0.0f));
        jaw.addChild("c89", ModelPartBuilder.create().uv(354, 282).cuboid(-1.0f, -2.0f, -1.5f, 2, 4, 3, new Dilation(-0.13f, -0.37f, -0.56f)),
            ModelTransform.of(10.66f, -1.26f, -13.14f, -0.15708f, 0.0f, 0.0f));
        head.addChild("c90", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.47f, -0.64f, -0.34f)),
            ModelTransform.of(-11.78f, 3.32f, -37.26f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c91", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.47f, -0.64f, -0.34f)),
            ModelTransform.of(11.78f, 3.32f, -37.26f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c92", ModelPartBuilder.create().uv(392, 282).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.38f, -0.68f, -0.41f)),
            ModelTransform.of(-11.78f, 5.44f, -36.88f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c93", ModelPartBuilder.create().uv(392, 282).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.38f, -0.68f, -0.41f)),
            ModelTransform.of(11.78f, 5.44f, -36.88f, 0.20944f, 0.0f, 0.0f));
        jaw.addChild("c94", ModelPartBuilder.create().uv(354, 282).cuboid(-1.0f, -2.0f, -1.5f, 2, 4, 3, new Dilation(-0.13f, -0.37f, -0.56f)),
            ModelTransform.of(-10.66f, -1.26f, -16.0f, -0.15708f, 0.0f, 0.0f));
        jaw.addChild("c95", ModelPartBuilder.create().uv(354, 282).cuboid(-1.0f, -2.0f, -1.5f, 2, 4, 3, new Dilation(-0.13f, -0.37f, -0.56f)),
            ModelTransform.of(10.66f, -1.26f, -16.0f, -0.15708f, 0.0f, 0.0f));
        head.addChild("c96", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.47f, -0.64f, -0.34f)),
            ModelTransform.of(-10.54f, 3.32f, -40.12f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c97", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.47f, -0.64f, -0.34f)),
            ModelTransform.of(10.54f, 3.32f, -40.12f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c98", ModelPartBuilder.create().uv(392, 282).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.38f, -0.68f, -0.41f)),
            ModelTransform.of(-10.54f, 5.44f, -39.74f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c99", ModelPartBuilder.create().uv(392, 282).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.38f, -0.68f, -0.41f)),
            ModelTransform.of(10.54f, 5.44f, -39.74f, 0.20944f, 0.0f, 0.0f));
        jaw.addChild("c100", ModelPartBuilder.create().uv(354, 282).cuboid(-1.0f, -2.0f, -1.5f, 2, 4, 3, new Dilation(-0.13f, -0.37f, -0.56f)),
            ModelTransform.of(-9.42f, -1.26f, -18.86f, -0.15708f, 0.0f, 0.0f));
        jaw.addChild("c101", ModelPartBuilder.create().uv(354, 282).cuboid(-1.0f, -2.0f, -1.5f, 2, 4, 3, new Dilation(-0.13f, -0.37f, -0.56f)),
            ModelTransform.of(9.42f, -1.26f, -18.86f, -0.15708f, 0.0f, 0.0f));
        head.addChild("c102", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.47f, -0.64f, -0.34f)),
            ModelTransform.of(-8.68f, 3.32f, -42.98f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c103", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.47f, -0.64f, -0.34f)),
            ModelTransform.of(8.68f, 3.32f, -42.98f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c104", ModelPartBuilder.create().uv(392, 282).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.38f, -0.68f, -0.41f)),
            ModelTransform.of(-8.68f, 5.44f, -42.6f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c105", ModelPartBuilder.create().uv(392, 282).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.38f, -0.68f, -0.41f)),
            ModelTransform.of(8.68f, 5.44f, -42.6f, 0.20944f, 0.0f, 0.0f));
        jaw.addChild("c106", ModelPartBuilder.create().uv(354, 282).cuboid(-1.0f, -2.0f, -1.5f, 2, 4, 3, new Dilation(-0.13f, -0.37f, -0.56f)),
            ModelTransform.of(-7.56f, -1.26f, -21.72f, -0.15708f, 0.0f, 0.0f));
        jaw.addChild("c107", ModelPartBuilder.create().uv(354, 282).cuboid(-1.0f, -2.0f, -1.5f, 2, 4, 3, new Dilation(-0.13f, -0.37f, -0.56f)),
            ModelTransform.of(7.56f, -1.26f, -21.72f, -0.15708f, 0.0f, 0.0f));
        head.addChild("c108", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.28f, -0.35f, -0.57f)),
            ModelTransform.of(-1.56f, 3.72f, -44.76f, 0.15708f, 0.0f, 0.0f));
        head.addChild("c109", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.28f, -0.35f, -0.57f)),
            ModelTransform.of(1.56f, 3.72f, -44.76f, 0.15708f, 0.0f, 0.0f));
        jaw.addChild("c110", ModelPartBuilder.create().uv(364, 282).cuboid(-1.0f, -2.5f, -1.0f, 2, 5, 2, new Dilation(-0.21f, -0.65f, -0.26f)),
            ModelTransform.of(-2.6f, -1.42f, -21.6f, 0.0f, 0.0f, 0.0f));
        jaw.addChild("c111", ModelPartBuilder.create().uv(364, 282).cuboid(-1.0f, -2.5f, -1.0f, 2, 5, 2, new Dilation(-0.21f, -0.65f, -0.26f)),
            ModelTransform.of(2.6f, -1.42f, -21.6f, 0.0f, 0.0f, 0.0f));
        head.addChild("c112", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.28f, -0.35f, -0.57f)),
            ModelTransform.of(-4.9f, 3.72f, -44.76f, 0.15708f, 0.0f, 0.0f));
        head.addChild("c113", ModelPartBuilder.create().uv(342, 282).cuboid(-1.5f, -2.0f, -1.5f, 3, 4, 3, new Dilation(-0.28f, -0.35f, -0.57f)),
            ModelTransform.of(4.9f, 3.72f, -44.76f, 0.15708f, 0.0f, 0.0f));
        jaw.addChild("c114", ModelPartBuilder.create().uv(364, 282).cuboid(-1.0f, -2.5f, -1.0f, 2, 5, 2, new Dilation(-0.21f, -0.65f, -0.26f)),
            ModelTransform.of(-5.94f, -1.42f, -21.6f, 0.0f, 0.0f, 0.0f));
        jaw.addChild("c115", ModelPartBuilder.create().uv(364, 282).cuboid(-1.0f, -2.5f, -1.0f, 2, 5, 2, new Dilation(-0.21f, -0.65f, -0.26f)),
            ModelTransform.of(5.94f, -1.42f, -21.6f, 0.0f, 0.0f, 0.0f));
        tail.addChild("c116", ModelPartBuilder.create().uv(352, 84).cuboid(-11.5f, -10.5f, -12.0f, 23, 21, 24, new Dilation(-3.08f, -2.69f, -2.99f)),
            ModelTransform.of(0f, 0.08f, 6.74f, 0.0f, 0.0f, 0.0f));
        tail.addChild("c117", ModelPartBuilder.create().uv(244, 240).cuboid(-2.0f, -4.5f, -5.5f, 4, 9, 11, new Dilation(-0.39f, -1.07f, -1.53f)),
            ModelTransform.of(0f, -8.9f, 11.36f, -0.453786f, 0.0f, 0.0f));
        tail.addChild("c118", ModelPartBuilder.create().uv(256, 263).cuboid(-2.0f, -3.5f, -4.0f, 4, 7, 8, new Dilation(-0.36f, -0.74f, -0.88f)),
            ModelTransform.of(0f, 8.32f, 11.46f, 0.418879f, 0.0f, 0.0f));
        tip.addChild("c119", ModelPartBuilder.create().uv(196, 142).cuboid(-7.5f, -7.5f, -11.5f, 15, 15, 23, new Dilation(-1.94f, -2.03f, -3.14f)),
            ModelTransform.of(0f, 0f, 6.2f, 0.0f, 0.0f, 0.0f));
        tip.addChild("c120", ModelPartBuilder.create().uv(78, 263).cuboid(-2.0f, -1.5f, -7.5f, 4, 3, 15, new Dilation(-0.37f, -0.52f, -1.93f)),
            ModelTransform.of(-5.56f, 0.26f, 8.38f, 0.0f, -0.15708f, 0.0f));
        tip.addChild("c121", ModelPartBuilder.create().uv(78, 263).cuboid(-2.0f, -1.5f, -7.5f, 4, 3, 15, new Dilation(-0.37f, -0.52f, -1.93f)),
            ModelTransform.of(5.56f, 0.26f, 8.38f, 0.0f, 0.15708f, 0.0f));
        fluke.addChild("c122", ModelPartBuilder.create().uv(262, 182).cuboid(-3.5f, -7.0f, -7.5f, 7, 14, 15, new Dilation(-0.99f, -1.642f, -1.85f)),
            ModelTransform.of(0f, -3.648f, 1.393333f, -0.366519f, 0.0f, 0.0f));
        fluke.addChild("c123", ModelPartBuilder.create().uv(210, 214).cuboid(-2.5f, -6.5f, -6.0f, 5, 13, 12, new Dilation(-0.49f, -1.826f, -1.59f)),
            ModelTransform.of(0f, -10.716f, 4.712f, -0.506145f, 0.0f, 0.0f));
        fluke.addChild("c124", ModelPartBuilder.create().uv(116, 263).cuboid(-2.0f, -5.0f, -4.0f, 4, 10, 8, new Dilation(-0.48f, -1.352f, -1.07f)),
            ModelTransform.of(0f, -16.416f, 8.942667f, -0.628319f, 0.0f, 0.0f));
        fluke.addChild("c125", ModelPartBuilder.create().uv(54, 282).cuboid(-1.5f, -4.0f, -2.5f, 3, 8, 5, new Dilation(-0.42f, -1.036f, -0.83f)),
            ModelTransform.of(0f, -21.432f, 13.249333f, -0.767945f, 0.0f, 0.0f));
        fluke.addChild("c126", ModelPartBuilder.create().uv(244, 214).cuboid(-3.5f, -5.0f, -7.5f, 7, 10, 15, new Dilation(-0.99f, -1.428f, -1.85f)),
            ModelTransform.of(0f, 2.432f, 0.928889f, 0.366519f, 0.0f, 0.0f));
        fluke.addChild("c127", ModelPartBuilder.create().uv(274, 240).cuboid(-2.5f, -4.0f, -6.0f, 5, 8, 12, new Dilation(-0.49f, -0.884f, -1.59f)),
            ModelTransform.of(0f, 7.144f, 3.141333f, 0.506145f, 0.0f, 0.0f));
        fluke.addChild("c128", ModelPartBuilder.create().uv(280, 263).cuboid(-2.0f, -3.5f, -4.0f, 4, 7, 8, new Dilation(-0.48f, -1.068f, -1.07f)),
            ModelTransform.of(0f, 10.944f, 5.961778f, 0.628319f, 0.0f, 0.0f));
        fluke.addChild("c129", ModelPartBuilder.create().uv(254, 282).cuboid(-1.5f, -2.5f, -2.5f, 3, 5, 5, new Dilation(-0.42f, -0.524f, -0.83f)),
            ModelTransform.of(0f, 14.288f, 8.832889f, 0.767945f, 0.0f, 0.0f));
        finR.addChild("c130", ModelPartBuilder.create().uv(288, 214).cuboid(-8.0f, -3.5f, -8.5f, 16, 7, 17, new Dilation(-2.0f, -1.01f, -2.23f)),
            ModelTransform.of(-4.25f, 0.0306f, 0f, 0.0f, 0.10472f, 0.0f));
        finR.addChild("c131", ModelPartBuilder.create().uv(162, 240).cuboid(-6.0f, -2.5f, -8.0f, 12, 5, 16, new Dilation(-1.375f, -0.54f, -2.1062f)),
            ModelTransform.of(-11.25f, 0.081f, 0.84f, 0.0f, 0.244346f, 0.0f));
        finR.addChild("c132", ModelPartBuilder.create().uv(206, 263).cuboid(-5.0f, -2.0f, -6.0f, 10, 4, 12, new Dilation(-1.125f, -0.43f, -1.6737f)),
            ModelTransform.of(-16.75f, 0.1206f, 2.2f, 0.0f, 0.383972f, 0.0f));
        finR.addChild("c133", ModelPartBuilder.create().uv(180, 282).cuboid(-4.0f, -1.5f, -4.0f, 8, 3, 8, new Dilation(-1.125f, -0.35f, -1.0531f)),
            ModelTransform.of(-21.0f, 0.1512f, 4.18f, 0.0f, 0.523599f, 0.0f));
        finR.addChild("c134", ModelPartBuilder.create().uv(372, 282).cuboid(-2.5f, -1.0f, -2.5f, 5, 2, 5, new Dilation(-0.5f, -0.17f, -0.7444f)),
            ModelTransform.of(-23.625f, 0.1701f, 5.72f, 0.0f, 0.593412f, 0.0f));
        finR.addChild("c135", ModelPartBuilder.create().uv(270, 282).cuboid(-7.5f, -3.0f, -2.0f, 15, 6, 4, new Dilation(-1.875f, -0.93f, -0.6206f)),
            ModelTransform.of(-10.25f, 0.0738f, -3.8874f, 0.0f, 0.226893f, 0.0f));
        finL.addChild("c136", ModelPartBuilder.create().uv(288, 214).cuboid(-8.0f, -3.5f, -8.5f, 16, 7, 17, new Dilation(-2.0f, -1.01f, -2.23f)),
            ModelTransform.of(4.25f, 0.0306f, 0f, 0.0f, -0.10472f, 0.0f));
        finL.addChild("c137", ModelPartBuilder.create().uv(162, 240).cuboid(-6.0f, -2.5f, -8.0f, 12, 5, 16, new Dilation(-1.375f, -0.54f, -2.1062f)),
            ModelTransform.of(11.25f, 0.081f, 0.84f, 0.0f, -0.244346f, 0.0f));
        finL.addChild("c138", ModelPartBuilder.create().uv(206, 263).cuboid(-5.0f, -2.0f, -6.0f, 10, 4, 12, new Dilation(-1.125f, -0.43f, -1.6737f)),
            ModelTransform.of(16.75f, 0.1206f, 2.2f, 0.0f, -0.383972f, 0.0f));
        finL.addChild("c139", ModelPartBuilder.create().uv(180, 282).cuboid(-4.0f, -1.5f, -4.0f, 8, 3, 8, new Dilation(-1.125f, -0.35f, -1.0531f)),
            ModelTransform.of(21.0f, 0.1512f, 4.18f, 0.0f, -0.523599f, 0.0f));
        finL.addChild("c140", ModelPartBuilder.create().uv(372, 282).cuboid(-2.5f, -1.0f, -2.5f, 5, 2, 5, new Dilation(-0.5f, -0.17f, -0.7444f)),
            ModelTransform.of(23.625f, 0.1701f, 5.72f, 0.0f, -0.593412f, 0.0f));
        finL.addChild("c141", ModelPartBuilder.create().uv(270, 282).cuboid(-7.5f, -3.0f, -2.0f, 15, 6, 4, new Dilation(-1.875f, -0.93f, -0.6206f)),
            ModelTransform.of(10.25f, 0.0738f, -3.8874f, 0.0f, -0.226893f, 0.0f));
        saddle.addChild("c142", ModelPartBuilder.create().uv(308, 240).cuboid(-11.0f, -1.0f, -9.0f, 22, 2, 18, new Dilation(-3.0f, -0.26f, -2.2f)),
            ModelTransform.of(0f, -11.3f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c143", ModelPartBuilder.create().uv(140, 263).cuboid(-7.5f, -1.0f, -7.5f, 15, 2, 15, new Dilation(-1.85f, -0.35f, -1.87f)),
            ModelTransform.of(0f, -12.28f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c144", ModelPartBuilder.create().uv(436, 263).cuboid(-6.5f, -0.5f, -6.5f, 13, 1, 13, new Dilation(-1.82f, -0.19f, -1.72f)),
            ModelTransform.of(0f, -13.08f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c145", ModelPartBuilder.create().uv(454, 282).cuboid(-7.0f, -1.0f, -1.5f, 14, 2, 3, new Dilation(-1.9f, -0.13f, -0.55f)),
            ModelTransform.of(0f, -13.22f, -4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c146", ModelPartBuilder.create().uv(488, 282).cuboid(-0.5f, -1.0f, -1.5f, 1, 2, 3, new Dilation(-0.04f, -0.16f, -0.48f)),
            ModelTransform.of(-4.74f, -13.3f, -4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c147", ModelPartBuilder.create().uv(488, 282).cuboid(-0.5f, -1.0f, -1.5f, 1, 2, 3, new Dilation(-0.04f, -0.16f, -0.48f)),
            ModelTransform.of(4.74f, -13.3f, -4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c148", ModelPartBuilder.create().uv(454, 282).cuboid(-7.0f, -1.0f, -1.5f, 14, 2, 3, new Dilation(-1.9f, -0.13f, -0.55f)),
            ModelTransform.of(0f, -13.22f, 4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c149", ModelPartBuilder.create().uv(488, 282).cuboid(-0.5f, -1.0f, -1.5f, 1, 2, 3, new Dilation(-0.04f, -0.16f, -0.48f)),
            ModelTransform.of(-4.74f, -13.3f, 4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c150", ModelPartBuilder.create().uv(488, 282).cuboid(-0.5f, -1.0f, -1.5f, 1, 2, 3, new Dilation(-0.04f, -0.16f, -0.48f)),
            ModelTransform.of(4.74f, -13.3f, 4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c151", ModelPartBuilder.create().uv(400, 282).cuboid(-6.0f, -1.0f, -2.0f, 12, 2, 4, new Dilation(-1.74f, -0.43f, -0.34f)),
            ModelTransform.of(-10.02f, -11.14f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c152", ModelPartBuilder.create().uv(400, 282).cuboid(-6.0f, -1.0f, -2.0f, 12, 2, 4, new Dilation(-1.74f, -0.43f, -0.34f)),
            ModelTransform.of(10.02f, -11.14f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c153", ModelPartBuilder.create().uv(418, 182).cuboid(-1.0f, -12.0f, -2.0f, 2, 24, 4, new Dilation(-0.42f, -3.28f, -0.35f)),
            ModelTransform.of(-14.04f, -2.5f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c154", ModelPartBuilder.create().uv(418, 182).cuboid(-1.0f, -12.0f, -2.0f, 2, 24, 4, new Dilation(-0.42f, -3.28f, -0.35f)),
            ModelTransform.of(14.04f, -2.5f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c155", ModelPartBuilder.create().uv(212, 282).cuboid(-0.5f, -2.5f, -3.0f, 1, 5, 6, new Dilation(-0.05f, -0.47f, -0.76f)),
            ModelTransform.of(-14.68f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c156", ModelPartBuilder.create().uv(212, 282).cuboid(-0.5f, -2.5f, -3.0f, 1, 5, 6, new Dilation(-0.05f, -0.47f, -0.76f)),
            ModelTransform.of(14.68f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c157", ModelPartBuilder.create().uv(432, 282).cuboid(-0.5f, -1.5f, -1.5f, 1, 3, 3, new Dilation(-0.35f, -0.4f, -0.3f)),
            ModelTransform.of(-15.2f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c158", ModelPartBuilder.create().uv(432, 282).cuboid(-0.5f, -1.5f, -1.5f, 1, 3, 3, new Dilation(-0.35f, -0.4f, -0.3f)),
            ModelTransform.of(15.2f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c159", ModelPartBuilder.create().uv(0, 295).cuboid(-0.5f, -0.5f, -1.5f, 1, 1, 3, new Dilation(-0.29f, -0.07f, -0.31f)),
            ModelTransform.of(-15.36f, -2.06f, -0.8f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c160", ModelPartBuilder.create().uv(0, 295).cuboid(-0.5f, -0.5f, -1.5f, 1, 1, 3, new Dilation(-0.29f, -0.07f, -0.31f)),
            ModelTransform.of(15.36f, -2.06f, -0.8f, 0.0f, 0.0f, 0.0f));
        armor.addChild("c161", ModelPartBuilder.create().uv(0, 214).cuboid(-6.5f, -1.5f, -11.5f, 13, 3, 23, new Dilation(-1.7966f, -0.22f, -3.0f)),
            ModelTransform.of(-9.6876f, -10.56f, 2.54f, 0.0f, 0.0f, -0.10472f));
        armor.addChild("c162", ModelPartBuilder.create().uv(0, 214).cuboid(-6.5f, -1.5f, -11.5f, 13, 3, 23, new Dilation(-1.7966f, -0.22f, -3.0f)),
            ModelTransform.of(9.6876f, -10.56f, 2.54f, 0.0f, 0.0f, 0.10472f));
        armor.addChild("c163", ModelPartBuilder.create().uv(354, 214).cuboid(-2.0f, -7.5f, -4.5f, 4, 15, 9, new Dilation(-0.7f, -2.05f, -1.16f)),
            ModelTransform.of(-14.3f, -5.5f, -4.6f, 0.15708f, 0.0f, 0.10472f));
        armor.addChild("c164", ModelPartBuilder.create().uv(354, 214).cuboid(-2.0f, -7.5f, -4.5f, 4, 15, 9, new Dilation(-0.7f, -2.05f, -1.16f)),
            ModelTransform.of(14.3f, -5.5f, -4.6f, 0.15708f, 0.0f, -0.10472f));
        armor.addChild("c165", ModelPartBuilder.create().uv(136, 240).cuboid(-2.0f, -6.5f, -4.5f, 4, 13, 9, new Dilation(-0.7f, -1.55f, -1.16f)),
            ModelTransform.of(-14.432f, -4.8f, 1.58f, 0.15708f, 0.0f, 0.10472f));
        armor.addChild("c166", ModelPartBuilder.create().uv(136, 240).cuboid(-2.0f, -6.5f, -4.5f, 4, 13, 9, new Dilation(-0.7f, -1.55f, -1.16f)),
            ModelTransform.of(14.432f, -4.8f, 1.58f, 0.15708f, 0.0f, -0.10472f));
        armor.addChild("c167", ModelPartBuilder.create().uv(218, 240).cuboid(-2.0f, -6.0f, -4.5f, 4, 12, 9, new Dilation(-0.7f, -1.55f, -1.16f)),
            ModelTransform.of(-14.564f, -4.1f, 7.76f, 0.15708f, 0.0f, 0.10472f));
        armor.addChild("c168", ModelPartBuilder.create().uv(218, 240).cuboid(-2.0f, -6.0f, -4.5f, 4, 12, 9, new Dilation(-0.7f, -1.55f, -1.16f)),
            ModelTransform.of(14.564f, -4.1f, 7.76f, 0.15708f, 0.0f, -0.10472f));
        armor.addChild("c169", ModelPartBuilder.create().uv(72, 214).cuboid(-0.5f, -1.0f, -12.0f, 1, 2, 24, new Dilation(-0.03f, -0.33f, -3.27f)),
            ModelTransform.of(-15.78f, -4.2f, 2.24f, -0.10472f, 0.0f, 0.0f));
        armor.addChild("c170", ModelPartBuilder.create().uv(72, 214).cuboid(-0.5f, -1.0f, -12.0f, 1, 2, 24, new Dilation(-0.03f, -0.33f, -3.27f)),
            ModelTransform.of(15.78f, -4.2f, 2.24f, -0.10472f, 0.0f, 0.0f));
        return TexturedModelData.of(data, 512, 512).createModel();
    }
}
