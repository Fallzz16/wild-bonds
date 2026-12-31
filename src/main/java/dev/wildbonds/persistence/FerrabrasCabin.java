package dev.wildbonds.persistence;

import dev.wildbonds.mount.GroundSeat;
import dev.wildbonds.mount.RidingSpace;
import dev.wildbonds.network.Cockpit;
import dev.wildbonds.network.Cockpit.Entry;
import dev.wildbonds.network.Cockpit.Reading;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

public final class FerrabrasCabin {
    private FerrabrasCabin() {}
    private static final AttachmentType<Long> LINK=AttachmentRegistry.<Long>builder()
        .syncWith(PacketCodecs.VAR_LONG,AttachmentSyncPredicate.all())
        .buildAndRegister(Identifier.of("wildbonds","mech_link"));

    static void register() {
        PayloadTypeRegistry.playS2C().register(Cockpit.Contacts.ID,Cockpit.Contacts.CODEC);
        PayloadTypeRegistry.playS2C().register(Entry.ID,Entry.CODEC);
        PayloadTypeRegistry.playS2C().register(Reading.ID,Reading.CODEC);
    }

    public static boolean behind(MobEntity m,PlayerEntity p) {
        Vec3d delta=p.getPos().subtract(m.getPos());
        double depth=-delta.dotProduct(Vec3d.fromPolar(0,m.bodyYaw));
        double d2=delta.horizontalLengthSquared();
        // Cone traseiro com alcance medido a partir da carcaça, inclusive na afinidade 5.
        return depth>0 && depth*depth>=.53*d2 && depth<=m.getWidth()*.5+2.65
            && p.getY()<m.getY()+m.getHeight() && p.getY()>=m.getY()-1.5;
    }

    public static void prompt(MobEntity mob) {
        if ((mob.age+mob.getId())%8!=0 || mob.hasPassengers() || !GroundMounts.saddled(mob)
                || Mutation.of(mob)!=Mutation.FERRABRAS || !(mob.getWorld() instanceof ServerWorld w)) return;
        var record=mob.getAttached(AttachmentStorage.RECORD);
        if (record==null || !(w.getPlayerByUuid(record.ownerId()) instanceof ServerPlayerEntity p)
                || p.hasVehicle() || p.isSneaking() || !behind(mob,p) || !Approach.eligible(w,p,mob)
                || !Bonds.consistent(w,mob,record) || !GroundSeat.IRON_GOLEM.ready(mob)
                || !GroundSeat.IRON_GOLEM.fits(mob) || !RidingSpace.fits(mob,p,GroundSeat.IRON_GOLEM)
                || mob.getAttachedOrElse(Bonds.PROGRESS,Progress.INITIAL).friendship()<GroundSeat.LEVEL) return;
        ServerPlayNetworking.send(p,new Entry(mob.getId(),false,Vec3d.ZERO,0,0));
    }

    static void enter(MobEntity m,ServerPlayerEntity p,Vec3d eye) {
        m.setAttached(LINK,m.getWorld().getTime()+Cockpit.LINK);
        m.setYaw(m.bodyYaw);
        m.setHeadYaw(m.bodyYaw);
        ServerPlayNetworking.send(p,new Entry(m.getId(),true,eye,p.getYaw(),p.getPitch()));
    }

    public static boolean linking(MobEntity m) {
        return m.hasAttached(LINK) && m.getWorld().getTime()<m.getAttachedOrThrow(LINK);
    }

    // Nunca envia dados do dono. Somente IDs da sessão, para o piloto e na linha de visão.
    static void contacts(ServerWorld world,MobEntity m,ServerPlayerEntity p) {
        if (m.age%6!=0) return;
        var allies=new java.util.ArrayList<Integer>();
        var threats=new java.util.ArrayList<Integer>();
        var eye=m.getEyePos();
        var box=new net.minecraft.util.math.Box(eye,eye).expand(24);
        for (var mob:world.getEntitiesByClass(MobEntity.class,box,e->e!=m && e.isAlive() && !e.isInvisibleTo(p))) {
            var record=mob.getAttached(AttachmentStorage.RECORD);
            boolean ally=mob.isTeammate(p) || p.getUuid().equals(Bonds.nativeOwner(mob))
                || record!=null && p.getUuid().equals(record.ownerId()) && Bonds.consistent(world,mob,record);
            boolean attacking=mob.getTarget()==p || mob.getTarget()==m;
            if ((!ally && !attacking) || !m.canSee(mob)) continue;
            var list=attacking ? threats : allies;
            if (list.size()<48) list.add(mob.getId());
        }
        ServerPlayNetworking.send(p,new Cockpit.Contacts(m.getId(),allies,threats));
    }

    static void clear(MobEntity m) {
        if (m.hasAttached(LINK)) m.removeAttached(LINK);
    }
}
