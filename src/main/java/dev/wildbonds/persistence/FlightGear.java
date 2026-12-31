package dev.wildbonds.persistence;

import net.fabricmc.fabric.api.attachment.v1.*;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.*;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.*;
import net.minecraft.registry.*;
import net.minecraft.screen.*;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

final class FlightGear {
    static final Identifier ID=Identifier.of("wildbonds","growth_band");
    static final Item BAND=Registry.register(Registries.ITEM,ID,new Item(new Item.Settings().maxCount(1)));
    static final AttachmentType<ItemStack> WORN=AttachmentRegistry.createPersistent(ID,ItemStack.CODEC);
    static void register(){}
    static boolean small(MobEntity m){
        var t=m.getType();
        return t==EntityType.BAT || t==EntityType.BEE || t==EntityType.PARROT || t==EntityType.ALLAY;
    }
    static boolean ready(MobEntity m){
        return !small(m) || m.hasAttached(WORN) && GreatFlightForm.active(m)
            && (m.getType()!=EntityType.BAT || MountCargo.level(m)>=5);
    }
    static float size(MobEntity m,float base){
        if(m.getType()==EntityType.GHAST || !small(m))return base;
        return m.hasAttached(WORN) ? Math.max(2.7f,1.65f/m.getType().getWidth()) : 1f;
    }
    static void drop(MobEntity m){
        var item=m.removeAttached(WORN);
        if(item!=null)m.dropStack(item);
    }
    static void open(ServerPlayerEntity p,MobEntity m){
        SimpleInventory equipment=new SimpleInventory(5);
        equipment.setStack(2,m.getAttachedOrElse(WORN,ItemStack.EMPTY).copy());
        equipment.addListener(inv->{
            var stack=inv.getStack(2);
            if(stack.isEmpty())m.removeAttached(WORN);
            else m.setAttached(WORN,stack.copyWithCount(1));
            BondGrowth.update(m);
        });
        p.openHandledScreen(new SimpleNamedScreenHandlerFactory((id,bag,user)->
            new HopperScreenHandler(id,bag,equipment){
                @Override protected Slot addSlot(Slot slot){
                    if(slot.inventory!=equipment)return super.addSlot(slot);
                    return super.addSlot(new Slot(equipment,slot.getIndex(),slot.x,slot.y){
                        @Override public boolean canInsert(ItemStack stack){
                            return getIndex()==2 && stack.isOf(BAND) && canUse(p);
                        }
                        @Override public boolean canTakeItems(PlayerEntity player){return getIndex()==2 && canUse(player);}
                    });
                }
                @Override public boolean canUse(PlayerEntity player){
                    return player==p && !m.hasPassengers() && m.isAlive() && p.squaredDistanceTo(m)<64 && MountSkills.owns(p,m);
                }
            },Text.translatable("wildbonds.flight.slot")));
    }
}
