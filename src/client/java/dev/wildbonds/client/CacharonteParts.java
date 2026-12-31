package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Geometria e UV geradas por scripts/marine_art.py. */
final class CacharonteParts {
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
        body.addChild("c0", ModelPartBuilder.create().uv(0, 0).cuboid(-22.0f, -14.0f, -44.0f, 44, 28, 88, new Dilation(-4.59f, -3.03f, -9.6f)),
            ModelTransform.of(0f, -0.22f, 1.0f, 0.0f, 0.0f, 0.0f));
        body.addChild("c1", ModelPartBuilder.create().uv(0, 116).cuboid(-19.5f, -5.0f, -43.5f, 39, 10, 87, new Dilation(-4.37f, -1.02f, -9.47f)),
            ModelTransform.of(0f, 8.4f, 1.8f, 0.0f, 0.0f, 0.0f));
        body.addChild("c2", ModelPartBuilder.create().uv(252, 116).cuboid(-17.5f, -2.5f, -37.5f, 35, 5, 75, new Dilation(-3.79f, -0.5f, -8.19f)),
            ModelTransform.of(0f, -9.26f, 3.26f, 0.0f, 0.0f, 0.0f));
        body.addChild("c3", ModelPartBuilder.create().uv(0, 285).cuboid(-18.5f, -12.5f, -15.5f, 37, 25, 31, new Dilation(-4.02f, -2.81f, -3.49f)),
            ModelTransform.of(0f, 0.1f, 39.48f, -0.069813f, 0.0f, 0.0f));
        body.addChild("c4", ModelPartBuilder.create().uv(210, 409).cuboid(-5.5f, -3.5f, -8.0f, 11, 7, 16, new Dilation(-1.34f, -0.71f, -1.61f)),
            ModelTransform.of(0f, -9.76f, 33.28f, -0.314159f, 0.0f, 0.0f));
        body.addChild("c5", ModelPartBuilder.create().uv(226, 455).cuboid(-3.5f, -2.5f, -4.5f, 7, 5, 9, new Dilation(-0.76f, -0.68f, -1.09f)),
            ModelTransform.of(0f, -11.48f, 35.82f, -0.366519f, 0.0f, 0.0f));
        body.addChild("c6", ModelPartBuilder.create().uv(238, 379).cuboid(-20.0f, -4.5f, -8.5f, 40, 9, 17, new Dilation(-4.39f, -0.84f, -1.71f)),
            ModelTransform.of(0f, -7.92f, -27.22f, 0.069813f, 0.0f, 0.0f));
        head.addChild("c7", ModelPartBuilder.create().uv(0, 213).cuboid(-20.5f, -13.0f, -23.0f, 41, 26, 46, new Dilation(-4.3721f, -2.96f, -5.12f)),
            ModelTransform.of(0.0f, -1.82f, -45.28f, 0.017453f, 0.0f, 0.0f));
        head.addChild("c8", ModelPartBuilder.create().uv(136, 285).cuboid(-17.5f, -2.0f, -21.0f, 35, 4, 42, new Dilation(-3.76175f, -0.34f, -4.57f)),
            ModelTransform.of(0.0f, -11.12f, -44.14f, 0.017453f, 0.0f, 0.0f));
        head.addChild("c9", ModelPartBuilder.create().uv(342, 341).cuboid(-18.5f, -10.0f, -5.0f, 37, 20, 10, new Dilation(-3.9115f, -1.99f, -1.13f)),
            ModelTransform.of(0.0f, -1.92f, -63.12f, 0.05236f, 0.0f, 0.0f));
        head.addChild("c10", ModelPartBuilder.create().uv(348, 434).cuboid(-17.0f, -3.0f, -5.5f, 34, 6, 11, new Dilation(-3.81665f, -0.68f, -1.14f)),
            ModelTransform.of(0.0f, -9.58f, -60.72f, 0.331613f, 0.0f, 0.0f));
        head.addChild("c11", ModelPartBuilder.create().uv(0, 434).cuboid(-15.5f, -8.0f, -2.5f, 31, 16, 5, new Dilation(-3.2027f, -1.79f, -0.66f)),
            ModelTransform.of(0.0f, -1.74f, -66.74f, 0.0f, 0.0f, 0.0f));
        head.addChild("c12", ModelPartBuilder.create().uv(258, 455).cuboid(-4.5f, -1.0f, -6.0f, 9, 2, 12, new Dilation(-1.0453f, -0.15f, -1.39f)),
            ModelTransform.of(-6.6409f, -12.6f, -54.34f, 0.05236f, 0.20944f, 0.0f));
        head.addChild("c13", ModelPartBuilder.create().uv(218, 472).cuboid(-2.0f, -0.5f, -4.0f, 4, 1, 8, new Dilation(-0.2995f, -0.2f, -0.73f)),
            ModelTransform.of(-6.8557f, -13.58f, -54.34f, 0.05236f, 0.20944f, 0.0f));
        head.addChild("c14", ModelPartBuilder.create().uv(444, 379).cuboid(-1.5f, -5.0f, -7.5f, 3, 10, 15, new Dilation(-0.4618f, -0.92f, -1.51f)),
            ModelTransform.of(-16.0742f, 0.88f, -35.38f, 0.15708f, 0.0f, 0.0f));
        head.addChild("c15", ModelPartBuilder.create().uv(444, 379).cuboid(-1.5f, -5.0f, -7.5f, 3, 10, 15, new Dilation(-0.4618f, -0.92f, -1.51f)),
            ModelTransform.of(16.0742f, 0.88f, -35.38f, 0.15708f, 0.0f, 0.0f));
        head.addChild("c16", ModelPartBuilder.create().uv(242, 472).cuboid(-1.0f, -2.0f, -2.5f, 2, 4, 5, new Dilation(-0.32875f, -0.2818f, -0.4268f)),
            ModelTransform.of(-16.9513f, 1.16f, -36.24f, 0.139626f, 0.0f, 0.0f));
        head.addChild("c17", ModelPartBuilder.create().uv(242, 472).cuboid(-1.0f, -2.0f, -2.5f, 2, 4, 5, new Dilation(-0.32875f, -0.2818f, -0.4268f)),
            ModelTransform.of(16.9513f, 1.16f, -36.24f, 0.139626f, 0.0f, 0.0f));
        head.addChild("c18", ModelPartBuilder.create().uv(256, 472).cuboid(-1.5f, -1.0f, -3.5f, 3, 2, 7, new Dilation(-0.2112f, -0.24f, -0.731f)),
            ModelTransform.of(-16.7007f, -0.5724f, -36.0f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c19", ModelPartBuilder.create().uv(256, 472).cuboid(-1.5f, -1.0f, -3.5f, 3, 2, 7, new Dilation(-0.2112f, -0.24f, -0.731f)),
            ModelTransform.of(16.7007f, -0.5724f, -36.0f, 0.20944f, 0.0f, 0.0f));
        iris.addChild("c20", ModelPartBuilder.create().uv(350, 472).cuboid(-0.5f, -1.5f, -2.0f, 1, 3, 4, new Dilation(-0.3389f, -0.2504f, -0.3528f)),
            ModelTransform.of(-17.64582f, 0f, -36.42f, 0.139626f, 0.0f, 0.0f));
        iris.addChild("c21", ModelPartBuilder.create().uv(350, 472).cuboid(-0.5f, -1.5f, -2.0f, 1, 3, 4, new Dilation(-0.3389f, -0.2504f, -0.3528f)),
            ModelTransform.of(17.64582f, 0f, -36.42f, 0.139626f, 0.0f, 0.0f));
        iris.addChild("c22", ModelPartBuilder.create().uv(388, 472).cuboid(-0.5f, -1.5f, -1.0f, 1, 3, 2, new Dilation(-0.3926f, -0.435f, -0.3042f)),
            ModelTransform.of(-17.85525f, 0f, -36.74f, 0.0f, 0.0f, 0.0f));
        iris.addChild("c23", ModelPartBuilder.create().uv(388, 472).cuboid(-0.5f, -1.5f, -1.0f, 1, 3, 2, new Dilation(-0.3926f, -0.435f, -0.3042f)),
            ModelTransform.of(17.85525f, 0f, -36.74f, 0.0f, 0.0f, 0.0f));
        iris.addChild("c24", ModelPartBuilder.create().uv(478, 472).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(-0.38365f, -0.1166f, -0.1024f)),
            ModelTransform.of(-18.0074f, -0.71f, -37.3364f, 0.0f, 0.0f, 0.0f));
        iris.addChild("c25", ModelPartBuilder.create().uv(478, 472).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(-0.38365f, -0.1166f, -0.1024f)),
            ModelTransform.of(18.0074f, -0.71f, -37.3364f, 0.0f, 0.0f, 0.0f));
        head.addChild("c26", ModelPartBuilder.create().uv(72, 434).cuboid(-14.0f, -7.0f, -3.5f, 28, 14, 7, new Dilation(-2.96465f, -1.63f, -0.89f)),
            ModelTransform.of(0.0f, -3.56f, -67.32f, 0.034907f, 0.0f, 0.0f));
        head.addChild("c27", ModelPartBuilder.create().uv(328, 455).cuboid(-14.0f, -2.0f, -4.5f, 28, 4, 9, new Dilation(-3.0094f, -0.45f, -1.08f)),
            ModelTransform.of(0.0f, -9.02f, -65.22f, 0.226893f, 0.0f, 0.0f));
        head.addChild("c28", ModelPartBuilder.create().uv(294, 434).cuboid(-5.5f, -1.0f, -8.0f, 11, 2, 16, new Dilation(-1.2219f, -0.16f, -1.78f)),
            ModelTransform.of(-6.3545f, -12.22f, -53.34f, 0.087266f, 0.20944f, 0.0f));
        head.addChild("c29", ModelPartBuilder.create().uv(214, 341).cuboid(-2.0f, -5.0f, -13.0f, 4, 10, 26, new Dilation(-0.41585f, -0.89f, -2.83f)),
            ModelTransform.of(-14.7675f, 2.5f, -50.5f, -0.10472f, 0.0f, 0.0f));
        head.addChild("c30", ModelPartBuilder.create().uv(214, 341).cuboid(-2.0f, -5.0f, -13.0f, 4, 10, 26, new Dilation(-0.41585f, -0.89f, -2.83f)),
            ModelTransform.of(14.7675f, 2.5f, -50.5f, -0.10472f, 0.0f, 0.0f));
        head.addChild("c31", ModelPartBuilder.create().uv(274, 341).cuboid(-2.0f, -2.0f, -15.0f, 4, 4, 30, new Dilation(-0.38005f, -0.61f, -3.13f)),
            ModelTransform.of(-13.2639f, 6.32f, -49.22f, 0.05236f, -0.069813f, 0.0f));
        head.addChild("c32", ModelPartBuilder.create().uv(274, 341).cuboid(-2.0f, -2.0f, -15.0f, 4, 4, 30, new Dilation(-0.38005f, -0.61f, -3.13f)),
            ModelTransform.of(13.2639f, 6.32f, -49.22f, 0.05236f, 0.069813f, 0.0f));
        body.addChild("c33", ModelPartBuilder.create().uv(174, 213).cuboid(-3.0f, -10.5f, -20.5f, 6, 21, 41, new Dilation(-0.61f, -2.19f, -4.26f)),
            ModelTransform.of(-15.2f, -0.62f, -10.86f, -0.069813f, 0.0f, 0.0f));
        body.addChild("c34", ModelPartBuilder.create().uv(174, 213).cuboid(-3.0f, -10.5f, -20.5f, 6, 21, 41, new Dilation(-0.61f, -2.19f, -4.26f)),
            ModelTransform.of(15.2f, -0.62f, -10.86f, -0.069813f, 0.0f, 0.0f));
        jaw.addChild("c35", ModelPartBuilder.create().uv(122, 379).cuboid(-1.5f, -1.5f, -12.5f, 3, 3, 25, new Dilation(-0.1933f, -0.38f, -2.53f)),
            ModelTransform.of(-10.0777f, 4.1f, -12.42f, -0.10472f, -0.087266f, 0.0f));
        jaw.addChild("c36", ModelPartBuilder.create().uv(122, 379).cuboid(-1.5f, -1.5f, -12.5f, 3, 3, 25, new Dilation(-0.1933f, -0.38f, -2.53f)),
            ModelTransform.of(10.0777f, 4.1f, -12.42f, -0.10472f, 0.087266f, 0.0f));
        jaw.addChild("c37", ModelPartBuilder.create().uv(122, 379).cuboid(-1.5f, -1.5f, -12.5f, 3, 3, 25, new Dilation(-0.1933f, -0.38f, -2.53f)),
            ModelTransform.of(-9.4154f, 4.88f, -12.42f, -0.10472f, -0.087266f, 0.0f));
        jaw.addChild("c38", ModelPartBuilder.create().uv(122, 379).cuboid(-1.5f, -1.5f, -12.5f, 3, 3, 25, new Dilation(-0.1933f, -0.38f, -2.53f)),
            ModelTransform.of(9.4154f, 4.88f, -12.42f, -0.10472f, 0.087266f, 0.0f));
        jaw.addChild("c39", ModelPartBuilder.create().uv(122, 379).cuboid(-1.5f, -1.5f, -12.5f, 3, 3, 25, new Dilation(-0.1933f, -0.38f, -2.53f)),
            ModelTransform.of(-8.7531f, 5.66f, -12.42f, -0.10472f, -0.087266f, 0.0f));
        jaw.addChild("c40", ModelPartBuilder.create().uv(122, 379).cuboid(-1.5f, -1.5f, -12.5f, 3, 3, 25, new Dilation(-0.1933f, -0.38f, -2.53f)),
            ModelTransform.of(8.7531f, 5.66f, -12.42f, -0.10472f, 0.087266f, 0.0f));
        head.addChild("c41", ModelPartBuilder.create().uv(290, 285).cuboid(-18.0f, -1.5f, -20.0f, 36, 3, 40, new Dilation(-3.8948f, -0.16f, -4.14f)),
            ModelTransform.of(0.0f, 7.66f, -47.26f, 0.0f, 0.0f, 0.0f));
        head.addChild("c42", ModelPartBuilder.create().uv(76, 472).cuboid(-14.5f, -1.5f, -4.0f, 29, 3, 8, new Dilation(-3.21405f, -0.35f, -0.99f)),
            ModelTransform.of(0.0f, 5.96f, -62.94f, 0.0f, 0.0f, 0.0f));
        jaw.addChild("c43", ModelPartBuilder.create().uv(0, 341).cuboid(-17.0f, -4.0f, -15.0f, 34, 8, 30, new Dilation(-3.60185f, -0.86f, -3.21f)),
            ModelTransform.of(0.0f, 2.74f, -10.3f, -0.034907f, 0.0f, 0.0f));
        jaw.addChild("c44", ModelPartBuilder.create().uv(0, 409).cuboid(-13.5f, -3.5f, -9.0f, 27, 7, 18, new Dilation(-2.76895f, -0.79f, -2.09f)),
            ModelTransform.of(0.0f, 1.88f, -26.2f, -0.122173f, 0.0f, 0.0f));
        jaw.addChild("c45", ModelPartBuilder.create().uv(402, 455).cuboid(-10.0f, -3.0f, -3.5f, 20, 6, 7, new Dilation(-2.27615f, -0.62f, -0.81f)),
            ModelTransform.of(0.0f, 1.12f, -33.76f, -0.122173f, 0.0f, 0.0f));
        jaw.addChild("c46", ModelPartBuilder.create().uv(0, 379).cuboid(-16.5f, -1.0f, -14.0f, 33, 2, 28, new Dilation(-3.5046f, -0.19f, -2.97f)),
            ModelTransform.of(0.0f, -0.26f, -11.12f, 0.0f, 0.0f, 0.0f));
        jaw.addChild("c47", ModelPartBuilder.create().uv(0, 455).cuboid(-13.0f, -1.0f, -7.5f, 26, 2, 15, new Dilation(-2.8686f, -0.17f, -1.43f)),
            ModelTransform.of(0.0f, -0.9f, -27.04f, -0.10472f, 0.0f, 0.0f));
        jaw.addChild("c48", ModelPartBuilder.create().uv(276, 472).cuboid(-1.5f, -3.0f, -1.5f, 3, 6, 3, new Dilation(-0.39915f, -0.56f, -0.32f)),
            ModelTransform.of(-13.5682f, -1.16f, -6.9f, -0.15708f, 0.0f, -0.191986f));
        jaw.addChild("c49", ModelPartBuilder.create().uv(276, 472).cuboid(-1.5f, -3.0f, -1.5f, 3, 6, 3, new Dilation(-0.39915f, -0.56f, -0.32f)),
            ModelTransform.of(13.5682f, -1.16f, -6.9f, -0.15708f, 0.0f, 0.191986f));
        jaw.addChild("c50", ModelPartBuilder.create().uv(206, 472).cuboid(-1.5f, -3.5f, -1.5f, 3, 7, 3, new Dilation(-0.39915f, -0.7f, -0.32f)),
            ModelTransform.of(-13.5682f, -1.3f, -10.4f, -0.15708f, 0.0f, -0.191986f));
        jaw.addChild("c51", ModelPartBuilder.create().uv(206, 472).cuboid(-1.5f, -3.5f, -1.5f, 3, 7, 3, new Dilation(-0.39915f, -0.7f, -0.32f)),
            ModelTransform.of(13.5682f, -1.3f, -10.4f, -0.15708f, 0.0f, 0.191986f));
        jaw.addChild("c52", ModelPartBuilder.create().uv(150, 472).cuboid(-1.5f, -4.0f, -1.5f, 3, 8, 3, new Dilation(-0.39915f, -0.84f, -0.32f)),
            ModelTransform.of(-13.5682f, -1.44f, -13.9f, -0.15708f, 0.0f, -0.191986f));
        jaw.addChild("c53", ModelPartBuilder.create().uv(150, 472).cuboid(-1.5f, -4.0f, -1.5f, 3, 8, 3, new Dilation(-0.39915f, -0.84f, -0.32f)),
            ModelTransform.of(13.5682f, -1.44f, -13.9f, -0.15708f, 0.0f, 0.191986f));
        jaw.addChild("c54", ModelPartBuilder.create().uv(276, 472).cuboid(-1.5f, -3.0f, -1.5f, 3, 6, 3, new Dilation(-0.39915f, -0.56f, -0.32f)),
            ModelTransform.of(-13.5682f, -1.58f, -17.4f, -0.15708f, 0.0f, -0.191986f));
        jaw.addChild("c55", ModelPartBuilder.create().uv(276, 472).cuboid(-1.5f, -3.0f, -1.5f, 3, 6, 3, new Dilation(-0.39915f, -0.56f, -0.32f)),
            ModelTransform.of(13.5682f, -1.58f, -17.4f, -0.15708f, 0.0f, 0.191986f));
        jaw.addChild("c56", ModelPartBuilder.create().uv(206, 472).cuboid(-1.5f, -3.5f, -1.5f, 3, 7, 3, new Dilation(-0.39915f, -0.7f, -0.32f)),
            ModelTransform.of(-13.5682f, -1.72f, -20.9f, -0.15708f, 0.0f, -0.191986f));
        jaw.addChild("c57", ModelPartBuilder.create().uv(206, 472).cuboid(-1.5f, -3.5f, -1.5f, 3, 7, 3, new Dilation(-0.39915f, -0.7f, -0.32f)),
            ModelTransform.of(13.5682f, -1.72f, -20.9f, -0.15708f, 0.0f, 0.191986f));
        jaw.addChild("c58", ModelPartBuilder.create().uv(150, 472).cuboid(-1.5f, -4.0f, -1.5f, 3, 8, 3, new Dilation(-0.39915f, -0.84f, -0.32f)),
            ModelTransform.of(-10.8474f, -1.86f, -24.4f, -0.15708f, 0.0f, -0.191986f));
        jaw.addChild("c59", ModelPartBuilder.create().uv(150, 472).cuboid(-1.5f, -4.0f, -1.5f, 3, 8, 3, new Dilation(-0.39915f, -0.84f, -0.32f)),
            ModelTransform.of(10.8474f, -1.86f, -24.4f, -0.15708f, 0.0f, 0.191986f));
        jaw.addChild("c60", ModelPartBuilder.create().uv(276, 472).cuboid(-1.5f, -3.0f, -1.5f, 3, 6, 3, new Dilation(-0.39915f, -0.56f, -0.32f)),
            ModelTransform.of(-10.8474f, -2.0f, -27.9f, -0.15708f, 0.0f, -0.191986f));
        jaw.addChild("c61", ModelPartBuilder.create().uv(276, 472).cuboid(-1.5f, -3.0f, -1.5f, 3, 6, 3, new Dilation(-0.39915f, -0.56f, -0.32f)),
            ModelTransform.of(10.8474f, -2.0f, -27.9f, -0.15708f, 0.0f, 0.191986f));
        jaw.addChild("c62", ModelPartBuilder.create().uv(206, 472).cuboid(-1.5f, -3.5f, -1.5f, 3, 7, 3, new Dilation(-0.39915f, -0.7f, -0.32f)),
            ModelTransform.of(-10.8474f, -2.14f, -31.4f, -0.15708f, 0.0f, -0.191986f));
        jaw.addChild("c63", ModelPartBuilder.create().uv(206, 472).cuboid(-1.5f, -3.5f, -1.5f, 3, 7, 3, new Dilation(-0.39915f, -0.7f, -0.32f)),
            ModelTransform.of(10.8474f, -2.14f, -31.4f, -0.15708f, 0.0f, 0.191986f));
        tail.addChild("c64", ModelPartBuilder.create().uv(268, 213).cuboid(-15.0f, -10.5f, -20.0f, 30, 21, 40, new Dilation(-3.07f, -2.4f, -4.36f)),
            ModelTransform.of(0f, 0.38f, 13.26f, -0.069813f, 0.0f, 0.0f));
        tail.addChild("c65", ModelPartBuilder.create().uv(300, 455).cuboid(-3.0f, -3.0f, -4.0f, 6, 6, 8, new Dilation(-0.71f, -0.69f, -0.95f)),
            ModelTransform.of(0f, -7.86f, 2.92f, -0.366519f, 0.0f, 0.0f));
        tail.addChild("c66", ModelPartBuilder.create().uv(456, 455).cuboid(-3.0f, -2.5f, -4.0f, 6, 5, 8, new Dilation(-0.71f, -0.56f, -0.95f)),
            ModelTransform.of(0f, -7.64f, 12.24f, -0.366519f, 0.0f, 0.0f));
        tail.addChild("c67", ModelPartBuilder.create().uv(48, 472).cuboid(-3.0f, -2.0f, -4.0f, 6, 4, 8, new Dilation(-0.71f, -0.43f, -0.95f)),
            ModelTransform.of(0f, -7.42f, 21.56f, -0.366519f, 0.0f, 0.0f));
        tip.addChild("c68", ModelPartBuilder.create().uv(128, 341).cuboid(-11.0f, -8.0f, -10.5f, 22, 16, 21, new Dilation(-2.29f, -1.66f, -2.41f)),
            ModelTransform.of(0f, 0.38f, 5.96f, 0.0f, 0.0f, 0.0f));
        tip.addChild("c69", ModelPartBuilder.create().uv(178, 379).cuboid(-7.5f, -6.0f, -7.5f, 15, 12, 15, new Dilation(-1.73f, -1.18f, -1.52f)),
            ModelTransform.of(0f, 0.36f, 13.06f, 0.0f, 0.0f, 0.0f));
        fluke.addChild("c70", ModelPartBuilder.create().uv(352, 379).cuboid(-11.0f, -3.5f, -9.5f, 22, 7, 19, new Dilation(-2.26f, -0.61f, -2.17f)),
            ModelTransform.of(-7.98f, 0f, 0.86f, 0.0f, 0.244346f, -0.05236f));
        fluke.addChild("c71", ModelPartBuilder.create().uv(352, 379).cuboid(-11.0f, -3.5f, -9.5f, 22, 7, 19, new Dilation(-2.26f, -0.61f, -2.17f)),
            ModelTransform.of(7.98f, 0f, 0.86f, 0.0f, -0.244346f, 0.05236f));
        fluke.addChild("c72", ModelPartBuilder.create().uv(264, 409).cuboid(-8.5f, -3.0f, -8.5f, 17, 6, 17, new Dilation(-1.88f, -0.69f, -1.95f)),
            ModelTransform.of(-16.46f, 0.66f, 2.92f, 0.0f, 0.488692f, -0.017453f));
        fluke.addChild("c73", ModelPartBuilder.create().uv(264, 409).cuboid(-8.5f, -3.0f, -8.5f, 17, 6, 17, new Dilation(-1.88f, -0.69f, -1.95f)),
            ModelTransform.of(16.46f, 0.66f, 2.92f, 0.0f, -0.488692f, 0.017453f));
        fluke.addChild("c74", ModelPartBuilder.create().uv(138, 455).cuboid(-6.0f, -2.0f, -5.5f, 12, 4, 11, new Dilation(-1.22f, -0.31f, -1.3f)),
            ModelTransform.of(-23.28f, 0.4f, 7.02f, 0.0f, 0.698132f, 0.122173f));
        fluke.addChild("c75", ModelPartBuilder.create().uv(138, 455).cuboid(-6.0f, -2.0f, -5.5f, 12, 4, 11, new Dilation(-1.22f, -0.31f, -1.3f)),
            ModelTransform.of(23.28f, 0.4f, 7.02f, 0.0f, -0.698132f, -0.122173f));
        fluke.addChild("c76", ModelPartBuilder.create().uv(288, 472).cuboid(-3.5f, -1.5f, -3.0f, 7, 3, 6, new Dilation(-0.67f, -0.38f, -0.71f)),
            ModelTransform.of(-27.72f, -0.28f, 10.72f, 0.0f, 0.750492f, 0.122173f));
        fluke.addChild("c77", ModelPartBuilder.create().uv(288, 472).cuboid(-3.5f, -1.5f, -3.0f, 7, 3, 6, new Dilation(-0.67f, -0.38f, -0.71f)),
            ModelTransform.of(27.72f, -0.28f, 10.72f, 0.0f, -0.750492f, -0.122173f));
        finR.addChild("c78", ModelPartBuilder.create().uv(356, 409).cuboid(-7.5f, -3.0f, -8.0f, 15, 6, 16, new Dilation(-1.5f, -0.51f, -1.56f)),
            ModelTransform.of(-4.25f, 0.0306f, 0f, 0.0f, 0.10472f, 0.0f));
        finR.addChild("c79", ModelPartBuilder.create().uv(142, 434).cuboid(-6.0f, -2.5f, -7.5f, 12, 5, 15, new Dilation(-1.375f, -0.54f, -1.4464f)),
            ModelTransform.of(-11.25f, 0.081f, 0.84f, 0.0f, 0.244346f, 0.0f));
        finR.addChild("c80", ModelPartBuilder.create().uv(184, 455).cuboid(-5.0f, -2.0f, -5.5f, 10, 4, 11, new Dilation(-1.125f, -0.43f, -1.0564f)),
            ModelTransform.of(-16.75f, 0.1206f, 2.2f, 0.0f, 0.383972f, 0.0f));
        finR.addChild("c81", ModelPartBuilder.create().uv(162, 472).cuboid(-3.5f, -1.5f, -4.0f, 7, 3, 8, new Dilation(-0.625f, -0.35f, -0.9732f)),
            ModelTransform.of(-21.0f, 0.1512f, 4.18f, 0.0f, 0.523599f, 0.0f));
        finR.addChild("c82", ModelPartBuilder.create().uv(360, 472).cuboid(-2.5f, -1.0f, -2.5f, 5, 2, 5, new Dilation(-0.5f, -0.17f, -0.6968f)),
            ModelTransform.of(-23.625f, 0.1701f, 5.72f, 0.0f, 0.593412f, 0.0f));
        finR.addChild("c83", ModelPartBuilder.create().uv(314, 472).cuboid(-7.0f, -2.5f, -2.0f, 14, 5, 4, new Dilation(-1.375f, -0.43f, -0.5832f)),
            ModelTransform.of(-10.25f, 0.0738f, -3.9928f, 0.0f, 0.226893f, 0.0f));
        finL.addChild("c84", ModelPartBuilder.create().uv(356, 409).cuboid(-7.5f, -3.0f, -8.0f, 15, 6, 16, new Dilation(-1.5f, -0.51f, -1.56f)),
            ModelTransform.of(4.25f, 0.0306f, 0f, 0.0f, -0.10472f, 0.0f));
        finL.addChild("c85", ModelPartBuilder.create().uv(142, 434).cuboid(-6.0f, -2.5f, -7.5f, 12, 5, 15, new Dilation(-1.375f, -0.54f, -1.4464f)),
            ModelTransform.of(11.25f, 0.081f, 0.84f, 0.0f, -0.244346f, 0.0f));
        finL.addChild("c86", ModelPartBuilder.create().uv(184, 455).cuboid(-5.0f, -2.0f, -5.5f, 10, 4, 11, new Dilation(-1.125f, -0.43f, -1.0564f)),
            ModelTransform.of(16.75f, 0.1206f, 2.2f, 0.0f, -0.383972f, 0.0f));
        finL.addChild("c87", ModelPartBuilder.create().uv(162, 472).cuboid(-3.5f, -1.5f, -4.0f, 7, 3, 8, new Dilation(-0.625f, -0.35f, -0.9732f)),
            ModelTransform.of(21.0f, 0.1512f, 4.18f, 0.0f, -0.523599f, 0.0f));
        finL.addChild("c88", ModelPartBuilder.create().uv(360, 472).cuboid(-2.5f, -1.0f, -2.5f, 5, 2, 5, new Dilation(-0.5f, -0.17f, -0.6968f)),
            ModelTransform.of(23.625f, 0.1701f, 5.72f, 0.0f, -0.593412f, 0.0f));
        finL.addChild("c89", ModelPartBuilder.create().uv(314, 472).cuboid(-7.0f, -2.5f, -2.0f, 14, 5, 4, new Dilation(-1.375f, -0.43f, -0.5832f)),
            ModelTransform.of(10.25f, 0.0738f, -3.9928f, 0.0f, -0.226893f, 0.0f));
        saddle.addChild("c90", ModelPartBuilder.create().uv(220, 434).cuboid(-10.0f, -1.0f, -8.5f, 20, 2, 17, new Dilation(-2.0f, -0.26f, -1.7f)),
            ModelTransform.of(0f, -11.3f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c91", ModelPartBuilder.create().uv(82, 455).cuboid(-7.0f, -1.0f, -7.0f, 14, 2, 14, new Dilation(-1.35f, -0.35f, -1.37f)),
            ModelTransform.of(0f, -12.28f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c92", ModelPartBuilder.create().uv(0, 472).cuboid(-6.0f, -0.5f, -6.0f, 12, 1, 12, new Dilation(-1.32f, -0.19f, -1.22f)),
            ModelTransform.of(0f, -13.08f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c93", ModelPartBuilder.create().uv(440, 472).cuboid(-6.5f, -1.0f, -1.0f, 13, 2, 2, new Dilation(-1.4f, -0.13f, -0.05f)),
            ModelTransform.of(0f, -13.22f, -4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c94", ModelPartBuilder.create().uv(394, 472).cuboid(-0.5f, -1.0f, -1.5f, 1, 2, 3, new Dilation(-0.04f, -0.16f, -0.48f)),
            ModelTransform.of(-4.74f, -13.3f, -4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c95", ModelPartBuilder.create().uv(394, 472).cuboid(-0.5f, -1.0f, -1.5f, 1, 2, 3, new Dilation(-0.04f, -0.16f, -0.48f)),
            ModelTransform.of(4.74f, -13.3f, -4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c96", ModelPartBuilder.create().uv(440, 472).cuboid(-6.5f, -1.0f, -1.0f, 13, 2, 2, new Dilation(-1.4f, -0.13f, -0.05f)),
            ModelTransform.of(0f, -13.22f, 4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c97", ModelPartBuilder.create().uv(394, 472).cuboid(-0.5f, -1.0f, -1.5f, 1, 2, 3, new Dilation(-0.04f, -0.16f, -0.48f)),
            ModelTransform.of(-4.74f, -13.3f, 4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c98", ModelPartBuilder.create().uv(394, 472).cuboid(-0.5f, -1.0f, -1.5f, 1, 2, 3, new Dilation(-0.04f, -0.16f, -0.48f)),
            ModelTransform.of(4.74f, -13.3f, 4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c99", ModelPartBuilder.create().uv(402, 472).cuboid(-7.5f, -0.5f, -2.0f, 15, 1, 4, new Dilation(-1.47f, 0.07f, -0.34f)),
            ModelTransform.of(-11.79f, -11.14f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c100", ModelPartBuilder.create().uv(402, 472).cuboid(-7.5f, -0.5f, -2.0f, 15, 1, 4, new Dilation(-1.47f, 0.07f, -0.34f)),
            ModelTransform.of(11.79f, -11.14f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c101", ModelPartBuilder.create().uv(434, 379).cuboid(-0.5f, -11.0f, -2.0f, 1, 22, 4, new Dilation(0.08f, -2.28f, -0.35f)),
            ModelTransform.of(-17.58f, -2.5f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c102", ModelPartBuilder.create().uv(434, 379).cuboid(-0.5f, -11.0f, -2.0f, 1, 22, 4, new Dilation(0.08f, -2.28f, -0.35f)),
            ModelTransform.of(17.58f, -2.5f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c103", ModelPartBuilder.create().uv(192, 472).cuboid(-0.5f, -2.5f, -3.0f, 1, 5, 6, new Dilation(-0.05f, -0.47f, -0.76f)),
            ModelTransform.of(-18.22f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c104", ModelPartBuilder.create().uv(192, 472).cuboid(-0.5f, -2.5f, -3.0f, 1, 5, 6, new Dilation(-0.05f, -0.47f, -0.76f)),
            ModelTransform.of(18.22f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c105", ModelPartBuilder.create().uv(380, 472).cuboid(-0.5f, -1.5f, -1.5f, 1, 3, 3, new Dilation(-0.35f, -0.4f, -0.3f)),
            ModelTransform.of(-18.74f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c106", ModelPartBuilder.create().uv(380, 472).cuboid(-0.5f, -1.5f, -1.5f, 1, 3, 3, new Dilation(-0.35f, -0.4f, -0.3f)),
            ModelTransform.of(18.74f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c107", ModelPartBuilder.create().uv(470, 472).cuboid(-0.5f, -0.5f, -1.5f, 1, 1, 3, new Dilation(-0.29f, -0.07f, -0.31f)),
            ModelTransform.of(-18.9f, -2.06f, -0.8f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c108", ModelPartBuilder.create().uv(470, 472).cuboid(-0.5f, -0.5f, -1.5f, 1, 1, 3, new Dilation(-0.29f, -0.07f, -0.31f)),
            ModelTransform.of(18.9f, -2.06f, -0.8f, 0.0f, 0.0f, 0.0f));
        armor.addChild("c109", ModelPartBuilder.create().uv(90, 409).cuboid(-7.5f, -1.5f, -11.0f, 15, 3, 22, new Dilation(-1.6107f, -0.22f, -2.5f)),
            ModelTransform.of(-12.1302f, -10.56f, 2.54f, 0.0f, 0.0f, -0.10472f));
        armor.addChild("c110", ModelPartBuilder.create().uv(90, 409).cuboid(-7.5f, -1.5f, -11.0f, 15, 3, 22, new Dilation(-1.6107f, -0.22f, -2.5f)),
            ModelTransform.of(12.1302f, -10.56f, 2.54f, 0.0f, 0.0f, 0.10472f));
        armor.addChild("c111", ModelPartBuilder.create().uv(332, 409).cuboid(-1.5f, -7.0f, -4.5f, 3, 14, 9, new Dilation(-0.2f, -1.55f, -1.16f)),
            ModelTransform.of(-17.84f, -5.5f, -4.6f, 0.15708f, 0.0f, 0.10472f));
        armor.addChild("c112", ModelPartBuilder.create().uv(332, 409).cuboid(-1.5f, -7.0f, -4.5f, 3, 14, 9, new Dilation(-0.2f, -1.55f, -1.16f)),
            ModelTransform.of(17.84f, -5.5f, -4.6f, 0.15708f, 0.0f, -0.10472f));
        armor.addChild("c113", ModelPartBuilder.create().uv(418, 409).cuboid(-1.5f, -6.5f, -4.5f, 3, 13, 9, new Dilation(-0.2f, -1.55f, -1.16f)),
            ModelTransform.of(-17.972f, -4.8f, 1.58f, 0.15708f, 0.0f, 0.10472f));
        armor.addChild("c114", ModelPartBuilder.create().uv(418, 409).cuboid(-1.5f, -6.5f, -4.5f, 3, 13, 9, new Dilation(-0.2f, -1.55f, -1.16f)),
            ModelTransform.of(17.972f, -4.8f, 1.58f, 0.15708f, 0.0f, -0.10472f));
        armor.addChild("c115", ModelPartBuilder.create().uv(196, 434).cuboid(-1.5f, -5.5f, -4.5f, 3, 11, 9, new Dilation(-0.2f, -1.05f, -1.16f)),
            ModelTransform.of(-18.104f, -4.1f, 7.76f, 0.15708f, 0.0f, 0.10472f));
        armor.addChild("c116", ModelPartBuilder.create().uv(196, 434).cuboid(-1.5f, -5.5f, -4.5f, 3, 11, 9, new Dilation(-0.2f, -1.05f, -1.16f)),
            ModelTransform.of(18.104f, -4.1f, 7.76f, 0.15708f, 0.0f, -0.10472f));
        armor.addChild("c117", ModelPartBuilder.create().uv(164, 409).cuboid(-0.5f, -1.0f, -11.0f, 1, 2, 22, new Dilation(-0.03f, -0.33f, -2.27f)),
            ModelTransform.of(-19.32f, -4.2f, 2.24f, -0.10472f, 0.0f, 0.0f));
        armor.addChild("c118", ModelPartBuilder.create().uv(164, 409).cuboid(-0.5f, -1.0f, -11.0f, 1, 2, 22, new Dilation(-0.03f, -0.33f, -2.27f)),
            ModelTransform.of(19.32f, -4.2f, 2.24f, -0.10472f, 0.0f, 0.0f));
        return TexturedModelData.of(data, 512, 512).createModel();
    }
}
