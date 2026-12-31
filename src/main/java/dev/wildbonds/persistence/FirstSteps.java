package dev.wildbonds.persistence;

import java.util.*;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.fabricmc.fabric.api.event.lifecycle.v1.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.*;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;

/** A eclosão é a apresentação do filhote já registrado. Não há uma segunda entidade ou um segundo nascimento. */
public record FirstSteps(long reveal, Vec3d origin, int viewer, float yaw, boolean egg, boolean wet, float height, float juvenileScale) {
    public static final int END=88, GROW_END=98, CHANGE=42;
    public boolean growing() { return juvenileScale>0; }
    private static final PacketCodec<RegistryByteBuf,FirstSteps> CODEC=PacketCodec.ofStatic((b,v)->{
        b.writeVarLong(v.reveal); b.writeVec3d(v.origin); b.writeVarInt(v.viewer); b.writeFloat(v.yaw);
        b.writeBoolean(v.egg); b.writeBoolean(v.wet); b.writeFloat(v.height); b.writeFloat(v.juvenileScale);
    },b->new FirstSteps(b.readVarLong(),b.readVec3d(),b.readVarInt(),b.readFloat(),b.readBoolean(),b.readBoolean(),b.readFloat(),b.readFloat()));
    private static final AttachmentType<FirstSteps> SCENE=AttachmentRegistry.<FirstSteps>builder()
        .syncWith(CODEC,AttachmentSyncPredicate.all()).buildAndRegister(Identifier.of("wildbonds","first_steps"));
    private static final Set<MobEntity> ACTIVE=Collections.newSetFromMap(new IdentityHashMap<>());
    public float time(Entity m,float delta) { return m.getWorld().getTime()-reveal+delta; }
    public static FirstSteps of(Entity m) {
        var scene=m.getAttached(SCENE);
        return scene!=null && m.isAlive() && !m.hasVehicle() && !m.hasPassengers()
            && (scene.growing()?scene.time(m,0)<GROW_END:Family.young(m) && scene.time(m,0)<END) ? scene:null;
    }
    static void register() {
        ServerLifecycleEvents.SERVER_STOPPED.register(s->ACTIVE.clear());
        ServerTickEvents.END_SERVER_TICK.register(server->{
            if(ACTIVE.isEmpty()) return;
            for(var it=ACTIVE.iterator();it.hasNext();) {
                var m=it.next();
                var scene=of(m);
                if(scene==null || m.isRemoved() || m.hurtTime>0 || m.isLeashed()) {
                    m.removeAttached(SCENE);
                    it.remove();
                } else scene.beat((ServerWorld)m.getWorld(),m);
            }
        });
    }
    static void begin(ServerWorld w,MobEntity m,ServerPlayerEntity owner,BlockPos nest,boolean egg,boolean wet) {
        var viewer=owner!=null && owner.getWorld()==w && m.squaredDistanceTo(owner)<144?owner:null;
        float yaw=viewer==null?m.getYaw():(float)Math.toDegrees(Math.atan2(m.getX()-viewer.getX(),viewer.getZ()-m.getZ()));
        m.setYaw(yaw); m.setBodyYaw(yaw); m.setHeadYaw(yaw);
        var from=egg?Vec3d.ofBottomCenter(nest):m.getPos();
        float height=wet?.52f:1.03f;
        if(!w.isSpaceEmpty(m,m.getBoundingBox().stretch(0,height+.18,0))) height=.16f;
        m.setAttached(SCENE,new FirstSteps(w.getTime()+(egg?36:1),from,viewer==null?-1:viewer.getId(),yaw,egg,wet,height,0));
        ACTIVE.add(m);
    }
    static void mature(ServerWorld w,MobEntity m,float small) {
        var record=m.getAttached(AttachmentStorage.RECORD);
        if(record==null || m.hasPassengers() || m.isLeashed()) return;
        var owner=w.getServer().getPlayerManager().getPlayer(record.ownerId());
        boolean near=owner!=null && owner.getWorld()==w && m.squaredDistanceTo(owner)<144;
        float yaw=near?(float)Math.toDegrees(Math.atan2(m.getX()-owner.getX(),owner.getZ()-m.getZ())):m.getYaw();
        boolean wet=m.isTouchingWater();
        float lift=wet?.46f:.8f;
        if(!w.isSpaceEmpty(m,m.getBoundingBox().stretch(0,lift+.15,0))) lift=.06f;
        m.setYaw(yaw); m.setBodyYaw(yaw); m.setHeadYaw(yaw);
        m.setAttached(SCENE,new FirstSteps(w.getTime(),m.getPos(),near?owner.getId():-1,yaw,false,wet,lift,small));
        ACTIVE.add(m);
    }
    private void beat(ServerWorld w,MobEntity m) {
        int t=(int)time(m,0);
        if(growing()) {
            if(t==12 || t==26) m.playSound(SoundEvents.BLOCK_BUBBLE_COLUMN_BUBBLE_POP,.83f,t==12?1.12f:1.7f);
            if(t==37) m.playSound(SoundEvents.ENTITY_SLIME_JUMP,.55f,1.56f);
            if(t==CHANGE) m.playSound(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP,.65f,1.34f);
            if(t==55 || t==80) {
                m.playSound(wet?SoundEvents.ENTITY_PLAYER_SPLASH:SoundEvents.BLOCK_WOOL_FALL,.77f,t==55?.78f:1.36f);
                w.spawnParticles(wet?ParticleTypes.BUBBLE:ParticleTypes.HAPPY_VILLAGER,m.getX(),m.getY()+.23,m.getZ(),
                    7,m.getWidth()*.43,.14,m.getWidth()*.43,.02);
            }
            return;
        }
        var at=t<=1?origin:m.getPos();
        if(egg && (t==-27 || t==-17 || t==-8))
            w.playSound(null,BlockPos.ofFloored(at),SoundEvents.ENTITY_TURTLE_EGG_CRACK,SoundCategory.NEUTRAL,.55f,1.14f+.012f*t);
        if(t==0) {
            if(egg) FieldEffects.birth(w,m,at,wet);
            if(egg) w.playSound(null,BlockPos.ofFloored(at),SoundEvents.ENTITY_TURTLE_EGG_HATCH,SoundCategory.NEUTRAL,.72f,1.34f);
            w.spawnParticles(wet?ParticleTypes.BUBBLE:ParticleTypes.END_ROD,at.x,at.y+.34,at.z,10,.19,.09,.19,.045);
        }
        if(t==17 || t==49) m.playSound(wet?SoundEvents.ENTITY_PLAYER_SPLASH:SoundEvents.BLOCK_WOOL_FALL,.68f,1.42f);
        if(t==31 && egg) m.playSound(SoundEvents.BLOCK_BAMBOO_HIT,.4f,1.6f);
        if(t==68) {
            if(!egg) w.spawnParticles(ParticleTypes.HEART,at.x,at.y+Math.max(.68,m.getHeight())+.16,at.z,2,.14,.04,.12,0);
            m.playSound(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP,.45f,1.52f);
        }
    }
}
