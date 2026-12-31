package dev.wildbonds.client;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.wildbonds.persistence.NestPlan;
import net.fabricmc.fabric.api.client.rendering.v1.*;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.item.Items;
import net.minecraft.util.hit.*;
import net.minecraft.util.math.*;
import java.util.List;
import org.joml.Matrix4f;

final class NestOverlay {
    static List<NestPlan.Cell> cells=List.of();
    static BlockPos center;
    static boolean fixed;
    static void register(){
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            var p=c.player;var w=c.world;
            if(p==null||w==null){center=null;return;}
            var pos=NestPlan.center(p);
            fixed=pos!=null;
            if(!fixed&&p.isHolding(NestPlan.PLAN)&&c.crosshairTarget instanceof BlockHitResult hit&&hit.getType()==HitResult.Type.BLOCK)
                pos=hit.getBlockPos();
            if(pos==null||!pos.isWithinDistance(p.getPos(),48)||!w.isRegionLoaded(pos.add(-3,0,-3),pos.add(3,2,3))){center=null;return;}
            if(!pos.equals(center)||p.age%3==0)cells=NestPlan.missing(w,pos);
            center=pos;
        });
        WorldRenderEvents.LAST.register(NestOverlay::render);
        HudRenderCallback.EVENT.register((d,t)->{
            var c=MinecraftClient.getInstance();
            if(!visible()||c.currentScreen!=null)return;
            int[] counts=new int[4];
            for(var cell:cells)counts[cell.need().ordinal()]++;
            int h=cells.isEmpty()?36:22;
            for(int count:counts)if(count!=0)h+=18;
            d.fill(6,6,158,6+h,0xe5122825);d.drawBorder(6,6,152,h,0xff93c588);
            d.drawText(c.textRenderer,fixed?"Ninho • 7 × 7":"Prévia • clique para fixar",12,12,0xffd8ffba,false);
            int y=24;
            var items=new net.minecraft.item.Item[]{Items.OAK_FENCE,Items.DIRT,Items.HAY_BLOCK,Items.IRON_SHOVEL};
            String[] names={"Cerca ou portão","Piso sólido","Feno ou musgo","Limpar ou fechar"};
            for(int i=0;i<4;i++)if(counts[i]>0){
                d.drawItem(items[i].getDefaultStack(),11,y);
                d.drawText(c.textRenderer,counts[i]+" × "+names[i],32,y+4,i==3?0xffffae76:0xffffedcd,false);
                y+=18;
            }
            if(cells.isEmpty())d.drawText(c.textRenderer,fixed?"Verifique o centro":"Estrutura pronta",12,25,0xffffe6ad,false);
        });
    }
    static boolean visible(){
        var c=MinecraftClient.getInstance();
        return center!=null&&c.world!=null&&c.player!=null&&!c.options.hudHidden;
    }
    static void render(WorldRenderContext ctx){
        if(!visible()||ctx.matrixStack()==null||cells.isEmpty())return;
        var cam=ctx.camera().getPos();
        var m=ctx.matrixStack().peek().getPositionMatrix();
        var b=Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS,VertexFormats.POSITION_COLOR);
        for(var cell:cells){
            var pos=cell.pos();
            float x=(float)(pos.getX()-cam.x),y=(float)(pos.getY()-cam.y),z=(float)(pos.getZ()-cam.z);
            if(cell.need()==NestPlan.Need.FENCE){
                box(b,m,x+.35f,y+.004f,z+.35f,.30f,.996f,.30f,0x594cff79);
                int dx=pos.getX()-center.getX(),dz=pos.getZ()-center.getZ();
                for(float h:new float[]{.25f,.66f}){
                    if(Math.abs(dz)==3)box(b,m,x+(dx==-3?.5f:0),y+h,z+.43f,Math.abs(dx)==3?.5f:1,.16f,.14f,0x494cff79);
                    if(Math.abs(dx)==3)box(b,m,x+.43f,y+h,z+(dz==-3?.5f:0),.14f,.16f,Math.abs(dz)==3?.5f:1,0x494cff79);
                }
            }else{
                boolean clear=cell.need()==NestPlan.Need.CLEAR;
                int color=clear?0x83ff814c:0x774cff83;
                box(b,m,x-.005f,y-.005f,z-.005f,1.01f,1.01f,1.01f,color);
                if(cell.need()==NestPlan.Need.NEST)box(b,m,x+.22f,y+1.01f,z+.22f,.56f,.05f,.56f,0xbccaff83);
            }
        }
        RenderSystem.enableBlend();RenderSystem.defaultBlendFunc();RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);RenderSystem.disableCull();
        try{RenderSystem.setShader(GameRenderer::getPositionColorProgram);BufferRenderer.drawWithGlobalProgram(b.end());}
        finally{RenderSystem.depthMask(true);RenderSystem.enableCull();RenderSystem.disableBlend();}
    }
    private static final int[] QUADS={0,1,3,2,4,5,7,6,0,1,5,4,2,3,7,6,0,2,6,4,1,3,7,5};
    static void box(BufferBuilder b,Matrix4f m,float x,float y,float z,float dx,float dy,float dz,int color){
        for(int i:QUADS)b.vertex(m,x+(i&1)*dx,y+((i>>1)&1)*dy,z+((i>>2)&1)*dz).color(color);
    }
}
