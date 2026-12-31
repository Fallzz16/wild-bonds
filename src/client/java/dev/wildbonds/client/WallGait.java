package dev.wildbonds.client;

import dev.wildbonds.persistence.Mutation;
import dev.wildbonds.client.SpiderSurfaces.Anchor;
import dev.wildbonds.mount.WallPose;
import dev.wildbonds.persistence.IronSpider;
import java.util.WeakHashMap;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.*;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/** Apoios no mundo. A orientação aplicada ao corpo é também a usada para resolver cada pata. */
public final class WallGait {
    private static final boolean ENABLED = !FabricLoader.getInstance().isModLoaded("nyfsspiders");
    private static final WeakHashMap<MobEntity,WallGait> STATES = new WeakHashMap<>();
    private static final Vec3d UP = new Vec3d(0,1,0);
    private static final double UPPER = .545, LOWER = .715, REACH=UPPER+LOWER+.045;
    private static final Vec3d[] HIPS = new Vec3d[8], REST = new Vec3d[8];
    private static final Vec3d[] FIN_HIPS=new Vec3d[8], FIN_REST=new Vec3d[8];
    private static final Vec3d[] HEAVY_HIPS=new Vec3d[8], HEAVY_REST=new Vec3d[8];
    static {
        for (int i=0;i<8;i++) {
            double side = (i&1)==0 ? -1 : 1;
            double pair = i/2-1.5;
            FIN_HIPS[i]=new Vec3d(side*.24,.266,-pair*.225-.038);
            FIN_REST[i]=new Vec3d(side*(Math.abs(pair)>1?.89:1.09),0,-pair*.59-.038);
            HIPS[i] = new Vec3d(side*.204, .5635, pair*.074-.03125);
            REST[i] = new Vec3d(side*(Math.abs(pair)>1 ? .835 : 1.055),0,pair*.496-.03125);
            HEAVY_HIPS[i]=new Vec3d(side*.36,.546,pair*.205);
            HEAVY_REST[i]=new Vec3d(side*(Math.abs(pair)>1 ? 1.02 : 1.28),0,pair*.71);
        }
    }

    public static boolean mutant(SpiderEntity m) {
        return ENABLED && (IronSpider.is(m) || Mutation.of(m)!=null) && !m.isBaby() && !m.isInvisible();
    }

    public static boolean enabled(SpiderEntity m) {
        return ENABLED && (m.getType()==EntityType.SPIDER || m.getType()==EntityType.CAVE_SPIDER)
            && (m.isAlive() || mutant(m)) && !m.isBaby() && !m.isInvisible();
    }

    // O renderizador da aranha das cavernas aplica mais uma escala, depois de setupTransforms.
    private static double scale(MobEntity m) {
        return m.getScale()*(m.getType()==EntityType.CAVE_SPIDER ? .7 : 1);
    }

    public record NaturalPose(Vec3d offset,Quaternionf rotation) {
        NaturalPose blend(NaturalPose b,float t) {
            return new NaturalPose(offset.lerp(b.offset,t),new Quaternionf(rotation).slerp(b.rotation,t));
        }
        static NaturalPose flat(float yaw) {
            return new NaturalPose(Vec3d.ZERO,new Quaternionf().rotationY((float)Math.toRadians(-yaw)));
        }
    }

    public static NaturalPose natural(SpiderEntity m,float delta) {
        if (!enabled(m) || m.hasPassengers() || m.hasVehicle()) return null;
        return sample(m).visual(delta);
    }

    private NaturalPose visual(float delta) {
        return current==null ? null : previous.blend(current,MathHelper.clamp(delta,0,1));
    }

    private record Frame(Vec3d base, Vec3d left, Vec3d up, Vec3d forward, double scale) {
        static Frame of(MobEntity m,float delta,NaturalPose visual) {
            Vec3d pos=m.getLerpedPos(delta);
            WallPose.History h=WallPose.history(m);
            Quaternionf q;
            if (h!=null) {
                pos=pos.add(h.previous().point(m,0).lerp(h.current().point(m,0),delta));
                q=WallView.surface(h,delta);
            } else if (visual!=null) {
                pos=pos.add(visual.offset);
                q=visual.rotation;
            } else {
                float yaw=MathHelper.lerpAngleDegrees(delta,m.prevBodyYaw,m.bodyYaw);
                q=new Quaternionf().rotationY((float)Math.toRadians(-yaw));
            }
            return new Frame(pos,new Vec3d(q.transform(new Vector3f(1,0,0))),
                new Vec3d(q.transform(new Vector3f(0,1,0))),new Vec3d(q.transform(new Vector3f(0,0,1))),
                WallGait.scale(m));
        }
        Vec3d point(Vec3d local) {
            return base.add(left.multiply(local.x*scale)).add(up.multiply(local.y*scale)).add(forward.multiply(local.z*scale));
        }
        Vec3d axes(Vec3d v) { return new Vec3d(v.dotProduct(left),v.dotProduct(up),v.dotProduct(forward)); }
        Vec3d local(Vec3d point) { return axes(point.subtract(base)).multiply(1/scale); }
    }

    private static final class Foot {
        Anchor from,contact,candidate;
        Vec3d release;
        double folded,oldFolded;
        void load(Frame last,Anchor old,boolean reset) {
            double goal=contact==null?1:0;
            if(reset) { release=null; oldFolded=folded=goal; return; }
            if(contact==null && old!=null)release=last.local(old.tip());
            oldFolded=folded;
            folded+=Math.clamp(goal-folded,-.5,.34);
            if(folded==1 && oldFolded==1)release=null;
        }
        int start,duration;
        boolean swinging(int tick) { return from!=null && tick<start+duration; }
        void plant(Anchor target) {
            from=null;
            contact=target;
            candidate=null;
        }
        void step(int tick,int ticks) {
            from=contact;
            contact=candidate;
            candidate=null;
            start=tick;
            duration=ticks;
        }
    }

    record Chain(Vec3d hip,Vec3d knee,Vec3d ankle,Vec3d tip) {}
    private final Foot[] feet=new Foot[8];
    private Vec3d[] hips=HIPS,rest=REST;
    private final SpiderSurfaces surfaces=new SpiderSurfaces();
    private Frame last;
    private NaturalPose previous,current;
    private Direction wall;
    private int age=-1,nextStep,nextGroup,leaving;
    private double oldLoadX,oldLoadZ,loadX,loadZ;
    private final Anchor[] former=new Anchor[8];
    private boolean sampled;
    private WallGait() { for (int i=0;i<8;i++) feet[i]=new Foot(); }
    private static int group(int i) { return (i/2+i)&1; }

    // As aranhas livres usam a escalada nativa. A rotação só afeta o desenho, nunca a IA ou a colisão.
    private void orient(SpiderEntity m,boolean reset) {
        if (m.hasPassengers() || m.hasVehicle() || reset) {
            previous=current=null;
            wall=null;
            leaving=0;
            if (m.hasPassengers() || m.hasVehicle()) return;
        }
        SpiderSurfaces.Wall face=null;
        if (m.isClimbingWall() && !m.isOnGround() && !m.isTouchingWater() && !m.isInLava()) {
            surfaces.read(m,m.getPos().add(0,m.getHeight()*.55,0),scale(m));
            sampled=true;
            face=surfaces.wall(m,wall);
        }
        if (face!=null) {
            wall=face.into();
            var offset=Vec3d.of(wall.getVector()).multiply(face.distance()).add(0,m.getHeight()*.75,0);
            var q=new Quaternionf().rotationY((float)Math.toRadians(-wall.asRotation())).rotateX(-(float)Math.PI/2);
            var target=new NaturalPose(offset,q);
            previous=current!=null ? current : reset ? target : NaturalPose.flat(m.prevBodyYaw);
            current=previous.blend(target,reset ? 1f : .55f);
            leaving=3;
        } else if (leaving>0) {
            previous=current;
            current=previous.blend(NaturalPose.flat(m.bodyYaw),1f/leaving--);
        } else {
            wall=null;
            current=previous=null;
        }
    }

    private void update(MobEntity m) {
        int tick=m.age,elapsed=tick-age;
        sampled=false;
        boolean heavy=m instanceof SpiderEntity spider && mutant(spider);
        boolean fins=Mutation.abissal(m);
        boolean reset=last==null || elapsed<=0 || elapsed>4 || Math.abs(last.scale-scale(m))>.01
            || heavy!=(hips==HEAVY_HIPS);
        hips=fins?FIN_HIPS:heavy ? HEAVY_HIPS : HIPS;
        rest=fins?FIN_REST:heavy ? HEAVY_REST : REST;
        if (m instanceof SpiderEntity spider) orient(spider,reset);
        Frame f=Frame.of(m,1,current);
        reset=reset || f.base.squaredDistanceTo(last.base)>2.25*f.scale*f.scale;
        Vec3d motion=reset ? Vec3d.ZERO : f.base.subtract(last.base).multiply(1.0/elapsed);
        Vec3d planar=motion.subtract(f.up.multiply(motion.dotProduct(f.up)));
        double speed=planar.length()/f.scale;
        Vec3d lead=planar.multiply(Math.min(1.85,.24/Math.max(speed,.0001)));
        boolean turning=!reset && f.up.dotProduct(last.up)<.99;
        boolean still=!reset && motion.lengthSquared()<1e-8 && f.forward.dotProduct(last.forward)>.99999
            && f.up.dotProduct(last.up)>.99999;
        int duration=speed>.085 || turning ? 2 : 3;
        if (reset) { nextStep=tick; nextGroup=0; }
        int want=0;
        for (int i=0;i<8;i++) {
            Foot foot=feet[i];
            Anchor old=foot.contact;
            former[i]=old;
            Vec3d hip=f.point(hips[i]),ideal=f.point(rest[i]);
            boolean valid=!reset && old!=null && old.intact(m) && old.normal().dotProduct(f.up)>-.01
                && hip.subtract(old.tip()).dotProduct(old.normal())>0
                && old.tip().squaredDistanceTo(hip)<REACH*REACH*f.scale*f.scale;
            if (valid && foot.swinging(tick) && foot.from.intact(m)
                    && foot.from.tip().squaredDistanceTo(hip)<1.8*f.scale*f.scale) continue;
            foot.from=null;
            if (valid && !turning && (tick<nextStep || old.tip().squaredDistanceTo(ideal)<.025*f.scale*f.scale)) continue;
            if (still && valid && tick>nextStep && (tick+m.getId())%6!=0) continue;
            if (!sampled) {
                surfaces.read(m,f.base.add(f.up.multiply(.55*f.scale)),f.scale);
                sampled=true;
            }
            Anchor hit=surfaces.support(hip,ideal.add(lead),f.up,f.scale,REACH*f.scale);
            if (!valid) {
                // Perda de apoio, teleporte ou bloco removido. Não arraste a ponta pelo vazio.
                foot.plant(hit);
            } else if (hit!=null && old.tip().squaredDistanceTo(hit.tip())>.006*f.scale*f.scale) {
                foot.candidate=hit;
                want|=1<<i;
            }
        }
        if (want!=0) {
            boolean preferred=false;
            for (int i=0;i<8;i++) if ((want&(1<<i))!=0 && group(i)==nextGroup) preferred=true;
            int moving=preferred ? nextGroup : 1-nextGroup;
            for (int i=0;i<8;i++) if ((want&(1<<i))!=0 && group(i)==moving) feet[i].step(tick,duration);
            nextGroup=1-moving;
            nextStep=tick+duration;
        }
        // A carga passa para as juntas opostas sem arrastar a ponta nem girar o piloto.
        double x=0,z=0;
        int count=0;
        for(int i=0;i<8;i++) {
            feet[i].load(last,former[i],reset);
            if(feet[i].contact==null)continue;
            x+=Math.signum(rest[i].x);z+=Math.signum(rest[i].z);count++;
        }
        oldLoadX=reset?0:loadX;oldLoadZ=reset?0:loadZ;
        loadX=oldLoadX*.66+.34*x/Math.max(1,count);
        loadZ=oldLoadZ*.66+.34*z/Math.max(1,count);
        age=tick;
        last=f;
    }

    static WallGait sample(MobEntity m) {
        var gait=STATES.computeIfAbsent(m,unused->new WallGait());
        if (gait.age!=m.age) gait.update(m);
        return gait;
    }

    void pose(MobEntity m,float delta,Chain[] output) {
        Frame f=Frame.of(m,delta,visual(delta));
        var motion=CompanionMotion.current(m);
        var epic=EpicPose.of(m,delta);
        double correction=motion==null?0:motion.spiderDrop/16;
        float settle=motion==null?0:motion.sit*.41f+motion.down*.59f;
        for (int i=0;i<8;i++) {
            Foot foot=feet[i];
            float foldMix=MotionStyle.ease((float)MathHelper.lerp(delta,foot.oldFolded,foot.folded));
            Vec3d tucked=null;
            if(foldMix>0 || foot.contact==null)tucked=rest[i].multiply(.77,1,.85).add(0,.225,0);
            if (foot.contact==null) {
                var tip=foot.release==null?tucked:foot.release.lerp(tucked,foldMix);
                output[i]=solve(i,tip,UP,0,0);
                continue;
            }
            Vec3d target=foot.contact.tip(),normal=foot.contact.normal();
            double flex=0;
            if (foot.swinging(age)) {
                double t=Math.clamp((age-foot.start+delta)/foot.duration,0,1);
                double eased=t*t*(3-2*t);
                target=foot.from.slide(foot.contact,eased);
                normal=foot.from.normal().lerp(normal,eased).normalize();
                flex=16*t*t*(1-t)*(1-t);
            }
            // A onda só desloca o polo de dobra. A ponta segue exatamente o mesmo apoio.
            double fold=settle+.19*(Math.signum(rest[i].x)*MathHelper.lerp(delta,oldLoadX,loadX)
                +Math.signum(rest[i].z)*MathHelper.lerp(delta,oldLoadZ,loadZ));
            if (motion!=null && (motion.kneeWave!=0 || motion.kneeBias!=0)) {
                double offset=(i/2)*.94+(i%2)*Math.PI;
                fold=Math.clamp(fold+motion.kneeBias+motion.kneeWave*Math.sin(motion.kneePhase-offset),-.46,1.32);
            }
            var tip=f.local(target).add(0,correction,0);
            if(i>=6 && epic.fore>0){
                double side=(i&1)==0?-1:1;
                var grab=Mutation.of(m)==Mutation.CABRANHA;
                float closed=grab?dev.wildbonds.mount.EpicTiming.ease(dev.wildbonds.persistence.Powers.splash(m,delta),0,3):0;
                tip=tip.lerp(new Vec3d(side*(grab?.71-.45*closed:.65),grab?.62-.18*closed:.59,grab?1.14+.24*closed:.87),epic.fore);
            }
            if(foldMix>0)tip=tip.lerp(tucked,foldMix);
            output[i]=solve(i,tip,f.axes(normal),flex,fold);
        }
    }

    // A articulação absorve a flexão do passo. A ponta permanece na superfície mesmo no limite da IK.
    private Chain solve(int index,Vec3d tip,Vec3d normal,double flex,double settle) {
        Vec3d hip=hips[index];
        Vec3d radial=rest[index].subtract(hip).multiply(1,0,1).normalize();
        Vec3d toe=normal.multiply(.116+.075*flex).subtract(radial.multiply(.044));
        Vec3d axis=tip.add(toe).subtract(hip);
        double distance=Math.clamp(axis.length(),LOWER-UPPER+.002,LOWER+UPPER-.002);
        axis=axis.lengthSquared()<1e-9 ? radial : axis.normalize();
        Vec3d ankle=hip.add(axis.multiply(distance));
        Vec3d pole=UP.multiply(1-.66*settle).add(radial.multiply(.58+.83*settle))
            .add(normal.multiply(.45+.32*flex-.36*settle));
        Vec3d bend=pole.subtract(axis.multiply(axis.dotProduct(pole)));
        if (bend.lengthSquared()<1e-7) bend=axis.crossProduct(new Vec3d(0,0,1));
        double along=(UPPER*UPPER-LOWER*LOWER+distance*distance)/(2*distance);
        double height=Math.sqrt(Math.max(0,UPPER*UPPER-along*along));
        Vec3d knee=hip.add(axis.multiply(along)).add(bend.normalize().multiply(height));
        return new Chain(hip,knee,ankle,tip);
    }
}
