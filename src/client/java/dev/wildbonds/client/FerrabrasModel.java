package dev.wildbonds.client;

import dev.wildbonds.persistence.Powers;

import dev.wildbonds.persistence.GroundMounts;
import java.util.WeakHashMap;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

/** Mecanismos do Ferrabrás. As peças são imutáveis, cada junta usa o próprio sistema local. */
final class FerrabrasModel {
    private final MutationModels skin;
    private final MatrixStack s;

    FerrabrasModel(MutationModels skin,MatrixStack matrices) {
        this.skin=skin;
        s=matrices;
    }

    private static final class Hatch {
        float from,goal,start;
        Hatch(float open) { from=goal=open; }
        float at(float time) {
            float t=MathHelper.clamp((time-start)/12f,0,1);
            return MathHelper.lerp(t*t*(3-2*t),from,goal);
        }
    }
    private static final WeakHashMap<MobEntity,Hatch> HATCHES=new WeakHashMap<>();

    // Quando o piloto olha em primeira pessoa, o corpo não é desenhado.
    static void inside(MobEntity m) {
        var state=HATCHES.get(m);
        if (state==null) HATCHES.put(m,new Hatch(0));
        else state.from=state.goal=0;
    }

    private void cockpit(MobEntity m,float time) {
        boolean seat=GroundMounts.saddled(m);
        if (seat) {
            skin.part("seat");
            skin.glow("instruments");
        }
        boolean openForPilot=FerrabrasView.boarding(m) || dev.wildbonds.persistence.FerrabrasCabin.linking(m)
            || dev.wildbonds.persistence.MountStep.moving(m);
        float target=seat && (!m.hasPassengers() || openForPilot)?1:0;
        var state=HATCHES.computeIfAbsent(m,ignored->new Hatch(target));
        float open=state.at(time);
        if (state.goal!=target) {
            state.from=open;
            state.goal=target;
            state.start=time;
        }
        for (int side=-1;side<=1;side+=2) {
            s.push();
            move(side*8,-.03f,12.74f);
            yaw(side*115*open);
            skin.part(side==1?"doorL":"doorR");
            s.pop();
        }
    }

    private void move(float x,float y,float z) { s.translate(x/16,y/16,z/16); }
    private void pitch(float deg) { s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(deg)); }
    private void yaw(float deg) { s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(deg)); }
    private void roll(float deg) { s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(deg)); }

    void draw(MobEntity m,ModelPart root,float delta) {
        float time=m.age+delta;
        float heat=Powers.pose(m,delta);
        var head=root.getChild("head");
        var beat=HarvestMotion.beat(m,delta);
        var motion=CompanionMotion.current(m);
        float relax=motion==null?0:motion.down;
        float flex=motion==null?0:motion.signature, lock=motion==null?0:motion.echo;
        float drop=motion==null?0:motion.mechDrop;
        float bow=motion==null?0:motion.mechBow;
        float pressure=motion==null?0:Math.min(1,motion.land+.45f*Math.abs(motion.load));
        float recoil=beat==null?0:Math.max(0,beat.force());
        float guard=Powers.winding(m,delta);
        float age=Powers.age(m,delta);
        float plant=dev.wildbonds.mount.EpicTiming.pulse(age,0,8,17);
        float engage=dev.wildbonds.mount.EpicTiming.pulse(age,7,11,21);
        float torque=-14*guard+19*recoil-6*plant+4*engage;
        float vent=.54f*MathHelper.sin(time*.23f)*heat;
        s.push();
        // A origem do modelo maior continua no chão. A escala nativa já inclui a afinidade.
        move(0,24,0);
        s.scale(.75f,.75f,.75f);
        move(0,-24,0);
        s.push();
        move(0,-4.5f+plant*1.33f-.62f*engage,0);
        yaw(torque);pitch(4*plant-2*engage+vent);
        skin.part("frame");
        skin.plate("armor");
        skin.glow("reactor");
        cockpit(m,time);
        s.pop();

        s.push();
        move(0,-25.98f-(beat==null?0:.2f*beat.breath()),-6.5f);
        s.multiply(RotationAxis.POSITIVE_Y.rotation(MathHelper.clamp(head.yaw,-.87f,.87f)));
        s.multiply(RotationAxis.POSITIVE_X.rotation(MathHelper.clamp(head.pitch,-.49f,.49f)));
        s.multiply(RotationAxis.POSITIVE_Z.rotation(head.roll));
        yaw(-12*flex);
        pitch(9*lock+3*pressure-4*recoil);
        skin.part("head");
        skin.face();
        skin.plate("helmet");
        s.pop();

        for (int side=-1;side<=1;side+=2) {
            boolean left=side==1;
            var leg=root.getChild(left?"left_leg":"right_leg");
            s.push();
            // O pé rígido tem 12,77 px à frente e 7,23 atrás da articulação.
            float arc=leg.pitch*.9f;
            float fold=motion==null?0:motion.sit;
            float support=fold*(24.5f*(1-MathHelper.cos(arc))
                -(arc>0?15.4f:8.4f)*Math.abs(MathHelper.sin(arc)));
            float sole=24.41f*(1-MathHelper.cos(arc))
                -(arc>0?14.30f:8.10f)*Math.abs(MathHelper.sin(arc));
            float step=motion==null?0:motion.walk;
            support+=(1-fold)*(sole-.95f*step*Math.max(0,-side*(motion==null?0:motion.shift)));
            float width=side*(8.41f+1.24f*heat);
            float terrain=EpicFeet.support(m,side<0?0:1,delta,width,24*MathHelper.sin(arc),.75f);
            move(width,-.5f+support-drop/.75f-terrain,0);
            yaw(-side*9);
            s.multiply(RotationAxis.POSITIVE_X.rotation(arc-bow));
            s.scale(1.11f,1.225f,1.12f);
            skin.supportedFoot(leg,"leg",arc-bow);
            s.pop();

            var arm=root.getChild(left?"left_arm":"right_arm");
            float hit=beat==null?0:(left?beat.left():beat.right());
            float tension=hit<0?hit:MathHelper.clamp(Math.max(hit,(-arm.pitch-.64f)*.88f),0,1);
            s.push();
            yaw(torque);
            move(side*21.94f,-22.2f+plant*1.33f-.62f*engage,.3f-2*hit+braceOffset(guard,left));
            s.multiply(RotationAxis.POSITIVE_Y.rotation(arm.yaw));
            float inspect=side<0?flex:lock*.44f;
            float brace=left?guard*.42f:guard;
            pitch(-24*inspect-12*heat-42*hit+7*brace+4*pressure);
            roll(-side*(10-8*tension-6*relax+6*inspect));
            s.multiply(RotationAxis.POSITIVE_X.rotation(arm.pitch));
            skin.part("arm");
            skin.part(left?"mark":"badge");
            move(0,14,0);
            pitch(-30+24*tension-11*relax-9*brace-4*pressure);
            tension=Math.max(tension,heat*.68f+.32f*Powers.winding(m,delta));
            forearm(side,time,lock>0?Math.max(tension,.91f*lock):tension,Math.max(relax,flex));
            s.pop();
        }
        s.pop();
    }

    private static float braceOffset(float guard,boolean left){return guard*(left?-1.8f:3.1f);}
    private void forearm(int side,float time,float tension,float relax) {
        s.push();
        s.scale(1.2f,1.11f,1.2f);
        skin.part("fore");
        skin.part(side==1?"shieldL":"shieldR");
        skin.glow("pulse");
        skin.plate("gauntlet");
        s.pop();
        move(0,15.04f,0);
        yaw(-side*15);
        pitch(10-9*tension);
        s.scale(1.42f,1.42f,1.42f);
        skin.part("palm");
        for (int i=0;i<4;i++) {
            float rest=.26f+.082f*i+.13f*MathHelper.sin(time*.105f+side*1.65f-i*.42f);
            // Abre na preparação. Os dedos externos fecham primeiro e travam antes do contato.
            float close=MathHelper.clamp((tension+.14f-.036f*(3-i))/.98f,0,1);
            float opening=MathHelper.clamp(-tension*5,0,1);
            float curl=MathHelper.lerp(close,rest*(1-.64f*relax)*(1-opening),1);
            float delay=(1-close)*MathHelper.sin(time*.105f+side*1.65f-i*.42f-.82f);
            finger(side,i,curl,delay);
        }
        float drift=.09f*(1-Math.abs(tension))*MathHelper.sin(time*.105f+side*1.65f-1.18f);
        thumb(side,MathHelper.clamp(tension+drift-.12f*relax,-.22f,1));
    }

    // Indicador até o mínimo. Cada uma das três rotações é relativa à falange anterior.
    private void finger(int side,int i,float curl,float delay) {
        s.push();
        move(side*(i-1.5f)*3.5f,6.16f,-3.18f);
        roll(-side*(i-1.5f)*(3.1f+.56f*delay)*(1-curl));
        pitch(12+49*curl);
        skin.part("proximal");
        move(0,3.78f,0);
        pitch(25+58*curl+3.2f*delay);
        s.scale(.91f,1,1);
        skin.part("middle");
        move(0,3.2f,0);
        pitch(22+48*curl+5.4f*delay);
        s.scale(.89f,1,1);
        skin.part("tip");
        s.pop();
    }

    private void thumb(int side,float curl) {
        s.push();
        move(-side*7.25f,1.92f,1.67f);
        roll(side*(24-15*curl));
        yaw(-side*(24-14*curl));
        pitch(29+16*curl);
        skin.part("thumb");
        move(0,4,0);
        roll(-side*(69+17*curl));
        pitch(7+15*curl);
        skin.part("thumbEnd");
        s.pop();
    }

    /** Reutiliza os mesmos punhos, travando as juntas no pico do golpe de mineração. */
    void hands(HarvestMotion.Beat beat,float time) {
        for (int side=-1;side<=1;side+=2) {
            float hit=side==1?beat.left():beat.right();
            s.push();
            s.translate(-side*(.373f-.235f*hit),-.344f+.16f*hit,-.49f-.32f*hit);
            s.scale(-.25f,-.25f,.25f);
            yaw(side*(8+9*hit));
            pitch(-85-9*hit);
            move(0,-15.04f,0);
            forearm(side,time,MathHelper.clamp(hit,-.18f,1),0);
            s.pop();
        }
    }
}
