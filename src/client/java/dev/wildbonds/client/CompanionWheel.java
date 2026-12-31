package dev.wildbonds.client;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.wildbonds.network.Whistle.*;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.*;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.lwjgl.glfw.GLFW;

final class CompanionWheel extends Screen {
    private static final int GOLD = 0xffffd680;
    private static final int CREAM = 0xfffff1d4;
    private static final int MINT = 0xff94d5c8;
    private static final Action[] SECTORS = {
        Action.CALL, Action.CALL_ALL, Action.FOLLOW, Action.FOLLOW_ALL, Action.GUARD,
        Action.HOME, Action.FREE, Action.STAY_ALL, Action.STAY, Action.LIST, null, null
    };
    private static final double ARC = Math.PI * 2 / SECTORS.length;
    private static KeyBinding key;
    private Preview preview;
    private int refresh;
    private final long opened=System.currentTimeMillis();
    private boolean mounted,baby,held;
    private boolean demo,care,work;
    private static final String[] JOBS={"pescar","coletar","pastar","parar","ponto","patrulhar","limpar_rota","ficar_em_casa","chamar","carinho","alimentar",""};
    private static final String[] JOB_NAMES={"Pescar","Coletar","Pastar","Parar","Ponto","Patrulha","Apagar","Casa","Chamar","Carinho","Petisco","Atlas"};
    private static final String[] ACTIONS={"carinho","alimentar","ponto","patrulhar","limpar_rota","ficar_em_casa","chamar","ficha","dna","guia","ajuda",""};
    private static final String[] NAMES={"Carinho","Petisco","Ponto","Patrulha","Apagar","Casa","Chamar","Ficha","DNA","Guia","Ajuda","Atlas"};
    public static Screen preview(){
        var wheel=new CompanionWheel();
        wheel.demo=true;
        return wheel;
    }
    @Override protected void init(){
        mounted=client.player.hasVehicle();
        work=!mounted&&!demo&&hasAltDown();
        care=work||!mounted&&!demo&&hasControlDown();
        held=dev.wildbonds.persistence.Family.carrying(client.player)!=null;
        baby=held||client.targetedEntity!=null&&dev.wildbonds.persistence.Family.young(client.targetedEntity);
        if(baby){
            int[] books={15,10,12,13,11,6,9,17,18};
            for(int i=0;i<9;i++)icons[i]=dev.wildbonds.persistence.Atlas.ITEMS[books[i]].getDefaultStack();
            icons[0]=Items.RABBIT_HIDE.getDefaultStack();
        }
        icons[11]=dev.wildbonds.persistence.Atlas.ITEMS[18].getDefaultStack();
        if(care){
            var items=new net.minecraft.item.Item[]{Items.POPPY,Items.APPLE,Items.RED_BANNER,Items.COMPASS,Items.SHEARS,
                Items.RED_BED,Items.BELL,Items.NAME_TAG,Items.SPYGLASS,Items.BOOK,Items.PAPER,dev.wildbonds.persistence.Atlas.ITEMS[0]};
            if(work)items=new net.minecraft.item.Item[]{Items.FISHING_ROD,Items.HOPPER,Items.WHEAT,Items.BARRIER,Items.RED_BANNER,Items.COMPASS,Items.SHEARS,
                Items.RED_BED,Items.BELL,Items.POPPY,Items.APPLE,dev.wildbonds.persistence.Atlas.ITEMS[0]};
            for(int i=0;i<items.length;i++)icons[i]=items[i].getDefaultStack();
        }
    }
    private String local(int i){
        if(care&&i>=0)return work?JOB_NAMES[i]:NAMES[i];
        if(baby&&i>=0)return new String[]{held?"Soltar":"Colo","DNA","Pais","Notas","Rastrear","Diário","Ficha","Estrelas","Grupo","Meus","Atlas","Idade"}[i];
        return switch(i){case 9->"Diário";case 10->"Atlas";case 11->mounted?"Carga":baby?"Filhote":"Ficha";default->"";};
    }
    @Override public boolean mouseClicked(double x,double y,int b){
        if(b==0){confirm();return true;}
        if(b==1){close();return true;}
        return false;
    }
    static Text bound() { return key.getBoundKeyLocalizedText(); }
    private final ItemStack[] icons = {
        new ItemStack(Items.GOAT_HORN), new ItemStack(Items.BELL), new ItemStack(Items.LEAD),
        new ItemStack(Items.WHEAT), new ItemStack(Items.SHIELD), new ItemStack(Items.RED_BED),
        new ItemStack(Items.FEATHER), new ItemStack(Items.OAK_FENCE), new ItemStack(Items.REDSTONE_TORCH),
        new ItemStack(dev.wildbonds.persistence.Atlas.ITEMS[6]),new ItemStack(dev.wildbonds.persistence.Atlas.ITEMS[0]),new ItemStack(dev.wildbonds.persistence.Atlas.ITEMS[18])
    };

    private CompanionWheel() { super(Text.translatable("wildbonds.orders.title")); }

    static void register() {
        key = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.wildbonds.orders", GLFW.GLFW_KEY_G, "key.categories.wildbonds"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (key.wasPressed()) {
                if (client.currentScreen == null && client.player != null && client.player.isAlive()
                        && !client.player.isSpectator() && client.isWindowFocused() && key.isPressed()
                        && ClientPlayNetworking.canSend(Request.ID)) client.setScreen(new CompanionWheel());
            }
        });
        ClientPlayNetworking.registerGlobalReceiver(Preview.ID,(v,ctx)->{
            if (ctx.client().currentScreen instanceof CompanionWheel wheel) wheel.preview=v;
        });
        ClientPlayNetworking.registerGlobalReceiver(Roster.ID, (list, ctx) -> {
            var client = ctx.client();
            if (client.currentScreen == null || client.currentScreen instanceof CompanionList)
                client.setScreen(new CompanionList(list));
        });
        ClientPlayNetworking.registerGlobalReceiver(Landing.ID, (offer, ctx) -> {
            var client = ctx.client();
            var camera = client.gameRenderer.getCamera();
            if (client.getCameraEntity() != ctx.player() || !camera.isReady() || !client.isWindowFocused()) return;
            Vec3d toArrival = offer.center().subtract(camera.getPos());
            // Exige que o volume inteiro fique atrás do plano da câmera, inclusive em F5.
            if (toArrival.dotProduct(new Vec3d(camera.getHorizontalPlane())) < -offer.radius() - 1
                    && offer.center().subtract(ctx.player().getEyePos()).dotProduct(ctx.player().getRotationVec(1))
                        < -offer.radius() - 1) {
                ClientPlayNetworking.send(new Hidden(offer.ticket()));
            }
        });
    }

    @Override public boolean shouldPause() { return false; }
    @Override public void renderBackground(DrawContext draw, int x, int y, float delta) {}

    private int radius() { return Math.min(139, Math.min(width / 2 - 4, height / 2 - 15)); }

    private int selection(double x, double y) {
        double dx = x - width / 2, dy = y - height / 2;
        if (Math.hypot(dx, dy) < radius() * .38) return -1;
        return Math.floorMod((int)Math.round(Math.atan2(dx, -dy) / ARC), SECTORS.length);
    }

    private Action selected(int index) {
        if (index < 0||baby||care) return null;
        Action action = SECTORS[index];
        return action == Action.HOME && hasShiftDown() ? Action.SET_HOME : action;
    }

    private void confirm() {
        var window = client.getWindow();
        double x = client.mouse.getX() * width / window.getWidth();
        double y = client.mouse.getY() * height / window.getHeight();
        int index=selection(x,y);
        Action action = selected(index);
        boolean send = client.isWindowFocused() && client.player != null && client.player.isAlive();
        close();
        if(send&&care&&index>=0){
            if(index==11)AtlasScreen.open(0);
            else client.player.networkHandler.sendChatCommand("vinculos "+(work?JOBS:ACTIONS)[index]);
            return;
        }
        if(send&&baby&&index>=0){
            if(index==0)ClientPlayNetworking.send(new dev.wildbonds.persistence.Atlas.Query(0,"carry",""));
            else if(index==5)AtlasScreen.volume(6);
            else AtlasScreen.open(new int[]{0,10,12,13,11,6,9,17,18,6,2,15}[index]);
            return;
        }
        if(send&&index>=9){
            if(index==11&&mounted)ClientPlayNetworking.send(new dev.wildbonds.network.MountAction(dev.wildbonds.network.MountAction.Kind.BAG,false));
            else if(index==9)AtlasScreen.volume(6);
            else AtlasScreen.open(index==10?2:baby?15:9);
            return;
        }
        if(send&&action==Action.SET_HOME){
            client.setScreen(new net.minecraft.client.gui.screen.ConfirmScreen(ok->{
                client.setScreen(null);
                if(ok&&ClientPlayNetworking.canSend(Request.ID))ClientPlayNetworking.send(new Request(Action.SET_HOME,0));
            },Text.literal("Definir este local como lar?"),Text.literal("A posição anterior será substituída.")));
            return;
        }
        if (send && action != null && ClientPlayNetworking.canSend(Request.ID))
            ClientPlayNetworking.send(new Request(action, 0));
    }

    @Override public boolean keyReleased(int code, int scanCode, int modifiers) {
        if (key.matchesKey(code, scanCode)) {
            if(TrailHud.click)return true;
            confirm();
            return true;
        }
        return super.keyReleased(code, scanCode, modifiers);
    }

    @Override public boolean mouseReleased(double x, double y, int button) {
        if (key.matchesMouse(button)) {
            if(TrailHud.click)return true;
            confirm();
            return true;
        }
        return super.mouseReleased(x, y, button);
    }

    @Override public void tick() {
        if(demo)return;
        if (!client.isWindowFocused() || client.player == null || !client.player.isAlive()) { close(); return; }
        if (refresh++%15==0 && ClientPlayNetworking.canSend(Inspect.ID)) ClientPlayNetworking.send(new Inspect());
    }

    @Override public void render(DrawContext draw, int mouseX, int mouseY, float delta) {
        int cx = width / 2, cy = height / 2, radius = radius();
        if(TrailHud.animate)radius=(int)(radius*(.84+.16*Math.min(1,(System.currentTimeMillis()-opened)/135.0)));
        int selected = selection(mouseX, mouseY);
        Action action = selected(selected);
        draw.fill(0, 0, width, height, 0x45060910);
        draw.draw();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(GameRenderer::getPositionColorProgram);
        var buffer = Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        var matrix = draw.getMatrices().peek().getPositionMatrix();
        for (int i = 0; i < SECTORS.length; i++) {
            double start = (i - .5) * ARC, end = start + ARC;
            boolean hot = selected == i;
            band(buffer,matrix,cx,cy,radius*.365,radius*.385,start+.003,end-.003,0xff533b27);
            band(buffer,matrix,cx,cy,radius-7,radius-5,start+.02,end-.02,0xff996333);
            double outer = hot ? radius + 3 : radius;
            band(buffer, matrix, cx, cy, 0, radius * .36, start, end, 0xf0241919);
            band(buffer, matrix, cx, cy, radius * .35, radius * .365, start, end, 0xffcd924c);
            band(buffer, matrix, cx, cy, radius * .39, outer - 2, start + .012, end - .012,
                hot ? 0xfc287264 : 0xef37281f);
            band(buffer, matrix, cx, cy, outer - 2, outer, start + .012, end - .012, hot ? GOLD : 0xffaf794a);
        }
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        RenderSystem.disableBlend();
        for (int i = 0; i < SECTORS.length; i++) {
            double angle = i * ARC;
            int x = cx + (int)Math.round(Math.sin(angle) * radius * .70);
            int y = cy - (int)Math.round(Math.cos(angle) * radius * .70);
            draw.fill(x-10,y-14,x+10,y+5,0x72130d0a);
            draw.drawBorder(x-10,y-14,20,19,i==selected?GOLD:0xff876445);
            var label = i>=9||baby||care?Text.literal(local(i)):Text.translatable(SECTORS[i].key() + ".short");
            draw.drawItem(icons[i], x - 8, y - (radius >= 96 ? 12 : 8));
            if (radius >= 110) draw.drawCenteredTextWithShadow(textRenderer, label, x, y + 7,
                i == selected ? GOLD : CREAM);
        }
        Text caption = selected>=9||(baby||care)&&selected>=0?Text.literal(local(selected)):action == null ? Text.literal(mounted?"Montaria":work?"Trabalhos":care?"Cuidados":baby?"Filhote": "Ctrl / Alt + "+bound().getString()) : Text.translatable(action.key());
        if(work&&selected>=0&&selected<=3)caption=Text.literal(new String[]{"Pesca automática • entregar em funil","Transportar até funil","Limpar pasto","Remover entrega ou parar"}[selected]);
        if (preview!=null && action!=null) {
            Text detail=switch(action) {
                case CALL_ALL,FOLLOW_ALL,STAY_ALL -> Text.translatable("wildbonds.orders.ready",
                    action==Action.CALL_ALL ? preview.call() : action==Action.FOLLOW_ALL ? preview.follow() : preview.stay());
                case HOME,SET_HOME -> preview.home()>=0 ? Text.literal(preview.home()+" m")
                    : Text.translatable("wildbonds.orders."+ (preview.home()==-2?"focus":preview.home()==-1?"unset":"far"));
                default -> null;
            };
            if (detail!=null) caption=caption.copy().append("\n").append(detail.copy().formatted(net.minecraft.util.Formatting.AQUA));
        }
        var lines = textRenderer.wrapLines(caption, Math.max(66, (int)(radius * .60)));
        int widest = lines.stream().mapToInt(textRenderer::getWidth).max().orElse(1);
        float scale = Math.min(1f, radius * .60f / widest);
        var stack = draw.getMatrices();
        stack.push();
        stack.translate(cx, cy, 0);
        stack.scale(scale, scale, 1);
        if(selected<0)draw.drawItem(dev.wildbonds.persistence.Atlas.ITEMS[baby?18:mounted?5:0].getDefaultStack(),-8,-21);
        int lineY = (selected<0?9:1) - lines.size() * 5;
        for (var line : lines) {
            draw.drawCenteredTextWithShadow(textRenderer, line, 0, lineY, action == null ? MINT : GOLD);
            lineY += 10;
        }
        stack.pop();
        String hint = action == Action.HOME || action == Action.SET_HOME ? "home_hint"
            : action == null ? "cancel_hint" : "release_hint";
        draw.drawCenteredTextWithShadow(textRenderer, TrailHud.click||selected>=9?Text.literal("Clique para escolher • centro cancela"):Text.translatable("wildbonds.orders." + hint,
            key.getBoundKeyLocalizedText()), cx, cy + radius + 5, CREAM);
    }

    private static void band(BufferBuilder buffer, Matrix4f matrix, int cx, int cy, double inner,
                             double outer, double start, double end, int color) {
        for (int i = 0; i < 12; i++) {
            double a = start + i * (end - start) / 12, b = start + (i + 1) * (end - start) / 12;
            vertex(buffer, matrix, cx, cy, inner, a, color);
            vertex(buffer, matrix, cx, cy, inner, b, color);
            vertex(buffer, matrix, cx, cy, outer, b, color);
            vertex(buffer, matrix, cx, cy, outer, a, color);
        }
    }

    private static void vertex(BufferBuilder buffer, Matrix4f matrix, int cx, int cy, double radius,
                               double angle, int color) {
        buffer.vertex(matrix, (float)(cx + radius * Math.sin(angle)), (float)(cy - radius * Math.cos(angle)), 0)
            .color(color);
    }
}
