package dev.wildbonds.client;

import dev.wildbonds.persistence.SharedRide;

import dev.wildbonds.persistence.Talents;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.wildbonds.network.MountAction;
import dev.wildbonds.network.MountAction.*;
import java.util.*;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.*;
import net.fabricmc.fabric.api.client.rendering.v1.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import dev.wildbonds.mount.HarvestPose;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.Registries;
import dev.wildbonds.persistence.GroundMounts;
import dev.wildbonds.persistence.Powers;
import dev.wildbonds.persistence.Mutation;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.*;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

final class MountKeys {
    private static List<Mark> marks = List.of();
    private static int mount, remaining, held;
    private static boolean heldSecondary, specialHeld, punchHeld, diveHeld, jumping;
    private static KeyBinding special;
    private static int jumpDelay;
    private static MobEntity showing;
    private static int until;
    private static KeyBinding key(String name,int code) {
        return KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.wildbonds."+name,code,"key.categories.wildbonds"));
    }
    // O aviso nativo ocupa a faixa inferior. Em telas baixas usamos o topo, após os recibos.
    static int hintY(net.minecraft.client.gui.DrawContext draw,boolean skill) {
        int h=draw.getScaledWindowHeight();
        return (h>=328 ? h-113 : 46)+(skill ? 0 : 16);
    }
    static void register() {
        HarvestDisplay.register();
        var primary = key("skill",GLFW.GLFW_KEY_R);
        var secondary = key("secondary",GLFW.GLFW_KEY_LEFT_ALT);
        special=key("special",GLFW.GLFW_KEY_X);
        var bag = key("cargo",GLFW.GLFW_KEY_B);
        ClientPlayConnectionEvents.DISCONNECT.register((h,c) -> { clear(); showing=null; held=0; HarvestDisplay.reset(); });
        HudRenderCallback.EVENT.register((d,tick) -> {
            var c=MinecraftClient.getInstance();
            if (c.player!=null && showing!=null && !c.options.hudHidden && c.currentScreen==null
                && c.player.getVehicle()==showing && !FerrabrasView.boarding(showing)) display(c,d,showing);
            if (c.options.hudHidden || c.currentScreen!=null || c.player==null || showing==null || FerrabrasView.boarding(showing)
                    || c.player.getVehicle()!=showing || c.player.age>until || Powers.overload(showing)) return;
            String id=Registries.ENTITY_TYPE.getId(showing.getType()).getPath();
            if (Mutation.walking(showing)) {
                if (dev.wildbonds.mount.WallPose.get(showing)!=null) return;
                id="abissal";
            }
            var hint=Text.translatable("wildbonds.skill.hint."+id, primary.getBoundKeyLocalizedText(),
                secondary.getBoundKeyLocalizedText(),bag.getBoundKeyLocalizedText(),Text.keybind("key.wildbonds.land"));
            int w=c.textRenderer.getWidth(hint);
            float scale=Math.min(1f,(d.getScaledWindowWidth()-14f)/Math.max(1,w));
            var matrix=d.getMatrices();
            matrix.push();
            matrix.translate(d.getScaledWindowWidth()/2f,hintY(d,true),0);
            matrix.scale(scale,scale,1);
            d.fill(-w/2-5,-3,w/2+5,11,0xc0112728);
            d.drawCenteredTextWithShadow(c.textRenderer,hint,0,0,0xff9fe5cd);
            matrix.pop();
        });
        ClientTickEvents.END_CLIENT_TICK.register(c -> {
            if (remaining>0 && (--remaining==0 || !riding(c))) clear();
            boolean modified=secondary.isPressed();
            while (secondary.wasPressed()) modified=true;
            MobEntity ridden=c.player!=null && c.player.getVehicle() instanceof MobEntity m &&
                (GroundMounts.saddled(m) || m instanceof net.minecraft.entity.Saddleable s && s.isSaddled()
                    && Set.of("horse","camel","pig","strider").contains(Registries.ENTITY_TYPE.getId(m.getType()).getPath()))
                ? m : null;
            boolean passenger=ridden!=null && SharedRide.guest(ridden,c.player);
            if (passenger) ridden=null;
            if (showing!=ridden) {
                showing=ridden;
                specialHeld=punchHeld=diveHeld=jumping=false;
                jumpDelay=0;
                held=0;
                if (showing!=null) until=c.player.age+160;
            }
            boolean boarding=FerrabrasView.boarding(ridden) || ridden!=null && dev.wildbonds.persistence.MountStep.moving(ridden);
            while (bag.wasPressed()) if (!passenger && !boarding && !Screen.hasControlDown()) send(c,Kind.BAG);
            boolean pressed=false;
            while (primary.wasPressed()) pressed=true;
            boolean cast=false;
            while (special.wasPressed()) cast=true;
            if (cast && c.player!=null && c.currentScreen==null && c.player.isAlive()
                    && c.player.getWorld().getRegistryKey()==dev.wildbonds.persistence.ShellRooms.WORLD) {
                c.player.networkHandler.sendChatCommand("sairconcha");
                cast=false;
            }
            if (cast && ridden!=null && !boarding && c.currentScreen==null && c.isWindowFocused()
                    && c.player.isAlive() && (modified || Powers.special(ridden)==null)
                    && Talents.get(Powers.form(ridden))!=null) {
                send(c,Kind.TALENT);
                cast=false;
            }
            boolean ready=ridden!=null && !boarding && c.currentScreen==null && c.isWindowFocused()
                && c.player.isAlive() && Powers.special(ridden)!=null;
            if (ready) {
                if (cast) {
                    send(c,Kind.SPECIAL);
                    specialHeld=Mutation.of(ridden)==Mutation.CABRANHA;
                }
                if (specialHeld && !special.isPressed()) { send(c,Kind.RELEASE); specialHeld=false; }
                if (Powers.overload(ridden) && !diveHeld && DiveKey.held()) send(c,Kind.SLAM);
                diveHeld=DiveKey.held();
                horse(c,ridden);
            }
            boolean mech=ready && Powers.overload(ridden);
            boolean work=ridden!=null && !boarding && !mech && HarvestPose.controls(c.player,ridden)
                && c.currentScreen==null && c.isWindowFocused() && c.player.isAlive();
            HarvestDisplay.tick(c,work ? ridden : null,modified);
            if (pressed && !boarding && !passenger) {
                send(c, modified ? Kind.SECOND : Kind.MAIN);
                if (mech && !modified) punchHeld=true;
                heldSecondary=modified;
                held=work && (!modified || HarvestPose.of(ridden).heavy()) ? 1 : 0;
            }
            if (punchHeld && ready && !primary.isPressed()) { send(c,Kind.PUNCH_RELEASE); punchHeld=false; }
            // Trocar a combinação durante a coleta exige um novo toque em R.
            if (!work || !primary.isPressed() || modified!=heldSecondary) held=0;
            else if (!pressed && held>0 && ++held>=7 && held%2==1 && HarvestDisplay.canRepeat())
                send(c,heldSecondary ? Kind.REPEAT_SECOND : Kind.REPEAT);
        });
        ClientPlayNetworking.registerGlobalReceiver(Strike.ID,(v,ctx) -> {
            if (ctx.player().getWorld().getEntityById(v.animal()) instanceof MobEntity m) {
                HarvestMotion.hit(m,v);
                if (SharedRide.pilot(m)==ctx.player()) HarvestDisplay.begin(m,v);
            }
        });
        ClientPlayNetworking.registerGlobalReceiver(Contact.ID,(v,ctx) -> {
            if (ctx.player().getVehicle() instanceof MobEntity m && m.getId()==v.animal()) {
                HarvestDisplay.contact(m,v.blows());
                if (heldSecondary && v.blows()==HarvestPose.required(m)) held=0;
            }
        });
        ClientPlayNetworking.registerGlobalReceiver(Receipt.ID,(v,ctx) -> {
            if (ctx.player().getVehicle() instanceof MobEntity m && m.getId()==v.animal())
                HarvestDisplay.receive(m,v);
        });
        ClientPlayNetworking.registerGlobalReceiver(Scan.ID,(v,ctx) -> {
            mount = v.animal();
            remaining = 200;
            marks = v.marks();
        });
        WorldRenderEvents.LAST.register(MountKeys::draw);
    }
    // Os cavalos usam a física nativa controlada pelo piloto, com a janela do poder enviada pelo servidor.
    private static void horse(MinecraftClient c,MobEntity m) {
        if (!(m instanceof net.minecraft.entity.passive.HorseEntity) || Powers.remaining(m)<=0) return;
        var velocity=m.getVelocity();
        boolean jump=c.options.jumpKey.isPressed();
        var form=Mutation.of(m);
        if(form==Mutation.ALTANEIRO||form==Mutation.INFEROCINO){
            float t=Powers.sinceLaunch(m,0);
            if(t>=0 && t<9){
                var drive=Vec3d.fromPolar(0,c.player.getYaw()).multiply((form==Mutation.ALTANEIRO?.92:.72)*(1-.044*t));
                velocity=new Vec3d(drive.x,velocity.y,drive.z);
                m.setVelocity(velocity);
            }
        }
        if (Mutation.of(m)==Mutation.ALTANEIRO) {
            if (jumpDelay>0) jumpDelay--;
            if (jump && !jumping && jumpDelay==0) {
                m.setVelocity(velocity.x,.72,velocity.z);
                jumpDelay=7;
            } else if (velocity.y<0) m.setVelocity(velocity.x,0,velocity.z);
            m.fallDistance=0;
            jumping=jump;
        } else if (Mutation.of(m)==Mutation.INFEROCINO) {
            boolean lava=m.isInLava() || m.getWorld().getFluidState(m.getBlockPos().down()).isIn(net.minecraft.registry.tag.FluidTags.LAVA);
            if (Powers.bursting(m) || lava && c.options.forwardKey.isPressed()) {
                Vec3d dir=Vec3d.fromPolar(0,c.player.getYaw()).multiply(Powers.bursting(m)?1.22:.68);
                velocity=new Vec3d(dir.x,velocity.y,dir.z);
            }
            if (lava) velocity=new Vec3d(velocity.x,m.isInLava()?.25:Math.max(0,velocity.y),velocity.z);
            m.setVelocity(velocity);
        }
    }

    private static void display(MinecraftClient c,net.minecraft.client.gui.DrawContext d,MobEntity m) {
        String id=Powers.special(m);
        var skill=Talents.get(Powers.form(m));
        if(TrailHud.hidden)return;
        if(skill!=null){
            int left=Talents.waitTicks(m);
            var label=Text.empty();
            if(id!=null) label.append(Text.keybind("key.wildbonds.secondary")).append("+");
            label.append(special.getBoundKeyLocalizedText()).append("  "+skill.name());
            if(left>0) label.append(" • "+((left+19)/20)+" s");
            // O ícone reserva 22 px à esquerda e a margem direita ocupa 6 px.
            int cx=d.getScaledWindowWidth()/2+(22-6)/2,half=c.textRenderer.getWidth(label)/2,top=id==null?5:23;
            d.fill(cx-half-22,top-1,cx+half+6,top+15,0xda142d29);
            TrailHud.ring(d,cx-half-13,top+6,left,20*Talents.cooldown(TrailHud.level(m),id!=null),0xffebc57a);
            d.drawCenteredTextWithShadow(c.textRenderer,label,cx,top+3,
                left>0?0xffb1bac1:0xffffde94);
        }
        if (id==null) {
            int ticks=dev.wildbonds.persistence.MountSkills.flightWait(m);
            if(ticks>0 && FlightKeys.riding(c.player)) {
                String species=Registries.ENTITY_TYPE.getId(m.getType()).getPath();
                var label=Text.translatable("wildbonds.skill.name."+species).append(" • "+((ticks+19)/20)+" s");
                d.drawCenteredTextWithShadow(c.textRenderer,label,d.getScaledWindowWidth()/2,8,0xffbdebe2);
            }
            return;
        }
        int active=Powers.remaining(m), wait=Powers.cooldown(m);
        var title=Text.empty().append(special.getBoundKeyLocalizedText()).append("  ").append(Text.translatable("wildbonds.power."+id));
        float charge=Powers.winding(m,0);
        if (charge>0) title.append("  "+Math.round(charge*100)+"%");
        else if (active>0 || wait>0) title.append("  "+((active>0?active:wait)+19)/20+" s");
        int width=c.textRenderer.getWidth(title), x=d.getScaledWindowWidth()/2+(22-6)/2;
        if (id.equals("ferrabras") && c.options.getPerspective().isFirstPerson() && d.getScaledWindowWidth()<385)
            x=d.getScaledWindowWidth()-width/2-10;
        int color=active>0?0xffffbb69:wait>0?0xffb1bac1:0xff8ff3cb;
        d.fill(x-width/2-22,3,x+width/2+6,20,0xda142d29);
          TrailHud.ring(d,x-width/2-13,11,wait,dev.wildbonds.persistence.PowerScale.at(TrailHud.level(m)).cooldown(id),color);
        d.drawCenteredTextWithShadow(c.textRenderer,title,x,8,color);
        if (charge>0) d.fill(x-width/2,18,x-width/2+(int)(width*charge),20,color);
    }

    private static boolean riding(MinecraftClient c) {
        return c.player!=null && c.player.getVehicle()!=null && c.player.getVehicle().getId()==mount;
    }
    private static void clear() { remaining = 0; marks = List.of(); }
    private static void send(MinecraftClient c, Kind action) {
        if (c.player!=null && c.currentScreen==null && c.isWindowFocused() && c.player.isAlive()
                && ClientPlayNetworking.canSend(MountAction.ID))
            ClientPlayNetworking.send(new MountAction(action, HarvestMotion.view(c.player)!=null));
    }

    // Contornos coloridos por trás das paredes. O servidor escolhe os pontos visíveis.
    private static void draw(WorldRenderContext ctx) {
        var c = MinecraftClient.getInstance();
        if (marks.isEmpty() || !riding(c) || c.options.hudHidden || ctx.matrixStack()==null) return;
        Vec3d eye = ctx.camera().getPos();
        var transform = ctx.matrixStack().peek().getPositionMatrix();
        RenderSystem.disableDepthTest();
        RenderSystem.depthMask(false);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        try {
            RenderSystem.setShader(GameRenderer::getPositionColorProgram);
            var buf = Tessellator.getInstance().begin(VertexFormat.DrawMode.DEBUG_LINES,VertexFormats.POSITION_COLOR);
            for (Mark marker : marks) {
                Vec3d p = Vec3d.of(marker.pos()).subtract(eye);
                for (int i=0;i<8;i++) for (int bit=1;bit<=4;bit*=2) {
                    if ((i & bit)!=0) continue;
                    for (int end=0;end<2;end++) {
                        int v = i | end*bit;
                        buf.vertex(transform,(float)p.x+((v&1)==0?.04f:.96f),
                            (float)p.y+((v&2)==0?.04f:.96f),(float)p.z+((v&4)==0?.04f:.96f))
                            .color(marker.color());
                    }
                }
            }
            BufferRenderer.drawWithGlobalProgram(buf.end());
        } finally {
            RenderSystem.disableBlend();
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
        }
    }
}
