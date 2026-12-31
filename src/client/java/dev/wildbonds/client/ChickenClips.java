package dev.wildbonds.client;

import static dev.wildbonds.client.FrogLeap.*;

final class ChickenClips {
    static final int[] LENGTH={
        24,26,22,31,30,25,28,21,32,27, 65,56,48,78,64,61,59,87,43,60,
        49,35,46,42,55,37,39,41,44,33, 41,45,32,50,38,42,35,48,37,52,
        14,17,18,15,19,16,20,16,17,19
    };
    // A pata escolhida fica livre durante o gesto. O outro apoio continua na IK.
    static void curve(FrogClips.Pose v,int id,float t,float s){
        if(id<40)t+=.28f*(ease(t)-t);
        float a=pulse(t,0,.18f,.36f),b=window(t,.18f,.38f,.52f,.79f),c=pulse(t,.52f,.76f,1);
        float h=window(t,0,.24f,.69f,1),arc=h*(float)Math.sin(6.283185*t);
        float w=h*(float)Math.sin(12.56637*t),shake=h*(float)Math.sin(18.84956*t);
        float note=pulse(t,.22f,.32f,.44f)+.7f*pulse(t,.45f,.56f,.68f);
        float peck=pulse(t,.15f,.3f,.46f)+pulse(t,.41f,.56f,.73f);
        float hit=window(t,.17f,.32f,.38f,.56f),back=pulse(t,.4f,.61f,.96f);
        if(id>=40){
            v.advance=-1.16f*a+1.72f*hit-.62f*back;
            v.squeeze=.93f*a-.77f*hit+.39f*back;
            v.trail=.16f*a-.28f*hit+.24f*back;
            v.spread=.38f*a-.16f*hit+.32f*back;
            v.puff=.53f*a-.31f*hit;
        }else{
            float g=id<10?1:id<20?.36f:.7f;
            v.squeeze=g*(.56f*a-.39f*b+.23f*c);
            v.advance=g*(-.51f*a+.68f*b);
            v.trail=g*(.18f*c-.13f*b);
        }
        switch(id){
            case 0 -> {v.puff=.94f*h;v.look=.38f*s*arc;v.nod=.19f*b;} // eriçar a crista
            case 1 -> {v.nod=.27f*note;v.open=.61f*note;v.advance+=.74f*note;} // cacarejo de alerta
            case 2 -> {v.lean=.29f*b;v.advance+=1.31f*b;v.spread=.36f*c;} // disparada
            case 3 -> {v.spread=.75f*h;v.puff=.63f*b;v.lower=-.74f*b;v.lean=-.24f*h;} // inflar o peito
            case 4 -> {v.twist=.26f*s*arc;v.look=-.38f*s*arc;v.spread=.42f*w;} // cercar em zigue-zague
            case 5 -> {v.look=.58f*s*h;v.cant=.31f*s*b;v.blink=.41f*b;v.puff=.51f*c;} // mirar de lado
            case 6 -> {v.lean=.27f*b;v.lower=.85f*h;v.spread=.58f*b;v.nod=-.26f*h;} // correr rente ao chão
            case 7 -> {v.open=.49f*a;v.nod=-.24f*a+.39f*b;v.advance+=1.02f*b;} // ameaçar bicada
            case 8 -> {v.lean=-.27f*b;v.spread=.53f*h+.24f*shake;v.puff=.51f*arc;} // bater asas em desafio
            case 9 -> {v.advance-=1.29f*b;v.lean=-.38f*b;v.spread=.68f*c;v.nod=.29f*c;} // brecar e encarar
            case 10 -> {v.blink=.95f*h;v.lower=.85f*b;v.nod=.41f*b;v.puff=-.44f*h;} // cochilo no ninho
            case 11 -> {v.look=1.26f*s*h;v.cant=-.32f*s*b;v.blink=.93f*b;v.spread=.29f*h;} // esconder o bico
            case 12 -> {v.paw=.79f*s*h;v.twist=-.14f*s*h;v.nod=.25f*c;} // descansar um pé
            case 13 -> {v.blink=h;v.nod=.29f*h+.08f*w;v.lower=.53f*h+.18f*w;v.squeeze+=.21f*w;} // sono tranquilo
            case 14 -> {v.spread=.32f*arc;v.lower=.78f*h;v.twist=.13f*s*w;v.blink=.69f*c;} // ajeitar a cama
            case 15 -> {v.open=.71f*b;v.nod=-.53f*b+.28f*c;v.blink=.92f*b;v.puff=.39f*c;} // bocejar
            case 16 -> {v.look=.85f*s*b;v.paw=-.44f*s*h;v.spread=.59f*b;v.lean=.21f*c;} // espreguiçar de lado
            case 17 -> {v.blink=window(t,.11f,.32f,.81f,1);v.nod=.48f*h;v.lower=.92f*h;v.puff=-.52f*h;} // adormecer
            case 18 -> {v.blink=.83f*a;v.lower=.51f*a-.76f*b;v.puff=.84f*b;v.spread=.51f*c;} // acordar de supetão
            case 19 -> {v.nod=.26f*arc;v.cant=.25f*s*h;v.blink=.82f*note;v.look=.36f*s*c;} // vigiar sonolenta
            case 20 -> {v.paw=.96f*s*peck;v.lean=.24f*h;v.nod=.45f*c;v.advance-=.95f*peck;} // ciscar duas vezes
            case 21 -> {v.cant=.31f*s*b;v.nod=.52f*b;v.open=.35f*note;v.lean=.34f*h;} // beliscar pétalas
            case 22 -> {v.paw=.83f*s*a;v.nod=.66f*peck;v.lean=.49f*b;v.lower=.91f*peck;} // buscar sementes
            case 23 -> {v.nod=-.45f*b;v.look=.53f*s*arc;v.open=.31f*c;v.puff=.52f*a;} // espiar a folhagem
            case 24 -> {v.lean=.51f*b;v.nod=.63f*b-.62f*c;v.lower=1.32f*b;v.blink=.85f*c;v.open=.32f*b;} // beber e engolir
            case 25 -> {v.look=.47f*s*h;v.nod=.21f*note;v.puff=.59f*note;v.open=.36f*note;} // reconhecer tutor
            case 26 -> {v.advance+=1.44f*peck;v.nod=.31f*peck;v.blink=.52f*note;} // testar superfície
            case 27 -> {v.look=.44f*s*b;v.cant=.41f*s*a;v.lean=.46f*h;v.nod=.51f*c;v.open=.34f*c;} // investigar item
            case 28 -> {v.open=.62f*note;v.puff=.67f*h;v.look=.61f*s*b;v.spread=.34f*c;} // reunir o bando
            case 29 -> {v.nod=.57f*b;v.lean=.26f*b;v.paw=.51f*s*c;v.advance-=1.29f*c;} // testar a beirada
            case 30 -> {v.nod=.31f*shake;v.puff=.62f*w;v.open=.38f*note;v.lower=.48f*shake;} // gingar a cabeça
            case 31 -> {v.look=1.16f*s*h;v.nod=.21f*shake;v.spread=.48f*b;v.open=.29f*note;} // pentear a asa
            case 32 -> {v.paw=1.12f*s*h;v.cant=.51f*s*b;v.blink=.87f*b;v.nod=.15f*shake;} // coçar a bochecha
            case 33 -> {v.lean=-.33f*b;v.nod=-.39f*h;v.open=.74f*b+.31f*c;v.puff=.81f*h;v.spread=.42f*a;} // canto de alvorada
            case 34 -> {v.spread=.47f*h+.29f*shake;v.twist=.22f*s*shake;v.blink=.79f*b;} // sacudir as penas
            case 35 -> {v.lower=1.12f*h;v.twist=.28f*s*arc;v.spread=.63f*b;v.paw=.47f*s*w;} // banho de poeira
            case 36 -> {v.look=.67f*s*arc;v.cant=.39f*s*w;v.advance+=.76f*b;} // alternar o olhar
            case 37 -> {v.trail+=.38f*shake;v.lean=.28f*b;v.look=-.89f*s*c;v.spread=.32f*arc;} // abanar a cauda
            case 38 -> {v.nod=-.29f*a+.56f*b;v.open=.39f*b;v.blink=.98f*b;v.puff=.69f*c;} // espirrar
            case 39 -> {v.paw=.51f*s*arc;v.spread=.82f*h;v.lower=-.61f*b;v.nod=-.24f*c;} // arejar as asas
            case 40 -> {v.advance+=1.74f*hit;v.nod=-.27f*a+.48f*hit;v.open=.4f*a;} // bicada de estalo
            case 41 -> {v.paw=1.22f*s*hit;v.lean=-.48f*hit;v.spread+=.54f*hit;} // espora frontal
            case 42 -> {v.nod=.44f*(hit+c);v.advance+=1.86f*c;v.open=.43f*(a+back);v.squeeze-=.59f*c;} // bicada dupla
            case 43 -> {v.lean=-.41f*hit;v.lower=.83f*hit;v.spread+=.67f*hit;v.blink=.74f*hit;} // peitada
            case 44 -> {v.twist=.39f*s*(hit-back);v.paw=1.08f*s*(hit-back);v.lean=-.31f*h;} // chutes alternados
            case 45 -> {v.twist=.47f*s*hit;v.spread+=.81f*hit;v.paw=-.64f*s*hit;v.look=.31f*s*back;} // golpe de asa
            case 46 -> {v.lower=-1.24f*a+1.33f*hit;v.lean=.52f*hit-.31f*back;v.spread+=.61f*back;} // bote de cima
            case 47 -> {v.lean=-.29f*hit;v.lower=-1.04f*hit;v.nod=.36f*a-.56f*hit;v.open=.29f*hit;} // bico ascendente
            case 48 -> {v.look=.58f*s*a-.48f*s*hit;v.cant=.32f*s*hit;v.open=.56f*a;v.advance+=.89f*hit;} // pinçada lateral
            case 49 -> {v.advance-=1.65f*back;v.spread+=.61f*back;v.lean=.34f*hit-.42f*back;v.twist=-.29f*s*c;} // bicar e recuar
            default -> throw new IllegalArgumentException();
        }
    }
}
