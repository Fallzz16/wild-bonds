package dev.wildbonds.persistence;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;

/** Habilita a fotografia somente na cópia de trabalho do laboratório. */
public final class Audit {
    public static volatile boolean ready;
    public static void register() {
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            var root=FabricLoader.getInstance().getGameDir().toAbsolutePath().normalize();
            if (server.isDedicated() || server.getOverworld().getSeed()!=26012101L
                    || !server.getSaveProperties().getLevelName().equals("WB-A01")
                    || !root.getParent().getParent().endsWith("run-lab") || !root.endsWith("mod"))
                throw new IllegalStateException("Requer uma cópia de WB-A01 em run-lab");
            ready=true;
        });
    }
}
