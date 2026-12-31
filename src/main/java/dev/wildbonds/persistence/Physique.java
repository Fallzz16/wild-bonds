package dev.wildbonds.persistence;

import java.util.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.attribute.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import static dev.wildbonds.persistence.AttachmentStorage.RECORD;
import static dev.wildbonds.persistence.CompanionLife.memory;

/** Five loci. Alleles and experience are deliberately kept in separate vectors. */
public final class Physique {
    static final Identifier BONUS=Identifier.of("wildbonds","athletics");
    public static final String[] LABEL={"Vida","Dano","Defesa","Resistência","Velocidade"};
    public static final String[] BRANCH={"Vigor","Fúria","Ímpeto"};
    static int[] genes(Entity m){
        if(m instanceof MobEntity mob){
            var a=memory(mob).getIntArray("physical");
            if(a.length==10)return a;
        }
        var rng=new SplittableRandom(m.getUuid().getMostSignificantBits()^m.getUuid().getLeastSignificantBits());
        int[] a=new int[10];
        for(int i=0;i<10;i++)a[i]=rng.nextInt(12,89);
        if(m instanceof MobEntity mob)memory(mob).putIntArray("physical",a);
        return a;
    }
    static int pass(int[] pair,int i,SplittableRandom r){
        int n=pair[2*i+r.nextInt(2)];
        return Math.clamp(n+(r.nextInt(500)==0?r.nextInt(1,6):0),0,100);
    }
    static void conceive(NbtCompound egg,Entity a,Entity b){
        var id=egg.getUuid("id");
        var r=new SplittableRandom(id.getLeastSignificantBits()^id.getMostSignificantBits());
        int[] x=genes(a),y=genes(b),out=new int[10];
        for(int i=0;i<5;i++){out[2*i]=pass(x,i,r);out[2*i+1]=pass(y,i,r);}
        egg.putIntArray("athleticGenes",out);
    }
    static void hatch(Entity e,NbtCompound n){
        if(e instanceof MobEntity m&&n.getIntArray("athleticGenes").length==10)
            memory(m).putIntArray("physical",n.getIntArray("athleticGenes").clone());
        n.remove("athleticGenes");
    }
    public static int express(int a,int b){return (3*Math.max(a,b)+2*Math.min(a,b)+2)/5;}
    public static int[] forecast(int[] a,int[] b,int i){
        int[] values=new int[4];
        for(int k=0;k<4;k++)values[k]=express(a[i*2+k/2],b[i*2+k%2]);
        Arrays.sort(values);return values;
    }
    static int[] vector(NbtCompound d,String key,int length){
        int[] a=d.getIntArray(key);
        if(a.length!=length){a=new int[length];d.putIntArray(key,a);}
        return a;
    }
    static int rank(NbtCompound d,int i){return vector(d,"talents",3)[i];}
    static int points(MobEntity m,NbtCompound d){
        int total=0;
        for(int xp:vector(d,"practice",5))total+=xp;
        return Math.max(0,Math.min(7,MountCargo.level(m)+total/1500)-Arrays.stream(vector(d,"talents",3)).sum());
    }
    static boolean epic(MobEntity m){return Powers.special(m)!=null&&!Family.natural(m);}
    static void learn(ServerPlayerEntity p,String value){
        if(!Bonds.rules.enabled()||!p.isAlive()||p.isSpectator()||value.length()!=37)return;
        int i=value.charAt(0)-'0';
        if(i<0||i>2)return;
        var w=p.getServerWorld();
        for(var entry:WorldBondIndex.of(w).owned(p.getUuid())){
            if(!entry.record().creatureId().toString().equals(value.substring(1)))continue;
            if(!(w.getEntity(entry.entity()) instanceof MobEntity m)||!m.isAlive()||!Bonds.consistent(w,m,entry.record())
                ||!entry.record().equals(m.getAttached(RECORD))||!epic(m)||Family.young(m)||m.squaredDistanceTo(p)>1024){
                p.sendMessage(Text.literal("Aproxime-se do épico adulto para aprender."),true);return;
            }
            var d=memory(m);
            var v=vector(d,"talents",3);
            if(points(m,d)<=0||v[i]>=3){p.sendMessage(Text.literal("Sem pontos ou ramo completo."),true);return;}
            v[i]++;apply(m,d);CompanionLife.award(p,"mastery");
            p.sendMessage(Text.literal(BRANCH[i]+" • nível "+v[i]),true);return;
        }
    }
    static void train(MobEntity m,int index,int amount){
        if(amount<=0||!m.hasAttached(RECORD)||Family.young(m)||m.isBaby())return;
        var d=memory(m);var xp=vector(d,"practice",5);
        int old=xp[index];xp[index]=Math.min(1000,old+amount);
        if(old/25!=xp[index]/25){
            apply(m,d);
            if(xp[index]==1000)CompanionLife.award(m.getServer().getPlayerManager().getPlayer(m.getAttachedOrThrow(RECORD).ownerId()),"athlete");
        }
    }
    static void bonus(EntityAttributeInstance a,double amount){
        if(a==null)return;
        a.removeModifier(BONUS);
        if(Math.abs(amount)>.00001)a.addTemporaryModifier(new EntityAttributeModifier(BONUS,amount,EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
    }
    static void apply(MobEntity m,NbtCompound d){
        int[] a=genes(m),xp=vector(d,"practice",5),scores=new int[5];
        boolean young=Family.young(m)||m.isBaby();
        for(int i=0;i<5;i++)scores[i]=express(a[2*i],a[2*i+1]);
        d.putIntArray("ability",scores);d.putBoolean("immature",young);
        double life=(scores[0]-50)*.005+xp[0]*.00015+rank(d,0)*.04;
        double force=(scores[1]-50)*.006+xp[1]*.00018+rank(d,1)*.06;
        double pace=(scores[4]-50)*.003+xp[4]*.00008+rank(d,2)*.025;
        float old=m.getMaxHealth(),hp=m.getHealth();
        bonus(m.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH),(1+life)*(young?.62:1)-1);
        if(hp>m.getMaxHealth()||hp==old&&hp>0)m.setHealth(m.getMaxHealth());
        bonus(m.getAttributeInstance(EntityAttributes.GENERIC_ATTACK_DAMAGE),(1+force)*(young?.35:1)-1);
        bonus(m.getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED),(1+pace)*(young?.88:1)-1);
        if(m.getAttributes().hasAttribute(EntityAttributes.GENERIC_FLYING_SPEED))
            bonus(m.getAttributeInstance(EntityAttributes.GENERIC_FLYING_SPEED),pace);
        d.putFloat("rideFactor",(float)(1+pace));
        d.putFloat("forceFactor",(float)(1+force));
        d.putFloat("protection",(scores[2]*.0014f+xp[2]*.00004f+rank(d,0)*.012f)*(young?.6f:1));
        d.putFloat("endurance",(.7f+scores[3]*.006f+xp[3]*.0002f)*(young?.65f:1));
    }
    static float resist(MobEntity m,float damage){
        if(!m.hasAttached(RECORD))return damage;
        return damage*(1-memory(m).getFloat("protection"));
    }
    static int cooldown(MobEntity m,int ticks){
        if(!m.hasAttached(RECORD))return ticks;
        var d=memory(m);
        return Math.round(ticks*(1-rank(d,2)*.05f));
    }
    static void sample(MobEntity m,NbtCompound d,long step,CompanionLife.Mood s){
        if(!s.applied||d.getBoolean("immature")!=(Family.young(m)||m.isBaby())){
            apply(m,d);s.applied=true;
        }
        if(step>0&&!m.hasVehicle()&&!Family.young(m)&&(m.hasPassengers()||!CompanionOrders.free(m)||FarmWork.busy(m))){
            s.exercise+=step;
            if(s.exercise>=1000){
                s.exercise%=1000;train(m,4,3);train(m,3,2);train(m,0,1);
            }
        }
    }
    static void describe(MobEntity m,NbtCompound row){
        var d=memory(m);genes(m);
        row.putBoolean("epicTree",epic(m));row.putInt("available",points(m,d));
        row.putFloat("speed",(float)m.getAttributeValue(EntityAttributes.GENERIC_MOVEMENT_SPEED));
        if(m.getAttributes().hasAttribute(EntityAttributes.GENERIC_ATTACK_DAMAGE))row.putFloat("attack",(float)m.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE));
    }
}
