package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class BarrancoParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-9.0f,-11f,-10.5f,18,21,31)
            .uv(98,0).cuboid(-10.0f,-13f,-12.0f,20,24,14)
            .uv(228,0).cuboid(-9.5f,-10.7f,9.5f,19,21,12),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(88,77).cuboid(-2.0f,-4.5f,-2.0f,4,9,4),ModelTransform.of(0f,5.5f,21.68f,0.29671f,0.0f,0.0f));
        var neck=root.addChild("neck",ModelPartBuilder.create()
            .uv(290,0).cuboid(-6.0f,-1f,-19.0f,12,12,20)
            .uv(454,0).cuboid(-7.0f,-2f,-15.5f,14,14,11),ModelTransform.NONE);
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(166,0).cuboid(-8.0f,-20f,-12.5f,16,19,15)
            .uv(270,77).cuboid(-7.5f,-14f,-13.5f,15,6,3)
            .uv(242,52).cuboid(-2.5f,-13f,-17.0f,5,12,5,new Dilation(0.0f,0.03125f,0.0f))
            .uv(230,77).cuboid(-4.0f,-4.6f,-18.0f,8,4,6,new Dilation(0.0f,0.0f,0.03125f))
            .uv(20,91).cuboid(-3.3f,-4f,-18.3f,2,2,1)
            .uv(20,91).cuboid(1.3f,-4f,-18.3f,2,2,1)
            .uv(316,52).cuboid(-6.5f,-2f,-15.0f,13,4,12)
            .uv(356,77).cuboid(-4.0f,-5.98f,-18.53f,8,5,3,new Dilation(0.03125f,0.0625f,0.0f))
            .uv(26,91).cuboid(-2.38f,-5.26f,-18.77f,1,2,1)
            .uv(26,91).cuboid(1.38f,-5.26f,-18.77f,1,2,1)
            .uv(210,77).cuboid(-2.0f,-20.57f,-13.5f,4,8,3,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.NONE);
        head.addChild("facet1",ModelPartBuilder.create()
            .uv(456,77).cuboid(-4.0f,-1.5f,-1.5f,8,3,3),ModelTransform.of(-4.3f,-14.1f,-13.76f,0.0f,0.0f,0.19199f));
        head.addChild("facet2",ModelPartBuilder.create()
            .uv(456,77).cuboid(-4.0f,-1.5f,-1.5f,8,3,3),ModelTransform.of(4.3f,-14.1f,-13.76f,0.0f,0.0f,-0.19199f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        head.addChild("facet3",ModelPartBuilder.create()
            .uv(378,77).cuboid(-1.0f,-3.0f,-1.0f,2,6,2),ModelTransform.of(-6f,-2.0f,-14f,-0.22689f,0.0f,-0.13963f));
        head.addChild("facet4",ModelPartBuilder.create()
            .uv(378,77).cuboid(-1.0f,-3.0f,-1.0f,2,6,2),ModelTransform.of(6f,-2.0f,-14f,-0.22689f,0.0f,0.13963f));
        var front=root.addChild("front",ModelPartBuilder.create()
            .uv(88,52).cuboid(-4.5f,6.28f,-5.0f,9,12,10)
            .uv(354,0).cuboid(-4.0f,14f,-4.5f,8,18,9)
            .uv(366,52).cuboid(-4.5f,26f,-5.0f,9,6,10,new Dilation(0.0f,0.03125f,0.0f))
            .uv(262,52).cuboid(-4.28f,31f,-6.5f,4,6,11,new Dilation(0.0f,0.0f,0.03125f))
            .uv(262,52).cuboid(0.28f,31f,-6.5f,4,6,11,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.NONE);
        root.addChild("hind",ModelPartBuilder.create()
            .uv(88,52).cuboid(-4.5f,6.28f,-5.0f,9,12,10)
            .uv(354,0).cuboid(-4.0f,14f,-4.5f,8,18,9)
            .uv(366,52).cuboid(-4.5f,26f,-5.0f,9,6,10,new Dilation(0.0f,0.03125f,0.0f))
            .uv(262,52).cuboid(-4.28f,31f,-6.5f,4,6,11,new Dilation(0.0f,0.0f,0.03125f))
            .uv(262,52).cuboid(0.28f,31f,-6.5f,4,6,11,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(434,52).cuboid(-9.0f,-22f,-13.5f,18,4,11),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(196,52).cuboid(-5.5f,8f,-6.0f,11,6,12),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(0,52).cuboid(-11.5f,-10f,0.2f,3,14,11)
            .uv(0,52).cuboid(8.5f,-10f,0.2f,3,14,11),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(122,77).cuboid(-11.0f,-14.15f,-8.9f,22,2,10)
            .uv(306,77).cuboid(-4.0f,-14.65f,-7.9f,8,1,8)
            .uv(386,77).cuboid(-3.5f,-15.03f,-7.4f,7,1,7)
            .uv(30,91).cuboid(-1.5f,-15.95f,-8.9f,3,1,2)
            .uv(492,52).cuboid(-11.05f,-13.65f,-7.4f,1,7,7)
            .uv(492,52).cuboid(10.05f,-13.65f,-7.4f,1,7,7)
            .uv(224,77).cuboid(-11.4f,-13.65f,-4.9f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(224,77).cuboid(10.4f,-13.65f,-4.9f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(478,77).cuboid(-11.6f,-7.65f,-5.4f,1,2,3)
            .uv(478,77).cuboid(10.6f,-7.65f,-5.4f,1,2,3)
            .uv(414,77).cuboid(-11.38f,-13.43f,-0.9f,1,7,1)
            .uv(414,77).cuboid(10.38f,-13.43f,-0.9f,1,7,1)
            .uv(104,77).cuboid(-11.33f,-12.96f,-1.79f,2,6,7)
            .uv(104,77).cuboid(9.33f,-12.96f,-1.79f,2,6,7)
            .uv(404,52).cuboid(-10.69f,-11.2f,2.21f,1,13,3,new Dilation(0.0f,0.0f,0.03125f))
            .uv(404,52).cuboid(9.69f,-11.2f,2.21f,1,13,3,new Dilation(0.0f,0.0f,0.03125f))
            .uv(418,77).cuboid(-11.23f,-3.56f,1.71f,1,3,4)
            .uv(418,77).cuboid(10.23f,-3.56f,1.71f,1,3,4),ModelTransform.NONE);
        saddle.addChild("facet5",ModelPartBuilder.create()
            .uv(486,77).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-14.4f,0.1f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet6",ModelPartBuilder.create()
            .uv(0,91).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-14.5f,-7.9f,0.24435f,0.0f,0.0f));
        var horn=root.addChild("horn",ModelPartBuilder.create()
            .uv(0,77).cuboid(-2.5f,-2.49f,-5.0f,5,6,8),ModelTransform.NONE);
        horn.addChild("facet7",ModelPartBuilder.create()
            .uv(26,77).cuboid(-2.0f,-2.5f,-4.5f,4,5,9),ModelTransform.of(0f,-1.11f,-8.26f,0.20944f,0.0f,0.0f));
        horn.addChild("facet8",ModelPartBuilder.create()
            .uv(258,77).cuboid(-1.5f,-3.5f,-1.5f,3,7,3),ModelTransform.of(0f,-4.31f,-13f,0.50615f,0.0f,0.0f));
        body.addChild("facet9",ModelPartBuilder.create()
            .uv(388,0).cuboid(-10.0f,-7.0f,-6.5f,20,14,13),ModelTransform.of(0f,-5.19f,13.76f,-0.06981f,0.0f,0.0f));
        neck.addChild("facet10",ModelPartBuilder.create()
            .uv(126,52).cuboid(-6.0f,-6.0f,-4.0f,12,12,8,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,12.63f,-12.23f,0.20944f,0.0f,0.0f));
        body.addChild("facet11",ModelPartBuilder.create()
            .uv(28,52).cuboid(-2.5f,-7.5f,-5.0f,5,15,10,new Dilation(-0.3250f,-0.4500f,-0.4500f)),ModelTransform.of(-8.49f,-0.77f,-3.99f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet12",ModelPartBuilder.create()
            .uv(28,52).cuboid(-2.5f,-7.5f,-5.0f,5,15,10,new Dilation(-0.3250f,-0.4500f,-0.4500f)),ModelTransform.of(8.49f,-0.77f,-3.99f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet15",ModelPartBuilder.create()
            .uv(58,52).cuboid(-2.5f,-7.5f,-5.0f,5,15,10,new Dilation(-0.3250f,-0.4500f,-0.4500f)),ModelTransform.of(-8.44f,-0.35f,14.92f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(58,52).cuboid(-2.5f,-7.5f,-5.0f,5,15,10,new Dilation(-0.3250f,-0.4500f,-0.4500f)),ModelTransform.of(8.44f,-0.35f,14.92f,-0.22689f,0.15708f,-0.19199f));
        neck.addChild("facet17",ModelPartBuilder.create()
            .uv(166,52).cuboid(-2.0f,-4.5f,-5.5f,4,9,11),ModelTransform.of(-5.71f,5.65f,-9.1f,0.24435f,-0.10472f,-0.19199f));
        neck.addChild("facet18",ModelPartBuilder.create()
            .uv(166,52).cuboid(-2.0f,-4.5f,-5.5f,4,9,11),ModelTransform.of(5.71f,5.65f,-9.1f,0.24435f,0.10472f,0.19199f));
        front.addChild("facet19",ModelPartBuilder.create()
            .uv(186,77).cuboid(-4.0f,-4.0f,-2.0f,8,8,4,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,17.16f,-3.67f,0.15708f,0.0f,0.0f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(52,77).cuboid(-1.0f,-3.5f,-3.5f,2,7,7,new Dilation(-0.1700f,-1.0500f,-0.1750f)),ModelTransform.of(-10.8f,-4.14f,-4.92f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet21",ModelPartBuilder.create()
            .uv(52,77).cuboid(-1.0f,-3.5f,-3.5f,2,7,7,new Dilation(-0.1700f,-1.0500f,-0.1750f)),ModelTransform.of(10.8f,-4.14f,-4.92f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet22",ModelPartBuilder.create()
            .uv(70,77).cuboid(-1.0f,-3.5f,-3.5f,2,7,7,new Dilation(-0.1700f,-1.0500f,-0.1750f)),ModelTransform.of(-10.8f,-1.2f,-1.665f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet23",ModelPartBuilder.create()
            .uv(70,77).cuboid(-1.0f,-3.5f,-3.5f,2,7,7,new Dilation(-0.1700f,-1.0500f,-0.1750f)),ModelTransform.of(10.8f,-1.2f,-1.665f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet24",ModelPartBuilder.create()
            .uv(52,77).cuboid(-1.0f,-3.5f,-3.5f,2,7,7,new Dilation(-0.1700f,-1.0500f,-0.1750f)),ModelTransform.of(-10.8f,1.74f,1.59f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet25",ModelPartBuilder.create()
            .uv(52,77).cuboid(-1.0f,-3.5f,-3.5f,2,7,7,new Dilation(-0.1700f,-1.0500f,-0.1750f)),ModelTransform.of(10.8f,1.74f,1.59f,-0.27925f,0.13963f,0.19199f));
        head.addChild("facet26",ModelPartBuilder.create()
            .uv(412,52).cuboid(-1.5f,-4.0f,-4.0f,3,8,8),ModelTransform.of(-7.79f,-9.35f,-2.15f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet27",ModelPartBuilder.create()
            .uv(412,52).cuboid(-1.5f,-4.0f,-4.0f,3,8,8),ModelTransform.of(7.79f,-9.35f,-2.15f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(4.52f,-11.0f,-13.75f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(338,77).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(428,77).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.75f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(442,77).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.75f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=4f; socket.yScale=1.34f; socket.zScale=1f;
        return model;
    }
}
