package dev.wildbonds.persistence;

import java.util.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.*;
import static dev.wildbonds.persistence.AttachmentStorage.RECORD;
import static dev.wildbonds.persistence.CompanionLife.*;

final class SocialLife {
    private static final String[] TRAITS={"Brincalhão","Protetor","Afetuoso","Reservado","Curioso"};
    static int trait(MobEntity m){return Math.floorMod(m.getUuid().hashCode(),TRAITS.length);}
    static int energy(MobEntity m){return Math.floorMod(m.getUuid().getMostSignificantBits()>>>16,101);}
    static void describe(MobEntity m,NbtCompound d){
        d.putString("trait",TRAITS[trait(m)]);
        int e=energy(m);
        d.putString("temper",(e<33?"Sereno":e<67?"Equilibrado":"Enérgico")+" • "+e);
    }
    static void affection(MobEntity m,NbtCompound d,String activity,int amount){
        long now=m.getWorld().getTime();
        String key="next_"+activity;
        if(now<d.getLong(key))return;
        d.putLong(key,now+1200);
        int before=d.getInt("trust"),after=Math.min(100,before+amount);
        d.putInt("trust",after);
        if(before/25!=after/25)Atlas.event(m,"Laço emocional • "+after+"/100");
    }
    static String pet(MobEntity m,Mood s,NbtCompound d,long now){
        boolean asked=s.ask>now;
        s.ask=0;s.nap=0;s.approach=now+40;
        affection(m,d,"pet",(asked?6:2)+(trait(m)==2?2:0));
        if(trait(m)==0&&m.isOnGround()&&!m.hasVehicle())m.getJumpControl().setActive();
        hearts(m,asked?5:2);
        return switch(trait(m)){
            case 0 -> " quer brincar com você!";
            case 1 -> " baixou a guarda ao seu lado.";
            case 2 -> " se aconchegou em você.";
            case 3 -> " aceitou seu toque com calma.";
            default -> " se aproximou para sentir sua mão.";
        };
    }
    static boolean ally(MobEntity a,MobEntity b){
        var x=a.getAttached(RECORD);var y=b.getAttached(RECORD);
        return a!=b&&x!=null&&y!=null&&x.ownerId().equals(y.ownerId())&&b.isAlive()
            &&Bonds.consistent((ServerWorld)b.getWorld(),b,y);
    }
    static void sample(ServerWorld w,MobEntity m,Mood s,NbtCompound d,long now){
        if((m.age+m.getId())%100!=0)return;
        boolean free=calm(m)&&CompanionOrders.free(m)&&!FarmWork.busy(m);
        s.leader=-1;
        if(free){
            MobEntity best=null;
            double distance=49;
            var friend=d.containsUuid("friend")?w.getEntity(d.getUuid("friend")):null;
            if(friend instanceof MobEntity f&&ally(m,f)&&m.squaredDistanceTo(f)<49&&m.canSee(f))best=f;
            int first=m.getId();
            int checked=0;
            for(var b:Farmstead.group(w,m)){
                if(++checked>64)break;
                if(b.getId()<first&&!Family.young(b)&&m.getType()==b.getType()&&m.squaredDistanceTo(b)<100&&ally(m,b)){
                    s.leader=first=b.getId();
                }
                if(best==friend&&friend!=null)continue;
                double r=m.squaredDistanceTo(b);
                if(r<distance&&ally(m,b)&&m.canSee(b)){best=b;distance=r;}
            }
            if(best!=null){
                int score=d.getInt("friendship");
                if(best==friend||score<=1){
                    score=best==friend?Math.min(100,score+2):2;
                    d.putUuid("friend",best.getUuid());
                    d.putString("friendName",best.getName().getString());
                    d.putLong("company",now+220);
                }else score--;
                d.putInt("friendship",score);
            }
        }
        Farmstead.tend(w,m,d,now);
        if(AnimalCare.amenities(w,m,d,now,calm(m))&&free&&w.isNight()&&CompanionOrders.restSupport(m)){
            s.nap=now+110;
            if(d.getInt("comfort")>=55)m.heal(1);
        }
    }
    static boolean play(ServerWorld w,MobEntity m,Mood s,long now){
        if(now<s.playAfter||s.ask>now||s.approach>now||m.getRandom().nextInt(trait(m)==0?4:trait(m)==3?24:10)!=0)return false;
        var d=memory(m);
        if(d.getInt("friendship")<8||!d.containsUuid("friend")||!(w.getEntity(d.getUuid("friend")) instanceof MobEntity f)
            ||!ally(m,f)||!CompanionOrders.free(f)||!calm(f)||sleeping(f)||!m.canSee(f)||m.squaredDistanceTo(f)>36
            ||CompanionOrders.aquatic(m)!=CompanionOrders.aquatic(f))return false;
        var t=f.getAttached(MOOD);
        if(FarmWork.busy(f)||t==null||now<t.playAfter||t.ask>now||t.approach>now)return false;
        Vec3d side=f.getPos().subtract(m.getPos()).multiply(1,0,1).normalize().rotateY(1.57f).multiply(1.4);
        if(side.lengthSquared()<1||!walk(m,s,f.getPos().add(side),now,1))return false;
        walk(f,t,m.getPos().subtract(side),now,1);
        s.playAfter=t.playAfter=now+440-energy(m)*2;
        m.getLookControl().lookAt(f,40,25);f.getLookControl().lookAt(m,40,25);
        if(m.isOnGround())m.getJumpControl().setActive();
        if(f.isOnGround())f.getJumpControl().setActive();
        hearts(m,1);hearts(f,1);
        d.putInt("friendship",Math.min(100,d.getInt("friendship")+3));
        CompanionLife.award(w.getServer().getPlayerManager().getPlayer(m.getAttachedOrThrow(RECORD).ownerId()),"herd");
        return true;
    }
    static void battle(Entity actor,Entity other,String event,boolean kill){
        if(!(actor instanceof MobEntity m)||!m.hasAttached(RECORD)||!(other instanceof MobEntity||other instanceof net.minecraft.entity.player.PlayerEntity)||actor==other)return;
        var d=memory(m);
        long now=m.getWorld().getTime();
        if(kill)d.putInt("wins",d.getInt("wins")+1);
        else if(now<d.getLong("nextFight"))return;
        d.putLong("nextFight",now+100);
        for(int i=4;i>0;i--)d.putString("fight"+i,d.getString("fight"+(i-1)));
        String name=other.getName().getString();
        d.putString("fight0","Dia "+(m.getWorld().getTimeOfDay()/24000+1)+" • "+event+" "+name.substring(0,Math.min(60,name.length())));
    }
    static void hurt(Entity victim,Entity attacker){
        if(attacker instanceof MobEntity a&&victim instanceof HostileEntity)Physique.train(a,1,6);
        if(victim instanceof MobEntity b&&attacker instanceof HostileEntity)Physique.train(b,2,5);
        battle(victim,attacker,"Ferido por",false);
        battle(attacker,victim,"Enfrentou",false);
        if(!(victim instanceof MobEntity baby)||!baby.hasAttached(RECORD)||!Family.young(baby)
            ||!(attacker instanceof HostileEntity h)||h.hasAttached(RECORD))return;
        var guards=baby.getWorld().getEntitiesByClass(MobEntity.class,baby.getBoundingBox().expand(12),
            a->ally(baby,a)&&!Family.young(a)&&!Bonds.blocked(a,h)&&a.squaredDistanceTo(baby)<(trait(a)==1?144:64));
        guards.sort(Comparator.comparingDouble(a->a.squaredDistanceTo(baby)));
        for(int i=0;i<Math.min(3,guards.size());i++){
            var s=guards.get(i).getAttachedOrCreate(MOOD,Mood::new);
            s.nap=0;s.enemy=h.getId();s.until=baby.getWorld().getTime()+140;s.center=baby.getPos();
        }
    }
}
