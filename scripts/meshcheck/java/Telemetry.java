package dev.wildbonds.lab;

import dev.wildbonds.persistence.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.world.BackupPromptScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Ativa o estúdio só após a confirmação do laboratório isolado. */
public final class Telemetry implements ClientModInitializer {
    int ticks, warm;
    dev.wildbonds.client.GroupStudio studio;
    public void onInitializeClient(){
        ClientTickEvents.START_CLIENT_TICK.register(c->{
            if(++ticks==1){
                org.lwjgl.glfw.GLFW.glfwHideWindow(c.getWindow().getHandle());
                if(Boolean.getBoolean("wb.eyes"))c.options.getGuiScale().setValue(1);
                c.options.getViewDistance().setValue(4);
                c.options.getSimulationDistance().setValue(5);
                c.options.getMaxFps().setValue(180);
                c.options.getEnableVsync().setValue(false);
                c.getWindow().setVsync(false);
                c.getWindow().setWindowedSize(640,480);
            }
            if(ticks>12000 || studio!=null && studio.finished){c.scheduleStop();return;}
            if(c.player==null){
                if(ticks%20==0 && c.currentScreen instanceof BackupPromptScreen prompt
                        && c.runDirectory.toPath().toAbsolutePath().normalize().getParent().getParent().endsWith("run-lab")){
                    for(var item:prompt.children()) if(item instanceof ButtonWidget button && button.active
                            && button.getMessage().getString().startsWith("Criar c")
                            && button.getMessage().getString().endsWith(" e carregar")){button.onPress();break;}
                }
                return;
            }
            if(Audit.ready && c.world!=null && c.currentScreen==null && ++warm>=20) {
                if(studio==null)studio=new dev.wildbonds.client.GroupStudio(c.runDirectory.toPath().resolve("screenshots"));
                c.setScreen(studio);
            }
        });
    }
}
