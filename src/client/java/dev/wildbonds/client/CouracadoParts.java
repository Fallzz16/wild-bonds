package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class CouracadoParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-8.0f,-6.56f,-13.0f,16,14,26)
            .uv(250,0).cuboid(-7.5f,3.91f,-11.5f,15,5,19,new Dilation(0.03125f,0.0f,0.0f))
            .uv(318,0).cuboid(-9.83f,-8.13f,-13.72f,3,14,10)
            .uv(318,0).cuboid(6.83f,-8.13f,-13.72f,3,14,10)
            .uv(80,58).cuboid(-11.04f,2.84f,-13.22f,1,1,9,new Dilation(0.0f,0.0f,0.03125f))
            .uv(80,58).cuboid(10.04f,2.84f,-13.22f,1,1,9,new Dilation(0.0f,0.0f,0.03125f))
            .uv(180,69).cuboid(-11.31f,-7.13f,-12.79f,1,1,1)
            .uv(180,69).cuboid(10.31f,-7.13f,-12.79f,1,1,1)
            .uv(180,69).cuboid(-11.31f,-7.13f,-5.65f,1,1,1)
            .uv(180,69).cuboid(10.31f,-7.13f,-5.65f,1,1,1),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(130,0).cuboid(-9.0f,-8.0f,-6.0f,18,16,12),ModelTransform.of(0f,0.22f,-8f,0.12217f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(344,0).cuboid(-7.5f,-6.5f,-4.5f,15,13,9),ModelTransform.of(0f,0.69f,9f,-0.08727f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(190,0).cuboid(-7.0f,-3.21f,-15.95f,14,12,16)
            .uv(442,0).cuboid(-6.5f,-1.52f,-18.61f,13,10,8)
            .uv(150,40).cuboid(-5.0f,0.3f,-20.65f,10,8,7)
            .uv(100,58).cuboid(-5.5f,1.29f,-22.0f,11,6,4)
            .uv(132,69).cuboid(-3.83f,2.58f,-22.47f,2,3,1)
            .uv(132,69).cuboid(1.83f,2.58f,-22.47f,2,3,1)
            .uv(404,40).cuboid(-6.0f,7.27f,-20.8f,12,3,8)
            .uv(26,40).cuboid(-7.0f,-4.06f,-16.0f,14,3,14,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet2",ModelPartBuilder.create()
            .uv(310,58).cuboid(-2.5f,-2.5f,-1.5f,5,5,3),ModelTransform.of(-7.26f,-1.77f,-4.29f,0.06981f,0.0f,-0.71558f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet3",ModelPartBuilder.create()
            .uv(310,58).cuboid(-2.5f,-2.5f,-1.5f,5,5,3),ModelTransform.of(7.26f,-1.77f,-4.29f,0.06981f,0.0f,0.71558f));
        earR.addChild("facet4",ModelPartBuilder.create()
            .uv(138,69).cuboid(-1.5f,-1.5f,-0.5f,3,3,1),ModelTransform.of(-7.83f,-1.84f,-5.43f,0.06981f,0.0f,-0.71558f));
        earL.addChild("facet5",ModelPartBuilder.create()
            .uv(138,69).cuboid(-1.5f,-1.5f,-0.5f,3,3,1),ModelTransform.of(7.83f,-1.84f,-5.43f,0.06981f,0.0f,0.71558f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        head.addChild("facet6",ModelPartBuilder.create()
            .uv(326,58).cuboid(-1.0f,-1.0f,-3.0f,2,2,6),ModelTransform.of(-6.26f,-1.26f,-12.71f,-0.12217f,0.0f,0.12217f));
        head.addChild("facet7",ModelPartBuilder.create()
            .uv(326,58).cuboid(-1.0f,-1.0f,-3.0f,2,2,6),ModelTransform.of(6.26f,-1.26f,-12.71f,-0.12217f,0.0f,-0.12217f));
        head.addChild("facet8",ModelPartBuilder.create()
            .uv(166,58).cuboid(-2.0f,-2.5f,-2.0f,4,5,4),ModelTransform.of(-7.41f,5.92f,-13.405f,-0.34836f,0.0f,1.50984f));
        head.addChild("facet9",ModelPartBuilder.create()
            .uv(166,58).cuboid(-2.0f,-2.5f,-2.0f,4,5,4),ModelTransform.of(7.41f,5.92f,-13.405f,-0.34836f,0.0f,-1.50984f));
        head.addChild("facet10",ModelPartBuilder.create()
            .uv(130,58).cuboid(-1.5f,-3.5f,-1.5f,3,7,3),ModelTransform.of(-10.195f,2.5946f,-14.905f,0.2033f,0.0f,-0.18734f));
        head.addChild("facet11",ModelPartBuilder.create()
            .uv(130,58).cuboid(-1.5f,-3.5f,-1.5f,3,7,3),ModelTransform.of(10.195f,2.5946f,-14.905f,0.2033f,0.0f,0.18734f));
        head.addChild("facet12",ModelPartBuilder.create()
            .uv(34,69).cuboid(-1.0f,-2.5f,-1.0f,2,5,2),ModelTransform.of(-10.61f,-3.163f,-16.22f,0.24958f,0.0f,0.10387f));
        head.addChild("facet13",ModelPartBuilder.create()
            .uv(34,69).cuboid(-1.0f,-2.5f,-1.0f,2,5,2),ModelTransform.of(10.61f,-3.163f,-16.22f,0.24958f,0.0f,-0.10387f));
        head.addChild("facet14",ModelPartBuilder.create()
            .uv(166,69).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(-9.835f,-6.2326f,-17.185f,0.38125f,0.0f,0.60882f));
        head.addChild("facet15",ModelPartBuilder.create()
            .uv(166,69).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(9.835f,-6.2326f,-17.185f,0.38125f,0.0f,-0.60882f));
        head.addChild("facet16",ModelPartBuilder.create()
            .uv(86,69).cuboid(-2.0f,-1.0f,-2.0f,4,2,4),ModelTransform.of(-9.92f,3.2088f,-14.82f,-0.20944f,0.0f,-0.17453f));
        head.addChild("facet17",ModelPartBuilder.create()
            .uv(86,69).cuboid(-2.0f,-1.0f,-2.0f,4,2,4),ModelTransform.of(9.92f,3.2088f,-14.82f,-0.20944f,0.0f,0.17453f));
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet18",ModelPartBuilder.create()
            .uv(342,58).cuboid(-1.5f,-2.5f,-1.5f,3,5,3),ModelTransform.of(0f,2.92f,14.11f,0.50615f,0.0f,0.0f));
        root.addChild("front",ModelPartBuilder.create()
            .uv(416,0).cuboid(-3.0f,-1f,-3.5f,6,13,7)
            .uv(274,40).cuboid(-3.0f,9f,-3.82f,6,5,7,new Dilation(0.03125f,0.0f,0.0f))
            .uv(142,58).cuboid(-2.88f,11.16f,-4.28f,3,3,7)
            .uv(142,58).cuboid(-0.12f,11.16f,-4.28f,3,3,7,new Dilation(0.0f,0.03125f,0.03125f))
            .uv(82,40).cuboid(-3.5f,2.52f,-4.0f,7,8,8)
            .uv(182,58).cuboid(-3.5f,9f,-4.0f,7,1,8,new Dilation(0.03125f,0.03125f,0.03125f)),ModelTransform.NONE);
        root.addChild("hind",ModelPartBuilder.create()
            .uv(112,40).cuboid(-2.5f,-1f,-3.0f,5,10,6)
            .uv(444,40).cuboid(-2.5f,6f,-3.32f,5,5,6,new Dilation(0.03125f,0.0f,0.0f))
            .uv(212,58).cuboid(-2.65f,8.16f,-3.78f,3,3,6)
            .uv(212,58).cuboid(-0.35f,8.16f,-3.78f,3,3,6,new Dilation(0.0f,0.03125f,0.03125f))
            .uv(300,40).cuboid(-3.0f,2.52f,-3.5f,6,5,7)
            .uv(354,58).cuboid(-3.0f,6f,-3.5f,6,1,7,new Dilation(0.03125f,0.03125f,0.03125f)),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(0,58).cuboid(-7.5f,-4f,-16.8f,15,2,9),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(84,0).cuboid(-9.71f,-6.34f,-10.0f,3,11,20)
            .uv(84,0).cuboid(6.71f,-6.34f,-10.0f,3,11,20),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(210,40).cuboid(-4.0f,3.16f,-4.5f,8,5,9),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(326,40).cuboid(-9.5f,-8.36f,-3.87f,19,2,10)
            .uv(230,58).cuboid(-4.0f,-8.86f,-2.87f,8,1,8)
            .uv(380,58).cuboid(-3.5f,-9.24f,-2.37f,7,1,7)
            .uv(170,69).cuboid(-1.5f,-10.16f,-3.87f,3,1,2)
            .uv(134,40).cuboid(-9.55f,-7.86f,-2.37f,1,9,7)
            .uv(134,40).cuboid(8.55f,-7.86f,-2.37f,1,9,7)
            .uv(268,40).cuboid(-9.9f,-7.86f,0.13f,1,11,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(268,40).cuboid(8.9f,-7.86f,0.13f,1,11,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(102,69).cuboid(-10.1f,0.14f,-0.37f,1,2,3)
            .uv(102,69).cuboid(9.1f,0.14f,-0.37f,1,2,3)
            .uv(162,58).cuboid(-9.88f,-7.64f,4.13f,1,9,1)
            .uv(162,58).cuboid(8.88f,-7.64f,4.13f,1,9,1),ModelTransform.NONE);
        saddle.addChild("facet19",ModelPartBuilder.create()
            .uv(110,69).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-8.61f,5.13f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet20",ModelPartBuilder.create()
            .uv(146,69).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-8.71f,-2.87f,0.24435f,0.0f,0.0f));
        body.addChild("facet21",ModelPartBuilder.create()
            .uv(392,0).cuboid(-1.5f,-6.5f,-4.5f,3,13,9),ModelTransform.of(-9.15f,-2.08f,-8.72f,0.0f,0.0f,-0.10472f));
        body.addChild("facet22",ModelPartBuilder.create()
            .uv(392,0).cuboid(-1.5f,-6.5f,-4.5f,3,13,9),ModelTransform.of(9.15f,-2.08f,-8.72f,0.0f,0.0f,0.10472f));
        head.addChild("facet23",ModelPartBuilder.create()
            .uv(262,58).cuboid(-4.5f,-1.5f,-3.0f,9,3,6),ModelTransform.of(0f,-1.86f,-15.63f,-0.15708f,0.0f,0.0f));
        head.addChild("facet24",ModelPartBuilder.create()
            .uv(42,69).cuboid(-1.5f,-1.0f,-2.5f,3,2,5),ModelTransform.of(0f,-2.52f,-15.88f,-0.15708f,0.0f,0.0f));
        body.addChild("facet25",ModelPartBuilder.create()
            .uv(408,58).cuboid(-8.0f,-2.5f,-1.5f,16,5,3,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-5.02f,7.46f,-0.13963f,0.0f,0.0f));
        body.addChild("facet26",ModelPartBuilder.create()
            .uv(446,58).cuboid(-7.5f,-2.5f,-1.5f,15,5,3,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-4.62f,9.83f,-0.13963f,0.0f,0.0f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(0,69).cuboid(-7.0f,-2.5f,-1.5f,14,5,3),ModelTransform.of(0f,-4.22f,12.2f,-0.13963f,0.0f,0.0f));
        head.addChild("facet28",ModelPartBuilder.create()
            .uv(184,40).cuboid(-2.0f,-3.0f,-4.5f,4,6,9),ModelTransform.of(-6.2f,6.0f,-5f,-0.15708f,0.0f,-0.22689f));
        head.addChild("facet29",ModelPartBuilder.create()
            .uv(184,40).cuboid(-2.0f,-3.0f,-4.5f,4,6,9),ModelTransform.of(6.2f,6.0f,-5f,-0.15708f,0.0f,0.22689f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(484,0).cuboid(-2.5f,-5.0f,-4.0f,5,10,8,new Dilation(-0.3250f,-0.3000f,-0.3600f)),ModelTransform.of(-7.49f,0.26f,-7.54f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(484,0).cuboid(-2.5f,-5.0f,-4.0f,5,10,8,new Dilation(-0.3250f,-0.3000f,-0.3600f)),ModelTransform.of(7.49f,0.26f,-7.54f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet34",ModelPartBuilder.create()
            .uv(0,40).cuboid(-2.5f,-5.0f,-4.0f,5,10,8,new Dilation(-0.3250f,-0.3000f,-0.3600f)),ModelTransform.of(-7.44f,0.54f,8.32f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet35",ModelPartBuilder.create()
            .uv(0,40).cuboid(-2.5f,-5.0f,-4.0f,5,10,8,new Dilation(-0.3250f,-0.3000f,-0.3600f)),ModelTransform.of(7.44f,0.54f,8.32f,-0.22689f,0.15708f,-0.19199f));
        body.addChild("facet36",ModelPartBuilder.create()
            .uv(48,58).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(-0.1700f,-0.7500f,-0.1500f)),ModelTransform.of(-9.8f,-1.82f,-8.32f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet37",ModelPartBuilder.create()
            .uv(48,58).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(-0.1700f,-0.7500f,-0.1500f)),ModelTransform.of(9.8f,-1.82f,-8.32f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet38",ModelPartBuilder.create()
            .uv(64,58).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(-9.8f,0.14f,-5.59f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet39",ModelPartBuilder.create()
            .uv(64,58).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(9.8f,0.14f,-5.59f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet40",ModelPartBuilder.create()
            .uv(48,58).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(0.125f,0.0f,0.0f)),ModelTransform.of(-9.8f,2.1f,-2.86f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet41",ModelPartBuilder.create()
            .uv(48,58).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(-0.1700f,-0.7500f,-0.1500f)),ModelTransform.of(9.8f,2.1f,-2.86f,-0.27925f,0.13963f,0.19199f));
        head.addChild("facet42",ModelPartBuilder.create()
            .uv(244,40).cuboid(-1.5f,-2.5f,-4.5f,3,5,9),ModelTransform.of(-6.79f,3.49f,-4.91f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet43",ModelPartBuilder.create()
            .uv(244,40).cuboid(-1.5f,-2.5f,-4.5f,3,5,9),ModelTransform.of(6.79f,3.49f,-4.91f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(6.925f,1.12f,-12.53f,0f,-1.5708f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(292,58).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(58,69).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.705f,-2.55f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(72,69).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.705f,-2.55f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2.0f; socket.yScale=1.18f; socket.zScale=0.18f;
        return model;
    }
}
