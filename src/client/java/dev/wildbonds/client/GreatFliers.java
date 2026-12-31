package dev.wildbonds.client;

import dev.wildbonds.mount.DolphinPose;
import dev.wildbonds.persistence.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.*;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import org.joml.Vector3f;
import java.util.WeakHashMap;

public final class GreatFliers {
    private static final FlightSculpture BAT = FlightMesh.bat();
    private static final FlightSculpture HAWK = FlightMesh.hawk();
    private static final FlightSculpture BEE = FlightMesh.bee();
    private static final FlightSculpture ALLAY = FlightMesh.allay();

    private static Identifier texture(String name) {
        return Identifier.of("wildbonds","textures/entity/great_fliers/"+name+".png");
    }
    private static final Identifier BAT_COAT = texture("bat");
    private static final Identifier BEE_COAT = texture("bee");
    private static final Identifier ALLAY_COAT = texture("allay");
    private static final Identifier[] PLUMAGE = {texture("hawk0"), texture("hawk1"),
        texture("hawk2"), texture("hawk3"), texture("hawk4")};
    static {
        MeshFinish.finish(BAT.root(),BAT_COAT);
        MeshFinish.finish(HAWK.root(),PLUMAGE[0]);
        MeshFinish.finish(BEE.root(),BEE_COAT);
        MeshFinish.finish(ALLAY.root(),ALLAY_COAT);
    }
    private static final WeakHashMap<MobEntity,Motion> POSES=new WeakHashMap<>();
    private static final class Motion {
        float time,fold,sun,tuck,sunYaw,free,roost;
        final FlierGestures gestures;
        final FlierWalk walk;
        Motion(MobEntity m,float time,float fold,float yaw,boolean roof){
            this.time=time;
            this.fold=fold;
            sunYaw=yaw;
            free=m.hasPassengers()?0:1;
            roost=roof && !m.hasPassengers()?1:0;
            gestures=new FlierGestures(m);
            walk=new FlierWalk(m);
        }
    }
    private static void translate(MatrixStack s,Vector3f p){s.translate(p.x,p.y,p.z);}
    private static void x(MatrixStack s,double angle){s.multiply(RotationAxis.POSITIVE_X.rotationDegrees((float)angle));}
    private static void y(MatrixStack s,double angle){s.multiply(RotationAxis.POSITIVE_Y.rotationDegrees((float)angle));}
    private static void z(MatrixStack s,double angle){s.multiply(RotationAxis.POSITIVE_Z.rotationDegrees((float)angle));}
    private static float sin(double angle){return (float)Math.sin(angle);}
    public static boolean draw(LivingEntity entity,float delta,MatrixStack s,VertexConsumerProvider buffers,int light){
        if(!(entity instanceof MobEntity m) || Mutation.of(m)!=null || !GreatFlightForm.active(m))return false;
        var client=MinecraftClient.getInstance();
        if(m.isInvisibleTo(client.player) && !client.hasOutline(m))return true;
        boolean bat=m instanceof BatEntity, bee=m instanceof BeeEntity, bird=m instanceof ParrotEntity;
        FlightSculpture model = bat ? BAT : bee ? BEE : bird ? HAWK : ALLAY;
        Identifier atlas = bat ? BAT_COAT : bee ? BEE_COAT : bird
            ? PLUMAGE[((ParrotEntity)m).getVariant().ordinal()] : ALLAY_COAT;
        float time=m.age+delta;
        boolean roof=bat && (((BatEntity)m).isRoosting() || Flight.below(m));
        boolean sun=bat && GreatFlightForm.sunning(m);
        boolean sitting=bird && ((ParrotEntity)m).isInSittingPose();
        boolean grounded=m.isOnGround() || sitting;
        if (!grounded && !roof && Math.abs(m.getY()-m.getLerpedPos(0).y)<.025)
            grounded=!m.getWorld().isSpaceEmpty(m,m.getBoundingBox().offset(0,-.04,0));
        float closed=(!sun && (roof || grounded))?1:0;
        float yaw=MathHelper.lerpAngleDegrees(delta,m.prevBodyYaw,m.bodyYaw);
        var pose=POSES.computeIfAbsent(m,k->new Motion(m,time,closed,yaw,roof));
        float elapsed=MathHelper.clamp(time-pose.time,0,12);pose.time=time;
        float mix=1-(float)Math.exp(-elapsed*.14f);
        pose.fold=MathHelper.lerp(mix,pose.fold,closed);
        pose.sun=MathHelper.lerp(mix,pose.sun,sun?1:0);
        pose.tuck=MathHelper.lerp(mix,pose.tuck,!grounded && !roof?1:0);
        pose.free=MathHelper.lerp(mix,pose.free,m.hasPassengers()?0:1);
        pose.roost=MathHelper.lerp(mix,pose.roost,roof && !m.hasPassengers()?1:0);
        var gesture=pose.gestures.pose(m,delta,grounded || roof || sun,pose.fold,pose.sun);
        var dream=CompanionMotion.read(m,delta);
        float sleep=dream==null?0:dream.sleep;
        if (sleep>0) gesture.sleep(dream);
        if (dream!=null) {
            gesture.actions(dream);
            gesture.nod+=17*dream.courtBow;
            gesture.tilt+=12*dream.courtTilt;
            gesture.rock+=5*dream.courtTilt;
            gesture.trail+=9*dream.courtTrail;
        }
        float stretch=dream==null?0:dream.action.stretch;
        var walk=pose.walk;
        boolean walking=grounded && !sitting && !roof && !sun && !m.hasVehicle()
            && !m.isTouchingWater() && !m.isInLava() && m.isAlive();
        float awake=dream==null?1:(1-dream.sit)*(1-sleep)*(1-stretch)*(1-dream.action.attack);
        walk.sample(m,delta,walking,awake,pose.free,gesture);
        float fold=pose.fold*(1-.55f*stretch);
        float attention=dream==null?1:1-.67f*Math.max(dream.action.waking,dream.action.attack);
        double angle=m.getWorld().getSkyAngle(delta)*Math.PI*2;
        float azimuth=sin(angle)>0?90:-90;
        pose.sunYaw+=MathHelper.wrapDegrees((sun?azimuth:yaw)-pose.sunYaw)*mix;
        float phase=time*(bee?.99f:bat?.23f:bird?.20f:.128f)+(m.getId()%37);
        float amplitude=(1-sleep)*(1-pose.fold)*(1-pose.sun)*(1-.94f*gesture.glide);
        float beat=sin(phase)*amplitude;
        var attitude=DolphinPose.at(m,delta);
        boolean outline=m.isInvisible() && client.hasOutline(m);
        var layer = outline ? RenderLayer.getOutline(atlas) : m.isInvisible()
            ? RenderLayer.getEntityTranslucent(atlas) : RenderLayer.getEntityCutoutNoCull(atlas);
        var solid=buffers.getBuffer(layer);
        var genes=CoatPreview.forEntity(m);
        int overlay=LivingEntityRenderer.getOverlay(m,0);
        s.push();
        double h=m.getHeight();
        s.translate(0,h*.5,0);
        if(attitude!=null)s.multiply(attitude);
        else {
            y(s,-(yaw+MathHelper.wrapDegrees(pose.sunYaw-yaw)*pose.sun));
            if(bat)z(s,180*pose.roost);
            if(bat)x(s,-(17+43*Math.max(0,Math.cos(angle)))*pose.sun);
        }
        float free=pose.free*(1-pose.fold);
        z(s,gesture.rock*free);
        if(sleep>0){
            z(s,dream.rock*29);
            if(model==ALLAY)s.translate(0,h*.018*dream.breath*sleep,0);
        }
        s.translate(0,gesture.lift*free*h/24,0);
        if(m.deathTime>0)z(s,Math.min(85,(m.deathTime+delta)*5));
        s.translate(0,-h*.5,0);
        float unit=(float)(h/24);s.scale(unit,unit,unit);
        if(sleep>0){
            // Origem nos pés, inclusive ao se pendurar no teto.
            float lift=sleep*dream.breath;
            s.scale(1+.009f*lift,1-.034f*sleep+.014f*lift,1+.007f*lift);
        }
        walk.move(s);
        model.draw("trunk",s,solid,light,genes.overlay(overlay),genes.color("trunk"));
        if(model==ALLAY)model.draw("glow",s,solid,LightmapTextureManager.MAX_LIGHT_COORDINATE,overlay);
        s.push();
        if(model==ALLAY){
            s.translate(0,gesture.halo*pose.free,0);
            model.draw("halo",s,solid,LightmapTextureManager.MAX_LIGHT_COORDINATE,overlay);
        }
        if(GroundMounts.saddled(m))model.draw("tack",s,solid,light,overlay);
        s.pop();

        s.push();
        translate(s,model.neck());
        float natural=MathHelper.clamp(MathHelper.wrapDegrees(
            MathHelper.lerpAngleDegrees(delta,m.prevHeadYaw,m.headYaw)-yaw),-32,32);
        float headTurn=gesture.look+natural*pose.free*(1-pose.sun)*(1-sleep)*attention;
        y(s,MathHelper.clamp(headTurn,-52,52));
        x(s,(MathHelper.clamp(m.getPitch(),-26,26)*.44*attention+sin(phase*.5)*(bird?2:1))*(1-sleep)+gesture.nod);
        z(s,gesture.tilt);
        s.translate(0,0,gesture.reach);
        model.draw("head",s,solid,light,genes.overlay(overlay),genes.color("head"));
        face(m,model,s,solid,light,overlay,gesture,delta,yaw-headTurn);
        s.pop();

        s.push();
        translate(s,model.tailBase());
        x(s,gesture.trail+(1-sleep)*(bee?sin(phase*.28)*2:bird?beat*5:sin(phase*.45)*1.6));
        y(s,gesture.rudder);
        model.draw("tail",s,solid,light,genes.overlay(overlay),genes.color("tail"));
        if(bird){
            for(int side=-1;side<=1;side+=2){
                s.push();
                s.translate(side*.96,0,0);
                y(s,-side*gesture.fan);
                s.translate(-side*.96,0,0);
                model.draw(side<0?"fanR":"fanL",s,solid,light,overlay);
                s.pop();
            }
        }
        s.pop();
        for(int side=-1;side<=1;side+=2){
            s.push();
            s.scale(side,1,1);
            translate(s,model.hip());
            float flex=bat?-26*pose.tuck:bee?35*pose.tuck:bird?45*pose.tuck:sin(phase*.6)*4*(1-sleep);
            float stride=gesture.stride*side;
            float swing=gesture.limbs+flex;
            if(bee){
                swing=gesture.limbs+flex*(float)(1-walk.support());
                leg(model,s,solid,light,overlay,walk,side,0,"forelegs",3.61,swing+stride+gesture.fore,gesture.spread);
                leg(model,s,solid,light,overlay,walk,side,1,"feet",.32,swing-stride*.6f,gesture.spread);
                leg(model,s,solid,light,overlay,walk,side,2,"hindlegs",-2.97,swing+stride+gesture.hind,gesture.spread);
            }else{
                double loose=model==ALLAY?1:1-walk.support();
                z(s,gesture.spread*loose);
                x(s,(swing+stride)*loose);
                var foot=model==ALLAY?solid:walk.foot(s,solid,side,0,model.hip().y);
                model.draw("feet",s,foot,light,overlay);
                if(model==ALLAY){
                    s.translate(2,-7,1.2);
                    x(s,gesture.curl);
                    s.translate(-2,7,-1.2);
                    model.draw("hands",s,solid,light,overlay);
                }else{
                    s.translate(0,-6.45,.38);
                    x(s,gesture.curl*loose+walk.curl());
                    s.translate(0,6.45,-.38);
                    model.draw("toes",s,foot,light,overlay);
                }
            }
            s.pop();
        }
        if(model==ALLAY && gesture.flare>0){
            int block=(light>>4)&15;
            int raised=Math.round(MathHelper.lerp(Math.min(1,gesture.flare),block,15));
            light=(light & ~0xf0) | (raised<<4);
        }
        var wingBuffer=bee && !outline?buffers.getBuffer(RenderLayer.getEntityTranslucent(atlas)):solid;
        for(int side=-1;side<=1;side+=2){
            s.push();s.scale(side,1,1);translate(s,model.shoulder());
            // Dobra para trás junto aos flancos, com espaço para o piloto.
            if (bat || bird) s.translate(1.2*fold,0,0);
            float room=1-.74f*fold;
            y(s,(bee?49:bat?70:bird?73:18)*fold+gesture.sweep*room);
            z(s,(gesture.shoulder+gesture.bank*side)*room+walk.wing(side));
            x(s,gesture.twist*room);
            z(s,bee?18+beat*38:bat?8+beat*24-21*fold:bird?6+beat*22-11*fold:24+beat*15);
            // A torção exibe as duas camadas de penas sem romper a articulação.
            if (model==ALLAY) x(s,24+beat*3);
            if (bird) x(s,6+beat*4);
            if (bat || bird) {
                x(s,-89*fold);
                s.scale(1-.25f*fold,1,1);
            }
            model.draw("wing",s,wingBuffer,light,overlay);
            if(bee){
                s.translate(0,-.4,-2.8);y(s,22);z(s,-5+sin(phase-.55)*8*amplitude+gesture.wrist*room);
                model.draw("rearWing",s,wingBuffer,light,overlay);
            }else{
                translate(s,model.wrist());
                z(s,gesture.wrist*room);
                y(s,(bat?16:bird?13:30)*fold);
                z(s,sin(phase-.7)*11*amplitude-6*(1-sleep)*(1-pose.sun)*(1-pose.fold)-(bat||bird?11:19)*fold);
                model.draw("tip",s,wingBuffer,light,overlay);
            }
            s.pop();
        }
        s.pop();
        SleepLetters.draw(m,dream,delta,s,buffers,light);
        return true;
    }

    private static void leg(FlightSculpture model,MatrixStack s,VertexConsumer buffer,int light,int overlay,
                            FlierWalk walk,int side,int row,String part,double z,float pitch,float spread){
        s.push();
        double loose=1-walk.movement();
        s.translate(0,0,z);
        x(s,pitch*loose);
        z(s,spread*loose);
        s.translate(0,0,-z);
        var foot=walk.foot(s,buffer,side,row,model.hip().y);
        model.draw(part,s,foot,light,overlay);
        s.pop();
    }

    private static void face(MobEntity animal,FlightSculpture model,MatrixStack s,VertexConsumer solid,
                             int light,int overlay,FlierGestures.Frame f,float delta,float yaw){
        if(model!=ALLAY){
            s.push();
            s.translate(0,-1,4.4);
            x(s,f.jaw);
            s.translate(0,1,-4.4);
            model.draw("jaw",s,solid,light,overlay);
            s.pop();
        }
        if(model==HAWK){
            s.push();
            s.translate(0,4.6,1.1);
            x(s,f.ears);
            s.translate(0,-4.6,-1.1);
            model.draw("crest",s,solid,light,overlay);
            s.pop();
        }else if(model==BEE || model==BAT){
            for(int side=-1;side<=1;side+=2){
                s.push();
                double baseX=side*(model==BAT?2.58:1.78);
                double baseZ=model==BAT?.5:1.6;
                s.translate(baseX,3.58,baseZ);
                x(s,(model==BAT?-1:1)*(f.ears+side*f.listen));
                z(s,-side*f.ears*.42+f.listen*.35);
                s.translate(-baseX,-3.58,-baseZ);
                model.draw(side<0?"sensorR":"sensorL",s,solid,light,overlay);
                s.pop();
            }
        }
        if(model==BEE)return;
        var gaze=Gaze.read(animal,delta,null,false,yaw);
        int eyeLight=model==ALLAY?LightmapTextureManager.MAX_LIGHT_COORDINATE:light;
        s.push();
        s.translate(0,model.eyeY(),0);
        s.scale(1,Math.max(.035f,(1-gaze.closed())*(1-f.close)),1);
        s.translate(0,-model.eyeY(),0);
        model.draw("eyes",s,solid,eyeLight,overlay);
        s.translate(-.29*gaze.x(),-.13*gaze.y(),0);
        model.draw("pupils",s,solid,eyeLight,overlay);
        s.pop();
    }
}
