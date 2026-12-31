package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class EstopaParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-4.5f,-1f,-8.0f,9,9,16)
            .uv(156,0).cuboid(-4.0f,5.9f,-6.7f,8,3,14),ModelTransform.NONE);
        var fleece=root.addChild("fleece",ModelPartBuilder.create()
            .uv(50,0).cuboid(-5.5f,-1.36f,-4.5f,11,11,9),ModelTransform.NONE);
        fleece.addChild("facet0",ModelPartBuilder.create()
            .uv(118,0).cuboid(-6.0f,-5.5f,-3.5f,12,11,7),ModelTransform.of(0f,3.5f,-5.46f,0.08727f,0.0f,0.0f));
        fleece.addChild("facet1",ModelPartBuilder.create()
            .uv(118,0).cuboid(-6.0f,-5.5f,-3.5f,12,11,7),ModelTransform.of(0f,3.63f,5.51f,-0.06981f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(218,0).cuboid(-3.5f,-4f,-6.68f,7,7,7)
            .uv(368,0).cuboid(-4.0f,-4.98f,-5.91f,8,3,7)
            .uv(198,25).cuboid(-2.0f,0.38f,-8.75f,4,3,3)
            .uv(334,25).cuboid(-1.44f,1.1f,-8.99f,1,1,1)
            .uv(334,25).cuboid(0.44f,1.1f,-8.99f,1,1,1),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet2",ModelPartBuilder.create()
            .uv(244,25).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(-4.34f,-2.26f,-1.48f,-0.12217f,0.0f,-1.18682f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet3",ModelPartBuilder.create()
            .uv(244,25).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(4.34f,-2.26f,-1.48f,-0.12217f,0.0f,1.18682f));
        earR.addChild("facet4",ModelPartBuilder.create()
            .uv(338,25).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(-4.46f,-2.8f,-2.23f,-0.12217f,0.0f,-1.18682f));
        earL.addChild("facet5",ModelPartBuilder.create()
            .uv(338,25).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(4.46f,-2.8f,-2.23f,-0.12217f,0.0f,1.18682f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        root.addChild("front",ModelPartBuilder.create()
            .uv(200,0).cuboid(-2.0f,-0.44f,-2.5f,4,11,5)
            .uv(80,25).cuboid(-2.0f,7.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(96,25).cuboid(-2.0f,10f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(320,25).cuboid(-0.5f,10.08f,-3.18f,1,2,1),ModelTransform.NONE);
        root.addChild("hind",ModelPartBuilder.create()
            .uv(200,0).cuboid(-2.0f,-0.44f,-2.5f,4,11,5)
            .uv(80,25).cuboid(-2.0f,7.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(96,25).cuboid(-2.0f,10f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(320,25).cuboid(-0.5f,10.08f,-3.18f,1,2,1),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(0,25).cuboid(-4.0f,-5.5f,-5.98f,8,2,6,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(90,0).cuboid(-6.83f,-1.59f,-6.0f,2,8,12)
            .uv(90,0).cuboid(4.83f,-1.59f,-6.0f,2,8,12),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(398,0).cuboid(-2.5f,1.02f,-3.0f,5,4,6),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(262,0).cuboid(-6.5f,-2.76f,-5.0f,13,2,10)
            .uv(420,0).cuboid(-4.0f,-3.26f,-4.0f,8,1,8)
            .uv(28,25).cuboid(-3.5f,-3.64f,-3.5f,7,1,7)
            .uv(324,25).cuboid(-1.5f,-4.56f,-5.0f,3,1,2)
            .uv(246,0).cuboid(-6.55f,-2.26f,-3.5f,1,7,7)
            .uv(246,0).cuboid(5.55f,-2.26f,-3.5f,1,7,7)
            .uv(324,0).cuboid(-6.9f,-2.26f,-1.0f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(324,0).cuboid(5.9f,-2.26f,-1.0f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(252,25).cuboid(-7.1f,3.74f,-1.5f,1,2,3)
            .uv(252,25).cuboid(6.1f,3.74f,-1.5f,1,2,3)
            .uv(56,25).cuboid(-6.88f,-2.04f,3.0f,1,7,1)
            .uv(56,25).cuboid(5.88f,-2.04f,3.0f,1,7,1),ModelTransform.NONE);
        saddle.addChild("facet6",ModelPartBuilder.create()
            .uv(260,25).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-3.01f,4f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet7",ModelPartBuilder.create()
            .uv(294,25).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-3.11f,-4f,0.24435f,0.0f,0.0f));
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet8",ModelPartBuilder.create()
            .uv(282,25).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(0f,2.5f,8.52f,0.27925f,0.0f,0.0f));
        tail.addChild("facet9",ModelPartBuilder.create()
            .uv(212,25).cuboid(-1.5f,-1.5f,-1.5f,3,3,3),ModelTransform.of(0f,3.76f,9.52f,0.13963f,0.0f,0.0f));
        head.addChild("facet10",ModelPartBuilder.create()
            .uv(114,25).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(-4.61f,2.285f,-4.59f,0.14357f,0.0f,0.57297f));
        head.addChild("facet11",ModelPartBuilder.create()
            .uv(114,25).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(4.61f,2.285f,-4.59f,0.14357f,0.0f,-0.57297f));
        head.addChild("facet12",ModelPartBuilder.create()
            .uv(224,25).cuboid(-0.5f,-2.5f,-0.5f,1,5,1),ModelTransform.of(-4.405f,1.88f,-3.22f,0.22498f,0.0f,0.59339f));
        head.addChild("facet13",ModelPartBuilder.create()
            .uv(224,25).cuboid(-0.5f,-2.5f,-0.5f,1,5,1),ModelTransform.of(4.405f,1.88f,-3.22f,0.22498f,0.0f,-0.59339f));
        head.addChild("facet14",ModelPartBuilder.create()
            .uv(290,25).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(-4.2f,1.475f,-1.85f,0.3399f,0.0f,0.62368f));
        head.addChild("facet15",ModelPartBuilder.create()
            .uv(290,25).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(4.2f,1.475f,-1.85f,0.3399f,0.0f,-0.62368f));
        head.addChild("facet16",ModelPartBuilder.create()
            .uv(118,25).cuboid(-1.5f,-2.0f,-1.5f,3,4,3),ModelTransform.of(0f,-5.74f,-4.0f,-0.41888f,0.0f,0.0f));
        head.addChild("facet17",ModelPartBuilder.create()
            .uv(314,25).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(0f,-7.74f,-3.1f,-0.41888f,0.0f,0.0f));
        head.addChild("facet18",ModelPartBuilder.create()
            .uv(118,25).cuboid(-1.5f,-2.0f,-1.5f,3,4,3,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-5.33f,-1.8f,-0.41888f,0.0f,0.0f));
        head.addChild("facet19",ModelPartBuilder.create()
            .uv(314,25).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(0f,-7.33f,-0.9f,-0.41888f,0.0f,0.0f));
        head.addChild("facet20",ModelPartBuilder.create()
            .uv(228,25).cuboid(-1.5f,-1.5f,-1.5f,3,3,3),ModelTransform.of(0f,-4.42f,0.4f,-0.41888f,0.0f,0.0f));
        head.addChild("facet21",ModelPartBuilder.create()
            .uv(314,25).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(0f,-5.92f,1.3f,-0.41888f,0.0f,0.0f));
        fleece.addChild("facet22",ModelPartBuilder.create()
            .uv(60,25).cuboid(-0.5f,-3.5f,-0.5f,1,7,1),ModelTransform.of(-6.24f,7.1f,4.4f,0.12759f,0.0f,0.2761f));
        fleece.addChild("facet23",ModelPartBuilder.create()
            .uv(60,25).cuboid(-0.5f,-3.5f,-0.5f,1,7,1),ModelTransform.of(6.24f,7.1f,4.4f,0.12759f,0.0f,-0.2761f));
        fleece.addChild("facet24",ModelPartBuilder.create()
            .uv(130,25).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(-6.035f,6.695f,5.77f,0.19567f,0.0f,0.24362f));
        fleece.addChild("facet25",ModelPartBuilder.create()
            .uv(130,25).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(6.035f,6.695f,5.77f,0.19567f,0.0f,-0.24362f));
        fleece.addChild("facet26",ModelPartBuilder.create()
            .uv(240,25).cuboid(-0.5f,-2.5f,-0.5f,1,5,1),ModelTransform.of(-5.83f,6.29f,7.14f,0.28729f,0.0f,0.19827f));
        fleece.addChild("facet27",ModelPartBuilder.create()
            .uv(240,25).cuboid(-0.5f,-2.5f,-0.5f,1,5,1),ModelTransform.of(5.83f,6.29f,7.14f,0.28729f,0.0f,-0.19827f));
        fleece.addChild("facet28",ModelPartBuilder.create()
            .uv(60,25).cuboid(-0.5f,-3.5f,-0.5f,1,7,1),ModelTransform.of(-6.24f,7.1f,-5.6f,0.12759f,0.0f,0.2761f));
        fleece.addChild("facet29",ModelPartBuilder.create()
            .uv(60,25).cuboid(-0.5f,-3.5f,-0.5f,1,7,1),ModelTransform.of(6.24f,7.1f,-5.6f,0.12759f,0.0f,-0.2761f));
        fleece.addChild("facet30",ModelPartBuilder.create()
            .uv(130,25).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(-6.035f,6.695f,-4.23f,0.19567f,0.0f,0.24362f));
        fleece.addChild("facet31",ModelPartBuilder.create()
            .uv(130,25).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(6.035f,6.695f,-4.23f,0.19567f,0.0f,-0.24362f));
        fleece.addChild("facet32",ModelPartBuilder.create()
            .uv(240,25).cuboid(-0.5f,-2.5f,-0.5f,1,5,1),ModelTransform.of(-5.83f,6.29f,-2.86f,0.28729f,0.0f,0.19827f));
        fleece.addChild("facet33",ModelPartBuilder.create()
            .uv(240,25).cuboid(-0.5f,-2.5f,-0.5f,1,5,1),ModelTransform.of(5.83f,6.29f,-2.86f,0.28729f,0.0f,-0.19827f));
        tail.addChild("facet34",ModelPartBuilder.create()
            .uv(64,25).cuboid(-2.0f,-2.0f,-2.0f,4,4,4),ModelTransform.of(0f,3.7f,9.27f,0.36652f,0.0f,0.0f));
        body.addChild("facet35",ModelPartBuilder.create()
            .uv(330,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(-3.99f,3.17f,-4.64f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet36",ModelPartBuilder.create()
            .uv(330,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(3.99f,3.17f,-4.64f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet39",ModelPartBuilder.create()
            .uv(308,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(-3.94f,3.85f,5.12f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet40",ModelPartBuilder.create()
            .uv(308,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(3.94f,3.85f,5.12f,-0.22689f,0.15708f,-0.19199f));
        body.addChild("facet45",ModelPartBuilder.create()
            .uv(468,0).cuboid(-1.5f,-2.0f,-2.5f,3,4,5),ModelTransform.of(-4.4f,3.97f,-5.96f,-0.33161f,-0.2618f,-0.08727f));
        body.addChild("facet46",ModelPartBuilder.create()
            .uv(468,0).cuboid(-1.5f,-2.0f,-2.5f,3,4,5),ModelTransform.of(4.4f,3.97f,-5.96f,-0.33161f,0.2618f,0.08727f));
        head.addChild("facet49",ModelPartBuilder.create()
            .uv(146,25).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(-3.29f,-0.05f,-1.85f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet50",ModelPartBuilder.create()
            .uv(146,25).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(3.29f,-0.05f,-1.85f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(2.29f,-0.95f,-6.415f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(484,0).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(170,25).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(184,25).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2f; socket.yScale=1.15f; socket.zScale=0.65f;
        return model;
    }
}
