package dev.wildbonds.client.mixin;

import dev.wildbonds.client.ShellView;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.client.input.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
abstract class ShellInput extends Input {
    @Inject(method="tick",at=@At("RETURN"))
    private void wildbonds$pause(boolean slow,float factor,CallbackInfo ci) {
        dev.wildbonds.client.SolarRider.input(this);
        if(!ShellView.active()) return;
        movementForward=movementSideways=0;
        pressingForward=pressingBack=pressingLeft=pressingRight=jumping=false;
    }
}
