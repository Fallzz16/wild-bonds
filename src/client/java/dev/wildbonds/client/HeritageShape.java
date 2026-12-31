package dev.wildbonds.client;

import java.util.*;

/** Desenho dos dois estágios em unidades de modelo. O exportador usa a mesma ordem de UV do jogo. */
class HeritageShape extends dev.wildbonds.mount.HeritageFrame {
    final ArrayList<Piece> pieces=new ArrayList<>();
    private final Atlas atlas;
    void releaseUV(){atlas.slots.clear();}
    record Region(String group,int color,int w,int h,int d){}
    record Spot(int u,int v){}
    record Piece(String part,Spot spot,float x,float y,float z,int w,int h,int d,float pitch,float yaw,float roll,float sx,float sy,float sz){}
    static final class Atlas {
        final Map<Region,Spot> slots=new LinkedHashMap<>();
        int x,y,row;
        Spot reserve(Region key){
            int span=2*(key.w+key.d);
            if(x+span>512){x=0;y+=row;row=0;}
            var spot=new Spot(x,y);
            x+=span;
            row=Math.max(row,key.h+key.d);
            if(y+row>512)throw new IllegalArgumentException("Atlas insuficiente");
            return spot;
        }
    }
    private int dye(String id){return a.equals(id)?4:5;}
    HeritageShape(String a,String b,boolean young,Atlas atlas) {
        super(a,b,young);
        this.atlas=atlas;
        torso();mantle();head();limbs();tail();contours();kit();estuary();
    }
    private void box(String part,int color,double x,double y,double z,int w,int h,int d,double...angles) {
        fitted(part,color,x,y,z,w,h,d,1,1,1,angles);
    }
    // A peça usa o retângulo de textura original mesmo quando muda a proporção.
    // Reserve inclusive as ilhas antigas para manter o mesmo mapa UV nas duas idades.
    private void reserve(String bone,int color,int w,int h,int d){
        atlas.slots.computeIfAbsent(new Region(bone,color,w,h,d),atlas::reserve);
    }
    private void fitted(String part,int color,double x,double y,double z,int w,int h,int d,
                        double sx,double sy,double sz,double...angles) {
        var key=new Region(part,color,w,h,d);
        var uv=atlas.slots.computeIfAbsent(key,atlas::reserve);
        // Três pares em 10 unidades de comprimento. Cada fila dispõe de 3,1.
        // Reduzir a profundidade inclui as unhas, sem mexer na sola ou na articulação.
        if(young && rows==3 && has("sniffer") && !air && !water && !swimmer &&
                (part.equals("fore")||part.equals("hind"))){
            double length=part.equals("fore")?.66:hopper?.55:.71;
            z*=length;
            sz*=length;
            sx*=part.equals("fore")?.86:.95;
            if(part.equals("fore")&&h>2)sz*=.96;
        }
        // Folga entre as pontas na fase de passagem das passadas curtas.
        if(part.equals("fore") && young && has("polar_bear") && has("parrot") && w==1 && h==1 && d==2){
            sz*=.82;
            z+=.08;
        }
        if(part.equals("hind") && !young && has("ravager") && has("chicken") && w==6 && h==2 && d==6){
            sx*=.92;
            sy*=.93;
            sz*=.89;
            z+=.04;
            // Calcanhar chanfrado. O ponto inferior permanece na altura original.
            angles=new double[]{1.8};
            double tilt=Math.toRadians(angles[0]);
            y+=h*.5*(1-sy*Math.cos(tilt))-d*.5*sz*Math.sin(tilt);
        }
        pieces.add(new Piece(part,uv,(float)x,(float)y,(float)z,w,h,d,rad(angles,0),rad(angles,1),rad(angles,2),(float)sx,(float)sy,(float)sz));
    }
    private static float rad(double[] a,int index){return a.length>index?(float)Math.toRadians(a[index]):0;}
    private void both(String part,int color,double x,double y,double z,int w,int h,int d,double...angles) {
        for(int k=-1;k<=1;k+=2) box(part,color,k*x,y,z,w,h,d,angles.length>0?angles[0]:0,
                angles.length>1?k*angles[1]:0,angles.length>2?k*angles[2]:0);
    }

    // As peças articuladas abaixo usam os mesmos pivôs nas duas idades.
    private void estuary(){
        double x=width*.5, y=-height*.5, rear=depth*.5;
        if(has("axolotl")){
            // Três ramos branquiais de cada lado, com franjas em leque.
            for(int i=0;i<3;i++){
                double arc=(i-1)*1.69;
                int len=young?3:4+(i==1?1:0);
                box("gill",5,len*.46,arc,1.08,len,1,2,0,-26,(i-1)*26);
                for(int j=1;j<=len;j++){
                    double z=.19+j*.41;
                    fitted("gill",j==len?2:19,j-.28,arc*(1+j*.24)-.49,z,1,j==len?2:1,1,.86,.94,.86,0,-17,-20);
                }
            }
            if(!ceph){
                box("body",13,0,y-.48,rear*.39,1,2,young?5:9,-4);
                for(int j=0;j<3;j++)box("paw",j==1?19:2,4.9+j*.34,1.16,-1+j,2,1,1,0,17-j*21);
                box("paw",5,1.51,0,.25,4,2,2,0,-18,14);
                box("paw",13,3.7,.85,.03,3,1,2,0,21,19);
            }
        }
        if(has("donkey")){
            // Cruz no dorso e faixa escura na cernelha.
            box("body",6,0,y-.56,1,2,1,depth-3,-2);
            for(int j=0;j<4;j++)
                box("body",j==0?12:6,0,y-.89-.51*j,-rear+.28-j*.78,2,2,2,21);
            both("body",6,x-.27,-.84,-rear*.45,2,height-3,2,9,0,7);
            if(!water&&!web&&!air&&!swimmer)box("hind",6,0,leg*.66,.08,3,1,4,5);
            both("head",13,skull*.33,1.92,-3.55,3,3,2,-12,8,5);
        }
        if(ceph){
            // O manto afunila junto ao sifão. A pose distribui os oito braços.
            boolean rock=has("spider")||has("cave_spider");
            int radius=young?2:rock?4:3;
            box("tail",5,0,-.19,1.46,radius*2+2,radius*2+1,5,-4);
            box("tip",12,0,.3,.58,radius*2,radius*2,3,3);
            box("tip",1,0,.25,2.12,radius*2-2,radius*2-2,1);
            int c=has("glow_squid")?15:13;
            for(int i=0;i<(young?3:5);i++)
                both("body",i%2==1?5:c,x+.05,-1.02+Math.sin(i*1.32),rear*.69-i*2.12,1,i%2==1?2:1,1,-19);
            if(rock){
                both("head",1,skull*.31,2.16,-4.32,2,3,2,-14,0,12);
                both("head",2,skull*.28,3.53,-5,1,2,1,26,0,19);
                for(int i=0;i<2;i++)both("head",14,1.2+i*1.6,-face*.41,-4.17,1,1,1,0,0,8);
                both("body",6,x-.22,y+1.32,-1,3,4,8,-12,0,23);
            }
            fitted("armRoot",rock?6:5,0,0,2.19,2,2,5,1,1,.946);
            fitted("armBend",rock?1:12,0,0,2.14,2,2,5,.91,.91,.931);
            fitted("armEnd",c,0,0,2.21,1,1,5,1,1,.96);
            for(int j=0;j<2;j++){
                fitted("armRoot",13,0,-1.02,1.32+j*2,1,1,1,.94,.72,.94);
                fitted("armBend",2,0,-.97,1.38+j*2,1,1,1,.88,.66,.88);
            }
            if(has("glow_squid")){
                both("head",15,skull*.45,2.33,-3.14,2,1,2,0,12,9);
                box("armEnd",15,0,.02,4.32,2,1,2);
                both("body",15,x*.64,y-.41,rear*.54,2,1,4,-11,21,0);
            }
        }
        if(has("allay")){
            // Duas fileiras de penas de ponta cristalina.
            both("head",15,skull*.39,-face*.33,-3.84,2,1,2,0,13,-22);
            both("head",5,skull*.45,-face*.34,-1,2,2,4,12,-17,-27);
            box("body",1,0,.32,-rear-.79,4,4,2,0,0,45);
            box("body",15,0,.27,-rear-1.48,2,2,1,0,0,45);
            both("body",13,x*.68,y+.51,2,3,2,6,-12,22,14);
            if(!has("bee")&&!has("parrot")&&!has("bat")&&!has("chicken")){
                int span=young?5:9;
                box("wing",7,span*.46,0,.3,span,1,2,0,-6);
                for(int j=0;j<4;j++){
                    int len=young?4:7-j;
                    fitted("wing",j==0?15:5,.96+j*(span-.96)/4,-.17+j*.13,1+len*.46,2,1,len,young?.73:.94,.82,1,0,-12-j*6,-5);
                    fitted("quills",j==0?2:j==1?15:5,1.3+j*1.6,(j-1.5)*.14,.94+j*1.48,
                        young?5:9-j,1,2,1,.74,1,0,11+j*6,0);
                }
            }
        }
    }
    private void torso(){
        int w=width,h=height,d=depth;
        double y=-h*.5,z=d*.5;
        // Barriga menor que a caixa torácica, ombros e garupa arredondados em degraus.
        box("body",0,0,-.41,0,w,h-1,d-1);
        box("body",4,0,-.34,-z+2.12,w+1,h-1,6,6);
        box("body",13,0,h*.28,-.68,w-2,h/2,d-2);
        box("body",2,0,h*.26,-z-.31,w-3,h/2,3,12);
        box("body",5,0,-.31,z-2.2,w,h-1,6,-8);
        if(!water&&!web&&!swimmer&&!air){
            box("body",0,0,y+.08,-d*.22,w-2,2,young?4:7,5);
            both("body",13,w*.42,h*.33,-z+2.2,2,3,4,14,0,11);
        }
        // Tranças na cernelha e uma sela de cor entre o dorso e as ancas.
        if(!web&&!water&&!swimmer&&!has("armadillo")&&!has("bee")){
            box("body",12,0,y+.28,-.2,w-3,1,d-3);
            reserve("body",4,2,1,3);
            reserve("body",5,2,1,3);
        }
        if(has("fox")||has("ocelot")||has("wolf")){
            both("body",5,w*.43,1.45,z-2,3,h-1,5,-13,0,-6);
            reserve("body",12,3,3,3);
            if(has("bee")||has("sheep")||has("llama"))reserve("body",13,3,3,4);
            else both("body",13,w*.426,.42,-z+1.55,3,3,4,-16,6,7);
            reserve("body",2,3,3,4);
        }
        if(has("frog")){
            both("body",5,w*.46,2.65,z-1.42,4,5,6,20,13,6);
            both("body",15,w*.47,4.55,z-3,3,2,7,4,-10);
        }
        if(tall) {
            // No filhote a garganta termina na nuca. Não pode subir à frente dos olhos.
            fitted("body",4,0,young?-1.94:-3.3,-z+(young?.31:-.55),7,11,8,
                young?.79:1,young?.61:1,young?.60:.94,26);
            fitted("body",2,0,young?-.92:-3.1,-z-(young?2.11:3.84),5,9,3,
                young?.80:1,young?.52:1,young?.65:1,27);
        }
        if(web){
            box("rump",5,0,-1,1,w+1,h+1,10,-10);
            box("rump",1,0,-1.1,4,w-1,h-1,8,-15);
            for(int j=0;j<3;j++)both("rump",3,2+j,-h*.5-1.1+j*.53,j*2,2,1,3,-8,26,9);
        }
        if(has("bee")) {
            // Tergitos com sobreposição discreta, em direção ao ápice do abdômen.
            if(!web&&!water){
                int span=young?2:3;
                for(int i=0;i<4;i++){
                    int taper=i<2?0:i==2?1:3;
                    double loc=z+(i-1.58)*span;
                    box("ring",i%2==0?24:25,0,.12*i,loc,w+1-taper,h+1-taper,span,-3-i*2);
                    reserve("ring",24,w+1-taper,h-taper,1);
                }
                if(!has("fox")&&!has("rabbit")&&!has("pig")&&!feather){
                    box("ring",24,0,1.07,z+span*1.97,w-5,h-4,2,-14);
                    box("body",8,0,1.56,z+span*1.97+1.4,1,1,2,-17);
                }
            }
            // Uma gola contínua de cada lado, com a sombra sob a mandíbula pintada.
            for(int side:new int[]{-1,1})
                fitted("ruff",13,side*w*.463,.21,-z+1.16,2,3,4,
                    young?.77:.96,young?1.47:1.86,young?.91:1.1,-15,side*5,side*6);
            atlas.slots.computeIfAbsent(new Region("ruff",13,2,3,3),atlas::reserve);
            atlas.slots.computeIfAbsent(new Region("ruff",25,2,3,4),atlas::reserve);
            atlas.slots.computeIfAbsent(new Region("ruff",2,2,3,3),atlas::reserve);
        }
        if(has("sheep")||has("llama")||has("wolf")||has("polar_bear")){
            boolean wool=has("sheep");
            for(int i=0;i<(wool?4:2);i++){
                double pos=-z+1.3+i*(wool?d*.24:2.6);
                if(wool&&i%2==1){reserve("body",13,3,h-1,4);continue;}
                for(int side:new int[]{-1,1})
                    fitted("body",i==0?2:13,side*w*.45,-.25+i*.15,pos+(wool?d*.12:0),3,h-1,4,
                        young?.78:.94,1,wool?d*.119:.89,i*3,0,side*(4-i*2));
            }
            box("body",2,0,1.55,-z-.85,w-1,h-2,4,-12);
            reserve("body",13,3,4,3);
        }
        if(has("cow")||has("mooshroom")||has("panda")||has("cat")||has("ocelot")){
            for(int side=-1;side<=1;side+=2){
                int tint=has("panda")?1:has("mooshroom")?2:side>0?12:13;
                reserve("body",tint,1,h/2,4);
                reserve("body",tint,1,3,2);
                if(has("ocelot")||has("cat"))reserve("body",1,1,3,1);
            }
        }
        if(has("turtle")||has("armadillo")){
            int hue=has("turtle")?dye("turtle"):dye("armadillo");
            box("body",1,0,y+.5,1,w+2,4,d-2);
            for(int j=0;j<4;j++){
                double yy=y-1.95+Math.abs(j-1.5)*.87;
                box("body",j%2==0?hue:12,0,yy,(j-1.5)*(d-2)/4.+1,w-(j==0||j==3?2:0),3,(d-2)/4,j*6-9);
                both("body",hue,w*.48,yy+2.34,(j-1.5)*(d-2)/4.+1,3,5,(d-2)/4,0,0,32);
            }
        }
        if(has("horse")||has("hoglin")||has("strider")||has("camel")){
            if(has("camel")){
                box("body",4,0,y-.35,z*.45,w-2,5,7);
                box("body",12,0,y-2.45,z*.45,w-5,3,4);
            }
            for(int j=0;j<5;j++)box("body",has("strider")?10:6,0,y-.39-j*.09,-z+1.5+j*d*.18,2,3,3,-22);
            if(has("strider"))for(int j=0;j<4;j++)both("body",j%2==0?10:4,w*.5+.38,0,j*2-3,1,6,1,24,0,-21);
        }
        if(has("iron_golem")||has("ravager")){
            both("body",6,w*.5,-.39,-z*.6,3,h,6);
            both("body",4,w*.5+.6,-.68,-z*.6,3,h-2,5);
            both("body",10,w*.5+2.13,-1,-z*.6,1,2,2);
            box("body",1,0,.31,-z-1.21,w-1,h-2,2);
            box("body",3,0,.13,-z-2.44,3,3,1,0,0,45);
        }
        if(has("sniffer")){
            box("body",6,0,y,0,w,3,d-2);
            for(int i=0;i<5;i++){
                double x=(i%2==0?-1:1)*w*.24;
                box("body",14,x,y-1.64,(i-2)*2.1,5,2,4,i*7-14,16);
                box("body",10,x,y-3.02,(i-2)*2.1,1,2,1,13);
            }
        }
        if(has("mooshroom")){
            for(int i=0;i<3;i++){
                double x=(i==0?-1:1)*w*.29,yy=y-(i==1?2.2:1.64),zz=(i==1?-1:1)*z*.6;
                box("body",2,x,yy,zz,1,5,1,-9);
                box("body",dye("mooshroom"),x,yy-2,zz,4,2,4);
                box("body",9,x+.6,yy-3.05,zz-.7,1,1,1);
            }
        }
        if(water&&!ceph&&!has("axolotl")){
            box("body",4,0,y-1,2,2,6,5,29);
            box("body",12,0,y-3.5,4,1,4,3,41);
        }
    }

    /** O contorno da cernelha continua debaixo do pescoço, inclusive ao baixar a cabeça. */
    private void mantle(){
        double x=width*.5,y=-height*.5,z=-depth*.5;
        if(water) {
            for(int i=0;i<3;i++){
                both("body",i==1?2:12,x-.35,-1+i*.6,z+1.73+i*1.45,1,4,1,-25);
            }
            if(!ceph)both("tail",12,2.33,-1,3,3,2,7,4,-13);
            return;
        }
        if(web) {
            both("body",6,x-.6,.1,z+1,3,height-2,5,7,14,7);
            both("body",7,x+.29,-1.37,z+1.21,2,3,4,12,13,16);
            both("body",3,x+.49,-1.42,z-.61,1,1,2);
            for(int i=-1;i<=1;i++)
                both("rump",1,4.35,y+1.94+i*.32,1+i*2.2,3,1,1,0,29,-19);
            return;
        }
        if(has("bat")) {
            for(int i=0;i<3;i++){
                if(i==1){reserve("body",12,3,4,4);continue;}
                both("body",i==0?13:12,2.41+i*.81,y+1.73+i*1.6,z+.76,3,4,4,-17,0,13);
            }
        } else if(has("parrot")||has("chicken")){
            for(int i=0;i<3;i++){
                if(i==1){reserve("body",3,2,4,3);continue;}
                both("body",i==0?5:i==1?3:4,x*.49+i*.62,-.5+i*1.29,z-.31,2,4,3,-18,6,12);
            }
        }
        if(has("goat")||has("wolf")||has("llama")||has("sheep")){
            if(!has("goat")){reserve("body",13,2,young?3:5,3);reserve("body",2,2,young?3:5,3);}
            else
            for(int j=-1;j<=1;j++)
                box("body",j==0?2:13,j*1.78,2.11-Math.abs(j),z-.93,2,young?3:5,3,-16,0,-j*23);
        }
        if(tall){
            // Arco de crina de três mechas e uma garganta clara mais fina.
            for(int j=0;j<3;j++){
                double y0=young?-5.83+j*1.04:-9+j*1.92;
                double z0=z+(young?1.04+j*.98:.3+j*.73);
                fitted("body",6,0,y0,z0,3,4,4,young?.76:1,young?.54:.84,young?.52:.88,28);
                for(int side=-1;side<=1;side+=2)
                    fitted("body",j==0?12:4,side*(young?1.85:2.57),young?y0+.73:-7.66+j*1.8,
                        z0-.27-j*.02,2,5,3,young?.73:1,young?.49:.86,young?.55:.95,22,0,side*11);
            }
        }
        if(has("bee")){
            reserve("body",12,3,3,5);
            if(has("horse")||has("llama")||has("camel")){
                box("body",4,0,-1.18,z-.49,6,7,6,22);
                box("body",2,0,1.42,z-2.3,4,4,4,19);
            }
        }
        if(has("iron_golem")){
            for(int j=0;j<3;j++){
                box("body",6,-x-1.67,-2+j*1.47,z+1+j*.27,1,3,1,0,13,-14);
                box("body",22,-x-2.02,-1+j*1.36,z+1+j*.47,1,2,2,j%2==0?24:-31);
            }
            box("body",23,-x-2.36,1.76,z+2.23,1,2,2,0,0,21);
        }
        if(has("sniffer")){
            for(int k=-1;k<=1;k+=2){
                for(int i=0;i<3;i++)
                    box("body",22,k*(x+.1),y+.5+i*.68,z+2.6+i*.55,1,3,2,23,8,-7*k);
                box("body",23,k*(x+.51),y+2.13,z+4.73,1,2,2);
            }
        }
        if(has("pig")||has("hoglin")){
            both("body",12,x-.44,1.7,-z-2,2,height-3,5,-10,0,-4);
        }
    }

    private void head(){
        int w=skull,h=face;
        boolean feline=has("cat")||has("ocelot");
        boolean canine=has("wolf")||has("fox");
        boolean bill=feather && !has("pig") && !has("sniffer");
        boolean grazer=has("donkey")||has("cow")||has("mooshroom")||has("sheep")||has("camel")||has("llama")||has("horse");
        double x=w*.5,y=-h*.5;
        // O plano da face está em -4. Desenho da máscara e da testa sobre a pele, sem placas sobre os olhos.
        box("head",0,0,0,0,w,h,8);
        box("head",13,0,h*.34,-1.42,w-1,2,5);
        if(!bill&&!water&&!web){
            int tuft=has("sheep")||has("llama")?3:2;
            box("head",has("sheep")?2:0,0,y+.43,-.53,w-2,tuft,6,-4);
            if(has("sheep")||has("llama")){
                for(int k=-1;k<=1;k++)
                    box("head",k==0?13:2,k*2.25,y-.14+Math.abs(k)*.42,-2.65,3,3,3,9,-9*k,k*11);
            }
        }
        if(has("cat")||has("ocelot")||has("fox")){
            reserve("head",13,2,2,3);
            reserve("head",2,2,1,2);
        }
        if(canine||feline||has("polar_bear")||has("panda")){
            if(has("bee"))reserve("head",13,2,3,4);
            else
            for(int side:new int[]{-1,1})
                fitted("head",13,side*(x-.28),h*.205,-.98,2,3,4,
                    young?.78:.97,young?.81:1.03,1.14,-12,side*5,-side*8);
            reserve("head",2,2,2,3);
            if(canine)reserve("head",5,2,3,4);
        }
        if(has("armadillo")){
            for(int j=0;j<3;j++)
                box("head",j%2==0?dye("armadillo"):12,0,y-.45+j*.29,2-j*(has("frog")?1.89:2.4),w+1-j,2,3,-10);
        }
        if(has("horse")||has("camel")){
            box("head",6,0,y-.8,.72,3,3,6,-15);
            box("head",6,0,y-.25,-2.56,2,2,3,-27);
        }
        if(has("frog")){
            both("head",dye("frog"),eye,y+.21,-2,4,3,4);
            box("head",1,0,1.12,-3.56,w-1,1,1);
            box("throat",2,0,h*.39,-2.6,w-2,3,4);
        }else if(bill){
            box("head",10,0,1,-4.66,has("chicken")?5:3,2,3,5);
            box("jaw",11,0,.53,-1,3,1,3);
            if(has("parrot")){
                box("head",1,0,1.48,-5.81,3,2,2,22);
                box("head",8,0,2.37,-6.33,2,1,1,24);
            }
            if(has("chicken"))box("jaw",dye("chicken"),0,1,-.87,2,3,1);
        }else if(has("pig")||has("sniffer")||grazer&&!canine&&!feline&&!web&&!has("bat")&&!has("rabbit")){
            int mw=has("sniffer")?w-1:has("pig")?5:young?5:has("horse")||has("llama")?5:tall?6:7;
            int md=young?2:tall||has("horse")||has("camel")||has("llama")?5:3;
            double level=young?1.98:has("sniffer")?2.29:2.03;
            box("head",has("sniffer")?10:has("pig")?4:2,0,level,-3.61-md*.5,mw,3,md);
            if(tall)box("head",0,0,.36,-5.24,3,2,4,17);
            both("head",8,mw*.249,level-.27,-3.2-md,1,1,1);
            box("jaw",13,0,1.2,-md*.34,mw-1,1,md);
        }else if(ceph||has("axolotl")){
            box("head",13,0,1.78,-3.8,ceph?5:8,2,2,6);
            box("jaw",ceph?1:2,0,.4,-.63,ceph?3:7,1,2,6);
            if(ceph)box("jaw",11,0,-.14,-1.35,2,2,2,23);
        }else if(water){
            box("head",4,0,1.21,-6.22,4,2,6,5);
            box("jaw",2,0,.08,-2.43,4,1,6,2);
        }else if(feline||has("rabbit")||has("bat")||has("bee")&&!canine){
            int pale=has("bat")?12:2;
            if(!has("bee")||feline||has("rabbit")){
                both("head",pale,.88,1.64,-4.21,2,2,2,0,0,6);
                box("head",has("bat")?8:19,0,.81,-4.95,2,1,1);
                if(has("rabbit"))both("jaw",9,.52,.67,-1.03,1,1,1);
                else box("jaw",pale,0,.43,-.38,3,1,2);
            }
            if(has("bat"))both("head",2,1.44,2.48,-4.35,1,2,1,9,0,10);
            if(has("bee")&&!feline&&!has("rabbit"))both("jaw",1,.82,-.38,-.48,1,1,2,18,23,0);
        }else if(!web||canine){
            int md=young?2:has("fox")?4:has("armadillo")?5:3;
            int mw=has("fox")||has("armadillo")?3:4;
            box("head",2,0,1.41,-3.81-md*.5,mw,2,md);
            box("head",canine?5:0,0,.33,-3.67-md*.41,mw-1,1,md,6);
            box("head",8,0,.51,-3.64-md,2,1,1);
            box("jaw",13,0,.5,-md*.32,mw-1,1,md);
        }
        if(web||has("cave_spider")){
            both("head",16,x-1,y+1.38,-3.58,1,1,1);
            both("head",16,x-2.56,y+.86,-3.58,1,1,1);
            both("jaw",1,x-1.66,.13,-.66,2,2,2,16,0,9);
            both("jaw",14,x-2.09,1.37,-1.06,1,2,1,24,0,24);
        }
        if(has("hoglin")||has("ravager")){
            both("head",6,x-.64,2.61,-3.8,2,2,4,2,-17);
            both("head",2,x+.21,1.34,-5.31,1,3,2,16,0,11);
            both("head",2,x+.48,-.05,-5.81,1,1,1,23,0,13);
        }
        if(has("goat")||has("cow")||has("mooshroom")||has("ravager")){
            int l=young?2:has("goat")?6:3;
            both("head",6,x-.58,y-.33,.14,2,2,3);
            both("head",17,x+.07,y-l*.41,.61,2,l,2,has("goat")?-29:-10,0,34);
            both("head",18,x+(l-1)*.48,y-l*.83,has("goat")&&!young?2.46:1.18,1,2,2,-39,0,14);
            if(has("goat")&&!young){
                both("head",18,x+2.97,y-l*.96,3.71,1,2,2,-66,0,12);
                both("jaw",2,.79,2.08,-.42,1,4,1,-12,0,12);
            }
        }
        if(feather) for(int i=0;i<3;i++)
            box("crest",i==0?10:has("chicken")?6:5,0,-1-i*.22,i*1.9-2,2,3+i,2,-19-i*6);
        if(has("bee")){
            box("sensor",24,0,-1,0,1,3,1,16,0,9);
            box("sensor",24,.48,-2.47,-1,1,1,2,-19,-18);
            box("sensor",1,.91,-2.75,-2.27,1,1,2,-10,-16);
            // Escudo lateral, sem adornos na testa.
            for(int side:new int[]{-1,1})
                fitted("ruffFace",12,side*(x-.33),1.39,-1.43,2,3,3,
                    young?.69:.83,young?.83:1.01,1.39,-9,side*4,-side*6);
            if(has("horse")||has("llama")||has("camel")){
                box("head",1,0,y-.47,-.24,2,2,6,-9);
                both("head",4,x-.64,.09,-.31,2,4,4,14,0,8);
            }
        }
        if(has("donkey")){
            int len=young?5:8;
            box("ear",4,0,-len*.43,0,3,len,2,3,0,5);
            box("ear",19,0,-len*.45,-.94,1,len-2,1,3,0,5);
            box("ear",6,.29,-len+.42,.17,2,2,2,2,0,4);
        }else if(!feather||canine||feline||has("rabbit")||has("bat")||has("llama")){
            int length=has("rabbit")?(young?5:9):has("bat")?6:has("llama")?5:canine||has("horse")?4:feline?3:2;
            boolean point=canine||feline||has("bat");
            int size=has("bat")?5:point?4:3;
            int fur=has("panda")?1:has("fox")?dye("fox"):has("wolf")?dye("wolf"):0;
            box("ear",fur,0,-length*.39,0,size,Math.max(2,length-1),2);
            box("ear",has("bat")?7:19,0,-length*.39,-.58,size-2,Math.max(1,length-2),1);
            if(length>=3)box("ear",has("fox")?8:fur,0,-length+.61,-.01,size-2,2,2);
            if(point)box("ear",has("fox")?8:fur,0,-length-.33,0,1,1,1);
        }
        // As mesmas dimensões de UV do encaixe de expressao.py, comprimidas na pose.
        box("eyes",20,0,0,0,8,8,1);
        box("iris",21,0,0,0,6,6,1);
    }

    private void limbs(){
        int w=heavy&&!young?5:young?3:tall?4:air?2:3;
        if(web){
            box("upper",1,4,0,0,8,3,3);
            box("upper",5,5.7,-.45,0,5,3,3);
            box("shin",0,6,0,0,12,2,2);
            box("shin",1,2.5,.03,0,4,3,3);
            box("shin",3,5,0,0,1,3,3);
            box("toe",8,1,0,0,2,2,2);
            box("knee",12,0,0,0,4,4,4);
            both("knee",3,1.76,0,0,1,2,2);
        }
        if(water || swimmer){
            box("fin",4,3,.3,0,7,2,5,0,-21,9);
            box("fin",12,6.8,.71,1.65,4,1,4,0,-32,8);
            box("fin",2,3.18,1.12,-.22,6,1,3,0,-21,8);
        }
        boolean hoof=tall||has("cow")||has("mooshroom")||has("goat")||has("sheep")||has("hoglin")||has("pig");
        boolean claws=has("cat")||has("wolf")||has("ocelot")||has("fox")||has("polar_bear")||has("panda");
        for(String bone:List.of("hind","fore")){
            boolean back=bone.equals("hind");
            boolean paw=hopper && back;
            int thigh=paw?w+2:w;
            if(air&&has("bee")){
                // Coxa, fêmur, tíbia e tarso na articulação já existente.
                box(bone,12,0,.36,0,2,2,2,back?16:-16);
                box(bone,24,0,leg*.29,back?.44:-.44,1,3,1,back?31:-31);
                box(bone,1,0,leg*.65,back?.69:-.69,1,3,1,back?-13:13);
                box(bone,8,0,leg-.47,back?.19:-1.05,1,1,2,8);
                if(leg>6){
                    // As pernas longas usam as mesmas regiões UV da tíbia.
                    int dir=back?1:-1;
                    box(bone,1,0,1.32,0,1,3,1,dir*9);
                    box(bone,1,0,4.62,dir*.96,1,3,1,-dir*4);
                    box(bone,1,0,8.24,dir*.38,1,3,1,-dir*3);
                }
                continue;
            }
            if(biped||air){
                box(bone,5,0,.28,0,3,4,3,back?-9:12);
                box(bone,has("bee")?1:17,0,leg*.54,0,1,leg-1,1,back?10:-7);
                box(bone,has("bee")?1:10,0,leg-1,.04,2,1,2);
                for(int dx=-1;dx<=1;dx++)
                    box(bone,has("bee")?7:17,dx*.71,leg-.52,-.98,1,1,2,0,-dx*23);
                continue;
            }
            box(bone,0,0,leg*.15,0,thigh+1,leg/2+2,thigh+1,paw?19:back?-8:8);
            box(bone,back?5:4,0,leg*.44,back?.28:-.19,w,Math.max(2,leg/3),w+1);
            box(bone,12,0,leg*.65,paw?.78:0,w,leg/2+1,w,paw?-27:back?7:-7);
            if(hoof&&!claws&&!hopper){
                box(bone,2,0,leg-2.44,.05,w,2,w);
                box(bone,6,0,leg-1,-.33,w+1,2,w+1);
                box(bone,8,0,leg-.9,-w*.5-.48,1,1,1);
            }else{
                int length=w+(paw?3:1);
                box(bone,claws?13:0,0,leg-1,paw?-1.44:-.63,w+1,2,length);
                for(int i=-1;i<=1;i++){
                    double toe=-length*.5-(paw?1.3:.61)+Math.abs(i)*.26;
                    box(bone,has("frog")?15:2,i*(w*.36),leg-.78,toe,1,1,2,0,-i*14);
                    if(claws&&!young)box(bone,18,i*(w*.36),leg-.5,toe-.8,1,1,1,-12,0,i*5);
                }
            }
        }
        if(has("bee")){
            // A espessura é reduzida no desenho. Duas membranas por lado.
            box("wing",27,18,0,4,36,1,16);
            box("rearWing",28,12,0,4,24,1,12);
            box("hinge",24,.36,0,0,3,3,3,0,0,22);
            box("hinge",25,1.24,-.45,0,2,2,2,0,0,22);
            box("pollen",25,.41,leg*.6,.88,2,2,2,-14,0,18);
            box("pollen",26,1.14,leg*.54,.69,1,1,1,0,0,-14);
        }else if(feather||has("bat")){
            int span=young?5:air?9:5;
            if(has("parrot")){
                for(int i=0;i<3;i++)
                    box("wing",i==0?4:i==1?3:5,1.75+i*2.54,-.41,2.1+i*.42,3,2,6,0,-14,-6);
            }
            box("wing",1,span*.5,0,0,span,2,5,0,-10);
            box("wing",5,span*.47,-.38,2,span,1,6,0,-14);
            box("wing",3,span-.5,-.6,-.47,2,2,3);
            if(has("bat")){
                box("wing",1,span*.56,-.89,-1.34,span,1,2,0,-13);
                box("wing",17,span-.49,-1.8,-1.84,1,3,1,18,0,18);
                for(int j=0;j<3;j++)box("wing",7,1.18+j*1.93,.31,3+j*1.1,3,1,7,0,-19+j*5);
            }
            for(int j=0;j<5;j++){
                int len=young?5:10-j;
                box("quills",has("bat")?7:j<2?5:j==2?3:4,1.13+j*1.46,(j-2)*.065,j*.68+len*.34,2,1,len,0,-25+j*4);
                if(has("bat"))fitted("quills",1,.92+j*1.46,-.09+(j-2)*.065,j*.68+len*.32,1,1,len,.49,.49,1,0,-25+j*4);
            }
        }
    }
    private void tail(){
        if(has("pig")&&!water&&!feather&&!has("fox")&&!has("cat")&&!has("wolf")){
            box("tail",4,0,0,1,2,2,3,11);
            box("tail",4,0,-1.36,2.2,2,2,2);
            box("tail",19,0,-2.02,1.12,1,1,2,14);
        }else if(has("fox")&&!water&&!feather){
            box("tail",dye("fox"),0,.24,2.13,4,4,6);
            box("tail",dye("fox"),0,0,5.41,5,5,5,9);
            box("tip",12,0,-.1,1.55,6,5,4);
            box("tip",5,0,0,3.1,5,5,4);
            box("tip",2,0,0,5.6,4,4,3);
            box("tip",2,0,-.32,7.28,2,3,2,9);
        }else if(ceph){
            // Manto e braços são montados por estuary.
        }else if(has("axolotl")){
            box("tail",5,0,0,3,6,5,8);
            box("tail",15,0,-2,3,1,5,7);
            box("tip",4,0,0,3,3,4,8);
            box("tip",13,0,-.2,4,1,7,7);
            box("tip",5,0,.08,8,1,4,3,15);
        }else if(water){
            box("tail",4,0,0,3,7,6,8);
            box("tail",2,0,2,3,5,3,7);
            box("tip",0,0,0,1,4,4,5);
            both("tip",5,3.29,0,4,7,2,4,0,-26);
            both("tip",3,6,0,5.27,3,1,3,0,-27);
        } else if(has("rabbit")){
            box("tail",2,0,-.29,1.45,4,4,4,12);
            box("tail",13,0,-.33,2.65,3,3,3,14);
        } else if(feather){
            for(int j=-2;j<=2;j++)box("tail",j==0?3:Math.abs(j)==1?5:4,j*1.15,0,3,2,1,9-Math.abs(j),-18,-j*9,j*6);
        } else if(!has("bee")&&!has("frog")){
            int size=has("fox")?5:has("wolf")?4:has("cat")||has("ocelot")?2:3;
            box("tail",5,0,0,2.37,size,size,6);
            box("tail",1,0,0,4.59,size+1,size+1,1);
            box("tip",has("fox")?2:12,0,0,2,size,size,5);
            box("tip",has("fox")?9:7,0,0,4.72,Math.max(1,size-1),Math.max(1,size-1),2);
        }
    }
    // Relevos presos às peças existentes. O filhote conserva um perfil mais liso.
    private void contours(){
        double x=width*.5, front=-depth*.5;
        if(water||swimmer){
            box("fin",12,4.11,.13,-1.63,6,1,2,0,-21,7);
            both("body",13,x-.28,height*.16,front+2.84,2,2,6,9,17,8);
            if(water&&!young&&!ceph&&!has("axolotl"))box("tip",12,0,.01,2.74,3,1,4,-8);
        }else if(web){
            both("rump",12,width*.41,-2,2,3,4,7,-16,9,-18);
            box("upper",1,2.93,-.71,.14,3,2,3,0,0,13);
            both("head",1,skull*.46,.17,-1,2,3,4,-12,8,11);
        }else if(!has("bee")){
            if(air||feather){
                box("wing",12,1.08,-.16,.61,4,3,4,-8,-13,11);
                if(!young)box("wing",13,3.57,-.66,1.23,4,2,3,-15,-17,9);
            }
            if(!air&&!biped){
                int span=heavy&&!young?5:young?3:tall?4:3;
                box("hind",12,0,leg*.19,span*.41,span,young?2:4,3,17);
                box("fore",13,0,leg*.16,-span*.45,span,young?2:4,2,-14);
                if(!young&&!hopper){
                    if(heavy||has("sheep")||has("wolf")||has("fox")||has("ocelot")){
                        reserve("body",4,3,height-2,5);
                        reserve("body",12,3,height-3,5);
                    }else{
                        both("body",4,x-.61,-height*.14,front+2.62,3,height-2,5,13,3,9);
                        both("body",12,x-.54,height*.08,depth*.29,3,height-3,5,-12,6,-7);
                    }
                }
            }
        }
        if(!young && (has("horse")||has("llama")||has("camel")||has("goat")))
            both("head",12,skull*.43,.71,-.49,2,4,4,-18,0,7);
        if(has("wolf")||has("fox")||has("cat")||has("ocelot"))
            atlas.slots.computeIfAbsent(new Region("head",13,2,2,4),atlas::reserve);
    }
    private void kit(){
        if(young)return;
        box("harness",11,0,0,-depth*.22,width+1,height+1,2);
        both("harness",10,width*.5+.62,.25,-depth*.22,1,2,3);
        box("harness",10,0,1,-depth*.5-2.5,3,3,1,0,0,45);
        double y=-height*.5;
        box("saddle",11,0,y-.62,0,width+1,2,9);
        box("saddle",1,0,y-1.58,0,width-2,1,7);
        box("saddle",11,0,y-2.14,0,width-3,1,6);
        both("saddle",1,width*.5+.19,y+1.66,0,1,5,8);
        both("saddle",10,width*.5+.68,y+3.41,0,1,1,7);
        both("saddle",1,width*.5+.88,1.77,0,1,5,1);
        both("saddle",10,width*.5+1.01,4.19,0,1,1,3);
        for(int side=-1;side<=1;side+=2){
            box("saddle",11,0,y-1.68,4*side,width-1,2,2);
            box("saddle",11,side*(width*.5+.44),0,0,1,height+1,3);
            box("saddle",10,side*(width*.5+1),1.3,0,1,3,3);
        }
        both("armor",9,width*.5+.89,-.15,-depth*.29,2,height+1,6);
        both("armor",2,width*.5+1.37,-1,-depth*.29,2,height-2,5);
        both("armor",1,width*.5+1.67,1.44,-depth*.29,2,1,5);
    }
}
