package dev.wildbonds.persistence;

public record PowerScale(int level,float strength,int cooldown) {
    public static PowerScale at(int level) {
        return switch(level) {
            case 1 -> new PowerScale(1,.5f,1200);
            case 2 -> new PowerScale(2,.65f,1000);
            case 3 -> new PowerScale(3,.8f,800);
            case 4 -> new PowerScale(4,.85f,720);
            case 5 -> new PowerScale(5,.95f,600);
            default -> throw new IllegalArgumentException("Afinidade inválida");
        };
    }
    public int cooldown(String form) {
        int extraSeconds=switch(form) {
            case "rasgamar" -> 30;
            case "aracnolula","ferrabras" -> 20;
            case "bastiao","glaciarca","colosso" -> 10;
            case "mosassauro","cacharonte","cabranha" -> -5;
            default -> 0;
        };
        return cooldown+extraSeconds*20;
    }
    static long firstTick(long start,long now,boolean released) {
        return Math.max(start+8,released ? now+1 : now);
    }
    int radius() { return 3+level; }
    float charge(long ticks) { return strength*(.45f+.55f*Math.clamp(ticks,0,24)/24f); }
    int duration(String id,boolean storm) {
        if ("rasgamar".equals(id)) return SeaHunt.BOOST;
        if ("aracnolula".equals(id)) return SeaHunt.THROW+SeaHunt.WAVE+8;
        int base=switch(id) {
            case "bastiao","abissal","glaciarca" -> 120;
            case "inferocino","micelion","coralume" -> 160;
            case "altaneiro" -> storm?240:160;
            case "ferrabras" -> 240;
            case "colosso" -> 44;
            case "cabranha","aracnogolem" -> 27;
            case "mosassauro","cacharonte" -> 50;
            default -> 16;
        };
        return Math.round(base*strength);
    }
}
