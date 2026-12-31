package dev.wildbonds.client.mixin;

import dev.wildbonds.client.ShellView;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.DownloadingTerrainScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DownloadingTerrainScreen.class)
abstract class ShellTerrain {
    @Inject(method="render",at=@At("HEAD"),cancellable=true)
    private void wildbonds$crossing(DrawContext draw,int x,int y,float delta,CallbackInfo ci) {
        if(ShellView.active()) {
            draw.fill(0,0,draw.getScaledWindowWidth(),draw.getScaledWindowHeight(),0xff000000);
            ci.cancel();
        }
    }
}
