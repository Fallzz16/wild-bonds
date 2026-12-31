package dev.wildbonds.client;

import dev.wildbonds.mount.GroundSeat;
import dev.wildbonds.network.FlightInput;
import dev.wildbonds.persistence.GroundMounts;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import java.nio.file.*;
import java.io.IOException;
import org.lwjgl.glfw.GLFW;

public final class FlightKeys {
    private static final Path CONFIG=FabricLoader.getInstance().getConfigDir().resolve("wildbonds-voo-invertido.txt");
    private static boolean inverted;
    public static boolean riding(Entity p){
        return p!=null && p.getVehicle() instanceof MobEntity m && m.getFirstPassenger()==p
            && GroundMounts.saddled(m) && GroundSeat.forType(m.getType())==GroundSeat.AIR;
    }
    public static boolean yawKey(int key){
        var c=MinecraftClient.getInstance();
        return c.currentScreen==null && riding(c.player) && (key==GLFW.GLFW_KEY_Q || key==GLFW.GLFW_KEY_E);
    }
    static net.minecraft.text.Text controls(String id) {
        var options=MinecraftClient.getInstance().options;
        var up=(inverted?options.forwardKey:options.backKey).getBoundKeyLocalizedText();
        var down=(inverted?options.backKey:options.forwardKey).getBoundKeyLocalizedText();
        return net.minecraft.text.Text.translatable("wildbonds.flight."+(id.equals("ghast")?"balloon":"controls"),
            up,down,net.minecraft.text.Text.keybind("key.wildbonds.land"),options.leftKey.getBoundKeyLocalizedText(),
            options.rightKey.getBoundKeyLocalizedText(),options.jumpKey.getBoundKeyLocalizedText());
    }

    static void register(){
        try{if(Files.exists(CONFIG))inverted=Boolean.parseBoolean(Files.readString(CONFIG).trim());}
        catch(IOException e){dev.wildbonds.core.WildBonds.LOG.warn("Configuração de voo ilegível",e);}
        var land=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.wildbonds.land",GLFW.GLFW_KEY_Z,"key.categories.wildbonds"));
        var invert=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.wildbonds.invert_pitch",GLFW.GLFW_KEY_UNKNOWN,"key.categories.wildbonds"));
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            while(invert.wasPressed()){
                inverted=!inverted;
                try{Files.writeString(CONFIG,Boolean.toString(inverted));}
                catch(IOException e){dev.wildbonds.core.WildBonds.LOG.warn("Falha ao salvar orientação do voo",e);}
                if(c.player!=null)c.player.sendMessage(net.minecraft.text.Text.translatable(inverted?"wildbonds.flight.inverted":"wildbonds.flight.standard"),true);
            }
            boolean toggle=false;
            while(land.wasPressed())toggle=true;
            if(!riding(c.player) || !ClientPlayNetworking.canSend(FlightInput.ID))return;
            var orientation=dev.wildbonds.mount.DolphinPose.at(c.player.getVehicle(),1);
            if(orientation!=null){
                var nose=dev.wildbonds.mount.DolphinPose.forward(orientation);
                c.player.setYaw(dev.wildbonds.mount.DolphinPose.yaw(nose,c.player.getYaw()));
                c.player.setPitch((float)Math.toDegrees(Math.atan2(-nose.y,nose.horizontalLength())));
            }
            int keys=0;
            if(c.currentScreen==null && c.isWindowFocused()){
                if(c.options.forwardKey.isPressed())keys|=inverted?2:1;
                if(c.options.backKey.isPressed())keys|=inverted?1:2;
                long window=c.getWindow().getHandle();
                if(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_Q))keys|=4;
                if(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_E))keys|=8;
                if(c.options.rightKey.isPressed())keys|=16;
                if(c.options.leftKey.isPressed())keys|=32;
                if(toggle)keys|=64;
                if(c.player.getVehicle().getType()!=net.minecraft.entity.EntityType.GHAST || c.options.jumpKey.isPressed())keys|=128;
            }
            ClientPlayNetworking.send(new FlightInput(c.player.getVehicle().getId(),keys));
        });
    }
}
