package dev.wildbonds.persistence;

import java.util.*;
import dev.wildbonds.mount.GroundSeat;
import dev.wildbonds.mount.RidingSpace;
import net.minecraft.block.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;

/** Mesma seleção de blocos no contorno e no servidor. A prévia nunca dispara eventos de quebra. */
public record HarvestPlan(BlockPos center, BlockState initial, Vec3d point, Direction side, List<Cell> cells, Cut tunnel) {
    // Cada coluna parte da face visada e avança para dentro dela, até o primeiro obstáculo.
    public record Cell(BlockPos pos,BlockState state,int column) {
        Cell(BlockPos pos,BlockState state) { this(pos,state,-1); }
    }

    public record Cut(int width,int height,int depth) {}
    private static final Cut SINGLE=new Cut(1,1,1);
    private static final Cut[] CUTS={SINGLE,new Cut(3,3,1),new Cut(3,3,2),
        new Cut(3,3,3),new Cut(4,4,4),new Cut(4,4,6)};

    // O alcance adicional compensa a elevação dos olhos nas criaturas maiores.
    static double reach(MobEntity m) { return 7+BondGrowth.extraReach(m); }

    static boolean ore(BlockState b) {
        return b.isIn(BlockTags.COAL_ORES) || b.isIn(BlockTags.COPPER_ORES) || b.isIn(BlockTags.DIAMOND_ORES)
            || b.isIn(BlockTags.EMERALD_ORES) || b.isIn(BlockTags.GOLD_ORES) || b.isIn(BlockTags.IRON_ORES)
            || b.isIn(BlockTags.LAPIS_ORES) || b.isIn(BlockTags.REDSTONE_ORES)
            || b.isOf(Blocks.NETHER_QUARTZ_ORE) || b.isOf(Blocks.ANCIENT_DEBRIS);
    }
    private static boolean stone(BlockState b) {
        return b.isIn(BlockTags.BASE_STONE_OVERWORLD) || b.isOf(Blocks.COBBLESTONE)
            || b.isOf(Blocks.COBBLED_DEEPSLATE) || b.isOf(Blocks.CALCITE) || b.isOf(Blocks.BLACKSTONE)
            || b.isOf(Blocks.BASALT) || b.isOf(Blocks.END_STONE) || b.isOf(Blocks.SMOOTH_STONE);
    }

    private static boolean loaded(World w,BlockPos a) {
        return !w.isOutOfHeightLimit(a) && w.isChunkLoaded(a) && w.getWorldBorder().contains(a);
    }

    private static boolean breaks(Cell c) {
        var b=c.state();
        return !b.isOf(Blocks.GRASS_BLOCK) && !b.isOf(Blocks.DIRT) && !b.isOf(Blocks.SWEET_BERRY_BUSH);
    }
    public boolean breaksBlocks() { return cells.stream().anyMatch(HarvestPlan::breaks); }
    BlockPos crackPos() {
        for(var c:cells) if(breaks(c)) return c.pos();
        return center;
    }

    public boolean targeted() { return side!=null; }

    private static BlockHitResult aim(PlayerEntity p,MobEntity m,boolean animalView) {
        var w=m.getWorld();
        Vec3d eye=animalView ? m.getEyePos() : p.getEyePos();
        if (!loaded(w,BlockPos.ofFloored(eye)) || !p.canModifyBlocks()) return null;
        return w.raycast(new RaycastContext(eye,eye.add(p.getRotationVec(1).multiply(reach(m))),
            RaycastContext.ShapeType.OUTLINE,RaycastContext.FluidHandling.NONE,p));
    }

    // A mira pode deslizar na mesma face sem mudar a área definida na primeira batida.
    public boolean stillAimed(PlayerEntity p,MobEntity m,boolean animalView) {
        var w=m.getWorld();
        if (!loaded(w,center) || w.getBlockState(center)!=initial) return false;
        var hit=aim(p,m,animalView);
        if(!targeted()) return hit!=null && hit.getType()==HitResult.Type.MISS && m.getBlockPos().equals(center);
        return hit!=null && hit.getType()==HitResult.Type.BLOCK && hit.getSide()==side
            && hit.getBlockPos().equals(center);
    }

    public static HarvestPlan select(PlayerEntity p,MobEntity m,boolean second,boolean animalView) {
        var w=m.getWorld();
        var hit=aim(p,m,animalView);
        if (hit==null) return null;
        boolean targeted=hit.getType()==HitResult.Type.BLOCK;
        String kind=net.minecraft.registry.Registries.ENTITY_TYPE.getId(m.getType()).getPath();
        boolean field=switch(kind) {
            case "cow","mooshroom","panda","pig" -> true;
            default -> false;
        };
        boolean golem=kind.equals("iron_golem");
        if ((!targeted && !field) || (second && !golem && !kind.equals("ravager") && !kind.equals("pig"))) return null;
        var center=targeted ? hit.getBlockPos() : m.getBlockPos();
        if (!loaded(w,center)) return null;
        var first=w.getBlockState(center);
        var cells=new ArrayList<Cell>();
        Cut cut=CUTS[BondGrowth.stage(m)];
        Vec3d relative=(targeted ? hit.getPos() : m.getPos()).subtract(Vec3d.ofCenter(center));
        Cut tunnel=null;
        if (field) {
            field(w,kind,center,second,cells,Math.min(3,cut.width),relative);
        } else if (kind.equals("ravager") && first.isIn(BlockTags.LOGS)) {
            if (second) tree(w,center,first,cells);
            else cells.add(new Cell(center,first));
        } else {
            if ((second && !golem) || !mineable(kind,first)) return null;
            if (golem && !second) cut=SINGLE;
            if (first.hasBlockEntity() || first.getHardness(w,center)<0) return null;
            var seat=GroundSeat.forType(m.getType());
            int floor=center.getY()+start(cut.height,hit.getSide().getAxis()==Direction.Axis.Y ? relative.z : relative.y);
            if (cut!=SINGLE && seat!=null && hit.getSide().getAxis().isHorizontal()) {
                var space=m.getBoundingBox().union(RidingSpace.riderBox(m,p,seat));
                int feet=m.getBlockY();
                var passage=passage(cut,space.getLengthX(),space.maxY-feet);
                // Preserva a seleção livre para uma parede visada acima da cabeça ou abaixo dos pés.
                if (center.getY()>=feet && center.getY()<feet+passage.height) {
                    floor=feet;
                    cut=passage;
                }
            }
            // Consome camadas inteiras para que a montaria ainda passe.
            int budget=12+5*BondGrowth.stage(m);
            cut=new Cut(cut.width,cut.height,Math.max(1,Math.min(cut.depth,budget/(cut.width*cut.height))));
            if (cut.depth>1 || cut.width>3 || cut.height>3) tunnel=cut;
            excavate(w,kind,center,hit.getSide().getOpposite(),cut,relative,floor,cells);
        }
        if (cells.isEmpty()) return null;
        Vec3d point=targeted ? hit.getPos() : Vec3d.ofCenter(cells.getFirst().pos());
        return new HarvestPlan(center,first,point,targeted ? hit.getSide() : null,List.copyOf(cells),tunnel);
    }

    // Com largura par, a metade do bloco em que a mira encosta ganha a fileira extra.
    private static int start(int size,double offset) {
        return -(size/2)+(size%2==0 && offset>=0 ? 1 : 0);
    }

    static Cut passage(Cut base,double width,double height) {
        // Não deixe escalas de outros mods ampliarem o custo de um golpe sem limite.
        int wide=Math.clamp((int)Math.ceil(width+.08),base.width,6);
        int tall=Math.clamp((int)Math.ceil(height+.02),base.height,10);
        return new Cut(wide,tall,base.depth);
    }

    double lateralCenter() {
        boolean x=side.getAxis()==Direction.Axis.Z;
        double pointAt=x ? point.x : point.z;
        int block=x ? center.getX() : center.getZ();
        return block+start(tunnel.width,pointAt-block-.5)+tunnel.width*.5;
    }

    private static void excavate(World w,String kind,BlockPos center,Direction inward,Cut cut,
                                 Vec3d relative,int floor,List<Cell> cells) {
        Direction.Axis axis=inward.getAxis();
        int u=start(cut.width,axis==Direction.Axis.X ? relative.z : relative.x);
        int v=floor-center.getY();
        int column=0;
        for (int i=u;i<u+cut.width;i++) for (int j=v;j<v+cut.height;j++) {
            var face=switch(axis) {
                case X -> center.add(0,j,i);
                case Y -> center.add(i,0,j);
                case Z -> center.add(i,j,0);
            };
            for (int k=0;k<cut.depth;k++) {
                BlockPos a=face.offset(inward,k);
                if (!loaded(w,a)) break;
                var state=w.getBlockState(a);
                if (state.hasBlockEntity() || state.getHardness(w,a)<0 || !mineable(kind,state)) break;
                var cell=new Cell(a,state,column);
                if (a.equals(center)) cells.addFirst(cell);
                else cells.add(cell);
            }
            column++;
        }
    }

    private static boolean mineable(String kind,BlockState b) {
        return switch(kind) {
            case "iron_golem" -> stone(b);
            case "ravager" -> stone(b) || ore(b);
            case "camel" -> b.isOf(Blocks.SAND) || b.isOf(Blocks.RED_SAND) || b.isOf(Blocks.GRAVEL);
            case "hoglin" -> b.isOf(Blocks.NETHERRACK) || b.isOf(Blocks.NETHER_QUARTZ_ORE)
                || b.isOf(Blocks.WARPED_FUNGUS) || b.isOf(Blocks.CRIMSON_FUNGUS);
            default -> false;
        };
    }

    // A expansão exige uma copa natural. A fila só recebe cada tronco uma vez.
    private static void tree(World w,BlockPos origin,BlockState trunk,List<Cell> cells) {
        var queue=new ArrayDeque<BlockPos>();
        var seen=new HashSet<BlockPos>();
        queue.add(origin);
        seen.add(origin);
        boolean leaves=false;
        while (!queue.isEmpty() && cells.size()<160) {
            var a=queue.remove();
            cells.add(new Cell(a,w.getBlockState(a)));
            for (int dx=-1;dx<=1;dx++) for (int dy=-1;dy<=1;dy++) for (int dz=-1;dz<=1;dz++) {
                var next=a.add(dx,dy,dz);
                if (Math.abs(next.getX()-origin.getX())>5 || Math.abs(next.getZ()-origin.getZ())>5
                        || next.getY()<origin.getY()-32 || next.getY()>origin.getY()+32 || !loaded(w,next)) continue;
                var b=w.getBlockState(next);
                if (b.getBlock() instanceof LeavesBlock && !b.get(LeavesBlock.PERSISTENT)) leaves=true;
                // Desça somente pelo tronco visado. Não siga vigas horizontais.
                boolean sameColumn=dx==0 && dz==0;
                boolean base=Math.abs(next.getX()-origin.getX())<=1 && Math.abs(next.getZ()-origin.getZ())<=1;
                if (b.isOf(trunk.getBlock()) && (dy>0 || sameColumn && base) && seen.add(next)) queue.add(next);
            }
        }
        if (!leaves) cells.clear();
        else if(cells.size()>24) cells.subList(24,cells.size()).clear();
    }

    static boolean stillTree(World w,HarvestPlan plan) {
        var trunk=w.getBlockState(plan.center());
        if (!trunk.isIn(BlockTags.LOGS)) return false;
        var fresh=new ArrayList<Cell>();
        tree(w,plan.center(),trunk,fresh);
        return fresh.equals(plan.cells());
    }

    private static void field(World w,String kind,BlockPos center,boolean second,List<Cell> cells,
                              int size,Vec3d relative) {
        int x=start(size,relative.x),z=start(size,relative.z);
        for (int dx=x;dx<x+size;dx++) for(int dz=z;dz<z+size;dz++) {
            var a=center.add(dx,0,dz);
            if (!loaded(w,a)) continue;
            for (int dy=1;dy>=-1;dy--) {
                var pos=a.up(dy);
                if (!loaded(w,pos)) continue;
                var b=w.getBlockState(pos);
                if (kind.equals("pig")) {
                    if (second ? !(b.isOf(Blocks.DIRT)||b.isOf(Blocks.GRASS_BLOCK)) || !w.isAir(pos.up())
                            : !(b.getBlock() instanceof CropBlock crop && crop.isMature(b))) continue;
                } else if (kind.equals("panda")) {
                    if (b.isOf(Blocks.BAMBOO)) {
                        if (dy>0 && w.getBlockState(a).isOf(Blocks.BAMBOO)) continue;
                        BlockPos top=pos;
                        while(top.getY()-pos.getY()<31 && loaded(w,top.up()) && w.getBlockState(top.up()).isOf(Blocks.BAMBOO))
                            top=top.up();
                        if (w.getBlockState(top.up()).isOf(Blocks.BAMBOO)) break;
                        // Deixe a raiz para rebrotar. Corte de cima para baixo.
                        int low=Math.max(pos.getY(),top.getY()-2);
                        for (;top.getY()>=low && w.getBlockState(top.down()).isOf(Blocks.BAMBOO);top=top.down())
                            cells.add(new Cell(top,w.getBlockState(top)));
                        break;
                    }
                    if (!(b.isOf(Blocks.SWEET_BERRY_BUSH) && b.get(SweetBerryBushBlock.AGE)>=2)
                        && !b.isOf(Blocks.SHORT_GRASS) && !b.isOf(Blocks.TALL_GRASS) && !b.isOf(Blocks.FERN)) continue;
                } else if (!("mooshroom".equals(kind) && (b.isOf(Blocks.BROWN_MUSHROOM)||b.isOf(Blocks.RED_MUSHROOM)))
                        && !(b.isOf(Blocks.GRASS_BLOCK) && w.getBlockState(pos.up()).getCollisionShape(w,pos.up()).isEmpty())) continue;
                cells.add(new Cell(pos,b));
                break;
            }
        }
    }
}
