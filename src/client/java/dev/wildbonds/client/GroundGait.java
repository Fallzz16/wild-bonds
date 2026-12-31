package dev.wildbonds.client;

import dev.wildbonds.client.mixin.PartCubes;
import dev.wildbonds.persistence.*;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.util.math.*;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/** Apoios em coordenadas do mundo, independentes da câmera e do FPS. */
public final class GroundGait {
    enum Build {
        FROG(.51,.19,.07,1.8,.08), HOOF(.49,.18,.024,1.62,.084), HORSE(.46,.19,.033,1.78,.105), PAW(.49,.20,.042,1.58,.09),
        HEAVY(.52,.19,.023,1.50,.073), SHORT(.51,.18,.022,1.57,.081), BIPED(.49,.16,.028,1.65,.098),
        FLIPPER(.56,.20,.00,1.14,.05), WEB(.44,.17,.045,1.32,.084);
        final double knee,sole,bend,stride,lift;
        Build(double knee,double sole,double bend,double stride,double lift) {
            this.knee=knee;this.sole=sole;this.bend=bend;this.stride=stride;this.lift=lift;
        }
        static Build of(MobEntity m) {
            String form=Powers.form(m);
            if (ChickenMotion.matches(form))return "vulcao".equals(form)?SHORT:BIPED;
            if (BeeFlight.matches(form)||ParrotFlight.matches(form))return SHORT;
            if ((m instanceof BatEntity||m instanceof ParrotEntity)&&BatFlight.matches(Powers.form(m)))return SHORT;
            var group=GroupStyle.of(form);
            if(group!=null)return switch(group){
                case CAT, OCELOT, FOX, WOLF, PANDA, POLAR_BEAR -> PAW;
                case ARMADILLO, PIG, RABBIT -> SHORT;
                case COW, MOOSHROOM, SHEEP, GOAT -> HOOF;
                case CAMEL, LLAMA, HORSE -> HORSE;
                case SNIFFER, RAVAGER, HOGLIN -> HEAVY;
                case STRIDER -> BIPED;
                case TURTLE -> FLIPPER;
                default -> physicalBuild(m);
            };
            return physicalBuild(m);
        }
        private static Build physicalBuild(MobEntity m) {
            if (m instanceof FrogEntity && Powers.form(m)!=null) return BIPED;
            if (m instanceof SpiderEntity || m instanceof DolphinEntity) return WEB;
            if (m instanceof TurtleEntity) return FLIPPER;
            if (m instanceof IronGolemEntity || m instanceof StriderEntity || m instanceof ZombieEntity) return BIPED;
            if (m instanceof AbstractHorseEntity) return HORSE;
            if (m instanceof PandaEntity || m instanceof PolarBearEntity || m instanceof WolfEntity || m instanceof CatEntity) return PAW;
            if (m instanceof SnifferEntity || m instanceof RavagerEntity || m instanceof HoglinEntity) return HEAVY;
            if (m instanceof FoxEntity || m instanceof OcelotEntity) return PAW;
            if (m instanceof ArmadilloEntity) return SHORT;
            if (m instanceof PigEntity) return SHORT;
            if (m instanceof SheepEntity || m instanceof GoatEntity || m instanceof CowEntity) return HOOF;
            return null;
        }
    }

    private final Stride stride=new Stride();
    private final Foot[] feet=new Foot[8];
    private final WeakReference<MobEntity> owner;
    private final Build build;
    private final MotionStyle style;
    private final boolean leadLeft;
    private final Matrix4f world=new Matrix4f(),inverse=new Matrix4f();
    private final CompanionMotion.Frame frame;
    private Vec3d origin,forward,right;
    private float delta,weight;
    private int serial;
    private double shiftX,shiftZ,oldX,oldZ;
    private boolean active;
    private final Matrix4f local=new Matrix4f();
    private final Vector3f root=new Vector3f(),sideAxis=new Vector3f(),backAxis=new Vector3f();
    float phase(){return (float)(stride.phase%1);}
    float power(){return (float)stride.power;}
    float sprint(){return (float)stride.run;}
    float influence() { return active?weight:0; }

    public static float camera(MobEntity m,float delta,float yaw,boolean lateral) {
        return CompanionMotion.tilt(m,delta,yaw,lateral);
    }

    public static boolean supports(MobEntity m) {
        if (Mutation.of(m)==Mutation.FERRABRAS) return false;
        Build b=Build.of(m);
        if (b==null || b==Build.WEB && !Family.young(m)) return false;
        var player=MinecraftClient.getInstance().player;
        return player!=null && player.squaredDistanceTo(m)<=48*48;
    }

    GroundGait(MobEntity m,CompanionMotion.Frame frame) {
        this.frame=frame;
        style=frame.style;
        leadLeft=(m.getUuid().getLeastSignificantBits()&1L)==0;
        owner=new WeakReference<>(m);
        build=frame.family!=null&&frame.family.leap!=null?Build.FROG:Build.of(m);
        stride.phase=stride.previous=Math.floorMod(m.getUuid().hashCode(),997)/997.0;
        stride.length=Math.clamp(m.getHeight()*.43,.11,1.15);
        stride.cos=Math.cos(Math.toRadians(m.bodyYaw));
        stride.sin=Math.sin(Math.toRadians(m.bodyYaw));
        for(int i=0;i<feet.length;i++) feet[i]=new Foot(i);
    }

    // O plano de apoio é medido nas patas reais, inclusive com o animal parado.
    boolean terrain(MobEntity m) {
        stride.tick(m);
        double sx=0,sz=0,sy=0,xx=0,zz=0,xy=0,zy=0,xz=0;
        int count=0,missing=0;
        double biasX=0,biasZ=0;
        for (var foot:feet) {
            if (m.age-foot.seen>3) continue;
            foot.advance(m);
            double x=foot.lateral,z=foot.along;
            if(!foot.planted) {
                missing++;
                double length=Math.max(.08,Math.hypot(x,z));
                biasX-=x/length;
                biasZ-=z/length;
                continue;
            }
            double y=foot.ground-m.getY();
            sx+=x;sz+=z;sy+=y;xx+=x*x;zz+=z*z;xy+=x*y;zy+=z*y;xz+=x*z;count++;
        }
        oldX=shiftX;oldZ=shiftZ;
        double mass=count>0 && missing>0 && m.isOnGround() && !m.isTouchingWater()
            ? .075*m.getWidth()*(1-.8*frame.ride)/missing:0;
        shiftX+=(mass*biasX-shiftX)*.28;
        shiftZ+=(mass*biasZ-shiftZ)*.28;
        if(count<2) return false;
        // Resolve as duas inclinações juntas quando falta um canto do apoio.
        xx+=.014-sx*sx/count;zz+=.014-sz*sz/count;xz-=sx*sz/count;
        xy-=sx*sy/count;zy-=sz*sy/count;
        double det=xx*zz-xz*xz;
        slope=(float)Math.clamp((xx*zy-xz*xy)/det,-.73,.73);
        bank=(float)Math.clamp((zz*xy-xz*zy)/det,-.69,.69);
        return true;
    }
    float slope,bank;

    void begin(MobEntity m,Matrix4f base,MatrixStack s,float delta) {
        active=false;
        serial++;
        if(base==null || m.isInvisible() || m.hasVehicle() || !m.isAlive() || Family.hold(m)
            || m.isTouchingWater() || m.isInLava() || m.isSleeping()
            || m instanceof TameableEntity pet && pet.isInSittingPose()
            || m instanceof CamelEntity camel && (camel.isChangingPose() || camel.isSitting())
            || m instanceof PandaEntity panda && !panda.isIdle()
            || m instanceof PolarBearEntity bear && bear.isWarning()
            || m instanceof SnifferEntity sniff && sniff.isDiggingOrSearching()
            || m instanceof AbstractHorseEntity horse && horse.isAngry()) return;
        var client=MinecraftClient.getInstance();
        // Um retrato do Atlas não pertence ao mundo. A matriz de GUI não contém um piso.
        if(client.player==null || m.getWorld().getEntityById(m.getId())!=m) return;
        double distance=client.player.squaredDistanceTo(m);
        if(distance>=36*36) return;
        float fade=AnimalRoutine.smooth((float)(36-Math.sqrt(distance))/12);
        float free=frame.family!=null?1-frame.sit:(1-frame.sit)*(1-frame.action.stretch)*(1-frame.action.attack);
        if(frame.routine!=null) free*=1-frame.routine.activity();
        weight=fade*free*(1-Math.min(1,Math.abs(frame.press)));
        if(weight<.002f) return;
        this.delta=delta;
        if (!frame.wild && m.isOnGround()) {
            double cycle=MathHelper.lerp(delta,stride.previous,stride.phase)*Math.PI*2;
            float blend=weight*(float)MathHelper.lerp(delta,stride.oldPower,stride.power);
            frame.step=MathHelper.lerp(blend,frame.step,(float)Math.sin(2*cycle)*frame.walk*.72f);
            frame.shift=MathHelper.lerp(blend,frame.shift,(float)Math.sin(cycle)*frame.walk*.78f);
        }
        world.set(base);
        world.invert(inverse);
        origin=m.getLerpedPos(delta);
        forward=Vec3d.fromPolar(0,MathHelper.lerpAngleDegrees(delta,m.prevBodyYaw,m.bodyYaw));
        right=new Vec3d(forward.z,0,-forward.x);
        double dx=MathHelper.lerp(delta,oldX,shiftX)*weight;
        double dz=MathHelper.lerp(delta,oldZ,shiftZ)*weight;
        if (dx!=0 || dz!=0) {
            var offset=right.multiply(dx).add(forward.multiply(dz));
            var v=world.transformDirection((float)offset.x,0,(float)offset.z,root);
            local.set(s.peek().getPositionMatrix()).invert().transformDirection(v);
            s.translate(v.x,v.y,v.z);
        }
        active=true;
    }

    // Um relógio por animal. Uma volta mede a distância de um toque ao
    // próximo da MESMA pata. As diagonais se aproximam quando vira trote.
    private final class Stride {
        double previous,phase,length,oldRun,run,oldPower,power,dx,dz,spin,cos=1,sin;
        boolean jumped;
        void tick(MobEntity m) {
            double sum=0,lever=0;
            int count=0;
            for (Foot f:feet) if (m.age-f.seen<=3) {
                sum+=f.length;
                lever=Math.max(lever,f.lateral*f.lateral+f.along*f.along);
                count++;
            }
            if (count>0) length=sum/count;
            double yaw=Math.toRadians(m.bodyYaw);
            cos=Math.cos(yaw);sin=Math.sin(yaw);
            double x=m.getX()-m.prevX,z=m.getZ()-m.prevZ;
            double turn=Math.toRadians(MathHelper.wrapDegrees(m.bodyYaw-m.prevBodyYaw));
            jumped=x*x+z*z>Math.max(2.25,9*length*length) || Math.abs(m.getY()-m.prevY)>1.5;
            if (jumped || !m.isOnGround() || m.isTouchingWater() || m.isInLava()) x=z=turn=0;
            if (Math.abs(turn)<.006) turn=0;
            double speed=Math.sqrt(x*x+z*z+lever*turn*turn);
            if (speed<.002) speed=0;
            double rate=speed/length;
            oldPower=power;
            double target=Math.min(1,rate/.089);
            power+=(target-power)*(target>power?.58:.46);
            if (power<.003) power=0;
            double effort=Math.clamp((rate/style.span-.105)/.235,0,1);
            oldRun=run;
            run+=(smooth(effort)-run)*.33*style.tempo;
            double span=length*build.stride*style.span*(1+.52*run);
            // Pernas curtas passam menos tempo no chão durante a corrida.
            // Limitar só a cadência faria os filhotes patinarem no apoio.
            span=Math.max(span,Math.min(4.35*length,speed/.225));
            previous=phase;
            if (build==Build.FROG || frame.family!=null && frame.family.group==GroupStyle.RABBIT || power==0 || jumped || !m.isOnGround() || m.isTouchingWater() || m.isInLava()) {
                power=dx=dz=spin=0;
                return;
            }
            // Em uma virada no lugar, o arco de cada pata também conta como percurso.
            double period=span/Math.max(speed,.0001);
            double k=speed==0?0:.67;
            dx+=(x*period-dx)*k;
            dz+=(z*period-dz)*k;
            spin+=(turn*period-spin)*k;
            phase+=Math.clamp(speed/(span*Math.max(.36,target)),.043,.225);
        }
    }

    private static double smooth(double u) { return u*u*(3-2*u); }

    // Durante o apoio a pata recua em relação ao corpo na mesma velocidade
    // do solo. O retorno acelera e freia sem descontinuidade no contato.
    private static double sweep(double p,double duty) {
        if(p<=duty) return .5*duty-p;
        double u=(p-duty)/(1-duty);
        double ease=Math.max(0,.41/duty-1)*6;
        return duty*(smooth(u)-.5)+(1-duty)*u*(1-u)*(2*u-1)/(1+ease*u*(1-u));
    }

    private final class Foot {
        final int index;
        int tick=-100,seen=-100,draw=-1;
        boolean planted,resting,middle;
        double baseX,baseZ,prevBaseX,prevBaseZ;
        Foot(int index) { this.index=index; }
        double lateral,along,height,length,width,phaseOffset;
        double p0,p1,duty0,duty1,mx,mz,lastMx,lastMz;
        double ground,lastGround,adjustX,adjustZ,lastX,lastZ,tuck,lastTuck;
        double anchorX,anchorZ;
        float flex;
        LimbMesh mesh;
        private double best;
        private Vec3d found;
        // Caminho comum: só a coluna da pata. As coordenadas do eixo Y
        // em VoxelShape são fornecidas na ordem Z, X (inclusive em escadas).
        private Vec3d floor(MobEntity m,Vec3d hip,Vec3d aim) {
            var w=m.getWorld();
            double low=hip.y-1.21*length,top=hip.y-.34*length;
            var pos=BlockPos.ofFloored(aim.x,top,aim.z);
            if(!w.isChunkLoaded(pos)) return null;
            double z=aim.z-pos.getZ(),x=aim.x-pos.getX();
            for(;pos.getY()>=low-1.5;pos=pos.down()){
                if(w.isOutOfHeightLimit(pos))continue;
                var state=w.getBlockState(pos);
                if(state.isAir())continue;
                double y=pos.getY()+1;
                if(!state.isFullCube(w,pos)) {
                    var shape=state.getCollisionShape(w,pos,ShapeContext.of(m));
                    if(shape.isEmpty())continue;
                    y=pos.getY()+shape.getEndingCoord(Direction.Axis.Y,z,x);
                    if(!Double.isFinite(y))continue;
                }
                if(y>top || y<low || hip.squaredDistanceTo(aim.x,y,aim.z)>1.47*length*length)return null;
                return new Vec3d(aim.x,y+.001,aim.z);
            }
            return null;
        }
        private Vec3d find(MobEntity m,Vec3d hip,Vec3d aim,double length,double radius,double width) {
            best=Double.MAX_VALUE;found=null;
            double reach=length*1.21,top=hip.y-length*.34;
            var min=BlockPos.ofFloored(aim.x-radius,hip.y-reach-1.5,aim.z-radius);
            var max=BlockPos.ofFloored(aim.x+radius,top,aim.z+radius);
            var world=m.getWorld();
            var context=ShapeContext.of(m);
            for (var p:BlockPos.iterate(min,max)) {
                if(world.isOutOfHeightLimit(p) || !world.isChunkLoaded(p)) continue;
                var state=world.getBlockState(p);
                if(state.isAir()) continue;
                var shape=state.getCollisionShape(world,p,context);
                if(shape.isEmpty()) continue;
                double bx=p.getX(),by=p.getY(),bz=p.getZ();
                shape.forEachBox((x0,y0,z0,x1,y1,z1)->{
                    double y=by+y1;
                    if(y>top || y<hip.y-reach) return;
                    // Na junção de dois pisos inteiros não desvie o casco até o centro do bloco.
                    double margin=(x1-x0>.999 && z1-z0>.999)?Math.min(.024,width):width;
                    double mx=Math.min(margin,(x1-x0)*.45),mz=Math.min(margin,(z1-z0)*.45);
                    double x=Math.clamp(aim.x,bx+x0+mx,bx+x1-mx);
                    double z=Math.clamp(aim.z,bz+z0+mz,bz+z1-mz);
                    double dx=x-aim.x,dz=z-aim.z,d2=dx*dx+dz*dz;
                    if(d2>radius*radius || hip.squaredDistanceTo(x,y,z)>reach*reach) return;
                    double score=d2+.09*(y-aim.y)*(y-aim.y);
                    if(score>=best || shape.getEndingCoord(Direction.Axis.Y,z-bz,x-bx)>y1+1e-5) return;
                    var above=BlockPos.ofFloored(x,y+.001,z);
                    if(!above.equals(p)) {
                        var other=world.getBlockState(above).getCollisionShape(world,above,context);
                        if(!other.isEmpty() && other.getStartingCoord(Direction.Axis.Y,z-above.getZ(),x-above.getX())
                            +above.getY()<y+.02) return;
                    }
                    best=score;found=new Vec3d(x,y+.001,z);
                });
            }
            return found;
        }

        void advance(MobEntity m) {
            if(tick==m.age) return;
            boolean reset=m.age-tick>3 || stride.jumped;
            tick=m.age;
            lastGround=ground;lastTuck=tuck;lastX=adjustX;lastZ=adjustZ;
            lastMx=mx;lastMz=mz;duty0=duty1;p0=p1;
            double rx=lateral*stride.cos-along*stride.sin;
            double rz=lateral*stride.sin+along*stride.cos;
            double hx=m.getX()+rx,hz=m.getZ()+rz;
            // O apoio fica no mundo, sem reproduzir a oscilação do tronco.
            prevBaseX=reset?rx:baseX;prevBaseZ=reset?rz:baseZ;
            baseX=rx;baseZ=rz;
            mx=(stride.dx-rz*stride.spin)*stride.power;
            mz=(stride.dz+rx*stride.spin)*stride.power;
            double normal=length*build.stride*style.span*(1+.52*stride.run);
            double span=Math.max(.0001,Math.hypot(mx,mz));
            double scale=Math.min(1,4.35*length/span);
            mx*=scale;mz*=scale;
            // O par posterior inicia a sequência. Farejadores intercalam o
            // par do meio. A defasagem muda gradualmente mesmo em arrancadas.
            double lag;
            if(build==Build.BIPED) lag=0;
            else if(build==Build.WEB) lag=.25*(index/2);
            else if(m instanceof SnifferEntity) lag=middle?.5:0;
            else lag=along>0?-.25*(1+stride.run):0;
            double target=(lateral<0?.5:0)+lag;
            if(build==Build.HORSE)target=style.offset(along>0,lateral<0,stride.run,leadLeft);
            if(reset || stride.power==0) phaseOffset=target;
            else phaseOffset+=Math.clamp(target-phaseOffset,-.024,.024);
            p1=stride.phase+phaseOffset;
            duty1=(.61+style.contact-.201*stride.run)*Math.min(1,normal/(span*scale));
            double p=p1-Math.floor(p1);
            double path=sweep(p,duty1);
            double x=hx+mx*path,z=hz+mz*path;
            boolean stance=stride.power==0 || p<duty1;
            double lockX=0,lockZ=0;
            if(build==Build.FROG){
                // Quatro apoios em bloco, sem alternar diagonais no salto.
                stance=frame.family.leap.planted(index);
                if(!reset && planted && resting && stance){
                    lockX=anchorX-x;lockZ=anchorZ-z;
                    double keep=Math.min(1,.54*length/Math.max(.0001,Math.hypot(lockX,lockZ)));
                    lockX*=keep;lockZ*=keep;
                }
            }else if (!reset && planted && resting && stance && Math.floor(p0)==Math.floor(p1)) {
                // Corrige a deriva de pequenas mudanças de direção, sem prender
                // a perna para trás quando a criatura para ou recebe um impulso.
                lockX=anchorX-x;lockZ=anchorZ-z;
                double lock=Math.min(1,.14*length/Math.max(.0001,Math.hypot(lockX,lockZ)))*stride.power;
                lockX*=lock;lockZ*=lock;
            } else if (!reset && !stance && planted) {
                double u=(p-duty1)/(1-duty1);
                double keep=1-smooth(u);
                lockX=adjustX*keep;lockZ=adjustZ*keep;
            }
            Vec3d hip=new Vec3d(hx,m.getY()+height,hz);
            Vec3d aim=new Vec3d(x+lockX,m.getY(),z+lockZ);
            Vec3d next=null;
            if(m.isOnGround() && !m.isTouchingWater() && !m.isInLava()) {
                next=floor(m,hip,aim);
                if(next==null) next=find(m,hip,aim,length,Math.clamp(length*.46,.105,.64),width);
            }
            planted=next!=null;
            resting=stance && planted;
            if (planted) {
                anchorX=next.x;anchorZ=next.z;
                ground=next.y;
                adjustX=next.x-x;adjustZ=next.z-z;
            } else {
                ground=m.getY();
                adjustX=adjustZ=0;
            }
            tuck+=((planted?0:1)-tuck)*(planted?.66:.43);
            if(reset) {
                lastTuck=tuck=planted?0:1;
                lastGround=ground;lastX=adjustX;lastZ=adjustZ;
                lastMx=mx;lastMz=mz;p0=p1;duty0=duty1;
            }
        }

        Vec3d at(Vec3d hip) {
            double u=delta;
            double phase=MathHelper.lerp(u,p0,p1),p=phase-Math.floor(phase);
            double duty=MathHelper.lerp(u,duty0,duty1);
            double path=sweep(p,duty);
            double travelX=MathHelper.lerp(u,lastMx,mx),travelZ=MathHelper.lerp(u,lastMz,mz);
            double swing=Math.max(0,(p-duty)/(1-duty));
            double arc=16*swing*swing*(1-swing)*(1-swing);
            double activity=Math.min(1,Math.hypot(travelX,travelZ)/(length*build.stride*style.span));
            double lift=arc*activity;
            if(frame.family!=null&&frame.family.hen!=null)lift*=frame.family.hen.four?1.26:1.74;
            double free=MathHelper.lerp(u,lastTuck,tuck);
            double y=MathHelper.lerp(smooth(u),lastGround,ground);
            y+=length*build.lift*style.lift*lift*(1+.36*MathHelper.lerp(u,stride.oldRun,stride.run));
            double x=origin.x+MathHelper.lerp(u,prevBaseX,baseX)+travelX*path+MathHelper.lerp(u,lastX,adjustX);
            double z=origin.z+MathHelper.lerp(u,prevBaseZ,baseZ)+travelZ*path+MathHelper.lerp(u,lastZ,adjustZ);
            double fold=(!middle && along<0 && build!=Build.BIPED?-.16:.18)*length;
            double airborne=build==Build.HORSE?Math.max(0,frame.vertical):0;
            fold*=1+.73*airborne;
            flex=(float)(activity*(1-2*arc));
            return new Vec3d(MathHelper.lerp(free,x,hip.x+forward.x*fold),
                MathHelper.lerp(free,y,hip.y-(.79-.18*airborne)*length),MathHelper.lerp(free,z,hip.z+forward.z*fold));
        }
    }

    private record Sole(float height,float bottom,float x,float z,float width) {}
    private static final WeakHashMap<ModelPart,Sole> SHAPES=new WeakHashMap<>();
    private static Sole shape(ModelPart part) {
        float height=-Float.MAX_VALUE,bottom=Float.MAX_VALUE;
        var cubes=((PartCubes)(Object)part).wildbonds$cubes();
        for(var c:cubes) { height=Math.max(height,c.maxY);bottom=Math.min(bottom,c.minY); }
        float x0=1000,x1=-1000,z0=1000,z1=-1000;
        for(var c:cubes) if(c.maxY>=height-.26f) {
            x0=Math.min(x0,c.minX);x1=Math.max(x1,c.maxX);
            z0=Math.min(z0,c.minZ);z1=Math.max(z1,c.maxZ);
        }
        // A parte acima do pivô já está dentro do tronco, não é canela.
        if(bottom<0 && height>.75f)bottom=0;
        return new Sole((height-bottom)/16,bottom/16,(x0+x1)/32,(z0+z1)/32,
            Math.max(.02f,Math.min(x1-x0,z1-z0)/32));
    }

    static int index(CompanionRig rig,ModelPart limb) {
        for(int i=0;i<rig.legs.length;i++) if(rig.legs[i]==limb) return i;
        for(int i=0;i<rig.foal.length;i++) if(rig.foal[i]==limb) return i+4;
        return -1;
    }
    VertexConsumer limb(VertexConsumer target,MatrixStack s,ModelPart joint,ModelPart mesh) {
        if (!active) return target;
        int i=index(frame.source,joint);
        return i<0?target:limb(target,s,i,mesh);
    }
    VertexConsumer limb(VertexConsumer target,MatrixStack s,int i,ModelPart mesh) {
        return limb(target,s,i,mesh,1);
    }
    VertexConsumer limb(VertexConsumer target,MatrixStack s,int i,ModelPart mesh,float contact) {
        if(!active || i<0 || contact<=.001f) return target;
        Sole sole=SHAPES.computeIfAbsent(mesh,GroundGait::shape);
        if(sole.height<.045f) return target;
        return bend(target,s,i,sole.height,sole.bottom,sole.x,sole.z,sole.width,contact);
    }

    VertexConsumer bend(VertexConsumer target,MatrixStack s,int i,float height,float bottom,float x,float z,float halfWidth) {
        return bend(target,s,i,height,bottom,x,z,halfWidth,1);
    }

    VertexConsumer bend(VertexConsumer target,MatrixStack s,int i,float height,float bottom,float x,float z,float halfWidth,float contact) {
        if(contact<=.001f)return target;
        MobEntity m=owner.get();
        if(!active || m==null || height==0 || i<0 || i>=feet.length) return target;
        var foot=feet[i];
        if(foot.draw==serial) return foot.mesh.bind(target);
        var matrix=s.peek().getPositionMatrix();
        inverse.mul(matrix,local);
        local.transformPosition(0,bottom,0,root);
        double raw=Math.abs(height)*Math.sqrt(local.m10()*local.m10()+local.m11()*local.m11()+local.m12()*local.m12());
        if(!(raw>.025 && raw<8)) return target;

        // Os ângulos originais já incluem o balanço vanilla. Repeti-lo no
        // deslocamento do casco levanta a anca e troca o sentido dos dedos.
        local.transformDirection(1,0,0,sideAxis);
        local.transformDirection(0,0,1,backAxis);
        float sx=sideAxis.length(),sz=backAxis.length();
        sideAxis.y=0;
        if(sideAxis.lengthSquared()<1.e-9f) sideAxis.set((float)right.x,0,(float)right.z);
        sideAxis.normalize();
        backAxis.set(-sideAxis.z,0,sideAxis.x).mul(Math.copySign(sz,-height*local.determinant3x3()));
        sideAxis.mul(sx);
        root.fma(x,sideAxis).fma(z,backAxis);
        var hip=origin.add(root.x,root.y,root.z);
        // A medida exposta considera a altura do pivô real. O ângulo de
        // repouso não depende de quantos cubos um autor embutiu no corpo.
        double length=build==Build.FROG?raw:Math.clamp(root.y,raw*.62,raw*1.36);
        if(foot.seen!=m.age) {
            foot.seen=m.age;
            foot.length=length;
            foot.height=build==Build.FROG?raw:root.y;
            foot.middle=m instanceof SnifferEntity && (height<0?i/2==1:i/2==2);
            double lateral=root.x*right.x+root.z*right.z-MathHelper.lerp(delta,oldX,shiftX)*weight;
            double along=root.x*forward.x+root.z*forward.z-MathHelper.lerp(delta,oldZ,shiftZ)*weight;
            double k=m.age-foot.tick>3 || stride.jumped?1:.29;
            foot.lateral+=(lateral-foot.lateral)*k;
            foot.along+=(along-foot.along)*k;
            foot.width=Math.min(.21,Math.abs(halfWidth/height)*length*.65);
            if(foot.mesh==null)foot.mesh=new LimbMesh();
            foot.advance(m);
        }
        Vec3d sole=foot.at(hip);
        var deltaPos=sole.subtract(hip);
        if(deltaPos.lengthSquared()>1.49*length*length) sole=hip.add(deltaPos.normalize().multiply(1.22*length));
        double pad=length*build.sole;
        Vec3d ankle=sole.add((hip.x-sole.x)*build.sole*.68,pad,(hip.z-sole.z)*build.sole*.68);
        // Resolva o joelho em escalares. Só as posições finais vão para a malha.
        double dx=ankle.x-hip.x,dy=ankle.y-hip.y,dz=ankle.z-hip.z;
        double distance=Math.max(.0001,Math.sqrt(dx*dx+dy*dy+dz*dz));
        double inv=1/distance;
        dx*=inv;dy*=inv;dz*=inv;
        double sign=build==Build.BIPED || foot.middle || foot.along<=0?1:-1;
        if(build==Build.HORSE || build==Build.HOOF || build==Build.SHORT) sign=-sign;
        if(build==Build.WEB) sign=0;
        double side=Math.copySign(build==Build.WEB?1:.11,foot.lateral);
        double px=forward.x*sign+right.x*side,py=forward.y*sign+right.y*side,pz=forward.z*sign+right.z*side;
        double dot=dx*px+dy*py+dz*pz;
        px-=dx*dot;py-=dy*dot;pz-=dz*dot;
        double norm=Math.sqrt(px*px+py*py+pz*pz);
        if(norm<1.e-4) px=py=pz=0;
        else { px/=norm;py/=norm;pz/=norm; }

        // A solução rígida pela lei dos cossenos é muito sensível perto
        // da extensão total. Limite suave: dobra pequena com carga, maior
        // somente ao recolher a perna ou passar por cima de um degrau.
        double span=length-pad;
        double upper=span*build.knee,lower=span-upper;
        double along=Math.clamp((upper*upper-lower*lower+distance*distance)/(2*distance),0,distance);
        double slack=Math.max(0,span-distance);
        double limit=Math.min(distance*.212,length*(build==Build.HEAVY?.145:.18));
        double bend=Math.min(limit,build.bend*length+.83*slack);
        var knee=build==Build.FLIPPER?hip.lerp(ankle,.5):
            new Vec3d(hip.x+dx*along+px*bend,hip.y+dy*along+py*bend,hip.z+dz*along+pz*bend);
        foot.draw=serial;
        return foot.mesh.prepare(target,world,matrix,origin,hip,knee,ankle,sole,sideAxis,backAxis,
            x,height,bottom,z,(float)(build.knee*(1-build.sole)),(float)(1-build.sole),weight*contact);
    }

    float toeAngle(ModelPart joint,float fallback) {
        if(!active) return fallback;
        int i=index(frame.source,joint);
        return i<0 || feet[i].draw!=serial?fallback:MathHelper.lerp(weight,fallback,feet[i].flex*.60f);
    }

    VertexConsumer equipment(VertexConsumer v,ModelPart joint) {
        int i=index(frame.source,joint);
        if(!active || i<0 || feet[i].draw!=serial) return v;
        return feet[i].mesh.bind(v);
    }
    static VertexConsumer armor(MobEntity m,ModelPart joint,VertexConsumer v) {
        var f=CompanionMotion.current(m);
        return f==null || f.gait==null?v:f.gait.equipment(v,joint);
    }

    /** O passador só acompanha o modelo vanilla no intervalo do próprio render. */
    static final class Pass extends LimbMesh.Forward {
        final GroundGait gait;
        final CompanionRig rig;
        Pass(GroundGait gait,CompanionRig rig,VertexConsumer target) {
            this.gait=gait;this.rig=rig;this.target=target;
        }
    }
    public static VertexConsumer model(MobEntity m,net.minecraft.client.render.entity.model.EntityModel<?> model,
                                       VertexConsumer target) {
        var f=CompanionMotion.rendered(m);
        if(f==null || f.gait==null || !f.gait.active) return target;
        return new Pass(f.gait,CompanionRig.of(model),target);
    }
    public static boolean renderLeg(ModelPart part,MatrixStack s,VertexConsumer v,int light,int overlay,int color) {
        if(!(v instanceof Pass pass) || !part.visible) return false;
        int i=index(pass.rig,part);
        if(i<0) return false;
        var foot=pass.gait.feet[i];
        VertexConsumer bent;
        if(foot.draw==pass.gait.serial) bent=foot.mesh.bind(pass.target);
        else {
            s.push();
            part.rotate(s);
            bent=pass.gait.limb(pass.target,s,i,part);
            s.pop();
        }
        part.render(s,bent,light,overlay,color);
        return true;
    }
}
