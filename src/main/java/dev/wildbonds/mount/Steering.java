package dev.wildbonds.mount;

/** Uma sessão por ocupação. O pacote nativo não inclui posição ou velocidade do veículo. */
public final class Steering {
    private long last=-1;
    private long jumpAfter;
    private float side, forward, throttle;
    private boolean held, requested;

    public void sample(long tick,float strafe,float ahead,boolean jump) {
        // A ordem vem da conexão TCP. No máximo uma amostra aplicada por tick do mundo.
        if(tick<=last || !Float.isFinite(strafe) || !Float.isFinite(ahead)
            || Math.abs(strafe)>1 || Math.abs(ahead)>1) return;
        last=tick;
        float length=Math.max(1f,(float)Math.hypot(strafe,ahead));
        side=strafe/length*.72f;
        forward=ahead/length*(ahead<0 ? .55f : 1);
        requested=jump && !held;
        held=jump;
    }

    public boolean fresh(long tick) {
        return last >= 0 && tick >= last && tick - last < 10;
    }

    public void advance(long tick) {
        if (!fresh(tick)) {
            side=forward=throttle=0;
            requested=held=false;
            return;
        }
        throttle=side==0 && forward==0 ? Math.max(0,throttle-.3f) : Math.min(1,throttle+.2f);
    }
    /** Consome uma borda de subida, sem aplicar a recarga de um salto no chão. */
    boolean takePress() {
        boolean press=requested;
        requested=false;
        return press;
    }
    public boolean takeJump(long tick,boolean grounded) {
        boolean fire=takePress() && grounded && tick>=jumpAfter;
        if(fire) jumpAfter=tick+10;
        return fire;
    }
    public boolean jumpHeld() { return held; }
    public float side(){ return side*throttle; }
    public float forward(){ return forward*throttle; }
}
