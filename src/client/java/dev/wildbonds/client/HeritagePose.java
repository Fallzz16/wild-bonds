package dev.wildbonds.client;

import dev.wildbonds.persistence.*;
import java.util.*;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.*;
import net.minecraft.util.math.*;

/** As malhas são imutáveis. Cada animal lê o relógio do jogo e a trilha de movimento que lhe pertence. */
final class HeritagePose {
    private static final Map<String,HeritageMesh> ADULTS=new HashMap<>(), CUBS=new HashMap<>();
    static HeritageMesh mesh(Lineages.Cross line,boolean young) {
        return (young?CUBS:ADULTS).computeIfAbsent(line.id(),k->new HeritageMesh(line,young));
    }
    private final HeritageMesh b;
    private final MatrixStack s;
    private final VertexConsumer v,faceBuffer;
    private final int light,overlay;
    private final CompanionMotion.Frame f;
    private final Gaze eyes;
    private final float t,step,pace,sleep,breath,wave,flap,rest;
    private final boolean tucked;
    private final FrogLeap leap;
    private final WingFlight flightPose;
    private final BeeFlight bee;
    private final ParrotFlight bird;
    private final ChickenMotion hen;
    private float roll;
    private final FrogClips.Pose gesture,detail;
    private float rise,advance,lean,follow;
    private float widthScale=1,heightScale=1,lengthScale=1;
    private CoatPreview coat=CoatPreview.ORIGINAL;
    private float growing=-1, padRise;
    private HeritagePose(HeritageMesh b,MatrixStack s,VertexConsumerProvider buffers,int light,int overlay,
                         CompanionMotion.Frame frame,Gaze eyes,float t,float step,float speed,boolean held,boolean sitting){
        this.b=b;this.s=s;this.t=t;this.light=light;this.overlay=overlay;this.f=frame;this.eyes=eyes;
        faceBuffer=buffers.getBuffer(b.layer);
        v=new HybridSurfaces(faceBuffer);
        this.step=step*b.stride; pace=MathHelper.clamp(speed,0,1);
        tucked=held;
        var family=held||f==null?null:f.family;
        leap=family==null?null:family.leap;
        bee=family==null?null:family.bee;
        bird=family==null?null:family.bird;
        hen=family==null?null:family.hen;
        flightPose=hen!=null?hen:bird!=null?bird:bee!=null?bee:family==null?null:family.bat;
        detail=family==null?null:f.detail();
        gesture=family==null||detail!=null?null:family.clips.pose;
        sleep=f==null?0:f.sleep;
        rest=held?1:Math.max(sitting?1:0,f==null?0:Math.max(f.down,f.sit));
        breath=sin(.135*t)*(1+.34f*sleep);
        wave=f==null||f.wild?t*.23f+step*.33f:f.swim;
        flap=t*(b.has("bee")?1.66f:b.has("bat")?.81f:.54f);
    }
    private static float sin(double f){return MathHelper.sin((float)f);}
    private void translate(double x,double y,double z){s.translate(x/16,y/16,z/16);}
    private void rot(double x,double y,double z){
        if(y!=0)s.multiply(RotationAxis.POSITIVE_Y.rotation((float)y));
        if(x!=0)s.multiply(RotationAxis.POSITIVE_X.rotation((float)x));
        if(z!=0)s.multiply(RotationAxis.POSITIVE_Z.rotation((float)z));
    }
    private void draw(String key){
        if(!b.parts.hasChild(key))return;
        boolean glow=b.has("glow_squid")&&key.equals("armEnd") || b.has("allay")&&key.equals("quills");
        int lit=glow?LightmapTextureManager.pack((int)(11+2*sin(wave)),LightmapTextureManager.getSkyLightCoordinates(light)):light;
        b.parts.getChild(key).render(s,v,lit,coat.overlay(key,overlay),coat.color(key));
    }

    static void adult(Lineages.Cross line,MobEntity m,MatrixStack s,VertexConsumerProvider buffers,
                      int light,int overlay,float delta,WallGait.Chain[] chains) {
        var mesh=mesh(line,false);
        var f=CompanionMotion.rendered(m);
        boolean sit=m instanceof TameableEntity pet && pet.isInSittingPose();
        float clock=m.age+delta+(m.getUuid().hashCode()&63);
        var pose=new HeritagePose(mesh,s,buffers,light,overlay,f,Gaze.read(m,delta,f,false),clock,
                m.limbAnimator.getPos(delta)*.72f,m.limbAnimator.getSpeed(delta),false,sit);
        pose.coat=CoatPreview.forEntity(m);
        float yaw=MathHelper.wrapDegrees(MathHelper.lerpAngleDegrees(delta,m.prevHeadYaw,m.headYaw)
                -MathHelper.lerpAngleDegrees(delta,m.prevBodyYaw,m.bodyYaw));
        boolean saddle=m instanceof AbstractHorseEntity h?h.isSaddled():
                m instanceof PigEntity pig?pig.isSaddled():GroundMounts.saddled(m);
        var gear=MountArmor.equipped(m);
        int armor=gear==null?MutationModels.horseArmor(m):switch(gear.material()){
            case "dawn" -> 0xffffa638; case "tide" -> 0xff42d1be; case "gold" -> 0xffffca49; case "diamond" -> 0xff55ffff; case "netherite" -> 0xff796473;
            default -> 0xffeeffff;
        };
        var scene=FirstSteps.of(m);
        if(scene!=null && scene.growing())pose.growing=scene.time(m,delta);
        s.push();
        s.translate(0,1.501,0);
        if(!mesh.web){
            float k=mesh.meshScale(m.getType().getHeight());
            if(mesh.swimmer)pose.padRise=Math.max(0,.745f*16/(k*m.getScale())-mesh.cushion());
            s.scale(k,k,k);
        }
        pose.paint(chains,saddle||GreatFlightForm.active(m),armor,MathHelper.clamp(yaw,-55,55)*.013f,
                MathHelper.clamp(m.getPitch(delta),-44,44)*.012f,m.isOnGround(),null);
        s.pop();
    }

    static void cub(Lineages.Cross line,MatrixStack s,VertexConsumerProvider buffers,int light,
                    CompanionMotion.Frame f,Gaze eyes,float t,float step,float speed,boolean held,NurseryModels nursery) {
        var b=mesh(line,true);
        s.push();
        s.scale(16,-16,16);
        var pose=new HeritagePose(b,s,buffers,light,OverlayTexture.DEFAULT_UV,f,eyes,t,step,speed,held,false);
        pose.coat=nursery.coat;
        s.scale(pose.coat.width,1,1);
        pose.paint(null,false,0,0,0,!b.air,nursery);
        s.pop();
    }

    private void paint(WallGait.Chain[] chains,boolean saddle,int armor,float yaw,float pitch,boolean ground,NurseryModels nursery){
        // A flag hopper também define a geometria e os UVs. Só coelhos usam o ciclo antigo.
        boolean rabbit=hen==null&&b.hopper&&!b.has("frog");
        float jump=rabbit?Math.max(0,sin(step*2))*pace:0;
        float wing=b.air&&!ground&&!tucked?1:b.feather&&pace>.32f?pace*.55f:.04f;
        float bounce=(b.water?.46f*sin(wave):b.air?.32f*sin(flap):.24f*pace*sin(2*step)-1.3f*jump);
        float drop=rest*(b.leg*.66f);
        if(b.web||b.water||b.swimmer)drop=rest*.82f;
        if(b.air&&!ground)drop+=.61f;
        if(detail!=null){
            float k=(b.young?.72f:1)*(1-.88f*f.ride)*(1-.56f*rest);
            float body=k*(b.web?.34f:1);
            heightScale=1-.088f*body*detail.squeeze;
            lengthScale=1+.034f*body*detail.advance;
            widthScale=1/(heightScale*lengthScale);
            advance=.49f*body*detail.advance;
            rise=-.69f*body*detail.lower;
            lean=.53f*body*detail.lean;
            roll=.59f*body*detail.twist;
            follow=k*detail.trail;
            bounce-=rise;
        }
        if(leap!=null){
            float scale=b.young?3.9f:b.heavy?6.65f:6.18f;
            float weight=(1-.65f*rest)*(1-.79f*f.ride);
            float accent=weight*(1-.47f*leap.lift);
            float shape=leap.squash+accent*.73f*gesture.squeeze;
            // Comprimir no eixo vertical distribui volume entre largura e comprimento.
            heightScale=Math.clamp(1-(b.young?.17f:.153f)*shape,.79f,1.157f);
            lengthScale=Math.clamp(1+leap.reach+.031f*shape+.027f*accent*gesture.advance,.93f,1.14f);
            widthScale=1/(heightScale*lengthScale);
            float compression=Math.clamp(1.55f*leap.squash+accent*gesture.lower,-1.79f,2.12f);
            rise=scale*leap.lift-(b.young?.62f:1)*compression;
            advance=(b.young?.62f:1)*(leap.drive+accent*gesture.advance);
            lean=accent*gesture.lean-leap.pitch;
            follow=leap.follow+accent*gesture.trail;
            bounce=-rise;
        }
        if(flightPose!=null){
            float flight=flightPose.flight, free=1-.84f*f.ride;
            float scale=b.young?.68f:1;
            wing=flight;
            float squish=free*(.092f*gesture.squeeze+.06f*flightPose.brake+(hen==null?0:.125f*hen.landing));
            heightScale=1-squish;
            lengthScale=1+free*(flightPose.stretch+.027f*gesture.advance);
            widthScale=1/(heightScale*lengthScale);
            rise=scale*free*(flightPose.bob-gesture.lower-.52f*flightPose.brake);
            advance=scale*free*(gesture.advance+(bee==null?0:bee.thrust));

            lean=free*(flightPose.pitch+gesture.lean);
            roll=free*(flightPose.bank+gesture.twist);
            follow=flightPose.tail+gesture.trail;
            bounce=-rise;
            drop=rest*(1-flightPose.hang)*b.leg*.47f;
            s.push();
            if(hen!=null)translate(scale*free*hen.sway,0,0);
            if(bee!=null)translate(scale*free*bee.drift,0,0);
            translate(0,-b.up*flightPose.hang,0);
            rot(1.46f*flightPose.hang,0,0);
            translate(0,b.up*flightPose.hang,0);
        }
        if(f!=null&&!b.young&&chains==null){
            float dip=f.courtBow;
            lean+=.068f*dip;
            advance+=.54f*dip;
            bounce+=.54f*dip;
            roll+=.045f*f.courtTilt;
            follow+=.21f*f.courtTrail;
        }
        if(!b.water&&!b.swimmer&&chains==null)feet(wing,jump,drop,rabbit);
        if(chains!=null)wall(chains);
        s.push();
        translate(0,-b.up+drop+bounce-.16*breath,-advance);
        float slope=f==null?0:f.grade, bank=f==null?0:f.bank;
        float walk=hen!=null?0:flightPose!=null?pace*(1-flightPose.flight):leap==null?pace:0;
        rot((b.water?.09*sin(wave):.024*walk*sin(step))+.135*slope-.16*jump+lean,0,
                .023*walk*sin(step)+.13*bank+.08*sleep+(flightPose!=null||detail!=null?roll:gesture==null?0:gesture.twist));
        s.push();
        if(gesture!=null||detail!=null)s.scale(widthScale,heightScale,lengthScale);
        drawHull(saddle,armor);
        s.pop();

        if(b.web){
            s.push();translate(0,-.28*breath,b.depth*.44);rot(.045*breath,.055*sin(step)*pace,0);
            if(b.young)s.scale(.77f,.77f,.77f);
            draw("rump");s.pop();
        }
        if(b.parts.hasChild("wing"))wings(wing);
        if(b.water||b.swimmer)fins();
        if(b.parts.hasChild("tail"))tail();
        head(yaw,pitch,nursery);
        s.pop();
        if(flightPose!=null)s.pop();
    }
    private void drawHull(boolean saddle,int armor){
        s.push();
        s.scale(1+breath*.009f,1+breath*.017f,1);
        draw("body");
        if(b.has("bee")){draw("ring");draw("ruff");}
        s.pop();
        if(saddle){
            // Match the raised low-shell pad without lifting the legs or hull.
            if(b.swimmer){
                s.push();
                translate(0,-padRise,0);
                draw("saddle");
                s.pop();
            }else draw(b.air?"harness":"saddle");
        }
        if(armor!=0)b.parts.getChild("armor").render(s,EdgeMetal.on(v),light,overlay,armor);
    }
    private void head(float yaw,float pitch,NurseryModels nursery){
        s.push();
        translate(0,-b.neck*heightScale+.14*breath+.46*sleep,-b.snout*lengthScale);
        if(hen!=null){
            float k=(b.young?.65f:1)*(1-rest);
            translate(0,k*(-hen.steady-b.snout*lean*.52f),-k*hen.neck);
            pitch-=.33f*hen.pitch;
        }
        float turn=sin(t*.054f)*.041f,open=0;
        if(gesture!=null){
            if(f!=null){
                pitch+=.24f*f.courtBow;
                turn+=.21f*f.courtTilt;
            }
            yaw+=gesture.look;
            pitch+=gesture.nod-.44f*lean+(flightPose==null?leap.headLag:-.18f*flightPose.pitch)+.32f*gesture.trail;
            // Olhos, garganta e mandíbula acompanham juntos a deformação da cabeça.
            float skullHeight=1+.33f*(heightScale-1);
            float cheek=(float)(1/Math.sqrt(skullHeight));
            s.scale(cheek,skullHeight,cheek);
            turn+=gesture.cant-.52f*roll;
            open=gesture.open;
        }else if(detail!=null){
            yaw+=f.accent.yaw;pitch+=f.accent.pitch-.31f*lean;
            turn+=f.accent.roll-.32f*roll;
            open=Math.clamp(detail.open,0,.74f);
            translate(0,0,-f.accent.stretch);
        }else if(f!=null && !b.young){
            yaw+=f.accent.yaw+.18f*f.look;
            pitch+=f.accent.pitch+.18f*f.sniff-.25f*f.action.contact;
            turn+=f.accent.roll+.08f*f.twitch;
            open=.45f*f.action.yawn+.26f*f.action.attack;
        }
        rot(.061*breath+pitch*(1-sleep)+.29*sleep,yaw*(1-sleep),turn);
        if(growing>=0)GrowthView.head(s,growing);
        if(nursery!=null){
            s.scale(1/16f,-1/16f,1/16f);
            nursery.inheritedTuck(b.tall,b.water||b.swimmer);
            s.scale(16,-16,16);
        }
        draw("head");
        if(b.has("axolotl")){
            for(int side=-1;side<=1;side+=2){
                s.push();translate(side*(b.skull*.5-.48),-.38,1.63);
                if(side<0)s.scale(-1,1,1);
                float size=b.young?.68f:1;
                s.scale(size,size,size);
                rot(.1*breath,-.23-.37*pace+.12*sin(wave+side*.5),.12*sin(t*.17+side*.38)+.09*follow);
                draw("gill");s.pop();
            }
        }
        if(b.has("bee")){
            draw("ruffFace");
            for(int side=-1;side<=1;side+=2){
                s.push();translate(side*1.31,-b.face*.5,-1.54);
                if(side<0)s.scale(-1,1,1);
                float flick=bee==null?0:gesture.puff*.61f+side*.22f*gesture.look+.46f*gesture.trail+bee.tail;
                rot(.07+.14*sin(t*.24+side)+.32*rest+flick,0,.22+.11*sin(t*.31+side)+.38*flick);
                draw("sensor");s.pop();
            }
        }
        face();
        s.push(); translate(0,2.1,-3.94);rot(.034*breath+open,0,0);draw("jaw");s.pop();
        if(b.has("frog")){
            s.push();float puff=.97f+.14f*sin(t*.23)+(gesture==null?0:flightPose!=null?.15f*gesture.open:gesture.puff+leap.throat);s.scale(1,puff,puff);draw("throat");s.pop();
        }
        if(b.feather){
            s.push(); translate(0,-b.face*.5,0);rot(-.19+.16*breath-.26*pace+(hen!=null?hen.crest+.68f*gesture.puff:bird==null?0:bird.crest+.65f*gesture.puff),0,0);s.scale(1,coat.crest,1);draw("crest");s.pop();
        }
        for(int k=-1;k<=1;k+=2){
            s.push();translate(k*b.skull*.368,-b.face*.42,1.22);
            double twitch=sin(t*.67+k)*Math.pow(Math.max(0,sin(t*.089+k)),6);
            rot(-.22-.4*rest+(gesture==null?.14*sin(step)*pace:flightPose==null?follow:.45f*follow+.39f*gesture.puff+.13f*k*gesture.look)+.26*twitch,.14*k,
                k*((b.has("rabbit")?.17:b.has("cow")||b.has("sheep")||b.has("mooshroom")?1.16:b.has("bat")?.32:.43)+.23*sleep+(f==null?0:f.ear*.24)));
            if(b.young)s.scale(.91f,.9f,.87f);
            if(b.has("cat")||b.has("fox")||b.has("ocelot"))s.scale(.78f,.9f,.76f);
            s.scale(1,coat.ear,1);draw("ear");s.pop();
        }
        if(nursery!=null){
            s.scale(1/16f,-1/16f,1/16f);
            nursery.inheritedShell();
        }
        s.pop();
    }
    private void face(){
        float close=Math.max(sleep,eyes.closed());
        if(detail!=null)close=Math.max(close,detail.blink);
        if(gesture!=null)close=Math.max(close,Math.max(gesture.blink,flightPose==null?leap.squint:0));
        if(eyes==Gaze.PORTRAIT)close=0;
        // O espaço entre as camadas já foi reservado. Aplicar aqui o ajuste
        // de profundidade de cubos deslocaria a pupila em retratos ortográficos.
        CornerEye.render(b,s.peek(),faceBuffer,light,overlay,coat,eyes,MathHelper.clamp(close,0,1));
    }
    private void beeWings(float power){
        float size=(b.young?.65f:b.heavy?1.13f:1)*(b.web||b.water?.78f:1);
        float beat=flap*.66f;
        float open=power*(1-rest);
        for(int side=-1;side<=1;side+=2){
            s.push();
            translate(side*(b.width*.5-.49),-b.height*.43,-b.depth*.21);
            if(side<0)s.scale(-1,1,1);
            draw("hinge");
            for(int i=0;i<2;i++){
                s.push();
                float phase=beat-i*.53f;
                translate(0,-.34+i*.49,i*1.83);
                if(bee!=null){
                    float differential=side*(.51f*bee.bank+.42f*gesture.paw);
                    float stroke=i==0?bee.beat:bee.rear;
                    float sweep=i==0?bee.sweep:bee.rearSweep;
                    float fan=Math.clamp(bee.flight+.72f*gesture.spread+.34f*differential,0,1.18f);
                    rot(.1+.31*sweep+.16*bee.brake+.19*gesture.trail,
                        -1.38+fan*1.18-.29*i+.29*sweep+.18*differential,
                        -.17-.27*fan+stroke*(.94+.19*differential)+.24*differential-.27*bee.brake);
                }else rot(.12+open*.28*sin(phase+1.38),-1.38+open*1.25-i*.32,
                    -.16+.045*breath+open*(-.21+.79*sin(phase)));
                s.scale(size*.46f,.22f,size*(b.has("bat")?.56f:.46f));
                b.membrane(i==1,s,v,light,coat.pigment(overlay));
                s.pop();
            }
            s.pop();
        }
    }
    private void batWings(){
        for(int side=-1;side<=1;side+=2){
            float air=flightPose.flight;
            float differential=side*(.42f*flightPose.bank+gesture.paw);
            float spread=gesture.spread+differential;
            float sweep=Math.clamp(1.24f*flightPose.fold-.12f*air+.36f*flightPose.camber
                -.74f*spread-.38f*flightPose.brake,-.42f,1.46f);
            float stroke=-.19f-.16f*flightPose.fold+.96f*flightPose.beat
                +air*(.26f*differential-.15f*flightPose.brake)-.39f*spread;
            s.push();
            translate(side*(b.width*.5-.32)*widthScale,-b.height*.28*heightScale,-b.depth*.29*lengthScale);
            if(side<0)s.scale(-1,1,1);
            float size=b.young?.71f:1;
            s.scale(size,size,size);
            rot(.12f*flightPose.fold-.21f*flightPose.beat+.31f*flightPose.brake,-sweep,stroke);
            draw("wing");
            translate(b.young?4:8,0,.4);
            rot(.19f*flightPose.wrist,-.12f-.53f*flightPose.fold-.62f*flightPose.camber+.3f*spread,
                .58f*flightPose.wrist-.22f*flightPose.beat+.44f*flightPose.fold+gesture.trail+.24f*differential);
            draw("quills");s.pop();
        }
    }
    private void parrotWings(){
        for(int side=-1;side<=1;side+=2){
            float diff=side*(bird.bank*.57f+gesture.paw*.6f);
            float spread=Math.clamp(gesture.spread+.41f*diff,-.45f,1);
            float fold=Math.clamp(bird.fold-.82f*spread-.48f*bird.brake,0,1);
            float sweep=.05f+1.17f*fold+.46f*bird.camber-.29f*bird.brake-.16f*spread;
            float stroke=.18f*fold-.24f*bird.flight+1.04f*bird.beat
                +.31f*diff-.41f*spread-.22f*bird.brake;
            s.push();
            translate(side*(b.width*.5-.18),-b.height*.28,-b.depth*.29);
            if(side<0)s.scale(-1,1,1);
            if(b.young)s.scale(.72f,.72f,.72f);
            rot(.13f*fold-.22f*bird.beat+.38f*bird.brake,-sweep,stroke);
            draw("wing");
            translate(b.young?4.5:8,0,.4);
            rot(.19f*bird.wrist,-.09f-.51f*fold-.59f*bird.camber+.24f*spread,
                .61f*bird.wrist-.23f*bird.beat+.14f*diff+gesture.trail);
            float fan=.36f*bird.fan+.28f*spread-.32f*fold;
            for(int j=0;j<b.primaries.length;j++){
                float outer=j*.25f;
                s.push();
                rot(outer*.16f*bird.wrist,(outer-.5f)*fan,outer*(.21f*bird.wrist-.14f*bird.beat));
                b.primaries[j].render(s,v,light,coat.overlay("quills",overlay),coat.color("quills"));
                s.pop();
            }
            s.pop();
        }
    }
    private void chickenWings(){
        for(int side=-1;side<=1;side+=2){
            float asym=side*(.32f*hen.bank+.53f*gesture.paw);
            float spread=gesture.spread+.19f*hen.drive+.27f*asym;
            float fold=Math.clamp(hen.fold-.77f*spread-.31f*hen.brake,0,1);
            s.push();
            translate(side*(b.width*.5-.12),-b.height*.23,-b.depth*.28);
            if(side<0)s.scale(-1,1,1);
            if(b.young)s.scale(.71f,.71f,.71f);
            rot(.18f*fold-.22f*hen.beat+.29f*hen.brake,
                -.08f-1.27f*fold-.39f*hen.camber+.2f*spread,
                .19f*fold-.24f*hen.flight+1.13f*hen.beat-.49f*spread+.31f*asym+.11f*side*hen.stride);
            draw("wing");
            translate(4.35,0,.35);
            rot(.17f*hen.wrist,-.14f-.48f*fold-.41f*hen.camber,
                .67f*hen.wrist-.19f*hen.beat+.22f*asym+gesture.trail);
            for(int j=0;j<b.primaries.length;j++){
                float edge=j*.25f;
                s.push();
                rot(.12f*edge*hen.wrist,(edge-.5f)*(.37f*hen.fan-.33f*fold+.26f*spread),
                    edge*(.19f*hen.wrist-.14f*hen.beat));
                b.primaries[j].render(s,v,light,coat.overlay("quills",overlay),coat.color("quills"));
                s.pop();
            }
            s.pop();
        }
    }
    private void wings(float power){
        if(hen!=null&&b.primaries!=null){chickenWings();return;}
        if(bird!=null&&b.primaries!=null){parrotWings();return;}
        if(bee!=null){beeWings(power);return;}
        if(flightPose!=null){batWings();return;}
        if(b.has("bee")){beeWings(power);return;}
        for(int side=-1;side<=1;side+=2){
            s.push();
            translate(side*(b.width*.5-.09),-b.height*.28,-b.depth*.29);
            if(side<0)s.scale(-1,1,1);
            float reach=b.young?.68f:1;
            s.scale(reach,reach,reach);
            float tuck=1-power;
            rot(.12*tuck,-.16-1.02*tuck,.24*tuck+power*(-.19+.73*sin(flap)));
            draw("wing");
            translate(b.young?4: b.air?8:4,0,.4);
            rot(0,-.46*tuck-.12,.48*power*sin(flap-.93));
            draw("quills");
            s.pop();
        }
    }
    // Fileiras opostas remam fora de fase. A mão recolhe quando o filhote vai para o colo.
    private void paddle(){
        for(int row=0;row<2;row++)for(int k=-1;k<=1;k+=2){
            float phase=wave+row*3.14f+k*1.57f;
            s.push();translate(k*(b.width*.5-.42),b.height*.23,(row==0?-1:1)*b.depth*.28);
            if(k<0)s.scale(-1,1,1);
            float scale=b.young?.65f:1;
            s.scale(scale,scale,scale);
            rot(.18*sin(phase+.8),tucked?-1.2:-.38+.48*sin(phase),.37+.24*sin(phase-.95));
            draw("paw");s.pop();
        }
    }
    private void fins(){
        if(b.has("axolotl")&&!b.ceph){paddle();return;}
        for(int i=0;i<(b.water?1:2);i++)for(int k=-1;k<=1;k+=2){
            s.push();
            translate(k*(b.width*.5-.61),b.swimmer?b.height*.48:1,(i==0?-1:1)*b.depth*.29);
            if(k<0)s.scale(-1,1,1);
            float stroke=sin(wave+i*2+k*.46);
            rot(0,b.swimmer?-.36+.65*stroke:-.38,(tucked?.84:.25)+.26*stroke);
            if(b.swimmer&&i==1)s.scale(.68f,1,.75f);
            if(b.young)s.scale(.7f,.7f,.7f);
            draw("fin");s.pop();
        }
    }
    // O impulso percorre os três segmentos sem variar seu comprimento.
    private void arms(){
        float jet=wave*1.16f+.55f*pace;
        float span=b.has("spider")||b.has("cave_spider")?3.7f:2.98f;
        float size=b.young?.76f:1;
        if(tucked)size*=.83f;
        for(int i=0;i<8;i++){
            double angle=i*Math.PI*.25+Math.PI*.125;
            double phase=jet+i*Math.PI*.5+.15*sin(t*.09+i);
            float spread=tucked?.07f:b.has("spider")?.34f:.205f;
            s.push();rot(0,0,angle);
            translate(0,span*size,3.09);
            s.scale(size,size,size*(i%4==0?1.16f:i%2==0?1:.93f));
            rot(-spread+.12*sin(phase),.042*sin(phase-.75),0);
            draw("armRoot");translate(0,0,4.42);
            rot(.11+.22*sin(phase-.82),.061*sin(phase+.24),0);
            draw("armBend");translate(0,0,4.28);
            rot(.21+.26*sin(phase-1.68)+.08*follow,.14*sin(phase-.36),0);
            draw("armEnd");s.pop();
        }
    }
    private void tail(){
        s.push(); translate(0,b.water?0:-b.height*.21,b.depth*.48*lengthScale);
        s.scale(1,1,coat.tail);
        if(b.young)s.scale(.67f,.67f,.67f);
        if(hen!=null){
            rot(.25f+follow+.05f*breath,-.44f*hen.bank+.12f*hen.stride-.22f*gesture.twist,-.31f*roll);
            s.scale(.86f+.56f*hen.fan+.32f*gesture.spread,1,1);
            draw("tail");s.pop();return;
        }
        if(bird!=null){
            rot(.13f+follow+.065f*breath,bird.rudder-.27f*gesture.twist,-.43f*roll);
            s.scale(.86f+.65f*bird.fan+.36f*gesture.spread,1,1+.07f*bird.glide);
            draw("tail");s.pop();return;
        }
        if(b.ceph){
            rot(.062*sin(wave),.14*sin(wave-.52),.034*follow);
            draw("tail");translate(0,0,3.22);draw("tip");arms();s.pop();return;
        }
        if(b.has("axolotl")){
            rot(.065*breath,.32*sin(wave-.55),0);draw("tail");translate(0,0,6.4);
            rot(.07*sin(wave),.49*sin(wave-1.46)+.14*follow,0);draw("tip");s.pop();return;
        }
        boolean curled=b.has("cat")||b.has("ocelot");
        float wag=.15f+.17f*pace+(b.has("wolf")?.23f:0);
        float base=b.water?.44f*sin(wave-.72f):b.tall?-1.04f:curled?.66f:b.has("fox")?.35f:.11f;
        rot(base+.08*breath+follow,b.water?.08*sin(wave):wag*sin(t*.21),0);draw("tail");
        translate(0,0,b.water||b.has("fox")?6:5);rot((b.water?.38*sin(wave-1.58):curled?.55:b.has("fox")?-.63+.12*breath:.1*breath)+(leap==null?0:leap.tip+.67f*gesture.trail),wag*sin(t*.21-.8),0);
        draw("tip");s.pop();
    }
    private void feet(float wing,float jump,float drop,boolean rabbit) {
        for(int i=0;i<b.rows;i++)for(int side=-1;side<=1;side+=2){
            int index=i*2+(side>0?1:0);
            float z=b.rows==1?1:b.depth*(.31f-.62f*i/(b.rows-1));
            float swing=side*sin(step+i*Math.PI)*pace;
            s.push();
            if(b.web){
                translate(side*b.shoulder,-b.up*.77+drop,z);
                rot(0,side*(i-1.5)*.44,0);
                s.scale(.47f,.48f,.48f);
                rot(.1,0,-side*(.47+.22*swing));
                if(side<0)s.scale(-1,1,1);
                draw("upper");translate(8,0,0);draw("knee");rot(0,0,1.61+.28*swing+.48*rest);draw("shin");
                translate(12,0,0);draw("toe");
            }else{
                float paw=leap==null||i==0?0:Math.max(0,side*gesture.paw);
                float twist=flightPose!=null||detail!=null?roll:gesture==null?0:gesture.twist;
                float lateral=side*b.shoulder*(1+.67f*(widthScale-1));
                float along=z*lengthScale;
                translate(lateral,-b.leg+drop-jump*.85-rise-lean*along+lateral*twist,along-advance);
                float fold=rest*(i==0?-1.19f:1.07f);
                float scratch=hen!=null&&i==b.rows-1?Math.max(0,side*gesture.paw):0;
                if(hen!=null){
                    fold=fold*hen.fold+hen.toe-.13f*i*hen.flight-1.18f*scratch;
                }else if(bird!=null){
                    float lift=i==1?Math.max(0,side*gesture.paw):0;
                    fold=fold*bird.fold+bird.tuck*(1.14f-i*.28f)-.67f*bird.brake-1.04f*lift;
                }else if(bee!=null){
                    float reach=(i==2?1:.36f)*Math.max(0,gesture.paw*side);
                    fold=rest*(i==0?-.85f:.82f)*(1-bee.flight)
                        +bee.flight*(.94f-.34f*i+.31f*bee.tail)-bee.brake*.68f-reach;
                }else if(flightPose!=null)fold=flightPose.flight*(1.12f+flightPose.tail*.42f)-flightPose.brake*.5f+flightPose.hang*.92f;
                else if(b.air)fold-=wing*1.16f;
                float motion=hen!=null?side*hen.stride*(i==0?.57f:-.57f):flightPose!=null?swing*.51f*(1-flightPose.flight)*(1-flightPose.hang):leap!=null?(i==0?leap.hind:leap.fore)-paw:
                    rabbit?(i==0?-.86f:.6f)*jump:swing*(b.heavy?.47f:.72f);
                float spread=flightPose!=null?.19f*flightPose.flight:gesture==null?0:gesture.spread+leap.splay+.32f*leap.paddle;
                rot(fold+motion,0,side*(.06-spread));
                VertexConsumer out=v;
                if(f!=null && f.gait!=null && !tucked && (!b.air||flightPose!=null) && (!b.biped||b.has("frog")||hen!=null) && (rest<.01f||b.has("frog")||flightPose!=null)){
                    float grip=flightPose!=null?(1-flightPose.flight)*(1-flightPose.hang):leap==null?1:leap.grip(index)*(1-FrogLeap.ease(paw*2));
                    if(rabbit)grip*=1-FrogLeap.ease(jump*2);
                    if(hen!=null)grip*=1-FrogLeap.ease(scratch*2);
                    if(bird!=null&&i==1)grip*=1-FrogLeap.ease(Math.max(0,gesture.paw*side)*2);
                    if(bee!=null&&i==2)grip*=1-FrogLeap.ease(Math.max(0,gesture.paw*side)*2);
                    grip*=1-FrogLeap.ease(rest);
                    out=f.gait.bend(v,s,index,b.leg/16f,0,0,-.04f,.12f,grip);
                }
                b.parts.getChild(i==0?"hind":"fore").render(s,out,light,coat.pigment(overlay),coat.extremities());
                if(i==0 && b.air && b.has("bee")){
                    if(side<0)s.scale(-1,1,1);
                    draw("pollen");
                }
            }
            s.pop();
        }
    }
    private void wall(WallGait.Chain[] legs) {
        for(var leg:legs){
            IronSpiderModel.segment(b.parts.getChild("upper"),8,leg.hip(),leg.knee(),.93f,s,v,light,coat.pigment(overlay));
            IronSpiderModel.segment(b.parts.getChild("shin"),12,leg.knee(),leg.ankle(),.89f,s,v,light,coat.pigment(overlay));
            IronSpiderModel.segment(b.parts.getChild("toe"),2,leg.ankle(),leg.tip(),1,s,v,light,coat.pigment(overlay));
            s.push(); s.translate(leg.knee().x,-leg.knee().y,-leg.knee().z);draw("knee");s.pop();
        }
    }
}
