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
import static dev.wildbonds.persistence.Bonds.*;

/** Uma única entrada para a interação. A mão vazia confirma ou inspeciona sem gastar itens. */
final class Approach {
    static boolean gesture(PlayerEntity p,MobEntity m,Hand hand) {
        if(hand!=Hand.MAIN_HAND || !p.isSneaking()) return false;
        String id=species(m);
        if (id.equals("camel") && isGift(id,p.getMainHandStack())) return true;
        if(BondRules.VANILLA.contains(id)) return nativeOwner(m)!=null &&
            (p.getMainHandStack().isEmpty() || isGift(id,p.getMainHandStack()));
        return (BondRules.PILOTS.contains(id) || Lineages.diet(id)!=null) && (p.getMainHandStack().isEmpty() || isGift(id,p.getMainHandStack()));
    }
    static boolean isGift(String id,ItemStack stack) {
        return switch(id) {
            case "bat" -> stack.isOf(Items.BEEF)||stack.isOf(Items.PORKCHOP)||stack.isOf(Items.CHICKEN)||stack.isOf(Items.MUTTON)||stack.isOf(Items.RABBIT);
            case "parrot" -> stack.isOf(Items.WHEAT_SEEDS)||stack.isOf(Items.MELON_SEEDS)||stack.isOf(Items.PUMPKIN_SEEDS)||stack.isOf(Items.BEETROOT_SEEDS);
            case "bee" -> stack.isIn(net.minecraft.registry.tag.ItemTags.FLOWERS);
            case "phantom" -> stack.isOf(Items.PHANTOM_MEMBRANE);
            case "ghast" -> stack.isOf(Items.GHAST_TEAR);
            case "allay" -> stack.isOf(Items.AMETHYST_SHARD);
            case "cow", "mooshroom", "sheep", "goat" -> stack.isOf(Items.WHEAT);
            case "panda" -> stack.isOf(Items.BAMBOO);
            case "hoglin" -> stack.isOf(Items.CRIMSON_FUNGUS);
            case "horse" -> stack.isOf(Items.APPLE);
            case "donkey" -> stack.isOf(Items.GOLDEN_CARROT);
            case "axolotl" -> stack.isOf(Items.TROPICAL_FISH);
            case "squid" -> stack.isOf(Items.INK_SAC);
            case "glow_squid" -> stack.isOf(Items.GLOW_INK_SAC);
            case "camel" -> stack.isOf(Items.CACTUS);
            case "pig" -> stack.isOf(Items.CARROT);
            case "strider" -> stack.isOf(Items.WARPED_FUNGUS);
            case "dolphin", "polar_bear" -> stack.isOf(Items.COD) || stack.isOf(Items.SALMON);
            case "turtle" -> stack.isOf(Items.SEAGRASS);
            case "spider" -> stack.isOf(Items.SPIDER_EYE);
            case "zombie" -> stack.isOf(Items.ROTTEN_FLESH);
            case "iron_golem" -> stack.isOf(Items.IRON_INGOT);
            case "ravager" -> stack.isOf(Items.HAY_BLOCK);
            case "sniffer" -> stack.isOf(Items.TORCHFLOWER_SEEDS) || stack.isOf(Items.PITCHER_POD);
            default -> Lineages.diet(id)!=null && stack.isOf(Lineages.diet(id).food());
        };
    }
    static boolean habitat(MobEntity m,PlayerEntity p) {
        if(m instanceof DolphinEntity) return Mutation.abissal(m) || m.isTouchingWater() && p.isTouchingWater();
        if (m instanceof PolarBearEntity bear) {
            return !bear.isWarning() && bear.getTarget() == null
                && bear.getWorld().getEntitiesByClass(PolarBearEntity.class, bear.getBoundingBox().expand(8),
                    PolarBearEntity::isBaby).isEmpty();
        }
        if (m instanceof TurtleEntity turtle) return !turtle.hasEgg() && !turtle.isDiggingSand();
        if(m instanceof IronGolemEntity golem) return golem.isPlayerCreated();
        if(m instanceof RavagerEntity ravager) return !ravager.hasActiveRaid();
        if(m instanceof SnifferEntity sniffer) return !sniffer.isDiggingOrSearching();
        if(m instanceof ZombieEntity) return !m.isOnFire();
        if(m instanceof HoglinEntity hoglin) return !hoglin.canConvert();
        if(m instanceof PandaEntity panda) return panda.isIdle();
        return true;
    }
    static boolean eligible(ServerWorld w,PlayerEntity p,MobEntity m) {
        return !m.hasPassengers() && inReach(w,p,m);
    }
    static boolean inReach(ServerWorld w,PlayerEntity p,MobEntity m) {
        return p.getWorld()==w && m.getWorld()==w && p.isAlive() && m.isAlive() && !m.isRemoved()
            && !p.isSpectator() && p.canModifyBlocks() && !m.isBaby() && !m.hasVehicle()
            && p.canInteractWithEntity(m,0) && p.canSee(m) && w.canPlayerModifyAt(p,m.getBlockPos());
    }
    static ActionResult interact(ServerWorld w,PlayerEntity p,MobEntity m,Hand hand,net.minecraft.util.hit.EntityHitResult hit) {
        boolean request=gesture(p,m,hand);
        var r=m.getAttached(RECORD);
        UUID id=p.getUuid();
        if(r!=null) {
            if(!consistent(w,m,r)) return reply(p,"conflict");
            // O camelo mantém o fluxo de entrada nativo, inclusive para a garupa.
            if (m instanceof CamelEntity && !request && !p.isSneaking() && p.getStackInHand(hand).isEmpty())
                return ActionResult.PASS;
            if (hand==Hand.MAIN_HAND && !p.isSneaking() && p.getMainHandStack().isEmpty()
                    && m.hasPassengers() && GroundMounts.saddled(m) && dev.wildbonds.mount.SeatDefinition.Pair.of(m)!=null)
                return SharedRide.board(w,p,m,r.ownerId().equals(id),hit);
            var progress=m.getAttachedOrElse(PROGRESS,Progress.INITIAL);
            if(!r.ownerId().equals(id)) {
                if(!progress.carers().contains(id)) return reply(p,"owned");
                if(!request || !eligible(w,p,m)) return reply(p,"care_only");
                var stack=p.getStackInHand(hand);
                if(!isGift(species(m),stack) || m.getHealth()>=m.getMaxHealth()) return reply(p,"care_only");
                if(m.getAttachedOrElse(CARE_AFTER,0L)>w.getTime()) return ActionResult.SUCCESS;
                m.setAttached(CARE_AFTER,w.getTime()+20);
                m.heal(1.0f);
                CompanionLife.fed(m,stack);
                stack.decrementUnlessCreative(1,p);
                return reply(p,"care");
            }
            ActionResult ride=GroundMounts.interact(w,p,m,hand,progress,hit);
            if(ride!=ActionResult.PASS) return ride;
            if(!request) return ActionResult.PASS;
            return reply(p,"bonded",MountCargo.level(m));
        }
        if(MountArmor.gesture(p,m,hand)) return reply(p,"armor_tame");
        if(!request) return ActionResult.PASS;
        if(!rules.enabled()) return reply(p,"disabled");
        if(!eligible(w,p,m)) return reply(p,"unavailable");
        var index=WorldBondIndex.of(w);
        if(!index.free(m.getUuid())) return reply(p,"conflict");
        if(index.count(id)>=rules.limitFor(id)) return reply(p,"full",rules.limitFor(id));
        String kind=species(m);
        if(Family.normal(m)&&nativeOwner(m)==null && !(m instanceof AllayEntity)) return ActionResult.PASS;
        if(BondRules.VANILLA.contains(kind)) {
            if (m instanceof CamelEntity camel && nativeOwner(m)==null && camel.getOwnerUuid()==null
                    && p.getMainHandStack().isOf(Items.CACTUS)) {
                camel.setOwnerUuid(id);
                camel.setTame(true);
                p.getMainHandStack().decrementUnlessCreative(1,p);
            }
            if(!id.equals(nativeOwner(m))) return reply(p,"owned");
            return finish(w,p,m,index);
        }
        var rule=rules.species().get(kind);
        if(rule==null) return ActionResult.PASS;
        long now=w.getTime();
        var book=m.getAttachedOrElse(TRUST,Trust.Book.EMPTY);
        var trust=book.get(id,now);
        if(trust.resistedUntil()>now) return reply(p,"resist");
        var item=p.getStackInHand(hand);
        if(item.isEmpty() && trust.score(rule)<100) return feedback(p,trust,rule);
        if(!habitat(m,p)) return reply(p,"habitat."+kind);
        if(!book.hasSpace(id,rules.candidates(),now)) return reply(p,"candidates");
        if(item.isEmpty()) {
            if(rule.hostile() && !trust.calming(now)) return reply(p,"renew");
            return finish(w,p,m,index);
        }
        if(!isGift(kind,item)) return ActionResult.PASS;
        if(!trust.canOffer(rule,now)) {
            if(trust.next()>now) return reply(p,"wait",(trust.next()-now+19)/20);
            return feedback(p,trust,rule);
        }
        var next=trust.gift(rule,now);
        m.setAttached(TRUST,book.with(next,now));
        watch(w,m);
        if(rule.hostile()) Bonds.calm(m,p);
        if(m instanceof IronGolemEntity && m.getHealth()<m.getMaxHealth()) m.heal(25);
        item.decrementUnlessCreative(1,p);
        w.spawnParticles(ParticleTypes.HAPPY_VILLAGER,m.getX(),m.getBodyY(1.1),m.getZ(),4,.25,.15,.25,.01);
        return feedback(p,next,rule);
    }
    private static ActionResult finish(ServerWorld w,PlayerEntity p,MobEntity m,WorldBondIndex index) {
        UUID owner=p.getUuid();
        var record=new BondRecord(1,UUID.randomUUID(),owner,1);
        if(m.hasAttached(RECORD) || !index.create(m,record,rules.limitFor(owner))) return reply(p,"conflict");
        m.setAttached(RECORD,record);
        m.setAttached(PROGRESS,Progress.INITIAL);
        m.removeAttached(TRUST);
        unwatch(w,m);
        protect(m);
        w.spawnParticles(ParticleTypes.HEART,m.getX(),m.getBodyY(1.2),m.getZ(),7,.4,.2,.4,0.01);
        if(FlightGear.small(m)) FieldTips.BAND.once(p);
        else if(MountSkills.supported(m)) FieldTips.TRAIN.once(p);
        return reply(p,"success",m.getDisplayName());
    }
    static ActionResult feedback(PlayerEntity p,Trust t,BondRules.Rule r) {
        return reply(p,"progress",Text.translatable("wildbonds.phase."+t.phase(r)),t.score(r),t.offers(),r.gifts(),
            (r.ticks()-Math.min(r.ticks(),t.active())+19)/20);
    }
    static ActionResult reply(PlayerEntity p,String message,Object... args) {
        p.sendMessage(Text.translatable("wildbonds.bond."+message,args),true);
        return ActionResult.SUCCESS;
    }
}
