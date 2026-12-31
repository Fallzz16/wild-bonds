package dev.wildbonds.client;

import dev.wildbonds.persistence.FirstSteps;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.*;
import static dev.wildbonds.client.ShellView.bell;
import static dev.wildbonds.client.ShellView.ease;

/** Apenas o dono que estiver olhando de perto recebe a tomada de câmera. */
public final class BirthView {
    private static LivingEntity subject;
    private static Vec3d viewer;
    private static float yaw,pitch;
    private static final java.util.Map<Entity,FirstSteps> seen=new java.util.WeakHashMap<>();

    static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(c->{
            if(subject==null) return;
            if(!ready(c) || FirstSteps.of(subject)==null || subject.isRemoved() || subject.getWorld()!=c.world
                    || c.player.squaredDistanceTo(viewer)>.12 || Math.abs(MathHelper.wrapDegrees(c.player.getYaw()-yaw))>14
                    || Math.abs(c.player.getPitch()-pitch)>14) subject=null;
        });
    }

    private static boolean ready(MinecraftClient c) {
        return c.player!=null && c.getCameraEntity()==c.player && c.currentScreen==null && !ShellView.active()
            && c.options.getPerspective().isFirstPerson() && !c.player.isSneaking() && !c.player.hasVehicle()
            && c.player.isAlive() && c.player.hurtTime==0 && !c.player.isUsingItem();
    }
    public static boolean active() { return subject!=null && !ShellView.active() && FirstSteps.of(subject)!=null; }

    public static void watch(LivingEntity e,FirstSteps b) {
        if(b.equals(seen.put(e,b)) || subject!=null) return;
        var c=MinecraftClient.getInstance();
        if(!ready(c) || b.viewer()!=c.player.getId() || b.time(e,0)>(b.egg()?-23:6)) return;
        var v=b.origin().add(0,.36,0).subtract(c.player.getEyePos());
        if(v.lengthSquared()>49 || v.normalize().dotProduct(c.player.getRotationVec(1))<.81 || !c.player.canSee(e)) return;
        subject=e;
        viewer=c.player.getPos();
        yaw=c.player.getYaw();
        pitch=c.player.getPitch();
    }

    private static float arc(float t,float a,float b) {
        float u=MathHelper.clamp((t-a)/(b-a),0,1);
        return 4*u*(1-u);
    }
    private static float lift(FirstSteps b,float t) {
        float peak=b.egg()?b.height():Math.min(.26f,b.height());
        return peak*arc(t,0,17)+Math.min(.16f,b.height()*.27f)*arc(t,19,25)
            +.038f*arc(t,38,44)+.04f*arc(t,44,49)+Math.min(.22f,b.height())*arc(t,62,72);
    }
    static Vec3d where(LivingEntity e,FirstSteps b,float t,float d) {
        var at=b.origin().lerp(e.getLerpedPos(d),ease(0,17,t));
        var across=Vec3d.fromPolar(0,b.yaw()+90);
        return at.add(across.multiply(.12*bell(0,17,t)-.078*bell(37,46,t)+.065*bell(45,56,t)))
            .add(Vec3d.fromPolar(0,b.yaw()).multiply(.15*bell(36,63,t)))
            .add(0,t<0?0:lift(b,t),0);
    }

    public static ShellView.View camera(Entity player,float d) {
        if(!active() || player!=MinecraftClient.getInstance().player) return null;
        var b=FirstSteps.of(subject);
        if(b.growing()) {
            var v=GrowthView.camera(player,subject,b,d,player.getYaw(d),player.getPitch(d));
            if(v==null) subject=null;
            return v;
        }
        float t=b.time(subject,d);
        float blend=ease(b.egg()?-36:0,b.egg()?-23:10,t)*(1-ease(74,88,t));
        var aim=where(subject,b,t,d).add(0,.35-.066*bell(44,56,t),0);
        float angle=b.yaw()+180-13+18*ease(-31,24,t)+23*bell(28,66,t);
        float tilt=13-7*bell(-4,20,t)-5*ease(18,43,t);
        float dist=1.39f+.48f*bell(-8,24,t)-.05f*bell(24,43,t)+.19f*bell(37,62,t)+.09f*bell(57,79,t);
        var desired=aim.add(Vec3d.fromPolar(tilt,angle).multiply(-dist));
        var eye=player.getCameraPosVec(d);
        double free=ShoulderView.available(player,eye,desired.subtract(eye));
        if(free<.92) { subject=null; return null; }
        return new ShellView.View(eye.lerp(desired,blend),MathHelper.lerpAngleDegrees(blend,player.getYaw(d),angle),
            MathHelper.lerp(blend,player.getPitch(d),tilt),blend*(.045f*bell(-17,-8,t)-.046f*bell(45,57,t)));
    }

    public static void transform(LivingEntity e,FirstSteps b,MatrixStack s,float d,float scale) {
        float t=b.time(e,d);
        var diff=where(e,b,t,d).subtract(e.getLerpedPos(d)).multiply(1/scale);
        float stretch=.24f*bell(0,10,t)-.34f*bell(14,21,t)+.12f*bell(19,24,t)
            -.16f*bell(28,35,t)-.32f*bell(45,56,t)-.16f*bell(58,64,t)+.13f*bell(61,70,t)-.17f*bell(69,76,t);
        float size=(b.egg()?.24f:.65f)+(b.egg()?.76f:.35f)*ease(0,12,t);
        float width=size/MathHelper.sqrt(1+stretch);
        float lean=bell(45,57,t),sit=bell(14,31,t);
        float roll=16*bell(0,18,t)-10*bell(19,27,t)+12*bell(37,45,t)-19*lean+5*bell(57,65,t);
        s.translate(diff.x,diff.y+(.045*lean+.055*sit)/scale,diff.z);
        s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-b.yaw()));
        s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(roll));
        s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(20*sit-26*lean+6*bell(62,72,t)));
        s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(b.yaw()));
        s.scale(width,size*(1+stretch),width);
    }

    public static ShellView.Shade shade(LivingEntity e,FirstSteps b,float d) {
        float t=b.time(e,d);
        if(b.growing()) return new ShellView.Shade(0,0,GrowthView.relative(b,e,t),1-.62f*GrowthView.lift(b,t));
        var offset=where(e,b,t,d).subtract(e.getLerpedPos(d));
        return new ShellView.Shade(offset.x,offset.z,t<0?.77f:.96f-.38f*lift(b,t),1-.61f*lift(b,t));
    }
}
