package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class MontesParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-8.0f,3.2f,-9.0f,16,14,24)
            .uv(80,0).cuboid(-8.5f,1.36f,-14.0f,17,16,14)
            .uv(142,0).cuboid(-7.0f,11.36f,-12.0f,14,7,20)
            .uv(0,38).cuboid(-7.0f,2.08f,-2.0f,14,9,16),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(170,80).cuboid(-2.0f,-2.0f,-2.0f,4,4,4),ModelTransform.of(0f,8.0f,15.28f,0.33161f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(174,38).cuboid(-6.0f,-5.2f,-4.58f,12,11,10)
            .uv(48,63).cuboid(-5.0f,-3.74f,-6.8f,10,9,6)
            .uv(76,80).cuboid(-3.0f,-0.64f,-10.22f,6,5,6)
            .uv(176,92).cuboid(-2.0f,-0.94f,-10.65f,4,2,2)
            .uv(228,92).cuboid(-2.0f,2.57f,-10.32f,4,1,1)
            .uv(32,92).cuboid(-2.5f,3f,-9.93f,5,2,5),ModelTransform.NONE);
        head.addChild("facet1",ModelPartBuilder.create()
            .uv(114,63).cuboid(-1.5f,-4.0f,-3.0f,3,8,6),ModelTransform.of(-5.16f,1.1f,-1.84f,0.13963f,0.0f,-0.15708f));
        head.addChild("facet2",ModelPartBuilder.create()
            .uv(114,63).cuboid(-1.5f,-4.0f,-3.0f,3,8,6),ModelTransform.of(5.16f,1.1f,-1.84f,0.13963f,0.0f,0.15708f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(112,38).cuboid(-10.1f,4f,0.24f,3,9,13)
            .uv(112,38).cuboid(7.1f,4f,0.24f,3,9,13),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(186,80).cuboid(-5.0f,-5.84f,-3.71f,10,2,6),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(148,63).cuboid(-4.0f,2.26f,-3.48f,8,4,9),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet3",ModelPartBuilder.create()
            .uv(118,92).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(-4.57f,-5.04f,1.7f,-0.13963f,0.0f,-0.47124f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet4",ModelPartBuilder.create()
            .uv(118,92).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(4.57f,-5.04f,1.7f,-0.13963f,0.0f,0.47124f));
        earR.addChild("facet5",ModelPartBuilder.create()
            .uv(212,92).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(-4.77f,-5.55f,1.02f,-0.13963f,0.0f,-0.47124f));
        earL.addChild("facet6",ModelPartBuilder.create()
            .uv(212,92).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(4.77f,-5.55f,1.02f,-0.13963f,0.0f,0.47124f));
        var front=root.addChild("front",ModelPartBuilder.create()
            .uv(22,63).cuboid(-3.0f,-1.12f,-3.04f,6,9,7)
            .uv(182,63).cuboid(-3.5f,3.36f,-3.54f,7,4,8)
            .uv(212,63).cuboid(-3.0f,6.98f,-4.55f,6,3,9,new Dilation(0.03125f,0.0f,0.0625f)),ModelTransform.NONE);
        var frontRight=root.addChild("frontRight",ModelPartBuilder.create(),ModelTransform.of(-2f,9.12f,-4.4f,0f,0f,0f));
        frontRight.addChild("facet8",ModelPartBuilder.create()
            .uv(238,92).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0f,0.0f,-0.4f,-0.19199f,0.0f,0.0f));
        var frontMiddle=root.addChild("frontMiddle",ModelPartBuilder.create(),ModelTransform.of(0f,9.12f,-4.4f,0f,0f,0f));
        frontMiddle.addChild("facet10",ModelPartBuilder.create()
            .uv(238,92).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0f,0.0f,-0.4f,-0.19199f,0.0f,0.0f));
        var frontLeft=root.addChild("frontLeft",ModelPartBuilder.create(),ModelTransform.of(2f,9.12f,-4.4f,0f,0f,0f));
        frontLeft.addChild("facet12",ModelPartBuilder.create()
            .uv(238,92).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0f,0.0f,-0.4f,-0.19199f,0.0f,0.0f));
        root.addChild("hind",ModelPartBuilder.create()
            .uv(22,63).cuboid(-3.0f,-1.12f,-1.72f,6,9,7)
            .uv(182,63).cuboid(-3.5f,3.36f,-2.22f,7,4,8)
            .uv(212,63).cuboid(-3.0f,6.98f,-3.23f,6,3,9,new Dilation(0.03125f,0.0f,0.0625f)),ModelTransform.NONE);
        var hindRight=root.addChild("hindRight",ModelPartBuilder.create(),ModelTransform.of(-2f,9.12f,-3.08f,0f,0f,0f));
        hindRight.addChild("facet14",ModelPartBuilder.create()
            .uv(238,92).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0f,0.0f,-0.4f,-0.19199f,0.0f,0.0f));
        var hindMiddle=root.addChild("hindMiddle",ModelPartBuilder.create(),ModelTransform.of(0f,9.12f,-3.08f,0f,0f,0f));
        hindMiddle.addChild("facet16",ModelPartBuilder.create()
            .uv(238,92).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0f,0.0f,-0.4f,-0.19199f,0.0f,0.0f));
        var hindLeft=root.addChild("hindLeft",ModelPartBuilder.create(),ModelTransform.of(2f,9.12f,-3.08f,0f,0f,0f));
        hindLeft.addChild("facet18",ModelPartBuilder.create()
            .uv(238,92).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0f,0.0f,-0.4f,-0.19199f,0.0f,0.0f));
        body.addChild("facet19",ModelPartBuilder.create()
            .uv(60,38).cuboid(-9.0f,-7.5f,-4.0f,18,15,8),ModelTransform.of(0f,8.66f,-11.21f,-0.13963f,0.0f,0.0f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(80,63).cuboid(-6.0f,-5.0f,-2.5f,12,10,5),ModelTransform.of(0f,11.0f,-14f,0.15708f,0.0f,0.0f));
        body.addChild("facet21",ModelPartBuilder.create()
            .uv(0,63).cuboid(-2.0f,-5.0f,-3.5f,4,10,7),ModelTransform.of(-7.85f,9.3f,-10f,-0.15708f,0.0f,0.15708f));
        body.addChild("facet22",ModelPartBuilder.create()
            .uv(0,63).cuboid(-2.0f,-5.0f,-3.5f,4,10,7),ModelTransform.of(7.85f,9.3f,-10f,-0.15708f,0.0f,-0.15708f));
        head.addChild("facet23",ModelPartBuilder.create()
            .uv(52,92).cuboid(-2.0f,-1.5f,-2.0f,4,3,4),ModelTransform.of(0f,5.86f,-6.22f,0.17453f,0.0f,0.0f));
        head.addChild("facet24",ModelPartBuilder.create()
            .uv(136,92).cuboid(-1.0f,-1.0f,-1.5f,2,2,3),ModelTransform.of(0f,7.46f,-5.71f,0.20944f,0.0f,0.0f));
        head.addChild("facet25",ModelPartBuilder.create()
            .uv(68,92).cuboid(-1.5f,-2.0f,-1.5f,3,4,3),ModelTransform.of(-3.84f,-5.97f,-2.525f,-0.16495f,0.0f,-0.28717f));
        head.addChild("facet26",ModelPartBuilder.create()
            .uv(68,92).cuboid(-1.5f,-2.0f,-1.5f,3,4,3),ModelTransform.of(3.84f,-5.97f,-2.525f,-0.16495f,0.0f,0.28717f));
        head.addChild("facet27",ModelPartBuilder.create()
            .uv(80,92).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(-5.085f,-9.18f,-0.78f,-0.77242f,0.0f,-0.48528f));
        head.addChild("facet28",ModelPartBuilder.create()
            .uv(80,92).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(5.085f,-9.18f,-0.78f,-0.77242f,0.0f,0.48528f));
        head.addChild("facet29",ModelPartBuilder.create()
            .uv(128,92).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(-6.195f,-10.69f,2.455f,-1.30744f,0.0f,-1.08443f));
        head.addChild("facet30",ModelPartBuilder.create()
            .uv(128,92).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(6.195f,-10.69f,2.455f,-1.30744f,0.0f,1.08443f));
        head.addChild("facet31",ModelPartBuilder.create()
            .uv(188,92).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(-6.795f,-10.245f,5.33f,0.98618f,0.0f,0.23974f));
        head.addChild("facet32",ModelPartBuilder.create()
            .uv(188,92).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(6.795f,-10.245f,5.33f,0.98618f,0.0f,-0.23974f));
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(0,80).cuboid(-9.0f,0.77f,-6.45f,18,2,10,new Dilation(0.03125f,0.0f,0.0f))
            .uv(106,80).cuboid(-4.0f,0.27f,-5.45f,8,1,8)
            .uv(218,80).cuboid(-3.5f,-0.11f,-4.95f,7,1,7)
            .uv(218,92).cuboid(-1.5f,-1.03f,-6.45f,3,1,2)
            .uv(132,63).cuboid(-9.05f,1.27f,-4.95f,1,7,7,new Dilation(0.03125f,0.0f,0.0f))
            .uv(132,63).cuboid(8.05f,1.27f,-4.95f,1,7,7,new Dilation(0.03125f,0.0f,0.0f))
            .uv(100,80).cuboid(-9.4f,1.27f,-2.45f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(100,80).cuboid(8.4f,1.27f,-2.45f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(146,92).cuboid(-9.6f,7.27f,-2.95f,1,2,3)
            .uv(146,92).cuboid(8.6f,7.27f,-2.95f,1,2,3)
            .uv(246,80).cuboid(-9.38f,1.49f,1.55f,1,7,1)
            .uv(246,80).cuboid(8.38f,1.49f,1.55f,1,7,1),ModelTransform.NONE);
        saddle.addChild("facet33",ModelPartBuilder.create()
            .uv(154,92).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,0.52f,2.55f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet34",ModelPartBuilder.create()
            .uv(192,92).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,0.42f,-5.45f,0.24435f,0.0f,0.0f));
        body.addChild("facet35",ModelPartBuilder.create()
            .uv(144,38).cuboid(-2.5f,-6.0f,-5.0f,5,12,10),ModelTransform.of(-7.08f,10.78f,-4.86f,0.20944f,-0.15708f,-0.13963f));
        body.addChild("facet36",ModelPartBuilder.create()
            .uv(144,38).cuboid(-2.5f,-6.0f,-5.0f,5,12,10),ModelTransform.of(7.08f,10.78f,-4.86f,0.20944f,0.15708f,0.13963f));
        body.addChild("facet37",ModelPartBuilder.create()
            .uv(218,38).cuboid(-2.0f,-5.5f,-4.0f,4,11,8),ModelTransform.of(-7.19f,11.6f,10.5f,-0.20944f,-0.17453f,0.13963f));
        body.addChild("facet38",ModelPartBuilder.create()
            .uv(218,38).cuboid(-2.0f,-5.5f,-4.0f,4,11,8),ModelTransform.of(7.19f,11.6f,10.5f,-0.20944f,0.17453f,-0.13963f));
        head.addChild("facet41",ModelPartBuilder.create()
            .uv(0,92).cuboid(-1.5f,-2.0f,-2.0f,3,4,4),ModelTransform.of(-5.77f,-0.41f,0.81f,-0.33161f,-0.20944f,-0.31416f));
        head.addChild("facet42",ModelPartBuilder.create()
            .uv(0,92).cuboid(-1.5f,-2.0f,-2.0f,3,4,4),ModelTransform.of(5.77f,-0.41f,0.81f,-0.33161f,0.20944f,0.31416f));
        body.addChild("facet43",ModelPartBuilder.create()
            .uv(56,80).cuboid(-2.0f,-3.0f,-3.0f,4,6,6),ModelTransform.of(-7.27f,10.46f,-6.93f,-0.33161f,-0.13963f,-0.19199f));
        body.addChild("facet44",ModelPartBuilder.create()
            .uv(56,80).cuboid(-2.0f,-3.0f,-3.0f,4,6,6),ModelTransform.of(7.27f,10.46f,-6.93f,-0.33161f,0.13963f,0.19199f));
        head.addChild("facet45",ModelPartBuilder.create()
            .uv(0,92).cuboid(-1.5f,-2.0f,-2.0f,3,4,4),ModelTransform.of(-5.43f,1.21f,0.4f,-0.33161f,-0.20944f,-0.31416f));
        head.addChild("facet46",ModelPartBuilder.create()
            .uv(0,92).cuboid(-1.5f,-2.0f,-2.0f,3,4,4),ModelTransform.of(5.43f,1.21f,0.4f,-0.33161f,0.20944f,0.31416f));
        head.addChild("facet49",ModelPartBuilder.create()
            .uv(0,92).cuboid(-1.5f,-2.0f,-2.0f,3,4,4),ModelTransform.of(-5.09f,2.83f,-0.01f,-0.33161f,-0.20944f,-0.31416f));
        head.addChild("facet50",ModelPartBuilder.create()
            .uv(0,92).cuboid(-1.5f,-2.0f,-2.0f,3,4,4),ModelTransform.of(5.09f,2.83f,-0.01f,-0.33161f,0.20944f,0.31416f));
        body.addChild("facet51",ModelPartBuilder.create()
            .uv(138,80).cuboid(-1.5f,-2.5f,-2.0f,3,5,4),ModelTransform.of(-4.43f,13.84f,-8.56f,-0.24435f,-0.08727f,-0.41888f));
        body.addChild("facet52",ModelPartBuilder.create()
            .uv(138,80).cuboid(-1.5f,-2.5f,-2.0f,3,5,4),ModelTransform.of(4.43f,13.84f,-8.56f,-0.24435f,0.08727f,0.41888f));
        front.addChild("facet53",ModelPartBuilder.create()
            .uv(14,92).cuboid(-3.0f,-2.5f,-1.5f,6,5,3,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,1.85f,-2.34f,-0.20944f,0.0f,0.0f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.78f,-1.73f,-6.47f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(152,80).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(90,92).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(104,92).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,256,256).createModel();
        var socket=model.getChild("socket");
        socket.xScale=1.72f; socket.yScale=1.65f; socket.zScale=1f;
        return model;
    }
}
