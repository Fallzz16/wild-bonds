package dev.wildbonds.client.mixin;

import dev.wildbonds.client.FlightKeys;
import net.minecraft.client.Keyboard;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
abstract class FlightKeyboard {
    @Inject(method="onKey",at=@At("HEAD"),cancellable=true)
    private void wildbonds$yaw(long window,int key,int scan,int action,int mods,CallbackInfo ci){
        if(action!=GLFW.GLFW_RELEASE && FlightKeys.yawKey(key))ci.cancel();
    }
}
