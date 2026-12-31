package dev.wildbonds.client;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumer;
import java.util.*;
import org.joml.Vector3f;

final class EyeCheck implements VertexConsumer {
    final List<Vector3f> vertices=new ArrayList<>();
    static int tests,blocked;
    @Override public void vertex(float x,float y,float z,int color,float u,float v,int overlay,int light,float nx,float ny,float nz){
        if(!Float.isFinite(u+v+x+y+z) || u<0 || v<0 || u>1 || v>1)throw new AssertionError("UV dos olhos");
        vertices.add(new Vector3f(x,y,z));
    }
    @Override public VertexConsumer vertex(float x,float y,float z){throw new AssertionError();}
    @Override public VertexConsumer color(int r,int g,int b,int a){throw new AssertionError();}
    @Override public VertexConsumer texture(float u,float v){throw new AssertionError();}
    @Override public VertexConsumer overlay(int u,int v){throw new AssertionError();}
    @Override public VertexConsumer light(int u,int v){throw new AssertionError();}
    @Override public VertexConsumer normal(float x,float y,float z){throw new AssertionError();}

    boolean hidden(Vector3f origin,Vector3f dir){
        var u=new Vector3f();var v=new Vector3f();var n=new Vector3f();var p=new Vector3f();
        for(int i=0;i<vertices.size();i+=4){
            var a=vertices.get(i);
            vertices.get(i+1).sub(a,u);vertices.get(i+3).sub(a,v);
            u.cross(v,n);
            float den=n.dot(dir);
            if(Math.abs(den)<1.e-9f)continue;
            float t=(n.dot(a)-n.dot(origin))/den;
            if(t<=0)continue;
            p.set(origin).fma(t,dir).sub(a);
            if(p.dot(u)>0 && p.dot(u)<u.lengthSquared() && p.dot(v)>0 && p.dot(v)<v.lengthSquared())return true;
        }
        return false;
    }
    static void test(HeritageMesh b,String id){
        var s=new MatrixStack();var hull=new EyeCheck();var eyes=new EyeCheck();
        b.parts.getChild("head").render(s,hull,0,0);
        for(int k=-1;k<=1;k++){
            eyes.vertices.clear();
            CornerEye.render(b,s.peek(),eyes,0,0,CoatPreview.ORIGINAL,new Gaze(k,0,0,0),0);
            if(eyes.vertices.size()!=32)throw new AssertionError(id);
            for(int q=4;q<32;q+=8){
                int side=q<16?-1:1;
                boolean temple=(q&8)!=0;
                var a=eyes.vertices.get(q); var opposite=eyes.vertices.get(q+2);
                var center=new Vector3f(a).lerp(opposite,.5f);
                var dir=temple?new Vector3f(side,0,0):new Vector3f(0,0,-1);
                tests++;
                if(hull.hidden(center,dir)){
                    if(side==1)System.out.println("OCCLUDED "+id+" "+b.young+" "+temple+" "+k);
                    blocked++;
                }
            }
        }
        eyes.vertices.clear();
        CornerEye.render(b,s.peek(),eyes,0,0,CoatPreview.ORIGINAL,Gaze.PORTRAIT,1);
        if(eyes.vertices.size()!=16)throw new AssertionError(id+" pálpebra");
    }
    static void report(){System.out.println("EYE CHECK "+tests+" blocked "+blocked);}
}
