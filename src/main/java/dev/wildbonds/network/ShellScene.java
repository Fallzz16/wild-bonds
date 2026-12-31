package dev.wildbonds.network;

import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

/** A câmera segue a viagem confirmada pelo servidor, sem antecipar a mudança de dimensão. */
public record ShellScene(int player, Phase phase, Vec3d point) implements CustomPayload {
    public enum Phase { PULL, LAND, CANCEL, CUT, SPIT }
    public static final int TICKS=18;
    public static final Id<ShellScene> ID=new Id<>(Identifier.of("wildbonds","shell_scene"));
    public static final PacketCodec<RegistryByteBuf,ShellScene> CODEC=PacketCodec.ofStatic((b,v)->{
        b.writeVarInt(v.player);
        b.writeEnumConstant(v.phase);
        b.writeVec3d(v.point);
    },b->new ShellScene(b.readVarInt(),b.readEnumConstant(Phase.class),b.readVec3d()));
    @Override public Id<ShellScene> getId(){ return ID; }

    public static void send(ServerPlayerEntity p,Phase phase,Vec3d point) {
        var packet=new ShellScene(p.getId(),phase,point);
        if(ServerPlayNetworking.canSend(p,ID)) ServerPlayNetworking.send(p,packet);
        if(phase!=Phase.LAND && phase!=Phase.CUT) for(var other:PlayerLookup.tracking(p))
            if(other!=p && ServerPlayNetworking.canSend(other,ID)) ServerPlayNetworking.send(other,packet);
    }
}
