package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class JavardoParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-12.5f,-10f,-16.5f,25,23,35)
            .uv(364,0).cuboid(-13.0f,-10f,-20.38f,26,24,13,new Dilation(0.0f,0.03125f,0.0f))
            .uv(68,58).cuboid(-13.0f,-7.8f,8.0f,26,20,12)
            .uv(120,0).cuboid(-13.5f,-13f,-19.5f,27,8,39)
            .uv(252,0).cuboid(-11.5f,-15.7f,-16.1f,23,6,33)
            .uv(288,58).cuboid(-13.0f,-15.74f,4.25f,26,10,15,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(0,58).cuboid(-10.0f,-10f,-12.0f,20,19,14)
            .uv(370,58).cuboid(-10.5f,-6f,-13.0f,21,13,8),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet0",ModelPartBuilder.create()
            .uv(0,111).cuboid(-3.5f,-3.5f,-2.0f,7,7,4),ModelTransform.of(-9.55f,-9.96f,-4.4f,0.0f,0.0f,-0.55851f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet1",ModelPartBuilder.create()
            .uv(0,111).cuboid(-3.5f,-3.5f,-2.0f,7,7,4),ModelTransform.of(9.55f,-9.96f,-4.4f,0.0f,0.0f,0.55851f));
        earR.addChild("facet2",ModelPartBuilder.create()
            .uv(290,111).cuboid(-2.0f,-2.0f,-0.5f,4,4,1),ModelTransform.of(-10.32f,-10.5f,-6.19f,0.0f,0.0f,-0.55851f));
        earL.addChild("facet3",ModelPartBuilder.create()
            .uv(290,111).cuboid(-2.0f,-2.0f,-0.5f,4,4,1),ModelTransform.of(10.32f,-10.5f,-6.19f,0.0f,0.0f,0.55851f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        head.addChild("facet4",ModelPartBuilder.create()
            .uv(358,111).cuboid(-2.5f,-1.0f,-1.0f,5,2,2),ModelTransform.of(-7.55f,-6.32f,-12.55f,0.0f,0.0f,0.22689f));
        head.addChild("facet5",ModelPartBuilder.create()
            .uv(358,111).cuboid(-2.5f,-1.0f,-1.0f,5,2,2),ModelTransform.of(7.55f,-6.32f,-12.55f,0.0f,0.0f,-0.22689f));
        var beak=root.addChild("beak",ModelPartBuilder.create()
            .uv(428,58).cuboid(-6.5f,-6.35f,-8.38f,13,11,10)
            .uv(314,91).cuboid(-6.0f,-5.77f,-10.41f,12,8,5)
            .uv(372,111).cuboid(-3.72f,-4.74f,-10.74f,2,3,1)
            .uv(372,111).cuboid(1.72f,-4.74f,-10.74f,2,3,1)
            .uv(300,111).cuboid(-5.0f,2f,-9.0f,10,1,4)
            .uv(98,91).cuboid(-8.0f,1.63f,-12.22f,16,6,11),ModelTransform.NONE);
        var nose=root.addChild("nose",ModelPartBuilder.create()
            .uv(22,111).cuboid(-4.5f,-2.42f,-7.94f,9,3,8,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        nose.addChild("facet6",ModelPartBuilder.create()
            .uv(394,91).cuboid(-4.5f,-1.5f,-4.5f,9,3,9),ModelTransform.of(0f,-0.08f,-4.32f,-0.06981f,0.0f,0.0f));
        root.addChild("leg",ModelPartBuilder.create()
            .uv(40,91).cuboid(-4.0f,-2f,-4.5f,8,10,9,new Dilation(0f,0f,-1.008f))
            .uv(252,91).cuboid(-4.5f,5f,-5.3f,9,4,10,new Dilation(0f,0f,-1.12f)),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(442,0).cuboid(-15.5f,-2f,-14.0f,3,9,28)
            .uv(442,0).cuboid(12.5f,-2f,-14.0f,3,9,28),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(94,111).cuboid(-8.5f,-10.6f,-13.6f,17,3,6),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(348,91).cuboid(-5.0f,1.5f,-5.0f,10,3,10),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(430,91).cuboid(-14.0f,-16.5f,-7.88f,28,2,10)
            .uv(140,111).cuboid(-4.0f,-17f,-6.88f,8,1,8)
            .uv(202,111).cuboid(-3.5f,-17.38f,-6.38f,7,1,7)
            .uv(398,111).cuboid(-1.5f,-18.3f,-7.88f,3,1,2)
            .uv(152,91).cuboid(-14.05f,-16f,-6.38f,1,9,7)
            .uv(152,91).cuboid(13.05f,-16f,-6.38f,1,9,7)
            .uv(388,91).cuboid(-14.4f,-16f,-3.88f,1,11,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(388,91).cuboid(13.4f,-16f,-3.88f,1,11,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(328,111).cuboid(-14.6f,-8f,-4.38f,1,2,3)
            .uv(328,111).cuboid(13.6f,-8f,-4.38f,1,2,3)
            .uv(74,111).cuboid(-14.38f,-15.78f,0.12f,1,9,1)
            .uv(74,111).cuboid(13.38f,-15.78f,0.12f,1,9,1),ModelTransform.NONE);
        saddle.addChild("facet7",ModelPartBuilder.create()
            .uv(336,111).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-16.75f,1.12f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet8",ModelPartBuilder.create()
            .uv(378,111).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-16.85f,-6.88f,0.24435f,0.0f,0.0f));
        head.addChild("facet9",ModelPartBuilder.create()
            .uv(0,91).cuboid(-3.5f,-3.5f,-6.5f,7,7,13),ModelTransform.of(0f,-11.8f,-5.1f,-0.17453f,0.0f,0.0f));
        body.addChild("facet10",ModelPartBuilder.create()
            .uv(144,58).cuboid(-13.5f,-7.5f,-6.5f,27,15,13,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-8.83f,-14f,0.10472f,0.0f,0.0f));
        body.addChild("facet11",ModelPartBuilder.create()
            .uv(56,111).cuboid(-2.5f,-3.5f,-2.0f,5,7,4),ModelTransform.of(0f,-15.79f,5.5f,-0.33161f,0.0f,0.0f));
        body.addChild("facet12",ModelPartBuilder.create()
            .uv(56,111).cuboid(-2.5f,-3.5f,-2.0f,5,7,4),ModelTransform.of(0f,-15.21f,9.89f,-0.33161f,0.0f,0.0f));
        body.addChild("facet13",ModelPartBuilder.create()
            .uv(56,111).cuboid(-2.5f,-3.5f,-2.0f,5,7,4),ModelTransform.of(0f,-14.63f,14.28f,-0.33161f,0.0f,0.0f));
        beak.addChild("facet14",ModelPartBuilder.create()
            .uv(78,111).cuboid(-2.0f,-3.0f,-2.0f,4,6,4),ModelTransform.of(-6.0f,2.5f,-7.0f,-0.77024f,0.0f,1.32582f));
        beak.addChild("facet15",ModelPartBuilder.create()
            .uv(78,111).cuboid(-2.0f,-3.0f,-2.0f,4,6,4),ModelTransform.of(6.0f,2.5f,-7.0f,-0.77024f,0.0f,-1.32582f));
        beak.addChild("facet16",ModelPartBuilder.create()
            .uv(172,111).cuboid(-1.5f,-3.0f,-1.5f,3,6,3),ModelTransform.of(-9.0f,0.5f,-10.5f,0.50827f,0.0f,-0.38051f));
        beak.addChild("facet17",ModelPartBuilder.create()
            .uv(172,111).cuboid(-1.5f,-3.0f,-1.5f,3,6,3),ModelTransform.of(9.0f,0.5f,-10.5f,0.50827f,0.0f,0.38051f));
        beak.addChild("facet18",ModelPartBuilder.create()
            .uv(230,111).cuboid(-1.0f,-2.5f,-1.0f,2,5,2),ModelTransform.of(-10.5f,-4.5f,-12.5f,0.19366f,0.0f,-0.1974f));
        beak.addChild("facet19",ModelPartBuilder.create()
            .uv(230,111).cuboid(-1.0f,-2.5f,-1.0f,2,5,2),ModelTransform.of(10.5f,-4.5f,-12.5f,0.19366f,0.0f,0.1974f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(256,58).cuboid(-2.5f,-8.0f,-5.5f,5,16,11,new Dilation(-0.3250f,-0.4800f,-0.4950f)),ModelTransform.of(-11.99f,0.99f,-9.15f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet21",ModelPartBuilder.create()
            .uv(256,58).cuboid(-2.5f,-8.0f,-5.5f,5,16,11,new Dilation(-0.3250f,-0.4800f,-0.4950f)),ModelTransform.of(11.99f,0.99f,-9.15f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet24",ModelPartBuilder.create()
            .uv(224,58).cuboid(-2.5f,-8.5f,-5.5f,5,17,11,new Dilation(-0.3250f,-0.5100f,-0.4950f)),ModelTransform.of(-11.94f,1.95f,12.2f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet25",ModelPartBuilder.create()
            .uv(224,58).cuboid(-2.5f,-8.5f,-5.5f,5,17,11,new Dilation(-0.3250f,-0.5100f,-0.4950f)),ModelTransform.of(11.94f,1.95f,12.2f,-0.22689f,0.15708f,-0.19199f));
        body.addChild("facet26",ModelPartBuilder.create()
            .uv(290,91).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(-12.69f,-6.81f,-10.5f,-0.36652f,-0.22689f,-0.33161f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(290,91).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(12.69f,-6.81f,-10.5f,-0.36652f,0.22689f,0.33161f));
        body.addChild("facet28",ModelPartBuilder.create()
            .uv(238,111).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(-13.88f,-4.36f,-9.7f,-0.41888f,-0.15708f,-0.29671f));
        body.addChild("facet29",ModelPartBuilder.create()
            .uv(238,111).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(13.88f,-4.36f,-9.7f,-0.41888f,0.15708f,0.29671f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(290,91).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(-12.69f,-5.25f,-3.69f,-0.36652f,-0.22689f,-0.33161f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(290,91).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(12.69f,-5.25f,-3.69f,-0.36652f,0.22689f,0.33161f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(250,111).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(-13.88f,-2.8f,-2.89f,-0.41888f,-0.15708f,-0.29671f));
        body.addChild("facet33",ModelPartBuilder.create()
            .uv(250,111).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(13.88f,-2.8f,-2.89f,-0.41888f,0.15708f,0.29671f));
        body.addChild("facet34",ModelPartBuilder.create()
            .uv(290,91).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(-12.69f,-6.81f,3.12f,-0.36652f,-0.22689f,-0.33161f));
        body.addChild("facet35",ModelPartBuilder.create()
            .uv(290,91).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(12.69f,-6.81f,3.12f,-0.36652f,0.22689f,0.33161f));
        body.addChild("facet36",ModelPartBuilder.create()
            .uv(238,111).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(-13.88f,-4.36f,3.92f,-0.41888f,-0.15708f,-0.29671f));
        body.addChild("facet37",ModelPartBuilder.create()
            .uv(238,111).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(13.88f,-4.36f,3.92f,-0.41888f,0.15708f,0.29671f));
        body.addChild("facet38",ModelPartBuilder.create()
            .uv(290,91).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(-12.69f,-5.25f,9.93f,-0.36652f,-0.22689f,-0.33161f));
        body.addChild("facet39",ModelPartBuilder.create()
            .uv(290,91).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(12.69f,-5.25f,9.93f,-0.36652f,0.22689f,0.33161f));
        body.addChild("facet40",ModelPartBuilder.create()
            .uv(250,111).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(-13.88f,-2.8f,10.73f,-0.41888f,-0.15708f,-0.29671f));
        body.addChild("facet41",ModelPartBuilder.create()
            .uv(250,111).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(13.88f,-2.8f,10.73f,-0.41888f,0.15708f,0.29671f));
        body.addChild("facet42",ModelPartBuilder.create()
            .uv(168,91).cuboid(-1.0f,-4.0f,-4.0f,2,8,8,new Dilation(-0.1700f,-1.2000f,-0.2000f)),ModelTransform.of(-14.3f,-2.32f,-10.2f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet43",ModelPartBuilder.create()
            .uv(168,91).cuboid(-1.0f,-4.0f,-4.0f,2,8,8,new Dilation(-0.1700f,-1.2000f,-0.2000f)),ModelTransform.of(14.3f,-2.32f,-10.2f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet44",ModelPartBuilder.create()
            .uv(188,91).cuboid(-1.0f,-4.0f,-4.0f,2,8,8,new Dilation(-0.1700f,-1.2000f,-0.2000f)),ModelTransform.of(-14.3f,0.9f,-6.525f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet45",ModelPartBuilder.create()
            .uv(188,91).cuboid(-1.0f,-4.0f,-4.0f,2,8,8,new Dilation(-0.1700f,-1.2000f,-0.2000f)),ModelTransform.of(14.3f,0.9f,-6.525f,-0.27925f,0.13963f,0.19199f));
        body.addChild("facet46",ModelPartBuilder.create()
            .uv(168,91).cuboid(-1.0f,-4.0f,-4.0f,2,8,8,new Dilation(-0.1700f,-1.2000f,-0.2000f)),ModelTransform.of(-14.3f,4.12f,-2.85f,-0.27925f,-0.13963f,-0.19199f));
        body.addChild("facet47",ModelPartBuilder.create()
            .uv(168,91).cuboid(-1.0f,-4.0f,-4.0f,2,8,8,new Dilation(-0.1700f,-1.2000f,-0.2000f)),ModelTransform.of(14.3f,4.12f,-2.85f,-0.27925f,0.13963f,0.19199f));
        head.addChild("facet48",ModelPartBuilder.create()
            .uv(208,91).cuboid(-1.5f,-4.0f,-4.0f,3,8,8),ModelTransform.of(-9.79f,0.65f,-2.34f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet49",ModelPartBuilder.create()
            .uv(208,91).cuboid(-1.5f,-4.0f,-4.0f,3,8,8),ModelTransform.of(9.79f,0.65f,-2.34f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(8.63f,-3.16f,-12.68f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(184,111).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(262,111).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(276,111).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2.92f; socket.yScale=1.92f; socket.zScale=1f;
        return model;
    }
}
