package dev.wildbonds.client.mixin;

import net.minecraft.client.model.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ModelPart.Cuboid.class)
public interface CubeFaces {
    @Accessor("sides") ModelPart.Quad[] wildbonds$faces();
    @Mutable @Accessor("sides") void wildbonds$faces(ModelPart.Quad[] sides);
}
