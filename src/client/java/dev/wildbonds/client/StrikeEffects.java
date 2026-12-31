package dev.wildbonds.client;

import dev.wildbonds.network.ImpactFx;
import dev.wildbonds.persistence.Powers;
import java.util.*;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.*;
import net.minecraft.block.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.ParticlesMode;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.particle.*;
import net.minecraft.util.math.*;
import org.joml.Vector3f;
import static net.minecraft.particle.ParticleTypes.*;
import static dev.wildbonds.network.ImpactFx.Kind.*;

/** Os contornos acompanham o alcance real dos golpes. Partículas e lascas não decidem acertos. */
final class StrikeEffects {
    private static final ArrayList<StrikeEffects> ACTIVE=new ArrayList<>();
    private static final Vec3d UP=new Vec3d(0,1,0);
    private static final double TAU=2*Math.PI;
    private static final ParticleEffect GOLD=dust(0xffbe48,1.16f), JADE=dust(0x69f5b4,1.07f),
        FROZEN=dust(0x9feaff,1.22f), ROSE=dust(0xff86b4,1.16f), VIOLET=dust(0xa790ff,1.12f),
        COPPER=dust(0xff7b36,1.17f), SILVER=dust(0xe4f1ff,.93f), OCEAN=dust(0x32ddff,1.1f);
    private static final ParticleEffect SILK=new BlockStateParticleEffect(BLOCK,Blocks.COBWEB.getDefaultState());
    private static int budget;
    private final ImpactFx fx;
    private final ClientWorld world;
    private final Vec3d from,to;
    private final double r;
    private int t;
    private StrikeEffects(ClientWorld w,ImpactFx data){
        world=w; fx=data; from=data.origin(); to=data.target();
        r=MathHelper.clamp(data.radius(),.3,20);
    }
    private static DustParticleEffect dust(int tint,float size){
        return new DustParticleEffect(new Vector3f((tint>>16)/255f,(tint>>8&255)/255f,(tint&255)/255f),size);
    }
    static void register(){
        FlyingChips.register();
        ClientPlayNetworking.registerGlobalReceiver(ImpactFx.ID,(packet,ctx)->{
            var w=ctx.client().world;
            if(w==null || packet.duration()<1 || packet.duration()>260 || packet.origin().squaredDistanceTo(ctx.player().getPos())>52*52) return;
            // Só o primeiro aviso da habilidade anima o corpo. A coleta e os
            // punhos da cabine já têm relógios próprios sincronizados ao impacto.
            if (w.getEntityById(packet.caster()) instanceof MobEntity m) {
                switch (packet.kind()) {
                    case WEB, CLAWS, BASH, RAM, LEAP, MAGMA, STORM, VORTEX, EMBERS, FROST,
                         SPORES, SONAR, TREMOR, SHIELD, REEF, BLOOM, SURF -> CompanionMotion.strike(m,packet.kind());
                    case CABLE -> { if (packet.duration()>3) CompanionMotion.strike(m,packet.kind()); }
                    default -> { }
                }
            }
            if(packet.kind()==CABLE) ACTIVE.removeIf(x->x.fx.caster()==packet.caster() && x.fx.kind()==CABLE);
            if(ACTIVE.size()<40) ACTIVE.add(new StrikeEffects(w,packet));
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler,client)->{ACTIVE.clear();FlyingChips.clear();});
        ClientTickEvents.END_CLIENT_TICK.register(mc->{
            if(mc.world==null || mc.isPaused()) return;
            budget=switch(mc.options.getParticles().getValue()){
                case ALL -> 216;
                case DECREASED -> 108;
                case MINIMAL -> 22;
            };
            FlyingChips.tick(mc.world);
            ACTIVE.removeIf(effect->effect.world!=mc.world || effect.step());
        });
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientWorldEvents.AFTER_CLIENT_WORLD_CHANGE.register(
            (client,w)->{ ACTIVE.clear(); FlyingChips.clear(); });
    }

    private void dot(ParticleEffect kind,Vec3d at,Vec3d motion){
        if(budget<=0 || at.squaredDistanceTo(MinecraftClient.getInstance().gameRenderer.getCamera().getPos())<.35) return;
        budget--;
        world.addParticle(kind,at.x,at.y,at.z,motion.x,motion.y,motion.z);
    }
    private static Vec3d radial(double a){ return new Vec3d(Math.cos(a),0,Math.sin(a)); }
    private static Vec3d side(Vec3d axis){
        return axis.crossProduct(Math.abs(axis.y)>.96?new Vec3d(1,0,0):UP).normalize();
    }
    private void halo(Vec3d origin,double radius,ParticleEffect spark,int count,double rise){
        for(int i=0;i<count;i++){
            var u=radial(TAU*i/count+t*.13);
            dot(spark,origin.add(u.multiply(radius)),u.multiply(.027).add(0,rise,0));
        }
    }
    private void spray(Vec3d center,ParticleEffect spark,int n,double strength){
        for(int i=0;i<n;i++){
            var dir=radial(i*2.39996+t).add(0,world.random.nextDouble()*1.72-.59,0).normalize();
            dot(spark,center.add(dir.multiply(.14)),dir.multiply(strength*(.4+world.random.nextDouble())));
        }
    }
    private void scatter(Vec3d center,int count,double width,float size,double lift,BlockState fixed){
        for(int i=0;i<count;i++){
            var dir=radial((i+world.random.nextDouble()*.6)*TAU/count);
            var at=center.add(dir.multiply(width*(.66+.42*world.random.nextDouble())));
            var pos=BlockPos.ofFloored(at.add(0,-.25,0));
            if(!world.isChunkLoaded(pos)) continue;
            var state=world.getBlockState(pos);
            if(!state.isFullCube(world,pos)){
                pos=pos.down();
                state=world.getBlockState(pos);
                if(!state.isFullCube(world,pos)) continue;
            }
            var speed=dir.multiply(.09+world.random.nextDouble()*.16).add(0,lift*(.65+.6*world.random.nextDouble()),0);
            var start=new Vec3d(at.x,pos.getY()+1.08,at.z);
            FlyingChips.launch(world,fixed==null?state:fixed,start,speed,size);
            dot(new BlockStateParticleEffect(BLOCK,state),start,speed.multiply(.4));
        }
    }

    private void shock(boolean fire,boolean ice){
        if(t>12) return;
        double progress=(t+1)/13.;
        double radius=r*(1-Math.pow(1-progress,1.55));
        int count=(int)(12+radius*2.6);
        for(int i=0;i<count;i++){
            var dir=radial((i+.28*t)*TAU/count);
            var at=from.add(dir.multiply(radius)).add(0,.17+.09*Math.sin(5*i+t),0);
            var speed=dir.multiply(.085).add(0,.045+.09*world.random.nextDouble(),0);
            dot(fire?(i%2==0?FLAME:COPPER):ice?(i%2==0?SNOWFLAKE:FROZEN):i%3==0?CLOUD:GOLD,at,speed);
            if(i%4==0) dot(fire?SMALL_FLAME:ice?END_ROD:CRIT,at,speed.multiply(1.95));
        }
        if(t==0 || t==3 || t==7){
            var block=ice?Blocks.PACKED_ICE.getDefaultState():fire?Blocks.MAGMA_BLOCK.getDefaultState():null;
            scatter(from,t==0?10:7,Math.max(1.1,radius),ice?.35f:.44f,t==0?.46:.31,block);
        }
        if(t==0) spray(from.add(0,.37,0),fire?LAVA:ice?SNOWFLAKE:ELECTRIC_SPARK,17,.33);
    }

    private void strand(Vec3d start,boolean web,boolean spores){
        var axis=to.subtract(start).normalize();
        var u=side(axis); var v=u.crossProduct(axis);
        int count=Math.clamp((int)(start.distanceTo(to)*3.3),16,58);
        if(t==0 || t==2 || !web&&!spores && t%3==0){
            for(int i=1;i<=count;i++){
                double k=(double)i/count,angle=k*TAU*3+.74*t;
                var twist=u.multiply(Math.sin(angle)).add(v.multiply(Math.cos(angle)));
                var point=start.lerp(to,k).add(twist.multiply(.14*Math.sin(Math.PI*k)));
                dot(spores?ROSE:web?SILK:i%4==0?GOLD:SILVER,point,axis.multiply(.018));
            }
        }
        if(web){
            for(int j=0;j<3;j++){
                double a=t*.69+j*TAU/3;
                var turn=radial(a).multiply(r*.53);
                dot(SILK,to.add(turn).add(0,(t-5)*r*.095,0),turn.multiply(-.06));
            }
        }else if(spores && t%3==0){
            for(int i=0;i<12;i++){
                var unit=radial(i*TAU/12+t*.016);
                var point=to.add(unit.multiply(r*(.84+.15*Math.sin(i*3+t*.08))));
                dot(i%3==0?SPORE_BLOSSOM_AIR:ROSE,point.add(0,.18,0),UP.multiply(.034));
                dot(VIOLET,to.add(unit.multiply(r*((t/3)%10)/10.)),UP.multiply(.014));
            }
        }
    }

    private boolean step(){
        var kind=fx.kind();
        MobEntity m=world.getEntityById(fx.caster()) instanceof MobEntity a?a:null;
        boolean follows=switch(kind){
            case SHIELD,REEF,VORTEX,RAM,EMBERS,ENGINE,STORM,LEAP -> true;
            default -> false;
        };
        if(follows && (m==null || t>3 && Powers.remaining(m)<=0)) return true;
        var at=m==null?from:m.getPos();
        var ahead=m==null?to.subtract(from).normalize():Vec3d.fromPolar(0,m.getYaw());
        var across=side(ahead);
        double width=m==null?1:m.getWidth();
        switch(kind){
            case TREMOR, MAGMA, FROST -> {
                shock(kind==MAGMA,kind==FROST);
                if(kind==FROST && t>=14 && t%4==0 && m!=null && Powers.remaining(m)>0)
                    halo(at.add(0,.18,0),width*.72,SNOWFLAKE,7,.025);
            }
            case CABLE, WEB, SPORES -> strand(kind==WEB || m==null?from:m.getEyePos(),kind==WEB,kind==SPORES);
            case PARRY, BASH -> {
                if(t==0) spray(to,kind==PARRY?ELECTRIC_SPARK:CRIT,19,.36);
                if(t<4) halo(to,r*(t+1)*.24,kind==PARRY?GOLD:SILVER,11,.035);
            }
            case SHIELD -> {
                if(t%3==0) for(int j=-8;j<=8;j++){
                    double yaw=j*.123, lift=.55+.4*Math.sin(t*.22+j*.27);
                    var rim=ahead.rotateY((float)yaw).multiply(width*.62+1.05);
                    var point=at.add(rim).add(0,lift*m.getHeight(),0);
                    dot(Math.abs(j)==8?ELECTRIC_SPARK:j%2==0?GOLD:JADE,point,UP.multiply(.03));
                }
                if(t==0) scatter(at,9,width*.75,.27f,.23,null);
            }
            case LEAP, STORM, RAM, EMBERS, SURF -> {
                if(t==0 && (kind==LEAP || kind==RAM)) scatter(at,9,width*.7,.28f,.28,null);
                boolean water=kind==SURF, hot=kind==EMBERS, air=kind==STORM;
                for(int s=-1;s<=1;s+=2){
                    var heel=at.add(across.multiply(s*width*.44)).subtract(ahead.multiply(width*.43)).add(0,.12,0);
                    var trail=ahead.multiply(-.13).add(across.multiply(.056*s));
                    for(int j=0;j<3;j++){
                        var point=heel.add(trail.multiply(j*1.57)).add(0,.095*(1+Math.sin(t*.62+j)),0);
                        dot(water?BUBBLE:hot?SMALL_FLAME:air?ELECTRIC_SPARK:kind==LEAP?VIOLET:CLOUD,
                                point,trail.add(0,.042,0));
                    }
                    if(t%3==0){
                        dot(hot?SMOKE:water?SPLASH:air?FROZEN:kind==LEAP?END_ROD:CRIT,heel,trail);
                        if(kind==RAM) scatter(heel,2,.37,.23f,.19,null);
                    }
                    if(air && t%2==0){
                        var wing=heel.add(across.multiply(s*(.6+Math.sin(.36*t)*.38))).add(0,.46,0);
                        dot(END_ROD,wing,trail.multiply(.25));
                    }
                }
            }
            case REEF, VORTEX -> {
                if(!m.isTouchingWater() || t%2!=0) break;
                boolean vortex=kind==VORTEX;
                // Duas espirais próximas do animal também são visíveis em águas rasas.
                for(int j=0;j<6;j++){
                    double k=(j%3)/3., angle=t*.22+k*2.34+(j/3)*Math.PI;
                    var arm=radial(angle);
                    var edge=arm.multiply(width*.62+.57+k*.69);
                    var sample=at.add(edge).add(0,.2+k*1.72,0);
                    var flow=arm.multiply(vortex?-.07:.06).add(0,.071,0);
                    dot(vortex?(j%2==0?OCEAN:VIOLET):JADE,sample,flow);
                    dot(BUBBLE,sample.add(0,-.18,0),flow);
                }
                for(int j=0;j<24;j++){
                    double k=(j+.5)/24, angle=t*(vortex?.24:.081)+j*(vortex?TAU*2/24:2.39996);
                    var unit=radial(angle);
                    double h=vortex?(k-.5)*3.8:(k*2-1)*r;
                    var point=at.add(unit.multiply(vortex?r*k:Math.sqrt(Math.max(0,r*r-h*h)))).add(0,h,0);
                    var speed=vortex?unit.multiply(-.17).add(unit.z*.12,.045,-unit.x*.12):UP.multiply(.047);
                    dot(j%3==0?(vortex?VIOLET:JADE):BUBBLE,point,speed);
                    if(j%4==0) dot(vortex?GLOW:END_ROD,point,speed.multiply(.44));
                }
            }
            case SONAR, BLOOM -> {
                if(t%2!=0) break;
                double pulse=(1+t)/24.;
                double span=r*(1-Math.pow(1-pulse,2));
                boolean garden=kind==BLOOM;
                if(garden){
                    // Pétalas ascendentes ao longo dos flancos, acima do círculo no chão.
                    for(int j=0;j<6;j++){
                        var arm=radial(j*TAU/6+pulse*2.28);
                        var petal=from.add(arm.multiply(width*.6+.22+1.2*pulse))
                            .add(0,.32+pulse*(m==null?2:m.getHeight()+.82),0);
                        dot(j%2==0?ROSE:JADE,petal,arm.multiply(.032));
                        if(t%6==0) dot(CHERRY_LEAVES,petal,UP.multiply(.05));
                    }
                }
                halo(from.add(0,.18,0),span,garden?JADE:GOLD,Math.min(45,12+(int)(span*3)),.029);
                for(int j=0;j<7;j++){
                    var dir=radial(j*TAU/7+t*.102);
                    var point=from.add(dir.multiply(span*.79)).add(0,.27+pulse*.75,0);
                    dot(garden?HAPPY_VILLAGER:END_ROD,point,UP.multiply(.063));
                    if(garden && j%2==0) dot(CHERRY_LEAVES,point.add(0,.68,0),dir.multiply(.025));
                }
            }
            case ENGINE -> {
                if(t%3==0) for(int s=-1;s<=1;s+=2){
                    var vent=at.subtract(ahead.multiply(width*.38)).add(across.multiply(s*width*.43))
                        .add(0,m.getHeight()*.73,0);
                    dot(ELECTRIC_SPARK,vent,ahead.multiply(-.2).add(0,.14,0));
                    dot(SMOKE,vent,ahead.multiply(-.14).add(0,.05,0));
                }
                if(t==0) halo(at.add(0,.3,0),width*.7,COPPER,24,.1);
            }
            case PUNCH, CLAWS -> {
                var unit=to.subtract(from).normalize();
                var right=side(unit);
                var vertical=unit.crossProduct(right);
                if(t==0) spray(to,kind==PUNCH?ELECTRIC_SPARK:CRIT,20,.4);
                if(kind==PUNCH){
                    var center=to.add(unit.multiply(.17*t));
                    for(int j=0;j<19;j++){
                        double a=TAU*j/19;
                        var rim=right.multiply(Math.cos(a)).add(vertical.multiply(Math.sin(a)));
                        dot(j%3==0?GOLD:SILVER,center.add(rim.multiply(r*(t+1)*.094)),unit.multiply(.08));
                    }
                    if(t==0) scatter(new Vec3d(to.x,from.y,to.z),9,.83,.31f,.33,null);
                }else{
                    double k=t/7.-.5;
                    for(int j=-1;j<=1;j++){
                        var pos=to.add(right.multiply(k*1.13+j*.26)).add(0,-k*1.31+j*.11,0);
                        dot(SILVER,pos,unit.multiply(.03));
                        dot(CRIT,pos,right.multiply(.04));
                    }
                }
            }
            case MINING -> {
                if(t==0){
                    var material=Block.getStateFromRawId(fx.material());
                    var kick=from.subtract(to).normalize();
                    for(int j=0;j<(r>1?11:4);j++){
                        var scatter=radial(j*2.4);
                        var speed=kick.multiply(.11).add(scatter.multiply(.083))
                                .add(0,.09+world.random.nextDouble()*.13*r,0);
                        FlyingChips.launch(world,material,to.add(kick.multiply(.12)),speed,r>1?.29f:.135f);
                    }
                    spray(to,CRIT,r>1?15:6,.17);
                }
            }
        }
        return ++t>=fx.duration();
    }
}
