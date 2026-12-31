package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Solarca • esqueleto equino, galhadas em degraus e plumas escapulares. */
final class SolarcaParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-5.0f,-8f,-17.0f,10,11,22)
            .uv(90,0).cuboid(-4.5f,0.34f,-13.4f,9,4,15),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(138,0).cuboid(-5.5f,-5.5f,-4.0f,11,11,8),ModelTransform.of(0f,-2.22f,-13f,0.10472f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(176,0).cuboid(-5.5f,-5.5f,-4.0f,11,11,8),ModelTransform.of(0f,-2.41f,1.35f,-0.06981f,0.0f,0.0f));
        body.addChild("facet2",ModelPartBuilder.create()
            .uv(450,0).cuboid(-3.5f,-3.5f,-1.5f,7,7,3),ModelTransform.of(0f,-1.4f,-16.4f,-0.13963f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(64,0).cuboid(-3.0f,-6.25f,-1.79f,6,13,7)
            .uv(214,0).cuboid(-3.5f,-11f,-5.1f,7,7,9)
            .uv(470,0).cuboid(-2.5f,-9.5f,-7.85f,5,5,5)
            .uv(372,33).cuboid(-1.5f,-10.9f,-5.39f,3,3,1)
            .uv(130,33).cuboid(-3.0f,-8.83f,-9.71f,6,4,4)
            .uv(414,33).cuboid(-2.18f,-7.74f,-10.11f,1,2,1)
            .uv(414,33).cuboid(1.18f,-7.74f,-10.11f,1,2,1)
            .uv(324,33).cuboid(-2.5f,-5.08f,-8.0f,5,1,4,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        head.addChild("facet3",ModelPartBuilder.create()
            .uv(404,0).cuboid(-2.0f,-4.5f,-1.0f,4,9,2),ModelTransform.of(0f,1.12f,-1.31f,0.06981f,0.0f,0.0f));
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet4",ModelPartBuilder.create()
            .uv(280,33).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(-3.62f,-10.58f,2.77f,-0.19199f,0.0f,-0.85521f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet5",ModelPartBuilder.create()
            .uv(280,33).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(3.62f,-10.58f,2.77f,-0.19199f,0.0f,0.85521f));
        earR.addChild("facet6",ModelPartBuilder.create()
            .uv(380,33).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(-3.92f,-10.72f,2.16f,-0.19199f,0.0f,-0.85521f));
        earL.addChild("facet7",ModelPartBuilder.create()
            .uv(380,33).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(3.92f,-10.72f,2.16f,-0.19199f,0.0f,0.85521f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        var front=root.addChild("front",ModelPartBuilder.create()
            .uv(490,0).cuboid(-2.0f,-2f,-2.0f,4,6,4)
            .uv(150,33).cuboid(-1.5f,3.7f,-1.5f,3,5,3),ModelTransform.NONE);
        front.addChild("facet8",ModelPartBuilder.create()
            .uv(288,33).cuboid(-2.0f,-1.0f,-2.0f,4,2,4),ModelTransform.of(0f,7.58f,0.25f,0.15708f,0.0f,0.0f));
        front.addChild("facet9",ModelPartBuilder.create()
            .uv(304,33).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(-1.07f,9.0f,-0.39f,0.0f,0.05236f,0.0f));
        front.addChild("facet10",ModelPartBuilder.create()
            .uv(304,33).cuboid(-1.0f,-1.0f,-2.0f,2,2,4,new Dilation(0.0f,0.03125f,0.0f)),ModelTransform.of(1.07f,9.0f,-0.39f,0.0f,-0.05236f,0.0f));
        var hind=root.addChild("hind",ModelPartBuilder.create()
            .uv(490,0).cuboid(-2.0f,-2f,-1.0f,4,6,4)
            .uv(150,33).cuboid(-1.5f,3.7f,-0.5f,3,5,3),ModelTransform.NONE);
        hind.addChild("facet11",ModelPartBuilder.create()
            .uv(288,33).cuboid(-2.0f,-1.0f,-2.0f,4,2,4),ModelTransform.of(0f,7.58f,1.25f,0.15708f,0.0f,0.0f));
        hind.addChild("facet12",ModelPartBuilder.create()
            .uv(304,33).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(-1.07f,9.0f,0.61f,0.0f,0.05236f,0.0f));
        hind.addChild("facet13",ModelPartBuilder.create()
            .uv(304,33).cuboid(-1.0f,-1.0f,-2.0f,2,2,4,new Dilation(0.0f,0.03125f,0.0f)),ModelTransform.of(1.07f,9.0f,0.61f,0.0f,-0.05236f,0.0f));
        var armor=root.addChild("armor",ModelPartBuilder.create(),ModelTransform.NONE);
        armor.addChild("facet14",ModelPartBuilder.create()
            .uv(246,0).cuboid(-1.0f,-3.5f,-4.0f,2,7,8),ModelTransform.of(-5.63f,-3.5f,-12f,0.22689f,0.0f,0.0f));
        armor.addChild("facet15",ModelPartBuilder.create()
            .uv(246,0).cuboid(-1.0f,-3.5f,-4.0f,2,7,8),ModelTransform.of(5.63f,-3.5f,-12f,0.22689f,0.0f,0.0f));
        armor.addChild("facet16",ModelPartBuilder.create()
            .uv(342,0).cuboid(-1.0f,-3.0f,-3.5f,2,6,7),ModelTransform.of(-5.82f,-5.0f,1f,-0.24435f,0.0f,0.0f));
        armor.addChild("facet17",ModelPartBuilder.create()
            .uv(342,0).cuboid(-1.0f,-3.0f,-3.5f,2,6,7),ModelTransform.of(5.82f,-5.0f,1f,-0.24435f,0.0f,0.0f));
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(0,33).cuboid(-4.0f,-11.68f,-5.55f,8,2,8),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(162,33).cuboid(-2.5f,1.64f,-2.07f,5,3,5),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(360,0).cuboid(-6.0f,-8.65f,-10.52f,12,2,10)
            .uv(80,33).cuboid(-4.0f,-9.15f,-9.52f,8,1,8)
            .uv(182,33).cuboid(-3.5f,-9.53f,-9.02f,7,1,7)
            .uv(418,33).cuboid(-1.5f,-10.45f,-10.52f,3,1,2)
            .uv(306,0).cuboid(-6.05f,-8.15f,-9.02f,1,7,7)
            .uv(306,0).cuboid(5.05f,-8.15f,-9.02f,1,7,7)
            .uv(416,0).cuboid(-6.4f,-8.15f,-6.52f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(416,0).cuboid(5.4f,-8.15f,-6.52f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(342,33).cuboid(-6.6f,-2.15f,-7.02f,1,2,3)
            .uv(342,33).cuboid(5.6f,-2.15f,-7.02f,1,2,3)
            .uv(210,33).cuboid(-6.38f,-7.93f,-2.52f,1,7,1)
            .uv(210,33).cuboid(5.38f,-7.93f,-2.52f,1,7,1),ModelTransform.NONE);
        saddle.addChild("facet18",ModelPartBuilder.create()
            .uv(350,33).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-8.9f,-1.52f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet19",ModelPartBuilder.create()
            .uv(384,33).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-9.0f,-9.52f,0.24435f,0.0f,0.0f));
        var bridle=root.addChild("bridle",ModelPartBuilder.create()
            .uv(404,33).cuboid(-3.91f,-6.55f,-5.46f,1,2,2)
            .uv(404,33).cuboid(2.91f,-6.55f,-5.46f,1,2,2)
            .uv(428,33).cuboid(-3.0f,-10.01f,-7.01f,6,2,1,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        bridle.addChild("facet20",ModelPartBuilder.create()
            .uv(226,33).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(-3.37f,-6.8f,-2.5f,-0.43633f,0.0f,0.0f));
        bridle.addChild("facet21",ModelPartBuilder.create()
            .uv(226,33).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(3.37f,-6.8f,-2.5f,-0.43633f,0.0f,0.0f));
        head.addChild("facet22",ModelPartBuilder.create()
            .uv(32,33).cuboid(-1.0f,-1.0f,-4.0f,2,2,8),ModelTransform.of(0f,-10.76f,-0.09f,0.03491f,0.0f,0.0f));
        var mane=root.addChild("mane",ModelPartBuilder.create(),ModelTransform.NONE);
        mane.addChild("facet23",ModelPartBuilder.create()
            .uv(422,0).cuboid(-1.5f,-4.0f,-1.5f,3,8,3,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-7.62f,4.81f,-0.08727f,0.0f,0.0f));
        mane.addChild("facet24",ModelPartBuilder.create()
            .uv(322,0).cuboid(-1.5f,-5.5f,-1.5f,3,11,3),ModelTransform.of(0f,0.06f,5.42f,-0.08727f,0.0f,0.0f));
                head.addChild("solar0",ModelPartBuilder.create().uv(0,100).cuboid(-1.5f,-2.5f,-1.5f,3f,5f,3f),ModelTransform.of(-4f,-11f,-0.5f,-0.140f,0.000f,-0.980f));
        head.addChild("solar1",ModelPartBuilder.create().uv(46,100).cuboid(-1.3f,-2.5f,-1.3f,2.6f,5f,2.6f),ModelTransform.of(-7f,-13f,-1f,-0.140f,0.000f,-0.680f));
        head.addChild("solar2",ModelPartBuilder.create().uv(92,100).cuboid(-1.0f,-2.5f,-1.0f,2f,5f,2f),ModelTransform.of(-9f,-16f,-0.5f,-0.140f,0.000f,-0.280f));
        head.addChild("solar3",ModelPartBuilder.create().uv(138,100).cuboid(-0.7f,-1.5f,-0.75f,1.4f,3f,1.5f),ModelTransform.of(-9f,-19f,0f,-0.140f,0.000f,0.160f));
        head.addChild("solar4",ModelPartBuilder.create().uv(184,100).cuboid(-0.6f,-2.0f,-0.6f,1.2f,4f,1.2f),ModelTransform.of(-6.8f,-16f,-1f,-0.140f,0.000f,0.240f));
        head.addChild("solar5",ModelPartBuilder.create().uv(230,100).cuboid(-0.8f,-2.5f,-0.9f,1.6f,5f,1.8f),ModelTransform.of(-4.5f,-14f,0.7f,-0.140f,0.000f,-0.120f));
        head.addChild("solar6",ModelPartBuilder.create().uv(276,100).cuboid(-0.5f,-1.5f,-0.5f,1f,3f,1f),ModelTransform.of(-4f,-17f,1f,-0.140f,0.000f,0.290f));
        head.addChild("solar7",ModelPartBuilder.create().uv(322,100).cuboid(-0.675f,-2.0f,-0.75f,1.35f,4f,1.5f),ModelTransform.of(-2f,-12f,-4f,-0.140f,0.000f,-0.340f));
        body.addChild("solar8",ModelPartBuilder.create().uv(368,100).cuboid(-0.6f,-2.25f,-3.0f,1.2f,4.5f,6.0f),ModelTransform.of(-5.65f,-5.0f,-14.0f,0.560f,-0.150f,0.070f));
        body.addChild("solar9",ModelPartBuilder.create().uv(414,100).cuboid(-0.6f,-2.1f,-2.775f,1.2f,4.2f,5.55f),ModelTransform.of(-5.74f,-4.12f,-12.75f,0.390f,-0.150f,0.070f));
        body.addChild("solar10",ModelPartBuilder.create().uv(0,142).cuboid(-0.6f,-1.95f,-2.55f,1.2f,3.9f,5.1f),ModelTransform.of(-5.83f,-3.24f,-11.5f,0.220f,-0.150f,0.070f));
        body.addChild("solar11",ModelPartBuilder.create().uv(46,142).cuboid(-0.6f,-1.8f,-2.325f,1.2f,3.6f,4.65f),ModelTransform.of(-5.92f,-2.36f,-10.25f,0.050f,-0.150f,0.070f));
        body.addChild("solar12",ModelPartBuilder.create().uv(92,142).cuboid(-0.6f,-1.65f,-2.1f,1.2f,3.3f,4.2f),ModelTransform.of(-6.010000000000001f,-1.48f,-9.0f,-0.120f,-0.150f,0.070f));
        body.addChild("solar13",ModelPartBuilder.create().uv(138,142).cuboid(-0.5f,-1.0f,-3.0f,1f,2f,6.0f),ModelTransform.of(-5.55f,-5.0f,0.3f,0.360f,-0.075f,0.000f));
        body.addChild("solar14",ModelPartBuilder.create().uv(184,142).cuboid(-0.5f,-1.0f,-2.625f,1f,2f,5.25f),ModelTransform.of(-5.55f,-3.4f,0.7f,0.360f,-0.075f,0.000f));
        body.addChild("solar15",ModelPartBuilder.create().uv(230,142).cuboid(-0.5f,-1.0f,-2.25f,1f,2f,4.5f),ModelTransform.of(-5.55f,-1.7999999999999998f,1.1f,0.360f,-0.075f,0.000f));
        body.addChild("solar16",ModelPartBuilder.create().uv(276,142).cuboid(-0.5f,-1.0f,-1.875f,1f,2f,3.75f),ModelTransform.of(-5.55f,-0.1999999999999993f,1.5000000000000002f,0.360f,-0.075f,0.000f));
        head.addChild("solar17",ModelPartBuilder.create().uv(322,142).cuboid(-1.5f,-2.5f,-1.5f,3f,5f,3f),ModelTransform.of(4f,-11f,-0.5f,-0.140f,0.000f,0.980f));
        head.addChild("solar18",ModelPartBuilder.create().uv(368,142).cuboid(-1.3f,-2.5f,-1.3f,2.6f,5f,2.6f),ModelTransform.of(7f,-13f,-1f,-0.140f,0.000f,0.680f));
        head.addChild("solar19",ModelPartBuilder.create().uv(414,142).cuboid(-1.0f,-2.5f,-1.0f,2f,5f,2f),ModelTransform.of(9f,-16f,-0.5f,-0.140f,0.000f,0.280f));
        head.addChild("solar20",ModelPartBuilder.create().uv(0,184).cuboid(-0.7f,-1.5f,-0.75f,1.4f,3f,1.5f),ModelTransform.of(9f,-19f,0f,-0.140f,0.000f,-0.160f));
        head.addChild("solar21",ModelPartBuilder.create().uv(46,184).cuboid(-0.6f,-2.0f,-0.6f,1.2f,4f,1.2f),ModelTransform.of(6.8f,-16f,-1f,-0.140f,0.000f,-0.240f));
        head.addChild("solar22",ModelPartBuilder.create().uv(92,184).cuboid(-0.8f,-2.5f,-0.9f,1.6f,5f,1.8f),ModelTransform.of(4.5f,-14f,0.7f,-0.140f,0.000f,0.120f));
        head.addChild("solar23",ModelPartBuilder.create().uv(138,184).cuboid(-0.5f,-1.5f,-0.5f,1f,3f,1f),ModelTransform.of(4f,-17f,1f,-0.140f,0.000f,-0.290f));
        head.addChild("solar24",ModelPartBuilder.create().uv(184,184).cuboid(-0.675f,-2.0f,-0.75f,1.35f,4f,1.5f),ModelTransform.of(2f,-12f,-4f,-0.140f,0.000f,0.340f));
        body.addChild("solar25",ModelPartBuilder.create().uv(230,184).cuboid(-0.6f,-2.25f,-3.0f,1.2f,4.5f,6.0f),ModelTransform.of(5.65f,-5.0f,-14.0f,0.560f,0.150f,-0.070f));
        body.addChild("solar26",ModelPartBuilder.create().uv(276,184).cuboid(-0.6f,-2.1f,-2.775f,1.2f,4.2f,5.55f),ModelTransform.of(5.74f,-4.12f,-12.75f,0.390f,0.150f,-0.070f));
        body.addChild("solar27",ModelPartBuilder.create().uv(322,184).cuboid(-0.6f,-1.95f,-2.55f,1.2f,3.9f,5.1f),ModelTransform.of(5.83f,-3.24f,-11.5f,0.220f,0.150f,-0.070f));
        body.addChild("solar28",ModelPartBuilder.create().uv(368,184).cuboid(-0.6f,-1.8f,-2.325f,1.2f,3.6f,4.65f),ModelTransform.of(5.92f,-2.36f,-10.25f,0.050f,0.150f,-0.070f));
        body.addChild("solar29",ModelPartBuilder.create().uv(414,184).cuboid(-0.6f,-1.65f,-2.1f,1.2f,3.3f,4.2f),ModelTransform.of(6.010000000000001f,-1.48f,-9.0f,-0.120f,0.150f,-0.070f));
        body.addChild("solar30",ModelPartBuilder.create().uv(0,226).cuboid(-0.5f,-1.0f,-3.0f,1f,2f,6.0f),ModelTransform.of(5.55f,-5.0f,0.3f,0.360f,0.075f,0.000f));
        body.addChild("solar31",ModelPartBuilder.create().uv(46,226).cuboid(-0.5f,-1.0f,-2.625f,1f,2f,5.25f),ModelTransform.of(5.55f,-3.4f,0.7f,0.360f,0.075f,0.000f));
        body.addChild("solar32",ModelPartBuilder.create().uv(92,226).cuboid(-0.5f,-1.0f,-2.25f,1f,2f,4.5f),ModelTransform.of(5.55f,-1.7999999999999998f,1.1f,0.360f,0.075f,0.000f));
        body.addChild("solar33",ModelPartBuilder.create().uv(138,226).cuboid(-0.5f,-1.0f,-1.875f,1f,2f,3.75f),ModelTransform.of(5.55f,-0.1999999999999993f,1.5000000000000002f,0.360f,0.075f,0.000f));
        head.addChild("solar34",ModelPartBuilder.create().uv(184,226).cuboid(-1.25f,-1.4f,-3.25f,2.5f,2.8f,6.5f),ModelTransform.of(0f,-11.0f,6.7f,0.620f,0.000f,0.000f));
        head.addChild("solar35",ModelPartBuilder.create().uv(230,226).cuboid(-1.25f,-1.4f,-2.975f,2.5f,2.8f,5.95f),ModelTransform.of(0f,-8.55f,6.7f,0.620f,0.000f,0.000f));
        head.addChild("solar36",ModelPartBuilder.create().uv(276,226).cuboid(-1.25f,-1.4f,-2.7f,2.5f,2.8f,5.4f),ModelTransform.of(0f,-6.1f,6.7f,0.620f,0.000f,0.000f));
        head.addChild("solar37",ModelPartBuilder.create().uv(322,226).cuboid(-1.25f,-1.4f,-2.425f,2.5f,2.8f,4.85f),ModelTransform.of(0f,-3.6499999999999995f,6.7f,0.620f,0.000f,0.000f));
        head.addChild("solar38",ModelPartBuilder.create().uv(368,226).cuboid(-1.25f,-1.4f,-2.15f,2.5f,2.8f,4.3f),ModelTransform.of(0f,-1.1999999999999993f,6.7f,0.620f,0.000f,0.000f));
        head.addChild("solar39",ModelPartBuilder.create().uv(414,226).cuboid(-1.25f,-1.4f,-1.875f,2.5f,2.8f,3.75f),ModelTransform.of(0f,1.25f,6.7f,0.620f,0.000f,0.000f));
        head.addChild("solar40",ModelPartBuilder.create().uv(0,268).cuboid(-1.0f,-2.5f,-0.7f,2f,5f,1.4f),ModelTransform.of(0f,-9f,-5.9f,-0.020f,0.000f,0.000f));
        body.addChild("solar41",ModelPartBuilder.create().uv(46,268).cuboid(-2.0f,-3.0f,-1.0f,4f,6f,2f),ModelTransform.of(0f,-1f,-17.85f,-0.250f,0.000f,0.000f));
        var tail=root.addChild("tail",ModelPartBuilder.create()
            .uv(334,0).cuboid(-1.0f,0.2f,1.0f,2,12,2),ModelTransform.NONE);
        tail.addChild("facet31",ModelPartBuilder.create()
            .uv(214,33).cuboid(-1.5f,-2.5f,-1.5f,3,5,3),ModelTransform.of(0f,13.0f,2.45f,0.15708f,0.0f,0.0f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(266,0).cuboid(-1.5f,-4.0f,-3.5f,3,8,7,new Dilation(-0.1950f,-0.2400f,-0.3150f)),ModelTransform.of(-4.49f,-2.57f,-12.38f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet33",ModelPartBuilder.create()
            .uv(266,0).cuboid(-1.5f,-4.0f,-3.5f,3,8,7,new Dilation(-0.1950f,-0.2400f,-0.3150f)),ModelTransform.of(4.49f,-2.57f,-12.38f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet36",ModelPartBuilder.create()
            .uv(286,0).cuboid(-1.5f,-4.0f,-3.5f,3,8,7,new Dilation(-0.1950f,-0.2400f,-0.3150f)),ModelTransform.of(-4.44f,-2.35f,1.04f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet37",ModelPartBuilder.create()
            .uv(286,0).cuboid(-1.5f,-4.0f,-3.5f,3,8,7,new Dilation(-0.1950f,-0.2400f,-0.3150f)),ModelTransform.of(4.44f,-2.35f,1.04f,-0.22689f,0.15708f,-0.19199f));
        body.addChild("facet38",ModelPartBuilder.create()
            .uv(434,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5),ModelTransform.of(-2.75f,-0.27f,-16.56f,0.33161f,-0.20944f,-0.22689f));
        body.addChild("facet39",ModelPartBuilder.create()
            .uv(434,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5),ModelTransform.of(2.75f,-0.27f,-16.56f,0.33161f,0.20944f,0.22689f));
        head.addChild("facet40",ModelPartBuilder.create()
            .uv(68,33).cuboid(-1.0f,-3.0f,-2.0f,2,6,4),ModelTransform.of(-2.76f,0.65f,3.18f,0.24435f,-0.12217f,0.15708f));
        head.addChild("facet41",ModelPartBuilder.create()
            .uv(68,33).cuboid(-1.0f,-3.0f,-2.0f,2,6,4),ModelTransform.of(2.76f,0.65f,3.18f,0.24435f,0.12217f,-0.15708f));
        head.addChild("facet42",ModelPartBuilder.create()
            .uv(242,33).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(-1.58f,-2.81f,4.59f,0.38397f,-0.15708f,-0.19199f));
        head.addChild("facet43",ModelPartBuilder.create()
            .uv(242,33).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(1.58f,-2.81f,4.59f,0.38397f,0.15708f,0.19199f));
        head.addChild("facet44",ModelPartBuilder.create()
            .uv(242,33).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(-1.58f,-0.2f,4.78f,0.38397f,-0.15708f,-0.19199f));
        head.addChild("facet45",ModelPartBuilder.create()
            .uv(242,33).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(1.58f,-0.2f,4.78f,0.38397f,0.15708f,0.19199f));
        head.addChild("facet46",ModelPartBuilder.create()
            .uv(242,33).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(-1.58f,2.41f,4.97f,0.38397f,-0.15708f,-0.19199f));
        head.addChild("facet47",ModelPartBuilder.create()
            .uv(242,33).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(1.58f,2.41f,4.97f,0.38397f,0.15708f,0.19199f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.425f,-8.0f,-3.69f,0f,-1.5708f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(112,33).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(252,33).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.705f,-2.55f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(266,33).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.705f,-2.55f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2.0f; socket.yScale=1.18f; socket.zScale=0.18f;
        return model;
    }
}
