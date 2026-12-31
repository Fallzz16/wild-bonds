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
    final String[] representatives={"obsidiana","dunal","mimosa","agulha","malhado","boto","fagulha","cabrito","presa","alazul","bronze","linho","micelia","labareda","caramelo","rosado","glaciarca","saltador","bastiao","felpudo","trufao","fiandeira","fornalha","capucho","cacador"};
    final List<String> all=FilesHelper.ids();
    int index=Integer.getInteger("wb.start",0),tick,elapsed,span;
    MobEntity model;
    public GroupStudio(Path folder){
        super(Text.literal("WB-A01"));
        this.folder=folder;
        try{Files.createDirectories(folder);}catch(IOException e){throw new UncheckedIOException(e);}
    }
    static class FilesHelper{
        static List<String> ids(){
            var ids=new TreeSet<String>();
            for(var style:GroupStyle.values())ids.addAll(List.of(style.forms.split(" ")));
            ids.addAll(ChickenMotion.FORMS);ids.addAll(FrogLeap.FORMS);ids.addAll(BatFlight.FORMS);
            ids.addAll(BeeFlight.FORMS);ids.addAll(ParrotFlight.FORMS);
            return List.copyOf(ids);
        }
    }
    @Override public void render(DrawContext g,int x,int y,float delta){
        if(finished||client.getOverlay()!=null||width<200)return;
        boolean check=index<all.size()*2;
        int n=Math.max(0,index-all.size()*2);
        int group=n/5,category=n%5;
        boolean young=check&&(index&1)!=0;
        String id=check?all.get(index/2):representatives[group];
        int slot=check?31:category*10+(group*3+category)%10;
        if(model==null){
            System.out.println("WB-GROUP "+index+" "+id);
            String key=id;
            var data=new NbtCompound();
            for(var variant:Lineages.VARIANTS)if(variant.natural().equals(id)){
                data.putBoolean("natural",true);
                key=variant.epic();
            }
            model=Objects.requireNonNull(Atlas.portrait(client.world,key,data,young,new UUID(91,id.hashCode())));
            model.setPosition(client.player.getX(),client.player.getY(),client.player.getZ());
            model.age=150;model.bodyYaw=model.prevBodyYaw=142;
            model.setYaw(142);model.headYaw=model.prevHeadYaw=142;
            model.setOnGround(true);
        }
        model.age++;model.prevX=model.getX();model.prevY=model.getY();model.prevZ=model.getZ();
        var f=CompanionMotion.read(model,1);
        if(f==null||f.family==null)throw new IllegalStateException("sem grupo "+id);
        var clips=f.family.clips;
        if(tick==0){
            clips.play(slot,1);
            elapsed=0;
            while(!clips.done()&&elapsed<160){clips.tick();elapsed++;}
            span=elapsed;
            clips.play(slot,1);elapsed=0;
        }
        int target=check?span/2:Math.round(tick*span/23f);
        while(elapsed<target){clips.tick();elapsed++;}
        if(f.gait!=null)f.gait.terrain(model);
        g.fill(0,0,width,height,0xffe0e5d6);
        g.fill(0,(int)(height*.79),width,height,0xffc2cdb9);
        g.draw();
        g.getMatrices().push();g.getMatrices().translate(0,0,350);
        var tilt=new org.joml.Quaternionf().rotateX(-.16f);
        var angle=new org.joml.Quaternionf().rotateZ((float)Math.PI).mul(tilt);
        float scale=check?24:Math.clamp(64f/model.getType().getHeight(),19,72);
        boolean swim=model instanceof net.minecraft.entity.passive.DolphinEntity;
        InventoryScreen.drawEntity(g,width/2,(int)(height*(swim?.58:.79)),scale,new org.joml.Vector3f(),angle,tilt,model);
        g.getMatrices().pop();g.draw();
        if(!check)try(var image=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
            image.writeTo(folder.resolve(String.format("%02d-%03d.png",group,category*24+tick)));
        }catch(IOException ex){throw new UncheckedIOException(ex);}
        if(++tick>=(check?1:24)){
            index++;model=null;tick=0;finished=index==all.size()*2+representatives.length*5;
        }
    }
}
