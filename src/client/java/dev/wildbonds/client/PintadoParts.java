package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class PintadoParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-5.0f,-0.24f,-10.0f,10,8,16)
            .uv(112,0).cuboid(-4.0f,5.62f,-8.0f,8,3,12)
            .uv(190,24).cuboid(-4.18f,-2.35f,2.56f,2,3,2)
            .uv(28,24).cuboid(-5.68f,-3.45f,1.06f,5,2,5)
            .uv(276,24).cuboid(-4.68f,-4.18f,2.06f,3,1,3)
            .uv(198,24).cuboid(2.5f,-1.9f,3.0f,1,3,2)
            .uv(134,24).cuboid(1.0f,-3.0f,2.0f,4,2,4)
            .uv(320,24).cuboid(2.0f,-3.73f,3.0f,2,1,2),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(152,0).cuboid(-5.5f,-4.0f,-3.0f,11,8,6),ModelTransform.of(0f,3.44f,-7.28f,0.06981f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(186,0).cuboid(-5.5f,-3.5f,-3.0f,11,7,6),ModelTransform.of(0f,3.57f,3.44f,-0.08727f,0.0f,0.0f));
        root.addChild("armor",ModelPartBuilder.create()
            .uv(52,0).cuboid(-6.59f,0.1f,-7.5f,2,5,11)
            .uv(52,0).cuboid(4.59f,0.1f,-7.5f,2,5,11),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(220,0).cuboid(-6.0f,-1.09f,-7.0f,12,2,10)
            .uv(352,0).cuboid(-4.0f,-1.59f,-6.0f,8,1,8)
            .uv(0,24).cuboid(-3.5f,-1.97f,-5.5f,7,1,7)
            .uv(328,24).cuboid(-1.5f,-2.89f,-7.0f,3,1,2)
            .uv(264,0).cuboid(-6.05f,-0.59f,-5.5f,1,5,7)
            .uv(264,0).cuboid(5.05f,-0.59f,-5.5f,1,5,7)
            .uv(384,0).cuboid(-6.4f,-0.59f,-3.0f,1,7,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(384,0).cuboid(5.4f,-0.59f,-3.0f,1,7,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(204,24).cuboid(-6.6f,3.41f,-3.5f,1,2,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(204,24).cuboid(5.6f,3.41f,-3.5f,1,2,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(150,24).cuboid(-6.38f,-0.37f,1.0f,1,5,1)
            .uv(150,24).cuboid(5.38f,-0.37f,1.0f,1,5,1),ModelTransform.NONE);
        saddle.addChild("facet2",ModelPartBuilder.create()
            .uv(212,24).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-1.34f,2f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet3",ModelPartBuilder.create()
            .uv(288,24).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-1.44f,-6f,0.24435f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(78,0).cuboid(-4.5f,-4f,-7.85f,9,8,8)
            .uv(390,0).cuboid(-4.5f,0.46f,-8.5f,9,4,5,new Dilation(0.03125f,0.0f,0.0f))
            .uv(154,24).cuboid(-2.5f,0.22f,-10.37f,5,3,3)
            .uv(354,24).cuboid(-1.675f,0.94f,-10.61f,1,1,1)
            .uv(354,24).cuboid(0.675f,0.94f,-10.61f,1,1,1)
            .uv(198,24).cuboid(-2.33f,-5.92f,-3.68f,1,3,2)
            .uv(134,24).cuboid(-3.83f,-7.02f,-4.68f,4,2,4)
            .uv(320,24).cuboid(-2.83f,-7.75f,-3.68f,2,1,2),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet4",ModelPartBuilder.create()
            .uv(170,24).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(-3.91f,-3.46f,-2.8f,-0.12217f,0.0f,-0.68068f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet5",ModelPartBuilder.create()
            .uv(170,24).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(3.91f,-3.46f,-2.8f,-0.12217f,0.0f,0.68068f));
        earR.addChild("facet6",ModelPartBuilder.create()
            .uv(338,24).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(-4.03f,-4.0f,-3.55f,-0.12217f,0.0f,-0.68068f));
        earL.addChild("facet7",ModelPartBuilder.create()
            .uv(338,24).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(4.03f,-4.0f,-3.55f,-0.12217f,0.0f,0.68068f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        root.addChild("front",ModelPartBuilder.create()
            .uv(334,0).cuboid(-2.0f,-0.44f,-2.5f,4,5,5)
            .uv(48,24).cuboid(-2.0f,1.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(64,24).cuboid(-2.0f,4f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(344,24).cuboid(-0.5f,4.08f,-3.18f,1,2,1),ModelTransform.NONE);
        root.addChild("hind",ModelPartBuilder.create()
            .uv(334,0).cuboid(-2.0f,-0.44f,-2.5f,4,5,5)
            .uv(48,24).cuboid(-2.0f,1.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(64,24).cuboid(-2.0f,4f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(344,24).cuboid(-0.5f,4.08f,-3.18f,1,2,1),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(418,0).cuboid(-4.5f,-4.68f,-7.9f,9,2,7,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(450,0).cuboid(-2.5f,0.2f,-3.0f,5,3,6),ModelTransform.NONE);
        var tail=root.addChild("tail",ModelPartBuilder.create()
            .uv(308,24).cuboid(-1.0f,0.62f,7.19f,2,2,2,new Dilation(0.03125f,0.0f,0.0f))
            .uv(348,24).cuboid(-0.5f,0.36f,6.02f,1,1,2),ModelTransform.NONE);
        tail.addChild("facet8",ModelPartBuilder.create()
            .uv(180,24).cuboid(-1.0f,-1.5f,-1.5f,2,3,3),ModelTransform.of(0f,2.8f,6.49f,0.31416f,0.0f,0.0f));
        head.addChild("facet9",ModelPartBuilder.create()
            .uv(234,24).cuboid(-2.0f,-1.0f,-1.5f,4,2,3),ModelTransform.of(0.5f,-3.38f,-6.72f,0.0f,0.0f,-0.20944f));
        head.addChild("facet10",ModelPartBuilder.create()
            .uv(316,24).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(-3.82f,-3.2f,-5.52f,0.13963f,0.0f,-0.45379f));
        head.addChild("facet11",ModelPartBuilder.create()
            .uv(316,24).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(3.82f,-3.2f,-5.52f,0.13963f,0.0f,0.45379f));
        body.addChild("facet12",ModelPartBuilder.create()
            .uv(280,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(-4.49f,3.8f,-6.64f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet13",ModelPartBuilder.create()
            .uv(280,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(4.49f,3.8f,-6.64f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(296,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(-4.44f,3.96f,3.12f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet17",ModelPartBuilder.create()
            .uv(296,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(4.44f,3.96f,3.12f,-0.22689f,0.15708f,-0.19199f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(248,24).cuboid(-1.5f,-0.5f,-2.0f,3,1,4),ModelTransform.of(-5.29f,2.18f,1.84f,0.15708f,0.0f,-0.29671f));
        body.addChild("facet21",ModelPartBuilder.create()
            .uv(262,24).cuboid(-1.5f,-0.5f,-2.0f,3,1,4),ModelTransform.of(-5.41f,1.31f,1.84f,0.15708f,0.0f,-0.29671f));
        body.addChild("facet22",ModelPartBuilder.create()
            .uv(248,24).cuboid(-1.5f,-0.5f,-2.0f,3,1,4),ModelTransform.of(5.29f,2.18f,1.84f,0.15708f,0.0f,0.29671f));
        body.addChild("facet23",ModelPartBuilder.create()
            .uv(262,24).cuboid(-1.5f,-0.5f,-2.0f,3,1,4),ModelTransform.of(5.41f,1.31f,1.84f,0.15708f,0.0f,0.29671f));
        head.addChild("facet24",ModelPartBuilder.create()
            .uv(94,24).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(-4.29f,0.3f,-2.33f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet25",ModelPartBuilder.create()
            .uv(94,24).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(4.29f,0.3f,-2.33f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(2.99f,-0.97f,-7.585f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(472,0).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(106,24).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(120,24).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2f; socket.yScale=1.15f; socket.zScale=0.65f;
        return model;
    }
}
