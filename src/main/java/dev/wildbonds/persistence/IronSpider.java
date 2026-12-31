package dev.wildbonds.persistence;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

/** Variante de modelo persistente. O vínculo, a sela e o movimento continuam sendo da aranha. */
public final class IronSpider {
    private IronSpider() {}
    static final String ID="aracnogolem";
    private static final AttachmentType<Boolean> MUTANT=AttachmentRegistry.<Boolean>builder()
        .persistent(Codec.BOOL).syncWith(PacketCodecs.BOOL,AttachmentSyncPredicate.all())
        .buildAndRegister(Identifier.of("wildbonds",ID));

    static void register() {}

    public static boolean is(Entity m) {
        return m.getType()==EntityType.SPIDER && m.getAttachedOrElse(MUTANT,false);
    }

    static void mark(MobEntity m) {
        if (m.getType()!=EntityType.SPIDER) throw new IllegalArgumentException("O Aracnogolem requer uma aranha.");
        m.setAttached(MUTANT,true);
        Nursery.size(m,Mutation.adultScale(m));
        m.setCustomName(Text.translatable("entity.wildbonds.aracnogolem"));
    }
}
