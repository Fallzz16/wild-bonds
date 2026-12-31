package dev.wildbonds.persistence;

/** A escala física depende da linhagem. A progressão das habilidades continua em cinco etapas. */
public enum GrowthCurve {
    NORMAL(1f,1.1f,1.2f,1.35f,1.5f),
    MUTANT(1f,1.25f,1.5f,2f,2.5f);

    private final float[] sizes;
    GrowthCurve(float... sizes) { this.sizes=sizes; }

    public float size(int level) {
        return sizes[Math.clamp(level,1,sizes.length)-1];
    }

    // O atributo é sincronizado pelo servidor. Um crescimento adiado mantém a etapa anterior.
    public int stage(float scale) {
        for (int i=sizes.length-1;i>0;i--) if (scale>=sizes[i]-.00001f) return i+1;
        return 1;
    }

    public String label(int level) { return format(size(level)); }

    static String format(float scale) {
        var value=Float.toString(scale);
        if (value.endsWith(".0")) value=value.substring(0,value.length()-2);
        return value.replace('.',',')+"×";
    }
}
