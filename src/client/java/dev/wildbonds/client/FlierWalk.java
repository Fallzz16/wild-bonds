package dev.wildbonds.client;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.*;
import net.minecraft.util.math.*;
import org.joml.Vector3f;

/** Ciclo de solo em unidades da escultura (24 por altura do animal). */
final class FlierWalk {
    private final boolean bee, bat, bird;
    private final LimbMesh[] legs;
    private final double[] floor = new double[6], oldFloor = new double[6];
    private final Vector3f right = new Vector3f(1,0,0), forward = new Vector3f(0,0,1);
    private int tick = -100;
    private double clock, previous, along, across, lastAlong, lastAcross;
    private double effort, lastEffort, contact, lastContact;
    private double phase, motion, reach, drift, ground, hop, bounce, shift, compress;
    private double toe;
    private double strideSpan, lastSpan, distance;

    FlierWalk(MobEntity mob) {
        bee = mob instanceof BeeEntity;
        bat = mob instanceof BatEntity;
        bird = mob instanceof ParrotEntity;
        legs = new LimbMesh[bee ? 6 : bird || bat ? 2 : 0];
    }

    private static double smooth(double t) {
        t = Math.clamp(t,0,1);
        return t*t*(3-2*t);
    }

    private static double arc(double t) {
        t = Math.clamp(t,0,1);
        return 16*t*t*(1-t)*(1-t);
    }

    private void advance(MobEntity m, boolean supported) {
        if (tick == m.age) return;
        boolean fresh = m.age-tick>3 || m.age<tick;
        tick = m.age;
        double size = m.getHeight()/24.0;
        double yaw = Math.toRadians(m.bodyYaw);
        double cos = Math.cos(yaw), sin = Math.sin(yaw);
        double dx = (m.getX()-m.prevX)/size, dz = (m.getZ()-m.prevZ)/size;
        double speed = Math.hypot(dx,dz);
        if (!supported || speed>18 || speed<.035) speed=0;
        double span = bee ? 8.6 : bat ? 13 : 15;
        lastSpan=strideSpan;
        double targetSpan=Math.clamp(speed/.215,span,bee ? 16 : 21);
        if (fresh) lastSpan=strideSpan=targetSpan;
        strideSpan+=(targetSpan-strideSpan)*.52;
        double rate = Math.min(.215,speed/strideSpan);
        double strength = smooth(speed/(bee ? .96 : 1.45));
        previous = clock;
        lastContact = contact;
        lastEffort = effort;
        lastAcross = across;
        lastAlong = along;
        if (fresh) {
            contact = lastContact = supported ? 1 : 0;
            lastEffort = effort = lastAlong = along = lastAcross = across = 0;
        }
        contact += ((supported ? 1 : 0)-contact)*.48;
        effort += (strength-effort)*(strength>effort ? .55 : .38);
        if (speed>0) {
            along += ((dz*cos-dx*sin)/speed-along)*.68;
            across += ((dx*cos+dz*sin)/speed-across)*.68;
        }
        if (effort>.002) clock += Math.max(.05,rate);
        if (legs.length==0 || !supported) return;
        for (int i=0;i<legs.length;i++) {
            double x = (i%2==0 ? -1 : 1)*(bee?7.41:bird?2.24:2.66)*size;
            double z = (bee?3.35-3.29*(i/2):0)*size;
            double height = surface(m,m.getX()+x*cos-z*sin,m.getZ()+z*cos+x*sin,size);
            oldFloor[i] = fresh ? height : floor[i];
            floor[i] += (height-floor[i])*(fresh ? 1 : .64);
        }
    }

    private static double surface(MobEntity m,double x,double z,double size) {
        var world=m.getWorld();
        var pos=BlockPos.ofFloored(x,m.getY()+4*size,z);
        if (!world.isChunkLoaded(pos)) return 0;
        for (int i=0;i<3;i++,pos=pos.down()) {
            var shape=world.getBlockState(pos).getCollisionShape(world,pos);
            if (shape.isEmpty()) continue;
            double y=shape.getEndingCoord(Direction.Axis.Y,z-pos.getZ(),x-pos.getX())+pos.getY();
            if (Double.isFinite(y) && Math.abs(y-m.getY())<=4*size)
                return (y-m.getY())/size;
        }
        return 1.55;
    }

    void sample(MobEntity m,float delta,boolean supported,float awake,float free,FlierGestures.Frame f) {
        advance(m,supported);
        phase=MathHelper.lerp(delta,previous,clock);
        distance=MathHelper.lerp(delta,lastSpan,strideSpan);
        ground=MathHelper.lerp(delta,lastContact,contact)*awake;
        motion=ground*MathHelper.lerp(delta,lastEffort,effort);
        reach=MathHelper.lerp(delta,lastAlong,along);
        drift=MathHelper.lerp(delta,lastAcross,across);
        double wave=phase*Math.PI*2;
        double step=2*phase-Math.floor(2*phase);
        double rise=arc((step-.32)/.63);
        double load=arc(step/.32);
        double sway=Math.sin(wave)*motion;
        double room=.27+.73*free;
        hop=rise*motion;
        shift=0;
        compress=0;
        if (bird || bat) {
            compress=load*motion*(bird ? .66 : .85)*room;
            bounce=hop*(bird ? 1.55 : 1.05)*room-compress;
            shift=sway*(bat ? .45 : .30)*room;
            f.nod+=(load*motion-hop)*(bird ? 7 : 4);
            f.reach+=motion*(.34*Math.sin(2*wave)-.19);
            f.trail+=hop*(bird ? 10 : 6)-compress*6;
            f.fan+=hop*7;
            f.ears+=sway*5;
        } else if (bee) {
            bounce=-1.20*ground*free+.17*Math.cos(2*wave)*motion*room;
            shift=.19*sway*room;
            f.ears+=6*sway;
            f.trail-=motion*3;
        } else {
            double time=m.age+delta;
            bounce=ground*room*(1.55+.32*Math.sin(time*.142))+.24*motion*Math.sin(wave);
            f.stride+=sway*12;
            f.limbs+=motion*10;
            f.curl+=motion*8;
            f.nod+=motion*2*Math.sin(wave-.8);
            f.trail+=motion*9;
            f.halo+=free*ground*.15*Math.sin(time*.142-.7);
        }
        for (int i=0;i<legs.length;i++)
            heights[i]=MathHelper.lerp(delta,oldFloor[i],floor[i]);
    }

    private final double[] heights=new double[6];

    void move(MatrixStack s) { s.translate(shift,bounce,0); }
    double wing(int side) {
        if (bee) return 0;
        if (bird || bat) return hop*(bat ? 18 : 9)-compress*4+side*shift*6;
        return ground*3+motion*3*Math.sin(phase*Math.PI*2-.4);
    }
    double curl() { return toe; }
    double movement() { return motion; }
    double support() { return bee ? ground : motion; }

    VertexConsumer foot(MatrixStack s,VertexConsumer original,int side,int row,float hip) {
        toe=0;
        double weight=support();
        if (weight<.002) return original;
        int i=2*row+(side>0 ? 1 : 0);
        if (legs[i]==null) legs[i]=new LimbMesh();
        // Dois tripés alternados na mamangava. Nas aves e morcegos o pé
        // de trás alcança o da frente no trecho suspenso do salto.
        double p=phase+(side>0 ? .5 : 0)+(row==1 ? .5 : 0);
        p-=Math.floor(p);
        double duty=bee ? 4.73/distance : (bat ? 6.37 : 7.35)/distance;
        double u=(p-duty)/(1-duty);
        double lift=arc(u);
        double path=duty*.5-p+smooth(u);
        double strength=bee ? MathHelper.clamp(motion/weight,0,1) : 1;
        double stride=path*distance*strength;
        double x=side*(stride*drift-shift/weight);
        double z=stride*reach;
        double rise=bee ? heights[i]+1.55*lift*strength-bounce/weight
                        : heights[i]+lift*(bat ? 1.15 : 1.65)+(compress+.36*hop)/weight;
        double rest=bee ? 6.08 : 7.78;
        double bottom=-hip+rise;
        double bend=bee ? 0 : (bat ? -.75 : .95)*lift;
        toe=bee ? 0 : weight*(18*lift+6*hop);
        var matrix=s.peek().getPositionMatrix();
        var knee=new Vec3d(.58*x+(bee ? .68*lift*strength : 0),bottom*.46,z*.43+bend);
        var heel=new Vec3d(x,bottom+rest*.18,z);
        return legs[i].prepare(original,matrix,matrix,Vec3d.ZERO,Vec3d.ZERO,knee,heel,
            new Vec3d(x,bottom,z),right,forward,0,(float)-rest,0,0,.46f,.82f,(float)weight);
    }
}
