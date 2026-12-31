package dev.wildbonds.client;

import dev.wildbonds.persistence.Genome;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import static dev.wildbonds.persistence.Genome.*;

/** Paleta calculada uma vez por entidade, independente dos ModelParts compartilhados. */
public final class CoatPreview {
    private static final boolean ENABLED=Boolean.parseBoolean(System.getProperty("wildbonds.coats","true"));
    private static final AttachmentType<CoatPreview> CACHE=AttachmentRegistry.create(Identifier.of("wildbonds","client_coat"));
    public static final CoatPreview ORIGINAL=new CoatPreview(null,null);
    private final Genome source;
    private final java.util.UUID id;
    private final int hue,coat,feet,trim,wash,left,right;
    final float size,width,length,ear,tail,crest,iris;
    private CoatPreview(Entity e,Genome source){
        this.source=source;
        id=e==null?null:e.getUuid();
        if(e==null){
            hue=0;coat=feet=trim=-1;wash=left=right=0;
            size=width=length=ear=tail=crest=iris=1;
            return;
        }
        var g=source==null?Genome.founder(id):source;
        var kind=g.pigment();
        hue=g.hue();
        int tone=switch(kind){
            case NORMAL -> -1;
            case MELANIC -> 0xff493e44;
            case RUSSET -> 0xffff986d;
            case GOLD -> 0xffffcb68;
            case SAGE -> 0xffaccf9b;
            case SLATE -> 0xff98afce;
            case LEUCISTIC,ALBINO -> -1;
            case PEARL -> 0xffffe9d8;
            case FROST -> 0xffd2efff;
        };
        wash=switch(kind){
            case LEUCISTIC -> 8; case ALBINO -> 10; case FROST,PEARL -> 11; default -> 0;
        };
        coat=tone;
        feet=multiply(tone,g.value(POINTS)<84?0xff967e71:g.value(POINTS)>175?-1:0xffe6dfda);
        trim=multiply(tone,g.value(TRIM)<94?0xffb4cdd3:g.value(TRIM)>162?0xffffcf96:0xffebe6dd);
        left=g.eye(-1).rgb;right=g.eye(1).rgb;
        size=1+.065f*g.unit(SIZE);
        width=1+.058f*g.unit(BUILD);
        length=1+.038f*g.unit(SIZE)-.024f*g.unit(BUILD);
        ear=1+.145f*g.unit(EAR);
        tail=1+.105f*g.unit(TAIL);
        crest=1+.12f*g.unit(CREST);
        iris=1+.072f*g.unit(IRIS);
    }
    public static CoatPreview forEntity(Entity e){
        if(!ENABLED)return ORIGINAL;
        var saved=e.getAttached(CACHE);
        var genes=Genome.inherited(e);
        if(saved==null||saved.source!=genes||!saved.id.equals(e.getUuid())){
            saved=new CoatPreview(e,genes);
            e.setAttached(CACHE,saved);
        }
        return saved;
    }
    public static int multiply(int color,int tint){
        if(tint==-1)return color;
        return (color&0xff000000)|(((color>>16&255)*(tint>>16&255)/255)<<16)
            |(((color>>8&255)*(tint>>8&255)/255)<<8)|(color&255)*(tint&255)/255;
    }
    public int overlay(int original){
        return original==OverlayTexture.DEFAULT_UV?original+wash:original;
    }
    // UV1.x só usa os quatro bits inferiores no atlas de sobreposição de 16 colunas.
    int pigment(int original){return overlay(original)+Math.floorMod(hue,360)*16;}
    int rotate(int rgb){
        if(hue==0)return rgb;
        float[] hsv=java.awt.Color.RGBtoHSB(rgb>>16&255,rgb>>8&255,rgb&255,null);
        return java.awt.Color.HSBtoRGB(hsv[0]+hue/360f,hsv[1],hsv[2])&0xffffff;
    }
    int overlay(String key,int original){
        return switch(key){
            case "saddle","armor","helmet","guard","harness","tack","orbit","eyes","iris","focusL","focusR","lens","bridle" -> original;
            default -> pigment(original);
        };
    }
    int eye(int side,int original){
        return this==ORIGINAL?original:side<0?left:right;
    }
    int filter(int side){return this==ORIGINAL?-1:0xff000000|NurseryModels.tint(eye(side,0),0xffffff,6);}
    int extremities(){return feet;}
    public int body(){return coat;}
    public void proportions(Entity e,net.minecraft.client.util.math.MatrixStack s){
        if(this==ORIGINAL)return;
        // A origem do modelo vanilla fica 1,501 bloco acima da sola.
        float h=e.hasPassengers()||e.hasVehicle()||e instanceof net.minecraft.entity.mob.SpiderEntity?1:size;
        s.translate(0,1.501,0);s.scale(width*h,h,e.hasPassengers()||e.hasVehicle()?h:h*length);s.translate(0,-1.501,0);
    }
    int color(String region){
        return switch(region){
            case "saddle","armor","helmet","guard","harness","tack","orbit","eyes","iris","focusL","focusR","lens","bridle" -> -1;
            case "fore","hind","front","leg","shin","toe","tip","ear","earL","earR","feet","claw","fangs" -> feet;
            case "ruff","ruffFace","crest","tail","ring","fin","mane","finL","finR","fluke","dorsal","fleece","abdomen","shell","wing" -> trim;
            default -> coat;
        };
    }
}
