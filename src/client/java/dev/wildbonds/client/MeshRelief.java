package dev.wildbonds.client;

import java.util.*;
import net.minecraft.client.model.Dilation;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/** Separa faces paralelas uma vez na montagem, no referencial de cada osso. */
final class MeshRelief {
    private static final float GAP=1f/32;
    private final Map<String,List<Plane>> planes=new HashMap<>();
    private record Plane(Vector3f center,Vector3f normal,Vector3f u,Vector3f v) {
        boolean meets(Plane b){
            if(Math.abs(normal.dot(b.normal))<.999999f)return false;
            float distance=normal.dot(center)-normal.dot(b.center);
            if(Math.abs(distance)>=GAP-.00001f)return false;
            return along(u,b)&&along(v,b)&&b.along(b.u,this)&&b.along(b.v,this);
        }
        boolean along(Vector3f axis,Plane b){
            return Math.abs(axis.dot(center)-axis.dot(b.center))<
                axis.lengthSquared()+Math.abs(axis.dot(b.u))+Math.abs(axis.dot(b.v))-.00001f;
        }
    }
    // O lado oposto fica no lugar. Não se engrossa uma peça inteira para
    // resolver o contato de uma única face.
    record Fit(Dilation dilation,Vector3f position){}
    Fit fit(HeritageShape.Piece p){
        String group=switch(p.part()){
            case "ring","ruff" -> "body";
            case "ruffFace" -> "head";
            default -> p.part();
        };
        var previous=planes.computeIfAbsent(group,k->new ArrayList<>());
        var q=new Quaternionf().rotationZYX(p.roll(),p.yaw(),p.pitch());
        Vector3f[] axes={new Vector3f(1,0,0).rotate(q),new Vector3f(0,1,0).rotate(q),new Vector3f(0,0,1).rotate(q)};
        float[] half={p.w()*p.sx()*.5f,p.h()*p.sy()*.5f,p.d()*p.sz()*.5f};
        float[] extra=new float[6];
        var pivot=new Vector3f();
        var radius=new Vector3f();
        Plane[] faces=new Plane[6];
        for(int pass=0;pass<=12;pass++){
            int mask=0;
            pivot.set(p.x(),p.y(),p.z());
            for(int i=0;i<3;i++){
                float lo=extra[i*2],hi=extra[i*2+1];
                pivot.fma((hi-lo)*.5f,axes[i]);
                radius.setComponent(i,half[i]+(lo+hi)*.5f);
            }
            for(int i=0;i<3;i++){
                int j=(i+1)%3,k=(i+2)%3;
                Vector3f u=new Vector3f(axes[j]).mul(radius.get(j)), v=new Vector3f(axes[k]).mul(radius.get(k));
                for(int side=0;side<2;side++){
                    var pos=new Vector3f(pivot).fma((side*2-1)*radius.get(i),axes[i]);
                    var face=faces[2*i+side]=new Plane(pos,axes[i],u,v);
                    for(var old:previous)if(face.meets(old)){mask|=1<<(2*i+side);break;}
                }
            }
            if(mask==0||pass==12)break;
            for(int i=0;i<6;i++)if((mask&(1<<i))!=0)extra[i]+=GAP;
        }
        Collections.addAll(previous,faces);
        return new Fit(new Dilation(radius.x-p.w()*.5f,radius.y-p.h()*.5f,radius.z-p.d()*.5f),pivot);
    }
}
