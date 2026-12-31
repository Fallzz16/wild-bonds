package dev.wildbonds.persistence;

import com.mojang.serialization.*;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.UUID;

/** Identidade estável. A progressão é armazenada separadamente. */
public record BondRecord(int version, UUID creatureId, UUID ownerId, long revision) {
    public static final int VERSION = 1;
    static final Codec<UUID> ID = Codec.STRING.comapFlatMap(s -> {
        try {
            var id = UUID.fromString(s);
            if (id.toString().equalsIgnoreCase(s) && !id.equals(new UUID(0, 0))) return DataResult.success(id);
        } catch (IllegalArgumentException ignored) {}
        return DataResult.error(() -> "UUID inválido");
    }, UUID::toString);
    public static final Codec<BondRecord> CODEC = RecordCodecBuilder.create(i -> i.group(
        Codec.intRange(VERSION, VERSION).fieldOf("schema_version").forGetter(BondRecord::version),
        ID.fieldOf("creature_id").forGetter(BondRecord::creatureId),
        ID.fieldOf("owner_id").forGetter(BondRecord::ownerId),
        Codec.LONG.validate(v -> v >= 0 ? DataResult.success(v) : DataResult.error(() -> "Revisão negativa"))
                .fieldOf("revision").forGetter(BondRecord::revision)
    ).apply(i, BondRecord::new));
}
