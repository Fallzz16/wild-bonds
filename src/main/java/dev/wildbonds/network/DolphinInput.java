package dev.wildbonds.network;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

/** Um sentido de nado, sem coordenadas, velocidade ou autorização para mover. */
public record DolphinInput(int vehicleId, long orientation) implements CustomPayload {
    public static final Id<DolphinInput> ID = new Id<>(Identifier.of("wildbonds","dolphin_input"));
    public static final PacketCodec<RegistryByteBuf,DolphinInput> CODEC = PacketCodec.ofStatic(
        (b, v) -> { b.writeVarInt(v.vehicleId); b.writeLong(v.orientation); },
        b -> new DolphinInput(b.readVarInt(), b.readLong()));
    @Override public Id<DolphinInput> getId() { return ID; }
}
