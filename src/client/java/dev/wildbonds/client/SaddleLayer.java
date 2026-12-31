package dev.wildbonds.client;

import dev.wildbonds.persistence.SharedRide;

import dev.wildbonds.client.mixin.AnimalParts;
import dev.wildbonds.persistence.MountArmor;
import dev.wildbonds.mount.GroundSeat;
import dev.wildbonds.mount.WallPose;
import dev.wildbonds.mount.SpiderSilk;
import dev.wildbonds.persistence.GroundMounts;
import net.fabricmc.fabric.api.client.rendering.v1.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.entity.passive.PandaEntity;
import net.minecraft.entity.passive.SnifferEntity;
import net.minecraft.text.Text;

/** Manta de lã, couro com costura, arções e fivelas. Nenhuma textura extraída do jogo. */
final class SaddleLayer<T extends LivingEntity,M extends EntityModel<T>> extends FeatureRenderer<T,M> {
    private final GroundSeat seat;
    private final ModelPart saddle;

    private SaddleLayer(LivingEntityRenderer<T,M> renderer,GroundSeat seat) {
        super(renderer);
        this.seat=seat;
        saddle=SaddleModel.create(seat);
    }

    private static <T extends LivingEntity,M extends EntityModel<T>> void attach(
            LivingEntityRenderer<T,M> renderer,GroundSeat seat,
            LivingEntityFeatureRendererRegistrationCallback.RegistrationHelper helper) {
        helper.register(new SaddleLayer<>(renderer,seat));
    }
    static void register() {
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type,renderer,helper,context)->{
            GroundSeat seat=GroundSeat.forType(type);
            if(seat!=null) attach(renderer,seat,helper);
        });
        HudRenderCallback.EVENT.register((draw,tick)->{
            var c=MinecraftClient.getInstance();
            if(c.options.hudHidden || c.player==null || c.currentScreen!=null
                    || !(c.player.getVehicle() instanceof MobEntity m) || !GroundMounts.saddled(m)
            || FerrabrasView.piloting(c.player,m)) return;
            var wall = WallPose.get(m);
            GroundSeat seat = dev.wildbonds.persistence.Mutation.walking(m)?GroundSeat.SPIDER:GroundSeat.forType(m.getType());
            Text keys;
            boolean tethered = seat==GroundSeat.SPIDER && SpiderSilk.anchor(m)!=null;
            if (SharedRide.guest(m,c.player)) {
                keys=Text.translatable("wildbonds.ride.passenger",c.options.sneakKey.getBoundKeyLocalizedText());
            } else if (tethered) {
                keys = Text.translatable("wildbonds.climb.line", c.options.jumpKey.getBoundKeyLocalizedText(),
                    DiveKey.label(),c.options.forwardKey.getBoundKeyLocalizedText(),c.options.leftKey.getBoundKeyLocalizedText(),
                    c.options.backKey.getBoundKeyLocalizedText(),c.options.rightKey.getBoundKeyLocalizedText());
            } else if (wall != null) {
                keys = Text.translatable("wildbonds.climb.free", c.options.forwardKey.getBoundKeyLocalizedText(),
                    c.options.jumpKey.getBoundKeyLocalizedText(), WallView.key());
            } else if (seat == GroundSeat.DOLPHIN) {
                keys = Text.translatable("wildbonds.dolphin.keys",
                    c.options.forwardKey.getBoundKeyLocalizedText(), c.options.backKey.getBoundKeyLocalizedText(),
                    c.options.leftKey.getBoundKeyLocalizedText(), c.options.rightKey.getBoundKeyLocalizedText(),
                    WallView.key(), c.options.sneakKey.getBoundKeyLocalizedText());
            } else if (seat == GroundSeat.TURTLE && m.isTouchingWater()) {
                keys = Text.translatable("wildbonds.ride.swim",
                    c.options.jumpKey.getBoundKeyLocalizedText(), DiveKey.label(),
                    c.options.sneakKey.getBoundKeyLocalizedText());
            } else {
                keys = Text.translatable("wildbonds.ride.keys",
                    c.options.jumpKey.getBoundKeyLocalizedText(), c.options.sneakKey.getBoundKeyLocalizedText());
            }
            int width=c.textRenderer.getWidth(keys);
            int left=(draw.getScaledWindowWidth()-width)/2;
            if (left < 5 && !tethered && wall != null) {
                keys = Text.translatable("wildbonds.climb.compact", c.options.jumpKey.getBoundKeyLocalizedText(), WallView.key());
                width = c.textRenderer.getWidth(keys);
                left = (draw.getScaledWindowWidth() - width) / 2;
            }
            if (left < 5 && seat == GroundSeat.DOLPHIN) {
                keys = Text.translatable("wildbonds.dolphin.short",
                    c.options.leftKey.getBoundKeyLocalizedText(), c.options.rightKey.getBoundKeyLocalizedText(),
                    WallView.key(), c.options.sneakKey.getBoundKeyLocalizedText());
                width = c.textRenderer.getWidth(keys);
                left = (draw.getScaledWindowWidth() - width) / 2;
            }
            if(left<5) return;
            int y=MountKeys.hintY(draw,false);
            draw.fill(left-5,y-3,left+width+5,y+11,0xa010191a);
            draw.drawTextWithShadow(c.textRenderer,keys,left,y,0xfff5dc9f);
        });
    }

    @Override public void render(MatrixStack matrices,VertexConsumerProvider buffers,int light,T entity,
            float limbAngle,float limbDistance,float delta,float time,float yaw,float pitch) {
        if(!(entity instanceof MobEntity m) || m.isInvisible() || m.isBaby() || !GroundMounts.saddled(m)
            || MutationModels.customEquipment(m)
            || m instanceof SpiderEntity spider && WallGait.mutant(spider)
            || m instanceof PandaEntity panda && !panda.isIdle()
            || m instanceof SnifferEntity sniffer && sniffer.isDiggingOrSearching()) return;
        matrices.push();
        float width = switch (seat) {
            case COW, MOOSHROOM -> 1.02f;
            case SHEEP -> .94f;
            case GOAT -> .78f;
            case POLAR_BEAR -> 1.21f;
            case TURTLE -> 1.32f;
            case DOLPHIN, AIR -> .75f;
            case PANDA, HOGLIN -> 1.29f;
            case SPIDER -> .85f;
            case RAVAGER -> 1.18f;
            case SNIFFER -> 1.68f;
            case IRON_GOLEM -> .69f;
        };
        float y=1.5f-m.getHeight()/m.getScale()*seat.height;
        if (seat==GroundSeat.POLAR_BEAR && MountArmor.equipped(m)!=null && getContextModel() instanceof AnimalParts parts) {
            var joints=parts.wildbonds$body().iterator();
            if (joints.hasNext()) {
                BearArmorLayer.align(matrices,joints.next());
                y=1.5f-m.getType().getHeight()*seat.height;
            }
        }
        float depth = switch (seat) {
            case SPIDER -> .84f;
            case IRON_GOLEM -> .72f;
            case SNIFFER, TURTLE -> 1.28f;
            case DOLPHIN -> .71f;
            default -> 1f;
        };
        float z = seat.left != 0 || seat.forward != 0 ? -seat.forward : (seat == GroundSeat.SPIDER ? .09f : .035f);
        var pair=dev.wildbonds.mount.SeatDefinition.Pair.of(m);
        if (pair!=null) {
            matrices.push();
            matrices.translate(pair.second.left(),y,-pair.second.forward());
            if (seat==GroundSeat.SNIFFER) depth=1.12f;
            matrices.scale(width*.92f,seat==GroundSeat.IRON_GOLEM?.62f:.83f,depth);
            saddle.render(matrices,buffers.getBuffer(RenderLayer.getEntityCutoutNoCull(SaddleModel.TEXTURE)),
                light,OverlayTexture.DEFAULT_UV);
            matrices.pop();
            matrices.translate(pair.first.left(),y,-pair.first.forward());
        } else matrices.translate(seat.left,y,z);
        float thickness = switch (seat) {
            case SPIDER, IRON_GOLEM, DOLPHIN, TURTLE -> .62f;
            case SHEEP, GOAT -> .78f;
            case COW, MOOSHROOM -> .9f;
            default -> 1f;
        };
        matrices.scale(width, thickness, depth);
        saddle.render(matrices,buffers.getBuffer(RenderLayer.getEntityCutoutNoCull(SaddleModel.TEXTURE)),light,OverlayTexture.DEFAULT_UV);
        matrices.pop();
    }
}
