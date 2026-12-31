package dev.wildbonds.network;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

/** O piloto recebe a origem da animação e uma única leitura por varredura. */
public final class Cockpit {
    private Cockpit() {}
    public static final int LINK=37;
    public static final int RANGE=16;

    public record Entry(int id,boolean boarding,Vec3d eye,float yaw,float pitch) implements CustomPayload {
        public static final Id<Entry> ID=new Id<>(Identifier.of("wildbonds","mech_entry"));
        public static final PacketCodec<RegistryByteBuf,Entry> CODEC=PacketCodec.ofStatic((b,v)->{
            b.writeVarInt(v.id);
            b.writeBoolean(v.boarding);
            if (v.boarding) {
                b.writeVec3d(v.eye);
                b.writeFloat(v.yaw);
                b.writeFloat(v.pitch);
            }
        },b->{
            int id=b.readVarInt();
            return b.readBoolean()?new Entry(id,true,b.readVec3d(),b.readFloat(),b.readFloat())
                :new Entry(id,false,Vec3d.ZERO,0,0);
        });
        @Override public Id<Entry> getId() { return ID; }
    }

    public record Contacts(int mount, java.util.List<Integer> allies, java.util.List<Integer> threats) implements CustomPayload {
        public static final Id<Contacts> ID=new Id<>(Identifier.of("wildbonds","mech_contacts"));
        public static final PacketCodec<RegistryByteBuf,Contacts> CODEC=PacketCodec.ofStatic((b,v)->{
            b.writeVarInt(v.mount);
            for (var ids:java.util.List.of(v.allies,v.threats)) {
                b.writeVarInt(ids.size());
                for (int id:ids) b.writeVarInt(id);
            }
        },b->new Contacts(b.readVarInt(),read(b),read(b)));
        private static java.util.List<Integer> read(RegistryByteBuf b) {
            int n=b.readVarInt();
            if (n<0 || n>48) throw new IllegalArgumentException("Contatos inválidos");
            var ids=new java.util.ArrayList<Integer>(n);
            for (int i=0;i<n;i++) ids.add(b.readVarInt());
            return ids;
        }
        @Override public Id<Contacts> getId() { return ID; }
    }
    public enum Metal { NONE, IRON, GOLD, COPPER, DEBRIS, NETHERITE }

    public record Reading(int id,Metal metal,BlockPos pos) implements CustomPayload {
        public static final Id<Reading> ID=new Id<>(Identifier.of("wildbonds","mech_metal"));
        public static final PacketCodec<RegistryByteBuf,Reading> CODEC=PacketCodec.ofStatic((b,v)->{
            b.writeVarInt(v.id);
            b.writeEnumConstant(v.metal);
            if (v.metal!=Metal.NONE) b.writeBlockPos(v.pos);
        },b->{
            int id=b.readVarInt();
            var type=b.readEnumConstant(Metal.class);
            return new Reading(id,type,type==Metal.NONE?BlockPos.ORIGIN:b.readBlockPos());
        });
        @Override public Id<Reading> getId() { return ID; }
    }
}
