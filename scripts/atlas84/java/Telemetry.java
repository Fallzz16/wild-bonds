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
            if(!Audit.ready||Audit.action!=0)return;
            int f=++frame;
            if(f==8)show(c,0);
            if(f==25){verify(c,false,0,0);save(c,"oficina");}
            if(f==28)volume(c,3);
            if(f==42){verify(c,false,0,3);save(c,"bloqueado");}
            if(f==46){c.setScreen(null);Audit.action=1;}
            if(f==52)volume(c,3);
            if(f==69){verify(c,true,0,3);save(c,"receita");}
            if(f==73){c.setScreen(null);Audit.action=2;}
            if(f==80)volume(c,3);
            if(f==96){verify(c,true,1,3);save(c,"genetica");}
            if(f==100){c.setScreen(null);Audit.action=3;}
            if(f==115){verify(c,true,2,7);save(c,"legado");}
            if(f==118)volume(c,6);
            if(f==132){verify(c,true,2,6);save(c,"diario");}
            if(f==135){c.setScreen(null);Audit.action=4;}
            if(f==144)volume(c,8);
            if(f==165){verify(c,true,8,8);save(c,"acervo");}
            if(f==170)show(c,0);
            if(f==188){
                if(!(c.currentScreen instanceof dev.wildbonds.client.AtlasScreen))throw new AssertionError("J");
                System.out.println("LIVROS OK");
                Audit.done=true;
            }
        });
    }
    int frame;
    void volume(MinecraftClient c,int page){
        c.setScreen(null);
        net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.send(new dev.wildbonds.persistence.Atlas.Query(page,"volume",""));
    }
    Object field(Object o,String key)throws ReflectiveOperationException{
        var f=o.getClass().getDeclaredField(key);
        f.setAccessible(true);return f.get(o);
    }
    void verify(MinecraftClient c,boolean atlas,int count,int v){
        try{
            var s=c.currentScreen;
            var log=(net.minecraft.nbt.NbtCompound)field(s,"log");
            int total=0;
            for(int i=1;i<=8;i++)if(dev.wildbonds.persistence.Atlas.learned(log,i))total++;
            boolean locked=!dev.wildbonds.persistence.Atlas.learned(log,v);
            if((boolean)field(s,"workshop")==atlas || total!=count || (int)field(s,"page")!=2 ||
                    (int)field(field(s,"current"),"volume")!=v ||
                    locked!=((List<?>)field(s,"lines")).isEmpty() ||
                    (locked&&((Object[])field(s,"materials")).length!=3))
                throw new AssertionError("Acervo "+v+" total "+total+" atlas "+atlas+" locked "+locked);
            System.out.println("LIVROS "+v+" acervo "+total+" atlas "+atlas);
        }catch(ReflectiveOperationException ex){throw new RuntimeException(ex);}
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
