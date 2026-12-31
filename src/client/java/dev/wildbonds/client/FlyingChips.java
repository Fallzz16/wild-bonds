package dev.wildbonds.client;

import java.util.ArrayList;
import net.fabricmc.fabric.api.client.rendering.v1.*;
import net.minecraft.block.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.ParticlesMode;
import net.minecraft.client.render.*;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.*;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;

/** Detritos locais. Sem entidades, colisão de jogo, alterações de bloco ou itens. */
final class FlyingChips {
    private static final ArrayList<FlyingChips> LIVE=new ArrayList<>();
    private final BlockState material;
    private final int life;
    private final float size,spin,phase;
    private int ticks;
    private Vec3d before,position,velocity;

    private FlyingChips(ClientWorld w,BlockState state,Vec3d at,Vec3d speed,float scale){
        material=state;
        position=before=at;
        velocity=speed;
        var random=w.random;
        life=13+random.nextInt(9);
        size=scale*(.62f+.59f*random.nextFloat());
        spin=(.17f+.23f*random.nextFloat())*(random.nextBoolean()?1:-1);
        phase=random.nextFloat()*6.28f;
    }

    static void register(){ WorldRenderEvents.AFTER_ENTITIES.register(FlyingChips::draw); }
    static void clear(){ LIVE.clear(); }
    static void launch(ClientWorld w,BlockState state,Vec3d at,Vec3d speed,float scale){
        var mode=MinecraftClient.getInstance().options.getParticles().getValue();
        int limit=mode==ParticlesMode.ALL?60:mode==ParticlesMode.DECREASED?24:0;
        if(LIVE.size()>=limit || state.hasBlockEntity() || state.getRenderType()!=BlockRenderType.MODEL
            || !state.isFullCube(w,BlockPos.ofFloored(at))) return;
        LIVE.add(new FlyingChips(w,state,at,speed,scale));
    }

    static void tick(ClientWorld w){
        LIVE.removeIf(chip->chip.step(w));
    }

    private boolean step(ClientWorld w){
        if(++ticks>=life) return true;
        before=position;
        var next=position.add(velocity);
        if(!w.isChunkLoaded(BlockPos.ofFloored(next))) return true;
        var hit=w.raycast(new RaycastContext(position,next,RaycastContext.ShapeType.COLLIDER,
                RaycastContext.FluidHandling.NONE,ShapeContext.absent()));
        if(hit.getType()!=HitResult.Type.MISS){
            var v=hit.getPos();
            w.addParticle(new BlockStateParticleEffect(ParticleTypes.BLOCK,material),v.x,v.y+.04,v.z,0,.035,0);
            return true;
        }
        position=next;
        velocity=velocity.multiply(.972).add(0,-.043,0);
        return false;
    }

    private static void draw(WorldRenderContext ctx){
        if(LIVE.isEmpty() || ctx.matrixStack()==null || ctx.consumers()==null) return;
        var mc=MinecraftClient.getInstance();
        var blocks=mc.getBlockRenderManager();
        var stack=ctx.matrixStack();
        float delta=ctx.tickCounter().getTickDelta(false);
        for(var chip:LIVE){
            var pos=chip.before.lerp(chip.position,delta);
            var view=pos.subtract(ctx.camera().getPos());
            if(view.lengthSquared()<.72 || view.lengthSquared()>36*36) continue;
            float age=chip.ticks+delta;
            float scale=chip.size*MathHelper.clamp((chip.life-age)/5f,0,1);
            if(scale<.01f) continue;
            stack.push();
            stack.translate(view.x,view.y,view.z);
            stack.multiply(RotationAxis.POSITIVE_Y.rotation(chip.phase+age*chip.spin));
            stack.multiply(RotationAxis.POSITIVE_X.rotation(age*chip.spin*.73f));
            stack.scale(scale,scale*.72f,scale*.89f);
            stack.translate(-.5,-.5,-.5);
            int light=chip.material.isOf(Blocks.MAGMA_BLOCK)?LightmapTextureManager.MAX_LIGHT_COORDINATE
                :WorldRenderer.getLightmapCoordinates(ctx.world(),BlockPos.ofFloored(pos));
            blocks.renderBlockAsEntity(chip.material,stack,ctx.consumers(),light,OverlayTexture.DEFAULT_UV);
            stack.pop();
        }
    }
}
