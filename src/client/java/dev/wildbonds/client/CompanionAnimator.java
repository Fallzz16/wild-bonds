package dev.wildbonds.client;

import dev.wildbonds.client.CompanionMotion.Frame;
import dev.wildbonds.client.HarvestMotion.Pose;
import dev.wildbonds.persistence.Mutation;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

/** Movimento aditivo sobre a pose nativa. Y cresce para baixo, o focinho aponta para -Z. */
public final class CompanionAnimator {
    private final MobEntity m;
    private final MatrixStack s;
    private final CompanionRig rig;
    private final Frame f;
    private final Pose pose;
    private final Mutation form;

    private CompanionAnimator(MobEntity m,EntityModel<?> model,Frame frame,Pose pose,MatrixStack matrices) {
        this.m=m;
        s=matrices;
        f=frame;
        rig=CompanionRig.of(model);
        this.pose=pose;
        form=Mutation.of(m);
        frame.animated=true;
        frame.source=rig;
    }

    public static Pose apply(MobEntity m,EntityModel<?> model,MatrixStack s,float delta,org.joml.Matrix4f origin) {
        Pose pose=HarvestMotion.apply(m,model,delta);
        Frame frame=CompanionMotion.read(m,delta);
        if (frame==null) return pose;
        if(!m.hasPassengers()&&!m.hasVehicle()&&m.getTarget()==null){
            long mark=dev.wildbonds.persistence.Farmstead.gesture(m);
            float time=mark<0?99:m.getWorld().getTime()-mark/4+delta;
            if(time>=0&&time<=36){
                int kind=(int)(mark%4);
                float t=time/36,weight=MathHelper.sin(t*MathHelper.PI);
                weight*=weight;
                float turn=kind==0?.13f*MathHelper.sin(t*7):kind==1?0:.11f*MathHelper.sin(t*11);
                float nod=kind==0?-.14f:kind==1?.28f+.095f*MathHelper.sin(t*22):.18f*MathHelper.sin(t*9);
                s.translate(0,.72,0);
                s.multiply(RotationAxis.POSITIVE_Z.rotation(weight*turn*.4f));
                s.multiply(RotationAxis.POSITIVE_X.rotation(weight*nod*.25f));
                s.translate(0,-.72,0);
                if(pose==null)pose=Pose.acquire();
                var reaction=new CompanionAnimator(m,model,frame,pose,s);
                reaction.angle(reaction.rig.head,nod*weight,turn*weight,kind==0?.2f*weight:0);
                reaction.angle(reaction.rig.tail,0,weight*.46f*MathHelper.sin(15*t),0);
            }
        }
        if(frame.gait!=null)frame.gait.begin(m,origin,s,delta);
        if (pose==null) pose=Pose.acquire();
        var animator=new CompanionAnimator(m,model,frame,pose,s);
        // A malha da família resolve tronco, gestos e apoios juntos em HeritagePose.
        if(frame.family!=null&&frame.family.group==null)return pose;
        var detail=frame.detail();
        if(detail!=null&&dev.wildbonds.persistence.Lineages.expanded(frame.style.form)==null
                && !(m instanceof SpiderEntity)&&!(m instanceof DolphinEntity)){
            float k=(1-.9f*frame.ride)*(1-.64f*frame.sit);
            animator.torso(k*(.54f*detail.lower+.41f*detail.squeeze),.43f*k*detail.lean,.48f*k*detail.twist);
            animator.angle(animator.rig.tail,.38f*detail.trail,.28f*detail.twist,0);
        }
        if(m instanceof SnifferEntity || m instanceof CamelEntity) animator.anchorLegs();
        if(frame.wild) {
            if(m.isOnGround() && !m.isTouchingWater() && !m.isInLava())
                animator.torso(0,-.145f*frame.grade,-.125f*frame.bank);
            return pose;
        }
        if (frame.sleep>.001f && !(m instanceof SpiderEntity) && !Mutation.walking(m)) {
            float breath=frame.sleep*frame.breath;
            s.scale(1+.011f*breath,1,1+.006f*breath);
        }
        if (m.isBaby()) {
            // O modelo juvenil vanilla usa escalas diferentes no crânio e no corpo.
            animator.look(.25f,.08f);
            if(m instanceof BeeEntity) animator.air();
            if(m instanceof TurtleEntity) animator.paddle();
            animator.torso(0,-.10f*frame.grade,-.105f*frame.bank);
            s.translate(0,1.5,0);
            s.scale(1,1-.13f*frame.down+.016f*frame.sleep*frame.breath,1);
            s.translate(0,-1.5,0);
        } else animator.animate();
        if(frame.style.young && !frame.style.hybrid && !m.hasVehicle()) {
            var a=frame.accent;
            animator.change(animator.rig.head!=null?animator.rig.head:animator.rig.body,
                a.pitch,a.yaw,a.roll,0,-a.stretch);
            animator.angle(animator.rig.earL,-a.roll,0,a.yaw);
            animator.angle(animator.rig.earR,a.roll,0,-a.yaw);
        }
        frame.dream.settle(frame,frame.source,pose);
        if (frame.routine!=null) frame.routine.draw(frame,pose,s);
        var action=frame.action;
        if (action.waking>0) {
            new AnimalGesture(frame,pose,s,0,frame.side,m.isBaby()?.51f:1).wakeUp();
        }
        if (action.attack>0 && frame.detail()==null) {
            new AnimalGesture(frame,pose,s,0,action.swingSide(),1).strike();
        }
        if (m instanceof TameableEntity pet) {
            if (frame.seat==null) frame.seat=new CompanionRig.Seat(frame.source);
            frame.seat.blend(pet,delta,frame.source,pose);
        }
        return pose;
    }

    public static Pose layer(LivingEntity animal,EntityModel<?> layer) {
        if (!(animal instanceof MobEntity m)) return null;
        Frame frame=CompanionMotion.current(m);
        return frame==null?null:CompanionRig.of(layer).follow(frame.source);
    }

    private void anchorLegs() {
        // Esses modelos também movem o pivô ao andar. Conserve o movimento
        // do tronco e deixe só uma trajetória conduzir as raízes das pernas.
        float mix=f.gait==null?0:f.gait.influence();
        if(mix<=0) return;
        for(var leg:rig.legs) {
            if(leg==null) continue;
            var rest=leg.getDefaultTransform();
            pose.save(leg);
            leg.pivotX=MathHelper.lerp(mix,leg.pivotX,rest.pivotX);
            leg.pivotY=MathHelper.lerp(mix,leg.pivotY,rest.pivotY);
            leg.pivotZ=MathHelper.lerp(mix,leg.pivotZ,rest.pivotZ);
        }
    }

    private void change(ModelPart p,float pitch,float yaw,float roll,float dy,float dz) {
        if (p!=null) pose.move(p,pitch,yaw,roll,dy,dz);
    }
    private void angle(ModelPart p,float pitch,float yaw,float roll) {
        change(p,pitch,yaw,roll,0,0);
    }
    private void animate() {
        if (m instanceof SpiderEntity) { spider(); return; }
        if (m instanceof DolphinEntity) { dolphin(); return; }
        if (m instanceof TurtleEntity) { turtle(); return; }
        if (m instanceof TameableEntity pet) {
            pet(pet);
            if(pet instanceof ParrotEntity && !pet.isInSittingPose())air();
            return;
        }
        if (m instanceof CamelEntity camel && camel.isSitting()) {
            look(.29f,.13f);
            change(rig.body,.012f*f.breath,0,0,-.16f*f.breath,0);
            return;
        }
        if (f.dream==SleepStyle.DRIFT || f.dream==SleepStyle.POLLEN || f.dream==SleepStyle.PLUMAGE || f.dream==SleepStyle.ROOST) {
            look(.15f,.12f);
            air();
            if (f.dream==SleepStyle.DRIFT) torso(-.49f*f.sleep*f.breath,.034f*f.sigh,f.rock);
            return;
        }
        if (m instanceof IronGolemEntity || m instanceof StriderEntity || m instanceof ZombieEntity) {
            biped();
            return;
        }
        if (rig.legs[0]!=null && rig.legs[2]!=null) quadruped();
        else look(.25f,.1f);
    }

    private void look(float tuck,float noseDown) {
        if (rig.head==null) return;
        // Um olhar lateral precede a cabeça baixa. No repouso profundo, a mira nativa perde peso.
        float relaxed=f.down*.37f+.56f*f.sleep;
        float pitch=(.032f*f.drift+.046f*f.step-.036f*Math.abs(f.look))*(1-f.ride)
            +f.sleep*tuck+f.sniff*noseDown;
        pitch+=-.19f*f.wake-.14f*f.recoil+.035f*f.load;
        float yaw=.285f*f.look-.092f*f.lean+.27f*f.side*f.sleep;
        float roll=f.look*.105f+.028f*f.shift+.12f*f.side*f.sleep;
        float dip=f.courtBow;
        pitch+=dip*(m instanceof AbstractHorseEntity?.23f:m instanceof TurtleEntity?.13f:.21f);
        roll+=.17f*f.courtTilt;
        float rest=m instanceof AbstractHorseEntity && !(m instanceof CamelEntity) ? .524f
            :m instanceof HoglinEntity?.873f:0;
        pitch+=relaxed*(rest-rig.head.pitch);
        yaw-=relaxed*rig.head.yaw;
        change(rig.head,pitch,yaw,roll,.13f*f.breath*(1-f.ride)+.39f*dip,-.32f*f.sniff-.68f*dip);
        angle(rig.earL,-.21f*f.ear,0,-.28f*f.ear-.18f*f.sleep);
        angle(rig.earR,.11f*f.ear,0,.14f*f.ear+.18f*f.sleep);
    }

    private void torso(float drop,float pitch,float roll) {
        // O mesmo espaço do corpo inclui a sela, as placas, a lã e as demais camadas visuais.
        s.translate(0,(12+drop)/16,0);
        if (pitch!=0) s.multiply(RotationAxis.POSITIVE_X.rotation(pitch));
        if (roll!=0) s.multiply(RotationAxis.POSITIVE_Z.rotation(roll));
        s.translate(0,-12f/16,0);
    }

    private record Build(float depth,float angle,float chin,float sniff) {}
    private static final Build CATTLE=new Build(10.2f,.505f,.49f,.49f),
        FLEECE=new Build(9.2f,.48f,.44f,.43f),
        GOAT=new Build(5.6f,.32f,.19f,.25f),
        PIG=new Build(5.1f,.34f,.22f,.29f),
        BOAR=new Build(7.15f,.32f,.035f,.13f),
        BEAR=new Build(5.14f,.244f,.25f,.29f),
        PANDA=new Build(6.03f,.285f,.14f,.33f),
        HORSE=new Build(9.34f,.382f,.71f,.61f),
        LLAMA=new Build(9.4f,.32f,.59f,.42f),
        CAMEL=new Build(15.7f,.49f,.48f,.44f),
        SNIFFER=new Build(3.64f,.104f,.058f,.125f),
        EREMITA=new Build(11.1f,.32f,.29f,.32f),
        RAVAGER=new Build(11.4f,.35f,.29f,.25f);

    private Build build() {
        if (m instanceof SheepEntity) return FLEECE;
        if (m instanceof GoatEntity) return GOAT;
        if (m instanceof PigEntity) return PIG;
        if (m instanceof HoglinEntity) return BOAR;
        if (m instanceof PolarBearEntity) return BEAR;
        if (m instanceof PandaEntity) return PANDA;
        if (m instanceof CamelEntity) return CAMEL;
        if (m instanceof LlamaEntity) return LLAMA;
        if (m instanceof AbstractHorseEntity) return HORSE;
        if (m instanceof SnifferEntity) return form==Mutation.EREMITA?EREMITA:SNIFFER;
        if (m instanceof RavagerEntity) return RAVAGER;
        return CATTLE;
    }

    private void quadruped() {
        var shape=build();
        float upright=f.sit-f.down;
        float weight=shape==RAVAGER || shape==EREMITA || shape==SNIFFER?1.35f:1;
        float loose=(1-.94f*f.ride);
        float drop=shape.depth*(.52f*f.sit+.48f*f.down)
            +weight*(1.36f*f.land+.46f*f.step-.29f*f.breath)*loose;
        float lean=-shape.angle*upright+loose*(.011f*f.breath+.017f*f.step+.044f*f.land);
        float mass=weight>1 || shape==PANDA || shape==BEAR || shape==CAMEL ? 1:.56f;
        float transfer=mass*(.112f*f.load+.08f*f.land-.09f*f.recoil+.065f*f.press);
        lean+=transfer-.17f*f.grade-.065f*f.warning;
        drop+=mass*(.63f*Math.abs(f.load)+.64f*f.land+.72f*f.press+.39f*f.recoil);
        float roll=-.14f*f.bank+.032f*f.warning*f.flutter+loose*(.032f*f.shift-.054f*f.lean+.031f*f.look+f.rock);
        // Inclui o arco do alongamento antes de resolver os apoios no chão.
        float stretch=f.action.stretch;
        float bow=switch(f.dream) {
            case CURL -> .123f;
            case MANE -> .076f;
            case SNOUT -> .063f;
            case RUMINANT -> .054f;
            default -> .035f;
        };
        lean+=bow*stretch+.056f*f.courtBow;
        drop+=.54f*f.courtBow;
        roll+=.027f*f.courtTilt;
        drop+=.39f*stretch;
        torso(drop,lean,roll);
        for (int i=0;i<rig.legs.length;i++) {
            ModelPart leg=rig.legs[i];
            if (leg==null) continue;
            boolean rear=i<2, middle=i>=4;
            float fold=middle?(f.sit+f.down)*.5f:rear?f.sit:f.down;
            float side=i%2==0?-1:1;
            float length=Math.max(1,24-leg.pivotY-(m instanceof SnifferEntity?5:0));
            float thick=shape==HORSE?2:shape==BEAR||shape==PANDA?3:shape==RAVAGER?5:
                shape==SNIFFER || shape==EREMITA?4:shape==CAMEL?2.5f:2;
            float span=shape==EREMITA?17:length;
            float bend=(float)Math.acos(MathHelper.clamp(1-shape.depth/span,0,1));
            bend=Math.min(1.47f,bend+Math.min(.26f,thick/span));
            float sign=rear?-1:1;
            if (shape==RAVAGER || shape==BEAR || shape==PANDA || shape==SNIFFER || shape==EREMITA)
                sign=rear?1:-1;
            if (middle) sign=1;
            float arc=sign*bend*fold;
            if (f.dream==SleepStyle.CURL && !rear && side==f.side) arc-=.12f*f.sleep+.048f*f.nuzzle;
            if (f.dream==SleepStyle.MANE && rear) arc+=side*f.side*.093f*f.sleep;
            // Compensa o percurso vertical do casco ao dobrar a perna e inclinar o tronco.
            float d=drop-(leg.pivotZ* MathHelper.sin(lean))+(leg.pivotY-12)*(MathHelper.cos(lean)-1)
                +leg.pivotX*MathHelper.sin(roll);
            float support=length*(1-MathHelper.cos(arc))-thick*Math.abs(MathHelper.sin(arc));
            float lift=Math.max(0,MathHelper.sin(leg.pitch*2))*.44f*f.walk*(1-f.sit);
            // Compense o movimento do tronco nas patas de apoio e levante a ponta ao subir.
            lift+=Math.max(0,(rear?-1:1)*f.grade)*Math.max(0,MathHelper.sin(leg.pitch*2))*2;
            // O resolvedor já move o pé e mantém a anca junto ao corpo.
            float nativeWeight=f.gait==null?1:1-f.gait.influence();
            float dy=(support-(d+lift)*nativeWeight)/MathHelper.cos(lean);
            change(leg,arc-lean-leg.pitch*fold,-side*sign*.19f*fold,-roll,dy,transfer*(rear?-.9f:1.4f));
        }

        look(shape.chin,shape.sniff);
        angle(rig.head,-lean*.57f,0,-roll*.65f);
        if (shape==RAVAGER) {
            change(rig.neck,.046f*f.drift+.067f*f.sniff,0,0,1.35f*f.sleep,-1.54f*f.sniff);
        } else if (shape==SNIFFER || shape==EREMITA) {
            change(rig.nose,-.15f*f.sniff+.048f*f.drift,0,0,-.34f*f.breath,0);
            angle(rig.beak,.081f*f.sniff+.028f*f.breath,0,0);
        } else if (shape==HORSE || shape==CAMEL) {
            float wave=f.swish*.49f+.16f*f.shift+.08f*f.drift;
            angle(rig.tail,.15f*Math.abs(f.swish)-.24f*f.down,wave,.22f*f.sleep*f.side);
        }
    }

    private void biped() {
        boolean heavy=m instanceof IronGolemEntity;
        boolean mech=form==Mutation.FERRABRAS;
        boolean strider=m instanceof StriderEntity;
        // Um joelho recua antes do outro. O mecha apoia os punhos e baixa a cabeça.
        float crouch=.65f*f.sit+.35f*f.down;
        float lift=1-.93f*f.ride;
        float drop=(mech?6.2f:heavy?5.1f:strider?9.3f:7.8f)*crouch
            +(.46f*f.step-.28f*f.breath+1.58f*f.land)*lift;
        float bow=(heavy?.095f:.078f)*f.down+.024f*f.sigh-(heavy?0:.12f*f.grade);
        if (heavy) {
            bow+=.14f*f.load+.112f*f.land+.18f*f.press-.12f*f.recoil-.15f*f.grade;
            drop+=.82f*Math.abs(f.load)+1.18f*f.press+.86f*f.land;
        }
        bow+=(heavy?.078f:.045f)*f.courtBow;
        drop+=(heavy?.68f:.36f)*f.courtBow;
        torso(drop,bow,(.034f*f.shift-.043f*f.lean)*lift-.1f*f.bank+.032f*f.courtTilt);
        look(heavy?.18f:.32f,.1f);
        for (int i=0;i<2;i++) {
            float side=i==0?-1:1;
            boolean lead=side==f.side;
            float turn=heavy?(lead?-.86f:.84f)*crouch:-1.39f*crouch;
            var leg=rig.legs[i];
            if (leg!=null) {
                if (mech) {
                    angle(leg,turn/.9f-leg.pitch*crouch,0,0);
                    f.mechDrop=drop;
                    f.mechBow=bow;
                } else {
                    float length=24-leg.pivotY;
                    float height=length*(1-MathHelper.cos(turn))-(heavy?3:2)*Math.abs(MathHelper.sin(turn));
                    float nativeWeight=f.gait==null?1:1-f.gait.influence();
                    change(leg,turn-bow-leg.pitch*crouch,side*.15f*crouch,0,height-drop*nativeWeight,0);
                }
            }
            ModelPart arm=i==0?rig.rightArm:rig.leftArm;
            if (arm!=null) {
                float rest=heavy?(lead?-.81f:-.51f):-.67f;
                angle(arm,(heavy?-.117f*f.load+.14f*f.recoil:0)+(rest-arm.pitch)*crouch+side*.029f*f.drift*lift,
                    -side*.12f*f.down,-side*.027f*f.breath*lift);
            }
        }
        if (strider) angle(rig.body,.092f*f.sleep,.18f*f.look,.07f*f.drift);
    }

    private void spider() {
        if (!(m instanceof SpiderEntity spider) || !WallGait.enabled(spider)) return;
        float sink=.87f*f.sit+1.22f*f.down+.24f*f.nuzzle+.84f*f.courtBow;
        // A solução de contato subtrai exatamente o deslocamento visual do corpo.
        f.spiderDrop=sink+(1-f.ride)*(.25f*f.step-.23f*f.breath+.82f*f.land);
        s.translate(0,f.spiderDrop/16,0);
        look(.087f,.14f);
        change(rig.tail,.057f*f.drift,0,.034f*f.shift,-.32f*f.breath,0);
    }

    private void air() {
        if(m.hasVehicle() || m instanceof BatEntity bat && bat.isRoosting())return;
        float free=(1-f.sleep)*(1-f.action.attack)*(1-f.action.waking);
        float turn=f.lean*free, climb=f.vertical*free, speed=f.travel*free;
        if(rig.tentacles!=null) {
            for(int i=0;i<rig.tentacles.length;i++) {
                float lag=MathHelper.sin(f.swim-i/3*.67f-i%3*.21f);
                angle(rig.tentacles[i],.19f*speed+.063f*lag*speed,0,.22f*turn-.06f*climb*(i%3-1));
            }
            return;
        }
        float bank=turn*(m instanceof PhantomEntity?.24f:m instanceof BeeEntity?.08f:.15f);
        if(!m.isOnGround())torso(.36f*f.courtBow,.097f*f.courtBow,.13f*f.courtTilt);
        float sweep=m instanceof BeeEntity?.055f:.126f;
        angle(rig.wingL,-.08f*climb,sweep*speed,bank-.09f*climb);
        angle(rig.wingR,-.08f*climb,-sweep*speed,bank+.09f*climb);
        angle(rig.tail,.14f*climb,-.23f*turn,bank);
        angle(rig.tailTip,.05f*climb,-.10f*turn,bank*.54f);
        if(m instanceof AllayEntity) {
            angle(rig.leftArm,.19f*speed,0,.083f*turn);
            angle(rig.rightArm,.19f*speed,0,.083f*turn);
        }
    }

    private void dolphin() {
        // Cauda e nadadeiras seguem o peito com atraso, mesmo sem impulso.
        float open=f.water*(1-f.sleep)*(1-f.action.attack)*(1-f.action.waking);
        float swim=open*(1-.84f*f.ride);
        float dive=f.vertical*open;
        float crest=f.surface*open;
        float drive=open*f.travel;
        float stroke=MathHelper.sin(f.swim)*drive;
        float trail=MathHelper.sin(f.swim-.91f)*drive;
        float floatY=(.84f*f.breath+.32f*f.drift)*(1-f.walk)*swim+.54f*f.courtBow;
        torso(floatY+.84f*f.sigh*swim+1.1f*f.down*(1-f.water),.046f*f.drift*swim+.12f*f.courtBow,
            (-.21f*f.lean+.047f*f.breath+f.rock)*swim);
        look(.02f,.072f);
        angle(rig.tail,.13f*f.drift*swim+.15f*stroke+.09f*dive,-.16f*f.lean*open+.24f*f.courtTrail,0);
        angle(rig.tailTip,-.19f*f.breath*swim+.21f*trail-.08f*dive,0,0);
        angle(rig.head,-.085f*crest+.038f*stroke,0,0);
        float trim=.17f*dive-.11f*crest+.072f*trail;
        angle(rig.finL,.11f*drive,0,trim+.14f*f.lean*open);
        angle(rig.finR,.11f*drive,0,-trim+.14f*f.lean*open);
        angle(rig.finL,0,0,.18f*f.drift*swim);
        angle(rig.finR,0,0,-.18f*f.drift*swim);
    }

    private void paddle() {
        if(m instanceof TurtleEntity t && t.isDiggingSand())return;
        float free=f.water*(1-f.sleep)*(1-f.action.attack)*(1-f.action.waking);
        for(int i=0;i<4;i++) {
            float side=i%2==0?-1:1;
            float phase=f.swim-(i<2?1.27f:0);
            float reach=f.travel*(i<2?.11f:.22f)*free;
            // A fase desacelera durante o apoio na água e acelera na volta.
            float pull=MathHelper.sin(phase-.25f*MathHelper.sin(phase));
            angle(rig.legs[i],reach*pull+.12f*f.vertical*free,
                .16f*f.lean*free+side*reach*MathHelper.cos(phase),side*reach*pull);
        }
    }

    private void turtle() {
        paddle();
        float rest=.44f*f.sit+.56f*f.down;
        torso(.59f*rest+.4f*f.water*f.drift*(1-f.ride)-.14f*f.sleep*f.breath,0,-.08f*f.lean*f.water+f.rock);
        look(.05f,.083f);
        change(rig.head,0,0,0,-.34f*rest,3.94f*rest-.34f*f.breath);
        for (int i=0;i<4;i++) {
            var leg=rig.legs[i];
            if (leg==null) continue;
            float side=i%2==0?-1:1;
            change(leg,0,-side*(i<2?.4f:.82f)*rest,-side*.065f*f.water*f.drift,-.53f*rest,0);
            leg.pivotX-=side*rest*1.12f;
        }
    }

    private void pet(TameableEntity pet) {
        // Preserva o comando nativo de sentar, a postura de voo e o sono dos gatos.
        if (pet.isSleeping()) return;
        if (!pet.isInSittingPose()) torso(0,-.13f*f.grade,-.12f*f.bank);
        look(.27f,.24f);
        if (pet instanceof ParrotEntity) {
            angle(rig.head,.085f*f.drift,0,.21f*f.look);
            angle(rig.tail,.09f*f.breath,0,0);
            return;
        }
        float fold=pet.isInSittingPose()?f.down:0;
        float cat=pet instanceof CatEntity?1:0;
        change(rig.head,.21f*fold,0,0,fold*(3.55f-cat),1.43f*fold);
        change(rig.neck,.17f*fold+.105f*f.courtBow,0,.06f*f.courtTilt,fold*1.5f+.53f*f.courtBow,-.36f*f.courtBow);
        change(rig.body,.21f*fold,0,0,1.5f*fold-.14f*f.breath,0);
        angle(rig.tail,.045f*f.drift,.42f*f.swish,.16f*f.look);
        angle(rig.tailTip,.05f*f.drift,.53f*f.swish,0);
    }
}
