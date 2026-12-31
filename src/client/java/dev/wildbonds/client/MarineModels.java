package dev.wildbonds.client;

import dev.wildbonds.persistence.Family;
import dev.wildbonds.persistence.GroundMounts;
import dev.wildbonds.persistence.MarineEpic;
import dev.wildbonds.persistence.MountArmor;
import dev.wildbonds.persistence.Powers;
import dev.wildbonds.persistence.SeaHunt;
import java.util.EnumMap;
import static dev.wildbonds.mount.EpicTiming.*;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

/** Malhas estáticas por espécie, com transformação local por articulação. -Z é a frente. */
final class MarineModels {
    private record Skin(ModelPart root, RenderLayer layer) {}
    private static final EnumMap<MarineEpic,Skin> SKINS = new EnumMap<>(MarineEpic.class);
    private static final int[] SIDES = {-1,1};

    private static Skin create(MarineEpic epic) {
        ModelPart root = switch (epic) {
            case MOSASSAURO -> MosassauroParts.build();
            case CACHARONTE -> CacharonteParts.build();
            case ARACNOLULA -> AracnolulaParts.build();
            case RASGAMAR -> RasgamarParts.build();
            case NAUTILARCA -> NautilarcaParts.build();
        };
        var texture = Identifier.of("wildbonds","textures/entity/mutations/" + epic.form.id + ".png");
        return new Skin(MeshFinish.finish(root,texture), PigmentLayer.skin(texture));
    }

    private final MatrixStack matrices;
    private final VertexConsumer buffer;
    private final ModelPart root;
    private final int light, overlay;
    private final CoatPreview coat;
    private final float phase, travel, power, turn, dive, blink, breath;
    private final boolean young;
    private final float ride, hunt, time,release,breakWater,land;
    private final int grips;
    private final boolean mounted;
    private final FrogClips.Pose gesture;

    private MarineModels(MarineEpic epic, MobEntity mob, MatrixStack matrices, VertexConsumerProvider buffers,
                         int light, int overlay, float delta) {
        Skin skin = SKINS.computeIfAbsent(epic, MarineModels::create);
        this.root = skin.root;
        this.matrices = matrices;
        this.buffer = new HybridSurfaces(buffers.getBuffer(skin.layer));
        this.light = light;
        this.overlay = overlay;
        coat=CoatPreview.forEntity(mob);
        young = Family.young(mob);
        time=Powers.age(mob,delta);
        release=Powers.sinceLaunch(mob,delta);
        land=Powers.splash(mob,delta);
        breakWater=EpicRider.whalePitch(mob,delta);
        mounted=mob.hasPassengers();
        grips=Powers.grips(mob);
        power = epic==MarineEpic.NAUTILARCA?ease(time,0,11):Powers.pose(mob,delta);
        hunt = Powers.huntTime(mob,delta);
        var motion = young ? CompanionMotion.read(mob,delta) : CompanionMotion.current(mob);
        gesture=motion==null?null:motion.detail();
        ride = motion == null ? (mob.hasPassengers() ? 1 : 0) : motion.ride;
        float age = mob.age + delta + (mob.getId() & 63);
        phase = motion == null ? age * (young ? .25f : .16f) * epic.pace : motion.swim;
        float drive=switch(epic){
            case MOSASSAURO -> .72f*window(time,1,9,16,28);
            case CACHARONTE -> .39f*power;
            case RASGAMAR -> .42f*power;
            default -> .14f*power;
        };
        travel=Math.min(1.25f,drive+(motion==null?.32f:.16f+motion.travel));
        turn = motion == null ? 0 : motion.lean;
        dive = motion == null ? 0 : motion.vertical;
        breath = MathHelper.sin(age * (young ? .17f : .091f));
        float t = age % (young ? 74 : 113);
        blink = MathHelper.clamp(1 - Math.abs(t-2) * .5f, 0, 1);
    }

    static void draw(MarineEpic epic, MobEntity mob, MatrixStack matrices, VertexConsumerProvider buffers,
                     int light, int overlay, float delta) {
        var model = new MarineModels(epic, mob, matrices, buffers, light, overlay, delta);
        matrices.push();
        // Dois texels por unidade. O pivô da sela permanece no espaço do golfinho.
        matrices.scale(.5f,.5f,.5f);
        // Só o desenho cresce, em torno do topo da sela. A posição do piloto é a original.
        float size = model.young ? 1 : switch (epic) {
            case MOSASSAURO, CACHARONTE -> 1.28f;
            case RASGAMAR -> 1.35f;
            default -> 1f;
        };
        matrices.translate(0, (size - 1) * 6.7f / 8, 0);
        matrices.scale(size,size,size);
        if(epic==MarineEpic.CACHARONTE)matrices.multiply(RotationAxis.POSITIVE_X.rotation(model.breakWater));
        matrices.push();
        // O náutilo avança com a concha. A sela e o piloto conservam o rumo da entidade.
        if (epic == MarineEpic.NAUTILARCA) matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180));
        if(epic==MarineEpic.RASGAMAR && !model.young){
            float elapsed=Powers.rollAge(mob,delta);
            if(elapsed>0 && elapsed<36)matrices.multiply(RotationAxis.POSITIVE_Z.rotation(turns(elapsed)*MathHelper.TAU));
        }
        if(epic==MarineEpic.NAUTILARCA && model.time>=0){
            matrices.multiply(RotationAxis.POSITIVE_Y.rotation(MathHelper.TAU*ease(model.time,4,17)));
            matrices.multiply(RotationAxis.POSITIVE_X.rotation(-.63f*pulse(model.time,3,12,18)));
        }
        if(model.gesture!=null){
            var v=model.gesture;
            float gain=(1-.91f*model.ride)*(model.hunt>=0?.18f:1);
            matrices.translate(0,gain*v.lower*.08,-gain*v.advance*.12);
            matrices.multiply(RotationAxis.POSITIVE_X.rotation(gain*(.34f*v.lean+.17f*v.nod)));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotation(gain*.19f*v.look));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotation(gain*(.51f*v.twist+.18f*v.cant)));
        }
        model.part("body");
        switch (epic) {
            case MOSASSAURO -> model.mosasaur();
            case CACHARONTE -> model.whale();
            case ARACNOLULA -> model.squid();
            case RASGAMAR -> model.shark();
            case NAUTILARCA -> model.nautilus();
        }
        matrices.pop();
        if (!model.young) model.gear(mob);
        matrices.pop();
    }

    static boolean baby(MobEntity mob, MatrixStack matrices, VertexConsumerProvider buffers, int light, float delta) {
        var epic = MarineEpic.of(mob);
        if (epic == null) return false;
        matrices.push();
        float yaw = MathHelper.lerpAngleDegrees(delta, mob.prevBodyYaw, mob.bodyYaw);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180 - yaw));
        matrices.translate(0, mob.getHeight() * .55, 0);
        float scale = mob.getScale() * .68f;
        matrices.scale(-scale, -scale, scale);
        draw(epic, mob, matrices, buffers, light, OverlayTexture.DEFAULT_UV, delta);
        matrices.pop();
        return true;
    }

    private void part(String name) {
        root.getChild(name).render(matrices,buffer,light,coat.overlay(name,overlay),coat.color(name));
    }

    private void glow(String name) {
        root.getChild(name).render(matrices,buffer,LightmapTextureManager.MAX_LIGHT_COORDINATE,overlay);
    }

    private void joint(float x, float y, float z, float pitch, float yaw, float roll) {
        matrices.push();
        matrices.translate(x / 8, y / 8, z / 8);
        if (yaw != 0) matrices.multiply(RotationAxis.POSITIVE_Y.rotation(yaw));
        if (pitch != 0) matrices.multiply(RotationAxis.POSITIVE_X.rotation(pitch));
        if (roll != 0) matrices.multiply(RotationAxis.POSITIVE_Z.rotation(roll));
    }

    private float wave(float lag) {
        return MathHelper.sin(phase - lag);
    }

    private void head(float eyeY) {
        part("head");
        joint(0,eyeY,0,0,0,0);
        float size = young ? 1.13f : 1;
        matrices.scale(1,size * (1 - .95f * blink),1);
        glow("iris");
        matrices.pop();
    }

    private void skull(float z, float tilt, float yaw) {
        joint(0,0,z,tilt + (young ? .055f : .014f)*breath,yaw,0);
        if (young) matrices.scale(1.09f,1.09f,1.03f);
        matrices.translate(0,0,-z/8);
    }

    private void paddle(int side, float x, float z, float scale, float sweep, float roll) {
        joint(side*x,1.73f,z,.13f*dive,-side*sweep,side*roll+.19f*turn);
        matrices.scale(scale,scale,scale);
        part(side == 1 ? "finL" : "finR");
        matrices.pop();
    }

    // A onda percorre o pedúnculo antes de alcançar a nadadeira caudal.
    private void tail(float start, float mid, float end, float strength, boolean vertical) {
        float drive = strength * travel * (young ? 1.14f : 1);
        float a = drive * wave(.34f), b = drive * 1.18f * wave(1.14f), c = drive * wave(1.94f);
        joint(0,0,start,vertical ? a : -.06f*dive,vertical ? .12f*turn : a+.18f*turn,0);
        part("tail");
        joint(0,0,mid,vertical ? b : 0,vertical ? 0 : b+.12f*turn,0);
        part("tip");
        joint(0,0,end,vertical ? c : 0,vertical ? 0 : c,0);
        part("fluke");
        matrices.pop();
        matrices.pop();
        matrices.pop();
    }

    private void mosasaur() {
        float open=window(time,1,10,11.7f,14);
        float snap=pulse(time,12,14,18);
        skull(-16,-.176f*open+.089f*snap-.035f*pulse(time,15,18,25),.056f*travel*wave(-.53f)-.1f*turn);
        head(-2.06f);
        joint(0,1.67f,-19.1f,.146f+.023f*breath+.68f*open-.105f*snap,0,0);
        part("jaw");
        matrices.pop();
        matrices.pop();
        for (int side : SIDES) {
            float stroke=.33f*travel*wave(.48f)+.43f*pulse(time,3,8,15)-.21f*pulse(time,10,14,22);
            paddle(side,5.14f,-11.9f,1,.37f+.08f*wave(0),.26f+stroke);
            paddle(side,4.59f,15.2f,.78f,.59f-.08f*wave(.6f),.18f-stroke);
        }
        tail(19.1f,11.94f,9.71f,.26f,false);
    }

    private void shark() {
        skull(-10,-.15f*power,.044f*travel*wave(-.42f)-.08f*turn);
        head(-1.27f);
        joint(0,1.68f,-11.17f,.249f+.024f*breath+.46f*power,0,0);
        part("jaw");
        matrices.pop();
        matrices.pop();
        // A base fica atrás da sela. A dorsal deita ao receber o piloto.
        joint(0,-5.22f,6.24f,-.03f - .23f*ride-.49f*window(hunt,-5,2,31,39),0,.09f*turn);
        part("dorsal");
        matrices.pop();
        for (int side : SIDES) paddle(side,5.83f,-3.07f,1,.57f,.16f+.11f*wave(0));
        tail(11.23f,7.45f,6.57f,.33f+.1f*power,false);
    }

    private void whale() {
        skull(-14,-.055f*power+.071f*pulse(land,0,3,13),.026f*wave(-.7f)-.055f*turn);
        head(.58f);
        joint(0,4.02f,-14.6f,.151f+.016f*breath+.33f*power,0,0);
        part("jaw");
        matrices.pop();
        matrices.pop();
        for (int side : SIDES) paddle(side,7.65f,-9.2f,1,.68f,.35f+.16f*wave(.42f)-.75f*breakWater+.35f*pulse(land,0,3,13));
        tail(24.21f,13.09f,8.13f,.225f,true);
    }

    private void squid() {
        float pulse = wave(0);
        joint(0,0,6.21f,.034f*wave(.84f),.14f*turn,0);
        float expand = 1+.063f*pulse;
        matrices.scale(expand,expand,1-.056f*pulse);
        part("mantle");
        for (int s : SIDES) {
            joint(s*4.08f,0,4.33f,0,0,s*.36f*wave(1.1f));
            part(s == 1 ? "finL" : "finR");
            matrices.pop();
        }
        matrices.pop();
        skull(-5,-.08f*power,-.06f*turn);
        head(-.6f);
        glow("ocelli");
        joint(0,1.36f,-12.39f,.11f*breath-.41f*power,0,0);
        part("fangs");
        matrices.pop();
        matrices.pop();
        float contact=ease(time,0,8)*(1-ease(release,4,15));
        float action=release < -12?Math.min(11,hunt):SeaHunt.THROW+release;
        for (int s : SIDES) {
            if(mounted && s==1){cradle();continue;}
            float sway = wave(s*.64f);
            var g=SeaHunt.grip(4,action);
            float k=contact*((grips&512)!=0?1:.27f);
            joint(s*3.8f,2.76f,-11.21f,mix(k,.5f+.17f*sway-.31f*power,g.lift()),-s*mix(k,.14f,g.yaw()),0);
            if (young) matrices.scale(.88f,.78f,.76f);
            part("stalk");
            joint(0,0,-5.84f,mix(k,-.46f+.28f*wave(.91f+s*.64f),g.elbow()),s*.11f*(1-k),0);
            part("stalk");
            joint(0,0,-5.84f,mix(k,-.22f+.41f*wave(1.67f+s*.64f),g.wrist()),s*.07f*(1-k),s*.51f);
            part("club");
            matrices.pop();
            matrices.pop();
            matrices.pop();
        }
        for (int s : SIDES) for (int i=0;i<4;i++) {
            // Desloca a origem de cada par. O cotovelo sobe e a ponta enrola para dentro.
            float lag = i*1.14f + s*.37f;
            var g=SeaHunt.grip(i,action);
            int slot=2*i+(s==1?0:1);
            float k=contact*((grips&(1<<slot))!=0?1:.29f);
            float reach = .12f*wave(lag) + power*.33f;
            float angle = .58f + i*.56f + .25f*travel;
            joint(s*(4.21f+Math.min(i,1)),2.47f,-9.25f+i*3.22f,
                .08f+reach*.32f*(1-k), -s*mix(k,angle*(1-.68f*power)+.08f*wave(lag),g.yaw()),0);
            float span = (young ? .81f : 1)*(1-.055f*i);
            matrices.scale(1,span,span);
            part("coxa");
            joint(0,0,-4.7f,mix(k,-.59f+reach,g.lift()),s*.1f*wave(lag+.42f)*(1-k),0);
            part("thigh");
            joint(0,0,-7.34f,mix(k,1.31f-.16f*wave(lag+.85f)-.46f*power,g.elbow()),s*.11f*(1-k),0);
            part("shin");
            joint(0,0,-8.32f,mix(k,.58f+.48f*wave(lag+1.42f)-.32f*power,g.wrist()),s*.12f*(1-k),0);
            part("wrist");
            joint(0,0,-5.12f,mix(k,.69f+.49f*wave(lag+2.14f)+.23f*power,g.hook()),s*.29f*(1-k),0);
            part("hook");
            for (int segment=0;segment<5;segment++) matrices.pop();
        }
    }

    private static float mix(float weight,float a,float b){return MathHelper.lerp(weight,a,b);}
    // The positive stalk curls up alongside the mantle and crosses in front of the pilot.
    private void cradle(){
        joint(3.8f,2.76f,-11.21f,-1.91f,.04f,0);
        part("stalk");
        joint(0,0,-5.84f,-.73f,.12f,0);
        part("stalk");
        joint(0,0,-5.84f,.58f,-.59f,.05f);
        part("club");
        matrices.pop();matrices.pop();matrices.pop();
    }

    private void nautilus() {
        joint(0,2.04f,-7.24f+power*3.48f,.038f*breath,-.1f*turn,0);
        head(-.26f);
        for (int s : SIDES) for (int i=0;i<5;i++) {
            float lag = i*.87f+s*.36f;
            float x = .79f + 1.17f*i;
            joint(s*x,1.13f+(i%2)*1.21f,-5.86f,.06f+.26f*wave(lag)+.37f*power,
                  -s*(.12f*i+.066f+.08f*wave(lag+.45f)),0);
            matrices.scale(1,1,(i%2==0 ? 1 : .78f)*(young ? .78f : 1));
            part("tendril");
            joint(0,0,-4.41f,-.18f+.35f*wave(lag+.65f),s*.085f,0);
            part("curl");
            joint(0,0,-3.77f,-.39f+.4f*wave(lag+1.31f)-.55f*power,s*.19f,0);
            part("finger");
            matrices.pop();
            matrices.pop();
            matrices.pop();
        }
        matrices.pop();
    }

    private void gear(MobEntity mob) {
        var plating = MountArmor.equipped(mob);
        if (plating != null) {
            int tint = switch (plating.material()) {
                case "gold" -> 0xffffcc59;
                case "diamond" -> 0xff62e7e2;
                case "dawn" -> 0xffffa638;
                case "tide" -> 0xff42d1be;
                case "netherite" -> 0xff675769;
                default -> 0xffe5f6ff;
            };
            root.getChild("armor").render(matrices,EdgeMetal.on(buffer),light,overlay,tint);
        }
        if (GroundMounts.saddled(mob)){
            matrices.push();
            if(MarineEpic.of(mob)==MarineEpic.CACHARONTE)matrices.translate(0,-.08f,-1.58f);
            part("saddle");
            matrices.pop();
        }
    }
}
