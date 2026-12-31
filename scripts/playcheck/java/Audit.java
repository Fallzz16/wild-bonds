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
 static MobEntity m,h;
 static int i=-1,y;
 static final String[] list=System.getProperty("wb.cases","obsidiana dunal mimosa agulha malhado boto fagulha cabrito presa alazul bronze linho micelia labareda caramelo rosado glaciarca saltador bastiao felpudo trufao fiandeira fornalha capucho cacador morce favo fenix uivador brejo ride-fiandeira ride-malhado ride-boto swim-capucho swim-cacador").split(" ");
 static void arena(ServerWorld w){
    w.setTimeOfDay(1800);
    w.getGameRules().get(GameRules.DO_MOB_SPAWNING).set(false,w.getServer());
    y=w.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,0,0)+5;
    for(int x=-15;x<=25;x++)for(int z=-9;z<=36;z++){
        boolean pool=x>=7&&x<=17&&z>=-4&&z<=28;
        for(int a=-4;a<=-1;a++)
            w.setBlockState(new BlockPos(x,y+a,z),(pool&&a>-4?Blocks.WATER:a==-1?Blocks.GRASS_BLOCK:Blocks.STONE).getDefaultState(),2);
        if(x>=-4&&x<=4&&(z==2||z==6||z>=3&&z<=5))
            w.setBlockState(new BlockPos(x,y,z),(z==2||z==6?Blocks.OAK_SLAB:Blocks.OAK_PLANKS).getDefaultState());
        if(x==-6||x==20)w.setBlockState(new BlockPos(x,y,z),(z%5==0?Blocks.OAK_LOG:Blocks.OAK_FENCE).getDefaultState());
        if(x>=-14&&x<=-7&&z==4)for(int k=0;k<9;k++)w.setBlockState(new BlockPos(x,y+k,z),Blocks.STONE_BRICKS.getDefaultState());
        if(x>=-14&&x<=-7&&z<=3)w.setBlockState(new BlockPos(x,y+6,z),Blocks.OAK_PLANKS.getDefaultState());
    }
 }
 static void step(ServerWorld w){
    if(!ready||!start||done||w.getPlayers().isEmpty())return;
    var p=w.getPlayers().getFirst();
    if(i<0){p.changeGameMode(GameMode.CREATIVE);arena(w);}
    if(m==null||t>=(scene.startsWith("swim")?40:85)){
        p.stopRiding();p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,ItemStack.EMPTY);
        if(m!=null)m.discard();
        if(h!=null)h.discard();
        if(++i>=list.length){done=true;return;}
        t=0;
        scene=list[i];ride=scene.startsWith("ride");
        var id=scene.substring(scene.lastIndexOf('-')+1);
        boolean wall=ride&&(id.equals("fiandeira")||id.equals("agulha")),pool=scene.startsWith("swim")||id.equals("boto");
        double x=pool?12:wall?-10:0;
        p.requestTeleport(pool?18:x+4,y,1);
        p.setYaw(0);p.setPitch(0);
        var form=Objects.requireNonNull(Mutation.byId(id),id);
        m=form.base.create(w);
        form.mark(m);
        m.refreshPositionAndAngles(x,pool?y-1.2:ride&&GroundSeat.forType(m.getType())==GroundSeat.AIR?y+2:y,wall?3-m.getWidth()*.5:0,0,0);
        m.setOnGround(!pool && GroundSeat.forType(m.getType())!=GroundSeat.AIR);m.setPersistent();
        if(m instanceof net.minecraft.entity.passive.BatEntity b)b.setRoosting(false);
        w.spawnEntity(m);actor=m.getId();
        if(ride){
            if(m instanceof net.minecraft.entity.passive.TameableEntity pet)pet.setOwner(p);
            var r=new BondRecord(1,UUID.randomUUID(),p.getUuid(),1);
            WorldBondIndex.of(w).create(m,r,500);
            m.setAttached(AttachmentStorage.RECORD,r);
            m.setAttached(PROGRESS,new Progress(1,5,List.of()));
            Bonds.protect(m);
            if(FlightGear.small(m)){
                m.setAttached(FlightGear.WORN,new ItemStack(FlightGear.BAND));
                BondGrowth.update(m);
            }
            m.setAttached(GroundMounts.SADDLE,new ItemStack(Items.SADDLE));
            GroundMounts.loaded(m);

        }else{
            h=EntityType.HUSK.create(w);h.setAiDisabled(true);h.setNoGravity(pool);
            h.refreshPositionAndAngles(x,pool?y-1.4:y,9,180,0);w.spawnEntity(h);
        }
        System.out.println("WBPLAY "+scene+" "+y);
    }
    t++;
    if(ride){
        if(t==9){
            if(GroundSeat.forType(m.getType())!=null){
                if(p.startRiding(m))GroundMounts.resume(m,p,GroundSeat.forType(m.getType()));
            }else if(m instanceof net.minecraft.entity.passive.AbstractHorseEntity horse){
                horse.setTame(true);
                if(horse.canBeSaddled())horse.saddle(new ItemStack(Items.SADDLE),null);
                p.startRiding(m);
            }else if(m instanceof Saddleable animal && animal.canBeSaddled()){
                animal.saddle(new ItemStack(Items.SADDLE),null);
                p.setStackInHand(net.minecraft.util.Hand.MAIN_HAND,new ItemStack(m.getType()==EntityType.PIG?Items.CARROT_ON_A_STICK:Items.WARPED_FUNGUS_ON_A_STICK));
                p.startRiding(m);
            }
        }
        if(m instanceof net.minecraft.entity.passive.LlamaEntity && t%5==0)m.getNavigation().startMovingTo(0,y,14,1);
        p.setYaw(0);p.setPitch((scene.equals("ride-fiandeira")||scene.equals("ride-agulha"))?-55:0);GroundMounts.input(p,0,t<(scene.equals("ride-boto")?40:68)?1:0,false);

    }else if(h.isAlive()){
        m.setTarget(h);
        if(t%5==1)m.getNavigation().startMovingTo(h,1.15);
        var v=h.getPos().subtract(m.getPos());
        if(v.length()>1.35&&t>8){
            var a=v.normalize();
            var u=m.getVelocity();
            if(scene.equals("morce"))m.setVelocity(a.x*.32,a.y*.32,a.z*.32);
            else if(u.horizontalLength()<.13)m.setVelocity(a.x*.19,m.isTouchingWater()?a.y*.16:u.y,a.z*.19);
        }
        if(t%16==0&&v.length()<2.4){
            if(!m.getAttributes().hasAttribute(EntityAttributes.GENERIC_ATTACK_DAMAGE)||!m.tryAttack(h))
                h.damage(w.getDamageSources().mobAttack(m),2);
        }
        CompanionOrders.animate(m);
    }
    if(t%5==0)System.out.printf(Locale.ROOT,"WBPOS %s %d %.2f %.2f %.2f %b %b %.1f %d%n",scene,t,m.getX(),m.getY()-y,m.getZ(),m.isTouchingWater(),p.getVehicle()==m,ride?0:h.getHealth(),CompanionOrders.lastStrike(m));
 }
    public static void register() {
        ServerTickEvents.START_WORLD_TICK.register(w->{
            if(ready&&ride&&m!=null&&m.getWorld()==w&&m.getFirstPassenger() instanceof net.minecraft.entity.player.PlayerEntity p
                &&GroundSeat.forType(m.getType())==GroundSeat.AIR)
                GroundMounts.flightInput(p,m.getId(),t<22?130:t<60?128:0);
        });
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
