package dev.wildbonds.client;

import dev.wildbonds.network.Cockpit.Entry;
import dev.wildbonds.network.Cockpit.Reading;
import dev.wildbonds.persistence.FerrabrasCabin;
import dev.wildbonds.persistence.Mutation;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.*;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.Perspective;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.*;

/** Só a câmera percorre a entrada. O passageiro já ocupa o encaixe validado pelo servidor. */
public final class FerrabrasView {
    private FerrabrasView() {}
    private static final int CUT=31, END=46;
    private static Entry event;
    private static int expires,start=-1,notice=-1,noticeUntil;
    private static Perspective prior;
    private static MobEntity vehicle;
    private static float facing;
    private static final FerrabrasHud hud=new FerrabrasHud();

    static void register() {
        ClientPlayConnectionEvents.DISCONNECT.register((handler,c)->reset(c));
        ClientPlayNetworking.registerGlobalReceiver(Entry.ID,(v,ctx)->{
            var p=ctx.player();
            if (!v.boarding()) {
                notice=v.id();
                noticeUntil=p.age+12;
            } else {
                event=v;
                expires=p.age+20;
                notice=-1;
            }
        });
        ClientPlayNetworking.registerGlobalReceiver(dev.wildbonds.network.Cockpit.Contacts.ID,(v,ctx)->{
            if (ctx.player().getVehicle() instanceof MobEntity m && m.getId()==v.mount()
                    && Mutation.of(m)==Mutation.FERRABRAS) hud.contacts(v,ctx.player().age);
        });
        ClientPlayNetworking.registerGlobalReceiver(Reading.ID,(v,ctx)->{
            if (ctx.player().getVehicle() instanceof MobEntity m && m.getId()==v.id()
                    && Mutation.of(m)==Mutation.FERRABRAS) hud.read(v,ctx.player().age);
        });
        ClientTickEvents.END_CLIENT_TICK.register(FerrabrasView::tick);
        hud.register();
        HudRenderCallback.EVENT.register((d,ticks)->{
            var c=MinecraftClient.getInstance();
            if (c.player==null || c.world==null || c.getCameraEntity()!=c.player) return;
            if (vehicle==null) {
                if (notice>=0 && c.player.age<=noticeUntil && !c.player.hasVehicle() && !c.player.isSneaking()
                        && c.currentScreen==null && !c.options.hudHidden && c.world.getEntityById(notice) instanceof MobEntity m
                        && !m.hasPassengers() && Mutation.of(m)==Mutation.FERRABRAS && FerrabrasCabin.behind(m,c.player))
                    hud.invite(c,d);
                return;
            }
            if (c.player.getVehicle()!=vehicle || !c.options.getPerspective().isFirstPerson()) return;
            float delta=ticks.getTickDelta(false);
            float t=time(delta);
            if (t>=CUT && !c.options.hudHidden && c.currentScreen==null) hud.draw(c,d,vehicle,delta);
            if (t<END) {
                float black=ease(24,30,t)*(1-ease(35,END,t));
                int alpha=Math.round(255*black);
                if (alpha>0) blackout(d,alpha);
            }
        });
    }

    // O chat e a barra de ação gravam profundidades diferentes. Componha a cortina por último,
    // independente da profundidade de cada elemento, sem alterar a opção de ocultar a interface.
    static void blackout(DrawContext draw,int alpha) {
        draw.draw();
        int w=draw.getScaledWindowWidth(), h=draw.getScaledWindowHeight(), color=alpha<<24;
        var transform=draw.getMatrices().peek().getPositionMatrix();
        var shader=RenderSystem.getShader();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        try {
            RenderSystem.setShader(GameRenderer::getPositionColorProgram);
            var quad=Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS,VertexFormats.POSITION_COLOR);
            quad.vertex(transform,0,0,0).color(color);
            quad.vertex(transform,0,h,0).color(color);
            quad.vertex(transform,w,h,0).color(color);
            quad.vertex(transform,w,0,0).color(color);
            BufferRenderer.drawWithGlobalProgram(quad.end());
        } finally {
            RenderSystem.disableBlend();
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
            RenderSystem.setShader(()->shader);
        }
    }

    private static void reset(MinecraftClient c) {
        if (prior!=null && c.options.getPerspective().isFirstPerson()) c.options.setPerspective(prior);
        prior=null;
        vehicle=null;
        event=null;
        notice=start=-1;
        hud.clear();
    }

    private static void tick(MinecraftClient c) {
        var p=c.player;
        if (p==null || c.world==null || !p.isAlive() || p.isSpectator()) { reset(c); return; }
        if (vehicle!=null && (vehicle!=p.getVehicle() || !vehicle.isAlive() || vehicle.isRemoved())) reset(c);
        if (event!=null && start<0 && p.age>expires) event=null;
        if (!(p.getVehicle() instanceof MobEntity m) || Mutation.of(m)!=Mutation.FERRABRAS
                || m.getFirstPassenger()!=p) return;
        vehicle=m;
        if (event!=null && event.id()==m.getId() && start<0) {
            start=p.age;
            facing=m.bodyYaw;
            prior=c.options.getPerspective();
            if (!prior.isFirstPerson()) c.options.setPerspective(Perspective.FIRST_PERSON);
        }
        if (start>=0 && p.age-start>=END) { event=null; start=-1; }
        if (c.options.getPerspective().isFirstPerson() && time(0)>=CUT) hud.tick(c,m);
    }

    static boolean piloting(Entity rider,MobEntity m) {
        return rider!=null && rider.getVehicle()==m && m.getFirstPassenger()==rider && Mutation.of(m)==Mutation.FERRABRAS;
    }

    private static float time(float delta) {
        var p=MinecraftClient.getInstance().player;
        return start<0 || p==null?END:p.age-start+delta;
    }

    public static boolean outside(Entity rider,MobEntity m,float dt){
        var step=dev.wildbonds.persistence.MountStep.on(rider,m);
        return step!=null && step.phase(m,dt)<16;
    }

    public static boolean boarding(MobEntity m) {
        return m!=null && m==vehicle && event!=null && start>=0 && time(0)<CUT;
    }

    private static float ease(float from,float to,float t) {
        float a=MathHelper.clamp((t-from)/(to-from),0,1);
        return a*a*a*(10+a*(-15+6*a));
    }

    public record View(Vec3d pos,float yaw,float pitch) {}

    public static View camera(Entity player,float delta) {
        if (player!=MinecraftClient.getInstance().player || !boarding(vehicle) || player.getVehicle()!=vehicle) return null;
        float t=time(delta);
        var m=vehicle;
        float scale=m.getScale();
        // O modelo usa 0,75 pixel de tela por pixel da cabine. A abertura fica atrás do torso.
        Vec3d forward=Vec3d.fromPolar(0,facing), right=Vec3d.fromPolar(0,facing+90);
        var base=m.getLerpedPos(delta);
        var rail=base.add(0,1.94*scale,0).subtract(forward.multiply(1.08*scale));
        var seat=base.add(0,1.985*scale,0).subtract(forward.multiply(.455*scale));
        float align=ease(0,17,t), hoist=ease(3,22,t), sit=ease(15,32,t);
        var origin=event.eye();
        var pos=new Vec3d(MathHelper.lerp(align,origin.x,rail.x),MathHelper.lerp(hoist,origin.y,rail.y),
            MathHelper.lerp(align,origin.z,rail.z)).lerp(seat,sit);
        double step=Math.sin(Math.PI*hoist);
        pos=pos.add(right.multiply(.071*step*Math.sin(hoist*2*Math.PI)))
            .add(0,.055*step+.074*Math.sin(sit*Math.PI),0);
        float face=MathHelper.lerpAngleDegrees(ease(0,15,t),event.yaw(),facing);
        double height=seat.y-origin.y;
        float lift=-(float)Math.toDegrees(Math.atan2(height,Math.max(.6,origin.distanceTo(base)*.78)));
        float pitch=MathHelper.lerp(ease(0,9,t),event.pitch(),MathHelper.clamp(lift,-49,15));
        pitch=MathHelper.lerp(ease(8,24,t),pitch,6f)+8*ease(21,30,t);
        return new View(pos,face,pitch);
    }

    static boolean hands(ClientPlayerEntity player,float delta,MatrixStack s,
                         VertexConsumerProvider.Immediate vertices,int light) {
        if (!boarding(vehicle) || player.getVehicle()!=vehicle) return false;
        float t=time(delta);
        if (player.isInvisible() || !(MinecraftClient.getInstance().getEntityRenderDispatcher()
                .getRenderer(player) instanceof PlayerEntityRenderer renderer)) return true;
        // Uma mão alcança a moldura antes da outra. Ambas recuam ao baixar no assento.
        for (int side=-1;side<=1;side+=2) {
            float clock=t-(side>0?0:3.3f);
            float reach=ease(1,11,clock)*(1-ease(17,25,clock));
            if (reach<.001f) continue;
            float pull=ease(10,19,clock);
            s.push();
            s.translate(side*(.207f-.048f*reach),-.54f+.315f*reach-.078f*pull,-.105f);
            s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(side*(8-14*pull)));
            s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-57-20*pull));
            s.scale(.58f,.62f,.59f);
            s.translate(side*.36f,0,0);
            if (side>0) renderer.renderRightArm(s,vertices,light,player);
            else renderer.renderLeftArm(s,vertices,light,player);
            s.pop();
        }
        return true;
    }
}
