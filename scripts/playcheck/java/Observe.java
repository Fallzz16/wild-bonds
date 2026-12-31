package dev.wildbonds.client;
import net.minecraft.entity.mob.MobEntity;
public class Observe {
 static int contacts(GroundGait gait,int age){
    if(gait==null)return -1;
    try{
     var field=GroundGait.class.getDeclaredField("feet");field.setAccessible(true);
     int count=0;
     for(var foot:(Object[])field.get(gait)){
        var type=foot.getClass();
        var seen=type.getDeclaredField("seen");seen.setAccessible(true);
        var resting=type.getDeclaredField("resting");resting.setAccessible(true);
        if(age-seen.getInt(foot)<=3&&resting.getBoolean(foot))count++;
     }
     return count;
    }catch(ReflectiveOperationException e){throw new IllegalStateException(e);}
 }
 public static void log(MobEntity m,String name,int t){
   var f=CompanionMotion.rendered(m);
   System.out.println("WBFRAME "+name+" "+t+" "+(f==null?-3:f.family==null?-2:f.family.clips.slot)+" "+(f==null||f.gait==null?-1:f.gait.influence())+" "+m.isOnGround()+" "+m.isTouchingWater()+" "+(f==null?-1:contacts(f.gait,m.age))+" "+m.hasPassengers());
 }
}