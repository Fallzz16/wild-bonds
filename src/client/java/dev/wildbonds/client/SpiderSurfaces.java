package dev.wildbonds.client;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.*;

/** Faces reais das formas de colisão perto das patas. Oito buscas compartilham a mesma vizinhança. */
final class SpiderSurfaces {
    private static final double EPS=1e-5;
    private static final Direction[] DIRECTIONS=Direction.values();
    private record Solid(Box box,BlockPos block,BlockState state) {}
    private final List<Solid> solids=new ArrayList<>();

    record Anchor(Vec3d tip,Vec3d normal,Box face,BlockPos block,BlockState state) {
        boolean intact(MobEntity m) {
            var w=m.getWorld();
            if (!w.isChunkLoaded(block) || w.getBlockState(block)!=state) return false;
            // Um bloco colocado sobre a face pode esconder um apoio que ainda existe.
            var outside=tip.add(normal.multiply(.003));
            var pos=BlockPos.ofFloored(outside);
            if (pos.equals(block)) return true;
            if (!w.isChunkLoaded(pos)) return false;
            var neighbor=w.getBlockState(pos);
            if (neighbor.isAir()) return true;
            var shape=neighbor.getCollisionShape(w,pos,ShapeContext.of(m));
            for (var b:shape.getBoundingBoxes()) if (b.offset(pos).contains(outside)) return false;
            return true;
        }

        // Só deslize entre duas posições se houver uma face sob a ponta. Em uma
        // dobra percorra primeiro uma face até a aresta e depois a outra.
        Vec3d slide(Anchor next,double t) {
            Vec3d p=tip.lerp(next.tip,t);
            if (inside(face,p) || inside(next.face,p)) return p;
            double x0=Math.max(face.minX,next.face.minX), x1=Math.min(face.maxX,next.face.maxX);
            double y0=Math.max(face.minY,next.face.minY), y1=Math.min(face.maxY,next.face.maxY);
            double z0=Math.max(face.minZ,next.face.minZ), z1=Math.min(face.maxZ,next.face.maxZ);
            if (x0<=x1 && y0<=y1 && z0<=z1) {
                Vec3d edge=new Vec3d(Math.clamp(p.x,x0,x1),Math.clamp(p.y,y0,y1),Math.clamp(p.z,z0,z1));
                double a=tip.distanceTo(edge), b=edge.distanceTo(next.tip);
                double travel=(a+b)*t;
                return travel<a ? tip.lerp(edge,travel/a) : edge.lerp(next.tip,(travel-a)/Math.max(EPS,b));
            }
            // Um vão entre blocos não é uma ponte. Nunca interpole no ar.
            Vec3d a=nearest(face,p), b=nearest(next.face,p);
            return p.squaredDistanceTo(a)<p.squaredDistanceTo(b) ? a : b;
        }
    }

    private static boolean inside(Box box,Vec3d p) {
        return p.x>=box.minX-EPS && p.x<=box.maxX+EPS && p.y>=box.minY-EPS && p.y<=box.maxY+EPS
            && p.z>=box.minZ-EPS && p.z<=box.maxZ+EPS;
    }

    private static Vec3d nearest(Box box,Vec3d p) {
        return new Vec3d(Math.clamp(p.x,box.minX,box.maxX),Math.clamp(p.y,box.minY,box.maxY),
            Math.clamp(p.z,box.minZ,box.maxZ));
    }

    void read(MobEntity spider,Vec3d center,double scale) {
        solids.clear();
        var world=spider.getWorld();
        var context=ShapeContext.of(spider);
        double range=1.58*scale;
        var area=Box.of(center,2*range,2*range,2*range);
        var low=BlockPos.ofFloored(area.minX,area.minY-.5,area.minZ);
        var high=BlockPos.ofFloored(area.maxX,area.maxY,area.maxZ);
        for (var pos:BlockPos.iterate(low,high)) {
            if (world.isOutOfHeightLimit(pos) || !world.isChunkLoaded(pos)) continue;
            var state=world.getBlockState(pos);
            if (state.isAir()) continue;
            var shape=state.getCollisionShape(world,pos,context);
            if (shape.isEmpty()) continue;
            BlockPos block=pos.toImmutable();
            shape.forEachBox((x,y,z,X,Y,Z)->{
                var b=new Box(x,y,z,X,Y,Z).offset(block);
                if (area.intersects(b)) solids.add(new Solid(b,block,state));
            });
        }
    }

    private static Box face(Box b,Direction d) {
        return switch(d) {
            case UP -> b.withMinY(b.maxY);
            case DOWN -> b.withMaxY(b.minY);
            case EAST -> b.withMinX(b.maxX);
            case WEST -> b.withMaxX(b.minX);
            case SOUTH -> b.withMinZ(b.maxZ);
            case NORTH -> b.withMaxZ(b.minZ);
        };
    }

    private static double outside(Box b,Direction d,Vec3d p) {
        return switch(d) {
            case UP -> p.y-b.maxY;
            case DOWN -> b.minY-p.y;
            case EAST -> p.x-b.maxX;
            case WEST -> b.minX-p.x;
            case SOUTH -> p.z-b.maxZ;
            case NORTH -> b.minZ-p.z;
        };
    }

    // Uma pata numa beirada pode recuar sobre o mesmo bloco, sem esperar outro tick.
    Anchor support(Vec3d hip,Vec3d aim,Vec3d up,double scale,double reach) {
        double best=Double.POSITIVE_INFINITY,limit=reach*reach;
        Anchor found=null;
        for (var solid:solids) {
            Box box=solid.box;
            if (box.squaredMagnitude(hip)>limit || box.squaredMagnitude(aim)>best) continue;
            for (Direction d:DIRECTIONS) {
                double height=outside(box,d,hip);
                if (height<EPS || height>reach) continue;
                var normal=Vec3d.of(d.getVector());
                double alignment=normal.dotProduct(up);
                if (alignment<-.01) continue;
                var patch=face(box,d);
                var near=nearest(patch,hip);
                if (hip.squaredDistanceTo(near)>limit) continue;
                // Uma pequena margem para dentro da face evita acertar uma quina ambígua.
                var point=nearest(patch,aim).lerp(patch.getCenter(),.025);
                // A projeção mais próxima é sempre alcançável. Encurte só o avanço adicional.
                if (hip.squaredDistanceTo(point)>limit) {
                    Vec3d travel=point.subtract(near);
                    double a=travel.lengthSquared();
                    if (a<EPS) point=near;
                    else {
                        double b=travel.dotProduct(near.subtract(hip));
                        double t=(Math.sqrt(b*b+a*(limit-hip.squaredDistanceTo(near)))-b)/a;
                        point=near.lerp(point,Math.clamp(t,0,1));
                    }
                }
                double score=point.squaredDistanceTo(aim)+.035*scale*scale*(1-alignment);
                if (score>=best || obstructed(hip,point,solid)) continue;
                best=score;
                found=new Anchor(point,normal,patch,solid.block,solid.state);
            }
        }
        return found;
    }

    private boolean obstructed(Vec3d hip,Vec3d point,Solid support) {
        Vec3d end=point.lerp(hip,.002);
        for (var other:solids) {
            if (other==support) continue;
            Box b=other.box;
            if (b.contains(end) || b.intersects(hip,end) && b.raycast(hip,end).isPresent()) return true;
        }
        return false;
    }

    // A IA original informa se está escalando. Aqui só se escolhe o lado para o desenho do corpo.
    record Wall(Direction into,double distance) {}
    Wall wall(MobEntity spider,Direction previous) {
        Vec3d center=spider.getPos().add(0,spider.getHeight()*.52,0);
        double radius=spider.getWidth()*.5;
        Vec3d look=Vec3d.fromPolar(0,spider.bodyYaw);
        Wall best=null;
        double cost=Double.POSITIVE_INFINITY;
        for (var solid:solids) {
            var b=solid.box;
            for (Direction d:DIRECTIONS) {
                if (d.getAxis()==Direction.Axis.Y) continue;
                double gap=outside(b,d,center);
                if (gap<radius-.14 || gap>radius+.20) continue;
                Vec3d near=nearest(b,center);
                double lateral=near.squaredDistanceTo(center)-gap*gap;
                if (lateral>radius*radius*.8) continue;
                var into=d.getOpposite();
                double score=Math.abs(gap-radius)+lateral-.06*look.dotProduct(Vec3d.of(into.getVector()))
                    -(into==previous?.16:0);
                if (score<cost) {
                    best=new Wall(into,gap);
                    cost=score;
                }
            }
        }
        return best;
    }
}
