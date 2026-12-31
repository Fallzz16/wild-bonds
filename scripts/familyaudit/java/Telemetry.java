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

/** Uma foto por ID e idade. Mede o contorno e enquadra antes de salvar a tela do cliente. */
public final class Telemetry implements ClientModInitializer {
    int ticks, warm;
    Studio studio;
    public void onInitializeClient(){
        ClientTickEvents.START_CLIENT_TICK.register(c->{
            if(++ticks==1){
                org.lwjgl.glfw.GLFW.glfwHideWindow(c.getWindow().getHandle());
                c.options.getViewDistance().setValue(4);
                c.options.getSimulationDistance().setValue(5);
                c.options.getMaxFps().setValue(180);
                c.options.getEnableVsync().setValue(false);
                c.getWindow().setVsync(false);
                c.getWindow().setWindowedSize(640,480);
            }
            if(ticks>12000 || studio!=null && studio.finished){c.scheduleStop();return;}
            if(c.player==null){
                if(ticks%20==0 && c.currentScreen instanceof BackupPromptScreen prompt
                        && c.runDirectory.toPath().toAbsolutePath().normalize().getParent().getParent().endsWith("run-lab")){
                    for(var item:prompt.children()) if(item instanceof ButtonWidget button && button.active
                            && button.getMessage().getString().startsWith("Criar c")
                            && button.getMessage().getString().endsWith(" e carregar")){button.onPress();break;}
                }
                return;
            }
            if(Audit.ready && c.world!=null && c.currentScreen==null && ++warm>=20) {
                if(studio==null)studio=new Studio(c.runDirectory.toPath().resolve("screenshots"));
                c.setScreen(studio);
            }
        });
    }
    record Shot(String id,String key,String a,String b,boolean natural,boolean young) {}
    static final class Studio extends Screen {
        final List<Shot> shots=new ArrayList<>();
        final Path folder;
        int view;
        int index,pass,size,cx,cy;
        MobEntity model;
        boolean finished;
        Studio(Path folder){
            super(Text.literal("WB-A01"));
            this.folder=folder;
            try{
                Files.createDirectories(folder);
                Files.writeString(folder.resolve("fotos.tsv"),"arquivo\tforma\tpai_a\tpai_b\tnatural\tfilhote\tbase\tmargem\n",StandardOpenOption.CREATE_NEW);
            }catch(IOException e){throw new UncheckedIOException(e);}
            for(var line:Lineages.ALL)pair(line,line.id(),false);
            for(var epic:MarineEpic.ALL)pair(epic.lineage,epic.lineage.id(),false);
            for(var v:Lineages.VARIANTS)pair(Lineages.ALL.stream().filter(l->l.id().equals(v.epic())).findFirst().orElseThrow(),v.natural(),true);
            shots.add(new Shot("ferrabras","ferrabras","","",false,false));
            for(var id:new TreeSet<>(Lineages.DIETS.keySet()))shots.add(new Shot(id,id,"","",false,false));
        }
        void pair(Lineages.Cross line,String key,boolean natural){
            for(boolean baby:new boolean[]{false,true})
                shots.add(new Shot(line.id(),key+(baby?"-filhote":""),line.a(),line.b(),natural,baby));
        }
        @Override public void render(DrawContext g,int x,int y,float delta){
            if(finished || client.getOverlay()!=null || width<200)return;
            var s=shots.get(index);
            if(model==null){
                var row=new NbtCompound();
                row.putBoolean("natural",s.natural);
                model=Objects.requireNonNull(Atlas.portrait(client.world,s.id,row,s.young,new UUID(84,s.id.hashCode())),s.id);
                cx=width/2;cy=height/2;size=(int)(height*.36);pass=0;
            }
            g.fill(0,0,width,height,0xffe0e5d6);
            g.draw();
            // A superfície do fundo em Z=0 cortaria a parte traseira de retratos grandes.
            g.getMatrices().push();
            g.getMatrices().translate(0,0,350);
            if(view==0){
                model.bodyYaw=model.prevBodyYaw=121;
                model.setYaw(134);
                model.headYaw=model.prevHeadYaw=134;
                var tilt=new org.joml.Quaternionf().rotateX(-.32f);
                var angle=new org.joml.Quaternionf().rotateZ((float)Math.PI).mul(tilt);
                InventoryScreen.drawEntity(g,cx,cy,size/model.getScale(),
                        new org.joml.Vector3f(0,model.getHeight()/2,0),angle,tilt,model);
            }else InventoryScreen.drawEntity(g,cx-width,cy-height,cx+width,cy+height,size,0f,cx-90,cy+6,model);
            g.getMatrices().pop();
            g.draw();
            try(var image=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
                int w=image.getWidth(),h=image.getHeight(),left=w,right=-1,top=h,bottom=-1;
                int bg=image.getColor(0,0);
                for(int j=0;j<h;j++)for(int i=0;i<w;i++)if(image.getColor(i,j)!=bg){
                    left=Math.min(i,left);right=Math.max(i,right);top=Math.min(j,top);bottom=Math.max(j,bottom);
                }
                if(right<0)throw new IllegalStateException("Sem retrato "+s.key);
                int margin=Math.min(Math.min(left,w-right-1),Math.min(top,h-bottom-1));
                double scale=Math.min(.86*w/(right-left+1),.83*h/(bottom-top+1));
                if(pass++<7 && (margin<10 || scale>1.13 || scale<.94 || Math.abs(left+right-w)>w*.05 || Math.abs(top+bottom-h)>h*.05)){
                    if(margin<2)scale=Math.min(scale,.62);
                    int next=Math.max(1,(int)Math.round(size*scale));
                    double ratio=(double)next/size;
                    cx=width/2-(int)Math.round(((left+right)*.5*width/w-cx)*ratio);
                    cy=height/2-(int)Math.round(((top+bottom)*.5*height/h-cy)*ratio);
                    size=next;
                    return;
                }
                String key=s.key+(view==1?"-frente":"");
                image.writeTo(folder.resolve(key+".png"));
                String base=net.minecraft.registry.Registries.ENTITY_TYPE.getId(model.getType()).getPath();
                Files.writeString(folder.resolve("fotos.tsv"),key+"\t"+s.id+"\t"+s.a+"\t"+s.b+"\t"+s.natural+"\t"+s.young+"\t"+base+"\t"+margin+"\n",StandardOpenOption.APPEND);
                if(++view==2){view=0;index++;}
                if((index%40==0 && view==0)||margin<5||index==shots.size())System.out.println("WB-FAMILY "+index+"/"+shots.size()+" "+key+" margem "+margin);
                model=null;
                finished=index>=shots.size();
            }catch(IOException e){throw new UncheckedIOException(e);}
        }
    }
}
