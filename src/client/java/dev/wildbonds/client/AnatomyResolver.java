package dev.wildbonds.client;

import dev.wildbonds.persistence.Family;
import dev.wildbonds.persistence.Lineages;
import dev.wildbonds.persistence.Powers;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.Registries;

/** Executado ao criar a trilha, nunca por junta ou por quadro. */
final class AnatomyResolver {
    private AnatomyResolver() {}

    static MotionStyle resolve(MobEntity mob) {
        String base=Registries.ENTITY_TYPE.getId(mob.getType()).getPath();
        String form=Powers.form(mob), accent=base;
        if(form!=null) {
            for(var pair:Lineages.ALL) {
                if(!pair.id().equals(form))continue;
                accent=pair.a().equals(base)?pair.b():pair.a();
                break;
            }
        }
        return new MotionStyle(MotionStyle.Anatomy.of(base),MotionStyle.Anatomy.of(accent),form,
            Family.natural(mob),mob.isBaby() || Family.young(mob));
    }
}
