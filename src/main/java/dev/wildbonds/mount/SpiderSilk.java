package dev.wildbonds.mount;

import net.fabricmc.fabric.api.attachment.v1.*;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.*;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;

/** O servidor guarda o comprimento e a velocidade. Apenas o ponto fixo é necessário para desenhar o fio. */
public final class SpiderSilk {
    private static final double HARNESS=.45, REEL=.16, GRAVITY=.067, LIMIT=.78;
    private static final PacketCodec<RegistryByteBuf,Vec3d> CODEC=PacketCodec.ofStatic(
        (buf,v)->buf.writeVec3d(v),buf->buf.readVec3d());
    private static final AttachmentType<Vec3d> ANCHOR=AttachmentRegistry.<Vec3d>builder()
        .syncWith(CODEC,AttachmentSyncPredicate.all()).buildAndRegister(Identifier.of("wildbonds","silk_anchor"));
    private static final AttachmentType<SpiderSilk> TETHER=AttachmentRegistry.create(Identifier.of("wildbonds","tether"));

    private final Vec3d anchor;
    private final BlockPos block;
    private final double maxLength, departurePlane;
    private final boolean ledge;
    private final Direction originWall;
    private double length;
    private Vec3d previous, attempted=Vec3d.ZERO;
    private boolean suspended, leftWall, awayFromRoof;
    private int ticks;

    private SpiderSilk(MobEntity m,BlockPos block,Vec3d anchor,int level,boolean ledge,Direction wall) {
        this.anchor=anchor;
        this.block=block.toImmutable();
        this.maxLength=12+6*level;
        this.ledge=ledge;
        this.originWall=wall;
        departurePlane=wall==null ? 0 : (ledge ? anchor : m.getPos()).dotProduct(Vec3d.of(wall.getVector()))
            + (ledge ? 0 : m.getWidth()*.5);
        length=Math.clamp(harness(m).distanceTo(anchor),.8,maxLength);
    }

    public static void register() {}
    public static Vec3d anchor(Entity m) { return m.getAttached(ANCHOR); }
    public static boolean attached(MobEntity m) { return m.hasAttached(TETHER); }
    public static void clear(MobEntity m) {
        if (m.hasAttached(TETHER)) m.removeAttached(TETHER);
        if (m.hasAttached(ANCHOR)) m.removeAttached(ANCHOR);
    }

    private static Vec3d harness(MobEntity m) { return m.getPos().add(0,HARNESS*m.getScale(),0); }
    private static boolean solid(ServerWorld w,BlockPos b) {
        if (!w.isChunkLoaded(b) || !w.getWorldBorder().contains(b) || w.isOutOfHeightLimit(b)) return false;
        var state=w.getBlockState(b);
        return state.getFluidState().isEmpty() && Block.isShapeFullCube(state.getCollisionShape(w,b));
    }

    private static BlockHitResult cast(MobEntity m,Vec3d start,Vec3d end) {
        if (!RidingSpace.loaded(m.getWorld(),new Box(start,end).expand(.001))) return null;
        var hit=m.getWorld().raycast(new RaycastContext(start,end,RaycastContext.ShapeType.COLLIDER,
            RaycastContext.FluidHandling.NONE,m));
        return hit.getType()==HitResult.Type.BLOCK && !hit.isInsideBlock() ? hit : null;
    }

    public static boolean attach(MobEntity m,PlayerEntity p,int level) {
        if (!(m.getWorld() instanceof ServerWorld w) || m.isInLava() || m.isTouchingWater()) return false;
        WallPose pose=WallPose.get(m);
        Vec3d start=harness(m);
        double reach=8+4*level;
        Direction wall=null;
        if (pose!=null && Math.abs(pose.tilt)<135)
            wall=Direction.getFacing(-pose.up.x,0,-pose.up.z);
        BlockHitResult hit=null;
        // Prioridade para o teto de apoio ou para uma face mais alta indicada pela mira.
        if (pose==null || Math.abs(pose.tilt)<135) {
            Vec3d look=p.getRotationVec(1);
            if (look.y>.12) {
                var target=cast(m,p.getEyePos(),p.getEyePos().add(look.multiply(reach)));
                if (target!=null && target.getPos().y>start.y+1.6) {
                    var near=cast(m,start,target.getPos().add(look.multiply(.06)));
                    if (near!=null && near.getBlockPos().equals(target.getBlockPos())
                            && near.getPos().distanceTo(start)<=reach) hit=near;
                }
            }
        }
        if (hit==null) hit=cast(m,start,start.add(0,reach,0));
        if (hit==null && wall!=null) {
            Vec3d into=Vec3d.of(wall.getVector()).multiply(m.getWidth()*.5+.2);
            hit=cast(m,start,start.add(into).add(0,1.4,0));
            if (hit==null) hit=cast(m,start,start.add(into));
        }
        boolean edge=false;
        if (hit==null && m.isOnGround()) {
            hit=cast(m,start,start.add(0,-.8*m.getScale(),0));
            edge=true;
        }
        if (hit==null || !solid(w,hit.getBlockPos())) return false;
        Vec3d point=hit.getPos().add(Vec3d.of(hit.getSide().getVector()).multiply(.018));
        if (edge) {
            // O fio passa pela beirada mais próxima na direção de saída.
            var side=Direction.fromRotation(p.getYaw());
            wall=side.getOpposite();
            point=Vec3d.ofCenter(hit.getBlockPos()).add(0,.52,0).add(Vec3d.of(side.getVector()).multiply(.512));
        }
        var silk=new SpiderSilk(m,hit.getBlockPos(),point,level,edge,wall);
        m.setAttached(TETHER,silk);
        m.setAttached(ANCHOR,point);
        return true;
    }

    public static boolean tick(MobEntity m,PlayerEntity p,Steering input,boolean lower,SpiderClimb climb) {
        SpiderSilk silk=m.getAttached(TETHER);
        if (silk==null) return false;
        if (!(m.getWorld() instanceof ServerWorld w) || !solid(w,silk.block)
                || m.isTouchingWater() || m.isInLava() || m.isLeashed() || !Float.isFinite(p.getYaw())) {
            clear(m);
            return false;
        }
        if (climb.unwind(m,p)) return true;
        return silk.swing(m,p,input,lower,climb,w);
    }

    private boolean swing(MobEntity m,PlayerEntity p,Steering input,boolean lower,SpiderClimb climb,ServerWorld w) {
        Vec3d at=harness(m);
        boolean up=input.jumpHeld() && input.fresh(w.getTime());
        boolean down=lower && input.fresh(w.getTime());
        int reel=Boolean.compare(down,up);
        double distance=at.distanceTo(anchor);
        if (distance>maxLength+1 || !RidingSpace.loaded(w,new Box(at,anchor).expand(.001))) {
            clear(m);
            return false;
        }
        if (!suspended) {
            // Com o fio preso ao piso ainda é possível caminhar até a borda.
            if (m.isOnGround() && (ledge || reel>=0)) {
                if (distance>maxLength || ledge && distance>3*m.getScale()) clear(m);
                else length=Math.max(.8,distance);
                return false;
            }
            suspended=true;
            length=Math.clamp(distance,.8,maxLength);
        }
        if (m.isOnGround() && ticks>3 && reel>=0) {
            clear(m);
            return false;
        }
        // Recolher o fio não conta como o primeiro toque do salto na superfície de chegada.
        input.takePress();
        if (!ledge || !block.equals(BlockPos.ofFloored(at))) {
            var obstacle=cast(m,anchor,at);
            if (obstacle!=null && !obstacle.getBlockPos().equals(block)) {
                // A linha não pode atravessar uma parede. Tente alcançar a face tocada antes de soltar.
                if (catchSurface(m,p,climb,up)) return true;
                clear(m);
                p.sendMessage(Text.translatable("wildbonds.skill.snag"),true);
                return false;
            }
        }
        if (ticks>0 && catchSurface(m,p,climb,up)) return true;
        ticks++;
        if (reel>0 && length>=maxLength && ticks%40==0)
            p.sendMessage(Text.translatable("wildbonds.skill.end"),true);
        double nextLength=Math.clamp(length+reel*REEL,.78,maxLength);

        // A velocidade medida já inclui o recorte de colisões do último tick.
        Vec3d v=previous==null ? m.getVelocity().multiply(.7,0,.7) : at.subtract(previous);
        previous=at;
        Vec3d push=new Vec3d(input.side()/.72,0,input.forward()/(input.forward()<0?.55:1))
            .rotateY(-p.getYaw()*(float)(Math.PI/180)).multiply(.031);
        Vec3d offset=at.subtract(anchor);
        Vec3d radial=offset.normalize();
        push=push.subtract(radial.multiply(push.dotProduct(radial)));
        Vec3d velocity=v.multiply(.985).add(push).add(0,-GRAVITY,0);
        if (velocity.lengthSquared()>LIMIT*LIMIT) velocity=velocity.normalize().multiply(LIMIT);

        // Restrição unilateral: a seda traciona quando esticada e nunca empurra.
        Vec3d next=offset.add(velocity);
        if (next.lengthSquared()>nextLength*nextLength)
            next=next.normalize().multiply(nextLength);
        Vec3d move=next.subtract(offset);
        if (move.lengthSquared()>LIMIT*LIMIT) move=move.normalize().multiply(LIMIT);
        // Pare a subida exatamente no plano de encaixe, antes de tocar a caixa do piloto.
        if (move.y>0) {
            Vec3d dest=m.getPos().add(move);
            BlockPos roof=BlockPos.ofFloored(dest.x,dest.y+WallPose.ceilingHeight(m)+.001,dest.z);
            if (solid(w,roof)) {
                double remaining=roof.getY()-m.getY()-WallPose.ceilingHeight(m);
                if (remaining>=-.03) move=new Vec3d(move.x,Math.max(0,remaining),move.z);
            }
        }
        // Barre o arco se o meio do fio enroscar. A colisão nativa resolve a ponta junto à aranha.
        var obstruction=cast(m,anchor,at.add(move));
        if (obstruction!=null && !obstruction.getBlockPos().equals(block)
                && obstruction.getPos().squaredDistanceTo(at.add(move))>.8*.8) {
            move=Vec3d.ZERO;
            nextLength=length;
        }
        // Se o piso ou a parede bloquear o recolhimento, não acumule tensão para o próximo tick.
        length=Math.min(maxLength,Math.max(nextLength,distance-REEL));
        attempted=move;
        m.stopMovement();
        m.setJumping(false);
        m.setForwardSpeed(0);
        m.setVelocity(move);
        m.fallDistance=0;
        m.setYaw(p.getYaw());
        m.setHeadYaw(p.getYaw());
        m.setBodyYaw(p.getYaw());
        return true;
    }

    private boolean catchSurface(MobEntity m,PlayerEntity p,SpiderClimb climb,boolean up) {
        if (attempted.y<-.01 || anchor.y-m.getY()>WallPose.ceilingHeight(m)+.22) awayFromRoof=true;
        if ((up || awayFromRoof && attempted.y>0) && climb.catchRoof(m,p)) {
            clear(m);
            return true;
        }
        for (var side:Direction.Type.HORIZONTAL) {
            Vec3d dir=Vec3d.of(side.getVector());
            boolean away=side==originWall && !leftWall;
            // Acima da beirada ainda não há parede na altura da aranha. Só reative
            // a aderência automática nessa face depois de afastar o corpo no balanço.
            if (away && departurePlane-m.getPos().dotProduct(dir)>m.getWidth()*.5+.18) leftWall=true;
            if (away ? !up || ticks<=4 : attempted.dotProduct(dir)<.006) continue;
            if (climb.catchWall(m,p,side)) {
                clear(m);
                return true;
            }
        }
        return false;
    }
}
