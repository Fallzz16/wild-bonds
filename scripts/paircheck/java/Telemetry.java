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
    final java.util.concurrent.ExecutorService writer=new java.util.concurrent.ThreadPoolExecutor(1,1,0L,java.util.concurrent.TimeUnit.SECONDS,
        new java.util.concurrent.ArrayBlockingQueue<>(6),new java.util.concurrent.ThreadPoolExecutor.CallerRunsPolicy());
    int ticks, warm,previous;
    double cx,cy,cz,range;
    net.minecraft.entity.decoration.ArmorStandEntity cam; int last;
    public void onInitializeClient(){
        ClientTickEvents.START_CLIENT_TICK.register(c->{
            if(++ticks==1){
                org.lwjgl.glfw.GLFW.glfwHideWindow(c.getWindow().getHandle());
                c.options.getGuiScale().setValue(1);c.options.getViewDistance().setValue(4);
                c.options.getSimulationDistance().setValue(5);
                c.options.getMaxFps().setValue(40);
                c.options.getEnableVsync().setValue(false);
                c.getWindow().setVsync(false);
                c.getWindow().setWindowedSize(1680,1200);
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
                c.setScreen(new Monitor());Audit.start=true;
            }
        });
    }
    private class Monitor extends Screen {
        Monitor(){super(Text.literal("WB-A01"));}
        public boolean shouldPause(){return false;}
        void draw(DrawContext g,MobEntity m,double x,double y,float scale){
            var tilt=new org.joml.Quaternionf().rotateX(-.035f);
            var angle=new org.joml.Quaternionf().rotateZ((float)Math.PI).mul(tilt);
            InventoryScreen.drawEntity(g,(float)x,(float)y,scale,new org.joml.Vector3f(),angle,tilt,m);
        }
        @Override public void render(DrawContext g,int mx,int my,float delta){
            var group=Audit.pairs;
            int batch=Audit.batch,t=Audit.t;
            boolean detail=Integer.getInteger("wb.quality",0)>0;
            int period=detail?1:4;
            if(group.isEmpty()||Audit.done||client.world==null||t<(detail?-1:2))return;
            boolean baseline=t<0;
            g.getMatrices().push();g.getMatrices().scale(width/1680f,height/1200f,1);
            g.fill(0,0,1680,1200,0xffcee1dd);g.draw();
            int visible=0;
            for(int i=0;i<group.size();i++){
                var d=group.get(i);
                if(!(client.world.getEntityById(d.left) instanceof MobEntity a)
                    ||!(client.world.getEntityById(d.right) instanceof MobEntity b))continue;
                visible++;
                int x=i%6*280+140,y=i/6*240;
                float size=Math.max(a.getHeight(),b.getHeight());
                double range=Math.max(size,Math.max(a.getWidth(),b.getWidth()));
                double up=Math.max(a.getY()+a.getHeight(),b.getY()+b.getHeight())-d.ground;
                double down=Math.max(.0,d.ground-Math.min(a.getY(),b.getY()));
                float scale=(float)Math.min(49,Math.min(96/(Math.max(up,size)+down+.32),245/(Math.abs(a.getX()-b.getX())+2.25*range)));
                double dx=(a.getX()-b.getX())*.5;
                double bottom=y+103-down*scale;
                if((batch!=previous||t-last>=period)&&t<=110)System.out.printf(Locale.ROOT,"WBPX %s %d %.2f %.2f %.2f %.2f%n",d.key,t,scale,dx,a.bodyYaw,b.bodyYaw);
                g.enableScissor(x-140,y,x+140,y+120);
                draw(g,a,x-dx*scale,bottom-(a.getY()-d.ground)*scale,scale);
                g.disableScissor();
                g.enableScissor(x-140,y+120,x+140,y+240);
                draw(g,b,x+dx*scale,bottom+120-(b.getY()-d.ground)*scale,scale);
                g.disableScissor();
            }
            g.getMatrices().pop();g.draw();
            if(previous==batch && (baseline?last==-1:t-last<period) || visible==0 || Audit.done || t>125 && t-last<16)return;
            previous=batch;last=t;
            var pic=ScreenshotRecorder.takeScreenshot(client.getFramebuffer());
            writer.execute(()->{
                try(pic){
                    var dir=client.runDirectory.toPath().resolve("screenshots");
                    Files.createDirectories(dir);
                    pic.writeTo(dir.resolve(baseline?"before-"+batch+".png":"batch-"+batch+"-"+t+".png"));
                }catch(IOException ex){throw new UncheckedIOException(ex);}
            });
        }
    }
}
