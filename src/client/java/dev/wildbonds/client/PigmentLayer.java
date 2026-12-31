package dev.wildbonds.client;

import java.util.HashMap;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.CoreShaderRegistrationCallback;

import net.minecraft.client.render.*;
import net.minecraft.util.Identifier;

/** Uma camada por textura original. A matiz viaja no vértice e não separa lotes por indivíduo. */
final class PigmentLayer extends RenderLayer {
    private static net.minecraft.client.gl.ShaderProgram shader;
    private static final Map<Identifier,RenderLayer> layers=new HashMap<>();
    private static final RenderPhase.ShaderProgram PROGRAM=new RenderPhase.ShaderProgram(()->shader);

    private PigmentLayer(){
        super("wildbonds_pigment",VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL,
            VertexFormat.DrawMode.QUADS,1536,true,false,()->{},()->{});
    }
    static void register(){
        CoreShaderRegistrationCallback.EVENT.register(ctx->ctx.register(Identifier.of("wildbonds","pigment"),
                VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL,program->shader=program));
    }
    static RenderLayer skin(Identifier id){
        return layers.computeIfAbsent(id,texture->RenderLayer.of("wildbonds_pigment",
            VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL,VertexFormat.DrawMode.QUADS,1536,true,false,
            MultiPhaseParameters.builder().program(PROGRAM).texture(new Texture(texture,false,false))
                .cull(DISABLE_CULLING).lightmap(ENABLE_LIGHTMAP).overlay(ENABLE_OVERLAY_COLOR).build(true)));
    }
}
