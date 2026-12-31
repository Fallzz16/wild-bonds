package dev.wildbonds.persistence;

import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.fabricmc.fabric.api.entity.FakePlayer;
import net.minecraft.test.*;
import net.minecraft.entity.*;
import net.minecraft.block.*;
import net.minecraft.block.entity.HopperBlockEntity;
import net.minecraft.item.*;
import net.minecraft.util.math.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import java.util.*;
import static dev.wildbonds.persistence.AttachmentStorage.RECORD;

public class RanchTests implements FabricGameTest {
    ServerPlayerEntity owner(TestContext ctx){
        return FakePlayer.get(ctx.getWorld(),new com.mojang.authlib.GameProfile(UUID.randomUUID(),"WBRanch"));
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void inheritance(TestContext ctx){
        var w=ctx.getWorld();
        var a=EntityType.COW.create(w);var b=EntityType.HORSE.create(w);var child=EntityType.HORSE.create(w);
        var d=CompanionLife.memory(a);var e=CompanionLife.memory(b);
        int[] u={10,20,30,40,50,60,70,80,90,100},v={40,80,20,90,30,90,45,85,70,80};
        d.putIntArray("physical",u);e.putIntArray("physical",v);
        d.putIntArray("practice",new int[]{1000,1000,0,0,0});
        var egg=new NbtCompound();egg.putUuid("id",new UUID(45,89));
        Genome.conceive(egg,a,b);
        ctx.assertTrue(egg.getIntArray("athleticGenes")[7]==86,"Mutação favorável antes da eclosão");
        egg.putUuid("id",new UUID(45,90));
        Genome.conceive(egg,a,b);Genome.hatch(child,egg);
        var out=Physique.genes(child);
        for(int i=0;i<5;i++){
            int j=2*i;
            int score=Physique.express(out[j],out[j+1]);
            ctx.assertTrue(Arrays.stream(Physique.forecast(u,v,i)).anyMatch(n->n==score),"Previsão genética "+i);
        }
        ctx.assertTrue(!CompanionLife.memory(child).contains("practice"),"Treino herdado");
        Mutation.SOLARCA.mark(child);
        ctx.assertTrue(Powers.special(child).equals("solarca")&&child.getMaxHealth()==62,"Solarca");
        Physique.apply(child,CompanionLife.memory(child));float hp=child.getMaxHealth();
        Physique.apply(child,CompanionLife.memory(child));ctx.assertTrue(hp==child.getMaxHealth(),"Bônus duplicado");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void logistics(TestContext ctx){
        var w=ctx.getWorld();var p=owner(ctx);
        var pos=ctx.getAbsolutePos(new BlockPos(3,2,3));
        p.setPosition(Vec3d.ofCenter(pos.up()));
        w.setBlockState(pos.down(),Blocks.CHEST.getDefaultState());
        w.setBlockState(pos,Blocks.HOPPER.getDefaultState());
        var h=(HopperBlockEntity)w.getBlockEntity(pos);
        var m=EntityType.DOLPHIN.create(w);var b=EntityType.DOLPHIN.create(w);
        m.setPosition(Vec3d.ofCenter(pos.up()));b.setPosition(Vec3d.ofCenter(pos.up(2)));
        ctx.assertTrue(w.spawnEntity(m)&&w.spawnEntity(b)&&Family.bond(w,m,p.getUuid(),UUID.randomUUID())&&Family.bond(w,b,p.getUuid(),UUID.randomUUID()),"Vínculos");
        h.setAttached(FarmWork.CLAIM,m.getAttachedOrThrow(RECORD).creatureId().toString());
        FarmWork.begin(p,m,"pescar",pos);
        ctx.assertTrue(FarmWork.free(h,m)&&!FarmWork.free(h,b),"Exclusividade");
        var s=new FarmWork.State();
        m.setAttached(FarmWork.CARGO,new ItemStack(Items.COD,3));
        FarmWork.deliver(w,m,s,pos,p,w.getTime(),true);
        ctx.assertTrue(h.getStack(0).getCount()==3&&!m.hasAttached(FarmWork.CARGO),"Funil não recebeu");
        for(int i=0;i<h.size();i++)h.setStack(i,new ItemStack(Items.STONE,64));
        m.setAttached(FarmWork.CARGO,new ItemStack(Items.SALMON,2));
        FarmWork.deliver(w,m,s,pos,p,w.getTime(),true);
        ctx.assertTrue(p.getInventory().count(Items.SALMON)==2&&!m.hasAttached(FarmWork.CARGO)&&!FarmWork.busy(m)&&FarmWork.free(h,b),"Retorno ou duplicação");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void ranch(TestContext ctx){
        var w=ctx.getWorld();var p=owner(ctx);
        var q=ctx.getAbsolutePos(new BlockPos(3,2,3));
        var m=EntityType.HORSE.create(w);m.setPosition(Vec3d.ofBottomCenter(q));
        ctx.assertTrue(w.spawnEntity(m)&&Family.bond(w,m,p.getUuid(),UUID.randomUUID()),"Domado");
        ctx.assertTrue(!FarmWork.plant(Blocks.WHEAT.getDefaultState())&&!FarmWork.plant(Blocks.OAK_SAPLING.getDefaultState())
            &&FarmWork.plant(Blocks.DANDELION.getDefaultState()),"Canteiro");
        for(int i=0;i<4;i++)Farmstead.feed(m,i);
        var d=CompanionLife.memory(m);
        ctx.assertTrue(Farmstead.nutrients(d,w.getTime())==4&&Farmstead.nutrients(d,w.getTime()+12001)==0,"Dieta");
        var heated=Farmstead.incubator.getDefaultState().with(AnimalCare.PORTIONS,1);
        ctx.assertTrue(Farmstead.hot(heated)&&AnimalCare.bonus(heated)==20&&!Farmstead.hot(Farmstead.incubator.getDefaultState()),"Calor");
        Mutation.SOLARCA.mark(m);
        String id=m.getAttachedOrThrow(RECORD).creatureId().toString();
        p.setPosition(m.getPos());
        Physique.learn(p,"0"+id);Physique.learn(p,"1"+id);
        ctx.assertTrue(Physique.rank(d,0)==1&&Physique.rank(d,1)==0,"Gasto duplo");
        Physique.train(m,0,4000);ctx.assertTrue(d.getIntArray("practice")[0]==1000,"Teto de treino");
        ctx.complete();
    }
    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void collectionAndGrazing(TestContext ctx){
        var w=ctx.getWorld();var p=owner(ctx);
        p.changeGameMode(net.minecraft.world.GameMode.SURVIVAL);
        var base=ctx.getAbsolutePos(new BlockPos(3,2,3));
        for(var cell:BlockPos.iterate(base.add(-2,-1,-2),base.add(2,-1,2)))w.setBlockState(cell.toImmutable(),Blocks.GRASS_BLOCK.getDefaultState());
        var m=EntityType.HORSE.create(w);
        m.setPosition(Vec3d.ofBottomCenter(base));m.setOnGround(true);
        p.setPosition(Vec3d.ofBottomCenter(base.west(2)));
        ctx.assertTrue(w.spawnEntity(m)&&Family.bond(w,m,p.getUuid(),UUID.randomUUID()),"Vínculo para tarefas");
        var item=new ItemEntity(w,m.getX()+.4,m.getY(),m.getZ(),new ItemStack(Items.APPLE,4));
        item.resetPickupDelay();w.spawnEntity(item);
        FarmWork.begin(p,m,"coletar",base);
        FarmWork.seek(w,m,new FarmWork.State(),base,w.getTime(),false);
        ctx.assertTrue(!item.isAlive()&&m.hasAttached(FarmWork.CARGO)&&Farmstead.satchel(m),"Coleta e equipamento");
        FarmWork.stop(m,p);
        ctx.assertTrue(p.getInventory().count(Items.APPLE)==4&&!Farmstead.satchel(m),"Devolução da carga manual");
        var flower=base.south();
        w.setBlockState(flower,Blocks.DANDELION.getDefaultState());
        FarmWork.begin(p,m,"pastar",base);
        FarmWork.graze(w,m,p,new FarmWork.State(),base,w.getTime());
        ctx.assertTrue(w.getBlockState(flower).isAir()&&Farmstead.nutrients(CompanionLife.memory(m),w.getTime())>0,"Pastoreio e nutrição");
        ctx.complete();
    }

    @GameTest(templateName=FabricGameTest.EMPTY_STRUCTURE)
    public void fishing(TestContext ctx){
        var w=ctx.getWorld();
        var pos=ctx.getAbsolutePos(new BlockPos(3,2,3));
        for(var q:BlockPos.iterate(pos.add(-2,-1,-2),pos.add(2,1,2)))w.setBlockState(q.toImmutable(),Blocks.WATER.getDefaultState());
        var m=EntityType.DOLPHIN.create(w);var f=EntityType.COD.create(w);var owner=owner(ctx);
        m.setPosition(Vec3d.ofCenter(pos));f.setPosition(Vec3d.ofCenter(pos.east()));
        m.setAiDisabled(true);f.setAiDisabled(true);
        ctx.assertTrue(w.spawnEntity(m)&&w.spawnEntity(f)&&Family.bond(w,m,owner.getUuid(),UUID.randomUUID()),"Animais aquáticos");
        ctx.waitAndRun(3,()->{
            ctx.assertTrue(f.isTouchingWater()&&Bonds.blocked(m,f),"Proteção fora da tarefa");
            var d=CompanionLife.memory(m);d.putString("job","pescar");
            var s=m.getAttachedOrCreate(FarmWork.STATE,FarmWork.State::new);
            Physique.apply(m,d);
            FarmWork.seek(w,m,s,pos,w.getTime(),true);
            ctx.assertTrue(!f.isAlive(),"Ataque a bacalhau");
            ctx.assertTrue(m.hasAttached(FarmWork.CARGO)&&m.getAttachedOrThrow(FarmWork.CARGO).isOf(Items.COD),"Captura do drop real");
            ctx.assertTrue(Bonds.blocked(m,f),"Fim da exceção de pesca");
            ctx.complete();
        });
    }
}
