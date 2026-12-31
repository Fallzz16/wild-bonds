package dev.wildbonds.client;

/**
 * Janela retangular visível de uma face. Em cada eixo da caixa que a cobre,
 * a posição projetada é o + u * s + v * t. Uma faixa só sai se as duas
 * pontas e todo o intervalo entre elas estiverem dentro do volume opaco.
 * O resultado tem no máximo um quad, mesmo num encontro de várias peças.
 */
final class FaceWindow {
    private final float[] o=new float[3],s=new float[3],t=new float[3],r=new float[3];
    float left,right,top,bottom;
    void reset(){
        left=top=0;
        right=bottom=1;
    }
    boolean plane(int i,float start,float u,float v,float limit){
        float low=start+Math.min(u,0)+Math.min(v,0);
        float high=start+Math.max(u,0)+Math.max(v,0);
        if(limit<=0 || low>=limit || high<=-limit)return false;
        o[i]=start;s[i]=u;t[i]=v;r[i]=limit;
        return true;
    }
    boolean empty(){return right<=left || bottom<=top;}
    boolean full(){return left==0 && top==0 && right==1 && bottom==1;}
    void trim(){
        trimAxis(s,t,true);
        if(!empty())trimAxis(t,s,false);
    }
    private void trimAxis(float[] along,float[] across,boolean horizontal){
        float lo=horizontal?left:top,hi=horizontal?right:bottom;
        float a=horizontal?top:left,b=horizontal?bottom:right;
        float start=lo,end=hi;
        for(int i=0;i<3;i++){
            float min=-r[i]-o[i]-Math.min(a*across[i],b*across[i]);
            float max= r[i]-o[i]-Math.max(a*across[i],b*across[i]);
            if(min>max)return;
            float d=along[i];
            if(Math.abs(d)<1e-7f){
                if(min>0 || max<0)return;
            }else{
                lo=Math.max(lo,(d>0?min:max)/d);
                hi=Math.min(hi,(d>0?max:min)/d);
                if(hi<=lo)return;
            }
        }
        // Um recorte no meio da peça exigiria dividir o quad. Preserve-o.
        if(lo==start){
            if(horizontal)left=hi;else top=hi;
        }else if(hi==end){
            if(horizontal)right=lo;else bottom=lo;
        }
    }
}
