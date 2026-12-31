package dev.wildbonds.lab;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.*;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.Blocks;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.CowEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.*;
import java.io.*;
import java.lang.management.ManagementFactory;
import java.nio.file.*;
import java.util.*;

/** Exclusivo do mod de laboratório, ausente no JAR de distribuição. */
public final class WorldFixture implements ModInitializer {
    static final boolean DEMO = !System.getProperty("wb.lab.demo","off").equals("off");
    static final boolean QUICK = Boolean.getBoolean("wb.lab.quick");
    static final boolean REGRESSION=Boolean.getBoolean("wb.lab.regression");
    static final int HEAT = QUICK ? 12 : REGRESSION ? 60 : 120;
    static final int PERIOD = QUICK ? 24 : REGRESSION ? 100 : 300;
    static final int ROUNDS = QUICK ? 1 : 3;
    static final boolean SNAP = Boolean.getBoolean("wb.lab.snapshot");
    static final String TARGET = System.getProperty("wb.lab.target", "mod");
    static volatile long start;
    static volatile boolean done;
    static volatile int count;
    static final List<CowEntity> cows = new ArrayList<>();
    static final Path DIR = Path.of("telemetry");
    static PrintWriter ticks;
    private long lastLog = -1;
    private final java.lang.management.ThreadMXBean cpu=ManagementFactory.getThreadMXBean();
    private long allocated() {
        if(cpu instanceof com.sun.management.ThreadMXBean ext && ext.isThreadAllocatedMemorySupported()
             && ext.isThreadAllocatedMemoryEnabled()) return ext.getCurrentThreadAllocatedBytes();
        return -1L;
    }
    private int y;
    static PrintWriter writer(String file, String header) {
        try {
            Files.createDirectories(DIR);
            var writer = new PrintWriter(Files.newBufferedWriter(DIR.resolve(file), StandardOpenOption.CREATE_NEW));
            writer.println(header);
            return writer;
        } catch (IOException e) { throw new UncheckedIOException(e); }
    }
    @Override public void onInitialize() {
        boolean wb = FabricLoader.getInstance().isModLoaded("wildbonds");
        if (wb != TARGET.equals("mod")) throw new IllegalStateException("Classe de controle incorreta: " + TARGET);
        System.out.println("WB-LAB target=" + TARGET + " loaded=" + wb + " snapshot=" + SNAP);
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            var world = server.getOverworld();
            if (server.isDedicated() != SNAP || world.getSeed() != 26012101L ||
                    !server.getSaveProperties().getLevelName().equals("WB-A01") ||
                    !FabricLoader.getInstance().getGameDir().toAbsolutePath().normalize().toString().contains("run-lab"))
                throw new IllegalStateException("Laboratório restrito ao snapshot WB-A01");
            y = world.getBottomY() + 4;
            if (SNAP) prepare(world, server);
            else if (DEMO) DemoServer.register();
            else ticks = writer("ticks.csv","seconds,count,tick_ns,used_heap,gc_count,gc_ms,thread_cpu_ns,thread_allocated_bytes");
        });
        ServerTickEvents.END_SERVER_TICK.register(this::tick);
        ServerLifecycleEvents.SERVER_STOPPING.register(server -> { if (ticks != null) ticks.close(); });
    }
    private void prepare(ServerWorld world, MinecraftServer server) {
        for (var k : List.of(GameRules.DO_MOB_SPAWNING,GameRules.DO_DAYLIGHT_CYCLE,GameRules.DO_WEATHER_CYCLE))
            world.getGameRules().get(k).set(false,server);
        world.setTimeOfDay(6000);
        world.setWeather(60000,0,false,false);
        world.setSpawnPos(new BlockPos(0,y,-24),0);
        for (int x=-14; x<=14; x++) for (int z=-10; z<=10; z++) {
            world.setBlockState(new BlockPos(x,y-1,z),Blocks.GRASS_BLOCK.getDefaultState());
            if (Math.abs(x)==14 || Math.abs(z)==10)
                for(int dy=0; dy<3; dy++) world.setBlockState(new BlockPos(x,y+dy,z),Blocks.BARRIER.getDefaultState());
        }
    }
    private void populate(int target, ServerWorld world) {
        for (var cow : cows) cow.discard();
        cows.clear();
        for (int i=0;i<target;i++) {
            int slot = (i*73)%200;
            var cow = Objects.requireNonNull(EntityType.COW.create(world));
            cow.getRandom().setSeed(9000L+i);
            cow.refreshPositionAndAngles((slot%20-9.5)*1.28, y, (slot/20-4.5)*1.72, (slot*37)%360, 0);
            if (!world.spawnEntity(cow)) throw new IllegalStateException("Falha ao reproduzir população");
            cows.add(cow);
        }
        count = cows.size();
    }
    private void tick(MinecraftServer server) {
        if (SNAP) {
            if (server.getTicks() == 100) {
                server.saveAll(false,true,true);
                System.out.println("WB-LAB SNAPSHOT OK");
                server.stop(false);
            }
            return;
        }
        if (done || ticks == null || server.getCurrentPlayerCount() != 1) return;
        var w = server.getOverworld();
        if (start == 0) {
            var p = server.getPlayerManager().getPlayerList().getFirst();
            p.changeGameMode(GameMode.SPECTATOR);
            p.teleport(w,0,y+9,-21,0,25);
            for (var entity : w.iterateEntities()) if (entity instanceof MobEntity) entity.discard();
            populate(50,w);
            start=System.nanoTime();
            return;
        }
        long elapsed=System.nanoTime()-start;
        int sec=(int)(elapsed/1_000_000_000L);
        if(sec >= HEAT + PERIOD*ROUNDS) {
            ticks.close();
            if(ticks.checkError()) throw new IllegalStateException("Escrita de ticks");
            done=true;
            return;
        }
        int phase=sec<HEAT?1:((sec-HEAT)%PERIOD)*5/PERIOD;
        int n=switch(phase) {case 0->10; case 1,2->50; case 3->100; default->200;};
        if(count!=n) populate(n,w);
        long[] ring=server.getTickTimes();
        long prev=ring[Math.floorMod(server.getTicks()-1,ring.length)];
        ticks.print(elapsed/1e9 + "," + n + "," + prev);
        if (sec!=lastLog) {
            lastLog=sec;
            long gc=0,ms=0;
            for (var bean : ManagementFactory.getGarbageCollectorMXBeans()) {
                gc+=bean.getCollectionCount(); ms+=bean.getCollectionTime();
            }
            long heap=Runtime.getRuntime().totalMemory()-Runtime.getRuntime().freeMemory();
            if (cows.stream().anyMatch(c -> !c.isAlive() || c.isRemoved()))
                throw new IllegalStateException("População divergente");
            long ns=cpu.isCurrentThreadCpuTimeSupported() && cpu.isThreadCpuTimeEnabled() ? cpu.getCurrentThreadCpuTime() : -1L;
            ticks.println("," + heap + "," + gc + "," + ms + "," + ns + "," + allocated());
            ticks.flush();
            if(sec%30==0 || QUICK && sec%5==0) System.out.println("WB-LAB second="+sec+" mobs="+count);
        } else ticks.println(",,,,,");
    }
}
