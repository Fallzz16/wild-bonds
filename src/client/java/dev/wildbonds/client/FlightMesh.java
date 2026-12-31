package dev.wildbonds.client;

import net.minecraft.client.model.*;
import org.joml.Vector3f;

/** Geometria e UV geradas por scripts/flight_materials.py. */
final class FlightMesh {
    private FlightMesh() {}

    static FlightSculpture bat() {
        var data = new ModelData();
        var root = data.getRoot();
        var trunk = root.addChild("trunk", ModelPartBuilder.create(), ModelTransform.NONE);
        var head = root.addChild("head", ModelPartBuilder.create(), ModelTransform.NONE);
        var jaw = root.addChild("jaw", ModelPartBuilder.create(), ModelTransform.NONE);
        var sensorR = root.addChild("sensorR", ModelPartBuilder.create(), ModelTransform.NONE);
        var sensorL = root.addChild("sensorL", ModelPartBuilder.create(), ModelTransform.NONE);
        var eyes = root.addChild("eyes", ModelPartBuilder.create(), ModelTransform.NONE);
        var pupils = root.addChild("pupils", ModelPartBuilder.create(), ModelTransform.NONE);
        var wing = root.addChild("wing", ModelPartBuilder.create(), ModelTransform.NONE);
        var tip = root.addChild("tip", ModelPartBuilder.create(), ModelTransform.NONE);
        var tail = root.addChild("tail", ModelPartBuilder.create(), ModelTransform.NONE);
        var feet = root.addChild("feet", ModelPartBuilder.create(), ModelTransform.NONE);
        var toes = root.addChild("toes", ModelPartBuilder.create(), ModelTransform.NONE);
        var tack = root.addChild("tack", ModelPartBuilder.create(), ModelTransform.NONE);
        trunk.addChild("box0", ModelPartBuilder.create().uv(0, 0).cuboid(-7.5f, -6.5f, -10.5f, 15, 13, 21),
            ModelTransform.of(0f, -12f, 0f, -0.15708f, -0.0f, -0.0f));
        trunk.addChild("box1", ModelPartBuilder.create().uv(178, 0).cuboid(-5.5f, -3.0f, -9.0f, 11, 6, 18),
            ModelTransform.of(0f, -9.67f, -0.49f, -0.191986f, -0.0f, -0.0f));
        trunk.addChild("box2", ModelPartBuilder.create().uv(334, 0).cuboid(-8.0f, -7.0f, -4.0f, 16, 14, 8),
            ModelTransform.of(0f, -13.08f, -6.36f, 0.191986f, -0.0f, -0.0f));
        trunk.addChild("box3", ModelPartBuilder.create().uv(62, 55).cuboid(-5.0f, -5.0f, -2.0f, 10, 10, 4),
            ModelTransform.of(0f, -11.63f, -8.25f, -0.296706f, -0.0f, -0.0f));
        trunk.addChild("box4", ModelPartBuilder.create().uv(128, 34).cuboid(-2.5f, -5.5f, -4.0f, 5, 11, 8),
            ModelTransform.of(-4.4f, -13.31f, -5.35f, 0.331613f, 0.226893f, 0.191986f));
        trunk.addChild("box5", ModelPartBuilder.create().uv(128, 34).cuboid(-2.5f, -5.5f, -4.0f, 5, 11, 8),
            ModelTransform.of(4.4f, -13.31f, -5.35f, 0.331613f, -0.226893f, -0.191986f));
        trunk.addChild("box6", ModelPartBuilder.create().uv(452, 55).cuboid(-1.5f, -4.0f, -1.5f, 3, 8, 3),
            ModelTransform.of(-4.03f, -11.76f, -7.84f, 0.436332f, 0.10472f, 0.331613f));
        trunk.addChild("box7", ModelPartBuilder.create().uv(452, 55).cuboid(-1.5f, -4.0f, -1.5f, 3, 8, 3),
            ModelTransform.of(4.03f, -11.76f, -7.84f, 0.436332f, -0.10472f, -0.331613f));
        trunk.addChild("box8", ModelPartBuilder.create().uv(46, 70).cuboid(-1.5f, -3.5f, -1.5f, 3, 7, 3),
            ModelTransform.of(-4.51f, -12.55f, -6.51f, 0.436332f, 0.10472f, 0.331613f));
        trunk.addChild("box9", ModelPartBuilder.create().uv(46, 70).cuboid(-1.5f, -3.5f, -1.5f, 3, 7, 3),
            ModelTransform.of(4.51f, -12.55f, -6.51f, 0.436332f, -0.10472f, -0.331613f));
        trunk.addChild("box10", ModelPartBuilder.create().uv(58, 70).cuboid(-1.5f, -3.5f, -1.5f, 3, 7, 3),
            ModelTransform.of(-4.99f, -13.34f, -5.18f, 0.436332f, 0.10472f, 0.331613f));
        trunk.addChild("box11", ModelPartBuilder.create().uv(58, 70).cuboid(-1.5f, -3.5f, -1.5f, 3, 7, 3),
            ModelTransform.of(4.99f, -13.34f, -5.18f, 0.436332f, -0.10472f, -0.331613f));
        head.addChild("box12", ModelPartBuilder.create().uv(428, 0).cuboid(-6.0f, -5.5f, -5.0f, 12, 11, 10),
            ModelTransform.of(0f, -1.04f, -1.82f, 0.0f, -0.0f, -0.0f));
        head.addChild("box13", ModelPartBuilder.create().uv(312, 55).cuboid(-5.0f, -1.5f, -4.5f, 10, 3, 9),
            ModelTransform.of(0f, -3.73f, -1.31f, -0.139626f, -0.0f, -0.0f));
        head.addChild("box14", ModelPartBuilder.create().uv(70, 70).cuboid(-3.5f, -2.5f, -2.5f, 7, 5, 5),
            ModelTransform.of(0f, -0.54f, -5.75f, 0.15708f, -0.0f, -0.0f));
        head.addChild("box15", ModelPartBuilder.create().uv(202, 70).cuboid(-3.0f, -1.5f, -2.5f, 6, 3, 5),
            ModelTransform.of(0f, 0.47f, -7.05f, 0.0f, -0.0f, -0.0f));
        head.addChild("box16", ModelPartBuilder.create().uv(318, 70).cuboid(-3.0f, -1.5f, -1.0f, 6, 3, 2),
            ModelTransform.of(0f, -0.04f, -8.6f, -0.139626f, -0.0f, -0.0f));
        head.addChild("box17", ModelPartBuilder.create().uv(6, 81).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(-0.95f, -0.22f, -9.239f, 0.0f, -0.0f, -0.0f));
        head.addChild("box18", ModelPartBuilder.create().uv(6, 81).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(0.95f, -0.22f, -9.239f, 0.0f, -0.0f, -0.0f));
        jaw.addChild("box19", ModelPartBuilder.create().uv(124, 70).cuboid(-2.5f, -1.0f, -3.5f, 5, 2, 7),
            ModelTransform.of(0f, 1.61f, -6.35f, -0.139626f, -0.0f, -0.0f));
        head.addChild("box20", ModelPartBuilder.create().uv(426, 70).cuboid(-0.5f, -1.5f, -0.5f, 1, 3, 1),
            ModelTransform.of(-1.69f, 1.67f, -8.16f, 0.139626f, -0.0f, -0.10472f));
        head.addChild("box21", ModelPartBuilder.create().uv(426, 70).cuboid(-0.5f, -1.5f, -0.5f, 1, 3, 1),
            ModelTransform.of(1.69f, 1.67f, -8.16f, 0.139626f, -0.0f, 0.10472f));
        head.addChild("box22", ModelPartBuilder.create().uv(10, 81).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(-1.57f, 2.72f, -7.99f, 0.279253f, -0.0f, -0.15708f));
        head.addChild("box23", ModelPartBuilder.create().uv(10, 81).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(1.57f, 2.72f, -7.99f, 0.279253f, -0.0f, 0.15708f));
        head.addChild("box24", ModelPartBuilder.create().uv(350, 55).cuboid(-1.5f, -2.5f, -3.5f, 3, 5, 7),
            ModelTransform.of(-3.7f, -0.05f, -2.96f, 0.244346f, -0.15708f, 0.279253f));
        head.addChild("box25", ModelPartBuilder.create().uv(350, 55).cuboid(-1.5f, -2.5f, -3.5f, 3, 5, 7),
            ModelTransform.of(3.7f, -0.05f, -2.96f, 0.244346f, 0.15708f, -0.279253f));
        head.addChild("box26", ModelPartBuilder.create().uv(334, 70).cuboid(-2.0f, -2.0f, -0.5f, 4, 4, 1),
            ModelTransform.of(-2.83f, -1.3f, -5.086f, 0.0f, -0.0f, -0.0f));
        head.addChild("box27", ModelPartBuilder.create().uv(334, 70).cuboid(-2.0f, -2.0f, -0.5f, 4, 4, 1),
            ModelTransform.of(2.83f, -1.3f, -5.086f, 0.0f, -0.0f, -0.0f));
        head.addChild("box28", ModelPartBuilder.create().uv(466, 70).cuboid(-2.0f, -0.5f, -1.0f, 4, 1, 2),
            ModelTransform.of(-2.89f, -2.73f, -5.23f, -0.05236f, -0.139626f, 0.244346f));
        head.addChild("box29", ModelPartBuilder.create().uv(466, 70).cuboid(-2.0f, -0.5f, -1.0f, 4, 1, 2),
            ModelTransform.of(2.89f, -2.73f, -5.23f, -0.05236f, 0.139626f, -0.244346f));
        head.addChild("box30", ModelPartBuilder.create().uv(14, 81).cuboid(-1.0f, -0.5f, -0.5f, 2, 1, 1),
            ModelTransform.of(-2.45f, -3.14f, -5.67f, 0.0f, -0.0f, 0.244346f));
        head.addChild("box31", ModelPartBuilder.create().uv(14, 81).cuboid(-1.0f, -0.5f, -0.5f, 2, 1, 1),
            ModelTransform.of(2.45f, -3.14f, -5.67f, 0.0f, -0.0f, -0.244346f));
        sensorR.addChild("box32", ModelPartBuilder.create().uv(370, 55).cuboid(-2.5f, -4.5f, -1.5f, 5, 9, 3),
            ModelTransform.of(-3.43f, -5.85f, -0.29f, 0.10472f, 0.15708f, -0.314159f));
        sensorL.addChild("box33", ModelPartBuilder.create().uv(370, 55).cuboid(-2.5f, -4.5f, -1.5f, 5, 9, 3),
            ModelTransform.of(3.43f, -5.85f, -0.29f, 0.10472f, -0.15708f, 0.314159f));
        sensorR.addChild("box34", ModelPartBuilder.create().uv(94, 70).cuboid(-2.0f, -3.5f, -1.5f, 4, 7, 3),
            ModelTransform.of(-4.63f, -9.14f, 0.04f, 0.10472f, 0.15708f, -0.244346f));
        sensorL.addChild("box35", ModelPartBuilder.create().uv(94, 70).cuboid(-2.0f, -3.5f, -1.5f, 4, 7, 3),
            ModelTransform.of(4.63f, -9.14f, 0.04f, 0.10472f, -0.15708f, 0.244346f));
        sensorR.addChild("box36", ModelPartBuilder.create().uv(344, 70).cuboid(-1.0f, -1.5f, -1.0f, 2, 3, 2),
            ModelTransform.of(-5.05f, -11.54f, 0.36f, 0.10472f, 0.15708f, -0.20944f));
        sensorL.addChild("box37", ModelPartBuilder.create().uv(344, 70).cuboid(-1.0f, -1.5f, -1.0f, 2, 3, 2),
            ModelTransform.of(5.05f, -11.54f, 0.36f, 0.10472f, -0.15708f, 0.20944f));
        sensorR.addChild("box38", ModelPartBuilder.create().uv(224, 70).cuboid(-1.5f, -3.5f, -0.5f, 3, 7, 1),
            ModelTransform.of(-3.57f, -6.6f, -1.39f, 0.10472f, 0.15708f, -0.314159f));
        sensorL.addChild("box39", ModelPartBuilder.create().uv(224, 70).cuboid(-1.5f, -3.5f, -0.5f, 3, 7, 1),
            ModelTransform.of(3.57f, -6.6f, -1.39f, 0.10472f, -0.15708f, 0.314159f));
        sensorR.addChild("box40", ModelPartBuilder.create().uv(352, 70).cuboid(-1.0f, -2.0f, -0.5f, 2, 4, 1),
            ModelTransform.of(-4.57f, -9.13f, -1.02f, 0.10472f, 0.15708f, -0.244346f));
        sensorL.addChild("box41", ModelPartBuilder.create().uv(352, 70).cuboid(-1.0f, -2.0f, -0.5f, 2, 4, 1),
            ModelTransform.of(4.57f, -9.13f, -1.02f, 0.10472f, -0.15708f, 0.244346f));
        eyes.addChild("box42", ModelPartBuilder.create().uv(430, 70).cuboid(-1.5f, -1.5f, -0.5f, 3, 3, 1),
            ModelTransform.of(-2.86f, -1.22f, -5.52f, 0.0f, -0.0f, -0.0f));
        eyes.addChild("box43", ModelPartBuilder.create().uv(430, 70).cuboid(-1.5f, -1.5f, -0.5f, 3, 3, 1),
            ModelTransform.of(2.86f, -1.22f, -5.52f, 0.0f, -0.0f, -0.0f));
        pupils.addChild("box44", ModelPartBuilder.create().uv(478, 70).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(-2.86f, -1.22f, -5.635f, 0.0f, -0.0f, -0.0f));
        pupils.addChild("box45", ModelPartBuilder.create().uv(478, 70).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(2.86f, -1.22f, -5.635f, 0.0f, -0.0f, -0.0f));
        pupils.addChild("box46", ModelPartBuilder.create().uv(20, 81).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(-3.08f, -1.56f, -5.715f, 0.0f, -0.0f, -0.0f));
        pupils.addChild("box47", ModelPartBuilder.create().uv(20, 81).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(2.64f, -1.56f, -5.715f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box48", ModelPartBuilder.create().uv(0, 34).cuboid(-1.0f, -0.5f, -10.0f, 2, 1, 20),
            ModelTransform.of(0.44f, 0f, 4.525f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box49", ModelPartBuilder.create().uv(154, 34).cuboid(-1.0f, -0.5f, -9.0f, 2, 1, 18),
            ModelTransform.of(1.44f, 0f, 4.279099f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box50", ModelPartBuilder.create().uv(310, 34).cuboid(-1.0f, -0.5f, -8.0f, 2, 1, 16),
            ModelTransform.of(2.44f, 0f, 4.109182f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box51", ModelPartBuilder.create().uv(380, 34).cuboid(-1.0f, -0.5f, -7.5f, 2, 1, 15),
            ModelTransform.of(3.44f, 0f, 4.078638f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box52", ModelPartBuilder.create().uv(380, 34).cuboid(-1.0f, -0.5f, -7.5f, 2, 1, 15),
            ModelTransform.of(4.44f, 0f, 4.227753f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box53", ModelPartBuilder.create().uv(380, 34).cuboid(-1.0f, -0.5f, -7.5f, 2, 1, 15),
            ModelTransform.of(5.44f, 0f, 4.567033f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box54", ModelPartBuilder.create().uv(380, 34).cuboid(-1.0f, -0.5f, -7.5f, 2, 1, 15),
            ModelTransform.of(6.44f, 0f, 5.075465f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box55", ModelPartBuilder.create().uv(310, 34).cuboid(-1.0f, -0.5f, -8.0f, 2, 1, 16),
            ModelTransform.of(7.44f, 0f, 5.723994f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box56", ModelPartBuilder.create().uv(154, 34).cuboid(-1.0f, -0.5f, -9.0f, 2, 1, 18),
            ModelTransform.of(8.44f, 0f, 5.963661f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box57", ModelPartBuilder.create().uv(382, 0).cuboid(-1.0f, -0.5f, -10.5f, 2, 1, 21),
            ModelTransform.of(9.44f, 0f, 6.177028f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box58", ModelPartBuilder.create().uv(236, 0).cuboid(-1.0f, -0.5f, -11.5f, 2, 1, 23),
            ModelTransform.of(10.44f, 0f, 6.291019f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box59", ModelPartBuilder.create().uv(126, 0).cuboid(-1.0f, -0.5f, -12.0f, 2, 1, 24),
            ModelTransform.of(11.44f, 0f, 6.249028f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box60", ModelPartBuilder.create().uv(72, 0).cuboid(-1.0f, -0.5f, -12.5f, 2, 1, 25),
            ModelTransform.of(12.44f, 0f, 6.020305f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box61", ModelPartBuilder.create().uv(72, 0).cuboid(-1.0f, -0.5f, -12.5f, 2, 1, 25),
            ModelTransform.of(13.44f, 0f, 5.605054f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box62", ModelPartBuilder.create().uv(72, 0).cuboid(-1.0f, -0.5f, -12.5f, 2, 1, 25),
            ModelTransform.of(14.44f, 0f, 5.034395f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box63", ModelPartBuilder.create().uv(194, 34).cuboid(-1.5f, -0.5f, -9.0f, 3, 1, 18),
            ModelTransform.of(14.74f, -0.04f, 2.75f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box64", ModelPartBuilder.create().uv(274, 34).cuboid(-0.5f, -0.5f, -8.5f, 1, 1, 17),
            ModelTransform.of(8.29f, -0.26f, 6.375f, -0.0f, -2.890415f, -0.0f));
        wing.addChild("box65", ModelPartBuilder.create().uv(414, 34).cuboid(-0.5f, -0.5f, -7.5f, 1, 1, 15),
            ModelTransform.of(2.865f, -0.265f, 3.84f, 0.003015f, -2.966862f, -0.0f));
        wing.addChild("box66", ModelPartBuilder.create().uv(90, 55).cuboid(-1.5f, -1.5f, -5.5f, 3, 3, 11),
            ModelTransform.of(3.47f, -0.34f, -0.33f, 0.024572f, -1.896001f, -0.0f));
        wing.addChild("box67", ModelPartBuilder.create().uv(446, 34).cuboid(-1.0f, -1.0f, -7.0f, 2, 2, 14),
            ModelTransform.of(10.83f, -0.83f, -1.235f, -0.121887f, -1.110993f, -0.0f));
        tip.addChild("box68", ModelPartBuilder.create().uv(346, 34).cuboid(-1.0f, -1.0f, -7.5f, 2, 2, 15),
            ModelTransform.of(4.805f, 0.165f, -0.58f, 0.034079f, -1.45067f, -0.0f));
        tip.addChild("box69", ModelPartBuilder.create().uv(44, 34).cuboid(-0.5f, -0.5f, -10.0f, 1, 1, 20),
            ModelTransform.of(15.295f, 0.795f, 1.865f, 0.067465f, -2.049723f, -0.0f));
        wing.addChild("box70", ModelPartBuilder.create().uv(464, 55).cuboid(-4.0f, -2.5f, -3.0f, 8, 5, 6),
            ModelTransform.of(1.87f, -0.14f, -0.31f, 0.0f, -0.296706f, 0.10472f));
        wing.addChild("box71", ModelPartBuilder.create().uv(282, 70).cuboid(-2.0f, -1.5f, -1.5f, 4, 3, 3),
            ModelTransform.of(6.72f, -0.13f, 0.87f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box72", ModelPartBuilder.create().uv(250, 70).cuboid(-2.0f, -1.5f, -2.0f, 4, 3, 4),
            ModelTransform.of(0f, -0.09f, -0.28f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box73", ModelPartBuilder.create().uv(358, 70).cuboid(-0.5f, -1.0f, -1.5f, 1, 2, 3),
            ModelTransform.of(0.25f, -0.56f, -2.05f, -0.401426f, -0.0f, -0.0f));
        tip.addChild("box74", ModelPartBuilder.create().uv(482, 70).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(0.25f, -0.51f, -3.15f, 0.418879f, -0.0f, -0.0f));
        tip.addChild("box75", ModelPartBuilder.create().uv(126, 0).cuboid(-1.0f, -0.5f, -12.0f, 2, 1, 24),
            ModelTransform.of(0.49f, 1.36f, 7.596568f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box76", ModelPartBuilder.create().uv(286, 0).cuboid(-1.0f, -0.5f, -11.0f, 2, 1, 22),
            ModelTransform.of(1.49f, 1.378f, 6.828248f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box77", ModelPartBuilder.create().uv(0, 34).cuboid(-1.0f, -0.5f, -10.0f, 2, 1, 20),
            ModelTransform.of(2.49f, 1.396f, 6.214479f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box78", ModelPartBuilder.create().uv(0, 34).cuboid(-1.0f, -0.5f, -10.0f, 2, 1, 20),
            ModelTransform.of(3.49f, 1.414f, 5.82092f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box79", ModelPartBuilder.create().uv(86, 34).cuboid(-1.0f, -0.5f, -9.5f, 2, 1, 19),
            ModelTransform.of(4.49f, 1.432f, 5.664672f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box80", ModelPartBuilder.create().uv(0, 34).cuboid(-1.0f, -0.5f, -10.0f, 2, 1, 20),
            ModelTransform.of(5.49f, 1.45f, 5.710511f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box81", ModelPartBuilder.create().uv(382, 0).cuboid(-1.0f, -0.5f, -10.5f, 2, 1, 21),
            ModelTransform.of(6.49f, 1.468f, 5.878651f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box82", ModelPartBuilder.create().uv(86, 34).cuboid(-1.0f, -0.5f, -9.5f, 2, 1, 19),
            ModelTransform.of(7.49f, 1.486f, 5.203982f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box83", ModelPartBuilder.create().uv(154, 34).cuboid(-1.0f, -0.5f, -9.0f, 2, 1, 18),
            ModelTransform.of(8.49f, 1.504f, 4.48293f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box84", ModelPartBuilder.create().uv(310, 34).cuboid(-1.0f, -0.5f, -8.0f, 2, 1, 16),
            ModelTransform.of(9.49f, 1.522f, 3.945825f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box85", ModelPartBuilder.create().uv(380, 34).cuboid(-1.0f, -0.5f, -7.5f, 2, 1, 15),
            ModelTransform.of(10.49f, 1.54f, 3.803613f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box86", ModelPartBuilder.create().uv(0, 55).cuboid(-1.0f, -0.5f, -7.0f, 2, 1, 14),
            ModelTransform.of(11.49f, 1.558f, 4.060356f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box87", ModelPartBuilder.create().uv(0, 55).cuboid(-1.0f, -0.5f, -7.0f, 2, 1, 14),
            ModelTransform.of(12.49f, 1.576f, 4.493939f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box88", ModelPartBuilder.create().uv(118, 55).cuboid(-1.0f, -0.5f, -6.5f, 2, 1, 13),
            ModelTransform.of(13.49f, 1.594f, 4.772636f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box89", ModelPartBuilder.create().uv(0, 70).cuboid(-1.0f, -0.5f, -5.0f, 2, 1, 10),
            ModelTransform.of(14.49f, 1.612f, 4.310907f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box90", ModelPartBuilder.create().uv(148, 70).cuboid(-1.0f, -0.5f, -4.0f, 2, 1, 8),
            ModelTransform.of(15.49f, 1.63f, 3.980695f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box91", ModelPartBuilder.create().uv(266, 70).cuboid(-1.0f, -0.5f, -3.0f, 2, 1, 6),
            ModelTransform.of(16.49f, 1.648f, 3.858118f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box92", ModelPartBuilder.create().uv(296, 70).cuboid(-1.0f, -0.5f, -2.5f, 2, 1, 5),
            ModelTransform.of(17.49f, 1.666f, 3.973513f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box93", ModelPartBuilder.create().uv(366, 70).cuboid(-1.0f, -0.5f, -2.0f, 2, 1, 4),
            ModelTransform.of(18.49f, 1.684f, 4.304742f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box94", ModelPartBuilder.create().uv(366, 70).cuboid(-1.0f, -0.5f, -2.0f, 2, 1, 4),
            ModelTransform.of(19.49f, 1.702f, 4.782077f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box95", ModelPartBuilder.create().uv(486, 70).cuboid(-1.0f, -0.5f, -1.0f, 2, 1, 2),
            ModelTransform.of(20.49f, 1.72f, 4.691128f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box96", ModelPartBuilder.create().uv(386, 55).cuboid(-0.5f, -0.5f, -5.5f, 1, 1, 11),
            ModelTransform.of(0.305f, 0.765f, 3.397f, 0.057111f, -3.052048f, -0.0f));
        tip.addChild("box97", ModelPartBuilder.create().uv(32, 55).cuboid(-0.5f, -0.5f, -7.0f, 1, 1, 14),
            ModelTransform.of(0.805f, 1.17f, 11.297f, 0.046558f, -3.098315f, -0.0f));
        tip.addChild("box98", ModelPartBuilder.create().uv(24, 81).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(0.61f, 0.96f, 6.794f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box99", ModelPartBuilder.create().uv(386, 55).cuboid(-0.5f, -0.5f, -5.5f, 1, 1, 11),
            ModelTransform.of(2.02825f, 0.765f, 2.752f, 0.056978f, -2.506457f, -0.0f));
        tip.addChild("box100", ModelPartBuilder.create().uv(212, 55).cuboid(-0.5f, -0.5f, -6.0f, 1, 1, 12),
            ModelTransform.of(5.35325f, 1.17f, 9.152f, 0.054188f, -2.800054f, -0.0f));
        tip.addChild("box101", ModelPartBuilder.create().uv(24, 81).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(4.0565f, 0.96f, 5.504f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box102", ModelPartBuilder.create().uv(32, 55).cuboid(-0.5f, -0.5f, -7.0f, 1, 1, 14),
            ModelTransform.of(4.03515f, 0.765f, 2.021f, 0.043182f, -2.035123f, -0.0f));
        tip.addChild("box103", ModelPartBuilder.create().uv(386, 55).cuboid(-0.5f, -0.5f, -5.5f, 1, 1, 11),
            ModelTransform.of(10.65015f, 1.17f, 6.721f, 0.056403f, -2.375046f, -0.0f));
        tip.addChild("box104", ModelPartBuilder.create().uv(24, 81).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(8.0703f, 0.96f, 4.042f, 0.0f, -0.0f, -0.0f));
        tip.addChild("box105", ModelPartBuilder.create().uv(236, 34).cuboid(-0.5f, -0.5f, -9.0f, 1, 1, 18),
            ModelTransform.of(5.9048f, 0.765f, 1.35665f, 0.032174f, -1.796631f, -0.0f));
        tip.addChild("box106", ModelPartBuilder.create().uv(148, 55).cuboid(-0.5f, -0.5f, -6.5f, 1, 1, 13),
            ModelTransform.of(15.5848f, 1.17f, 4.51165f, 0.050177f, -2.015353f, -0.0f));
        tip.addChild("box107", ModelPartBuilder.create().uv(24, 81).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(11.8096f, 0.96f, 2.7133f, 0.0f, -0.0f, -0.0f));
        tail.addChild("box108", ModelPartBuilder.create().uv(176, 55).cuboid(-5.0f, -3.0f, -4.0f, 10, 6, 8),
            ModelTransform.of(0f, -0.22f, 2f, -0.20944f, -0.0f, -0.0f));
        tail.addChild("box109", ModelPartBuilder.create().uv(232, 70).cuboid(-2.0f, -1.5f, -2.5f, 4, 3, 5),
            ModelTransform.of(0f, 0.61f, 5f, -0.191986f, -0.0f, -0.0f));
        feet.addChild("box110", ModelPartBuilder.create().uv(238, 55).cuboid(-2.0f, -3.5f, -3.0f, 4, 7, 6),
            ModelTransform.of(0f, 1.09f, 0f, 0.383972f, -0.0f, -0.0f));
        feet.addChild("box111", ModelPartBuilder.create().uv(108, 70).cuboid(-1.0f, -3.5f, -1.5f, 2, 7, 3),
            ModelTransform.of(0.24f, 4.43f, 0.49f, -0.331613f, -0.0f, -0.0f));
        feet.addChild("box112", ModelPartBuilder.create().uv(378, 70).cuboid(-1.5f, -1.0f, -1.5f, 3, 2, 3),
            ModelTransform.of(0.24f, 6.32f, -0.13f, 0.0f, -0.0f, -0.0f));
        toes.addChild("box113", ModelPartBuilder.create().uv(390, 70).cuboid(-0.5f, -0.5f, -2.0f, 1, 1, 4),
            ModelTransform.of(-0.67f, 6.59f, -1.16f, 0.10472f, 0.279253f, -0.0f));
        toes.addChild("box114", ModelPartBuilder.create().uv(494, 70).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(-0.99f, 7.03f, -2.27f, -0.383972f, 0.20944f, -0.0f));
        toes.addChild("box115", ModelPartBuilder.create().uv(390, 70).cuboid(-0.5f, -0.5f, -2.0f, 1, 1, 4),
            ModelTransform.of(0.24f, 6.59f, -1.46f, 0.10472f, -0.0f, -0.0f));
        toes.addChild("box116", ModelPartBuilder.create().uv(494, 70).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(0.24f, 7.03f, -2.61f, -0.383972f, -0.0f, -0.0f));
        toes.addChild("box117", ModelPartBuilder.create().uv(390, 70).cuboid(-0.5f, -0.5f, -2.0f, 1, 1, 4),
            ModelTransform.of(1.15f, 6.59f, -1.16f, 0.10472f, -0.279253f, -0.0f));
        toes.addChild("box118", ModelPartBuilder.create().uv(494, 70).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(1.47f, 7.03f, -2.27f, -0.383972f, -0.20944f, -0.0f));
        feet.addChild("box119", ModelPartBuilder.create().uv(494, 70).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(0.24f, 6.68f, 0.97f, 0.506145f, -0.0f, -0.0f));
        tack.addChild("box120", ModelPartBuilder.create().uv(258, 55).cuboid(-8.0f, -1.0f, -5.5f, 16, 2, 11),
            ModelTransform.of(0f, -16.56f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box121", ModelPartBuilder.create().uv(410, 55).cuboid(-5.5f, -1.0f, -5.0f, 11, 2, 10),
            ModelTransform.of(0f, -17.1f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box122", ModelPartBuilder.create().uv(168, 70).cuboid(-4.5f, -0.5f, -4.0f, 9, 1, 8),
            ModelTransform.of(0f, -17.57f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box123", ModelPartBuilder.create().uv(400, 70).cuboid(-5.5f, -1.5f, -1.0f, 11, 3, 2),
            ModelTransform.of(0f, -18.07f, 2.88f, -0.244346f, -0.0f, -0.0f));
        tack.addChild("box124", ModelPartBuilder.create().uv(438, 70).cuboid(-4.5f, -1.0f, -1.0f, 9, 2, 2),
            ModelTransform.of(0f, -18.03f, -2.79f, 0.244346f, -0.0f, -0.0f));
        tack.addChild("box125", ModelPartBuilder.create().uv(498, 70).cuboid(-2.0f, -0.5f, -1.0f, 4, 1, 2),
            ModelTransform.of(0f, -18.64f, -2.93f, 0.244346f, -0.0f, -0.0f));
        tack.addChild("box126", ModelPartBuilder.create().uv(478, 34).cuboid(-0.5f, -3.0f, -5.0f, 1, 6, 10),
            ModelTransform.of(-4.97f, -15.18f, 0f, 0.0f, -0.0f, 0.087266f));
        tack.addChild("box127", ModelPartBuilder.create().uv(24, 70).cuboid(-0.5f, -0.5f, -5.0f, 1, 1, 10),
            ModelTransform.of(-5.42f, -13.45f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box128", ModelPartBuilder.create().uv(118, 70).cuboid(-0.5f, -4.0f, -1.0f, 1, 8, 2),
            ModelTransform.of(-5.51f, -14.34f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box129", ModelPartBuilder.create().uv(310, 70).cuboid(-0.5f, -1.5f, -1.5f, 1, 3, 3),
            ModelTransform.of(-5.82f, -13.74f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box130", ModelPartBuilder.create().uv(0, 81).cuboid(-0.5f, -0.5f, -1.0f, 1, 1, 2),
            ModelTransform.of(-6.0f, -13.74f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box131", ModelPartBuilder.create().uv(460, 70).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2),
            ModelTransform.of(-3.21f, -18.28f, 2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box132", ModelPartBuilder.create().uv(28, 81).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(-5.44f, -16.33f, 2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box133", ModelPartBuilder.create().uv(460, 70).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2),
            ModelTransform.of(-3.21f, -18.28f, -2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box134", ModelPartBuilder.create().uv(28, 81).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(-5.44f, -16.33f, -2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box135", ModelPartBuilder.create().uv(478, 34).cuboid(-0.5f, -3.0f, -5.0f, 1, 6, 10),
            ModelTransform.of(4.97f, -15.18f, 0f, 0.0f, -0.0f, -0.087266f));
        tack.addChild("box136", ModelPartBuilder.create().uv(24, 70).cuboid(-0.5f, -0.5f, -5.0f, 1, 1, 10),
            ModelTransform.of(5.42f, -13.45f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box137", ModelPartBuilder.create().uv(118, 70).cuboid(-0.5f, -4.0f, -1.0f, 1, 8, 2),
            ModelTransform.of(5.51f, -14.34f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box138", ModelPartBuilder.create().uv(310, 70).cuboid(-0.5f, -1.5f, -1.5f, 1, 3, 3),
            ModelTransform.of(5.82f, -13.74f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box139", ModelPartBuilder.create().uv(0, 81).cuboid(-0.5f, -0.5f, -1.0f, 1, 1, 2),
            ModelTransform.of(6.0f, -13.74f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box140", ModelPartBuilder.create().uv(460, 70).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2),
            ModelTransform.of(3.21f, -18.28f, 2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box141", ModelPartBuilder.create().uv(28, 81).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(5.44f, -16.33f, 2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box142", ModelPartBuilder.create().uv(460, 70).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2),
            ModelTransform.of(3.21f, -18.28f, -2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box143", ModelPartBuilder.create().uv(28, 81).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(5.44f, -16.33f, -2.93f, 0.0f, -0.0f, -0.0f));
        var model = TexturedModelData.of(data, 512, 512).createModel();
        scale(model.getChild("trunk").getChild("box0"), 0.656667f, 0.678462f, 0.666667f);
        scale(model.getChild("trunk").getChild("box1"), 0.693636f, 0.67f, 0.666667f);
        scale(model.getChild("trunk").getChild("box2"), 0.685f, 0.666429f, 0.68625f);
        scale(model.getChild("trunk").getChild("box3"), 0.66f, 0.66f, 0.6525f);
        scale(model.getChild("trunk").getChild("box4"), 0.622f, 0.654545f, 0.68125f);
        scale(model.getChild("trunk").getChild("box5"), 0.622f, 0.654545f, 0.68125f);
        scale(model.getChild("trunk").getChild("box6"), 0.653333f, 0.6575f, 0.66f);
        scale(model.getChild("trunk").getChild("box7"), 0.653333f, 0.6575f, 0.66f);
        scale(model.getChild("trunk").getChild("box8"), 0.653333f, 0.687143f, 0.66f);
        scale(model.getChild("trunk").getChild("box9"), 0.653333f, 0.687143f, 0.66f);
        scale(model.getChild("trunk").getChild("box10"), 0.653333f, 0.622857f, 0.66f);
        scale(model.getChild("trunk").getChild("box11"), 0.653333f, 0.622857f, 0.66f);
        scale(model.getChild("head").getChild("box12"), 0.669167f, 0.658182f, 0.675f);
        scale(model.getChild("head").getChild("box13"), 0.687f, 0.703333f, 0.64f);
        scale(model.getChild("head").getChild("box14"), 0.65f, 0.658f, 0.628f);
        scale(model.getChild("head").getChild("box15"), 0.671667f, 0.753333f, 0.702f);
        scale(model.getChild("head").getChild("box16"), 0.63f, 0.56f, 0.625f);
        scale(model.getChild("head").getChild("box17"), 0.68f, 0.42f, 0.12f);
        scale(model.getChild("head").getChild("box18"), 0.68f, 0.42f, 0.12f);
        scale(model.getChild("jaw").getChild("box19"), 0.658f, 0.745f, 0.62f);
        scale(model.getChild("head").getChild("box20"), 0.72f, 0.64f, 0.85f);
        scale(model.getChild("head").getChild("box21"), 0.72f, 0.64f, 0.85f);
        scale(model.getChild("head").getChild("box22"), 0.45f, 0.73f, 0.62f);
        scale(model.getChild("head").getChild("box23"), 0.45f, 0.73f, 0.62f);
        scale(model.getChild("head").getChild("box24"), 0.71f, 0.616f, 0.682857f);
        scale(model.getChild("head").getChild("box25"), 0.71f, 0.616f, 0.682857f);
        scale(model.getChild("head").getChild("box26"), 0.6625f, 0.64f, 0.61f);
        scale(model.getChild("head").getChild("box27"), 0.6625f, 0.64f, 0.61f);
        scale(model.getChild("head").getChild("box28"), 0.715f, 0.88f, 0.505f);
        scale(model.getChild("head").getChild("box29"), 0.715f, 0.88f, 0.505f);
        scale(model.getChild("head").getChild("box30"), 0.675f, 0.47f, 0.36f);
        scale(model.getChild("head").getChild("box31"), 0.675f, 0.47f, 0.36f);
        scale(model.getChild("sensorR").getChild("box32"), 0.648f, 0.663333f, 0.763333f);
        scale(model.getChild("sensorL").getChild("box33"), 0.648f, 0.663333f, 0.763333f);
        scale(model.getChild("sensorR").getChild("box34"), 0.585f, 0.637143f, 0.66f);
        scale(model.getChild("sensorL").getChild("box35"), 0.585f, 0.637143f, 0.66f);
        scale(model.getChild("sensorR").getChild("box36"), 0.755f, 0.563333f, 0.73f);
        scale(model.getChild("sensorL").getChild("box37"), 0.755f, 0.563333f, 0.73f);
        scale(model.getChild("sensorR").getChild("box38"), 0.63f, 0.684286f, 0.47f);
        scale(model.getChild("sensorL").getChild("box39"), 0.63f, 0.684286f, 0.47f);
        scale(model.getChild("sensorR").getChild("box40"), 0.54f, 0.6825f, 0.34f);
        scale(model.getChild("sensorL").getChild("box41"), 0.54f, 0.6825f, 0.34f);
        scale(model.getChild("eyes").getChild("box42"), 0.71f, 0.586667f, 0.17f);
        scale(model.getChild("eyes").getChild("box43"), 0.71f, 0.586667f, 0.17f);
        scale(model.getChild("pupils").getChild("box44"), 0.84f, 0.7392f, 0.12f);
        scale(model.getChild("pupils").getChild("box45"), 0.84f, 0.7392f, 0.12f);
        scale(model.getChild("pupils").getChild("box46"), 0.485f, 0.36f, 0.1f);
        scale(model.getChild("pupils").getChild("box47"), 0.485f, 0.36f, 0.1f);
        scale(model.getChild("wing").getChild("box48"), 0.5045f, 0.48f, 0.6565f);
        scale(model.getChild("wing").getChild("box49"), 0.5045f, 0.5545f, 0.664344f);
        scale(model.getChild("wing").getChild("box50"), 0.5045f, 0.629f, 0.683648f);
        scale(model.getChild("wing").getChild("box51"), 0.5045f, 0.516f, 0.679818f);
        scale(model.getChild("wing").getChild("box52"), 0.5045f, 0.5905f, 0.654367f);
        scale(model.getChild("wing").getChild("box53"), 0.5045f, 0.665f, 0.654271f);
        scale(model.getChild("wing").getChild("box54"), 0.5045f, 0.552f, 0.676729f);
        scale(model.getChild("wing").getChild("box55"), 0.53575f, 0.689f, 0.667999f);
        scale(model.getChild("wing").getChild("box56"), 0.5045f, 0.576f, 0.680407f);
        scale(model.getChild("wing").getChild("box57"), 0.5045f, 0.713f, 0.654955f);
        scale(model.getChild("wing").getChild("box58"), 0.5045f, 0.6f, 0.654871f);
        scale(model.getChild("wing").getChild("box59"), 0.5045f, 0.737f, 0.669086f);
        scale(model.getChild("wing").getChild("box60"), 0.5045f, 0.624f, 0.667224f);
        scale(model.getChild("wing").getChild("box61"), 0.5045f, 0.886f, 0.677204f);
        scale(model.getChild("wing").getChild("box62"), 0.5045f, 0.7105f, 0.674752f);
        scale(model.getChild("wing").getChild("box63"), 0.61f, 0.72f, 0.659444f);
        scale(model.getChild("wing").getChild("box64"), 0.59f, 0.69f, 0.678002f);
        scale(model.getChild("wing").getChild("box65"), 0.42f, 0.63f, 0.675438f);
        scale(model.getChild("wing").getChild("box66"), 0.703333f, 0.640033f, 0.682372f);
        scale(model.getChild("wing").getChild("box67"), 0.79f, 0.7189f, 0.682582f);
        scale(model.getChild("tip").getChild("box68"), 0.57f, 0.5187f, 0.657692f);
        scale(model.getChild("tip").getChild("box69"), 0.85f, 0.7735f, 0.669101f);
        scale(model.getChild("wing").getChild("box70"), 0.68875f, 0.664f, 0.696667f);
        scale(model.getChild("wing").getChild("box71"), 0.6075f, 0.586667f, 0.696667f);
        scale(model.getChild("tip").getChild("box72"), 0.605f, 0.606667f, 0.6775f);
        scale(model.getChild("tip").getChild("box73"), 0.91f, 0.565f, 0.67f);
        scale(model.getChild("tip").getChild("box74"), 0.69f, 0.585f, 0.8f);
        scale(model.getChild("tip").getChild("box75"), 0.505f, 0.55f, 0.658021f);
        scale(model.getChild("tip").getChild("box76"), 0.505f, 0.675f, 0.659993f);
        scale(model.getChild("tip").getChild("box77"), 0.505f, 0.55f, 0.677816f);
        scale(model.getChild("tip").getChild("box78"), 0.505f, 0.675f, 0.65166f);
        scale(model.getChild("tip").getChild("box79"), 0.505f, 0.8f, 0.683406f);
        scale(model.getChild("tip").getChild("box80"), 0.505f, 0.675f, 0.667019f);
        scale(model.getChild("tip").getChild("box81"), 0.505f, 0.55f, 0.663841f);
        scale(model.getChild("tip").getChild("box82"), 0.505f, 0.675f, 0.676596f);
        scale(model.getChild("tip").getChild("box83"), 0.505f, 0.55f, 0.648734f);
        scale(model.getChild("tip").getChild("box84"), 0.505f, 0.675f, 0.679188f);
        scale(model.getChild("tip").getChild("box85"), 0.505f, 0.55f, 0.679855f);
        scale(model.getChild("tip").getChild("box86"), 0.505f, 0.675f, 0.698308f);
        scale(model.getChild("tip").getChild("box87"), 0.505f, 0.55f, 0.675606f);
        scale(model.getChild("tip").getChild("box88"), 0.505f, 0.675f, 0.693721f);
        scale(model.getChild("tip").getChild("box89"), 0.505f, 0.55f, 0.697241f);
        scale(model.getChild("tip").getChild("box90"), 0.505f, 0.675f, 0.656499f);
        scale(model.getChild("tip").getChild("box91"), 0.505f, 0.55f, 0.657806f);
        scale(model.getChild("tip").getChild("box92"), 0.505f, 0.675f, 0.623525f);
        scale(model.getChild("tip").getChild("box93"), 0.505f, 0.55f, 0.680021f);
        scale(model.getChild("tip").getChild("box94"), 0.505f, 0.675f, 0.653688f);
        scale(model.getChild("tip").getChild("box95"), 0.505f, 0.55f, 0.686428f);
        scale(model.getChild("tip").getChild("box96"), 0.78f, 0.83f, 0.637497f);
        scale(model.getChild("tip").getChild("box97"), 0.58f, 0.69f, 0.657444f);
        scale(model.getChild("tip").getChild("box98"), 0.92f, 0.83f, 0.94f);
        scale(model.getChild("tip").getChild("box99"), 0.78f, 0.83f, 0.63895f);
        scale(model.getChild("tip").getChild("box100"), 0.58f, 0.69f, 0.661219f);
        scale(model.getChild("tip").getChild("box101"), 0.92f, 0.83f, 0.94f);
        scale(model.getChild("tip").getChild("box102"), 0.78f, 0.83f, 0.658168f);
        scale(model.getChild("tip").getChild("box103"), 0.58f, 0.69f, 0.693664f);
        scale(model.getChild("tip").getChild("box104"), 0.92f, 0.83f, 0.94f);
        scale(model.getChild("tip").getChild("box105"), 0.78f, 0.83f, 0.683531f);
        scale(model.getChild("tip").getChild("box106"), 0.58f, 0.69f, 0.657988f);
        scale(model.getChild("tip").getChild("box107"), 0.92f, 0.83f, 0.94f);
        scale(model.getChild("tail").getChild("box108"), 0.66f, 0.643333f, 0.6725f);
        scale(model.getChild("tail").getChild("box109"), 0.6075f, 0.63f, 0.654f);
        scale(model.getChild("feet").getChild("box110"), 0.7325f, 0.637143f, 0.643333f);
        scale(model.getChild("feet").getChild("box111"), 0.735f, 0.621429f, 0.59f);
        scale(model.getChild("feet").getChild("box112"), 0.683333f, 0.55f, 0.61f);
        scale(model.getChild("toes").getChild("box113"), 0.82f, 0.81f, 0.585f);
        scale(model.getChild("toes").getChild("box114"), 0.68f, 0.635f, 0.76f);
        scale(model.getChild("toes").getChild("box115"), 0.82f, 0.81f, 0.585f);
        scale(model.getChild("toes").getChild("box116"), 0.68f, 0.635f, 0.76f);
        scale(model.getChild("toes").getChild("box117"), 0.82f, 0.81f, 0.585f);
        scale(model.getChild("toes").getChild("box118"), 0.68f, 0.635f, 0.76f);
        scale(model.getChild("feet").getChild("box119"), 0.81f, 0.765f, 0.85f);
        scale(model.getChild("tack").getChild("box120"), 0.65125f, 0.63f, 0.693636f);
        scale(model.getChild("tack").getChild("box121"), 0.672727f, 0.585f, 0.684f);
        scale(model.getChild("tack").getChild("box122"), 0.688889f, 0.66f, 0.65375f);
        scale(model.getChild("tack").getChild("box123"), 0.678409f, 0.586667f, 0.68f);
        scale(model.getChild("tack").getChild("box124"), 0.7f, 0.755f, 0.705f);
        scale(model.getChild("tack").getChild("box125"), 0.5875f, 0.57f, 0.76375f);
        scale(model.getChild("tack").getChild("box126"), 0.87f, 0.711667f, 0.692f);
        scale(model.getChild("tack").getChild("box127"), 0.4425f, 0.51f, 0.70225f);
        scale(model.getChild("tack").getChild("box128"), 0.54f, 0.68375f, 0.78f);
        scale(model.getChild("tack").getChild("box129"), 0.33f, 0.576667f, 0.76f);
        scale(model.getChild("tack").getChild("box130"), 0.14f, 0.84f, 0.685f);
        scale(model.getChild("tack").getChild("box131"), 0.65f, 0.59f, 0.71f);
        scale(model.getChild("tack").getChild("box132"), 0.52f, 0.66f, 0.74f);
        scale(model.getChild("tack").getChild("box133"), 0.65f, 0.59f, 0.71f);
        scale(model.getChild("tack").getChild("box134"), 0.52f, 0.66f, 0.74f);
        scale(model.getChild("tack").getChild("box135"), 0.87f, 0.711667f, 0.692f);
        scale(model.getChild("tack").getChild("box136"), 0.4425f, 0.51f, 0.70225f);
        scale(model.getChild("tack").getChild("box137"), 0.54f, 0.68375f, 0.78f);
        scale(model.getChild("tack").getChild("box138"), 0.33f, 0.576667f, 0.76f);
        scale(model.getChild("tack").getChild("box139"), 0.14f, 0.84f, 0.685f);
        scale(model.getChild("tack").getChild("box140"), 0.65f, 0.59f, 0.71f);
        scale(model.getChild("tack").getChild("box141"), 0.52f, 0.66f, 0.74f);
        scale(model.getChild("tack").getChild("box142"), 0.65f, 0.59f, 0.71f);
        scale(model.getChild("tack").getChild("box143"), 0.52f, 0.66f, 0.74f);
        return new FlightSculpture(model,
            new Vector3f(4.1f, 14.3f, 2.1f),
            new Vector3f(15f, 1.4f, 3.3f),
            new Vector3f(0f, 14.44f, 7f),
            new Vector3f(2.6f, 7.68f, -4f),
            new Vector3f(0f, 10f, -6f), 1.22f);
    }

    static FlightSculpture hawk() {
        var data = new ModelData();
        var root = data.getRoot();
        var trunk = root.addChild("trunk", ModelPartBuilder.create(), ModelTransform.NONE);
        var head = root.addChild("head", ModelPartBuilder.create(), ModelTransform.NONE);
        var jaw = root.addChild("jaw", ModelPartBuilder.create(), ModelTransform.NONE);
        var crest = root.addChild("crest", ModelPartBuilder.create(), ModelTransform.NONE);
        var eyes = root.addChild("eyes", ModelPartBuilder.create(), ModelTransform.NONE);
        var pupils = root.addChild("pupils", ModelPartBuilder.create(), ModelTransform.NONE);
        var fanR = root.addChild("fanR", ModelPartBuilder.create(), ModelTransform.NONE);
        var tail = root.addChild("tail", ModelPartBuilder.create(), ModelTransform.NONE);
        var fanL = root.addChild("fanL", ModelPartBuilder.create(), ModelTransform.NONE);
        var wing = root.addChild("wing", ModelPartBuilder.create(), ModelTransform.NONE);
        var tip = root.addChild("tip", ModelPartBuilder.create(), ModelTransform.NONE);
        var feet = root.addChild("feet", ModelPartBuilder.create(), ModelTransform.NONE);
        var toes = root.addChild("toes", ModelPartBuilder.create(), ModelTransform.NONE);
        var tack = root.addChild("tack", ModelPartBuilder.create(), ModelTransform.NONE);
        trunk.addChild("box0", ModelPartBuilder.create().uv(0, 0).cuboid(-7.5f, -6.0f, -10.5f, 15, 12, 21),
            ModelTransform.of(0f, -12.24f, -0.54f, -0.174533f, -0.0f, -0.0f));
        trunk.addChild("box1", ModelPartBuilder.create().uv(178, 0).cuboid(-6.5f, -5.5f, -5.0f, 13, 11, 10),
            ModelTransform.of(0f, -11.95f, -5.68f, 0.10472f, -0.0f, -0.0f));
        trunk.addChild("box2", ModelPartBuilder.create().uv(0, 33).cuboid(-4.5f, -3.5f, -5.0f, 9, 7, 10),
            ModelTransform.of(0f, -10.38f, -5.4f, -0.366519f, -0.0f, -0.0f));
        trunk.addChild("box3", ModelPartBuilder.create().uv(314, 0).cuboid(-2.0f, -5.0f, -5.0f, 4, 10, 10),
            ModelTransform.of(-4.41f, -12.91f, -4.11f, -0.331613f, 0.226893f, 0.20944f));
        trunk.addChild("box4", ModelPartBuilder.create().uv(314, 0).cuboid(-2.0f, -5.0f, -5.0f, 4, 10, 10),
            ModelTransform.of(4.41f, -12.91f, -4.11f, -0.331613f, -0.226893f, -0.20944f));
        trunk.addChild("box5", ModelPartBuilder.create().uv(72, 62).cuboid(-1.0f, -2.5f, -1.0f, 2, 5, 2),
            ModelTransform.of(-1.23f, -13.71f, -8.57f, -0.331613f, 0.069813f, 0.244346f));
        trunk.addChild("box6", ModelPartBuilder.create().uv(72, 62).cuboid(-1.0f, -2.5f, -1.0f, 2, 5, 2),
            ModelTransform.of(1.23f, -13.71f, -8.57f, -0.331613f, -0.069813f, -0.244346f));
        trunk.addChild("box7", ModelPartBuilder.create().uv(72, 62).cuboid(-1.0f, -2.5f, -1.0f, 2, 5, 2),
            ModelTransform.of(-2.51f, -14.32f, -8.17f, -0.331613f, 0.069813f, 0.244346f));
        trunk.addChild("box8", ModelPartBuilder.create().uv(72, 62).cuboid(-1.0f, -2.5f, -1.0f, 2, 5, 2),
            ModelTransform.of(2.51f, -14.32f, -8.17f, -0.331613f, -0.069813f, -0.244346f));
        trunk.addChild("box9", ModelPartBuilder.create().uv(72, 62).cuboid(-1.0f, -2.5f, -1.0f, 2, 5, 2),
            ModelTransform.of(-3.79f, -14.93f, -7.77f, -0.331613f, 0.069813f, 0.244346f));
        trunk.addChild("box10", ModelPartBuilder.create().uv(72, 62).cuboid(-1.0f, -2.5f, -1.0f, 2, 5, 2),
            ModelTransform.of(3.79f, -14.93f, -7.77f, -0.331613f, -0.069813f, -0.244346f));
        head.addChild("box11", ModelPartBuilder.create().uv(224, 0).cuboid(-6.0f, -5.0f, -5.5f, 12, 10, 11),
            ModelTransform.of(0f, -1.63f, -1.53f, 0.0f, -0.0f, -0.0f));
        head.addChild("box12", ModelPartBuilder.create().uv(262, 33).cuboid(-5.0f, -1.5f, -5.0f, 10, 3, 10),
            ModelTransform.of(0f, -4.44f, -1.18f, -0.15708f, -0.0f, -0.0f));
        head.addChild("box13", ModelPartBuilder.create().uv(94, 62).cuboid(-3.0f, -1.5f, -1.5f, 6, 3, 3),
            ModelTransform.of(0f, -2.17f, -5.37f, 0.15708f, -0.0f, -0.0f));
        head.addChild("box14", ModelPartBuilder.create().uv(34, 62).cuboid(-2.5f, -2.0f, -2.0f, 5, 4, 4),
            ModelTransform.of(0f, -1.1f, -6.51f, 0.191986f, -0.0f, -0.0f));
        head.addChild("box15", ModelPartBuilder.create().uv(80, 62).cuboid(-2.0f, -2.0f, -1.5f, 4, 4, 3),
            ModelTransform.of(0f, -0.08f, -7.97f, 0.279253f, -0.0f, -0.0f));
        head.addChild("box16", ModelPartBuilder.create().uv(410, 71).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(0f, 1.4f, -7.98f, -0.314159f, -0.0f, -0.0f));
        jaw.addChild("box17", ModelPartBuilder.create().uv(112, 62).cuboid(-2.0f, -1.0f, -2.0f, 4, 2, 4),
            ModelTransform.of(0f, 0.73f, -6.09f, -0.069813f, -0.0f, -0.0f));
        head.addChild("box18", ModelPartBuilder.create().uv(470, 33).cuboid(-1.0f, -2.5f, -3.5f, 2, 5, 7),
            ModelTransform.of(-3.47f, -0.29f, -3.23f, 0.331613f, -0.15708f, 0.15708f));
        head.addChild("box19", ModelPartBuilder.create().uv(470, 33).cuboid(-1.0f, -2.5f, -3.5f, 2, 5, 7),
            ModelTransform.of(3.47f, -0.29f, -3.23f, 0.331613f, 0.15708f, -0.15708f));
        head.addChild("box20", ModelPartBuilder.create().uv(420, 71).cuboid(-2.0f, -1.5f, -0.5f, 4, 3, 1),
            ModelTransform.of(-2.84f, -1.91f, -5.19f, 0.0f, -0.0f, -0.0f));
        head.addChild("box21", ModelPartBuilder.create().uv(420, 71).cuboid(-2.0f, -1.5f, -0.5f, 4, 3, 1),
            ModelTransform.of(2.84f, -1.91f, -5.19f, 0.0f, -0.0f, -0.0f));
        head.addChild("box22", ModelPartBuilder.create().uv(398, 50).cuboid(-0.5f, -1.0f, -3.5f, 1, 2, 7),
            ModelTransform.of(-3.81f, -1.62f, -3.01f, -0.191986f, -0.0f, -0.0f));
        head.addChild("box23", ModelPartBuilder.create().uv(398, 50).cuboid(-0.5f, -1.0f, -3.5f, 1, 2, 7),
            ModelTransform.of(3.81f, -1.62f, -3.01f, -0.191986f, -0.0f, -0.0f));
        head.addChild("box24", ModelPartBuilder.create().uv(478, 71).cuboid(-2.5f, -0.5f, -1.0f, 5, 1, 2),
            ModelTransform.of(-2.91f, -3.42f, -5.22f, 0.0f, -0.139626f, 0.279253f));
        head.addChild("box25", ModelPartBuilder.create().uv(478, 71).cuboid(-2.5f, -0.5f, -1.0f, 5, 1, 2),
            ModelTransform.of(2.91f, -3.42f, -5.22f, 0.0f, 0.139626f, -0.279253f));
        head.addChild("box26", ModelPartBuilder.create().uv(488, 33).cuboid(-1.0f, -1.0f, -5.0f, 2, 2, 10),
            ModelTransform.of(-3.66f, -3.85f, -2.05f, 0.226893f, -0.0f, -0.10472f));
        head.addChild("box27", ModelPartBuilder.create().uv(488, 33).cuboid(-1.0f, -1.0f, -5.0f, 2, 2, 10),
            ModelTransform.of(3.66f, -3.85f, -2.05f, 0.226893f, -0.0f, 0.10472f));
        crest.addChild("box28", ModelPartBuilder.create().uv(0, 50).cuboid(-1.5f, -1.0f, -5.0f, 3, 2, 10),
            ModelTransform.of(-2.45f, -4.94f, 1.89f, 0.331613f, -0.15708f, -0.0f));
        crest.addChild("box29", ModelPartBuilder.create().uv(0, 50).cuboid(-1.5f, -1.0f, -5.0f, 3, 2, 10),
            ModelTransform.of(2.45f, -4.94f, 1.89f, 0.331613f, 0.15708f, -0.0f));
        crest.addChild("box30", ModelPartBuilder.create().uv(134, 33).cuboid(-1.5f, -1.5f, -6.0f, 3, 3, 12),
            ModelTransform.of(-1.31f, -5.43f, 1.85f, 0.401426f, -0.069813f, -0.0f));
        crest.addChild("box31", ModelPartBuilder.create().uv(134, 33).cuboid(-1.5f, -1.5f, -6.0f, 3, 3, 12),
            ModelTransform.of(1.31f, -5.43f, 1.85f, 0.401426f, 0.069813f, -0.0f));
        crest.addChild("box32", ModelPartBuilder.create().uv(26, 50).cuboid(-1.0f, -1.0f, -5.0f, 2, 2, 10),
            ModelTransform.of(0f, -5.71f, 1.97f, 0.436332f, -0.0f, -0.0f));
        eyes.addChild("box33", ModelPartBuilder.create().uv(492, 71).cuboid(-1.5f, -1.0f, -0.5f, 3, 2, 1),
            ModelTransform.of(-2.83f, -1.92f, -5.65f, 0.0f, -0.0f, -0.0f));
        eyes.addChild("box34", ModelPartBuilder.create().uv(492, 71).cuboid(-1.5f, -1.0f, -0.5f, 3, 2, 1),
            ModelTransform.of(2.83f, -1.92f, -5.65f, 0.0f, -0.0f, -0.0f));
        pupils.addChild("box35", ModelPartBuilder.create().uv(500, 71).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(-2.83f, -1.92f, -5.765f, 0.0f, -0.0f, -0.0f));
        pupils.addChild("box36", ModelPartBuilder.create().uv(500, 71).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(2.83f, -1.92f, -5.765f, 0.0f, -0.0f, -0.0f));
        pupils.addChild("box37", ModelPartBuilder.create().uv(18, 76).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(-3.05f, -2.26f, -5.845f, 0.0f, -0.0f, -0.0f));
        pupils.addChild("box38", ModelPartBuilder.create().uv(18, 76).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(2.61f, -2.26f, -5.845f, 0.0f, -0.0f, -0.0f));
        fanR.addChild("box39", ModelPartBuilder.create().uv(428, 0).cuboid(-1.5f, -1.0f, -8.0f, 3, 2, 16),
            ModelTransform.of(-4.212276f, 0.8f, 5.198964f, 0.0f, -0.267035f, -0.0f));
        fanR.addChild("box40", ModelPartBuilder.create().uv(430, 71).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(-5.125276f, 0.8f, 8.536333f, 0.0f, -0.267035f, -0.0f));
        fanR.addChild("box41", ModelPartBuilder.create().uv(148, 62).cuboid(-1.5f, -1.0f, -1.5f, 3, 2, 3),
            ModelTransform.of(-5.507892f, 0.8f, 9.934941f, 0.0f, -0.267035f, -0.0f));
        tail.addChild("box42", ModelPartBuilder.create().uv(414, 50).cuboid(-1.5f, -1.0f, -3.5f, 3, 2, 7),
            ModelTransform.of(-3.33f, -0.17f, 2.82f, 0.0f, -0.267035f, -0.0f));
        fanR.addChild("box43", ModelPartBuilder.create().uv(270, 0).cuboid(-1.5f, -1.0f, -9.5f, 3, 2, 19),
            ModelTransform.of(-2.995113f, 0.42f, 6.308694f, 0.0f, -0.178024f, -0.0f));
        fanR.addChild("box44", ModelPartBuilder.create().uv(430, 71).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(-3.788453f, 0.42f, 10.71789f, 0.0f, -0.178024f, -0.0f));
        fanR.addChild("box45", ModelPartBuilder.create().uv(148, 62).cuboid(-1.5f, -1.0f, -1.5f, 3, 2, 3),
            ModelTransform.of(-4.045226f, 0.42f, 12.144974f, 0.0f, -0.178024f, -0.0f));
        tail.addChild("box46", ModelPartBuilder.create().uv(262, 50).cuboid(-1.5f, -1.0f, -4.5f, 3, 2, 9),
            ModelTransform.of(-2.22f, -0.48f, 2.82f, 0.0f, -0.178024f, -0.0f));
        fanR.addChild("box47", ModelPartBuilder.create().uv(128, 0).cuboid(-1.5f, -1.0f, -11.0f, 3, 2, 22),
            ModelTransform.of(-1.590485f, 0.04f, 7.400585f, 0.0f, -0.089012f, -0.0f));
        fanR.addChild("box48", ModelPartBuilder.create().uv(430, 71).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(-2.079403f, 0.04f, 12.878811f, 0.0f, -0.089012f, -0.0f));
        fanR.addChild("box49", ModelPartBuilder.create().uv(148, 62).cuboid(-1.5f, -1.0f, -1.5f, 3, 2, 3),
            ModelTransform.of(-2.2083f, 0.04f, 14.323071f, 0.0f, -0.089012f, -0.0f));
        tail.addChild("box50", ModelPartBuilder.create().uv(50, 50).cuboid(-1.5f, -1.0f, -5.0f, 3, 2, 10),
            ModelTransform.of(-1.11f, -0.79f, 2.82f, 0.0f, -0.089012f, -0.0f));
        tail.addChild("box51", ModelPartBuilder.create().uv(72, 0).cuboid(-1.5f, -1.0f, -12.5f, 3, 2, 25),
            ModelTransform.of(0.0f, -0.34f, 8.45f, 0.0f, 0.0f, -0.0f));
        tail.addChild("box52", ModelPartBuilder.create().uv(430, 71).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(0.0f, -0.34f, 14.97f, 0.0f, 0.0f, -0.0f));
        tail.addChild("box53", ModelPartBuilder.create().uv(148, 62).cuboid(-1.5f, -1.0f, -1.5f, 3, 2, 3),
            ModelTransform.of(0.0f, -0.34f, 16.42f, 0.0f, 0.0f, -0.0f));
        tail.addChild("box54", ModelPartBuilder.create().uv(302, 33).cuboid(-1.5f, -1.0f, -5.5f, 3, 2, 11),
            ModelTransform.of(0.0f, -1.1f, 2.82f, 0.0f, 0.0f, -0.0f));
        fanL.addChild("box55", ModelPartBuilder.create().uv(128, 0).cuboid(-1.5f, -1.0f, -11.0f, 3, 2, 22),
            ModelTransform.of(1.590485f, 0.04f, 7.400585f, 0.0f, 0.089012f, -0.0f));
        fanL.addChild("box56", ModelPartBuilder.create().uv(430, 71).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(2.079403f, 0.04f, 12.878811f, 0.0f, 0.089012f, -0.0f));
        fanL.addChild("box57", ModelPartBuilder.create().uv(148, 62).cuboid(-1.5f, -1.0f, -1.5f, 3, 2, 3),
            ModelTransform.of(2.2083f, 0.04f, 14.323071f, 0.0f, 0.089012f, -0.0f));
        tail.addChild("box58", ModelPartBuilder.create().uv(50, 50).cuboid(-1.5f, -1.0f, -5.0f, 3, 2, 10),
            ModelTransform.of(1.11f, -0.79f, 2.82f, 0.0f, 0.089012f, -0.0f));
        fanL.addChild("box59", ModelPartBuilder.create().uv(270, 0).cuboid(-1.5f, -1.0f, -9.5f, 3, 2, 19),
            ModelTransform.of(2.995113f, 0.42f, 6.308694f, 0.0f, 0.178024f, -0.0f));
        fanL.addChild("box60", ModelPartBuilder.create().uv(430, 71).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(3.788453f, 0.42f, 10.71789f, 0.0f, 0.178024f, -0.0f));
        fanL.addChild("box61", ModelPartBuilder.create().uv(148, 62).cuboid(-1.5f, -1.0f, -1.5f, 3, 2, 3),
            ModelTransform.of(4.045226f, 0.42f, 12.144974f, 0.0f, 0.178024f, -0.0f));
        tail.addChild("box62", ModelPartBuilder.create().uv(262, 50).cuboid(-1.5f, -1.0f, -4.5f, 3, 2, 9),
            ModelTransform.of(2.22f, -0.48f, 2.82f, 0.0f, 0.178024f, -0.0f));
        fanL.addChild("box63", ModelPartBuilder.create().uv(428, 0).cuboid(-1.5f, -1.0f, -8.0f, 3, 2, 16),
            ModelTransform.of(4.212276f, 0.8f, 5.198964f, 0.0f, 0.267035f, -0.0f));
        fanL.addChild("box64", ModelPartBuilder.create().uv(430, 71).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(5.125276f, 0.8f, 8.536333f, 0.0f, 0.267035f, -0.0f));
        fanL.addChild("box65", ModelPartBuilder.create().uv(148, 62).cuboid(-1.5f, -1.0f, -1.5f, 3, 2, 3),
            ModelTransform.of(5.507892f, 0.8f, 9.934941f, 0.0f, 0.267035f, -0.0f));
        tail.addChild("box66", ModelPartBuilder.create().uv(414, 50).cuboid(-1.5f, -1.0f, -3.5f, 3, 2, 7),
            ModelTransform.of(3.33f, -0.17f, 2.82f, 0.0f, 0.267035f, -0.0f));
        wing.addChild("box67", ModelPartBuilder.create().uv(76, 50).cuboid(-10.5f, -1.0f, -5.0f, 21, 2, 10),
            ModelTransform.of(5.8f, 0f, 1.75f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box68", ModelPartBuilder.create().uv(198, 33).cuboid(-2.5f, -1.5f, -5.5f, 5, 3, 11),
            ModelTransform.of(11.52f, 0.39f, 4.7f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box69", ModelPartBuilder.create().uv(434, 50).cuboid(-10.0f, -1.5f, -3.0f, 20, 3, 6),
            ModelTransform.of(6.71f, -1.16f, -0.9f, 0.10472f, 0.069813f, -0.05236f));
        wing.addChild("box70", ModelPartBuilder.create().uv(330, 33).cuboid(-5.0f, -2.5f, -4.0f, 10, 5, 8),
            ModelTransform.of(1.82f, -1.04f, -0.46f, 0.191986f, -0.05236f, -0.15708f));
        tip.addChild("box71", ModelPartBuilder.create().uv(166, 50).cuboid(-8.5f, -1.0f, -5.0f, 17, 2, 10),
            ModelTransform.of(4.28f, 0.04f, 2.7f, 0.0f, -0.087266f, -0.0f));
        wing.addChild("box72", ModelPartBuilder.create().uv(164, 33).cuboid(-2.0f, -1.0f, -6.5f, 4, 2, 13),
            ModelTransform.of(0.57f, 0.55f, 2.6f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box73", ModelPartBuilder.create().uv(440, 71).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(1.46f, 0.16f, 7.67f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box74", ModelPartBuilder.create().uv(334, 50).cuboid(-2.0f, -1.0f, -4.0f, 4, 2, 8),
            ModelTransform.of(0.96f, -0.38f, 1.95f, -0.122173f, 0.139626f, -0.0f));
        wing.addChild("box75", ModelPartBuilder.create().uv(52, 62).cuboid(-2.0f, -1.0f, -3.0f, 4, 2, 6),
            ModelTransform.of(0.72f, -1.29f, 0.17f, -0.20944f, 0.10472f, -0.0f));
        wing.addChild("box76", ModelPartBuilder.create().uv(128, 62).cuboid(-1.0f, -1.0f, -2.0f, 2, 2, 4),
            ModelTransform.of(0.78f, -1.69f, -0.45f, -0.244346f, 0.087266f, -0.0f));
        wing.addChild("box77", ModelPartBuilder.create().uv(76, 33).cuboid(-2.0f, -1.0f, -7.0f, 4, 2, 14),
            ModelTransform.of(2.53f, 0.64f, 2.905f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box78", ModelPartBuilder.create().uv(440, 71).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(3.42f, 0.29f, 8.28f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box79", ModelPartBuilder.create().uv(286, 50).cuboid(-2.0f, -1.0f, -4.5f, 4, 2, 9),
            ModelTransform.of(2.92f, -0.348f, 2.24f, -0.122173f, 0.139626f, -0.0f));
        wing.addChild("box80", ModelPartBuilder.create().uv(358, 50).cuboid(-2.0f, -1.0f, -4.0f, 4, 2, 8),
            ModelTransform.of(2.68f, -1.311f, 0.242f, -0.20944f, 0.10472f, -0.0f));
        wing.addChild("box81", ModelPartBuilder.create().uv(38, 33).cuboid(-2.0f, -1.0f, -7.5f, 4, 2, 15),
            ModelTransform.of(4.49f, 0.73f, 3.21f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box82", ModelPartBuilder.create().uv(440, 71).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(5.38f, 0.42f, 8.89f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box83", ModelPartBuilder.create().uv(286, 50).cuboid(-2.0f, -1.0f, -4.5f, 4, 2, 9),
            ModelTransform.of(4.88f, -0.316f, 2.53f, -0.122173f, 0.139626f, -0.0f));
        wing.addChild("box84", ModelPartBuilder.create().uv(52, 62).cuboid(-2.0f, -1.0f, -3.0f, 4, 2, 6),
            ModelTransform.of(4.64f, -1.332f, 0.314f, -0.20944f, 0.10472f, -0.0f));
        wing.addChild("box85", ModelPartBuilder.create().uv(128, 62).cuboid(-1.0f, -1.0f, -2.0f, 2, 2, 4),
            ModelTransform.of(4.7f, -1.74f, -0.45f, -0.244346f, 0.087266f, -0.0f));
        wing.addChild("box86", ModelPartBuilder.create().uv(466, 0).cuboid(-2.0f, -1.0f, -8.0f, 4, 2, 16),
            ModelTransform.of(6.45f, 0.82f, 3.515f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box87", ModelPartBuilder.create().uv(440, 71).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(7.34f, 0.55f, 9.5f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box88", ModelPartBuilder.create().uv(138, 50).cuboid(-2.0f, -1.0f, -5.0f, 4, 2, 10),
            ModelTransform.of(6.84f, -0.284f, 2.82f, -0.122173f, 0.139626f, -0.0f));
        wing.addChild("box89", ModelPartBuilder.create().uv(358, 50).cuboid(-2.0f, -1.0f, -4.0f, 4, 2, 8),
            ModelTransform.of(6.6f, -1.353f, 0.386f, -0.20944f, 0.10472f, -0.0f));
        wing.addChild("box90", ModelPartBuilder.create().uv(386, 0).cuboid(-2.0f, -1.0f, -8.5f, 4, 2, 17),
            ModelTransform.of(8.41f, 0.91f, 3.82f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box91", ModelPartBuilder.create().uv(440, 71).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(9.3f, 0.68f, 10.11f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box92", ModelPartBuilder.create().uv(366, 33).cuboid(-2.0f, -1.0f, -5.5f, 4, 2, 11),
            ModelTransform.of(8.8f, -0.252f, 3.11f, -0.122173f, 0.139626f, -0.0f));
        wing.addChild("box93", ModelPartBuilder.create().uv(52, 62).cuboid(-2.0f, -1.0f, -3.0f, 4, 2, 6),
            ModelTransform.of(8.56f, -1.374f, 0.458f, -0.20944f, 0.10472f, -0.0f));
        wing.addChild("box94", ModelPartBuilder.create().uv(128, 62).cuboid(-1.0f, -1.0f, -2.0f, 2, 2, 4),
            ModelTransform.of(8.62f, -1.79f, -0.45f, -0.244346f, 0.087266f, -0.0f));
        wing.addChild("box95", ModelPartBuilder.create().uv(386, 0).cuboid(-2.0f, -1.0f, -8.5f, 4, 2, 17),
            ModelTransform.of(10.37f, 1.0f, 4.125f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box96", ModelPartBuilder.create().uv(440, 71).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(11.26f, 0.81f, 10.72f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box97", ModelPartBuilder.create().uv(366, 33).cuboid(-2.0f, -1.0f, -5.5f, 4, 2, 11),
            ModelTransform.of(10.76f, -0.22f, 3.4f, -0.122173f, 0.139626f, -0.0f));
        wing.addChild("box98", ModelPartBuilder.create().uv(358, 50).cuboid(-2.0f, -1.0f, -4.0f, 4, 2, 8),
            ModelTransform.of(10.52f, -1.395f, 0.53f, -0.20944f, 0.10472f, -0.0f));
        wing.addChild("box99", ModelPartBuilder.create().uv(342, 0).cuboid(-2.0f, -1.0f, -9.0f, 4, 2, 18),
            ModelTransform.of(12.33f, 1.09f, 4.43f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box100", ModelPartBuilder.create().uv(440, 71).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(13.22f, 0.94f, 11.33f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box101", ModelPartBuilder.create().uv(230, 33).cuboid(-2.0f, -1.0f, -6.0f, 4, 2, 12),
            ModelTransform.of(12.72f, -0.188f, 3.69f, -0.122173f, 0.139626f, -0.0f));
        wing.addChild("box102", ModelPartBuilder.create().uv(52, 62).cuboid(-2.0f, -1.0f, -3.0f, 4, 2, 6),
            ModelTransform.of(12.48f, -1.416f, 0.602f, -0.20944f, 0.10472f, -0.0f));
        wing.addChild("box103", ModelPartBuilder.create().uv(128, 62).cuboid(-1.0f, -1.0f, -2.0f, 2, 2, 4),
            ModelTransform.of(12.54f, -1.84f, -0.45f, -0.244346f, 0.087266f, -0.0f));
        tip.addChild("box104", ModelPartBuilder.create().uv(160, 62).cuboid(-14.0f, -1.0f, -1.5f, 28, 2, 3),
            ModelTransform.of(7.785596f, -0.49905f, -0.076861f, 0.0f, -0.05236f, 0.033161f));
        tip.addChild("box105", ModelPartBuilder.create().uv(222, 62).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(16.106976f, -0.2324f, 0.359244f, 0.0f, -0.05236f, 0.033161f));
        tip.addChild("box106", ModelPartBuilder.create().uv(236, 62).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(14.309443f, -0.29f, 0.265039f, 0.0f, -0.05236f, 0.033161f));
        tip.addChild("box107", ModelPartBuilder.create().uv(246, 62).cuboid(-7.0f, -1.0f, -1.5f, 14, 2, 3),
            ModelTransform.of(2.925066f, -1.3748f, -0.331591f, 0.0f, -0.05236f, 0.034907f));
        tip.addChild("box108", ModelPartBuilder.create().uv(280, 62).cuboid(-4.0f, -1.0f, -1.5f, 8, 2, 3),
            ModelTransform.of(1.36f, -1.62f, -0.31f, 0.0f, -0.03927f, 0.10472f));
        tip.addChild("box109", ModelPartBuilder.create().uv(302, 62).cuboid(-13.0f, -1.0f, -1.5f, 26, 2, 3),
            ModelTransform.of(7.207225f, -0.335514f, 1.543055f, 0.0f, -0.137881f, 0.033161f));
        tip.addChild("box110", ModelPartBuilder.create().uv(222, 62).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(14.930524f, -0.086f, 2.614752f, 0.0f, -0.137881f, 0.033161f));
        tip.addChild("box111", ModelPartBuilder.create().uv(236, 62).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(13.147607f, -0.1436f, 2.367351f, 0.0f, -0.137881f, 0.033161f));
        tip.addChild("box112", ModelPartBuilder.create().uv(360, 62).cuboid(-6.5f, -1.0f, -1.5f, 13, 2, 3),
            ModelTransform.of(2.629585f, -1.203402f, 0.907855f, 0.0f, -0.137881f, 0.034907f));
        tip.addChild("box113", ModelPartBuilder.create().uv(280, 62).cuboid(-4.0f, -1.0f, -1.5f, 8, 2, 3),
            ModelTransform.of(1.36f, -1.5f, 0.66f, 0.0f, -0.103411f, 0.10472f));
        tip.addChild("box114", ModelPartBuilder.create().uv(392, 62).cuboid(-12.0f, -1.0f, -1.5f, 24, 2, 3),
            ModelTransform.of(6.583356f, -0.171978f, 3.067922f, 0.0f, -0.223402f, 0.033161f));
        tip.addChild("box115", ModelPartBuilder.create().uv(222, 62).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(13.664696f, 0.0604f, 4.676763f, 0.0f, -0.223402f, 0.033161f));
        tip.addChild("box116", ModelPartBuilder.create().uv(236, 62).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(11.909427f, 0.0028f, 4.277976f, 0.0f, -0.223402f, 0.033161f));
        tip.addChild("box117", ModelPartBuilder.create().uv(446, 62).cuboid(-6.0f, -1.0f, -1.5f, 12, 2, 3),
            ModelTransform.of(2.316297f, -1.032003f, 2.09847f, 0.0f, -0.223402f, 0.034907f));
        tip.addChild("box118", ModelPartBuilder.create().uv(476, 62).cuboid(-3.5f, -1.0f, -1.5f, 7, 2, 3),
            ModelTransform.of(1.36f, -1.38f, 1.63f, 0.0f, -0.167552f, 0.10472f));
        tip.addChild("box119", ModelPartBuilder.create().uv(0, 71).cuboid(-11.5f, -1.0f, -1.5f, 23, 2, 3),
            ModelTransform.of(5.925942f, -0.008442f, 4.495034f, 0.0f, -0.308923f, 0.033161f));
        tip.addChild("box120", ModelPartBuilder.create().uv(222, 62).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(12.333829f, 0.2068f, 6.540051f, 0.0f, -0.308923f, 0.033161f));
        tip.addChild("box121", ModelPartBuilder.create().uv(236, 62).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(10.619039f, 0.1492f, 5.992792f, 0.0f, -0.308923f, 0.033161f));
        tip.addChild("box122", ModelPartBuilder.create().uv(446, 62).cuboid(-6.0f, -1.0f, -1.5f, 12, 2, 3),
            ModelTransform.of(1.991355f, -0.860605f, 3.239347f, 0.0f, -0.308923f, 0.034907f));
        tip.addChild("box123", ModelPartBuilder.create().uv(52, 71).cuboid(-3.0f, -1.0f, -1.5f, 6, 2, 3),
            ModelTransform.of(1.36f, -1.26f, 2.6f, 0.0f, -0.231692f, 0.10472f));
        tip.addChild("box124", ModelPartBuilder.create().uv(70, 71).cuboid(-10.5f, -1.0f, -1.5f, 21, 2, 3),
            ModelTransform.of(5.247039f, 0.155094f, 5.823026f, 0.0f, -0.394444f, 0.033161f));
        tip.addChild("box125", ModelPartBuilder.create().uv(222, 62).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(10.962449f, 0.3532f, 8.202121f, 0.0f, -0.394444f, 0.033161f));
        tip.addChild("box126", ModelPartBuilder.create().uv(236, 62).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(9.30067f, 0.2956f, 7.510389f, 0.0f, -0.394444f, 0.033161f));
        tip.addChild("box127", ModelPartBuilder.create().uv(118, 71).cuboid(-5.5f, -1.0f, -1.5f, 11, 2, 3),
            ModelTransform.of(1.660921f, -0.689206f, 4.330269f, 0.0f, -0.394444f, 0.034907f));
        tip.addChild("box128", ModelPartBuilder.create().uv(52, 71).cuboid(-3.0f, -1.0f, -1.5f, 6, 2, 3),
            ModelTransform.of(1.36f, -1.14f, 3.57f, 0.0f, -0.295833f, 0.10472f));
        tip.addChild("box129", ModelPartBuilder.create().uv(146, 71).cuboid(-10.0f, -1.0f, -1.5f, 20, 2, 3),
            ModelTransform.of(4.558663f, 0.31863f, 7.05187f, 0.0f, -0.479966f, 0.033161f));
        tip.addChild("box130", ModelPartBuilder.create().uv(222, 62).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(9.574975f, 0.4996f, 9.663196f, 0.0f, -0.479966f, 0.033161f));
        tip.addChild("box131", ModelPartBuilder.create().uv(236, 62).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(7.978356f, 0.442f, 8.832049f, 0.0f, -0.479966f, 0.033161f));
        tip.addChild("box132", ModelPartBuilder.create().uv(192, 71).cuboid(-5.0f, -1.0f, -1.5f, 10, 2, 3),
            ModelTransform.of(1.331096f, -0.517808f, 5.371705f, 0.0f, -0.479966f, 0.034907f));
        tip.addChild("box133", ModelPartBuilder.create().uv(218, 71).cuboid(-2.5f, -1.0f, -1.5f, 5, 2, 3),
            ModelTransform.of(1.36f, -1.02f, 4.54f, 0.0f, -0.359974f, 0.10472f));
        tip.addChild("box134", ModelPartBuilder.create().uv(234, 71).cuboid(-9.0f, -1.0f, -1.5f, 18, 2, 3),
            ModelTransform.of(3.872653f, 0.482166f, 8.182855f, 0.0f, -0.565487f, 0.033161f));
        tip.addChild("box135", ModelPartBuilder.create().uv(222, 62).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(8.195443f, 0.646f, 10.926181f, 0.0f, -0.565487f, 0.033161f));
        tip.addChild("box136", ModelPartBuilder.create().uv(236, 62).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(6.675653f, 0.5884f, 9.961693f, 0.0f, -0.565487f, 0.033161f));
        tip.addChild("box137", ModelPartBuilder.create().uv(276, 71).cuboid(-4.5f, -1.0f, -1.5f, 9, 2, 3),
            ModelTransform.of(1.007848f, -0.34641f, 6.364795f, 0.0f, -0.565487f, 0.034907f));
        tip.addChild("box138", ModelPartBuilder.create().uv(300, 71).cuboid(-8.5f, -1.0f, -1.5f, 17, 2, 3),
            ModelTransform.of(3.200535f, 0.645702f, 9.218558f, 0.0f, -0.651008f, 0.033161f));
        tip.addChild("box139", ModelPartBuilder.create().uv(222, 62).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(6.847224f, 0.7924f, 11.99659f, 0.0f, -0.651008f, 0.033161f));
        tip.addChild("box140", ModelPartBuilder.create().uv(236, 62).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(5.415372f, 0.7348f, 10.905811f, 0.0f, -0.651008f, 0.033161f));
        tip.addChild("box141", ModelPartBuilder.create().uv(340, 71).cuboid(-4.0f, -1.0f, -1.5f, 8, 2, 3),
            ModelTransform.of(0.696942f, -0.175011f, 7.31133f, 0.0f, -0.651008f, 0.034907f));
        feet.addChild("box142", ModelPartBuilder.create().uv(396, 33).cuboid(-2.0f, -3.5f, -3.0f, 4, 7, 6),
            ModelTransform.of(0f, 1.09f, 0f, 0.383972f, -0.0f, -0.0f));
        feet.addChild("box143", ModelPartBuilder.create().uv(382, 50).cuboid(-1.0f, -3.5f, -1.5f, 2, 7, 3),
            ModelTransform.of(0.24f, 4.43f, 0.49f, -0.331613f, -0.0f, -0.0f));
        feet.addChild("box144", ModelPartBuilder.create().uv(362, 71).cuboid(-1.5f, -1.0f, -1.5f, 3, 2, 3),
            ModelTransform.of(0.24f, 6.32f, -0.13f, 0.0f, -0.0f, -0.0f));
        toes.addChild("box145", ModelPartBuilder.create().uv(374, 71).cuboid(-0.5f, -0.5f, -2.0f, 1, 1, 4),
            ModelTransform.of(-0.67f, 6.59f, -1.16f, 0.10472f, 0.279253f, -0.0f));
        toes.addChild("box146", ModelPartBuilder.create().uv(504, 71).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(-0.99f, 7.03f, -2.27f, -0.383972f, 0.20944f, -0.0f));
        toes.addChild("box147", ModelPartBuilder.create().uv(374, 71).cuboid(-0.5f, -0.5f, -2.0f, 1, 1, 4),
            ModelTransform.of(0.24f, 6.59f, -1.46f, 0.10472f, -0.0f, -0.0f));
        toes.addChild("box148", ModelPartBuilder.create().uv(504, 71).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(0.24f, 7.03f, -2.61f, -0.383972f, -0.0f, -0.0f));
        toes.addChild("box149", ModelPartBuilder.create().uv(374, 71).cuboid(-0.5f, -0.5f, -2.0f, 1, 1, 4),
            ModelTransform.of(1.15f, 6.59f, -1.16f, 0.10472f, -0.279253f, -0.0f));
        toes.addChild("box150", ModelPartBuilder.create().uv(504, 71).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(1.47f, 7.03f, -2.27f, -0.383972f, -0.20944f, -0.0f));
        feet.addChild("box151", ModelPartBuilder.create().uv(504, 71).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(0.24f, 6.68f, 0.97f, 0.506145f, -0.0f, -0.0f));
        tack.addChild("box152", ModelPartBuilder.create().uv(416, 33).cuboid(-8.0f, -1.0f, -5.5f, 16, 2, 11),
            ModelTransform.of(0f, -16.01f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box153", ModelPartBuilder.create().uv(220, 50).cuboid(-5.5f, -1.0f, -5.0f, 11, 2, 10),
            ModelTransform.of(0f, -16.55f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box154", ModelPartBuilder.create().uv(0, 62).cuboid(-4.5f, -0.5f, -4.0f, 9, 1, 8),
            ModelTransform.of(0f, -17.02f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box155", ModelPartBuilder.create().uv(384, 71).cuboid(-5.5f, -1.5f, -1.0f, 11, 3, 2),
            ModelTransform.of(0f, -17.52f, 2.88f, -0.244346f, -0.0f, -0.0f));
        tack.addChild("box156", ModelPartBuilder.create().uv(450, 71).cuboid(-4.5f, -1.0f, -1.0f, 9, 2, 2),
            ModelTransform.of(0f, -17.48f, -2.79f, 0.244346f, -0.0f, -0.0f));
        tack.addChild("box157", ModelPartBuilder.create().uv(0, 76).cuboid(-2.0f, -0.5f, -1.0f, 4, 1, 2),
            ModelTransform.of(0f, -18.09f, -2.93f, 0.244346f, -0.0f, -0.0f));
        tack.addChild("box158", ModelPartBuilder.create().uv(112, 33).cuboid(-0.5f, -3.0f, -5.0f, 1, 6, 10),
            ModelTransform.of(-4.99f, -14.63f, 0f, 0.0f, -0.0f, 0.087266f));
        tack.addChild("box159", ModelPartBuilder.create().uv(312, 50).cuboid(-0.5f, -0.5f, -5.0f, 1, 1, 10),
            ModelTransform.of(-5.44f, -12.9f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box160", ModelPartBuilder.create().uv(392, 50).cuboid(-0.5f, -4.0f, -1.0f, 1, 8, 2),
            ModelTransform.of(-5.53f, -13.79f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box161", ModelPartBuilder.create().uv(140, 62).cuboid(-0.5f, -1.5f, -1.5f, 1, 3, 3),
            ModelTransform.of(-5.84f, -13.19f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box162", ModelPartBuilder.create().uv(12, 76).cuboid(-0.5f, -0.5f, -1.0f, 1, 1, 2),
            ModelTransform.of(-6.02f, -13.19f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box163", ModelPartBuilder.create().uv(472, 71).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2),
            ModelTransform.of(-3.21f, -17.73f, 2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box164", ModelPartBuilder.create().uv(22, 76).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(-5.46f, -15.78f, 2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box165", ModelPartBuilder.create().uv(472, 71).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2),
            ModelTransform.of(-3.21f, -17.73f, -2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box166", ModelPartBuilder.create().uv(22, 76).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(-5.46f, -15.78f, -2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box167", ModelPartBuilder.create().uv(112, 33).cuboid(-0.5f, -3.0f, -5.0f, 1, 6, 10),
            ModelTransform.of(4.99f, -14.63f, 0f, 0.0f, -0.0f, -0.087266f));
        tack.addChild("box168", ModelPartBuilder.create().uv(312, 50).cuboid(-0.5f, -0.5f, -5.0f, 1, 1, 10),
            ModelTransform.of(5.44f, -12.9f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box169", ModelPartBuilder.create().uv(392, 50).cuboid(-0.5f, -4.0f, -1.0f, 1, 8, 2),
            ModelTransform.of(5.53f, -13.79f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box170", ModelPartBuilder.create().uv(140, 62).cuboid(-0.5f, -1.5f, -1.5f, 1, 3, 3),
            ModelTransform.of(5.84f, -13.19f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box171", ModelPartBuilder.create().uv(12, 76).cuboid(-0.5f, -0.5f, -1.0f, 1, 1, 2),
            ModelTransform.of(6.02f, -13.19f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box172", ModelPartBuilder.create().uv(472, 71).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2),
            ModelTransform.of(3.21f, -17.73f, 2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box173", ModelPartBuilder.create().uv(22, 76).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(5.46f, -15.78f, 2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box174", ModelPartBuilder.create().uv(472, 71).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2),
            ModelTransform.of(3.21f, -17.73f, -2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box175", ModelPartBuilder.create().uv(22, 76).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(5.46f, -15.78f, -2.93f, 0.0f, -0.0f, -0.0f));
        var model = TexturedModelData.of(data, 512, 512).createModel();
        scale(model.getChild("trunk").getChild("box0"), 0.658667f, 0.688333f, 0.650952f);
        scale(model.getChild("trunk").getChild("box1"), 0.659231f, 0.647273f, 0.668f);
        scale(model.getChild("trunk").getChild("box2"), 0.688889f, 0.688571f, 0.688f);
        scale(model.getChild("trunk").getChild("box3"), 0.6175f, 0.665f, 0.663f);
        scale(model.getChild("trunk").getChild("box4"), 0.6175f, 0.665f, 0.663f);
        scale(model.getChild("trunk").getChild("box5"), 0.78f, 0.622f, 0.69f);
        scale(model.getChild("trunk").getChild("box6"), 0.78f, 0.622f, 0.69f);
        scale(model.getChild("trunk").getChild("box7"), 0.78f, 0.622f, 0.69f);
        scale(model.getChild("trunk").getChild("box8"), 0.78f, 0.622f, 0.69f);
        scale(model.getChild("trunk").getChild("box9"), 0.78f, 0.622f, 0.69f);
        scale(model.getChild("trunk").getChild("box10"), 0.78f, 0.622f, 0.69f);
        scale(model.getChild("head").getChild("box11"), 0.643333f, 0.648f, 0.653636f);
        scale(model.getChild("head").getChild("box12"), 0.643f, 0.723333f, 0.639f);
        scale(model.getChild("head").getChild("box13"), 0.721667f, 0.77f, 0.633333f);
        scale(model.getChild("head").getChild("box14"), 0.692f, 0.605f, 0.6725f);
        scale(model.getChild("head").getChild("box15"), 0.6775f, 0.615f, 0.56f);
        scale(model.getChild("head").getChild("box16"), 0.613333f, 0.73f, 0.585f);
        scale(model.getChild("jaw").getChild("box17"), 0.7375f, 0.605f, 0.6325f);
        scale(model.getChild("head").getChild("box18"), 0.775f, 0.696f, 0.627143f);
        scale(model.getChild("head").getChild("box19"), 0.775f, 0.696f, 0.627143f);
        scale(model.getChild("head").getChild("box20"), 0.6075f, 0.743333f, 0.83f);
        scale(model.getChild("head").getChild("box21"), 0.6075f, 0.743333f, 0.83f);
        scale(model.getChild("head").getChild("box22"), 0.62f, 0.715f, 0.66f);
        scale(model.getChild("head").getChild("box23"), 0.62f, 0.715f, 0.66f);
        scale(model.getChild("head").getChild("box24"), 0.614f, 0.85f, 0.695f);
        scale(model.getChild("head").getChild("box25"), 0.614f, 0.85f, 0.695f);
        scale(model.getChild("head").getChild("box26"), 0.525f, 0.82f, 0.686f);
        scale(model.getChild("head").getChild("box27"), 0.525f, 0.82f, 0.686f);
        scale(model.getChild("crest").getChild("box28"), 0.606667f, 0.705f, 0.684f);
        scale(model.getChild("crest").getChild("box29"), 0.606667f, 0.705f, 0.684f);
        scale(model.getChild("crest").getChild("box30"), 0.623333f, 0.636667f, 0.665f);
        scale(model.getChild("crest").getChild("box31"), 0.623333f, 0.636667f, 0.665f);
        scale(model.getChild("crest").getChild("box32"), 0.61f, 0.67f, 0.646f);
        scale(model.getChild("eyes").getChild("box33"), 0.626667f, 0.815f, 0.17f);
        scale(model.getChild("eyes").getChild("box34"), 0.626667f, 0.815f, 0.17f);
        scale(model.getChild("pupils").getChild("box35"), 0.84f, 0.6846f, 0.12f);
        scale(model.getChild("pupils").getChild("box36"), 0.84f, 0.6846f, 0.12f);
        scale(model.getChild("pupils").getChild("box37"), 0.485f, 0.36f, 0.1f);
        scale(model.getChild("pupils").getChild("box38"), 0.485f, 0.36f, 0.1f);
        scale(model.getChild("fanR").getChild("box39"), 0.68f, 0.565f, 0.67375f);
        scale(model.getChild("fanR").getChild("box40"), 0.721667f, 0.68625f, 0.66f);
        scale(model.getChild("fanR").getChild("box41"), 0.700833f, 0.655f, 0.593333f);
        scale(model.getChild("tail").getChild("box42"), 0.593333f, 0.8275f, 0.7f);
        scale(model.getChild("fanR").getChild("box43"), 0.68f, 0.565f, 0.674737f);
        scale(model.getChild("fanR").getChild("box44"), 0.721667f, 0.68625f, 0.66f);
        scale(model.getChild("fanR").getChild("box45"), 0.700833f, 0.655f, 0.593333f);
        scale(model.getChild("tail").getChild("box46"), 0.614167f, 0.765f, 0.643889f);
        scale(model.getChild("fanR").getChild("box47"), 0.68f, 0.565f, 0.675455f);
        scale(model.getChild("fanR").getChild("box48"), 0.721667f, 0.68625f, 0.66f);
        scale(model.getChild("fanR").getChild("box49"), 0.700833f, 0.655f, 0.593333f);
        scale(model.getChild("tail").getChild("box50"), 0.593333f, 0.765f, 0.644f);
        scale(model.getChild("tail").getChild("box51"), 0.68f, 0.565f, 0.676f);
        scale(model.getChild("tail").getChild("box52"), 0.721667f, 0.68625f, 0.66f);
        scale(model.getChild("tail").getChild("box53"), 0.700833f, 0.655f, 0.593333f);
        scale(model.getChild("tail").getChild("box54"), 0.593333f, 0.765f, 0.655455f);
        scale(model.getChild("fanL").getChild("box55"), 0.68f, 0.59625f, 0.675455f);
        scale(model.getChild("fanL").getChild("box56"), 0.721667f, 0.68625f, 0.66f);
        scale(model.getChild("fanL").getChild("box57"), 0.700833f, 0.655f, 0.593333f);
        scale(model.getChild("tail").getChild("box58"), 0.593333f, 0.79625f, 0.644f);
        scale(model.getChild("fanL").getChild("box59"), 0.68f, 0.565f, 0.674737f);
        scale(model.getChild("fanL").getChild("box60"), 0.721667f, 0.68625f, 0.66f);
        scale(model.getChild("fanL").getChild("box61"), 0.700833f, 0.655f, 0.593333f);
        scale(model.getChild("tail").getChild("box62"), 0.614167f, 0.765f, 0.643889f);
        scale(model.getChild("fanL").getChild("box63"), 0.68f, 0.565f, 0.67375f);
        scale(model.getChild("fanL").getChild("box64"), 0.721667f, 0.68625f, 0.66f);
        scale(model.getChild("fanL").getChild("box65"), 0.700833f, 0.655f, 0.593333f);
        scale(model.getChild("tail").getChild("box66"), 0.593333f, 0.765f, 0.7f);
        scale(model.getChild("wing").getChild("box67"), 0.677619f, 0.765f, 0.637f);
        scale(model.getChild("wing").getChild("box68"), 0.612f, 0.56f, 0.671818f);
        scale(model.getChild("wing").getChild("box69"), 0.656f, 0.593333f, 0.641667f);
        scale(model.getChild("wing").getChild("box70"), 0.66f, 0.644f, 0.64625f);
        scale(model.getChild("tip").getChild("box71"), 0.671765f, 0.605f, 0.661f);
        scale(model.getChild("wing").getChild("box72"), 0.6075f, 0.545f, 0.661538f);
        scale(model.getChild("wing").getChild("box73"), 0.71f, 0.57f, 0.685f);
        scale(model.getChild("wing").getChild("box74"), 0.62f, 0.635f, 0.665f);
        scale(model.getChild("wing").getChild("box75"), 0.6025f, 0.675f, 0.688333f);
        scale(model.getChild("wing").getChild("box76"), 0.68f, 0.575f, 0.655f);
        scale(model.getChild("wing").getChild("box77"), 0.6075f, 0.545f, 0.657857f);
        scale(model.getChild("wing").getChild("box78"), 0.71f, 0.57f, 0.685f);
        scale(model.getChild("wing").getChild("box79"), 0.62f, 0.635f, 0.641111f);
        scale(model.getChild("wing").getChild("box80"), 0.6025f, 0.675f, 0.66625f);
        scale(model.getChild("wing").getChild("box81"), 0.6075f, 0.545f, 0.654667f);
        scale(model.getChild("wing").getChild("box82"), 0.71f, 0.57f, 0.685f);
        scale(model.getChild("wing").getChild("box83"), 0.62f, 0.635f, 0.691111f);
        scale(model.getChild("wing").getChild("box84"), 0.6025f, 0.675f, 0.688333f);
        scale(model.getChild("wing").getChild("box85"), 0.68f, 0.575f, 0.655f);
        scale(model.getChild("wing").getChild("box86"), 0.6075f, 0.545f, 0.651875f);
        scale(model.getChild("wing").getChild("box87"), 0.71f, 0.57f, 0.685f);
        scale(model.getChild("wing").getChild("box88"), 0.62f, 0.635f, 0.667f);
        scale(model.getChild("wing").getChild("box89"), 0.6025f, 0.675f, 0.66625f);
        scale(model.getChild("wing").getChild("box90"), 0.6075f, 0.545f, 0.649412f);
        scale(model.getChild("wing").getChild("box91"), 0.71f, 0.57f, 0.685f);
        scale(model.getChild("wing").getChild("box92"), 0.62f, 0.635f, 0.647273f);
        scale(model.getChild("wing").getChild("box93"), 0.6025f, 0.675f, 0.688333f);
        scale(model.getChild("wing").getChild("box94"), 0.68f, 0.575f, 0.655f);
        scale(model.getChild("wing").getChild("box95"), 0.6075f, 0.545f, 0.685294f);
        scale(model.getChild("wing").getChild("box96"), 0.71f, 0.57f, 0.685f);
        scale(model.getChild("wing").getChild("box97"), 0.62f, 0.635f, 0.688182f);
        scale(model.getChild("wing").getChild("box98"), 0.6025f, 0.675f, 0.66625f);
        scale(model.getChild("wing").getChild("box99"), 0.6075f, 0.545f, 0.681111f);
        scale(model.getChild("wing").getChild("box100"), 0.71f, 0.57f, 0.685f);
        scale(model.getChild("wing").getChild("box101"), 0.62f, 0.635f, 0.668333f);
        scale(model.getChild("wing").getChild("box102"), 0.6025f, 0.675f, 0.688333f);
        scale(model.getChild("wing").getChild("box103"), 0.68f, 0.575f, 0.655f);
        scale(model.getChild("tip").getChild("box104"), 0.657143f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box105"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box106"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box107"), 0.671429f, 0.52f, 0.773333f);
        scale(model.getChild("tip").getChild("box108"), 0.67f, 0.665f, 0.723333f);
        scale(model.getChild("tip").getChild("box109"), 0.667308f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box110"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box111"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box112"), 0.68f, 0.52f, 0.773333f);
        scale(model.getChild("tip").getChild("box113"), 0.625f, 0.665f, 0.723333f);
        scale(model.getChild("tip").getChild("box114"), 0.679167f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box115"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box116"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box117"), 0.69f, 0.52f, 0.773333f);
        scale(model.getChild("tip").getChild("box118"), 0.662857f, 0.665f, 0.723333f);
        scale(model.getChild("tip").getChild("box119"), 0.663043f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box120"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box121"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box122"), 0.643333f, 0.52f, 0.773333f);
        scale(model.getChild("tip").getChild("box123"), 0.713333f, 0.665f, 0.723333f);
        scale(model.getChild("tip").getChild("box124"), 0.67619f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box125"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box126"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box127"), 0.650909f, 0.52f, 0.773333f);
        scale(model.getChild("tip").getChild("box128"), 0.653333f, 0.665f, 0.723333f);
        scale(model.getChild("tip").getChild("box129"), 0.6575f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box130"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box131"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box132"), 0.66f, 0.52f, 0.773333f);
        scale(model.getChild("tip").getChild("box133"), 0.712f, 0.665f, 0.723333f);
        scale(model.getChild("tip").getChild("box134"), 0.672222f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box135"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box136"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box137"), 0.671111f, 0.52f, 0.773333f);
        scale(model.getChild("tip").getChild("box138"), 0.65f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box139"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box140"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box141"), 0.685f, 0.52f, 0.773333f);
        scale(model.getChild("feet").getChild("box142"), 0.7325f, 0.637143f, 0.643333f);
        scale(model.getChild("feet").getChild("box143"), 0.735f, 0.621429f, 0.59f);
        scale(model.getChild("feet").getChild("box144"), 0.683333f, 0.55f, 0.61f);
        scale(model.getChild("toes").getChild("box145"), 0.82f, 0.81f, 0.585f);
        scale(model.getChild("toes").getChild("box146"), 0.68f, 0.635f, 0.76f);
        scale(model.getChild("toes").getChild("box147"), 0.82f, 0.81f, 0.585f);
        scale(model.getChild("toes").getChild("box148"), 0.68f, 0.635f, 0.76f);
        scale(model.getChild("toes").getChild("box149"), 0.82f, 0.81f, 0.585f);
        scale(model.getChild("toes").getChild("box150"), 0.68f, 0.635f, 0.76f);
        scale(model.getChild("feet").getChild("box151"), 0.81f, 0.765f, 0.85f);
        scale(model.getChild("tack").getChild("box152"), 0.65375f, 0.63f, 0.693636f);
        scale(model.getChild("tack").getChild("box153"), 0.672727f, 0.585f, 0.684f);
        scale(model.getChild("tack").getChild("box154"), 0.688889f, 0.66f, 0.65375f);
        scale(model.getChild("tack").getChild("box155"), 0.678409f, 0.586667f, 0.68f);
        scale(model.getChild("tack").getChild("box156"), 0.7f, 0.755f, 0.705f);
        scale(model.getChild("tack").getChild("box157"), 0.5875f, 0.57f, 0.76375f);
        scale(model.getChild("tack").getChild("box158"), 0.87f, 0.711667f, 0.692f);
        scale(model.getChild("tack").getChild("box159"), 0.4425f, 0.51f, 0.70225f);
        scale(model.getChild("tack").getChild("box160"), 0.54f, 0.68375f, 0.78f);
        scale(model.getChild("tack").getChild("box161"), 0.33f, 0.576667f, 0.76f);
        scale(model.getChild("tack").getChild("box162"), 0.14f, 0.84f, 0.685f);
        scale(model.getChild("tack").getChild("box163"), 0.65f, 0.59f, 0.71f);
        scale(model.getChild("tack").getChild("box164"), 0.52f, 0.66f, 0.74f);
        scale(model.getChild("tack").getChild("box165"), 0.65f, 0.59f, 0.71f);
        scale(model.getChild("tack").getChild("box166"), 0.52f, 0.66f, 0.74f);
        scale(model.getChild("tack").getChild("box167"), 0.87f, 0.711667f, 0.692f);
        scale(model.getChild("tack").getChild("box168"), 0.4425f, 0.51f, 0.70225f);
        scale(model.getChild("tack").getChild("box169"), 0.54f, 0.68375f, 0.78f);
        scale(model.getChild("tack").getChild("box170"), 0.33f, 0.576667f, 0.76f);
        scale(model.getChild("tack").getChild("box171"), 0.14f, 0.84f, 0.685f);
        scale(model.getChild("tack").getChild("box172"), 0.65f, 0.59f, 0.71f);
        scale(model.getChild("tack").getChild("box173"), 0.52f, 0.66f, 0.74f);
        scale(model.getChild("tack").getChild("box174"), 0.65f, 0.59f, 0.71f);
        scale(model.getChild("tack").getChild("box175"), 0.52f, 0.66f, 0.74f);
        return new FlightSculpture(model,
            new Vector3f(4.1f, 14.32f, 2.54f),
            new Vector3f(12f, 0f, 0f),
            new Vector3f(0f, 15.55f, 6.32f),
            new Vector3f(2.54f, 7.82f, 0.92f),
            new Vector3f(0f, 10.48f, -5.1f), 1.92f);
    }

    static FlightSculpture bee() {
        var data = new ModelData();
        var root = data.getRoot();
        var trunk = root.addChild("trunk", ModelPartBuilder.create(), ModelTransform.NONE);
        var tail = root.addChild("tail", ModelPartBuilder.create(), ModelTransform.NONE);
        var head = root.addChild("head", ModelPartBuilder.create(), ModelTransform.NONE);
        var jaw = root.addChild("jaw", ModelPartBuilder.create(), ModelTransform.NONE);
        var sensorR = root.addChild("sensorR", ModelPartBuilder.create(), ModelTransform.NONE);
        var sensorL = root.addChild("sensorL", ModelPartBuilder.create(), ModelTransform.NONE);
        var forelegs = root.addChild("forelegs", ModelPartBuilder.create(), ModelTransform.NONE);
        var feet = root.addChild("feet", ModelPartBuilder.create(), ModelTransform.NONE);
        var hindlegs = root.addChild("hindlegs", ModelPartBuilder.create(), ModelTransform.NONE);
        var wing = root.addChild("wing", ModelPartBuilder.create(), ModelTransform.NONE);
        var rearWing = root.addChild("rearWing", ModelPartBuilder.create(), ModelTransform.NONE);
        var tack = root.addChild("tack", ModelPartBuilder.create(), ModelTransform.NONE);
        trunk.addChild("box0", ModelPartBuilder.create().uv(0, 0).cuboid(-9.0f, -7.5f, -8.0f, 18, 15, 16),
            ModelTransform.of(0f, -12.25f, -0.44f, -0.087266f, -0.0f, -0.0f));
        trunk.addChild("box1", ModelPartBuilder.create().uv(178, 0).cuboid(-9.5f, -7.5f, -4.0f, 19, 15, 8),
            ModelTransform.of(0f, -13f, -4.15f, 0.139626f, -0.0f, -0.0f));
        trunk.addChild("box2", ModelPartBuilder.create().uv(278, 0).cuboid(-8.0f, -6.0f, -3.5f, 16, 12, 7),
            ModelTransform.of(0f, -11.7f, -5.73f, 0.226893f, -0.0f, -0.0f));
        trunk.addChild("box3", ModelPartBuilder.create().uv(0, 31).cuboid(-1.0f, -5.0f, -1.5f, 2, 10, 3),
            ModelTransform.of(-6.04f, -12.02f, -1.59f, 0.226893f, -0.0f, -0.244346f));
        trunk.addChild("box4", ModelPartBuilder.create().uv(0, 31).cuboid(-1.0f, -5.0f, -1.5f, 2, 10, 3),
            ModelTransform.of(6.04f, -12.02f, -1.59f, 0.226893f, -0.0f, 0.244346f));
        trunk.addChild("box5", ModelPartBuilder.create().uv(98, 31).cuboid(-1.0f, -4.5f, -1.5f, 2, 9, 3),
            ModelTransform.of(-6.04f, -12.58f, -2.93f, 0.226893f, -0.0f, -0.244346f));
        trunk.addChild("box6", ModelPartBuilder.create().uv(98, 31).cuboid(-1.0f, -4.5f, -1.5f, 2, 9, 3),
            ModelTransform.of(6.04f, -12.58f, -2.93f, 0.226893f, -0.0f, 0.244346f));
        trunk.addChild("box7", ModelPartBuilder.create().uv(182, 31).cuboid(-1.0f, -4.0f, -1.5f, 2, 8, 3),
            ModelTransform.of(-6.04f, -12.02f, -4.27f, 0.226893f, -0.0f, -0.244346f));
        trunk.addChild("box8", ModelPartBuilder.create().uv(182, 31).cuboid(-1.0f, -4.0f, -1.5f, 2, 8, 3),
            ModelTransform.of(6.04f, -12.02f, -4.27f, 0.226893f, -0.0f, 0.244346f));
        trunk.addChild("box9", ModelPartBuilder.create().uv(192, 31).cuboid(-1.0f, -4.0f, -1.5f, 2, 8, 3),
            ModelTransform.of(-6.04f, -12.58f, -5.61f, 0.226893f, -0.0f, -0.244346f));
        trunk.addChild("box10", ModelPartBuilder.create().uv(192, 31).cuboid(-1.0f, -4.0f, -1.5f, 2, 8, 3),
            ModelTransform.of(6.04f, -12.58f, -5.61f, 0.226893f, -0.0f, 0.244346f));
        tail.addChild("box11", ModelPartBuilder.create().uv(366, 0).cuboid(-8.5f, -6.5f, -2.0f, 17, 13, 4),
            ModelTransform.of(0f, 0.0f, 1.2f, 0.05236f, -0.0f, -0.0f));
        tail.addChild("box12", ModelPartBuilder.create().uv(324, 0).cuboid(-8.5f, -7.0f, -2.0f, 17, 14, 4),
            ModelTransform.of(0f, 0.244027f, 3.63f, 0.05236f, -0.0f, -0.0f));
        tail.addChild("box13", ModelPartBuilder.create().uv(408, 0).cuboid(-8.0f, -6.5f, -2.0f, 16, 13, 4),
            ModelTransform.of(0f, 0.263696f, 6.06f, 0.05236f, -0.0f, -0.0f));
        tail.addChild("box14", ModelPartBuilder.create().uv(470, 0).cuboid(-6.5f, -5.5f, -2.0f, 13, 11, 4),
            ModelTransform.of(0f, 0.040925f, 8.49f, 0.05236f, -0.0f, -0.0f));
        tail.addChild("box15", ModelPartBuilder.create().uv(10, 31).cuboid(-5.0f, -4.5f, -2.0f, 10, 9, 4),
            ModelTransform.of(0f, -0.219473f, 10.92f, 0.05236f, -0.0f, -0.0f));
        tail.addChild("box16", ModelPartBuilder.create().uv(286, 31).cuboid(-2.5f, -2.5f, -2.0f, 5, 5, 4),
            ModelTransform.of(0f, -0.31f, 12.29f, 0.139626f, -0.0f, -0.0f));
        tail.addChild("box17", ModelPartBuilder.create().uv(34, 44).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(0f, -0.55f, 14.15f, 0.15708f, -0.0f, -0.0f));
        head.addChild("box18", ModelPartBuilder.create().uv(232, 0).cuboid(-7.0f, -6.0f, -4.5f, 14, 12, 9),
            ModelTransform.of(0f, -0.11f, -2.03f, 0.0f, -0.0f, -0.0f));
        head.addChild("box19", ModelPartBuilder.create().uv(372, 31).cuboid(-3.0f, -2.5f, -1.5f, 6, 5, 3),
            ModelTransform.of(0f, 1.01f, -4.59f, 0.0f, -0.0f, -0.0f));
        head.addChild("box20", ModelPartBuilder.create().uv(224, 31).cuboid(-2.5f, -3.5f, -1.5f, 5, 7, 3),
            ModelTransform.of(-3.36f, -0.36f, -4.22f, 0.0f, 0.139626f, -0.0f));
        head.addChild("box21", ModelPartBuilder.create().uv(224, 31).cuboid(-2.5f, -3.5f, -1.5f, 5, 7, 3),
            ModelTransform.of(3.36f, -0.36f, -4.22f, 0.0f, -0.139626f, -0.0f));
        head.addChild("box22", ModelPartBuilder.create().uv(240, 31).cuboid(-1.0f, -3.0f, -2.0f, 2, 6, 4),
            ModelTransform.of(-4.41f, -0.39f, -2.86f, 0.0f, 0.139626f, -0.0f));
        head.addChild("box23", ModelPartBuilder.create().uv(240, 31).cuboid(-1.0f, -3.0f, -2.0f, 2, 6, 4),
            ModelTransform.of(4.41f, -0.39f, -2.86f, 0.0f, -0.139626f, -0.0f));
        head.addChild("box24", ModelPartBuilder.create().uv(450, 31).cuboid(-2.5f, -1.0f, -2.5f, 5, 2, 5),
            ModelTransform.of(-3.05f, -3.02f, -3.57f, 0.122173f, -0.05236f, -0.15708f));
        head.addChild("box25", ModelPartBuilder.create().uv(450, 31).cuboid(-2.5f, -1.0f, -2.5f, 5, 2, 5),
            ModelTransform.of(3.05f, -3.02f, -3.57f, 0.122173f, 0.05236f, 0.15708f));
        jaw.addChild("box26", ModelPartBuilder.create().uv(44, 44).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(-1.12f, 2.43f, -5.53f, 0.331613f, -0.122173f, 0.174533f));
        jaw.addChild("box27", ModelPartBuilder.create().uv(44, 44).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(1.12f, 2.43f, -5.53f, 0.331613f, 0.122173f, -0.174533f));
        jaw.addChild("box28", ModelPartBuilder.create().uv(164, 44).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(-0.85f, 2.96f, -6.24f, 0.349066f, -0.122173f, 0.331613f));
        jaw.addChild("box29", ModelPartBuilder.create().uv(164, 44).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(0.85f, 2.96f, -6.24f, 0.349066f, 0.122173f, -0.331613f));
        sensorR.addChild("box30", ModelPartBuilder.create().uv(22, 44).cuboid(-0.5f, -2.5f, -0.5f, 1, 5, 1),
            ModelTransform.of(-2.11f, -4.84f, -2.03f, 0.314159f, -0.0f, -0.314159f));
        sensorL.addChild("box31", ModelPartBuilder.create().uv(22, 44).cuboid(-0.5f, -2.5f, -0.5f, 1, 5, 1),
            ModelTransform.of(2.11f, -4.84f, -2.03f, 0.314159f, -0.0f, 0.314159f));
        sensorR.addChild("box32", ModelPartBuilder.create().uv(470, 31).cuboid(-0.5f, -0.5f, -3.0f, 1, 1, 6),
            ModelTransform.of(-3.11f, -6.62f, -3.52f, -0.191986f, 0.331613f, -0.0f));
        sensorL.addChild("box33", ModelPartBuilder.create().uv(470, 31).cuboid(-0.5f, -0.5f, -3.0f, 1, 1, 6),
            ModelTransform.of(3.11f, -6.62f, -3.52f, -0.191986f, -0.331613f, -0.0f));
        sensorR.addChild("box34", ModelPartBuilder.create().uv(110, 44).cuboid(-1.0f, -1.0f, -1.0f, 2, 2, 2),
            ModelTransform.of(-3.65f, -6.93f, -5.05f, 0.0f, -0.0f, -0.0f));
        sensorL.addChild("box35", ModelPartBuilder.create().uv(110, 44).cuboid(-1.0f, -1.0f, -1.0f, 2, 2, 2),
            ModelTransform.of(3.65f, -6.93f, -5.05f, 0.0f, -0.0f, -0.0f));
        head.addChild("box36", ModelPartBuilder.create().uv(390, 31).cuboid(-2.5f, -1.5f, -2.5f, 5, 3, 5),
            ModelTransform.of(0f, -3.88f, -2.73f, 0.10472f, -0.0f, -0.0f));
        forelegs.addChild("box37", ModelPartBuilder.create().uv(304, 31).cuboid(-1.5f, -1.5f, -3.0f, 3, 3, 6),
            ModelTransform.of(1.01f, 0.665f, -3.455f, 0.654382f, -1.670465f, -0.0f));
        forelegs.addChild("box38", ModelPartBuilder.create().uv(410, 31).cuboid(-1.0f, -1.0f, -3.0f, 2, 2, 6),
            ModelTransform.of(2.745f, 3.34f, -2.83f, 1.239931f, -2.706407f, -0.0f));
        forelegs.addChild("box39", ModelPartBuilder.create().uv(54, 44).cuboid(-1.0f, -0.5f, -2.0f, 2, 1, 4),
            ModelTransform.of(3.04f, 5.36f, -3.11f, -0.15708f, -0.0f, -0.0f));
        feet.addChild("box40", ModelPartBuilder.create().uv(304, 31).cuboid(-1.5f, -1.5f, -3.0f, 3, 3, 6),
            ModelTransform.of(1.01f, 0.665f, -0.165f, 0.654382f, -1.670465f, -0.0f));
        feet.addChild("box41", ModelPartBuilder.create().uv(410, 31).cuboid(-1.0f, -1.0f, -3.0f, 2, 2, 6),
            ModelTransform.of(2.745f, 3.34f, 0.46f, 1.239931f, -2.706407f, -0.0f));
        feet.addChild("box42", ModelPartBuilder.create().uv(54, 44).cuboid(-1.0f, -0.5f, -2.0f, 2, 1, 4),
            ModelTransform.of(3.04f, 5.36f, 0.18f, -0.15708f, -0.0f, -0.0f));
        hindlegs.addChild("box43", ModelPartBuilder.create().uv(304, 31).cuboid(-1.5f, -1.5f, -3.0f, 3, 3, 6),
            ModelTransform.of(1.01f, 0.665f, 3.125f, 0.654382f, -1.670465f, -0.0f));
        hindlegs.addChild("box44", ModelPartBuilder.create().uv(410, 31).cuboid(-1.0f, -1.0f, -3.0f, 2, 2, 6),
            ModelTransform.of(2.745f, 3.34f, 3.75f, 1.239931f, -2.706407f, -0.0f));
        hindlegs.addChild("box45", ModelPartBuilder.create().uv(54, 44).cuboid(-1.0f, -0.5f, -2.0f, 2, 1, 4),
            ModelTransform.of(3.04f, 5.36f, 3.47f, -0.15708f, -0.0f, -0.0f));
        hindlegs.addChild("box46", ModelPartBuilder.create().uv(322, 31).cuboid(-2.0f, -2.5f, -2.0f, 4, 5, 4),
            ModelTransform.of(3.4f, 3.42f, 3.97f, 0.261799f, -0.0f, -0.0f));
        hindlegs.addChild("box47", ModelPartBuilder.create().uv(484, 31).cuboid(-1.0f, -2.0f, -1.5f, 2, 4, 3),
            ModelTransform.of(4.32f, 3.4f, 3.79f, 0.226893f, -0.0f, -0.0f));
        wing.addChild("box48", ModelPartBuilder.create().uv(66, 44).cuboid(-2.5f, -0.5f, -2.0f, 5, 1, 4),
            ModelTransform.of(1.58f, 0f, 0.0f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box49", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(1.58f, 0f, 1.2397f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box50", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(1.58f, 0f, -1.2397f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box51", ModelPartBuilder.create().uv(426, 31).cuboid(-2.5f, -0.5f, -3.5f, 5, 1, 7),
            ModelTransform.of(4.76f, 0f, 0.68f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box52", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(4.76f, 0f, 2.8605f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box53", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(4.76f, 0f, -1.5005f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box54", ModelPartBuilder.create().uv(252, 31).cuboid(-2.5f, -0.5f, -4.5f, 5, 1, 9),
            ModelTransform.of(7.94f, 0f, 1.36f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box55", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(7.94f, 0f, 4.3784f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box56", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(7.94f, 0f, -1.6584f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box57", ModelPartBuilder.create().uv(108, 31).cuboid(-2.5f, -0.5f, -5.5f, 5, 1, 11),
            ModelTransform.of(11.12f, 0f, 2.04f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box58", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(11.12f, 0f, 5.5092f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box59", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(11.12f, 0f, -1.4292f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box60", ModelPartBuilder.create().uv(252, 31).cuboid(-2.5f, -0.5f, -4.5f, 5, 1, 9),
            ModelTransform.of(14.3f, 0f, 2.72f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box61", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(14.3f, 0f, 5.7531f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box62", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(14.3f, 0f, -0.3131f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box63", ModelPartBuilder.create().uv(0, 44).cuboid(-2.5f, -0.5f, -3.0f, 5, 1, 6),
            ModelTransform.of(17.48f, 0f, 3.4f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box64", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(17.48f, 0f, 5.3453f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box65", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(17.48f, 0f, 1.4547f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box66", ModelPartBuilder.create().uv(68, 0).cuboid(-0.5f, -0.5f, -14.5f, 1, 1, 29),
            ModelTransform.of(9.24f, -0.1f, 1.92f, -0.0f, -1.775673f, -0.0f));
        rearWing.addChild("box67", ModelPartBuilder.create().uv(66, 44).cuboid(-2.5f, -0.5f, -2.0f, 5, 1, 4),
            ModelTransform.of(1.58f, 0f, 0.0f, 0.0f, -0.0f, -0.0f));
        rearWing.addChild("box68", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(1.58f, 0f, 1.1956f, 0.0f, -0.0f, -0.0f));
        rearWing.addChild("box69", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(1.58f, 0f, -1.1956f, 0.0f, -0.0f, -0.0f));
        rearWing.addChild("box70", ModelPartBuilder.create().uv(426, 31).cuboid(-2.5f, -0.5f, -3.5f, 5, 1, 7),
            ModelTransform.of(4.76f, 0f, 0.68f, 0.0f, -0.0f, -0.0f));
        rearWing.addChild("box71", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(4.76f, 0f, 2.9879f, 0.0f, -0.0f, -0.0f));
        rearWing.addChild("box72", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(4.76f, 0f, -1.6279f, 0.0f, -0.0f, -0.0f));
        rearWing.addChild("box73", ModelPartBuilder.create().uv(252, 31).cuboid(-2.5f, -0.5f, -4.5f, 5, 1, 9),
            ModelTransform.of(7.94f, 0f, 1.36f, 0.0f, -0.0f, -0.0f));
        rearWing.addChild("box74", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(7.94f, 0f, 4.2559f, 0.0f, -0.0f, -0.0f));
        rearWing.addChild("box75", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(7.94f, 0f, -1.5359f, 0.0f, -0.0f, -0.0f));
        rearWing.addChild("box76", ModelPartBuilder.create().uv(426, 31).cuboid(-2.5f, -0.5f, -3.5f, 5, 1, 7),
            ModelTransform.of(11.12f, 0f, 2.04f, 0.0f, -0.0f, -0.0f));
        rearWing.addChild("box77", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(11.12f, 0f, 4.2597f, 0.0f, -0.0f, -0.0f));
        rearWing.addChild("box78", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(11.12f, 0f, -0.1797f, 0.0f, -0.0f, -0.0f));
        rearWing.addChild("box79", ModelPartBuilder.create().uv(66, 44).cuboid(-2.5f, -0.5f, -2.0f, 5, 1, 4),
            ModelTransform.of(14.3f, 0f, 2.72f, 0.0f, -0.0f, -0.0f));
        rearWing.addChild("box80", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(14.3f, 0f, 3.9499f, 0.0f, -0.0f, -0.0f));
        rearWing.addChild("box81", ModelPartBuilder.create().uv(168, 44).cuboid(-2.5f, -0.5f, -0.5f, 5, 1, 1),
            ModelTransform.of(14.3f, 0f, 1.4901f, 0.0f, -0.0f, -0.0f));
        rearWing.addChild("box82", ModelPartBuilder.create().uv(128, 0).cuboid(-0.5f, -0.5f, -12.0f, 1, 1, 24),
            ModelTransform.of(7.7f, -0.1f, 1.6f, -0.0f, -1.775673f, -0.0f));
        tack.addChild("box83", ModelPartBuilder.create().uv(38, 31).cuboid(-9.5f, -1.0f, -5.5f, 19, 2, 11),
            ModelTransform.of(0f, -17.14f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box84", ModelPartBuilder.create().uv(140, 31).cuboid(-5.5f, -1.0f, -5.0f, 11, 2, 10),
            ModelTransform.of(0f, -17.68f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box85", ModelPartBuilder.create().uv(338, 31).cuboid(-4.5f, -0.5f, -4.0f, 9, 1, 8),
            ModelTransform.of(0f, -18.15f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box86", ModelPartBuilder.create().uv(84, 44).cuboid(-5.5f, -1.5f, -1.0f, 11, 3, 2),
            ModelTransform.of(0f, -18.65f, 2.88f, -0.244346f, -0.0f, -0.0f));
        tack.addChild("box87", ModelPartBuilder.create().uv(118, 44).cuboid(-4.5f, -1.0f, -1.0f, 9, 2, 2),
            ModelTransform.of(0f, -18.61f, -2.79f, 0.244346f, -0.0f, -0.0f));
        tack.addChild("box88", ModelPartBuilder.create().uv(146, 44).cuboid(-2.0f, -0.5f, -1.0f, 4, 1, 2),
            ModelTransform.of(0f, -19.22f, -2.93f, 0.244346f, -0.0f, -0.0f));
        tack.addChild("box89", ModelPartBuilder.create().uv(448, 0).cuboid(-0.5f, -3.0f, -5.0f, 1, 6, 10),
            ModelTransform.of(-5.93f, -15.76f, 0f, 0.0f, -0.0f, 0.087266f));
        tack.addChild("box90", ModelPartBuilder.create().uv(202, 31).cuboid(-0.5f, -0.5f, -5.0f, 1, 1, 10),
            ModelTransform.of(-6.38f, -14.03f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box91", ModelPartBuilder.create().uv(280, 31).cuboid(-0.5f, -4.0f, -1.0f, 1, 8, 2),
            ModelTransform.of(-6.47f, -14.92f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box92", ModelPartBuilder.create().uv(26, 44).cuboid(-0.5f, -1.5f, -1.5f, 1, 3, 3),
            ModelTransform.of(-6.78f, -14.32f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box93", ModelPartBuilder.create().uv(158, 44).cuboid(-0.5f, -0.5f, -1.0f, 1, 1, 2),
            ModelTransform.of(-6.96f, -14.32f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box94", ModelPartBuilder.create().uv(140, 44).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2),
            ModelTransform.of(-3.21f, -18.86f, 2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box95", ModelPartBuilder.create().uv(180, 44).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(-6.4f, -16.91f, 2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box96", ModelPartBuilder.create().uv(140, 44).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2),
            ModelTransform.of(-3.21f, -18.86f, -2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box97", ModelPartBuilder.create().uv(180, 44).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(-6.4f, -16.91f, -2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box98", ModelPartBuilder.create().uv(448, 0).cuboid(-0.5f, -3.0f, -5.0f, 1, 6, 10),
            ModelTransform.of(5.93f, -15.76f, 0f, 0.0f, -0.0f, -0.087266f));
        tack.addChild("box99", ModelPartBuilder.create().uv(202, 31).cuboid(-0.5f, -0.5f, -5.0f, 1, 1, 10),
            ModelTransform.of(6.38f, -14.03f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box100", ModelPartBuilder.create().uv(280, 31).cuboid(-0.5f, -4.0f, -1.0f, 1, 8, 2),
            ModelTransform.of(6.47f, -14.92f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box101", ModelPartBuilder.create().uv(26, 44).cuboid(-0.5f, -1.5f, -1.5f, 1, 3, 3),
            ModelTransform.of(6.78f, -14.32f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box102", ModelPartBuilder.create().uv(158, 44).cuboid(-0.5f, -0.5f, -1.0f, 1, 1, 2),
            ModelTransform.of(6.96f, -14.32f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box103", ModelPartBuilder.create().uv(140, 44).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2),
            ModelTransform.of(3.21f, -18.86f, 2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box104", ModelPartBuilder.create().uv(180, 44).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(6.4f, -16.91f, 2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box105", ModelPartBuilder.create().uv(140, 44).cuboid(-0.5f, -1.0f, -1.0f, 1, 2, 2),
            ModelTransform.of(3.21f, -18.86f, -2.93f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box106", ModelPartBuilder.create().uv(180, 44).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(6.4f, -16.91f, -2.93f, 0.0f, -0.0f, -0.0f));
        var model = TexturedModelData.of(data, 512, 512).createModel();
        scale(model.getChild("trunk").getChild("box0"), 0.652778f, 0.682f, 0.66375f);
        scale(model.getChild("trunk").getChild("box1"), 0.661053f, 0.651333f, 0.7075f);
        scale(model.getChild("trunk").getChild("box2"), 0.6725f, 0.665833f, 0.645714f);
        scale(model.getChild("trunk").getChild("box3"), 0.755f, 0.657f, 0.563333f);
        scale(model.getChild("trunk").getChild("box4"), 0.755f, 0.657f, 0.563333f);
        scale(model.getChild("trunk").getChild("box5"), 0.755f, 0.672222f, 0.563333f);
        scale(model.getChild("trunk").getChild("box6"), 0.755f, 0.672222f, 0.563333f);
        scale(model.getChild("trunk").getChild("box7"), 0.755f, 0.69125f, 0.563333f);
        scale(model.getChild("trunk").getChild("box8"), 0.755f, 0.69125f, 0.563333f);
        scale(model.getChild("trunk").getChild("box9"), 0.755f, 0.62625f, 0.563333f);
        scale(model.getChild("trunk").getChild("box10"), 0.755f, 0.62625f, 0.563333f);
        scale(model.getChild("tail").getChild("box11"), 0.658824f, 0.677692f, 0.69f);
        scale(model.getChild("tail").getChild("box12"), 0.674706f, 0.655f, 0.69f);
        scale(model.getChild("tail").getChild("box13"), 0.663125f, 0.654615f, 0.69f);
        scale(model.getChild("tail").getChild("box14"), 0.687692f, 0.65f, 0.69f);
        scale(model.getChild("tail").getChild("box15"), 0.676f, 0.635556f, 0.69f);
        scale(model.getChild("tail").getChild("box16"), 0.668f, 0.684f, 0.6025f);
        scale(model.getChild("tail").getChild("box17"), 0.69f, 0.595f, 0.743333f);
        scale(model.getChild("head").getChild("box18"), 0.672857f, 0.644167f, 0.635556f);
        scale(model.getChild("head").getChild("box19"), 0.671667f, 0.648f, 0.556667f);
        scale(model.getChild("head").getChild("box20"), 0.606f, 0.67f, 0.756667f);
        scale(model.getChild("head").getChild("box21"), 0.606f, 0.67f, 0.756667f);
        scale(model.getChild("head").getChild("box22"), 0.565f, 0.651667f, 0.61f);
        scale(model.getChild("head").getChild("box23"), 0.565f, 0.651667f, 0.61f);
        scale(model.getChild("head").getChild("box24"), 0.706f, 0.705f, 0.606f);
        scale(model.getChild("head").getChild("box25"), 0.706f, 0.705f, 0.606f);
        scale(model.getChild("jaw").getChild("box26"), 0.755f, 0.655f, 0.603333f);
        scale(model.getChild("jaw").getChild("box27"), 0.755f, 0.655f, 0.603333f);
        scale(model.getChild("jaw").getChild("box28"), 0.7f, 0.87f, 0.78f);
        scale(model.getChild("jaw").getChild("box29"), 0.7f, 0.87f, 0.78f);
        scale(model.getChild("sensorR").getChild("box30"), 0.94f, 0.718f, 0.98f);
        scale(model.getChild("sensorL").getChild("box31"), 0.94f, 0.718f, 0.98f);
        scale(model.getChild("sensorR").getChild("box32"), 0.87f, 0.94f, 0.621667f);
        scale(model.getChild("sensorL").getChild("box33"), 0.87f, 0.94f, 0.621667f);
        scale(model.getChild("sensorR").getChild("box34"), 0.615f, 0.64f, 0.73f);
        scale(model.getChild("sensorL").getChild("box35"), 0.615f, 0.64f, 0.73f);
        scale(model.getChild("head").getChild("box36"), 0.656f, 0.58f, 0.642f);
        scale(model.getChild("forelegs").getChild("box37"), 0.573333f, 0.613333f, 0.684434f);
        scale(model.getChild("forelegs").getChild("box38"), 0.555f, 0.595f, 0.674983f);
        scale(model.getChild("forelegs").getChild("box39"), 0.6f, 0.98f, 0.6725f);
        scale(model.getChild("feet").getChild("box40"), 0.573333f, 0.613333f, 0.684434f);
        scale(model.getChild("feet").getChild("box41"), 0.555f, 0.595f, 0.674983f);
        scale(model.getChild("feet").getChild("box42"), 0.6f, 0.98f, 0.6725f);
        scale(model.getChild("hindlegs").getChild("box43"), 0.573333f, 0.613333f, 0.684434f);
        scale(model.getChild("hindlegs").getChild("box44"), 0.555f, 0.595f, 0.674983f);
        scale(model.getChild("hindlegs").getChild("box45"), 0.6f, 0.98f, 0.6725f);
        scale(model.getChild("hindlegs").getChild("box46"), 0.6625f, 0.662f, 0.715f);
        scale(model.getChild("hindlegs").getChild("box47"), 0.68f, 0.6825f, 0.736667f);
        scale(model.getChild("wing").getChild("box48"), 0.636f, 0.24f, 0.6325f);
        scale(model.getChild("wing").getChild("box49"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("wing").getChild("box50"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("wing").getChild("box51"), 0.636f, 0.24f, 0.635714f);
        scale(model.getChild("wing").getChild("box52"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("wing").getChild("box53"), 0.6485f, 0.4525f, 0.34f);
        scale(model.getChild("wing").getChild("box54"), 0.636f, 0.24f, 0.684444f);
        scale(model.getChild("wing").getChild("box55"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("wing").getChild("box56"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("wing").getChild("box57"), 0.636f, 0.24f, 0.643636f);
        scale(model.getChild("wing").getChild("box58"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("wing").getChild("box59"), 0.6485f, 0.4525f, 0.34f);
        scale(model.getChild("wing").getChild("box60"), 0.636f, 0.24f, 0.687778f);
        scale(model.getChild("wing").getChild("box61"), 0.6485f, 0.4525f, 0.34f);
        scale(model.getChild("wing").getChild("box62"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("wing").getChild("box63"), 0.636f, 0.24f, 0.661667f);
        scale(model.getChild("wing").getChild("box64"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("wing").getChild("box65"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("wing").getChild("box66"), 0.31f, 0.26f, 0.65706f);
        scale(model.getChild("rearWing").getChild("box67"), 0.636f, 0.24f, 0.61f);
        scale(model.getChild("rearWing").getChild("box68"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("rearWing").getChild("box69"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("rearWing").getChild("box70"), 0.636f, 0.24f, 0.672857f);
        scale(model.getChild("rearWing").getChild("box71"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("rearWing").getChild("box72"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("rearWing").getChild("box73"), 0.636f, 0.24f, 0.656667f);
        scale(model.getChild("rearWing").getChild("box74"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("rearWing").getChild("box75"), 0.6485f, 0.4525f, 0.4025f);
        scale(model.getChild("rearWing").getChild("box76"), 0.636f, 0.24f, 0.647143f);
        scale(model.getChild("rearWing").getChild("box77"), 0.6485f, 0.4525f, 0.465f);
        scale(model.getChild("rearWing").getChild("box78"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("rearWing").getChild("box79"), 0.636f, 0.24f, 0.6275f);
        scale(model.getChild("rearWing").getChild("box80"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("rearWing").getChild("box81"), 0.6485f, 0.39f, 0.34f);
        scale(model.getChild("rearWing").getChild("box82"), 0.31f, 0.26f, 0.662873f);
        scale(model.getChild("tack").getChild("box83"), 0.649474f, 0.63f, 0.693636f);
        scale(model.getChild("tack").getChild("box84"), 0.672727f, 0.585f, 0.684f);
        scale(model.getChild("tack").getChild("box85"), 0.688889f, 0.66f, 0.65375f);
        scale(model.getChild("tack").getChild("box86"), 0.678409f, 0.586667f, 0.68f);
        scale(model.getChild("tack").getChild("box87"), 0.7f, 0.755f, 0.705f);
        scale(model.getChild("tack").getChild("box88"), 0.5875f, 0.57f, 0.76375f);
        scale(model.getChild("tack").getChild("box89"), 0.87f, 0.711667f, 0.692f);
        scale(model.getChild("tack").getChild("box90"), 0.4425f, 0.51f, 0.70225f);
        scale(model.getChild("tack").getChild("box91"), 0.54f, 0.68375f, 0.78f);
        scale(model.getChild("tack").getChild("box92"), 0.33f, 0.576667f, 0.76f);
        scale(model.getChild("tack").getChild("box93"), 0.14f, 0.84f, 0.685f);
        scale(model.getChild("tack").getChild("box94"), 0.65f, 0.59f, 0.71f);
        scale(model.getChild("tack").getChild("box95"), 0.52f, 0.66f, 0.74f);
        scale(model.getChild("tack").getChild("box96"), 0.65f, 0.59f, 0.71f);
        scale(model.getChild("tack").getChild("box97"), 0.52f, 0.66f, 0.74f);
        scale(model.getChild("tack").getChild("box98"), 0.87f, 0.711667f, 0.692f);
        scale(model.getChild("tack").getChild("box99"), 0.4425f, 0.51f, 0.70225f);
        scale(model.getChild("tack").getChild("box100"), 0.54f, 0.68375f, 0.78f);
        scale(model.getChild("tack").getChild("box101"), 0.33f, 0.576667f, 0.76f);
        scale(model.getChild("tack").getChild("box102"), 0.14f, 0.84f, 0.685f);
        scale(model.getChild("tack").getChild("box103"), 0.65f, 0.59f, 0.71f);
        scale(model.getChild("tack").getChild("box104"), 0.52f, 0.66f, 0.74f);
        scale(model.getChild("tack").getChild("box105"), 0.65f, 0.59f, 0.71f);
        scale(model.getChild("tack").getChild("box106"), 0.52f, 0.66f, 0.74f);
        return new FlightSculpture(model,
            new Vector3f(4.52f, 16.5f, 2.11f),
            new Vector3f(0f, 0f, 0f),
            new Vector3f(0f, 12.53f, 5.97f),
            new Vector3f(4.37f, 8.79f, 0.24f),
            new Vector3f(0f, 11.51f, -3.3f), 0.4f);
    }

    static FlightSculpture allay() {
        var data = new ModelData();
        var root = data.getRoot();
        var trunk = root.addChild("trunk", ModelPartBuilder.create(), ModelTransform.NONE);
        var glow = root.addChild("glow", ModelPartBuilder.create(), ModelTransform.NONE);
        var head = root.addChild("head", ModelPartBuilder.create(), ModelTransform.NONE);
        var eyes = root.addChild("eyes", ModelPartBuilder.create(), ModelTransform.NONE);
        var pupils = root.addChild("pupils", ModelPartBuilder.create(), ModelTransform.NONE);
        var feet = root.addChild("feet", ModelPartBuilder.create(), ModelTransform.NONE);
        var hands = root.addChild("hands", ModelPartBuilder.create(), ModelTransform.NONE);
        var tail = root.addChild("tail", ModelPartBuilder.create(), ModelTransform.NONE);
        var wing = root.addChild("wing", ModelPartBuilder.create(), ModelTransform.NONE);
        var tip = root.addChild("tip", ModelPartBuilder.create(), ModelTransform.NONE);
        var halo = root.addChild("halo", ModelPartBuilder.create(), ModelTransform.NONE);
        var tack = root.addChild("tack", ModelPartBuilder.create(), ModelTransform.NONE);
        trunk.addChild("box0", ModelPartBuilder.create().uv(94, 0).cuboid(-6.0f, -5.5f, -4.5f, 12, 11, 9),
            ModelTransform.of(0f, -13.59f, 0f, 0.0f, -0.0f, -0.0f));
        trunk.addChild("box1", ModelPartBuilder.create().uv(450, 0).cuboid(-7.0f, -2.0f, -5.0f, 14, 4, 10),
            ModelTransform.of(0f, -16.03f, 0f, 0.0f, -0.0f, -0.0f));
        trunk.addChild("box2", ModelPartBuilder.create().uv(452, 25).cuboid(-6.0f, -1.0f, -4.5f, 12, 2, 9),
            ModelTransform.of(0f, -11.71f, 0f, 0.0f, -0.0f, -0.0f));
        trunk.addChild("box3", ModelPartBuilder.create().uv(60, 55).cuboid(-2.0f, -1.5f, -0.5f, 4, 3, 1),
            ModelTransform.of(0f, -11.74f, -3.2f, 0.0f, -0.0f, -0.0f));
        trunk.addChild("box4", ModelPartBuilder.create().uv(88, 55).cuboid(-1.0f, -1.0f, -0.5f, 2, 2, 1),
            ModelTransform.of(0f, -11.74f, -3.55f, 0.0f, -0.0f, -0.785398f));
        trunk.addChild("box5", ModelPartBuilder.create().uv(104, 39).cuboid(-1.5f, -4.0f, -0.5f, 3, 8, 1),
            ModelTransform.of(-2.09f, -15.26f, -3.23f, 0.0f, -0.0f, -0.506145f));
        trunk.addChild("box6", ModelPartBuilder.create().uv(104, 39).cuboid(-1.5f, -4.0f, -0.5f, 3, 8, 1),
            ModelTransform.of(2.09f, -15.26f, -3.23f, 0.0f, -0.0f, 0.506145f));
        trunk.addChild("box7", ModelPartBuilder.create().uv(112, 39).cuboid(-0.5f, -4.0f, -0.5f, 1, 8, 1),
            ModelTransform.of(-1.56f, -15.62f, -3.81f, 0.0f, -0.0f, -0.506145f));
        trunk.addChild("box8", ModelPartBuilder.create().uv(112, 39).cuboid(-0.5f, -4.0f, -0.5f, 1, 8, 1),
            ModelTransform.of(1.56f, -15.62f, -3.81f, 0.0f, -0.0f, 0.506145f));
        trunk.addChild("box9", ModelPartBuilder.create().uv(110, 25).cuboid(-2.5f, -1.5f, -5.0f, 5, 3, 10),
            ModelTransform.of(-4.07f, -16.29f, -0.12f, 0.0f, -0.0f, -0.296706f));
        trunk.addChild("box10", ModelPartBuilder.create().uv(110, 25).cuboid(-2.5f, -1.5f, -5.0f, 5, 3, 10),
            ModelTransform.of(4.07f, -16.29f, -0.12f, 0.0f, -0.0f, 0.296706f));
        trunk.addChild("box11", ModelPartBuilder.create().uv(0, 39).cuboid(-2.5f, -0.5f, -5.0f, 5, 1, 10),
            ModelTransform.of(-4.45f, -15.54f, -0.16f, 0.0f, -0.0f, -0.296706f));
        trunk.addChild("box12", ModelPartBuilder.create().uv(0, 39).cuboid(-2.5f, -0.5f, -5.0f, 5, 1, 10),
            ModelTransform.of(4.45f, -15.54f, -0.16f, 0.0f, -0.0f, 0.296706f));
        glow.addChild("box13", ModelPartBuilder.create().uv(94, 55).cuboid(-1.0f, -1.0f, -0.5f, 2, 2, 1),
            ModelTransform.of(0f, -14.05f, -4.09f, 0.0f, -0.0f, -0.785398f));
        head.addChild("box14", ModelPartBuilder.create().uv(346, 0).cuboid(-4.5f, -4.0f, -4.0f, 9, 8, 8),
            ModelTransform.of(0f, -1.3f, -0.24f, 0.0f, -0.0f, -0.0f));
        head.addChild("box15", ModelPartBuilder.create().uv(140, 25).cuboid(-5.0f, -3.5f, -3.0f, 10, 7, 6),
            ModelTransform.of(0f, -1.93f, 2.78f, -0.261799f, -0.0f, -0.0f));
        head.addChild("box16", ModelPartBuilder.create().uv(0, 25).cuboid(-5.5f, -1.0f, -6.0f, 11, 2, 12),
            ModelTransform.of(0f, -4.07f, 0.34f, -0.069813f, -0.0f, -0.0f));
        head.addChild("box17", ModelPartBuilder.create().uv(336, 39).cuboid(-3.0f, -1.0f, -1.5f, 6, 2, 3),
            ModelTransform.of(0f, -4.13f, -3.14f, 0.087266f, -0.0f, -0.0f));
        head.addChild("box18", ModelPartBuilder.create().uv(222, 0).cuboid(-1.5f, -4.0f, -5.0f, 3, 8, 10),
            ModelTransform.of(-3.32f, -1.21f, -0.28f, 0.0f, -0.0f, 0.139626f));
        head.addChild("box19", ModelPartBuilder.create().uv(222, 0).cuboid(-1.5f, -4.0f, -5.0f, 3, 8, 10),
            ModelTransform.of(3.32f, -1.21f, -0.28f, 0.0f, -0.0f, -0.139626f));
        head.addChild("box20", ModelPartBuilder.create().uv(168, 39).cuboid(-0.5f, -3.5f, -0.5f, 1, 7, 1),
            ModelTransform.of(-2.86f, -1.33f, -3.57f, 0.0f, -0.0f, 0.15708f));
        head.addChild("box21", ModelPartBuilder.create().uv(168, 39).cuboid(-0.5f, -3.5f, -0.5f, 1, 7, 1),
            ModelTransform.of(2.86f, -1.33f, -3.57f, 0.0f, -0.0f, -0.15708f));
        head.addChild("box22", ModelPartBuilder.create().uv(150, 55).cuboid(-2.0f, -0.5f, -0.5f, 4, 1, 1),
            ModelTransform.of(-2.23f, -3.52f, -3.94f, 0.0f, -0.0f, -0.401426f));
        head.addChild("box23", ModelPartBuilder.create().uv(150, 55).cuboid(-2.0f, -0.5f, -0.5f, 4, 1, 1),
            ModelTransform.of(2.23f, -3.52f, -3.94f, 0.0f, -0.0f, 0.401426f));
        head.addChild("box24", ModelPartBuilder.create().uv(354, 39).cuboid(-0.5f, -2.0f, -0.5f, 1, 4, 1),
            ModelTransform.of(-3.29f, -0.08f, -3.93f, 0.0f, -0.0f, 0.15708f));
        head.addChild("box25", ModelPartBuilder.create().uv(354, 39).cuboid(-0.5f, -2.0f, -0.5f, 1, 4, 1),
            ModelTransform.of(3.29f, -0.08f, -3.93f, 0.0f, -0.0f, -0.15708f));
        head.addChild("box26", ModelPartBuilder.create().uv(100, 55).cuboid(-1.0f, -1.0f, -0.5f, 2, 2, 1),
            ModelTransform.of(0f, -3.69f, -4.29f, 0.0f, -0.0f, -0.785398f));
        head.addChild("box27", ModelPartBuilder.create().uv(160, 55).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(0f, -3.69f, -4.55f, 0.0f, -0.0f, -0.785398f));
        eyes.addChild("box28", ModelPartBuilder.create().uv(88, 55).cuboid(-1.0f, -1.0f, -0.5f, 2, 2, 1),
            ModelTransform.of(-1.29f, -1.59f, -2.96f, 0.0f, -0.0f, -0.0f));
        eyes.addChild("box29", ModelPartBuilder.create().uv(88, 55).cuboid(-1.0f, -1.0f, -0.5f, 2, 2, 1),
            ModelTransform.of(1.29f, -1.59f, -2.96f, 0.0f, -0.0f, -0.0f));
        pupils.addChild("box30", ModelPartBuilder.create().uv(106, 55).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(-1.29f, -1.59f, -3.09f, 0.0f, -0.0f, -0.0f));
        pupils.addChild("box31", ModelPartBuilder.create().uv(106, 55).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(1.29f, -1.59f, -3.09f, 0.0f, -0.0f, -0.0f));
        feet.addChild("box32", ModelPartBuilder.create().uv(172, 25).cuboid(-2.0f, -4.0f, -2.5f, 4, 8, 5),
            ModelTransform.of(1.1f, 2.21f, -0.17f, -0.139626f, -0.0f, -0.191986f));
        feet.addChild("box33", ModelPartBuilder.create().uv(256, 25).cuboid(-2.5f, -3.0f, -3.0f, 5, 6, 6),
            ModelTransform.of(1.85f, 5.43f, -0.76f, -0.244346f, -0.0f, -0.10472f));
        feet.addChild("box34", ModelPartBuilder.create().uv(172, 39).cuboid(-2.5f, -0.5f, -3.5f, 5, 1, 7),
            ModelTransform.of(1.96f, 6.48f, -1.05f, -0.244346f, -0.0f, -0.10472f));
        feet.addChild("box35", ModelPartBuilder.create().uv(196, 39).cuboid(-2.5f, -0.5f, -3.5f, 5, 1, 7),
            ModelTransform.of(2.02f, 7.17f, -1.29f, -0.244346f, -0.0f, -0.10472f));
        hands.addChild("box36", ModelPartBuilder.create().uv(298, 39).cuboid(-1.5f, -1.5f, -1.5f, 3, 3, 3),
            ModelTransform.of(2.06f, 7.98f, -1.61f, -0.244346f, -0.0f, -0.0f));
        hands.addChild("box37", ModelPartBuilder.create().uv(110, 55).cuboid(-0.5f, -0.5f, -1.0f, 1, 1, 2),
            ModelTransform.of(1.16f, 7.88f, -2.17f, -0.191986f, -0.0f, -0.0f));
        tail.addChild("box38", ModelPartBuilder.create().uv(26, 0).cuboid(-6.0f, -7.5f, -4.5f, 12, 15, 9),
            ModelTransform.of(0f, 4.71f, 0f, 0.0f, -0.0f, -0.0f));
        tail.addChild("box39", ModelPartBuilder.create().uv(288, 0).cuboid(-3.0f, -7.5f, -1.0f, 6, 15, 2),
            ModelTransform.of(0f, 5.82f, -2.88f, 0.0f, -0.0f, -0.0f));
        tail.addChild("box40", ModelPartBuilder.create().uv(70, 55).cuboid(-1.5f, -1.5f, -0.5f, 3, 3, 1),
            ModelTransform.of(0f, 9.99f, -3.55f, 0.0f, -0.0f, -0.785398f));
        tail.addChild("box41", ModelPartBuilder.create().uv(88, 55).cuboid(-1.0f, -1.0f, -0.5f, 2, 2, 1),
            ModelTransform.of(0f, 9.99f, -3.78f, 0.0f, -0.0f, -0.785398f));
        tail.addChild("box42", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0f, -8.0f, -4.5f, 4, 16, 9),
            ModelTransform.of(-2.54f, 5.2f, -0.22f, 0.10472f, -0.0f, 0.139626f));
        tail.addChild("box43", ModelPartBuilder.create().uv(0, 0).cuboid(-2.0f, -8.0f, -4.5f, 4, 16, 9),
            ModelTransform.of(2.54f, 5.2f, -0.22f, 0.10472f, -0.0f, -0.139626f));
        tail.addChild("box44", ModelPartBuilder.create().uv(68, 0).cuboid(-2.0f, -7.5f, -4.5f, 4, 15, 9),
            ModelTransform.of(-3.62f, 5.2f, 1.39f, 0.226893f, -0.0f, 0.191986f));
        tail.addChild("box45", ModelPartBuilder.create().uv(68, 0).cuboid(-2.0f, -7.5f, -4.5f, 4, 15, 9),
            ModelTransform.of(3.62f, 5.2f, 1.39f, 0.226893f, -0.0f, -0.191986f));
        tail.addChild("box46", ModelPartBuilder.create().uv(68, 0).cuboid(-2.0f, -7.5f, -4.5f, 4, 15, 9),
            ModelTransform.of(-4.7f, 5.2f, 3.0f, 0.349066f, -0.0f, 0.244346f));
        tail.addChild("box47", ModelPartBuilder.create().uv(68, 0).cuboid(-2.0f, -7.5f, -4.5f, 4, 15, 9),
            ModelTransform.of(4.7f, 5.2f, 3.0f, 0.349066f, -0.0f, -0.244346f));
        tail.addChild("box48", ModelPartBuilder.create().uv(304, 0).cuboid(-0.5f, -8.0f, -0.5f, 1, 16, 1),
            ModelTransform.of(-1.98f, 5.44f, -3.46f, 0.10472f, -0.0f, 0.139626f));
        tail.addChild("box49", ModelPartBuilder.create().uv(304, 0).cuboid(-0.5f, -8.0f, -0.5f, 1, 16, 1),
            ModelTransform.of(1.98f, 5.44f, -3.46f, 0.10472f, -0.0f, -0.139626f));
        tail.addChild("box50", ModelPartBuilder.create().uv(278, 25).cuboid(-2.5f, -1.0f, -5.0f, 5, 2, 10),
            ModelTransform.of(-3.94f, 10.31f, 0.44f, 0.122173f, -0.0f, 0.139626f));
        tail.addChild("box51", ModelPartBuilder.create().uv(278, 25).cuboid(-2.5f, -1.0f, -5.0f, 5, 2, 10),
            ModelTransform.of(3.94f, 10.31f, 0.44f, 0.122173f, -0.0f, -0.139626f));
        tail.addChild("box52", ModelPartBuilder.create().uv(0, 39).cuboid(-2.5f, -0.5f, -5.0f, 5, 1, 10),
            ModelTransform.of(-4.08f, 10.8f, 0.45f, 0.122173f, -0.0f, 0.139626f));
        tail.addChild("box53", ModelPartBuilder.create().uv(0, 39).cuboid(-2.5f, -0.5f, -5.0f, 5, 1, 10),
            ModelTransform.of(4.08f, 10.8f, 0.45f, 0.122173f, -0.0f, -0.139626f));
        wing.addChild("box54", ModelPartBuilder.create().uv(308, 25).cuboid(-10.5f, -1.0f, -5.0f, 21, 2, 10),
            ModelTransform.of(5.8f, 0f, 1.75f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box55", ModelPartBuilder.create().uv(46, 25).cuboid(-2.5f, -1.5f, -5.5f, 5, 3, 11),
            ModelTransform.of(11.52f, 0.39f, 4.7f, 0.0f, -0.0f, -0.0f));
        wing.addChild("box56", ModelPartBuilder.create().uv(116, 39).cuboid(-10.0f, -1.5f, -3.0f, 20, 3, 6),
            ModelTransform.of(6.71f, -1.16f, -0.9f, 0.10472f, 0.069813f, -0.05236f));
        wing.addChild("box57", ModelPartBuilder.create().uv(190, 25).cuboid(-5.0f, -2.5f, -4.0f, 10, 5, 8),
            ModelTransform.of(1.82f, -1.04f, -0.46f, 0.191986f, -0.05236f, -0.15708f));
        tip.addChild("box58", ModelPartBuilder.create().uv(398, 25).cuboid(-8.5f, -1.0f, -5.0f, 17, 2, 10),
            ModelTransform.of(4.28f, 0.04f, 2.7f, 0.0f, -0.087266f, -0.0f));
        wing.addChild("box59", ModelPartBuilder.create().uv(416, 0).cuboid(-2.0f, -1.0f, -6.5f, 4, 2, 13),
            ModelTransform.of(0.57f, 0.55f, 2.6f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box60", ModelPartBuilder.create().uv(78, 55).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(1.46f, 0.16f, 7.67f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box61", ModelPartBuilder.create().uv(56, 39).cuboid(-2.0f, -1.0f, -4.0f, 4, 2, 8),
            ModelTransform.of(0.96f, -0.38f, 1.95f, -0.122173f, 0.139626f, -0.0f));
        wing.addChild("box62", ModelPartBuilder.create().uv(220, 39).cuboid(-2.0f, -1.0f, -3.0f, 4, 2, 6),
            ModelTransform.of(0.72f, -1.29f, 0.17f, -0.20944f, 0.10472f, -0.0f));
        wing.addChild("box63", ModelPartBuilder.create().uv(310, 39).cuboid(-1.0f, -1.0f, -2.0f, 2, 2, 4),
            ModelTransform.of(0.78f, -1.69f, -0.45f, -0.244346f, 0.087266f, -0.0f));
        wing.addChild("box64", ModelPartBuilder.create().uv(380, 0).cuboid(-2.0f, -1.0f, -7.0f, 4, 2, 14),
            ModelTransform.of(2.53f, 0.64f, 2.905f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box65", ModelPartBuilder.create().uv(78, 55).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(3.42f, 0.29f, 8.28f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box66", ModelPartBuilder.create().uv(30, 39).cuboid(-2.0f, -1.0f, -4.5f, 4, 2, 9),
            ModelTransform.of(2.92f, -0.348f, 2.24f, -0.122173f, 0.139626f, -0.0f));
        wing.addChild("box67", ModelPartBuilder.create().uv(80, 39).cuboid(-2.0f, -1.0f, -4.0f, 4, 2, 8),
            ModelTransform.of(2.68f, -1.311f, 0.242f, -0.20944f, 0.10472f, -0.0f));
        wing.addChild("box68", ModelPartBuilder.create().uv(308, 0).cuboid(-2.0f, -1.0f, -7.5f, 4, 2, 15),
            ModelTransform.of(4.49f, 0.73f, 3.21f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box69", ModelPartBuilder.create().uv(78, 55).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(5.38f, 0.42f, 8.89f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box70", ModelPartBuilder.create().uv(30, 39).cuboid(-2.0f, -1.0f, -4.5f, 4, 2, 9),
            ModelTransform.of(4.88f, -0.316f, 2.53f, -0.122173f, 0.139626f, -0.0f));
        wing.addChild("box71", ModelPartBuilder.create().uv(220, 39).cuboid(-2.0f, -1.0f, -3.0f, 4, 2, 6),
            ModelTransform.of(4.64f, -1.332f, 0.314f, -0.20944f, 0.10472f, -0.0f));
        wing.addChild("box72", ModelPartBuilder.create().uv(310, 39).cuboid(-1.0f, -1.0f, -2.0f, 2, 2, 4),
            ModelTransform.of(4.7f, -1.74f, -0.45f, -0.244346f, 0.087266f, -0.0f));
        wing.addChild("box73", ModelPartBuilder.create().uv(248, 0).cuboid(-2.0f, -1.0f, -8.0f, 4, 2, 16),
            ModelTransform.of(6.45f, 0.82f, 3.515f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box74", ModelPartBuilder.create().uv(78, 55).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(7.34f, 0.55f, 9.5f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box75", ModelPartBuilder.create().uv(370, 25).cuboid(-2.0f, -1.0f, -5.0f, 4, 2, 10),
            ModelTransform.of(6.84f, -0.284f, 2.82f, -0.122173f, 0.139626f, -0.0f));
        wing.addChild("box76", ModelPartBuilder.create().uv(80, 39).cuboid(-2.0f, -1.0f, -4.0f, 4, 2, 8),
            ModelTransform.of(6.6f, -1.353f, 0.386f, -0.20944f, 0.10472f, -0.0f));
        wing.addChild("box77", ModelPartBuilder.create().uv(180, 0).cuboid(-2.0f, -1.0f, -8.5f, 4, 2, 17),
            ModelTransform.of(8.41f, 0.91f, 3.82f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box78", ModelPartBuilder.create().uv(78, 55).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(9.3f, 0.68f, 10.11f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box79", ModelPartBuilder.create().uv(226, 25).cuboid(-2.0f, -1.0f, -5.5f, 4, 2, 11),
            ModelTransform.of(8.8f, -0.252f, 3.11f, -0.122173f, 0.139626f, -0.0f));
        wing.addChild("box80", ModelPartBuilder.create().uv(220, 39).cuboid(-2.0f, -1.0f, -3.0f, 4, 2, 6),
            ModelTransform.of(8.56f, -1.374f, 0.458f, -0.20944f, 0.10472f, -0.0f));
        wing.addChild("box81", ModelPartBuilder.create().uv(310, 39).cuboid(-1.0f, -1.0f, -2.0f, 2, 2, 4),
            ModelTransform.of(8.62f, -1.79f, -0.45f, -0.244346f, 0.087266f, -0.0f));
        wing.addChild("box82", ModelPartBuilder.create().uv(180, 0).cuboid(-2.0f, -1.0f, -8.5f, 4, 2, 17),
            ModelTransform.of(10.37f, 1.0f, 4.125f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box83", ModelPartBuilder.create().uv(78, 55).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(11.26f, 0.81f, 10.72f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box84", ModelPartBuilder.create().uv(226, 25).cuboid(-2.0f, -1.0f, -5.5f, 4, 2, 11),
            ModelTransform.of(10.76f, -0.22f, 3.4f, -0.122173f, 0.139626f, -0.0f));
        wing.addChild("box85", ModelPartBuilder.create().uv(80, 39).cuboid(-2.0f, -1.0f, -4.0f, 4, 2, 8),
            ModelTransform.of(10.52f, -1.395f, 0.53f, -0.20944f, 0.10472f, -0.0f));
        wing.addChild("box86", ModelPartBuilder.create().uv(136, 0).cuboid(-2.0f, -1.0f, -9.0f, 4, 2, 18),
            ModelTransform.of(12.33f, 1.09f, 4.43f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box87", ModelPartBuilder.create().uv(78, 55).cuboid(-1.5f, -1.0f, -1.0f, 3, 2, 2),
            ModelTransform.of(13.22f, 0.94f, 11.33f, -0.087266f, 0.174533f, -0.0f));
        wing.addChild("box88", ModelPartBuilder.create().uv(78, 25).cuboid(-2.0f, -1.0f, -6.0f, 4, 2, 12),
            ModelTransform.of(12.72f, -0.188f, 3.69f, -0.122173f, 0.139626f, -0.0f));
        wing.addChild("box89", ModelPartBuilder.create().uv(220, 39).cuboid(-2.0f, -1.0f, -3.0f, 4, 2, 6),
            ModelTransform.of(12.48f, -1.416f, 0.602f, -0.20944f, 0.10472f, -0.0f));
        wing.addChild("box90", ModelPartBuilder.create().uv(310, 39).cuboid(-1.0f, -1.0f, -2.0f, 2, 2, 4),
            ModelTransform.of(12.54f, -1.84f, -0.45f, -0.244346f, 0.087266f, -0.0f));
        tip.addChild("box91", ModelPartBuilder.create().uv(358, 39).cuboid(-13.5f, -1.0f, -1.5f, 27, 2, 3),
            ModelTransform.of(7.506679f, -0.507987f, -0.091478f, 0.0f, -0.05236f, 0.033161f));
        tip.addChild("box92", ModelPartBuilder.create().uv(418, 39).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(15.537757f, -0.25064f, 0.329413f, 0.0f, -0.05236f, 0.033161f));
        tip.addChild("box93", ModelPartBuilder.create().uv(432, 39).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(13.740224f, -0.30824f, 0.235208f, 0.0f, -0.05236f, 0.033161f));
        tip.addChild("box94", ModelPartBuilder.create().uv(442, 39).cuboid(-7.0f, -1.0f, -1.5f, 14, 2, 3),
            ModelTransform.of(2.925066f, -1.3748f, -0.331591f, 0.0f, -0.05236f, 0.034907f));
        tip.addChild("box95", ModelPartBuilder.create().uv(476, 39).cuboid(-4.0f, -1.0f, -1.5f, 8, 2, 3),
            ModelTransform.of(1.36f, -1.62f, -0.31f, 0.0f, -0.03927f, 0.10472f));
        tip.addChild("box96", ModelPartBuilder.create().uv(0, 50).cuboid(-12.5f, -1.0f, -1.5f, 25, 2, 3),
            ModelTransform.of(6.96455f, -0.343354f, 1.509381f, 0.0f, -0.137881f, 0.033161f));
        tip.addChild("box97", ModelPartBuilder.create().uv(418, 39).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(14.435269f, -0.102f, 2.546029f, 0.0f, -0.137881f, 0.033161f));
        tip.addChild("box98", ModelPartBuilder.create().uv(432, 39).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(12.652352f, -0.1596f, 2.298629f, 0.0f, -0.137881f, 0.033161f));
        tip.addChild("box99", ModelPartBuilder.create().uv(56, 50).cuboid(-6.5f, -1.0f, -1.5f, 13, 2, 3),
            ModelTransform.of(2.629585f, -1.203402f, 0.907855f, 0.0f, -0.137881f, 0.034907f));
        tip.addChild("box100", ModelPartBuilder.create().uv(476, 39).cuboid(-4.0f, -1.0f, -1.5f, 8, 2, 3),
            ModelTransform.of(1.36f, -1.5f, 0.66f, 0.0f, -0.103411f, 0.10472f));
        tip.addChild("box101", ModelPartBuilder.create().uv(88, 50).cuboid(-12.0f, -1.0f, -1.5f, 24, 2, 3),
            ModelTransform.of(6.377892f, -0.17872f, 3.021242f, 0.0f, -0.223402f, 0.033161f));
        tip.addChild("box102", ModelPartBuilder.create().uv(418, 39).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(13.245381f, 0.04664f, 4.581497f, 0.0f, -0.223402f, 0.033161f));
        tip.addChild("box103", ModelPartBuilder.create().uv(432, 39).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(11.490112f, -0.01096f, 4.18271f, 0.0f, -0.223402f, 0.033161f));
        tip.addChild("box104", ModelPartBuilder.create().uv(142, 50).cuboid(-6.0f, -1.0f, -1.5f, 12, 2, 3),
            ModelTransform.of(2.316297f, -1.032003f, 2.09847f, 0.0f, -0.223402f, 0.034907f));
        tip.addChild("box105", ModelPartBuilder.create().uv(172, 50).cuboid(-3.5f, -1.0f, -1.5f, 7, 2, 3),
            ModelTransform.of(1.36f, -1.38f, 1.63f, 0.0f, -0.167552f, 0.10472f));
        tip.addChild("box106", ModelPartBuilder.create().uv(192, 50).cuboid(-11.0f, -1.0f, -1.5f, 22, 2, 3),
            ModelTransform.of(5.757893f, -0.014086f, 4.441402f, 0.0f, -0.308923f, 0.033161f));
        tip.addChild("box107", ModelPartBuilder.create().uv(418, 39).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(11.990871f, 0.19528f, 6.430599f, 0.0f, -0.308923f, 0.033161f));
        tip.addChild("box108", ModelPartBuilder.create().uv(432, 39).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(10.27608f, 0.13768f, 5.88334f, 0.0f, -0.308923f, 0.033161f));
        tip.addChild("box109", ModelPartBuilder.create().uv(142, 50).cuboid(-6.0f, -1.0f, -1.5f, 12, 2, 3),
            ModelTransform.of(1.991355f, -0.860605f, 3.239347f, 0.0f, -0.308923f, 0.034907f));
        tip.addChild("box110", ModelPartBuilder.create().uv(242, 50).cuboid(-3.0f, -1.0f, -1.5f, 6, 2, 3),
            ModelTransform.of(1.36f, -1.26f, 2.6f, 0.0f, -0.231692f, 0.10472f));
        tip.addChild("box111", ModelPartBuilder.create().uv(260, 50).cuboid(-10.5f, -1.0f, -1.5f, 21, 2, 3),
            ModelTransform.of(5.115851f, 0.150547f, 5.768417f, 0.0f, -0.394444f, 0.033161f));
        tip.addChild("box112", ModelPartBuilder.create().uv(418, 39).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(10.694718f, 0.34392f, 8.090675f, 0.0f, -0.394444f, 0.033161f));
        tip.addChild("box113", ModelPartBuilder.create().uv(432, 39).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(9.032939f, 0.28632f, 7.398944f, 0.0f, -0.394444f, 0.033161f));
        tip.addChild("box114", ModelPartBuilder.create().uv(308, 50).cuboid(-5.5f, -1.0f, -1.5f, 11, 2, 3),
            ModelTransform.of(1.660921f, -0.689206f, 4.330269f, 0.0f, -0.394444f, 0.034907f));
        tip.addChild("box115", ModelPartBuilder.create().uv(242, 50).cuboid(-3.0f, -1.0f, -1.5f, 6, 2, 3),
            ModelTransform.of(1.36f, -1.14f, 3.57f, 0.0f, -0.295833f, 0.10472f));
        tip.addChild("box116", ModelPartBuilder.create().uv(336, 50).cuboid(-9.5f, -1.0f, -1.5f, 19, 2, 3),
            ModelTransform.of(4.463043f, 0.315181f, 7.002093f, 0.0f, -0.479966f, 0.033161f));
        tip.addChild("box117", ModelPartBuilder.create().uv(418, 39).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(9.379833f, 0.49256f, 9.561612f, 0.0f, -0.479966f, 0.033161f));
        tip.addChild("box118", ModelPartBuilder.create().uv(432, 39).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(7.783213f, 0.43496f, 8.730464f, 0.0f, -0.479966f, 0.033161f));
        tip.addChild("box119", ModelPartBuilder.create().uv(380, 50).cuboid(-5.0f, -1.0f, -1.5f, 10, 2, 3),
            ModelTransform.of(1.331096f, -0.517808f, 5.371705f, 0.0f, -0.479966f, 0.034907f));
        tip.addChild("box120", ModelPartBuilder.create().uv(406, 50).cuboid(-2.5f, -1.0f, -1.5f, 5, 2, 3),
            ModelTransform.of(1.36f, -1.02f, 4.54f, 0.0f, -0.359974f, 0.10472f));
        tip.addChild("box121", ModelPartBuilder.create().uv(422, 50).cuboid(-9.0f, -1.0f, -1.5f, 18, 2, 3),
            ModelTransform.of(3.810595f, 0.479814f, 8.143472f, 0.0f, -0.565487f, 0.033161f));
        tip.addChild("box122", ModelPartBuilder.create().uv(418, 39).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(8.068794f, 0.6412f, 10.845807f, 0.0f, -0.565487f, 0.033161f));
        tip.addChild("box123", ModelPartBuilder.create().uv(432, 39).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(6.549004f, 0.5836f, 9.881319f, 0.0f, -0.565487f, 0.033161f));
        tip.addChild("box124", ModelPartBuilder.create().uv(464, 50).cuboid(-4.5f, -1.0f, -1.5f, 9, 2, 3),
            ModelTransform.of(1.007848f, -0.34641f, 6.364795f, 0.0f, -0.565487f, 0.034907f));
        tip.addChild("box125", ModelPartBuilder.create().uv(0, 55).cuboid(-8.0f, -1.0f, -1.5f, 16, 2, 3),
            ModelTransform.of(3.169353f, 0.644448f, 9.194803f, 0.0f, -0.651008f, 0.033161f));
        tip.addChild("box126", ModelPartBuilder.create().uv(418, 39).cuboid(-2.0f, -1.0f, -1.5f, 4, 2, 3),
            ModelTransform.of(6.783587f, 0.78984f, 11.948111f, 0.0f, -0.651008f, 0.033161f));
        tip.addChild("box127", ModelPartBuilder.create().uv(432, 39).cuboid(-1.0f, -1.0f, -1.5f, 2, 2, 3),
            ModelTransform.of(5.351734f, 0.73224f, 10.857332f, 0.0f, -0.651008f, 0.033161f));
        tip.addChild("box128", ModelPartBuilder.create().uv(38, 55).cuboid(-4.0f, -1.0f, -1.5f, 8, 2, 3),
            ModelTransform.of(0.696942f, -0.175011f, 7.31133f, 0.0f, -0.651008f, 0.034907f));
        wing.addChild("box129", ModelPartBuilder.create().uv(322, 39).cuboid(-2.5f, -2.0f, -1.0f, 5, 4, 2),
            ModelTransform.of(3.18f, -1.34f, -2.48f, 0.0f, -0.0f, -0.191986f));
        wing.addChild("box130", ModelPartBuilder.create().uv(88, 55).cuboid(-1.0f, -1.0f, -0.5f, 2, 2, 1),
            ModelTransform.of(3.21f, -1.34f, -3.21f, 0.0f, -0.0f, -0.191986f));
        halo.addChild("box131", ModelPartBuilder.create().uv(164, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(0.0f, -22.83f, -4.56f, 0.0f, -0.0f, -0.0f));
        halo.addChild("box132", ModelPartBuilder.create().uv(178, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(0.0f, -22.53f, -4.56f, 0.0f, -0.0f, -0.0f));
        halo.addChild("box133", ModelPartBuilder.create().uv(100, 55).cuboid(-1.0f, -1.0f, -0.5f, 2, 2, 1),
            ModelTransform.of(0.0f, -22.84f, -4.57f, 0.0f, -0.0f, -0.785398f));
        halo.addChild("box134", ModelPartBuilder.create().uv(160, 55).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(0.0f, -22.84f, -5.07f, 0.0f, -0.0f, -0.785398f));
        halo.addChild("box135", ModelPartBuilder.create().uv(164, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(3.224407f, -22.83f, -3.224407f, 0.0f, -0.785398f, -0.0f));
        halo.addChild("box136", ModelPartBuilder.create().uv(178, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(3.224407f, -22.53f, -3.224407f, 0.0f, -0.785398f, -0.0f));
        halo.addChild("box137", ModelPartBuilder.create().uv(164, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(4.56f, -22.83f, -0.0f, 0.0f, -1.570796f, -0.0f));
        halo.addChild("box138", ModelPartBuilder.create().uv(178, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(4.56f, -22.53f, -0.0f, 0.0f, -1.570796f, -0.0f));
        halo.addChild("box139", ModelPartBuilder.create().uv(100, 55).cuboid(-1.0f, -1.0f, -0.5f, 2, 2, 1),
            ModelTransform.of(4.57f, -22.84f, -0.0f, 0.0f, -1.570796f, -0.785398f));
        halo.addChild("box140", ModelPartBuilder.create().uv(160, 55).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(5.07f, -22.84f, -0.0f, 0.0f, -1.570796f, -0.785398f));
        halo.addChild("box141", ModelPartBuilder.create().uv(164, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(3.224407f, -22.83f, 3.224407f, 0.0f, -2.356194f, -0.0f));
        halo.addChild("box142", ModelPartBuilder.create().uv(178, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(3.224407f, -22.53f, 3.224407f, 0.0f, -2.356194f, -0.0f));
        halo.addChild("box143", ModelPartBuilder.create().uv(164, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(0.0f, -22.83f, 4.56f, 0.0f, -3.141593f, -0.0f));
        halo.addChild("box144", ModelPartBuilder.create().uv(178, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(0.0f, -22.53f, 4.56f, 0.0f, -3.141593f, -0.0f));
        halo.addChild("box145", ModelPartBuilder.create().uv(100, 55).cuboid(-1.0f, -1.0f, -0.5f, 2, 2, 1),
            ModelTransform.of(0.0f, -22.84f, 4.57f, 0.0f, -3.141593f, -0.785398f));
        halo.addChild("box146", ModelPartBuilder.create().uv(160, 55).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(0.0f, -22.84f, 5.07f, 0.0f, -3.141593f, -0.785398f));
        halo.addChild("box147", ModelPartBuilder.create().uv(164, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(-3.224407f, -22.83f, 3.224407f, 0.0f, -3.926991f, -0.0f));
        halo.addChild("box148", ModelPartBuilder.create().uv(178, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(-3.224407f, -22.53f, 3.224407f, 0.0f, -3.926991f, -0.0f));
        halo.addChild("box149", ModelPartBuilder.create().uv(164, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(-4.56f, -22.83f, 0.0f, 0.0f, -4.712389f, -0.0f));
        halo.addChild("box150", ModelPartBuilder.create().uv(178, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(-4.56f, -22.53f, 0.0f, 0.0f, -4.712389f, -0.0f));
        halo.addChild("box151", ModelPartBuilder.create().uv(100, 55).cuboid(-1.0f, -1.0f, -0.5f, 2, 2, 1),
            ModelTransform.of(-4.57f, -22.84f, 0.0f, 0.0f, -4.712389f, -0.785398f));
        halo.addChild("box152", ModelPartBuilder.create().uv(160, 55).cuboid(-0.5f, -0.5f, -0.5f, 1, 1, 1),
            ModelTransform.of(-5.07f, -22.84f, 0.0f, 0.0f, -4.712389f, -0.785398f));
        halo.addChild("box153", ModelPartBuilder.create().uv(164, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(-3.224407f, -22.83f, -3.224407f, 0.0f, -5.497787f, -0.0f));
        halo.addChild("box154", ModelPartBuilder.create().uv(178, 55).cuboid(-3.0f, -0.5f, -0.5f, 6, 1, 1),
            ModelTransform.of(-3.224407f, -22.53f, -3.224407f, 0.0f, -5.497787f, -0.0f));
        tack.addChild("box155", ModelPartBuilder.create().uv(116, 55).cuboid(-2.0f, -0.5f, -1.0f, 4, 1, 2),
            ModelTransform.of(-3.39f, -23.48f, 0f, 0.0f, -0.0f, -0.471239f));
        tack.addChild("box156", ModelPartBuilder.create().uv(116, 55).cuboid(-2.0f, -0.5f, -1.0f, 4, 1, 2),
            ModelTransform.of(3.39f, -23.48f, 0f, 0.0f, -0.0f, 0.471239f));
        tack.addChild("box157", ModelPartBuilder.create().uv(240, 39).cuboid(-4.0f, -0.5f, -3.5f, 8, 1, 7),
            ModelTransform.of(0f, -23.93f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box158", ModelPartBuilder.create().uv(270, 39).cuboid(-4.0f, -0.5f, -3.0f, 8, 1, 6),
            ModelTransform.of(0f, -24.42f, 0f, 0.0f, -0.0f, -0.0f));
        tack.addChild("box159", ModelPartBuilder.create().uv(128, 55).cuboid(-4.0f, -1.0f, -0.5f, 8, 2, 1),
            ModelTransform.of(0f, -24.96f, 1.94f, -0.15708f, -0.0f, -0.0f));
        tack.addChild("box160", ModelPartBuilder.create().uv(146, 55).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(-2.13f, -25.16f, 1.92f, -0.15708f, -0.0f, -0.0f));
        tack.addChild("box161", ModelPartBuilder.create().uv(146, 55).cuboid(-0.5f, -1.0f, -0.5f, 1, 2, 1),
            ModelTransform.of(2.13f, -25.16f, 1.92f, -0.15708f, -0.0f, -0.0f));
        var model = TexturedModelData.of(data, 512, 512).createModel();
        scale(model.getChild("trunk").getChild("box0"), 0.644167f, 0.678182f, 0.664444f);
        scale(model.getChild("trunk").getChild("box1"), 0.654286f, 0.66125f, 0.686f);
        scale(model.getChild("trunk").getChild("box2"), 0.675f, 0.76f, 0.691111f);
        scale(model.getChild("trunk").getChild("box3"), 0.59f, 0.66f, 0.56f);
        scale(model.getChild("trunk").getChild("box4"), 0.59f, 0.565f, 0.35f);
        scale(model.getChild("trunk").getChild("box5"), 0.703333f, 0.67625f, 0.85f);
        scale(model.getChild("trunk").getChild("box6"), 0.703333f, 0.67625f, 0.9125f);
        scale(model.getChild("trunk").getChild("box7"), 0.47f, 0.63375f, 0.49f);
        scale(model.getChild("trunk").getChild("box8"), 0.47f, 0.63375f, 0.49f);
        scale(model.getChild("trunk").getChild("box9"), 0.73f, 0.623333f, 0.671f);
        scale(model.getChild("trunk").getChild("box10"), 0.73f, 0.623333f, 0.671f);
        scale(model.getChild("trunk").getChild("box11"), 0.722f, 0.7625f, 0.68825f);
        scale(model.getChild("trunk").getChild("box12"), 0.722f, 0.7625f, 0.68825f);
        scale(model.getChild("glow").getChild("box13"), 0.575f, 0.58f, 0.55f);
        scale(model.getChild("head").getChild("box14"), 0.651111f, 0.63f, 0.665f);
        scale(model.getChild("head").getChild("box15"), 0.653f, 0.644286f, 0.638333f);
        scale(model.getChild("head").getChild("box16"), 0.674545f, 0.82f, 0.659167f);
        scale(model.getChild("head").getChild("box17"), 0.72f, 0.72f, 0.66f);
        scale(model.getChild("head").getChild("box18"), 0.573333f, 0.66625f, 0.669f);
        scale(model.getChild("head").getChild("box19"), 0.573333f, 0.66625f, 0.669f);
        scale(model.getChild("head").getChild("box20"), 0.94f, 0.677143f, 0.98f);
        scale(model.getChild("head").getChild("box21"), 0.94f, 0.677143f, 0.98f);
        scale(model.getChild("head").getChild("box22"), 0.645f, 0.52f, 0.63f);
        scale(model.getChild("head").getChild("box23"), 0.645f, 0.52f, 0.63f);
        scale(model.getChild("head").getChild("box24"), 0.565f, 0.585f, 0.46f);
        scale(model.getChild("head").getChild("box25"), 0.565f, 0.585f, 0.46f);
        scale(model.getChild("head").getChild("box26"), 0.65f, 0.635f, 0.47f);
        scale(model.getChild("head").getChild("box27"), 0.76f, 0.77f, 0.18f);
        scale(model.getChild("eyes").getChild("box28"), 0.745f, 0.555f, 0.16f);
        scale(model.getChild("eyes").getChild("box29"), 0.745f, 0.555f, 0.16f);
        scale(model.getChild("pupils").getChild("box30"), 0.78f, 0.52f, 0.16f);
        scale(model.getChild("pupils").getChild("box31"), 0.78f, 0.52f, 0.16f);
        scale(model.getChild("feet").getChild("box32"), 0.615f, 0.62625f, 0.698f);
        scale(model.getChild("feet").getChild("box33"), 0.622f, 0.611667f, 0.705f);
        scale(model.getChild("feet").getChild("box34"), 0.646f, 0.68f, 0.650714f);
        scale(model.getChild("feet").getChild("box35"), 0.682f, 0.91f, 0.652857f);
        scale(model.getChild("hands").getChild("box36"), 0.583333f, 0.62f, 0.65f);
        scale(model.getChild("hands").getChild("box37"), 0.66f, 0.93f, 0.605f);
        scale(model.getChild("tail").getChild("box38"), 0.661667f, 0.648f, 0.658889f);
        scale(model.getChild("tail").getChild("box39"), 0.693333f, 0.658667f, 0.605f);
        scale(model.getChild("tail").getChild("box40"), 0.676667f, 0.673333f, 0.35f);
        scale(model.getChild("tail").getChild("box41"), 0.62f, 0.62f, 0.18f);
        scale(model.getChild("tail").getChild("box42"), 0.6975f, 0.6725f, 0.686667f);
        scale(model.getChild("tail").getChild("box43"), 0.6975f, 0.6725f, 0.686667f);
        scale(model.getChild("tail").getChild("box44"), 0.6975f, 0.683333f, 0.686667f);
        scale(model.getChild("tail").getChild("box45"), 0.6975f, 0.683333f, 0.686667f);
        scale(model.getChild("tail").getChild("box46"), 0.6975f, 0.649333f, 0.686667f);
        scale(model.getChild("tail").getChild("box47"), 0.6975f, 0.649333f, 0.686667f);
        scale(model.getChild("tail").getChild("box48"), 0.56f, 0.65625f, 0.53f);
        scale(model.getChild("tail").getChild("box49"), 0.56f, 0.65625f, 0.53f);
        scale(model.getChild("tail").getChild("box50"), 0.65f, 0.58f, 0.663f);
        scale(model.getChild("tail").getChild("box51"), 0.65f, 0.58f, 0.663f);
        scale(model.getChild("tail").getChild("box52"), 0.662f, 0.56f, 0.666f);
        scale(model.getChild("tail").getChild("box53"), 0.662f, 0.56f, 0.666f);
        scale(model.getChild("wing").getChild("box54"), 0.677619f, 0.765f, 0.637f);
        scale(model.getChild("wing").getChild("box55"), 0.612f, 0.56f, 0.671818f);
        scale(model.getChild("wing").getChild("box56"), 0.656f, 0.593333f, 0.641667f);
        scale(model.getChild("wing").getChild("box57"), 0.66f, 0.644f, 0.64625f);
        scale(model.getChild("tip").getChild("box58"), 0.671765f, 0.605f, 0.661f);
        scale(model.getChild("wing").getChild("box59"), 0.6075f, 0.545f, 0.661538f);
        scale(model.getChild("wing").getChild("box60"), 0.71f, 0.57f, 0.685f);
        scale(model.getChild("wing").getChild("box61"), 0.62f, 0.635f, 0.665f);
        scale(model.getChild("wing").getChild("box62"), 0.6025f, 0.675f, 0.688333f);
        scale(model.getChild("wing").getChild("box63"), 0.68f, 0.575f, 0.655f);
        scale(model.getChild("wing").getChild("box64"), 0.6075f, 0.545f, 0.657857f);
        scale(model.getChild("wing").getChild("box65"), 0.71f, 0.57f, 0.685f);
        scale(model.getChild("wing").getChild("box66"), 0.62f, 0.635f, 0.641111f);
        scale(model.getChild("wing").getChild("box67"), 0.6025f, 0.675f, 0.66625f);
        scale(model.getChild("wing").getChild("box68"), 0.6075f, 0.545f, 0.654667f);
        scale(model.getChild("wing").getChild("box69"), 0.71f, 0.57f, 0.685f);
        scale(model.getChild("wing").getChild("box70"), 0.62f, 0.635f, 0.691111f);
        scale(model.getChild("wing").getChild("box71"), 0.6025f, 0.675f, 0.688333f);
        scale(model.getChild("wing").getChild("box72"), 0.68f, 0.575f, 0.655f);
        scale(model.getChild("wing").getChild("box73"), 0.6075f, 0.545f, 0.651875f);
        scale(model.getChild("wing").getChild("box74"), 0.71f, 0.57f, 0.685f);
        scale(model.getChild("wing").getChild("box75"), 0.62f, 0.635f, 0.667f);
        scale(model.getChild("wing").getChild("box76"), 0.6025f, 0.675f, 0.66625f);
        scale(model.getChild("wing").getChild("box77"), 0.6075f, 0.545f, 0.649412f);
        scale(model.getChild("wing").getChild("box78"), 0.71f, 0.57f, 0.685f);
        scale(model.getChild("wing").getChild("box79"), 0.62f, 0.635f, 0.647273f);
        scale(model.getChild("wing").getChild("box80"), 0.6025f, 0.675f, 0.688333f);
        scale(model.getChild("wing").getChild("box81"), 0.68f, 0.575f, 0.655f);
        scale(model.getChild("wing").getChild("box82"), 0.6075f, 0.545f, 0.685294f);
        scale(model.getChild("wing").getChild("box83"), 0.71f, 0.57f, 0.685f);
        scale(model.getChild("wing").getChild("box84"), 0.62f, 0.635f, 0.688182f);
        scale(model.getChild("wing").getChild("box85"), 0.6025f, 0.675f, 0.66625f);
        scale(model.getChild("wing").getChild("box86"), 0.6075f, 0.545f, 0.681111f);
        scale(model.getChild("wing").getChild("box87"), 0.71f, 0.57f, 0.685f);
        scale(model.getChild("wing").getChild("box88"), 0.62f, 0.635f, 0.668333f);
        scale(model.getChild("wing").getChild("box89"), 0.6025f, 0.675f, 0.688333f);
        scale(model.getChild("wing").getChild("box90"), 0.68f, 0.575f, 0.655f);
        scale(model.getChild("tip").getChild("box91"), 0.66037f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box92"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box93"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box94"), 0.671429f, 0.52f, 0.773333f);
        scale(model.getChild("tip").getChild("box95"), 0.67f, 0.665f, 0.723333f);
        scale(model.getChild("tip").getChild("box96"), 0.674f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box97"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box98"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box99"), 0.68f, 0.52f, 0.773333f);
        scale(model.getChild("tip").getChild("box100"), 0.625f, 0.665f, 0.723333f);
        scale(model.getChild("tip").getChild("box101"), 0.66125f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box102"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box103"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box104"), 0.69f, 0.52f, 0.773333f);
        scale(model.getChild("tip").getChild("box105"), 0.662857f, 0.665f, 0.723333f);
        scale(model.getChild("tip").getChild("box106"), 0.676818f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box107"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box108"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box109"), 0.643333f, 0.52f, 0.773333f);
        scale(model.getChild("tip").getChild("box110"), 0.713333f, 0.665f, 0.723333f);
        scale(model.getChild("tip").getChild("box111"), 0.662381f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box112"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box113"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box114"), 0.650909f, 0.52f, 0.773333f);
        scale(model.getChild("tip").getChild("box115"), 0.653333f, 0.665f, 0.723333f);
        scale(model.getChild("tip").getChild("box116"), 0.680526f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box117"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box118"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box119"), 0.66f, 0.52f, 0.773333f);
        scale(model.getChild("tip").getChild("box120"), 0.712f, 0.665f, 0.723333f);
        scale(model.getChild("tip").getChild("box121"), 0.663889f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box122"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box123"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box124"), 0.671111f, 0.52f, 0.773333f);
        scale(model.getChild("tip").getChild("box125"), 0.685625f, 0.605f, 0.776667f);
        scale(model.getChild("tip").getChild("box126"), 0.645f, 0.66625f, 0.656667f);
        scale(model.getChild("tip").getChild("box127"), 0.59f, 0.7175f, 0.71f);
        scale(model.getChild("tip").getChild("box128"), 0.685f, 0.52f, 0.773333f);
        scale(model.getChild("wing").getChild("box129"), 0.608f, 0.655f, 0.675f);
        scale(model.getChild("wing").getChild("box130"), 0.68f, 0.64f, 0.61f);
        scale(model.getChild("halo").getChild("box131"), 0.646667f, 0.45f, 0.65f);
        scale(model.getChild("halo").getChild("box132"), 0.6625f, 0.22f, 0.7525f);
        scale(model.getChild("halo").getChild("box133"), 0.61f, 0.63f, 0.93f);
        scale(model.getChild("halo").getChild("box134"), 0.69f, 0.71f, 0.24f);
        scale(model.getChild("halo").getChild("box135"), 0.646667f, 0.5125f, 0.65f);
        scale(model.getChild("halo").getChild("box136"), 0.6625f, 0.2825f, 0.7525f);
        scale(model.getChild("halo").getChild("box137"), 0.646667f, 0.45f, 0.65f);
        scale(model.getChild("halo").getChild("box138"), 0.6625f, 0.22f, 0.7525f);
        scale(model.getChild("halo").getChild("box139"), 0.61f, 0.63f, 0.93f);
        scale(model.getChild("halo").getChild("box140"), 0.69f, 0.71f, 0.3025f);
        scale(model.getChild("halo").getChild("box141"), 0.646667f, 0.5125f, 0.65f);
        scale(model.getChild("halo").getChild("box142"), 0.6625f, 0.2825f, 0.7525f);
        scale(model.getChild("halo").getChild("box143"), 0.646667f, 0.45f, 0.65f);
        scale(model.getChild("halo").getChild("box144"), 0.6625f, 0.22f, 0.7525f);
        scale(model.getChild("halo").getChild("box145"), 0.61f, 0.63f, 0.93f);
        scale(model.getChild("halo").getChild("box146"), 0.69f, 0.71f, 0.24f);
        scale(model.getChild("halo").getChild("box147"), 0.646667f, 0.5125f, 0.65f);
        scale(model.getChild("halo").getChild("box148"), 0.6625f, 0.2825f, 0.7525f);
        scale(model.getChild("halo").getChild("box149"), 0.646667f, 0.45f, 0.65f);
        scale(model.getChild("halo").getChild("box150"), 0.6625f, 0.22f, 0.7525f);
        scale(model.getChild("halo").getChild("box151"), 0.61f, 0.63f, 0.93f);
        scale(model.getChild("halo").getChild("box152"), 0.69f, 0.71f, 0.3025f);
        scale(model.getChild("halo").getChild("box153"), 0.646667f, 0.5125f, 0.65f);
        scale(model.getChild("halo").getChild("box154"), 0.6625f, 0.2825f, 0.7525f);
        scale(model.getChild("tack").getChild("box155"), 0.7275f, 0.54f, 0.56f);
        scale(model.getChild("tack").getChild("box156"), 0.7275f, 0.54f, 0.56f);
        scale(model.getChild("tack").getChild("box157"), 0.68875f, 0.42f, 0.65f);
        scale(model.getChild("tack").getChild("box158"), 0.6275f, 0.64f, 0.71f);
        scale(model.getChild("tack").getChild("box159"), 0.64875f, 0.695f, 0.85f);
        scale(model.getChild("tack").getChild("box160"), 0.55f, 0.675f, 1.055f);
        scale(model.getChild("tack").getChild("box161"), 0.55f, 0.675f, 1.055f);
        return new FlightSculpture(model,
            new Vector3f(3.21f, 15.11f, -2.03f),
            new Vector3f(12f, 0f, 0f),
            new Vector3f(0f, 17.02f, 0.41f),
            new Vector3f(3.44f, 15.34f, 0f),
            new Vector3f(0f, 11.6f, -0.35f), 1.59f);
    }

    private static void scale(ModelPart part, float x, float y, float z) {
        part.xScale = x;
        part.yScale = y;
        part.zScale = z;
    }
}
