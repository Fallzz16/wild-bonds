package dev.wildbonds.persistence;

import dev.wildbonds.core.WildBonds;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import java.util.*;
import static dev.wildbonds.persistence.AttachmentStorage.RECORD;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.fabricmc.fabric.api.entity.event.v1.*;
import net.fabricmc.fabric.api.event.lifecycle.v1.*;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import java.nio.file.Path;

/** Registro e segurança das entidades. Operações somente na thread lógica do servidor. */
public final class Bonds {
    private Bonds() {}
    static final AttachmentType<Long> CARE_AFTER=AttachmentRegistry.create(Identifier.of("wildbonds","care_after"));
    static final AttachmentType<Trust.Book> TRUST=AttachmentRegistry.createPersistent(
            Identifier.of("wildbonds","trust"),Trust.Book.CODEC);
    static final AttachmentType<Progress> PROGRESS=AttachmentRegistry.createPersistent(
            Identifier.of("wildbonds","progress"),Progress.CODEC);
    private static final Map<ServerWorld,Set<MobEntity>> working=new IdentityHashMap<>();
    static BondRules rules;

    public static void register(Path config) {
        CompanionLife.register();
        GreatFlightForm.register();
        FlightGear.register();
        MountArmor.register();
        IronSpider.register();
        Mutation.register();
        Atlas.register();
        Family.register();
        HybridEgg.register();
        FieldCatalog.register();
        GroundMounts.init();
        BondGrowth.register();
        MountSkills.register();
        ServerLifecycleEvents.SERVER_STARTING.register(server->{
            BreedingPace.load(config);
            rules=BondRules.load(config.resolve("wildbonds-bonds.json"));
            working.clear();
        });
        ServerLifecycleEvents.SERVER_STOPPED.register(server->working.clear());
        ServerEntityEvents.ENTITY_LOAD.register((e,w)->{
            if(!(e instanceof MobEntity m)) return;
            if(m.hasAttached(TRUST)) watch(w,m);
            var r=m.getAttached(RECORD);
            if(r!=null) {
                protect(m);
                var index=WorldBondIndex.of(w);
                if(index.matches(m,r)) {
                    index.update(m,r,false);
                    GroundMounts.loaded(m);
                    MountArmor.refresh(m);
                    if (consistent(w,m,r)) BondGrowth.update(m);
                }
                else WildBonds.LOG.warn("Vínculo isolado por divergência de identidade {}",r.creatureId());
            }
        });
        ServerEntityEvents.ENTITY_UNLOAD.register((e,w)->{
            if(!(e instanceof MobEntity m)) return;
            unwatch(w,m);
            var r=m.getAttached(RECORD);
            if(r!=null && (m.isAlive() || m.getRemovalReason()==Entity.RemovalReason.UNLOADED_TO_CHUNK))
                WorldBondIndex.of(w).update(m,r,false);
        });
        ServerLivingEntityEvents.AFTER_DEATH.register((e,src)->{
            SocialLife.battle(src.getAttacker(),e,"Venceu",true);
            if(e instanceof MobEntity m && m.getWorld() instanceof ServerWorld w) {
                unwatch(w,m);
                var r=m.getAttached(RECORD);
                if(r!=null && WorldBondIndex.of(w).matches(m,r)) {
                    FarmWork.stop(m,null);
                MountCargo.drop(m);
                    MountArmor.release(m,null);
                    GroundMounts.onDeath(m);
                    WorldBondIndex.of(w).update(m,r,true);
                    if(MarineEpic.of(m)==MarineEpic.NAUTILARCA) ShellRooms.drop(m,r);
                }
            }
        });
        ServerLivingEntityEvents.MOB_CONVERSION.register((old, to, keep) -> transferBond(old, to));
        ServerTickEvents.END_WORLD_TICK.register(Bonds::sample);
        ServerTickEvents.END_WORLD_TICK.register(Farmstead::clear);
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((victim,source,amount)->
            !(source.getAttacker() instanceof MobEntity m) || !blocked(m,victim));
        ServerLivingEntityEvents.AFTER_DAMAGE.register((victim,source,base,taken,shield)->{
            if(!shield&&taken>0)SocialLife.hurt(victim,source.getAttacker());
            if(!shield && taken>0 && victim instanceof MobEntity m && m.hasAttached(TRUST)
                && source.getAttacker() instanceof PlayerEntity p) {
                long now=m.getWorld().getTime();
                var b=m.getAttachedOrThrow(TRUST);
                var t=b.get(p.getUuid(),now);
                if(t.offers()>0) m.setAttached(TRUST,b.with(t.fail(now),now));
            }
        });
        UseEntityCallback.EVENT.register((p,w,hand,e,hit)->{
            if(!(e instanceof MobEntity m) || p.isSpectator()) return ActionResult.PASS;
            boolean stirrup=MountStep.gesture(p,m,hand);
            if(stirrup && m.hasPassengers() && !(m instanceof net.minecraft.entity.passive.CamelEntity && m.getPassengerList().size()==1)){
                if(!w.isClient)p.sendMessage(net.minecraft.text.Text.translatable("wildbonds.stirrup.busy"),true);
                return ActionResult.SUCCESS;
            }
            if(w.isClient) return (stirrup || Approach.gesture(p,m,hand) || GroundMounts.gesture(p,m,hand)) ? ActionResult.SUCCESS : ActionResult.PASS;
            var result=Approach.interact((ServerWorld)w,p,m,hand,hit);
            if(result==ActionResult.PASS && stirrup && p instanceof net.minecraft.server.network.ServerPlayerEntity player)
                return MountStep.board(player,m,hit);
            return result;
        });
        BondCommands.register();
    }

    public static void transferBond(MobEntity old, MobEntity replacement) {
        var record = old.getAttached(RECORD);
        if (record != null && old.getWorld() instanceof ServerWorld world
                && WorldBondIndex.of(world).convert(old, replacement, record)) {
            if(old.hasAttached(Family.DATA)) Family.sync(replacement,old.getAttached(Family.DATA).copy());
            replacement.setAttached(RECORD, record);
            replacement.setAttached(PROGRESS, old.getAttachedOrElse(PROGRESS, Progress.INITIAL));
            MountArmor.release(old,replacement);
            GroundMounts.onConversion(old, replacement);
            CompanionLife.convert(old,replacement);
            CompanionOrders.transfer(old, replacement);
            MountCargo.transfer(old, replacement);
            protect(replacement);
            BondGrowth.update(replacement);
        }
    }

    static String species(MobEntity m) {
        var id=Registries.ENTITY_TYPE.getId(m.getType());
        return id.getNamespace().equals("minecraft")?id.getPath():"";
    }
    static UUID nativeOwner(MobEntity m) {
        if(m instanceof TameableEntity pet && pet.isTamed()) return pet.getOwnerUuid();
        if(m instanceof AbstractHorseEntity horse && horse.isTame()) return horse.getOwnerUuid();
        return null;
    }
    static boolean consistent(ServerWorld w,MobEntity m,BondRecord r) {
        return WorldBondIndex.of(w).matches(m,r) && (!BondRules.VANILLA.contains(species(m))
            || r.ownerId().equals(nativeOwner(m)));
    }
    // Hoglins guardam o alvo no Brain. Apague somente a perseguição bloqueada.
    static void calm(MobEntity m,PlayerEntity p) {
        if(p!=null && m.getTarget()==p) { m.setTarget(null); m.getNavigation().stop(); }
        if(m instanceof HoglinEntity || m instanceof ZoglinEntity) {
            var attack=net.minecraft.entity.ai.brain.MemoryModuleType.ATTACK_TARGET;
            var target=m.getBrain().getOptionalRegisteredMemory(attack).orElse(null);
            if(target!=null && (target==p || blocked(m,target))) {
                m.getBrain().forget(attack);
                m.getBrain().forget(net.minecraft.entity.ai.brain.MemoryModuleType.WALK_TARGET);
                m.getNavigation().stop();
            }
        }
    }
    static void protect(MobEntity m) {
        if(m.hasAttached(RECORD))Atlas.markCompanion(m);
        m.setPersistent();
        if (m instanceof RavagerEntity ravager) ravager.setAbleToJoinRaid(false);
        calm(m,null);
        if(m.getTarget()!=null && blocked(m,m.getTarget())) m.setTarget(null);
        if(m instanceof ZombieEntity z && z.canBreakDoors()) z.setCanBreakDoors(false);
    }
    public static boolean bonded(MobEntity mob) { return mob.hasAttached(RECORD); }

    public static boolean blocked(MobEntity m,Entity target) {
        if(target==null || m.getWorld().isClient) return false;
        if(m.hasAttached(RECORD)) {
            if(Family.young(m)) return true;
            if(FarmWork.hunting(m,target))return false;
            return !(target instanceof HostileEntity) || target.hasAttached(RECORD) || target.isTeammate(m)
                  || m instanceof DrownedEntity;
        }
        if(!(target instanceof PlayerEntity p)) return false;
        var book=m.getAttached(TRUST);
        if(book==null) return false;
        long now=m.getWorld().getTime();
        for(var t:book.entries()) if(t.player().equals(p.getUuid()) && t.calming(now)) return true;
        return false;
    }
    static void watch(ServerWorld w,MobEntity m) {
        working.computeIfAbsent(w,k->Collections.newSetFromMap(new IdentityHashMap<>())).add(m);
    }
    static void unwatch(ServerWorld w,MobEntity m) {
        var set=working.get(w);
        if(set!=null) set.remove(m);
    }
    private static void sample(ServerWorld w) {
        long now=w.getTime();
        if(!rules.enabled() || now%20!=0) return;
        var active=working.get(w);
        if(active==null || active.isEmpty()) return;
        for(var it=active.iterator();it.hasNext();) {
            var m=it.next();
            if(!m.isAlive() || m.isRemoved() || m.hasAttached(RECORD) || !m.hasAttached(TRUST)) { it.remove(); continue; }
            var r=rules.species().get(species(m));
            if(r==null) { it.remove(); continue; }
            var prev=m.getAttachedOrThrow(TRUST);
            var next=new ArrayList<Trust>();
            for(var t:prev.entries()) {
                if(t.expired(now)) continue;
                var p=w.getPlayerByUuid(t.player());
                var after=t;
                if(p!=null && p.isAlive() && !p.isSpectator() && m.squaredDistanceTo(p)<=64 && p.canSee(m)
                    && !m.isBaby() && !m.hasVehicle() && !p.isSleeping() && Approach.habitat(m,p)
                    && w.canPlayerModifyAt(p,m.getBlockPos()) ) {
                    after=t.visit(r,now);
                    if(!after.phase(r).equals(t.phase(r))) Approach.feedback(p,after,r);
                }
                next.add(after);
            }
            if(next.isEmpty()) { m.removeAttached(TRUST); it.remove(); }
            else if(!next.equals(prev.entries())) m.setAttached(TRUST,new Trust.Book(1,next));
        }
    }
}
