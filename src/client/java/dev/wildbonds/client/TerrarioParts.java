package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class TerrarioParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-12.5f,-10f,-16.5f,25,23,35)
            .uv(248,58).cuboid(-13.0f,-10f,-20.38f,26,24,13,new Dilation(0.0f,0.03125f,0.0f))
            .uv(0,99).cuboid(-13.0f,-7.8f,8.0f,26,20,12)
            .uv(120,0).cuboid(-13.5f,-13f,-19.5f,27,8,39)
            .uv(136,58).cuboid(-11.5f,-15.7f,-16.1f,23,6,33)
            .uv(252,0).cuboid(-15.5f,-12.88f,-19.24f,31,2,39)
            .uv(0,58).cuboid(-15.0f,-14.28f,-18.74f,30,3,38)
            .uv(0,131).cuboid(-7.5f,-15.7f,-17.87f,15,3,12,new Dilation(0.0f,0.03125f,0.0f))
            .uv(0,131).cuboid(-7.5f,-16.26f,-5.74f,15,3,12)
            .uv(0,131).cuboid(-7.5f,-15.7f,6.39f,15,3,12,new Dilation(0.0f,0.03125f,0.0f)),ModelTransform.NONE);
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(388,58).cuboid(-10.0f,-10f,-12.0f,20,19,14)
            .uv(140,99).cuboid(-10.5f,-6f,-13.0f,21,13,8)
            .uv(278,99).cuboid(-11.0f,-9.6f,-7.0f,6,8,10)
            .uv(278,99).cuboid(5.0f,-9.6f,-7.0f,6,8,10)
            .uv(334,99).cuboid(-7.5f,-11.55f,-10.4f,15,4,12),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet0",ModelPartBuilder.create()
            .uv(352,131).cuboid(-3.5f,-3.5f,-2.0f,7,7,4),ModelTransform.of(-9.55f,-9.96f,-4.4f,0.0f,0.0f,-0.55851f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet1",ModelPartBuilder.create()
            .uv(352,131).cuboid(-3.5f,-3.5f,-2.0f,7,7,4),ModelTransform.of(9.55f,-9.96f,-4.4f,0.0f,0.0f,0.55851f));
        earR.addChild("facet2",ModelPartBuilder.create()
            .uv(62,146).cuboid(-2.0f,-2.0f,-0.5f,4,4,1),ModelTransform.of(-10.32f,-10.5f,-6.19f,0.0f,0.0f,-0.55851f));
        earL.addChild("facet3",ModelPartBuilder.create()
            .uv(62,146).cuboid(-2.0f,-2.0f,-0.5f,4,4,1),ModelTransform.of(10.32f,-10.5f,-6.19f,0.0f,0.0f,0.55851f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        head.addChild("facet4",ModelPartBuilder.create()
            .uv(136,146).cuboid(-2.5f,-1.0f,-1.0f,5,2,2),ModelTransform.of(-7.55f,-6.32f,-12.55f,0.0f,0.0f,0.22689f));
        head.addChild("facet5",ModelPartBuilder.create()
            .uv(136,146).cuboid(-2.5f,-1.0f,-1.0f,5,2,2),ModelTransform.of(7.55f,-6.32f,-12.55f,0.0f,0.0f,-0.22689f));
        root.addChild("beak",ModelPartBuilder.create()
            .uv(198,99).cuboid(-6.5f,-6.35f,-8.38f,13,11,10)
            .uv(160,131).cuboid(-6.0f,-5.77f,-10.41f,12,8,5)
            .uv(150,146).cuboid(-3.72f,-4.74f,-10.74f,2,3,1)
            .uv(150,146).cuboid(1.72f,-4.74f,-10.74f,2,3,1)
            .uv(72,146).cuboid(-5.0f,2f,-9.0f,10,1,4),ModelTransform.NONE);
        var nose=root.addChild("nose",ModelPartBuilder.create(),ModelTransform.NONE);
        nose.addChild("facet6",ModelPartBuilder.create()
            .uv(240,131).cuboid(-4.5f,-1.5f,-4.5f,9,3,9),ModelTransform.of(0f,-0.08f,-4.32f,-0.06981f,0.0f,0.0f));
        root.addChild("leg",ModelPartBuilder.create()
            .uv(244,99).cuboid(-4.0f,-2f,-4.5f,8,10,9,new Dilation(0f,0f,-1.008f))
            .uv(98,131).cuboid(-4.5f,5f,-5.3f,9,4,10,new Dilation(0.03125f,0.0f,-1.12f))
            .uv(388,99).cuboid(-4.5f,-0.35f,-5.0f,9,6,10,new Dilation(0f,0f,-1.12f)),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(326,58).cuboid(-15.5f,-2f,-14.0f,3,9,28)
            .uv(326,58).cuboid(12.5f,-2f,-14.0f,3,9,28),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(378,131).cuboid(-8.5f,-10.6f,-13.6f,17,3,6),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(194,131).cuboid(-5.0f,1.5f,-5.0f,10,3,10,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(276,131).cuboid(-14.0f,-16.5f,-7.88f,28,2,10)
            .uv(424,131).cuboid(-4.0f,-17f,-6.88f,8,1,8)
            .uv(474,131).cuboid(-3.5f,-17.38f,-6.38f,7,1,7)
            .uv(202,146).cuboid(-1.5f,-18.3f,-7.88f,3,1,2)
            .uv(426,99).cuboid(-14.05f,-16f,-6.38f,1,9,7)
            .uv(426,99).cuboid(13.05f,-16f,-6.38f,1,9,7)
            .uv(234,131).cuboid(-14.4f,-16f,-3.88f,1,11,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(234,131).cuboid(13.4f,-16f,-3.88f,1,11,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(100,146).cuboid(-14.6f,-8f,-4.38f,1,2,3)
            .uv(100,146).cuboid(13.6f,-8f,-4.38f,1,2,3)
            .uv(374,131).cuboid(-14.38f,-15.78f,0.12f,1,9,1)
            .uv(374,131).cuboid(13.38f,-15.78f,0.12f,1,9,1),ModelTransform.NONE);
        saddle.addChild("facet7",ModelPartBuilder.create()
            .uv(108,146).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-16.75f,1.12f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet8",ModelPartBuilder.create()
            .uv(156,146).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-16.85f,-6.88f,0.24435f,0.0f,0.0f));
        body.addChild("facet9",ModelPartBuilder.create()
            .uv(54,131).cuboid(-5.0f,-1.5f,-6.0f,10,3,12,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(-9.92f,-13.06f,-11.84f,0.0f,0.0f,-0.38397f));
        body.addChild("facet10",ModelPartBuilder.create()
            .uv(54,131).cuboid(-5.0f,-1.5f,-6.0f,10,3,12,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(9.92f,-13.06f,-11.84f,0.0f,0.0f,0.38397f));
        body.addChild("facet11",ModelPartBuilder.create()
            .uv(54,131).cuboid(-5.0f,-1.5f,-6.0f,10,3,12,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.of(-9.92f,-13.55f,0.26f,0.0f,0.0f,-0.38397f));
        body.addChild("facet12",ModelPartBuilder.create()
            .uv(54,131).cuboid(-5.0f,-1.5f,-6.0f,10,3,12,new Dilation(0.0f,0.0f,0.03125f)),ModelTransform.of(9.92f,-13.55f,0.26f,0.0f,0.0f,0.38397f));
        body.addChild("facet13",ModelPartBuilder.create()
            .uv(54,131).cuboid(-5.0f,-1.5f,-6.0f,10,3,12,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(-9.92f,-13.06f,12.36f,0.0f,0.0f,-0.38397f));
        body.addChild("facet14",ModelPartBuilder.create()
            .uv(54,131).cuboid(-5.0f,-1.5f,-6.0f,10,3,12,new Dilation(0.0f,0.0f,0.0625f)),ModelTransform.of(9.92f,-13.06f,12.36f,0.0f,0.0f,0.38397f));
        var plume=root.addChild("plume",ModelPartBuilder.create()
            .uv(176,146).cuboid(-1.5f,-17.97f,10.5f,1,3,1)
            .uv(212,146).cuboid(-2.5f,-18.17f,10.5f,3,1,1,new Dilation(0.0f,0.0f,0.03125f))
            .uv(180,146).cuboid(-1.5f,-18.22f,9.5f,1,1,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(220,146).cuboid(-1.5f,-18.62f,10.5f,1,1,1,new Dilation(0.0625f,0.0f,0.0625f))
            .uv(176,146).cuboid(7.5f,-17f,-12.5f,1,3,1)
            .uv(224,146).cuboid(6.5f,-17.2f,-12.5f,3,1,1,new Dilation(0.0f,0.0f,0.03125f))
            .uv(188,146).cuboid(7.5f,-17.25f,-13.5f,1,1,3,new Dilation(0.03125f,0.0f,0.0f))
            .uv(220,146).cuboid(7.5f,-17.65f,-12.5f,1,1,1,new Dilation(0.0625f,0.0f,0.0625f)),ModelTransform.NONE);
        plume.addChild("facet15",ModelPartBuilder.create()
            .uv(502,131).cuboid(-0.5f,-3.5f,-0.5f,1,7,1),ModelTransform.of(-8.1f,-18.0f,9.5f,-0.15522f,0.0f,-0.35144f));
        plume.addChild("facet16",ModelPartBuilder.create()
            .uv(52,146).cuboid(-0.5f,-2.0f,-1.0f,1,4,2),ModelTransform.of(-9.028f,-17.04f,9.47f,-0.14142f,0.0f,-1.19029f));
        plume.addChild("facet17",ModelPartBuilder.create()
            .uv(52,146).cuboid(-0.5f,-2.0f,-1.0f,1,4,2),ModelTransform.of(-6.028f,-17.04f,9.47f,-0.14142f,0.0f,1.19029f));
        plume.addChild("facet18",ModelPartBuilder.create()
            .uv(130,146).cuboid(-0.5f,-1.5f,-1.0f,1,3,2),ModelTransform.of(-9.322f,-18.66f,9.74f,-0.16978f,0.0f,-1.10715f));
        plume.addChild("facet19",ModelPartBuilder.create()
            .uv(130,146).cuboid(-0.5f,-1.5f,-1.0f,1,3,2),ModelTransform.of(-6.922f,-18.66f,9.74f,-0.16978f,0.0f,1.10715f));
        plume.addChild("facet20",ModelPartBuilder.create()
            .uv(196,146).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(-9.616f,-20.28f,10.01f,-0.20951f,0.0f,-0.98279f));
        plume.addChild("facet21",ModelPartBuilder.create()
            .uv(196,146).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(-7.816f,-20.28f,10.01f,-0.20951f,0.0f,0.98279f));
        plume.addChild("facet22",ModelPartBuilder.create()
            .uv(58,146).cuboid(-0.5f,-2.5f,-0.5f,1,5,1),ModelTransform.of(5.775f,-17.3f,13.5f,-0.22902f,0.0f,0.36968f));
        plume.addChild("facet23",ModelPartBuilder.create()
            .uv(52,146).cuboid(-0.5f,-2.0f,-1.0f,1,4,2),ModelTransform.of(3.872f,-16.86f,13.47f,-0.14142f,0.0f,-1.19029f));
        plume.addChild("facet24",ModelPartBuilder.create()
            .uv(52,146).cuboid(-0.5f,-2.0f,-1.0f,1,4,2),ModelTransform.of(6.872f,-16.86f,13.47f,-0.14142f,0.0f,1.19029f));
        plume.addChild("facet25",ModelPartBuilder.create()
            .uv(130,146).cuboid(-0.5f,-1.5f,-1.0f,1,3,2),ModelTransform.of(4.5905f,-17.94f,13.74f,-0.16978f,0.0f,-1.10715f));
        plume.addChild("facet26",ModelPartBuilder.create()
            .uv(130,146).cuboid(-0.5f,-1.5f,-1.0f,1,3,2),ModelTransform.of(6.9905f,-17.94f,13.74f,-0.16978f,0.0f,1.10715f));
        plume.addChild("facet27",ModelPartBuilder.create()
            .uv(196,146).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(5.309f,-19.02f,14.01f,-0.20951f,0.0f,-0.98279f));
        plume.addChild("facet28",ModelPartBuilder.create()
            .uv(196,146).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(7.109f,-19.02f,14.01f,-0.20951f,0.0f,0.98279f));
        body.addChild("facet29",ModelPartBuilder.create()
            .uv(108,99).cuboid(-2.5f,-8.0f,-5.5f,5,16,11,new Dilation(-0.3250f,-0.4800f,-0.4950f)),ModelTransform.of(-11.99f,0.99f,-9.15f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(108,99).cuboid(-2.5f,-8.0f,-5.5f,5,16,11,new Dilation(-0.3250f,-0.4800f,-0.4950f)),ModelTransform.of(11.99f,0.99f,-9.15f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet33",ModelPartBuilder.create()
            .uv(76,99).cuboid(-2.5f,-8.5f,-5.5f,5,17,11,new Dilation(-0.3250f,-0.5100f,-0.4950f)),ModelTransform.of(-11.94f,1.95f,12.2f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet34",ModelPartBuilder.create()
            .uv(76,99).cuboid(-2.5f,-8.5f,-5.5f,5,17,11,new Dilation(-0.3250f,-0.5100f,-0.4950f)),ModelTransform.of(11.94f,1.95f,12.2f,-0.22689f,0.15708f,-0.19199f));
        body.addChild("facet35",ModelPartBuilder.create()
            .uv(136,131).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(-12.69f,-6.81f,-10.5f,-0.36652f,-0.22689f,-0.33161f));
        body.addChild("facet36",ModelPartBuilder.create()
            .uv(136,131).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(12.69f,-6.81f,-10.5f,-0.36652f,0.22689f,0.33161f));
        body.addChild("facet37",ModelPartBuilder.create()
            .uv(0,146).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(-13.88f,-4.36f,-9.7f,-0.41888f,-0.15708f,-0.29671f));
        body.addChild("facet38",ModelPartBuilder.create()
            .uv(0,146).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(13.88f,-4.36f,-9.7f,-0.41888f,0.15708f,0.29671f));
        body.addChild("facet39",ModelPartBuilder.create()
            .uv(136,131).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(-12.69f,-5.25f,-3.69f,-0.36652f,-0.22689f,-0.33161f));
        body.addChild("facet40",ModelPartBuilder.create()
            .uv(136,131).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(12.69f,-5.25f,-3.69f,-0.36652f,0.22689f,0.33161f));
        body.addChild("facet41",ModelPartBuilder.create()
            .uv(12,146).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(-13.88f,-2.8f,-2.89f,-0.41888f,-0.15708f,-0.29671f));
        body.addChild("facet42",ModelPartBuilder.create()
            .uv(12,146).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(13.88f,-2.8f,-2.89f,-0.41888f,0.15708f,0.29671f));
        body.addChild("facet43",ModelPartBuilder.create()
            .uv(136,131).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(-12.69f,-6.81f,3.12f,-0.36652f,-0.22689f,-0.33161f));
        body.addChild("facet44",ModelPartBuilder.create()
            .uv(136,131).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(12.69f,-6.81f,3.12f,-0.36652f,0.22689f,0.33161f));
        body.addChild("facet45",ModelPartBuilder.create()
            .uv(0,146).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(-13.88f,-4.36f,3.92f,-0.41888f,-0.15708f,-0.29671f));
        body.addChild("facet46",ModelPartBuilder.create()
            .uv(0,146).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(13.88f,-4.36f,3.92f,-0.41888f,0.15708f,0.29671f));
        body.addChild("facet47",ModelPartBuilder.create()
            .uv(136,131).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(-12.69f,-5.25f,9.93f,-0.36652f,-0.22689f,-0.33161f));
        body.addChild("facet48",ModelPartBuilder.create()
            .uv(136,131).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-0.2600f,-0.1800f,-0.3600f)),ModelTransform.of(12.69f,-5.25f,9.93f,-0.36652f,0.22689f,0.33161f));
        body.addChild("facet49",ModelPartBuilder.create()
            .uv(12,146).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(-13.88f,-2.8f,10.73f,-0.41888f,-0.15708f,-0.29671f));
        body.addChild("facet50",ModelPartBuilder.create()
            .uv(12,146).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(13.88f,-2.8f,10.73f,-0.41888f,0.15708f,0.29671f));
        head.addChild("facet51",ModelPartBuilder.create()
            .uv(442,99).cuboid(-1.5f,-4.0f,-4.0f,3,8,8),ModelTransform.of(-9.79f,0.65f,-2.34f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet52",ModelPartBuilder.create()
            .uv(442,99).cuboid(-1.5f,-4.0f,-4.0f,3,8,8),ModelTransform.of(9.79f,0.65f,-2.34f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(8.63f,-3.16f,-12.68f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(456,131).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(24,146).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(38,146).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.655f,-2.595f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2.92f; socket.yScale=1.92f; socket.zScale=1f;
        return model;
    }
}
