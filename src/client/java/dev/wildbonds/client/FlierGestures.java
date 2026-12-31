package dev.wildbonds.client;

import dev.wildbonds.persistence.CompanionOrders;
import java.util.SplittableRandom;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.*;
import net.minecraft.util.math.MathHelper;

/** Direção de gestos por indivíduo. Só o estado visual vive aqui. */
final class FlierGestures {
    enum Cue {
        LISTEN, SURVEY, GROOM, STRETCH, PLAY, RUFFLE, DROWSY, DISPLAY, BALANCE, FIDGET, INSPECT, REST,
        GREET, OFFER, DRY, FLINCH, LAUNCH, LAND, CLIMB, DIVE
    }
    private static final Cue[] REPERTOIRE=Cue.values();
    private static final int AMBIENT=Cue.GREET.ordinal();

    // Ângulos em graus. Um lado com sinal positivo e o outro negativo para movimentos alternados.
    static final class Frame {
        float nod, look, tilt, jaw, close, ears, listen, reach, lift, rock;
        float shoulder, bank, sweep, wrist, twist, glide, trail, rudder, fan;
        float limbs, stride, spread, curl, fore, hind, halo, flare;

        private void attenuate(float awake) {
            nod*=awake; look*=awake; tilt*=awake; jaw*=awake; ears*=awake; listen*=awake;
            reach*=awake; lift*=awake; rock*=awake; shoulder*=awake; bank*=awake;
            sweep*=awake; wrist*=awake; twist*=awake; glide*=awake; trail*=awake;
            rudder*=awake; fan*=awake; limbs*=awake; stride*=awake; spread*=awake;
            curl*=awake; fore*=awake; hind*=awake; halo*=awake; flare*=awake;
            close*=awake;
        }

        void sleep(CompanionMotion.Frame f) {
            float w=f.sleep,b=w*f.breath,n=f.nuzzle,t=f.twitch,a=f.sigh;
            attenuate(1-w);
            close=Math.max(close,w);
            switch(f.dream) {
                case ROOST -> {
                    // A membrana envolve o peito, as orelhas ainda respondem aos sonhos.
                    shoulder-=15*w-3*b; wrist-=22*w+4*n; sweep+=12*w;
                    ears-=24*w; listen+=13*t; curl+=18*w; tilt+=f.side*7*n;
                    nod+=24*w-5*a; reach-=.5f*w; jaw+=4*a;
                }
                case PLUMAGE -> {
                    look+=f.side*(64*w+8*n); nod+=23*w-4*b; tilt+=f.side*14*w;
                    reach-=1.25f*w; ears-=21*w-7*t; shoulder+=8*w+3*b;
                    fan+=5*n; trail-=8*w; curl+=8*w+4*t;
                }
                case POLLEN -> {
                    ears+=32*w+6*b; listen+=16*t; nod+=15*w-6*a;
                    sweep+=23*w; shoulder-=18*w; wrist+=9*t;
                    fore+=15*w; hind-=13*w; spread+=9*w; trail+=9*w+4*b;
                }
                case DRIFT -> {
                    nod+=27*w-4*b; halo-=.64f*w-.18f*b; limbs+=21*w;
                    spread-=17*w; curl+=25*w; shoulder-=28*w-4*b;
                    sweep+=34*w; wrist-=19*w+6*n; flare+=.29f*a;
                }
                default -> { }
            }
        }

        void actions(CompanionMotion.Frame f) {
            var a=f.action;
            if (a.waking==0 && a.attack==0) return;
            float y=a.yawn,s=a.stretch,q=a.shake;
            float p=a.brace,h=a.contact,r=a.recover,side=a.swingSide();
            float drive=h-.4f*p-.21f*r;
            attenuate((1-a.waking)*(1-a.attack));
            close=Math.max(close,Math.max(a.blink,f.sleep));
            switch(f.dream) {
                case ROOST -> {
                    nod+=-26*y+15*h; tilt+=9*q; ears+=19*y-15*h; listen+=13*q;
                    jaw+=31*y+19*p+8*h; reach+=1.46f*drive;
                    shoulder+=42*s+24*p-32*h; sweep-=29*s+15*h;
                    wrist+=24*s-18*r; bank+=side*9*h; curl+=9*s+16*h;
                }
                case PLUMAGE -> {
                    nod+=-19*y+32*drive; look+=15*q+side*8*h; ears+=24*y-11*q;
                    jaw+=27*y+9*p; reach+=1.37f*drive; fan+=16*s+12*h;
                    shoulder+=39*s+23*p-16*h; sweep-=28*s+11*h;
                    wrist+=18*s+7*q-14*r; limbs+=29*h; curl+=21*r; trail-=12*drive;
                }
                case POLLEN -> {
                    nod+=-12*y-16*h; ears-=26*y+14*p; listen+=23*q;
                    trail+=23*s-38*drive; rudder+=7*q+side*9*drive;
                    fore-=22*s; hind+=18*s-29*h; shoulder+=12*s+9*p;
                    sweep-=24*s+13*h; wrist+=11*q; bank+=side*9*h;
                }
                case DRIFT -> {
                    nod+=-18*y+11*h; tilt+=6*q;
                    halo+=.46f*s+.17f*q; flare+=.44f*y+.78f*h;
                    limbs+=-38*s-58*drive; spread+=34*s+23*p-11*h; curl+=18*p-17*h;
                    shoulder+=31*s+22*p-24*h; wrist+=21*s-22*r; sweep-=14*s;
                }
                default -> { }
            }
        }

        void clear(){
            nod=look=tilt=jaw=close=ears=listen=reach=lift=rock=0;
            shoulder=bank=sweep=wrist=twist=glide=trail=rudder=fan=0;
            limbs=stride=spread=curl=fore=hind=halo=flare=0;
        }
    }

    private final Frame frame=new Frame();
    private final SplittableRandom random;
    private final float tempo;
    private final int seed;
    private final int[] cooldown=new int[REPERTOIRE.length];
    private int lastTick=-1, nextIdle, nextScan, used, previous=-1, lastChange;
    private boolean close, food, wet, hurt, onSurface;
    private int vertical;
    private float speed, rise, yawRate, oldSpeed, oldRise, oldTurn;
    private float glide, oldGlide;
    private Clip current, fading;

    FlierGestures(MobEntity mob){
        random=new SplittableRandom(mob.getUuid().getLeastSignificantBits());
        tempo=.91f+.18f*random.nextFloat();
        seed=random.nextInt(450);
    }

    private static final class Clip {
        final Cue cue;
        final int start, duration;
        final float side;
        int stopped=-1;
        Clip(Cue cue,int start,int duration,float side){
            this.cue=cue;
            this.start=start;
            this.duration=duration;
            this.side=side;
        }
        boolean finished(int tick){
            return tick>=start+duration || stopped>=0 && tick>=stopped+7;
        }
    }

    private Cue ambient(){
        int mask=(1<<AMBIENT)-1;
        if(used==mask)used=0;
        int pool=mask & ~used;
        if(Integer.bitCount(pool)>1 && previous>=0)pool&=~(1<<previous);
        int index=random.nextInt(Integer.bitCount(pool));
        while(index-->0)pool&=pool-1;
        previous=Integer.numberOfTrailingZeros(pool);
        used|=1<<previous;
        return REPERTOIRE[previous];
    }

    private void start(Cue cue,int tick,float side){
        if(cooldown[cue.ordinal()]>tick)return;
        if(current!=null){
            if(current.cue==cue)return;
            if(cue!=Cue.FLINCH && tick-current.start<8)return;
            current.stopped=tick;
            fading=current;
        }
        int length=switch(cue){
            case FLINCH -> 15;
            case LAUNCH, LAND -> 25;
            case CLIMB, DIVE -> 32;
            case DRY, FIDGET, RUFFLE -> 29;
            case DROWSY, REST -> 74;
            case GREET, OFFER -> 40;
            default -> random.nextInt(38,59);
        };
        current=new Clip(cue,tick,Math.round(length*tempo),side);
        nextIdle=tick+current.duration+random.nextInt(15,39);
        cooldown[cue.ordinal()]=tick+switch(cue){
            case FLINCH -> 13;
            case CLIMB, DIVE -> 62;
            case GREET, OFFER -> 94;
            default -> length;
        };
    }

    private void tick(MobEntity m,boolean surface){
        int tick=m.age;
        if(lastTick==tick)return;
        boolean first=lastTick<0 || tick-lastTick>25 || tick<lastTick;
        lastTick=tick;
        if(first){
            current=fading=null;
            onSurface=surface;
            wet=m.isWet();
            lastChange=tick;
            nextIdle=tick+random.nextInt(8,26);
            nextScan=tick+random.nextInt(6);
            vertical=0;
        }
        if(current!=null && current.finished(tick))current=null;
        if(fading!=null && fading.finished(tick))fading=null;
        if(first) speed=rise=yawRate=glide=0;
        oldSpeed=speed; oldRise=rise; oldTurn=yawRate; oldGlide=glide;
        var motion=m.getPos().subtract(m.getLerpedPos(0));
        speed=MathHelper.lerp(.2f,speed,MathHelper.clamp((float)motion.horizontalLength()*3,0,1));
        rise=MathHelper.lerp(.22f,rise,MathHelper.clamp((float)motion.y*4,-1,1));
        float turn=MathHelper.wrapDegrees(m.bodyYaw-m.prevBodyYaw);
        yawRate=MathHelper.lerp(.18f,yawRate,MathHelper.clamp(turn/6,-1,1));
        // Sustentação em descida rasa. A abelha mantém o batimento para pairar.
        float cruise=0;
        if(!surface && (m instanceof BatEntity || m instanceof ParrotEntity)) {
            cruise=MotionStyle.ease((speed-.37f)/.52f)*MotionStyle.ease((.13f-rise)/.39f)
                *(1-.63f*Math.abs(yawRate))*(m instanceof BatEntity?.56f:.91f);
        }
        glide+=(cruise-glide)*(cruise>glide?.16f:.34f);
        float side=random.nextBoolean()?1:-1;
        if(m.hurtTime>0 && !hurt)start(Cue.FLINCH,tick,side);
        hurt=m.hurtTime>0;
        if(surface!=onSurface && tick-lastChange>=6){
            onSurface=surface;
            lastChange=tick;
            start(surface?Cue.LAND:Cue.LAUNCH,tick,side);
        }
        if(!surface && Math.abs(rise)>.34f){
            int sign=rise>0?1:-1;
            if(vertical!=sign)start(sign>0?Cue.CLIMB:Cue.DIVE,tick,side);
            vertical=sign;
        }else if(surface || Math.abs(rise)<.14f)vertical=0;
        if(wet && !m.isWet())start(Cue.DRY,tick,side);
        wet=m.isWet();
        if(tick>=nextScan){
            nextScan=tick+7;
            var viewer=m.getWorld().getClosestPlayer(m,7);
            boolean near=viewer!=null && viewer!=m.getFirstPassenger() && !viewer.isInvisible()
                && m.squaredDistanceTo(viewer)<(close?39:26) && m.canSee(viewer);
            boolean gift=near && (CompanionOrders.recognizes(m,viewer.getMainHandStack())
                || CompanionOrders.recognizes(m,viewer.getOffHandStack()));
            if(near){
                double dx=viewer.getX()-m.getX(), dz=viewer.getZ()-m.getZ();
                double angle=m.bodyYaw*Math.PI/180;
                float toward=dx*Math.cos(angle)+dz*Math.sin(angle)>0?1:-1;
                if(gift && !food)start(Cue.OFFER,tick,toward);
                else if(!close)start(Cue.GREET,tick,toward);
            }
            close=near;food=gift;
        }
        if(current==null && tick>=nextIdle)start(ambient(),tick,side);
    }

    Frame pose(MobEntity m,float delta,boolean surface,float fold,float sun){
        tick(m,surface);
        frame.clear();
        float now=m.age+delta;
        float breath=MathHelper.sin((now+seed)*.105f*tempo);
        float airflow=(1-fold)*(1-sun);
        frame.lift=breath*(surface?.09f:.32f);
        frame.nod=breath*1.35f;
        frame.reach=breath*.085f;
        float speed=MathHelper.lerp(delta,oldSpeed,this.speed);
        float rise=MathHelper.lerp(delta,oldRise,this.rise);
        float yawRate=MathHelper.lerp(delta,oldTurn,this.yawRate);
        float coast=MathHelper.lerp(delta,oldGlide,glide)*airflow;
        float brake=Math.max(0,-rise)*airflow*(1-coast);
        frame.glide=coast;
        frame.sweep+=8*coast-6*brake;
        frame.twist+=6*brake;
        frame.bank=yawRate*airflow*6;
        frame.rudder=-yawRate*11;
        frame.trail=rise*6;
        frame.rock=-yawRate*airflow*4;
        if(m instanceof BeeEntity){
            frame.ears=3*breath;
            frame.listen=3*MathHelper.sin(now*.33f);
            frame.hind=8*speed-11*brake;
            frame.fore+=13*brake;
            frame.wrist+=5*rise*airflow;
        }else if(m instanceof BatEntity){
            frame.ears=4*breath+sun*12;
            frame.close=.44f*sun;
            frame.curl=fold*16+12*brake;
            frame.wrist-=7*coast;
            frame.ears+=6*brake;
        }else if(m instanceof ParrotEntity){
            frame.fan=3*speed+14*brake+4*coast;
            frame.limbs+=18*brake;
            frame.trail+=10*brake;
            frame.ears=breath*3;
        }else{
            frame.halo=.14f*breath-.32f*rise*airflow;
            frame.spread+=12*brake;
            frame.curl+=7*speed;
            frame.limbs=6*MathHelper.sin((now+seed)*.08f);
            frame.trail+=speed*19;
        }
        if(fading!=null)blend(fading,m,now);
        if(current!=null)blend(current,m,now);
        frame.glide=Math.min(1,frame.glide);
        return frame;
    }

    private void blend(Clip clip,MobEntity m,float now){
        float u=MathHelper.clamp((now-clip.start)/clip.duration,0,1);
        float weight=AnimalRoutine.smooth(u/.23f)*AnimalRoutine.smooth((1-u)/.31f);
        if(clip.stopped>=0)weight*=1-AnimalRoutine.smooth((now-clip.stopped)/7);
        if(onSurface && clip.cue.ordinal()<AMBIENT)
            weight*=1-AnimalRoutine.smooth(speed/.22f);
        if(weight<=0)return;
        float sign=clip.side;
        if(m instanceof BatEntity)bat(clip.cue,u,weight,sign);
        else if(m instanceof ParrotEntity)hawk(clip.cue,u,weight,sign);
        else if(m instanceof BeeEntity)bee(clip.cue,u,weight,sign);
        else allay(clip.cue,u,weight,sign);
    }

    private static float wave(float u,float cycles){
        return MathHelper.sin(u*cycles*6.2831853f);
    }
    private static float pulse(float u,float center,float radius){
        return AnimalRoutine.smooth(1-Math.abs(u-center)/radius);
    }


    private void bat(Cue cue,float u,float w,float side){
        Frame f=frame;
        float s=w*side, swing=wave(u,1), trill=wave(u,3);
        switch(cue){
            case LISTEN -> { // Localiza um ruído com uma orelha de cada vez.
                f.listen+=24*s*swing; f.tilt+=12*s; f.look+=16*s*wave(u,.78f);
            }
            case SURVEY -> {
                f.nod-=19*w; f.look+=32*s*swing; f.ears-=11*w;
            }
            case GROOM -> { // Esfrega o focinho na gola.
                f.look+=32*s; f.nod+=w*(24+5*trill); f.close+=.77f*w; f.tilt-=11*s;
            }
            case STRETCH -> {
                f.shoulder+=17*w; f.wrist+=20*w; f.reach+=.72f*w; f.curl-=16*w;
            }
            case PLAY -> { // Pequena sequência de chamados.
                f.jaw+=w*(7+19*pulse(u,.3f,.14f)+15*pulse(u,.58f,.12f));
                f.nod-=9*w; f.listen+=s*trill*9;
            }
            case RUFFLE -> {
                f.rock+=5*s*trill; f.ears+=w*(12+7*trill); f.wrist+=10*w*wave(u-.06f,3);
            }
            case DROWSY -> {
                f.jaw+=27*w*pulse(u,.45f,.38f); f.nod+=w*(7-22*pulse(u,.41f,.32f));
                f.close+=.97f*w; f.ears+=19*w;
            }
            case DISPLAY -> { // Abre a membrana de um lado, depois a outra.
                f.shoulder+=12*w; f.bank+=14*s*swing; f.twist+=9*w; f.ears-=9*w;
            }
            case BALANCE -> {
                f.stride+=19*s*swing; f.spread+=13*w; f.rudder-=21*s*swing; f.curl+=13*w;
            }
            case FIDGET -> {
                f.listen+=25*s*wave(u,2.4f); f.ears+=11*w; f.nod+=5*w*trill;
            }
            case INSPECT -> {
                f.reach+=w*(.54f+.21f*trill); f.nod+=6*w*trill; f.tilt+=9*s; f.ears-=10*w;
            }
            case REST -> {
                f.ears+=23*w; f.close+=.93f*w; f.nod+=17*w; f.sweep+=6*w; f.curl+=17*w;
            }
            case GREET -> {
                f.ears-=15*w; f.look+=18*s; f.tilt+=17*s; f.jaw+=8*w*pulse(u,.49f,.18f);
            }
            case OFFER -> {
                f.reach+=.84f*w; f.look+=12*s; f.jaw+=w*(13+9*trill); f.ears-=14*w;
            }
            case DRY -> {
                f.look+=16*s*wave(u,4); f.bank+=12*s*wave(u-.05f,4);
                f.rudder+=20*s*wave(u-.08f,4); f.close+=w;
            }
            case FLINCH -> {
                f.reach-=.72f*w; f.ears+=29*w; f.jaw+=17*w; f.close+=w; f.shoulder+=14*w;
            }
            case LAUNCH -> {
                f.limbs-=25*w; f.curl-=20*w; f.nod-=14*w;
                f.shoulder+=22*w*swing; f.wrist+=19*w*wave(u-.12f,1);
            }
            case LAND -> {
                f.limbs+=18*w; f.spread+=10*w; f.curl+=w*(23-49*swing);
                f.shoulder+=17*w; f.ears+=14*w;
            }
            case CLIMB -> {
                f.sweep-=7*w; f.trail-=14*w; f.shoulder+=12*w*wave(u,2); f.nod-=8*w;
            }
            case DIVE -> {
                f.sweep+=24*w; f.glide+=.84f*w; f.ears+=24*w; f.curl+=32*w; f.reach+=.44f*w;
            }
        }
    }

    private void hawk(Cue cue,float u,float w,float side){
        Frame f=frame;
        float s=w*side, swing=wave(u,1), bob=wave(u,2);
        switch(cue){
            case LISTEN -> {
                f.ears+=27*w; f.tilt+=22*s; f.nod-=7*w;
            }
            case SURVEY -> { // Busca abaixo da linha de voo.
                f.look+=34*s*swing; f.nod+=22*w; f.fan+=4*w;
            }
            case GROOM -> {
                f.look+=46*s; f.tilt+=24*s; f.nod+=w*(14+6*bob); f.jaw+=w*(6+5*bob); f.bank+=7*s;
            }
            case STRETCH -> {
                f.bank+=16*s; f.stride-=24*s; f.curl-=17*w; f.twist+=12*w; f.tilt-=10*s;
            }
            case PLAY -> {
                f.nod+=13*w*wave(u,3); f.rock+=6*s*bob; f.ears+=w*(14-9*bob); f.rudder+=10*s*bob;
            }
            case RUFFLE -> {
                f.ears+=w*(17+10*wave(u,4)); f.wrist+=11*w*wave(u-.06f,3); f.fan+=5*w; f.close+=.5f*w;
            }
            case DROWSY -> {
                f.nod+=17*w; f.look-=28*s; f.ears-=11*w; f.close+=w; f.reach-=.46f*w;
            }
            case DISPLAY -> {
                f.fan+=10*w; f.trail+=15*w; f.ears+=29*w; f.shoulder+=17*w; f.jaw+=12*w;
            }
            case BALANCE -> {
                f.rudder+=27*s*swing; f.bank-=8*s*swing; f.spread+=11*w; f.tilt+=9*s*swing;
            }
            case FIDGET -> { // Flexiona as garras, uma de cada vez.
                f.stride+=23*s*bob; f.curl+=w*(11+20*wave(u-.07f,2)); f.nod+=14*w;
            }
            case INSPECT -> {
                f.reach+=w*(.34f+.59f*pulse(u,.52f,.17f)); f.nod+=w*(9+24*pulse(u,.48f,.18f)); f.ears-=10*w;
            }
            case REST -> {
                f.limbs+=12*w; f.ears-=14*w; f.nod+=9*w; f.close+=.74f*w; f.trail-=7*w;
            }
            case GREET -> {
                f.look+=16*s; f.nod+=w*(5+11*bob); f.ears+=23*w; f.fan+=5*w;
            }
            case OFFER -> {
                f.look+=12*s; f.jaw+=w*(13+10*wave(u,3)); f.nod+=8*w*bob; f.reach+=.62f*w;
            }
            case DRY -> {
                f.shoulder+=15*w; f.wrist+=14*w*wave(u,4); f.rudder+=18*s*wave(u,4);
                f.trail+=12*w; f.close+=w;
            }
            case FLINCH -> {
                f.ears+=32*w; f.close+=w; f.reach-=.54f*w; f.fan+=8*w; f.bank-=12*s;
            }
            case LAUNCH -> {
                f.fan+=8*w; f.trail-=16*w; f.limbs-=27*w; f.shoulder+=26*w*swing; f.wrist+=18*w*bob;
            }
            case LAND -> {
                f.curl-=29*w; f.limbs-=34*w; f.trail-=23*w; f.fan+=11*w; f.shoulder+=24*w;
            }
            case CLIMB -> {
                f.nod-=11*w; f.ears-=14*w; f.sweep-=8*w; f.wrist+=17*w*wave(u,2); f.fan+=6*w;
            }
            case DIVE -> {
                f.glide+=w; f.sweep+=31*w; f.wrist-=14*w; f.ears-=17*w; f.limbs+=16*w; f.reach+=.51f*w;
            }
        }
    }


    private void bee(Cue cue,float u,float w,float side){
        Frame f=frame;
        float s=w*side, swing=wave(u,1), wiggle=wave(u,3);
        switch(cue){
            case LISTEN -> { // Antenas em busca de cheiro.
                f.ears-=18*w; f.listen+=18*s*wave(u,2); f.tilt+=9*s;
            }
            case SURVEY -> {
                f.nod+=21*w; f.look+=28*s*swing; f.fore-=16*w; f.ears+=13*w;
            }
            case GROOM -> {
                f.fore-=53*w; f.stride+=13*s*wiggle; f.nod+=15*w; f.ears+=w*(16+9*wiggle);
            }
            case STRETCH -> {
                f.fore-=31*w; f.hind+=24*w; f.spread+=9*w; f.trail+=12*w; f.shoulder+=9*w;
            }
            case PLAY -> { // Dança do oito.
                f.rock+=7*s*swing; f.rudder+=23*s*wave(u,2); f.trail+=9*w*wiggle; f.bank-=8*s*swing;
            }
            case RUFFLE -> {
                f.shoulder+=13*w; f.wrist+=17*w*wiggle; f.twist+=9*w; f.ears-=12*w;
            }
            case DROWSY -> {
                f.ears+=29*w; f.tilt+=11*s; f.nod+=14*w; f.hind-=11*w; f.trail-=10*w;
            }
            case DISPLAY -> {
                f.trail+=24*w; f.hind-=20*w; f.spread+=16*w; f.rudder+=14*s*swing; f.listen+=12*s;
            }
            case BALANCE -> { // Acomoda a carga das patas traseiras.
                f.hind+=w*(5+19*wave(u,2)); f.stride+=14*s*swing; f.trail+=9*w; f.bank-=8*s*swing;
            }
            case FIDGET -> {
                f.jaw+=w*(13+11*wave(u,4)); f.reach+=.26f*w; f.listen+=11*s*wiggle;
            }
            case INSPECT -> {
                f.nod+=26*w; f.reach+=.55f*w; f.fore-=22*w; f.ears+=w*(22+9*wave(u,2)); f.trail+=10*w;
            }
            case REST -> {
                f.ears+=11*w; f.limbs+=15*w; f.trail-=13*w; f.sweep+=13*w; f.jaw+=5*w;
            }
            case GREET -> {
                f.look+=22*s; f.fore-=20*w; f.listen+=19*s; f.tilt+=11*s*wave(u,.75f);
            }
            case OFFER -> {
                f.fore-=36*w; f.reach+=.81f*w; f.ears+=w*(17+11*wiggle);
                f.jaw+=w*(8+7*wiggle); f.look+=12*s;
            }
            case DRY -> {
                f.rock+=6*s*wave(u,4); f.stride+=16*s*wiggle; f.ears+=15*w*wave(u,4);
                f.rudder+=23*s*wave(u-.05f,4);
            }
            case FLINCH -> {
                f.spread+=19*w; f.ears-=22*w; f.trail-=27*w; f.rudder+=15*s; f.reach-=.42f*w;
            }
            case LAUNCH -> {
                f.limbs-=26*w; f.shoulder+=18*w; f.wrist+=13*w*swing; f.nod-=13*w; f.trail-=13*w;
            }
            case LAND -> {
                f.fore-=32*w; f.hind-=14*w; f.spread+=12*w; f.trail+=11*w; f.nod+=16*w;
            }
            case CLIMB -> {
                f.nod-=17*w; f.trail-=21*w; f.shoulder+=9*w; f.hind+=12*w; f.listen+=14*s;
            }
            case DIVE -> {
                f.ears-=14*w; f.trail+=16*w; f.limbs+=14*w; f.sweep+=22*w; f.twist-=12*w;
            }
        }
    }

    private void allay(Cue cue,float u,float w,float side){
        Frame f=frame;
        float s=w*side, swing=wave(u,1), chime=wave(u,2);
        switch(cue){
            case LISTEN -> {
                f.tilt+=12*s; f.look+=14*s; f.stride-=26*s; f.curl+=21*w;
            }
            case SURVEY -> {
                f.look+=25*s*swing; f.nod+=11*w; f.halo+=.4f*w; f.rudder-=9*s*swing;
            }
            case GROOM -> { // Alisa as mangas.
                f.limbs-=31*w; f.spread-=17*w; f.stride+=11*s*chime; f.curl-=18*w; f.nod+=13*w;
            }
            case STRETCH -> {
                f.spread+=55*w; f.shoulder+=14*w; f.wrist+=16*w; f.nod-=9*w; f.flare+=.6f*w;
            }
            case PLAY -> { // Conduz as duas asas como um maestro.
                f.limbs-=36*w; f.stride+=25*s*chime; f.bank+=11*s*chime; f.curl+=25*w*swing;
            }
            case RUFFLE -> {
                f.wrist+=16*w*chime; f.twist+=13*w; f.trail+=8*w*wave(u-.08f,2); f.spread+=15*w;
            }
            case DROWSY -> {
                f.close+=.94f*w; f.nod+=13*w; f.spread-=12*w; f.limbs-=18*w; f.shoulder-=8*w;
            }
            case DISPLAY -> {
                f.halo+=.73f*w; f.nod-=9*w; f.spread+=32*w; f.limbs-=38*w; f.flare+=w; f.wrist+=11*w;
            }
            case BALANCE -> {
                f.rock+=6*s*swing; f.spread+=24*w; f.bank-=13*s*swing; f.rudder+=14*s*swing;
            }
            case FIDGET -> {
                f.limbs-=26*w; f.curl+=29*w*chime; f.stride+=17*s*swing; f.flare+=.48f*w;
            }
            case INSPECT -> {
                f.nod+=17*w; f.tilt+=10*s; f.limbs-=40*w; f.curl-=24*w; f.stride+=16*s;
            }
            case REST -> { // Mãos junto ao peito e breve meditação.
                f.limbs-=32*w; f.spread-=25*w; f.curl-=37*w; f.close+=w; f.halo+=.38f*w;
            }
            case GREET -> {
                f.nod+=19*w*pulse(u,.45f,.38f); f.close+=.83f*w; f.limbs-=23*w; f.spread-=15*w;
            }
            case OFFER -> {
                f.limbs-=61*w; f.curl-=26*w; f.spread-=13*w; f.look+=9*s; f.flare+=w;
            }
            case DRY -> {
                f.shoulder+=22*w; f.wrist+=19*w*chime; f.stride+=16*s*swing; f.trail+=12*w; f.spread+=17*w;
            }
            case FLINCH -> {
                f.limbs-=59*w; f.spread-=18*w; f.close+=w; f.sweep-=15*w; f.nod+=11*w;
            }
            case LAUNCH -> {
                f.shoulder+=24*w*swing; f.wrist+=14*w*wave(u-.1f,1); f.spread+=28*w; f.trail+=18*w; f.flare+=w;
            }
            case LAND -> {
                f.limbs-=18*w; f.spread+=22*w; f.sweep-=13*w; f.shoulder+=16*w; f.trail-=12*w*swing;
            }
            case CLIMB -> {
                f.spread+=27*w; f.limbs+=23*w; f.nod-=10*w; f.trail+=23*w; f.wrist+=14*w*chime;
            }
            case DIVE -> {
                f.glide+=w; f.sweep+=28*w; f.limbs+=34*w; f.trail+=26*w; f.close+=.36f*w;
            }
        }
    }
}
