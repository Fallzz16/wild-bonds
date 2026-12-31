package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class MonteParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-9.0f,-11f,-10.5f,18,21,31)
            .uv(98,0).cuboid(-10.0f,-13f,-12.0f,20,24,14)
            .uv(228,0).cuboid(-9.5f,-10.7f,9.5f,19,21,12),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(130,77).cuboid(-2.0f,-4.5f,-2.0f,4,9,4),ModelTransform.of(0f,5.5f,21.68f,0.29671f,0.0f,0.0f));
        var neck=root.addChild("neck",ModelPartBuilder.create()
            .uv(290,0).cuboid(-6.0f,-1f,-19.0f,12,12,20)
            .uv(0,52).cuboid(-7.0f,-2f,-15.5f,14,14,11),ModelTransform.NONE);
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(166,0).cuboid(-8.0f,-20f,-12.5f,16,19,15)
            .uv(390,77).cuboid(-7.5f,-14f,-13.5f,15,6,3)
            .uv(340,52).cuboid(-2.5f,-13f,-17.0f,5,12,5,new Dilation(0.0f,0.03125f,0.0f))
            .uv(340,77).cuboid(-4.0f,-4.6f,-18.0f,8,4,6,new Dilation(0.0f,0.0f,0.03125f))
            .uv(182,93).cuboid(-3.3f,-4f,-18.3f,2,2,1,new Dilation(0.0f,0.0f,0.0625f))
            .uv(182,93).cuboid(1.3f,-4f,-18.3f,2,2,1,new Dilation(0.0f,0.0f,0.0625f))
            .uv(414,52).cuboid(-6.5f,-2f,-15.0f,13,4,12)
            .uv(164,77).cuboid(-6.0f,-5.62f,-18.31f,12,7,5)
            .uv(52,93).cuboid(-3.5f,-5.67f,-19.69f,7,4,3)
            .uv(188,93).cuboid(-2.145f,-4.95f,-19.93f,1,2,1)
            .uv(188,93).cuboid(1.145f,-4.95f,-19.93f,1,2,1),ModelTransform.NONE);
        head.addChild("facet1",ModelPartBuilder.create()
            .uv(110,93).cuboid(-4.0f,-1.5f,-1.5f,8,3,3),ModelTransform.of(-4.3f,-14.1f,-13.76f,0.0f,0.0f,0.19199f));
        head.addChild("facet2",ModelPartBuilder.create()
            .uv(110,93).cuboid(-4.0f,-1.5f,-1.5f,8,3,3),ModelTransform.of(4.3f,-14.1f,-13.76f,0.0f,0.0f,-0.19199f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        head.addChild("facet3",ModelPartBuilder.create()
            .uv(0,93).cuboid(-1.0f,-3.0f,-1.0f,2,6,2),ModelTransform.of(-6f,-2.0f,-14f,-0.22689f,0.0f,-0.13963f));
        head.addChild("facet4",ModelPartBuilder.create()
            .uv(0,93).cuboid(-1.0f,-3.0f,-1.0f,2,6,2),ModelTransform.of(6f,-2.0f,-14f,-0.22689f,0.0f,0.13963f));
        var front=root.addChild("front",ModelPartBuilder.create()
            .uv(138,52).cuboid(-4.5f,6.28f,-5.0f,9,12,10)
            .uv(410,0).cuboid(-4.0f,14f,-4.5f,8,18,9)
            .uv(464,52).cuboid(-4.5f,26f,-5.0f,9,6,10,new Dilation(0.0f,0.03125f,0.0f))
            .uv(360,52).cuboid(-4.28f,31f,-6.5f,4,6,11,new Dilation(0.0f,0.0f,0.03125f))
            .uv(360,52).cuboid(0.28f,31f,-6.5f,4,6,11,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.NONE);
        root.addChild("hind",ModelPartBuilder.create()
            .uv(138,52).cuboid(-4.5f,6.28f,-5.0f,9,12,10)
            .uv(410,0).cuboid(-4.0f,14f,-4.5f,8,18,9)
            .uv(464,52).cuboid(-4.5f,26f,-5.0f,9,6,10,new Dilation(0.0f,0.03125f,0.0f))
            .uv(360,52).cuboid(-4.28f,31f,-6.5f,4,6,11,new Dilation(0.0f,0.0f,0.03125f))
            .uv(360,52).cuboid(0.28f,31f,-6.5f,4,6,11,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(22,77).cuboid(-9.0f,-22f,-13.5f,18,4,11),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(206,52).cuboid(-5.5f,8f,-6.0f,11,6,12),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(50,52).cuboid(-11.5f,-10f,0.2f,3,14,11)
            .uv(50,52).cuboid(8.5f,-10f,0.2f,3,14,11),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(198,77).cuboid(-11.0f,-14.15f,-8.9f,22,2,10)
            .uv(426,77).cuboid(-4.0f,-14.65f,-7.9f,8,1,8)
            .uv(8,93).cuboid(-3.5f,-15.03f,-7.4f,7,1,7)
            .uv(192,93).cuboid(-1.5f,-15.95f,-8.9f,3,1,2)
            .uv(114,77).cuboid(-11.05f,-13.65f,-7.4f,1,7,7)
            .uv(114,77).cuboid(10.05f,-13.65f,-7.4f,1,7,7)
            .uv(302,77).cuboid(-11.4f,-13.65f,-4.9f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(302,77).cuboid(10.4f,-13.65f,-4.9f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(132,93).cuboid(-11.6f,-7.65f,-5.4f,1,2,3)
            .uv(132,93).cuboid(10.6f,-7.65f,-5.4f,1,2,3)
            .uv(36,93).cuboid(-11.38f,-13.43f,-0.9f,1,7,1)
            .uv(36,93).cuboid(10.38f,-13.43f,-0.9f,1,7,1)
            .uv(146,77).cuboid(-11.33f,-12.96f,-1.79f,2,6,7)
            .uv(146,77).cuboid(9.33f,-12.96f,-1.79f,2,6,7)
            .uv(502,52).cuboid(-10.69f,-11.2f,2.21f,1,13,3,new Dilation(0.0f,0.0f,0.03125f))
            .uv(502,52).cuboid(9.69f,-11.2f,2.21f,1,13,3,new Dilation(0.0f,0.0f,0.03125f))
            .uv(72,93).cuboid(-11.23f,-3.56f,1.71f,1,3,4)
            .uv(72,93).cuboid(10.23f,-3.56f,1.71f,1,3,4),ModelTransform.NONE);
        saddle.addChild("facet5",ModelPartBuilder.create()
            .uv(140,93).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-14.4f,0.1f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet6",ModelPartBuilder.create()
            .uv(162,93).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-14.5f,-7.9f,0.24435f,0.0f,0.0f));
        var horn=root.addChild("horn",ModelPartBuilder.create(),ModelTransform.NONE);
        horn.addChild("facet7",ModelPartBuilder.create()
            .uv(252,52).cuboid(-2.5f,-3.0f,-6.0f,5,6,12),ModelTransform.of(0f,0.15f,-3f,0.15708f,0.0f,0.0f));
        horn.addChild("facet8",ModelPartBuilder.create()
            .uv(262,77).cuboid(-2.0f,-4.0f,-2.0f,4,8,4),ModelTransform.of(0f,-3.74f,-10f,0.47124f,0.0f,0.0f));
        horn.addChild("facet9",ModelPartBuilder.create()
            .uv(40,93).cuboid(-1.0f,-2.0f,-2.0f,2,4,4),ModelTransform.of(0f,-7.7f,-12.5f,0.54105f,0.0f,0.0f));
        body.addChild("facet10",ModelPartBuilder.create()
            .uv(444,0).cuboid(-8.5f,-6.0f,-7.0f,17,12,14),ModelTransform.of(0f,-15.0f,13.9f,-0.10472f,0.0f,0.0f));
        body.addChild("facet11",ModelPartBuilder.create()
            .uv(286,52).cuboid(-7.5f,-3.0f,-6.0f,15,6,12),ModelTransform.of(0f,-18.8f,14.26f,-0.13963f,0.0f,0.0f));
        body.addChild("facet12",ModelPartBuilder.create()
            .uv(458,77).cuboid(-4.0f,-1.0f,-3.5f,8,2,7),ModelTransform.of(0f,-21.61f,15.0f,-0.22689f,0.0f,0.0f));
        neck.addChild("facet13",ModelPartBuilder.create()
            .uv(354,0).cuboid(-7.5f,-8.0f,-6.5f,15,16,13),ModelTransform.of(0f,-3.09f,-7.66f,0.17453f,0.0f,0.0f));
        neck.addChild("facet14",ModelPartBuilder.create()
            .uv(80,77).cuboid(-4.0f,-3.0f,-4.5f,8,6,9),ModelTransform.of(0f,-9.14f,-7.71f,0.22689f,0.0f,0.0f));
        head.addChild("facet15",ModelPartBuilder.create()
            .uv(368,77).cuboid(-3.5f,-3.0f,-2.0f,7,6,4),ModelTransform.of(0f,4.0f,-12.94f,0.15708f,0.0f,0.0f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(78,52).cuboid(-2.5f,-7.5f,-5.0f,5,15,10,new Dilation(-0.3250f,-0.4500f,-0.4500f)),ModelTransform.of(-8.49f,-0.77f,-3.99f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet17",ModelPartBuilder.create()
            .uv(78,52).cuboid(-2.5f,-7.5f,-5.0f,5,15,10,new Dilation(-0.3250f,-0.4500f,-0.4500f)),ModelTransform.of(8.49f,-0.77f,-3.99f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(108,52).cuboid(-2.5f,-7.5f,-5.0f,5,15,10,new Dilation(-0.3250f,-0.4500f,-0.4500f)),ModelTransform.of(-8.44f,-0.35f,14.92f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet21",ModelPartBuilder.create()
            .uv(108,52).cuboid(-2.5f,-7.5f,-5.0f,5,15,10,new Dilation(-0.3250f,-0.4500f,-0.4500f)),ModelTransform.of(8.44f,-0.35f,14.92f,-0.22689f,0.15708f,-0.19199f));
        neck.addChild("facet22",ModelPartBuilder.create()
            .uv(176,52).cuboid(-2.0f,-4.5f,-5.5f,4,9,11),ModelTransform.of(-5.71f,5.65f,-9.1f,0.24435f,-0.10472f,-0.19199f));
        neck.addChild("facet23",ModelPartBuilder.create()
            .uv(176,52).cuboid(-2.0f,-4.5f,-5.5f,4,9,11),ModelTransform.of(5.71f,5.65f,-9.1f,0.24435f,0.10472f,0.19199f));
        front.addChild("facet24",ModelPartBuilder.create()
            .uv(278,77).cuboid(-4.0f,-4.0f,-2.0f,8,8,4,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,17.16f,-3.67f,0.15708f,0.0f,0.0f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(324,77).cuboid(-1.5f,-3.0f,-2.5f,3,6,5),ModelTransform.of(-8.9f,-1.07f,-6.06f,-0.33161f,-0.2618f,-0.08727f));
        body.addChild("facet28",ModelPartBuilder.create()
            .uv(324,77).cuboid(-1.5f,-3.0f,-2.5f,3,6,5),ModelTransform.of(8.9f,-1.07f,-6.06f,-0.33161f,0.2618f,0.08727f));
        head.addChild("facet31",ModelPartBuilder.create()
            .uv(0,77).cuboid(-1.5f,-4.0f,-4.0f,3,8,8),ModelTransform.of(-7.79f,-9.35f,-2.15f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet32",ModelPartBuilder.create()
            .uv(0,77).cuboid(-1.5f,-4.0f,-4.0f,3,8,8),ModelTransform.of(7.79f,-9.35f,-2.15f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(4.52f,-11.0f,-13.75f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(488,77).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(82,93).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.75f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(96,93).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.75f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=4f; socket.yScale=1.34f; socket.zScale=1f;
        return model;
    }
}
