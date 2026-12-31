package dev.wildbonds.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;

/** Sinais locais no espaço da cabeça. X positivo para a esquerda do animal, Y para baixo. */
record Gaze(float x,float y,float closed,float attention) {
    static final Gaze PORTRAIT=new Gaze(0,0,0,1);
    private static float ease(float t) {
        t=MathHelper.clamp(t,0,1);
        return t*t*(3-2*t);
    }

    private static float blink(float clock,float interval) {
        float t=clock%interval;
        return ease(t/1.45f)*ease((4.65f-t)/2.65f);
    }

    static Gaze read(LivingEntity m,float delta,CompanionMotion.Frame frame,boolean juvenile) {
        return read(m,delta,frame,juvenile,MathHelper.lerpAngleDegrees(delta,m.prevHeadYaw,m.headYaw));
    }

    static Gaze read(LivingEntity m,float delta,CompanionMotion.Frame frame,boolean juvenile,float headYaw) {
        // Um retrato do Atlas não recebe ticks. Uma piscada amostrada no
        // instante zero deixaria o exemplar de olhos fechados para sempre.
        if(m.age==0 && m.getWorld().getEntityById(m.getId())!=m)return PORTRAIT;
        int seed=m.getUuid().hashCode()&1023;
        float t=(m.age+delta+seed)*(.93f+(seed%31)*.005f);
        float closed=frame==null?Math.max(blink(t,juvenile?73:107),blink(t+16,281))
                :Math.max(frame.sleep,frame.blink);
        // Fixação, breve olhada para o lado e retorno. A velocidade zera entre os alvos.
        float cycle=t/35,phase=cycle%1;
        float target=(float)Math.floor(cycle),blend=ease(phase*5);
        float x=MathHelper.lerp(blend,MathHelper.sin(target*2.05f),MathHelper.sin((target+1)*2.05f));
        float y=.58f*MathHelper.lerp(blend,MathHelper.cos(target*1.51f),MathHelper.cos((target+1)*1.51f));
        float attention=0;
        var camera=MinecraftClient.getInstance().gameRenderer.getCamera();
        if (camera.isReady()) {
            var eye=camera.getPos();
            var pos=m.getLerpedPos(delta);
            float dx=(float)(eye.x-pos.x),dz=(float)(eye.z-pos.z);
            float dy=(float)(eye.y-pos.y)-(juvenile?m.getHeight()*.69f:m.getStandingEyeHeight());
            float dist=MathHelper.sqrt(dx*dx+dz*dz+dy*dy+.12f);
            float yaw=headYaw*MathHelper.RADIANS_PER_DEGREE;
            float lateral=(-dx*MathHelper.cos(yaw)-dz*MathHelper.sin(yaw))/dist;
            float ahead=(dz*MathHelper.cos(yaw)-dx*MathHelper.sin(yaw))/dist;
            // Sem saltos ao cruzar o limite de atenção ou passar atrás da cabeça.
            attention=ease((9-dist)*.23f)*ease((ahead+.25f)*1.6f);
            float pitch=juvenile?0:m.getPitch(delta)*MathHelper.RADIANS_PER_DEGREE;
            x=MathHelper.lerp(attention*.88f,x,lateral*1.6f);
            y=MathHelper.lerp(attention*.85f,y,-1.52f*(dy/dist+MathHelper.sin(pitch)*ahead));
        }
        if (frame!=null) {
            x+=.26f*frame.look-.24f*frame.lean;
            y+=.16f*frame.sniff;
        }
        float awake=1-ease(closed);
        return new Gaze(MathHelper.clamp(x,-1,1)*awake,MathHelper.clamp(y,-1,1)*awake,
            MathHelper.clamp(closed,0,1),attention*awake);
    }
}
