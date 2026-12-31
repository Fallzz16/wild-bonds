package dev.wildbonds.client;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.wildbonds.mount.SpiderSilk;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.render.*;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.util.math.*;
import org.joml.Matrix4f;

/** Um fio fino e contínuo, no espaço do mundo, com oclusão pelos blocos. */
final class SilkRenderer {
    static void register() { WorldRenderEvents.LAST.register(SilkRenderer::render); }

    private static void render(WorldRenderContext ctx) {
        if (ctx.matrixStack()==null) return;
        var matrix=ctx.matrixStack().peek().getPositionMatrix();
        float delta=ctx.tickCounter().getTickDelta(false);
        Vec3d camera=ctx.camera().getPos();
        BufferBuilder buf=null;
        for (var rider:ctx.world().getPlayers()) {
            if (!(rider.getVehicle() instanceof SpiderEntity m) || m.isInvisible() || m.getFirstPassenger()!=rider) continue;
            Vec3d anchor=SpiderSilk.anchor(m);
            if (anchor==null) continue;
            float yaw=MathHelper.lerpAngleDegrees(delta,m.prevBodyYaw,m.bodyYaw);
            Vec3d a=m.getLerpedPos(delta).add(0,.55*m.getScale(),0).subtract(Vec3d.fromPolar(0,yaw).multiply(.65*m.getScale())).subtract(camera);
            Vec3d b=anchor.subtract(camera);
            Vec3d axis=b.subtract(a);
            if (axis.lengthSquared()<.001 || axis.lengthSquared()>46*46) continue;
            if (buf==null) buf=Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS,VertexFormats.POSITION_COLOR);
            Vec3d guide=Math.abs(axis.normalize().y)>.96 ? new Vec3d(1,0,0) : new Vec3d(0,1,0);
            Vec3d u=axis.crossProduct(guide).normalize().multiply(.017);
            Vec3d v=axis.crossProduct(u).normalize().multiply(.017);
            face(buf,matrix,a,b,u,v,0xfff3faff);
            face(buf,matrix,a,b,v,u.multiply(-1),0xffc3d6e4);
            face(buf,matrix,a,b,u.multiply(-1),v.multiply(-1),0xff9fb5ca);
            face(buf,matrix,a,b,v.multiply(-1),u,0xffe3eef7);
        }
        if (buf!=null) {
            RenderSystem.enableDepthTest();
            RenderSystem.setShader(GameRenderer::getPositionColorProgram);
            BufferRenderer.drawWithGlobalProgram(buf.end());
        }
    }

    private static void face(BufferBuilder b,Matrix4f mat,Vec3d from,Vec3d to,Vec3d u,Vec3d v,int color) {
        vertex(b,mat,from.add(u),color);
        vertex(b,mat,from.add(v),color);
        vertex(b,mat,to.add(v),color);
        vertex(b,mat,to.add(u),color);
    }
    private static void vertex(BufferBuilder b, Matrix4f matrix, Vec3d pos,int color) {
        b.vertex(matrix,(float)pos.x,(float)pos.y,(float)pos.z).color(color);
    }
}
