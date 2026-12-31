package dev.wildbonds.network;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class Whistle {
    private Whistle() {}
    public static final int PAGE_SIZE = 5;
    public enum Action {
        CALL, CALL_ALL, FOLLOW, FOLLOW_ALL, GUARD, HOME, FREE, STAY_ALL, STAY, LIST, SET_HOME;
        public String key() { return "wildbonds.orders." + name().toLowerCase(Locale.ROOT); }
    }
    public record Request(Action action, int page) implements CustomPayload {
        public static final Id<Request> ID = new Id<>(Identifier.of("wildbonds","order"));
        public static final PacketCodec<RegistryByteBuf, Request> CODEC = PacketCodec.ofStatic(
            (b, r) -> { b.writeEnumConstant(r.action); b.writeVarInt(r.page); },
            b -> new Request(b.readEnumConstant(Action.class), b.readVarInt()));
        @Override public Id<Request> getId() { return ID; }
    }
    public record Inspect() implements CustomPayload {
        public static final Id<Inspect> ID=new Id<>(Identifier.of("wildbonds","inspect_orders"));
        public static final PacketCodec<RegistryByteBuf,Inspect> CODEC=PacketCodec.unit(new Inspect());
        @Override public Id<Inspect> getId() { return ID; }
    }
    public record Preview(int call,int follow,int stay,int home) implements CustomPayload {
        public static final Id<Preview> ID=new Id<>(Identifier.of("wildbonds","order_preview"));
        public static final PacketCodec<RegistryByteBuf,Preview> CODEC=PacketCodec.ofStatic((b,v)->{
            b.writeVarInt(v.call); b.writeVarInt(v.follow); b.writeVarInt(v.stay); b.writeVarInt(v.home);
        },b->new Preview(b.readVarInt(),b.readVarInt(),b.readVarInt(),b.readVarInt()));
        @Override public Id<Preview> getId() { return ID; }
    }
    public record Row(Text name, String dimension, BlockPos pos, float health, float max, int level, String mode) {}
    public record Roster(int page, int total, List<Row> rows) implements CustomPayload {
        public static final Id<Roster> ID = new Id<>(Identifier.of("wildbonds","roster"));
        public static final PacketCodec<RegistryByteBuf, Roster> CODEC = PacketCodec.ofStatic((b, r) -> {
            b.writeVarInt(r.page);
            b.writeVarInt(r.total);
            b.writeVarInt(r.rows.size());
            for (Row row : r.rows) {
                TextCodecs.REGISTRY_PACKET_CODEC.encode(b, row.name);
                b.writeString(row.dimension, 256);
                b.writeBlockPos(row.pos);
                b.writeFloat(row.health);
                b.writeFloat(row.max);
                b.writeVarInt(row.level);
                b.writeString(row.mode, 24);
            }
        }, b -> {
            int page = b.readVarInt(), total = b.readVarInt(), size = b.readVarInt();
            if (size < 0 || size > PAGE_SIZE) throw new IllegalArgumentException("Página inválida");
            var rows = new ArrayList<Row>();
            for (int i = 0; i < size; i++) {
                rows.add(new Row(TextCodecs.REGISTRY_PACKET_CODEC.decode(b), b.readString(256),
                    b.readBlockPos(), b.readFloat(), b.readFloat(), b.readVarInt(), b.readString(24)));
            }
            return new Roster(page, total, rows);
        });
        @Override public Id<Roster> getId() { return ID; }
    }

    // O cliente só pode confirmar a visibilidade de um destino proposto pelo servidor.
    public record Landing(int ticket, Vec3d center, float radius) implements CustomPayload {
        public static final Id<Landing> ID = new Id<>(Identifier.of("wildbonds","landing"));
        public static final PacketCodec<RegistryByteBuf, Landing> CODEC = PacketCodec.ofStatic(
            (b, r) -> { b.writeVarInt(r.ticket); b.writeVec3d(r.center); b.writeFloat(r.radius); },
            b -> new Landing(b.readVarInt(), b.readVec3d(), b.readFloat()));
        @Override public Id<Landing> getId() { return ID; }
    }
    public record Hidden(int ticket) implements CustomPayload {
        public static final Id<Hidden> ID = new Id<>(Identifier.of("wildbonds","hidden"));
        public static final PacketCodec<RegistryByteBuf, Hidden> CODEC = PacketCodec.ofStatic(
            (b, r) -> b.writeVarInt(r.ticket), b -> new Hidden(b.readVarInt()));
        @Override public Id<Hidden> getId() { return ID; }
    }
}
