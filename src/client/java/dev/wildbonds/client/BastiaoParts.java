package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class BastiaoParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-17.0f,-19.5f,-25.0f,34,38,60,new Dilation(-8.5f,-9.5f,-15.0f))
            .uv(244,0).cuboid(-16.0f,-17.15f,-25.0f,32,18,56,new Dilation(-8.0f,-4.5f,-14.0f))
            .uv(0,98).cuboid(-14.0f,-1.5f,-23.0f,28,18,52,new Dilation(-7.0f,-4.5f,-12.96875f))
            .uv(0,168).cuboid(-19.0f,-20.1f,6.0f,38,34,20,new Dilation(-9.5f,-8.5f,-5.0f))
            .uv(356,262).cuboid(-14.0f,-16.8f,18.5f,28,26,4,new Dilation(-7.0f,-6.5f,-1.0f))
            .uv(152,326).cuboid(-12.0f,-15.1f,19.2f,24,22,4,new Dilation(-6.0f,-5.5f,-1.0f))
            .uv(488,376).cuboid(-4.0f,-9.0f,21.35f,8,10,2,new Dilation(-2.0f,-2.5f,-0.5f))
            .uv(0,394).cuboid(-10.68f,0.0f,-8.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(0,394).cuboid(8.68f,0.0f,-8.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(0,394).cuboid(-10.68f,0.0f,-1.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(0,394).cuboid(8.68f,0.0f,-1.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(0,394).cuboid(-10.68f,0.0f,6.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(0,394).cuboid(8.68f,0.0f,6.0f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f)),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(84,222).cuboid(-3.0f,-13.0f,-6.0f,6,26,12,new Dilation(-1.5f,-6.5f,-3.0f)),ModelTransform.of(-8.4f,-0.5f,-5f,0.0f,0.0f,-0.12217f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(84,222).cuboid(-3.0f,-13.0f,-6.0f,6,26,12,new Dilation(-1.5f,-6.5f,-3.0f)),ModelTransform.of(8.4f,-0.5f,-5f,0.0f,0.0f,0.12217f));
        body.addChild("facet2",ModelPartBuilder.create()
            .uv(84,222).cuboid(-3.0f,-13.0f,-6.0f,6,26,12,new Dilation(-1.5f,-6.5f,-3.0f)),ModelTransform.of(-8.4f,-0.5f,2f,0.0f,0.0f,-0.12217f));
        body.addChild("facet3",ModelPartBuilder.create()
            .uv(84,222).cuboid(-3.0f,-13.0f,-6.0f,6,26,12,new Dilation(-1.5f,-6.5f,-3.0f)),ModelTransform.of(8.4f,-0.5f,2f,0.0f,0.0f,0.12217f));
        body.addChild("facet4",ModelPartBuilder.create()
            .uv(84,222).cuboid(-3.0f,-13.0f,-6.0f,6,26,12,new Dilation(-1.5f,-6.5f,-3.0f)),ModelTransform.of(-8.4f,-0.5f,9f,0.0f,0.0f,-0.12217f));
        body.addChild("facet5",ModelPartBuilder.create()
            .uv(84,222).cuboid(-3.0f,-13.0f,-6.0f,6,26,12,new Dilation(-1.5f,-6.5f,-3.0f)),ModelTransform.of(8.4f,-0.5f,9f,0.0f,0.0f,0.12217f));
        body.addChild("facet6",ModelPartBuilder.create()
            .uv(416,326).cuboid(-4.0f,-6.0f,-5.0f,8,12,10,new Dilation(-2.0f,-3.0f,-2.5f)),ModelTransform.of(-6f,-12.0f,11f,-0.31416f,0.0f,-0.20944f));
        body.addChild("facet7",ModelPartBuilder.create()
            .uv(416,326).cuboid(-4.0f,-6.0f,-5.0f,8,12,10,new Dilation(-2.0f,-3.0f,-2.5f)),ModelTransform.of(6f,-12.0f,11f,-0.31416f,0.0f,0.20944f));
        body.addChild("facet8",ModelPartBuilder.create()
            .uv(324,354).cuboid(-2.0f,-6.0f,-3.0f,4,12,6,new Dilation(-1.0f,-3.0f,-1.5f)),ModelTransform.of(-6.9f,-16.0f,12f,-0.38397f,0.0f,-0.24435f));
        body.addChild("facet9",ModelPartBuilder.create()
            .uv(324,354).cuboid(-2.0f,-6.0f,-3.0f,4,12,6,new Dilation(-1.0f,-3.0f,-1.5f)),ModelTransform.of(6.9f,-16.0f,12f,-0.38397f,0.0f,0.24435f));
        body.addChild("facet10",ModelPartBuilder.create()
            .uv(416,326).cuboid(-4.0f,-6.0f,-5.0f,8,12,10,new Dilation(-2.0f,-3.0f,-2.5f)),ModelTransform.of(-6.4f,-12.0f,17f,-0.31416f,0.0f,-0.20944f));
        body.addChild("facet11",ModelPartBuilder.create()
            .uv(416,326).cuboid(-4.0f,-6.0f,-5.0f,8,12,10,new Dilation(-2.0f,-3.0f,-2.5f)),ModelTransform.of(6.4f,-12.0f,17f,-0.31416f,0.0f,0.20944f));
        body.addChild("facet12",ModelPartBuilder.create()
            .uv(324,354).cuboid(-2.0f,-6.0f,-3.0f,4,12,6,new Dilation(-1.0f,-3.0f,-1.5f)),ModelTransform.of(-7.3f,-16.0f,18f,-0.38397f,0.0f,-0.24435f));
        body.addChild("facet13",ModelPartBuilder.create()
            .uv(324,354).cuboid(-2.0f,-6.0f,-3.0f,4,12,6,new Dilation(-1.0f,-3.0f,-1.5f)),ModelTransform.of(7.3f,-16.0f,18f,-0.38397f,0.0f,0.24435f));
        var neck=root.addChild("neck",ModelPartBuilder.create()
            .uv(284,98).cuboid(-11.0f,-6.5f,-28.0f,22,22,38,new Dilation(-5.5f,-5.5f,-9.5f))
            .uv(420,262).cuboid(-13.0f,-8.1f,-16.0f,26,24,6,new Dilation(-6.5f,-6.0f,-1.5f))
            .uv(420,262).cuboid(-13.0f,-8.1f,-11.0f,26,24,6,new Dilation(-6.5f,-6.0f,-1.5f))
            .uv(420,262).cuboid(-13.0f,-8.1f,-6.0f,26,24,6,new Dilation(-6.5f,-6.0f,-1.5f)),ModelTransform.NONE);
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(160,98).cuboid(-16.0f,-29.5f,-20.0f,32,38,30,new Dilation(-8.0f,-9.5f,-7.5f))
            .uv(316,168).cuboid(-17.0f,-23.8f,-21.0f,34,12,28,new Dilation(-8.5f,-3.0f,-7.0f))
            .uv(118,394).cuboid(-16.0f,-17.0f,-16.0f,32,4,4,new Dilation(-8.0f,-1.0f,-1.0f))
            .uv(304,376).cuboid(-15.0f,-16.25f,-15.0f,30,10,4,new Dilation(-7.5f,-2.5f,-1.0f))
            .uv(444,222).cuboid(-4.0f,-18.0f,-19.85f,8,24,10,new Dilation(-2.0f,-6.0f,-2.5f))
            .uv(372,376).cuboid(-5.0f,-4.6f,-20.2f,10,4,10,new Dilation(-2.5f,-1.0f,-2.5f))
            .uv(344,354).cuboid(-14.0f,-7.5f,-16.0f,28,8,10,new Dilation(-7.0f,-2.0f,-2.5f))
            .uv(52,262).cuboid(-15.0f,-4.5f,-21.0f,30,8,24,new Dilation(-7.5f,-2.0f,-6.0f))
            .uv(124,354).cuboid(-10.4f,-13.5f,-10.0f,4,10,10,new Dilation(-1.0f,-2.5f,-2.5f))
            .uv(124,354).cuboid(6.4f,-13.5f,-10.0f,4,10,10,new Dilation(-1.0f,-2.5f,-2.5f)),ModelTransform.NONE);
        head.addChild("facet14",ModelPartBuilder.create()
            .uv(16,394).cuboid(-8.0f,-3.0f,-2.0f,16,6,4,new Dilation(-4.0f,-1.5f,-1.0f)),ModelTransform.of(-4f,-13.9f,-14.7f,0.0f,0.0f,0.15708f));
        head.addChild("facet15",ModelPartBuilder.create()
            .uv(16,394).cuboid(-8.0f,-3.0f,-2.0f,16,6,4,new Dilation(-4.0f,-1.5f,-0.96875f)),ModelTransform.of(4f,-13.9f,-14.7f,0.0f,0.0f,-0.15708f));
        root.addChild("eyes",ModelPartBuilder.create()
            .uv(318,394).cuboid(-2.44f,-10.8f,-14.7f,1,2,1)
            .uv(318,394).cuboid(1.44f,-10.8f,-14.7f,1,2,1),ModelTransform.NONE);
        head.addChild("facet16",ModelPartBuilder.create()
            .uv(412,376).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(-5.6f,-3.3f,-14.1f,0.13963f,0.0f,-0.12217f));
        head.addChild("facet17",ModelPartBuilder.create()
            .uv(412,376).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(5.6f,-3.3f,-14.1f,0.13963f,0.0f,0.12217f));
        root.addChild("jewels",ModelPartBuilder.create()
            .uv(322,394).cuboid(-7.38f,-17.36f,-14.81f,2,1,1)
            .uv(322,394).cuboid(5.38f,-17.36f,-14.81f,2,1,1),ModelTransform.NONE);
        var horn=root.addChild("horn",ModelPartBuilder.create()
            .uv(190,394).cuboid(-1.0f,-13.5f,-15.0f,2,6,2,new Dilation(-0.5f,-1.5f,-0.5f)),ModelTransform.NONE);
        horn.addChild("facet18",ModelPartBuilder.create()
            .uv(208,326).cuboid(-6.0f,-6.0f,-7.0f,12,12,14,new Dilation(-3.0f,-3.0f,-3.5f)),ModelTransform.of(0f,1.0f,-1f,0.13963f,0.0f,0.0f));
        horn.addChild("facet19",ModelPartBuilder.create()
            .uv(420,354).cuboid(-5.0f,-6.0f,-3.0f,10,12,6,new Dilation(-2.5f,-3.0f,-1.5f)),ModelTransform.of(0f,0.5f,-4f,0.20944f,0.0f,0.0f));
        horn.addChild("facet20",ModelPartBuilder.create()
            .uv(260,326).cuboid(-4.0f,-5.0f,-8.0f,8,10,16,new Dilation(-2.0f,-2.5f,-4.0f)),ModelTransform.of(0f,-1.5f,-8f,-0.33161f,0.0f,0.0f));
        horn.addChild("facet21",ModelPartBuilder.create()
            .uv(152,354).cuboid(-3.0f,-6.0f,-4.0f,6,12,8,new Dilation(-1.5f,-3.0f,-2.0f)),ModelTransform.of(0f,-4.0f,-12f,0.48869f,0.0f,0.0f));
        horn.addChild("facet22",ModelPartBuilder.create()
            .uv(412,376).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(0f,-7.5f,-13.5f,0.34907f,0.0f,0.0f));
        var front=root.addChild("front",ModelPartBuilder.create()
            .uv(188,0).cuboid(-7.0f,-16.0f,-7.0f,14,68,14,new Dilation(-3.5f,-17.0f,-3.5f))
            .uv(116,168).cuboid(-10.0f,-6.5f,-11.0f,20,28,22,new Dilation(-5.0f,-7.0f,-5.5f))
            .uv(296,296).cuboid(-9.0f,9.5f,-9.0f,18,10,18,new Dilation(-4.5f,-2.5f,-4.5f))
            .uv(180,354).cuboid(-8.0f,14.5f,-8.0f,16,4,16,new Dilation(-4.0f,-1.0f,-4.0f))
            .uv(440,168).cuboid(-8.0f,13.5f,-9.0f,16,22,18,new Dilation(-4.0f,-5.5f,-4.5f))
            .uv(368,296).cuboid(-9.0f,26.0f,-10.0f,18,8,20,new Dilation(-4.5f,-2.0f,-4.96875f))
            .uv(0,354).cuboid(-9.0f,31.06f,-10.0f,18,2,20,new Dilation(-4.46875f,-0.5f,-5.0f))
            .uv(120,222).cuboid(-12.0f,-4.9f,-12.0f,24,14,24,new Dilation(-6.0f,-3.5f,-6.0f))
            .uv(0,326).cuboid(-10.0f,-5.0f,-10.0f,20,8,20,new Dilation(-4.96875f,-2.0f,-5.0f))
            .uv(244,354).cuboid(-6.0f,-8.0f,-6.0f,12,8,12,new Dilation(-3.0f,-2.0f,-3.0f))
            .uv(0,222).cuboid(-10.0f,17.5f,-11.5f,20,18,22,new Dilation(-5.0f,-4.5f,-5.5f))
            .uv(160,262).cuboid(-10.0f,29.2f,-12.0f,20,10,22,new Dilation(-5.0f,-2.5f,-5.5f))
            .uv(286,394).cuboid(-7.0f,18.26f,-6.21f,14,2,2,new Dilation(-3.5f,-0.5f,-0.5f)),ModelTransform.NONE);
        var hind=root.addChild("hind",ModelPartBuilder.create()
            .uv(188,0).cuboid(-7.0f,-16.0f,-7.0f,14,68,14,new Dilation(-3.5f,-17.0f,-3.5f))
            .uv(116,168).cuboid(-10.0f,-6.5f,-11.0f,20,28,22,new Dilation(-5.0f,-7.0f,-5.5f))
            .uv(296,296).cuboid(-9.0f,9.5f,-9.0f,18,10,18,new Dilation(-4.5f,-2.5f,-4.5f))
            .uv(180,354).cuboid(-8.0f,14.5f,-8.0f,16,4,16,new Dilation(-4.0f,-1.0f,-4.0f))
            .uv(440,168).cuboid(-8.0f,13.5f,-9.0f,16,22,18,new Dilation(-4.0f,-5.5f,-4.5f))
            .uv(368,296).cuboid(-9.0f,26.0f,-10.0f,18,8,20,new Dilation(-4.5f,-2.0f,-5.0f))
            .uv(0,354).cuboid(-9.0f,31.06f,-10.0f,18,2,20,new Dilation(-4.46875f,-0.5f,-4.96875f))
            .uv(244,262).cuboid(-6.25f,29.5f,-12.0f,8,10,22,new Dilation(-2.0f,-2.5f,-5.5f))
            .uv(244,262).cuboid(-1.75f,29.5f,-12.0f,8,10,22,new Dilation(-2.0f,-2.5f,-5.5f))
            .uv(286,394).cuboid(-7.0f,18.26f,-6.21f,14,2,2,new Dilation(-3.5f,-0.5f,-0.5f))
            .uv(76,354).cuboid(-6.45f,28.96f,-10.03f,6,10,12,new Dilation(-1.5f,-2.5f,-3.0f))
            .uv(124,376).cuboid(-6.45f,34.26f,-10.16f,6,4,12,new Dilation(-1.46875f,-1.0f,-3.0f))
            .uv(76,354).cuboid(-3.0f,28.96f,-10.03f,6,10,12,new Dilation(-1.5f,-2.5f,-3.0f))
            .uv(124,376).cuboid(-3.0f,34.26f,-10.16f,6,4,12,new Dilation(-1.46875f,-1.0f,-3.0f))
            .uv(76,354).cuboid(0.45f,28.96f,-10.03f,6,10,12,new Dilation(-1.5f,-2.5f,-3.0f))
            .uv(124,376).cuboid(0.45f,34.26f,-10.16f,6,4,12,new Dilation(-1.46875f,-1.0f,-3.0f)),ModelTransform.NONE);
        root.addChild("frontRight",ModelPartBuilder.create()
            .uv(292,354).cuboid(-3.0f,-5.0f,-7.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f))
            .uv(124,376).cuboid(-3.0f,0.3f,-7.3f,6,4,12,new Dilation(-1.40625f,-1.0f,-3.0f)),ModelTransform.of(-3.45f,33.9f,-3.7f,0f,0f,0f));
        root.addChild("frontMiddle",ModelPartBuilder.create()
            .uv(292,354).cuboid(-3.0f,-5.0f,-7.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f))
            .uv(124,376).cuboid(-3.0f,0.3f,-7.3f,6,4,12,new Dilation(-1.46875f,-1.0f,-3.0f)),ModelTransform.of(0f,33.9f,-3.7f,0f,0f,0f));
        root.addChild("frontLeft",ModelPartBuilder.create()
            .uv(292,354).cuboid(-3.0f,-5.0f,-7.0f,6,10,10,new Dilation(-1.5f,-2.5f,-2.5f))
            .uv(124,376).cuboid(-3.0f,0.3f,-7.3f,6,4,12,new Dilation(-1.40625f,-1.0f,-3.0f)),ModelTransform.of(3.45f,33.9f,-3.7f,0f,0f,0f));
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(0,296).cuboid(-18.0f,-24.0f,-19.0f,36,8,22,new Dilation(-9.0f,-2.0f,-5.5f))
            .uv(116,296).cuboid(-10.7f,-18.5f,-17.0f,4,18,12,new Dilation(-1.0f,-4.5f,-3.0f))
            .uv(116,296).cuboid(6.7f,-18.5f,-17.0f,4,18,12,new Dilation(-1.0f,-4.5f,-3.0f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(216,222).cuboid(-13.0f,-4.0f,-13.0f,26,12,26,new Dilation(-6.5f,-3.0f,-6.5f))
            .uv(348,222).cuboid(-11.0f,22.5f,-13.0f,22,10,26,new Dilation(-5.5f,-2.46875f,-6.5f)),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(200,168).cuboid(-12.5f,-17.0f,-5.3f,6,28,22,new Dilation(-1.5f,-6.96875f,-5.5f))
            .uv(200,168).cuboid(6.5f,-17.0f,-5.3f,6,28,22,new Dilation(-1.5f,-6.96875f,-5.5f)),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(308,326).cuboid(-17.0f,-14.9f,-13.9f,34,4,20,new Dilation(-8.5f,-1.0f,-5.0f))
            .uv(0,376).cuboid(-8.0f,-14.9f,-11.9f,16,2,16,new Dilation(-4.0f,-0.5f,-4.0f))
            .uv(160,376).cuboid(-7.0f,-15.28f,-10.9f,14,2,14,new Dilation(-3.5f,-0.5f,-3.5f))
            .uv(266,394).cuboid(-3.0f,-16.2f,-9.9f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f))
            .uv(80,326).cuboid(-9.05f,-16.9f,-10.9f,2,14,14,new Dilation(-0.5f,-3.5f,-3.5f))
            .uv(80,326).cuboid(7.05f,-16.9f,-10.9f,2,14,14,new Dilation(-0.5f,-3.5f,-3.5f))
            .uv(112,354).cuboid(-9.4f,-17.9f,-5.9f,2,18,4,new Dilation(-0.5f,-4.46875f,-1.0f))
            .uv(112,354).cuboid(7.4f,-17.9f,-5.9f,2,18,4,new Dilation(-0.5f,-4.46875f,-1.0f))
            .uv(0,394).cuboid(-9.6f,-8.4f,-6.9f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(0,394).cuboid(7.6f,-8.4f,-6.9f,2,4,6,new Dilation(-0.5f,-1.0f,-1.5f))
            .uv(216,376).cuboid(-9.38f,-16.68f,-1.4f,2,14,2,new Dilation(-0.5f,-3.5f,-0.5f))
            .uv(216,376).cuboid(7.38f,-16.68f,-1.4f,2,14,2,new Dilation(-0.5f,-3.5f,-0.5f)),ModelTransform.NONE);
        saddle.addChild("facet26",ModelPartBuilder.create()
            .uv(56,394).cuboid(-9.0f,-3.0f,-2.0f,18,6,4,new Dilation(-4.5f,-1.5f,-1.0f)),ModelTransform.of(0f,-14.15f,0.1f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet27",ModelPartBuilder.create()
            .uv(198,394).cuboid(-8.0f,-2.0f,-2.0f,16,4,4,new Dilation(-3.96875f,-1.0f,-1.0f)),ModelTransform.of(0f,-14.25f,-7.9f,0.24435f,0.0f,0.0f));
        horn.addChild("facet28",ModelPartBuilder.create()
            .uv(304,262).cuboid(-7.0f,-10.0f,-6.0f,14,20,12,new Dilation(-3.5f,-5.0f,-3.0f)),ModelTransform.of(0f,-0.27f,-6.83f,-0.12217f,0.0f,0.0f));
        horn.addChild("facet29",ModelPartBuilder.create()
            .uv(224,376).cuboid(-6.0f,-3.0f,-5.0f,12,6,10,new Dilation(-3.0f,-1.5f,-2.5f)),ModelTransform.of(0f,-5.93f,-7.71f,0.20944f,0.0f,0.0f));
        horn.addChild("facet30",ModelPartBuilder.create()
            .uv(268,376).cuboid(-5.0f,-4.0f,-4.0f,10,8,8,new Dilation(-2.46875f,-2.0f,-2.0f)),ModelTransform.of(0f,5.26f,-7.05f,-0.22689f,0.0f,0.0f));
        horn.addChild("facet31",ModelPartBuilder.create()
            .uv(64,376).cuboid(-5.0f,-6.0f,-3.0f,10,12,6,new Dilation(-2.5f,-3.0f,-1.5f)),ModelTransform.of(0f,-0.15f,-10f,-0.27925f,0.0f,0.0f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(320,222).cuboid(-3.0f,-15.0f,-4.0f,6,30,8,new Dilation(-1.5f,-7.5f,-2.0f)),ModelTransform.of(-9.26f,-1.4f,12.45f,-0.22689f,0.0f,-0.10472f));
        body.addChild("facet33",ModelPartBuilder.create()
            .uv(320,222).cuboid(-3.0f,-15.0f,-4.0f,6,30,8,new Dilation(-1.5f,-7.5f,-2.0f)),ModelTransform.of(9.26f,-1.4f,12.45f,-0.22689f,0.0f,0.10472f));
        head.addChild("facet34",ModelPartBuilder.create()
            .uv(256,168).cuboid(-4.0f,-10.0f,-11.0f,8,20,22,new Dilation(-2.0f,-5.0f,-5.46875f)),ModelTransform.of(-8.52f,-8.34f,-7f,0.0f,0.0f,0.15708f));
        head.addChild("facet35",ModelPartBuilder.create()
            .uv(256,168).cuboid(-4.0f,-10.0f,-11.0f,8,20,22,new Dilation(-2.0f,-5.0f,-5.46875f)),ModelTransform.of(8.52f,-8.34f,-7f,0.0f,0.0f,-0.15708f));
        front.addChild("facet36",ModelPartBuilder.create()
            .uv(148,296).cuboid(-2.0f,-6.0f,-9.0f,4,12,18,new Dilation(-1.0f,-3.0f,-4.46875f)),ModelTransform.of(-4.42f,21.0f,-1f,0.0f,0.0f,0.10472f));
        front.addChild("facet37",ModelPartBuilder.create()
            .uv(148,296).cuboid(-2.0f,-6.0f,-9.0f,4,12,18,new Dilation(-1.0f,-3.0f,-4.46875f)),ModelTransform.of(4.42f,21.0f,-1f,0.0f,0.0f,-0.10472f));
        hind.addChild("facet38",ModelPartBuilder.create()
            .uv(148,296).cuboid(-2.0f,-6.0f,-9.0f,4,12,18,new Dilation(-1.0f,-3.0f,-4.46875f)),ModelTransform.of(-4.42f,21.0f,-1f,0.0f,0.0f,0.10472f));
        hind.addChild("facet39",ModelPartBuilder.create()
            .uv(148,296).cuboid(-2.0f,-6.0f,-9.0f,4,12,18,new Dilation(-1.0f,-3.0f,-4.46875f)),ModelTransform.of(4.42f,21.0f,-1f,0.0f,0.0f,-0.10472f));
        body.addChild("facet40",ModelPartBuilder.create()
            .uv(192,296).cuboid(-4.0f,-6.0f,-9.0f,8,12,18,new Dilation(-2.0f,-3.0f,-4.5f)),ModelTransform.of(-8.94f,-3.1f,-6.8f,-0.31416f,-0.15708f,-0.22689f));
        body.addChild("facet41",ModelPartBuilder.create()
            .uv(192,296).cuboid(-4.0f,-6.0f,-9.0f,8,12,18,new Dilation(-2.0f,-3.0f,-4.5f)),ModelTransform.of(8.94f,-3.1f,-6.8f,-0.31416f,0.15708f,0.22689f));
        body.addChild("facet42",ModelPartBuilder.create()
            .uv(428,376).cuboid(-1.0f,-2.0f,-5.0f,2,4,10,new Dilation(-0.5f,-1.0f,-2.5f)),ModelTransform.of(-10.74f,-3.2f,-6.3f,-0.31416f,-0.13963f,-0.20944f));
        body.addChild("facet43",ModelPartBuilder.create()
            .uv(428,376).cuboid(-1.0f,-2.0f,-5.0f,2,4,10,new Dilation(-0.5f,-1.0f,-2.5f)),ModelTransform.of(10.74f,-3.2f,-6.3f,-0.31416f,0.13963f,0.20944f));
        body.addChild("facet44",ModelPartBuilder.create()
            .uv(244,296).cuboid(-4.0f,-6.0f,-9.0f,8,12,18,new Dilation(-2.0f,-3.0f,-4.5f)),ModelTransform.of(-8.73f,-0.26f,-5.34f,-0.31416f,-0.15708f,-0.08727f));
        body.addChild("facet45",ModelPartBuilder.create()
            .uv(244,296).cuboid(-4.0f,-6.0f,-9.0f,8,12,18,new Dilation(-2.0f,-3.0f,-4.5f)),ModelTransform.of(8.73f,-0.26f,-5.34f,-0.31416f,0.15708f,0.08727f));
        body.addChild("facet46",ModelPartBuilder.create()
            .uv(428,376).cuboid(-1.0f,-2.0f,-5.0f,2,4,10,new Dilation(-0.5f,-1.0f,-2.5f)),ModelTransform.of(-10.52f,-0.4f,-4.84f,-0.31416f,-0.13963f,-0.20944f));
        body.addChild("facet47",ModelPartBuilder.create()
            .uv(428,376).cuboid(-1.0f,-2.0f,-5.0f,2,4,10,new Dilation(-0.5f,-1.0f,-2.5f)),ModelTransform.of(10.52f,-0.4f,-4.84f,-0.31416f,0.13963f,0.20944f));
        body.addChild("facet48",ModelPartBuilder.create()
            .uv(192,296).cuboid(-4.0f,-6.0f,-9.0f,8,12,18,new Dilation(-2.0f,-3.0f,-4.5f)),ModelTransform.of(-8.52f,2.58f,-3.88f,-0.31416f,-0.15708f,0.05236f));
        body.addChild("facet49",ModelPartBuilder.create()
            .uv(192,296).cuboid(-4.0f,-6.0f,-9.0f,8,12,18,new Dilation(-2.0f,-3.0f,-4.5f)),ModelTransform.of(8.52f,2.58f,-3.88f,-0.31416f,0.15708f,-0.05236f));
        body.addChild("facet50",ModelPartBuilder.create()
            .uv(428,376).cuboid(-1.0f,-2.0f,-5.0f,2,4,10,new Dilation(-0.5f,-1.0f,-2.5f)),ModelTransform.of(-10.3f,2.4f,-3.38f,-0.31416f,-0.13963f,-0.20944f));
        body.addChild("facet51",ModelPartBuilder.create()
            .uv(428,376).cuboid(-1.0f,-2.0f,-5.0f,2,4,10,new Dilation(-0.5f,-1.0f,-2.5f)),ModelTransform.of(10.3f,2.4f,-3.38f,-0.31416f,0.13963f,0.20944f));
        head.addChild("facet52",ModelPartBuilder.create()
            .uv(112,326).cuboid(-3.0f,-7.0f,-7.0f,6,14,14,new Dilation(-1.5f,-3.5f,-3.5f)),ModelTransform.of(-8.23f,-9.55f,-7.33f,0.19199f,-0.13963f,-0.15708f));
        head.addChild("facet53",ModelPartBuilder.create()
            .uv(112,326).cuboid(-3.0f,-7.0f,-7.0f,6,14,14,new Dilation(-1.5f,-3.5f,-3.5f)),ModelTransform.of(8.23f,-9.55f,-7.33f,0.19199f,0.13963f,0.15708f));
        head.addChild("facet54",ModelPartBuilder.create()
            .uv(96,376).cuboid(-2.0f,-4.0f,-5.0f,4,8,10,new Dilation(-1.0f,-2.0f,-2.5f)),ModelTransform.of(-9.24f,-8.34f,-6.29f,0.29671f,-0.15708f,-0.20944f));
        head.addChild("facet55",ModelPartBuilder.create()
            .uv(96,376).cuboid(-2.0f,-4.0f,-5.0f,4,8,10,new Dilation(-1.0f,-2.0f,-2.5f)),ModelTransform.of(9.24f,-8.34f,-6.29f,0.29671f,0.15708f,0.20944f));
        neck.addChild("facet56",ModelPartBuilder.create()
            .uv(0,262).cuboid(-3.0f,-7.0f,-10.0f,6,14,20,new Dilation(-1.5f,-3.5f,-5.0f)),ModelTransform.of(-5.76f,4.37f,-8f,0.27925f,-0.10472f,-0.19199f));
        neck.addChild("facet57",ModelPartBuilder.create()
            .uv(0,262).cuboid(-3.0f,-7.0f,-10.0f,6,14,20,new Dilation(-1.5f,-3.5f,-5.0f)),ModelTransform.of(5.76f,4.37f,-8f,0.27925f,0.10472f,0.19199f));
        front.addChild("facet58",ModelPartBuilder.create()
            .uv(452,376).cuboid(-7.0f,-5.0f,-2.0f,14,10,4,new Dilation(-3.46875f,-2.5f,-1.0f)),ModelTransform.of(0f,12.3f,-3.49f,0.15708f,0.0f,0.0f));
        front.addChild("facet59",ModelPartBuilder.create()
            .uv(452,376).cuboid(-7.0f,-5.0f,-2.0f,14,10,4,new Dilation(-3.4375f,-2.5f,-1.0f)),ModelTransform.of(0f,16.3f,-3.49f,0.15708f,0.0f,0.0f));
        front.addChild("facet60",ModelPartBuilder.create()
            .uv(452,376).cuboid(-7.0f,-5.0f,-2.0f,14,10,4,new Dilation(-3.46875f,-2.5f,-1.0f)),ModelTransform.of(0f,20.3f,-3.49f,0.15708f,0.0f,0.0f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(4.52f,-10.95f,-14.1f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(100,394).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(238,394).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.845f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(252,394).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.845f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=4f; socket.yScale=2f; socket.zScale=1f;
        return model;
    }
}
