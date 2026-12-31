package dev.wildbonds.persistence;

import com.mojang.serialization.DataResult;
import java.util.List;
import java.util.Map;
import java.util.IdentityHashMap;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.entity.attribute.*;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.HorseEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.*;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameRules;

/** O servidor conserva a peça inteira. Cada espécie sincroniza apenas o índice do metal. */
public enum MountArmor {
    GOLEM("golem",EntityType.IRON_GOLEM), POLAR_BEAR("polar_bear",EntityType.POLAR_BEAR),
    COW("cow",EntityType.COW), MOOSHROOM("mooshroom",EntityType.MOOSHROOM),
    PANDA("panda",EntityType.PANDA), HOGLIN("hoglin",EntityType.HOGLIN),
    SPIDER("spider",EntityType.SPIDER), RAVAGER("ravager",EntityType.RAVAGER),
    SNIFFER("sniffer",EntityType.SNIFFER), SHEEP("sheep",EntityType.SHEEP),
    GOAT("goat",EntityType.GOAT), TURTLE("turtle",EntityType.TURTLE),
    DOLPHIN("dolphin",EntityType.DOLPHIN), HORSE("horse",EntityType.HORSE),
    CAMEL("camel",EntityType.CAMEL), PIG("pig",EntityType.PIG), STRIDER("strider",EntityType.STRIDER),
    FLEX("flex",null);

    private static final Map<EntityType<?>,MountArmor> BY_TYPE=new IdentityHashMap<>();
    static { for (var suit:values()) if(suit.type!=null)BY_TYPE.put(suit.type,suit); }
    public static MountArmor forType(EntityType<?> type) { return BY_TYPE.get(type); }

    // A ordem 1 a 4 permanece compatível com os golems das prévias anteriores.
    private enum Metal {
        IRON("iron",8,0,15), GOLD("gold",10,1,20),
        DIAMOND("diamond",16,2,25), NETHERITE("netherite",20,4,30),
        DAWN("dawn",13,2,24), TIDE("tide",12,3,20);

        final String name;
        final int defense,toughness,spikes;
        Metal(String name,int defense,int toughness,int spikes) {
            this.name=name;
            this.defense=defense;
            this.toughness=toughness;
            this.spikes=spikes;
        }
    }

    public static final class Plating extends Item {
        private final MountArmor fit;
        private final Metal metal;
        public final Identifier texture;

        private Plating(MountArmor fit,Metal metal) {
            super(metal==Metal.NETHERITE ? new Settings().maxCount(1).fireproof() : new Settings().maxCount(1));
            this.fit=fit;
            this.metal=metal;
            texture=id("textures/entity/"+(fit==FLEX?"horse":fit.name)+"_armor/"+metal.name+".png");
        }

        public String material() { return metal.name; }

        @Override public void appendTooltip(ItemStack stack,TooltipContext context,List<Text> tooltip,TooltipType type) {
            String prefix=fit==POLAR_BEAR ? "wildbonds.armor.bear." : "wildbonds.armor.";
            tooltip.add(Text.translatable("wildbonds.armor.stats",metal.defense,metal.toughness).formatted(Formatting.AQUA));
            if(fit==FLEX)tooltip.add(Text.literal("Para qualquer adulto vinculado, inclusive híbridos.").formatted(Formatting.GRAY));
            else if (fit==POLAR_BEAR || fit==GOLEM) {
                tooltip.add(Text.translatable(prefix+"spikes",metal.spikes).formatted(Formatting.GOLD));
                tooltip.add(Text.translatable(prefix+"equip").formatted(Formatting.GRAY));
            } else {
                tooltip.add(Text.translatable("wildbonds.armor.equip_mount",fit.type.getName()).formatted(Formatting.GRAY));
            }
            tooltip.add(Text.translatable("wildbonds.armor.remove").formatted(Formatting.GRAY));
        }
    }

    private final String name;
    private final EntityType<?> type;
    private final Plating[] pieces=new Plating[Metal.values().length];
    private final Identifier bonus;
    private final AttachmentType<ItemStack> slot;
    private final AttachmentType<Integer> look;

    private static Identifier id(String path) { return Identifier.of("wildbonds",path); }

    MountArmor(String name,EntityType<?> type) {
        this.type=type;
        this.name=name;
        bonus=id(name+"_plating");
        for (Metal metal:Metal.values()) pieces[metal.ordinal()]=new Plating(this,metal);
        slot=AttachmentRegistry.createPersistent(id(name+"_armor"),ItemStack.CODEC.validate(s ->
            s.getCount()==1 && accepts(s) ? DataResult.success(s) : DataResult.error(()->"Armadura incompatível com "+name)));
        look=AttachmentRegistry.<Integer>builder().syncWith(PacketCodecs.VAR_INT,AttachmentSyncPredicate.all())
            .buildAndRegister(id(name+"_metal"));
    }

    private boolean accepts(ItemStack stack) {
        return stack.getItem() instanceof Plating plate && (plate.fit==this || plate.fit==FLEX);
    }

    private static MountArmor of(MobEntity m) {
        return BY_TYPE.getOrDefault(m.getType(),FLEX);
    }

    static void register() {
        for (var fit:values()) for (var piece:fit.pieces)
            Registry.register(Registries.ITEM,id(fit.name+"_armor_"+piece.metal.name),piece);
        ServerLivingEntityEvents.AFTER_DAMAGE.register((victim,source,base,taken,shield) -> {
            if (!(victim instanceof MobEntity m) || shield || taken<=0
                    || (of(m)!=GOLEM && of(m)!=POLAR_BEAR)
                    || !(source.isOf(DamageTypes.MOB_ATTACK) || source.isOf(DamageTypes.MOB_ATTACK_NO_AGGRO)
                         || source.isOf(DamageTypes.STING))
                    || !(source.getSource() instanceof HostileEntity enemy) || source.getAttacker()!=enemy
                    || !enemy.isAlive() || enemy.hasPassengers() || enemy.hasVehicle()) return;
            var piece=equipped(m);
            if (piece==null || !m.hasAttached(piece.fit.slot) || !MountSkills.valid(m)
                    || Bonds.blocked(m,enemy) || Bonds.nativeOwner(enemy)!=null) return;
            Vec3d front=Vec3d.fromPolar(0,m.bodyYaw);
            Vec3d side=new Vec3d(front.z,0,-front.x);
            Vec3d direction=enemy.getPos().subtract(m.getPos()).multiply(1,0,1).normalize();
            // Dois setores de 90° nos flancos do urso. O golem mantém o cone traseiro de 120°.
            double across=side.dotProduct(direction);
            boolean bear=piece.fit==POLAR_BEAR;
            if (bear ? Math.abs(across)<Math.sqrt(.5) : front.dotProduct(direction)>-.5) return;
            if (enemy.damage(m.getDamageSources().thorns(m),taken*piece.metal.spikes/100f)) {
                var at=bear ? m.getPos().add(side.multiply(Math.copySign(m.getWidth()*.6,across)))
                    : m.getPos().subtract(front.multiply(.55*m.getScale()));
                ((ServerWorld)m.getWorld()).spawnParticles(ParticleTypes.CRIT,at.x,at.y+m.getHeight()*.63,at.z,7,.24,.23,.15,.08);
                m.playSound(SoundEvents.ENCHANT_THORNS_HIT,.65f,.85f);
            }
        });
    }

    public static Plating equipped(MobEntity m) {
        var fit=of(m);
        if (fit==null) return null;
        int index=m.getAttachedOrElse(fit.look,0);
        return index>0 && index<=fit.pieces.length ? fit.pieces[index-1] : null;
    }

    public static void portrait(MobEntity source,MobEntity copy){
        var fit=of(source);
        if(source.getWorld().isClient && copy.getType()==source.getType() && source.hasAttached(fit.look))
            copy.setAttached(fit.look,source.getAttachedOrThrow(fit.look));
    }
    static Plating actual(MobEntity m) {
        var stack=m.getAttached(of(m).slot);
        return stack!=null && stack.getItem() instanceof Plating plate?plate:null;
    }

    private void apply(MobEntity m,RegistryEntry<EntityAttribute> key,int amount) {
        var attr=m.getAttributeInstance(key);
        if (attr==null) return;
        attr.removeModifier(bonus);
        if (amount>0) attr.addTemporaryModifier(new EntityAttributeModifier(bonus,amount,EntityAttributeModifier.Operation.ADD_VALUE));
    }

    static void refresh(MobEntity m) {
        var fit=of(m);
        if (fit==null) return;
        var stack=m.getAttached(fit.slot);
        var metal=stack!=null && fit.accepts(stack) ? ((Plating)stack.getItem()).metal : null;
        fit.apply(m,EntityAttributes.GENERIC_ARMOR,metal==null ? 0 : metal.defense);
        fit.apply(m,EntityAttributes.GENERIC_ARMOR_TOUGHNESS,metal==null ? 0 : metal.toughness);
        if (metal!=null) m.setAttached(fit.look,metal.ordinal()+1);
        else if (m.hasAttached(fit.look)) m.removeAttached(fit.look);
    }

    static boolean gesture(PlayerEntity p,MobEntity m,Hand hand) {
        return of(m)!=null && hand==Hand.MAIN_HAND && (p.getMainHandStack().getItem() instanceof Plating
            || p.isSneaking() && p.getMainHandStack().isOf(Items.IRON_NUGGET) && equipped(m)!=null);
    }

    /** O vínculo, o dono e o alcance já foram validados antes de consumir o item. */
    static ActionResult interact(PlayerEntity p,MobEntity m) {
        var fit=of(m);
        if (fit==null) return ActionResult.PASS;
        var held=p.getMainHandStack();
        var old=m.getAttached(fit.slot);
        if (p.isSneaking() && held.isOf(Items.IRON_NUGGET) && old!=null) {
            m.removeAttached(fit.slot);
            refresh(m);
            p.getInventory().offerOrDrop(old);
            m.playSound(SoundEvents.BLOCK_CHAIN_BREAK,.8f,.9f);
            return Approach.reply(p,"armor_removed");
        }
        if (!(held.getItem() instanceof Plating)) return ActionResult.PASS;
        if (!fit.accepts(held)) return Approach.reply(p,"armor_fit");
        if (!m.getEquippedStack(EquipmentSlot.BODY).isEmpty() && !(m instanceof net.minecraft.entity.passive.LlamaEntity))
            return Approach.reply(p,"armor_horse");
        if (old!=null && old.isOf(held.getItem())) return Approach.reply(p,"armor_same");
        var stack=held.copyWithCount(1);
        m.setAttached(fit.slot,stack);
        held.decrementUnlessCreative(1,p);
        refresh(m);
        if (old!=null) p.getInventory().offerOrDrop(old);
        m.playSound(SoundEvents.BLOCK_ANVIL_PLACE,.45f,1.28f);
        if(p instanceof net.minecraft.server.network.ServerPlayerEntity user)CompanionLife.award(user,"outfit");
        return Approach.reply(p,"armor_on",stack.getName());
    }

    static void release(MobEntity from,MobEntity replacement) {
        var fit=of(from);
        if (fit==null || !from.hasAttached(fit.slot)) return;
        var armor=from.removeAttached(fit.slot);
        refresh(from);
        if (replacement!=null && of(replacement)==fit && !replacement.hasAttached(fit.slot)) {
            replacement.setAttached(fit.slot,armor);
            refresh(replacement);
        } else if (replacement!=null || from.getWorld().getGameRules().getBoolean(GameRules.DO_MOB_LOOT)) {
            from.dropStack(armor);
        }
    }
}
