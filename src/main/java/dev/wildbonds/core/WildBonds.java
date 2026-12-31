package dev.wildbonds.core;

import dev.wildbonds.api.SpeciesProfile;
import dev.wildbonds.network.DiveInput;
import dev.wildbonds.network.DolphinInput;
import dev.wildbonds.network.Hello;
import dev.wildbonds.persistence.*;
import dev.wildbonds.profile.*;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.*;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resource.ResourceType;
import net.minecraft.server.command.CommandManager;
import net.minecraft.text.Text;
import org.slf4j.*;
import java.io.IOException;

public final class WildBonds implements ModInitializer {
    public static final Logger LOG = LoggerFactory.getLogger("wildbonds");
    public static final Profiles PROFILES = new Profiles();
    private static BondStorage storage;
    public static BondStorage storage() { return storage; }

    @Override public void onInitialize() {
        var loader = FabricLoader.getInstance();
        var settings = Diagnostics.load(loader.getConfigDir().resolve("wildbonds-server.json"));
        storage = new AttachmentStorage();
        dev.wildbonds.network.Handbook.register();
        Bonds.register(loader.getConfigDir());
        CompanionOrders.register();
        ResourceManagerHelper.get(ResourceType.SERVER_DATA).registerReloadListener(PROFILES);
        PayloadTypeRegistry.playS2C().register(dev.wildbonds.network.ShellScene.ID,dev.wildbonds.network.ShellScene.CODEC);
        PayloadTypeRegistry.playS2C().register(Hello.ID, Hello.CODEC);
        PayloadTypeRegistry.playS2C().register(dev.wildbonds.network.ImpactFx.ID,dev.wildbonds.network.ImpactFx.CODEC);
        PayloadTypeRegistry.playC2S().register(DolphinInput.ID, DolphinInput.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(DolphinInput.ID,
            (input, ctx) -> GroundMounts.orientDolphin(ctx.player(), input.vehicleId(), input.orientation()));
        dev.wildbonds.network.FlightInput.register();
        PayloadTypeRegistry.playC2S().register(DiveInput.ID, DiveInput.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(DiveInput.ID,
            (input, ctx) -> GroundMounts.dive(ctx.player(), input.vehicleId(), input.held()));
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            if (!ServerPlayNetworking.canSend(handler, Hello.ID)) {
                handler.disconnect(Text.literal("Instale Wild Bonds compatível com o servidor (protocolo " + Hello.PROTOCOL + ")."));
                return;
            }
            var set = PROFILES.current();
            sender.sendPacket(new Hello(Hello.PROTOCOL, SpeciesProfile.SCHEMA, set.profiles().size(), set.checksum()));
        });
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            var catalog = Catalog.inspect(PROFILES.current());
            LOG.info("Registro: {} entradas. Divergências: {}", catalog.rows().size(), catalog.issues().size());
            catalog.issues().stream().limit(20).forEach(issue -> LOG.warn("{}", issue));
            if (settings.export() || Boolean.getBoolean("wildbonds.export")) {
                try { catalog.export(loader.getGameDir().resolve("reports/wildbonds")); }
                catch (IOException e) { LOG.error("Falha ao gravar catálogo", e); }
            }
        });
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> PROFILES.clear());
        if (settings.commands()) CommandRegistrationCallback.EVENT.register((dispatcher, registries, env) ->
            dispatcher.register(CommandManager.literal("wildbonds").requires(src -> src.hasPermissionLevel(2))
                .then(CommandManager.literal("status").executes(ctx -> {
                    var profiles = PROFILES.current();
                    var report = Catalog.inspect(profiles);
                    ctx.getSource().sendFeedback(() -> Text.translatable("wildbonds.status",
                        profiles.profiles().size(), report.rows().size(), report.issues().size()), false);
                    return report.issues().isEmpty() ? 1 : 0;
                }))));
        loader.getModContainer("wildbonds").ifPresent(mod ->
            LOG.info("Wild Bonds {} · Épicos aquáticos", mod.getMetadata().getVersion().getFriendlyString()));
    }
}
