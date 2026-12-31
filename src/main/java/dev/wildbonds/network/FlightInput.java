package dev.wildbonds.network;

import dev.wildbonds.persistence.GroundMounts;
import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record FlightInput(int mount, int keys) implements CustomPayload {
    public static final Id<FlightInput> ID=new Id<>(Identifier.of("wildbonds","flight_input"));
    public static final PacketCodec<RegistryByteBuf,FlightInput> CODEC=PacketCodec.ofStatic(
        (b,v)->{b.writeVarInt(v.mount); b.writeByte(v.keys);}, b->new FlightInput(b.readVarInt(),b.readUnsignedByte()));
    public Id<FlightInput> getId(){return ID;}
    public static void register(){
        PayloadTypeRegistry.playC2S().register(ID,CODEC);
        ServerPlayNetworking.registerGlobalReceiver(ID,(v,c)->GroundMounts.flightInput(c.player(),v.mount,v.keys));
    }
}
