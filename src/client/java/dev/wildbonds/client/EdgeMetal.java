package dev.wildbonds.client;

import net.minecraft.client.render.VertexConsumer;

/** Frisos em baixo-relevo na própria face da placa. Nenhum cubo sobreposto.
 * Usa os UVs da malha original e conserva os quatro vértices externos. */
final class EdgeMetal implements VertexConsumer {
    private static final ThreadLocal<EdgeMetal> BUS=ThreadLocal.withInitial(EdgeMetal::new);
    private VertexConsumer out;
    private final float[][] corners=new float[4][5];
    private int next,light,overlay;
    private float nx,ny,nz;
    static VertexConsumer on(VertexConsumer sink){
        var mesh=BUS.get();
        mesh.out=sink;mesh.next=0;
        return mesh;
    }
    private float size(int i){
        float[] a=corners[0],b=corners[i];
        float x=a[0]-b[0],y=a[1]-b[1],z=a[2]-b[2];
        return x*x+y*y+z*z;
    }
    private static int tone(int c,int factor){
        return (c&0xff000000)|(Math.min(255,((c>>16)&255)*factor/100)<<16)
            |(Math.min(255,((c>>8)&255)*factor/100)<<8)|Math.min(255,(c&255)*factor/100);
    }
    private void point(int i,float inset,float relief,int color){
        float[] a=corners[i],b=corners[i^2];
        out.vertex(a[0]+inset*(b[0]-a[0])+nx*relief,a[1]+inset*(b[1]-a[1])+ny*relief,
            a[2]+inset*(b[2]-a[2])+nz*relief,color,a[3]+inset*(b[3]-a[3]),a[4]+inset*(b[4]-a[4]),overlay,light,nx,ny,nz);
    }
    @Override public void vertex(float x,float y,float z,int color,float u,float v,int overlay,int light,float nx,float ny,float nz){
        float[] a=corners[next++];
        a[0]=x;a[1]=y;a[2]=z;a[3]=u;a[4]=v;
        if(next<4)return;
        next=0;
        this.light=light;this.overlay=overlay;this.nx=nx;this.ny=ny;this.nz=nz;
        float edge=Math.min(size(1),size(3));
        if(edge<.035f||z < -20){
            for(int i=0;i<4;i++)point(i,0,0,color);
            return;
        }
        float rise=Math.min(.012f,(float)Math.sqrt(edge)*.034f);
        for(int i=0;i<4;i++){
            int j=(i+1)%4;
            int rim=tone(color,i==0?139:i==1?84:i==2?49:110);
            point(i,0,0,rim);point(j,0,0,rim);point(j,.115f,rise,rim);point(i,.115f,rise,rim);
        }
        for(int i=0;i<4;i++)point(i,.115f,rise,color);
    }
    @Override public VertexConsumer vertex(float x,float y,float z){return out.vertex(x,y,z);}
    @Override public VertexConsumer color(int r,int g,int b,int a){return out.color(r,g,b,a);}
    @Override public VertexConsumer texture(float u,float v){return out.texture(u,v);}
    @Override public VertexConsumer overlay(int u,int v){return out.overlay(u,v);}
    @Override public VertexConsumer light(int u,int v){return out.light(u,v);}
    @Override public VertexConsumer normal(float x,float y,float z){return out.normal(x,y,z);}
}
