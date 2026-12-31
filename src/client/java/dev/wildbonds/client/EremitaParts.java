package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class EremitaParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-21.0f,-16.85f,-34.44f,42,24,70,new Dilation(-10.5f,-6.0f,-17.5f))
            .uv(224,0).cuboid(-19.0f,-10.61f,-31.5f,38,18,64,new Dilation(-9.5f,-4.5f,-16.0f))
            .uv(0,172).cuboid(-22.0f,-16.13f,-24.22f,44,26,22,new Dilation(-11.0f,-6.5f,-5.5f))
            .uv(132,172).cuboid(-22.0f,-14.81f,2.68f,44,24,22,new Dilation(-11.0f,-6.0f,-5.5f))
            .uv(0,94).cuboid(-20.0f,-16.06f,-33.18f,40,12,66,new Dilation(-10.0f,-3.0f,-16.5f))
            .uv(56,220).cuboid(-19.0f,-17.36f,-16.88f,38,8,28,new Dilation(-9.5f,-2.0f,-7.0f)),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(416,172).cuboid(-3.0f,-8.0f,-11.0f,6,16,22,new Dilation(-1.5f,-4.0f,-5.5f)),ModelTransform.of(-9.34f,-10.22f,-2.88f,0.0f,0.0f,0.13963f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(416,172).cuboid(-3.0f,-8.0f,-11.0f,6,16,22,new Dilation(-1.5f,-4.0f,-5.5f)),ModelTransform.of(9.34f,-10.22f,-2.88f,0.0f,0.0f,-0.13963f));
        var humps=root.addChild("humps",ModelPartBuilder.create()
            .uv(188,220).cuboid(-18.0f,-17.12f,-23.83f,36,12,22,new Dilation(-9.0f,-3.0f,-5.5f))
            .uv(304,220).cuboid(-14.0f,-20.88f,-21.83f,28,16,18,new Dilation(-7.0f,-4.0f,-4.5f))
            .uv(328,320).cuboid(-9.0f,-20.38f,-18.83f,18,6,12,new Dilation(-4.5f,-1.5f,-3.0f))
            .uv(188,220).cuboid(-18.0f,-17.12f,-0.92f,36,12,22,new Dilation(-9.0f,-3.0f,-5.5f))
            .uv(304,220).cuboid(-14.0f,-23.44f,1.08f,28,16,18,new Dilation(-7.0f,-4.0f,-4.5f))
            .uv(328,320).cuboid(-9.0f,-22.94f,4.08f,18,6,12,new Dilation(-4.5f,-1.5f,-3.0f)),ModelTransform.NONE);
        humps.addChild("facet2",ModelPartBuilder.create()
            .uv(396,220).cuboid(-4.0f,-7.0f,-10.0f,8,14,20,new Dilation(-2.0f,-3.5f,-5.0f)),ModelTransform.of(-8.83f,-5.6f,-12.83f,0.0f,0.0f,0.24435f));
        humps.addChild("facet3",ModelPartBuilder.create()
            .uv(396,220).cuboid(-4.0f,-7.0f,-10.0f,8,14,20,new Dilation(-2.0f,-3.5f,-5.0f)),ModelTransform.of(8.83f,-5.6f,-12.83f,0.0f,0.0f,-0.24435f));
        humps.addChild("facet4",ModelPartBuilder.create()
            .uv(396,220).cuboid(-4.0f,-7.0f,-10.0f,8,14,20,new Dilation(-2.0f,-3.5f,-5.0f)),ModelTransform.of(-8.83f,-5.6f,10.08f,0.0f,0.0f,0.24435f));
        humps.addChild("facet5",ModelPartBuilder.create()
            .uv(396,220).cuboid(-4.0f,-7.0f,-10.0f,8,14,20,new Dilation(-2.0f,-3.5f,-5.0f)),ModelTransform.of(8.83f,-5.6f,10.08f,0.0f,0.0f,-0.24435f));
        var plume=root.addChild("plume",ModelPartBuilder.create()
            .uv(464,344).cuboid(-3.0f,-29.86f,8.16f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.NONE);
        plume.addChild("facet6",ModelPartBuilder.create()
            .uv(388,320).cuboid(-2.0f,-6.0f,-3.0f,4,12,6,new Dilation(-1.0f,-3.0f,-1.5f)),ModelTransform.of(-2.05f,-22.67f,10.7f,-0.24435f,0.0f,-0.71558f));
        plume.addChild("facet7",ModelPartBuilder.create()
            .uv(388,344).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(-1.03f,-21.81f,9.46f,0.76794f,0.0f,-0.36652f));
        plume.addChild("facet8",ModelPartBuilder.create()
            .uv(388,320).cuboid(-2.0f,-6.0f,-3.0f,4,12,6,new Dilation(-1.0f,-3.0f,-1.5f)),ModelTransform.of(2.05f,-22.67f,10.7f,-0.24435f,0.0f,0.71558f));
        plume.addChild("facet9",ModelPartBuilder.create()
            .uv(388,344).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(1.03f,-21.81f,9.46f,0.76794f,0.0f,0.36652f));
        plume.addChild("facet10",ModelPartBuilder.create()
            .uv(408,320).cuboid(-2.0f,-7.0f,-2.0f,4,14,4,new Dilation(-1.0f,-3.5f,-1.0f)),ModelTransform.of(0f,-23.67f,10.47f,-0.20944f,0.0f,0.0f));
        body.addChild("facet11",ModelPartBuilder.create()
            .uv(188,292).cuboid(-3.0f,-9.0f,-3.0f,6,18,6,new Dilation(-1.5f,-4.5f,-1.5f)),ModelTransform.of(0f,1.79f,19.58f,0.33161f,0.0f,0.0f));
        body.addChild("facet12",ModelPartBuilder.create()
            .uv(172,344).cuboid(-4.0f,-4.0f,-4.0f,8,8,8,new Dilation(-2.0f,-2.0f,-2.0f)),ModelTransform.of(0f,7.12f,21.11f,0.15708f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(212,94).cuboid(-15.0f,-16.5f,-19.4f,30,30,28,new Dilation(-7.5f,-7.5f,-7.0f))
            .uv(152,258).cuboid(-11.0f,-12.56f,-17.8f,22,18,12,new Dilation(-5.5f,-4.5f,-3.0f))
            .uv(220,258).cuboid(-16.0f,-12.36f,-17.29f,32,8,22,new Dilation(-8.0f,-2.0f,-5.5f))
            .uv(424,320).cuboid(-11.02f,-7.63f,-17.39f,10,8,10,new Dilation(-2.5f,-2.0f,-2.5f))
            .uv(424,320).cuboid(1.02f,-7.63f,-17.39f,10,8,10,new Dilation(-2.5f,-2.0f,-2.5f)),ModelTransform.NONE);
        head.addChild("facet13",ModelPartBuilder.create()
            .uv(328,94).cuboid(-11.0f,-15.0f,-12.0f,22,30,24,new Dilation(-5.5f,-7.5f,-6.0f)),ModelTransform.of(0f,5.85f,4.65f,0.29671f,0.0f,0.0f));
        head.addChild("facet14",ModelPartBuilder.create()
            .uv(420,94).cuboid(-12.0f,-16.0f,-11.0f,24,32,22,new Dilation(-6.0f,-8.0f,-5.5f)),ModelTransform.of(0f,1.79f,0.57f,0.13963f,0.0f,0.0f));
        head.addChild("facet15",ModelPartBuilder.create()
            .uv(52,258).cuboid(-13.0f,-4.0f,-12.0f,26,8,24,new Dilation(-6.5f,-2.0f,-6.0f)),ModelTransform.of(0f,7.77f,1.16f,0.15708f,0.0f,0.0f));
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet16",ModelPartBuilder.create()
            .uv(212,292).cuboid(-4.0f,-8.0f,-4.0f,8,16,8,new Dilation(-2.0f,-4.0f,-2.0f)),ModelTransform.of(-5.94f,-10.66f,-1.47f,-0.20944f,0.0f,-0.40143f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet17",ModelPartBuilder.create()
            .uv(212,292).cuboid(-4.0f,-8.0f,-4.0f,8,16,8,new Dilation(-2.0f,-4.0f,-2.0f)),ModelTransform.of(5.94f,-10.66f,-1.47f,-0.20944f,0.0f,0.40143f));
        earR.addChild("facet18",ModelPartBuilder.create()
            .uv(404,344).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(-6.58f,-10.85f,-3.02f,-0.20944f,0.0f,-0.40143f));
        earL.addChild("facet19",ModelPartBuilder.create()
            .uv(404,344).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(6.58f,-10.85f,-3.02f,-0.20944f,0.0f,0.40143f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        head.addChild("facet20",ModelPartBuilder.create()
            .uv(420,344).cuboid(-6.0f,-2.0f,-5.0f,12,4,10,new Dilation(-3.0f,-1.0f,-2.5f)),ModelTransform.of(-5.69f,-6.22f,-13.27f,0.0f,0.0f,0.15708f));
        head.addChild("facet21",ModelPartBuilder.create()
            .uv(420,344).cuboid(-6.0f,-2.0f,-5.0f,12,4,10,new Dilation(-3.0f,-1.0f,-2.5f)),ModelTransform.of(5.69f,-6.22f,-13.27f,0.0f,0.0f,-0.15708f));
        var beak=root.addChild("beak",ModelPartBuilder.create()
            .uv(264,172).cuboid(-12.0f,-10.37f,-13.68f,24,20,20,new Dilation(-6.0f,-5.0f,-5.0f))
            .uv(76,320).cuboid(-13.0f,-6.8f,-13.61f,26,12,10,new Dilation(-6.5f,-3.0f,-2.5f))
            .uv(0,362).cuboid(-11.0f,0.66f,-13.76f,22,2,10,new Dilation(-5.46875f,-0.5f,-2.5f))
            .uv(0,344).cuboid(-11.0f,0.53f,-13.5f,22,6,12,new Dilation(-5.5f,-1.5f,-3.0f)),ModelTransform.NONE);
        beak.addChild("facet22",ModelPartBuilder.create()
            .uv(290,362).cuboid(-3.0f,-2.0f,-1.0f,6,4,2,new Dilation(-1.5f,-1.0f,-0.5f)),ModelTransform.of(-3.06f,-1.51f,-10.72f,0.0f,0.0f,-0.17453f));
        beak.addChild("facet23",ModelPartBuilder.create()
            .uv(290,362).cuboid(-3.0f,-2.0f,-1.0f,6,4,2,new Dilation(-1.5f,-1.0f,-0.5f)),ModelTransform.of(3.06f,-1.51f,-10.72f,0.0f,0.0f,0.17453f));
        var nose=root.addChild("nose",ModelPartBuilder.create()
            .uv(64,362).cuboid(-10.0f,-2.32f,-12.28f,20,6,6,new Dilation(-4.96875f,-1.5f,-1.5f)),ModelTransform.NONE);
        nose.addChild("facet24",ModelPartBuilder.create()
            .uv(328,258).cuboid(-10.0f,-4.0f,-10.0f,20,8,20,new Dilation(-5.0f,-2.0f,-5.0f)),ModelTransform.of(0f,0.13f,-4.46f,-0.06981f,0.0f,0.0f));
        var leg=root.addChild("leg",ModelPartBuilder.create()
            .uv(452,220).cuboid(-6.0f,-14.08f,-7.0f,12,20,14,new Dilation(-3.0f,-5.0f,-3.5f))
            .uv(244,292).cuboid(-5.0f,-3.27f,-5.0f,10,14,10,new Dilation(-2.5f,-3.5f,-2.5f))
            .uv(204,344).cuboid(-6.0f,3.34f,-6.0f,12,4,12,new Dilation(-3.0f,-1.0f,-3.0f))
            .uv(252,344).cuboid(-7.0f,5.74f,-7.0f,14,2,14,new Dilation(-3.5f,-0.46875f,-3.5f))
            .uv(148,320).cuboid(-4.94f,4.67f,-9.0f,6,6,16,new Dilation(-1.5f,-1.5f,-3.96875f))
            .uv(148,320).cuboid(-1.06f,4.67f,-9.0f,6,6,16,new Dilation(-1.5f,-1.5f,-3.96875f))
            .uv(192,320).cuboid(-6.12f,5.52f,-9.43f,8,4,18,new Dilation(-2.0f,-1.0f,-4.5f))
            .uv(192,320).cuboid(-1.88f,5.52f,-9.43f,8,4,18,new Dilation(-2.0f,-1.0f,-4.5f)),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(0,220).cuboid(-13.77f,-13.0f,-1.09f,6,16,22,new Dilation(-1.5f,-4.0f,-5.5f))
            .uv(0,220).cuboid(7.77f,-13.0f,-1.09f,6,16,22,new Dilation(-1.5f,-4.0f,-5.5f)),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(284,292).cuboid(-16.0f,-12.82f,-16.71f,32,6,18,new Dilation(-7.96875f,-1.5f,-4.5f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(408,258).cuboid(-7.0f,-6.28f,-8.0f,14,12,16,new Dilation(-3.5f,-3.0f,-4.0f)),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(384,292).cuboid(-18.0f,-17.42f,-12.88f,36,4,20,new Dilation(-9.0f,-1.0f,-5.0f))
            .uv(68,344).cuboid(-8.0f,-17.42f,-10.88f,16,2,16,new Dilation(-4.0f,-0.5f,-4.0f))
            .uv(308,344).cuboid(-7.0f,-17.8f,-9.88f,14,2,14,new Dilation(-3.5f,-0.5f,-3.5f))
            .uv(306,362).cuboid(-3.0f,-18.72f,-8.88f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f))
            .uv(0,320).cuboid(-9.55f,-18.42f,-9.88f,2,10,14,new Dilation(-0.5f,-2.5f,-3.5f))
            .uv(0,320).cuboid(7.55f,-18.42f,-9.88f,2,10,14,new Dilation(-0.5f,-2.5f,-3.5f))
            .uv(132,344).cuboid(-9.9f,-19.42f,-4.88f,2,14,4,new Dilation(-0.5f,-3.46875f,-1.0f))
            .uv(132,344).cuboid(7.9f,-19.42f,-4.88f,2,14,4,new Dilation(-0.5f,-3.46875f,-1.0f))
            .uv(124,362).cuboid(-10.1f,-12.92f,-5.88f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(124,362).cuboid(8.1f,-12.92f,-5.88f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(116,362).cuboid(-9.88f,-18.2f,-0.38f,2,10,2,new Dilation(-0.5f,-2.5f,-0.5f))
            .uv(116,362).cuboid(7.88f,-18.2f,-0.38f,2,10,2,new Dilation(-0.5f,-2.5f,-0.5f))
            .uv(202,362).cuboid(-14.63f,-3.67f,-0.78f,2,4,4,new Dilation(-0.5f,-1.0f,-1.0f))
            .uv(202,362).cuboid(12.63f,-3.67f,-0.78f,2,4,4,new Dilation(-0.5f,-1.0f,-1.0f)),ModelTransform.NONE);
        saddle.addChild("facet25",ModelPartBuilder.create()
            .uv(140,362).cuboid(-9.0f,-3.0f,-2.0f,18,6,4,new Dilation(-4.5f,-1.5f,-1.0f)),ModelTransform.of(0f,-16.67f,1.12f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet26",ModelPartBuilder.create()
            .uv(214,362).cuboid(-8.0f,-2.0f,-2.0f,16,4,4,new Dilation(-3.96875f,-1.0f,-1.0f)),ModelTransform.of(0f,-16.77f,-6.88f,0.24435f,0.0f,0.0f));
        var beard=root.addChild("beard",ModelPartBuilder.create(),ModelTransform.NONE);
        beard.addChild("facet27",ModelPartBuilder.create()
            .uv(144,344).cuboid(-3.0f,-5.0f,-4.0f,6,10,8,new Dilation(-1.5f,-2.5f,-2.0f)),ModelTransform.of(-2.13f,5.95f,-7.84f,-0.22689f,0.0f,0.15708f));
        beard.addChild("facet28",ModelPartBuilder.create()
            .uv(144,344).cuboid(-3.0f,-5.0f,-4.0f,6,10,8,new Dilation(-1.5f,-2.5f,-2.0f)),ModelTransform.of(2.13f,5.95f,-7.84f,-0.22689f,0.0f,-0.15708f));
        beard.addChild("facet29",ModelPartBuilder.create()
            .uv(254,362).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(-3f,8.5f,-7.77f,0.20944f,0.0f,0.20944f));
        beard.addChild("facet30",ModelPartBuilder.create()
            .uv(254,362).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(-1f,9.5f,-7.77f,0.20944f,0.0f,0.06981f));
        beard.addChild("facet31",ModelPartBuilder.create()
            .uv(254,362).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(1f,8.5f,-7.77f,0.20944f,0.0f,-0.06981f));
        beard.addChild("facet32",ModelPartBuilder.create()
            .uv(254,362).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(3f,7.5f,-7.77f,0.20944f,0.0f,-0.20944f));
        head.addChild("facet33",ModelPartBuilder.create()
            .uv(326,362).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(-2.0f,-0.5f,-0.5f)),ModelTransform.of(-6.75f,-5.13f,-14.8f,0.0f,0.0f,0.12217f));
        head.addChild("facet34",ModelPartBuilder.create()
            .uv(326,362).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(-2.0f,-0.5f,-0.5f)),ModelTransform.of(6.75f,-5.13f,-14.8f,0.0f,0.0f,-0.12217f));
        saddle.addChild("facet35",ModelPartBuilder.create()
            .uv(0,258).cuboid(-4.0f,-8.0f,-9.0f,8,16,18,new Dilation(-2.0f,-4.0f,-4.5f)),ModelTransform.of(-11.05f,-0.19f,1.34f,0.0f,0.0f,0.06981f));
        saddle.addChild("facet36",ModelPartBuilder.create()
            .uv(0,258).cuboid(-4.0f,-8.0f,-9.0f,8,16,18,new Dilation(-2.0f,-4.0f,-4.5f)),ModelTransform.of(11.05f,-0.19f,1.34f,0.0f,0.0f,-0.06981f));
        saddle.addChild("facet37",ModelPartBuilder.create()
            .uv(0,292).cuboid(-4.0f,-4.0f,-10.0f,8,8,20,new Dilation(-2.0f,-2.0f,-5.0f)),ModelTransform.of(-11.7f,-3.2f,1.23f,0.0f,0.0f,0.12217f));
        saddle.addChild("facet38",ModelPartBuilder.create()
            .uv(0,292).cuboid(-4.0f,-4.0f,-10.0f,8,8,20,new Dilation(-2.0f,-2.0f,-5.0f)),ModelTransform.of(11.7f,-3.2f,1.23f,0.0f,0.0f,-0.12217f));
        leg.addChild("facet39",ModelPartBuilder.create()
            .uv(244,320).cuboid(-4.0f,-3.0f,-8.0f,8,6,16,new Dilation(-2.0f,-1.5f,-4.0f)),ModelTransform.of(-2.18f,6.14f,-1.37f,0.10472f,0.0f,0.0f));
        leg.addChild("facet40",ModelPartBuilder.create()
            .uv(244,320).cuboid(-4.0f,-3.0f,-8.0f,8,6,16,new Dilation(-2.0f,-1.5f,-4.0f)),ModelTransform.of(2.18f,6.14f,-1.37f,0.10472f,0.0f,0.0f));
        body.addChild("facet41",ModelPartBuilder.create()
            .uv(352,172).cuboid(-5.0f,-9.0f,-11.0f,10,18,22,new Dilation(-2.5f,-4.5f,-5.5f)),ModelTransform.of(-9.65f,-3.66f,-9.82f,0.19199f,-0.10472f,-0.15708f));
        body.addChild("facet42",ModelPartBuilder.create()
            .uv(352,172).cuboid(-5.0f,-9.0f,-11.0f,10,18,22,new Dilation(-2.5f,-4.5f,-5.5f)),ModelTransform.of(9.65f,-3.66f,-9.82f,0.19199f,0.10472f,0.15708f));
        body.addChild("facet43",ModelPartBuilder.create()
            .uv(56,292).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(-10.74f,-6.36f,-8.9f,-0.38397f,-0.24435f,-0.36652f));
        body.addChild("facet44",ModelPartBuilder.create()
            .uv(56,292).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(10.74f,-6.36f,-8.9f,-0.38397f,0.24435f,0.36652f));
        body.addChild("facet45",ModelPartBuilder.create()
            .uv(364,344).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(-11.55f,-3.61f,-7.36f,-0.33161f,-0.20944f,-0.27925f));
        body.addChild("facet46",ModelPartBuilder.create()
            .uv(364,344).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(11.55f,-3.61f,-7.36f,-0.33161f,0.20944f,0.27925f));
        body.addChild("facet47",ModelPartBuilder.create()
            .uv(32,320).cuboid(-4.0f,-5.0f,-7.0f,8,10,14,new Dilation(-2.0f,-2.5f,-3.5f)),ModelTransform.of(-10.74f,-5.26f,-2.9f,-0.38397f,-0.24435f,-0.36652f));
        body.addChild("facet48",ModelPartBuilder.create()
            .uv(32,320).cuboid(-4.0f,-5.0f,-7.0f,8,10,14,new Dilation(-2.0f,-2.5f,-3.5f)),ModelTransform.of(10.74f,-5.26f,-2.9f,-0.38397f,0.24435f,0.36652f));
        body.addChild("facet49",ModelPartBuilder.create()
            .uv(364,344).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(-11.55f,-1.97f,-1.36f,-0.33161f,-0.20944f,-0.27925f));
        body.addChild("facet50",ModelPartBuilder.create()
            .uv(364,344).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(11.55f,-1.97f,-1.36f,-0.33161f,0.20944f,0.27925f));
        body.addChild("facet51",ModelPartBuilder.create()
            .uv(56,292).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(-10.74f,-6.36f,3.1f,-0.38397f,-0.24435f,-0.36652f));
        body.addChild("facet52",ModelPartBuilder.create()
            .uv(56,292).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(10.74f,-6.36f,3.1f,-0.38397f,0.24435f,0.36652f));
        body.addChild("facet53",ModelPartBuilder.create()
            .uv(364,344).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(-11.55f,-3.61f,4.64f,-0.33161f,-0.20944f,-0.27925f));
        body.addChild("facet54",ModelPartBuilder.create()
            .uv(364,344).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(11.55f,-3.61f,4.64f,-0.33161f,0.20944f,0.27925f));
        body.addChild("facet55",ModelPartBuilder.create()
            .uv(32,320).cuboid(-4.0f,-5.0f,-7.0f,8,10,14,new Dilation(-2.0f,-2.5f,-3.5f)),ModelTransform.of(-10.74f,-5.26f,9.1f,-0.38397f,-0.24435f,-0.36652f));
        body.addChild("facet56",ModelPartBuilder.create()
            .uv(32,320).cuboid(-4.0f,-5.0f,-7.0f,8,10,14,new Dilation(-2.0f,-2.5f,-3.5f)),ModelTransform.of(10.74f,-5.26f,9.1f,-0.38397f,0.24435f,0.36652f));
        body.addChild("facet57",ModelPartBuilder.create()
            .uv(364,344).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(-11.55f,-1.97f,10.64f,-0.33161f,-0.20944f,-0.27925f));
        body.addChild("facet58",ModelPartBuilder.create()
            .uv(364,344).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(11.55f,-1.97f,10.64f,-0.33161f,0.20944f,0.27925f));
        head.addChild("facet59",ModelPartBuilder.create()
            .uv(100,292).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(-7.27f,-3.21f,-3.29f,-0.27925f,-0.19199f,-0.24435f));
        head.addChild("facet60",ModelPartBuilder.create()
            .uv(100,292).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(7.27f,-3.21f,-3.29f,-0.27925f,0.19199f,0.24435f));
        head.addChild("facet61",ModelPartBuilder.create()
            .uv(144,292).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(-7.27f,0.21f,-3.29f,-0.27925f,-0.19199f,-0.24435f));
        head.addChild("facet62",ModelPartBuilder.create()
            .uv(144,292).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(7.27f,0.21f,-3.29f,-0.27925f,0.19199f,0.24435f));
        head.addChild("facet63",ModelPartBuilder.create()
            .uv(100,292).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(-7.27f,3.63f,-3.29f,-0.27925f,-0.19199f,-0.24435f));
        head.addChild("facet64",ModelPartBuilder.create()
            .uv(100,292).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(7.27f,3.63f,-3.29f,-0.27925f,0.19199f,0.24435f));
        leg.addChild("facet65",ModelPartBuilder.create()
            .uv(292,320).cuboid(-5.0f,-6.0f,-4.0f,10,12,8,new Dilation(-2.5f,-3.0f,-2.0f)),ModelTransform.of(0f,-3.26f,-3.16f,-0.15708f,0.0f,0.0f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(6.44f,-3.41f,-15.12f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(184,362).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(262,362).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.845f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(276,362).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.845f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=3f; socket.yScale=2f; socket.zScale=1f;
        return model;
    }
}
