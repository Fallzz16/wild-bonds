package dev.wildbonds.mount;

import net.fabricmc.fabric.api.attachment.v1.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/** Eixos locais da sela. +Z aponta para o focinho, +Y para o piloto, +X para a esquerda. */
public final class DolphinPose {
    private DolphinPose() {}
    public static final float RAD = (float)(Math.PI / 180);
    private static final AttachmentType<Long> POSE = AttachmentRegistry.<Long>builder()
        .syncWith(PacketCodecs.VAR_LONG, AttachmentSyncPredicate.all())
        .buildAndRegister(Identifier.of("wildbonds","dolphin_pose"));
    private static final AttachmentType<Visual> VISUAL = AttachmentRegistry.create(
        Identifier.of("wildbonds","dolphin_visual"));

    public static void register() {}
    public static Quaternionf level(float yaw) { return new Quaternionf().rotationY(-yaw * RAD); }
    public static Vec3d forward(Quaternionf q) { return new Vec3d(q.transform(new Vector3f(0, 0, 1))); }
    public static Vec3d up(Quaternionf q) { return new Vec3d(q.transform(new Vector3f(0, 1, 0))); }
    public static float yaw(Vec3d ray, float fallback) {
        return ray.horizontalLengthSquared() < 1e-8 ? fallback : (float)Math.toDegrees(Math.atan2(-ray.x, ray.z));
    }

    private static long component(float f) { return Math.round(f * 32767) & 65535L; }
    public static long pack(Quaternionf q) {
        return component(q.x) << 48 | component(q.y) << 32 | component(q.z) << 16 | component(q.w);
    }
    public static Quaternionf unpack(long value) {
        Quaternionf q = new Quaternionf((short)(value >> 48) / 32767f, (short)(value >> 32) / 32767f,
            (short)(value >> 16) / 32767f, (short)value / 32767f);
        return Math.abs(q.lengthSquared() - 1f) < .001f ? q.normalize() : null;
    }
    public static void publish(MobEntity m, Quaternionf q) {
        long value = pack(q);
        if (m.getAttachedOrElse(POSE, 0L) != value) m.setAttached(POSE, value);
    }
    public static void clear(MobEntity m) {
        if (m.hasAttached(POSE)) m.removeAttached(POSE);
    }

    private static final class Visual {
        Quaternionf previous, current;
        long code;
        float time;
        boolean pilot;
        float roll;
    }

    // O piloto vê o próprio mouse imediatamente. Para observadores, interpola as amostras do servidor.
    public static void predict(MobEntity m, Quaternionf q, float roll) {
        Visual view = m.getAttachedOrCreate(VISUAL, Visual::new);
        view.current = new Quaternionf(q);
        view.pilot = true;
        view.roll = roll;
    }
    public static void release(MobEntity m) { m.removeAttached(VISUAL); }

    public static Quaternionf at(Entity m, float delta) {
        if (m == null || (m.getType() != EntityType.DOLPHIN && GroundSeat.forType(m.getType()) != GroundSeat.AIR) || !m.hasPassengers() || dev.wildbonds.persistence.Mutation.walking(m)) return null;
        if (!m.getWorld().isClient) return unpack(m.getAttachedOrElse(POSE, 0L));
        Visual v = m.getAttached(VISUAL);
        if (v != null && v.pilot) return new Quaternionf(v.current).rotateZ((delta - 1) * v.roll);
        long code = m.getAttachedOrElse(POSE, 0L);
        if (code == 0) return null;
        if (v == null) v = m.getAttachedOrCreate(VISUAL, Visual::new);
        float now = m.age + delta;
        if (v.code != code) {
            Quaternionf next = unpack(code);
            if (next == null) return null;
            v.previous = v.current == null ? next : v.current;
            v.current = next;
            v.code = code;
            v.time = now;
        }
        return new Quaternionf(v.previous).slerp(v.current, MathHelper.clamp(now - v.time, 0, 1));
    }

    public static float breachPitch(MobEntity m,float dt){
        if(dev.wildbonds.persistence.Mutation.of(m)!=dev.wildbonds.persistence.Mutation.CACHARONTE)return 0;
        float t=dev.wildbonds.persistence.Powers.age(m,dt);
        if(t<0)return 0;
        float launched=dev.wildbonds.persistence.Powers.sinceLaunch(m,dt);
        float air=launched>=t-8.01f?0:launched;
        float land=dev.wildbonds.persistence.Powers.splash(m,dt);
        if(land>=0)return .21f*EpicTiming.pulse(land,-4,0,6)-.062f*EpicTiming.pulse(land,3,8,16);
        return .112f*EpicTiming.pulse(t,0,4,8)-.34f*EpicTiming.ease(t,4,11)+.55f*EpicTiming.ease(air,2,18);
    }
    static Vec3d neck(MobEntity m){
        var q=at(m,1);
        if(q==null)q=level(m.bodyYaw);
        return neck(m,q,0);
    }
    // Rotate the leather pad around the scaled whale, then the whale around the mount pivot.
    public static Vec3d neck(MobEntity m,Quaternionf q,float dt){
        float size=m.getScale();
        float center=(float)pivot(m);
        var pad=new Vector3f(0,.5868f,1.0112f).rotateX(breachPitch(m,dt)).mul(size);
        pad.y+=.114f*size-center;
        return new Vec3d(q.transform(pad)).add(0,center,0);
    }
    public static double pivot(Entity m) { return m.getHeight() * .5; }
    public static double riderPivot(Entity m, Entity rider) {
        double seat=m instanceof MobEntity mob && GroundSeat.forType(m.getType())==GroundSeat.AIR
            ? dev.wildbonds.persistence.GreatFlightForm.seatHeight(mob) : m.getHeight()*GroundSeat.DOLPHIN.height;
        if(dev.wildbonds.persistence.Mutation.of(m)==dev.wildbonds.persistence.Mutation.CACHARONTE)
            return rider.getVehicleAttachmentPos(m).y;
        if(m instanceof MobEntity mob)seat=BackSupport.level(mob,seat);
        return pivot(m) - seat + rider.getVehicleAttachmentPos(m).y;
    }
    public static double perchShift(Entity mount){
        if(mount instanceof MobEntity m && dev.wildbonds.persistence.GreatFlightForm.active(m)
                && dev.wildbonds.persistence.Flight.below(m))
            return BackSupport.level(m,dev.wildbonds.persistence.GreatFlightForm.seatHeight(m))-RidingSpace.anchor(m,GroundSeat.AIR).y;
        return 0;
    }
    public static Vec3d eyeOffset(PlayerEntity rider, Entity m, Quaternionf q) {
        double radius = rider.getStandingEyeHeight() - riderPivot(m, rider);
        return up(q).multiply(radius).add(0, perchShift(m)-radius, 0);
    }

    // Conserva a caixa nativa e protege também a posição real dos olhos durante os giros.
    static Box envelope(MobEntity m, PlayerEntity p, Quaternionf q, Box body) {
        Vec3d head = m.getPos().add(GroundSeat.DOLPHIN.anchor(m))
            .subtract(p.getVehicleAttachmentPos(m)).add(0, p.getStandingEyeHeight(), 0)
            .add(eyeOffset(p, m, q));
        return body.union(m.getBoundingBox()).union(Box.of(head, .64, .64, .64));
    }

    public static boolean fits(MobEntity m, PlayerEntity p, Quaternionf q) {
        Box box = envelope(m, p, q, RidingSpace.riderBox(m, p, GroundSeat.DOLPHIN));
        var world = m.getWorld();
        return RidingSpace.loaded(world, box) && world.isSpaceEmpty(p, box)
            && !RidingSpace.touchesLava(world, box);
    }
}
