package dev.wildbonds.mount;

import net.fabricmc.fabric.api.attachment.v1.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.Identifier;

/** O primeiro assento de um camelo e a sela de um porco também podem ser usados sem vínculo. */
public enum HarvestPose {
    GOLEM, RAVAGER, HOGLIN, CAMEL, PANDA, PIG, MOOSHROOM;

    public static int blows(int level) {
        return switch(level) {
            case 2 -> 8;
            case 3 -> 7;
            case 4 -> 5;
            case 5 -> 3;
            default -> 10;
        };
    }

    private static final AttachmentType<Integer> REQUIRED=AttachmentRegistry.<Integer>builder()
        .syncWith(PacketCodecs.VAR_INT,AttachmentSyncPredicate.all())
        .buildAndRegister(Identifier.of("wildbonds","harvest_required"));

    public static void sync(MobEntity m,int level) {
        int total=blows(level);
        if(m.getAttachedOrElse(REQUIRED,0)!=total) m.setAttached(REQUIRED,total);
    }
    public static int required(MobEntity m) { return m.getAttachedOrElse(REQUIRED,blows(1)); }
    public static final int LIGHT_INTERVAL=10;
    public static final int INTERVAL=20;
    public static final int WINDUP=12;
    public static final int RESUME_TICKS=60;

    public boolean heavy() {
        return this==GOLEM || this==RAVAGER || this==HOGLIN || this==CAMEL;
    }

    private static final AttachmentType<Integer> PILOT = AttachmentRegistry.<Integer>builder()
        .syncWith(PacketCodecs.VAR_INT, AttachmentSyncPredicate.all())
        .buildAndRegister(Identifier.of("wildbonds","harvest_pilot"));

    public static void register() {}

    public static HarvestPose of(Entity animal) {
        var type=animal.getType();
        if (type==EntityType.IRON_GOLEM) return GOLEM;
        if (type==EntityType.RAVAGER) return RAVAGER;
        if (type==EntityType.HOGLIN) return HOGLIN;
        if (type==EntityType.CAMEL) return CAMEL;
        if (type==EntityType.PANDA) return PANDA;
        if (type==EntityType.PIG) return PIG;
        if (type==EntityType.MOOSHROOM) return MOOSHROOM;
        return null;
    }

    public static void pilot(MobEntity animal,Entity pilot) {
        if (of(animal)==null) return;
        if (pilot==null) {
            if (animal.hasAttached(PILOT)) animal.removeAttached(PILOT);
        } else if (animal.getAttachedOrElse(PILOT,-1)!=pilot.getId()) {
            animal.setAttached(PILOT,pilot.getId());
        }
    }

    public static void leave(MobEntity animal,Entity rider) {
        if (animal.getAttachedOrElse(PILOT,-1)==rider.getId()) pilot(animal,null);
    }

    public static boolean controls(Entity pilot,MobEntity animal) {
        return pilot!=null && dev.wildbonds.persistence.SharedRide.pilot(animal)==pilot && animal.getAttachedOrElse(PILOT,-1)==pilot.getId();
    }
}
