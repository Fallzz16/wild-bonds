package dev.wildbonds.persistence;

import net.fabricmc.fabric.api.attachment.v1.*;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.*;
import net.minecraft.item.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import java.util.UUID;

import static dev.wildbonds.persistence.AttachmentStorage.RECORD;
import static net.minecraft.item.Items.*;

/** Small durable record per companion. Navigation targets and proximity never survive unloading. */
final class CompanionLife {
    private CompanionLife(){}
    static final long YEAR=24_000L*30;
    private static final AttachmentType<NbtCompound> LIFE=AttachmentRegistry.createPersistent(
            Identifier.of("wildbonds","life"),NbtCompound.CODEC);
    static final AttachmentType<Mood> MOOD=AttachmentRegistry.create(Identifier.of("wildbonds","mood"));
    private static final AttachmentType<Long> NOTICE=AttachmentRegistry.create(Identifier.of("wildbonds","life_notice"));
    static final class Mood {
        boolean applied; long exercise; int leader=-1;
        Vec3d last,center; long playAfter,until,attackAt,routeTimeout,nextScan; int enemy=-1;
        long lastSample=-1,away=-1,approach,ask,nap,watch,walk,retry;
        boolean near;
        int item=-1;
        double stop;
    }
    static void register(){AnimalCare.register(); Farmstead.register(); FarmWork.register();}
    static void convert(MobEntity a,MobEntity b){
        FarmWork.transfer(a,b);
        if(a.hasAttached(LIFE))b.setAttached(LIFE,a.getAttachedOrThrow(LIFE).copy());
    }
    static NbtCompound memory(MobEntity m){return m.getAttachedOrCreate(LIFE,NbtCompound::new);}
    static void born(MobEntity m,boolean twin,boolean second){
        var d=memory(m);
        d.putLong("birth",m.getWorld().getTime());
        d.putBoolean("twin",twin);
        d.putBoolean("second",second);
        d.putLong("birthPos",m.getBlockPos().asLong());
        d.putString("birthDim",m.getWorld().getRegistryKey().getValue().toString());
    }
    static void describe(MobEntity m,NbtCompound row){
        Physique.describe(m,row);
        var d=m.getAttached(LIFE);
        var life=d==null?new NbtCompound():d.copy();
        SocialLife.describe(m,life);row.put("life",life);
        row.putString("favorite",Registries.ITEM.getId(favorite(m)).toString());
    }
    static Item favorite(MobEntity m){
        String id=Bonds.species(m);
        int pick=Math.floorMod(m.getUuid().hashCode(),2);
        return switch(id){
            case "cat","ocelot","dolphin","polar_bear" -> pick==0?COD:SALMON;
            case "wolf","bat" -> pick==0?BEEF:CHICKEN;
            case "horse","donkey","rabbit" -> pick==0?APPLE:GOLDEN_CARROT;
            case "pig" -> pick==0?CARROT:BEETROOT;
            case "chicken","parrot" -> pick==0?MELON_SEEDS:WHEAT_SEEDS;
            case "bee" -> pick==0?POPPY:DANDELION;
            case "sniffer" -> pick==0?TORCHFLOWER_SEEDS:PITCHER_POD;
            case "phantom" -> PHANTOM_MEMBRANE;
            case "ghast" -> GHAST_TEAR;
            case "zombie" -> ROTTEN_FLESH;
            default -> Lineages.diet(id)==null?WHEAT:Lineages.diet(id).food();
        };
    }
    static void award(ServerPlayerEntity p,String key){
        if(p==null||p.networkHandler==null)return;
        var advancement=p.getServer().getAdvancementLoader().get(Identifier.of("wildbonds","family/"+key));
        if(advancement!=null)p.getAdvancementTracker().grantCriterion(advancement,"earned");
    }
    static void linked(MobEntity m,UUID owner){
        var d=memory(m);
        if(!d.contains("gift"))d.putLong("gift",m.getWorld().getTime()+24000);
        var p=m.getServer().getPlayerManager().getPlayer(owner);
        award(p,"bond");
        if(d.contains("birth")){
            award(p,"birth");
            if(d.getBoolean("second"))award(p,"twins");
            if(Genome.of(m).albino())award(p,"snow");
        }
    }
    static void hearts(MobEntity m,int count){
        ((ServerWorld)m.getWorld()).spawnParticles(ParticleTypes.HEART,m.getX(),m.getBodyY(1)+.17,m.getZ(),count,.22,.08,.22,.015);
    }
    static void fed(MobEntity m,ItemStack food){
        boolean special=food.isOf(favorite(m));
        Farmstead.feed(m,special?2:0);
        hearts(m,special?4:1);
        m.playSound(SoundEvents.ENTITY_GENERIC_EAT,.4f,special?1.33f:1);
        if(special){
            memory(m).putLong("fed",m.getWorld().getTime());
        }
    }
    static int interact(ServerPlayerEntity p,boolean feeding){
        var m=CompanionOrders.aimed(p);
        if(m==null||!m.hasAttached(RECORD)||!CompanionOrders.available(m)||Family.hold(m)
                ||m.squaredDistanceTo(p)>25||!p.canSee(m)||CompanionOrders.courtship(m)>0||!Bonds.rules.enabled()){
            p.sendMessage(Text.literal("Mire em um companheiro seu, livre, a até cinco blocos."),true);
            return 0;
        }
        long now=p.getWorld().getTime();
        var d=memory(m);
        String reaction=" adorou o petisco!";
        String key=feeding?"snack":"pet";
        if(now<d.getLong(key)){p.sendMessage(Text.literal("Espere um pouco para repetir o cuidado."),true);return 0;}
        if(feeding){
            var stack=p.getMainHandStack();
            if(!stack.isOf(favorite(m))){
                p.sendMessage(Text.literal("Prefere ").append(favorite(m).getName()),true);
                return 0;
            }
            fed(m,stack);
            m.heal(1);
            stack.decrementUnlessCreative(1,p);
            d.putLong(key,now+600);
            award(p,"snack");
            SocialLife.affection(m,d,"snack",4);
        }else{
            d.putLong(key,now+100);
            var s=m.getAttachedOrCreate(MOOD,Mood::new);
            Farmstead.gesture(m,0);
            reaction=SocialLife.pet(m,s,d,now);

            if(Genome.of(m).rarity()>=2){
                p.getServerWorld().spawnParticles(Genome.of(m).albino()?ParticleTypes.END_ROD:ParticleTypes.ENCHANT,
                    m.getX(),m.getBodyY(.85),m.getZ(),7,m.getWidth()*.35,.18,m.getWidth()*.35,.02);
            }
            m.playSound(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP,.28f,1.45f);
            award(p,"pet");
        }
        CompanionOrders.interruptRest(m);
        m.getLookControl().lookAt(p,30,25);
        p.sendMessage(Text.empty().append(m.getName()).append(reaction+" • Laço "+d.getInt("trust")+"/100"),true);
        return 1;
    }
    private static boolean signal(ServerPlayerEntity p,long now){
        if(p.getAttachedOrElse(NOTICE,0L)>now)return false;
        p.setAttached(NOTICE,now+120);
        return true;
    }
    static long distance(Vec3d a,Vec3d b,long elapsed){
        if(a==null||elapsed<=0||elapsed>10)return 0;
        double length=a.distanceTo(b);
        return length<.035||length>elapsed*3?0:Math.round(length*100);
    }
    static void sample(MobEntity m){
        if((m.age+m.getId())%10!=0||!(m.getWorld() instanceof ServerWorld w))return;
        var r=m.getAttached(RECORD);
        if(r==null)return;
        if(!Bonds.rules.enabled()||!Bonds.consistent(w,m,r)){
            if(m.hasAttached(MOOD))m.removeAttached(MOOD);
            return;
        }
        var d=memory(m);
        var s=m.getAttachedOrCreate(MOOD,Mood::new);
        long now=w.getTime();
        SocialLife.sample(w,m,s,d,now);
        long step=distance(s.last,m.getPos(),now-s.lastSample);
        Physique.sample(m,d,step,s);
        if(step>0&&!m.hasVehicle())d.putLong("cm",d.getLong("cm")+step);
        s.last=m.getPos();s.lastSample=now;
        if((m.age+m.getId())%200==0)WorldBondIndex.of(w).update(m,r,false);
        var p=w.getServer().getPlayerManager().getPlayer(r.ownerId());
        boolean nearby=p!=null&&p.getWorld()==w&&p.isAlive()&&!p.isSpectator();
        double dist=nearby?p.squaredDistanceTo(m):Double.MAX_VALUE;
        if(dist>24*24){
            if(s.away<0)s.away=now;
            s.near=false;
            return;
        }
        if(dist>100)return;
        if(d.contains("birth")){
            long age=(now-d.getLong("birth"))/YEAR;
            if(age>0&&age>d.getLong("year")){
                d.putLong("year",age);
                Atlas.event(m,"Aniversário • "+age+" ano(s)");
                hearts(m,5);award(p,"birthday");
            }
        }
        if(!calm(m))return;
        if(!s.near&&!m.canSee(p))return;
        if(d.contains("met")&&now-d.getLong("met")>600&&!s.near&&s.away<0)s.away=d.getLong("met");
        if(!d.contains("met")||now-d.getLong("met")>=200)d.putLong("met",now);
        if(!s.near){
            s.near=true;
            if(s.away>=0&&now-s.away>=200){
                SocialLife.affection(m,d,"return",1);
                Farmstead.gesture(m,2);
                s.approach=now+90+d.getInt("trust");
                hearts(m,2);
                if(signal(p,now))p.sendMessage(Text.empty().append(m.getName()).append(" reconheceu sua volta!"),true);
            }
            s.away=-1;
        }
        if(dist<16&&p.isSleeping()&&CompanionOrders.restSupport(m)&&m.canSee(p))s.nap=now+15;
        if(dist<13&&!p.isSleeping()&&now>=d.getLong("attention")&&m.getRandom().nextInt(SocialLife.trait(m)==2?120:240)==0&&m.canSee(p)){
            d.putLong("attention",now+2400);
            if(signal(p,now)){
                s.ask=now+120;
                hearts(m,1);
                p.sendMessage(Text.empty().append(m.getName()).append(" quer carinho • /vinculos carinho"),true);
            }
        }
        if(dist<10&&!p.isSleeping()&&!Family.young(m)&&d.contains("fed")&&now>=d.getLong("gift")
                &&m.getRandom().nextInt(100-d.getInt("trust")/2)==0&&m.canSee(p)&&signal(p,now)){
            Item token=CompanionOrders.aquatic(m)?KELP:m instanceof BeeEntity?DANDELION:
                m instanceof ChickenEntity||m instanceof ParrotEntity?FEATHER:m.getRandom().nextBoolean()?SWEET_BERRIES:WHEAT_SEEDS;
            d.remove("fed");d.putLong("gift",now+24000);
            p.getInventory().offerOrDrop(new ItemStack(token));
            Atlas.event(m,"Trouxe um presente • "+token.getName().getString());
            hearts(m,2);award(p,"gift");
        }
    }
    static boolean calm(MobEntity m){
        return CompanionOrders.available(m)&&!Family.hold(m)&&!m.isAttacking()&&m.hurtTime==0&&!m.isOnFire()
                &&m.getTarget()==null&&!m.isSleeping()&&CompanionOrders.courtship(m)==0;
    }
    static boolean sleeping(MobEntity m){
        var s=m.getAttached(MOOD);
        return s!=null&&s.nap>m.getWorld().getTime()&&CompanionOrders.restSupport(m);
    }
    static MobEntity parent(ServerWorld w,MobEntity m){
        var family=m.getAttached(Family.DATA);
        if(family==null)return null;
        MobEntity best=null;
        double distance=16*16;
        for(String key:PARENTS){
            if(!family.containsUuid(key)||!(w.getEntity(family.getUuid(key)) instanceof MobEntity a)||!a.isAlive()
                ||a.hasVehicle()||a.hasPassengers()||a.isTouchingWater()!=m.isTouchingWater())continue;
            var owner=m.getAttached(RECORD);var other=a.getAttached(RECORD);
            if(owner==null||other==null||!owner.ownerId().equals(other.ownerId()))continue;
            double d=m.squaredDistanceTo(a);
            if(d<distance){distance=d;best=a;}
        }
        return best;
    }
    private static final String[] PARENTS={"mother","father"};
    static boolean walk(MobEntity m,Mood s,Vec3d goal,long now,double stop){
        if(!m.getNavigation().startMovingTo(goal.x,goal.y,goal.z,1.03))return false;
        s.stop=stop;s.walk=now+40;
        return true;
    }
    private static boolean shelter(ServerWorld w,MobEntity m,Mood s,long now){
        if(CompanionOrders.aquatic(m)||!m.isOnGround()||!w.hasRain(m.getBlockPos()))return false;
        if(now<s.retry)return false;
        s.retry=now+200;
        for(int i=0;i<18;i++){
            var pos=m.getBlockPos().add(m.getRandom().nextInt(13)-6,0,m.getRandom().nextInt(13)-6);
            if(!Nursery.safe(w,pos,false)||w.isSkyVisible(pos))continue;
            var spot=Vec3d.ofBottomCenter(pos);
            if(!w.isSpaceEmpty(m,m.getBoundingBox().offset(spot.subtract(m.getPos()))))continue;
            if(walk(m,s,spot,now,.5))return true;
        }
        return false;
    }
    static boolean idle(ServerWorld w,MobEntity m){
        var s=m.getAttached(MOOD);
        if(s==null||!Bonds.rules.enabled()||!calm(m)||m instanceof TameableEntity t&&t.isSitting()||m instanceof DolphinEntity&&m.getAir()<1200)return false;
        long now=w.getTime();
        var record=m.getAttached(RECORD);
        if(record==null)return false;
        if(sleeping(m))return CompanionOrders.waitHere(m);
        if(s.walk>now&&!m.getNavigation().isIdle()){
            var end=m.getNavigation().getTargetPos();
            if(end!=null&&m.squaredDistanceTo(Vec3d.ofBottomCenter(end))<s.stop*s.stop){
                m.getNavigation().stop();s.walk=0;
            }else return move(m);
        }
        if(s.watch>now&&w.getEntityById(s.item) instanceof ItemEntity item&&item.isAlive()&&m.squaredDistanceTo(item)<36){
            m.getLookControl().lookAt(item,28,26);m.getLookControl().tick();return true;
        }
        if((m.age+m.getId())%20!=0)return false;
        if(Family.young(m)){
            var a=parent(w,m);
            if(a!=null&&m.distanceTo(a)>2.3+m.getWidth()+a.getWidth()*.5&&walk(m,s,a.getPos(),now,1.3+(a.getWidth()+m.getWidth())*.5))return move(m);
        }
        if(shelter(w,m,s,now)||SocialLife.play(w,m,s,now)||Farmstead.herd(w,m,s,now))return move(m);
        var p=w.getServer().getPlayerManager().getPlayer(record.ownerId());
        if(!s.near||p==null||p.getWorld()!=w||!p.isAlive()||p.isSpectator()||p.squaredDistanceTo(m)>144)return false;
        if(s.approach>now||s.ask>now||p.isSleeping()){
            m.getLookControl().lookAt(p,32,24);
            double stop=1.9+m.getWidth()*.5;
            if(m.distanceTo(p)>stop&&(!CompanionOrders.aquatic(m)||p.isTouchingWater())
                &&m.canSee(p)&&walk(m,s,p.getPos(),now,stop-.3))return move(m);
            m.getLookControl().tick();
        }else if(m.getNavigation().isIdle()&&m.getRandom().nextInt(12)==0){
            var items=w.getEntitiesByClass(ItemEntity.class,m.getBoundingBox().expand(4),e->e.isAlive()&&m.canSee(e));
            if(!items.isEmpty()){s.item=items.getFirst().getId();s.watch=now+28;}
        }
        return false;
    }
    static boolean move(MobEntity m){
        m.getNavigation().tick();m.getMoveControl().tick();m.getLookControl().tick();m.getJumpControl().tick();
        return true;
    }
}
