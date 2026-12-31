package dev.wildbonds.persistence;

import net.fabricmc.fabric.api.event.lifecycle.v1.*;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.item.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.world.GameMode;

public final class Audit {
    public static volatile boolean done,ready;
    public static volatile int action;
    static int warm;
    public static void register(){
        ServerLifecycleEvents.SERVER_STARTED.register(server->{
            if(server.isDedicated() || server.getOverworld().getSeed()!=26012101L ||
               !"WB-A01".equals(server.getSaveProperties().getLevelName()) ||
               !FabricLoader.getInstance().getGameDir().toString().contains("run-lab"))
                throw new IllegalStateException("Lab only");
        });
        ServerTickEvents.END_SERVER_TICK.register(server->{
            var pilot=server.getPlayerManager().getPlayer("WBLab");
            if(pilot==null||done)return;
            if(++warm==1){
                pilot.changeGameMode(GameMode.SURVIVAL);
                pilot.setInvulnerable(true);
                pilot.getInventory().clear();
                pilot.giveItemStack(new ItemStack(Items.BOOK,3));
                pilot.giveItemStack(new ItemStack(Items.FEATHER));
                pilot.giveItemStack(new ItemStack(Items.COPPER_INGOT));
            }
            if(warm>=40)ready=true;
            if(action==0)return;
            switch(action){
                case 1 -> craft(pilot,0);
                case 2 -> craft(pilot,3);
                case 3 -> {
                    pilot.setStackInHand(Hand.MAIN_HAND,Atlas.ITEMS[7].getDefaultStack());
                    Atlas.ITEMS[7].use(pilot.getServerWorld(),pilot,Hand.MAIN_HAND);
                    pilot.setStackInHand(Hand.MAIN_HAND,ItemStack.EMPTY);
                }
                case 4 -> {for(int i=1;i<=8;i++)craft(pilot,i);}
            }
            action=0;
        });
    }
    static void craft(ServerPlayerEntity p,int v){
        var w=p.getServerWorld();
        var h=p.playerScreenHandler;
        var id=net.minecraft.util.Identifier.of("wildbonds",Atlas.IDS[v]);
        var ingredients=w.getRecipeManager().get(id).orElseThrow().value().getIngredients();
        if(ingredients.size()!=3)throw new AssertionError(id);
        for(int i=0;i<3;i++)h.getSlot(1+i).setStack(ingredients.get(2-i).getMatchingStacks()[0].copy());
        h.onContentChanged(p.getInventory());
        if(!h.getSlot(0).getStack().isOf(Atlas.ITEMS[v]))throw new AssertionError("Resultado "+id);
        h.onSlotClick(0,0,SlotActionType.PICKUP,p);
        if(!h.getCursorStack().isOf(Atlas.ITEMS[v]))throw new AssertionError("Coleta "+id);
        h.setCursorStack(ItemStack.EMPTY);
        for(int i=1;i<=4;i++)if(h.getSlot(i).hasStack())throw new AssertionError("Consumo "+id);
        System.out.println("LIVROS fabricado "+id);
    }
}