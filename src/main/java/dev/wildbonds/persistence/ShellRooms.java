package dev.wildbonds.persistence;

import java.util.*;
import dev.wildbonds.network.ShellScene;
import dev.wildbonds.network.ShellScene.Phase;
import net.minecraft.sound.SoundEvents;
import net.minecraft.sound.SoundCategory;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.block.Block;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.block.Blocks;
import net.minecraft.entity.effect.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.nbt.*;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.*;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import net.minecraft.world.PersistentState;
import net.minecraft.world.World;

/** O endereço segue o vínculo, nunca o nome da entidade. Os blocos ficam no save normal da dimensão. */
public final class ShellRooms extends PersistentState {
    public static final RegistryKey<World> WORLD = RegistryKey.of(RegistryKeys.WORLD,Identifier.of("wildbonds","conchas"));
    private static final Type<ShellRooms> TYPE=new Type<>(ShellRooms::new,ShellRooms::load,null);
    private static final AttachmentType<NbtCompound> RETURN=AttachmentRegistry.createPersistent(
        Identifier.of("wildbonds","concha_retorno"),NbtCompound.CODEC);
    private record Pull(UUID mount,UUID bond,Hand hand,BlockPos portal,ServerWorld world,Vec3d origin,long finish) {}
    private static final AttachmentType<Pull> PULL=AttachmentRegistry.create(Identifier.of("wildbonds","concha_entrada"));
    private final Map<UUID,Integer> rooms=new HashMap<>();
    private static final int STRIDE=1024;

    private static ShellRooms load(NbtCompound data,RegistryWrapper.WrapperLookup lookup) {
        var state=new ShellRooms();
        var entries=data.getList("rooms",NbtElement.COMPOUND_TYPE);
        for(int i=0;i<entries.size();i++) {
            var entry=entries.getCompound(i);
            if(state.rooms.put(entry.getUuid("bond"),i)!=null)
                throw new IllegalStateException("Vínculo repetido no mapa das conchas");
        }
        return state;
    }
    @Override public NbtCompound writeNbt(NbtCompound data,RegistryWrapper.WrapperLookup lookup) {
        var list=new NbtList();
        rooms.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(entry->{
            var tag=new NbtCompound();
            tag.putUuid("bond",entry.getKey());
            list.add(tag);
        });
        data.put("rooms",list);
        return data;
    }
    private static BlockPos center(int i) {
        return new BlockPos(8+i%1024*STRIDE,80,8+i/1024*STRIDE);
    }

    static boolean request(ServerPlayerEntity p,MobEntity m) {
        if(p.hasAttached(PULL) || p.hasPassengers() || p.getWorld().getRegistryKey()==WORLD) return false;
        return begin(p,m.getUuid(),null,null,null,p.getPos());
    }

    static boolean begin(ServerPlayerEntity p,UUID mount,UUID bond,Hand hand,BlockPos portal,Vec3d point) {
        if(p.hasAttached(PULL) || !p.isAlive() || p.isSpectator() || p.getWorld().getRegistryKey()==WORLD) return false;
        var w=p.getServerWorld();
        p.setAttached(PULL,new Pull(mount,bond,hand,portal,w,point,w.getTime()+ShellScene.TICKS));
        ShellScene.send(p,Phase.PULL,point);
        w.playSound(null,p.getBlockPos(),SoundEvents.BLOCK_BUBBLE_COLUMN_WHIRLPOOL_INSIDE,SoundCategory.PLAYERS,.48f,1.4f);
        return true;
    }

    private static void pull(ServerPlayerEntity p,Pull pull) {
        MobEntity m=p.getVehicle() instanceof MobEntity mob?mob:null;
        boolean valid=p.isAlive() && !p.isSpectator() && p.getWorld()==pull.world && !p.hasPassengers();
        if(pull.mount!=null) valid&=m!=null && pull.mount.equals(m.getUuid()) && MountSkills.pilot(p,m)
            && m.isTouchingWater() && MarineEpic.of(m)==MarineEpic.NAUTILARCA;
        else valid&=!p.hasVehicle() && p.squaredDistanceTo(pull.origin)<6.25
            && ownsKey(p,pull.bond)
            && (pull.portal!=null ? ShellPortal.matches(p.getServerWorld(),p,pull.portal,pull.bond)
                                    : pull.bond.equals(ShellPortal.bond(p.getStackInHand(pull.hand))));
        long left=pull.finish-p.getWorld().getTime();
        if(valid && left>0 && left<=ShellScene.TICKS) {
            var at=m==null?pull.origin:m.getPos().add(0,m.getHeight()*.8,0);
            double u=left/(double)ShellScene.TICKS;
            for(int i=0;i<3;i++) {
                double a=i*Math.PI*2/3-u*11;
                double r=(m==null?.85:2)*u+.09;
                p.getServerWorld().spawnParticles(ParticleTypes.NAUTILUS,at.x+r*Math.cos(a),at.y+.16+u,at.z+r*Math.sin(a),1,.02,.03,.02,0);
            }
            return;
        }
        p.removeAttached(PULL);
        if(valid) {
            if(m!=null) { Powers.stop(m); enter(p,m); }
            else visit(p,pull.bond,null);
        }
        if(p.getWorld().getRegistryKey()!=WORLD) ShellScene.send(p,Phase.CANCEL,p.getPos());
    }

    // Uma sala de criação por jogador, isolada das salas dos vínculos de sobrevivência.
    private static UUID workshop(ServerPlayerEntity p){
        return UUID.nameUUIDFromBytes(("wildbonds:workshop/"+p.getUuid()).getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }
    static boolean ownsKey(ServerPlayerEntity p,UUID id){
        return id!=null && (id.equals(workshop(p)) || WorldBondIndex.of(p.getServerWorld()).deceasedOwnedBy(id,p.getUuid()));
    }
    static UUID bindCreative(ServerPlayerEntity p,ItemStack stack){
        var id=ShellPortal.bond(stack);
        if(id==null && p.isCreative() && stack.isOf(SHELL)){
            id=workshop(p);
            var tag=new NbtCompound();tag.putUuid("bond",id);
            stack.set(DataComponentTypes.CUSTOM_DATA,NbtComponent.of(tag));
        }
        return id;
    }
    static final Item SHELL=new Item(new Item.Settings().maxCount(1).fireproof().rarity(net.minecraft.util.Rarity.EPIC)) {
        @Override public net.minecraft.util.ActionResult useOnBlock(net.minecraft.item.ItemUsageContext ctx) {
            return ShellPortal.place(ctx);
        }
        @Override public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
            var stack=user.getStackInHand(hand);
            if(user.isSpectator() || user.hasVehicle() || user.hasPassengers()) return TypedActionResult.fail(stack);
            if(user instanceof ServerPlayerEntity p) {
                if(world.getRegistryKey()==WORLD) {
                    leave(p);
                } else {
                    var id=bindCreative(p,stack);
                    if(!ownsKey(p,id)) {
                        tell(p,"Somente o dono do Nautilarca pode abrir esta concha.");
                        return TypedActionResult.fail(stack);
                    }
                    begin(p,null,id,hand,null,p.getPos());
                }
            }
            return TypedActionResult.success(stack,world.isClient);
        }
    };

    static void drop(MobEntity m,BondRecord record) {
        var stack=new ItemStack(SHELL);
        var tag=new NbtCompound();
        tag.putUuid("bond",record.creatureId());
        stack.set(DataComponentTypes.CUSTOM_DATA,NbtComponent.of(tag));
        stack.set(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE,true);
        if(m.hasCustomName()) stack.set(DataComponentTypes.CUSTOM_NAME,Text.literal("Concha de ").append(m.getName()));
        var item=m.dropStack(stack);
        if(item!=null) {
            item.setOwner(record.ownerId());
            item.setNeverDespawn();
            item.setGlowing(true);
            var owner=m.getServer().getPlayerManager().getPlayer(record.ownerId());
            if(owner!=null) tell(owner,"O Nautilarca deixou sua concha em "+m.getBlockPos().toShortString()
                +". Recolha e use com o botão direito para recuperar sua construção.");
        }
    }

    static void register() {
        ShellPortal.register();
        Registry.register(Registries.ITEM,Identifier.of("wildbonds","concha_nautilarca"),SHELL);
        CommandRegistrationCallback.EVENT.register((d,registry,env)->d.register(
            CommandManager.literal("sairconcha").executes(ctx->leave(ctx.getSource().getPlayerOrThrow())?1:0)));
        ServerTickEvents.END_SERVER_TICK.register(server->{
            // Transferir depois da iteração dos jogadores do mundo de origem.
            for(var p:server.getPlayerManager().getPlayerList()) {
                var pull=p.getAttached(PULL);
                if(pull!=null) pull(p,pull);
                else ShellPortal.tick(p);
            }
            var inside=server.getWorld(WORLD);
            if(inside==null) return;
            for(var p:List.copyOf(inside.getPlayers())) {
                var ticket=p.getAttached(RETURN);
                if(!p.isAlive()) continue;
                if(ticket==null) {
                    if(!p.isSpectator()) leave(p);
                    continue;
                }
                BlockPos c=center(ticket.getInt("room"));
                if(Math.abs(p.getX()-c.getX())>11 || Math.abs(p.getZ()-c.getZ())>15
                        || p.getY()<c.getY()-9 || p.getY()>c.getY()+12) leave(p);
            }
        });
    }

    private static void tell(ServerPlayerEntity p,String msg) {
        p.sendMessage(Text.literal(msg),false);
    }

    static void enter(ServerPlayerEntity p,MobEntity m) {
        if(!MountSkills.pilot(p,m) || MarineEpic.of(m)!=MarineEpic.NAUTILARCA || p.hasPassengers()
                || !m.isTouchingWater() || p.getWorld().getRegistryKey()==WORLD) return;
        visit(p,m.getAttachedOrThrow(AttachmentStorage.RECORD).creatureId(),m);
    }

    // A chave da sala é o vínculo original. O item nunca guarda blocos ou coordenadas de destino.
    static void visit(ServerPlayerEntity p,UUID bond,MobEntity m) {
        ServerWorld sea=p.getServerWorld(), inside=sea.getServer().getWorld(WORLD);
        if(inside==null) {
            tell(p,"A dimensão das conchas não está disponível. Confira a instalação do servidor.");
            return;
        }
        var index=inside.getPersistentStateManager().getOrCreate(TYPE,"wildbonds_conchas");
        if(m==null && !bond.equals(workshop(p)) && !index.rooms.containsKey(bond)) {
            tell(p,"Este Nautilarca não tem uma sala salva para recuperar.");
            return;
        }
        int slot=index.rooms.getOrDefault(bond,index.rooms.size());
        var c=center(slot);
        if(!inside.getWorldBorder().contains(c.add(9,0,13)) || !inside.getWorldBorder().contains(c.add(-9,0,-13))) {
            tell(p,"A sala está além da borda do mundo.");
            return;
        }
        if(!index.rooms.containsKey(bond)) {
            // Nunca regenerar sobre uma construção, mesmo se o índice tiver sido restaurado de outro backup.
            for(var pos:BlockPos.iterate(c.add(-8,-7,-12),c.add(8,10,12))) {
                if(!inside.isAir(pos)) {
                    tell(p,"O endereço já contém blocos. A construção foi preservada.");
                    return;
                }
            }
            build(inside,c);
            index.rooms.put(bond,slot);
            index.markDirty();
        }
        var spawn=landing(inside,c.add(3,-3,-3),5,false,c);
        if(spawn==null) spawn=landing(inside,c,10,false,c);
        if(spawn==null) {
            tell(p,"Falta um espaço livre de dois blocos de altura dentro da concha.");
            return;
        }
        var ticket=new NbtCompound();
        ticket.putString("sea",sea.getRegistryKey().getValue().toString());
        ticket.putLong("pos",(m==null?p:m).getBlockPos().asLong());
        ticket.putLong("entered",sea.getTime());
        if(m!=null) {
            WorldBondIndex.of(sea).update(m,m.getAttachedOrThrow(AttachmentStorage.RECORD),false);
            ticket.putUuid("mount",m.getUuid());
        }
        ticket.putUuid("bond",bond);
        ticket.putInt("room",slot);
        ticket.putFloat("yaw",p.getYaw());
        p.setAttached(RETURN,ticket);
        Powers.ring(p,(m==null?p:m).getPos(),2,ParticleTypes.NAUTILUS);
        if(m!=null) {
            p.stopRiding();
            m.setVelocity(Vec3d.ZERO);
            m.getNavigation().stop();
        }
        travel(p,inside,spawn,72);
        if(p.getWorld()==inside) ShellScene.send(p,Phase.LAND,p.getPos());
        if(m==null) tell(p,"Concha do Nautilarca • Recupere seus blocos e itens. Use X ou /sairconcha para voltar.");
        else tell(p,"Dentro do Nautilarca • Construa e guarde seus itens aqui. Use X ou /sairconcha para voltar.");
    }

    static boolean leave(ServerPlayerEntity p) {
        if(!p.isAlive() || p.getWorld().getRegistryKey()!=WORLD) return false;
        var ticket=p.getAttached(RETURN);
        var server=p.getServerWorld().getServer();
        ServerWorld sea=null;
        BlockPos spawn=null;
        float yaw=0;
        Vec3d nozzle=null;
        if(ticket!=null) {
            var id=Identifier.tryParse(ticket.getString("sea"));
            if(id!=null) sea=server.getWorld(RegistryKey.of(RegistryKeys.WORLD,id));
            if(sea!=null && sea!=p.getWorld()) {
                var pos=BlockPos.fromLong(ticket.getLong("pos"));
                yaw=ticket.getFloat("yaw");
                if(!ticket.containsUuid("mount")) {
                    spawn=landing(sea,pos,6,true);
                    if(spawn!=null && sea.getBlockState(pos).isOf(ShellPortal.BLOCK)
                            && ShellPortal.matches(sea,p,pos,ticket.getUuid("bond"))) {
                        nozzle=Vec3d.ofBottomCenter(pos).add(0,.28,0);
                        // Só ampliar a distância se o segundo bloco também tiver piso e espaço livres.
                        var step=spawn.subtract(pos);
                        if(step.getY()==0 && step.getManhattanDistance(BlockPos.ORIGIN)==1) {
                            var farther=landing(sea,spawn.add(step),0,false);
                            if(farther!=null) spawn=farther;
                        }
                    }
                } else if(sea.getWorldBorder().contains(pos)) {
                    var current=WorldBondIndex.of(sea).owned(p.getUuid()).stream()
                        .filter(e->e.record().creatureId().equals(ticket.getUuid("bond")) && e.dimension().equals(id.toString()))
                        .findFirst();
                    if(current.isPresent() && current.get().seen()>ticket.getLong("entered")) {
                        var last=BlockPos.fromLong(current.get().position());
                        if(sea.getWorldBorder().contains(last)) pos=last;
                    }
                    sea.getChunk(pos);
                    if(sea.getEntity(ticket.getUuid("mount")) instanceof MobEntity m && MountSkills.owns(p,m)
                            && m.getAttachedOrThrow(AttachmentStorage.RECORD).creatureId().equals(ticket.getUuid("bond")))
                    {
                        pos=m.getBlockPos();
                        nozzle=m.getPos().add(0,m.getHeight()*.86,0);
                    }
                    spawn=landing(sea,pos.up(),6,true);
                }
            }
        }
        if(spawn==null) {
            nozzle=null;
            sea=server.getOverworld();
            spawn=landing(sea,sea.getSpawnPos(),12,true);
            if(spawn==null) {
                tell(p,"O retorno está bloqueado. Peça ajuda ao administrador para liberar a saída.");
                return false;
            }
            tell(p,"O local de entrada ficou indisponível. Retornando ao ponto inicial do mundo.");
        }
        ShellScene.send(p,Phase.CUT,p.getPos());
        travel(p,sea,spawn,yaw);
        if(p.getWorld()!=sea) {
            ShellScene.send(p,Phase.CANCEL,p.getPos());
            return false;
        }
        if(nozzle==null || nozzle.squaredDistanceTo(p.getPos())>9) nozzle=p.getPos().add(0,.13,0);
        ShellScene.send(p,Phase.SPIT,nozzle);
        p.removeAttached(RETURN);
        p.addStatusEffect(new StatusEffectInstance(StatusEffects.WATER_BREATHING,300,0,false,false,true));
        p.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE,100,0,false,false,true));
        return true;
    }

    private static void travel(ServerPlayerEntity p,ServerWorld world,BlockPos pos,float yaw) {
        p.closeHandledScreen();
        p.stopRiding();
        p.teleport(world,pos.getX()+.5,pos.getY(),pos.getZ()+.5,yaw,world.getRegistryKey()==WORLD ? -9 : 0);
        p.fallDistance=0;
        p.setVelocity(Vec3d.ZERO);
        p.velocityModified=true;
    }

    private static BlockPos landing(ServerWorld world, BlockPos start,int radius,boolean water) {
        return landing(world,start,radius,water,null);
    }

    private static BlockPos landing(ServerWorld world,BlockPos start,int radius,boolean water,BlockPos room) {
        for(var pos:BlockPos.iterateOutwards(start,radius,radius,radius)) {
            if(room!=null) {
                int x=pos.getX()-room.getX(), y=pos.getY()-room.getY(), z=pos.getZ()-room.getZ();
                if(Math.pow(x/7.7,6)+Math.pow(z/11.2,2)+Math.pow(Math.max(Math.abs(y-1),Math.abs(y))/7.7,2)>.71) continue;
            }
            if(!world.isInBuildLimit(pos) || !world.isInBuildLimit(pos.up()) || !world.getWorldBorder().contains(pos)) continue;
            var floor=world.getBlockState(pos.down());
            if(floor.isOf(Blocks.MAGMA_BLOCK) || floor.isOf(Blocks.CAMPFIRE) || floor.isOf(Blocks.CACTUS)
                    || floor.isOf(Blocks.SOUL_CAMPFIRE) || floor.isOf(Blocks.POWDER_SNOW)) continue;
            boolean wet=water && world.getBlockState(pos).isOf(Blocks.WATER);
            if(!wet && (!world.isAir(pos) || !floor.isSolidBlock(world,pos.down()))) continue;
            if(world.isAir(pos.up()) || water && world.getBlockState(pos.up()).isOf(Blocks.WATER)) return pos.toImmutable();
        }
        return null;
    }

    static void build(ServerWorld w,BlockPos center) {
        // Câmara elíptica. O piso está três blocos abaixo do eixo da espiral.
        for(int x=-8;x<=8;x++) for(int y=-7;y<=10;y++) for(int z=-12;z<=12;z++) {
            Block block=null;
            if(Math.abs(x)==8 || y==-7 || y==10 || Math.abs(z)==12) block=Blocks.BARRIER;
            else {
                double r=Math.hypot((y-1)/7.7,z/11.2);
                double angle=Math.atan2(y-1,z*.69);
                double hull=r*r+Math.pow(x/7.7,6);
                if(hull>1) continue;
                // Fechar também os degraus onde um bloco vizinho já ficaria fora do casco.
                boolean edge=r*r+Math.pow((Math.abs(x)+1)/7.7,6)>1
                        || hull+(2*Math.abs(y-1)+1)/(7.7*7.7)>1
                        || hull+(2*Math.abs(z)+1)/(11.2*11.2)>1;
                if(hull>.71 || edge) {
                    double turn=(r*12-angle+Math.PI*6)%(Math.PI*2);
                    boolean spiral=Math.abs(x)>=6 && turn<1.58;
                    boolean rib=Math.cos(12*angle+r*3)>.46;
                    block=spiral ? Blocks.OCHRE_FROGLIGHT : rib ? Blocks.ORANGE_TERRACOTTA : Blocks.CALCITE;
                    if(Math.abs(x)>=6 && !spiral) block=turn<2.4 ? Blocks.TERRACOTTA : Blocks.CUT_COPPER;
                    if(x==0 && y>5 && z%3==0) block=Blocks.SEA_LANTERN;
                } else if(y==-4) {
                    block=(Math.abs(x)==4 || Math.abs(z)==6) ? Blocks.DARK_PRISMARINE : Blocks.STRIPPED_BIRCH_WOOD;
                    if(Math.abs(x)==4 && z%4==0) block=Blocks.SEA_LANTERN;
                } else if(y< -4) block=Blocks.PRISMARINE;
            }
            if(block!=null) w.setBlockState(center.add(x,y,z),block.getDefaultState(),Block.NOTIFY_LISTENERS);
        }
    }
}
