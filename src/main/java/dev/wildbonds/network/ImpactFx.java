package dev.wildbonds.network;

import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.block.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

/** Um aviso por golpe. Só o cliente produz a trajetória dos fragmentos. */
public record ImpactFx(Kind kind,int caster,Vec3d origin,Vec3d target,float radius,int duration,int material) implements CustomPayload {
    public enum Kind {
        CABLE, SHIELD, LEAP, REEF, MAGMA, STORM, BLOOM, VORTEX, RAM, EMBERS, FROST, SPORES, SONAR,
        ENGINE, TREMOR, PUNCH, PARRY, MINING, WEB, CLAWS, BASH, SURF
    }
    public static final Id<ImpactFx> ID=new Id<>(Identifier.of("wildbonds","strike"));
    public static final PacketCodec<RegistryByteBuf,ImpactFx> CODEC=PacketCodec.ofStatic((b,v)->{
        b.writeEnumConstant(v.kind);
        b.writeVarInt(v.caster);
        b.writeVec3d(v.origin);
        b.writeVec3d(v.target);
        b.writeFloat(v.radius);
        b.writeVarInt(v.duration);
        b.writeVarInt(v.material);
    },b->new ImpactFx(b.readEnumConstant(Kind.class),b.readVarInt(),b.readVec3d(),b.readVec3d(),
        b.readFloat(),b.readVarInt(),b.readVarInt()));
    @Override public Id<ImpactFx> getId(){ return ID; }
    public static void send(MobEntity m,Kind kind,Vec3d origin,Vec3d target,double radius,int ticks,BlockState state){
        var fx=new ImpactFx(kind,m.getId(),origin,target,(float)radius,ticks,state==null?0:Block.getRawIdFromState(state));
        for(var player:PlayerLookup.tracking(m)){
            if(player!=m.getFirstPassenger() && player.squaredDistanceTo(m)<=48*48 && ServerPlayNetworking.canSend(player,ID))
                ServerPlayNetworking.send(player,fx);
        }
        if(m.getFirstPassenger() instanceof ServerPlayerEntity rider && ServerPlayNetworking.canSend(rider,ID))
            ServerPlayNetworking.send(rider,fx);
    }
    public static void at(MobEntity m,Kind kind,Vec3d point,double radius,int ticks){
        send(m,kind,m.getPos(),point,radius,ticks,null);
    }
}
