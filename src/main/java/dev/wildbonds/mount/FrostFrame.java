package dev.wildbonds.mount;

import dev.wildbonds.persistence.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.*;

/** Local coordinates in sixteenths, Y up, snout toward -Z. Both sides use the same beat. */
public record FrostFrame(float angle,float drop,float shift,float lift,float jaw,float shock) {
    // PolarBearEntityRenderer scales the entire visual skeleton, independently of the attribute.
    public static final float MODEL=1.2f;
    public static final int ROAR=16, IMPACT=31, END=45;
    public static final FrostFrame STILL=new FrostFrame(0,0,0,0,0,0);
    public static boolean is(Entity m) {
        return m!=null && m.getType()==EntityType.POLAR_BEAR && Mutation.of(m)==Mutation.GLACIARCA && !Family.natural(m);
    }
    public static float ease(float t,float a,float b){
        float x=MathHelper.clamp((t-a)/(b-a),0,1);
        return x*x*(3-2*x);
    }
    public static FrostFrame at(float t){
        if(t<=0 || t>=END)return STILL;
        float crouch=ease(t,0,5)-ease(t,5,11);
        float rise=ease(t,5,17)-ease(t,25,IMPACT);
        float roar=ease(t,12,17)-ease(t,22,29);
        float land=ease(t,30,33)-ease(t,33,40);
        float recover=ease(t,33,39)-ease(t,39,END);
        float up=ease(t,6,13)-ease(t,26,IMPACT);
        return new FrostFrame(.087f*crouch-.91f*rise-.12f*roar+.094f*land-.028f*recover,
            1.52f*crouch+.8f*rise+1.9f*land-.32f*recover,
            -3.6f*rise+.56f*crouch,up,
            (ease(t,11,18)-ease(t,24,30))*(.91f+.09f*MathHelper.cos(t*1.93f)),land);
    }
    public static FrostFrame read(MobEntity m,float delta){return at(Powers.frostTime(m,delta));}
    public float seatY(){return 10-drop+14*MathHelper.cos(angle)-10*MathHelper.sin(angle);}
    public float seatZ(){return 7+shift-14*MathHelper.sin(angle)-10*MathHelper.cos(angle);}
    public Vec3d feet(MobEntity m,float yaw){
        return new Vec3d(0,seatY(),-seatZ()).multiply(MODEL*m.getScale()/16).rotateY(-yaw*MathHelper.RADIANS_PER_DEGREE);
    }
    public static Box clearance(MobEntity m, Entity p){
        double r=1.52*MODEL*m.getScale()+p.getWidth()*.5;
        return new Box(-r,m.getHeight()*.93,-r,r,2.28*MODEL*m.getScale()+p.getHeight(),r).offset(m.getPos());
    }
}
