package dev.wildbonds.network;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.*;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record Hello(int protocol, int schema, int count, String digest) implements CustomPayload {
    public static final int PROTOCOL = 53;
    public static final Id<Hello> ID = new Id<>(Identifier.of("wildbonds", "catalog_v33"));
    public static final PacketCodec<RegistryByteBuf,Hello> CODEC = PacketCodec.tuple(
        PacketCodecs.VAR_INT, Hello::protocol, PacketCodecs.VAR_INT, Hello::schema,
        PacketCodecs.VAR_INT, Hello::count, PacketCodecs.string(64), Hello::digest, Hello::new);
    @Override public Id<Hello> getId() { return ID; }
    public boolean compatible() {
        return protocol == PROTOCOL && schema == dev.wildbonds.api.SpeciesProfile.SCHEMA
                && count == 82 && digest != null && digest.matches("[0-9a-f]{64}");
    }
}
