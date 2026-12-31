package dev.wildbonds.persistence;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.wildbonds.mount.GroundSeat;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import java.util.UUID;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.Saddleable;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AbstractHorseEntity;
import net.minecraft.entity.passive.IronGolemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

import static net.minecraft.server.command.CommandManager.*;

final class TestSpawns {
    private static final List<String> TYPES = Stream.concat(Stream.of("cow", "spider", IronSpider.ID, "panda", "hoglin",
        "pig", "strider", "horse", "dolphin", "iron_golem", "zombie", "ravager", "sniffer", "camel",
        "mooshroom", "sheep", "goat", "polar_bear", "turtle","bat","bee","parrot","wolf","cat","fox","rabbit","chicken","armadillo","llama","ocelot","frog","cave_spider","allay","phantom","ghast"),
        Stream.concat(Arrays.stream(Mutation.values()).map(m -> m.id),
            Lineages.VARIANTS.stream().map(Lineages.Variant::natural))).toList();

    static LiteralArgumentBuilder<ServerCommandSource> command() {
        return literal("teste").requires(source -> source.hasPermissionLevel(2))
            .then(literal("gerar").then(argument("especie", StringArgumentType.word())
                .suggests((context, builder) -> CommandSource.suggestMatching(TYPES, builder))
                .then(argument("domado", BoolArgumentType.bool())
                    .then(argument("sela", BoolArgumentType.bool())
                        .then(argument("afinidade", IntegerArgumentType.integer(0, GroundSeat.MAX_TRAINING))
                            .executes(context -> spawn(context.getSource().getPlayerOrThrow(),
                                StringArgumentType.getString(context, "especie"),
                                BoolArgumentType.getBool(context, "domado"),
                                BoolArgumentType.getBool(context, "sela"),
                                IntegerArgumentType.getInteger(context, "afinidade"))))))));
    }

    private static int spawn(ServerPlayerEntity player, String species, boolean bonded, boolean saddled, int level) {
        var source = player.getCommandSource();
        if (!TYPES.contains(species)) return error(source, "species");
        if (bonded != (level > 0)) return error(source, "level");
        var world = player.getServerWorld();
        boolean mutant=species.equals(IronSpider.ID);
        var natural=Lineages.VARIANTS.stream().filter(v->v.natural().equals(species)).findFirst().orElse(null);
        var form = Mutation.byId(natural==null?species:natural.epic());
        EntityType<?> type = form != null ? form.base : Registries.ENTITY_TYPE.get(Identifier.ofVanilla(mutant ? "spider" : species));
        if (!(type.create(world) instanceof MobEntity mob)) return error(source, "space");
        if (mob instanceof IronGolemEntity golem) golem.setPlayerCreated(true);
        var seat = GroundSeat.forType(type);
        if (saddled && seat == null && !(mob instanceof Saddleable)) return error(source, "saddle");
        var direction = player.getHorizontalFacing().getVector();
        var epic = MarineEpic.byId(species);
        double distance = epic != null ? 6 : type == EntityType.GHAST ? 7 : 3;
        var pos = player.getPos().add(direction.getX()*distance, 0, direction.getZ()*distance);
        mob.refreshPositionAndAngles(pos.x, pos.y, pos.z, player.getYaw(), 0);
        if (form != null) form.mark(mob);
        if(natural!=null){
            var data=new net.minecraft.nbt.NbtCompound();
            data.putBoolean("natural",true);
            Family.sync(mob,data);
            Nursery.size(mob,1);
            mob.setCustomName(Text.translatable("entity.wildbonds."+species));
        }
        if (mutant) IronSpider.mark(mob);
        if(bonded && saddled && FlightGear.small(mob))mob.setAttached(FlightGear.WORN,new ItemStack(FlightGear.BAND));
        if (bonded && !BondGrowth.prepareSpawn(mob,level)) return error(source,"space");
        var box = mob.getBoundingBox();
        if (!world.isRegionLoaded(BlockPos.ofFloored(box.minX, box.minY, box.minZ),
                BlockPos.ofFloored(box.maxX, box.maxY, box.maxZ))
            || !world.getWorldBorder().contains(box) || !world.isSpaceEmpty(mob, box))
            return error(source, "space");
        if (seat == GroundSeat.DOLPHIN && form!=Mutation.ABISSAL && (saddled || epic != null) && !world.getFluidState(mob.getBlockPos()).isIn(FluidTags.WATER))
            return error(source, "dolphin_water");

        var index = WorldBondIndex.of(world);
        var owner = player.getUuid();
        int limit = Bonds.rules.limitFor(owner);
        if (bonded && (!index.free(mob.getUuid()) || index.count(owner) >= limit)) return error(source, "limit");
        if (bonded && mob instanceof AbstractHorseEntity horse) {
            horse.setTame(true);
            horse.setOwnerUuid(owner);
        }
        if (bonded) Family.nativeBond(mob,owner);
        if (saddled && seat == null) {
            var vanilla = (Saddleable) mob;
            if (!vanilla.canBeSaddled()) return error(source, "native_saddle");
            vanilla.saddle(new ItemStack(Items.SADDLE), null);
        }
        if (!world.spawnEntity(mob)) return error(source, "space");
        if (bonded) {
            var record = new BondRecord(1, UUID.randomUUID(), owner, 1);
            if (!index.create(mob, record, limit)) {
                mob.discard();
                return error(source, "limit");
            }
            mob.setAttached(AttachmentStorage.RECORD, record);
            mob.setAttached(Bonds.PROGRESS, new Progress(1, level, List.of()));
            Bonds.protect(mob);
        }
        if (saddled && seat != null) {
            mob.setAttached(GroundMounts.SADDLE, new ItemStack(Items.SADDLE));
            GroundMounts.loaded(mob);
        }
        source.sendFeedback(() -> Text.translatable("wildbonds.test.spawned", mob.getDisplayName(), level), true);
        return 1;
    }

    private static int error(ServerCommandSource source, String reason) {
        source.sendError(Text.translatable("wildbonds.test." + reason));
        return 0;
    }
}
