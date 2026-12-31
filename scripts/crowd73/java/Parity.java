package dev.wildbonds.client;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.model.*;
import net.minecraft.util.math.RotationAxis;
public class Parity {
 static class Check extends LimbMesh.Forward {
    java.util.ArrayList<Integer> data=new java.util.ArrayList<>();
    public void vertex(float x,float y,float z,int color,float u,float v,int overlay,int light,float nx,float ny,float nz){
        for(float f:new float[]{x,y,z,u,v,nx,ny,nz})data.add(Float.floatToRawIntBits(f));
        data.add(color);data.add(overlay);data.add(light);
    }
 }
 public static void verify(){
    var data=new ModelData();
    data.getRoot().addChild("piece",ModelPartBuilder.create().uv(0,0).cuboid(-4,-4,-4,8,8,8),ModelTransform.NONE);
    var box=TexturedModelData.of(data,32,16).createModel().getChild("piece");
    var random=new java.util.Random(9273);
    for(int k=0;k<48;k++){
        var s=new MatrixStack();
        s.translate(.5,.25,-1-k);
        s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(k%2==0?45:random.nextFloat()*360));
        s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(k%3==0?0:random.nextFloat()*360));
        if(k%2==1)s.scale(-.05f,-.045f,.05f);
        var a=new Check();var b=new Check();
        var old=new PriorSurfaces(a);var current=new HybridSurfaces(b);
        for(int i=0;i<160;i++){
            float x=random.nextInt(4),y=random.nextInt(4),z=random.nextInt(3);
            float w=i%3==0?1:2,h=i%3==1?3:1;
            s.push();s.translate(x,y,z);s.scale(w,h,1);box.render(s,old,13,31,0xffefdfcf);s.pop();
            NurseryModels.box(s,current,13,31,0xffefdfcf,x,y,z,w,h,1);
        }
        if(!a.data.equals(b.data))throw new AssertionError("Divergência nos vértices "+k);
    }
    var initial=box.getTransform();
    var pose=HarvestMotion.Pose.acquire();
    pose.save(box);
    box.pitch=1;
    pose.save(box);
    var overlay=HarvestMotion.Pose.acquire();
    overlay.save(box);
    box.pitch=2;
    box.xScale=3;
    overlay.restore();
    if(box.pitch!=1||box.xScale!=1)throw new AssertionError("Overlay");
    pose.restore();
    if(box.pitch!=initial.pitch || box.pivotY!=initial.pivotY || box.xScale!=1)throw new AssertionError("Pose");
    System.out.println("CROWD POSE PASS");
    System.out.println("CROWD PARITY 184320 vertices PASS");
 }
}