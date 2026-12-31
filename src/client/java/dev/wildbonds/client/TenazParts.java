package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class TenazParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(60,0).cuboid(-6.0f,-12f,-6.5f,12,8,13),ModelTransform.NONE);
        var abdomen=root.addChild("abdomen",ModelPartBuilder.create()
            .uv(0,0).cuboid(-7.5f,-5f,-7.0f,15,12,15)
            .uv(180,0).cuboid(-8.0f,-6.2f,-1.85f,16,11,5),ModelTransform.NONE);
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(110,0).cuboid(-5.5f,-5f,-4.02f,11,10,9)
            .uv(444,0).cuboid(-5.5f,-6.3f,-3.72f,11,2,7,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        root.addChild("eyes",ModelPartBuilder.create()
            .uv(374,27).cuboid(-5.01f,-2f,-4.5f,1,2,1)
            .uv(374,27).cuboid(4.01f,-2f,-4.5f,1,2,1)
            .uv(388,27).cuboid(-4.14f,-4.32f,-4.5f,1,1,1)
            .uv(388,27).cuboid(3.14f,-4.32f,-4.5f,1,1,1)
            .uv(374,27).cuboid(-5.81f,-2.16f,-2.57f,1,2,1)
            .uv(374,27).cuboid(4.81f,-2.16f,-2.57f,1,2,1),ModelTransform.NONE);
        head.addChild("facet0",ModelPartBuilder.create()
            .uv(214,27).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(-2.16f,3.68f,-4f,-0.19199f,0.0f,-0.15708f));
        head.addChild("facet1",ModelPartBuilder.create()
            .uv(214,27).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(2.16f,3.68f,-4f,-0.19199f,0.0f,0.15708f));
        var upper=root.addChild("upper",ModelPartBuilder.create()
            .uv(222,27).cuboid(0.0f,-1.5f,-1.5f,8,3,3)
            .uv(400,0).cuboid(0.4f,-2.04f,-2.5f,7,5,5),ModelTransform.NONE);
        var knee=root.addChild("knee",ModelPartBuilder.create()
            .uv(424,0).cuboid(-2.5f,-2.5f,-2.5f,5,5,5,new Dilation(0.0f,0.0625f,0.0f))
            .uv(264,0).cuboid(-3.0f,-3.48f,-3.0f,6,6,6),ModelTransform.NONE);
        var shin=root.addChild("shin",ModelPartBuilder.create()
            .uv(244,27).cuboid(0.0f,-1.48f,-1.5f,10,3,3)
            .uv(334,27).cuboid(7.82f,-1f,-1.0f,4,2,2),ModelTransform.NONE);
        root.addChild("toe",ModelPartBuilder.create()
            .uv(346,27).cuboid(0.0f,-1f,-1.0f,2,2,2),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(72,27).cuboid(-4.0f,-6f,-5.0f,8,2,6),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(150,0).cuboid(-8.5f,-4f,-5.6f,3,7,12)
            .uv(150,0).cuboid(5.5f,-4f,-5.6f,3,7,12),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(480,0).cuboid(-3.0f,-2.8f,-3.0f,6,3,6,new Dilation(0.03125f,0.0f,0.03125f)),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(288,0).cuboid(-6.5f,-13.2f,-5.0f,13,2,10)
            .uv(0,27).cuboid(-4.0f,-13.7f,-4.0f,8,1,8)
            .uv(100,27).cuboid(-3.5f,-14.08f,-3.5f,7,1,7)
            .uv(378,27).cuboid(-1.5f,-15.0f,-5.0f,3,1,2)
            .uv(334,0).cuboid(-6.55f,-12.7f,-3.5f,1,5,7)
            .uv(334,0).cuboid(5.55f,-12.7f,-3.5f,1,5,7)
            .uv(32,27).cuboid(-6.9f,-12.7f,-1.0f,1,7,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(32,27).cuboid(5.9f,-12.7f,-1.0f,1,7,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(300,27).cuboid(-7.1f,-8.7f,-1.5f,1,2,3)
            .uv(300,27).cuboid(6.1f,-8.7f,-1.5f,1,2,3)
            .uv(270,27).cuboid(-6.88f,-12.48f,3.0f,1,5,1)
            .uv(270,27).cuboid(5.88f,-12.48f,3.0f,1,5,1),ModelTransform.NONE);
        saddle.addChild("facet2",ModelPartBuilder.create()
            .uv(308,27).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-13.45f,4f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet3",ModelPartBuilder.create()
            .uv(354,27).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-13.55f,-4f,0.24435f,0.0f,0.0f));
        head.addChild("facet4",ModelPartBuilder.create()
            .uv(162,27).cuboid(-1.5f,-2.0f,-1.5f,3,4,3),ModelTransform.of(-5.755f,1.5f,-4.255f,-0.4941f,0.0f,1.26156f));
        head.addChild("facet5",ModelPartBuilder.create()
            .uv(162,27).cuboid(-1.5f,-2.0f,-1.5f,3,4,3),ModelTransform.of(5.755f,1.5f,-4.255f,-0.4941f,0.0f,-1.26156f));
        head.addChild("facet6",ModelPartBuilder.create()
            .uv(174,27).cuboid(-1.0f,-2.5f,-1.0f,2,5,2),ModelTransform.of(-7.245f,2.33f,-7.25f,-1.41176f,0.0f,-0.22348f));
        head.addChild("facet7",ModelPartBuilder.create()
            .uv(174,27).cuboid(-1.0f,-2.5f,-1.0f,2,5,2),ModelTransform.of(7.245f,2.33f,-7.25f,-1.41176f,0.0f,0.22348f));
        head.addChild("facet8",ModelPartBuilder.create()
            .uv(330,27).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(-5.835f,1.87f,-10.59f,0.67041f,0.0f,1.03646f));
        head.addChild("facet9",ModelPartBuilder.create()
            .uv(330,27).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(5.835f,1.87f,-10.59f,0.67041f,0.0f,-1.03646f));
        head.addChild("facet10",ModelPartBuilder.create()
            .uv(214,27).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(-5.5f,-4.565f,-2.1f,0.46975f,0.0f,-1.00861f));
        head.addChild("facet11",ModelPartBuilder.create()
            .uv(214,27).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(5.5f,-4.565f,-2.1f,0.46975f,0.0f,1.00861f));
        head.addChild("facet12",ModelPartBuilder.create()
            .uv(182,27).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(-7.5f,-6.005f,-5.7f,1.31588f,0.0f,-0.79042f));
        head.addChild("facet13",ModelPartBuilder.create()
            .uv(182,27).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(7.5f,-6.005f,-5.7f,1.31588f,0.0f,0.79042f));
        abdomen.addChild("facet14",ModelPartBuilder.create()
            .uv(222,0).cuboid(-8.0f,-5.5f,-2.5f,16,11,5,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-0.2f,-4.28f,0.13963f,0.0f,0.0f));
        abdomen.addChild("facet15",ModelPartBuilder.create()
            .uv(222,0).cuboid(-8.0f,-5.5f,-2.5f,16,11,5,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-0.2f,5.58f,-0.13963f,0.0f,0.0f));
        abdomen.addChild("facet16",ModelPartBuilder.create()
            .uv(350,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(-7.17f,-0.34f,-3.54f,-0.22689f,-0.15708f,0.27925f));
        abdomen.addChild("facet17",ModelPartBuilder.create()
            .uv(350,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(7.17f,-0.34f,-3.54f,-0.22689f,0.15708f,-0.27925f));
        abdomen.addChild("facet18",ModelPartBuilder.create()
            .uv(274,27).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(-8.19f,1.26f,-3.22f,-0.24435f,-0.20944f,0.38397f));
        abdomen.addChild("facet19",ModelPartBuilder.create()
            .uv(274,27).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(8.19f,1.26f,-3.22f,-0.24435f,0.20944f,-0.38397f));
        abdomen.addChild("facet20",ModelPartBuilder.create()
            .uv(366,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(-7.38f,0.2f,0.67f,-0.22689f,-0.20944f,0.27925f));
        abdomen.addChild("facet21",ModelPartBuilder.create()
            .uv(366,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(7.38f,0.2f,0.67f,-0.22689f,0.20944f,-0.27925f));
        abdomen.addChild("facet22",ModelPartBuilder.create()
            .uv(274,27).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(-8.39f,1.76f,0.99f,-0.24435f,-0.20944f,0.38397f));
        abdomen.addChild("facet23",ModelPartBuilder.create()
            .uv(274,27).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(8.39f,1.76f,0.99f,-0.24435f,0.20944f,-0.38397f));
        abdomen.addChild("facet24",ModelPartBuilder.create()
            .uv(350,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(-7.17f,0.74f,4.88f,-0.22689f,-0.2618f,0.27925f));
        abdomen.addChild("facet25",ModelPartBuilder.create()
            .uv(350,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(7.17f,0.74f,4.88f,-0.22689f,0.2618f,-0.27925f));
        abdomen.addChild("facet26",ModelPartBuilder.create()
            .uv(274,27).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(-8.19f,2.26f,5.2f,-0.24435f,-0.20944f,0.38397f));
        abdomen.addChild("facet27",ModelPartBuilder.create()
            .uv(274,27).cuboid(-1.0f,-1.0f,-2.0f,2,2,4),ModelTransform.of(8.19f,2.26f,5.2f,-0.24435f,0.20944f,-0.38397f));
        upper.addChild("facet28",ModelPartBuilder.create()
            .uv(128,27).cuboid(-2.0f,-2.0f,-2.0f,4,4,4),ModelTransform.of(2.03f,-0.18f,0.04f,0.0f,0.0f,0.13963f));
        shin.addChild("facet29",ModelPartBuilder.create()
            .uv(144,27).cuboid(-2.5f,-2.0f,-2.0f,5,4,4),ModelTransform.of(3.54f,0.26f,-0.04f,0.0f,0.0f,-0.15708f));
        knee.addChild("facet30",ModelPartBuilder.create()
            .uv(286,27).cuboid(-1.5f,-1.0f,-2.0f,3,2,4),ModelTransform.of(0f,-1.94f,0.08f,0.0f,0.0f,0.20944f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(382,0).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(-5.71f,-7.86f,-3f,0.31416f,-0.24435f,-0.13963f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(382,0).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(5.71f,-7.86f,-3f,0.31416f,0.24435f,0.13963f));
        head.addChild("facet33",ModelPartBuilder.create()
            .uv(38,27).cuboid(-1.5f,-2.0f,-2.5f,3,4,5),ModelTransform.of(-5.29f,0.5f,2.19f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet34",ModelPartBuilder.create()
            .uv(38,27).cuboid(-1.5f,-2.0f,-2.5f,3,4,5),ModelTransform.of(5.29f,0.5f,2.19f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(2.02f,-1.33f,-4.0f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(54,27).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(186,27).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.675f,-2.6f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(200,27).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.675f,-2.6f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2.55f; socket.yScale=2.55f; socket.zScale=1f;
        return model;
    }
}
