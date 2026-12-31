package dev.wildbonds.persistence;

import java.util.*;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.nbt.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.math.*;
import static dev.wildbonds.persistence.AttachmentStorage.RECORD;
import static dev.wildbonds.persistence.Bonds.*;

import net.minecraft.inventory.SimpleInventory;
import net.minecraft.screen.*;
import net.minecraft.entity.damage.DamageSource;
import static dev.wildbonds.persistence.Family.*;

public final class Taming {
    private static final Map<MobEntity,SimpleInventory> BAGS=new IdentityHashMap<>();
    static ActionResult offer(ServerWorld w,PlayerEntity p,MobEntity m,ItemStack stack){
        var diet=Lineages.diet(species(m));
        if(diet==null||!rules.enabled()||!normal(m)||bonded(m)||nativeOwner(m)!=null
                ||!Approach.eligible(w,p,m)||hold(m)||!WorldBondIndex.of(w).free(m.getUuid()))
            return ActionResult.PASS;
        if(m instanceof RavagerEntity r&&r.hasActiveRaid()||m instanceof IronGolemEntity g&&!g.isPlayerCreated()
                ||m instanceof HoglinEntity h&&h.canConvert()||m instanceof AllayEntity)
            return tell(p,"Este animal não pode receber a oferta aqui.");
        if(full(w,p.getUuid()))return tell(p,"Sem vagas disponíveis.");
        boolean correct=stack.isOf(diet.food())||!species(m).equals("horse")&&Approach.isGift(species(m),stack);
        if(!correct||!p.isCreative()&&stack.getCount()<diet.count()){
            p.sendMessage(Text.literal(sex(m)+" • Agache e ofereça "+diet.count()+" × ").append(diet.food().getName()),true);
            return ActionResult.SUCCESS;
        }
        if(!bond(w,m,p.getUuid(),UUID.randomUUID()))return tell(p,"Não foi possível criar o vínculo.");
        CompanionLife.fed(m,stack);
        stack.decrementUnlessCreative(diet.count(),p);
        FieldTips.TRAIN.once(p);
        return tell(p,"Vínculo criado • nível 1");
    }
    // Somente bolsas de alimentação salvas em versões anteriores.
    static int required(NbtCompound n,Lineages.Diet diet) {
        if(n.contains("ration")) return MathHelper.clamp(n.getInt("ration"),1,60);
        // Uma doma já iniciada na prévia 71 nunca exige porções adicionais.
        if(diet.food()==Items.BAMBOO) return 10;
        if(diet.food()==Items.HAY_BLOCK) return 18;
        return diet.count();
    }
    static void clear(){BAGS.clear();}
    static void unload(MobEntity m){ BAGS.remove(m); }
    static SimpleInventory bag(MobEntity m,NbtCompound n){
        return BAGS.computeIfAbsent(m,key->{
            var b=new SimpleInventory(9);
            b.readNbtList(n.getList("food",NbtElement.COMPOUND_TYPE),m.getRegistryManager());
            b.addListener(i->{
                if(m.getAttached(DATA)==n && n.contains("stun"))
                    n.put("food",b.toNbtList(m.getRegistryManager()));
            });
            return b;
        });
    }
    static void drop(MobEntity m){
        var n=m.getAttached(DATA);
        if(n==null||!n.contains("stun")) return;
        var bag=bag(m,n);
        for(int i=0;i<bag.size();i++){
            var left=bag.removeStack(i);
            if(!left.isEmpty()) m.dropStack(left);
        }
        BAGS.remove(m);
        n.remove("food");
    }
    static ActionResult interact(ServerPlayerEntity p,MobEntity m,ItemStack s){
        var n=m.getAttached(DATA);
        if(!p.canModifyBlocks()||n==null) return ActionResult.FAIL;
        if(n.getBoolean("bound") && (s.isOf(Items.SHEARS)||s.isEmpty()&&p.isSneaking()&&m.getLeashHolder()==p)){
            m.detachLeash(true,true);
            n.remove("bound"); sync(m,n);
            return tell(p,"Corda solta.");
        }
        if(s.isOf(Items.LEAD)&&!m.isLeashed()){
            m.attachLeash(p,true); n.putBoolean("bound",true); sync(m,n);
            s.decrementUnlessCreative(1,p);
            return tell(p,"Ande devagar ou clique numa cerca para amarrar.");
        }
        if(!n.contains("stun")) return tell(p,sex(m)+" • acordou, mas continua amarrado. Use uma tesoura.");
        if(!s.isEmpty()) return tell(p,"Use a mão vazia para examinar ou uma corda para arrastar.");
        if(n.containsUuid("trainer")&&!n.getUuid("trainer").equals(p.getUuid()))
            return tell(p,sex(m)+" • outro jogador está cuidando dele.");
        if(full(p.getServerWorld(),p.getUuid())) return tell(p,sex(m)+" • sem vagas disponíveis.");
        n.putUuid("trainer",p.getUuid());
        var b=bag(m,n);
        var diet=Lineages.diet(species(m));
        var label=Text.literal(sex(m)+" • "+n.getInt("ate")+"/"+required(n,diet)+" × ").append(diet.food().getName());
        p.openHandledScreen(new SimpleNamedScreenHandlerFactory((id,inv,user)->
            new GenericContainerScreenHandler(ScreenHandlerType.GENERIC_9X1,id,inv,b,1){
                @Override public boolean canUse(PlayerEntity player){
                    return BAGS.get(m)==b&&m.isAlive()&&m.getWorld()==player.getWorld()
                        &&player.squaredDistanceTo(m)<64&&n.contains("stun")&&n.getUuid("trainer").equals(player.getUuid());
                }
            },label));
        int needed=Math.max(0,required(n,diet)-n.getInt("ate"));
        String feeding=needed==0?"Alimentação completa":needed+" porções restantes • 1 a cada 5 s";
        if(needed>n.getInt("stun")/100) feeding="Tempo insuficiente para comer as "+needed+" porções restantes";
        p.sendMessage(Text.literal(feeding+" • prazo de "+n.getInt("stun")/20+" s."),false);
        return ActionResult.SUCCESS;
    }
    static void tick(ServerWorld w,MobEntity m,NbtCompound n){
        if(n.getBoolean("bound")&&!m.mightBeLeashed()) n.remove("bound");
        if(!n.contains("stun")) return;
        if(m instanceof DolphinEntity && m.isTouchingWater()) m.setAir(m.getMaxAir());
        var diet=Lineages.diet(species(m));
        if(diet==null) {drop(m); n.remove("stun"); return;}
        int left=n.getInt("stun")-20; n.putInt("stun",left);
        if(n.containsUuid("trainer")&&n.getInt("ate")<required(n,diet)&&left%100==0){
            var b=bag(m,n);
            for(int i=0;i<b.size();i++){
                var stack=b.getStack(i);
                if(stack.isEmpty()||!(stack.isOf(diet.food())||!species(m).equals("horse")&&Approach.isGift(species(m),stack))) continue;
                b.removeStack(i,1); n.putInt("ate",n.getInt("ate")+1);
                w.spawnParticles(net.minecraft.particle.ParticleTypes.HAPPY_VILLAGER,m.getX(),m.getBodyY(.75),m.getZ(),3,.25,.1,.25,0);
                break;
            }
        }
        if(left%60==0 && !(m instanceof IronGolemEntity)) attract(w,m);
        // Cinco minutos é o prazo para alimentar. Não exija espera ociosa após a última porção.
        if(left>0 && (!n.containsUuid("trainer") || n.getInt("ate")<required(n,diet))) return;
        drop(m);
        if(n.containsUuid("trainer")){
            var id=n.getUuid("trainer");
            boolean success=n.getInt("ate")>=required(n,diet)&&rules.enabled()&&bond(w,m,id,UUID.randomUUID());
            if(success) m.heal(m.getMaxHealth()*.4f);
            var p=w.getServer().getPlayerManager().getPlayer(id);
            if(success && p!=null) FieldTips.TRAIN.once(p);
            if(p!=null) p.sendMessage(Text.literal(sex(m)+" • "+(success?"acordou com vínculo de nível 1.":"acordou selvagem. Confira alimento e vagas.")),false);
        }
        n.remove("trainer"); n.remove("ration"); n.remove("ate"); n.remove("stun");
        n.putInt("recover",1200);
    }
    private static void attract(ServerWorld w,MobEntity prey){
        for(var hunter:w.getEntitiesByClass(MobEntity.class,prey.getBoundingBox().expand(9),
            h->h!=prey&&h.getType()!=prey.getType()&&!h.isBaby()&&!bonded(h)&&nativeOwner(h)==null
             &&!hold(h)&&(h instanceof WolfEntity||h instanceof PolarBearEntity||h instanceof HoglinEntity))){
            if(!hunter.canSee(prey)||hunter.getTarget()!=null&&hunter.getTarget()!=prey) continue;
            hunter.setTarget(prey);
            hunter.getNavigation().startMovingTo(prey,1.1);
            if(hunter.isInAttackRange(prey)&&hunter.tryAttack(prey)) hunter.heal(2);
            break;
        }
    }
}
