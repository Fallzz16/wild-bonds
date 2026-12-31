package dev.wildbonds.lab;
import java.util.*;
import dev.wildbonds.persistence.Audit;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;



public class Telemetry implements ClientModInitializer {

    int ticks;
    public void onInitializeClient() {
        ClientTickEvents.START_CLIENT_TICK.register(c -> {
            if (++ticks == 1) {
                org.lwjgl.glfw.GLFW.glfwHideWindow(c.getWindow().getHandle());
                c.options.getViewDistance().setValue(6);
                c.options.getSimulationDistance().setValue(5);
                c.options.getMaxFps().setValue(260); c.options.getEnableVsync().setValue(false);c.getWindow().setVsync(false);
                c.options.getFov().setValue(72);
                c.getWindow().setWindowedSize(960,540);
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
        });
        WorldRenderEvents.START.register(x->{
            start=System.nanoTime();
            alloc=bean.getThreadAllocatedBytes(Thread.currentThread().threadId());
        });
        WorldRenderEvents.END.register(x->{
            if(Audit.stage<200)return;
            if(Audit.stage>=600) {
                if(!Audit.done) {
                    stats("world",world);stats("interval",interval);stats("allocKB",memory);stats("tick",Audit.serverTimes);
                    dev.wildbonds.client.Parity.verify();
                    System.out.println("CROWD DONE");
                    Audit.done=true;
                }
                return;
            }
            long now=System.nanoTime();
            if(last>0)interval.add(now-last);last=now;
            world.add(now-start);
            memory.add((bean.getThreadAllocatedBytes(Thread.currentThread().threadId())-alloc)*1000);
            if(world.size()==20)System.out.println("CROWD visible "+MinecraftClient.getInstance().worldRenderer.getEntitiesDebugString());
        });
    }
    private long start,last,alloc;
    private final com.sun.management.ThreadMXBean bean=(com.sun.management.ThreadMXBean)java.lang.management.ManagementFactory.getThreadMXBean();
    private final List<Long> world=new ArrayList<>(),interval=new ArrayList<>(),memory=new ArrayList<>();
    private void stats(String key,List<Long> samples) {
        var a=samples.stream().mapToLong(Long::longValue).sorted().toArray();
        int n=a.length;
        if(n>0)System.out.printf(Locale.ROOT,"CROWD %s n=%d avg=%.4f med=%.4f p95=%.4f%n",key,n,Arrays.stream(a).average().getAsDouble()/1e6,a[n/2]/1e6,a[n*95/100]/1e6);
    }
}
