package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class MusganteParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-25.0f,-21.5f,-34.0f,50,46,70,new Dilation(-12.5f,-11.5f,-17.5f))
            .uv(232,116).cuboid(-26.0f,-22.0f,-26.88f,52,48,26,new Dilation(-13.0f,-11.96875f,-6.5f))
            .uv(136,202).cuboid(-26.0f,-17.8f,2.0f,52,40,24,new Dilation(-13.0f,-10.0f,-5.96875f))
            .uv(240,0).cuboid(-28.0f,-17.0f,-40.0f,56,20,80,new Dilation(-14.0f,-5.0f,-20.0f))
            .uv(0,116).cuboid(-23.0f,-18.74f,-35.0f,46,16,70,new Dilation(-11.5f,-4.0f,-17.5f))
            .uv(288,202).cuboid(-18.0f,-17.85f,-26.5f,36,8,56,new Dilation(-9.0f,-2.0f,-14.0f))
            .uv(384,392).cuboid(-10.0f,-18.0f,-13.0f,2,8,2,new Dilation(-0.5f,-2.0f,-0.46875f))
            .uv(62,410).cuboid(-14.0f,-17.5f,-15.0f,10,2,6,new Dilation(-2.5f,-0.5f,-1.5f))
            .uv(296,392).cuboid(-12.0f,-17.41f,-17.0f,6,2,10,new Dilation(-1.5f,-0.5f,-2.5f))
            .uv(384,392).cuboid(6.0f,-19.0f,-14.0f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f))
            .uv(62,410).cuboid(2.0f,-18.5f,-16.0f,10,2,6,new Dilation(-2.5f,-0.5f,-1.5f))
            .uv(296,392).cuboid(4.0f,-18.41f,-18.0f,6,2,10,new Dilation(-1.5f,-0.5f,-2.5f))
            .uv(384,392).cuboid(10.0f,-16.0f,0.0f,2,8,2,new Dilation(-0.46875f,-2.0f,-0.5f))
            .uv(62,410).cuboid(6.0f,-15.5f,-2.0f,10,2,6,new Dilation(-2.5f,-0.5f,-1.5f))
            .uv(296,392).cuboid(8.0f,-15.41f,-4.0f,6,2,10,new Dilation(-1.5f,-0.5f,-2.5f))
            .uv(384,392).cuboid(-5.0f,-19.0f,6.0f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f))
            .uv(62,410).cuboid(-9.0f,-18.5f,4.0f,10,2,6,new Dilation(-2.5f,-0.5f,-1.5f))
            .uv(296,392).cuboid(-7.0f,-18.41f,2.0f,6,2,10,new Dilation(-1.5f,-0.5f,-2.5f))
            .uv(384,392).cuboid(3.0f,-19.0f,10.0f,2,8,2,new Dilation(-0.5f,-2.0f,-0.5f))
            .uv(62,410).cuboid(-1.0f,-18.5f,8.0f,10,2,6,new Dilation(-2.5f,-0.5f,-1.5f))
            .uv(296,392).cuboid(1.0f,-18.41f,6.0f,6,2,10,new Dilation(-1.5f,-0.5f,-2.5f)),ModelTransform.NONE);
        body.addChild("facet0",ModelPartBuilder.create()
            .uv(172,316).cuboid(-7.0f,-7.0f,-6.0f,14,14,12,new Dilation(-3.5f,-3.5f,-3.0f)),ModelTransform.of(0f,4.5f,20f,0.36652f,0.0f,0.0f));
        body.addChild("facet1",ModelPartBuilder.create()
            .uv(444,268).cuboid(-5.0f,-9.0f,-6.0f,10,18,12,new Dilation(-2.5f,-4.5f,-3.0f)),ModelTransform.of(-12.24f,-8.2f,-16f,0.0f,0.0f,-0.13963f));
        body.addChild("facet2",ModelPartBuilder.create()
            .uv(444,268).cuboid(-5.0f,-9.0f,-6.0f,10,18,12,new Dilation(-2.5f,-4.5f,-3.0f)),ModelTransform.of(12.24f,-8.2f,-16f,0.0f,0.0f,0.13963f));
        body.addChild("facet3",ModelPartBuilder.create()
            .uv(132,344).cuboid(-2.0f,-9.0f,-3.0f,4,18,6,new Dilation(-1.0f,-4.5f,-1.5f)),ModelTransform.of(-13.24f,-1.9f,-16f,-0.2618f,0.0f,-0.19199f));
        body.addChild("facet4",ModelPartBuilder.create()
            .uv(132,344).cuboid(-2.0f,-9.0f,-3.0f,4,18,6,new Dilation(-1.0f,-4.5f,-1.5f)),ModelTransform.of(13.24f,-1.9f,-16f,-0.2618f,0.0f,0.19199f));
        body.addChild("facet5",ModelPartBuilder.create()
            .uv(328,392).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-12.97f,3.0f,-17f,0.33161f,0.0f,0.17453f));
        body.addChild("facet6",ModelPartBuilder.create()
            .uv(328,392).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(12.97f,3.0f,-17f,0.33161f,0.0f,-0.17453f));
        body.addChild("facet7",ModelPartBuilder.create()
            .uv(216,392).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(-14.66f,-6.62f,-16.43f,0.0f,0.0f,-0.38397f));
        body.addChild("facet8",ModelPartBuilder.create()
            .uv(216,392).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(14.66f,-6.62f,-16.43f,0.0f,0.0f,0.38397f));
        var stars=root.addChild("stars",ModelPartBuilder.create()
            .uv(350,410).cuboid(-10.0f,-17.65f,-13.0f,2,1,2)
            .uv(350,410).cuboid(6.0f,-18.65f,-14.0f,2,1,2)
            .uv(350,410).cuboid(10.0f,-15.65f,0.0f,2,1,2)
            .uv(350,410).cuboid(-5.0f,-18.65f,6.0f,2,1,2)
            .uv(350,410).cuboid(3.0f,-18.65f,10.0f,2,1,2),ModelTransform.NONE);
        stars.addChild("facet9",ModelPartBuilder.create()
            .uv(334,410).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(-15.45f,-6.75f,-16.3f,0.0f,0.0f,-0.38397f));
        stars.addChild("facet10",ModelPartBuilder.create()
            .uv(334,410).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(15.45f,-6.75f,-16.3f,0.0f,0.0f,0.38397f));
        body.addChild("facet11",ModelPartBuilder.create()
            .uv(152,344).cuboid(-5.0f,-6.0f,-6.0f,10,12,12,new Dilation(-2.5f,-3.0f,-3.0f)),ModelTransform.of(-12.24f,-9.7f,-9f,0.0f,0.0f,-0.13963f));
        body.addChild("facet12",ModelPartBuilder.create()
            .uv(152,344).cuboid(-5.0f,-6.0f,-6.0f,10,12,12,new Dilation(-2.5f,-3.0f,-3.0f)),ModelTransform.of(12.24f,-9.7f,-9f,0.0f,0.0f,0.13963f));
        body.addChild("facet13",ModelPartBuilder.create()
            .uv(288,370).cuboid(-2.0f,-6.0f,-3.0f,4,12,6,new Dilation(-1.0f,-3.0f,-1.5f)),ModelTransform.of(-13.24f,-3.4f,-9f,-0.2618f,0.0f,-0.19199f));
        body.addChild("facet14",ModelPartBuilder.create()
            .uv(288,370).cuboid(-2.0f,-6.0f,-3.0f,4,12,6,new Dilation(-1.0f,-3.0f,-1.5f)),ModelTransform.of(13.24f,-3.4f,-9f,-0.2618f,0.0f,0.19199f));
        body.addChild("facet15",ModelPartBuilder.create()
            .uv(328,392).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-12.97f,0.0f,-10f,0.33161f,0.0f,0.17453f));
        body.addChild("facet16",ModelPartBuilder.create()
            .uv(328,392).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(12.97f,0.0f,-10f,0.33161f,0.0f,-0.17453f));
        body.addChild("facet17",ModelPartBuilder.create()
            .uv(216,392).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(-14.66f,-6.62f,-9.43f,0.0f,0.0f,-0.38397f));
        body.addChild("facet18",ModelPartBuilder.create()
            .uv(216,392).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(14.66f,-6.62f,-9.43f,0.0f,0.0f,0.38397f));
        stars.addChild("facet19",ModelPartBuilder.create()
            .uv(334,410).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(-15.45f,-6.75f,-9.3f,0.0f,0.0f,-0.38397f));
        stars.addChild("facet20",ModelPartBuilder.create()
            .uv(334,410).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(15.45f,-6.75f,-9.3f,0.0f,0.0f,0.38397f));
        body.addChild("facet21",ModelPartBuilder.create()
            .uv(384,268).cuboid(-5.0f,-10.0f,-6.0f,10,20,12,new Dilation(-2.5f,-5.0f,-3.0f)),ModelTransform.of(-12.24f,-7.7f,-3f,0.0f,0.0f,-0.13963f));
        body.addChild("facet22",ModelPartBuilder.create()
            .uv(384,268).cuboid(-5.0f,-10.0f,-6.0f,10,20,12,new Dilation(-2.5f,-5.0f,-3.0f)),ModelTransform.of(12.24f,-7.7f,-3f,0.0f,0.0f,0.13963f));
        body.addChild("facet23",ModelPartBuilder.create()
            .uv(224,316).cuboid(-2.0f,-10.0f,-3.0f,4,20,6,new Dilation(-1.0f,-5.0f,-1.5f)),ModelTransform.of(-13.24f,-1.4f,-3f,-0.2618f,0.0f,-0.19199f));
        body.addChild("facet24",ModelPartBuilder.create()
            .uv(224,316).cuboid(-2.0f,-10.0f,-3.0f,4,20,6,new Dilation(-1.0f,-5.0f,-1.5f)),ModelTransform.of(13.24f,-1.4f,-3f,-0.2618f,0.0f,0.19199f));
        body.addChild("facet25",ModelPartBuilder.create()
            .uv(328,392).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-12.97f,4.0f,-4f,0.33161f,0.0f,0.17453f));
        body.addChild("facet26",ModelPartBuilder.create()
            .uv(328,392).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(12.97f,4.0f,-4f,0.33161f,0.0f,-0.17453f));
        body.addChild("facet27",ModelPartBuilder.create()
            .uv(216,392).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(-14.66f,-6.62f,-3.43f,0.0f,0.0f,-0.38397f));
        body.addChild("facet28",ModelPartBuilder.create()
            .uv(216,392).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(14.66f,-6.62f,-3.43f,0.0f,0.0f,0.38397f));
        stars.addChild("facet29",ModelPartBuilder.create()
            .uv(334,410).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(-15.45f,-6.75f,-3.3f,0.0f,0.0f,-0.38397f));
        stars.addChild("facet30",ModelPartBuilder.create()
            .uv(334,410).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(15.45f,-6.75f,-3.3f,0.0f,0.0f,0.38397f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(0,316).cuboid(-5.0f,-8.0f,-6.0f,10,16,12,new Dilation(-2.5f,-4.0f,-3.0f)),ModelTransform.of(-12.24f,-8.7f,4f,0.0f,0.0f,-0.13963f));
        body.addChild("facet32",ModelPartBuilder.create()
            .uv(0,316).cuboid(-5.0f,-8.0f,-6.0f,10,16,12,new Dilation(-2.5f,-4.0f,-3.0f)),ModelTransform.of(12.24f,-8.7f,4f,0.0f,0.0f,0.13963f));
        body.addChild("facet33",ModelPartBuilder.create()
            .uv(460,344).cuboid(-2.0f,-8.0f,-3.0f,4,16,6,new Dilation(-1.0f,-4.0f,-1.5f)),ModelTransform.of(-13.24f,-2.4f,4f,-0.2618f,0.0f,-0.19199f));
        body.addChild("facet34",ModelPartBuilder.create()
            .uv(460,344).cuboid(-2.0f,-8.0f,-3.0f,4,16,6,new Dilation(-1.0f,-4.0f,-1.5f)),ModelTransform.of(13.24f,-2.4f,4f,-0.2618f,0.0f,0.19199f));
        body.addChild("facet35",ModelPartBuilder.create()
            .uv(328,392).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-12.97f,2.0f,3f,0.33161f,0.0f,0.17453f));
        body.addChild("facet36",ModelPartBuilder.create()
            .uv(328,392).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(12.97f,2.0f,3f,0.33161f,0.0f,-0.17453f));
        body.addChild("facet37",ModelPartBuilder.create()
            .uv(216,392).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(-14.66f,-6.62f,3.57f,0.0f,0.0f,-0.38397f));
        body.addChild("facet38",ModelPartBuilder.create()
            .uv(216,392).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(14.66f,-6.62f,3.57f,0.0f,0.0f,0.38397f));
        stars.addChild("facet39",ModelPartBuilder.create()
            .uv(334,410).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(-15.45f,-6.75f,3.7f,0.0f,0.0f,-0.38397f));
        stars.addChild("facet40",ModelPartBuilder.create()
            .uv(334,410).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(15.45f,-6.75f,3.7f,0.0f,0.0f,0.38397f));
        body.addChild("facet41",ModelPartBuilder.create()
            .uv(0,370).cuboid(-5.0f,-5.0f,-6.0f,10,10,12,new Dilation(-2.5f,-2.5f,-3.0f)),ModelTransform.of(-12.24f,-10.2f,10f,0.0f,0.0f,-0.13963f));
        body.addChild("facet42",ModelPartBuilder.create()
            .uv(0,370).cuboid(-5.0f,-5.0f,-6.0f,10,10,12,new Dilation(-2.5f,-2.5f,-3.0f)),ModelTransform.of(12.24f,-10.2f,10f,0.0f,0.0f,0.13963f));
        body.addChild("facet43",ModelPartBuilder.create()
            .uv(64,392).cuboid(-2.0f,-5.0f,-3.0f,4,10,6,new Dilation(-1.0f,-2.5f,-1.5f)),ModelTransform.of(-13.24f,-3.9f,10f,-0.2618f,0.0f,-0.19199f));
        body.addChild("facet44",ModelPartBuilder.create()
            .uv(64,392).cuboid(-2.0f,-5.0f,-3.0f,4,10,6,new Dilation(-1.0f,-2.5f,-1.5f)),ModelTransform.of(13.24f,-3.9f,10f,-0.2618f,0.0f,0.19199f));
        body.addChild("facet45",ModelPartBuilder.create()
            .uv(328,392).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-12.97f,-1.0f,9f,0.33161f,0.0f,0.17453f));
        body.addChild("facet46",ModelPartBuilder.create()
            .uv(328,392).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(12.97f,-1.0f,9f,0.33161f,0.0f,-0.17453f));
        body.addChild("facet47",ModelPartBuilder.create()
            .uv(216,392).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(-14.66f,-6.62f,9.57f,0.0f,0.0f,-0.38397f));
        body.addChild("facet48",ModelPartBuilder.create()
            .uv(216,392).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(14.66f,-6.62f,9.57f,0.0f,0.0f,0.38397f));
        stars.addChild("facet49",ModelPartBuilder.create()
            .uv(334,410).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(-15.45f,-6.75f,9.7f,0.0f,0.0f,-0.38397f));
        stars.addChild("facet50",ModelPartBuilder.create()
            .uv(334,410).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(15.45f,-6.75f,9.7f,0.0f,0.0f,0.38397f));
        body.addChild("facet51",ModelPartBuilder.create()
            .uv(340,268).cuboid(-5.0f,-11.0f,-6.0f,10,22,12,new Dilation(-2.5f,-5.5f,-3.0f)),ModelTransform.of(-12.24f,-7.2f,16f,0.0f,0.0f,-0.13963f));
        body.addChild("facet52",ModelPartBuilder.create()
            .uv(340,268).cuboid(-5.0f,-11.0f,-6.0f,10,22,12,new Dilation(-2.5f,-5.5f,-3.0f)),ModelTransform.of(12.24f,-7.2f,16f,0.0f,0.0f,0.13963f));
        body.addChild("facet53",ModelPartBuilder.create()
            .uv(44,316).cuboid(-2.0f,-11.0f,-3.0f,4,22,6,new Dilation(-1.0f,-5.5f,-1.5f)),ModelTransform.of(-13.24f,-0.9f,16f,-0.2618f,0.0f,-0.19199f));
        body.addChild("facet54",ModelPartBuilder.create()
            .uv(44,316).cuboid(-2.0f,-11.0f,-3.0f,4,22,6,new Dilation(-1.0f,-5.5f,-1.5f)),ModelTransform.of(13.24f,-0.9f,16f,-0.2618f,0.0f,0.19199f));
        body.addChild("facet55",ModelPartBuilder.create()
            .uv(328,392).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(-12.97f,5.0f,15f,0.33161f,0.0f,0.17453f));
        body.addChild("facet56",ModelPartBuilder.create()
            .uv(328,392).cuboid(-2.0f,-4.0f,-2.0f,4,8,4,new Dilation(-1.0f,-2.0f,-1.0f)),ModelTransform.of(12.97f,5.0f,15f,0.33161f,0.0f,-0.17453f));
        body.addChild("facet57",ModelPartBuilder.create()
            .uv(216,392).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(-14.66f,-6.62f,15.57f,0.0f,0.0f,-0.38397f));
        body.addChild("facet58",ModelPartBuilder.create()
            .uv(216,392).cuboid(-2.0f,-3.0f,-4.0f,4,6,8,new Dilation(-1.0f,-1.5f,-2.0f)),ModelTransform.of(14.66f,-6.62f,15.57f,0.0f,0.0f,0.38397f));
        stars.addChild("facet59",ModelPartBuilder.create()
            .uv(334,410).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(-15.45f,-6.75f,15.7f,0.0f,0.0f,-0.38397f));
        stars.addChild("facet60",ModelPartBuilder.create()
            .uv(334,410).cuboid(-0.5f,-1.0f,-1.0f,1,2,2),ModelTransform.of(15.45f,-6.75f,15.7f,0.0f,0.0f,0.38397f));
        var plume=root.addChild("plume",ModelPartBuilder.create()
            .uv(488,268).cuboid(-10.0f,-31.5f,9.0f,4,26,4,new Dilation(-0.96875f,-6.5f,-1.0f))
            .uv(94,410).cuboid(-11.0f,-23.5f,8.0f,6,2,6,new Dilation(-1.5f,-0.5f,-1.5f))
            .uv(196,344).cuboid(-7.0f,-27.0f,12.0f,4,20,4,new Dilation(-1.0f,-5.0f,-1.0f))
            .uv(94,410).cuboid(-8.0f,-20.5f,11.0f,6,2,6,new Dilation(-1.5f,-0.5f,-1.5f))
            .uv(228,370).cuboid(-11.0f,-24.0f,4.0f,4,16,4,new Dilation(-1.0f,-4.0f,-1.0f))
            .uv(94,410).cuboid(-12.0f,-18.5f,3.0f,6,2,6,new Dilation(-1.5f,-0.5f,-1.5f))
            .uv(428,268).cuboid(5.0f,-33.0f,11.0f,4,28,4,new Dilation(-1.0f,-7.0f,-1.0f))
            .uv(94,410).cuboid(4.0f,-24.5f,10.0f,6,2,6,new Dilation(-1.5f,-0.5f,-1.5f))
            .uv(196,344).cuboid(7.0f,-27.0f,6.0f,4,20,4,new Dilation(-1.0f,-5.0f,-0.96875f))
            .uv(94,410).cuboid(6.0f,-20.5f,5.0f,6,2,6,new Dilation(-1.5f,-0.5f,-1.5f))
            .uv(228,370).cuboid(1.0f,-24.0f,13.0f,4,16,4,new Dilation(-1.0f,-4.0f,-1.0f))
            .uv(94,410).cuboid(0.0f,-18.5f,12.0f,6,2,6,new Dilation(-1.5f,-0.5f,-1.5f)),ModelTransform.NONE);
        plume.addChild("facet61",ModelPartBuilder.create()
            .uv(118,410).cuboid(-5.0f,-1.0f,-3.0f,10,2,6,new Dilation(-2.5f,-0.5f,-1.5f)),ModelTransform.of(-10f,-23.92f,11f,0.0f,0.17453f,0.50615f));
        plume.addChild("facet62",ModelPartBuilder.create()
            .uv(234,410).cuboid(-4.0f,-1.0f,-2.0f,8,2,4,new Dilation(-2.0f,-0.5f,-1.0f)),ModelTransform.of(-6.61f,-21.56f,11f,0.0f,-0.43633f,-0.41888f));
        root.addChild("plumeLight",ModelPartBuilder.create()
            .uv(350,410).cuboid(-9.0f,-25.6f,10.0f,2,1,2,new Dilation(0.0f,0.0f,0.03125f))
            .uv(350,410).cuboid(-6.0f,-22.6f,13.0f,2,1,2,new Dilation(0.03125f,0.0f,0.03125f))
            .uv(350,410).cuboid(-10.0f,-20.6f,5.0f,2,1,2,new Dilation(0.03125f,0.0f,0.03125f))
            .uv(350,410).cuboid(6.0f,-26.6f,12.0f,2,1,2,new Dilation(0.03125f,0.0f,0.03125f))
            .uv(350,410).cuboid(8.0f,-22.6f,7.0f,2,1,2,new Dilation(0.03125f,0.0f,0.0f))
            .uv(350,410).cuboid(2.0f,-20.6f,14.0f,2,1,2,new Dilation(0.03125f,0.0f,0.03125f)),ModelTransform.NONE);
        plume.addChild("facet63",ModelPartBuilder.create()
            .uv(118,410).cuboid(-5.0f,-1.0f,-3.0f,10,2,6,new Dilation(-2.5f,-0.5f,-1.5f)),ModelTransform.of(-7f,-20.92f,14f,0.0f,0.17453f,0.50615f));
        plume.addChild("facet64",ModelPartBuilder.create()
            .uv(234,410).cuboid(-4.0f,-1.0f,-2.0f,8,2,4,new Dilation(-2.0f,-0.5f,-1.0f)),ModelTransform.of(-3.61f,-18.56f,14f,0.0f,-0.43633f,-0.41888f));
        plume.addChild("facet65",ModelPartBuilder.create()
            .uv(118,410).cuboid(-5.0f,-1.0f,-3.0f,10,2,6,new Dilation(-2.5f,-0.5f,-1.5f)),ModelTransform.of(-11f,-18.92f,6f,0.0f,0.17453f,0.50615f));
        plume.addChild("facet66",ModelPartBuilder.create()
            .uv(234,410).cuboid(-4.0f,-1.0f,-2.0f,8,2,4,new Dilation(-2.0f,-0.5f,-1.0f)),ModelTransform.of(-7.61f,-16.56f,6f,0.0f,-0.43633f,-0.41888f));
        plume.addChild("facet67",ModelPartBuilder.create()
            .uv(118,410).cuboid(-5.0f,-1.0f,-3.0f,10,2,6,new Dilation(-2.5f,-0.5f,-1.5f)),ModelTransform.of(9f,-24.92f,13f,0.0f,-0.17453f,-0.50615f));
        plume.addChild("facet68",ModelPartBuilder.create()
            .uv(234,410).cuboid(-4.0f,-1.0f,-2.0f,8,2,4,new Dilation(-2.0f,-0.5f,-1.0f)),ModelTransform.of(5.61f,-22.56f,13f,0.0f,0.43633f,0.41888f));
        plume.addChild("facet69",ModelPartBuilder.create()
            .uv(118,410).cuboid(-5.0f,-1.0f,-3.0f,10,2,6,new Dilation(-2.5f,-0.5f,-1.5f)),ModelTransform.of(11f,-20.92f,8f,0.0f,-0.17453f,-0.50615f));
        plume.addChild("facet70",ModelPartBuilder.create()
            .uv(234,410).cuboid(-4.0f,-1.0f,-2.0f,8,2,4,new Dilation(-2.0f,-0.5f,-1.0f)),ModelTransform.of(7.61f,-18.56f,8f,0.0f,0.43633f,0.41888f));
        plume.addChild("facet71",ModelPartBuilder.create()
            .uv(118,410).cuboid(-5.0f,-1.0f,-3.0f,10,2,6,new Dilation(-2.5f,-0.5f,-1.5f)),ModelTransform.of(5f,-18.92f,15f,0.0f,-0.17453f,-0.50615f));
        plume.addChild("facet72",ModelPartBuilder.create()
            .uv(234,410).cuboid(-4.0f,-1.0f,-2.0f,8,2,4,new Dilation(-2.0f,-0.5f,-1.0f)),ModelTransform.of(1.61f,-16.56f,15f,0.0f,0.43633f,0.41888f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(0,202).cuboid(-20.0f,-19.5f,-19.0f,40,38,28,new Dilation(-10.0f,-9.5f,-7.0f))
            .uv(64,268).cuboid(-21.0f,-12.5f,-17.0f,42,26,16,new Dilation(-10.5f,-6.5f,-4.0f))
            .uv(244,316).cuboid(-14.0f,-13.74f,-14.4f,28,8,18,new Dilation(-7.0f,-2.0f,-4.5f))
            .uv(240,392).cuboid(-2.0f,-17.04f,-9.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet73",ModelPartBuilder.create()
            .uv(336,316).cuboid(-7.0f,-8.0f,-5.0f,14,16,10,new Dilation(-3.5f,-4.0f,-2.5f)),ModelTransform.of(-8.7f,-11.25f,-5f,0.0f,0.0f,-0.45379f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet74",ModelPartBuilder.create()
            .uv(336,316).cuboid(-7.0f,-8.0f,-5.0f,14,16,10,new Dilation(-3.5f,-4.0f,-2.5f)),ModelTransform.of(8.7f,-11.25f,-5f,0.0f,0.0f,0.45379f));
        earR.addChild("facet75",ModelPartBuilder.create()
            .uv(256,392).cuboid(-4.0f,-5.0f,-2.0f,8,10,4,new Dilation(-2.0f,-2.5f,-1.0f)),ModelTransform.of(-9.04f,-11.8f,-7.12f,0.0f,0.0f,-0.45379f));
        earL.addChild("facet76",ModelPartBuilder.create()
            .uv(256,392).cuboid(-4.0f,-5.0f,-2.0f,8,10,4,new Dilation(-2.0f,-2.5f,-1.0f)),ModelTransform.of(9.04f,-11.8f,-7.12f,0.0f,0.0f,0.45379f));
        head.addChild("facet77",ModelPartBuilder.create()
            .uv(44,370).cuboid(-6.0f,-8.0f,-3.0f,12,16,6,new Dilation(-3.0f,-4.0f,-1.5f)),ModelTransform.of(-7.21f,-2.1f,-12.62f,0.0f,0.0f,0.34907f));
        head.addChild("facet78",ModelPartBuilder.create()
            .uv(44,370).cuboid(-6.0f,-8.0f,-3.0f,12,16,6,new Dilation(-3.0f,-4.0f,-1.5f)),ModelTransform.of(7.21f,-2.1f,-12.62f,0.0f,0.0f,-0.34907f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        head.addChild("facet79",ModelPartBuilder.create()
            .uv(258,410).cuboid(-5.0f,-1.0f,-2.0f,10,2,4,new Dilation(-2.5f,-0.5f,-1.0f)),ModelTransform.of(-6f,-6.93f,-13.65f,0.0f,0.0f,0.27925f));
        head.addChild("facet80",ModelPartBuilder.create()
            .uv(258,410).cuboid(-5.0f,-1.0f,-2.0f,10,2,4,new Dilation(-2.5f,-0.5f,-1.0f)),ModelTransform.of(6f,-6.93f,-13.65f,0.0f,0.0f,-0.27925f));
        head.addChild("facet81",ModelPartBuilder.create()
            .uv(392,392).cuboid(-5.0f,-2.0f,-3.0f,10,4,6,new Dilation(-2.5f,-1.0f,-1.5f)),ModelTransform.of(-2.18f,-14.68f,-7f,0.0f,0.0f,0.40143f));
        head.addChild("facet82",ModelPartBuilder.create()
            .uv(392,392).cuboid(-5.0f,-2.0f,-3.0f,10,4,6,new Dilation(-2.5f,-1.0f,-1.46875f)),ModelTransform.of(2.18f,-14.68f,-7f,0.0f,0.0f,-0.40143f));
        var jewels=root.addChild("jewels",ModelPartBuilder.create(),ModelTransform.NONE);
        jewels.addChild("facet83",ModelPartBuilder.create()
            .uv(340,410).cuboid(-1.5f,-1.0f,-1.0f,3,2,2),ModelTransform.of(0f,-11.15f,-10.18f,0.0f,0.0f,0.7854f));
        var beak=root.addChild("beak",ModelPartBuilder.create()
            .uv(180,268).cuboid(-13.0f,-11.85f,-13.38f,26,22,20,new Dilation(-6.5f,-5.5f,-5.0f))
            .uv(80,370).cuboid(-12.0f,-8.86f,-11.42f,24,14,8,new Dilation(-6.0f,-3.5f,-2.0f))
            .uv(308,370).cuboid(-10.0f,-8.62f,-12.34f,20,10,8,new Dilation(-5.0f,-2.5f,-2.0f))
            .uv(286,410).cuboid(-4.72f,-5.74f,-11.14f,4,4,2,new Dilation(-1.0f,-1.0f,-0.5f))
            .uv(286,410).cuboid(0.72f,-5.74f,-11.14f,4,4,2,new Dilation(-1.0f,-1.0f,-0.5f))
            .uv(424,392).cuboid(-10.0f,1.0f,-10.95f,20,2,8,new Dilation(-5.0f,-0.5f,-2.0f)),ModelTransform.NONE);
        beak.addChild("facet84",ModelPartBuilder.create()
            .uv(280,392).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(-6.33f,2.71f,-5.8f,0.33161f,0.0f,-0.20944f));
        beak.addChild("facet85",ModelPartBuilder.create()
            .uv(280,392).cuboid(-2.0f,-5.0f,-2.0f,4,10,4,new Dilation(-1.0f,-2.5f,-1.0f)),ModelTransform.of(6.33f,2.71f,-5.8f,0.33161f,0.0f,0.20944f));
        var nose=root.addChild("nose",ModelPartBuilder.create()
            .uv(84,392).cuboid(-5.0f,-3.34f,-8.74f,10,4,12,new Dilation(-2.5f,-1.0f,-3.0f)),ModelTransform.NONE);
        nose.addChild("facet86",ModelPartBuilder.create()
            .uv(212,344).cuboid(-9.0f,-3.0f,-9.0f,18,6,18,new Dilation(-4.5f,-1.5f,-4.5f)),ModelTransform.of(0f,-0.08f,-4.32f,-0.06981f,0.0f,0.0f));
        var leg=root.addChild("leg",ModelPartBuilder.create()
            .uv(272,268).cuboid(-8.0f,-7.0f,-9.0f,16,20,18,new Dilation(-4.0f,-5.0f,-4.5f))
            .uv(64,316).cuboid(-9.0f,3.0f,-10.3f,18,8,20,new Dilation(-4.5f,-2.0f,-5.0f))
            .uv(144,370).cuboid(-9.0f,2.0f,-9.0f,18,4,18,new Dilation(-4.5f,-1.0f,-4.46875f))
            .uv(344,392).cuboid(-5.0f,7.63f,-4.47f,10,2,10,new Dilation(-2.5f,-0.5f,-2.5f))
            .uv(298,410).cuboid(-4.84f,7.72f,-5.6f,4,2,4,new Dilation(-1.0f,-0.5f,-1.0f))
            .uv(298,410).cuboid(-2.0f,7.72f,-5.6f,4,2,4,new Dilation(-0.96875f,-0.5f,-1.0f))
            .uv(298,410).cuboid(0.84f,7.72f,-5.6f,4,2,4,new Dilation(-1.0f,-0.5f,-1.0f)),ModelTransform.NONE);
        root.addChild("legRight",ModelPartBuilder.create()
            .uv(150,410).cuboid(-2.0f,-2.0f,-2.8f,4,4,4,new Dilation(-0.96875f,-1.0f,-1.0f)),ModelTransform.of(-3f,7.35f,-4.56f,0f,0f,0f));
        root.addChild("legMiddle",ModelPartBuilder.create()
            .uv(150,410).cuboid(-2.0f,-2.0f,-2.8f,4,4,4,new Dilation(-1.0f,-1.0f,-1.0f)),ModelTransform.of(0f,7.35f,-4.56f,0f,0f,0f));
        root.addChild("legLeft",ModelPartBuilder.create()
            .uv(150,410).cuboid(-2.0f,-2.0f,-2.8f,4,4,4,new Dilation(-0.96875f,-1.0f,-1.0f)),ModelTransform.of(3f,7.35f,-4.56f,0f,0f,0f));
        root.addChild("armor",ModelPartBuilder.create()
            .uv(388,116).cuboid(-17.0f,-6.5f,-28.0f,6,18,56,new Dilation(-1.5f,-4.5f,-14.0f))
            .uv(388,116).cuboid(11.0f,-6.5f,-28.0f,6,18,56,new Dilation(-1.5f,-4.5f,-14.0f)),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(364,370).cuboid(-17.0f,-12.1f,-16.6f,34,6,12,new Dilation(-8.5f,-1.5f,-3.0f)),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(384,316).cuboid(-10.0f,0.0f,-10.0f,20,6,20,new Dilation(-5.0f,-1.5f,-5.0f)),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(284,344).cuboid(-23.0f,-17.5f,-12.88f,46,4,20,new Dilation(-11.46875f,-1.0f,-5.0f))
            .uv(0,392).cuboid(-8.0f,-17.5f,-10.88f,16,2,16,new Dilation(-4.0f,-0.5f,-4.0f))
            .uv(128,392).cuboid(-7.0f,-17.88f,-9.88f,14,2,14,new Dilation(-3.5f,-0.5f,-3.5f))
            .uv(314,410).cuboid(-3.0f,-18.8f,-8.88f,6,2,4,new Dilation(-1.5f,-0.5f,-1.0f))
            .uv(140,316).cuboid(-12.05f,-19.5f,-9.88f,2,14,14,new Dilation(-0.46875f,-3.5f,-3.5f))
            .uv(140,316).cuboid(10.05f,-19.5f,-9.88f,2,14,14,new Dilation(-0.46875f,-3.5f,-3.5f))
            .uv(216,370).cuboid(-12.4f,-20.5f,-4.88f,2,18,4,new Dilation(-0.5f,-4.46875f,-1.0f))
            .uv(216,370).cuboid(10.4f,-20.5f,-4.88f,2,18,4,new Dilation(-0.5f,-4.46875f,-1.0f))
            .uv(480,392).cuboid(-12.6f,-11.0f,-5.88f,2,4,6,new Dilation(-0.5f,-0.96875f,-1.5f))
            .uv(480,392).cuboid(10.6f,-11.0f,-5.88f,2,4,6,new Dilation(-0.5f,-0.96875f,-1.5f))
            .uv(184,392).cuboid(-12.38f,-19.28f,-0.38f,2,14,2,new Dilation(-0.5f,-3.5f,-0.5f))
            .uv(184,392).cuboid(10.38f,-19.28f,-0.38f,2,14,2,new Dilation(-0.5f,-3.5f,-0.5f)),ModelTransform.NONE);
        saddle.addChild("facet90",ModelPartBuilder.create()
            .uv(0,410).cuboid(-9.0f,-3.0f,-2.0f,18,6,4,new Dilation(-4.5f,-1.5f,-1.0f)),ModelTransform.of(0f,-16.75f,1.12f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet91",ModelPartBuilder.create()
            .uv(166,410).cuboid(-8.0f,-2.0f,-2.0f,16,4,4,new Dilation(-3.96875f,-1.0f,-1.0f)),ModelTransform.of(0f,-16.85f,-6.88f,0.24435f,0.0f,0.0f));
        body.addChild("facet92",ModelPartBuilder.create()
            .uv(464,316).cuboid(-3.0f,-6.0f,-7.0f,6,12,14,new Dilation(-1.5f,-3.0f,-3.5f)),ModelTransform.of(-12.75f,-3.8f,10.37f,0.27925f,0.0f,0.10472f));
        body.addChild("facet93",ModelPartBuilder.create()
            .uv(464,316).cuboid(-3.0f,-6.0f,-7.0f,6,12,14,new Dilation(-1.5f,-3.0f,-3.5f)),ModelTransform.of(12.75f,-3.8f,10.37f,0.27925f,0.0f,-0.10472f));
        body.addChild("facet94",ModelPartBuilder.create()
            .uv(0,268).cuboid(-5.0f,-13.0f,-11.0f,10,26,22,new Dilation(-2.5f,-6.5f,-5.5f)),ModelTransform.of(-11.68f,-1.66f,-9.82f,0.19199f,-0.10472f,-0.15708f));
        body.addChild("facet95",ModelPartBuilder.create()
            .uv(0,268).cuboid(-5.0f,-13.0f,-11.0f,10,26,22,new Dilation(-2.5f,-6.5f,-5.5f)),ModelTransform.of(11.68f,-1.66f,-9.82f,0.19199f,0.10472f,0.15708f));
        body.addChild("facet96",ModelPartBuilder.create()
            .uv(0,344).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(-12.77f,-6.36f,-8.9f,-0.38397f,-0.24435f,-0.36652f));
        body.addChild("facet97",ModelPartBuilder.create()
            .uv(0,344).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(12.77f,-6.36f,-8.9f,-0.38397f,0.24435f,0.36652f));
        body.addChild("facet98",ModelPartBuilder.create()
            .uv(192,392).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(-13.58f,-3.61f,-7.36f,-0.33161f,-0.20944f,-0.27925f));
        body.addChild("facet99",ModelPartBuilder.create()
            .uv(192,392).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(13.58f,-3.61f,-7.36f,-0.33161f,0.20944f,0.27925f));
        body.addChild("facet100",ModelPartBuilder.create()
            .uv(416,344).cuboid(-4.0f,-5.0f,-7.0f,8,10,14,new Dilation(-2.0f,-2.5f,-3.5f)),ModelTransform.of(-12.77f,-5.26f,-2.9f,-0.38397f,-0.24435f,-0.36652f));
        body.addChild("facet101",ModelPartBuilder.create()
            .uv(416,344).cuboid(-4.0f,-5.0f,-7.0f,8,10,14,new Dilation(-2.0f,-2.5f,-3.5f)),ModelTransform.of(12.77f,-5.26f,-2.9f,-0.38397f,0.24435f,0.36652f));
        body.addChild("facet102",ModelPartBuilder.create()
            .uv(192,392).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(-13.58f,-1.97f,-1.36f,-0.33161f,-0.20944f,-0.27925f));
        body.addChild("facet103",ModelPartBuilder.create()
            .uv(192,392).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(13.58f,-1.97f,-1.36f,-0.33161f,0.20944f,0.27925f));
        body.addChild("facet104",ModelPartBuilder.create()
            .uv(0,344).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(-12.77f,-6.36f,3.1f,-0.38397f,-0.24435f,-0.36652f));
        body.addChild("facet105",ModelPartBuilder.create()
            .uv(0,344).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(12.77f,-6.36f,3.1f,-0.38397f,0.24435f,0.36652f));
        body.addChild("facet106",ModelPartBuilder.create()
            .uv(192,392).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(-13.58f,-3.61f,4.64f,-0.33161f,-0.20944f,-0.27925f));
        body.addChild("facet107",ModelPartBuilder.create()
            .uv(192,392).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(13.58f,-3.61f,4.64f,-0.33161f,0.20944f,0.27925f));
        body.addChild("facet108",ModelPartBuilder.create()
            .uv(416,344).cuboid(-4.0f,-5.0f,-7.0f,8,10,14,new Dilation(-2.0f,-2.5f,-3.5f)),ModelTransform.of(-12.77f,-5.26f,9.1f,-0.38397f,-0.24435f,-0.36652f));
        body.addChild("facet109",ModelPartBuilder.create()
            .uv(416,344).cuboid(-4.0f,-5.0f,-7.0f,8,10,14,new Dilation(-2.0f,-2.5f,-3.5f)),ModelTransform.of(12.77f,-5.26f,9.1f,-0.38397f,0.24435f,0.36652f));
        body.addChild("facet110",ModelPartBuilder.create()
            .uv(192,392).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(-13.58f,-1.97f,10.64f,-0.33161f,-0.20944f,-0.27925f));
        body.addChild("facet111",ModelPartBuilder.create()
            .uv(192,392).cuboid(-2.0f,-4.0f,-4.0f,4,8,8,new Dilation(-1.0f,-2.0f,-2.0f)),ModelTransform.of(13.58f,-1.97f,10.64f,-0.33161f,0.20944f,0.27925f));
        head.addChild("facet112",ModelPartBuilder.create()
            .uv(44,344).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(-9.78f,-3.21f,-3.29f,-0.27925f,-0.19199f,-0.24435f));
        head.addChild("facet113",ModelPartBuilder.create()
            .uv(44,344).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(9.78f,-3.21f,-3.29f,-0.27925f,0.19199f,0.24435f));
        head.addChild("facet114",ModelPartBuilder.create()
            .uv(88,344).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(-9.78f,0.21f,-3.29f,-0.27925f,-0.19199f,-0.24435f));
        head.addChild("facet115",ModelPartBuilder.create()
            .uv(88,344).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(9.78f,0.21f,-3.29f,-0.27925f,0.19199f,0.24435f));
        head.addChild("facet116",ModelPartBuilder.create()
            .uv(44,344).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(-9.78f,3.63f,-3.29f,-0.27925f,-0.19199f,-0.24435f));
        head.addChild("facet117",ModelPartBuilder.create()
            .uv(44,344).cuboid(-4.0f,-6.0f,-7.0f,8,12,14,new Dilation(-2.0f,-3.0f,-3.5f)),ModelTransform.of(9.78f,3.63f,-3.29f,-0.27925f,0.19199f,0.24435f));
        leg.addChild("facet118",ModelPartBuilder.create()
            .uv(244,370).cuboid(-7.0f,-6.0f,-4.0f,14,12,8,new Dilation(-3.5f,-3.0f,-2.0f)),ModelTransform.of(0f,2.12f,-3.16f,-0.15708f,0.0f,0.0f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(8.21f,-3.17f,-13.83f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(44,410).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(206,410).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.845f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(220,410).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.845f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=3f; socket.yScale=2f; socket.zScale=1f;
        return model;
    }
}
