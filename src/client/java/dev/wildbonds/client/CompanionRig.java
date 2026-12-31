package dev.wildbonds.client;

import dev.wildbonds.client.mixin.AnimalParts;
import dev.wildbonds.client.mixin.LlamaParts;
import java.util.WeakHashMap;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.util.math.MathHelper;

/** A ordem é sempre traseiras, dianteiras e, no farejador, o par do meio. */
final class CompanionRig {
    private static final String[] LEGS={"right_hind_leg","left_hind_leg","right_front_leg","left_front_leg",
                                        "right_mid_leg","left_mid_leg"};
    private static final WeakHashMap<EntityModel<?>,CompanionRig> CACHE=new WeakHashMap<>();
    ModelPart head,body,tail,tailTip,neck,leftArm,rightArm,nose,beak,earL,earR,finL,finR,wingL,wingR;
    ModelPart mouth,feather,hat,mane;
    final ModelPart[] bristles=new ModelPart[6];
    final ModelPart[] legs=new ModelPart[6];
    final ModelPart[] foal=new ModelPart[4];
    private final ModelPart[] all;
    ModelPart[] tentacles;
    ModelPart forelegs,hindlegs;

    static CompanionRig of(EntityModel<?> model) {
        return CACHE.computeIfAbsent(model,CompanionRig::new);
    }
    private static ModelPart child(ModelPart parent,String name) {
        return parent!=null && parent.hasChild(name)?parent.getChild(name):null;
    }
    private CompanionRig(EntityModel<?> model) {
        if (model instanceof SinglePartEntityModel<?> single) {
            var root=single.getPart();
            if (root.hasChild("bone")) root=root.getChild("bone");
            if (model instanceof AllayEntityModel && root.hasChild("root")) root=root.getChild("root");
            if (model instanceof GhastEntityModel<?>) {
                tentacles=new ModelPart[9];
                for (int i=0;i<9;i++) tentacles[i]=child(root,"tentacle"+i);
            }
            body=child(root,"body");
            if (body==null) body=child(root,"body0");
            neck=child(root,"neck");
            head=child(root,"head");
            if (head==null) head=child(neck!=null?neck:body,"head");
            for (int i=0;i<6;i++) legs[i]=child(root,LEGS[i]);
            if (legs[0]==null) {
                legs[0]=child(root,"right_leg");
                legs[1]=child(root,"left_leg");
            }
            leftArm=child(root,"left_arm");
            rightArm=child(root,"right_arm");
            if (leftArm==null) leftArm=child(body,"left_arm");
            if (rightArm==null) rightArm=child(body,"right_arm");
            wingL=child(root,"left_wing");
            wingR=child(root,"right_wing");
            if (wingL==null) wingL=child(body,"left_wing");
            if (wingR==null) wingR=child(body,"right_wing");
            if (model instanceof PhantomEntityModel<?>) {
                wingL=child(body,"left_wing_base");
                wingR=child(body,"right_wing_base");
            }
            finL=child(body,"left_fin");
            finR=child(body,"right_fin");
            tail=child(root,"tail");
            if (tail==null) tail=child(root,"body1");
        } else if (model instanceof BipedEntityModel<?> biped) {
            head=biped.head;
            hat=biped.hat;
            body=biped.body;
            legs[0]=biped.rightLeg;
            legs[1]=biped.leftLeg;
            rightArm=biped.rightArm;
            leftArm=biped.leftArm;
        } else if (model instanceof AnimalParts animal) {
            var heads=animal.wildbonds$heads().iterator();
            if (heads.hasNext()) head=heads.next();
            var joints=animal.wildbonds$body().iterator();
            if (joints.hasNext()) body=joints.next();
            boolean hog=model instanceof HoglinEntityModel<?>;
            boolean cat=model instanceof OcelotEntityModel<?>;
            for (int i=0;i<4 && joints.hasNext();i++) legs[hog?i^2:cat?i^1:i]=joints.next();
            if (model instanceof HorseEntityModel<?>)
                for(int i=0;i<4 && joints.hasNext();i++) foal[i]=joints.next();
            if (cat || model instanceof WolfEntityModel<?>) {
                if (joints.hasNext()) tail=joints.next();
                if (joints.hasNext()) {
                    if (cat) tailTip=joints.next();
                    else neck=joints.next();
                }
            }
        } else if (model instanceof LlamaParts llama) {
            head=llama.wildbonds$head();
            body=llama.wildbonds$body();
            legs[0]=llama.wildbonds$rightHind();
            legs[1]=llama.wildbonds$leftHind();
            legs[2]=llama.wildbonds$rightFront();
            legs[3]=llama.wildbonds$leftFront();
        }
        if (model instanceof BeeEntityModel<?>) {
            wingL=child(body,"left_wing");
            wingR=child(body,"right_wing");
            forelegs=child(body,"front_legs");
            hindlegs=child(body,"back_legs");
        }
        if (model instanceof PhantomEntityModel<?>) {
            tail=child(body,"tail_base");
            tailTip=child(tail,"tail_tip");
        }
        if (tail==null) tail=child(body,"tail");
        if (tailTip==null) tailTip=child(tail,"tail_fin");
        mouth=child(head,"mouth");
        feather=child(head,"feather");
        mane=child(head,"mane");
        if (mane==null) mane=child(body,"mane");
        if (body!=null && body.hasChild("left_top_bristle")) {
            String[] positions={"top","middle","bottom"};
            for (int i=0;i<3;i++) {
                bristles[i*2]=child(body,"right_"+positions[i]+"_bristle");
                bristles[i*2+1]=child(body,"left_"+positions[i]+"_bristle");
            }
        }
        nose=child(head,"nose");
        beak=child(head,"lower_beak");
        var ears=child(head,"head");
        if (ears==null) ears=head;
        earL=child(ears,"left_ear");
        earR=child(ears,"right_ear");
        if (model instanceof BeeEntityModel<?>) {
            earL=child(child(body,"body"),"left_antenna");
            earR=child(child(body,"body"),"right_antenna");
        }
        if (earL==null) earL=child(ears,"ear1");
        if (earR==null) earR=child(ears,"ear2");
        all=new ModelPart[]{head,body,neck,tail,tailTip,leftArm,rightArm,earL,earR,nose,beak,
            legs[0],legs[1],legs[2],legs[3],legs[4],legs[5],wingL,wingR,mouth,feather,hat,mane};
    }

    // O jogo troca a pose de sentar em um único tick. Guardamos apenas as coordenadas
    // por animal, nunca os ModelParts compartilhados ou uma referência ao dono.
    static final class Seat {
        private final float[] origin,display;
        private boolean seated;
        private float last=-100,started=-100;

        Seat(CompanionRig rig) {
            origin=new float[rig.all.length*6];
            display=new float[origin.length];
        }

        private static float arc(float t,float a,float b) {
            return a+t*(float)Math.IEEEremainder(b-a,2*Math.PI);
        }

        void blend(TameableEntity pet,float delta,CompanionRig rig,HarvestMotion.Pose pose) {
            float now=pet.age+delta;
            boolean sitting=pet.isInSittingPose();
            if (now-last>5 || now<last) started=now-20;
            else if (sitting!=seated) {
                System.arraycopy(display,0,origin,0,display.length);
                started=now;
            }
            seated=sitting;
            last=now;
            float t=MathHelper.clamp((now-started)/(sitting?11:7),0,1);
            float mix=t*t*(3-2*t);
            for (int i=0;i<rig.all.length;i++) {
                var p=rig.all[i];
                if (p==null) continue;
                int k=i*6;
                if (t<1) {
                    pose.save(p);
                    p.pivotX=MathHelper.lerp(mix,origin[k],p.pivotX);
                    p.pivotY=MathHelper.lerp(mix,origin[k+1],p.pivotY);
                    p.pivotZ=MathHelper.lerp(mix,origin[k+2],p.pivotZ);
                    p.pitch=arc(mix,origin[k+3],p.pitch);
                    p.yaw=arc(mix,origin[k+4],p.yaw);
                    p.roll=arc(mix,origin[k+5],p.roll);
                }
                display[k]=p.pivotX;
                display[k+1]=p.pivotY;
                display[k+2]=p.pivotZ;
                display[k+3]=p.pitch;
                display[k+4]=p.yaw;
                display[k+5]=p.roll;
            }
        }
    }

    // Algumas camadas do jogo recalculam os ângulos num segundo modelo.
    HarvestMotion.Pose follow(CompanionRig source) {
        if (source==null || source==this) return null;
        var pose=HarvestMotion.Pose.acquire();
        for (int i=0;i<all.length;i++) {
            var from=source.all[i];
            var to=all[i];
            if (to==null || from==null) continue;
            pose.save(to);
            to.setPivot(from.pivotX,from.pivotY,from.pivotZ);
            to.setAngles(from.pitch,from.yaw,from.roll);
            to.xScale=to.yScale=to.zScale=1;
        }
        return pose;
    }
}
