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
                c.getWindow().setWindowedSize(960,540);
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
                c.setCameraEntity(cam);
                c.player.setYaw(0);c.player.setPitch(0);
                int t=Audit.t;
                c.options.forwardKey.setPressed(t>=158&&t<175);
                boolean riding=Audit.ride;
                boolean child=t>=76 && t<136;
                double theta=Math.toRadians(!riding?(child?-42+(t-76)*.56:33-t*.54):t<206?106-(t-136)*.94:65-(t-206)*.85);
                double radius=child?1.51:!riding?4.2:t<206?4.7:5.1;
                double up=child?.29:riding?(t<206?1.15:.81+1.75*Math.min(1,Math.max(0,(t-237)/48.))):.8;
                double focus=child?.379:riding?1.84:1.21;
                double ox=!riding&&!child?-.52:0;
                double dx=radius*Math.sin(theta),dz=radius*Math.cos(theta);
                double x=m.getX()+dx+ox,y=m.getY()+focus+up-cam.getStandingEyeHeight(),z=m.getZ()+dz;
                c.options.setPerspective(net.minecraft.client.option.Perspective.FIRST_PERSON);
                cam.setPosition(x,y,z);cam.prevX=x;cam.prevY=y;cam.prevZ=z;
                cam.setYaw(cam.prevYaw=(float)Math.toDegrees(Math.atan2(dx,-dz)));
                cam.headYaw=cam.prevHeadYaw=cam.getYaw();cam.setPitch(cam.prevPitch=(float)Math.toDegrees(Math.atan2(up,radius)));
            }
        });
        net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.AFTER_ENTITIES.register(ctx->{
            var c=net.minecraft.client.MinecraftClient.getInstance();
            if(cam==null||c.getCameraEntity()!=cam||c.player==null||!c.player.hasVehicle()||ctx.matrixStack()==null||ctx.consumers()==null)return;
            // WorldRenderer skips the local player when a detached camera is in use.
            float dt=c.getRenderTickCounter().getTickDelta(false);
            var d=c.player.getLerpedPos(dt).subtract(ctx.camera().getPos());
            var renderer=c.getEntityRenderDispatcher();
            renderer.render(c.player,d.x,d.y,d.z,c.player.getYaw(),dt,ctx.matrixStack(),ctx.consumers(),renderer.getLight(c.player,dt));
        });
        net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents.END.register(ctx->{
            var c=net.minecraft.client.MinecraftClient.getInstance();
            int t=Audit.t;
            if(t<2||cam==null||t==last||c.world==null||!(c.world.getEntityById(Audit.actor) instanceof MobEntity m))return;
            last=t;
            String name="glaciarca";
            if(t%10==0)dev.wildbonds.client.Observe.log(m,name,t);

            try(var pic=ScreenshotRecorder.takeScreenshot(c.getFramebuffer())){
                var dir=c.runDirectory.toPath().resolve("screenshots");
                Files.createDirectories(dir);
                pic.writeTo(dir.resolve(name+"-"+t+".png"));
            }catch(IOException e){throw new UncheckedIOException(e);}
        });
    }
}
