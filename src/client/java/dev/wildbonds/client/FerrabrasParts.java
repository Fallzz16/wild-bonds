package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class FerrabrasParts {
    static final int CREST=28;
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var frame=root.addChild("frame",ModelPartBuilder.create()
            .uv(116,212).cuboid(-14.5f,-22f,-8.5f,29,21,9)
            .uv(352,300).cuboid(-14.0f,-23.5f,-8.8f,28,4,18)
            .uv(322,366).cuboid(-12.0f,-24f,-5.4f,24,3,15)
            .uv(184,104).cuboid(-15.6f,-21.77f,-3.5f,8,22,15)
            .uv(184,104).cuboid(7.6f,-21.77f,-3.5f,8,22,15)
            .uv(204,300).cuboid(-11.5f,-2.23f,-7.1f,23,5,18)
            .uv(400,366).cuboid(-14.12f,-9.55f,-11.39f,14,12,6,new Dilation(-3.5f,-3.0f,-1.5f))
            .uv(400,366).cuboid(0.12f,-9.55f,-11.39f,14,12,6,new Dilation(-3.5f,-3.0f,-1.5f))
            .uv(0,324).cuboid(-12.0f,-0.73f,-8.2f,24,7,15)
            .uv(360,386).cuboid(-9.0f,2.43f,-6.0f,18,5,12)
            .uv(456,446).cuboid(-10.5f,-0.04f,-9.12f,21,2,2)
            .uv(230,104).cuboid(-11.0f,-29.87f,-4.2f,22,12,24,new Dilation(-5.5f,-3.0f,-6.0f))
            .uv(104,178).cuboid(-8.0f,-30.0f,-2.3f,16,10,22,new Dilation(-4.0f,-2.5f,-5.5f))
            .uv(0,346).cuboid(-6.0f,-28.95f,-3.0f,12,8,12,new Dilation(-3.0f,-2.0f,-3.0f))
            .uv(48,346).cuboid(-4.0f,-33.55f,-2.0f,8,10,10,new Dilation(-2.0f,-2.5f,-2.5f))
            .uv(158,434).cuboid(-3.0f,-33.25f,0.0f,6,4,6,new Dilation(-1.5f,-1.0f,-1.5f))
            .uv(112,446).cuboid(-1.0f,-33.45f,1.0f,2,2,4,new Dilation(-0.5f,-0.5f,-1.0f))
            .uv(188,404).cuboid(-2.96f,-34.85f,2.0f,2,12,2,new Dilation(-0.5f,-3.0f,-0.5f))
            .uv(188,404).cuboid(0.96f,-34.85f,2.0f,2,12,2,new Dilation(-0.5f,-3.0f,-0.5f))
            .uv(84,346).cuboid(-8.0f,-20f,-0.39f,16,18,2)
            .uv(104,434).cuboid(-9.5f,-22.34f,5.11f,19,3,8)
            .uv(212,454).cuboid(-8.5f,-20.34f,11.0f,17,1,2)
            .uv(296,274).cuboid(-10.53f,-20f,6.31f,3,19,6)
            .uv(296,274).cuboid(7.53f,-20f,6.31f,3,19,6)
            .uv(226,366).cuboid(-8.44f,-19.33f,9.62f,1,17,2)
            .uv(226,366).cuboid(7.44f,-19.33f,9.62f,1,17,2)
            .uv(104,434).cuboid(-9.5f,-2.34f,6.1f,19,3,8)
            .uv(124,446).cuboid(-14.0f,-2.93f,13.26f,28,4,2,new Dilation(-7.0f,-1.0f,-0.5f))
            .uv(314,274).cuboid(-15.0f,-0.96f,1.0f,30,6,18,new Dilation(-7.5f,-1.5f,-4.5f))
            .uv(182,434).cuboid(-8.21f,-3.72f,13.71f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f))
            .uv(182,434).cuboid(6.21f,-3.72f,13.71f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f)),ModelTransform.NONE);
        frame.addChild("facet0",ModelPartBuilder.create()
            .uv(276,142).cuboid(-3.0f,-7.5f,-9.5f,6,15,19),ModelTransform.of(-13.14f,-13.24f,1f,0.0f,0.0f,0.10472f));
        frame.addChild("facet1",ModelPartBuilder.create()
            .uv(276,142).cuboid(-3.0f,-7.5f,-9.5f,6,15,19),ModelTransform.of(13.14f,-13.24f,1f,0.0f,0.0f,-0.10472f));
        frame.addChild("facet2",ModelPartBuilder.create()
            .uv(0,104).cuboid(-16.0f,-13.0f,-6.0f,32,26,12,new Dilation(-8.0f,-6.5f,-3.0f)),ModelTransform.of(-8.4f,-14.93f,-8.8f,0.0f,0.0f,0.15708f));
        frame.addChild("facet3",ModelPartBuilder.create()
            .uv(0,104).cuboid(-16.0f,-13.0f,-6.0f,32,26,12,new Dilation(-8.0f,-6.5f,-3.0f)),ModelTransform.of(8.4f,-14.93f,-8.8f,0.0f,0.0f,-0.15708f));
        frame.addChild("facet4",ModelPartBuilder.create()
            .uv(68,244).cuboid(-13.0f,-8.0f,-6.0f,26,16,12,new Dilation(-6.5f,-4.0f,-3.0f)),ModelTransform.of(-9.52f,-18.65f,-10.03f,0.0f,0.0f,0.22689f));
        frame.addChild("facet5",ModelPartBuilder.create()
            .uv(68,244).cuboid(-13.0f,-8.0f,-6.0f,26,16,12,new Dilation(-6.5f,-4.0f,-3.0f)),ModelTransform.of(9.52f,-18.65f,-10.03f,0.0f,0.0f,-0.22689f));
        frame.addChild("facet6",ModelPartBuilder.create()
            .uv(120,346).cuboid(-12.0f,-5.0f,-5.0f,24,10,10,new Dilation(-6.0f,-2.5f,-2.5f)),ModelTransform.of(-9.34f,-13.64f,-9.86f,0.0f,0.0f,0.2618f));
        frame.addChild("facet7",ModelPartBuilder.create()
            .uv(120,346).cuboid(-12.0f,-5.0f,-5.0f,24,10,10,new Dilation(-6.0f,-2.5f,-2.5f)),ModelTransform.of(9.34f,-13.64f,-9.86f,0.0f,0.0f,-0.2618f));
        frame.addChild("facet8",ModelPartBuilder.create()
            .uv(440,366).cuboid(-9.0f,-5.0f,-4.0f,18,10,8,new Dilation(-4.5f,-2.5f,-2.0f)),ModelTransform.of(-8.3f,-7.73f,-8.91f,0.0f,0.0f,0.31416f));
        frame.addChild("facet9",ModelPartBuilder.create()
            .uv(440,366).cuboid(-9.0f,-5.0f,-4.0f,18,10,8,new Dilation(-4.5f,-2.5f,-2.0f)),ModelTransform.of(8.3f,-7.73f,-8.91f,0.0f,0.0f,-0.31416f));
        frame.addChild("facet10",ModelPartBuilder.create()
            .uv(184,446).cuboid(-11.0f,-1.0f,-2.0f,22,2,4,new Dilation(-5.5f,-0.5f,-1.0f)),ModelTransform.of(-9.31f,-14.77f,-12.54f,0.0f,0.0f,0.24435f));
        frame.addChild("facet11",ModelPartBuilder.create()
            .uv(184,446).cuboid(-11.0f,-1.0f,-2.0f,22,2,4,new Dilation(-5.5f,-0.5f,-1.0f)),ModelTransform.of(9.31f,-14.77f,-12.54f,0.0f,0.0f,-0.24435f));
        frame.addChild("facet12",ModelPartBuilder.create()
            .uv(322,104).cuboid(-12.0f,-12.0f,-6.0f,24,24,12,new Dilation(-6.0f,-6.0f,-3.0f)),ModelTransform.of(0f,-11.1f,-11.29f,0.0f,0.0f,0.7854f));
        frame.addChild("facet13",ModelPartBuilder.create()
            .uv(144,244).cuboid(-10.0f,-10.0f,-4.0f,20,20,8,new Dilation(-5.0f,-5.0f,-2.0f)),ModelTransform.of(0f,-11.08f,-13.17f,0.0f,0.0f,0.7854f));
        frame.addChild("facet14",ModelPartBuilder.create()
            .uv(78,324).cuboid(-8.0f,-8.0f,-3.0f,16,16,6,new Dilation(-4.0f,-4.0f,-1.5f)),ModelTransform.of(0f,-11.22f,-14.42f,0.0f,0.0f,0.7854f));
        frame.addChild("facet15",ModelPartBuilder.create()
            .uv(0,386).cuboid(-6.0f,-6.0f,-3.0f,12,12,6,new Dilation(-3.0f,-3.0f,-1.5f)),ModelTransform.of(0f,-11.21f,-15.18f,0.0f,0.0f,0.7854f));
        var reactor=root.addChild("reactor",ModelPartBuilder.create()
            .uv(0,454).cuboid(-8.8f,-22.31f,12.49f,6,2,2,new Dilation(-1.5f,-0.5f,-0.5f))
            .uv(0,454).cuboid(2.8f,-22.31f,12.49f,6,2,2,new Dilation(-1.5f,-0.5f,-0.5f)),ModelTransform.NONE);
        reactor.addChild("facet16",ModelPartBuilder.create()
            .uv(260,420).cuboid(-4.0f,-4.0f,-2.0f,8,8,4,new Dilation(-2.0f,-2.0f,-1.0f)),ModelTransform.of(0f,-11.3f,-16.53f,0.0f,0.0f,0.7854f));
        reactor.addChild("facet17",ModelPartBuilder.create()
            .uv(236,446).cuboid(-2.0f,-2.0f,-1.0f,4,4,2,new Dilation(-1.0f,-1.0f,-0.5f)),ModelTransform.of(0f,-11.11f,-17.54f,0.0f,0.0f,0.7854f));
        frame.addChild("facet18",ModelPartBuilder.create()
            .uv(440,434).cuboid(-2.0f,-2.0f,-2.0f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.of(0f,-17.35f,-15.3f,0.0f,0.0f,0.7854f));
        frame.addChild("facet19",ModelPartBuilder.create()
            .uv(440,434).cuboid(-2.0f,-2.0f,-2.0f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.of(0f,-4.94f,-15.3f,0.0f,0.0f,0.7854f));
        frame.addChild("facet20",ModelPartBuilder.create()
            .uv(440,434).cuboid(-2.0f,-2.0f,-2.0f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.of(-6.2f,-11.11f,-15.3f,0.0f,0.0f,0.7854f));
        frame.addChild("facet21",ModelPartBuilder.create()
            .uv(440,434).cuboid(-2.0f,-2.0f,-2.0f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.of(6.2f,-11.11f,-15.3f,0.0f,0.0f,0.7854f));
        frame.addChild("facet22",ModelPartBuilder.create()
            .uv(188,346).cuboid(-8.0f,-7.0f,-3.0f,16,14,6,new Dilation(-4.0f,-3.5f,-1.5f)),ModelTransform.of(0f,3.18f,-9f,0.12217f,0.0f,0.0f));
        frame.addChild("facet23",ModelPartBuilder.create()
            .uv(456,434).cuboid(-3.0f,-3.0f,-1.0f,6,6,2,new Dilation(-1.5f,-1.5f,-0.5f)),ModelTransform.of(0f,3.29f,-10.56f,0.12217f,0.0f,0.7854f));
        frame.addChild("facet24",ModelPartBuilder.create()
            .uv(232,346).cuboid(-7.0f,-6.0f,-4.0f,14,12,8,new Dilation(-3.5f,-3.0f,-2.0f)),ModelTransform.of(-9.61f,3.06f,-6.97f,0.0f,0.0f,-0.24435f));
        frame.addChild("facet25",ModelPartBuilder.create()
            .uv(232,346).cuboid(-7.0f,-6.0f,-4.0f,14,12,8,new Dilation(-3.5f,-3.0f,-2.0f)),ModelTransform.of(9.61f,3.06f,-6.97f,0.0f,0.0f,0.24435f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(0,0).cuboid(-16.0f,-20.71f,-15.0f,32,30,28,new Dilation(-8.0f,-7.5f,-7.0f))
            .uv(232,58).cuboid(-15.0f,-17.83f,-15.76f,30,14,28,new Dilation(-7.5f,-3.5f,-7.0f))
            .uv(0,274).cuboid(-11.0f,-16.22f,-11.71f,22,4,22,new Dilation(-5.5f,-1.0f,-5.5f))
            .uv(276,346).cuboid(-16.0f,-12.47f,-12.07f,32,12,8,new Dilation(-8.0f,-3.0f,-2.0f))
            .uv(122,324).cuboid(-13.0f,-6.54f,-13.04f,26,12,10,new Dilation(-6.5f,-3.0f,-2.5f))
            .uv(36,386).cuboid(-12.0f,-0.4f,-14.09f,24,6,12,new Dilation(-6.0f,-1.5f,-3.0f))
            .uv(180,178).cuboid(-13.19f,-16.0f,-10.65f,10,16,16,new Dilation(-2.5f,-4.0f,-4.0f))
            .uv(180,178).cuboid(3.19f,-16.0f,-10.65f,10,16,16,new Dilation(-2.5f,-4.0f,-4.0f))
            .uv(196,404).cuboid(-14.0f,-11.68f,-11.98f,28,10,4,new Dilation(-7.0f,-2.5f,-1.0f))
            .uv(284,420).cuboid(-16.0f,-11.71f,-14.41f,32,4,8,new Dilation(-8.0f,-1.0f,-2.0f))
            .uv(190,434).cuboid(-15.0f,-5.94f,-13.21f,30,4,6,new Dilation(-7.5f,-1.0f,-1.5f))
            .uv(364,420).cuboid(-9.36f,-5.1f,-12.04f,6,8,4,new Dilation(-1.5f,-2.0f,-1.0f))
            .uv(364,420).cuboid(3.36f,-5.1f,-12.04f,6,8,4,new Dilation(-1.5f,-2.0f,-1.0f)),ModelTransform.NONE);
        root.addChild("eyes",ModelPartBuilder.create()
            .uv(248,446).cuboid(-6.67f,-8.32f,-12.54f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f))
            .uv(248,446).cuboid(4.67f,-8.32f,-12.54f,2,4,2,new Dilation(-0.5f,-1.0f,-0.5f)),ModelTransform.NONE);
        head.addChild("facet26",ModelPartBuilder.create()
            .uv(200,244).cuboid(-3.0f,-7.0f,-7.0f,6,14,14,new Dilation(-1.5f,-3.5f,-3.5f)),ModelTransform.of(-10.02f,-8.27f,-2.94f,0.0f,0.0f,-0.15708f));
        head.addChild("facet27",ModelPartBuilder.create()
            .uv(200,244).cuboid(-3.0f,-7.0f,-7.0f,6,14,14,new Dilation(-1.5f,-3.5f,-3.5f)),ModelTransform.of(10.02f,-8.27f,-2.94f,0.0f,0.0f,0.15708f));
        frame.addChild("facet28",ModelPartBuilder.create()
            .uv(410,274).cuboid(-6.0f,-6.0f,-6.0f,12,12,12,new Dilation(-3.0f,-3.0f,-3.0f)),ModelTransform.of(0.0f,-25.535f,6.9555f,-0.36046f,0.0f,0.0f));
        frame.addChild("facet29",ModelPartBuilder.create()
            .uv(458,274).cuboid(-4.0f,-7.0f,-5.0f,8,14,10,new Dilation(-2.0f,-3.5f,-2.5f)),ModelTransform.of(0.0f,-30.215f,8.7195f,-0.36046f,0.0f,0.0f));
        frame.addChild("facet30",ModelPartBuilder.create()
            .uv(384,420).cuboid(-3.0f,-3.0f,-3.0f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f)),ModelTransform.of(0.0f,-33.725f,10.0425f,-0.36046f,0.0f,0.0f));
        frame.addChild("facet31",ModelPartBuilder.create()
            .uv(472,434).cuboid(-1.0f,-2.0f,-2.0f,2,4,4,new Dilation(-0.5f,-1.0f,-1.0f)),ModelTransform.of(0.0f,-35.285f,10.6305f,-0.36046f,0.0f,0.0f));
        frame.addChild("facet32",ModelPartBuilder.create()
            .uv(108,386).cuboid(-1.0f,-8.0f,-1.0f,2,16,2,new Dilation(-0.5f,-4.0f,-0.5f)),ModelTransform.of(-1.96f,-30.605f,8.8665f,-0.36046f,0.0f,-0.0f));
        frame.addChild("facet33",ModelPartBuilder.create()
            .uv(108,386).cuboid(-1.0f,-8.0f,-1.0f,2,16,2,new Dilation(-0.5f,-4.0f,-0.5f)),ModelTransform.of(1.96f,-30.605f,8.8665f,-0.36046f,0.0f,-0.0f));
        frame.addChild("facet34",ModelPartBuilder.create()
            .uv(88,274).cuboid(-7.0f,-7.0f,-6.0f,14,14,12,new Dilation(-3.5f,-3.5f,-3.0f)),ModelTransform.of(0.0f,-26.12f,10.7745f,-0.51712f,0.0f,0.0f));
        frame.addChild("facet35",ModelPartBuilder.create()
            .uv(240,244).cuboid(-5.0f,-9.0f,-5.0f,10,18,10,new Dilation(-2.5f,-4.5f,-2.5f)),ModelTransform.of(0.0f,-31.88f,14.0505f,-0.51712f,0.0f,0.0f));
        frame.addChild("facet36",ModelPartBuilder.create()
            .uv(408,420).cuboid(-4.0f,-3.0f,-3.0f,8,6,6,new Dilation(-2.0f,-1.5f,-1.5f)),ModelTransform.of(0.0f,-36.2f,16.5075f,-0.51712f,0.0f,0.0f));
        frame.addChild("facet37",ModelPartBuilder.create()
            .uv(484,434).cuboid(-2.0f,-2.0f,-2.0f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.of(0.0f,-38.12f,17.5995f,-0.51712f,0.0f,0.0f));
        frame.addChild("facet38",ModelPartBuilder.create()
            .uv(194,324).cuboid(-1.0f,-10.0f,-1.0f,2,20,2,new Dilation(-0.5f,-5.0f,-0.5f)),ModelTransform.of(-2.45f,-32.36f,14.3235f,-0.51712f,0.0f,-0.0f));
        frame.addChild("facet39",ModelPartBuilder.create()
            .uv(194,324).cuboid(-1.0f,-10.0f,-1.0f,2,20,2,new Dilation(-0.5f,-5.0f,-0.5f)),ModelTransform.of(2.45f,-32.36f,14.3235f,-0.51712f,0.0f,-0.0f));
        frame.addChild("facet40",ModelPartBuilder.create()
            .uv(280,244).cuboid(-7.0f,-8.0f,-6.0f,14,16,12,new Dilation(-3.5f,-4.0f,-3.0f)),ModelTransform.of(0.0f,-25.535f,14.9445f,-0.85999f,0.0f,0.0f));
        frame.addChild("facet41",ModelPartBuilder.create()
            .uv(192,212).cuboid(-5.0f,-10.0f,-5.0f,10,20,10,new Dilation(-2.5f,-5.0f,-2.5f)),ModelTransform.of(0.0f,-30.215f,20.3805f,-0.85999f,0.0f,0.0f));
        frame.addChild("facet42",ModelPartBuilder.create()
            .uv(260,404).cuboid(-4.0f,-4.0f,-3.0f,8,8,6,new Dilation(-2.0f,-2.0f,-1.5f)),ModelTransform.of(0.0f,-33.725f,24.4575f,-0.85999f,0.0f,0.0f));
        frame.addChild("facet43",ModelPartBuilder.create()
            .uv(484,434).cuboid(-2.0f,-2.0f,-2.0f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.of(0.0f,-35.285f,26.2695f,-0.85999f,0.0f,0.0f));
        frame.addChild("facet44",ModelPartBuilder.create()
            .uv(494,274).cuboid(-1.0f,-11.0f,-1.0f,2,22,2,new Dilation(-0.5f,-5.5f,-0.5f)),ModelTransform.of(-2.45f,-30.605f,20.8335f,-0.85999f,0.0f,-0.0f));
        frame.addChild("facet45",ModelPartBuilder.create()
            .uv(494,274).cuboid(-1.0f,-11.0f,-1.0f,2,22,2,new Dilation(-0.5f,-5.5f,-0.5f)),ModelTransform.of(2.45f,-30.605f,20.8335f,-0.85999f,0.0f,-0.0f));
        frame.addChild("facet46",ModelPartBuilder.create()
            .uv(232,212).cuboid(-6.0f,-9.0f,-6.0f,12,18,12,new Dilation(-3.0f,-4.5f,-3.0f)),ModelTransform.of(0.0f,-24.58f,16.9f,-1.10715f,0.0f,0.0f));
        frame.addChild("facet47",ModelPartBuilder.create()
            .uv(232,178).cuboid(-4.0f,-11.0f,-5.0f,8,22,10,new Dilation(-2.0f,-5.5f,-2.5f)),ModelTransform.of(0.0f,-28.18f,24.1f,-1.10715f,0.0f,0.0f));
        frame.addChild("facet48",ModelPartBuilder.create()
            .uv(288,404).cuboid(-3.0f,-4.0f,-3.0f,6,8,6,new Dilation(-1.5f,-2.0f,-1.5f)),ModelTransform.of(0.0f,-30.88f,29.5f,-1.10715f,0.0f,0.0f));
        frame.addChild("facet49",ModelPartBuilder.create()
            .uv(262,434).cuboid(-1.0f,-3.0f,-2.0f,2,6,4,new Dilation(-0.5f,-1.5f,-1.0f)),ModelTransform.of(0.0f,-32.08f,31.9f,-1.10715f,0.0f,0.0f));
        frame.addChild("facet50",ModelPartBuilder.create()
            .uv(140,274).cuboid(-1.0f,-12.0f,-1.0f,2,24,2,new Dilation(-0.5f,-6.0f,-0.5f)),ModelTransform.of(-1.96f,-28.48f,24.7f,-1.10715f,0.0f,-0.0f));
        frame.addChild("facet51",ModelPartBuilder.create()
            .uv(140,274).cuboid(-1.0f,-12.0f,-1.0f,2,24,2,new Dilation(-0.5f,-6.0f,-0.5f)),ModelTransform.of(1.96f,-28.48f,24.7f,-1.10715f,0.0f,-0.0f));
        frame.addChild("facet52",ModelPartBuilder.create()
            .uv(280,212).cuboid(-5.0f,-9.0f,-6.0f,10,18,12,new Dilation(-2.5f,-4.5f,-3.0f)),ModelTransform.of(0.0f,-23.625f,17.095f,-1.24905f,0.0f,0.0f));
        frame.addChild("facet53",ModelPartBuilder.create()
            .uv(268,178).cuboid(-3.0f,-11.0f,-5.0f,6,22,10,new Dilation(-1.5f,-5.5f,-2.5f)),ModelTransform.of(0.0f,-26.145f,24.655f,-1.24905f,0.0f,0.0f));
        frame.addChild("facet54",ModelPartBuilder.create()
            .uv(312,404).cuboid(-2.0f,-4.0f,-3.0f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.of(0.0f,-28.035f,30.325f,-1.24905f,0.0f,0.0f));
        frame.addChild("facet55",ModelPartBuilder.create()
            .uv(262,434).cuboid(-1.0f,-3.0f,-2.0f,2,6,4,new Dilation(-0.5f,-1.5f,-1.0f)),ModelTransform.of(0.0f,-28.875f,32.845f,-1.24905f,0.0f,0.0f));
        frame.addChild("facet56",ModelPartBuilder.create()
            .uv(140,274).cuboid(-1.0f,-12.0f,-1.0f,2,24,2,new Dilation(-0.5f,-6.0f,-0.5f)),ModelTransform.of(-1.47f,-26.355f,25.285f,-1.24905f,0.0f,-0.0f));
        frame.addChild("facet57",ModelPartBuilder.create()
            .uv(140,274).cuboid(-1.0f,-12.0f,-1.0f,2,24,2,new Dilation(-0.5f,-6.0f,-0.5f)),ModelTransform.of(1.47f,-26.355f,25.285f,-1.24905f,0.0f,-0.0f));
        frame.addChild("facet58",ModelPartBuilder.create()
            .uv(356,346).cuboid(-5.0f,-5.0f,-5.0f,10,10,10,new Dilation(-2.5f,-2.5f,-2.5f)),ModelTransform.of(-13.63f,-20.25f,10.0f,-0.89961f,0.0f,-0.66491f));
        frame.addChild("facet59",ModelPartBuilder.create()
            .uv(356,346).cuboid(-5.0f,-5.0f,-5.0f,10,10,10,new Dilation(-2.5f,-2.5f,-2.5f)),ModelTransform.of(13.63f,-20.25f,10.0f,-0.89961f,0.0f,0.66491f));
        frame.addChild("facet60",ModelPartBuilder.create()
            .uv(324,212).cuboid(-4.0f,-11.0f,-4.0f,8,22,8,new Dilation(-2.0f,-5.5f,-2.0f)),ModelTransform.of(-15.775f,-24.155f,16.5f,-0.99844f,0.0f,-0.4135f));
        frame.addChild("facet61",ModelPartBuilder.create()
            .uv(324,212).cuboid(-4.0f,-11.0f,-4.0f,8,22,8,new Dilation(-2.0f,-5.5f,-2.0f)),ModelTransform.of(15.775f,-24.155f,16.5f,-0.99844f,0.0f,0.4135f));
        frame.addChild("facet62",ModelPartBuilder.create()
            .uv(274,434).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(-17.095f,-27.58f,22.0f,-0.90499f,0.0f,-0.19864f));
        frame.addChild("facet63",ModelPartBuilder.create()
            .uv(274,434).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(17.095f,-27.58f,22.0f,-0.90499f,0.0f,0.19864f));
        frame.addChild("facet64",ModelPartBuilder.create()
            .uv(356,346).cuboid(-5.0f,-5.0f,-5.0f,10,10,10,new Dilation(-2.5f,-2.5f,-2.5f)),ModelTransform.of(-13.63f,-13.25f,10.0f,-0.89961f,0.0f,-0.66491f));
        frame.addChild("facet65",ModelPartBuilder.create()
            .uv(356,346).cuboid(-5.0f,-5.0f,-5.0f,10,10,10,new Dilation(-2.5f,-2.5f,-2.5f)),ModelTransform.of(13.63f,-13.25f,10.0f,-0.89961f,0.0f,0.66491f));
        frame.addChild("facet66",ModelPartBuilder.create()
            .uv(202,324).cuboid(-4.0f,-7.0f,-4.0f,8,14,8,new Dilation(-2.0f,-3.5f,-2.0f)),ModelTransform.of(-15.775f,-16.09f,15.0f,-0.98949f,0.0f,-0.63234f));
        frame.addChild("facet67",ModelPartBuilder.create()
            .uv(202,324).cuboid(-4.0f,-7.0f,-4.0f,8,14,8,new Dilation(-2.0f,-3.5f,-2.0f)),ModelTransform.of(15.775f,-16.09f,15.0f,-0.98949f,0.0f,0.63234f));
        frame.addChild("facet68",ModelPartBuilder.create()
            .uv(274,434).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(-17.095f,-18.24f,19.0f,-1.04442f,0.0f,-0.27003f));
        frame.addChild("facet69",ModelPartBuilder.create()
            .uv(274,434).cuboid(-2.0f,-3.0f,-2.0f,4,6,4,new Dilation(-1.0f,-1.5f,-1.0f)),ModelTransform.of(17.095f,-18.24f,19.0f,-1.04442f,0.0f,0.27003f));
        frame.addChild("facet70",ModelPartBuilder.create()
            .uv(356,346).cuboid(-5.0f,-5.0f,-5.0f,10,10,10,new Dilation(-2.5f,-2.5f,-2.5f)),ModelTransform.of(-13.63f,-6.25f,10.0f,-0.89961f,0.0f,-0.66491f));
        frame.addChild("facet71",ModelPartBuilder.create()
            .uv(356,346).cuboid(-5.0f,-5.0f,-5.0f,10,10,10,new Dilation(-2.5f,-2.5f,-2.5f)),ModelTransform.of(13.63f,-6.25f,10.0f,-0.89961f,0.0f,0.66491f));
        frame.addChild("facet72",ModelPartBuilder.create()
            .uv(116,386).cuboid(-4.0f,-5.0f,-4.0f,8,10,8,new Dilation(-2.0f,-2.5f,-2.0f)),ModelTransform.of(-15.775f,-8.38f,14.0f,-0.94022f,0.0f,-0.92387f));
        frame.addChild("facet73",ModelPartBuilder.create()
            .uv(116,386).cuboid(-4.0f,-5.0f,-4.0f,8,10,8,new Dilation(-2.0f,-2.5f,-2.0f)),ModelTransform.of(15.775f,-8.38f,14.0f,-0.94022f,0.0f,0.92387f));
        frame.addChild("facet74",ModelPartBuilder.create()
            .uv(484,434).cuboid(-2.0f,-2.0f,-2.0f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.of(-17.095f,-9.68f,17.0f,-1.14987f,0.0f,-0.35354f));
        frame.addChild("facet75",ModelPartBuilder.create()
            .uv(484,434).cuboid(-2.0f,-2.0f,-2.0f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.of(17.095f,-9.68f,17.0f,-1.14987f,0.0f,0.35354f));
        root.addChild("arm",ModelPartBuilder.create()
            .uv(28,244).cuboid(-5.0f,-4f,-5.0f,10,19,10)
            .uv(120,0).cuboid(-15.0f,-13.16f,-16.0f,30,26,32,new Dilation(-7.5f,-6.5f,-8.0f))
            .uv(332,244).cuboid(-8.0f,-8.3f,-8.86f,16,11,17)
            .uv(300,178).cuboid(-12.0f,-11.59f,-13.31f,24,6,26,new Dilation(-6.0f,-1.5f,-6.5f))
            .uv(432,324).cuboid(-8.0f,1.84f,-9.08f,16,4,17)
            .uv(0,142).cuboid(-15.0f,3.64f,-16.54f,30,4,32,new Dilation(-7.5f,-1.0f,-8.0f))
            .uv(88,104).cuboid(-12.0f,6.5f,-12.0f,24,14,24,new Dilation(-6.0f,-3.5f,-6.0f))
            .uv(420,386).cuboid(-10.0f,-9.17f,6.08f,20,12,4,new Dilation(-5.0f,-3.0f,-1.0f))
            .uv(256,446).cuboid(-10.0f,-1.36f,6.11f,20,2,4,new Dilation(-5.0f,-0.5f,-1.0f))
            .uv(148,386).cuboid(-5.31f,2.88f,-6.93f,4,14,4,new Dilation(-1.0f,-3.5f,-1.0f))
            .uv(148,386).cuboid(1.31f,2.88f,-6.93f,4,14,4,new Dilation(-1.0f,-3.5f,-1.0f))
            .uv(468,386).cuboid(-8.0f,8.9f,-8.17f,16,10,6,new Dilation(-4.0f,-2.5f,-1.5f)),ModelTransform.NONE);
        var mark=root.addChild("mark",ModelPartBuilder.create()
            .uv(164,386).cuboid(-5.0f,-10.0f,-12.46f,10,4,14,new Dilation(-2.5f,-1.0f,-3.5f))
            .uv(234,324).cuboid(-5.0f,-13.23f,-10.04f,10,20,2,new Dilation(-2.5f,-5.0f,-0.5f))
            .uv(16,454).cuboid(-1.0f,-4.99f,-10.96f,2,2,2,new Dilation(-0.5f,-0.5f,-0.5f)),ModelTransform.NONE);
        mark.addChild("facet76",ModelPartBuilder.create()
            .uv(0,446).cuboid(-3.0f,-3.0f,-1.0f,6,6,2,new Dilation(-1.5f,-1.5f,-0.5f)),ModelTransform.of(0f,-3.97f,-9.48f,0.0f,0.0f,0.7854f));
        var badge=root.addChild("badge",ModelPartBuilder.create(),ModelTransform.NONE);
        badge.addChild("facet77",ModelPartBuilder.create()
            .uv(332,404).cuboid(-6.0f,-6.0f,-1.0f,12,12,2,new Dilation(-3.0f,-3.0f,-0.5f)),ModelTransform.of(0f,-3.95f,-8.94f,0.0f,0.0f,0.7854f));
        badge.addChild("facet78",ModelPartBuilder.create()
            .uv(456,434).cuboid(-3.0f,-3.0f,-1.0f,6,6,2,new Dilation(-1.5f,-1.5f,-0.5f)),ModelTransform.of(0f,-3.92f,-9.43f,0.0f,0.0f,0.7854f));
        root.addChild("fore",ModelPartBuilder.create()
            .uv(244,0).cuboid(-11.0f,-8.17f,-11.0f,22,28,22,new Dilation(-5.5f,-7.0f,-5.5f))
            .uv(332,0).cuboid(-16.0f,-4.33f,-15.0f,32,20,30,new Dilation(-8.0f,-5.0f,-7.5f))
            .uv(396,346).cuboid(-8.5f,0.12f,-8.28f,17,4,16)
            .uv(0,300).cuboid(-9.0f,2.96f,-9.03f,18,8,16)
            .uv(396,346).cuboid(-8.5f,9.53f,-8.68f,17,4,16)
            .uv(232,366).cuboid(-9.0f,10.74f,-9.27f,18,2,17)
            .uv(356,212).cuboid(-12.0f,9.6f,-11.0f,24,8,22,new Dilation(-6.0f,-2.0f,-5.5f))
            .uv(0,366).cuboid(-10.0f,-0.25f,-11.49f,20,14,6,new Dilation(-5.0f,-3.5f,-1.5f))
            .uv(360,404).cuboid(-8.0f,1.56f,-11.41f,16,10,4,new Dilation(-4.0f,-2.5f,-1.0f))
            .uv(16,446).cuboid(-7.0f,3.32f,-11.21f,14,6,2,new Dilation(-3.5f,-1.5f,-0.5f))
            .uv(304,446).cuboid(-8.94f,4.21f,-9.97f,4,4,2,new Dilation(-1.0f,-1.0f,-0.5f))
            .uv(304,446).cuboid(4.94f,4.21f,-9.97f,4,4,2,new Dilation(-1.0f,-1.0f,-0.5f))
            .uv(400,404).cuboid(-10.72f,0.11f,5.93f,10,12,2,new Dilation(-2.5f,-3.0f,-0.5f))
            .uv(400,404).cuboid(0.72f,0.11f,5.93f,10,12,2,new Dilation(-2.5f,-3.0f,-0.5f))
            .uv(124,142).cuboid(-9.8f,-8.71f,2.91f,6,30,6,new Dilation(-1.5f,-7.5f,-1.5f))
            .uv(124,142).cuboid(3.8f,-8.71f,2.91f,6,30,6,new Dilation(-1.5f,-7.5f,-1.5f))
            .uv(68,300).cuboid(-10.8f,2.3f,2.21f,8,16,8,new Dilation(-2.0f,-4.0f,-2.0f))
            .uv(68,300).cuboid(2.8f,2.3f,2.21f,8,16,8,new Dilation(-2.0f,-4.0f,-2.0f))
            .uv(436,420).cuboid(-16.0f,8.67f,-12.68f,32,6,6,new Dilation(-8.0f,-1.5f,-1.5f)),ModelTransform.NONE);
        root.addChild("pulse",ModelPartBuilder.create()
            .uv(24,454).cuboid(-6.0f,5.48f,-11.56f,12,2,2,new Dilation(-3.0f,-0.5f,-0.5f)),ModelTransform.NONE);
        var shieldL=root.addChild("shieldL",ModelPartBuilder.create()
            .uv(176,58).cuboid(6.85f,-3.12f,-13.0f,4,20,24,new Dilation(-1.0f,-5.0f,-6.0f)),ModelTransform.NONE);
        shieldL.addChild("facet79",ModelPartBuilder.create()
            .uv(326,142).cuboid(-1.0f,-8.0f,-9.0f,2,16,18,new Dilation(-0.5f,-4.0f,-4.5f)),ModelTransform.of(9.81f,6.51f,-1f,0.7854f,0.0f,0.0f));
        shieldL.addChild("facet80",ModelPartBuilder.create()
            .uv(52,366).cuboid(-1.0f,-5.0f,-5.0f,2,10,10,new Dilation(-0.5f,-2.5f,-2.5f)),ModelTransform.of(10.33f,6.61f,-1f,0.7854f,0.0f,0.0f));
        shieldL.addChild("facet81",ModelPartBuilder.create()
            .uv(0,434).cuboid(-1.0f,-3.0f,-3.0f,2,6,6,new Dilation(-0.5f,-1.5f,-1.5f)),ModelTransform.of(10.84f,6.66f,-1f,0.7854f,0.0f,0.0f));
        var shieldR=root.addChild("shieldR",ModelPartBuilder.create()
            .uv(176,58).cuboid(-10.85f,-3.12f,-13.0f,4,20,24,new Dilation(-1.0f,-5.0f,-6.0f)),ModelTransform.NONE);
        shieldR.addChild("facet82",ModelPartBuilder.create()
            .uv(326,142).cuboid(-1.0f,-8.0f,-9.0f,2,16,18,new Dilation(-0.5f,-4.0f,-4.5f)),ModelTransform.of(-9.81f,6.51f,-1f,0.7854f,0.0f,0.0f));
        shieldR.addChild("facet83",ModelPartBuilder.create()
            .uv(52,366).cuboid(-1.0f,-5.0f,-5.0f,2,10,10,new Dilation(-0.5f,-2.5f,-2.5f)),ModelTransform.of(-10.33f,6.61f,-1f,0.7854f,0.0f,0.0f));
        shieldR.addChild("facet84",ModelPartBuilder.create()
            .uv(0,434).cuboid(-1.0f,-3.0f,-3.0f,2,6,6,new Dilation(-0.5f,-1.5f,-1.5f)),ModelTransform.of(-10.84f,6.66f,-1f,0.7854f,0.0f,0.0f));
        root.addChild("palm",ModelPartBuilder.create()
            .uv(366,142).cuboid(-14.0f,-4.5f,-9.0f,28,16,18,new Dilation(-7.0f,-4.0f,-4.5f))
            .uv(148,274).cuboid(-15.0f,-2.78f,-9.35f,30,12,14,new Dilation(-7.5f,-3.0f,-3.5f))
            .uv(0,404).cuboid(-14.0f,-1.5f,-8.27f,28,10,6,new Dilation(-7.0f,-2.5f,-1.5f))
            .uv(52,454).cuboid(-10.0f,1.34f,-7.56f,20,2,2,new Dilation(-5.0f,-0.5f,-0.5f))
            .uv(424,404).cuboid(-12.0f,-1.5f,2.21f,24,10,4,new Dilation(-6.0f,-2.5f,-1.0f))
            .uv(480,404).cuboid(-8.25f,2.77f,-8.42f,6,6,8,new Dilation(-1.5f,-1.5f,-2.0f))
            .uv(480,404).cuboid(-4.75f,2.77f,-8.42f,6,6,8,new Dilation(-1.5f,-1.5f,-2.0f))
            .uv(480,404).cuboid(-1.25f,2.77f,-8.42f,6,6,8,new Dilation(-1.5f,-1.5f,-2.0f))
            .uv(480,404).cuboid(2.25f,2.77f,-8.42f,6,6,8,new Dilation(-1.5f,-1.5f,-2.0f))
            .uv(290,434).cuboid(-14.0f,1.81f,-8.51f,28,6,4,new Dilation(-7.0f,-1.5f,-1.0f)),ModelTransform.NONE);
        var proximal=root.addChild("proximal",ModelPartBuilder.create()
            .uv(0,420).cuboid(-3.0f,-2.43f,-2.53f,6,8,6,new Dilation(-1.5f,-2.0f,-1.5f)),ModelTransform.NONE);
        proximal.addChild("facet85",ModelPartBuilder.create()
            .uv(16,434).cuboid(-3.0f,-4.0f,-2.0f,6,8,4,new Dilation(-1.5f,-2.0f,-1.0f)),ModelTransform.of(0f,1.88f,-2.14f,-0.06981f,0.0f,0.0f));
        root.addChild("middle",ModelPartBuilder.create()
            .uv(68,404).cuboid(-3.0f,-2.4f,-4.0f,6,8,8,new Dilation(-1.5f,-2.0f,-2.0f))
            .uv(96,454).cuboid(-3.0f,1.33f,-2.9f,6,2,2,new Dilation(-1.5f,-0.5f,-0.5f)),ModelTransform.NONE);
        var tip=root.addChild("tip",ModelPartBuilder.create()
            .uv(36,434).cuboid(-3.0f,-1.86f,-2.78f,6,6,6,new Dilation(-1.5f,-1.5f,-1.5f))
            .uv(354,434).cuboid(-3.0f,1.18f,-4.03f,6,2,8,new Dilation(-1.5f,-0.5f,-2.0f)),ModelTransform.NONE);
        tip.addChild("facet86",ModelPartBuilder.create()
            .uv(48,446).cuboid(-3.0f,-2.0f,-2.0f,6,4,4,new Dilation(-1.5f,-1.0f,-1.0f)),ModelTransform.of(0f,1.06f,-1.03f,0.24435f,0.0f,0.0f));
        root.addChild("thumb",ModelPartBuilder.create()
            .uv(76,366).cuboid(-5.0f,-3.17f,-5.0f,10,10,10,new Dilation(-2.5f,-2.5f,-2.5f))
            .uv(96,404).cuboid(-4.0f,-1.87f,-5.0f,8,8,8,new Dilation(-2.0f,-2.0f,-2.0f)),ModelTransform.NONE);
        var thumbEnd=root.addChild("thumbEnd",ModelPartBuilder.create()
            .uv(212,386).cuboid(-4.0f,-2.7f,-4.0f,8,10,8,new Dilation(-2.0f,-2.5f,-2.0f)),ModelTransform.NONE);
        thumbEnd.addChild("facet87",ModelPartBuilder.create()
            .uv(24,420).cuboid(-3.0f,-4.0f,-3.0f,6,8,6,new Dilation(-1.5f,-2.0f,-1.5f)),ModelTransform.of(0f,2.4f,-1.16f,0.15708f,0.0f,0.0f));
        var leg=root.addChild("leg",ModelPartBuilder.create()
            .uv(0,58).cuboid(-9.0f,-9.18f,-10.0f,18,26,20,new Dilation(-4.5f,-6.5f,-5.0f))
            .uv(148,142).cuboid(-11.0f,-4.09f,-12.0f,22,12,24,new Dilation(-5.5f,-3.0f,-6.0f))
            .uv(76,58).cuboid(-12.0f,-0.61f,-13.0f,24,20,26,new Dilation(-6.0f,-5.0f,-6.5f))
            .uv(348,58).cuboid(-13.0f,1.17f,-14.13f,26,16,26,new Dilation(-6.5f,-4.0f,-6.5f))
            .uv(236,274).cuboid(-10.0f,-1.56f,-11.33f,20,16,10,new Dilation(-5.0f,-4.0f,-2.5f))
            .uv(316,446).cuboid(-6.0f,5.79f,-10.84f,12,4,2,new Dilation(-3.0f,-1.0f,-0.5f))
            .uv(400,178).cuboid(-14.0f,11.06f,-14.46f,28,4,28,new Dilation(-7.0f,-1.0f,-7.0f))
            .uv(0,212).cuboid(-11.0f,11.21f,-12.0f,22,8,24,new Dilation(-5.5f,-2.0f,-6.0f))
            .uv(258,324).cuboid(-7.5f,17.93f,-12.77f,15,2,20)
            .uv(286,300).cuboid(-7.0f,14.02f,-11.88f,14,4,19)
            .uv(128,404).cuboid(-8.0f,2.42f,4.09f,16,12,4,new Dilation(-4.0f,-3.0f,-1.0f))
            .uv(344,446).cuboid(-10.0f,14.43f,6.04f,20,4,2,new Dilation(-5.0f,-1.0f,-0.5f))
            .uv(92,212).cuboid(-8.27f,-6.92f,0.53f,6,26,6,new Dilation(-1.5f,-6.5f,-1.5f))
            .uv(92,212).cuboid(2.27f,-6.92f,0.53f,6,26,6,new Dilation(-1.5f,-6.5f,-1.5f))
            .uv(328,324).cuboid(-9.42f,3.26f,-0.35f,8,14,8,new Dilation(-2.0f,-3.5f,-2.0f))
            .uv(328,324).cuboid(1.42f,3.26f,-0.35f,8,14,8,new Dilation(-2.0f,-3.5f,-2.0f)),ModelTransform.NONE);
        leg.addChild("facet88",ModelPartBuilder.create()
            .uv(244,386).cuboid(-8.0f,-6.0f,-3.0f,16,12,6,new Dilation(-4.0f,-3.0f,-1.5f)),ModelTransform.of(0f,5.73f,-8.46f,0.10472f,0.0f,0.0f));
        leg.addChild("facet89",ModelPartBuilder.create()
            .uv(0,178).cuboid(-13.0f,-4.0f,-13.0f,26,8,26,new Dilation(-6.5f,-2.0f,-6.5f)),ModelTransform.of(0f,15.66f,-4.73f,-0.15708f,0.0f,0.0f));
        var legRight=root.addChild("legRight",ModelPartBuilder.create(),ModelTransform.of(-4.51f,17.46f,-8.83f,0f,0f,0f));
        legRight.addChild("facet91",ModelPartBuilder.create()
            .uv(116,366).cuboid(-4.0f,-4.0f,-6.0f,8,8,12,new Dilation(-2.0f,-2.0f,-3.0f)),ModelTransform.of(0.0f,0.0f,-2.4f,-0.13963f,0.0f,0.0f));
        var legMiddle=root.addChild("legMiddle",ModelPartBuilder.create(),ModelTransform.of(0f,17.46f,-8.83f,0f,0f,0f));
        legMiddle.addChild("facet93",ModelPartBuilder.create()
            .uv(116,366).cuboid(-4.0f,-4.0f,-6.0f,8,8,12,new Dilation(-2.0f,-2.0f,-3.0f)),ModelTransform.of(0f,0.0f,-2.4f,-0.13963f,0.0f,0.0f));
        var legLeft=root.addChild("legLeft",ModelPartBuilder.create(),ModelTransform.of(4.51f,17.46f,-8.83f,0f,0f,0f));
        legLeft.addChild("facet95",ModelPartBuilder.create()
            .uv(116,366).cuboid(-4.0f,-4.0f,-6.0f,8,8,12,new Dilation(-2.0f,-2.0f,-3.0f)),ModelTransform.of(0.0f,0.0f,-2.4f,-0.13963f,0.0f,0.0f));
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(398,244).cuboid(-16.0f,-17.25f,-13.77f,32,6,22,new Dilation(-8.0f,-1.5f,-5.5f)),ModelTransform.NONE);
        var armor=root.addChild("armor",ModelPartBuilder.create(),ModelTransform.NONE);
        armor.addChild("facet96",ModelPartBuilder.create()
            .uv(100,300).cuboid(-8.0f,-6.0f,-6.0f,16,12,12,new Dilation(-4.0f,-3.0f,-3.0f)),ModelTransform.of(-11.53f,-19.82f,-10.86f,0.0f,0.0f,0.22689f));
        armor.addChild("facet97",ModelPartBuilder.create()
            .uv(100,300).cuboid(-8.0f,-6.0f,-6.0f,16,12,12,new Dilation(-4.0f,-3.0f,-3.0f)),ModelTransform.of(11.53f,-19.82f,-10.86f,0.0f,0.0f,-0.22689f));
        root.addChild("gauntlet",ModelPartBuilder.create()
            .uv(156,366).cuboid(-9.0f,0.18f,-8.37f,18,3,17),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(48,420).cuboid(-10.0f,1.03f,-12.27f,20,8,6,new Dilation(-5.0f,-2.0f,-1.5f)),ModelTransform.NONE);
        var seat=root.addChild("seat",ModelPartBuilder.create()
            .uv(360,324).cuboid(-10.0f,-6.73f,-2.57f,20,6,16,new Dilation(-5.0f,-1.5f,-4.0f))
            .uv(112,454).cuboid(-9.0f,-5.17f,8.6f,18,2,2,new Dilation(-4.5f,-0.5f,-0.5f))
            .uv(288,386).cuboid(-9.0f,-7.22f,-0.87f,18,4,14,new Dilation(-4.5f,-1.0f,-3.5f))
            .uv(100,420).cuboid(-7.0f,-19.3f,-0.18f,14,8,6,new Dilation(-3.5f,-2.0f,-1.5f))
            .uv(382,434).cuboid(-6.0f,-18.23f,2.12f,12,6,4,new Dilation(-3.0f,-1.5f,-1.0f))
            .uv(388,446).cuboid(-3.0f,-9.41f,4.1f,6,4,2,new Dilation(-1.5f,-1.0f,-0.5f))
            .uv(448,212).cuboid(-8.72f,-14.37f,-0.11f,6,16,14,new Dilation(-1.5f,-4.0f,-3.5f))
            .uv(448,212).cuboid(2.72f,-14.37f,-0.11f,6,16,14,new Dilation(-1.5f,-4.0f,-3.5f))
            .uv(68,446).cuboid(-7.72f,-14.66f,6.24f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f))
            .uv(68,446).cuboid(3.72f,-14.66f,6.24f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f))
            .uv(140,420).cuboid(-12.0f,-20.1f,1.11f,24,4,10,new Dilation(-6.0f,-1.0f,-2.5f)),ModelTransform.NONE);
        seat.addChild("facet98",ModelPartBuilder.create()
            .uv(156,300).cuboid(-9.0f,-9.0f,-3.0f,18,18,6,new Dilation(-4.5f,-4.5f,-1.5f)),ModelTransform.of(0f,-9.77f,2.49f,-0.10472f,0.0f,0.0f));
        seat.addChild("facet99",ModelPartBuilder.create()
            .uv(352,386).cuboid(-1.0f,-8.0f,-1.0f,2,16,2,new Dilation(-0.5f,-4.0f,-0.5f)),ModelTransform.of(-2.23f,-9.64f,4.16f,-0.13963f,0.0f,-0.22689f));
        seat.addChild("facet100",ModelPartBuilder.create()
            .uv(352,386).cuboid(-1.0f,-8.0f,-1.0f,2,16,2,new Dilation(-0.5f,-4.0f,-0.5f)),ModelTransform.of(2.23f,-9.64f,4.16f,-0.13963f,0.0f,0.22689f));
        seat.addChild("facet101",ModelPartBuilder.create()
            .uv(414,434).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f)),ModelTransform.of(-5.78f,-11.22f,8.44f,0.20944f,0.0f,0.0f));
        seat.addChild("facet102",ModelPartBuilder.create()
            .uv(414,434).cuboid(-1.0f,-4.0f,-1.0f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f)),ModelTransform.of(5.78f,-11.22f,8.44f,0.20944f,0.0f,0.0f));
        root.addChild("instruments",ModelPartBuilder.create()
            .uv(152,454).cuboid(-7.79f,-9.07f,9.34f,4,2,2,new Dilation(-1.0f,-0.5f,-0.5f))
            .uv(152,454).cuboid(3.79f,-9.07f,9.34f,4,2,2,new Dilation(-1.0f,-0.5f,-0.5f))
            .uv(164,454).cuboid(-7.79f,-7.41f,9.41f,4,2,2,new Dilation(-1.0f,-0.5f,-0.5f))
            .uv(164,454).cuboid(3.79f,-7.41f,9.41f,4,2,2,new Dilation(-1.0f,-0.5f,-0.5f))
            .uv(176,454).cuboid(-8.0f,-19.24f,7.53f,16,2,2,new Dilation(-4.0f,-0.5f,-0.5f)),ModelTransform.NONE);
        root.addChild("doorL",ModelPartBuilder.create()
            .uv(302,366).cuboid(-8.0f,-19.29f,-1.0f,8,17,2)
            .uv(240,142).cuboid(-11.0f,-26.86f,-1.0f,14,32,4,new Dilation(-3.5f,-8.0f,-1.0f))
            .uv(208,420).cuboid(-10.0f,-20.45f,-0.11f,12,10,4,new Dilation(-3.0f,-2.5f,-1.0f))
            .uv(60,434).cuboid(-10.0f,-10.41f,1.04f,12,10,2,new Dilation(-3.0f,-2.5f,-0.5f))
            .uv(404,446).cuboid(-10.0f,-14.04f,1.68f,12,4,2,new Dilation(-3.0f,-1.0f,-0.5f))
            .uv(88,434).cuboid(-7.84f,-13.85f,1.28f,2,10,2,new Dilation(-0.5f,-2.5f,-0.5f))
            .uv(0,244).cuboid(-10.0f,-24.88f,-2.22f,12,28,2,new Dilation(-3.0f,-7.0f,-0.5f))
            .uv(432,446).cuboid(-9.0f,-17.91f,-2.7f,10,4,2,new Dilation(-2.5f,-1.0f,-0.5f))
            .uv(168,404).cuboid(-8.0f,-17.43f,-2.66f,8,14,2,new Dilation(-2.0f,-3.5f,-0.5f))
            .uv(96,434).cuboid(-5.0f,-15.41f,-3.2f,2,10,2,new Dilation(-0.5f,-2.5f,-0.5f))
            .uv(240,420).cuboid(-2.0f,-20.13f,-2.88f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f))
            .uv(240,420).cuboid(-2.0f,-8.94f,-2.88f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.NONE);
        root.addChild("doorR",ModelPartBuilder.create()
            .uv(302,366).cuboid(0.0f,-19.29f,-1.0f,8,17,2)
            .uv(240,142).cuboid(-3.0f,-26.86f,-1.0f,14,32,4,new Dilation(-3.5f,-8.0f,-1.0f))
            .uv(208,420).cuboid(-2.0f,-20.45f,-0.11f,12,10,4,new Dilation(-3.0f,-2.5f,-1.0f))
            .uv(60,434).cuboid(-2.0f,-10.41f,1.04f,12,10,2,new Dilation(-3.0f,-2.5f,-0.5f))
            .uv(404,446).cuboid(-2.0f,-14.04f,1.68f,12,4,2,new Dilation(-3.0f,-1.0f,-0.5f))
            .uv(88,434).cuboid(5.84f,-13.85f,1.28f,2,10,2,new Dilation(-0.5f,-2.5f,-0.5f))
            .uv(0,244).cuboid(-2.0f,-24.88f,-2.22f,12,28,2,new Dilation(-3.0f,-7.0f,-0.5f))
            .uv(432,446).cuboid(-1.0f,-17.91f,-2.7f,10,4,2,new Dilation(-2.5f,-1.0f,-0.5f))
            .uv(168,404).cuboid(0.0f,-17.43f,-2.66f,8,14,2,new Dilation(-2.0f,-3.5f,-0.5f))
            .uv(96,434).cuboid(3.0f,-15.41f,-3.2f,2,10,2,new Dilation(-0.5f,-2.5f,-0.5f))
            .uv(240,420).cuboid(-2.0f,-20.13f,-2.88f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f))
            .uv(240,420).cuboid(-2.0f,-8.94f,-2.88f,4,8,6,new Dilation(-1.0f,-2.0f,-1.5f)),ModelTransform.NONE);
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(3.04f,-6.47f,-11.21f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(422,434).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(84,446).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.845f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(98,446).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.845f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=6f; socket.yScale=2f; socket.zScale=1f;
        return model;
    }
}
