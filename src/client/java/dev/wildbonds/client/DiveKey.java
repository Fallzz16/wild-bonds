package dev.wildbonds.client;

import dev.wildbonds.mount.GroundSeat;
import dev.wildbonds.network.DiveInput;
import dev.wildbonds.persistence.GroundMounts;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

final class DiveKey {
    private static KeyBinding key;
    private static int lastMount = -1;
    private static boolean lastHeld;

    static void register() {
        key = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.wildbonds.dive", GLFW.GLFW_KEY_C, "key.categories.wildbonds"));
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            lastMount = -1;
            lastHeld = false;
        });
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || !(client.player.getVehicle() instanceof MobEntity mount)
                    || !GroundMounts.saddled(mount)) {
                lastMount = -1;
                return;
            }
            var seat = GroundSeat.forType(mount.getType());
            if ((seat!=GroundSeat.TURTLE && seat!=GroundSeat.SPIDER) || !ClientPlayNetworking.canSend(DiveInput.ID)) {
                lastMount=-1;
                return;
            }
            boolean held = key.isPressed() && client.currentScreen == null && client.isWindowFocused();
            if (lastMount != mount.getId() || lastHeld != held) {
                ClientPlayNetworking.send(new DiveInput(mount.getId(), held));
                lastMount = mount.getId();
                lastHeld = held;
            }
        });
    }

    static boolean held() { return key.isPressed(); }
    static Text label() { return key.getBoundKeyLocalizedText(); }
}
