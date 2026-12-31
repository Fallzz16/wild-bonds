package dev.wildbonds.client;

import dev.wildbonds.mount.WallPose;
import dev.wildbonds.persistence.GroundMounts;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;

/** Só desloca a câmera local. A mira de interação e a posição do piloto continuam no servidor. */
public final class ShoulderView {
    private static Entity last;
    private static double previous, slide;
    private static int side=1;
    private static boolean hidden;

    static double available(Entity player,Vec3d eye,Vec3d offset) {
        double len=offset.length();
        if (len<.001) return 0;
        double free=len;
        for (int i=0;i<8;i++) {
            Vec3d start=eye.add((i&1)==0?-.11:.11,(i&2)==0?-.11:.11,(i&4)==0?-.11:.11);
            var hit=player.getWorld().raycast(new RaycastContext(start,start.add(offset),
                RaycastContext.ShapeType.VISUAL,RaycastContext.FluidHandling.NONE,player));
            if (hit.getType()!=HitResult.Type.MISS) free=Math.min(free,Math.max(0,start.distanceTo(hit.getPos())-.065));
        }
        return free/len;
    }

    public static boolean blocked(Entity rider) {
        var c=MinecraftClient.getInstance();
        return hidden && rider==c.player && rider.getVehicle()==last && !c.options.getPerspective().isFirstPerson();
    }

    public static Vec3d position(Camera cam,Entity player,boolean rear,float delta) {
        hidden=false;
        if (!rear || player!=MinecraftClient.getInstance().player || !(player.getVehicle() instanceof MobEntity m)
                || !GroundMounts.saddled(m)) { last=null; return null; }
        Vec3d eye=player.getCameraPosVec(delta);
        Vec3d back=cam.getPos().subtract(eye);
        double distance=back.length();
        boolean climb=WallPose.history(m)!=null;
        double amount=climb ? 1 : Math.clamp((2.55-distance)/1.55,0,1);
        double now=player.age+delta;
        if (last!=m) { last=m; previous=now; slide=0; side=1; }
        double dt=Math.clamp(now-previous,0,2);
        previous=now;
        if (amount<.001 && Math.abs(slide)<.002) return null;
        Vec3d axis=new Vec3d(cam.getDiagonalPlane()).normalize().multiply(.94+.13*Math.min(2,m.getScale()));
        Vec3d raised=new Vec3d(cam.getVerticalPlane()).multiply(.19*amount);
        if (amount>.01) {
            double here=available(player,eye,back.add(raised).add(axis.multiply(side*amount)));
            if (here<.8 && available(player,eye,back.add(raised).subtract(axis.multiply(side*amount)))>here+.17)
                side=-side;
        }
        slide+=(side*amount-slide)*(1-Math.exp(-dt*.48));
        Vec3d desired=back.add(raised).add(axis.multiply(slide));
        Vec3d safe=desired.multiply(available(player,eye,desired));
        hidden=safe.length()<.72 || (distance<1.8 && Math.abs(safe.dotProduct(axis.normalize()))<.46);
        return eye.add(safe);
    }
}
