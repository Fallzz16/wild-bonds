package dev.wildbonds.client;

import dev.wildbonds.persistence.FirstSteps;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.*;
import static dev.wildbonds.client.ShellView.bell;
import static dev.wildbonds.client.ShellView.ease;

/** O tamanho físico já foi validado. O salto e a troca de silhueta afetam somente o desenho. */
public final class GrowthView {
    private GrowthView() {}
    private static float arc(float a,float b,float t) {
        float u=MathHelper.clamp((t-a)/(b-a),0,1);
        return 4*u*(1-u);
    }
    static float lift(FirstSteps scene,float t) {
        return scene.height()*(.15f*arc(11,17,t)+.24f*arc(25,32,t)+arc(36,55,t)
                +.135f*arc(57,64,t)+.26f*arc(71,80,t));
    }
    static float hiccup(float t) { return bell(9,15,t)+bell(23,29,t); }
    static float relative(FirstSteps b,LivingEntity e,float t) {
        float juvenile=b.juvenileScale()/Math.max(.01f,e.getScale());
        return MathHelper.lerp(ease(36,51,t),juvenile,1f)
            *(1+.12f*bell(10,21,t)+.22f*bell(24,35,t)+.09f*bell(47,56,t));
    }
    static float squash(float t) {
        return .27f*hiccup(t)-.17f*bell(5,11,t)-.18f*bell(18,25,t)-.41f*bell(29,38,t)
            +.27f*bell(36,44,t)-.32f*bell(52,60,t)+.12f*bell(57,64,t)-.12f*bell(62,68,t)
            -.15f*bell(67,73,t)+.13f*bell(71,79,t)-.15f*bell(77,84,t);
    }

    public static void transform(LivingEntity e,FirstSteps b,MatrixStack s,float d,float scale,boolean customBaby) {
        float t=b.time(e,d);
        float factor=relative(b,e,t);
        if(customBaby) factor*=e.getScale()/b.juvenileScale();
        float stretch=b.height()<.1f?Math.min(0,squash(t)):squash(t);
        float tall=factor*(1+stretch),wide=factor/MathHelper.sqrt(1+stretch);
        float lean=9*bell(8,21,t)-13*bell(22,32,t)+6*bell(52,62,t)-4*bell(62,71,t);
        s.translate(0,lift(b,t)/scale,0);
        s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(360*ease(35,53,t)-b.yaw()));
        s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(lean));
        s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(11*hiccup(t)-7*bell(29,37,t)+4*bell(71,82,t)));
        s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(b.yaw()));
        s.scale(wide,tall,wide);
    }

    static ShellView.View camera(Entity player,LivingEntity e,FirstSteps b,float d,float oldYaw,float oldPitch) {
        float t=b.time(e,d);
        float change=ease(28,48,t),blend=ease(0,9,t)*(1-ease(84,98,t));
        float size= Math.max(e.getWidth(),e.getHeight());
        float angle=b.yaw()+180-14+27*ease(4,42,t)+17*bell(45,78,t);
        float tilt=12-7*bell(32,56,t)+5*ease(46,57,t)+3*bell(58,72,t);
        float pull= Math.max(2.85f,2.92f*size);
        float distance=MathHelper.lerp(change,1.48f,pull)+.14f*hiccup(t)+.42f*bell(33,53,t)-.16f*bell(65,85,t);
        double mid=MathHelper.lerp(change,.36,Math.max(.59,e.getHeight()*.46));
        var aim=e.getLerpedPos(d).add(0,mid+.92*lift(b,t)-.11*bell(53,59,t),0);
        var desired=aim.add(Vec3d.fromPolar(tilt,angle).multiply(-distance));
        var eye=player.getCameraPosVec(d);
        double free=ShoulderView.available(player,eye,desired.subtract(eye));
        if(free<.93 && change>.3f) {
            // Aproxime a câmera do animal antes de atravessar uma cerca.
            double room=ShoulderView.available(player,aim,desired.subtract(aim));
            desired=aim.lerp(desired,room);
            free=ShoulderView.available(player,eye,desired.subtract(eye));
        }
        if(free<.93)return null;
        return new ShellView.View(eye.lerp(desired,blend),MathHelper.lerpAngleDegrees(blend,oldYaw,angle),
            MathHelper.lerp(blend,oldPitch,tilt),.034f*bell(8,18,t)-.042f*bell(22,32,t)+.064f*bell(33,54,t)-.03f*bell(54,61,t));
    }

    static void head(MatrixStack s,float t) {
        float down=bell(55,69,t),proud=bell(68,83,t);
        s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(29*down-15*proud+6*bell(80,89,t)));
        s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-18*bell(56,64,t)+18*bell(62,71,t)));
        s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(-9*down+11*bell(76,93,t)));
    }
}
