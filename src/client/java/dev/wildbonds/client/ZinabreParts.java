package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class ZinabreParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-6.0f,-2.43f,-11.3f,12,10,19)
            .uv(94,0).cuboid(-5.0f,5.43f,-9.3f,10,3,15)
            .uv(184,0).cuboid(-7.7f,-3.19f,-11.71f,3,10,6)
            .uv(184,0).cuboid(4.7f,-3.19f,-11.71f,3,10,6)
            .uv(428,29).cuboid(-8.84f,-2.18f,-11.01f,1,1,1)
            .uv(428,29).cuboid(7.84f,-2.18f,-11.01f,1,1,1)
            .uv(428,29).cuboid(-8.84f,-2.18f,-7.41f,1,1,1)
            .uv(428,29).cuboid(7.84f,-2.18f,-7.41f,1,1,1)
            .uv(298,29).cuboid(-8.38f,4.81f,-10.71f,1,1,4)
            .uv(298,29).cuboid(7.38f,4.81f,-10.71f,1,1,4)
            .uv(308,29).cuboid(-4.21f,-4f,3.91f,2,3,2)
            .uv(120,29).cuboid(-5.71f,-5.1f,2.41f,5,2,5)
            .uv(372,29).cuboid(-4.71f,-5.83f,3.41f,3,1,3)
            .uv(140,29).cuboid(-7.11f,0.46f,3.63f,1,6,1)
            .uv(308,29).cuboid(2.21f,-4f,3.91f,2,3,2)
            .uv(120,29).cuboid(0.71f,-5.1f,2.41f,5,2,5)
            .uv(372,29).cuboid(1.71f,-5.83f,3.41f,3,1,3)
            .uv(140,29).cuboid(6.11f,0.46f,3.63f,1,6,1),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(144,0).cuboid(-6.5f,-5.0f,-3.5f,13,10,7),ModelTransform.of(0f,2.25f,-8.07f,0.06981f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(202,0).cuboid(-6.5f,-4.5f,-3.5f,13,9,7),ModelTransform.of(0f,2.38f,4.66f,-0.08727f,0.0f,0.0f));
        root.addChild("armor",ModelPartBuilder.create()
            .uv(62,0).cuboid(-7.59f,-2.09f,-8.8f,2,7,14)
            .uv(62,0).cuboid(5.59f,-2.09f,-8.8f,2,7,14),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(364,0).cuboid(-7.0f,-3.28f,-6.8f,14,2,10)
            .uv(442,0).cuboid(-4.0f,-3.78f,-5.8f,8,1,8)
            .uv(18,29).cuboid(-3.5f,-4.16f,-5.3f,7,1,7)
            .uv(408,29).cuboid(-1.5f,-5.08f,-6.8f,3,1,2)
            .uv(312,0).cuboid(-7.05f,-2.78f,-5.3f,1,6,7)
            .uv(312,0).cuboid(6.05f,-2.78f,-5.3f,1,6,7)
            .uv(436,0).cuboid(-7.4f,-2.78f,-2.8f,1,8,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(436,0).cuboid(6.4f,-2.78f,-2.8f,1,8,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(316,29).cuboid(-7.6f,2.22f,-3.3f,1,2,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(316,29).cuboid(6.6f,2.22f,-3.3f,1,2,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(144,29).cuboid(-7.38f,-2.56f,1.2f,1,6,1)
            .uv(144,29).cuboid(6.38f,-2.56f,1.2f,1,6,1),ModelTransform.NONE);
        saddle.addChild("facet2",ModelPartBuilder.create()
            .uv(324,29).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-3.53f,2.2f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet3",ModelPartBuilder.create()
            .uv(384,29).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-3.63f,-5.8f,0.24435f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(242,0).cuboid(-4.5f,-4.2f,-6.7f,9,9,7)
            .uv(148,29).cuboid(-3.5f,0.64f,-7.97f,7,4,3)
            .uv(168,29).cuboid(-3.0f,0.47f,-9.18f,6,4,3)
            .uv(418,29).cuboid(-1.91f,1.19f,-9.42f,1,2,1)
            .uv(418,29).cuboid(0.91f,1.19f,-9.42f,1,2,1)
            .uv(46,29).cuboid(-4.5f,-4.74f,-7.1f,9,2,6,new Dilation(0.03125f,0.0f,0.0f))
            .uv(346,29).cuboid(-1.04f,-6.34f,-3.4f,1,3,2)
            .uv(352,29).cuboid(-2.04f,-7.44f,-3.9f,3,2,3)
            .uv(428,29).cuboid(-1.04f,-8.17f,-2.9f,1,1,1),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet4",ModelPartBuilder.create()
            .uv(276,29).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(-5.33f,-2.34f,-2.84f,-0.12217f,0.0f,-0.99484f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet5",ModelPartBuilder.create()
            .uv(276,29).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(5.33f,-2.34f,-2.84f,-0.12217f,0.0f,0.99484f));
        earR.addChild("facet6",ModelPartBuilder.create()
            .uv(422,29).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(-5.45f,-2.88f,-3.59f,-0.12217f,0.0f,-0.99484f));
        earL.addChild("facet7",ModelPartBuilder.create()
            .uv(422,29).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(5.45f,-2.88f,-3.59f,-0.12217f,0.0f,0.99484f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet8",ModelPartBuilder.create()
            .uv(76,29).cuboid(-1.0f,-3.0f,-1.0f,2,6,2),ModelTransform.of(0f,3.84f,8.19f,0.27925f,0.0f,0.0f));
        tail.addChild("facet9",ModelPartBuilder.create()
            .uv(286,29).cuboid(-1.5f,-1.5f,-1.5f,3,3,3),ModelTransform.of(0f,7.06f,9.19f,0.13963f,0.0f,0.0f));
        root.addChild("front",ModelPartBuilder.create()
            .uv(274,0).cuboid(-2.0f,-0.44f,-2.5f,4,11,5)
            .uv(186,29).cuboid(-2.0f,7.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(202,29).cuboid(-2.0f,10f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(418,29).cuboid(-0.5f,10.08f,-3.18f,1,2,1),ModelTransform.NONE);
        root.addChild("hind",ModelPartBuilder.create()
            .uv(274,0).cuboid(-2.0f,-0.44f,-2.5f,4,11,5)
            .uv(186,29).cuboid(-2.0f,7.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(202,29).cuboid(-2.0f,10f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(418,29).cuboid(-0.5f,10.08f,-3.18f,1,2,1),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(220,29).cuboid(-4.5f,-5.06f,-6.7f,9,2,5,new Dilation(0.0625f,0.0f,0.03125f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(474,0).cuboid(-2.5f,3f,-3.0f,5,3,6),ModelTransform.NONE);
        body.addChild("facet10",ModelPartBuilder.create()
            .uv(292,0).cuboid(-1.5f,-4.0f,-3.5f,3,8,7),ModelTransform.of(-6.72f,0.36f,-8.71f,0.0f,0.0f,-0.10472f));
        body.addChild("facet11",ModelPartBuilder.create()
            .uv(292,0).cuboid(-1.5f,-4.0f,-3.5f,3,8,7),ModelTransform.of(6.72f,0.36f,-8.71f,0.0f,0.0f,0.10472f));
        head.addChild("facet12",ModelPartBuilder.create()
            .uv(364,29).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(-3.805f,-4.0f,-2.7f,-0.19865f,0.0f,-0.83524f));
        head.addChild("facet13",ModelPartBuilder.create()
            .uv(364,29).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(3.805f,-4.0f,-2.7f,-0.19865f,0.0f,0.83524f));
        head.addChild("facet14",ModelPartBuilder.create()
            .uv(404,29).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(-5.12f,-6.0f,-1.7f,-0.60063f,0.0f,-0.20699f));
        head.addChild("facet15",ModelPartBuilder.create()
            .uv(404,29).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(5.12f,-6.0f,-1.7f,-0.60063f,0.0f,0.20699f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(432,29).cuboid(-1.0f,-0.5f,-0.5f,2,1,1),ModelTransform.of(-5.79f,1.96f,4.03f,0.0f,0.0f,-0.41888f));
        body.addChild("facet17",ModelPartBuilder.create()
            .uv(432,29).cuboid(-1.0f,-0.5f,-0.5f,2,1,1),ModelTransform.of(-7.43f,3.96f,4.03f,0.0f,0.0f,0.41888f));
        body.addChild("facet18",ModelPartBuilder.create()
            .uv(432,29).cuboid(-1.0f,-0.5f,-0.5f,2,1,1),ModelTransform.of(-5.79f,5.96f,4.03f,0.0f,0.0f,-0.41888f));
        body.addChild("facet19",ModelPartBuilder.create()
            .uv(432,29).cuboid(-1.0f,-0.5f,-0.5f,2,1,1),ModelTransform.of(7.43f,1.96f,4.03f,0.0f,0.0f,-0.41888f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(432,29).cuboid(-1.0f,-0.5f,-0.5f,2,1,1),ModelTransform.of(5.79f,3.96f,4.03f,0.0f,0.0f,0.41888f));
        body.addChild("facet21",ModelPartBuilder.create()
            .uv(432,29).cuboid(-1.0f,-0.5f,-0.5f,2,1,1),ModelTransform.of(7.43f,5.96f,4.03f,0.0f,0.0f,-0.41888f));
        body.addChild("facet22",ModelPartBuilder.create()
            .uv(328,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(-5.49f,2.37f,-7.31f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet23",ModelPartBuilder.create()
            .uv(328,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(5.49f,2.37f,-7.31f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet26",ModelPartBuilder.create()
            .uv(346,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(-5.44f,2.57f,4.28f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(346,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(5.44f,2.57f,4.28f,-0.22689f,0.15708f,-0.19199f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(84,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(-0.1700f,-0.6000f,-0.1000f)),ModelTransform.of(-7.08f,1.17f,-7.88f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(84,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(-0.1700f,-0.6000f,-0.1000f)),ModelTransform.of(7.08f,1.17f,-7.88f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(96,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(-7.08f,2.57f,-5.885f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet33",ModelPartBuilder.create()
            .uv(96,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(7.08f,2.57f,-5.885f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet34",ModelPartBuilder.create()
            .uv(84,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(0.125f,0.0f,0.0f)),ModelTransform.of(-7.08f,3.97f,-3.89f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet35",ModelPartBuilder.create()
            .uv(84,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(-0.1700f,-0.6000f,-0.1000f)),ModelTransform.of(7.08f,3.97f,-3.89f,-0.27925f,0.13963f,0.19199f));
        head.addChild("facet36",ModelPartBuilder.create()
            .uv(108,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4),ModelTransform.of(-4.29f,0.95f,-1.87f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet37",ModelPartBuilder.create()
            .uv(108,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4),ModelTransform.of(4.29f,0.95f,-1.87f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.0f,-0.97f,-6.435f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(0,29).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(248,29).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(262,29).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2f; socket.yScale=1.15f; socket.zScale=0.65f;
        return model;
    }
}
