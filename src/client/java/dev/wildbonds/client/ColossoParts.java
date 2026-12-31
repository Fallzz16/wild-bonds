package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class ColossoParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(168,72).cuboid(-10.5f,-5.3f,-10.0f,21,17,30)
            .uv(0,176).cuboid(-9.0f,4f,-9.3f,18,10,29)
            .uv(280,132).cuboid(-14.5f,-5f,-12.0f,29,6,34)
            .uv(94,176).cuboid(-15.0f,-5.74f,-12.5f,30,3,35)
            .uv(104,215).cuboid(-13.5f,-8.2f,-11.0f,27,4,32)
            .uv(76,253).cuboid(-11.5f,-10.5f,-9.5f,23,5,29)
            .uv(0,72).cuboid(-18.0f,-16.31f,-20.18f,36,12,48,new Dilation(-9.0f,-3.0f,-12.0f))
            .uv(0,395).cuboid(-20.0f,-6.5f,19.49f,40,10,6,new Dilation(-10.0f,-2.46875f,-1.5f))
            .uv(0,347).cuboid(-14.0f,-15.27f,-1.4f,28,6,20,new Dilation(-7.0f,-1.5f,-5.0f)),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(272,253).cuboid(-8.0f,-5.0f,-10.0f,16,10,20,new Dilation(-4.0f,-2.5f,-5.0f)),ModelTransform.of(-11.12f,-8.55f,-5.68f,0.0f,0.0f,-0.54105f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(272,253).cuboid(-8.0f,-5.0f,-10.0f,16,10,20,new Dilation(-4.0f,-2.5f,-5.0f)),ModelTransform.of(11.12f,-8.55f,-5.68f,0.0f,0.0f,0.54105f));
        body.addChild("facet2",ModelPartBuilder.create()
            .uv(388,289).cuboid(-3.0f,-5.0f,-9.0f,6,10,18,new Dilation(-1.5f,-2.5f,-4.5f)),ModelTransform.of(-14.47f,-1.7f,-5.68f,0.0f,0.0f,-0.15708f));
        body.addChild("facet3",ModelPartBuilder.create()
            .uv(388,289).cuboid(-3.0f,-5.0f,-9.0f,6,10,18,new Dilation(-1.5f,-2.5f,-4.5f)),ModelTransform.of(14.47f,-1.7f,-5.68f,0.0f,0.0f,0.15708f));
        body.addChild("facet4",ModelPartBuilder.create()
            .uv(404,395).cuboid(-1.0f,-3.0f,-3.0f,2,6,6,new Dilation(-0.5f,-1.5f,-1.5f)),ModelTransform.of(-15.65f,-1.62f,-5.68f,0.7854f,0.0f,0.0f));
        body.addChild("facet5",ModelPartBuilder.create()
            .uv(404,395).cuboid(-1.0f,-3.0f,-3.0f,2,6,6,new Dilation(-0.5f,-1.5f,-1.5f)),ModelTransform.of(15.65f,-1.62f,-5.68f,0.7854f,0.0f,0.0f));
        root.addChild("stars",ModelPartBuilder.create()
            .uv(342,411).cuboid(-16.5f,-2.21f,-6.18f,1,1,1)
            .uv(342,411).cuboid(15.5f,-2.21f,-6.18f,1,1,1)
            .uv(342,411).cuboid(-16.5f,-2.21f,4.1f,1,1,1)
            .uv(342,411).cuboid(15.5f,-2.21f,4.1f,1,1,1)
            .uv(342,411).cuboid(-16.5f,-2.21f,14.38f,1,1,1)
            .uv(342,411).cuboid(15.5f,-2.21f,14.38f,1,1,1),ModelTransform.NONE);
        body.addChild("facet6",ModelPartBuilder.create()
            .uv(272,253).cuboid(-8.0f,-5.0f,-10.0f,16,10,20,new Dilation(-4.0f,-2.5f,-5.0f)),ModelTransform.of(-11.12f,-8.55f,4.6f,0.0f,0.0f,-0.54105f));
        body.addChild("facet7",ModelPartBuilder.create()
            .uv(272,253).cuboid(-8.0f,-5.0f,-10.0f,16,10,20,new Dilation(-4.0f,-2.5f,-5.0f)),ModelTransform.of(11.12f,-8.55f,4.6f,0.0f,0.0f,0.54105f));
        body.addChild("facet8",ModelPartBuilder.create()
            .uv(388,289).cuboid(-3.0f,-5.0f,-9.0f,6,10,18,new Dilation(-1.5f,-2.5f,-4.5f)),ModelTransform.of(-14.47f,-1.7f,4.6f,0.0f,0.0f,-0.15708f));
        body.addChild("facet9",ModelPartBuilder.create()
            .uv(388,289).cuboid(-3.0f,-5.0f,-9.0f,6,10,18,new Dilation(-1.5f,-2.5f,-4.5f)),ModelTransform.of(14.47f,-1.7f,4.6f,0.0f,0.0f,0.15708f));
        body.addChild("facet10",ModelPartBuilder.create()
            .uv(404,395).cuboid(-1.0f,-3.0f,-3.0f,2,6,6,new Dilation(-0.5f,-1.5f,-1.5f)),ModelTransform.of(-15.65f,-1.62f,4.6f,0.7854f,0.0f,0.0f));
        body.addChild("facet11",ModelPartBuilder.create()
            .uv(404,395).cuboid(-1.0f,-3.0f,-3.0f,2,6,6,new Dilation(-0.5f,-1.5f,-1.5f)),ModelTransform.of(15.65f,-1.62f,4.6f,0.7854f,0.0f,0.0f));
        body.addChild("facet12",ModelPartBuilder.create()
            .uv(272,253).cuboid(-8.0f,-5.0f,-10.0f,16,10,20,new Dilation(-4.0f,-2.5f,-5.0f)),ModelTransform.of(-11.12f,-8.55f,14.88f,0.0f,0.0f,-0.54105f));
        body.addChild("facet13",ModelPartBuilder.create()
            .uv(272,253).cuboid(-8.0f,-5.0f,-10.0f,16,10,20,new Dilation(-4.0f,-2.5f,-5.0f)),ModelTransform.of(11.12f,-8.55f,14.88f,0.0f,0.0f,0.54105f));
        body.addChild("facet14",ModelPartBuilder.create()
            .uv(388,289).cuboid(-3.0f,-5.0f,-9.0f,6,10,18,new Dilation(-1.5f,-2.5f,-4.5f)),ModelTransform.of(-14.47f,-1.7f,14.88f,0.0f,0.0f,-0.15708f));
        body.addChild("facet15",ModelPartBuilder.create()
            .uv(388,289).cuboid(-3.0f,-5.0f,-9.0f,6,10,18,new Dilation(-1.5f,-2.5f,-4.5f)),ModelTransform.of(14.47f,-1.7f,14.88f,0.0f,0.0f,0.15708f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(404,395).cuboid(-1.0f,-3.0f,-3.0f,2,6,6,new Dilation(-0.5f,-1.5f,-1.5f)),ModelTransform.of(-15.65f,-1.62f,14.88f,0.7854f,0.0f,0.0f));
        body.addChild("facet17",ModelPartBuilder.create()
            .uv(404,395).cuboid(-1.0f,-3.0f,-3.0f,2,6,6,new Dilation(-0.5f,-1.5f,-1.5f)),ModelTransform.of(15.65f,-1.62f,14.88f,0.7854f,0.0f,0.0f));
        body.addChild("facet18",ModelPartBuilder.create()
            .uv(0,319).cuboid(-15.0f,-6.0f,-8.0f,30,12,16,new Dilation(-7.5f,-3.0f,-4.0f)),ModelTransform.of(0f,-7.81f,18.33f,0.36652f,0.0f,0.0f));
        body.addChild("facet19",ModelPartBuilder.create()
            .uv(180,253).cuboid(-5.0f,-12.0f,-5.0f,10,24,10,new Dilation(-2.5f,-6.0f,-2.5f)),ModelTransform.of(0f,-17.0f,14f,-0.33161f,0.0f,0.0f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(220,395).cuboid(-4.0f,-3.0f,-4.0f,8,6,8,new Dilation(-2.0f,-1.5f,-2.0f)),ModelTransform.of(0.0f,-22.5f,15f,-0.33161f,0.0f,0.0f));
        body.addChild("facet21",ModelPartBuilder.create()
            .uv(52,411).cuboid(-3.0f,-2.0f,-3.0f,6,4,6,new Dilation(-1.5f,-1.0f,-1.5f)),ModelTransform.of(0.0f,-24.0f,15.42f,-0.33161f,0.0f,0.0f));
        body.addChild("facet22",ModelPartBuilder.create()
            .uv(96,347).cuboid(-4.0f,-9.0f,-4.0f,8,18,8,new Dilation(-2.0f,-4.5f,-2.0f)),ModelTransform.of(5f,-14.5f,13f,-0.33161f,0.0f,0.33161f));
        body.addChild("facet23",ModelPartBuilder.create()
            .uv(420,395).cuboid(-3.0f,-3.0f,-3.0f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.of(6.235f,-18.5f,14f,-0.33161f,0.0f,0.33161f));
        body.addChild("facet24",ModelPartBuilder.create()
            .uv(206,411).cuboid(-2.0f,-2.0f,-2.0f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.of(6.71f,-20.0f,14.42f,-0.33161f,0.0f,0.33161f));
        body.addChild("facet25",ModelPartBuilder.create()
            .uv(96,347).cuboid(-4.0f,-9.0f,-4.0f,8,18,8,new Dilation(-2.0f,-4.5f,-2.0f)),ModelTransform.of(-5f,-14.5f,13f,-0.33161f,0.0f,-0.33161f));
        body.addChild("facet26",ModelPartBuilder.create()
            .uv(420,395).cuboid(-3.0f,-3.0f,-3.0f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.of(-6.235f,-18.5f,14f,-0.33161f,0.0f,-0.33161f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(206,411).cuboid(-2.0f,-2.0f,-2.0f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.of(-6.71f,-20.0f,14.42f,-0.33161f,0.0f,-0.33161f));
        body.addChild("facet28",ModelPartBuilder.create()
            .uv(276,347).cuboid(-3.0f,-9.0f,-3.0f,6,18,6,new Dilation(-1.5f,-4.5f,-1.5f)),ModelTransform.of(8.4f,-12.1f,15.6f,-0.33161f,0.0f,0.57596f));
        body.addChild("facet29",ModelPartBuilder.create()
            .uv(76,411).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-0.96875f)),ModelTransform.of(10.545f,-16.1f,16.6f,-0.33161f,0.0f,0.57596f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(290,411).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(11.37f,-17.6f,17.02f,-0.33161f,0.0f,0.57596f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(276,347).cuboid(-3.0f,-9.0f,-3.0f,6,18,6,new Dilation(-1.5f,-4.5f,-1.5f)),ModelTransform.of(-8.4f,-12.1f,15.6f,-0.33161f,0.0f,-0.57596f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(76,411).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-0.96875f)),ModelTransform.of(-10.545f,-16.1f,16.6f,-0.33161f,0.0f,-0.57596f));
        body.addChild("facet33",ModelPartBuilder.create()
            .uv(290,411).cuboid(-1.0f,-2.0f,-1.0f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.of(-11.37f,-17.6f,17.02f,-0.33161f,0.0f,-0.57596f));
        var neck=root.addChild("neck",ModelPartBuilder.create()
            .uv(156,0).cuboid(-13.0f,-8.1f,-27.0f,26,26,38,new Dilation(-6.5f,-6.5f,-9.5f))
            .uv(224,176).cuboid(-14.0f,-9.44f,-17.0f,28,28,10,new Dilation(-7.0f,-7.0f,-2.5f)),ModelTransform.NONE);
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(284,0).cuboid(-17.0f,-26.38f,-20.0f,34,32,30,new Dilation(-8.5f,-8.0f,-7.5f))
            .uv(270,72).cuboid(-18.0f,-22.7f,-21.98f,36,12,32,new Dilation(-9.0f,-3.0f,-8.0f))
            .uv(344,253).cuboid(-11.0f,-23.72f,-19.65f,22,12,18,new Dilation(-5.5f,-3.0f,-4.5f))
            .uv(76,373).cuboid(-16.0f,-16.8f,-16.2f,32,12,8,new Dilation(-8.0f,-3.0f,-2.0f))
            .uv(128,347).cuboid(-5.0f,-14.5f,-19.73f,10,14,12,new Dilation(-2.5f,-3.5f,-3.0f))
            .uv(444,347).cuboid(-10.0f,-10.77f,-21.1f,20,10,12,new Dilation(-5.0f,-2.5f,-3.0f))
            .uv(332,373).cuboid(-11.0f,-5.92f,-20.31f,22,6,12,new Dilation(-5.5f,-1.5f,-3.0f))
            .uv(330,411).cuboid(-4.65f,-7.96f,-18.91f,4,2,2,new Dilation(-1.0f,-0.5f,-0.5f))
            .uv(330,411).cuboid(0.65f,-7.96f,-18.91f,4,2,2,new Dilation(-1.0f,-0.5f,-0.5f))
            .uv(0,289).cuboid(-14.0f,-5.4f,-21.89f,28,10,20,new Dilation(-7.0f,-2.5f,-5.0f))
            .uv(252,395).cuboid(-10.0f,-4.16f,-19.5f,20,6,8,new Dilation(-5.0f,-1.5f,-2.0f)),ModelTransform.NONE);
        head.addChild("facet34",ModelPartBuilder.create()
            .uv(444,395).cuboid(-8.0f,-3.0f,-3.0f,16,6,6,new Dilation(-4.0f,-1.5f,-1.5f)),ModelTransform.of(-4.78f,-14.1f,-14.06f,0.0f,0.0f,0.24435f));
        head.addChild("facet35",ModelPartBuilder.create()
            .uv(444,395).cuboid(-8.0f,-3.0f,-3.0f,16,6,6,new Dilation(-4.0f,-1.5f,-1.5f)),ModelTransform.of(4.78f,-14.1f,-14.06f,0.0f,0.0f,-0.24435f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        head.addChild("facet38",ModelPartBuilder.create()
            .uv(222,215).cuboid(-4.0f,-8.0f,-10.0f,8,16,20,new Dilation(-2.0f,-4.0f,-5.0f)),ModelTransform.of(-7.34f,-5.25f,-9.32f,0.0f,0.0f,-0.15708f));
        head.addChild("facet39",ModelPartBuilder.create()
            .uv(222,215).cuboid(-4.0f,-8.0f,-10.0f,8,16,20,new Dilation(-2.0f,-4.0f,-5.0f)),ModelTransform.of(7.34f,-5.25f,-9.32f,0.0f,0.0f,0.15708f));
        head.addChild("facet40",ModelPartBuilder.create()
            .uv(0,411).cuboid(-4.0f,-3.0f,-3.0f,8,6,6,new Dilation(-2.0f,-1.5f,-1.5f)),ModelTransform.of(0f,-3.23f,-17.34f,-0.24435f,0.0f,0.0f));
        var horn=root.addChild("horn",ModelPartBuilder.create()
            .uv(92,319).cuboid(-7.0f,-6.5f,-7.5f,14,14,14,new Dilation(-3.5f,-3.5f,-3.5f)),ModelTransform.NONE);
        horn.addChild("facet41",ModelPartBuilder.create()
            .uv(156,373).cuboid(-6.0f,-7.0f,-3.0f,12,14,6,new Dilation(-3.0f,-3.5f,-1.5f)),ModelTransform.of(0f,0.23f,-3.4f,-0.08727f,0.0f,0.0f));
        horn.addChild("facet42",ModelPartBuilder.create()
            .uv(148,319).cuboid(-5.0f,-6.0f,-8.0f,10,12,16,new Dilation(-2.5f,-3.0f,-4.0f)),ModelTransform.of(0f,0.38f,-7.52f,-0.15708f,0.0f,0.0f));
        horn.addChild("facet43",ModelPartBuilder.create()
            .uv(0,373).cuboid(-4.0f,-6.0f,-5.0f,8,12,10,new Dilation(-2.0f,-3.0f,-2.5f)),ModelTransform.of(0f,-2.33f,-12.84f,0.50615f,0.0f,0.0f));
        horn.addChild("facet44",ModelPartBuilder.create()
            .uv(192,373).cuboid(-3.0f,-7.0f,-3.0f,6,14,6,new Dilation(-1.5f,-3.5f,-1.5f)),ModelTransform.of(0f,-6.79f,-14.87f,0.27925f,0.0f,0.0f));
        horn.addChild("facet45",ModelPartBuilder.create()
            .uv(92,411).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(0f,-10.77f,-15.49f,0.15708f,0.0f,0.0f));
        var front=root.addChild("front",ModelPartBuilder.create()
            .uv(0,0).cuboid(-10.0f,-6.0f,-10.0f,20,52,20,new Dilation(-5.0f,-13.0f,-5.0f))
            .uv(406,72).cuboid(-12.0f,7.0f,-11.9f,24,20,24,new Dilation(-6.0f,-5.0f,-6.0f))
            .uv(278,215).cuboid(-13.0f,16.5f,-13.0f,26,10,26,new Dilation(-6.5f,-2.5f,-6.5f))
            .uv(200,319).cuboid(-12.0f,22.3f,-11.7f,24,4,24,new Dilation(-5.96875f,-1.0f,-6.0f))
            .uv(92,132).cuboid(-12.0f,20.5f,-12.44f,24,18,24,new Dilation(-6.0f,-4.5f,-6.0f))
            .uv(300,176).cuboid(-13.0f,29.5f,-15.0f,26,10,28,new Dilation(-6.5f,-2.5f,-7.0f)),ModelTransform.NONE);
        var frontRight=root.addChild("frontRight",ModelPartBuilder.create(),ModelTransform.of(-3.65f,35.03f,-6.31f,0f,0f,0f));
        frontRight.addChild("facet47",ModelPartBuilder.create()
            .uv(308,395).cuboid(-3.0f,-3.0f,-4.0f,6,6,8,new Dilation(-1.5f,-1.5f,-2.0f)),ModelTransform.of(0.0f,0.0f,-1.6f,-0.17453f,0.0f,0.0f));
        var frontMiddle=root.addChild("frontMiddle",ModelPartBuilder.create(),ModelTransform.of(0f,35.03f,-6.31f,0f,0f,0f));
        frontMiddle.addChild("facet49",ModelPartBuilder.create()
            .uv(308,395).cuboid(-3.0f,-3.0f,-4.0f,6,6,8,new Dilation(-1.5f,-1.5f,-2.0f)),ModelTransform.of(0f,0.0f,-1.6f,-0.17453f,0.0f,0.0f));
        var frontLeft=root.addChild("frontLeft",ModelPartBuilder.create(),ModelTransform.of(3.65f,35.03f,-6.31f,0f,0f,0f));
        frontLeft.addChild("facet51",ModelPartBuilder.create()
            .uv(308,395).cuboid(-3.0f,-3.0f,-4.0f,6,6,8,new Dilation(-1.5f,-1.5f,-2.0f)),ModelTransform.of(0.0f,0.0f,-1.6f,-0.17453f,0.0f,0.0f));
        root.addChild("hind",ModelPartBuilder.create()
            .uv(80,0).cuboid(-9.0f,-6.0f,-10.0f,18,52,20,new Dilation(-4.5f,-13.0f,-5.0f))
            .uv(0,132).cuboid(-11.0f,7.0f,-11.9f,22,20,24,new Dilation(-5.5f,-5.0f,-6.0f))
            .uv(382,215).cuboid(-12.0f,16.5f,-13.0f,24,10,26,new Dilation(-6.0f,-2.5f,-6.5f))
            .uv(296,319).cuboid(-11.0f,22.3f,-11.7f,22,4,24,new Dilation(-5.46875f,-1.0f,-6.0f))
            .uv(188,132).cuboid(-11.0f,20.5f,-12.44f,22,18,24,new Dilation(-5.5f,-4.5f,-6.0f))
            .uv(408,176).cuboid(-12.0f,29.5f,-15.0f,24,10,28,new Dilation(-6.0f,-2.5f,-7.0f)),ModelTransform.NONE);
        var hindRight=root.addChild("hindRight",ModelPartBuilder.create(),ModelTransform.of(-3.65f,35.03f,-6.31f,0f,0f,0f));
        hindRight.addChild("facet53",ModelPartBuilder.create()
            .uv(308,395).cuboid(-3.0f,-3.0f,-4.0f,6,6,8,new Dilation(-1.5f,-1.5f,-2.0f)),ModelTransform.of(0.0f,0.0f,-1.6f,-0.17453f,0.0f,0.0f));
        var hindMiddle=root.addChild("hindMiddle",ModelPartBuilder.create(),ModelTransform.of(0f,35.03f,-6.31f,0f,0f,0f));
        hindMiddle.addChild("facet55",ModelPartBuilder.create()
            .uv(308,395).cuboid(-3.0f,-3.0f,-4.0f,6,6,8,new Dilation(-1.5f,-1.5f,-2.0f)),ModelTransform.of(0f,0.0f,-1.6f,-0.17453f,0.0f,0.0f));
        var hindLeft=root.addChild("hindLeft",ModelPartBuilder.create(),ModelTransform.of(3.65f,35.03f,-6.31f,0f,0f,0f));
        hindLeft.addChild("facet57",ModelPartBuilder.create()
            .uv(308,395).cuboid(-3.0f,-3.0f,-4.0f,6,6,8,new Dilation(-1.5f,-1.5f,-2.0f)),ModelTransform.of(0.0f,0.0f,-1.6f,-0.17453f,0.0f,0.0f));
        front.addChild("facet58",ModelPartBuilder.create()
            .uv(0,253).cuboid(-11.0f,-10.0f,-8.0f,22,20,16,new Dilation(-5.5f,-5.0f,-4.0f)),ModelTransform.of(0f,14.0f,-3.58f,0.20944f,0.0f,0.0f));
        front.addChild("facet59",ModelPartBuilder.create()
            .uv(108,411).cuboid(-4.0f,-4.0f,-1.0f,8,8,2,new Dilation(-2.0f,-2.0f,-0.5f)),ModelTransform.of(0f,15.42f,-7.59f,0.15708f,0.0f,0.7854f));
        front.addChild("facet60",ModelPartBuilder.create()
            .uv(298,411).cuboid(-2.0f,-2.0f,-1.0f,4,4,2,new Dilation(-1.0f,-1.0f,-0.5f)),ModelTransform.of(0f,15.34f,-7.97f,0.15708f,0.0f,0.7854f));
        root.addChild("guard",ModelPartBuilder.create()
            .uv(0,215).cuboid(-13.0f,21.0f,-13.0f,26,12,26,new Dilation(-6.5f,-3.0f,-6.5f)),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(96,289).cuboid(-19.0f,-22.75f,-18.33f,38,6,24,new Dilation(-9.5f,-1.5f,-6.0f)),ModelTransform.NONE);
        var armor=root.addChild("armor",ModelPartBuilder.create(),ModelTransform.NONE);
        armor.addChild("facet61",ModelPartBuilder.create()
            .uv(406,132).cuboid(-4.0f,-9.0f,-11.0f,8,18,22,new Dilation(-2.0f,-4.5f,-5.5f)),ModelTransform.of(-14.65f,-4.5f,4.67f,0.0f,0.0f,-0.29671f));
        armor.addChild("facet62",ModelPartBuilder.create()
            .uv(406,132).cuboid(-4.0f,-9.0f,-11.0f,8,18,22,new Dilation(-2.0f,-4.5f,-5.5f)),ModelTransform.of(14.65f,-4.5f,4.67f,0.0f,0.0f,0.29671f));
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(300,347).cuboid(-18.0f,-15.43f,-13.9f,36,4,20,new Dilation(-8.96875f,-1.0f,-5.0f))
            .uv(400,373).cuboid(-8.0f,-15.43f,-11.9f,16,2,16,new Dilation(-4.0f,-0.5f,-4.0f))
            .uv(92,395).cuboid(-7.0f,-15.81f,-10.9f,14,2,14,new Dilation(-3.5f,-0.5f,-3.5f))
            .uv(310,411).cuboid(-3.0f,-16.73f,-9.9f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f))
            .uv(412,347).cuboid(-9.55f,-16.43f,-10.9f,2,10,14,new Dilation(-0.46875f,-2.5f,-3.5f))
            .uv(412,347).cuboid(7.55f,-16.43f,-10.9f,2,10,14,new Dilation(-0.46875f,-2.5f,-3.5f))
            .uv(464,373).cuboid(-9.9f,-17.43f,-5.9f,2,14,4,new Dilation(-0.5f,-3.46875f,-1.0f))
            .uv(464,373).cuboid(7.9f,-17.43f,-5.9f,2,14,4,new Dilation(-0.5f,-3.46875f,-1.0f))
            .uv(128,411).cuboid(-10.1f,-10.93f,-6.9f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(128,411).cuboid(8.1f,-10.93f,-6.9f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(28,411).cuboid(-9.88f,-16.21f,-1.4f,2,10,2,new Dilation(-0.5f,-2.5f,-0.5f))
            .uv(28,411).cuboid(7.88f,-16.21f,-1.4f,2,10,2,new Dilation(-0.5f,-2.5f,-0.5f)),ModelTransform.NONE);
        saddle.addChild("facet63",ModelPartBuilder.create()
            .uv(144,411).cuboid(-9.0f,-3.0f,-2.0f,18,6,4,new Dilation(-4.5f,-1.5f,-1.0f)),ModelTransform.of(0f,-14.68f,0.1f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet64",ModelPartBuilder.create()
            .uv(222,411).cuboid(-8.0f,-2.0f,-2.0f,16,4,4,new Dilation(-3.96875f,-1.0f,-1.0f)),ModelTransform.of(0f,-14.78f,-7.9f,0.24435f,0.0f,0.0f));
        body.addChild("facet65",ModelPartBuilder.create()
            .uv(172,347).cuboid(-7.0f,-6.0f,-7.0f,14,12,14,new Dilation(-3.5f,-3.0f,-3.5f)),ModelTransform.of(-9.72f,-8.01f,-7f,0.0f,0.0f,-0.36652f));
        body.addChild("facet66",ModelPartBuilder.create()
            .uv(172,347).cuboid(-7.0f,-6.0f,-7.0f,14,12,14,new Dilation(-3.5f,-3.0f,-3.5f)),ModelTransform.of(9.72f,-8.01f,-7f,0.0f,0.0f,0.36652f));
        body.addChild("facet67",ModelPartBuilder.create()
            .uv(148,395).cuboid(-5.0f,-2.0f,-6.0f,10,4,12,new Dilation(-2.5f,-1.0f,-3.0f)),ModelTransform.of(-9.42f,-10.84f,-7f,0.0f,0.0f,-0.36652f));
        body.addChild("facet68",ModelPartBuilder.create()
            .uv(148,395).cuboid(-5.0f,-2.0f,-6.0f,10,4,12,new Dilation(-2.5f,-1.0f,-3.0f)),ModelTransform.of(9.42f,-10.84f,-7f,0.0f,0.0f,0.36652f));
        body.addChild("facet69",ModelPartBuilder.create()
            .uv(220,289).cuboid(-7.0f,-6.0f,-9.0f,14,12,18,new Dilation(-3.5f,-3.0f,-4.5f)),ModelTransform.of(-10.76f,-7.81f,1.71f,0.0f,0.0f,-0.36652f));
        body.addChild("facet70",ModelPartBuilder.create()
            .uv(220,289).cuboid(-7.0f,-6.0f,-9.0f,14,12,18,new Dilation(-3.5f,-3.0f,-4.5f)),ModelTransform.of(10.76f,-7.81f,1.71f,0.0f,0.0f,0.36652f));
        body.addChild("facet71",ModelPartBuilder.create()
            .uv(216,373).cuboid(-5.0f,-2.0f,-8.0f,10,4,16,new Dilation(-2.5f,-1.0f,-4.0f)),ModelTransform.of(-10.46f,-10.64f,1.71f,0.0f,0.0f,-0.36652f));
        body.addChild("facet72",ModelPartBuilder.create()
            .uv(216,373).cuboid(-5.0f,-2.0f,-8.0f,10,4,16,new Dilation(-2.5f,-1.0f,-4.0f)),ModelTransform.of(10.46f,-10.64f,1.71f,0.0f,0.0f,0.36652f));
        body.addChild("facet73",ModelPartBuilder.create()
            .uv(220,289).cuboid(-7.0f,-6.0f,-9.0f,14,12,18,new Dilation(-3.5f,-3.0f,-4.5f)),ModelTransform.of(-10.42f,-7.29f,11.21f,0.0f,0.0f,-0.36652f));
        body.addChild("facet74",ModelPartBuilder.create()
            .uv(220,289).cuboid(-7.0f,-6.0f,-9.0f,14,12,18,new Dilation(-3.5f,-3.0f,-4.5f)),ModelTransform.of(10.42f,-7.29f,11.21f,0.0f,0.0f,0.36652f));
        body.addChild("facet75",ModelPartBuilder.create()
            .uv(216,373).cuboid(-5.0f,-2.0f,-8.0f,10,4,16,new Dilation(-2.5f,-1.0f,-4.0f)),ModelTransform.of(-10.12f,-10.12f,11.21f,0.0f,0.0f,-0.36652f));
        body.addChild("facet76",ModelPartBuilder.create()
            .uv(216,373).cuboid(-5.0f,-2.0f,-8.0f,10,4,16,new Dilation(-2.5f,-1.0f,-4.0f)),ModelTransform.of(10.12f,-10.12f,11.21f,0.0f,0.0f,0.36652f));
        horn.addChild("facet77",ModelPartBuilder.create()
            .uv(36,373).cuboid(-7.0f,-8.0f,-3.0f,14,16,6,new Dilation(-3.46875f,-4.0f,-1.5f)),ModelTransform.of(0f,-0.05f,-4.61f,-0.20944f,0.0f,0.0f));
        horn.addChild("facet78",ModelPartBuilder.create()
            .uv(268,373).cuboid(-5.0f,-7.0f,-3.0f,10,14,6,new Dilation(-2.46875f,-3.5f,-1.5f)),ModelTransform.of(0f,-2.34f,-10.61f,0.36652f,0.0f,0.0f));
        horn.addChild("facet79",ModelPartBuilder.create()
            .uv(192,395).cuboid(-3.0f,-4.0f,-4.0f,6,8,8,new Dilation(-1.46875f,-2.0f,-2.0f)),ModelTransform.of(0f,-10.32f,-14.21f,0.55851f,0.0f,0.0f));
        horn.addChild("facet80",ModelPartBuilder.create()
            .uv(36,411).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(0f,-12.77f,-12.65f,0.68068f,0.0f,0.0f));
        head.addChild("facet81",ModelPartBuilder.create()
            .uv(228,347).cuboid(-5.0f,-6.0f,-7.0f,10,12,14,new Dilation(-2.5f,-3.0f,-3.5f)),ModelTransform.of(-7.32f,-16.29f,-10.48f,-0.15708f,0.0f,-0.22689f));
        head.addChild("facet82",ModelPartBuilder.create()
            .uv(228,347).cuboid(-5.0f,-6.0f,-7.0f,10,12,14,new Dilation(-2.5f,-3.0f,-3.5f)),ModelTransform.of(7.32f,-16.29f,-10.48f,-0.15708f,0.0f,0.22689f));
        body.addChild("facet83",ModelPartBuilder.create()
            .uv(284,289).cuboid(-4.0f,-6.0f,-9.0f,8,12,18,new Dilation(-2.0f,-3.0f,-4.5f)),ModelTransform.of(-10.9f,-3.1f,-6.8f,-0.31416f,-0.15708f,-0.22689f));
        body.addChild("facet84",ModelPartBuilder.create()
            .uv(284,289).cuboid(-4.0f,-6.0f,-9.0f,8,12,18,new Dilation(-2.0f,-3.0f,-4.5f)),ModelTransform.of(10.9f,-3.1f,-6.8f,-0.31416f,0.15708f,0.22689f));
        body.addChild("facet85",ModelPartBuilder.create()
            .uv(336,395).cuboid(-1.0f,-2.0f,-5.0f,2,4,10,new Dilation(-0.5f,-1.0f,-2.5f)),ModelTransform.of(-12.7f,-3.2f,-6.3f,-0.31416f,-0.13963f,-0.20944f));
        body.addChild("facet86",ModelPartBuilder.create()
            .uv(336,395).cuboid(-1.0f,-2.0f,-5.0f,2,4,10,new Dilation(-0.5f,-1.0f,-2.5f)),ModelTransform.of(12.7f,-3.2f,-6.3f,-0.31416f,0.13963f,0.20944f));
        body.addChild("facet87",ModelPartBuilder.create()
            .uv(336,289).cuboid(-4.0f,-6.0f,-9.0f,8,12,18,new Dilation(-2.0f,-3.0f,-4.5f)),ModelTransform.of(-10.69f,-0.26f,-5.34f,-0.31416f,-0.15708f,-0.08727f));
        body.addChild("facet88",ModelPartBuilder.create()
            .uv(336,289).cuboid(-4.0f,-6.0f,-9.0f,8,12,18,new Dilation(-2.0f,-3.0f,-4.5f)),ModelTransform.of(10.69f,-0.26f,-5.34f,-0.31416f,0.15708f,0.08727f));
        body.addChild("facet89",ModelPartBuilder.create()
            .uv(336,395).cuboid(-1.0f,-2.0f,-5.0f,2,4,10,new Dilation(-0.5f,-1.0f,-2.5f)),ModelTransform.of(-12.48f,-0.4f,-4.84f,-0.31416f,-0.13963f,-0.20944f));
        body.addChild("facet90",ModelPartBuilder.create()
            .uv(336,395).cuboid(-1.0f,-2.0f,-5.0f,2,4,10,new Dilation(-0.5f,-1.0f,-2.5f)),ModelTransform.of(12.48f,-0.4f,-4.84f,-0.31416f,0.13963f,0.20944f));
        body.addChild("facet91",ModelPartBuilder.create()
            .uv(284,289).cuboid(-4.0f,-6.0f,-9.0f,8,12,18,new Dilation(-2.0f,-3.0f,-4.5f)),ModelTransform.of(-10.48f,2.58f,-3.88f,-0.31416f,-0.15708f,0.05236f));
        body.addChild("facet92",ModelPartBuilder.create()
            .uv(284,289).cuboid(-4.0f,-6.0f,-9.0f,8,12,18,new Dilation(-2.0f,-3.0f,-4.5f)),ModelTransform.of(10.48f,2.58f,-3.88f,-0.31416f,0.15708f,-0.05236f));
        body.addChild("facet93",ModelPartBuilder.create()
            .uv(336,395).cuboid(-1.0f,-2.0f,-5.0f,2,4,10,new Dilation(-0.5f,-1.0f,-2.5f)),ModelTransform.of(-12.26f,2.4f,-3.38f,-0.31416f,-0.13963f,-0.20944f));
        body.addChild("facet94",ModelPartBuilder.create()
            .uv(336,395).cuboid(-1.0f,-2.0f,-5.0f,2,4,10,new Dilation(-0.5f,-1.0f,-2.5f)),ModelTransform.of(12.26f,2.4f,-3.38f,-0.31416f,0.13963f,0.20944f));
        head.addChild("facet95",ModelPartBuilder.create()
            .uv(388,319).cuboid(-3.0f,-7.0f,-7.0f,6,14,14,new Dilation(-1.5f,-3.5f,-3.5f)),ModelTransform.of(-10.19f,-9.55f,-7.33f,0.19199f,-0.13963f,-0.15708f));
        head.addChild("facet96",ModelPartBuilder.create()
            .uv(388,319).cuboid(-3.0f,-7.0f,-7.0f,6,14,14,new Dilation(-1.5f,-3.5f,-3.5f)),ModelTransform.of(10.19f,-9.55f,-7.33f,0.19199f,0.13963f,0.15708f));
        head.addChild("facet97",ModelPartBuilder.create()
            .uv(476,373).cuboid(-2.0f,-4.0f,-5.0f,4,8,10,new Dilation(-1.0f,-2.0f,-2.5f)),ModelTransform.of(-11.2f,-8.34f,-6.29f,0.29671f,-0.15708f,-0.20944f));
        head.addChild("facet98",ModelPartBuilder.create()
            .uv(476,373).cuboid(-2.0f,-4.0f,-5.0f,4,8,10,new Dilation(-1.0f,-2.0f,-2.5f)),ModelTransform.of(11.2f,-8.34f,-6.29f,0.29671f,0.15708f,0.20944f));
        neck.addChild("facet99",ModelPartBuilder.create()
            .uv(220,253).cuboid(-3.0f,-7.0f,-10.0f,6,14,20,new Dilation(-1.5f,-3.5f,-5.0f)),ModelTransform.of(-5.76f,4.37f,-8f,0.27925f,-0.10472f,-0.19199f));
        neck.addChild("facet100",ModelPartBuilder.create()
            .uv(220,253).cuboid(-3.0f,-7.0f,-10.0f,6,14,20,new Dilation(-1.5f,-3.5f,-5.0f)),ModelTransform.of(5.76f,4.37f,-8f,0.27925f,0.10472f,0.19199f));
        front.addChild("facet101",ModelPartBuilder.create()
            .uv(360,395).cuboid(-9.0f,-5.0f,-2.0f,18,10,4,new Dilation(-4.5f,-2.5f,-1.0f)),ModelTransform.of(0f,12.3f,-4.89f,0.15708f,0.0f,0.0f));
        front.addChild("facet102",ModelPartBuilder.create()
            .uv(360,395).cuboid(-9.0f,-5.0f,-2.0f,18,10,4,new Dilation(-4.46875f,-2.5f,-1.0f)),ModelTransform.of(0f,16.3f,-4.89f,0.15708f,0.0f,0.0f));
        front.addChild("facet103",ModelPartBuilder.create()
            .uv(360,395).cuboid(-9.0f,-5.0f,-2.0f,18,10,4,new Dilation(-4.5f,-2.5f,-1.0f)),ModelTransform.of(0f,20.3f,-4.89f,0.15708f,0.0f,0.0f));
        body.addChild("facet104",ModelPartBuilder.create()
            .uv(300,373).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(-10.73f,-2.9f,4f,0.13963f,-0.10472f,-0.41888f));
        body.addChild("facet105",ModelPartBuilder.create()
            .uv(300,373).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(10.73f,-2.9f,4f,0.13963f,0.10472f,0.41888f));
        body.addChild("facet106",ModelPartBuilder.create()
            .uv(300,373).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(-10.73f,-2.33f,9f,0.13963f,-0.10472f,-0.41888f));
        body.addChild("facet107",ModelPartBuilder.create()
            .uv(300,373).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(10.73f,-2.33f,9f,0.13963f,0.10472f,0.41888f));
        body.addChild("facet108",ModelPartBuilder.create()
            .uv(300,373).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(-10.73f,-1.76f,14f,0.13963f,-0.10472f,-0.41888f));
        body.addChild("facet109",ModelPartBuilder.create()
            .uv(300,373).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(10.73f,-1.76f,14f,0.13963f,0.10472f,0.41888f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(4.99f,-10.92f,-14.24f,0f,0f,-0.15708f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(188,411).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(262,411).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.845f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(276,411).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.845f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=4f; socket.yScale=2f; socket.zScale=1f;
        return model;
    }
}
