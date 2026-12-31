package dev.wildbonds.client;

import dev.wildbonds.network.Hello;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.text.Text;
import org.slf4j.LoggerFactory;

public final class WildBondsClient implements ClientModInitializer {
    @Override public void onInitializeClient() {
        PigmentLayer.register();
        for(var egg:dev.wildbonds.persistence.HybridEgg.all())
            net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry.ITEM.register((stack,layer)->egg.color(layer),egg);
        var shells=new java.util.HashMap<String,Integer>();
        for(var egg:dev.wildbonds.persistence.HybridEgg.all()){
            int ink=egg.color(0);
            int r=145+(ink>>16&255)*110/255,g=145+(ink>>8&255)*110/255,b=145+(ink&255)*110/255;
            shells.put(egg.cross().id(),0xff000000|r<<16|g<<8|b);
        }
        net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry.ITEM.register(
            (stack,layer)->shells.getOrDefault(dev.wildbonds.persistence.FieldCatalog.form(stack),-1),
            dev.wildbonds.persistence.FieldCatalog.BROOD);
        CompanionMotion.register();
        GolemArmorLayer.register();
        BearArmorLayer.register();
        HerdArmorLayer.register();
        SpiderLimbs.register();
        SaddleLayer.register();
        WallView.register();
        SilkRenderer.register();
        StrikeEffects.register();
        DolphinView.register();
        FlightKeys.register();
        DiveKey.register();
        AtlasScreen.register();
        NestOverlay.register();
        FieldTooltips.register();
        CompanionWheel.register();
        FieldGuide.register();
        BreederBook.register();
        MountKeys.register();
        SolarRider.register();
        FerrabrasView.register();
        ShellView.register();
        BirthView.register();
        CradleView.register();
        var log = LoggerFactory.getLogger("wildbonds/client");
        ClientPlayNetworking.registerGlobalReceiver(Hello.ID, (hello, ctx) -> {
            if (!hello.compatible()) {
                ctx.player().networkHandler.getConnection().disconnect(Text.translatable("wildbonds.incompatible"));
                return;
            }
            log.info("Catálogo recebido: {} perfis, protocolo {}, SHA-256 {}",
                    hello.count(), hello.protocol(), hello.digest());
        });
        log.info("Cliente Wild Bonds inicializado");
    }
}
