package dev.wildbonds.persistence;

import java.util.*;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.block.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.registry.*;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.*;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.math.*;
import net.minecraft.world.World;

/** Centro no nível do piso. A projeção nunca coloca blocos nem gera tickets de chunk. */
public final class NestPlan extends Item {
    private static final Identifier ID=Identifier.of("wildbonds","blueprint_ninho");
    public static final NestPlan PLAN=new NestPlan();
    private static final AttachmentType<GlobalPos> ANCHOR=AttachmentRegistry.<GlobalPos>builder()
        .persistent(GlobalPos.CODEC).syncWith(GlobalPos.PACKET_CODEC,(target,viewer)->target==viewer).buildAndRegister(ID);
    private NestPlan(){super(new Settings().maxCount(1));}
    static void register(){
        Registry.register(Registries.ITEM,ID,PLAN);
        ServerTickEvents.END_SERVER_TICK.register(server->{
            if(server.getTicks()%5!=0)return;
            for(var p:server.getPlayerManager().getPlayerList()){
                var pos=center(p);
                if(pos==null||!pos.isWithinDistance(p.getPos(),48))continue;
                var w=p.getServerWorld();
                if(!w.isRegionLoaded(pos.add(-3,0,-3),pos.add(3,4,3)))continue;
                if(Nursery.nest(w,pos.up(),false)==null){
                    p.removeAttached(ANCHOR);
                    p.playSoundToPlayer(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP,SoundCategory.PLAYERS,1,1.15f);
                    p.sendMessage(Text.literal("Ninho pronto para receber o ovo!").formatted(Formatting.GREEN),true);
                }
            }
        });
    }
    public static BlockPos center(PlayerEntity p){
        var a=p.getAttached(ANCHOR);
        return a!=null&&a.dimension().equals(p.getWorld().getRegistryKey())?a.pos():null;
    }
    @Override public TypedActionResult<ItemStack> use(World w,PlayerEntity p,Hand hand){
        if(p.isSneaking())cancel(p);
        else if(!w.isClient)p.sendMessage(Text.literal("Mire no bloco central do piso. Agache e use para apagar."),true);
        return TypedActionResult.success(p.getStackInHand(hand),w.isClient);
    }
    private void cancel(PlayerEntity p){
        if(!p.getWorld().isClient){p.removeAttached(ANCHOR);p.sendMessage(Text.literal("Projeção apagada."),true);}
    }
    @Override public ActionResult useOnBlock(ItemUsageContext ctx){
        if(ctx.getWorld().isClient)return ActionResult.SUCCESS;
        if(!(ctx.getPlayer() instanceof ServerPlayerEntity p)||p.isSpectator())return ActionResult.FAIL;
        if(p.isSneaking()){cancel(p);return ActionResult.SUCCESS;}
        var w=p.getServerWorld();var pos=ctx.getBlockPos();
        if(!w.isInBuildLimit(pos.up(2))||!w.getWorldBorder().contains(pos.add(-3,0,-3))
            ||!w.getWorldBorder().contains(pos.add(3,0,3))||!w.canPlayerModifyAt(p,pos))return ActionResult.FAIL;
        p.setAttached(ANCHOR,GlobalPos.create(w.getRegistryKey(),pos));
        p.playSoundToPlayer(SoundEvents.ITEM_BOOK_PAGE_TURN,SoundCategory.PLAYERS,.8f,.88f);
        p.sendMessage(Text.literal("Ninho marcado • agache e use o molde para apagar."),true);
        return ActionResult.SUCCESS;
    }
    public enum Need { FENCE, FLOOR, NEST, CLEAR }
    public record Cell(BlockPos pos,Need need){}
    public static List<Cell> missing(World w,BlockPos pos){
        var cells=new ArrayList<Cell>();
        for(int x=-3;x<=3;x++)for(int z=-3;z<=3;z++){
            var floor=pos.add(x,0,z);var up=floor.up();
            if(Math.abs(x)==3||Math.abs(z)==3){
                var s=w.getBlockState(up);
                if(s.isIn(BlockTags.FENCE_GATES)){
                    if(s.get(FenceGateBlock.OPEN))cells.add(new Cell(up,Need.CLEAR));
                }else if(!s.isIn(BlockTags.FENCES)&&!s.isIn(BlockTags.WALLS))
                    cells.add(new Cell(up,s.isReplaceable()?Need.FENCE:Need.CLEAR));
                continue;
            }
            var s=w.getBlockState(floor);
            if(x==0&&z==0){
                if(!(s.isOf(Blocks.HAY_BLOCK)||s.isOf(Blocks.MOSS_BLOCK)||AnimalCare.bonus(s)>0))cells.add(new Cell(floor,Need.NEST));
            }else if(!s.isSideSolidFullSquare(w,floor,Direction.UP))cells.add(new Cell(floor,Need.FLOOR));
            for(int y=1;y<=2;y++)if(!w.isAir(floor.up(y)))cells.add(new Cell(floor.up(y),Need.CLEAR));
        }
        return cells;
    }
}
