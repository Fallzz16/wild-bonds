package dev.wildbonds.client;

import dev.wildbonds.network.SaddleInput;
import dev.wildbonds.persistence.*;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.MobEntity;
import dev.wildbonds.mount.*;
import org.joml.Vector3f;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Arm;
import net.minecraft.util.math.*;
import org.joml.Quaternionf;
import org.lwjgl.glfw.GLFW;
import static dev.wildbonds.persistence.MountStep.ramp;
import static net.minecraft.util.math.MathHelper.*;

public final class SolarRider {
    private SolarRider(){}
    private static KeyBinding leave,cancel;
    private static boolean held,leaving;
    private static boolean drawingHands;
    public static boolean drawingHands(){return drawingHands;}
    static void register(){
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.START_WORLD_TICK.register(w->MountStep.advanceClock());
        leave=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.wildbonds.leave_saddle",GLFW.GLFW_KEY_UNKNOWN,"key.categories.wildbonds"));
        cancel=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.wildbonds.cancel_gesture",GLFW.GLFW_KEY_UNKNOWN,"key.categories.wildbonds"));
    }
    public static void input(Input keys){
        var p=MinecraftClient.getInstance().player;
        if(p==null || !MountStep.supported(p.getVehicle())){held=leaving=false;return;}
        var h=p.getVehicle();
        boolean jump=keys.jumping||cancel.isPressed(),shift=keys.sneaking||leave.isPressed();
        var step=MountStep.on(p,h);
        if(step!=null){
            if(jump&&!held)ClientPlayNetworking.send(new SaddleInput(h.getId(),1));
            held=jump;
            keys.movementForward=keys.movementSideways=0;
            keys.pressingBack=keys.pressingForward=keys.pressingRight=keys.pressingLeft=false;
            keys.jumping=false;
        }else{
            if(held){held=jump;keys.jumping=false;}
            if(shift&&!leaving)ClientPlayNetworking.send(new SaddleInput(h.getId(),2));
        }
        keys.sneaking=false;
        leaving=shift;
    }
    // One sample per mount tick, independent of render passes and frame rate.
    private static final java.util.Map<MobEntity,Motion> motions=new java.util.WeakHashMap<>();
    private static final class Motion {
        int tick=-1;
        float lastSpeed,speed,lastBend,bend,lastRise,rise,lastPitch,pitch,travel;
        void sample(MobEntity h,boolean stepping){
            if(tick==h.age)return;
            float distance=(float)Math.hypot(h.getX()-h.prevX,h.getZ()-h.prevZ);
            boolean reset=stepping||tick<0||h.age-tick>3||distance>2;
            tick=h.age;
            if(reset){
                lastSpeed=speed=lastBend=bend=lastRise=rise=lastPitch=pitch=0;
                travel=stepping?0:distance;
                return;
            }
            lastSpeed=speed;lastBend=bend;lastRise=rise;lastPitch=pitch;
            speed+=.46f*(clamp(Math.max(h.limbAnimator.getSpeed(1),distance*2),0,1)-speed);
            bend+=.39f*(clamp(wrapDegrees(h.bodyYaw-h.prevBodyYaw)*.018f,-.24f,.24f)-bend);
            rise+=.46f*(clamp((float)(h.getY()-h.prevY),-.58f,.58f)-rise);
            pitch+=.42f*(clamp((travel-distance)*.85f,-.1f,.18f)-pitch);
            travel=distance;
        }
    }
    private static float pulse(float a,float b,float c,float t){return ramp(a,b,t)-ramp(b,c,t);}
    private static float facing(PlayerEntity p,MobEntity h,MountStep s,float t,float dt){
        if(s==null)return 0;
        var form=RideForm.of(h);
        float yaw=s.side()*(82-27*ramp(1,7,t)-55*ramp(8,18,t));
        if(form==RideForm.SHELL)yaw=s.side()*(90-90*ramp(13,21,t));
        if(form==RideForm.PALM||form==RideForm.CROWN)yaw=s.side()*15*(1-ramp(4,9,t));
        float free=lerpAngleDegrees(dt,p.prevBodyYaw,p.bodyYaw)-lerpAngleDegrees(dt,h.prevBodyYaw,h.bodyYaw);
        return lerpAngleDegrees(ramp(0,3.8f,t),free,yaw);
    }
    public static void turn(PlayerEntity p,MatrixStack matrices,float yaw,float dt){
        if(!MountStep.supported(p.getVehicle()))return;
        var h=(MobEntity)p.getVehicle();
        var s=MountStep.on(p,h);
        if(s==null&&(WallPose.history(h)!=null||DolphinPose.at(h,dt)!=null))return;
        float target=lerpAngleDegrees(dt,h.prevBodyYaw,h.bodyYaw)+facing(p,h,s,s==null?22:s.phase(h,dt),dt);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(wrapDegrees(yaw-target)));
    }
    public static void pose(PlayerEntity p,PlayerEntityModel<?> m,float dt,StirrupJoints joints){
        joints.bind(p,m);
        var h=(MobEntity)p.getVehicle();
        var s=MountStep.on(p,h);
        float t=s==null?22:s.phase(h,dt), side=s==null?1:s.side();
        var form=RideForm.of(h);
        var mutation=Mutation.of(h);
        var wall=WallPose.history(h);
        var swim=DolphinPose.at(h,dt);
        boolean tandem=SharedRide.guest(h,p) || h.getPassengerList().size()>1 && h.getFirstPassenger()!=p;
        float reach=ramp(0,4,t), stand=ramp(4,10,t), cross=ramp(8,17,t), sit=ramp(14,21,t);
        float drive=pulse(.3f,4.3f,10,t), vault=pulse(5.6f,10.8f,17,t), weight=pulse(15,18.9f,22,t);
        if(s!=null && s.high()){drive*=.68f;vault*=.7f;}
        var style=mutation==null?null:GroupStyle.of(mutation.id);
        float cadence=style==null?1:1+.4f*(1/style.duration-1);
        float flow=h.limbAnimator.getPos(dt)*form.beat*cadence;
        var motion=motions.computeIfAbsent(h,key->new Motion());
        motion.sample(h,s!=null);
        float speed=lerp(dt,motion.lastSpeed,motion.speed)*sit;
        float rise=lerp(dt,motion.lastRise,motion.rise)*sit;
        float flight=sin((h.age+dt)*form.beat*.46f);
        if(form.bench() || form==RideForm.CROWN){
            vault*=.38f;drive*=.57f;
        }
        if(form.low()||s!=null&&s.high()){vault*=.65f;drive*=.75f;}
        if(form.aquatic()&&h.isTouchingWater())vault*=.5f;
        float bend=lerp(dt,motion.lastBend,motion.bend)*sit;
        float brace=Math.max(Powers.pose(h,dt),EpicPose.of(h,dt).brace)*sit;
        if(mutation==Mutation.NEVASTRO)brace+=.75f*dev.wildbonds.mount.EpicTiming.pulse(Powers.age(h,dt),10,16,22);
        if(mutation==Mutation.MORTE)brace*=.42f;
        float lean=.12f*reach+.38f*drive+.48f*vault+.16f*weight+.1f*speed
            +.054f*cos(flow*2)*speed+.23f*brace+.015f*sin((p.age+dt)*.115f)*sit;
        float sway=.08f*side*drive-.17f*side*vault+bend+.036f*speed*sin(flow);
        float sink=1.25f*drive+1.55f*weight+.38f*speed*(1+cos(2*flow));
        float wave=sin(flow);
        lean+=(form.lean-.12f)*reach;
        float gripLength=form.reach, spread=form.width;
        // Redistribute weight rather than rotating the item or moving the camera.
        switch(form){
            case HORSE -> {
                lean+=rise*.31f;
                if(mutation==Mutation.ALTANEIRO){lean+=.18f*sit;spread=4.9f;}
                if(mutation==Mutation.VIGILIA){lean+=.08f*sit;gripLength=8.2f;}
            }
            case LLAMA -> {sway+=.054f*wave*speed;lean+=.07f*rise;}
            case CAMEL -> {sway+=.091f*wave*speed;lean-=.085f*cos(flow)*speed; sink+=.7f*speed*(1+sin(flow));}
            case COW,MOOSHROOM -> {sway+=.076f*wave*speed;lean+=.044f*cos(flow+.5f)*speed;}
            case PIG,SHEEP -> {sink+=.48f*speed*(1+wave);lean+=.036f*speed*sin(flow*2);}
            case GOAT -> {lean+=.38f*rise; sink+=1.25f*Math.max(0,-rise);}
            case BOAR,RAVAGER -> {lean+=.16f*speed; sink+=.8f*speed*(1+cos(flow));}
            case PANDA,BEAR -> {sway+=.09f*wave*speed;lean+=.16f*rise+.05f*speed;}
            case STRIDER -> {sway+=.115f*wave*speed; sink+=.61f*speed*(1+cos(flow*2));}
            case SNIFFER -> {sway+=.07f*wave*speed; lean-=.061f*speed*sin(flow+.54f);}
            case SPIDER -> {
                float cling=wall==null?0:clamp(Math.abs(wall.current().tilt)/90,0,1);
                lean+=.25f*cling+.095f*speed;spread+=.42f*cling;sink+=1.35f*cling;
                sway+=.053f*sin(flow*2)*speed;
            }
            case BAT,PARROT,BEE,FLIGHT -> {
                float flap=form==RideForm.BEE?.016f:form==RideForm.BAT?.068f:.048f;
                lean+=.19f*speed+rise*.18f+flap*flight*sit;
                sink+=flap*9*(1-flight)*sit;sway+=bend*.45f;
            }
            case DOLPHIN,ABYSS,TURTLE -> {
                float surge=form==RideForm.TURTLE?.09f:.28f;
                lean+=surge*speed+.12f*rise+.042f*sin(flow-.55f)*speed;
                sway+=.064f*sin(flow)*speed;
                if(mutation==Mutation.CORALUME)lean*=1-sit;
                if(mutation==Mutation.RASGAMAR || mutation==Mutation.MOSASSAURO)lean+=.13f*brace;
            }
            case CROWN -> {sink+=2.4f*brace;lean+=.18f*brace;sway+=.076f*speed*wave;}
            case SHOULDER -> {sway+=.12f*wave*speed;lean-=.05f*speed;}
            case PALM -> {sway+=.035f*sin((p.age+dt)*.105f)*sit; sink+=.36f*speed;}
            case CABIN -> {sway*=.38f;lean*=.7f;}
            case ICE -> {lean*=1-sit; sway*=1-sit; sink*=1-sit;}
        }
        // The body that was actually modelled may differ from the base mob that owns the seat.
        if(style!=null && !form.bench() && form!=RideForm.ICE && form!=RideForm.CROWN){
            gripLength+=1.7f*(style.reach-1);
            sink+=1.4f*(style.force-1)*(weight+speed*(1+cos(flow*2)));
            sway+=.11f*(style.duration-1)*wave*speed;
            switch(style){
                case CAVE_SPIDER,SPIDER -> {spread+=.4f;lean+=.045f*reach;}
                case SNIFFER,TURTLE,PANDA,ARMADILLO -> {spread+=.58f;lean+=.05f*drive;}
                case CAMEL,LLAMA -> {gripLength-=.35f;lean-=.045f*weight;}
                case HOGLIN,RAVAGER,POLAR_BEAR -> {lean+=.09f*drive;sink+=.5f*weight;}
                case GOAT,RABBIT -> {lean+=.17f*rise; sink+=.4f*vault;}
                default -> {}
            }
        }
        boolean shell=form==RideForm.SHELL;
        var back=BackSupport.frame(h);
        float half=back==null?0:BackSupport.halfWidth(h,back);
        boolean platform=half>10.75f;
        boolean wide=platform||shell||form==RideForm.ABYSS||form==RideForm.SNIFFER||form==RideForm.RAVAGER||form==RideForm.CROWN;
        boolean slide=shell && s!=null && RideForm.sliding(s,h);
        boolean dock=shell && s!=null && s.ground().y>=s.base().y+s.seat().y-.15;
        float climb=shell&&!dock?ramp(0,3,t)-ramp(13,18,t):0;
        float strokes=slide?0:climb;
        if(shell){
            lean=(slide?.13f:.24f)*climb+.085f*strokes*cos(t*1.14f)+.24f*pulse(12,16,21,t)+sit*(.12f+.11f*speed+.12f*brace);
            sway=.08f*side*strokes*sin(t*.72f)+bend;
            sink=.7f*weight+.18f*speed;
        }
        if(form!=RideForm.ICE && mutation!=Mutation.CORALUME){
            lean+=lerp(dt,motion.lastPitch,motion.pitch)*sit;
            float catchWeight=Math.max(0,-rise);
            sink+=.84f*catchWeight;
            lean+=.12f*catchWeight;
        }
        if(tandem){lean*=.74f;gripLength-=1.1f;sway*=.85f;}
        if(p.isUsingItem()){lean*=.66f;sway*=.38f;}
        // Keep the hip under the rolled torso, even at the peak of the bank.
        sink=lerp(sit,sink,clamp(sink*.46f,-.45f,1.1f));
        float lift=12-12*cos(lean)*cos(sway)+sink;
        m.body.pitch=lean;m.body.yaw=0;m.body.roll=sway;
        m.body.pivotY=lift;m.body.pivotZ=-12*sin(lean);m.body.pivotX=12*sin(sway)*cos(lean);
        m.head.pivotX=m.body.pivotX;m.head.pivotY=lift;m.head.pivotZ=m.body.pivotZ;
        float face=facing(p,h,s,t,dt);
        float look=lerpAngleDegrees(dt,p.prevHeadYaw,p.headYaw)-lerpAngleDegrees(dt,h.prevBodyYaw,h.bodyYaw)-face;
        m.head.yaw=clamp(wrapDegrees(look)*RADIANS_PER_DEGREE,-1.24f,1.24f);
        m.head.pitch=lerp(1-sit,m.head.pitch,.14f+.21f*drive+.14f*vault);
        m.head.roll=-.38f*sway;
        if(wall!=null){
            Vector3f ray=p.getRotationVec(dt).toVector3f();
            WallView.surface(wall,dt).conjugate().transform(ray);
            m.head.yaw=clamp((float)Math.atan2(-ray.x,ray.z),-1.45f,1.45f);
            m.head.pitch=-(float)Math.asin(clamp(ray.y,-1,1));
        }else if(swim!=null || mutation==Mutation.CORALUME){
            m.head.yaw*=1-sit;
            m.head.pitch=lerp(sit,m.head.pitch,mutation==Mutation.CORALUME?-1.07f:0);
        }
        // The first support is sometimes a full stride away. Keep one sole down
        // while the other advances, instead of translating a seated pose sideways.
        boolean handLift=form==RideForm.PALM||form==RideForm.CROWN;
        float approach=0, stepPhase=0;
        if(s!=null && t<7 && !h.isTouchingWater()){
            var rest=s.base().add(s.seat());
            float contact=handLift?6.8f:4;
            var offset=s.feet(h,rest,contact).subtract(s.ground());
            float distance=(float)offset.horizontalLength();
            approach=ramp(.17f,.9f,distance)*(1-ramp(contact*.6f,contact,t));
            stepPhase=MountStep.travel(0,contact,t)*PI*(distance>1.24?3:2);
        }
        for(int sign:new int[]{-1,1}){
            boolean left=sign==1,near=sign==side;
            var leg=left?m.leftLeg:m.rightLeg;
            float sweep=near?0:pulse(5.4f,12.8f,19,t);
            float tuck=near?pulse(1,5,11,t):0;
            if(form.bench()||form==RideForm.CROWN||form==RideForm.ICE){
                sweep*=.15f;tuck*=.5f;
            }else if(form.aquatic()&&h.isTouchingWater()){
                sweep*=.29f;tuck*=.43f;
            }else if(form.low())sweep*=.72f;
            float open=near?stand:cross;
            leg.pivotX=sign*(1.9f+1.55f*open);leg.pivotY=12+sink*.62f-1.1f*tuck;
            leg.pivotZ=.1f+.64f*sweep;
            leg.pitch=-.98f*tuck+1.46f*sweep-.5f*open+.048f*speed*sin(flow*2+.9f);
            leg.roll=-sign*(.55f*open+.18f*tuck+.22f*sweep);
            leg.yaw=sign*(.16f*tuck-.24f*open-.51f*sweep);
            float stance=near?stand:cross;
            float boot=sign*(.05f+spread*stance+.8f*tuck+1.8f*sweep);
            float drop=11.99f-4.0f*stance-6.7f*tuck-12.55f*sweep-.67f*weight-.27f*speed*sin(flow*2);
            float ahead=-3.15f*stance-5.9f*tuck+11.4f*sweep;
            if(form.bench()){
                if(form==RideForm.PALM){
                    float step=pulse(near?.7f:1.75f,near?3.8f:4.95f,7.4f,t);
                    stance=ramp(2.8f,7.6f,t);
                    boot=sign*(.05f+spread*stance+.52f*step);
                    drop=11.98f-4*stance-4.65f*step-.67f*weight;
                    ahead=-3.15f*stance-3.6f*step;
                }
                leg.pitch-=.62f*stance;leg.roll*=.22f;
                ahead-=4.68f*stance;drop-=1.27f*stance;leg.pivotX=sign*2.04f;
            }else if(form==RideForm.SPIDER||form==RideForm.TURTLE){
                leg.roll*=1.48f;drop-=1.63f*stance;ahead+=1.15f*stance;
            }else if(form.wings()||form.aquatic()){
                ahead+=stance*(4.9f+speed*1.9f);drop-=.94f*stance;leg.pitch+=.58f*stance;
            }else if(form==RideForm.CROWN){
                drop-=2*brace;ahead-=1.2f*brace;
            }
            if(wide){
                float fold=ramp(13,20,t);
                float stepLift=strokes*(.5f+.5f*sign*sin(t*.72f));
                boot=lerp(fold,boot,sign*2.45f);
                drop=lerp(fold,drop-6*stepLift,shell?2.9f:platform?1.45f:5.1f);
                ahead=lerp(fold,ahead-4*stepLift,shell?-8.6f:-7.1f);
                leg.pitch=lerp(fold,leg.pitch-.65f*stepLift,-1.04f);
                leg.roll=lerp(fold,leg.roll,-sign*.27f);
                leg.pivotX=lerp(fold,leg.pivotX,sign*2.35f);
                if(shell){
                    float plant=near?ramp(1,3,t)-ramp(6,8,t)+ramp(10,12,t)-ramp(14,16,t):ramp(5,7,t)-ramp(10,12,t);
                    float beat=near?(t<9?3:12):7;
                    float shift=s==null?0:(float)(s.base().y+s.seat().y+.58-s.ground().y)
                        *(RideForm.pull(t,false)-RideForm.pull(beat,false))*16;
                    boot=lerp(climb,boot,sign*1.25f);
                    ahead=lerp(climb,ahead,slide?-3.2f:-5.15f+1.9f*stepLift);
                    drop=lerp(climb,drop,lerp(plant*strokes,9-4*stepLift,clamp(3.8f+shift,2,10.5f)));
                    if(slide){ahead+=climb*1.45f;drop+=1.3f*climb;}
                    float knee=near?pulse(11,15,19,t):0;
                    drop-=4*knee;ahead-=4*knee;
                }
            }
            if(mutation==Mutation.ALTANEIRO && !Family.natural(h)){
                // The rider stands on the pad with one foot forward. Flex the knees without
                // lifting the soles when the horse banks or the rider settles.
                float plant=ramp(9,19,t);
                float stagger=sign*1.35f;
                leg.pivotX=lerp(plant,leg.pivotX,sign*2.12f);
                leg.pivotZ=lerp(plant,leg.pivotZ,stagger);
                leg.pitch=lerp(plant,leg.pitch,sign*.085f);
                leg.yaw=lerp(plant,leg.yaw,-sign*.13f);
                leg.roll=lerp(plant,leg.roll,-sign*.065f);
                boot=lerp(plant,boot,sign*.84f);
                drop=lerp(plant,drop,23.92f-leg.pivotY);
                ahead=lerp(plant,ahead,sign*1.02f);
            }else if(form==RideForm.ICE||mutation==Mutation.CORALUME){
                float plant=ramp(12,21,t);
                boot=lerp(plant,boot,sign*.8f);
                drop=lerp(plant,drop,11.95f);
                ahead=lerp(plant,ahead,mutation==Mutation.CORALUME?-.59f:0);
                leg.pivotX=lerp(plant,leg.pivotX,sign*1.9f);
                leg.pitch*=1-plant;leg.yaw*=1-plant;leg.roll=lerp(plant,leg.roll,-sign*.08f);
            }
            // Keep supports planted as the pelvis absorbs the stride.
            if(wide)drop-=sit*(leg.pivotY-12);
            if(!wide&&!form.bench()&&form!=RideForm.ICE&&mutation!=Mutation.ALTANEIRO&&mutation!=Mutation.CORALUME){
                float extra=(back==null?clamp((h.getWidth()-.98f)*2.7f,-.65f,1.9f):
                    clamp(half+2.55f-3.45f-spread,-2.35f,3.2f))*stance;
                boot+=sign*extra;
                drop-=.65f*extra+sit*(leg.pivotY-12);
            }
            if(approach>0){
                float stride=sin(stepPhase)*sign*side;
                float liftFoot=Math.max(0,stride);
                boot=lerp(approach,boot,sign*.46f);
                ahead=lerp(approach,ahead,-4.4f*stride);
                drop=lerp(approach,drop,23.92f-leg.pivotY-2.45f*liftFoot);
            }
            joints.aim(left?1:0,leg,boot,drop,ahead,sign*(.24f+.66f*stance),-.5f,-1);
            var arm=left?m.leftArm:m.rightArm;
            arm.pivotX=sign*5+10*sin(sway);
            arm.pivotY=12-10*cos(lean)+sink+sign*5*sin(sway);
            arm.pivotZ=-10*sin(lean);
            boolean main=(p.getMainArm()==Arm.LEFT)==left;
            if(p.isUsingItem())continue;
            var item=main?p.getMainHandStack():p.getOffHandStack();
            if(!item.isEmpty()){
                if(item.isOf(net.minecraft.item.Items.SHIELD)){
                    arm.pitch=.32f-.12f*speed;
                    arm.roll=-sign*.28f;arm.yaw=.18f*sign;
                }
                continue;
            }
            float grip=near?reach:ramp(.65f,4.75f,t);
            // The rigid armor and the articulated skin share the same point on the rim.
            float dx=sign*(4.1f+open)-arm.pivotX;
            float dy=10.7f-arm.pivotY;
            float dz=-gripLength-arm.pivotZ;
            if(form==RideForm.PALM){
                if(left){dx=2;dy=9.2f;dz=-.8f;}
                else{dx=.66f;dy=7.5f;dz=-5.9f;}
            }else if(form==RideForm.SHOULDER){
                dx=sign*1.4f;dy=9.4f;dz=left?-4.6f:-2;
            }else if(form==RideForm.CROWN){
                dy=9.84f-arm.pivotY+2;dz=-7.62f-arm.pivotZ;
            }else if(form==RideForm.CABIN){
                dy=4.1f;dz=-8;dx=sign*1.6f;
            }
            if(s!=null){
                var right=MountStep.across(h);
                float transfer=ramp(5,10,t);
                var saddle=h.getLerpedPos(dt).add(s.seat()).add(0,lerp(transfer,.24,.81),0);
                if(form==RideForm.PALM||form==RideForm.CROWN){
                    var hand=form==RideForm.PALM?RideForm.palm(h,t):RideForm.snowHand(h,t,s.side());
                    var pad=h.getLerpedPos(dt).add(right.multiply(hand.x)).add(right.rotateY(-HALF_PI).multiply(hand.z)).add(0,hand.y,0);
                    saddle=pad.lerp(saddle,form==RideForm.PALM?0:ramp(12,18,t));
                }
                var contact=saddle.add(right.multiply((side*(1-cross)+sign*cross)*lerp(transfer,.56,.29)))
                    .add(right.rotateY(-HALF_PI).multiply(lerp(cross,near?.35:-.15,.46)));
                var rel=contact.subtract(p.getLerpedPos(dt));
                var axis=right.rotateY(-face*RADIANS_PER_DEGREE);
                float lock=ramp(13,21,t);
                dx=lerp(lock,(float)rel.dotProduct(axis)*16-arm.pivotX,dx);
                dy=lerp(lock,24-(float)rel.y*16-arm.pivotY,dy);
                dz=lerp(lock,-(float)rel.dotProduct(axis.rotateY(-HALF_PI))*16-arm.pivotZ,dz);
            }
            if(form==RideForm.ICE||mutation==Mutation.CORALUME){
                float blend=ramp(14,21,t),angle=form==RideForm.ICE?1.05f:1.49f;
                dx*=1-blend;dy=lerp(blend,dy,11.96f*cos(angle));dz=lerp(blend,dz,-11.96f*sin(angle));
            }
            if(shell){
                float alternate=sign*sin(t*.72f+.7f);
                float grasp=climb;
                dx=lerp(grasp,dx,sign*1.15f);
                // Alternate fixed ledges. The supporting palm stays at the same height
                // while the shoulders pass it. The free hand releases and reaches again.
                if(grasp>0){
                    float hold=near?ramp(1,3,t)-ramp(6,8,t)+ramp(10,12,t)-ramp(14,16,t):ramp(5,7,t)-ramp(10,12,t);
                    float beat=near?(t<9?3:12):7;
                    double ledge=Math.min(s.base().y+s.seat().y+.58,s.feet(h,s.base().add(s.seat()),beat).y+1.63);
                    float planted=clamp(24-(float)(ledge-p.getLerpedPos(dt).y)*16-arm.pivotY,-6.3f,7.1f);
                    dy=lerp(grasp,dy,slide?1.8f:lerp(hold,-2.1f+4*alternate,planted));
                    dz=lerp(grasp,dz,slide?-5.2f:-5.8f+1.4f*(1-hold));
                }
                dy=lerp(sit,dy,left?9.65f:6.2f);
                dz=lerp(sit,dz,left?-1.55f:-5.7f);
            }
            if(back!=null){
                float settle=ramp(14,21,t);
                // Follow the rim instead of pushing the hand through the withers.
                float gripHeight=back.air?9.7f:10.6f;
                dy=lerp(settle,dy,gripHeight-arm.pivotY);
                dz=lerp(settle,dz,-clamp(half*.58f+2.35f,4.8f,7.6f)-arm.pivotZ);
            }
            float reachZ=Math.min(-.1f,dz);
            float length=(float)Math.sqrt(dx*dx+dy*dy+reachZ*reachZ);
            if(length>9.98f){
                float limit=9.98f/length;
                dx*=limit;dy*=limit;reachZ*=limit;
            }
            arm.pitch=-grip*(float)Math.atan2(Math.hypot(dx,reachZ),dy);
            arm.yaw=grip*(float)Math.atan2(-dx,-reachZ);
            arm.roll=0;
            joints.aim(left?3:2,arm,dx*grip,lerp(grip,10,dy),reachZ*grip,sign*.77f,.61f,.45f);
        }
        if(s==null&&mutation==Mutation.CORALUME){
            joints.clear();
            EpicRider.pose(p,m,dt);
        }
        m.hat.copyTransform(m.head);m.jacket.copyTransform(m.body);
        m.leftPants.copyTransform(m.leftLeg);m.rightPants.copyTransform(m.rightLeg);
        m.leftSleeve.copyTransform(m.leftArm);m.rightSleeve.copyTransform(m.rightArm);
    }
    public static boolean hands(ClientPlayerEntity p,float dt,MatrixStack stack,VertexConsumerProvider.Immediate out,int light){
        var s=MountStep.of(p);
        if(!MountStep.supported(p.getVehicle())||p.isInvisible()||!p.getMainHandStack().isEmpty()
                ||p.isUsingItem()||s==null&&(!p.getOffHandStack().isEmpty()||p.handSwinging)
                ||!(MinecraftClient.getInstance().getEntityRenderDispatcher().getRenderer(p) instanceof PlayerEntityRenderer r))return false;
        var h=(MobEntity)p.getVehicle();
        float t=s==null?MountStep.END:s.phase(p,dt);
        var form=RideForm.of(h);
        if(form==RideForm.CABIN||form==RideForm.ICE&&s==null)return false;
        float seated=ramp(14,22,t),push=pulse(4,9,16,t);
        float stride=h.limbAnimator.getSpeed(dt)*seated;
        float bounce=.017f*stride*sin(h.limbAnimator.getPos(dt)*2*form.beat)+.006f*sin((p.age+dt)*.15f);
        drawingHands=true;
        try{
            for(int side:new int[]{-1,1}){
                if(!p.getOffHandStack().isEmpty() && (side>0)!=(p.getMainArm()==Arm.RIGHT))continue;
                float lag=s!=null && s.side()==side?.7f:0;
                float reach=ramp(lag,4+lag,t);
                float brace=reach-.45f*seated;
                float x=side*(.4f-.075f*brace+.045f*push+.013f*(form.width-5.9f)*seated);
                float y=-.56f+.26f*brace-.07f*push+bounce+seated*(form.lean-.12f)*.22f;
                if(form.bench())y-=seated*(side>0?.09f:.18f);
                if(form==RideForm.CROWN)y+=.075f*pulse(8,14,19,t);
                if(form.aquatic())x+=.021f*seated*sin((p.age+dt)*.23f);
                if(form.wings())y+=.014f*seated*sin((h.age+dt)*form.beat*.46f);
                if(form==RideForm.SHELL && s!=null){
                    float reachRim=pulse(10,15,21,t);
                    if(RideForm.sliding(s,h)){
                        float glide=pulse(0,7,18,t);
                        x+=side*.115f*glide;
                        y-=.12f*glide;
                    }else if(s.ground().y<s.base().y+s.seat().y-.15){
                        boolean lead=side==-s.side();
                        float lift=lead?pulse(0,3,7,t)+pulse(8,12,16,t):pulse(4,7,12,t);
                        x-=side*.045f*lift;
                        y+=.21f*lift-.046f*pulse(2,9,16,t);
                    }
                    y+=.078f*reachRim;
                }
                stack.push();
                try{
                    stack.translate(x,y,-.18f-.04f*reach);
                    stack.multiply(new Quaternionf().rotationTo(0,1,0,-side*(.14f+.065f*brace),.49f*brace-.09f,-.83f));
                    stack.scale(.6f,.86f,.6f);stack.translate(side*.375,0,0);
                    if(side>0)r.renderRightArm(stack,out,light,p);else r.renderLeftArm(stack,out,light,p);
                }finally{stack.pop();}
            }
        }finally{drawingHands=false;}
        return true;
    }
}
