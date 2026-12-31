package dev.wildbonds.persistence;

import java.util.*;
import java.nio.ByteBuffer;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.fabricmc.fabric.api.attachment.v1.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

/** Dezesseis pares de alelos. A ficha familiar fica apenas no servidor. */
public final class Genome {
    public static final int TONE=0,POINTS=1,TRIM=2,EYE=3,SIZE=4,BUILD=5,EAR=6,TAIL=7,
        PALE=8,DARK=9,WHITE=10,RED=11,YELLOW=12,DIFFERENT=13,IRIS=14,CREST=15;
    private static final String KEY="genes77v1";
    // Os 32 primeiros bytes continuam hereditários. A amostra final é só do indivíduo.
    private static final int SAMPLE=32, LENGTH=SAMPLE+1;
    // The old sample is signed -10..10. Offset the new generation to preserve legacy coats.
    private static final int PALETTE=64, RARE=96;
    private boolean rarePalette(){return alleles[SAMPLE]>=RARE-10;}
    private boolean expanded(){return alleles[SAMPLE]>=PALETTE-10;}
    private static final Identifier FRAME=Identifier.of("wildbonds","individual_frame");
    public float frame(){return expanded()?1+.025f*unit(SIZE):1;}
    static void applyFrame(MobEntity m){
        var attr=m.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.GENERIC_SCALE);
        var g=inherited(m);
        if(g==null || attr==null || attr.getModifier(FRAME)!=null || !g.expanded())return;
        attr.addPersistentModifier(new net.minecraft.entity.attribute.EntityAttributeModifier(FRAME,g.frame()-1,
                net.minecraft.entity.attribute.EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        m.calculateDimensions();
    }
    private final byte[] alleles;
    private static byte sample(SplittableRandom random){
        // Distribuição triangular centrada em zero. ±10 têm uma chance em 121 cada.
        return (byte)(random.nextInt(11)-random.nextInt(11));
    }
    private static Genome read(byte[] bytes){
        if(bytes.length==LENGTH)return new Genome(bytes);
        // Ovos e animais das prévias 78 e 79 mantêm os alelos e ganham uma amostra estável.
        byte[] upgraded=Arrays.copyOf(bytes,LENGTH);
        upgraded[SAMPLE]=sample(new SplittableRandom(Arrays.hashCode(bytes)));
        return new Genome(upgraded);
    }
    private Genome(byte[] data){alleles=data;}
    public static Genome founder(UUID id){
        var random=new SplittableRandom(id.getMostSignificantBits()^Long.rotateLeft(id.getLeastSignificantBits(),19));
        byte[] dna=new byte[LENGTH];
        for(int i=0;i<32;i++)dna[i]=(byte)random.nextInt(256);
        dna[SAMPLE]=sample(random);
        return new Genome(dna);
    }
    public Genome cross(Genome other,UUID id){
        var random=new SplittableRandom(id.getLeastSignificantBits()^id.getMostSignificantBits());
        byte[] child=new byte[LENGTH];
        for(int i=0;i<16;i++){
            child[i]=alleles[i+random.nextInt(2)*16];
            child[i+16]=other.alleles[i+random.nextInt(2)*16];
            if(random.nextInt(1000)<BreedingPace.server().perThousand)child[i+16*random.nextInt(2)]=(byte)random.nextInt(256);
        }
        child[SAMPLE]=(byte)(RARE+sample(random));
        return new Genome(child);
    }
    private static final Codec<Genome> CODEC=Codec.BYTE_BUFFER.comapFlatMap(buf->{
        if(buf.remaining()!=SAMPLE && buf.remaining()!=LENGTH)return DataResult.error(()->"DNA Wild Bonds inválido");
        var data=new byte[buf.remaining()];buf.duplicate().get(data);return DataResult.success(read(data));
    },g->ByteBuffer.wrap(g.alleles));
    private static final PacketCodec<RegistryByteBuf,Genome> WIRE=new PacketCodec<>(){
        public Genome decode(RegistryByteBuf buf){var data=new byte[LENGTH];buf.readBytes(data);return new Genome(data);}
        public void encode(RegistryByteBuf buf,Genome g){buf.writeBytes(g.alleles);}
    };
    private static final AttachmentType<Genome> DNA=AttachmentRegistry.<Genome>builder().persistent(CODEC)
        .syncWith(WIRE,AttachmentSyncPredicate.all()).buildAndRegister(Identifier.of("wildbonds","genome_v1"));
    private static final AttachmentType<NbtCompound> FAMILY=AttachmentRegistry.createPersistent(
        Identifier.of("wildbonds","pedigree_v1"),NbtCompound.CODEC);
    static void register(){ }
    public static Genome inherited(Entity e){return e.getAttached(DNA);}
    public static Genome of(Entity e){var g=inherited(e);return g!=null?g:founder(e.getUuid());}
    public int value(int gene){return ((alleles[gene]&255)+(alleles[gene+16]&255))/2;}
    public float unit(int gene){return (value(gene)-127.5f)/127.5f;}
    private int copies(int gene,int range){
        return ((alleles[gene]&255)<range?1:0)+((alleles[gene+16]&255)<range?1:0);
    }
    public enum Pigment {
        NORMAL("Natural"),RUSSET("Eritrística"),GOLD("Xântica"),
        LEUCISTIC("Leucística"),MELANIC("Melânica"),ALBINO("Albina"),PEARL("Albina pérola"),FROST("Albina glacial"),SAGE("Sálvia"),SLATE("Ardósia");
        public final String label;
        Pigment(String label){this.label=label;}
    }
    public Pigment pigment(){
        if(copies(WHITE,18)==2){
            if(rarePalette()&&copies(WHITE,4)==2)return Pigment.FROST;
            if(rarePalette()&&copies(WHITE,9)==2)return Pigment.PEARL;
            return Pigment.ALBINO;
        }
        if(copies(PALE,32)==2)return Pigment.LEUCISTIC;
        if(copies(DARK,26)==2)return Pigment.MELANIC;
        if(copies(RED,45)==2)return Pigment.RUSSET;
        if(copies(YELLOW,38)==2)return Pigment.GOLD;
        if(expanded()&&copies(TRIM,36)==2)return Pigment.SLATE;
        if(expanded()&&copies(POINTS,40)==2)return Pigment.SAGE;
        return Pigment.NORMAL;
    }
    public enum Iris {
        BROWN("castanho",0x885737),HONEY("âmbar",0xca832c),SUN("dourado",0xe1b746),
        LEAF("verde",0x69934c),SEA("azul",0x569cbe),STONE("cinza",0x93a4ad),
        COPPER("cobre",0xb96137),ROSE("rosado",0xd88685);
        public final String label;
        public final int rgb;
        Iris(String label,int rgb){this.label=label;this.rgb=rgb;}
    }
    private static final Iris[] EYES=Iris.values();
    public Iris eye(int side){
        if(pigment()==Pigment.FROST)return Iris.SEA;
        if(albino())return Iris.ROSE;
        int k=Math.min(alleles[EYE]&255,alleles[EYE+16]&255)*7/256;
        if(side>0&&copies(DIFFERENT,26)==2)k=(k+1+value(IRIS)%6)%7;
        return EYES[k];
    }
    int inheritedHue(){
        return switch(pigment()){
            case NORMAL -> Math.clamp(Math.round(unit(TONE)*30),-18,18);
            case RUSSET -> -16;
            case GOLD -> 21;
            case SAGE -> 13;
            case SLATE -> -11;
            default -> 0;
        };
    }
    int individualHue(){
        int shift=Math.clamp(alleles[SAMPLE]-(rarePalette()?RARE:expanded()?PALETTE:0),-10,10);
        return switch(pigment()){
            case NORMAL -> shift;
            case RUSSET,GOLD,SAGE,SLATE -> shift/2;
            default -> 0;
        };
    }
    public boolean albino(){return copies(WHITE,18)==2;}
    public int rarity(){
        int base=switch(pigment()){
            case FROST,PEARL -> 4;
            case ALBINO -> 3;
            case MELANIC,LEUCISTIC,SLATE,SAGE -> 2;
            case RUSSET,GOLD -> 1;
            default -> 0;
        };
        return eye(-1)!=eye(1)?Math.max(2,base):base;
    }
    public static String rarityName(int rank){
        return switch(rank){case 4->"Raríssima";case 3->"Excepcional";case 2->"Rara";case 1->"Incomum";default->"Comum";};
    }
    public int hue(){return inheritedHue()+individualHue();}
    private static String degrees(int angle){return (angle>0?"+":"")+angle+"°";}
    public String stature(){
        int n=value(SIZE);
        return n<18?"Miniatura":n<70?"Pequeno":n>236?"Excepcional":n>184?"Grande":"Médio";
    }
    private static String label(Entity e){
        String name=e.getName().getString().replaceAll("[\r\n]"," ");
        return name.substring(0,Math.min(44,name.length()));
    }
    private static void ancestor(NbtCompound tree,String key,Entity parent){
        tree.putUuid(key+"Id",parent.getUuid());
        tree.putString(key,label(parent));
        if(parent instanceof MobEntity mob){
            var face=new NbtCompound();
            String form=Powers.form(mob);
            face.putString("form",form==null?Bonds.species(mob):form);
            face.putString("entity",mob.getUuidAsString());
            face.putBoolean("natural",Family.natural(mob));
            face.putInt("pattern",mob.getAttachedOrElse(Family.DATA,new NbtCompound()).getInt("pattern"));
            face.putByteArray("dna",of(mob).alleles.clone());
            tree.put(key+"Face",face);
        }
        var old=parent.getAttached(FAMILY);
        if(old!=null){
            tree.putString(key+"A",old.getString("a"));
            tree.putString(key+"B",old.getString("b"));
            // Só duas gerações de retratos, sem copiar o histórico inteiro.
            for(String branch:List.of("a","b")){
                String prefix=key+branch.toUpperCase(Locale.ROOT);
                if(old.containsUuid(branch+"Id"))tree.putUuid(prefix+"Id",old.getUuid(branch+"Id"));
                if(old.contains(branch+"Face",10))tree.put(prefix+"Face",old.getCompound(branch+"Face").copy());
            }
        }
    }
    private static int generation(Entity e){
        var n=e.getAttached(FAMILY);return n==null?1:n.getInt("generation");
    }
    static void conceive(NbtCompound egg,Entity first,Entity second){
        Physique.conceive(egg,first,second);
        egg.putByteArray(KEY,of(first).cross(of(second),egg.getUuid("id")).alleles.clone());
        var tree=new NbtCompound();
        ancestor(tree,"a",first);ancestor(tree,"b",second);
        tree.putInt("generation",1+Math.max(generation(first),generation(second)));
        egg.put("pedigree",tree);
    }
    static void hatch(Entity child,NbtCompound data){
        Physique.hatch(child,data);
        var bytes=data.getByteArray(KEY);
        if(bytes.length==SAMPLE || bytes.length==LENGTH){
            child.setAttached(DNA,read(bytes.clone()));
            if(data.contains("pedigree",10))child.setAttached(FAMILY,data.getCompound("pedigree").copy());
        }
        data.remove(KEY);data.remove("pedigree");
    }
    public static void breed(Entity first,Entity second,Entity child){
        if(child==null||child.hasAttached(DNA)||child.getWorld().isClient)return;
        var data=new NbtCompound();data.putUuid("id",child.getUuid());
        conceive(data,first,second);hatch(child,data);
    }
    public static void convert(Entity old,Entity next){
        if(old instanceof MobEntity && next instanceof MobEntity){
            next.setAttached(DNA,of(old));
            var tree=old.getAttached(FAMILY);
            if(tree!=null)next.setAttached(FAMILY,tree.copy());
        }
    }
    static NbtCompound archive(MobEntity m){
        var n=new NbtCompound();
        var g=of(m);
        n.putByteArray("dna",g.alleles.clone());
        n.putInt("gen",generation(m));
        n.putString("coat",g.pigment().label);
        n.putInt("rarity",g.rarity());
        n.putInt("frame",Math.round(1000*(g.frame()-1)));
        n.putString("eyes",g.eye(-1).label+" / "+g.eye(1).label);
        n.putString("size",g.stature()+" • "+(g.value(BUILD)>162?"robusto":g.value(BUILD)<92?"esguio":"equilibrado"));
        n.putInt("hue",g.hue());
        n.putInt("baseHue",g.inheritedHue());
        n.putIntArray("genes",new int[]{g.copies(WHITE,18),g.copies(PALE,32),g.copies(DARK,26),g.copies(RED,45),g.copies(YELLOW,38),g.copies(DIFFERENT,26),g.copies(TRIM,36),g.copies(POINTS,40)});
        var t=m.getAttached(FAMILY);
        if(t!=null)n.put("tree",t.copy());
        return n;
    }
    static void preview(MobEntity m,byte[] dna){
        if(dna.length==LENGTH)m.setAttached(DNA,read(dna));
    }
    private static void row(ServerPlayerEntity p,String title,String text){
        p.sendMessage(Text.literal(title+"  ").formatted(Formatting.DARK_AQUA)
            .append(Text.literal(text).formatted(Formatting.WHITE)),false);
    }
    public static int card(ServerPlayerEntity p,MobEntity m){
        if(m==null){p.sendMessage(Text.translatable("wildbonds.card.aim"),true);return 0;}
        var g=of(m);
        var a=g.eye(-1);var b=g.eye(1);
        p.sendMessage(Text.literal("✦  ").append(m.getName()).append("  ·  G"+generation(m)).formatted(Formatting.GOLD),false);
        row(p,"Reprodução",Family.sex(m)+(Breeding.hybrid(m)?"  ·  mesma espécie  ·  "+Lineages.ingredient(Bonds.species(m)).getName().getString():""));
        if(Breeding.hybrid(m))row(p,"Matiz",degrees(g.hue())+"  ·  base "+degrees(g.inheritedHue())
            +"  ·  variação individual "+degrees(g.individualHue()));
        row(p,"Raridade da pelagem",rarityName(g.rarity()));
        row(p,"Pigmentação",g.pigment().label+"  ·  "+(g.value(POINTS)<84?"pontas escuras":g.value(POINTS)>175?"pontas claras":"tom uniforme"));
        row(p,"Íris",a.label+(a==b?"":" / "+b.label+"  ·  heterocromia"));
        row(p,"Porte",g.stature()+"  ·  "+(g.value(BUILD)>162?"robusto":g.value(BUILD)<92?"esguio":"equilibrado"));
        var hidden=new StringJoiner(", ");
        if(g.copies(WHITE,18)==1)hidden.add("albinismo");
        if(g.copies(PALE,32)==1)hidden.add("leucismo");
        if(g.copies(DARK,26)==1)hidden.add("melanismo");
        if(g.copies(RED,45)==1)hidden.add("eritrismo");
        if(g.copies(YELLOW,38)==1)hidden.add("xantismo");
        if(g.copies(DIFFERENT,26)==1)hidden.add("heterocromia");
        if(g.copies(TRIM,36)==1)hidden.add("ardósia");
        if(g.copies(POINTS,40)==1)hidden.add("sálvia");
        if(hidden.length()>0)row(p,"Portador",hidden.toString());
        var tree=m.getAttached(FAMILY);
        if(tree==null)row(p,"Origem","Fundador · sem ascendência registrada");
        else for(String key:List.of("a","b")){
            String branch=tree.getString(key+"A");
            row(p,key.equals("a")?"Ramo I":"Ramo II",tree.getString(key)+" #"+tree.getUuid(key+"Id").toString().substring(0,5)
                +(branch.isEmpty()?"":"  ←  "+branch+" × "+tree.getString(key+"B")));
        }
        return 1;
    }
}
