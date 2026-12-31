package dev.wildbonds.client.mixin;

import net.minecraft.client.gui.screen.ingame.HorseScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(HorseScreen.class)
abstract class HorsePortrait {
    @ModifyArgs(method="drawBackground",at=@At(value="INVOKE",target="Lnet/minecraft/client/gui/screen/ingame/InventoryScreen;drawEntity(Lnet/minecraft/client/gui/DrawContext;IIIIIFFFLnet/minecraft/entity/LivingEntity;)V"))
    private void wildbonds$fixed(Args args){
        int x=args.get(1),y=args.get(2),right=args.get(3),bottom=args.get(4);
        args.set(7,(x+right)*.5f-70);
        args.set(8,(y+bottom)*.5f-3);
    }
}
