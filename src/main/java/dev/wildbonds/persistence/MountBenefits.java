package dev.wildbonds.persistence;

/** Os valores de coleta e recarga também alimentam a ficha do animal. */
public final class MountBenefits {
    private MountBenefits() {}

    static int units(int level,double ceiling) {
        if(level<1 || ceiling<=1) return 40;
        int tenths=switch(level) { case 1 -> 0; case 2 -> 4; case 3 -> 8; case 4 -> 12; default -> 16; };
        return 40+(int)Math.round(2*tenths*(ceiling-1));
    }

    public static int cooldown(String species,int level) {
        return switch(species) {
            case "bat" -> 1000;
            case "bee" -> 420-24*level;
            case "parrot","allay" -> 300-20*level;
            case "phantom" -> 380-20*level;
            case "ghast" -> 660-36*level;
            default -> 0;
        };
    }

    static int webTicks(int level) { return 22+6*level; }
    static int webDelay(int level) { return 150-8*level; }
    static int clawDelay(int level) { return 46-3*level; }
    static int headbuttDelay(int level) { return 80-6*level; }
    private static String factor(int level,double max) {
        return GrowthCurve.format(units(level,max)/40f);
    }

    public static String describe(String id,int level) {
        String common=factor(level,1.5);
        String result=switch(id) {
            case "cow" -> "Sementes "+common;
            case "mooshroom" -> "Sementes "+common+" • cogumelos 1×";
            case "iron_golem" -> "Pedregulho "+factor(level,2.5)+" • área "+common;
            case "ravager" -> "Pedregulho "+common+" • madeira 1×"+" • até "+(1+level)+" minérios sem bônus";
            case "sheep" -> "Lã "+factor(level,2)+" • lavoura em até "+(3+level)+" blocos";
            case "panda" -> "Bambu 1× • frutas "+common;
            case "pig" -> "Cenoura e batata "+factor(level,1.25)+" • demais colheitas "+common;
            case "camel" -> "Areia e cascalho 1× • sílex "+common;
            case "hoglin" -> "Netherrack 1× • até "+(1+level)+" quartzos sem bônus";
            case "polar_bear" -> "Caça "+factor(level,1.5)+" • golpe de "+(5+level)+" de dano a cada "+seconds(clawDelay(level));
            case "spider" -> "Teia de "+(12+2*level)+" blocos por "+seconds(webTicks(level))+" a cada "+seconds(webDelay(level));
            case "goat" -> "Cabeçada a cada "+seconds(headbuttDelay(level));
            case "dolphin" -> "Arrancada de "+seconds(14+2*level)+" a cada "+seconds(120-6*level);
            case "sniffer" -> "Farejo a cada "+seconds(500-40*level);
            case "horse" -> "Galope até +"+(10+5*level)+"% • em caminhos +"+(25+5*level)+"%";
            case "strider" -> "Velocidade na lava até +"+(10+5*level)+"%";
            case "turtle" -> "Ar renovado e visão noturna ao mergulhar";
            case "parrot","allay" -> "Busca em até "+(10+3*level)+" blocos";
            case "bat" -> "Visão noturna por "+seconds(20*(20+4*level));
            case "ghast" -> "Resistência ao fogo por "+seconds(20*(4+level));
            case "bee" -> "Até "+(level+1)+" plantas por passagem";
            case "phantom" -> "Impulso por "+seconds(16+4*level);
            default -> "";
        };
        if(id.equals("horse") || id.equals("turtle") || id.equals("strider"))
            return result+" • ação de "+(2+level/2+(id.equals("strider")?3:0))+" s a cada "+(24-level)+" s";
        if(id.equals("cow") || id.equals("mooshroom")) return result+" a cada "+seconds(220-12*level);
        result+=switch(id) {
            case "iron_golem","ravager","hoglin","camel","panda","pig","mooshroom" ->
                " • "+dev.wildbonds.mount.HarvestPose.blows(level)+" golpes para quebrar";
            default -> "";
        };
        int delay=cooldown(id,level);
        return delay==0 ? result : result+" • recarga "+seconds(delay);
    }

    private static String seconds(int ticks) {
        return java.math.BigDecimal.valueOf(ticks*5L,2).stripTrailingZeros().toPlainString().replace('.',',')+" s";
    }
}