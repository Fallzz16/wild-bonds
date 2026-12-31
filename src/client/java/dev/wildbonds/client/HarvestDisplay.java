package dev.wildbonds.client;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.wildbonds.mount.HarvestPose;
import dev.wildbonds.network.MountAction.*;
import dev.wildbonds.persistence.HarvestPlan;
import java.util.*;
import net.fabricmc.fabric.api.client.rendering.v1.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;

/** O contorno é local e respeita a profundidade. Só o recibo do servidor alimenta o resumo. */
final class HarvestDisplay {
    private static MobEntity mount;
    private static HarvestPlan preview, locked;
    private static int blows, completedUntil;
    private static boolean lockedSecondary;
    private static int last=-100, excess, impact=-100, blocks;
    private static final int[] until=new int[2], duration=new int[2];
    private static final Map<Identifier,Integer> totals=new LinkedHashMap<>();
    private static boolean secondary;
    private static Text summary=Text.empty();

    static void register() {
        WorldRenderEvents.LAST.register(HarvestDisplay::outline);
        HudRenderCallback.EVENT.register((draw,tick)->hud(draw,tick.getTickDelta(false)));
    }

    static void reset() {
        mount=null;
        preview=locked=null;
        blows=completedUntil=0;
        last=impact=-100;
        Arrays.fill(until,0);
        totals.clear();
        excess=blocks=0;
        summary=Text.empty();
    }

    static void tick(MinecraftClient c,MobEntity m,boolean alt) {
        if (m!=mount) { reset(); mount=m; }
        if (m==null) return;
        var type=HarvestPose.of(m);
        secondary=alt && (type==HarvestPose.PIG || type==HarvestPose.RAVAGER || type==HarvestPose.GOLEM);
        boolean eyes=HarvestMotion.view(c.player)!=null;
        if (blows==HarvestPose.required(mount) && m.age>=completedUntil) blows=0;
        preview=locked!=null && lockedSecondary==secondary && locked.stillAimed(c.player,m,eyes)
            ? locked : HarvestPlan.select(c.player,m,secondary,eyes);
    }

    static boolean canRepeat() {
        if (mount==null || preview==null) return false;
        if (secondary && (!lockedSecondary || blows<1 || blows>=HarvestPose.required(mount))) return false;
        return mount.age>=until[secondary?1:0]-1;
    }

    static void begin(MobEntity m,Strike hit) {
        if (m!=mount) { reset(); mount=m; }
        int slot=hit.secondary()?1:0;
        if (HarvestPose.of(m).heavy() || hit.delay()==HarvestPose.LIGHT_INTERVAL) {
            lockedSecondary=hit.secondary();
            locked=secondary==lockedSecondary ? preview : null;
            until[1-slot]=0;
        }
        duration[slot]=Math.clamp(hit.delay(),1,220);
        until[slot]=m.age+duration[slot];
    }

    static void contact(MobEntity m,int count) {
        if (m!=mount || count>HarvestPose.required(mount)) return;
        blows=count;
        if (count==0 || count==HarvestPose.required(mount)) locked=null;
        if (count==HarvestPose.required(mount)) completedUntil=m.age+8;
        if (count>0) impact=m.age;
    }

    static void receive(MobEntity m,Receipt receipt) {
        if (m!=mount) { reset(); mount=m; }
        if (m.age-last>38) { totals.clear(); excess=blocks=0; }
        last=impact=m.age;
        blocks+=receipt.changed();
        excess+=receipt.excess();
        for (var gain:receipt.gains()) totals.merge(gain.item(),gain.count(),Integer::sum);
        var line=Text.empty();
        int n=0;
        for (var e:totals.entrySet()) {
            if (n++>0) line.append("   ");
            if (n>3) { line.append(Text.translatable("wildbonds.work.more",totals.size()-3)); break; }
            line.append("+"+e.getValue()+" ").append(Registries.ITEM.get(e.getKey()).getName());
        }
        if (totals.isEmpty()) line.append(Text.translatable("wildbonds.skill.collect",blocks));
        summary=line;
    }

    static float kick(MobEntity m,float delta) {
        if (m!=mount) return 0;
        float t=(m.age-impact+delta)/3f;
        if (t<0 || t>=1) return 0;
        float power=switch(HarvestPose.of(m)) {
            case RAVAGER -> .84f;
            case GOLEM -> .38f;
            case HOGLIN,CAMEL -> .52f;
            case PANDA -> .36f;
            default -> .23f;
        };
        return power*(float)Math.sin(t*Math.PI*2)*(1-t);
    }

    private static boolean visible(MinecraftClient c) {
        return mount!=null && c.player!=null && c.player.getVehicle()==mount && c.currentScreen==null
            && !c.options.hudHidden && HarvestPose.controls(c.player,mount);
    }

    private static void hud(DrawContext d,float delta) {
        var c=MinecraftClient.getInstance();
        if (!visible(c)) return;
        int mid=d.getScaledWindowWidth()/2,y=d.getScaledWindowHeight()/2+16;
        int slot=secondary ? 1 : 0;
        if (until[slot]<=mount.age) slot=1-slot;
        float remaining=until[slot]-mount.age-delta;
        if (remaining>0) {
            int filled=Math.round(46*(1-remaining/duration[slot]));
            d.fill(mid-24,y-1,mid+24,y+3,0xbf0a171b);
            d.fill(mid-23,y,mid-23+filled,y+2,slot==1?0xffffc46f:0xff7ff1cf);
        }
        if (preview!=null && preview.tunnel()!=null) {
            var tunnel=preview.tunnel();
            var size=Text.translatable("wildbonds.work.tunnel",tunnel.width(),tunnel.height(),tunnel.depth());
            d.drawCenteredTextWithShadow(c.textRenderer,size,mid,y+6,secondary?0xffffc46f:0xff9ae4d1);
        }
        if ((preview!=null && preview.breaksBlocks()) || blows>0) {
            boolean done=blows==HarvestPose.required(mount);
            int n=done || (lockedSecondary==secondary && (locked==null || preview==locked)) ? blows : 0;
            int row=y+(preview!=null && preview.tunnel()!=null ? 18 : 6);
            var counter=Text.translatable("wildbonds.work.blows",n,HarvestPose.required(mount));
            d.drawCenteredTextWithShadow(c.textRenderer,counter,mid,row,
                done ? 0xff99f5b9 : n>0 ? 0xffffd487 : 0xffeeeeee);
        }
        if (mount.age-last>38) return;
        label(d,c,summary,7,0xffb2f5db);
        if (excess>0) label(d,c,Text.translatable("wildbonds.work.full",excess),22,0xffffc67a);
    }

    private static void label(DrawContext d,MinecraftClient c,Text text,int y,int color) {
        int width=c.textRenderer.getWidth(text);
        float scale=Math.min(1f,(d.getScaledWindowWidth()-18f)/Math.max(1,width));
        var matrices=d.getMatrices();
        matrices.push();
        matrices.translate(d.getScaledWindowWidth()/2f,y,0);
        matrices.scale(scale,scale,1f);
        d.fill(-width/2-5,-3,width/2+5,10,0xc0112526);
        d.drawCenteredTextWithShadow(c.textRenderer,text,0,0,color);
        matrices.pop();
    }

    private static void outline(WorldRenderContext ctx) {
        var c=MinecraftClient.getInstance();
        if (preview==null || ctx.matrixStack()==null || !visible(c)) return;
        var matrix=ctx.matrixStack().peek().getPositionMatrix();
        var camera=ctx.camera().getPos();
        BufferBuilder lines=null;
        for (var cell:preview.cells()) {
            var pos=cell.pos();
            if (!ctx.world().isChunkLoaded(pos) || ctx.world().getBlockState(pos)!=cell.state()) continue;
            if (lines==null) lines=Tessellator.getInstance().begin(VertexFormat.DrawMode.DEBUG_LINES,VertexFormats.POSITION_COLOR);
            var shape=cell.state().getOutlineShape(ctx.world(),pos);
            var box=(shape.isEmpty()?new Box(pos):shape.getBoundingBox().offset(pos)).expand(.003).offset(camera.negate());
            int color=secondary ? 0xd5ffc168 : pos.equals(preview.center()) ? 0xeffff5c9 : 0xb96cebc4;
            for (int i=0;i<8;i++) for (int bit=1;bit<=4;bit*=2) {
                if ((i&bit)!=0) continue;
                for (int end=0;end<=1;end++) {
                    int v=i|end*bit;
                    lines.vertex(matrix,(float)((v&1)==0?box.minX:box.maxX),(float)((v&2)==0?box.minY:box.maxY),
                        (float)((v&4)==0?box.minZ:box.maxZ)).color(color);
                }
            }
        }
        if (lines==null) return;
        RenderSystem.enableDepthTest();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthMask(false);
        try {
            RenderSystem.setShader(GameRenderer::getPositionColorProgram);
            BufferRenderer.drawWithGlobalProgram(lines.end());
        } finally {
            RenderSystem.depthMask(true);
            RenderSystem.disableBlend();
        }
    }
}
