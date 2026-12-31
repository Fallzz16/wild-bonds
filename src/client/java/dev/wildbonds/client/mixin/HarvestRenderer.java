package dev.wildbonds.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import dev.wildbonds.client.CompanionAnimator;
import dev.wildbonds.client.CoatPreview;
import dev.wildbonds.client.GroundGait;
import org.joml.Matrix4f;
import dev.wildbonds.client.CompanionEyes;
import dev.wildbonds.client.MutationModels;
import dev.wildbonds.persistence.Mutation;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.IronGolemCrackFeatureRenderer;
import net.minecraft.client.render.entity.feature.IronGolemFlowerFeatureRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.render.VertexConsumer;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import dev.wildbonds.client.HarvestMotion;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
abstract class HarvestRenderer {
    @Shadow public abstract EntityModel<?> getModel();

    @Inject(method="render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
        at=@At("HEAD"),cancellable=true)
    private void wildbonds$inside(LivingEntity entity,float yaw,float delta,MatrixStack matrices,
            VertexConsumerProvider vertices,int light,CallbackInfo ci,@Share("origin") LocalRef<Matrix4f> origin) {
        if (entity instanceof MobEntity m && HarvestMotion.inside(m)) { ci.cancel(); return; }
        if (entity instanceof MobEntity m && GroundGait.supports(m))
            origin.set(new Matrix4f(matrices.peek().getPositionMatrix()));
        if (entity instanceof PlayerEntity && entity.getVehicle() instanceof IronGolemEntity golem
                && Mutation.of(golem)==Mutation.FERRABRAS
                && !dev.wildbonds.client.FerrabrasView.outside(entity,golem,delta)
                && !(net.minecraft.client.MinecraftClient.getInstance().currentScreen
                    instanceof net.minecraft.client.gui.screen.ingame.InventoryScreen)) ci.cancel();
    }

    @Inject(method="render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
        at=@At(value="INVOKE",target="Lnet/minecraft/client/render/entity/model/EntityModel;setAngles(Lnet/minecraft/entity/Entity;FFFFF)V",
            shift=At.Shift.AFTER))
    private void wildbonds$strike(LivingEntity entity,float yaw,float delta,MatrixStack matrices,
            VertexConsumerProvider vertices,int light,CallbackInfo ci,@Share("stroke") LocalRef<HarvestMotion.Pose> saved,
            @Share("origin") LocalRef<Matrix4f> origin) {
        if (entity instanceof MobEntity mob) CoatPreview.forEntity(mob).proportions(mob,matrices);
        if (entity instanceof MobEntity m) saved.set(CompanionAnimator.apply(m,getModel(),matrices,delta,origin.get()));
    }

    @WrapOperation(method="render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
        at=@At(value="INVOKE",target="Lnet/minecraft/client/render/entity/model/EntityModel;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;III)V"))
    private void wildbonds$form(EntityModel<?> model,MatrixStack matrices,VertexConsumer vertices,
            int light,int overlay,int color,Operation<Void> original,
            @Local(argsOnly=true) LivingEntity entity,@Local(argsOnly=true) VertexConsumerProvider buffers,
            @Local(argsOnly=true,ordinal=1) float delta) {
        if(entity instanceof MobEntity animal&&dev.wildbonds.persistence.Mutation.of(animal)!=null)dev.wildbonds.client.CourierBags.draw(animal,matrices,buffers,light,overlay,delta);
        if (entity instanceof MobEntity mob && MutationModels.draw(mob,model,matrices,buffers,light,overlay,delta)) return;
        if (entity instanceof MobEntity mob) {
            vertices=GroundGait.model(mob,model,vertices);
            var coat=CoatPreview.forEntity(mob);
            color=CoatPreview.multiply(color,coat.body());
            overlay=coat.overlay(overlay);
        }
        original.call(model,matrices,vertices,light,overlay,color);
        if(entity instanceof MobEntity animal&&dev.wildbonds.persistence.Mutation.of(animal)==null)dev.wildbonds.client.CourierBags.draw(animal,matrices,buffers,light,overlay,delta);
        if(entity instanceof MobEntity mob)CompanionEyes.draw(mob,model,matrices,buffers,delta,light,overlay);
    }

    // A camada vanilla de rachaduras e a flor usam as proporções do golem de ferro.
    @WrapWithCondition(method="render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
        at=@At(value="INVOKE",target="Lnet/minecraft/client/render/entity/feature/FeatureRenderer;render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/entity/Entity;FFFFFF)V"))
    private boolean wildbonds$golemLayer(FeatureRenderer<?,?> layer,MatrixStack s,VertexConsumerProvider buffers,
            int light,Entity entity,float swing,float speed,float delta,float tick,float yaw,float pitch) {
        var hybrid=Mutation.of(entity);
        if(hybrid!=null && hybrid.base!=net.minecraft.entity.EntityType.SPIDER
                && dev.wildbonds.persistence.Lineages.expanded(hybrid.id)!=null) return false;
        // Os híbridos já desenham estas partes nas articulações próprias.
        if (layer instanceof net.minecraft.client.render.entity.feature.HorseArmorFeatureRenderer
                && entity instanceof MobEntity mob && MutationModels.replaceHorseArmor(mob)) return false;
        if (layer instanceof net.minecraft.client.render.entity.feature.HorseMarkingFeatureRenderer
                && entity instanceof MobEntity mob && !mob.isBaby() && !mob.isInvisible()
                && Mutation.of(mob)!=null) return false;
        if((layer instanceof net.minecraft.client.render.entity.feature.SaddleFeatureRenderer
                || layer instanceof net.minecraft.client.render.entity.feature.MooshroomMushroomFeatureRenderer
                || layer instanceof net.minecraft.client.render.entity.feature.SheepWoolFeatureRenderer)
                && Mutation.of(entity)!=null) return false;
        return !(entity instanceof IronGolemEntity && (layer instanceof IronGolemCrackFeatureRenderer
            || layer instanceof IronGolemFlowerFeatureRenderer) && (hybrid==Mutation.FERRABRAS || hybrid==Mutation.NEVASTRO));
    }

    // O próximo animal usa a mesma instância de modelo, inclusive se for uma vaca comum.
    @Inject(method="render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
        at=@At("RETURN"))
    private void wildbonds$restore(LivingEntity entity,float yaw,float delta,MatrixStack matrices,
            VertexConsumerProvider vertices,int light,CallbackInfo ci,@Share("stroke") LocalRef<HarvestMotion.Pose> saved) {
        if (saved.get()!=null) saved.get().restore();
        dev.wildbonds.client.SleepLetters.after(entity,delta,matrices,vertices,light);
    }
}
