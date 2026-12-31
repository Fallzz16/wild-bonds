package dev.wildbonds.mount;

import dev.wildbonds.persistence.Mutation;
import dev.wildbonds.persistence.Powers;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.*;
import net.minecraft.world.World;
import java.util.List;

/** O mesmo ponto de encaixe é usado na renderização, entrada e verificação de teto. */
public final class RidingSpace {
    private RidingSpace() {}

    private static boolean cockpit(MobEntity m,GroundSeat seat) {
        return seat==GroundSeat.IRON_GOLEM && Mutation.of(m)==Mutation.FERRABRAS;
    }

    public static Vec3d anchor(MobEntity m,GroundSeat seat) {
        if (seat==GroundSeat.AIR && dev.wildbonds.persistence.Flight.below(m)
                && m.getFirstPassenger() instanceof PlayerEntity p)
            return new Vec3d(0,-p.getHeight()+p.getVehicleAttachmentPos(m).y,0);
        if (cockpit(m,seat)) return new Vec3d(0,1.52*m.getScale(),0);
        if (seat == GroundSeat.SPIDER || Mutation.walking(m)) {
            WallPose pose = WallPose.get(m);
            if (pose != null) return pose.seat(m);
        }
        return seat.anchor(m);
    }
    public static Vec3d anchor(MobEntity m,GroundSeat seat,Entity rider) {
        if(FrostFrame.is(m)) return FrostFrame.read(m,0).feet(m,m.bodyYaw).add(rider.getVehicleAttachmentPos(m));
        var shared=dev.wildbonds.persistence.SharedRide.seat(m,rider);
        return shared==null ? anchor(m,seat) : shared.anchor(m,seat);
    }
    public static Box riderBox(MobEntity m,PlayerEntity p,GroundSeat seat) {
        Vec3d feet=m.getPos().add(anchor(m,seat,p)).subtract(p.getVehicleAttachmentPos(m));
        Box body = p.getDimensions(EntityPose.STANDING).getBoxAt(feet);
        if(FrostFrame.is(m)){
            if(Powers.frostTime(m,0)>=0 && Powers.frostTime(m,0)<FrostFrame.END)return FrostFrame.clearance(m,p);
            double margin=FrostFrame.MODEL*m.getScale()*3/16;
            return body.offset(m.getX()-body.getCenter().x,0,m.getZ()-body.getCenter().z).expand(margin,0,margin);
        }
        if (cockpit(m,seat) || Mutation.of(m)==Mutation.NEVASTRO || (seat.left == 0 && seat.forward == 0)) return body;
        // Reserva o espaço varrido durante uma volta, inclusive com a montaria parada.
        var pair=SeatDefinition.Pair.of(m);
        double sweep=pair==null ? Math.hypot(seat.left,seat.forward) :
            Math.max(Math.hypot(pair.first.left(),pair.first.forward()),Math.hypot(pair.second.left(),pair.second.forward()));
        if(Mutation.of(m)==Mutation.MORTE)sweep=Math.hypot(.595,.6175);
        double radius = sweep * m.getScale() + body.getLengthX() * .5;
        return new Box(m.getX() - radius, body.minY, m.getZ() - radius,
            m.getX() + radius, body.maxY, m.getZ() + radius);
    }
    public static boolean loaded(World world,Box box) {
        return world.isRegionLoaded(BlockPos.ofFloored(box.minX,box.minY,box.minZ),
            BlockPos.ofFloored(box.maxX,box.maxY,box.maxZ)) && world.getWorldBorder().contains(box);
    }
    public static boolean fits(MobEntity m,PlayerEntity p,GroundSeat seat) {
        var box=riderBox(m,p,seat);
        World w=m.getWorld();
        if (!loaded(w, box) || !w.isSpaceEmpty(p, box)) return false;
        return seat.swims() && m.isTouchingWater() ? !touchesLava(w, box) : !w.containsFluid(box);
    }

    /** A física nativa já limitou o corpo da criatura. O volume do piloto também precisa caber. */
    public static Vec3d clip(MobEntity m,PlayerEntity p,GroundSeat seat,Vec3d movement) {
        if(movement.lengthSquared()<1e-12) return movement;
        WallPose pose = WallPose.get(m);
        var box = pose != null ? pose.envelope(m,p) : riderBox(m,p,seat);
        if (seat == GroundSeat.DOLPHIN) {
            var orientation = DolphinPose.at(m, 1);
            if (orientation != null) box = DolphinPose.envelope(m, p, orientation, box);
        }
        World w=m.getWorld();
        if(!loaded(w,box.stretch(movement))) return Vec3d.ZERO;
        Vec3d safe=Entity.adjustMovementForCollisions(m,movement,box,w,List.of());
        if(safe.squaredDistanceTo(movement)<1e-12) return movement;
        if (pose != null || seat.swims() && m.isTouchingWater()) return safe;
        // Não manter a subida de um degrau quando o teto veta o deslocamento.
        if(movement.y>0 && m.isOnGround() && (movement.x!=0 || movement.z!=0)) return Vec3d.ZERO;
        if(movement.y<0 && (movement.x!=safe.x || movement.z!=safe.z)) {
            return Entity.adjustMovementForCollisions(m,new Vec3d(0,movement.y,0),m.getBoundingBox(),w,List.of());
        }
        return safe;
    }

    public static boolean touchesLava(World world, Box box) {
        return BlockPos.stream(BlockPos.ofFloored(box.minX, box.minY, box.minZ),
            BlockPos.ofFloored(box.maxX, box.maxY, box.maxZ))
            .anyMatch(pos -> world.getFluidState(pos).isIn(net.minecraft.registry.tag.FluidTags.LAVA));
    }

    public static Vec3d exit(MobEntity m,LivingEntity rider) {
        World w=m.getWorld();
        var origin=m.getBlockPos();
        for(int[] offset:Dismounting.getDismountOffsets(m.getHorizontalFacing())) {
            for(int dy:new int[]{0,1,-1}) {
                var at=origin.add(offset[0],dy,offset[1]);
                if(!w.isChunkLoaded(at) || !w.getFluidState(at).isEmpty()) continue;
                var pos=Dismounting.findRespawnPos(EntityType.PLAYER,w,at,true);
                if(pos==null || Math.abs(pos.y-m.getY())>1.01) continue;
                var box=rider.getDimensions(EntityPose.STANDING).getBoxAt(pos);
                if(!box.intersects(m.getBoundingBox()) && loaded(w,box)
                    && w.isSpaceEmpty(rider,box) && !w.containsFluid(box)) return pos;
            }
        }
        // A primeira fileira de blocos pode estar inteira sob o corpo de um mob largo.
        if (m.getScale()>1.05f || m.getType() == EntityType.RAVAGER || m.getType() == EntityType.SNIFFER
                || m.getType() == EntityType.IRON_GOLEM || m.getType() == EntityType.POLAR_BEAR) {
            for (Direction side : Direction.Type.HORIZONTAL) {
                double distance = (m.getWidth() + rider.getWidth()) * .5 + .12;
                Vec3d outward = Vec3d.of(side.getVector()).multiply(distance);
                Vec3d target = m.getPos().add(outward);
                for (int dy : new int[]{0, 1, -1}) {
                    BlockPos at = BlockPos.ofFloored(target).up(dy);
                    if (!w.isChunkLoaded(at) || !w.getFluidState(at).isEmpty()) continue;
                    Vec3d floor = Dismounting.findRespawnPos(EntityType.PLAYER, w, at, true);
                    if (floor == null || Math.abs(floor.y - m.getY()) > 1.01) continue;
                    Vec3d feet = new Vec3d(target.x, floor.y, target.z);
                    Box dest = rider.getDimensions(EntityPose.STANDING).getBoxAt(feet);
                    Box path = dest.offset(0, Math.max(0, m.getY() - floor.y), 0)
                        .stretch(outward.multiply(-1));
                    if (!dest.intersects(m.getBoundingBox()) && loaded(w, path.union(dest))
                        && w.isSpaceEmpty(rider, dest) && w.isSpaceEmpty(rider, path)
                        && !w.containsFluid(dest) && !w.containsFluid(path)) return feet;
                }
            }
        }
        if (!m.isInLava() && (m.isTouchingWater() || rider.isTouchingWater())) {
            Vec3d feet = m.getPassengerRidingPos(rider).subtract(rider.getVehicleAttachmentPos(m));
            Box standing = rider.getDimensions(EntityPose.STANDING).getBoxAt(feet);
            for (Direction side : Direction.Type.HORIZONTAL) {
                double distance = (m.getWidth() + rider.getWidth()) / 2.0 + .1;
                Vec3d offset = Vec3d.of(side.getVector()).multiply(distance);
                Box destination = standing.offset(offset);
                if (loaded(w, standing.stretch(offset)) && w.isSpaceEmpty(rider, destination)
                    && !touchesLava(w, destination)
                    && Entity.adjustMovementForCollisions(m, offset, standing, w, List.of()).equals(offset))
                    return feet.add(offset);
            }
            if (loaded(w, standing) && !standing.intersects(m.getBoundingBox())
                && w.isSpaceEmpty(rider, standing)
                && !touchesLava(w, standing))
                return feet;
        }
        return null;
    }
}
