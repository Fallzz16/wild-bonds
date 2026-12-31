package dev.wildbonds.persistence;

import com.google.gson.*;
import com.mojang.serialization.*;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/** Calibração do servidor. Os IDs e as restrições de segurança são fechados. */
public record BondRules(int version, boolean enabled, int limit, int candidates, Map<UUID,Integer> overrides,
                        Map<String,Rule> species) {
    private static final Set<String> LEGACY = Set.of("cow","iron_golem","dolphin","spider","zombie");
    private static final Set<String> ALPHA03 = Set.of("cow","iron_golem","dolphin","spider","zombie",
            "panda","hoglin","pig","strider");
    private static final Set<String> ALPHA04_PREVIEW1 = Set.of("cow","iron_golem","dolphin","spider","zombie",
            "panda","hoglin","pig","strider","ravager","sniffer");
    private static final Set<String> BEFORE_FLIGHT = Set.of("cow","iron_golem","dolphin","spider","zombie",
            "panda","hoglin","pig","strider","ravager","sniffer","mooshroom","sheep","goat","polar_bear","turtle");
    public static final Set<String> PILOTS = java.util.stream.Stream.concat(BEFORE_FLIGHT.stream(),
        java.util.stream.Stream.of("bat","bee","allay","phantom","ghast")).collect(java.util.stream.Collectors.toUnmodifiableSet());
    public static final Set<String> VANILLA = Set.of("wolf","cat","parrot","horse","donkey","mule","llama",
            "trader_llama","skeleton_horse","zombie_horse","camel");
    public int limitFor(UUID owner) { return overrides.getOrDefault(owner,limit); }
    public record Rule(int ticks, int gifts, int cooldown, int health, int calm) {
        static final Codec<Rule> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.intRange(40,1200000).fieldOf("active_ticks").forGetter(Rule::ticks),
            Codec.intRange(2,200).fieldOf("gifts").forGetter(Rule::gifts),
            Codec.intRange(20,12000).fieldOf("cooldown").forGetter(Rule::cooldown),
            Codec.intRange(1,100).fieldOf("health_pct").forGetter(Rule::health),
            Codec.intRange(0,24000).fieldOf("calm_ticks").forGetter(Rule::calm)
        ).apply(i,Rule::new));
        public boolean hostile() { return calm>0; }
    }
    private static final Codec<Integer> LIMIT = Codec.intRange(0,1024);
    private static final Codec<BondRules> CODEC = RecordCodecBuilder.create(i -> i.group(
        Codec.intRange(1,1).fieldOf("schema").forGetter(BondRules::version),
        Codec.BOOL.fieldOf("enabled").forGetter(BondRules::enabled),
        LIMIT.fieldOf("limit").forGetter(BondRules::limit),
        Codec.intRange(1,8).fieldOf("candidate_limit").forGetter(BondRules::candidates),
        Codec.unboundedMap(BondRecord.ID,LIMIT).fieldOf("owner_limits").forGetter(BondRules::overrides),
        Codec.unboundedMap(Codec.STRING,Rule.CODEC).fieldOf("species").forGetter(BondRules::species)
    ).apply(i,BondRules::new));

    static BondRules parse(String raw) {
        var json = JsonParser.parseString(raw).getAsJsonObject();
        var result = CODEC.parse(JsonOps.INSTANCE,json).getOrThrow();
        var canonical = CODEC.encodeStart(JsonOps.INSTANCE,result).getOrThrow();
        var ids=result.species.keySet();
        if (!canonical.equals(json) || !(ids.equals(PILOTS) || ids.equals(BEFORE_FLIGHT) || ids.equals(ALPHA04_PREVIEW1) || ids.equals(ALPHA03) || ids.equals(LEGACY)))
            throw new IllegalArgumentException("Campos ou espécies fora da matriz");
        result.species.forEach((id,rule) -> {
            boolean hostile = id.equals("spider") || id.equals("zombie") || id.equals("hoglin") || id.equals("ravager");
            if (hostile ? rule.calm<=rule.cooldown || rule.health>50 : rule.calm!=0 || rule.health!=100)
                throw new IllegalArgumentException("Condição de aproximação inválida para " + id);
        });
        if (ids.equals(PILOTS)) return result;
        // Acrescenta as regras da Alpha 0.4 sem alterar o arquivo nem os valores existentes.
        Map<String, Rule> merged = new HashMap<>(result.species);
        var defaults = defaultsJson().getAsJsonObject("species");
        for (String id : PILOTS) {
            if (!merged.containsKey(id)) merged.put(id, Rule.CODEC.parse(JsonOps.INSTANCE, defaults.get(id)).getOrThrow());
        }
        return new BondRules(result.version, result.enabled, result.limit, result.candidates,
            result.overrides, Map.copyOf(merged));
    }
    private static JsonObject defaultsJson() {
        try (var in = BondRules.class.getResourceAsStream("/wildbonds/bonds.json")) {
            return JsonParser.parseReader(new InputStreamReader(Objects.requireNonNull(in), StandardCharsets.UTF_8))
                .getAsJsonObject();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
    public static BondRules load(Path file) {
        try {
            if (Files.exists(file)) {
                if (Files.size(file)>65536) throw new IOException("Arquivo muito grande");
                return parse(Files.readString(file));
            }
            return parse(defaultsJson().toString());
        } catch (Exception e) { throw new IllegalStateException("Confira wildbonds-bonds.json",e); }
    }
}
