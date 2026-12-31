package dev.wildbonds.persistence;

/** Preços da próxima sessão e intervalo até a seguinte, em ticks do servidor. */
final class Training {
    private Training() {}
    static int portions(String species,int current) {
        if(current<1 || current>=5) return 0;
        return switch(species) {
            case "ghast","phantom","sniffer","iron_golem","ravager","spider","hoglin","strider" -> (current+1)/2;
            default -> current;
        };
    }
    static int waitAfter(int attained,boolean hybrid) {
        int seconds=switch(attained) {
            case 2 -> 60;
            case 3 -> 150;
            case 4 -> 270;
            default -> 0;
        };
        return seconds*(hybrid?30:20);
    }
}
