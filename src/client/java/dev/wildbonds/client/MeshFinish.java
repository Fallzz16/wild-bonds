package dev.wildbonds.client;

import dev.wildbonds.client.mixin.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPart.*;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.util.Identifier;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import java.io.IOException;
import java.util.*;

/** Acabamento na criação da malha. Não altera pivôs, poses, dimensões de IK ou atlas. */
final class MeshFinish {
    private static final boolean AUDIT=Boolean.getBoolean("wb.mesh.audit");
    private static final float SEAM=.055f, GAP=.03f;
    private int boxes, trimmed, removed, separated, opaque, clipped, buried;
    private final FaceWindow window=new FaceWindow();
    private int before,after;
    private final NativeImage atlas;
    private MeshFinish(NativeImage atlas){this.atlas=atlas;}

    static ModelPart finish(ModelPart root,Identifier texture){
        try(var input=MinecraftClient.getInstance().getResourceManager().open(texture);
            var image=NativeImage.read(input)){
            var pass=new MeshFinish(image);
            if(root.hasChild("quills") && texture.getPath().startsWith("textures/entity/mutations/"))
                sheets(root.getChild("quills"));
            pass.visit(root,"",null);
            if(AUDIT)
                System.out.println("WBMESH "+texture+" "+pass.boxes+" "+pass.opaque+" "+pass.trimmed+" "+pass.removed+" "+pass.separated+" "+pass.clipped+" "+pass.buried+" "+pass.before+" "+pass.after);
        }catch(IOException e){
            dev.wildbonds.core.WildBonds.LOG.warn("Malha original preservada para {}",texture,e);
        }
        return root;
    }

    // Pele sem descarte de faces. A lâmina ocupa o plano médio e a nervura mantém volume.
    private static void sheets(ModelPart quills){
        for(var part:((PartCubes)(Object)quills).wildbonds$children().values()){
            for(var cube:((PartCubes)(Object)part).wildbonds$cubes()){
                var access=(CubeFaces)(Object)cube;
                for(var q:access.wildbonds$faces()){
                    if(q.direction.y>-.99f)continue;
                    var v=q.vertices;
                    float width=Math.abs(v[0].pos.x-v[2].pos.x);
                    if(width<1.4f||Math.abs(v[0].pos.z-v[2].pos.z)<3.5f)continue;
                    for(int i=0;i<4;i++)
                        v[i]=new Vertex(new Vector3f(v[i].pos).setComponent(1,0),v[i].u,v[i].v);
                    access.wildbonds$faces(new Quad[]{q});
                    break;
                }
            }
        }
    }

    // Só os filhos geométricos rígidos usam o referencial do pai.
    private void visit(ModelPart part,String name,List<Box> parent){
        var pieces=(PartCubes)(Object)part;
        List<Box> group=parent==null?new ArrayList<>():parent;
        for(var cube:pieces.wildbonds$cubes()){
            var box=new Box(cube,parent==null?null:part);
            if(box.valid())group.add(box);
        }
        var children=pieces.wildbonds$children();
        var names=new ArrayList<>(children.keySet());
        Collections.sort(names);
        for(var key:names){
            var child=children.get(key);
            boolean rigid=!name.equals("quills") && parent==null && !name.isEmpty()
                && (numbered(key,"facet")||numbered(key,"box")||numbered(key,"c")||numbered(key,"p"))
                && child.xScale>0 && child.yScale>0 && child.zScale>0;
            visit(child,key,rigid?group:null);
        }
        if(parent==null && group.size()>1){
            if(AUDIT)before+=conflicts(group,false);
            group.sort(Comparator.comparingDouble(b->-b.volume()));
            for(int i=0;i<group.size();i++){
                var b=group.get(i);
                if((name.equals("body")||name.equals("rump"))&&i>0)
                    b.lowRelief(group.get(0));
                for(int j=0;j<i;j++)b.against(group.get(j));
                // Uma aresta nova pode alcançar uma peça já colocada.
                // Reavalie os contatos com as dimensões efetivas, antes dos UVs.
                for(int iteration=0;iteration<5;iteration++){
                    boolean adjusted=false;
                    for(int j=0;j<i;j++)adjusted|=b.separate(group.get(j));
                    if(!adjusted)break;
                }
                b.bake();
                if(AUDIT)b.check();
            }
            // Os recortes são feitos depois de fixar todos os planos de contato.
            for(var b:group)b.skin(group);
            if(AUDIT)after+=conflicts(group,true);
        }
    }
    private static boolean numbered(String name,String prefix){
        return name.startsWith(prefix)&&name.length()>prefix.length()&&Character.isDigit(name.charAt(prefix.length()));
    }
    // Uma membrana vazada nunca pode ocultar outra peça.
    private boolean solid(Quad face){
        float l=1,t=1,r=0,b=0;
        for(var v:face.vertices){
            l=Math.min(l,v.u);t=Math.min(t,v.v);r=Math.max(r,v.u);b=Math.max(b,v.v);
        }
        if(l<0||t<0||r>1||b>1)return false;
        int w=atlas.getWidth(),h=atlas.getHeight();
        for(int y=(int)(t*h);y<Math.ceil(b*h);y++)
            for(int x=(int)(l*w);x<Math.ceil(r*w);x++)
                if((atlas.getColor(x,y)>>>24)!=255)return false;
        return true;
    }

    // Auditoria sobre os vértices finais, independente da resolução de encaixes.
    private record Surface(Vector3f p,Vector3f u,Vector3f v,Vector3f normal){
        boolean overlap(Surface b,Vector3f a){
            float reach=Math.abs(u.dot(a))+Math.abs(v.dot(a))+Math.abs(b.u.dot(a))+Math.abs(b.v.dot(a));
            return Math.abs(p.dot(a)-b.p.dot(a))<reach-.001f*a.length();
        }
        boolean clashes(Surface b){
            return Math.abs(normal.dot(b.normal))>.999999f &&
                Math.abs(normal.dot(p)-normal.dot(b.p))<.012f &&
                overlap(b,u)&&overlap(b,v)&&overlap(b,b.u)&&overlap(b,b.v);
        }
    }
    private static int conflicts(List<Box> group,boolean finalMesh){
        var seen=new ArrayList<Surface>();
        int count=0;
        for(var b:group){
            int previous=seen.size();
            for(var quad:b.access.wildbonds$faces()){
                var v=quad.vertices;
                for(var q:v)if(!q.pos.isFinite() || !Float.isFinite(q.u) || !Float.isFinite(q.v)
                    || q.u<-.0001f || q.v<-.0001f || q.u>1.0001f || q.v>1.0001f)
                    throw new IllegalStateException("Vértice ou UV fora do atlas");
                var p=b.rotate(new Vector3f(v[0].pos).sub(b.localCenter)).add(b.center);
                var u=b.rotate(new Vector3f(v[1].pos).sub(v[0].pos)).mul(.5f);
                var t=b.rotate(new Vector3f(v[3].pos).sub(v[0].pos)).mul(.5f);
                var normal=new Vector3f(u).cross(t).normalize();
                if(!normal.isFinite())throw new IllegalStateException("Face degenerada");
                var surface=new Surface(p.add(u).add(t),u,t,normal);
                for(int j=0;j<previous;j++)if(surface.clashes(seen.get(j))){
                    if(finalMesh && count==0)System.out.println("WBCONTACT "+surface+" / "+seen.get(j));
                    count++;
                }
                seen.add(surface);
            }
        }
        return count;
    }

    private final class Box {
        final CubeFaces access;
        final Quad[] faces;
        final Vector3f[] axis={new Vector3f(1,0,0),new Vector3f(0,1,0),new Vector3f(0,0,1)};
        final Vector3f scale=new Vector3f(1),localCenter=new Vector3f();
        final Vector3f center=new Vector3f(),half=new Vector3f();
        final float[] move=new float[6];
        boolean solid=true;
        Box(Cuboid cube,ModelPart part){
            access=(CubeFaces)(Object)cube;
            faces=access.wildbonds$faces();
            var lo=new Vector3f(Float.POSITIVE_INFINITY);
            var hi=new Vector3f(Float.NEGATIVE_INFINITY);
            for(var q:faces){
                for(var v:q.vertices){lo.min(v.pos);hi.max(v.pos);}
                solid=solid&&solid(q);
            }
            center.set(lo).add(hi).mul(.5f);
            localCenter.set(center);
            half.set(hi).sub(lo).mul(.5f);
            if(part!=null){
                scale.set(part.xScale,part.yScale,part.zScale);
                center.mul(scale);
                half.mul(scale);
                var rot=new Quaternionf().rotationZYX(part.roll,part.yaw,part.pitch);
                for(var a:axis)a.rotate(rot);
                center.rotate(rot).add(part.pivotX,part.pivotY,part.pivotZ);
            }
            boxes++;
            if(solid)opaque++;
        }
        boolean valid(){return faces.length==6 && half.x>.005f && half.y>.005f && half.z>.005f;}
        float volume(){return half.x*half.y*half.z;}
        float span(Vector3f n,int skip){
            float r=0;
            for(int i=0;i<3;i++)if(i!=skip)r+=half.get(i)*Math.abs(n.dot(axis[i]));
            return r;
        }
        // Só abaixa a saliência quando a base inteira se apoia em uma face rígida.
        // Nunca projeta patas, articulações ou detalhes que cruzam a silhueta.
        void lowRelief(Box base){
            if(!solid||!base.solid||volume()>.12f*base.volume())return;
            var delta=new Vector3f(center).sub(base.center);
            for(int i=0;i<3;i++){
                var n=base.axis[i];
                float pos=delta.dot(n), depth=base.half.get(i);
                for(int a=0;a<3;a++){
                    float dot=n.dot(axis[a]);
                    if(Math.abs(dot)<.99999f)continue;
                    float rise=Math.abs(pos)+half.get(a)-depth;
                    if(rise<.24f||rise>1.45f||rise>half.get(a)*1.65f)continue;
                    for(int k=0;k<3;k++)if(k!=i &&
                        Math.abs(delta.dot(base.axis[k]))+span(base.axis[k],-1)>base.half.get(k)-.06f)return;
                    float shift=-Math.copySign(rise*.54f,pos*dot);
                    for(var q:faces)for(int j=0;j<4;j++){
                        var v=q.vertices[j];
                        var p=new Vector3f(v.pos);
                        p.setComponent(a,p.get(a)+shift/scale.get(a));
                        q.vertices[j]=new Vertex(p,v.u,v.v);
                    }
                    center.fma(shift,axis[a]);
                    localCenter.setComponent(a,localCenter.get(a)+shift/scale.get(a));
                    return;
                }
            }
        }
        void against(Box other){
            if(center.distanceSquared(other.center)>2*(half.lengthSquared()+other.half.lengthSquared()))return;
            var delta=new Vector3f(center).sub(other.center);
            for(int i=0;i<3;i++){
                var n=axis[i];
                if(Math.abs(delta.dot(n))>=half.get(i)+other.span(n,-1)+GAP)return;
                var m=other.axis[i];
                if(Math.abs(delta.dot(m))>=other.half.get(i)+span(m,-1)+GAP)return;
            }
            for(int side=0;side<6;side++){
                int a=side/2, sign=side%2*2-1;
                var normal=axis[a];
                float depth=half.get(a)*2;
                boolean inside=other.solid;
                for(int j=0;j<3;j++){
                    var n=other.axis[j];
                    float dot=sign*n.dot(normal);
                    float p=delta.dot(n)+half.get(a)*dot;
                    float limit=other.half.get(j)-span(n,a)-SEAM;
                    if(Math.abs(p)>limit)inside=false;
                    else if(Math.abs(dot)>.00001f)
                        depth=Math.min(depth,(limit+Math.copySign(1f,dot)*p)/Math.abs(dot));
                }
                if(inside && depth>.025f)move[side]=Math.min(move[side],-depth);
            }
        }

        float extent(int i){
            return half.get(i)+Math.max(0,Math.max(move[i*2],move[i*2+1]));
        }
        boolean meets(Box b,int a,int j){
            // Quatro eixos tangenciais das duas faces, incluindo quinas já ajustadas.
            for(int k=0;k<3;k++)if(k!=a){
                var u=axis[k];
                float sum=extent(k);
                for(int q=0;q<3;q++)if(q!=j)sum+=b.extent(q)*Math.abs(u.dot(b.axis[q]));
                if(Math.abs(center.dot(u)-b.center.dot(u))>=sum-.0002f)return false;
            }
            return true;
        }
        boolean separate(Box other){
            if(other.access.wildbonds$faces().length==0 ||
                center.distanceSquared(other.center)>2.1f*(half.lengthSquared()+other.half.lengthSquared())+.3f)return false;
            boolean changed=false;
            for(int a=0;a<3;a++)for(int j=0;j<3;j++){
                var n=axis[a];
                float parallel=n.dot(other.axis[j]);
                if(Math.abs(parallel)<.999998f)continue;
                float shift=center.dot(n)-other.center.dot(n);
                if(Math.abs(shift)>extent(a)+other.extent(j)+GAP)continue;
                for(int side=a*2;side<a*2+2;side++){
                    if(move[side]<0)continue;
                    int sign=(side&1)*2-1;
                    for(int t=2*j;t<2*j+2;t++){
                        if(other.move[t]<0)continue;
                        float gap=half.get(a)+move[side]+sign*(shift-((t&1)*2-1)*parallel*(other.half.get(j)+other.move[t]));
                        if(Math.abs(gap)>=.018f || !meets(other,a,j) || !other.meets(this,j,a))continue;
                        move[side]+=GAP-gap;
                        changed=true;
                    }
                }
            }
            return changed;
        }

        void bake(){
            boolean changed=false;
            for(int i=0;i<3;i++){
                int k=i*2;
                if(move[k]+move[k+1]<=-2*half.get(i)+.0001f){
                    access.wildbonds$faces(new Quad[0]);
                    removed+=6;
                    return;
                }
                if(move[k]!=0||move[k+1]!=0)changed=true;
            }
            if(!changed)return;
            var keep=new ArrayList<Quad>(6);
            for(float d:move){if(d<0)trimmed++;else if(d>0)separated++;}
            for(var q:faces){
                var src=q.vertices.clone();
                int normal=axisOf(q.direction);
                float mid=src[0].pos.get(normal);
                // A posição de referência não pode depender das faces já recortadas.
                int side=mid>localCenter.get(normal)?1:0;
                float displacement=move[normal*2+side]/scale.get(normal);
                if(displacement<0){removed++;continue;}
                // Recorte afim de UV. As marcas da pele continuam no mesmo lugar.
                for(int i=0;i<4;i++){
                    var v=src[i];
                    var p=new Vector3f(v.pos);
                    float u=v.u,w=v.v;
                    p.setComponent(normal,mid+(side*2-1)*displacement);
                    for(int offset=1;offset<=3;offset+=2){
                        var to=src[(i+offset)%4];
                        var edge=new Vector3f(to.pos).sub(v.pos);
                        int a=axisOf(edge);
                        float len=edge.get(a);
                        float amount=move[a*2+(len<0?1:0)]/scale.get(a);
                        float t=-amount/Math.abs(len);
                        p.setComponent(a,v.pos.get(a)+(len<0?amount:-amount));
                        if(t>0){u+=(to.u-v.u)*t;w+=(to.v-v.v)*t;}
                    }
                    q.vertices[i]=new Vertex(p,u,w);
                }
                keep.add(q);
            }
            if(keep.size()!=6)access.wildbonds$faces(keep.toArray(Quad[]::new));
        }
        // Converte do espaço da peça para o espaço comum do osso, inclusive
        // em caixas inclinadas. Os vetores de aresta não recebem a translação.
        Vector3f rotate(Vector3f delta){
            delta.mul(scale);
            return new Vector3f(axis[0]).mul(delta.x).fma(delta.y,axis[1]).fma(delta.z,axis[2]);
        }

        void skin(List<Box> group){
            var live=access.wildbonds$faces();
            if(live.length==0)return;
            int n=0;
            for(var face:live){
                var v=face.vertices;
                var p=rotate(new Vector3f(v[0].pos).sub(localCenter)).add(center);
                var u=rotate(new Vector3f(v[1].pos).sub(v[0].pos));
                var t=rotate(new Vector3f(v[3].pos).sub(v[0].pos));
                window.reset();
                for(var cover:group){
                    if(cover==this || !cover.solid ||
                        center.distanceSquared(cover.center)>2*(half.lengthSquared()+cover.half.lengthSquared()))continue;
                    float x=p.x-cover.center.x,y=p.y-cover.center.y,z=p.z-cover.center.z;
                    boolean candidate=true;
                    for(int i=0;i<3;i++){
                        var normal=cover.axis[i];
                        if(!window.plane(i,normal.dot(x,y,z),normal.dot(u),normal.dot(t),cover.half.get(i)-.018f)){
                            candidate=false;break;
                        }
                    }
                    if(candidate)window.trim();
                    if(window.empty())break;
                }
                if(window.empty()){
                    buried++;removed++;
                    continue;
                }
                if(!window.full()){
                    clipped++;
                    var a=v[0];var b=v[1];var d=v[3];
                    var du=new Vector3f(b.pos).sub(a.pos);
                    var dv=new Vector3f(d.pos).sub(a.pos);
                    for(int i=0;i<4;i++){
                        float s=i==1||i==2?window.right:window.left;
                        float h=i>=2?window.bottom:window.top;
                        var pt=new Vector3f(a.pos).fma(s,du).fma(h,dv);
                        float tx=a.u+s*(b.u-a.u)+h*(d.u-a.u);
                        float ty=a.v+s*(b.v-a.v)+h*(d.v-a.v);
                        v[i]=new Vertex(pt,tx,ty);
                    }
                }
                live[n++]=face;
            }
            if(n!=live.length)access.wildbonds$faces(Arrays.copyOf(live,n));
        }

        void check(){
            var lo=new Vector3f(Float.POSITIVE_INFINITY);
            var hi=new Vector3f(Float.NEGATIVE_INFINITY);
            for(var face:access.wildbonds$faces())for(var v:face.vertices){
                if(!v.pos.isFinite()||!Float.isFinite(v.u)||!Float.isFinite(v.v))
                    throw new IllegalStateException("Vértice ou UV inválido");
                lo.min(v.pos);hi.max(v.pos);
            }
            for(var face:access.wildbonds$faces())for(var v:face.vertices)for(int i=0;i<3;i++){
                float x=v.pos.get(i);
                if(x!=lo.get(i)&&x!=hi.get(i))throw new IllegalStateException("Aresta aberta após recorte");
            }
        }
        int axisOf(Vector3f v){return Math.abs(v.x)>.00001f?0:Math.abs(v.y)>.00001f?1:2;}
    }
}
