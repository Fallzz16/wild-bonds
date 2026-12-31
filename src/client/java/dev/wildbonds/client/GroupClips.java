package dev.wildbonds.client;

import static dev.wildbonds.client.FrogLeap.*;

/** Partitura de ações compartilhada. A anatomia muda o encadeamento, alcance e tempo. */
final class GroupClips {
    static final int[] LENGTH={
        25,31,23,26,28,30,24,22,29,33, 64,58,49,78,65,56,53,81,42,61,
        40,43,38,47,55,41,35,42,50,32, 37,43,32,47,36,42,35,51,38,44,
        14,17,16,18,19,16,17,20,18,19
    };
    static void curve(GroupStyle style,FrogClips.Pose v,int id,float t,float s){
        boolean attack=id>=40;
        if(!attack)t+=.32f*(ease(t)-t);
        float a=pulse(t,0,.18f,.37f),b=window(t,.16f,.4f,.51f,.76f),c=pulse(t,.51f,.73f,1);
        float h=window(t,0,.23f,.65f,1),arc=h*(float)Math.sin(t*6.283185f);
        float wave=h*(float)Math.sin(t*12.56637f),shake=h*(float)Math.sin(t*18.84956f);
        float pair=pulse(t,.18f,.33f,.47f)+.78f*pulse(t,.44f,.58f,.77f);
        float hit=window(t,.17f,.34f,.39f,.58f),back=pulse(t,.4f,.61f,.95f);
        float gain=id<10?.87f:id<20?.42f:attack?1:.64f;
        float lead=attack?a:b,follow=attack?hit:c,rhythm=wave;
        switch(id%10){
            case 1,6 -> {lead=pair;follow=c;rhythm=shake;}
            case 2,7 -> {lead=a;follow=attack?hit:b;rhythm=arc;}
            case 3,8 -> {lead=h;follow=attack?back:pair;rhythm=wave;}
            case 4,9 -> {lead=attack?hit:b;follow=c;rhythm=shake;}
        }
        style.accent(v,lead*gain,follow*gain,rhythm*gain,s);
        v.squeeze+=gain*(.53f*a-.38f*b+.21f*c);
        v.trail+=gain*(.19f*c-.14f*b);
        if(attack){
            v.advance+=-1.14f*a+1.68f*hit-.46f*back;
            v.squeeze+=.46f*a-.54f*hit+.26f*back;
            v.trail+=.19f*back-.18f*hit;
        }
        switch(id){
            case 0 -> {v.look+=s*.41f*arc;v.puff+=.53f*a;} // localizar o alvo
            case 1 -> {v.open+=.42f*pair;v.nod+=.17f*pair;} // aviso duplo
            case 2 -> {v.advance+=1.3f*b-.57f*a;v.lean+=.19f*b;} // arrancada
            case 3 -> {v.lower+=.73f*h;v.nod-=.23f*b;v.blink=.31f*b;} // espreita
            case 4 -> {v.twist+=.23f*s*arc;v.look-=.36f*s*arc;} // cortar a rota
            case 5 -> {v.puff+=.64f*h;v.lean-=.2f*b;v.lower-=.69f*b;} // ampliar a silhueta
            case 6 -> {v.cant+=.22f*s*b;v.advance+=.81f*pair;} // pressionar em pulsos
            case 7 -> {v.advance-=1.16f*b;v.lean-=.21f*b;v.open+=.37f*c;} // frear em guarda
            case 8 -> {v.look+=.54f*s*b;v.nod+=.23f*c;v.twist-=.16f*s*b;} // cercar por fora
            case 9 -> {v.advance+=.93f*h;v.nod+=.23f*wave;v.puff+=.44f*c;} // insistir na perseguição
            case 10 -> {v.blink=.96f*h;v.nod+=.28f*b;v.lower+=.69f*h;} // cochilar
            case 11 -> {v.look+=.61f*s*h;v.cant-=.29f*s*b;v.blink=.81f*c;} // repouso lateral
            case 12 -> {v.lean-=.17f*b;v.squeeze-=.32f*b;v.lower-=.46f*h;} // alongar
            case 13 -> {v.blink=h;v.squeeze+=.23f*wave;v.nod+=.21f*h;} // sono profundo
            case 14 -> {v.open+=.64f*b;v.blink=.88f*b;v.nod-=.36f*b;} // bocejar
            case 15 -> {v.twist+=.16f*s*arc;v.lower+=.63f*h;v.cant-=.24f*s*c;} // acomodar o peso
            case 16 -> {v.blink=.84f*pair;v.puff+=.51f*c;v.look+=.31f*s*a;} // vigiar em repouso
            case 17 -> {v.nod+=.39f*h;v.lower+=.72f*h;v.blink=window(t,.12f,.33f,.8f,1);} // adormecer
            case 18 -> {v.lower+=.38f*a-.81f*b;v.blink=.87f*a;v.nod-=.26f*b;} // despertar
            case 19 -> {v.cant+=.24f*s*arc;v.advance-=.61f*b;v.puff-=.36f*h;} // relaxar
            case 20 -> {v.lean+=.21f*b;v.nod+=.39f*h;v.look+=.22f*s*wave;} // investigar abaixo
            case 21 -> {v.cant+=.29f*s*b;v.open+=.24f*pair;v.nod+=.32f*b;} // examinar flora
            case 22 -> {v.advance+=.81f*pair;v.nod+=.37f*pair;} // tocar vegetação
            case 23 -> {v.nod-=.39f*b;v.look+=.43f*s*arc;v.puff+=.41f*c;} // olhar acima
            case 24 -> {v.nod+=.51f*b-.33f*c;v.lower+=.81f*b;v.blink=.67f*c;} // sondar a água
            case 25 -> {v.look+=.5f*s*h;v.cant+=.27f*s*b;v.advance+=.63f*c;} // saudar o tutor
            case 26 -> {v.advance+=.87f*a-.95f*b;v.lean-=.2f*b;} // testar obstáculo
            case 27 -> {v.look+=.36f*s*b;v.nod+=.49f*h;v.cant+=.26f*s*c;} // inspecionar objeto
            case 28 -> {v.look+=.59f*s*h;v.nod+=.21f*pair;v.open+=.32f*pair;} // reconhecer vizinho
            case 29 -> {v.nod+=.43f*b;v.advance-=1.18f*c;v.lean+=.19f*b;} // avaliar a borda
            case 30 -> {v.twist+=.17f*s*shake;v.blink=.82f*b;v.puff+=.53f*c;} // sacudir o corpo
            case 31 -> {v.look+=.79f*s*b;v.cant-=.28f*s*b;v.trail+=.31f*c;} // olhar para trás
            case 32 -> {v.nod+=.48f*b-.3f*a;v.open+=.29f*b;v.blink=.94f*b;} // espirrar
            case 33 -> {v.open+=.51f*pair;v.nod-=.29f*h;v.lower-=.55f*b;} // chamado
            case 34 -> {v.puff+=.67f*wave;v.cant+=.23f*s*arc;v.blink=.64f*a;} // escutar
            case 35 -> {v.trail+=.43f*wave;v.lean+=.14f*arc;v.twist-=.11f*s*wave;} // ondular o dorso
            case 36 -> {v.cant+=.34f*s*wave;v.look+=.41f*s*arc;} // trocar o foco
            case 37 -> {v.nod+=.19f*shake;v.twist+=.17f*s*wave;v.lower+=.51f*shake;} // balanço ritmado
            case 38 -> {v.advance+=1.04f*b;v.puff+=.56f*a;v.blink=.61f*c;} // curiosidade
            case 39 -> {v.lean-=.24f*b;v.nod+=.28f*c;v.squeeze-=.42f*h;} // esticar e soltar
            case 40 -> {v.advance+=1.18f*hit;v.nod+=.26f*hit;} // golpe direto
            case 41 -> {v.look+=.44f*s*(a-hit);v.twist+=.25f*s*hit;} // varredura
            case 42 -> {v.lean-=.28f*hit;v.lower-=.97f*hit;v.nod-=.29f*hit;} // golpe ascendente
            case 43 -> {v.lower+=1.04f*hit-.81f*a;v.lean+=.29f*hit;} // pancada descendente
            case 44 -> {v.advance+=1.64f*c;v.squeeze-=.52f*c;v.open+=.42f*(a+back);} // golpe duplo
            case 45 -> {v.cant+=.39f*s*hit;v.look-=.37f*s*back;v.open+=.36f*a;} // ataque oblíquo
            case 46 -> {v.lean-=.33f*hit;v.lower+=.72f*hit;v.blink=.61f*hit;} // choque de peito
            case 47 -> {v.twist+=.31f*s*(hit-back);v.look+=.35f*s*back;} // contra-ataque
            case 48 -> {v.nod+=.36f*hit;v.open+=.56f*a;v.advance-=1.19f*back;} // prender e puxar
            case 49 -> {v.advance-=1.47f*back;v.lean+=.24f*hit-.23f*back;v.twist+=.22f*s*c;} // atacar e escapar
            default -> throw new IllegalArgumentException();
        }
        v.advance*=style.reach;v.lean*=style.force;v.nod*=style.reach;
        v.lower*=style.force;v.twist*=style.force;
    }
}
