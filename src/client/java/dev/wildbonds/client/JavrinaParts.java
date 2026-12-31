package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class JavrinaParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-5.0f,-17.34f,-8.68f,10,10,16)
            .uv(142,0).cuboid(-4.0f,-9.48f,-6.68f,8,3,12),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(78,0).cuboid(-5.5f,-5.0f,-3.0f,11,10,6),ModelTransform.of(0f,-12.66f,-5.96f,0.06981f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(182,0).cuboid(-5.5f,-4.5f,-3.0f,11,9,6),ModelTransform.of(0f,-12.53f,4.76f,-0.08727f,0.0f,0.0f));
        root.addChild("armor",ModelPartBuilder.create()
            .uv(52,0).cuboid(-6.59f,-17.0f,-6.18f,2,7,11)
            .uv(52,0).cuboid(4.59f,-17.0f,-6.18f,2,7,11),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(246,0).cuboid(-6.0f,-18.19f,-5.68f,12,2,10)
            .uv(432,0).cuboid(-4.0f,-18.69f,-4.68f,8,1,8)
            .uv(0,26).cuboid(-3.5f,-19.07f,-4.18f,7,1,7)
            .uv(328,26).cuboid(-1.5f,-19.99f,-5.68f,3,1,2,new Dilation(0.0625f,0.0f,0.0f))
            .uv(216,0).cuboid(-6.05f,-17.69f,-4.18f,1,6,7)
            .uv(216,0).cuboid(5.05f,-17.69f,-4.18f,1,6,7)
            .uv(426,0).cuboid(-6.4f,-17.69f,-1.68f,1,8,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(426,0).cuboid(5.4f,-17.69f,-1.68f,1,8,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(248,26).cuboid(-6.6f,-12.69f,-2.18f,1,2,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(248,26).cuboid(5.6f,-12.69f,-2.18f,1,2,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(120,26).cuboid(-6.38f,-17.47f,2.32f,1,6,1)
            .uv(120,26).cuboid(5.38f,-17.47f,2.32f,1,6,1),ModelTransform.NONE);
        saddle.addChild("facet2",ModelPartBuilder.create()
            .uv(256,26).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-18.44f,3.32f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet3",ModelPartBuilder.create()
            .uv(294,26).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-18.54f,-4.68f,0.24435f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(112,0).cuboid(-3.5f,-11.32f,-11.27f,7,8,8)
            .uv(172,26).cuboid(-2.5f,-5.22f,-13.85f,5,3,3)
            .uv(352,26).cuboid(-1.675f,-4.5f,-14.09f,1,1,1)
            .uv(352,26).cuboid(0.675f,-4.5f,-14.09f,1,1,1)
            .uv(290,0).cuboid(-2.0f,-13.2f,-10.16f,4,4,8),ModelTransform.NONE);
        head.addChild("facet4",ModelPartBuilder.create()
            .uv(314,0).cuboid(-3.0f,-3.0f,-3.0f,6,6,6),ModelTransform.of(0f,-4.4f,-10.1f,0.36652f,0.0f,0.0f));
        head.addChild("facet5",ModelPartBuilder.create()
            .uv(188,26).cuboid(-1.5f,-1.5f,-1.5f,3,3,3),ModelTransform.of(0f,-0.96f,-10.63f,0.24435f,0.0f,0.0f));
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet6",ModelPartBuilder.create()
            .uv(200,26).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(-4.31f,-8.36f,-5.33f,-0.12217f,0.0f,-0.66323f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet7",ModelPartBuilder.create()
            .uv(200,26).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(4.31f,-8.36f,-5.33f,-0.12217f,0.0f,0.66323f));
        earR.addChild("facet8",ModelPartBuilder.create()
            .uv(338,26).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(-4.43f,-8.9f,-6.08f,-0.12217f,0.0f,-0.66323f));
        earL.addChild("facet9",ModelPartBuilder.create()
            .uv(338,26).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(4.43f,-8.9f,-6.08f,-0.12217f,0.0f,0.66323f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        root.addChild("front",ModelPartBuilder.create()
            .uv(232,0).cuboid(-0.5f,-0.44f,-0.59f,3,9,4)
            .uv(210,26).cuboid(-0.5f,5.59f,-0.09f,3,3,3,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(222,26).cuboid(-0.5f,8f,-0.92f,3,2,4,new Dilation(0.0625f,0.0f,0.0f))
            .uv(344,26).cuboid(0.5f,8.08f,-1.27f,1,2,1),ModelTransform.NONE);
        root.addChild("hind",ModelPartBuilder.create()
            .uv(232,0).cuboid(-0.5f,-0.44f,-0.59f,3,9,4)
            .uv(210,26).cuboid(-0.5f,5.59f,-0.09f,3,3,3,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(222,26).cuboid(-0.5f,8f,-0.92f,3,2,4,new Dilation(0.0625f,0.0f,0.0f))
            .uv(344,26).cuboid(0.5f,8.08f,-1.27f,1,2,1),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(28,26).cuboid(-3.5f,-11.91f,-11.2f,7,2,6,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(54,26).cuboid(-1.0f,3f,-1.1f,4,3,5),ModelTransform.NONE);
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet10",ModelPartBuilder.create()
            .uv(278,26).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(0f,-14.15f,7.6f,0.27925f,0.0f,0.0f));
        tail.addChild("facet11",ModelPartBuilder.create()
            .uv(188,26).cuboid(-1.5f,-1.5f,-1.5f,3,3,3),ModelTransform.of(0f,-12.89f,8.6f,0.13963f,0.0f,0.0f));
        head.addChild("facet12",ModelPartBuilder.create()
            .uv(286,26).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(-3.62f,-2.375f,-11.62f,-0.48075f,0.0f,1.44189f));
        head.addChild("facet13",ModelPartBuilder.create()
            .uv(286,26).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(3.62f,-2.375f,-11.62f,-0.48075f,0.0f,-1.44189f));
        head.addChild("facet14",ModelPartBuilder.create()
            .uv(314,26).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(-5.32f,-3.552f,-12.785f,0.31495f,0.0f,-0.25331f));
        head.addChild("facet15",ModelPartBuilder.create()
            .uv(314,26).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(5.32f,-3.552f,-12.785f,0.31495f,0.0f,0.25331f));
        head.addChild("facet16",ModelPartBuilder.create()
            .uv(348,26).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(-5.32f,-5.867f,-13.505f,0.25308f,0.0f,0.3486f));
        head.addChild("facet17",ModelPartBuilder.create()
            .uv(348,26).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(5.32f,-5.867f,-13.505f,0.25308f,0.0f,-0.3486f));
        head.addChild("facet18",ModelPartBuilder.create()
            .uv(464,0).cuboid(-1.5f,-3.0f,-1.5f,3,6,3),ModelTransform.of(-3.4f,-12.405f,-6.0f,-0.34498f,0.0f,-0.52717f));
        head.addChild("facet19",ModelPartBuilder.create()
            .uv(464,0).cuboid(-1.5f,-3.0f,-1.5f,3,6,3),ModelTransform.of(3.4f,-12.405f,-6.0f,-0.34498f,0.0f,0.52717f));
        head.addChild("facet20",ModelPartBuilder.create()
            .uv(124,26).cuboid(-1.0f,-2.5f,-1.0f,2,5,2),ModelTransform.of(-5.805f,-13.905f,-3.0f,0.97621f,0.0f,0.83771f));
        head.addChild("facet21",ModelPartBuilder.create()
            .uv(124,26).cuboid(-1.0f,-2.5f,-1.0f,2,5,2),ModelTransform.of(5.805f,-13.905f,-3.0f,0.97621f,0.0f,-0.83771f));
        head.addChild("facet22",ModelPartBuilder.create()
            .uv(318,26).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(-6.905f,-11.445f,-1.365f,-0.23014f,0.0f,0.06102f));
        head.addChild("facet23",ModelPartBuilder.create()
            .uv(318,26).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(6.905f,-11.445f,-1.365f,-0.23014f,0.0f,-0.06102f));
        body.addChild("facet24",ModelPartBuilder.create()
            .uv(132,26).cuboid(-1.5f,-2.0f,-1.5f,3,4,3),ModelTransform.of(0f,-18.22f,-7.0f,-0.41888f,0.0f,0.0f));
        body.addChild("facet25",ModelPartBuilder.create()
            .uv(322,26).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(0f,-20.22f,-6.1f,-0.41888f,0.0f,0.0f));
        body.addChild("facet26",ModelPartBuilder.create()
            .uv(132,26).cuboid(-1.5f,-2.0f,-1.5f,3,4,3,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-17.82f,-4.8f,-0.41888f,0.0f,0.0f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(322,26).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(0f,-19.82f,-3.9f,-0.41888f,0.0f,0.0f));
        body.addChild("facet28",ModelPartBuilder.create()
            .uv(236,26).cuboid(-1.5f,-1.5f,-1.5f,3,3,3),ModelTransform.of(0f,-16.92f,-2.6f,-0.41888f,0.0f,0.0f));
        body.addChild("facet29",ModelPartBuilder.create()
            .uv(322,26).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(0f,-18.42f,-1.7f,-0.41888f,0.0f,0.0f));
        head.addChild("facet30",ModelPartBuilder.create()
            .uv(370,0).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(-3.03f,-3.5f,-7.71f,-0.13963f,0.0f,-0.27925f));
        head.addChild("facet31",ModelPartBuilder.create()
            .uv(370,0).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(3.03f,-3.5f,-7.71f,-0.13963f,0.0f,0.27925f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(338,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(-4.49f,-12.54f,-5.32f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet33",ModelPartBuilder.create()
            .uv(338,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(4.49f,-12.54f,-5.32f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet36",ModelPartBuilder.create()
            .uv(354,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(-4.44f,-12.34f,4.44f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet37",ModelPartBuilder.create()
            .uv(354,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(4.44f,-12.34f,4.44f,-0.22689f,0.15708f,-0.19199f));
        body.addChild("facet40",ModelPartBuilder.create()
            .uv(410,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5),ModelTransform.of(-2.75f,-10.04f,-8.24f,0.33161f,-0.20944f,-0.22689f));
        body.addChild("facet41",ModelPartBuilder.create()
            .uv(410,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5),ModelTransform.of(2.75f,-10.04f,-8.24f,0.33161f,0.20944f,0.22689f));
        body.addChild("facet42",ModelPartBuilder.create()
            .uv(84,26).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(-0.1700f,-0.6000f,-0.1000f)),ModelTransform.of(-6.08f,-13.74f,-5.8f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet43",ModelPartBuilder.create()
            .uv(84,26).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(-0.1700f,-0.6000f,-0.1000f)),ModelTransform.of(6.08f,-13.74f,-5.8f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet44",ModelPartBuilder.create()
            .uv(96,26).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(-6.08f,-12.34f,-4.12f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet45",ModelPartBuilder.create()
            .uv(96,26).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(6.08f,-12.34f,-4.12f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet46",ModelPartBuilder.create()
            .uv(84,26).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(-0.1700f,-0.6000f,-0.1000f)),ModelTransform.of(-6.08f,-10.94f,-2.44f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet47",ModelPartBuilder.create()
            .uv(84,26).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(0.125f,0.0f,0.0f)),ModelTransform.of(6.08f,-10.94f,-2.44f,-0.27925f,0.13963f,0.19199f));
        head.addChild("facet48",ModelPartBuilder.create()
            .uv(108,26).cuboid(-1.0f,-2.0f,-2.0f,2,4,4),ModelTransform.of(-3.26f,-6.92f,-5.59f,0.24435f,-0.12217f,0.15708f));
        head.addChild("facet49",ModelPartBuilder.create()
            .uv(108,26).cuboid(-1.0f,-2.0f,-2.0f,2,4,4),ModelTransform.of(3.26f,-6.92f,-5.59f,0.24435f,0.12217f,-0.15708f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(2.42f,-7.34f,-11.005f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(476,0).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(144,26).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(158,26).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2f; socket.yScale=1.15f; socket.zScale=0.65f;
        return model;
    }
}
