package dev.wildbonds.client;

import java.util.ArrayList;
import java.util.Arrays;
import net.minecraft.client.render.VertexConsumer;
import org.joml.Vector3f;

/**
 * Complementa o relevo fixo de superficies.py. A sela, as juntas e os olhos só
 * têm um espaço comum depois de ModelPart aplicar a pose do quadro atual.
 * Usado apenas durante o desenho síncrono dos cuboides de um único híbrido.
 */
final class HybridSurfaces implements VertexConsumer {
    private static final ThreadLocal<Workspace> LOCAL=ThreadLocal.withInitial(Workspace::new);
    private final VertexConsumer target;
    private final Workspace work;

    HybridSurfaces(VertexConsumer target) {
        this.target=target;
        work=LOCAL.get();
        work.reset();
    }

    private static final class Corner {
        final Vector3f pos=new Vector3f();
        float u,v;
    }

    private static final class Face {
        final Vector3f center=new Vector3f(), normal=new Vector3f();
        final Vector3f u=new Vector3f(), v=new Vector3f();
        Face next;

        // Semieixos do quadrilátero, inclusive sob escala não uniforme.
        boolean covers(Vector3f axis,Face other,Vector3f delta) {
            float radius=Math.abs(axis.dot(u))+Math.abs(axis.dot(v))
                +Math.abs(axis.dot(other.u))+Math.abs(axis.dot(other.v));
            return Math.abs(axis.dot(delta)) < radius - .00001f*axis.length();
        }

        boolean overlaps(Face other,Vector3f delta,Vector3f axis,float tolerance) {
            if (Math.abs(normal.dot(other.normal))<.9999985f) return false;
            center.sub(other.center,delta);
            // As duas orientações contam no material sem descarte de faces.
            if (Math.abs(delta.dot(normal))>tolerance || Math.abs(delta.dot(other.normal))>tolerance) return false;
            // Eixos separadores. Duas peças que apenas dividem uma aresta ficam intactas.
            return covers(normal.cross(u,axis),other,delta)
                && covers(normal.cross(v,axis),other,delta)
                && covers(other.normal.cross(other.u,axis),other,delta)
                && covers(other.normal.cross(other.v,axis),other,delta);
        }
    }

    // Reutiliza a memória entre montarias, sem guardar entidades, texturas ou buffers.
    private static final class Workspace {
        final Corner[] corners={new Corner(),new Corner(),new Corner(),new Corner()};
        // Planos quase paralelos só podem cair em eixos dominantes diferentes
        // quando duas componentes da normal estão praticamente empatadas.
        private static final int SIZE=512;
        final Face[] bins=new Face[3*SIZE];
        final ArrayList<Face> pool=new ArrayList<>();
        final Vector3f origin=new Vector3f(), delta=new Vector3f(), axis=new Vector3f();
        int count,corner;
        float step;

        void reset() {
            Arrays.fill(bins,null);
            count=corner=0;
        }

        float depth() {
            Vector3f a=corners[0].pos, b=corners[1].pos, c=corners[2].pos, d=corners[3].pos;
            if (count==0) {
                origin.set(a);
                // A precisão do buffer de profundidade cai com a distância. Todas
                // as camadas do animal usam o mesmo passo, mesmo em peças longas.
                float distance=Math.max(1,origin.length());
                step=Math.max(.00055f/distance,.0000025f*distance);
            }
            if (count==pool.size()) pool.add(new Face());
            Face face=pool.get(count);
            b.sub(a,face.u).mul(.5f);
            d.sub(a,face.v).mul(.5f);
            // A normal de iluminação pode ser suavizada nas juntas.
            // Para o teste de plano importa a orientação geométrica.
            face.u.cross(face.v,face.normal);
            if (face.u.lengthSquared()<1e-12f || face.v.lengthSquared()<1e-12f
                    || !(face.normal.lengthSquared()>1e-24f)) return 1;
            face.normal.normalize();
            // Em vistas rasantes um passo radial pode deixar duas superfícies
            // no mesmo plano. Limite a compensação ao alcance de oito passos.
            float incidence=Math.abs(a.dot(face.normal));
            float stride=Math.max(step,Math.min(8*step,.000078f/Math.max(.00001f,incidence)));
            float spacing=stride*incidence;
            float tolerance=Math.max(.000047f,Math.min(.8f*spacing,.00028f));
            float x=Math.abs(face.normal.x),y=Math.abs(face.normal.y),z=Math.abs(face.normal.z);
            int axisIndex=x>=y && x>=z?0:y>=z?1:2;
            float largest=Math.max(x,Math.max(y,z));
            // |dot| >= .999999 implica distância entre normais (até sinal)
            // de cerca de .00142. Inclua as duas margens e o erro de float.
            int mask=(largest-x<.004f?1:0)|(largest-y<.004f?2:0)|(largest-z<.004f?4:0);
            int bin,layer=0;
            float scale;
            // Reavalia o plano já corrigido para não empurrar uma peça sobre
            // uma terceira. O limite evita deslocamentos grandes em ângulos rasantes.
            do {
                scale=1-layer*stride;
                // A flexão do apoio pode tirar o quarto canto do plano. Use o
                // centro dos mesmos semieixos que definem a normal e o teste SAT.
                face.center.set(a).add(face.u).add(face.v).mul(scale);
                float plane=Math.abs(face.center.sub(origin,delta).dot(face.normal));
                bin=(int)(plane*32);
                layer++;
            } while (layer<9 && occupied(face,bin,tolerance,mask));
            face.u.mul(scale);
            face.v.mul(scale);
            int index=axisIndex*SIZE+(bin & (SIZE-1));
            face.next=bins[index];
            bins[index]=face;
            count++;
            // O mesmo fator nos quatro cantos muda somente a profundidade
            // na projeção em perspectiva, sem abrir frestas na silhueta.
            return scale;
        }

        private boolean occupied(Face face,int bin,float tolerance,int mask) {
            int reach=Math.max(1,(int)Math.ceil(tolerance*32));
            for(;mask!=0;mask&=mask-1) {
                int first=Integer.numberOfTrailingZeros(mask)*SIZE;
                for (int i=bin-reach;i<=bin+reach;i++) {
                    for (Face old=bins[first+(i & (SIZE-1))];old!=null;old=old.next) {
                        if (face.overlaps(old,delta,axis,tolerance)) return true;
                    }
                }
            }
            return false;
        }
    }

    // ModelPart.Cuboid entrega quatro vértices consecutivos com a mesma cor,
    // normal, sobreposição e luz. Preservamos os UVs individuais.
    @Override public void vertex(float x,float y,float z,int color,float u,float v,int overlay,int light,
                                 float nx,float ny,float nz) {
        Corner p=work.corners[work.corner++];
        p.pos.set(x,y,z);
        p.u=u;
        p.v=v;
        if (work.corner<4) return;
        work.corner=0;
        float scale=work.depth();
        for (Corner q:work.corners) {
            target.vertex(q.pos.x*scale,q.pos.y*scale,q.pos.z*scale,color,q.u,q.v,overlay,light,nx,ny,nz);
        }
    }

    @Override public VertexConsumer vertex(float x,float y,float z) { return target.vertex(x,y,z); }
    @Override public VertexConsumer color(int r,int g,int b,int a) { return target.color(r,g,b,a); }
    @Override public VertexConsumer texture(float u,float v) { return target.texture(u,v); }
    @Override public VertexConsumer overlay(int u,int v) { return target.overlay(u,v); }
    @Override public VertexConsumer light(int u,int v) { return target.light(u,v); }
    @Override public VertexConsumer normal(float x,float y,float z) { return target.normal(x,y,z); }
}
