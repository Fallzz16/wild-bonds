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
    final java.util.concurrent.ExecutorService writer=new java.util.concurrent.ThreadPoolExecutor(2,2,0L,java.util.concurrent.TimeUnit.SECONDS,
        new java.util.concurrent.ArrayBlockingQueue<>(24),new java.util.concurrent.ThreadPoolExecutor.CallerRunsPolicy());
    int ticks, warm,previous;
    double cx,cy,cz,range;
    net.minecraft.entity.decoration.ArmorStandEntity cam; int last;
    public void onInitializeClient(){
        ClientTickEvents.START_CLIENT_TICK.register(c->{
            if(++ticks==1){
                org.lwjgl.glfw.GLFW.glfwHideWindow(c.getWindow().getHandle());
                c.options.getViewDistance().setValue(4);
                c.options.getSimulationDistance().setValue(5);
                c.options.getMaxFps().setValue(45);
                c.options.getEnableVsync().setValue(false);
                c.getWindow().setVsync(false);
                c.getWindow().setWindowedSize(960,540);
            }
            if(ticks>12000 || Audit.done){
                writer.shutdown();
                if(writer.isTerminated())c.scheduleStop();
                return;
            }
            if(c.player==null){
                if(ticks%20==0 && c.currentScreen instanceof BackupPromptScreen prompt
                        && c.runDirectory.toPath().toAbsolutePath().normalize().getParent().getParent().endsWith("run-lab")){
                    for(var item:prompt.children()) if(item instanceof ButtonWidget button && button.active
                            && button.getMessage().getString().startsWith("Criar c")
                            && button.getMessage().getString().endsWith(" e carregar")){button.onPress();break;}
                }
                return;
            }
            if(Audit.ready && c.world!=null && c.currentScreen==null && ++warm>=20){
                Audit.start=true;
                c.options.hudHidden=true;
                if(!(c.world.getEntityById(Audit.actor) instanceof MobEntity m))return;
                if(cam==null)cam=new net.minecraft.entity.decoration.ArmorStandEntity(c.world,0,0,0);
                if(!(c.world.getEntityById(Audit.other) instanceof MobEntity b))return;
                c.setCameraEntity(cam);
                boolean pond=Audit.x==15;
                double size=Math.max(m.getHeight(),b.getHeight());
                boolean wing=Set.of("asas","voo","colmeia","favo").contains(Audit.scene);
                double targetX=(m.getX()+b.getX())*.5;
                double targetY=pond?Audit.y+.06:(m.getY()+b.getY())*.5+Math.max(.44,size*.55);
                double targetZ=(m.getZ()+b.getZ())*.5;
                double need=Math.max(1.86+size*.72,Math.abs(m.getX()-b.getX())*.53+size*.6+.84);
                if(wing) need=Math.max(Audit.scene.equals("asas")?1.77:2.45,need);
                if(pond) need=Math.max(2.95,need);
                if(Audit.scene.equals("musgante")) need=Math.max(4.0,need);
                if(Audit.scene.equals("salto")) need=Math.max(1.7,need-.58);
                boolean baby=Audit.confirmed>0 && Set.of("guara","colmeia","favo","novelo","saltador","suinos").contains(Audit.scene);
                if(baby){targetZ+=.67;targetY=Audit.y+.71;need=Math.max(3.42,need);}
                if(previous!=Audit.actor){
                    previous=Audit.actor;cx=targetX;cy=targetY;cz=targetZ;range=need;
                }
                cx+=(targetX-cx)*.14;cz+=(targetZ-cz)*.14;cy+=(targetY-cy)*.16;range+=(need-range)*.104;
                double r=range;
                double angle=(Audit.scene.equals("curral")?-.18:.16)*Math.sin(Audit.t*.037);
                double dx=r*Math.sin(angle),dz=r*Math.cos(angle);
                double up=r*(pond?.48:wing?.13:.185);
                double x=cx+dx,y=cy+up-cam.getStandingEyeHeight(),z=cz+dz;
                c.options.setPerspective(net.minecraft.client.option.Perspective.FIRST_PERSON);
                cam.setPosition(x,y,z);cam.prevX=x;cam.prevY=y;cam.prevZ=z;
                cam.setYaw(cam.prevYaw=180-(float)Math.toDegrees(angle));
                cam.headYaw=cam.prevHeadYaw=cam.getYaw();cam.setPitch(cam.prevPitch=(float)Math.toDegrees(Math.atan2(up,r)));
            }
        });
        net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.END.register(ctx->{
            var c=net.minecraft.client.MinecraftClient.getInstance();
            int t=Audit.t;
            if(t<2||cam==null||t==last||c.world==null||!(c.world.getEntityById(Audit.actor) instanceof MobEntity m))return;
            last=t;
            String name=Audit.scene;
            if(Integer.getInteger("wb.quality",0)==0 && t%4!=0)return;

            var pic=ScreenshotRecorder.takeScreenshot(c.getFramebuffer());
            writer.execute(()->{
            try(pic){
                var dir=c.runDirectory.toPath().resolve("screenshots");
                Files.createDirectories(dir);
                pic.writeTo(dir.resolve(name+"-"+t+".png"));
            }catch(IOException e){throw new UncheckedIOException(e);}
            });
        });
    }
}
