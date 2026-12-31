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
public final class BeeStudio extends Screen {
    private final Path folder;
    private final List<String> ids=BeeFlight.FORMS.stream().sorted().toList();
    public boolean finished;
    private final boolean aerial=Boolean.getBoolean("wb.bee.aerial");
    private int index=aerial?52:0,tick;
    private final boolean adults=Boolean.getBoolean("wb.bee.adults");
    private MobEntity model;
    public BeeStudio(Path folder){
        super(Text.literal("WB-A01"));
        this.folder=folder;

        try{ Files.createDirectories(folder); }catch(IOException ex){throw new UncheckedIOException(ex);}
    }
    @Override public void render(DrawContext g,int x,int y,float delta){
        if(finished||client.getOverlay()!=null||width<200)return;
        boolean sample=index>=52,young=!sample&&index%2==1;
        String id=sample?"favo":ids.get(index/2);
        if(model==null){
            model=Objects.requireNonNull(Atlas.portrait(client.world,id,new NbtCompound(),young,new UUID(85,id.hashCode())));
            model.setPosition(client.player.getX(),client.player.getY(),client.player.getZ());
            model.age=150;
            model.bodyYaw=model.prevBodyYaw=151;
            model.setYaw(155);
            model.headYaw=model.prevHeadYaw=155;
            model.setOnGround(true);
        }
        model.age++;
        model.prevX=model.getX();model.prevY=model.getY();model.prevZ=model.getZ();
        float u=FrogLeap.ease((tick-5)/14f)*FrogLeap.ease((84-tick)/14f);
        if(sample)u=index<62||index>=92?1:0;
        float speed=sample?.11f:.28f*u*FrogLeap.ease((tick-17)/9f);
        model.setOnGround(u==0);
        var f=CompanionMotion.read(model,1);
        if(f==null||f.family==null||f.family.bee==null||f.gait==null)throw new IllegalStateException("sem trilha "+id);
        var track=f.family;
        track.bee.tick(speed,!sample&&tick<21?.19f*u:!sample&&tick>65?-.2f*u:0,
            !sample&&tick>29&&tick<47?12:0,u>0,index>=92);
        track.clips.tick();
        if(sample&&tick==0)track.clips.play(index-52,1);
        f.gait.terrain(model);
        g.fill(0,0,width,height,0xffe0e5d6);
        g.fill(0,(int)(height*.79),width,height,0xffc2cdb9);
        g.draw();
        g.getMatrices().push();
        g.getMatrices().translate(0,0,350);
        var tilt=new org.joml.Quaternionf().rotateX(-.13f);
        var angle=new org.joml.Quaternionf().rotateZ((float)Math.PI).mul(tilt);
        var mesh=HeritagePose.mesh(Lineages.expanded(id),young);
        float k=Math.clamp(model.getType().getHeight()*16/(mesh.up+mesh.neck+mesh.face*.5f),.56f,1.46f);
        float scale=young?142:(mesh.heavy?52:61)/k;
        InventoryScreen.drawEntity(g,width/2,(int)(height*(.79-(sample?.14:.22)*u)),scale,
                new org.joml.Vector3f(),angle,tilt,model);
        g.getMatrices().pop();g.draw();
        if(!sample && tick==0 && f.gait.influence()<=0)throw new IllegalStateException("sem IK "+id);
        try(var image=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
            String file=(sample?"gesto"+(index-52):id+(young?"-b":"-a"))+String.format("-%03d",tick);
            image.writeTo(folder.resolve(file+".png"));
        }catch(IOException ex){throw new UncheckedIOException(ex);}
        if(++tick>=(sample?Math.max(23,BeeClips.LENGTH[index-52]+6):92)){
            System.out.println("WB-BEE "+index+" "+id);
            index+=adults?2:1;
            if(aerial&&index==62)index=92;
            model=null;tick=0;finished=index==(adults?52:102);
        }
    }
}
