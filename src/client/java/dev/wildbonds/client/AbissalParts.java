package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class AbissalParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-10.0f,-11.8f,-9.4f,20,16,30,new Dilation(-5.0f,-4.0f,-7.5f))
            .uv(100,0).cuboid(-8.0f,-3.5f,-9.0f,16,6,28,new Dilation(-4.0f,-1.5f,-7.0f))
            .uv(320,0).cuboid(-8.0f,-10.5f,-8.0f,16,6,24,new Dilation(-4.0f,-1.5f,-6.0f))
            .uv(188,0).cuboid(-6.4f,-8.7f,-7.2f,4,8,24,new Dilation(-1.0f,-2.0f,-6.0f))
            .uv(188,0).cuboid(2.4f,-8.7f,-7.2f,4,8,24,new Dilation(-1.0f,-2.0f,-6.0f)),ModelTransform.NONE);
        var stars=root.addChild("stars",ModelPartBuilder.create()
            .uv(488,72).cuboid(-5.65f,-4.6f,-0.7f,1,1,11)
            .uv(488,72).cuboid(4.65f,-4.6f,-0.7f,1,1,11),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(402,90).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(-5.08f,-5.1f,0f,-0.50615f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(402,90).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(5.08f,-5.1f,0f,-0.50615f,0.0f,0.0f));
        body.addChild("facet2",ModelPartBuilder.create()
            .uv(402,90).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(-5.08f,-5.1f,2.25f,-0.50615f,0.0f,0.0f));
        body.addChild("facet3",ModelPartBuilder.create()
            .uv(402,90).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(5.08f,-5.1f,2.25f,-0.50615f,0.0f,0.0f));
        body.addChild("facet4",ModelPartBuilder.create()
            .uv(402,90).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(-5.08f,-5.1f,4.5f,-0.50615f,0.0f,0.0f));
        body.addChild("facet5",ModelPartBuilder.create()
            .uv(402,90).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(5.08f,-5.1f,4.5f,-0.50615f,0.0f,0.0f));
        body.addChild("facet6",ModelPartBuilder.create()
            .uv(44,46).cuboid(-2.0f,-7.0f,-5.0f,4,14,10,new Dilation(-1.0f,-3.5f,-2.5f)),ModelTransform.of(0f,-6.7f,13f,-0.47124f,0.0f,0.0f));
        body.addChild("facet7",ModelPartBuilder.create()
            .uv(384,46).cuboid(-2.0f,-6.0f,-3.0f,4,12,6,new Dilation(-0.96875f,-3.0f,-1.5f)),ModelTransform.of(0f,-10.55f,15.48f,-0.61087f,0.0f,0.0f));
        stars.addChild("facet8",ModelPartBuilder.create()
            .uv(486,90).cuboid(-0.5f,-2.0f,-1.0f,1,4,2),ModelTransform.of(0f,-13.3f,17.91f,-0.66323f,0.0f,0.0f));
        root.addChild("tail",ModelPartBuilder.create()
            .uv(400,0).cuboid(-6.0f,-6.55f,-5.1f,12,12,18,new Dilation(-3.0f,-3.0f,-4.5f))
            .uv(284,46).cuboid(-4.0f,-4.8f,2.7f,8,8,12,new Dilation(-2.0f,-2.0f,-3.0f))
            .uv(404,46).cuboid(-3.81f,-1.63f,-4.16f,2,2,16,new Dilation(-0.5f,-0.5f,-4.0f))
            .uv(404,46).cuboid(1.81f,-1.63f,-4.16f,2,2,16,new Dilation(-0.5f,-0.5f,-4.0f)),ModelTransform.NONE);
        var fluke=root.addChild("fluke",ModelPartBuilder.create(),ModelTransform.NONE);
        fluke.addChild("facet9",ModelPartBuilder.create()
            .uv(0,90).cuboid(-9.0f,-2.0f,-4.0f,18,4,8,new Dilation(-4.5f,-1.0f,-2.0f)),ModelTransform.of(-3.67f,-0.57f,2.53f,0.0f,0.45379f,0.0f));
        fluke.addChild("facet10",ModelPartBuilder.create()
            .uv(0,90).cuboid(-9.0f,-2.0f,-4.0f,18,4,8,new Dilation(-4.5f,-0.96875f,-2.0f)),ModelTransform.of(3.67f,-0.57f,2.53f,0.0f,-0.45379f,0.0f));
        fluke.addChild("facet11",ModelPartBuilder.create()
            .uv(176,90).cuboid(-5.0f,-2.0f,-3.0f,10,4,6,new Dilation(-2.5f,-1.0f,-1.5f)),ModelTransform.of(-7.64f,-0.35f,5.25f,0.0f,0.71558f,0.0f));
        fluke.addChild("facet12",ModelPartBuilder.create()
            .uv(176,90).cuboid(-5.0f,-2.0f,-3.0f,10,4,6,new Dilation(-2.5f,-1.0f,-1.5f)),ModelTransform.of(7.64f,-0.35f,5.25f,0.0f,-0.71558f,0.0f));
        fluke.addChild("facet13",ModelPartBuilder.create()
            .uv(492,90).cuboid(-3.0f,-1.0f,-2.0f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f)),ModelTransform.of(-9.84f,-0.64f,7.35f,0.0f,0.7854f,0.0f));
        fluke.addChild("facet14",ModelPartBuilder.create()
            .uv(492,90).cuboid(-3.0f,-1.0f,-2.0f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f)),ModelTransform.of(9.84f,-0.64f,7.35f,0.0f,-0.7854f,0.0f));
        var finL=root.addChild("finL",ModelPartBuilder.create(),ModelTransform.NONE);
        finL.addChild("facet15",ModelPartBuilder.create()
            .uv(208,90).cuboid(-6.0f,-3.0f,-2.0f,12,6,4,new Dilation(-3.0f,-1.5f,-1.0f)),ModelTransform.of(2.7f,0.02f,0f,0.0f,0.13963f,-0.20944f));
        finL.addChild("facet16",ModelPartBuilder.create()
            .uv(52,90).cuboid(-3.0f,-3.0f,-3.0f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.of(5.68f,-0.9f,0.14f,0.0f,-0.34907f,0.0f));
        finL.addChild("facet17",ModelPartBuilder.create()
            .uv(240,90).cuboid(-8.0f,-2.0f,-3.0f,16,4,6,new Dilation(-4.0f,-1.0f,-1.5f)),ModelTransform.of(8.68f,0.02f,2.34f,0.0f,-0.57596f,0.20944f));
        finL.addChild("facet18",ModelPartBuilder.create()
            .uv(0,102).cuboid(-5.0f,-1.0f,-2.0f,10,2,4,new Dilation(-2.5f,-0.5f,-1.0f)),ModelTransform.of(12.37f,0.81f,5.68f,0.0f,-0.94248f,0.13963f));
        finL.addChild("facet19",ModelPartBuilder.create()
            .uv(68,102).cuboid(-3.0f,-1.0f,-1.0f,6,2,2,new Dilation(-1.5f,-0.5f,-0.5f)),ModelTransform.of(14.04f,1.18f,8.19f,0.0f,-1.13446f,0.0f));
        finL.addChild("facet20",ModelPartBuilder.create()
            .uv(92,102).cuboid(-1.0f,-0.5f,-1.0f,2,1,2),ModelTransform.of(5.77f,-2.36f,0.11f,0.0f,-0.34907f,0.0f));
        var finR=root.addChild("finR",ModelPartBuilder.create(),ModelTransform.NONE);
        finR.addChild("facet21",ModelPartBuilder.create()
            .uv(208,90).cuboid(-6.0f,-3.0f,-2.0f,12,6,4,new Dilation(-3.0f,-1.5f,-1.0f)),ModelTransform.of(-2.7f,0.02f,0f,0.0f,-0.13963f,0.20944f));
        finR.addChild("facet22",ModelPartBuilder.create()
            .uv(52,90).cuboid(-3.0f,-3.0f,-3.0f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.of(-5.68f,-0.9f,0.14f,0.0f,0.34907f,0.0f));
        finR.addChild("facet23",ModelPartBuilder.create()
            .uv(240,90).cuboid(-8.0f,-2.0f,-3.0f,16,4,6,new Dilation(-4.0f,-1.0f,-1.5f)),ModelTransform.of(-8.68f,0.02f,2.34f,0.0f,0.57596f,-0.20944f));
        finR.addChild("facet24",ModelPartBuilder.create()
            .uv(0,102).cuboid(-5.0f,-1.0f,-2.0f,10,2,4,new Dilation(-2.5f,-0.5f,-1.0f)),ModelTransform.of(-12.37f,0.81f,5.68f,0.0f,0.94248f,-0.13963f));
        finR.addChild("facet25",ModelPartBuilder.create()
            .uv(68,102).cuboid(-3.0f,-1.0f,-1.0f,6,2,2,new Dilation(-1.5f,-0.5f,-0.5f)),ModelTransform.of(-14.04f,1.18f,8.19f,0.0f,1.13446f,0.0f));
        finR.addChild("facet26",ModelPartBuilder.create()
            .uv(92,102).cuboid(-1.0f,-0.5f,-1.0f,2,1,2),ModelTransform.of(-5.77f,-2.36f,0.11f,0.0f,0.34907f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(244,0).cuboid(-11.0f,-8.52f,-9.2f,22,16,16,new Dilation(-5.5f,-4.0f,-4.0f))
            .uv(324,46).cuboid(-8.0f,-6.8f,-8.35f,16,6,14,new Dilation(-4.0f,-1.5f,-3.5f))
            .uv(312,72).cuboid(-10.0f,-5.24f,-7.65f,20,8,6,new Dilation(-5.0f,-2.0f,-1.5f))
            .uv(96,72).cuboid(-8.0f,-0.68f,-11.18f,16,6,10,new Dilation(-4.0f,-1.5f,-2.5f)),ModelTransform.NONE);
        head.addChild("facet27",ModelPartBuilder.create()
            .uv(364,72).cuboid(-8.0f,-2.0f,-5.0f,16,4,10,new Dilation(-3.96875f,-1.0f,-2.5f)),ModelTransform.of(0f,0.22f,-6.83f,0.10472f,0.0f,0.0f));
        head.addChild("facet28",ModelPartBuilder.create()
            .uv(148,72).cuboid(-8.0f,-2.0f,-6.0f,16,4,12,new Dilation(-3.96875f,-1.0f,-3.0f)),ModelTransform.of(0f,4.54f,-6.16f,0.12217f,0.0f,0.0f));
        head.addChild("facet29",ModelPartBuilder.create()
            .uv(440,46).cuboid(-1.0f,-4.0f,-5.0f,2,8,10,new Dilation(-0.5f,-2.0f,-2.5f)),ModelTransform.of(-4.33f,3.0f,-5.96f,0.24435f,0.0f,0.0f));
        head.addChild("facet30",ModelPartBuilder.create()
            .uv(440,46).cuboid(-1.0f,-4.0f,-5.0f,2,8,10,new Dilation(-0.5f,-2.0f,-2.5f)),ModelTransform.of(4.33f,3.0f,-5.96f,0.24435f,0.0f,0.0f));
        root.addChild("eyes",ModelPartBuilder.create()
            .uv(100,102).cuboid(-4.62f,-2.53f,-6.5f,1,1,1)
            .uv(100,102).cuboid(3.62f,-2.53f,-6.5f,1,1,1)
            .uv(100,102).cuboid(-4.84f,-0.94f,-6.47f,1,1,1)
            .uv(100,102).cuboid(3.84f,-0.94f,-6.47f,1,1,1)
            .uv(100,102).cuboid(-5.83f,-1.78f,-4.76f,1,1,1)
            .uv(100,102).cuboid(4.83f,-1.78f,-4.76f,1,1,1),ModelTransform.NONE);
        head.addChild("facet31",ModelPartBuilder.create()
            .uv(28,102).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(-2.78f,1.94f,-8.82f,-0.20944f,0.0f,0.0f));
        head.addChild("facet32",ModelPartBuilder.create()
            .uv(28,102).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(2.78f,1.94f,-8.82f,-0.20944f,0.0f,0.0f));
        head.addChild("facet33",ModelPartBuilder.create()
            .uv(28,102).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(-1.48f,3.56f,-8.66f,0.22689f,0.0f,0.0f));
        head.addChild("facet34",ModelPartBuilder.create()
            .uv(28,102).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(1.48f,3.56f,-8.66f,0.22689f,0.0f,0.0f));
        head.addChild("facet35",ModelPartBuilder.create()
            .uv(284,90).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(-4.63f,0.55f,-7.24f,-0.97743f,0.0f,0.85309f));
        head.addChild("facet36",ModelPartBuilder.create()
            .uv(284,90).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(4.63f,0.55f,-7.24f,-0.97743f,0.0f,-0.85309f));
        head.addChild("facet37",ModelPartBuilder.create()
            .uv(76,90).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-4.945f,2.28f,-9.64f,-0.75965f,0.0f,-0.26087f));
        head.addChild("facet38",ModelPartBuilder.create()
            .uv(76,90).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(4.945f,2.28f,-9.64f,-0.75965f,0.0f,0.26087f));
        head.addChild("facet39",ModelPartBuilder.create()
            .uv(28,102).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(-4.055f,3.895f,-10.95f,-0.20512f,0.0f,-0.92313f));
        head.addChild("facet40",ModelPartBuilder.create()
            .uv(28,102).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(4.055f,3.895f,-10.95f,-0.20512f,0.0f,0.92313f));
        head.addChild("facet41",ModelPartBuilder.create()
            .uv(92,90).cuboid(-1.0f,-5.0f,-1.0f,2,10,2,new Dilation(-0.5f,-2.5f,-0.5f)),ModelTransform.of(-4.75f,4.9f,-4.3f,0.33015f,0.0f,0.37596f));
        head.addChild("facet42",ModelPartBuilder.create()
            .uv(92,90).cuboid(-1.0f,-5.0f,-1.0f,2,10,2,new Dilation(-0.5f,-2.5f,-0.5f)),ModelTransform.of(4.75f,4.9f,-4.3f,0.33015f,0.0f,-0.37596f));
        head.addChild("facet43",ModelPartBuilder.create()
            .uv(300,90).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f)),ModelTransform.of(-5.55f,7.6f,-1.9f,1.1302f,0.0f,0.06242f));
        head.addChild("facet44",ModelPartBuilder.create()
            .uv(300,90).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f)),ModelTransform.of(5.55f,7.6f,-1.9f,1.1302f,0.0f,-0.06242f));
        head.addChild("facet45",ModelPartBuilder.create()
            .uv(64,102).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(-5.3f,8.19f,1.74f,-1.38423f,0.0f,0.96007f));
        head.addChild("facet46",ModelPartBuilder.create()
            .uv(64,102).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(5.3f,8.19f,1.74f,-1.38423f,0.0f,-0.96007f));
        var lure=root.addChild("lure",ModelPartBuilder.create(),ModelTransform.NONE);
        lure.addChild("facet47",ModelPartBuilder.create()
            .uv(416,72).cuboid(-1.0f,-6.0f,-1.0f,2,12,2,new Dilation(-0.5f,-3.0f,-0.5f)),ModelTransform.of(0.0f,-6.55f,-1.8f,0.304f,0.0f,0.0f));
        lure.addChild("facet48",ModelPartBuilder.create()
            .uv(308,90).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.46875f,-2.0f,-0.5f)),ModelTransform.of(0.0f,-9.775f,-4.565f,1.23991f,0.0f,0.0f));
        lure.addChild("facet49",ModelPartBuilder.create()
            .uv(402,90).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(0.0f,-9.8f,-7.5f,-0.98042f,0.0f,0.0f));
        root.addChild("lureLight",ModelPartBuilder.create()
            .uv(84,102).cuboid(-1.0f,-9.66f,-9.6f,2,2,2),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(100,90).cuboid(-8.0f,-6.66f,-4.22f,16,4,8,new Dilation(-3.96875f,-1.0f,-2.0f)),ModelTransform.NONE);
        var armor=root.addChild("armor",ModelPartBuilder.create(),ModelTransform.NONE);
        armor.addChild("facet50",ModelPartBuilder.create()
            .uv(72,46).cuboid(-3.0f,-3.0f,-9.0f,6,6,18,new Dilation(-1.5f,-1.5f,-4.4375f)),ModelTransform.of(-4.22f,-6.78f,6f,0.0f,0.0f,-0.27925f));
        armor.addChild("facet51",ModelPartBuilder.create()
            .uv(72,46).cuboid(-3.0f,-3.0f,-9.0f,6,6,18,new Dilation(-1.5f,-1.5f,-4.4375f)),ModelTransform.of(4.22f,-6.78f,6f,0.0f,0.0f,0.27925f));
        root.addChild("guard",ModelPartBuilder.create()
            .uv(424,72).cuboid(-7.0f,-5.82f,2.0f,14,8,6,new Dilation(-3.5f,-2.0f,-1.5f)),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(120,46).cuboid(-11.0f,-11.26f,-4.48f,22,4,20,new Dilation(-5.5f,-1.0f,-5.0f))
            .uv(0,72).cuboid(-8.0f,-11.26f,-2.48f,16,2,16,new Dilation(-4.0f,-0.5f,-4.0f))
            .uv(204,72).cuboid(-7.0f,-11.64f,-1.48f,14,2,14,new Dilation(-3.5f,-0.5f,-3.5f))
            .uv(36,102).cuboid(-3.0f,-12.56f,-0.48f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f))
            .uv(204,46).cuboid(-6.05f,-11.76f,-1.48f,2,8,14,new Dilation(-0.4375f,-2.0f,-3.5f))
            .uv(204,46).cuboid(4.05f,-11.76f,-1.48f,2,8,14,new Dilation(-0.4375f,-2.0f,-3.5f))
            .uv(260,72).cuboid(-6.4f,-12.76f,3.52f,2,12,4,new Dilation(-0.5f,-2.96875f,-1.0f))
            .uv(260,72).cuboid(4.4f,-12.76f,3.52f,2,12,4,new Dilation(-0.5f,-2.96875f,-1.0f))
            .uv(316,90).cuboid(-6.6f,-7.76f,2.52f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(316,90).cuboid(4.6f,-7.76f,2.52f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(332,90).cuboid(-6.38f,-11.54f,8.02f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f))
            .uv(332,90).cuboid(4.38f,-11.54f,8.02f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f)),ModelTransform.NONE);
        saddle.addChild("facet52",ModelPartBuilder.create()
            .uv(340,90).cuboid(-9.0f,-3.0f,-2.0f,18,6,4,new Dilation(-4.5f,-1.5f,-1.0f)),ModelTransform.of(0f,-10.51f,9.52f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet53",ModelPartBuilder.create()
            .uv(410,90).cuboid(-8.0f,-2.0f,-2.0f,16,4,4,new Dilation(-3.96875f,-1.0f,-1.0f)),ModelTransform.of(0f,-10.61f,1.52f,0.24435f,0.0f,0.0f));
        head.addChild("facet54",ModelPartBuilder.create()
            .uv(272,72).cuboid(-2.0f,-6.0f,-2.0f,4,12,4,new Dilation(-1.0f,-3.0f,-1.0f)),ModelTransform.of(-5.78f,-0.3f,-2.22f,0.24435f,0.27925f,-0.22689f));
        head.addChild("facet55",ModelPartBuilder.create()
            .uv(272,72).cuboid(-2.0f,-6.0f,-2.0f,4,12,4,new Dilation(-1.0f,-3.0f,-1.0f)),ModelTransform.of(5.78f,-0.3f,-2.22f,0.24435f,-0.27925f,0.22689f));
        head.addChild("facet56",ModelPartBuilder.create()
            .uv(300,90).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.5f,-1.9375f,-0.4375f)),ModelTransform.of(-6.86f,-0.91f,-2.69f,0.24435f,0.27925f,-0.22689f));
        head.addChild("facet57",ModelPartBuilder.create()
            .uv(300,90).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.5f,-1.9375f,-0.4375f)),ModelTransform.of(6.86f,-0.91f,-2.69f,0.24435f,-0.27925f,0.22689f));
        head.addChild("facet58",ModelPartBuilder.create()
            .uv(272,72).cuboid(-2.0f,-6.0f,-2.0f,4,12,4,new Dilation(-1.0f,-3.0f,-1.0f)),ModelTransform.of(-5.78f,-0.07f,-0.29f,0.24435f,0.27925f,-0.22689f));
        head.addChild("facet59",ModelPartBuilder.create()
            .uv(272,72).cuboid(-2.0f,-6.0f,-2.0f,4,12,4,new Dilation(-1.0f,-3.0f,-1.0f)),ModelTransform.of(5.78f,-0.07f,-0.29f,0.24435f,-0.27925f,0.22689f));
        head.addChild("facet60",ModelPartBuilder.create()
            .uv(300,90).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.5f,-1.9375f,-0.4375f)),ModelTransform.of(-6.86f,-0.68f,-0.76f,0.24435f,0.27925f,-0.22689f));
        head.addChild("facet61",ModelPartBuilder.create()
            .uv(300,90).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.5f,-1.9375f,-0.4375f)),ModelTransform.of(6.86f,-0.68f,-0.76f,0.24435f,-0.27925f,0.22689f));
        head.addChild("facet62",ModelPartBuilder.create()
            .uv(272,72).cuboid(-2.0f,-6.0f,-2.0f,4,12,4,new Dilation(-1.0f,-3.0f,-1.0f)),ModelTransform.of(-5.78f,0.16f,1.64f,0.24435f,0.27925f,-0.22689f));
        head.addChild("facet63",ModelPartBuilder.create()
            .uv(272,72).cuboid(-2.0f,-6.0f,-2.0f,4,12,4,new Dilation(-1.0f,-3.0f,-1.0f)),ModelTransform.of(5.78f,0.16f,1.64f,0.24435f,-0.27925f,0.22689f));
        head.addChild("facet64",ModelPartBuilder.create()
            .uv(300,90).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.5f,-1.9375f,-0.4375f)),ModelTransform.of(-6.86f,-0.45f,1.17f,0.24435f,0.27925f,-0.22689f));
        head.addChild("facet65",ModelPartBuilder.create()
            .uv(300,90).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.5f,-1.9375f,-0.4375f)),ModelTransform.of(6.86f,-0.45f,1.17f,0.24435f,-0.27925f,0.22689f));
        head.addChild("facet66",ModelPartBuilder.create()
            .uv(450,90).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(-3.69f,2.67f,-8.35f,-0.10472f,0.0f,-0.20944f));
        head.addChild("facet67",ModelPartBuilder.create()
            .uv(450,90).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(3.69f,2.67f,-8.35f,-0.10472f,0.0f,0.20944f));
        head.addChild("facet68",ModelPartBuilder.create()
            .uv(64,72).cuboid(-2.0f,-3.0f,-6.0f,4,6,12,new Dilation(-1.0f,-1.5f,-3.0f)),ModelTransform.of(-4.51f,-4.24f,0.73f,-0.50615f,0.40143f,-0.2618f));
        head.addChild("facet69",ModelPartBuilder.create()
            .uv(64,72).cuboid(-2.0f,-3.0f,-6.0f,4,6,12,new Dilation(-1.0f,-1.5f,-3.0f)),ModelTransform.of(4.51f,-4.24f,0.73f,-0.50615f,-0.40143f,0.2618f));
        body.addChild("facet70",ModelPartBuilder.create()
            .uv(460,0).cuboid(-2.0f,-6.0f,-9.0f,4,12,18,new Dilation(-1.0f,-3.0f,-4.5f)),ModelTransform.of(-5.74f,-3.89f,8.32f,-0.17453f,0.15708f,-0.15708f));
        body.addChild("facet71",ModelPartBuilder.create()
            .uv(460,0).cuboid(-2.0f,-6.0f,-9.0f,4,12,18,new Dilation(-1.0f,-3.0f,-4.5f)),ModelTransform.of(5.74f,-3.89f,8.32f,-0.17453f,-0.15708f,0.15708f));
        fluke.addChild("facet72",ModelPartBuilder.create()
            .uv(148,90).cuboid(-2.0f,-1.0f,-5.0f,4,2,10,new Dilation(-1.0f,-0.5f,-2.5f)),ModelTransform.of(-5.12f,-0.03f,4.14f,0.13963f,0.40143f,0.0f));
        fluke.addChild("facet73",ModelPartBuilder.create()
            .uv(148,90).cuboid(-2.0f,-1.0f,-5.0f,4,2,10,new Dilation(-1.0f,-0.5f,-2.5f)),ModelTransform.of(5.12f,-0.03f,4.14f,0.13963f,-0.40143f,0.0f));
        head.addChild("facet74",ModelPartBuilder.create()
            .uv(288,72).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(-5.19f,0.82f,1.27f,0.20944f,-0.20944f,0.24435f));
        head.addChild("facet75",ModelPartBuilder.create()
            .uv(288,72).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(5.19f,0.82f,1.27f,0.20944f,0.20944f,-0.24435f));
        body.addChild("facet76",ModelPartBuilder.create()
            .uv(0,46).cuboid(-3.0f,-5.0f,-8.0f,6,10,16,new Dilation(-1.5f,-2.5f,-4.0f)),ModelTransform.of(-4.65f,-2.94f,3.57f,0.15708f,-0.19199f,0.24435f));
        body.addChild("facet77",ModelPartBuilder.create()
            .uv(0,46).cuboid(-3.0f,-5.0f,-8.0f,6,10,16,new Dilation(-1.5f,-2.5f,-4.0f)),ModelTransform.of(4.65f,-2.94f,3.57f,0.15708f,0.19199f,-0.24435f));
        body.addChild("facet78",ModelPartBuilder.create()
            .uv(464,72).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(-5.25f,-4.79f,4.5f,0.17453f,-0.22689f,0.36652f));
        body.addChild("facet79",ModelPartBuilder.create()
            .uv(464,72).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(5.25f,-4.79f,4.5f,0.17453f,0.22689f,-0.36652f));
        body.addChild("facet80",ModelPartBuilder.create()
            .uv(464,72).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(-5.06f,-4.31f,7.74f,0.17453f,-0.22689f,0.36652f));
        body.addChild("facet81",ModelPartBuilder.create()
            .uv(464,72).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(5.06f,-4.31f,7.74f,0.17453f,0.22689f,-0.36652f));
        body.addChild("facet82",ModelPartBuilder.create()
            .uv(464,72).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(-4.87f,-3.83f,10.98f,0.17453f,-0.22689f,0.36652f));
        body.addChild("facet83",ModelPartBuilder.create()
            .uv(464,72).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(4.87f,-3.83f,10.98f,0.17453f,0.22689f,-0.36652f));
        body.addChild("facet84",ModelPartBuilder.create()
            .uv(236,46).cuboid(-3.0f,-2.0f,-9.0f,6,4,18,new Dilation(-1.5f,-1.0f,-4.5f)),ModelTransform.of(-3.3592f,-1.51f,6.11f,0.12217f,-0.15708f,-0.24435f));
        body.addChild("facet85",ModelPartBuilder.create()
            .uv(236,46).cuboid(-3.0f,-2.0f,-9.0f,6,4,18,new Dilation(-1.5f,-1.0f,-4.5f)),ModelTransform.of(3.3592f,-1.51f,6.11f,0.12217f,0.15708f,0.24435f));
        body.addChild("facet86",ModelPartBuilder.create()
            .uv(56,102).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(-5.95f,-3.72f,1.16f,-0.40143f,0.0f,0.20944f));
        body.addChild("facet87",ModelPartBuilder.create()
            .uv(56,102).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(5.95f,-3.72f,1.16f,-0.40143f,0.0f,-0.20944f));
        body.addChild("facet88",ModelPartBuilder.create()
            .uv(56,102).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(-5.95f,-3.4f,2.61f,-0.40143f,0.0f,0.20944f));
        body.addChild("facet89",ModelPartBuilder.create()
            .uv(56,102).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(5.95f,-3.4f,2.61f,-0.40143f,0.0f,-0.20944f));
        body.addChild("facet90",ModelPartBuilder.create()
            .uv(56,102).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(-5.95f,-3.08f,4.06f,-0.40143f,0.0f,0.20944f));
        body.addChild("facet91",ModelPartBuilder.create()
            .uv(56,102).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(5.95f,-3.08f,4.06f,-0.40143f,0.0f,-0.20944f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(2.36f,-1.86f,-6.21f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(384,90).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(458,90).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.77f,-2.57f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(472,90).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.77f,-2.57f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2f; socket.yScale=2f; socket.zScale=1f;
        return model;
    }
}
