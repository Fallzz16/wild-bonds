package dev.wildbonds.client;

import dev.wildbonds.persistence.Talents;

import dev.wildbonds.network.Handbook;
import dev.wildbonds.persistence.Lineages;
import dev.wildbonds.persistence.MarineEpic;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.PageTurnWidget;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Formatting;
import org.lwjgl.glfw.GLFW;
import java.util.*;
import static net.minecraft.item.Items.*;

final class BreederBook extends Screen {
    private static final Identifier PAPER=Identifier.of("wildbonds","textures/gui/handbook.png");
    private static final Identifier ART=Identifier.of("wildbonds","textures/gui/handbook_art.png");
    private static final int INK=0xff3b261e, RED=0xff872f23, GREEN=0xff305327,
        SEA=0xff15536a, GOLD=0xffa87739, BROWN=0xff75472d;
    private static final String[] INDEX={"Doma e cordas","O que dar de comer","Formar um par","Cruzas originais",
        "Ovo e cesta","Ninho em terra","Ninho na água","Como incubar","Colo e cuidados","Treino e montaria","Casos especiais","Formas épicas","Cruzas 14 a 28","Cruzas 29 a 78","Cruzas 79 a 128","129 a 135 e épicos","Novas dietas e cruzas"};
    private static final String[] DIETS=("cow mooshroom sheep pig horse goat camel turtle sniffer dolphin polar_bear panda strider spider iron_golem hoglin ravager wolf cat fox rabbit chicken bee armadillo parrot llama ocelot bat frog cave_spider axolotl donkey squid glow_squid allay").split(" ");
    private static final int LAST_CHAPTER=74;
    private static int indexY(int i){ return 31+i*8; }
    private static int indexChapter(int i){
        return i==16?27:i==15?25:i==14?20:i==13?15:i+1;
    }
    private int chapter,left,top,px,mx,my;
    private DrawContext d;
    private PageTurnWidget prev,next;
    private ItemStack tip;
    private String hint;
    private final Map<Item,ItemStack> icons=new HashMap<>();
    private final Item basket=Registries.ITEM.get(Identifier.of("wildbonds","egg_basket"));

    private boolean searching,talents;
    private int firstMatch,selected;
    private final List<Lineages.Cross> matches=new ArrayList<>();
    private net.minecraft.client.gui.widget.TextFieldWidget query;
    private ButtonWidget toggleSearch;

    private static String normalize(String text) {
        return java.text.Normalizer.normalize(text.toLowerCase(Locale.ROOT),java.text.Normalizer.Form.NFD)
            .replaceAll("\\p{M}+","").replace('-',' ');
    }

    private String resultName(Lineages.Cross cross) {
        var v=Lineages.variant(cross.id());
        return v==null ? Text.translatable("entity.wildbonds."+cross.id()).getString() : v.name(true);
    }

    private void find(String value) {
        matches.clear();
        var terms=normalize(value).split("[ +,]+");
        for (var pair : java.util.stream.Stream.concat(Lineages.ALL.stream(),
                MarineEpic.ALL.stream().map(epic -> epic.lineage)).toList()) {
            var variant=Lineages.variant(pair.id());
            String words=resultName(pair)+" "+animal(pair.a())+" "+animal(pair.b())+
                (pair.wet()?" piscina água":" cercado terra")+" "+Lineages.ingredient(pair.a()).getName().getString()+
                " "+Lineages.ingredient(pair.b()).getName().getString();
            if(variant!=null) words+=" épica "+variant.name(false)+" "+variant.gift().getName().getString();
            var epic = MarineEpic.byId(pair.id());
            if (epic != null) words += " épica " + epic.offering.getName().getString();
            var skill=Talents.get(pair.id());
            if(skill!=null) words+=" "+skill.name()+" "+skill.effect()+" "+skill.mastery()+" "+
                Talents.trait(pair.a(),5)+" "+Talents.trait(pair.b(),5);
            String search=normalize(words);
            if(Arrays.stream(terms).allMatch(term->term.equals("vaca")
                    ? pair.a().equals("cow") || pair.b().equals("cow") : search.contains(term))) matches.add(pair);
        }
        firstMatch=selected=0;
    }

    private void search(boolean enabled) {
        searching=enabled;
        query.setVisible(enabled);
        toggleSearch.setMessage(Text.literal(enabled?"Voltar ao guia":"Buscar cruzas"));
        if(enabled) {
            find(query.getText());
            setInitialFocus(query);
        } else setFocused(null);
        go(chapter,false);
    }

    private void scrollResults(int amount) {
        firstMatch=Math.clamp(firstMatch+amount,0,Math.max(0,matches.size()-8));
        selected=Math.clamp(selected,firstMatch,Math.min(firstMatch+7,Math.max(0,matches.size()-1)));
    }

    private void results() {
        px=16;
        heading("Buscar cruzas");
        if(matches.isEmpty()) {
            text(59,"Nenhum par encontrado. Tente o nome de um dos pais ou do filhote.");
            px=164;
            heading("Como procurar");
            text(34,"Use uma ou mais pistas. Experimente cabra, urso cabra, piscina, épica ou gelo azul.");
            return;
        }
        for(int j=0;j<8 && firstMatch+j<matches.size();j++) {
            int i=firstMatch+j;
            var pair=matches.get(i);
            int y=55+13*j;
            if(i==selected || over(0,y-2,132,13)) fill(0,y-2,132,12,i==selected?0xdeb976:0xedd49e);
            print(textRenderer.trimToWidth(resultName(pair),127),2,y,pair.wet()?SEA:RED);
        }
        print((selected+1)+"/"+matches.size(),0,165,BROWN);
        print(talents?"Ver ninho →":"Ver talentos →",48,165,over(46,160,86,15)?GOLD:GREEN);
        px=164;
        var pair=matches.get(selected);
        var epic = MarineEpic.byId(pair.id());
        if (talents && epic != null) {
            heading("Poder épico");
            int y = text(33, Text.translatable("wildbonds.power." + pair.id()).getString());
            text(y + 6, switch(epic) {
                case ARACNOLULA -> "X na água. Agarra até 10 inimigos e lança uma onda na direção da mira.";
                case RASGAMAR -> "X na água. Avance por 15 s. O vórtice puxa as presas. Cada abate cura 3 corações. S freia.";
                case NAUTILARCA -> "X entra e sai. Se morrer, recolha a concha e use o botão direito para voltar aos seus baús.";
                default -> "Use X ao pilotar dentro da água. O poder melhora com a afinidade.";
            });
            return;
        }
        if(talents){
            var skill=Talents.get(pair.id());
            heading(skill.name());
            int y=text(32,skill.effect()+".");
            for(String parent:List.of(pair.a(),pair.b()))
                y=text(y,animal(parent)+" • "+Talents.trait(parent,5));
            y=text(y,"Nv. 5 • "+skill.mastery());
            text(y,Talents.stats(5,false)+(Lineages.variant(pair.id())!=null?" (épica −3 s)":""));
            center("Valores no nível 5",164,BROWN);
            return;
        }
        heading("O par e o ninho");
        int row=32;
        for(String id:List.of(pair.a(),pair.b())) {
            var food=Lineages.ingredient(id);
            item(food,0,row);
            print(animal(id),20,row,GREEN);
            print(textRenderer.trimToWidth(food.getName().getString(),111),20,row+9,INK);
            row+=23;
        }
        note(80,pair.wet()?"Piscina 5×5×5":"Cercado 7×7",pair.wet()?SEA:RED);
        print("Gestação • "+AtlasScreen.lay(pair)+" dias",1,95,INK);
        print("Incubação • "+AtlasScreen.hatch(pair)+" dias",1,106,INK);
        print("Crescer • "+pair.growth()+" dias",1,117,INK);
        var v=Lineages.variant(pair.id());
        if(v!=null) {
            item(v.gift(),0,133);
            print(v.name(false),19,130,RED);
            print(v.cost()+"× • "+animal(v.parent()),19,141,INK);
            if(over(0,128,132,25) && tip==null) hint="Antes da cruza, dê "+v.cost()+" × "+v.gift().getName().getString();
        } else if (epic != null) {
            item(epic.offering, 0, 133);
            print(MarineEpic.cost(epic.offering) + "× • Golfinho", 19, 132, INK);
            print("Oferta antes da cruza", 19, 143, RED);
        } else if(pair.wet() && (pair.expanded() || pair.id().equals("geiser"))) text(130,"Mãe terrestre fica na borda seca, até 6 blocos.");
        else text(130,"Um de cada item em até 30 s. Pais a até 8 blocos.");
        center("Ver desenho do ninho →",164,over(0,160,132,15)?GOLD:GREEN);
    }

    static void register(){
        ClientPlayNetworking.registerGlobalReceiver(Handbook.ID,(msg,ctx)->{
            var client=ctx.client();
            if(client.player!=null && client.currentScreen==null) client.setScreen(new BreederBook());
        });
    }
    BreederBook(){super(Handbook.BOOK.getName());}
    @Override protected void init(){
        left=(width-312)/2;
        top=(height-230)/2;
        prev=addDrawableChild(new PageTurnWidget(left+17,top+166,false,b->go(chapter-1,false),true));
        next=addDrawableChild(new PageTurnWidget(left+272,top+166,true,b->go(chapter+1,false),true));
        String saved=query==null?"":query.getText();
        query=addDrawableChild(new net.minecraft.client.gui.widget.TextFieldWidget(textRenderer,left+16,top+31,131,18,Text.literal("Buscar cruzas")));
        query.setPlaceholder(Text.literal("Pais, filho ou ninho"));
        query.setText(saved);
        query.setChangedListener(this::find);
        toggleSearch=addDrawableChild(ButtonWidget.builder(Text.literal("Buscar cruzas"),b->search(!searching))
            .dimensions(width/2-116,top+209,114,20).build());
        addDrawableChild(ButtonWidget.builder(Text.translatable("gui.done"),b->close()).dimensions(width/2+2,top+209,114,20).build());
        search(searching);
    }
    private void go(int to,boolean sound){
        if(to<0||to>LAST_CHAPTER) return;
        if(to!=chapter&&sound) client.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.ITEM_BOOK_PAGE_TURN,1));
        chapter=to;
        prev.visible=!searching && chapter>0;
        next.visible=!searching && chapter<LAST_CHAPTER;
    }
    private int link(int x,int y){
        if(x>=145&&x<167&&y>=181&&y<207) return 0;
        if(chapter==0&&x>=164&&x<296){
            for(int i=0;i<INDEX.length;i++) if(y>=indexY(i)-1&&y<indexY(i+1)-1) return indexChapter(i);
        }
        return -1;
    }
    @Override public boolean mouseClicked(double x,double y,int button){
        if(searching) {
            if(button==0 && !matches.isEmpty() && x>=left+62 && x<left+148 && y>=top+160 && y<top+175){
                talents=!talents;
                return true;
            }
            int row=(int)y-top-53;
            if(button==0 && x>=left+16 && x<left+148 && row>=0 && row<104 && firstMatch+row/13<matches.size()){
                selected=firstMatch+row/13;
                return true;
            }
            if(button==0 && !talents && !matches.isEmpty() && x>=left+164 && x<left+296 && y>=top+160 && y<top+175){
                int nest=matches.get(selected).wet()?7:6;
                search(false);
                go(nest,true);
                return true;
            }
            return super.mouseClicked(x,y,button);
        }
        int to=link((int)x-left,(int)y-top);
        if(button==0&&to>=0){go(to,true);return true;}
        return super.mouseClicked(x,y,button);
    }
    @Override public boolean mouseScrolled(double x,double y,double dx,double dy){
        if(dy==0) return false;
        if(searching){scrollResults(-(int)Math.signum(dy));return true;}
        go(chapter-(int)Math.signum(dy),true);return true;
    }
    @Override public boolean keyPressed(int code,int scan,int modifiers){
        if(searching) {
            if(code==GLFW.GLFW_KEY_ESCAPE){search(false);return true;}
            if(code==GLFW.GLFW_KEY_DOWN || code==GLFW.GLFW_KEY_UP) {
                selected=Math.clamp(selected+(code==GLFW.GLFW_KEY_DOWN?1:-1),0,Math.max(0,matches.size()-1));
                firstMatch=Math.clamp(firstMatch,Math.max(0,selected-7),selected);
                return true;
            }
            return super.keyPressed(code,scan,modifiers);
        }
        switch(code){
            case GLFW.GLFW_KEY_HOME -> go(0,true);
            case GLFW.GLFW_KEY_END -> go(LAST_CHAPTER,true);
            case GLFW.GLFW_KEY_RIGHT,GLFW.GLFW_KEY_PAGE_DOWN -> go(chapter+1,true);
            case GLFW.GLFW_KEY_LEFT,GLFW.GLFW_KEY_PAGE_UP -> go(chapter-1,true);
            default -> {return super.keyPressed(code,scan,modifiers);}
        }
        return true;
    }
    @Override public void renderBackground(DrawContext g,int x,int y,float delta){}
    @Override public void render(DrawContext g,int x,int y,float delta){
        d=g;mx=x-left;my=y-top;tip=null;hint=null;
        g.fill(0,0,width,height,0x820f0b0a);
        g.getMatrices().push();
        g.getMatrices().translate(left,top,0);
        g.drawTexture(PAPER,0,0,0,0,312,206,312,206);
        if(searching) results();
        else for(int side=0;side<2;side++){
            px=16+148*side;
            int page=chapter*2+side+1;
            drawPage(page);
            center(""+page,169,BROWN);
        }
        if(!searching && link(mx,my)==0){g.fill(149,182,163,199,0x42ffda7e);hint="Voltar ao índice";}
        g.getMatrices().pop();
        super.render(g,x,y,delta);
        if(tip!=null) g.drawItemTooltip(textRenderer,tip,x,y);
        else if(hint!=null) g.drawTooltip(textRenderer,Text.literal(hint),x,y);
    }
    private void fill(int x,int y,int w,int h,int color){
        d.fill(px+x,y,px+x+w,y+h,0xff000000|color);
    }
    private void print(String text,int x,int y,int color){
        d.drawText(textRenderer,text,px+x,y,color,false);
    }
    private void center(String text,int y,int color){print(text,(132-textRenderer.getWidth(text))/2,y,color);}
    private void heading(String title){
        var line=Text.literal(title).formatted(Formatting.BOLD);
        d.drawText(textRenderer,line,px+66-textRenderer.getWidth(line)/2,14,RED,false);
        fill(5,26,57,1,0xc99856);fill(70,26,57,1,0xc99856);
        fill(64,25,4,3,GOLD);fill(65,24,2,5,GOLD);
    }
    private int text(int y,String s){
        for(var row:textRenderer.wrapLines(Text.literal(s),132)){
            d.drawText(textRenderer,row,px,y,INK,false);
            y+=10;
        }
        return y+3;
    }
    private void note(int y,String s,int color){
        fill(0,y-1,2,10,color);print(s,6,y,color);
    }
    private boolean over(int x,int y,int w,int h){
        return mx>=px+x&&mx<px+x+w&&my>=y&&my<y+h;
    }
    private void item(Item item,int x,int y){
        ItemStack stack=icons.computeIfAbsent(item,ItemStack::new);
        d.drawItem(stack,px+x,y);
        if(over(x,y,16,16)) tip=stack;
    }
    private void art(int x,int y,int u,int v,int w,int h,int scale){
        d.getMatrices().push();d.getMatrices().translate(px+x,y,0);
        d.getMatrices().scale(scale,scale,1);
        d.drawTexture(ART,0,0,u,v,w,h,128,128);
        d.getMatrices().pop();
    }
    private void egg(int x,int y,int scale){art(x,y,53,80,9,9,scale);}
    private void cow(int x,int y,boolean left,int scale){art(x,y,left?22:0,80,20,13,scale);}
    private void heart(int x,int y,int scale){art(x,y,44,80,7,6,scale);}
    private void arrow(int x,int y){
        fill(x,y,13,2,BROWN);
        for(int i=0;i<5;i++) fill(x+9+i,y-4+i,2,10-i*2,BROWN);
    }
    private void marinePage(boolean first) {
        heading(first ? "Épicos aquáticos" : "Ofertas no golfinho");
        int from = first ? 0 : 3;
        int to = first ? 3 : 5;
        int y = 33;
        for (var epic : MarineEpic.ALL.subList(from, to)) {
            String title = Text.translatable("entity.wildbonds." + epic.form.id).getString();
            String gift = epic.offering.getName().getString();
            print(title, 0, y, SEA);
            y = text(y + 12, "Golfinho + " + animal(epic.lineage.b()) + ". Oferta de " +
                MarineEpic.cost(epic.offering) + " × " + gift + ".") + 9;
        }
        if (!first) text(y, "Faça a oferta ao golfinho adulto domado. Depois alimente o par. Incube na piscina 5×5×5. A mãe terrestre espera na borda seca.");
    }

    private void drawPage(int page){
        if (page == 53 || page == 54) {
            marinePage(page == 53);
            return;
        }
        if(page==55 || page==56){diets(page==55?17:24);return;}
        if(page==117){diets(30);return;}
        if(page==118){
            heading("Da margem ao céu");
            int y=text(33,"Cruzas com axolote, lula ou lula-brilhante usam piscina. Deixe a mãe terrestre na borda seca.");
            y=text(y,"Aranha com lula comum gera Oitamar. A Aracnolula continua épica.");
            text(y,"Veja as 160 novas cruzas a partir da página 119.");
            return;
        }
        if(page>=119){crosses(435+(page-119)*5);return;}
        if(page>=57){crosses(135+(page-57)*5);return;}
        if(page>=31){
            crosses(28+(page-31)*5);
            return;
        }
        switch(page){
            case 1 -> {
                heading("Guia do Criador");
                art(2,34,0,0,128,76,1);
                center("Wild Bonds",118,GREEN);
                center("Da primeira doma",132,INK);
                center("ao primeiro filhote",142,INK);
                heart(62,156,1);
            }
            case 2 -> {
                heading("Índice");
                for(int i=0;i<INDEX.length;i++){
                    int y=indexY(i);
                    boolean hover=link(mx,my)==indexChapter(i);
                    if(hover)fill(0,y-2,132,9,0xe8c68b);
                    String number=""+(1+indexChapter(i)*2);
                    int color=hover?RED:INK;
                    print(INDEX[i],2,y,color);
                    int right=129-textRenderer.getWidth(number);
                    for(int x=6+textRenderer.getWidth(INDEX[i]);x<right-2;x+=4)fill(x,y+6,1,1,GOLD);
                    print(number,right,y,RED);
                }
            }
            case 3 -> {
                heading("Primeira doma");
                cow(5,35,false,2);
                for(int i=0;i<5;i++)heart(51+i*16,42,2);
                int y=text(67,"Aproxime-se do adulto selvagem. Agache e clique com a mão vazia para consultar a dieta.");
                text(y,"Ainda agachado, clique com a porção completa na mão principal.");
            }
            case 4 -> {
                heading("Primeiro vínculo");
                item(WHEAT,9,32);arrow(32,39);item(APPLE,55,32);
                int y=text(52,"Uma oferta completa cria o vínculo se houver vaga. O animal pode estar com a vida cheia.");
                text(y,"Animais com doma própria também aceitam os métodos naturais. Use o Atlas para conferir a ficha.");
            }
            case 5,6 -> diets(page==5?0:9);
            case 7 -> {
                heading("Forme um par");
                cow(3,36,false,2);heart(59,36,2);cow(88,36,true,2);
                center("Até 8 blocos",64,GREEN);
                int y=text(78,"Agache e clique de mão vazia. Escolha macho e fêmea adultos, domados, livres e descansados.");
                text(y,"Em pé, ofereça a cada um em até 30 s. Deixe o caminho livre.");
            }
            case 8 -> {
                heading("Quem nasce?");
                int y=text(33,"Mantenha as porções nos espaços até o encontro. Itens iguais podem ficar juntos.");
                y=text(y,"Cada dono oferece ao seu animal. Quem começa fica com o filhote.");
                text(y,"Só pais vanilla da mesma espécie têm o filhote sem ovo.");
            }
            case 9,10 -> crosses(page==9?0:7);
            case 27,28,29 -> crosses(13+5*(page-27));
            case 30 -> {
                heading("De quem é o ovo?");
                int y=text(32,"Todo híbrido nasce de ovo, mesmo com pais da mesma forma.");
                y=text(y+4,"Azul indica água (p. 15). Vermelho, terra (p. 13).");
                text(y+4,"Pouse o cursor no par para ver os itens.");
                center("Mais 107 pares →",153,RED);
            }
            case 11 -> {
                heading("A postura");
                art(5,36,64,80,20,11,2);arrow(58,46);egg(94,32,3);
                int y=text(65,"Após a gestação, a mãe põe o ovo em local seguro. Veja o ninho no Atlas.");
                text(y,"Agache e clique na mãe de mão vazia para ver o prazo.");
            }
            case 12 -> {
                heading("Cesta de incubação");
                for(int j=0;j<3;j++) for(int i=0;i<3;i++){
                    int x=7+i*18,y=33+j*18;
                    fill(x,y,18,18,0xac7f50);fill(x+1,y+1,16,16,0xe4bf86);
                    if(j==2?i==1:i!=1) item(j==0?STRING:LEATHER,x+1,y+1);
                }
                arrow(71,59);item(basket,99,52);
                center("2 linhas e 3 couros",91,BROWN);
                text(105,"Recolha o ovo com a cesta vazia. A incubação pausa no transporte. Use a cesta no piso central.");
            }
            case 13 -> landPlan();
            case 14 -> landSide();
            case 15 -> waterPlan();
            case 16 -> waterSide();
            case 17 -> {
                heading("A mãe e o ovo");
                art(6,37,64,80,20,11,2);egg(105,41,2);heart(66,34,1);
                for(int x=49;x<101;x+=5)fill(x,55,3,1,GOLD);
                center("Até 6 blocos",64,GREEN);
                int y=text(78,"Mãe livre, sem piloto. Na piscina, mãe na água. Lavagante na borda seca (p. 52).");
                text(y,"Fique por perto. Um dia leva 20 min com a área carregada. Dormir não adianta o relógio.");
            }
            case 18 -> {
                heading("Ovo em pausa");
                int y=text(33,"Clique no ovo de mão vazia para ver o tempo e o motivo da pausa.");
                note(y,"Confira o ninho",RED);
                y=text(y+14,"Feche o portão ou reponha a água e os pepinos. Traga a mãe.");
                note(y,"Na hora de nascer",GREEN);
                text(y+14,"Libere espaço e uma vaga do dono. Use a cesta se precisar mudar o ovo.");
            }
            case 19 -> {
                heading("No colo");
                art(9,33,87,80,16,17,2);
                print("4 min no colo",51,40,INK);print("+1 min de idade",51,53,GREEN);
                int y=text(74,"Pegue um bebê seu de mão vazia. A cada dia no colo ele ganha 5 min.");
                text(y,"Para soltar, agache e clique com o botão direito no chão. A idade não muda.");
            }
            case 20 -> {
                heading("Cuidar e crescer");
                int y=text(32,"Agache e clique no bebê para ver a idade. O comum cresce em 1 dia. Golfinho e Coralume ficam na água.");
                y=text(y,"Todos podem alimentar um bebê ferido.");
                y=text(y,"Ao lado do novo dono, mire no bebê livre e use");
                print("/vinculos transferir",2,y,GREEN);print("NomeDoJogador",2,y+10,GREEN);
            }
            case 21 -> {
                heading("Hora de montar");
                item(SADDLE,13,34);item(WHEAT,58,34);item(APPLE,103,34);
                int y=text(55,"Adultos com afinidade 1 já aceitam sela. Use a sela e monte com a mão vazia.");
                text(y,"Para treinar, agache e dê o alimento da doma. No cavalo use maçã. Custo e espera sobem até o nível 5. Consulte a ficha.");
            }
            case 25 -> {
                heading("Formas naturais");
                int y=text(33,"Sem oferta, nasce a forma natural. Para a épica, clique em pé no adulto indicado com a pilha inteira antes da cruza.");
                y=text(y,"Confira agachado, de mão vazia. Alimente o par.");
                text(y,"Só a próxima cruza compatível usa a oferta.");
            }
            case 26 -> {
                heading("Ofertas épicas");
                int y=32;
                for(var v:Lineages.VARIANTS){
                    item(v.gift(),0,y+2);
                    print(animal(v.parent()),19,y,BROWN);
                    if(v.gift()==PRISMARINE_SHARD){
                        print(v.cost()+" fragmentos",19,y+10,INK);
                        print("de prismarinho",19,y+20,INK);
                        y+=9;
                    }else print(v.gift()==BLUE_ICE?v.cost()+" × gelo azul":v.cost()+" penas",19,y+11,INK);
                    print(v.name(true),1,y+22,GREEN);
                    print("→ "+v.name(false),1,y+32,RED);
                    y+=42;
                }
            }
            case 23 -> {
                heading("Casos especiais");
                note(34,"Golem de ferro",BROWN);
                int y=text(48,"Escolha um golem criado por um jogador.");
                note(y,"Devastador",BROWN);
                y=text(y+14,"Espere a invasão acabar antes da doma.");
                note(y,"Hoglin",BROWN);
                text(y+14,"No Nether ele não vira zumbi. Faça a doma lá.");
            }
            case 24 -> {
                heading("A oferta certa");
                int y=text(33,"Na doma, golfinho e urso aceitam bacalhau ou salmão crus. O farejador aceita também vagem de planta-jarro.");
                text(y,"Para cruzar, use a dieta das págs. 5, 6, 55, 56 e 117, mas dê cogumelo vermelho à coguvaca. Passe o mouse nos pares das págs. 9 e 10 para ver as ofertas.");
            }
            case 22 -> {
                heading("No caminho");
                note(34,"Suas teclas",GREEN);
                String action=Text.keybind("key.wildbonds.skill").getString();
                binding("Ordens",CompanionWheel.bound().getString(),47);
                binding("Inventário",Text.keybind("key.wildbonds.cargo").getString(),57);
                binding("Habilidade",action,67);
                binding("Secundária",Text.keybind("key.wildbonds.secondary").getString()+" + "+action,77);
                binding("Poder",Text.keybind("key.wildbonds.special").getString(),87);
                binding("Pouso",Text.keybind("key.wildbonds.land").getString(),97);
                print("/vinculos ficha",3,111,RED);
                print("Mire ou monte para ver.",3,121,INK);
                print("/vinculos ajuda",3,136,RED);
                item(BOOK,23,151);print("+",44,155,BROWN);item(WHEAT,54,151);arrow(76,158);item(Handbook.BOOK,98,151);
            }
        }
    }
    private void binding(String label,String key,int y){
        print(label,2,y,INK);
        int available=126-textRenderer.getWidth(label);
        String visible=textRenderer.trimToWidth(key,available);
        print(visible,130-textRenderer.getWidth(visible),y,GREEN);
        if(over(0,y,132,10)) hint=label+" • "+key;
    }
    private String animal(String id){
        return switch(id){
            case "cave_spider" -> "Aranha-caverna";
            case "iron_golem" -> "Golem de ferro";
            case "mooshroom" -> "Coguvaca";
            case "ravager" -> "Devastador";
            case "sniffer" -> "Farejador";
            case "strider" -> "Lavagante";
            default -> Registries.ENTITY_TYPE.get(Identifier.ofVanilla(id)).getName().getString();
        };
    }
    private void diets(int first){
        heading(first==0?"Dieta da doma":first==9?"Dieta da doma II":first==17?"Novas dietas":first==30?"Novas dietas III":"Novas dietas II");
        for(int i=first;i<Math.min(first+9,first<17?17:first==17?24:first==24?30:DIETS.length);i++){
            String id=DIETS[i];
            var diet=Lineages.DIETS.get(id);
            int y=31+15*(i-first);
            item(diet.food(),1,y);
            print(animal(id),21,y+4,INK);
            String count="× "+diet.count();
            print(count,129-textRenderer.getWidth(count),y+4,GREEN);
            if(over(0,y,132,15)) tip=icons.get(diet.food());
        }
        if(first>0)center("Passe o mouse para ler.",155,BROWN);
    }
    private void crosses(int first){
        heading(first>=13?"Cruzas "+(first+1)+" a "+Math.min(first+5,first<135?135:Lineages.ALL.size()):first==0?"Cruzas originais":"Cruzas • parte II");
        int end=first<13?Math.min(13,first+7):Math.min(first+5,first<135?135:Lineages.ALL.size());
        for(int i=first;i<end;i++){
            var line=Lineages.ALL.get(i);
            int y=31+(first<13?19:22)*(i-first);
            int color=line.wet()?SEA:RED;
            var variant=Lineages.variant(line.id());
            String title=variant==null?Text.translatable("entity.wildbonds."+line.id()).getString():variant.name(true);
            String days=AtlasScreen.lay(line)+" / "+AtlasScreen.hatch(line)+" / "+line.growth();
            if(textRenderer.getWidth(title)+textRenderer.getWidth(days)>129) title=title.replace("Golfinho-de-casco","Golfinho c/ casco");
            print(textRenderer.trimToWidth(title,129-textRenderer.getWidth(days)),0,y,color);
            print(days,132-textRenderer.getWidth(days),y,color);
            String parents=animal(line.a())+" + "+animal(line.b());
            if(textRenderer.getWidth(parents)>132) parents=parents.replace("Golem de ferro","Golem");
            if(textRenderer.getWidth(parents)>132) parents=parents.replace("Urso polar","Urso").replace("Devastador","Devast.");
            if(textRenderer.getWidth(parents)>132) parents=parents.replace("Aranha-caverna","Aranha cav.");
              print(parents,0,y+9,INK);
            if(over(0,y,132,18)){
                hint=Lineages.ingredient(line.a()).getName().getString()+" + "+Lineages.ingredient(line.b()).getName().getString();
                if(variant!=null) hint+=" • "+variant.name(false)+" na pág. 26";
            }
        }
        if(first==133){
            note(78,"Ovo de Gêiser",SEA);
            text(92,"Ovo na piscina. Se a mãe for Lavagante, deixe-a na borda seca, a até 6 blocos do ovo.");
        }
        if(first>0){
            print("Dias de gestação,",0,146,BROWN);print("incubação e crescimento.",0,156,BROWN);
        }
    }

    // Uma célula corresponde a um bloco. As plantas e os cortes usam a mesma paleta.
    private void tile(int x,int y,int size,int color,int edge){
        fill(x,y,size,size,edge);
        fill(x+1,y+1,size-1,size-1,color);
        fill(x+2,y+2,3,1,0xffdb91);
    }
    private void water(int x,int y,int n){
        fill(x,y,n,n,0x306c91);fill(x+1,y+1,n-1,n-1,0x59abd0);
        fill(x+2,y+3,3,1,0x99dfdf);fill(x+5,y+2,2,1,0x91d7dd);
    }
    private void pickle(int x,int y){
        fill(x+1,y+2,6,7,0x2b5028);fill(x+2,y+2,4,6,0x719135);
        fill(x+2,y+3,2,4,0xa0c04b);fill(x+2,y,4,3,0xfbee72);
        fill(x+3,y,2,2,0xfffddb);
    }
    private void post(int x,int y){
        fill(x,y,8,8,0x55321d);fill(x+1,y+1,6,6,0xcd8e40);fill(x+2,y+2,4,4,0x895127);
        fill(x+3,y+3,2,2,0xf7c06a);
    }
    private void hay(int x,int y,int n){
        fill(x,y,n,n,0x914d1c);fill(x+1,y+1,n-2,n-2,0xffce40);
        fill(x+2,y+2,1,n-4,0xe1511f);fill(x+n-3,y+2,1,n-4,0xe1511f);
    }
    private void landPlan(){
        heading("Cercado • de cima");
        for(int j=0;j<7;j++)for(int i=0;i<7;i++){
            int x=1+i*11,y=34+j*11;
            boolean edge=i==0||j==0||i==6||j==6;
            if(edge){
                if(j==0||j==6)fill(x,y+4,11,4,0x8b5026);
                if(i==0||i==6)fill(x+4,y,4,11,0x8b5026);
                post(x+2,y+2);
            }else if(i==3&&j==3) hay(x,y,11);
            else {
                tile(x,y,11,(i+j)%2==0?0x8cb750:0x9bbc5a,0x5c8233);
                fill(x+5,y+7,3,1,0x6e953f);
            }
            if(over(x,y,11,11)) hint=edge?"Cerca, muro ou portão fechado":i==3&&j==3?"Feno ou musgo sob o ovo":"Piso com 2 blocos de ar acima";
        }
        print("7 × 7",88,36,RED);print("por fora",85,47,INK);
        print("5 × 5",88,64,GREEN);print("livres",85,75,INK);
        item(HAY_BLOCK,83,90);item(MOSS_BLOCK,106,90);
        text(117,"Feche até os cantos. No piso central, use feno ou musgo.");
    }
    private void landSide(){
        heading("Cercado • de lado");
        for(int i=0;i<7;i++){
            int x=10+i*16;
            if(i==3)hay(x,67,16);
            else{tile(x,67,16,0x9e6839,0x654122);fill(x+1,67,15,4,0x7b9c38);fill(x+5,73,3,2,0x80532b);}
        }
        for(int x:new int[]{12,108}){
            fill(x,44,12,4,0x8a5026);fill(x,56,12,4,0x8a5026);
            fill(x+3,38,6,29,0x63371c);fill(x+4,39,3,27,0xbd8242);
        }
        egg(57,49,2);fill(39,35,1,31,GREEN);fill(37,35,5,1,GREEN);fill(37,65,5,1,GREEN);
        print("2",30,47,GREEN);print("ar",44,39,GREEN);
        center("24 cercas ou muros",88,BROWN);
        text(103,"Faça um piso sólido e deixe 2 blocos de ar por cima. Feche o portão. Use a cesta sobre o bloco do meio.");
    }
    private void waterPlan(){
        heading("Piscina • de cima");
        for(int j=0;j<5;j++)for(int i=0;i<5;i++){
            int x=2+i*15,y=34+j*15;
            water(x,y,15);
            int distance=Math.abs(i-2)+Math.abs(j-2);
            if(distance==1)pickle(x+3,y+3);
            if(distance==0)egg(x+3,y+3,1);
            if(over(x,y,15,15))hint=distance==1?"Pepino-do-mar no fundo":distance==0?"Ovo no centro do fundo":"Água parada";
        }
        item(SEA_PICKLE,92,32);print("4 pepinos",81,52,GREEN);
        egg(96,71,1);print("1 ovo",87,86,BROWN);
        text(115,"No fundo, ponha um pepino-do-mar em cada lado do ovo. Deixe as diagonais livres.");
    }
    private void waterSide(){
        heading("Piscina • de lado");
        for(int j=0;j<6;j++)for(int i=0;i<7;i++){
            int x=9+i*13,y=32+j*13;
            if(j==5||i==0||i==6)tile(x,y,13,0x928477,0x574c45);
            else water(x,y,13);
        }
        egg(50,87,1);pickle(37,87);pickle(63,87);
        fill(104,32,1,65,SEA);fill(102,32,5,1,SEA);fill(102,96,5,1,SEA);print("5",110,61,SEA);
        center("Cruzas de golfinho",114,SEA);
        text(127,"Encha os 5 × 5 × 5 com água parada. Use a cesta no centro do fundo sólido.");
    }
}
