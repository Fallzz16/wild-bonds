package dev.wildbonds.client;

/** Medidas relativas ao esqueleto. Não alteram velocidade nem alcance da entidade. */
final class MotionStyle {
    enum GestureType {
        RUMINATE, BALANCE, FLICK, ROOT, BROW, SCENT, NESTLE, TOSS, SURVEY, TRACE,
        GUARD, LOCK, TUSK, SWAY, PROBE, CREST, PEEK
    }

    enum Anatomy {
        COW(1.00f,1.00f,.96f,.02f,GestureType.RUMINATE),
        MOOSHROOM(.96f,.95f,.94f,.03f,GestureType.BALANCE),
        SHEEP(1.09f,.95f,1.06f,.01f,GestureType.FLICK),
        PIG(1.16f,.91f,1.04f,.01f,GestureType.ROOT),
        GOAT(1.19f,.98f,1.25f,-.03f,GestureType.BROW),
        POLAR_BEAR(.84f,1.04f,.97f,.045f,GestureType.SCENT),
        PANDA(.89f,.92f,.93f,.04f,GestureType.NESTLE),
        HORSE(1.03f,1.07f,1.13f,-.02f,GestureType.TOSS),
        CAMEL(.86f,1.10f,.92f,.03f,GestureType.SURVEY),
        SNIFFER(.77f,.94f,.85f,.055f,GestureType.TRACE),
        RAVAGER(.79f,1.03f,.86f,.05f,GestureType.GUARD),
        IRON_GOLEM(.76f,.97f,.88f,.06f,GestureType.LOCK),
        HOGLIN(.95f,1.02f,1.01f,.035f,GestureType.TUSK),
        STRIDER(1.12f,1.04f,1.12f,-.01f,GestureType.SWAY),
        SPIDER(1.13f,.96f,1.10f,-.01f,GestureType.PROBE),
        DOLPHIN(1.08f,1.03f,1.07f,-.02f,GestureType.CREST),
        TURTLE(.81f,.90f,.83f,.06f,GestureType.PEEK),
        WOLF(1.12f,1.03f,1.08f,-.02f,GestureType.SCENT),
        CAT(1.17f,.94f,1.14f,-.02f,GestureType.PROBE),
        LLAMA(.96f,1.02f,1f,.02f,GestureType.SURVEY),
        DONKEY(.95f,.98f,.97f,.02f,GestureType.FLICK),
        MULE(.93f,1.02f,.98f,.025f,GestureType.BALANCE),
        TRADER_LLAMA(.94f,1.00f,.97f,.02f,GestureType.SURVEY),
        SKELETON_HORSE(.90f,1.04f,.95f,.015f,GestureType.LOCK),
        ZOMBIE_HORSE(.89f,.97f,.94f,.035f,GestureType.SWAY),
        ZOMBIE(.91f,.94f,.90f,.03f,GestureType.SWAY),
        BEE(1.23f,1f,1f,0f,GestureType.FLICK),
        BAT(1.18f,1f,1f,0f,GestureType.PROBE),
        PARROT(1.15f,1f,1f,0f,GestureType.TOSS),
        ALLAY(1.08f,1f,1f,0f,GestureType.SWAY),
        PHANTOM(.97f,1f,1f,0f,GestureType.CREST),
        GHAST(.72f,1f,1f,0f,GestureType.SURVEY),
        FOX(1.18f,.98f,1.15f,0,GestureType.SCENT), RABBIT(1.25f,.95f,1.21f,0,GestureType.FLICK),
        ARMADILLO(1.04f,.9f,1.04f,.03f,GestureType.PEEK), FROG(1.02f,.94f,1.23f,.04f,GestureType.PROBE),
        CHICKEN(1.23f,.9f,1.05f,0,GestureType.TOSS),
        CAVE_SPIDER(1.23f,.92f,1.13f,-.02f,GestureType.PROBE);

        final float tempo, span, lift, contact;
        final GestureType gesture;
        Anatomy(float tempo,float span,float lift,float contact,GestureType gesture) {
            this.tempo=tempo;
            this.span=span;
            this.lift=lift;
            this.contact=contact;
            this.gesture=gesture;
        }
        static Anatomy of(String name) {
            return switch(name) {
                case "cow" -> COW;
                case "mooshroom" -> MOOSHROOM;
                case "sheep" -> SHEEP;
                case "pig" -> PIG;
                case "goat" -> GOAT;
                case "polar_bear" -> POLAR_BEAR;
                case "panda" -> PANDA;
                case "horse" -> HORSE;
                case "camel" -> CAMEL;
                case "sniffer" -> SNIFFER;
                case "ravager" -> RAVAGER;
                case "iron_golem" -> IRON_GOLEM;
                case "hoglin" -> HOGLIN;
                case "strider" -> STRIDER;
                case "spider" -> SPIDER;
                case "dolphin" -> DOLPHIN;
                case "turtle" -> TURTLE;
                case "wolf" -> WOLF;
                case "cat","ocelot" -> CAT;
                case "fox" -> FOX;
                case "rabbit" -> RABBIT;
                case "chicken" -> CHICKEN;
                case "armadillo" -> ARMADILLO;
                case "frog" -> FROG;
                case "llama" -> LLAMA;
                case "donkey" -> DONKEY;
                case "mule" -> MULE;
                case "trader_llama" -> TRADER_LLAMA;
                case "skeleton_horse" -> SKELETON_HORSE;
                case "zombie_horse" -> ZOMBIE_HORSE;
                case "zombie" -> ZOMBIE;
                case "bee" -> BEE;
                case "bat" -> BAT;
                case "parrot" -> PARROT;
                case "allay" -> ALLAY;
                case "phantom" -> PHANTOM;
                case "ghast" -> GHAST;
                case "cave_spider" -> CAVE_SPIDER;
                default -> COW;
            };
        }
    }

    final float tempo,swimTempo,span,lift,contact,gain;
    final Anatomy base;
    final GestureType gesture;
    final boolean young,natural,hybrid;
    final String form;

    MotionStyle(Anatomy body,Anatomy accent,String id,boolean natural,boolean young) {
        this.young=young;
        this.natural=natural;
        this.form=id;
        this.hybrid=id!=null && !id.equals("ferrabras");
        base=body;
        gesture=accent.gesture;
        tempo=(.65f*body.tempo+.35f*accent.tempo)*(natural?1.09f:1)*(young?1.22f:1);
        // Ajustar a velocidade antes de fechar o ciclo evita um salto na volta a zero.
        swimTempo=tempo*switch (id==null?"":id) {
            case "mosassauro" -> .78f;
            case "cacharonte" -> .54f;
            case "aracnolula" -> .94f;
            case "rasgamar" -> 1.12f;
            case "nautilarca" -> .68f;
            default -> 1f;
        };
        span=(.6f*body.span+.4f*accent.span)*(young?.89f:1);
        lift=(.55f*body.lift+.45f*accent.lift)*(young?1.28f:1);
        contact=.62f*body.contact+.38f*accent.contact-(young?.018f:0);
        gain=(natural?.66f:1)*(young?1.13f:1);
    }

    static float ease(float x) {
        x=Math.clamp(x,0,1);
        return x*x*(3-2*x);
    }

    /** Passo a quatro tempos, trote e, para cavalos, galope com uma mão de frente. */
    double offset(boolean front,boolean left,double run,boolean leadLeft) {
        double trot=(left?.5:0)-(front?.25*(1+run):0);
        if(base!=Anatomy.HORSE && base!=Anatomy.SKELETON_HORSE && base!=Anatomy.ZOMBIE_HORSE)
            return trot;
        double gallop=(front?-.45:0)+(left?(leadLeft?.85:.15):0);
        // Escolher o representante periódico mais próximo do trote, sem inverter a fase.
        return trot+(gallop-trot)*ease((float)((run-.48)/.52));
    }

    // Curvas curtas de cabeça. O segundo impulso dos filhotes volta antes de acomodar.
    static final class Accent {
        float pitch,yaw,roll,stretch;
        void sample(MotionStyle style,float u,float side,float strength) {
            pitch=yaw=roll=stretch=0;
            if(strength<=0 || u<=0 || u>=1)return;
            float a=lobe(u,.29f,.29f), b=lobe(u,.63f,.37f);
            float wave=(float)Math.sin(u*Math.PI*4)*lobe(u,.5f,.5f);
            float hold=ease(u/.28f)*ease((1-u)/.3f);
            switch(style.gesture) {
                case RUMINATE -> { pitch=5*a+4*b; yaw=4*hold; roll=3*wave; }
                case BALANCE -> { roll=8*hold-3*b; yaw=6*a-5*b; }
                case FLICK -> { yaw=7*wave; roll=-5*a+5*b; pitch=-3*hold; }
                case ROOT -> { pitch=10*a+7*b; yaw=6*(a-b); stretch=.34f*hold; }
                case BROW -> { pitch=-5*a+11*b; roll=4*a; stretch=.27f*b; }
                case SCENT -> { pitch=-9*hold; yaw=11*b-4*a; }
                case NESTLE -> { pitch=6*hold; roll=9*b; yaw=-4*a; }
                case TOSS -> { pitch=4*a-10*b; yaw=5*wave; roll=-4*b; }
                case SURVEY -> { pitch=-5*a; yaw=14*hold-6*b; roll=-3*a; }
                case TRACE -> { pitch=7*hold; yaw=11*(a-b); stretch=.4f*b; }
                case GUARD -> { pitch=8*hold; yaw=-4*b; roll=-3*a; }
                case LOCK -> { yaw=hold*(5+6*ease((u-.39f)/.13f)); pitch=4*b; }
                case TUSK -> { pitch=9*a-6*b; yaw=10*b; roll=5*(a-b); }
                case SWAY -> { roll=7*(a-b); yaw=5*wave; pitch=-5*b; }
                case PROBE -> { yaw=10*a-8*b; pitch=5*wave; stretch=.3f*a; }
                case CREST -> { pitch=-7*a+6*b; roll=6*hold; }
                case PEEK -> { stretch=-.57f*a+.38f*b; yaw=9*b; pitch=6*a; }
            }
            if(style.young) {
                float peek=lobe(u,.19f,.19f)-.74f*lobe(u,.48f,.17f);
                roll+=8*peek;
                pitch-=5*peek;
                yaw+=6*b;
                stretch+=.27f*b;
            }
            float k=strength*style.gain;
            stretch*=k;
            k*=(float)Math.PI/180;
            pitch*=k;
            yaw*=side*k;
            roll*=side*k;
        }
        private static float lobe(float u,float peak,float width) {
            return ease(1-Math.abs(u-peak)/width);
        }
    }
}
