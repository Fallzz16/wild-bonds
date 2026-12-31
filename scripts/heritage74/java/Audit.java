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
    public static final boolean estuary=Boolean.getBoolean("wb.estuary");
    public static final boolean moving=Boolean.getBoolean("wb.lab.quick") && !estuary;
    public static volatile int step;
    private static final int Y = -52;
    private static final double Z = 20.5;
    public static void register() {
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            w = server.getOverworld();
            if (server.isDedicated() || w.getSeed() != 26012101L || !server.getSaveProperties().getLevelName().equals("WB-A01")
                || !FabricLoader.getInstance().getGameDir().toString().contains("run-lab"))
                throw new IllegalStateException("Lab only");
            w.getGameRules().get(GameRules.RANDOM_TICK_SPEED).set(0,server);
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
                pilot.teleport(w,.5,Y+3.4,31,180,22);
            }
            if(warmup<80)return;
            if(moving){
                if(stage==0)stage=shot=31;
                if(stage!=shot){
                    if(++step>=10 && step<58)for(var m:show){
                        var d=new Vec3d(.034,m.hasNoGravity()?0:-.06,.051);
                        m.move(net.minecraft.entity.MovementType.SELF,d);
                        m.setYaw(-34);
                        m.setHeadYaw(-30+24*MathHelper.sin((step-10)*.063f));
                        m.setBodyYaw(-34);
                    }
                    if(step>100)throw new IllegalStateException("Câmera atrasada");
                    return;
                }
                step=0;
            }
            if(stage==shot){
                if(stage==(estuary?81:38)){done=true;return;}
                boolean close=!estuary && stage>=31;
                if(close && stage==31){
                    w.setTimeOfDay(1900);
                    for(int x=-14;x<=14;x++){
                        w.setBlockState(new BlockPos(x,Y,18),Blocks.SPRUCE_FENCE.getDefaultState());
                        if(x%4==0){
                            w.setBlockState(new BlockPos(x,Y,18),Blocks.OAK_LOG.getDefaultState());
                            w.setBlockState(new BlockPos(x,Y+1,18),Blocks.LANTERN.getDefaultState());
                        }
                        for(int k=0;k<4;k++)w.setBlockState(new BlockPos(x,Y+k,14),(k==3 && x%3==0?Blocks.FLOWERING_AZALEA_LEAVES:Blocks.OAK_LEAVES).getDefaultState());
                        if(!moving && (x%3)==0)w.setBlockState(new BlockPos(x,Y,20),Blocks.AZURE_BLUET.getDefaultState());
                        if(!moving && x%3==1)w.setBlockState(new BlockPos(x,Y,19),Blocks.CORNFLOWER.getDefaultState());
                    }
                    for(int j:new int[]{-3,3}) {
                        w.setBlockState(new BlockPos(j,Y,21),Blocks.HAY_BLOCK.getDefaultState());
                        w.setBlockState(new BlockPos(j,Y+1,21),Blocks.HAY_BLOCK.getDefaultState());
                        w.setBlockState(new BlockPos(j,Y,22),Blocks.HAY_BLOCK.getDefaultState());
                    }
                }
                if(close){
                    boolean small=stage==31||stage==33||stage==34;
                    pilot.teleport(w,.5,Y+(small?-.28:.28),moving?(small?26.32:27.42):small?25.58:26.9,180,stage==33||stage==34?9:small?18:15);
                }
                for(var mob:show)mob.discard();
                show.clear();
                int count=close?1:stage==0?3:estuary?2:10;
                for(int i=0;i<count;i++){
                    String id=close?List.of("guara","micelia","pegaso","fenix","jaguaranha","selva","sentinela").get(stage-31):stage==0?(estuary?List.of("oitamar","axomar","zefiro"):List.of("guara","pegaso","jaguaranha")).get(i):
                        Lineages.ALL.get((estuary?435:135)+(stage-1)*(estuary?2:10)+i).id();
                    var form=Mutation.byId(id);
                    for(int young=0;young<2;young++){
                        var m=form.base.create(w);
                        m.setAiDisabled(true);m.setNoGravity(true);
                        m.setUuid(new UUID(74,stage*40+i*2+young+1));
                        form.mark(m);
                        double x=(i%(stage==0?3:5)-(stage==0?1:2))*(stage==0?3.4:3.15);
                        boolean air=FlightGear.small(m);
                        if(young==1){
                            var n=new net.minecraft.nbt.NbtCompound();
                            n.putInt("grow",72000);n.putInt("duration",72000);n.putInt("pattern",1+i%3);
                            Nursery.size(m,.52f);Family.sync(m,n);
                        }
                        m.setCustomName(null);
                        double z=stage==0?24:22-4.3*(i/5);
                        m.refreshPositionAndAngles(.5+x+(young==1?.81:-.3),Y+(air?.83:0),z+young*.7,i%2==0?32:-32,0);
                        if(close){
                            double gap=stage==31||stage==33||stage==34?.63:1.07;
                            m.refreshPositionAndAngles(.5+(young==1?gap:-gap*.59),Y+(air?(young==1?.52:.79):0),
                                z+(young==1?.63:0),young==1?19:-30,0);
                        }
                        if(moving){
                            double airY=air?(young==1?.52:.79):0;
                            m.refreshPositionAndAngles(.5-.82+(young==1?-.82:.52),Y+airY,20.48+(young==1?.44:0),-34,0);
                        }
                        if(estuary){
                            if(m instanceof net.minecraft.entity.passive.BatEntity bat)bat.setRoosting(false);
                            m.setYaw(young==1?-128:Lineages.byId(id).wet()?115:124);
                        }
                        m.setHeadYaw(m.getYaw());m.setBodyYaw(m.getYaw());
                        if(close && !air)m.setNoGravity(false);
                        if(!w.spawnEntity(m))throw new IllegalStateException("spawn "+id);
                        if(close)Family.bond(w,m,pilot.getUuid(),UUID.randomUUID());
                        show.add(m);
                    }
                }
                stage++;
            }
            if(warmup>1550)done=true;
        });
    }
    public static volatile int shot;
    static final List<net.minecraft.entity.mob.MobEntity> show=new ArrayList<>();
}
