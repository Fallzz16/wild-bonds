package dev.wildbonds.client;

import java.util.Set;
import static dev.wildbonds.client.FrogLeap.ease;

/** Ciclo contínuo em ticks. O planeio depende da trajetória, não da câmera. */
final class ParrotFlight extends WingFlight {
    static final Set<String> FORMS=Set.of("aramim","escarlate","pluma","goiabinha","aralazao","pico","arrecife","tucano","primavera","aurora","bambuara","fenix","araliga","arapresa","cacique","papalobo","penas","guariba","periquito","cacatua","aratu","aralhama","jaguari","arara","cantador","arco_iris");
    static boolean matches(String form){return form!=null&&FORMS.contains(form);}
    private final Channel speed=new Channel(), climb=new Channel(), turn=new Channel(), air=new Channel(),
        coast=new Channel(), flare=new Channel(), launch=new Channel(), effort=new Channel();
    private float phase,prior;
    private int steady;
    private final float tempo,response;
    float glide,fan,rudder,tuck,crest;
    ParrotFlight(String id,boolean young,int seed,boolean flying){
        boolean heavy=switch(id){
            case "araliga","aurora","bambuara","cacique","primavera","arapresa" -> true;
            default -> false;
        };
        tempo=(young?1.21f:1)*(heavy?.82f:1)*(.97f+.01f*Math.floorMod(seed,7));
        response=heavy?.22f:.32f;
        phase=prior=.062f*Math.floorMod(seed,101);
        air.value=air.last=flying?1:0;
    }
    void tick(float horizontal,float dy,float yaw,boolean flying,boolean pursuit){
        float v=Math.clamp(horizontal*3.6f,0,1),up=Math.clamp(dy*4,-1,1);
        float loss=Math.max(0,speed.value-v);
        launch.step(flying?1-air.value:0,.58f);
        speed.step(v,response);turn.step(Math.clamp(yaw/14,-1,1),response);climb.step(up,.32f);
        air.step(flying?1:0,flying?.36f:.25f);
        float descent=Math.max(0,-up)*(1-v);
        flare.step(Math.min(1,air.value*(2.9f*loss+descent+(!flying?1.35f:0))),.43f);
        float arc=Math.abs(turn.value);
        boolean cruise=flying&&!pursuit&&v>.49f&&arc<.32f&&up<.18f&&loss<.14f;
        steady=cruise?(steady+1)%46:0;
        coast.step(steady>5&&steady<37?1:0,cruise?.28f:.39f);
        effort.step(Math.min(1,.68f+.37f*Math.max(0,up)+.32f*arc+.26f*(1-v)
            +(pursuit?.28f:0)+launch.value),.39f);
        prior=phase;
        phase+=tempo*(.47f+.31f*effort.value-.32f*coast.value);
        if(phase>6.283185f){phase-=6.283185f;prior-=6.283185f;}
    }
    private static float sin(float t){return (float)Math.sin(t);}
    void sample(float d){
        float t=prior+(phase-prior)*d;
        flight=ease(air.at(d));fold=1-flight;
        float v=speed.at(d),up=climb.at(d),push=launch.at(d),curve=turn.at(d);
        brake=flare.at(d);glide=coast.at(d)*flight;
        float power=flight*effort.at(d)*(1-.975f*glide);
        // Descida curta e forte, punho fechado no retorno, primárias atrasadas.
        float a=t+.26f*sin(t);
        beat=power*sin(a);wrist=power*sin(a-.87f);
        camber=power*(.5f-.5f*sin(a+1.57f));
        bank=.61f*flight*curve;
        pitch=flight*(.24f*v-.38f*up+.095f*beat)-.49f*brake-.18f*push;
        bob=1.08f*power*sin(a-1.06f)+.24f*glide*sin(t)-.77f*push-.58f*brake;
        stretch=.058f*beat+.065f*glide-.094f*brake-.06f*push;
        fan=Math.min(1,.18f*flight+.27f*glide+.58f*Math.abs(bank)+.89f*brake+.55f*push);
        rudder=-.68f*bank;
        tail=.21f*power*sin(a-1.72f)-.19f*flight*up-.51f*brake;
        tuck=flight*(1-.88f*brake);
        crest=.13f*wrist-.33f*v*flight+.37f*brake;
    }
}
