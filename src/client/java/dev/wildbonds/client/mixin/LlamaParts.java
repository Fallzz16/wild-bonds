package dev.wildbonds.client.mixin;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.LlamaEntityModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LlamaEntityModel.class)
public interface LlamaParts {
    @Accessor("head") ModelPart wildbonds$head();
    @Accessor("body") ModelPart wildbonds$body();
    @Accessor("rightHindLeg") ModelPart wildbonds$rightHind();
    @Accessor("leftHindLeg") ModelPart wildbonds$leftHind();
    @Accessor("rightFrontLeg") ModelPart wildbonds$rightFront();
    @Accessor("leftFrontLeg") ModelPart wildbonds$leftFront();
}
