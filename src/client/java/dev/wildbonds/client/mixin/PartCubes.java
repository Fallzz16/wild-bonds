package dev.wildbonds.client.mixin;

import java.util.List;
import net.minecraft.client.model.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ModelPart.class)
public interface PartCubes {
    @Accessor("children") java.util.Map<String,ModelPart> wildbonds$children();
    @Accessor("cuboids") List<ModelPart.Cuboid> wildbonds$cubes();
}
