package dev.wildbonds.client;
import net.minecraft.text.Text;

final class Library {
    private static final String[] HINTS={
        "Procure galinhas nos campos e argila no fundo raso dos rios.",
        "Colha um dente-de-leão e quebre grama alta para conseguir sementes.",
        "Procure ossos ao amanhecer e couro em rebanhos de vacas.",
        "Derreta cobre bruto. Procure veios azuis de lápis-lazúli em cavernas.",
        "Colha trigo maduro e procure ovos perto das galinhas.",
        "Quebre cascalho nas margens de rios e procure couro nos pastos.",
        "Procure lulas nos rios. Transforme cana-de-açúcar em papel.",
        "Explore a costa. Colha algas altas e pesque um bacalhau cru.",
        "Asse uma bola de argila na fornalha e faça gravetos com tábuas."
    };
    static String hint(int i){return HINTS[i];}
    static net.minecraft.item.ItemStack[] ingredients(int i){
        var world=net.minecraft.client.MinecraftClient.getInstance().world;
        if(world==null)return new net.minecraft.item.ItemStack[0];
        var recipe=world.getRecipeManager().get(net.minecraft.util.Identifier.of("wildbonds",dev.wildbonds.persistence.Atlas.IDS[i]));
        if(recipe.isEmpty())return new net.minecraft.item.ItemStack[0];
        return recipe.get().value().getIngredients().stream().map(net.minecraft.recipe.Ingredient::getMatchingStacks)
                .filter(a->a.length>0).map(a->a[0]).toArray(net.minecraft.item.ItemStack[]::new);
    }
    static String read(int i){
        String s=switch(i){
            case 1->"""
                Primeira expedição
                Aponte para uma criatura e abra o Atlas. Consulte a ficha para descobrir a dieta e as condições de aproximação.
                Para a doma por alimento, agache e clique de mão vazia para consultar a dieta. Repita com a porção completa. Animais de doma natural seguem suas próprias regras.
                Ao criar o vínculo, procure o novo nome em Meus animais. Abra o radial e escolha Seguir. A opção Casa mostra a distância até o lar.
                Use /vinculos chamar para chamar os companheiros livres a até 32 blocos. Mire em um deles e use /vinculos ficar_em_casa para gravar o lar e pedir que espere ali.
                Quando pedir atenção, mire nele e use /vinculos carinho. O petisco preferido aparece na ficha. Ofereça com /vinculos alimentar.
                Para estudar uma linhagem, busque seus dois progenitores na aba Espécies. Marque a estrela para guardar a página.""";
            case 2->"""
                Reconhecer uma espécie
                O catálogo inclui cruzas comuns, épicos marinhos e cruzas exclusivas. Pesquise pelo nome do híbrido ou pelos nomes dos dois pais separados por espaço.
                Na ficha geral, arraste o retrato e use a roda para ampliar. Filhote muda a fase mostrada. Amostra escolhe outro padrão de cor.
                O botão Completo alterna a descoberta progressiva. Mire no animal e abra o Atlas para estudá-lo.
                Use o botão direito na lista para marcar favoritos. A estrela abaixo da lista mostra apenas os marcados.
                Combine o filtro com a busca. Experimente digitar épico e o nome de um progenitor.""";
            case 3->"""
                Por que irmãos nascem diferentes?
                Cada par de genes recebe uma cópia de cada progenitor. Em cada par há {taxa} de chance de uma cópia ser sorteada novamente.
                Um portador tem uma cópia recessiva. Dois portadores têm uma chance em quatro de passar ambas ao mesmo filhote, antes de mutações.
                Dois alelos de albinismo muito raros podem produzir os tons pérola e glacial. O albinismo tem prioridade sobre leucismo, melanismo, eritrismo e xantismo. Ardósia e sálvia também exigem duas cópias. A aparência pode esconder outros genes.
                A ficha mostra a base da matiz e o resultado do sorteio individual. Somente a base é herdada.
                Em Meus animais, abra DNA, fixe um adulto e clique no segundo. Confira os dois sexos e escolha a mesma forma.""";
            case 4->"""
                Do par ao nascimento
                Use dois adultos vinculados de sexos opostos. Mantenha o par a até oito blocos e uma vaga na família de quem iniciou.
                Em pé, ofereça uma porção a cada um em até 30 segundos. O primeiro espera. Repita nele para cancelar a espera.
                Deixe a passagem livre e mantenha as porções nos mesmos espaços até o par se aproximar. Se o encontro falhar, você conserva os alimentos.
                Todo híbrido nasce de um ovo, inclusive quando os pais são híbridos da mesma forma e variante. O filhote segue os prazos da espécie.
                Há 2% de chance de gêmeos por gestação híbrida. Deixe duas vagas e aguarde a segunda eclosão antes de retirar a mãe.
                Após a gestação, recolha o ovo com a cesta e instale no ninho indicado no Atlas. Mantenha a mãe livre a até seis blocos do ovo durante a incubação.
                Dois animais vanilla da mesma espécie têm o filhote ao fim do cortejo. Deixe espaço livre perto dos pais.
                O guia completo inclui ofertas, dietas e os prazos de cada cruza.""";
            case 5->"""
                Preparar a montaria
                Verifique a afinidade e a sela antes de partir. A ficha de espécie mostra o talento e os efeitos da afinidade V.
                No ar, observe a altura e escolha uma área livre para pousar. Na água, acompanhe o ar do piloto. Ao escalar, a marcha segue a superfície.
                Na teia, recolha com o salto e alongue com a tecla configurada. Solte os dois para manter o comprimento.
                No Ferrabrás, aguarde a entrada na cabine e confira a energia no visor antes de ativar a sobrecarga.
                """+keys();
            case 6->"Diário pessoal\nSelecione um companheiro e abra Notas. Escreva e pressione Salvar. A estrela guarda seus favoritos.\nA localização e a vida mostram a última consulta disponível. Atualizar solicita outra leitura. O registro de animais antigos se completa ao reencontrá-los.";
            case 7->"""
                Expedição às águas profundas
                O golfinho recebe a oferta especial antes do alimento do par. A ficha Guia de cada espécie mostra o custo.
                Mosassauro • devastador e coração do mar.
                Cacharonte • urso-polar e fragmentos de eco.
                Aracnolula • aranha e bolsas de tinta.
                Rasgamar • hoglin e cristais de prismarinho.
                Nautilarca • tartaruga e conchas de náutilo. A concha permite entrar no abrigo e recuperar as construções após a morte.
                Dois épicos da mesma espécie geram um ovo sem repetir a oferta especial.""";
            case 8->"""
                Preparar o ninho
                Reserve um cercado de 7 × 7. Deixe a região central livre para o ovo. Use feno ou musgo e mantenha um acesso para a mãe.
                Na água, prepare uma piscina 5 × 5 × 5 com pepinos-do-mar e espaço para respirar. Em cruzas com mãe terrestre, deixe uma margem seca acessível.
                Se a incubação parar, consulte o ovo. Verifique proximidade da mãe, segurança do local e vaga na família.
                Para crescer, o filhote precisa de altura e espaço livres. Levá-lo no colo acelera o crescimento.""";
            case 9->"Inspeção de campo\nUse sobre uma criatura para abrir sua entrada. Nos próprios animais, a lupa mostra a ficha individual.";
            case 10->"Inspeção genética\nUse sobre um animal vinculado para ler pigmento, íris, porte, matiz e traços recessivos.";
            case 11->"Orientação\nSelecione seu companheiro e pressione Localizar. A barra mostra distância e direção até o registro. Se estiver em outra dimensão, viaje até lá primeiro.";
            case 12->"Registro familiar\nConsulte os dois ramos, os nomes dos avós conhecidos e os filhos entre seus vínculos. Clique nos retratos vinculados para explorar a árvore.";
            case 13->"Memórias\nUse em um companheiro, anote seus planos de criação e pressione Salvar.";
            case 14->"Examinar um ovo\nUse o instrumento diretamente sobre um ovo colocado para ler a espécie, o tempo restante e o estado da incubação.";
            case 15->"Medidas\nConsulte o porte na aba DNA e o tempo restante de crescimento na ficha geral.";
            case 16->"Guardar materiais\nSegure o estojo e ponha o livro ou instrumento na outra mão. Agache e use o estojo para guardar. Deixe a outra mão vazia para retirar o último. Capacidade de 18 peças.";
            case 17->"Guardar uma página\nA estrela da ficha favorita a entrada. A estrela na lista alterna a visualização de favoritos.";
            case 18->"Prancheta de campo\nUse no animal para consultar o retrato, a saúde, os genes e o treino. Use em um ovo para conferir o ninho. Filtre seus vínculos por nome, espécie, geração (G2), sexo, pigmentação ou pela palavra filhote. Passe o cursor sobre o total de vínculos para conferir adultos, filhotes, épicos e pelagens raras.";
            default->"Mesa de pesquisa\nUse as abas do Atlas para comparar exemplares, ler volumes e consultar sua criação. Selecione um livro ou a prancheta para ver sua receita. Monte as peças em uma grade de fabricação.";
        };
        if(i==13)s+="\nAlternativa • pena, bolsa de tinta e barra de cobre.";
        if(i==17)s+="\nAlternativa • papel, linha e papoula.";
        if(i==4)s+="\nCesta de incubação • quatro bambus, um couro e duas linhas.";
        String recipe=java.util.Arrays.stream(ingredients(i)).map(stack->stack.getName().getString())
                .collect(java.util.stream.Collectors.joining(" + "));
        return s.replace("{taxa}",AtlasScreen.pace.rate())+(recipe.isEmpty()?"":"\nReceita sem forma • "+recipe);
    }
    static String keys(){
        return "Habilidade • "+Text.keybind("key.wildbonds.skill").getString()+"\nEspecial • "+Text.keybind("key.wildbonds.special").getString()+"\nCarga • "+Text.keybind("key.wildbonds.cargo").getString()+"\nOrdens • "+CompanionWheel.bound().getString();
    }
}
