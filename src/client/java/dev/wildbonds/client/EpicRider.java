package dev.wildbonds.client;

import dev.wildbonds.persistence.*;
import dev.wildbonds.mount.*;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.*;
import static dev.wildbonds.mount.EpicTiming.*;
import static net.minecraft.util.math.MathHelper.*;

public final class EpicRider {
    private EpicRider(){}
    static float whalePitch(MobEntity m,float dt){return DolphinPose.breachPitch(m,dt);}
    public static double standing(MobEntity mob,LivingEntity p,float dt){
        double rise=mob.getLerpedPos(dt).y+1.585*mob.getScale()-p.getLerpedPos(dt).y;
        var step=MountStep.on(p,mob);
        float plant=step==null?1:MountStep.ramp(9,19,step.phase(mob,dt));
        return clamp(rise,0,1.18)*plant;
    }
    // Blend the existing epic's local seat transform before control changes hands.
    public static void settle(MobEntity m,LivingEntity rider,MatrixStack s,float dt,float scale){
        var form=Mutation.of(m);
        if(form!=Mutation.CORALUME && form!=Mutation.ALTANEIRO && form!=Mutation.VIGILIA)return;
        float blend=MountStep.ramp(12,21,MountStep.on(rider,m).phase(m,dt));
        if(blend<=0)return;
        float yaw=lerpAngleDegrees(dt,m.prevBodyYaw,m.bodyYaw);
        s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-yaw));
        if(form==Mutation.CORALUME){
            double pivot=DolphinPose.riderPivot(m,rider)/scale;
            s.translate(0,pivot+.65*m.getScale()*blend/scale,-.81*blend/scale);
            s.multiply(RotationAxis.POSITIVE_X.rotation(1.37f*blend));
            s.translate(0,-pivot,0);
        }else if(form==Mutation.VIGILIA)s.translate(0,.165*m.getScale()*blend/scale,0);
        else if(!Family.natural(m))s.translate(0,standing(m,rider,dt)/scale,-.085*m.getScale()*blend/scale);
        s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(yaw));
    }
    public static void ground(MobEntity mob,MatrixStack s,float dt,float scale){
        if(Mutation.of(mob)==Mutation.ALTANEIRO && !Family.natural(mob) && mob.getFirstPassenger() instanceof LivingEntity p){
            double rise=standing(mob,p,dt);
            s.translate(0,rise/scale,-.085*mob.getScale()/scale);
        }
        if(Mutation.of(mob)==Mutation.VIGILIA)s.translate(0,.165*mob.getScale()/scale,0);
        var pose=EpicPose.of(mob,dt);
        if(pose==EpicPose.STILL)return;
        var form=Mutation.of(mob);
        float mult=mob.getScale()/scale*(form==Mutation.URSABRASA?1.2f:1);
        float radius=form==Mutation.URSABRASA?12.8f:form==Mutation.BASTIAO||form==Mutation.COLOSSO?12:7;
        float lateral=pose.board*.83f;
        float follow=radius*sin(pose.bow)+pose.advance;
        s.translate(lateral*mult,mult*(-pose.drop+radius*(cos(pose.bow)-1))/16-.57f*pose.board,mult*follow/16);
        float pivot=form==Mutation.URSABRASA?.61f:0;
        s.translate(0,pivot,0);
        s.multiply(RotationAxis.POSITIVE_X.rotation(pose.bow*.77f));
        s.multiply(RotationAxis.POSITIVE_Z.rotation(pose.bank*.74f-.23f*pose.board));
        s.translate(0,-pivot,0);
    }
    public static void aquatic(MobEntity m, MatrixStack s,float dt,float scale){
        var f=Mutation.of(m);
        if(f==Mutation.CORALUME){
            var a=EpicPose.of(m,dt);
            s.translate(0,.65*m.getScale()/scale,-.81/scale);
            s.multiply(RotationAxis.POSITIVE_X.rotation(1.37f+a.bow));
            s.multiply(RotationAxis.POSITIVE_Z.rotation(a.bank));
        }
        if(f==Mutation.CACHARONTE){
            float angle=whalePitch(m,dt);
            s.multiply(RotationAxis.POSITIVE_X.rotation(angle*.7f));
        }
    }
    public static void pose(LivingEntity p,PlayerEntityModel<?> model,float dt){
        if(!(p.getVehicle() instanceof MobEntity mob)||SharedRide.pilot(mob)!=p)return;
        var f=Mutation.of(mob);
        if(f==null||f.basic||Family.natural(mob)||f==Mutation.GLACIARCA||f==Mutation.FERRABRAS||f==Mutation.NAUTILARCA)return;
        var a=EpicPose.of(mob,dt);
        float force=a.brace;
        float age=Powers.age(mob,dt);
        float stride=clamp(mob.limbAnimator.getSpeed(dt),0,1);
        float bob=.041f*stride*sin(mob.limbAnimator.getPos(dt)*1.3f);
        float lean=.078f+.28f*force+bob;
        float hand=-.86f-.3f*force;
        if(f==Mutation.CORALUME){
            lean=0;hand=-1.49f;
            model.head.pitch=-1.07f;
            model.leftLeg.pitch=model.rightLeg.pitch=-.05f;
            model.leftLeg.yaw=model.rightLeg.yaw=0;
            model.leftLeg.roll=.066f;model.rightLeg.roll=-.066f;
        }else if(f==Mutation.ALTANEIRO){
            lean=.33f+.22f*force+bob;hand=-1.04f+.07f*force;
            float mount=a.board;
            model.leftLeg.pitch=-.25f-.64f*mount;
            model.rightLeg.pitch=.24f+.36f*mount;
            model.leftLeg.yaw=.21f;model.rightLeg.yaw=-.13f;
            model.leftLeg.roll=-.123f;model.rightLeg.roll=.123f;
            model.leftLeg.pivotZ=-1.06f;model.rightLeg.pivotZ=1.06f;
        }else if(f==Mutation.CABRANHA){hand=-1.11f;lean+=.18f;}
        else if(f==Mutation.INFEROCINO){hand=-1.15f;lean+=.21f;}
        else if(f==Mutation.NEVASTRO){lean+=.16f*pulse(age,10,16,22);hand=-.67f;}
        else if(f==Mutation.MORTE){lean=.054f+.112f*pulse(age,9,13,20);hand=-.44f;}
        else if(f==Mutation.RASGAMAR||f==Mutation.MOSASSAURO){
            lean+=.34f*Powers.pose(mob,dt);hand=-1.19f;
        }
        model.body.pitch=lean;
        model.body.pivotY=12-12*cos(lean);model.body.pivotZ=-12*sin(lean);
        model.head.pivotZ=model.body.pivotZ;model.head.pivotY=model.body.pivotY;
        if(f==Mutation.CORALUME||f==Mutation.ALTANEIRO||f==Mutation.CABRANHA||p.getMainHandStack().isEmpty()&&!p.isUsingItem()){
            model.rightArm.pitch=hand;model.rightArm.yaw=-.06f;model.rightArm.roll=.045f;}
        if(p.getOffHandStack().isEmpty()&&!p.isUsingItem()){
            model.leftArm.pitch=hand;model.leftArm.yaw=.06f;model.leftArm.roll=-.045f;}
        model.leftArm.pivotZ=model.rightArm.pivotZ=-10*sin(lean);
        model.leftArm.pivotY=model.rightArm.pivotY=12-10*cos(lean);
        model.hat.copyTransform(model.head);model.jacket.copyTransform(model.body);
        model.leftSleeve.copyTransform(model.leftArm);model.rightSleeve.copyTransform(model.rightArm);
        model.leftPants.copyTransform(model.leftLeg);model.rightPants.copyTransform(model.rightLeg);
    }
}
