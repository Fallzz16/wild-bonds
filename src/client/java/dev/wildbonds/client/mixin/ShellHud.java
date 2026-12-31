package dev.wildbonds.client.mixin;

import dev.wildbonds.client.ShellView;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
abstract class ShellHud {
    @org.spongepowered.asm.mixin.Shadow private int overlayRemaining;
    @Inject(method="setOverlayMessage",at=@At("TAIL"))
    private void wildbonds$shortNotice(net.minecraft.text.Text text,boolean tinted,CallbackInfo ci){
        if(text.getContent() instanceof net.minecraft.text.TranslatableTextContent tr
                && tr.getKey().startsWith("wildbonds.stirrup."))overlayRemaining=20;
    }

    @Inject(method="render",at=@At("HEAD"),cancellable=true)
    private void wildbonds$curtain(DrawContext draw,RenderTickCounter ticks,CallbackInfo ci) {
        if(dev.wildbonds.client.BirthView.active() || dev.wildbonds.client.CradleView.scene()){ci.cancel();return;}
        if(!ShellView.active()) return;
        ShellView.curtain(draw,ticks.getTickDelta(false));
        ci.cancel();
    }
}
