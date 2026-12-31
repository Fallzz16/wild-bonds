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
            c.options.hudHidden=true;
            if(Audit.stage>=32)c.options.getFov().setValue(Audit.moving?48:Audit.stage==34||Audit.stage==35?45:41);
        });
        WorldRenderEvents.START.register(x->start=System.nanoTime());
        WorldRenderEvents.END.register(x->{
            var c=MinecraftClient.getInstance();
            if(Audit.stage==Audit.shot||Audit.stage==0||c.world==null)return;
            int n=0;
            for(var e:c.world.getEntities()){
                var form=dev.wildbonds.persistence.Mutation.of(e);
                if(form!=null) n++;
            }
            if(n!=(Audit.stage==39?60:Audit.stage>31?3:Audit.stage==1?6:20))return;
            if(Audit.moving){
                int t=Audit.step;
                if(t>=9 && t<58 && last!=t){
                    net.minecraft.client.util.ScreenshotRecorder.saveScreenshot(c.runDirectory,"passo-"+Audit.stage+"-"+String.format("%02d",t)+".png",c.getFramebuffer(),msg->{});
                    last=t;
                }
                if(t>=62){
                    System.out.println("GAIT PASS "+Audit.stage+" entities "+n);
                    last=-1;
                    Audit.shot=Audit.stage;
                }
                return;
            }
            if(then==0)then=ticks;
            if(ticks-then<(Audit.stage>31?20:10))return;
            if(Audit.stage==39){
                if(ticks-then<100)return;
                samples.add(System.nanoTime()-start);
                if(ticks-then<340)return;
                Collections.sort(samples);
                int size=samples.size();
                System.out.println("GENOME frames "+size+" median "+samples.get(size/2)+" p95 "+samples.get(size*95/100));
            }
            then=0;
            System.out.println("GALLERY "+Audit.stage+" entities "+n+" "+c.worldRenderer.getEntitiesDebugString());
            net.minecraft.client.util.ScreenshotRecorder.saveScreenshot(c.runDirectory,"pares-"+Audit.stage+".png",c.getFramebuffer(),msg->{});
            if(Audit.stage==31)dev.wildbonds.client.VerifyMesh.run();
            Audit.shot=Audit.stage;
        });
    }
    int then,last=-1;
}
