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
public final class ChickenStudio extends Screen {
    private final Path folder;
    private final List<String> ids=ChickenMotion.FORMS.stream().sorted().toList();
    public boolean finished;
    private final boolean profile=Boolean.getBoolean("wb.chicken.profile");
    private final boolean orbitMode=Boolean.getBoolean("wb.chicken.orbit");
    private final boolean aerial=Boolean.getBoolean("wb.chicken.aerial");
    private int index=aerial?16:0,tick;
    private final boolean adults=Boolean.getBoolean("wb.chicken.adults");
    private MobEntity model;
    public ChickenStudio(Path folder){
        super(Text.literal("WB-A01"));
        this.folder=folder;

        try{ Files.createDirectories(folder); }catch(IOException ex){throw new UncheckedIOException(ex);}
    }
    @Override public void render(DrawContext g,int x,int y,float delta){
        if(finished||client.getOverlay()!=null||width<200)return;
        boolean orbit=orbitMode||profile&&index>=16;
        boolean sample=!profile&&index>=16,young=!sample&&index%2==1;
        String id=orbit?(index%16==0?"uivador":"vulcao"):sample?"uivador":ids.get(index/2);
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
        float u=sample?0:FrogLeap.ease((tick-65)/13f)*FrogLeap.ease((99-tick)/14f);
        float speed=sample?(index<26?.087f:0):(.065f*FrogLeap.ease(tick/8f)+.116f*FrogLeap.ease((tick-37)/16f))*FrogLeap.ease((119-tick)/21f);
        if(young)speed*=.64f;
        double yaw=Math.toRadians(model.bodyYaw);
        model.setPosition(model.getX()-Math.sin(yaw)*speed,model.getY(),model.getZ()+Math.cos(yaw)*speed);
        model.setOnGround(u==0);
        var f=CompanionMotion.read(model,1);
        if(f==null||f.family==null||f.family.hen==null||f.gait==null)throw new IllegalStateException("sem trilha "+id);
        var track=f.family;
        var gait=f.gait;
        gait.terrain(model);
        track.hen.tick(speed,tick<78?.24f*u:tick>84?-.29f*u:0,
            tick>72&&tick<86?10:0,u>0,sample&&index<26,gait.phase(),gait.power(),gait.sprint());
        track.clips.tick();
        if(sample&&tick==0)track.clips.play(index-16,1);
        g.fill(0,0,width,height,0xffe0e5d6);
        g.fill(0,(int)(height*.79),width,height,0xffc2cdb9);
        g.draw();
        g.getMatrices().push();
        g.getMatrices().translate(0,0,350);
        var tilt=new org.joml.Quaternionf().rotateX(-.13f);
        var angle=new org.joml.Quaternionf().rotateZ((float)Math.PI).mul(tilt);
        if(orbit){
            float arc=FrogLeap.ease((tick-4)/119f);
            angle.rotationZ((float)Math.PI).rotateX(-.13f-.38f*u).rotateY(arc*6.283185f);
        }
        if(!sample&&!orbit)angle.rotateY(profile?1.02f-.81f*FrogLeap.ease((tick-56)/36f):-.54f+.58f*FrogLeap.ease((tick-50)/35f));
        var mesh=HeritagePose.mesh(Lineages.expanded(id),young);
        float k=Math.clamp(model.getType().getHeight()*16/(mesh.up+mesh.neck+mesh.face*.5f),.56f,1.46f);
        float scale=young?113:62/k;
        InventoryScreen.drawEntity(g,width/2,(int)(height*(.79-(.18)*u)),scale,
                new org.joml.Vector3f(),angle,tilt,model);
        g.getMatrices().pop();g.draw();
        if(!sample && tick==0 && f.gait.influence()<=0)throw new IllegalStateException("sem IK "+id);
        try(var image=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
            String file=(orbit?"orbit-"+id+"-":sample?"gesto"+(index-16):id+(young?"-b":"-a"))+String.format("-%03d",tick);
            image.writeTo(folder.resolve(file+".png"));
        }catch(IOException ex){throw new UncheckedIOException(ex);}
        if(++tick>=(sample?Math.max(23,ChickenClips.LENGTH[index-16]+6):128)){
            System.out.println("WB-CHICKEN "+index+" "+id);
            index+=adults||orbit?2:1;
            if(aerial&&index==26)index=56;
            model=null;tick=0;finished=index==(profile?20:orbit?4:adults?16:66);
        }
    }
}
