package dev.wildbonds.client;

import java.util.WeakHashMap;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.*;
import static net.minecraft.util.math.MathHelper.*;

/** Terrain sampling for rigs with their own rigid segments. Values are in authored pixels. */
final class EpicFeet {
    private static final WeakHashMap<MobEntity,EpicFeet> TRACKS=new WeakHashMap<>();
    private final float[] from=new float[4],to=new float[4];
    private final int[] frame={-100,-100,-100,-100};
    static float support(MobEntity mob,int slot,float dt,float x,float z,float scale){
        if(mob==null||!mob.isOnGround()||mob.isTouchingWater()||mob.getWorld().getEntityById(mob.getId())!=mob)return 0;
        var player=net.minecraft.client.MinecraftClient.getInstance().player;
        if(player==null||player.squaredDistanceTo(mob)>36*36)return 0;
        var track=TRACKS.computeIfAbsent(mob,key->new EpicFeet());
        if(track.frame[slot]!=mob.age){
            float unit=mob.getScale()*scale/16;
            var p=mob.getPos().add(new Vec3d(x,0,-z).multiply(unit).rotateY(-mob.bodyYaw*RADIANS_PER_DEGREE));
            double height=mob.getY();
            var at=BlockPos.ofFloored(p.x,p.y+1.01,p.z);
            if(mob.getWorld().isChunkLoaded(at)){
                for(int i=0;i<4;i++,at=at.down()){
                    var shape=mob.getWorld().getBlockState(at).getCollisionShape(mob.getWorld(),at);
                    if(shape.isEmpty())continue;
                    double top=shape.getEndingCoord(Direction.Axis.Y,p.z-at.getZ(),p.x-at.getX());
                    if(Double.isFinite(top)){height=at.getY()+top;break;}
                }
            }
            float next=clamp((float)(height-mob.getY())/unit,-3.6f,5.8f);
            float prev=mob.age-track.frame[slot]>2?next:track.to[slot];
            track.frame[slot]=mob.age;
            track.from[slot]=prev;
            track.to[slot]=lerp(next>prev?.74f:.48f,prev,next);
        }
        return lerp(dt,track.from[slot],track.to[slot]);
    }
}
