package dev.wildbonds.network;

import dev.wildbonds.persistence.MountStep;
import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record SaddleInput(int mount, int keys) implements CustomPayload {
    public static final Id<SaddleInput> ID=new Id<>(Identifier.of("wildbonds","saddle_input"));
    public static final PacketCodec<RegistryByteBuf,SaddleInput> CODEC=PacketCodec.ofStatic(
        (b,v)->{b.writeVarInt(v.mount); b.writeByte(v.keys);}, b->new SaddleInput(b.readVarInt(),b.readUnsignedByte()));
    public Id<SaddleInput> getId(){return ID;}
    public static void register(){
        PayloadTypeRegistry.playC2S().register(ID,CODEC);
        ServerPlayNetworking.registerGlobalReceiver(ID,(v,c)->{
            var p=c.player();
            if(p.getVehicle() instanceof net.minecraft.entity.mob.MobEntity h
                    && h.getId()==v.mount && MountStep.supported(h)){
                if(v.keys==1)MountStep.cancel(p,true);
                if(v.keys==2)MountStep.exit(p,h);
            }
        });
    }
}
