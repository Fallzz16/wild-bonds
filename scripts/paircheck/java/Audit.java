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
 public static volatile boolean ready,start,done;
 public static volatile int t,batch=-1;
 public static volatile List<Duo> pairs=List.of();
 public static final int COUNT=30;
 static int y,warm;
 static final boolean detailed=Integer.getInteger("wb.quality",0)==2;
 static int readyAt;
 static final List<Lineages.Cross> lines=Arrays.stream(System.getProperty("wb.cases","all").split(" ")).toList().contains("all")
    ?Lineages.ALL:"estuary".equals(System.getProperty("wb.cases")) ? Lineages.ALL.subList(435,595):Arrays.stream(System.getProperty("wb.cases").split(" ")).map(Lineages::byId).toList();

 public static final class Duo {
    public final String key; public final int left,right,index,ground,row;
    public final MobEntity a,b;
    final net.minecraft.server.network.ServerPlayerEntity p;
    int success,hit,reset,age;
    public Duo(ServerWorld w,int row,int number){
        this.row=row;var line=lines.get(number);key=line.id();index=Lineages.ALL.indexOf(line);ground=y;
        int x=(row%6)*10-25,z=(row/6)*8-16;
        var owner=new UUID(127924L,number+1);
        p=net.fabricmc.fabric.api.entity.FakePlayer.get(w,new com.mojang.authlib.GameProfile(owner,"WBPair"+number));
        p.changeGameMode(GameMode.SURVIVAL);p.setSneaking(false);p.setPosition(x,y,z+3.4);
        boolean water=line.wet();
        boolean both=Lineages.aquaticParent(line.a()) && Lineages.aquaticParent(line.b());
        for(int u=-4;u<5;u++)for(int v=-3;v<=3;v++){
            var at=new BlockPos(x+u,y-1,z+v);
            boolean wet=water && (both||u>=0);
            for(int h=0;h<2;h++)
                w.setBlockState(at.down(h),(wet?Blocks.WATER:h==0?Blocks.GRASS_BLOCK:Blocks.STONE).getDefaultState(),2);
        }
        boolean flip=Lineages.aquaticParent(line.a())&&!both;
        a=create(w,flip?line.b():line.a(),x,z,true,water);
        b=create(w,flip?line.a():line.b(),x,z,false,water);
        left=a.getId();right=b.getId();
        if(detailed){
            a.setAiDisabled(true);b.setAiDisabled(true);
        }else invite();
    }
    void invite(){
        a.setAiDisabled(false);b.setAiDisabled(false);
        offer(a,0);offer(b,1);
        System.out.println("WBSTART "+batch+" "+row+" "+key+" "+species(a)+" "+species(b)+" "+CompanionOrders.courtship(a)+" "+CompanionOrders.courtship(b));
    }
    MobEntity create(ServerWorld w,String species,int x,int z,boolean first,boolean pond){
        var type=net.minecraft.registry.Registries.ENTITY_TYPE.get(net.minecraft.util.Identifier.ofVanilla(species));
        var m=(MobEntity)type.create(w);
        m.setUuid(new UUID(125154234L,index*2L+(first?2:3)));
        boolean swim=Lineages.aquaticParent(species);
        boolean wing=Set.of("bat","bee","parrot","allay").contains(species);
        if(m instanceof net.minecraft.entity.passive.BatEntity bat)bat.setRoosting(false);
        // Também exercite pares oferecidos juntos em currais apertados.
        double d=pond?2.08:(index%4==0?1.28:2.56);
        float yaw=first?-43:51;
        m.refreshPositionAndAngles(x+(first?-d:d),y+(swim?-.65:wing?1.1:0),z+.5,yaw,0);
        m.setHeadYaw(yaw);m.setBodyYaw(yaw);
        m.setOnGround(!swim&&!wing);m.setPersistent();
        if(!w.spawnEntity(m)||!Family.bond(w,m,p.getUuid(),UUID.randomUUID())) throw new IllegalStateException(key+" "+species);
        return m;
    }
    void offer(MobEntity m,int slot){
        p.getInventory().selectedSlot=slot;
        p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,new ItemStack(Lineages.ingredient(species(m))));
        net.fabricmc.fabric.api.event.player.UseEntityCallback.EVENT.invoker().interact(p,p.getWorld(),net.minecraft.util.Hand.MAIN_HAND,m,null);
    }
    boolean tick(){
        int state=CompanionOrders.courtship(a);
        if(state==CompanionOrders.LEAD && hit==0)hit=t;
        if(state==CompanionOrders.APPROACH&&hit>0){reset++;hit=0;}
        if(success==0 && state==CompanionOrders.SETTLED)success=t;
        if(t%3==0 || lines.size()<=10)System.out.printf(Locale.ROOT,"WBM %s %d %d %.2f %.2f %.2f %.2f %.2f %.2f %.1f %.1f %b %b %b%n",key,t,state,a.getX(),a.getY()-y,a.getZ(),b.getX(),b.getY()-y,b.getZ(),a.bodyYaw,b.bodyYaw,a.isOnGround(),b.isOnGround(),a.getBoundingBox().intersects(b.getBoundingBox()));
        return success!=0 && t>success+8 || t>=205 || state==0&&t>10;
    }
    void end(){
        var n=a.getAttachedOrElse(Family.DATA,new net.minecraft.nbt.NbtCompound()).getCompound("pregnant");
        System.out.println("WBEND "+key+" "+hit+" "+success+" "+reset+" "+a.isAlive()+" "+b.isAlive()+" "+n.getString("form")+" "+(p.getInventory().getStack(0).isEmpty()&&p.getInventory().getStack(1).isEmpty()));
        a.discard();b.discard();
    }
 }
 static void step(ServerWorld w){
    if(!ready||!start||done||w.getPlayers().isEmpty())return;
    if(warm++==0){
        var p=w.getPlayers().getFirst();
        p.changeGameMode(GameMode.SPECTATOR);
        w.setTimeOfDay(1800);
        w.getGameRules().get(GameRules.DO_DAYLIGHT_CYCLE).set(false,w.getServer());
        w.getGameRules().get(GameRules.DO_MOB_SPAWNING).set(false,w.getServer());
        y=w.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,0,0)+4;
        p.requestTeleport(0,y+4,0);
        for(int x=-32;x<32;x++)for(int z=-21;z<=21;z++)
          for(int j=1;j<=3;j++)w.setBlockState(new BlockPos(x,y-j,z),(j==1?Blocks.GRASS_BLOCK:Blocks.STONE).getDefaultState(),2);
    }
    if(warm<40)return;
    if(detailed && !pairs.isEmpty() && warm<=readyAt){
        if(warm==readyAt){
            for(var pair:pairs)pair.invite();
            t=0;
        }
        return;
    }
    t++;
    boolean complete=true;
    for(var pair:pairs)if(!pair.tick())complete=false;
    if(complete){
        for(var pair:pairs)pair.end();
        pairs=List.of();
        t=0;
        if(++batch*COUNT>=lines.size()){System.out.println("WBCOMPLETE "+lines.size());done=true;return;}
        var group=new ArrayList<Duo>();
        for(int j=0;j<COUNT && batch*COUNT+j<lines.size();j++)group.add(new Duo(w,j,batch*COUNT+j));
        if(detailed){
            w.getServer().getTickManager().setTickRate(6f);
            t=-1;
            readyAt=warm+12;
        }
        pairs=List.copyOf(group);
    }
 }
 public static void register(){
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
