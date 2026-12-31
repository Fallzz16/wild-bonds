package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class DunarioParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-5.0f,-8f,-17.0f,10,11,22)
            .uv(90,0).cuboid(-4.5f,0.34f,-13.4f,9,4,15),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(138,0).cuboid(-5.5f,-5.5f,-4.0f,11,11,8),ModelTransform.of(0f,-2.22f,-13f,0.10472f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(176,0).cuboid(-5.5f,-5.5f,-4.0f,11,11,8),ModelTransform.of(0f,-2.41f,1.35f,-0.06981f,0.0f,0.0f));
        body.addChild("facet2",ModelPartBuilder.create()
            .uv(476,0).cuboid(-3.5f,-3.5f,-1.5f,7,7,3),ModelTransform.of(0f,-1.4f,-16.4f,-0.13963f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(64,0).cuboid(-3.0f,-6.25f,-1.79f,6,13,7)
            .uv(224,0).cuboid(-3.5f,-11f,-5.1f,7,7,9)
            .uv(0,33).cuboid(-2.5f,-9.5f,-7.85f,5,5,5)
            .uv(108,33).cuboid(-2.0f,-12.2f,-2.46f,4,3,6)
            .uv(210,33).cuboid(-3.0f,-8.92f,-9.61f,6,4,4)
            .uv(58,43).cuboid(-1.88f,-8.02f,-10.04f,1,1,1)
            .uv(58,43).cuboid(0.88f,-8.02f,-10.04f,1,1,1)
            .uv(434,33).cuboid(-2.5f,-5.63f,-9.8f,5,1,4,new Dilation(0.0625f,0.0f,0.0f))
            .uv(380,33).cuboid(-2.5f,-5f,-9.3f,5,2,4,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        head.addChild("facet3",ModelPartBuilder.create()
            .uv(442,0).cuboid(-2.0f,-4.5f,-1.0f,4,9,2),ModelTransform.of(0f,1.12f,-1.31f,0.06981f,0.0f,0.0f));
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet4",ModelPartBuilder.create()
            .uv(398,33).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(-3.62f,-10.58f,2.77f,-0.19199f,0.0f,-0.85521f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet5",ModelPartBuilder.create()
            .uv(398,33).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(3.62f,-10.58f,2.77f,-0.19199f,0.0f,0.85521f));
        earR.addChild("facet6",ModelPartBuilder.create()
            .uv(490,33).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(-3.92f,-10.72f,2.16f,-0.19199f,0.0f,-0.85521f));
        earL.addChild("facet7",ModelPartBuilder.create()
            .uv(490,33).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(3.92f,-10.72f,2.16f,-0.19199f,0.0f,0.85521f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        var front=root.addChild("front",ModelPartBuilder.create()
            .uv(20,33).cuboid(-2.0f,-2f,-2.0f,4,6,4)
            .uv(230,33).cuboid(-1.5f,3.7f,-1.5f,3,5,3)
            .uv(316,33).cuboid(-2.5f,8.84f,-2.67f,5,1,6),ModelTransform.NONE);
        front.addChild("facet8",ModelPartBuilder.create()
            .uv(406,33).cuboid(-2.0f,-1.0f,-2.0f,4,2,4),ModelTransform.of(0f,7.58f,0.25f,0.15708f,0.0f,0.0f));
        front.addChild("facet9",ModelPartBuilder.create()
            .uv(422,33).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(-1.07f,9.0f,-0.39f,0.0f,0.05236f,0.0f));
        front.addChild("facet10",ModelPartBuilder.create()
            .uv(422,33).cuboid(-1.0f,-1.0f,-2.0f,2,2,4,new Dilation(0.0f,0.03125f,0.0f)),ModelTransform.of(1.07f,9.0f,-0.39f,0.0f,-0.05236f,0.0f));
        var hind=root.addChild("hind",ModelPartBuilder.create()
            .uv(20,33).cuboid(-2.0f,-2f,-1.0f,4,6,4)
            .uv(230,33).cuboid(-1.5f,3.7f,-0.5f,3,5,3)
            .uv(316,33).cuboid(-2.5f,8.84f,-2.67f,5,1,6),ModelTransform.NONE);
        hind.addChild("facet11",ModelPartBuilder.create()
            .uv(406,33).cuboid(-2.0f,-1.0f,-2.0f,4,2,4),ModelTransform.of(0f,7.58f,1.25f,0.15708f,0.0f,0.0f));
        hind.addChild("facet12",ModelPartBuilder.create()
            .uv(422,33).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(-1.07f,9.0f,0.61f,0.0f,0.05236f,0.0f));
        hind.addChild("facet13",ModelPartBuilder.create()
            .uv(422,33).cuboid(-1.0f,-1.0f,-2.0f,2,2,4,new Dilation(0.0f,0.03125f,0.0f)),ModelTransform.of(1.07f,9.0f,0.61f,0.0f,-0.05236f,0.0f));
        var armor=root.addChild("armor",ModelPartBuilder.create(),ModelTransform.NONE);
        armor.addChild("facet14",ModelPartBuilder.create()
            .uv(256,0).cuboid(-1.0f,-3.5f,-4.0f,2,7,8),ModelTransform.of(-5.63f,-3.5f,-12f,0.22689f,0.0f,0.0f));
        armor.addChild("facet15",ModelPartBuilder.create()
            .uv(256,0).cuboid(-1.0f,-3.5f,-4.0f,2,7,8),ModelTransform.of(5.63f,-3.5f,-12f,0.22689f,0.0f,0.0f));
        armor.addChild("facet16",ModelPartBuilder.create()
            .uv(364,0).cuboid(-1.0f,-3.0f,-3.5f,2,6,7),ModelTransform.of(-5.82f,-5.0f,1f,-0.24435f,0.0f,0.0f));
        armor.addChild("facet17",ModelPartBuilder.create()
            .uv(364,0).cuboid(-1.0f,-3.0f,-3.5f,2,6,7),ModelTransform.of(5.82f,-5.0f,1f,-0.24435f,0.0f,0.0f));
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(36,33).cuboid(-4.0f,-11.68f,-5.55f,8,2,8),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(242,33).cuboid(-2.5f,1.64f,-2.07f,5,3,5),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(398,0).cuboid(-6.0f,-8.65f,-10.52f,12,2,10)
            .uv(128,33).cuboid(-4.0f,-9.15f,-9.52f,8,1,8)
            .uv(262,33).cuboid(-3.5f,-9.53f,-9.02f,7,1,7)
            .uv(34,43).cuboid(-1.5f,-10.45f,-10.52f,3,1,2)
            .uv(316,0).cuboid(-6.05f,-8.15f,-9.02f,1,7,7)
            .uv(316,0).cuboid(5.05f,-8.15f,-9.02f,1,7,7)
            .uv(454,0).cuboid(-6.4f,-8.15f,-6.52f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(454,0).cuboid(5.4f,-8.15f,-6.52f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(452,33).cuboid(-6.6f,-2.15f,-7.02f,1,2,3)
            .uv(452,33).cuboid(5.6f,-2.15f,-7.02f,1,2,3)
            .uv(290,33).cuboid(-6.38f,-7.93f,-2.52f,1,7,1)
            .uv(290,33).cuboid(5.38f,-7.93f,-2.52f,1,7,1),ModelTransform.NONE);
        saddle.addChild("facet18",ModelPartBuilder.create()
            .uv(460,33).cuboid(-4.5f,-1.5f,-1.0f,9,3,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-8.9f,-1.52f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet19",ModelPartBuilder.create()
            .uv(0,43).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-9.0f,-9.52f,0.24435f,0.0f,0.0f));
        var bridle=root.addChild("bridle",ModelPartBuilder.create()
            .uv(20,43).cuboid(-3.91f,-6.55f,-5.46f,1,2,2)
            .uv(20,43).cuboid(2.91f,-6.55f,-5.46f,1,2,2)
            .uv(44,43).cuboid(-3.0f,-10.01f,-7.01f,6,2,1,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        bridle.addChild("facet20",ModelPartBuilder.create()
            .uv(338,33).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(-3.37f,-6.8f,-2.5f,-0.43633f,0.0f,0.0f));
        bridle.addChild("facet21",ModelPartBuilder.create()
            .uv(338,33).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(3.37f,-6.8f,-2.5f,-0.43633f,0.0f,0.0f));
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet22",ModelPartBuilder.create()
            .uv(382,0).cuboid(-2.0f,-4.5f,-2.0f,4,9,4),ModelTransform.of(0f,4.75f,2.35f,-0.06981f,0.0f,0.0f));
        tail.addChild("facet23",ModelPartBuilder.create()
            .uv(68,33).cuboid(-1.5f,-3.5f,-1.5f,3,7,3),ModelTransform.of(0f,10.92f,2.63f,0.13963f,0.0f,0.0f));
        tail.addChild("facet24",ModelPartBuilder.create()
            .uv(482,33).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(0f,14.5f,3.28f,0.22689f,0.0f,0.0f));
        body.addChild("facet25",ModelPartBuilder.create()
            .uv(332,0).cuboid(-4.5f,-3.5f,-3.5f,9,7,7),ModelTransform.of(0f,-7.15f,2.36f,-0.19199f,0.0f,0.0f));
        body.addChild("facet26",ModelPartBuilder.create()
            .uv(294,33).cuboid(-3.0f,-1.5f,-2.5f,6,3,5),ModelTransform.of(0f,-10.89f,2.73f,-0.13963f,0.0f,0.0f));
        var mane=root.addChild("mane",ModelPartBuilder.create(),ModelTransform.NONE);
        mane.addChild("facet27",ModelPartBuilder.create()
            .uv(214,0).cuboid(-1.0f,-8.0f,-1.5f,2,16,3),ModelTransform.of(0f,-2.6f,4.72f,-0.10472f,0.0f,0.0f));
        head.addChild("facet28",ModelPartBuilder.create()
            .uv(26,43).cuboid(-0.5f,-0.5f,-1.5f,1,1,3,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.of(-3.06f,-9.48f,-3.61f,0.0f,0.0f,-0.06981f));
        head.addChild("facet29",ModelPartBuilder.create()
            .uv(26,43).cuboid(-0.5f,-0.5f,-1.5f,1,1,3,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.of(3.06f,-9.48f,-3.61f,0.0f,0.0f,0.06981f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(276,0).cuboid(-1.5f,-4.0f,-3.5f,3,8,7,new Dilation(-0.1950f,-0.2400f,-0.3150f)),ModelTransform.of(-4.49f,-2.57f,-12.38f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(276,0).cuboid(-1.5f,-4.0f,-3.5f,3,8,7,new Dilation(-0.1950f,-0.2400f,-0.3150f)),ModelTransform.of(4.49f,-2.57f,-12.38f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet34",ModelPartBuilder.create()
            .uv(296,0).cuboid(-1.5f,-4.0f,-3.5f,3,8,7,new Dilation(-0.1950f,-0.2400f,-0.3150f)),ModelTransform.of(-4.44f,-2.35f,1.04f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet35",ModelPartBuilder.create()
            .uv(296,0).cuboid(-1.5f,-4.0f,-3.5f,3,8,7,new Dilation(-0.1950f,-0.2400f,-0.3150f)),ModelTransform.of(4.44f,-2.35f,1.04f,-0.22689f,0.15708f,-0.19199f));
        body.addChild("facet36",ModelPartBuilder.create()
            .uv(460,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5),ModelTransform.of(-2.75f,-0.27f,-16.56f,0.33161f,-0.20944f,-0.22689f));
        body.addChild("facet37",ModelPartBuilder.create()
            .uv(460,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5),ModelTransform.of(2.75f,-0.27f,-16.56f,0.33161f,0.20944f,0.22689f));
        body.addChild("facet40",ModelPartBuilder.create()
            .uv(176,33).cuboid(-1.5f,-2.0f,-2.5f,3,4,5),ModelTransform.of(-4.9f,-2.37f,-14.0f,-0.33161f,-0.2618f,-0.08727f));
        body.addChild("facet41",ModelPartBuilder.create()
            .uv(176,33).cuboid(-1.5f,-2.0f,-2.5f,3,4,5),ModelTransform.of(4.9f,-2.37f,-14.0f,-0.33161f,0.2618f,0.08727f));
        head.addChild("facet44",ModelPartBuilder.create()
            .uv(96,33).cuboid(-1.0f,-3.0f,-2.0f,2,6,4),ModelTransform.of(-2.76f,0.65f,3.18f,0.24435f,-0.12217f,0.15708f));
        head.addChild("facet45",ModelPartBuilder.create()
            .uv(96,33).cuboid(-1.0f,-3.0f,-2.0f,2,6,4),ModelTransform.of(2.76f,0.65f,3.18f,0.24435f,0.12217f,-0.15708f));
        head.addChild("facet46",ModelPartBuilder.create()
            .uv(342,33).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(-1.58f,-2.81f,4.59f,0.38397f,-0.15708f,-0.19199f));
        head.addChild("facet47",ModelPartBuilder.create()
            .uv(342,33).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(1.58f,-2.81f,4.59f,0.38397f,0.15708f,0.19199f));
        head.addChild("facet48",ModelPartBuilder.create()
            .uv(342,33).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(-1.58f,-0.2f,4.78f,0.38397f,-0.15708f,-0.19199f));
        head.addChild("facet49",ModelPartBuilder.create()
            .uv(342,33).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(1.58f,-0.2f,4.78f,0.38397f,0.15708f,0.19199f));
        head.addChild("facet50",ModelPartBuilder.create()
            .uv(342,33).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(-1.58f,2.41f,4.97f,0.38397f,-0.15708f,-0.19199f));
        head.addChild("facet51",ModelPartBuilder.create()
            .uv(342,33).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(1.58f,2.41f,4.97f,0.38397f,0.15708f,0.19199f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.425f,-8.0f,-3.69f,0f,-1.5708f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(192,33).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(352,33).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.705f,-2.55f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(366,33).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.705f,-2.55f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2.0f; socket.yScale=1.18f; socket.zScale=0.18f;
        return model;
    }
}
