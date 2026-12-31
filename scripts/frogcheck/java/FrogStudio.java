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
public final class FrogStudio extends Screen {
    private final Path folder;
    private final List<String> ids=FrogLeap.FORMS.stream().sorted().toList();
    public boolean finished;
    private static final boolean HEAVY_ONLY=Boolean.getBoolean("wb.frog.heavy");
    private int index,tick;
    private MobEntity model;
    public FrogStudio(Path folder){
        super(Text.literal("WB-A01"));
        this.folder=folder;
        if(HEAVY_ONLY)index=1;
        try{ Files.createDirectories(folder); }catch(IOException ex){throw new UncheckedIOException(ex);}
    }
    @Override public void render(DrawContext g,int x,int y,float delta){
        if(finished||client.getOverlay()!=null||width<200)return;
        boolean reel=index==84,sample=index>=34, young=!sample&&index%2==1;
        String id=sample?"charco":ids.get(index/2);
        if(model==null){
            model=Objects.requireNonNull(Atlas.portrait(client.world,id,new NbtCompound(),young,new UUID(85,id.hashCode())));
            model.setPosition(client.player.getX(),client.player.getY(),client.player.getZ());
            model.age=150;
            model.bodyYaw=model.prevBodyYaw=115;
            model.setYaw(122);
            model.headYaw=model.prevHeadYaw=122;
            model.setOnGround(true);
        }
        model.age++;
        model.prevX=model.getX();model.prevY=model.getY();model.prevZ=model.getZ();
        float speed=sample||tick<5||tick>=35?0:.14f;
        model.setPosition(model.prevX-speed*.906,model.prevY,model.prevZ-speed*.423);
        var f=CompanionMotion.read(model,1);
        if(f==null||f.family==null||f.gait==null)throw new IllegalStateException("sem trilha "+id);
        f.family.leap.tick(speed,0,true,false,false);
        if(reel){
            f.family.clips.tick();
            if(tick%54==0)f.family.clips.play(new int[]{39,15,32,4,42,46}[tick/54],1);
        }else if(sample){
            int clip=index-34;
            f.family.clips.play(clip,1);
            for(int j=0;j<Math.round(FrogClips.LENGTH[clip]*(clip>=40?.338f:.39f));j++)f.family.clips.tick();
        }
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
        float scale=young?(mesh.heavy?142:232):(mesh.heavy?83:94)/k;
        InventoryScreen.drawEntity(g,width/2,(int)(height*.79),scale,
                new org.joml.Vector3f(),angle,tilt,model);
        g.getMatrices().pop();g.draw();
        if(f.gait.influence()<=0)throw new IllegalStateException("sem IK "+id);
        try(var image=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
            String file=reel?String.format("reel-%03d",tick):sample?"gesto-"+(index-34):id+(young?"-b":"-a")+String.format("-%03d",tick);
            image.writeTo(folder.resolve(file+".png"));
        }catch(IOException ex){throw new UncheckedIOException(ex);}
        if(reel?++tick==324:sample||++tick==54){
            System.out.println("WB-FROG "+index+" "+id+" IK "+f.gait.influence());
            index++;model=null;tick=0;
            if(HEAVY_ONLY){
                while(index<34 && (index%2==0||!HeritagePose.mesh(Lineages.expanded(ids.get(index/2)),true).heavy))index++;
                finished=index>=34;
            }else finished=index==85;
        }
    }
}
