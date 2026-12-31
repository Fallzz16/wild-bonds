package dev.wildbonds.mount;

import dev.wildbonds.persistence.BondGrowth;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.HoglinEntity;
import net.minecraft.entity.mob.RavagerEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.passive.GoatEntity;
import net.minecraft.entity.passive.PandaEntity;
import net.minecraft.entity.passive.PolarBearEntity;
import net.minecraft.entity.passive.TurtleEntity;
import net.minecraft.entity.passive.SnifferEntity;
import net.minecraft.util.math.Vec3d;

/** Altura do couro em fração da altura real, velocidade base e impulso vertical. */
public enum GroundSeat {
    COW(.93f, .174f, .42),
    PANDA(.88f, .135f, .52),
    HOGLIN(.92f, .215f, .46),
    SPIDER(.88f, .195f, .39),
    RAVAGER(2.28f / 2.2f, .218f, .42, 0, .12f),
    IRON_GOLEM(2.14f / 2.7f, .158f, .40, .64f, 0),
    SNIFFER(2.12f / 1.75f, .149f, .40, 0, .18f),
    MOOSHROOM(.96f, .174f, .42, 0, .11f),
    SHEEP(.97f, .154f, .40),
    GOAT(.89f, .185f, .53, 0, -.12f),
    POLAR_BEAR(.99f, .187f, .44, 0, .12f),
    TURTLE(.66f / .4f, .105f, .34),
    AIR(.98f,0,0),
    DOLPHIN(.65f / .6f, 0f, 0);

    public static final int LEVEL=1;
    public static final int MAX_TRAINING=5;
    public final float height;
    public final float speed;
    public final double impulse;
    // Coordenadas locais em blocos, positivas à esquerda e à frente do corpo.
    public final float left, forward;
    GroundSeat(float height, float speed, double impulse) {
        this(height, speed, impulse, 0, 0);
    }
    GroundSeat(float height, float speed, double impulse, float left, float forward) {
        this.left = left;
        this.forward = forward;
        this.height=height;
        this.speed=speed;
        this.impulse=impulse;
    }

    Vec3d anchor(MobEntity mob) {
        var form=dev.wildbonds.persistence.Mutation.of(mob);
        if(form==dev.wildbonds.persistence.Mutation.CACHARONTE)return DolphinPose.neck(mob);
        if(form==dev.wildbonds.persistence.Mutation.URSABRASA)
            return new Vec3d(0,1.86,.12).multiply(mob.getScale()).rotateY(-mob.bodyYaw*(float)(Math.PI/180));
        if(form==dev.wildbonds.persistence.Mutation.NEVASTRO)
            return new Vec3d(0,mob.getHeight(),0);
        if(form==dev.wildbonds.persistence.Mutation.MORTE)
            return new Vec3d(.595,1.485,.6175).multiply(mob.getScale()).rotateY(-mob.bodyYaw*(float)(Math.PI/180));
        double y = this==AIR ? dev.wildbonds.persistence.GreatFlightForm.seatHeight(mob) : mob.getHeight()*height;
        if(form==dev.wildbonds.persistence.Mutation.BASTIAO)y+=.28*mob.getScale();
        if(this==SPIDER)y=mob.getHeight()*WallPose.height(mob);
        if(BackSupport.frame(mob)!=null)return new Vec3d(0,BackSupport.level(mob,y),0);
        if (left == 0 && forward == 0) return new Vec3d(0, y, 0);
        return new Vec3d(left * mob.getScale(), y, forward * mob.getScale())
            .rotateY(-mob.bodyYaw * (float)(Math.PI / 180));
    }

    public static GroundSeat forType(EntityType<?> type) {
        if(type==EntityType.BAT || type==EntityType.PARROT || type==EntityType.BEE || type==EntityType.ALLAY
                || type==EntityType.PHANTOM || type==EntityType.GHAST) return AIR;
        if(type==EntityType.COW) return COW;
        if(type==EntityType.PANDA) return PANDA;
        if(type==EntityType.HOGLIN) return HOGLIN;
        if(type==EntityType.SPIDER) return SPIDER;
        if(type==EntityType.RAVAGER) return RAVAGER;
        if(type==EntityType.IRON_GOLEM) return IRON_GOLEM;
        if(type==EntityType.SNIFFER) return SNIFFER;
        if (type == EntityType.MOOSHROOM) return MOOSHROOM;
        if (type == EntityType.SHEEP) return SHEEP;
        if (type == EntityType.GOAT) return GOAT;
        if (type == EntityType.POLAR_BEAR) return POLAR_BEAR;
        if (type == EntityType.TURTLE) return TURTLE;
        if (type == EntityType.DOLPHIN) return DOLPHIN;
        return null;
    }

    public boolean swims() { return this == TURTLE || this == DOLPHIN; }

    public boolean fits(MobEntity mob) {
        return mob.isAlive() && !mob.isBaby() && !mob.isAiDisabled() && !mob.hasVehicle()
            && !mob.isLeashed() && mob.getWidth()>=.80 && BondGrowth.fits(mob)
            && (!(mob instanceof HoglinEntity h) || !h.canConvert());
    }
    public boolean ready(MobEntity mob) {
        if (mob instanceof RavagerEntity r)
            return !r.hasActiveRaid() && r.getStunTick() == 0 && r.getRoarTick() == 0 && r.getAttackTick() == 0;
        if (mob instanceof IronGolemEntity g) return g.getAttackTicksLeft() == 0;
        if (mob instanceof SnifferEntity s) return !s.isDiggingOrSearching();
        if (mob instanceof PolarBearEntity bear) return !bear.isWarning();
        if (mob instanceof TurtleEntity turtle) return !turtle.hasEgg() && !turtle.isDiggingSand();
        if (mob instanceof GoatEntity goat) return goat.getPose() != net.minecraft.entity.EntityPose.LONG_JUMPING;
        return !(mob instanceof PandaEntity panda) || panda.isIdle();
    }
}
