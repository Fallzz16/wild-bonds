package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class CagadoParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-9.0f,-5.79f,-13.0f,18,15,26)
            .uv(322,0).cuboid(-8.0f,7.07f,-11.0f,16,3,22)
            .uv(134,0).cuboid(-10.5f,-3.63f,-13.5f,21,2,27)
            .uv(230,0).cuboid(-10.0f,-5.03f,-13.0f,20,3,26,new Dilation(0.0f,0.0f,0.03125f))
            .uv(318,41).cuboid(-5.0f,-6.45f,-12.13f,10,3,8)
            .uv(318,41).cuboid(-5.0f,-7.01f,-4.0f,10,3,8)
            .uv(318,41).cuboid(-5.0f,-6.45f,4.13f,10,3,8),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(398,0).cuboid(-9.5f,-7.5f,-4.5f,19,15,9),ModelTransform.of(0f,1.39f,-8.58f,0.06981f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(454,0).cuboid(-9.5f,-7.0f,-4.5f,19,14,9),ModelTransform.of(0f,1.52f,8.84f,-0.08727f,0.0f,0.0f));
        root.addChild("armor",ModelPartBuilder.create()
            .uv(88,0).cuboid(-10.59f,-5.45f,-10.5f,2,12,21)
            .uv(88,0).cuboid(8.59f,-5.45f,-10.5f,2,12,21),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(174,41).cuboid(-11.0f,-6.64f,-5.0f,22,2,10)
            .uv(0,62).cuboid(-4.0f,-7.14f,-4.0f,8,1,8,new Dilation(0.0f,0.0f,0.0625f))
            .uv(140,62).cuboid(-3.5f,-7.52f,-3.5f,7,1,7)
            .uv(346,62).cuboid(-1.5f,-8.44f,-5.0f,3,1,2)
            .uv(100,41).cuboid(-11.05f,-6.14f,-3.5f,1,8,7)
            .uv(100,41).cuboid(10.05f,-6.14f,-3.5f,1,8,7)
            .uv(238,41).cuboid(-11.4f,-6.14f,-1.0f,1,10,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(238,41).cuboid(10.4f,-6.14f,-1.0f,1,10,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(268,62).cuboid(-11.6f,0.86f,-1.5f,1,2,3)
            .uv(268,62).cuboid(10.6f,0.86f,-1.5f,1,2,3)
            .uv(32,62).cuboid(-11.38f,-5.92f,3.0f,1,8,1)
            .uv(32,62).cuboid(10.38f,-5.92f,3.0f,1,8,1),ModelTransform.NONE);
        saddle.addChild("facet2",ModelPartBuilder.create()
            .uv(276,62).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-6.89f,4f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet3",ModelPartBuilder.create()
            .uv(318,62).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-6.99f,-4f,0.24435f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(0,41).cuboid(-7.0f,-5f,-6.4f,14,11,10)
            .uv(36,62).cuboid(-3.5f,-0.25f,-9.15f,7,5,4)
            .uv(242,62).cuboid(-2.0f,0.2f,-9.96f,4,3,3)
            .uv(356,62).cuboid(-1.44f,0.92f,-10.2f,1,1,1)
            .uv(356,62).cuboid(0.44f,0.92f,-10.2f,1,1,1)
            .uv(354,41).cuboid(-5.5f,-6.27f,-4.8f,11,3,8)
            .uv(168,62).cuboid(-7.48f,1.56f,-7.0f,2,2,6)
            .uv(168,62).cuboid(5.48f,1.56f,-7.0f,2,2,6),ModelTransform.NONE);
        head.addChild("facet4",ModelPartBuilder.create()
            .uv(244,41).cuboid(-2.0f,-3.0f,-3.0f,4,6,6),ModelTransform.of(-5.76f,3.47f,-4.14f,0.0f,0.0f,-0.24435f));
        head.addChild("facet5",ModelPartBuilder.create()
            .uv(244,41).cuboid(-2.0f,-3.0f,-3.0f,4,6,6),ModelTransform.of(5.76f,3.47f,-4.14f,0.0f,0.0f,0.24435f));
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet6",ModelPartBuilder.create()
            .uv(202,62).cuboid(-2.0f,-2.5f,-1.0f,4,5,2),ModelTransform.of(-6.22f,-4.82f,-0.32f,-0.12217f,0.0f,-0.59341f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet7",ModelPartBuilder.create()
            .uv(202,62).cuboid(-2.0f,-2.5f,-1.0f,4,5,2),ModelTransform.of(6.22f,-4.82f,-0.32f,-0.12217f,0.0f,0.59341f));
        earR.addChild("facet8",ModelPartBuilder.create()
            .uv(338,62).cuboid(-1.5f,-1.5f,-0.5f,3,3,1),ModelTransform.of(-6.34f,-5.36f,-1.07f,-0.12217f,0.0f,-0.59341f));
        earL.addChild("facet9",ModelPartBuilder.create()
            .uv(338,62).cuboid(-1.5f,-1.5f,-0.5f,3,3,1),ModelTransform.of(6.34f,-5.36f,-1.07f,-0.12217f,0.0f,0.59341f));
        head.addChild("facet10",ModelPartBuilder.create()
            .uv(298,62).cuboid(-2.5f,-2.0f,-0.5f,5,4,1),ModelTransform.of(-3.58f,-1.1f,-6.38f,0.0f,0.0f,0.41888f));
        head.addChild("facet11",ModelPartBuilder.create()
            .uv(298,62).cuboid(-2.5f,-2.0f,-0.5f,5,4,1),ModelTransform.of(3.58f,-1.1f,-6.38f,0.0f,0.0f,-0.41888f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        var front=root.addChild("front",ModelPartBuilder.create()
            .uv(116,41).cuboid(-3.0f,-0.44f,-3.5f,6,8,7)
            .uv(58,62).cuboid(-3.0f,4.59f,-3.0f,6,3,6,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(392,41).cuboid(-3.5f,6.26f,-4.25f,7,3,8)
            .uv(142,41).cuboid(-4.0f,0.15f,-4.0f,8,5,8),ModelTransform.NONE);
        var frontRight=root.addChild("frontRight",ModelPartBuilder.create(),ModelTransform.of(-1.7f,8.2f,-3.94f,0f,0f,0f));
        frontRight.addChild("facet13",ModelPartBuilder.create()
            .uv(360,62).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        var frontMiddle=root.addChild("frontMiddle",ModelPartBuilder.create(),ModelTransform.of(0.0f,8.2f,-3.94f,0f,0f,0f));
        frontMiddle.addChild("facet15",ModelPartBuilder.create()
            .uv(360,62).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        var frontLeft=root.addChild("frontLeft",ModelPartBuilder.create(),ModelTransform.of(1.7f,8.2f,-3.94f,0f,0f,0f));
        frontLeft.addChild("facet17",ModelPartBuilder.create()
            .uv(360,62).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        root.addChild("hind",ModelPartBuilder.create()
            .uv(116,41).cuboid(-3.0f,-0.44f,-3.5f,6,8,7)
            .uv(58,62).cuboid(-3.0f,4.59f,-3.0f,6,3,6,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(392,41).cuboid(-3.5f,6.26f,-4.25f,7,3,8)
            .uv(142,41).cuboid(-4.0f,0.15f,-4.0f,8,5,8),ModelTransform.NONE);
        var hindRight=root.addChild("hindRight",ModelPartBuilder.create(),ModelTransform.of(-1.7f,8.2f,-3.94f,0f,0f,0f));
        hindRight.addChild("facet19",ModelPartBuilder.create()
            .uv(360,62).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        var hindMiddle=root.addChild("hindMiddle",ModelPartBuilder.create(),ModelTransform.of(0.0f,8.2f,-3.94f,0f,0f,0f));
        hindMiddle.addChild("facet21",ModelPartBuilder.create()
            .uv(360,62).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        var hindLeft=root.addChild("hindLeft",ModelPartBuilder.create(),ModelTransform.of(1.7f,8.2f,-3.94f,0f,0f,0f));
        hindLeft.addChild("facet23",ModelPartBuilder.create()
            .uv(360,62).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0.0f,0.0f,-0.4f,-0.15708f,0.0f,0.0f));
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(82,62).cuboid(-6.5f,-5.91f,-6.5f,13,2,7),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(264,41).cuboid(-4.0f,1.16f,-4.5f,8,3,9,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet24",ModelPartBuilder.create()
            .uv(310,62).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(0f,0.0f,13.67f,0.27925f,0.0f,0.0f));
        tail.addChild("facet25",ModelPartBuilder.create()
            .uv(256,62).cuboid(-1.5f,-1.5f,-1.5f,3,3,3),ModelTransform.of(0f,1.26f,14.67f,0.13963f,0.0f,0.0f));
        body.addChild("facet26",ModelPartBuilder.create()
            .uv(422,41).cuboid(-3.5f,-1.5f,-4.0f,7,3,8,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(-6.72f,-3.81f,-8.1f,0.0f,0.0f,-0.38397f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(422,41).cuboid(-3.5f,-1.5f,-4.0f,7,3,8,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(6.72f,-3.81f,-8.1f,0.0f,0.0f,0.38397f));
        body.addChild("facet28",ModelPartBuilder.create()
            .uv(422,41).cuboid(-3.5f,-1.5f,-4.0f,7,3,8,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.of(-6.72f,-4.3f,0.0f,0.0f,0.0f,-0.38397f));
        body.addChild("facet29",ModelPartBuilder.create()
            .uv(422,41).cuboid(-3.5f,-1.5f,-4.0f,7,3,8,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.of(6.72f,-4.3f,0.0f,0.0f,0.0f,0.38397f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(422,41).cuboid(-3.5f,-1.5f,-4.0f,7,3,8,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(-6.72f,-3.81f,8.1f,0.0f,0.0f,-0.38397f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(422,41).cuboid(-3.5f,-1.5f,-4.0f,7,3,8,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(6.72f,-3.81f,8.1f,0.0f,0.0f,0.38397f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(48,41).cuboid(-2.5f,-5.5f,-4.0f,5,11,8,new Dilation(-0.3250f,-0.3300f,-0.3600f)),ModelTransform.of(-8.49f,1.66f,-7.54f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet33",ModelPartBuilder.create()
            .uv(48,41).cuboid(-2.5f,-5.5f,-4.0f,5,11,8,new Dilation(-0.3250f,-0.3300f,-0.3600f)),ModelTransform.of(8.49f,1.66f,-7.54f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet36",ModelPartBuilder.create()
            .uv(74,41).cuboid(-2.5f,-5.5f,-4.0f,5,11,8,new Dilation(-0.3250f,-0.3300f,-0.3600f)),ModelTransform.of(-8.44f,1.96f,8.32f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet37",ModelPartBuilder.create()
            .uv(74,41).cuboid(-2.5f,-5.5f,-4.0f,5,11,8,new Dilation(-0.3250f,-0.3300f,-0.3600f)),ModelTransform.of(8.44f,1.96f,8.32f,-0.22689f,0.15708f,-0.19199f));
        front.addChild("facet38",ModelPartBuilder.create()
            .uv(184,62).cuboid(-3.0f,-2.5f,-1.5f,6,5,3,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(0f,2.04f,-2.76f,-0.24435f,0.0f,0.0f));
        body.addChild("facet39",ModelPartBuilder.create()
            .uv(452,41).cuboid(-2.0f,-3.5f,-2.0f,4,7,4),ModelTransform.of(-5.58f,5.36f,-12.72f,-0.29671f,-0.13963f,-0.41888f));
        body.addChild("facet40",ModelPartBuilder.create()
            .uv(452,41).cuboid(-2.0f,-3.5f,-2.0f,4,7,4),ModelTransform.of(5.58f,5.36f,-12.72f,-0.29671f,0.13963f,0.41888f));
        head.addChild("facet41",ModelPartBuilder.create()
            .uv(468,41).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(-6.79f,1.35f,0.5f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet42",ModelPartBuilder.create()
            .uv(468,41).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(6.79f,1.35f,0.5f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.93f,-1.54f,-6.745f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(122,62).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(214,62).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(228,62).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=1.72f; socket.yScale=1.65f; socket.zScale=0.65f;
        return model;
    }
}
