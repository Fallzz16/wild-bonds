package dev.wildbonds.persistence;

import java.util.*;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.fabricmc.fabric.api.entity.event.v1.*;
import net.fabricmc.fabric.api.event.lifecycle.v1.*;
import net.fabricmc.fabric.api.event.player.*;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.entity.*;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.nbt.*;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.math.*;
import static dev.wildbonds.persistence.AttachmentStorage.RECORD;
import static dev.wildbonds.persistence.Bonds.*;

/** Os relógios pertencem à entidade. O cliente recebe só a pose e as marcas. */
public final class Family {
    static final AttachmentType<NbtCompound> DATA=AttachmentRegistry.createPersistent(
        Identifier.of("wildbonds","family"),NbtCompound.CODEC);
    static final AttachmentType<Integer> POSE=AttachmentRegistry.<Integer>builder()
        .syncWith(PacketCodecs.VAR_INT,AttachmentSyncPredicate.all()).buildAndRegister(Identifier.of("wildbonds","nursery_pose"));
    static final Set<Entity> ACTIVE=Collections.newSetFromMap(new IdentityHashMap<>());
    public static final int DOWN=1, YOUNG=2, REST=4, EGG=8;
    public static int pose(Entity m){ return m.getAttachedOrElse(POSE,0); }
    private static final int NATURAL=64;
    public static boolean natural(Entity m){return (pose(m)&NATURAL)!=0;}
    public static boolean young(Entity m){return (pose(m)&YOUNG)!=0;}
    public static boolean hold(MobEntity m){
        int bits=pose(m);
        return (bits&(DOWN|REST))!=0 || (bits&YOUNG)!=0 && m.hasVehicle() || FirstSteps.of(m)!=null;
    }
    static boolean female(Entity m){return (m.getUuid().getLeastSignificantBits()&1L)==0;}
    static String sex(Entity m){return female(m)?"Fêmea":"Macho";}
    static boolean normal(MobEntity m){return Lineages.diet(species(m))!=null&&Powers.form(m)==null;}
    static void sync(Entity m,NbtCompound n) {
        int f=(n.contains("stun")||n.getBoolean("bound")?DOWN:0)
             |(n.contains("grow")?YOUNG:0)|(n.getInt("rest")>0?REST:0)|(n.contains("egg")?EGG:0)
             |((n.getInt("pattern")&3)<<4)|(n.getBoolean("natural")?NATURAL:0);
        if(pose(m)!=f) m.setAttached(POSE,f);
        if(n.isEmpty()) { m.removeAttached(DATA); ACTIVE.remove(m); }
        else {
            m.setAttached(DATA,n);
            if((f&15)!=0||n.contains("pregnant")||n.contains("cool")||n.contains("recover")) ACTIVE.add(m);
            else ACTIVE.remove(m);
        }
    }
    static void register(){
        Genome.register();
        ServerLivingEntityEvents.MOB_CONVERSION.register((old,next,ctx)->Genome.convert(old,next));
        Nursery.register();
        FirstSteps.register();
        ServerEntityEvents.ENTITY_LOAD.register((e,w)->{
            var n=e.getAttached(DATA);
            if(n!=null) sync(e,n);
        });
        ServerEntityEvents.ENTITY_UNLOAD.register((e,w)->{
            ACTIVE.remove(e);
            if(e instanceof MobEntity m) { Taming.unload(m); Breeding.cancel(m); }
        });
        ServerLivingEntityEvents.AFTER_DEATH.register((e,s)->{
            if(e instanceof MobEntity m) Taming.drop(m);
            if(e instanceof ServerPlayerEntity player) Nursery.putDown(player,true);
        });
        ServerPlayConnectionEvents.DISCONNECT.register((handler,server)->Nursery.putDown(handler.player,true));
        ServerLifecycleEvents.SERVER_STOPPED.register(s->{ACTIVE.clear(); Breeding.clear(); Taming.clear();});
        ServerTickEvents.END_SERVER_TICK.register(server->{
            // Um tick extra a cada quatro ticks realmente carregados, inclusive em períodos curtos.
            if(!ACTIVE.isEmpty()) for(var player:server.getPlayerManager().getPlayerList()){
                var baby=carrying(player);
                if(baby!=null&&baby.isAlive()){
                    var data=baby.getAttached(DATA);
                    if(data!=null&&data.contains("grow")) data.putInt("lapTicks",data.getInt("lapTicks")+1);
                }
            }
            Breeding.update(server.getTicks());
            if(server.getTicks()%20!=0) return;
            for(Entity e:List.copyOf(ACTIVE)){
                if(!e.isAlive()||!(e.getWorld() instanceof ServerWorld w)||!w.isChunkLoaded(e.getBlockPos())) continue;
                var n=e.getAttached(DATA);
                if(n==null) continue;
                if(e instanceof MobEntity m) {
                    if(n.contains("stun")||n.getBoolean("bound")) Taming.tick(w,m,n);
                    if(n.contains("recover")){
                        if(n.getInt("recover")>20) n.putInt("recover",n.getInt("recover")-20);
                        else if(!n.getBoolean("bound")){
                            n.remove("recover"); n.remove("spent");
                        }
                    }
                    if(n.contains("pregnant")) Breeding.tick(w,m,n);
                    if(n.contains("grow")) Nursery.grow(w,m,n);
                    for(String clock:List.of("rest","cool")){
                        if(n.getInt(clock)>20) n.putInt(clock,n.getInt(clock)-20);
                        else n.remove(clock);
                    }
                    sync(m,n);
                } else if(e instanceof ArmorStandEntity egg) Nursery.tick(w,egg,n);
            }
        });
        UseEntityCallback.EVENT.register((p,w,h,e,hit)->{
            if(p.isSpectator()||!e.isAlive()||!rulesEnabled(w.isClient)) return ActionResult.PASS;
            ItemStack stack=p.getStackInHand(h);
            if(e instanceof ArmorStandEntity egg && (pose(e)&EGG)!=0)
                return w.isClient?ActionResult.SUCCESS:Nursery.pick((ServerPlayerEntity)p,egg,stack);
            if(!(e instanceof MobEntity m)) return ActionResult.PASS;
            if((pose(m)&DOWN)!=0)
                return w.isClient?ActionResult.SUCCESS:Taming.interact((ServerPlayerEntity)p,m,stack);
            if(young(m))
                return w.isClient?ActionResult.SUCCESS:Nursery.child((ServerPlayerEntity)p,m,stack);
            if(!w.isClient && bonded(m) && !consistent((ServerWorld)w,m,m.getAttached(RECORD))) return ActionResult.PASS;
            var ascension=Farmstead.ascend(p,m,stack);
            if(ascension!=ActionResult.PASS)return ascension;
            var harvest=AnimalCare.harvest(p,m,h,stack);
            if(harvest!=ActionResult.PASS)return harvest;
            if(!normal(m)) {
                if(!p.isSneaking() && Breeding.hybrid(m) && stack.isOf(Lineages.ingredient(species(m)))
                        && (w.isClient ? CompanionOrders.posture(m)!=CompanionOrders.NONE : bonded(m)))
                    return w.isClient?ActionResult.SUCCESS:Breeding.offer((ServerPlayerEntity)p,m,h);
                if(Powers.form(m)!=null && !(h==Hand.MAIN_HAND && p.isSneaking() && bonded(m) && Approach.isGift(species(m),stack))
                    && (Approach.isGift(species(m),stack) || stack.isOf(Lineages.ingredient(species(m)))
                    || m instanceof AnimalEntity animal && animal.isBreedingItem(stack)))
                    return tell(p,Breeding.hybrid(m)?"Vincule dois adultos da mesma espécie e ofereça "+Lineages.ingredient(species(m)).getName().getString()+".":"Essa forma não participa de cruzas.");
                return ActionResult.PASS;
            }
            String kind=species(m);
            var epic = kind.equals("dolphin") && !p.isSneaking() ? MarineEpic.forOffering(stack) : null;
            if (epic != null)
                return w.isClient ? ActionResult.SUCCESS : Breeding.prepare((ServerPlayerEntity)p, m, stack,
                    epic.form.id, epic.offering, MarineEpic.cost(epic.offering));
            var variant=Lineages.recipient(kind);
            if(variant!=null && !p.isSneaking() && stack.isOf(variant.gift()))
                return w.isClient?ActionResult.SUCCESS:Breeding.prepare((ServerPlayerEntity)p,m,stack,variant);
            if(w.isClient&&CompanionOrders.posture(m)!=CompanionOrders.NONE&&
                (stack.isOf(Lineages.ingredient(kind))||p.isSneaking()&&stack.isEmpty())) return ActionResult.SUCCESS;
            if(!bonded(m)){
                // Allay mantém a aproximação por ametista. O burro pode ser domado montando.
                if(m instanceof AllayEntity || m instanceof DonkeyEntity)return ActionResult.PASS;
            if(nativeOwner(m)==null&&!m.isBaby()&&h==Hand.MAIN_HAND&&p.isSneaking()
                        &&(stack.isEmpty()||Approach.isGift(kind,stack)||stack.isOf(Lineages.ingredient(kind))))
                    return w.isClient?ActionResult.SUCCESS:Taming.offer((ServerWorld)w,p,m,stack);
            return ActionResult.PASS;
            }
            if(p.isSneaking() && stack.isEmpty()){
                if(w.isClient) return ActionResult.SUCCESS;
                var result=Breeding.inspect(p,m);
                // A consulta mostra também o sexo sem bloquear o inventário da faixa.
                return FlightGear.small(m) ? ActionResult.PASS : result;
            }
            if(!p.isSneaking()&&stack.isOf(Lineages.ingredient(kind)))
                return w.isClient?ActionResult.SUCCESS:Breeding.offer((ServerPlayerEntity)p,m,h);
            if(m instanceof AnimalEntity animal && animal.isBreedingItem(stack)&&!(p.isSneaking()&&Approach.isGift(kind,stack)))
                return tell(p,"Para cruzar, use "+Lineages.ingredient(kind).getName().getString()+".");
            return ActionResult.PASS;
        });
        UseBlockCallback.EVENT.register((p,w,h,hit)->{
            if(p.isSpectator()) return ActionResult.PASS;
            if(p.isSneaking()&&carrying(p)!=null)
                return w.isClient?ActionResult.SUCCESS:Nursery.putDown((ServerPlayerEntity)p,false);
            var stack=p.getStackInHand(h);
            if(!stack.isOf(Nursery.BASKET)) return ActionResult.PASS;
            return w.isClient?ActionResult.SUCCESS:Nursery.place((ServerPlayerEntity)p,stack,hit.getBlockPos().up());
        });
        UseItemCallback.EVENT.register((p,w,h)->{
            var stack=p.getStackInHand(h);
            if(!p.isSpectator()&&p.isSneaking()&&carrying(p)!=null){
                if(!w.isClient) Nursery.putDown((ServerPlayerEntity)p,false);
                return TypedActionResult.success(stack);
            }
            return TypedActionResult.pass(stack);
        });
    }
    private static boolean rulesEnabled(boolean client){return client||rules!=null&&rules.enabled();}
    public static MobEntity carrying(PlayerEntity p){
        for(var e:p.getPassengerList()) if(e instanceof MobEntity m && young(m)) return m;
        return null;
    }
    static ActionResult tell(PlayerEntity p,String msg){
        if(!p.getWorld().isClient) p.sendMessage(Text.literal(msg),true);
        return ActionResult.SUCCESS;
    }
    static boolean full(ServerWorld w,UUID owner){return WorldBondIndex.of(w).count(owner)>=rules.limitFor(owner);}
    static void nativeBond(MobEntity m,UUID owner){
        if(m instanceof TameableEntity pet){pet.setOwnerUuid(owner); pet.setTamed(true,true);}
        if(m instanceof AbstractHorseEntity horse){horse.setOwnerUuid(owner); horse.setTame(true);}
        if(m instanceof IronGolemEntity g) g.setPlayerCreated(true);
    }
    static boolean bond(ServerWorld w,MobEntity m,UUID owner,UUID id){
        var r=new BondRecord(1,id,owner,1);
        if(!WorldBondIndex.of(w).create(m,r,rules.limitFor(owner))) return false;
        nativeBond(m,owner);
        m.setAttached(RECORD,r); m.setAttached(PROGRESS,Progress.INITIAL);
        m.removeAttached(TRUST);
        protect(m);
        return true;
    }
    static int transfer(ServerPlayerEntity p,ServerPlayerEntity to){
        var m=CompanionOrders.aimed(p);
        if(m==null||p==to||p.getWorld()!=to.getWorld()||p.squaredDistanceTo(to)>64||m.squaredDistanceTo(p)>64
            ||m.hasVehicle()||m.hasPassengers()||!young(m)||full(p.getServerWorld(),to.getUuid())){
            tell(p,"Mire no seu filhote livre, perto do novo dono. Ele precisa ter uma vaga."); return 0;
        }
        var old=m.getAttached(RECORD);
        var next=new BondRecord(1,old.creatureId(),to.getUuid(),old.revision()+1);
        if(!WorldBondIndex.of(p.getServerWorld()).reassign(m,old,next)) return 0;
        nativeBond(m,to.getUuid()); m.setAttached(RECORD,next);
        var life=CompanionLife.memory(m);
        for(String key:new String[]{"trust","next_pet","next_return","next_snack","friend","friendName","friendship","company","met","fed"})
            life.remove(key);
        m.removeAttached(CompanionLife.MOOD);
        tell(to,"Você recebeu um filhote de "+p.getName().getString()+".");
        tell(p,"Filhote transferido."); return 1;
    }
}
