package dev.wildbonds.persistence;

import dev.wildbonds.network.MountAction.*;
import java.util.*;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.*;
import net.minecraft.entity.*;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.*;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.*;
import net.minecraft.world.GameRules;

final class WildField {
    private WildField() {}
    private static final Map<Item,Item> COOKED=Map.of(Items.BEEF,Items.COOKED_BEEF, Items.CHICKEN,Items.COOKED_CHICKEN,
        Items.PORKCHOP,Items.COOKED_PORKCHOP,Items.RABBIT,Items.COOKED_RABBIT,Items.MUTTON,Items.COOKED_MUTTON,
        Items.SALMON,Items.COOKED_SALMON,Items.COD,Items.COOKED_COD);
    static ItemStack cook(ItemStack stack) {
        var cooked=COOKED.get(stack.getItem());
        return cooked==null?stack:new ItemStack(cooked,stack.getCount());
    }
    static boolean friendly(LivingEntity e) {
        return e instanceof MobEntity a && (Bonds.bonded(a) || Bonds.nativeOwner(a)!=null);
    }
    static void passive(ServerPlayerEntity p,MobEntity m,String id) {
        if (id.equals("micelion")) {
            m.removeStatusEffect(StatusEffects.POISON);
            p.removeStatusEffect(StatusEffects.POISON);
        }
        if (m.age%10!=0) return;
        switch (id) {
            case "micelion","coralume" -> {
                if (id.equals("coralume")) {
                    if (!m.isTouchingWater()) return;
                    Powers.particles(p,ParticleTypes.GLOW,m.getPos(),6,1.25);
                }
                var old=p.getStatusEffect(StatusEffects.NIGHT_VISION);
                if (old==null || !old.isInfinite() && old.getDuration()<=220)
                    p.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION,240,0,true,false,false));
            }
            case "ursabrasa" -> {
                m.extinguish();
                if (m.age%40==0 && m.getHealth()<m.getMaxHealth())
                    for (var a:BlockPos.iterateOutwards(m.getBlockPos(),3,2,3))
                        if (m.getWorld().isChunkLoaded(a) && m.getWorld().getFluidState(a).isIn(FluidTags.LAVA)) {
                            m.heal(2); break;
                        }
            }
            case "ferrabras","musgante" -> { if(m.age%20==0) gather(m,id,id.equals("ferrabras")?7:4,3+MountCargo.level(m)); }
            case "inferocino" -> { p.extinguish(); m.extinguish(); }
        }
    }
    static boolean available(ItemEntity e) {
        if(!e.isAlive() || e.cannotPickup() || e.getStack().isEmpty()) return false;
        // Preserve itens reservados mesmo quando o dono está desconectado.
        return !e.writeNbt(new net.minecraft.nbt.NbtCompound()).contains("Owner");
    }
    static int pickup(ServerPlayerEntity p,MobEntity m,int radius,int limit) {
        var items=new ArrayList<>(m.getWorld().getEntitiesByClass(ItemEntity.class,m.getBoundingBox().expand(radius),
            e->e.squaredDistanceTo(m)<=radius*radius && !e.cannotPickup() && p.canSee(e)));
        items.sort(Comparator.comparingDouble(e->e.squaredDistanceTo(m)));
        int count=0;
        for(var e:items){
            if(!available(e)) continue;
            var stack=e.getStack();
            int n=Math.min(limit-count,stack.getCount());
            var portion=stack.copyWithCount(n);
            if(p.isCreative() && p.getInventory().getEmptySlot()<0) continue;
            if(!p.getInventory().insertStack(portion)) continue;
            int taken=n-portion.getCount();
            if(taken<=0) continue;
            p.sendPickup(e,taken);
            if(taken==stack.getCount()) e.discard();
            else e.setStack(stack.copyWithCount(stack.getCount()-taken));
            count+=taken;
            if(count>=limit) break;
        }
        return count;
    }
    static int gather(MobEntity m,String id,int r,int budget) {
        if(budget<=0) return 0;
        var w=m.getWorld();
        int pulls=4;
        for (var e:w.getEntitiesByClass(ItemEntity.class,m.getBoundingBox().expand(r),
                e->e.isAlive() && !e.cannotPickup() && e.squaredDistanceTo(m)<=r*r && m.canSee(e) && available(e))) {
            var stack=e.getStack();
            String name=Registries.ITEM.getId(stack.getItem()).getPath();
            if (id.equals("abissal") && !e.isTouchingWater()) continue;
            if (id.equals("musgante") && !(name.endsWith("_seeds") || name.endsWith("_sapling")
                || name.endsWith("berries") || stack.isOf(Items.APPLE) || stack.isOf(Items.MELON_SLICE))) continue;
            if (id.equals("ferrabras") && !(name.endsWith("_ore") || name.endsWith("_ingot") || name.endsWith("_nugget")
                || stack.isOf(Items.RAW_IRON) || stack.isOf(Items.RAW_COPPER) || stack.isOf(Items.RAW_GOLD)
                || stack.isOf(Items.ANCIENT_DEBRIS) || stack.isOf(Items.NETHERITE_SCRAP))) continue;
            var bag=MountCargo.of(m);
            if (!bag.canInsert(stack)) continue;
            if (e.distanceTo(m)>m.getWidth()*.5+1.5) {
                if(pulls--<=0) continue;
                e.setVelocity(m.getPos().subtract(e.getPos()).normalize().multiply(.62).add(0,.14,0));
                e.velocityDirty=true;
            } else {
                int n=Math.min(stack.getCount(),budget);
                int taken=n-bag.addStack(stack.copyWithCount(n)).getCount();
                if(taken<=0) continue;
                if(taken==stack.getCount()) e.discard();
                else e.setStack(stack.copyWithCount(stack.getCount()-taken));
                budget-=taken;
                if(budget==0) break;
            }
        }
        return budget;
    }
    static boolean allowed(ServerPlayerEntity p,BlockPos a,BlockState b) {
        ServerWorld w=p.getServerWorld();
        return p.canModifyBlocks() && w.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)
            && w.getWorldBorder().contains(a) && !b.hasBlockEntity() && w.canPlayerModifyAt(p,a)
            && PlayerBlockBreakEvents.BEFORE.invoker().beforeBlockBreak(w,p,a,b,null)
            && w.getBlockState(a)==b;
    }
    static void terrain(ServerPlayerEntity p,MobEntity m,int r,boolean melt) {
        var w=p.getServerWorld();
        int budget=melt?16:6;
        var center=m.getBlockPos();
        for (var it:BlockPos.iterateOutwards(center,r,2,r)) {
            if (it.getSquaredDistance(center)>r*r || !w.isChunkLoaded(it)) continue;
            var a=it.toImmutable();
            var b=w.getBlockState(a);
            BlockState change=null;
            if (melt) {
                if (b.isOf(Blocks.SNOW)) change=Blocks.AIR.getDefaultState();
                if (b.isOf(Blocks.ICE) || b.isOf(Blocks.FROSTED_ICE))
                    change=(w.getDimension().ultrawarm()?Blocks.AIR:Blocks.WATER).getDefaultState();
            } else {
                if (b.isOf(Blocks.FIRE)) change=Blocks.AIR.getDefaultState();
                if (a.getY()==center.getY()-1 && b.isOf(Blocks.WATER) && b.getFluidState().isStill()
                        && w.isAir(a.up()) && w.isSpaceEmpty(new Box(a))) change=Blocks.FROSTED_ICE.getDefaultState();
            }
            if (change!=null && allowed(p,a,b) && w.setBlockState(a,change)) {
                if (change.isOf(Blocks.FROSTED_ICE)) w.scheduleBlockTick(a,Blocks.FROSTED_ICE,60+w.random.nextInt(45));
                if (--budget==0) break;
            }
        }
    }
    static Map<BlockPos,BlockState> obstacles(ServerPlayerEntity p,MobEntity m,Vec3d aim) {
        var w=p.getServerWorld();
        var area=m.getBoundingBox().stretch(aim.multiply(1,0,1).normalize().multiply(1.3)).contract(.01);
        var blocks=new LinkedHashMap<BlockPos,BlockState>();
        for (var it:BlockPos.iterate(BlockPos.ofFloored(area.minX,area.minY,area.minZ),
                BlockPos.ofFloored(area.maxX,area.maxY,area.maxZ))) {
            if (!w.isChunkLoaded(it) || !w.canPlayerModifyAt(p,it)) continue;
            var b=w.getBlockState(it);
            if (!(b.isOf(Blocks.DIRT)||b.isOf(Blocks.GRASS_BLOCK)||b.isOf(Blocks.SAND)||b.isOf(Blocks.GRAVEL)
                ||b.isIn(BlockTags.LEAVES)||b.isOf(Blocks.SNOW)||b.isOf(Blocks.STONE))) continue;
            blocks.put(it.toImmutable(),b);
            if(blocks.size()==16) break;
        }
        return blocks;
    }
    static void clearPath(ServerPlayerEntity p,Map<BlockPos,BlockState> blocks) {
        var w=p.getServerWorld();
        blocks.forEach((a,b)->{
            if(w.isChunkLoaded(a) && w.getBlockState(a)==b && allowed(p,a,b)) w.breakBlock(a,true,p);
        });
    }
    static void spring(ServerPlayerEntity p,MobEntity m,int r,int level) {
        var w=p.getServerWorld();
        Powers.ring(p,m.getPos(),r,ParticleTypes.HAPPY_VILLAGER);
        for (var a:w.getEntitiesByClass(MobEntity.class,m.getBoundingBox().expand(r),e->MountSkills.owns(p,e) && m.canSee(e) && e.getHealth()<e.getMaxHealth()).stream().limit(5).toList()) a.heal(1+level/2);
        int budget=3+level,trees=1;
        for (var it:BlockPos.iterateOutwards(m.getBlockPos(),r,3,r)) {
            if (it.getSquaredDistance(m.getBlockPos())>r*r || !w.isChunkLoaded(it)) continue;
            var b=w.getBlockState(it);
            if (!(b.getBlock() instanceof Fertilizable plant) || !(b.getBlock() instanceof CropBlock ||
                b.isOf(Blocks.SWEET_BERRY_BUSH) || b.isOf(Blocks.BAMBOO) || b.isOf(Blocks.BAMBOO_SAPLING)
                || level>=3 && trees>0 && b.getBlock() instanceof SaplingBlock)) continue;
            var a=it.toImmutable();
            if (!plant.isFertilizable(w,a,b) || !allowed(p,a,b)) continue;
            if (b.getBlock() instanceof SaplingBlock) {
                if (!w.isRegionLoaded(a.add(-8,0,-8),a.add(8,0,8))) continue;
                trees--;
                plant.grow(w,w.random,a,b);
                b=w.getBlockState(a);
                if (!(b.getBlock() instanceof SaplingBlock)) continue;
            }
            plant.grow(w,w.random,a,b);
            Powers.particles(p,ParticleTypes.HAPPY_VILLAGER,Vec3d.ofCenter(a),5,.35);
            if (--budget==0) break;
        }
    }

    // Consulta apenas os trechos já carregados. Ordena sinais por tipo e distância.
    static void echo(ServerPlayerEntity p,MobEntity m,int level) {
        var w=p.getServerWorld();
        int r=8+2*level;
        BlockPos o=m.getBlockPos();
        var marks=new ArrayList<Mark>();
        BlockPos nearest=null,cave=null;
        String kind="ruin";
        Powers.ring(p,m.getPos(),r,ParticleTypes.END_ROD);
        for (var it:BlockPos.iterateOutwards(o,r,r,r)) {
            if (it.getY()>o.getY()+3 || it.getSquaredDistance(o)>r*r || w.isOutOfHeightLimit(it)
                || !w.getWorldBorder().contains(it) || !w.isChunkLoaded(it)) continue;
            var b=w.getBlockState(it);
            boolean dig=b.isOf(Blocks.SUSPICIOUS_SAND) || b.isOf(Blocks.SUSPICIOUS_GRAVEL);
            boolean loot=b.getBlock() instanceof ChestBlock || b.isOf(Blocks.BARREL) || b.isOf(Blocks.VAULT);
            if (dig || loot || b.isOf(Blocks.CHISELED_STONE_BRICKS) || b.isOf(Blocks.TRIAL_SPAWNER) || b.isOf(Blocks.SPAWNER)) {
                if (marks.size()<128) marks.add(new Mark(it.toImmutable(),dig?0xffffbe57:loot?0xff74fff2:0xffcf98ff));
                if (nearest==null || it.getSquaredDistance(o)<nearest.getSquaredDistance(o)) {
                    nearest=it.toImmutable();
                    kind=dig?"dig":loot?"loot":"ruin";
                }
            } else if (level>=3 && it.getY()<o.getY()-4 && b.isAir() && w.isAir(it.up()) &&
                    w.getBlockState(it.down()).isSolidBlock(w,it.down()) && (cave==null || it.getSquaredDistance(o)<cave.getSquaredDistance(o)))
                cave=it.toImmutable();
        }
        // As referências vêm da geração já concluída. Não chamar locate nem criar chunks.
        for (int x=(o.getX()-r)>>4;x<=(o.getX()+r)>>4;x++)
            for (int z=(o.getZ()-r)>>4;z<=(o.getZ()+r)>>4;z++) {
                var chunk=w.getChunkManager().getWorldChunk(x,z,false);
                if (chunk==null) continue;
                for (var start:chunk.getStructureStarts().values()) {
                    if (!start.hasChildren()) continue;
                    var center=start.getBoundingBox().getCenter();
                    if (center.getY()>=o.getY() || !w.isChunkLoaded(center) || center.getSquaredDistance(o)>4*r*r) continue;
                    if (marks.size()<150) marks.add(new Mark(center,0xffcf98ff));
                    if (nearest==null || center.getSquaredDistance(o)<nearest.getSquaredDistance(o)) {
                        nearest=center; kind="ruin";
                    }
                }
            }
        if (cave!=null) {
            marks.add(new Mark(cave,0xff89b8ff));
            if (nearest==null) { nearest=cave; kind="cave"; }
        }
        ServerPlayNetworking.send(p,new Scan(m.getId(),marks));
        if (nearest==null) MountSkills.message(p,"silence");
        else {
            double bearing=Math.toDegrees(Math.atan2(o.getX()-nearest.getX(),nearest.getZ()-o.getZ()));
            Powers.point(m,bearing);
            int sector=Math.floorMod((int)Math.round((bearing-p.getYaw())/45),8);
            String arrow=new String[]{"↑","↗","→","↘","↓","↙","←","↖"}[sector];
            MountSkills.message(p,"echo."+kind,nearest.getX(),nearest.getY(),nearest.getZ(),arrow,
                Math.round(Math.sqrt(nearest.getSquaredDistance(o))));
        }
    }
}
