package dev.wildbonds.persistence;

import java.util.*;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.block.*;
import net.minecraft.block.entity.*;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.*;
import net.minecraft.item.*;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.*;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.GameRules;
import static dev.wildbonds.persistence.AttachmentStorage.RECORD;
import static dev.wildbonds.persistence.CompanionLife.memory;

final class FarmWork {
    private record Pending(UUID animal,String job,long end){}
    static final AttachmentType<Pending> LINK=AttachmentRegistry.create(id("link_work"));
    static final AttachmentType<String> CLAIM=AttachmentRegistry.createPersistent(id("handler"),com.mojang.serialization.Codec.STRING);
    static final AttachmentType<ItemStack> CARGO=AttachmentRegistry.createPersistent(id("shipment"),ItemStack.CODEC);
    static final AttachmentType<State> STATE=AttachmentRegistry.create(id("journey"));
    private static final Identifier RANGE=id("foraging_range");
    private static void reach(MobEntity m,boolean on){
        var a=m.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.GENERIC_FOLLOW_RANGE);
        if(a==null)return;
        a.removeModifier(RANGE);
        if(on&&a.getValue()<84)a.addTemporaryModifier(new net.minecraft.entity.attribute.EntityAttributeModifier(RANGE,84-a.getValue(),
            net.minecraft.entity.attribute.EntityAttributeModifier.Operation.ADD_VALUE));
    }
    private static Identifier id(String path){return Identifier.of("wildbonds",path);}
    static class State {
        long next,timeout,rest;
        int target=-1,effort;
        BlockPos plant;
        boolean returning,striking;
    }
    static boolean busy(MobEntity m){return m.hasAttached(RECORD)&&!memory(m).getString("job").isEmpty();}
    static boolean type(MobEntity m,String name){
        var form=Powers.form(m);var l=form==null?null:Lineages.byId(form);
        return l==null?name.equals(Bonds.species(m)):AnimalCare.parent(l,name);
    }
    static void say(ServerPlayerEntity p,String text){if(p!=null)p.sendMessage(Text.literal(text),true);}
    static boolean valid(ServerPlayerEntity p,MobEntity m){
        return p.isAlive()&&!p.isSpectator()&&Bonds.rules.enabled()&&m.isAlive()&&m.getWorld()==p.getWorld()
            &&m.hasAttached(RECORD)&&p.getUuid().equals(m.getAttachedOrThrow(RECORD).ownerId())
            &&Bonds.consistent(p.getServerWorld(),m,m.getAttachedOrThrow(RECORD))&&!Family.young(m)&&!m.isBaby();
    }
    static void register(){
        ServerTickEvents.END_SERVER_TICK.register(server->{
            for(var p:server.getPlayerManager().getPlayerList()){
                var link=p.getAttached(LINK);if(link==null)continue;
                var w=p.getServerWorld();
                if(w.getTime()>=link.end||!(w.getEntity(link.animal) instanceof MobEntity m)||!valid(p,m)||p.distanceTo(m)>80){
                    p.removeAttached(LINK);continue;
                }
                if(p.age%5!=0)continue;
                var start=p.getPos().add(0,1,0);
                var end=m.getBoundingBox().getCenter();
                int steps=Math.min(32,3+(int)p.distanceTo(m)*2);
                for(int i=0;i<=steps;i++){
                    var v=start.lerp(end,(double)i/steps);
                    w.spawnParticles(p,ParticleTypes.END_ROD,false,v.x,v.y,v.z,1,0,0,0,0);
                }
                if(p.raycast(5,1,false) instanceof BlockHitResult hit){
                    var h=near(w,hit.getBlockPos());
                    if(h!=null){
                        boolean ok=free(h,m);
                        var color=new DustParticleEffect(new org.joml.Vector3f(ok?.1f:1,ok?1:.12f,.12f),1.2f);
                        var pos=Vec3d.ofCenter(h.getPos());
                        w.spawnParticles(p,color,false,pos.x,pos.y+.55,pos.z,10,.24,.04,.24,0);
                        say(p,ok?"Funil disponível • clique para entregar":"Funil reservado");
                    }
                }
            }
        });
        UseBlockCallback.EVENT.register((player,world,hand,hit)->{
            if(!(player instanceof ServerPlayerEntity p)||hand!=Hand.MAIN_HAND)return ActionResult.PASS;
            var link=p.getAttached(LINK);
            if(link==null)return ActionResult.PASS;
            var w=p.getServerWorld();
            var h=near(w,hit.getBlockPos());
            if(h==null||w.getTime()>=link.end||!(w.getEntity(link.animal) instanceof MobEntity m)||!valid(p,m)
                ||!CompanionOrders.available(m)||Family.hold(m)||CompanionOrders.courtship(m)!=0
                ||!h.getPos().isWithinDistance(p.getPos(),6)||!h.getPos().isWithinDistance(m.getPos(),80)
                ||!w.canPlayerModifyAt(p,h.getPos())||!free(h,m)){
                say(p,"Clique num funil livre próximo. Use Parar para cancelar.");return ActionResult.FAIL;
            }
            if(!stop(m,p))return ActionResult.FAIL;
            h.setAttached(CLAIM,m.getAttachedOrThrow(RECORD).creatureId().toString());h.markDirty();
            begin(p,m,link.job,h.getPos());return ActionResult.SUCCESS;
        });
    }
    static HopperBlockEntity near(ServerWorld w,BlockPos pos){
        if(w.isChunkLoaded(pos)&&w.getBlockEntity(pos) instanceof HopperBlockEntity h)return h;
        for(var dir:Direction.values()){
            var q=pos.offset(dir);
            if(w.isChunkLoaded(q)&&w.getBlockEntity(q) instanceof HopperBlockEntity h)return h;
        }
        return null;
    }
    static boolean free(HopperBlockEntity h,MobEntity m){
        var claim=h.getAttached(CLAIM);
        if(claim==null||claim.equals(m.getAttachedOrThrow(RECORD).creatureId().toString()))return true;
        try{return WorldBondIndex.of((ServerWorld)m.getWorld()).deceased(UUID.fromString(claim));}
        catch(IllegalArgumentException invalid){return false;}
    }
    static boolean linked(HopperBlockEntity h,MobEntity m){
        return m.getAttachedOrThrow(RECORD).creatureId().toString().equals(h.getAttached(CLAIM));
    }
    static void begin(ServerPlayerEntity p,MobEntity m,String job,BlockPos pos){
        p.removeAttached(LINK);
        CompanionOrders.release(m,p);
        var d=memory(m);
        d.putString("job",job);d.putLong("base",pos.asLong());
        d.putString("station",p.getWorld().getRegistryKey().getValue().toString());
        m.removeAttached(STATE);Farmstead.satchel(m,job.equals("coletar"));
        say(p,"Trabalho iniciado • "+job+" • "+pos.toShortString());
        CompanionLife.award(p,"orders");
    }
    static int command(ServerPlayerEntity p,String job){
        var m=CompanionOrders.aimed(p);
        p.removeAttached(LINK);
        if(m==null||!valid(p,m)){say(p,"Mire em um adulto seu.");return 0;}
        if(job.equals("parar")){
            if(!stop(m,p))return 0;
            say(p,"Trabalho encerrado.");return 1;
        }
        if(!CompanionOrders.available(m)||Family.hold(m)||CompanionOrders.courtship(m)!=0){say(p,"Animal ocupado.");return 0;}
        if(job.equals("pescar")&&!type(m,"dolphin")){say(p,"Escolha um golfinho ou descendente.");return 0;}
        if(job.equals("pastar")){
            if(!(m instanceof AbstractHorseEntity||type(m,"horse")||type(m,"sheep")||type(m,"donkey"))){say(p,"Escolha um equino ou ovino.");return 0;}
            if(stop(m,p))begin(p,m,job,m.getBlockPos());
        }else{
            p.setAttached(LINK,new Pending(m.getUuid(),job,p.getWorld().getTime()+1200));
            say(p,"Entregar • clique em um funil em até 60 s.");
        }
        return 1;
    }
    static boolean stop(MobEntity m,ServerPlayerEntity owner){
        if(!(m.getWorld() instanceof ServerWorld w))return false;
        var d=memory(m);var base=BlockPos.fromLong(d.getLong("base"));
        if(busy(m)&&!d.getString("job").equals("pastar")){
            var dim=w.getServer().getWorld(net.minecraft.registry.RegistryKey.of(net.minecraft.registry.RegistryKeys.WORLD,Identifier.of(d.getString("station"))));
            if(dim!=null&&dim.isChunkLoaded(base)){
                if(dim.getBlockEntity(base) instanceof HopperBlockEntity h&&linked(h,m)){h.removeAttached(CLAIM);h.markDirty();}
            }else if(owner!=null){say(owner,"Carregue o destino para remover a entrega.");return false;}
        }
        if(busy(m)){m.getNavigation().stop();reach(m,false);}
        Farmstead.satchel(m,false);d.remove("job");d.remove("station");d.remove("base");m.removeAttached(STATE);
        var stack=m.removeAttached(CARGO);
        if(stack!=null){
            if(owner!=null&&m.squaredDistanceTo(owner)<36)owner.getInventory().offerOrDrop(stack);
            else m.dropStack(stack);
        }
        return true;
    }
    static void transfer(MobEntity a,MobEntity b){
        var cargo=a.removeAttached(CARGO);if(cargo!=null)b.setAttached(CARGO,cargo);
    }
    static boolean plant(BlockState state){
        return state.isOf(Blocks.SHORT_GRASS)||state.isOf(Blocks.FERN)||state.isIn(BlockTags.SMALL_FLOWERS)&&!state.isOf(Blocks.WITHER_ROSE);
    }
    static boolean move(MobEntity m,Vec3d goal,double speed){
        if(!m.getNavigation().isIdle())return true;
        if(m.squaredDistanceTo(goal)>10000)return false;
        var destination=BlockPos.ofFloored(goal);
        var here=m.getBlockPos();
        if(!m.getWorld().isRegionLoaded(new BlockPos(Math.min(here.getX(),destination.getX()),Math.min(here.getY(),destination.getY()),Math.min(here.getZ(),destination.getZ())),
                new BlockPos(Math.max(here.getX(),destination.getX()),Math.max(here.getY(),destination.getY()),Math.max(here.getZ(),destination.getZ()))))return false;
        var path=m.getNavigation().findPathTo(BlockPos.ofFloored(goal),1);
        return path!=null&&path.reachesTarget()&&m.getNavigation().startMovingAlong(path,speed);
    }
    static void graze(ServerWorld w,MobEntity m,ServerPlayerEntity p,State s,BlockPos base,long now){
        if(p==null||!p.canModifyBlocks()||!w.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING))return;
        if(s.plant==null||s.timeout<now){
            s.plant=null;
            for(var q:BlockPos.iterateOutwards(base,5,1,5)){
                if(!w.isChunkLoaded(q)||!plant(w.getBlockState(q))||!w.canPlayerModifyAt(p,q)
                    ||!q.isWithinDistance(m.getPos(),1.7)&&!move(m,Vec3d.ofBottomCenter(q),.95))continue;
                s.plant=q.toImmutable();s.timeout=now+120;break;
            }
            if(s.plant==null){s.next=now+180;return;}
        }
        var q=s.plant;
        if(!w.isChunkLoaded(q)||!plant(w.getBlockState(q))){s.plant=null;return;}
        if(!q.isWithinDistance(m.getPos(),1.7)){move(m,Vec3d.ofBottomCenter(q),.95);return;}
        var ray=w.raycast(new net.minecraft.world.RaycastContext(m.getEyePos(),Vec3d.ofCenter(q),net.minecraft.world.RaycastContext.ShapeType.COLLIDER,net.minecraft.world.RaycastContext.FluidHandling.NONE,m));
        if(ray.getType()!=net.minecraft.util.hit.HitResult.Type.MISS||!w.canPlayerModifyAt(p,q))return;
        if(w.breakBlock(q,false,m)){
            if(m.getRandom().nextInt(5)==0)m.dropItem(Items.WHEAT_SEEDS);
            var d=memory(m);d.putLong("wool",Math.max(now,d.getLong("wool")-600));
            Farmstead.feed(m,0);m.heal(1);done(p,m,s,"pasture");
            s.next=now+100;
        }
        s.plant=null;
    }
    static void done(ServerPlayerEntity p,MobEntity m,State s,String key){
        Physique.train(m,3,12);Physique.train(m,0,5);
        var d=memory(m);d.putInt("trips",d.getInt("trips")+1);
        CompanionLife.award(p,key);
        if(++s.effort>=Math.max(3,Math.round(d.getFloat("endurance")*8))){
            s.rest=m.getWorld().getTime()+Math.round(200/Math.max(.5f,d.getFloat("endurance")));
            s.effort=0;say(p,"☾ Pausa para recuperar o fôlego");
            m.getAttachedOrCreate(CompanionLife.MOOD,CompanionLife.Mood::new).nap=s.rest;
        }
    }
    static boolean hunting(MobEntity m,Entity e){
        if(!(e instanceof FishEntity))return false;
        var s=m.getAttached(STATE);
        return s!=null&&s.striking&&s.target==e.getId()&&fish(e)&&!m.isTeammate(e)
            &&"pescar".equals(memory(m).getString("job"))&&type(m,"dolphin");
    }
    static boolean fish(Entity e){
        return (e instanceof CodEntity||e instanceof SalmonEntity)&&e.isAlive()&&e.isTouchingWater()
            &&!e.hasCustomName()&&!e.hasAttached(RECORD)&&!((FishEntity)e).isFromBucket();
    }
    static boolean pickup(ItemEntity e,MobEntity m,boolean fishing){
        if(!e.isAlive()||e.cannotPickup()||e.getOwner()!=null&& !e.getOwner().getUuid().equals(m.getAttachedOrThrow(RECORD).ownerId()))return false;
        return fishing?e.isTouchingWater()&&(e.getStack().isOf(Items.COD)||e.getStack().isOf(Items.SALMON)):true;
    }
    static void seek(ServerWorld w,MobEntity m,State s,BlockPos base,long now,boolean fishing){
        int range=fishing?80:16;
        var target=w.getEntityById(s.target);
        if(target==null||s.timeout<now||!base.isWithinDistance(target.getPos(),range)
           ||!(target instanceof ItemEntity item?pickup(item,m,fishing):fishing&&fish(target))){
            s.target=-1;
            var box=new Box(base).expand(range,Math.min(24,range),range);
            var candidates=new ArrayList<Entity>();
            if(!fishing)candidates.addAll(w.getEntitiesByClass(ItemEntity.class,box,e->pickup(e,m,false)));
            if(fishing)candidates.addAll(w.getEntitiesByClass(FishEntity.class,box,e->fish(e)&&!m.isTeammate(e)));
            candidates.removeIf(e->!base.isWithinDistance(e.getPos(),range));
            candidates.sort(Comparator.comparingDouble(e->m.squaredDistanceTo(e)));
            m.getNavigation().stop();
            for(int i=0;i<Math.min(4,candidates.size());i++){
                var e=candidates.get(i);
                if(m.squaredDistanceTo(e)<4&&!m.canSee(e))continue;
                if(m.squaredDistanceTo(e)<4||move(m,e.getPos(),1.2)){
                    s.target=e.getId();s.timeout=now+500;break;
                }
            }
            if(s.target<0){s.next=now+80;return;}
            target=w.getEntityById(s.target);
        }
        if(target==null)return;
        m.getLookControl().lookAt(target,35,25);
        if(m.squaredDistanceTo(target)>4||!m.canSee(target)){
            var goal=m.getNavigation().getTargetPos();
            if(goal!=null&&!goal.isWithinDistance(target.getPos(),3))m.getNavigation().stop();
            move(m,target.getPos(),1.25);return;
        }
        m.getNavigation().stop();
        if(target instanceof FishEntity f){
            var area=f.getBoundingBox().expand(1);
            var kind=f instanceof CodEntity?Items.COD:Items.SALMON;
            var old=w.getEntitiesByClass(ItemEntity.class,area,i->i.getStack().isOf(kind));
            s.striking=true;
            try {
                if(f.damage(m.getDamageSources().mobAttack(m),6*Math.max(.5f,memory(m).getFloat("forceFactor"))))
                    CompanionOrders.strike(m);
            } finally { s.striking=false; }
            if(!f.isAlive()){
                for(var drop:w.getEntitiesByClass(ItemEntity.class,area,i->i.isAlive()&&i.getStack().isOf(kind)&&!old.contains(i))){
                    m.setAttached(CARGO,drop.getStack().copy());drop.discard();s.timeout=now+600;
                    break;
                }
            }
            s.next=now+14;
        }else if(target instanceof ItemEntity i){
            m.setAttached(CARGO,i.getStack().copy());i.discard();s.timeout=now+600;s.next=now+1;
        }
        s.target=-1;
    }
    private static boolean room(net.minecraft.inventory.Inventory inv,ItemStack stack){
        for(int i=0;i<inv.size();i++){
            var slot=inv.getStack(i);
            if(inv.isValid(i,stack)&&(slot.isEmpty()||ItemStack.areItemsAndComponentsEqual(slot,stack)&&slot.getCount()<Math.min(slot.getMaxCount(),inv.getMaxCountPerStack())))return true;
        }
        return false;
    }
    static void deliver(ServerWorld w,MobEntity m,State s,BlockPos pos,ServerPlayerEntity p,long now,boolean fishing){
        var stack=m.getAttachedOrThrow(CARGO);
        if(!s.returning&&s.timeout==0)s.timeout=now+600;
        if(!s.returning&&now<=s.timeout&&w.getBlockEntity(pos) instanceof HopperBlockEntity h&&linked(h,m)){
            var goal=Vec3d.ofCenter(pos).add(0,1,0);
            var sight=w.raycast(new net.minecraft.world.RaycastContext(m.getEyePos(),goal,net.minecraft.world.RaycastContext.ShapeType.COLLIDER,net.minecraft.world.RaycastContext.FluidHandling.NONE,m));
            if(m.squaredDistanceTo(goal)>7||sight.getType()!=net.minecraft.util.hit.HitResult.Type.MISS){move(m,goal,1.15);return;}
            var dir=h.getCachedState().get(HopperBlock.FACING);
            var dest=pos.offset(dir);
            boolean space=w.isChunkLoaded(dest)&&w.getBlockEntity(dest) instanceof net.minecraft.inventory.Inventory inv
                &&room(inv,stack);
            if(!h.getCachedState().get(HopperBlock.ENABLED))space=false;
            if(space){
                var left=HopperBlockEntity.transfer(null,h,stack.copy(),Direction.UP);
                h.markDirty();
                if(left.isEmpty()){
                    m.removeAttached(CARGO);s.next=now+40;s.timeout=0;m.getNavigation().stop();
                    done(p,m,s,fishing?"fish":"courier");return;
                }
                m.setAttached(CARGO,left);stack=left;
            }
        }
        if(!s.returning){say(p,"Entrega bloqueada • voltando com a carga.");m.getNavigation().stop();s.returning=true;}
        if(p==null||!p.isAlive()||p.isSpectator())return;
        if(m.squaredDistanceTo(p)>16||!m.canSee(p)){move(m,p.getPos(),1.1);return;}
        p.getInventory().offerOrDrop(m.removeAttached(CARGO));
        stop(m,p);say(p,"Carga devolvida • trabalho encerrado.");
    }
    static boolean tick(ServerWorld w,MobEntity m){
        if(!m.hasAttached(RECORD)||!Bonds.rules.enabled()||!busy(m))return false;
        if(!CompanionOrders.available(m)||Family.hold(m)||CompanionOrders.courtship(m)!=0||m.getTarget()!=null||m instanceof DolphinEntity&&m.getAir()<1200)return false;
        var s=m.getAttachedOrCreate(STATE,State::new);
        long now=w.getTime();
        if(now<s.rest)return CompanionOrders.waitHere(m);
        if(now>=s.next){
            if(s.next==0)reach(m,"pescar".equals(memory(m).getString("job")));
            s.next=now+12;
            var d=memory(m);var base=BlockPos.fromLong(d.getLong("base"));
            var r=m.getAttachedOrThrow(RECORD);
            if(!Bonds.consistent(w,m,r)||!d.getString("station").equals(w.getRegistryKey().getValue().toString())||!w.isChunkLoaded(base)){
                s.next=now+80;return CompanionOrders.waitHere(m);
            }
            var p=w.getServer().getPlayerManager().getPlayer(r.ownerId());
            if(p!=null&&p.getWorld()!=w)p=null;
            String job=d.getString("job");Farmstead.satchel(m,job.equals("coletar"));boolean fishing=job.equals("pescar");
            if(m.hasAttached(CARGO))deliver(w,m,s,base,p,now,fishing);
            else if(job.equals("pastar"))graze(w,m,p,s,base,now);
            else if(!(w.getBlockEntity(base) instanceof HopperBlockEntity h)||!linked(h,m)){
                stop(m,p);say(p,"O funil foi removido.");return false;
            }else seek(w,m,s,base,now,fishing);
        }
        return CompanionLife.move(m);
    }
}
