package dev.wildbonds.client;

import dev.wildbonds.persistence.Powers;

import dev.wildbonds.network.Cockpit;
import dev.wildbonds.network.Cockpit.*;
import dev.wildbonds.persistence.Mutation;
import java.util.*;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.*;
import net.minecraft.text.Text;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;
import org.joml.Matrix4f;
import org.joml.Vector4f;

/** A projeção é a mesma do mundo, inclusive com FOV dinâmico. Não altera o alvo nem a rotação. */
final class FerrabrasHud {
    private static final int RANGE=24, MAX=14;
    private static final int GREEN=0xff71ff99, AMBER=0xffffd05a, RED=0xffff5256;
    private static final int CYAN=0xff95f4df, ICE=0xffdafaf4, GLASS=0xd10a191e;
    private final Matrix4f view=new Matrix4f();
    private final Vector4f point=new Vector4f();
    private final List<MobEntity> targets=new ArrayList<>();
    private Reading reading;
    private Contacts relations;
    private int validUntil;
    void contacts(Contacts update,int tick) { relations=update; validUntil=tick+14; }
    private int received,scan;
    private boolean projected;

    void register() {
        WorldRenderEvents.LAST.register(ctx->{
            var c=MinecraftClient.getInstance();
            projected=c.player!=null && c.player.getVehicle() instanceof MobEntity m
                && Mutation.of(m)==Mutation.FERRABRAS && c.options.getPerspective().isFirstPerson();
            if (projected) view.set(ctx.projectionMatrix()).mul(ctx.positionMatrix());
        });
    }

    void clear() {
        reading=null;
        relations=null;
        targets.clear();
        projected=false;
        scan=0;
    }
    void read(Reading signal,int tick) {
        reading=signal;
        received=tick;
    }

    void invite(MinecraftClient c,DrawContext d) {
        var message=Text.translatable("wildbonds.mech.enter",c.options.useKey.getBoundKeyLocalizedText());
        int x=d.getScaledWindowWidth()/2, y=d.getScaledWindowHeight()/2+25;
        int width=c.textRenderer.getWidth(message)/2+9;
        d.fill(x-width,y-5,x+width,y+12,GLASS);
        corners(d,x-width,y-5,x+width,y+12,CYAN,5);
        d.drawCenteredTextWithShadow(c.textRenderer,message,x,y,ICE);
    }

    void tick(MinecraftClient c,MobEntity mount) {
        if (--scan>0) return;
        scan=3;
        targets.clear();
        Vec3d eye=mount.getEyePos();
        Vec3d direction=c.player.getRotationVec(1);
        var nearby=c.world.getEntitiesByClass(MobEntity.class,new Box(eye,eye).expand(RANGE),
            m->m!=mount && m.isAlive() && !m.isInvisibleTo(c.player) && !m.isSpectator()
                && m.getBoundingBox().getCenter().squaredDistanceTo(eye)<=RANGE*RANGE
                && direction.dotProduct(m.getBoundingBox().getCenter().subtract(eye))>0);
        nearby.sort(Comparator.comparingDouble(m->m.squaredDistanceTo(eye)));
        int budget=32;
        for (var mob:nearby) {
            if (--budget<0 || targets.size()>=MAX) break;
            if (visible(c,mount,eye,mob.getBoundingBox().getCenter()) || visible(c,mount,eye,mob.getEyePos()))
                targets.add(mob);
        }
    }

    private static boolean visible(MinecraftClient c,MobEntity mount,Vec3d eye,Vec3d end) {
        var ray=new RaycastContext(eye,end,RaycastContext.ShapeType.COLLIDER,RaycastContext.FluidHandling.NONE,mount);
        return c.world.raycast(ray).getType()==HitResult.Type.MISS;
    }

    private static int color(MobEntity m) {
        if (m instanceof WolfEntity || m instanceof EndermanEntity || m instanceof BeeEntity
                || m instanceof IronGolemEntity || m instanceof PiglinEntity || m instanceof ZombifiedPiglinEntity
                || m instanceof PolarBearEntity || m instanceof LlamaEntity || m instanceof GoatEntity
                || m instanceof PandaEntity || m instanceof DolphinEntity || m instanceof SpiderEntity
                || m instanceof FoxEntity || m instanceof PufferfishEntity) return AMBER;
        return m instanceof Monster || m instanceof HostileEntity ? RED:GREEN;
    }

    void draw(MinecraftClient c,DrawContext d,MobEntity m,float delta) {
        int w=d.getScaledWindowWidth(),h=d.getScaledWindowHeight();
        float t=c.player.age+delta;
        if (Powers.overload(m)) {
            d.fill(0,0,w,h,0x12ff4706);
            for (int y=0;y<h;y+=4) d.fill(0,y,w,y+1,0x150a0200);
            int band=(int)(t*3)%h;
            d.fill(0,band,w,band+2,0x11ff7432);
            corners(d,3,3,w-3,h-3,0xfff77c36,15);
        } else crt(d,w,h,t);
        if (projected) {
            var camera=c.gameRenderer.getCamera().getPos();
            for (var mob:targets) {
                if (!mob.isAlive() || mob.isRemoved() || mob.isInvisibleTo(c.player) || mob.getWorld()!=c.world) continue;
                mark(c,d,mob,delta,camera,w,h);
            }
        }
        sensor(c,d,m,w,delta);
    }

    private static void crt(DrawContext d,int w,int h,float t) {
        d.fill(0,0,w,h,0x0800b7a4);
        for (int i=0;i<6;i++) {
            int tint=((6-i)*4)<<24 | 0x031b21;
            int z=i*2;
            d.fill(z,z,w-z,z+2,tint);
            d.fill(z,h-z-2,w-z,h-z,tint);
            d.fill(z,z+2,z+2,h-z-2,tint);
            d.fill(w-z-2,z+2,w-z,h-z-2,tint);
        }
        for (int y=1;y<h;y+=2) d.fill(0,y,w,y+1,0x09001112);
        int line=(int)((t%140f)*(h+14)/140)-12;
        d.fill(0,line,w,line+9,0x0450efda);
        d.fill(0,line+8,w,line+9,0x0a9bfaff);
        corners(d,5,5,w-5,h-5,0x8993e7d4,12);
        int cy=h/2;
        for (int i=-3;i<=3;i++) {
            int n=i==0?10:i%2==0?6:3;
            d.fill(6,cy+10*i,6+n,cy+10*i+1,0x96abded8);
            d.fill(w-6-n,cy+10*i,w-6,cy+10*i+1,0x96abded8);
        }
    }

    private void mark(MinecraftClient c,DrawContext d,MobEntity m,float delta,Vec3d camera,int w,int h) {
        var box=m.getBoundingBox();
        Vec3d offset=m.getLerpedPos(delta).subtract(m.getPos()).subtract(camera);
        float left=w,top=h,right=0,bottom=0;
        for (int i=0;i<8;i++) {
            point.set((float)(((i&1)==0?box.minX:box.maxX)+offset.x),
                (float)(((i&2)==0?box.minY:box.maxY)+offset.y),
                (float)(((i&4)==0?box.minZ:box.maxZ)+offset.z),1);
            view.transform(point);
            if (point.w<=.05f) return;
            float x=(1+point.x/point.w)*w*.5f, y=(1-point.y/point.w)*h*.5f;
            left=Math.min(left,x); right=Math.max(right,x);
            top=Math.min(top,y); bottom=Math.max(bottom,y);
        }
        if (left>=w-3 || top>=h-3 || right<=3 || bottom<=3) return;
        int x1=Math.max(3,(int)Math.floor(left)-2), y1=Math.max(3,(int)Math.floor(top)-2);
        int x2=Math.min(w-3,(int)Math.ceil(right)+2), y2=Math.min(h-3,(int)Math.ceil(bottom)+2);
        boolean lock=left<w*.5f && right>w*.5f && top<h*.5f && bottom>h*.5f;
        boolean fresh=relations!=null && c.player.age<validUntil;
        boolean ally=fresh && relations.allies().contains(m.getId());
        boolean danger=fresh && relations.threats().contains(m.getId());
        int color=danger ? RED : ally ? CYAN : color(m), n=Math.clamp(Math.min(x2-x1,y2-y1)/3,2,lock?10:6);
        corners(d,x1-1,y1-1,x2+1,y2+1,0x9c071316,n+1);
        corners(d,x1,y1,x2,y2,color,n);
        if (ally || danger) {
            int bx=x1+3, by=Math.max(6,y1-6);
            d.fill(bx-5,by-5,bx+6,by+6,GLASS);
            if (ally) {
                // Pequeno escudo com ponta voltada para baixo.
                d.fill(bx-3,by-3,bx+4,by+1,CYAN);
                d.fill(bx-2,by+1,bx+3,by+3,CYAN);
                d.fill(bx,by+3,bx+1,by+4,CYAN);
            } else {
                d.fill(bx-1,by-4,bx+1,by+1,RED);
                d.fill(bx-1,by+2,bx+1,by+4,RED);
            }
        }
        if (lock) {
            int mid=(x1+x2)/2;
            d.fill(mid-3,y1-1,mid+4,y1+1,color);
            d.fill(mid-1,y1+1,mid+2,y1+3,color);
            var range=Text.literal(Math.round(camera.distanceTo(m.getLerpedPos(delta)))+" m");
            Text label=ally || danger ? Text.translatable(danger?"wildbonds.mech.danger":"wildbonds.mech.ally",range) : range;
            int y=y1>15?y1-11:y2+3;
            if (y<h-12) d.drawCenteredTextWithShadow(c.textRenderer,label,mid,y,color);
        }
    }

    private static void corners(DrawContext d,int x1,int y1,int x2,int y2,int color,int n) {
        for (int i=0;i<4;i++) {
            int dx=(i&1)==0?1:-1, dy=(i&2)==0?1:-1;
            int x=dx>0?x1:x2-1, y=dy>0?y1:y2-1;
            d.fill(x,y,x+dx*n,y+1,color);
            d.fill(x,y,x+1,y+dy*n,color);
        }
    }

    private void sensor(MinecraftClient c,DrawContext d,MobEntity mount,int screenWidth,float delta) {
        boolean fresh=reading!=null && reading.id()==mount.getId() && c.player.age-received<45;
        Vec3d diff=fresh && reading.metal()!=Metal.NONE?reading.pos().toCenterPos().subtract(mount.getLerpedPos(delta)):null;
        boolean found=diff!=null && diff.lengthSquared()<=Cockpit.RANGE*Cockpit.RANGE;
        int x=10,y=25;
        int color=Powers.overload(mount)?0xffff8944:found?AMBER:CYAN;
        Text metal=found?Text.translatable("wildbonds.mech."+reading.metal().name().toLowerCase(Locale.ROOT))
            :Text.translatable(fresh?"wildbonds.mech.empty":"wildbonds.mech.scan");
        String range;
        if (found) {
            int dy=(int)Math.round(diff.y);
            range=Math.round(diff.length())+" m  "+(dy==0?"—":(dy>0?"↑ ":"↓ ")+Math.abs(dy));
        } else range="0 – "+Cockpit.RANGE+" m";
        int width=Math.max(94,37+Math.max(c.textRenderer.getWidth(metal),c.textRenderer.getWidth(range)));
        var stack=d.getMatrices();
        stack.push();
        stack.translate(x,y,0);
        float scale=Math.min(1,(screenWidth*.36f)/width);
        stack.scale(scale,scale,1);
        d.fill(0,0,width,29,GLASS);
        d.fill(0,0,2,29,color);
        d.fill(28,4,29,24,0x63549892);
        d.drawTextWithShadow(c.textRenderer,metal,33,4,color);
        d.drawTextWithShadow(c.textRenderer,range,33,15,ICE);
        int power=found?Math.clamp((int)Math.ceil(12*(1-diff.length()/Cockpit.RANGE)),1,12):0;
        for (int i=0;i<12;i++) {
            int a=33+(width-36)*i/12, b=33+(width-36)*(i+1)/12;
            d.fill(a,25,b-1,27,i<power?color:0xff294247);
        }
        // A ponta indica o azimute relativo à câmera. A seta ao lado da distância indica a altura.
        stack.translate(15,14,0);
        corners(d,-10,-10,11,11,0x8067ac9e,4);
        if (found && diff.horizontalLengthSquared()<.25) {
            d.fill(-2,-2,3,3,color);
        } else {
            float azimuth=found?(float)Math.toDegrees(Math.atan2(-diff.x,diff.z))-c.gameRenderer.getCamera().getYaw()
                :(c.player.age%80+delta)*4.5f;
            stack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(azimuth));
            d.fill(-1,-7,1,6,color);
            d.fill(-2,-6,2,-4,color);
            d.fill(-3,-5,3,-3,color);
            d.fill(-4,-4,4,-2,color);
        }
        stack.pop();
    }
}
