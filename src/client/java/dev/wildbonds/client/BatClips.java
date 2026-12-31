package dev.wildbonds.client;

import static dev.wildbonds.client.FrogLeap.*;

final class BatClips {
    static final int[] LENGTH={
        24,27,23,32,25,19,28,22,21,31, 58,69,64,86,66,53,54,94,43,56,
        41,48,36,26,52,40,34,44,55,29, 26,24,22,36,44,41,34,33,30,45,
        15,14,16,12,16,18,14,19,18,16
    };
    // spread abre a membrana, paw diferencia os lados, trail atrasa o punho.
    static void curve(FrogClips.Pose v,int id,float t,float s){
        boolean hit=id>=40;
        if(!hit)t+=.25f*(ease(t)-t);
        float a=pulse(t,0,.19f,.37f), b=window(t,.19f,.4f,.5f,.78f);
        float c=pulse(t,.5f,.72f,1), h=window(t,0,.26f,.66f,1);
        float wave=h*(float)Math.sin(12.56637*t), flutter=h*(float)Math.sin(18.84956*t);
        float strike=window(t,.18f,.34f,.38f,.59f);
        float after=pulse(t,.365f,.61f,.95f);
        if(hit){
            v.advance=-1.13f*a+1.77f*strike-.51f*after;
            v.squeeze=.86f*a-.74f*strike+.39f*after;
            v.spread=.29f*a-.21f*strike+.24f*after;
            v.trail=-.25f*strike+.23f*after;
        }
        switch(id){
            case 0 -> {v.look=s*(.45f*a-.31f*b);v.puff=.58f*c;} // triangular o alvo
            case 1 -> {v.nod=.23f*h;v.advance=1.1f*b;v.blink=.31f*b;} // fixar a presa
            case 2 -> {v.lean=.27f*b;v.spread=-.32f*h;v.nod=-.22f*c;} // rasante
            case 3 -> {v.spread=.57f*h;v.puff=.43f*wave;v.lower=-.9f*b;} // ampliar silhueta
            case 4 -> {v.open=.57f*b+.26f*c;v.nod=-.2f*b;v.puff=.45f*a;} // exibir presas
            case 5 -> {v.advance=-.83f*a+1.44f*b;v.trail=.55f*wave;v.lean=.22f*b;} // arrancada
            case 6 -> {v.twist=s*.32f*wave;v.paw=-s*.27f*wave;v.look=s*.26f*b;} // zigue-zague
            case 7 -> {v.cant=.26f*s*b;v.open=.4f*a;v.paw=.38f*s*c;} // ameaça lateral
            case 8 -> {v.lean=-.38f*b;v.spread=.47f*b;v.trail=.35f*c;} // freada
            case 9 -> {v.look=.65f*s*b;v.twist=.23f*s*c;v.puff=-.23f*c;} // conferir flanco
            case 10 -> {v.puff=.49f*a-.24f*b;v.look=.31f*s*c;} // vigília
            case 11 -> {v.spread=-.21f*h;v.nod=.26f*b;v.blink=.71f*c;} // fechar manto
            case 12 -> {v.paw=.32f*s*wave;v.lower=.76f*b;v.cant=.17f*s*c;} // acomodar asas
            case 13 -> {v.squeeze=.33f*wave;v.nod=.12f*wave;v.trail=.09f*c;} // respirar
            case 14 -> {v.open=.64f*b;v.blink=h;v.nod=-.3f*b;v.spread=.18f*c;} // bocejo
            case 15 -> {v.look=.54f*s*h;v.nod=.26f*b;v.paw=.41f*s*b;v.open=.18f*wave+.18f*h;} // limpar punho
            case 16 -> {v.twist=.16f*s*wave;v.cant=-.21f*s*c;v.paw=.22f*s*a;} // trocar apoio
            case 17 -> {v.blink=h;v.puff=-.42f*h;v.nod=.21f*b+.11f*c;} // adormecer
            case 18 -> {v.puff=.65f*b;v.look=.31f*s*wave;v.blink=a+c;} // acordar
            case 19 -> {v.spread=.69f*b;v.nod=-.21f*b;v.trail=.32f*c;} // distender membranas
            case 20 -> {v.nod=.49f*h;v.puff=.24f*flutter;v.advance=.79f*b;} // farejar solo
            case 21 -> {v.look=.37f*s*h;v.nod=.36f*b;v.cant=.19f*s*c;} // inspecionar flor
            case 22 -> {v.paw=.39f*s*b;v.nod=.25f*a;v.trail=.29f*c;} // roçar vegetação
            case 23 -> {v.advance=-1.12f*b;v.puff=.59f*a;v.blink=b;} // susto nas folhas
            case 24 -> {v.lower=.76f*h;v.nod=.48f*b;v.open=.2f*b;v.lean=-.12f*c;} // beber
            case 25 -> {v.look=.57f*s*h;v.nod=-.29f*b;v.puff=.42f*c;} // ouvir jogador
            case 26 -> {v.open=.27f*a+.21f*b;v.puff=.55f*wave;v.advance=-.87f*c;} // sondar parede
            case 27 -> {v.nod=.42f*h;v.paw=s*(.36f*a+.31f*c);v.look=.21f*s*b;} // tocar item
            case 28 -> {v.cant=.26f*s*wave;v.look=.52f*s*b;v.puff=.3f*h;} // acompanhar criatura
            case 29 -> {v.spread=.47f*b;v.lean=.31f*a;v.advance=-.64f*c;} // testar borda
            case 30 -> {v.blink=h;v.puff=-.19f*b;v.cant=.12f*s*c;} // piscar
            case 31 -> {v.puff=.6f*flutter;v.cant=.16f*s*wave;} // escutar
            case 32 -> {v.look=.36f*s*flutter;v.blink=.83f*b;v.puff=.36f*c;} // sacudir cabeça
            case 33 -> {v.trail=.46f*flutter;v.spread=.26f*b;v.paw=.19f*s*wave;} // vibrar pontas
            case 34 -> {v.twist=.19f*s*h;v.paw=-.29f*s*c;v.nod=.16f*a;} // compensar peso
            case 35 -> {v.look=.82f*s*b;v.twist=.19f*s*c;v.cant=-.2f*s*b;} // olhar atrás
            case 36 -> {v.spread=.32f*h;v.paw=.37f*s*b;v.nod=-.24f*c;} // esticar uma asa
            case 37 -> {v.trail=.4f*wave;v.lean=.11f*b;v.lower=.43f*c;} // ajustar cauda
            case 38 -> {v.cant=.34f*s*b;v.puff=.51f*c;v.advance=.94f*h;} // curiosidade
            case 39 -> {v.open=.31f*a+.39f*c;v.puff=.57f*wave;v.nod=-.17f*b;} // pulso duplo
            case 40 -> {v.spread+=.37f*a;v.lean=-.32f*strike;v.open=.29f*after;} // peito
            case 41 -> {v.open=.59f*a+.22f*strike;v.advance+=1.18f*strike;v.nod=.17f*after;} // morder
            case 42 -> {v.twist=.47f*s*strike;v.paw=.55f*s*strike;v.look=-.27f*s*after;} // varrer
            case 43 -> {v.nod=-.22f*a+.39f*strike;v.blink=.69f*strike;} // cabeçada
            case 44 -> {v.advance+=1.6f*strike;v.lean=.22f*strike;v.open=.36f*strike;} // bote
            case 45 -> {v.lean=.5f*strike-.32f*after;v.lower=1.14f*strike;v.spread+=.42f*after;} // mergulho
            case 46 -> {v.paw=s*(.45f*a-.55f*strike);v.cant=.32f*s*strike;v.trail+=.46f*after;} // punho alar
            case 47 -> {v.lower=-1.27f*a+1.16f*strike;v.spread+=.58f*strike;v.nod=.28f*after;} // pancada
            case 48 -> {v.look=.32f*s*(strike-c);v.open=.43f*strike+.4f*c;v.paw=.4f*s*c;} // mordida dupla
            case 49 -> {v.advance-=1.4f*after;v.spread+=.52f*after;v.twist=-.28f*s*c;} // recuo em curva
            default -> throw new IllegalArgumentException();
        }
        if(!hit){
            float gain=id<10?1:id<20?.36f:.65f;
            v.squeeze+=gain*(.54f*a-.37f*b+.22f*c);
            v.advance+=gain*(-.45f*a+.51f*b);
            v.trail+=gain*(.21f*c-.157f*b);
        }
    }
}
