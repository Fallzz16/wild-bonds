package dev.wildbonds.persistence;

import java.util.*;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.item.*;
import net.minecraft.nbt.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.math.*;
import static dev.wildbonds.persistence.AttachmentStorage.RECORD;
import static dev.wildbonds.persistence.Bonds.*;

import net.minecraft.block.*;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.registry.Registry;
import static dev.wildbonds.persistence.Family.*;

final class Nursery {
    static final Item BASKET=Registry.register(Registries.ITEM,Identifier.of("wildbonds","egg_basket"),new Item(new Item.Settings().maxCount(1)));
    static void register(){}
    static boolean water(ServerWorld w,BlockPos pos){return w.getFluidState(pos).isIn(FluidTags.WATER);}
    static boolean safe(ServerWorld w,BlockPos pos,boolean wet){
        if(!w.isChunkLoaded(pos)||!w.getWorldBorder().contains(pos)||!w.isInBuildLimit(pos)) return false;
        var floor=w.getBlockState(pos.down());
        return (wet?water(w,pos):w.getBlockState(pos).isAir())&&floor.isSideSolidFullSquare(w,pos.down(),Direction.UP)
            &&!floor.isOf(Blocks.MAGMA_BLOCK)&&!floor.isOf(Blocks.CACTUS)&&!floor.isOf(Blocks.CAMPFIRE)
            &&w.isSpaceEmpty(null,new Box(pos));
    }
    static BlockPos layingSpot(ServerWorld w,MobEntity mother,boolean wet){
        for(var pos:BlockPos.iterateOutwards(mother.getBlockPos(),4,wet?6:2,4)){
            if(mother.getBoundingBox().intersects(new Box(pos))||!safe(w,pos,wet)) continue;
            if(w.getOtherEntities(null,new Box(pos),e->e instanceof LivingEntity).isEmpty()
                && Courtship.clear(mother,mother.getBoundingBox().getCenter(),Vec3d.ofCenter(pos))) return pos.toImmutable();
        }
        return null;
    }
    static boolean spawnEgg(ServerWorld w,BlockPos pos,NbtCompound baby,boolean nested){
        var egg=new ArmorStandEntity(w,pos.getX()+.5,pos.getY(),pos.getZ()+.5);
        egg.setInvisible(true); egg.setNoGravity(true); egg.setInvulnerable(true); egg.setSilent(true);
        var n=new NbtCompound(); n.put("egg",baby.copy()); n.putBoolean("nested",nested);
        n.putInt("pattern",baby.getInt("pattern"));
        egg.setAttached(DATA,n);
        return w.spawnEntity(egg);
    }
    private static boolean occupied(ServerWorld w,BlockPos pos){
        return !w.getEntitiesByClass(ArmorStandEntity.class,new Box(pos).expand(2,1,2),e->(pose(e)&EGG)!=0).isEmpty();
    }
    static String nest(ServerWorld w,BlockPos pos,boolean wet){
        if(!w.isRegionLoaded(pos.add(-3,-1,-3),pos.add(3,5,3))) return "Carregue a área do ninho.";
        if(!safe(w,pos,wet)) return "O centro precisa de piso sólido e espaço livre.";
        if(wet){
            for(var cell:BlockPos.iterate(pos.add(-2,0,-2),pos.add(2,4,2))){
                if(!water(w,cell)||!w.getFluidState(cell).isStill()||!w.getBlockState(cell).getCollisionShape(w,cell).isEmpty()
                    &&!w.getBlockState(cell).isOf(Blocks.SEA_PICKLE)) return "Encha a piscina 5×5×5 com água parada.";
                if(cell.getY()==pos.getY()&&!w.getBlockState(cell.down()).isSideSolidFullSquare(w,cell.down(),Direction.UP))
                    return "Feche o fundo da piscina.";
            }
            for(var d:Direction.Type.HORIZONTAL)
                if(!w.getBlockState(pos.offset(d)).isOf(Blocks.SEA_PICKLE)) return "Falta pepino-do-mar ao norte, sul, leste ou oeste.";
        } else {
            var base=w.getBlockState(pos.down());
            if(!base.isOf(Blocks.HAY_BLOCK)&&!base.isOf(Blocks.MOSS_BLOCK)&&AnimalCare.bonus(base)==0) return "Use ninho, feno ou musgo no centro do cercado.";
            for(var cell:BlockPos.iterate(pos.add(-3,0,-3),pos.add(3,0,3))){
                var state=w.getBlockState(cell);
                if(Math.abs(cell.getX()-pos.getX())==3||Math.abs(cell.getZ()-pos.getZ())==3){
                    if(!state.isIn(BlockTags.FENCES)&&!state.isIn(BlockTags.WALLS)
                        &&!(state.isIn(BlockTags.FENCE_GATES)&&!state.get(FenceGateBlock.OPEN))) return "Feche o cercado de 7×7 por fora, com 5×5 livres.";
                }else if(!state.isAir()||!w.getBlockState(cell.up()).isAir()
                    ||!w.getBlockState(cell.down()).isSideSolidFullSquare(w,cell.down(),Direction.UP))
                    return "Mantenha o piso completo e duas alturas livres nos 5×5 internos.";
            }
        }
        return null;
    }
    static ActionResult demo(ServerPlayerEntity p,BlockPos pos,Lineages.Cross line){
        if(!p.isCreative())return ActionResult.FAIL;
        var w=p.getServerWorld();
        String reason=nest(w,pos,line.wet());
        if(reason!=null)return tell(p,reason);
        var baby=new NbtCompound();
        baby.putString("form",line.id());baby.putUuid("owner",p.getUuid());
        baby.putUuid("id",UUID.randomUUID());baby.putBoolean("demo",true);
        baby.putInt("pattern",1+w.random.nextInt(3));baby.putInt("hatch",600);
        baby.putInt("grow",line.growth()*24000);baby.putInt("duration",line.growth()*24000);
        if(occupied(w,pos)||!spawnEgg(w,pos,baby,true))return tell(p,"Ninho ocupado.");
        return tell(p,"Ovo de gestação instalado • 30 segundos sem a mãe.");
    }
    static ActionResult pick(ServerPlayerEntity p,ArmorStandEntity egg,ItemStack s){
        var n=egg.getAttached(DATA); var baby=n.getCompound("egg");
        var line=Lineages.byId(baby.getString("form"));
        if(line==null) return ActionResult.FAIL;
        if(!s.isOf(BASKET)) return tell(p,Lineages.offspring(baby)+" • "+baby.getInt("hatch")/20+" s • "+
            (n.getBoolean("nested")?n.getString("status"):"recolha com a cesta"));
        if(!p.canModifyBlocks()||!p.getServerWorld().canPlayerModifyAt(p,egg.getBlockPos())||!baby.getUuid("owner").equals(p.getUuid())) return tell(p,"Só o dono do ovo pode recolhê-lo.");
        if(s.contains(DataComponentTypes.CUSTOM_DATA)) return tell(p,"Essa cesta já contém um ovo.");
        s.set(DataComponentTypes.CUSTOM_DATA,NbtComponent.of(baby.copy()));
        s.set(DataComponentTypes.CUSTOM_NAME,Text.literal("Ovo de "+Lineages.offspring(baby)+" • "+baby.getInt("hatch")/20+" s"));
        egg.discard();
        return tell(p,line.wet()?"Coloque no centro do fundo da piscina.":"Coloque sobre feno ou musgo no centro do cercado.");
    }
    static ActionResult place(ServerPlayerEntity p,ItemStack s,BlockPos pos){
        var data=s.get(DataComponentTypes.CUSTOM_DATA);
        if(data==null) return tell(p,"Use a cesta em um ovo.");
        var baby=data.copyNbt(); var w=p.getServerWorld();
        var line=Lineages.byId(baby.getString("form"));
        if(line==null||!baby.containsUuid("id")||(!baby.getBoolean("demo")&&(!baby.containsUuid("mother")||!baby.containsUuid("father")))
            ||!baby.containsUuid("owner")||!p.getUuid().equals(baby.getUuid("owner"))||!p.canModifyBlocks()
            ||!w.canPlayerModifyAt(p,pos)) return tell(p,"Só o dono pode instalar o ovo em área permitida.");
        String reason=nest(w,pos,line.wet());
        if(reason!=null) return tell(p,reason);
        if(occupied(w,pos)||!spawnEgg(w,pos,baby,true)) return tell(p,"Ninho ocupado.");
        s.remove(DataComponentTypes.CUSTOM_DATA); s.remove(DataComponentTypes.CUSTOM_NAME);
        if(baby.getBoolean("demo"))return tell(p,"Ovo de gestação reinstalado.");
        return tell(p,line.dryBank(w.getEntity(baby.getUuid("mother")))?
                "Ovo instalado. Deixe a mãe na borda seca da piscina, a até 6 blocos do ovo.":
                "Ovo instalado. Traga a mãe para perto.");
    }
    static void tick(ServerWorld w,ArmorStandEntity egg,NbtCompound n){
        if(!n.getBoolean("nested")) return;
        var b=n.getCompound("egg"); var line=Lineages.byId(b.getString("form"));
        if(line==null) return;
        var pos=egg.getBlockPos();
        if(b.getBoolean("demo")){
            String reason=nest(w,pos,line.wet());
            if(reason!=null){n.putString("status",reason);return;}
            int remaining=Math.max(0,b.getInt("hatch")-20);
            b.putInt("hatch",remaining);n.putString("status","incubando");
            if(remaining==0){
                if(birth(w,pos,b,null))egg.discard();
                else n.putString("status","Verifique espaço e vagas do dono.");
            }
            return;
        }
        var mother=w.getEntity(b.getUuid("mother"));
        String reason=nest(w,pos,line.wet());
        if(reason!=null){n.putString("status",reason);return;}
        boolean heated=Farmstead.hot(w.getBlockState(pos.down()));
        boolean bank=line.dryBank(mother);
        if(!(mother instanceof MobEntity m)||!m.isAlive()||(!heated&&m.squaredDistanceTo(egg)>36)||m.hasPassengers()||m.hasVehicle()
            ||(line.wet() && (bank ? m.isTouchingWater() : !m.isTouchingWater()))||(pose(m)&DOWN)!=0){
            n.putString("status","Traga a mãe livre a até 6 blocos"+(bank?", na borda seca.":line.wet()?", dentro da água.":".")); return;
        }
        var mom=m.getAttachedOrElse(DATA,new NbtCompound());
        if(!mom.containsUuid("brood")||!mom.getUuid("brood").equals(b.getUuid("id"))){
            n.putString("status","Este ovo não corresponde à ninhada atual.");return;
        }
        if(line.wet()&&!bank) m.setAir(m.getMaxAir());
        if(!heated){mom.putInt("rest",60); sync(m,mom);}
        int count=Math.max(0,b.getInt("hatch")-20-AnimalCare.bonus(w.getBlockState(pos.down()))); b.putInt("hatch",count); n.putString("status","incubando");
        if(count>0) return;
        if(!birth(w,pos,b,null)){ n.putString("status","Verifique espaço e vagas do dono.");return; }
        if(heated){
            var state=w.getBlockState(pos.down());
            w.setBlockState(pos.down(),state.with(AnimalCare.PORTIONS,state.get(AnimalCare.PORTIONS)-1));
            if(b.containsUuid("owner"))CompanionLife.award(w.getServer().getPlayerManager().getPlayer(b.getUuid("owner")),"hatchery");
        }
        if(b.contains("twin",10)){
            var sibling=b.getCompound("twin");
            // Commit the next identity only after the preceding birth succeeds.
            mom.putUuid("brood",sibling.getUuid("id"));
            n.put("egg",sibling);
            n.putString("status","Segundo filhote • mantenha a mãe perto");
            sync(m,mom);sync(egg,n);
            Atlas.event(m,"Gêmeos • segundo filhote no ovo");
            return;
        }
        mom.remove("rest"); mom.remove("brood"); mom.putInt("cool",6000); sync(m,mom);
        egg.discard();
    }

    private static double small(MobEntity m){
        return Math.min(.58,.76/m.getType().getWidth());
    }
    static void size(MobEntity m,double size){
        m.getAttributeInstance(EntityAttributes.GENERIC_SCALE).setBaseValue(size);
        m.calculateDimensions();
    }
    static boolean birth(ServerWorld w,BlockPos center,NbtCompound b,EntityType<?> normal){
        return newborn(w,center,b,normal)!=null;
    }
    static MobEntity newborn(ServerWorld w,BlockPos center,NbtCompound b,EntityType<?> normal){
        UUID owner=b.getUuid("owner");
        if(full(w,owner)) return null;
        String id=b.getString("form");
        var line=Lineages.byId(id);
        var mutation=Mutation.byId(id);
        EntityType<?> type=normal!=null?normal:mutation==null?EntityType.SPIDER:mutation.base;
        if(!(type.create(w) instanceof MobEntity m)) return null;
        if(line!=null){
            if(mutation==null) IronSpider.mark(m); else mutation.mark(m);
            var v=Lineages.variant(id);
            if(v!=null&&b.getBoolean("natural")) m.setCustomName(Text.translatable("entity.wildbonds."+v.natural()));
        }
        boolean wet=Lineages.aquaticParent(m);
        var n=b.copy(); n.remove("twin"); Genome.hatch(m,n);
        size(m,small(m));
        if(line!=null)Genome.applyFrame(m);
        Entity mother=normal!=null && b.containsUuid("mother")?w.getEntity(b.getUuid("mother")):null;
        Vec3d from=mother==null?Vec3d.ofCenter(center):mother.getBoundingBox().getCenter();
        Vec3d pos=null;
        if(mother!=null && b.containsUuid("father") && w.getEntity(b.getUuid("father")) instanceof MobEntity father){
            var mid=mother.getPos().lerp(father.getPos(),.5);
            var aside=father.getPos().subtract(mother.getPos()).crossProduct(new Vec3d(0,1,0)).normalize();
            var viewer=w.getServer().getPlayerManager().getPlayer(owner);
            if(viewer!=null && viewer.getWorld()==w && viewer.getPos().subtract(mid).dotProduct(aside)<0) aside=aside.negate();
            // O triângulo deixa o primeiro salto livre entre os dois focinhos e o tutor.
            for(double d:new double[]{1.32,-1.32,1.95,-1.95}){
                var at=mid.add(aside.multiply(d));
                var cell=BlockPos.ofFloored(at);
                if(!w.isChunkLoaded(cell)||!w.getWorldBorder().contains(cell))continue;
                if(!wet){
                    // Um par em voo pode estar vários blocos acima do piso do ninho.
                    for(int down=0;down<4&&w.isAir(cell.down());down++) cell=cell.down();
                }
                if(wet?!water(w,cell):!safe(w,cell,false))continue;
                at=new Vec3d(at.x,wet?at.y:cell.getY(),at.z);
                var box=m.getDimensions(m.getPose()).getBoxAt(at);
                if(!w.isSpaceEmpty(m,box) || !w.getOtherEntities(m,box.expand(.12,0,.12),e->e instanceof LivingEntity).isEmpty()) continue;
                if(!Courtship.clear(m,from,box.getCenter())||!Courtship.clear(m,father.getBoundingBox().getCenter(),box.getCenter()))continue;
                pos=at;
                break;
            }
        }
        if(pos==null) pos=find(w,center,m,wet,normal==null?2:4,from);
        if(pos==null) return null;
        m.refreshPositionAndAngles(pos.x,pos.y,pos.z,w.random.nextFloat()*360,0);
        n.remove("demo"); n.remove("lay"); n.remove("hatch"); n.remove("owner");
        m.setAttached(DATA,n);
        CompanionLife.born(m,b.getBoolean("twins"),b.getBoolean("twins")&&!b.contains("twin"));
        if(!w.spawnEntity(m)) return null;
        if(!bond(w,m,owner,b.getUuid("id"))){m.discard();return null;}
        var p=w.getServer().getPlayerManager().getPlayer(owner);
        FirstSteps.begin(w,m,p,center,normal==null,wet);
        if(p!=null) p.sendMessage(Text.literal("Nasceu um filhote de ").append(m.getDisplayName()).append(" • "+sex(m)),false);
        return m;
    }
    private static Vec3d find(ServerWorld w,BlockPos origin,MobEntity m,boolean wet,int range){
        return find(w,origin,m,wet,range,null);
    }
    private static Vec3d find(ServerWorld w,BlockPos origin,MobEntity m,boolean wet,int range,Vec3d from){
        for(var cell:BlockPos.iterateOutwards(origin,range,range+1,range)){
            if(!w.isChunkLoaded(cell)||!w.getWorldBorder().contains(cell)) continue;
            if(wet?!water(w,cell):!safe(w,cell,false)&&!(m instanceof StriderEntity&&w.getFluidState(cell.down()).isIn(FluidTags.LAVA)&&w.isAir(cell))) continue;
            var at=Vec3d.ofBottomCenter(cell);
            var box=m.getDimensions(m.getPose()).getBoxAt(at);
            if(w.isSpaceEmpty(m,box)&&w.getOtherEntities(m,box,e->e instanceof LivingEntity&&(pose(e)&EGG)==0).isEmpty()
                && (from==null||Courtship.clear(m,from,box.getCenter()))) return at;
        }
        return null;
    }
    static ActionResult child(ServerPlayerEntity p,MobEntity m,ItemStack stack){
        var n=m.getAttached(DATA);
        if(n==null) return ActionResult.FAIL;
        if(!MountSkills.valid(m)) return ActionResult.FAIL;
        if(m.getVehicle()==p&&p.isSneaking()) return putDown(p,false);
        String info=sex(m)+" • "+Math.max(0,100-100*n.getInt("grow")/Math.max(1,n.getInt("duration")))+"%";
        if(stack.isEmpty()&&p.isSneaking()) return tell(p,info);
        if(!stack.isEmpty()){
            var diet=Lineages.DIETS.get(species(m));
            if(diet!=null&&(stack.isOf(diet.food())||Approach.isGift(species(m),stack))&&m.getHealth()<m.getMaxHealth()){
                CompanionLife.fed(m,stack); m.heal(4); stack.decrementUnlessCreative(1,p); return tell(p,"Filhote alimentado • "+info);
            }
            return tell(p,info+" • espere crescer para equipar e montar.");
        }
        if(m.hasVehicle()||p.hasVehicle()||p.hasPassengers()||m.isLeashed()||p.isSleeping()) return tell(p,"É preciso estar livre para pegar no colo.");
        if(!p.getUuid().equals(m.getAttachedOrThrow(RECORD).ownerId())) return tell(p,"Só o dono pode levar no colo.");
        if(Lineages.aquaticParent(m)&&!Mutation.abissal(m)&&!p.isTouchingWater()) return tell(p,"Entre na água para pegá-lo.");
        if(!m.startRiding(p,true)) return ActionResult.FAIL;
        p.networkHandler.sendPacket(new net.minecraft.network.packet.s2c.play.EntityPassengersSetS2CPacket(p));
        m.getNavigation().stop();
        FieldTips.BABY.once(p);
        return tell(p,"No colo • +5 min por dia • Shift + clique direito para soltar.");
    }
    static ActionResult putDown(ServerPlayerEntity p,boolean forced){
        var m=carrying(p);
        if(m==null) return ActionResult.PASS;
        var w=p.getServerWorld();
        boolean wet=Lineages.aquaticParent(m)&&!Mutation.abissal(m);
        Vec3d pos=null;
        // Prefira o chão à frente das mãos, com caminho livre desde os pés do jogador.
        if(!forced) {
            var cell=BlockPos.ofFloored(p.getPos().add(Vec3d.fromPolar(0,p.getYaw()).multiply(1.65)));
            var target=find(w,cell,m,wet,0);
            if(target!=null && w.isSpaceEmpty(m,m.getDimensions(m.getPose()).getBoxAt(p.getPos())
                    .stretch(target.subtract(p.getPos())))) pos=target;
        }
        if(pos==null) pos=find(w,p.getBlockPos(),m,wet,forced?6:3);
        if(pos==null&&!forced) return tell(p,wet?"Aproxime-se da água.":"Procure um chão livre por perto.");
        m.stopRiding();
        if(!p.isDisconnected()) p.networkHandler.sendPacket(new net.minecraft.network.packet.s2c.play.EntityPassengersSetS2CPacket(p));
        if(pos==null) pos=p.getPos();
        float face=forced?p.getYaw():(float)Math.toDegrees(Math.atan2(pos.x-p.getX(),p.getZ()-pos.z));
        m.refreshPositionAndAngles(pos.x,pos.y,pos.z,face,0);
        m.setHeadYaw(face);
        m.setBodyYaw(face);
        m.fallDistance=0;
        return ActionResult.SUCCESS;
    }
    private static boolean roomForAdult(ServerWorld w,MobEntity m,Vec3d at){
        var box=m.getType().getDimensions().scaled((float)Mutation.adultScale(m)*(Genome.inherited(m)!=null&&Breeding.hybrid(m)?Genome.of(m).frame():1)).getBoxAt(at);
        return w.getWorldBorder().contains(box)&&w.isSpaceEmpty(m,box)
            && w.getOtherEntities(m,box,e->e instanceof LivingEntity&&e.isAlive()&&!e.isSpectator()).isEmpty();
    }
    static void grow(ServerWorld w,MobEntity m,NbtCompound n){
        if(m.getVehicle() instanceof ServerPlayerEntity p){
            if(p.isDead()||p.hasVehicle()||Lineages.aquaticParent(m)&&!Mutation.abissal(m)&&!p.isTouchingWater()) putDown(p,true);
            else {m.setAir(m.getMaxAir()); m.fallDistance=0;}
        }
        // A fração acompanha o bebê. Soltar não altera a idade nem reinicia o bônus.
        // 24.000 ticks carregados rendem 6.000 extras (5 minutos a 20 TPS).
        int held=n.getInt("lapTicks");
        int bonus=held/4;
        n.putInt("lapTicks",held%4);
        int remaining=Math.max(0,n.getInt("grow")-20-bonus);
        n.putInt("grow",remaining);
        if(remaining>0) return;
        if(m.getVehicle() instanceof ServerPlayerEntity p) putDown(p,false);
        if(m.hasVehicle()) return;
        if(!roomForAdult(w,m,m.getPos())){
            // Quem acabou de soltar pode estar ocupando uma borda da caixa adulta.
            // Só permita um passo no mesmo piso, sem cruzar paredes ou portões.
            Vec3d next=null;
            for(var dir:Direction.Type.HORIZONTAL){
                var cell=m.getBlockPos().offset(dir);
                var at=Vec3d.ofBottomCenter(cell);
                if(!w.isChunkLoaded(cell)||Math.abs(at.y-m.getY())>.25) continue;
                if(m instanceof DolphinEntity&&m.isTouchingWater()?!water(w,cell):!safe(w,cell,false)) continue;
                if(roomForAdult(w,m,at)&&w.isSpaceEmpty(m,m.getBoundingBox().stretch(at.subtract(m.getPos())))){
                    next=at;
                    break;
                }
            }
            if(next==null) return;
            m.refreshPositionAndAngles(next.x,next.y,next.z,m.getYaw(),m.getPitch());
        }
        float juvenile=m.getScale();
        size(m,Mutation.adultScale(m)); n.remove("grow"); n.remove("duration"); n.remove("lapTicks");
        BondGrowth.update(m);
        FirstSteps.mature(w,m,juvenile);
        Atlas.event(m,"Chegou à idade adulta");
    }
}
