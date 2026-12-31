package dev.wildbonds.profile;

import dev.wildbonds.api.SpeciesProfile;
import dev.wildbonds.core.WildBonds;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.registry.Registries;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import java.io.*;
import java.util.*;

public final class Profiles implements SimpleSynchronousResourceReloadListener {
    private volatile ProfileSet active;
    public ProfileSet current() { return Objects.requireNonNull(active, "Perfis ainda não carregados"); }
    public void clear() { active = null; }
    @Override public Identifier getFabricId() { return Identifier.of("wildbonds", "species"); }

    @Override public void reload(ResourceManager manager) {
        List<SpeciesProfile> candidates = new ArrayList<>();
        var files = manager.findAllResources("species", path -> path.getNamespace().equals("wildbonds")
                && path.getPath().endsWith(".json"));
        for (var file : files.entrySet()) {
            var path = file.getKey();
            var stack = file.getValue();
            var resource = stack.getLast();
            if (stack.size() > 1) WildBonds.LOG.info("Substituição {} por {}", path, resource.getPackId());
            try (var reader = resource.getReader()) {
                var p = ProfileReader.read(reader);
                var id = Identifier.of(p.entity());
                if (!Registries.ENTITY_TYPE.containsId(id) || !path.getPath().equals("species/" + id.getPath() + ".json"))
                    throw new IOException("ID ausente no registro ou caminho inconsistente");
                candidates.add(p);
            } catch (Exception e) {
                throw new IllegalStateException("Perfil recusado " + path + " (" + resource.getPackId()
                        + "): " + e.getMessage(), e);
            }
        }
        ProfileSet checked = new ProfileSet(candidates);
        active = checked;
        WildBonds.LOG.info("Perfis validados: {}. SHA-256 {}", checked.profiles().size(), checked.checksum());
    }
}
