package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Gerado com as texturas por scripts/mutations.py. */
final class TascoParts {
    static ModelPart build() {
        var data=new ModelData();
        var root=data.getRoot();
        var body=root.addChild("body",ModelPartBuilder.create()
            .uv(0,0).cuboid(-4.5f,-1f,-8.0f,9,9,16)
            .uv(156,0).cuboid(-4.0f,5.9f,-6.7f,8,3,14)
            .uv(324,0).cuboid(-3.5f,-3.12f,-9.3f,7,5,6),ModelTransform.NONE);
        var fleece=root.addChild("fleece",ModelPartBuilder.create()
            .uv(50,0).cuboid(-5.5f,-1.36f,-4.5f,11,11,9),ModelTransform.NONE);
        fleece.addChild("facet0",ModelPartBuilder.create()
            .uv(118,0).cuboid(-6.0f,-5.5f,-3.5f,12,11,7),ModelTransform.of(0f,3.5f,-5.46f,0.08727f,0.0f,0.0f));
        fleece.addChild("facet1",ModelPartBuilder.create()
            .uv(118,0).cuboid(-6.0f,-5.5f,-3.5f,12,11,7),ModelTransform.of(0f,3.63f,5.51f,-0.06981f,0.0f,0.0f));
        var head=root.addChild("head",ModelPartBuilder.create()
            .uv(218,0).cuboid(-3.5f,-4f,-6.68f,7,7,7)
            .uv(394,0).cuboid(-4.0f,-4.98f,-5.91f,8,3,7)
            .uv(220,25).cuboid(-2.0f,0.38f,-8.75f,4,3,3)
            .uv(350,25).cuboid(-1.44f,1.1f,-8.99f,1,1,1)
            .uv(350,25).cuboid(0.44f,1.1f,-8.99f,1,1,1)
            .uv(446,0).cuboid(-2.0f,-6.06f,-5.63f,4,3,6),ModelTransform.NONE);
        var earR=root.addChild("earR",ModelPartBuilder.create(),ModelTransform.NONE);
        earR.addChild("facet2",ModelPartBuilder.create()
            .uv(254,25).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(-4.34f,-2.26f,-1.48f,-0.12217f,0.0f,-1.18682f));
        var earL=root.addChild("earL",ModelPartBuilder.create(),ModelTransform.NONE);
        earL.addChild("facet3",ModelPartBuilder.create()
            .uv(254,25).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(4.34f,-2.26f,-1.48f,-0.12217f,0.0f,1.18682f));
        earR.addChild("facet4",ModelPartBuilder.create()
            .uv(354,25).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(-4.46f,-2.8f,-2.23f,-0.12217f,0.0f,-1.18682f));
        earL.addChild("facet5",ModelPartBuilder.create()
            .uv(354,25).cuboid(-0.5f,-0.5f,-0.5f,1,1,1),ModelTransform.of(4.46f,-2.8f,-2.23f,-0.12217f,0.0f,1.18682f));
        root.addChild("eyes",ModelPartBuilder.create(),ModelTransform.NONE);
        root.addChild("front",ModelPartBuilder.create()
            .uv(200,0).cuboid(-2.0f,-0.44f,-2.5f,4,11,5)
            .uv(110,25).cuboid(-2.0f,7.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(126,25).cuboid(-2.0f,10f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(332,25).cuboid(-0.5f,10.08f,-3.18f,1,2,1),ModelTransform.NONE);
        root.addChild("hind",ModelPartBuilder.create()
            .uv(200,0).cuboid(-2.0f,-0.44f,-2.5f,4,11,5)
            .uv(110,25).cuboid(-2.0f,7.59f,-2.0f,4,3,4,new Dilation(0.03125f,0.03125f,0.0f))
            .uv(126,25).cuboid(-2.0f,10f,-2.83f,4,2,5,new Dilation(0.0625f,0.0f,0.0f))
            .uv(332,25).cuboid(-0.5f,10.08f,-3.18f,1,2,1),ModelTransform.NONE);
        root.addChild("helmet",ModelPartBuilder.create()
            .uv(50,25).cuboid(-4.0f,-5.5f,-5.98f,8,2,6,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.NONE);
        root.addChild("armor",ModelPartBuilder.create()
            .uv(90,0).cuboid(-6.83f,-1.59f,-6.0f,2,8,12)
            .uv(90,0).cuboid(4.83f,-1.59f,-6.0f,2,8,12),ModelTransform.NONE);
        root.addChild("guard",ModelPartBuilder.create()
            .uv(424,0).cuboid(-2.5f,1.02f,-3.0f,5,4,6),ModelTransform.NONE);
        var saddle=root.addChild("saddle",ModelPartBuilder.create()
            .uv(262,0).cuboid(-6.5f,-2.76f,-5.0f,13,2,10)
            .uv(466,0).cuboid(-4.0f,-3.26f,-4.0f,8,1,8)
            .uv(78,25).cuboid(-3.5f,-3.64f,-3.5f,7,1,7,new Dilation(0.03125f,0.0f,0.0f))
            .uv(336,25).cuboid(-1.5f,-4.56f,-5.0f,3,1,2)
            .uv(246,0).cuboid(-6.55f,-2.26f,-3.5f,1,7,7)
            .uv(246,0).cuboid(5.55f,-2.26f,-3.5f,1,7,7)
            .uv(350,0).cuboid(-6.9f,-2.26f,-1.0f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(350,0).cuboid(5.9f,-2.26f,-1.0f,1,9,2,new Dilation(0.0f,0.03125f,0.0f))
            .uv(262,25).cuboid(-7.1f,3.74f,-1.5f,1,2,3)
            .uv(262,25).cuboid(6.1f,3.74f,-1.5f,1,2,3)
            .uv(106,25).cuboid(-6.88f,-2.04f,3.0f,1,7,1)
            .uv(106,25).cuboid(5.88f,-2.04f,3.0f,1,7,1),ModelTransform.NONE);
        saddle.addChild("facet6",ModelPartBuilder.create()
            .uv(270,25).cuboid(-4.5f,-1.5f,-1.0f,9,3,2),ModelTransform.of(0f,-3.01f,4f,-0.20944f,0.0f,0.0f));
        saddle.addChild("facet7",ModelPartBuilder.create()
            .uv(312,25).cuboid(-4.0f,-1.0f,-1.0f,8,2,2,new Dilation(0.03125f,0.0f,0.0f)),ModelTransform.of(0f,-3.11f,-4f,0.24435f,0.0f,0.0f));
        var tail=root.addChild("tail",ModelPartBuilder.create(),ModelTransform.NONE);
        tail.addChild("facet8",ModelPartBuilder.create()
            .uv(292,25).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(0f,2.5f,8.52f,0.27925f,0.0f,0.0f));
        tail.addChild("facet9",ModelPartBuilder.create()
            .uv(234,25).cuboid(-1.5f,-1.5f,-1.5f,3,3,3),ModelTransform.of(0f,3.76f,9.52f,0.13963f,0.0f,0.0f));
        head.addChild("facet10",ModelPartBuilder.create()
            .uv(144,25).cuboid(-1.5f,-2.0f,-1.5f,3,4,3),ModelTransform.of(-3.45f,2.705f,-6.51f,-0.45249f,0.0f,1.45069f));
        head.addChild("facet11",ModelPartBuilder.create()
            .uv(144,25).cuboid(-1.5f,-2.0f,-1.5f,3,4,3),ModelTransform.of(3.45f,2.705f,-6.51f,-0.45249f,0.0f,-1.45069f));
        head.addChild("facet12",ModelPartBuilder.create()
            .uv(300,25).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(-5.25f,1.539f,-7.675f,0.31721f,0.0f,-0.2553f));
        head.addChild("facet13",ModelPartBuilder.create()
            .uv(300,25).cuboid(-1.0f,-1.5f,-1.0f,2,3,2),ModelTransform.of(5.25f,1.539f,-7.675f,0.31721f,0.0f,0.2553f));
        head.addChild("facet14",ModelPartBuilder.create()
            .uv(346,25).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(-5.25f,-0.756f,-8.395f,0.2551f,0.0f,0.35163f));
        head.addChild("facet15",ModelPartBuilder.create()
            .uv(346,25).cuboid(-0.5f,-1.0f,-0.5f,1,2,1),ModelTransform.of(5.25f,-0.756f,-8.395f,0.2551f,0.0f,-0.35163f));
        head.addChild("facet16",ModelPartBuilder.create()
            .uv(246,25).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(-3.245f,-4.0f,-1.15f,0.48914f,0.0f,-0.8941f));
        head.addChild("facet17",ModelPartBuilder.create()
            .uv(246,25).cuboid(-1.0f,-2.0f,-1.0f,2,4,2),ModelTransform.of(3.245f,-4.0f,-1.15f,0.48914f,0.0f,0.8941f));
        head.addChild("facet18",ModelPartBuilder.create()
            .uv(308,25).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(-4.905f,-4.22f,-3.41f,-1.01104f,0.0f,0.48896f));
        head.addChild("facet19",ModelPartBuilder.create()
            .uv(308,25).cuboid(-0.5f,-2.0f,-0.5f,1,4,1),ModelTransform.of(4.905f,-4.22f,-3.41f,-1.01104f,0.0f,-0.48896f));
        body.addChild("facet20",ModelPartBuilder.create()
            .uv(356,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(-3.99f,3.17f,-4.64f,0.27925f,-0.15708f,-0.17453f));
        body.addChild("facet21",ModelPartBuilder.create()
            .uv(356,0).cuboid(-1.5f,-3.0f,-2.5f,3,6,5,new Dilation(-0.1950f,-0.1800f,-0.2250f)),ModelTransform.of(3.99f,3.17f,-4.64f,0.27925f,0.15708f,0.17453f));
        body.addChild("facet24",ModelPartBuilder.create()
            .uv(308,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(-3.94f,3.85f,5.12f,-0.22689f,-0.15708f,0.19199f));
        body.addChild("facet25",ModelPartBuilder.create()
            .uv(308,0).cuboid(-1.5f,-3.5f,-2.5f,3,7,5,new Dilation(-0.1950f,-0.2100f,-0.2250f)),ModelTransform.of(3.94f,3.85f,5.12f,-0.22689f,0.15708f,-0.19199f));
        body.addChild("facet30",ModelPartBuilder.create()
            .uv(16,25).cuboid(-1.5f,-2.0f,-2.5f,3,4,5),ModelTransform.of(-4.4f,3.97f,-5.96f,-0.33161f,-0.2618f,-0.08727f));
        body.addChild("facet31",ModelPartBuilder.create()
            .uv(16,25).cuboid(-1.5f,-2.0f,-2.5f,3,4,5),ModelTransform.of(4.4f,3.97f,-5.96f,-0.33161f,0.2618f,0.08727f));
        head.addChild("facet34",ModelPartBuilder.create()
            .uv(168,25).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(-3.29f,-0.05f,-1.85f,-0.27925f,-0.20944f,-0.24435f));
        head.addChild("facet35",ModelPartBuilder.create()
            .uv(168,25).cuboid(-1.0f,-1.5f,-2.0f,2,3,4),ModelTransform.of(3.29f,-0.05f,-1.85f,-0.27925f,0.20944f,0.24435f));
        root.addChild("socket",ModelPartBuilder.create(),ModelTransform.of(2.29f,-0.95f,-6.415f,0f,0f,0f));
        root.addChild("orbit",ModelPartBuilder.create()
            .uv(32,25).cuboid(-4f,-4f,-0.5f,8,8,1,new Dilation(-3.5f,-3.5f,0f)),ModelTransform.NONE);
        root.addChild("focusL",ModelPartBuilder.create()
            .uv(192,25).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        root.addChild("focusR",ModelPartBuilder.create()
            .uv(206,25).cuboid(-3f,-3f,-0.981f,6,6,1,new Dilation(-2.725f,-2.54f,-0.442f)),ModelTransform.NONE);
        var model=TexturedModelData.of(data,512,512).createModel();
        var socket=model.getChild("socket");
        socket.xScale=2f; socket.yScale=1.15f; socket.zScale=0.65f;
        return model;
    }
}
