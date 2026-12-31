package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class BarrigudoParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-9.0f,-5.79f,-13.0f,18,15,26)
            .uv(212,0).cuboid(-8.0f,7.07f,-11.0f,16,3,22)
            .uv(134,0).cuboid(-9.5f,5.29f,-9.32f,19,6,20,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(288,0).cuboid(-9.5f,-7.5f,-4.5f,19,15,9),ModelTransform.of(0f,1.39f,-8.58f,0.06981f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(344,0).cuboid(-9.5f,-7.0f,-4.5f,19,14,9),ModelTransform.of(0f,1.52f,8.84f,-0.08727f,0.0f,0.0f));
        root.addChild("armor",ModelPartBuilder.create()
            .uv(88,0).cuboid(-10.59f,-5.45f,-10.5f,2,12,21)
            .uv(88,0).cuboid(8.59f,-5.45f,-10.5f,2,12,21),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(62,41).cuboid(-10.0f,-6.64f,-5.0f,20,2,10)
            .uv(340,41).cuboid(-4.0f,-7.14f,-4.0f,8,1,8)
            .uv(0,56).cuboid(-3.5f,-7.52f,-3.5f,7,1,7)
            .uv(240,56).cuboid(-1.5f,-8.44f,-5.0f,3,1,2)
            .uv(0,41).cuboid(-10.05f,-6.14f,-3.5f,1,8,7)
            .uv(0,41).cuboid(9.05f,-6.14f,-3.5f,1,8,7)
            .uv(122,41).cuboid(-10.4f,-6.14f,-1.0f,1,10,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(122,41).cuboid(9.4f,-6.14f,-1.0f,1,10,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(148,56).cuboid(-10.6f,0.86f,-1.5f,1,2,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(148,56).cuboid(9.6f,0.86f,-1.5f,1,2,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(372,41).cuboid(-10.38f,-5.92f,3.0f,1,8,1)
            .uv(372,41).cuboid(9.38f,-5.92f,3.0f,1,8,1),ModelTransform.NONE);
        saddle.addChild("facet2",ModelPartBuilder.create()
            .uv(156,56).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-6.89f,4f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet3",ModelPartBuilder.create()
            .uv(198,56).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-6.99f,-4f,0.24435f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(400,0).cuboid(-7.0f,-5f,-6.4f,14,11,10)
            .uv(376,41).cuboid(-3.5f,-0.25f,-9.15f,7,5,4)
            .uv(114,56).cuboid(-2.0f,0.2f,-9.96f,4,3,3)
            .uv(250,56).cuboid(-1.44f,0.92f,-10.2f,1,1,1)
            .uv(250,56).cuboid(0.44f,0.92f,-10.2f,1,1,1)
            .uv(316,41).cuboid(-2.5f,-5.97f,-5.88f,5,3,7),ModelTransform.NONE);
        head.addChild("facet4",ModelPartBuilder.create()
            .uv(128,41).cuboid(-2.0f,-3.0f,-3.0f,4,6,6),ModelTransform.of(-5.76f,3.47f,-4.14f,0.0f,0.0f,-0.24435f));
        head.addChild("facet5",ModelPartBuilder.create()
            .uv(128,41).cuboid(-2.0f,-3.0f,-3.0f,4,6,6),ModelTransform.of(5.76f,3.47f,-4.14f,0.0f,0.0f,0.24435f));
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet6",ModelPartBuilder.create()
            .uv(62,56).cuboid(-2.0f,-2.5f,-1.0f,4,5,2),ModelTransform.of(-6.22f,-4.82f,-0.32f,-0.12217f,0.0f,-0.59341f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet7",ModelPartBuilder.create()
            .uv(62,56).cuboid(-2.0f,-2.5f,-1.0f,4,5,2),ModelTransform.of(6.22f,-4.82f,-0.32f,-0.12217f,0.0f,0.59341f));
        earR.addChild("facet8",ModelPartBuilder.create()
            .uv(218,56).cuboid(-1.5f,-1.5f,-0.5f,3,3,1),ModelTransform.of(-6.34f,-5.36f,-1.07f,-0.12217f,0.0f,-0.59341f));
        earL.addChild("facet9",ModelPartBuilder.create()
            .uv(218,56).cuboid(-1.5f,-1.5f,-0.5f,3,3,1),ModelTransform.of(6.34f,-5.36f,-1.07f,-0.12217f,0.0f,0.59341f));
        head.addChild("facet10",ModelPartBuilder.create()
            .uv(178,56).cuboid(-2.5f,-2.0f,-0.5f,5,4,1),ModelTransform.of(-3.58f,-1.1f,-6.38f,0.0f,0.0f,0.41888f));
        head.addChild("facet11",ModelPartBuilder.create()
            .uv(178,56).cuboid(-2.5f,-2.0f,-0.5f,5,4,1),ModelTransform.of(3.58f,-1.1f,-6.38f,0.0f,0.0f,-0.41888f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        var front=root.addChild("front",ModelPartBuilder.create()
            .uv(16,41).cuboid(-3.0f,-0.44f,-3.5f,6,8,7)
            .uv(398,41).cuboid(-3.0f,4.59f,-3.0f,6,3,6,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(202,41).cuboid(-3.5f,6.26f,-4.25f,7,3,8),ModelTransform.NONE);
        var frontRight=root.addChild("frontRight",ModelPartBuilder.create(),ModelTransform.of(-1.7f,8.2f,-3.94f,0f,0f,0f));
        frontRight.addChild("facet13",ModelPartBuilder.create()
            .uv(254,56).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        var frontMiddle=root.addChild("frontMiddle",ModelPartBuilder.create(),ModelTransform.of(0.0f,8.2f,-3.94f,0f,0f,0f));
        frontMiddle.addChild("facet15",ModelPartBuilder.create()
            .uv(254,56).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        var frontLeft=root.addChild("frontLeft",ModelPartBuilder.create(),ModelTransform.of(1.7f,8.2f,-3.94f,0f,0f,0f));
        frontLeft.addChild("facet17",ModelPartBuilder.create()
            .uv(254,56).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        root.addChild("hind",ModelPartBuilder.create()
            .uv(16,41).cuboid(-3.0f,-0.44f,-3.5f,6,8,7)
            .uv(398,41).cuboid(-3.0f,4.59f,-3.0f,6,3,6,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(202,41).cuboid(-3.5f,6.26f,-4.25f,7,3,8),ModelTransform.NONE);
        var hindRight=root.addChild("hindRight",ModelPartBuilder.create(),ModelTransform.of(-1.7f,8.2f,-3.94f,0f,0f,0f));
        hindRight.addChild("facet19",ModelPartBuilder.create()
            .uv(254,56).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        var hindMiddle=root.addChild("hindMiddle",ModelPartBuilder.create(),ModelTransform.of(0.0f,8.2f,-3.94f,0f,0f,0f));
        hindMiddle.addChild("facet21",ModelPartBuilder.create()
            .uv(254,56).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        var hindLeft=root.addChild("hindLeft",ModelPartBuilder.create(),ModelTransform.of(1.7f,8.2f,-3.94f,0f,0f,0f));
        hindLeft.addChild("facet23",ModelPartBuilder.create()
            .uv(254,56).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(422,41).cuboid(-6.5f,-5.91f,-6.5f,13,2,7),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(148,41).cuboid(-4.0f,1.16f,-4.5f,8,3,9),ModelTransform.NONE);
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet24",ModelPartBuilder.create()
            .uv(190,56).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(0f,0.0f,13.67f,0.27925f,0.0f,0.0f));
        tail.addChild("facet25",ModelPartBuilder.create()
            .uv(128,56).cuboid(-1.5f,-1.5f,-1.5f,3,3,3),ModelTransform.of(0f,1.26f,14.67f,0.13963f,0.0f,0.0f));
        head.addChild("facet26",ModelPartBuilder.create()
            .uv(74,56).cuboid(-1.5f,-2.0f,-1.5f,3,4,3),ModelTransform.of(-4.46f,3.705f,-7.8f,-0.42715f,0.0f,1.45837f));
        head.addChild("facet27",ModelPartBuilder.create()
            .uv(74,56).cuboid(-1.5f,-2.0f,-1.5f,3,4,3),ModelTransform.of(4.46f,3.705f,-7.8f,-0.42715f,0.0f,-1.45837f));
        head.addChild("facet28",ModelPartBuilder.create()
            .uv(140,56).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(-6.36f,2.33f,-8.965f,0.27888f,0.0f,-0.22208f));
        head.addChild("facet29",ModelPartBuilder.create()
            .uv(140,56).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(6.36f,2.33f,-8.965f,0.27888f,0.0f,0.22208f));
        head.addChild("facet30",ModelPartBuilder.create()
            .uv(226,56).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(-6.36f,-0.345f,-9.685f,0.22124f,0.0f,0.30162f));
        head.addChild("facet31",ModelPartBuilder.create()
            .uv(226,56).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(6.36f,-0.345f,-9.685f,0.22124f,0.0f,-0.30162f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(462,41).cuboid(-2.5f,-3.0f,-1.5f,5,6,3),ModelTransform.of(0f,-7.39f,-11.63f,-0.41888f,0.0f,0.0f));
        body.addChild("facet33",ModelPartBuilder.create()
            .uv(230,56).cuboid(-1.5f,-1.0f,-1.0f,3,2,2),ModelTransform.of(0f,-10.39f,-10.73f,-0.41888f,0.0f,0.0f));
        body.addChild("facet34",ModelPartBuilder.create()
            .uv(28,56).cuboid(-2.5f,-2.5f,-1.5f,5,5,3,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-6.89f,-9.43f,-0.41888f,0.0f,0.0f));
        body.addChild("facet35",ModelPartBuilder.create()
            .uv(230,56).cuboid(-1.5f,-1.0f,-1.0f,3,2,2),ModelTransform.of(0f,-9.39f,-8.53f,-0.41888f,0.0f,0.0f));
        body.addChild("facet36",ModelPartBuilder.create()
            .uv(28,56).cuboid(-2.5f,-2.5f,-1.5f,5,5,3),ModelTransform.of(0f,-6.89f,-7.23f,-0.41888f,0.0f,0.0f));
        body.addChild("facet37",ModelPartBuilder.create()
            .uv(230,56).cuboid(-1.5f,-1.0f,-1.0f,3,2,2),ModelTransform.of(0f,-9.39f,-6.33f,-0.41888f,0.0f,0.0f));
        head.addChild("facet38",ModelPartBuilder.create()
            .uv(42,41).cuboid(-2.0f,-4.0f,-3.0f,4,8,6),ModelTransform.of(-6.14f,3.78f,-3.73f,0.20944f,0.0f,-0.22689f));
        head.addChild("facet39",ModelPartBuilder.create()
            .uv(42,41).cuboid(-2.0f,-4.0f,-3.0f,4,8,6),ModelTransform.of(6.14f,3.78f,-3.73f,0.20944f,0.0f,0.22689f));
        body.addChild("facet40",ModelPartBuilder.create()
            .uv(448,0).cuboid(-2.5f,-5.5f,-4.0f,5,11,8,new Dilation(-0.3250f,-0.3300f,-0.3600f)),ModelTransform.of(-8.49f,1.66f,-7.54f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet41",ModelPartBuilder.create()
            .uv(448,0).cuboid(-2.5f,-5.5f,-4.0f,5,11,8,new Dilation(-0.3250f,-0.3300f,-0.3600f)),ModelTransform.of(8.49f,1.66f,-7.54f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet44",ModelPartBuilder.create()
            .uv(474,0).cuboid(-2.5f,-5.5f,-4.0f,5,11,8,new Dilation(-0.3250f,-0.3300f,-0.3600f)),ModelTransform.of(-8.44f,1.96f,8.32f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet45",ModelPartBuilder.create()
            .uv(474,0).cuboid(-2.5f,-5.5f,-4.0f,5,11,8,new Dilation(-0.3250f,-0.3300f,-0.3600f)),ModelTransform.of(8.44f,1.96f,8.32f,-0.22689f,0.15708f,-0.19199f));
        front.addChild("facet46",ModelPartBuilder.create()
            .uv(44,56).cuboid(-3.0f,-2.5f,-1.5f,6,5,3,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(0f,2.04f,-2.76f,-0.24435f,0.0f,0.0f));
        body.addChild("facet47",ModelPartBuilder.create()
            .uv(232,41).cuboid(-2.0f,-3.5f,-2.0f,4,7,4),ModelTransform.of(-5.58f,5.36f,-12.72f,-0.29671f,-0.13963f,-0.41888f));
        body.addChild("facet48",ModelPartBuilder.create()
            .uv(232,41).cuboid(-2.0f,-3.5f,-2.0f,4,7,4),ModelTransform.of(5.58f,5.36f,-12.72f,-0.29671f,0.13963f,0.41888f));
        body.addChild("facet49",ModelPartBuilder.create()
            .uv(248,41).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(-0.1700f,-0.7500f,-0.1500f)),ModelTransform.of(-10.8f,-0.89f,-8.32f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet50",ModelPartBuilder.create()
            .uv(248,41).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(-0.1700f,-0.7500f,-0.1500f)),ModelTransform.of(10.8f,-0.89f,-8.32f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet51",ModelPartBuilder.create()
            .uv(264,41).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(-10.8f,1.21f,-5.59f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet52",ModelPartBuilder.create()
            .uv(264,41).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(10.8f,1.21f,-5.59f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet53",ModelPartBuilder.create()
            .uv(248,41).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(-0.1700f,-0.7500f,-0.1500f)),ModelTransform.of(-10.8f,3.31f,-2.86f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet54",ModelPartBuilder.create()
            .uv(248,41).cuboid(-1.0f,-2.5f,-3.0f,2,5,6,new Dilation(0.125f,0.0f,0.0f)),ModelTransform.of(10.8f,3.31f,-2.86f,-0.27925f,0.13963f,0.19199f));
        head.addChild("facet55",ModelPartBuilder.create()
            .uv(280,41).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(-6.79f,1.35f,0.5f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet56",ModelPartBuilder.create()
            .uv(280,41).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(6.79f,1.35f,0.5f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.93f,-1.54f,-6.745f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(478,41).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(86,56).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(100,56).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=1.72f; socket.yScale=1.65f; socket.zScale=0.65f;
        return model;
    }
}
