package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class MarinhoParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-4.5f,-7f,-0.75f,9,7,14)
            .uv(154,0).cuboid(-4.0f,-2f,-0.55f,8,3,12)
            .uv(194,0).cuboid(-7.5f,-5.8f,-0.4f,15,2,13)
            .uv(98,0).cuboid(-7.0f,-8.37f,-0.96f,14,4,14)
            .uv(46,0).cuboid(-5.5f,-9.7f,-1.35f,11,4,15)
            .uv(178,36).cuboid(-3.0f,-10.2f,-1.3f,6,2,5)
            .uv(178,36).cuboid(-3.0f,-10.74f,3.62f,6,2,5,new Dilation(0.03125f,0.0f,0.0f))
            .uv(178,36).cuboid(-3.0f,-10.2f,8.54f,6,2,5),ModelTransform.NONE);
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(30,21).cuboid(-4.5f,-3.5f,-3.68f,9,7,7)
            .uv(198,21).cuboid(-3.5f,-4.11f,-3.47f,7,4,6)
            .uv(0,36).cuboid(-4.0f,1.23f,-4.5f,8,3,6)
            .uv(28,36).cuboid(-2.5f,-0.1f,-8.3f,5,3,6)
            .uv(200,36).cuboid(-2.0f,2.38f,-8.71f,4,1,6)
            .uv(220,36).cuboid(-2.0f,2.83f,-8.59f,4,1,6,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet0",ModelPartBuilder.create()
            .uv(0,21).cuboid(-2.5f,-2.5f,-5.0f,5,5,10),ModelTransform.of(0f,-0.2f,5f,-0.06981f,0.0f,0.0f));
        tail.addChild("facet1",ModelPartBuilder.create()
            .uv(148,21).cuboid(-2.0f,-1.0f,-4.5f,4,2,9),ModelTransform.of(0f,1.72f,4.6f,-0.06981f,0.0f,0.0f));
        var fluke=root.addChild("fluke",ModelPartBuilder.create(),ModelTransform.NONE);
        fluke.addChild("facet2",ModelPartBuilder.create()
            .uv(110,45).cuboid(-3.5f,-1.0f,-2.0f,7,2,4),ModelTransform.of(-3.16f,0.05f,1.6f,0.03491f,0.27925f,0.0f));
        fluke.addChild("facet3",ModelPartBuilder.create()
            .uv(110,45).cuboid(-3.5f,-1.0f,-2.0f,7,2,4),ModelTransform.of(3.16f,0.05f,1.6f,0.03491f,-0.27925f,0.0f));
        fluke.addChild("facet4",ModelPartBuilder.create()
            .uv(146,45).cuboid(-2.0f,-0.5f,-2.0f,4,1,4),ModelTransform.of(-5.9f,0.04f,3.16f,0.06981f,0.36652f,0.0f));
        fluke.addChild("facet5",ModelPartBuilder.create()
            .uv(146,45).cuboid(-2.0f,-0.5f,-2.0f,4,1,4),ModelTransform.of(5.9f,0.04f,3.16f,0.06981f,-0.36652f,0.0f));
        var finR=root.addChild("finR",ModelPartBuilder.create(),ModelTransform.NONE);
        finR.addChild("facet6",ModelPartBuilder.create()
            .uv(0,45).cuboid(-3.0f,-1.0f,-2.5f,6,2,5),ModelTransform.of(-2.45f,0.0f,1f,0.0f,0.27925f,0.0f));
        finR.addChild("facet7",ModelPartBuilder.create()
            .uv(22,45).cuboid(-2.0f,-1.0f,-2.5f,4,2,5),ModelTransform.of(-5.49f,0.08f,3f,0.0f,0.55851f,0.0f));
        finR.addChild("facet8",ModelPartBuilder.create()
            .uv(162,45).cuboid(-1.5f,-0.5f,-2.0f,3,1,4),ModelTransform.of(-7.49f,0.04f,5.39f,0.0f,0.55851f,0.0f));
        var finL=root.addChild("finL",ModelPartBuilder.create(),ModelTransform.NONE);
        finL.addChild("facet9",ModelPartBuilder.create()
            .uv(0,45).cuboid(-3.0f,-1.0f,-2.5f,6,2,5),ModelTransform.of(2.45f,0.0f,1f,0.0f,-0.27925f,0.0f));
        finL.addChild("facet10",ModelPartBuilder.create()
            .uv(22,45).cuboid(-2.0f,-1.0f,-2.5f,4,2,5),ModelTransform.of(5.49f,0.08f,3f,0.0f,-0.55851f,0.0f));
        finL.addChild("facet11",ModelPartBuilder.create()
            .uv(162,45).cuboid(-1.5f,-0.5f,-2.0f,3,1,4),ModelTransform.of(7.49f,0.04f,5.39f,0.0f,-0.55851f,0.0f));
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(40,45).cuboid(-3.5f,-4.93f,-3.4f,7,2,5,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(100,36).cuboid(-3.0f,-3.37f,3.0f,6,4,4),ModelTransform.NONE);
        body.addChild("facet12",ModelPartBuilder.create()
            .uv(120,36).cuboid(-2.0f,-1.5f,-2.5f,4,3,5),ModelTransform.of(-4.93f,-7.36f,1.2f,0.0f,0.0f,-0.33161f));
        body.addChild("facet13",ModelPartBuilder.create()
            .uv(120,36).cuboid(-2.0f,-1.5f,-2.5f,4,3,5),ModelTransform.of(4.93f,-7.36f,1.2f,0.0f,0.0f,0.33161f));
        body.addChild("facet14",ModelPartBuilder.create()
            .uv(120,36).cuboid(-2.0f,-1.5f,-2.5f,4,3,5),ModelTransform.of(-4.93f,-7.78f,6.12f,0.0f,0.0f,-0.33161f));
        body.addChild("facet15",ModelPartBuilder.create()
            .uv(120,36).cuboid(-2.0f,-1.5f,-2.5f,4,3,5),ModelTransform.of(4.93f,-7.78f,6.12f,0.0f,0.0f,0.33161f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(120,36).cuboid(-2.0f,-1.5f,-2.5f,4,3,5),ModelTransform.of(-4.93f,-7.36f,11.04f,0.0f,0.0f,-0.33161f));
        body.addChild("facet17",ModelPartBuilder.create()
            .uv(120,36).cuboid(-2.0f,-1.5f,-2.5f,4,3,5),ModelTransform.of(4.93f,-7.36f,11.04f,0.0f,0.0f,0.33161f));
        var armor=root.addChild("armor",ModelPartBuilder.create(),ModelTransform.NONE);
        armor.addChild("facet18",ModelPartBuilder.create()
            .uv(62,21).cuboid(-1.0f,-2.5f,-4.5f,2,5,9),ModelTransform.of(-6.86f,-6.7f,5f,0.0f,0.0f,-0.20944f));
        armor.addChild("facet19",ModelPartBuilder.create()
            .uv(62,21).cuboid(-1.0f,-2.5f,-4.5f,2,5,9),ModelTransform.of(6.86f,-6.7f,5f,0.0f,0.0f,0.20944f));
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(106,21).cuboid(-5.5f,-11.74f,0.56f,11,2,10)
            .uv(50,36).cuboid(-4.0f,-12.24f,1.56f,8,1,8)
            .uv(138,36).cuboid(-3.5f,-12.62f,2.06f,7,1,7)
            .uv(230,45).cuboid(-1.5f,-13.54f,0.56f,3,1,2)
            .uv(224,21).cuboid(-5.55f,-11.24f,2.06f,1,3,7)
            .uv(224,21).cuboid(4.55f,-11.24f,2.06f,1,3,7)
            .uv(64,45).cuboid(-5.9f,-11.24f,4.56f,1,5,2,new Dilation(0.0f,0.03125f,0.03125f))
            .uv(64,45).cuboid(4.9f,-11.24f,4.56f,1,5,2,new Dilation(0.0f,0.03125f,0.03125f))
            .uv(176,45).cuboid(-6.1f,-9.24f,4.06f,1,2,3)
            .uv(176,45).cuboid(5.1f,-9.24f,4.06f,1,2,3)
            .uv(206,45).cuboid(-5.88f,-11.02f,8.56f,1,3,1,new Dilation(0.0f,0.0f,0.0625f))
            .uv(206,45).cuboid(4.88f,-11.02f,8.56f,1,3,1,new Dilation(0.0f,0.0f,0.0625f))
            .uv(132,45).cuboid(-7.64f,-8.19f,4.56f,1,4,2,new Dilation(0.0f,0.0f,0.03125f))
            .uv(132,45).cuboid(6.64f,-8.19f,4.56f,1,4,2,new Dilation(0.0f,0.0f,0.03125f))
            .uv(176,45).cuboid(-7.86f,-6.84f,4.06f,1,2,3)
            .uv(176,45).cuboid(6.86f,-6.84f,4.06f,1,2,3),ModelTransform.NONE);
        saddle.addChild("facet20",ModelPartBuilder.create()
            .uv(184,45).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-11.99f,9.56f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet21",ModelPartBuilder.create()
            .uv(210,45).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-12.09f,1.56f,0.24435f,0.0f,0.0f));
        saddle.addChild("facet22",ModelPartBuilder.create()
            .uv(138,45).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(-6.21f,-8.76f,5.56f,0.0f,0.0f,0.48869f));
        saddle.addChild("facet23",ModelPartBuilder.create()
            .uv(138,45).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(6.21f,-8.76f,5.56f,0.0f,0.0f,-0.48869f));
        head.addChild("facet24",ModelPartBuilder.create()
            .uv(166,36).cuboid(-1.0f,-2.0f,-2.0f,2,4,4),ModelTransform.of(-4.17f,0.82f,1.27f,0.20944f,-0.20944f,0.24435f));
        head.addChild("facet25",ModelPartBuilder.create()
            .uv(166,36).cuboid(-1.0f,-2.0f,-2.0f,2,4,4),ModelTransform.of(4.17f,0.82f,1.27f,0.20944f,0.20944f,-0.24435f));
        body.addChild("facet26",ModelPartBuilder.create()
            .uv(84,21).cuboid(-1.5f,-2.5f,-4.0f,3,5,8),ModelTransform.of(-4.17f,-2.94f,3.57f,0.15708f,-0.19199f,0.24435f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(84,21).cuboid(-1.5f,-2.5f,-4.0f,3,5,8),ModelTransform.of(4.17f,-2.94f,3.57f,0.15708f,0.19199f,-0.24435f));
        body.addChild("facet28",ModelPartBuilder.create()
            .uv(70,45).cuboid(-1.0f,-1.5f,-2.0f,2,3,4,new Dilation(-0.1100f,-0.1050f,-0.2400f)),ModelTransform.of(-4.77f,-4.79f,4.5f,0.17453f,-0.22689f,0.36652f));
        body.addChild("facet29",ModelPartBuilder.create()
            .uv(70,45).cuboid(-1.0f,-1.5f,-2.0f,2,3,4,new Dilation(-0.1100f,-0.1050f,-0.2400f)),ModelTransform.of(4.77f,-4.79f,4.5f,0.17453f,0.22689f,-0.36652f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(70,45).cuboid(-1.0f,-1.5f,-2.0f,2,3,4,new Dilation(-0.1100f,-0.1050f,-0.2400f)),ModelTransform.of(-4.58f,-4.31f,7.74f,0.17453f,-0.22689f,0.36652f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(70,45).cuboid(-1.0f,-1.5f,-2.0f,2,3,4,new Dilation(-0.1100f,-0.1050f,-0.2400f)),ModelTransform.of(4.58f,-4.31f,7.74f,0.17453f,0.22689f,-0.36652f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(70,45).cuboid(-1.0f,-1.5f,-2.0f,2,3,4,new Dilation(-0.1100f,-0.1050f,-0.2400f)),ModelTransform.of(-4.39f,-3.83f,10.98f,0.17453f,-0.22689f,0.36652f));
        body.addChild("facet33",ModelPartBuilder.create()
            .uv(70,45).cuboid(-1.0f,-1.5f,-2.0f,2,3,4,new Dilation(-0.1100f,-0.1050f,-0.2400f)),ModelTransform.of(4.39f,-3.83f,10.98f,0.17453f,0.22689f,-0.36652f));
        body.addChild("facet34",ModelPartBuilder.create()
            .uv(174,21).cuboid(-1.5f,-1.0f,-4.5f,3,2,9),ModelTransform.of(-3.0328f,-1.51f,6.11f,0.12217f,-0.15708f,-0.24435f));
        body.addChild("facet35",ModelPartBuilder.create()
            .uv(174,21).cuboid(-1.5f,-1.0f,-4.5f,3,2,9),ModelTransform.of(3.0328f,-1.51f,6.11f,0.12217f,0.15708f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.48f,-0.25f,-3.25f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(82,36).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(82,45).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(96,45).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,256,256).createModel();
        var socket=model.getChild("socket");
        socket.xScale=1.72f; socket.yScale=1.56f; socket.zScale=1f;
        return model;
    }
}
