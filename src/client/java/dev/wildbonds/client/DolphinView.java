package dev.wildbonds.client;

import dev.wildbonds.mount.DolphinPose;
import dev.wildbonds.network.DolphinInput;
import dev.wildbonds.persistence.GroundMounts;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.DolphinEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import org.joml.Quaternionf;

/** A atitude é acumulada nos eixos do próprio golfinho, inclusive ao cruzar a vertical. */
public final class DolphinView {
    private DolphinView() {}
    private static DolphinEntity mount;
    private static PlayerEntity pilot;
    private static Quaternionf pose;
    private static float roll;
    private static long lastSent;
    private static boolean horizon;

    static void register() {
        var toggle=net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper.registerKeyBinding(
            new net.minecraft.client.option.KeyBinding("key.wildbonds.horizon",
                org.lwjgl.glfw.GLFW.GLFW_KEY_UNKNOWN,"key.categories.wildbonds"));
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            tick(c);
            while (toggle.wasPressed()) if (active(c.player)) horizon=!horizon;
        });
        net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback.EVENT.register((d,t)->{
            var c=MinecraftClient.getInstance();
            if (!horizon || c.options.hudHidden || c.currentScreen!=null || !active(c.player)
                || !c.options.getPerspective().isFirstPerson()) return;
            var q=DolphinPose.at(mount,t.getTickDelta(false));
            if (q==null) return;
            var local=q.transformInverse(new org.joml.Vector3f(0,1,0));
            float angle=(float)Math.atan2(local.x,local.y);
            var mat=d.getMatrices();
            mat.push();
            mat.translate(d.getScaledWindowWidth()/2f,d.getScaledWindowHeight()/2f,0);
            mat.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Z.rotation(-angle));
            int dy=Math.round(local.z*12);
            d.fill(-30,dy,-16,dy+1,0xca94eadd);
            d.fill(16,dy,30,dy+1,0xca94eadd);
            d.fill(-30,dy-3,-29,dy,0xca94eadd);
            d.fill(29,dy-3,30,dy,0xca94eadd);
            mat.pop();
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> release());
    }

    private static void release() {
        if (mount != null) DolphinPose.release(mount);
        mount = null;
        pilot = null;
        pose = null;
        roll = 0;
        lastSent = 0;
    }

    private static boolean active(Entity player) {
        return pilot != null && player == pilot && pilot.isAlive() && pilot.getVehicle() == mount
            && mount.isAlive() && mount.getFirstPassenger() == pilot;
    }

    private static void tick(MinecraftClient client) {
        var p = client.player;
        DolphinEntity m = p != null && p.isAlive() && p.getVehicle() instanceof DolphinEntity d
            && d.isAlive() && d.getFirstPassenger() == p && (d.isTouchingWater() || dev.wildbonds.persistence.MountSkills.airborne(d)) && !d.isInLava()
            && GroundMounts.saddled(d) ? d : null;
        if (m == null || dev.wildbonds.persistence.MountStep.moving(m)) {
            if (mount != null) release();
            return;
        }
        if (m != mount || pilot != p) {
            if (mount != null) release();
            mount = m;
            pilot = p;
            pose = DolphinPose.level(m.bodyYaw);
            turn(new Quaternionf(pose));
        }
        roll = 0;
        if (client.currentScreen == null && client.isWindowFocused()) {
            int direction = (client.options.rightKey.isPressed() ? 1 : 0) - (client.options.leftKey.isPressed() ? 1 : 0);
            float step = direction * 7.5f * DolphinPose.RAD;
            if (direction != 0 && turn(new Quaternionf(pose).rotateZ(step))) roll = step;
        }
        apply();
        long packed = DolphinPose.pack(pose);
        if ((lastSent != packed || p.age % 20 == 0) && ClientPlayNetworking.canSend(DolphinInput.ID)) {
            ClientPlayNetworking.send(new DolphinInput(m.getId(), packed));
            lastSent = packed;
        }
    }

    private static boolean turn(Quaternionf target) {
        target.normalize();
        if (!DolphinPose.fits(mount, pilot, target)) return false;
        pose = target;
        return true;
    }

    public static boolean moveMouse(Entity player, double dx, double dy) {
        if (!active(player)) return false;
        if (!Double.isFinite(dx) || !Double.isFinite(dy)) return true;
        float yaw = (float)(dx * -.15 * DolphinPose.RAD);
        float pitch = (float)(dy * .15 * DolphinPose.RAD);
        if (Float.isFinite(yaw) && Float.isFinite(pitch) && turn(new Quaternionf(pose).rotateY(yaw).rotateX(pitch)))
            apply();
        return true;
    }

    private static void apply() {
        DolphinPose.predict(mount, pose, roll);
        var ray = DolphinPose.forward(pose);
        float yaw = DolphinPose.yaw(ray, pilot.getYaw());
        pilot.setYaw(pilot.getYaw() + MathHelper.wrapDegrees(yaw - pilot.getYaw()));
        pilot.setPitch((float)Math.toDegrees(Math.atan2(-ray.y, ray.horizontalLength())));
        pilot.prevYaw = pilot.getYaw();
        pilot.prevPitch = pilot.getPitch();
    }

    static void level(PlayerEntity player) {
        if (!active(player)) return;
        if (turn(DolphinPose.level(pilot.getYaw()))) {
            roll = 0;
            apply();
        } else {
            player.sendMessage(Text.translatable("wildbonds.dolphin.tight"), true);
        }
    }

    public static Quaternionf camera(Entity player, float delta) {
        if (FlightKeys.riding(player)) {
            var air=DolphinPose.at(player.getVehicle(),delta);
            return air==null ? null : air.rotateY((float)Math.PI);
        }
        if (!active(player)) return null;
        var q = DolphinPose.at(mount, delta);
        return q == null ? null : q.rotateY((float)Math.PI);
    }
}
