package dev.wildbonds.network;

import net.fabricmc.fabric.api.networking.v1.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.*;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.registry.*;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.world.World;
import java.util.List;

/** O livro só solicita a leitura local. Nenhum tempo ou estado da criação muda ao ler. */
public record Handbook() implements CustomPayload {
    public static final Id<Handbook> ID=new Id<>(Identifier.of("wildbonds","open_handbook"));
    public static final PacketCodec<RegistryByteBuf,Handbook> CODEC=PacketCodec.unit(new Handbook());
    @Override public Id<Handbook> getId(){return ID;}

    public static final Item BOOK=new Item(new Item.Settings().maxCount(1)){
        @Override public TypedActionResult<ItemStack> use(World world,PlayerEntity player,Hand hand){
            if(player instanceof ServerPlayerEntity p) ServerPlayNetworking.send(p,new Handbook());
            return TypedActionResult.success(player.getStackInHand(hand),world.isClient);
        }
        @Override public void appendTooltip(ItemStack stack,TooltipContext context,List<Text> tooltip,TooltipType type){
            tooltip.add(Text.translatable("item.wildbonds.guia_criador.hint").formatted(Formatting.GRAY));
        }
    };
    public static void register(){
        Registry.register(Registries.ITEM,Identifier.of("wildbonds","guia_criador"),BOOK);

        PayloadTypeRegistry.playS2C().register(ID,CODEC);
    }
}
