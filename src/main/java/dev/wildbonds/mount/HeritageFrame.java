package dev.wildbonds.mount;

/** Shared proportions in mesh pixels, also used by the offline mesh exporter. */
public class HeritageFrame {
    protected final String a,b;
    public final boolean ceph, young, water, web, air, feather, hopper, swimmer, biped, tall, heavy;
    public final int width, depth, height, skull, face, leg, rows;
    public final float up, neck, eye, shoulder, snout, stride;
    public final boolean has(String id){return a.equals(id)||b.equals(id);}
    public HeritageFrame(String a,String b,boolean young){
        this.a=a;this.b=b;this.young=young;
        ceph=has("squid")||has("glow_squid");
        water=has("dolphin")||ceph||has("axolotl");
        web=!water && (has("spider")||has("cave_spider"));
        feather=has("parrot")||has("chicken");
        air=!water && !web && (has("bat")||has("bee")||has("parrot")||has("allay"));
        swimmer=!web && !air && !water && has("turtle");
        hopper=!air && !water && !web && !swimmer && (has("rabbit")||has("frog"));
        tall=!web && !water && !air && !swimmer && !(has("donkey")&&hopper) && (has("horse")||has("donkey")||has("llama")||has("camel"));
        heavy=has("ravager")||has("iron_golem")||has("polar_bear")||has("panda");
        biped=has("chicken") && !air && !web && !water && !swimmer &&
            (has("rabbit")||has("frog")||has("cat")||has("fox")||has("wolf")||has("ocelot")||has("armadillo"));
        boolean lean=has("cat")||has("fox")||has("ocelot");
        width=young?8:ceph&&!heavy?(has("glow_squid")?10:11):has("axolotl")&&!heavy?10:heavy?15:swimmer?16:air?9:lean?9:has("wolf")?10:has("armadillo")?13:tall?11:12;
        depth=young?10:web?15:ceph?(heavy?20:has("glow_squid")?17:16):has("axolotl")?18:water?19:air?(heavy?16:13):tall?21:heavy?20:lean?17:16;
        height=young?7:swimmer?7:air?(heavy?10:8):heavy?13:has("sheep")?12:water?9:lean?8:has("frog")?7:10;
        skull=young?9:has("axolotl")?12:heavy?(air?10:12):water?10:has("frog")||web?11:tall?8:air?8:has("cow")||has("mooshroom")?10:9;
        face=young?7:has("frog")?7:heavy?10:8;
        leg=young?4:swimmer?3:tall?13:heavy?10:hopper?6:air?5:has("pig")?6:lean?9:8;
        rows=web?4:biped?1:has("sniffer")||has("bee")&&!water?3:2;
        up=young?(water||web||swimmer?4.6f:6.1f):web?9:water?6:leg+height*.29f;
        neck=young?(tall?3.95f:1.6f):water?0:web?.7f:tall?6.7f:air?1.4f:swimmer?0:2.4f;
        // Nos crânios mais largos, a saliência do sapo precisa alcançar a lateral.
        eye=Math.max(skull*(young?.29f:.314f),has("frog")?skull*.5f-2:0);
        snout=depth*.5f+(young?(tall?2.45f:1.15f):tall?4.6f:water?1:2);
        shoulder=width*.5f-(young?1.4f:1.85f);
        stride=has("rabbit")?1.23f:heavy?.79f:has("ocelot")?1.19f:tall?.95f:has("frog")?.84f:1;
    }

    public final float meshScale(float baseHeight){
        if(web)return 1;
        if(water)return .93f;
        if(swimmer)return .91f;
        float k=baseHeight*16/(up+neck+face*.5f);
        return air?Math.clamp(k,.55f,.88f):Math.clamp(k,.56f,1.46f);
    }
    public final float cushion(){
        // Harness rests on the back. Leather seats have a raised center pad.
        return up+height*.5f+(air?.32f:2.64f);
    }
}
