package dev.wildbonds.client;

import dev.wildbonds.persistence.CompanionOrders;
import dev.wildbonds.persistence.IronSpider;
import dev.wildbonds.persistence.Mutation;
import java.util.SplittableRandom;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.util.math.MathHelper;

/** Uma decisão por tick. Os quadros intermediários apenas amostram o gesto já escolhido. */
final class AnimalRoutine {
    private final AnimalRepertoire book;
    private final SplittableRandom random;
    private int active=-1,previous=-1,queued=-1,expires,seen;
    private int clock,length,wait,cancel=-1,scan,lock;
    private boolean near,treat,sprint,wet,resting;
    private float side,yaw,pitch,aimYaw,aimPitch;
    private final float tempo;

    static AnimalRoutine create(MobEntity m) {
        var book=AnimalRepertoire.of(m.getType());
        return book==null || IronSpider.is(m) || Mutation.of(m)!=null ? null:new AnimalRoutine(m,book);
    }

    private AnimalRoutine(MobEntity m,AnimalRepertoire book) {
        this.book=book;
        random=new SplittableRandom(m.getUuid().getLeastSignificantBits()^m.getUuid().getMostSignificantBits());
        tempo=book.duration*(.91f+.18f*random.nextFloat());
        wait=random.nextInt(5,28);
        scan=random.nextInt(6);
        wet=m.isWet();
    }

    private void cue(int slot) {
        if ((slot==previous && lock>0) || active==slot || queued==1) return;
        queued=slot;
        expires=32;
    }

    private void notice(MobEntity m) {
        // Consulta espaçada. Uma parede bloqueia a reação visual ao alimento.
        var player=m.getWorld().getClosestPlayer(m,7);
        if (player==null || player.isInvisible()) {
            near=treat=sprint=false;
            return;
        }
        double dx=player.getX()-m.getX(), dz=player.getZ()-m.getZ();
        double distance=Math.sqrt(dx*dx+dz*dz);
        float angle=MathHelper.wrapDegrees((float)Math.toDegrees(Math.atan2(-dx,dz))-m.bodyYaw);
        boolean visible=Math.abs(angle)<100 && distance<(near?6.4:5.4) && m.canSee(player);
        boolean food=visible && (CompanionOrders.recognizes(m,player.getMainHandStack())
            || CompanionOrders.recognizes(m,player.getOffHandStack()));
        boolean fast=visible && player.isSprinting() && distance<4;
        if (visible) {
            aimYaw=MathHelper.clamp(angle,-55,55);
            aimPitch=MathHelper.clamp((float)Math.toDegrees(Math.atan2(m.getEyeY()-player.getEyeY(),distance)),-30,24);
        }
        if (food && !treat) cue(1);
        else if (fast && !sprint) cue(2);
        else if (visible && !near) cue(0);
        near=visible;
        treat=food;
        sprint=fast;
    }

    // Sorteio sem reposição. O conjunto menor do sono não consome os gestos da vigília.
    private int choose(boolean rest) {
        if (queued>=0 && !rest) {
            int next=queued;
            queued=-1;
            return next;
        }
        int pool=rest?0xf00:0x0ff;
        if ((seen&pool)==pool) seen&=~pool;
        int options=pool&~seen;
        if (previous>=0) options&=~(1<<previous);
        if (options==0) options=pool&~seen;
        int pick=random.nextInt(Integer.bitCount(options));
        while (pick-->0) options&=options-1;
        return Integer.numberOfTrailingZeros(options);
    }

    void tick(MobEntity m,boolean busy,boolean moving,int mood) {
        boolean sea=m instanceof DolphinEntity || m instanceof TurtleEntity;
        boolean lava=m instanceof StriderEntity && m.isInLava();
        boolean afloat=sea && m.isTouchingWater() || lava;
        boolean stop=busy || mood==CompanionOrders.ALERT || m.isAttacking() || m.isOnFire() && !m.isFireImmune()
            || !afloat && (!m.isOnGround() || m.isTouchingWater() || moving)
            || m instanceof DolphinEntity && !afloat;
        boolean rest=mood==CompanionOrders.REST && !afloat;
        if (lock>0) lock--;
        if (expires>0 && --expires==0) queued=-1;
        if (active>=0) {
            boolean respond=queued>=0 && !rest && clock>=7;
            if (cancel<0 && (stop || respond || !afloat && rest!=resting)) cancel=clock;
            if (++clock>length || cancel>=0 && clock-cancel>=7) {
                active=-1;
                wait=resting?random.nextInt(66,150):random.nextInt(28,72);
            }
        }
        if (wet && !m.isWet()) cue(3);
        wet=m.isWet();
        if (stop) {
            queued=-1;
            near=treat=sprint=false;
            wait=Math.min(wait,14);
            return;
        }
        if (!rest && --scan<=0) {
            scan=6;
            notice(m);
        } else if (rest) {
            near=treat=sprint=false;
        }
        if (active>=0) return;
        if (wait>0 && (queued<0 || rest)) {
            wait--;
            return;
        }
        if (afloat) rest=random.nextInt(3)==0 && queued<0;
        active=choose(rest);
        resting=rest;
        seen|=1<<active;
        previous=active;
        lock=100;
        clock=0;
        cancel=-1;
        side=random.nextBoolean()?1:-1;
        boolean social=near && active<=2;
        yaw=social?aimYaw:0;
        pitch=social?aimPitch:0;
        length=Math.round(tempo*(rest?random.nextInt(48,70):random.nextInt(32,52)));
    }

    private float u,envelope;

    void sample(MobEntity m,CompanionMotion.Frame frame,float delta) {
        envelope=0;
        if (active<0) return;
        float time=Math.max(0,clock-1+delta);
        u=Math.min(1,time/length);
        float out=cancel<0?1:1-smooth((time-cancel)/6);
        envelope=smooth(u/.22f)*smooth((1-u)/.26f)*out*(1-frame.sleep)*(1-frame.action.waking)*(1-frame.action.attack);
        // Um gesto assume aos poucos os canais de olhar, orelhas e focinho.
        // Respiração, apoio e balanço do passo continuam por baixo dele.
        float spare=1-envelope;
        frame.look*=spare;
        frame.sniff*=spare;
        frame.ear*=spare;
        frame.swish*=spare;
    }

    float activity() { return envelope; }

    void draw(CompanionMotion.Frame frame,HarvestMotion.Pose pose,
              net.minecraft.client.util.math.MatrixStack matrices) {
        if (envelope<=0) return;
        var gesture=new AnimalGesture(frame,pose,matrices,u,side,book.amplitude*envelope);
        gesture.perform(book.clips[active],yaw,pitch);
    }

    static float smooth(float x) {
        x=MathHelper.clamp(x,0,1);
        return x*x*(3-2*x);
    }
}
