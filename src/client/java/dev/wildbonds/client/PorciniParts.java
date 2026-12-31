package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class PorciniParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-6.0f,-2.43f,-11.3f,12,10,19)
            .uv(138,0).cuboid(-5.0f,5.43f,-9.3f,10,3,15)
            .uv(360,29).cuboid(-1.0f,-5.88f,-10.0f,2,3,2)
            .uv(54,29).cuboid(-3.0f,-6.98f,-12.0f,6,2,6)
            .uv(368,29).cuboid(-2.0f,-7.71f,-11.0f,4,1,4)
            .uv(484,29).cuboid(-1.55f,-8.1f,-9.5f,2,1,1)
            .uv(384,29).cuboid(1.5f,-4.25f,4.0f,1,3,2)
            .uv(314,29).cuboid(0.0f,-5.35f,3.0f,4,2,4)
            .uv(456,29).cuboid(1.0f,-6.08f,4.0f,2,1,2)
            .uv(484,29).cuboid(0.45f,-6.47f,4.5f,2,1,1),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(188,0).cuboid(-6.5f,-5.0f,-3.5f,13,10,7),ModelTransform.of(0f,2.25f,-8.07f,0.06981f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(228,0).cuboid(-6.5f,-4.5f,-3.5f,13,9,7),ModelTransform.of(0f,2.38f,4.66f,-0.08727f,0.0f,0.0f));
        root.addChild("armor",ModelPartBuilder.create()
            .uv(106,0).cuboid(-7.59f,-2.09f,-8.8f,2,7,14)
            .uv(106,0).cuboid(5.59f,-2.09f,-8.8f,2,7,14),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(370,0).cuboid(-7.0f,-3.28f,-6.8f,14,2,10,new Dilation(0.03125f,0.0f,0.0f))
            .uv(464,0).cuboid(-4.0f,-3.78f,-5.8f,8,1,8)
            .uv(78,29).cuboid(-3.5f,-4.16f,-5.3f,7,1,7)
            .uv(464,29).cuboid(-1.5f,-5.08f,-6.8f,3,1,2)
            .uv(318,0).cuboid(-7.05f,-2.78f,-5.3f,1,6,7,new Dilation(0.03125f,0.0f,0.0f))
            .uv(318,0).cuboid(6.05f,-2.78f,-5.3f,1,6,7,new Dilation(0.03125f,0.0f,0.0f))
            .uv(442,0).cuboid(-7.4f,-2.78f,-2.8f,1,8,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(442,0).cuboid(6.4f,-2.78f,-2.8f,1,8,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(390,29).cuboid(-7.6f,2.22f,-3.3f,1,2,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(390,29).cuboid(6.6f,2.22f,-3.3f,1,2,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(150,29).cuboid(-7.38f,-2.56f,1.2f,1,6,1)
            .uv(150,29).cuboid(6.38f,-2.56f,1.2f,1,6,1),ModelTransform.NONE);
        saddle.addChild("facet2",ModelPartBuilder.create()
            .uv(398,29).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-3.53f,2.2f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet3",ModelPartBuilder.create()
            .uv(420,29).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-3.63f,-5.8f,0.24435f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(268,0).cuboid(-4.5f,-4.2f,-6.7f,9,9,7)
            .uv(154,29).cuboid(-3.5f,0.64f,-7.97f,7,4,3)
            .uv(174,29).cuboid(-3.0f,0.47f,-9.18f,6,4,3)
            .uv(474,29).cuboid(-1.91f,1.19f,-9.42f,1,2,1)
            .uv(474,29).cuboid(0.91f,1.19f,-9.42f,1,2,1)
            .uv(360,29).cuboid(-2.0f,-5.48f,-4.0f,2,3,2)
            .uv(192,29).cuboid(-3.5f,-6.58f,-5.5f,5,2,5)
            .uv(440,29).cuboid(-2.5f,-7.31f,-4.5f,3,1,3)
            .uv(484,29).cuboid(-2.55f,-7.7f,-3.5f,2,1,1),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet4",ModelPartBuilder.create()
            .uv(330,29).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(-5.33f,-2.34f,-2.84f,-0.12217f,0.0f,-0.99484f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet5",ModelPartBuilder.create()
            .uv(330,29).cuboid(-1.5f,-2.0f,-1.0f,3,4,2),ModelTransform.of(5.33f,-2.34f,-2.84f,-0.12217f,0.0f,0.99484f));
        earR.addChild("facet6",ModelPartBuilder.create()
            .uv(478,29).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(-5.45f,-2.88f,-3.59f,-0.12217f,0.0f,-0.99484f));
        earL.addChild("facet7",ModelPartBuilder.create()
            .uv(478,29).cuboid(-1.0f,-1.0f,-0.5f,2,2,1),ModelTransform.of(5.45f,-2.88f,-3.59f,-0.12217f,0.0f,0.99484f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet8",ModelPartBuilder.create()
            .uv(106,29).cuboid(-1.0f,-3.0f,-1.0f,2,6,2),ModelTransform.of(0f,3.84f,8.19f,0.27925f,0.0f,0.0f));
        tail.addChild("facet9",ModelPartBuilder.create()
            .uv(340,29).cuboid(-1.5f,-1.5f,-1.5f,3,3,3),ModelTransform.of(0f,7.06f,9.19f,0.13963f,0.0f,0.0f));
        root.addChild("front",ModelPartBuilder.create()
            .uv(300,0).cuboid(-2.0f,-0.44f,-2.5f,4,11,5)
            .uv(212,29).cuboid(-2.0f,7.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(228,29).cuboid(-2.0f,10f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(474,29).cuboid(-0.5f,10.08f,-3.18f,1,2,1),ModelTransform.NONE);
        root.addChild("hind",ModelPartBuilder.create()
            .uv(300,0).cuboid(-2.0f,-0.44f,-2.5f,4,11,5)
            .uv(212,29).cuboid(-2.0f,7.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(228,29).cuboid(-2.0f,10f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(474,29).cuboid(-0.5f,10.08f,-3.18f,1,2,1),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(246,29).cuboid(-4.5f,-5.06f,-6.7f,9,2,5,new Dilation(0.03125f,0.0f,0.03125f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(0,29).cuboid(-2.5f,3f,-3.0f,5,3,6),ModelTransform.NONE);
        head.addChild("facet10",ModelPartBuilder.create()
            .uv(274,29).cuboid(-1.5f,-2.0f,-1.5f,3,4,3),ModelTransform.of(-4.1f,3.175f,-8.17f,-0.43948f,0.0f,1.45465f));
        head.addChild("facet11",ModelPartBuilder.create()
            .uv(274,29).cuboid(-1.5f,-2.0f,-1.5f,3,4,3),ModelTransform.of(4.1f,3.175f,-8.17f,-0.43948f,0.0f,-1.45465f));
        head.addChild("facet12",ModelPartBuilder.create()
            .uv(352,29).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(-5.95f,1.68725f,-9.335f,0.26164f,0.0f,-0.20747f));
        head.addChild("facet13",ModelPartBuilder.create()
            .uv(352,29).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(5.95f,1.68725f,-9.335f,0.26164f,0.0f,0.20747f));
        head.addChild("facet14",ModelPartBuilder.create()
            .uv(452,29).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(-5.95f,-1.19275f,-10.055f,0.20625f,0.0f,0.27998f));
        head.addChild("facet15",ModelPartBuilder.create()
            .uv(452,29).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(5.95f,-1.19275f,-10.055f,0.20625f,0.0f,-0.27998f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(62,0).cuboid(-7.0f,-7.0f,-4.0f,14,14,8),ModelTransform.of(0f,2.5f,-9f,-0.08727f,0.0f,0.0f));
        head.addChild("facet17",ModelPartBuilder.create()
            .uv(448,0).cuboid(-1.5f,-2.5f,-2.5f,3,5,5),ModelTransform.of(-4.33f,3.27f,-4.01f,0.15708f,0.0f,-0.24435f));
        head.addChild("facet18",ModelPartBuilder.create()
            .uv(448,0).cuboid(-1.5f,-2.5f,-2.5f,3,5,5),ModelTransform.of(4.33f,3.27f,-4.01f,0.15708f,0.0f,0.24435f));
        body.addChild("facet19",ModelPartBuilder.create()
            .uv(334,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(-5.49f,2.37f,-7.31f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(334,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(5.49f,2.37f,-7.31f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet23",ModelPartBuilder.create()
            .uv(352,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(-5.44f,2.57f,4.28f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet24",ModelPartBuilder.create()
            .uv(352,0).cuboid(-1.5f,-3.5f,-3.0f,3,7,6,new Dilation(-0.1950f,-0.2100f,-0.2700f)),ModelTransform.of(5.44f,2.57f,4.28f,-0.22689f,0.15708f,-0.19199f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(114,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(-0.1700f,-0.6000f,-0.1000f)),ModelTransform.of(-7.08f,1.17f,-7.88f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet28",ModelPartBuilder.create()
            .uv(114,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(-0.1700f,-0.6000f,-0.1000f)),ModelTransform.of(7.08f,1.17f,-7.88f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet29",ModelPartBuilder.create()
            .uv(126,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(-7.08f,2.57f,-5.885f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(126,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(0.0625f,0.0f,0.0f)),ModelTransform.of(7.08f,2.57f,-5.885f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(114,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(0.125f,0.0f,0.0f)),ModelTransform.of(-7.08f,3.97f,-3.89f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(114,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(-0.1700f,-0.6000f,-0.1000f)),ModelTransform.of(7.08f,3.97f,-3.89f,-0.27925f,0.13963f,0.19199f));
        head.addChild("facet33",ModelPartBuilder.create()
            .uv(138,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4),ModelTransform.of(-4.29f,0.95f,-1.87f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet34",ModelPartBuilder.create()
            .uv(138,29).cuboid(-1.0f,-2.0f,-2.0f,2,4,4),ModelTransform.of(4.29f,0.95f,-1.87f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.0f,-0.97f,-6.435f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(36,29).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(286,29).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(300,29).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2f; socket.yScale=1.15f; socket.zScale=0.65f;
        return model;
    }
}
