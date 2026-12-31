package dev.wildbonds.client;

import static dev.wildbonds.client.FrogLeap.*;

final class ParrotClips {
    static final int[] LENGTH={
        26,29,21,30,24,32,25,29,26,27, 60,67,48,76,62,54,66,81,42,57,
        39,41,36,38,53,42,37,35,46,39, 47,43,37,53,34,31,36,48,32,45,
        14,18,16,19,16,15,20,17,16,18
    };
    // puff ergue a crista, paw diferencia as asas e libera o pé dianteiro.
    static void curve(FrogClips.Pose v,int id,float t,float s){
        if(id<40)t+=.31f*(ease(t)-t);
        float a=pulse(t,0,.18f,.36f),b=window(t,.18f,.38f,.52f,.79f),c=pulse(t,.52f,.76f,1);
        float h=window(t,0,.24f,.69f,1),arc=h*(float)Math.sin(6.283185*t);
        float w=h*(float)Math.sin(12.56637*t),shake=h*(float)Math.sin(18.84956*t);
        float call=pulse(t,.21f,.36f,.49f)+.71f*pulse(t,.46f,.58f,.74f);
        float hit=window(t,.16f,.33f,.37f,.57f),after=pulse(t,.39f,.61f,.95f);
        if(id>=40){
            v.advance=-1.28f*a+1.84f*hit-.64f*after;
            v.squeeze=.92f*a-.84f*hit+.35f*after;
            v.spread=.31f*a-.19f*hit+.28f*after;
            v.trail=.18f*a-.28f*hit+.19f*after;
            v.puff=.47f*a-.29f*hit;
        }else{
            float gain=id<10?1:id<20?.31f:.68f;
            v.advance=gain*(-.64f*a+.73f*b);
            v.squeeze=gain*(.59f*a-.43f*b+.21f*c);
            v.trail=gain*(.18f*c-.16f*b);
        }
        switch(id){
            case 0 -> {v.puff=.91f*h;v.nod=-.27f*a+.23f*b;v.blink=.34f*b;} // crista em alerta
            case 1 -> {v.open=.69f*call;v.lean=-.23f*b;v.puff=.48f*call;v.spread=.44f*c;} // grito de aviso
            case 2 -> {v.advance+=1.38f*b;v.lean=.28f*b;v.trail-=.29f*c;} // arrancada curta
            case 3 -> {v.twist=.48f*s*arc;v.look=-.42f*s*arc;v.paw=.33f*s*w;} // cortar a rota
            case 4 -> {v.nod=.24f*h;v.look=.49f*s*(a-c);v.cant=.29f*s*b;} // mirar de perfil
            case 5 -> {v.spread=.72f*h;v.puff=.71f*b;v.open=.4f*c;v.lower=-.87f*b;} // exibir envergadura
            case 6 -> {v.lower=1.26f*b;v.lean=.31f*a-.28f*c;v.spread=-.31f*b;} // rente ao solo
            case 7 -> {v.twist=.43f*s*b;v.paw=-.51f*s*b;v.look=.52f*s*c;v.nod=.24f*a;} // fechar a curva
            case 8 -> {v.open=.56f*call;v.nod=.31f*call;v.advance+=.74f*call;} // estalar o bico
            case 9 -> {v.lean=-.39f*b;v.advance-=1.32f*b;v.spread=.53f*h;v.puff=.58f*c;} // freio de ameaça
            case 10 -> {v.nod=.32f*h;v.blink=.92f*h;v.lower=.68f*b;} // cochilar
            case 11 -> {v.look=1.19f*s*h;v.cant=-.41f*s*b;v.spread=.31f*b;v.blink=h;} // bico sob a asa
            case 12 -> {v.paw=.76f*s*h;v.twist=-.17f*s*b;v.blink=.72f*c;} // recolher um pé
            case 13 -> {v.nod=.24f*h+.09f*w;v.lower=.56f*h+.18f*w;v.blink=h;v.squeeze+=.23f*w;} // sono profundo
            case 14 -> {v.nod=-.49f*b+.21f*c;v.open=.73f*b;v.blink=.96f*b;v.puff=.38f*c;} // bocejar
            case 15 -> {v.spread=.68f*b;v.paw=.43f*s*b;v.look=-.53f*s*b;v.lean=.18f*c;} // alongar a asa
            case 16 -> {v.cant=.23f*s*arc;v.puff=-.49f*h;v.lower=.72f*h;v.blink=.72f*call;} // assentar as penas
            case 17 -> {v.look=.62f*s*b;v.blink=window(t,.13f,.31f,.8f,1);v.nod=.43f*h;v.puff=-.56f*h;} // adormecer
            case 18 -> {v.blink=.91f*a;v.lower=.45f*a-.84f*b;v.nod=-.29f*b;v.puff=.83f*c;v.spread=.57f*b;} // despertar
            case 19 -> {v.twist=.14f*s*w;v.trail+=.32f*arc;v.look=.46f*s*c;v.blink=.66f*b;} // equilibrar no poleiro
            case 20 -> {v.nod=.57f*call;v.lean=.28f*call;v.lower=.8f*call;v.open=.26f*call;} // ciscar e bicar
            case 21 -> {v.nod=.41f*b;v.cant=.35f*s*h;v.open=.38f*call;v.puff=.41f*c;} // provar uma pétala
            case 22 -> {v.paw=.86f*s*b;v.look=.34f*s*b;v.nod=.39f*c;v.twist=-.18f*s*b;} // afastar um broto
            case 23 -> {v.nod=-.39f*h;v.look=.57f*s*arc;v.puff=.61f*a;v.open=.31f*c;} // procurar entre folhas
            case 24 -> {v.nod=.64f*b-.49f*c;v.lower=.92f*b;v.open=.27f*b;v.blink=.73f*c;} // beber e engolir
            case 25 -> {v.look=.44f*s*h;v.cant=.43f*s*arc;v.open=.34f*call;v.puff=.49f*call;} // cumprimentar tutor
            case 26 -> {v.advance+=1.13f*call;v.nod=.31f*call;v.open=.29f*w+.29f*h;v.blink=.68f*c;} // testar a casca
            case 27 -> {v.nod=.54f*b;v.look=.39f*s*b;v.paw=.57f*s*c;v.cant=.24f*s*a;} // examinar objeto
            case 28 -> {v.look=.61f*s*h;v.open=.61f*call;v.nod=-.24f*call;v.spread=.41f*c;} // chamar o bando
            case 29 -> {v.lean=.32f*b;v.nod=.52f*b;v.advance-=1.22f*c;v.spread=.49f*c;} // espiar a beirada
            case 30 -> {v.nod=.31f*shake;v.twist=.22f*s*w;v.lower=.48f*shake;v.puff=.53f*h;} // dança de cabeça
            case 31 -> {v.look=1.08f*s*h;v.nod=.26f*shake;v.spread=.46f*h;v.open=.31f*call;} // alisar as penas
            case 32 -> {v.paw=.96f*s*h;v.cant=.42f*s*b;v.blink=.81f*b;v.nod=.16f*shake;} // coçar a face
            case 33 -> {v.nod=-.34f*h;v.open=.56f*call+.32f*c;v.puff=.45f*w;v.trail+=.24f*arc;} // ensaiar um canto
            case 34 -> {v.twist=.29f*s*shake;v.spread=.53f*b;v.blink=.92f*b;v.puff=.61f*c;} // sacudir a plumagem
            case 35 -> {v.look=.68f*s*arc;v.cant=.44f*s*w;v.advance+=.93f*b;} // trocar o olho atento
            case 36 -> {v.trail+=.39f*w;v.lean=.21f*b;v.spread=.34f*arc;v.look=-.71f*s*c;} // abanar a cauda
            case 37 -> {v.paw=.52f*s*arc;v.spread=.73f*h;v.lower=-.64f*b;v.nod=-.27f*c;} // abrir as primárias
            case 38 -> {v.nod=-.31f*a+.47f*b;v.open=.41f*b;v.blink=.99f*b;v.puff=.65f*c;} // espirrar
            case 39 -> {v.puff=.86f*call;v.cant=.31f*s*c;v.nod=.24f*arc;v.blink=.71f*a;} // ondular a crista
            case 40 -> {v.nod=-.26f*a+.46f*hit;v.advance+=1.62f*hit;v.open=.41f*a;} // bicada direta
            case 41 -> {v.lower=-1.41f*a+1.39f*hit;v.lean=.53f*hit-.43f*after;v.spread+=.52f*after;} // mergulho de caça
            case 42 -> {v.paw=.97f*s*hit;v.lean=-.36f*hit;v.twist=.41f*s*after;} // garra de frente
            case 43 -> {v.open=.44f*(a+after);v.nod=.38f*(hit+c);v.advance+=1.81f*c;v.squeeze-=.58f*c;} // bicada dupla
            case 44 -> {v.twist=.53f*s*hit;v.paw=-.81f*s*hit;v.spread+=.71f*hit;v.look=.38f*s*after;} // golpe de asa
            case 45 -> {v.lean=-.41f*hit;v.nod=.28f*a-.49f*hit;v.lower=-1.35f*hit;v.open=.34f*hit;} // bico ascendente
            case 46 -> {v.twist=.47f*s*(hit-after);v.paw=.88f*s*(hit-after);v.spread+=.46f*after;} // garras cruzadas
            case 47 -> {v.look=.61f*s*a-.46f*s*hit;v.cant=.42f*s*hit;v.open=.59f*a;v.advance+=.93f*hit;} // mordida lateral
            case 48 -> {v.lean=-.43f*hit;v.lower=.91f*hit;v.spread+=.76f*hit;v.blink=.67f*hit;} // choque de peito
            case 49 -> {v.advance-=1.79f*after;v.twist=-.52f*s*after;v.lean=.31f*hit-.36f*after;v.spread+=.55f*after;} // atacar e subir
            default -> throw new IllegalArgumentException();
        }
    }
}
