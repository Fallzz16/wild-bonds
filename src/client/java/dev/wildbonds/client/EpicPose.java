package dev.wildbonds.client;

import dev.wildbonds.persistence.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.*;
import java.util.WeakHashMap;
import static dev.wildbonds.mount.EpicTiming.*;
import static net.minecraft.util.math.MathHelper.*;

/** Local translations in pixels, Y down. Head is relative to the trunk. The saddle reads the same curves. */
final class EpicPose {
    static final EpicPose STILL=new EpicPose();
    private static final WeakHashMap<MobEntity,Integer> BOARD=new WeakHashMap<>();
    float drop,advance,bank,bow,twist,nod,look,cant,fore,hind,scrape,flight,brace,crest,tail,glow,board;
    static EpicPose of(MobEntity m,float dt){
        String id=Powers.special(m);
        if(id==null || Family.natural(m)||!m.hasPassengers()){
            if("altaneiro".equals(id))BOARD.remove(m);
            return STILL;
        }
        float t=Powers.age(m,dt);
        boolean horse="altaneiro".equals(id);
        float enter=horse?m.age+dt-BOARD.computeIfAbsent(m,key->key.age):99;
        if(t<0 && enter>18)return STILL;
        var a=new EpicPose();
        float left=Powers.remaining(m)-dt;
        float sustain=ease(left,0,8);
        float v=Powers.sinceLaunch(m,dt);
        float pulse=sin(t*.36f);
        switch(id){
            case "solarca" -> {
                float bow=pulse(t,0,9,13),hit=pulse(t,10,13,19),flare=pulse(t,17,23,38);
                a.drop=1.9f*bow-.85f*hit+.62f*flare;
                a.nod=.4f*bow-.54f*hit-.2f*flare;
                a.bow=.13f*bow-.09f*hit;
                a.fore=-.45f*bow+.18f*hit;a.hind=.24f*bow;
                a.tail=.3f*pulse(t,9,16,27)+.17f*flare;
                a.glow=hit+flare;a.brace=bow;
            }
            case "altaneiro" -> {
                a.board=1-ease(enter,2,14);
                float kneel=pulse(enter,0,5,16)*(1-ease(t,0,5));
                a.scrape=window(t,1,5,10,13);
                float set=pulse(t,0,11,15),drive=pulse(t,11,15,24);
                a.drop=3*kneel+1.65f*set-.62f*drive;
                a.bow=.104f*kneel+.115f*set-.06f*drive;
                a.nod=.24f*kneel+.23f*set-.18f*drive;
                a.hind=.63f*pulse(t,1,5,8)-.45f*pulse(t,5,10,14);
                a.brace=drive+.42f*set;
                a.tail=.34f*drive+.12f*pulse(t,14,24,35);
            }
            case "inferocino" -> {
                float load=pulse(t,0,13,17),fire=pulse(t,13,17,27);
                a.scrape=window(t,1,6,11,16);
                a.fore=.57f*pulse(t,1,5,9)-.44f*pulse(t,6,11,16);
                a.hind=-.53f*fire;
                a.nod=.46f*load-.18f*fire;
                a.drop=2.4f*load-.58f*fire;
                a.bow=-.085f*load+.081f*fire;
                a.tail=.58f*fire;
                a.brace=fire+.47f*window(t,0,12,20,34);
                a.glow=window(t,3,15,22,34);
            }
            case "bastiao" -> {
                float coil=pulse(t,0,5,9),air=window(t,5,9,16,19),land=pulse(t,18,20,27);
                float u=clamp((t-6)/13,0,1);
                a.flight=air;
                a.drop=2.7f*coil-13*4*u*(1-u)+3.45f*land-.66f*pulse(t,22,27,34);
                a.fore=.65f*air; a.hind=-.52f*air;
                a.bow=.09f*coil-.118f*pulse(t,5,11,17)+.084f*land;
                a.nod=.19f*coil-.26f*air+.34f*land+.22f*ease(t,17,22)*sustain;
                a.crest=ease(t,13,19)*sustain;
                a.brace=.72f*coil+land;
            }
            case "ursabrasa" -> {
                float coil=pulse(t,0,5,10),up=window(t,5,15,20,26);
                float slam=pulse(t,25,27,34);
                a.flight=pulse(t,8,15,22);
                a.drop=2*coil-8*up-3*a.flight+2.18f*slam;
                a.advance=-5.8f*up;
                a.bow=.115f*coil-.77f*up+.087f*slam;
                a.nod=.14f*coil-.14f*up+.34f*pulse(t,21,26,31);
                a.fore=-.74f*up+.83f*pulse(t,20,24,27);
                a.hind=.71f*up;
                a.crest=up;
                a.brace=slam-.47f*up;
            }
            case "musgante" -> {
                float crouch=window(t,0,8,19,27),shake=window(t,5,9,19,24);
                a.drop=2.35f*crouch-.58f*pulse(t,22,26,30);
                a.bow=.098f*crouch;
                a.nod=.24f*crouch-.29f*pulse(t,19,23,30);
                a.look=.55f*shake*sin((t-6)*1.36f);
                a.cant=.29f*shake*sin((t-6)*1.36f-.72f);
                a.bank=.061f*shake*sin((t-7)*1.36f);
                a.brace=.52f*crouch;
            }
            case "eremita" -> {
                float down=window(t,0,9,25,33);
                float sweep=window(t,7,10,24,28)*sin((t-7)*PI/9);
                a.drop=1.42f*down;
                a.bow=.121f*down;
                a.nod=.62f*down-.29f*pulse(t,26,32,39);
                a.look=sweep*.61f+Powers.bearing(m)*ease(t,31,34)*ease(left,0,4);
                a.cant=-sweep*.139f;
                a.twist=.068f*sweep;
                a.brace=.52f*down;
            }
            case "colosso" -> {
                float set=pulse(t,0,9,14),thrust=pulse(t,9,13,22);
                a.crest=ease(t,4,11)*sustain;
                a.bow=.106f*a.crest;
                a.drop=1.82f*set+.43f*thrust;
                a.nod=.28f*a.crest+.085f*set-.102f*thrust;
                a.advance=-.68f*set+1.1f*thrust;
                a.brace=.61f*a.crest+.44f*thrust;
            }
            case "cabranha" -> {
                float release=ease(v,-4,0),wind=ease(t,0,5)*(1-release);
                if(v< -50)wind=ease(t,0,5);
                a.drop=2.55f*wind-.9f*pulse(v,0,3,9);
                a.crest=wind*sin(TAU*3*clamp(t/24f,0,1));
                a.bow=.1f*wind-.12f*pulse(v,0,3,9);
                a.nod=.18f*wind-.19f*pulse(v,0,3,10);
                float caught=Powers.splash(m,dt);
                a.fore=Math.max(window(v,-2,3,7,12),window(caught,-2,1,10,15));
                a.bow+=.143f*pulse(caught,0,2,9);
                a.drop+=1.25f*pulse(caught,0,3,11);
                a.brace=wind+.39f*a.fore;
            }
            case "aracnogolem" -> {
                float wind=pulse(t,0,9,12),snap=pulse(t,9,12,17);
                a.drop=1.36f*wind-.42f*snap;
                a.bow=.12f*wind-.14f*snap+.041f*pulse(t,14,18,24);
                a.advance=1.1f*wind-1.78f*snap;
                a.crest=.17f*wind*sin(t*1.6f);
                a.fore=window(t,4,10,13,18);
                a.brace=.64f*snap;
            }
            case "micelion" -> {
                a.fore=window(t,1,9,13,17);
                a.crest=window(t,1,12,14,20);
                a.drop=-1.21f*a.crest+2.04f*pulse(t,15,18,26);
                a.bow=-.09f*a.fore+.146f*pulse(t,14,17,24);
                a.nod=-.19f*a.fore+.21f*pulse(t,16,19,25);
                a.brace=.62f*pulse(t,14,18,26);
            }
            case "abissal" -> {
                float tremor=window(t,0,11,29,43);
                a.look=.105f*sin(t*2.2f)*tremor;
                a.cant=.087f*cos(t*2.2f)*tremor;
                a.bank=.059f*sin(t*2.2f-.82f)*tremor;
                a.nod=-.26f*pulse(t,7,14,21);
                a.glow=tremor;
            }
            case "coralume" -> {
                a.glow=ease(t,0,13)*sustain*(.86f+.14f*pulse);
                a.nod=-.178f*pulse(t,2,14,22);
                a.bow=.087f*pulse(t,0,7,13)-.074f*pulse(t,7,16,27);
                a.bank=.07f*window(t,2,10,23,40)*sin(t*.24f);
            }
            default -> {return STILL;}
        }
        return a;
    }
    void root(MatrixStack s,float y){
        if(this==STILL)return;
        s.translate(0,(y+drop)/16,-advance/16);
        s.multiply(RotationAxis.POSITIVE_Y.rotation(twist));
        s.multiply(RotationAxis.POSITIVE_X.rotation(bow));
        s.multiply(RotationAxis.POSITIVE_Z.rotation(bank));
        s.translate(0,-y/16,0);
    }
}
