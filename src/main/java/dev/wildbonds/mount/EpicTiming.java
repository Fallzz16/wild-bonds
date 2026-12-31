package dev.wildbonds.mount;

/** World ticks from a server-accepted action. No accumulated frame deltas. */
public final class EpicTiming {
    private EpicTiming(){}
    public static int impact(String form){
        return switch(form){
            case "altaneiro" -> 14;
            case "inferocino" -> 16;
            case "bastiao" -> 19;
            case "ursabrasa" -> 26;
            case "glaciarca" -> FrostFrame.IMPACT;
            case "musgante" -> 22;
            case "eremita" -> 31;
            case "colosso","aracnogolem" -> 12;
            case "micelion" -> 17;
            case "abissal","coralume" -> 14;
            case "vigilia" -> 15;
            case "nevastro" -> 16;
            case "morte" -> 13;
            case "ferrabras" -> 11;
            default -> 8;
        };
    }
    public static float ease(float t,float a,float b){
        float x=Math.clamp((t-a)/(b-a),0,1);
        return x*x*(3-2*x);
    }
    public static float pulse(float t,float a,float b,float c){return ease(t,a,b)-ease(t,b,c);}
    public static float window(float t,float a,float b,float c,float d){return ease(t,a,b)-ease(t,c,d);}
    public static float turns(float t){
        // Smooth ramp, constant angular speed, eased braking. Exactly four revolutions.
        float x=Math.clamp(t,0,36);
        return (x<4?x*x/8:x>32?32-(36-x)*(36-x)/8:x-2)/8;
    }
}
