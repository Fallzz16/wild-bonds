package dev.wildbonds.client;

import dev.wildbonds.persistence.*;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.*;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.WeakHashMap;
import static dev.wildbonds.client.ShellView.bell;
import static dev.wildbonds.client.ShellView.ease;

/** Interpola a última posição no mundo até o colo. A montaria real pertence ao servidor. */
public final class CradleView {
    private static final WeakHashMap<LivingEntity,Vec3d> last=new WeakHashMap<>();
    private static MobEntity cub;
    private static Vec3d from;
    private static int age,down;
    private static boolean drawing;
    private CradleView() {}

    static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            var p=c.player;
            if(p==null || !p.isAlive() || p.isSpectator() || c.world==null) {
                cub=null;
                last.clear();
                return;
            }
            var passenger=Family.carrying(p);
            if(passenger!=null && (passenger!=cub || down>0)) {
                cub=passenger;
                from=last.remove(cub);
                age=down=0;
                if(from==null || from.squaredDistanceTo(p.getPos())>20) {
                    from=p.getPos();
                    age=80;
                }
            }
            if(cub==null)return;
            if(cub.isRemoved() || cub.getWorld()!=p.getWorld() || !cub.isAlive() || !Family.young(cub)
                    || cub.hasVehicle() && cub.getVehicle()!=p || cub.squaredDistanceTo(p)>25) {
                cub=null;
                return;
            }
            if(passenger==null) {
                if(++down>23 || age<15 || p.hasVehicle()) cub=null;
                else if(down==18) p.playSound(cub.isTouchingWater()?net.minecraft.sound.SoundEvents.ENTITY_PLAYER_SPLASH:
                    net.minecraft.sound.SoundEvents.BLOCK_WOOL_FALL,.55f,1.48f);
            } else {
                age++;
                if(age==32 || age==47 || age==62) p.playSound(net.minecraft.sound.SoundEvents.BLOCK_WOOL_STEP,.68f,1.4f);
                if(age==20 || age==67) p.playSound(net.minecraft.sound.SoundEvents.BLOCK_BUBBLE_COLUMN_BUBBLE_POP,.6f,1.6f);
            }
        });
    }

    private static boolean visible() {
        var c=MinecraftClient.getInstance();
        var p=c.player;
        return cub!=null && p!=null && c.getCameraEntity()==p && c.options.getPerspective().isFirstPerson()
            && !c.options.hudHidden && !p.isUsingItem() && p.getMainHandStack().isEmpty() && p.getOffHandStack().isEmpty()
            && !p.isSleeping() && p.hurtTime==0 && !p.isInvisible() && !cub.isInvisibleTo(p) && !ShellView.active() && !BirthView.active();
    }
    public static boolean scene() {return visible() && (down>0 || age<90);}
    public static boolean inHand(LivingEntity e) {return drawing && cub==e;}
    public static boolean hidden(LivingEntity e) {
        if(e!=cub && !e.hasVehicle() && Family.young(e)) last.put(e,e.getPos());
        return e==cub && !drawing && visible();
    }
    private record Hold(int passenger,int start) {}
    private static final WeakHashMap<net.minecraft.entity.player.PlayerEntity,Hold> holds=new WeakHashMap<>();
    public static float caress(net.minecraft.entity.player.PlayerEntity p,float time) {
        var baby=Family.carrying(p);
        if(baby==null) { holds.remove(p);return 0; }
        var h=holds.get(p);
        if(h==null || h.passenger()!=baby.getId()) {
            h=new Hold(baby.getId(),p.age);
            holds.put(p,h);
        }
        float t=time-h.start();
        return ease(20,30,t)*(1-ease(65,76,t))*(1-.21f*stroke(t));
    }

    static float stroke(float t) {
        return bell(26,39,t)+bell(41,54,t)+bell(56,69,t);
    }

    private static float bend(float t,boolean release) {
        return release ? ease(3,15,t)*(1-ease(17,23,t)) : ease(0,8,t)*(1-ease(9,23,t));
    }

    public static ShellView.View camera(net.minecraft.entity.Entity e,float d) {
        if(!visible() || e!=MinecraftClient.getInstance().player)return null;
        boolean release=down>0;
        float amount=bend((release?down:age)-1+d,release);
        if(amount<=0)return null;
        var eye=e.getCameraPosVec(d);
        var feet=e.getLerpedPos(d);
        var target=release?cub.getLerpedPos(d):from;
        var toward=target.subtract(feet).multiply(1,0,1);
        double distance=toward.length();
        var direction=Vec3d.fromPolar(0,e.getYaw(d));
        double ahead=direction.dotProduct(toward.normalize());
        if(ahead<.45 || distance>3.5 || Math.abs(target.y-feet.y)>.85)return null;
        // A cabeça acompanha a flexão dos joelhos, sem duplicar o agachamento do Shift.
        double drop=MathHelper.clamp(eye.y-feet.y-.88,0,.74);
        var offset=direction.multiply(MathHelper.clamp(distance-1.10,0,.68)).add(0,-drop,0);
        var pos=eye.add(offset.multiply(amount*ShoulderView.available(e,eye,offset)));
        float pitch=(float)Math.toDegrees(Math.atan2(pos.y-target.y-.28,Math.max(.4,target.subtract(pos).multiply(1,0,1).length())));
        return new ShellView.View(pos,e.getYaw(d),e.getPitch(d)+amount*MathHelper.clamp(pitch-e.getPitch(d),-13,13),0);
    }

    public static float crouch(net.minecraft.entity.player.PlayerEntity p,float time) {
        var h=holds.get(p);
        if(h==null || p.isSneaking() || p.isSwimming() || p.isFallFlying())return 0;
        return bend(time-h.start(),false);
    }

    public static boolean hands(ClientPlayerEntity p,float d,MatrixStack s,VertexConsumerProvider.Immediate out,int light) {
        var c=MinecraftClient.getInstance();
        var renderers=c.getEntityRenderDispatcher();
        if(!visible() || !(renderers.getRenderer(p) instanceof PlayerEntityRenderer player)) return false;
        boolean returning=down>0;
        float t=returning?down-1+d:age-1+d;
        float up=returning?1-ease(2,18,t):ease(8,22,t);
        float touch=returning?0:stroke(t);
        float reach=returning?1-ease(16,22,t):ease(3,10,t);
        float rest=returning?ease(76,90,age)*(1-ease(0,9,t)):ease(76,90,t);
        float pet=returning?0:ease(21,30,t)*(1-ease(64,75,t));
        float sway=(float)Math.sin((cub.age+d)*.135);
        var cam=c.gameRenderer.getCamera();
        var at=(returning?cub.getLerpedPos(d):from).subtract(cam.getPos());
        var ground=new Vector3f((float)at.x,(float)at.y,(float)at.z).rotate(new Quaternionf(cam.getRotation()).conjugate());
        float x=MathHelper.lerp(up,MathHelper.clamp(ground.x,-1.6f,1.6f),-.048f+.021f*sway-.021f*touch);
        float y=MathHelper.lerp(up,ground.y,-.245f+.011f*sway-.036f*touch-.22f*rest)
            +.12f*bell(6,22,t)+.034f*bell(19,27,t);
        float z=MathHelper.lerp(up,Math.min(-.62f,ground.z),-.87f+.046f*touch+.054f*bell(17,28,t));
        float unit=MathHelper.clamp(cub.getWidth()/14,.032f,.054f);
        boolean hybrid=Powers.form(cub)!=null && MarineEpic.of(cub)==null;
        float size=MathHelper.lerp(up,1,hybrid?.032f/unit:.42f/Math.max(.42f,Math.max(cub.getWidth(),cub.getHeight())));
        float squeeze=returning?-.23f*bell(16,22,t):-.15f*bell(2,10,t)+.16f*bell(8,18,t)-.1f*bell(18,25,t)-.065f*touch;
        s.push();
        s.translate(x,y,z);
        float turn=MathHelper.lerpAngleDegrees(d,cub.prevBodyYaw,cub.bodyYaw);
        s.multiply(RotationAxis.POSITIVE_X.rotationDegrees((1-up)*cam.getPitch()+up*(7-6*touch)));
        s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180+(1-up)*MathHelper.wrapDegrees(cam.getYaw()-turn-180)+up*(9*sway-7*touch)));
        s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(up*(5*sway+9*touch-13*bell(6,21,t))));
        s.scale(size*(1-squeeze*.4f),size*(1+squeeze),size*(1-squeeze*.4f));
        if(hybrid) NurseryModels.cradle(cub,d,s,out,light,returning?85:t,up>.35f,touch);
        else {
            s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(turn-180));
            drawing=true;
            try {renderers.getRenderer(cub).render(cub,turn,d,s,out,light);}
            finally {drawing=false;}
        }
        if(!returning && t>31 && t<75) {
            s.translate(.045,.04,.04);
            NurseryModels.kisses(s,out,t);
        }
        s.pop();

        for(int side=-1;side<=1;side+=2) {
            float rub=side>0?pet:0;
            float phase=(float)Math.sin((t-28)*Math.PI*2/15);
            float handX=x+side*(.177f+.145f*(1-up)+.16f*(1-reach));
            float handY=y+.012f-.18f*(1-up)-.42f*(1-reach);
            float handZ=z+.115f+.04f*(1-up);
            handX=MathHelper.lerp(rub,handX,x+.145f-.057f*phase);
            handY+=rub*(.50f-.082f*touch)+.09f*bell(20,31,t)*(returning?0:1);
            handZ+=rub*(.049f+.03f*phase);
            float ax=side*(.34f+.24f*rub),ay=-.39f+.33f*rub-.52f*(1-reach),az=-.12f-.27f*rub;
            handZ+=.73f*(1-reach);
            handY-=.29f*(1-reach);
            // Mantenha o ponto de contato na tela e limite a extensão do braço.
            float dx=handX-ax,dy=handY-ay,dz=handZ-az;
            float max=.75f-.06f*rub;
            if(dx*dx+dy*dy+dz*dz>max*max) {
                float dot=ax*handX+ay*handY+az*handZ;
                float ray=handX*handX+handY*handY+handZ*handZ;
                float k=(dot+MathHelper.sqrt(Math.max(0,dot*dot-ray*(ax*ax+ay*ay+az*az-max*max))))/Math.max(.001f,ray);
                k=MathHelper.clamp(k,0,1);
                dx=k*handX-ax;dy=k*handY-ay;dz=k*handZ-az;
            }
            float len=MathHelper.sqrt(dx*dx+dy*dy+dz*dz);
            s.push();
            s.translate(ax,ay,az);
            s.multiply(new Quaternionf().rotationTo(0,1,0,dx/len,dy/len,dz/len));
            s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(side*(16+21*rub)));
            float width=.49f-.09f*rub;
            s.scale(width,Math.min(max,len)/.75f,width);
            s.translate(side*.375f,0,0);
            if(side>0)player.renderRightArm(s,out,light,p);
            else player.renderLeftArm(s,out,light,p);
            s.pop();
        }
        return true;
    }
}
