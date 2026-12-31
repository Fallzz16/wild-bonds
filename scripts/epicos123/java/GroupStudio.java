package dev.wildbonds.client;

import dev.wildbonds.persistence.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Poses controladas em uma cópia de WB-A01. Nenhuma entidade é inserida no mundo. */
public final class GroupStudio extends Screen {
    final Path folder;
    public boolean finished;
    final List<String> all=List.of("glaciarca","altaneiro","coralume","mosassauro","cacharonte","aracnolula","rasgamar","nautilarca","aracnogolem","bastiao","cabranha","ursabrasa","musgante","abissal","colosso","inferocino","micelion","eremita","ferrabras","vigilia","nevastro","morte");
    private final float[] dx=new float[4],dy=new float[4];
    private float zoom;
    int index,tick;
    MobEntity model;
    public GroupStudio(Path folder){
        super(Text.literal("WB-A01"));
        this.folder=folder;
        try{Files.createDirectories(folder);}catch(IOException e){throw new UncheckedIOException(e);}
    }
    private void catalog(DrawContext g){
        String id=all.get((index%(2*all.size()))/2),key=id;
        boolean cub=(index&1)==1;
        if(model==null){
            var n=new NbtCompound();
            for(var variant:Lineages.VARIANTS)if(variant.natural().equals(id)){
                n.putBoolean("natural",true); key=variant.epic();
            }
            model=Objects.requireNonNull(Atlas.portrait(client.world,key,n,cub,new UUID(91,id.hashCode())));
            model.setPosition(client.player.getX(),client.player.getY(),client.player.getZ());
            if(model instanceof net.minecraft.entity.passive.BatEntity bat)bat.setRoosting(false);
            model.setOnGround(!(model instanceof net.minecraft.entity.passive.DolphinEntity));
            model.prevX=model.getX();model.prevY=model.getY();model.prevZ=model.getZ();
            zoom=MarineEpic.byId(key)!=null?12:cub?96:55;
            Arrays.fill(dx,0);Arrays.fill(dy,42);tick=0;
            model.age=80;
            System.out.println("WBREF "+id+" "+cub+" "+net.minecraft.registry.Registries.ENTITY_TYPE.getId(model.getType()));
        }
        g.fill(0,0,width,height,0xffd6e4de);g.draw();
        for(int i=0;i<4;i++){
            float yaw=new float[]{180,129,90,-47}[i];
            model.setYaw(yaw);model.headYaw=model.prevHeadYaw=model.bodyYaw=model.prevBodyYaw=yaw;
            int x=i%2*320,y=i/2*240;
            g.enableScissor(x,y,x+320,y+240);
            g.getMatrices().push();g.getMatrices().translate(0,0,365);
            var tilt=new org.joml.Quaternionf().rotateX(i==3?-.41f:-.08f);
            var angle=new org.joml.Quaternionf().rotateZ((float)Math.PI).mul(tilt);
            InventoryScreen.drawEntity(g,x+160+dx[i],y+120+dy[i],zoom,new org.joml.Vector3f(),angle,tilt,model);
            g.getMatrices().pop();g.draw();g.disableScissor();
        }
        try(var image=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
            int bg=image.getColor(0,0);
            float factor=5;
            boolean clipped=false;
            float[] cx=new float[4],cy=new float[4];
            for(int i=0;i<4;i++){
                int x=i%2*320,y=i/2*240,l=320,r=-1,t=240,b=-1;
                for(int v=0;v<240;v++)for(int u=0;u<320;u++){
                    if(image.getColor(x+u,y+v)==bg)continue;
                    l=Math.min(l,u);r=Math.max(r,u);t=Math.min(t,v);b=Math.max(b,v);
                }
                if(r<0||l<=2||r>=317||t<=2||b>=237)clipped=true;
                factor=Math.min(factor,Math.min(286f/(r-l+1),206f/(b-t+1)));
                cx[i]=(l+r+1)*.5f-160;cy[i]=(t+b+1)*.5f-120;
            }
            if(++tick<9&&(clipped||factor>1.09f||factor<.92f||tick==1)){
                if(clipped)factor=.56f;
                for(int i=0;i<4;i++){
                    dx[i]=(dx[i]-cx[i])*factor;dy[i]=(dy[i]-cy[i])*factor;
                }
                zoom*=factor;
                return;
            }
            if(clipped)System.out.println("WBEDGE "+id+" "+cub);
            image.writeTo(folder.resolve(id+(cub?"-baby":"")+".png"));
        }catch(IOException ex){throw new UncheckedIOException(ex);}
        model=null;
        finished=++index>=all.size()*2;
    }
    @Override public void render(DrawContext g,int x,int y,float delta){
        if(finished||client.getOverlay()!=null||width<200)return;
        if((index&1)!=0&&all.get(index/2).equals("ferrabras"))index++;
        catalog(g);
    }
}
