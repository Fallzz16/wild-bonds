package dev.wildbonds.client;

import dev.wildbonds.persistence.Talents;

import dev.wildbonds.network.GuideCard;
import dev.wildbonds.persistence.GrowthCurve;
import dev.wildbonds.persistence.MountBenefits;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.text.OrderedText;
import java.util.ArrayList;
import java.util.List;

final class FieldGuide extends Screen {
    private static final int GOLD=0xffffce72, MINT=0xff9ae8ce, INK=0xffe6efeb;
    private final GuideCard card;
    private record Line(OrderedText text,int color) {}
    private final List<Line> rows=new ArrayList<>();
    private int span,left,top,visible,scroll;
    private static Text word(String key,Object...args) { return Text.translatable("wildbonds.card."+key,args); }

    static void register() {
        ClientPlayNetworking.registerGlobalReceiver(GuideCard.ID,(v,ctx)->{
            var c=ctx.client();
            if (c.currentScreen==null || c.currentScreen instanceof FieldGuide ||
                    c.currentScreen instanceof net.minecraft.client.gui.screen.ChatScreen) c.setScreen(new FieldGuide(v));
        });
    }

    FieldGuide(GuideCard v) { super(v.name()); card=v; }
    @Override public boolean shouldPause() { return false; }

    private void line(Text text,int color) {
        for (var part:textRenderer.wrapLines(text,span-40)) rows.add(new Line(part,color));
    }

    private void section(String label) {
        if (!rows.isEmpty()) rows.add(new Line(OrderedText.EMPTY,0));
        line(word(label),GOLD);
    }

    @Override protected void init() {
        span=Math.min(406,width-18);
        left=(width-span)/2;
        visible=Math.max(4,Math.min(23,(height-96)/11));
        rows.clear();
        if (card.slots()>0) {
            section("actions");
            line(Text.translatable("wildbonds.skill.hint."+card.base(),Text.keybind("key.wildbonds.skill"),
                Text.keybind("key.wildbonds.secondary"),Text.keybind("key.wildbonds.cargo"),Text.keybind("key.wildbonds.land")),MINT);
            line(word("use."+card.base()),INK);
            if (MountBenefits.cooldown(card.base(),1)>0) {
                line(FlightKeys.controls(card.base()),MINT);
                if (!card.base().equals("ghast") && !card.base().equals("phantom"))
                    line(word("band",client.options.sneakKey.getBoundKeyLocalizedText()),GOLD);
            }
            if(card.level()>0) {
                String current=MountBenefits.describe(card.base(),card.level());
                if(!current.isEmpty()) line(Text.literal("Agora • "+current),MINT);
                if(card.level()<5) {
                    String next=MountBenefits.describe(card.base(),card.level()+1);
                    if(!current.equals(next)) line(Text.literal("Nível "+(card.level()+1)+" • "+next),GOLD);
                }
            }
            var talent=Talents.get(card.form());
            if(talent!=null){
                int lv=Math.max(1,card.level());
                var pair=dev.wildbonds.persistence.Lineages.ALL.stream().filter(x->x.id().equals(card.form())).findFirst().orElseThrow();
                var keys=Text.empty();
                if(!dev.wildbonds.persistence.Mutation.basic(card.form()))
                    keys.append(Text.keybind("key.wildbonds.secondary")).append("+");
                line(keys.append(Text.keybind("key.wildbonds.special")).append("  "+talent.name()+" • "+talent.effect()),GOLD);
                for(String parent:List.of(pair.a(),pair.b()))
                    line(Text.translatable("entity.minecraft."+parent).append(" • "+Talents.trait(parent,lv)),INK);
                boolean variant=dev.wildbonds.persistence.Lineages.variant(card.form())!=null;
                line(Text.literal("Nível "+lv+" • "+Talents.stats(lv,false)+(variant?" • épica −3 s":"")),MINT);
                if(lv<5) line(Text.literal("Nível "+(lv+1)+" • "+Talents.stats(lv+1,false)),INK);
                line(Text.literal("Nível 5 • "+talent.mastery()),GOLD);
            }
            if (!card.form().equals(card.base()) && !dev.wildbonds.persistence.Mutation.basic(card.form())) {
                line(Text.empty().append(Text.keybind("key.wildbonds.special")).append("  ")
                    .append(Text.translatable("wildbonds.power."+card.form())),GOLD);
                line(Text.translatable("wildbonds.power.info."+card.form(),Text.keybind("key.wildbonds.skill"),
                    Text.keybind("key.wildbonds.secondary"),DiveKey.label(),client.options.jumpKey.getBoundKeyLocalizedText(),
                    Text.keybind("key.wildbonds.special")),INK);
                if (card.level()>0) {
                    var scale=dev.wildbonds.persistence.PowerScale.at(Math.min(5,card.level()));
                    line(Text.translatable("wildbonds.power.stats",Math.round(scale.strength()*100),scale.cooldown(card.form())/20),MINT);
                }
            }
            if (card.form().equals("ferrabras")) line(word("mech",client.options.useKey.getBoundKeyLocalizedText()),MINT);
            if (card.base().equals("spider")) line(word("line",client.options.jumpKey.getBoundKeyLocalizedText(),
                DiveKey.label(),WallView.key()),MINT);
            if (card.base().equals("dolphin")) line(word("swim",client.options.leftKey.getBoundKeyLocalizedText(),
                client.options.rightKey.getBoundKeyLocalizedText(),WallView.key()),MINT);
        }
        section("care");
        line(card.care(),INK);
        if (!card.progress().getString().isEmpty()) line(card.progress(),MINT);
        if (card.slots()>0) {
            section("training");
            boolean flying=MountBenefits.cooldown(card.base(),1)>0;
            line(word(flying?"train_air":"train",word("food."+card.base()),card.slots()),INK);
            if(!flying || card.base().equals("ghast") || card.base().equals("phantom")) {
            GrowthCurve curve=card.form().equals(card.base()) ? GrowthCurve.NORMAL : GrowthCurve.MUTANT;
            line(word("curve",curve.label(1),curve.label(2),curve.label(3),curve.label(4),curve.label(5)),MINT);
            if (card.level()>0 && card.level()<5)
                line(word("next",card.level()+1,curve.label(card.level()+1)),GOLD);
            }
            if(!flying) line(word("gear"),INK);
        }
        line(word("wheel",CompanionWheel.bound()),MINT);
        visible=Math.min(visible,Math.max(6,rows.size()));
        top=(height-86-visible*11)/2;
        scroll=Math.clamp(scroll,0,Math.max(0,rows.size()-visible));
        int y=top+58+visible*11;
        addDrawableChild(ButtonWidget.builder(Text.translatable("gui.done"),b->close())
            .dimensions(width/2-51,y,102,20).build());
        if (rows.size()>visible) {
            addDrawableChild(ButtonWidget.builder(Text.literal("▲"),b->move(-visible+1))
                .dimensions(width/2-88,y,30,20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("▼"),b->move(visible-1))
                .dimensions(width/2+58,y,30,20).build());
        }
    }
    private void move(int n) { scroll=Math.clamp(scroll+n,0,Math.max(0,rows.size()-visible)); }
    @Override public boolean mouseScrolled(double x,double y,double horizontal,double vertical) {
        move(-3*(int)Math.signum(vertical));
        return true;
    }
    @Override public void renderBackground(DrawContext d,int x,int y,float delta) {}
    @Override public void render(DrawContext d,int x,int y,float delta) {
        int right=left+span, end=top+86+visible*11;
        d.fill(0,0,width,height,0x72041016);
        d.fill(left,top,right,end,0xf809191f);
        d.fill(left,top,right,top+2,MINT);
        d.fill(left+5,top+6,right-5,top+43,0xff163238);
        d.drawTextWithShadow(textRenderer,textRenderer.trimToWidth(title.getString(),span-134),left+14,top+12,GOLD);
        if (card.level()>0) {
            var label=word("level",card.level());
            d.drawTextWithShadow(textRenderer,label,right-14-textRenderer.getWidth(label),top+12,MINT);
            for (int i=0;i<5;i++) d.fill(right-83+i*14,top+26,right-71+i*14,top+29,i<card.level()?GOLD:0xff416269);
        }
        d.drawTextWithShadow(textRenderer,textRenderer.trimToWidth(card.stats().getString(),span-105),left+14,top+28,INK);
        for (int i=0;i<visible && scroll+i<rows.size();i++) {
            Line row=rows.get(scroll+i);
            d.drawTextWithShadow(textRenderer,row.text,left+16,top+50+i*11,row.color);
        }
        if (rows.size()>visible) {
            int y0=top+49, rail=visible*11, h=rail*visible/rows.size();
            int pos=y0+(rail-h)*scroll/(rows.size()-visible);
            d.fill(right-10,y0,right-8,y0+rail,0xff2b4751);
            d.fill(right-10,pos,right-8,pos+h,MINT);
        }
        super.render(d,x,y,delta);
    }
}
