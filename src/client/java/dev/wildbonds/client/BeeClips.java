package dev.wildbonds.client;

import static dev.wildbonds.client.FrogLeap.*;

final class BeeClips {
    static final int[] LENGTH={
        28,22,25,32,23,27,30,24,33,29, 58,64,51,74,67,52,59,84,41,69,
        37,64,35,34,50,39,41,42,46,31, 53,37,35,51,48,32,29,42,39,34,
        16,14,18,15,17,19,16,18,20,17
    };
    // puff move as antenas, paw estende a pata dianteira e abre a asa do mesmo lado.
    static void curve(FrogClips.Pose v,int id,float t,float s){
        if(id<40)t+=.32f*(ease(t)-t);
        float a=pulse(t,0,.19f,.36f),b=window(t,.17f,.38f,.54f,.8f),c=pulse(t,.53f,.76f,1);
        float h=window(t,0,.24f,.67f,1),w=h*(float)Math.sin(12.56637*t);
        float buzz=h*(float)Math.sin(25.13274*t),arc=h*(float)Math.sin(6.283185*t);
        float hit=window(t,.17f,.33f,.39f,.56f), recoil=pulse(t,.39f,.59f,.94f);
        if(id>=40){
            v.advance=-1.23f*a+1.92f*hit-.69f*recoil;
            v.squeeze=.89f*a-.83f*hit+.41f*recoil;
            v.spread=.41f*a-.24f*hit+.19f*recoil;
            v.puff=.55f*a-.38f*hit;
            v.trail=.17f*a-.33f*hit+.24f*recoil;
        }else{
            float gain=id<10?1:id<20?.32f:.68f;
            v.squeeze=gain*(.62f*a-.44f*b+.27f*c);
            v.advance=gain*(-.53f*a+.67f*b);
            v.trail=gain*(.24f*c-.15f*b);
        }
        switch(id){
            case 0 -> {v.look=.48f*s*arc;v.puff=.76f*b;v.cant=-.18f*s*c;} // cercar o alvo
            case 1 -> {v.lean=.31f*b;v.paw=.37f*s*c;v.advance+=1.1f*b;} // arrancada
            case 2 -> {v.twist=.39f*s*w;v.look=-.31f*s*w;v.lower=.58f*arc;} // desviar em S
            case 3 -> {v.spread=.58f*h;v.puff=.49f*buzz;v.lean=-.2f*b;} // alarme do enxame
            case 4 -> {v.lower=1.03f*b;v.nod=-.3f*b;v.lean=.26f*a-.28f*c;} // rasante
            case 5 -> {v.nod=.3f*b;v.look=.4f*s*a;v.blink=.43f*h;v.puff=-.51f*b;} // medir distância
            case 6 -> {v.twist=.45f*s*b;v.paw=-.47f*s*h;v.look=.59f*s*c;} // fechar o flanco
            case 7 -> {v.advance-=1.24f*b;v.lean=-.43f*b;v.spread=.55f*c;} // frear e mirar
            case 8 -> {v.open=.44f*b;v.nod=.18f*w;v.puff=.67f*arc;v.lower=.42f*buzz;} // vibrar a mandíbula
            case 9 -> {v.lean=-.42f*a+.41f*b;v.lower=-1.34f*a+.57f*c;v.paw=.36f*s*b;} // ganhar altura
            case 10 -> {v.blink=.92f*h;v.nod=.32f*b;v.lower=.71f*h;} // cochilo curto
            case 11 -> {v.cant=.37f*s*b;v.look=.58f*s*h;v.puff=.39f*c;} // deitar a cabeça
            case 12 -> {v.spread=.44f*a+.21f*c;v.paw=-.28f*s*b;v.blink=.75f*b;} // acomodar as asas
            case 13 -> {v.blink=h;v.lower=.44f*h+.17f*w;v.squeeze+=.27f*w;v.nod=.23f*h;} // respirar dormindo
            case 14 -> {v.open=.67f*b;v.nod=-.42f*b+.24f*c;v.blink=.97f*b;v.puff=.6f*b;} // bocejo
            case 15 -> {v.paw=.87f*s*b;v.nod=.36f*b;v.look=.26f*s*b;v.puff=.45f*w;} // pentear antena
            case 16 -> {v.twist=.16f*s*arc;v.lower=.58f*h;v.cant=-.24f*s*c;} // ajeitar o apoio
            case 17 -> {v.blink=window(t,.14f,.35f,.79f,1);v.nod=.37f*h;v.puff=.77f*h;v.lower=.89f*h;} // pegar no sono
            case 18 -> {v.lower=.43f*a-.55f*b;v.nod=.27f*a-.26f*b;v.spread=.62f*b;v.puff=-.49f*c;} // despertar
            case 19 -> {v.blink=.9f*a+.84f*c;v.puff=.18f*buzz;v.look=.24f*s*b;} // vigília tranquila
            case 20 -> {v.nod=.52f*h;v.puff=.47f*w;v.look=.34f*s*arc;} // sondar o chão
            case 21 -> {v.lower=.86f*h;v.nod=.57f*h+.13f*buzz;v.open=.31f*b;v.paw=.53f*s*b;v.puff=-.44f*h;} // colher néctar
            case 22 -> {v.paw=.8f*s*b;v.cant=.25f*s*b;v.puff=.43f*c;} // tocar um broto
            case 23 -> {v.look=.45f*s*b;v.nod=-.35f*h;v.twist=.28f*s*c;v.puff=.55f*w;} // espiar folhagem
            case 24 -> {v.nod=.53f*b;v.lower=1.1f*b;v.open=.38f*b;v.blink=.89f*c;v.lean=-.24f*c;} // beber na margem
            case 25 -> {v.look=.52f*s*b;v.cant=.34f*s*c;v.puff=.59f*arc;v.advance+=.74f*h;} // reconhecer tutor
            case 26 -> {v.advance+=.84f*a-1.2f*b;v.puff=.84f*b;v.lean=-.27f*b;} // testar superfície
            case 27 -> {v.nod=.37f*b;v.look=.45f*s*h;v.paw=.73f*s*c;v.lower=.69f*b;} // cutucar objeto
            case 28 -> {v.puff=.73f*w;v.nod=.24f*w;v.look=.57f*s*h;v.spread=.42f*b;} // saudar vizinho
            case 29 -> {v.nod=.49f*b;v.lean=.24f*b;v.advance-=1.3f*c;v.spread=.42f*c;} // avaliar desnível
            case 30 -> {v.twist=.38f*s*arc;v.look=.45f*s*w;v.advance+=1.3f*w;v.lower=.68f*arc;} // dança em oito
            case 31 -> {v.twist=.23f*s*buzz;v.spread=.32f*h;v.blink=.81f*b;v.puff=.39f*w;} // sacudir pólen
            case 32 -> {v.paw=.87f*s*b;v.cant=.34f*s*h;v.blink=.91f*b;v.nod=.13f*buzz;} // limpar o olho
            case 33 -> {v.look=.94f*s*b;v.cant=-.33f*s*h;v.paw=-.41f*s*c;v.nod=.27f*b;} // conferir alforje
            case 34 -> {v.paw=.47f*s*arc;v.spread=.71f*h;v.lower=-.54f*b;v.lean=-.16f*b;} // abrir os dois pares
            case 35 -> {v.puff=.79f*w;v.cant=.24f*s*c;v.blink=.78f*a;} // cruzar antenas
            case 36 -> {v.nod=-.38f*a+.57f*b;v.open=.48f*b;v.blink=.99f*b;v.lower=.65f*b;} // espirrar
            case 37 -> {v.twist=.32f*s*w;v.trail+=.29f*buzz;v.lean=.15f*arc;v.look=-.21f*s*w;} // abanar abdômen
            case 38 -> {v.spread=.31f*buzz;v.paw=.48f*s*w;v.squeeze+=.26f*w;} // aquecer as asas
            case 39 -> {v.puff=-.57f*a;v.nod=-.36f*b;v.look=.68f*s*c;v.lower=-.43f*b;} // farejar a brisa
            case 40 -> {v.lean=-.85f*hit+.26f*recoil;v.nod=.58f*hit;v.lower=.61f*hit;} // ferroada frontal
            case 41 -> {v.open=.63f*a+.37f*hit;v.nod=.3f*hit;v.advance+=1.28f*hit;} // mordida rápida
            case 42 -> {v.twist=.68f*s*hit;v.lean=-.58f*hit;v.look=-.43f*s*recoil;} // ferrão lateral
            case 43 -> {v.nod=-.31f*a+.49f*hit;v.blink=.94f*hit;v.advance+=.82f*hit;} // cabeçada
            case 44 -> {v.paw=1.08f*s*hit;v.cant=.38f*s*hit;v.twist=-.39f*s*recoil;} // golpe de pata
            case 45 -> {v.lower=-1.34f*a+1.63f*hit;v.lean=.55f*hit-.46f*recoil;v.spread+=.51f*recoil;} // mergulho
            case 46 -> {v.lean=-.54f*hit;v.lower=-1.48f*hit;v.paw=.64f*s*hit;v.open=.33f*recoil;} // golpe ascendente
            case 47 -> {v.twist=.52f*s*(hit-recoil);v.paw=.83f*s*(hit-recoil);v.look=.44f*s*recoil;} // pinça cruzada
            case 48 -> {v.advance+=1.57f*c;v.lean=-.61f*(hit+c);v.squeeze-=.56f*c;v.nod=.39f*c;} // ferroada dupla
            case 49 -> {v.twist=-.49f*s*recoil;v.advance-=1.65f*recoil;v.spread+=.63f*recoil;v.lean=.29f*hit;} // atacar e escapar
            default -> throw new IllegalArgumentException();
        }
    }
}
