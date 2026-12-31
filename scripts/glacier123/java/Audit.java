package dev.wildbonds.persistence;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.block.Blocks;
import net.minecraft.item.*;
import net.minecraft.util.math.*;
import net.minecraft.world.*;
import dev.wildbonds.mount.*;
import java.util.*;
import static dev.wildbonds.persistence.Bonds.*;

public final class Audit {
 public static volatile boolean ready,start,done,ride;
 public static volatile int actor,t;
 public static volatile String scene="";
 static int y;
 static MobEntity adult,cub;
 static BlockPos slam;
 static int restored,peak;
 static void valley(ServerWorld w){
    w.setTimeOfDay(1470);w.getServer().getTickManager().setTickRate(9f);
    w.setWeather(6000,0,false,false);
    w.getGameRules().get(GameRules.DO_MOB_SPAWNING).set(false,w.getServer());
    w.getGameRules().get(GameRules.DO_MOB_GRIEFING).set(true,w.getServer());
    y=w.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,0,0)+10;
    java.util.Random r=new java.util.Random(137);
    for(int x=-22;x<=22;x++)for(int z=-22;z<=27;z++){
        int h=(int)(Math.max(0,Math.abs(x)-8)*(.6+.42*Math.sin(z*.49))+
          Math.max(0,Math.abs(z-2)-11)*(.54+.42*Math.sin(x*.5)));
        int b=y+h-1;
        for(int k=y-2;k<=b;k++)w.setBlockState(new BlockPos(x,k,z),
           (k==b?Blocks.SNOW_BLOCK:Blocks.STONE).getDefaultState(),2);
        if(h>0 && r.nextInt(4)==0)w.setBlockState(new BlockPos(x,b+1,z),Blocks.SNOW.getDefaultState(),2);
        if((Math.abs(x)>9||Math.abs(z-2)>12) && r.nextInt(36)==1){
          int height=6+r.nextInt(5);
          for(int j=1;j<=height;j++){
            w.setBlockState(new BlockPos(x,b+j,z),Blocks.SPRUCE_LOG.getDefaultState(),2);
            if(j<=2)continue;
            int edge=1+(height-j)/3-(j%2==0?0:1);
            for(int dx=-edge;dx<=edge;dx++)for(int dz=-edge;dz<=edge;dz++){
              if((dx==0&&dz==0)||Math.abs(dx)+Math.abs(dz)>edge+1)continue;
              var pos=new BlockPos(x+dx,b+j,z+dz);
              w.setBlockState(pos,Blocks.SPRUCE_LEAVES.getDefaultState().with(net.minecraft.state.property.Properties.PERSISTENT,true),2);
              w.setBlockState(pos.up(),Blocks.SNOW.getDefaultState(),2);
            }
          }
          w.setBlockState(new BlockPos(x,b+height+1,z),Blocks.SPRUCE_LEAVES.getDefaultState().with(net.minecraft.state.property.Properties.PERSISTENT,true),2);
        }
    }
 }
 static MobEntity make(ServerWorld w,double x,double z,boolean young){
    var m=EntityType.POLAR_BEAR.create(w);
    Mutation.GLACIARCA.mark(m);
    m.setCustomName(null);
    if(young){Nursery.size(m,.54);m.setAttached(Family.POSE,Family.YOUNG|16);}
    m.refreshPositionAndAngles(x,y,z,0,0);
    m.setHeadYaw(0);m.setBodyYaw(0);
    m.setPersistent();m.setOnGround(true);m.setAiDisabled(true);
    w.spawnEntity(m);return m;
 }
 static void step(ServerWorld w){
    if(!ready||!start||done||w.getPlayers().isEmpty())return;
    var p=w.getPlayers().getFirst();
    if(t==0){
        p.changeGameMode(GameMode.CREATIVE);valley(w);
        p.requestTeleport(0,y,-6);
        p.setYaw(0);p.setPitch(0);
        adult=make(w,0,-3.5,false);cub=make(w,-1.68,-1.86,true);
        actor=adult.getId();
        var bond=new BondRecord(1,UUID.randomUUID(),p.getUuid(),1);
        WorldBondIndex.of(w).create(adult,bond,500);
        adult.setAttached(AttachmentStorage.RECORD,bond);
        adult.setAttached(PROGRESS,new Progress(1,1,List.of()));
        Bonds.protect(adult);
        System.out.println("GLACIER "+y+" "+adult.getScale()+" "+cub.getScale());
    }
    t++;
    if(t==76)actor=cub.getId();
    if(t==136){
        cub.discard();actor=adult.getId();
        adult.setAiDisabled(false);
        adult.setAttached(GroundMounts.SADDLE,new ItemStack(Items.SADDLE));
        GroundMounts.loaded(adult);
        p.requestTeleport(1,y,-3.5);
        p.setYaw(0);p.setPitch(0);
        if(!p.startRiding(adult,true))throw new IllegalStateException("Montaria falhou");
        GroundMounts.resume(adult,p,GroundSeat.POLAR_BEAR);
        ride=true;
    }
    if(ride){
       p.setYaw(0);p.setPitch(0);
       GroundMounts.input(p,0,t>=158&&t<175?1:0,false);
       if(t==208){
           Powers.input(p,adult,dev.wildbonds.network.MountAction.Kind.SPECIAL);
           slam=adult.getBlockPos().down();
       }
       if(t>=208){
           int ice=0;
           for(var pos:BlockPos.iterateOutwards(slam,4,0,4))if(w.getBlockState(pos).isOf(GlacierIce.BLOCK))ice++;
           peak=Math.max(ice,peak);
           if(t%5==0||t==239)System.out.println("GLACIER "+t+" "+adult.getPos()+" "+p.getPos()+" clock "+Powers.frostTime(adult,0)+" ice "+ice+" ride "+(p.getVehicle()==adult));
           if(t>=356){
               if(peak==0||ice!=0||p.getVehicle()!=adult)throw new IllegalStateException("Failed glacier "+peak+" "+ice);
               System.out.println("GLACIER_OK "+peak);done=true;
           }
       }
    }
 }
    public static void register() {
        ServerTickEvents.END_WORLD_TICK.register(world->{if(world==world.getServer().getOverworld())step(world);});
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            var root=FabricLoader.getInstance().getGameDir().toAbsolutePath().normalize();
            if (server.isDedicated() || server.getOverworld().getSeed()!=26012101L
                    || !server.getSaveProperties().getLevelName().equals("WB-A01")
                    || !root.getParent().getParent().endsWith("run-lab") || !root.endsWith("mod"))
                throw new IllegalStateException("Requer uma cópia de WB-A01 em run-lab");
            ready=true;
        });
    }
}
