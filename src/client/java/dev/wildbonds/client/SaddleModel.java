package dev.wildbonds.client;

import dev.wildbonds.mount.GroundSeat;
import net.minecraft.client.model.*;
import net.minecraft.util.Identifier;

/** Sela em unidades de um pixel. A frente aponta para -Z e o dorso começa em Y=0. */
final class SaddleModel {
    static final Identifier TEXTURE=Identifier.of("wildbonds","textures/entity/saddle.png");

    static ModelPart create(GroundSeat seat) {
        boolean compact=switch (seat) {
            case SPIDER, IRON_GOLEM, TURTLE, DOLPHIN -> true;
            default -> false;
        };
        ModelData model=new ModelData();
        var b=ModelPartBuilder.create();
        // Manta, assento e dois arções escalonados. A borda traseira é mais larga.
        b.uv(0,0).cuboid(-7,-1,-6,14,1,12);
        b.uv(0,14).cuboid(-6,-2,-5,12,1,10);
        b.uv(0,45).cuboid(-5,-3,-5,10,1,2);
        b.uv(0,45).cuboid(-5,-3,3,10,1,2);
        b.uv(0,49).cuboid(-3,-4,-5,6,1,2);
        b.uv(0,53).cuboid(-4,-4,3,8,1,2);
        if (!compact) b.uv(0,57).cuboid(-1,-5,-5,2,1,2);

        for (int sign:new int[]{-1,1}) {
            // A manta dobra nas laterais. As abas ficam sobre a manta, com uma tira por cima.
            side(b,sign,0,26,6,0,-6,6,12);
            side(b,sign,27,26,6,-2,-5,1,10);
            side(b,sign,27,39,7,-1,-4,4,8);
            side(b,sign,27,52,7,3,-3,1,6);
            if (compact) side(b,sign,46,40,8,-1,-2,5,2);
            else side(b,sign,46,14,8,-1,-2,7,2);
            // Fivela de metal e lingueta no centro da tira.
            side(b,sign,53,14,8.25f,.5f,-2.5f,2,3);
            if (!compact) {
                // Estribo vazado, com dois montantes, travessa e apoio para o pé.
                side(b,sign,50,26,8,6,-3,1,4);
                side(b,sign,50,32,8,7,-3,2,1);
                side(b,sign,50,32,8,7,0,2,1);
                side(b,sign,50,26,8,9,-3,1,4);
            }
        }
        model.getRoot().addChild("saddle",b,ModelTransform.NONE);
        return TexturedModelData.of(model,64,64).createModel().getChild("saddle");
    }

    private static void side(ModelPartBuilder b,int sign,int u,int v,float x,float y,float z,int h,int d) {
        b.uv(u,v).cuboid(sign<0 ? -x-1 : x,y,z,1,h,d);
    }
}
