package dev.wildbonds.persistence;

import dev.wildbonds.network.MountAction.*;
import java.util.*;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.SnifferEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.*;

final class Scent {
    static void sniff(ServerPlayerEntity p,SnifferEntity m) {
        int level=MountCargo.level(m), radius=4+2*level;
        var world=p.getServerWorld();
        BlockPos origin=m.getBlockPos();
        var marks=new ArrayList<Mark>();
        if (level>=5) {
            for (var mob:world.getEntitiesByClass(MobEntity.class,m.getBoundingBox().expand(radius),
                    e -> e!=m && e.isAlive() && !e.isInvisible() && e.squaredDistanceTo(m)<=radius*radius)) {
                marks.add(new Mark(mob.getBlockPos(),0xff80ff93));
                if (marks.size()==64) break;
            }
        }
        for (var at:BlockPos.iterateOutwards(origin,radius,radius,radius)) {
            if (at.getSquaredDistance(origin)>radius*radius || world.isOutOfHeightLimit(at)
                    || !world.isChunkLoaded(at) || !world.getWorldBorder().contains(at)) continue;
            var b=world.getBlockState(at);
            int color=0;
            if (level>=3 && (b.getBlock() instanceof ChestBlock || b.isOf(Blocks.BARREL)))
                color=0xffffbf47;
            else if (level>=4 && (b.isOf(Blocks.SPAWNER)||b.isOf(Blocks.TRIAL_SPAWNER)
                    || b.isOf(Blocks.END_PORTAL_FRAME)||b.isOf(Blocks.VAULT)||b.isOf(Blocks.BUDDING_AMETHYST)
                    || b.isOf(Blocks.SUSPICIOUS_SAND)||b.isOf(Blocks.SUSPICIOUS_GRAVEL))) color=0xffd896ff;
            else if (Harvest.ore(b)) {
                if (b.isIn(BlockTags.DIAMOND_ORES)) color=0xff51f3ff;
                else if (b.isIn(BlockTags.EMERALD_ORES)) color=0xff16f688;
                else if (b.isOf(Blocks.ANCIENT_DEBRIS)) color=0xffff6640;
                else if (b.isIn(BlockTags.GOLD_ORES)) color=0xfffee65a;
                else if (b.isIn(BlockTags.REDSTONE_ORES)) color=0xffff5151;
                else if (b.isIn(BlockTags.LAPIS_ORES)) color=0xff658aff;
                else color=0xffc8d1da;
            }
            if (color!=0) marks.add(new Mark(at.toImmutable(),color));
            if (marks.size()>=512) break;
        }
        m.playSound(SoundEvents.ENTITY_SNIFFER_SNIFFING,1,1);
        world.spawnParticles(ParticleTypes.HAPPY_VILLAGER,m.getX(),m.getEyeY(),m.getZ(),12,1,.2,1,.02);
        ServerPlayNetworking.send(p,new Scan(m.getId(),marks));
        MountSkills.message(p,"scan",marks.size(),radius);
    }

    static void debris(ServerPlayerEntity p, MobEntity m) {
        int r=3+MountCargo.level(m);
        var w=p.getServerWorld();
        for (var at:BlockPos.iterateOutwards(m.getBlockPos(),r,r,r)) {
            if (at.getSquaredDistance(m.getBlockPos())>r*r || !w.isChunkLoaded(at)
                    || !w.getBlockState(at).isOf(Blocks.ANCIENT_DEBRIS)) continue;
            Vec3d eye=p.getEyePos();
            Vec3d direction=Vec3d.ofCenter(at).subtract(eye).normalize();
            for (int i=1;i<=7;i++) {
                var point=eye.add(direction.multiply(i*.35));
                w.spawnParticles(p, ParticleTypes.FLAME,true,point.x,point.y,point.z,1,.02,.02,.02,0);
            }
            return;
        }
    }
}
