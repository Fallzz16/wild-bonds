package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Geometria e UV geradas por scripts/marine_art.py. */
final class AracnolulaParts {
    static ModelPart build() {
        var data = new ModelData();
        var root = data.getRoot();
        var body = root.addChild("body", ModelPartBuilder.create(), ModelTransform.NONE);
        var mantle = root.addChild("mantle", ModelPartBuilder.create(), ModelTransform.NONE);
        var finR = root.addChild("finR", ModelPartBuilder.create(), ModelTransform.NONE);
        var finL = root.addChild("finL", ModelPartBuilder.create(), ModelTransform.NONE);
        var head = root.addChild("head", ModelPartBuilder.create(), ModelTransform.NONE);
        var iris = root.addChild("iris", ModelPartBuilder.create(), ModelTransform.NONE);
        var ocelli = root.addChild("ocelli", ModelPartBuilder.create(), ModelTransform.NONE);
        var fangs = root.addChild("fangs", ModelPartBuilder.create(), ModelTransform.NONE);
        var coxa = root.addChild("coxa", ModelPartBuilder.create(), ModelTransform.NONE);
        var thigh = root.addChild("thigh", ModelPartBuilder.create(), ModelTransform.NONE);
        var shin = root.addChild("shin", ModelPartBuilder.create(), ModelTransform.NONE);
        var wrist = root.addChild("wrist", ModelPartBuilder.create(), ModelTransform.NONE);
        var hook = root.addChild("hook", ModelPartBuilder.create(), ModelTransform.NONE);
        var stalk = root.addChild("stalk", ModelPartBuilder.create(), ModelTransform.NONE);
        var club = root.addChild("club", ModelPartBuilder.create(), ModelTransform.NONE);
        var saddle = root.addChild("saddle", ModelPartBuilder.create(), ModelTransform.NONE);
        var armor = root.addChild("armor", ModelPartBuilder.create(), ModelTransform.NONE);
        body.addChild("c0", ModelPartBuilder.create().uv(0, 0).cuboid(-14.5f, -10.5f, -13.5f, 29, 21, 27, new Dilation(0.07f, 0.09f, -0.18f)),
            ModelTransform.of(0f, -0.44f, 2.18f, 0.0f, 0.0f, 0.0f));
        body.addChild("c1", ModelPartBuilder.create().uv(0, 48).cuboid(-11.5f, -1.5f, -11.5f, 23, 3, 23, new Dilation(0.0f, 0.05f, 0.11f)),
            ModelTransform.of(0f, -9.72f, 2.68f, 0.0f, 0.0f, 0.0f));
        body.addChild("c2", ModelPartBuilder.create().uv(286, 0).cuboid(-15.5f, -11.0f, -3.5f, 31, 22, 7, new Dilation(-0.08f, 0.02f, 0.07f)),
            ModelTransform.of(0f, -0.92f, -9.92f, 0.087266f, 0.0f, 0.0f));
        body.addChild("c3", ModelPartBuilder.create().uv(0, 92).cuboid(-2.5f, -2.5f, -4.0f, 5, 5, 8, new Dilation(-0.16f, 0.01f, 0.23f)),
            ModelTransform.of(-13.9f, -7.6f, -10.32f, 0.191986f, 0.0f, -0.541052f));
        body.addChild("c4", ModelPartBuilder.create().uv(0, 92).cuboid(-2.5f, -2.5f, -4.0f, 5, 5, 8, new Dilation(-0.16f, 0.01f, 0.23f)),
            ModelTransform.of(13.9f, -7.6f, -10.32f, 0.191986f, 0.0f, 0.541052f));
        mantle.addChild("c5", ModelPartBuilder.create().uv(112, 0).cuboid(-12.5f, -9.0f, -10.5f, 25, 18, 21, new Dilation(-0.13f, 0.22f, 0.06f)),
            ModelTransform.of(0f, -0.26f, 9.22f, 0.05236f, 0.0f, 0.0f));
        mantle.addChild("c6", ModelPartBuilder.create().uv(440, 0).cuboid(-10.0f, -7.5f, -6.5f, 20, 15, 13, new Dilation(-0.24f, -0.1f, -0.13f)),
            ModelTransform.of(0f, -0.54f, 21.7f, 0.017453f, 0.0f, 0.0f));
        mantle.addChild("c7", ModelPartBuilder.create().uv(456, 48).cuboid(-6.5f, -5.0f, -4.5f, 13, 10, 9, new Dilation(0.19f, 0.1f, 0.14f)),
            ModelTransform.of(0f, -0.92f, 30.28f, 0.0f, 0.0f, 0.0f));
        mantle.addChild("c8", ModelPartBuilder.create().uv(52, 92).cuboid(-3.5f, -3.0f, -3.0f, 7, 6, 6, new Dilation(-0.09f, -0.08f, 0.08f)),
            ModelTransform.of(0f, -0.98f, 34.96f, 0.0f, 0.0f, 0.0f));
        finR.addChild("c9", ModelPartBuilder.create().uv(362, 0).cuboid(-7.0f, -2.0f, -12.5f, 14, 4, 25, new Dilation(-0.01f, 0.1f, -0.17f)),
            ModelTransform.of(-5.24f, 0f, 9.3f, 0.0f, -0.366519f, 0.0f));
        finR.addChild("c10", ModelPartBuilder.create().uv(250, 48).cuboid(-4.0f, -1.5f, -9.5f, 8, 3, 19, new Dilation(0.2f, -0.02f, 0.02f)),
            ModelTransform.of(-12.16f, -0.26f, 12.16f, 0.0f, -0.401426f, 0.0f));
        finR.addChild("c11", ModelPartBuilder.create().uv(168, 92).cuboid(-3.5f, -1.0f, -4.5f, 7, 2, 9, new Dilation(-0.05f, -0.07f, 0.22f)),
            ModelTransform.of(-15.66f, -0.5f, 17.68f, 0.0f, -0.523599f, 0.0f));
        finL.addChild("c12", ModelPartBuilder.create().uv(362, 0).cuboid(-7.0f, -2.0f, -12.5f, 14, 4, 25, new Dilation(-0.01f, 0.1f, -0.17f)),
            ModelTransform.of(5.24f, 0f, 9.3f, 0.0f, 0.366519f, 0.0f));
        finL.addChild("c13", ModelPartBuilder.create().uv(250, 48).cuboid(-4.0f, -1.5f, -9.5f, 8, 3, 19, new Dilation(0.2f, -0.02f, 0.02f)),
            ModelTransform.of(12.16f, -0.26f, 12.16f, 0.0f, 0.401426f, 0.0f));
        finL.addChild("c14", ModelPartBuilder.create().uv(168, 92).cuboid(-3.5f, -1.0f, -4.5f, 7, 2, 9, new Dilation(-0.05f, -0.07f, 0.22f)),
            ModelTransform.of(15.66f, -0.5f, 17.68f, 0.0f, 0.523599f, 0.0f));
        head.addChild("c15", ModelPartBuilder.create().uv(204, 0).cuboid(-13.5f, -9.0f, -7.0f, 27, 18, 14, new Dilation(-0.21f, -0.12f, 0.19f)),
            ModelTransform.of(0f, -0.62f, -16.34f, 0.0f, 0.0f, 0.0f));
        head.addChild("c16", ModelPartBuilder.create().uv(304, 48).cuboid(-11.5f, -6.5f, -4.5f, 23, 13, 9, new Dilation(-0.19f, -0.09f, -0.1f)),
            ModelTransform.of(0f, -1.28f, -22.28f, 0.0f, 0.0f, 0.0f));
        head.addChild("c17", ModelPartBuilder.create().uv(90, 74).cuboid(-10.0f, -2.0f, -6.5f, 20, 4, 13, new Dilation(-0.15f, 0.19f, -0.15f)),
            ModelTransform.of(0f, -8.24f, -17.9f, 0.191986f, 0.0f, 0.0f));
        head.addChild("c18", ModelPartBuilder.create().uv(246, 74).cuboid(-3.5f, -2.5f, -5.5f, 7, 5, 11, new Dilation(-0.05f, 0.21f, -0.13f)),
            ModelTransform.of(-11.3f, -5.46f, -20.14f, 0.20944f, -0.244346f, -0.331613f));
        head.addChild("c19", ModelPartBuilder.create().uv(246, 74).cuboid(-3.5f, -2.5f, -5.5f, 7, 5, 11, new Dilation(-0.05f, 0.21f, -0.13f)),
            ModelTransform.of(11.3f, -5.46f, -20.14f, 0.20944f, 0.244346f, 0.331613f));
        head.addChild("c20", ModelPartBuilder.create().uv(368, 48).cuboid(-1.0f, -4.5f, -5.5f, 2, 9, 11, new Dilation(-0.25f, -0.0472f, -0.1272f)),
            ModelTransform.of(-13.34f, -1.2f, -19.44f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c21", ModelPartBuilder.create().uv(368, 48).cuboid(-1.0f, -4.5f, -5.5f, 2, 9, 11, new Dilation(-0.25f, -0.0472f, -0.1272f)),
            ModelTransform.of(13.34f, -1.2f, -19.44f, 0.20944f, 0.0f, 0.0f));
        head.addChild("c22", ModelPartBuilder.create().uv(282, 74).cuboid(-1.5f, -1.0f, -7.0f, 3, 2, 14, new Dilation(-0.06f, -0.24f, 0.176f)),
            ModelTransform.of(-13.06f, -5.6896f, -19.2f, 0.279253f, 0.0f, 0.0f));
        head.addChild("c23", ModelPartBuilder.create().uv(282, 74).cuboid(-1.5f, -1.0f, -7.0f, 3, 2, 14, new Dilation(-0.06f, -0.24f, 0.176f)),
            ModelTransform.of(13.06f, -5.6896f, -19.2f, 0.279253f, 0.0f, 0.0f));
        iris.addChild("c24", ModelPartBuilder.create().uv(336, 74).cuboid(-0.5f, -3.0f, -4.5f, 1, 6, 9, new Dilation(-0.32f, 0.2384f, -0.2312f)),
            ModelTransform.of(-14.116f, 0f, -19.62f, 0.20944f, 0.0f, 0.0f));
        iris.addChild("c25", ModelPartBuilder.create().uv(336, 74).cuboid(-0.5f, -3.0f, -4.5f, 1, 6, 9, new Dilation(-0.32f, 0.2384f, -0.2312f)),
            ModelTransform.of(14.116f, 0f, -19.62f, 0.20944f, 0.0f, 0.0f));
        iris.addChild("c26", ModelPartBuilder.create().uv(264, 92).cuboid(-0.5f, -3.0f, -2.0f, 1, 6, 4, new Dilation(-0.38f, -0.24f, -0.1968f)),
            ModelTransform.of(-14.35f, 0f, -19.94f, 0.0f, 0.0f, 0.0f));
        iris.addChild("c27", ModelPartBuilder.create().uv(264, 92).cuboid(-0.5f, -3.0f, -2.0f, 1, 6, 4, new Dilation(-0.38f, -0.24f, -0.1968f)),
            ModelTransform.of(14.35f, 0f, -19.94f, 0.0f, 0.0f, 0.0f));
        iris.addChild("c28", ModelPartBuilder.create().uv(504, 92).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2, new Dilation(-0.37f, -0.0064f, 0.0304f)),
            ModelTransform.of(-14.52f, -1.84f, -21.4856f, 0.0f, 0.0f, 0.0f));
        iris.addChild("c29", ModelPartBuilder.create().uv(504, 92).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2, new Dilation(-0.37f, -0.0064f, 0.0304f)),
            ModelTransform.of(14.52f, -1.84f, -21.4856f, 0.0f, 0.0f, 0.0f));
        head.addChild("c30", ModelPartBuilder.create().uv(294, 92).cuboid(-3.5f, -3.5f, -1.0f, 7, 7, 2, new Dilation(-0.236f, -0.2105f, -0.15f)),
            ModelTransform.of(-4.24f, -2.36f, -26.52f, 0.0f, 0.0f, 0.0f));
        head.addChild("c31", ModelPartBuilder.create().uv(294, 92).cuboid(-3.5f, -3.5f, -1.0f, 7, 7, 2, new Dilation(-0.236f, -0.2105f, -0.15f)),
            ModelTransform.of(4.24f, -2.36f, -26.52f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c32", ModelPartBuilder.create().uv(442, 92).cuboid(-2.5f, -2.5f, -0.5f, 5, 5, 1, new Dilation(0.05f, 0.05f, -0.08f)),
            ModelTransform.of(-4.24f, -2.36f, -27.34f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c33", ModelPartBuilder.create().uv(442, 92).cuboid(-2.5f, -2.5f, -0.5f, 5, 5, 1, new Dilation(0.05f, 0.05f, -0.08f)),
            ModelTransform.of(4.24f, -2.36f, -27.34f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c34", ModelPartBuilder.create().uv(0, 105).cuboid(-1.5f, -1.5f, -0.5f, 3, 3, 1, new Dilation(-0.123f, 0.081f, -0.29f)),
            ModelTransform.of(-4.24f, -2.36f, -27.88f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c35", ModelPartBuilder.create().uv(0, 105).cuboid(-1.5f, -1.5f, -0.5f, 3, 3, 1, new Dilation(-0.123f, 0.081f, -0.29f)),
            ModelTransform.of(4.24f, -2.36f, -27.88f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c36", ModelPartBuilder.create().uv(120, 105).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(0.163f, 0.163f, -0.35f)),
            ModelTransform.of(-3.169f, -3.431f, -28.2f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c37", ModelPartBuilder.create().uv(120, 105).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(0.163f, 0.163f, -0.35f)),
            ModelTransform.of(3.169f, -3.431f, -28.2f, 0.0f, 0.0f, 0.0f));
        head.addChild("c38", ModelPartBuilder.create().uv(430, 92).cuboid(-2.0f, -2.0f, -1.0f, 4, 4, 2, new Dilation(-0.2336f, -0.2198f, -0.15f)),
            ModelTransform.of(-9.7f, -4.44f, -26.38f, 0.0f, 0.0f, 0.0f));
        head.addChild("c39", ModelPartBuilder.create().uv(430, 92).cuboid(-2.0f, -2.0f, -1.0f, 4, 4, 2, new Dilation(-0.2336f, -0.2198f, -0.15f)),
            ModelTransform.of(9.7f, -4.44f, -26.38f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c40", ModelPartBuilder.create().uv(8, 105).cuboid(-1.5f, -1.5f, -0.5f, 3, 3, 1, new Dilation(-0.12f, -0.12f, -0.08f)),
            ModelTransform.of(-9.7f, -4.44f, -27.2f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c41", ModelPartBuilder.create().uv(8, 105).cuboid(-1.5f, -1.5f, -0.5f, 3, 3, 1, new Dilation(-0.12f, -0.12f, -0.08f)),
            ModelTransform.of(9.7f, -4.44f, -27.2f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c42", ModelPartBuilder.create().uv(96, 105).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1, new Dilation(0.2452f, -0.1444f, -0.29f)),
            ModelTransform.of(-9.7f, -4.44f, -27.74f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c43", ModelPartBuilder.create().uv(96, 105).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1, new Dilation(0.2452f, -0.1444f, -0.29f)),
            ModelTransform.of(9.7f, -4.44f, -27.74f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c44", ModelPartBuilder.create().uv(120, 105).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(-0.1412f, -0.1412f, -0.35f)),
            ModelTransform.of(-9.1204f, -5.0196f, -28.06f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c45", ModelPartBuilder.create().uv(120, 105).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(-0.1412f, -0.1412f, -0.35f)),
            ModelTransform.of(9.1204f, -5.0196f, -28.06f, 0.0f, 0.0f, 0.0f));
        head.addChild("c46", ModelPartBuilder.create().uv(484, 92).cuboid(-1.5f, -1.5f, -1.0f, 3, 3, 2, new Dilation(-0.0536f, -0.0423f, -0.15f)),
            ModelTransform.of(-7.74f, 1.44f, -26.36f, 0.0f, 0.0f, 0.0f));
        head.addChild("c47", ModelPartBuilder.create().uv(484, 92).cuboid(-1.5f, -1.5f, -1.0f, 3, 3, 2, new Dilation(-0.0536f, -0.0423f, -0.15f)),
            ModelTransform.of(7.74f, 1.44f, -26.36f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c48", ModelPartBuilder.create().uv(100, 105).cuboid(-1.0f, -1.0f, -0.5f, 2, 2, 1, new Dilation(0.13f, 0.13f, -0.08f)),
            ModelTransform.of(-7.74f, 1.44f, -27.18f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c49", ModelPartBuilder.create().uv(100, 105).cuboid(-1.0f, -1.0f, -0.5f, 2, 2, 1, new Dilation(0.13f, 0.13f, -0.08f)),
            ModelTransform.of(7.74f, 1.44f, -27.18f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c50", ModelPartBuilder.create().uv(124, 105).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(0.1102f, 0.2006f, -0.29f)),
            ModelTransform.of(-7.74f, 1.44f, -27.72f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c51", ModelPartBuilder.create().uv(124, 105).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(0.1102f, 0.2006f, -0.29f)),
            ModelTransform.of(7.74f, 1.44f, -27.72f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c52", ModelPartBuilder.create().uv(120, 105).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(-0.2062f, -0.2062f, -0.35f)),
            ModelTransform.of(-7.2654f, 0.9654f, -28.04f, 0.0f, 0.0f, 0.0f));
        ocelli.addChild("c53", ModelPartBuilder.create().uv(120, 105).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(-0.2062f, -0.2062f, -0.35f)),
            ModelTransform.of(7.2654f, 0.9654f, -28.04f, 0.0f, 0.0f, 0.0f));
        fangs.addChild("c54", ModelPartBuilder.create().uv(78, 92).cuboid(-2.5f, -3.0f, -3.0f, 5, 6, 6, new Dilation(0.03f, -0.15f, -0.24f)),
            ModelTransform.of(-3.76f, 1.0f, -1.44f, -0.244346f, 0.261799f, 0.0f));
        fangs.addChild("c55", ModelPartBuilder.create().uv(78, 92).cuboid(-2.5f, -3.0f, -3.0f, 5, 6, 6, new Dilation(0.03f, -0.15f, -0.24f)),
            ModelTransform.of(3.76f, 1.0f, -1.44f, -0.244346f, -0.261799f, 0.0f));
        fangs.addChild("c56", ModelPartBuilder.create().uv(348, 92).cuboid(-1.0f, -2.5f, -1.5f, 2, 5, 3, new Dilation(0.2f, 0.19f, -0.24f)),
            ModelTransform.of(-4.68f, 3.92f, -3.32f, -0.558505f, 0.0f, -0.20944f));
        fangs.addChild("c57", ModelPartBuilder.create().uv(348, 92).cuboid(-1.0f, -2.5f, -1.5f, 2, 5, 3, new Dilation(0.2f, 0.19f, -0.24f)),
            ModelTransform.of(4.68f, 3.92f, -3.32f, -0.558505f, 0.0f, 0.20944f));
        fangs.addChild("c58", ModelPartBuilder.create().uv(454, 92).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.09f, -0.11f, -0.13f)),
            ModelTransform.of(-3.26f, 6.24f, -3.8f, 0.226893f, 0.0f, -0.837758f));
        fangs.addChild("c59", ModelPartBuilder.create().uv(454, 92).cuboid(-1.0f, -2.0f, -1.0f, 2, 4, 2, new Dilation(-0.09f, -0.11f, -0.13f)),
            ModelTransform.of(3.26f, 6.24f, -3.8f, 0.226893f, 0.0f, 0.837758f));
        fangs.addChild("c60", ModelPartBuilder.create().uv(200, 92).cuboid(-4.0f, -3.0f, -2.5f, 8, 6, 5, new Dilation(0.21f, -0.06f, 0.17f)),
            ModelTransform.of(0f, 1.74f, -0.8f, -0.366519f, 0.0f, 0.0f));
        fangs.addChild("c61", ModelPartBuilder.create().uv(312, 92).cuboid(-2.5f, -2.5f, -2.0f, 5, 5, 4, new Dilation(0.08f, -0.11f, 0.19f)),
            ModelTransform.of(0f, 4.52f, -2.34f, -0.628319f, 0.0f, 0.0f));
        fangs.addChild("c62", ModelPartBuilder.create().uv(462, 92).cuboid(-1.0f, -1.5f, -1.5f, 2, 3, 3, new Dilation(0.11f, -0.05f, -0.19f)),
            ModelTransform.of(0f, 6.34f, -4.04f, -0.418879f, 0.0f, 0.0f));
        head.addChild("c63", ModelPartBuilder.create().uv(0, 74).cuboid(-4.0f, -4.5f, -4.5f, 8, 9, 9, new Dilation(-0.06f, 0.01f, -0.11f)),
            ModelTransform.of(-8.68f, 5.42f, -21.64f, -0.366519f, -0.244346f, -0.20944f));
        head.addChild("c64", ModelPartBuilder.create().uv(0, 74).cuboid(-4.0f, -4.5f, -4.5f, 8, 9, 9, new Dilation(-0.06f, 0.01f, -0.11f)),
            ModelTransform.of(8.68f, 5.42f, -21.64f, -0.366519f, 0.244346f, 0.20944f));
        mantle.addChild("c65", ModelPartBuilder.create().uv(184, 48).cuboid(-7.5f, -2.0f, -9.0f, 15, 4, 18, new Dilation(-0.04f, -0.15f, -0.15f)),
            ModelTransform.of(0f, -7.64f, 16.28f, 0.122173f, 0.0f, 0.0f));
        coxa.addChild("c66", ModelPartBuilder.create().uv(156, 74).cuboid(-3.5f, -3.0f, -5.5f, 7, 6, 11, new Dilation(-0.21f, 0.08f, 0.15f)),
            ModelTransform.of(0f, 0f, -4.62f, 0.0f, 0.0f, 0.0f));
        coxa.addChild("c67", ModelPartBuilder.create().uv(358, 92).cuboid(-3.5f, -3.0f, -1.0f, 7, 6, 2, new Dilation(-0.1f, 0.21f, 0.24f)),
            ModelTransform.of(0f, 0f, -9.44f, 0.0f, 0.0f, 0.0f));
        thigh.addChild("c68", ModelPartBuilder.create().uv(92, 48).cuboid(-3.0f, -3.0f, -8.5f, 6, 6, 17, new Dilation(-0.18f, -0.24f, -0.14f)),
            ModelTransform.of(0f, 0f, -7.04f, 0.0f, 0.0f, 0.0f));
        thigh.addChild("c69", ModelPartBuilder.create().uv(100, 92).cuboid(-3.0f, -3.0f, -3.0f, 6, 6, 6, new Dilation(0.07f, 0.2f, -0.19f)),
            ModelTransform.of(0f, -0.36f, -14.28f, 0.331613f, 0.0f, 0.0f));
        thigh.addChild("c70", ModelPartBuilder.create().uv(376, 92).cuboid(-1.5f, -2.5f, -1.5f, 3, 5, 3, new Dilation(0.19f, -0.18f, 0.17f)),
            ModelTransform.of(0f, -2.76f, -14.94f, 0.436332f, 0.0f, 0.0f));
        shin.addChild("c71", ModelPartBuilder.create().uv(138, 48).cuboid(-2.0f, -2.0f, -9.5f, 4, 4, 19, new Dilation(0.13f, 0.15f, 0.19f)),
            ModelTransform.of(0f, 0f, -8.52f, 0.0f, 0.0f, 0.0f));
        shin.addChild("c72", ModelPartBuilder.create().uv(16, 105).cuboid(-1.5f, -0.5f, -1.5f, 3, 1, 3, new Dilation(-0.04f, 0.16f, 0.04f)),
            ModelTransform.of(0f, 2.24f, -2.64f, 0.0f, 0.0f, 0.0f));
        shin.addChild("c73", ModelPartBuilder.create().uv(16, 105).cuboid(-1.5f, -0.5f, -1.5f, 3, 1, 3, new Dilation(-0.04f, 0.16f, 0.04f)),
            ModelTransform.of(0f, 2.24f, -6.54f, 0.0f, 0.0f, 0.0f));
        shin.addChild("c74", ModelPartBuilder.create().uv(16, 105).cuboid(-1.5f, -0.5f, -1.5f, 3, 1, 3, new Dilation(-0.04f, 0.16f, 0.04f)),
            ModelTransform.of(0f, 2.24f, -10.44f, 0.0f, 0.0f, 0.0f));
        shin.addChild("c75", ModelPartBuilder.create().uv(16, 105).cuboid(-1.5f, -0.5f, -1.5f, 3, 1, 3, new Dilation(-0.04f, 0.16f, 0.04f)),
            ModelTransform.of(0f, 2.24f, -14.34f, 0.0f, 0.0f, 0.0f));
        wrist.addChild("c76", ModelPartBuilder.create().uv(356, 74).cuboid(-1.5f, -1.5f, -6.0f, 3, 3, 12, new Dilation(-0.04f, 0.08f, -0.01f)),
            ModelTransform.of(0f, 0f, -5.08f, 0.0f, 0.0f, 0.0f));
        wrist.addChild("c77", ModelPartBuilder.create().uv(494, 92).cuboid(-1.5f, -1.5f, -1.0f, 3, 3, 2, new Dilation(0.1f, 0.11f, 0.19f)),
            ModelTransform.of(0f, -0.08f, -9.64f, 0.0f, 0.0f, 0.0f));
        hook.addChild("c78", ModelPartBuilder.create().uv(274, 92).cuboid(-1.0f, -1.0f, -4.0f, 2, 2, 8, new Dilation(0.16f, 0.21f, -0.06f)),
            ModelTransform.of(0f, 0f, -3.02f, 0.0f, 0.0f, 0.0f));
        hook.addChild("c79", ModelPartBuilder.create().uv(472, 92).cuboid(-1.0f, -1.0f, -2.0f, 2, 2, 4, new Dilation(-0.2f, -0.07f, 0.21f)),
            ModelTransform.of(0f, -0.56f, -7.68f, -0.401426f, 0.0f, 0.0f));
        coxa.addChild("c80", ModelPartBuilder.create().uv(478, 74).cuboid(-3.5f, -3.5f, -3.5f, 7, 7, 7, new Dilation(0.12f, 0.01f, -0.18f)),
            ModelTransform.of(0f, 0.38f, -3.46f, 0.0f, 0.0f, 0.0f));
        thigh.addChild("c81", ModelPartBuilder.create().uv(26, 92).cuboid(-3.0f, -3.0f, -3.5f, 6, 6, 7, new Dilation(0.06f, -0.13f, 0.24f)),
            ModelTransform.of(0f, 0.48f, -9.48f, 0.0f, 0.0f, 0.0f));
        shin.addChild("c82", ModelPartBuilder.create().uv(388, 92).cuboid(-2.5f, -2.5f, -1.5f, 5, 5, 3, new Dilation(-0.02f, -0.07f, 0.24f)),
            ModelTransform.of(0f, -0.56f, -0.78f, 0.0f, 0.0f, 0.0f));
        wrist.addChild("c83", ModelPartBuilder.create().uv(330, 92).cuboid(-2.0f, -2.0f, -2.5f, 4, 4, 5, new Dilation(-0.18f, -0.08f, 0.12f)),
            ModelTransform.of(0f, 0f, -1.44f, 0.0f, 0.0f, 0.0f));
        wrist.addChild("c84", ModelPartBuilder.create().uv(106, 105).cuboid(-1.0f, -0.5f, -1.0f, 2, 1, 2, new Dilation(0.23f, -0.03f, 0.19f)),
            ModelTransform.of(0f, 1.64f, -1.82f, 0.0f, 0.0f, 0.0f));
        wrist.addChild("c85", ModelPartBuilder.create().uv(106, 105).cuboid(-1.0f, -0.5f, -1.0f, 2, 1, 2, new Dilation(0.23f, -0.03f, 0.19f)),
            ModelTransform.of(0f, 1.64f, -5.08f, 0.0f, 0.0f, 0.0f));
        wrist.addChild("c86", ModelPartBuilder.create().uv(106, 105).cuboid(-1.0f, -0.5f, -1.0f, 2, 1, 2, new Dilation(0.23f, -0.03f, 0.19f)),
            ModelTransform.of(0f, 1.64f, -8.34f, 0.0f, 0.0f, 0.0f));
        hook.addChild("c87", ModelPartBuilder.create().uv(28, 105).cuboid(-0.5f, -0.5f, -1.5f, 1, 1, 3, new Dilation(0.13f, 0.19f, 0.14f)),
            ModelTransform.of(0f, -2.08f, -10.28f, -0.680678f, 0.0f, 0.0f));
        stalk.addChild("c88", ModelPartBuilder.create().uv(192, 74).cuboid(-1.5f, -1.5f, -7.0f, 3, 3, 14, new Dilation(-0.13f, 0.02f, -0.21f)),
            ModelTransform.of(0f, 0f, -5.88f, 0.0f, 0.0f, 0.0f));
        club.addChild("c89", ModelPartBuilder.create().uv(386, 74).cuboid(-2.0f, -1.5f, -6.0f, 4, 3, 12, new Dilation(0.07f, 0.17f, 0.08f)),
            ModelTransform.of(0f, 0f, -5.12f, 0.0f, 0.0f, 0.0f));
        club.addChild("c90", ModelPartBuilder.create().uv(414, 92).cuboid(-1.5f, -1.0f, -2.5f, 3, 2, 5, new Dilation(0.04f, 0.12f, -0.02f)),
            ModelTransform.of(0f, -0.46f, -10.7f, -0.244346f, 0.0f, 0.0f));
        club.addChild("c91", ModelPartBuilder.create().uv(16, 105).cuboid(-1.5f, -0.5f, -1.5f, 3, 1, 3, new Dilation(0.12f, -0.09f, -0.05f)),
            ModelTransform.of(0f, 1.84f, -2.06f, 0.0f, 0.0f, 0.0f));
        club.addChild("c92", ModelPartBuilder.create().uv(16, 105).cuboid(-1.5f, -0.5f, -1.5f, 3, 1, 3, new Dilation(0.12f, -0.09f, -0.05f)),
            ModelTransform.of(0f, 1.84f, -5.14f, 0.0f, 0.0f, 0.0f));
        club.addChild("c93", ModelPartBuilder.create().uv(16, 105).cuboid(-1.5f, -0.5f, -1.5f, 3, 1, 3, new Dilation(0.12f, -0.09f, -0.05f)),
            ModelTransform.of(0f, 1.84f, -8.22f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c94", ModelPartBuilder.create().uv(418, 74).cuboid(-8.0f, -0.5f, -7.0f, 16, 1, 14, new Dilation(0.0f, 0.24f, -0.2f)),
            ModelTransform.of(0f, -11.3f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c95", ModelPartBuilder.create().uv(124, 92).cuboid(-5.5f, -0.5f, -5.5f, 11, 1, 11, new Dilation(0.15f, 0.15f, 0.13f)),
            ModelTransform.of(0f, -12.28f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c96", ModelPartBuilder.create().uv(226, 92).cuboid(-4.5f, -0.5f, -5.0f, 9, 1, 10, new Dilation(0.18f, -0.19f, -0.22f)),
            ModelTransform.of(0f, -13.08f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c97", ModelPartBuilder.create().uv(36, 105).cuboid(-5.0f, -1.0f, -1.0f, 10, 2, 2, new Dilation(0.1f, -0.13f, -0.05f)),
            ModelTransform.of(0f, -13.22f, -4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c98", ModelPartBuilder.create().uv(60, 105).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2, new Dilation(-0.04f, -0.16f, 0.02f)),
            ModelTransform.of(-4.74f, -13.3f, -4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c99", ModelPartBuilder.create().uv(60, 105).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2, new Dilation(-0.04f, -0.16f, 0.02f)),
            ModelTransform.of(4.74f, -13.3f, -4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c100", ModelPartBuilder.create().uv(36, 105).cuboid(-5.0f, -1.0f, -1.0f, 10, 2, 2, new Dilation(0.1f, -0.13f, -0.05f)),
            ModelTransform.of(0f, -13.22f, 4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c101", ModelPartBuilder.create().uv(60, 105).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2, new Dilation(-0.04f, -0.16f, 0.02f)),
            ModelTransform.of(-4.74f, -13.3f, 4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c102", ModelPartBuilder.create().uv(60, 105).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2, new Dilation(-0.04f, -0.16f, 0.02f)),
            ModelTransform.of(4.74f, -13.3f, 4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c103", ModelPartBuilder.create().uv(66, 105).cuboid(-4.5f, -0.5f, -1.5f, 9, 1, 3, new Dilation(0.12f, 0.07f, 0.16f)),
            ModelTransform.of(-10.38f, -11.14f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c104", ModelPartBuilder.create().uv(66, 105).cuboid(-4.5f, -0.5f, -1.5f, 9, 1, 3, new Dilation(0.12f, 0.07f, 0.16f)),
            ModelTransform.of(10.38f, -11.14f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c105", ModelPartBuilder.create().uv(394, 48).cuboid(-0.5f, -8.5f, -1.5f, 1, 17, 3, new Dilation(0.08f, 0.22f, 0.15f)),
            ModelTransform.of(-14.76f, -2.5f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c106", ModelPartBuilder.create().uv(394, 48).cuboid(-0.5f, -8.5f, -1.5f, 1, 17, 3, new Dilation(0.08f, 0.22f, 0.15f)),
            ModelTransform.of(14.76f, -2.5f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c107", ModelPartBuilder.create().uv(404, 92).cuboid(-0.5f, -2.0f, -2.0f, 1, 4, 4, new Dilation(-0.05f, 0.03f, 0.24f)),
            ModelTransform.of(-15.4f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c108", ModelPartBuilder.create().uv(404, 92).cuboid(-0.5f, -2.0f, -2.0f, 1, 4, 4, new Dilation(-0.05f, 0.03f, 0.24f)),
            ModelTransform.of(15.4f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c109", ModelPartBuilder.create().uv(90, 105).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2, new Dilation(-0.35f, 0.1f, 0.2f)),
            ModelTransform.of(-15.92f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c110", ModelPartBuilder.create().uv(90, 105).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2, new Dilation(-0.35f, 0.1f, 0.2f)),
            ModelTransform.of(15.92f, -2.06f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c111", ModelPartBuilder.create().uv(114, 105).cuboid(-0.5f, -0.5f, -1.0f, 1, 1, 2, new Dilation(-0.29f, -0.07f, 0.19f)),
            ModelTransform.of(-16.08f, -2.06f, -0.8f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c112", ModelPartBuilder.create().uv(114, 105).cuboid(-0.5f, -0.5f, -1.0f, 1, 1, 2, new Dilation(-0.29f, -0.07f, 0.19f)),
            ModelTransform.of(16.08f, -2.06f, -0.8f, 0.0f, 0.0f, 0.0f));
        armor.addChild("c113", ModelPartBuilder.create().uv(402, 48).cuboid(-5.0f, -1.5f, -8.5f, 10, 3, 17, new Dilation(-0.0554f, -0.22f, 0.0f)),
            ModelTransform.of(-10.1844f, -10.56f, 2.54f, 0.0f, 0.0f, -0.10472f));
        armor.addChild("c114", ModelPartBuilder.create().uv(402, 48).cuboid(-5.0f, -1.5f, -8.5f, 10, 3, 17, new Dilation(-0.0554f, -0.22f, 0.0f)),
            ModelTransform.of(10.1844f, -10.56f, 2.54f, 0.0f, 0.0f, 0.10472f));
        armor.addChild("c115", ModelPartBuilder.create().uv(34, 74).cuboid(-1.5f, -5.5f, -3.5f, 3, 11, 7, new Dilation(-0.2f, -0.05f, -0.16f)),
            ModelTransform.of(-15.02f, -5.5f, -4.6f, 0.15708f, 0.0f, 0.10472f));
        armor.addChild("c116", ModelPartBuilder.create().uv(34, 74).cuboid(-1.5f, -5.5f, -3.5f, 3, 11, 7, new Dilation(-0.2f, -0.05f, -0.16f)),
            ModelTransform.of(15.02f, -5.5f, -4.6f, 0.15708f, 0.0f, -0.10472f));
        armor.addChild("c117", ModelPartBuilder.create().uv(226, 74).cuboid(-1.5f, -5.0f, -3.5f, 3, 10, 7, new Dilation(-0.2f, -0.05f, -0.16f)),
            ModelTransform.of(-15.152f, -4.8f, 1.58f, 0.15708f, 0.0f, 0.10472f));
        armor.addChild("c118", ModelPartBuilder.create().uv(226, 74).cuboid(-1.5f, -5.0f, -3.5f, 3, 10, 7, new Dilation(-0.2f, -0.05f, -0.16f)),
            ModelTransform.of(15.152f, -4.8f, 1.58f, 0.15708f, 0.0f, -0.10472f));
        armor.addChild("c119", ModelPartBuilder.create().uv(316, 74).cuboid(-1.5f, -4.5f, -3.5f, 3, 9, 7, new Dilation(-0.2f, -0.05f, -0.16f)),
            ModelTransform.of(-15.284f, -4.1f, 7.76f, 0.15708f, 0.0f, 0.10472f));
        armor.addChild("c120", ModelPartBuilder.create().uv(316, 74).cuboid(-1.5f, -4.5f, -3.5f, 3, 9, 7, new Dilation(-0.2f, -0.05f, -0.16f)),
            ModelTransform.of(15.284f, -4.1f, 7.76f, 0.15708f, 0.0f, -0.10472f));
        armor.addChild("c121", ModelPartBuilder.create().uv(54, 74).cuboid(-0.5f, -0.5f, -8.5f, 1, 1, 17, new Dilation(-0.03f, 0.17f, 0.23f)),
            ModelTransform.of(-16.5f, -4.2f, 2.24f, -0.10472f, 0.0f, 0.0f));
        armor.addChild("c122", ModelPartBuilder.create().uv(54, 74).cuboid(-0.5f, -0.5f, -8.5f, 1, 1, 17, new Dilation(-0.03f, 0.17f, 0.23f)),
            ModelTransform.of(16.5f, -4.2f, 2.24f, -0.10472f, 0.0f, 0.0f));
        return TexturedModelData.of(data, 512, 512).createModel();
    }
}
