package dev.wildbonds.client;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

/**
 * Coreografia aditiva na pose já resolvida da espécie. Ângulos em graus e distâncias
 * em pixels do modelo. A envoltória comum fecha com posição e velocidade nulas.
 */
final class AnimalGesture {
    private static final float RAD=MathHelper.RADIANS_PER_DEGREE;
    private final CompanionMotion.Frame f;
    private final CompanionRig r;
    private final HarvestMotion.Pose pose;
    private final MatrixStack matrices;
    private final float u,side,gain;
    private final int front,other,rear;
    private final ModelPart hand,off;

    AnimalGesture(CompanionMotion.Frame f,HarvestMotion.Pose pose,MatrixStack s,float u,float side,float gain) {
        this.f=f;
        r=f.source;
        this.pose=pose;
        matrices=s;
        this.u=u;
        this.side=side;
        this.gain=gain;
        rear=side>0?1:0;
        front=rear+2;
        other=front^1;
        hand=side>0?r.leftArm:r.rightArm;
        off=side>0?r.rightArm:r.leftArm;
    }

    private float wave(float cycles,float lag) {
        return MathHelper.sin(6.2831853f*(u*cycles-lag));
    }
    private float pulse(float peak,float radius) {
        return AnimalRoutine.smooth(1-Math.abs(u-peak)/radius);
    }
    private void move(ModelPart joint,float x,float y,float z,float dy,float dz) {
        if (joint!=null) pose.move(joint,x*gain*RAD,y*gain*RAD,z*gain*RAD,dy*gain,dz*gain);
    }
    private void rotate(ModelPart joint,float x,float y,float z) {
        move(joint,x,y,z,0,0);
    }
    private void head(float x,float y,float z) {
        if (r.head==null) return;
        // Quando a IA já virou a cabeça, resta menos curso para o gesto na mesma direção.
        float yaw=y*side;
        float room=Math.max(0,83-Math.signum(yaw)*r.head.yaw/RAD);
        if (room<Math.abs(yaw)) yaw=Math.copySign(room,yaw);
        rotate(r.head,x,yaw,z*side);
        rotate(r.hat,x,yaw,z*side);
    }
    private void reach(float dy,float dz) {
        move(r.head,0,0,0,dy,dz);
        move(r.hat,0,0,0,dy,dz);
    }
    private void chest(float dip,float pitch,float sway) {
        move(r.body,pitch,0,sway*side,dip,0);
        move(r.neck,pitch*.65f,0,sway*side*.75f,dip*.8f,0);
        if (r.neck==null || !r.neck.hasChild("head")) reach(dip*.7f,0);
    }
    private void ears(float up,float turn) {
        rotate(r.earL,up+turn*side,turn*side,-up*.65f);
        rotate(r.earR,up-turn*side,turn*side,up*.65f);
    }
    private void tail(float lift,float sweep) {
        rotate(r.tail,lift,sweep*side,0);
        rotate(r.tailTip,lift*.42f,sweep*.7f*side,0);
    }
    private void paw(int index,float pitch,float lift,float advance) {
        // As patas recolhidas no repouso só esboçam o gesto.
        float open=1-.70f*f.down;
        // No espaço do modelo, levantar para a frente leva a extremidade de +Y para -Z.
        move(r.legs[index],-pitch*open,0,0,-lift*open,-advance*open);
    }
    private void wings(float spread,float forward) {
        rotate(r.wingL,forward,-spread*.28f,-spread);
        rotate(r.wingR,forward,spread*.28f,spread);
    }
    private void arms(float a,float b,float spread) {
        rotate(hand,a,0,-side*spread);
        rotate(off,b,0,side*spread);
    }
    private void whiskers(float lift,float flutter) {
        for (int i=0;i<6;i++) {
            float curl=lift+flutter*wave(2.4f,.081f*i);
            rotate(r.bristles[i],0,0,(i%2==0?1:-1)*curl);
        }
    }
    private void fins(float angle,float thrust,float bank) {
        rotate(r.finL,thrust,0,angle+side*bank);
        rotate(r.finR,thrust,0,-angle+side*bank);
    }
    private void flippers(float left,float right,float back) {
        rotate(r.legs[2],0,-right,-right*.24f);
        rotate(r.legs[3],0,left,left*.24f);
        rotate(r.legs[0],-back,-back*.48f,0);
        rotate(r.legs[1],-back,back*.48f,0);
    }
    private void spider(float height,float tuck,float ripple,float cycles) {
        f.kneeBias=gain*tuck;
        f.kneeWave=gain*ripple;
        f.kneePhase=6.2831853f*cycles*u;
        float dy=height*gain;
        f.spiderDrop+=dy;
        matrices.translate(0,dy/16,0);
    }
    private void swim(float depth,float bow,float roll) {
        // Centro no peito e não na linha do chão. A cauda responde depois do corpo.
        matrices.translate(0,(18+depth*gain)/16,0);
        matrices.multiply(RotationAxis.POSITIVE_Z.rotation(roll*side*gain*RAD));
        matrices.multiply(RotationAxis.POSITIVE_X.rotation(bow*gain*RAD));
        matrices.translate(0,-18f/16,0);
    }

    void wakeUp() {
        var a=f.action;
        float y=a.yawn,s=a.stretch,q=a.shake;
        // A mandíbula abre depois que o queixo sobe. Na volta, as orelhas
        // continuam por alguns instantes, mesmo se as patas já estão andando.
        rotate(r.mouth,29*y,0,0);
        rotate(r.beak,21*y,0,0);
        ears(-12*y+5*s,14*q);
        switch (f.dream) {
            case RUMINANT -> {
                head(-24*y+8*s,10*y+13*q,6*y-5*q);
                reach(-.42f*y,-.82f*s);
                paw(front,14*s,.14f*s,1.08f*s);
                tail(-8*s,13*q);
            }
            case CURL -> {
                // Os dois punhos deslizam para a frente enquanto a garupa sobe.
                head(-33*y+14*s,9*q,9*y-8*q);
                reach(.49f*s,-1.25f*s);
                paw(front,27*s,-.56f*s,1.48f*s);
                paw(other,23*s,-.44f*s,1.21f*s);
                tail(25*s,17*q);
            }
            case MANE -> {
                head(-28*y+18*s,16*q,6*y);
                reach(-.72f*y,-.52f*s);
                paw(front,19*s,-.32f*s,1.03f*s);
                paw(rear^1,-13*s,-.19f*s,-.71f*s);
                rotate(r.mane,6*y,0,12*q);
                tail(-17*s,24*q);
            }
            case HEAVY -> {
                head(-18*y+9*s,9*q,4*y);
                move(r.neck,-8*y,0,0,-.71f*y,-1.89f*s);
                move(r.nose,-16*y+11*q,6*q,0,.65f*s,-.75f*y);
                paw(front,11*s,.19f*s,.72f*s);
                paw(other,11*s,.19f*s,.72f*s);
            }
            case SNOUT -> {
                head(-28*y+6*s,19*q,8*q);
                reach(-.31f*y,-.91f*y);
                paw(rear,-20*s,-.32f*s,-1.21f*s);
                tail(9*s,23*q);
            }
            case KNEEL -> {
                head(-17*y,12*q,7*s);
                arms(-67*s-14*y,-61*s,26*s);
                chest(-.54f*s,-5*s,3*q);
                whiskers(18*s,9*q);
                paw(rear,-11*s,.13f*s,-.37f*s);
            }
            case WEB -> {
                head(-16*y,10*q,5*y);
                spider(-1.16f*s,-.31f*s,.18f*q,0);
                f.kneePhase=3*y+5*s+2*q;
                tail(-11*s,7*q);
            }
            case SHELL -> {
                head(-14*y,13*q,6*s);
                reach(-.32f*y,-1.54f*s);
                flippers(24*s+7*q,24*s-7*q,12*s);
            }
            case TIDE -> {
                swim(-.41f*s,-8*y+6*s,10*s+4*q);
                head(-12*y,8*q,0);
                fins(26*s,-11*s,7*q);
                tail(-19*s+8*y,16*q);
            }
            case ROOST -> {
                head(-24*y,13*q,9*y);
                wings(39*s,9*y);
                tail(-13*s,8*q);
            }
            case PLUMAGE -> {
                head(-19*y,18*q,11*s);
                wings(32*s,12*s);
                rotate(r.feather,-21*y+9*q,0,0);
                tail(15*s,12*q);
            }
            case POLLEN -> {
                chest(-.36f*s,-7*y,6*q);
                wings(14*s+7*q,13*s);
                rotate(r.forelegs,-28*s,0,0);
                rotate(r.hindlegs,21*s,0,0);
            }
            case DRIFT -> {
                head(-21*y,8*q,6*q);
                if (r.tentacles!=null) {
                    swim(-.56f*s,-5*y,4*q);
                    for(int i=0;i<9;i++) rotate(r.tentacles[i],(i/3-1)*21*s+7*q,0,(i%3-1)*15*s);
                } else chest(-.64f*s,-6*y,6*s);
                arms(-54*s,-54*s,41*s);
                wings(27*s,11*s);
            }
        }
    }

    void strike() {
        var a=f.action;
        float p=a.brace,h=a.contact,rise=a.recover;
        float drive=h-.41f*p-.16f*rise;
        // Os sinais de contato são visuais. A resolução de dano permanece no servidor.
        if(a.kind!=null && special(a.kind,p,h,rise,drive))return;
        ears(13*h,-8*rise);
        switch(f.dream) {
            case RUMINANT -> {
                head(16*p+29*h-8*rise,-10*h,5*rise);
                reach(-.31f*h,-1.48f*drive);
                paw(front,17*h,.51f*h,.65f*h);
                tail(-11*h,8*rise);
            }
            case CURL -> {
                head(-12*p+9*h,-13*drive,6*h);
                rotate(r.mouth,23*p+7*h,0,0);
                paw(front,43*p+63*h+13*rise,1.43f*p+.72f*h,1.28f*h);
                rotate(r.legs[front],0,side*(26*p-28*h),side*(21*p-15*h));
                paw(other,9*h,.26f*h,.31f*h);
                reach(0,-.81f*h);
            }
            case MANE -> {
                head(18*p+31*h-9*rise,6*h,-5*rise);
                reach(-.27f*p,-1.76f*drive);
                paw(front,23*h,.54f*h,.83f*h);
                paw(other,12*h,.28f*h,.49f*h);
                tail(-16*h,11*rise);
            }
            case HEAVY -> {
                move(r.neck,-7*p+5*h,0,0,.49f*h,-1.79f*drive);
                head(-9*p+16*h,-9*drive,5*rise);
                rotate(r.mouth,13*p+6*rise,0,0);
                rotate(r.beak,16*p+9*rise,0,0);
                move(r.nose,18*h,0,0,-.52f*rise,-1.15f*drive);
                paw(front,14*p,.46f*p,.62f*h);
            }
            case SNOUT -> {
                head(21*p-25*h,17*drive,9*h);
                reach(-.83f*h,-1.36f*drive);
                paw(front,21*h,.54f*h,.76f*h);
                tail(15*drive,-12*h);
            }
            case KNEEL -> {
                // O golem já levanta os braços no ataque vanilla.
                head(12*h,-10*h,0);
                chest(.36f*h,6*h,-5*drive);
                arms(-11*h,6*rise,8*p);
                paw(rear,17*h,.42f*h,.71f*h);
                whiskers(-22*drive,0);
            }
            case WEB -> {
                head(8*p-14*h,7*drive,3*rise);
                spider(.47f*p-.79f*h+.21f*rise,.22f*p-.17f*h,.12f*rise,0);
                f.kneePhase=4*h+3*rise;
                tail(-19*drive,7*rise);
            }
            case SHELL -> {
                head(11*h,-4*h,0);
                reach(.16f*h,-2.12f*drive);
                flippers(31*h,24*h,13*p);
            }
            case TIDE -> {
                swim(-.31f*h,8*drive,11*drive);
                head(-8*h,-13*h,0);
                tail(17*drive,29*drive);
                fins(27*p-14*h,8*h,12*rise);
            }
            case ROOST -> {
                head(21*h-9*p,9*drive,0);
                wings(31*p-35*h,13*h);
                rotate(r.mouth,19*p,0,0);
            }
            case PLUMAGE -> {
                head(-8*p+29*h,7*h,0);
                reach(.26f*h,-1.45f*drive);
                wings(26*p-19*h,11*rise);
                tail(-17*h,9*rise);
            }
            case POLLEN -> {
                chest(-.31f*p,-26*drive,9*h);
                wings(-19*h,14*p);
                rotate(r.hindlegs,-24*h,0,0);
                rotate(r.forelegs,17*h,0,0);
            }
            case DRIFT -> {
                if (r.tentacles!=null) {
                    swim(-.48f*h,-7*drive,2*rise);
                    for(int i=0;i<9;i++) rotate(r.tentacles[i],22*drive-6*rise,0,(i%3-1)*11*h);
                } else chest(.23f*h,11*drive,6*h);
                head(12*h,0,0);
                arms(-71*h,-71*h,17*p);
                wings(28*p-16*h,8*h);
            }
        }
    }

    // Usa o aviso já recebido. Um impacto repetido não cria outro evento no servidor.
    private boolean special(dev.wildbonds.network.ImpactFx.Kind kind,float p,float h,float r0,float drive) {
        switch(kind) {
            case SHIELD -> {
                move(r.neck,5*p-8*h,0,0,.45f*drive,-1.18f*drive);
                head(8*p+6*h-4*r0,0,0);
            }
            case BLOOM, SONAR -> {
                float sweep=kind==dev.wildbonds.network.ImpactFx.Kind.SONAR?1:-1;
                head(5*p-8*h,9*drive*sweep,3*r0);
                move(r.nose,12*drive,9*h*sweep,0,-.42f*h,-.88f*drive);
                rotate(r.beak,18*h,0,0);
                ears(18*h,5*r0);
            }
            case WEB, CABLE, LEAP, SPORES -> {
                float leap=kind==dev.wildbonds.network.ImpactFx.Kind.LEAP?1:0;
                head(7*p-10*h,4*drive,0);
                spider((.47f+.32f*leap)*p-(.34f+.27f*leap)*h+.19f*r0,
                    .28f*p-.21f*h,.15f*drive,0);
                f.kneePhase=kind==dev.wildbonds.network.ImpactFx.Kind.SPORES?9*r0:3*h+2*r0;
                tail(-16*drive,6*r0);
            }
            case REEF, SURF, VORTEX -> {
                float spiral=kind==dev.wildbonds.network.ImpactFx.Kind.VORTEX?1:0;
                head(7*p-9*h,7*spiral*drive,0);
                tail(15*drive,(8+19*spiral)*drive);
                fins(19*p-13*h,8*h,9*spiral*r0);
                if(f.ride<1)swim(-.23f*h*(1-f.ride),5*drive*(1-f.ride),12*spiral*drive*(1-f.ride));
            }
            case STORM, EMBERS -> {
                float lift=kind==dev.wildbonds.network.ImpactFx.Kind.STORM?1:-1;
                head(lift*(10*p-14*h),5*r0,0);
                ears(15*h,5*r0);
                tail(-16*h,14*drive);
                paw(front,14*p+8*h,.42f*p,.6f*h);
                paw(other,11*p,.33f*p,.39f*h);
            }
            case RAM -> {
                head(-7*p+16*h-4*r0,0,0);
                move(r.neck,6*drive,0,0,.32f*h,-1.7f*drive);
                rotate(r.mouth,12*p,0,0);
            }
            case FROST, MAGMA -> {
                head(9*p-13*h,8*drive,3*r0);
                rotate(r.mouth,19*h,0,0);
                paw(front,24*p+19*h,.76f*p,.64f*h);
                paw(other,18*p+22*h,.62f*p,.49f*h);
            }
            default -> { return false; }
        }
        return true;
    }

    void perform(Gesture gesture,float yaw,float pitch) {
        if (r.head!=null && (yaw!=0 || pitch!=0)) {
            // O olhar usa o menor arco até quem chamou a atenção, sem alterar a mira real.
            float turn=MathHelper.clamp(yaw-r.head.yaw/RAD,-35,35);
            head(pitch*.52f,side*turn*.73f,0);
        }
        // Antecipação, esforço e retorno têm picos distintos.
        float a=pulse(.23f,.22f), b=pulse(.48f,.28f), c=pulse(.73f,.215f);
        float arc=wave(1,0), beat=wave(2,.17f), ripple=wave(3,.14f);
        float soft=.5f+.5f*beat;
        switch (gesture) {
            // Cumprimentos e pequenos sinais de atenção.
            case SALUTE -> { head(-19*b+7*c,7*a,4*c); reach(-.68f*b,-.4f*c); ears(-12*b,6*c); }
            case NUDGE -> { head(7*a-9*b,6*arc,3*b); reach(-.32f*b,-1.65f*b-.63f*c); chest(.23f*b,2*b,0); }
            case CURIOUS -> { head(-7*b,14*arc,19*b-9*c); reach(-.34f*a,-.55f*b); ears(-8*a,15*b); }
            case BOW -> { head(21*b-6*c,3*a,-5*b); chest(.78f*b,4*b,-2*c); paw(front,8*a,.6f*a,.5f*a); }
            case ASK -> { head(-12-7*beat,8*arc,6*c); reach(-.7f*b,-.9f*soft); paw(front,23*b,1.25f*b,.75f*b); }
            case FREEZE -> { head(-12-5*a,21*b-13*c,-6*c); reach(-.85f,0); chest(-.32f,0,-2*a); ears(-19,13*c); }
            case RECOIL -> { head(-22*a+11*b,15*c,-8*a); reach(-.9f*a,1.45f*a-.46f*b); chest(.63f*b,-4*a,3*c); }
            case SHAKE -> {
                head(4*beat,23*wave(3.6f,0),13*wave(3.6f,.16f));
                chest(.17f*beat,0,5*wave(3.6f,.29f));
                ears(9*beat,16*ripple); tail(3,20*wave(3.6f,.42f));
            }
            case SHIVER -> { head(4,5*wave(6,.12f),6*wave(6,0)); chest(.21f*ripple,1,4*wave(6,.22f)); ears(13*b,10*ripple); }
            case DEW -> { chest(-.3f*beat,2*beat,5*wave(2.6f,0)); head(-7*c,10*beat,12*wave(2.6f,.17f)); tail(8,17*ripple); }
            case BACK_CHECK -> { head(-8*a,44*b+18*c,9*b); chest(-.2f,-2,3*b); ears(-5,15*arc); }
            case FLANK_CHECK -> { head(14*b,38*b-11*c,-14*b); reach(.3f*b,.5f*b); chest(0,0,-3*b); }
            case MIDGE -> { head(-6*a+4*c,12*(a-c),11*(b-c)); ears(-8*a,20*ripple); }
            case CHIN_ROLL -> { head(-9*arc,12*beat,15*arc); reach(-.44f*b,.28f*c); }
            case NESTLE -> { head(-7*a+5*b,15*b+5*c,-11*c); reach(-.61f*a+.22f*c,.7f*b); chest(.27f*c,1,1.4f*b); }
            case DREAM_PADDLE -> { paw(front,17*beat,soft,beat); paw(other,-14*beat,1-soft,-beat); head(-3,5*c,3*arc); }
            case YAWN -> { head(-26*b+6*c,3*arc,8*c); reach(-.62f*b,.4f*a); chest(-.38f*b,-3*b,0); ears(17*b,0); }
            case SNORE -> { chest(-.44f*b+.31f*c,-3*b,1); head(-9*b+5*c,3*ripple,4*c); reach(0,-.52f*b); }
            case FORE_STRETCH -> { paw(front,28*b,1.1f*b,1.6f*b); head(-12*b,-9*b,5*c); chest(.45f*b,2,3*b); }
            case SIDESTEP -> { paw(front,12*a,.95f*a,.35f*a); paw(rear,-9*c,.71f*c,-.24f*c); chest(-.2f*b,0,-5*b); head(-7,18*b,6*c); }

            // Pastagem, focinhos, chifres e cascos.
            case GRAZE -> { head(34+5*beat,14*arc,2*beat); reach(1.22f+.36f*beat,-.68f*b); chest(.36f,3,0); }
            case CHEW -> { head(11+4*ripple,4*beat,5*wave(3,.33f)); reach(.43f*ripple,-.36f*beat); ears(-6*c,9*a); }
            case RUMINATION -> { head(-4+3*wave(4,0),7*b,4*wave(4,.21f)); reach(-.19f*beat,.26f*ripple); rotate(r.mouth,6+5*ripple,0,0); }
            case HOOF_CIRCLE -> {
                paw(front,18*arc,.9f+.5f*beat,1.15f*arc);
                rotate(r.legs[front],0,side*11*beat,side*7*b);
                chest(0,0,-3); head(14*b,9,3);
            }
            case PAW_GROUND -> { paw(front,26*beat,1.4f*soft,1.36f*beat); head(17-4*beat,9,0); chest(.28f*soft,2,-3); }
            case STAMP -> { float kick=pulse(.33f,.18f)+pulse(.63f,.16f);
                paw(front,16*kick,2*kick,.7f*kick); chest(.45f*(b+c),0,-3*kick); head(8*beat,-7,0); }
            case CAP_BALANCE -> { chest(-.54f*b,4*arc,5*beat); head(-13*b,-14*arc,-8*beat); paw(rear,7*c,.55f*c,0); }
            case SPORE -> { chest(-.44f*a+.21f*c,-2,3*beat); head(-16*a+9*b,4*c,8*beat); reach(.29f*ripple,0); }
            case FLEECE -> { chest(-.43f*beat,3*ripple,6*wave(4,0)); head(6*beat,11*ripple,-8*beat); paw(rear,9*c,.65f*c,0); }
            case FLY -> { head(-7*beat,24*a-22*c,10*ripple); paw(rear,-16*b,1.3f*b,-.91f*b); chest(0,0,3*b); }
            case BROW -> { head(25*b,16*arc,10*b); reach(.86f*b,-1.21f*c); chest(.48f*b,4,0); }
            case HEADBUTT -> { head(-15*a+36*b,3,0); reach(.59f*b,1.24f*a-1.86f*b); chest(.74f*b,5*b,0); paw(rear,-9*b,.74f*b,-.6f*b); }
            case CHIN_SCRATCH -> { head(-18+7*beat,17*b,12*ripple); rotate(r.nose,9*beat,0,0); paw(front,37*b,1.8f*b,1.3f*b); }
            case ROOT -> { head(21+12*beat,23*arc,5*ripple); reach(.62f*soft,-1.03f*b); chest(.32f*soft,2,0); }
            case TRUFFLE -> { head(20+3*ripple,16*beat,-6*beat); reach(.52f*b,-1.21f*soft); paw(front,13*a,.52f*a,.6f*a); }
            case TUSKS -> { head(13*a-25*b,23*arc,9*beat); reach(-.7f*b,-.85f*c); ears(-11*b,6*c); }
            case BRISTLE -> { head(11,-17*arc,7*beat); rotate(r.mane,8*b,0,6*beat); ears(-20,5*ripple); chest(-.47f*b,-3,0); }
            case CHARGE -> { head(19-8*c,7*arc,0); chest(.76f*b,4*b,-3*beat); paw(front,17*beat,soft,beat); reach(0,-1.16f*b); }
            case EAR_FOLD -> { ears(20*b+10*c,18*beat); head(-5*b,8*c,7*b); }
            case HORN_SALUTE -> { move(r.neck,-8*b,0,0,-1.1f*b,-1.6f*c); head(-13*a+8*b,12*arc,0); rotate(r.mouth,12*b,0,0); }
            case CHOMP -> { rotate(r.mouth,23+18*beat,0,0); move(r.neck,4*beat,0,0,0,-1.35f*b); head(-8*beat,7*arc,0); }
            case BRACE -> { chest(.91f*b,5*b,0); head(-11*b,5*arc,0); move(r.neck,0,0,0,-.8f*a,1.4f*b); paw(front,10*a,1.13f*a,0); }
            case GRIND -> { rotate(r.mouth,10+5*ripple,7*beat,0); head(6,-13*beat,7*arc); move(r.neck,0,0,0,0,-.66f*ripple); }
            case JAW_REST -> { rotate(r.mouth,18*b+5*c,0,0); head(-8*b,11*c,6*c); move(r.neck,0,0,0,-.66f*b,0); }
            case HORN_SCRAPE -> { head(-8,18*beat,15*b); move(r.neck,-4,0,0,-1.3f*b,.4f*arc); }

            // Ursos e farejador.
            case RUB_FACE -> { paw(front,58+13*beat,2.3f+soft,1.1f); head(17,21,-12*beat); chest(.4f,2,-4); }
            case BAMBOO -> { paw(front,49+8*ripple,1.8f,1.6f); head(24+5*ripple,14,6*beat); reach(.67f*soft,0); }
            case SNEEZE -> { float sneeze=pulse(.55f,.13f);
                head(-23*a+28*sneeze-8*c,0,7*c); reach(1.1f*sneeze,-1.04f*sneeze);
                chest(-.38f*a+.62f*sneeze,4*sneeze,0); rotate(r.beak,16*sneeze,0,0); }
            case REACH -> { paw(front,59*b,2.1f*b,1.25f*b); head(-18*b,9,6*c); chest(-.42f*b,-2,-4*b); }
            case PAW_COVER -> { paw(front,55*b,3.6f*b,1.7f*b); head(-7*a,17*b,-13*b); reach(0,.46f*c); }
            case AIR_SCENT -> { head(-24-5*beat,27*arc,4*c); reach(-.83f,-.64f*soft); chest(-.26f,-3,0); }
            case FISH -> { head(20*a-23*b+7*c,12*a,4*beat); reach(0,-1.16f*a); paw(front,34*b,1.25f*b,.55f*b); }
            case BEAR_SWIPE -> { paw(front,52*a+31*b,1.6f*b,.88f*b); rotate(r.legs[front],0,side*24*arc,side*20*beat); head(8,16*arc,2); }
            case SNOW_NOSE -> { head(6,17*arc,7*beat); reach(.32f*soft,-.8f*b); chest(.16f*b,1,1.5f*arc); }
            case SCENT_WIND -> { head(-16-5*beat,22*arc,2); move(r.nose,-17+6*ripple,0,0,-.86f,-.82f*soft); ears(-18*b,8*arc); }
            case SCENT_TRACE -> { head(7+3*beat,21*arc,0); move(r.nose,14*beat,0,0,.47f*beat,-1.55f*b); rotate(r.beak,9*soft,0,0); }
            case EARS_UP -> { ears(-24*b-10*a,17*arc); head(-13*b,22*c,-6*a); reach(-.52f*b,0); }
            case SIFT -> { move(r.nose,20*beat,11*arc,0,0,-1.2f*soft); rotate(r.beak,7+6*beat,0,0);
                head(5,12*beat,0); paw(front,22*b,.84f*b,1.3f*b); }
            case SCENT_FAN -> { head(-6,27*arc,-7*arc); rotate(r.nose,-18,18*beat,0); ears(11*ripple,9*beat); }
            case MOSS_ROCK -> { chest(-.74f*b,3*beat,4*arc); head(-6*b,-13*arc,3*beat);
                paw(4+rear,15*b,1.1f*b,0); paw(rear,-12*c,.8f*c,0); }
            case NOSE_CURL -> { move(r.nose,-24*b,12*c,0,-.74f*b,.6f*c); head(-6*b,5*c,3); }
            case BEAK_DREAM -> { rotate(r.beak,8*soft+6*c,0,0); rotate(r.nose,-9*soft,0,0); ears(8*c,7*beat); head(-4,0,4*b); }

            // Cavalos, muares e camelídeos.
            case WHINNY -> { head(-28*b-7*beat,9*arc,6*c); chest(-.5f*b,-3,0); ears(-17*b,10*c); tail(13*b,12*arc); }
            case MANE_TOSS -> { head(14*a-26*b,17*arc,12*beat); rotate(r.mane,5*beat,8*c,4*ripple); ears(14*c,10*arc); }
            case FLY_TAIL -> { tail(18*soft,47*wave(2.5f,0)); head(4,28*c,-4*c); paw(rear,-13*b,1.17f*b,-.34f*b); }
            case TAIL_CURL -> { tail(10*beat,30*b+9*c); rotate(r.tailTip,6,side*16*beat,0); head(-4,8*c,5*c); }
            case BRAY -> { head(-19-11*beat,4*arc,6*beat); ears(22*beat,11*ripple); chest(-.3f*soft,-2,0); }
            case RADAR -> { ears(-14,25*beat); head(-7,26*arc,-6*beat); reach(-.4f*b,0); }
            case BRUSH_MANE -> { head(11*beat,25*arc,18*beat); ears(12*ripple,8*beat); rotate(r.mane,7*arc,0,8*beat); }
            case PACK_CHECK -> { head(9,42*b+15*c,-7*b); chest(.17f,-1,-3*b); paw(rear,-11*a,.67f*a,-.39f*a); }
            case GHOST_SCAN -> { head(-19*a+13*c,32*arc,17*b); reach(-.65f,-.61f*b); tail(-5,21*c); }
            case RATTLE -> { head(5*ripple,10*wave(5,.12f),6*beat); chest(.26f*beat,2,3*ripple); paw(front,10*beat,.6f*soft,0); }
            case SKULL_ARC -> { head(18*arc,20*beat,21*arc); reach(0,-.72f*b); chest(.34f*b,3,-2*arc); }
            case STAGGER -> { chest(.78f*b,4*b,5*arc); head(19*b-8*c,11*c,-11*arc); paw(front,12*a,1.2f*a,1.2f*a); }
            case SKY_SNIFF -> { head(-23-6*beat,18*arc,-4*beat); reach(-.83f*b,-.52f*c); ears(-11*b,6*c); }
            case SPIT_FEINT -> { head(-17*a+15*b,7*c,0); reach(-.53f*a,1.2f*a-1.6f*b); chest(.29f*b,3*b,0); }
            case KNEE_DIP -> { paw(front,23*b,.85f*b,.35f*b); paw(other,13*c,.62f*c,.4f*c); chest(.82f*b,4*b,2*arc); head(-13*b,7,0); }

            // Companheiros menores.
            case WAG -> { tail(12,49*wave(3,0)); head(-12,12*arc,13*b); chest(-.15f,0,4*ripple); ears(-15,9*beat); }
            case PLAY_BOW -> { chest(1.15f*b,9*b,2*beat); head(-18*b,6*arc,8*c); reach(.7f*b,-.52f*b);
                paw(front,21*b,.29f*b,1.25f*b); paw(other,21*b,.29f*b,1.25f*b); tail(17,31*beat); }
            case HOWL -> { head(-47*b-16*c,4*arc,5*b); reach(-.87f*b,0); chest(-.46f*b,-6*b,0); tail(-9,12*arc); }
            case TRACK -> { head(24+5*ripple,26*arc,-4*beat); reach(.53f,-.75f*soft); tail(12,17*beat); }
            case SCRATCH -> { paw(rear,53+17*ripple,2+soft,1.95f); rotate(r.legs[rear],0,0,side*20); head(11,25,15*beat); tail(-4,18*arc); }
            case CAT_HELLO -> { tail(44,20*arc); rotate(r.tailTip,-31,16*beat,0); head(-14,8,13*b); chest(-.58f*b,-4,3*arc); }
            case STALK -> { chest(.72f,4,4*beat); head(-6,15*arc,4); reach(.22f,-.8f*b); tail(-15,11*ripple); }
            case WASH -> { paw(front,61+8*beat,1.7f+soft,1.22f); head(21+10*beat,18,11*arc); tail(-3,14*c); }
            case KNEAD -> { paw(front,17*soft,.83f*soft,.64f*soft); paw(other,17*(1-soft),.83f*(1-soft),.64f*(1-soft));
                head(14+4*beat,0,4*beat); chest(.24f,2,3*beat); }
            case POUNCE -> { chest(.88f*a-.51f*b,5*a-3*b,2*beat); head(-5,0,3); reach(0,-1.15f*b);
                paw(front,38*b,.9f*b,1.1f*b); paw(other,31*b,.8f*b,.93f*b); tail(18,17*beat); }
            case CAT_DREAM -> { ears(6,19*ripple); rotate(r.tailTip,13*arc,23*beat,0); paw(front,13*c,1.23f*c,.54f*c); head(-5,3,5*c); }
            case BIRD_BOW -> { head(21*b-7*c,9,6*beat); chest(.43f*b,9*b,0); tail(18*b,0); wings(13*b,-5); }
            case PECK -> { head(19+17*ripple,8*arc,0); reach(.68f*soft,-.51f*soft); chest(.25f*soft,7*soft,0); tail(8*beat,0); }
            case CREST -> { rotate(r.feather,-31*b,0,13*beat); head(-18*b,25*arc,12*c); wings(11,4); }
            case RUFFLE -> { wings(17+11*ripple,9*beat); head(0,14*ripple,13*beat); tail(8,19*beat); rotate(r.feather,14*beat,0,0); }
            case FLAP -> { wings(42+31*wave(3.5f,0),-8*beat); chest(-.34f*soft,-8,0); head(-11,0,0); tail(13,0); }
            case PREEN -> { head(22,55,-16+7*beat); reach(.33f*soft,.34f); rotate(side>0?r.wingL:r.wingR,-18,0,-side*23); }
            case BIRD_DANCE -> { head(12*beat,18*arc,26*beat); wings(19+11*beat,7*arc); tail(11,23*beat); chest(.36f*ripple,0,-8*beat); }
            case HOP -> { float jump=1.47f*b-.39f*a-.28f*c;
                matrices.translate(0,-jump*gain/16,0); wings(36*b,-18*b); head(-13*b+7*c,0,5); tail(19*b,0); }
            case WING_COVER -> { wings(21*b,27*b); head(16,28*b,-19*b); reach(.31f*b,0); }
            case BEAK_TUCK -> { head(24*b,37*b,14*c); reach(.39f*b,.63f*b); rotate(r.feather,14*b,0,0); }
            case TOE_CURL -> { paw(rear,34*b,.87f*b,.4f*b); chest(.19f,0,-8*b); head(14*b,16*b,7*c); }
            case FAN -> { tail(17*beat,21*arc); wings(14*b,-6); head(-7,9*c,7*beat); }

            // O golem movimenta o braço inteiro. O zumbi já parte com os braços erguidos.
            case WAVE -> { arms(-98,-8,13+14*beat); rotate(hand,0,side*16*beat,0); head(-8,8*arc,6); }
            case OFFER -> { arms(-65-16*b,-19,-6); move(hand,0,0,0,-.74f*b,-1.02f*b); head(12*b,15,6*c); }
            case SENTINEL -> { head(-6,41*arc,0); arms(-21*a,-26*c,9); chest(-.37f*b,0,2*arc); }
            case DUST -> { arms(-38*a-12*b,-38*b-12*c,12*beat); chest(.44f*b,3,4*arc); head(16*b,15*arc,4*beat); }
            case WRISTS -> { arms(-38,-35,-8); rotate(hand,11*beat,side*20*arc,0); rotate(off,-11*beat,-side*20*arc,0); head(17,10*beat,0); }
            case GUARD -> { arms(-80*b-42*c,-56*b-71*c,-12*b); head(8,-13*arc,0); chest(.42f,3,0); }
            case KNUCKLES -> { arms(-63,-63,-11*b); rotate(hand,0,-side*17*b,0); rotate(off,0,side*17*b,0); head(15*b,0,4*beat); }
            case SHOULDER -> { move(hand,-22*b,0,-side*13*b,-1.83f*b,.71f*c); move(off,8*arc,0,0,-1.33f*c,0); head(-5,-19*b,9*b); }
            case HAND_REST -> { arms(-13*b,7*c,-5*b); move(hand,0,0,0,-.52f*a,0); head(6*b,9*b,-4*c); }
            case HEAD_BOW -> { head(16*b,8*a,-6*c); reach(.44f*b,0); arms(7*b,7*b,3*c); }
            case RUST -> { head(-8*beat,6*ripple,5*arc); rotate(hand,6*ripple,0,side*3*beat); chest(-.29f*b,-2,1); }
            case ARM_FOLD -> { arms(-21*b,-24*c,-9); rotate(hand,0,-side*17*b,0); head(-6,12*c,3); }
            case Z_REACH -> { arms(-22*b,23*arc,8); move(hand,0,0,0,-.44f*b,-1.57f*b); head(12*b,8,11*arc); }
            case Z_HUNGER -> { arms(18*beat,-18*beat,-6); head(11+7*beat,14*arc,7); reach(0,-.73f*soft); }
            case Z_JOLT -> { head(-19*a+12*b,28*c,18*b); arms(-28*a+17*c,9*beat,12*a); chest(.5f*b,-4*a,4*c); }
            case Z_RAIN -> { arms(-26*b,27*arc,13*beat); head(-24,15*arc,7*ripple); chest(.23f*beat,2,3*beat); }
            case Z_LURCH -> { chest(.53f*b,8*b,7*arc); arms(23*arc,28*b,4); head(15*b,-8,-13*arc); paw(rear,13*a,.64f*a,.71f*a); }
            case Z_GRAB -> { arms(-14*beat,-14*beat,-7*soft); move(hand,0,0,0,0,-1.2f*soft); head(-7*beat,7*arc,6); }
            case Z_ARM -> { arms(53*b,-12,8); rotate(off,0,side*26*b,0); head(21*b,19,7*c); }
            case Z_SLUMP -> { arms(58*b,34*c,0); head(24*b,8,21*c); chest(.75f*b,6*b,5*c); }
            case Z_NAP -> { head(16*b,17*c,8*beat); arms(14*b,11*c,0); chest(.29f*b,4*b,0); }
            case Z_TWITCH -> { float twitch=pulse(.31f,.13f)+pulse(.63f,.12f); arms(-21*twitch,4,3); head(-8*twitch,5,7*beat); }
            case Z_CHIN -> { arms(-41*b,-7,-8*b); rotate(hand,0,-side*19*b,0); head(7*b,19,11*c); }
            case Z_DREAM -> { arms(16*beat,-16*beat,4*arc); head(-6,9*c,4); paw(rear,-11*beat,.44f*soft,0); }

            // Passolargo, com uma onda que atravessa as seis cerdas.
            case BRISTLE_UP -> { whiskers(26*b,8); chest(-.62f*b,-8*b,3*arc); }
            case STRIDE_BEG -> { chest(-.72f*soft,-12+6*beat,5*arc); whiskers(13,9); paw(rear,13*b,1.13f*b,.43f*b); }
            case STRIDE_LOOK -> { rotate(r.body,-8,side*24*arc,side*9*b); whiskers(15*a,6); }
            case STEAM -> { chest(.42f*ripple,6*beat,5*ripple); whiskers(-15*b,18); }
            case TAP -> { paw(rear,16*soft,1.51f*soft,soft); chest(.27f*beat,5,-6); whiskers(5,7); }
            case STILT_LEAN -> { chest(-.42f*b,-4,11*arc); paw(rear,-13*a,1.22f*a,0); paw(rear^1,-13*c,1.22f*c,0); }
            case WARM -> { chest(.72f*b,-14*b,3*arc); whiskers(18,4); rotate(r.body,0,side*13*arc,0); }
            case STRIDE_DANCE -> { chest(-.54f*soft,6*arc,11*beat); paw(0,17*beat,1.19f*soft,0); paw(1,-17*beat,1.19f*(1-soft),0); whiskers(9,12); }
            case BRISTLE_FOLD -> { whiskers(-24*b,7); chest(.35f*b,3,2*arc); }
            case STRIDE_NAP -> { chest(.6f*b,11*b,6*c); whiskers(-11,3); }
            case TOE_DANCE -> { paw(rear,18*beat,1.7f*soft,0); whiskers(3,10); chest(0,2,4*arc); }
            case COLD -> { chest(.22f*ripple,2,5*wave(5,0)); whiskers(-9,16); }

            // Tartaruga e golfinho. A curva do nado se propaga da base à ponta da cauda.
            case PERISCOPE -> { reach(-.85f*b,-1.32f*b); head(-24*b,22*arc,7); flippers(11*b,11*b,-4); }
            case SEA_BITE -> { head(12+8*beat,11*arc,0); reach(.34f*soft,-1.56f*soft); flippers(8*arc,-8*arc,0); }
            case RETRACT -> { reach(0,3.83f*b+1.34f*c); head(9*b,0,0); flippers(28*b,28*b,17*b); }
            case FLIP_DRY -> { flippers(21*beat,-21*beat,12*ripple); head(-8,14*ripple,9*beat); }
            case SAND_SCOOP -> { flippers(6,6,0); rotate(r.legs[rear],15*beat,side*26*beat,0); head(-9,19*b,-4); }
            case STARGAZE -> { head(-34*b,17*c,8*b); reach(-.61f*b,-.77f*b); flippers(-14,-14,5); }
            case PADDLE -> { flippers(28*arc,-28*arc,15*beat); head(-6,11*arc,-7*beat); }
            case SHELL_ROCK -> { chest(-.37f*soft,2*beat,4*arc); head(-7,-12*arc,6*arc); flippers(12*beat,12*beat,-7); }
            case FLIPPER_FOLD -> { flippers(29*b,23*c,16*a); reach(.12f,1.11f*b); }
            case SEA_DREAM -> { flippers(13*beat,13*wave(2,.42f),8*ripple); head(-4,7*c,5*b); }
            case SHELL_PEEK -> { reach(-.38f*b,-2.36f*b); head(-8*b,23*arc,5*b); flippers(-8*b,-8*b,0); }
            case DOLPHIN_BOW -> { swim(.53f*b,15*b-6*c,4*arc); head(9*b,7,3); tail(-17*b,6); fins(11*b,0,4*arc); }
            case FISH_CATCH -> { swim(-.9f*b,-17*b+7*c,0); head(-16*b,5,0); tail(23*a-14*c,0); fins(24*b,8,0); }
            case ECHO -> { head(-9+6*ripple,22*arc,9*beat); fins(14*soft,0,12*arc); tail(9*beat,18*arc); }
            case TAIL_BEAT -> { swim(.61f*beat,6*beat,0); tail(27*wave(2,.31f),0); rotate(r.tailTip,19*wave(2,.54f),0,0); fins(12,-8*beat,0); }
            case BANK -> { swim(-.43f*b,-6,31*b); head(4,18*b,-9); tail(-8,-24*b); fins(7,6,24*b); }
            case SCULL -> { fins(25*beat,17*arc,12*arc); tail(8,21*wave(2,.34f)); head(-4,9*beat,0); }
            case SURFACE -> { swim(-1.6f*b,-21*a+14*c,7*arc); head(-9*b,0,0); tail(21*arc,0); fins(21*b,0,0); }
            case CORKSCREW -> { swim(-.6f*beat,-6*arc,39*arc); fins(8*beat,5,19*arc); tail(17*beat,22*arc); head(0,10,-12*arc); }
            case GLIDE -> { swim(-.91f*b,-7*b,13*arc); fins(-19,9,5*arc); tail(11*arc,8); }
            case FIN_FOLD -> { fins(33*b,21*b,3*arc); swim(.48f*b,6*b,6*c); head(6*b,0,4); }
            case SLOW_DIVE -> { swim(1.25f*b,18*a-11*c,7*b); tail(-16*wave(1,.18f),4); fins(14*arc,7,0); }
            case BUBBLES -> { swim(-.47f*soft,-8,6*arc); head(-14+6*ripple,11*arc,0); rotate(r.nose,5*ripple,0,0); fins(9*beat,0,0); }

            // Aranha comum. O deslocamento vertical é compensado pela cinemática inversa.
            case ANTENNA -> { spider(-.72f*b,-.2f*b,.18f,1); head(-19*b,17*arc,9); }
            case SPY -> { spider(.68f*b,.26f*b,.13f,1); head(9,21*arc,7*b); reach(.19f,-.77f*soft); }
            case WEB_GUARD -> { spider(-1.24f*b,-.37f*b,.17f,2); head(-14,24*arc,3); rotate(r.tail,-11*b,0,0); }
            case VIBRATE -> { spider(.37f*ripple,0,.32f,4); head(5*beat,12*ripple,7*beat); rotate(r.tail,6*ripple,0,7*beat); }
            case LEG_WAVE -> { spider(-.32f*arc,0,.51f,1.68f); head(-5,18*arc,9*beat); }
            case PROBE -> { spider(.55f*soft,.13f,.22f,2.5f); head(15*soft,17*beat,0); reach(.24f,-.67f*soft); }
            case COIL -> { spider(1.33f*b-.56f*c,.54f*b,-.21f,1); head(-12*b,6,0); rotate(r.tail,18*b,0,0); }
            case THREAD -> { spider(-.52f*b,-.12f,.27f,2); rotate(r.tail,-17*b,side*19*arc,0); head(-8,-23*arc,8*c); }
            case EIGHT_FOLD -> { spider(.34f*b,.27f*b,.16f,1); head(7,9*c,-4); }
            case WEB_DREAM -> { spider(-.34f*soft,-.07f,.26f,2.7f); head(-5,6*beat,4*c); }
            case ABDOMEN -> { spider(-.19f*b,-.13f*b,.1f,1); move(r.tail,13*arc,0,side*8*beat,-.57f*b,0); }
            case CURL -> { spider(.28f*c,-.22f*a,.12f,1.32f); head(-4,17*b,12*b); rotate(r.tail,-6,-side*14*b,0); }
        }
    }
}
