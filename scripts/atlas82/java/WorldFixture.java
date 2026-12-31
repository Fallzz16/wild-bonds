package dev.wildbonds.lab;
import net.fabricmc.api.ModInitializer;
import dev.wildbonds.persistence.Audit;
public final class WorldFixture implements ModInitializer {
    public void onInitialize(){ Audit.register(); }
}
