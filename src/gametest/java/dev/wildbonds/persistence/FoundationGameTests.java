package dev.wildbonds.persistence;

import dev.wildbonds.core.WildBonds;
import dev.wildbonds.profile.*;
import net.fabricmc.fabric.api.gametest.v1.FabricGameTest;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registries;
import net.minecraft.test.GameTest;
import net.minecraft.test.TestContext;
import net.minecraft.util.Identifier;
import java.util.UUID;

public final class FoundationGameTests implements FabricGameTest {
    @GameTest(templateName = FabricGameTest.EMPTY_STRUCTURE)
    public void registryCoverage(TestContext ctx) {
        var profiles = WildBonds.PROFILES.current();
        var report = Catalog.inspect(profiles);
        ctx.assertTrue(report.issues().isEmpty(), report.issues().toString());
        ctx.assertTrue(report.rows().size() == 130, "Registro diferente da base");
        int validated = 0;
        for (var pair : Baseline.TYPES.entrySet()) {
            var id = Identifier.of(pair.getKey());
            ctx.assertTrue(Registries.ENTITY_TYPE.containsId(id), id.toString());
            if (pair.getValue().mob()) {
                var mob = Registries.ENTITY_TYPE.get(id).create(ctx.getWorld());
                ctx.assertTrue(mob instanceof MobEntity, "Não é MobEntity: " + id);
                ctx.assertTrue(WildBonds.storage().read((MobEntity)mob).isEmpty(), "Vínculo automático: " + id);
                validated++;
            }
        }
        ctx.assertTrue(validated == 82, "Cobertura incompleta");
        WildBonds.LOG.info("T01 — 82 instâncias destacadas de MobEntity sem vínculo, 130 tipos verificados");
        ctx.complete();
    }

    @GameTest(templateName = FabricGameTest.EMPTY_STRUCTURE)
    public void vanillaCow(TestContext ctx) {
        var cow = ctx.spawnEntity(EntityType.COW, 1, 1, 1);
        ctx.assertTrue(!cow.isAiDisabled() && !cow.hasPassengers(), "IA ou passageiros alterados");
        ctx.assertTrue(WildBonds.storage().read(cow).isEmpty(), "Estado atribuído sem ação");
        ctx.assertTrue(!cow.writeNbt(new NbtCompound()).toString().contains("wildbonds:bond"), "Gravação indevida");
        ctx.complete();
    }

    @GameTest(templateName = FabricGameTest.EMPTY_STRUCTURE)
    public void storageRoundTrip(TestContext ctx) {
        var world = ctx.getWorld();
        var original = EntityType.COW.create(world);
        var expected = new BondRecord(1, UUID.randomUUID(), UUID.randomUUID(), 17);
        original.setAttached(AttachmentStorage.RECORD, expected);
        var nbt = original.writeNbt(new NbtCompound());
        var restored = EntityType.COW.create(world);
        restored.readNbt(nbt);
        ctx.assertTrue(WildBonds.storage().read(restored).orElseThrow().equals(expected), "NBT não preservado");
        ctx.complete();
    }
}
