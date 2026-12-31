package dev.wildbonds.persistence;

import dev.wildbonds.mount.*;
import dev.wildbonds.mount.SeatDefinition.Pair;
import java.util.UUID;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.*;
import static dev.wildbonds.persistence.Approach.reply;
import static dev.wildbonds.persistence.AttachmentStorage.RECORD;

/** Reserva de uma viagem. A lista de passageiros nativa continua sendo a fonte de ocupação. */
public final class SharedRide {
    private SharedRide() {}
    private record Invitation(UUID owner,UUID guest,long expires) {}
    private static final AttachmentType<Invitation> INVITE=AttachmentRegistry.create(Identifier.of("wildbonds","ride_invite"));
    private static final AttachmentType<UUID> GUEST=AttachmentRegistry.<UUID>builder()
        .syncWith(Uuids.PACKET_CODEC,AttachmentSyncPredicate.all()).buildAndRegister(Identifier.of("wildbonds","ride_guest"));
    private static final AttachmentType<Boolean> RIGHT=AttachmentRegistry.<Boolean>builder()
        .syncWith(PacketCodecs.BOOL,AttachmentSyncPredicate.all()).buildAndRegister(Identifier.of("wildbonds","ride_right"));
    private static final AttachmentType<Long> NEXT=AttachmentRegistry.create(Identifier.of("wildbonds","ride_swap_after"));

    static void init() {}

    public static boolean guest(MobEntity m,Entity rider) {
        return rider!=null && rider.getUuid().equals(m.getAttached(GUEST));
    }

    // Ao remontar depois de uma parada, o dono pode estar em segundo na lista do jogo.
    public static Entity pilot(MobEntity m) {
        Entity first=m.getFirstPassenger();
        if (!guest(m,first)) return first;
        var list=m.getPassengerList();
        return list.size()==2 ? list.get(1) : null;
    }

    public static SeatDefinition seat(MobEntity m,Entity rider) {
        Pair pair=Pair.of(m);
        if (pair==null) return null;
        boolean reverse=pair==Pair.GOLEM && m.getAttachedOrElse(RIGHT,false);
        return guest(m,rider)!=reverse ? pair.second : pair.first;
    }

    private static boolean owner(MobEntity m,PlayerEntity p) {
        var record=m.getAttached(RECORD);
        return m.getWorld() instanceof ServerWorld w && p.getWorld()==w && p.isAlive() && !p.isSpectator()
            && p.getVehicle()==m && pilot(m)==p && GroundMounts.active(m) && GroundMounts.saddled(m)
            && record!=null && record.ownerId().equals(p.getUuid()) && Bonds.consistent(w,m,record);
    }

    private static int result(PlayerEntity p,String key,boolean ok) {
        reply(p,key);
        return ok?1:0;
    }

    static int invite(PlayerEntity p,PlayerEntity q) {
        if (!(p.getVehicle() instanceof MobEntity m) || Pair.of(m)==null || !owner(m,p))
            return result(p,"pair_pilot",false);
        if (q==null) {
            m.removeAttached(INVITE);
            return result(p,"pair_cancel",true);
        }
        if (m.getPassengerList().size()!=1 || m.hasAttached(GUEST)) return result(p,"pair_full",false);
        if (p==q || !q.isAlive() || q.isSpectator() || q.hasVehicle() || q.getWorld()!=m.getWorld()
                || q.squaredDistanceTo(m)>256) return result(p,"pair_near",false);
        m.setAttached(INVITE,new Invitation(p.getUuid(),q.getUuid(),m.getWorld().getTime()+600));
        reply(q,"pair_offer",p.getDisplayName());
        return result(p,"pair_sent",true);
    }

    static int swap(PlayerEntity p) {
        if (!(p.getVehicle() instanceof MobEntity m) || Pair.of(m)!=Pair.GOLEM || !owner(m,p))
            return result(p,"pair_golem",false);
        long now=m.getWorld().getTime();
        if (MountStep.moving(m) || now<m.getAttachedOrElse(NEXT,0L) || !m.isOnGround() || m.getVelocity().horizontalLengthSquared()>.0004
                || !GroundSeat.IRON_GOLEM.ready(m) || m.handSwinging)
            return result(p,"pair_stop",false);
        for (Entity entity:m.getPassengerList()) {
            if (!(entity instanceof PlayerEntity rider) || !RidingSpace.fits(m,rider,GroundSeat.IRON_GOLEM))
                return result(p,"ceiling",false);
        }
        m.setAttached(RIGHT,!m.getAttachedOrElse(RIGHT,false));
        m.setAttached(NEXT,now+20);
        for (Entity entity:m.getPassengerList()) {
            m.updatePassengerPosition(entity);
            if (entity instanceof PlayerEntity rider) reply(rider,"pair_swap");
        }
        return 1;
    }

    static boolean waiting(MobEntity m) {
        return m.getPassengerList().size()==1 && guest(m,m.getFirstPassenger());
    }

    static ActionResult board(ServerWorld w,PlayerEntity p,MobEntity m,boolean returning,net.minecraft.util.hit.EntityHitResult hit) {
        if (m.getPassengerList().size()!=1) return reply(p,"pair_full");
        var pair=Pair.of(m);
        var seat=GroundSeat.forType(m.getType());
        var record=m.getAttached(RECORD);
        if (record==null || !Bonds.rules.enabled() || !GroundMounts.saddled(m) || pair==null
            || !Approach.inReach(w,p,m) || p.hasVehicle() || p.isSleeping() || p.hasPassengers()
            || !seat.fits(m) || !seat.ready(m) || !Bonds.consistent(w,m,record)
            || m.getAttachedOrElse(Bonds.PROGRESS,Progress.INITIAL).friendship()<GroundSeat.LEVEL)
            return reply(p,"unavailable");
        if (returning) {
            if (!waiting(m) || !record.ownerId().equals(p.getUuid())) return reply(p,"owned");
        } else {
            var invite=m.getAttached(INVITE);
            if (invite==null || !invite.guest.equals(p.getUuid()) || !invite.owner.equals(record.ownerId())
                || invite.expires<=w.getTime() || m.hasAttached(GUEST)
                || !(pilot(m) instanceof PlayerEntity driver) || !owner(m,driver))
                return reply(p,"pair_need");
        }
        if (!pair.clears(m.getScale(),m.getFirstPassenger().getWidth(),p.getWidth())
                || !RidingSpace.fits(m,p,seat)) return reply(p,"ceiling");
        // O limite genérico da entidade é um. A exceção só vale após todas as verificações acima.
        if (!returning) m.setAttached(GUEST,p.getUuid());
        if (!(p instanceof net.minecraft.server.network.ServerPlayerEntity rider?
                MountStep.prepare(rider,m,hit,true):p.startRiding(m,true))) {
            if (!returning) m.removeAttached(GUEST);
            return ActionResult.SUCCESS;
        }
        m.removeAttached(INVITE);
        if (returning) GroundMounts.resume(m,p,seat);
        m.updatePassengerPosition(p);
        return reply(p,returning?"riding":"pair_board");
    }

    static void leave(MobEntity m,Entity rider) {
        if (guest(m,rider)) m.removeAttached(GUEST);
        else {
            if (m.hasAttached(INVITE)) m.removeAttached(INVITE);
            if (waiting(m)) {
                MountSkills.release(m);
                brake(m);
                if (m.getFirstPassenger() instanceof PlayerEntity q) reply(q,"pair_wait");
            }
        }
        if (!m.hasPassengers()) {
            if (m.hasAttached(RIGHT)) m.removeAttached(RIGHT);
            if (m.hasAttached(NEXT)) m.removeAttached(NEXT);
        }
    }

    public static void brake(MobEntity m) {
        m.stopMovement();
        m.getNavigation().stop();
        m.setJumping(false);
        m.setForwardSpeed(0);
        m.setSidewaysSpeed(0);
        m.setVelocity(0,m.getVelocity().y,0);
    }
}
