package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class CouracaParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-5.0f,-0.24f,-10.0f,10,8,16)
            .uv(228,0).cuboid(-4.0f,5.62f,-8.0f,8,3,12)
            .uv(52,0).cuboid(-6.5f,1.62f,-10.5f,13,2,17)
            .uv(112,0).cuboid(-6.0f,0.22f,-10.0f,12,3,16,new Dilation(0.0f,0.0f,0.03125f))
            .uv(100,24).cuboid(-3.0f,-1.2f,-9.63f,6,3,5)
            .uv(100,24).cuboid(-3.0f,-1.76f,-4.5f,6,3,5)
            .uv(100,24).cuboid(-3.0f,-1.2f,0.63f,6,3,5),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(268,0).cuboid(-5.5f,-4.0f,-3.0f,11,8,6),ModelTransform.of(0f,3.44f,-7.28f,0.06981f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(302,0).cuboid(-5.5f,-3.5f,-3.0f,11,7,6),ModelTransform.of(0f,3.57f,3.44f,-0.08727f,0.0f,0.0f));
        root.addChild("armor",ModelPartBuilder.create()
            .uv(168,0).cuboid(-6.59f,0.1f,-7.5f,2,5,11)
            .uv(168,0).cuboid(4.59f,0.1f,-7.5f,2,5,11),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(336,0).cuboid(-7.0f,-1.09f,-7.0f,14,2,10)
            .uv(472,0).cuboid(-4.0f,-1.59f,-6.0f,8,1,8)
            .uv(122,24).cuboid(-3.5f,-1.97f,-5.5f,7,1,7)
            .uv(414,24).cuboid(-1.5f,-2.89f,-7.0f,3,1,2)
            .uv(384,0).cuboid(-7.05f,-0.59f,-5.5f,1,5,7)
            .uv(384,0).cuboid(6.05f,-0.59f,-5.5f,1,5,7)
            .uv(504,0).cuboid(-7.4f,-0.59f,-3.0f,1,7,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(504,0).cuboid(6.4f,-0.59f,-3.0f,1,7,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(356,24).cuboid(-7.6f,3.41f,-3.5f,1,2,3)
            .uv(356,24).cuboid(6.6f,3.41f,-3.5f,1,2,3)
            .uv(316,24).cuboid(-7.38f,-0.37f,1.0f,1,5,1)
            .uv(316,24).cuboid(6.38f,-0.37f,1.0f,1,5,1),ModelTransform.NONE);
        saddle.addChild("facet2",ModelPartBuilder.create()
            .uv(364,24).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-1.34f,2f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet3",ModelPartBuilder.create()
            .uv(386,24).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-1.44f,-6f,0.24435f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(194,0).cuboid(-4.5f,-4f,-7.85f,9,8,8)
            .uv(0,24).cuboid(-4.5f,0.46f,-8.5f,9,4,5,new Dilation(0.03125f,0.0f,0.0f))
            .uv(320,24).cuboid(-2.5f,0.22f,-10.37f,5,3,3)
            .uv(440,24).cuboid(-1.675f,0.94f,-10.61f,1,1,1)
            .uv(440,24).cuboid(0.675f,0.94f,-10.61f,1,1,1)
            .uv(150,24).cuboid(-4.5f,-4.69f,-7.37f,9,2,6,new Dilation(0.03125f,0.0f,0.0f))
            .uv(198,24).cuboid(-4.84f,0.3f,-7.0f,1,3,4)
            .uv(198,24).cuboid(3.84f,0.3f,-7.0f,1,3,4),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet4",ModelPartBuilder.create()
            .uv(336,24).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(-3.91f,-3.46f,-2.8f,-0.12217f,0.0f,-0.68068f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet5",ModelPartBuilder.create()
            .uv(336,24).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(3.91f,-3.46f,-2.8f,-0.12217f,0.0f,0.68068f));
        earR.addChild("facet6",ModelPartBuilder.create()
            .uv(424,24).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(-4.03f,-4.0f,-3.55f,-0.12217f,0.0f,-0.68068f));
        earL.addChild("facet7",ModelPartBuilder.create()
            .uv(424,24).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(4.03f,-4.0f,-3.55f,-0.12217f,0.0f,0.68068f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        root.addChild("front",ModelPartBuilder.create()
            .uv(454,0).cuboid(-2.0f,-0.44f,-2.5f,4,5,5)
            .uv(208,24).cuboid(-2.0f,1.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(224,24).cuboid(-2.0f,4f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(430,24).cuboid(-0.5f,4.08f,-3.18f,1,2,1)
            .uv(242,24).cuboid(-2.5f,4.94f,-3.25f,5,1,6),ModelTransform.NONE);
        root.addChild("hind",ModelPartBuilder.create()
            .uv(454,0).cuboid(-2.0f,-0.44f,-2.5f,4,5,5)
            .uv(208,24).cuboid(-2.0f,1.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(224,24).cuboid(-2.0f,4f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(430,24).cuboid(-0.5f,4.08f,-3.18f,1,2,1)
            .uv(242,24).cuboid(-2.5f,4.94f,-3.25f,5,1,6),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(28,24).cuboid(-4.5f,-4.68f,-7.9f,9,2,7,new Dilation(0.0625f,0.0625f,0.0f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(60,24).cuboid(-2.5f,0.2f,-3.0f,5,3,6),ModelTransform.NONE);
        var tail=root.addChild("tail",ModelPartBuilder.create()
            .uv(406,24).cuboid(-1.0f,0.62f,7.19f,2,2,2,new Dilation(0.03125f,0.0f,0.0f))
            .uv(434,24).cuboid(-0.5f,0.36f,6.02f,1,1,2),ModelTransform.NONE);
        tail.addChild("facet8",ModelPartBuilder.create()
            .uv(346,24).cuboid(-1.0f,-1.5f,-1.5f,2,3,3),ModelTransform.of(0f,2.8f,6.49f,0.31416f,0.0f,0.0f));
        body.addChild("facet9",ModelPartBuilder.create()
            .uv(180,24).cuboid(-2.0f,-1.5f,-2.5f,4,3,5,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(-4.16f,1.44f,-7.1f,0.0f,0.0f,-0.38397f));
        body.addChild("facet10",ModelPartBuilder.create()
            .uv(180,24).cuboid(-2.0f,-1.5f,-2.5f,4,3,5,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(4.16f,1.44f,-7.1f,0.0f,0.0f,0.38397f));
        body.addChild("facet11",ModelPartBuilder.create()
            .uv(180,24).cuboid(-2.0f,-1.5f,-2.5f,4,3,5,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.of(-4.16f,0.95f,-2.0f,0.0f,0.0f,-0.38397f));
        body.addChild("facet12",ModelPartBuilder.create()
            .uv(180,24).cuboid(-2.0f,-1.5f,-2.5f,4,3,5,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.of(4.16f,0.95f,-2.0f,0.0f,0.0f,0.38397f));
        body.addChild("facet13",ModelPartBuilder.create()
            .uv(180,24).cuboid(-2.0f,-1.5f,-2.5f,4,3,5,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(-4.16f,1.44f,3.1f,0.0f,0.0f,-0.38397f));
        body.addChild("facet14",ModelPartBuilder.create()
            .uv(180,24).cuboid(-2.0f,-1.5f,-2.5f,4,3,5,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(4.16f,1.44f,3.1f,0.0f,0.0f,0.38397f));
        body.addChild("facet15",ModelPartBuilder.create()
            .uv(400,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(-4.49f,3.8f,-6.64f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(400,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(4.49f,3.8f,-6.64f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet19",ModelPartBuilder.create()
            .uv(416,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(-4.44f,3.96f,3.12f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(416,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(4.44f,3.96f,3.12f,-0.22689f,0.15708f,-0.19199f));
        head.addChild("facet23",ModelPartBuilder.create()
            .uv(276,24).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(-4.29f,0.3f,-2.33f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet24",ModelPartBuilder.create()
            .uv(276,24).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(4.29f,0.3f,-2.33f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(2.99f,-0.97f,-7.585f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(82,24).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(288,24).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(302,24).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2f; socket.yScale=1.15f; socket.zScale=0.65f;
        return model;
    }
}
