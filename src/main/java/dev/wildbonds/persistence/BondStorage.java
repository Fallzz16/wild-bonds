package dev.wildbonds.persistence;

import net.minecraft.entity.mob.MobEntity;
import java.util.Optional;

/** Sem setter público. */
public interface BondStorage {
    Optional<BondRecord> read(MobEntity mob);
}
