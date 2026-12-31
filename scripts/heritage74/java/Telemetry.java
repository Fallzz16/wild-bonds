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
                if(Audit.estuary)c.options.getGuiScale().setValue(1);
                c.options.getViewDistance().setValue(6);
                c.options.getSimulationDistance().setValue(5);
                c.options.getMaxFps().setValue(260); c.options.getEnableVsync().setValue(false);c.getWindow().setVsync(false);
                c.options.getFov().setValue(61);
                c.getWindow().setWindowedSize(1440,810);
                c.options.getGamma().setValue(1.0);
            }
            if (Audit.done || ticks > (Audit.estuary?3400:1800)) { c.scheduleStop(); return; }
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
            if(Audit.estuary && c.currentScreen==null && Audit.stage>0)c.setScreen(new Plates());
            c.options.hudHidden=true;
            if(!Audit.estuary && Audit.stage>=32)c.options.getFov().setValue(Audit.moving?48:Audit.stage==34||Audit.stage==35?45:41);
        });
        WorldRenderEvents.END.register(x->{
            var c=MinecraftClient.getInstance();
            if(Audit.estuary||Audit.stage==Audit.shot||Audit.stage==0||c.world==null)return;
            int n=0;
            for(var e:c.world.getEntities()){
                var form=dev.wildbonds.persistence.Mutation.of(e);
                if(form!=null) n++;
            }
            if(n!=(Audit.stage>31?2:Audit.stage==1?6:20))return;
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
            then=0;
            System.out.println("GALLERY "+Audit.stage+" entities "+n+" "+c.worldRenderer.getEntitiesDebugString());
            net.minecraft.client.util.ScreenshotRecorder.saveScreenshot(c.runDirectory,"pares-"+Audit.stage+".png",c.getFramebuffer(),msg->{});
            if(Audit.stage==(Audit.estuary?17:31))dev.wildbonds.client.VerifyMesh.run();
            Audit.shot=Audit.stage;
        });
    }
    private final class Plates extends net.minecraft.client.gui.screen.Screen {
        Plates(){super(net.minecraft.text.Text.literal("WB-A01"));}
        public boolean shouldPause(){return false;}
        @Override public void render(net.minecraft.client.gui.DrawContext g,int mx,int my,float delta){
            int stage=Audit.stage;
            if(stage==1){Audit.shot=stage;return;}
            if(stage<=0||stage==Audit.shot||client.world==null)return;
            var actors=new ArrayList<net.minecraft.entity.mob.MobEntity>();
            for(var e:client.world.getEntities())if(dev.wildbonds.persistence.Mutation.of(e)!=null)
                actors.add((net.minecraft.entity.mob.MobEntity)e);
            if(actors.size()!=4)return;
            actors.sort(Comparator.comparingLong(a->a.getUuid().getLeastSignificantBits()));
            if(then==0)then=ticks;
            if(ticks-then<7)return;
            then=0;
            g.getMatrices().push();
            g.getMatrices().scale(width/1440f,height/810f,1);
            g.fill(0,0,1440,810,0xffd6e4de);
            g.draw();
            for(int i=0;i<actors.size();i++){
                var m=actors.get(i);
                var id=dev.wildbonds.persistence.Mutation.of(m).id;
                int row=i/2;
                boolean young=i%2==1;
                var line=dev.wildbonds.persistence.Lineages.byId(id);
                int x=young?1090:418,y=row*405+333;
                float scale=young?178:116;
                if(line.wet()){y-=83;scale=young?218:156;if(!young)x+=53;}
                else if(m instanceof net.minecraft.entity.mob.SpiderEntity)scale=young?185:158;
                else if(m instanceof net.minecraft.entity.passive.BatEntity || m instanceof net.minecraft.entity.passive.BeeEntity ||
                        m instanceof net.minecraft.entity.passive.ParrotEntity){scale=young?181:148;y-=32;}
                else if(!(m instanceof net.minecraft.entity.passive.AbstractHorseEntity))scale=young?155:134;
                if(!young){
                    int top=row*405;
                    g.fill(0,top,1440,top+49,0xff193c3b);
                    g.getMatrices().push();g.getMatrices().scale(3,3,1);
                    g.drawText(client.textRenderer,String.format("%03d",436+(stage-2)*2+row),10,top/3+4,0xffffcb74,false);
                    var label=net.minecraft.text.Text.translatable("entity.wildbonds."+id);
                    g.drawText(client.textRenderer,label,41,top/3+4,0xfffdf4d6,false);
                    String parents=net.minecraft.text.Text.translatable("entity.minecraft."+line.a()).getString()+" × "+
                        net.minecraft.text.Text.translatable("entity.minecraft."+line.b()).getString();
                    g.drawText(client.textRenderer,parents,468-client.textRenderer.getWidth(parents),top/3+4,0xffaddec9,false);
                    g.getMatrices().pop();
                }
                var tilt=new org.joml.Quaternionf().rotateX(-.14f);
                var angle=new org.joml.Quaternionf().rotateZ((float)Math.PI).mul(tilt);
                int lo=young?820:0,hi=young?1440:820;
                g.enableScissor(lo,row*405+49,hi,row*405+405);
                g.getMatrices().push();
                g.getMatrices().translate(0,0,372);
                net.minecraft.client.gui.screen.ingame.InventoryScreen.drawEntity(g,x,y,scale,new org.joml.Vector3f(),angle,tilt,m);
                g.getMatrices().pop();
                g.disableScissor();
                System.out.println("ESTUARY "+stage+" "+i+" "+id+" "+young);
            }
            g.getMatrices().pop();g.draw();
            if(stage==81)dev.wildbonds.client.VerifyMesh.run();
            net.minecraft.client.util.ScreenshotRecorder.saveScreenshot(client.runDirectory,"duplas-"+stage+".png",client.getFramebuffer(),msg->{});
            Audit.shot=stage;
        }
    }
    int then,last=-1;
}
