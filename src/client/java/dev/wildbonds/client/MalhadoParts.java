package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class MalhadoParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-6.0f,-2.43f,-11.3f,12,10,19)
            .uv(146,0).cuboid(-5.0f,5.43f,-9.3f,10,3,15)
            .uv(94,0).cuboid(-6.5f,2.15f,-8.26f,13,7,13),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(196,0).cuboid(-6.5f,-5.0f,-3.5f,13,10,7,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,2.25f,-8.07f,0.06981f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(236,0).cuboid(-6.5f,-4.5f,-3.5f,13,9,7,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,2.38f,4.66f,-0.08727f,0.0f,0.0f));
        root.addChild("armor",ModelPartBuilder.create()
            .uv(62,0).cuboid(-7.59f,-2.09f,-8.8f,2,7,14)
            .uv(62,0).cuboid(5.59f,-2.09f,-8.8f,2,7,14),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(378,0).cuboid(-7.5f,-3.28f,-6.8f,15,2,10)
            .uv(458,0).cuboid(-4.0f,-3.78f,-5.8f,8,1,8)
            .uv(32,29).cuboid(-3.5f,-4.16f,-5.3f,7,1,7)
            .uv(300,29).cuboid(-1.5f,-5.08f,-6.8f,3,1,2)
            .uv(326,0).cuboid(-7.55f,-2.78f,-5.3f,1,6,7)
            .uv(326,0).cuboid(6.55f,-2.78f,-5.3f,1,6,7)
            .uv(452,0).cuboid(-7.9f,-2.78f,-2.8f,1,8,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(452,0).cuboid(6.9f,-2.78f,-2.8f,1,8,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(232,29).cuboid(-8.1f,2.22f,-3.3f,1,2,3)
            .uv(232,29).cuboid(7.1f,2.22f,-3.3f,1,2,3)
            .uv(72,29).cuboid(-7.88f,-2.56f,1.2f,1,6,1)
            .uv(72,29).cuboid(6.88f,-2.56f,1.2f,1,6,1),ModelTransform.NONE);
        saddle.addChild("facet2",ModelPartBuilder.create()
            .uv(240,29).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-3.53f,2.2f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet3",ModelPartBuilder.create()
            .uv(268,29).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-3.63f,-5.8f,0.24435f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(276,0).cuboid(-4.5f,-4.2f,-6.7f,9,9,7)
            .uv(76,29).cuboid(-3.5f,0.64f,-7.97f,7,4,3)
            .uv(96,29).cuboid(-2.5f,0.47f,-9.18f,5,4,3)
            .uv(310,29).cuboid(-1.675f,1.19f,-9.42f,1,2,1)
            .uv(310,29).cuboid(0.675f,1.19f,-9.42f,1,2,1)
            .uv(262,29).cuboid(-1.0f,-4.38f,-6.95f,2,4,1),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet4",ModelPartBuilder.create()
            .uv(212,29).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(-5.33f,-2.34f,-2.84f,-0.12217f,0.0f,-1.309f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet5",ModelPartBuilder.create()
            .uv(212,29).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(5.33f,-2.34f,-2.84f,-0.12217f,0.0f,1.309f));
        earR.addChild("facet6",ModelPartBuilder.create()
            .uv(314,29).cuboid(-1.0f,-1.0f,-0.5f,2,2,1,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(-5.45f,-2.88f,-3.59f,-0.12217f,0.0f,-1.309f));
        earL.addChild("facet7",ModelPartBuilder.create()
            .uv(314,29).cuboid(-1.0f,-1.0f,-0.5f,2,2,1,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(5.45f,-2.88f,-3.59f,-0.12217f,0.0f,1.309f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        var tail=root.addChild("tail",ModelPartBuilder.create()
            .uv(288,29).cuboid(-1.0f,0.16f,8.89f,2,2,2,new Dilation(0.03125f,0.0f,0.0f))
            .uv(320,29).cuboid(-0.5f,-0.1f,7.72f,1,1,2),ModelTransform.NONE);
        tail.addChild("facet8",ModelPartBuilder.create()
            .uv(222,29).cuboid(-1.0f,-1.5f,-1.5f,2,3,3),ModelTransform.of(0f,2.34f,8.19f,0.31416f,0.0f,0.0f));
        root.addChild("front",ModelPartBuilder.create()
            .uv(308,0).cuboid(-2.0f,-0.44f,-2.5f,4,11,5)
            .uv(112,29).cuboid(-2.0f,7.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(128,29).cuboid(-2.0f,10f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(310,29).cuboid(-0.5f,10.08f,-3.18f,1,2,1),ModelTransform.NONE);
        root.addChild("hind",ModelPartBuilder.create()
            .uv(308,0).cuboid(-2.0f,-0.44f,-2.5f,4,11,5)
            .uv(112,29).cuboid(-2.0f,7.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(128,29).cuboid(-2.0f,10f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(310,29).cuboid(-0.5f,10.08f,-3.18f,1,2,1),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(146,29).cuboid(-4.5f,-5.06f,-6.7f,9,2,5,new Dilation(0.03125f,0.0f,0.03125f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(490,0).cuboid(-2.5f,3f,-3.0f,5,3,6),ModelTransform.NONE);
        head.addChild("facet9",ModelPartBuilder.create()
            .uv(174,29).cuboid(-1.5f,-2.5f,-1.0f,3,5,2),ModelTransform.of(-4.46f,-1.01f,-4.42f,0.22689f,0.0f,0.38397f));
        head.addChild("facet10",ModelPartBuilder.create()
            .uv(174,29).cuboid(-1.5f,-2.5f,-1.0f,3,5,2),ModelTransform.of(4.46f,-1.01f,-4.42f,0.22689f,0.0f,-0.38397f));
        head.addChild("facet11",ModelPartBuilder.create()
            .uv(296,29).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(-3.03f,-4.45f,-2.8f,0.13539f,0.0f,-0.15731f));
        head.addChild("facet12",ModelPartBuilder.create()
            .uv(296,29).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(3.03f,-4.45f,-2.8f,0.13539f,0.0f,0.15731f));
        body.addChild("facet13",ModelPartBuilder.create()
            .uv(342,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(-5.49f,2.37f,-7.31f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet14",ModelPartBuilder.create()
            .uv(342,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(5.49f,2.37f,-7.31f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet17",ModelPartBuilder.create()
            .uv(360,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(-5.44f,2.57f,4.28f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet18",ModelPartBuilder.create()
            .uv(360,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(5.44f,2.57f,4.28f,-0.22689f,0.15708f,-0.19199f));
        head.addChild("facet21",ModelPartBuilder.create()
            .uv(60,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4),ModelTransform.of(-4.29f,0.95f,-1.87f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet22",ModelPartBuilder.create()
            .uv(60,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4),ModelTransform.of(4.29f,0.95f,-1.87f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.0f,-0.97f,-6.435f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(14,29).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(184,29).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(198,29).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2f; socket.yScale=1.15f; socket.zScale=0.65f;
        return model;
    }
}
