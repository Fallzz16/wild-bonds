package dev.wildbonds.lab;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.*;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.util.ScreenshotRecorder;
import java.io.*;
import static dev.wildbonds.lab.WorldFixture.*;

public final class Telemetry implements ClientModInitializer {
    private long last, second=-1;
    private boolean saved, stopping;
    @Override public void onInitializeClient() {
        if (SNAP) return;
        if (DEMO) { DemoClient.register(); return; }
        var frames=writer("frames.csv","seconds,count,frame_ns,focused,paused,width,height,rx_avg,tx_avg");
        ClientLifecycleEvents.CLIENT_STOPPING.register(c -> frames.close());
        ClientTickEvents.END_CLIENT_TICK.register(c -> {
            if(done && !stopping) {
                stopping=true;
                frames.close();
                if(frames.checkError()) throw new IllegalStateException("Escrita de frames");
                System.out.println("WB-LAB COMPLETE "+TARGET);
                c.scheduleStop();
            }
        });
        WorldRenderEvents.END.register(context -> {
            if(start==0 || done || stopping) return;
            var c=net.minecraft.client.MinecraftClient.getInstance();
            long now=System.nanoTime();
            double s=(now-start)/1e9;
            if(last!=0) {
                frames.print(s+","+count+","+(now-last)+","+(c.isWindowFocused()?1:0)+","+(c.isPaused()?1:0));
                if((long)s!=second) {
                    second=(long)s;
                    var con=c.getNetworkHandler().getConnection();
                    frames.println(","+c.getWindow().getFramebufferWidth()+","+c.getWindow().getFramebufferHeight()+
                            ","+con.getAveragePacketsReceived()+","+con.getAveragePacketsSent());
                    frames.flush();
                } else frames.println(",,,,");
            }
            last=now;
            if(!saved && s>HEAT*0.75) {
                saved=true;
                System.out.println("WB-LAB settings distance="+c.options.getViewDistance().getValue()+
                  " simulation="+c.options.getSimulationDistance().getValue()+" vsync="+c.options.getEnableVsync().getValue()+
                  " fpsLimit="+c.options.getMaxFps().getValue()+" width="+c.getWindow().getFramebufferWidth()+
                  " height="+c.getWindow().getFramebufferHeight());
                ScreenshotRecorder.saveScreenshot(c.runDirectory, "WB-"+TARGET+".png", c.getFramebuffer(),
                        msg -> System.out.println("WB-LAB "+msg.getString()));
            }
        });
    }
}
