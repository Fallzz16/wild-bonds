package dev.wildbonds.client;

import dev.wildbonds.network.Whistle;
import dev.wildbonds.network.Whistle.*;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

final class CompanionList extends Screen {
    private final Roster roster;
    private final int pages;

    CompanionList(Roster roster) {
        super(Text.translatable(Action.LIST.key()));
        this.roster = roster;
        this.pages = Math.max(1, (roster.total() + Whistle.PAGE_SIZE - 1) / Whistle.PAGE_SIZE);
    }

    private static Text label(String key, Object... args) {
        return Text.translatable("wildbonds.orders." + key, args);
    }

    private int rowHeight() { return Math.min(38, (height - 60) / Whistle.PAGE_SIZE); }
    private int top() { return (height - rowHeight() * Whistle.PAGE_SIZE - 56) / 2; }

    @Override protected void init() {
        int x = width / 2;
        int y = height - top() - 26;
        addDrawableChild(ButtonWidget.builder(label("prev"), b -> page(-1))
            .dimensions(x - 128, y, 78, 20).build()).active = roster.page() > 0;
        addDrawableChild(ButtonWidget.builder(Text.translatable("gui.done"), b -> close())
            .dimensions(x - 43, y, 86, 20).build());
        addDrawableChild(ButtonWidget.builder(label("next"), b -> page(1))
            .dimensions(x + 50, y, 78, 20).build()).active = roster.page() + 1 < pages;
    }

    private void page(int offset) {
        if (ClientPlayNetworking.canSend(Request.ID))
            ClientPlayNetworking.send(new Request(Action.LIST, roster.page() + offset));
    }

    @Override public boolean shouldPause() { return false; }
    @Override public void renderBackground(DrawContext draw, int x, int y, float delta) {}

    private void line(DrawContext draw, Text text, int x, int y, int size, int color) {
        draw.drawTextWithShadow(textRenderer, textRenderer.trimToWidth(text.getString(), size), x, y, color);
    }

    @Override public void render(DrawContext draw, int mouseX, int mouseY, float delta) {
        int span = Math.min(380, width - 12), left = (width - span) / 2, right = left + span;
        int top = top(), y = top + 24;
        draw.fill(0, 0, width, height, 0x7304090c);
        draw.fill(left, top, right, height - top, 0xf20a1c22);
        draw.fill(left, top, right, top + 2, 0xff83c5b3);
        line(draw, title.copy().append("  ·  " + roster.total()), left + 10, top + 9, span - 98, 0xffffd680);
        Text page = label("page", roster.page() + 1, pages);
        draw.drawTextWithShadow(textRenderer, page, right - textRenderer.getWidth(page) - 10, top + 9, 0xff94d5c8);
        if (roster.rows().isEmpty())
            draw.drawCenteredTextWithShadow(textRenderer, label("empty"), width / 2, height / 2, 0xfffff1d4);
        for (Row row : roster.rows()) {
            boolean saved = row.mode().equals("offline");
            int accent = saved ? 0xffc9bda7 : 0xff94d5c8;
            draw.fill(left + 5, y, right - 5, y + rowHeight() - 2, 0xff132e34);
            draw.fill(left + 5, y, left + 7, y + rowHeight() - 2, accent);
            Text state = label("mode." + row.mode());
            int stateX = right - 11 - textRenderer.getWidth(state);
            int baseline = y + (rowHeight() - 29) / 2;
            line(draw, row.name(), left + 12, baseline, stateX - left - 18, 0xfffff1d4);
            draw.drawTextWithShadow(textRenderer, state, stateX, baseline, accent);
            Text stats = row.health() < 0 ? label("unknown") : label("stats",
                (int)Math.ceil(row.health()), (int)Math.ceil(row.max()),
                row.level() > 0 ? label("level", row.level()) : label("native"));
            line(draw, stats, left + 12, baseline + 10, span - 24, 0xffedd7ac);
            Text world = switch (row.dimension()) {
                case "minecraft:overworld" -> label("overworld");
                case "minecraft:the_nether" -> Text.literal("Nether");
                case "minecraft:the_end" -> Text.literal("End");
                default -> Text.literal(row.dimension());
            };
            line(draw, label("where", row.pos().toShortString(), world), left + 12,
                baseline + 20, span - 24, accent);
            y += rowHeight();
        }
        super.render(draw, mouseX, mouseY, delta);
    }
}
