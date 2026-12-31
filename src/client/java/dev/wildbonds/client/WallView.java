package dev.wildbonds.client;

import dev.wildbonds.mount.WallPose;
import dev.wildbonds.persistence.GroundMounts;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;

/** Mantém o mouse no referencial da sela e envia ao jogo a direção real da mira. */
public final class WallView {
    private WallView() {}
    private static final float RAD = (float)(Math.PI / 180);
    private static KeyBinding toggle;
    private static boolean level;
    private static PlayerEntity pilot;
    private static MobEntity mount;
    private static float heading, yaw, pitch;

    static void register() {
        toggle = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.wildbonds.wall_camera", GLFW.GLFW_KEY_V, "key.categories.wildbonds"));
        ClientTickEvents.END_CLIENT_TICK.register(WallView::update);
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> reset(false));
    }

    static Text key() { return toggle.getBoundKeyLocalizedText(); }

    private static void update(MinecraftClient client) {
        var player = client.player;
        MobEntity spider = player != null && player.isAlive() && player.getVehicle() instanceof MobEntity s
            && WallPose.supports(s) && s.isAlive() && GroundMounts.saddled(s) ? s : null;
        while (toggle.wasPressed()) {
            if (spider == null) {
                DolphinView.level(player);
                continue;
            }
            level = !level;
            player.sendMessage(Text.translatable(level ? "wildbonds.climb.level" : "wildbonds.climb.tilt"), true);
        }
        WallPose pose = WallPose.get(spider);
        if (pilot != null && mount == spider && pose == null) {
            WallPose.History last = WallPose.history(spider);
            if (last != null && last.current().tilt == 0) pose = last.current();
        }
        if (pilot != null && (pilot != player || mount != spider || pose == null || level))
            reset(player == pilot && pilot.isAlive());
        if (pose == null || level) return;
        pose = pose.surface();
        if (pilot == null) {
            pilot = player;
            mount = spider;
            yaw = MathHelper.wrapDegrees(player.getYaw() - pose.yaw);
            pitch = MathHelper.clamp(player.getPitch(), -89.9f, 89.9f);
        }
        heading = pose.yaw;
        aim(pose);
    }

    private static void reset(boolean restore) {
        if (restore && pilot != null) orient(heading + yaw, pitch);
        pilot = null;
        mount = null;
    }

    private static void orient(float worldYaw, float worldPitch) {
        pilot.setYaw(pilot.getYaw() + MathHelper.wrapDegrees(worldYaw - pilot.getYaw()));
        pilot.setPitch(worldPitch);
        pilot.prevYaw = pilot.getYaw();
        pilot.prevPitch = pilot.getPitch();
    }

    private static void aim(WallPose pose) {
        double a = yaw * RAD;
        double b = pitch * RAD;
        Vec3d ray = pose.forward.multiply(Math.cos(a) * Math.cos(b))
            .subtract(pose.left.multiply(Math.sin(a) * Math.cos(b))).subtract(pose.up.multiply(Math.sin(b)));
        double horizontal = ray.horizontalLength();
        orient(horizontal < .00001 ? pose.yaw : (float)Math.toDegrees(Math.atan2(-ray.x, ray.z)),
            (float)Math.toDegrees(Math.atan2(-ray.y, horizontal)));
    }

    public static boolean moveMouse(Entity player, double dx, double dy) {
        if (!active(player)) return false;
        WallPose pose = WallPose.get(mount);
        if (pose == null || !Double.isFinite(dx) || !Double.isFinite(dy)) return false;
        yaw = MathHelper.wrapDegrees(yaw + (float)dx * .15f);
        pitch = MathHelper.clamp(pitch + (float)dy * .15f, -89.9f, 89.9f);
        aim(pose.surface());
        return true;
    }

    private static boolean active(Entity player) {
        return pilot != null && player == pilot && pilot.getVehicle() == mount && pilot.isAlive()
            && mount.isAlive() && !level;
    }

    private static Quaternionf surface(WallPose pose) {
        return new Quaternionf().rotationY(-pose.yaw * RAD).rotateX(-pose.tilt * RAD)
            .rotateY(pose.rotation * RAD);
    }

    public static Quaternionf surface(WallPose.History h, float delta) {
        return surface(h.previous()).slerp(surface(h.current()), MathHelper.clamp(delta, 0, 1));
    }

    public static Quaternionf camera(Entity player, float delta) {
        return camera(player,delta,false);
    }

    public static Quaternionf camera(Entity player,float delta,boolean rear) {
        if (!active(player)) return null;
        WallPose.History history = WallPose.history(mount);
        if (history == null) return null;
        // Na subida, olhar para cima antes de tocar a parede empurrava a
        // câmera traseira para dentro do bloco. Abra o ângulo durante o giro,
        // antes do teste de colisão. A mira continua usando o pitch original.
        float viewPitch=pitch;
        if(rear){
            float tilt=Math.abs(MathHelper.lerp(MathHelper.clamp(delta,0,1),
                history.previous().tilt,history.current().tilt));
            float u=MathHelper.clamp(tilt/90f,0,1);
            viewPitch=MathHelper.lerp(u*u*(3-2*u),pitch,Math.max(pitch,18f));
        }
        // A mira gira com a superfície. A aranha segue a mira sem que o giro do corpo volte a girar a câmera.
        return surface(history.previous().surface())
            .slerp(surface(history.current().surface()), MathHelper.clamp(delta, 0, 1))
            .rotateY((180 - yaw) * RAD).rotateX(-viewPitch * RAD);
    }

    public static Vec3d sight(Entity player, float delta) {
        Quaternionf q = camera(player, delta);
        return q == null ? null : new Vec3d(q.transform(new Vector3f(0, 0, -1)));
    }
}
