package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class DromodonteParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-7.5f,-11.84f,-22.96f,15,16,26)
            .uv(262,0).cuboid(-6.5f,1.4f,-19.45f,13,4,20)
            .uv(146,42).cuboid(-6.0f,-15.16f,-14.24f,12,7,9)
            .uv(440,42).cuboid(-4.0f,-16.25f,-12.38f,8,4,6)
            .uv(468,42).cuboid(-4.0f,-16.66f,-12.0f,8,4,6,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(132,0).cuboid(-8.0f,-8.0f,-4.5f,16,16,9),ModelTransform.of(0f,-3.32f,-19.78f,0.10472f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(328,0).cuboid(-8.0f,-7.5f,-4.5f,16,15,9),ModelTransform.of(0f,-4.03f,-0.24f,-0.10472f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(70,42).cuboid(-4.0f,-21.04f,-16.61f,8,8,10)
            .uv(232,61).cuboid(-3.0f,-17.67f,-22.81f,6,3,4)
            .uv(390,61).cuboid(-2.15f,-17.12f,-23.09f,1,1,1)
            .uv(390,61).cuboid(1.15f,-17.12f,-23.09f,1,1,1)
            .uv(394,61).cuboid(-2.5f,-14.82f,-22.41f,5,1,1)
            .uv(274,42).cuboid(-2.0f,-22.56f,-15.37f,4,3,9),ModelTransform.NONE);
        head.addChild("facet2",ModelPartBuilder.create()
            .uv(378,0).cuboid(-4.0f,-6.5f,-4.5f,8,13,9),ModelTransform.of(0.0f,-5.53f,-3.31f,0.41084f,0.0f,0.0f));
        head.addChild("facet3",ModelPartBuilder.create()
            .uv(458,0).cuboid(-3.5f,-5.5f,-4.0f,7,11,8),ModelTransform.of(0.0f,-13.58f,-8.07f,0.66531f,0.0f,0.0f));
        head.addChild("facet4",ModelPartBuilder.create()
            .uv(106,42).cuboid(-2.5f,-7.0f,-2.0f,5,14,4),ModelTransform.of(0.0f,-8.155f,-8.435f,0.44587f,0.0f,0.0f));
        head.addChild("facet5",ModelPartBuilder.create()
            .uv(300,42).cuboid(-3.5f,-3.0f,-3.0f,7,6,6,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-16.32f,-17.21f,0.13963f,0.0f,0.0f));
        head.addChild("facet6",ModelPartBuilder.create()
            .uv(370,42).cuboid(-3.5f,-2.0f,-3.5f,7,4,7),ModelTransform.of(0f,-14.06f,-18.52f,-0.06981f,0.0f,0.0f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet7",ModelPartBuilder.create()
            .uv(184,61).cuboid(-1.5f,-2.5f,-1.5f,3,5,3),ModelTransform.of(-3.58f,-21.04f,-8.98f,-0.22689f,0.0f,-0.47124f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet8",ModelPartBuilder.create()
            .uv(184,61).cuboid(-1.5f,-2.5f,-1.5f,3,5,3),ModelTransform.of(3.58f,-21.04f,-8.98f,-0.22689f,0.0f,0.47124f));
        earR.addChild("facet9",ModelPartBuilder.create()
            .uv(332,61).cuboid(-1.0f,-1.5f,-0.5f,2,3,1),ModelTransform.of(-3.97f,-21.35f,-10.18f,-0.22689f,0.0f,-0.47124f));
        earL.addChild("facet10",ModelPartBuilder.create()
            .uv(332,61).cuboid(-1.0f,-1.5f,-0.5f,2,3,1),ModelTransform.of(3.97f,-21.35f,-10.18f,-0.22689f,0.0f,0.47124f));
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet11",ModelPartBuilder.create()
            .uv(214,42).cuboid(-1.5f,-6.0f,-1.5f,3,12,3),ModelTransform.of(0f,-3.15f,4.91f,0.24435f,0.0f,0.0f));
        tail.addChild("facet12",ModelPartBuilder.create()
            .uv(496,42).cuboid(-2.0f,-3.0f,-2.0f,4,6,4),ModelTransform.of(0f,4.2f,6.47f,0.19199f,0.0f,0.0f));
        root.addChild("hind",ModelPartBuilder.create()
            .uv(124,42).cuboid(-2.5f,-0.55f,-3.0f,5,12,6)
            .uv(0,61).cuboid(-2.5f,9.12f,-2.46f,5,5,5,new Dilation(0.03125f,0.0f,0.0f))
            .uv(326,42).cuboid(-2.0f,13.1f,-1.69f,4,8,4)
            .uv(196,61).cuboid(-2.5f,18.84f,-2.5f,5,3,5)
            .uv(60,61).cuboid(-3.0f,21f,-4.02f,6,2,7)
            .uv(188,42).cuboid(-3.0f,1f,-3.38f,6,9,7)
            .uv(364,61).cuboid(-0.5f,21.13f,-4.39f,1,2,1),ModelTransform.NONE);
        root.addChild("front",ModelPartBuilder.create()
            .uv(124,42).cuboid(-2.5f,-0.55f,-3.0f,5,12,6)
            .uv(0,61).cuboid(-2.5f,9.12f,-2.46f,5,5,5,new Dilation(0.03125f,0.0f,0.0f))
            .uv(326,42).cuboid(-2.0f,13.1f,-1.69f,4,8,4)
            .uv(196,61).cuboid(-2.5f,18.84f,-2.5f,5,3,5)
            .uv(60,61).cuboid(-3.0f,21f,-4.02f,6,2,7)
            .uv(188,42).cuboid(-3.0f,1f,-3.38f,6,9,7)
            .uv(364,61).cuboid(-0.5f,21.13f,-4.39f,1,2,1),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(82,0).cuboid(-8.93f,-11.54f,-22.03f,2,11,23)
            .uv(82,0).cuboid(6.93f,-11.54f,-22.03f,2,11,23),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(398,42).cuboid(-4.5f,-21.77f,-16.52f,9,2,9),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(342,42).cuboid(-3.5f,11.33f,-3.5f,7,5,7),ModelTransform.NONE);
        root.addChild("saddle",ModelPartBuilder.create()
            .uv(182,0).cuboid(-8.5f,-12.69f,-21.73f,17,2,23,new Dilation(0.03125f,0.0f,0.0f))
            .uv(20,61).cuboid(-6.0f,-13.63f,-20.74f,12,2,8,new Dilation(0.03125f,0.0f,0.0f))
            .uv(86,61).cuboid(-4.5f,-14.07f,-20.24f,9,2,7)
            .uv(242,42).cuboid(-8.62f,-12.43f,-20.24f,1,6,7)
            .uv(242,42).cuboid(7.62f,-12.43f,-20.24f,1,6,7)
            .uv(434,42).cuboid(-8.99f,-12.34f,-17.74f,1,9,2)
            .uv(434,42).cuboid(7.99f,-12.34f,-17.74f,1,9,2)
            .uv(292,61).cuboid(-9.12f,-6.47f,-18.24f,1,2,3)
            .uv(292,61).cuboid(8.12f,-6.47f,-18.24f,1,2,3)
            .uv(20,61).cuboid(-6.0f,-13.63f,-7.58f,12,2,8,new Dilation(0.03125f,0.0f,0.0f))
            .uv(86,61).cuboid(-4.5f,-14.07f,-7.08f,9,2,7)
            .uv(242,42).cuboid(-8.62f,-12.43f,-7.08f,1,6,7)
            .uv(242,42).cuboid(7.62f,-12.43f,-7.08f,1,6,7)
            .uv(434,42).cuboid(-8.99f,-12.34f,-4.58f,1,9,2)
            .uv(434,42).cuboid(7.99f,-12.34f,-4.58f,1,9,2)
            .uv(292,61).cuboid(-9.12f,-6.47f,-5.08f,1,2,3)
            .uv(292,61).cuboid(8.12f,-6.47f,-5.08f,1,2,3)
            .uv(300,61).cuboid(-5.0f,-15.19f,-21.45f,10,3,2)
            .uv(368,61).cuboid(-3.5f,-15.61f,-21.45f,7,1,2,new Dilation(0.0f,0.0f,0.03125f))
            .uv(300,61).cuboid(-5.0f,-15.19f,-0.7f,10,3,2,new Dilation(0.0f,0.0f,0.03125f))
            .uv(368,61).cuboid(-3.5f,-15.61f,-0.7f,7,1,2),ModelTransform.NONE);
        var bridle=root.addChild("bridle",ModelPartBuilder.create()
            .uv(338,61).cuboid(-4.37f,-15f,-13.06f,1,2,2)
            .uv(338,61).cuboid(3.37f,-15f,-13.06f,1,2,2)
            .uv(344,61).cuboid(-4.0f,-19.26f,-19.87f,8,2,2),ModelTransform.NONE);
        bridle.addChild("facet13",ModelPartBuilder.create()
            .uv(216,61).cuboid(-0.5f,-3.5f,-0.5f,1,7,1),ModelTransform.of(-3.96f,-16.88f,-11.56f,-0.13963f,0.0f,0.0f));
        bridle.addChild("facet14",ModelPartBuilder.create()
            .uv(216,61).cuboid(-0.5f,-3.5f,-0.5f,1,7,1),ModelTransform.of(3.96f,-16.88f,-11.56f,-0.13963f,0.0f,0.0f));
        head.addChild("facet15",ModelPartBuilder.create()
            .uv(118,61).cuboid(-2.0f,-2.5f,-2.0f,4,5,4),ModelTransform.of(-4.67f,-13.51f,-17.765f,-0.37407f,0.0f,1.5049f));
        head.addChild("facet16",ModelPartBuilder.create()
            .uv(118,61).cuboid(-2.0f,-2.5f,-2.0f,4,5,4),ModelTransform.of(4.67f,-13.51f,-17.765f,-0.37407f,0.0f,-1.5049f));
        head.addChild("facet17",ModelPartBuilder.create()
            .uv(252,61).cuboid(-1.5f,-2.0f,-1.5f,3,4,3),ModelTransform.of(-7.295f,-15.213f,-19.265f,0.35654f,0.0f,-0.3432f));
        head.addChild("facet18",ModelPartBuilder.create()
            .uv(252,61).cuboid(-1.5f,-2.0f,-1.5f,3,4,3),ModelTransform.of(7.295f,-15.213f,-19.265f,0.35654f,0.0f,0.3432f));
        head.addChild("facet19",ModelPartBuilder.create()
            .uv(324,61).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(-7.71f,-18.225f,-20.58f,0.45591f,0.0f,0.20082f));
        head.addChild("facet20",ModelPartBuilder.create()
            .uv(324,61).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(7.71f,-18.225f,-20.58f,0.45591f,0.0f,-0.20082f));
        head.addChild("facet21",ModelPartBuilder.create()
            .uv(386,61).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(-6.935f,-19.797f,-21.545f,0.51421f,0.0f,0.93724f));
        head.addChild("facet22",ModelPartBuilder.create()
            .uv(386,61).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(6.935f,-19.797f,-21.545f,0.51421f,0.0f,-0.93724f));
        head.addChild("facet23",ModelPartBuilder.create()
            .uv(496,42).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-18.47f,-5.52f,-0.36652f,0.0f,0.0f));
        head.addChild("facet24",ModelPartBuilder.create()
            .uv(496,42).cuboid(-2.0f,-3.0f,-2.0f,4,6,4),ModelTransform.of(0f,-14.83f,-3.38f,-0.36652f,0.0f,0.0f));
        head.addChild("facet25",ModelPartBuilder.create()
            .uv(496,42).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-11.19f,-1.24f,-0.36652f,0.0f,0.0f));
        head.addChild("facet26",ModelPartBuilder.create()
            .uv(496,42).cuboid(-2.0f,-3.0f,-2.0f,4,6,4),ModelTransform.of(0f,-7.55f,0.9f,-0.36652f,0.0f,0.0f));
        head.addChild("facet27",ModelPartBuilder.create()
            .uv(496,42).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-3.91f,3.04f,-0.36652f,0.0f,0.0f));
        head.addChild("facet28",ModelPartBuilder.create()
            .uv(412,0).cuboid(-2.0f,-6.0f,-4.0f,4,12,8),ModelTransform.of(-3f,-7.6f,-5.74f,0.41888f,0.0f,-0.20944f));
        head.addChild("facet29",ModelPartBuilder.create()
            .uv(412,0).cuboid(-2.0f,-6.0f,-4.0f,4,12,8),ModelTransform.of(3f,-7.6f,-5.74f,0.41888f,0.0f,0.20944f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(0,42).cuboid(-8.5f,-6.0f,-3.5f,17,12,7),ModelTransform.of(0f,-7.16f,-21.61f,-0.13963f,0.0f,0.0f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(48,42).cuboid(-1.5f,-5.5f,-4.0f,3,11,8,new Dilation(-0.1950f,-0.3300f,-0.3600f)),ModelTransform.of(-6.99f,-4.26f,-17.5f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(48,42).cuboid(-1.5f,-5.5f,-4.0f,3,11,8,new Dilation(-0.1950f,-0.3300f,-0.3600f)),ModelTransform.of(6.99f,-4.26f,-17.5f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet35",ModelPartBuilder.create()
            .uv(436,0).cuboid(-1.5f,-6.0f,-4.0f,3,12,8,new Dilation(-0.1950f,-0.3600f,-0.3600f)),ModelTransform.of(-6.94f,-3.44f,-1.64f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet36",ModelPartBuilder.create()
            .uv(436,0).cuboid(-1.5f,-6.0f,-4.0f,3,12,8,new Dilation(-0.1950f,-0.3600f,-0.3600f)),ModelTransform.of(6.94f,-3.44f,-1.64f,-0.22689f,0.15708f,-0.19199f));
        body.addChild("facet37",ModelPartBuilder.create()
            .uv(226,42).cuboid(-1.5f,-4.5f,-2.5f,3,9,5),ModelTransform.of(-4.125f,-0.46f,-22.52f,0.33161f,-0.20944f,-0.22689f));
        body.addChild("facet38",ModelPartBuilder.create()
            .uv(226,42).cuboid(-1.5f,-4.5f,-2.5f,3,9,5),ModelTransform.of(4.125f,-0.46f,-22.52f,0.33161f,0.20944f,0.22689f));
        body.addChild("facet41",ModelPartBuilder.create()
            .uv(150,61).cuboid(-1.5f,-2.0f,-2.5f,3,4,5),ModelTransform.of(-7.4f,-4.56f,-19.32f,-0.33161f,-0.2618f,-0.08727f));
        body.addChild("facet42",ModelPartBuilder.create()
            .uv(150,61).cuboid(-1.5f,-2.0f,-2.5f,3,4,5),ModelTransform.of(7.4f,-4.56f,-19.32f,-0.33161f,0.2618f,0.08727f));
        head.addChild("facet45",ModelPartBuilder.create()
            .uv(220,61).cuboid(-1.0f,-2.0f,-2.0f,2,4,4),ModelTransform.of(-3.76f,-16.64f,-9.51f,0.24435f,-0.12217f,0.15708f));
        head.addChild("facet46",ModelPartBuilder.create()
            .uv(220,61).cuboid(-1.0f,-2.0f,-2.0f,2,4,4),ModelTransform.of(3.76f,-16.64f,-9.51f,0.24435f,0.12217f,-0.15708f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.925f,-18.01f,-14.18f,0f,-1.5708f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(166,61).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(264,61).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.705f,-2.55f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(278,61).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.705f,-2.55f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2.0f; socket.yScale=1.18f; socket.zScale=0.18f;
        return model;
    }
}
