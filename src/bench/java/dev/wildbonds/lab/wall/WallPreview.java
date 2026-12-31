package dev.wildbonds.lab.wall;

import org.joml.Vector3f;
import org.joml.Vector3fc;
import java.util.Locale;

/** Geometria sintética em blocos. Não inicializa jogo, renderizador ou servidor. */
public final class WallPreview {
    private static boolean plane(Vector3fc p,Vector3fc n) {
        return Math.abs(p.dot(n))<.001f && p.y()>=0 && p.y()<4;
    }
    public static void main(String[] args) {
        WallFrame floor=WallFrame.floor(new Vector3f(0,.36f,0));
        var vertical=new Vector3f(0,1,0);
        for(int i=0;i<4;i++) {
            Vector3f normal=new Vector3f(0,0,-1).rotateY(i*(float)Math.PI/2);
            Vector3f center=new Vector3f(0,1.4f,0).fma(.36f,normal);
            var wall=floor.solve(center,normal,vertical,WallPreview::plane).orElseThrow();
            var climb=wall.velocity(0,1,.15f);
            var lower=wall.velocity(0,-1,.15f);
            var nextNormal=new Vector3f(normal).rotateY((float)Math.PI/2);
            var corner=wall.solve(new Vector3f(0,1.4f,0).fma(.36f,nextNormal),nextNormal,
                vertical,WallPreview::plane).orElseThrow();
            float maxStep=0;
            var last=wall.up();
            for(int t=1;t<=12;t++) {
                var sample=wall.cameraUp(corner,t/12f);
                maxStep=Math.max(maxStep,(float)Math.toDegrees(last.angle(sample)));
                last=sample;
            }
            if(wall.contacts()!=8 || climb.y<.149f || lower.y>-.149f || Math.abs(climb.dot(normal))>1e-5
                || Math.abs(wall.rider().dot(normal)-.89f)>.001f || !(maxStep<12)
                || wall.solve(center,normal,vertical,(p,n)->false).isPresent()
                || wall.solve(center,new Vector3f(0,-1,0),normal,(p,n)->true).isPresent())
                throw new IllegalStateException("Referencial de parede inválido");
            System.out.printf(Locale.ROOT,
                "WB-WALL face=%d contacts=%d seat=%.3f up=%.3f down=%.3f cornerMaxStepDeg=%.3f ceiling=reject void=reject%n",
                i,wall.contacts(),wall.rider().dot(normal),climb.y,lower.y,maxStep);
        }
    }
}
