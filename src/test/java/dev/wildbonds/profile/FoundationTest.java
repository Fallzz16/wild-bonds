package dev.wildbonds.profile;

import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import dev.wildbonds.api.*;
import dev.wildbonds.network.Hello;
import dev.wildbonds.persistence.BondRecord;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.io.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class FoundationTest {
    static List<SpeciesProfile> all;
    static String json(String name) throws IOException {
        try (var in = FoundationTest.class.getResourceAsStream("/data/wildbonds/species/" + name + ".json")) {
            return new String(Objects.requireNonNull(in).readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
        }
    }
    static SpeciesProfile read(String raw) throws IOException { return ProfileReader.read(new StringReader(raw)); }
    @BeforeAll static void load() throws IOException {
        all = new ArrayList<>();
        for (var e : Baseline.TYPES.entrySet())
            if (e.getValue().mob()) all.add(read(json(e.getKey().substring(10))));
    }

    @Test void fullCatalog() {
        assertEquals(82, all.size());
        var report = Catalog.compare(Baseline.TYPES.keySet(), new ProfileSet(all));
        assertEquals(130, report.rows().size());
        assertTrue(report.issues().isEmpty());
        assertEquals(80, report.rows().stream().filter(r -> r.status().equals("PROPOSED")).count());
        assertEquals(50, report.rows().stream().filter(r -> r.status().equals("EXCLUDED")).count());
    }
    @Test void changesAreReported() {
        var ids = new HashSet<>(Baseline.TYPES.keySet());
        ids.remove("minecraft:cow"); ids.add("other:otter"); ids.add("minecraft:new_mob");
        var report = Catalog.compare(ids, new ProfileSet(all));
        assertEquals(3, report.issues().size());
        assertEquals(3, report.rows().stream().filter(r -> r.status().equals("BLOCKED")).count());
    }
    @Test void signatureStableAndFrozen() {
        var set = new ProfileSet(all);
        assertEquals(set.checksum(), new ProfileSet(all.reversed()).checksum());
        assertThrows(UnsupportedOperationException.class, () -> set.profiles().clear());
    }
    @Test void duplicateOrMissing() {
        var duplicate = new ArrayList<>(all);
        duplicate.add(duplicate.getFirst());
        assertThrows(IllegalArgumentException.class, () -> new ProfileSet(duplicate));
        assertThrows(IllegalArgumentException.class, () -> new ProfileSet(all.subList(1,all.size())));
    }
    @ParameterizedTest @ValueSource(strings={"ender_dragon","wither","warden","elder_guardian","villager"})
    void modesLocked(String name) throws IOException {
        String raw = json(name).replaceFirst("\"mode\": \"[A-Z]\"", "\"mode\": \"D\"");
        assertThrows(IOException.class, () -> read(raw));
    }
    @ParameterizedTest @ValueSource(strings={"allow_ceiling","block_damage","pvp","force_load","mode"})
    void noExtraOrDuplicate(String key) throws IOException {
        String bad = "{\"" + key + "\":\"D\"," + json("cow").substring(1);
        assertThrows(IOException.class, () -> read(bad));
    }
    @ParameterizedTest @ValueSource(strings={"-1","2","1.0","true","\"1\"","null","99999999999"})
    void rejectInvalidNumber(String value) throws IOException {
        String changed = json("cow").replace("\"seat_limit\": 1","\"seat_limit\": " + value);
        assertThrows(IOException.class, () -> read(changed));
    }
    @Test void invalidOrIncomplete() throws IOException {
        String raw = json("cow");
        for (var bad : List.of("{", "{}", raw + "{}", raw.replace("minecraft:cow", "minecraft:invalid"),
                raw.replace("minecraft:cow", "other:fox"),raw.replace("minecraft:cow", "minecraft:player"),
                raw.replace("\"schema_version\": 1", "\"schema_version\": 2")))
            assertThrows(IOException.class, () -> read(bad));
    }
    @Test void persistenceSchema() {
        var record = new BondRecord(1, UUID.randomUUID(), UUID.randomUUID(), 3);
        var data = BondRecord.CODEC.encodeStart(JsonOps.INSTANCE, record).getOrThrow().getAsJsonObject();
        assertEquals(record, BondRecord.CODEC.parse(JsonOps.INSTANCE, data).getOrThrow());
        for (var key : List.of("schema_version","creature_id","owner_id","revision")) {
            var copy = data.deepCopy(); copy.remove(key);
            assertTrue(BondRecord.CODEC.parse(JsonOps.INSTANCE, copy).error().isPresent());
        }
        data.addProperty("schema_version", 2);
        assertTrue(BondRecord.CODEC.parse(JsonOps.INSTANCE, data).error().isPresent());
        data.addProperty("schema_version", 1); data.addProperty("revision", -1);
        assertTrue(BondRecord.CODEC.parse(JsonOps.INSTANCE, data).error().isPresent());
        data.addProperty("revision", 0); data.addProperty("owner_id","invalido");
        assertTrue(BondRecord.CODEC.parse(JsonOps.INSTANCE, data).error().isPresent());
    }
    @Test void protocolCompatibility() {
        var digest = new ProfileSet(all).checksum();
        assertTrue(new Hello(53,1,82,digest).compatible());
        assertFalse(new Hello(52,1,82,digest).compatible());
        assertFalse(new Hello(54,1,82,digest).compatible());
        assertFalse(new Hello(33,1,82,digest).compatible());
        assertFalse(new Hello(53,2,82,digest).compatible());
        assertFalse(new Hello(53,1,-1,digest).compatible());
        assertFalse(new Hello(53,1,82,"bad").compatible());
    }
}
