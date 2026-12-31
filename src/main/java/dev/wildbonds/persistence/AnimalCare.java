package dev.wildbonds.persistence;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.block.*;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.math.*;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.*;
import static net.minecraft.item.Items.*;
import static dev.wildbonds.persistence.AttachmentStorage.RECORD;

final class AnimalCare {
    static final IntProperty PORTIONS=IntProperty.of("portions",0,3);
    private static final class Furniture extends Block {
        final boolean bed;
        Furniture(boolean bed){
            super(Settings.copy(bed?Blocks.WHITE_WOOL:Blocks.OAK_PLANKS).nonOpaque());
            this.bed=bed;
            setDefaultState(getDefaultState().with(PORTIONS,0));
        }
        @Override protected void appendProperties(StateManager.Builder<Block,BlockState> b){b.add(PORTIONS);}
        @Override protected VoxelShape getOutlineShape(BlockState s,BlockView w,BlockPos pos,ShapeContext ctx){
            return createCuboidShape(0,0,0,16,bed?4:9,16);
        }
    }
    static Block food,water,bed,straw,moss;
    static Block add(String key,Block block){
        var id=Identifier.of("wildbonds",key);
        Registry.register(Registries.BLOCK,id,block);
        Registry.register(Registries.ITEM,id,new BlockItem(block,new Item.Settings()));
        return block;
    }
    static void register(){
        food=add("feed_trough",new Furniture(false));
        water=add("water_trough",new Furniture(false));
        bed=add("animal_bed",new Furniture(true));
        straw=add("straw_nest",new Block(AbstractBlock.Settings.copy(Blocks.HAY_BLOCK).nonOpaque()));
        moss=add("moss_nest",new Block(AbstractBlock.Settings.copy(Blocks.MOSS_BLOCK).nonOpaque()));
        UseBlockCallback.EVENT.register((p,w,h,hit)->{
            var pos=hit.getBlockPos();
            var s=w.getBlockState(pos);
            if(p.isSpectator()||p.isSneaking()||(!s.isOf(food)&&!s.isOf(water)))return ActionResult.PASS;
            var stack=p.getStackInHand(h);
            boolean drink=s.isOf(water);
            int n=s.get(PORTIONS);
            boolean fill=drink?stack.isOf(WATER_BUCKET):stack.isOf(WHEAT)||stack.isOf(CARROT)||stack.isOf(WHEAT_SEEDS);
            if(!fill&&!stack.isEmpty())return ActionResult.PASS;
            if(!w.isClient&&w.canPlayerModifyAt(p,pos)){
                if(fill&&n<3&&w.setBlockState(pos,s.with(PORTIONS,drink?3:n+1))){
                    if(drink)p.setStackInHand(h,ItemUsage.exchangeStack(stack,p,BUCKET.getDefaultStack()));
                    else stack.decrementUnlessCreative(1,p);
                    w.playSound(null,pos,drink?net.minecraft.sound.SoundEvents.ITEM_BUCKET_EMPTY:net.minecraft.sound.SoundEvents.BLOCK_GRASS_PLACE,
                        net.minecraft.sound.SoundCategory.BLOCKS,.72f,1.04f+n*.07f);
                    n=drink?3:n+1;
                }
                p.sendMessage(Text.literal(n+"/3 • "+(drink?"Balde de água":"Trigo, cenoura ou sementes")),true);
            }
            return ActionResult.SUCCESS;
        });
    }
    static int bonus(BlockState base){return base.isOf(Farmstead.incubator)?(Farmstead.hot(base)?20:1):base.isOf(straw)?4:base.isOf(moss)?6:0;}

    static boolean amenities(ServerWorld w,MobEntity m,NbtCompound d,long now,boolean calm){
        boolean resting=false;
        var origin=m.getBlockPos();
        var cursor=new BlockPos.Mutable();
        for(int x=-2;x<=2;x++)for(int z=-2;z<=2;z++)for(int y=-1;y<=1;y++){
            cursor.set(origin.getX()+x,origin.getY()+y,origin.getZ()+z);
            if(!w.isChunkLoaded(cursor))continue;
            var s=w.getBlockState(cursor);
            if(!(s.getBlock() instanceof Furniture)&&!(s.getBlock() instanceof Farmstead.Supply))continue;
            Vec3d target=Vec3d.ofCenter(cursor);
            var ray=w.raycast(new RaycastContext(m.getEyePos(),target,RaycastContext.ShapeType.COLLIDER,RaycastContext.FluidHandling.NONE,m));
            if(ray.getType()!=net.minecraft.util.hit.HitResult.Type.MISS&&!ray.getBlockPos().equals(cursor))continue;
            if(s.getBlock() instanceof Farmstead.Supply){if(calm)Farmstead.eat(w,m,cursor,s,now);continue;}
            if(s.isOf(bed)){resting=true;continue;}
            String k=s.isOf(food)?"meal":"drink";
            if(!calm||now<d.getLong(k)||s.get(PORTIONS)==0)continue;
            if(w.setBlockState(cursor.toImmutable(),s.with(PORTIONS,s.get(PORTIONS)-1))){
                d.putLong(k,now+6000);Farmstead.feed(m,s.isOf(food)?0:1);
                m.getLookControl().lookAt(target.x,target.y,target.z);
                m.heal(1);
                m.playSound(s.isOf(food)?net.minecraft.sound.SoundEvents.ENTITY_GENERIC_EAT:net.minecraft.sound.SoundEvents.ENTITY_GENERIC_DRINK,.35f,1);
            }
        }
        int comfort=(resting?30:0)+(d.getLong("meal")>now?25:0)+(d.getLong("drink")>now?25:0)
            +(!w.hasRain(origin)?10:0)+(d.getLong("company")>now?10:0);
        d.putInt("comfort",comfort);
        return resting;
    }
    static boolean parent(Lineages.Cross l,String id){return id.equals(l.a())||id.equals(l.b());}
    static Item wool(Genome g){
        return switch(g.pigment()){
            case MELANIC -> BLACK_WOOL;
            case SLATE -> GRAY_WOOL;
            case SAGE -> GREEN_WOOL;
            case GOLD -> YELLOW_WOOL;
            case FROST -> LIGHT_BLUE_WOOL;
            case RUSSET -> RED_WOOL;
            case NORMAL -> g.hue() < -8 ? LIGHT_GRAY_WOOL : g.hue()>8 ? BROWN_WOOL : WHITE_WOOL;
            default -> WHITE_WOOL;
        };
    }
    static ActionResult harvest(PlayerEntity player,MobEntity m,Hand hand,ItemStack tool){
        if(!tool.isOf(SHEARS)&&!tool.isOf(BUCKET)&&!tool.isOf(GLASS_BOTTLE))return ActionResult.PASS;
        var id=Powers.form(m);
        if(id==null)return ActionResult.PASS;
        var line=Lineages.byId(id);
        if(line==null)return ActionResult.PASS;
        boolean shear=tool.isOf(SHEARS),milk=tool.isOf(BUCKET);
        if(shear?!parent(line,"sheep"):milk?!parent(line,"cow")&&!parent(line,"mooshroom"):!parent(line,"bee"))return ActionResult.PASS;
        if(!(m.getWorld() instanceof ServerWorld w))return ActionResult.SUCCESS;
        var r=m.getAttached(RECORD);
        if(r==null||!r.ownerId().equals(player.getUuid())||!Bonds.consistent(w,m,r)||!CompanionOrders.available(m)
            ||Family.young(m)||Family.hold(m)||CompanionOrders.courtship(m)>0){
            player.sendMessage(Text.literal("A coleta exige um adulto seu, livre e disponível."),true);
            return ActionResult.FAIL;
        }
        var d=CompanionLife.memory(m);
        var key=shear?"wool":milk?"milk":"honey";
        long now=w.getTime(),left=d.getLong(key)-now;
        if(left>0){
            player.sendMessage(Text.literal("Nova coleta em "+((left+19)/20)+" s."),true);
            return ActionResult.FAIL;
        }
        if(shear){
            var g=Genome.of(m);
            int count=1+(g.value(Genome.SIZE)>=128?1:0)+(left<=-6000||d.getInt("comfort")>=70?1:0);
            player.getInventory().offerOrDrop(new ItemStack(wool(g),count));
            tool.damage(1,player,hand==Hand.MAIN_HAND?EquipmentSlot.MAINHAND:EquipmentSlot.OFFHAND);
            m.playSound(net.minecraft.sound.SoundEvents.ENTITY_SHEEP_SHEAR,1,1);
        }else{
            player.setStackInHand(hand,ItemUsage.exchangeStack(tool,player,(milk?MILK_BUCKET:HONEY_BOTTLE).getDefaultStack()));
            m.playSound(milk?net.minecraft.sound.SoundEvents.ENTITY_COW_MILK:net.minecraft.sound.SoundEvents.ITEM_BOTTLE_FILL,1,1);
        }
        CompanionLife.award((net.minecraft.server.network.ServerPlayerEntity)player,"harvest");
        d.putLong(key,now+(shear?12000:milk?3000:6000));
        return ActionResult.SUCCESS;
    }
}
