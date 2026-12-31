package dev.wildbonds.persistence;

import net.fabricmc.fabric.api.attachment.v1.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;
import java.util.Optional;

public final class AttachmentStorage implements BondStorage {
    static final AttachmentType<BondRecord> RECORD = AttachmentRegistry.createPersistent(
            Identifier.of("wildbonds", "bond"), BondRecord.CODEC);
    @Override public Optional<BondRecord> read(MobEntity mob) {
        return Optional.ofNullable(mob.getAttached(RECORD));
    }
}
