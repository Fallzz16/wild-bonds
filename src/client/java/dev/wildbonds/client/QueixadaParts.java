package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class QueixadaParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-5.0f,-0.24f,-10.0f,10,8,16)
            .uv(112,0).cuboid(-4.0f,5.62f,-8.0f,8,3,12),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(184,0).cuboid(-5.5f,-4.0f,-3.0f,11,8,6),ModelTransform.of(0f,3.44f,-7.28f,0.06981f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(218,0).cuboid(-5.5f,-3.5f,-3.0f,11,7,6),ModelTransform.of(0f,3.57f,3.44f,-0.08727f,0.0f,0.0f));
        root.addChild("armor",ModelPartBuilder.create()
            .uv(52,0).cuboid(-6.59f,0.1f,-7.5f,2,5,11)
            .uv(52,0).cuboid(4.59f,0.1f,-7.5f,2,5,11),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(252,0).cuboid(-6.0f,-1.09f,-7.0f,12,2,10)
            .uv(462,0).cuboid(-4.0f,-1.59f,-6.0f,8,1,8)
            .uv(100,24).cuboid(-3.5f,-1.97f,-5.5f,7,1,7)
            .uv(368,24).cuboid(-1.5f,-2.89f,-7.0f,3,1,2)
            .uv(296,0).cuboid(-6.05f,-0.59f,-5.5f,1,5,7)
            .uv(296,0).cuboid(5.05f,-0.59f,-5.5f,1,5,7)
            .uv(494,0).cuboid(-6.4f,-0.59f,-3.0f,1,7,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(494,0).cuboid(5.4f,-0.59f,-3.0f,1,7,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(310,24).cuboid(-6.6f,3.41f,-3.5f,1,2,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(310,24).cuboid(5.6f,3.41f,-3.5f,1,2,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(260,24).cuboid(-6.38f,-0.37f,1.0f,1,5,1)
            .uv(260,24).cuboid(5.38f,-0.37f,1.0f,1,5,1),ModelTransform.NONE);
        saddle.addChild("facet2",ModelPartBuilder.create()
            .uv(318,24).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-1.34f,2f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet3",ModelPartBuilder.create()
            .uv(348,24).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-1.44f,-6f,0.24435f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(78,0).cuboid(-4.5f,-4f,-7.85f,9,8,8)
            .uv(0,24).cuboid(-4.5f,0.46f,-8.5f,9,4,5,new Dilation(0.03125f,0.0f,0.0f))
            .uv(264,24).cuboid(-2.5f,0.22f,-10.37f,5,3,3)
            .uv(388,24).cuboid(-1.675f,0.94f,-10.61f,1,1,1)
            .uv(388,24).cuboid(0.675f,0.94f,-10.61f,1,1,1)
            .uv(334,0).cuboid(-5.0f,1.78f,-10.46f,10,4,7)
            .uv(422,0).cuboid(-3.0f,-2.61f,-11.62f,6,5,5)
            .uv(128,24).cuboid(-3.0f,-1.8f,-13.15f,6,4,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(378,24).cuboid(-1.91f,-1.08f,-13.39f,1,2,1)
            .uv(378,24).cuboid(0.91f,-1.08f,-13.39f,1,2,1),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet4",ModelPartBuilder.create()
            .uv(280,24).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(-3.91f,-3.46f,-2.8f,-0.12217f,0.0f,-0.20944f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet5",ModelPartBuilder.create()
            .uv(280,24).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(3.91f,-3.46f,-2.8f,-0.12217f,0.0f,0.20944f));
        earR.addChild("facet6",ModelPartBuilder.create()
            .uv(382,24).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(-4.03f,-4.0f,-3.55f,-0.12217f,0.0f,-0.20944f));
        earL.addChild("facet7",ModelPartBuilder.create()
            .uv(382,24).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(4.03f,-4.0f,-3.55f,-0.12217f,0.0f,0.20944f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        root.addChild("front",ModelPartBuilder.create()
            .uv(444,0).cuboid(-2.0f,-0.44f,-2.5f,4,5,5)
            .uv(146,24).cuboid(-2.0f,1.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(162,24).cuboid(-2.0f,4f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(378,24).cuboid(-0.5f,4.08f,-3.18f,1,2,1),ModelTransform.NONE);
        root.addChild("hind",ModelPartBuilder.create()
            .uv(444,0).cuboid(-2.0f,-0.44f,-2.5f,4,5,5)
            .uv(146,24).cuboid(-2.0f,1.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(162,24).cuboid(-2.0f,4f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(378,24).cuboid(-0.5f,4.08f,-3.18f,1,2,1),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(28,24).cuboid(-4.5f,-4.68f,-7.9f,9,2,7,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(60,24).cuboid(-2.5f,0.2f,-3.0f,5,3,6),ModelTransform.NONE);
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet8",ModelPartBuilder.create()
            .uv(340,24).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(0f,2.8f,6.49f,0.27925f,0.0f,0.0f));
        tail.addChild("facet9",ModelPartBuilder.create()
            .uv(290,24).cuboid(-1.5f,-1.5f,-1.5f,3,3,3),ModelTransform.of(0f,4.06f,7.49f,0.13963f,0.0f,0.0f));
        head.addChild("facet10",ModelPartBuilder.create()
            .uv(302,24).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(-4.65f,2.5f,-9.0f,0.63887f,0.0f,-1.19029f));
        head.addChild("facet11",ModelPartBuilder.create()
            .uv(302,24).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(4.65f,2.5f,-9.0f,0.63887f,0.0f,1.19029f));
        head.addChild("facet12",ModelPartBuilder.create()
            .uv(180,24).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(-6.1f,-0.8f,-10.5f,0.17627f,0.0f,-0.07131f));
        head.addChild("facet13",ModelPartBuilder.create()
            .uv(180,24).cuboid(-0.5f,-3.0f,-0.5f,1,6,1),ModelTransform.of(6.1f,-0.8f,-10.5f,0.17627f,0.0f,0.07131f));
        head.addChild("facet14",ModelPartBuilder.create()
            .uv(312,0).cuboid(-1.5f,-2.0f,-4.0f,3,4,8),ModelTransform.of(0f,-4.0f,-3.26f,0.15708f,0.0f,0.0f));
        body.addChild("facet15",ModelPartBuilder.create()
            .uv(152,0).cuboid(-2.0f,-1.5f,-6.0f,4,3,12),ModelTransform.of(0f,-0.5f,0.99f,0.06981f,0.0f,0.0f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(368,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(-4.49f,3.8f,-6.64f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet17",ModelPartBuilder.create()
            .uv(368,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(4.49f,3.8f,-6.64f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(384,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(-4.44f,3.96f,3.12f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet21",ModelPartBuilder.create()
            .uv(384,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(4.44f,3.96f,3.12f,-0.22689f,0.15708f,-0.19199f));
        body.addChild("facet24",ModelPartBuilder.create()
            .uv(196,24).cuboid(-1.0f,-1.5f,-2.0f,2,3,4,new Dilation(-0.1700f,-0.4500f,-0.1000f)),ModelTransform.of(-6.08f,2.54f,-7.12f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet25",ModelPartBuilder.create()
            .uv(196,24).cuboid(-1.0f,-1.5f,-2.0f,2,3,4,new Dilation(-0.1700f,-0.4500f,-0.1000f)),ModelTransform.of(6.08f,2.54f,-7.12f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet26",ModelPartBuilder.create()
            .uv(208,24).cuboid(-1.0f,-1.5f,-2.0f,2,3,4,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(-6.08f,3.66f,-5.44f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(208,24).cuboid(-1.0f,-1.5f,-2.0f,2,3,4,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(6.08f,3.66f,-5.44f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet28",ModelPartBuilder.create()
            .uv(196,24).cuboid(-1.0f,-1.5f,-2.0f,2,3,4,new Dilation(0.125f,0.0f,0.0f)),ModelTransform.of(-6.08f,4.78f,-3.76f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet29",ModelPartBuilder.create()
            .uv(196,24).cuboid(-1.0f,-1.5f,-2.0f,2,3,4,new Dilation(-0.1700f,-0.4500f,-0.1000f)),ModelTransform.of(6.08f,4.78f,-3.76f,-0.27925f,0.13963f,0.19199f));
        head.addChild("facet30",ModelPartBuilder.create()
            .uv(220,24).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(-4.29f,0.3f,-2.33f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet31",ModelPartBuilder.create()
            .uv(220,24).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(4.29f,0.3f,-2.33f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(2.99f,-0.97f,-7.585f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(82,24).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(232,24).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(246,24).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2f; socket.yScale=1.15f; socket.zScale=0.65f;
        return model;
    }
}
