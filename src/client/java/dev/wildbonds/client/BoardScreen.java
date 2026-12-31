package dev.wildbonds.client;

import dev.wildbonds.persistence.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.*;
import net.minecraft.util.math.*;
import org.joml.Quaternionf;

/** A mesma leitura de ficha do Atlas em uma folha única, sem navegar pela biblioteca. */
public final class BoardScreen extends AtlasScreen {
    private final boolean ledger;
    private long start,exit;
    private boolean list,details;
    private int maxScroll,absentTicks;
    private static final int[] MODES={0,1,5,3,4};
    private static final String[] TABS={"Geral","DNA","Vida","Guia","Notas"};
    BoardScreen(NbtCompound n){
        super(n);ledger=n.getBoolean("ledger");page=1;tab=0;mask=false;
    }
    @Override protected void init(){
        super.init();
        int w=Math.min(width-22,440),h=Math.min(height-34,272);
        l=(width-w)/2;r=l+w;t=(height-h)/2+4;b=t+h;
        fold=l+Math.min(162,w*37/100);visible=Math.max(1,(h-84)/19);
        search.setVisible(false);note.setVisible(false);
        if(current==null&&!animals.isEmpty())current=animals.getFirst();
        select(current,tab);
        if(start==0){start=Util.getMeasuringTimeMs();sound(true);}
    }
    private void sound(boolean up){
        if(TrailHud.sound)client.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.ITEM_BOOK_PAGE_TURN,up?1.08f:.79f));
    }
    private float lift(){
        if(!TrailHud.animate)return exit==0?1:0;
        long now=Util.getMeasuringTimeMs();
        float x=MathHelper.clamp(exit==0?(now-start)/365f:1-(now-exit)/246f,0,1);
        return x*x*(3-2*x);
    }
    @Override public void removed(){
        super.removed();
        if(client.getNetworkHandler()!=null&&net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.canSend(Atlas.Query.ID))
            net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.send(new Atlas.Query(18,"lower",""));
    }
    public static void pose(net.minecraft.entity.player.PlayerEntity p,net.minecraft.client.render.entity.model.PlayerEntityModel<?> model,float time){
        long stamp=p.getAttachedOrElse(Atlas.READING,0L);
        if(stamp==0||!p.isAlive()||p.isSwimming()||p.isFallFlying())return;
        boolean main=p.getMainHandStack().isOf(Atlas.ITEMS[18])||p.getMainHandStack().isOf(Atlas.LEDGER);
        if(!main&&!p.getOffHandStack().isOf(Atlas.ITEMS[18])&&!p.getOffHandStack().isOf(Atlas.LEDGER))return;
        float age=p.getWorld().getTime()+1-Math.abs(stamp)+MathHelper.clamp(time-p.age,0,1);
        if(age>12000||age<0)return;
        float k=MathHelper.clamp(stamp>0?age/7:1-age/5,0,1);
        k=k*k*(3-2*k);
        var c=MinecraftClient.getInstance();
        if(p==c.player)k=c.currentScreen instanceof BoardScreen board?board.lift():0;
        if(k==0)return;
        float side=(main?p.getMainArm():p.getMainArm().getOpposite())==Arm.RIGHT?1:-1;
        float breath=.018f*MathHelper.sin(time*.14f);
        model.head.pitch=MathHelper.lerp(k,model.head.pitch,.44f+breath);
        model.head.yaw=MathHelper.lerp(k,model.head.yaw,-.09f*side);
        model.hat.copyTransform(model.head);
        model.leftArm.pitch=MathHelper.lerp(k,model.leftArm.pitch,(side<0?-1.28f:-1.14f)+breath);
        model.rightArm.pitch=MathHelper.lerp(k,model.rightArm.pitch,(side>0?-1.28f:-1.14f)+breath);
        model.leftArm.yaw=MathHelper.lerp(k,model.leftArm.yaw,.34f);
        model.rightArm.yaw=MathHelper.lerp(k,model.rightArm.yaw,-.34f);
        model.leftSleeve.copyTransform(model.leftArm);model.rightSleeve.copyTransform(model.rightArm);
    }
    @Override public void close(){
        if(exit==0){exit=Util.getMeasuringTimeMs()-Math.round((1-lift())*246);sound(false);}
    }
    @Override public void tick(){
        if(exit!=0&&lift()<=0){super.close();return;}
        if(client.player==null||!client.player.isAlive()){close();return;}
        // A atualização do inventário pode vir um pacote depois da ficha.
        boolean held=client.player.isHolding(ledger?Atlas.LEDGER:Atlas.ITEMS[18]);
        if(!held&&!ledger)for(int i=9;i<18;i++)held|=client.player.isHolding(Atlas.ITEMS[i]);
        if(held)absentTicks=0;else if(++absentTicks>=5)close();
    }
    @Override void select(Entry e,int mode){
        details=false;super.select(e,mode);zoom=1.10f;search.setVisible(false);note.setVisible(false);
    }
    @Override void add(String s){
        for(String part:s.split("\n"))for(var line:textRenderer.getTextHandler().wrapLines(part,Math.max(30,(int)((r-fold-28)/fontScale())),net.minecraft.text.Style.EMPTY))lines.add(line.getString());
    }
    @Override public boolean mouseClicked(double x,double y,int key){
        if(exit!=0||lift()<1)return true;
        if(key==1){close();return true;}
        for(var hot:buttons)if(x>=hot.x()&&x<hot.x()+hot.w()&&y>=hot.y()&&y<hot.y()+hot.h()){
            flip();hot.run().run();return true;
        }
        drag=x>l&&x<fold&&y>t+30&&y<b-40&&!list;
        return true;
    }
    @Override public boolean mouseScrolled(double x,double y,double h,double amount){
        int step=amount>0?-1:1;
        if(list&&x<fold)first=Math.clamp(first+step,0,Math.max(0,animals.size()-visible));
        else scroll=Math.clamp(scroll+step*2,0,maxScroll);
        return true;
    }
    @Override public boolean keyPressed(int code,int scan,int mods){
        if(code==256||client.options.inventoryKey.matchesKey(code,scan)){close();return true;}
        if(code==264||code==265){scroll=Math.clamp(scroll+(code==264?1:-1),0,maxScroll);return true;}
        return super.keyPressed(code,scan,mods);
    }
    private float fontScale(){
        if(r-l<390||b-t<235)return 1;
        // Um pixel físico a mais por pixel da fonte, sem fracionar os traços.
        double gui=client.getWindow().getScaleFactor();
        return gui>=3?(float)((gui+1)/gui):1.2f;
    }
    private void print(String value,int x,int y,int width,int color,float scale){
        var matrices=d.getMatrices();
        matrices.push();matrices.translate(x,y,0);matrices.scale(scale,scale,1);
        text(value,0,0,(int)(width/scale+.01f),color);
        matrices.pop();
    }
    private void field(String value,int x,int y,int width,int color){
        float scale=fontScale();
        if(textRenderer.getWidth(value)*scale>width)scale=1;
        print(value,x,y,width,color,scale);
    }
    @Override void button(int x,int y,int w,String label,boolean on,Runnable run){
        boolean tabRow=y==t+31,more=y==b-36;
        if(!tabRow&&!more){super.button(x,y,w,label,on,run);return;}
        int h=more?19:18;
        boolean hot=over(x,y,w,h);
        int fill=on?TEAL:hot?0xffdcb478:more?0xffe4c48c:0xffecd6ab;
        d.fill(x,y,x+w,y+h,fill);
        d.fill(x,y+h-1,x+w,y+h,on?BRASS:0xffbe9965);
        int len=textRenderer.getWidth(label);
        float scale=len*fontScale()<=w-4?fontScale():1;
        print(label,x+Math.round((w-len*scale)/2),y+Math.round((h-8*scale)/2),w-3,on?CREAM:INK,scale);
        hit(x,y,w,h,run);
    }
    private void meter(int x,int y,int w,String label,String value,float ratio,int color){
        int length=(int)Math.ceil(textRenderer.getWidth(value)*fontScale());
        field(label,x,y,w-length-3,WOOD);
        field(value,x+w-length,y,length,TEAL);
        d.fill(x,y+13,x+w,y+17,0xffdfcba3);
        d.fill(x,y+13,x+Math.round(w*MathHelper.clamp(ratio,0,1)),y+17,color);
    }
    private void summary(NbtCompound n,int a,int right){
        int left=a+5,end=right-4,w=end-left;
        int top=t+60;
        String sex=n.getString("sex");
        String subtitle=(sex.isBlank()?"":sex+"  ·  ")+(n.getBoolean("baby")?"Filhote":"Adulto");
        if(n.getInt("gen")>0)subtitle+="  ·  G"+n.getInt("gen");
        field(name(current.id()),left,top,w,TEAL);
        field(subtitle,left,top+16,w,WOOD);
        d.fill(left,top+34,end,top+35,0xffdec494);
        var life=n.getCompound("life");
        String favorite="";
        var id=Identifier.tryParse(n.getString("favorite"));
        if(id!=null)favorite=net.minecraft.registry.Registries.ITEM.get(id).getName().getString();
        String[] labels={"Afinidade","Pelagem","Traço","Petisco"};
        String[] values={n.contains("level")?"Nível "+n.getInt("level"):"",n.getString("coat"),life.getString("trait"),favorite};
        int start=top+39,space=b-43-start;
        int column=left+w*45/100;
        for(int i=0;i<4;i++){
            int row=start+i*space/4, next=start+(i+1)*space/4;
            int y=(row+next-Math.round(8*fontScale()))/2;
            if(i>0)d.fill(left,row,end,row+1,0x46c39c68);
            int tip=column-(fontScale()>1?9:6),mid=(row+next)/2;
            field(labels[i],left+2,y,tip-left-13,WOOD);
            int ink=0xffa16b32;
            d.fill(tip-8,mid,tip+1,mid+1,ink);
            for(int k=1;k<=3;k++){
                d.fill(tip-k,mid-k,tip-k+1,mid-k+1,ink);
                d.fill(tip-k,mid+k,tip-k+1,mid+k+1,ink);
            }
            field(values[i].isBlank()?"—":values[i],column,y,end-column,TEAL);
        }
        button(left,b-36,w,"Ver detalhes",false,()->{details=true;scroll=0;});
    }
    private void frame(int mid){
        int edge=ledger?0xff141329:0xff361f1a,wood=ledger?0xff433e65:0xff9c5733;
        d.fill(l-3,t-2,r+3,b+6,edge);d.fill(l-1,t,r+1,b+4,wood);
        d.drawBorder(l,t,r-l,b-t+1,ledger?0xff8b78a6:0xffd79355);
        for(int i=0;i<4;i++){
            int x=i%2==0?l:r-9,y=i<2?t:b-9;
            d.fill(x,y,x+9,y+9,edge);d.fill(x+1,y+1,x+8,y+8,BRASS);
            d.fill(x+2,y+2,x+6,y+4,GOLD);
        }
        d.fill(l+7,t+7,r-7,b-5,0xff52321f);d.fill(l+7,t+6,r-7,b-8,0xffccaf7a);
        d.fill(l+8,t+6,r-8,b-10,0xfffaebc8);
        d.fill(l+10,t+8,r-10,t+27,ledger?0xff253354:TEAL);
        d.fill(mid-33,t-3,mid+33,t+8,edge);d.fill(mid-31,t-1,mid+31,t+6,ledger?0xff56cbc7:0xffa6aaaa);
        d.fill(mid-29,t,mid+29,t+2,ledger?0xffb9fffa:0xffecf5f1);
        d.fill(mid-12,t-10,mid+12,t+1,edge);d.fill(mid-10,t-8,mid+10,t,ledger?0xff31b3aa:0xffafb9bf);
        d.fill(mid-5,t-6,mid+5,t-3,edge);
    }
    @Override public void render(DrawContext g,int mouseX,int mouseY,float delta){
        d=g;mx=mouseX;my=mouseY;buttons.clear();
        int mid=(l+r)/2;
        float amount=lift(),u=1-amount;
        if(u>0){
            var s=g.getMatrices();s.push();
            int side=client.player.getMainArm()==Arm.RIGHT?1:-1;
            if(client.player.getOffHandStack().isOf(ledger?Atlas.LEDGER:Atlas.ITEMS[18]))side=-side;
            s.translate(mid+side*u*width*.27,height*.5+u*height*.54,0);
            s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(side*(17*u-3*MathHelper.sin(amount*3.14f))));
            s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-48*u));
            float scale=1-u*.69f;s.scale(scale,scale,scale);s.translate(-mid,-height*.5f,0);
            frame(mid);
            field(ledger?"Prancheta atualizada":"Prancheta de manejo",l+16,t+13,r-l-58,CREAM);
            if(current!=null){
                int y=t+33;
                text(current.label(),l+16,y,fold-l-20,TEAL);
                int h=Math.max(1,Math.round((b-y-46)*amount));
                g.fill(l+16,y+14,fold-6,y+14+h,0xffe5cf9e);
                if(amount>.52f)text(name(current.id()),fold+12,y+25,r-fold-32,TEAL);
            }
            s.pop();return;
        }
        frame(mid);
        field(ledger?"Prancheta atualizada":"Prancheta de manejo",l+16,t+13,r-l-58,CREAM);
        field("×",r-26,t+13,12,GOLD);hit(r-33,t+8,23,19,this::close);
        if(current==null){text("Nenhum animal vinculado.",l+22,t+52,r-l-36,INK);return;}
        int x=l+14,w=fold-x-1,y=t+32;
        var n=current.n();
        if(ledger){
            button(x,y,w,list?"Voltar à ficha":"Plantel ("+animals.size()+")",list,()->{list=!list;first=Math.clamp(animals.indexOf(current)-visible/2,0,Math.max(0,animals.size()-visible));});
            y+=19;
        }
        if(list){
            for(int i=0;i<visible&&first+i<animals.size();i++){
                Entry e=animals.get(first+i);int row=y+i*19;boolean on=e==current;
                d.fill(x,row,x+w,row+18,on?TEAL:over(x,row,w,18)?0xffedcf94:0xffefddb8);
                miniature(e,x,row,false,on);text(e.label(),x+23,row+5,w-24,on?CREAM:INK);
                hit(x,row,w,18,()->{select(e,tab);list=false;});
            }
            if(animals.size()>visible){
                button(x,b-29,w/2-1,"↑",false,()->first=Math.max(0,first-visible));
                button(x+w/2,b-29,w/2,"↓",false,()->first=Math.min(animals.size()-visible,first+visible));
            }
        }else{
            field(current.label(),x+1,y+3,w-1,TEAL);y+=20;
            int h=Math.max(24,b-y-70);
            portrait(x,y,w,h);y+=h+9;
            float health=n.getFloat("hp"),max=n.getFloat("max");
            meter(x,y,w,"Vida",Math.round(health)+" / "+Math.round(max),health/Math.max(1,max),0xff63914b);
            meter(x,y+25,w,"Armadura",""+n.getInt("armor"),n.getInt("armor")/30f,0xffce883d);
        }
        int a=fold+10,right=r-14,span=right-a;
        int options=n.getBoolean("observed")?4:5;
        for(int i=0;i<options;i++){
            int m=MODES[i];
            button(a+i*span/options,t+31,span/options-1,TABS[i],tab==m,()->select(current,m));
        }
        if(tab==0&&!details){
            scroll=maxScroll=0;
            summary(n,a,right);
            return;
        }
        int sy=t+57;
        if(tab==0){
            button(a,b-29,54,"Resumo",false,()->{details=false;scroll=0;});
        }
        if(tab==5){
            var life=n.getCompound("life");var genes=life.getIntArray("ability");var xp=life.getIntArray("practice");
            if(genes.length==5&&xp.length==5){
                text("Atributo",a,sy,65,TEAL);text("Gene",a+69,sy,40,TEAL);text("Treino",a+112,sy,50,RED);sy+=11;
                for(int i=0;i<5;i++,sy+=11){
                    text(Physique.LABEL[i],a,sy,68,INK);text(""+genes[i],a+69,sy,40,TEAL);text(""+xp[i],a+112,sy,47,RED);
                }
                sy+=3;
            }
        }
        int pitch=fontScale()>1?16:14;
        int count=Math.max(1,(b-31-sy)/pitch);maxScroll=Math.max(0,lines.size()-count);
        scroll=Math.clamp(scroll,0,maxScroll);
        for(int i=0;i<count&&scroll+i<lines.size();i++)
            field(lines.get(scroll+i),a,sy+i*pitch,span-3,i+scroll==0?RED:INK);
        if(maxScroll>0){
            button(right-43,b-29,20,"↑",false,()->scroll=Math.max(0,scroll-count));
            button(right-21,b-29,20,"↓",false,()->scroll=Math.min(maxScroll,scroll+count));
            text((1+scroll)+"–"+Math.min(scroll+count,lines.size())+" / "+lines.size(),a+(tab==0?60:0),b-25,span-(tab==0?106:46),WOOD);
        }
    }
    public static boolean hands(ClientPlayerEntity p,MatrixStack s,VertexConsumerProvider.Immediate buffers,int light){
        var c=MinecraftClient.getInstance();
        if(!(c.currentScreen instanceof BoardScreen board)||!(c.getEntityRenderDispatcher().getRenderer(p) instanceof PlayerEntityRenderer player))return false;
        float k=board.lift();
        for(int side:new int[]{-1,1}){
            s.push();
            s.translate(side*.42f,-.53f-.27f*(1-k),-.08);
            s.multiply(new Quaternionf().rotationTo(0,1,0,-side*.05f,.31f*k,-.51f));
            s.scale(.56f,.81f,.56f);s.translate(side*.375f,0,0);
            if(side>0)player.renderRightArm(s,buffers,light,p);else player.renderLeftArm(s,buffers,light,p);
            s.pop();
        }
        return true;
    }
}
