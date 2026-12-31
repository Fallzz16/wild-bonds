package dev.wildbonds.persistence;

import dev.wildbonds.mount.DolphinPose;
import java.util.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.*;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/** Uma instância por uso. Soltar a montaria descarta a lista sem prender entidades. */
public final class SeaHunt {
    public static final int THROW = 32, WAVE = 18, BOOST = 300;
    private final List<MobEntity> caught = new ArrayList<>(10);
    private final Set<UUID> hit = new HashSet<>();
    private Vec3d origin, direction;
    private int recovered;
    private final Set<MobEntity> hurled=new HashSet<>();

    // O orçamento pertence ao vórtice inteiro, inclusive quando várias presas morrem no mesmo tick.
    int consume(int level) {
        int heal=Math.min(1+level,6+level*3-recovered);
        recovered+=Math.max(0,heal);
        return Math.max(0,heal);
    }

    private static List<MobEntity> nearby(ServerPlayerEntity p, MobEntity m, Vec3d at, double radius, int cap) {
        return m.getWorld().getEntitiesByClass(MobEntity.class,new Box(at,at).expand(radius),
            a -> Powers.enemy(p,m,a) && a.isTouchingWater() && a.getBoundingBox().squaredMagnitude(at)<=radius*radius)
            .stream().sorted(Comparator.comparingDouble(a->a.squaredDistanceTo(at)))
            .filter(m::canSee).limit(cap).toList();
    }

    private static void move(MobEntity target, Vec3d speed) {
        target.setVelocity(speed);
        target.velocityDirty=true;
    }

    private static Vec3d limited(Vec3d v,double max) {
        return v.lengthSquared()>max*max ? v.normalize().multiply(max) : v;
    }

    private static Vec3d center(MobEntity m) {
        return m.getPos().add(0,m.getHeight()*.5,0);
    }

    private static Quaternionf orientation(MobEntity m) {
        var q=DolphinPose.at(m,1);
        return q==null ? DolphinPose.level(m.getYaw()).rotateX(m.getPitch()*DolphinPose.RAD) : q;
    }

    // A malha e o servidor dobram as mesmas juntas. Quatro patas e uma haste de cada lado.
    public record Grip(float yaw,float lift,float elbow,float wrist,float hook) {}
    public static Grip grip(int arm,float t) {
        float u=MathHelper.clamp((t-20)/11,0,1);
        float gather=u*u*(3-2*u);
        float recoil=MathHelper.clamp(1-Math.abs(t-THROW-2)/5,0,1);
        if (arm==4) return new Grip(.46f-.49f*gather,.5f-.34f*gather,-.38f-.25f*recoil,.17f,0);
        return new Grip((.74f+.53f*arm)*(1-gather)-.18f*gather,
            -.5f+.22f*gather,1.02f-.58f*gather-.25f*recoil,.62f-.45f*gather,.91f-.96f*recoil);
    }

    private static Vec3d claw(MobEntity m,Quaternionf pose,int slot,int t) {
        int arm=slot/2, s=(slot&1)==0 ? 1 : -1;
        var g=grip(arm,t);
        boolean stalk=arm==4;
        float x=stalk ? 3.8f : 4.21f+Math.min(arm,1);
        float y=stalk ? 2.76f : 2.47f;
        float z=stalk ? 11.21f : 9.25f-arm*3.22f;
        float pitch=stalk ? 0 : .08f;
        float reach=0;
        for(int i=0;i<(stalk?3:5);i++) {
            float len;
            if(stalk) {
                pitch+=i==0?g.lift:i==1?g.elbow:g.wrist;
                len=i==2?4:5.84f;
            } else {
                pitch+=switch(i){case 1->g.lift;case 2->g.elbow;case 3->g.wrist;case 4->g.hook;default->0;};
                len=(1-.055f*arm)*switch(i){case 0->4.7f;case 1->7.34f;case 2->8.32f;case 3->5.12f;default->3f;};
            }
            reach+=len*MathHelper.cos(pitch);
            y+=len*MathHelper.sin(pitch);
        }
        x+=reach*MathHelper.sin(g.yaw);
        z+=reach*MathHelper.cos(g.yaw);
        return center(m).add(new Vec3d(pose.transform(new Vector3f(s*x,-y-1.1f,z).mul(m.getScale()/16))));
    }

    boolean occupied(){return caught.stream().anyMatch(Objects::nonNull);}
    void squid(ServerPlayerEntity p,MobEntity m,int t,int level) {
        if(t<THROW) {
            var q=orientation(m);
            if(caught.isEmpty()) for(int i=0;i<10;i++)caught.add(null);
            if(t<=11 && m.age%3==0){
                var facing=DolphinPose.forward(q);
                var mouth=center(m).add(facing.multiply(m.getScale()*1.24));
                for(var a:nearby(p,m,mouth,3.8,12)){
                    if(caught.contains(a)||center(a).subtract(center(m)).dotProduct(facing)<0)continue;
                    int slot=-1;double distance=Double.MAX_VALUE;
                    for(int i=0;i<10;i++)if(i!=8 && caught.get(i)==null){
                        double d=claw(m,q,i,t).squaredDistanceTo(center(a));
                        if(d<distance){slot=i;distance=d;}
                    }
                    if(slot>=0)caught.set(slot,a);
                }
            }
            int mask=0;
            for(int i=0;i<caught.size();i++) {
                var a=caught.get(i);
                if(a==null) continue;
                if(!Powers.enemy(p,m,a) || a.squaredDistanceTo(m)>400 || !m.canSee(a)) {
                    caught.set(i,null);
                    continue;
                }
                mask|=1<<i;
                Vec3d tip=claw(m,q,i,t);
                move(a,limited(tip.subtract(center(a)).multiply(.65).add(m.getVelocity()),2.2));
            }
            Powers.grips(m,mask);
            return;
        }
        if(origin==null) {
            origin=center(m);
            direction=DolphinPose.forward(orientation(m));
            // As presas já estão no alcance da crista, mesmo quando o impulso as tira da água.
            for(var a:caught) if(a!=null && Powers.enemy(p,m,a) && m.canSee(a)
                    && a.squaredDistanceTo(m)<144
                    && hit.add(a.getUuid())) {
                a.damage(p.getDamageSources().playerAttack(p),17+3*level);
                hurled.add(a);
                move(a,direction.multiply(2.7+.16*level).add(0,.28,0));
            }
            caught.clear();
        }
        int k=t-THROW;
        if(k>0)hurled.removeIf(a->{
            if(!Powers.enemy(p,m,a))return true;
            if(a.horizontalCollision || a.verticalCollision || a.isOnGround()){
                var impact=center(a);
                Powers.particles(p,ParticleTypes.EXPLOSION,impact,2,.32);
                a.playSound(net.minecraft.sound.SoundEvents.ENTITY_GENERIC_EXPLODE.value(),.8f,.84f);
                for(var foe:nearby(p,m,impact,2.5,4))if(hit.add(foe.getUuid()))
                    foe.damage(p.getDamageSources().playerAttack(p),5+level);
                return true;
            }
            if(k>=WAVE)return true;
            if(a.isTouchingWater())move(a,direction.multiply(2.4+.09*level));
            return false;
        });
        if(k>=WAVE) return;
        Vec3d front=origin.add(direction.multiply(2+k*1.08));
        double radius=3.1+k*.19;
        Vec3d axis=perpendicular(direction);
        Vec3d up=direction.crossProduct(axis);
        for(int i=0;i<18;i++) {
            double a=i*Math.PI/9;
            Powers.particles(p,ParticleTypes.BUBBLE_COLUMN_UP,front.add(axis.multiply(radius*Math.cos(a)))
                .add(up.multiply(radius*Math.sin(a))),2,.13);
        }
        for(var a:nearby(p,m,front,radius,32)) {
            Vec3d pos=center(a);
            if(pos.subtract(origin).dotProduct(direction)<0 || Math.abs(pos.subtract(front).dotProduct(direction))>2.2
                    || !hit.add(a.getUuid())) continue;
            a.damage(p.getDamageSources().playerAttack(p),12+2*level);
            move(a,direction.multiply(2.5).add(0,.35,0));
        }
    }

    private static Vec3d perpendicular(Vec3d v) {
        return v.crossProduct(Math.abs(v.y)>.95 ? new Vec3d(1,0,0) : new Vec3d(0,1,0)).normalize();
    }

    void shark(ServerPlayerEntity p,MobEntity m,int t,int level) {
        Vec3d forward=DolphinPose.forward(orientation(m));
        Vec3d mouth=center(m).add(forward.multiply(m.getScale()*1.72));
        Vec3d right=perpendicular(forward);
        Vec3d up=forward.crossProduct(right);
        for(int i=0;i<3;i++) {
            double angle=t*.61+i*2.094;
            for(int j=0;j<4;j++) {
                double r=.65+j*1.03;
                Vec3d point=mouth.add(forward.multiply(j*1.32)).add(right.multiply(r*Math.cos(angle+j)))
                    .add(up.multiply(r*Math.sin(angle+j)));
                Powers.particles(p,ParticleTypes.BUBBLE,point,2,.1);
            }
        }
        for(var a:nearby(p,m,mouth,6+level,6+level)) {
            Vec3d offset=mouth.subtract(center(a));
            if(offset.dotProduct(forward)>3.5) continue;
            // A abertura acompanha o porte da boca. Preserva 1,80 bloco no tamanho original.
            double biteRadius=m.getScale()*.5;
            if(a.getBoundingBox().squaredMagnitude(mouth)<biteRadius*biteRadius) {
                if(t%12==0 && a.damage(p.getDamageSources().playerAttack(p),7+level*2) && !a.isAlive()) {
                    int heal=consume(level);
                    if(heal==0) continue;
                    m.heal(heal);
                    Powers.particles(p,ParticleTypes.HEART,m.getEyePos(),3,.48);
                    continue;
                }
            }
            Vec3d swirl=forward.crossProduct(offset).multiply(.18);
            move(a,limited(offset.multiply(.62).add(swirl).add(m.getVelocity()),3.15));
        }
    }
}
