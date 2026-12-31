package dev.wildbonds.client;

import dev.wildbonds.persistence.*;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.*;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.*;
import net.minecraft.nbt.*;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.*;
import net.minecraft.util.math.BlockPos;
import java.util.*;
import org.lwjgl.glfw.GLFW;
import static dev.wildbonds.persistence.Atlas.*;

public class AtlasScreen extends Screen {
    static BreedingPace pace=BreedingPace.PADRAO;
    static String lay(Lineages.Cross line){return BreedingPace.days(pace.lay(line.gestation()));}
    static String hatch(Lineages.Cross line){return BreedingPace.days(pace.hatch(line.incubation()));}
    static void register(){
        var key=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.wildbonds.atlas",GLFW.GLFW_KEY_J,"key.categories.wildbonds"));
        ClientTickEvents.END_CLIENT_TICK.register(c->{while(key.wasPressed())if(c.currentScreen==null&&c.player!=null)open(0);});
        ClientPlayNetworking.registerGlobalReceiver(Data.ID,(packet,ctx)->{
            var n=packet.n();
            if(n.contains("pace")){
                try{pace=BreedingPace.valueOf(n.getString("pace"));}catch(IllegalArgumentException ex){pace=BreedingPace.PADRAO;}
                return;
            }
            if(n.contains("mount")){TrailHud.mount=n;return;}
            if(n.contains("title")){TrailHud.notice(n.getString("title"),n.getString("animal"));return;}
            if(n.getBoolean("discovery"))TrailHud.notice("Espécie estudada",name(n.getString("focus")));
            if(ctx.client().currentScreen instanceof AtlasScreen screen && n.contains("selected")){
                screen.log=n.getCompound("log");screen.filter();screen.describe();return;
            }
            if(ctx.client().currentScreen==null)ctx.client().setScreen(n.getBoolean("board")?new BoardScreen(n):new AtlasScreen(n));
        });
        TrailHud.register();
    }
    static void volume(int page){
        if(ClientPlayNetworking.canSend(Query.ID))ClientPlayNetworking.send(new Query(page,"volume",""));
    }
    static void open(int page){
        if(ClientPlayNetworking.canSend(Query.ID))ClientPlayNetworking.send(new Query(page,"",""));
    }
    static final int DARK=0xff231a1a,WOOD=0xff5a3426,BRASS=0xffbd8342,GOLD=0xffffd889,
        INK=0xff432e21,TEAL=0xff194944,MINT=0xff9ad3b5,PAPER=0xfff5e3bc,CREAM=0xfffff1d1,RED=0xff903e26;
    record Hot(int x,int y,int w,int h,Runnable run){}
    record Entry(String key,String id,String label,String terms,NbtCompound n,Lineages.Cross line,int volume){}
    final List<Hot> buttons=new ArrayList<>();
    final List<Entry> catalog=new ArrayList<>(),animals=new ArrayList<>(),books=new ArrayList<>(),results=new ArrayList<>();
    final List<String> lines=new ArrayList<>();
    final NbtCompound data;
    NbtCompound log;
    int page,tab,first,scroll,l,t,r,b,fold,mx,my,visible,offset,variant;
    String term="",tip="";
    TextFieldWidget search,note;
    Entry current,compare;
    boolean starred,baby,mask,drag,bookHelp;
    int facet,discovered,youngCount,rareCount,epicCount;
    private static final String[] SPECIES={"Todas","Novas","Vistas","Épicas","Aquáticas","Terrestres","Na família"};
    private static final String[] OWNED={"Todos","Filhotes","Adultos","Raros","Épicos","Presentes","Ausentes","Trabalho","Treinar","Cuidados"};
    private final Set<String> ownedForms=new HashSet<>();
    private static boolean epic(Entry e){return (e.line!=null||e.id.equals("ferrabras"))&&!Mutation.basic(e.id)&&!e.n.getBoolean("natural");}
    private boolean matches(Entry e){
        if(page==0)return switch(facet){
            case 1->log.getInt("d."+e.id)==0;
            case 2->log.getInt("d."+e.id)>0;
            case 3->epic(e);
            case 4->e.line!=null&&e.line.wet();
            case 5->e.line==null||!e.line.wet();
            case 6->ownedForms.contains(e.id);
            default->true;
        };
        if(page==1)return switch(facet){
            case 1->e.n.getBoolean("baby");
            case 2->!e.n.getBoolean("baby");
            case 3->e.n.getInt("rarity")>=2;
            case 4->epic(e);
            case 5->e.n.getBoolean("live");
            case 6->!e.n.getBoolean("live");
            case 7->e.n.getCompound("life").contains("job");
            case 8->e.n.getBoolean("epicTree")&&e.n.getInt("available")>0;
            case 9->e.n.getFloat("hp")<e.n.getFloat("max")||e.n.getCompound("life").getInt("comfort")<30;
            default->true;
        };
        return true;
    }
    final boolean workshop;
    ItemStack[] materials=new ItemStack[0];
    boolean locked(Entry e){return page==2&&e.volume<=VOLUMES&&!learned(log,e.volume);}
    MobEntity model;
    FamilyPlate family;
    final Deque<Entry> kinBack=new ArrayDeque<>();
    void focusKin(Entry relative,boolean ficha){
        if(!ficha&&relative!=current&&current!=null){
            if(kinBack.size()>=32)kinBack.removeLast();
            kinBack.push(current);
        }
        if(!results.contains(relative)){
            starred=false;facet=0;term="";search.setText("");filter();
        }
        first=Math.clamp(results.indexOf(relative)-visible/2,0,Math.max(0,results.size()-visible));
        select(relative,ficha?0:2);
    }
    void exitKin(){
        if(kinBack.isEmpty())select(current,0);
        else{
            Entry previous=kinBack.pop();
            first=Math.clamp(results.indexOf(previous)-visible/2,0,Math.max(0,results.size()-visible));
            select(previous,2);
        }
    }
    @Override public void close(){
        if(family!=null){exitKin();return;}
        super.close();
    }
    float angle=-75,zoom=1;
    DrawContext d;
    static String name(String id){
        if(id.isBlank())return "Registro antigo";
        String key="entity.wildbonds."+id;
        return Text.translatable(net.minecraft.client.resource.language.I18n.hasTranslation(key)?key:"entity.minecraft."+id).getString();
    }
    static String food(String id){return Lineages.ingredient(id).getName().getString();}
    static String clean(String s){return java.text.Normalizer.normalize(s.toLowerCase(Locale.ROOT),java.text.Normalizer.Form.NFD).replaceAll("\\p{M}+","");}
    public AtlasScreen(NbtCompound n){
        super(Text.literal("Atlas de Wild Bonds"));data=n;log=n.getCompound("log");
        if(!n.getBoolean("board")){
            var all=new ArrayList<>(Lineages.ALL);all.addAll(Lineages.EXCLUSIVE);all.add(Lineages.SOLARCA);
            for(var epic:MarineEpic.ALL)all.add(epic.lineage);
            for(var line:all){
                String id=line.id();var v=Lineages.variant(id);
                if(log.getInt("d."+id)>0)discovered++;
                catalog.add(new Entry(id,id,name(id),clean(name(id)+" "+name(line.a())+" "+name(line.b())+" "+(line.wet()?"aquático":"terrestre")+" "+(v==null?"":v.name(true))),new NbtCompound(),line,0));
            }
            // Ferrabrás has its own model and powers, but no registered cross.
            String mech="ferrabras";
            if(log.getInt("d."+mech)>0)discovered++;
            catalog.add(new Entry(mech,mech,name(mech),clean(name(mech)+" golem ferro terrestre cabine"),new NbtCompound(),null,0));
            catalog.sort(Comparator.comparing(e->clean(e.label)));
        }
        for(var item:n.getList("rows",10)){
            var row=(NbtCompound)item;
            String id=row.getString("form"),label=row.getString("name");
            if(label.isBlank())label=name(id.isEmpty()?row.getString("base").replace("minecraft:",""):id);
            String terms=label+" "+name(id)+" "+row.getString("coat")+" "+row.getString("sex")+" G"+row.getInt("gen")+" "+(row.getBoolean("baby")?"filhote":"adulto");
            terms+=" "+row.getString("size")+" "+row.getString("eyes")+" "+Genome.rarityName(row.getInt("rarity"));
            ownedForms.add(id);
            terms+=" "+row.getCompound("life").getString("job")+" "+row.getCompound("life").getString("trait")+" "+row.getCompound("life").getString("temper");
            if(row.getCompound("life").getBoolean("twin"))terms+=" gêmeos";
            if(row.getBoolean("baby"))youngCount++;
            if(row.getInt("rarity")>=2)rareCount++;
            if((Lineages.byId(id)!=null||id.equals("ferrabras"))&&!Mutation.basic(id)&&!row.getBoolean("natural"))epicCount++;
            animals.add(new Entry(row.getString("key"),id,label,clean(terms),row,Lineages.byId(id),0));
        }
        animals.sort(Comparator.comparing(e->clean(e.label)));
        workshop=!learned(log,0)&&!n.getBoolean("board");
        for(int i=workshop?0:1;i<=19;i++)books.add(new Entry("v"+i,"",NAMES[i],clean(NAMES[i]),new NbtCompound(),null,i));
        int route=n.getInt("page");
        page=switch(route){case 6,11,12,13,15,18->1;case 0,2,4,7,9,10,17->0;default->2;};
        if(workshop||n.getBoolean("volume"))page=2;
        current=page==2?books.get(workshop?route:route-1):null;
        if(page!=2&&(route==0||route==9||route==10||page==1||route==17)){
            for(var e:animals)if(e.n.getString("entity").equals(n.getString("target"))){current=e;page=1;break;}
            if(page==0)for(var e:catalog)if(e.id.equals(n.getString("focus")))current=e;
        }
        if(page==0&&route==7)term="primordiais";
        if(page==0&&route==17)starred=true;
        tab=page==2?0:route==10?1:route==12?2:route==13?4:route==4?3:0;
        mask=TrailHud.discover;
    }
    @Override public boolean shouldPause(){return false;}
    @Override public void renderBackground(DrawContext g,int x,int y,float delta){}
    @Override protected void init(){
        int w=Math.min(526,width-12),h=Math.min(302,height-12);
        l=(width-w)/2;t=(height-h)/2;r=l+w;b=t+h;fold=l+Math.round(w*.39f);
        visible=Math.max(1,(h-108)/19);
        search=new TextFieldWidget(textRenderer,l+16,t+37,fold-l-32,14,Text.literal("Buscar"));
        search.setDrawsBackground(false);search.setEditableColor(0xff503423);search.setText(term);

        search.setChangedListener(s->{term=s;first=0;filter();});
        addDrawableChild(search);
        note=new TextFieldWidget(textRenderer,fold+15,b-49,r-fold-72,16,Text.literal("Nota"));
        note.setMaxLength(220);note.setPlaceholder(Text.literal("Sua anotação…"));
        addDrawableChild(note);
        filter();select(current,tab);
        if(current!=null)first=Math.clamp(results.indexOf(current)-visible/2,0,Math.max(0,results.size()-visible));
    }
    boolean hidden(Entry e){return mask&&e.volume==0&&e.key.equals(e.id)&&log.getInt("d."+e.id)==0;}
    void filter(){
        results.clear();String[] words=clean(term).strip().split("\\s+");
        for(var e:page==0?catalog:page==1?animals:books){
            if(page==2&&e.volume>8&&e.volume<18)continue;
            if(starred&&!log.getBoolean("f."+e.key))continue;
            if(!matches(e))continue;
            boolean ok=true;
            for(String word:words){
                boolean found=switch(word){
                    case "primordiais" -> MarineEpic.byId(e.id)!=null;
                    case "epico","epicos" -> epic(e);
                    case "favorito","favoritos" -> log.getBoolean("f."+e.key);
                    default -> e.terms.contains(word);
                };
                if(!found){ok=false;break;}
            }
            if(!ok)continue;
            results.add(e);
        }
        first=Math.clamp(first,0,Math.max(0,results.size()-visible));
        if(current==null||!results.contains(current))select(results.isEmpty()?null:results.getFirst(),tab);
    }
    void go(int next,String q,int v){
        if(workshop&&next!=2)return;
        page=next;tab=0;first=0;starred=false;facet=0;term=q;current=null;
        search.setText(q);filter();
        if(v>0)select(books.get(workshop?v:v-1),0);
        if(current!=null)first=Math.clamp(results.indexOf(current)-visible/2,0,Math.max(0,results.size()-visible));
    }
    void select(Entry e,int mode){
        bookHelp=false;
        if(e!=null&&locked(e))materials=Library.ingredients(e.volume);
        current=e;tab=mode;scroll=0;variant=0;angle=-75;zoom=1;model=null;baby=e!=null&&e.n.getBoolean("baby");
        if(tab!=2||page!=1)kinBack.clear();
        family=tab==2&&page==1&&e!=null?new FamilyPlate(this,e):null;
        search.setVisible(family==null);
        if(family!=null)setFocused(null);
        if(note!=null){note.setText(e==null?"":log.getString("n."+e.key));note.setVisible(e!=null&&tab==4&&page!=2&&!hidden(e));}
        describe();
    }
    void add(String s){
        for(var part:s.split("\n"))for(var line:textRenderer.getTextHandler().wrapLines(part,r-fold-32,net.minecraft.text.Style.EMPTY))lines.add(line.getString());
    }
    String percent(int x,int y){return x*y*25+"%";}
    static final String[] traits={"Albinismo","Leucismo","Melanismo","Eritrismo","Xantismo","Heterocromia","Ardósia","Sálvia"};
    String where(NbtCompound n){return n.getString("dim").replace("minecraft:","")+" • "+BlockPos.fromLong(n.getLong("pos")).toShortString();}
    void describe(){
        lines.clear();if(current==null||textRenderer==null)return;
        var e=current;var n=e.n;var line=e.line;
        if(page==2){
            if(locked(e))return;
            if(e.volume==6){
                add("Nascimentos da família");
                for(var birth:log.getList("births",8))add(birth.asString());
                add("Últimos acontecimentos");for(var s:log.getList("history",8))add(s.asString());}
            if(e.volume==19)add("Agache e use a bancada com a mão vazia para fabricar itens. Consulte as receitas na lista.");
            add(Library.read(e.volume));if(e.volume==14&&data.contains("egg"))add(data.getString("egg"));return;}
        if(page==0&&line==null){
            if(hidden(e)){add("Pista de campo • cabine de aço.");return;}
            if(tab==4)add(log.getString("n."+e.key));
            else{
                add("Épico terrestre • Golem de ferro com cabine. Sem receita de cruza registrada.");
                add("Aguarde o fechamento da cabine e confira a energia antes de ativar a sobrecarga.");
                skills(e.id);
            }
            return;
        }
        if(hidden(e)){add("Pista de campo • "+name(line.a())+" × "+name(line.b())+". Observe o híbrido e abra o Atlas mirando nele.");return;}
        if(tab==4){add("Registro particular • "+e.label);add(log.getString("n."+e.key));return;}
        if(tab==1){
            if(page==0){add("O tom combina os genes dos pais e uma variação individual. Use Amostra para ver outro exemplar. A pigmentação pode ocultar outros traços recessivos.");return;}
            if(!n.contains("dna")){add("Aproxime-se deste animal para atualizar a ficha.");return;}
            add(n.getString("coat")+" • "+n.getString("size")+"\nÍris • "+n.getString("eyes")+"\nMatiz "+n.getInt("hue")+"°  •  base "+n.getInt("baseHue")+"°  •  desvio "+(n.getInt("hue")-n.getInt("baseHue"))+"°");
            if(n.contains("rarity"))add("Pelagem "+Genome.rarityName(n.getInt("rarity")).toLowerCase(Locale.ROOT)+" • variação de porte "+(n.getInt("frame")>0?"+":"")+n.getInt("frame")/10f+"%");
            int[] a=n.getIntArray("genes");
            boolean pair=compare!=null&&compare!=e;
            if(pair){
                add(compare.label+"  /  "+e.label);
                var otherLife=compare.n.getCompound("life");
                var thisLife=n.getCompound("life");
                add("Vida máxima • "+Math.round(compare.n.getFloat("max"))+" / "+Math.round(n.getFloat("max")));
                add("Afinidade • "+compare.n.getInt("level")+" / "+n.getInt("level"));
                add("Porte • "+compare.n.getString("size")+" / "+n.getString("size"));
                add("Matiz • "+compare.n.getInt("hue")+"° / "+n.getInt("hue")+"°");
                if(otherLife.contains("trait")&&thisLife.contains("trait")){
                    add(otherLife.getString("trait")+" / "+thisLife.getString("trait"));
                    for(var k:new String[]{"trust","comfort","wins"})add((k.equals("trust")?"Laço":k.equals("comfort")?"Conforto":"Vitórias")+" • "+otherLife.getInt(k)+" / "+thisLife.getInt(k));
                }
                var mixed=compare.line==null&&line==null?Lineages.cross(compare.id,e.id):null;
                boolean ok=(mixed!=null||compare.id.equals(e.id)&&compare.n.getBoolean("natural")==n.getBoolean("natural"))&&!compare.n.getString("sex").equals(n.getString("sex"))&&!n.getBoolean("baby")&&!compare.n.getBoolean("baby")&&compare.n.contains("dna")&&(line!=null||Lineages.DIETS.containsKey(e.id));
                if(!ok){add("Par incompatível para esta previsão. Selecione dois adultos de sexos opostos e formas compatíveis.");return;}
                var g1=otherLife.getIntArray("physical");var g2=thisLife.getIntArray("physical");
                if(g1.length==10&&g2.length==10){
                    if(mixed!=null&&!mixed.id().isBlank())add("Cruza prevista • "+name(mixed.id()));
                    add("Filhote • índice genético de 0 a 100");
                    add("Cada combinação vale 25% antes das mutações. Valores repetidos somam chances.");
                    for(int i=0;i<5;i++){
                        var values=Physique.forecast(g1,g2,i);
                        add(Physique.LABEL[i]+" • "+values[0]+" / "+values[1]+" / "+values[2]+" / "+values[3]);
                    }
                    add("Treino e talentos ficam com os pais.");
                }
                add("Com "+compare.label+" • chance de duas cópias antes de mutações e prioridade de pigmentos");
            }
            int[] other=pair?compare.n.getIntArray("genes"):a;
            for(int i=0;i<Math.min(a.length,other.length);i++)add(traits[i]+" • "+(pair?percent(a[i],other[i]):new String[]{"ausente","portador","duas cópias"}[a[i]]));
            return;
        }
        if(family!=null)return;
        if(page==1&&tab==5){
            if(n.getBoolean("observed")){
                add("Inspeção de campo • "+name(e.id));
                add("Armadura "+n.getInt("armor")+" • "+n.getString("gear"));
                add("Trabalhos e registros particulares aparecem para o dono.");
                return;
            }
            var d=n.getCompound("life");
            var job=d.getString("job");
            add(job.isEmpty()?"Livre de tarefas":"Ordem • "+job+" • "+BlockPos.fromLong(d.getLong("base")).toShortString());
            add("Ciclos de trabalho • "+d.getInt("trips")+"   |   Carga • "+n.getInt("used")+"/"+n.getInt("slots"));
            add("Nutrição • fibra, água, favorito e minerais");
            StringJoiner meals=new StringJoiner(" • ");
            for(int i=0;i<4;i++)if(d.getLong("nut"+i)>data.getLong("now"))meals.add(new String[]{"Fibra","Água","Petisco","Minerais"}[i]);
            add(meals.length()==0?"Sem refeições recentes":meals.toString());
            add("Equipamento • "+(n.getString("gear").isBlank()?"livre":n.getString("gear")));
            add("Alt + "+CompanionWheel.bound().getString()+" • selecione um trabalho. Pesca e coleta pedem um clique no funil. Parar libera o destino.");
            add("Faixas genéticas adultas antes do treino • vida 75–125%, dano 70–130%, defesa 0–14%, fôlego 70–130%, velocidade 85–115% da base.");
            add("Treine ao percorrer distâncias, trabalhar e enfrentar hostis. Cada atributo ganha até 1.000 pontos pessoais.");
            if(n.getBoolean("epicTree")){
                add("Talentos permanentes • "+n.getInt("available")+" ponto(s) livres");
                add("Vigor • +4% vida e +1,2% defesa por grau.");
                add("Fúria • +6% de dano por grau.");
                add("Ímpeto • +2,5% velocidade e −5% de recarga do poder por grau.");
                add("Pontos por afinidade e a cada 1.500 de treino total. Até 7 pontos, 3 por ramo.");
            }
            return;
        }
        if(tab==3||tab==2){
            if(e.id.equals("solarca")&&tab==2){
                add("Evolução • use a Coroa da aurora num Boiadeiro adulto de afinidade III, livre, de dia e a céu aberto.");
                add("Coroa • girassol, vara de blaze, maçã dourada, ametista, duas barras de ouro e lágrima de ghast.");
                add("Dois Solarcas adultos podem gerar um ovo de Solarca.");
            }else if(line!=null && tab==2){
                add(name(line.a())+" × "+name(line.b())+"\n"+food(line.a())+" + "+food(line.b()));
                var epic=MarineEpic.byId(e.id);
                if(epic!=null)add("Golfinho • ofereça "+MarineEpic.cost(epic.offering)+" × "+epic.offering.getName().getString()+" antes do par.");
                var v=Lineages.variant(e.id);
                if(v!=null)add(v.name(true)+" na forma natural. Para a épica, ofereça "+v.cost()+" × "+v.gift().getName().getString()+" a "+name(v.parent())+".");
                add("Gestação "+lay(line)+" d • ovo "+hatch(line)+" d • crescimento "+line.growth()+" d");
                add(line.wet()?"Piscina 5 × 5 × 5 com pepinos-do-mar.":"Cercado 7 × 7 com feno ou musgo.");
                add("Dois híbridos da mesma forma e variante também geram um ovo.");
                add("Ritmo do servidor • "+pace.name()+" • mutação por par "+pace.rate());
            }
            if(page==1)add("Carga • "+n.getInt("used")+" / "+n.getInt("slots")+" espaços\nEquipamento visível • "+(n.getString("gear").isBlank()?"nenhum registrado":n.getString("gear")));
            if(tab==3){
                if(page==1)add("Ctrl + "+CompanionWheel.bound().getString()+" • carinho, comida e patrulha. Marque de 2 a 8 pontos onde o animal estiver. Resgate na mesma dimensão, com espaço livre atrás de você.");
                if(line!=null)for(String parent:new String[]{line.a(),line.b()})switch(parent){
                    case "sheep" -> add("Tesoura • 1 a 3 blocos de lã a cada 10 min.");
                    case "cow","mooshroom" -> add("Balde • leite a cada 2 min e 30 s.");
                    case "bee" -> add("Frasco de vidro • mel a cada 5 min.");
                }
                add(Library.keys());
                if(line!=null){add(Talents.trait(line.a(),5));add(Talents.trait(line.b(),5));}
            }
            skills(e.id);return;
        }
        if(page==1){
            if(n.getBoolean("natural")&&Lineages.variant(e.id)!=null)add(Lineages.variant(e.id).name(true));
            add(name(e.id)+" • "+n.getString("sex")+" • G"+n.getInt("gen")+"\nVida "+Math.round(n.getFloat("hp"))+" / "+Math.round(n.getFloat("max"))+"    Afinidade "+n.getInt("level"));
            add("Armadura "+n.getInt("armor")+" • "+(n.getString("gear").isBlank()?"Sem equipamento":n.getString("gear")));
            add((n.getBoolean("live")?"Na consulta":"Último registro há "+Math.max(0,data.getLong("now")-n.getLong("seen"))/20+" s")+" • "+where(n));
            if(n.contains("rarity"))add("Pelagem • "+n.getString("coat")+" • "+Genome.rarityName(n.getInt("rarity")));
            if(n.getInt("grow")>0)add("Crescimento • "+n.getInt("grow")/20+" s restantes");
            add(n.getString("care"));
            var life=n.getCompound("life");
            if(life.contains("ability")){
                add("Dano "+(n.contains("attack")?String.format(Locale.ROOT,"%.1f",n.getFloat("attack")):"por habilidade")+" • Defesa "+Math.round(life.getFloat("protection")*100)+"%");
                add("Fôlego "+Math.round(life.getFloat("endurance")*100)+"% • Velocidade "+String.format(Locale.ROOT,"%.3f",n.getFloat("speed")));
            }
            if(life.contains("trait")){
                add(life.getString("trait")+" • "+life.getString("temper"));
                add("Laço "+life.getInt("trust")+"/100 • Conforto "+life.getInt("comfort")+"/100");
                if(life.contains("friendName"))add("Amizade • "+life.getString("friendName")+" • "+life.getInt("friendship")+"/100");
                if(life.contains("route"))add("Patrulha • "+life.getLongArray("route").length+" pontos registrados");
                add("Vitórias • "+life.getInt("wins"));
                for(int i=0;i<5;i++)if(!life.getString("fight"+i).isEmpty())add(life.getString("fight"+i));
            }
            if(n.contains("favorite")){
                var food=net.minecraft.registry.Registries.ITEM.get(Identifier.of(n.getString("favorite")));
                add("Favorito • "+food.getName().getString()+"\nUse /vinculos alimentar com o petisco na mão.");
            }
            if(life.contains("birth")){
                long birth=life.getLong("birth"),age=Math.max(0,data.getLong("now")-birth);
                add("Nasceu no dia "+(birth/24000+1)+(life.getBoolean("twin")?" • gêmeos":"")+
                    "\nIdade • "+age/24000+" dias • aniversário em "+(30-age/24000%30)+" dias");
                add("Local de nascimento • "+life.getString("birthDim").replace("minecraft:","")+" • "+
                    BlockPos.fromLong(life.getLong("birthPos")).toShortString());
            }
            long metres=life.getLong("cm")/100;
            add("Distância percorrida • "+metres+" m");
            add("Última posição • dia "+(n.getLong("seen")/24000+1));
            if(log.contains("since."+e.key))add("Primeiro registro • dia "+(1+log.getLong("since."+e.key)/24000));
        }else{
            add(e.id.equals("solarca")?"Evolução do Boiadeiro • Coroa da aurora":name(line.a())+" × "+name(line.b())+"  •  "+(line.wet()?"Aquático":"Terrestre"));
            add(line.wet()?"Prepare o ninho submerso antes da postura. A cesta pausa a incubação durante o transporte.":"Reserve um cercado com espaço para a mãe e o filhote. A incubação pausa se a mãe se afastar.");
            add(new String[]{"No catálogo","Avistado","Estudado","Vinculado","Reproduzido"}[log.getInt("d."+e.id)]+" • "+animals.stream().filter(o->o.id.equals(e.id)).count()+" na família");
        }
        skills(e.id);
    }
    boolean parent(Entry child,Entry e){
        var t=child.n.getCompound("tree");
        for(String k:List.of("aId","bId"))if(t.containsUuid(k)&&t.getUuid(k).toString().equals(e.n.getString("entity")))return true;
        return false;
    }
    void skills(String id){
        var s=Talents.get(id);if(s!=null)add(s.name()+" • "+s.effect()+"\nAfinidade V • "+s.mastery());
        if(net.minecraft.client.resource.language.I18n.hasTranslation("wildbonds.power.info."+id))
            add(Text.translatable("wildbonds.power.info."+id,Text.keybind("key.wildbonds.skill"),Text.keybind("key.wildbonds.secondary"),Text.keybind("key.wildbonds.dive"),Text.keybind("key.jump"),Text.keybind("key.wildbonds.special")).getString());
    }
    void text(String s,int x,int y,int w,int color){d.drawText(textRenderer,textRenderer.trimToWidth(s,Math.max(0,w)),x,y,color,false);}
    boolean over(int x,int y,int w,int h){return mx>=x&&my>=y&&mx<x+w&&my<y+h;}
    void hit(int x,int y,int w,int h,Runnable run){buttons.add(new Hot(x,y,w,h,run));}
    void button(int x,int y,int w,String label,boolean on,Runnable run){
        boolean hover=over(x,y,w,15);
        d.fill(x,y,x+w,y+15,on?TEAL:hover?0xffd7af6b:0xffe7ce9c);
        d.fill(x,y+14,x+w,y+15,on?BRASS:0xffb69769);
        text(label,x+Math.max(3,(w-textRenderer.getWidth(label))/2),y+4,w-5,on?CREAM:INK);
        hit(x,y,w,15,run);
    }
    void flip(){if(TrailHud.sound)client.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.ITEM_BOOK_PAGE_TURN,1f));}
    void save(String value){ClientPlayNetworking.send(new Query(0,current.key,value));}
    void book(int v){
        if(workshop){go(2,"",0);select(books.getFirst(),0);first=0;return;}
        if(v==19||v==4){crossGuide();return;}
        switch(v){
            case 2->go(0,"",0);
            case 3,6,10,11,12,13,15,18->{go(1,"",0);select(current,v==3||v==10?1:v==12?2:v==13?4:0);}

            case 7->go(0,"primordiais",0);
            case 17->{go(0,"",0);starred=true;filter();}
            default->go(0,"",0);
        }
    }
    void crossGuide(){
        if(learned(log,4))client.setScreen(new BreederBook());
        else go(2,"",4);
    }
    void padlock(int x,int y){
        d.fill(x+1,y,x+6,y+5,DARK);
        d.fill(x+2,y+1,x+5,y+4,CREAM);
        d.fill(x,y+3,x+7,y+9,DARK);
        d.fill(x+1,y+4,x+6,y+8,GOLD);
        d.fill(x+3,y+5,x+4,y+7,WOOD);
    }
    private static final ItemStack[] BOOK_RECIPE={new ItemStack(Items.PAPER,3),new ItemStack(Items.LEATHER)};
    void blueprint(Entry e,int x,int y,int w){
        ItemStack[] needs=bookHelp?BOOK_RECIPE:materials;
        int available=b-29-y;
        int step=available>=135?23:19;
        text(bookHelp?"Livro comum • 2 × 2":"Grade 2 × 2 • qualquer ordem",x,y,w,TEAL);
        y+=12;
        for(var stack:needs){
            boolean found=client.player.getInventory().count(stack.getItem())>=stack.getCount();
            d.fill(x,y,x+w,y+step-1,found?0x29327c55:0x21a06a37);
            d.fill(x,y,x+2,y+step-1,found?TEAL:BRASS);
            int cy=y+(step-1)/2;
            d.drawItem(stack,x+5,cy-8);
            String label=(stack.getCount()>1?stack.getCount()+" × ":"")+stack.getName().getString();
            text(label,x+25,cy-4,w-61,INK);
            text(found?"OK":"Falta",x+w-31,cy-4,30,found?TEAL:RED);
            y+=step;
        }
        y+=4;
        String hint=bookHelp?"Faça papel com três canas em linha na bancada. Junte três papéis e um couro.":Library.hint(e.volume);
        if(needs.length==0)hint="Receita indisponível neste mundo.";
        if(available>=140){text("Onde procurar",x,y,w,RED);y+=12;}
        for(var line:textRenderer.wrapLines(Text.literal(hint),w-3)){
            if(y+9>b-27)break;
            d.drawText(textRenderer,line,x,y,INK,false);y+=10;
        }
        if(y+27<b-27&&!bookHelp){
            y+=5;
            for(var line:textRenderer.wrapLines(Text.literal(e.volume==0?"Fabrique o Atlas para usar J. Já tem um? Use o item uma vez.":"Ao fabricar, o volume fica salvo. Se recebeu um exemplar, use-o para registrar."),w-3)){
                if(y+9>b-27)break;
                d.drawText(textRenderer,line,x,y,TEAL,false);y+=10;
            }
        }
        button(x,b-25,w,bookHelp?"‹ Voltar à receita":"Como fazer um livro?",true,()->bookHelp=!bookHelp);
    }
    void diagram(int cx,int cy,int count,boolean water){
        for(int i=0;i<count;i++)for(int j=0;j<count;j++){
            int px=cx+(i-j)*5,py=cy+(i+j)*2;
            boolean edge=i==0||j==0||i==count-1||j==count-1;
            int color=water?0xff388197:edge?0xff9a6236:0xff829553;
            d.fill(px-4,py+1,px+5,py+4,water?0xff285a67:0xff69502e);
            d.fill(px-4,py,px+5,py+2,color);
            d.fill(px-2,py-1,px+3,py+3,color);
            d.fill(px-2,py-1,px+2,py,water?0xff82cec6:0xffc7be72);
            if(edge&&!water&&i%2==0&&j%2==0)d.fill(px-1,py-5,px+1,py,WOOD);
        }
        String s=water?"5 × 5 × 5":"7 × 7";
        text(s,cx-textRenderer.getWidth(s)/2,cy+30,58,TEAL);
    }
    void sprig(int x,int y,int dir){
        for(int i=0;i<6;i++){
            int tx=x+dir*i*3,ty=y-i*3;
            d.fill(tx-1,ty-2,tx+2,ty+1,0xff976942);
            if(i%2==0){
                int side=tx+dir*5;
                d.fill(side-3,ty-1,side+3,ty+2,0xff89956a);
                d.fill(side,ty-2,side+3,ty,0xff748164);
            }else{
                d.fill(tx-1,ty-7,tx+2,ty-2,0xff778659);
                d.fill(tx-2,ty-7,tx+1,ty-5,0xffa9a770);
            }
        }
    }
    // Somente duas páginas de miniaturas, liberadas com a tela do Atlas.
    final LinkedHashMap<String,MobEntity> portraits=new LinkedHashMap<>(24,.75f,true);
    void miniature(Entry e,int x,int y,boolean shadow,boolean active){
        MobEntity m=portraits.get(e.key);
        if(m==null&&!e.id.isBlank()){
            UUID seed=page==1?UUID.fromString(e.n.getString("entity")):new UUID(82,e.id.hashCode());
            m=Atlas.portrait(client.world,e.id,e.n,e.n.getBoolean("baby"),seed);
            if(m!=null){
                portraits.put(e.key,m);
                if(portraits.size()>2*visible)portraits.pollFirstEntry();
            }
        }
        if(m==null){FamilyPlate.stamp(d,FamilyPlate.PRINT,x+2,y+1,16,16);return;}
        if(active){
            d.fill(x,y+2,x+20,y+16,GOLD);
            d.fill(x+1,y+1,x+19,y+17,GOLD);
        }
        int size=Math.round(Math.min(14f/Math.max(.8f,m.getHeight()*1.32f),19f/Math.max(1.35f,m.getWidth()*1.75f)));
        renderAnimal(m,x,y,20,18,FamilyPlate.fit(m,e.id,size),shadow);
    }
    private void renderAnimal(MobEntity m,int x,int y,int w,int h,int size,boolean shadow){
        if(shadow){d.draw();RenderSystem.setShaderColor(0f,0f,0f,1f);}
        try{
            InventoryScreen.drawEntity(d,x,y,x+w,y+h,Math.max(1,size),0f,x+w*.5f-97,y+h*.5f-2,m);
            if(shadow)d.draw();
        }finally{
            if(shadow)RenderSystem.setShaderColor(1f,1f,1f,1f);
        }
    }
    void mystery(int x,int y,int w,int h){
        int sh=h-48;
        var e=current;
        FamilyPlate.stamp(d,FamilyPlate.DUSK,x,y,w,sh);
        d.drawBorder(x,y,w,sh,INK);
        if(model==null)model=Atlas.portrait(client.world,e.id,e.n,false,new UUID(82,e.id.hashCode()));
        if(model!=null){
            int size=(int)Math.min(sh*.69/Math.max(.85,model.getHeight()*1.28),w*.61/Math.max(1.6,model.getWidth()*1.95));
            size=FamilyPlate.fit(model,e.id,size);
            renderAnimal(model,x+2,y+2,w-4,sh-4,size,true);
        }
        String no="Nº "+String.format("%03d",catalog.indexOf(e)+1);
        d.fill(x+4,y+4,x+46,y+17,TEAL);
        text(no,x+8,y+7,38,GOLD);
        text("Pista de campo",x+1,y+sh+6,w-2,RED);
        text(e.line==null?"Cabine de aço":name(e.line.a())+" × "+name(e.line.b()),x+1,y+sh+18,w-2,INK);
        text("Mire na criatura e abra o Atlas.",x+1,y+sh+32,w-2,TEAL);
    }
    void portrait(int x,int y,int w,int h){
        d.fill(x,y,x+w,y+h,0xffdbc598);
        d.fill(x+1,y+1,x+w-1,y+h-1,0xffefdab0);
        for(int i=6;i<w;i+=8)d.fill(x+i,y+h-5,x+i+1,y+h-(i%32==6?1:3),0xffaf8555);
        FamilyPlate.stamp(d,FamilyPlate.WOODLAND,x+1,y+1,w-2,h-2);
        if(model==null&&!current.id.isBlank()){
            UUID seed=page==1?UUID.fromString(current.n.getString("entity")):new UUID(81+variant,current.id.hashCode());
            model=Atlas.portrait(client.world,current.id,current.n,baby,seed);
            if(model!=null&&page==1&&current.n.contains("modelId")&&
                client.world.getEntityById(current.n.getInt("modelId")) instanceof MobEntity live&&
                live.getUuid().equals(seed)&&model.getType()==live.getType()){
                MountArmor.portrait(live,model);
                model.equipStack(net.minecraft.entity.EquipmentSlot.BODY,live.getEquippedStack(net.minecraft.entity.EquipmentSlot.BODY).copy());
                if(live instanceof net.minecraft.entity.passive.HorseEntity src && model instanceof net.minecraft.entity.passive.HorseEntity dst)
                    dst.setVariant(src.getVariant());
                if(live instanceof net.minecraft.entity.passive.SheepEntity src && model instanceof net.minecraft.entity.passive.SheepEntity dst){
                    dst.setColor(src.getColor());dst.setSheared(src.isSheared());
                }
                if(live instanceof net.minecraft.entity.passive.ParrotEntity src && model instanceof net.minecraft.entity.passive.ParrotEntity dst)
                    dst.setVariant(src.getVariant());
            }
        }
        if(model!=null){
            int size=(int)(zoom*Math.min((h-8)/Math.max(.84,model.getHeight()*1.4),(w-10)/Math.max(1.7,model.getWidth()*2.2)));
            InventoryScreen.drawEntity(d,x+1,y+1,x+w-1,y+h-1,Math.max(3,FamilyPlate.fit(model,current.id,current.id.equals("solarca")?Math.round(size*.76f):size)),0f,x+w*.5f+angle,y+h*.5f-4,model);
        }
        if(page==0){
            button(x+3,y+3,46,baby?"Adulto":"Filhote",baby,()->{baby=!baby;model=null;});
            button(x+w-55,y+3,52,"Amostra",false,()->{variant++;model=null;});
        }
    }
    @Override public void render(DrawContext g,int x,int y,float delta){
        d=g;mx=x;my=y;buttons.clear();tip="";
        d.fill(0,0,width,height,0xa0091416);
        d.fill(l-2,t-2,r+2,b+3,DARK);
        FamilyPlate.stamp(d,FamilyPlate.COVER,l,t,r-l,b-t);
        d.fill(l+6,t+26,fold,b-6,0xffe9d1a4);d.fill(fold,t+26,r-6,b-6,PAPER);
        FamilyPlate.stamp(d,FamilyPlate.VELLUM,l+6,t+26,r-l-12,b-t-32);
        d.fill(l+6,t+26,fold,b-6,0x16a96927);
        d.fill(fold-3,t+26,fold+2,b-6,0xffc7a272);d.fill(fold,t+26,fold+1,b-6,0xff96714a);
        for(int a=t+38;a<b-12;a+=27){d.fill(fold-5,a,fold+6,a+3,WOOD);
            d.fill(fold-4,a,fold+5,a+2,BRASS);d.fill(fold-3,a,fold+4,a+1,GOLD);}
        d.drawItem(ITEMS[data.getBoolean("board")?18:0].getDefaultStack(),l+9,t+7);
        int tw=(r-l-88)/3;
        if(workshop){
            text("Oficina de livros",l+32,t+12,r-l-94,CREAM);
        }else for(int i=0;i<3;i++){
            int j=i;button(l+30+i*tw,t+8,tw-2,new String[]{"Espécies",data.getBoolean("board")?"Prancheta":"Meus animais","Biblioteca"}[i],i==page,()->go(j,"",0));
        }
        button(r-54,t+8,22,"⚙",false,()->client.setScreen(new TrailHud.Options(this)));
        button(r-30,t+8,20,"×",false,()->client.setScreen(null));
        for(int side:new int[]{l+4,r-8})for(int edge:new int[]{t+4,b-8}){
            d.fill(side-1,edge-1,side+5,edge+5,WOOD);
            d.fill(side,edge,side+4,edge+4,BRASS);
            d.fill(side,edge,side+3,edge+1,GOLD);
        }
        if(family!=null){family.draw();return;}
        d.fill(l+11,t+32,fold-10,t+48,CREAM);
        d.fill(l+11,t+47,fold-10,t+48,BRASS);
        if(search.getText().isEmpty()&&!search.isFocused())text("Buscar…",l+16,t+37,fold-l-32,0xff846243);
        int yy=t+52;
        if(page!=2){
            int fw=Math.min(71,(fold-l-21)/2);
            boolean wide=fold-l>159;
            String info=page==0?(wide?"Vistas  ":"")+discovered+"/"+catalog.size():animals.size()+(wide?(animals.size()==1?" vínculo":" vínculos"):" total");
            text(info,l+12,yy+4,fold-l-fw-24,TEAL);
            if(over(l+10,yy,fold-l-fw-21,15))tip=page==0?
                "Espécies descobertas • "+discovered+" de "+catalog.size():
                "Adultos "+(animals.size()-youngCount)+" • Filhotes "+youngCount+" • Épicos "+epicCount+" • Raros "+rareCount;
            var choices=page==0?SPECIES:OWNED;
            button(fold-10-fw,yy,fw,choices[facet],facet!=0,()->{
                facet=(facet+1)%choices.length;first=0;filter();
            });
            if(over(fold-10-fw,yy,fw,15))tip="Filtro • "+choices[facet]+"   Clique para alternar";
            yy+=17;
        }
        for(int i=first;i<results.size()&&i<first+visible;i++,yy+=19){
            var e=results.get(i);boolean active=e==current;
            int ww=fold-l-20;
            if(active||over(l+10,yy,ww,18))d.fill(l+10,yy,l+10+ww,yy+18,active?TEAL:0xffd9b67a);
            boolean unknown=hidden(e);
            if(page!=2)miniature(e,l+13,yy,unknown,active);
            else if(e.volume<19)FamilyPlate.stamp(d,Identifier.of("wildbonds","textures/item/"+IDS[e.volume]+".png"),l+12,yy+1,16,16);
            else d.drawItem(ITEMS[e.volume].getDefaultStack(),l+12,yy+1);
            if(locked(e))padlock(l+22,yy+9);
            if(page!=2&&!unknown&&over(l+10,yy,ww,18))tip="Botão direito • "+(log.getBoolean("f."+e.key)?"Remover dos favoritos":"Marcar favorito");
            String s=(log.getBoolean("f."+e.key)?"★ ":"")+(unknown?"Registro "+String.format("%03d",catalog.indexOf(e)+1):e.label);
            text(s,l+35,yy+5,ww-(page==1?39:27),active?CREAM:INK);
            if(page==1){
                var life=e.n.getCompound("life");
                int color=e.n.getFloat("hp")<e.n.getFloat("max")*.5f?RED:life.contains("job")?0xff318f92:0xff779344;
                int size=(int)((ww-38)*e.n.getFloat("hp")/Math.max(1,e.n.getFloat("max")));
                d.fill(l+35,yy+15,l+35+size,yy+17,color);
                if(life.contains("job"))text("⚒",fold-21,yy+5,10,active?CREAM:TEAL);
            }
            if(active)d.fill(l+10,yy,l+12,yy+18,BRASS);
            if(!active)d.fill(l+32,yy+17,fold-12,yy+18,0x2691693f);
            hit(l+10,yy,ww,18,()->select(e,tab));
        }
        button(l+11,b-38,20,"‹",false,()->first=Math.max(0,first-visible));
        button(fold-31,b-38,20,"›",false,()->first=Math.min(Math.max(0,results.size()-visible),first+visible));
        text((results.isEmpty()?0:first+1)+"–"+Math.min(first+visible,results.size())+" / "+results.size(),l+35,b-34,fold-l-68,INK);
        if(page!=2){
            button(l+11,b-22,46,"★",starred,()->{starred=!starred;first=0;filter();});
            if(page==0)button(l+60,b-22,fold-l-71,mask?"Descobrir":"Completo",mask,()->{mask=!mask;TrailHud.discover=mask;TrailHud.save();select(current,tab);});
            else button(l+60,b-22,fold-l-71,"Atualizar",false,()->{close();open(6);});
        }
        if(page==2){
            int count=0;
            for(int i=1;i<=VOLUMES;i++)if(learned(log,i))count++;
            text("Acervo  "+count+" / "+VOLUMES,l+13,b-21,fold-l-23,TEAL);
            int unit=(fold-l-22)/VOLUMES;
            for(int i=0;i<VOLUMES;i++)d.fill(l+12+i*unit,b-11,l+11+(i+1)*unit,b-9,i<count?TEAL:0xffba945b);
        }
        if(page==1&&learned(log,6)&&yy+28<b-40&&current!=null){
            d.fill(l+12,yy+6,fold-11,yy+7,BRASS);
            text("CADERNO DE CAMPO",l+15,yy+12,fold-l-30,RED);
            int row=yy+26;
            for(var event:log.getList("history",8)){
                if(row>b-51)break;
                String summary=event.asString().replace("Vínculo registrado","Vínculo").replace("Filhote registrado","Nascimento");
                var wrapped=textRenderer.wrapLines(Text.literal(summary),fold-l-29);
                if(row+11*wrapped.size()>b-40)break;
                for(var part:wrapped){d.drawText(textRenderer,part,l+15,row,INK,false);row+=11;}
                row+=2;
            }
        }
        int a=fold+11,w=r-a-12,sy=t+34;
        if(current==null){
            text("Sem registros",a,sy,w,RED);
            int row=sy+22;
            for(var s:textRenderer.wrapLines(Text.literal(page==1?"Seus companheiros aparecerão aqui após o vínculo.":"Tente outro nome ou limpe os filtros."),w)){d.drawText(textRenderer,s,a,row,INK,false);row+=11;}
        }else{
            var e=current;
            String gen=e.n.getBoolean("observed")?"Em campo":page==1&&e.n.getInt("gen")>0?"G"+e.n.getInt("gen"):"";
            int gw=gen.isEmpty()?0:textRenderer.getWidth(gen)+9;
            text(hidden(e)?"Espécie desconhecida":e.label,a,sy,w-23-gw,TEAL);
            if(gw>0)text(gen,a+w-23-gw+4,sy,gw,RED);
            if(page!=2&&!hidden(e)&&!e.n.getBoolean("observed"))button(a+w-20,sy-4,20,"★",log.getBoolean("f."+e.key),()->save("*"));
            d.fill(a,sy+12,a+w,sy+13,BRASS);
            sy+=16;
            if(hidden(e)){
                mystery(a,sy,w,b-sy-11);
                super.render(g,x,y,delta);
        if(!tip.isEmpty())g.drawTooltip(textRenderer,Text.literal(tip),x,y);
                return;
            }
            if(page!=2){
                String[] labels=page==1?new String[]{"Geral","DNA","Árvore","Guia","Notas","Vida"}:new String[]{"Geral","DNA",e.line==null?"Origem":"Par","Guia","Notas"};
                for(int i=0;i<labels.length;i++){int j=i;button(a+i*(w/labels.length),sy,w/labels.length-1,labels[i],i==tab,()->select(e,j));}
                sy+=18;
                if((tab==0||tab==1&&page==0)&&!hidden(e)){
                    int h=Math.min(115,(b-sy-28)/2);portrait(a,sy,w,h);sy+=h+4;
                }
            }else{
                if(e.volume<19)FamilyPlate.stamp(d,Identifier.of("wildbonds","textures/item/"+IDS[e.volume]+".png"),a,sy,32,32);
                else d.drawItem(ITEMS[e.volume].getDefaultStack(),a+7,sy+7);
                String section=locked(e)?(e.volume==0?"PRIMEIRO PASSO":"A FABRICAR"):(e.volume<=8?"VOLUME  ":"OFICINA  ")+String.format("%02d",e.volume);
                text(section,a+40,sy+6,w-43,RED);
                FamilyPlate.stamp(d,FamilyPlate.DIVIDER,a+40,sy+17,Math.min(w-44,108),9);
                sy+=36;
                if(locked(e)){
                    blueprint(e,a,sy,w);
                    super.render(g,x,y,delta);
        if(!tip.isEmpty())g.drawTooltip(textRenderer,Text.literal(tip),x,y);
                    return;
                }
                if(e.volume==8&&b-sy>112){diagram(a+w/4,sy+6,7,false);diagram(a+3*w/4,sy+6,5,true);sy+=50;}
            }
            int bottom=b-31;
        if(page==1&&tab==5){
            var life=e.n.getCompound("life");
            var scores=life.getIntArray("ability");var xp=life.getIntArray("practice");
            if(scores.length==5&&xp.length==5&&bottom-sy>98){
                text("Genes • 0–100",a,sy,w/2,TEAL);text("Treino • 0–1.000",a+w/2,sy,w/2,RED);sy+=12;
                for(int j=0;j<5;j++){
                    text(Physique.LABEL[j],a,sy,64,INK);
                    int wide=Math.max(16,(w-118)/2),leftEdge=a+65;
                    d.fill(leftEdge,sy+2,leftEdge+wide,sy+7,0xffd7b889);
                    d.fill(leftEdge,sy+2,leftEdge+scores[j]*wide/100,sy+7,TEAL);
                    text(""+scores[j],leftEdge+wide+2,sy,21,TEAL);
                    leftEdge+=wide+24;
                    d.fill(leftEdge,sy+2,leftEdge+wide,sy+7,0xffd7b889);
                    d.fill(leftEdge,sy+2,leftEdge+xp[j]*wide/1000,sy+7,RED);
                    text(""+xp[j],leftEdge+wide+2,sy,28,INK);sy+=11;
                }
                sy+=3;
            }
        }
            if(tab==4&&page!=2){bottom-=21;button(r-53,b-49,40,"Salvar",false,()->save("="+note.getText()));}
            offset=Math.max(1,(bottom-sy)/11);
            scroll=Math.clamp(scroll,0,Math.max(0,lines.size()-offset));
            for(int i=0;i<offset&&i+scroll<lines.size();i++)text(lines.get(i+scroll),a,sy+11*i,w-6,i+scroll==0?RED:INK);
            if(page==1&&tab==1&&compare==null&&current.n.contains("dna")&&w>=210&&scroll==0&&lines.size()==9){
                int[] values=current.n.getIntArray("genes");
                for(int i=0;i<values.length&&i+3<offset;i++){
                    int py=sy+11*(3+i);
                    for(int k=0;k<2;k++){
                        int px=a+w-29+k*10;
                        d.fill(px,py,px+7,py+7,BRASS);
                        d.fill(px+1,py+1,px+6,py+6,k<values[i]?TEAL:CREAM);
                    }
                }
            }
            if(lines.size()>offset){
                int h=bottom-sy;d.fill(r-14,sy,r-12,bottom,0xffd8b981);
                int top=sy+(h-9)*scroll/(lines.size()-offset);d.fill(r-14,top,r-12,top+9,TEAL);
            }
            int bw=w-42,by=b-25;
            if(page==2)button(a,by,bw,workshop?"Receita do Atlas":e.volume==19||e.volume==4?
                    (learned(log,4)?"Abrir guia de cruzas":"Ver Compêndio"):e.volume==3?"Comparar animais":"Consultar Atlas",true,()->book(e.volume));
            else if(page==0)button(a,by,bw,tab==2&&e.line!=null?(learned(log,4)?"Consultar cruzas":"Ver Compêndio"):"Ver meus animais",true,()->{
                if(tab==2&&e.line!=null)crossGuide();else go(1,e.label,0);
            });
            else if(tab==1)button(a,by,bw,compare==null?"Fixar para comparar":compare==e?"Desafixar":"Trocar par",true,()->{compare=compare==e?null:e;scroll=0;describe();});
            else if(tab==5&&e.n.getBoolean("epicTree")){
            int[] ranks=e.n.getCompound("life").getIntArray("talents");
            for(int i=0;i<3;i++){
                int branch=i,rank=ranks.length==3?ranks[i]:0,leftEdge=a+i*(bw/3);
                String title=Physique.BRANCH[i]+" "+rank;
                button(leftEdge,by,bw/3-1,title,rank>0,()->{
                    if(rank<3&&e.n.getInt("available")>0){
                        client.setScreen(new net.minecraft.client.gui.screen.ConfirmScreen(ok->{
                            if(ok){ClientPlayNetworking.send(new Query(0,"talent",branch+e.key));client.setScreen(null);}
                            else client.setScreen(this);
                        },Text.literal("Aprender "+Physique.BRANCH[branch]+" "+(rank+1)+"?"),Text.literal("O ponto ficará com "+e.label+" permanentemente.")));
                    }
                });
                if(over(leftEdge,by,bw/3,15))tip=title+"/3 • "+e.n.getInt("available")+" ponto(s) livres";
            }
        }
        else if(tab==3&&!e.n.getBoolean("observed"))button(a,by,bw,"Resgatar",true,()->{ClientPlayNetworking.send(new Query(0,"rescue",e.key));close();});
        else button(a,by,bw,"Localizar",true,()->{TrailHud.track(e.n);close();});
            button(r-51,by,18,"↑",false,()->scroll=Math.max(0,scroll-offset));
            button(r-31,by,18,"↓",false,()->scroll+=offset);
        }
        super.render(g,x,y,delta);
        if(!tip.isEmpty())g.drawTooltip(textRenderer,Text.literal(tip),x,y);
    }
    @Override public boolean mouseClicked(double x,double y,int key){
        if(key==1&&family==null&&page!=2&&x>=l+10&&x<fold-10&&y>=t+69){
            int row=(int)(y-t-69)/19;
            if(row<visible&&first+row<results.size()){
                var e=results.get(first+row);
                if(!hidden(e))ClientPlayNetworking.send(new Query(0,e.key,"*"));
                return true;
            }
        }
        for(var h:buttons)if(x>=h.x&&x<h.x+h.w&&y>=h.y&&y<h.y+h.h){flip();setFocused(null);h.run.run();return true;}
        drag=model!=null&&!hidden(current)&&x>fold&&y<t+180;
        return super.mouseClicked(x,y,key);
    }
    @Override public boolean mouseDragged(double x,double y,int key,double dx,double dy){
        if(drag){angle=Math.clamp(angle+(float)dx*2,-160f,160f);return true;}return super.mouseDragged(x,y,key,dx,dy);
    }
    @Override public boolean mouseScrolled(double x,double y,double horizontal,double vertical){
        if(family!=null)return true;
        int step=vertical>0?-1:1;
        if(x<fold)first=Math.clamp(first+step*2,0,Math.max(0,results.size()-visible));
        else if(model!=null&&y<t+128&&!hidden(current))zoom=Math.clamp(zoom-step*.12f,.45f,2f);
        else scroll+=step*2;
        return true;
    }
}
