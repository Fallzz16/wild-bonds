package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class JabuboiParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-6.0f,-2.43f,-11.3f,12,10,19)
            .uv(94,0).cuboid(-5.0f,5.43f,-9.3f,10,3,15)
            .uv(420,0).cuboid(-7.5f,-0.35f,0.34f,15,2,9)
            .uv(468,0).cuboid(-7.0f,-1.75f,0.84f,14,3,8)
            .uv(360,29).cuboid(-3.5f,-3.17f,1.71f,7,3,2)
            .uv(360,29).cuboid(-3.5f,-3.73f,3.84f,7,3,2)
            .uv(360,29).cuboid(-3.5f,-3.17f,5.97f,7,3,2),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(144,0).cuboid(-6.5f,-5.0f,-3.5f,13,10,7),ModelTransform.of(0f,2.25f,-8.07f,0.06981f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(184,0).cuboid(-6.5f,-4.5f,-3.5f,13,9,7),ModelTransform.of(0f,2.38f,4.66f,-0.08727f,0.0f,0.0f));
        root.addChild("armor",ModelPartBuilder.create()
            .uv(62,0).cuboid(-7.59f,-2.09f,-8.8f,2,7,14)
            .uv(62,0).cuboid(5.59f,-2.09f,-8.8f,2,7,14),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(346,0).cuboid(-7.5f,-3.28f,-6.8f,15,2,10)
            .uv(6,29).cuboid(-4.0f,-3.78f,-5.8f,8,1,8)
            .uv(92,29).cuboid(-3.5f,-4.16f,-5.3f,7,1,7)
            .uv(442,29).cuboid(-1.5f,-5.08f,-6.8f,3,1,2)
            .uv(294,0).cuboid(-7.55f,-2.78f,-5.3f,1,6,7)
            .uv(294,0).cuboid(6.55f,-2.78f,-5.3f,1,6,7)
            .uv(0,29).cuboid(-7.9f,-2.78f,-2.8f,1,8,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(0,29).cuboid(6.9f,-2.78f,-2.8f,1,8,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(378,29).cuboid(-8.1f,2.22f,-3.3f,1,2,3)
            .uv(378,29).cuboid(7.1f,2.22f,-3.3f,1,2,3)
            .uv(192,29).cuboid(-7.88f,-2.56f,1.2f,1,6,1)
            .uv(192,29).cuboid(6.88f,-2.56f,1.2f,1,6,1),ModelTransform.NONE);
        saddle.addChild("facet2",ModelPartBuilder.create()
            .uv(386,29).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-3.53f,2.2f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet3",ModelPartBuilder.create()
            .uv(422,29).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-3.63f,-5.8f,0.24435f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(224,0).cuboid(-4.5f,-4.2f,-6.7f,9,9,7)
            .uv(196,29).cuboid(-3.5f,0.64f,-7.97f,7,4,3)
            .uv(216,29).cuboid(-3.0f,0.47f,-9.18f,6,4,3)
            .uv(452,29).cuboid(-1.91f,1.19f,-9.42f,1,2,1)
            .uv(452,29).cuboid(0.91f,1.19f,-9.42f,1,2,1)
            .uv(120,29).cuboid(-4.0f,-5.2f,-5.5f,8,2,6)
            .uv(234,29).cuboid(-5.0f,0.1f,-6.62f,2,2,5)
            .uv(234,29).cuboid(3.0f,0.1f,-6.62f,2,2,5),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet4",ModelPartBuilder.create()
            .uv(338,29).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(-5.33f,-2.34f,-2.84f,-0.12217f,0.0f,-0.99484f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet5",ModelPartBuilder.create()
            .uv(338,29).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(5.33f,-2.34f,-2.84f,-0.12217f,0.0f,0.99484f));
        earR.addChild("facet6",ModelPartBuilder.create()
            .uv(456,29).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(-5.45f,-2.88f,-3.59f,-0.12217f,0.0f,-0.99484f));
        earL.addChild("facet7",ModelPartBuilder.create()
            .uv(456,29).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(5.45f,-2.88f,-3.59f,-0.12217f,0.0f,0.99484f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet8",ModelPartBuilder.create()
            .uv(148,29).cuboid(-1.0f,-3.0f,-1.0f,2,6,2),ModelTransform.of(0f,3.84f,8.19f,0.27925f,0.0f,0.0f));
        tail.addChild("facet9",ModelPartBuilder.create()
            .uv(348,29).cuboid(-1.5f,-1.5f,-1.5f,3,3,3),ModelTransform.of(0f,7.06f,9.19f,0.13963f,0.0f,0.0f));
        root.addChild("front",ModelPartBuilder.create()
            .uv(256,0).cuboid(-2.0f,-0.44f,-2.5f,4,11,5)
            .uv(248,29).cuboid(-2.0f,7.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(264,29).cuboid(-2.0f,10f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(452,29).cuboid(-0.5f,10.08f,-3.18f,1,2,1)
            .uv(156,29).cuboid(-2.5f,10.21f,-3.5f,5,1,7),ModelTransform.NONE);
        root.addChild("hind",ModelPartBuilder.create()
            .uv(256,0).cuboid(-2.0f,-0.44f,-2.5f,4,11,5)
            .uv(248,29).cuboid(-2.0f,7.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(264,29).cuboid(-2.0f,10f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(452,29).cuboid(-0.5f,10.08f,-3.18f,1,2,1)
            .uv(156,29).cuboid(-2.5f,10.21f,-3.5f,5,1,7),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(282,29).cuboid(-4.5f,-5.06f,-6.7f,9,2,5,new Dilation(0.03125f,0.0f,0.03125f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(38,29).cuboid(-2.5f,3f,-3.0f,5,3,6),ModelTransform.NONE);
        body.addChild("facet10",ModelPartBuilder.create()
            .uv(408,29).cuboid(-2.5f,-1.5f,-1.0f,5,3,2,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(-4.8f,-0.53f,2.74f,0.0f,0.0f,-0.38397f));
        body.addChild("facet11",ModelPartBuilder.create()
            .uv(408,29).cuboid(-2.5f,-1.5f,-1.0f,5,3,2,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(4.8f,-0.53f,2.74f,0.0f,0.0f,0.38397f));
        body.addChild("facet12",ModelPartBuilder.create()
            .uv(408,29).cuboid(-2.5f,-1.5f,-1.0f,5,3,2,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.of(-4.8f,-1.02f,4.84f,0.0f,0.0f,-0.38397f));
        body.addChild("facet13",ModelPartBuilder.create()
            .uv(408,29).cuboid(-2.5f,-1.5f,-1.0f,5,3,2,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.of(4.8f,-1.02f,4.84f,0.0f,0.0f,0.38397f));
        body.addChild("facet14",ModelPartBuilder.create()
            .uv(408,29).cuboid(-2.5f,-1.5f,-1.0f,5,3,2,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(-4.8f,-0.53f,6.94f,0.0f,0.0f,-0.38397f));
        body.addChild("facet15",ModelPartBuilder.create()
            .uv(408,29).cuboid(-2.5f,-1.5f,-1.0f,5,3,2,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(4.8f,-0.53f,6.94f,0.0f,0.0f,0.38397f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(274,0).cuboid(-1.5f,-3.5f,-3.5f,3,7,7),ModelTransform.of(-6.15f,1.68f,-7.04f,0.0f,0.0f,-0.20944f));
        body.addChild("facet17",ModelPartBuilder.create()
            .uv(274,0).cuboid(-1.5f,-3.5f,-3.5f,3,7,7),ModelTransform.of(6.15f,1.68f,-7.04f,0.0f,0.0f,0.20944f));
        body.addChild("facet18",ModelPartBuilder.create()
            .uv(310,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(-5.49f,2.37f,-7.31f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet19",ModelPartBuilder.create()
            .uv(310,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(5.49f,2.37f,-7.31f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet22",ModelPartBuilder.create()
            .uv(328,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(-5.44f,2.57f,4.28f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet23",ModelPartBuilder.create()
            .uv(328,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(5.44f,2.57f,4.28f,-0.22689f,0.15708f,-0.19199f));
        head.addChild("facet26",ModelPartBuilder.create()
            .uv(180,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4),ModelTransform.of(-4.29f,0.95f,-1.87f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet27",ModelPartBuilder.create()
            .uv(180,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4),ModelTransform.of(4.29f,0.95f,-1.87f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.0f,-0.97f,-6.435f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(74,29).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(310,29).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(324,29).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2f; socket.yScale=1.15f; socket.zScale=0.65f;
        return model;
    }
}
