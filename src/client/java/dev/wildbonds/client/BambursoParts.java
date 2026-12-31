package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class BambursoParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-8.0f,3.2f,-9.0f,16,14,24)
            .uv(80,0).cuboid(-8.5f,1.36f,-14.0f,17,16,14)
            .uv(142,0).cuboid(-7.0f,11.36f,-12.0f,14,7,20)
            .uv(264,0).cuboid(-7.0f,2.08f,-2.0f,14,9,16)
            .uv(210,0).cuboid(-9.0f,1.02f,-13.91f,18,17,9)
            .uv(0,38).cuboid(-6.0f,5.1f,-15.23f,12,10,4),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(374,38).cuboid(-2.0f,-2.0f,-2.0f,4,4,4),ModelTransform.of(0f,8.0f,15.28f,0.33161f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(356,0).cuboid(-6.0f,-5.2f,-4.58f,12,11,10)
            .uv(480,0).cuboid(-5.0f,-3.74f,-6.8f,10,9,6)
            .uv(210,38).cuboid(-3.0f,-0.64f,-10.22f,6,5,6)
            .uv(68,52).cuboid(-2.0f,-0.94f,-10.65f,4,2,2)
            .uv(110,52).cuboid(-2.0f,2.57f,-10.32f,4,1,1)
            .uv(472,38).cuboid(-2.5f,3f,-9.93f,5,2,5)
            .uv(120,52).cuboid(-4.74f,-3.43f,-6.92f,2,1,1)
            .uv(120,52).cuboid(2.74f,-3.43f,-6.92f,2,1,1),ModelTransform.NONE);
        head.addChild("facet1",ModelPartBuilder.create()
            .uv(32,38).cuboid(-1.5f,-4.0f,-3.0f,3,8,6),ModelTransform.of(-5.16f,1.1f,-1.84f,0.13963f,0.0f,-0.15708f));
        head.addChild("facet2",ModelPartBuilder.create()
            .uv(32,38).cuboid(-1.5f,-4.0f,-3.0f,3,8,6),ModelTransform.of(5.16f,1.1f,-1.84f,0.13963f,0.0f,0.15708f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(324,0).cuboid(-10.1f,4f,0.24f,3,9,13)
            .uv(324,0).cuboid(7.1f,4f,0.24f,3,9,13),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(390,38).cuboid(-5.0f,-5.84f,-3.71f,10,2,6),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(66,38).cuboid(-4.0f,2.26f,-3.48f,8,4,9),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet3",ModelPartBuilder.create()
            .uv(492,38).cuboid(-2.0f,-2.0f,-1.5f,4,4,3),ModelTransform.of(-4.63f,-5.32f,1.6f,-0.13963f,0.0f,-0.40143f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet4",ModelPartBuilder.create()
            .uv(492,38).cuboid(-2.0f,-2.0f,-1.5f,4,4,3),ModelTransform.of(4.63f,-5.32f,1.6f,-0.13963f,0.0f,0.40143f));
        head.addChild("facet5",ModelPartBuilder.create()
            .uv(28,52).cuboid(-2.0f,-2.5f,-0.5f,4,5,1),ModelTransform.of(-3.58f,-1.38f,-6.38f,0.0f,0.0f,0.40143f));
        head.addChild("facet6",ModelPartBuilder.create()
            .uv(28,52).cuboid(-2.0f,-2.5f,-0.5f,4,5,1),ModelTransform.of(3.58f,-1.38f,-6.38f,0.0f,0.0f,-0.40143f));
        var front=root.addChild("front",ModelPartBuilder.create()
            .uv(426,0).cuboid(-3.5f,-1f,-3.16f,7,9,8)
            .uv(100,38).cuboid(-3.5f,6.69f,-4.54f,7,3,10,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        root.addChild("frontRight",ModelPartBuilder.create()
            .uv(126,52).cuboid(-0.5f,-0.5f,-0.9f,1,1,1),ModelTransform.of(-2f,9.0f,-4.3f,0f,0f,0f));
        root.addChild("frontMiddle",ModelPartBuilder.create()
            .uv(126,52).cuboid(-0.5f,-0.5f,-0.9f,1,1,1),ModelTransform.of(0f,9.0f,-4.3f,0f,0f,0f));
        root.addChild("frontLeft",ModelPartBuilder.create()
            .uv(126,52).cuboid(-0.5f,-0.5f,-0.9f,1,1,1),ModelTransform.of(2f,9.0f,-4.3f,0f,0f,0f));
        root.addChild("hind",ModelPartBuilder.create()
            .uv(426,0).cuboid(-3.5f,-1f,-3.16f,7,9,8)
            .uv(100,38).cuboid(-3.5f,6.69f,-4.54f,7,3,10,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        root.addChild("hindRight",ModelPartBuilder.create()
            .uv(126,52).cuboid(-0.5f,-0.5f,-0.9f,1,1,1),ModelTransform.of(-2f,9.0f,-4.3f,0f,0f,0f));
        root.addChild("hindMiddle",ModelPartBuilder.create()
            .uv(126,52).cuboid(-0.5f,-0.5f,-0.9f,1,1,1),ModelTransform.of(0f,9.0f,-4.3f,0f,0f,0f));
        root.addChild("hindLeft",ModelPartBuilder.create()
            .uv(126,52).cuboid(-0.5f,-0.5f,-0.9f,1,1,1),ModelTransform.of(2f,9.0f,-4.3f,0f,0f,0f));
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(134,38).cuboid(-9.0f,0.77f,-6.45f,18,2,10,new Dilation(0.03125f,0.0f,0.0f))
            .uv(324,38).cuboid(-4.0f,0.27f,-5.45f,8,1,8)
            .uv(422,38).cuboid(-3.5f,-0.11f,-4.95f,7,1,7)
            .uv(100,52).cuboid(-1.5f,-1.03f,-6.45f,3,1,2)
            .uv(50,38).cuboid(-9.05f,1.27f,-4.95f,1,7,7,new Dilation(0.03125f,0.0f,0.0f))
            .uv(50,38).cuboid(8.05f,1.27f,-4.95f,1,7,7,new Dilation(0.03125f,0.0f,0.0f))
            .uv(234,38).cuboid(-9.4f,1.27f,-2.45f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(234,38).cuboid(8.4f,1.27f,-2.45f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(38,52).cuboid(-9.6f,7.27f,-2.95f,1,2,3)
            .uv(38,52).cuboid(8.6f,7.27f,-2.95f,1,2,3)
            .uv(450,38).cuboid(-9.38f,1.49f,1.55f,1,7,1)
            .uv(450,38).cuboid(8.38f,1.49f,1.55f,1,7,1),ModelTransform.NONE);
        saddle.addChild("facet13",ModelPartBuilder.create()
            .uv(46,52).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,0.52f,2.55f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet14",ModelPartBuilder.create()
            .uv(80,52).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,0.42f,-5.45f,0.24435f,0.0f,0.0f));
        body.addChild("facet15",ModelPartBuilder.create()
            .uv(400,0).cuboid(-2.5f,-5.0f,-4.0f,5,10,8,new Dilation(-0.3250f,-0.3000f,-0.3600f)),ModelTransform.of(-7.49f,10.02f,-3.96f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(400,0).cuboid(-2.5f,-5.0f,-4.0f,5,10,8,new Dilation(-0.3250f,-0.3000f,-0.3600f)),ModelTransform.of(7.49f,10.02f,-3.96f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet19",ModelPartBuilder.create()
            .uv(456,0).cuboid(-2.5f,-5.0f,-3.5f,5,10,7,new Dilation(-0.3250f,-0.3000f,-0.3150f)),ModelTransform.of(-7.44f,10.3f,10.68f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(456,0).cuboid(-2.5f,-5.0f,-3.5f,5,10,7,new Dilation(-0.3250f,-0.3000f,-0.3150f)),ModelTransform.of(7.44f,10.3f,10.68f,-0.22689f,0.15708f,-0.19199f));
        front.addChild("facet21",ModelPartBuilder.create()
            .uv(454,38).cuboid(-3.0f,-2.5f,-1.5f,6,5,3),ModelTransform.of(0f,2.04f,-2.76f,-0.24435f,0.0f,0.0f));
        body.addChild("facet22",ModelPartBuilder.create()
            .uv(308,38).cuboid(-2.0f,-3.0f,-2.0f,4,6,4),ModelTransform.of(-4.96f,13.34f,-8.72f,-0.29671f,-0.13963f,-0.41888f));
        body.addChild("facet23",ModelPartBuilder.create()
            .uv(308,38).cuboid(-2.0f,-3.0f,-2.0f,4,6,4),ModelTransform.of(4.96f,13.34f,-8.72f,-0.29671f,0.13963f,0.41888f));
        body.addChild("facet26",ModelPartBuilder.create()
            .uv(256,38).cuboid(-1.5f,-3.0f,-2.5f,3,6,5),ModelTransform.of(-7.9f,10.82f,-5.68f,-0.33161f,-0.2618f,-0.08727f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(256,38).cuboid(-1.5f,-3.0f,-2.5f,3,6,5),ModelTransform.of(7.9f,10.82f,-5.68f,-0.33161f,0.2618f,0.08727f));
        head.addChild("facet30",ModelPartBuilder.create()
            .uv(272,38).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(-5.79f,1.15f,2.32f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet31",ModelPartBuilder.create()
            .uv(272,38).cuboid(-1.5f,-2.5f,-3.0f,3,5,6),ModelTransform.of(5.79f,1.15f,2.32f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.78f,-1.73f,-6.47f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(356,38).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(0,52).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(14,52).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=1.72f; socket.yScale=1.65f; socket.zScale=1f;
        return model;
    }
}
