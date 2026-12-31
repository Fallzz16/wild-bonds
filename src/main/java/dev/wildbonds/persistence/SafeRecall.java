package dev.wildbonds.persistence;

import dev.wildbonds.network.Whistle.Landing;
import java.util.*;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;

/** O servidor escolhe e revalida o ponto. A câmera do dono pode vetar a chegada. */
final class SafeRecall {
    private record Offer(UUID mob, Identifier world, Vec3d feet, long expires) {}
    private static final AttachmentType<Map<Integer,Offer>> PENDING = AttachmentRegistry.create(
        Identifier.of("wildbonds","pending_arrivals"));
    private static final AttachmentType<Integer> ACTIVE = AttachmentRegistry.create(
        Identifier.of("wildbonds","arrival_ticket"));
    static void cancel(MobEntity mob) {
        if (mob.hasAttached(ACTIVE)) mob.removeAttached(ACTIVE);
    }
    private static final int[] LEVELS = {0, 1, -1, 2, -2};

    static void offer(ServerPlayerEntity player, MobEntity mob, long now) {
        if (!CompanionOrders.recalling(mob, player) || player.distanceTo(mob) <= CompanionOrders.arrivalRange(mob)
                || !ServerPlayNetworking.canSend(player, Landing.ID)) return;
        Map<Integer,Offer> pending = player.getAttachedOrCreate(PENDING, HashMap::new);
        pending.values().removeIf(o -> o.expires < now || o.mob.equals(mob.getUuid()));
        if (pending.size() >= 32) return;
        Vec3d back = Vec3d.fromPolar(0, player.getYaw()).multiply(-1);
        Vec3d side = new Vec3d(back.z, 0, -back.x);
        for (int i = 0; i < 12; i++) {
            int slot = Math.floorMod(mob.getId() + i + (int)(now / 60), 12);
            Vec3d candidate = player.getPos().add(back.multiply(7 + slot / 4 * 2))
                .add(side.multiply((slot % 4 - 1.5) * 1.75));
            for (int dy : LEVELS) {
                Vec3d feet = Vec3d.ofBottomCenter(BlockPos.ofFloored(candidate).up(dy));
                if (!safe(player, mob, feet)) continue;
                int ticket = player.getRandom().nextInt();
                mob.setAttached(ACTIVE, ticket);
                pending.put(ticket, new Offer(mob.getUuid(), player.getWorld().getRegistryKey().getValue(),
                    feet, now + 12));
                Box box = mob.getBoundingBox().offset(feet.subtract(mob.getPos()));
                ServerPlayNetworking.send(player, new Landing(ticket, box.getCenter(), radius(mob)));
                return;
            }
        }
    }

    static void confirm(ServerPlayerEntity p, int ticket) {
        var pending = p.getAttached(PENDING);
        if (pending == null) return;
        Offer offer = pending.remove(ticket);
        ServerWorld w = p.getServerWorld();
        if (offer == null || !p.isAlive() || p.isSpectator() || offer.expires < w.getTime()
                || !offer.world.equals(w.getRegistryKey().getValue())
                || !(w.getEntity(offer.mob) instanceof MobEntity mob)
                || !Objects.equals(mob.getAttached(ACTIVE), ticket)
                || !CompanionOrders.recalling(mob, p) || p.distanceTo(mob) <= CompanionOrders.arrivalRange(mob)
                || !safe(p, mob, offer.feet)) return;
        cancel(mob);
        mob.getNavigation().stop();
        mob.setVelocity(Vec3d.ZERO);
        mob.fallDistance = 0;
        mob.requestTeleport(offer.feet.x, offer.feet.y, offer.feet.z);
    }

    private static float radius(MobEntity mob) {
        return .65f + (float)Math.hypot(mob.getWidth() * .72, mob.getHeight() * .5);
    }

    static boolean safe(ServerPlayerEntity player, MobEntity m, Vec3d feet) {
        ServerWorld world = player.getServerWorld();
        Box body = m.getBoundingBox().offset(feet.subtract(m.getPos()));
        Vec3d delta = body.getCenter().subtract(player.getEyePos());
        double distance = delta.length();
        if (distance > 13 || distance < 5 || !Double.isFinite(distance)
                || !(delta.dotProduct(Vec3d.fromPolar(0, player.getYaw())) < -.75 * distance)
                || !(delta.dotProduct(player.getRotationVec(1)) < -radius(m))) return false;
        Box margin = body.expand(.08, 0, .08);
        BlockPos low = BlockPos.ofFloored(margin.minX, margin.minY - 1, margin.minZ);
        BlockPos high = BlockPos.ofFloored(margin.maxX, margin.maxY + .15, margin.maxZ);
        if (!world.isRegionLoaded(low, high) || !world.getWorldBorder().contains(low)
                || !world.getWorldBorder().contains(high) || world.isOutOfHeightLimit(low)
                || world.isOutOfHeightLimit(high) || !world.isSpaceEmpty(m, margin)
                || !world.getOtherEntities(m, body.expand(.2), e -> e.isAlive() && !e.isSpectator()).isEmpty())
            return false;
        boolean water = CompanionOrders.aquatic(m);
        for (BlockPos at : BlockPos.iterate(low, high)) {
            var state = world.getBlockState(at);
            if (state.isIn(BlockTags.FIRE) || state.isOf(Blocks.CACTUS) || state.isOf(Blocks.CAMPFIRE)
                || state.isOf(Blocks.SOUL_CAMPFIRE) || state.isOf(Blocks.MAGMA_BLOCK)
                || state.isOf(Blocks.POWDER_SNOW) || state.isOf(Blocks.SWEET_BERRY_BUSH)
                || state.isOf(Blocks.POINTED_DRIPSTONE) || state.isOf(Blocks.WITHER_ROSE)
                || state.isOf(Blocks.NETHER_PORTAL) || state.isOf(Blocks.END_PORTAL)
                || state.isOf(Blocks.END_GATEWAY) || state.isOf(Blocks.BUBBLE_COLUMN)) return false;
            if (water) {
                if (at.getY() < body.maxY && !state.getFluidState().isIn(FluidTags.WATER)) return false;
                if (state.getFluidState().isIn(FluidTags.LAVA)) return false;
            } else {
                if (!state.getFluidState().isEmpty()) return false;
                if (at.getY() == low.getY() && !state.isSideSolidFullSquare(world, at, Direction.UP)) return false;
            }
        }
        return true;
    }
}
