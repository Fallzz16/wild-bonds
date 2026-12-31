package dev.wildbonds.client;

import java.util.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.Identifier;
import dev.wildbonds.persistence.*;
import static dev.wildbonds.client.AtlasScreen.*;

/** Retratos da página aberta. Não adiciona entidades ao mundo ou ao índice de vínculos. */
final class FamilyPlate {
    static final Identifier COVER=art("couro"),VELLUM=art("vellum"),WOODLAND=art("bosque"),DUSK=art("crepusculo"),
        HERB=art("herbario"),PRINT=art("pegada"),FRAME=art("moldura"),DIVIDER=art("ramo");
    private static Identifier art(String path){return Identifier.of("wildbonds","textures/gui/atlas/"+path+".png");}
    static void stamp(DrawContext g,Identifier ink,int x,int y,int w,int h){
        if(w<1||h<1)return;
        com.mojang.blaze3d.systems.RenderSystem.enableBlend();
        g.drawTexture(ink,x,y,w,h,0f,0f,w,h,w,h);
    }
    private record Member(String label,NbtCompound n,Entry owned){}
    private final AtlasScreen screen;
    private final Map<String,Entry> byEntity=new HashMap<>();
    private final Map<String,MobEntity> models=new HashMap<>();
    private final List<Member> offspring=new ArrayList<>();
    private final Member[] grandparents=new Member[4],parents=new Member[2];
    private final Member subject;
    private final MinecraftClient client=MinecraftClient.getInstance();
    private String tooltip;
    private int leaf;
    private DrawContext g;
    private final int branch=0xff835528,fern=0xff466646,parchment=0xfff6e8bf;
    FamilyPlate(AtlasScreen s,Entry e){
        screen=s;subject=member(e);
        for(var a:s.animals){
            byEntity.put(a.n().getString("entity"),a);
            if(s.parent(a,e))offspring.add(member(a));
        }
        var tree=e.n().getCompound("tree");
        for(int i=0;i<2;i++){
            String k=i==0?"a":"b";
            parents[i]=relative(tree,k);
            var linked=parents[i].n.getCompound("tree");
            for(int j=0;j<2;j++){
                String code=k+(j==0?"A":"B");
                Member archived=relative(tree,code);
                Member direct=relative(linked,j==0?"a":"b");
                grandparents[2*i+j]=direct.n.contains("form")?direct:archived;
            }
        }
    }
    Member member(Entry e){return new Member(e.label(),e.n(),e);}
    Member relative(NbtCompound tree,String key){
        if(tree.containsUuid(key+"Id")){
            Entry e=byEntity.get(tree.getUuid(key+"Id").toString());
            if(e!=null)return member(e);
        }
        return new Member(tree.getString(key),tree.getCompound(key+"Face"),null);
    }
    private void center(String label,int cx,int y,int width,int color){
        var f=client.textRenderer;
        String s=f.getWidth(label)<=width?label:f.trimToWidth(label,Math.max(0,width-6))+"…";
        g.drawText(f,s,cx-f.getWidth(s)/2,y,color,false);
    }
    void face(Member p,int x,int y,int w,int h,float turn){
        String id=p.n.getString("form"),uid=p.n.getString("entity");
        if(id.isEmpty()||uid.isEmpty()){
            int size=Math.min(20,h-2);
            stamp(g,PRINT,x+(w-size)/2,y+(h-size)/2,size,size);
            return;
        }
        MobEntity m=models.computeIfAbsent(uid,key->Atlas.portrait(client.world,id,p.n,p.n.getBoolean("baby"),UUID.fromString(key)));
        if(m==null)return;
        int z=(int)Math.min((h-3)/Math.max(.70,m.getHeight()*1.47),(w-4)/Math.max(1.32,m.getWidth()*1.65));
        if(p.n.getBoolean("baby"))z=Math.round(z*.66f);
        else if(h<48)z=Math.round(z*1.08f);
        z=fit(m,id,z);
        InventoryScreen.drawEntity(g,x,y,x+w,y+h,Math.max(2,z),0f,x+w*.5f+turn,y+h*.5f-3,m);
    }
    static int fit(MobEntity m,String id,int pixels){
        if(MarineEpic.byId(id)!=null)return Math.round(pixels*.61f);
        var pair=Lineages.byId(id);
        if(pair!=null){
            // Somente cópias de retrato. O morcego recém-criado nasce pendurado.
            if(pair.b().equals("allay") && m instanceof net.minecraft.entity.passive.BatEntity bat){
                if(bat.isRoosting())bat.setRoosting(false);
                return Math.round(pixels*.75f);
            }
            // O corpo-base aquático não mede os tentáculos nem a cauda.
            if(m.getScale()>.7f){
                if(pair.a().equals("squid")||pair.a().equals("glow_squid")||pair.b().equals("squid")||pair.b().equals("glow_squid"))
                    return Math.round(pixels*.57f);
                if(pair.a().equals("axolotl")||pair.b().equals("axolotl"))return Math.round(pixels*.73f);
            }
        }
        if(m instanceof net.minecraft.entity.passive.ParrotEntity||m instanceof net.minecraft.entity.passive.BeeEntity)
            return Math.round(pixels*.71f);
        return pixels;
    }
    void edge(int x1,int y1,int x2,int y2){
        int ax=Math.min(x1,x2),ay=Math.min(y1,y2),bx=Math.max(x1,x2)+1,by=Math.max(y1,y2)+1;
        g.fill(ax+1,ay+1,bx+1,by+1,0x55fffadd);
        g.fill(ax,ay,bx,by,branch);
    }
    void fork(int x1,int x2,int y,int x3,int y3){
        int bar=(y+y3)/2;
        edge(x1,y,x1,bar);edge(x2,y,x2,bar);edge(x1,bar,x2,bar);edge(x3,bar,x3,y3);
        g.fill(x3-2,bar-1,x3+3,bar+2,fern);g.fill(x3-1,bar-2,x3+2,bar+3,fern);
        g.fill(x3,bar,x3+1,bar+1,GOLD);
    }
    void tile(Member p,int cx,int y,int w,int h,float turn){
        boolean focal=p==subject,empty=p.label.isEmpty();
        int x=cx-w/2;
        boolean hot=screen.over(x,y,w,h);
        int trim=hot?0xffa3421f:focal?TEAL:branch;
        g.fill(x+2,y+2,x+w+2,y+h+2,0x4b765227);
        g.fill(x+1,y,x+w-1,y+h,trim);g.fill(x,y+1,x+w,y+h-1,trim);
        g.fill(x+1,y+1,x+w-1,y+h-1,hot?0xffffecae:empty?0xffd9c397:parchment);
        g.fill(x+2,y+2,x+w-2,y+3,0xffd8b36f);
        int foot=y+h-12;
        g.fill(x+1,foot,x+w-1,y+h-1,focal?TEAL:hot?0xff914325:0xffdfc292);
        for(int a:new int[]{x+1,x+w-4}){
            g.fill(a,y+1,a+3,y+4,BRASS);g.fill(a+1,y+2,a+2,y+3,GOLD);
        }
        if(!empty&&w>=48)stamp(g,HERB,x+2,y+3,w-4,h-15);
        face(p,x+2,y+2,w-4,h-14,turn);
        center(empty?"?":p.label,cx,foot+2,w-6,focal||hot?CREAM:INK);
        if(hot)tooltip=empty?"Sem registro":p.label+(p.n.contains("form")?" • "+name(p.n.getString("form")):"")+
            (p.owned==null?" • arquivo":" • abrir");
        if(p.owned!=null)screen.hit(x,y,w,h,()->screen.focusKin(p.owned,focal));
    }
    void draw(){
        g=screen.d;tooltip="";
        int l=screen.l+7,r=screen.r-7,t=screen.t+27,b=screen.b-7;
        int span=r-l,side=Math.clamp(span*30/100,91,154),left=l+side+4,right=r-4;
        int w=right-left,cx=(left+right)/2;
        stamp(g,VELLUM,l,t,span,b-t);
        g.fill(l+side-2,t,l+side,b,0xffa47a40);g.fill(l+side,t,l+side+1,b,CREAM);
        int mid=l+side/2;
        center("LINHAGEM",mid,t+8,side-10,RED);
        stamp(g,DIVIDER,l+10,t+19,side-20,8);
        int size=Math.min(side-16,Math.max(51,b-t-130));
        int py=t+30,px=mid-size/2;
        stamp(g,FRAME,px,py,size,size);
        face(subject,px+size/9,py+size/9,size-size*2/9,size-size*2/9,32);
        int base=py+size+5;
        center(subject.label,mid,base,side-10,TEAL);
        center(name(subject.n.getString("form")),mid,base+12,side-10,INK);
        int generation=subject.n.getInt("gen");
        center(generation>0?"Geração "+generation:"Sem registro",mid,base+25,side-9,RED);
        if(base+58<b-33){
            center(subject.n.getString("sex")+" • "+subject.n.getString("coat"),mid,base+39,side-7,INK);
            center("Filhotes • "+offspring.size(),mid,base+51,side-8,INK);
        }
        if(base+78<b-34)stamp(g,DIVIDER,l+12,base+67,side-24,8);
        screen.button(l+5,b-36,side-12,"Ver ficha",true,()->screen.focusKin(subject.owned,true));
        screen.button(l+5,b-19,side-12,screen.kinBack.isEmpty()?"Meus animais":"‹ Voltar",false,screen::exitKin);
        int top=t+20,low=b-19,rows=offspring.isEmpty()?3:4;
        int gap=9,h=Math.min(65,(low-top-(rows-1)*gap)/rows);
        int step=h+gap,gw=Math.min(75,w/4-4),pw=Math.min(w/3-5,gw+14);
        center("Árvore genealógica",cx,t+6,w-14,TEAL);
        int y1=top,y2=y1+step,y3=y2+step,y4=y3+step;
        int[] grand=new int[4];for(int i=0;i<4;i++)grand[i]=left+(2*i+1)*w/8;
        int pa=left+w/4,pb=left+w*3/4;
        fork(grand[0],grand[1],y1+h,pa,y2);fork(grand[2],grand[3],y1+h,pb,y2);
        fork(pa,pb,y2+h,cx,y3);
        for(int i=0;i<4;i++)tile(grandparents[i],grand[i],y1,gw,h,i<2?-38:38);
        tile(parents[0],pa,y2,pw,h,-32);tile(parents[1],pb,y2,pw,h,32);
        tile(subject,cx,y3,pw,h,12);
        int leaves=Math.min(3,offspring.size()-leaf);
        if(leaves>0){
            int bar=y3+h+gap/2;
            edge(cx,y3+h,cx,bar);
            for(int i=0;i<leaves;i++){
                int x=left+(2*i+1)*w/(2*leaves);
                edge(cx,bar,x,bar);edge(x,bar,x,y4);
                tile(offspring.get(leaf+i),x,y4,Math.min(pw,w/3-4),h,i==0?-20:20);
            }
        }
        if(offspring.size()>3){
            screen.button(left,b-17,19,"‹",false,()->leaf=leaf==0?3*((offspring.size()-1)/3):leaf-3);
            screen.button(right-19,b-17,19,"›",false,()->leaf=leaf+3>=offspring.size()?0:leaf+3);
        }
        String msg=offspring.isEmpty()?"Sem filhotes entre os vínculos":offspring.size()>3?"Filhotes "+(leaf+1)+"–"+(leaf+leaves)+" de "+offspring.size():"Avós • Pais • "+subject.label+" • Filhotes";
        center(tooltip.isEmpty()?msg:tooltip,cx,b-13,w-(offspring.size()>3?42:3),tooltip.isEmpty()?INK:TEAL);
    }
}
