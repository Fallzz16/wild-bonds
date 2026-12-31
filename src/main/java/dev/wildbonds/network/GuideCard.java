package dev.wildbonds.network;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Identifier;

public record GuideCard(String base,String form,int level,int slots,Text name,Text care,Text stats,Text progress)
        implements CustomPayload {
    public static final Id<GuideCard> ID=new Id<>(Identifier.of("wildbonds","field_guide"));
    public static final PacketCodec<RegistryByteBuf,GuideCard> CODEC=PacketCodec.ofStatic((b,v)->{
        b.writeString(v.base,64); b.writeString(v.form,64); b.writeVarInt(v.level); b.writeVarInt(v.slots);
        for (Text line:java.util.List.of(v.name,v.care,v.stats,v.progress)) TextCodecs.REGISTRY_PACKET_CODEC.encode(b,line);
    },b->new GuideCard(b.readString(64),b.readString(64),b.readVarInt(),b.readVarInt(),
        TextCodecs.REGISTRY_PACKET_CODEC.decode(b),TextCodecs.REGISTRY_PACKET_CODEC.decode(b),
        TextCodecs.REGISTRY_PACKET_CODEC.decode(b),TextCodecs.REGISTRY_PACKET_CODEC.decode(b)));
    @Override public Id<GuideCard> getId() { return ID; }
}
