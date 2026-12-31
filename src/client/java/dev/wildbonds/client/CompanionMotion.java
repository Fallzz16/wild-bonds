package dev.wildbonds.client;

import dev.wildbonds.persistence.CompanionOrders;
import dev.wildbonds.persistence.Family;
import dev.wildbonds.persistence.Powers;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.util.math.MathHelper;

/** Uma linha do tempo por criatura. O número de renderizações de um quadro não altera a simulação. */
final class CompanionMotion {
    private static final WeakHashMap<MobEntity,CompanionMotion> TRACKS=new WeakHashMap<>();
    private final float seed;
    private final Spring hips=new Spring(),chest=new Spring(),doze=new Spring(),stride=new Spring(),
        focus=new Spring(),turn=new Spring(),floating=new Spring(),impact=new Spring(),rider=new Spring();
    private final Spring surge=new Spring(), rise=new Spring(), bank=new Spring(),
        shock=new Spring(), character=new Spring(), warning=new Spring(), wakeHead=new Spring();
    private float lastPace,grade,cross;
    private int waterTicks;
    private boolean hurt,resting;
    private final Frame frame=new Frame();
    private int lastSeen;
    private boolean grounded;
    private final Spring vertical=new Spring(), travel=new Spring(), surface=new Spring(), attention=new Spring();
    private float swimPhase,priorSwim;
    private int invited=-200;
    private final Spring court=new Spring(), bow=new Spring(), incline=new Spring(), tailBeat=new Spring();
    private int pairStage,pairSince;
    private float partnerSide=1;

    private void courtship(MobEntity m,int stage) {
        if(stage==0 && pairStage==0 && court.current<.001f && bow.current<.001f) return;
        if(stage!=pairStage){pairStage=stage;pairSince=m.age;}
        int age=m.age-pairSince;
        court.advance(stage==0?0:1,.52f);
        boolean heavy=m instanceof AbstractHorseEntity || m.getWidth()>1.25;
        // A orelha reage primeiro. O peso passa ao peito e a cauda responde depois.
        float nod=0,tilt=0,trail=0;
        if(stage==CompanionOrders.INVITED){
            int t=age%52;
            nod=.45f*pulse(t,2,13)-.26f*pulse(t,15,14);
            tilt=.85f*pulse(t,6,23);
            trail=pulse(t,5,23);
        }else if(stage==CompanionOrders.APPROACH){
            nod=-.34f*pulse(age,0,10);
            tilt=-.44f*pulse(age,0,13);
            trail=.52f*pulse(age,0,19);
        }else if(stage==CompanionOrders.LEAD || stage==CompanionOrders.ANSWER){
            boolean reply=stage==CompanionOrders.ANSWER;
            partnerSide=reply?-1:1;
            int t=age-(reply?12:0);
            float listen=pulse(age,reply?0:14,17);
            float meet=pulse(age,29,20);
            float prep=pulse(t,0,6),salute=pulse(t,3,14),echo=pulse(t,11,9);
            nod=-.32f*prep+salute-.18f*listen+.69f*meet;
            tilt=partnerSide*(.94f*listen-.43f*pulse(t,2,16)+.51f*meet);
            trail=pulse(t,7,20)+.84f*pulse(age,31,18);
            // A janela de resposta é comum. Cada anatomia tem a sua frase de movimento.
            if(m instanceof AbstractHorseEntity){
                nod=-.38f*prep+.85f*pulse(t,4,18)+.58f*meet;
                tilt*=.48f;
                trail+=.56f*pulse(age,19,12);
            }else if(m instanceof FrogEntity || m instanceof RabbitEntity){
                nod=.71f*pulse(t,1,8)+.58f*echo-.31f*listen+.48f*meet;
                tilt=.67f*partnerSide*(prep-echo+listen);
            }else if(m instanceof SpiderEntity){
                nod=.77f*salute+.52f*echo+.66f*meet;
                tilt=.54f*partnerSide*(listen-echo);
            }else if(m instanceof BeeEntity||m instanceof BatEntity||m instanceof ParrotEntity){
                nod=.58f*salute-.41f*echo+.45f*meet;
                tilt=partnerSide*(salute-.82f*echo+.69f*listen);
            }else if(m instanceof ChickenEntity){
                nod=.83f*pulse(t,2,7)+.65f*echo+.52f*pulse(age,34,10);
                tilt*=1.13f;
            }else if(m instanceof DolphinEntity||m instanceof TurtleEntity){
                nod=.81f*pulse(t,1,20)-.22f*listen+.52f*meet;
                trail+=.7f*pulse(t,2,16);
            }else if(m instanceof PigEntity||m instanceof HoglinEntity||m instanceof SnifferEntity){
                nod=.66f*pulse(t,1,10)+.48f*echo+.53f*meet;
                tilt=.45f*partnerSide*(salute-echo+listen);
            }else if(m instanceof IronGolemEntity || m instanceof net.minecraft.entity.mob.RavagerEntity
                    || m instanceof PolarBearEntity || m instanceof PandaEntity){
                nod=.81f*pulse(t,1,22)+.6f*meet;
                tilt*=.52f;
            }else if(m instanceof CatEntity || m instanceof OcelotEntity || m instanceof FoxEntity || m instanceof WolfEntity){
                tilt+=.39f*partnerSide*(echo-prep);
                trail+=.48f*pulse(t,1,13);
            }else if(m instanceof GoatEntity||m instanceof SheepEntity||m instanceof CowEntity){
                nod=.78f*pulse(t,2,17)-.23f*listen+.57f*meet;
                tilt*=.62f;
            }else if(m instanceof ArmadilloEntity || m instanceof StriderEntity){
                nod=.63f*salute+.37f*echo+.45f*meet;
                tilt*=.79f;
            }
        }else if(stage==CompanionOrders.SETTLED){
            int watch=age-(partnerSide>0?0:6);
            nod=-.51f*pulse(age,0,11)+.36f*pulse(age,9,18)+.44f*pulse(watch,34,21)+.26f*pulse(watch,60,13);
            tilt=partnerSide*(-.49f*pulse(age,2,16)+.63f*pulse(watch,39,28));
            trail=.87f*pulse(age,0,24)+.55f*pulse(watch,46,23);
        }
        bow.advance(nod,heavy?.62f:.84f);
        incline.advance(tilt,.64f);
        tailBeat.advance(trail*(float)Math.sin((age-3)*(heavy?.37:.59)),.53f);
    }

    private static float pulse(int age,int start,int duration){
        float u=(age-start)/(float)duration;
        return MotionStyle.ease(u/.38f)*MotionStyle.ease((1-u)/.62f);
    }

    private void pairPose(Frame f,float t) {
        float engaged=court.at(t);
        f.courtBow=f.courtTilt=f.courtTrail=0;
        if(engaged<.002f) return;
        float nod=bow.at(t)*(1-f.ride)*(1-f.sleep);
        float tilt=incline.at(t);
        f.courtBow=nod;
        f.courtTilt=tilt;
        f.courtTrail=tailBeat.at(t);
        f.look=f.look*(1-engaged)+.22f*tilt;
        f.sniff=f.sniff*(1-engaged)+.58f*Math.max(0,nod);
        f.ear+=.72f*tilt+.44f*nod;
        f.swish+=f.courtTrail;
        f.blink=Math.max(f.blink,MotionStyle.ease((nod-.67f)/.19f));
        f.accent.roll+=.18f*tilt;
        f.accent.pitch+=.22f*nod;
        f.accent.stretch+=.84f*nod;
    }
    private boolean watching,offered;
    private float inviteSide;
    // A cena juvenil e as mutações não usam os gestos de corpo inteiro dos adultos.
    private void notice(MobEntity m,boolean available) {
        if(!available) {
            watching=offered=false;
            return;
        }
        if((m.age+m.getId())%8!=0)return;
        var player=net.minecraft.client.MinecraftClient.getInstance().player;
        if(player==null || m.squaredDistanceTo(player)>(watching?36:22) || player.isInvisible()) {
            watching=offered=false;
            return;
        }
        double x=player.getX()-m.getX(),z=player.getZ()-m.getZ();
        double yaw=Math.toRadians(m.bodyYaw);
        boolean seen=z*Math.cos(yaw)-x*Math.sin(yaw)>0 && m.canSee(player);
        boolean food=seen && (CompanionOrders.recognizes(m,player.getMainHandStack())
            || CompanionOrders.recognizes(m,player.getOffHandStack()));
        if(seen && (!watching || food && !offered) && m.age-invited>56) {
            invited=m.age;
            inviteSide=x*Math.cos(yaw)+z*Math.sin(yaw)>0?-1:1;
        }
        watching=seen;
        offered=food;
    }
    private double falling;
    private float phase,previousPhase;

    static void register() {
        ClientTickEvents.END_WORLD_TICK.register(world -> {
            var entries=TRACKS.entrySet().iterator();
            while (entries.hasNext()) {
                var entry=entries.next();
                var m=entry.getKey();
                var track=entry.getValue();
                if (m==null || m.isRemoved() || m.getWorld()!=world || m.age-track.lastSeen>240
                        || track.frame.wild!=(CompanionOrders.posture(m)==CompanionOrders.NONE)
                        || track.frame.style.young!=(m.isBaby() || Family.young(m))
                        || track.frame.style.natural!=Family.natural(m)
                        || !java.util.Objects.equals(track.frame.style.form,Powers.form(m))
                        || track.frame.wild && m.age-track.lastSeen>10) { entries.remove();continue; }
                else if (track.frame.wild) {
                    track.grounded=m.isOnGround();
                    track.terrain(m,0,m.isTouchingWater());
                } else track.tick(m);
                if(track.frame.family!=null)
                    track.frame.family.tick(m,track.frame,m.age-track.lastSeen<=4);
            }
        });
    }

    private CompanionMotion(MobEntity m) {
        frame.dream=SleepStyle.forMob(m);
        frame.wild=CompanionOrders.posture(m)==CompanionOrders.NONE;
        frame.style=AnatomyResolver.resolve(m);
        if(GroupStyle.of(frame.style.form)!=null||ChickenMotion.matches(frame.style.form)||FrogLeap.matches(frame.style.form)||BatFlight.matches(frame.style.form)||BeeFlight.matches(frame.style.form)||ParrotFlight.matches(frame.style.form))frame.family=new FamilyMotion(m,frame.style);
        if (GroundGait.supports(m)) frame.gait=new GroundGait(m,frame);
        if (frame.family==null && !frame.style.young && !frame.wild) frame.routine=AnimalRoutine.create(m);
        seed=Math.floorMod(m.getUuid().hashCode(),10007)*.0001f;
        phase=previousPhase=swimPhase=priorSwim=seed*6.28f;
        grounded=m.isOnGround();
        // Ao entrar no campo de visão, uma criatura que já dormia permanece deitada.
        int mood=CompanionOrders.posture(m);
        if (CompanionOrders.restSupport(m) && !m.hasPassengers() && !busy(m)
                && (mood==CompanionOrders.SETTLE || mood==CompanionOrders.REST)) {
            hips.snap(1);
            if (mood==CompanionOrders.REST) {
                chest.snap(1);
                doze.snap(1);
            }
        }
        focus.snap(mood==CompanionOrders.ALERT || m.hasPassengers() ? 0:1);
        rider.snap(m.hasPassengers()?1:0);
        floating.snap(m.isTouchingWater()?1:0);
        surface.snap(m.isTouchingWater() && !m.isSubmergedInWater()?1:0);
        lastSeen=m.age;
    }

    // Solução analítica de uma mola com amortecimento crítico. Uma interrupção conserva a velocidade.
    private static final class Spring {
        float last,current,speed,priorSpeed;
        void snap(float value) { last=current=value; speed=priorSpeed=0; }
        void advance(float target,float rate) {
            last=current;
            priorSpeed=speed;
            float diff=current-target, drift=speed+rate*diff, decay=(float)Math.exp(-rate);
            current=target+(diff+drift)*decay;
            speed=(speed-rate*drift)*decay;
        }
        float at(float t) {
            float u=1-t;
            return (1+2*t)*u*u*last+t*u*u*priorSpeed+(3-2*t)*t*t*current-t*t*u*speed;
        }
    }

    private static boolean busy(MobEntity m) {
        return m instanceof PandaEntity p && !p.isIdle()
            || m instanceof PolarBearEntity b && b.isWarning()
            || m instanceof SnifferEntity s && s.isDiggingOrSearching()
            || m instanceof TurtleEntity turtle && turtle.isDiggingSand()
            || m instanceof IronGolemEntity golem && (golem.getAttackTicksLeft()>0 || golem.getLookingAtVillagerTicks()>0)
            || m instanceof RavagerEntity ravager && (ravager.getAttackTick()>0 || ravager.getRoarTick()>0 || ravager.getStunTick()>0)
            || m instanceof AbstractHorseEntity h && (h.isAngry() || h.isEatingGrass())
            || m instanceof CamelEntity camel && camel.isChangingPose()
            || m instanceof SheepEntity sheep && sheep.getNeckAngle(1)>.05f;
    }

    // Quatro amostras perto das extremidades, apenas em movimento e com terreno carregado.
    private static double ground(MobEntity m,double x,double z) {
        var world=m.getWorld();
        var pos=net.minecraft.util.math.BlockPos.ofFloored(x,m.getY()+.99,z);
        if (!world.isChunkLoaded(pos)) return m.getY();
        for (int k=0;k<3;k++,pos=pos.down()) {
            var shape=world.getBlockState(pos).getCollisionShape(world,pos);
            if (shape.isEmpty()) continue;
            double top=shape.getEndingCoord(net.minecraft.util.math.Direction.Axis.Y,z-pos.getZ(),x-pos.getX());
            if (Double.isFinite(top)) return pos.getY()+top;
        }
        return m.getY();
    }
    private void terrain(MobEntity m,float pace,boolean wet) {
        var eye=net.minecraft.client.MinecraftClient.getInstance().player;
        boolean anchored=frame.gait!=null && frame.gait.terrain(m);
        if (eye==null || wet || m.isInLava() || !m.isOnGround() || eye.squaredDistanceTo(m)>48*48 || m.age-lastSeen>3
                || m instanceof SpiderEntity || m instanceof DolphinEntity) {
            grade=cross=0;
        } else if (anchored) {
            grade=frame.gait.slope;
            cross=frame.gait.bank;
        } else if ((m.age+m.getId())%3==0) {
            double angle=Math.toRadians(m.bodyYaw), reach=m.getWidth()*.53+.18;
            double x=-Math.sin(angle)*reach,z=Math.cos(angle)*reach;
            grade=(float)Math.clamp((ground(m,m.getX()+x,m.getZ()+z)-ground(m,m.getX()-x,m.getZ()-z))/(2*reach),-.65,.65);
            cross=(float)Math.clamp((ground(m,m.getX()+z,m.getZ()-x)-ground(m,m.getX()-z,m.getZ()+x))/(2*reach),-.6,.6);
        }
        rise.advance(grade,.53f);
        bank.advance(cross,.51f);
    }

    static void strike(MobEntity m,dev.wildbonds.network.ImpactFx.Kind kind) {
        if (CompanionOrders.posture(m)!=CompanionOrders.NONE)
            TRACKS.computeIfAbsent(m,CompanionMotion::new).frame.action.strike(m,kind);
    }

    private void tick(MobEntity m) {
        int mood=CompanionOrders.posture(m);
        boolean water=m.isTouchingWater();
        double dx=m.getX()-m.prevX,dz=m.getZ()-m.prevZ;
        float speed=(float)Math.sqrt(dx*dx+dz*dz);
        boolean moving=speed>.016f || m.limbAnimator.getSpeed()>.14f;
        boolean combat=frame.action.fighting(m);
        int stage=CompanionOrders.courtship(m);
        courtship(m,stage);
        boolean occupied=stage!=0 || combat || m.hasPassengers() || m.hurtTime>0 || m.handSwinging
            || m.isSleeping() || m.isDead() || m.hasVehicle() || dev.wildbonds.persistence.Family.hold(m) || busy(m);
        boolean visible=m.age-lastSeen<=4;
        if (frame.routine!=null) frame.routine.tick(m,occupied || !visible,moving,mood);
        float vy=(float)(m.getY()-m.prevY);
        boolean jump=speed>1.5f || Math.abs(vy)>1.5f;
        if(jump) { speed=vy=0; falling=0; }
        float travel3d=(float)Math.hypot(speed,vy);
        travel.advance(Math.min(1,travel3d*3.2f),.51f);
        vertical.advance(MathHelper.clamp(vy*4,-1,1),.46f);
        surface.advance(water && !m.isSubmergedInWater()?1:0,.39f);
        priorSwim=swimPhase;
        swimPhase+=(.135f+.27f*travel.current)*frame.style.swimTempo;
        if(swimPhase>6.2831855f) { swimPhase-=6.2831855f; priorSwim-=6.2831855f; }
        boolean inspect=visible && !occupied && !moving && mood==CompanionOrders.AWAKE
            && (m.isOnGround() || water || m.isInLava()) && !m.isOnFire();
        if(frame.style.young || frame.style.hybrid) {
            attention.advance(inspect?1:0,inspect?.31f:.88f);
            notice(m,inspect);
        }
        boolean engaged=mood==CompanionOrders.ALERT || occupied;
        boolean supported=CompanionOrders.restSupport(m);
        boolean still=!moving && !engaged && supported;
        boolean sit=still && (mood==CompanionOrders.SETTLE || mood==CompanionOrders.REST);
        boolean down=still && mood==CompanionOrders.REST;
        frame.action.tick(m,down,doze.current,combat,seed);
        if (resting && !sit) wakeHead.speed+=doze.current>.66f && !combat?.29f:.76f;
        resting=sit;
        wakeHead.advance(0,.42f);
        if (m.hurtTime>0 && !hurt) shock.speed+=.8f;
        hurt=m.hurtTime>0;
        shock.advance(0,.48f);
        waterTicks=water && m.hasPassengers() ? waterTicks+1 : 0;
        warning.advance(m instanceof PandaEntity && waterTicks>=120 && waterTicks<166 ? 1:0,.32f);
        character.advance(!occupied && !moving && !sit && mood==CompanionOrders.AWAKE ? 1:0,.28f);
        float wake=(engaged || !supported)?.85f:moving?.63f:.38f;
        // As ancas descem primeiro. Na volta, a cabeça e as patas da frente se antecipam.
        hips.advance(sit?1:0,sit?.214f:wake*.78f);
        chest.advance(down?hips.current:0,down?.164f:wake);
        doze.advance(down?chest.current:0,down?.122f:wake*1.4f);
        rider.advance(m.hasPassengers()?1:0,.58f);
        focus.advance(engaged?0:1,engaged?.74f:.23f);
        floating.advance(water?1:0,.37f);
        float pace=Math.min(1,speed*4.6f);
        terrain(m,pace,water);
        float accel=MathHelper.clamp((pace-lastPace)*4,-1,1);
        lastPace=pace;
        surge.advance(accel,.53f);
        stride.advance(m.isOnGround() || water?pace:0,.49f);
        turn.advance(MathHelper.clamp(MathHelper.wrapDegrees(m.bodyYaw-m.prevBodyYaw)/18f,-1,1),.45f);
        if (!jump && !m.isOnGround()) falling=Math.max(falling,m.prevY-m.getY());
        if (!grounded && m.isOnGround() && !water) impact.speed+=Math.min(.98f,(float)falling*1.5f);
        if (m.isOnGround() || water) falling=0;
        impact.advance(0,.44f*frame.style.tempo);
        grounded=m.isOnGround();
        previousPhase=phase;
        phase+=(.099f+.024f*seed+.051f*stride.current-.037f*doze.current)
            *frame.style.tempo;
        if (phase>6.2831855f) { phase-=6.2831855f; previousPhase-=6.2831855f; }
    }

    static final class Frame {
        float sit,down,sleep,ride,walk,lean,water,land,breath,drift,look,ear,sniff,swish,step,shift,quiet,side;
        float courtBow,courtTilt,courtTrail;
        float spiderDrop,mechDrop,mechBow,blink,flutter;
        AnimalRoutine routine;
        SleepStyle dream;
        GroundGait gait;
        FamilyMotion family;
        final ActionMotion action=new ActionMotion();
        float sigh,twitch,nuzzle,rock;
        float grade,bank,load,recoil,wake,warning,signature,echo,wave,press;
        float kneeBias,kneeWave,kneePhase;
        MotionStyle style;
        final MotionStyle.Accent accent=new MotionStyle.Accent();
        float vertical,travel,swim,surface;
        CompanionRig source;
        CompanionRig.Seat seat;
        boolean animated,wild;
        FrogClips.Pose detail(){
            return family==null||family.group==null?null:family.clips.pose;
        }
        void overlay(){
            var v=detail();
            if(v==null)return;
            float k=(1-.64f*ride)*(style.young?.84f:1);
            accent.pitch+=k*(.82f*v.nod+.18f*v.lean);
            accent.yaw+=k*.86f*v.look;
            accent.roll+=k*(.75f*v.cant-.19f*v.twist);
            accent.stretch+=k*.57f*v.advance;
            blink=Math.max(blink,v.blink);
            ear+=k*v.puff;
            swish+=k*v.trail;
            if(family.group.water()||water>.1f){
                lean+=k*(.68f*v.twist+.37f*v.look);
                vertical+=k*(.61f*v.lean+.29f*v.nod);
            }
        }
    }

    // Gestos com entrada e saída de velocidade zero e um breve intervalo de sustentação.
    private static float gesture(double t,float period,float span) {
        float u=(float)(t%period)/span;
        if (u>=1) return 0;
        float a=Math.min(1,Math.min(u,1-u)*3.6f);
        return a*a*(3-2*a);
    }
    static Frame read(MobEntity m,float delta) {
        if (m.isInvisible()) return null;
        boolean wild=CompanionOrders.posture(m)==CompanionOrders.NONE;
        if (wild && !GroundGait.supports(m)) {
            var player=net.minecraft.client.MinecraftClient.getInstance().player;
            if(player==null||player.squaredDistanceTo(m)>48*48||GroupStyle.of(Powers.form(m))==null)return null;
        }
        var a=TRACKS.computeIfAbsent(m,CompanionMotion::new);
        if(a.frame.gait==null && GroundGait.supports(m)) a.frame.gait=new GroundGait(m,a.frame);
        a.lastSeen=m.age;
        float t=MathHelper.clamp(delta,0,1);
        double clock=m.age+(double)t+a.seed*1700;
        Frame f=a.frame;
        if (f.wild) {
            if(f.family!=null){
                f.family.sample(t,f);
                if(f.family.group!=null){
                    f.accent.sample(f.style,0,1,0);
                    f.blink=f.lean=f.vertical=f.ear=f.swish=0;
                    f.swim=(float)(clock*.23);
                    f.water=m.isTouchingWater()?1:0;
                    f.breath=MathHelper.sin(m.age*.13f);
                    f.overlay();
                }
            }
            f.grade=a.rise.at(t);
            f.bank=a.bank.at(t);
            f.animated=false;
            return f;
        }
        f.sit=MathHelper.clamp(a.hips.at(t),0,1);
        f.down=MathHelper.clamp(a.chest.at(t),0,f.sit);
        f.sleep=MathHelper.clamp(a.doze.at(t),0,f.down);
        f.walk=a.stride.at(t);
        f.ride=a.rider.at(t);
        f.water=a.floating.at(t);
        f.land=Math.min(1.04f,a.impact.at(t));
        f.travel=a.travel.at(t);
        f.vertical=a.vertical.at(t);
        f.swim=MathHelper.lerp(t,a.priorSwim,a.swimPhase);
        f.surface=a.surface.at(t);
        f.lean=a.turn.at(t);
        float phase=MathHelper.lerp(t,a.previousPhase,a.phase);
        f.breath=(MathHelper.sin(phase)+.16f*MathHelper.sin(2*phase-.7f))*(1-.45f*f.walk);
        f.drift=MathHelper.sin(phase-1.03f);
        f.quiet=MathHelper.clamp(a.focus.at(t),0,1)*(1-f.walk)*(1-f.sleep);
        f.side=a.seed>.5f?1:-1;
        double cycle=clock/(.94+a.seed*.16);
        f.grade=a.rise.at(t);
        f.bank=a.bank.at(t);
        f.load=a.surge.at(t);
        f.recoil=a.shock.at(t);
        f.wake=a.wakeHead.at(t);
        f.warning=a.warning.at(t);
        float envelope=MathHelper.clamp(a.character.at(t),0,1);
        float period=(153+57*a.seed)/f.style.tempo;
        f.signature=gesture(cycle,period,51)*envelope;
        f.echo=gesture(cycle+period-12,period,54)*envelope;
        f.wave=(float)Math.sin((cycle%period)*.28)*f.signature;
        var beat=HarvestMotion.beat(m,t);
        f.press=beat==null ? 0 : beat.force();
        f.blink=Math.max(gesture(cycle,93,4.7f),gesture(cycle+22,257,5.1f));
        f.flutter=(float)Math.sin(cycle*.27)*.56f+.44f*f.drift;
        f.look=(gesture(cycle,166,44)-.82f*gesture(cycle+62,166,35))*f.side*f.quiet;
        f.ear=(gesture(cycle,97,7)-.64f*gesture(cycle+88,97,6))*(1-f.sleep);
        f.sniff=gesture(cycle+44,236,49)*f.quiet*(1-f.sit);
        f.swish=(float)Math.sin(cycle*.42)*gesture(cycle+31,119,26)*(1-f.sleep);
        float gait=m.limbAnimator.getPos(t);
        f.step=MathHelper.cos(gait*1.3324f)*f.walk;
        f.shift=MathHelper.sin(gait*.6662f)*f.walk;
        f.kneeBias=f.kneeWave=f.kneePhase=0;
        f.spiderDrop=0;
        if (m instanceof DolphinEntity) f.dream=dev.wildbonds.persistence.Mutation.walking(m)?SleepStyle.WEB:SleepStyle.TIDE;
        f.dream.sample(f,cycle,phase);
        f.action.sample(m,f,t);
        if(f.family!=null)f.family.sample(t,f);
        if (f.routine!=null) f.routine.sample(m,f,t);
        // A inspeção ocupa o intervalo entre dois gestos próprios da mutação.
        float span=(f.style.young?27:39)/f.style.tempo;
        float interval=f.style.young?period*.53f:period;
        float u=(float)((cycle+interval*.44)%interval)/span;
        float free=a.attention.at(t)*(1-f.sit)*(1-f.action.waking)*(1-f.action.attack)
            *(1-Math.max(f.signature,f.echo))*(1-f.ride)*(1-Math.abs(f.press));
        f.accent.sample(f.style,u,f.side,f.style.young || f.style.hybrid?free:0);
        float response=(m.age+t-a.invited)/span;
        if(response>=0 && response<1 && free>0) {
            float reach=MotionStyle.ease(response/.23f)*MotionStyle.ease((1-response)/.37f)*free;
            f.accent.yaw+=.14f*a.inviteSide*reach;
            f.accent.pitch-=(f.style.young?.15f:.084f)*reach;
            f.accent.roll+=a.inviteSide*.09f*reach;
            f.accent.stretch+=.26f*reach;
        }
        a.pairPose(f,t);
        f.animated=false;
        f.overlay();
        return f;
    }

    static float tilt(MobEntity m,float delta,float yaw,boolean lateral) {
        if (!GroundGait.supports(m) || m.hasVehicle()) return 0;
        var track=TRACKS.computeIfAbsent(m,CompanionMotion::new);
        track.lastSeen=m.age;
        float angle=(yaw-MathHelper.lerpAngleDegrees(delta,m.prevBodyYaw,m.bodyYaw))*MathHelper.RADIANS_PER_DEGREE;
        float front=track.rise.at(delta),side=track.bank.at(delta);
        float grade=lateral?side*MathHelper.cos(angle)+front*MathHelper.sin(angle):
            front*MathHelper.cos(angle)-side*MathHelper.sin(angle);
        // Ignore pequenas oscilações entre apoios e amorteça a passagem
        // de uma inclinação para outra, inclusive ao entrar na água.
        float blend=AnimalRoutine.smooth((Math.abs(grade)-.035f)/.14f);
        return .53f*(float)Math.tanh(grade/.53f)*blend;
    }

    static Frame current(MobEntity m) {
        var f=rendered(m);
        return f!=null && (!f.wild||f.detail()!=null)?f:null;
    }

    static Frame rendered(MobEntity m) {
        var a=TRACKS.get(m);
        return a!=null && a.lastSeen==m.age && a.frame.animated ? a.frame:null;
    }
}
