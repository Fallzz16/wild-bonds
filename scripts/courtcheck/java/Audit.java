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
 public static volatile int actor,other,t,y,x,confirmed;
 public static volatile String scene="";
 static MobEntity a,b;
 static int i=-1,warm;
 static final String[] list=System.getProperty("wb.cases","pasto floresta colmeia margem campo guara").split(" ");
 static void arena(ServerWorld w){
    w.setTimeOfDay(1800);
    // Capture opcional em tempo dilatado. O vídeo recompõe os 20 ticks/s.
    if(Integer.getInteger("wb.quality",0)==2)w.getServer().getTickManager().setTickRate(12f);
    w.getGameRules().get(GameRules.DO_DAYLIGHT_CYCLE).set(false,w.getServer());
    w.getGameRules().get(GameRules.DO_MOB_SPAWNING).set(false,w.getServer());
    y=w.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,0,0)+3;
    var rng=new Random(94);
    for(int u=-22;u<=35;u++)for(int z=-22;z<=13;z++){
        boolean pond=u>=15&&u<=26&&z>=-5&&z<=6;
        int height=z< -10?(int)(1.6+Math.sin(u*.52)+(-10-z)*.29):0;
        for(int j=-3;j<height;j++)w.setBlockState(new BlockPos(u,y+j,z),
            (pond?j==-3?Blocks.SAND:Blocks.WATER:j==height-1?Blocks.GRASS_BLOCK:Blocks.DIRT).getDefaultState(),2);
        var cell=new BlockPos(u,y+height,z);
        if(z==-6){
            boolean post=(u+2)%6==0;
            w.setBlockState(cell,(post?Blocks.SPRUCE_LOG:Blocks.OAK_FENCE).getDefaultState());
            if(post)w.setBlockState(cell.up(),Blocks.LANTERN.getDefaultState());
        }else if(!pond && (z< -2||z>6||u< -5||u>5&&u<10) && rng.nextInt(5)==0)
           w.setBlockState(cell,(rng.nextInt(3)!=0?Blocks.SHORT_GRASS:rng.nextBoolean()?Blocks.OXEYE_DAISY:Blocks.CORNFLOWER).getDefaultState(),2);
    }
    for(int u=-18;u<34;u+=3+rng.nextInt(4)){
        int h=4+rng.nextInt(3),j=-8-rng.nextInt(3);
        for(int k=0;k<h;k++)w.setBlockState(new BlockPos(u,y+k,j),Blocks.OAK_LOG.getDefaultState(),2);
        for(int k=h-2;k<=h+1;k++)for(int r=-3;r<=3;r++)for(int l=-3;l<=3;l++)
           if(r*r+l*l<=10-(k-h+1)*(k-h+1)*2 && (r!=0||l!=0||k>=h))
               w.setBlockState(new BlockPos(u+r,y+k,j),Blocks.OAK_LEAVES.getDefaultState().with(net.minecraft.block.LeavesBlock.PERSISTENT,true),2);
    }
 }
 static MobEntity parent(ServerWorld w,net.minecraft.server.network.ServerPlayerEntity p,boolean first){
    var form=Set.of("colmeia","guara","novelo","saltador","favo").contains(scene)?Mutation.byId(scene):null;
    EntityType<?> type=form!=null?form.base:switch(scene){
        case "cabranha" -> first?EntityType.SPIDER:EntityType.GOAT;
        case "musgante" -> first?EntityType.PANDA:EntityType.SNIFFER;
        case "ondinha" -> first?EntityType.RABBIT:EntityType.DOLPHIN;
        case "cacatua" -> first?EntityType.CHICKEN:EntityType.PARROT;
        case "pasto" -> first?EntityType.COW:EntityType.SHEEP;
        case "floresta" -> first?EntityType.FOX:EntityType.WOLF;
        case "campo" -> first?EntityType.HORSE:EntityType.LLAMA;
        case "asas" -> first?EntityType.BEE:EntityType.PARROT;
        case "margem" -> first?EntityType.TURTLE:EntityType.DOLPHIN;
        case "salto" -> first?EntityType.FROG:EntityType.RABBIT;
        case "voo" -> first?EntityType.BAT:EntityType.BEE;
        case "curral" -> first?EntityType.HORSE:EntityType.COW;
        case "suinos" -> EntityType.PIG;
        default -> throw new IllegalArgumentException(scene);
    };
    var m=(MobEntity)type.create(w);
    var id=UUID.randomUUID();
    m.setUuid(new UUID(id.getMostSignificantBits(),(id.getLeastSignificantBits()&~1L)|(first?0:1)));
    if(form!=null)form.mark(m);
    if(m instanceof net.minecraft.entity.passive.BatEntity bat)bat.setRoosting(false);
    boolean wet=type==EntityType.DOLPHIN;
    boolean wing=type==EntityType.BEE||type==EntityType.PARROT||type==EntityType.BAT;
    double pos=(x==15?2.08:2.56);
    float yaw=first?-38:48;
    m.refreshPositionAndAngles(x+(first?-pos:pos),y+(wet?-.72:wing?1.15:0),.5,yaw,0);
    m.setHeadYaw(yaw);m.setBodyYaw(yaw);
    m.setOnGround(!wet&&!wing);m.setPersistent();
    if(!w.spawnEntity(m)||!Family.bond(w,m,p.getUuid(),UUID.randomUUID()))throw new IllegalStateException("Bond "+scene);
    return m;
 }
 static void offer(net.minecraft.server.network.ServerPlayerEntity p,MobEntity m,int slot){
    p.getInventory().selectedSlot=slot;
    p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,new ItemStack(Lineages.ingredient(species(m))));
    var result=net.fabricmc.fabric.api.event.player.UseEntityCallback.EVENT.invoker().interact(p,p.getWorld(),net.minecraft.util.Hand.MAIN_HAND,m,null);
    System.out.println("WBINVITE "+scene+" "+t+" "+result+" "+CompanionOrders.courtship(m));
 }
 static void step(ServerWorld w){
    if(!ready||!start||done||w.getPlayers().isEmpty())return;
    var p=w.getPlayers().getFirst();
    if(warm==0){p.changeGameMode(GameMode.CREATIVE);arena(w);p.requestTeleport(0,y,6);}
    if(warm++<60)return;
    if(a==null||t>=(confirmed==0?222:confirmed+(Breeding.hybrid(a)||scene.equals("suinos")?82:30))){
        if(a!=null){
            System.out.println("WBRESULT "+scene+" "+confirmed+" parents="+a.isAlive()+"/"+b.isAlive());
            for(var e:w.getEntitiesByClass(MobEntity.class,new Box(-17,y-4,-10,30,y+8,10),Bonds::bonded))e.discard();
        }
        if(++i>=list.length){done=true;return;}
        t=0;confirmed=0;scene=list[i];x=(scene.equals("margem")||scene.equals("ondinha"))?15:0;
        p.requestTeleport(x==15?x-1:x,y,6);
        a=parent(w,p,true);b=parent(w,p,false);
        actor=a.getId();other=b.getId();
        offer(p,a,0);
    }
    t++;
    if(t==6)offer(p,b,1);
    if(scene.equals("curral")&&a instanceof net.minecraft.entity.passive.AbstractHorseEntity horse){
        if(t==28)horse.setEatingGrass(true);
        if(t==30)System.out.println("WBGRAZE resumedCourtship="+(!horse.isEatingGrass()&&CompanionOrders.courtship(a)!=0));
    }
    if(confirmed==0&&CompanionOrders.courtship(a)==CompanionOrders.SETTLED)confirmed=t;
    if(t%4==0)System.out.printf(Locale.ROOT,"WBPAIR %s %d %d %d %.2f %.2f %.2f %.2f %.2f %.2f %.0f %.0f%n",scene,t,CompanionOrders.courtship(a),CompanionOrders.courtship(b),a.getX()-x,a.getY()-y,a.getZ(),b.getX()-x,b.getY()-y,b.getZ(),a.bodyYaw,b.bodyYaw);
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
