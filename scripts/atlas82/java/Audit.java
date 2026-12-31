package dev.wildbonds.persistence;

import java.util.*;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.text.Text;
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
    static MobEntity founder(EntityType<? extends MobEntity> type,String name){
        var m=type.create(w);
        m.setUuid(UUID.nameUUIDFromBytes(name.getBytes(java.nio.charset.StandardCharsets.UTF_8)));
        m.setCustomName(Text.literal(name));
        return m;
    }
    static MobEntity parent(String name,String fox,String wolf){
        var m=founder(Mutation.byId("guara").base,name);
        Mutation.byId("guara").mark(m);
        Genome.breed(founder(EntityType.FOX,fox),founder(EntityType.WOLF,wolf),m);
        m.setCustomName(Text.literal(name));
        return m;
    }
    private static ServerPlayerEntity pilot;
    private static int warmup;
    public static final boolean moving=Boolean.getBoolean("wb.lab.quick");
    public static volatile int step;
    private static final boolean HUE=Boolean.getBoolean("wb.lab.hue");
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
                for(int i=-20;i<=20;i++)for(int j=-17;j<=20;j++)w.setBlockState(new BlockPos(i,Y-1,20+j),Blocks.GRASS_BLOCK.getDefaultState());
                pilot.teleport(w,.5,Y+3.4,31,180,22);
            }
            if(warmup<80)return;
            if(stage==0)stage=shot=31;
            if(stage==shot){
                if(stage==39){done=true;return;}
                boolean close=stage>=31;
                if(stage==31){
                    w.setTimeOfDay(1900);
                    for(int x=-14;x<=14;x++){
                        w.setBlockState(new BlockPos(x,Y,13),Blocks.SPRUCE_FENCE.getDefaultState());
                        if(x%4==0){
                            w.setBlockState(new BlockPos(x,Y,13),Blocks.OAK_LOG.getDefaultState());
                            w.setBlockState(new BlockPos(x,Y+1,13),Blocks.LANTERN.getDefaultState());
                        }
                        for(int k=0;k<4;k++)w.setBlockState(new BlockPos(x,Y+k,10),(k==3 && x%3==0?Blocks.FLOWERING_AZALEA_LEAVES:Blocks.OAK_LEAVES).getDefaultState());
                        if(!moving && (x%3)==0)w.setBlockState(new BlockPos(x,Y,20),Blocks.AZURE_BLUET.getDefaultState());
                        if(!moving && x%3==1)w.setBlockState(new BlockPos(x,Y,19),Blocks.CORNFLOWER.getDefaultState());
                    }
                }
                if(close){
                    boolean small=stage==31||stage==33||stage==34;
                    pilot.teleport(w,.5,Y+(small?-.28:.28),moving?(small?26.32:27.42):small?26.1:stage==35?30.8:28.6,180,small?15:12);
                    if(stage==38)pilot.teleport(w,.5,Y+10,39,180,29);
                }
                for(var mob:show)mob.discard();
                show.clear();
                int count=stage==38?20:1;
                for(int i=0;i<count;i++){
                    String id=stage==38?List.of("guara","micelia","pegaso","fenix","jaguaranha").get(i%5):close?List.of("guara","micelia","pegaso","fenix","jaguaranha","selva","sentinela").get(stage-31):stage==0?List.of("guara","pegaso","jaguaranha").get(i):
                        Lineages.ALL.get(135+(stage-1)*10+i).id();
                    var form=Mutation.byId(id);
                    for(int young=0;young<3;young++){
                        var m=form.base.create(w);
                        m.setInvulnerable(true);m.setAiDisabled(true);m.setNoGravity(true);
                        var desired=new Genome.Pigment[]{Genome.Pigment.MELANIC,Genome.Pigment.NORMAL,Genome.Pigment.ALBINO}[young];
                        UUID uuid;
                        if(HUE){
                            uuid=UUID.randomUUID();
                            var g=Genome.founder(uuid);
                            if(stage<38) System.out.println("WB_HUE "+(stage+1)+" "+young+" "+g.inheritedHue()+" "+g.individualHue()+" "+g.hue());
                        }else{
                            int trial=0;
                            do{uuid=new UUID(78,stage*100000L+i*1000000L+young*10000L+trial++);}while(Genome.founder(uuid).pigment()!=desired);
                        }
                        m.setUuid(uuid);
                        form.mark(m);
                        boolean air=FlightGear.small(m);
                        m.setCustomName(net.minecraft.text.Text.literal(List.of("Atlas","Luna","Mel").get(young)));
                        double gap=stage==31||stage==33||stage==34?1.48:stage==35?3.5:2.3;
                            m.refreshPositionAndAngles(.5+(young-1)*gap,Y+(air?.74:0),22,young==0?-23:young==2?23:0,0);
                            int j=i*3+young;
                            if(stage==38)m.refreshPositionAndAngles(.5+(j%10-4.5)*2.3,Y+(air?.74:0),26-j/10*2,0,0);
                        m.setHeadYaw(m.getYaw());m.setBodyYaw(m.getYaw());
                        if(close && !air)m.setNoGravity(false);
                        if(young==1)Genome.breed(parent("Brasa","Gaia","Bento"),parent("Amora","Flora","Caju"),m);
                        if(!w.spawnEntity(m))throw new IllegalStateException("spawn "+id);
                        if(close)Family.bond(w,m,pilot.getUuid(),UUID.randomUUID());
                        show.add(m);
                        if(young==1)for(int k=0;k<3;k++){
                            String name=List.of("Lume","Sol","Pingo").get(k);
                            var cub=founder(form.base,name);
                            form.mark(cub);
                            Genome.breed(m,show.getFirst(),cub);
                            cub.setCustomName(Text.literal(name));
                            var n=new net.minecraft.nbt.NbtCompound();
                            n.putInt("grow",48000);n.putInt("duration",48000);
                            Family.sync(cub,n);Nursery.size(cub,.54);
                            cub.setAiDisabled(true);cub.refreshPositionAndAngles(-6+k*2,Y,25,0,0);
                            w.spawnEntity(cub);
                            Family.bond(w,cub,pilot.getUuid(),UUID.randomUUID());
                        }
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
