package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class AltaneiroParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-10.0f,-13.5f,-28.0f,20,22,44,new Dilation(-5.0f,-5.5f,-11.0f))
            .uv(128,0).cuboid(-9.0f,-3.7f,-22.0f,18,10,34,new Dilation(-4.5f,-2.5f,-8.5f)),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(280,0).cuboid(-11.0f,-10.0f,-8.0f,22,20,16,new Dilation(-5.5f,-5.0f,-4.0f)),ModelTransform.of(0f,-2.0f,-13f,0.13963f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(280,0).cuboid(-11.0f,-10.0f,-8.0f,22,20,16,new Dilation(-5.5f,-5.0f,-4.0f)),ModelTransform.of(0f,-2.87f,1.35f,-0.10472f,0.0f,0.0f));
        body.addChild("facet2",ModelPartBuilder.create()
            .uv(40,66).cuboid(-2.0f,-8.0f,-7.0f,4,16,14,new Dilation(-1.0f,-4.0f,-3.5f)),ModelTransform.of(-4.9f,-2.76f,-13.4f,-0.31416f,0.0f,-0.12217f));
        body.addChild("facet3",ModelPartBuilder.create()
            .uv(40,66).cuboid(-2.0f,-8.0f,-7.0f,4,16,14,new Dilation(-1.0f,-4.0f,-3.5f)),ModelTransform.of(4.9f,-2.76f,-13.4f,-0.31416f,0.0f,0.12217f));
        body.addChild("facet4",ModelPartBuilder.create()
            .uv(316,66).cuboid(-2.0f,-6.0f,-6.0f,4,12,12,new Dilation(-1.0f,-3.0f,-3.0f)),ModelTransform.of(-5.04f,-2.7f,1.7f,0.31416f,0.0f,0.0f));
        body.addChild("facet5",ModelPartBuilder.create()
            .uv(316,66).cuboid(-2.0f,-6.0f,-6.0f,4,12,12,new Dilation(-1.0f,-3.0f,-3.0f)),ModelTransform.of(5.04f,-2.7f,1.7f,0.31416f,0.0f,0.0f));
        var stars=root.addChild("stars",ModelPartBuilder.create(),ModelTransform.NONE);
        stars.addChild("facet6",ModelPartBuilder.create()
            .uv(36,150).cuboid(-0.5f,-0.5f,-2.0f,1,1,4,new Dilation(0.0f,0.0625f,0.0f)),ModelTransform.of(-5.9f,-4.5f,-14f,-0.38397f,0.0f,0.0f));
        stars.addChild("facet7",ModelPartBuilder.create()
            .uv(36,150).cuboid(-0.5f,-0.5f,-2.0f,1,1,4,new Dilation(0.0f,0.0625f,0.0f)),ModelTransform.of(5.9f,-4.5f,-14f,-0.38397f,0.0f,0.0f));
        stars.addChild("facet8",ModelPartBuilder.create()
            .uv(486,136).cuboid(-0.5f,-0.5f,-2.5f,1,1,5),ModelTransform.of(-5.95f,-3.3f,-11f,-0.38397f,0.0f,0.0f));
        stars.addChild("facet9",ModelPartBuilder.create()
            .uv(486,136).cuboid(-0.5f,-0.5f,-2.5f,1,1,5),ModelTransform.of(5.95f,-3.3f,-11f,-0.38397f,0.0f,0.0f));
        stars.addChild("facet10",ModelPartBuilder.create()
            .uv(52,150).cuboid(-0.5f,-0.5f,-1.5f,1,1,3),ModelTransform.of(-5.79f,-2.32f,-8.14f,-0.38397f,0.0f,0.0f));
        stars.addChild("facet11",ModelPartBuilder.create()
            .uv(52,150).cuboid(-0.5f,-0.5f,-1.5f,1,1,3),ModelTransform.of(5.79f,-2.32f,-8.14f,-0.38397f,0.0f,0.0f));
        stars.addChild("facet12",ModelPartBuilder.create()
            .uv(52,150).cuboid(-0.5f,-0.5f,-1.5f,1,1,3),ModelTransform.of(-5.62f,-3.8f,-1.25f,0.40143f,0.0f,0.0f));
        stars.addChild("facet13",ModelPartBuilder.create()
            .uv(52,150).cuboid(-0.5f,-0.5f,-1.5f,1,1,3),ModelTransform.of(5.62f,-3.8f,-1.25f,0.40143f,0.0f,0.0f));
        stars.addChild("facet14",ModelPartBuilder.create()
            .uv(36,150).cuboid(-0.5f,-0.5f,-2.0f,1,1,4),ModelTransform.of(-6f,-5.04f,1.48f,0.40143f,0.0f,0.0f));
        stars.addChild("facet15",ModelPartBuilder.create()
            .uv(36,150).cuboid(-0.5f,-0.5f,-2.0f,1,1,4),ModelTransform.of(6f,-5.04f,1.48f,0.40143f,0.0f,0.0f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(368,120).cuboid(-7.0f,-5.0f,-2.0f,14,10,4,new Dilation(-3.5f,-2.5f,-1.0f)),ModelTransform.of(0f,-2.5f,-17.1f,0.22689f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(232,0).cuboid(-5.0f,-12.5f,-5.33f,10,26,14,new Dilation(-2.5f,-6.5f,-3.5f))
            .uv(400,0).cuboid(-7.0f,-14.5f,-9.6f,14,14,18,new Dilation(-3.5f,-3.5f,-4.5f))
            .uv(72,98).cuboid(-5.0f,-12.5f,-10.47f,10,10,10,new Dilation(-2.5f,-2.5f,-2.5f))
            .uv(444,98).cuboid(-5.0f,-11.2f,-10.58f,10,8,8,new Dilation(-2.46875f,-2.0f,-2.0f))
            .uv(342,136).cuboid(-5.0f,-10.36f,-9.49f,10,6,2,new Dilation(-2.5f,-1.5f,-0.5f))
            .uv(60,150).cuboid(-2.45f,-8.87f,-9.76f,2,2,2,new Dilation(-0.5f,-0.5f,-0.5f))
            .uv(60,150).cuboid(0.45f,-8.87f,-9.76f,2,2,2,new Dilation(-0.5f,-0.5f,-0.5f)),ModelTransform.NONE);
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        head.addChild("facet17",ModelPartBuilder.create()
            .uv(0,150).cuboid(-2.0f,-1.0f,-2.0f,4,2,4,new Dilation(-1.0f,-0.5f,-1.0f)),ModelTransform.of(-2.44f,-9.94f,-4.28f,0.0f,0.0f,0.20944f));
        head.addChild("facet18",ModelPartBuilder.create()
            .uv(0,150).cuboid(-2.0f,-1.0f,-2.0f,4,2,4,new Dilation(-1.0f,-0.5f,-1.0f)),ModelTransform.of(2.44f,-9.94f,-4.28f,0.0f,0.0f,-0.20944f));
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet19",ModelPartBuilder.create()
            .uv(404,120).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(-2.72f,-11.88f,2.96f,-0.24435f,0.0f,-0.36652f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet20",ModelPartBuilder.create()
            .uv(404,120).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(2.72f,-11.88f,2.96f,-0.24435f,0.0f,0.36652f));
        earR.addChild("facet21",ModelPartBuilder.create()
            .uv(366,136).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(-3.2f,-12.6f,2.4f,-0.24435f,0.0f,-0.36652f));
        earL.addChild("facet22",ModelPartBuilder.create()
            .uv(366,136).cuboid(-1.0f,-3.0f,-1.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.of(3.2f,-12.6f,2.4f,-0.24435f,0.0f,0.36652f));
        head.addChild("facet23",ModelPartBuilder.create()
            .uv(420,120).cuboid(-4.0f,-4.0f,-3.0f,8,8,6,new Dilation(-2.0f,-2.0f,-1.5f)),ModelTransform.of(0f,-3.55f,-5.5f,0.2618f,0.0f,0.0f));
        head.addChild("facet24",ModelPartBuilder.create()
            .uv(448,120).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(0f,-0.9f,-4.9f,0.34907f,0.0f,0.0f));
        head.addChild("facet25",ModelPartBuilder.create()
            .uv(480,98).cuboid(-3.0f,-5.0f,-3.0f,6,10,6,new Dilation(-1.5f,-2.5f,-1.5f)),ModelTransform.of(0f,-9.1f,-3.95f,-0.17453f,0.0f,0.0f));
        var matureHead=root.addChild("matureHead",ModelPartBuilder.create(),ModelTransform.NONE);
        matureHead.addChild("facet26",ModelPartBuilder.create()
            .uv(0,120).cuboid(-3.0f,-4.0f,-4.0f,6,8,8,new Dilation(-1.5f,-2.0f,-2.0f)),ModelTransform.of(-3.75f,-10.4f,0.81f,-0.24435f,0.0f,0.0f));
        matureHead.addChild("facet27",ModelPartBuilder.create()
            .uv(0,120).cuboid(-3.0f,-4.0f,-4.0f,6,8,8,new Dilation(-1.5f,-2.0f,-2.0f)),ModelTransform.of(3.75f,-10.4f,0.81f,-0.24435f,0.0f,0.0f));
        matureHead.addChild("facet28",ModelPartBuilder.create()
            .uv(292,98).cuboid(-3.0f,-4.0f,-5.0f,6,8,10,new Dilation(-1.5f,-2.0f,-2.5f)),ModelTransform.of(-5.31f,-12.6f,3.18f,-0.45379f,0.0f,0.0f));
        matureHead.addChild("facet29",ModelPartBuilder.create()
            .uv(292,98).cuboid(-3.0f,-4.0f,-5.0f,6,8,10,new Dilation(-1.5f,-2.0f,-2.5f)),ModelTransform.of(5.31f,-12.6f,3.18f,-0.45379f,0.0f,0.0f));
        matureHead.addChild("facet30",ModelPartBuilder.create()
            .uv(28,120).cuboid(-3.0f,-3.0f,-5.0f,6,6,10,new Dilation(-1.5f,-1.5f,-2.5f)),ModelTransform.of(-6.23f,-13.97f,7.26f,0.13963f,0.0f,0.0f));
        matureHead.addChild("facet31",ModelPartBuilder.create()
            .uv(28,120).cuboid(-3.0f,-3.0f,-5.0f,6,6,10,new Dilation(-1.5f,-1.5f,-2.5f)),ModelTransform.of(6.23f,-13.97f,7.26f,0.13963f,0.0f,0.0f));
        matureHead.addChild("facet32",ModelPartBuilder.create()
            .uv(60,120).cuboid(-2.0f,-3.0f,-5.0f,4,6,10,new Dilation(-1.0f,-1.5f,-2.5f)),ModelTransform.of(-6.36f,-13.93f,11.53f,0.01745f,0.0f,0.0f));
        matureHead.addChild("facet33",ModelPartBuilder.create()
            .uv(60,120).cuboid(-2.0f,-3.0f,-5.0f,4,6,10,new Dilation(-1.0f,-1.5f,-2.5f)),ModelTransform.of(6.36f,-13.93f,11.53f,0.01745f,0.0f,0.0f));
        matureHead.addChild("facet34",ModelPartBuilder.create()
            .uv(104,136).cuboid(-2.0f,-2.0f,-4.0f,4,4,8,new Dilation(-1.0f,-1.0f,-2.0f)),ModelTransform.of(-5.91f,-14.2f,15.12f,-0.08727f,0.0f,0.0f));
        matureHead.addChild("facet35",ModelPartBuilder.create()
            .uv(104,136).cuboid(-2.0f,-2.0f,-4.0f,4,4,8,new Dilation(-1.0f,-1.0f,-2.0f)),ModelTransform.of(5.91f,-14.2f,15.12f,-0.08727f,0.0f,0.0f));
        matureHead.addChild("facet36",ModelPartBuilder.create()
            .uv(180,136).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(-5.55f,-14.7f,17.36f,0.19199f,0.0f,0.0f));
        matureHead.addChild("facet37",ModelPartBuilder.create()
            .uv(180,136).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(5.55f,-14.7f,17.36f,0.19199f,0.0f,0.0f));
        root.addChild("jewels",ModelPartBuilder.create()
            .uv(80,150).cuboid(-6.06f,-16.52f,16.52f,1,1,2)
            .uv(80,150).cuboid(5.06f,-16.52f,16.52f,1,1,2),ModelTransform.NONE);
        head.addChild("facet38",ModelPartBuilder.create()
            .uv(140,66).cuboid(-3.0f,-8.0f,-6.0f,6,16,12,new Dilation(-1.5f,-4.0f,-3.0f)),ModelTransform.of(0f,-10.13f,2.55f,-0.19199f,0.0f,0.0f));
        var mane=root.addChild("mane",ModelPartBuilder.create(),ModelTransform.NONE);
        mane.addChild("facet39",ModelPartBuilder.create()
            .uv(112,98).cuboid(-4.0f,-5.0f,-5.0f,8,10,10,new Dilation(-2.0f,-2.5f,-2.5f)),ModelTransform.of(0f,-9.5f,6.14f,-0.48869f,0.0f,0.0f));
        mane.addChild("facet40",ModelPartBuilder.create()
            .uv(464,120).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(0f,-11.7f,8.35f,-0.69813f,0.0f,0.0f));
        var maneLight=root.addChild("maneLight",ModelPartBuilder.create(),ModelTransform.NONE);
        maneLight.addChild("facet41",ModelPartBuilder.create()
            .uv(46,150).cuboid(-0.5f,-1.5f,-1.0f,1,3,2),ModelTransform.of(0f,-13.07f,9.33f,-0.73304f,0.0f,0.0f));
        mane.addChild("facet42",ModelPartBuilder.create()
            .uv(112,98).cuboid(-4.0f,-5.0f,-5.0f,8,10,10,new Dilation(-1.96875f,-2.5f,-2.5f)),ModelTransform.of(0f,-6.5f,6.14f,-0.48869f,0.0f,0.0f));
        mane.addChild("facet43",ModelPartBuilder.create()
            .uv(464,120).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-0.96875f,-2.0f,-1.5f)),ModelTransform.of(0f,-8.7f,8.35f,-0.69813f,0.0f,0.0f));
        maneLight.addChild("facet44",ModelPartBuilder.create()
            .uv(46,150).cuboid(-0.5f,-1.5f,-1.0f,1,3,2),ModelTransform.of(0f,-10.07f,9.33f,-0.73304f,0.0f,0.0f));
        mane.addChild("facet45",ModelPartBuilder.create()
            .uv(112,98).cuboid(-4.0f,-5.0f,-5.0f,8,10,10,new Dilation(-2.0f,-2.5f,-2.5f)),ModelTransform.of(0f,-3.5f,6.14f,-0.48869f,0.0f,0.0f));
        mane.addChild("facet46",ModelPartBuilder.create()
            .uv(464,120).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(0f,-5.7f,8.35f,-0.69813f,0.0f,0.0f));
        maneLight.addChild("facet47",ModelPartBuilder.create()
            .uv(46,150).cuboid(-0.5f,-1.5f,-1.0f,1,3,2),ModelTransform.of(0f,-7.07f,9.33f,-0.73304f,0.0f,0.0f));
        mane.addChild("facet48",ModelPartBuilder.create()
            .uv(112,98).cuboid(-4.0f,-5.0f,-5.0f,8,10,10,new Dilation(-1.96875f,-2.5f,-2.5f)),ModelTransform.of(0f,-0.5f,6.14f,-0.48869f,0.0f,0.0f));
        mane.addChild("facet49",ModelPartBuilder.create()
            .uv(464,120).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-0.96875f,-2.0f,-1.5f)),ModelTransform.of(0f,-2.7f,8.35f,-0.69813f,0.0f,0.0f));
        maneLight.addChild("facet50",ModelPartBuilder.create()
            .uv(46,150).cuboid(-0.5f,-1.5f,-1.0f,1,3,2),ModelTransform.of(0f,-4.07f,9.33f,-0.73304f,0.0f,0.0f));
        mane.addChild("facet51",ModelPartBuilder.create()
            .uv(112,98).cuboid(-4.0f,-5.0f,-5.0f,8,10,10,new Dilation(-2.0f,-2.5f,-2.5f)),ModelTransform.of(0f,2.5f,6.14f,-0.48869f,0.0f,0.0f));
        mane.addChild("facet52",ModelPartBuilder.create()
            .uv(464,120).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(0f,0.3f,8.35f,-0.69813f,0.0f,0.0f));
        maneLight.addChild("facet53",ModelPartBuilder.create()
            .uv(46,150).cuboid(-0.5f,-1.5f,-1.0f,1,3,2),ModelTransform.of(0f,-1.07f,9.33f,-0.73304f,0.0f,0.0f));
        var tail=root.addChild("tail",ModelPartBuilder.create()
            .uv(0,136).cuboid(-5.0f,1.0f,-2.57f,10,4,10,new Dilation(-2.5f,-1.0f,-2.5f)),ModelTransform.NONE);
        tail.addChild("facet54",ModelPartBuilder.create()
            .uv(464,0).cuboid(-4.0f,-12.0f,-4.0f,8,24,8,new Dilation(-2.0f,-6.0f,-2.0f)),ModelTransform.of(0f,6.43f,2.38f,-0.06981f,0.0f,0.0f));
        tail.addChild("facet55",ModelPartBuilder.create()
            .uv(472,66).cuboid(-3.0f,-7.0f,-4.0f,6,14,8,new Dilation(-1.5f,-3.5f,-2.0f)),ModelTransform.of(0f,11.5f,2.2f,0.19199f,0.0f,0.0f));
        tail.addChild("facet56",ModelPartBuilder.create()
            .uv(128,136).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(0f,15.0f,3.2f,0.29671f,0.0f,0.0f));
        tail.addChild("facet57",ModelPartBuilder.create()
            .uv(348,66).cuboid(-2.0f,-9.0f,-3.0f,4,18,6,new Dilation(-1.0f,-4.5f,-1.5f)),ModelTransform.of(-1.62f,7.5f,3.72f,0.27925f,0.0f,-0.08727f));
        tail.addChild("facet58",ModelPartBuilder.create()
            .uv(348,66).cuboid(-2.0f,-9.0f,-3.0f,4,18,6,new Dilation(-1.0f,-4.5f,-1.5f)),ModelTransform.of(1.62f,7.5f,3.72f,0.27925f,0.0f,0.08727f));
        var front=root.addChild("front",ModelPartBuilder.create()
            .uv(0,98).cuboid(-4.0f,-5.5f,-4.0f,8,14,8,new Dilation(-2.0f,-3.5f,-2.0f))
            .uv(88,120).cuboid(-3.0f,0.5f,-3.0f,6,10,6,new Dilation(-1.5f,-2.5f,-1.5f))
            .uv(196,136).cuboid(-4.0f,6.03f,-4.0f,8,2,8,new Dilation(-1.9375f,-0.5f,-1.96875f))
            .uv(112,120).cuboid(-3.12f,5.5f,-5.5f,4,6,10,new Dilation(-1.0f,-1.46875f,-2.5f))
            .uv(112,120).cuboid(-0.88f,5.5f,-5.5f,4,6,10,new Dilation(-1.0f,-1.46875f,-2.5f))
            .uv(68,150).cuboid(-3.17f,7.78f,-3.57f,4,2,2,new Dilation(-1.0f,-0.5f,-0.40625f))
            .uv(68,150).cuboid(-0.83f,7.78f,-3.57f,4,2,2,new Dilation(-1.0f,-0.5f,-0.40625f))
            .uv(40,136).cuboid(-4.0f,6.01f,-5.61f,8,4,10,new Dilation(-2.0f,-1.0f,-2.5f))
            .uv(144,136).cuboid(-4.0f,8.67f,-5.59f,8,2,10,new Dilation(-2.0f,-0.5f,-2.5f)),ModelTransform.NONE);
        front.addChild("facet59",ModelPartBuilder.create()
            .uv(324,98).cuboid(-4.0f,-4.0f,-5.0f,8,8,10,new Dilation(-1.96875f,-2.0f,-2.5f)),ModelTransform.of(0f,6.2f,0.7f,0.20944f,0.0f,0.0f));
        var hind=root.addChild("hind",ModelPartBuilder.create()
            .uv(0,98).cuboid(-4.0f,-5.5f,-3.0f,8,14,8,new Dilation(-2.0f,-3.5f,-2.0f))
            .uv(88,120).cuboid(-3.0f,0.5f,-2.0f,6,10,6,new Dilation(-1.5f,-2.5f,-1.5f))
            .uv(196,136).cuboid(-4.0f,6.03f,-3.0f,8,2,8,new Dilation(-1.9375f,-0.5f,-1.96875f))
            .uv(112,120).cuboid(-3.12f,5.5f,-4.5f,4,6,10,new Dilation(-1.0f,-1.46875f,-2.5f))
            .uv(112,120).cuboid(-0.88f,5.5f,-4.5f,4,6,10,new Dilation(-1.0f,-1.46875f,-2.5f))
            .uv(68,150).cuboid(-3.17f,7.78f,-2.57f,4,2,2,new Dilation(-1.0f,-0.5f,-0.40625f))
            .uv(68,150).cuboid(-0.83f,7.78f,-2.57f,4,2,2,new Dilation(-1.0f,-0.5f,-0.40625f))
            .uv(40,136).cuboid(-4.0f,6.01f,-4.61f,8,4,10,new Dilation(-2.0f,-1.0f,-2.5f))
            .uv(144,136).cuboid(-4.0f,8.67f,-4.59f,8,2,10,new Dilation(-2.0f,-0.5f,-2.5f)),ModelTransform.NONE);
        hind.addChild("facet60",ModelPartBuilder.create()
            .uv(324,98).cuboid(-4.0f,-4.0f,-5.0f,8,8,10,new Dilation(-1.96875f,-2.0f,-2.5f)),ModelTransform.of(0f,6.2f,1.7f,0.20944f,0.0f,0.0f));
        var armor=root.addChild("armor",ModelPartBuilder.create(),ModelTransform.NONE);
        armor.addChild("facet61",ModelPartBuilder.create()
            .uv(76,66).cuboid(-2.0f,-7.0f,-8.0f,4,14,16,new Dilation(-1.0f,-3.5f,-4.0f)),ModelTransform.of(-5.63f,-3.5f,-12f,0.22689f,0.0f,0.0f));
        armor.addChild("facet62",ModelPartBuilder.create()
            .uv(76,66).cuboid(-2.0f,-7.0f,-8.0f,4,14,16,new Dilation(-1.0f,-3.5f,-4.0f)),ModelTransform.of(5.63f,-3.5f,-12f,0.22689f,0.0f,0.0f));
        armor.addChild("facet63",ModelPartBuilder.create()
            .uv(280,66).cuboid(-2.0f,-6.0f,-7.0f,4,12,14,new Dilation(-1.0f,-3.0f,-3.5f)),ModelTransform.of(-5.82f,-5.0f,1f,-0.24435f,0.0f,0.0f));
        armor.addChild("facet64",ModelPartBuilder.create()
            .uv(280,66).cuboid(-2.0f,-6.0f,-7.0f,4,12,14,new Dilation(-1.0f,-3.0f,-3.5f)),ModelTransform.of(5.82f,-5.0f,1f,-0.24435f,0.0f,0.0f));
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(148,98).cuboid(-8.0f,-12.68f,-9.55f,16,4,16,new Dilation(-4.0f,-1.0f,-4.0f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(140,120).cuboid(-5.0f,0.14f,-4.57f,10,6,10,new Dilation(-2.5f,-1.5f,-2.5f)),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(368,66).cuboid(-12.0f,-9.65f,-15.52f,24,4,20,new Dilation(-6.0f,-1.0f,-5.0f))
            .uv(360,98).cuboid(-8.0f,-9.65f,-13.52f,16,2,16,new Dilation(-4.0f,-0.5f,-4.0f))
            .uv(180,120).cuboid(-7.0f,-10.03f,-12.52f,14,2,14,new Dilation(-3.5f,-0.5f,-3.5f))
            .uv(16,150).cuboid(-3.0f,-10.95f,-11.52f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f))
            .uv(176,66).cuboid(-6.55f,-11.65f,-12.52f,2,14,14,new Dilation(-0.46875f,-3.5f,-3.5f))
            .uv(176,66).cuboid(4.55f,-11.65f,-12.52f,2,14,14,new Dilation(-0.46875f,-3.5f,-3.5f))
            .uv(32,98).cuboid(-6.9f,-12.65f,-7.52f,2,18,4,new Dilation(-0.5f,-4.46875f,-1.0f))
            .uv(32,98).cuboid(4.9f,-12.65f,-7.52f,2,18,4,new Dilation(-0.5f,-4.46875f,-1.0f))
            .uv(228,136).cuboid(-7.1f,-3.15f,-8.52f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(228,136).cuboid(5.1f,-3.15f,-8.52f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(236,120).cuboid(-6.88f,-11.43f,-3.02f,2,14,2,new Dilation(-0.5f,-3.5f,-0.5f))
            .uv(236,120).cuboid(4.88f,-11.43f,-3.02f,2,14,2,new Dilation(-0.5f,-3.5f,-0.5f)),ModelTransform.NONE);
        saddle.addChild("facet65",ModelPartBuilder.create()
            .uv(244,136).cuboid(-9.0f,-3.0f,-2.0f,18,6,4,new Dilation(-4.5f,-1.5f,-1.0f)),ModelTransform.of(0f,-8.9f,-1.52f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet66",ModelPartBuilder.create()
            .uv(374,136).cuboid(-8.0f,-2.0f,-2.0f,16,4,4,new Dilation(-3.96875f,-1.0f,-1.0f)),ModelTransform.of(0f,-9.0f,-9.52f,0.24435f,0.0f,0.0f));
        var bridle=root.addChild("bridle",ModelPartBuilder.create()
            .uv(414,136).cuboid(-4.41f,-7.55f,-6.46f,2,4,4,new Dilation(-0.5f,-1.0f,-1.0f))
            .uv(414,136).cuboid(2.41f,-7.55f,-6.46f,2,4,4,new Dilation(-0.5f,-1.0f,-1.0f))
            .uv(426,136).cuboid(-6.0f,-11.54f,-8.28f,12,4,4,new Dilation(-3.0f,-1.0f,-1.0f)),ModelTransform.NONE);
        bridle.addChild("facet67",ModelPartBuilder.create()
            .uv(76,136).cuboid(-1.0f,-6.0f,-1.0f,2,12,2,new Dilation(-0.5f,-3.0f,-0.5f)),ModelTransform.of(-3.37f,-6.8f,-2.5f,-0.43633f,0.0f,0.0f));
        bridle.addChild("facet68",ModelPartBuilder.create()
            .uv(76,136).cuboid(-1.0f,-6.0f,-1.0f,2,12,2,new Dilation(-0.5f,-3.0f,-0.5f)),ModelTransform.of(3.37f,-6.8f,-2.5f,-0.43633f,0.0f,0.0f));
        head.addChild("facet69",ModelPartBuilder.create()
            .uv(212,98).cuboid(-2.0f,-5.0f,-5.0f,4,10,10,new Dilation(-1.0f,-2.5f,-2.5f)),ModelTransform.of(-2.86f,-5.54f,-1.91f,-0.20944f,0.0f,0.15708f));
        head.addChild("facet70",ModelPartBuilder.create()
            .uv(212,98).cuboid(-2.0f,-5.0f,-5.0f,4,10,10,new Dilation(-1.0f,-2.5f,-2.5f)),ModelTransform.of(2.86f,-5.54f,-1.91f,-0.20944f,0.0f,-0.15708f));
        head.addChild("facet71",ModelPartBuilder.create()
            .uv(288,136).cuboid(-5.0f,-1.0f,-4.0f,10,2,8,new Dilation(-2.4375f,-0.5f,-2.0f)),ModelTransform.of(0f,-5.57f,-6.83f,-0.05236f,0.0f,0.0f));
        head.addChild("facet72",ModelPartBuilder.create()
            .uv(244,120).cuboid(-4.0f,-2.0f,-6.0f,8,4,12,new Dilation(-2.0f,-1.0f,-3.0f)),ModelTransform.of(0f,-8.97f,-6.1f,0.15708f,0.0f,0.0f));
        body.addChild("facet73",ModelPartBuilder.create()
            .uv(356,0).cuboid(-3.0f,-9.0f,-8.0f,6,18,16,new Dilation(-1.5f,-4.5f,-4.0f)),ModelTransform.of(-4.32f,-3.14f,-11.26f,0.29671f,0.0f,0.10472f));
        body.addChild("facet74",ModelPartBuilder.create()
            .uv(356,0).cuboid(-3.0f,-9.0f,-8.0f,6,18,16,new Dilation(-1.5f,-4.5f,-4.0f)),ModelTransform.of(4.32f,-3.14f,-11.26f,0.29671f,0.0f,-0.10472f));
        body.addChild("facet75",ModelPartBuilder.create()
            .uv(208,66).cuboid(-3.0f,-8.0f,-6.0f,6,16,12,new Dilation(-1.5f,-4.0f,-3.0f)),ModelTransform.of(-4.38f,-3.24f,2.92f,-0.17453f,0.0f,-0.10472f));
        body.addChild("facet76",ModelPartBuilder.create()
            .uv(208,66).cuboid(-3.0f,-8.0f,-6.0f,6,16,12,new Dilation(-1.5f,-4.0f,-3.0f)),ModelTransform.of(4.38f,-3.24f,2.92f,-0.17453f,0.0f,0.10472f));
        mane.addChild("facet77",ModelPartBuilder.create()
            .uv(116,66).cuboid(-2.0f,-11.0f,-4.0f,4,22,8,new Dilation(-1.0f,-5.5f,-2.0f)),ModelTransform.of(-2.11f,-6.04f,5.14f,-0.33161f,0.0f,-0.08727f));
        mane.addChild("facet78",ModelPartBuilder.create()
            .uv(116,66).cuboid(-2.0f,-11.0f,-4.0f,4,22,8,new Dilation(-1.0f,-5.5f,-2.0f)),ModelTransform.of(2.11f,-6.04f,5.14f,-0.33161f,0.0f,0.08727f));
        mane.addChild("facet79",ModelPartBuilder.create()
            .uv(240,98).cuboid(-1.0f,-6.0f,-4.0f,2,12,8,new Dilation(-0.5f,-3.0f,-2.0f)),ModelTransform.of(-2.22f,-1.52f,7.8f,-0.5236f,0.0f,-0.12217f));
        mane.addChild("facet80",ModelPartBuilder.create()
            .uv(240,98).cuboid(-1.0f,-6.0f,-4.0f,2,12,8,new Dilation(-0.5f,-3.0f,-2.0f)),ModelTransform.of(2.22f,-1.52f,7.8f,-0.5236f,0.0f,0.12217f));
        tail.addChild("facet81",ModelPartBuilder.create()
            .uv(456,66).cuboid(-1.0f,-9.0f,-3.0f,2,18,6,new Dilation(-0.5f,-4.5f,-1.5f)),ModelTransform.of(-1.77f,11.22f,2.2f,0.19199f,0.0f,-0.10472f));
        tail.addChild("facet82",ModelPartBuilder.create()
            .uv(456,66).cuboid(-1.0f,-9.0f,-3.0f,2,18,6,new Dilation(-0.5f,-4.5f,-1.5f)),ModelTransform.of(1.77f,11.22f,2.2f,0.19199f,0.0f,0.10472f));
        tail.addChild("facet83",ModelPartBuilder.create()
            .uv(424,98).cuboid(-3.0f,-7.0f,-2.0f,6,14,4,new Dilation(-1.46875f,-3.5f,-1.0f)),ModelTransform.of(0f,16.3f,4.35f,0.45379f,0.0f,0.0f));
        front.addChild("facet84",ModelPartBuilder.create()
            .uv(284,120).cuboid(-4.0f,-5.0f,-3.0f,8,10,6,new Dilation(-1.9375f,-2.5f,-1.5f)),ModelTransform.of(0f,2.89f,1.37f,0.20944f,0.0f,0.0f));
        hind.addChild("facet85",ModelPartBuilder.create()
            .uv(284,120).cuboid(-4.0f,-5.0f,-3.0f,8,10,6,new Dilation(-1.9375f,-2.5f,-1.5f)),ModelTransform.of(0f,2.89f,2.37f,0.20944f,0.0f,0.0f));
        body.addChild("facet86",ModelPartBuilder.create()
            .uv(0,66).cuboid(-3.0f,-9.0f,-7.0f,6,18,14,new Dilation(-1.5f,-4.5f,-3.5f)),ModelTransform.of(-4.66f,-2.47f,-12.75f,0.27925f,-0.13963f,-0.15708f));
        body.addChild("facet87",ModelPartBuilder.create()
            .uv(0,66).cuboid(-3.0f,-9.0f,-7.0f,6,18,14,new Dilation(-1.5f,-4.5f,-3.5f)),ModelTransform.of(4.66f,-2.47f,-12.75f,0.27925f,0.13963f,0.15708f));
        body.addChild("facet88",ModelPartBuilder.create()
            .uv(244,66).cuboid(-3.0f,-8.0f,-6.0f,6,16,12,new Dilation(-1.5f,-4.0f,-3.0f)),ModelTransform.of(-4.62f,-2.82f,1.47f,-0.22689f,-0.10472f,0.15708f));
        body.addChild("facet89",ModelPartBuilder.create()
            .uv(244,66).cuboid(-3.0f,-8.0f,-6.0f,6,16,12,new Dilation(-1.5f,-4.0f,-3.0f)),ModelTransform.of(4.62f,-2.82f,1.47f,-0.22689f,0.10472f,-0.15708f));
        body.addChild("facet90",ModelPartBuilder.create()
            .uv(260,98).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(-3.89f,1.04f,-14.43f,0.29671f,-0.17453f,0.24435f));
        body.addChild("facet91",ModelPartBuilder.create()
            .uv(260,98).cuboid(-3.0f,-5.0f,-5.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f)),ModelTransform.of(3.89f,1.04f,-14.43f,0.29671f,0.17453f,-0.24435f));
        head.addChild("facet92",ModelPartBuilder.create()
            .uv(44,98).cuboid(-2.0f,-6.0f,-5.0f,4,12,10,new Dilation(-1.0f,-3.0f,-2.5f)),ModelTransform.of(-2.57f,-0.72f,1.72f,0.24435f,-0.10472f,0.13963f));
        head.addChild("facet93",ModelPartBuilder.create()
            .uv(44,98).cuboid(-2.0f,-6.0f,-5.0f,4,12,10,new Dilation(-1.0f,-3.0f,-2.5f)),ModelTransform.of(2.57f,-0.72f,1.72f,0.24435f,0.10472f,-0.13963f));
        head.addChild("facet94",ModelPartBuilder.create()
            .uv(84,136).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(-1.64f,-3.65f,4.78f,0.38397f,-0.13963f,-0.24435f));
        head.addChild("facet95",ModelPartBuilder.create()
            .uv(84,136).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(1.64f,-3.65f,4.78f,0.38397f,0.13963f,0.24435f));
        head.addChild("facet96",ModelPartBuilder.create()
            .uv(84,136).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(-1.64f,-0.68f,5.09f,0.38397f,-0.13963f,-0.24435f));
        head.addChild("facet97",ModelPartBuilder.create()
            .uv(84,136).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(1.64f,-0.68f,5.09f,0.38397f,0.13963f,0.24435f));
        head.addChild("facet98",ModelPartBuilder.create()
            .uv(84,136).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(-1.64f,2.29f,5.4f,0.38397f,-0.13963f,-0.24435f));
        head.addChild("facet99",ModelPartBuilder.create()
            .uv(84,136).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(1.64f,2.29f,5.4f,0.38397f,0.13963f,0.24435f));
        front.addChild("facet100",ModelPartBuilder.create()
            .uv(312,120).cuboid(-4.0f,-5.0f,-3.0f,8,10,6,new Dilation(-1.90625f,-2.5f,-1.5f)),ModelTransform.of(0f,2.13f,-1.27f,-0.15708f,0.0f,0.0f));
        hind.addChild("facet101",ModelPartBuilder.create()
            .uv(340,120).cuboid(-4.0f,-5.0f,-3.0f,8,10,6,new Dilation(-1.90625f,-2.5f,-1.5f)),ModelTransform.of(0f,2.88f,2.11f,0.24435f,0.0f,0.0f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.425f,-8.0f,-3.69f,0f,-1.5708f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(324,136).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(458,136).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.77f,-2.57f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(472,136).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.77f,-2.57f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2.0f; socket.yScale=1.5f; socket.zScale=0.18f;
        return model;
    }
}
