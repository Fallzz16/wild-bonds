package dev.wildbonds.client;
import java.util.*;
import java.nio.file.*;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import dev.wildbonds.persistence.*;
import static dev.wildbonds.client.AtlasScreen.*;

public final class TrailHud {
    static boolean hideNames;
    public static boolean hideName(MobEntity mob){return hideNames&&Atlas.companion(mob);}
    static boolean discover=true,click,compact,quiet,hidden,contrast,icons=true,sound=true,animate=true;
    static int scale=100,opacity=90,x=10,y=42;
    static String title="",message="";
    private static long seen=-1;
    static long end;
    static NbtCompound target;
    static NbtCompound mount=new NbtCompound();
    private static long rider=-1;
    static int level(MobEntity m){return mount.getInt("mount")==m.getId()?Math.clamp(mount.getInt("level"),1,5):1;}
    static void ring(DrawContext d,int x,int y,int left,int total,int color){
        double fraction=1-Math.clamp(left/(double)Math.max(1,total),0.0,1.0);
        for(int i=0;i<24;i++){
            double a=i*Math.PI/12;
            int px=x+(int)Math.round(Math.sin(a)*7),py=y-(int)Math.round(Math.cos(a)*7);
            d.fill(px,py,px+2,py+2,i<24*fraction?color:0xff594538);
        }
    }
    static final Path file=FabricLoader.getInstance().getConfigDir().resolve("wildbonds-atlas.properties");
    static void save(){
        var p=new Properties();
        for(var f:TrailHud.class.getDeclaredFields())if(f.getType()==boolean.class||f.getType()==int.class)
            try{p.setProperty(f.getName(),f.get(null).toString());}catch(Exception ignored){}
        try(var out=Files.newOutputStream(file)){p.store(out,"Wild Bonds");}catch(Exception e){dev.wildbonds.core.WildBonds.LOG.warn("Falha ao guardar HUD",e);}
    }
    static void register(){
        if(Files.exists(file))try(var in=Files.newInputStream(file)){
            var p=new Properties();p.load(in);
            for(var f:TrailHud.class.getDeclaredFields())if(p.containsKey(f.getName())){
                if(f.getType()==boolean.class)f.setBoolean(null,Boolean.parseBoolean(p.getProperty(f.getName())));
                if(f.getType()==int.class)f.setInt(null,Integer.parseInt(p.getProperty(f.getName())));
            }
        }catch(Exception ignored){}
        scale=Math.clamp(scale,75,150);opacity=Math.clamp(opacity,40,100);
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.END_CLIENT_TICK.register(c->{
            if(c.player==null||c.currentScreen!=null)return;
            int vehicle=c.player.getVehicle() instanceof MobEntity mob?mob.getId():-1;
            if(vehicle!=rider){
                rider=vehicle;mount=new NbtCompound();
                if(vehicle!=-1&&net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.canSend(Atlas.Query.ID))
                    net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.send(new Atlas.Query(0,"mounted",""));
            }
            if(c.player.age%10!=0||vehicle!=-1)return;
            int id=c.targetedEntity instanceof MobEntity m&&Powers.form(m)!=null?m.getId():-1;
            if(id!=seen&&id!=-1&&net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.canSend(Atlas.Query.ID))
                net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.send(new Atlas.Query(0,"seen",""));
            seen=id;
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler,c)->{target=null;end=0;rider=seen=-1;mount=new NbtCompound();});
        HudRenderCallback.EVENT.register((d,t)->draw(d));
    }
    static void track(NbtCompound n){
        target=target!=null&&target.getString("key").equals(n.getString("key"))?null:n;
        notice("Bússola de vínculo",target==null?"Marcador removido":"Destino salvo • selecione de novo para remover");
    }
    static void notice(String a,String b){title=a;message=b;end=System.currentTimeMillis()+3900;}
    static void draw(DrawContext d){
        var c=MinecraftClient.getInstance();
        if(hidden||c.player==null||c.options.hudHidden||c.currentScreen!=null)return;
        int width=d.getScaledWindowWidth(),height=d.getScaledWindowHeight();
        if(target!=null){
            BlockPos pos=BlockPos.fromLong(target.getLong("pos"));
            String s=target.getString("dim");
            if(c.world.getRegistryKey().getValue().toString().equals(s)){
                double dx=pos.getX()-c.player.getX(),dz=pos.getZ()-c.player.getZ();
                int i=Math.floorMod((int)Math.round((Math.toDegrees(Math.atan2(-dx,dz))-c.player.getYaw())/45),8);
                s="↑↗→↘↓↙←↖".substring(i,i+1)+"  "+(int)Math.hypot(dx,dz)+" m • "+pos.toShortString();
            }
            d.drawCenteredTextWithShadow(c.textRenderer,"Último registro  "+s,width/2,height-72,GOLD);
        }
        long left=end-System.currentTimeMillis();
        if(left>0&&!quiet){
            int a=width-162+(animate?(int)Math.max(0,150-left):0);
            d.fill(a,37,a+158,66,DARK);d.drawBorder(a,37,158,29,BRASS);
            d.drawText(c.textRenderer,title,a+7,42,GOLD,false);
            d.drawText(c.textRenderer,c.textRenderer.trimToWidth(message,145),a+7,53,CREAM,false);
        }
        boolean mounted=c.player.getVehicle() instanceof MobEntity;
        var subject=mounted?c.player.getVehicle():c.targetedEntity;
        if(!(subject instanceof MobEntity m)||!mounted&&CompanionOrders.posture(m)==0&&Powers.form(m)==null)return;
        if(FerrabrasView.boarding(m))return;
        if(!mounted&&NestOverlay.visible())return;
        if(mounted&&RideBars.replaces(m)){
            RideBars.draw(d,c,m);
            if(compact)return;
            var mat=d.getMatrices();mat.push();
            float z=scale/100f;
            mat.translate(Math.clamp(x,0,Math.max(0,width-(int)(126*z))),Math.clamp(y+18,0,Math.max(0,height-(int)(37*z))),0);
            mat.scale(z,z,1);
            d.fill(0,0,126,37,opacity*255/100<<24|0x112724);d.drawBorder(0,0,126,37,BRASS);
            d.drawText(c.textRenderer,c.textRenderer.trimToWidth(m.getName().getString(),115),5,4,GOLD,false);
            String state=m.isTouchingWater()?"Ar "+Math.max(0,c.player.getAir()/20)+" s":!m.isOnGround()?"Y "+m.getBlockY():"Em terra";
            d.drawText(c.textRenderer,state+" • "+Math.round(20*m.getVelocity().horizontalLength())+" m/s",5,15,MINT,false);
            d.drawText(c.textRenderer,mount.getInt("mount")==m.getId()?"Vínculo "+level(m)+" • Carga "+mount.getInt("used")+"/"+mount.getInt("capacity"):"Montaria",5,25,CREAM,false);
            mat.pop();return;
        }
        boolean extra=mounted&&mount.contains("mount")&&mount.getInt("mount")==m.getId();
        int h=compact?25:extra?52:40;
        var mat=d.getMatrices();mat.push();
        float z=scale/100f;
        mat.translate(Math.clamp(x,0,Math.max(0,width-(int)(138*z))),Math.clamp(y,0,Math.max(0,height-(int)(h*z))),0);mat.scale(z,z,1);
        d.fill(0,0,138,h,opacity*255/100<<24|0x112724);d.drawBorder(0,0,138,h,BRASS);
        int start=icons?26:6;
        if(icons){
            var item=net.minecraft.registry.Registries.ITEM.get(net.minecraft.util.Identifier.of("wildbonds",Powers.form(m)+"_spawn_egg"));
            d.drawItem((item==net.minecraft.item.Items.AIR?Atlas.ITEMS[0]:item).getDefaultStack(),5,5);
        }
        d.drawText(c.textRenderer,c.textRenderer.trimToWidth(m.getName().getString(),86-start),start,5,contrast?0xffffffff:GOLD,false);
        d.drawText(c.textRenderer,Math.round(m.getHealth())+"/"+Math.round(m.getMaxHealth()),91,5,CREAM,false);
        float life=Math.clamp(m.getHealth()/Math.max(1,m.getMaxHealth()),0f,1f);
        int tone=life<=.25f?0xffff6858:life<=.5f?0xfff6bd56:contrast?0xff76baff:0xff7dd89d;
        d.fill(start,16,131,20,WOOD);
        d.fill(start,16,start+Math.round((131-start)*life),20,tone);
        if(mounted){
            for(int i=1;i<4;i++){int mark=start+(131-start)*i/4;d.fill(mark,16,mark+1,20,0x990d2421);}
            if(life<=.25f)d.drawBorder(0,0,138,h,(c.player.age/6)%2==0?0xffff6858:0xffd09a55);
            if(m.getAbsorptionAmount()>0)d.fill(start,20,start+Math.round((131-start)*Math.min(1,m.getAbsorptionAmount()/m.getMaxHealth())),22,GOLD);
        }
        if(!compact){
            String info=Family.young(m)?"Filhote":mounted?"Montaria":"Observando";
            if(mounted&&life<=.25f)info="Vida crítica • "+Math.round(life*100)+"%";
            else if(mounted){
                if(m.isTouchingWater())info="Ar "+Math.max(0,c.player.getAir()/20)+" s";
                else if(!m.isOnGround())info="Y "+m.getBlockY();
                info+=" • "+Math.round(m.getVelocity().horizontalLength()*20)+" m/s";
            }else info+=" • "+Math.round(c.player.distanceTo(m))+" m";
            d.drawText(c.textRenderer,info,6,26,MINT,false);
            if(extra)d.drawText(c.textRenderer,"Vínculo "+mount.getInt("level")+"  •  Carga "+mount.getInt("used")+"/"+mount.getInt("capacity"),6,38,CREAM,false);
        }
        mat.pop();
    }
    static class Options extends Screen {
        final Screen parent;
        Options(Screen parent){super(Text.literal("Preferências do Atlas"));this.parent=parent;}
        @Override protected void init(){
            String[] labels={"HUD "+(hidden?"oculto":"visível"),"Modo "+(compact?"compacto":"detalhado"),"Escala "+scale+"%","Opacidade "+opacity+"%","Radial "+(click?"clique":"segurar"),"Ícones "+yn(icons),"Avisos "+yn(!quiet),"Contraste "+yn(contrast),"Som "+yn(sound),"Animação "+yn(animate),"Posição inicial","Nomes "+yn(!hideNames),"Concluir"};
            for(int i=0;i<labels.length;i++){
                int j=i;
                addDrawableChild(ButtonWidget.builder(Text.literal(labels[i]),btn->{
                    switch(j){
                        case 0->hidden=!hidden;case 1->compact=!compact;case 2->scale=scale>=150?75:scale+25;
                        case 3->opacity=opacity>=100?40:opacity+10;case 4->click=!click;case 5->icons=!icons;
                        case 6->quiet=!quiet;case 7->contrast=!contrast;case 8->sound=!sound;case 9->animate=!animate;
                        case 10->{x=10;y=42;} case 11->hideNames=!hideNames; default->{close();return;}
                    }
                    clearAndInit();
                }).dimensions(width/2-142+(i%2)*145,height/2-65+i/2*21,139,19).build());
            }
        }
        String yn(boolean val){return val?"sim":"não";}
        @Override public void close(){save();client.setScreen(parent);}
        @Override public void render(DrawContext d,int mx,int my,float dt){
            super.render(d,mx,my,dt);
            d.drawCenteredTextWithShadow(textRenderer,"Arraste o painel para posicionar o HUD",width/2,height/2-82,GOLD);
            if(mx>=x&&mx<x+138&&my>=y&&my<y+24 && my>=height/2-65 && my<height/2+81)return;
            d.fill(x,y,x+138,y+24,0xce16382f);d.drawBorder(x,y,138,24,BRASS);
            d.drawText(textRenderer,"✦  Wild Bonds    "+x+", "+y,x+6,y+8,CREAM,false);
        }
        @Override public boolean mouseDragged(double mx,double my,int b,double dx,double dy){
            if(b!=0)return false;
            x=Math.clamp((int)mx-69,0,width-138);y=Math.clamp((int)my-12,0,height-24);return true;
        }
    }
}
