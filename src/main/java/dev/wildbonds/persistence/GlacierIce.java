package dev.wildbonds.persistence;

import net.minecraft.block.*;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.registry.*;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import java.util.List;

/** The original ground travels with the ice in the chunk. No transient global list or chunk tickets. */
final class GlacierIce extends Block {
    private static final List<BlockState> BASE=List.of(Blocks.STONE.getDefaultState(),Blocks.DIRT.getDefaultState(),
        Blocks.GRASS_BLOCK.getDefaultState(),Blocks.SNOW_BLOCK.getDefaultState(),Blocks.SAND.getDefaultState(),
        Blocks.GRAVEL.getDefaultState(),Blocks.PACKED_ICE.getDefaultState(),Blocks.ICE.getDefaultState(),
        Blocks.DEEPSLATE.getDefaultState(),Blocks.COARSE_DIRT.getDefaultState());
    static final IntProperty SOURCE=IntProperty.of("source",0,BASE.size()-1);
    static final GlacierIce BLOCK=new GlacierIce();
    static final GlacierIce CHAR=new GlacierIce(true);
    static void register(){
        Registry.register(Registries.BLOCK,Identifier.of("wildbonds","gelo_glaciarca"),BLOCK);
        Registry.register(Registries.BLOCK,Identifier.of("wildbonds","carvao_ursabrasa"),CHAR);
    }
    private GlacierIce(){this(false);}
    private GlacierIce(boolean coal){
        super(AbstractBlock.Settings.create().mapColor(MapColor.PALE_PURPLE).strength(-1,3600000)
            .slipperiness(coal?.6f:.989f).sounds(coal?net.minecraft.sound.BlockSoundGroup.STONE:net.minecraft.sound.BlockSoundGroup.GLASS)
            .pistonBehavior(PistonBehavior.BLOCK).dropsNothing());
    }
    @Override protected void appendProperties(StateManager.Builder<Block,BlockState> builder){builder.add(SOURCE);}
    @Override protected void scheduledTick(BlockState state,ServerWorld world,BlockPos pos,Random random){
        if(world.getBlockState(pos)==state)world.setBlockState(pos,BASE.get(state.get(SOURCE)),Block.NOTIFY_ALL);
    }
    static int freeze(ServerPlayerEntity player,MobEntity mount,int radius){
        return cover(player,mount,radius,BLOCK);
    }
    static int cover(ServerPlayerEntity player,MobEntity mount,int radius,GlacierIce skin){
        var w=player.getServerWorld();
        if(!mount.isOnGround())return 0;
        BlockPos center=BlockPos.ofFloored(mount.getX(),mount.getY()-.05,mount.getZ());
        int r=Math.min(radius,MathHelper.ceil(mount.getWidth()*.5+1.1)),count=0;
        for(var cursor:BlockPos.iterateOutwards(center,r,0,r)){
            var pos=cursor.toImmutable();
            if(!w.isChunkLoaded(pos) || pos.getSquaredDistance(center)>r*r)continue;
            BlockState base=w.getBlockState(pos);
            int index=BASE.indexOf(base);
            if(index<0 || !w.isAir(pos.up()) || !WildField.allowed(player,pos,base))continue;
            if(w.setBlockState(pos,skin.getDefaultState().with(SOURCE,index),Block.NOTIFY_ALL)){
                w.scheduleBlockTick(pos,skin,85+w.random.nextInt(21));
                count++;
            }
        }
        return count;
    }
}