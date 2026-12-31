package dev.wildbonds.client;

import dev.wildbonds.persistence.CompanionOrders;
import dev.wildbonds.persistence.Flight;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.BatEntity;
import net.minecraft.util.math.MathHelper;

/** Letras no espaço do mundo. O teste de profundidade esconde o sono atrás das paredes. */
public final class SleepLetters {
    private SleepLetters() {}

    public static void after(LivingEntity entity,float delta,MatrixStack s,VertexConsumerProvider buffers,int light) {
        if (entity instanceof MobEntity m) draw(m,CompanionMotion.current(m),delta,s,buffers,light);
    }

    static void draw(MobEntity m,CompanionMotion.Frame f,float delta,MatrixStack s,
                     VertexConsumerProvider buffers,int light) {
        if (f==null || f.sleep<.78f || m.hasPassengers() || m.hasVehicle() || m.isInvisible()
                || !m.isAlive() || m.hurtTime>0 || CompanionOrders.posture(m)!=CompanionOrders.REST) return;
        var client=MinecraftClient.getInstance();
        if (client.player==null || client.options.hudHidden || !client.gameRenderer.getCamera().isReady()) return;
        double range=client.gameRenderer.getCamera().getPos().squaredDistanceTo(m.getPos());
        if (range>32*32) return;
        int seed=Math.floorMod(m.getUuid().hashCode(),997);
        float cycle=(Math.floorMod(m.age+seed,126+seed%56)+delta);
        if (cycle>55) return;
        boolean hanging=m instanceof BatEntity bat && (bat.isRoosting() || Flight.below(m));
        float yaw=MathHelper.lerpAngleDegrees(delta,m.prevBodyYaw,m.bodyYaw)*MathHelper.RADIANS_PER_DEGREE;
        float front=Math.min(1.36f,m.getWidth()*.49f);
        float size=MathHelper.clamp(m.getHeight()*.69f,.56f,1.28f);
        float alpha=AnimalRoutine.smooth((f.sleep-.78f)/.2f)*AnimalRoutine.smooth((float)(1024-range)/400);
        float height=m.getHeight()*(hanging?.13f:switch(f.dream) {
            case CURL, RUMINANT, MANE, HEAVY, SNOUT -> .76f;
            case KNEEL, WEB -> .89f;
            default -> 1.02f;
        });
        // Um mínimo de luz mantém os glifos legíveis à noite.
        light=(light & ~0xf0) | Math.max(light & 0xf0,0x70);
        s.push();
        s.translate(-MathHelper.sin(yaw)*front,height,MathHelper.cos(yaw)*front);
        s.multiply(client.getEntityRenderDispatcher().getRotation());
        for(int i=0;i<3;i++) {
            float u=(cycle-i*8)/39;
            if (u<=0 || u>=1) continue;
            int opacity=Math.round(233*alpha*AnimalRoutine.smooth(u*6)*AnimalRoutine.smooth((1-u)*3.2f));
            if (opacity<5) continue;
            float scale=(.016f+.012f*u)*size;
            s.push();
            s.translate(f.side*size*(.18+.27*u+.058*MathHelper.sin(u*7+i*.46f)),
                size*(.09+.83*u),0);
            s.scale(scale,-scale,scale);
            client.textRenderer.draw("z",-2,-4,opacity<<24|0xd6efff,true,s.peek().getPositionMatrix(),
                buffers,TextRenderer.TextLayerType.NORMAL,0,light);
            s.pop();
        }
        s.pop();
    }
}
