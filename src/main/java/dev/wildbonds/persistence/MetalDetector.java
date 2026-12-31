package dev.wildbonds.persistence;

import dev.wildbonds.network.Cockpit;
import dev.wildbonds.network.Cockpit.*;
import java.util.ArrayList;
import java.util.Comparator;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

/** Sensor do chassis. Varre em lotes e nunca requisita o carregamento de uma região. */
final class MetalDetector {
    private static final int R=Cockpit.RANGE;
    private static final int BUDGET=1600;
    private record Offset(int x,int y,int z,int d2) {}
    private static final Offset[] SPHERE=offsets();
    private static Offset[] offsets() {
        var list=new ArrayList<Offset>();
        for (int x=-R;x<=R;x++) for (int y=-R;y<=R;y++) for (int z=-R;z<=R;z++) {
            int d2=x*x+y*y+z*z;
            if (d2<=(R+1)*(R+1)) list.add(new Offset(x,y,z,d2));
        }
        list.sort(Comparator.comparingInt(Offset::d2));
        return list.toArray(Offset[]::new);
    }

    private static Metal identify(BlockState block) {
        if (block.isAir()) return Metal.NONE;
        if (block.isIn(BlockTags.IRON_ORES) || block.isOf(Blocks.RAW_IRON_BLOCK) || block.isOf(Blocks.IRON_BLOCK)) return Metal.IRON;
        if (block.isIn(BlockTags.COPPER_ORES) || block.isOf(Blocks.RAW_COPPER_BLOCK) || block.isOf(Blocks.COPPER_BLOCK)) return Metal.COPPER;
        if (block.isIn(BlockTags.GOLD_ORES) || block.isOf(Blocks.RAW_GOLD_BLOCK) || block.isOf(Blocks.GOLD_BLOCK)) return Metal.GOLD;
        if (block.isOf(Blocks.ANCIENT_DEBRIS)) return Metal.DEBRIS;
        if (block.isOf(Blocks.NETHERITE_BLOCK)) return Metal.NETHERITE;
        return Metal.NONE;
    }

    private final BlockPos.Mutable probe=new BlockPos.Mutable();
    private Vec3d origin;
    private BlockPos base,best;
    private double distance,limit;
    private int cursor,cooldown;

    void tick(ServerWorld w,MobEntity m,ServerPlayerEntity p) {
        if (cooldown>0) { cooldown--; return; }
        if (origin==null) {
            origin=m.getPos();
            base=BlockPos.ofFloored(origin);
            best=null;
            cursor=0;
            distance=R*R;
            limit=(R+1)*(R+1);
        }
        for (int i=0;i<BUDGET && cursor<SPHERE.length;i++) {
            var off=SPHERE[cursor++];
            if (off.d2>limit) { cursor=SPHERE.length; break; }
            probe.set(base.getX()+off.x,base.getY()+off.y,base.getZ()+off.z);
            double d=origin.squaredDistanceTo(probe.getX()+.5,probe.getY()+.5,probe.getZ()+.5);
            if (d>distance || w.isOutOfHeightLimit(probe) || !w.isChunkLoaded(probe)
                    || !w.getWorldBorder().contains(probe)) continue;
            if (identify(w.getBlockState(probe))==Metal.NONE) continue;
            best=probe.toImmutable();
            distance=d;
            // Leva em conta o deslocamento da origem até o centro do bloco (no máximo √3/2).
            double end=Math.sqrt(d)+.867;
            limit=end*end;
        }
        if (cursor<SPHERE.length) return;
        Metal metal=best!=null && w.isChunkLoaded(best) && m.getPos().squaredDistanceTo(best.toCenterPos())<=R*R
            ?identify(w.getBlockState(best)):Metal.NONE;
        ServerPlayNetworking.send(p,new Reading(m.getId(),metal,metal==Metal.NONE?BlockPos.ORIGIN:best));
        cooldown=m.getPos().squaredDistanceTo(origin)<.04?8:2;
        origin=null;
    }
}
