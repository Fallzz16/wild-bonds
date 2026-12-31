package dev.wildbonds.client;
import java.util.*;
import java.lang.reflect.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.client.render.VertexConsumer;
import org.joml.Vector3f;

// Test-only. Inspect quads emitted by the renderer in camera space.
final class MotionScan implements VertexConsumer {
    static void water(Entity m,boolean wet)throws Exception{
        for(String name:List.of("touchingWater","submergedInWater")){
            Field f=Entity.class.getDeclaredField(name);f.setAccessible(true);f.setBoolean(m,wet);
        }
        Field f=Entity.class.getDeclaredField("submergedFluidTag");f.setAccessible(true);
        if(wet)((Set)f.get(m)).add(net.minecraft.registry.tag.FluidTags.WATER);
    }
    static void drive(MobEntity m,CompanionMotion.Frame f)throws Exception{
        if(!f.wild){
            Field t=CompanionMotion.class.getDeclaredField("TRACKS");t.setAccessible(true);
            var tick=CompanionMotion.class.getDeclaredMethod("tick",MobEntity.class);tick.setAccessible(true);
            tick.invoke(((Map)t.get(null)).get(m),m);
        }
        f.family.tick(m,f,true);
        if(f.gait!=null)f.gait.terrain(m);
    }
    static class Face {
        Vector3f p=new Vector3f(),a=new Vector3f(),b=new Vector3f(),n=new Vector3f();
        int u,v; Face next;
    }
    final Face[] bins=new Face[1024];
    final ArrayList<Face> pool=new ArrayList<>();
    final Vector3f delta=new Vector3f(),axis=new Vector3f(),x=new Vector3f();
    int size,corner,hits,bad,frames,changes,hash,prev;
    String sample;
    void begin(){hits=bad=frames=changes=0;sample="-";}
    void frame(){size=corner=hash=0;Arrays.fill(bins,null);}
    void end(){
        if(size<4||corner!=0)throw new IllegalStateException("incomplete mesh "+size+" "+corner);
        if(frames++>0&&prev!=hash)changes++;
        prev=hash;
    }
    void report(String id,boolean cub,String mode){
        System.out.println("WBMOVE "+id+" "+cub+" "+mode+" "+frames+" "+changes+" "+hits+" "+bad+" "+sample);
    }
    boolean cross(Face a,Face b,Vector3f edge){
        a.n.cross(edge,axis).normalize();
        return Math.abs(delta.dot(axis))+.0004f < Math.abs(axis.dot(a.a))+Math.abs(axis.dot(a.b))+Math.abs(axis.dot(b.a))+Math.abs(axis.dot(b.b));
    }
    public void vertex(float xx,float yy,float zz,int color,float u,float v,int overlay,int light,float nx,float ny,float nz){
        if(size==pool.size())pool.add(new Face());
        var f=pool.get(size);
        x.set(xx,yy,zz);
        if(!x.isFinite())throw new IllegalArgumentException("nonfinite");
        hash=31*hash+Math.round(xx*10000)+Math.round(yy*10000);
        if(corner==0){f.p.set(x);f.u=Math.round(u*512);f.v=Math.round(v*512);}
        if(corner==1)x.sub(f.p,f.a).mul(.5f);
        corner=(corner+1)%4;
        if(corner!=0)return;
        x.sub(f.p,f.b).mul(.5f);
        f.p.add(f.a).add(f.b);f.a.cross(f.b,f.n);
        if(f.n.lengthSquared()<1e-21f)return;
        f.n.normalize();
        int k=(int)(Math.abs(f.p.dot(f.n))*32);
        for(int j=k-1;j<=k+1;j++)for(Face g=bins[j&1023];g!=null;g=g.next){
            if(Math.abs(f.n.dot(g.n))<.999999f)continue;
            f.p.sub(g.p,delta);
            if(Math.abs(delta.dot(f.n))>.000035f||Math.abs(delta.dot(g.n))>.000035f)continue;
            if(cross(f,g,f.a)&&cross(f,g,f.b)&&cross(g,f,g.a)&&cross(g,f,g.b)){
                hits++;
                if(hits==1)sample=frames+"/"+f.u+","+f.v+"/"+g.u+","+g.v;
            }
        }
        f.next=bins[k&1023];bins[k&1023]=f;size++;
    }
    public VertexConsumer vertex(float x,float y,float z){return this;}
    public VertexConsumer color(int r,int g,int b,int a){return this;}
    public VertexConsumer texture(float u,float v){return this;}
    public VertexConsumer overlay(int u,int v){return this;}
    public VertexConsumer light(int u,int v){return this;}
    public VertexConsumer normal(float x,float y,float z){return this;}
}