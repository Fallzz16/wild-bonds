package dev.wildbonds.client;

import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.*;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.*;
import org.joml.Vector3f;

import static dev.wildbonds.client.ShellView.ease;
import static dev.wildbonds.client.ShellView.bell;

/** A trajetória termina nos pés autorizados pelo servidor. A colisão continua no lugar seguro. */
final class ShellPop {
    static final int LAUNCH=9, HIT=32, END=61;
    private static final DustParticleEffect FOAM=new DustParticleEffect(new Vector3f(.32f,.87f,.94f),.62f);
    private static final DustParticleEffect SAND=new DustParticleEffect(new Vector3f(.92f,.67f,.32f),.46f);
    private final Vec3d mouth;
    private final float facing;
    private float height=-1;
    private boolean wet;

    ShellPop(Entity p,Vec3d mouth) {
        this.mouth=mouth;
        this.facing=p.getYaw();
    }
    private void measure(Entity p) {
        wet=!p.getWorld().getFluidState(p.getBlockPos()).isEmpty();
        height=wet?1.18f:2.16f;
        for(int i=0;i<=4;i++) {
            var floor=BlockPos.ofFloored(mouth.lerp(p.getPos(),i/4.0));
            for(int j=2;j<=4;j++) {
                var at=floor.up(j);
                if(!p.getWorld().getBlockState(at).getCollisionShape(p.getWorld(),at).isEmpty()) {
                    height=Math.min(height,Math.max(.035f,j-2.15f));
                    break;
                }
            }
        }
    }
    private static float air(float t) {
        return MathHelper.clamp((t-LAUNCH)/(HIT-LAUNCH),0,1);
    }
    private Vec3d feet(Entity p,float t,float delta) {
        if(height<0) measure(p);
        float u=air(t);
        // Ascensão rápida, pausa no topo e um segundo arco curto depois da compressão.
        float curve=1-(float)Math.pow(Math.abs(2*u-1),2.48);
        float bounce=bell(34,42,t)*.16f+bell(42,47,t)*.034f;
        return mouth.lerp(p.getLerpedPos(delta),.52*u+.48*ease(0,1,u))
            .add(0,height*(curve+bounce)+.08*bell(2,8,t),0);
    }

    ShellView.Shade shadow(Entity p,float t,float delta) {
        var offset=feet(p,t,delta).subtract(p.getLerpedPos(delta));
        float growth=ease(9,26,t);
        float high=MathHelper.clamp((float)offset.y/2.2f,0,1);
        return new ShellView.Shade(offset.x,offset.z,growth*(1-.22f*high),growth*(1-.64f*high));
    }

    void pose(Entity p,MatrixStack stack,float t,float delta) {
        var offset=feet(p,t,delta).subtract(p.getLerpedPos(delta));
        float pop=ease(2,6,t),grow=ease(10,24,t);
        float size=.008f+.17f*pop+.822f*grow+.085f*bell(19,26,t);
        float stretch=.38f*bell(8,15,t)-.42f*bell(29,36,t)+.16f*bell(34,40,t)-.13f*bell(40,45,t)
            +.05f*bell(44,49,t)-.34f*bell(5,10,t);
        if(height<.8f) stretch=Math.min(0,stretch);
        float wide=size/(float)Math.sqrt(1+stretch),tall=size*(1+stretch);
        float turn=height>.85f?360*ease(10,29,t):0;
        float tip=12*bell(1,9,t)-23*bell(8,18,t)+10*bell(26,34,t)-9*bell(33,42,t)+4*bell(41,48,t);
        stack.translate(offset.x,offset.y+.87*tall,offset.z);
        stack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-facing));
        stack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(turn+tip));
        stack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(facing));
        stack.scale(wide,tall,wide);
        stack.translate(0,-.87,0);
    }

    void limbs(PlayerEntityModel<?> m,float t) {
        float open=ease(8,14,t)*(1-ease(26,32,t)),brace=bell(28,38,t);
        float flutter=MathHelper.sin(t*1.24f)*open;
        float second=bell(34,44,t);
        float wave=1-ease(41,54,t);
        m.leftArm.roll=-.1f-wave*(1.68f*open+.34f*flutter+.82f*second);
        m.rightArm.roll=.1f+wave*(1.68f*open-.34f*flutter+.82f*second);
        m.leftArm.pitch=-.46f*open-1.22f*brace+.25f*flutter;
        m.rightArm.pitch=-.46f*open-1.22f*brace-.25f*flutter;
        m.leftLeg.pitch=-.36f*open+.68f*flutter-.55f*brace;
        m.rightLeg.pitch=-.36f*open-.68f*flutter+.48f*brace;
        m.head.pitch=-.48f*bell(7,17,t)+.71f*brace-.17f*second+.15f*bell(42,53,t);
        m.head.yaw=.23f*bell(39,54,t)*MathHelper.sin(t*.66f);
    }

    ShellView.View camera(Entity p,float t,float delta) {
        var spot=feet(p,t,delta);
        float zoom=ease(5,20,t),settle=ease(29,48,t);
        float thump=bell(31,35,t)-.38f*bell(35,40,t);
        var target=spot.add(0,.16+.79*ease(8,26,t)-.22*thump,0);
        var aim=target.lerp(mouth,.21*(1-settle));
        float yaw=facing+157+31*ease(0,45,t);
        float pitch=35-20*zoom-4*settle-3*thump;
        var offset=Vec3d.fromPolar(pitch,yaw).multiply(-(2.24+1.71*zoom-.85*settle-.2*thump));
        var eye=aim.add(offset.multiply(ShoulderView.available(p,aim,offset)));
        return new ShellView.View(eye,yaw,pitch,.047f*bell(8,23,t)-.035f*thump);
    }

    void effects(PlayerEntity p,int t) {
        if(t==1 || height<0) measure(p);
        var w=p.getWorld();
        if(t==4) p.playSound(SoundEvents.BLOCK_BUBBLE_COLUMN_BUBBLE_POP,.6f,.74f);
        if(t==LAUNCH) p.playSound(SoundEvents.ENTITY_SLIME_JUMP,.74f,1.55f);
        if(t==19) p.playSound(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP,.38f,1.72f);
        if(t==HIT) p.playSound(wet?SoundEvents.ENTITY_PLAYER_SPLASH:SoundEvents.ENTITY_SLIME_SQUISH,.7f,.76f);
        if(t==42) p.playSound(wet?SoundEvents.BLOCK_BUBBLE_COLUMN_BUBBLE_POP:SoundEvents.BLOCK_WOOD_FALL,.43f,1.45f);
        if(t==LAUNCH || t==HIT) {
            var center=t==LAUNCH?mouth:p.getPos().add(0,.12,0);
            for(int i=0;i<18;i++) {
                double a=i*Math.PI/9,dx=Math.cos(a),dz=Math.sin(a);
                w.addParticle(t==LAUNCH || wet?FOAM:SAND,center.x+.31*dx,center.y,center.z+.31*dz,
                    .14*dx,.06+.055*(i%3),.14*dz);
                if(i%3==0) w.addParticle(wet?ParticleTypes.BUBBLE:ParticleTypes.END_ROD,
                    center.x+.32*dx,center.y,center.z+.32*dz,.045*dx,.043,.045*dz);
            }
        }
        if(t>LAUNCH && t<21) {
            var a=feet(p,t-1,1);
            w.addParticle(FOAM,a.x,a.y,a.z,.03*Math.sin(t),-.01,.03*Math.cos(t));
        }
        if(t>=43 && t<=53 && t%2==1) {
            double a=t*.62;
            w.addParticle(ParticleTypes.END_ROD,p.getX()+.4*Math.sin(a),p.getY()+1.99,p.getZ()+.4*Math.cos(a),0,.012,0);
        }
    }
}
