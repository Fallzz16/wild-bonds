package dev.wildbonds.client;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;

/** Secciona as faces existentes nos dois pivôs. A costura compartilha
 * posições e UVs, sem uma segunda caixa, folga ou textura sobreposta. */
final class LimbMesh {
    static class Forward implements VertexConsumer {
        VertexConsumer target;
        @Override public void vertex(float x,float y,float z,int color,float u,float v,int overlay,int light,float nx,float ny,float nz) {
            target.vertex(x,y,z,color,u,v,overlay,light,nx,ny,nz);
        }
        @Override public VertexConsumer vertex(float x,float y,float z) {return target.vertex(x,y,z);}
        @Override public VertexConsumer color(int r,int g,int b,int a) {return target.color(r,g,b,a);}
        @Override public VertexConsumer texture(float u,float v) {return target.texture(u,v);}
        @Override public VertexConsumer overlay(int u,int v) {return target.overlay(u,v);}
        @Override public VertexConsumer light(int u,int v) {return target.light(u,v);}
        @Override public VertexConsumer normal(float x,float y,float z) {return target.normal(x,y,z);}
    }

    private static final class Point {
        final Vector3f src=new Vector3f(),pos=new Vector3f();
        float t,u,v;
        void set(Point p) {
            src.set(p.src);t=p.t;u=p.u;v=p.v;
        }
        void cut(Point a,Point b,float h) {
            float f=(h-a.t)/(b.t-a.t);
            a.src.lerp(b.src,f,src);
            u=a.u+(b.u-a.u)*f;v=a.v+(b.v-a.v)*f;t=h;
        }
    }
    private static Point[] points(int n) {
        Point[] out=new Point[n];
        for(int i=0;i<n;i++) out[i]=new Point();
        return out;
    }
    private final Matrix4f fromView=new Matrix4f();
    private final Point[] source=points(4),first=points(8),second=points(8);
    private final Vector3f hip=new Vector3f(),knee=new Vector3f(),ankle=new Vector3f(),foot=new Vector3f();
    private final Vector3f dx=new Vector3f(),dz=new Vector3f(),scratch=new Vector3f(),normal=new Vector3f(),edge=new Vector3f();
    private float centerX,centerZ,height,bottom,bend,pad,weight;
    private final Output output=new Output();

    VertexConsumer bind(VertexConsumer v) {
        output.target=v;
        output.count=0;
        return output;
    }

    private static void center(Matrix4f world,Vec3d origin,Vec3d point,Vector3f result) {
        world.transformPosition((float)(point.x-origin.x),(float)(point.y-origin.y),(float)(point.z-origin.z),result);
    }
    VertexConsumer prepare(VertexConsumer target,Matrix4f world,Matrix4f matrix,Vec3d origin,
                           Vec3d root,Vec3d joint,Vec3d heel,Vec3d sole,Vector3f side,Vector3f back,
                           float x,float height,float bottom,float z,float bend,float pad,float weight) {
        matrix.invert(fromView);
        centerX=x;centerZ=z;this.height=height;this.bottom=bottom;this.bend=bend;this.pad=pad;this.weight=weight;
        center(world,origin,root,hip);
        center(world,origin,joint,knee);
        center(world,origin,heel,ankle);
        center(world,origin,sole,foot);
        world.transformDirection(side,dx);
        world.transformDirection(back,dz);
        return bind(target);
    }

    private void skin(Point p) {
        fromView.transformPosition(p.src,scratch);
        float t=p.t;
        if(t<0) hip.lerp(foot,t*.4f,p.pos).fma(t*.6f/(1-pad),foot.sub(ankle,edge));
        else if(t<bend) hip.lerp(knee,t/bend,p.pos);
        else if(t<pad) knee.lerp(ankle,(t-bend)/(pad-bend),p.pos);
        else ankle.lerp(foot,(t-pad)/(1-pad),p.pos);
        float narrow=1-.014f*Math.max(0,1-Math.abs(t-bend)/.29f);
        p.pos.fma((scratch.x-centerX)*narrow,dx).fma((scratch.z-centerZ)*narrow,dz);
        p.pos.lerp(p.src,1-weight);
    }

    private static int clip(Point[] input,int n,Point[] output,float plane,boolean lower) {
        int count=0;
        Point a=input[n-1];
        for(int i=0;i<n;i++) {
            Point b=input[i];
            if((a.t<plane && b.t>plane) || (a.t>plane && b.t<plane)) output[count++].cut(a,b,plane);
            if(lower?b.t>=plane:b.t<=plane) output[count++].set(b);
            a=b;
        }
        return count;
    }

    private final class Output extends Forward {
        int count,color,overlay,light;
        Output() {}

        @Override public void vertex(float x,float y,float z,int color,float u,float v,int overlay,int light,
                                     float nx,float ny,float nz) {
            Point p=source[count++];
            p.src.set(x,y,z);p.u=u;p.v=v;
            p.t=(fromView.m01()*x+fromView.m11()*y+fromView.m21()*z+fromView.m31()-bottom)/height;
            if(Math.abs(p.t-bend)<.0001f)p.t=bend;
            if(Math.abs(p.t-pad)<.0001f)p.t=pad;
            if(count<4)return;
            count=0;
            this.color=color;this.overlay=overlay;this.light=light;
            float low=source[0].t,high=low;
            for(Point q:source) { low=Math.min(low,q.t);high=Math.max(high,q.t); }
            source[1].src.sub(source[0].src,edge);
            source[3].src.sub(source[0].src,scratch);
            boolean flip=edge.cross(scratch,normal).dot(nx,ny,nz)<0;
            if(low<bend && high>bend) {
                draw(first,clip(source,4,first,bend,false),flip);
                int n=clip(source,4,first,bend,true);
                if(high>pad) {
                    draw(second,clip(first,n,second,pad,false),flip);
                    draw(second,clip(first,n,second,pad,true),flip);
                } else draw(first,n,flip);
            } else if(low<pad && high>pad) {
                draw(first,clip(source,4,first,pad,false),flip);
                draw(first,clip(source,4,first,pad,true),flip);
            } else draw(source,4,flip);
        }

        private void draw(Point[] polygon,int n,boolean flip) {
            if(n<3)return;
            for(int i=0;i<n;i++)skin(polygon[i]);
            polygon[1].pos.sub(polygon[0].pos,edge);
            polygon[n-1].pos.sub(polygon[0].pos,scratch);
            edge.cross(scratch,normal);
            if(!(normal.lengthSquared()>1e-17f))return;
            normal.normalize(flip?-1:1);
            // ModelPart é desenhado em QUADS. A última face pode ser triangular.
            for(int i=1;i+1<n;i+=2) {
                emit(polygon[0]);emit(polygon[i]);emit(polygon[i+1]);emit(polygon[Math.min(n-1,i+2)]);
            }
        }
        private void emit(Point q) {
            target.vertex(q.pos.x,q.pos.y,q.pos.z,color,q.u,q.v,overlay,light,normal.x,normal.y,normal.z);
        }
    }
}
