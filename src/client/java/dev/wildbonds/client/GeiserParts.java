package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class GeiserParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-4.5f,-7f,-0.75f,9,7,14)
            .uv(86,0).cuboid(-4.0f,-2f,-0.55f,8,3,12)
            .uv(46,0).cuboid(-4.0f,-8f,-0.55f,8,4,12),ModelTransform.NONE);
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(156,0).cuboid(-4.5f,-3.5f,-3.68f,9,7,7)
            .uv(310,0).cuboid(-3.5f,-4.11f,-3.47f,7,4,6)
            .uv(354,0).cuboid(-4.0f,1.23f,-4.5f,8,3,6)
            .uv(382,0).cuboid(-2.5f,-0.1f,-8.3f,5,3,6)
            .uv(104,21).cuboid(-2.0f,2.38f,-8.71f,4,1,6)
            .uv(124,21).cuboid(-2.0f,2.83f,-8.59f,4,1,6,new Dilation(0.03125f,0.0f,0.0f))
            .uv(0,21).cuboid(-3.0f,-4.46f,-3.44f,6,2,6,new Dilation(0.0f,0.0f,0.0625f))
            .uv(392,21).cuboid(-1.0f,-4.09f,-4.23f,2,2,3,new Dilation(0.0f,0.0625f,0.0f))
            .uv(470,21).cuboid(-2.0f,-0.31f,-8.11f,4,1,3)
            .uv(24,29).cuboid(-1.55f,-0.46f,-7.73f,1,1,1)
            .uv(24,29).cuboid(0.55f,-0.46f,-7.73f,1,1,1),ModelTransform.NONE);
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet0",ModelPartBuilder.create()
            .uv(126,0).cuboid(-2.5f,-2.5f,-5.0f,5,5,10),ModelTransform.of(0f,-0.2f,5f,-0.06981f,0.0f,0.0f));
        tail.addChild("facet1",ModelPartBuilder.create()
            .uv(266,0).cuboid(-2.0f,-1.0f,-4.5f,4,2,9),ModelTransform.of(0f,1.72f,4.6f,-0.06981f,0.0f,0.0f));
        var fluke=root.addChild("fluke",ModelPartBuilder.create(),ModelTransform.NONE);
        fluke.addChild("facet2",ModelPartBuilder.create()
            .uv(314,21).cuboid(-3.5f,-1.0f,-2.0f,7,2,4),ModelTransform.of(-3.16f,0.05f,1.6f,0.03491f,0.27925f,0.0f));
        fluke.addChild("facet3",ModelPartBuilder.create()
            .uv(314,21).cuboid(-3.5f,-1.0f,-2.0f,7,2,4),ModelTransform.of(3.16f,0.05f,1.6f,0.03491f,-0.27925f,0.0f));
        fluke.addChild("facet4",ModelPartBuilder.create()
            .uv(402,21).cuboid(-2.0f,-0.5f,-2.0f,4,1,4),ModelTransform.of(-5.9f,0.04f,3.16f,0.06981f,0.36652f,0.0f));
        fluke.addChild("facet5",ModelPartBuilder.create()
            .uv(402,21).cuboid(-2.0f,-0.5f,-2.0f,4,1,4),ModelTransform.of(5.9f,0.04f,3.16f,0.06981f,-0.36652f,0.0f));
        var finR=root.addChild("finR",ModelPartBuilder.create(),ModelTransform.NONE);
        finR.addChild("facet6",ModelPartBuilder.create()
            .uv(144,21).cuboid(-3.0f,-1.0f,-2.5f,6,2,5),ModelTransform.of(-2.45f,0.0f,1f,0.0f,0.27925f,0.0f));
        finR.addChild("facet7",ModelPartBuilder.create()
            .uv(166,21).cuboid(-2.0f,-1.0f,-2.5f,4,2,5),ModelTransform.of(-5.49f,0.08f,3f,0.0f,0.55851f,0.0f));
        finR.addChild("facet8",ModelPartBuilder.create()
            .uv(418,21).cuboid(-1.5f,-0.5f,-2.0f,3,1,4),ModelTransform.of(-7.49f,0.04f,5.39f,0.0f,0.55851f,0.0f));
        var finL=root.addChild("finL",ModelPartBuilder.create(),ModelTransform.NONE);
        finL.addChild("facet9",ModelPartBuilder.create()
            .uv(144,21).cuboid(-3.0f,-1.0f,-2.5f,6,2,5),ModelTransform.of(2.45f,0.0f,1f,0.0f,-0.27925f,0.0f));
        finL.addChild("facet10",ModelPartBuilder.create()
            .uv(166,21).cuboid(-2.0f,-1.0f,-2.5f,4,2,5),ModelTransform.of(5.49f,0.08f,3f,0.0f,-0.55851f,0.0f));
        finL.addChild("facet11",ModelPartBuilder.create()
            .uv(418,21).cuboid(-1.5f,-0.5f,-2.0f,3,1,4),ModelTransform.of(7.49f,0.04f,5.39f,0.0f,-0.55851f,0.0f));
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(184,21).cuboid(-3.5f,-4.93f,-3.4f,7,2,5,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(24,21).cuboid(-3.0f,-3.37f,3.0f,6,4,4),ModelTransform.NONE);
        body.addChild("facet12",ModelPartBuilder.create()
            .uv(404,0).cuboid(-1.0f,-2.5f,-2.0f,2,5,4),ModelTransform.of(0f,-7.5f,11.13f,-0.45379f,0.0f,0.0f));
        body.addChild("facet13",ModelPartBuilder.create()
            .uv(336,21).cuboid(-0.5f,-2.0f,-1.0f,1,4,2),ModelTransform.of(0f,-9.67f,12.72f,-0.71558f,0.0f,0.0f));
        var armor=root.addChild("armor",ModelPartBuilder.create(),ModelTransform.NONE);
        armor.addChild("facet14",ModelPartBuilder.create()
            .uv(188,0).cuboid(-1.0f,-2.5f,-4.5f,2,5,9),ModelTransform.of(-4.3f,-5.1f,5f,0.0f,0.0f,-0.20944f));
        armor.addChild("facet15",ModelPartBuilder.create()
            .uv(188,0).cuboid(-1.0f,-2.5f,-4.5f,2,5,9),ModelTransform.of(4.3f,-5.1f,5f,0.0f,0.0f,0.20944f));
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(210,0).cuboid(-5.0f,-8.77f,0.1f,10,2,10)
            .uv(416,0).cuboid(-4.0f,-9.27f,1.1f,8,1,8)
            .uv(44,21).cuboid(-3.5f,-9.65f,1.6f,7,1,7)
            .uv(10,29).cuboid(-1.5f,-10.57f,0.1f,3,1,2)
            .uv(250,0).cuboid(-5.05f,-8.27f,1.6f,1,5,7)
            .uv(250,0).cuboid(4.05f,-8.27f,1.6f,1,5,7)
            .uv(448,0).cuboid(-5.4f,-8.27f,4.1f,1,7,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(448,0).cuboid(4.4f,-8.27f,4.1f,1,7,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(432,21).cuboid(-5.6f,-4.27f,3.6f,1,2,3)
            .uv(432,21).cuboid(4.6f,-4.27f,3.6f,1,2,3)
            .uv(342,21).cuboid(-5.38f,-8.05f,8.1f,1,5,1)
            .uv(342,21).cuboid(4.38f,-8.05f,8.1f,1,5,1),ModelTransform.NONE);
        saddle.addChild("facet16",ModelPartBuilder.create()
            .uv(440,21).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-9.02f,9.1f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet17",ModelPartBuilder.create()
            .uv(484,21).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-9.12f,1.1f,0.24435f,0.0f,0.0f));
        body.addChild("facet18",ModelPartBuilder.create()
            .uv(454,0).cuboid(-1.5f,-2.5f,-2.0f,3,5,4),ModelTransform.of(-2.96f,-7.77f,10.94f,-0.20944f,0.0f,-0.15708f));
        body.addChild("facet19",ModelPartBuilder.create()
            .uv(346,21).cuboid(-1.5f,-1.0f,-2.0f,3,2,4),ModelTransform.of(-3.21f,-10.31f,11.35f,-0.20944f,0.0f,-0.15708f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(0,29).cuboid(-1.0f,-0.5f,-1.5f,2,1,3),ModelTransform.of(-3.32f,-11.18f,11.58f,-0.20944f,0.0f,-0.15708f));
        finR.addChild("facet21",ModelPartBuilder.create()
            .uv(72,21).cuboid(-1.0f,-0.5f,-3.5f,2,1,7),ModelTransform.of(-3.42f,-0.13f,4.49f,0.08727f,0.22689f,0.0f));
        var veil=root.addChild("veil",ModelPartBuilder.create(),ModelTransform.NONE);
        veil.addChild("facet22",ModelPartBuilder.create()
            .uv(462,21).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(-5.44f,2.09f,-3.085f,0.14043f,0.0f,1.27343f));
        finR.addChild("facet23",ModelPartBuilder.create()
            .uv(208,21).cuboid(-1.0f,-0.5f,-3.0f,2,1,6),ModelTransform.of(-5.95f,-0.13f,5.49f,0.08727f,0.40143f,0.0f));
        veil.addChild("facet24",ModelPartBuilder.create()
            .uv(466,21).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(-5.235f,2.455f,-1.625f,0.36896f,0.0f,1.05654f));
        finR.addChild("facet25",ModelPartBuilder.create()
            .uv(360,21).cuboid(-1.0f,-0.5f,-2.5f,2,1,5),ModelTransform.of(-8.48f,-0.13f,6.49f,0.08727f,0.57596f,0.0f));
        veil.addChild("facet26",ModelPartBuilder.create()
            .uv(374,21).cuboid(-0.5f,-2.5f,-0.5f,1,5,1),ModelTransform.of(-5.03f,2.82f,-0.165f,0.55038f,0.0f,0.83989f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(454,0).cuboid(-1.5f,-2.5f,-2.0f,3,5,4),ModelTransform.of(2.96f,-7.77f,10.94f,-0.20944f,0.0f,0.15708f));
        body.addChild("facet28",ModelPartBuilder.create()
            .uv(346,21).cuboid(-1.5f,-1.0f,-2.0f,3,2,4),ModelTransform.of(3.21f,-10.31f,11.35f,-0.20944f,0.0f,0.15708f));
        body.addChild("facet29",ModelPartBuilder.create()
            .uv(0,29).cuboid(-1.0f,-0.5f,-1.5f,2,1,3),ModelTransform.of(3.32f,-11.18f,11.58f,-0.20944f,0.0f,0.15708f));
        finL.addChild("facet30",ModelPartBuilder.create()
            .uv(72,21).cuboid(-1.0f,-0.5f,-3.5f,2,1,7),ModelTransform.of(3.42f,-0.13f,4.49f,0.08727f,-0.22689f,0.0f));
        veil.addChild("facet31",ModelPartBuilder.create()
            .uv(462,21).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(5.44f,2.09f,-3.085f,0.14043f,0.0f,-1.27343f));
        finL.addChild("facet32",ModelPartBuilder.create()
            .uv(208,21).cuboid(-1.0f,-0.5f,-3.0f,2,1,6),ModelTransform.of(5.95f,-0.13f,5.49f,0.08727f,-0.40143f,0.0f));
        veil.addChild("facet33",ModelPartBuilder.create()
            .uv(466,21).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(5.235f,2.455f,-1.625f,0.36896f,0.0f,-1.05654f));
        finL.addChild("facet34",ModelPartBuilder.create()
            .uv(360,21).cuboid(-1.0f,-0.5f,-2.5f,2,1,5),ModelTransform.of(8.48f,-0.13f,6.49f,0.08727f,-0.57596f,0.0f));
        veil.addChild("facet35",ModelPartBuilder.create()
            .uv(374,21).cuboid(-0.5f,-2.5f,-0.5f,1,5,1),ModelTransform.of(5.03f,2.82f,-0.165f,0.55038f,0.0f,-0.83989f));
        tail.addChild("facet36",ModelPartBuilder.create()
            .uv(336,0).cuboid(-1.0f,-1.5f,-3.5f,2,3,7),ModelTransform.of(-2.49f,-0.5f,5f,-0.12217f,0.0f,-0.08727f));
        tail.addChild("facet37",ModelPartBuilder.create()
            .uv(336,0).cuboid(-1.0f,-1.5f,-3.5f,2,3,7),ModelTransform.of(2.49f,-0.5f,5f,-0.12217f,0.0f,0.08727f));
        fluke.addChild("facet38",ModelPartBuilder.create()
            .uv(224,21).cuboid(-1.5f,-0.5f,-3.0f,3,1,6),ModelTransform.of(-6.71f,-0.41f,4.35f,0.05236f,0.36652f,0.0f));
        fluke.addChild("facet39",ModelPartBuilder.create()
            .uv(224,21).cuboid(-1.5f,-0.5f,-3.0f,3,1,6),ModelTransform.of(6.71f,-0.41f,4.35f,0.05236f,-0.36652f,0.0f));
        fluke.addChild("facet40",ModelPartBuilder.create()
            .uv(242,21).cuboid(-1.5f,-0.5f,-3.0f,3,1,6),ModelTransform.of(-3.64f,-0.32f,4.47f,0.06981f,0.22689f,0.0f));
        fluke.addChild("facet41",ModelPartBuilder.create()
            .uv(242,21).cuboid(-1.5f,-0.5f,-3.0f,3,1,6),ModelTransform.of(3.64f,-0.32f,4.47f,0.06981f,-0.22689f,0.0f));
        body.addChild("facet42",ModelPartBuilder.create()
            .uv(292,0).cuboid(-1.5f,-2.5f,-3.0f,3,5,6,new Dilation(-0.1950f,-0.1500f,-0.2700f)),ModelTransform.of(-4.19f,-3.27f,2.38f,0.15708f,-0.19199f,0.22689f));
        body.addChild("facet43",ModelPartBuilder.create()
            .uv(292,0).cuboid(-1.5f,-2.5f,-3.0f,3,5,6,new Dilation(-0.1950f,-0.1500f,-0.2700f)),ModelTransform.of(4.19f,-3.27f,2.38f,0.15708f,0.19199f,-0.22689f));
        body.addChild("facet44",ModelPartBuilder.create()
            .uv(90,21).cuboid(-1.0f,-1.5f,-2.5f,2,3,5,new Dilation(-0.1100f,-0.1050f,-0.3000f)),ModelTransform.of(-4.61f,-3.02f,3.13f,0.12217f,-0.17453f,0.15708f));
        body.addChild("facet45",ModelPartBuilder.create()
            .uv(90,21).cuboid(-1.0f,-1.5f,-2.5f,2,3,5,new Dilation(-0.1100f,-0.1050f,-0.3000f)),ModelTransform.of(4.61f,-3.02f,3.13f,0.12217f,0.17453f,-0.15708f));
        body.addChild("facet46",ModelPartBuilder.create()
            .uv(260,21).cuboid(-1.0f,-1.0f,-2.5f,2,2,5,new Dilation(-0.1100f,-0.0700f,-0.3000f)),ModelTransform.of(-4.3f,-3.13f,6.81f,0.12217f,-0.17453f,0.15708f));
        body.addChild("facet47",ModelPartBuilder.create()
            .uv(260,21).cuboid(-1.0f,-1.0f,-2.5f,2,2,5,new Dilation(-0.1100f,-0.0700f,-0.3000f)),ModelTransform.of(4.3f,-3.13f,6.81f,0.12217f,0.17453f,-0.15708f));
        body.addChild("facet48",ModelPartBuilder.create()
            .uv(378,21).cuboid(-1.0f,-0.5f,-2.5f,2,1,5,new Dilation(-0.1100f,-0.0350f,-0.3000f)),ModelTransform.of(-3.99f,-3.24f,10.49f,0.12217f,-0.17453f,0.15708f));
        body.addChild("facet49",ModelPartBuilder.create()
            .uv(378,21).cuboid(-1.0f,-0.5f,-2.5f,2,1,5,new Dilation(-0.1100f,-0.0350f,-0.3000f)),ModelTransform.of(3.99f,-3.24f,10.49f,0.12217f,0.17453f,-0.15708f));
        body.addChild("facet50",ModelPartBuilder.create()
            .uv(468,0).cuboid(-1.5f,-1.0f,-3.5f,3,2,7),ModelTransform.of(-3.24f,-0.71f,4.21f,0.12217f,-0.10472f,-0.33161f));
        body.addChild("facet51",ModelPartBuilder.create()
            .uv(468,0).cuboid(-1.5f,-1.0f,-3.5f,3,2,7),ModelTransform.of(3.24f,-0.71f,4.21f,0.12217f,0.10472f,0.33161f));
        body.addChild("facet52",ModelPartBuilder.create()
            .uv(20,29).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(-5.29f,-3.63f,1.16f,-0.33161f,0.0f,0.0f));
        body.addChild("facet53",ModelPartBuilder.create()
            .uv(20,29).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(5.29f,-3.63f,1.16f,-0.33161f,0.0f,0.0f));
        body.addChild("facet54",ModelPartBuilder.create()
            .uv(20,29).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(-5.29f,-3.34f,2.43f,-0.33161f,0.0f,0.0f));
        body.addChild("facet55",ModelPartBuilder.create()
            .uv(20,29).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(5.29f,-3.34f,2.43f,-0.33161f,0.0f,0.0f));
        body.addChild("facet56",ModelPartBuilder.create()
            .uv(20,29).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(-5.29f,-3.05f,3.7f,-0.33161f,0.0f,0.0f));
        body.addChild("facet57",ModelPartBuilder.create()
            .uv(20,29).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(5.29f,-3.05f,3.7f,-0.33161f,0.0f,0.0f));
        head.addChild("facet58",ModelPartBuilder.create()
            .uv(274,21).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(-4.17f,0.73f,1.5f,0.17453f,-0.20944f,0.24435f));
        head.addChild("facet59",ModelPartBuilder.create()
            .uv(274,21).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(4.17f,0.73f,1.5f,0.17453f,0.20944f,-0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.48f,-0.25f,-3.25f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(488,0).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(286,21).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(300,21).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=1.72f; socket.yScale=1.56f; socket.zScale=1f;
        return model;
    }
}
