package dev.wildbonds.profile;

import com.google.gson.Gson;
import dev.wildbonds.api.*;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.*;

public final class ProfileSet implements ProfileRegistry {
    private final Map<String,SpeciesProfile> data;
    private final String digest;

    public ProfileSet(Collection<SpeciesProfile> profiles) {
        var sorted = new TreeMap<String,SpeciesProfile>();
        for (var p : profiles) {
            var ref = Baseline.TYPES.get(p.entity());
            if (ref == null || !ref.mob() || !ref.mode().equals(p.mode()) || ref.seats() != p.seatLimit()
                    || p.schemaVersion() != SpeciesProfile.SCHEMA)
                throw new IllegalArgumentException("Perfil não autorizado: " + p.entity());
            if (sorted.put(p.entity(), p) != null)
                throw new IllegalArgumentException("Perfil repetido: " + p.entity());
        }
        Baseline.TYPES.forEach((id, ref) -> {
            if (ref.mob() && !sorted.containsKey(id))
                throw new IllegalArgumentException("Perfil ausente: " + id);
        });
        data = Collections.unmodifiableMap(sorted);
        try {
            byte[] bytes = new Gson().toJson(sorted).getBytes(StandardCharsets.UTF_8);
            digest = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
        } catch (NoSuchAlgorithmException e) { throw new AssertionError(e); }
    }
    @Override public Map<String,SpeciesProfile> profiles() { return data; }
    @Override public String checksum() { return digest; }
}
