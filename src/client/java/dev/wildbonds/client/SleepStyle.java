package dev.wildbonds.client;

import dev.wildbonds.client.CompanionMotion.Frame;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.util.math.MathHelper;

/** A linhagem herda as articulações do corpo que a sustenta. Ângulos em radianos. */
enum SleepStyle {
    RUMINANT(197,.038f), CURL(166,.113f), MANE(225,.036f), HEAVY(256,.027f),
    SNOUT(151,.055f), KNEEL(274,.027f), WEB(187,.024f), SHELL(235,.032f),
    TIDE(184,.137f), ROOST(203,.055f), PLUMAGE(179,.071f), POLLEN(147,.042f), DRIFT(248,.068f);

    private final int period;
    private final float sway;
    SleepStyle(int period,float sway) { this.period=period; this.sway=sway; }

    static SleepStyle forMob(MobEntity m) {
        if (m instanceof BatEntity) return ROOST;
        if (m instanceof ParrotEntity || m instanceof PhantomEntity) return PLUMAGE;
        if (m instanceof BeeEntity) return POLLEN;
        if (m instanceof AllayEntity || m instanceof GhastEntity) return DRIFT;
        if (m instanceof DolphinEntity) return TIDE;
        if (m instanceof TurtleEntity) return SHELL;
        if (m instanceof SpiderEntity) return WEB;
        if (m instanceof IronGolemEntity || m instanceof StriderEntity || m instanceof ZombieEntity) return KNEEL;
        if (m instanceof PolarBearEntity || m instanceof PandaEntity || m instanceof TameableEntity) return CURL;
        if (m instanceof AbstractHorseEntity || m instanceof GoatEntity) return MANE;
        if (m instanceof RavagerEntity || m instanceof SnifferEntity) return HEAVY;
        if (m instanceof PigEntity || m instanceof HoglinEntity) return SNOUT;
        return RUMINANT;
    }

    private float pulse(double clock,float start,float length) {
        float t=(float)((clock+period-start)%period)/length;
        if (t>=1) return 0;
        float p=MathHelper.sin(t*MathHelper.PI);
        return p*p;
    }

    void sample(Frame f,double clock,float phase) {
        float w=f.sleep;
        f.nuzzle=f.sigh=f.twitch=f.rock=0;
        if (w<.001f) return;
        f.sigh=w*pulse(clock,0,61);
        f.nuzzle=w*pulse(clock,period*.47f,44);
        f.twitch=w*(pulse(clock,period*.73f,8)-.58f*pulse(clock,period*.73f+10,7));
        // Inspiração curta, expiração longa. Os suspiros não reiniciam o ciclo.
        float breath=MathHelper.sin(phase)+.23f*MathHelper.sin(2*phase-.35f);
        f.breath=MathHelper.lerp(w,f.breath,breath*(this==HEAVY?1.28f:1.07f))+.71f*f.sigh;
        f.rock=sway*f.side*(w+.22f*w*f.drift+.39f*f.nuzzle);
        switch(this) {
            case RUMINANT -> { f.ear+=f.twitch; f.swish+=.36f*f.nuzzle; }
            case CURL -> f.swish+=f.side*(.44f*w+.17f*f.twitch);
            case MANE -> { f.ear+=.85f*f.twitch; f.swish+=f.side*(.27f*f.nuzzle+.1f*f.twitch); }
            case HEAVY -> f.sniff+=.23f*f.nuzzle+.09f*f.twitch;
            case SNOUT -> { f.sniff+=.36f*f.twitch; f.ear+=.52f*f.twitch; }
            case WEB -> {
                f.kneeBias=.085f*w+.058f*f.nuzzle;
                f.kneeWave=.072f*f.twitch;
                f.kneePhase=(float)(clock%period)*.36f;
            }
            default -> { }
        }
    }

    // Deslocamentos adicionais sobre a pose de repouso, sem mudar as raízes dos pés.
    void settle(Frame f,CompanionRig rig,HarvestMotion.Pose pose) {
        float w=f.sleep;
        if (w<.001f) return;
        float side=f.side,b=f.breath*w,a=f.sigh,t=f.twitch,n=f.nuzzle;
        switch(this) {
            case RUMINANT -> {
                // Queixo sobre o peito, pequena mastigação e orelha que rebate.
                pose.move(rig.head,.052f*b-.076f*n,side*(.11f*w+.14f*n),-.05f*side*w,.29f*w,.51f*n);
                pose.move(rig.mouth,.13f*t,0,0,.16f*t,0);
            }
            case CURL -> {
                pose.move(rig.head,.067f*w-.085f*a,side*(.41f*w+.13f*n),side*.17f*w,.35f*n,1.13f*w);
                pose.move(rig.tail,.09f*n,side*.42f*w,side*.22f*t,0,0);
                pose.move(rig.tailTip,.11f*t,side*.46f*w,0,0,0);
                pose.move(rig.legs[side>0?2:3],-.085f*t,side*.17f*n,0,-.45f*n,0);
            }
            case MANE -> {
                pose.move(rig.head,-.089f*a+.04f*b,side*(.26f*w-.14f*a),-side*.09f*n,.52f*n,.48f*w);
                pose.move(rig.mane,.04f*b,0,.052f*side*n,0,0);
                pose.move(rig.tail,.13f*a,side*.12f*t,.065f*b,0,0);
            }
            case HEAVY -> {
                pose.move(rig.neck,.067f*b,0,side*.03f*n,-.52f*a,0);
                pose.move(rig.head,-.066f*a,-.17f*w*side,0,-.35f*a,.69f*w);
                pose.move(rig.nose,.105f*t,0,side*.077f*n,0,.42f*a);
                pose.move(rig.beak,.076f*a,0,0,0,0);
            }
            case SNOUT -> {
                pose.move(rig.head,-.094f*a,side*(.17f*n-.21f*w),side*.075f*t,-.26f*a,.53f*n-.32f*t);
                pose.move(rig.legs[side>0?2:3],.055f*t,0,0,-.19f*n,0);
            }
            case KNEEL -> {
                pose.move(rig.head,.15f*w-.08f*a,-side*.25f*w,-.08f*side*w,.42f*n,0);
                pose.move(rig.leftArm,-.132f*n,.13f*w,.081f*b,0,0);
                pose.move(rig.rightArm,-.092f*a,-.13f*w,-.081f*b,0,0);
                for (int i=0;i<rig.bristles.length;i++)
                    pose.move(rig.bristles[i],0,0,(i%2==0?-1:1)*(.18f*w+.069f*t),0,0);
            }
            case WEB -> {
                pose.move(rig.head,.094f*n,side*.12f*t,0,.29f*n,.41f*w);
                pose.move(rig.tail,.082f*b,0,side*.062f*n,-.19f*a,0);
            }
            case SHELL -> {
                pose.move(rig.head,-.057f*a,-side*.22f*w,0,0,1.16f*w-.8f*a);
                for (int i=0;i<4;i++)
                    pose.move(rig.legs[i],0,(i%2==0?1:-1)*(.16f*w+.088f*n),.044f*t,0,0);
            }
            case TIDE -> {
                pose.move(rig.tail,-.11f*n,side*(.29f*w+.072f*b),0,0,0);
                pose.move(rig.tailTip,.135f*a,0,side*.081f*n,0,0);
                pose.move(rig.finL,0,-.21f*w,.24f*w+.087f*b,0,0);
                pose.move(rig.finR,0,.21f*w,-.24f*w-.087f*b,0,0);
            }
            case ROOST, PLUMAGE, POLLEN, DRIFT -> {
                float fold=this==POLLEN?.31f:this==DRIFT?.48f:.64f;
                float turn=this==PLUMAGE?.83f:this==ROOST?.23f:0;
                pose.move(rig.head,.21f*w-.08f*a,side*turn*w,side*.083f*n,.3f*n,.34f*w);
                pose.move(rig.wingL,0,fold*w+.068f*b,.13f*t,0,0);
                pose.move(rig.wingR,0,-fold*w-.068f*b,-.13f*t,0,0);
                pose.move(rig.body,.03f*b,0,f.rock,-.25f*b,0);
                pose.move(rig.feather,.36f*w-.11f*t,0,0,0,0);
            }
        }
    }
}
