package dev.wildbonds.mount;

import net.fabricmc.fabric.api.attachment.v1.*;
import dev.wildbonds.persistence.Mutation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;

/** Ângulo da face em torno de Y e inclinação da aranha, com seis passos por quarto de volta. */
public final class WallPose {
    public static final int STEPS = 6;
    private static final int CIRCLE = 4 * STEPS;
    public static final int INVERTED = 2 * STEPS;
    // O corpo lógico fica abaixo do teto. A caixa vertical do piloto precisa caber mesmo invertido.
    public static double ceilingHeight(Entity spider) {
        // A altura da aranha varia. A folga para o tronco do piloto continua em blocos.
        if (Mutation.abissal(spider)) return 2.58 + (spider.getHeight()-.6f)*1.45;
        return 2.18 + (spider.getHeight()-.9f)*(1.30/.9);
    }
    private static final int BASE_POSES = CIRCLE * (2 * INVERTED + 1);
    private static final WallPose[] CACHE = new WallPose[BASE_POSES * CIRCLE];
    private static final AttachmentType<Integer> POSE = AttachmentRegistry.<Integer>builder()
        .syncWith(PacketCodecs.VAR_INT, AttachmentSyncPredicate.all())
        .buildAndRegister(Identifier.of("wildbonds", "wall_pose"));

    static {
        for (int i = 0; i < CACHE.length; i++)
            CACHE[i] = new WallPose(i % CIRCLE, (i % BASE_POSES) / CIRCLE, i / BASE_POSES);
    }

    public final float yaw;
    public final float tilt;
    public final float rotation;
    public final Vec3d forward;
    public final Vec3d up;
    public final Vec3d left;
    private final int code;

    private WallPose(int heading, int step, int spin) {
        code = spin * BASE_POSES + step * CIRCLE + heading;
        rotation = spin * 90f / STEPS;
        yaw = heading * 90f / STEPS;
        tilt = (step <= INVERTED ? step : INVERTED - step) * 90f / STEPS;
        double a = Math.toRadians(yaw);
        double b = Math.toRadians(tilt);
        Vec3d into = new Vec3d(-Math.sin(a), 0, Math.cos(a));
        Vec3d across = new Vec3d(Math.cos(a), 0, Math.sin(a));
        Vec3d ahead = into.multiply(Math.cos(b)).add(0, Math.sin(b), 0);
        up = into.multiply(-Math.sin(b)).add(0, Math.cos(b), 0);
        double angle = Math.toRadians(rotation);
        forward = ahead.multiply(Math.cos(angle)).add(across.multiply(Math.sin(angle)));
        left = across.multiply(Math.cos(angle)).subtract(ahead.multiply(Math.sin(angle)));
    }

    public static void register() { /* Registra o anexo antes da entrada do cliente. */ }

    static WallPose of(Direction face, int turn, int step) {
        int heading = Math.floorMod(Math.round(face.asRotation() / 90f) * STEPS + turn, CIRCLE);
        int band = step < 0 ? INVERTED - step : step;
        return CACHE[band * CIRCLE + heading];
    }

    WallPose turned(int steps) {
        return CACHE[Math.floorMod(steps, CIRCLE) * BASE_POSES + code % BASE_POSES];
    }

    public WallPose surface() {
        return CACHE[code % BASE_POSES];
    }

    public static boolean supports(Entity entity) {
        return entity!=null && (entity.getType()==EntityType.SPIDER || Mutation.walking(entity));
    }

    static double height(Entity m) {
        if(Mutation.of(m)==Mutation.CABRANHA)return 1.16;
        return Mutation.abissal(m)?GroundSeat.DOLPHIN.height:GroundSeat.SPIDER.height;
    }

    public static WallPose get(Entity entity) {
        if (!supports(entity) || !entity.hasPassengers()) return null;
        int id = entity.getAttachedOrElse(POSE, 0);
        return id >= CIRCLE && id < CACHE.length ? CACHE[id] : null;
    }

    static void publish(MobEntity spider, WallPose pose) {
        if (pose == null || pose.tilt == 0) clear(spider);
        else if (spider.getAttachedOrElse(POSE, 0) != pose.code) spider.setAttached(POSE, pose.code);
    }

    public static void clear(MobEntity spider) {
        if (spider.hasAttached(POSE)) spider.removeAttached(POSE);
    }

    private static double pivot(Entity m) {
        // O encaixe padrão do jogador fica 0,60 bloco acima dos pés. Ao virar 90°,
        // o Abissal pequeno precisa manter a sela pelo menos nessa altura.
        double y=m.getHeight()*.75;
        return Mutation.abissal(m)?Math.max(.65,y):y;
    }

    /** A origem local no chão passa a ser a sola das patas na parede. */
    public Vec3d point(MobEntity spider, double localHeight) {
        double pivot = pivot(spider);
        double radius = spider.getWidth() * .5;
        double rise = Math.max(0,-up.y) * (ceilingHeight(spider) - 2*pivot);
        return new Vec3d(up.x * (localHeight - radius), pivot + up.y * (localHeight - pivot) + rise,
            up.z * (localHeight - radius));
    }

    // A posição física do jogador fica no espaço livre. A sela, os olhos e o modelo
    // recebem a mesma compensação, que se inicia somente depois dos 90 graus.
    public double lift(Entity spider) {
        return Math.max(0,-up.y) * (ceilingHeight(spider) - (spider.getHeight() * height(spider) + pivot(spider)));
    }
    public Vec3d seat(MobEntity spider) {
        return point(spider,BackSupport.level(spider,spider.getHeight()*height(spider))).add(0,-lift(spider),0);
    }

    public Vec3d eyeOffset(PlayerEntity rider, Entity spider) {
        double neck = rider.getStandingEyeHeight() - rider.getVehicleAttachmentPos(spider).y;
        return up.multiply(neck).add(0, lift(spider) - neck, 0);
    }

    /** A caixa vertical do jogo e o tronco inclinado devem caber ao mesmo tempo. */
    Box envelope(MobEntity spider, PlayerEntity rider) {
        Vec3d base = spider.getPos().add(seat(spider)).subtract(rider.getVehicleAttachmentPos(spider));
        Box body = rider.getDimensions(net.minecraft.entity.EntityPose.STANDING).getBoxAt(base);
        Vec3d head = base.add(0, rider.getStandingEyeHeight(), 0).add(eyeOffset(rider, spider));
        Box combined = body.union(Box.of(head, .76, .76, .76)).union(spider.getBoundingBox());
        return combined.withMaxY(Math.max(combined.maxY, spider.getY() + 1.58));
    }

    // Histórico local de um tick. Não é persistido nem transmitido.
    private static final AttachmentType<History> HISTORY = AttachmentRegistry.create(
        Identifier.of("wildbonds", "wall_history"));

    public record History(WallPose previous, WallPose current) {}

    private WallPose flat() { return CACHE[code % CIRCLE]; }

    public static void sample(MobEntity spider) {
        History history = spider.getAttached(HISTORY);
        WallPose pose = get(spider);
        if (pose == null) {
            if (history == null) return;
            if (history.current.tilt == 0 || !spider.hasPassengers()) {
                spider.removeAttached(HISTORY);
                return;
            }
            pose = history.current.flat();
        }
        if (history == null || history.current != pose || history.previous != pose)
            spider.setAttached(HISTORY, new History(history == null ? pose.flat() : history.current, pose));
    }

    public static History history(Entity spider) {
        if (!supports(spider) || !spider.hasPassengers()) return null;
        return spider.getAttached(HISTORY);
    }

    public static Vec3d eyeOffsetAt(PlayerEntity rider, Entity spider, float delta) {
        History history = history(spider);
        if (history != null)
            return history.previous.eyeOffset(rider, spider).lerp(history.current.eyeOffset(rider, spider), delta);
        WallPose pose = get(spider);
        return pose == null ? Vec3d.ZERO : pose.eyeOffset(rider, spider);
    }
}
