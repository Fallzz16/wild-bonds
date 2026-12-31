package dev.wildbonds.lab.wall;

import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import java.util.Optional;

/**
 * Experimento isolado. Eixos locais X para a direita, Y para fora e Z para a frente.
 * O amostrador consulta somente a face que encosta em cada uma das oito patas.
 */
final class WallFrame {
    interface Contact {
        boolean supported(Vector3fc point,Vector3fc outward);
    }

    private final Quaternionf basis;
    private final Vector3f center;
    private final int supportMask;

    private WallFrame(Quaternionf basis,Vector3fc center,int supportMask) {
        this.basis=basis;
        this.center=new Vector3f(center);
        this.supportMask=supportMask;
    }
    static WallFrame floor(Vector3fc center) {
        return new WallFrame(new Quaternionf(),center,255);
    }
    Vector3f up() { return basis.transformPositiveY(new Vector3f()); }
    Vector3f forward() { return basis.transformPositiveZ(new Vector3f()); }
    Vector3f rider() { return new Vector3f(center).fma(.53f,up()); }
    int contacts() { return Integer.bitCount(supportMask); }

    Optional<WallFrame> solve(Vector3fc nextCenter,Vector3fc normal,Vector3fc wish,Contact support) {
        if(!nextCenter.isFinite() || !normal.isFinite() || !wish.isFinite()) return Optional.empty();
        if(Math.abs(normal.lengthSquared()-1)>1e-5f || normal.y()<0 ||
            Math.max(normal.y(),Math.max(Math.abs(normal.x()),Math.abs(normal.z())))<.99999f)
            return Optional.empty();
        Vector3f nextUp=new Vector3f(normal).normalize();
        Vector3f oldUp=up();
        if(oldUp.dot(nextUp)<-.001f) return Optional.empty(); // Nunca atravessar para a face oposta.
        Vector3f tangent=new Vector3f(wish).fma(-wish.dot(nextUp),nextUp);
        if(tangent.lengthSquared()<1e-6f) {
            // Olhar de frente para a parede não pode produzir uma direção nula ou virar a câmera.
            tangent=new Quaternionf().rotationTo(oldUp,nextUp).transform(forward());
        }
        Vector3f right=nextUp.cross(tangent,new Vector3f()).normalize();
        tangent=right.cross(nextUp,new Vector3f()).normalize();
        if(!right.isFinite() || !tangent.isFinite()) return Optional.empty();
        Quaternionf orientation=new Quaternionf().lookAlong(tangent.negate(new Vector3f()),nextUp).conjugate().normalize();
        int mask=0;
        Vector3f foot=new Vector3f();
        for(int i=0;i<8;i++) {
            float x=i<4 ? -.56f : .56f;
            float z=((i%4)-1.5f)*.29f;
            foot.set(nextCenter).fma(-.36f,nextUp).fma(x,right).fma(z,tangent);
            if(support.supported(foot,nextUp)) mask|=1<<i;
        }
        if(Integer.bitCount(mask&15)<2 || Integer.bitCount(mask>>4)<2) return Optional.empty();
        return Optional.of(new WallFrame(orientation,nextCenter,mask));
    }

    Vector3f cameraUp(WallFrame next,float fraction) {
        float t=Math.clamp(fraction,0f,1f);
        Quaternionf q=new Quaternionf(basis).slerp(next.basis,t*t*(3-2*t));
        return q.transformPositiveY(new Vector3f());
    }
    Vector3f velocity(float sideways,float ahead,float speed) {
        if(!Float.isFinite(sideways) || !Float.isFinite(ahead) || !Float.isFinite(speed) ||
            Math.abs(sideways)>1 || Math.abs(ahead)>1 || speed<0 || speed>.5f) return new Vector3f();
        var local=new Vector3f(sideways,0,ahead);
        return basis.transform(local.mul(speed/Math.max(1f,local.length())));
    }
}
