package dev.wildbonds.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.*;
import dev.wildbonds.client.CreativeShelf;
import dev.wildbonds.persistence.Atlas;
import net.fabricmc.fabric.api.client.itemgroup.v1.FabricCreativeInventoryScreen;
import dev.wildbonds.persistence.FieldCatalog;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.item.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
import java.util.Collection;

@Mixin(CreativeInventoryScreen.class)
abstract class CreativeGroups {
    @Shadow private static ItemGroup selectedTab;
    @Shadow protected abstract void setSelectedTab(ItemGroup tab);
    @Unique private int wildbonds$family;
    @Unique private boolean wildbonds$menu;
    @Unique private boolean wildbonds$clicked;
    @WrapOperation(method="setSelectedTab",at=@At(value="INVOKE",target="Lnet/minecraft/item/ItemGroup;getDisplayStacks()Ljava/util/Collection;"))
    private Collection<ItemStack> wildbonds$list(ItemGroup tab,Operation<Collection<ItemStack>> original){
        var stacks=original.call(tab);
        wildbonds$menu=false;
        return tab==FieldCatalog.group?CreativeShelf.filter(stacks,CreativeShelf.pages.get(wildbonds$family)):stacks;
    }
    @Inject(method="drawForeground",at=@At("HEAD"),cancellable=true)
    private void wildbonds$title(DrawContext d,int x,int y,CallbackInfo ci){
        if(selectedTab!=FieldCatalog.group)return;
        var font=MinecraftClient.getInstance().textRenderer;
        var key=CreativeShelf.pages.get(wildbonds$family);
        d.fill(7,3,169,16,0xff433329);
        d.fill(8,3,168,15,0xff194b43);
        d.fill(25,3,26,15,0xffc9a163);d.fill(150,3,151,15,0xffc9a163);
        d.drawCenteredTextWithShadow(font,"‹",16,5,0xffffd47b);
        d.drawCenteredTextWithShadow(font,"›",160,5,0xffffd47b);
        d.drawCenteredTextWithShadow(font,key.equals(CreativeShelf.ALL)?"Wild Bonds":key,77,5,0xfffff2cf);
        d.drawText(font,""+CreativeShelf.counts.getOrDefault(key,0),120,5,0xfface6cf,false);
        for(int j=0;j<3;j++)d.fill(31,6+3*j,38,7+3*j,0xffffda86);
        ci.cancel();
    }
    @Unique private int wildbonds$slot(double x,double y){
        var s=(CreativeInventoryScreen)(Object)this;
        int col=(int)Math.floor((x-s.width/2+150)/100);
        int row=(int)Math.floor((y-s.height/2+88)/16);
        return col<0||col>=3||row<0||row>=12?-1:row*3+col;
    }
    // Atalho no espaço entre os ovos vanilla e o inventário. A aba registrada
    // continua disponível no paginador do Fabric em telas de outros modpacks.
    @Unique private boolean wildbonds$shortcut(){
        var fabric=(FabricCreativeInventoryScreen)(Object)this;
        return fabric.getCurrentPage()==0 && fabric.getPage(FieldCatalog.group)!=0;
    }
    @Inject(method="render",at=@At("TAIL"))
    private void wildbonds$draw(DrawContext d,int x,int y,float delta,CallbackInfo ci){
        var s=(CreativeInventoryScreen)(Object)this;
        if(wildbonds$shortcut()){
            int u=(s.width-195)/2+137,v=(s.height-136)/2+135;
            boolean hot=x>=u&&x<u+26&&y>=v&&y<v+28;
            d.fill(u,v,u+26,v+27,0xff181818);
            d.fill(u+1,v,u+25,v+26,0xff575757);
            d.fill(u+1,v,u+24,v+25,hot?0xfff4dd9f:0xffc6c6c6);
            d.fill(u+1,v,u+2,v+24,0xffffffff);
            d.drawItem(Atlas.ITEMS[0].getDefaultStack(),u+5,v+5);
            if(hot)d.drawTooltip(MinecraftClient.getInstance().textRenderer,FieldCatalog.group.getDisplayName(),x,y);
        }
        if(selectedTab!=FieldCatalog.group||!wildbonds$menu)return;
        var font=MinecraftClient.getInstance().textRenderer;
        int a=s.width/2-150,b=s.height/2-88,hot=wildbonds$slot(x,y);
        int rows=(CreativeShelf.pages.size()+2)/3;
        var mat=d.getMatrices();mat.push();mat.translate(0,0,450);
        d.fill(0,0,s.width,s.height,0x94201714);
        d.fill(a-5,b-22,a+304,b+rows*16+4,0xff34231e);
        d.drawBorder(a-4,b-21,307,rows*16+24,0xffdaac67);
        d.fill(a-2,b-19,a+301,b-1,0xff194b43);
        d.drawText(font,"Wild Bonds",a+5,b-14,0xffffdf92,false);
        d.drawText(font,"Coleções e famílias",a+81,b-14,0xfffff2d6,false);
        d.drawText(font,"×",a+287,b-14,0xffffdf92,false);
        for(int i=0;i<CreativeShelf.pages.size();i++){
            int u=a+i%3*100,v=b+i/3*16;
            String key=CreativeShelf.pages.get(i);
            boolean focus=hot==i||wildbonds$family==i;
            d.fill(u,v,u+99,v+15,focus?0xff24554e:i<5?0xffe3bf80:i/3%2==0?0xfff6e6c4:0xffedd6ad);
            if(focus)d.fill(u,v,u+2,v+15,0xffffcf6d);
            mat.push();mat.translate(u+3,v+1,0);mat.scale(.8125f,.8125f,1);
            d.drawItem(CreativeShelf.icons.getOrDefault(key,ItemStack.EMPTY),0,0);mat.pop();
            String count=CreativeShelf.counts.getOrDefault(key,0).toString();
            int span=73-font.getWidth(count);
            mat.push();mat.translate(u+18,v+4,0);
            float scale=Math.min(1f,span/(float)font.getWidth(key));mat.scale(scale,scale,1);
            d.drawText(font,key,0,0,focus?0xfffff4d6:0xff38251c,false);mat.pop();
            d.drawText(font,count,u+96-font.getWidth(count),v+4,focus?0xffabe3ca:0xff825634,false);
        }
        mat.pop();
    }
    @Inject(method="mouseClicked",at=@At("HEAD"),cancellable=true)
    private void wildbonds$pick(double x,double y,int button,CallbackInfoReturnable<Boolean> ci){
        var s=(CreativeInventoryScreen)(Object)this;
        double u=x-(s.width-195)/2,v=y-(s.height-136)/2;
        if(!wildbonds$menu&&u>=137&&u<163&&v>=135&&v<162&&wildbonds$shortcut()){
            ((FabricCreativeInventoryScreen)(Object)this).setSelectedItemGroup(FieldCatalog.group);
            wildbonds$clicked=true;ci.setReturnValue(true);return;
        }
        if(selectedTab!=FieldCatalog.group)return;
        if(wildbonds$menu){
            int i=wildbonds$slot(x,y);
            wildbonds$menu=false;
            if(i>=0&&i<CreativeShelf.pages.size()){wildbonds$family=i;setSelectedTab(selectedTab);}
        }else if(v>=3&&v<16&&u>=8&&u<168){
            if(u<27||u>=149){
                wildbonds$family=Math.floorMod(wildbonds$family+(u<27?-1:1),CreativeShelf.pages.size());
                setSelectedTab(selectedTab);
            }else wildbonds$menu=true;
        }else return;
        wildbonds$clicked=true;ci.setReturnValue(true);
    }
    @Inject(method="mouseReleased",at=@At("HEAD"),cancellable=true)
    private void wildbonds$release(double x,double y,int button,CallbackInfoReturnable<Boolean> ci){
        if(wildbonds$clicked){wildbonds$clicked=false;ci.setReturnValue(true);}
    }
}
