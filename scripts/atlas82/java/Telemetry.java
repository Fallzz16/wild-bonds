package dev.wildbonds.lab;
import java.util.*;
import dev.wildbonds.persistence.Audit;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;



public class Telemetry implements ClientModInitializer {

    int ticks; long start; List<Long> samples=new ArrayList<>();
    public void onInitializeClient() {
        ClientTickEvents.START_CLIENT_TICK.register(c -> {
            if (++ticks == 1) {
                org.lwjgl.glfw.GLFW.glfwHideWindow(c.getWindow().getHandle());
                c.options.getViewDistance().setValue(6);
                c.options.getSimulationDistance().setValue(5);
                c.options.getMaxFps().setValue(260); c.options.getEnableVsync().setValue(false);c.getWindow().setVsync(false);
                c.options.getFov().setValue(47);
                c.getWindow().setWindowedSize(1440,810);
                c.options.getGamma().setValue(1.0);
            }
            if (Audit.done || ticks > 1800) { c.scheduleStop(); return; }
            if (c.player == null) {
                if(ticks%20==0 && c.currentScreen!=null) {
                    var screen=c.currentScreen;
                    System.out.println("CROWD SCREEN "+screen.getClass()+" "+screen.getTitle().getString());
                    for(var child:screen.children()) if(child instanceof net.minecraft.client.gui.widget.ButtonWidget button) {
                        String label=button.getMessage().getString();
                        System.out.println("CROWD BUTTON "+label);
                        if(button.active && label.startsWith("Criar c") && label.endsWith(" e carregar") && screen instanceof net.minecraft.client.gui.screen.world.BackupPromptScreen){
                            button.onPress();
                            break;
                        }
                    }
                }
                return;
            }
            if(Audit.stage<32)return;
            int frame=++step;
            if(frame==1)c.options.getFov().setValue(41);
            if(frame==25)show(c,12);
            if(frame==42)save(c,"arvore");
            if(frame==46)kin(c,.42,.80,"Lume");
            if(frame==51)save(c,"filhote");
            if(frame==54)kin(c,.16,.91,"Luna");
            if(frame==58)show(c,2);
            if(frame==77)choose(c,"jaguaranha");
            if(frame==87)save(c,"sombra");
            if(frame==88)choose(c,"fenix");
            if(frame==105)save(c,"asas");
            if(frame==108)show(c,3);
            if(frame==125)save(c,"livros");
            if(frame==130)show(c,6);
            if(frame==150)save(c,"ficha");
            if(frame==155)show(c,16);
            if(frame==177)save(c,"estojo");
            if(frame==180)show(c,2);
            if(frame==195)choose(c,"pegaso");
            if(frame==204)save(c,"pegaso");
            if(frame==219)show(c,6);
            if(frame==240&&c.currentScreen instanceof dev.wildbonds.client.AtlasScreen screen){
                var key=c.player.getUuidAsString();
                try{
                    var field=screen.getClass().getDeclaredField("data");field.setAccessible(true);
                    var n=(net.minecraft.nbt.NbtCompound)field.get(screen);
                    key=n.getList("rows",10).getCompound(0).getString("key");
                }catch(Exception ex){throw new RuntimeException(ex);}
                net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.send(new dev.wildbonds.persistence.Atlas.Query(6,key,"=Registro WB-A01"));
            }
            if(frame==248)show(c,6);
            if(frame==263&&c.currentScreen instanceof dev.wildbonds.client.AtlasScreen screen){
                try{
                    var field=screen.getClass().getDeclaredField("log");field.setAccessible(true);
                    if(!field.get(screen).toString().contains("Registro WB-A01"))throw new IllegalStateException("Nota perdida");
                    System.out.println("ATLAS nota recuperada");
                }catch(Exception ex){throw new RuntimeException(ex);}
            }
            if(frame==270)show(c,2);
            if(frame==284){
                choose(c,"nautilarca");
                var screen=c.currentScreen;
                net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.afterRender(screen).register((s,graphics,x,y,delta)->{
                    if(step<329||Audit.done)return;
                    try{
                        var field=s.getClass().getDeclaredField("first");field.setAccessible(true);
                        var list=s.getClass().getDeclaredField("catalog");list.setAccessible(true);
                        var visible=s.getClass().getDeclaredField("visible");visible.setAccessible(true);
                        int count=((List<?>)list.get(s)).size(),rows=visible.getInt(s);
                        if(cursor>=count){System.out.println("ATLAS miniaturas "+count);Audit.done=true;return;}
                        field.setInt(s,Math.min(count-rows,cursor));
                        cursor+=rows;
                    }catch(Exception ex){throw new RuntimeException(ex);}
                });
            }
            if(frame==293)save(c,"concha");
            String[] marine={"mosassauro","cacharonte","rasgamar","aracnolula"};
            for(int i=0;i<marine.length;i++){
                if(frame==294+8*i)choose(c,marine[i]);
                if(frame==301+8*i)save(c,marine[i]);
            }
            if(frame>560)throw new AssertionError("Miniaturas");
        });
    }
    int step,cursor;
    static void kin(MinecraftClient c,double x,double y,String name){
        try{
            var s=c.currentScreen;
            if(!s.mouseClicked(x*s.width,y*s.height,0))throw new AssertionError("Clique "+name);
            var field=s.getClass().getDeclaredField("current");field.setAccessible(true);
            var entry=field.get(s);
            var get=entry.getClass().getDeclaredMethod("label");get.setAccessible(true);
            if(!name.equals(get.invoke(entry)))throw new AssertionError("Retrato "+name);
            System.out.println("ATLAS árvore "+name);
        }catch(Exception ex){throw new RuntimeException(ex);}
    }
    static void choose(MinecraftClient c,String id){
        try {
            var s=c.currentScreen;var type=s.getClass();
            var field=type.getDeclaredField("catalog");field.setAccessible(true);
            var entries=(List<?>)field.get(s);
            for(var entry:entries){
                var get=entry.getClass().getDeclaredMethod("id");get.setAccessible(true);
                if(!get.invoke(entry).equals(id))continue;
                var sel=type.getDeclaredMethod("select",entry.getClass(),int.class);
                sel.setAccessible(true);sel.invoke(s,entry,0);
                var first=type.getDeclaredField("first");first.setAccessible(true);
                first.setInt(s,Math.max(0,entries.indexOf(entry)-3));
                return;
            }
            throw new IllegalStateException(id);
        }catch(Exception ex){throw new RuntimeException(ex);}
    }
    void show(MinecraftClient c,int page){
        c.setScreen(null);
        net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.send(new dev.wildbonds.persistence.Atlas.Query(page,"",""));
    }
    void save(MinecraftClient c,String id){
        System.out.println("ATLAS "+id+" "+c.currentScreen);
        net.minecraft.client.util.ScreenshotRecorder.saveScreenshot(c.runDirectory,id+".png",c.getFramebuffer(),msg->{});
    }
}
