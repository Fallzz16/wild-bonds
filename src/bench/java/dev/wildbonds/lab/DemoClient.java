package dev.wildbonds.lab;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;

/** Cliente separado dos testes de domínio. Envia os pacotes pelo gerenciador real. */
final class DemoClient {
    private static int step, tail;
    private static void click(MinecraftClient c) {
        var cow=c.world.getEntityById(DemoServer.cowId);
        if(cow==null) throw new IllegalStateException("Vaca ausente no cliente");
        var result=c.interactionManager.interactEntityAtLocation(c.player,cow,
                new EntityHitResult(cow,cow.getPos().add(0,1,-.25)),Hand.MAIN_HAND);
        // O pacote posicional já foi enviado. Não simular um segundo clique.
        System.out.println("WB-DEMO interaction="+result+" id="+cow.getId());
        c.player.swingHand(Hand.MAIN_HAND);
    }
    private static void capture(MinecraftClient c,String name) {
        ScreenshotRecorder.saveScreenshot(c.runDirectory,"WB-"+name+".png",c.getFramebuffer(),
            msg->System.out.println("WB-DEMO "+msg.getString()));
    }
    static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            if(c.world==null || c.player==null || DemoServer.cowId<0 || c.world.getEntityById(DemoServer.cowId)==null) return;
            int t=++step;
            if(t==4 && !DemoServer.REOPEN) c.getNetworkHandler().sendChatCommand("vinculos especie cow");
            if(t==31 && !DemoServer.REOPEN) capture(c,"guide");
            if(t>=10) c.options.sneakKey.setPressed(true);
            if(DemoServer.REOPEN) {
                if(t==35) click(c);
                if(t==54) capture(c,"reopen");
                if(t>90 && DemoServer.valid) c.scheduleStop();
            } else {
                if(t==165 || t==227 || t==340) click(c);
                if(t==240) capture(c,"trust");
                if(DemoServer.valid) {
                    if(++tail==9) capture(c,"bond");
                    if(tail>60) c.scheduleStop();
                }
            }
        });
    }
}
