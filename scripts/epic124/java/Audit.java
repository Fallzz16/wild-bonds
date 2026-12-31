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
 public static volatile int actor,t,recorded;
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
 static String[] cases=System.getProperty("wb.cases","altaneiro").split(",");
 static int index=0;
 static MobEntity target;
 static final List<MobEntity> extras=new ArrayList<>();
 static boolean water;
 public static boolean forward(int t,String id){
    if(id.equals("rasgamar"))return t>=31 && t<=78;
    return t>=17 && t<30 && !id.equals("aracnolula");
 }
 public static float aim(String id){
    return switch(id){case "micelion","aracnogolem"->21;case "nevastro"->13; default ->0;};
 }
 static void pool(ServerWorld w){
    for(int x=-23;x<=23;x++)for(int z=-31;z<=76;z++){
        int depth=18-Math.max(0,Math.abs(x)-16);
        for(int k=0;k<=19;k++){
            BlockPos at=new BlockPos(x,y+29-k,z);
            boolean border=Math.abs(x)==23||z==-31||z==76;
            var type=k>=depth||border?(k==depth?Blocks.PRISMARINE:Blocks.DARK_PRISMARINE):Blocks.WATER;
            if(k==depth&&Math.floorMod(z+4*x,13)==0)type=Blocks.SEA_LANTERN;
            w.setBlockState(at,type.getDefaultState(),2);
        }
    }
 }
 static void step(ServerWorld w){
    if(!ready||!start||done||w.getPlayers().isEmpty())return;
    var p=w.getPlayers().getFirst();
    // Give the renderer a bounded opportunity to finish writing this tick.
    if(t>=17 && t<100){
        long limit=System.nanoTime()+230000000L;
        while(recorded!=t && System.nanoTime()<limit && !done)
            java.util.concurrent.locks.LockSupport.parkNanos(1000000);
    }
    if(t==0 && index==0){
        p.changeGameMode(GameMode.CREATIVE);valley(w);
        w.getServer().getTickManager().setTickRate(10f);

    }
    if(t==0){
        recorded=0;scene=cases[index];
        for(var pos:BlockPos.iterate(-6,y-1,-8,6,y-1,10))if(w.getBlockState(pos).isOf(GlacierIce.CHAR))
            w.setBlockState(pos,Blocks.SNOW_BLOCK.getDefaultState(),2);
        var f=Mutation.byId(scene);
        boolean underwater=MarineEpic.byId(scene)!=null||"abissal".equals(scene)||"coralume".equals(scene);
        if(underwater&&!water)pool(w);
        water=underwater;
        adult=f==null?EntityType.SPIDER.create(w):f.base.create(w);
        if(f==null) IronSpider.mark(adult);else f.mark(adult);
        double h=water?y+20:y;
        double z=water?-12:-5;
        p.requestTeleport(3,h,z);
        p.setYaw(0);p.setPitch(aim(scene));
        adult.setCustomName(null);
        adult.refreshPositionAndAngles(0,h,z,0,0);
        adult.setHeadYaw(0);adult.setBodyYaw(0);adult.setPersistent();adult.setOnGround(!water);
        adult.setAiDisabled(true);
        if(adult instanceof net.minecraft.entity.passive.HorseEntity horse){
            horse.setTame(true);horse.setOwnerUuid(p.getUuid());horse.saddle(new ItemStack(Items.SADDLE),null);
        }else adult.setAttached(GroundMounts.SADDLE,new ItemStack(Items.SADDLE));
        w.spawnEntity(adult);actor=adult.getId();
        var bond=new BondRecord(1,UUID.randomUUID(),p.getUuid(),1);
        WorldBondIndex.of(w).create(adult,bond,500);
        adult.setAttached(AttachmentStorage.RECORD,bond);
        adult.setAttached(PROGRESS,new Progress(1,3,List.of()));
        Bonds.protect(adult);GroundMounts.loaded(adult);
        if(water)p.addStatusEffect(new net.minecraft.entity.effect.StatusEffectInstance(net.minecraft.entity.effect.StatusEffects.NIGHT_VISION,2200,0,true,false));
        System.out.println("EPIC_START "+scene+" "+adult.getPos()+" "+adult.getScale());
    }
    t++;
    if(t==9){
        adult.setAiDisabled(false);
        if(!p.startRiding(adult,true))throw new IllegalStateException("Mount "+scene);
        var seat=GroundSeat.forType(adult.getType());
        if(seat!=null)GroundMounts.resume(adult,p,seat);
        ride=true;
    }
    if(ride){
        p.setYaw(0);p.setPitch(aim(scene));
        GroundMounts.input(p,0,forward(t,scene)?1:0,false);
        if(t==31 && Set.of("aracnolula","cabranha","aracnogolem","nevastro","morte","ferrabras","mosassauro","rasgamar").contains(scene)){
           for(int i=0;i<(scene.equals("aracnolula")?5:1);i++){
             target=EntityType.DROWNED.create(w);
             double dz=switch(scene){case "aracnolula"->4.8;case "morte"->4.4;case "nevastro"->13; case "mosassauro"->15;
               case "rasgamar"->16;case "aracnogolem"->5;case "cabranha"->7;default->6;};
             target.refreshPositionAndAngles(adult.getX()+(i%2==0?1:-1)*.55*i,adult.getY()+(i%3)*.33,adult.getZ()+dz,180,0);
             target.setAiDisabled(!scene.equals("cabranha"));target.setNoGravity(water);
             target.equipStack(EquipmentSlot.HEAD,new ItemStack(Items.IRON_HELMET));
             target.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH).setBaseValue(80);target.setHealth(80);
             w.spawnEntity(target);extras.add(target);
           }
        }
        if(t==42&&scene.equals("aracnolula"))for(var a:extras)a.setAiDisabled(false);
        var kind=t==36?dev.wildbonds.network.MountAction.Kind.SPECIAL:
           t==60&&scene.equals("cabranha")?dev.wildbonds.network.MountAction.Kind.RELEASE:
           t==62&&scene.equals("aracnolula")?dev.wildbonds.network.MountAction.Kind.SPECIAL:
           t==49&&scene.equals("ferrabras")?dev.wildbonds.network.MountAction.Kind.MAIN:
           t==67&&scene.equals("ferrabras")?dev.wildbonds.network.MountAction.Kind.PUNCH_RELEASE:null;
        if(kind!=null&&MountSkills.pilot(p,adult))Powers.input(p,adult,kind);
        if(t%8==0||kind!=null)System.out.println("EPIC "+scene+" "+t+" "+adult.getPos()+" age="+Powers.age(adult,0)+" launch="+Powers.sinceLaunch(adult,0)+" splash="+Powers.splash(adult,0)+" held="+Powers.grips(adult)+" ride="+(p.getVehicle()==adult));
    }
    if(t>=(scene.equals("nautilarca")?54:water?101:87)){
        System.out.println("EPIC_END "+scene+" "+Powers.cooldown(adult));
        ride=false;
        if(++index>=cases.length){done=true;return;}
        p.stopRiding();adult.discard();for(var e:extras)e.discard();extras.clear();t=0;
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
