package dev.wildbonds.client.mixin;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.AnimalModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AnimalModel.class)
public interface AnimalParts {
    @Invoker("getHeadParts") Iterable<ModelPart> wildbonds$heads();
    @Invoker("getBodyParts") Iterable<ModelPart> wildbonds$body();
}
