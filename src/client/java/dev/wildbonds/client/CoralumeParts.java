package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class CoralumeParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-9.0f,-10.5f,-7.75f,18,14,28,new Dilation(-4.5f,-3.5f,-7.0f))
            .uv(392,0).cuboid(-8.0f,-3.5f,-6.55f,16,6,24,new Dilation(-4.0f,-1.5f,-6.0f))
            .uv(284,0).cuboid(-14.0f,-9.0f,-7.0f,28,8,26,new Dilation(-7.0f,-1.96875f,-6.5f))
            .uv(168,42).cuboid(-15.0f,-6.2f,-5.0f,30,4,22,new Dilation(-7.5f,-1.0f,-5.5f))
            .uv(92,0).cuboid(-12.0f,-11.4f,-8.75f,24,10,30,new Dilation(-6.0f,-2.5f,-7.5f))
            .uv(200,0).cuboid(-7.0f,-12.15f,-7.85f,14,8,28,new Dilation(-3.5f,-2.0f,-7.0f))
            .uv(320,94).cuboid(-5.0f,-11.85f,-2.5f,10,4,8,new Dilation(-2.5f,-1.0f,-2.0f))
            .uv(320,94).cuboid(-5.0f,-11.85f,2.1f,10,4,8,new Dilation(-2.5f,-1.0f,-2.0f))
            .uv(320,94).cuboid(-5.0f,-11.85f,6.7f,10,4,8,new Dilation(-2.5f,-1.0f,-2.0f)),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(272,72).cuboid(-4.0f,-4.0f,-4.0f,8,8,8,new Dilation(-2.0f,-2.0f,-1.96875f)),ModelTransform.of(-4.75f,-7.74f,1.5f,0.0f,0.0f,-0.36652f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(272,72).cuboid(-4.0f,-4.0f,-4.0f,8,8,8,new Dilation(-2.0f,-2.0f,-1.96875f)),ModelTransform.of(4.75f,-7.74f,1.5f,0.0f,0.0f,0.36652f));
        body.addChild("facet2",ModelPartBuilder.create()
            .uv(356,94).cuboid(-2.0f,-2.0f,-4.0f,4,4,8,new Dilation(-1.0f,-1.0f,-1.9375f)),ModelTransform.of(-6.8f,-5.9f,1.5f,0.0f,0.0f,-0.2618f));
        body.addChild("facet3",ModelPartBuilder.create()
            .uv(356,94).cuboid(-2.0f,-2.0f,-4.0f,4,4,8,new Dilation(-1.0f,-1.0f,-1.9375f)),ModelTransform.of(6.8f,-5.9f,1.5f,0.0f,0.0f,0.2618f));
        root.addChild("stars",ModelPartBuilder.create()
            .uv(48,122).cuboid(-8.22f,-6.28f,0.5f,1,1,2)
            .uv(48,122).cuboid(7.22f,-6.28f,0.5f,1,1,2)
            .uv(48,122).cuboid(-8.22f,-6.28f,5.1f,1,1,2)
            .uv(48,122).cuboid(7.22f,-6.28f,5.1f,1,1,2)
            .uv(48,122).cuboid(-8.22f,-6.28f,9.7f,1,1,2)
            .uv(48,122).cuboid(7.22f,-6.28f,9.7f,1,1,2)
            .uv(54,122).cuboid(-6.6f,-16.48f,11.12f,1,1,1)
            .uv(54,122).cuboid(5.6f,-16.48f,11.12f,1,1,1)
            .uv(54,122).cuboid(-8.72f,-15.67f,10.26f,1,1,1)
            .uv(54,122).cuboid(7.72f,-15.67f,10.26f,1,1,1)
            .uv(54,122).cuboid(-6.46f,-12.53f,8.6f,1,1,1)
            .uv(54,122).cuboid(-8.0f,-11.61f,6.12f,1,1,1)
            .uv(54,122).cuboid(-9.54f,-10.69f,3.64f,1,1,1)
            .uv(54,122).cuboid(5.46f,-14.37f,8.6f,1,1,1)
            .uv(54,122).cuboid(7.0f,-13.45f,6.12f,1,1,1)
            .uv(54,122).cuboid(8.54f,-12.53f,3.64f,1,1,1),ModelTransform.NONE);
        body.addChild("facet4",ModelPartBuilder.create()
            .uv(272,72).cuboid(-4.0f,-4.0f,-4.0f,8,8,8,new Dilation(-2.0f,-2.0f,-2.0f)),ModelTransform.of(-4.75f,-7.74f,6.1f,0.0f,0.0f,-0.36652f));
        body.addChild("facet5",ModelPartBuilder.create()
            .uv(272,72).cuboid(-4.0f,-4.0f,-4.0f,8,8,8,new Dilation(-2.0f,-2.0f,-2.0f)),ModelTransform.of(4.75f,-7.74f,6.1f,0.0f,0.0f,0.36652f));
        body.addChild("facet6",ModelPartBuilder.create()
            .uv(356,94).cuboid(-2.0f,-2.0f,-4.0f,4,4,8,new Dilation(-1.0f,-1.0f,-1.96875f)),ModelTransform.of(-6.8f,-5.9f,6.1f,0.0f,0.0f,-0.2618f));
        body.addChild("facet7",ModelPartBuilder.create()
            .uv(356,94).cuboid(-2.0f,-2.0f,-4.0f,4,4,8,new Dilation(-1.0f,-1.0f,-1.96875f)),ModelTransform.of(6.8f,-5.9f,6.1f,0.0f,0.0f,0.2618f));
        body.addChild("facet8",ModelPartBuilder.create()
            .uv(272,72).cuboid(-4.0f,-4.0f,-4.0f,8,8,8,new Dilation(-2.0f,-2.0f,-2.0f)),ModelTransform.of(-4.75f,-7.74f,10.7f,0.0f,0.0f,-0.36652f));
        body.addChild("facet9",ModelPartBuilder.create()
            .uv(272,72).cuboid(-4.0f,-4.0f,-4.0f,8,8,8,new Dilation(-2.0f,-2.0f,-2.0f)),ModelTransform.of(4.75f,-7.74f,10.7f,0.0f,0.0f,0.36652f));
        body.addChild("facet10",ModelPartBuilder.create()
            .uv(356,94).cuboid(-2.0f,-2.0f,-4.0f,4,4,8,new Dilation(-1.0f,-1.0f,-1.96875f)),ModelTransform.of(-6.8f,-5.9f,10.7f,0.0f,0.0f,-0.2618f));
        body.addChild("facet11",ModelPartBuilder.create()
            .uv(356,94).cuboid(-2.0f,-2.0f,-4.0f,4,4,8,new Dilation(-1.0f,-1.0f,-1.96875f)),ModelTransform.of(6.8f,-5.9f,10.7f,0.0f,0.0f,0.2618f));
        var reef=root.addChild("reef",ModelPartBuilder.create(),ModelTransform.NONE);
        reef.addChild("facet12",ModelPartBuilder.create()
            .uv(304,72).cuboid(-2.0f,-6.0f,-2.0f,4,12,4,new Dilation(-1.0f,-3.0f,-1.0f)),ModelTransform.of(-5.3f,-10.26f,10.8f,-0.15708f,0.0f,-0.2618f));
        reef.addChild("facet13",ModelPartBuilder.create()
            .uv(304,72).cuboid(-2.0f,-6.0f,-2.0f,4,12,4,new Dilation(-1.0f,-3.0f,-1.0f)),ModelTransform.of(5.3f,-10.26f,10.8f,-0.15708f,0.0f,0.2618f));
        reef.addChild("facet14",ModelPartBuilder.create()
            .uv(470,110).cuboid(-3.0f,-1.0f,-2.0f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f)),ModelTransform.of(-6.67f,-12.2f,10.65f,0.0f,0.0f,0.34907f));
        reef.addChild("facet15",ModelPartBuilder.create()
            .uv(470,110).cuboid(-3.0f,-1.0f,-2.0f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f)),ModelTransform.of(6.67f,-12.2f,10.65f,0.0f,0.0f,-0.34907f));
        reef.addChild("facet16",ModelPartBuilder.create()
            .uv(314,110).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(-7.98f,-13.7f,10.76f,0.0f,0.0f,-0.20944f));
        reef.addChild("facet17",ModelPartBuilder.create()
            .uv(314,110).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(7.98f,-13.7f,10.76f,0.0f,0.0f,0.20944f));
        reef.addChild("facet18",ModelPartBuilder.create()
            .uv(120,110).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f)),ModelTransform.of(-5.88f,-13.98f,11.29f,-0.17453f,0.0f,0.10472f));
        reef.addChild("facet19",ModelPartBuilder.create()
            .uv(120,110).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f)),ModelTransform.of(5.88f,-13.98f,11.29f,-0.17453f,0.0f,-0.10472f));
        reef.addChild("facet20",ModelPartBuilder.create()
            .uv(322,110).cuboid(-1.0f,-1.0f,-3.0f,2,2,6,new Dilation(-0.5f,-0.5f,-1.5f)),ModelTransform.of(-5.63f,-13.5f,12.72f,0.27925f,0.0f,0.0f));
        reef.addChild("facet21",ModelPartBuilder.create()
            .uv(322,110).cuboid(-1.0f,-1.0f,-3.0f,2,2,6,new Dilation(-0.5f,-0.5f,-1.5f)),ModelTransform.of(5.63f,-13.5f,12.72f,0.27925f,0.0f,0.0f));
        reef.addChild("facet22",ModelPartBuilder.create()
            .uv(314,110).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(-5.69f,-14.5f,13.8f,-0.13963f,0.0f,0.0f));
        reef.addChild("facet23",ModelPartBuilder.create()
            .uv(314,110).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(5.69f,-14.5f,13.8f,-0.13963f,0.0f,0.0f));
        body.addChild("facet24",ModelPartBuilder.create()
            .uv(320,72).cuboid(-2.0f,-5.0f,-3.0f,4,10,6,new Dilation(-1.0f,-2.5f,-1.5f)),ModelTransform.of(0f,-6.6f,13.4f,-0.48869f,0.0f,0.0f));
        body.addChild("facet25",ModelPartBuilder.create()
            .uv(380,94).cuboid(-1.0f,-3.0f,-3.0f,2,6,6,new Dilation(-0.5f,-1.5f,-1.5f)),ModelTransform.of(0f,-9.4f,15f,-0.57596f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(60,42).cuboid(-9.0f,-7.0f,-7.18f,18,14,14,new Dilation(-4.5f,-3.5f,-3.5f))
            .uv(100,72).cuboid(-7.0f,-5.63f,-5.75f,14,6,12,new Dilation(-3.46875f,-1.5f,-3.0f))
            .uv(152,72).cuboid(-8.0f,-0.2f,-7.5f,16,6,12,new Dilation(-4.0f,-1.5f,-3.0f))
            .uv(340,72).cuboid(-5.0f,-1.6f,-10.3f,10,6,10,new Dilation(-2.5f,-1.5f,-2.5f))
            .uv(396,94).cuboid(-4.0f,2.08f,-10.71f,8,2,10,new Dilation(-1.96875f,-0.5f,-2.5f))
            .uv(432,94).cuboid(-4.0f,2.48f,-10.3f,8,2,10,new Dilation(-1.9375f,-0.5f,-2.5f))
            .uv(338,110).cuboid(-4.0f,0.0f,-9.54f,8,4,4,new Dilation(-1.90625f,-1.0f,-1.0f))
            .uv(128,110).cuboid(-5.48f,-3.42f,-5.4f,4,6,4,new Dilation(-0.9375f,-1.5f,-1.0f))
            .uv(128,110).cuboid(1.48f,-3.42f,-5.4f,4,6,4,new Dilation(-0.9375f,-1.5f,-1.0f))
            .uv(362,110).cuboid(-3.0f,-0.49f,-14.46f,6,4,4,new Dilation(-1.46875f,-1.0f,-1.0f)),ModelTransform.NONE);
        root.addChild("eyes",ModelPartBuilder.create()
            .uv(54,122).cuboid(-4.98f,-0.87f,-3.85f,1,1,1)
            .uv(54,122).cuboid(3.98f,-0.87f,-3.85f,1,1,1),ModelTransform.NONE);
        head.addChild("facet26",ModelPartBuilder.create()
            .uv(20,122).cuboid(-3.0f,-1.0f,-1.0f,6,2,2,new Dilation(-1.5f,-0.5f,-0.5f)),ModelTransform.of(-3f,-2.3f,-3.36f,0.0f,0.0f,0.2618f));
        head.addChild("facet27",ModelPartBuilder.create()
            .uv(20,122).cuboid(-3.0f,-1.0f,-1.0f,6,2,2,new Dilation(-1.5f,-0.5f,-0.5f)),ModelTransform.of(3f,-2.3f,-3.36f,0.0f,0.0f,-0.2618f));
        head.addChild("facet28",ModelPartBuilder.create()
            .uv(64,94).cuboid(-2.0f,-2.0f,-5.0f,4,4,10,new Dilation(-1.0f,-1.0f,-2.5f)),ModelTransform.of(-4.93f,-1.6f,1.5f,-0.22689f,0.31416f,0.0f));
        head.addChild("facet29",ModelPartBuilder.create()
            .uv(64,94).cuboid(-2.0f,-2.0f,-5.0f,4,4,10,new Dilation(-1.0f,-1.0f,-2.5f)),ModelTransform.of(4.93f,-1.6f,1.5f,-0.22689f,-0.31416f,0.0f));
        root.addChild("jewels",ModelPartBuilder.create()
            .uv(54,122).cuboid(-4.9f,0.1f,0.72f,1,1,1)
            .uv(54,122).cuboid(3.9f,0.1f,0.72f,1,1,1)
            .uv(54,122).cuboid(-4.82f,0.62f,-0.85f,1,1,1)
            .uv(54,122).cuboid(3.82f,0.62f,-0.85f,1,1,1),ModelTransform.NONE);
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet30",ModelPartBuilder.create()
            .uv(0,42).cuboid(-5.0f,-5.0f,-10.0f,10,10,20,new Dilation(-2.5f,-2.5f,-5.0f)),ModelTransform.of(0f,-0.2f,5f,-0.06981f,0.0f,0.0f));
        tail.addChild("facet31",ModelPartBuilder.create()
            .uv(396,42).cuboid(-4.0f,-2.0f,-9.0f,8,4,18,new Dilation(-2.0f,-1.0f,-4.5f)),ModelTransform.of(0f,1.71f,4.6f,-0.06981f,0.0f,0.0f));
        tail.addChild("facet32",ModelPartBuilder.create()
            .uv(468,94).cuboid(-4.0f,-1.0f,-5.0f,8,2,10,new Dilation(-2.0f,-0.5f,-2.5f)),ModelTransform.of(-3.35f,0.35f,4.95f,0.13963f,-0.31416f,0.0f));
        tail.addChild("facet33",ModelPartBuilder.create()
            .uv(468,94).cuboid(-4.0f,-1.0f,-5.0f,8,2,10,new Dilation(-2.0f,-0.5f,-2.5f)),ModelTransform.of(3.35f,0.35f,4.95f,0.13963f,0.31416f,0.0f));
        tail.addChild("facet34",ModelPartBuilder.create()
            .uv(382,110).cuboid(-2.0f,-1.0f,-3.0f,4,2,6,new Dilation(-1.0f,-0.5f,-1.5f)),ModelTransform.of(-4.28f,0.32f,6.75f,0.08727f,-0.20944f,0.0f));
        tail.addChild("facet35",ModelPartBuilder.create()
            .uv(382,110).cuboid(-2.0f,-1.0f,-3.0f,4,2,6,new Dilation(-1.0f,-0.5f,-1.5f)),ModelTransform.of(4.28f,0.32f,6.75f,0.08727f,0.20944f,0.0f));
        var fluke=root.addChild("fluke",ModelPartBuilder.create()
            .uv(490,110).cuboid(-5.4f,-0.58f,1.52f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f))
            .uv(490,110).cuboid(-0.6f,-0.58f,1.52f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f)),ModelTransform.NONE);
        fluke.addChild("facet36",ModelPartBuilder.create()
            .uv(0,110).cuboid(-7.0f,-2.0f,-4.0f,14,4,8,new Dilation(-3.5f,-1.0f,-2.0f)),ModelTransform.of(-3.16f,0.05f,1.6f,0.03491f,0.27925f,0.0f));
        fluke.addChild("facet37",ModelPartBuilder.create()
            .uv(0,110).cuboid(-7.0f,-2.0f,-4.0f,14,4,8,new Dilation(-3.5f,-1.0f,-2.0f)),ModelTransform.of(3.16f,0.05f,1.6f,0.03491f,-0.27925f,0.0f));
        fluke.addChild("facet38",ModelPartBuilder.create()
            .uv(144,110).cuboid(-4.0f,-1.0f,-4.0f,8,2,8,new Dilation(-2.0f,-0.5f,-2.0f)),ModelTransform.of(-5.9f,0.04f,3.16f,0.06981f,0.36652f,0.0f));
        fluke.addChild("facet39",ModelPartBuilder.create()
            .uv(144,110).cuboid(-4.0f,-1.0f,-4.0f,8,2,8,new Dilation(-2.0f,-0.5f,-2.0f)),ModelTransform.of(5.9f,0.04f,3.16f,0.06981f,-0.36652f,0.0f));
        fluke.addChild("facet40",ModelPartBuilder.create()
            .uv(382,110).cuboid(-2.0f,-1.0f,-3.0f,4,2,6,new Dilation(-1.0f,-0.5f,-1.5f)),ModelTransform.of(-7.13f,0.07f,4.57f,0.13963f,0.41888f,0.0f));
        fluke.addChild("facet41",ModelPartBuilder.create()
            .uv(382,110).cuboid(-2.0f,-1.0f,-3.0f,4,2,6,new Dilation(-1.0f,-0.5f,-1.5f)),ModelTransform.of(7.13f,0.07f,4.57f,0.13963f,-0.41888f,0.0f));
        var finR=root.addChild("finR",ModelPartBuilder.create()
            .uv(54,122).cuboid(-2.5f,-1.15f,-0.5f,1,1,1)
            .uv(54,122).cuboid(-4.5f,-1.15f,0.5f,1,1,1)
            .uv(54,122).cuboid(-6.0f,-1.15f,1.9f,1,1,1),ModelTransform.NONE);
        finR.addChild("facet42",ModelPartBuilder.create()
            .uv(92,94).cuboid(-6.0f,-2.0f,-5.0f,12,4,10,new Dilation(-3.0f,-1.0f,-2.5f)),ModelTransform.of(-2.45f,0.0f,1f,0.0f,0.27925f,0.0f));
        finR.addChild("facet43",ModelPartBuilder.create()
            .uv(136,94).cuboid(-4.0f,-2.0f,-5.0f,8,4,10,new Dilation(-2.0f,-0.9375f,-2.5f)),ModelTransform.of(-5.48f,0.01f,3f,0.0f,0.55851f,0.0f));
        finR.addChild("facet44",ModelPartBuilder.create()
            .uv(176,110).cuboid(-3.0f,-1.0f,-4.0f,6,2,8,new Dilation(-1.5f,-0.5f,-2.0f)),ModelTransform.of(-7.49f,-0.06f,5.42f,0.0f,0.55851f,0.0f));
        finR.addChild("facet45",ModelPartBuilder.create()
            .uv(44,110).cuboid(-5.0f,-1.0f,-5.0f,10,2,10,new Dilation(-2.5f,-0.5f,-2.5f)),ModelTransform.of(-3f,0.26f,2f,0.0f,0.31416f,0.0f));
        var finL=root.addChild("finL",ModelPartBuilder.create()
            .uv(54,122).cuboid(1.5f,-1.15f,-0.5f,1,1,1)
            .uv(54,122).cuboid(3.5f,-1.15f,0.5f,1,1,1)
            .uv(54,122).cuboid(5.0f,-1.15f,1.9f,1,1,1),ModelTransform.NONE);
        finL.addChild("facet46",ModelPartBuilder.create()
            .uv(92,94).cuboid(-6.0f,-2.0f,-5.0f,12,4,10,new Dilation(-3.0f,-1.0f,-2.5f)),ModelTransform.of(2.45f,0.0f,1f,0.0f,-0.27925f,0.0f));
        finL.addChild("facet47",ModelPartBuilder.create()
            .uv(136,94).cuboid(-4.0f,-2.0f,-5.0f,8,4,10,new Dilation(-2.0f,-0.9375f,-2.5f)),ModelTransform.of(5.48f,0.01f,3f,0.0f,-0.55851f,0.0f));
        finL.addChild("facet48",ModelPartBuilder.create()
            .uv(176,110).cuboid(-3.0f,-1.0f,-4.0f,6,2,8,new Dilation(-1.5f,-0.5f,-2.0f)),ModelTransform.of(7.49f,-0.06f,5.42f,0.0f,-0.55851f,0.0f));
        finL.addChild("facet49",ModelPartBuilder.create()
            .uv(44,110).cuboid(-5.0f,-1.0f,-5.0f,10,2,10,new Dilation(-2.5f,-0.5f,-2.5f)),ModelTransform.of(3f,0.26f,2f,0.0f,-0.31416f,0.0f));
        var armor=root.addChild("armor",ModelPartBuilder.create(),ModelTransform.NONE);
        armor.addChild("facet50",ModelPartBuilder.create()
            .uv(124,42).cuboid(-2.0f,-5.0f,-9.0f,4,10,18,new Dilation(-1.0f,-2.5f,-4.46875f)),ModelTransform.of(-6.86f,-6.7f,5f,0.0f,0.0f,-0.20944f));
        armor.addChild("facet51",ModelPartBuilder.create()
            .uv(124,42).cuboid(-2.0f,-5.0f,-9.0f,4,10,18,new Dilation(-1.0f,-2.5f,-4.46875f)),ModelTransform.of(6.86f,-6.7f,5f,0.0f,0.0f,0.20944f));
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(172,94).cuboid(-7.0f,-5.93f,-5.9f,14,4,10,new Dilation(-3.4375f,-1.0f,-2.5f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(380,72).cuboid(-6.0f,-5.37f,1.0f,12,8,8,new Dilation(-3.0f,-2.0f,-2.0f)),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(316,42).cuboid(-10.0f,-12.74f,-4.44f,20,4,20,new Dilation(-5.0f,-1.0f,-5.0f))
            .uv(208,72).cuboid(-8.0f,-12.74f,-2.44f,16,2,16,new Dilation(-4.0f,-0.5f,-4.0f))
            .uv(420,72).cuboid(-7.0f,-13.12f,-1.44f,14,2,14,new Dilation(-3.5f,-0.5f,-3.5f))
            .uv(0,122).cuboid(-3.0f,-14.04f,-0.44f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f))
            .uv(448,42).cuboid(-5.55f,-13.24f,-1.44f,2,8,14,new Dilation(-0.5f,-2.0f,-3.5f))
            .uv(448,42).cuboid(3.55f,-13.24f,-1.44f,2,8,14,new Dilation(-0.5f,-2.0f,-3.5f))
            .uv(476,72).cuboid(-5.9f,-14.24f,3.56f,2,12,4,new Dilation(-0.5f,-2.96875f,-1.0f))
            .uv(476,72).cuboid(3.9f,-14.24f,3.56f,2,12,4,new Dilation(-0.5f,-2.96875f,-1.0f))
            .uv(204,110).cuboid(-6.1f,-9.24f,2.56f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(204,110).cuboid(4.1f,-9.24f,2.56f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(220,110).cuboid(-5.88f,-13.02f,8.06f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f))
            .uv(220,110).cuboid(3.88f,-13.02f,8.06f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f)),ModelTransform.NONE);
        saddle.addChild("facet52",ModelPartBuilder.create()
            .uv(228,110).cuboid(-9.0f,-3.0f,-2.0f,18,6,4,new Dilation(-4.5f,-1.5f,-1.0f)),ModelTransform.of(0f,-11.99f,9.56f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet53",ModelPartBuilder.create()
            .uv(402,110).cuboid(-8.0f,-2.0f,-2.0f,16,4,4,new Dilation(-3.96875f,-1.0f,-1.0f)),ModelTransform.of(0f,-12.09f,1.56f,0.24435f,0.0f,0.0f));
        head.addChild("facet54",ModelPartBuilder.create()
            .uv(48,72).cuboid(-7.0f,-4.0f,-6.0f,14,8,12,new Dilation(-3.5f,-2.0f,-3.0f)),ModelTransform.of(0f,-2.66f,-1.25f,0.13963f,0.0f,0.0f));
        head.addChild("facet55",ModelPartBuilder.create()
            .uv(0,94).cuboid(-4.0f,-2.0f,-6.0f,8,4,12,new Dilation(-2.0f,-1.0f,-3.0f)),ModelTransform.of(0f,1.74f,-9.55f,-0.03491f,0.0f,0.0f));
        head.addChild("facet56",ModelPartBuilder.create()
            .uv(220,94).cuboid(-3.0f,-1.0f,-6.0f,6,2,12,new Dilation(-1.5f,-0.5f,-3.0f)),ModelTransform.of(0f,2.93f,-9.94f,-0.03491f,0.0f,0.0f));
        head.addChild("facet57",ModelPartBuilder.create()
            .uv(256,94).cuboid(-4.0f,-1.0f,-6.0f,8,2,12,new Dilation(-2.0f,-0.5f,-3.0f)),ModelTransform.of(0f,3.32f,-9.36f,-0.03491f,0.0f,0.0f));
        reef.addChild("facet58",ModelPartBuilder.create()
            .uv(84,110).cuboid(-3.0f,-3.0f,-3.0f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.of(-4.34f,-7.78f,9.1f,0.27925f,0.0f,-0.38397f));
        reef.addChild("facet59",ModelPartBuilder.create()
            .uv(108,110).cuboid(-1.0f,-4.0f,-2.0f,2,8,4,new Dilation(-0.5f,-2.0f,-1.0f)),ModelTransform.of(-4.34f,-9.6f,9.1f,0.15708f,0.0f,-0.40143f));
        reef.addChild("facet60",ModelPartBuilder.create()
            .uv(36,122).cuboid(-2.0f,-1.0f,-1.0f,4,2,2,new Dilation(-1.0f,-0.5f,-0.5f)),ModelTransform.of(-5.27f,-11.45f,9.1f,0.0f,0.0f,-0.33161f));
        reef.addChild("facet61",ModelPartBuilder.create()
            .uv(84,110).cuboid(-3.0f,-3.0f,-3.0f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.of(-5.88f,-6.86f,6.62f,0.27925f,0.0f,-0.38397f));
        reef.addChild("facet62",ModelPartBuilder.create()
            .uv(108,110).cuboid(-1.0f,-4.0f,-2.0f,2,8,4,new Dilation(-0.5f,-2.0f,-1.0f)),ModelTransform.of(-5.88f,-8.68f,6.62f,0.15708f,0.0f,-0.40143f));
        reef.addChild("facet63",ModelPartBuilder.create()
            .uv(36,122).cuboid(-2.0f,-1.0f,-1.0f,4,2,2,new Dilation(-1.0f,-0.5f,-0.5f)),ModelTransform.of(-6.81f,-10.53f,6.62f,0.0f,0.0f,-0.33161f));
        reef.addChild("facet64",ModelPartBuilder.create()
            .uv(84,110).cuboid(-3.0f,-3.0f,-3.0f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.of(-7.42f,-5.94f,4.14f,0.27925f,0.0f,-0.38397f));
        reef.addChild("facet65",ModelPartBuilder.create()
            .uv(108,110).cuboid(-1.0f,-4.0f,-2.0f,2,8,4,new Dilation(-0.5f,-2.0f,-1.0f)),ModelTransform.of(-7.42f,-7.76f,4.14f,0.15708f,0.0f,-0.40143f));
        reef.addChild("facet66",ModelPartBuilder.create()
            .uv(36,122).cuboid(-2.0f,-1.0f,-1.0f,4,2,2,new Dilation(-1.0f,-0.5f,-0.5f)),ModelTransform.of(-8.35f,-9.61f,4.14f,0.0f,0.0f,-0.33161f));
        reef.addChild("facet67",ModelPartBuilder.create()
            .uv(84,110).cuboid(-3.0f,-3.0f,-3.0f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.of(4.34f,-9.62f,9.1f,0.27925f,0.0f,0.38397f));
        reef.addChild("facet68",ModelPartBuilder.create()
            .uv(108,110).cuboid(-1.0f,-4.0f,-2.0f,2,8,4,new Dilation(-0.5f,-2.0f,-1.0f)),ModelTransform.of(4.34f,-11.44f,9.1f,0.15708f,0.0f,0.40143f));
        reef.addChild("facet69",ModelPartBuilder.create()
            .uv(36,122).cuboid(-2.0f,-1.0f,-1.0f,4,2,2,new Dilation(-1.0f,-0.5f,-0.5f)),ModelTransform.of(5.27f,-13.29f,9.1f,0.0f,0.0f,0.33161f));
        reef.addChild("facet70",ModelPartBuilder.create()
            .uv(84,110).cuboid(-3.0f,-3.0f,-3.0f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.of(5.88f,-8.7f,6.62f,0.27925f,0.0f,0.38397f));
        reef.addChild("facet71",ModelPartBuilder.create()
            .uv(108,110).cuboid(-1.0f,-4.0f,-2.0f,2,8,4,new Dilation(-0.5f,-2.0f,-1.0f)),ModelTransform.of(5.88f,-10.52f,6.62f,0.15708f,0.0f,0.40143f));
        reef.addChild("facet72",ModelPartBuilder.create()
            .uv(36,122).cuboid(-2.0f,-1.0f,-1.0f,4,2,2,new Dilation(-1.0f,-0.5f,-0.5f)),ModelTransform.of(6.81f,-12.37f,6.62f,0.0f,0.0f,0.33161f));
        reef.addChild("facet73",ModelPartBuilder.create()
            .uv(84,110).cuboid(-3.0f,-3.0f,-3.0f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.of(7.42f,-7.78f,4.14f,0.27925f,0.0f,0.38397f));
        reef.addChild("facet74",ModelPartBuilder.create()
            .uv(108,110).cuboid(-1.0f,-4.0f,-2.0f,2,8,4,new Dilation(-0.5f,-2.0f,-1.0f)),ModelTransform.of(7.42f,-9.6f,4.14f,0.15708f,0.0f,0.40143f));
        reef.addChild("facet75",ModelPartBuilder.create()
            .uv(36,122).cuboid(-2.0f,-1.0f,-1.0f,4,2,2,new Dilation(-1.0f,-0.5f,-0.5f)),ModelTransform.of(8.35f,-11.45f,4.14f,0.0f,0.0f,0.33161f));
        fluke.addChild("facet76",ModelPartBuilder.create()
            .uv(272,110).cuboid(-2.0f,-1.0f,-4.0f,4,2,8,new Dilation(-1.0f,-0.5f,-2.0f)),ModelTransform.of(-8.6f,0.27f,5.31f,0.06981f,0.40143f,0.0f));
        fluke.addChild("facet77",ModelPartBuilder.create()
            .uv(272,110).cuboid(-2.0f,-1.0f,-4.0f,4,2,8,new Dilation(-1.0f,-0.5f,-2.0f)),ModelTransform.of(8.6f,0.27f,5.31f,0.06981f,-0.40143f,0.0f));
        head.addChild("facet78",ModelPartBuilder.create()
            .uv(40,94).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(-4.17f,0.82f,1.27f,0.20944f,-0.20944f,0.24435f));
        head.addChild("facet79",ModelPartBuilder.create()
            .uv(40,94).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(4.17f,0.82f,1.27f,0.20944f,0.20944f,-0.24435f));
        body.addChild("facet80",ModelPartBuilder.create()
            .uv(272,42).cuboid(-3.0f,-5.0f,-8.0f,6,10,16,new Dilation(-1.5f,-2.5f,-4.0f)),ModelTransform.of(-5.6f,-2.94f,3.57f,0.15708f,-0.19199f,0.24435f));
        body.addChild("facet81",ModelPartBuilder.create()
            .uv(272,42).cuboid(-3.0f,-5.0f,-8.0f,6,10,16,new Dilation(-1.5f,-2.5f,-4.0f)),ModelTransform.of(5.6f,-2.94f,3.57f,0.15708f,0.19199f,-0.24435f));
        body.addChild("facet82",ModelPartBuilder.create()
            .uv(296,94).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(-6.2f,-4.79f,4.5f,0.17453f,-0.22689f,0.36652f));
        body.addChild("facet83",ModelPartBuilder.create()
            .uv(296,94).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(6.2f,-4.79f,4.5f,0.17453f,0.22689f,-0.36652f));
        body.addChild("facet84",ModelPartBuilder.create()
            .uv(296,94).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(-6.01f,-4.31f,7.74f,0.17453f,-0.22689f,0.36652f));
        body.addChild("facet85",ModelPartBuilder.create()
            .uv(296,94).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(6.01f,-4.31f,7.74f,0.17453f,0.22689f,-0.36652f));
        body.addChild("facet86",ModelPartBuilder.create()
            .uv(296,94).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(-5.82f,-3.83f,10.98f,0.17453f,-0.22689f,0.36652f));
        body.addChild("facet87",ModelPartBuilder.create()
            .uv(296,94).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(5.82f,-3.83f,10.98f,0.17453f,0.22689f,-0.36652f));
        body.addChild("facet88",ModelPartBuilder.create()
            .uv(0,72).cuboid(-3.0f,-2.0f,-9.0f,6,4,18,new Dilation(-1.5f,-1.0f,-4.5f)),ModelTransform.of(-4.0052f,-1.51f,6.11f,0.12217f,-0.15708f,-0.24435f));
        body.addChild("facet89",ModelPartBuilder.create()
            .uv(0,72).cuboid(-3.0f,-2.0f,-9.0f,6,4,18,new Dilation(-1.5f,-1.0f,-4.5f)),ModelTransform.of(4.0052f,-1.51f,6.11f,0.12217f,0.15708f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.47f,-0.16f,-4.16f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(296,110).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(442,110).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.77f,-2.57f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(456,110).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.77f,-2.57f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=1f; socket.yScale=2f; socket.zScale=1f;
        return model;
    }
}
