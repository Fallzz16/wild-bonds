package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class PimentaParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-9.0f,-5.79f,-13.0f,18,15,26)
            .uv(134,0).cuboid(-8.0f,7.07f,-11.0f,16,3,22),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(210,0).cuboid(-9.5f,-7.5f,-4.5f,19,15,9),ModelTransform.of(0f,1.39f,-8.58f,0.06981f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(266,0).cuboid(-9.5f,-7.0f,-4.5f,19,14,9),ModelTransform.of(0f,1.52f,8.84f,-0.08727f,0.0f,0.0f));
        root.addChild("armor",ModelPartBuilder.create()
            .uv(88,0).cuboid(-10.59f,-5.45f,-10.5f,2,12,21)
            .uv(88,0).cuboid(8.59f,-5.45f,-10.5f,2,12,21),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(0,41).cuboid(-10.0f,-6.64f,-5.0f,20,2,10)
            .uv(254,41).cuboid(-4.0f,-7.14f,-4.0f,8,1,8)
            .uv(428,41).cuboid(-3.5f,-7.52f,-3.5f,7,1,7)
            .uv(154,53).cuboid(-1.5f,-8.44f,-5.0f,3,1,2)
            .uv(446,0).cuboid(-10.05f,-6.14f,-3.5f,1,8,7)
            .uv(446,0).cuboid(9.05f,-6.14f,-3.5f,1,8,7)
            .uv(60,41).cuboid(-10.4f,-6.14f,-1.0f,1,10,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(60,41).cuboid(9.4f,-6.14f,-1.0f,1,10,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(68,53).cuboid(-10.6f,0.86f,-1.5f,1,2,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(68,53).cuboid(9.6f,0.86f,-1.5f,1,2,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(286,41).cuboid(-10.38f,-5.92f,3.0f,1,8,1)
            .uv(286,41).cuboid(9.38f,-5.92f,3.0f,1,8,1),ModelTransform.NONE);
        saddle.addChild("facet2",ModelPartBuilder.create()
            .uv(76,53).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-6.89f,4f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet3",ModelPartBuilder.create()
            .uv(118,53).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-6.99f,-4f,0.24435f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(322,0).cuboid(-7.0f,-5f,-6.4f,14,11,10)
            .uv(290,41).cuboid(-3.5f,-0.25f,-9.15f,7,5,4)
            .uv(42,53).cuboid(-2.0f,0.2f,-9.96f,4,3,3)
            .uv(164,53).cuboid(-1.44f,0.92f,-10.2f,1,1,1)
            .uv(164,53).cuboid(0.44f,0.92f,-10.2f,1,1,1),ModelTransform.NONE);
        head.addChild("facet4",ModelPartBuilder.create()
            .uv(66,41).cuboid(-2.0f,-3.0f,-3.0f,4,6,6),ModelTransform.of(-5.76f,3.47f,-4.14f,0.0f,0.0f,-0.24435f));
        head.addChild("facet5",ModelPartBuilder.create()
            .uv(66,41).cuboid(-2.0f,-3.0f,-3.0f,4,6,6),ModelTransform.of(5.76f,3.47f,-4.14f,0.0f,0.0f,0.24435f));
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet6",ModelPartBuilder.create()
            .uv(492,41).cuboid(-2.0f,-2.5f,-1.0f,4,5,2),ModelTransform.of(-6.22f,-4.82f,-0.32f,-0.12217f,0.0f,-0.59341f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet7",ModelPartBuilder.create()
            .uv(492,41).cuboid(-2.0f,-2.5f,-1.0f,4,5,2),ModelTransform.of(6.22f,-4.82f,-0.32f,-0.12217f,0.0f,0.59341f));
        earR.addChild("facet8",ModelPartBuilder.create()
            .uv(138,53).cuboid(-1.5f,-1.5f,-0.5f,3,3,1),ModelTransform.of(-6.34f,-5.36f,-1.07f,-0.12217f,0.0f,-0.59341f));
        earL.addChild("facet9",ModelPartBuilder.create()
            .uv(138,53).cuboid(-1.5f,-1.5f,-0.5f,3,3,1),ModelTransform.of(6.34f,-5.36f,-1.07f,-0.12217f,0.0f,0.59341f));
        head.addChild("facet10",ModelPartBuilder.create()
            .uv(98,53).cuboid(-2.5f,-2.0f,-0.5f,5,4,1),ModelTransform.of(-3.58f,-1.1f,-6.38f,0.0f,0.0f,0.41888f));
        head.addChild("facet11",ModelPartBuilder.create()
            .uv(98,53).cuboid(-2.5f,-2.0f,-0.5f,5,4,1),ModelTransform.of(3.58f,-1.1f,-6.38f,0.0f,0.0f,-0.41888f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        var front=root.addChild("front",ModelPartBuilder.create()
            .uv(462,0).cuboid(-3.0f,-0.44f,-3.5f,6,8,7)
            .uv(312,41).cuboid(-3.0f,4.59f,-3.0f,6,3,6,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(140,41).cuboid(-3.5f,6.26f,-4.25f,7,3,8)
            .uv(336,41).cuboid(-3.5f,3.19f,-4.0f,7,1,8),ModelTransform.NONE);
        var frontRight=root.addChild("frontRight",ModelPartBuilder.create(),ModelTransform.of(-1.7f,8.2f,-3.94f,0f,0f,0f));
        frontRight.addChild("facet13",ModelPartBuilder.create()
            .uv(168,53).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        var frontMiddle=root.addChild("frontMiddle",ModelPartBuilder.create(),ModelTransform.of(0.0f,8.2f,-3.94f,0f,0f,0f));
        frontMiddle.addChild("facet15",ModelPartBuilder.create()
            .uv(168,53).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        var frontLeft=root.addChild("frontLeft",ModelPartBuilder.create(),ModelTransform.of(1.7f,8.2f,-3.94f,0f,0f,0f));
        frontLeft.addChild("facet17",ModelPartBuilder.create()
            .uv(168,53).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        root.addChild("hind",ModelPartBuilder.create()
            .uv(462,0).cuboid(-3.0f,-0.44f,-3.5f,6,8,7)
            .uv(312,41).cuboid(-3.0f,4.59f,-3.0f,6,3,6,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(140,41).cuboid(-3.5f,6.26f,-4.25f,7,3,8)
            .uv(336,41).cuboid(-3.5f,3.19f,-4.0f,7,1,8),ModelTransform.NONE);
        var hindRight=root.addChild("hindRight",ModelPartBuilder.create(),ModelTransform.of(-1.7f,8.2f,-3.94f,0f,0f,0f));
        hindRight.addChild("facet19",ModelPartBuilder.create()
            .uv(168,53).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        var hindMiddle=root.addChild("hindMiddle",ModelPartBuilder.create(),ModelTransform.of(0.0f,8.2f,-3.94f,0f,0f,0f));
        hindMiddle.addChild("facet21",ModelPartBuilder.create()
            .uv(168,53).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        var hindLeft=root.addChild("hindLeft",ModelPartBuilder.create(),ModelTransform.of(1.7f,8.2f,-3.94f,0f,0f,0f));
        hindLeft.addChild("facet23",ModelPartBuilder.create()
            .uv(168,53).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(366,41).cuboid(-6.5f,-5.91f,-6.5f,13,2,7),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(86,41).cuboid(-4.0f,1.16f,-4.5f,8,3,9,new Dilation(0.0f,0.0625f,0.0f)),ModelTransform.NONE);
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet24",ModelPartBuilder.create()
            .uv(110,53).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(0f,0.0f,13.67f,0.27925f,0.0f,0.0f));
        tail.addChild("facet25",ModelPartBuilder.create()
            .uv(56,53).cuboid(-1.5f,-1.5f,-1.5f,3,3,3),ModelTransform.of(0f,1.26f,14.67f,0.13963f,0.0f,0.0f));
        head.addChild("facet26",ModelPartBuilder.create()
            .uv(406,41).cuboid(-0.5f,-4.0f,-0.5f,1,8,1),ModelTransform.of(-7.22f,4.27f,-5.6f,0.11049f,0.0f,0.588f));
        head.addChild("facet27",ModelPartBuilder.create()
            .uv(406,41).cuboid(-0.5f,-4.0f,-0.5f,1,8,1),ModelTransform.of(7.22f,4.27f,-5.6f,0.11049f,0.0f,-0.588f));
        head.addChild("facet28",ModelPartBuilder.create()
            .uv(456,41).cuboid(-0.5f,-3.5f,-0.5f,1,7,1),ModelTransform.of(-7.015f,3.865f,-4.23f,0.16642f,0.0f,0.60514f));
        head.addChild("facet29",ModelPartBuilder.create()
            .uv(456,41).cuboid(-0.5f,-3.5f,-0.5f,1,7,1),ModelTransform.of(7.015f,3.865f,-4.23f,0.16642f,0.0f,-0.60514f));
        head.addChild("facet30",ModelPartBuilder.create()
            .uv(504,41).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(-6.81f,3.46f,-2.86f,0.2392f,0.0f,0.62798f));
        head.addChild("facet31",ModelPartBuilder.create()
            .uv(504,41).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(6.81f,3.46f,-2.86f,0.2392f,0.0f,-0.62798f));
        head.addChild("facet32",ModelPartBuilder.create()
            .uv(460,41).cuboid(-2.0f,-2.5f,-1.5f,4,5,3),ModelTransform.of(0f,-6.24f,-3.72f,-0.41888f,0.0f,0.0f));
        head.addChild("facet33",ModelPartBuilder.create()
            .uv(146,53).cuboid(-1.0f,-1.0f,-1.0f,2,2,2),ModelTransform.of(0f,-8.74f,-2.82f,-0.41888f,0.0f,0.0f));
        head.addChild("facet34",ModelPartBuilder.create()
            .uv(460,41).cuboid(-2.0f,-2.5f,-1.5f,4,5,3,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-5.87f,-1.52f,-0.41888f,0.0f,0.0f));
        head.addChild("facet35",ModelPartBuilder.create()
            .uv(146,53).cuboid(-1.0f,-1.0f,-1.0f,2,2,2),ModelTransform.of(0f,-8.37f,-0.62f,-0.41888f,0.0f,0.0f));
        head.addChild("facet36",ModelPartBuilder.create()
            .uv(0,53).cuboid(-2.0f,-2.0f,-1.5f,4,4,3),ModelTransform.of(0f,-5.0f,0.68f,-0.41888f,0.0f,0.0f));
        head.addChild("facet37",ModelPartBuilder.create()
            .uv(146,53).cuboid(-1.0f,-1.0f,-1.0f,2,2,2),ModelTransform.of(0f,-7.0f,1.58f,-0.41888f,0.0f,0.0f));
        body.addChild("facet38",ModelPartBuilder.create()
            .uv(370,0).cuboid(-2.0f,-6.5f,-4.0f,4,13,8),ModelTransform.of(-8.13f,0.53f,-8f,-0.10472f,0.0f,0.0f));
        body.addChild("facet39",ModelPartBuilder.create()
            .uv(370,0).cuboid(-2.0f,-6.5f,-4.0f,4,13,8),ModelTransform.of(8.13f,0.53f,-8f,-0.10472f,0.0f,0.0f));
        body.addChild("facet40",ModelPartBuilder.create()
            .uv(394,0).cuboid(-2.5f,-5.5f,-4.0f,5,11,8,new Dilation(-0.3250f,-0.3300f,-0.3600f)),ModelTransform.of(-8.49f,1.66f,-7.54f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet41",ModelPartBuilder.create()
            .uv(394,0).cuboid(-2.5f,-5.5f,-4.0f,5,11,8,new Dilation(-0.3250f,-0.3300f,-0.3600f)),ModelTransform.of(8.49f,1.66f,-7.54f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet44",ModelPartBuilder.create()
            .uv(420,0).cuboid(-2.5f,-5.5f,-4.0f,5,11,8,new Dilation(-0.3250f,-0.3300f,-0.3600f)),ModelTransform.of(-8.44f,1.96f,8.32f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet45",ModelPartBuilder.create()
            .uv(420,0).cuboid(-2.5f,-5.5f,-4.0f,5,11,8,new Dilation(-0.3250f,-0.3300f,-0.3600f)),ModelTransform.of(8.44f,1.96f,8.32f,-0.22689f,0.15708f,-0.19199f));
        front.addChild("facet46",ModelPartBuilder.create()
            .uv(474,41).cuboid(-3.0f,-2.5f,-1.5f,6,5,3,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(0f,2.04f,-2.76f,-0.24435f,0.0f,0.0f));
        body.addChild("facet47",ModelPartBuilder.create()
            .uv(170,41).cuboid(-2.0f,-3.5f,-2.0f,4,7,4),ModelTransform.of(-5.58f,5.36f,-12.72f,-0.29671f,-0.13963f,-0.41888f));
        body.addChild("facet48",ModelPartBuilder.create()
            .uv(170,41).cuboid(-2.0f,-3.5f,-2.0f,4,7,4),ModelTransform.of(5.58f,5.36f,-12.72f,-0.29671f,0.13963f,0.41888f));
        body.addChild("facet49",ModelPartBuilder.create()
            .uv(186,41).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(-0.1700f,-0.7500f,-0.1500f)),ModelTransform.of(-10.8f,-0.89f,-8.32f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet50",ModelPartBuilder.create()
            .uv(186,41).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(-0.1700f,-0.7500f,-0.1500f)),ModelTransform.of(10.8f,-0.89f,-8.32f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet51",ModelPartBuilder.create()
            .uv(202,41).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(-10.8f,1.21f,-5.59f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet52",ModelPartBuilder.create()
            .uv(202,41).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(10.8f,1.21f,-5.59f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet53",ModelPartBuilder.create()
            .uv(186,41).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(-0.1700f,-0.7500f,-0.1500f)),ModelTransform.of(-10.8f,3.31f,-2.86f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet54",ModelPartBuilder.create()
            .uv(186,41).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(0.125f,0.0f,0.0f)),ModelTransform.of(10.8f,3.31f,-2.86f,-0.27925f,0.13963f,0.19199f));
        head.addChild("facet55",ModelPartBuilder.create()
            .uv(218,41).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(-6.79f,1.35f,0.5f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet56",ModelPartBuilder.create()
            .uv(218,41).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(6.79f,1.35f,0.5f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.93f,-1.54f,-6.745f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(410,41).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(14,53).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(28,53).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=1.72f; socket.yScale=1.65f; socket.zScale=0.65f;
        return model;
    }
}
