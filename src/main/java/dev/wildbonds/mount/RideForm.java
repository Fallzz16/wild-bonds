package dev.wildbonds.mount;

import dev.wildbonds.persistence.*;
import net.minecraft.entity.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.*;
import net.minecraft.util.math.Vec3d;
import static dev.wildbonds.persistence.MountStep.ramp;
import static dev.wildbonds.persistence.MountStep.travel;

/** Physical saddle profiles, independent of a hybrid's coat and of its controls. */
public enum RideForm {
    HORSE(22,17,1.32f,.12f,5.9f,7.35f),
    CAMEL(26,19,.78f,.06f,6.7f,6.1f),
    LLAMA(21,16,1.17f,.18f,4.7f,7.1f),
    PIG(15,13,1.74f,.21f,5.1f,6.5f),
    STRIDER(20,17,.88f,.11f,6.3f,6),
    COW(20,16,1.01f,.16f,6.1f,6.7f),
    MOOSHROOM(21,17,1.02f,.14f,6.3f,6.1f),
    GOAT(17,14,1.56f,.24f,4.7f,7.5f),
    SHEEP(18,14,1.4f,.15f,5.6f,6.4f),
    PANDA(22,18,.86f,.2f,6.55f,6.2f),
    BEAR(24,18,.93f,.27f,6.85f,7.4f),
    BOAR(19,15,1.28f,.31f,6.6f,7.45f),
    RAVAGER(26,21,.77f,.26f,7.1f,7.6f),
    SNIFFER(27,21,.66f,.17f,7.2f,6.5f),
    SPIDER(17,14,1.57f,.43f,7.6f,8.25f),
    TURTLE(16,14,.88f,.32f,7.45f,7.85f),
    DOLPHIN(17,15,1.47f,.44f,4.9f,8.4f),
    SHELL(39,30,.65f,.12f,4,6),
    ABYSS(26,20,.66f,.32f,7.1f,8.1f),
    BAT(19,15,1.61f,.38f,4.95f,8.5f),
    BEE(17,14,2.21f,.32f,5.2f,7.6f),
    PARROT(18,15,1.47f,.35f,4.4f,8.4f),
    FLIGHT(22,17,1.23f,.33f,5.8f,8),
    SHOULDER(27,20,.73f,.13f,3.5f,5.3f),
    PALM(31,25,.62f,.055f,1.8f,4.8f),
    CROWN(36,30,.68f,.21f,6.3f,7.5f),
    ICE(31,25,.85f,.08f,2.5f,6.4f),
    CABIN(37,24,.86f,.14f,3.6f,6.5f);

    public final int up, down;
    public final float beat,lean,width,reach;
    RideForm(int up,int down,float beat,float lean,float width,float reach){
        this.up=up;this.down=down;this.beat=beat;this.lean=lean;this.width=width;this.reach=reach;
    }
    public boolean wings(){return this==BAT||this==BEE||this==PARROT||this==FLIGHT;}
    public boolean aquatic(){return this==SHELL||this==DOLPHIN||this==ABYSS||this==TURTLE;}
    public boolean bench(){return this==PALM||this==SHOULDER||this==CABIN;}
    public boolean low(){return this==PIG||this==SHEEP||this==GOAT||this==SPIDER||this==TURTLE;}
    public static RideForm of(MobEntity m){
        var form=Mutation.of(m);
        if(form==Mutation.NEVASTRO)return CROWN;
        if(form==Mutation.NAUTILARCA)return SHELL;
        if(form==Mutation.MORTE)return PALM;
        if(form==Mutation.FERRABRAS)return CABIN;
        if(FrostFrame.is(m))return ICE;
        if(Mutation.walking(m))return SPIDER;
        var seat=GroundSeat.forType(m.getType());
        if(seat==null){
            if(m instanceof CamelEntity)return CAMEL;
            if(m instanceof LlamaEntity)return LLAMA;
            if(m.getType()==EntityType.PIG)return PIG;
            if(m.getType()==EntityType.STRIDER)return STRIDER;
            return HORSE;
        }
        return switch(seat){
            case COW -> COW; case MOOSHROOM -> MOOSHROOM; case SHEEP -> SHEEP;
            case GOAT -> GOAT; case HOGLIN -> BOAR; case PANDA -> PANDA;
            case POLAR_BEAR -> BEAR; case SNIFFER -> SNIFFER; case SPIDER -> SPIDER;
            case RAVAGER -> RAVAGER; case IRON_GOLEM -> SHOULDER; case TURTLE -> TURTLE;
            case DOLPHIN -> MarineEpic.of(m)!=null?ABYSS:DOLPHIN;
            case AIR -> m.getType()==EntityType.BAT?BAT:m.getType()==EntityType.BEE?BEE:
                m.getType()==EntityType.PARROT?PARROT:FLIGHT;
        };
    }

    /** Shared world-space coordinates for the passenger path and the two articulated giants. */
    public static Vec3d palm(MobEntity m,float t){
        float open=ramp(0,4,t),lift=travel(7,21,t);
        double k=m.getScale();
        return new Vec3d(.595+.23*(open-lift),1.485-1.22*(open-lift)+.045*(ramp(12,18,t)-ramp(18,22,t)),
            .6175+.24*(open-lift)).multiply(k);
    }
    public static Vec3d snowHand(MobEntity m,float t,int side){
        float coil=ramp(0,4,t),raise=travel(5,14,t),returning=ramp(18,22,t);
        double k=.72*m.getScale()/16;
        return new Vec3d(side*(21-3*coil-5*raise+8*returning),12-6*coil+32*raise-26*returning,
            5+7*coil+2*raise-9*returning).multiply(k);
    }
    public static boolean sliding(MountStep s,MobEntity h){
        return (s.from()==MountStep.END || s.from()>0 && s.to()==MountStep.END)
            && h.getWorld().getFluidState(net.minecraft.util.math.BlockPos.ofFloored(s.ground())).isIn(net.minecraft.registry.tag.FluidTags.WATER);
    }
    public static float pull(float t,boolean slide){
        if(slide)return ramp(0,14,t);
        return .30f*ramp(2,7,t)+.34f*ramp(6,11.5f,t)+.36f*ramp(10.5f,15.5f,t);
    }
    public Vec3d path(MountStep step,MobEntity h,Vec3d saddle,float t){
        Vec3d floor=step.ground();
        if(t<=0)return floor;
        if(t>=MountStep.END)return saddle;
        var axis=MountStep.across(h);
        var out=axis.multiply(step.side());
        var forward=axis.rotateY(-(float)Math.PI/2);
        var origin=h.getPos();
        double span=h.getWidth()*.5;
        float load=travel(0,5,t),drive=travel(3,12,t),swing=ramp(8,17,t),sit=ramp(14,20,t);
        if(this==PALM || this==CROWN){
            var hand=this==PALM?palm(h,t):snowHand(h,t,step.side());
            var grip=origin.add(axis.multiply(hand.x)).add(forward.multiply(hand.z)).add(0,hand.y,0);
            grip=grip.add(0,this==CROWN?-.46:-.60,0);
            // Move along the side while the hand lowers, then step onto it.
            // Following its vertical component before contact used to lift the rider
            // into empty space and pull them back down.
            float along=travel(0,6.8f,t);
            var at=floor.lerp(new Vec3d(grip.x,floor.y,grip.z),along);
            double lift=(grip.y-floor.y)*ramp(3.6f,6.8f,t);
            if(this==PALM){
                // Let the hand unfold first. Step around the outside of the wrist
                // and clear the finger bases before settling on the palm.
                float edge=ramp(0,3.3f,t)-ramp(3.3f,7,t);
                return at.add(out.multiply(.32*edge)).add(0,lift+.18*(ramp(2,4.8f,t)-ramp(4.8f,7,t)),0)
                    .lerp(saddle,ramp(20,22,t));
            }
            at=at.add(0,lift+.12*(ramp(2,4.5f,t)-ramp(4.5f,7,t)),0);
            float climb=travel(12,20,t);
            var rim=saddle.add(out.multiply(.72)).add(0,.12,0);
            var climbXZ=at.lerp(rim,travel(13.4f,20,t)).lerp(saddle,ramp(18,22,t));
            // Push off the raised hand, clear the pumpkin rim, then seat the hip.
            double y=at.y+(rim.y-at.y)*climb+.20*(ramp(15,19,t)-ramp(19,22,t))-.12*ramp(19,22,t);
            return new Vec3d(climbXZ.x,y,climbXZ.z);
        }
        if(this==CABIN){
            var rail=origin.add(forward.multiply(-span-.37));
            return floor.lerp(new Vec3d(rail.x,floor.y,rail.z),load)
                .lerp(saddle.add(forward.multiply(-.68)),ramp(4,15,t)).lerp(saddle,ramp(13,22,t));
        }
        double rise=saddle.y-floor.y;
        boolean wet=aquatic() && h.isTouchingWater();
        if(this==SHELL){
            boolean dock=rise<=.15;
            boolean slide=sliding(step,h);
            double edge=.49*h.getScale()+.34;
            var flank=origin.add(out.multiply(edge));
            // Feet clear the lip before weight transfers to the seated hip.
            float over=dock?ramp(5,20,t):slide?travel(10,21,t):travel(12.6f,21.8f,t);
            var at=floor.lerp(flank,travel(0,5,t)).lerp(saddle,over);
            double height;
            if(dock){
                height=floor.y+rise*ramp(10,21,t)+.19*(ramp(1,8,t)-ramp(11,21,t));
            }else{
                double crest=saddle.y+.58;
                height=floor.y+(crest-floor.y)*pull(t,slide)-.58*ramp(16,22,t);
            }
            double rock=slide?-.15*ramp(0,5,t):.075*Math.sin(t*Math.PI/3)*ramp(0,3,t);
            return new Vec3d(at.x,height,at.z).add(forward.multiply(rock*(1-over)));
        }
        if(wet){
            var flank=saddle.add(out.multiply(span+.29));
            var swim=floor.lerp(new Vec3d(flank.x,floor.y+.34*rise,flank.z),travel(0,9,t));
            return swim.lerp(new Vec3d(flank.x,saddle.y+.32,flank.z),travel(4,13,t)).lerp(saddle,travel(11.6f,21.7f,t)).add(0,.16*(drive-sit),0)
                .add(forward.multiply(.18*(load-swing)));
        }
        var support=origin.add(out.multiply(span+.29)).add(forward.multiply(-.08));
        if(h.getPassengerList().size()>1 || this==SNIFFER || this==RAVAGER || this==CAMEL)
            support=support.add(forward.multiply(saddle.subtract(origin).dotProduct(forward)));
        if(this==SHOULDER || this==ICE || this==SNIFFER || this==RAVAGER || rise>2.5){
            var first=new Vec3d(support.x,floor.y+.43*rise,support.z);
            var last=origin.add(out.multiply(span+.24)).add(forward.multiply(saddle.subtract(origin).dotProduct(forward)));
            return floor.lerp(first,travel(0,8,t))
                .lerp(new Vec3d(last.x,saddle.y+(this==ICE?.14:.39),last.z),travel(6,15,t))
                .lerp(saddle,travel(13.5f,21.8f,t));
        }
        if(low()||step.high()){
            drive=ramp(3,12,t);
        }
        var at=floor.lerp(support,load).lerp(saddle.add(out.multiply(span+.17)),drive).lerp(saddle,travel(10.3f,20,t));
        double y=floor.y+rise*drive+(step.high()?.06:low()?.1:wings()?.36:.28)*(drive-sit)
            +.034*(ramp(18,22,t)-ramp(16,18,t));
        return new Vec3d(at.x,y,at.z).add(forward.multiply((wings()?.19:.105)*(ramp(3,10,t)-ramp(11,18,t))));
    }
}
