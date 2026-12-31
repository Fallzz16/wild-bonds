package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class CabranhaParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(116,0).cuboid(-12.0f,-16.0f,-13.0f,24,16,26,new Dilation(-6.0f,-4.0f,-6.5f))
            .uv(48,52).cuboid(-13.0f,-15.65f,-11.0f,26,12,18,new Dilation(-6.5f,-3.0f,-4.46875f)),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(300,52).cuboid(-3.0f,-7.0f,-5.0f,6,14,10,new Dilation(-1.5f,-3.5f,-2.5f)),ModelTransform.of(-5.6f,-6.5f,-4.5f,0.20944f,0.0f,0.20944f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(300,52).cuboid(-3.0f,-7.0f,-5.0f,6,14,10,new Dilation(-1.5f,-3.5f,-2.5f)),ModelTransform.of(5.6f,-6.5f,-4.5f,0.20944f,0.0f,-0.20944f));
        body.addChild("facet2",ModelPartBuilder.create()
            .uv(64,86).cuboid(-2.0f,-4.0f,-6.0f,4,8,12,new Dilation(-1.0f,-2.0f,-3.0f)),ModelTransform.of(-5.8f,-6.0f,1f,0.0f,0.0f,0.29671f));
        body.addChild("facet3",ModelPartBuilder.create()
            .uv(64,86).cuboid(-2.0f,-4.0f,-6.0f,4,8,12,new Dilation(-1.0f,-2.0f,-3.0f)),ModelTransform.of(5.8f,-6.0f,1f,0.0f,0.0f,-0.29671f));
        var abdomen=root.addChild("abdomen",ModelPartBuilder.create()
            .uv(0,0).cuboid(-15.0f,-11.2f,-13.5f,30,24,28,new Dilation(-7.5f,-6.0f,-7.0f))
            .uv(216,0).cuboid(-13.0f,-9.0f,-13.0f,26,12,26,new Dilation(-6.5f,-3.0f,-6.46875f))
            .uv(332,52).cuboid(-10.0f,-6.5f,3.0f,20,14,10,new Dilation(-5.0f,-3.5f,-2.5f)),ModelTransform.NONE);
        abdomen.addChild("facet4",ModelPartBuilder.create()
            .uv(136,52).cuboid(-8.0f,-5.0f,-9.0f,16,10,18,new Dilation(-4.0f,-2.5f,-4.5f)),ModelTransform.of(0f,-4.3f,4f,-0.17453f,0.0f,0.0f));
        abdomen.addChild("facet5",ModelPartBuilder.create()
            .uv(24,110).cuboid(-2.0f,-5.0f,-3.0f,4,10,6,new Dilation(-1.0f,-2.5f,-1.5f)),ModelTransform.of(-2.5f,4.0f,10f,-0.43633f,0.0f,-0.13963f));
        abdomen.addChild("facet6",ModelPartBuilder.create()
            .uv(24,110).cuboid(-2.0f,-5.0f,-3.0f,4,10,6,new Dilation(-1.0f,-2.5f,-1.5f)),ModelTransform.of(2.5f,4.0f,10f,-0.43633f,0.0f,0.13963f));
        abdomen.addChild("facet7",ModelPartBuilder.create()
            .uv(204,52).cuboid(-3.0f,-9.0f,-4.0f,6,18,8,new Dilation(-1.5f,-4.5f,-2.0f)),ModelTransform.of(0f,-9.5f,5f,-0.47124f,0.0f,0.0f));
        abdomen.addChild("facet8",ModelPartBuilder.create()
            .uv(496,110).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(0.0f,-13.8f,6.6f,-0.43633f,0.0f,0.0f));
        abdomen.addChild("facet9",ModelPartBuilder.create()
            .uv(392,52).cuboid(-3.0f,-8.0f,-4.0f,6,16,8,new Dilation(-1.5f,-4.0f,-2.0f)),ModelTransform.of(-3.7f,-7.2f,2f,-0.47124f,0.0f,-0.25831f));
        abdomen.addChild("facet10",ModelPartBuilder.create()
            .uv(496,110).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-4.625f,-11.0f,3.6f,-0.43633f,0.0f,-0.25831f));
        abdomen.addChild("facet11",ModelPartBuilder.create()
            .uv(392,52).cuboid(-3.0f,-8.0f,-4.0f,6,16,8,new Dilation(-1.5f,-4.0f,-2.0f)),ModelTransform.of(3.7f,-7.2f,2f,-0.47124f,0.0f,0.25831f));
        abdomen.addChild("facet12",ModelPartBuilder.create()
            .uv(496,110).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(4.625f,-11.0f,3.6f,-0.43633f,0.0f,0.25831f));
        abdomen.addChild("facet13",ModelPartBuilder.create()
            .uv(392,52).cuboid(-3.0f,-8.0f,-4.0f,6,16,8,new Dilation(-1.5f,-4.0f,-2.0f)),ModelTransform.of(-6.4f,-4.0f,5f,-0.47124f,0.0f,-0.4468f));
        abdomen.addChild("facet14",ModelPartBuilder.create()
            .uv(496,110).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-8.0f,-7.8f,6.6f,-0.43633f,0.0f,-0.4468f));
        abdomen.addChild("facet15",ModelPartBuilder.create()
            .uv(392,52).cuboid(-3.0f,-8.0f,-4.0f,6,16,8,new Dilation(-1.5f,-4.0f,-2.0f)),ModelTransform.of(6.4f,-4.0f,5f,-0.47124f,0.0f,0.4468f));
        abdomen.addChild("facet16",ModelPartBuilder.create()
            .uv(496,110).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(8.0f,-7.8f,6.6f,-0.43633f,0.0f,0.4468f));
        abdomen.addChild("facet17",ModelPartBuilder.create()
            .uv(96,86).cuboid(-3.0f,-6.0f,-4.0f,6,12,8,new Dilation(-1.5f,-3.0f,-2.0f)),ModelTransform.of(-7f,-1.0f,1f,-0.47124f,0.0f,-0.48869f));
        abdomen.addChild("facet18",ModelPartBuilder.create()
            .uv(496,110).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-8.75f,-3.8f,2.6f,-0.43633f,0.0f,-0.48869f));
        abdomen.addChild("facet19",ModelPartBuilder.create()
            .uv(96,86).cuboid(-3.0f,-6.0f,-4.0f,6,12,8,new Dilation(-1.5f,-3.0f,-2.0f)),ModelTransform.of(7f,-1.0f,1f,-0.47124f,0.0f,0.48869f));
        abdomen.addChild("facet20",ModelPartBuilder.create()
            .uv(496,110).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(8.75f,-3.8f,2.6f,-0.43633f,0.0f,0.48869f));
        var stars=root.addChild("stars",ModelPartBuilder.create(),ModelTransform.NONE);
        stars.addChild("facet21",ModelPartBuilder.create()
            .uv(72,140).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(-7.42f,-0.8f,-3f,0.7854f,0.0f,0.0f));
        stars.addChild("facet22",ModelPartBuilder.create()
            .uv(72,140).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(7.42f,-0.8f,-3f,0.7854f,0.0f,0.0f));
        stars.addChild("facet23",ModelPartBuilder.create()
            .uv(72,140).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(-7.42f,-0.8f,1f,0.7854f,0.0f,0.0f));
        stars.addChild("facet24",ModelPartBuilder.create()
            .uv(72,140).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(7.42f,-0.8f,1f,0.7854f,0.0f,0.0f));
        stars.addChild("facet25",ModelPartBuilder.create()
            .uv(72,140).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(-7.42f,-0.8f,5f,0.7854f,0.0f,0.0f));
        stars.addChild("facet26",ModelPartBuilder.create()
            .uv(72,140).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(7.42f,-0.8f,5f,0.7854f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(320,0).cuboid(-12.0f,-9.3f,-10.0f,24,18,20,new Dilation(-6.0f,-4.5f,-5.0f))
            .uv(124,86).cuboid(-11.0f,-6.7f,-8.0f,22,12,8,new Dilation(-5.5f,-3.0f,-2.0f))
            .uv(184,86).cuboid(-10.0f,-6.95f,-8.7f,20,6,14,new Dilation(-5.0f,-1.5f,-3.5f))
            .uv(400,110).cuboid(-5.0f,-1.07f,-9.6f,10,6,8,new Dilation(-2.5f,-1.5f,-2.0f))
            .uv(0,140).cuboid(-4.0f,0.0f,-8.4f,8,4,2,new Dilation(-2.0f,-1.0f,-0.5f))
            .uv(78,140).cuboid(-2.0f,0.93f,-8.6f,2,2,2,new Dilation(-0.5f,-0.5f,-0.5f))
            .uv(78,140).cuboid(0.0f,0.93f,-8.6f,2,2,2,new Dilation(-0.5f,-0.5f,-0.5f)),ModelTransform.NONE);
        head.addChild("facet27",ModelPartBuilder.create()
            .uv(232,52).cuboid(-3.0f,-8.0f,-5.0f,6,16,10,new Dilation(-1.5f,-4.0f,-2.5f)),ModelTransform.of(-5.6f,-0.1f,0f,-0.17453f,0.0f,0.24435f));
        head.addChild("facet28",ModelPartBuilder.create()
            .uv(232,52).cuboid(-3.0f,-8.0f,-5.0f,6,16,10,new Dilation(-1.5f,-4.0f,-2.5f)),ModelTransform.of(5.6f,-0.1f,0f,-0.17453f,0.0f,-0.24435f));
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet29",ModelPartBuilder.create()
            .uv(208,128).cuboid(-5.0f,-2.0f,-3.0f,10,4,6,new Dilation(-2.5f,-1.0f,-1.5f)),ModelTransform.of(-7f,-2.9f,2.5f,0.0f,0.24435f,0.33161f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet30",ModelPartBuilder.create()
            .uv(208,128).cuboid(-5.0f,-2.0f,-3.0f,10,4,6,new Dilation(-2.5f,-1.0f,-1.5f)),ModelTransform.of(7f,-2.9f,2.5f,0.0f,-0.24435f,-0.33161f));
        earR.addChild("facet31",ModelPartBuilder.create()
            .uv(86,140).cuboid(-3.0f,-1.0f,-1.0f,6,2,2,new Dilation(-1.5f,-0.46875f,-0.5f)),ModelTransform.of(-8f,-2.7f,1.35f,0.0f,0.24435f,0.33161f));
        earL.addChild("facet32",ModelPartBuilder.create()
            .uv(86,140).cuboid(-3.0f,-1.0f,-1.0f,6,2,2,new Dilation(-1.5f,-0.46875f,-0.5f)),ModelTransform.of(8f,-2.7f,1.35f,0.0f,-0.24435f,-0.33161f));
        root.addChild("eyes",ModelPartBuilder.create()
            .uv(102,140).cuboid(-4.65f,-2.32f,-6.53f,1,1,1)
            .uv(102,140).cuboid(3.65f,-2.32f,-6.53f,1,1,1)
            .uv(102,140).cuboid(-4.62f,-0.58f,-6.5f,1,1,1)
            .uv(102,140).cuboid(3.62f,-0.58f,-6.5f,1,1,1)
            .uv(102,140).cuboid(-3.1f,-3.4f,-6.48f,1,1,1)
            .uv(102,140).cuboid(2.1f,-3.4f,-6.48f,1,1,1),ModelTransform.NONE);
        head.addChild("facet33",ModelPartBuilder.create()
            .uv(44,110).cuboid(-4.0f,-4.0f,-4.0f,8,8,8,new Dilation(-2.0f,-2.0f,-2.0f)),ModelTransform.of(0f,4.5f,-4.2f,0.17453f,0.0f,0.0f));
        head.addChild("facet34",ModelPartBuilder.create()
            .uv(240,128).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-0.96875f,-1.5f,-1.0f)),ModelTransform.of(0f,6.5f,-3.85f,0.15708f,0.0f,0.0f));
        head.addChild("facet35",ModelPartBuilder.create()
            .uv(0,128).cuboid(-3.0f,-3.0f,-3.0f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.of(-4.4f,2.85f,-4.6f,0.0f,0.0f,-0.20944f));
        head.addChild("facet36",ModelPartBuilder.create()
            .uv(0,128).cuboid(-3.0f,-3.0f,-3.0f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.of(4.4f,2.85f,-4.6f,0.0f,0.0f,0.20944f));
        head.addChild("facet37",ModelPartBuilder.create()
            .uv(24,128).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-4.1f,5.0f,-5.7f,-0.22689f,0.0f,-0.24435f));
        head.addChild("facet38",ModelPartBuilder.create()
            .uv(24,128).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(4.1f,5.0f,-5.7f,-0.22689f,0.0f,0.24435f));
        head.addChild("facet39",ModelPartBuilder.create()
            .uv(20,140).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(-3.45f,7.0f,-5.96f,0.24435f,0.0f,-0.48869f));
        head.addChild("facet40",ModelPartBuilder.create()
            .uv(20,140).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(3.45f,7.0f,-5.96f,0.24435f,0.0f,0.48869f));
        head.addChild("facet41",ModelPartBuilder.create()
            .uv(76,110).cuboid(-4.0f,-4.0f,-4.0f,8,8,8,new Dilation(-2.0f,-2.0f,-2.0f)),ModelTransform.of(-4.6f,-5.0f,-0.4f,0.0f,0.0f,-0.27925f));
        head.addChild("facet42",ModelPartBuilder.create()
            .uv(76,110).cuboid(-4.0f,-4.0f,-4.0f,8,8,8,new Dilation(-2.0f,-2.0f,-2.0f)),ModelTransform.of(4.6f,-5.0f,-0.4f,0.0f,0.0f,0.27925f));
        head.addChild("facet43",ModelPartBuilder.create()
            .uv(324,86).cuboid(-3.0f,-6.0f,-3.0f,6,12,6,new Dilation(-1.5f,-3.0f,-1.5f)),ModelTransform.of(-5.9f,-8.0f,-0.6f,0.15708f,0.0f,-0.38397f));
        head.addChild("facet44",ModelPartBuilder.create()
            .uv(324,86).cuboid(-3.0f,-6.0f,-3.0f,6,12,6,new Dilation(-1.5f,-3.0f,-1.5f)),ModelTransform.of(5.9f,-8.0f,-0.6f,0.15708f,0.0f,0.38397f));
        head.addChild("facet45",ModelPartBuilder.create()
            .uv(348,86).cuboid(-3.0f,-5.0f,-4.0f,6,10,8,new Dilation(-1.5f,-2.5f,-2.0f)),ModelTransform.of(-7.45f,-11.5f,1.45f,-0.76794f,0.0f,-0.41888f));
        head.addChild("facet46",ModelPartBuilder.create()
            .uv(348,86).cuboid(-3.0f,-5.0f,-4.0f,6,10,8,new Dilation(-1.5f,-2.5f,-2.0f)),ModelTransform.of(7.45f,-11.5f,1.45f,-0.76794f,0.0f,0.41888f));
        head.addChild("facet47",ModelPartBuilder.create()
            .uv(108,110).cuboid(-2.0f,-3.0f,-5.0f,4,6,10,new Dilation(-1.0f,-1.5f,-2.5f)),ModelTransform.of(-8.55f,-12.86f,4.2f,0.17453f,0.0f,-0.20944f));
        head.addChild("facet48",ModelPartBuilder.create()
            .uv(108,110).cuboid(-2.0f,-3.0f,-5.0f,4,6,10,new Dilation(-1.0f,-1.5f,-2.5f)),ModelTransform.of(8.55f,-12.86f,4.2f,0.17453f,0.0f,0.20944f));
        head.addChild("facet49",ModelPartBuilder.create()
            .uv(40,128).cuboid(-2.0f,-2.0f,-4.0f,4,4,8,new Dilation(-1.0f,-1.0f,-2.0f)),ModelTransform.of(-9f,-12.8f,7f,-0.57596f,0.0f,0.0f));
        head.addChild("facet50",ModelPartBuilder.create()
            .uv(40,128).cuboid(-2.0f,-2.0f,-4.0f,4,4,8,new Dilation(-1.0f,-1.0f,-2.0f)),ModelTransform.of(9f,-12.8f,7f,-0.57596f,0.0f,0.0f));
        head.addChild("facet51",ModelPartBuilder.create()
            .uv(256,128).cuboid(-1.0f,-3.0f,-2.0f,2,6,4,new Dilation(-0.5f,-1.5f,-1.0f)),ModelTransform.of(-9.18f,-10.95f,8.75f,0.27925f,0.0f,0.0f));
        head.addChild("facet52",ModelPartBuilder.create()
            .uv(256,128).cuboid(-1.0f,-3.0f,-2.0f,2,6,4,new Dilation(-0.5f,-1.5f,-1.0f)),ModelTransform.of(9.18f,-10.95f,8.75f,0.27925f,0.0f,0.0f));
        head.addChild("facet53",ModelPartBuilder.create()
            .uv(268,128).cuboid(-4.0f,-1.0f,-4.0f,8,2,8,new Dilation(-2.0f,-0.5f,-2.0f)),ModelTransform.of(-6.25f,-9.5f,0f,0.17453f,0.0f,-0.36652f));
        head.addChild("facet54",ModelPartBuilder.create()
            .uv(268,128).cuboid(-4.0f,-1.0f,-4.0f,8,2,8,new Dilation(-2.0f,-0.5f,-2.0f)),ModelTransform.of(6.25f,-9.5f,0f,0.17453f,0.0f,0.36652f));
        var upper=root.addChild("upper",ModelPartBuilder.create()
            .uv(64,128).cuboid(-4.0f,-2.98f,-3.0f,16,6,6,new Dilation(-4.0f,-1.5f,-1.5f))
            .uv(44,110).cuboid(-2.0f,-3.96f,-4.0f,8,8,8,new Dilation(-1.96875f,-2.0f,-2.0f))
            .uv(136,110).cuboid(4.3f,-3.9f,-4.0f,2,8,8,new Dilation(-0.5f,-1.9375f,-1.96875f))
            .uv(156,110).cuboid(3.33f,-3.87f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.NONE);
        var knee=root.addChild("knee",ModelPartBuilder.create()
            .uv(252,86).cuboid(-5.0f,-5.0f,-5.0f,10,10,10,new Dilation(-2.5f,-2.5f,-2.5f)),ModelTransform.NONE);
        knee.addChild("facet55",ModelPartBuilder.create()
            .uv(436,110).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(0f,-2.9f,0.5f,-0.33161f,0.0f,0.0f));
        knee.addChild("facet56",ModelPartBuilder.create()
            .uv(20,140).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(0f,-5.26f,1f,-0.29671f,0.0f,0.0f));
        var shin=root.addChild("shin",ModelPartBuilder.create()
            .uv(108,128).cuboid(-5.0f,-2.98f,-3.0f,20,6,6,new Dilation(-5.0f,-1.5f,-1.5f))
            .uv(180,110).cuboid(-1.5f,-3.96f,-4.0f,10,8,8,new Dilation(-2.5f,-2.0f,-2.0f))
            .uv(414,128).cuboid(6.0f,-2.0f,-2.0f,8,4,4,new Dilation(-1.96875f,-1.0f,-1.0f))
            .uv(160,128).cuboid(7.5f,-2.99f,-3.0f,6,6,6,new Dilation(-1.5f,-1.4375f,-1.46875f)),ModelTransform.NONE);
        root.addChild("toe",ModelPartBuilder.create()
            .uv(28,140).cuboid(-1.0f,-2.0f,-1.6f,4,4,2,new Dilation(-1.0f,-1.0f,-0.5f))
            .uv(28,140).cuboid(-1.0f,-2.0f,-0.4f,4,4,2,new Dilation(-1.0f,-1.0f,-0.5f)),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(216,110).cuboid(-8.0f,-7.0f,-8.0f,16,4,12,new Dilation(-4.0f,-1.0f,-2.96875f)),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(408,0).cuboid(-10.0f,-7.5f,-11.6f,6,14,24,new Dilation(-1.5f,-3.5f,-6.0f))
            .uv(408,0).cuboid(4.0f,-7.5f,-11.6f,6,14,24,new Dilation(-1.5f,-3.5f,-6.0f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(376,86).cuboid(-6.0f,-4.3f,-6.0f,12,6,12,new Dilation(-3.0f,-1.5f,-3.0f)),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(420,52).cuboid(-13.0f,-14.2f,-10.0f,26,4,20,new Dilation(-6.46875f,-1.0f,-5.0f))
            .uv(424,86).cuboid(-8.0f,-14.2f,-8.0f,16,2,16,new Dilation(-4.0f,-0.5f,-4.0f))
            .uv(272,110).cuboid(-7.0f,-14.58f,-7.0f,14,2,14,new Dilation(-3.5f,-0.5f,-3.5f))
            .uv(40,140).cuboid(-3.0f,-15.5f,-6.0f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f))
            .uv(0,86).cuboid(-7.05f,-15.2f,-7.0f,2,10,14,new Dilation(-0.46875f,-2.5f,-3.5f))
            .uv(0,86).cuboid(5.05f,-15.2f,-7.0f,2,10,14,new Dilation(-0.46875f,-2.5f,-3.5f))
            .uv(488,86).cuboid(-7.4f,-16.2f,-2.0f,2,14,4,new Dilation(-0.5f,-3.46875f,-1.0f))
            .uv(488,86).cuboid(5.4f,-16.2f,-2.0f,2,14,4,new Dilation(-0.5f,-3.46875f,-1.0f))
            .uv(300,128).cuboid(-7.6f,-9.7f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(300,128).cuboid(5.6f,-9.7f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(184,128).cuboid(-7.38f,-14.98f,2.5f,2,10,2,new Dilation(-0.5f,-2.5f,-0.46875f))
            .uv(184,128).cuboid(5.38f,-14.98f,2.5f,2,10,2,new Dilation(-0.5f,-2.5f,-0.46875f)),ModelTransform.NONE);
        saddle.addChild("facet57",ModelPartBuilder.create()
            .uv(316,128).cuboid(-9.0f,-3.0f,-2.0f,18,6,4,new Dilation(-4.5f,-1.5f,-1.0f)),ModelTransform.of(0f,-13.45f,4f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet58",ModelPartBuilder.create()
            .uv(438,128).cuboid(-8.0f,-2.0f,-2.0f,16,4,4,new Dilation(-3.96875f,-1.0f,-1.0f)),ModelTransform.of(0f,-13.55f,-4f,0.24435f,0.0f,0.0f));
        abdomen.addChild("facet59",ModelPartBuilder.create()
            .uv(0,52).cuboid(-4.0f,-9.0f,-8.0f,8,18,16,new Dilation(-2.0f,-4.5f,-4.0f)),ModelTransform.of(-6.66f,-0.6f,3.72f,-0.36652f,0.0f,-0.22689f));
        abdomen.addChild("facet60",ModelPartBuilder.create()
            .uv(0,52).cuboid(-4.0f,-9.0f,-8.0f,8,18,16,new Dilation(-2.0f,-4.5f,-4.0f)),ModelTransform.of(6.66f,-0.6f,3.72f,-0.36652f,0.0f,0.22689f));
        abdomen.addChild("facet61",ModelPartBuilder.create()
            .uv(264,52).cuboid(-4.0f,-8.0f,-5.0f,8,16,10,new Dilation(-2.0f,-4.0f,-2.5f)),ModelTransform.of(-5.71f,-0.91f,7.19f,-0.57596f,0.0f,-0.31416f));
        abdomen.addChild("facet62",ModelPartBuilder.create()
            .uv(264,52).cuboid(-4.0f,-8.0f,-5.0f,8,16,10,new Dilation(-2.0f,-4.0f,-2.5f)),ModelTransform.of(5.71f,-0.91f,7.19f,-0.57596f,0.0f,0.31416f));
        head.addChild("facet63",ModelPartBuilder.create()
            .uv(456,110).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(-9.28f,-9.5f,9.57f,0.40143f,0.0f,0.06981f));
        head.addChild("facet64",ModelPartBuilder.create()
            .uv(456,110).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(9.28f,-9.5f,9.57f,0.40143f,0.0f,-0.06981f));
        head.addChild("facet65",ModelPartBuilder.create()
            .uv(360,128).cuboid(-2.0f,-2.0f,-3.0f,4,4,6,new Dilation(-1.0f,-1.0f,-1.5f)),ModelTransform.of(-9.08f,-7.44f,8.6f,0.36652f,0.0f,0.0f));
        head.addChild("facet66",ModelPartBuilder.create()
            .uv(360,128).cuboid(-2.0f,-2.0f,-3.0f,4,4,6,new Dilation(-1.0f,-1.0f,-1.5f)),ModelTransform.of(9.08f,-7.44f,8.6f,0.36652f,0.0f,0.0f));
        head.addChild("facet67",ModelPartBuilder.create()
            .uv(60,140).cuboid(-1.0f,-1.0f,-2.0f,2,2,4,new Dilation(-0.5f,-0.5f,-1.0f)),ModelTransform.of(-8.97f,-6.9f,7.41f,0.24435f,0.0f,0.0f));
        head.addChild("facet68",ModelPartBuilder.create()
            .uv(60,140).cuboid(-1.0f,-1.0f,-2.0f,2,2,4,new Dilation(-0.5f,-0.5f,-1.0f)),ModelTransform.of(8.97f,-6.9f,7.41f,0.24435f,0.0f,0.0f));
        head.addChild("facet69",ModelPartBuilder.create()
            .uv(0,110).cuboid(-2.0f,-5.0f,-4.0f,4,10,8,new Dilation(-1.0f,-2.5f,-2.0f)),ModelTransform.of(-5.3f,3.36f,-2.24f,-0.24435f,0.0f,0.19199f));
        head.addChild("facet70",ModelPartBuilder.create()
            .uv(0,110).cuboid(-2.0f,-5.0f,-4.0f,4,10,8,new Dilation(-1.0f,-2.5f,-2.0f)),ModelTransform.of(5.3f,3.36f,-2.24f,-0.24435f,0.0f,-0.19199f));
        knee.addChild("facet71",ModelPartBuilder.create()
            .uv(328,110).cuboid(-4.0f,-3.0f,-5.0f,8,6,10,new Dilation(-2.0f,-1.5f,-2.46875f)),ModelTransform.of(0f,-0.21f,0f,0.0f,0.0f,0.40143f));
        abdomen.addChild("facet72",ModelPartBuilder.create()
            .uv(300,52).cuboid(-3.0f,-7.0f,-5.0f,6,14,10,new Dilation(-1.5f,-3.5f,-2.5f)),ModelTransform.of(-7.29f,-0.4f,-3f,-0.20944f,-0.20944f,0.24435f));
        abdomen.addChild("facet73",ModelPartBuilder.create()
            .uv(300,52).cuboid(-3.0f,-7.0f,-5.0f,6,14,10,new Dilation(-1.5f,-3.5f,-2.5f)),ModelTransform.of(7.29f,-0.4f,-3f,-0.20944f,0.20944f,-0.24435f));
        abdomen.addChild("facet74",ModelPartBuilder.create()
            .uv(380,128).cuboid(-1.0f,-2.0f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f)),ModelTransform.of(-8.39f,-0.3f,-3f,-0.27925f,-0.13963f,0.20944f));
        abdomen.addChild("facet75",ModelPartBuilder.create()
            .uv(380,128).cuboid(-1.0f,-2.0f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f)),ModelTransform.of(8.39f,-0.3f,-3f,-0.27925f,0.13963f,-0.20944f));
        abdomen.addChild("facet76",ModelPartBuilder.create()
            .uv(32,86).cuboid(-3.0f,-7.0f,-5.0f,6,14,10,new Dilation(-1.5f,-3.5f,-2.5f)),ModelTransform.of(-6.97f,0.21f,1f,-0.20944f,-0.20944f,0.24435f));
        abdomen.addChild("facet77",ModelPartBuilder.create()
            .uv(32,86).cuboid(-3.0f,-7.0f,-5.0f,6,14,10,new Dilation(-1.5f,-3.5f,-2.5f)),ModelTransform.of(6.97f,0.21f,1f,-0.20944f,0.20944f,-0.24435f));
        abdomen.addChild("facet78",ModelPartBuilder.create()
            .uv(380,128).cuboid(-1.0f,-2.0f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f)),ModelTransform.of(-8.07f,0.31f,1f,-0.27925f,-0.13963f,0.20944f));
        abdomen.addChild("facet79",ModelPartBuilder.create()
            .uv(380,128).cuboid(-1.0f,-2.0f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f)),ModelTransform.of(8.07f,0.31f,1f,-0.27925f,0.13963f,-0.20944f));
        abdomen.addChild("facet80",ModelPartBuilder.create()
            .uv(300,52).cuboid(-3.0f,-7.0f,-5.0f,6,14,10,new Dilation(-1.5f,-3.5f,-2.5f)),ModelTransform.of(-6.65f,0.82f,5f,-0.20944f,-0.20944f,0.24435f));
        abdomen.addChild("facet81",ModelPartBuilder.create()
            .uv(300,52).cuboid(-3.0f,-7.0f,-5.0f,6,14,10,new Dilation(-1.5f,-3.5f,-2.5f)),ModelTransform.of(6.65f,0.82f,5f,-0.20944f,0.20944f,-0.24435f));
        abdomen.addChild("facet82",ModelPartBuilder.create()
            .uv(380,128).cuboid(-1.0f,-2.0f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f)),ModelTransform.of(-7.75f,0.92f,5f,-0.27925f,-0.13963f,0.20944f));
        abdomen.addChild("facet83",ModelPartBuilder.create()
            .uv(380,128).cuboid(-1.0f,-2.0f,-3.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f)),ModelTransform.of(7.75f,0.92f,5f,-0.27925f,0.13963f,-0.20944f));
        head.addChild("facet84",ModelPartBuilder.create()
            .uv(292,86).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(-5.91f,1.1f,-0.5f,-0.36652f,-0.19199f,-0.29671f));
        head.addChild("facet85",ModelPartBuilder.create()
            .uv(292,86).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(5.91f,1.1f,-0.5f,-0.36652f,0.19199f,0.29671f));
        head.addChild("facet86",ModelPartBuilder.create()
            .uv(472,110).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(-5.24f,3.25f,-3.52f,-0.41888f,-0.22689f,-0.2618f));
        head.addChild("facet87",ModelPartBuilder.create()
            .uv(472,110).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(5.24f,3.25f,-3.52f,-0.41888f,0.22689f,0.2618f));
        upper.addChild("facet88",ModelPartBuilder.create()
            .uv(76,110).cuboid(-4.0f,-4.0f,-4.0f,8,8,8,new Dilation(-2.0f,-2.0f,-1.96875f)),ModelTransform.of(2.23f,-0.04f,0f,0.0f,0.0f,-0.12217f));
        shin.addChild("facet89",ModelPartBuilder.create()
            .uv(364,110).cuboid(-5.0f,-4.0f,-4.0f,10,8,8,new Dilation(-2.5f,-2.0f,-1.96875f)),ModelTransform.of(3.68f,0.02f,0f,0.0f,0.0f,0.15708f));
        head.addChild("facet90",ModelPartBuilder.create()
            .uv(240,128).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(-1.13f,4.7f,-3.11f,-0.20944f,0.0f,-0.20944f));
        head.addChild("facet91",ModelPartBuilder.create()
            .uv(192,128).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(0.0f,5.2f,-3.11f,-0.20944f,0.0f,0.0f));
        head.addChild("facet92",ModelPartBuilder.create()
            .uv(240,128).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(1.13f,4.7f,-3.11f,-0.20944f,0.0f,0.20944f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(2.08f,-0.85f,-6.05f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(396,128).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(478,128).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.77f,-2.57f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(492,128).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.77f,-2.57f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2f; socket.yScale=2f; socket.zScale=1f;
        return model;
    }
}
