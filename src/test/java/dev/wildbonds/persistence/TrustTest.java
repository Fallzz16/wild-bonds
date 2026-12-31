package dev.wildbonds.persistence;

import com.mojang.serialization.JsonOps;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.util.*;
import java.nio.charset.StandardCharsets;
import static org.junit.jupiter.api.Assertions.*;

class TrustTest {
    private static String json;
    private static BondRules rules;
    final UUID player=UUID.randomUUID();
    @BeforeAll static void setup() throws Exception {
        try(var in=TrustTest.class.getResourceAsStream("/wildbonds/bonds.json")) {
            json=new String(in.readAllBytes(),StandardCharsets.UTF_8);
            rules=BondRules.parse(json);
        }
    }
    @ParameterizedTest @ValueSource(strings={"cow","spider","dolphin","iron_golem","zombie","pig","panda","hoglin","strider","ravager","sniffer","bat","bee","allay","phantom","ghast"})
    void complete(String kind) {
        var r=rules.species().get(kind);
        var a=Trust.start(player,0);
        assertEquals(0,a.score(r));
        for(long n=0;n<=r.ticks();n+=20) {
            a=a.visit(r,n);
            if(n<r.ticks()) assertTrue(a.score(r)<100);
            if(a.canOffer(r,n)) a=a.gift(r,n);
            assertSame(a,a.gift(r,n));
        }
        assertEquals(100,a.score(r));
        assertEquals("ready",a.phase(r));
        assertEquals(r.gifts(),a.offers());
        assertTrue(a.fail(r.ticks()).score(r)<100);
    }
    @Test void antiSpam() {
        var r=rules.species().get("cow");
        var a=Trust.start(player,0).gift(r,0);
        for(int i=0;i<100;i++) a=a.gift(r,1);
        assertEquals(1,a.offers());
        assertEquals(0,a.visit(r,19).active());
        assertEquals(20,a.visit(r,100000).active());
        assertSame(a,a.visit(r,200000));
    }
    @Test void calmIsTemporary() {
        var r=rules.species().get("spider");
        var a=Trust.start(player,100).gift(r,100);
        assertTrue(a.calming(101));
        assertFalse(a.calming(100+r.calm()));
        assertFalse(a.fail(101).calming(102));
        assertFalse(a.fail(101).canOffer(r,200));
        assertEquals(0,a.visit(r,101+r.calm()).active());
    }
    @Test void boundedCandidates() {
        var a=Trust.start(player,0).gift(rules.species().get("cow"),0);
        var other=UUID.randomUUID();
        var b=Trust.Book.EMPTY.with(a,0);
        assertTrue(b.hasSpace(player,1,1));
        assertFalse(b.hasSpace(other,1,1));
        assertTrue(b.hasSpace(other,1,200000));
        assertEquals(0,b.get(other,1).offers());
        assertEquals(1,b.get(player,1).offers());
        assertEquals(0,b.get(player,200000).offers());
    }
    @Test void bookFormat() {
        var a=Trust.start(player,50);
        var b=Trust.Book.EMPTY.with(a,50);
        var payload=Trust.Book.CODEC.encodeStart(JsonOps.INSTANCE,b).getOrThrow();
        assertEquals(b,Trust.Book.CODEC.parse(JsonOps.INSTANCE,payload).getOrThrow());
        payload.getAsJsonObject().addProperty("schema",9);
        assertTrue(Trust.Book.CODEC.parse(JsonOps.INSTANCE,payload).error().isPresent());
        assertTrue(Trust.Book.CODEC.encodeStart(JsonOps.INSTANCE,new Trust.Book(1,List.of(a,a))).error().isPresent());
    }
    @Test void aclBoundedAndReversible() {
        var prog=Progress.INITIAL.care(player,true);
        assertEquals(1,prog.care(player,true).carers().size());
        assertEquals(Progress.INITIAL,prog.care(player,false));
        for(int i=0;i<24;i++) prog=prog.care(UUID.randomUUID(),true);
        assertEquals(16,prog.carers().size());
        assertEquals(1,prog.friendship());
    }
    @Test void oldMountConfigKeepsTuning() {
        var history = "cow iron_golem dolphin spider zombie panda hoglin pig strider ravager sniffer".split(" ");
        for (int count : new int[]{5,9,11}) {
            var old = com.google.gson.JsonParser.parseString(json).getAsJsonObject();
            var kinds = old.getAsJsonObject("species");
            var keep = java.util.List.of(history).subList(0,count);
            kinds.keySet().removeIf(id -> !keep.contains(id));
            kinds.getAsJsonObject("cow").addProperty("gifts",11);
            var updated = BondRules.parse(old.toString());
            assertEquals(BondRules.PILOTS,updated.species().keySet());
            assertEquals(11,updated.species().get("cow").gifts());
            for (String id: BondRules.PILOTS) if (!keep.contains(id))
                assertEquals(rules.species().get(id),updated.species().get(id));
        }
    }
    @Test void passageClearsBothLargePilots() {
        var base=new HarvestPlan.Cut(4,4,6);
        assertEquals(new HarvestPlan.Cut(4,7,6),HarvestPlan.passage(base,3.8,6.75));
        assertEquals(new HarvestPlan.Cut(5,9,6),HarvestPlan.passage(base,4.62,8.91));
        assertEquals(base,HarvestPlan.passage(base,2,3.1));
        assertEquals(new HarvestPlan.Cut(6,10,6),HarvestPlan.passage(base,40,40));
    }
    @Test void rejectsUnknownCombination() {
        var invalid=com.google.gson.JsonParser.parseString(json).getAsJsonObject();
        invalid.getAsJsonObject("species").remove("ravager");
        invalid.getAsJsonObject("species").remove("sniffer");
        assertThrows(IllegalArgumentException.class,()->BondRules.parse(invalid.toString()));
    }

    @Test void serverLimits() {
        var custom=BondRules.parse(json.replace("\"owner_limits\": {}","\"owner_limits\": {\""+player+"\": 0}"));
        assertEquals(0,custom.limitFor(player));
        assertEquals(16,custom.limitFor(UUID.randomUUID()));
        assertThrows(RuntimeException.class,()->BondRules.parse(json.replace("24000,","0,")));
        assertThrows(RuntimeException.class,()->BondRules.parse(json.replace("35,","70,")));
        assertThrows(RuntimeException.class,()->BondRules.parse(json.replace("\"cow\"","\"wither\"")));
        var invalidCalm=com.google.gson.JsonParser.parseString(json).getAsJsonObject();
        invalidCalm.getAsJsonObject("species").getAsJsonObject("spider").addProperty("calm_ticks",0);
        assertThrows(RuntimeException.class,()->BondRules.parse(invalidCalm.toString()));
        assertThrows(RuntimeException.class,()->BondRules.parse(json.replace("\"candidate_limit\": 4","\"candidate_limit\": 20")));
    }
}
