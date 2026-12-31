package dev.wildbonds.client;

import static dev.wildbonds.client.FrogLeap.*;

/** Camada aditiva. Distâncias em pixels do modelo adulto, rotações em radianos. */
final class FrogClips {
    // Duração em ticks. Cada dezena é embaralhada separadamente por indivíduo.
    static final int[] LENGTH={
        21,27,23,26,30,17,24,22,19,27, 55,67,61,83,70,56,65,93,48,58,
        39,48,34,25,54,41,32,45,59,30, 28,23,21,35,47,43,37,29,31,50,
        15,14,16,12,16,17,14,18,17,16
    };
    static final class Pose {
        float lower,advance,lean,twist,nod,look,cant,open,puff,blink,paw,spread,squeeze,trail;
        void reset(){
            lower=advance=lean=twist=nod=look=cant=open=puff=blink=paw=spread=squeeze=trail=0;
        }
        void add(Pose other,float w){
            lower+=w*other.lower;advance+=w*other.advance;
            lean+=w*other.lean;twist+=w*other.twist;
            nod+=w*other.nod;look+=w*other.look;cant+=w*other.cant;
            open+=w*other.open;puff+=w*other.puff;blink+=w*other.blink;
            paw+=w*other.paw;spread+=w*other.spread;
            squeeze+=w*other.squeeze;trail+=w*other.trail;
        }
        void mix(Pose other,float w){
            lower+=w*(other.lower-lower);advance+=w*(other.advance-advance);
            lean+=w*(other.lean-lean);twist+=w*(other.twist-twist);
            nod+=w*(other.nod-nod);look+=w*(other.look-look);cant+=w*(other.cant-cant);
            open+=w*(other.open-open);puff+=w*(other.puff-puff);blink+=w*(other.blink-blink);
            paw+=w*(other.paw-paw);spread+=w*(other.spread-spread);
            squeeze+=w*(other.squeeze-squeeze);trail+=w*(other.trail-trail);
        }
    }
    private final int[] order=new int[50],cursor=new int[5];
    private final Pose carry=new Pose(),velocity=new Pose(),previous=new Pose();
    final Pose pose=new Pose();
    private final float tempo;
    enum Kind { FROG, BAT, BEE, PARROT, CHICKEN, GROUP }
    private final Kind kind;
    private final GroupStyle style;
    private final int[] lengths;
    private float side=1,age,duration,fade=1;
    int slot=-1;
    FrogClips(long seed,boolean young){this(seed,young,false);}
    FrogClips(long seed,boolean young,boolean bat){
        this(seed,young,bat,false);
    }
    FrogClips(long seed,boolean young,boolean bat,boolean bee){
        this(seed,young,bee?Kind.BEE:bat?Kind.BAT:Kind.FROG);
    }
    FrogClips(long seed,boolean young,Kind kind){
        this(seed,young,kind,null);
    }
    FrogClips(long seed,boolean young,Kind kind,GroupStyle style){
        this.kind=kind;
        this.style=style;
        lengths=switch(kind){
            case GROUP -> GroupClips.LENGTH;
            case FROG -> LENGTH;
            case BAT -> BatClips.LENGTH;
            case BEE -> BeeClips.LENGTH;
            case PARROT -> ParrotClips.LENGTH;
            case CHICKEN -> ChickenClips.LENGTH;
        };
        var rng=new java.util.Random(seed);
        for(int i=0;i<50;i++){
            int j=i-i%10+rng.nextInt(i%10+1);
            order[i]=order[j];order[j]=i;
        }
        tempo=(young?.84f:1)*(.91f+.18f*rng.nextFloat());
    }
    int next(int group){
        int i=cursor[group];
        cursor[group]=(i+1)%10;
        return order[group*10+i];
    }
    void play(int id,float direction){
        // Derivada unilateral do clipe interrompido. Usa o tempo da trilha,
        // inclusive durante outra transição, sem depender do FPS da câmera.
        boolean cut=age>0 && (age<duration || age<fade);
        if(cut){
            sample(-.03125f);
            previous.reset();previous.add(pose,1);
        }
        sample(0);
        velocity.reset();
        if(cut){
            velocity.add(pose,32);
            velocity.add(previous,-32);
            velocity.blink=0;
        }
        carry.reset();carry.add(pose,1);
        slot=id;age=0;side=direction;
        fade=id>=40?2.1f:5;
        duration=id<0?0:lengths[id]*(id>=40?1:tempo*(style==null?1:style.duration));
    }
    void tick(){age++;}
    boolean done(){return age>=duration;}
    void sample(float delta){
        float t=age+delta;
        pose.reset();
        if(slot>=0 && t<duration){
            if(kind==Kind.GROUP)GroupClips.curve(style,pose,slot,t/duration,side);
            else if(kind==Kind.CHICKEN)ChickenClips.curve(pose,slot,t/duration,side);
            else if(kind==Kind.PARROT)ParrotClips.curve(pose,slot,t/duration,side);
            else if(kind==Kind.BEE)BeeClips.curve(pose,slot,t/duration,side);
            else if(kind==Kind.BAT)BatClips.curve(pose,slot,t/duration,side);
            else curve(pose,slot,t/duration,side);
        }
        if(t<fade){
            float u=t/fade;
            pose.mix(carry,1-soft(u));
            // Um curto prolongamento tangente amortece o pescoço e as patas.
            pose.add(velocity,t*(1-u)*(1-u)*(1-u));
        }
    }

    static void curve(Pose v,int id,float t,float s){
        // Retarda a entrada e a saída, sem alongar o trecho de contato.
        if(id<40)t+=.36f*(ease(t)-t);
        float a=id>=40?window(t,0,.189f,.208f,.338f):window(t,0,.19f,.22f,.442f);
        float b=window(t,.17f,.39f,.54f,.82f);
        float c=window(t,.52f,.72f,.78f,1);
        float hold=window(t,0,.27f,.67f,1);
        float beat=hold*(float)Math.sin(t*12.56637);
        float flick=hold*(float)Math.sin(t*18.84956);
        float snap=window(t,.195f,.336f,.365f,.571f);
        float tail=pulse(t,.367f,.605f,.92f);
        if(id>=40){
            // O servidor sinaliza o golpe. A pose arma, dispara e cede sem alterar o dano.
            v.lower=1.05f*a-.65f*snap+.47f*tail;
            v.advance=-.95f*a+1.2f*snap-.3f*tail;
            v.puff=.17f*a;
        }
        switch(id){
            // Perseguição
            case 0 -> {v.look=s*(.43f*a-.17f*b);v.nod=-.29f*b;v.advance=.65f*c;} // localizar
            case 1 -> {v.lower=.7f*hold;v.advance=1.18f*b;v.blink=.32f*hold;v.cant=.13f*s*c;} // mirar
            case 2 -> {v.lower=1.35f*hold;v.lean=.075f*b;v.nod=-.21f*b;v.spread=.16f*hold;} // espreita
            case 3 -> {v.spread=.22f*hold;v.puff=.4f*b;v.lower=-.7f*a+.86f*c;} // armar o peito
            case 4 -> {v.open=.43f*b+.22f*c;v.puff=.34f*hold-.14f*flick;v.nod=-.23f*b;} // coaxo de ameaça
            case 5 -> {v.advance=-.88f*a+1.36f*b;v.lean=.13f*b;v.lower=.8f*a;v.nod=-.19f*c;} // arrancada
            case 6 -> {v.twist=.064f*s*beat;v.look=-.21f*s*beat;v.advance=.84f*hold;v.puff=.18f*c;} // rastrear
            case 7 -> {v.paw=.52f*s*a;v.open=.28f*b;v.cant=.18f*s*b;v.advance=1.05f*c;} // intimidar
            case 8 -> {v.lean=-.14f*b;v.advance=-1.22f*b;v.spread=.2f*hold;v.lower=.78f*c;} // freio
            case 9 -> {v.puff=.31f*a;v.look=s*(.29f*b-.34f*c);v.nod=.14f*c;v.blink=.74f*b;} // desfazer guarda
            // Descanso
            case 10 -> {v.look=.34f*s*hold;v.cant=-.16f*s*b;v.puff=.11f*c;} // vigília
            case 11 -> {v.lower=.7f*hold;v.nod=.17f*b;v.blink=.73f*c;v.puff=.17f*a;} // deixar o peso cair
            case 12 -> {v.advance=-.9f*b;v.lower=.66f*b;v.lean=-.073f*hold;v.spread=.13f*c;} // acomodar
            case 13 -> {v.puff=.36f*hold+.09f*beat;v.lower=-.55f*b;v.nod=-.105f*hold;} // inspirar
            case 14 -> {v.open=.61f*b;v.nod=-.29f*b+.13f*c;v.blink=hold;v.puff=.22f*a;} // bocejo
            case 15 -> {v.paw=s*(.85f*hold+.21f*flick);v.cant=.22f*s*hold;v.look=-.24f*s*b;} // limpar face
            case 16 -> {v.twist=s*(.115f*b-.06f*c);v.lower=-.63f*a+.47f*c;v.paw=-.53f*s*b;} // trocar apoio
            case 17 -> {v.blink=hold;v.nod=.21f*b+.055f*beat;v.cant=.135f*s*c;v.puff=.12f*beat;} // pescar no sono
            case 18 -> {v.lower=-.91f*b;v.nod=.14f*a-.26f*b;v.blink=a+c;v.look=.27f*s*c;} // espantar sono
            case 19 -> {v.advance=1.19f*hold;v.lean=.127f*b;v.nod=-.2f*c;v.spread=.18f*hold;} // esticar
            // Mundo. O sinal de s aponta para o alvo.
            case 20 -> {v.nod=.38f*hold+.057f*flick;v.lower=.68f*b;v.puff=.13f*beat;} // cheirar solo
            case 21 -> {v.look=.32f*s*b;v.nod=.21f*hold;v.cant=-.21f*s*c;v.puff=.15f*a;} // flor
            case 22 -> {v.nod=.32f*hold;v.paw=.65f*s*a-.16f*s*b;v.advance=.93f*b;} // tatear
            case 23 -> {v.look=.41f*s*a;v.advance=-1.07f*b;v.blink=b;v.nod=-.28f*c;} // folhas
            case 24 -> {v.lower=1.04f*hold;v.nod=.41f*hold;v.open=.13f*b;v.puff=.25f*c-.09f*beat;} // beber
            case 25 -> {v.look=.51f*s*hold;v.nod=-.29f*b;v.cant=.19f*s*c;v.advance=.61f*b;} // observar jogador
            case 26 -> {v.advance=.96f*a-.77f*b;v.nod=-.31f*b;v.paw=.64f*s*c;} // medir barreira
            case 27 -> {v.paw=s*(.62f*a+.79f*c);v.look=.22f*s*hold;v.nod=.29f*b;v.twist=-.09f*s*b;} // item
            case 28 -> {v.lower=-1.13f*hold;v.look=.48f*s*b;v.cant=.14f*s*beat;v.nod=-.12f*hold;} // espiar
            case 29 -> {v.advance=-.93f*b;v.look=-.42f*s*c;v.nod=.25f*a;v.blink=.84f*b;} // recuar da beira
            // Espontâneas
            case 30 -> {v.blink=hold;v.nod=.09f*hold;v.puff=.14f*c;} // piscar demorado
            case 31 -> {v.cant=.19f*s*flick;v.nod=-.14f*b;v.look=.16f*s*c;} // escutar
            case 32 -> {v.look=.39f*s*flick;v.cant=.17f*s*beat;v.blink=.82f*hold;} // sacudir
            case 33 -> {v.twist=.09f*s*flick;v.spread=.15f*b;v.puff=.3f*a;v.lower=.47f*beat;} // soltar a pele
            case 34 -> {v.paw=.42f*s*hold;v.cant=-.1f*s*b;v.twist=.13f*s*c;} // descansar uma mão
            case 35 -> {v.look=.74f*s*hold;v.twist=.14f*s*b;v.nod=-.12f*c;} // conferir retaguarda
            case 36 -> {v.lean=-.14f*b;v.nod=-.2f*b;v.lower=-.82f*hold;v.open=.21f*c;} // alongar nuca
            case 37 -> {v.lower=.62f*beat;v.spread=.17f*hold;v.paw=-.37f*s*c;} // firmar dedos
            case 38 -> {v.cant=.28f*s*hold;v.advance=.98f*b;v.blink=.8f*a;v.nod=-.16f*c;} // curiosidade
            case 39 -> {v.puff=.41f*a+.33f*c;v.open=.31f*b;v.nod=-.16f*beat;} // coaxo duplo
            // Golpes
            case 40 -> {v.puff=.38f*a;v.nod=-.29f*snap;v.spread=.19f*tail;} // golpe de peito
            case 41 -> {v.open=.54f*a+.25f*snap;v.advance+=1.07f*snap;v.nod=.19f*tail;} // mordida
            case 42 -> {v.look=s*(-.32f*a+.56f*snap);v.twist=.18f*s*snap;v.open=.34f*snap;} // varredura
            case 43 -> {v.nod=.42f*snap-.29f*a;v.blink=.56f*snap;v.lower+=.52f*tail;} // cabeçada
            case 44 -> {v.advance+=1.52f*snap;v.spread=.17f*snap;v.lean=.14f*snap;v.nod=-.16f*tail;} // bote
            case 45 -> {v.lower-=1.17f*snap;v.lean=-.16f*snap+.16f*tail;v.paw=.61f*s*snap;} // gancho ascendente
            case 46 -> {v.paw=1.04f*s*a-.42f*s*snap;v.twist=.14f*s*snap;v.cant=-.24f*s*tail;} // patada
            case 47 -> {v.lower+=.64f*a+1.08f*tail;v.lean=.16f*tail;v.open=.41f*snap;v.puff=.3f*tail;} // esmagar
            case 48 -> {v.nod=.31f*snap+.19f*c;v.open=.35f*a+.27f*tail;v.look=s*(.25f*snap-.22f*c);} // repique
            case 49 -> {v.advance-=1.12f*tail;v.puff=.36f*snap;v.nod=-.26f*tail;v.blink=.83f*c;} // bater e recuar
            default -> throw new IllegalArgumentException("Gesto de sapo "+id);
        }
        finish(v,id,t,s,a,snap,tail);
    }

    // Ritmos por intenção. A garganta e o pescoço terminam depois do tronco.
    private static void finish(Pose v,int id,float t,float s,float anticipation,float snap,float tail){
        float ready=pulse(t,0,.162f,.344f);
        float accent=pulse(t,.158f,.427f,.706f);
        float recover=pulse(t,.565f,.781f,1);
        float echo=pulse(t,.7f,.865f,1);
        switch(id/10){
            case 0 -> {
                float force=switch(id){case 4,5,7 -> 1.23f;case 1,6,9 -> .62f;default -> .91f;};
                v.advance+=force*(-.69f*ready+.59f*accent-.21f*echo);
                v.lower+=force*(.54f*ready-.33f*accent+.19f*recover);
                v.squeeze=force*(.68f*ready-.57f*accent+.28f*recover);
                v.trail=force*(-.14f*accent+.09f*echo);
                v.nod+=.065f*ready-.054f*recover;
                v.puff+=.12f*ready+.069f*recover;
            }
            case 1 -> {
                float inhale=pulse(t,0,.317f,.727f);
                float exhale=pulse(t,.383f,.69f,1);
                float depth=switch(id){case 14,18,19 -> 1.28f;case 15,16 -> .83f;default -> .53f;};
                v.lower+=depth*(-.32f*inhale+.29f*exhale);
                v.puff+=depth*(.12f*inhale-.05f*exhale);
                v.squeeze=depth*(-.33f*inhale+.37f*exhale-.069f*echo);
                v.trail=depth*(.083f*exhale-.055f*echo);
                v.nod+=depth*(-.034f*inhale+.052f*exhale);
            }
            case 2 -> {
                boolean recoil=id==23||id==26||id==29;
                float dir=recoil?-1:1;
                v.look+=s*(.112f*ready-.061f*echo);
                v.advance+=dir*(-.54f*ready+.84f*accent-.22f*echo);
                v.squeeze=.48f*ready-.46f*accent+.21f*recover;
                v.trail=dir*(-.12f*accent+.084f*echo);
                v.nod+=dir*(-.063f*ready+.06f*recover);
                if(id==24){
                    float sip=pulse(t,.48f,.63f,.801f);
                    v.puff+=.14f*sip;v.nod-=.17f*sip;
                }
            }
            case 3 -> {
                float force=switch(id){case 30,31,34 -> .39f;case 32,33,39 -> 1.1f;default -> .76f;};
                v.lower+=force*(.57f*ready-.41f*accent+.24f*recover);
                v.squeeze=force*(.57f*ready-.5f*accent+.28f*recover-.12f*echo);
                v.trail=force*(-.12f*accent+.11f*echo);
                v.cant+=s*force*(-.056f*ready+.049f*echo);
                if(id==39){
                    float second=pulse(t,.52f,.698f,.881f);
                    v.open+=.178f*second;v.squeeze-=.53f*second;v.nod-=.12f*second;
                }
            }
            case 4 -> {
                float force=switch(id){case 43,48 -> .8f;case 44,45,47 -> 1.14f;default -> 1;};
                v.squeeze=force*(.96f*anticipation-.85f*snap+.53f*tail-.19f*echo);
                v.advance+=force*(-.52f*anticipation+.6f*snap+.22f*echo);
                v.nod+=force*(-.105f*anticipation+.1f*pulse(t,.34f,.476f,.693f)-.064f*echo);
                v.trail=force*(-.26f*pulse(t,.238f,.413f,.65f)+.16f*pulse(t,.52f,.71f,.97f));
                v.spread+=.096f*anticipation+.088f*tail;
            }
        }
        v.squeeze+=.116f*v.lower;
        v.puff+=.052f*v.squeeze;
    }
}
