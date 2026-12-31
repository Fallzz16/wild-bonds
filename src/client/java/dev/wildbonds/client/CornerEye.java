package dev.wildbonds.client;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import org.joml.Vector3f;

/** Uma única órbita por lado. As metades compartilham a aresta do focinho
 * e o reflexo no canto. Nenhum plano gira para acompanhar a câmera. */
final class CornerEye {
    private CornerEye(){}
    static void render(HeritageMesh b,MatrixStack.Entry entry,VertexConsumer out,
                       int light,int overlay,CoatPreview coat,Gaze gaze,float blink){
        boolean farm=b.has("cow")||b.has("sheep")||b.has("mooshroom")||b.has("pig");
        boolean cat=b.has("cat")||b.has("ocelot"),frog=b.has("frog");
        float x=frog?b.eye+2:b.skull*.5f;
        float y=frog?-b.face*.5f+.21f:b.young?-.69f:b.has("sniffer")?-1.08f:b.web?-.45f:-.83f;
        float w=b.young?2.46f:b.web?2.19f:cat?2.07f:farm?2.13f:2.04f;
        float temple=w*(b.tall||b.water||farm?.80f:.71f);
        float h=(b.young?2.32f:b.web?1.94f:b.has("ravager")?1.47f:farm?1.68f:1.82f)*(1-.91f*blink);
        float focus=coat.iris*(1+.024f*gaze.attention());
        float fraction=(b.young?.73f:cat?.62f:.67f)*focus;
        int tone=255-(int)(218*MathHelper.clamp((blink-.32f)/.58f,0,1));
        var pos=new Vector3f();
        var normal=new Vector3f();
        for(int side=-1;side<=1;side+=2){
            int filter=coat.filter(side);
            int tint=CoatPreview.multiply(0xff000000|tone*0x010101,filter);
            float aim=side*gaze.x()*.123f;
            for(int n=0;n<2;n++){
                boolean profile=n==1;
                normal.set(profile?side:0,0,profile?0:-1).mul(entry.getNormalMatrix()).normalize();
                float width=profile?temple:w;
                patch(entry,out,normal,pos,b.orbit,side,profile,x,y,width,h,.082f,light,overlay,tint);
                if(blink>=.91f)continue;
                float reach=MathHelper.clamp(fraction+(profile?aim:-aim),.40f,.91f);
                float look=gaze.y()*.053f*h;
                patch(entry,out,normal,pos,b.pupil,side,profile,x,y+look,width*reach,
                    h*.78f*focus,.149f,light,overlay,filter);
            }
        }
    }
    private static void patch(MatrixStack.Entry entry,VertexConsumer out,Vector3f normal,Vector3f pos,
            HeritageShape.Piece piece,int side,boolean profile,float edge,float y,float width,float h,
            float offset,int light,int overlay,int tint){
        float u=piece.spot().u()+piece.d(),v=piece.spot().v()+piece.d();
        for(int i=0;i<4;i++){
            boolean end=i==1||i==2,low=i>=2;
            float d=end?width:0;
            pos.set(side*(edge+offset-(profile?0:d)),y+(low?.5f:-.5f)*h,-4-offset+(profile?d:0));
            pos.mul(.0625f).mulPosition(entry.getPositionMatrix());
            out.vertex(pos.x,pos.y,pos.z,tint,(u+(end?piece.w()-.01f:.01f))/512f,
                (v+(low?piece.h()-.01f:.01f))/512f,overlay,light,normal.x,normal.y,normal.z);
        }
    }
}
