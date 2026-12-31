package dev.wildbonds.persistence;

import net.minecraft.entity.mob.MobEntity;
import net.minecraft.particle.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;

/** Single bursts at the action boundary. No per-animal tick or particle trail. */
final class FieldEffects {
    private FieldEffects(){}
    static void birth(ServerWorld w,MobEntity m,Vec3d at,boolean water){
        w.spawnParticles(water?ParticleTypes.NAUTILUS:ParticleTypes.CHERRY_LEAVES,
                at.x,at.y+.52,at.z,6,.26,.12,.26,.025);
        var genes=Genome.of(m);
        if(genes.rarity()>=2){
            var sparkle=switch(genes.pigment()){
                case FROST->ParticleTypes.SNOWFLAKE;
                case PEARL,ALBINO->ParticleTypes.END_ROD;
                case MELANIC->ParticleTypes.SOUL;
                case SLATE->ParticleTypes.ELECTRIC_SPARK;
                default->ParticleTypes.HAPPY_VILLAGER;
            };
            w.spawnParticles(sparkle,at.x,at.y+.48,at.z,8,.3,.2,.3,.025);
            w.spawnParticles(ParticleTypes.ENCHANT,at.x,at.y+.6,at.z,12,.42,.23,.42,.12);
            m.playSound(SoundEvents.BLOCK_AMETHYST_BLOCK_RESONATE,.65f,1.5f);
        }
    }
    static void power(ServerWorld w,MobEntity m,String id){
        ParticleEffect kind=switch(id){
            case "glaciarca","nevastro","cabranha" -> ParticleTypes.SNOWFLAKE;
            case "ursabrasa","inferocino" -> ParticleTypes.SMALL_FLAME;
            case "vigilia","morte" -> ParticleTypes.SOUL;
            case "musgante","eremita","micelion" -> ParticleTypes.HAPPY_VILLAGER;
            case "ferrabras","aracnogolem" -> ParticleTypes.ELECTRIC_SPARK;
            case "coralume","abissal","cacharonte","aracnolula","mosassauro","rasgamar","nautilarca" -> ParticleTypes.NAUTILUS;
            default -> ParticleTypes.CLOUD;
        };
        double radius=Math.min(1.8,m.getWidth()*.42);
        w.spawnParticles(kind,m.getX(),m.getBodyY(.38),m.getZ(),9,radius,.2,radius,.055);
    }
}
