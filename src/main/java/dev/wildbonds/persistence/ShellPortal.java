package dev.wildbonds.persistence;

import java.util.UUID;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.*;
import net.minecraft.block.entity.*;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.*;
import net.minecraft.util.*;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.*;

/** A única chave fica no bloco enquanto o portal estiver colocado. */
final class ShellPortal extends Block implements BlockEntityProvider {
    static final ShellPortal BLOCK=new ShellPortal();
    private static final Identifier ID=Identifier.of("wildbonds","portal_nautilarca");
    private static final VoxelShape OUTLINE=createCuboidShape(0,0,0,16,6,16);
    private static BlockEntityType<Holder> type;

    private ShellPortal() {
        super(Settings.create().strength(.65f,3600000f).noCollision().nonOpaque().luminance(s->12)
            .sounds(BlockSoundGroup.AMETHYST_BLOCK).pistonBehavior(PistonBehavior.BLOCK).dropsNothing());
    }

    static void register() {
        Registry.register(Registries.BLOCK,ID,BLOCK);
        type=Registry.register(Registries.BLOCK_ENTITY_TYPE,ID,FabricBlockEntityTypeBuilder.create(Holder::new,BLOCK).build());
    }

    static final class Holder extends BlockEntity {
        private ItemStack key=ItemStack.EMPTY;
        private UUID owner;
        Holder(BlockPos pos,BlockState state) { super(ShellPortal.type,pos,state); }
        @Override protected void writeNbt(NbtCompound n,RegistryWrapper.WrapperLookup lookup) {
            super.writeNbt(n,lookup);
            if(!key.isEmpty()) n.put("key",key.encode(lookup));
            if(owner!=null) n.putUuid("owner",owner);
        }
        @Override protected void readNbt(NbtCompound n,RegistryWrapper.WrapperLookup lookup) {
            super.readNbt(n,lookup);
            key=ItemStack.fromNbtOrEmpty(lookup,n.getCompound("key"));
            owner=n.containsUuid("owner")?n.getUuid("owner"):null;
        }
    }
    @Override public BlockEntity createBlockEntity(BlockPos pos,BlockState state) { return new Holder(pos,state); }

    static UUID bond(ItemStack stack) {
        if(!stack.isOf(ShellRooms.SHELL)) return null;
        var component=stack.get(DataComponentTypes.CUSTOM_DATA);
        if(component==null) return null;
        var tag=component.copyNbt();
        return tag.containsUuid("bond")?tag.getUuid("bond"):null;
    }

    static ActionResult place(ItemUsageContext ctx) {
        var world=ctx.getWorld();
        var user=ctx.getPlayer();
        var base=ctx.getBlockPos();
        var pos=base.up();
        if(user==null || user.isSpectator() || user.hasVehicle() || user.hasPassengers()
                || world.getRegistryKey()==ShellRooms.WORLD || ctx.getSide()!=Direction.UP
                || !world.isInBuildLimit(pos.up()) || !world.getWorldBorder().contains(pos)
                || !world.getBlockState(base).isSideSolidFullSquare(world,base,Direction.UP)
                || !world.isAir(pos) || !world.isAir(pos.up())
                || !world.canPlayerModifyAt(user,pos) || !user.canPlaceOn(pos,Direction.UP,ctx.getStack()))
            return ActionResult.FAIL;
        if(world.isClient) return ActionResult.SUCCESS;
        var p=(ServerPlayerEntity)user;
        UUID id=ShellRooms.bindCreative(p,ctx.getStack());
        if(!ShellRooms.ownsKey(p,id)) return ActionResult.FAIL;
        if(!world.setBlockState(pos,BLOCK.getDefaultState())) return ActionResult.FAIL;
        if(!(world.getBlockEntity(pos) instanceof Holder holder)) {
            if(world.getBlockState(pos).isOf(BLOCK)) world.removeBlock(pos,false);
            return ActionResult.FAIL;
        }
        holder.owner=p.getUuid();
        holder.key=ctx.getStack().copyWithCount(1);
        holder.markDirty();
        if(p.getBlockPos().equals(pos)) p.setAttached(STANDING,true);
        if(!p.isCreative()) ctx.getStack().decrement(1);
        world.playSound(null,pos,SoundEvents.BLOCK_AMETHYST_BLOCK_PLACE,SoundCategory.BLOCKS,1,.85f);
        p.sendMessage(net.minecraft.text.Text.literal("Pise na concha para entrar. Quebre com a mão para recolher."),true);
        return ActionResult.CONSUME;
    }

    private static final net.fabricmc.fabric.api.attachment.v1.AttachmentType<Boolean> STANDING=
        net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry.create(Identifier.of("wildbonds","sobre_concha"));

    static boolean matches(ServerWorld w,ServerPlayerEntity p,BlockPos pos,UUID id) {
        return w.getBlockEntity(pos) instanceof Holder h && p.getUuid().equals(h.owner) && id.equals(bond(h.key));
    }

    static void tick(ServerPlayerEntity p) {
        if(p.hasAttached(STANDING)) {
            if(!p.getWorld().getBlockState(p.getBlockPos()).isOf(BLOCK)) p.removeAttached(STANDING);
            return;
        }
        if(!p.isAlive() || p.isSpectator() || p.isSneaking() || p.hasVehicle() || p.hasPassengers()
                || p.getWorld().getRegistryKey()==ShellRooms.WORLD || !p.isOnGround()) return;
        var w=p.getServerWorld();
        var pos=p.getBlockPos();
        if(!w.getBlockState(pos).isOf(BLOCK) || !(w.getBlockEntity(pos) instanceof Holder h)
                || !p.getUuid().equals(h.owner)) return;
        p.setAttached(STANDING,true);
        UUID id=bond(h.key);
        if(ShellRooms.ownsKey(p,id)) ShellRooms.begin(p,null,id,null,pos,Vec3d.ofBottomCenter(pos).add(0,.24,0));
    }

    @Override protected VoxelShape getOutlineShape(BlockState s,BlockView w,BlockPos pos,ShapeContext ctx) {
        return OUTLINE;
    }

    @Override protected float calcBlockBreakingDelta(BlockState s,PlayerEntity p,BlockView w,BlockPos pos) {
        if(w instanceof ServerWorld && w.getBlockEntity(pos) instanceof Holder h && h.owner!=null && !h.owner.equals(p.getUuid())) return 0;
        return super.calcBlockBreakingDelta(s,p,w,pos);
    }

    @Override protected void onStateReplaced(BlockState state,World world,BlockPos pos,BlockState next,boolean moved) {
        if(!next.isOf(this) && world instanceof ServerWorld w && w.getBlockEntity(pos) instanceof Holder h
                && h.key.isOf(ShellRooms.SHELL)) {
            var item=new ItemEntity(w,pos.getX()+.5,pos.getY()+.4,pos.getZ()+.5,h.key);
            h.key=ItemStack.EMPTY;
            item.setOwner(h.owner);
            item.setNeverDespawn();
            item.setGlowing(true);
            w.spawnEntity(item);
        }
        super.onStateReplaced(state,world,pos,next,moved);
    }

    @Override public void randomDisplayTick(BlockState state,World world,BlockPos pos,Random r) {
        if(!r.nextBoolean()) return;
        double a=r.nextDouble()*Math.PI*2;
        world.addParticle(ParticleTypes.END_ROD,pos.getX()+.5+.42*Math.cos(a),pos.getY()+.55,
            pos.getZ()+.5+.42*Math.sin(a),-.012*Math.sin(a),.03+r.nextDouble()*.04,.012*Math.cos(a));
    }
}
