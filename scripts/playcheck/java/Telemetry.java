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
                c.getWindow().setWindowedSize(640,360);
            }
            if(ticks>12000 || Audit.done){c.scheduleStop();return;}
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
                boolean rider=Audit.ride&&Boolean.getBoolean("wb.rider");
                c.setCameraEntity(rider?c.player:cam);
                if(Audit.ride){c.player.setYaw(0);c.player.setPitch((Audit.scene.equals("ride-fiandeira")||Audit.scene.equals("ride-agulha"))?-42:rider?18:0);}
                c.options.forwardKey.setPressed(Audit.ride&&Audit.t<68);
                double r=Math.max(2.8,Math.max(m.getWidth(),m.getHeight())*2.25)+(Audit.ride?1.7:0);
                boolean wall=(Audit.scene.equals("ride-fiandeira")||Audit.scene.equals("ride-agulha"));
                double dx=r*.91,dz=r*(wall?-.42:.30);
                double up=m.isTouchingWater()?-.22:wall?-.3:r*.31;
                double x=m.getX()+dx,y=m.getY()+m.getHeight()*.56+up-cam.getStandingEyeHeight()+(Audit.ride?.5:0),z=m.getZ()+dz;
                c.options.setPerspective(Audit.ride?net.minecraft.client.option.Perspective.THIRD_PERSON_BACK:net.minecraft.client.option.Perspective.FIRST_PERSON);
                if(Audit.ride){
                    double k=3.7/Math.sqrt(dx*dx+dz*dz+up*up);
                    x-=dx*k;y-=up*k;z-=dz*k;
                }
                cam.setPosition(x,y,z);cam.prevX=x;cam.prevY=y;cam.prevZ=z;
                cam.setYaw(cam.prevYaw=(float)Math.toDegrees(Math.atan2(dx,-dz)));
                cam.headYaw=cam.prevHeadYaw=cam.getYaw();cam.setPitch(cam.prevPitch=(float)Math.toDegrees(Math.atan2(up,r)));
            }
        });
        net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.END.register(ctx->{
            var c=net.minecraft.client.MinecraftClient.getInstance();
            int t=Audit.t;
            if(t<2||cam==null||t==last||c.world==null||!(c.world.getEntityById(Audit.actor) instanceof MobEntity m))return;
            last=t;
            String name=Audit.scene;
            dev.wildbonds.client.Observe.log(m,name,t);

            try(var pic=ScreenshotRecorder.takeScreenshot(c.getFramebuffer())){
                var dir=c.runDirectory.toPath().resolve("screenshots");
                Files.createDirectories(dir);
                pic.writeTo(dir.resolve(name+"-"+t+".png"));
            }catch(IOException e){throw new UncheckedIOException(e);}
        });
    }
}
