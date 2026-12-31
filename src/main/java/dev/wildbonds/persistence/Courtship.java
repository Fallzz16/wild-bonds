package dev.wildbonds.persistence;

import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.*;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;

/** Conduz os próprios adultos. O movimento continua sujeito à colisão e à gravidade do jogo. */
final class Courtship {
    private Courtship() {}

    static void heart(MobEntity m,int count){
        ((ServerWorld)m.getWorld()).spawnParticles(ParticleTypes.HEART,m.getX(),m.getBodyY(1)+.17,m.getZ(),
            count,Math.min(.48,m.getWidth()*.21),.08,Math.min(.48,m.getWidth()*.21),.012);
    }

    // Projeção do focinho e dos apêndices em blocos. Medições laterais em
    // WB-A01, com folga para o arco do gesto. Escala acompanha o adulto.
    private static double front(MobEntity m,Entity mate){
        boolean low=!wing(mate) && mate.getHeight()<.89;
        double extent=switch(Bonds.species(m)){
            case "sniffer" -> 2.70;
            case "ravager" -> low?1.94:2.57;
            case "camel" -> low?1.45:2.36;
            case "horse","donkey" -> low?1.45:1.82;
            case "axolotl" -> .64;
            case "squid","glow_squid" -> 1.13;
            case "allay" -> .47;
            case "polar_bear" -> 1.74;
            case "hoglin" -> 1.79;
            case "panda" -> 1.53;
            case "llama" -> low?.89:1.36;
            case "mooshroom" -> 1.12;
            case "goat" -> 1.08;
            case "cow","sheep","pig" -> 1.01;
            case "dolphin" -> 1.02;
            case "turtle","ocelot" -> .90;
            case "iron_golem","spider","wolf" -> .85;
            case "fox","cat" -> .74;
            case "strider","armadillo" -> .63;
            case "bee","chicken","cave_spider" -> .56;
            case "parrot","frog" -> .45;
            case "bat" -> .35;
            case "rabbit" -> .30;
            default -> m.getType().getWidth()*.5+.55;
        };
        return extent*m.getScale();
    }

    private static double reach(MobEntity a,Entity b){
        double width=(a.getWidth()+b.getWidth())*.5;
        if(!(b instanceof MobEntity mate)||Breeding.hybrid(a)) return width+1.48;
        double space=front(a,b)+front(mate,a);
        return Math.max(width+.29,space+.082);
    }

    private static boolean wing(Entity m){
        return m instanceof BeeEntity || m instanceof ParrotEntity || m instanceof BatEntity || m instanceof AllayEntity;
    }

    static boolean clear(Entity source,Vec3d from,Vec3d to){
        return source.getWorld().raycast(new RaycastContext(from,to,RaycastContext.ShapeType.COLLIDER,
            RaycastContext.FluidHandling.NONE,source)).getType()==HitResult.Type.MISS;
    }

    // Quando o tutor já ofereceu as porções de muito perto, reserve espaço para
    // o arco da cabeça. Só recue em piso seco e livre, sem virar as costas.
    private static boolean backstep(MobEntity m,Vec3d delta){
        if(m.isAiDisabled() || m.isLeashed() || m.isTouchingWater()
                || m.isInLava() || wing(m) || delta.horizontalLengthSquared()<.001) return false;
        var w=m.getWorld();
        // No primeiro passo a física pode desmarcar onGround por um tick.
        // Só continue se o apoio ainda estiver sob a caixa, sem salto nem queda.
        if(!m.isOnGround() && (Math.abs(m.getVelocity().y)>.09 ||
                w.isSpaceEmpty(m,m.getBoundingBox().offset(0,-.025,0))))return false;
        var back=delta.multiply(-1,0,-1).normalize();
        var next=m.getPos().add(back.multiply(.23+m.getWidth()*.36));
        var floor=BlockPos.ofFloored(next.x,m.getY()-.05,next.z);
        if(!w.isChunkLoaded(floor) || !w.getBlockState(floor).isSideSolidFullSquare(w,floor,Direction.UP)
                || !w.getFluidState(floor.up()).isEmpty()
                || w.getBlockState(floor).isOf(net.minecraft.block.Blocks.MAGMA_BLOCK)
                || w.getBlockState(floor.up()).isIn(net.minecraft.registry.tag.BlockTags.FIRE)) return false;
        var box=m.getBoundingBox().offset(back.multiply(.24));
        return w.isSpaceEmpty(m,box) && w.getOtherEntities(m,box,e->e instanceof net.minecraft.entity.LivingEntity).isEmpty();
    }

    static boolean widePair(MobEntity a,Entity b){
        return !wing(a) && !wing(b) && !a.isTouchingWater() && !b.isTouchingWater()
                && (a.getWidth()>1.25 || b.getWidth()>1.25);
    }

    static boolean tight(MobEntity a,MobEntity b){
        return !Breeding.hybrid(a) && a.getPos().subtract(b.getPos()).horizontalLength()<reach(a,b)-.11;
    }

    static boolean near(MobEntity a,MobEntity b){
        boolean exchanging=CompanionOrders.courtship(a)==CompanionOrders.LEAD||CompanionOrders.courtship(a)==CompanionOrders.ANSWER;
        double reach=reach(a,b)+(exchanging?.18:0);
        var delta=b.getPos().subtract(a.getPos());
        if(delta.horizontalLengthSquared()>reach*reach || Math.abs(delta.y)>1.35) return false;
        if(!exchanging && tight(a,b) && a.canSee(b)
                && (backstep(a,delta) || backstep(b,delta.negate()))) return false;
        if(a.canSee(b) && clear(a,a.getPos().add(0,a.getHeight()*.45,0),b.getPos().add(0,b.getHeight()*.45,0))) return true;
        // A quina da margem corta o raio entre os centros. Confira o espaço de encontro sobre a água.
        if(a.isTouchingWater()==b.isTouchingWater()) return false;
        var swimmer=a.isTouchingWater()?a:b;
        var land=swimmer==a?b:a;
        if(!Lineages.aquaticParent(swimmer)||land.getY()-swimmer.getY()>.82) return false;
        var surface=new Vec3d(swimmer.getX(),land.getY()+.12,swimmer.getZ());
        return clear(swimmer,swimmer.getEyePos(),surface) && clear(land,land.getEyePos(),surface);
    }

    // A saída fica a cargo da física normal. Não altere NoGravity nem NoAI.
    private static void glide(MobEntity m,Vec3d delta,boolean move,double rise,double speed){
        CompanionOrders.waitHere(m);
        double k=move?Math.min(speed,delta.horizontalLength()*.09)/Math.max(.01,delta.horizontalLength()):0;
        var target=new Vec3d(k*delta.x,MathHelper.clamp(rise,-.12,.12),k*delta.z);
        var v=m.getVelocity();
        m.setVelocity(MathHelper.lerp(.46,v.x,target.x),target.y,MathHelper.lerp(.46,v.z,target.z));
    }

    // Últimos passos em piso contínuo. O navegador de blocos tende a parar no
    // centro da célula anterior à margem ou a inverter a direção no encontro.
    private static boolean straight(MobEntity m,Entity focus,Vec3d delta,double gap){
        if(!m.isOnGround() || m.isTouchingWater() || m.isInLava() || m.isLeashed()
                || gap<=0 || gap>4.5 || Math.abs(delta.y)>1.25 || delta.horizontalLength()<.1) return false;
        var w=m.getWorld();
        var dir=delta.multiply(1,0,1).normalize();
        var next=m.getPos().add(dir.multiply(.24+m.getWidth()*.34));
        var floor=BlockPos.ofFloored(next.x,m.getY()-.05,next.z);
        if(!w.isChunkLoaded(floor)||!w.getBlockState(floor).isSideSolidFullSquare(w,floor,Direction.UP)
                || !w.getFluidState(floor.up()).isEmpty() || w.getBlockState(floor).isOf(net.minecraft.block.Blocks.MAGMA_BLOCK)
                || w.getBlockState(floor.up()).isIn(net.minecraft.registry.tag.BlockTags.FIRE)
                || !w.isSpaceEmpty(m,m.getBoundingBox().offset(dir.multiply(.24)))) return false;
        if(!Lineages.aquaticParent(focus) && !m.canSee(focus))return false;
        m.getNavigation().stop();
        m.setForwardSpeed(0); m.setSidewaysSpeed(0); m.setJumping(false);
        double stride=m instanceof TurtleEntity?.076:m.getWidth()>1.3?.109:.138;
        double speed=Math.min(stride,Math.max(.022,.19*gap));
        var v=m.getVelocity();
        double turn=Math.abs(MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(-dir.x,dir.z))-m.getYaw()));
        if(turn>60)speed=0;
        if((m instanceof RabbitEntity || m instanceof FrogEntity) && gap>.55 && speed>0){
            // Um salto curto de aproximação, só com folga para peito e cabeça.
            if(w.isSpaceEmpty(m,m.getBoundingBox().stretch(dir.multiply(.55)).stretch(0,.5,0)))
                v=new Vec3d(v.x,m instanceof FrogEntity?.245:.19,v.z);
        }
        m.setVelocity(MathHelper.lerp(.78,v.x,dir.x*speed),v.y,MathHelper.lerp(.78,v.z,dir.z*speed));
        return true;
    }

    // O focinho de um adulto comprido descreve um arco maior que a caixa.
    // Dê a ele a tangente mais próxima enquanto os dois abrem espaço.
    private static void turnAside(MobEntity m,Vec3d delta){
        float bearing=(float)Math.toDegrees(Math.atan2(-delta.x,delta.z));
        float side=MathHelper.wrapDegrees(m.bodyYaw-bearing)<0?-1:1;
        float tangent=bearing+side*90;
        float yaw=m.getYaw()+MathHelper.clamp(MathHelper.wrapDegrees(tangent-m.getYaw()),-22,22);
        m.setYaw(yaw);
        m.setBodyYaw(m.bodyYaw+MathHelper.clamp(MathHelper.wrapDegrees(yaw-m.bodyYaw),-22,22));
        double theta=Math.toRadians(tangent);
        m.getLookControl().lookAt(m.getX()-2*Math.sin(theta),m.getEyeY()+.12,m.getZ()+2*Math.cos(theta),25,12);
        m.getLookControl().tick();
    }

    static void guide(MobEntity m,Entity focus,boolean approach,int exchange){
        var delta=focus.getPos().subtract(m.getPos());
        double length=delta.length();
        boolean bat=m instanceof BatEntity;
        if(m instanceof BatEntity flier && approach && flier.isRoosting()) flier.setRoosting(false);
        boolean resting=m instanceof TameableEntity pet && pet.isInSittingPose()
            || m.isSleeping() || m instanceof BatEntity flier && flier.isRoosting();
        boolean move=approach && !resting && focus instanceof MobEntity other && !near(m,other);
        double gap=delta.horizontalLength()-reach(m,focus);
        var nav=m.getNavigation();
        boolean shore=Lineages.aquaticParent(m) && m.isTouchingWater() && focus instanceof MobEntity;
        boolean close=move && gap<-.11 && !Breeding.hybrid(m) && Math.abs(delta.y)<=1.35 && m.canSee(focus);
        boolean open=close && widePair(m,focus);
        if(close && backstep(m,delta)){
            CompanionOrders.waitHere(m);
            var back=delta.multiply(-1,0,-1).normalize().multiply(Math.min(open?.16:.086,-gap*.23));
            m.setVelocity(back.x,m.getVelocity().y,back.z);
        }else if(shore){
            // Alinhe o focinho com a margem sem deixar a coluna de água.
            double rise=0;
            if(focus instanceof MobEntity){
                double target=Lineages.aquaticParent(focus)?focus.getY():wing(focus)?Math.floor(m.getY())+.62:focus.getY()-.38;
                if(m.getWorld().isWater(m.getBlockPos().up())) target=m.getY()+.6;
                rise=(target-m.getY())*.2;
            }
            boolean swim=move && !close && m.getWorld().isWater(BlockPos.ofFloored(m.getPos().add(delta.normalize().multiply(.38))));
            glide(m,delta,swim,rise,MathHelper.clamp(.18*gap,.026,.18));
        } else if(wing(m)&&!resting&&!m.isTouchingWater()&&(move||!m.isOnGround())){
            // Alternância curta de altura, com os dois na mesma linha no gesto final.
            double rise=0;
            if(move){
                double target=focus.getY()+(wing(focus)?0:Math.min(.84,focus.getHeight()*.52));
                if(m.isOnGround()) target=Math.max(target,m.getY()+.68);
                rise=(target-m.getY())*.19;
            }else if(exchange>0){
                double k=CompanionOrders.courtship(m)==CompanionOrders.LEAD?1:-1;
                rise=.021*k*Math.sin(exchange*Math.PI/12)*Math.min(1,Math.max(0,36-exchange)/12.);
            }
            glide(m,delta,move&&!close&&m.canSee(focus),rise,MathHelper.clamp(.18*gap,.02,.155));
        } else if(!move || close){
            CompanionOrders.waitHere(m);
            var v=m.getVelocity();
            m.setVelocity(v.x*.48,bat?v.y*.4:v.y,v.z*.48);
        } else if((m instanceof RabbitEntity || m instanceof FrogEntity) && !m.isOnGround() && !m.isTouchingWater()){
            // Não dispare uma segunda impulsão no ar.
            nav.stop();
            m.setJumping(false);
        } else if(!straight(m,focus,delta,gap)){
            // A margem é o ponto de encontro para pares mistos.
            boolean aquatic=m.isTouchingWater();
            boolean bank=aquatic!=focus.isTouchingWater() && (Lineages.aquaticParent(m) || Lineages.aquaticParent(focus));
            if(m.age%10==0 || nav.isIdle() && m.age%5==0){
                var goal=focus.getPos();
                if(bank) {
                    for(double d=.4;d<length;d+=.4){
                        var candidate=m.getPos().add(delta.multiply(d/length));
                        var cell=BlockPos.ofFloored(candidate);
                        if(!m.getWorld().isChunkLoaded(cell)||m.getWorld().isWater(cell)!=aquatic){
                            goal=m.getPos().add(delta.multiply((d-.4)/length));
                            break;
                        }
                    }
                }
                nav.startMovingTo(goal.x,goal.y,goal.z,length>reach(m,focus)+1?.98:.65);
            }
            nav.tick();
            m.getMoveControl().tick();
            m.getJumpControl().tick();
            if(m.isTouchingWater()&&!CompanionOrders.aquatic(m)) m.setJumping(true);
        }
        if(open && delta.horizontalLengthSquared()>.001){
            turnAside(m,delta);
            return;
        }
        if(!resting && (!move || wing(m) || shore || nav.isIdle()) && delta.horizontalLengthSquared()>.001){
            float yaw=(float)Math.toDegrees(Math.atan2(-delta.x,delta.z));
            float turn=MathHelper.clamp(MathHelper.wrapDegrees(yaw-m.getYaw()),-14,14);
            m.setYaw(m.getYaw()+turn);
            m.setBodyYaw(m.bodyYaw+MathHelper.clamp(MathHelper.wrapDegrees(m.getYaw()-m.bodyYaw),-11,11));
        }
        if(exchange>0) {
            double height=focus.getBodyY(.70);
            double desired=MathHelper.clamp(height,m.getEyeY()-.58,m.getEyeY()+.44);
            m.getLookControl().lookAt(focus.getX(),desired,focus.getZ(),18,8);
        } else m.getLookControl().lookAt(focus,22,14);
        m.getLookControl().tick();
    }
}
