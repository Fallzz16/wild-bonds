package dev.wildbonds.client;

import java.util.Set;
import static dev.wildbonds.client.FrogLeap.ease;

/** Passada presa à fase da IK. A batida só ganha força quando perde o apoio. */
final class ChickenMotion extends WingFlight {
    static final Set<String> FORMS=Set.of("vulcao","uivador","miau","penedo","saltito","casca","plumagem","girassol");
    static boolean matches(String id){return id!=null&&FORMS.contains(id);}
    final boolean four;
    private final float tempo;
    private final Channel air=new Channel(),speed=new Channel(),turn=new Channel(),vertical=new Channel(),
        launch=new Channel(),flare=new Channel(),impact=new Channel(),effort=new Channel();
    private float phase,previous,oldStep,step,oldWeight,weight,oldRun,run;
    float neck,steady,sway,crest,fan,drive,toe,walk,landing,stride;
    ChickenMotion(String id,boolean young,int seed,boolean flying){
        four="vulcao".equals(id);
        tempo=(young?1.16f:1)*(four?.86f:1)*(.96f+.01f*Math.floorMod(seed,9));
        phase=previous=Math.floorMod(seed,101)*.062f;
        air.last=air.value=flying?1:0;
    }
    void tick(float v,float dy,float yaw,boolean flying,boolean pursuing,float cycle,float power,float sprint){
        float up=Math.clamp(dy*3,-1,1);
        float push=flying?1-air.value:0;
        float land=!flying?air.value:0;
        float falling=Math.max(0,-up);
        launch.step(push,.55f);
        impact.step(land,land>impact.value?.66f:.31f);
        flare.step(flying?falling:land,.41f);
        speed.step(Math.clamp(v*4,0,1),.34f);
        vertical.step(up,.33f);
        turn.step(Math.clamp(yaw/15,-1,1),.3f);
        air.step(flying?1:0,flying?.44f:.31f);
        effort.step(Math.min(1,.58f+.38f*Math.abs(up)+.46f*push+(pursuing?.19f:0)),.44f);
        previous=phase;
        phase+=tempo*(.78f+.54f*effort.value);
        if(phase>6.283185f){phase-=6.283185f;previous-=6.283185f;}
        oldStep=step;step=cycle;
        if(step-oldStep<-.5f)oldStep-=1;
        if(step-oldStep>.5f)oldStep+=1;
        oldWeight=weight;weight+=.6f*(power-weight);
        oldRun=run;run=sprint;
    }
    private static float sin(float x){return (float)Math.sin(x);}
    @Override void sample(float d){
        float phaseStep=oldStep+(step-oldStep)*d;
        float r=oldRun+(run-oldRun)*d;
        float t=previous+(phase-previous)*d;
        flight=ease(air.at(d));fold=1-flight;
        walk=fold*(oldWeight+(weight-oldWeight)*d);
        float p=phaseStep*6.283185f;
        float footfall=sin(2*p-1.48f);
        float side=sin(p);
        float progress=2*phaseStep-(float)Math.floor(2*phaseStep);
        // Olhar fixo durante o apoio, avanço rápido do pescoço na troca.
        float catchUp=ease((progress-.52f)/.38f)-ease(progress);
        neck=walk*(four?1.6f:2.74f)*(catchUp+.19f)*(1-.28f*r);
        stride=walk*side;
        sway=(four?.22f:.56f)*stride*(1-.42f*r);
        float push=launch.at(d),up=vertical.at(d);
        landing=impact.at(d);
        brake=flare.at(d);
        drive=walk*r;
        float strength=flight*effort.at(d);
        float angle=t+.27f*sin(t);
        beat=strength*sin(angle);
        wrist=strength*sin(angle-.73f);
        camber=strength*(.5f-.5f*sin(angle+1.57f));
        bank=.39f*turn.at(d)*flight+.078f*stride;
        pitch=walk*(.066f+.19f*r+.048f*footfall)+flight*(.18f*speed.at(d)-.36f*up)-.48f*brake;
        bob=walk*(.31f+.37f*r)*footfall+.79f*strength*sin(angle-1.03f)-1.12f*landing-.57f*push;
        steady=-.69f*bob-.25f*walk*footfall;
        stretch=.035f*walk*footfall+.055f*beat-.084f*push-.084f*landing;
        tail=.16f*walk*sin(2*p-2.25f)+.23f*wrist-.35f*brake;
        fan=Math.min(1,.32f*drive+.47f*flight+.59f*brake+.36f*push);
        crest=.21f*walk*sin(2*p-2.78f)+.19f*wrist+.31f*landing-.29f*drive;
        toe=flight*(.87f+.23f*up)-.87f*brake;
    }
}
