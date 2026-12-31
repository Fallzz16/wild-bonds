package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class InferocinoParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-10.0f,-12.92f,-27.75f,20,20,44,new Dilation(-5.0f,-5.0f,-11.0f))
            .uv(128,0).cuboid(-9.0f,-3.5f,-22.25f,18,10,32,new Dilation(-4.5f,-2.5f,-8.0f))
            .uv(228,0).cuboid(-6.92f,-9.36f,-20.53f,4,14,28,new Dilation(-1.0f,-3.5f,-7.0f))
            .uv(228,0).cuboid(2.92f,-9.36f,-20.53f,4,14,28,new Dilation(-1.0f,-3.5f,-7.0f)),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(424,0).cuboid(-11.0f,-11.0f,-9.0f,22,22,18,new Dilation(-5.5f,-5.5f,-4.5f)),ModelTransform.of(0f,-1.3f,-13f,0.13963f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(0,64).cuboid(-11.0f,-11.0f,-8.0f,22,22,16,new Dilation(-5.5f,-5.5f,-4.0f)),ModelTransform.of(0f,-2.38f,1.6f,-0.10472f,0.0f,0.0f));
        var stars=root.addChild("stars",ModelPartBuilder.create()
            .uv(124,152).cuboid(-6.12f,-2.86f,-12.0f,1,2,12)
            .uv(124,152).cuboid(5.12f,-2.86f,-12.0f,1,2,12),ModelTransform.NONE);
        body.addChild("facet2",ModelPartBuilder.create()
            .uv(28,130).cuboid(-2.0f,-7.0f,-3.0f,4,14,6,new Dilation(-1.0f,-3.5f,-1.5f)),ModelTransform.of(-5.72f,-3.3f,-11.65f,0.22689f,0.0f,0.10472f));
        body.addChild("facet3",ModelPartBuilder.create()
            .uv(28,130).cuboid(-2.0f,-7.0f,-3.0f,4,14,6,new Dilation(-1.0f,-3.5f,-1.5f)),ModelTransform.of(5.72f,-3.3f,-11.65f,0.22689f,0.0f,-0.10472f));
        body.addChild("facet4",ModelPartBuilder.create()
            .uv(274,152).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-5.38f,1.51f,-10.72f,-0.40143f,0.0f,-0.27925f));
        body.addChild("facet5",ModelPartBuilder.create()
            .uv(274,152).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(5.38f,1.51f,-10.72f,-0.40143f,0.0f,0.27925f));
        body.addChild("facet6",ModelPartBuilder.create()
            .uv(382,152).cuboid(-2.0f,-2.0f,-3.0f,4,4,6,new Dilation(-1.0f,-1.0f,-1.5f)),ModelTransform.of(-6.2f,-5.93f,-12.25f,0.24435f,0.0f,0.0f));
        body.addChild("facet7",ModelPartBuilder.create()
            .uv(382,152).cuboid(-2.0f,-2.0f,-3.0f,4,4,6,new Dilation(-1.0f,-1.0f,-1.5f)),ModelTransform.of(6.2f,-5.93f,-12.25f,0.24435f,0.0f,0.0f));
        body.addChild("facet8",ModelPartBuilder.create()
            .uv(28,130).cuboid(-2.0f,-7.0f,-3.0f,4,14,6,new Dilation(-1.0f,-3.5f,-1.5f)),ModelTransform.of(-5.72f,-3.3f,-7.27f,0.22689f,0.0f,0.10472f));
        body.addChild("facet9",ModelPartBuilder.create()
            .uv(28,130).cuboid(-2.0f,-7.0f,-3.0f,4,14,6,new Dilation(-1.0f,-3.5f,-1.5f)),ModelTransform.of(5.72f,-3.3f,-7.27f,0.22689f,0.0f,-0.10472f));
        body.addChild("facet10",ModelPartBuilder.create()
            .uv(274,152).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-5.38f,1.51f,-6.34f,-0.40143f,0.0f,-0.27925f));
        body.addChild("facet11",ModelPartBuilder.create()
            .uv(274,152).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(5.38f,1.51f,-6.34f,-0.40143f,0.0f,0.27925f));
        body.addChild("facet12",ModelPartBuilder.create()
            .uv(382,152).cuboid(-2.0f,-2.0f,-3.0f,4,4,6,new Dilation(-1.0f,-1.0f,-1.5f)),ModelTransform.of(-6.2f,-5.93f,-7.87f,0.24435f,0.0f,0.0f));
        body.addChild("facet13",ModelPartBuilder.create()
            .uv(382,152).cuboid(-2.0f,-2.0f,-3.0f,4,4,6,new Dilation(-1.0f,-1.0f,-1.5f)),ModelTransform.of(6.2f,-5.93f,-7.87f,0.24435f,0.0f,0.0f));
        body.addChild("facet14",ModelPartBuilder.create()
            .uv(28,130).cuboid(-2.0f,-7.0f,-3.0f,4,14,6,new Dilation(-1.0f,-3.5f,-1.5f)),ModelTransform.of(-5.72f,-3.3f,-2.89f,0.22689f,0.0f,0.10472f));
        body.addChild("facet15",ModelPartBuilder.create()
            .uv(28,130).cuboid(-2.0f,-7.0f,-3.0f,4,14,6,new Dilation(-1.0f,-3.5f,-1.5f)),ModelTransform.of(5.72f,-3.3f,-2.89f,0.22689f,0.0f,-0.10472f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(274,152).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-5.38f,1.51f,-1.96f,-0.40143f,0.0f,-0.27925f));
        body.addChild("facet17",ModelPartBuilder.create()
            .uv(274,152).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(5.38f,1.51f,-1.96f,-0.40143f,0.0f,0.27925f));
        body.addChild("facet18",ModelPartBuilder.create()
            .uv(382,152).cuboid(-2.0f,-2.0f,-3.0f,4,4,6,new Dilation(-1.0f,-1.0f,-1.5f)),ModelTransform.of(-6.2f,-5.93f,-3.49f,0.24435f,0.0f,0.0f));
        body.addChild("facet19",ModelPartBuilder.create()
            .uv(382,152).cuboid(-2.0f,-2.0f,-3.0f,4,4,6,new Dilation(-1.0f,-1.0f,-1.5f)),ModelTransform.of(6.2f,-5.93f,-3.49f,0.24435f,0.0f,0.0f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(268,64).cuboid(-3.0f,-8.0f,-7.0f,6,16,14,new Dilation(-1.5f,-4.0f,-3.5f)),ModelTransform.of(-5.3f,-2.73f,-13.69f,0.12217f,0.0f,0.0f));
        body.addChild("facet21",ModelPartBuilder.create()
            .uv(268,64).cuboid(-3.0f,-8.0f,-7.0f,6,16,14,new Dilation(-1.5f,-4.0f,-3.5f)),ModelTransform.of(5.3f,-2.73f,-13.69f,0.12217f,0.0f,0.0f));
        body.addChild("facet22",ModelPartBuilder.create()
            .uv(268,102).cuboid(-3.0f,-5.0f,-6.0f,6,10,12,new Dilation(-1.5f,-2.5f,-3.0f)),ModelTransform.of(-5.93f,-3.6f,-14.12f,-0.27925f,0.0f,0.0f));
        body.addChild("facet23",ModelPartBuilder.create()
            .uv(268,102).cuboid(-3.0f,-5.0f,-6.0f,6,10,12,new Dilation(-1.5f,-2.5f,-3.0f)),ModelTransform.of(5.93f,-3.6f,-14.12f,-0.27925f,0.0f,0.0f));
        stars.addChild("facet24",ModelPartBuilder.create()
            .uv(166,168).cuboid(-0.5f,-0.5f,-2.5f,1,1,5),ModelTransform.of(-6.97f,-1.93f,-14.12f,-0.27925f,0.0f,0.0f));
        stars.addChild("facet25",ModelPartBuilder.create()
            .uv(166,168).cuboid(-0.5f,-0.5f,-2.5f,1,1,5),ModelTransform.of(6.97f,-1.93f,-14.12f,-0.27925f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(292,0).cuboid(-6.0f,-12.95f,-6.23f,12,26,16,new Dilation(-3.0f,-6.5f,-4.0f))
            .uv(448,64).cuboid(-7.0f,-13.17f,-7.42f,14,12,16,new Dilation(-3.5f,-3.0f,-4.0f))
            .uv(308,64).cuboid(-8.0f,-14.91f,-9.6f,16,14,16,new Dilation(-4.0f,-3.5f,-4.0f))
            .uv(304,102).cuboid(-7.0f,-12.84f,-10.27f,14,12,10,new Dilation(-3.46875f,-3.0f,-2.5f))
            .uv(48,130).cuboid(-6.0f,-11.86f,-12.68f,12,10,10,new Dilation(-3.0f,-2.5f,-2.5f))
            .uv(290,152).cuboid(-7.0f,-10.6f,-11.92f,14,8,4,new Dilation(-3.5f,-2.0f,-1.0f))
            .uv(178,168).cuboid(-2.61f,-8.65f,-11.79f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f))
            .uv(178,168).cuboid(0.61f,-8.65f,-11.79f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f))
            .uv(352,130).cuboid(-6.0f,-5.78f,-12.51f,12,4,12,new Dilation(-2.96875f,-1.0f,-3.0f))
            .uv(242,168).cuboid(-2.77f,-7.81f,-12.12f,2,2,2,new Dilation(-0.5f,-0.5f,-0.5f))
            .uv(242,168).cuboid(0.77f,-7.81f,-12.12f,2,2,2,new Dilation(-0.5f,-0.5f,-0.5f)),ModelTransform.NONE);
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        head.addChild("facet26",ModelPartBuilder.create()
            .uv(150,152).cuboid(-2.0f,-2.0f,-5.0f,4,4,10,new Dilation(-1.0f,-1.0f,-2.5f)),ModelTransform.of(-3.19f,-10.26f,-4.81f,-0.13963f,0.0f,0.17453f));
        head.addChild("facet27",ModelPartBuilder.create()
            .uv(150,152).cuboid(-2.0f,-2.0f,-5.0f,4,4,10,new Dilation(-1.0f,-1.0f,-2.5f)),ModelTransform.of(3.19f,-10.26f,-4.81f,-0.13963f,0.0f,-0.17453f));
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet28",ModelPartBuilder.create()
            .uv(400,130).cuboid(-2.0f,-5.0f,-3.0f,4,10,6,new Dilation(-1.0f,-2.5f,-1.5f)),ModelTransform.of(-3.68f,-11.34f,2.33f,-0.24435f,0.0f,-0.50615f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet29",ModelPartBuilder.create()
            .uv(400,130).cuboid(-2.0f,-5.0f,-3.0f,4,10,6,new Dilation(-1.0f,-2.5f,-1.5f)),ModelTransform.of(3.68f,-11.34f,2.33f,-0.24435f,0.0f,0.50615f));
        earR.addChild("facet30",ModelPartBuilder.create()
            .uv(18,168).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(-4.24f,-11.74f,1.23f,-0.24435f,0.0f,-0.50615f));
        earL.addChild("facet31",ModelPartBuilder.create()
            .uv(18,168).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(4.24f,-11.74f,1.23f,-0.24435f,0.0f,0.50615f));
        var matureHead=root.addChild("matureHead",ModelPartBuilder.create(),ModelTransform.NONE);
        matureHead.addChild("facet32",ModelPartBuilder.create()
            .uv(326,152).cuboid(-3.0f,-3.0f,-3.0f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.of(-4.01f,-4.775f,-6.795f,0.56928f,0.0f,-1.51039f));
        matureHead.addChild("facet33",ModelPartBuilder.create()
            .uv(326,152).cuboid(-3.0f,-3.0f,-3.0f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.of(4.01f,-4.775f,-6.795f,0.56928f,0.0f,1.51039f));
        matureHead.addChild("facet34",ModelPartBuilder.create()
            .uv(178,152).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(-5.91f,-6.35f,-8.35f,0.43424f,0.0f,-0.41451f));
        matureHead.addChild("facet35",ModelPartBuilder.create()
            .uv(178,152).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(5.91f,-6.35f,-8.35f,0.43424f,0.0f,0.41451f));
        matureHead.addChild("facet36",ModelPartBuilder.create()
            .uv(350,152).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-6.485f,-9.535f,-8.89f,-0.12967f,0.0f,0.0504f));
        matureHead.addChild("facet37",ModelPartBuilder.create()
            .uv(350,152).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(6.485f,-9.535f,-8.89f,-0.12967f,0.0f,-0.0504f));
        matureHead.addChild("facet38",ModelPartBuilder.create()
            .uv(186,168).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(-6.085f,-11.81f,-8.19f,-0.62249f,0.0f,0.4904f));
        matureHead.addChild("facet39",ModelPartBuilder.create()
            .uv(186,168).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(6.085f,-11.81f,-8.19f,-0.62249f,0.0f,-0.4904f));
        head.addChild("facet40",ModelPartBuilder.create()
            .uv(348,0).cuboid(-5.0f,-16.0f,-5.0f,10,32,10,new Dilation(-2.5f,-8.0f,-2.5f)),ModelTransform.of(0f,-4.16f,3.73f,-0.15708f,0.0f,0.0f));
        head.addChild("facet41",ModelPartBuilder.create()
            .uv(388,0).cuboid(-4.0f,-16.0f,-5.0f,8,32,10,new Dilation(-2.0f,-8.0f,-2.5f)),ModelTransform.of(0f,-5.69f,5.46f,0.05236f,0.0f,0.0f));
        var mane=root.addChild("mane",ModelPartBuilder.create(),ModelTransform.NONE);
        mane.addChild("facet42",ModelPartBuilder.create()
            .uv(188,130).cuboid(-3.0f,-6.0f,-3.0f,6,12,6,new Dilation(-1.5f,-3.0f,-1.5f)),ModelTransform.of(0f,-12.42f,1.26f,-0.40143f,0.0f,0.0f));
        var maneLight=root.addChild("maneLight",ModelPartBuilder.create(),ModelTransform.NONE);
        maneLight.addChild("facet43",ModelPartBuilder.create()
            .uv(194,168).cuboid(-0.5f,-2.0f,-1.0f,1,4,2),ModelTransform.of(0f,-15.32f,2.73f,-0.61087f,0.0f,0.0f));
        mane.addChild("facet44",ModelPartBuilder.create()
            .uv(212,130).cuboid(-3.0f,-5.0f,-4.0f,6,10,8,new Dilation(-1.5f,-2.5f,-2.0f)),ModelTransform.of(0f,-10.5f,8.3f,-0.59341f,0.0f,0.0f));
        maneLight.addChild("facet45",ModelPartBuilder.create()
            .uv(200,168).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(0f,-12.3f,10.54f,-0.68068f,0.0f,0.0f));
        maneLight.addChild("facet46",ModelPartBuilder.create()
            .uv(236,168).cuboid(-0.5f,-1.5f,-1.0f,1,3,2),ModelTransform.of(0f,-13.44f,12.24f,-0.92502f,0.0f,0.0f));
        maneLight.addChild("facet47",ModelPartBuilder.create()
            .uv(194,168).cuboid(-0.5f,-2.0f,-1.0f,1,4,2),ModelTransform.of(-2.28f,-9.55f,4.89f,-0.73304f,0.0f,0.0f));
        maneLight.addChild("facet48",ModelPartBuilder.create()
            .uv(194,168).cuboid(-0.5f,-2.0f,-1.0f,1,4,2),ModelTransform.of(2.28f,-9.55f,4.89f,-0.73304f,0.0f,0.0f));
        mane.addChild("facet49",ModelPartBuilder.create()
            .uv(212,130).cuboid(-3.0f,-5.0f,-4.0f,6,10,8,new Dilation(-1.46875f,-2.5f,-2.0f)),ModelTransform.of(0f,-5.46f,8.66f,-0.68068f,0.0f,0.0f));
        maneLight.addChild("facet50",ModelPartBuilder.create()
            .uv(200,168).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(0f,-7.26f,10.9f,-0.68068f,0.0f,0.0f));
        maneLight.addChild("facet51",ModelPartBuilder.create()
            .uv(236,168).cuboid(-0.5f,-1.5f,-1.0f,1,3,2),ModelTransform.of(0f,-8.4f,12.6f,-0.92502f,0.0f,0.0f));
        maneLight.addChild("facet52",ModelPartBuilder.create()
            .uv(194,168).cuboid(-0.5f,-2.0f,-1.0f,1,4,2),ModelTransform.of(-2.28f,-4.51f,4.89f,-0.73304f,0.0f,0.0f));
        maneLight.addChild("facet53",ModelPartBuilder.create()
            .uv(194,168).cuboid(-0.5f,-2.0f,-1.0f,1,4,2),ModelTransform.of(2.28f,-4.51f,4.89f,-0.73304f,0.0f,0.0f));
        mane.addChild("facet54",ModelPartBuilder.create()
            .uv(212,130).cuboid(-3.0f,-5.0f,-4.0f,6,10,8,new Dilation(-1.5f,-2.5f,-2.0f)),ModelTransform.of(0f,-0.42f,9.02f,-0.76794f,0.0f,0.0f));
        maneLight.addChild("facet55",ModelPartBuilder.create()
            .uv(200,168).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(0f,-2.22f,11.26f,-0.68068f,0.0f,0.0f));
        maneLight.addChild("facet56",ModelPartBuilder.create()
            .uv(236,168).cuboid(-0.5f,-1.5f,-1.0f,1,3,2),ModelTransform.of(0f,-3.36f,12.96f,-0.92502f,0.0f,0.0f));
        maneLight.addChild("facet57",ModelPartBuilder.create()
            .uv(194,168).cuboid(-0.5f,-2.0f,-1.0f,1,4,2),ModelTransform.of(-2.28f,0.53f,4.89f,-0.73304f,0.0f,0.0f));
        maneLight.addChild("facet58",ModelPartBuilder.create()
            .uv(194,168).cuboid(-0.5f,-2.0f,-1.0f,1,4,2),ModelTransform.of(2.28f,0.53f,4.89f,-0.73304f,0.0f,0.0f));
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet59",ModelPartBuilder.create()
            .uv(352,102).cuboid(-4.0f,-6.0f,-5.0f,8,12,10,new Dilation(-2.0f,-3.0f,-2.5f)),ModelTransform.of(0f,3.0f,2.32f,0.15708f,0.0f,0.0f));
        tail.addChild("facet60",ModelPartBuilder.create()
            .uv(0,102).cuboid(-5.0f,-9.0f,-5.0f,10,18,10,new Dilation(-2.5f,-4.5f,-2.5f)),ModelTransform.of(0f,8.2f,3.59f,0.24435f,0.0f,0.0f));
        tail.addChild("facet61",ModelPartBuilder.create()
            .uv(112,102).cuboid(-3.0f,-8.0f,-4.0f,6,16,8,new Dilation(-1.5f,-4.0f,-2.0f)),ModelTransform.of(0f,13.25f,6.64f,0.59341f,0.0f,0.0f));
        var embers=root.addChild("embers",ModelPartBuilder.create(),ModelTransform.NONE);
        embers.addChild("facet62",ModelPartBuilder.create()
            .uv(26,168).cuboid(-1.0f,-3.0f,-1.0f,2,6,2),ModelTransform.of(0f,17.58f,9.9f,0.71558f,0.0f,0.0f));
        embers.addChild("facet63",ModelPartBuilder.create()
            .uv(250,168).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(0f,19.89f,12.11f,0.92502f,0.0f,0.0f));
        embers.addChild("facet64",ModelPartBuilder.create()
            .uv(502,152).cuboid(-0.5f,-3.5f,-1.0f,1,7,2),ModelTransform.of(-2.24f,9.49f,4.88f,0.43633f,0.0f,0.0f));
        embers.addChild("facet65",ModelPartBuilder.create()
            .uv(502,152).cuboid(-0.5f,-3.5f,-1.0f,1,7,2),ModelTransform.of(2.24f,9.49f,4.88f,0.43633f,0.0f,0.0f));
        var front=root.addChild("front",ModelPartBuilder.create()
            .uv(140,102).cuboid(-4.0f,-6.5f,-5.0f,8,14,10,new Dilation(-2.0f,-3.5f,-2.5f))
            .uv(420,130).cuboid(-3.0f,-0.38f,-3.0f,6,10,6,new Dilation(-1.5f,-2.5f,-1.5f))
            .uv(402,152).cuboid(-4.0f,5.73f,-4.27f,8,2,8,new Dilation(-1.96875f,-0.5f,-2.0f))
            .uv(208,168).cuboid(-1.0f,7.0f,-3.67f,2,4,2,new Dilation(-0.5f,-0.9375f,-0.5f))
            .uv(198,152).cuboid(-3.16f,7.03f,-5.62f,4,4,10,new Dilation(-1.0f,-1.0f,-2.5f))
            .uv(198,152).cuboid(-0.84f,7.03f,-5.62f,4,4,10,new Dilation(-1.0f,-1.0f,-2.5f))
            .uv(254,168).cuboid(-3.21f,8.43f,-3.66f,4,2,2,new Dilation(-1.0f,-0.5f,-0.4375f))
            .uv(254,168).cuboid(-0.79f,8.43f,-3.66f,4,2,2,new Dilation(-1.0f,-0.5f,-0.4375f)),ModelTransform.NONE);
        front.addChild("facet66",ModelPartBuilder.create()
            .uv(444,130).cuboid(-4.0f,-3.0f,-5.0f,8,6,10,new Dilation(-2.0f,-1.5f,-2.5f)),ModelTransform.of(0f,8.73f,-0.52f,-0.08727f,0.0f,0.0f));
        front.addChild("facet67",ModelPartBuilder.create()
            .uv(366,152).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(0f,6.24f,1.59f,-0.54105f,0.0f,0.0f));
        var hind=root.addChild("hind",ModelPartBuilder.create()
            .uv(140,102).cuboid(-4.0f,-6.5f,-4.0f,8,14,10,new Dilation(-2.0f,-3.5f,-2.5f))
            .uv(420,130).cuboid(-3.0f,-0.38f,-2.0f,6,10,6,new Dilation(-1.5f,-2.5f,-1.5f))
            .uv(402,152).cuboid(-4.0f,5.73f,-3.27f,8,2,8,new Dilation(-1.96875f,-0.5f,-2.0f))
            .uv(208,168).cuboid(-1.0f,7.0f,-2.67f,2,4,2,new Dilation(-0.5f,-0.9375f,-0.5f))
            .uv(198,152).cuboid(-3.16f,7.03f,-4.62f,4,4,10,new Dilation(-1.0f,-1.0f,-2.5f))
            .uv(198,152).cuboid(-0.84f,7.03f,-4.62f,4,4,10,new Dilation(-1.0f,-1.0f,-2.5f))
            .uv(254,168).cuboid(-3.21f,8.43f,-2.66f,4,2,2,new Dilation(-1.0f,-0.5f,-0.4375f))
            .uv(254,168).cuboid(-0.79f,8.43f,-2.66f,4,2,2,new Dilation(-1.0f,-0.5f,-0.4375f)),ModelTransform.NONE);
        hind.addChild("facet68",ModelPartBuilder.create()
            .uv(444,130).cuboid(-4.0f,-3.0f,-5.0f,8,6,10,new Dilation(-2.0f,-1.5f,-2.5f)),ModelTransform.of(0f,8.73f,0.48f,-0.08727f,0.0f,0.0f));
        hind.addChild("facet69",ModelPartBuilder.create()
            .uv(366,152).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(0f,6.24f,2.59f,-0.54105f,0.0f,0.0f));
        var armor=root.addChild("armor",ModelPartBuilder.create(),ModelTransform.NONE);
        armor.addChild("facet70",ModelPartBuilder.create()
            .uv(372,64).cuboid(-3.0f,-6.0f,-9.0f,6,12,18,new Dilation(-1.5f,-3.0f,-4.5f)),ModelTransform.of(-6.44f,-4.0f,-13.58f,0.13963f,0.0f,0.0f));
        armor.addChild("facet71",ModelPartBuilder.create()
            .uv(372,64).cuboid(-3.0f,-6.0f,-9.0f,6,12,18,new Dilation(-1.5f,-3.0f,-4.5f)),ModelTransform.of(6.44f,-4.0f,-13.58f,0.13963f,0.0f,0.0f));
        armor.addChild("facet72",ModelPartBuilder.create()
            .uv(76,102).cuboid(-2.0f,-6.0f,-7.0f,4,12,14,new Dilation(-0.96875f,-3.0f,-3.5f)),ModelTransform.of(-5.5f,-4.64f,1.95f,-0.13963f,0.0f,0.0f));
        armor.addChild("facet73",ModelPartBuilder.create()
            .uv(76,102).cuboid(-2.0f,-6.0f,-7.0f,4,12,14,new Dilation(-0.96875f,-3.0f,-3.5f)),ModelTransform.of(5.5f,-4.64f,1.95f,-0.13963f,0.0f,0.0f));
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(92,130).cuboid(-9.0f,-13.62f,-9.77f,18,6,14,new Dilation(-4.5f,-1.5f,-3.5f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(240,130).cuboid(-6.0f,0.33f,-5.6f,12,6,12,new Dilation(-3.0f,-1.5f,-3.0f)),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(176,102).cuboid(-13.0f,-9.65f,-15.83f,26,4,20,new Dilation(-6.5f,-1.0f,-5.0f))
            .uv(288,130).cuboid(-8.0f,-9.65f,-13.83f,16,2,16,new Dilation(-4.0f,-0.5f,-4.0f))
            .uv(0,152).cuboid(-7.0f,-10.03f,-12.83f,14,2,14,new Dilation(-3.5f,-0.5f,-3.5f))
            .uv(216,168).cuboid(-3.0f,-10.95f,-11.83f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f))
            .uv(388,102).cuboid(-7.05f,-10.15f,-12.83f,2,8,14,new Dilation(-0.5f,-2.0f,-3.5f))
            .uv(388,102).cuboid(5.05f,-10.15f,-12.83f,2,8,14,new Dilation(-0.5f,-2.0f,-3.5f))
            .uv(56,152).cuboid(-7.4f,-11.15f,-7.83f,2,12,4,new Dilation(-0.5f,-2.96875f,-1.0f))
            .uv(56,152).cuboid(5.4f,-11.15f,-7.83f,2,12,4,new Dilation(-0.5f,-2.96875f,-1.0f))
            .uv(434,152).cuboid(-7.6f,-6.15f,-8.83f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(434,152).cuboid(5.6f,-6.15f,-8.83f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(450,152).cuboid(-7.38f,-9.93f,-3.33f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f))
            .uv(450,152).cuboid(5.38f,-9.93f,-3.33f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f)),ModelTransform.NONE);
        saddle.addChild("facet74",ModelPartBuilder.create()
            .uv(458,152).cuboid(-9.0f,-3.0f,-2.0f,18,6,4,new Dilation(-4.5f,-1.5f,-1.0f)),ModelTransform.of(0f,-8.9f,-1.83f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet75",ModelPartBuilder.create()
            .uv(34,168).cuboid(-8.0f,-2.0f,-2.0f,16,4,4,new Dilation(-3.96875f,-1.0f,-1.0f)),ModelTransform.of(0f,-9.0f,-9.83f,0.24435f,0.0f,0.0f));
        root.addChild("bridle",ModelPartBuilder.create()
            .uv(74,168).cuboid(-7.0f,-11.25f,-9.43f,14,4,4,new Dilation(-3.5f,-1.0f,-1.0f))
            .uv(110,168).cuboid(-4.64f,-10.85f,-9.44f,2,4,4,new Dilation(-0.5f,-0.96875f,-0.9375f))
            .uv(110,168).cuboid(2.64f,-10.85f,-9.44f,2,4,4,new Dilation(-0.5f,-0.96875f,-0.9375f)),ModelTransform.NONE);
        body.addChild("facet76",ModelPartBuilder.create()
            .uv(76,64).cuboid(-4.0f,-10.0f,-9.0f,8,20,18,new Dilation(-2.0f,-5.0f,-4.5f)),ModelTransform.of(-4.96f,-0.72f,-12.42f,-0.24435f,0.0f,-0.19199f));
        body.addChild("facet77",ModelPartBuilder.create()
            .uv(76,64).cuboid(-4.0f,-10.0f,-9.0f,8,20,18,new Dilation(-2.0f,-5.0f,-4.5f)),ModelTransform.of(4.96f,-0.72f,-12.42f,-0.24435f,0.0f,0.19199f));
        body.addChild("facet78",ModelPartBuilder.create()
            .uv(160,64).cuboid(-3.0f,-10.0f,-6.0f,6,20,12,new Dilation(-1.5f,-5.0f,-3.0f)),ModelTransform.of(-4.62f,-2.17f,2.32f,0.36652f,0.0f,0.12217f));
        body.addChild("facet79",ModelPartBuilder.create()
            .uv(160,64).cuboid(-3.0f,-10.0f,-6.0f,6,20,12,new Dilation(-1.5f,-5.0f,-3.0f)),ModelTransform.of(4.62f,-2.17f,2.32f,0.36652f,0.0f,-0.12217f));
        var calfTusks=root.addChild("calfTusks",ModelPartBuilder.create(),ModelTransform.NONE);
        calfTusks.addChild("facet80",ModelPartBuilder.create()
            .uv(122,168).cuboid(-2.0f,-2.0f,-2.0f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.of(-3.88f,-4.6f,-7.28f,0.24435f,0.0f,-0.45379f));
        calfTusks.addChild("facet81",ModelPartBuilder.create()
            .uv(122,168).cuboid(-2.0f,-2.0f,-2.0f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.of(3.88f,-4.6f,-7.28f,0.24435f,0.0f,0.45379f));
        var calfMane=root.addChild("calfMane",ModelPartBuilder.create(),ModelTransform.NONE);
        calfMane.addChild("facet82",ModelPartBuilder.create()
            .uv(128,64).cuboid(-4.0f,-15.0f,-4.0f,8,30,8,new Dilation(-2.0f,-7.5f,-2.0f)),ModelTransform.of(0f,-5.33f,5.27f,-0.12217f,0.0f,0.0f));
        var calfTail=root.addChild("calfTail",ModelPartBuilder.create(),ModelTransform.NONE);
        calfTail.addChild("facet83",ModelPartBuilder.create()
            .uv(420,102).cuboid(-4.0f,-6.0f,-5.0f,8,12,10,new Dilation(-1.96875f,-3.0f,-2.5f)),ModelTransform.of(0f,3.0f,2.32f,0.15708f,0.0f,0.0f));
        calfTail.addChild("facet84",ModelPartBuilder.create()
            .uv(196,64).cuboid(-4.0f,-12.0f,-4.0f,8,24,8,new Dilation(-2.0f,-6.0f,-2.0f)),ModelTransform.of(0f,9.51f,3.6f,0.24435f,0.0f,0.0f));
        head.addChild("facet85",ModelPartBuilder.create()
            .uv(456,102).cuboid(-3.0f,-5.0f,-6.0f,6,10,12,new Dilation(-1.5f,-2.5f,-3.0f)),ModelTransform.of(-3.47f,-4.99f,-2.36f,0.20944f,0.0f,0.19199f));
        head.addChild("facet86",ModelPartBuilder.create()
            .uv(456,102).cuboid(-3.0f,-5.0f,-6.0f,6,10,12,new Dilation(-1.5f,-2.5f,-3.0f)),ModelTransform.of(3.47f,-4.99f,-2.36f,0.20944f,0.0f,-0.19199f));
        mane.addChild("facet87",ModelPartBuilder.create()
            .uv(420,64).cuboid(-3.0f,-11.0f,-4.0f,6,22,8,new Dilation(-1.5f,-5.5f,-2.0f)),ModelTransform.of(-1.72f,-6.46f,6.63f,-0.15708f,0.0f,-0.27925f));
        mane.addChild("facet88",ModelPartBuilder.create()
            .uv(420,64).cuboid(-3.0f,-11.0f,-4.0f,6,22,8,new Dilation(-1.5f,-5.5f,-2.0f)),ModelTransform.of(1.72f,-6.46f,6.63f,-0.15708f,0.0f,0.27925f));
        front.addChild("facet89",ModelPartBuilder.create()
            .uv(226,152).cuboid(-4.0f,-4.0f,-3.0f,8,8,6,new Dilation(-1.9375f,-2.0f,-1.5f)),ModelTransform.of(0f,3.59f,0.81f,0.20944f,0.0f,0.0f));
        hind.addChild("facet90",ModelPartBuilder.create()
            .uv(226,152).cuboid(-4.0f,-4.0f,-3.0f,8,8,6,new Dilation(-1.9375f,-2.0f,-1.5f)),ModelTransform.of(0f,3.59f,1.81f,0.20944f,0.0f,0.0f));
        body.addChild("facet91",ModelPartBuilder.create()
            .uv(228,64).cuboid(-3.0f,-9.0f,-7.0f,6,18,14,new Dilation(-1.5f,-4.5f,-3.5f)),ModelTransform.of(-4.66f,-2.47f,-12.75f,0.27925f,-0.13963f,-0.15708f));
        body.addChild("facet92",ModelPartBuilder.create()
            .uv(228,64).cuboid(-3.0f,-9.0f,-7.0f,6,18,14,new Dilation(-1.5f,-4.5f,-3.5f)),ModelTransform.of(4.66f,-2.47f,-12.75f,0.27925f,0.13963f,0.15708f));
        body.addChild("facet93",ModelPartBuilder.create()
            .uv(40,102).cuboid(-3.0f,-8.0f,-6.0f,6,16,12,new Dilation(-1.5f,-4.0f,-3.0f)),ModelTransform.of(-4.62f,-2.82f,1.47f,-0.22689f,-0.10472f,0.15708f));
        body.addChild("facet94",ModelPartBuilder.create()
            .uv(40,102).cuboid(-3.0f,-8.0f,-6.0f,6,16,12,new Dilation(-1.5f,-4.0f,-3.0f)),ModelTransform.of(4.62f,-2.82f,1.47f,-0.22689f,0.10472f,-0.15708f));
        body.addChild("facet95",ModelPartBuilder.create()
            .uv(156,130).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(-3.89f,1.04f,-14.43f,0.29671f,-0.17453f,0.24435f));
        body.addChild("facet96",ModelPartBuilder.create()
            .uv(156,130).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(3.89f,1.04f,-14.43f,0.29671f,0.17453f,-0.24435f));
        head.addChild("facet97",ModelPartBuilder.create()
            .uv(0,130).cuboid(-2.0f,-6.0f,-5.0f,4,12,10,new Dilation(-1.0f,-3.0f,-2.5f)),ModelTransform.of(-2.57f,-0.72f,1.72f,0.24435f,-0.10472f,0.13963f));
        head.addChild("facet98",ModelPartBuilder.create()
            .uv(0,130).cuboid(-2.0f,-6.0f,-5.0f,4,12,10,new Dilation(-1.0f,-3.0f,-2.5f)),ModelTransform.of(2.57f,-0.72f,1.72f,0.24435f,0.10472f,-0.13963f));
        head.addChild("facet99",ModelPartBuilder.create()
            .uv(254,152).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(-1.64f,-3.65f,4.78f,0.38397f,-0.13963f,-0.24435f));
        head.addChild("facet100",ModelPartBuilder.create()
            .uv(254,152).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(1.64f,-3.65f,4.78f,0.38397f,0.13963f,0.24435f));
        head.addChild("facet101",ModelPartBuilder.create()
            .uv(254,152).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(-1.64f,-0.68f,5.09f,0.38397f,-0.13963f,-0.24435f));
        head.addChild("facet102",ModelPartBuilder.create()
            .uv(254,152).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(1.64f,-0.68f,5.09f,0.38397f,0.13963f,0.24435f));
        head.addChild("facet103",ModelPartBuilder.create()
            .uv(254,152).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(-1.64f,2.29f,5.4f,0.38397f,-0.13963f,-0.24435f));
        head.addChild("facet104",ModelPartBuilder.create()
            .uv(254,152).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(1.64f,2.29f,5.4f,0.38397f,0.13963f,0.24435f));
        front.addChild("facet105",ModelPartBuilder.create()
            .uv(68,152).cuboid(-4.0f,-5.0f,-3.0f,8,10,6,new Dilation(-1.96875f,-2.5f,-1.5f)),ModelTransform.of(0f,2.13f,-1.27f,-0.15708f,0.0f,0.0f));
        hind.addChild("facet106",ModelPartBuilder.create()
            .uv(96,152).cuboid(-4.0f,-5.0f,-3.0f,8,10,6,new Dilation(-1.96875f,-2.5f,-1.5f)),ModelTransform.of(0f,2.88f,2.11f,0.24435f,0.0f,0.0f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.925f,-8.0f,-4.13f,0f,-1.5708f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(0,168).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(138,168).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.77f,-2.57f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(152,168).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.77f,-2.57f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2.0f; socket.yScale=1.5f; socket.zScale=0.18f;
        return model;
    }
}
