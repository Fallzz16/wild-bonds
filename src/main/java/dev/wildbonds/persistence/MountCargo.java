package dev.wildbonds.persistence;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.screen.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.ItemScatterer;
import java.util.*;

final class MountCargo extends SimpleInventory {
    private static final Codec<MountCargo> CODEC = RecordCodecBuilder.create(i -> i.group(
        ItemStack.OPTIONAL_CODEC.listOf(18,54).validate(items -> switch (items.size()) {
            case 18,27,36,54 -> com.mojang.serialization.DataResult.success(items);
            default -> com.mojang.serialization.DataResult.error(() -> "Capacidade de carga inválida");
        }).fieldOf("slots").forGetter(c -> c.getHeldStacks()),
        Codec.unboundedMap(Codec.STRING,Codec.intRange(0,39)).optionalFieldOf("fractions",Map.of())
            .forGetter(c -> c.fractions)
    ).apply(i,MountCargo::new));
    private static final AttachmentType<MountCargo> CARGO = AttachmentRegistry.createPersistent(
        Identifier.of("wildbonds","cargo"),CODEC);
    private final Map<String,Integer> fractions = new HashMap<>();
    private MountCargo(List<ItemStack> stacks, Map<String,Integer> saved) {
        super(stacks.toArray(ItemStack[]::new));
        fractions.putAll(saved);
    }
    private MountCargo(int size) { super(size); }
    static void register() {}

    static MountCargo of(MobEntity m) {
        if (Mutation.of(m)!=Mutation.EREMITA)
            return m.getAttachedOrCreate(CARGO, () -> new MountCargo(capacity(Bonds.species(m))));
        var old=m.getAttached(CARGO);
        if (old!=null && old.size()==54) return old;
        var expanded=new MountCargo(54);
        if (old!=null) {
            for (int i=0;i<old.size();i++) expanded.setStack(i,old.getStack(i).copy());
            expanded.fractions.putAll(old.fractions);
        }
        m.setAttached(CARGO,expanded);
        return expanded;
    }

    static int capacity(String species) {
        return switch (species) {
            case "camel","ravager" -> 54;
            case "cow","mooshroom","sniffer","iron_golem","hoglin","polar_bear" -> 36;
            case "spider","dolphin","goat","turtle","strider" -> 18;
            default -> 27;
        };
    }

    static int level(MobEntity m) { return Math.min(dev.wildbonds.mount.GroundSeat.MAX_TRAINING,m.getAttachedOrElse(Bonds.PROGRESS,Progress.INITIAL).friendship()); }
    // Em quadragésimos para representar inclusive o bônus fracionário da madeira (1,175x).

    static int collect(MobEntity m, ItemStack stack, double ceiling) {
        if (stack.isEmpty()) return 0;
        int excess=0;
        MountCargo bag = of(m);
        String id = Registries.ITEM.getId(stack.getItem()).toString();
        int amount = stack.getCount() * MountBenefits.units(level(m),ceiling) + bag.fractions.getOrDefault(id,0);
        if (amount % 40 == 0) bag.fractions.remove(id);
        else bag.fractions.put(id,amount % 40);
        for (int n = amount/40; n>0; n-=stack.getMaxCount()) {
            ItemStack rest = bag.addStack(stack.copyWithCount(Math.min(n,stack.getMaxCount())));
            if (!rest.isEmpty()) {
                excess+=rest.getCount();
                ItemScatterer.spawn(m.getWorld(),m.getX(),m.getY(),m.getZ(),rest);
            }
        }
        return excess;
    }

    static int occupied(MobEntity m) {
        var bag=m.getAttached(CARGO);
        if(bag==null) return 0;
        int used=0;
        for(int i=0;i<bag.size();i++) if(!bag.getStack(i).isEmpty()) used++;
        return used;
    }
    static void transfer(MobEntity old, MobEntity replacement) {
        MountCargo bag = old.removeAttached(CARGO);
        if (bag != null) replacement.setAttached(CARGO,bag);
    }
    static void drop(MobEntity m) {
        MountCargo bag = m.removeAttached(CARGO);
        if (bag != null) ItemScatterer.spawn(m.getWorld(), m, bag);
    }
    void open(ServerPlayerEntity player, MobEntity animal) {
        int rows = size() / 9;
        var type = switch (rows) {
            case 2 -> ScreenHandlerType.GENERIC_9X2;
            case 3 -> ScreenHandlerType.GENERIC_9X3;
            case 4 -> ScreenHandlerType.GENERIC_9X4;
            case 6 -> ScreenHandlerType.GENERIC_9X6;
            default -> throw new IllegalStateException("Capacidade inválida");
        };
        Text name = Text.translatable("wildbonds.skill.cargo",animal.getName(), level(animal));
        player.openHandledScreen(new SimpleNamedScreenHandlerFactory((id,inv,p) ->
            new GenericContainerScreenHandler(type,id,inv,this,rows) {
                @Override public boolean canUse(PlayerEntity user) {
                    return user == player && animal.getAttached(CARGO) == MountCargo.this
                        && MountSkills.owns(player, animal) && player.squaredDistanceTo(animal) <= 64;
                }
            },name));
    }
}
