package dev.wildbonds.mount;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.Block;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.*;
import net.minecraft.world.World;

import static dev.wildbonds.mount.WallPose.STEPS;

/** Sessão transitória de uma única aranha com piloto validado pelo servidor. */
public final class SpiderClimb {
    private static final boolean ENABLED = !FabricLoader.getInstance().isModLoaded("nyfsspiders")
        && !Boolean.getBoolean("wildbonds.disableWallClimb");
    private static final double REACH = .065;
    private static final double CLIMB = .16;
    private static final double LIP_STEP = .15;
    private Direction face;
    private int tilt;
    private int turn;
    private int releaseDelay;
    private static final int DOUBLE_TAP_TICKS = 8;
    private long firstTap = -1;
    private boolean overLip;
    private boolean landing;
    private boolean headFirst;
    private enum Roof { NONE, ENTERING, WALKING, LEAVING }
    private Roof roof = Roof.NONE;
    private int roofTurn;
    private int surfaceTurn;
    private int contactGrace;
    private int dropping;
    private static final Vec3d FALL = new Vec3d(0,-.22,0);
    // Coordenada de destino no eixo que aponta para fora da parede, válida durante a transição.
    private double lipTarget = Double.NaN;

    private Direction exitWall;
    private boolean descend;
    private int guideTicks;
    public boolean seeking(){return descend;}
    public boolean seekFloor(MobEntity m){
        descend=false;exitWall=null;
        if(face==null||dropping>0||overLip||turn!=0 || !Double.isNaN(lipTarget))return false;
        if(roof==Roof.WALKING){
            for(int i=0;i<=32 && exitWall==null;i++)for(var d:Direction.Type.HORIZONTAL){
                var next=m.getPos().add(Vec3d.of(d.getVector()).multiply(i*.145));
                if(ceiling(m,next)&&center(m,next,d,.44)&&center(m,next,d,.04)){exitWall=d;break;}
            }
            if(exitWall==null)return false;
        }else if(roof!=Roof.NONE)return false;
        guideTicks=0;descend=true;return true;
    }
    public boolean descend(MobEntity m,PlayerEntity p,Steering input){
        if(!descend||face==null)return false;
        if(contactGrace>0)contactGrace--;
        if(roof!=Roof.NONE){
            if(++guideTicks>68){descend=false;return hold(m);}
            return onRoof(m,p,input);
        }
        if(floorBelow(m)){
            if(tilt<=1)descend=false;
            return returnToGround(m,p);
        }
        Vec3d down=new Vec3d(0,-CLIMB,0);
        if(!supported(m,m.getPos().add(down),face,.52)||!routeClear(m,p,down)){
            if(m.getWorld().getBlockCollisions(m,m.getBoundingBox().offset(down)).iterator().hasNext()){
                steer(m,down);return true;
            }
            descend=false;return hold(m);
        }
        steer(m,down);return true;
    }
    public void submerge(MobEntity mob) {
        if (face!=null) release(mob);
        firstTap=-1;
        releaseDelay=0;
    }

    public boolean update(MobEntity spider, PlayerEntity pilot, Steering input, long tick) {
        descend=false;exitWall=null;
        if (!ENABLED) return false;
        if (releaseDelay > 0) releaseDelay--;
        if (contactGrace > 0) contactGrace--;
        if (spider.isTouchingWater() || spider.isInLava() || !spider.isAlive() || !Float.isFinite(pilot.getYaw())
                || !Float.isFinite(pilot.getPitch())) {
            if (face != null) release(spider);
            return false;
        }

        Vec3d pos = spider.getPos();
        if (face == null) {
            if (Math.abs(input.forward()) < .01f || input.jumpHeld() || releaseDelay > 0) return false;
            Direction ahead = Direction.fromRotation(pilot.getYaw());
            if (spider.isOnGround() && input.forward() >= .1f
                    && center(spider, pos, ahead, .22) && center(spider, pos, ahead, 1.16)
                    && room(spider, pilot, WallPose.of(ahead, 0, STEPS))) {
                face = ahead;
            } else if (!startDescent(spider, pilot, input, ahead)) {
                return false;
            }
        }

        if (dropping>0) return drop(spider,pilot);
        // A primeira pressão não solta as patas. Segurar a tecla não produz outra borda.
        if (firstTap >= 0 && (tick < firstTap || tick - firstTap > DOUBLE_TAP_TICKS)) firstTap = -1;
        if (input.takePress() && tilt > 0) {
            if (firstTap < 0) firstTap = tick;
            else if (tick > firstTap) {
                firstTap = -1;
                WallPose current = WallPose.get(spider);
                Vec3d out = current == null ? Vec3d.of(face.getOpposite().getVector()) : current.up;
                if (roof!=Roof.NONE) {
                    // O volume de pé ainda cruza a laje. Primeiro abra espaço com as patas invertidas.
                    if (routeClear(spider,pilot,FALL) && canUnroll(spider,pilot)) {
                        dropping=1;
                        steer(spider,FALL);
                        spider.velocityDirty=true;
                        return true;
                    }
                    pilot.sendMessage(net.minecraft.text.Text.translatable("wildbonds.climb.blocked"),true);
                    return hold(spider);
                }
                Vec3d launch = new Vec3d(out.x, 0, out.z).normalize().multiply(.32).add(0, .31, 0);
                if (canStand(spider, pilot, launch)) {
                    release(spider);
                    steer(spider, launch);
                    spider.velocityDirty = true;
                    return true;
                }
            }
        }
        if (roof!=Roof.NONE) return onRoof(spider,pilot,input);
        // A travessia da borda ainda usa o sentido original de entrada.
        double climb = headFirst ? -input.forward() : input.forward();
        if (!Double.isNaN(lipTarget)) return descendLip(spider, pilot, climb > .01);
        if (overLip) return crossLip(spider, pilot, climb < -.01);
        if (landing && floorBelow(spider)) return returnToGround(spider, pilot);
        landing = false;
        if (!supported(spider, pos, face, .001) && !supported(spider, pos, face, .52)) {
            release(spider);
            return false;
        }
        if (turn != 0) return turnCorner(spider, pilot);
        WallPose surface = pose(STEPS, 0);
        Vec3d aim = tangentAim(pilot, surface);
        Vec3d motion = surfaceMotion(aim, surface, input);
        if ((tilt == STEPS ? motion.y : climb) < -.01 && floorBelow(spider)) {
            landing = true;
            return returnToGround(spider, pilot);
        }
        if (tilt < STEPS) {
            if (!rotate(spider, pilot, tilt + 1, 0)) {
                landing = true;
                return returnToGround(spider, pilot);
            }
            // Encosta pela física do jogo, sem reposicionar à força.
            steer(spider, Vec3d.of(face.getVector()).multiply(REACH));
            return true;
        }

        followAim(spider, surface, aim);
        double vertical = motion.y * CLIMB;
        double lateral = motion.dotProduct(Vec3d.of(face.rotateYCounterclockwise().getVector())) * .165;
        Direction side = lateral > 0 ? face.rotateYCounterclockwise() : face.rotateYClockwise();
        Vec3d across = Vec3d.of(side.getVector()).multiply(Math.abs(lateral));
        if (Math.abs(lateral) > .015 && center(spider, pos, side, .015)) {
            turn = lateral > 0 ? -1 : 1;
            return turnCorner(spider, pilot);
        }

        // Na quina externa, o último par de patas ainda precisa alcançar o bloco de apoio.
        if (Math.abs(lateral) > .015 && !supported(spider, pos.add(across), face, .015)) {
            Direction next = side.getOpposite();
            double remaining = distanceToEdge(spider, side);
            if ((remaining < .001 || remaining > .98) && supported(spider, pos, next, .015)) {
                turn = lateral > 0 ? 1 : -1;
                return turnCorner(spider, pilot);
            }
            if (remaining > .001 && remaining <= Math.abs(lateral) + REACH)
                across = Vec3d.of(side.getVector()).multiply(remaining);
            else across = Vec3d.ZERO;
        }
        if (vertical > 0) {
            // Detecte a face inferior antes que a caixa vertical do piloto encoste no teto.
            double y = Math.floor(pos.y+WallPose.ceilingHeight(spider)+vertical+.001) - WallPose.ceilingHeight(spider);
            double riseToRoof=y-pos.y;
            if (riseToRoof>=-.24 && riseToRoof<=vertical+.002 && ceiling(spider,pos.add(0,riseToRoof,0))
                    && routeClear(spider,pilot,new Vec3d(0,riseToRoof,0))) {
                roof=Roof.ENTERING;
                steer(spider,new Vec3d(0,riseToRoof,0));
                return true;
            }
            double top = Math.floor(pos.y + .00001) + 1;
            if (top - pos.y <= vertical + .001 && !supported(spider, pos, face, top - pos.y + .05)) {
                // Verifica o espaço no alto, sem incluir a própria parede na caixa da travessia.
                double rise = Math.max(0, top - pos.y);
                if (!center(spider, pos, face, rise - .04) || !canCross(spider, pilot, rise))
                    return hold(spider);
                vertical = rise;
                across = Vec3d.ZERO;
                overLip = true;
            }
        }
        motion = across.add(0, vertical, 0);
        if (vertical < 0) {
            // Perto da borda só as patas inferiores podem estar sobre a parede.
            Vec3d next = pos.add(motion);
            if (!supported(spider, next, face, .001) && !supported(spider, next, face, .48)
                    && !floorBelow(spider)) motion = Vec3d.ZERO;
        }
        // A física de travel aplica a colisão real antes de integrar o próximo tick.
        steer(spider, motion);
        return true;
    }

    private static Vec3d tangentAim(PlayerEntity pilot, WallPose surface) {
        Vec3d look = Vec3d.fromPolar(pilot.getPitch(), pilot.getYaw());
        Vec3d tangent = look.subtract(surface.up.multiply(look.dotProduct(surface.up)));
        // Ao mirar diretamente contra o bloco, a projeção não tem direção estável.
        return tangent.lengthSquared() < .0064 ? surface.forward : tangent.normalize();
    }

    private static Vec3d surfaceMotion(Vec3d aim, WallPose surface, Steering input) {
        Vec3d left = surface.up.crossProduct(aim);
        return aim.multiply(input.forward()).add(left.multiply(input.side()));
    }

    private void followAim(MobEntity spider, WallPose surface, Vec3d aim) {
        float angle = (float)Math.toDegrees(Math.atan2(aim.dotProduct(surface.left), aim.dotProduct(surface.forward)));
        float current = surfaceTurn * 90f / STEPS;
        float change = MathHelper.clamp(MathHelper.wrapDegrees(angle - current), -30f, 30f);
        surfaceTurn = signedTurn(Math.round((current + change) * STEPS / 90f));
        WallPose.publish(spider, surface.turned(surfaceTurn));
    }

    private static int signedTurn(int steps) {
        return Math.floorMod(steps + WallPose.INVERTED, 4 * STEPS) - WallPose.INVERTED;
    }

    private static boolean ceiling(MobEntity spider, Vec3d pos) {
        var world=spider.getWorld();
        BlockPos block=BlockPos.ofFloored(pos.x,pos.y+WallPose.ceilingHeight(spider)+.012,pos.z);
        if (Math.abs(block.getY()-pos.y-WallPose.ceilingHeight(spider))>.025 || !world.isChunkLoaded(block)
                || !world.getWorldBorder().contains(block)) return false;
        var state=world.getBlockState(block);
        return state.getFluidState().isEmpty() && Block.isShapeFullCube(state.getCollisionShape(world,block));
    }

    private static boolean routeClear(MobEntity m,PlayerEntity p,Vec3d movement) {
        var pose=WallPose.get(m);
        Box envelope=pose==null ? m.getBoundingBox().union(RidingSpace.riderBox(m,p,GroundSeat.forType(m.getType())))
            : pose.envelope(m,p);
        return clear(m,envelope.stretch(movement).contract(.00001));
    }

    private boolean onRoof(MobEntity m,PlayerEntity p,Steering input) {
        Vec3d at=m.getPos();
        if (!ceiling(m,at)) {
            if (roof!=Roof.WALKING && tilt>=STEPS && center(m,at,face,.44) && rotate(m,p,STEPS,0)) {
                roof=Roof.NONE;
                roofTurn=0;
                return hold(m);
            }
            release(m);
            return false;
        }
        if (roof==Roof.ENTERING) {
            if (tilt==WallPose.INVERTED || rotate(m,p,tilt+1,0)) {
                if (tilt==WallPose.INVERTED) roof=Roof.WALKING;
            } else if (tilt>STEPS && center(m,at,face,.44)) roof=Roof.LEAVING;
            else if (tilt==STEPS && center(m,at,face,.44)) roof=Roof.NONE;
            else { release(m); return false; }
            return hold(m);
        }
        if (roof==Roof.LEAVING) {
            if (!center(m,at,face,.44) || !center(m,at,face,.04)) {
                roof=Roof.ENTERING;
                roofTurn=0;
                if (tilt==WallPose.INVERTED) roof=Roof.WALKING;
                return hold(m);
            }
            if (roofTurn!=0) {
                roofTurn-=Integer.signum(roofTurn);
                rotate(m,p,WallPose.INVERTED,roofTurn);
            } else if (tilt<=STEPS || rotate(m,p,tilt-1,0)) {
                if (tilt<=STEPS) roof=Roof.NONE;
            } else roof=Roof.ENTERING;
            return hold(m);
        }

        var pose=pose(WallPose.INVERTED,0);
        Vec3d aim = tangentAim(p, pose);
        boolean guide=descend&&exitWall!=null;
        Vec3d move = (guide?Vec3d.of(exitWall.getVector()):surfaceMotion(aim, pose, input)).multiply(.145);
        followAim(m, pose, aim);
        move=new Vec3d(move.x,0,move.z);
        if (move.lengthSquared()<.00001) return hold(m);
        Direction wall=Direction.getFacing(move.x,0,move.z);
        if (contactGrace==0 && center(m,at,wall,.44) && center(m,at,wall,.04)) {
            boolean lead=guide||input.forward()>=0;
            Direction heading=lead ? wall.getOpposite() : wall;
            int offset=Math.round(MathHelper.wrapDegrees(pose.yaw-heading.asRotation())*STEPS/90f);
            WallPose down=WallPose.of(heading,0,lead ? -STEPS : STEPS);
            if (room(m,p,down)) {
                face=wall;
                headFirst=lead;
                roofTurn=offset;
                roof=Roof.LEAVING;
                return hold(m);
            }
        }
        // O centro deve continuar sob um bloco válido. Slide lateral na borda de uma abertura.
        if (!ceiling(m,at.add(move)) || !routeClear(m,p,move)) {
            Vec3d x=new Vec3d(move.x,0,0), z=new Vec3d(0,0,move.z);
            if (Math.abs(x.x)>.001 && ceiling(m,at.add(x)) && routeClear(m,p,x)) move=x;
            else if (Math.abs(z.z)>.001 && ceiling(m,at.add(z)) && routeClear(m,p,z)) move=z;
            else {
                // O passo inteiro pode colidir antes de entrar no alcance das patas.
                Vec3d shortStep=move.normalize().multiply(Math.min(move.length(),REACH*.8));
                if (!ceiling(m,at.add(shortStep)) || !routeClear(m,p,shortStep)) return hold(m);
                move=shortStep;
            }
        }
        steer(m,move);
        return true;
    }

    /** O fio só cede o controle se a aranha e o piloto couberem na nova superfície. */
    public boolean launch(MobEntity m,PlayerEntity p) {
        if (face!=null && !canStand(m,p,Vec3d.ZERO)) {
            if (roof!=Roof.NONE && canUnroll(m,p)) { dropping=1; steer(m,FALL); }
            return false;
        }
        release(m);
        return true;
    }

    public boolean intercept(MobEntity m,PlayerEntity p,boolean flying) {
        if (!ENABLED || face!=null || m.isOnGround() || m.isTouchingWater() || m.isInLava()) return false;
        if (flying && catchRoof(m,p)) return true;
        if (!flying && (releaseDelay>0 || m.getVelocity().y>-.35)) return false;
        for (Direction d:Direction.Type.HORIZONTAL) if (catchWall(m,p,d)) return true;
        return false;
    }

    boolean catchRoof(MobEntity m,PlayerEntity p) {
        if (!ENABLED || !ceiling(m,m.getPos())) return false;
        Direction heading=Direction.fromRotation(p.getYaw());
        for (int step=1;step<=WallPose.INVERTED;step++) if (!room(m,p,WallPose.of(heading,0,step))) return false;
        release(m);
        face=heading;
        tilt=1;
        roof=Roof.ENTERING;
        contactGrace=16;
        WallPose.publish(m,WallPose.of(heading,0,1));
        return hold(m);
    }

    private static boolean touching(MobEntity m,Direction face) {
        return center(m,m.getPos(),face,.04) && center(m,m.getPos(),face,.52);
    }

    boolean catchWall(MobEntity m,PlayerEntity p,Direction side) {
        if (!ENABLED || !touching(m,side)) return false;
        for (int step=1;step<=STEPS;step++) if (!room(m,p,WallPose.of(side,0,step))) return false;
        release(m);
        face=side;
        tilt=1;
        WallPose.publish(m,WallPose.of(side,0,1));
        return hold(m);
    }

    private boolean startDescent(MobEntity spider, PlayerEntity pilot, Steering input, Direction ahead) {
        Vec3d pos = spider.getPos();
        if (input.jumpHeld() || spider.getVelocity().y > .001 || Math.abs(pos.y - Math.rint(pos.y)) > .0001)
            return false;
        boolean forward = input.forward() > 0;
        Direction out = forward ? ahead : ahead.getOpposite();
        Vec3d axis = Vec3d.of(out.getVector());
        double along = pos.dotProduct(axis);
        double radius = spider.getWidth() * .5;
        // Começa com o centro a até 0,2 bloco da borda e ainda com apoio no topo.
        double target = Math.floor(along + .20) + radius + .002;
        double distance = target - along;
        if (distance < 0 || (!spider.isOnGround() && !floorBelow(spider)))
            return false;

        Direction wall = out.getOpposite();
        Vec3d travel = axis.multiply(distance);
        Vec3d atWall = pos.add(travel);
        // Só entram paredes de pelo menos dois blocos. Um degrau continua com a física normal.
        if (!center(spider, atWall, wall, -.08) || !center(spider, atWall, wall, -1.08)) return false;
        Box outside = spider.getBoundingBox().offset(travel).stretch(0, -1.01, 0).contract(.00001);
        if (!clear(spider, outside)) return false;

        WallPose flat = WallPose.of(ahead, 0, 0);
        WallPose steep = WallPose.of(ahead, 0, forward ? -STEPS : STEPS);
        // A caixa acima do piso e a de fora da borda formam um L. A união incluiria o piso.
        Box path = flat.envelope(spider, pilot).stretch(travel);
        Box drop = steep.envelope(spider, pilot).offset(travel).stretch(0, -.1, 0);
        if (!clear(spider, path.contract(.00001)) || !clear(spider, drop.contract(.00001))) return false;

        face = wall;
        headFirst = forward;
        lipTarget = target;
        return true;
    }

    private boolean descendLip(MobEntity spider, PlayerEntity pilot, boolean reverse) {
        Vec3d out = Vec3d.of(face.getOpposite().getVector());
        double remaining = lipTarget - spider.getPos().dotProduct(out);
        Vec3d atWall = spider.getPos().add(out.multiply(remaining));
        if (remaining < -REACH || remaining > 1.1 * spider.getScale() || !center(spider, atWall, face, -.08)) {
            release(spider);
            return false;
        }

        if (!reverse) {
            // Primeiro liberar toda a largura da aranha, só depois começar o movimento em Y.
            boolean down = remaining <= .0001 && tilt == STEPS;
            Vec3d delta = down ? new Vec3d(0, -.08, 0)
                : out.multiply(Math.clamp(remaining, 0, LIP_STEP * spider.getScale()));
            int step = Math.min(STEPS, tilt + 1);
            WallPose next = pose(step, 0);
            Box path = next.envelope(spider, pilot).stretch(delta).contract(.00001);
            if (clear(spider, path) && RidingSpace.clip(spider, pilot, GroundSeat.forType(spider.getType()), delta)
                    .squaredDistanceTo(delta) < 1e-10) {
                tilt = step;
                WallPose.publish(spider, next);
                if (down) lipTarget = Double.NaN;
                steer(spider, delta);
                return true;
            }
        }

        // Se o piloto inverter a marcha ou algo fechar a passagem, volte ao topo.
        lipTarget = Double.NaN;
        if (tilt == 0) {
            release(spider);
            return hold(spider);
        }
        overLip = true;
        return crossLip(spider, pilot, false);
    }

    private static boolean floorBelow(MobEntity spider) {
        Box feet = spider.getBoundingBox().contract(.01, 0, .01).offset(0, -.025, 0);
        return !spider.getWorld().isSpaceEmpty(spider, feet);
    }

    private static boolean center(MobEntity spider, Vec3d pos, Direction toward, double height) {
        return contact(spider, pos, toward, height, 1);
    }

    private static boolean supported(MobEntity spider, Vec3d pos, Direction toward, double height) {
        return contact(spider, pos, toward, height, 3);
    }

    private static boolean contact(MobEntity spider, Vec3d pos, Direction toward, double height, int probes) {
        World world = spider.getWorld();
        double radius = spider.getWidth() * .5;
        double x = pos.x + toward.getOffsetX() * (radius + REACH);
        double z = pos.z + toward.getOffsetZ() * (radius + REACH);
        double y = pos.y + height;
        BlockPos.Mutable block = new BlockPos.Mutable();
        for (int i = 0; i < probes; i++) {
            double offset = i == 0 ? 0 : (i == 1 ? 1 : -1) * (radius + .015);
            block.set(x + toward.getOffsetZ() * offset, y, z - toward.getOffsetX() * offset);
            if (!world.isChunkLoaded(block) || !world.getWorldBorder().contains(block)) continue;
            var state = world.getBlockState(block);
            if (state.getFluidState().isEmpty() && Block.isShapeFullCube(state.getCollisionShape(world, block)))
                return true;
        }
        return false;
    }

    private static double distanceToEdge(MobEntity spider, Direction side) {
        double coord = spider.getX() * side.getOffsetX() + spider.getZ() * side.getOffsetZ();
        double trailing = coord - spider.getWidth() * .5;
        return Math.ceil(trailing - .00001) - trailing;
    }

    private boolean turnCorner(MobEntity spider, PlayerEntity pilot) {
        int sign = Integer.signum(turn);
        Direction next = sign > 0 ? face.rotateYClockwise() : face.rotateYCounterclockwise();
        if (!supported(spider, spider.getPos(), next, .015)
            || !rotate(spider, pilot, STEPS, turn)) {
            turn = 0;
            rotate(spider, pilot, STEPS, 0);
            return hold(spider);
        }
        if (Math.abs(turn) == STEPS) {
            face = next;
            turn = 0;
        } else turn += sign;
        return hold(spider);
    }

    private boolean canCross(MobEntity spider, PlayerEntity pilot, double rise) {
        Vec3d path = Vec3d.of(face.getVector()).multiply(LIP_STEP * STEPS * spider.getScale());
        Box above = WallPose.of(face, 0, 0).envelope(spider, pilot)
            .offset(0, rise, 0).stretch(path).contract(.00001);
        return canStand(spider, pilot, new Vec3d(0, rise, 0)) && clear(spider, above);
    }

    private boolean crossLip(MobEntity spider, PlayerEntity pilot, boolean reverse) {
        Vec3d pos = spider.getPos();
        if (!supported(spider, pos, face, -.08) && !floorBelow(spider)) {
            release(spider);
            return false;
        }
        if (supported(spider, pos, face, .001)) {
            overLip = false;
            return hold(spider);
        }
        Vec3d forward = Vec3d.of(face.getVector()).multiply(LIP_STEP * spider.getScale());
        if ((reverse && tilt == STEPS) || !canStand(spider, pilot, forward)
                || !rotate(spider, pilot, tilt - 1, 0)) {
            // Se o caminho mudou durante a manobra, mantenha o último apoio válido.
            if (floorBelow(spider)) {
                overLip = false;
                landing = true;
                return returnToGround(spider, pilot);
            }
            if (reverse) {
                overLip = false;
                steer(spider, new Vec3d(0, -.08, 0));
                return true;
            }
            return hold(spider);
        }
        steer(spider, forward);
        if (tilt == 0) release(spider);
        return true;
    }

    private boolean returnToGround(MobEntity spider, PlayerEntity pilot) {
        if (tilt > 0 && !rotate(spider, pilot, tilt - 1, 0)) {
            landing = false;
            return hold(spider);
        }
        if (tilt == 0) release(spider);
        return hold(spider);
    }

    private WallPose pose(int step, int corner) {
        return headFirst ? WallPose.of(face.getOpposite(), corner, -step) : WallPose.of(face, corner, step);
    }

    private boolean rotate(MobEntity spider, PlayerEntity pilot, int nextTilt, int nextTurn) {
        WallPose pose = pose(nextTilt, nextTurn);
        if (!room(spider, pilot, pose)) return false;
        tilt = nextTilt;
        // Durante a transição, realinha gradualmente com a face de entrada ou saída.
        surfaceTurn -= Math.clamp(surfaceTurn, -2, 2);
        WallPose.publish(spider, pose.turned(surfaceTurn));
        return true;
    }

    private static boolean room(MobEntity spider, PlayerEntity pilot, WallPose pose) {
        Box envelope = pose.envelope(spider, pilot).contract(.00001);
        return clear(spider, envelope);
    }

    private static boolean clear(MobEntity spider, Box envelope) {
        return RidingSpace.loaded(spider.getWorld(), envelope)
            && spider.getWorld().isSpaceEmpty(spider, envelope)
            && !spider.getWorld().containsFluid(envelope);
    }

    private boolean canUnroll(MobEntity m,PlayerEntity p) {
        for (int i=1;i<=4;i++) {
            Vec3d offset=FALL.multiply(i);
            if (!routeClear(m,p,offset)) break;
            boolean fits=true;
            for (int step=tilt;step>=0;step--) {
                if (!clear(m,pose(step,0).envelope(m,p).offset(offset).contract(.00001))) {
                    fits=false;
                    break;
                }
            }
            if (fits) return true;
        }
        return false;
    }

    private boolean drop(MobEntity m,PlayerEntity p) {
        dropping++;
        int next=Math.max(0,tilt-2);
        if (room(m,p,pose(next,0))) {
            if (next==0) {
                release(m);
                steer(m,FALL);
                m.velocityDirty=true;
                return true;
            }
            rotate(m,p,next,0);
        }
        // Revalide a trajetória se um bloco mudou depois do segundo toque.
        if (dropping>12 || !routeClear(m,p,FALL)) {
            if (canStand(m,p,Vec3d.ZERO)) {
                release(m);
                return false;
            }
            if (dropping>12) {
                dropping=0;
                return hold(m);
            }
            return hold(m);
        }
        steer(m,FALL);
        return true;
    }

    private boolean canStand(MobEntity spider, PlayerEntity pilot, Vec3d delta) {
        Box sweep = WallPose.of(face, 0, 0).envelope(spider, pilot).stretch(delta).contract(.00001);
        return clear(spider, sweep);
    }

    private static boolean hold(MobEntity spider) {
        steer(spider, Vec3d.ZERO);
        return true;
    }

    private static void steer(MobEntity spider, Vec3d motion) {
        WallPose pose = WallPose.get(spider);
        if (pose != null) {
            spider.setYaw(pose.yaw);
            spider.setHeadYaw(pose.yaw);
            spider.setBodyYaw(pose.yaw);
        }
        spider.setJumping(false);
        spider.setForwardSpeed(0);
        spider.setSidewaysSpeed(0);
        spider.setUpwardSpeed(0);
        spider.setVelocity(motion);
        spider.fallDistance = 0;
    }

    // Desenrola a aranha antes de transferir o peso ao fio.
    boolean unwind(MobEntity m,PlayerEntity p) {
        if (face==null) return false;
        if (tilt>2 && rotate(m,p,tilt-2,0)) return hold(m);
        release(m);
        return false;
    }

    private void release(MobEntity spider) {
        descend=false;exitWall=null;
        WallPose.clear(spider);
        face = null;
        firstTap = -1;
        tilt = turn = surfaceTurn = 0;
        roof=Roof.NONE;
        roofTurn=contactGrace=dropping=0;
        overLip = landing = headFirst = false;
        lipTarget = Double.NaN;
        releaseDelay = 6;
    }
}
