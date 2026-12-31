package dev.wildbonds.mount;

import dev.wildbonds.persistence.Family;
import dev.wildbonds.persistence.Mutation;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.Vec3d;

/** Coordenadas locais do couro em blocos. A escala é aplicada uma única vez. */
public record SeatDefinition(String id, float left, float forward) {
    public Vec3d anchor(MobEntity m, GroundSeat seat) {
        return new Vec3d(left*m.getScale(),m.getHeight()*seat.height,forward*m.getScale())
            .rotateY(-m.bodyYaw*(float)(Math.PI/180));
    }

    public enum Pair {
        // Desencontro lateral para enxergar além do piloto sem deslocar a câmera da mira.
        RAVAGER(new SeatDefinition("front",.20f,.40f),new SeatDefinition("rear",-.26f,-.52f)),
        GOLEM(new SeatDefinition("left",.64f,0),new SeatDefinition("right",-.64f,0)),
        SNIFFER(new SeatDefinition("front",.21f,.55f),new SeatDefinition("rear",-.29f,-.57f));

        public final SeatDefinition first,second;
        Pair(SeatDefinition first,SeatDefinition second) {
            this.first=first;
            this.second=second;
        }

        /** Na diagonal de 45 graus, a distância é dividida igualmente entre X e Z. */
        public boolean clears(float scale,float firstWidth,float secondWidth) {
            double gap=Math.hypot(first.left-second.left,first.forward-second.forward)*scale;
            return gap>(firstWidth+secondWidth)*.5*Math.sqrt(2);
        }

        public static Pair of(MobEntity m) {
            GroundSeat seat=GroundSeat.forType(m.getType());
            if (seat!=GroundSeat.RAVAGER && seat!=GroundSeat.IRON_GOLEM && seat!=GroundSeat.SNIFFER) return null;
            if (m.isBaby() || Family.young(m) || Mutation.of(m)!=null) return null;
            return switch(seat) {
                case RAVAGER -> RAVAGER;
                case IRON_GOLEM -> GOLEM;
                case SNIFFER -> SNIFFER;
                default -> null;
            };
        }
    }
}
