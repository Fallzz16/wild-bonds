package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class CogursoParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-8.0f,3.2f,-9.0f,16,14,24)
            .uv(80,0).cuboid(-8.5f,1.36f,-14.0f,17,16,14)
            .uv(142,0).cuboid(-7.0f,11.36f,-12.0f,14,7,20)
            .uv(210,0).cuboid(-7.0f,2.08f,-2.0f,14,9,16)
            .uv(270,0).cuboid(-9.5f,1.14f,-15.53f,19,16,8)
            .uv(64,53).cuboid(-9.0f,-0.26f,-11.0f,2,3,2)
            .uv(372,38).cuboid(-11.0f,-1.36f,-13.0f,6,2,6)
            .uv(72,53).cuboid(-10.0f,-2.09f,-12.0f,4,1,4)
            .uv(64,53).cuboid(7.0f,-0.26f,-11.0f,2,3,2)
            .uv(490,38).cuboid(5.5f,-1.36f,-12.5f,5,2,5)
            .uv(126,53).cuboid(6.5f,-2.09f,-11.5f,3,1,3)
            .uv(64,53).cuboid(4.0f,-0.26f,8.0f,2,3,2)
            .uv(490,38).cuboid(2.5f,-1.36f,6.5f,5,2,5)
            .uv(126,53).cuboid(3.5f,-2.09f,7.5f,3,1,3)
            .uv(64,53).cuboid(-5.0f,-0.26f,10.0f,2,3,2)
            .uv(372,38).cuboid(-7.0f,-1.36f,8.0f,6,2,6)
            .uv(72,53).cuboid(-6.0f,-2.09f,9.0f,4,1,4),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(396,38).cuboid(-2.0f,-2.0f,-2.0f,4,4,4),ModelTransform.of(0f,8.0f,15.28f,0.33161f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(356,0).cuboid(-6.0f,-5.2f,-4.58f,12,11,10)
            .uv(476,0).cuboid(-5.0f,-3.74f,-6.8f,10,9,6)
            .uv(210,38).cuboid(-3.0f,-0.64f,-10.22f,6,5,6)
            .uv(138,53).cuboid(-2.0f,-0.94f,-10.65f,4,2,2)
            .uv(186,53).cuboid(-2.0f,2.57f,-10.32f,4,1,1)
            .uv(0,53).cuboid(-2.5f,3f,-9.93f,5,2,5)
            .uv(48,53).cuboid(-1.0f,-5f,-7.3f,2,5,1),ModelTransform.NONE);
        head.addChild("facet1",ModelPartBuilder.create()
            .uv(16,38).cuboid(-1.5f,-4.0f,-3.0f,3,8,6),ModelTransform.of(-5.16f,1.1f,-1.84f,0.13963f,0.0f,-0.15708f));
        head.addChild("facet2",ModelPartBuilder.create()
            .uv(16,38).cuboid(-1.5f,-4.0f,-3.0f,3,8,6),ModelTransform.of(5.16f,1.1f,-1.84f,0.13963f,0.0f,0.15708f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(324,0).cuboid(-10.1f,4f,0.24f,3,9,13)
            .uv(324,0).cuboid(7.1f,4f,0.24f,3,9,13),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(412,38).cuboid(-5.0f,-5.84f,-3.71f,10,2,6),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(34,38).cuboid(-4.0f,2.26f,-3.48f,8,4,9),ModelTransform.NONE);
        var front=root.addChild("front",ModelPartBuilder.create()
            .uv(450,0).cuboid(-3.0f,-1.12f,-3.04f,6,9,7)
            .uv(68,38).cuboid(-3.5f,3.36f,-3.54f,7,4,8)
            .uv(98,38).cuboid(-3.0f,6.98f,-4.55f,6,3,9,new Dilation(0.03125f,0.0f,0.0625f)),ModelTransform.NONE);
        var frontRight=root.addChild("frontRight",ModelPartBuilder.create(),ModelTransform.of(-2f,9.12f,-4.4f,0f,0f,0f));
        frontRight.addChild("facet4",ModelPartBuilder.create()
            .uv(196,53).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0f,0.0f,-0.4f,-0.19199f,0.0f,0.0f));
        var frontMiddle=root.addChild("frontMiddle",ModelPartBuilder.create(),ModelTransform.of(0f,9.12f,-4.4f,0f,0f,0f));
        frontMiddle.addChild("facet6",ModelPartBuilder.create()
            .uv(196,53).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0f,0.0f,-0.4f,-0.19199f,0.0f,0.0f));
        var frontLeft=root.addChild("frontLeft",ModelPartBuilder.create(),ModelTransform.of(2f,9.12f,-4.4f,0f,0f,0f));
        frontLeft.addChild("facet8",ModelPartBuilder.create()
            .uv(196,53).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0f,0.0f,-0.4f,-0.19199f,0.0f,0.0f));
        root.addChild("hind",ModelPartBuilder.create()
            .uv(450,0).cuboid(-3.0f,-1.12f,-1.72f,6,9,7)
            .uv(68,38).cuboid(-3.5f,3.36f,-2.22f,7,4,8)
            .uv(98,38).cuboid(-3.0f,6.98f,-3.23f,6,3,9,new Dilation(0.03125f,0.0f,0.0625f)),ModelTransform.NONE);
        var hindRight=root.addChild("hindRight",ModelPartBuilder.create(),ModelTransform.of(-2f,9.12f,-3.08f,0f,0f,0f));
        hindRight.addChild("facet10",ModelPartBuilder.create()
            .uv(196,53).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0f,0.0f,-0.4f,-0.19199f,0.0f,0.0f));
        var hindMiddle=root.addChild("hindMiddle",ModelPartBuilder.create(),ModelTransform.of(0f,9.12f,-3.08f,0f,0f,0f));
        hindMiddle.addChild("facet12",ModelPartBuilder.create()
            .uv(196,53).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0f,0.0f,-0.4f,-0.19199f,0.0f,0.0f));
        var hindLeft=root.addChild("hindLeft",ModelPartBuilder.create(),ModelTransform.of(2f,9.12f,-3.08f,0f,0f,0f));
        hindLeft.addChild("facet14",ModelPartBuilder.create()
            .uv(196,53).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(0f,0.0f,-0.4f,-0.19199f,0.0f,0.0f));
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet15",ModelPartBuilder.create()
            .uv(54,53).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(-4.57f,-5.04f,1.7f,-0.13963f,0.0f,-0.47124f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet16",ModelPartBuilder.create()
            .uv(54,53).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(4.57f,-5.04f,1.7f,-0.13963f,0.0f,0.47124f));
        earR.addChild("facet17",ModelPartBuilder.create()
            .uv(170,53).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(-4.77f,-5.55f,1.02f,-0.13963f,0.0f,-0.47124f));
        earL.addChild("facet18",ModelPartBuilder.create()
            .uv(170,53).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(4.77f,-5.55f,1.02f,-0.13963f,0.0f,0.47124f));
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(128,38).cuboid(-9.0f,0.77f,-6.45f,18,2,10)
            .uv(318,38).cuboid(-4.0f,0.27f,-5.45f,8,1,8)
            .uv(444,38).cuboid(-3.5f,-0.11f,-4.95f,7,1,7)
            .uv(176,53).cuboid(-1.5f,-1.03f,-6.45f,3,1,2)
            .uv(0,38).cuboid(-9.05f,1.27f,-4.95f,1,8,7)
            .uv(0,38).cuboid(8.05f,1.27f,-4.95f,1,8,7)
            .uv(184,38).cuboid(-9.4f,1.27f,-2.45f,1,10,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(184,38).cuboid(8.4f,1.27f,-2.45f,1,10,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(88,53).cuboid(-9.6f,8.27f,-2.95f,1,2,3)
            .uv(88,53).cuboid(8.6f,8.27f,-2.95f,1,2,3)
            .uv(350,38).cuboid(-9.38f,1.49f,1.55f,1,8,1)
            .uv(350,38).cuboid(8.38f,1.49f,1.55f,1,8,1),ModelTransform.NONE);
        saddle.addChild("facet19",ModelPartBuilder.create()
            .uv(96,53).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,0.52f,2.55f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet20",ModelPartBuilder.create()
            .uv(150,53).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,0.42f,-5.45f,0.24435f,0.0f,0.0f));
        head.addChild("facet21",ModelPartBuilder.create()
            .uv(118,53).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(-4.21f,-4.62f,-2.59f,-0.20944f,0.0f,-0.55851f));
        head.addChild("facet22",ModelPartBuilder.create()
            .uv(118,53).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(4.21f,-4.62f,-2.59f,-0.20944f,0.0f,0.55851f));
        body.addChild("facet23",ModelPartBuilder.create()
            .uv(400,0).cuboid(-2.5f,-5.0f,-4.0f,5,10,8,new Dilation(-0.3250f,-0.3000f,-0.3600f)),ModelTransform.of(-7.49f,10.02f,-3.96f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet24",ModelPartBuilder.create()
            .uv(400,0).cuboid(-2.5f,-5.0f,-4.0f,5,10,8,new Dilation(-0.3250f,-0.3000f,-0.3600f)),ModelTransform.of(7.49f,10.02f,-3.96f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(426,0).cuboid(-2.5f,-5.0f,-3.5f,5,10,7,new Dilation(-0.3250f,-0.3000f,-0.3150f)),ModelTransform.of(-7.44f,10.3f,10.68f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet28",ModelPartBuilder.create()
            .uv(426,0).cuboid(-2.5f,-5.0f,-3.5f,5,10,7,new Dilation(-0.3250f,-0.3000f,-0.3150f)),ModelTransform.of(7.44f,10.3f,10.68f,-0.22689f,0.15708f,-0.19199f));
        front.addChild("facet29",ModelPartBuilder.create()
            .uv(472,38).cuboid(-3.0f,-2.5f,-1.5f,6,5,3,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,2.04f,-2.76f,-0.24435f,0.0f,0.0f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(302,38).cuboid(-2.0f,-3.0f,-2.0f,4,6,4),ModelTransform.of(-4.96f,13.34f,-8.72f,-0.29671f,-0.13963f,-0.41888f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(302,38).cuboid(-2.0f,-3.0f,-2.0f,4,6,4),ModelTransform.of(4.96f,13.34f,-8.72f,-0.29671f,0.13963f,0.41888f));
        body.addChild("facet34",ModelPartBuilder.create()
            .uv(250,38).cuboid(-1.5f,-3.0f,-2.5f,3,6,5),ModelTransform.of(-7.9f,10.82f,-5.68f,-0.33161f,-0.2618f,-0.08727f));
        body.addChild("facet35",ModelPartBuilder.create()
            .uv(250,38).cuboid(-1.5f,-3.0f,-2.5f,3,6,5),ModelTransform.of(7.9f,10.82f,-5.68f,-0.33161f,0.2618f,0.08727f));
        head.addChild("facet38",ModelPartBuilder.create()
            .uv(266,38).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(-5.79f,1.15f,2.32f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet39",ModelPartBuilder.create()
            .uv(266,38).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(5.79f,1.15f,2.32f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.78f,-1.73f,-6.47f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(354,38).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(20,53).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(34,53).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=1.72f; socket.yScale=1.65f; socket.zScale=1f;
        return model;
    }
}
