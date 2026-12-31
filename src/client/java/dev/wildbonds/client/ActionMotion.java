package dev.wildbonds.client;

import dev.wildbonds.persistence.CompanionOrders;
import dev.wildbonds.network.ImpactFx;
import dev.wildbonds.persistence.Family;
import dev.wildbonds.persistence.Mutation;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.MathHelper;

/** Dois relógios por criatura. Uma mudança de câmera não repete o bocejo nem o ataque. */
final class ActionMotion {
    private int morning=-100,cut=-100,hit=-100;
    private long seen=-1;
    private boolean asleep,shooting;
    private int previous=-100;
    private float tempo=1,hand=1;
    float waking,yawn,stretch,shake,blink,brace,contact,recover,attack;
    int hitTick() { return hit; }
    float swingSide() { return hand; }

    ImpactFx.Kind kind;

    void strike(MobEntity m) { strike(m,null); }

    void strike(MobEntity m,ImpactFx.Kind event) {
        // A confirmação de dano e o efeito podem chegar no mesmo tick.
        if(event!=null && m.age-hit<=2 && kind==null)kind=event;
        if (m.age-hit<9 || m.isBaby() || Family.young(m) || !m.isAlive()
                || Mutation.of(m)==Mutation.FERRABRAS) return;
        kind=event;
        previous=hit;
        hit=m.age;
        if (hit-previous>=15) hand=-hand;
        cancel(m.age);
    }

    private void cancel(int age) {
        if (cut<morning) cut=age;
    }

    boolean fighting(MobEntity m) {
        if (m instanceof net.minecraft.entity.mob.GhastEntity ghast) {
            if (shooting && !ghast.isShooting()) strike(m);
            shooting=ghast.isShooting();
        }
        long stamp=CompanionOrders.lastStrike(m);
        if (stamp>=0 && stamp!=seen) {
            seen=stamp;
            if (Math.abs(m.getWorld().getTime()-stamp)<=6) strike(m);
        }
        return shooting || m.age-hit<18;
    }

    void tick(MobEntity m,boolean down,float doze,boolean combat,float seed) {
        boolean urgent=combat || m.hurtTime>0 || m.isOnFire() || m.hasPassengers() || m.hasVehicle()
            || !m.isAlive() || Family.hold(m);
        if (down && doze>.66f) asleep=true;
        if (!down && asleep) {
            asleep=false;
            if (!urgent) {
                morning=m.age;
                tempo=.9f+.19f*seed;
            }
        }
        if (urgent || down) cancel(m.age);
    }

    private static float attackAge(float elapsed,float length,float tempo) {
        float t=elapsed/length;
        return t<=4?t:4+(t-4)*(.64f+.36f*tempo);
    }

    private static float window(float t,float start,float top,float end,float out) {
        return AnimalRoutine.smooth((t-start)/(top-start))*AnimalRoutine.smooth((out-t)/(out-end));
    }

    void sample(MobEntity m,CompanionMotion.Frame f,float delta) {
        float now=m.age+delta;
        float length=switch(f.dream) {
            case HEAVY, KNEEL, SHELL -> 1.18f;
            case POLLEN, WEB, PLUMAGE -> .84f;
            default -> 1;
        };
        float t=(now-morning)/(tempo*length);
        float fade=cut<morning?1:1-AnimalRoutine.smooth((now-cut)/4);
        float quiet=1-MathHelper.clamp(f.walk*1.9f+f.ride,0,1);
        // Quando já começou a andar, solta as patas e termina o gesto com a cabeça.
        waking=window(t,0,5,36,46)*fade;
        yawn=window(t,1,12,16,26)*fade*(.62f+.38f*quiet);
        stretch=window(t,5,19,24,36)*fade*quiet;
        shake=window(t,24,29,34,43)*MathHelper.sin((t-24)*.96f)*fade;
        blink=(.77f*window(t,4,11,16,23)+.85f*window(t,28,30,31,34))*fade;

        // Guarde a velocidade do contato e varie principalmente o retorno pela massa.
        float age=attackAge(now-hit,length,f.style.tempo);
        brace=window(age,0,1.1f,1.25f,3.2f);
        contact=window(age,.8f,3.15f,3.6f,8.3f);
        recover=window(age,3.7f,6.4f,7.1f,12.8f);
        attack=window(age,0,1,7,13);
        if (now-previous<16) {
            // Um novo golpe pode começar durante o retorno do anterior.
            float old=attackAge(now-previous,length,f.style.tempo),fadeOut=1-AnimalRoutine.smooth(age/2);
            recover+=window(old,3.7f,6.4f,7.1f,12.8f)*fadeOut;
            contact+=window(old,.8f,3.15f,3.6f,8.3f)*fadeOut;
            attack=Math.max(attack,window(old,0,1,7,13)*fadeOut);
        }
        contact=Math.min(1,contact);
        recover=Math.min(1,recover);
        if (!m.isAlive() || Family.hold(m)) brace=contact=recover=attack=0;
        f.blink=Math.max(blink,f.blink*(1-attack));
        float spare=(1-waking)*(1-attack);
        f.look*=spare;
        f.sniff*=spare;
        f.ear=f.ear*spare+.49f*shake;
        f.swish=f.swish*spare+.23f*stretch;
        f.signature*=spare;
        f.echo*=spare;
        f.wave*=spare;
    }
}
