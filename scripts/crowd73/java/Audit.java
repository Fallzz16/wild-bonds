package dev.wildbonds.persistence;

import java.util.*;
import net.fabricmc.fabric.api.event.lifecycle.v1.*;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.Blocks;
import net.minecraft.entity.effect.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.*;
import net.minecraft.world.GameMode;
import net.minecraft.world.GameRules;

public final class Audit {
    public static volatile int stage;
    public static volatile boolean done;
    private static ServerWorld w;
    private static ServerPlayerEntity pilot;
    private static int warmup;
    private static final int Y = -52;
    private static final double Z = 20.5;
    public static void register() {
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            w = server.getOverworld();
            if (server.isDedicated() || w.getSeed() != 26012101L || !server.getSaveProperties().getLevelName().equals("WB-A01")
                || !FabricLoader.getInstance().getGameDir().toString().contains("run-lab"))
                throw new IllegalStateException("Lab only");
            w.getGameRules().get(GameRules.DO_MOB_SPAWNING).set(false, server);
            w.getGameRules().get(GameRules.DO_DAYLIGHT_CYCLE).set(false, server);
        });
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (done || w == null || (pilot = server.getPlayerManager().getPlayer("WBLab")) == null) return;
            if (++warmup == 1) {
                pilot.changeGameMode(GameMode.CREATIVE);
                pilot.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 4000, 0, false, false));
                pilot.addStatusEffect(new StatusEffectInstance(StatusEffects.WATER_BREATHING, 4000, 0, false, false));
                pilot.getAbilities().flying = true;
                pilot.sendAbilitiesUpdate();
                pilot.teleport(w, -10, Y + 4, Z + 9, -128, 20);
            }
            if (warmup < 60) return;
            if(warmup==60) {
                pilot.clearStatusEffects();
                w.setTimeOfDay(4000);
                w.setWeather(6000,0,false,false);
                for(int i=-20;i<=20;i++)for(int j=-17;j<=17;j++)w.setBlockState(new BlockPos(i,Y-1,20+j),Blocks.GRASS_BLOCK.getDefaultState());
                pilot.teleport(w,.5,Y+7,38,180,24);
                var types=new Mutation[]{Mutation.MERENGUE,Mutation.NOVELO,Mutation.POMPOM,Mutation.FLOCO};
                for(int i=0;i<144;i++){
                    var type=types[(i/3)%4];
                    var mob=type.base.create(w);
                    mob.setUuid(new UUID(372,i+1));
                    mob.setAiDisabled(true);
                    if(i%3!=0)type.mark(mob);
                    if(i%3==2){
                        var n=new net.minecraft.nbt.NbtCompound();
                        n.putInt("grow",72000);n.putInt("duration",72000);n.putInt("pattern",1+i%3);
                        Nursery.size(mob,.52f);Family.sync(mob,n);
                    }
                    mob.setCustomName(null);
                    mob.refreshPositionAndAngles(.5+(i%12-5.5)*1.55,Y,27-i/12*1.55,i%41-20,0);
                    mob.setHeadYaw(mob.getYaw());mob.setBodyYaw(mob.getYaw());
                    if(!w.spawnEntity(mob))throw new IllegalStateException("spawn "+i);
                }
                System.out.println("CROWD populated");
            }
            stage++;
            if(stage>1000)done=true;
        });
        ServerTickEvents.START_SERVER_TICK.register(s->startNano=System.nanoTime());
        ServerTickEvents.END_SERVER_TICK.register(s->{if(stage>=200&&stage<600)serverTimes.add(System.nanoTime()-startNano);});
    }
    public static List<Long> serverTimes=new java.util.concurrent.CopyOnWriteArrayList<>();
    private static long startNano;
}
