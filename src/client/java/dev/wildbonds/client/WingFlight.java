package dev.wildbonds.client;

/** Mesma interface de pose para a IK, com ciclos de asa independentes. */
abstract class WingFlight {
    static final class Channel {
        float last,value;
        void step(float target,float k){last=value;value+=k*(target-value);}
        float at(float d){return last+(value-last)*d;}
    }
    float flight,hang,bank,pitch,bob,fold,beat,wrist,camber,tail,stretch,brake;
    abstract void sample(float delta);
}
