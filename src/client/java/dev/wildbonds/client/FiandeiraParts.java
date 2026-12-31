package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class FiandeiraParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(170,0).cuboid(-6.0f,-12f,-6.5f,12,8,13),ModelTransform.NONE);
        var abdomen=root.addChild("abdomen",ModelPartBuilder.create()
            .uv(52,0).cuboid(-7.5f,-5f,-7.0f,15,12,15)
            .uv(0,0).cuboid(-6.5f,-7.36f,-5.5f,13,15,13)
            .uv(112,0).cuboid(-8.5f,-5.46f,-3.9f,17,12,12)
            .uv(290,0).cuboid(-5.5f,-4.76f,5.0f,11,10,6),ModelTransform.NONE);
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(220,0).cuboid(-5.5f,-5f,-4.02f,11,10,9)
            .uv(418,0).cuboid(-6.0f,-6.16f,-3.54f,12,3,8),ModelTransform.NONE);
        root.addChild("eyes",ModelPartBuilder.create()
            .uv(430,28).cuboid(-5.01f,-2f,-4.5f,1,2,1)
            .uv(430,28).cuboid(4.01f,-2f,-4.5f,1,2,1)
            .uv(444,28).cuboid(-4.14f,-4.32f,-4.5f,1,1,1)
            .uv(444,28).cuboid(3.14f,-4.32f,-4.5f,1,1,1)
            .uv(430,28).cuboid(-5.81f,-2.16f,-2.57f,1,2,1)
            .uv(430,28).cuboid(4.81f,-2.16f,-2.57f,1,2,1),ModelTransform.NONE);
        head.addChild("facet0",ModelPartBuilder.create()
            .uv(258,28).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(-2.16f,3.68f,-4f,-0.19199f,0.0f,-0.15708f));
        head.addChild("facet1",ModelPartBuilder.create()
            .uv(258,28).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(2.16f,3.68f,-4f,-0.19199f,0.0f,0.15708f));
        var upper=root.addChild("upper",ModelPartBuilder.create()
            .uv(266,28).cuboid(0.0f,-1.5f,-1.5f,8,3,3),ModelTransform.NONE);
        var knee=root.addChild("knee",ModelPartBuilder.create()
            .uv(476,0).cuboid(-2.5f,-2.5f,-2.5f,5,5,5),ModelTransform.NONE);
        var shin=root.addChild("shin",ModelPartBuilder.create()
            .uv(288,28).cuboid(0.0f,-1.48f,-1.5f,10,3,3)
            .uv(390,28).cuboid(7.82f,-1f,-1.0f,4,2,2)
            .uv(112,28).cuboid(1.01f,-2.06f,-2.0f,5,4,4),ModelTransform.NONE);
        root.addChild("toe",ModelPartBuilder.create()
            .uv(402,28).cuboid(0.0f,-1f,-1.0f,2,2,2),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(130,28).cuboid(-4.0f,-6f,-5.0f,8,2,6),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(260,0).cuboid(-8.5f,-4f,-5.6f,3,7,12)
            .uv(260,0).cuboid(5.5f,-4f,-5.6f,3,7,12),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(0,28).cuboid(-3.0f,-2.8f,-3.0f,6,3,6),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(324,0).cuboid(-6.5f,-13.2f,-5.0f,13,2,10)
            .uv(24,28).cuboid(-4.0f,-13.7f,-4.0f,8,1,8)
            .uv(158,28).cuboid(-3.5f,-14.08f,-3.5f,7,1,7)
            .uv(434,28).cuboid(-1.5f,-15.0f,-5.0f,3,1,2)
            .uv(370,0).cuboid(-6.55f,-12.7f,-3.5f,1,5,7)
            .uv(370,0).cuboid(5.55f,-12.7f,-3.5f,1,5,7)
            .uv(56,28).cuboid(-6.9f,-12.7f,-1.0f,1,7,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(56,28).cuboid(5.9f,-12.7f,-1.0f,1,7,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(360,28).cuboid(-7.1f,-8.7f,-1.5f,1,2,3)
            .uv(360,28).cuboid(6.1f,-8.7f,-1.5f,1,2,3)
            .uv(314,28).cuboid(-6.88f,-12.48f,3.0f,1,5,1)
            .uv(314,28).cuboid(5.88f,-12.48f,3.0f,1,5,1),ModelTransform.NONE);
        saddle.addChild("facet2",ModelPartBuilder.create()
            .uv(368,28).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-13.45f,4f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet3",ModelPartBuilder.create()
            .uv(410,28).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-13.55f,-4f,0.24435f,0.0f,0.0f));
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet4",ModelPartBuilder.create()
            .uv(318,28).cuboid(-2.5f,-1.5f,-1.5f,5,3,3),ModelTransform.of(-6f,-2.5f,0.6f,0.0f,0.0f,-0.31416f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet5",ModelPartBuilder.create()
            .uv(318,28).cuboid(-2.5f,-1.5f,-1.5f,5,3,3),ModelTransform.of(6f,-2.5f,0.6f,0.0f,0.0f,0.31416f));
        earR.addChild("facet6",ModelPartBuilder.create()
            .uv(448,28).cuboid(-1.5f,-0.5f,-0.5f,3,1,1),ModelTransform.of(-6.84f,-2.82f,-0.61f,0.0f,0.0f,-0.31416f));
        earL.addChild("facet7",ModelPartBuilder.create()
            .uv(448,28).cuboid(-1.5f,-0.5f,-0.5f,3,1,1),ModelTransform.of(6.84f,-2.82f,-0.61f,0.0f,0.0f,0.31416f));
        abdomen.addChild("facet8",ModelPartBuilder.create()
            .uv(220,28).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(-2.13f,2.63f,10.92f,-0.2618f,0.0f,0.0f));
        abdomen.addChild("facet9",ModelPartBuilder.create()
            .uv(220,28).cuboid(-1.0f,-2.0f,-1.5f,2,4,3),ModelTransform.of(2.13f,2.63f,10.92f,-0.2618f,0.0f,0.0f));
        abdomen.addChild("facet10",ModelPartBuilder.create()
            .uv(386,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(-7.17f,-0.34f,-3.54f,-0.22689f,-0.15708f,0.27925f));
        abdomen.addChild("facet11",ModelPartBuilder.create()
            .uv(386,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(7.17f,-0.34f,-3.54f,-0.22689f,0.15708f,-0.27925f));
        abdomen.addChild("facet12",ModelPartBuilder.create()
            .uv(334,28).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(-8.19f,1.26f,-3.22f,-0.24435f,-0.20944f,0.38397f));
        abdomen.addChild("facet13",ModelPartBuilder.create()
            .uv(334,28).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(8.19f,1.26f,-3.22f,-0.24435f,0.20944f,-0.38397f));
        abdomen.addChild("facet14",ModelPartBuilder.create()
            .uv(402,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(-7.38f,0.2f,0.67f,-0.22689f,-0.20944f,0.27925f));
        abdomen.addChild("facet15",ModelPartBuilder.create()
            .uv(402,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(7.38f,0.2f,0.67f,-0.22689f,0.20944f,-0.27925f));
        abdomen.addChild("facet16",ModelPartBuilder.create()
            .uv(334,28).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(-8.39f,1.76f,0.99f,-0.24435f,-0.20944f,0.38397f));
        abdomen.addChild("facet17",ModelPartBuilder.create()
            .uv(334,28).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(8.39f,1.76f,0.99f,-0.24435f,0.20944f,-0.38397f));
        abdomen.addChild("facet18",ModelPartBuilder.create()
            .uv(386,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(-7.17f,0.74f,4.88f,-0.22689f,-0.2618f,0.27925f));
        abdomen.addChild("facet19",ModelPartBuilder.create()
            .uv(386,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(7.17f,0.74f,4.88f,-0.22689f,0.2618f,-0.27925f));
        abdomen.addChild("facet20",ModelPartBuilder.create()
            .uv(334,28).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(-8.19f,2.26f,5.2f,-0.24435f,-0.20944f,0.38397f));
        abdomen.addChild("facet21",ModelPartBuilder.create()
            .uv(334,28).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(8.19f,2.26f,5.2f,-0.24435f,0.20944f,-0.38397f));
        upper.addChild("facet22",ModelPartBuilder.create()
            .uv(186,28).cuboid(-2.0f,-2.0f,-2.0f,4,4,4),ModelTransform.of(2.03f,-0.18f,0.04f,0.0f,0.0f,0.13963f));
        shin.addChild("facet23",ModelPartBuilder.create()
            .uv(202,28).cuboid(-2.5f,-2.0f,-2.0f,5,4,4),ModelTransform.of(3.54f,0.26f,-0.04f,0.0f,0.0f,-0.15708f));
        knee.addChild("facet24",ModelPartBuilder.create()
            .uv(346,28).cuboid(-1.5f,-1.0f,-2.0f,3,2,4),ModelTransform.of(0f,-1.94f,0.08f,0.0f,0.0f,0.20944f));
        body.addChild("facet25",ModelPartBuilder.create()
            .uv(458,0).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(-5.71f,-7.86f,-3f,0.31416f,-0.24435f,-0.13963f));
        body.addChild("facet26",ModelPartBuilder.create()
            .uv(458,0).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(5.71f,-7.86f,-3f,0.31416f,0.24435f,0.13963f));
        head.addChild("facet27",ModelPartBuilder.create()
            .uv(62,28).cuboid(-1.5f,-2.0f,-2.5f,3,4,5),ModelTransform.of(-5.29f,0.5f,2.19f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet28",ModelPartBuilder.create()
            .uv(62,28).cuboid(-1.5f,-2.0f,-2.5f,3,4,5),ModelTransform.of(5.29f,0.5f,2.19f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(2.02f,-1.33f,-4.0f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(94,28).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(230,28).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.675f,-2.6f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(244,28).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.675f,-2.6f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2.55f; socket.yScale=2.55f; socket.zScale=1f;
        return model;
    }
}
