package dev.wildbonds.persistence;

import net.minecraft.block.Block;
import net.minecraft.block.CropBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.GameRules;

import java.util.Comparator;

final class FlightSkills {
    private FlightSkills() {}

    static boolean use(ServerPlayerEntity rider, MobEntity mount, String species, int level) {
        switch (species) {
            case "bat" -> rider.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION,
                20*(20+4*level),0,false,false,true));
            case "ghast" -> {
                int ticks=20*(4+level);
                rider.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE,ticks,0,false,false,true));
                mount.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE,ticks,0,false,false,true));
            }
            case "phantom" -> {
                if (!GroundMounts.accelerate(mount,level)) {
                    MountSkills.message(rider,"takeoff");
                    return false;
                }
            }
            case "parrot", "allay" -> {
                int radius=10+3*level;
                boolean items=species.equals("allay");
                if(items){
                    int taken=WildField.pickup(rider,mount,3+level,4+2*level);
                    if(taken>0){
                        rider.sendMessage(Text.literal("Allay • "+taken+" itens recolhidos"),true);
                        return true;
                    }
                }
                var nearby=mount.getBoundingBox().expand(radius);
                var world=rider.getServerWorld();
                Entity target=items
                    ? world.getEntitiesByClass(ItemEntity.class,nearby,e->e.isAlive() && !e.getStack().isEmpty() && !e.cannotPickup()
                        && mount.squaredDistanceTo(e)<=radius*radius && rider.canSee(e)).stream()
                        .min(Comparator.comparingDouble(e->mount.squaredDistanceTo(e))).orElse(null)
                    : world.getEntitiesByClass(HostileEntity.class,nearby,e->e.isAlive() && !Bonds.bonded(e)
                        && mount.squaredDistanceTo(e)<=radius*radius && rider.canSee(e)).stream()
                        .min(Comparator.comparingDouble(e->mount.squaredDistanceTo(e))).orElse(null);
                if (target==null) {
                    MountSkills.message(rider,items?"no_item":"no_enemy",radius);
                    return false;
                }
                var from=rider.getEyePos();
                var path=target.getBoundingBox().getCenter().subtract(from);
                for(int i=1;i<=18;i++) {
                    var at=from.add(path.multiply(i/18.0));
                    world.spawnParticles(rider,items?ParticleTypes.END_ROD:ParticleTypes.FLAME,true,
                        at.x,at.y,at.z,1,.035,.035,.035,0);
                }
                Text name=target instanceof ItemEntity item?item.getStack().getName():target.getName();
                MountSkills.message(rider,"sighted",name,Math.round(path.length()));
                return true;
            }
            case "bee" -> {
                int count=pollinate(rider,mount,level);
                MountSkills.message(rider,count==0?"no_crop":"flowers",count);
                return count>0;
            }
            default -> { return false; }
        }
        MountSkills.message(rider,"used",Text.translatable("wildbonds.skill.name."+species));
        return true;
    }

    private static int pollinate(ServerPlayerEntity rider,MobEntity mount,int level) {
        var world=rider.getServerWorld();
        if(!rider.canModifyBlocks() || !world.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) return 0;
        int count=0;
        var center=mount.getBlockPos();
        for(var at:BlockPos.iterateOutwards(center,3,2,3)) {
            if(at.getY()>center.getY() || !world.isChunkLoaded(at)) continue;
            var state=world.getBlockState(at);
            if(!(state.getBlock() instanceof CropBlock crop) || crop.isMature(state)
                || !world.isAir(at.up()) || !WildField.allowed(rider,at.toImmutable(),state)) continue;
            if(!world.setBlockState(at,crop.withAge(crop.getAge(state)+1),Block.NOTIFY_LISTENERS)) continue;
            world.spawnParticles(ParticleTypes.HAPPY_VILLAGER,at.getX()+.5,at.getY()+.6,at.getZ()+.5,4,.2,.2,.2,0);
            if(++count>=level+1) break;
        }
        return count;
    }
}