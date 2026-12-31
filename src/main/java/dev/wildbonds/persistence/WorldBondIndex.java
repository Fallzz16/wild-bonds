package dev.wildbonds.persistence;

import com.mojang.serialization.*;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.nbt.*;
import net.minecraft.registry.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.PersistentState;
import dev.wildbonds.core.WildBonds;
import java.util.*;

/** Índice global, inclusive quando o chunk está descarregado. Não possui inventário. */
public final class WorldBondIndex extends PersistentState {
    private static final Type<WorldBondIndex> TYPE = new Type<>(WorldBondIndex::new,WorldBondIndex::load,null);
    private final Map<UUID,Entry> byId=new HashMap<>();
    private final Map<UUID,UUID> byEntity=new HashMap<>();
    private final Map<UUID,Set<UUID>> byOwner=new HashMap<>();
    private boolean corrupt;
    public record Entry(BondRecord record,UUID entity,String type,String dimension,long position,long seen,boolean dead,
                        String name,float health,float max,int level) {
        static final Codec<Entry> CODEC = RecordCodecBuilder.create(i -> i.group(
            BondRecord.CODEC.fieldOf("bond").forGetter(Entry::record),
            BondRecord.ID.fieldOf("entity").forGetter(Entry::entity),
            Codec.STRING.fieldOf("species").forGetter(Entry::type),
            Codec.STRING.fieldOf("dimension").forGetter(Entry::dimension),
            Codec.LONG.fieldOf("pos").forGetter(Entry::position),
            Codec.LONG.fieldOf("seen").forGetter(Entry::seen),
            Codec.BOOL.fieldOf("dead").forGetter(Entry::dead),
            Codec.STRING.optionalFieldOf("name","").forGetter(Entry::name),
            Codec.FLOAT.optionalFieldOf("health",-1f).forGetter(Entry::health),
            Codec.FLOAT.optionalFieldOf("max_health",0f).forGetter(Entry::max),
            Codec.INT.optionalFieldOf("friendship",0).forGetter(Entry::level)
        ).apply(i,Entry::new));
        static Entry snapshot(MobEntity mob,BondRecord record,boolean dead) {
            return new Entry(record,mob.getUuid(),Registries.ENTITY_TYPE.getId(mob.getType()).toString(),
                mob.getWorld().getRegistryKey().getValue().toString(),mob.getBlockPos().asLong(),mob.getWorld().getTime(),dead,
                mob.hasCustomName() ? mob.getName().getString() : "",mob.getHealth(),mob.getMaxHealth(),
                mob.getAttachedOrElse(Bonds.PROGRESS,Progress.INITIAL).friendship());
        }
    }
    public static WorldBondIndex of(ServerWorld level) {
        return level.getServer().getOverworld().getPersistentStateManager().getOrCreate(TYPE,"wildbonds_index");
    }
    private static WorldBondIndex load(NbtCompound nbt,RegistryWrapper.WrapperLookup registries) {
        try {
            if(nbt.getInt("schema")!=1 || !(nbt.get("entries") instanceof NbtList)) throw new IllegalArgumentException("Formato inválido");
            var index=new WorldBondIndex();
            for(var row:Entry.CODEC.listOf().parse(NbtOps.INSTANCE,nbt.get("entries")).getOrThrow()) {
                if(index.byId.containsKey(row.record.creatureId()) || index.byEntity.containsKey(row.entity))
                    throw new IllegalArgumentException("Identidade duplicada");
                index.insert(row);
            }
            return index;
        } catch(RuntimeException ex) {
            WildBonds.LOG.error("Índice inválido. Vínculos bloqueados para preservar o arquivo.",ex);
            var locked=new WorldBondIndex();
            locked.corrupt=true;
            return locked;
        }
    }
    @Override public NbtCompound writeNbt(NbtCompound nbt,RegistryWrapper.WrapperLookup registries) {
        if(corrupt) throw new IllegalStateException("Índice bloqueado");
        nbt.putInt("schema",1);
        nbt.put("entries",Entry.CODEC.listOf().encodeStart(NbtOps.INSTANCE,List.copyOf(byId.values())).getOrThrow());
        return nbt;
    }
    private void insert(Entry e) {
        var id=e.record.creatureId();
        var previous=byId.put(id,e);
        if(previous!=null) {
            byEntity.remove(previous.entity);
            var owned=byOwner.get(previous.record.ownerId());
            if(owned!=null) owned.remove(id);
        }
        byEntity.put(e.entity,id);
        if(!e.dead) byOwner.computeIfAbsent(e.record.ownerId(),k->new HashSet<>()).add(id);
    }
    public int count(UUID owner){return byOwner.getOrDefault(owner,Set.of()).size();}
    List<Entry> owned(UUID owner) {
        if (corrupt) return List.of();
        return byOwner.getOrDefault(owner, Set.of()).stream().map(byId::get)
            .sorted(Comparator.comparing(Entry::entity)).toList();
    }
    public boolean free(UUID entity){return !corrupt && !byEntity.containsKey(entity);}
    public boolean matches(MobEntity mob,BondRecord r) {
        var entry=byId.get(r.creatureId());
        return !corrupt && entry!=null && !entry.dead && entry.record.equals(r) && entry.entity.equals(mob.getUuid())
                && entry.type.equals(Registries.ENTITY_TYPE.getId(mob.getType()).toString());
    }
    boolean deceased(UUID bond){
        var e=byId.get(bond);
        return !corrupt&&e!=null&&e.dead;
    }
    boolean deceasedOwnedBy(UUID bond,UUID owner) {
        var e=byId.get(bond);
        return !corrupt && e!=null && e.dead && e.record.ownerId().equals(owner);
    }
    boolean reassign(MobEntity mob,BondRecord old,BondRecord next) {
        if(!matches(mob,old) || !old.creatureId().equals(next.creatureId())) return false;
        insert(Entry.snapshot(mob,next,false));
        markDirty();
        return true;
    }
    boolean create(MobEntity mob,BondRecord r,int limit) {
        if(!free(mob.getUuid()) || count(r.ownerId())>=limit || byId.containsKey(r.creatureId())) return false;
        BreedingPace.nameNew(mob,r.creatureId());
        Atlas.markCompanion(mob);
        insert(Entry.snapshot(mob,r,false));
        CompanionLife.linked(mob,r.ownerId());
        Atlas.remember(mob,r);
        markDirty();
        return true;
    }
    void update(MobEntity mob,BondRecord r,boolean dead) {
        if(!matches(mob,r)) return;
        Entry row=Entry.snapshot(mob,r,dead);
        if(!byId.get(r.creatureId()).equals(row)) { insert(row); markDirty(); }
    }
    boolean convert(MobEntity old,MobEntity replacement,BondRecord r) {
        if(!matches(old,r) || !free(replacement.getUuid())) return false;
        insert(Entry.snapshot(replacement,r,false));
        markDirty();
        return true;
    }
}
