package dev.wildbonds.client;

import java.util.Set;
import static dev.wildbonds.client.FrogLeap.ease;

final class BeeFlight extends WingFlight {
    static final Set<String> FORMS=Set.of("melado","esporinha","favo","melito","pegaso","ferrao","colmeia","nectar","polen","geada","bombom","ambar","dourado","lanceta","trovim","melobo","zumbido","melosa","dente_de_mel","apiario","cera","aramel","propolis","abelhara","nevoa","melzinho","melgueiro","zunido");
    static boolean matches(String form){return form!=null&&FORMS.contains(form);}
    private final Channel speed=new Channel(), altitude=new Channel(), turn=new Channel(),
        air=new Channel(), flare=new Channel(), drive=new Channel(), lift=new Channel();
    private final float tempo,response;
    private float phase,last,hover,prior;
    float sweep,rear,rearSweep,drift,thrust;
    BeeFlight(String id,boolean young,int seed,boolean flying){
        boolean heavy=switch(id){
            case "bombom","dourado","geada","trovim","polen","lanceta" -> true;
            default -> false;
        };
        tempo=(young?1.13f:1)*(heavy?.86f:1);
        response=heavy?.21f:.33f;
        last=phase=Math.floorMod(seed,103)*.061f;
        prior=hover=Math.floorMod(seed,67)*.093f;
        air.last=air.value=flying?1:0;
    }
    void tick(float speedXZ,float dy,float yaw,boolean flying,boolean pursuit){
        float v=Math.clamp(speedXZ*3.7f,0,1);
        float climb=Math.clamp(dy*4,-1,1);
        float slowdown=Math.max(0,speed.value-v);
        float launch=flying?1-air.value:0;
        speed.step(v,response);
        altitude.step(climb,response);
        turn.step(Math.clamp(yaw/14,-1,1),response);
        air.step(flying?1:0,flying?.39f:.29f);
        lift.step(launch,.53f);
        flare.step(Math.min(1,air.value*(slowdown*2.6f+(!flying?1.45f:Math.max(0,-climb)*.48f))),.44f);
        drive.step(Math.min(1,.23f*v+.32f*Math.abs(turn.value)+.54f*Math.max(0,climb)
            +.62f*launch+(pursuit?.31f:0)),.32f);
        last=phase;
        phase+=tempo*(1.09f+.38f*drive.value);
        prior=hover;
        hover+=tempo*.187f;
        if(phase>6.283185f){phase-=6.283185f;last-=6.283185f;}
        if(hover>6.283185f){hover-=6.283185f;prior-=6.283185f;}
    }
    private static float sin(float a){return (float)Math.sin(a);}
    void sample(float d){
        float t=last+(phase-last)*d,h=prior+(hover-prior)*d;
        float v=speed.at(d),up=altitude.at(d),energy=drive.at(d),push=lift.at(d);
        flight=ease(air.at(d));fold=1-flight;brake=flare.at(d);
        float floatWeight=flight*(1-v);
        float power=flight*(.74f+.26f*energy);
        // Elipse da asa anterior e retorno em oito. A asa menor acompanha com atraso.
        beat=power*sin(t);sweep=power*sin(2*t-.58f);
        rear=power*sin(t-.39f);rearSweep=power*sin(2*(t-.39f)-.58f);
        drift=.59f*floatWeight*sin(h);
        thrust=.46f*floatWeight*sin(2*h-.5f);
        bank=.46f*flight*turn.at(d)+.079f*floatWeight*sin(h+1.17f);
        pitch=flight*(.32f*v-.31f*up+.047f*sin(2*h))-.36f*brake;
        bob=flight*(.23f+.57f*(1-v))*sin(2*h-1.2f)+.11f*beat-.58f*push;
        tail=flight*(.12f*sin(2*h-1.9f)-.23f*up)+.22f*brake;
        stretch=.053f*v*flight-.085f*push-.078f*brake;
    }
}
