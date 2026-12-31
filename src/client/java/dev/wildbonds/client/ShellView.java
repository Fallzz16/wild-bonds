package dev.wildbonds.client;

import dev.wildbonds.network.ShellScene;
import dev.wildbonds.persistence.ShellRooms;
import java.util.*;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.*;
import org.joml.Quaternionf;

/** O giro é do corpo. O horizonte fica estável até o pequeno balanço da chegada. */
public final class ShellView {
    private record Spin(Entity player,Vec3d center,int begin,ShellPop pop) {}
    private static boolean cutting;
    private static ShellPop exit;
    private static final Map<Integer,Spin> spins=new HashMap<>();
    private static final int END=52;
    private static int clock,start;
    private static Perspective prior;
    private static boolean landing;
    private static float facing;
    private static int waiting;
    static float ease(float a,float b,float t) {
        float u=MathHelper.clamp((t-a)/(b-a),0,1);
        return u*u*(3-2*u);
    }
    static float bell(float a,float b,float t) {
        return (float)Math.sin(Math.PI*ease(a,b,t));
    }
    private static float time(float d) { return clock-start+d; }
    public static boolean active() { return prior!=null; }
    public static boolean local(Entity p) { return active() && MinecraftClient.getInstance().player==p; }

    static void register() {
        ClientPlayConnectionEvents.DISCONNECT.register((handler,c)->{ reset(c); spins.clear(); });
        ClientTickEvents.END_CLIENT_TICK.register(ShellView::tick);
        ClientPlayNetworking.registerGlobalReceiver(ShellScene.ID,(msg,ctx)->{
            var p=ctx.player();
            var c=MinecraftClient.getInstance();
            Entity actor=p.getWorld().getEntityById(msg.player());
            if(msg.player()==p.getId()) actor=p;
            ShellPop pop=msg.phase()==ShellScene.Phase.SPIT && actor!=null?new ShellPop(actor,msg.point()):null;
            if((msg.phase()==ShellScene.Phase.PULL || pop!=null) && actor!=null)
                spins.put(msg.player(),new Spin(actor,msg.point(),clock,pop));
            else spins.remove(msg.player());
            if(msg.player()!=p.getId()) return;
            if(msg.phase()==ShellScene.Phase.CANCEL || !p.isAlive()) { reset(c); return; }
            if(prior==null) prior=c.options.getPerspective();
            cutting=msg.phase()==ShellScene.Phase.CUT;
            exit=pop;
            landing=msg.phase()==ShellScene.Phase.LAND;
            facing=p.getYaw();
            start=clock;
            waiting=0;
            c.options.setPerspective(landing?Perspective.FIRST_PERSON:Perspective.THIRD_PERSON_BACK);
        });
    }

    private static void reset(MinecraftClient c) {
        if(prior!=null) c.options.setPerspective(prior);
        prior=null;
        exit=null;
        cutting=false;
        if(c.player!=null) spins.remove(c.player.getId());
    }

    private static void tick(MinecraftClient c) {
        clock++;
        if(!spins.isEmpty()) spins.values().removeIf(s->clock-s.begin>(s.pop==null?ShellScene.TICKS+5:ShellPop.END) || s.player.isRemoved());
        if(!active()) return;
        var p=c.player;
        if(p==null || !p.isAlive() || p.isSpectator() || c.getCameraEntity()!=p) { reset(c); return; }
        int t=clock-start;
        if(exit!=null) {
            if(c.currentScreen instanceof net.minecraft.client.gui.screen.DownloadingTerrainScreen && waiting++<36) {
                start=clock;
                spins.put(p.getId(),new Spin(p,p.getPos(),start,exit));
                return;
            }
            if(t>=ShellPop.END) { reset(c); return; }
            if(t==57) c.options.setPerspective(prior);
            exit.effects(p,t);
            return;
        }
        if(!landing) {
            if(t>65) reset(c);
            return;
        }
        if(p.getWorld().getRegistryKey()!=ShellRooms.WORLD || t>=END) { reset(c); return; }
        if(c.currentScreen instanceof net.minecraft.client.gui.screen.DownloadingTerrainScreen && waiting++<36) {
            start=clock;
            return;
        }
        if(t==3) p.playSound(SoundEvents.BLOCK_WOOD_FALL,.55f,.8f);
        if(t==28 || t==39) {
            p.playSound(SoundEvents.BLOCK_WOOL_STEP,.68f,t==28?1.08f:1.27f);
            int side=t==28?-1:1;
            var dir=Vec3d.fromPolar(0,p.getYaw());
            var right=Vec3d.fromPolar(0,p.getYaw()+90);
            var at=p.getEyePos().add(dir.multiply(.59)).add(right.multiply(.165*side)).add(0,-.36,0);
            var dust=new DustParticleEffect(new org.joml.Vector3f(.79f,.62f,.39f),.32f);
            for(int i=0;i<5;i++) p.getWorld().addParticle(dust,at.x,at.y,at.z,
                (.02+i*.009)*side*right.x,.012+i*.003,(.02+i*.009)*side*right.z);
        }
    }

    public static void flail(Entity e,net.minecraft.client.render.entity.model.PlayerEntityModel<?> model,float delta) {
        var s=spins.get(e.getId());
        if(s==null || s.player!=e) return;
        float t=clock-s.begin+delta;
        if(s.pop!=null) {
            if(t>=54) return;
            s.pop.limbs(model,t);
        } else {
            float u=ease(0,5,t),wave=MathHelper.sin(t*1.18f);
            model.leftArm.roll=-(1.37f+.34f*wave)*u;
            model.rightArm.roll=(1.37f-.34f*wave)*u;
            model.leftArm.pitch=-.37f*u;
            model.rightArm.pitch=-.58f*u;
            model.leftLeg.pitch=(-.25f+.78f*wave)*u;
            model.rightLeg.pitch=(-.25f-.78f*wave)*u;
            model.head.pitch=.55f*u;
        }
        model.hat.copyTransform(model.head);
        model.leftSleeve.copyTransform(model.leftArm);
        model.rightSleeve.copyTransform(model.rightArm);
        model.leftPants.copyTransform(model.leftLeg);
        model.rightPants.copyTransform(model.rightLeg);
    }

    public record Shade(double x,double z,float scale,float alpha) {}
    public static Shade shadow(Entity e,float delta) {
        if(e instanceof net.minecraft.entity.LivingEntity l) {
            var b=dev.wildbonds.persistence.FirstSteps.of(e);
            if(b!=null) return BirthView.shade(l,b,delta);
        }
        if(spins.isEmpty()) return null;
        var s=spins.get(e.getId());
        if(s==null || s.player!=e) return null;
        float t=clock-s.begin+delta;
        if(s.pop!=null) return t<43?s.pop.shadow(e,t,delta):null;
        float scale=1-ease(2,16,t);
        return new Shade(0,0,scale,scale);
    }

    public static void spin(Entity e,MatrixStack stack,float delta) {
        var s=spins.get(e.getId());
        if(s==null || s.player!=e) return;
        float t=clock-s.begin+delta;
        if(s.pop!=null) {
            if(t<54) s.pop.pose(e,stack,t,delta);
            return;
        }
        float u=ease(1,17,t),size=1-.975f*ease(2,16,t)+.075f*bell(0,5,t);
        var off=e.hasVehicle()?Vec3d.ZERO:s.center.subtract(e.getLerpedPos(delta));
        double a=t*.42;
        double r=.19*bell(1,16,t);
        stack.translate(off.x*u+r*Math.cos(a),off.y*u+.26*bell(0,11,t),off.z*u+r*Math.sin(a));
        stack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(810*u));
        stack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(19*bell(0,17,t)));
        stack.scale(size,size,size);
    }

    public record View(Vec3d pos,float yaw,float pitch,float roll) {}
    public static View camera(Entity p,float d) {
        if(!local(p)) return null;
        float t=time(d);
        if(exit!=null) return t>=57?null:exit.camera(p,t,d);
        if(!landing) {
            var s=spins.get(p.getId());
            if(s==null) return null;
            boolean riding=p.hasVehicle();
            float u=ease(0,17,t);
            var anchor=riding?p.getLerpedPos(d):s.center;
            var aim=anchor.add(0,riding?.32-1.3*u:.85-.73*u,0);
            float yaw=facing-155+28*u, pitch=23+21*u;
            var offset=Vec3d.fromPolar(pitch,yaw).multiply(-(riding?5.4-1.3*u:3.2-1.64*u));
            var pos=aim.add(offset.multiply(ShoulderView.available(p,aim,offset)));
            return new View(pos,yaw,pitch,0);
        }
        float rise=ease(7,24,t),push=bell(6,13,t),settle=bell(19,27,t);
        float left=bell(23,34,t),right=bell(34,45,t);
        float low=1-rise;
        var eye=p.getCameraPosVec(d);
        var pos=new Vec3d(eye.x,MathHelper.lerp(rise,p.getLerpedPos(d).y+.29,eye.y)
            -.045*push+.045*settle,eye.z);
        return new View(pos,p.getYaw(d)-7*low+5*left-5*right,
            MathHelper.lerp(ease(40,52,t),29+6*low+5*push-10*settle+3*(left+right),p.getPitch(d)),
            -.24f*low+.04f*push+.035f*(left-right));
    }

    public static void curtain(DrawContext draw,float delta) {
        float t=time(delta);
        float a=cutting?1:exit!=null?1-ease(0,5,t)+ease(53,57,t)*(1-ease(57,61,t)):landing?1-ease(1,8,t):ease(11,16,t);
        if(a>0) FerrabrasView.blackout(draw,Math.round(255*a));
    }

    public static boolean hands(ClientPlayerEntity p,float d,MatrixStack s,VertexConsumerProvider.Immediate out,int light) {
        if(!local(p) || exit!=null && time(d)>=57) return false;
        if(!landing || p.isInvisible() || !(MinecraftClient.getInstance().getEntityRenderDispatcher()
                .getRenderer(p) instanceof PlayerEntityRenderer renderer)) return true;
        float t=time(d);
        // Os dois apoios soltam em tempos ligeiramente diferentes. A mão livre cruza por cima da manga oposta.
        for(int side=-1;side<=1;side+=2) {
            float lift=ease(10,22,t+(side>0?1:0)),drop=ease(43,51,t);
            float beat=side>0?28:39;
            float reach=bell(beat-6,beat+5,t), brace=bell(67-beat-6,67-beat+5,t);
            float swipe=ease(beat-1,beat+3,t);
            float x=side*(.235f-.07f*lift-.34f*reach-.07f*brace);
            float y=-.105f-.09f*lift-.045f*bell(5,13,t)+reach*(.18f-.14f*swipe)+.105f*brace-.48f*drop;
            float z=-.52f+.095f*lift+.11f*reach-.09f*brace;
            float ax=side*.31f, ay=-.32f-.39f*drop, az=-.045f;
            float dx=x-ax,dy=y-ay,dz=z-az;
            float len=MathHelper.sqrt(dx*dx+dy*dy+dz*dz);
            s.push();
            s.translate(ax,ay,az);
            s.multiply(new Quaternionf().rotationTo(0,1,0,dx/len,dy/len,dz/len));
            s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(side*(12+36*lift-44*reach)));
            s.scale(.64f,len/.75f,.64f);
            s.translate(side*.375f,0,0);
            if(side>0) renderer.renderRightArm(s,out,light,p);
            else renderer.renderLeftArm(s,out,light,p);
            s.pop();
        }
        return true;
    }
}
