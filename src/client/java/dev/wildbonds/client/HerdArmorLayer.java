package dev.wildbonds.client;

import dev.wildbonds.client.mixin.AnimalParts;
import dev.wildbonds.persistence.MountArmor;
import java.util.*;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.entity.passive.SheepEntity;
import net.minecraft.util.math.RotationAxis;

/** As placas são rígidas. Os ossos animados do modelo ativo fornecem o movimento. */
final class HerdArmorLayer<T extends LivingEntity,M extends EntityModel<T>> extends FeatureRenderer<T,M> {
    private static final Map<MountArmor,ModelPart> MODELS=new EnumMap<>(MountArmor.class);
    private static final String[] FEET={"right_hind_leg","left_hind_leg","right_front_leg","left_front_leg"};
    private final MountArmor fit;
    private final List<Binding> bindings=new ArrayList<>();
    private M bound;
    private FittedArmor fitted;

    private record Binding(ModelPart plate,ModelPart[] path,boolean upright,int fleece) {
        void draw(MatrixStack s,VertexConsumer v,int light,int wool) {
            if (fleece!=0 && fleece!=wool) return;
            for (var joint:path) if (!joint.visible) return;
            s.push();
            for (var joint:path) joint.rotate(s);
            if (upright) s.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90));
            plate.render(s,v,light,OverlayTexture.DEFAULT_UV);
            s.pop();
        }
    }

    private HerdArmorLayer(LivingEntityRenderer<T,M> renderer,MountArmor fit) {
        super(renderer);
        this.fit=fit;
    }

    static ModelPart plates(MountArmor fit) { return MODELS.computeIfAbsent(fit,HerdPlates::build); }

    private static <T extends LivingEntity,M extends EntityModel<T>> void attach(
            LivingEntityRenderer<T,M> renderer,MountArmor fit,
            LivingEntityFeatureRendererRegistrationCallback.RegistrationHelper helper) {
        helper.register(new HerdArmorLayer<>(renderer,fit));
    }

    static void register() {
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type,renderer,helper,context)->{
            var fit=MountArmor.forType(type);
            if(fit==null&&type.isSummonable()&&type.getSpawnGroup()!=net.minecraft.entity.SpawnGroup.MISC)
                attach(renderer,MountArmor.FLEX,helper);
            else if(fit!=null && fit!=MountArmor.GOLEM && fit!=MountArmor.POLAR_BEAR)attach(renderer,fit,helper);
        });
    }

    @Override public void render(MatrixStack matrices,VertexConsumerProvider buffers,int light,T entity,
            float limbAngle,float limbDistance,float delta,float time,float yaw,float pitch) {
        if (!(entity instanceof MobEntity m) || m.isBaby() || m.isInvisible()) return;
        if (m instanceof SpiderEntity spider && WallGait.mutant(spider)) return;
        var piece=MountArmor.equipped(m);
        if (piece==null || MutationModels.customEquipment(m)) return;
        if(fit==MountArmor.FLEX){
            if(bound!=getContextModel()){bound=getContextModel();fitted=new FittedArmor(bound);}
            fitted.render(piece,matrices,buffers,light);
            return;
        }
        if (bound!=getContextModel()) {
            bound=getContextModel();
            bindings.clear();
            if (bound instanceof SinglePartEntityModel<?> single) single(single.getPart());
            else if (bound instanceof AnimalParts animal) quadruped(animal);
        }
        int wool=m instanceof SheepEntity sheep && !sheep.isSheared() ? 1 : -1;
        var vertices=EdgeMetal.on(buffers.getBuffer(RenderLayer.getEntityCutout(piece.texture)));
        for (var part:bindings) {
            var path=part.path();
            var bound=path.length==0?vertices:GroundGait.armor(m,path[path.length-1],vertices);
            part.draw(matrices,bound,light,wool);
        }
    }

    private void bind(String name,ModelPart... path) {
        var model=plates(fit);
        if (!model.hasChild(name)) return;
        for (var joint:path) if (joint==null) return;
        boolean upright=switch(fit) {
            case COW, MOOSHROOM, SHEEP, PIG, PANDA, RAVAGER, TURTLE ->
                name.equals("body") || name.equals("wool") || name.equals("rump");
            default -> false;
        };
        int wool=fit!=MountArmor.SHEEP ? 0 : switch(name) {
            case "wool","hood" -> 1;
            case "body","head" -> -1;
            default -> 0;
        };
        bindings.add(new Binding(model.getChild(name),path,upright,wool));
    }

    private static ModelPart child(ModelPart parent,String name) {
        return parent!=null && parent.hasChild(name) ? parent.getChild(name) : null;
    }

    private void quadruped(AnimalParts parts) {
        var heads=parts.wildbonds$heads().iterator();
        if (heads.hasNext()) {
            var head=heads.next();
            bind("head",head);
            if (fit==MountArmor.PIG) bind("muzzle",head);
            if (fit==MountArmor.SHEEP) bind("hood",head);
            if (fit==MountArmor.GOAT) bind("nose",head,child(head,"nose"));
            if (fit==MountArmor.HOGLIN) {
                bind("horn",head,child(head,"right_horn"));
                bind("horn",head,child(head,"left_horn"));
            }
        }
        var joints=parts.wildbonds$body().iterator();
        if (!joints.hasNext()) return;
        var body=joints.next();
        bind("body",body);
        if (fit==MountArmor.SHEEP) bind("wool",body);
        for (int i=0;i<4 && joints.hasNext();i++) {
            String part=switch(fit) {
                case HOGLIN -> i<2 ? "front" : "hind";
                case GOAT -> i<2 ? "hind" : "front";
                case HORSE -> (i<2 ? "hind" : "front")+(i%2);
                case TURTLE -> i<2 ? "hind" : i==2 ? "right" : "left";
                default -> "leg";
            };
            bind(part,joints.next());
        }
    }

    private void single(ModelPart root) {
        var body=child(root,"body");
        bind("body",root,body);
        switch (fit) {
            case CAMEL -> {
                bind("head",root,body,child(body,"head"));
                for (var leg:FEET) bind("leg",root,child(root,leg));
            }
            case RAVAGER -> {
                var neck=child(root,"neck");
                var head=child(neck,"head");
                bind("neck",root,neck);
                bind("head",root,neck,head);
                bind("horn",root,neck,head,child(head,"right_horn"));
                bind("horn",root,neck,head,child(head,"left_horn"));
                bind("rump",root,body);
                for (var leg:FEET) bind("leg",root,child(root,leg));
            }
            case SNIFFER -> {
                var bone=child(root,"bone");
                var trunk=child(bone,"body");
                bind("body",root,bone,trunk);
                bind("head",root,bone,trunk,child(trunk,"head"));
                for (var leg:FEET) bind("leg",root,bone,child(bone,leg));
                bind("leg",root,bone,child(bone,"right_mid_leg"));
                bind("leg",root,bone,child(bone,"left_mid_leg"));
            }
            case DOLPHIN -> {
                var tail=child(body,"tail");
                bind("head",root,body,child(body,"head"));
                bind("tail",root,body,tail);
                bind("fin",root,body,tail,child(tail,"tail_fin"));
            }
            case STRIDER -> {
                bind("leg",root,child(root,"right_leg"));
                bind("leg",root,child(root,"left_leg"));
            }
            case SPIDER -> {
                bind("head",root,child(root,"head"));
                bind("thorax",root,child(root,"body0"));
                bind("body",root,child(root,"body1"));
                for (var side:List.of("left","right")) {
                    for (var leg:List.of("hind_leg","middle_hind_leg","middle_front_leg","front_leg"))
                        bind(side,root,child(root,side+"_"+leg));
                }
            }
            default -> { }
        }
    }
}
