package dev.wildbonds.client;

import dev.wildbonds.persistence.Atlas;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import java.util.HashMap;

final class FieldTooltips {
    private FieldTooltips(){}
    static void register(){
        var hints=new HashMap<String,String>();
        String[] rows={
            "Use para registrar o Atlas. Depois abra com o atalho do Atlas.",
            "Aprenda a se aproximar, oferecer alimento e criar vínculos.",
            "Identifique espécies pela silhueta e pelos progenitores.",
            "Compare alelos, matizes e pelagens recessivas.",
            "Consulte pares, ingredientes e prazos antes da cruza.",
            "Descubra os controles de montaria e as habilidades.",
            "Relembre nascimentos, vínculos e mudanças de fase.",
            "Conheça os épicos marinhos e suas oferendas.",
            "Veja o espaço necessário para cada tipo de ninho.",
            "Use na criatura para abrir a ficha da espécie.",
            "Examine um companheiro para conferir seus genes.",
            "Escolha Localizar na ficha para seguir o último registro.",
            "Explore a árvore genealógica do companheiro.",
            "Anote planos de criação na ficha do animal.",
            "Use no ovo colocado para consultar a incubação.",
            "Confira o porte e o crescimento do animal.",
            "Agache e use com o volume na outra mão para guardar.",
            "Acesse favoritos. Botão direito na lista para marcar.",
            "Use no animal para ver retrato, genes e cuidados. Use no ovo para ver a incubação.",
            "Use para consultar receitas. Agache para fabricar."
        };
        for(int i=0;i<rows.length;i++)hints.put(Atlas.IDS[i],rows[i]);
        hints.put("blueprint_ninho","Use no piso para marcar o ninho terrestre. Agache e use para cancelar.");
        hints.put("prancheta_atualizada","Use para consultar todos os seus animais.");
        hints.put("egg_basket","Recolha um ovo. O tempo de incubação pausa na cesta.");
        hints.put("growth_band","Equipe no espaço da faixa de crescimento da montaria.");
        ItemTooltipCallback.EVENT.register((stack,ctx,type,tooltip)->{
            var id=Registries.ITEM.getId(stack.getItem());
            if(!id.getNamespace().equals("wildbonds"))return;
            if(stack.isOf(Atlas.LEDGER)){
                tooltip.add(Text.literal("Bancada • 4 obsidianas por canto").formatted(Formatting.GOLD));
                tooltip.add(Text.literal("Topo • redstone   |   Centro • papel").formatted(Formatting.GRAY));
                tooltip.add(Text.literal("15 diamantes de cada lado").formatted(Formatting.AQUA));
                tooltip.add(Text.literal("Base • 25 esmeraldas").formatted(Formatting.GREEN));
            }
            String hint=hints.get(id.getPath());
            if(hint==null)return;
            int split=hint.length()>42?hint.lastIndexOf(' ',42):-1;
            if(split>0)tooltip.add(Text.literal(hint.substring(0,split)).formatted(Formatting.GRAY));
            tooltip.add(Text.literal(hint.substring(split+1)).formatted(Formatting.GRAY));
        });
    }
}
