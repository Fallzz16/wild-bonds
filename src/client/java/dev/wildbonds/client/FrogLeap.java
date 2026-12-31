package dev.wildbonds.client;

import java.util.Set;

/** Relógio de salto em ticks. A amostragem não avança a animação. */
final class FrogLeap {
    static final Set<String> FORMS=Set.of("brejo","sapomelo","nuvem","charco","salto","degelo","nenufar","magma","sucata","brejal","abalo","latido","miado","fogo_fatuo","trampolim","rolinho","jaguata","brejinho");
    static boolean matches(String form){return form!=null && FORMS.contains(form);}

    private final float mass,tempo,elasticity;
    private float distance,age=-1,duration,height,previous,phase,oldWater,water,oldAir,air,oldTilt,tilt;
    float lift,squash,pitch,hind,fore,hindLock=1,foreLock=1,paddle;
    float drive,reach,headLag,follow,tip,throat,squint,splay;
    FrogLeap(String id,boolean young){
        mass=switch(id){
            case "degelo","abalo","sucata","nenufar" -> 1.14f;
            case "miado","trampolim","jaguata","salto" -> .91f;
            default -> 1;
        };
        tempo=mass*(young?.87f:1);
        elasticity=(young?1.09f:1)/mass;
    }
    void tick(float speed,float vertical,boolean grounded,boolean wet,boolean inhibited){
        oldWater=water;oldAir=air;oldTilt=tilt;
        water+=((wet?1:0)-water)*.42f;
        air+=((!grounded&&!wet&&!inhibited?1:0)-air)*.55f;
        tilt+=(Math.clamp(vertical*2.8f,-1,1)-tilt)*.55f;
        previous=phase;
        boolean moving=speed>.016f && !inhibited && grounded && !wet;
        distance=moving?distance+speed:0;
        if(age<0 && distance>=.09f*tempo) {
            float effort=Math.clamp(speed*3.7f,0,1);
            duration=Math.clamp((21-6*effort)*tempo,13,24);
            height=(.66f+.54f*effort)/mass;
            previous=phase=age=0;
        }
        if(age>=0){
            age+=1;
            phase=Math.min(1,age/duration);
            if(phase==1){age=-1;distance=0;}
        }
        if(inhibited || wet || !grounded)distance=0;
    }
    float grip(int index){return index<2?hindLock:foreLock;}
    // O solver de contato usa a fase do tick, nunca o último quadro desenhado.
    boolean planted(int index){
        return water<.5f && air<.5f && (index<2?phase<.264f||phase>.761f:phase<.216f||phase>.703f);
    }
    static float ease(float x){
        x=Math.clamp(x,0,1);
        return x*x*(3-2*x);
    }
    static float soft(float x){
        x=Math.clamp(x,0,1);
        return x*x*x*(10+x*(6*x-15));
    }
    static float window(float t,float a,float b,float c,float d){
        return ease((t-a)/(b-a))*ease((d-t)/(d-c));
    }
    // Impulso assimétrico, sem pausa no extremo. Velocidade e aceleração nulas nas pontas.
    static float pulse(float t,float a,float top,float end){
        if(t<=a||t>=end)return 0;
        return soft(t<top?(t-a)/(top-a):(end-t)/(end-top));
    }
    void sample(float delta,float swim,float travel,float ride){
        float p=previous+(phase-previous)*delta;
        float wet=oldWater+(water-oldWater)*delta;
        float airborne=oldAir+(air-oldAir)*delta;
        float realTilt=oldTilt+(tilt-oldTilt)*delta;
        float dry=(1-wet)*(1-airborne);
        float strength=1-.82f*ride;
        float power=dry*strength;
        // O olhar sobe antes do corpo. Quadril para trás, breve sustentação e extensão.
        float load=window(p,0,.182f,.21f,.309f);
        float push=pulse(p,.213f,.34f,.527f);
        float tuck=window(p,.322f,.49f,.53f,.713f);
        float catchUp=window(p,.475f,.651f,.69f,.813f);
        float impact=pulse(p,.682f,.793f,.924f);
        float settle=pulse(p,.814f,.91f,1);
        // Arco parabólico com as extremidades suavizadas. A velocidade cai no ápice.
        float u=Math.clamp((p-.249f)/.49f,0,1);
        float arc=4*u*(1-u);
        float swimKick=wet*(.12f+.88f*travel)*(float)Math.sin(swim);
        lift=power*(height*arc*arc*(1.74f-.74f*arc)+.081f*elasticity*settle);
        squash=power*(1.04f*load-.78f*push+.14f*tuck-.31f*catchUp+1.07f*impact-.21f*settle);
        drive=power*(-1.54f*load+.92f*push+.37f*tuck+1.05f*catchUp+.37f*impact-.27f*settle);
        reach=power*elasticity*(.091f*push+.059f*catchUp-.029f*tuck);
        pitch=power*(.081f*load+.241f*push-.187f*catchUp-.068f*impact+.042f*settle)
            +strength*(.21f*airborne*realTilt+.048f*swimKick);
        headLag=power*(-.109f*pulse(p,.08f,.226f,.34f)+.092f*pulse(p,.26f,.39f,.55f)
            +.107f*pulse(p,.62f,.808f,.91f)-.052f*pulse(p,.84f,.925f,1));
        follow=power*elasticity*(-.32f*pulse(p,.19f,.363f,.579f)+.19f*pulse(p,.423f,.648f,.79f)
            +.27f*pulse(p,.713f,.831f,.937f)-.125f*pulse(p,.867f,.942f,1));
        tip=power*elasticity*(-.37f*pulse(p,.245f,.402f,.633f)+.32f*pulse(p,.58f,.844f,.97f));
        throat=power*(.19f*load-.14f*push+.16f*pulse(p,.71f,.846f,.976f));
        squint=power*(.34f*load+.66f*pulse(p,.709f,.78f,.885f));
        splay=dry*(.14f*load+.23f*tuck+.11f*catchUp+.16f*impact);
        hind=dry*(-.22f*load+1.09f*pulse(p,.207f,.359f,.566f)-.29f*tuck-.23f*impact)
            +airborne*(.68f*realTilt-.22f)+wet*.39f+.54f*swimKick;
        fore=dry*(.13f*load+.49f*push-.71f*catchUp+.16f*impact)
            +airborne*(.42f*realTilt-.18f)-wet*.21f-.43f*swimKick;
        hindLock=dry*(1-window(p,.218f,.31f,.715f,.807f));
        foreLock=dry*(1-window(p,.171f,.261f,.657f,.749f));
        paddle=wet;
    }
}
