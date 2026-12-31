package dev.wildbonds.client;

import java.util.*;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Arm;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/** Same skin areas as the player. Replace only free, unarmored limbs for the duration of the ride. */
public final class StirrupJoints {
    private static ModelPart limb(int u,int v,boolean arm,boolean left,boolean thin,boolean layer) {
        var data=new ModelData();
        float x=arm?(left?-1:thin?-2:-3):-2;
        int w=arm&&thin?3:4;
        var dilation=new Dilation(layer?.25f:0);
        var top=data.getRoot().addChild("top",ModelPartBuilder.create().uv(u,v)
            .cuboid(x,arm?-2:0,-2,w,6,4,dilation),ModelTransform.NONE);
        top.addChild("end",ModelPartBuilder.create().uv(u,v+6)
            .cuboid(x,0,-2,w,6,4,dilation),ModelTransform.pivot(0,arm?4:6,0));
        return TexturedModelData.of(data,64,64).createModel().getChild("top");
    }
    private final ModelPart[] upper=new ModelPart[4], outer=new ModelPart[4];
    private final Map<ModelPart,ModelPart> joints=new IdentityHashMap<>();
    private final List<ModelPart> draw=new ArrayList<>(12);
    public StirrupJoints(boolean slim){
        for(int i=0;i<4;i++){
            boolean arm=i>=2,left=i%2==1;
            upper[i]=limb(arm?(left?32:40):left?16:0,left?48:16,arm,left,slim,false);
            outer[i]=limb(arm?(left?48:40):0,left?48:32,arm,left,slim,true);
        }
    }
    public void clear(){joints.clear();}
    public void bind(PlayerEntity p,PlayerEntityModel<?> m) {
        joints.clear();
        if(p.getEquippedStack(EquipmentSlot.LEGS).isEmpty()&&p.getEquippedStack(EquipmentSlot.FEET).isEmpty()){
            bind(0,m.rightLeg,m.rightPants);bind(1,m.leftLeg,m.leftPants);
        }
        if(!p.isUsingItem()&&p.getEquippedStack(EquipmentSlot.CHEST).isEmpty()){
            if((p.getMainArm()==Arm.RIGHT?p.getMainHandStack():p.getOffHandStack()).isEmpty())bind(2,m.rightArm,m.rightSleeve);
            if((p.getMainArm()==Arm.LEFT?p.getMainHandStack():p.getOffHandStack()).isEmpty())bind(3,m.leftArm,m.leftSleeve);
        }
    }
    private void bind(int i,ModelPart src,ModelPart coat) {
        joints.put(src,upper[i]);joints.put(coat,outer[i]);
    }
    public Iterable<ModelPart> parts(Iterable<ModelPart> original) {
        draw.clear();
        for(var part:original){
            var target=joints.get(part);
            if(target!=null){target.visible=part.visible;target.hidden=part.hidden;}
            draw.add(target==null?part:target);
        }
        return draw;
    }
    // Two fixed-length links. The pole chooses the knee or elbow side; unreachable targets clamp at full reach.
    public void aim(int i,ModelPart src,float dx,float dy,float dz,float px,float py,float pz) {
        if(!joints.containsKey(src))return;
        var top=upper[i];var end=top.getChild("end");
        top.copyTransform(src);
        float a=i>=2?4:6,b=6;
        var ray=new Vector3f(dx,dy,dz);
        float length=Math.min(a+b-.001f,Math.max(Math.abs(a-b)+.1f,ray.length()));
        if(ray.lengthSquared()<1e-6f)ray.set(0,1,0);
        ray.normalize();
        var pole=new Vector3f(px,py,pz);
        pole.fma(-pole.dot(ray),ray);
        if(pole.lengthSquared()<1e-5f)pole.set(1,0,0).cross(ray);
        float along=(length*length+a*a-b*b)/(2*length);
        var elbow=pole.normalize((float)Math.sqrt(Math.max(0,a*a-along*along))).fma(along,ray);
        var fore=ray.mul(length).sub(elbow);
        var parent=new Quaternionf().rotationTo(0,1,0,elbow.x,elbow.y,elbow.z);
        var child=new Quaternionf(parent).conjugate().mul(new Quaternionf().rotationTo(0,1,0,fore.x,fore.y,fore.z));
        var euler=parent.getEulerAnglesZYX(elbow);
        top.setAngles(euler.x,euler.y,euler.z);
        child.getEulerAnglesZYX(euler);
        end.setAngles(euler.x,euler.y,euler.z);
        outer[i].copyTransform(top);outer[i].getChild("end").copyTransform(end);
    }
}
