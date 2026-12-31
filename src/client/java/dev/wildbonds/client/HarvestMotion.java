package dev.wildbonds.client;

import dev.wildbonds.persistence.SharedRide;

import dev.wildbonds.persistence.Powers;

import dev.wildbonds.client.mixin.AnimalParts;
import dev.wildbonds.mount.HarvestPose;
import dev.wildbonds.persistence.Mutation;
import dev.wildbonds.persistence.BondGrowth;
import dev.wildbonds.persistence.GrowthCurve;
import dev.wildbonds.network.MountAction.Strike;
import net.minecraft.util.math.Vec3d;
import java.util.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.MathHelper;

/** A mesma batida anima o modelo externo e a parte vista pelo piloto. */
public final class HarvestMotion {
    private static final Map<MobEntity,Stroke> STROKES=new WeakHashMap<>();
    private static final class Stroke {
        int right=-100, left=-100, rider;
        boolean nextLeft;
        Vec3d target;
        int windup;
    }

    public static MobEntity view(Entity rider) {
        if (rider==null || !(rider.getVehicle() instanceof MobEntity m) || !rider.isAlive() || !m.isAlive()) return null;
        var c=MinecraftClient.getInstance();
        return rider==c.player && c.getCameraEntity()==rider && c.options.getPerspective().isFirstPerson()
            && !rider.isSpectator() && !FerrabrasView.boarding(m)
            && (HarvestPose.controls(rider,m) || FerrabrasView.piloting(rider,m)) ? m : null;
    }

    public static boolean inside(MobEntity m) {
        if (!m.hasPassengers()) return false;
        var c=MinecraftClient.getInstance();
        var p=c.player;
        if (p==null || p.getVehicle()!=m || c.getCameraEntity()!=p || !c.options.getPerspective().isFirstPerson()
                || p.isSpectator() || !p.isAlive() || !m.isAlive()) return false;
        if (view(p)==m) {
            if (Mutation.of(m)==Mutation.FERRABRAS) FerrabrasModel.inside(m);
            return true;
        }
        // O corpo crescido e suas camadas não devem ocupar a mira do próprio piloto.
        // A câmera permanece no banco, com a rotação e as mãos normais do jogador.
        return SharedRide.pilot(m)==p && BondGrowth.factor(m)>1 && BondGrowth.curve(m)==GrowthCurve.NORMAL;
    }

    static void hit(MobEntity m,Strike strike) {
        if (HarvestPose.of(m)==null || SharedRide.pilot(m)==null) return;
        Stroke s=STROKES.computeIfAbsent(m,ignored -> new Stroke());
        s.rider=SharedRide.pilot(m).getId();
        s.target=strike.point();
        s.windup=Math.clamp(strike.windup(),1,HarvestPose.WINDUP);
        if (s.nextLeft) s.left=m.age; else s.right=m.age;
        s.nextLeft=!s.nextLeft;
    }

    public static float cameraKick(MobEntity m,float delta) {
        return HarvestDisplay.kick(m,delta);
    }

    record Beat(float right,float left,Vec3d target,float breath,float glance) {
        float force() { return Math.abs(left)>Math.abs(right) ? left : right; }
        float sweep() { return right-left; }
    }

    private static float smooth(float t) { return t*t*(3-2*t); }

    private static float pulse(float t,int windup,int duration) {
        if (t<0 || t>=duration) return 0;
        // O pico coincide com o impacto. Um recuo curto prepara o avanço.
        if (t<windup) {
            float u=t/windup;
            if (u<.30f) return -.18f*smooth(u/.30f);
            return -.18f+1.18f*smooth((u-.30f)/.70f);
        }
        return 1-smooth((t-windup)/(duration-windup));
    }

    static Beat beat(MobEntity m,float delta) {
        if (!m.hasPassengers() || !HarvestPose.controls(SharedRide.pilot(m),m)) return null;
        if (Powers.overload(m)) {
            long stamp=Powers.fist(m);
            float elapsed=m.getWorld().getTime()-Math.abs(stamp)+delta;
            float hit=stamp!=0?pulse(elapsed,3,13):0;
            float wind=Powers.winding(m,delta);
            return new Beat(hit-.19f*wind,stamp<0?hit:0,null,.07f*wind,0);
        }
        Stroke s=STROKES.get(m);
        int duration=HarvestPose.of(m).heavy() ? HarvestPose.INTERVAL : HarvestPose.LIGHT_INTERVAL;
        if (s!=null && SharedRide.pilot(m).getId()==s.rider && m.age-Math.max(s.left,s.right)<duration)
            return new Beat(pulse(m.age-s.right+delta,s.windup,duration),
                pulse(m.age-s.left+delta,s.windup,duration),s.target,0,0);
        double dx=m.getX()-m.prevX,dz=m.getZ()-m.prevZ;
        float idle=(float)Math.max(0,1-18*Math.hypot(dx,dz));
        if (s!=null) idle*=MathHelper.clamp((m.age+delta-Math.max(s.left,s.right)-duration)/7f,0,1);
        float t=m.age+delta+m.getId()*3f;
        float breath=idle*MathHelper.sin(t*.113f);
        float glance=idle*MathHelper.sin(t*.053f)*MathHelper.sin(t*.081f);
        return new Beat(0,0,null,breath,glance);
    }

    /** Os modelos de quadrúpedes e os de raiz única expõem as peças de formas diferentes. */
    record Parts(ModelPart head,ModelPart right,ModelPart left,ModelPart neck) {
        private static ModelPart child(ModelPart parent,String name) {
            return parent!=null && parent.hasChild(name) ? parent.getChild(name) : null;
        }
        static Parts read(EntityModel<?> model,HarvestPose type) {
            if (model instanceof SinglePartEntityModel<?> single) {
                var root=single.getPart();
                var neck=child(root,"neck");
                ModelPart parent=switch(type) {
                    case RAVAGER -> neck;
                    case CAMEL -> child(root,"body");
                    default -> root;
                };
                String part=type==HarvestPose.GOLEM ? "arm" : "front_leg";
                return new Parts(child(parent,"head"),child(root,"right_"+part),child(root,"left_"+part),neck);
            }
            if (model instanceof AnimalParts animal) {
                var heads=animal.wildbonds$heads().iterator();
                var head=heads.hasNext()?heads.next():null;
                // QuadrupedEntityModel publica tronco, patas traseiras e então as dianteiras.
                // HoglinEntityModel publica as dianteiras logo após o tronco.
                int front=type==HarvestPose.HOGLIN ? 1 : 3;
                ModelPart right=null,left=null;
                int i=0;
                for (var part:animal.wildbonds$body()) {
                    if (i==front) right=part;
                    if (i++==front+1) { left=part; break; }
                }
                return new Parts(head,right,left,null);
            }
            return null;
        }
    }

    public static final class Pose {
        // Uma pose pode conter outra (lã, sela, armadura). Só devolva a instância
        // ao fim daquele desenho e solte referências aos modelos antes de guardá-la.
        private static final ThreadLocal<ArrayDeque<Pose>> FREE=ThreadLocal.withInitial(ArrayDeque::new);
        private ModelPart[] parts=new ModelPart[24];
        private float[] state=new float[24*6];
        private int count;
        private Pose() {}
        static Pose acquire() {
            var saved=FREE.get().pollFirst();
            return saved==null?new Pose():saved;
        }
        void save(ModelPart part) {
            for(int i=0;i<count;i++) if(parts[i]==part)return;
            if(count==parts.length) {
                parts=Arrays.copyOf(parts,count*2);
                state=Arrays.copyOf(state,count*12);
            }
            int i=count*6;
            parts[count++]=part;
            state[i]=part.pivotX;state[i+1]=part.pivotY;state[i+2]=part.pivotZ;
            state[i+3]=part.pitch;state[i+4]=part.yaw;state[i+5]=part.roll;
        }
        void move(ModelPart part,float pitch,float yaw,float roll,float y,float z) {
            if (part==null) return;
            save(part);
            part.pitch+=pitch;
            part.yaw+=yaw;
            part.roll+=roll;
            part.pivotY+=y;
            part.pivotZ+=z;
        }
        public void restore() {
            while(count>0) {
                var part=parts[--count];
                parts[count]=null;
                int i=count*6;
                part.setPivot(state[i],state[i+1],state[i+2]);
                part.setAngles(state[i+3],state[i+4],state[i+5]);
                part.xScale=part.yScale=part.zScale=1; // Como ModelPart.setTransform em 1.21.1.
            }
            var pool=FREE.get();
            if(pool.size()<8)pool.addFirst(this);
        }
    }

    public static Pose apply(MobEntity m,EntityModel<?> model,float delta) {
        if (!m.hasPassengers()) return null;
        var beat=beat(m,delta);
        if (beat==null) return null;
        HarvestPose type=HarvestPose.of(m);
        var parts=Parts.read(model,type);
        if (parts==null) return null;
        var pose=Pose.acquire();
        float f=beat.force(), side=beat.sweep(), r=beat.right(), l=beat.left();
        if (beat.target()==null) {
            float b=beat.breath(),g=beat.glance();
            if (b==0 && g==0) return null;
            pose.move(parts.head,.032f*b,.082f*g,.014f*g,-.20f*b,0);
            pose.move(parts.neck,.012f*b,0,0,-.15f*b,0);
            pose.move(parts.right,.024f*g,0,.014f*b,0,0);
            pose.move(parts.left,-.024f*g,0,-.014f*b,0,0);
            return pose;
        }
        Vec3d ray=beat.target().subtract(m.getEyePos());
        float aim=MathHelper.clamp((float)-Math.atan2(ray.y,ray.horizontalLength()),-1.05f,1.14f);
        float yaw=(float)Math.toDegrees(Math.atan2(-ray.x,ray.z));
        float turn=MathHelper.clamp(MathHelper.wrapDegrees(yaw-m.bodyYaw),-55f,55f)*MathHelper.RADIANS_PER_DEGREE;
        if (parts.head!=null) {
            pose.move(parts.head,(aim*.48f-parts.head.pitch*.6f)*f,(turn-parts.head.yaw)*f,0,0,0);
        }
        switch (type) {
            case GOLEM -> {
                pose.move(parts.right,(-1.65f+aim*.81f)*r,(turn-.22f)*r,.10f*r,0,-2*r);
                pose.move(parts.left,(-1.65f+aim*.81f)*l,(turn+.22f)*l,-.10f*l,0,-2*l);
                pose.move(parts.head,.12f*f,.09f*side,0,0,0);
            }
            case RAVAGER -> {
                pose.move(parts.neck,.13f*f,0,0,1.2f*f,-6*f);
                pose.move(parts.head,.36f*f,.12f*side,0,0,0);
                pose.move(Parts.child(parts.head,"mouth"),.38f*f,0,0,0,0);
            }
            case HOGLIN -> {
                pose.move(parts.head,-.83f*f,.21f*side,.10f*side,-1.4f*f,-2.8f*f);
                pose.move(parts.right,-.32f*f,0,0,0,0);
                pose.move(parts.left,-.32f*f,0,0,0,0);
            }
            case CAMEL -> {
                pose.move(parts.head,.56f*f,0,0,1.4f*f,0);
                pose.move(parts.right,(-1.08f+aim*.34f)*r,turn*r,.09f*r,-1.3f*r,-1.7f*r);
                pose.move(parts.left,(-1.08f+aim*.34f)*l,turn*l,-.09f*l,-1.3f*l,-1.7f*l);
            }
            case PANDA -> {
                pose.move(parts.right,(-1.45f+aim*.6f)*r,(turn-.48f)*r,.26f*r,-1.8f*r,-2*r);
                pose.move(parts.left,(-1.45f+aim*.6f)*l,(turn+.48f)*l,-.26f*l,-1.8f*l,-2*l);
                pose.move(parts.head,.23f*f,.24f*side,0,0,0);
            }
            case PIG -> pose.move(parts.head,.78f*f,.34f*side,.10f*side,1.8f*f,-1.6f*f);
            case MOOSHROOM -> pose.move(parts.head,.90f*f,.38f*side,.07f*side,2.3f*f,-1.4f*f);
        }
        return pose;
    }
}
