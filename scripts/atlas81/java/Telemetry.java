package dev.wildbonds.lab;
import java.util.*;
import dev.wildbonds.persistence.Audit;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;



public class Telemetry implements ClientModInitializer {

    int ticks; long start; List<Long> samples=new ArrayList<>();
    public void onInitializeClient() {
        ClientTickEvents.START_CLIENT_TICK.register(c -> {
            if (++ticks == 1) {
                org.lwjgl.glfw.GLFW.glfwHideWindow(c.getWindow().getHandle());
                c.options.getViewDistance().setValue(6);
                c.options.getSimulationDistance().setValue(5);
                c.options.getMaxFps().setValue(260); c.options.getEnableVsync().setValue(false);c.getWindow().setVsync(false);
                c.options.getFov().setValue(47);
                c.getWindow().setWindowedSize(1440,810);
                c.options.getGamma().setValue(1.0);
            }
            if (Audit.done || ticks > 1800) { c.scheduleStop(); return; }
            if (c.player == null) {
                if(ticks%20==0 && c.currentScreen!=null) {
                    var screen=c.currentScreen;
                    System.out.println("CROWD SCREEN "+screen.getClass()+" "+screen.getTitle().getString());
                    for(var child:screen.children()) if(child instanceof net.minecraft.client.gui.widget.ButtonWidget button) {
                        String label=button.getMessage().getString();
                        System.out.println("CROWD BUTTON "+label);
                        if(button.active && label.startsWith("Criar c") && label.endsWith(" e carregar") && screen instanceof net.minecraft.client.gui.screen.world.BackupPromptScreen){
                            button.onPress();
                            break;
                        }
                    }
                }
                return;
            }
            if(Audit.stage<32)return;
            int frame=++step;
            if(frame==1)c.options.getFov().setValue(41);
            if(frame==25)show(c,6);
            if(frame==60)save(c,"familia");
            if(frame==65)show(c,10);
            if(frame==90)save(c,"genes");
            if(frame==95)show(c,3);
            if(frame==110)save(c,"livros");
            if(frame==112)show(c,8);
            if(frame==123)save(c,"manejo");
            if(frame==125)show(c,2);
            if(frame==155)save(c,"especies");
            if(frame==160){
                c.setScreen(null);
                try{
                    var ctr=Class.forName("dev.wildbonds.client.CompanionWheel").getDeclaredMethod("preview");
                    ctr.setAccessible(true);
                    c.setScreen((net.minecraft.client.gui.screen.Screen)ctr.invoke(null));
                }catch(Exception ex){throw new RuntimeException(ex);}
            }
            if(frame==185)save(c,"radial");
            if(frame==195)c.setScreen(null);
            if(frame==215)save(c,"hud");
            if(frame==219)show(c,6);
            if(frame==240&&c.currentScreen instanceof dev.wildbonds.client.AtlasScreen screen){
                var key=c.player.getUuidAsString();
                try{
                    var field=screen.getClass().getDeclaredField("data");field.setAccessible(true);
                    var n=(net.minecraft.nbt.NbtCompound)field.get(screen);
                    key=n.getList("rows",10).getCompound(0).getString("key");
                }catch(Exception ex){throw new RuntimeException(ex);}
                net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.send(new dev.wildbonds.persistence.Atlas.Query(6,key,"=Registro WB-A01"));
            }
            if(frame==248)show(c,6);
            if(frame==263&&c.currentScreen instanceof dev.wildbonds.client.AtlasScreen screen){
                try{
                    var field=screen.getClass().getDeclaredField("log");field.setAccessible(true);
                    if(!field.get(screen).toString().contains("Registro WB-A01"))throw new IllegalStateException("Nota perdida");
                    System.out.println("ATLAS nota recuperada");
                }catch(Exception ex){throw new RuntimeException(ex);}
            }
            if(frame>270)Audit.done=true;
        });
    }
    int step;
    void show(MinecraftClient c,int page){
        c.setScreen(null);
        net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.send(new dev.wildbonds.persistence.Atlas.Query(page,"",""));
    }
    void save(MinecraftClient c,String id){
        System.out.println("ATLAS "+id+" "+c.currentScreen);
        net.minecraft.client.util.ScreenshotRecorder.saveScreenshot(c.runDirectory,id+".png",c.getFramebuffer(),msg->{});
    }
}
