package dev.wildbonds.client;

import java.util.Set;
import static dev.wildbonds.client.FrogLeap.ease;

/** Fase contínua, amortecimento por tick e articulação distal atrasada. */
final class BatFlight extends WingFlight {
    static final Set<String> FORMS=Set.of("noitinha","morcegal","luar","morcepor","alado","abismo","crepusculo","mirante","sombra","eclipse","meia_noite","fumaca","ressonancia","vampiro","terror","lua","morce","morcefox","vesper","asa","caverna","noturno","capuz","pantera","eco","cavernoso","sino_de_vento","amanhecer","nimbo","assobio","zefiro","cume_azul","casco_celeste","brisa_quente","orvalho","nevada","harmonia","estrela_de_fogo","diapasao","clarim","estrondo_azul","uivento","serenata","vulpaluz","algodao_do_ceu","alvorada","casulo_azul","carilhoes","jaguavento","sussurro","canto_de_chuva","mensageiro");
    static boolean matches(String id){return id!=null && FORMS.contains(id);}
    final Channel speed=new Channel(),slope=new Channel(),turn=new Channel(),air=new Channel(),
        ceiling=new Channel(),glide=new Channel(),flare=new Channel(),pulse=new Channel();
    final float tempo;
    private float phase,prior,energy;
    private int cruise;
    BatFlight(String id,boolean young,int seed,boolean flying,boolean roof){
        tempo=(young?1.18f:1)*switch(id){
            case "eclipse","meia_noite","terror","ressonancia","vampiro" -> .84f;
            case "morce","vesper","pantera","eco" -> 1.08f;
            default -> 1;
        };
        prior=phase=Math.floorMod(seed,101)*.062f;
        air.last=air.value=flying?1:0;
        ceiling.last=ceiling.value=roof?1:0;
        cruise=Math.floorMod(seed,26);
    }
    void tick(float horizontal,float dy,float yaw,boolean flying,boolean roof,boolean attacking){
        float v=Math.clamp(horizontal*3.4f,0,1);
        float climb=Math.clamp(dy*4,-1,1);
        float bankTarget=Math.clamp(yaw/15,-1,1);
        float slow=Math.max(0,speed.value-v);
        speed.step(v,.26f);slope.step(climb,.31f);turn.step(bankTarget,.29f);
        air.step(flying?1:0,flying?.37f:.31f);
        ceiling.step(roof?1:0,.238f);
        flare.step(!roof&&air.value>.16f?Math.min(1,slow*2.8f+(!flying?1:0)):0,.41f);
        if(flying)cruise=(cruise+1)%62;
        float coast=ease((speed.value-.37f)*2.2f)*(1-ease(Math.abs(turn.value)*1.6f))
            *(1-ease(Math.max(0,slope.value)*2));
        glide.step(flying&&!attacking&&cruise>26?coast:0,.23f);
        float effort=Math.max(Math.abs(turn.value),Math.max(0,slope.value));
        energy+=(Math.clamp(.64f+.29f*effort+.19f*(1-speed.value)+(attacking?.13f:0),0,1)-energy)*.32f;
        pulse.step(energy*(1-.965f*glide.value),.49f);
        prior=phase;
        phase+=tempo*(.42f+.285f*energy-.2f*glide.value);
        if(phase>6.283185f){phase-=6.283185f;prior-=6.283185f;}
    }
    private static float sin(float t){return (float)Math.sin(t);}
    void sample(float delta){
        float t=prior+(phase-prior)*delta;
        hang=ease(ceiling.at(delta));
        flight=ease(air.at(delta))*(1-hang);
        float v=speed.at(delta),up=slope.at(delta),coast=glide.at(delta);
        float power=flight*pulse.at(delta);
        brake=flare.at(delta)*(1-hang);
        // Descida rápida da asa, retorno com punho recolhido e menor arrasto.
        float theta=t+.24f*sin(t);
        beat=power*sin(theta);
        wrist=power*sin(theta-.96f);
        camber=power*(.5f-.5f*sin(theta+1.57f));
        bank=flight*turn.at(delta)*.49f;
        pitch=flight*(.21f*v-.405f*up+.056f*beat)-.32f*brake;
        bob=.94f*power*sin(theta-.98f)+.28f*flight*sin(t*.43f)-.65f*brake;
        fold=1-flight;
        tail=power*.22f*sin(theta-1.55f)-.21f*up*flight;
        stretch=.062f*beat+.055f*coast*flight-.074f*brake;
    }
}
