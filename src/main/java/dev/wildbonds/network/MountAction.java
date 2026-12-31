package dev.wildbonds.network;

import java.util.*;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public record MountAction(Kind action, boolean animalView) implements CustomPayload {
    public enum Kind { MAIN, SECOND, BAG, REPEAT, REPEAT_SECOND, SPECIAL, RELEASE, PUNCH_RELEASE, SLAM, TALENT }
    public static final Id<MountAction> ID = new Id<>(Identifier.of("wildbonds","mount_action"));
    public static final PacketCodec<RegistryByteBuf,MountAction> CODEC = PacketCodec.ofStatic(
        (b,v) -> { b.writeEnumConstant(v.action); b.writeBoolean(v.animalView); },
        b -> new MountAction(b.readEnumConstant(Kind.class), b.readBoolean()));
    @Override public Id<MountAction> getId() { return ID; }

    /** Início do golpe e alvo já calculado no servidor. */
    public record Strike(int animal,Vec3d point,int windup,int delay,boolean secondary) implements CustomPayload {
        public static final Id<Strike> ID = new Id<>(Identifier.of("wildbonds","harvest_strike"));
        public static final PacketCodec<RegistryByteBuf,Strike> CODEC = PacketCodec.ofStatic((b,v) -> {
            b.writeVarInt(v.animal);
            b.writeVec3d(v.point);
            b.writeVarInt(v.windup);
            b.writeVarInt(v.delay);
            b.writeBoolean(v.secondary);
        }, b -> new Strike(b.readVarInt(),b.readVec3d(),b.readVarInt(),b.readVarInt(),b.readBoolean()));
        @Override public Id<Strike> getId() { return ID; }
    }

    /** Batidas confirmadas pelo servidor. Zero cancela a sequência sem conceder itens. */
    public record Contact(int animal,int blows) implements CustomPayload {
        public static final Id<Contact> ID=new Id<>(Identifier.of("wildbonds","harvest_contact"));
        public static final PacketCodec<RegistryByteBuf,Contact> CODEC=PacketCodec.ofStatic((b,v)->{
            b.writeVarInt(v.animal);
            b.writeByte(v.blows);
        },b->new Contact(b.readVarInt(),b.readUnsignedByte()));
        @Override public Id<Contact> getId() { return ID; }
    }

    public record Gain(Identifier item,int count) {}
    public record Receipt(int animal,int changed,int excess,List<Gain> gains) implements CustomPayload {
        public static final Id<Receipt> ID=new Id<>(Identifier.of("wildbonds","harvest_receipt"));
        public static final PacketCodec<RegistryByteBuf,Receipt> CODEC=PacketCodec.ofStatic((b,v)->{
            b.writeVarInt(v.animal);
            b.writeVarInt(v.changed);
            b.writeVarInt(v.excess);
            b.writeVarInt(v.gains.size());
            for (var g:v.gains) { b.writeIdentifier(g.item); b.writeVarInt(g.count); }
        },b->{
            int id=b.readVarInt(),changed=b.readVarInt(),excess=b.readVarInt(),n=b.readVarInt();
            if (n<0 || n>54) throw new IllegalArgumentException("Resumo de coleta inválido");
            var gains=new ArrayList<Gain>(n);
            for (int i=0;i<n;i++) gains.add(new Gain(b.readIdentifier(),b.readVarInt()));
            return new Receipt(id,changed,excess,List.copyOf(gains));
        });
        @Override public Id<Receipt> getId() { return ID; }
    }

    public record Mark(BlockPos pos, int color) {}
    public record Scan(int animal, List<Mark> marks) implements CustomPayload {
        public static final Id<Scan> ID = new Id<>(Identifier.of("wildbonds","sniff"));
        public static final PacketCodec<RegistryByteBuf,Scan> CODEC = PacketCodec.ofStatic((b,v) -> {
            b.writeVarInt(v.animal);
            b.writeVarInt(v.marks.size());
            for (Mark m : v.marks) { b.writeBlockPos(m.pos); b.writeInt(m.color); }
        }, b -> {
            int id = b.readVarInt(), count = b.readVarInt();
            if (count < 0 || count > 512) throw new IllegalArgumentException("Farejada inválida");
            List<Mark> marks = new ArrayList<>(count);
            for (int i=0; i<count; i++) marks.add(new Mark(b.readBlockPos(),b.readInt()));
            return new Scan(id,List.copyOf(marks));
        });
        @Override public Id<Scan> getId() { return ID; }
    }
}
