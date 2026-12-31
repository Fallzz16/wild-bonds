package dev.wildbonds.network;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

/** Intenção de mergulho ou de descida pelo fio. O servidor resolve montaria, posição e velocidade. */
public record DiveInput(int vehicleId, boolean held) implements CustomPayload {
    public static final Id<DiveInput> ID = new Id<>(Identifier.of("wildbonds", "dive_input"));
    public static final PacketCodec<RegistryByteBuf, DiveInput> CODEC = PacketCodec.tuple(
        PacketCodecs.VAR_INT, DiveInput::vehicleId, PacketCodecs.BOOL, DiveInput::held, DiveInput::new);

    @Override public Id<DiveInput> getId() { return ID; }
}
