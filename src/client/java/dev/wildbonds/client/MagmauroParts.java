package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class MagmauroParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-8.0f,-6.56f,-13.0f,16,14,26)
            .uv(250,0).cuboid(-7.5f,3.91f,-11.5f,15,5,19,new Dilation(0.03125f,0.0f,0.0f))
            .uv(384,58).cuboid(-1.5f,-11.83f,-11.76f,3,1,3)
            .uv(384,58).cuboid(-1.5f,-11.83f,-7.76f,3,1,3)
            .uv(384,58).cuboid(-1.5f,-11.83f,7.24f,3,1,3)
            .uv(384,58).cuboid(-1.5f,-11.83f,10.24f,3,1,3),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(130,0).cuboid(-9.0f,-8.0f,-6.0f,18,16,12),ModelTransform.of(0f,0.22f,-8f,0.12217f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(318,0).cuboid(-7.5f,-6.5f,-4.5f,15,13,9),ModelTransform.of(0f,0.69f,9f,-0.08727f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(190,0).cuboid(-7.0f,-3.21f,-15.95f,14,12,16)
            .uv(392,0).cuboid(-6.5f,-1.52f,-18.61f,13,10,8)
            .uv(94,40).cuboid(-5.0f,0.3f,-20.65f,10,8,7)
            .uv(478,40).cuboid(-5.5f,1.29f,-22.0f,11,6,4)
            .uv(396,58).cuboid(-3.83f,2.58f,-22.47f,2,3,1)
            .uv(396,58).cuboid(1.83f,2.58f,-22.47f,2,3,1)
            .uv(322,40).cuboid(-6.0f,7.27f,-20.8f,12,3,8)
            .uv(434,0).cuboid(-3.0f,-4.5f,-15.31f,6,4,14),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet2",ModelPartBuilder.create()
            .uv(198,58).cuboid(-2.5f,-2.5f,-1.5f,5,5,3),ModelTransform.of(-7.26f,-1.77f,-4.29f,0.06981f,0.0f,-0.71558f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet3",ModelPartBuilder.create()
            .uv(198,58).cuboid(-2.5f,-2.5f,-1.5f,5,5,3),ModelTransform.of(7.26f,-1.77f,-4.29f,0.06981f,0.0f,0.71558f));
        earR.addChild("facet4",ModelPartBuilder.create()
            .uv(402,58).cuboid(-1.5f,-1.5f,-0.5f,3,3,1),ModelTransform.of(-7.83f,-1.84f,-5.43f,0.06981f,0.0f,-0.71558f));
        earL.addChild("facet5",ModelPartBuilder.create()
            .uv(402,58).cuboid(-1.5f,-1.5f,-0.5f,3,3,1),ModelTransform.of(7.83f,-1.84f,-5.43f,0.06981f,0.0f,0.71558f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        head.addChild("facet6",ModelPartBuilder.create()
            .uv(214,58).cuboid(-1.0f,-1.0f,-3.0f,2,2,6),ModelTransform.of(-6.26f,-1.26f,-12.71f,-0.12217f,0.0f,0.12217f));
        head.addChild("facet7",ModelPartBuilder.create()
            .uv(214,58).cuboid(-1.0f,-1.0f,-3.0f,2,2,6),ModelTransform.of(6.26f,-1.26f,-12.71f,-0.12217f,0.0f,-0.12217f));
        head.addChild("facet8",ModelPartBuilder.create()
            .uv(70,58).cuboid(-2.0f,-2.5f,-2.0f,4,5,4),ModelTransform.of(-7.41f,5.92f,-13.405f,-0.34836f,0.0f,1.50984f));
        head.addChild("facet9",ModelPartBuilder.create()
            .uv(70,58).cuboid(-2.0f,-2.5f,-2.0f,4,5,4),ModelTransform.of(7.41f,5.92f,-13.405f,-0.34836f,0.0f,-1.50984f));
        head.addChild("facet10",ModelPartBuilder.create()
            .uv(0,58).cuboid(-1.5f,-3.5f,-1.5f,3,7,3),ModelTransform.of(-10.195f,2.5946f,-14.905f,0.2033f,0.0f,-0.18734f));
        head.addChild("facet11",ModelPartBuilder.create()
            .uv(0,58).cuboid(-1.5f,-3.5f,-1.5f,3,7,3),ModelTransform.of(10.195f,2.5946f,-14.905f,0.2033f,0.0f,0.18734f));
        head.addChild("facet12",ModelPartBuilder.create()
            .uv(310,58).cuboid(-1.0f,-2.5f,-1.0f,2,5,2),ModelTransform.of(-10.61f,-3.163f,-16.22f,0.24958f,0.0f,0.10387f));
        head.addChild("facet13",ModelPartBuilder.create()
            .uv(310,58).cuboid(-1.0f,-2.5f,-1.0f,2,5,2),ModelTransform.of(10.61f,-3.163f,-16.22f,0.24958f,0.0f,-0.10387f));
        head.addChild("facet14",ModelPartBuilder.create()
            .uv(430,58).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(-9.835f,-6.2326f,-17.185f,0.38125f,0.0f,0.60882f));
        head.addChild("facet15",ModelPartBuilder.create()
            .uv(430,58).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(9.835f,-6.2326f,-17.185f,0.38125f,0.0f,-0.60882f));
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet16",ModelPartBuilder.create()
            .uv(230,58).cuboid(-1.5f,-2.5f,-1.5f,3,5,3),ModelTransform.of(0f,2.92f,14.11f,0.50615f,0.0f,0.0f));
        root.addChild("front",ModelPartBuilder.create()
            .uv(366,0).cuboid(-3.0f,-1f,-3.5f,6,13,7)
            .uv(192,40).cuboid(-3.0f,9f,-3.82f,6,5,7,new Dilation(0.03125f,0.0f,0.0f))
            .uv(12,58).cuboid(-2.88f,11.16f,-4.28f,3,3,7)
            .uv(12,58).cuboid(-0.12f,11.16f,-4.28f,3,3,7,new Dilation(0.0f,0.03125f,0.03125f))
            .uv(26,40).cuboid(-3.5f,2.52f,-4.0f,7,8,8)
            .uv(86,58).cuboid(-3.5f,9f,-4.0f,7,1,8,new Dilation(0.03125f,0.03125f,0.03125f)),ModelTransform.NONE);
        root.addChild("hind",ModelPartBuilder.create()
            .uv(56,40).cuboid(-2.5f,-1f,-3.0f,5,10,6)
            .uv(362,40).cuboid(-2.5f,6f,-3.32f,5,5,6,new Dilation(0.03125f,0.0f,0.0f))
            .uv(116,58).cuboid(-2.65f,8.16f,-3.78f,3,3,6)
            .uv(116,58).cuboid(-0.35f,8.16f,-3.78f,3,3,6,new Dilation(0.0f,0.03125f,0.03125f))
            .uv(218,40).cuboid(-3.0f,2.52f,-3.5f,6,5,7)
            .uv(242,58).cuboid(-3.0f,6f,-3.5f,6,1,7,new Dilation(0.03125f,0.03125f,0.03125f)),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(384,40).cuboid(-7.5f,-4f,-16.8f,15,2,9),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(84,0).cuboid(-9.71f,-6.34f,-10.0f,3,11,20)
            .uv(84,0).cuboid(6.71f,-6.34f,-10.0f,3,11,20),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(128,40).cuboid(-4.0f,3.16f,-4.5f,8,5,9),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(244,40).cuboid(-9.5f,-8.36f,-3.87f,19,2,10)
            .uv(134,58).cuboid(-4.0f,-8.86f,-2.87f,8,1,8)
            .uv(268,58).cuboid(-3.5f,-9.24f,-2.37f,7,1,7)
            .uv(434,58).cuboid(-1.5f,-10.16f,-3.87f,3,1,2)
            .uv(78,40).cuboid(-9.55f,-7.86f,-2.37f,1,9,7)
            .uv(78,40).cuboid(8.55f,-7.86f,-2.37f,1,9,7)
            .uv(186,40).cuboid(-9.9f,-7.86f,0.13f,1,11,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(186,40).cuboid(8.9f,-7.86f,0.13f,1,11,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(350,58).cuboid(-10.1f,0.14f,-0.37f,1,2,3)
            .uv(350,58).cuboid(9.1f,0.14f,-0.37f,1,2,3)
            .uv(32,58).cuboid(-9.88f,-7.64f,4.13f,1,9,1)
            .uv(32,58).cuboid(8.88f,-7.64f,4.13f,1,9,1),ModelTransform.NONE);
        saddle.addChild("facet17",ModelPartBuilder.create()
            .uv(358,58).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-8.61f,5.13f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet18",ModelPartBuilder.create()
            .uv(410,58).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-8.71f,-2.87f,0.24435f,0.0f,0.0f));
        head.addChild("facet19",ModelPartBuilder.create()
            .uv(296,58).cuboid(-2.0f,-2.5f,-1.5f,4,5,3),ModelTransform.of(0f,-3.56f,-13.93f,-0.31416f,0.0f,0.0f));
        head.addChild("facet20",ModelPartBuilder.create()
            .uv(444,58).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(0f,-4.42f,-15.17f,-0.31416f,0.0f,0.0f));
        head.addChild("facet21",ModelPartBuilder.create()
            .uv(166,58).cuboid(-2.0f,-3.0f,-1.5f,4,6,3),ModelTransform.of(0f,-3.97f,-10.55f,-0.31416f,0.0f,0.0f));
        head.addChild("facet22",ModelPartBuilder.create()
            .uv(444,58).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(0f,-5.31f,-11.79f,-0.31416f,0.0f,0.0f));
        head.addChild("facet23",ModelPartBuilder.create()
            .uv(36,58).cuboid(-2.0f,-3.5f,-1.5f,4,7,3),ModelTransform.of(0f,-4.38f,-7.17f,-0.31416f,0.0f,0.0f));
        head.addChild("facet24",ModelPartBuilder.create()
            .uv(444,58).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(0f,-6.2f,-8.41f,-0.31416f,0.0f,0.0f));
        head.addChild("facet25",ModelPartBuilder.create()
            .uv(432,40).cuboid(-2.0f,-4.0f,-1.5f,4,8,3),ModelTransform.of(0f,-4.79f,-3.79f,-0.31416f,0.0f,0.0f));
        head.addChild("facet26",ModelPartBuilder.create()
            .uv(444,58).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(0f,-7.09f,-5.03f,-0.31416f,0.0f,0.0f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(50,58).cuboid(-3.0f,-3.0f,-2.0f,6,6,4),ModelTransform.of(0f,-8.31f,-11f,-0.31416f,0.0f,0.0f));
        body.addChild("facet28",ModelPartBuilder.create()
            .uv(50,58).cuboid(-3.0f,-3.0f,-2.0f,6,6,4,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-8.31f,-7f,-0.31416f,0.0f,0.0f));
        body.addChild("facet29",ModelPartBuilder.create()
            .uv(50,58).cuboid(-3.0f,-3.0f,-2.0f,6,6,4),ModelTransform.of(0f,-8.31f,8f,-0.31416f,0.0f,0.0f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(50,58).cuboid(-3.0f,-3.0f,-2.0f,6,6,4,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-8.31f,11f,-0.31416f,0.0f,0.0f));
        var veil=root.addChild("veil",ModelPartBuilder.create(),ModelTransform.NONE);
        veil.addChild("facet31",ModelPartBuilder.create()
            .uv(346,58).cuboid(-0.5f,-2.5f,-0.5f,1,5,1),ModelTransform.of(-8.015f,6.685f,-6.735f,0.21564f,0.0f,0.68086f));
        veil.addChild("facet32",ModelPartBuilder.create()
            .uv(346,58).cuboid(-0.5f,-2.5f,-0.5f,1,5,1),ModelTransform.of(8.015f,6.685f,-6.735f,0.21564f,0.0f,-0.68086f));
        veil.addChild("facet33",ModelPartBuilder.create()
            .uv(380,58).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(-9.78f,9.905f,-5.46f,0.46711f,0.0f,0.25492f));
        veil.addChild("facet34",ModelPartBuilder.create()
            .uv(380,58).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(9.78f,9.905f,-5.46f,0.46711f,0.0f,-0.25492f));
        veil.addChild("facet35",ModelPartBuilder.create()
            .uv(346,58).cuboid(-0.5f,-2.5f,-0.5f,1,5,1),ModelTransform.of(-8.015f,6.685f,-4.735f,0.21564f,0.0f,0.68086f));
        veil.addChild("facet36",ModelPartBuilder.create()
            .uv(346,58).cuboid(-0.5f,-2.5f,-0.5f,1,5,1),ModelTransform.of(8.015f,6.685f,-4.735f,0.21564f,0.0f,-0.68086f));
        veil.addChild("facet37",ModelPartBuilder.create()
            .uv(380,58).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(-9.78f,9.905f,-3.46f,0.46711f,0.0f,0.25492f));
        veil.addChild("facet38",ModelPartBuilder.create()
            .uv(380,58).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(9.78f,9.905f,-3.46f,0.46711f,0.0f,-0.25492f));
        veil.addChild("facet39",ModelPartBuilder.create()
            .uv(346,58).cuboid(-0.5f,-2.5f,-0.5f,1,5,1),ModelTransform.of(-8.015f,6.685f,-2.735f,0.21564f,0.0f,0.68086f));
        veil.addChild("facet40",ModelPartBuilder.create()
            .uv(346,58).cuboid(-0.5f,-2.5f,-0.5f,1,5,1),ModelTransform.of(8.015f,6.685f,-2.735f,0.21564f,0.0f,-0.68086f));
        veil.addChild("facet41",ModelPartBuilder.create()
            .uv(380,58).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(-9.78f,9.905f,-1.46f,0.46711f,0.0f,0.25492f));
        veil.addChild("facet42",ModelPartBuilder.create()
            .uv(380,58).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(9.78f,9.905f,-1.46f,0.46711f,0.0f,-0.25492f));
        body.addChild("facet43",ModelPartBuilder.create()
            .uv(474,0).cuboid(-2.5f,-5.0f,-4.0f,5,10,8,new Dilation(-0.3250f,-0.3000f,-0.3600f)),ModelTransform.of(-7.49f,0.26f,-7.54f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet44",ModelPartBuilder.create()
            .uv(474,0).cuboid(-2.5f,-5.0f,-4.0f,5,10,8,new Dilation(-0.3250f,-0.3000f,-0.3600f)),ModelTransform.of(7.49f,0.26f,-7.54f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet47",ModelPartBuilder.create()
            .uv(0,40).cuboid(-2.5f,-5.0f,-4.0f,5,10,8,new Dilation(-0.3250f,-0.3000f,-0.3600f)),ModelTransform.of(-7.44f,0.54f,8.32f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet48",ModelPartBuilder.create()
            .uv(0,40).cuboid(-2.5f,-5.0f,-4.0f,5,10,8,new Dilation(-0.3250f,-0.3000f,-0.3600f)),ModelTransform.of(7.44f,0.54f,8.32f,-0.22689f,0.15708f,-0.19199f));
        body.addChild("facet49",ModelPartBuilder.create()
            .uv(446,40).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(-0.1700f,-0.7500f,-0.1500f)),ModelTransform.of(-9.8f,-1.82f,-8.32f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet50",ModelPartBuilder.create()
            .uv(446,40).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(-0.1700f,-0.7500f,-0.1500f)),ModelTransform.of(9.8f,-1.82f,-8.32f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet51",ModelPartBuilder.create()
            .uv(462,40).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(-9.8f,0.14f,-5.59f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet52",ModelPartBuilder.create()
            .uv(462,40).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(9.8f,0.14f,-5.59f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet53",ModelPartBuilder.create()
            .uv(446,40).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(0.125f,0.0f,0.0f)),ModelTransform.of(-9.8f,2.1f,-2.86f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet54",ModelPartBuilder.create()
            .uv(446,40).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(-0.1700f,-0.7500f,-0.1500f)),ModelTransform.of(9.8f,2.1f,-2.86f,-0.27925f,0.13963f,0.19199f));
        head.addChild("facet55",ModelPartBuilder.create()
            .uv(162,40).cuboid(-1.5f,-2.5f,-4.5f,3,5,9),ModelTransform.of(-6.79f,3.49f,-4.91f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet56",ModelPartBuilder.create()
            .uv(162,40).cuboid(-1.5f,-2.5f,-4.5f,3,5,9),ModelTransform.of(6.79f,3.49f,-4.91f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(6.925f,1.12f,-12.53f,0f,-1.5708f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(180,58).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(318,58).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.705f,-2.55f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(332,58).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.705f,-2.55f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2.0f; socket.yScale=1.18f; socket.zScale=0.18f;
        return model;
    }
}
