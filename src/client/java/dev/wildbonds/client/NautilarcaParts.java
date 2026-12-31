package dev.wildbonds.client;

import net.minecraft.client.model.*;

/** Geometria e UV geradas por scripts/marine_art.py. */
final class NautilarcaParts {
    static ModelPart build() {
        var data = new ModelData();
        var root = data.getRoot();
        var body = root.addChild("body", ModelPartBuilder.create(), ModelTransform.NONE);
        var head = root.addChild("head", ModelPartBuilder.create(), ModelTransform.NONE);
        var iris = root.addChild("iris", ModelPartBuilder.create(), ModelTransform.NONE);
        var tendril = root.addChild("tendril", ModelPartBuilder.create(), ModelTransform.NONE);
        var curl = root.addChild("curl", ModelPartBuilder.create(), ModelTransform.NONE);
        var finger = root.addChild("finger", ModelPartBuilder.create(), ModelTransform.NONE);
        var saddle = root.addChild("saddle", ModelPartBuilder.create(), ModelTransform.NONE);
        var armor = root.addChild("armor", ModelPartBuilder.create(), ModelTransform.NONE);
        body.addChild("c0", ModelPartBuilder.create().uv(244, 0).cuboid(-12.5f, -8.5f, -16.5f, 25, 17, 33, new Dilation(0.08f, 0.19f, 0.1f)),
            ModelTransform.of(0f, 6.84f, -2.82f, 0.0f, 0.0f, 0.0f));
        body.addChild("c1", ModelPartBuilder.create().uv(0, 0).cuboid(-14.0f, -13.5f, -17.0f, 28, 27, 34, new Dilation(0.03f, -0.04f, -0.11f)),
            ModelTransform.of(0f, 3.34f, 5.36f, 0.0f, 0.0f, 0.0f));
        body.addChild("c2", ModelPartBuilder.create().uv(0, 61).cuboid(-12.5f, -2.0f, -10.0f, 25, 4, 20, new Dilation(-0.13f, 0.12f, -0.24f)),
            ModelTransform.of(0f, -9.16f, 3.5f, 0.0f, 0.0f, 0.0f));
        body.addChild("c3", ModelPartBuilder.create().uv(76, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(-0.12f, 0.15f, 0.15f)),
            ModelTransform.of(0f, 3.66f, 22.14f, -0.0f, 0.0f, 0.0f));
        body.addChild("c4", ModelPartBuilder.create().uv(324, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, 3.66f, 22.14f, -0.0f, 0.0f, 0.0f));
        body.addChild("c5", ModelPartBuilder.create().uv(324, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, 3.66f, 22.14f, -0.0f, 0.0f, 0.0f));
        body.addChild("c6", ModelPartBuilder.create().uv(152, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(-0.06f, 0.15f, 0.15f)),
            ModelTransform.of(0f, 8.092581f, 21.124424f, -0.441763f, 0.0f, 0.0f));
        body.addChild("c7", ModelPartBuilder.create().uv(344, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, 8.092581f, 21.124424f, -0.441763f, 0.0f, 0.0f));
        body.addChild("c8", ModelPartBuilder.create().uv(344, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, 8.092581f, 21.124424f, -0.441763f, 0.0f, 0.0f));
        body.addChild("c9", ModelPartBuilder.create().uv(228, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(0.0f, 0.15f, 0.15f)),
            ModelTransform.of(0f, 11.990527f, 18.200188f, -0.828576f, 0.0f, 0.0f));
        body.addChild("c10", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, 11.990527f, 18.200188f, -0.828576f, 0.0f, 0.0f));
        body.addChild("c11", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, 11.990527f, 18.200188f, -0.828576f, 0.0f, 0.0f));
        body.addChild("c12", ModelPartBuilder.create().uv(228, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(-0.12f, 0.15f, 0.15f)),
            ModelTransform.of(0f, 14.883689f, 13.72f, -1.15267f, 0.0f, 0.0f));
        body.addChild("c13", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, 14.883689f, 13.72f, -1.15267f, 0.0f, 0.0f));
        body.addChild("c14", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, 14.883689f, 13.72f, -1.15267f, 0.0f, 0.0f));
        body.addChild("c15", ModelPartBuilder.create().uv(76, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(-0.06f, 0.15f, 0.15f)),
            ModelTransform.of(0f, 16.423108f, 8.224235f, -1.43592f, 0.0f, 0.0f));
        body.addChild("c16", ModelPartBuilder.create().uv(324, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, 16.423108f, 8.224235f, -1.43592f, 0.0f, 0.0f));
        body.addChild("c17", ModelPartBuilder.create().uv(324, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, 16.423108f, 8.224235f, -1.43592f, 0.0f, 0.0f));
        body.addChild("c18", ModelPartBuilder.create().uv(228, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(0.0f, 0.15f, 0.15f)),
            ModelTransform.of(0f, 16.423108f, 2.375765f, -1.705673f, 0.0f, 0.0f));
        body.addChild("c19", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, 16.423108f, 2.375765f, -1.705673f, 0.0f, 0.0f));
        body.addChild("c20", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, 16.423108f, 2.375765f, -1.705673f, 0.0f, 0.0f));
        body.addChild("c21", ModelPartBuilder.create().uv(76, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(-0.12f, 0.15f, 0.15f)),
            ModelTransform.of(0f, 14.883689f, -3.12f, -1.988922f, 0.0f, 0.0f));
        body.addChild("c22", ModelPartBuilder.create().uv(324, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, 14.883689f, -3.12f, -1.988922f, 0.0f, 0.0f));
        body.addChild("c23", ModelPartBuilder.create().uv(324, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, 14.883689f, -3.12f, -1.988922f, 0.0f, 0.0f));
        body.addChild("c24", ModelPartBuilder.create().uv(152, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(-0.06f, 0.15f, 0.15f)),
            ModelTransform.of(0f, 11.990527f, -7.600188f, -2.313017f, 0.0f, 0.0f));
        body.addChild("c25", ModelPartBuilder.create().uv(344, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, 11.990527f, -7.600188f, -2.313017f, 0.0f, 0.0f));
        body.addChild("c26", ModelPartBuilder.create().uv(344, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, 11.990527f, -7.600188f, -2.313017f, 0.0f, 0.0f));
        body.addChild("c27", ModelPartBuilder.create().uv(228, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(0.0f, 0.15f, 0.15f)),
            ModelTransform.of(0f, 8.092581f, -10.524424f, -2.699829f, 0.0f, 0.0f));
        body.addChild("c28", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, 8.092581f, -10.524424f, -2.699829f, 0.0f, 0.0f));
        body.addChild("c29", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, 8.092581f, -10.524424f, -2.699829f, 0.0f, 0.0f));
        body.addChild("c30", ModelPartBuilder.create().uv(228, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(-0.12f, 0.15f, 0.15f)),
            ModelTransform.of(0f, 3.66f, -11.54f, -3.141593f, 0.0f, 0.0f));
        body.addChild("c31", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, 3.66f, -11.54f, -3.141593f, 0.0f, 0.0f));
        body.addChild("c32", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, 3.66f, -11.54f, -3.141593f, 0.0f, 0.0f));
        body.addChild("c33", ModelPartBuilder.create().uv(76, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(-0.06f, 0.15f, 0.15f)),
            ModelTransform.of(0f, -0.772581f, -10.524424f, 2.699829f, 0.0f, 0.0f));
        body.addChild("c34", ModelPartBuilder.create().uv(324, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, -0.772581f, -10.524424f, 2.699829f, 0.0f, 0.0f));
        body.addChild("c35", ModelPartBuilder.create().uv(324, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, -0.772581f, -10.524424f, 2.699829f, 0.0f, 0.0f));
        body.addChild("c36", ModelPartBuilder.create().uv(228, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(0.0f, 0.15f, 0.15f)),
            ModelTransform.of(0f, -4.670527f, -7.600188f, 2.313017f, 0.0f, 0.0f));
        body.addChild("c37", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, -4.670527f, -7.600188f, 2.313017f, 0.0f, 0.0f));
        body.addChild("c38", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, -4.670527f, -7.600188f, 2.313017f, 0.0f, 0.0f));
        body.addChild("c39", ModelPartBuilder.create().uv(76, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(-0.12f, 0.15f, 0.15f)),
            ModelTransform.of(0f, -7.563689f, -3.12f, 1.988922f, 0.0f, 0.0f));
        body.addChild("c40", ModelPartBuilder.create().uv(324, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, -7.563689f, -3.12f, 1.988922f, 0.0f, 0.0f));
        body.addChild("c41", ModelPartBuilder.create().uv(324, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, -7.563689f, -3.12f, 1.988922f, 0.0f, 0.0f));
        body.addChild("c42", ModelPartBuilder.create().uv(152, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(-0.06f, 0.15f, 0.15f)),
            ModelTransform.of(0f, -9.103108f, 2.375765f, 1.705673f, 0.0f, 0.0f));
        body.addChild("c43", ModelPartBuilder.create().uv(344, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, -9.103108f, 2.375765f, 1.705673f, 0.0f, 0.0f));
        body.addChild("c44", ModelPartBuilder.create().uv(344, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, -9.103108f, 2.375765f, 1.705673f, 0.0f, 0.0f));
        body.addChild("c45", ModelPartBuilder.create().uv(228, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(0.0f, 0.15f, 0.15f)),
            ModelTransform.of(0f, -9.103108f, 8.224235f, 1.43592f, 0.0f, 0.0f));
        body.addChild("c46", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, -9.103108f, 8.224235f, 1.43592f, 0.0f, 0.0f));
        body.addChild("c47", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, -9.103108f, 8.224235f, 1.43592f, 0.0f, 0.0f));
        body.addChild("c48", ModelPartBuilder.create().uv(228, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(-0.12f, 0.15f, 0.15f)),
            ModelTransform.of(0f, -7.563689f, 13.72f, 1.15267f, 0.0f, 0.0f));
        body.addChild("c49", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, -7.563689f, 13.72f, 1.15267f, 0.0f, 0.0f));
        body.addChild("c50", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, -7.563689f, 13.72f, 1.15267f, 0.0f, 0.0f));
        body.addChild("c51", ModelPartBuilder.create().uv(76, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(-0.06f, 0.15f, 0.15f)),
            ModelTransform.of(0f, -4.670527f, 18.200188f, 0.828576f, 0.0f, 0.0f));
        body.addChild("c52", ModelPartBuilder.create().uv(324, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, -4.670527f, 18.200188f, 0.828576f, 0.0f, 0.0f));
        body.addChild("c53", ModelPartBuilder.create().uv(324, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, -4.670527f, 18.200188f, 0.828576f, 0.0f, 0.0f));
        body.addChild("c54", ModelPartBuilder.create().uv(228, 85).cuboid(-14.5f, -3.5f, -4.5f, 29, 7, 9, new Dilation(0.0f, 0.15f, 0.15f)),
            ModelTransform.of(0f, -0.772581f, 21.124424f, 0.441763f, 0.0f, 0.0f));
        body.addChild("c55", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(-13.92f, -0.772581f, 21.124424f, 0.441763f, 0.0f, 0.0f));
        body.addChild("c56", ModelPartBuilder.create().uv(364, 85).cuboid(-1.5f, -4.0f, -3.5f, 3, 8, 7, new Dilation(0.04f, -0.22f, 0.23f)),
            ModelTransform.of(13.92f, -0.772581f, 21.124424f, 0.441763f, 0.0f, 0.0f));
        body.addChild("c57", ModelPartBuilder.create().uv(124, 0).cuboid(-15.5f, -12.5f, -14.5f, 31, 25, 29, new Dilation(0.24f, 0.01f, -0.09f)),
            ModelTransform.of(0f, 3.2f, 5.24f, 0.0f, 0.0f, 0.0f));
        body.addChild("c58", ModelPartBuilder.create().uv(280, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(-15.52f, 3.3f, 19.3f, -0.0f, 0.0f, 0.0f));
        body.addChild("c59", ModelPartBuilder.create().uv(280, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(15.52f, 3.3f, 19.3f, -0.0f, 0.0f, 0.0f));
        body.addChild("c60", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(-15.52f, 9.19f, 17.416317f, -0.60337f, 0.0f, 0.0f));
        body.addChild("c61", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(15.52f, 9.19f, 17.416317f, -0.60337f, 0.0f, 0.0f));
        body.addChild("c62", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(-15.52f, 13.501779f, 12.27f, -1.120253f, 0.0f, 0.0f));
        body.addChild("c63", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(15.52f, 13.501779f, 12.27f, -1.120253f, 0.0f, 0.0f));
        body.addChild("c64", ModelPartBuilder.create().uv(280, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(-15.52f, 15.08f, 5.24f, -1.570796f, 0.0f, 0.0f));
        body.addChild("c65", ModelPartBuilder.create().uv(280, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(15.52f, 15.08f, 5.24f, -1.570796f, 0.0f, 0.0f));
        body.addChild("c66", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(-15.52f, 13.501779f, -1.79f, -2.02134f, 0.0f, 0.0f));
        body.addChild("c67", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(15.52f, 13.501779f, -1.79f, -2.02134f, 0.0f, 0.0f));
        body.addChild("c68", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(-15.52f, 9.19f, -6.936317f, -2.538223f, 0.0f, 0.0f));
        body.addChild("c69", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(15.52f, 9.19f, -6.936317f, -2.538223f, 0.0f, 0.0f));
        body.addChild("c70", ModelPartBuilder.create().uv(280, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(-15.52f, 3.3f, -8.82f, -3.141593f, 0.0f, 0.0f));
        body.addChild("c71", ModelPartBuilder.create().uv(280, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(15.52f, 3.3f, -8.82f, -3.141593f, 0.0f, 0.0f));
        body.addChild("c72", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(-15.52f, -2.59f, -6.936317f, 2.538223f, 0.0f, 0.0f));
        body.addChild("c73", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(15.52f, -2.59f, -6.936317f, 2.538223f, 0.0f, 0.0f));
        body.addChild("c74", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(-15.52f, -6.901779f, -1.79f, 2.02134f, 0.0f, 0.0f));
        body.addChild("c75", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(15.52f, -6.901779f, -1.79f, 2.02134f, 0.0f, 0.0f));
        body.addChild("c76", ModelPartBuilder.create().uv(280, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(-15.52f, -8.48f, 5.24f, 1.570796f, 0.0f, 0.0f));
        body.addChild("c77", ModelPartBuilder.create().uv(280, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(15.52f, -8.48f, 5.24f, 1.570796f, 0.0f, 0.0f));
        body.addChild("c78", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(-15.52f, -6.901779f, 12.27f, 1.120253f, 0.0f, 0.0f));
        body.addChild("c79", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(15.52f, -6.901779f, 12.27f, 1.120253f, 0.0f, 0.0f));
        body.addChild("c80", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(-15.52f, -2.59f, 17.416317f, 0.60337f, 0.0f, 0.0f));
        body.addChild("c81", ModelPartBuilder.create().uv(290, 103).cuboid(-0.5f, -1.0f, -2.0f, 1, 2, 4, new Dilation(0.23f, 0.15f, 0.16f)),
            ModelTransform.of(15.52f, -2.59f, 17.416317f, 0.60337f, 0.0f, 0.0f));
        body.addChild("c82", ModelPartBuilder.create().uv(442, 0).cuboid(-3.0f, -8.0f, -6.0f, 6, 16, 12, new Dilation(0.12f, 0.11f, 0.18f)),
            ModelTransform.of(-11.94f, 2.88f, 18.12f, 0.226893f, 0.0f, -0.139626f));
        body.addChild("c83", ModelPartBuilder.create().uv(442, 0).cuboid(-3.0f, -8.0f, -6.0f, 6, 16, 12, new Dilation(0.12f, 0.11f, 0.18f)),
            ModelTransform.of(11.94f, 2.88f, 18.12f, 0.226893f, 0.0f, 0.139626f));
        body.addChild("c84", ModelPartBuilder.create().uv(112, 61).cuboid(-11.0f, -6.5f, -5.0f, 22, 13, 10, new Dilation(0.22f, -0.06f, -0.09f)),
            ModelTransform.of(0f, -3.36f, 20.7f, 0.314159f, 0.0f, 0.0f));
        body.addChild("c85", ModelPartBuilder.create().uv(252, 61).cuboid(-14.5f, -5.5f, -4.5f, 29, 11, 9, new Dilation(0.0f, 0.14f, 0.16f)),
            ModelTransform.of(0f, -2.7f, -13.44f, 0.383972f, 0.0f, 0.0f));
        body.addChild("c86", ModelPartBuilder.create().uv(90, 61).cuboid(-2.5f, -9.0f, -3.0f, 5, 18, 6, new Dilation(-0.11f, 0.21f, 0.06f)),
            ModelTransform.of(-12.34f, 4.94f, -12.78f, 0.20944f, 0.0f, -0.122173f));
        body.addChild("c87", ModelPartBuilder.create().uv(90, 61).cuboid(-2.5f, -9.0f, -3.0f, 5, 18, 6, new Dilation(-0.11f, 0.21f, 0.06f)),
            ModelTransform.of(12.34f, 4.94f, -12.78f, 0.20944f, 0.0f, 0.122173f));
        head.addChild("c88", ModelPartBuilder.create().uv(360, 0).cuboid(-12.5f, -7.0f, -8.0f, 25, 14, 16, new Dilation(0.22f, 0.13f, -0.08f)),
            ModelTransform.of(0f, 0.04f, -4.42f, 0.0f, 0.0f, 0.0f));
        head.addChild("c89", ModelPartBuilder.create().uv(176, 61).cuboid(-13.0f, -4.5f, -6.0f, 26, 9, 12, new Dilation(0.22f, -0.12f, 0.13f)),
            ModelTransform.of(0f, -4.1f, -8.32f, -0.122173f, 0.0f, 0.0f));
        head.addChild("c90", ModelPartBuilder.create().uv(384, 61).cuboid(-10.5f, -2.5f, -7.0f, 21, 5, 14, new Dilation(0.02f, 0.19f, -0.19f)),
            ModelTransform.of(0f, -7.24f, -6.7f, 0.15708f, 0.0f, 0.0f));
        head.addChild("c91", ModelPartBuilder.create().uv(192, 103).cuboid(-8.5f, -1.5f, -2.5f, 17, 3, 5, new Dilation(-0.03f, -0.14f, 0.07f)),
            ModelTransform.of(0f, -7.08f, -14.06f, 0.244346f, 0.0f, 0.0f));
        head.addChild("c92", ModelPartBuilder.create().uv(130, 103).cuboid(-2.0f, -2.0f, -3.0f, 4, 4, 6, new Dilation(0.07f, -0.24f, 0.25f)),
            ModelTransform.of(-9.64f, -6.56f, -12.08f, 0.0f, -0.349066f, -0.244346f));
        head.addChild("c93", ModelPartBuilder.create().uv(130, 103).cuboid(-2.0f, -2.0f, -3.0f, 4, 4, 6, new Dilation(0.07f, -0.24f, 0.25f)),
            ModelTransform.of(9.64f, -6.56f, -12.08f, 0.0f, 0.349066f, 0.244346f));
        head.addChild("c94", ModelPartBuilder.create().uv(444, 85).cuboid(-1.0f, -3.0f, -3.5f, 2, 6, 7, new Dilation(-0.25f, -0.0113f, 0.1062f)),
            ModelTransform.of(-13.62f, -0.52f, -10.78f, 0.15708f, 0.0f, 0.0f));
        head.addChild("c95", ModelPartBuilder.create().uv(444, 85).cuboid(-1.0f, -3.0f, -3.5f, 2, 6, 7, new Dilation(-0.25f, -0.0113f, 0.1062f)),
            ModelTransform.of(13.62f, -0.52f, -10.78f, 0.15708f, 0.0f, 0.0f));
        head.addChild("c96", ModelPartBuilder.create().uv(0, 103).cuboid(-1.5f, -1.0f, -5.0f, 3, 2, 10, new Dilation(-0.06f, -0.24f, -0.1835f)),
            ModelTransform.of(-13.34f, -3.5334f, -10.54f, 0.226893f, 0.0f, 0.0f));
        head.addChild("c97", ModelPartBuilder.create().uv(0, 103).cuboid(-1.5f, -1.0f, -5.0f, 3, 2, 10, new Dilation(-0.06f, -0.24f, -0.1835f)),
            ModelTransform.of(13.34f, -3.5334f, -10.54f, 0.226893f, 0.0f, 0.0f));
        iris.addChild("c98", ModelPartBuilder.create().uv(150, 103).cuboid(-0.5f, -2.0f, -3.0f, 1, 4, 6, new Dilation(-0.32f, 0.1736f, -0.1348f)),
            ModelTransform.of(-14.396f, 0f, -10.96f, 0.15708f, 0.0f, 0.0f));
        iris.addChild("c99", ModelPartBuilder.create().uv(150, 103).cuboid(-0.5f, -2.0f, -3.0f, 1, 4, 6, new Dilation(-0.32f, 0.1736f, -0.1348f)),
            ModelTransform.of(14.396f, 0f, -10.96f, 0.15708f, 0.0f, 0.0f));
        iris.addChild("c100", ModelPartBuilder.create().uv(300, 103).cuboid(-0.5f, -2.0f, -1.0f, 1, 4, 2, new Dilation(-0.38f, -0.1475f, 0.2103f)),
            ModelTransform.of(-14.63f, 0f, -11.28f, 0.0f, 0.0f, 0.0f));
        iris.addChild("c101", ModelPartBuilder.create().uv(300, 103).cuboid(-0.5f, -2.0f, -1.0f, 1, 4, 2, new Dilation(-0.38f, -0.1475f, 0.2103f)),
            ModelTransform.of(14.63f, 0f, -11.28f, 0.0f, 0.0f, 0.0f));
        iris.addChild("c102", ModelPartBuilder.create().uv(404, 103).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(-0.37f, 0.1669f, 0.1916f)),
            ModelTransform.of(-14.8f, -1.235f, -12.3174f, 0.0f, 0.0f, 0.0f));
        iris.addChild("c103", ModelPartBuilder.create().uv(404, 103).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1, new Dilation(-0.37f, 0.1669f, 0.1916f)),
            ModelTransform.of(14.8f, -1.235f, -12.3174f, 0.0f, 0.0f, 0.0f));
        head.addChild("c104", ModelPartBuilder.create().uv(454, 61).cuboid(-4.5f, -3.0f, -6.5f, 9, 6, 13, new Dilation(0.22f, 0.23f, -0.17f)),
            ModelTransform.of(0f, 7.1f, -6.16f, 0.226893f, 0.0f, 0.0f));
        head.addChild("c105", ModelPartBuilder.create().uv(306, 103).cuboid(-3.0f, -2.0f, -0.5f, 6, 4, 1, new Dilation(0.21f, -0.14f, -0.01f)),
            ModelTransform.of(0f, 8.48f, -12.42f, 0.226893f, 0.0f, 0.0f));
        tendril.addChild("c106", ModelPartBuilder.create().uv(462, 85).cuboid(-1.5f, -1.5f, -5.0f, 3, 3, 10, new Dilation(-0.01f, 0.14f, 0.15f)),
            ModelTransform.of(0f, 0f, -4.34f, 0.0f, 0.0f, 0.0f));
        curl.addChild("c107", ModelPartBuilder.create().uv(70, 103).cuboid(-1.0f, -1.0f, -4.5f, 2, 2, 9, new Dilation(0.17f, 0.19f, 0.01f)),
            ModelTransform.of(0f, 0f, -3.82f, 0.0f, 0.0f, 0.0f));
        curl.addChild("c108", ModelPartBuilder.create().uv(320, 103).cuboid(-1.0f, -1.5f, -1.0f, 2, 3, 2, new Dilation(0.23f, -0.19f, -0.12f)),
            ModelTransform.of(0f, 0f, -7.22f, 0.0f, 0.0f, 0.0f));
        finger.addChild("c109", ModelPartBuilder.create().uv(254, 103).cuboid(-1.0f, -1.0f, -3.0f, 2, 2, 6, new Dilation(-0.12f, -0.09f, 0.01f)),
            ModelTransform.of(0f, 0f, -2.5f, 0.0f, 0.0f, 0.0f));
        finger.addChild("c110", ModelPartBuilder.create().uv(328, 103).cuboid(-0.5f, -0.5f, -1.5f, 1, 1, 3, new Dilation(0.13f, 0.18f, 0.04f)),
            ModelTransform.of(0f, -0.72f, -5.96f, -0.488692f, 0.0f, 0.0f));
        tendril.addChild("c111", ModelPartBuilder.create().uv(172, 103).cuboid(-1.0f, -0.5f, -4.0f, 2, 1, 8, new Dilation(0.19f, 0.18f, -0.06f)),
            ModelTransform.of(0f, 1.22f, -3.0f, 0.0f, 0.0f, 0.0f));
        curl.addChild("c112", ModelPartBuilder.create().uv(236, 103).cuboid(-1.5f, -1.0f, -3.0f, 3, 2, 6, new Dilation(-0.17f, 0.17f, -0.03f)),
            ModelTransform.of(0f, 0.46f, -4.36f, 0.0f, 0.0f, 0.0f));
        finger.addChild("c113", ModelPartBuilder.create().uv(328, 103).cuboid(-0.5f, -0.5f, -1.5f, 1, 1, 3, new Dilation(0.02f, 0.14f, 0.2f)),
            ModelTransform.of(0f, -1.98f, -8.46f, -0.471239f, 0.0f, 0.0f));
        saddle.addChild("c114", ModelPartBuilder.create().uv(384, 85).cuboid(-8.0f, -0.5f, -7.0f, 16, 1, 14, new Dilation(0.0f, 0.24f, -0.2f)),
            ModelTransform.of(0f, -11.3f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c115", ModelPartBuilder.create().uv(26, 103).cuboid(-5.5f, -0.5f, -5.5f, 11, 1, 11, new Dilation(0.15f, 0.15f, 0.13f)),
            ModelTransform.of(0f, -12.28f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c116", ModelPartBuilder.create().uv(92, 103).cuboid(-4.5f, -0.5f, -5.0f, 9, 1, 10, new Dilation(0.18f, -0.19f, -0.22f)),
            ModelTransform.of(0f, -13.08f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c117", ModelPartBuilder.create().uv(336, 103).cuboid(-5.0f, -1.0f, -1.0f, 10, 2, 2, new Dilation(0.1f, -0.13f, -0.05f)),
            ModelTransform.of(0f, -13.22f, -4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c118", ModelPartBuilder.create().uv(360, 103).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2, new Dilation(-0.04f, -0.16f, 0.02f)),
            ModelTransform.of(-4.74f, -13.3f, -4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c119", ModelPartBuilder.create().uv(360, 103).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2, new Dilation(-0.04f, -0.16f, 0.02f)),
            ModelTransform.of(4.74f, -13.3f, -4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c120", ModelPartBuilder.create().uv(336, 103).cuboid(-5.0f, -1.0f, -1.0f, 10, 2, 2, new Dilation(0.1f, -0.13f, -0.05f)),
            ModelTransform.of(0f, -13.22f, 4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c121", ModelPartBuilder.create().uv(360, 103).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2, new Dilation(-0.04f, -0.16f, 0.02f)),
            ModelTransform.of(-4.74f, -13.3f, 4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c122", ModelPartBuilder.create().uv(360, 103).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2, new Dilation(-0.04f, -0.16f, 0.02f)),
            ModelTransform.of(4.74f, -13.3f, 4.7f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c123", ModelPartBuilder.create().uv(366, 103).cuboid(-5.0f, -0.5f, -1.5f, 10, 1, 3, new Dilation(0.17f, 0.07f, 0.16f)),
            ModelTransform.of(-10.93f, -11.09f, 0f, 0.0f, 0.0f, -0.009599f));
        saddle.addChild("c124", ModelPartBuilder.create().uv(366, 103).cuboid(-5.0f, -0.5f, -1.5f, 10, 1, 3, new Dilation(0.17f, 0.07f, 0.16f)),
            ModelTransform.of(10.93f, -11.09f, 0f, 0.0f, 0.0f, 0.009599f));
        saddle.addChild("c125", ModelPartBuilder.create().uv(164, 103).cuboid(-0.5f, -3.5f, -1.5f, 1, 7, 3, new Dilation(0.08f, -0.13f, 0.15f)),
            ModelTransform.of(-15.86f, -7.75f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c126", ModelPartBuilder.create().uv(164, 103).cuboid(-0.5f, -3.5f, -1.5f, 1, 7, 3, new Dilation(0.08f, -0.13f, 0.15f)),
            ModelTransform.of(15.86f, -7.75f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c127", ModelPartBuilder.create().uv(270, 103).cuboid(-0.5f, -2.0f, -2.0f, 1, 4, 4, new Dilation(-0.05f, 0.03f, 0.24f)),
            ModelTransform.of(-16.5f, -6.84f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c128", ModelPartBuilder.create().uv(270, 103).cuboid(-0.5f, -2.0f, -2.0f, 1, 4, 4, new Dilation(-0.05f, 0.03f, 0.24f)),
            ModelTransform.of(16.5f, -6.84f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c129", ModelPartBuilder.create().uv(392, 103).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2, new Dilation(-0.35f, 0.1f, 0.2f)),
            ModelTransform.of(-17.02f, -6.84f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c130", ModelPartBuilder.create().uv(392, 103).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2, new Dilation(-0.35f, 0.1f, 0.2f)),
            ModelTransform.of(17.02f, -6.84f, 0f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c131", ModelPartBuilder.create().uv(398, 103).cuboid(-0.5f, -0.5f, -1.0f, 1, 1, 2, new Dilation(-0.29f, -0.07f, 0.19f)),
            ModelTransform.of(-17.18f, -6.84f, -0.8f, 0.0f, 0.0f, 0.0f));
        saddle.addChild("c132", ModelPartBuilder.create().uv(398, 103).cuboid(-0.5f, -0.5f, -1.0f, 1, 1, 2, new Dilation(-0.29f, -0.07f, 0.19f)),
            ModelTransform.of(17.18f, -6.84f, -0.8f, 0.0f, 0.0f, 0.0f));
        armor.addChild("c133", ModelPartBuilder.create().uv(328, 61).cuboid(-5.5f, -1.5f, -8.5f, 11, 3, 17, new Dilation(-0.1869f, -0.22f, 0.0f)),
            ModelTransform.of(-10.9434f, -10.51f, 2.54f, 0.0f, 0.0f, -0.113446f));
        armor.addChild("c134", ModelPartBuilder.create().uv(328, 61).cuboid(-5.5f, -1.5f, -8.5f, 11, 3, 17, new Dilation(-0.1869f, -0.22f, 0.0f)),
            ModelTransform.of(10.9434f, -10.51f, 2.54f, 0.0f, 0.0f, 0.113446f));
        armor.addChild("c135", ModelPartBuilder.create().uv(0, 85).cuboid(-1.5f, -5.5f, -3.5f, 3, 11, 7, new Dilation(-0.2f, -0.05f, -0.16f)),
            ModelTransform.of(-16.12f, -5.4f, -4.6f, 0.15708f, 0.0f, 0.10472f));
        armor.addChild("c136", ModelPartBuilder.create().uv(0, 85).cuboid(-1.5f, -5.5f, -3.5f, 3, 11, 7, new Dilation(-0.2f, -0.05f, -0.16f)),
            ModelTransform.of(16.12f, -5.4f, -4.6f, 0.15708f, 0.0f, -0.10472f));
        armor.addChild("c137", ModelPartBuilder.create().uv(56, 85).cuboid(-1.5f, -5.0f, -3.5f, 3, 10, 7, new Dilation(-0.2f, -0.05f, -0.16f)),
            ModelTransform.of(-16.252f, -4.7f, 1.58f, 0.15708f, 0.0f, 0.10472f));
        armor.addChild("c138", ModelPartBuilder.create().uv(56, 85).cuboid(-1.5f, -5.0f, -3.5f, 3, 10, 7, new Dilation(-0.2f, -0.05f, -0.16f)),
            ModelTransform.of(16.252f, -4.7f, 1.58f, 0.15708f, 0.0f, -0.10472f));
        armor.addChild("c139", ModelPartBuilder.create().uv(304, 85).cuboid(-1.5f, -4.5f, -3.5f, 3, 9, 7, new Dilation(-0.2f, -0.05f, -0.16f)),
            ModelTransform.of(-16.384f, -4.0f, 7.76f, 0.15708f, 0.0f, 0.10472f));
        armor.addChild("c140", ModelPartBuilder.create().uv(304, 85).cuboid(-1.5f, -4.5f, -3.5f, 3, 9, 7, new Dilation(-0.2f, -0.05f, -0.16f)),
            ModelTransform.of(16.384f, -4.0f, 7.76f, 0.15708f, 0.0f, -0.10472f));
        armor.addChild("c141", ModelPartBuilder.create().uv(20, 85).cuboid(-0.5f, -0.5f, -8.5f, 1, 1, 17, new Dilation(-0.03f, 0.17f, 0.23f)),
            ModelTransform.of(-17.6f, -4.1f, 2.24f, -0.10472f, 0.0f, 0.0f));
        armor.addChild("c142", ModelPartBuilder.create().uv(20, 85).cuboid(-0.5f, -0.5f, -8.5f, 1, 1, 17, new Dilation(-0.03f, 0.17f, 0.23f)),
            ModelTransform.of(17.6f, -4.1f, 2.24f, -0.10472f, 0.0f, 0.0f));
        return TexturedModelData.of(data, 512, 512).createModel();
    }
}
