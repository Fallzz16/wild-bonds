package dev.wildbonds.persistence;

import net.fabricmc.fabric.api.attachment.v1.*;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;

/** Escala do vínculo. O atributo nativo sincroniza modelo, olhos, dimensões e passageiros. */
public final class BondGrowth {
    private BondGrowth() {}
    private static final Identifier SIZE=Identifier.of("wildbonds","affinity_growth");
    private static final AttachmentType<Boolean> WAITING=AttachmentRegistry.create(
        Identifier.of("wildbonds","growth_waiting"));

    static void register() {}

    public static GrowthCurve curve(MobEntity m) {
        return Mutation.of(m)!=null || IronSpider.is(m) ? GrowthCurve.MUTANT : GrowthCurve.NORMAL;
    }

    public static float factor(MobEntity m) {
        var attribute=m.getAttributeInstance(EntityAttributes.GENERIC_SCALE);
        var modifier=attribute==null ? null : attribute.getModifier(SIZE);
        return modifier==null ? 1 : (float)(1+modifier.value());
    }

    // Upgrade only known legacy sizes, preserving custom sizes and young animals.
    private static double legacySize(MobEntity m) {
        if (m.isBaby() || Family.young(m) || Family.natural(m)) return 0;
        Mutation form=Mutation.of(m);
        if(form==null && !IronSpider.is(m))return 0;
        var sea=MarineEpic.of(m);
        double old=sea!=null?sea.originalScale:form==Mutation.NEVASTRO?1.54:form==Mutation.MORTE?1.65:
            form==null || form.epicSize()!=1?1:0;
        return old>0 && Math.abs(m.getAttributeBaseValue(EntityAttributes.GENERIC_SCALE)-old)<.0001 ? old : 0;
    }

    public static boolean fits(MobEntity m) {
        if (legacySize(m)>0) return true;
        float original=m.getScale()/factor(m);
        original /= Mutation.adultScale(m);
        return original>=.95f && original<=1.05f;
    }

    static int stage(MobEntity m) {
        return curve(m).stage(factor(m));
    }

    // Preserve o alcance efetivo de cada etapa mesmo com a nova altura dos olhos.
    static double extraReach(MobEntity m) {
        return switch (stage(m)) {
            case 2 -> .5;
            case 3 -> 1;
            case 4 -> 2;
            case 5 -> 3;
            default -> 0;
        };
    }

    private static boolean room(MobEntity m,float ratio) {
        var w=m.getWorld();
        // Mesmo sentado ou nadando, reserve também o volume necessário para ficar em pé.
        var size=m.getDimensions(EntityPose.STANDING).scaled(ratio);
        Box box=size.getBoxAt(m.getPos()).union(m.getDimensions(m.getPose()).scaled(ratio).getBoxAt(m.getPos()));
        BlockPos low=BlockPos.ofFloored(box.minX,box.minY,box.minZ);
        BlockPos high=BlockPos.ofFloored(box.maxX,box.maxY,box.maxZ);
        return !w.isOutOfHeightLimit(low) && !w.isOutOfHeightLimit(high) && w.getWorldBorder().contains(box)
            && w.isRegionLoaded(low,high) && w.isSpaceEmpty(m,box)
            && w.getOtherEntities(m,box,e->e instanceof LivingEntity && e.isAlive() && !e.isSpectator()).isEmpty();
    }

    private static void set(MobEntity m,float target) {
        var attr=m.getAttributeInstance(EntityAttributes.GENERIC_SCALE);
        if (attr==null || factor(m)==target) return;
        attr.removeModifier(SIZE);
        if (target>1) attr.addTemporaryModifier(new EntityAttributeModifier(SIZE,target-1,
            EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        m.calculateDimensions();
    }

    /** Somente para o comando, antes de inserir a entidade e de criar o vínculo. */
    static boolean prepareSpawn(MobEntity m,int level) {
        if (!MountSkills.supported(m)) return true;
        float target=FlightGear.size(m,curve(m).size(level));
        if (target==1f) return true;
        if (!room(m,target)) return false;
        set(m,target);
        return true;
    }

    static boolean update(MobEntity m) {
        if (!MountSkills.supported(m)) return true;
        float target=FlightGear.size(m,curve(m).size(MountCargo.level(m)));
        float current=factor(m);
        if (target>current && (m.isBaby() || m.hasVehicle() || m.hasPassengers() || !fits(m)
                || !room(m,target/current))) {
            if (!m.hasAttached(WAITING)) m.setAttached(WAITING,true);
            return false;
        }
        if (m.hasAttached(WAITING)) m.removeAttached(WAITING);
        set(m,target);
        return true;
    }

    public static void retry(MobEntity m) {
        if ((m.age+m.getId())%20!=0 || m.hasPassengers() || !(m.getWorld() instanceof ServerWorld w)) return;
        double old=legacySize(m);
        if (old>0 && !m.hasVehicle() && room(m,(float)(Mutation.adultScale(m)/old)))
            Nursery.size(m,Mutation.adultScale(m));
        if (!m.hasAttached(WAITING) || !MountSkills.valid(m)) return;
        if (update(m)) {
            var player=w.getServer().getPlayerManager().getPlayer(m.getAttachedOrThrow(AttachmentStorage.RECORD).ownerId());
            if (player!=null && player.getWorld()==w && player.squaredDistanceTo(m)<1024)
                Approach.reply(player,"grown",m.getDisplayName(),label(m));
        }
    }

    static String label(MobEntity m) {
        return GrowthCurve.format(factor(m));
    }
}
