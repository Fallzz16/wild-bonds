package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class UrsabrasaParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-15.0f,-3.0f,-21.5f,30,28,48,new Dilation(-7.5f,-7.0f,-12.0f))
            .uv(156,0).cuboid(-16.0f,-4.0f,-20.0f,32,28,24,new Dilation(-8.0f,-7.0f,-6.0f))
            .uv(0,76).cuboid(-13.0f,9.0f,-21.0f,26,12,34,new Dilation(-6.5f,-2.96875f,-8.5f))
            .uv(268,0).cuboid(-12.0f,-1.0f,-19.0f,24,12,38,new Dilation(-6.0f,-3.0f,-9.46875f)),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(248,76).cuboid(-3.0f,-9.0f,-12.0f,6,18,24,new Dilation(-1.5f,-4.5f,-6.0f)),ModelTransform.of(-7f,9.5f,7f,0.17453f,0.0f,-0.12217f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(248,76).cuboid(-3.0f,-9.0f,-12.0f,6,18,24,new Dilation(-1.5f,-4.5f,-6.0f)),ModelTransform.of(7f,9.5f,7f,0.17453f,0.0f,0.12217f));
        body.addChild("facet2",ModelPartBuilder.create()
            .uv(120,76).cuboid(-6.0f,-11.0f,-11.0f,12,22,22,new Dilation(-3.0f,-5.5f,-5.5f)),ModelTransform.of(-6.2f,6.7f,-8.25f,0.20944f,0.0f,0.29671f));
        body.addChild("facet3",ModelPartBuilder.create()
            .uv(120,76).cuboid(-6.0f,-11.0f,-11.0f,12,22,22,new Dilation(-3.0f,-5.5f,-5.5f)),ModelTransform.of(6.2f,6.7f,-8.25f,0.20944f,0.0f,-0.29671f));
        body.addChild("facet4",ModelPartBuilder.create()
            .uv(368,76).cuboid(-3.0f,-9.0f,-10.0f,6,18,20,new Dilation(-1.5f,-4.5f,-5.0f)),ModelTransform.of(-6.88f,5.38f,-9.1f,0.2618f,0.0f,0.36652f));
        body.addChild("facet5",ModelPartBuilder.create()
            .uv(368,76).cuboid(-3.0f,-9.0f,-10.0f,6,18,20,new Dilation(-1.5f,-4.5f,-5.0f)),ModelTransform.of(6.88f,5.38f,-9.1f,0.2618f,0.0f,-0.36652f));
        body.addChild("facet6",ModelPartBuilder.create()
            .uv(308,76).cuboid(-4.0f,-9.0f,-11.0f,8,18,22,new Dilation(-2.0f,-4.5f,-5.5f)),ModelTransform.of(-7.88f,5.5f,-7.86f,0.20944f,0.0f,0.29671f));
        body.addChild("facet7",ModelPartBuilder.create()
            .uv(308,76).cuboid(-4.0f,-9.0f,-11.0f,8,18,22,new Dilation(-2.0f,-4.5f,-5.5f)),ModelTransform.of(7.88f,5.5f,-7.86f,0.20944f,0.0f,-0.29671f));
        body.addChild("facet8",ModelPartBuilder.create()
            .uv(396,122).cuboid(-3.0f,-9.0f,-3.0f,6,18,6,new Dilation(-1.5f,-4.5f,-1.5f)),ModelTransform.of(-7.63f,0.5f,-11.5f,-0.47124f,0.0f,-0.38397f));
        body.addChild("facet9",ModelPartBuilder.create()
            .uv(396,122).cuboid(-3.0f,-9.0f,-3.0f,6,18,6,new Dilation(-1.5f,-4.5f,-1.5f)),ModelTransform.of(7.63f,0.5f,-11.5f,-0.47124f,0.0f,0.38397f));
        body.addChild("facet10",ModelPartBuilder.create()
            .uv(248,202).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(-8.76f,-3.76f,-10.18f,-0.47124f,0.0f,-0.38397f));
        body.addChild("facet11",ModelPartBuilder.create()
            .uv(248,202).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(8.76f,-3.76f,-10.18f,-0.47124f,0.0f,0.38397f));
        var stars=root.addChild("stars",ModelPartBuilder.create(),ModelTransform.NONE);
        stars.addChild("facet12",ModelPartBuilder.create()
            .uv(164,218).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(-9.14f,-4.94f,-9.84f,-0.47124f,0.0f,-0.38397f));
        stars.addChild("facet13",ModelPartBuilder.create()
            .uv(164,218).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(9.14f,-4.94f,-9.84f,-0.47124f,0.0f,0.38397f));
        body.addChild("facet14",ModelPartBuilder.create()
            .uv(388,158).cuboid(-3.0f,-7.0f,-3.0f,6,14,6,new Dilation(-1.5f,-3.5f,-1.5f)),ModelTransform.of(-7.63f,0.5f,-7f,-0.47124f,0.0f,-0.38397f));
        body.addChild("facet15",ModelPartBuilder.create()
            .uv(388,158).cuboid(-3.0f,-7.0f,-3.0f,6,14,6,new Dilation(-1.5f,-3.5f,-1.5f)),ModelTransform.of(7.63f,0.5f,-7f,-0.47124f,0.0f,0.38397f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(248,202).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(-8.76f,-2.76f,-5.68f,-0.47124f,0.0f,-0.38397f));
        body.addChild("facet17",ModelPartBuilder.create()
            .uv(248,202).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(8.76f,-2.76f,-5.68f,-0.47124f,0.0f,0.38397f));
        stars.addChild("facet18",ModelPartBuilder.create()
            .uv(164,218).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(-9.14f,-3.94f,-5.34f,-0.47124f,0.0f,-0.38397f));
        stars.addChild("facet19",ModelPartBuilder.create()
            .uv(164,218).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(9.14f,-3.94f,-5.34f,-0.47124f,0.0f,0.38397f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(120,182).cuboid(-2.0f,-6.0f,-3.0f,4,12,6,new Dilation(-1.0f,-3.0f,-1.5f)),ModelTransform.of(-7.63f,2.0f,-3f,-0.47124f,0.0f,-0.38397f));
        body.addChild("facet21",ModelPartBuilder.create()
            .uv(120,182).cuboid(-2.0f,-6.0f,-3.0f,4,12,6,new Dilation(-1.0f,-3.0f,-1.5f)),ModelTransform.of(7.63f,2.0f,-3f,-0.47124f,0.0f,0.38397f));
        body.addChild("facet22",ModelPartBuilder.create()
            .uv(264,202).cuboid(-1.0f,-3.0f,-2.0f,2,6,4,new Dilation(-0.5f,-1.5f,-1.0f)),ModelTransform.of(-8.76f,-0.76f,-1.68f,-0.47124f,0.0f,-0.38397f));
        body.addChild("facet23",ModelPartBuilder.create()
            .uv(264,202).cuboid(-1.0f,-3.0f,-2.0f,2,6,4,new Dilation(-0.5f,-1.5f,-1.0f)),ModelTransform.of(8.76f,-0.76f,-1.68f,-0.47124f,0.0f,0.38397f));
        stars.addChild("facet24",ModelPartBuilder.create()
            .uv(164,218).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(-9.14f,-1.94f,-1.34f,-0.47124f,0.0f,-0.38397f));
        stars.addChild("facet25",ModelPartBuilder.create()
            .uv(164,218).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(9.14f,-1.94f,-1.34f,-0.47124f,0.0f,0.38397f));
        body.addChild("facet26",ModelPartBuilder.create()
            .uv(412,158).cuboid(-3.0f,-6.0f,-4.0f,6,12,8,new Dilation(-1.46875f,-3.0f,-2.0f)),ModelTransform.of(0f,3.0f,7f,-0.5236f,0.0f,0.0f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(264,202).cuboid(-1.0f,-3.0f,-2.0f,2,6,4,new Dilation(-0.5f,-1.5f,-1.0f)),ModelTransform.of(0f,0.0f,8.6f,-0.61087f,0.0f,0.0f));
        body.addChild("facet28",ModelPartBuilder.create()
            .uv(420,122).cuboid(-3.0f,-8.0f,-4.0f,6,16,8,new Dilation(-1.5f,-4.0f,-2.0f)),ModelTransform.of(0f,2.0f,10f,-0.5236f,0.0f,0.0f));
        body.addChild("facet29",ModelPartBuilder.create()
            .uv(264,202).cuboid(-1.0f,-3.0f,-2.0f,2,6,4,new Dilation(-0.5f,-1.5f,-1.0f)),ModelTransform.of(0f,-2.0f,11.6f,-0.61087f,0.0f,0.0f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(308,158).cuboid(-3.0f,-7.0f,-4.0f,6,14,8,new Dilation(-1.46875f,-3.5f,-2.0f)),ModelTransform.of(0f,2.5f,13f,-0.5236f,0.0f,0.0f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(264,202).cuboid(-1.0f,-3.0f,-2.0f,2,6,4,new Dilation(-0.5f,-1.5f,-1.0f)),ModelTransform.of(0f,-1.0f,14.6f,-0.61087f,0.0f,0.0f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(292,182).cuboid(-4.0f,-4.0f,-4.0f,8,8,8,new Dilation(-2.0f,-2.0f,-2.0f)),ModelTransform.of(0f,8.0f,15.1f,0.34907f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(0,122).cuboid(-10.0f,-8.9f,-9.0f,20,18,18,new Dilation(-5.0f,-4.5f,-4.5f))
            .uv(448,122).cuboid(-9.0f,-6.1f,-8.5f,18,14,10,new Dilation(-4.5f,-3.5f,-2.5f))
            .uv(324,182).cuboid(-8.0f,-6.1f,-8.9f,16,6,10,new Dilation(-4.0f,-1.5f,-2.5f))
            .uv(450,202).cuboid(-6.13f,-3.92f,-6.8f,6,6,2,new Dilation(-1.5f,-1.5f,-0.5f))
            .uv(450,202).cuboid(0.13f,-3.92f,-6.8f,6,6,2,new Dilation(-1.5f,-1.5f,-0.5f))
            .uv(440,158).cuboid(-6.0f,-2.9f,-11.0f,12,10,10,new Dilation(-3.0f,-2.46875f,-2.5f))
            .uv(276,202).cuboid(-6.0f,-1.34f,-10.0f,12,6,4,new Dilation(-2.96875f,-1.5f,-1.0f))
            .uv(152,218).cuboid(-2.46f,0.43f,-9.7f,2,2,2,new Dilation(-0.5f,-0.5f,-0.5f))
            .uv(152,218).cuboid(0.46f,0.43f,-9.7f,2,2,2,new Dilation(-0.5f,-0.5f,-0.5f))
            .uv(168,202).cuboid(-5.0f,2.4f,-10.76f,10,4,8,new Dilation(-2.5f,-1.0f,-2.0f)),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create()
            .uv(466,202).cuboid(-6.13f,-6.9f,-1.02f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.NONE);
        earR.addChild("facet33",ModelPartBuilder.create()
            .uv(128,202).cuboid(-3.0f,-4.0f,-3.0f,6,8,6,new Dilation(-1.5f,-2.0f,-1.5f)),ModelTransform.of(-3.8f,-4.1f,1.96f,0.0f,0.0f,-0.33161f));
        var earL=root.addChild("earL",ModelPartBuilder.create()
            .uv(466,202).cuboid(2.13f,-6.9f,-1.02f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.NONE);
        earL.addChild("facet34",ModelPartBuilder.create()
            .uv(128,202).cuboid(-3.0f,-4.0f,-3.0f,6,8,6,new Dilation(-1.5f,-2.0f,-1.5f)),ModelTransform.of(3.8f,-4.1f,1.96f,0.0f,0.0f,0.33161f));
        head.addChild("facet35",ModelPartBuilder.create()
            .uv(0,182).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(-4.64f,0.9f,-2f,0.24435f,0.0f,-0.2618f));
        head.addChild("facet36",ModelPartBuilder.create()
            .uv(0,182).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(4.64f,0.9f,-2f,0.24435f,0.0f,0.2618f));
        head.addChild("facet37",ModelPartBuilder.create()
            .uv(80,218).cuboid(-4.0f,-2.0f,-1.0f,8,4,2,new Dilation(-2.0f,-1.0f,-0.5f)),ModelTransform.of(-2.77f,-3.15f,-6.14f,0.0f,0.0f,0.29671f));
        head.addChild("facet38",ModelPartBuilder.create()
            .uv(80,218).cuboid(-4.0f,-2.0f,-1.0f,8,4,2,new Dilation(-2.0f,-1.0f,-0.5f)),ModelTransform.of(2.77f,-3.15f,-6.14f,0.0f,0.0f,-0.29671f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        head.addChild("facet39",ModelPartBuilder.create()
            .uv(376,182).cuboid(-3.0f,-3.0f,-5.0f,6,6,10,new Dilation(-1.5f,-1.5f,-2.5f)),ModelTransform.of(-4.21f,3.6f,-6f,0.0f,-0.29671f,0.0f));
        head.addChild("facet40",ModelPartBuilder.create()
            .uv(376,182).cuboid(-3.0f,-3.0f,-5.0f,6,6,10,new Dilation(-1.5f,-1.5f,-2.5f)),ModelTransform.of(4.21f,3.6f,-6f,0.0f,0.29671f,0.0f));
        head.addChild("facet41",ModelPartBuilder.create()
            .uv(408,182).cuboid(-3.0f,-5.0f,-3.0f,6,10,6,new Dilation(-1.5f,-2.5f,-1.5f)),ModelTransform.of(-5.46f,2.78f,-8.03f,0.15708f,0.0f,-0.47124f));
        head.addChild("facet42",ModelPartBuilder.create()
            .uv(408,182).cuboid(-3.0f,-5.0f,-3.0f,6,10,6,new Dilation(-1.5f,-2.5f,-1.5f)),ModelTransform.of(5.46f,2.78f,-8.03f,0.15708f,0.0f,0.47124f));
        head.addChild("facet43",ModelPartBuilder.create()
            .uv(152,202).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(-6.65f,-0.5f,-8.35f,-0.05236f,0.0f,-0.19199f));
        head.addChild("facet44",ModelPartBuilder.create()
            .uv(152,202).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(6.65f,-0.5f,-8.35f,-0.05236f,0.0f,0.19199f));
        head.addChild("facet45",ModelPartBuilder.create()
            .uv(482,202).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(-6.74f,-3.5f,-7.82f,-0.31416f,0.0f,0.12217f));
        head.addChild("facet46",ModelPartBuilder.create()
            .uv(482,202).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(6.74f,-3.5f,-7.82f,-0.31416f,0.0f,-0.12217f));
        var jewels=root.addChild("jewels",ModelPartBuilder.create(),ModelTransform.NONE);
        jewels.addChild("facet47",ModelPartBuilder.create()
            .uv(160,218).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(-5.73f,2.18f,-9.37f,0.15708f,0.0f,-0.47124f));
        jewels.addChild("facet48",ModelPartBuilder.create()
            .uv(160,218).cuboid(-0.5f,-1.5f,-0.5f,1,3,1),ModelTransform.of(5.73f,2.18f,-9.37f,0.15708f,0.0f,0.47124f));
        var front=root.addChild("front",ModelPartBuilder.create()
            .uv(176,122).cuboid(-6.0f,-5.0f,-6.2f,12,16,14,new Dilation(-3.0f,-4.0f,-3.5f))
            .uv(0,158).cuboid(-6.0f,2.5f,-6.2f,12,10,14,new Dilation(-2.96875f,-2.5f,-3.46875f))
            .uv(32,182).cuboid(-7.0f,3.9f,-6.45f,14,6,14,new Dilation(-3.46875f,-1.5f,-3.5f))
            .uv(100,218).cuboid(-6.0f,7.14f,-4.43f,12,2,4,new Dilation(-3.0f,-0.5f,-1.0f))
            .uv(204,202).cuboid(-7.0f,6.16f,-6.09f,14,4,8,new Dilation(-3.5f,-1.0f,-2.0f))
            .uv(308,202).cuboid(-4.0f,8.71f,-2.63f,8,2,8,new Dilation(-2.0f,-0.5f,-2.0f)),ModelTransform.NONE);
        root.addChild("frontRight",ModelPartBuilder.create()
            .uv(340,202).cuboid(-1.0f,-2.0f,-4.2f,2,4,6,new Dilation(-0.5f,-0.96875f,-1.5f)),ModelTransform.of(-2f,9.0f,-1.9f,0f,0f,0f));
        root.addChild("frontMiddle",ModelPartBuilder.create()
            .uv(340,202).cuboid(-1.0f,-2.0f,-4.2f,2,4,6,new Dilation(-0.5f,-0.96875f,-1.5f)),ModelTransform.of(0f,9.0f,-1.9f,0f,0f,0f));
        root.addChild("frontLeft",ModelPartBuilder.create()
            .uv(340,202).cuboid(-1.0f,-2.0f,-4.2f,2,4,6,new Dilation(-0.5f,-0.96875f,-1.5f)),ModelTransform.of(2f,9.0f,-1.9f,0f,0f,0f));
        root.addChild("hind",ModelPartBuilder.create()
            .uv(176,122).cuboid(-6.0f,-5.0f,-5.3f,12,16,14,new Dilation(-3.0f,-4.0f,-3.5f))
            .uv(0,158).cuboid(-6.0f,2.5f,-5.3f,12,10,14,new Dilation(-2.96875f,-2.5f,-3.46875f))
            .uv(32,182).cuboid(-7.0f,3.9f,-5.55f,14,6,14,new Dilation(-3.5f,-1.5f,-3.5f))
            .uv(100,218).cuboid(-6.0f,7.14f,-3.53f,12,2,4,new Dilation(-3.0f,-0.5f,-1.0f)),ModelTransform.NONE);
        root.addChild("hindRight",ModelPartBuilder.create()
            .uv(340,202).cuboid(-1.0f,-2.0f,-4.2f,2,4,6,new Dilation(-0.5f,-0.96875f,-1.5f)),ModelTransform.of(-2f,9.0f,-1.0f,0f,0f,0f));
        root.addChild("hindMiddle",ModelPartBuilder.create()
            .uv(340,202).cuboid(-1.0f,-2.0f,-4.2f,2,4,6,new Dilation(-0.5f,-0.96875f,-1.5f)),ModelTransform.of(0f,9.0f,-1.0f,0f,0f,0f));
        root.addChild("hindLeft",ModelPartBuilder.create()
            .uv(340,202).cuboid(-1.0f,-2.0f,-4.2f,2,4,6,new Dilation(-0.5f,-0.96875f,-1.5f)),ModelTransform.of(2f,9.0f,-1.0f,0f,0f,0f));
        front.addChild("facet55",ModelPartBuilder.create()
            .uv(336,122).cuboid(-7.0f,-5.0f,-8.0f,14,10,16,new Dilation(-3.5f,-2.5f,-4.0f)),ModelTransform.of(0f,2.6f,0.52f,0.15708f,0.0f,0.0f));
        front.addChild("facet56",ModelPartBuilder.create()
            .uv(140,182).cuboid(-7.0f,-1.0f,-8.0f,14,2,16,new Dilation(-3.46875f,-0.5f,-4.0f)),ModelTransform.of(0f,3.5f,0.6f,0.15708f,0.0f,0.0f));
        root.addChild("armor",ModelPartBuilder.create()
            .uv(392,0).cuboid(-11.07f,-0.5f,-9.3f,6,18,30,new Dilation(-1.5f,-4.46875f,-7.5f))
            .uv(392,0).cuboid(5.07f,-0.5f,-9.3f,6,18,30,new Dilation(-1.5f,-4.46875f,-7.5f)),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(432,182).cuboid(-8.0f,-6.4f,-8.95f,16,4,12,new Dilation(-3.96875f,-1.0f,-3.0f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(52,158).cuboid(-8.0f,0.7f,-8.1f,16,6,18,new Dilation(-4.0f,-1.5f,-4.5f)),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(120,158).cuboid(-16.0f,0.27f,-11.93f,32,4,20,new Dilation(-7.96875f,-1.0f,-5.0f))
            .uv(200,182).cuboid(-8.0f,0.27f,-9.93f,16,2,16,new Dilation(-4.0f,-0.5f,-4.0f))
            .uv(0,202).cuboid(-7.0f,-0.11f,-8.93f,14,2,14,new Dilation(-3.5f,-0.5f,-3.5f))
            .uv(132,218).cuboid(-3.0f,-1.03f,-7.93f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f))
            .uv(228,122).cuboid(-8.55f,-1.73f,-8.93f,2,14,14,new Dilation(-0.46875f,-3.5f,-3.5f))
            .uv(228,122).cuboid(6.55f,-1.73f,-8.93f,2,14,14,new Dilation(-0.46875f,-3.5f,-3.5f))
            .uv(336,158).cuboid(-8.9f,-2.73f,-3.93f,2,18,4,new Dilation(-0.5f,-4.46875f,-1.0f))
            .uv(336,158).cuboid(6.9f,-2.73f,-3.93f,2,18,4,new Dilation(-0.5f,-4.46875f,-1.0f))
            .uv(356,202).cuboid(-9.1f,6.77f,-4.93f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(356,202).cuboid(7.1f,6.77f,-4.93f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(56,202).cuboid(-8.88f,-1.51f,0.57f,2,14,2,new Dilation(-0.5f,-3.5f,-0.5f))
            .uv(56,202).cuboid(6.88f,-1.51f,0.57f,2,14,2,new Dilation(-0.5f,-3.5f,-0.5f)),ModelTransform.NONE);
        saddle.addChild("facet57",ModelPartBuilder.create()
            .uv(372,202).cuboid(-9.0f,-3.0f,-2.0f,18,6,4,new Dilation(-4.5f,-1.5f,-1.0f)),ModelTransform.of(0f,1.02f,2.07f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet58",ModelPartBuilder.create()
            .uv(0,218).cuboid(-8.0f,-2.0f,-2.0f,16,4,4,new Dilation(-3.96875f,-1.0f,-1.0f)),ModelTransform.of(0f,0.92f,-5.93f,0.24435f,0.0f,0.0f));
        body.addChild("facet59",ModelPartBuilder.create()
            .uv(76,122).cuboid(-4.0f,-9.0f,-9.0f,8,18,18,new Dilation(-2.0f,-4.5f,-4.5f)),ModelTransform.of(-6.74f,5.8f,-9.93f,-0.40143f,0.0f,-0.20944f));
        body.addChild("facet60",ModelPartBuilder.create()
            .uv(76,122).cuboid(-4.0f,-9.0f,-9.0f,8,18,18,new Dilation(-2.0f,-4.5f,-4.5f)),ModelTransform.of(6.74f,5.8f,-9.93f,-0.40143f,0.0f,0.20944f));
        body.addChild("facet61",ModelPartBuilder.create()
            .uv(224,158).cuboid(-3.0f,-4.0f,-8.0f,6,8,16,new Dilation(-1.5f,-2.0f,-4.0f)),ModelTransform.of(-7.47f,2.44f,-9.53f,-0.40143f,0.0f,-0.17453f));
        body.addChild("facet62",ModelPartBuilder.create()
            .uv(224,158).cuboid(-3.0f,-4.0f,-8.0f,6,8,16,new Dilation(-1.5f,-2.0f,-4.0f)),ModelTransform.of(7.47f,2.44f,-9.53f,-0.40143f,0.0f,0.17453f));
        body.addChild("facet63",ModelPartBuilder.create()
            .uv(128,122).cuboid(-4.0f,-9.0f,-8.0f,8,18,16,new Dilation(-2.0f,-4.5f,-4.0f)),ModelTransform.of(-8.21f,7.91f,-5f,-0.45379f,0.0f,-0.20944f));
        body.addChild("facet64",ModelPartBuilder.create()
            .uv(128,122).cuboid(-4.0f,-9.0f,-8.0f,8,18,16,new Dilation(-2.0f,-4.5f,-4.0f)),ModelTransform.of(8.21f,7.91f,-5f,-0.45379f,0.0f,0.20944f));
        body.addChild("facet65",ModelPartBuilder.create()
            .uv(348,158).cuboid(-3.0f,-4.0f,-7.0f,6,8,14,new Dilation(-1.5f,-2.0f,-3.5f)),ModelTransform.of(-8.94f,4.55f,-4.6f,-0.45379f,0.0f,-0.17453f));
        body.addChild("facet66",ModelPartBuilder.create()
            .uv(348,158).cuboid(-3.0f,-4.0f,-7.0f,6,8,14,new Dilation(-1.5f,-2.0f,-3.5f)),ModelTransform.of(8.94f,4.55f,-4.6f,-0.45379f,0.0f,0.17453f));
        body.addChild("facet67",ModelPartBuilder.create()
            .uv(260,122).cuboid(-3.0f,-7.0f,-7.0f,6,14,14,new Dilation(-1.5f,-3.5f,-3.5f)),ModelTransform.of(-8.12f,8.38f,1.3f,-0.38397f,0.0f,-0.20944f));
        body.addChild("facet68",ModelPartBuilder.create()
            .uv(260,122).cuboid(-3.0f,-7.0f,-7.0f,6,14,14,new Dilation(-1.5f,-3.5f,-3.5f)),ModelTransform.of(8.12f,8.38f,1.3f,-0.38397f,0.0f,0.20944f));
        body.addChild("facet69",ModelPartBuilder.create()
            .uv(88,182).cuboid(-2.0f,-4.0f,-6.0f,4,8,12,new Dilation(-1.0f,-2.0f,-3.0f)),ModelTransform.of(-8.85f,6.02f,1.7f,-0.38397f,0.0f,-0.17453f));
        body.addChild("facet70",ModelPartBuilder.create()
            .uv(88,182).cuboid(-2.0f,-4.0f,-6.0f,4,8,12,new Dilation(-1.0f,-2.0f,-3.0f)),ModelTransform.of(8.85f,6.02f,1.7f,-0.38397f,0.0f,0.17453f));
        head.addChild("facet71",ModelPartBuilder.create()
            .uv(300,122).cuboid(-3.0f,-8.0f,-6.0f,6,16,12,new Dilation(-1.5f,-4.0f,-3.0f)),ModelTransform.of(-5.52f,1.33f,1.36f,0.22689f,0.0f,-0.33161f));
        head.addChild("facet72",ModelPartBuilder.create()
            .uv(300,122).cuboid(-3.0f,-8.0f,-6.0f,6,16,12,new Dilation(-1.5f,-4.0f,-3.0f)),ModelTransform.of(5.52f,1.33f,1.36f,0.22689f,0.0f,0.33161f));
        head.addChild("facet73",ModelPartBuilder.create()
            .uv(416,202).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(-6.07f,-4.36f,-7.15f,-0.40143f,0.0f,0.24435f));
        head.addChild("facet74",ModelPartBuilder.create()
            .uv(416,202).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(6.07f,-4.36f,-7.15f,-0.40143f,0.0f,-0.24435f));
        head.addChild("facet75",ModelPartBuilder.create()
            .uv(40,218).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(-0.5f,-1.0f,-1.0f)),ModelTransform.of(-5.62f,-5.94f,-6.01f,-0.76794f,0.0f,0.38397f));
        head.addChild("facet76",ModelPartBuilder.create()
            .uv(40,218).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(-0.5f,-1.0f,-1.0f)),ModelTransform.of(5.62f,-5.94f,-6.01f,-0.76794f,0.0f,-0.38397f));
        body.addChild("facet77",ModelPartBuilder.create()
            .uv(188,76).cuboid(-5.0f,-12.0f,-10.0f,10,24,20,new Dilation(-2.5f,-6.0f,-5.0f)),ModelTransform.of(-7.08f,10.78f,-4.86f,0.20944f,-0.15708f,-0.13963f));
        body.addChild("facet78",ModelPartBuilder.create()
            .uv(188,76).cuboid(-5.0f,-12.0f,-10.0f,10,24,20,new Dilation(-2.5f,-6.0f,-5.0f)),ModelTransform.of(7.08f,10.78f,-4.86f,0.20944f,0.15708f,0.13963f));
        body.addChild("facet79",ModelPartBuilder.create()
            .uv(420,76).cuboid(-4.0f,-11.0f,-8.0f,8,22,16,new Dilation(-2.0f,-5.5f,-4.0f)),ModelTransform.of(-7.19f,11.6f,10.5f,-0.20944f,-0.17453f,0.13963f));
        body.addChild("facet80",ModelPartBuilder.create()
            .uv(420,76).cuboid(-4.0f,-11.0f,-8.0f,8,22,16,new Dilation(-2.0f,-5.5f,-4.0f)),ModelTransform.of(7.19f,11.6f,10.5f,-0.20944f,0.17453f,-0.13963f));
        body.addChild("facet81",ModelPartBuilder.create()
            .uv(268,158).cuboid(-4.0f,-6.0f,-6.0f,8,12,12,new Dilation(-2.0f,-3.0f,-3.0f)),ModelTransform.of(-6.69f,7.65f,-7.61f,-0.33161f,-0.13963f,-0.33161f));
        body.addChild("facet82",ModelPartBuilder.create()
            .uv(268,158).cuboid(-4.0f,-6.0f,-6.0f,8,12,12,new Dilation(-2.0f,-3.0f,-3.0f)),ModelTransform.of(6.69f,7.65f,-7.61f,-0.33161f,0.13963f,0.33161f));
        head.addChild("facet83",ModelPartBuilder.create()
            .uv(64,202).cuboid(-3.0f,-4.0f,-4.0f,6,8,8,new Dilation(-1.5f,-2.0f,-2.0f)),ModelTransform.of(-4.92f,-0.41f,0.81f,-0.33161f,-0.20944f,-0.31416f));
        head.addChild("facet84",ModelPartBuilder.create()
            .uv(64,202).cuboid(-3.0f,-4.0f,-4.0f,6,8,8,new Dilation(-1.5f,-2.0f,-2.0f)),ModelTransform.of(4.92f,-0.41f,0.81f,-0.33161f,0.20944f,0.31416f));
        body.addChild("facet85",ModelPartBuilder.create()
            .uv(268,158).cuboid(-4.0f,-6.0f,-6.0f,8,12,12,new Dilation(-2.0f,-3.0f,-3.0f)),ModelTransform.of(-7.27f,10.46f,-6.93f,-0.33161f,-0.13963f,-0.19199f));
        body.addChild("facet86",ModelPartBuilder.create()
            .uv(268,158).cuboid(-4.0f,-6.0f,-6.0f,8,12,12,new Dilation(-2.0f,-3.0f,-3.0f)),ModelTransform.of(7.27f,10.46f,-6.93f,-0.33161f,0.13963f,0.19199f));
        head.addChild("facet87",ModelPartBuilder.create()
            .uv(64,202).cuboid(-3.0f,-4.0f,-4.0f,6,8,8,new Dilation(-1.5f,-2.0f,-2.0f)),ModelTransform.of(-4.58f,1.21f,0.4f,-0.33161f,-0.20944f,-0.31416f));
        head.addChild("facet88",ModelPartBuilder.create()
            .uv(64,202).cuboid(-3.0f,-4.0f,-4.0f,6,8,8,new Dilation(-1.5f,-2.0f,-2.0f)),ModelTransform.of(4.58f,1.21f,0.4f,-0.33161f,0.20944f,0.31416f));
        body.addChild("facet89",ModelPartBuilder.create()
            .uv(268,158).cuboid(-4.0f,-6.0f,-6.0f,8,12,12,new Dilation(-2.0f,-3.0f,-3.0f)),ModelTransform.of(-7.85f,13.27f,-6.25f,-0.33161f,-0.13963f,-0.05236f));
        body.addChild("facet90",ModelPartBuilder.create()
            .uv(268,158).cuboid(-4.0f,-6.0f,-6.0f,8,12,12,new Dilation(-2.0f,-3.0f,-3.0f)),ModelTransform.of(7.85f,13.27f,-6.25f,-0.33161f,0.13963f,0.05236f));
        head.addChild("facet91",ModelPartBuilder.create()
            .uv(64,202).cuboid(-3.0f,-4.0f,-4.0f,6,8,8,new Dilation(-1.5f,-2.0f,-2.0f)),ModelTransform.of(-4.24f,2.83f,-0.01f,-0.33161f,-0.20944f,-0.31416f));
        head.addChild("facet92",ModelPartBuilder.create()
            .uv(64,202).cuboid(-3.0f,-4.0f,-4.0f,6,8,8,new Dilation(-1.5f,-2.0f,-2.0f)),ModelTransform.of(4.24f,2.83f,-0.01f,-0.33161f,0.20944f,0.31416f));
        body.addChild("facet93",ModelPartBuilder.create()
            .uv(264,182).cuboid(-3.0f,-5.0f,-4.0f,6,10,8,new Dilation(-1.5f,-2.5f,-2.0f)),ModelTransform.of(-4.43f,13.84f,-8.56f,-0.24435f,-0.08727f,-0.41888f));
        body.addChild("facet94",ModelPartBuilder.create()
            .uv(264,182).cuboid(-3.0f,-5.0f,-4.0f,6,10,8,new Dilation(-1.5f,-2.5f,-2.0f)),ModelTransform.of(4.43f,13.84f,-8.56f,-0.24435f,0.08727f,0.41888f));
        front.addChild("facet95",ModelPartBuilder.create()
            .uv(92,202).cuboid(-6.0f,-5.0f,-3.0f,12,10,6,new Dilation(-2.96875f,-2.5f,-1.5f)),ModelTransform.of(0f,1.85f,-2.34f,-0.20944f,0.0f,0.0f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.52f,-1.19f,-6.33f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(432,202).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(52,218).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.77f,-2.57f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(66,218).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.77f,-2.57f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2f; socket.yScale=1f; socket.zScale=1f;
        return model;
    }
}
