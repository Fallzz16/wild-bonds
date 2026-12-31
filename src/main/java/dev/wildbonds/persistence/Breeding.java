package dev.wildbonds.persistence;

import java.util.*;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.item.*;
import net.minecraft.nbt.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import static dev.wildbonds.persistence.AttachmentStorage.RECORD;
import static dev.wildbonds.persistence.Bonds.*;

import static dev.wildbonds.persistence.Family.*;
import static dev.wildbonds.persistence.Lineages.*;

final class Breeding {
    private record Offer(MobEntity mob,ServerPlayerEntity player,int slot,int until) {
        ItemStack held(){return player.getInventory().getStack(slot);}
        boolean valid(ServerWorld w){
            return player.getWorld()==w&&!player.isDisconnected()&&player.isAlive()&&!player.isSpectator()
                &&mob.isAlive()&&!mob.isRemoved()&&mob.getWorld()==w&&mob.squaredDistanceTo(player)<144
                &&!unsafe(mob)&&player.canModifyBlocks()&&w.canPlayerModifyAt(player,mob.getBlockPos())
                &&ready(mob,player)&&held().isOf(ingredient(species(mob)));
        }
    }
    static final int EXCHANGE=50;
    private static final Map<MobEntity,Offer> offers=new LinkedHashMap<>();
    private static final Map<MobEntity,Meeting> partners=new IdentityHashMap<>();

    private static final class Meeting {
        final Offer first,second;
        final int start;
        int closeTicks,finish,settle;
        final boolean tight;
        MobEntity child;
        Meeting(Offer first,Offer second,int start){
            this.first=first; this.second=second; this.start=start;
            tight=Courtship.tight(first.mob,second.mob);
        }
        void say(String msg){
            if(first.player!=second.player&&!first.player.isDisconnected()) tell(first.player,msg);
            if(!second.player.isDisconnected()) tell(second.player,msg);
        }
        void stage(int left,int right){
            CompanionOrders.courtship(first.mob,left);
            CompanionOrders.courtship(second.mob,right);
        }
        void end(String reason){
            partners.remove(first.mob);
            partners.remove(second.mob);
            stage(0,0);
            if(reason!=null&&finish==0) say(reason+" • Alimentos preservados.");
        }

        void update(int now){
            var a=first.mob;
            var b=second.mob;
            if(finish!=0){
                if(now>=finish || unsafe(a)||unsafe(b)||a.squaredDistanceTo(b)>64) end(null);
                return;
            }
            var w=first.player.getServerWorld();
            if(!first.valid(w)||!second.valid(w)||pairing(a,b)==null||!enough(first,second)){
                end("Cruza interrompida. Confira a distância, os pais e as duas porções");
                return;
            }
            if(now-start>=200 || a.squaredDistanceTo(b)>100){
                end("O par não se alcançou. Aproxime os dois em um caminho livre");
                return;
            }
            if(now-start<7) return;
            if(!Courtship.near(a,b)){
                if(closeTicks>0) stage(CompanionOrders.APPROACH,CompanionOrders.APPROACH);
                closeTicks=settle=0;
                if(now-start==75) say("O par procura passagem. Deixe o caminho livre.");
                return;
            }
            // Na saída de um recuo, aguarde a interpolação da posição dos adultos
            // antes de baixar a cabeça. O convite dos demais pares mantém seu tempo.
            if(tight && settle<(Courtship.widePair(a,b)?9:5)){settle++;return;}
            if(++closeTicks==1) stage(CompanionOrders.LEAD,CompanionOrders.ANSWER);
            if(closeTicks==12) Courtship.heart(a,1);
            if(closeTicks==24) Courtship.heart(b,1);
            if(closeTicks<EXCHANGE) return;
            if(full(w,first.player.getUuid())){
                end("Sem vaga na família de quem iniciou");
                return;
            }
            if(!conceive(w,this)){
                end("Abra espaço seguro perto da mãe");
                return;
            }
            finish=now+(child!=null?FirstSteps.END:28);
            stage(CompanionOrders.SETTLED,CompanionOrders.SETTLED);
        }
    }

    private static boolean unsafe(MobEntity m){
        return !m.isAlive()||m.isRemoved()||m.hurtTime>0||m.isOnFire()||m.hasVehicle()||m.hasPassengers()
                ||hold(m)||m instanceof DolphinEntity && m.getAir()<500;
    }
    private static boolean enough(Offer a,Offer b){
        return a.player!=b.player||a.slot!=b.slot||a.player.isCreative()||a.held().getCount()>=2;
    }
    static boolean guide(MobEntity m){
        if(offers.isEmpty()&&partners.isEmpty()) return false;
        var waiting=offers.get(m);
        var pair=partners.get(m);
        if(waiting==null&&pair==null) return false;
        if(unsafe(m)) return false;
        if(waiting!=null) Courtship.guide(m,waiting.player,false,0);
        else {
            var other=pair.first.mob==m?pair.second.mob:pair.first.mob;
            boolean approach=pair.finish==0 && pair.closeTicks==0
                && (pair.tight || m.getWorld().getServer().getTicks()-pair.start>=7);
            var child=pair.child;
            boolean watch=child!=null&&child.isAlive()&&child.getWorld()==m.getWorld()&&m.squaredDistanceTo(child)<36;
            Courtship.guide(m,watch?child:other,approach,pair.finish==0?pair.closeTicks:0);
        }
        return true;
    }
    static void cancel(MobEntity m){
        if(offers.remove(m)!=null) CompanionOrders.courtship(m,0);
        var pair=partners.get(m);
        if(pair!=null) pair.end("Encontro interrompido");
    }
    // A pastagem pode imobilizar o cavalo antes que o jogo chame tickNewAi.
    // Libere a postura no relógio do encontro, inclusive durante a espera.
    private static void pauseGrazing(MobEntity m){
        if(m instanceof AbstractHorseEntity horse && horse.isEatingGrass()) horse.setEatingGrass(false);
    }
    static void update(int now){
        if(!offers.isEmpty()) for(var offer:List.copyOf(offers.values())){
            pauseGrazing(offer.mob);
            if(now>=offer.until||!offer.valid(offer.player.getServerWorld())){
                cancel(offer.mob);
                if(!offer.player.isDisconnected()) tell(offer.player,now>=offer.until?
                    "Tempo da oferta esgotado. Alimento preservado.":"Oferta interrompida. Confira o animal, a distância e a porção.");
            } else if((offer.until-now)%60==0) Courtship.heart(offer.mob,1);
        }
        // A mesma dupla é indexada pelos dois adultos. Só o iniciador avança o relógio.
        if(!partners.isEmpty()) for(var m:List.copyOf(partners.keySet())){
            var pair=partners.get(m);
            if(pair!=null&&pair.first.mob==m){
                pauseGrazing(pair.first.mob);
                pauseGrazing(pair.second.mob);
                pair.update(now);
            }
        }
    }
    static void clear(){offers.clear();partners.clear();}
    static boolean hybrid(MobEntity m){
        String id=Powers.form(m);
        return id!=null && byId(id)!=null && DIETS.containsKey(species(m));
    }
    static Cross pairing(MobEntity left,MobEntity right){
        String form=Powers.form(left),other=Powers.form(right);
        if(form==null && other==null)return cross(species(left),species(right));
        if(form==null||!form.equals(other)||natural(left)!=natural(right))return null;
        return byId(form);
    }
    static boolean ready(MobEntity m,ServerPlayerEntity p){
        var r=m.getAttached(RECORD);
        var n=m.getAttachedOrElse(DATA,new NbtCompound());
        return r!=null&&r.ownerId().equals(p.getUuid())&&consistent(p.getServerWorld(),m,r)&&(normal(m)||hybrid(m))
            &&!young(m)&&!m.isBaby()&&!hold(m)&&!m.hasVehicle()&&!m.hasPassengers()
            &&!n.contains("pregnant")&&!n.contains("cool")&&!n.contains("brood")
            &&(!(m instanceof AnimalEntity a)||!a.isInLove()&&a.getBreedingAge()==0);
    }
    private static final String RESERVED="epicFor";
    static ActionResult prepare(ServerPlayerEntity p,MobEntity m,ItemStack stack,Variant v){
        return prepare(p, m, stack, v.epic(), v.gift(), v.cost());
    }

    static ActionResult prepare(ServerPlayerEntity p, MobEntity m, ItemStack stack, String id, Item gift, int cost) {
        var w=p.getServerWorld();
        if(!p.canModifyBlocks()||!w.canPlayerModifyAt(p,m.getBlockPos())||!ready(m,p)||partners.containsKey(m))
            return tell(p,"Use a oferta no seu adulto domado, livre e descansado.");
        var n=m.getAttachedOrElse(DATA,new NbtCompound());
        if (n.contains(RESERVED)) return tell(p, "Oferta já guardada para " + reservedName(n) + ".");
        if (!stack.isOf(gift) || stack.getCount() < cost)
            return tell(p, "Segure uma pilha de " + cost + " × " + gift.getName().getString() + ".");
        stack.decrementUnlessCreative(cost, p);
        n.putString(RESERVED, id);
        sync(m, n);
        cancel(m);
        return tell(p, "Oferta guardada para " + reservedName(n) + ". Agora alimente o par.");
    }

    static ActionResult inspect(net.minecraft.entity.player.PlayerEntity p,MobEntity m){
        var n=m.getAttachedOrElse(DATA,new NbtCompound());
        return tell(p,summary(m,n));
    }
    static String summary(MobEntity m,NbtCompound n){
        String msg=sex(m)+" • ";
        if(offers.containsKey(m)) msg+="aguardando par";
        else if(partners.containsKey(m)&&partners.get(m).finish==0) msg+="encontro em andamento";
        else if(n.contains("pregnant")){
            var baby=n.getCompound("pregnant");
            msg+=(baby.getBoolean("twins")?"Gêmeos • ":"")+offspring(baby)+" • "+(baby.getInt("lay")<=0?"aguardando local seguro":baby.getInt("lay")/20+" s até a postura");
        } else if(n.contains("brood")) msg+="acompanhando o ovo";
        else if(n.contains("cool")) msg+="descanso • "+n.getInt("cool")/20+" s";
        else msg+=(hybrid(m)?"par da mesma espécie • ":"cruza com ")+ingredient(species(m)).getName().getString();
        if (n.contains(RESERVED)) msg += " • oferta para " + reservedName(n);
        return msg;
    }

    private static String reservedName(NbtCompound data) {
        return Text.translatable("entity.wildbonds." + data.getString(RESERVED)).getString();
    }
    static ActionResult offer(ServerPlayerEntity p,MobEntity m,Hand hand){
        var w=p.getServerWorld();
        if(!p.canModifyBlocks()||!w.canPlayerModifyAt(p,m.getBlockPos())||!ready(m,p)) return tell(p,"Somente o dono pode oferecer a um adulto livre e descansado.");
        int now=w.getServer().getTicks();
        var next=new Offer(m,p,hand==Hand.MAIN_HAND?p.getInventory().selectedSlot:40,now+600);
        if(partners.containsKey(m)) return tell(p,"O encontro já começou. Aguarde o par.");
        if(offers.containsKey(m)){
            cancel(m);
            return tell(p,"Oferta cancelada. Alimento preservado.");
        }
        if(!next.valid(w)) return tell(p,"Espere o animal ficar seguro e fique perto dele.");
        boolean choosing=offers.values().stream().anyMatch(o->o.player==p&&o.until>now&&o.valid(w));
        var first=offers.values().stream().filter(o->(!choosing||o.player==p)&&o.mob.getWorld()==w&&o.mob.squaredDistanceTo(m)<=64
                &&o.until>now&&female(o.mob)!=female(m)&&pairing(o.mob,m)!=null&&o.valid(w))
            .min(Comparator.comparingDouble(o->o.mob.squaredDistanceTo(m))).orElse(null);
        if(first==null){
            for(var o:offers.values()) if(o.player==p&&o.until>now&&o.valid(w)){
                if(o.mob.squaredDistanceTo(m)>64) return tell(p,"Aproxime o par a até 8 blocos. A primeira oferta continua ativa.");
                if(female(o.mob)==female(m)) return tell(p,"Ambos são do mesmo sexo. Escolha outro par ou repita a primeira oferta para cancelar.");
                return tell(p,"Par incompatível. Híbridos precisam da mesma forma e variante.");
            }
            FieldTips.PAIR.once(p);
            offers.put(m,next);
            CompanionOrders.courtship(m,CompanionOrders.INVITED);
            Courtship.heart(m,1);
            return tell(p,sex(m)+" • Ofereça "+(female(m)?"ao macho":"à fêmea")+" em 30 s. Mantenha a porção no espaço. Repita para cancelar.");
        }
        if(!enough(first,next)) return tell(p,"São necessários dois itens.");
        if(full(w,first.player.getUuid())) return tell(p,"Sem vaga para o filhote na família de quem iniciou.");
        var pair=new Meeting(first,next,now);
        offers.remove(first.mob);
        partners.put(first.mob,pair);
        partners.put(m,pair);
        pair.stage(CompanionOrders.APPROACH,CompanionOrders.APPROACH);
        Courtship.heart(m,1);
        pair.say("Par formado • Deixe o caminho livre e mantenha as duas porções nos espaços.");
        return ActionResult.SUCCESS;
    }

    private static boolean conceive(ServerWorld w,Meeting meeting){
        var first=meeting.first;
        var next=meeting.second;
        var p=next.player;
        var m=next.mob;
        UUID owner=first.player.getUuid();
        MobEntity mom=female(m)?m:first.mob, dad=female(m)?first.mob:m;
        String mother = species(mom), father = species(dad);
        boolean sameHybrid=hybrid(mom);
        var pair = pairing(mom,dad);
        var a = mom.getAttachedOrElse(DATA, new NbtCompound());
        var b = dad.getAttachedOrElse(DATA, new NbtCompound());
        NbtCompound marineGift = sameHybrid ? null : mother.equals("dolphin") ? a : father.equals("dolphin") ? b : null;
        if (marineGift != null) {
            String partner = mother.equals("dolphin") ? father : mother;
            pair = MarineEpic.choose(marineGift.getString(RESERVED), partner, pair);
        }
        var baby=new NbtCompound();
        baby.putUuid("id",UUID.randomUUID()); baby.putUuid("owner",owner);
        baby.putUuid("mother",mom.getUuid()); baby.putUuid("father",dad.getUuid());
        Genome.conceive(baby,mom,dad);
        baby.putString("form",pair.id()); baby.putInt("pattern",1+w.random.nextInt(3));
        var pace=BreedingPace.server();
        baby.putInt("lay",pace.lay(pair.gestation())); baby.putInt("hatch",pace.hatch(pair.incubation()));
        baby.putInt("grow",pair.growth()*DAY); baby.putInt("duration",pair.growth()*DAY);
        boolean direct=!pair.laysEgg();
        if(direct){
            var parent=w.random.nextBoolean()?mom:dad;
            meeting.child=Nursery.newborn(w,mom.getBlockPos(),baby,parent.getType());
            if(meeting.child==null) return false;
        } else {
            // Só comprometa a oferta depois da confirmação dos dois donos e da vaga.
            if (marineGift != null && MarineEpic.byId(pair.id()) != null) marineGift.remove(RESERVED);
            var v=variant(pair.id());
            if(sameHybrid){
                // O par já foi validado. Só as cruzas fundadoras consultam a oferta especial.
                if(natural(mom)) baby.putBoolean("natural",true);
            }else if(v!=null){
                var giver=v.parent().equals(species(mom))?a:b;
                if(pair.id().equals(giver.getString(RESERVED))) giver.remove(RESERVED);
                else baby.putBoolean("natural",true);
            }
            if(w.random.nextInt(50)==0)twins(baby,mom,dad);
            a.put("pregnant",baby);
        }
        first.held().decrementUnlessCreative(1,first.player); next.held().decrementUnlessCreative(1,p);
        a.putInt("cool",6000); b.putInt("cool",6000); sync(mom,a); sync(dad,b);
        Courtship.heart(mom,3);
        Courtship.heart(dad,3);
        mom.playSound(net.minecraft.sound.SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP,.45f,1.35f);
        String msg=direct?"Nasceu um filhote!":"Gestação de "+offspring(baby)+" • ovo em "+BreedingPace.days(baby.getInt("lay"))+" d de jogo.";
        if(baby.getBoolean("twins"))msg+=" Gêmeos a caminho!";
        if(first.player!=p) tell(first.player,msg);
        tell(p,msg);
        return true;
    }
    static void twins(NbtCompound baby,MobEntity mom,MobEntity dad){
        baby.putBoolean("twins",true);
        var second=baby.copy();
        second.putUuid("id",UUID.randomUUID());
        second.putInt("pattern",1+mom.getRandom().nextInt(3));
        second.putInt("hatch",100);
        Genome.conceive(second,mom,dad);
        baby.put("twin",second);
    }
    static void tick(ServerWorld w,MobEntity mother,NbtCompound n){
        var baby=n.getCompound("pregnant");
        int remaining=Math.max(0,baby.getInt("lay")-20); baby.putInt("lay",remaining);
        if(remaining>0||mother.hasVehicle()||mother.hasPassengers()) return;
        var line=byId(baby.getString("form"));
        if(line==null) return;
        var pos=Nursery.layingSpot(w,mother,line.wet()&&!line.dryBank(mother));
        if(pos==null||!Nursery.spawnEgg(w,pos,baby,false)) return;
        Atlas.event(mother,"Ovo de "+offspring(baby));
        n.remove("pregnant"); n.putUuid("brood",baby.getUuid("id"));
        var p=w.getServer().getPlayerManager().getPlayer(baby.getUuid("owner"));
        if(p!=null) {
            FieldTips.EGG.once(p);
            String nest=line.wet()?"piscina 5×5×5":"cercado 7×7";
            p.sendMessage(Text.literal("Ovo de "+offspring(baby)+" em "+pos.toShortString()+" • leve com a cesta ao ninho • "+nest),false);
        }
    }
}
