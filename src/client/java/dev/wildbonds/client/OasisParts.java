package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class OasisParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-7.5f,6.1f,1.0f,15,6,20)
            .uv(184,0).cuboid(-10.0f,6.57f,1.5f,20,2,19,new Dilation(0.0f,0.0f,0.03125f))
            .uv(70,0).cuboid(-9.5f,2.96f,1.5f,19,5,19)
            .uv(262,0).cuboid(-7.0f,0.11f,3.0f,14,5,16)
            .uv(66,26).cuboid(-5.0f,0.15f,2.15f,10,3,6)
            .uv(66,26).cuboid(-5.0f,-0.37f,8.0f,10,3,6,new Dilation(0.03125f,0.0f,0.0f))
            .uv(66,26).cuboid(-5.0f,0.15f,13.85f,10,3,6),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(470,0).cuboid(-2.5f,-2.5f,-3.0f,5,5,6),ModelTransform.of(-7.21f,4.64f,5.06f,0.0f,0.0f,-0.45379f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(470,0).cuboid(-2.5f,-2.5f,-3.0f,5,5,6),ModelTransform.of(7.21f,4.64f,5.06f,0.0f,0.0f,0.45379f));
        body.addChild("facet2",ModelPartBuilder.create()
            .uv(470,0).cuboid(-2.5f,-2.5f,-3.0f,5,5,6),ModelTransform.of(-7.21f,4.15f,11.0f,0.0f,0.0f,-0.45379f));
        body.addChild("facet3",ModelPartBuilder.create()
            .uv(470,0).cuboid(-2.5f,-2.5f,-3.0f,5,5,6),ModelTransform.of(7.21f,4.15f,11.0f,0.0f,0.0f,0.45379f));
        body.addChild("facet4",ModelPartBuilder.create()
            .uv(470,0).cuboid(-2.5f,-2.5f,-3.0f,5,5,6),ModelTransform.of(-7.21f,4.64f,16.94f,0.0f,0.0f,-0.45379f));
        body.addChild("facet5",ModelPartBuilder.create()
            .uv(470,0).cuboid(-2.5f,-2.5f,-3.0f,5,5,6),ModelTransform.of(7.21f,4.64f,16.94f,0.0f,0.0f,0.45379f));
        body.addChild("facet6",ModelPartBuilder.create()
            .uv(98,26).cuboid(-2.0f,-1.5f,-3.0f,4,3,6),ModelTransform.of(0f,8.5f,22.68f,-0.20944f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(322,0).cuboid(-4.0f,-3.08f,-7.64f,8,7,8)
            .uv(0,26).cuboid(-3.5f,1.35f,-8.37f,7,3,8)
            .uv(492,26).cuboid(-2.5f,-0.05f,-9.17f,5,2,3)
            .uv(116,37).cuboid(-1.87f,-0.41f,-9.3f,1,1,1)
            .uv(116,37).cuboid(0.87f,-0.41f,-9.3f,1,1,1)
            .uv(118,26).cuboid(-3.0f,-4f,-7.0f,6,3,6),ModelTransform.NONE);
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        var front=root.addChild("front",ModelPartBuilder.create(),ModelTransform.NONE);
        front.addChild("facet7",ModelPartBuilder.create()
            .uv(142,26).cuboid(-6.5f,-1.5f,-3.0f,13,3,6),ModelTransform.of(6f,1.19f,0f,0.0f,-0.15708f,0.0f));
        front.addChild("facet8",ModelPartBuilder.create()
            .uv(372,26).cuboid(-3.0f,-1.0f,-2.5f,6,2,5),ModelTransform.of(12f,1.2f,1.48f,0.0f,-0.40143f,0.0f));
        front.addChild("facet9",ModelPartBuilder.create()
            .uv(94,37).cuboid(-2.0f,-0.5f,-1.0f,4,1,2),ModelTransform.of(9.4f,0.0f,-1.52f,0.0f,-0.24435f,0.0f));
        var hind=root.addChild("hind",ModelPartBuilder.create(),ModelTransform.NONE);
        hind.addChild("facet10",ModelPartBuilder.create()
            .uv(36,26).cuboid(-2.12f,-1.0f,-4.0f,7,2,8,new Dilation(-.43f,0f,0f)),ModelTransform.of(1.13f,0.65f,3.23f,0.0f,-0.13963f,0.0f));
        hind.addChild("facet11",ModelPartBuilder.create()
            .uv(472,26).cuboid(-2.1f,-1.0f,-2.0f,6,2,4,new Dilation(-.28f,0f,0f)),ModelTransform.of(1.85f,0.77f,6.39f,0.0f,-0.19199f,0.0f));
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(180,26).cuboid(-4.5f,-3.69f,-7.2f,9,2,7),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(146,0).cuboid(-10.36f,1.45f,2.5f,2,6,17)
            .uv(146,0).cuboid(8.36f,1.45f,2.5f,2,6,17),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(394,26).cuboid(-1.2f,-0.96f,-2.24f,6,2,5),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(408,0).cuboid(-10.5f,-1.31f,5.27f,21,2,10)
            .uv(212,26).cuboid(-4.0f,-1.81f,6.27f,8,1,8)
            .uv(280,26).cuboid(-3.5f,-2.19f,6.77f,7,1,7)
            .uv(106,37).cuboid(-1.5f,-3.11f,5.27f,3,1,2)
            .uv(354,0).cuboid(-10.55f,-0.81f,6.77f,1,7,7)
            .uv(354,0).cuboid(9.55f,-0.81f,6.77f,1,7,7)
            .uv(30,26).cuboid(-10.9f,-0.81f,9.27f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(30,26).cuboid(9.9f,-0.81f,9.27f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(0,37).cuboid(-11.1f,5.19f,8.77f,1,2,3)
            .uv(0,37).cuboid(10.1f,5.19f,8.77f,1,2,3)
            .uv(308,26).cuboid(-10.88f,-0.59f,13.27f,1,7,1)
            .uv(308,26).cuboid(9.88f,-0.59f,13.27f,1,7,1),ModelTransform.NONE);
        saddle.addChild("facet12",ModelPartBuilder.create()
            .uv(8,37).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-1.56f,14.27f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet13",ModelPartBuilder.create()
            .uv(74,37).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-1.66f,6.27f,0.24435f,0.0f,0.0f));
        body.addChild("facet14",ModelPartBuilder.create()
            .uv(370,0).cuboid(-6.0f,-3.0f,-3.5f,12,6,7),ModelTransform.of(0f,0.83f,4.19f,-0.10472f,0.0f,0.0f));
        body.addChild("facet15",ModelPartBuilder.create()
            .uv(312,26).cuboid(-5.0f,-1.5f,-2.5f,10,3,5,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-1.47f,4.55f,-0.13963f,0.0f,0.0f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(30,37).cuboid(-3.0f,-1.0f,-1.5f,6,2,3),ModelTransform.of(0f,-2.78f,5.29f,-0.22689f,0.0f,0.0f));
        body.addChild("facet17",ModelPartBuilder.create()
            .uv(370,0).cuboid(-6.0f,-3.0f,-3.5f,12,6,7),ModelTransform.of(0f,0.83f,17.42f,-0.10472f,0.0f,0.0f));
        body.addChild("facet18",ModelPartBuilder.create()
            .uv(312,26).cuboid(-5.0f,-1.5f,-2.5f,10,3,5,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-1.47f,17.78f,-0.13963f,0.0f,0.0f));
        body.addChild("facet19",ModelPartBuilder.create()
            .uv(30,37).cuboid(-3.0f,-1.0f,-1.5f,6,2,3),ModelTransform.of(0f,-2.78f,18.52f,-0.22689f,0.0f,0.0f));
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet20",ModelPartBuilder.create()
            .uv(48,37).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(-4.21f,-1.75f,-2.1f,-0.12217f,0.0f,-0.80285f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet21",ModelPartBuilder.create()
            .uv(48,37).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(4.21f,-1.75f,-2.1f,-0.12217f,0.0f,0.80285f));
        earR.addChild("facet22",ModelPartBuilder.create()
            .uv(120,37).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(-4.33f,-2.29f,-2.85f,-0.12217f,0.0f,-0.80285f));
        earL.addChild("facet23",ModelPartBuilder.create()
            .uv(120,37).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(4.33f,-2.29f,-2.85f,-0.12217f,0.0f,0.80285f));
        front.addChild("facet24",ModelPartBuilder.create()
            .uv(342,26).cuboid(-4.5f,-1.0f,-3.0f,9,2,6),ModelTransform.of(10.71f,1.47f,2f,0.0f,-0.40143f,0.0f));
        body.addChild("facet25",ModelPartBuilder.create()
            .uv(244,26).cuboid(-2.0f,-2.0f,-2.5f,4,4,5,new Dilation(-0.2200f,-0.1400f,-0.3000f)),ModelTransform.of(-8.16f,4.83f,4.37f,-0.10472f,0.20944f,-0.41888f));
        body.addChild("facet26",ModelPartBuilder.create()
            .uv(244,26).cuboid(-2.0f,-2.0f,-2.5f,4,4,5,new Dilation(-0.2200f,-0.1400f,-0.3000f)),ModelTransform.of(8.16f,4.83f,4.37f,-0.10472f,-0.20944f,0.41888f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(416,26).cuboid(-1.5f,-1.0f,-2.5f,3,2,5,new Dilation(-0.1650f,-0.0700f,-0.3000f)),ModelTransform.of(-8.38f,6.07f,4.44f,0.0f,0.20944f,-0.19199f));
        body.addChild("facet28",ModelPartBuilder.create()
            .uv(416,26).cuboid(-1.5f,-1.0f,-2.5f,3,2,5,new Dilation(-0.1650f,-0.0700f,-0.3000f)),ModelTransform.of(8.38f,6.07f,4.44f,0.0f,-0.20944f,0.19199f));
        body.addChild("facet29",ModelPartBuilder.create()
            .uv(244,26).cuboid(-2.0f,-2.0f,-2.5f,4,4,5,new Dilation(-0.2200f,-0.1400f,-0.3000f)),ModelTransform.of(-8.82f,4.39f,8.82f,-0.10472f,0.06981f,-0.41888f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(244,26).cuboid(-2.0f,-2.0f,-2.5f,4,4,5,new Dilation(-0.2200f,-0.1400f,-0.3000f)),ModelTransform.of(8.82f,4.39f,8.82f,-0.10472f,-0.06981f,0.41888f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(416,26).cuboid(-1.5f,-1.0f,-2.5f,3,2,5,new Dilation(-0.1650f,-0.0700f,-0.3000f)),ModelTransform.of(-9.0f,6.07f,8.89f,0.0f,0.06981f,-0.19199f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(416,26).cuboid(-1.5f,-1.0f,-2.5f,3,2,5,new Dilation(-0.1650f,-0.0700f,-0.3000f)),ModelTransform.of(9.0f,6.07f,8.89f,0.0f,-0.06981f,0.19199f));
        body.addChild("facet33",ModelPartBuilder.create()
            .uv(244,26).cuboid(-2.0f,-2.0f,-2.5f,4,4,5,new Dilation(-0.2200f,-0.1400f,-0.3000f)),ModelTransform.of(-8.82f,4.39f,13.27f,-0.10472f,-0.06981f,-0.41888f));
        body.addChild("facet34",ModelPartBuilder.create()
            .uv(244,26).cuboid(-2.0f,-2.0f,-2.5f,4,4,5,new Dilation(-0.2200f,-0.1400f,-0.3000f)),ModelTransform.of(8.82f,4.39f,13.27f,-0.10472f,0.06981f,0.41888f));
        body.addChild("facet35",ModelPartBuilder.create()
            .uv(416,26).cuboid(-1.5f,-1.0f,-2.5f,3,2,5,new Dilation(0.0f,0.03125f,0.0f)),ModelTransform.of(-9.0f,6.07f,13.34f,0.0f,-0.06981f,-0.19199f));
        body.addChild("facet36",ModelPartBuilder.create()
            .uv(416,26).cuboid(-1.5f,-1.0f,-2.5f,3,2,5,new Dilation(0.0f,0.03125f,0.0f)),ModelTransform.of(9.0f,6.07f,13.34f,0.0f,0.06981f,0.19199f));
        body.addChild("facet37",ModelPartBuilder.create()
            .uv(244,26).cuboid(-2.0f,-2.0f,-2.5f,4,4,5,new Dilation(-0.2200f,-0.1400f,-0.3000f)),ModelTransform.of(-8.16f,4.83f,17.72f,-0.10472f,-0.20944f,-0.41888f));
        body.addChild("facet38",ModelPartBuilder.create()
            .uv(244,26).cuboid(-2.0f,-2.0f,-2.5f,4,4,5,new Dilation(-0.2200f,-0.1400f,-0.3000f)),ModelTransform.of(8.16f,4.83f,17.72f,-0.10472f,0.20944f,0.41888f));
        body.addChild("facet39",ModelPartBuilder.create()
            .uv(416,26).cuboid(-1.5f,-1.0f,-2.5f,3,2,5,new Dilation(-0.1650f,-0.0700f,-0.3000f)),ModelTransform.of(-8.38f,6.07f,17.79f,0.0f,-0.20944f,-0.19199f));
        body.addChild("facet40",ModelPartBuilder.create()
            .uv(416,26).cuboid(-1.5f,-1.0f,-2.5f,3,2,5,new Dilation(-0.1650f,-0.0700f,-0.3000f)),ModelTransform.of(8.38f,6.07f,17.79f,0.0f,0.20944f,0.19199f));
        front.addChild("facet41",ModelPartBuilder.create()
            .uv(56,37).cuboid(-3.0f,-1.0f,-1.5f,6,2,3),ModelTransform.of(3.58f,-0.48f,-2.34f,0.06981f,-0.20944f,0.10472f));
        head.addChild("facet42",ModelPartBuilder.create()
            .uv(432,26).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(-3.67f,1.15f,-1.72f,0.17453f,-0.20944f,0.24435f));
        head.addChild("facet43",ModelPartBuilder.create()
            .uv(432,26).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(3.67f,1.15f,-1.72f,0.17453f,0.20944f,-0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(2.81f,-0.99f,-7.375f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(262,26).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(444,26).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(458,26).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=1.72f; socket.yScale=1.56f; socket.zScale=0.65f;
        return model;
    }
}
