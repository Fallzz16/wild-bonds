package dev.wildbonds.persistence;

import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import java.util.List;

/** As ofertas escolhem um épico sem alterar o resultado normal da cruza. */
public enum MarineEpic {
    MOSASSAURO(Mutation.MOSASSAURO, "ravager", Items.HEART_OF_THE_SEA, 3.85, .87f, 0x216469_c0d89dL),
    CACHARONTE(Mutation.CACHARONTE, "polar_bear", Items.ECHO_SHARD, 4.25, .67f, 0x37495e_ced4dbL),
    ARACNOLULA(Mutation.ARACNOLULA, "spider", Items.GLOW_INK_SAC, 3.15, .76f, 0x522746_ed8170L),
    RASGAMAR(Mutation.RASGAMAR, "hoglin", Items.PRISMARINE_CRYSTALS, 3.60, 1.04f, 0x293751_dcc0abL),
    NAUTILARCA(Mutation.NAUTILARCA, "turtle", Items.NAUTILUS_SHELL, 3.50, .62f, 0xbb7441_6ee4cdL);

    public final Mutation form;
    public final Lineages.Cross lineage;
    public final Item offering;
    public final double scale;
    final double originalScale;
    public final float pace;
    final long eggColors;

    MarineEpic(Mutation form, String partner, Item offering, double scale, float pace, long eggColors) {
        this.form = form;
        this.lineage = new Lineages.Cross(form.id, "dolphin", partner, 3, 4, 5);
        this.offering = offering;
        this.originalScale = scale;
        this.scale = scale * (form==Mutation.RASGAMAR || form==Mutation.NAUTILARCA ? 1.15 : .90);
        this.pace = pace;
        this.eggColors = eggColors;
    }

    public static final List<MarineEpic> ALL = List.of(values());

    public static MarineEpic of(Entity entity) {
        var form = Mutation.of(entity);
        for (var epic : ALL) if (epic.form == form) return epic;
        return null;
    }

    public static MarineEpic byId(String id) {
        for (var epic : ALL) if (epic.form.id.equals(id)) return epic;
        return null;
    }

    static MarineEpic forOffering(ItemStack stack) {
        for (var epic : ALL) if (stack.isOf(epic.offering)) return epic;
        return null;
    }

    static Lineages.Cross choose(String reserved, String partner, Lineages.Cross fallback) {
        var epic = byId(reserved);
        return epic != null && epic.lineage.matches("dolphin", partner) ? epic.lineage : fallback;
    }

    public static int cost(Item item) {
        if (item == Items.HEART_OF_THE_SEA) return 1;
        if (item == Items.ECHO_SHARD) return 4;
        if (item == Items.GLOW_INK_SAC) return 32;
        if (item == Items.PRISMARINE_CRYSTALS) return 24;
        return 8;
    }
}
