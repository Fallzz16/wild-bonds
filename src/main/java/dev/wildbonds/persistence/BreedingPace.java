package dev.wildbonds.persistence;

import dev.wildbonds.core.WildBonds;
import java.nio.file.*;
import java.io.*;
import java.util.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.text.*;

/** Server choices are sampled when a new egg is conceived. Existing timers count down unchanged. */
public enum BreedingPace {
    TRANQUILO(60,60,25), PADRAO(85,80,15), DESAFIO(125,125,7), CLASSICO(100,100,10);

    public final int gestation,incubation,perThousand;
    BreedingPace(int g,int i,int r){gestation=g;incubation=i;perThousand=r;}
    private static BreedingPace current=PADRAO;
    private static boolean names=true;
    static BreedingPace server(){return current;}
    static void load(Path dir){
        var file=dir.resolve("wildbonds-criacao.properties");
        current=PADRAO;names=true;
        try{
            if(Files.notExists(file)) Files.writeString(file,
                "# TRANQUILO, PADRAO, DESAFIO, CLASSICO\nperfil=PADRAO\nnomes=true\n",StandardOpenOption.CREATE_NEW);
            var props=new Properties();
            try(var reader=Files.newBufferedReader(file)){props.load(reader);}
            var pace=valueOf(props.getProperty("perfil","PADRAO").trim().toUpperCase(Locale.ROOT));
            var auto=props.getProperty("nomes","true").trim();
            if(!auto.equalsIgnoreCase("true")&&!auto.equalsIgnoreCase("false"))throw new IllegalArgumentException("nomes");
            current=pace;names=Boolean.parseBoolean(auto);
        }catch(IOException|IllegalArgumentException ex){
            WildBonds.LOG.warn("Configuração de criação inválida em {}. Usando PADRAO.",file,ex);
        }
    }
    public int lay(int days){return ticks(days,gestation);}
    public int hatch(int days){return ticks(days,incubation);}
    private int ticks(int days,int percent){
        // Standard keeps the familiar one-day minimum for short lineages.
        return (this==PADRAO && days==1)?Lineages.DAY:days*Lineages.DAY*percent/100;
    }
    public static String days(int ticks){
        return java.math.BigDecimal.valueOf(ticks*100L/Lineages.DAY,2).stripTrailingZeros().toPlainString().replace('.',',');
    }
    public String rate(){return java.math.BigDecimal.valueOf(perThousand,1).stripTrailingZeros().toPlainString().replace('.',',')+"%";}
    private static final String[] NAMES=("Brisa Bento Lume Faísca Cedro Chuva Tico Gaia Nori Pingo Trovão Aurora Caju Flora Nimbo Duna "+
        "Trevo Manga Jasmim Jade Sombra Mel Pinhão Garoa Maré Íris Orion Tâmara Zeca Sol Cacau Pitanga Pipoca Vento Amora Névoa "+
        "Tília Jatobá Fubá Castanha Bambu Rubi Tupi Juba Estrela Joca Frida Cora Riacho Cobre Salvia Lua Cajuína Rio Nuvem Tito").split(" ");
    static String name(UUID id){return NAMES[Math.floorMod(id.hashCode(),NAMES.length)];}
    static void nameNew(MobEntity m,UUID id){
        if(!names)return;
        var old=m.getCustomName();
        if(old!=null && !(old.getContent() instanceof TranslatableTextContent tr
            && tr.getKey().startsWith("entity.wildbonds.") && old.getSiblings().isEmpty()))return;
        m.setCustomName(Text.literal(name(id)));
    }
}
