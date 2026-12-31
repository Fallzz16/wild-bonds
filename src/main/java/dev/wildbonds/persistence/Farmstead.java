package dev.wildbonds.persistence;

import net.fabricmc.fabric.api.attachment.v1.*;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.block.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.math.*;
import static dev.wildbonds.persistence.CompanionLife.*;
import static dev.wildbonds.persistence.AnimalCare.PORTIONS;

public final class Farmstead {
    static Block incubator,minerals,rack;
    static final AttachmentType<Boolean> SATCHEL=AttachmentRegistry.<Boolean>builder()
        .syncWith(PacketCodecs.BOOL,AttachmentSyncPredicate.all()).buildAndRegister(Identifier.of("wildbonds","satchel"));
    public static boolean satchel(MobEntity m){return m.getAttachedOrElse(SATCHEL,false);}
    static void satchel(MobEntity m,boolean value){
        if(value&&!satchel(m))m.setAttached(SATCHEL,true);
        if(!value&&satchel(m))m.removeAttached(SATCHEL);
    }
    static net.minecraft.item.Item crown;
    static ActionResult ascend(net.minecraft.entity.player.PlayerEntity p,MobEntity m,net.minecraft.item.ItemStack stack){
        if(!stack.isOf(crown)||Mutation.of(m)!=Mutation.BOIADEIRO)return ActionResult.PASS;
        if(!(p instanceof ServerPlayerEntity owner))return ActionResult.SUCCESS;
        if(!FarmWork.valid(owner,m)||!calm(m)||FarmWork.busy(m)||MountCargo.level(m)<3||!m.getWorld().isDay()
            ||!m.getWorld().isSkyVisible(m.getBlockPos())||!m.getWorld().isSpaceEmpty(m,m.getBoundingBox().expand(.6,0,.6).stretch(0,1.5,0))){
            FarmWork.say(owner,"Boiadeiro adulto livre • afinidade III • dia a céu aberto e espaço ao redor.");return ActionResult.FAIL;
        }
        var oldName=m.getCustomName();
        Mutation.SOLARCA.mark(m);
        if(oldName!=null&&!oldName.equals(Text.translatable("entity.wildbonds.boiadeiro")))m.setCustomName(oldName);
        stack.decrementUnlessCreative(1,p);
        Powers.ring(owner,m.getPos(),2,net.minecraft.particle.ParticleTypes.END_ROD);
        m.playSound(net.minecraft.sound.SoundEvents.BLOCK_BEACON_ACTIVATE,1,.8f);
        CompanionLife.award(owner,"solarca");
        return ActionResult.SUCCESS;
    }
    private static final AttachmentType<Long> GESTURE=AttachmentRegistry.<Long>builder()
        .syncWith(PacketCodecs.VAR_LONG,AttachmentSyncPredicate.all()).buildAndRegister(Identifier.of("wildbonds","greeting"));
    static final class Supply extends Block {
        Supply(Block base){super(Settings.copy(base).nonOpaque());setDefaultState(getDefaultState().with(PORTIONS,0));}
        @Override protected void appendProperties(StateManager.Builder<Block,BlockState> b){b.add(PORTIONS);}
    }
    static void register(){
        crown=net.minecraft.registry.Registry.register(net.minecraft.registry.Registries.ITEM,Identifier.of("wildbonds","sun_crown"),new net.minecraft.item.Item(new net.minecraft.item.Item.Settings().maxCount(1)));
        incubator=AnimalCare.add("incubator",new Supply(Blocks.COPPER_BLOCK));
        minerals=AnimalCare.add("mineral_lick",new Supply(Blocks.CALCITE));
        rack=AnimalCare.add("hay_rack",new Supply(Blocks.OAK_PLANKS));
        UseBlockCallback.EVENT.register((p,w,h,hit)->{
            var pos=hit.getBlockPos();
            var state=w.getBlockState(pos);
            if(!(state.getBlock() instanceof Supply)||p.isSneaking()||p.isSpectator())return ActionResult.PASS;
            var food=state.isOf(incubator)?Items.BLAZE_POWDER:state.isOf(rack)?Items.HAY_BLOCK:Items.BONE_MEAL;
            var stack=p.getStackInHand(h);
            if(!stack.isOf(food)&&!stack.isEmpty())return ActionResult.PASS;
            if(!w.isClient&&w.canPlayerModifyAt(p,pos)){
                int n=state.get(PORTIONS);
                if(stack.isOf(food)&&n<3&&w.setBlockState(pos,state.with(PORTIONS,++n))){
                    stack.decrementUnlessCreative(1,p);
                    var sound=state.isOf(incubator)?net.minecraft.sound.SoundEvents.ITEM_FIRECHARGE_USE:
                        state.isOf(rack)?net.minecraft.sound.SoundEvents.BLOCK_GRASS_PLACE:net.minecraft.sound.SoundEvents.BLOCK_CALCITE_PLACE;
                    w.playSound(null,pos,sound,net.minecraft.sound.SoundCategory.BLOCKS,.65f,.85f+.08f*n);
                }
                p.sendMessage(Text.literal(n+"/3 • ").append(food.getName()),true);
            }
            return ActionResult.SUCCESS;
        });
    }
    static boolean hot(BlockState s){return s.isOf(incubator)&&s.get(PORTIONS)>0;}
    static void feed(MobEntity m,int i){
        var d=memory(m);long now=m.getWorld().getTime();
        d.putLong("nut"+i,now+12000);
        gesture(m,1);
    }
    static int nutrients(NbtCompound d,long now){
        int n=0;for(int i=0;i<4;i++)if(d.getLong("nut"+i)>now)n++;
        return n;
    }
    static void eat(ServerWorld w,MobEntity m,BlockPos pos,BlockState s,long now){
        if(s.isOf(incubator)||s.get(PORTIONS)==0)return;
        int index=s.isOf(rack)?0:3;
        var d=memory(m);
        if(d.getLong("nut"+index)>now||!w.setBlockState(pos.toImmutable(),s.with(PORTIONS,s.get(PORTIONS)-1)))return;
        m.playSound(net.minecraft.sound.SoundEvents.ENTITY_GENERIC_EAT,.42f,.88f);
        feed(m,index);
    }
    static void gesture(MobEntity m,int type){
        m.setAttached(GESTURE,m.getWorld().getTime()*4+type);
    }
    public static long gesture(MobEntity m){return m.getAttachedOrElse(GESTURE,-1L);}
    static void tend(ServerWorld w,MobEntity m,NbtCompound d,long now){
        int n=nutrients(d,now);
        if(n>=3&&now>=d.getLong("nourish")&&calm(m)){
            m.heal(n==4?2:1);d.putLong("nourish",now+600);
            if(n==4)CompanionLife.award(w.getServer().getPlayerManager().getPlayer(m.getAttachedOrThrow(AttachmentStorage.RECORD).ownerId()),"diet");
        }
    }
    static boolean herd(ServerWorld w,MobEntity m,Mood s,long now){
        if(s.leader<0||s.approach>now||s.ask>now||s.playAfter>now||!(w.getEntityById(s.leader) instanceof MobEntity lead)
            ||!SocialLife.ally(m,lead)||!m.canSee(lead)||m.squaredDistanceTo(lead)<25||m.squaredDistanceTo(lead)>196)return false;
        double angle=m.getId()*2.4;
        return walk(m,s,lead.getPos().add(2*Math.cos(angle),0,2*Math.sin(angle)),now,1.7);
    }
    // Reuse a spatial query within one tick, without keeping chunks or animals alive across ticks.
    private record Neighbors(long tick,int x,int z,int y,java.util.List<MobEntity> list){}
    private static final java.util.Map<ServerWorld,Neighbors> CACHE=new java.util.WeakHashMap<>();
    static java.util.List<MobEntity> group(ServerWorld w,MobEntity m){
        var q=m.getBlockPos();
        var cache=CACHE.get(w);int x=q.getX()>>3,z=q.getZ()>>3,y=q.getY()>>3;
        if(cache!=null&&cache.tick==w.getTime()&&cache.x==x&&cache.z==z&&cache.y==y)return cache.list;
        var area=new Box(x*8-10,y*8-8,z*8-10,x*8+18,y*8+16,z*8+18);
        var list=w.getEntitiesByClass(MobEntity.class,area,b->b.hasAttached(AttachmentStorage.RECORD));
        CACHE.put(w,new Neighbors(w.getTime(),x,z,y,list));
        return list;
    }
    static void clear(ServerWorld w){CACHE.remove(w);}
}
