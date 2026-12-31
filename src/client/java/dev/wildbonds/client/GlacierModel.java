package dev.wildbonds.client;

import dev.wildbonds.client.mixin.AnimalParts;
import dev.wildbonds.mount.FrostFrame;
import dev.wildbonds.persistence.*;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.*;
import static net.minecraft.util.math.MathHelper.*;
import static dev.wildbonds.mount.FrostFrame.ease;

/** Glaciarca only. The ordinary Montês still uses the quadruped renderer. */
public final class GlacierModel {
    private final MatrixStack s;
    private final ModelPart root;
    private final VertexConsumer base;
    private final int light,overlay,metal;
    private final CoatPreview coat;
    private final CompanionMotion.Frame frame;
    private final Gaze gaze;
    private final float age,time,breath,shake,power;
    private final boolean baby,ride,saddle;
    private final MobEntity mob;
    private final FrostFrame pose;

    private GlacierModel(MobEntity m,MatrixStack matrices,VertexConsumerProvider buffers,int l,int flash,
                         float age,float dt,CompanionMotion.Frame motion,Gaze look,CoatPreview coat){
        var skin=MutationModels.skin(Mutation.GLACIARCA);
        root=skin.parts();s=matrices;light=l;overlay=flash;this.coat=coat;
        base=new HybridSurfaces(buffers.getBuffer(skin.layer()));
        mob=m;this.age=age;frame=motion;gaze=look;
        baby=m==null;
        ride=!baby&&m.getFirstPassenger() instanceof PlayerEntity;
        saddle=!baby&&GroundMounts.saddled(m);
        time=baby?-1:Powers.frostTime(m,dt);
        pose=FrostFrame.at(time);
        power=time<0?0:ease(time,3,13)*(1-ease(time,33,45));
        breath=sin(age*.092f);
        float cycle=(age+(!baby?(m.getId()&127):0))%154;
        shake=(ease(cycle,108,111)-ease(cycle,120,127))*sin((cycle-108)*1.45f)
            *(1-power)*(motion==null?1:1-motion.sleep);
        var armor=baby?null:MountArmor.equipped(m);
        metal=armor==null?0:switch(armor.material()){
            case "gold"->0xffffca49; case "diamond"->0xff55ffff; case "dawn"->0xffffa638; case "tide"->0xff42d1be; case "netherite"->0xff796473; default->0xffeeffff;
        };
    }
    static void adult(MobEntity m,AnimalParts parts,MatrixStack s,VertexConsumerProvider buffers,int light,int overlay,float dt){
        var f=CompanionMotion.current(m);
        var render=new GlacierModel(m,s,buffers,light,overlay,m.age+dt,dt,f,Gaze.read(m,dt,f,false),CoatPreview.forEntity(m));
        var limbs=parts.wildbonds$body().iterator();
        var trunk=limbs.next();
        var head=parts.wildbonds$heads().iterator().next();
        s.push();
        s.translate(0,1.501f,0);
        render.draw(trunk,head,limbs,m.limbAnimator.getPos(dt),m.limbAnimator.getSpeed(dt));
        s.pop();
    }
    static void cub(MatrixStack s,VertexConsumerProvider buffers,int light,float age,float step,float speed,
                    CompanionMotion.Frame frame,Gaze gaze,CoatPreview coat){
        s.push();
        s.scale(7.5f,-7.5f,7.5f);
        new GlacierModel(null,s,buffers,light,OverlayTexture.DEFAULT_UV,age,0,frame,gaze,coat)
            .draw(null,null,null,step,speed);
        s.pop();
    }
    private void paint(String id){ paint(id,base,light,coat.color(id)); }
    private void paint(String id,VertexConsumer v,int value,int tint){
        root.getChild(id).render(s,v,value,coat.overlay(id,overlay),tint);
    }
    private void begin(float x,float y,float z,float pitch,float yaw,float roll){
        s.push();
        s.translate(x/16,-y/16,z/16);
        if(yaw!=0)s.multiply(RotationAxis.POSITIVE_Y.rotation(yaw));
        if(pitch!=0)s.multiply(RotationAxis.POSITIVE_X.rotation(pitch));
        if(roll!=0)s.multiply(RotationAxis.POSITIVE_Z.rotation(roll));
    }
    private void rock(){
        begin(0,10-pose.drop(),7+pose.shift(),pose.angle(),0,0);
        s.translate(0,10f/16,-7f/16);
    }
    private void draw(ModelPart trunk,ModelPart head,java.util.Iterator<ModelPart> legs,float step,float stride){
        rock();
        s.push();
        if(!ride&&!baby){
            s.translate(0,-1.501,0);
            BearArmorLayer.align(s,trunk);
            s.translate(0,1.501,0);
        }
        if(baby)s.translate(0,(-.22f*breath+.31f*stride*cos(step*1.38f))/16,0);
        paint("body");
        if(saddle)paint("saddle");
        if(metal!=0)paint("armor",EdgeMetal.on(base),light,metal);
        float delayed=FrostFrame.at(time-2.35f).shock();
        begin(0,16.8f,13.4f,.12f*breath-.24f*delayed+.14f*pose.lift(),
            .18f*sin(age*.145f)+.12f*stride*sin(step-.38f),0);
        paint("tail");s.pop();
        for(int i=-1;i<=1;i+=2){
            float lag=FrostFrame.at(time-(i>0?1.45f:2.1f)).shock();
            float ripple=shake*.19f+.052f*sin(age*.13f+i)+.084f*stride*sin(step+i-.48f)+i*(.18f*lag-.09f*delayed);
            begin(8*i,22.6f+.34f*breath,-8.7f,
                -.12f*pose.lift()+.23f*pose.shock()+.054f*shake, .12f*shake,
                ripple-i*(.11f*pose.jaw()+.18f*pose.shock()));
            paint(i>0?"maneL":"maneR");s.pop();
        }
        s.pop();
        s.push();
        if(!ride&&!baby){
            s.translate(0,-1.501,0);head.rotate(s);
            s.translate(0,-5f/16,0);
        }else s.translate(0,-19f/16,-1);
        float gesture=frame==null?0:frame.signature;
        float echo=frame==null?0:frame.echo;
        float nod=ride?.37f*pose.lift()-.10f*pose.jaw()+.13f*pose.shock():.09f*echo+.04f*breath;
        begin(0,.13f*breath,0,nod,.08f*shake+(ride?0:.22f*echo),.135f*shake+(ride?0:.18f*gesture));
        face();
        s.pop();s.pop();
        if(ride)grips(nod);
        s.pop();
        for(int i=0;i<4;i++){
            boolean front=i>=2;
            int sign=(i&1)==0?-1:1;
            var joint=legs==null?null:legs.next();
            float a=stride*sin(step*.72f+((i==0||i==3)?0:PI));
            float pull=front?pose.lift():0;
            if(front)rock();
            s.push();
            if(!baby){
                s.translate(sign*(front?1.19f:.52f)/16,-1.501,0);
                joint.rotate(s);
            }else{
                s.translate(sign*.30f,-10f/16,front?-.5f:.375f);
                s.multiply(RotationAxis.POSITIVE_X.rotation(-.48f*a));
            }
            float clutch=ease(time,11,16)-ease(time,23,27);
            float claw=sin((time-15)*.48f+sign*.54f)*.15f+.18f*clutch*sign;
            if(front && pull>0){
                s.multiply(RotationAxis.POSITIVE_X.rotation(pull*(-.16f+claw-.38f*ease(time,18,25)+.51f*ease(time,25,30))));
                s.multiply(RotationAxis.POSITIVE_Z.rotation(-sign*pull*.18f));
            }
            var v=base;
            if(frame!=null && frame.gait!=null){
                int index=baby?i:GroundGait.index(frame.source,joint);
                v=frame.gait.bend(v,s,index,10f/16,0,0,-.045f,.21f,1-pull);
            }
            String key=front?"front":"hind";
            paint(key,v,light,coat.color(key));
            if(metal!=0)paint("guard",v,light,metal);
            s.pop();
            if(front)s.pop();
        }
    }
    private void face(){
        paint("head");
        if(metal!=0)paint("helmet",base,light,metal);
        paint(baby?"buds":"horns");
        float jaw=.016f+.013f*breath+.07f*abs(shake)+.72f*pose.jaw()+.097f*pose.shock();
        begin(0,-3.23f,-4.1f,jaw,0,0);
        paint("jaw");s.pop();
        for(int i=-1;i<=1;i+=2){
            float twitch=frame==null?0:frame.ear;
            begin(i*5.24f,2.52f,-2,.14f*breath+.18f*shake,0,i*(.14f*sin(age*.12f+i)+.42f*twitch));
            paint(i>0?"earL":"earR");s.pop();
            float shut=gaze==null?0:gaze.closed();
            float follow=gaze==null?0:gaze.x()*.22f;
            begin(4.11f*i,1.14f,-7.69f,0,0,-.125f*i);
            s.scale(1,1-.95f*shut,1);
            if(power>.08f){
                paint("aurora",base,LightmapTextureManager.MAX_LIGHT_COORDINATE,0xffffffff);
                s.scale(.68f,.64f,1);
            }
            else paint("orbit");
            s.translate(follow/16,0,0);
            paint("focus",base,power>.08f?LightmapTextureManager.MAX_LIGHT_COORDINATE:light,coat.filter(i));
            s.pop();
            vapor(i);
        }
    }
    private void vapor(int side){
        if(power<.01f)return;
        var opt=net.minecraft.client.MinecraftClient.getInstance().options.getParticles().getValue();
        int count=switch(opt){case MINIMAL->0;case DECREASED->3;default->6;};
        for(int i=0;i<count;i++){
            float u=(time+12-i*1.95f)%12/12;
            float size=power*sin(u*PI)*(.61f+.78f*u);
            if(size<.04f)continue;
            begin(side*(1.6f+3*u)+.38f*sin(i*2.3f),-.37f-u*1.8f+3*u*u+.49f*cos(i*3.1f),
                -12-u*(6.4f+pose.jaw()*3),.53f*i,u,0);
            s.scale(size,size,size);
            paint("vapor",base,LightmapTextureManager.MAX_LIGHT_COORDINATE,i%2==0?0xffc1f5ff:0xffe5ffff);
            s.pop();
        }
    }
    // An inward return on each horn meets the hand. Its endpoint follows the rider's
    // dimensions rather than scaling up the player's arms at high affinity.
    private void grips(float nod){
        float relative=mob.getFirstPassenger() instanceof PlayerEntity p?p.getScale()/(mob.getScale()*FrostFrame.MODEL):1;
        for(int side=-1;side<=1;side+=2){
            float x=side*5.65f*.9375f*relative/coat.width;
            float y=24+(22-8.6f*cos(HOLD))*.9375f*relative;
            float z=-3+8.6f*sin(HOLD)*.9375f*relative;
            float ax=side*8.9f,ay=19+.13f*breath+9.5f*cos(nod)+5.7f*sin(nod);
            float az=-16-9.5f*sin(nod)+5.7f*cos(nod);
            float dx=x-ax,dy=ay-y,dz=z-az;
            float flat=sqrt(dx*dx+dz*dz);
            begin(ax,ay,az,(float)Math.atan2(flat,dy),(float)Math.atan2(dx,dz),0);
            float length=sqrt(flat*flat+dy*dy);
            s.push();s.translate(0,length*.32f/16,0);paint("ring");s.pop();
            s.scale(1,length,1);
            paint("grip");s.pop();
            begin(x,y,z,0,0,0);paint("knob");s.pop();
        }
    }
    private static final float HOLD=-1.05f;
    public static boolean stand(LivingEntity rider,PlayerEntityModel<?> model){
        if(!FrostFrame.is(rider.getVehicle()))return false;
        model.leftLeg.pitch=model.rightLeg.pitch=0;
        model.leftLeg.yaw=model.rightLeg.yaw=0;
        model.leftLeg.roll=-.085f;model.rightLeg.roll=.085f;
        model.leftArm.pitch=model.rightArm.pitch=HOLD;
        model.leftArm.yaw=model.rightArm.yaw=0;
        model.leftArm.roll=model.rightArm.roll=0;
        model.body.yaw=model.body.pitch=0;
        model.leftSleeve.copyTransform(model.leftArm);model.rightSleeve.copyTransform(model.rightArm);
        model.leftPants.copyTransform(model.leftLeg);model.rightPants.copyTransform(model.rightLeg);
        model.jacket.copyTransform(model.body);
        return true;
    }
    public static void follow(PlayerEntity p,MobEntity mount,MatrixStack matrices,float dt,float yaw,float scale){
        var f=FrostFrame.read(mount,dt);
        float facing=lerpAngleDegrees(dt,mount.prevBodyYaw,mount.bodyYaw);
        var target=mount.getLerpedPos(dt).add(f.feet(mount,facing));
        var offset=target.subtract(p.getLerpedPos(dt));
        matrices.translate(offset.x/scale,offset.y/scale,offset.z/scale);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-facing));
        matrices.multiply(RotationAxis.POSITIVE_X.rotation(f.angle()));
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(yaw));
    }
}
