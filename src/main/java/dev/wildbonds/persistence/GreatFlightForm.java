package dev.wildbonds.persistence;

import dev.wildbonds.mount.GroundSeat;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.BatEntity;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;

public final class GreatFlightForm {
    private GreatFlightForm(){}
    private static final AttachmentType<Boolean> SUN=AttachmentRegistry.<Boolean>builder()
        .syncWith(PacketCodecs.BOOL,AttachmentSyncPredicate.all()).buildAndRegister(Identifier.of("wildbonds","sun_basking"));
    static void register(){}
    // O modificador de escala pertence à faixa e já é sincronizado pelo servidor.
    public static boolean active(MobEntity m){return FlightGear.small(m) && BondGrowth.factor(m)>2f;}
    public static boolean sunning(MobEntity m){return m.getAttachedOrElse(SUN,false);}
    public static double seatHeight(MobEntity m){
        if(!active(m))return m.getHeight()*GroundSeat.AIR.height;
        double seat=switch(Bonds.species(m)){
            case "bat" -> 17.9;
            case "parrot" -> 17.35;
            case "bee" -> 18.48;
            default -> 24.74;
        };
        return m.getHeight()*seat/24.;
    }
    public static boolean bask(BatEntity bat){
        boolean was=sunning(bat);
        if(!was && (bat.age+bat.getId())%12!=0)return false;
        var w=bat.getWorld();
        var feet=bat.getBlockPos();
        var floor=feet.down();
        boolean sunny=active(bat) && !bat.hasPassengers() && !bat.hasVehicle() && !bat.isLeashed()
            && !bat.isRoosting() && !bat.isTouchingWater() && !bat.isOnFire() && bat.hurtTime==0
            && bat.getTarget()==null && w.getDimension().hasSkyLight() && w.isDay() && !w.isRaining()
            && w.isSkyVisible(feet.up()) && w.getBlockState(floor).isSideSolidFullSquare(w,floor,Direction.UP)
            && CompanionOrders.canBask(bat);
        if(sunny!=was){
            if(sunny)bat.setAttached(SUN,true);else bat.removeAttached(SUN);
        }
        if(!sunny)return false;
        float azimuth=Math.sin(w.getSkyAngle(1)*2*Math.PI)>0?90:-90;
        float heading=net.minecraft.util.math.MathHelper.stepUnwrappedAngleTowards(bat.getYaw(),azimuth,4);
        bat.setYaw(heading);bat.setBodyYaw(heading);bat.setHeadYaw(heading);
        bat.getNavigation().stop();bat.stopMovement();
        bat.setVelocity(0,Math.min(0,bat.getVelocity().y),0);
        return true;
    }
}
