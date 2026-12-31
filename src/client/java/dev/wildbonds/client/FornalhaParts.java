package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class FornalhaParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-8.0f,-6.82f,-7.5f,16,15,15)
            .uv(62,0).cuboid(-8.5f,-6.65f,-6.5f,17,13,13)
            .uv(140,0).cuboid(-8.0f,-6.06f,-8.46f,16,14,2,new Dilation(0.03125f,0.0f,0.0f))
            .uv(140,30).cuboid(-8.5f,-7.34f,-9.04f,17,3,4,new Dilation(0.03125f,0.0f,0.0f))
            .uv(432,30).cuboid(-7.5f,-5.18f,-9.39f,15,1,1)
            .uv(182,30).cuboid(-1.5f,-4.29f,-9.72f,3,5,2)
            .uv(464,30).cuboid(-7.43f,-3.24f,-8.92f,1,1,1)
            .uv(464,30).cuboid(6.43f,-3.24f,-8.92f,1,1,1)
            .uv(56,30).cuboid(-7.5f,1.19f,-8.9f,15,6,2)
            .uv(244,30).cuboid(-5.12f,1.51f,-9.88f,1,5,1)
            .uv(244,30).cuboid(-2.81f,1.51f,-9.88f,1,5,1)
            .uv(244,30).cuboid(-0.5f,1.51f,-9.88f,1,5,1)
            .uv(244,30).cuboid(1.81f,1.51f,-9.88f,1,5,1)
            .uv(244,30).cuboid(4.12f,1.51f,-9.88f,1,5,1)
            .uv(322,30).cuboid(-7.0f,6.11f,-9.93f,14,2,2)
            .uv(218,0).cuboid(-8.0f,-5.41f,6.03f,16,12,2,new Dilation(0.03125f,0.0f,0.0f))
            .uv(400,0).cuboid(-9.02f,-8.81f,2.97f,4,6,4)
            .uv(248,30).cuboid(-9.02f,-9.38f,2.97f,4,2,4,new Dilation(0.03125f,0.0f,0.03125f))
            .uv(354,30).cuboid(-8.52f,-9.76f,3.47f,3,1,3)
            .uv(400,0).cuboid(5.02f,-8.81f,2.97f,4,6,4)
            .uv(248,30).cuboid(5.02f,-9.38f,2.97f,4,2,4,new Dilation(0.03125f,0.0f,0.03125f))
            .uv(354,30).cuboid(5.52f,-9.76f,3.47f,3,1,3),ModelTransform.NONE);
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        root.addChild("stars",ModelPartBuilder.create()
            .uv(268,30).cuboid(-5.5f,1.93f,-9.39f,11,4,1),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(366,30).cuboid(-6.0f,-1.0f,-1.0f,12,2,2),ModelTransform.of(0f,-1.93f,8.22f,-0.19199f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(366,30).cuboid(-6.0f,-1.0f,-1.0f,12,2,2),ModelTransform.of(0f,1.07f,8.22f,-0.19199f,0.0f,0.0f));
        body.addChild("facet2",ModelPartBuilder.create()
            .uv(366,30).cuboid(-6.0f,-1.0f,-1.0f,12,2,2),ModelTransform.of(0f,4.07f,8.22f,-0.19199f,0.0f,0.0f));
        var fanR=root.addChild("fanR",ModelPartBuilder.create()
            .uv(414,30).cuboid(-15.49f,-6.14f,1.41f,2,1,2)
            .uv(414,30).cuboid(-15.49f,-1.14f,1.41f,2,1,2)
            .uv(414,30).cuboid(-15.49f,3.86f,1.41f,2,1,2),ModelTransform.NONE);
        fanR.addChild("facet3",ModelPartBuilder.create()
            .uv(464,0).cuboid(-0.5f,-3.5f,-1.0f,1,7,2),ModelTransform.of(-10.93f,-4.55f,-1.99f,-0.07796f,0.0f,-1.06522f));
        fanR.addChild("facet4",ModelPartBuilder.create()
            .uv(470,0).cuboid(-0.5f,-3.5f,-1.0f,1,7,2),ModelTransform.of(-11.42f,-4.2f,2.39f,-0.08262f,0.0f,-1.22105f));
        fanR.addChild("facet5",ModelPartBuilder.create()
            .uv(90,30).cuboid(-0.5f,-3.0f,-1.0f,1,6,2),ModelTransform.of(-10.93f,-0.55f,-1.99f,-0.08739f,0.0f,-1.37684f));
        fanR.addChild("facet6",ModelPartBuilder.create()
            .uv(470,0).cuboid(-0.5f,-3.5f,-1.0f,1,7,2),ModelTransform.of(-11.42f,-0.2f,2.39f,-0.08776f,0.0f,-1.51008f));
        fanR.addChild("facet7",ModelPartBuilder.create()
            .uv(90,30).cuboid(-0.5f,-3.0f,-1.0f,1,6,2),ModelTransform.of(-10.93f,3.45f,-1.99f,0.08793f,0.0f,1.41144f));
        fanR.addChild("facet8",ModelPartBuilder.create()
            .uv(470,0).cuboid(-0.5f,-3.5f,-1.0f,1,7,2),ModelTransform.of(-11.42f,3.8f,2.39f,0.08544f,0.0f,1.33226f));
        var fanL=root.addChild("fanL",ModelPartBuilder.create()
            .uv(414,30).cuboid(13.49f,-6.14f,1.41f,2,1,2)
            .uv(414,30).cuboid(13.49f,-1.14f,1.41f,2,1,2)
            .uv(414,30).cuboid(13.49f,3.86f,1.41f,2,1,2),ModelTransform.NONE);
        fanL.addChild("facet9",ModelPartBuilder.create()
            .uv(464,0).cuboid(-0.5f,-3.5f,-1.0f,1,7,2),ModelTransform.of(10.93f,-4.55f,-1.99f,-0.07796f,0.0f,1.06522f));
        fanL.addChild("facet10",ModelPartBuilder.create()
            .uv(470,0).cuboid(-0.5f,-3.5f,-1.0f,1,7,2),ModelTransform.of(11.42f,-4.2f,2.39f,-0.08262f,0.0f,1.22105f));
        fanL.addChild("facet11",ModelPartBuilder.create()
            .uv(90,30).cuboid(-0.5f,-3.0f,-1.0f,1,6,2),ModelTransform.of(10.93f,-0.55f,-1.99f,-0.08739f,0.0f,1.37684f));
        fanL.addChild("facet12",ModelPartBuilder.create()
            .uv(470,0).cuboid(-0.5f,-3.5f,-1.0f,1,7,2),ModelTransform.of(11.42f,-0.2f,2.39f,-0.08776f,0.0f,1.51008f));
        fanL.addChild("facet13",ModelPartBuilder.create()
            .uv(90,30).cuboid(-0.5f,-3.0f,-1.0f,1,6,2),ModelTransform.of(10.93f,3.45f,-1.99f,0.08793f,0.0f,-1.41144f));
        fanL.addChild("facet14",ModelPartBuilder.create()
            .uv(470,0).cuboid(-0.5f,-3.5f,-1.0f,1,7,2),ModelTransform.of(11.42f,3.8f,2.39f,0.08544f,0.0f,-1.33226f));
        var leg=root.addChild("leg",ModelPartBuilder.create()
            .uv(122,0).cuboid(-2.0f,-0.21f,-2.5f,4,15,5)
            .uv(254,0).cuboid(-2.5f,4f,-3.47f,5,8,6,new Dilation(0.0f,0.0f,0.03125f))
            .uv(192,30).cuboid(-3.0f,9.7f,-3.47f,6,1,6,new Dilation(0.0f,0.0f,0.0625f))
            .uv(416,0).cuboid(-3.0f,12.51f,-4.15f,6,3,7)
            .uv(476,0).cuboid(-3.0f,15f,-4.96f,6,1,8,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(302,0).cuboid(-3.0f,4.7f,-3.84f,6,5,7),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(176,0).cuboid(-8.5f,-6.94f,5.09f,17,12,4,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(328,0).cuboid(-9.0f,-8.02f,-6.06f,18,2,10,new Dilation(0.09375f,0.0f,0.0f))
            .uv(0,30).cuboid(-4.0f,-8.52f,-5.06f,8,1,8)
            .uv(96,30).cuboid(-3.5f,-8.9f,-4.56f,7,1,7)
            .uv(422,30).cuboid(-1.5f,-9.82f,-6.06f,3,1,2)
            .uv(384,0).cuboid(-9.05f,-7.52f,-4.56f,1,5,7,new Dilation(0.09375f,0.0f,0.0f))
            .uv(384,0).cuboid(8.05f,-7.52f,-4.56f,1,5,7,new Dilation(0.09375f,0.0f,0.0f))
            .uv(32,30).cuboid(-9.4f,-7.52f,-2.06f,1,7,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(32,30).cuboid(8.4f,-7.52f,-2.06f,1,7,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(292,30).cuboid(-9.6f,-3.52f,-2.56f,1,2,3)
            .uv(292,30).cuboid(8.6f,-3.52f,-2.56f,1,2,3)
            .uv(264,30).cuboid(-9.38f,-7.3f,1.94f,1,5,1)
            .uv(264,30).cuboid(8.38f,-7.3f,1.94f,1,5,1),ModelTransform.NONE);
        saddle.addChild("facet15",ModelPartBuilder.create()
            .uv(300,30).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-8.27f,2.94f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet16",ModelPartBuilder.create()
            .uv(394,30).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-8.37f,-5.06f,0.24435f,0.0f,0.0f));
        body.addChild("facet17",ModelPartBuilder.create()
            .uv(276,0).cuboid(-1.5f,-2.0f,-5.0f,3,4,10,new Dilation(-0.1650f,-0.1400f,-0.6000f)),ModelTransform.of(-7.72f,-3.98f,0.72f,-0.10472f,-0.06981f,0.19199f));
        body.addChild("facet18",ModelPartBuilder.create()
            .uv(276,0).cuboid(-1.5f,-2.0f,-5.0f,3,4,10,new Dilation(-0.1650f,-0.1400f,-0.6000f)),ModelTransform.of(7.72f,-3.98f,0.72f,-0.10472f,0.06981f,-0.19199f));
        body.addChild("facet19",ModelPartBuilder.create()
            .uv(124,30).cuboid(-0.5f,-0.5f,-3.5f,1,1,7),ModelTransform.of(-8.82f,-2.9f,0.81f,-0.10472f,0.0f,0.0f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(124,30).cuboid(-0.5f,-0.5f,-3.5f,1,1,7),ModelTransform.of(8.82f,-2.9f,0.81f,-0.10472f,0.0f,0.0f));
        body.addChild("facet21",ModelPartBuilder.create()
            .uv(276,0).cuboid(-1.5f,-2.0f,-5.0f,3,4,10,new Dilation(-0.1650f,-0.1400f,-0.6000f)),ModelTransform.of(-7.72f,-1.11f,0.72f,-0.10472f,-0.06981f,0.19199f));
        body.addChild("facet22",ModelPartBuilder.create()
            .uv(276,0).cuboid(-1.5f,-2.0f,-5.0f,3,4,10,new Dilation(-0.1650f,-0.1400f,-0.6000f)),ModelTransform.of(7.72f,-1.11f,0.72f,-0.10472f,0.06981f,-0.19199f));
        body.addChild("facet23",ModelPartBuilder.create()
            .uv(124,30).cuboid(-0.5f,-0.5f,-3.5f,1,1,7),ModelTransform.of(-8.82f,-0.03f,0.81f,-0.10472f,0.0f,0.0f));
        body.addChild("facet24",ModelPartBuilder.create()
            .uv(124,30).cuboid(-0.5f,-0.5f,-3.5f,1,1,7),ModelTransform.of(8.82f,-0.03f,0.81f,-0.10472f,0.0f,0.0f));
        body.addChild("facet25",ModelPartBuilder.create()
            .uv(276,0).cuboid(-1.5f,-2.0f,-5.0f,3,4,10,new Dilation(-0.1650f,-0.1400f,-0.6000f)),ModelTransform.of(-7.72f,1.76f,0.72f,-0.10472f,-0.06981f,0.19199f));
        body.addChild("facet26",ModelPartBuilder.create()
            .uv(276,0).cuboid(-1.5f,-2.0f,-5.0f,3,4,10,new Dilation(-0.1650f,-0.1400f,-0.6000f)),ModelTransform.of(7.72f,1.76f,0.72f,-0.10472f,0.06981f,-0.19199f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(124,30).cuboid(-0.5f,-0.5f,-3.5f,1,1,7),ModelTransform.of(-8.82f,2.84f,0.81f,-0.10472f,0.0f,0.0f));
        body.addChild("facet28",ModelPartBuilder.create()
            .uv(124,30).cuboid(-0.5f,-0.5f,-3.5f,1,1,7),ModelTransform.of(8.82f,2.84f,0.81f,-0.10472f,0.0f,0.0f));
        body.addChild("facet29",ModelPartBuilder.create()
            .uv(276,0).cuboid(-1.5f,-2.0f,-5.0f,3,4,10,new Dilation(-0.1650f,-0.1400f,-0.6000f)),ModelTransform.of(-7.72f,4.63f,0.72f,-0.10472f,-0.06981f,0.19199f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(276,0).cuboid(-1.5f,-2.0f,-5.0f,3,4,10,new Dilation(-0.1650f,-0.1400f,-0.6000f)),ModelTransform.of(7.72f,4.63f,0.72f,-0.10472f,0.06981f,-0.19199f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(124,30).cuboid(-0.5f,-0.5f,-3.5f,1,1,7),ModelTransform.of(-8.82f,5.71f,0.81f,-0.10472f,0.0f,0.0f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(124,30).cuboid(-0.5f,-0.5f,-3.5f,1,1,7),ModelTransform.of(8.82f,5.71f,0.81f,-0.10472f,0.0f,0.0f));
        leg.addChild("facet33",ModelPartBuilder.create()
            .uv(442,0).cuboid(-2.5f,-2.0f,-3.0f,5,4,6,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,3.37f,0f,0.12217f,0.0f,0.0f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(4.14f,-2.32f,-8.17f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(38,30).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(216,30).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(230,30).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=3f; socket.yScale=1.15f; socket.zScale=1f;
        return model;
    }
}
