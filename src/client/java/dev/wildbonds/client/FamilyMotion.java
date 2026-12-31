package dev.wildbonds.client;

import dev.wildbonds.persistence.CompanionOrders;
import dev.wildbonds.persistence.Family;
import dev.wildbonds.persistence.FirstSteps;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

/** Uma trilha por animal, sem referências fortes a entidades ou ao mundo. */
final class FamilyMotion {
    final FrogLeap leap;
    final BatFlight bat;
    final BeeFlight bee;
    final ParrotFlight bird;
    final ChickenMotion hen;
    final FrogClips clips;
    final GroupStyle group;
    private int lastHit=-100,wait,probe,target=-1;
    private BlockPos spot;
    private float side;
    private boolean swing,slept;
    FamilyMotion(MobEntity m,MotionStyle style){
        group=GroupStyle.of(style.form);
        boolean wing=BatFlight.matches(style.form);
        boolean insect=BeeFlight.matches(style.form);
        boolean parrot=ParrotFlight.matches(style.form);
        boolean chicken=ChickenMotion.matches(style.form);
        leap=group!=null||wing||insect||parrot||chicken?null:new FrogLeap(style.form,style.young);
        int seed=m.getUuid().hashCode();
        bat=wing?new BatFlight(style.form,style.young,seed,!ground(m)&&!roof(m),roof(m)):null;
        bee=insect?new BeeFlight(style.form,style.young,seed,!ground(m)):null;
        bird=parrot?new ParrotFlight(style.form,style.young,seed,!ground(m)):null;
        hen=chicken?new ChickenMotion(style.form,style.young,seed,!ground(m)):null;
        clips=new FrogClips(seed,style.young,group!=null?FrogClips.Kind.GROUP:chicken?FrogClips.Kind.CHICKEN:parrot?FrogClips.Kind.PARROT:insect?FrogClips.Kind.BEE:wing?FrogClips.Kind.BAT:FrogClips.Kind.FROG,group);
        wait=10+Math.floorMod(seed,34);
        probe=Math.floorMod(seed,10);
        side=(seed&1)==0?1:-1;
    }

    private boolean roof(MobEntity m){
        return !m.hasPassengers() && !m.hasVehicle() && (m instanceof net.minecraft.entity.passive.BatEntity b && b.isRoosting()
            || dev.wildbonds.persistence.Flight.below(m));
    }
    private boolean ground(MobEntity m){
        return m.isOnGround()||m instanceof net.minecraft.entity.passive.ParrotEntity b && b.isInSittingPose();
    }

    void tick(MobEntity m,CompanionMotion.Frame f,boolean visible){
        float speed=(float)Math.hypot(m.getX()-m.prevX,m.getZ()-m.prevZ);
        float dy=(float)(m.getY()-m.prevY);
        boolean blocked=!m.isAlive()||m.hasVehicle()||Family.hold(m)||m.isInLava()&&group!=GroupStyle.STRIDER
            ||speed>1.5f||Math.abs(dy)>1.5f||FirstSteps.of(m)!=null;
        boolean hanging=bat!=null&&roof(m);
        boolean flying=group==null&&leap==null&&!hanging&&!ground(m)&&!blocked&&!m.isTouchingWater();
        if(bat!=null)bat.tick(Math.min(1,speed),dy,MathHelper.wrapDegrees(m.bodyYaw-m.prevBodyYaw),
            flying,hanging,CompanionOrders.chasing(m)||clips.slot>=40);
        else if(bee!=null)bee.tick(speed,dy,MathHelper.wrapDegrees(m.bodyYaw-m.prevBodyYaw),flying,CompanionOrders.chasing(m)||clips.slot>=40);
        else if(bird!=null)bird.tick(speed,dy,MathHelper.wrapDegrees(m.bodyYaw-m.prevBodyYaw),flying,CompanionOrders.chasing(m)||clips.slot>=40);
        else if(hen!=null){
            var g=f.gait;
            hen.tick(speed,dy,MathHelper.wrapDegrees(m.bodyYaw-m.prevBodyYaw),flying,CompanionOrders.chasing(m),
                g==null?0:g.phase(),g==null?0:g.power(),g==null?0:g.sprint());
        }
        else if(leap!=null)leap.tick(speed,dy,m.isOnGround(),m.isTouchingWater(),blocked||!visible);
        clips.tick();
        int id=clips.slot;
        boolean hit=(f.action.hitTick()!=lastHit && m.age-f.action.hitTick()<4) || (m.handSwinging&&!swing);
        lastHit=f.action.hitTick();swing=m.handSwinging;
        int mood=CompanionOrders.posture(m);
        boolean chasing=CompanionOrders.chasing(m);
        boolean moving=speed>.016f;
        boolean rest=!m.hasPassengers() && (hanging || bird!=null&&m instanceof net.minecraft.entity.passive.ParrotEntity p&&p.isInSittingPose() || !moving && (mood==CompanionOrders.REST || mood==CompanionOrders.SETTLE));
        var player=MinecraftClient.getInstance().player;
        if(blocked||!visible||CompanionOrders.courtship(m)!=0||(m.hurtTime>0&&!hit&&id<40)||m.isOnFire()||player==null||m.squaredDistanceTo(player)>40*40){
            if(id>=0)clips.play(-1,side);
            return;
        }
        if(hit && !f.style.young && (id<40||clips.done())){
            slept=false;clips.play(clips.next(4),side=-side);wait=0;return;
        }
        if(id>=40&&!clips.done())return;
        boolean aquatic=this.group!=null&&m.isTouchingWater()&&(this.group.water()||m instanceof net.minecraft.entity.passive.DolphinEntity);
        boolean anchored=this.group!=null&&(this.group.web()||this.group==GroupStyle.STRIDER&&m.isInLava());
        int group=chasing?0:hen!=null&&flying?-1:rest?1:((moving||!m.isOnGround()&&!anchored)&&!flying&&!aquatic)||m.isTouchingWater()&&!aquatic
            ||m.hasPassengers()||mood==CompanionOrders.ALERT?-1:3;
        if(group==1&&mood==CompanionOrders.REST){
            if(!slept || clips.done())clips.play(!slept?17:13,side=-side);
            slept=true;wait=12;return;
        }
        if(slept){
            slept=false;
            if(group==3){clips.play(18,side=-side);return;}
        }
        if(id==18 && group==3 && !clips.done())return;
        if(group==0||group==1){
            if(id<0||id/10!=group||clips.done())clips.play(clips.next(group),side=-side);
            wait=12;return;
        }
        if(id>=0){
            if(group<0||id<20||id>=40||(id<30&&!valid(m,id))){
                clips.play(-1,side);wait=12;
            } else if(clips.done()){
                clips.play(-1,side);wait=24+Math.floorMod(m.getId()+m.age,43);
            }
            return;
        }
        if(group<0 || --wait>0)return;
        if(m.squaredDistanceTo(player)<24*24 && (probe++&1)==0 && inspect(m,player,flying))return;
        clips.play(clips.next(3),side=-side);
    }

    private boolean valid(MobEntity m,int id){
        if(target>=0){
            Entity e=m.getWorld().getEntityById(target);
            if(e==null || !e.isAlive() || e.isInvisible() || m.squaredDistanceTo(e)>(id==27?4:49))return false;
            if((m.age&3)==0 && !m.canSee(e))return false;
            return true;
        }
        if(spot==null || !m.getWorld().isChunkLoaded(spot) || !spot.isWithinDistance(m.getPos(),2.5))return false;
        var state=m.getWorld().getBlockState(spot);
        return switch(id){
            case 20 -> !state.isAir()&&state.getFluidState().isEmpty();
            case 21 -> state.isIn(BlockTags.FLOWERS)||state.isOf(net.minecraft.block.Blocks.SEAGRASS);
            case 22 -> !state.isAir()&&state.getFluidState().isEmpty()&&!state.isSolidBlock(m.getWorld(),spot);
            case 23 -> state.isIn(BlockTags.LEAVES)||state.isOf(net.minecraft.block.Blocks.KELP_PLANT);
            case 24 -> state.getFluidState().isIn(FluidTags.WATER);
            case 26 -> state.isSolidBlock(m.getWorld(),spot);
            case 29 -> state.isAir()||m.isTouchingWater()&&state.getFluidState().isIn(FluidTags.WATER);
            default -> false;
        };
    }

    // Só examina um pequeno setor à frente em uma pausa entre gestos.
    private boolean inspect(MobEntity m,Entity player,boolean flying){
        float yaw=m.bodyYaw*MathHelper.RADIANS_PER_DEGREE;
        double x=-MathHelper.sin(yaw),z=MathHelper.cos(yaw);
        BlockPos ahead=BlockPos.ofFloored(m.getX()+x,m.getY()+.1,m.getZ()+z);
        var world=m.getWorld();
        if(!world.isChunkLoaded(ahead))return false;
        var state=world.getBlockState(ahead);
        boolean open=state.isAir();
        for(int n=0;n<10;n++){
            int id=clips.next(2);
            if(flying&&bee==null&&id!=25&&id!=28&&id!=26&&id!=23)continue;
            target=-1;
            spot=null;
            float dir=-side;
            if(id==25||id==27||id==28){
                Entity e=player;
                if(id!=25){
                    var nearby=world.getOtherEntities(m,m.getBoundingBox().expand(id==27?1.6:5),
                        v->id==27?v instanceof ItemEntity:v instanceof LivingEntity&&v!=player);
                    if(nearby.isEmpty())continue;
                    e=nearby.getFirst();
                }
                double dx=e.getX()-m.getX(),dz=e.getZ()-m.getZ();
                if(dx*x+dz*z<=0||!m.canSee(e))continue;
                dir=dx*z-dz*x>0?-1:1;
                target=e.getId();
            }else{
                spot=switch(id){
                    case 20 -> m.getBlockPos().down();
                    case 23 -> open?ahead.up():ahead;
                    case 21 -> bee!=null&&open?ahead.down():ahead;
                    case 24,29 -> open?ahead.down():ahead;
                    default -> ahead;
                };
                if(id==29&&!open&&!m.isTouchingWater())continue;
            }
            if(valid(m,id)){clips.play(id,side=dir);return true;}
        }
        return false;
    }

    void sample(float delta,CompanionMotion.Frame frame){
        if(bat!=null)bat.sample(delta);
        else if(bee!=null)bee.sample(delta);
        else if(bird!=null)bird.sample(delta);
        else if(hen!=null)hen.sample(delta);
        else if(leap!=null)leap.sample(delta,frame.swim,frame.travel,frame.ride);
        clips.sample(delta);
    }
}
