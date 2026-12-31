package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class MicelionParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        root.addChild("body",ModelPartBuilder.create()
            .uv(244,0).cuboid(-12.0f,-16.0f,-13.0f,24,16,26,new Dilation(-6.0f,-4.0f,-6.5f))
            .uv(156,56).cuboid(-11.0f,-15.83f,-11.4f,22,12,22,new Dilation(-5.5f,-3.0f,-5.5f))
            .uv(244,56).cuboid(-7.64f,-14.24f,-11.0f,4,12,22,new Dilation(-1.0f,-3.0f,-5.5f))
            .uv(244,56).cuboid(3.64f,-14.24f,-11.0f,4,12,22,new Dilation(-1.0f,-3.0f,-5.5f)),ModelTransform.NONE);
        var abdomen=root.addChild("abdomen",ModelPartBuilder.create()
            .uv(0,0).cuboid(-16.0f,-11.64f,-15.0f,32,24,32,new Dilation(-8.0f,-6.0f,-8.0f))
            .uv(128,0).cuboid(-14.0f,-10.17f,-14.0f,28,14,30,new Dilation(-7.0f,-3.5f,-7.5f))
            .uv(0,126).cuboid(-12.0f,-7.46f,2.0f,24,16,12,new Dilation(-6.0f,-4.0f,-3.0f)),ModelTransform.NONE);
        abdomen.addChild("facet0",ModelPartBuilder.create()
            .uv(184,126).cuboid(-2.0f,-5.0f,-8.0f,4,10,16,new Dilation(-1.0f,-2.5f,-4.0f)),ModelTransform.of(-7.44f,-0.47f,1.66f,0.15708f,0.0f,-0.15708f));
        abdomen.addChild("facet1",ModelPartBuilder.create()
            .uv(184,126).cuboid(-2.0f,-5.0f,-8.0f,4,10,16,new Dilation(-1.0f,-2.5f,-4.0f)),ModelTransform.of(7.44f,-0.47f,1.66f,0.15708f,0.0f,0.15708f));
        abdomen.addChild("facet2",ModelPartBuilder.create()
            .uv(460,154).cuboid(-1.0f,-6.0f,-2.0f,2,12,4,new Dilation(-0.5f,-3.0f,-1.0f)),ModelTransform.of(-8.22f,-0.8f,3.37f,0.48869f,0.0f,0.0f));
        abdomen.addChild("facet3",ModelPartBuilder.create()
            .uv(460,154).cuboid(-1.0f,-6.0f,-2.0f,2,12,4,new Dilation(-0.5f,-3.0f,-1.0f)),ModelTransform.of(8.22f,-0.8f,3.37f,0.48869f,0.0f,0.0f));
        var stars=root.addChild("stars",ModelPartBuilder.create()
            .uv(142,206).cuboid(-8.69f,1.2f,4.0f,1,1,1)
            .uv(142,206).cuboid(7.69f,1.2f,4.0f,1,1,1),ModelTransform.NONE);
        stars.addChild("facet4",ModelPartBuilder.create()
            .uv(124,206).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(-8.33f,-1.27f,-1.35f,0.0f,0.0f,0.15708f));
        stars.addChild("facet5",ModelPartBuilder.create()
            .uv(124,206).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(8.33f,-1.27f,-1.35f,0.0f,0.0f,-0.15708f));
        var plume=root.addChild("plume",ModelPartBuilder.create()
            .uv(136,154).cuboid(-7.0f,-11.0f,-3.68f,14,4,14,new Dilation(-3.5f,-1.0f,-3.5f))
            .uv(72,126).cuboid(-16.0f,-14.35f,-7.59f,32,4,24,new Dilation(-8.0f,-1.0f,-6.0f))
            .uv(296,56).cuboid(-18.0f,-17.17f,-9.45f,36,6,28,new Dilation(-9.0f,-1.5f,-7.0f))
            .uv(348,92).cuboid(-14.0f,-19.12f,-7.45f,28,6,24,new Dilation(-7.0f,-1.5f,-6.0f))
            .uv(32,154).cuboid(-10.0f,-20.43f,-3.45f,20,4,16,new Dilation(-5.0f,-1.0f,-4.0f))
            .uv(0,56).cuboid(-23.0f,-15.32f,-11.54f,46,4,32,new Dilation(-11.5f,-1.0f,-8.0f))
            .uv(140,92).cuboid(-22.0f,-13.37f,-10.53f,44,2,30,new Dilation(-11.0f,-0.5f,-7.5f))
            .uv(0,92).cuboid(-20.0f,-17.08f,-10.44f,40,4,30,new Dilation(-10.0f,-1.0f,-7.5f)),ModelTransform.NONE);
        plume.addChild("facet6",ModelPartBuilder.create()
            .uv(224,126).cuboid(-5.0f,-8.0f,-5.0f,10,16,10,new Dilation(-2.5f,-4.0f,-2.5f)),ModelTransform.of(0f,-9.36f,3.83f,-0.20944f,0.0f,0.0f));
        root.addChild("plumeLight",ModelPartBuilder.create()
            .uv(120,194).cuboid(-5.5f,-11.71f,-0.74f,11,1,10,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        var sprouts=root.addChild("sprouts",ModelPartBuilder.create(),ModelTransform.NONE);
        sprouts.addChild("facet7",ModelPartBuilder.create()
            .uv(192,154).cuboid(-2.0f,-7.0f,-2.0f,4,14,4,new Dilation(-1.0f,-3.5f,-1.0f)),ModelTransform.of(-7f,-6.36f,0.4f,0.0f,0.0f,-0.33161f));
        stars.addChild("facet8",ModelPartBuilder.create()
            .uv(0,206).cuboid(-2.5f,-0.5f,-2.5f,5,1,5),ModelTransform.of(-8f,-9.78f,0.4f,0.0f,0.0f,-0.2618f));
        sprouts.addChild("facet9",ModelPartBuilder.create()
            .uv(0,178).cuboid(-7.0f,-2.0f,-6.0f,14,4,12,new Dilation(-3.5f,-1.0f,-3.0f)),ModelTransform.of(-8f,-10.81f,0.4f,0.0f,0.0f,-0.2618f));
        sprouts.addChild("facet10",ModelPartBuilder.create()
            .uv(388,178).cuboid(-4.0f,-2.0f,-4.0f,8,4,8,new Dilation(-2.0f,-1.0f,-2.0f)),ModelTransform.of(-8.42f,-12.2f,0.4f,0.0f,0.0f,-0.2618f));
        sprouts.addChild("facet11",ModelPartBuilder.create()
            .uv(192,154).cuboid(-2.0f,-7.0f,-2.0f,4,14,4,new Dilation(-1.0f,-3.5f,-1.0f)),ModelTransform.of(7.33f,-4.48f,6.86f,0.0f,0.0f,0.33161f));
        stars.addChild("facet12",ModelPartBuilder.create()
            .uv(0,206).cuboid(-2.5f,-0.5f,-2.5f,5,1,5),ModelTransform.of(8.33f,-7.9f,6.86f,0.0f,0.0f,0.2618f));
        sprouts.addChild("facet13",ModelPartBuilder.create()
            .uv(0,178).cuboid(-7.0f,-2.0f,-6.0f,14,4,12,new Dilation(-3.5f,-1.0f,-3.0f)),ModelTransform.of(8.33f,-8.93f,6.86f,0.0f,0.0f,0.2618f));
        sprouts.addChild("facet14",ModelPartBuilder.create()
            .uv(388,178).cuboid(-4.0f,-2.0f,-4.0f,8,4,8,new Dilation(-2.0f,-1.0f,-2.0f)),ModelTransform.of(8.75f,-10.32f,6.86f,0.0f,0.0f,0.2618f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(344,0).cuboid(-13.0f,-10.17f,-10.44f,26,20,20,new Dilation(-6.5f,-5.0f,-5.0f))
            .uv(264,126).cuboid(-12.0f,-8.28f,-8.83f,24,16,10,new Dilation(-6.0f,-4.0f,-2.5f))
            .uv(208,154).cuboid(-4.0f,-8.09f,-8.0f,8,10,8,new Dilation(-2.0f,-2.5f,-2.0f))
            .uv(420,178).cuboid(-2.0f,-5.86f,-7.56f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f))
            .uv(436,178).cuboid(-8.72f,-5.14f,-7.89f,10,8,4,new Dilation(-2.5f,-2.0f,-1.0f))
            .uv(436,178).cuboid(-1.28f,-5.14f,-7.89f,10,8,4,new Dilation(-2.5f,-2.0f,-1.0f))
            .uv(52,178).cuboid(-8.0f,-1.23f,-10.46f,16,8,8,new Dilation(-4.0f,-2.0f,-2.0f))
            .uv(130,206).cuboid(-4.23f,1.28f,-9.41f,4,2,2,new Dilation(-1.0f,-0.5f,-0.5f))
            .uv(130,206).cuboid(0.23f,1.28f,-9.41f,4,2,2,new Dilation(-1.0f,-0.5f,-0.5f))
            .uv(344,194).cuboid(-7.0f,3.57f,-9.84f,14,2,6,new Dilation(-3.5f,-0.5f,-1.5f)),ModelTransform.NONE);
        root.addChild("eyes",ModelPartBuilder.create()
            .uv(146,206).cuboid(-5.02f,-2.73f,-7.28f,1,1,1)
            .uv(146,206).cuboid(4.02f,-2.73f,-7.28f,1,1,1)
            .uv(146,206).cuboid(-5.61f,-1.19f,-7.28f,1,1,1)
            .uv(146,206).cuboid(4.61f,-1.19f,-7.28f,1,1,1)
            .uv(146,206).cuboid(-6.62f,-1.67f,-5.31f,1,1,1)
            .uv(146,206).cuboid(5.62f,-1.67f,-5.31f,1,1,1),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet15",ModelPartBuilder.create()
            .uv(464,178).cuboid(-6.0f,-3.0f,-3.0f,12,6,6,new Dilation(-3.0f,-1.5f,-1.5f)),ModelTransform.of(-6.87f,-1.41f,0.51f,0.0f,0.19199f,0.24435f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet16",ModelPartBuilder.create()
            .uv(464,178).cuboid(-6.0f,-3.0f,-3.0f,12,6,6,new Dilation(-3.0f,-1.5f,-1.5f)),ModelTransform.of(6.87f,-1.41f,0.51f,0.0f,-0.19199f,-0.24435f));
        earR.addChild("facet17",ModelPartBuilder.create()
            .uv(384,194).cuboid(-3.0f,-2.0f,-2.0f,6,4,4,new Dilation(-1.5f,-1.0f,-1.0f)),ModelTransform.of(-7.88f,-1.42f,-0.54f,0.0f,0.19199f,0.24435f));
        earL.addChild("facet18",ModelPartBuilder.create()
            .uv(384,194).cuboid(-3.0f,-2.0f,-2.0f,6,4,4,new Dilation(-1.5f,-1.0f,-1.0f)),ModelTransform.of(7.88f,-1.42f,-0.54f,0.0f,-0.19199f,-0.24435f));
        head.addChild("facet19",ModelPartBuilder.create()
            .uv(100,178).cuboid(-3.0f,-5.0f,-3.0f,6,10,6,new Dilation(-1.5f,-2.5f,-1.5f)),ModelTransform.of(-6.49f,-4.62f,-2.0f,-0.04504f,0.0f,-1.08296f));
        head.addChild("facet20",ModelPartBuilder.create()
            .uv(100,178).cuboid(-3.0f,-5.0f,-3.0f,6,10,6,new Dilation(-1.5f,-2.5f,-1.5f)),ModelTransform.of(6.49f,-4.62f,-2.0f,-0.04504f,0.0f,1.08296f));
        head.addChild("facet21",ModelPartBuilder.create()
            .uv(0,194).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-9.04f,-7.435f,-1.67f,-0.12235f,0.0f,-0.32091f));
        head.addChild("facet22",ModelPartBuilder.create()
            .uv(0,194).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(9.04f,-7.435f,-1.67f,-0.12235f,0.0f,0.32091f));
        head.addChild("facet23",ModelPartBuilder.create()
            .uv(20,206).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(-9.355f,-9.935f,-1.25f,-0.2403f,0.0f,0.36254f));
        head.addChild("facet24",ModelPartBuilder.create()
            .uv(20,206).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(9.355f,-9.935f,-1.25f,-0.2403f,0.0f,-0.36254f));
        head.addChild("facet25",ModelPartBuilder.create()
            .uv(300,178).cuboid(-3.0f,-4.0f,-3.0f,6,8,6,new Dilation(-1.5f,-2.0f,-1.5f)),ModelTransform.of(-4.36f,3.14f,-5.23f,0.0f,0.0f,0.13963f));
        head.addChild("facet26",ModelPartBuilder.create()
            .uv(300,178).cuboid(-3.0f,-4.0f,-3.0f,6,8,6,new Dilation(-1.5f,-2.0f,-1.5f)),ModelTransform.of(4.36f,3.14f,-5.23f,0.0f,0.0f,-0.13963f));
        head.addChild("facet27",ModelPartBuilder.create()
            .uv(162,194).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(-4.48f,4.99f,-6.94f,-0.36652f,0.0f,-0.22689f));
        head.addChild("facet28",ModelPartBuilder.create()
            .uv(162,194).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(4.48f,4.99f,-6.94f,-0.36652f,0.0f,0.22689f));
        head.addChild("facet29",ModelPartBuilder.create()
            .uv(20,206).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(-3.74f,6.86f,-7.39f,0.06981f,0.0f,-0.47124f));
        head.addChild("facet30",ModelPartBuilder.create()
            .uv(20,206).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(3.74f,6.86f,-7.39f,0.06981f,0.0f,0.47124f));
        var upper=root.addChild("upper",ModelPartBuilder.create()
            .uv(16,194).cuboid(-4.0f,-3.0f,-3.0f,16,6,6,new Dilation(-4.0f,-1.5f,-1.5f))
            .uv(124,178).cuboid(-2.0f,-4.0f,-4.0f,8,8,8,new Dilation(-1.96875f,-2.0f,-2.0f))
            .uv(156,178).cuboid(4.17f,-3.96f,-4.0f,2,8,8,new Dilation(-0.5f,-2.0f,-2.0f)),ModelTransform.NONE);
        root.addChild("knee",ModelPartBuilder.create()
            .uv(240,154).cuboid(-4.0f,-4.92f,-4.0f,8,10,8,new Dilation(-2.0f,-2.5f,-2.0f))
            .uv(324,178).cuboid(-5.0f,-4.32f,-5.0f,10,4,10,new Dilation(-2.5f,-1.0f,-2.5f))
            .uv(150,206).cuboid(-1.0f,-2.56f,-3.08f,2,1,1),ModelTransform.NONE);
        var shin=root.addChild("shin",ModelPartBuilder.create()
            .uv(60,194).cuboid(-5.0f,-2.95f,-3.0f,20,6,6,new Dilation(-5.0f,-1.5f,-1.5f))
            .uv(124,178).cuboid(-1.64f,-4.02f,-4.0f,8,8,8,new Dilation(-2.0f,-2.0f,-1.96875f))
            .uv(156,178).cuboid(3.73f,-3.89f,-4.0f,2,8,8,new Dilation(-0.5f,-2.0f,-1.9375f))
            .uv(404,194).cuboid(6.0f,-2.0f,-2.0f,8,4,4,new Dilation(-2.0f,-1.0f,-1.0f)),ModelTransform.NONE);
        root.addChild("toe",ModelPartBuilder.create()
            .uv(428,194).cuboid(-1.0f,-2.0f,-2.0f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(272,154).cuboid(-10.0f,-7.55f,-6.7f,20,6,12,new Dilation(-5.0f,-1.5f,-3.0f)),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(288,92).cuboid(-10.72f,-6.7f,-10.72f,6,8,24,new Dilation(-1.5f,-2.0f,-6.0f))
            .uv(288,92).cuboid(4.72f,-6.7f,-10.72f,6,8,24,new Dilation(-1.5f,-2.0f,-6.0f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(336,154).cuboid(-6.0f,-5.14f,-6.0f,12,6,12,new Dilation(-3.0f,-1.5f,-3.0f)),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(332,126).cuboid(-13.0f,-14.36f,-10.0f,26,4,20,new Dilation(-6.5f,-0.9375f,-5.0f))
            .uv(384,154).cuboid(-8.0f,-14.36f,-8.0f,16,2,16,new Dilation(-4.0f,-0.5f,-4.0f))
            .uv(176,178).cuboid(-7.0f,-14.74f,-7.0f,14,2,14,new Dilation(-3.5f,-0.5f,-3.5f))
            .uv(28,206).cuboid(-3.0f,-15.66f,-6.0f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f))
            .uv(424,126).cuboid(-7.05f,-15.36f,-7.0f,2,10,14,new Dilation(-0.5f,-2.4375f,-3.5f))
            .uv(424,126).cuboid(5.05f,-15.36f,-7.0f,2,10,14,new Dilation(-0.5f,-2.4375f,-3.5f))
            .uv(448,154).cuboid(-7.4f,-16.36f,-2.0f,2,14,4,new Dilation(-0.5f,-3.40625f,-1.0f))
            .uv(448,154).cuboid(5.4f,-16.36f,-2.0f,2,14,4,new Dilation(-0.5f,-3.40625f,-1.0f))
            .uv(178,194).cuboid(-7.6f,-9.86f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(178,194).cuboid(5.6f,-9.86f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(112,194).cuboid(-7.38f,-15.14f,2.5f,2,10,2,new Dilation(-0.5f,-2.5f,-0.5f))
            .uv(112,194).cuboid(5.38f,-15.14f,2.5f,2,10,2,new Dilation(-0.5f,-2.5f,-0.5f)),ModelTransform.NONE);
        saddle.addChild("facet31",ModelPartBuilder.create()
            .uv(194,194).cuboid(-9.0f,-3.0f,-2.0f,18,6,4,new Dilation(-4.5f,-1.5f,-1.0f)),ModelTransform.of(0f,-13.61f,4f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet32",ModelPartBuilder.create()
            .uv(444,194).cuboid(-8.0f,-2.0f,-2.0f,16,4,4,new Dilation(-3.96875f,-1.0f,-1.0f)),ModelTransform.of(0f,-13.71f,-4f,0.24435f,0.0f,0.0f));
        plume.addChild("facet33",ModelPartBuilder.create()
            .uv(48,206).cuboid(-5.0f,-2.0f,-1.0f,10,4,2,new Dilation(-2.5f,-1.0f,-0.5f)),ModelTransform.of(-4.65f,-11.94f,1.0f,0.0f,-0.45379f,-0.10472f));
        plume.addChild("facet34",ModelPartBuilder.create()
            .uv(48,206).cuboid(-5.0f,-2.0f,-1.0f,10,4,2,new Dilation(-2.5f,-1.0f,-0.5f)),ModelTransform.of(4.65f,-11.94f,1.0f,0.0f,0.45379f,0.10472f));
        plume.addChild("facet35",ModelPartBuilder.create()
            .uv(48,206).cuboid(-5.0f,-2.0f,-1.0f,10,4,2,new Dilation(-2.5f,-1.0f,-0.5f)),ModelTransform.of(-5.65f,-11.94f,2.83f,0.0f,-0.2618f,-0.10472f));
        plume.addChild("facet36",ModelPartBuilder.create()
            .uv(48,206).cuboid(-5.0f,-2.0f,-1.0f,10,4,2,new Dilation(-2.5f,-1.0f,-0.5f)),ModelTransform.of(5.65f,-11.94f,2.83f,0.0f,0.2618f,0.10472f));
        plume.addChild("facet37",ModelPartBuilder.create()
            .uv(48,206).cuboid(-5.0f,-2.0f,-1.0f,10,4,2,new Dilation(-2.5f,-1.0f,-0.5f)),ModelTransform.of(-6.65f,-11.94f,4.66f,0.0f,-0.06981f,-0.10472f));
        plume.addChild("facet38",ModelPartBuilder.create()
            .uv(48,206).cuboid(-5.0f,-2.0f,-1.0f,10,4,2,new Dilation(-2.5f,-1.0f,-0.5f)),ModelTransform.of(6.65f,-11.94f,4.66f,0.0f,0.06981f,0.10472f));
        plume.addChild("facet39",ModelPartBuilder.create()
            .uv(48,206).cuboid(-5.0f,-2.0f,-1.0f,10,4,2,new Dilation(-2.5f,-1.0f,-0.5f)),ModelTransform.of(-7.65f,-11.94f,6.49f,0.0f,0.12217f,-0.10472f));
        plume.addChild("facet40",ModelPartBuilder.create()
            .uv(48,206).cuboid(-5.0f,-2.0f,-1.0f,10,4,2,new Dilation(-2.5f,-1.0f,-0.5f)),ModelTransform.of(7.65f,-11.94f,6.49f,0.0f,-0.12217f,0.10472f));
        plume.addChild("facet41",ModelPartBuilder.create()
            .uv(48,206).cuboid(-5.0f,-2.0f,-1.0f,10,4,2,new Dilation(-2.5f,-1.0f,-0.5f)),ModelTransform.of(-8.65f,-11.94f,8.32f,0.0f,0.31416f,-0.10472f));
        plume.addChild("facet42",ModelPartBuilder.create()
            .uv(48,206).cuboid(-5.0f,-2.0f,-1.0f,10,4,2,new Dilation(-2.5f,-1.0f,-0.5f)),ModelTransform.of(8.65f,-11.94f,8.32f,0.0f,-0.31416f,0.10472f));
        plume.addChild("facet43",ModelPartBuilder.create()
            .uv(238,194).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f)),ModelTransform.of(-8f,-10.5f,1f,0.0f,0.0f,0.12217f));
        plume.addChild("facet44",ModelPartBuilder.create()
            .uv(238,194).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f)),ModelTransform.of(-8.67f,-10.3f,6.33f,0.0f,0.0f,0.12217f));
        plume.addChild("facet45",ModelPartBuilder.create()
            .uv(238,194).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f)),ModelTransform.of(9.87f,-10.4f,3.6f,0.0f,0.0f,0.12217f));
        head.addChild("facet46",ModelPartBuilder.create()
            .uv(100,178).cuboid(-3.0f,-5.0f,-3.0f,6,10,6,new Dilation(-1.5f,-2.5f,-1.5f)),ModelTransform.of(-5.86f,-3.66f,1.28f,-0.17453f,0.0f,-0.31416f));
        head.addChild("facet47",ModelPartBuilder.create()
            .uv(100,178).cuboid(-3.0f,-5.0f,-3.0f,6,10,6,new Dilation(-1.5f,-2.5f,-1.5f)),ModelTransform.of(5.86f,-3.66f,1.28f,-0.17453f,0.0f,0.31416f));
        head.addChild("facet48",ModelPartBuilder.create()
            .uv(162,194).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(-6.73f,-6.29f,1.92f,-0.38397f,0.0f,0.0f));
        head.addChild("facet49",ModelPartBuilder.create()
            .uv(162,194).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(6.73f,-6.29f,1.92f,-0.38397f,0.0f,0.0f));
        shin.addChild("facet50",ModelPartBuilder.create()
            .uv(72,206).cuboid(-7.0f,-1.0f,-2.0f,14,2,4,new Dilation(-3.5f,-0.5f,-1.0f)),ModelTransform.of(5.11f,-0.84f,0.23f,-0.12217f,0.0f,0.0f));
        abdomen.addChild("facet51",ModelPartBuilder.create()
            .uv(456,126).cuboid(-3.0f,-7.0f,-5.0f,6,14,10,new Dilation(-1.5f,-3.5f,-2.5f)),ModelTransform.of(-7.64f,-0.4f,-3f,-0.20944f,-0.20944f,0.24435f));
        abdomen.addChild("facet52",ModelPartBuilder.create()
            .uv(456,126).cuboid(-3.0f,-7.0f,-5.0f,6,14,10,new Dilation(-1.5f,-3.5f,-2.5f)),ModelTransform.of(7.64f,-0.4f,-3f,-0.20944f,0.20944f,-0.24435f));
        abdomen.addChild("facet53",ModelPartBuilder.create()
            .uv(246,194).cuboid(-1.0f,-2.0f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f)),ModelTransform.of(-8.74f,-0.3f,-3f,-0.27925f,-0.13963f,0.20944f));
        abdomen.addChild("facet54",ModelPartBuilder.create()
            .uv(246,194).cuboid(-1.0f,-2.0f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f)),ModelTransform.of(8.74f,-0.3f,-3f,-0.27925f,0.13963f,-0.20944f));
        abdomen.addChild("facet55",ModelPartBuilder.create()
            .uv(0,154).cuboid(-3.0f,-7.0f,-5.0f,6,14,10,new Dilation(-1.5f,-3.5f,-2.5f)),ModelTransform.of(-7.32f,0.21f,1f,-0.20944f,-0.20944f,0.24435f));
        abdomen.addChild("facet56",ModelPartBuilder.create()
            .uv(0,154).cuboid(-3.0f,-7.0f,-5.0f,6,14,10,new Dilation(-1.5f,-3.5f,-2.5f)),ModelTransform.of(7.32f,0.21f,1f,-0.20944f,0.20944f,-0.24435f));
        abdomen.addChild("facet57",ModelPartBuilder.create()
            .uv(246,194).cuboid(-1.0f,-2.0f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f)),ModelTransform.of(-8.42f,0.31f,1f,-0.27925f,-0.13963f,0.20944f));
        abdomen.addChild("facet58",ModelPartBuilder.create()
            .uv(246,194).cuboid(-1.0f,-2.0f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f)),ModelTransform.of(8.42f,0.31f,1f,-0.27925f,0.13963f,-0.20944f));
        abdomen.addChild("facet59",ModelPartBuilder.create()
            .uv(456,126).cuboid(-3.0f,-7.0f,-5.0f,6,14,10,new Dilation(-1.5f,-3.5f,-2.5f)),ModelTransform.of(-7.0f,0.82f,5f,-0.20944f,-0.20944f,0.24435f));
        abdomen.addChild("facet60",ModelPartBuilder.create()
            .uv(456,126).cuboid(-3.0f,-7.0f,-5.0f,6,14,10,new Dilation(-1.5f,-3.5f,-2.5f)),ModelTransform.of(7.0f,0.82f,5f,-0.20944f,0.20944f,-0.24435f));
        abdomen.addChild("facet61",ModelPartBuilder.create()
            .uv(246,194).cuboid(-1.0f,-2.0f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f)),ModelTransform.of(-8.1f,0.92f,5f,-0.27925f,-0.13963f,0.20944f));
        abdomen.addChild("facet62",ModelPartBuilder.create()
            .uv(246,194).cuboid(-1.0f,-2.0f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f)),ModelTransform.of(8.1f,0.92f,5f,-0.27925f,0.13963f,-0.20944f));
        head.addChild("facet63",ModelPartBuilder.create()
            .uv(104,154).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(-5.91f,1.1f,-0.5f,-0.36652f,-0.19199f,-0.29671f));
        head.addChild("facet64",ModelPartBuilder.create()
            .uv(104,154).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(5.91f,1.1f,-0.5f,-0.36652f,0.19199f,0.29671f));
        head.addChild("facet65",ModelPartBuilder.create()
            .uv(364,178).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(-5.24f,3.25f,-3.52f,-0.41888f,-0.22689f,-0.2618f));
        head.addChild("facet66",ModelPartBuilder.create()
            .uv(364,178).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(5.24f,3.25f,-3.52f,-0.41888f,0.22689f,0.2618f));
        upper.addChild("facet67",ModelPartBuilder.create()
            .uv(232,178).cuboid(-4.0f,-4.0f,-4.0f,8,8,8,new Dilation(-2.0f,-2.0f,-1.96875f)),ModelTransform.of(2.23f,-0.04f,0f,0.0f,0.0f,-0.12217f));
        shin.addChild("facet68",ModelPartBuilder.create()
            .uv(264,178).cuboid(-5.0f,-4.0f,-4.0f,10,8,8,new Dilation(-2.5f,-2.0f,-2.0f)),ModelTransform.of(3.68f,0.02f,0f,0.0f,0.0f,0.15708f));
        abdomen.addChild("facet69",ModelPartBuilder.create()
            .uv(262,194).cuboid(-4.0f,-1.0f,-4.0f,8,2,8,new Dilation(-2.0f,-0.5f,-2.0f)),ModelTransform.of(7.63f,-3.4f,2.82f,0.13963f,0.0f,0.22689f));
        abdomen.addChild("facet70",ModelPartBuilder.create()
            .uv(294,194).cuboid(-4.0f,-1.0f,-4.0f,8,2,8,new Dilation(-2.0f,-0.5f,-2.0f)),ModelTransform.of(7.63f,-4.23f,2.82f,0.13963f,0.0f,0.22689f));
        abdomen.addChild("facet71",ModelPartBuilder.create()
            .uv(108,206).cuboid(-2.0f,-1.0f,-2.0f,4,2,4,new Dilation(-1.0f,-0.5f,-1.0f)),ModelTransform.of(7.63f,-4.95f,2.82f,0.15708f,0.0f,0.0f));
        abdomen.addChild("facet72",ModelPartBuilder.create()
            .uv(262,194).cuboid(-4.0f,-1.0f,-4.0f,8,2,8,new Dilation(-2.0f,-0.5f,-2.0f)),ModelTransform.of(-7.48f,-2.4f,4.87f,0.13963f,0.0f,0.22689f));
        abdomen.addChild("facet73",ModelPartBuilder.create()
            .uv(294,194).cuboid(-4.0f,-1.0f,-4.0f,8,2,8,new Dilation(-2.0f,-0.5f,-2.0f)),ModelTransform.of(-7.48f,-3.23f,4.87f,0.13963f,0.0f,0.22689f));
        abdomen.addChild("facet74",ModelPartBuilder.create()
            .uv(108,206).cuboid(-2.0f,-1.0f,-2.0f,4,2,4,new Dilation(-1.0f,-0.5f,-1.0f)),ModelTransform.of(-7.48f,-3.95f,4.87f,0.15708f,0.0f,0.0f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(2.73f,-0.78f,-6.81f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(326,194).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(484,194).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.77f,-2.57f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(498,194).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.77f,-2.57f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2f; socket.yScale=2f; socket.zScale=1f;
        return model;
    }
}
