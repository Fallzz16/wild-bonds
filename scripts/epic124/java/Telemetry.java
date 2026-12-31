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
                String id=Audit.scene;
                c.player.setYaw(0);c.player.setPitch(Audit.aim(id));
                int t=Audit.t;
                c.options.forwardKey.setPressed(Audit.forward(t,id));
                if(m instanceof net.minecraft.entity.passive.HorseEntity && c.player.getVehicle()==m && !c.isWindowFocused()){
                    try{
                        var method=Class.forName("dev.wildbonds.client.MountKeys").getDeclaredMethod("horse",net.minecraft.client.MinecraftClient.class,MobEntity.class);
                        method.setAccessible(true);
                        method.invoke(null,c,m);
                    }catch(ReflectiveOperationException e){throw new IllegalStateException(e);}
                }
                double orbit=switch(id){
                    case "nevastro"->34+t*.32;
                    case "ferrabras"->-76+t*.42;
                    case "morte"->56-t*.36;
                    case "aracnolula","cabranha"->39+t*.63;
                    case "mosassauro","cacharonte","rasgamar"->108-t*.36;
                    case "nautilarca"->-146+t*.65;
                    case "altaneiro","inferocino","vigilia","eremita"->99-t*.51;
                    case "ursabrasa"->123-t*.55;
                    case "colosso"->72+t*.46;
                    default->79-t*.54;
                };
                double theta=Math.toRadians(orbit);
                double radius=switch(id){
                    case "ferrabras"->7.8;
                    case "morte"->10.2;
                    case "nevastro"->10.4;
                    case "mosassauro","cacharonte"->19;
                    case "rasgamar"->15;
                    case "aracnolula"->10.3;
                    case "coralume"->3.68;
                    case "nautilarca"->9;
                    case "bastiao","colosso","eremita","ursabrasa"->6.4;
                    case "glaciarca","vigilia","musgante"->5.7;
                    case "altaneiro","inferocino","cabranha","micelion","aracnogolem"->3.79;
                    default->4.7;
                };
                double up=radius*(id.equals("morte")||id.equals("nevastro")?.12:.28);
                double focus=switch(id){
                    case "nevastro","morte"->4.3;
                    case "ferrabras"->2.55;
                    case "bastiao","colosso","eremita","glaciarca","ursabrasa","vigilia"->2.1;
                    case "altaneiro"->1.72;
                    case "musgante","inferocino"->1.5;
                    case "aracnolula","mosassauro","cacharonte","rasgamar","nautilarca"->1.18;
                    default->1.05;
                };
                if(id.equals("cacharonte")){
                    up=1.7;
                    if(t>51)up=Math.max(1.7, -17-m.getY());
                }
                double dx=radius*Math.sin(theta),dz=radius*Math.cos(theta);
                double oz=id.equals("aracnolula")?2.6:id.equals("nevastro")?2:id.equals("morte")?1.5:.4;
                double x=m.getX()+dx,y=m.getY()+focus+up-cam.getStandingEyeHeight(),z=m.getZ()+dz+oz;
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
            if(t<10||cam==null||t==last||c.world==null||!(c.world.getEntityById(Audit.actor) instanceof MobEntity m))return;
            last=t;
            String name=Audit.scene;
            if(t%10==0)dev.wildbonds.client.Observe.log(m,name,t);

            try(var pic=ScreenshotRecorder.takeScreenshot(c.getFramebuffer())){
                var dir=c.runDirectory.toPath().resolve("screenshots");
                Files.createDirectories(dir);
                pic.writeTo(dir.resolve(name+"-"+t+".png"));
                Audit.recorded=t;
            }catch(IOException e){throw new UncheckedIOException(e);}
        });
    }
}
