package dev.wildbonds.persistence;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

enum FieldTips {
    OFFER("Doma", "Agache e clique com a mão vazia para consultar a dieta. Ofereça a quantidade indicada de uma vez."),
    TRAIN("Afinidade", "Agache com o alimento de treino para melhorar o vínculo. Mire no animal e use /vinculos ficha para comparar os níveis."),
    BAND("Primeiro voo", "Agache de mão vazia para abrir o equipamento. Coloque a faixa no centro e deixe espaço para crescer. Morcegos exigem afinidade 5."),
    PAIR("Cruza", "Em pé, ofereça uma porção a cada adulto de sexo oposto, a até 8 blocos. Repita no primeiro para cancelar a espera. Deixe a passagem livre até o encontro."),
    EGG("Incubação", "Recolha o ovo com a cesta e instale no centro do ninho. Deixe a mãe livre a até 6 blocos. Clique de mão vazia no ovo para consultar o progresso."),
    BABY("Colo", "Clique de mão vazia no seu filhote. Um dia inteiro no colo adianta 5 minutos. Agache e interaja com o chão para soltar.");

    private static final AttachmentType<Integer> READ=AttachmentRegistry.<Integer>builder()
        .persistent(Codec.INT).copyOnDeath().buildAndRegister(Identifier.of("wildbonds","field_tips"));
    private final String title,description;

    FieldTips(String title,String description) {
        this.title=title;
        this.description=description;
    }

    static void register() {}

    private void show(PlayerEntity player) {
        player.sendMessage(Text.literal(title+" • ").formatted(Formatting.GOLD)
            .append(Text.literal(description).formatted(Formatting.WHITE)),false);
    }

    void once(PlayerEntity player) {
        int bit=1<<ordinal();
        int read=player.getAttachedOrElse(READ,0);
        if((read&bit)!=0) return;
        player.setAttached(READ,read|bit);
        show(player);
    }

    static int replay(PlayerEntity player) {
        for(var tip:values()) tip.show(player);
        return 1;
    }
}
