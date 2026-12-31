package dev.wildbonds.client;

import dev.wildbonds.persistence.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.JumpingMount;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.PigEntity;
import net.minecraft.entity.passive.StriderEntity;
import net.minecraft.util.math.MathHelper;

public final class RideBars {
    private RideBars(){}
    private static int last=-1,peak,previous;
    public static boolean replaces(LivingEntity entity){
        return !TrailHud.hidden && entity instanceof MobEntity m && (Atlas.companion(m)||Powers.form(m)!=null||
            GroundMounts.saddled(m)||m instanceof AbstractHorseEntity||m instanceof PigEntity||m instanceof StriderEntity);
    }
    static void draw(DrawContext d,MinecraftClient c,MobEntity m){
        if(!replaces(m))return;
        int center=d.getScaledWindowWidth()/2;
        boolean survival=c.interactionManager.hasStatusBars();
        int rows=Math.max(1,MathHelper.ceil((c.player.getMaxHealth()+c.player.getAbsorptionAmount())/20));
        int below=survival?Math.max(62,54+Math.max(3,12-rows)*(rows-1)+(c.player.getArmor()>0?10:0)):m instanceof JumpingMount?35:26;
        int y=d.getScaledWindowHeight()-below;
        int hp=m.isAlive()?Math.max(1,Math.round(m.getHealth())):0,max=Math.max(1,Math.round(m.getMaxHealth())),armor=m.getArmor();
        bar(d,center-91,y,182,6,m.getHealth()/Math.max(1,m.getMaxHealth()),0xff54cf49,0xffb9ff75);
        bar(d,center-91,y-8,55,5,armor/30f,0xffe47921,0xffffc568);
        d.drawTextWithShadow(c.textRenderer,Integer.toString(armor),center-32,y-11,0xffffac45);
        d.drawCenteredTextWithShadow(c.textRenderer,hp+" / "+max,center+15,y-11,0xff9bff6c);
        String power=Powers.special(m);
        var skill=Talents.get(Powers.form(m));
        boolean flier=FlightKeys.riding(c.player);
        int left=Math.max(Powers.cooldown(m),Talents.waitTicks(m));
        if(power==null && skill==null)left=MountSkills.actionWait(m);
        if(last!=m.getId()||left>previous||left==0)peak=left;
        previous=left;last=m.getId();
        if(power!=null||skill!=null||flier||left>0){
            int top=power!=null&&skill!=null?40:power!=null?21:skill!=null||left>0?22:5;
            int w=Math.min(110,d.getScaledWindowWidth()/3);
            bar(d,center-w/2,top,w,5,left==0?1:1-left/(float)Math.max(1,peak),0xff993cdb,0xffe2a0ff);
            if(left>0&&power==null&&skill==null&&!flier)d.drawCenteredTextWithShadow(c.textRenderer,((left+19)/20)+" s",center,top-10,0xffe4b2ff);
        }
    }
    private static void bar(DrawContext d,int x,int y,int w,int h,float fill,int color,int lit){
        int end=x+1+Math.round((w-2)*MathHelper.clamp(fill,0,1));
        d.fill(x,y,x+w,y+h,0xff110e15);d.fill(x+1,y+1,x+w-1,y+h-1,0xff36313b);
        if(end>x+1){d.fill(x+1,y+1,end,y+h-1,color);d.fill(x+1,y+1,end,y+2,lit);}
        for(int i=9;i<w-2;i+=9)d.fill(x+i,y+1,x+i+1,y+h-1,0x800e0b12);
    }
}
