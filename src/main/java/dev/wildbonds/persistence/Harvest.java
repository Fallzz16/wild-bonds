package dev.wildbonds.persistence;

import dev.wildbonds.network.ImpactFx;
import java.util.*;
import dev.wildbonds.network.MountAction.Gain;
import dev.wildbonds.network.MountAction.Receipt;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundCategory;
import net.minecraft.particle.BlockStateParticleEffect;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.block.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.*;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.hit.*;
import net.minecraft.util.math.*;
import net.minecraft.world.GameRules;
import net.minecraft.world.RaycastContext;

/** Uma ação deliberada por vez. Sem mineração genérica de blocos com dados ou inventários. */
final class Harvest {
    private final ServerPlayerEntity p;
    private final MobEntity m;
    private final ServerWorld w;
    private final String kind;
    private int changed;
    private int ores;

    Harvest(ServerPlayerEntity p,MobEntity m) {
        this.p=p; this.m=m; w=p.getServerWorld(); kind=Bonds.species(m);
    }

    static boolean ore(BlockState b) { return HarvestPlan.ore(b); }
    private int excess;
    private HarvestPlan.Cell impact;
    private final Map<Item,Integer> stored=new LinkedHashMap<>();

    private void collect(ItemStack item,double rate) {
        if (item.isEmpty()) return;
        var bag=MountCargo.of(m);
        Item type=item.getItem();
        int before=bag.count(type);
        excess+=MountCargo.collect(m,item,rate);
        int n=bag.count(type)-before;
        if (n>0) stored.merge(type,n,Integer::sum);
    }
    private boolean ready() {
        return p.canModifyBlocks() && w.getGameRules().getBoolean(GameRules.DO_TILE_DROPS);
    }
    HarvestPlan plan(boolean secondary,boolean animalView) {
        return ready() ? HarvestPlan.select(p,m,secondary,animalView) : null;
    }

    private boolean loaded(BlockPos a) {
        return !w.isOutOfHeightLimit(a) && w.isChunkLoaded(a) && w.getWorldBorder().contains(a);
    }
    private boolean allowed(BlockPos a,BlockState b) {
        return loaded(a) && !b.hasBlockEntity() && b.getHardness(w,a)>=0 && w.canPlayerModifyAt(p,a)
            && PlayerBlockBreakEvents.BEFORE.invoker().beforeBlockBreak(w,p,a,b,null)
            && w.getBlockState(a)==b;
    }

    // Não pague bônus por recolocar e recolher o mesmo bloco indefinidamente.
    static double yieldRate(BlockState state,ItemStack drop,double rate) {
        return ore(state) || drop.isOf(state.getBlock().asItem()) ? 1 : rate;
    }

    private boolean take(BlockPos a,BlockState b,Item tool,double rate) {
        if (!allowed(a,b)) return false;
        var held = new ItemStack(tool);
        var drops = Block.getDroppedStacks(b,w,a,null,p,held);
        if (!w.breakBlock(a,false,p)) return false;
        for (var item:drops) collect(item,yieldRate(b,item,rate));
        b.onStacksDropped(w,a,held,true);
        PlayerBlockBreakEvents.AFTER.invoker().afterBlockBreak(w,p,a,b,null);
        changed++;
        return true;
    }

    // Conservar o alvo do início do golpe. Revalidar alcance, linha de visão e cada estado
    // no impacto, sem transferir o golpe para outro bloco se o piloto mudar a mira.
    private boolean reachable(HarvestPlan plan,boolean animalView) {
        if (!ready() || !loaded(plan.center()) || w.getBlockState(plan.center())!=plan.initial()) return false;
        if (!plan.targeted()) return m.getBlockPos().equals(plan.center());
        Vec3d eye=animalView ? m.getEyePos() : p.getEyePos();
        Vec3d ray=plan.point().subtract(eye);
        double reach=HarvestPlan.reach(m);
        if (ray.lengthSquared()>reach*reach+.0001 || !loaded(BlockPos.ofFloored(eye))) return false;
        var hit=w.raycast(new RaycastContext(eye,plan.point().add(ray.normalize().multiply(.015)),
            RaycastContext.ShapeType.OUTLINE,RaycastContext.FluidHandling.NONE,p));
        return hit.getType()==HitResult.Type.BLOCK && hit.getBlockPos().equals(plan.center());
    }

    int run(HarvestPlan plan,boolean secondary,boolean animalView) {
        if (plan==null || !reachable(plan,animalView)) return 0;
        boolean tree=secondary && kind.equals("ravager");
        if (tree && !HarvestPlan.stillTree(w,plan)) return 0;
        ores=0;
        BlockPos blocked=null;
        int stopped=-1;
        for (var cell:plan.cells()) {
            // As células de uma coluna são contíguas. Respeite uma proteção no meio do túnel.
            if (cell.column()>=0 && cell.column()==stopped) continue;
            var a=cell.pos();
            var b=cell.state();
            if (blocked!=null && a.getX()==blocked.getX() && a.getZ()==blocked.getZ()) continue;
            int before=changed;
            if (loaded(a) && w.getBlockState(a)==b) work(a,b,plan.center(),secondary);
            if (changed==before) {
                if ((tree || cell.column()>=0) && a.equals(plan.center())) return 0;
                stopped=cell.column();
                if (b.isOf(Blocks.BAMBOO)) blocked=a;
            } else if (impact==null || a.equals(plan.center())) impact=cell;
        }
        if (changed>0 && plan.tunnel()!=null) GroundMounts.passage(m,plan);
        if (impact!=null) effect(impact.pos(),impact.state(),plan,Math.min(16,5+changed));
        return changed;
    }

    // Não dispare eventos de quebra, sorteios de loot ou mudanças no mundo antes da última batida.
    boolean tap(HarvestPlan plan,boolean animalView,int blows) {
        if (!reachable(plan,animalView) || !w.canPlayerModifyAt(p,plan.center())) return false;
        var pos=plan.crackPos();
        if(!loaded(pos) || !w.canPlayerModifyAt(p,pos)) return false;
        effect(pos,w.getBlockState(pos),plan,Math.min(12,3+2*blows));
        return true;
    }

    private void effect(BlockPos pos,BlockState b,HarvestPlan plan,int particles) {
        var sound=b.getSoundGroup();
        float power=m.getWidth()>1.2f ? 1f : .78f;
        w.playSound(null,pos,sound.getHitSound(),SoundCategory.BLOCKS,.76f*power,
            sound.getPitch()*(kind.equals("ravager")?.72f:kind.equals("iron_golem")?.85f:1f));
        var dust=new BlockStateParticleEffect(ParticleTypes.BLOCK,b);
        Vec3d point=pos.equals(plan.center()) ? plan.point() : Vec3d.ofCenter(pos);
        w.spawnParticles(dust,point.x,point.y,point.z,particles,.22,.16,.22,.09);
        if(plan.tunnel()!=null || kind.equals("iron_golem") || kind.equals("ravager"))
            ImpactFx.send(m,ImpactFx.Kind.MINING,m.getEyePos(),point,changed>0?1.7:.7,8,b);
    }

    void report() {
        var loot=stored.entrySet().stream().filter(e->e.getValue()>0).limit(54)
            .map(e->new Gain(Registries.ITEM.getId(e.getKey()),e.getValue())).toList();
        ServerPlayNetworking.send(p,new Receipt(m.getId(),changed,excess,loot));
    }

    private void work(BlockPos a,BlockState b,BlockPos center,boolean second) {
        if (ore(b)) {
            if(ores<1+MountCargo.level(m) && take(a,b,Items.DIAMOND_PICKAXE,1)) ores++;
            return;
        }
        switch (kind) {
            case "iron_golem" -> {
                // A folga da cabine não multiplica os ganhos. Um golpe preciso mantém seu bônus.
                double bonus=second ? 1.5 : 2.5;
                take(a,b,Items.DIAMOND_PICKAXE,bonus);
            }
            case "ravager" -> {
                if (b.isIn(BlockTags.LOGS)) take(a,b,Items.DIAMOND_AXE,1.25);
                else take(a,b,Items.DIAMOND_PICKAXE,1.5);
            }
            case "camel" -> take(a,b,Items.DIAMOND_SHOVEL,1.5);
            case "hoglin" -> {
                if (b.isOf(Blocks.NETHERRACK))
                    take(a,b,Items.DIAMOND_PICKAXE,1.5);
                else take(a,b,Items.DIAMOND_HOE,1.5);
            }
            case "pig" -> {
                if (second) {
                    if (w.isAir(a.up()) && allowed(a,b) && w.setBlockState(a,Blocks.FARMLAND.getDefaultState())) changed++;
                } else if (b.getBlock() instanceof CropBlock crop) crop(a,b,crop);
            }
            case "panda" -> {
                if (b.isOf(Blocks.BAMBOO)) take(a,b,Items.DIAMOND_SWORD,1.5);
                else if (b.isOf(Blocks.SWEET_BERRY_BUSH)) {
                    if (!allowed(a,b)) return;
                    int berries=b.get(SweetBerryBushBlock.AGE)-1+w.random.nextInt(2);
                    if (w.setBlockState(a,b.with(SweetBerryBushBlock.AGE,1))) {
                        collect(new ItemStack(Items.SWEET_BERRIES,berries),1.5);
                        changed++;
                    }
                } else take(a,b,Items.SHEARS,1.5);
            }
            case "cow","mooshroom" -> {
                if (!b.isOf(Blocks.GRASS_BLOCK)) take(a,b,Items.DIAMOND_HOE,1.5);
                else if (w.getBlockState(a.up()).getCollisionShape(w,a.up()).isEmpty() && allowed(a,b)) {
                    if (w.random.nextInt(3)==0 || a.getX()==center.getX() && a.getZ()==center.getZ())
                        collect(new ItemStack(Items.WHEAT_SEEDS),1.5);
                    changed++;
                }
            }
        }
    }

    private void crop(BlockPos a,BlockState b,CropBlock crop) {
        if (!allowed(a,b)) return;
        var loot=Block.getDroppedStacks(b,w,a,null,p,ItemStack.EMPTY);
        if (!w.breakBlock(a,false,p)) return;
        for (var drop:loot) {
            boolean root=drop.isOf(Items.POTATO)||drop.isOf(Items.CARROT);
            collect(drop,root?1.25:1.5);
        }
        PlayerBlockBreakEvents.AFTER.invoker().afterBlockBreak(w,p,a,b,null);
        Item seed=crop.asItem();
        MountCargo bag=MountCargo.of(m);
        var planted=crop.withAge(0);
        if (w.isAir(a) && planted.canPlaceAt(w,a) && bag.count(seed)>0
                && w.canPlayerModifyAt(p,a) && w.setBlockState(a,planted)) {
            bag.removeItem(seed,1);
            stored.merge(seed,-1,Integer::sum);
        }
        changed++;
    }
}
