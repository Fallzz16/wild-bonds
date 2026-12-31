---
project: Wild Bonds
release: 0.4.0-alpha.137
language: pt-BR
game: Minecraft Java 1.21.1
platform: Fabric
java: 21
scope: código, dados, conteúdo, arquitetura, manutenção, montagem e QA
---

# Wild Bonds | Manual de engenharia e referência para LLMs

Este é o ponto de entrada da cópia. As referências de código abaixo são relativas à pasta que contém este arquivo. Para economizar contexto, leia a seção do problema e busque o ID ou o símbolo no índice ao final. Uma consulta sobre uma espécie costuma precisar de apenas uma linha da tabela de formas, sua ficha e dois ou três arquivos.

[Página inicial](README.md) · [Contribuir](CONTRIBUTING.md) · [Licença](LICENSE) · [Recursos criativos](ASSETS_LICENSE.md)

## 01 · Mapa de consulta

| Pergunta | Ir direto a | Primeiro símbolo |
|---|---|---|
| Como compilar e instalar? | 02 | `fabric.mod.json` |
| Quem inicializa cada lado? | 03 | `WildBonds.onInitialize` |
| Como se identifica um animal? | 04 e 05 | `Mutation.of`, `AttachmentStorage.RECORD` |
| Como domesticar ou alterar uma ordem? | 06 | `Bonds.register`, `Approach.interact` |
| Qual cruza gera determinado filhote? | 07 e 15 | `Lineages.cross`, `Breeding.pairing` |
| Como herdar atributos e cor? | 08 | `Genome`, `Physique` |
| Recursos, pesca, prancheta e interface | 09 | `FarmWork`, `Atlas` |
| Como a montaria se move? | 10 e 11 | `MountStep`, `RideForm` |
| Como funciona uma habilidade? | 12 | `Powers.input` e `Powers.tick` |
| Como editar arte, animação e IK? | 13 | `MutationModels`, `HeritagePose` |
| Como testar ou expandir? | 14 | testes e invariantes |
| Onde estão as classes e injeções? | 16 em diante | caminho real, símbolos, alvos, protocolo e dados |

**Ordem de confiança.** Confira primeiro o Java e os recursos efetivamente empacotados. Este manual descreve a Alpha 137. Ao alterar o comportamento, atualize as seções e o índice afetados.

**Convenção de caminhos.** `M` significa `src/main/java/dev/wildbonds`, `P` significa `M/persistence`, `C` significa `src/client/java/dev/wildbonds/client`, `R` significa `src/main/resources`. Salvo indicação, classes de lógica ficam em P, de renderização em C e de geometria compartilhada em M/mount. Use UTF-8 para preservar acentos. Os nomes em português exibidos na interface podem diferir do identificador interno.

## 02 · Instalação, build e limites da cópia

- JDK 21, Minecraft Java 1.21.1, Yarn 1.21.1+build.3, Fabric Loader 0.16.14, Fabric API 0.115.6+1.21.1, Loom 1.10.5. Versões fixadas em `gradle.properties`, plugins em `settings.gradle` e `build.gradle`. O Wrapper e o lock acompanham a cópia.
- Para jogar, instale o JAR remapeado de Releases ou de `build/libs/` no diretório `mods` de uma instância Fabric compatível, junto da Fabric API. Use a mesma revisão no servidor e nos clientes. Remova versões antigas duplicadas. Faça backup antes de migrar um mundo. A cópia não inclui o jogo nem mundos do usuário.
- Abra PowerShell na raiz da pasta e rode os comandos necessários abaixo. A primeira compilação pode baixar dependências. `--offline` só serve com cache aquecido. O resultado de distribuição é `build/libs/wildbonds-0.4.0-alpha.137.jar`. Não publique o JAR de desenvolvimento, código de laboratório, saves ou caches.

```powershell
java -version
.\gradlew.bat --version
.\gradlew.bat remapJar
.\gradlew.bat test
.\gradlew.bat tasks --all
```

No Linux ou macOS use `./gradlew`. Veja `gradle/bench.gradle` antes de executar tarefas que abram o jogo. Use mundos descartáveis. O laboratório privado WB-A01 e as filmagens de validação ficam fora do repositório e não são necessários para a compilação. Consulte [LICENSE](LICENSE) antes de redistribuir.

## 03 · Arquitetura de execução

```text
fabric.mod.json
  main -> WildBonds -> AttachmentStorage + Bonds + CompanionOrders
       -> Profiles / Catalog -> catálogo validado -> Hello
       -> callbacks Fabric, mixins e pacotes -> mundo lógico
  client -> WildBondsClient -> teclas, HUD, catálogo visual, modelos
         -> comandos enviados ao servidor -> estado sincronizado -> render
  test -> testes de lógica e geometria
  gametest -> cenários com entidades e mundo
  bench -> instrumentação isolada de desenvolvimento
```

O jogo integrado também separa thread de servidor e renderização. M não deve importar classes de `net.minecraft.client`. O servidor decide posse, inventário, geração, colisão, dano e resultado. O cliente deriva apresentação e envia intenção. No caso de uma função que só falha no multiplayer, siga o fluxo desde a tecla, registro e direção do pacote até a validação do servidor, atualização de estado e leitura do cliente remoto. Evite guardar estado visual em variáveis estáticas compartilhadas entre instâncias do mundo.

`M/core/WildBonds` lê diagnósticos de `config/wildbonds-server.json`, registra a camada comum e o reload de perfis. `Bonds.register` encadeia vida, equipamentos, mutações, família, ovos, catálogo, selas, crescimento e habilidades. A ordem pode alterar quem intercepta um clique. O cliente instala camadas de render, controles, telas, efeitos, câmera, HUD e receptores. `R/wildbonds.mixins.json` e `src/client/resources/wildbonds.client.mixins.json` são o inventário das injeções. Confira sempre o descriptor exato do método Yarn antes de portar.

**Contrato de rede.** `Hello.compatible` confere versão de protocolo, esquema, contagem esperada de 82 perfis e o formato hexadecimal do digest. Não compara sozinho todo o conteúdo do catálogo. Os 82 perfis não contam híbridos. Um codec de anexo sincronizado também é parte do contrato binário. Ao mudar ordem, tipo ou semântica de campos, revisar os dois lados, compatibilidade e política de versão. O índice de rede no final relaciona cada pacote ao arquivo real.

## 04 · Identidade, catálogo e dados

| Identificador | O que representa | Onde procurar |
|---|---|---|
| EntityType | física e IA da entidade Minecraft que serve de base | `Mutation.base`, `GroundSeat.forType` |
| ID de forma | visual e regras do híbrido | `Mutation.id`, `Mutation.byId`, `IronSpider.ID` |
| Cross.a, Cross.b | IDs dos progenitores | `Lineages` |
| UUID da entidade | instância física rastreada | entidade e `WorldBondIndex` |
| vínculo e dono | relação individual persistente | `BondRecord`, `AttachmentStorage` |
| dimensão + posição | localização, entrega, sala ou retorno | índice, tarefas e `ShellRooms` |
| ID numérico de entidade | referência transitória do mundo carregado | pacotes e `MountStep.mount` |

Um híbrido usa uma entidade-base existente com marca de forma. `IronSpider` mantém Aracnogolem separado. `Lineages.byId` resolve também Solarca e épicos marinhos. Um ID de forma não determina sozinho porte, sexo, genética, idade, treino, equipamento ou posição. Consulte o animal concreto. Os JSON em `R/data/wildbonds/species/` alimentam o leitor de perfis. `R/wildbonds/catalog.tsv` é referência do catálogo base. Em caso de divergência, inspecione `ProfileReader`, `Profiles`, `ProfileSet`, `Catalog`, `Baseline` e `SpeciesProfile`. O comando `/wildbonds status` depende dos diagnósticos e permissão de nível 2. A exportação de diagnóstico pode produzir `reports/wildbonds`.

## 05 · Persistência e ciclo de vida

`BondStorage` abstrai acesso e `AttachmentStorage` implementa o vínculo na entidade. `WorldBondIndex` usa PersistentState do Overworld com a chave `wildbonds_index`. O índice mapeia vínculos, entidade e proprietário e mantém localização, dimensão e morte. Uma entidade descarregada não equivale a uma entidade morta. Respeite verificações de duplicidade, posse e contagem ao criar, transferir, recuperar ou invalidar um registro. Nunca reutilize um ID numérico de rede como chave de longo prazo.

- Anexos com codec persistente precisam sobreviver ao ciclo salvar → descarregar → carregar. `syncWith` determina envio. Uma dessas propriedades não implica a outra.
- `Bonds.TRUST` guarda progresso de aproximação. `Bonds.PROGRESS` acompanha o vínculo. `CompanionLife.memory` concentra dados individuais NBT, incluindo vetores físicos. Conserve o significado dos índices e os tipos de cada chave.
- `Family` mantém a simulação ativa, avança gestação, incubação e crescimento e trata limpeza no descarregamento, desconexão e parada. `Bonds` também rastreia conjuntos por mundo. A criação de caches precisa de saída correspondente.
- `MountStep` é transitório e sincronizado. Uma subida em curso não é uma nova posse. `FarmWork.CARGO` e `CLAIM` são persistentes. `LINK` e `STATE` representam etapas temporárias. Não reconstrua carga por estimativa ao reconectar.
- Compare o formato de leitura com o de gravação antes de renomear qualquer ID. Faça leitura de legado e teste mundo existente em cópia. Não limpe NBT desconhecido em uma migração parcial.

## 06 · Vínculo, cuidado e controle

`R/wildbonds/bonds.json` fornece padrões. `BondRules.load` considera `config/wildbonds-bonds.json`, com habilitação, limites, exceções por dono e campos como presentes, intervalo, janela de confiança, saúde e calma. O padrão empacotado traz limite 16 e quatro candidatos. O laboratório usa configuração própria. `Trust`, `Taming`, `Approach` e `Family` distinguem aproximação, domínio, vínculo nativo e permissão. `CompanionLife`, `AnimalCare`, `SocialLife`, `Talents`, `Training`, `Progress` e `MountBenefits` cobrem memória, cuidado e progressão.

No clique, confira mão, item, agachamento, alvo, idade, distância, linha de visão, dono, passageiro, estado atual e lado lógico. Uma resposta PASS permite continuar a cadeia. SUCCESS pode consumir a interação. Não faça débito no cliente e novamente no servidor. Para ordens, parta de `CompanionWheel` e siga `Whistle`, `CompanionOrders`, `SafeRecall` e `BondCommands`. Antes de editar IA investigue o que já está segurando o animal, como manejo, cortejo, trabalho, passageiro e retorno.

## 07 · Reprodução e filhotes

1. `Lineages.DIETS` e convidados definem alimentação e pares permitidos. A tabela de pares é simétrica. O bloco estático detecta IDs e pares repetidos. Entradas especiais têm regras próprias. Não acrescente peixes por inferência de habitat.
2. `Family` interpreta a interação. `Breeding.prepare/offer` trata disponibilidade, item e variante. `pairing` decide o resultado. Acompanhe `offers`, `partners`, `Meeting` e `Courtship` ao depurar fuga, distância ou cancelamento.
3. `Breeding.conceive` prepara dados do descendente. `Cross.laysEgg()` depende de ID não vazio. A mesma espécie vanilla usa o caminho de nascimento normal. Um par de híbridos compatíveis conserva sua forma e pode transmitir genes. Teste par invertido e par de forma igual.
4. `Breeding.tick` resolve local de postura com `Nursery.layingSpot`. Água, margem e bloco livre importam. Sem posição válida a postura deve aguardar. `Nursery.spawnEgg` e o processamento de ArmorStand em `Family` acompanham o ovo no mundo. `HybridEgg` é a classe de item. Confira também `FieldCatalog.BROOD`, `NestPlan` e `NestOverlay`.
5. `Nursery.pick`, `tick`, `newborn`, `grow`, `child` e `putDown` tratam coleta, nascimento, idade e colo. `FirstSteps`, `BirthView`, `GrowthView`, `CradleView` e `NurseryModels` fazem a apresentação. Preservar UUIDs de ascendência e dados do embrião ao passar entre item e mundo.

`config/wildbonds-criacao.properties` escolhe perfil e nomes. `BreedingPace` traz TRANQUILO, PADRAO, DESAFIO e CLASSICO. Percentuais de gestação/incubação são 60/60, 85/80, 125/125 e 100/100. Os tempos novos são amostrados na concepção. O índice de cruzas lista parâmetros brutos em dias, antes dos ajustes. `Lineages.VARIANTS` inclui as ofertas de Glaciarca, Altaneiro e Coralume. `MarineEpic` trata cinco resultados especiais com golfinho. `EXCLUSIVE` trata Nevastro, Vigília e Morte. Não infira a oferta apenas pelo par.

## 08 · Genética, variação e treino

`Genome` usa `genes77v1`, um codec persistente e outro de rede. Os 32 primeiros bytes representam dois alelos por locus. O byte de índice 32 é amostra individual. Não o copie como um alelo extra. Ordem dos 16 loci em Java — TONE, POINTS, TRIM, EYE, SIZE, BUILD, EAR, TAIL, PALE, DARK, WHITE, RED, YELLOW, DIFFERENT, IRIS e CREST. A expressão de pigmento e íris tem condições de prioridade. Consulte `founder`, `inherited`, `conceive`, `hatch`, `convert`, `archive`, `preview` e `card`. A aparência final do pai não descreve todos os seus alelos.

`Physique` mantém dez valores genéticos para cinco atributos, na ordem vida, dano, defesa, resistência e velocidade. As rotinas de treino trabalham em vetor de prática separado. Preserve a diferença entre herança e experiência individual. Ao alterar atributos inspecione `express`, `apply`, `resist`, `cooldown` e `describe`. Um modificador reidratado não deve se acumular após reload. `GrowthCurve` e `BondGrowth` controlam mudança de porte por vínculo, espaço necessário e leituras de tamanho legado. Isso é distinto da idade do filhote, da estrutura do modelo e da escala especial de um épico.

No cliente, parta de `CoatPreview` e `PigmentLayer` para cor, padrões e olhos. Preserve a matiz individual e a paleta da forma. Não introduza escurecimento aleatório de toda a textura para criar diversidade. `CompanionEyes`, `Gaze`, `FaceWindow` e `CornerEye` ajudam a encontrar oclusões nos rostos.

## 09 · Produção, trabalho e interface

| Ação | Lógica e dados | Apresentação e pontos sensíveis |
|---|---|---|
| Cuidado, pasto e produção | `AnimalCare`, `Farmstead`, `GroundForage`, `FarmWork` | Verificar idade, item, tempo, espécie, área carregada e propriedade do alvo. Evitar destruir cultivo no pastoreio. |
| Pesca e entrega | `FarmWork.begin/command/seek/fish/pickup/room/deliver` | O limite de busca de pesca é 80 blocos. Rastrear bacalhau e salmão, vínculo do funil, carga, falha, retorno e liberação da reserva. Não criar item duplicado na falha. |
| Coleta com montaria | `Harvest`, `HarvestPlan`, `MetalDetector`, `Scent`, `MountSkills` | `HarvestPose`, `HarvestMotion`, `HarvestHands`, `HarvestDisplay`. Separar localização, execução e exibição. |
| Equipamento e bagagem | `MountArmor`, `MountCargo`, `FlightGear` | `FittedArmor`, `FamilyPlate`, camadas por família e `CourierBags`. Remover, descarregar e recarregar sem duplicar. |
| Ficha e coleção | `Atlas.remember/event/open/portrait`, `Handbook`, `GuideCard` | `BoardScreen`, `AtlasScreen`, `CompanionList`. Verificar se o alvo clicado, o animal conhecido e o item selecionado permitem o mesmo escopo. |
| Livros, ajuda e receitas | `FieldCatalog`, `FieldTips`, `LedgerRecipe`, JSON em recipe | `Library`, `BreederBook`, `FieldGuide`, `FieldTooltips`. Conferir texto, receita e custo efetivamente debitado. |
| Construção de ninho | `NestPlan`, `FieldCatalog` | `NestOverlay`. Verificar prévia, fixação, blocos ainda faltantes e término. |
| Radial e HUD | ações de `CompanionOrders`, `MountSkills` e `Powers` | `CompanionWheel`, `RideBars`, `TrailHud`, `FerrabrasHud`. Evitar duplicar vida da montaria e barra vanilla. |
| Criativo | registro em `FieldCatalog` e `HybridEgg` | `CreativeShelf`. Verificar filtro, ovos, concha e armaduras. |

A prancheta atualizada tem receita especial na bancada 3×3. `LedgerRecipe.GRID` e `COST` definem os itens e as quantidades. Os mixins LedgerCost e LedgerTable complementam o consumo. Teste pilhas exatas, insuficientes, excedentes e fabricação com Shift. Um JSON comum de receita não expressa sozinho os custos por casa.

## 10 · Montaria, do clique à soltura

```text
UseEntityCallback -> Family / Bonds / Approach
  -> SharedRide.board ou GroundMounts.interact -> MountStep.prepare
  -> valida equipamento, alcance, piso, reserva e volume da trajetória
  -> STEP + startRiding -> HorseJump.getPassengerRidingPos (injeção)
  -> MountStep.anchor -> RideForm.path -> pés do jogador
  -> conclusão -> assento normal e controle
  -> SaddleInput ou SafeExit -> MountStep.exit -> landing + sweep
  -> descida -> quadro terminal -> stopRiding -> onDismounted
```

O servidor é a autoridade. O veículo passa a existir na relação de passageiros antes de o corpo visual terminar a subida. A posição do passageiro durante a transição vem do arco. Empurrar o jogador para o centro via teleporte ou fazer uma interpolação independente só no render causa uma quebra perceptível, em especial para observadores.

| Campo de MountStep | Unidade ou regra |
|---|---|
| mount, start | ID da entidade e tick de início no mundo |
| side, heading | lado ±1 e direção do corpo em graus |
| ground, base | ponto mundial dos pés em solo/água e origem da montaria |
| seat | deslocamento dos pés em relação à origem, não a posição absoluta da sela |
| from, to | fases na faixa 0…22. A origem fracionária mantém o ponto exato no cancelamento |
| duration | duração real em ticks. A fase 22 não implica 22 ticks reais |

`MountStep.steady`, `SeatSpace`, `HorseJump`, `RiddenMob` e `Stirrup` coordenam velocidade, movimento próprio e orientação ao subir ou sair. A imobilização física não precisa congelar cauda, asas ou respiração. `ShellInput` e `SolarRider.input` controlam a entrada do cliente. `MountStep.phase` usa avanço local monotônico corrigido aos poucos para não voltar de fase com o relógio do servidor. Há uma pequena reserva de tempo para a acomodação antes da remoção do anexo.

**Invariantes da trajetória.** A fase 0 coincide com o chão registrado. A fase 22 coincide com o assento, descontado o ponto de fixação do passageiro. `ramp` usa interpolação cúbica suavizada. `travel` suaviza a aceleração e a desaceleração com um trecho de velocidade estável. `sweep` verifica caixas entre amostras, inclusive o intervalo até a próxima. Não verifica triângulos do modelo. `supportedAt`, `firm` e `clear` tratam piso, água, espaço, carregamento e perigo. Se uma saída não é segura, não force a desmontagem pelo bloco. Cancelar percorre o arco de volta quando ainda é seguro. Em emergência o servidor pode encerrar a relação de passageiro ou escolher outro apoio. A animação nunca deve invalidar a segurança do jogo.

### 10.1 · Onde ajustar posição e contato

- `GroundSeat` classifica o corpo e define ancoragem base. `RidingSpace.anchor` distingue cabine, parede, passageiro abaixo, Glaciarca e assento compartilhado. `SeatDefinition.Pair` restringe os pares especiais. Não generalize a regra de bancos de animais vanilla para mutações.
- `M/mount/HeritageFrame` contém medidas de geometria compartilhadas. `C/HeritageShape` herda essas medidas. `BackSupport.frame` usa a linhagem expandida e guarda uma estrutura por mutação. Não reconstrua o modelo gráfico no servidor. `meshScale` aplica a mesma escala usada no render. `cushion` calcula onde está o dorso ou o couro no eixo vertical. `level` converte pixels para blocos pela escala real e desconta 0,085 bloco para alinhar o quadril. `halfWidth` alimenta a abertura das pernas em unidades do modelo do jogador.
- A altura de uma sela de forma expandida é aplicada também à ancoragem nativa em `HorseJump`, à parede em `WallPose` e ao pivô em `DolphinPose`. Para os modelos próprios, conferir o ajuste da classe específica. A pelagem e o equipamento não devem causar duas aplicações da escala.
- `SolarRider.turn` interpola o corpo sem obrigar a câmera a olhar para o eixo da montaria. `SolarRider.pose` controla inclinação, peso, balanço, pernas e alvos de apoio. `StirrupJoints` resolve as juntas do modelo do jogador. A roupa e as mãos ocupadas podem usar outro caminho. Confira modelo de braços finos e largos, item em uso e armadura antes de mudar a distância da mão.
- `SolarRider.hands` trata primeira pessoa. `WallRenderer`, `WallRider`, `EpicRider`, `DolphinView`, `WallView` e `GlacierModel` tratam pose, câmera, eixos e casos especiais. Procure correção duplicada quando o pé acerta em repouso, mas escapa em curva.

## 11 · Locomoção e perfis especiais

| Sistema | Pontos de leitura | O que preservar |
|---|---|---|
| Terrestre | `GroundMounts`, `Steering`, `GroundSeat`, `GroundGait` | Peso, frenagem, primeira curva, altura e espaço acima. |
| Parede e teto | `SpiderClimb`, `SpiderSilk`, `WallPose`, `WallGait`, `SpiderLimbs` | Base tangente à superfície, orientação dos apoios e posição do piloto durante a mudança de face. |
| Nado | `DolphinPose`, `DolphinInput`, `DiveInput`, `FinBones` | Pivô, inclinação e deslocamento da câmera. Cacharonte usa o pescoço. |
| Voo e pouso | `Flight`, `FlightGear`, `FlightSkills`, `GreatFlightForm`, `FlightTravel`, `FlightKeys` | Espaço da asa e piloto, forma grande, deslocamento em solo e transição para apoio. |
| Morte | `RideForm.PALM`, `palm`, `RelicModels` | Aproximação lateral enquanto a palma baixa. O jogador só sobe com a mão após o apoio. |
| Nevastro | `RideForm.CROWN`, `snowHand`, `RelicModels`, `WinterShot` | Palma → borda da abóbora → topo. Manter corpo e mão na mesma fase. |
| Nautilarca | `RideForm.SHELL`, `pull`, `sliding`, `MarineModels` | Lado clicado, apoios alternados, borda, topo e retorno à água. Subir na concha e entrar na dimensão são ações separadas. |
| Glaciarca | `FrostFrame`, `GlacierModel`, `GlacierIce` | Apoio transformado e altura durante a habilidade. |
| Ferrabras | `FerrabrasCabin`, `RideForm.CABIN`, `FerrabrasView` | Entrada traseira, trilho, visão de cabine e saída livre. |

## 12 · Poderes, combate e dimensão da concha

Comece por `MountAction`, `MountSkills` e `Powers.special/input/tick/stop`. A forma e o estado do piloto decidem a ação. O tempo de recarga no HUD precisa refletir os relógios do servidor. `PowerScale` e `EpicTiming` influenciam potência e ritmo. `ImpactFx`, `StrikeEffects`, `EpicPose`, `EpicFeet` e `EpicRider` representam os sinais para o cliente. Uma partícula ou uma pose não são evidência de aplicação de dano. Nunca aplique dano duas vezes por observar o impacto nos dois lados.

Para os casos antigos procure o ID literal no switch de `Powers`. Entre os efeitos estão cabo do Aracnogolem, escudo do Bastião, salto da Cabranha, recife de Coralume, tempestade do Altaneiro, floração do Musgante, vórtice do Abissal, investida do Colosso, brasas do Inferocino, gelo do Glaciarca, esporos do Micelion, sonar do Eremita e motor do Ferrabras. Para as exceções confira as outras chamadas de `MountSkills`, `FlightSkills`, `SeaHunt`, `WinterShot` e o ID da forma. Definição de oferta, arte e implementação de poder são tabelas distintas.

`ShellRooms` gerencia o estado das salas no mundo `wildbonds:conchas`. O JSON fica em `R/data/wildbonds/dimension/conchas.json`. `ShellPortal` liga o acesso ao bloco. `ShellScene`, `ShellView` e `ShellPop` apresentam a transição. Investigue `request`, `begin`, `pull`, `visit`, `travel`, `landing`, `leave`, `build` e `drop`. Não recrie o interior para corrigir a animação. Preserve chave, proprietário, destino de retorno, inventários e construções da sala. A troca de dimensão é intencional. O acesso por item e a recuperação após morte precisam ser testados em cópia de mundo.

## 13 · Direção visual e animação

O estilo usa volumes retangulares, silhueta biológica reconhecível, olhos legíveis, cores agrupadas e detalhes de textura com contraste local. Evite ruído uniforme, acessórios sem função, faces coplanares e volume enterrado em outro cubo. Use plano de duas faces em membranas finas quando o material permitir. Confira o verso da asa e a leitura dos olhos com o animal em movimento. A arte de filhote tem proporções e articulação próprias.

1. Procure o ID em `MutationModels.draw`. Relíquias usam `RelicModels`. Consulte também `GlacierModel`, `MarineModels`, `FerrabrasModel`, `IronSpiderModel` e `SpiderLimbs`. O renderer de aranha tem uma rota própria.
2. Para pares expandidos, `HeritageShape` descreve peças e ilhas de UV. `HeritageMesh` constrói ModelParts. `HeritagePose` aplica a pose da família, a escala e partes de equipamento. Para outros modelos, procure o arquivo `*Parts.java` da forma. Se o arquivo for gerado, edite o gerador correspondente para não perder a mudança. Verifique scripts de exportação ao mover tipos compartilhados.
3. `MeshFinish`, `MeshRelief` e superfícies tratam encaixes. Conserve nomes dos ossos, pivôs, ordem de UV e escala. Uma alteração de anatomia pode mudar a sela, o ovo no criativo, o retrato, o filhote e o equipamento.
4. `CompanionMotion`, `CompanionAnimator`, `CompanionRig`, `AnatomyResolver`, `GroupStyle` e `GroupClips` coordenam pose e repertório. Sapos, morcegos, abelhas, papagaios e galinhas têm módulos especializados. Reutilize a fase da passada. Não rode uma segunda oscilação livre para a sela. Na IK, ajuste o ponto de apoio ou a pose antes de alongar um membro.
5. Valide silhueta de frente, lado e trás. Depois veja impulso, transferência de peso, contato, recuperação e interrupção. Preserve o enquadramento de primeira pessoa e o comportamento visível aos observadores. Verifique custo de alocações por quadro e limpe caches associados a entidades removidas.

## 14 · Manutenção e validação

**Para adicionar uma cruza** confira pais e dietas, chave simétrica, ID único, entidade-base, marca, capacidade, gestação, oferta e crescimento. Ligue adulto, bebê, textura, olhos, pose, item, tradução, Atlas, aba criativa e caminhos de reprodução. Se montável, valide largura, espaço do piloto, lado esquerdo e direito, apoio, saída segura, movimento, equipamento e cancelamento. Ao alterar perfis reveja a contagem em Hello. Adicionar uma mutação reutilizando perfil não exige automaticamente outro perfil.

**Para depurar teleporte** registre tick, fase, pés, origem, seat, direção e ID do veículo em servidor e cliente. Primeiro compare posições nos limites 0 e 22. Depois normalize a distância pelo tempo entre amostras. Quadro perdido na captura não prova salto físico. Verifique quem alterou o veículo e se o relógio recuou. Para problemas de malha, compare superfície renderizada com o ponto de apoio do mesmo instante. Caixa física, sela desenhada e superfície da pele podem divergir. Compare sem e com armadura.

**Para depurar sumiço ou duplicação** identifique entidade, vínculo, inventário, item em trânsito e índice. Acompanhe unload, morte e troca de dimensão separadamente. Verifique se o efeito ocorreu uma vez no servidor e se o cliente recebeu atualização. Teste recarga, perda de alvo, cancelamento, dois jogadores, inventário cheio, limite de vínculo e chunk indisponível em laboratório.

**Cobertura histórica da Alpha 137.** O ensaio em lote cria um adulto por forma candidata, prepara o equipamento e o vínculo, usa o callback real de interação e mede a curva de subida e descida em intervalos de ¼ de tick. Para manter viável a varredura, o laboratório adianta a animação após calcular a trajetória e registra uma imagem da pose montada. O ensaio verifica a trajetória sob condições preparadas. A cobertura de terreno, armadura, idade, variante e rede é parcial. A CI de pull requests executa os testes unitários e os GameTests do Fabric, e valida o JAR separadamente.

## 15 · Índice de cada híbrido

605 formas identificadas. 575 aceitaram montagem no cenário adulto equipado. 30 têm base fora do conjunto montável considerado. A coluna perfil registra o resultado de RideForm no cenário. “—” indica ausência de ensaio de sela, sem afirmar que existe montaria. Um nome de família não garante que qualquer exemplar, em qualquer idade e nível de vínculo, possa ser montado.

**Leitura.** G/I/C indica gestação, incubação e crescimento de referência. Cada linha apresenta o par cadastrado e a entidade usada pelo jogo. Solarca e os resultados com oferta especial não substituem automaticamente o par comum. Ferrabras não tem Cross em Lineages.byId. O arquivo de imagem histórico pode ter cor ou proporção diferente da versão jogável. Para arte expandida, busque o par em HeritageShape e o PNG por ID em R/assets/wildbonds/textures/entity/mutations. Para um modelo exclusivo procure o nome da classe na coluna arte.

| ID e referência histórica | Nome | Pais | G/I/C | Base | Perfil de montaria | Arte ou regra especial |
|---|---|---|---|---|---|---|
| abalo | Abalo | ravager × frog | 2/2/3 | ravager | RAVAGER | HeritageShape |
| abelhara | Abelhara | bee × ocelot | 1/2/3 | bee | BEE | HeritageShape |
| abismo | Abismo | goat × bat | 1/2/3 | bat | BAT | HeritageShape |
| abissal | Abissal | spider × dolphin | 2/3/4 | dolphin | DOLPHIN | AbissalParts |
| abissino | Abissino | bat × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| agulha | Agulha | goat × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| alado | Alado | horse × bat | 1/2/3 | bat | BAT | HeritageShape |
| alasca | Alasca | polar_bear × llama | 1/2/3 | polar_bear | BEAR | HeritageShape |
| alazul | Alazul | horse × iron_golem | 1/2/3 | horse | HORSE | AlazulParts |
| alcateia | Alcateia | ravager × wolf | 2/2/3 | ravager | RAVAGER | HeritageShape |
| algodao | Algodão | sniffer × sheep | 1/2/3 | sniffer | SNIFFER | AlgodaoParts |
| algodao_do_ceu | Algodão-do-céu | rabbit × allay | 1/2/3 | bat | BAT | HeritageShape |
| algodinho | Algodinho | polar_bear × rabbit | 1/2/3 | polar_bear | BEAR | HeritageShape |
| almocreve | Almocreve | horse × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| alpaca | Alpaca | sheep × camel | 1/1/2 | sheep | SHEEP | AlpacaParts |
| alpinista | Alpinista | goat × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| altaneiro | Altaneiro | horse × goat | 1/1/2 | horse | HORSE | AltaneiroParts |
| alvorada | Alvorada | chicken × allay | 1/2/3 | bat | BAT | HeritageShape |
| amanhecer | Amanhecer | mooshroom × allay | 1/2/3 | bat | BAT | HeritageShape |
| amanita | Amanita | goat × mooshroom | 1/1/2 | goat | GOAT | AmanitaParts |
| amanital | Amanital | mooshroom × wolf | 1/1/2 | cow | COW | HeritageShape |
| ambar | Âmbar | strider × bee | 1/2/3 | bee | BEE | HeritageShape |
| ampulheta | Ampulheta | camel × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| ancora | Âncora | iron_golem × squid | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| andino | Andino | horse × llama | 1/2/3 | horse | HORSE | HeritageShape |
| anemona | Anêmona | dolphin × mooshroom | 1/2/3 | dolphin | DOLPHIN | AnemonaParts |
| anemona_luz | Anêmona-luz | axolotl × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| anuro | Anuro | frog × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| apiario | Apiário | chicken × bee | 1/2/3 | bee | BEE | HeritageShape |
| aracara | Aracara | spider × parrot | 1/2/3 | spider | SPIDER | HeritageShape |
| aracnogolem | Aracnogolem | spider × iron_golem | 1/2/3 | spider | SPIDER | IronSpiderModel |
| aracnolula | Aracnolula | dolphin × spider | 3/4/5 | dolphin | ABYSS | MarineModels · glow_ink_sac |
| aralazao | Aralazão | horse × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| aralhama | Aralhama | parrot × llama | 1/2/3 | parrot | PARROT | HeritageShape |
| araliga | Araliga | iron_golem × parrot | 2/2/3 | parrot | PARROT | HeritageShape |
| aramar | Aramar | dolphin × parrot | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| aramel | Aramel | bee × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| aramim | Aramim | cow × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| aranquel | Aranquel | spider × turtle | 1/2/3 | spider | SPIDER | AranquelParts |
| arapresa | Arapresa | hoglin × parrot | 2/2/3 | parrot | PARROT | HeritageShape |
| arara | Ararã | parrot × frog | 1/2/3 | parrot | PARROT | HeritageShape |
| aratu | Aratu | armadillo × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| arco_iris | Arco-íris | parrot × allay | 1/2/3 | parrot | PARROT | HeritageShape |
| areia | Areia | camel × cat | 1/2/3 | horse | HORSE | HeritageShape |
| ariete | Aríete | turtle × hoglin | 1/2/3 | turtle | TURTLE | ArieteParts |
| armadilha | Armadilha | spider × armadillo | 1/2/3 | spider | SPIDER | HeritageShape |
| arrebento | Arrebento | dolphin × armadillo | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| arrecife | Arrecife | turtle × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| arrieiro | Arrieiro | camel × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| artica | Ártica | polar_bear × fox | 1/2/3 | polar_bear | BEAR | HeritageShape |
| asa | Asa | chicken × bat | 1/2/3 | bat | BAT | HeritageShape |
| assobio | Assobio | pig × allay | 1/2/3 | bat | BAT | HeritageShape |
| astucia | Astúcia | fox × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| astuto | Astuto | fox × rabbit | 1/1/2 | rabbit | — | HeritageShape |
| atol | Atol | cow × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| aullama | Aullama | wolf × llama | 1/1/2 | llama | LLAMA | HeritageShape |
| aurora | Aurora | polar_bear × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| axomar | Axomar | dolphin × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| balseiro | Balseiro | dolphin × donkey | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| bambrosa | Bambrosa | panda × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| bambuara | Bambuara | panda × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| bambui | Bambuí | goat × panda | 1/1/2 | goat | GOAT | BambuiParts |
| bamburso | Bamburso | polar_bear × panda | 1/2/3 | polar_bear | BEAR | BambursoParts |
| barba_de_gelo | Barba-de-gelo | polar_bear × squid | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| barranco | Barranco | ravager × cow | 2/2/3 | ravager | RAVAGER | BarrancoParts |
| barrigudo | Barrigudo | panda × hoglin | 1/2/3 | panda | PANDA | BarrigudoParts |
| basalto | Basalto | ravager × strider | 2/2/3 | ravager | RAVAGER | BasaltoParts |
| bastiao | Bastião | ravager × iron_golem | 2/3/4 | ravager | RAVAGER | BastiaoParts |
| bicolor | Bicolor | panda × wolf | 1/2/3 | panda | PANDA | HeritageShape |
| bigode | Bigode | cat × armadillo | 1/1/2 | armadillo | — | HeritageShape |
| bigorna | Bigorna | goat × iron_golem | 1/2/3 | goat | GOAT | BigornaParts |
| bisao | Bisão | polar_bear × cow | 1/2/3 | polar_bear | BEAR | BisaoParts |
| blindado | Blindado | iron_golem × armadillo | 2/2/3 | ravager | RAVAGER | HeritageShape |
| boiadeiro | Boiadeiro | horse × cow | 1/1/2 | horse | HORSE | BoiadeiroParts |
| boiuna | Boiuna | cow × wolf | 1/1/2 | cow | COW | HeritageShape |
| boletim | Boletim | mooshroom × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| bolinha | Bolinha | rabbit × armadillo | 1/1/2 | rabbit | — | HeritageShape |
| bolor | Bolor | mooshroom × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| bolota | Bolota | pig × armadillo | 1/1/2 | pig | PIG | HeritageShape |
| bombom | Bombom | panda × bee | 1/2/3 | bee | BEE | HeritageShape |
| boreal | Boreal | horse × polar_bear | 1/2/3 | horse | HORSE | BorealParts |
| borealia | Boreália | polar_bear × glow_squid | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| borla | Borla | llama × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| boto | Boto | dolphin × pig | 1/2/3 | dolphin | DOLPHIN | BotoParts |
| branquiar | Branquiar | spider × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| brasa | Brasa | strider × rabbit | 1/1/2 | pig | PIG | HeritageShape |
| braseiro | Braseiro | mooshroom × strider | 1/2/3 | mooshroom | MOOSHROOM | BraseiroParts |
| brasino | Brasino | horse × strider | 1/2/3 | horse | HORSE | BrasinoParts |
| brejal | Brejal | hoglin × frog | 2/2/3 | pig | PIG | HeritageShape |
| brejinho | Brejinho | frog × donkey | 1/1/2 | frog | — | HeritageShape |
| brejo | Brejo | cow × frog | 1/1/2 | cow | COW | HeritageShape |
| brisa | Brisa | dolphin × llama | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| brisa_quente | Brisa-quente | camel × allay | 1/2/3 | bat | BAT | HeritageShape |
| bronze | Bronze | iron_golem × ocelot | 2/2/3 | ravager | RAVAGER | HeritageShape |
| brotinho | Brotinho | sniffer × rabbit | 2/2/3 | horse | HORSE | HeritageShape |
| brumoso | Brumoso | ravager × panda | 2/2/3 | ravager | RAVAGER | BrumosoParts |
| bule | Bule | iron_golem × chicken | 2/2/3 | ravager | RAVAGER | HeritageShape |
| burramar | Burramar | donkey × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| cabranha | Cabranha | spider × goat | 1/1/2 | spider | SPIDER | CabranhaParts |
| cabrito | Cabrito | goat × cat | 1/1/2 | goat | GOAT | HeritageShape |
| cacador | Caçador | wolf × ocelot | 1/1/2 | wolf | — | HeritageShape |
| cacatua | Cacatua | chicken × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| cacharonte | Cacharonte | dolphin × polar_bear | 3/4/5 | dolphin | ABYSS | MarineModels · echo_shard |
| cacique | Cacique | ravager × parrot | 2/2/3 | parrot | PARROT | HeritageShape |
| cafila | Cáfila | camel × llama | 1/2/3 | horse | HORSE | HeritageShape |
| cagado | Cágado | panda × turtle | 1/1/2 | panda | PANDA | CagadoParts |
| cagaxol | Cágaxol | turtle × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| caldeira | Caldeira | turtle × strider | 1/2/3 | turtle | TURTLE | CaldeiraParts |
| caldeirinha | Caldeirinha | strider × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| calor | Calor | strider × llama | 1/1/2 | pig | PIG | HeritageShape |
| campino | Campino | sniffer × cow | 1/2/3 | sniffer | SNIFFER | CampinoParts |
| camurca | Camurça | goat × camel | 1/1/2 | goat | GOAT | CamurcaParts |
| canela | Canela | panda × mooshroom | 1/1/2 | panda | PANDA | CanelaParts |
| cangalha | Cangalha | spider × donkey | 1/2/3 | spider | SPIDER | HeritageShape |
| cantador | Cantador | parrot × donkey | 1/2/3 | parrot | PARROT | HeritageShape |
| cantarelo | Cantarelo | mooshroom × fox | 1/1/2 | cow | COW | HeritageShape |
| canteiro | Canteiro | turtle × mooshroom | 1/1/2 | turtle | TURTLE | CanteiroParts |
| cantil | Cantil | camel × armadillo | 1/2/3 | horse | HORSE | HeritageShape |
| canto_de_chuva | Canto-de-chuva | frog × allay | 1/2/3 | bat | BAT | HeritageShape |
| canto_de_mar | Canto-de-mar | dolphin × allay | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| capriao | Caprião | cow × goat | 1/1/2 | cow | COW | CapriaoParts |
| capucho | Capucho | turtle × sheep | 1/1/2 | turtle | TURTLE | CapuchoParts |
| capuz | Capuz | llama × bat | 1/2/3 | bat | BAT | HeritageShape |
| caramelo | Caramelo | panda × camel | 1/1/2 | panda | PANDA | CarameloParts |
| caranguejo | Caranguejo | turtle × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| carapaca_lunar | Carapaça-lunar | turtle × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| caravana | Caravana | spider × camel | 1/1/2 | spider | SPIDER | CaravanaParts |
| carijo | Carijó | cow × chicken | 1/1/2 | cow | COW | HeritageShape |
| carilhoes | Carilhões | llama × allay | 1/2/3 | bat | BAT | HeritageShape |
| carminato | Carminato | mooshroom × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| carneirao | Carneirão | ravager × sheep | 2/2/3 | ravager | RAVAGER | CarneiraoParts |
| carranca | Carranca | ravager × cat | 2/2/3 | ravager | RAVAGER | HeritageShape |
| carrapato | Carrapato | armadillo × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| carreiro | Carreiro | cow × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| carretel | Carretel | sheep × armadillo | 1/1/2 | sheep | SHEEP | HeritageShape |
| carvao | Carvão | panda × fox | 1/2/3 | panda | PANDA | HeritageShape |
| casca | Casca | chicken × armadillo | 1/1/2 | chicken | — | HeritageShape |
| cascao | Cascão | turtle × wolf | 1/1/2 | turtle | TURTLE | HeritageShape |
| cascavel | Cascavel | horse × armadillo | 1/2/3 | horse | HORSE | HeritageShape |
| casco_celeste | Casco-celeste | turtle × allay | 1/2/3 | bat | BAT | HeritageShape |
| casco_duro | Casco-duro | turtle × donkey | 1/1/2 | turtle | TURTLE | HeritageShape |
| cascote | Cascote | horse × turtle | 1/1/2 | horse | HORSE | CascoteParts |
| cascurso | Cascurso | polar_bear × turtle | 1/2/3 | polar_bear | BEAR | CascursoParts |
| casquinha | Casquinha | turtle × chicken | 1/1/2 | turtle | TURTLE | HeritageShape |
| castanha | Castanha | fox × armadillo | 1/1/2 | armadillo | — | HeritageShape |
| casulo | Casulo | armadillo × llama | 1/1/2 | llama | LLAMA | HeritageShape |
| casulo_azul | Casulo-azul | armadillo × allay | 1/2/3 | bat | BAT | HeritageShape |
| cataclismo | Cataclismo | ravager × armadillo | 2/2/3 | ravager | RAVAGER | HeritageShape |
| catnip | Catnip | sniffer × cat | 2/2/3 | horse | HORSE | HeritageShape |
| caverna | Caverna | armadillo × bat | 1/2/3 | bat | BAT | HeritageShape |
| cavernoso | Cavernoso | bat × donkey | 1/2/3 | bat | BAT | HeritageShape |
| caxemira | Caxemira | sheep × llama | 1/1/2 | sheep | SHEEP | HeritageShape |
| centelha | Centelha | strider × wolf | 1/1/2 | pig | PIG | HeritageShape |
| cera | Cera | bee × armadillo | 1/2/3 | bee | BEE | HeritageShape |
| cerdoso | Cerdoso | horse × pig | 1/1/2 | horse | HORSE | CerdosoParts |
| chapeu | Chapéu | mooshroom × armadillo | 1/1/2 | cow | COW | HeritageShape |
| chapeu_marinho | Chapéu-marinho | mooshroom × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| charco | Charco | pig × frog | 1/1/2 | pig | PIG | HeritageShape |
| chifrudo | Chifrudo | sniffer × goat | 1/2/3 | sniffer | SNIFFER | ChifrudoParts |
| cinzas | Cinzas | strider × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| ciscadora | Ciscadora | chicken × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| clarim | Clarim | hoglin × allay | 2/2/3 | bat | BAT | HeritageShape |
| cobre | Cobre | iron_golem × fox | 2/2/3 | ravager | RAVAGER | HeritageShape |
| cocorico | Cocorico | goat × chicken | 1/1/2 | goat | GOAT | HeritageShape |
| cofrinho | Cofrinho | pig × iron_golem | 1/2/3 | pig | PIG | CofrinhoParts |
| cogurso | Cogurso | polar_bear × mooshroom | 1/2/3 | polar_bear | BEAR | CogursoParts |
| colmeia | Colmeia | turtle × bee | 1/2/3 | bee | BEE | HeritageShape |
| colosso | Colosso | ravager × turtle | 2/3/5 | ravager | RAVAGER | ColossoParts |
| constelacao | Constelação | glow_squid × allay | 1/3/4 | dolphin | DOLPHIN | HeritageShape |
| coralina | Coralina | turtle × llama | 1/1/2 | turtle | TURTLE | HeritageShape |
| coralume | Coralume | dolphin × turtle | 1/2/3 | dolphin | DOLPHIN | CoralumeParts |
| cordame | Cordame | llama × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| cordao | Cordão | ravager × llama | 2/2/3 | ravager | RAVAGER | HeritageShape |
| cordilheira | Cordilheira | cow × llama | 1/1/2 | cow | COW | HeritageShape |
| cornamar | Cornamar | dolphin × goat | 1/2/3 | dolphin | DOLPHIN | CornamarParts |
| cota | Cota | sheep × iron_golem | 1/2/3 | sheep | SHEEP | CotaParts |
| couraca | Couraça | pig × turtle | 1/1/2 | pig | PIG | CouracaParts |
| couraca_azul | Couraça-azul | armadillo × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| couracado | Couraçado | hoglin × iron_golem | 2/3/4 | hoglin | BOAR | CouracadoParts |
| couraceiro | Couraceiro | armadillo × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| couracudo | Couraçudo | hoglin × armadillo | 2/2/3 | pig | PIG | HeritageShape |
| crepusculo | Crepúsculo | turtle × bat | 1/2/3 | bat | BAT | HeritageShape |
| cristal | Cristal | polar_bear × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| cristal_de_gruta | Cristal-de-gruta | cave_spider × glow_squid | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| cristalina | Cristalina | chicken × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| cristamar | Cristamar | chicken × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| cristela | Cristela | mooshroom × chicken | 1/1/2 | cow | COW | HeritageShape |
| cristudo | Cristudo | hoglin × chicken | 2/2/3 | pig | PIG | HeritageShape |
| cume | Cume | goat × llama | 1/1/2 | goat | GOAT | HeritageShape |
| cume_azul | Cume-azul | goat × allay | 1/2/3 | bat | BAT | HeritageShape |
| cupim | Cupim | cow × camel | 1/1/2 | cow | COW | CupimParts |
| curare | Curare | frog × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| cutelo | Cutelo | hoglin × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| degelo | Degelo | polar_bear × frog | 1/2/3 | polar_bear | BEAR | HeritageShape |
| dente_de_mel | Dente-de-mel | rabbit × bee | 1/2/3 | bee | BEE | HeritageShape |
| dentuco | Dentuço | hoglin × rabbit | 2/2/3 | pig | PIG | HeritageShape |
| diapasao | Diapasão | iron_golem × allay | 2/2/3 | bat | BAT | HeritageShape |
| dominica | Dominica | panda × chicken | 1/2/3 | panda | PANDA | HeritageShape |
| domino | Dominó | horse × panda | 1/1/2 | horse | HORSE | DominoParts |
| dourado | Dourado | iron_golem × bee | 2/2/3 | bee | BEE | HeritageShape |
| douramar | Douramar | dolphin × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| dromedario | Dromedário | camel × chicken | 1/2/3 | horse | HORSE | HeritageShape |
| dromeduna | Dromeduna | camel × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| dromodonte | Dromodonte | camel × hoglin | 1/2/3 | camel | CAMEL | DromodonteParts |
| dromurso | Dromurso | polar_bear × camel | 1/2/3 | polar_bear | BEAR | DromursoParts |
| duna | Duna | dolphin × camel | 1/2/3 | dolphin | DOLPHIN | DunaParts |
| dunal | Dunal | camel × wolf | 1/2/3 | horse | HORSE | HeritageShape |
| dunario | Dunário | horse × camel | 1/1/2 | horse | HORSE | DunarioParts |
| eclipse | Eclipse | polar_bear × bat | 1/2/3 | bat | BAT | HeritageShape |
| eco | Eco | bat × frog | 1/2/3 | bat | BAT | HeritageShape |
| emboscada | Emboscada | spider × ocelot | 1/2/3 | spider | SPIDER | HeritageShape |
| eremita | Eremita | camel × sniffer | 1/2/3 | sniffer | SNIFFER | EremitaParts |
| escamote | Escamote | armadillo × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| escarlate | Escarlate | mooshroom × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| escoria | Escória | strider × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| escudo | Escudo | turtle × iron_golem | 1/2/3 | turtle | TURTLE | EscudoParts |
| escudo_marinho | Escudo-marinho | turtle × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| esguicho | Esguicho | dolphin × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| esmeralda | Esmeralda | parrot × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| espinho | Espinho | hoglin × fox | 2/2/3 | pig | PIG | HeritageShape |
| espirro | Espirro | dolphin × bee | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| espora | Espora | hoglin × llama | 2/2/3 | pig | PIG | HeritageShape |
| esporim | Esporim | chicken × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| esporinha | Esporinha | mooshroom × bee | 1/2/3 | bee | BEE | HeritageShape |
| espuma | Espuma | dolphin × sheep | 1/2/3 | dolphin | DOLPHIN | EspumaParts |
| estalactite | Estalactite | cow × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| estaleiro | Estaleiro | iron_golem × glow_squid | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| estanho | Estanho | iron_golem × llama | 2/2/3 | ravager | RAVAGER | HeritageShape |
| estopa | Estopa | sheep × strider | 1/2/3 | sheep | SHEEP | EstopaParts |
| estrela_de_fogo | Estrela-de-fogo | strider × allay | 1/2/3 | bat | BAT | HeritageShape |
| estrondo | Estrondo | ravager × chicken | 2/2/3 | ravager | RAVAGER | HeritageShape |
| estrondo_azul | Estrondo-azul | ravager × allay | 2/2/3 | bat | BAT | HeritageShape |
| facho | Facho | chicken × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| fagulha | Fagulha | strider × fox | 1/1/2 | pig | PIG | HeritageShape |
| faguluz | Faguluz | fox × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| faisca | Faísca | goat × strider | 1/2/3 | goat | GOAT | FaiscaParts |
| farol | Farol | goat × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| farpa | Farpa | pig × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| faulha | Faúlha | strider × cat | 1/1/2 | pig | PIG | HeritageShape |
| favo | Favo | sheep × bee | 1/2/3 | bee | BEE | HeritageShape |
| felina | Felina | cat × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| felix | Félix | horse × cat | 1/2/3 | horse | HORSE | HeritageShape |
| felpudo | Felpudo | sheep × cat | 1/1/2 | sheep | SHEEP | HeritageShape |
| fenix | Fênix | strider × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| feral | Feral | hoglin × ocelot | 2/2/3 | pig | PIG | HeritageShape |
| ferrabras | Ferrabrás | sem Cross | — | iron_golem | CABIN | FerrabrasModel |
| ferrao | Ferrão | goat × bee | 1/2/3 | bee | BEE | HeritageShape |
| ferro_lotus | Ferro-lótus | iron_golem × axolotl | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| ferrugem | Ferrugem | cow × strider | 1/2/3 | cow | COW | FerrugemParts |
| fiacao | Fiação | sheep × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| fiandeira | Fiandeira | spider × sheep | 1/1/2 | spider | SPIDER | FiandeiraParts |
| fiapo | Fiapo | spider × llama | 1/2/3 | spider | SPIDER | HeritageShape |
| floco | Floco | goat × sheep | 1/1/2 | goat | GOAT | FlocoParts |
| flor_de_vento | Flor-de-vento | axolotl × allay | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| floronte | Floronte | sniffer × mooshroom | 1/2/3 | sniffer | SNIFFER | FloronteParts |
| flutua | Flutuã | sheep × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| fogo_fatuo | Fogo-fátuo | fox × frog | 1/1/2 | frog | — | HeritageShape |
| fogueira | Fogueira | polar_bear × strider | 1/2/3 | polar_bear | BEAR | FogueiraParts |
| fornalha | Fornalha | strider × iron_golem | 2/3/4 | strider | STRIDER | FornalhaParts |
| fortaleza | Fortaleza | camel × iron_golem | 2/2/3 | camel | CAMEL | FortalezaParts |
| fucudo | Fuçudo | polar_bear × pig | 1/2/3 | polar_bear | BEAR | FucudoParts |
| fumaca | Fumaça | strider × bat | 1/2/3 | bat | BAT | HeritageShape |
| fumarola | Fumarola | strider × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| furtiva | Furtiva | fox × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| galharda | Galharda | chicken × llama | 1/1/2 | llama | LLAMA | HeritageShape |
| galopim | Galopim | horse × wolf | 1/2/3 | horse | HORSE | HeritageShape |
| gatunha | Gatunha | spider × cat | 1/2/3 | spider | SPIDER | HeritageShape |
| geada | Geada | polar_bear × bee | 1/2/3 | bee | BEE | HeritageShape |
| geiser | Gêiser | dolphin × strider | 1/2/3 | dolphin | DOLPHIN | GeiserParts |
| geleira | Geleira | polar_bear × iron_golem | 1/2/3 | polar_bear | BEAR | GeleiraParts |
| geleira_rosa | Geleira-rosa | polar_bear × axolotl | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| geleiro | Geleiro | ravager × polar_bear | 2/2/3 | ravager | RAVAGER | GeleiroParts |
| girassol | Girassol | chicken × frog | 1/1/2 | frog | — | HeritageShape |
| glaciarca | Glaciarca | polar_bear × goat | 1/2/3 | polar_bear | ICE | GlacierModel |
| glacinho | Glacinho | polar_bear × chicken | 1/2/3 | polar_bear | BEAR | HeritageShape |
| glacito | Glacito | polar_bear × armadillo | 1/2/3 | polar_bear | BEAR | HeritageShape |
| goiaba | Goiaba | panda × pig | 1/1/2 | panda | PANDA | GoiabaParts |
| goiabada | Goiabada | pig × fox | 1/1/2 | pig | PIG | HeritageShape |
| goiabinha | Goiabinha | pig × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| granada | Granada | armadillo × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| gruta_marinha | Gruta-marinha | cave_spider × squid | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| guara | Guará | wolf × fox | 1/1/2 | wolf | — | HeritageShape |
| guarda | Guarda | panda × iron_golem | 1/2/3 | panda | PANDA | GuardaParts |
| guardiao | Guardião | wolf × armadillo | 1/1/2 | armadillo | — | HeritageShape |
| guardiao_pardo | Guardião-pardo | wolf × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| guariba | Guariba | fox × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| guelreiro | Guelreiro | axolotl × donkey | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| guirlanda | Guirlanda | llama × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| harmonia | Harmonia | panda × allay | 1/2/3 | bat | BAT | HeritageShape |
| harpista | Harpista | spider × allay | 1/2/3 | spider | SPIDER | HeritageShape |
| hematita | Hematita | iron_golem × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| hipocampo | Hipocampo | dolphin × horse | 1/2/3 | dolphin | DOLPHIN | HipocampoParts |
| hipogalo | Hipogalo | horse × chicken | 1/2/3 | horse | HORSE | HeritageShape |
| hipotinta | Hipotinta | horse × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| inferocino | Inferocino | hoglin × horse | 1/2/3 | horse | HORSE | InferocinoParts |
| jabuboi | Jabuboi | cow × turtle | 1/1/2 | cow | COW | JabuboiParts |
| jabulebre | Jabulebre | turtle × rabbit | 1/1/2 | turtle | TURTLE | HeritageShape |
| jaguamar | Jaguamar | dolphin × ocelot | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| jaguara | Jaguara | horse × ocelot | 1/2/3 | horse | HORSE | HeritageShape |
| jaguaranha | Jaguaranha | ocelot × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| jaguarete | Jaguarete | ocelot × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| jaguari | Jaguari | parrot × ocelot | 1/2/3 | parrot | PARROT | HeritageShape |
| jaguata | Jaguatã | ocelot × frog | 1/1/2 | frog | — | HeritageShape |
| jaguavento | Jaguavento | ocelot × allay | 1/2/3 | bat | BAT | HeritageShape |
| jandaia | Jandaia | turtle × ocelot | 1/1/2 | turtle | TURTLE | HeritageShape |
| jardim | Jardim | sniffer × llama | 2/2/3 | horse | HORSE | HeritageShape |
| jardineiro | Jardineiro | sniffer × iron_golem | 1/2/3 | sniffer | SNIFFER | JardineiroParts |
| javalico | Javaliço | hoglin × cat | 2/2/3 | pig | PIG | HeritageShape |
| javardo | Javardo | sniffer × hoglin | 1/2/3 | sniffer | SNIFFER | JavardoParts |
| javrina | Javrina | goat × hoglin | 1/2/3 | goat | GOAT | JavrinaParts |
| la_de_lua | Lã-de-lua | sheep × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| labareda | Labareda | strider × ocelot | 1/1/2 | pig | PIG | HeritageShape |
| lagoa | Lagoa | turtle × frog | 1/1/2 | turtle | TURTLE | HeritageShape |
| lanceta | Lanceta | hoglin × bee | 2/2/3 | bee | BEE | HeritageShape |
| lanurso | Lanurso | polar_bear × sheep | 1/1/2 | polar_bear | BEAR | LanursoParts |
| laobo | Lãobo | sheep × wolf | 1/1/2 | sheep | SHEEP | HeritageShape |
| latao | Latão | iron_golem × cat | 2/2/3 | ravager | RAVAGER | HeritageShape |
| latido | Latido | wolf × frog | 1/1/2 | frog | — | HeritageShape |
| lebranha | Lebranha | rabbit × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| lebrao | Lebrão | horse × rabbit | 1/2/3 | horse | HORSE | HeritageShape |
| lebre_lunar | Lebre-lunar | rabbit × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| lebreiro | Lebreiro | rabbit × donkey | 1/1/2 | rabbit | — | HeritageShape |
| lima | Lima | llama × frog | 1/1/2 | llama | LLAMA | HeritageShape |
| lince | Lince | wolf × cat | 1/1/2 | wolf | — | HeritageShape |
| linho | Linho | cat × llama | 1/1/2 | llama | LLAMA | HeritageShape |
| liquen | Líquen | sniffer × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| litoral | Litoral | turtle × fox | 1/1/2 | turtle | TURTLE | HeritageShape |
| lobolote | Lobolote | wolf × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| lodo_fundo | Lodo-fundo | sniffer × squid | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| lua | Lua | wolf × bat | 1/2/3 | bat | BAT | HeritageShape |
| luar | Luar | sheep × bat | 1/2/3 | bat | BAT | HeritageShape |
| luarino | Luarino | donkey × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| lucerna | Lucerna | cow × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| lupino | Lupino | wolf × rabbit | 1/1/2 | rabbit | — | HeritageShape |
| lusco_fusco | Lusco-fusco | squid × glow_squid | 1/3/4 | dolphin | DOLPHIN | HeritageShape |
| magma | Magma | strider × frog | 1/1/2 | pig | PIG | HeritageShape |
| magmaluz | Magmaluz | strider × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| magmauro | Magmauro | hoglin × strider | 1/2/3 | hoglin | BOAR | MagmauroParts |
| malha | Malha | spider × cow | 1/1/2 | spider | SPIDER | MalhaParts |
| malhacao | Malhação | cow × ocelot | 1/1/2 | cow | COW | HeritageShape |
| malhado | Malhado | cow × pig | 1/1/2 | cow | COW | MalhadoParts |
| maloca | Maloca | dolphin × cow | 1/2/3 | dolphin | DOLPHIN | MalocaParts |
| manchinha | Manchinha | cat × ocelot | 1/1/2 | ocelot | — | HeritageShape |
| mangue | Mangue | ravager × pig | 2/2/3 | ravager | RAVAGER | MangueParts |
| mare_alta | Maré-alta | horse × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| marfim | Marfim | dolphin × polar_bear | 1/2/3 | dolphin | DOLPHIN | MarfimParts |
| marimbondo | Marimbondo | bee × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| marola | Marola | dolphin × chicken | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| marulho | Marulho | squid × allay | 1/3/4 | dolphin | DOLPHIN | HeritageShape |
| mascara_lunar | Máscara-lunar | panda × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| mascavo | Mascavo | panda × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| matilha | Matilha | wolf × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| medusa | Medusa | dolphin × cave_spider | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| meia_noite | Meia-noite | panda × bat | 1/2/3 | bat | BAT | HeritageShape |
| mel_de_tinta | Mel-de-tinta | bee × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| melado | Melado | cow × bee | 1/2/3 | bee | BEE | HeritageShape |
| melgueiro | Melgueiro | bee × donkey | 1/2/3 | bee | BEE | HeritageShape |
| melito | Melito | pig × bee | 1/2/3 | bee | BEE | HeritageShape |
| melobo | Melobo | wolf × bee | 1/2/3 | bee | BEE | HeritageShape |
| melosa | Melosa | fox × bee | 1/2/3 | bee | BEE | HeritageShape |
| melzinho | Melzinho | bee × frog | 1/2/3 | bee | BEE | HeritageShape |
| mensageiro | Mensageiro | donkey × allay | 1/2/3 | bat | BAT | HeritageShape |
| merengue | Merengue | panda × sheep | 1/1/2 | panda | PANDA | MerengueParts |
| miado | Miado | cat × frog | 1/1/2 | frog | — | HeritageShape |
| mialote | Mialote | cat × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| miau | Miau | cat × chicken | 1/1/2 | chicken | — | HeritageShape |
| micelia | Micélia | cow × mooshroom | 1/1/2 | cow | COW | HeritageShape |
| micelion | Micélion | mooshroom × spider | 1/2/3 | spider | SPIDER | MicelionParts |
| micolino | Micolino | mooshroom × cat | 1/1/2 | cow | COW | HeritageShape |
| mimosa | Mimosa | cow × cat | 1/1/2 | cow | COW | HeritageShape |
| mimoso | Mimoso | panda × cow | 1/1/2 | panda | PANDA | MimosoParts |
| mingau | Mingau | cat × rabbit | 1/1/2 | rabbit | — | HeritageShape |
| miragem | Miragem | camel × strider | 1/2/3 | camel | CAMEL | MiragemParts |
| miraluz | Miraluz | camel × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| mirante | Mirante | camel × bat | 1/2/3 | bat | BAT | HeritageShape |
| monge | Monge | panda × llama | 1/2/3 | panda | PANDA | HeritageShape |
| monge_azul | Monge-azul | panda × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| montara | Montara | goat × ocelot | 1/1/2 | goat | GOAT | HeritageShape |
| monte | Monte | ravager × camel | 2/2/3 | ravager | RAVAGER | MonteParts |
| morce | Morcê | cat × bat | 1/2/3 | bat | BAT | HeritageShape |
| morcefox | Morcefox | fox × bat | 1/2/3 | bat | BAT | HeritageShape |
| morcegal | Morcegal | mooshroom × bat | 1/2/3 | bat | BAT | HeritageShape |
| morcepor | Morcepor | pig × bat | 1/2/3 | bat | BAT | HeritageShape |
| morchela | Morchela | mooshroom × llama | 1/1/2 | cow | COW | HeritageShape |
| morsa | Morsa | dolphin × hoglin | 1/2/3 | dolphin | DOLPHIN | MorsaParts |
| morte | Morte | iron_golem × skeleton_horse | 2/3/5 | iron_golem | PALM | RelicModels |
| mosassauro | Mosassauro Abissal | dolphin × ravager | 3/4/5 | dolphin | ABYSS | MarineModels · heart_of_the_sea |
| mugimar | Mugimar | cow × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| musgante | Musgante | panda × sniffer | 1/1/2 | sniffer | SNIFFER | MusganteParts |
| musgolobo | Musgolobo | sniffer × wolf | 2/2/3 | horse | HORSE | HeritageShape |
| musgoso | Musgoso | polar_bear × sniffer | 1/2/3 | polar_bear | BEAR | MusgosoParts |
| nacar | Nácar | dolphin × frog | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| nanquim | Nanquim | panda × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| naufragio | Naufrágio | ravager × squid | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| nautilarca | Nautilarca | dolphin × turtle | 3/4/5 | dolphin | SHELL | MarineModels · nautilus_shell |
| navalha | Navalha | spider × hoglin | 1/2/3 | spider | SPIDER | NavalhaParts |
| navalote | Navalote | hoglin × axolotl | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| nectar | Néctar | camel × bee | 1/2/3 | bee | BEE | HeritageShape |
| nenufar | Nenúfar | panda × frog | 1/2/3 | panda | PANDA | HeritageShape |
| nevada | Nevada | polar_bear × allay | 2/2/3 | bat | BAT | HeritageShape |
| nevado | Nevado | polar_bear × cat | 1/2/3 | polar_bear | BEAR | HeritageShape |
| nevasca | Nevasca | spider × polar_bear | 1/2/3 | spider | SPIDER | NevascaParts |
| nevastro | Nevastro | iron_golem × snow_golem | 2/3/5 | iron_golem | CROWN | RelicModels |
| neveiro | Neveiro | polar_bear × wolf | 1/2/3 | polar_bear | BEAR | HeritageShape |
| nevoa | Névoa | bee × bat | 1/2/3 | bee | BEE | HeritageShape |
| nevoeiro | Nevoeiro | polar_bear × donkey | 2/2/3 | horse | HORSE | HeritageShape |
| nimbo | Nimbo | sheep × allay | 1/2/3 | bat | BAT | HeritageShape |
| nival | Nival | polar_bear × ocelot | 1/2/3 | polar_bear | BEAR | HeritageShape |
| noctiluca | Noctiluca | bat × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| noitinha | Noitinha | cow × bat | 1/2/3 | bat | BAT | HeritageShape |
| noturno | Noturno | parrot × bat | 1/2/3 | parrot | PARROT | HeritageShape |
| novelo | Novelo | cow × sheep | 1/1/2 | cow | COW | NoveloParts |
| novemar | Novemar | sheep × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| novilha | Novilha | sheep × fox | 1/1/2 | sheep | SHEEP | HeritageShape |
| nuvem | Nuvem | sheep × frog | 1/1/2 | sheep | SHEEP | HeritageShape |
| oasis | Oásis | turtle × camel | 1/1/2 | turtle | TURTLE | OasisParts |
| oasis_verde | Oásis-verde | camel × frog | 1/2/3 | horse | HORSE | HeritageShape |
| obsidiana | Obsidiana | strider × armadillo | 1/1/2 | pig | PIG | HeritageShape |
| oitamar | Oitamar | spider × squid | 1/3/4 | dolphin | DOLPHIN | HeritageShape |
| oito_luzes | Oito-luzes | spider × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| olho_de_lua | Olho-de-lua | cat × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| onca_marinha | Onça-marinha | ocelot × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| ondinha | Ondinha | dolphin × rabbit | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| opalino | Opalino | pig × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| orelha_de_mar | Orelha-de-mar | rabbit × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| orelhudo | Orelhudo | camel × rabbit | 1/2/3 | horse | HORSE | HeritageShape |
| orquidea | Orquídea | spider × sniffer | 1/1/2 | spider | SPIDER | OrquideaParts |
| orvalho | Orvalho | sniffer × allay | 2/2/3 | bat | BAT | HeritageShape |
| outono | Outono | sniffer × fox | 2/2/3 | horse | HORSE | HeritageShape |
| pantano | Pântano | horse × frog | 1/2/3 | horse | HORSE | HeritageShape |
| pantera | Pantera | ocelot × bat | 1/2/3 | bat | BAT | HeritageShape |
| papalobo | Papalobo | wolf × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| paquinha | Paquinha | pig × camel | 1/1/2 | pig | PIG | PaquinhaParts |
| pavio | Pavio | spider × strider | 1/2/3 | spider | SPIDER | PavioParts |
| pedregulho | Pedregulho | goat × armadillo | 1/1/2 | goat | GOAT | HeritageShape |
| pedreira | Pedreira | ravager × donkey | 2/2/3 | horse | HORSE | HeritageShape |
| pegaso | Pégaso | horse × bee | 1/2/3 | bee | BEE | HeritageShape |
| pelucia | Pelúcia | spider × panda | 1/1/2 | spider | SPIDER | PeluciaParts |
| pelucio | Pelúcio | panda × rabbit | 1/2/3 | panda | PANDA | HeritageShape |
| penas | Penas | cat × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| penas_de_luz | Penas-de-luz | parrot × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| penedo | Penedo | fox × chicken | 1/1/2 | chicken | — | HeritageShape |
| penhasco | Penhasco | goat × wolf | 1/1/2 | goat | GOAT | HeritageShape |
| penugem | Penugem | sheep × chicken | 1/1/2 | sheep | SHEEP | HeritageShape |
| penumbra | Penumbra | bat × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| periquito | Periquito | rabbit × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| pesadelo | Pesadelo | horse × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| pico | Pico | goat × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| pimenta | Pimenta | panda × strider | 1/2/3 | panda | PANDA | PimentaParts |
| pingo | Pingo | pig × llama | 1/1/2 | pig | PIG | HeritageShape |
| pingo_rosa | Pingo-rosa | rabbit × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| pintado | Pintado | pig × mooshroom | 1/1/2 | pig | PIG | PintadoParts |
| pintalote | Pintalote | ocelot × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| pintaluz | Pintaluz | ocelot × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| pintarroxa | Pintarroxa | mooshroom × ocelot | 1/1/2 | cow | COW | HeritageShape |
| pintas | Pintas | cow × fox | 1/1/2 | cow | COW | HeritageShape |
| pirilampo | Pirilampo | frog × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| pirueta | Pirueta | goat × rabbit | 1/1/2 | goat | GOAT | HeritageShape |
| plantula | Plântula | sniffer × chicken | 2/2/3 | horse | HORSE | HeritageShape |
| pluma | Pluma | sheep × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| pluma_de_sal | Pluma-de-sal | axolotl × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| plumagem | Plumagem | chicken × ocelot | 1/1/2 | chicken | — | HeritageShape |
| plumagua | Plumágua | parrot × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| polen | Pólen | sniffer × bee | 2/2/3 | bee | BEE | HeritageShape |
| pompete | Pompete | sheep × rabbit | 1/1/2 | sheep | SHEEP | HeritageShape |
| pompom | Pompom | pig × sheep | 1/1/2 | pig | PIG | PompomParts |
| porcini | Porcini | mooshroom × hoglin | 1/2/3 | mooshroom | MOOSHROOM | PorciniParts |
| porcolote | Porcolote | pig × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| potro_dagua | Potro-dágua | horse × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| presa | Presa | hoglin × wolf | 2/2/3 | pig | PIG | HeritageShape |
| presa_luz | Presa-luz | hoglin × glow_squid | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| presamar | Presamar | hoglin × squid | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| primavera | Primavera | sniffer × parrot | 2/2/3 | parrot | PARROT | HeritageShape |
| propolis | Própolis | bee × llama | 1/2/3 | bee | BEE | HeritageShape |
| pulinho | Pulinho | rabbit × ocelot | 1/1/2 | rabbit | — | HeritageShape |
| quebranta | Quebranta | ravager × hoglin | 2/2/3 | ravager | RAVAGER | QuebrantaParts |
| queixada | Queixada | pig × hoglin | 1/2/3 | pig | PIG | QueixadaParts |
| queixudo | Queixudo | hoglin × donkey | 2/2/3 | horse | HORSE | HeritageShape |
| quelina | Quelina | goat × turtle | 1/1/2 | goat | GOAT | QuelinaParts |
| quelino | Quelino | turtle × cat | 1/1/2 | turtle | TURTLE | HeritageShape |
| quilha | Quilha | dolphin × ravager | 2/2/3 | dolphin | DOLPHIN | QuilhaParts |
| raizeiro | Raizeiro | sniffer × donkey | 2/2/3 | horse | HORSE | HeritageShape |
| rapintada | Rapintada | fox × ocelot | 1/1/2 | ocelot | — | HeritageShape |
| rapomar | Rapomar | dolphin × fox | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| raposepia | Raposépia | fox × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| rasgamar | Rasgamar | dolphin × hoglin | 3/4/5 | dolphin | ABYSS | MarineModels · prismarine_crystals |
| rebentacao | Rebentação | ravager × axolotl | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| rebite | Rebite | dolphin × iron_golem | 1/2/3 | dolphin | DOLPHIN | RebiteParts |
| rebiteiro | Rebiteiro | iron_golem × rabbit | 2/2/3 | ravager | RAVAGER | HeritageShape |
| recife_luz | Recife-luz | sniffer × glow_squid | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| redoma | Redoma | turtle × armadillo | 1/1/2 | turtle | TURTLE | HeritageShape |
| relampago | Relâmpago | ravager × glow_squid | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| rendinha | Rendinha | spider × rabbit | 1/2/3 | spider | SPIDER | HeritageShape |
| reservatorio | Reservatório | camel × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| ressonancia | Ressonância | iron_golem × bat | 2/2/3 | bat | BAT | HeritageShape |
| ressonante | Ressonante | cave_spider × allay | 2/2/3 | spider | SPIDER | HeritageShape |
| rochedo | Rochedo | ravager × goat | 2/2/3 | ravager | RAVAGER | RochedoParts |
| rolinho | Rolinho | armadillo × frog | 1/1/2 | frog | — | HeritageShape |
| ronrom_de_mar | Ronrom-de-mar | cat × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| ronromar | Ronromar | dolphin × cat | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| rosado | Rosado | pig × cat | 1/1/2 | pig | PIG | HeritageShape |
| roseta | Roseta | pig × ocelot | 1/1/2 | pig | PIG | HeritageShape |
| rosnado | Rosnado | pig × wolf | 1/1/2 | pig | PIG | HeritageShape |
| rosquinha | Rosquinha | pig × rabbit | 1/1/2 | pig | PIG | HeritageShape |
| ruao | Ruão | horse × mooshroom | 1/1/2 | horse | HORSE | RuaoParts |
| rubiguelra | Rubiguelra | fox × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| rubiluz | Rubiluz | mooshroom × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| rubrombo | Rubrombo | ravager × mooshroom | 2/2/3 | ravager | RAVAGER | RubromboParts |
| ruina | Ruína | ravager × ocelot | 2/2/3 | ravager | RAVAGER | HeritageShape |
| ruiva | Ruiva | fox × llama | 1/1/2 | llama | LLAMA | HeritageShape |
| rupi | Rupi | goat × fox | 1/1/2 | goat | GOAT | HeritageShape |
| ruptura | Ruptura | ravager × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| saara | Saara | camel × ocelot | 1/2/3 | horse | HORSE | HeritageShape |
| saltador | Saltador | cow × rabbit | 1/1/2 | cow | COW | HeritageShape |
| saltito | Saltito | rabbit × chicken | 1/1/2 | rabbit | — | HeritageShape |
| salto | Salto | goat × frog | 1/1/2 | goat | GOAT | HeritageShape |
| samambaia | Samambaia | horse × sniffer | 1/2/3 | horse | HORSE | SamambaiaParts |
| sapomelo | Sapomelo | mooshroom × frog | 1/1/2 | cow | COW | HeritageShape |
| sapotinta | Sapotinta | frog × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| sargaco | Sargaço | dolphin × sniffer | 1/2/3 | dolphin | DOLPHIN | SargacoParts |
| seda | Seda | spider × fox | 1/2/3 | spider | SPIDER | HeritageShape |
| selva | Selva | sniffer × ocelot | 2/2/3 | horse | HORSE | HeritageShape |
| semente | Semente | sniffer × armadillo | 2/2/3 | horse | HORSE | HeritageShape |
| sentinela | Sentinela | iron_golem × wolf | 2/2/3 | ravager | RAVAGER | HeritageShape |
| serenata | Serenata | cat × allay | 1/2/3 | bat | BAT | HeritageShape |
| serraguelra | Serraguelra | goat × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| serrilha | Serrilha | llama × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| sino | Sino | cow × iron_golem | 1/2/3 | cow | COW | SinoParts |
| sino_de_vento | Sino-de-vento | cow × allay | 1/2/3 | bat | BAT | HeritageShape |
| sirilume | Sirilume | wolf × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| solarca | Solarca | horse × cow | 2/3/4 | horse | HORSE | SolarcaParts |
| sombra | Sombra | sniffer × bat | 2/2/3 | bat | BAT | HeritageShape |
| sonar | Sonar | dolphin × bat | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| soneca | Soneca | cat × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| sonolote | Sonolote | bat × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| sucata | Sucata | iron_golem × frog | 2/2/3 | ravager | RAVAGER | HeritageShape |
| suri | Suri | llama × ocelot | 1/1/2 | llama | LLAMA | HeritageShape |
| suspiro | Suspiro | mooshroom × sheep | 1/1/2 | mooshroom | MOOSHROOM | SuspiroParts |
| sussurro | Sussurro | bat × allay | 1/2/3 | bat | BAT | HeritageShape |
| tamara | Tâmara | mooshroom × camel | 1/1/2 | mooshroom | MOOSHROOM | TamaraParts |
| tarantula | Tarântula | spider × frog | 1/2/3 | spider | SPIDER | HeritageShape |
| tasco | Tasco | sheep × hoglin | 1/2/3 | sheep | SHEEP | TascoParts |
| tatuara | Tatuara | armadillo × ocelot | 1/1/2 | armadillo | — | HeritageShape |
| tatui | Tatuí | cow × armadillo | 1/1/2 | cow | COW | HeritageShape |
| tecela | Tecelã | spider × cave_spider | 2/2/3 | spider | SPIDER | HeritageShape |
| tecelao | Tecelão | spider × chicken | 1/2/3 | spider | SPIDER | HeritageShape |
| tecelao_pardo | Tecelão-pardo | cave_spider × donkey | 2/2/3 | spider | SPIDER | HeritageShape |
| teialobo | Teialobo | spider × wolf | 1/2/3 | spider | SPIDER | HeritageShape |
| tenaz | Tenaz | spider × ravager | 2/2/3 | spider | SPIDER | TenazParts |
| terrario | Terrário | sniffer × turtle | 1/2/3 | sniffer | SNIFFER | TerrarioParts |
| terror | Terror | ravager × bat | 2/2/3 | bat | BAT | HeritageShape |
| tinteiro | Tinteiro | pig × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| toninha | Toninha | dolphin × panda | 1/2/3 | dolphin | DOLPHIN | ToninhaParts |
| torresmim | Torresmim | pig × chicken | 1/1/2 | pig | PIG | HeritageShape |
| torresminho | Torresminho | pig × strider | 1/2/3 | pig | PIG | TorresminhoParts |
| torresmo | Torresmo | pig × goat | 1/1/2 | pig | PIG | TorresmoParts |
| trampolim | Trampolim | rabbit × frog | 1/1/2 | frog | — | HeritageShape |
| tranqueira | Tranqueira | pig × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| travesso | Travesso | cat × fox | 1/1/2 | cat | — | HeritageShape |
| tremor | Tremor | ravager × rabbit | 2/2/3 | ravager | RAVAGER | HeritageShape |
| tridente | Tridente | goat × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| tronco | Tronco | sniffer × ravager | 2/2/3 | sniffer | SNIFFER | TroncoParts |
| tropeiro | Tropeiro | iron_golem × donkey | 2/2/3 | horse | HORSE | HeritageShape |
| trotadora | Trotadora | spider × horse | 1/1/2 | spider | SPIDER | TrotadoraParts |
| trote | Trote | horse × fox | 1/2/3 | horse | HORSE | HeritageShape |
| trovao | Trovão | horse × ravager | 2/2/3 | horse | HORSE | TrovaoParts |
| trovim | Trovim | ravager × bee | 2/2/3 | bee | BEE | HeritageShape |
| trufa | Trufa | panda × armadillo | 1/2/3 | panda | PANDA | HeritageShape |
| trufao | Trufão | sniffer × pig | 1/1/2 | sniffer | SNIFFER | TrufaoParts |
| trufinha | Trufinha | spider × pig | 1/1/2 | spider | SPIDER | TrufinhaParts |
| tucamar | Tucamar | parrot × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| tucano | Tucano | camel × parrot | 1/2/3 | parrot | PARROT | HeritageShape |
| turfeiro | Turfeiro | sniffer × axolotl | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| uivador | Uivador | wolf × chicken | 1/1/2 | chicken | — | HeritageShape |
| uivamar | Uivamar | dolphin × wolf | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| uivento | Uivento | wolf × allay | 1/2/3 | bat | BAT | HeritageShape |
| uivo_azul | Uivo-azul | wolf × squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| ursabrasa | Ursabrasa | polar_bear × hoglin | 1/2/3 | polar_bear | BEAR | UrsabrasaParts |
| urucum | Urucum | sniffer × strider | 1/2/3 | sniffer | SNIFFER | UrucumParts |
| vampiro | Vampiro | hoglin × bat | 2/2/3 | bat | BAT | HeritageShape |
| velo | Velo | rabbit × llama | 1/1/2 | llama | LLAMA | HeritageShape |
| veludo | Veludo | horse × sheep | 1/1/2 | horse | HORSE | VeludoParts |
| veludo_pardo | Veludo-pardo | sheep × donkey | 1/2/3 | horse | HORSE | HeritageShape |
| veludoz | Veludoz | sheep × ocelot | 1/1/2 | sheep | SHEEP | HeritageShape |
| vespa | Vespa | spider × bee | 1/2/3 | spider | SPIDER | HeritageShape |
| vesper | Vesper | rabbit × bat | 1/2/3 | bat | BAT | HeritageShape |
| veu_de_gruta | Véu-de-gruta | cave_spider × axolotl | 2/2/3 | dolphin | DOLPHIN | HeritageShape |
| veu_lunar | Véu-lunar | llama × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| vigilia | Vigília | horse × zombie_horse | 2/3/5 | horse | HORSE | RelicModels |
| vitoria | Vitória | sniffer × frog | 2/2/3 | horse | HORSE | HeritageShape |
| vitral | Vitral | bee × glow_squid | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| viuva | Viúva | spider × bat | 1/2/3 | spider | SPIDER | HeritageShape |
| vulcao | Vulcão | strider × chicken | 1/1/2 | pig | PIG | HeritageShape |
| vulpaluz | Vulpaluz | fox × allay | 1/2/3 | bat | BAT | HeritageShape |
| vulpes | Vulpes | camel × fox | 1/2/3 | horse | HORSE | HeritageShape |
| xadrez | Xadrez | panda × cat | 1/2/3 | panda | PANDA | HeritageShape |
| xampim | Xampim | mooshroom × rabbit | 1/1/2 | cow | COW | HeritageShape |
| yin | Yin | panda × ocelot | 1/2/3 | panda | PANDA | HeritageShape |
| zangao | Zangão | cow × hoglin | 1/2/3 | cow | COW | ZangaoParts |
| zefiro | Zéfiro | horse × allay | 1/2/3 | bat | BAT | HeritageShape |
| zinabre | Zinabre | mooshroom × iron_golem | 1/2/3 | mooshroom | MOOSHROOM | ZinabreParts |
| zorra | Zorra | ravager × fox | 2/2/3 | ravager | RAVAGER | HeritageShape |
| zumbido | Zumbido | cat × bee | 1/2/3 | bee | BEE | HeritageShape |
| zumbranquia | Zumbrânquia | bee × axolotl | 1/2/3 | dolphin | DOLPHIN | HeritageShape |
| zunido | Zunido | bee × allay | 1/2/3 | bee | BEE | HeritageShape |

### 15.1 · Cobertura por perfil

| RideForm | Formas | Maior velocidade de subida | Maior velocidade de descida |
|---|---|---|---|
| ABYSS | 4 | 0.443 bloco/tick | 0.385 bloco/tick |
| BAT | 51 | 0.337 bloco/tick | 0.366 bloco/tick |
| BEAR | 20 | 0.276 bloco/tick | 0.359 bloco/tick |
| BEE | 27 | 0.190 bloco/tick | 0.207 bloco/tick |
| BOAR | 2 | 0.185 bloco/tick | 0.233 bloco/tick |
| CABIN | 1 | 0.131 bloco/tick | 0.367 bloco/tick |
| CAMEL | 3 | 0.211 bloco/tick | 0.285 bloco/tick |
| COW | 27 | 0.191 bloco/tick | 0.238 bloco/tick |
| CROWN | 1 | 0.363 bloco/tick | 0.364 bloco/tick |
| DOLPHIN | 130 | 0.210 bloco/tick | 0.238 bloco/tick |
| GOAT | 17 | 0.196 bloco/tick | 0.238 bloco/tick |
| HORSE | 64 | 0.255 bloco/tick | 0.326 bloco/tick |
| ICE | 1 | 0.138 bloco/tick | 0.169 bloco/tick |
| LLAMA | 8 | 0.204 bloco/tick | 0.268 bloco/tick |
| MOOSHROOM | 5 | 0.174 bloco/tick | 0.215 bloco/tick |
| PALM | 1 | 0.310 bloco/tick | 0.226 bloco/tick |
| PANDA | 18 | 0.165 bloco/tick | 0.202 bloco/tick |
| PARROT | 28 | 0.337 bloco/tick | 0.366 bloco/tick |
| PIG | 35 | 0.152 bloco/tick | 0.299 bloco/tick |
| RAVAGER | 30 | 0.218 bloco/tick | 0.261 bloco/tick |
| SHEEP | 13 | 0.211 bloco/tick | 0.271 bloco/tick |
| SHELL | 1 | 0.219 bloco/tick | 0.223 bloco/tick |
| SNIFFER | 12 | 0.174 bloco/tick | 0.220 bloco/tick |
| SPIDER | 59 | 0.210 bloco/tick | 0.254 bloco/tick |
| STRIDER | 1 | 0.236 bloco/tick | 0.277 bloco/tick |
| TURTLE | 16 | 0.168 bloco/tick | 0.191 bloco/tick |

Estas velocidades aproximam a derivada da trajetória geométrica. Não são FPS ou velocidade de deslocamento da criatura. Na segunda passagem o piso rejeitou dez híbridos de tartaruga. A correção elevou o apoio mínimo e a almofada. As dezesseis formas de base turtle foram reavaliadas. Para as capturas ausentes na primeira rodada pós-ajuste foram repetidos Brasino, Domino e Jardim. A filmagem em tempo normal conferiu a entrada e saída de Nautilarca, Solarca, Alvorada, Esporinha, Lagoa, Cristal, Nevastro, Morte, Lebranha e Cacharonte. Esporinha permaneceu no lugar durante o trecho de deslocamento. Não se verificou o voo sustentado nesse caso.

## 16 · Arquivos Java e símbolos

Abra o caminho usando a raiz indicada em cada subseção. O resumo aproveita o primeiro comentário de classe quando disponível. Os símbolos são pontos de busca extraídos do código, sem promessa de API pública. Arquivos de peças são listados separadamente. Em mudanças de versão use os nomes, pois a linha pode mudar.

### src/main/java/dev/wildbonds/api

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [ProfileRegistry.java](src/main/java/dev/wildbonds/api/ProfileRegistry.java) | ProfileRegistry | profiles, checksum |
| [SpeciesProfile.java](src/main/java/dev/wildbonds/api/SpeciesProfile.java) | Metadados de planejamento. Nenhum campo concede capacidades de jogo. | status, translationKey |

### src/main/java/dev/wildbonds/core

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [Diagnostics.java](src/main/java/dev/wildbonds/core/Diagnostics.java) | Configuração restritiva. Ausência de arquivo não exige gravar nada no servidor. | load |
| [WildBonds.java](src/main/java/dev/wildbonds/core/WildBonds.java) | WildBonds | storage, onInitialize |

### src/main/java/dev/wildbonds/mixin

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [Amphibious.java](src/main/java/dev/wildbonds/mixin/Amphibious.java) | Mixin em DolphinEntity → tick | wildbonds$adapted, wildbonds$sample |
| [AttackGuard.java](src/main/java/dev/wildbonds/mixin/AttackGuard.java) | Mixin em LivingEntity → damage, takeKnockback, travel, canTarget(Lnet/minecraft/entity/LivingEntity;)Z | wildbonds$shield, wildbonds$anchor, wildbonds$traction, wildbonds$protect |
| [BoarGuard.java](src/main/java/dev/wildbonds/mixin/BoarGuard.java) | Mixin em {HoglinEntity,ZoglinEntity,RavagerEntity,IronGolemEntity} → tryAttack | wildbonds$cancel |
| [CropGuard.java](src/main/java/dev/wildbonds/mixin/CropGuard.java) | Mixin em CropBlock → onEntityCollision | wildbonds$crops |
| [FlightTravel.java](src/main/java/dev/wildbonds/mixin/FlightTravel.java) | Mixin em LivingEntity → tickMovement | wildbonds$fly |
| [GoatGuard.java](src/main/java/dev/wildbonds/mixin/GoatGuard.java) | Mixin em GoatEntity → mobTick | wildbonds$avoidRamming |
| [HorseArmorSlot.java](src/main/java/dev/wildbonds/mixin/HorseArmorSlot.java) | Mixin em HorseEntity → isHorseArmor | wildbonds$oneArmor |
| [HorseJump.java](src/main/java/dev/wildbonds/mixin/HorseJump.java) | Mixin em LivingEntity → tick, getPassengerRidingPos, onDismounted, getJumpVelocity(F)F | wildbonds$keepBearing, wildbonds$mountArc, wildbonds$landing, wildbonds$jump |
| [HuntLoot.java](src/main/java/dev/wildbonds/mixin/HuntLoot.java) | Mixin em LivingEntity → dropLoot | wildbonds$hunt |
| [LedgerCost.java](src/main/java/dev/wildbonds/mixin/LedgerCost.java) | Mixin em CraftingResultSlot → onTakeItem | wildbonds$pay |
| [LedgerTable.java](src/main/java/dev/wildbonds/mixin/LedgerTable.java) | Mixin em CrafterBlock → getCraftingRecipe | wildbonds$table |
| [MooshroomBond.java](src/main/java/dev/wildbonds/mixin/MooshroomBond.java) | Mixin em MooshroomEntity → sheared | wildbonds$keepBond |
| [MountTracking.java](src/main/java/dev/wildbonds/mixin/MountTracking.java) | Mixin em EntityTrackerEntry → tick | wildbonds$mountedInterval |
| [Offspring.java](src/main/java/dev/wildbonds/mixin/Offspring.java) | Mixin em AnimalEntity → breed(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/entity/passive/AnimalEntity;Lnet/minecraft/entity/passive/PassiveEntity;)V | wildbonds$inherit |
| [PilotInput.java](src/main/java/dev/wildbonds/mixin/PilotInput.java) | Mixin em ServerPlayerEntity → updateInput | wildbonds$passInput |
| [RavagerGuard.java](src/main/java/dev/wildbonds/mixin/RavagerGuard.java) | Mixin em RavagerEntity → tickMovement, knockBack(Lnet/minecraft/entity/Entity;)V | wildbonds$leaves, wildbonds$allies |
| [RiddenMob.java](src/main/java/dev/wildbonds/mixin/RiddenMob.java) | Mixin em MobEntity → checkDespawn, tickNewAi | wildbonds$recovering, wildbonds$steer |
| [SafeExit.java](src/main/java/dev/wildbonds/mixin/SafeExit.java) | Mixin em PlayerEntity → shouldDismount | wildbonds$room |
| [SeatSpace.java](src/main/java/dev/wildbonds/mixin/SeatSpace.java) | Mixin em Entity → move, getPassengerAttachmentPos(Lnet/minecraft/entity/Entity;Lnet/minecraft/entity/EntityDimensions;F)Lnet/minecraft/util/math/Vec3d;, adjustMovementForCollisions(Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;, getEyePos, updateSubmergedInWaterState, getCameraPosVec, shouldDismountUnderwater, removePassenger, updatePassengerForDismount | wildbonds$steady, wildbonds$seat, wildbonds$stepHeight, wildbonds$stepFromWater, wildbonds$clearance, wildbonds$eyes, wildbonds$breathY, wildbonds$breathX, wildbonds$breathZ, wildbonds$cameraOrigin, wildbonds$swimmingPilot, wildbonds$release, wildbonds$exit |
| [SheepWool.java](src/main/java/dev/wildbonds/mixin/SheepWool.java) | Mixin em SheepEntity → sheared | wildbonds$wool |
| [SpiderGround.java](src/main/java/dev/wildbonds/mixin/SpiderGround.java) | Mixin em SpiderEntity → tick, isClimbing | wildbonds$sample, wildbonds$manualControl |
| [Stirrup.java](src/main/java/dev/wildbonds/mixin/Stirrup.java) | Mixin em AbstractHorseEntity → tickControlled | wildbonds$firstTurn, wildbonds$steady |
| [TargetGuard.java](src/main/java/dev/wildbonds/mixin/TargetGuard.java) | Mixin em MobEntity → setTarget | wildbonds$protect |
| [TravelSpeed.java](src/main/java/dev/wildbonds/mixin/TravelSpeed.java) | Mixin em {AbstractHorseEntity,StriderEntity} → getSaddledSpeed | wildbonds$pace |

### src/main/java/dev/wildbonds/mount

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [BackSupport.java](src/main/java/dev/wildbonds/mount/BackSupport.java) | Shared construction measurements. The rider attachment sits below the rendered hip. | BackSupport, frame, level, halfWidth |
| [DolphinPose.java](src/main/java/dev/wildbonds/mount/DolphinPose.java) | Eixos locais da sela. +Z aponta para o focinho, +Y para o piloto, +X para a esquerda. | DolphinPose, register, level, forward, up, yaw, component, pack, unpack, publish, clear, predict, release, at, breachPitch, neck, pivot, riderPivot, perchShift, eyeOffset, envelope, fits |
| [EpicTiming.java](src/main/java/dev/wildbonds/mount/EpicTiming.java) | World ticks from a server-accepted action. No accumulated frame deltas. | EpicTiming, impact, ease, pulse, window, turns |
| [FrostFrame.java](src/main/java/dev/wildbonds/mount/FrostFrame.java) | Local coordinates in sixteenths, Y up, snout toward -Z. Both sides use the same beat. | is, ease, at, read, seatY, seatZ, feet, clearance |
| [GroundSeat.java](src/main/java/dev/wildbonds/mount/GroundSeat.java) | Altura do couro em fração da altura real, velocidade base e impulso vertical. | anchor, forType, swims, fits, ready |
| [HarvestPose.java](src/main/java/dev/wildbonds/mount/HarvestPose.java) | O primeiro assento de um camelo e a sela de um porco também podem ser usados sem vínculo. | blows, sync, required, heavy, register, of, pilot, leave, controls |
| [HeritageFrame.java](src/main/java/dev/wildbonds/mount/HeritageFrame.java) | Shared proportions in mesh pixels, also used by the offline mesh exporter. | has, HeritageFrame, meshScale, cushion |
| [RideForm.java](src/main/java/dev/wildbonds/mount/RideForm.java) | Physical saddle profiles, independent of a hybrid's coat and of its controls. | wings, aquatic, bench, low, of, palm, snowHand, sliding, pull, path |
| [RidingSpace.java](src/main/java/dev/wildbonds/mount/RidingSpace.java) | O mesmo ponto de encaixe é usado na renderização, entrada e verificação de teto. | RidingSpace, cockpit, anchor, riderBox, loaded, fits, clip, touchesLava, exit |
| [SeatDefinition.java](src/main/java/dev/wildbonds/mount/SeatDefinition.java) | Coordenadas locais do couro em blocos. A escala é aplicada uma única vez. | anchor |
| [SpiderClimb.java](src/main/java/dev/wildbonds/mount/SpiderClimb.java) | Sessão transitória de uma única aranha com piloto validado pelo servidor. | seeking, seekFloor, descend, submerge, update, tangentAim, surfaceMotion, followAim, signedTurn, ceiling, routeClear, onRoof, launch, intercept, catchRoof, touching, catchWall, startDescent, descendLip, floorBelow, center, supported, contact, distanceToEdge, turnCorner, canCross, crossLip, returnToGround, pose, rotate, room, clear, canUnroll, drop, canStand, hold, steer, unwind, release |
| [SpiderSilk.java](src/main/java/dev/wildbonds/mount/SpiderSilk.java) | O servidor guarda o comprimento e a velocidade. Apenas o ponto fixo é necessário para desenhar o fio. | SpiderSilk, register, anchor, attached, clear, harness, solid, cast, attach, tick, swing, catchSurface |
| [Steering.java](src/main/java/dev/wildbonds/mount/Steering.java) | Uma sessão por ocupação. O pacote nativo não inclui posição ou velocidade do veículo. | sample, fresh, advance, takePress, takeJump, jumpHeld, side, forward |
| [WallPose.java](src/main/java/dev/wildbonds/mount/WallPose.java) | Ângulo da face em torno de Y e inclinação da aranha, com seis passos por quarto de volta. | ceilingHeight, WallPose, register, of, turned, surface, supports, height, get, publish, clear, pivot, point, lift, seat, eyeOffset, envelope, History, flat, sample, history, eyeOffsetAt |

### src/main/java/dev/wildbonds/network

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [Cockpit.java](src/main/java/dev/wildbonds/network/Cockpit.java) | O piloto recebe a origem da animação e uma única leitura por varredura. | Cockpit |
| [DiveInput.java](src/main/java/dev/wildbonds/network/DiveInput.java) | Intenção de mergulho ou de descida pelo fio. O servidor resolve montaria, posição e velocidade. | getId |
| [DolphinInput.java](src/main/java/dev/wildbonds/network/DolphinInput.java) | Um sentido de nado, sem coordenadas, velocidade ou autorização para mover. | getId |
| [FlightInput.java](src/main/java/dev/wildbonds/network/FlightInput.java) | FlightInput | getId, register |
| [GuideCard.java](src/main/java/dev/wildbonds/network/GuideCard.java) | GuideCard | getId |
| [Handbook.java](src/main/java/dev/wildbonds/network/Handbook.java) | O livro só solicita a leitura local. Nenhum tempo ou estado da criação muda ao ler. | getId, register |
| [Hello.java](src/main/java/dev/wildbonds/network/Hello.java) | Hello | getId, compatible |
| [ImpactFx.java](src/main/java/dev/wildbonds/network/ImpactFx.java) | Um aviso por golpe. Só o cliente produz a trajetória dos fragmentos. | getId, send, at |
| [MountAction.java](src/main/java/dev/wildbonds/network/MountAction.java) | Início do golpe e alvo já calculado no servidor. | getId, Gain, Mark |
| [SaddleInput.java](src/main/java/dev/wildbonds/network/SaddleInput.java) | SaddleInput | getId, register |
| [ShellScene.java](src/main/java/dev/wildbonds/network/ShellScene.java) | A câmera segue a viagem confirmada pelo servidor, sem antecipar a mudança de dimensão. | getId, send |
| [Whistle.java](src/main/java/dev/wildbonds/network/Whistle.java) | Whistle / Action / Request / Inspect / Preview / Row / Roster / Landing / Hidden | Whistle, Row |

### src/main/java/dev/wildbonds/persistence

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [AnimalCare.java](src/main/java/dev/wildbonds/persistence/AnimalCare.java) | AnimalCare / Furniture | add, register, bonus, amenities, parent, wool, harvest |
| [Approach.java](src/main/java/dev/wildbonds/persistence/Approach.java) | Uma única entrada para a interação. A mão vazia confirma ou inspeciona sem gastar itens. | gesture, isGift, habitat, eligible, inReach, interact, finish, feedback, reply |
| [Atlas.java](src/main/java/dev/wildbonds/persistence/Atlas.java) | Atlas / Query / Data | markCompanion, companion, key, Atlas, writeNbt, of, journal, details, event, remember, learned, learn, useItem, register, store, open, portrait |
| [AttachmentStorage.java](src/main/java/dev/wildbonds/persistence/AttachmentStorage.java) | AttachmentStorage | read |
| [BondCommands.java](src/main/java/dev/wildbonds/persistence/BondCommands.java) | BondCommands | register, list, inspect, detail, card, care |
| [BondGrowth.java](src/main/java/dev/wildbonds/persistence/BondGrowth.java) | Escala do vínculo. O atributo nativo sincroniza modelo, olhos, dimensões e passageiros. | BondGrowth, register, curve, factor, legacySize, fits, stage, extraReach, room, set, prepareSpawn, update, retry, label |
| [BondRecord.java](src/main/java/dev/wildbonds/persistence/BondRecord.java) | Identidade estável. A progressão é armazenada separadamente. |  |
| [BondRules.java](src/main/java/dev/wildbonds/persistence/BondRules.java) | Calibração do servidor. Os IDs e as restrições de segurança são fechados. | limitFor, Rule, parse, defaultsJson, load |
| [Bonds.java](src/main/java/dev/wildbonds/persistence/Bonds.java) | Registro e segurança das entidades. Operações somente na thread lógica do servidor. | Bonds, register, transferBond, species, nativeOwner, consistent, calm, protect, bonded, blocked, watch, unwatch, sample |
| [BondStorage.java](src/main/java/dev/wildbonds/persistence/BondStorage.java) | Sem setter público. | read |
| [Breeding.java](src/main/java/dev/wildbonds/persistence/Breeding.java) | Breeding / Offer / Meeting | Offer, unsafe, enough, guide, cancel, pauseGrazing, update, clear, hybrid, pairing, ready, prepare, inspect, summary, reservedName, offer, conceive, twins, tick |
| [BreedingPace.java](src/main/java/dev/wildbonds/persistence/BreedingPace.java) | Server choices are sampled when a new egg is conceived. Existing timers count down unchanged. | server, load, lay, hatch, ticks, days, rate, name, nameNew |
| [CompanionLife.java](src/main/java/dev/wildbonds/persistence/CompanionLife.java) | Small durable record per companion. Navigation targets and proximity never survive unloading. | CompanionLife, register, convert, memory, born, describe, favorite, award, linked, hearts, fed, interact, signal, distance, sample, calm, sleeping, parent, walk, shelter, idle, move |
| [CompanionOrders.java](src/main/java/dev/wildbonds/persistence/CompanionOrders.java) | Ordens individuais persistentes. O servidor resolve dono, mira, alcance e navegação. | CompanionOrders, Order, Nearby, lastStrike, strike, melee, recognizes, posture, courtship, guidePair, chasing, restSupport, interruptRest, animate, register, track, followsOwner, distant, transfer, owned, available, aquatic, canCome, loaded, aimed, visibleTarget, message, preview, run, release, free, route, protect, rescue, nearby, reset, assign, roster, row, arrivalRange, recalling, tick, canBask, waitHere, threat, nearestThreat, validThreat |
| [Courtship.java](src/main/java/dev/wildbonds/persistence/Courtship.java) | Conduz os próprios adultos. O movimento continua sujeito à colisão e à gravidade do jogo. | Courtship, heart, front, reach, wing, clear, backstep, widePair, tight, near, glide, straight, turnAside, guide |
| [Family.java](src/main/java/dev/wildbonds/persistence/Family.java) | Os relógios pertencem à entidade. O cliente recebe só a pose e as marcas. | pose, natural, young, hold, female, sex, normal, sync, register, rulesEnabled, carrying, tell, full, nativeBond, bond, transfer |
| [Farmstead.java](src/main/java/dev/wildbonds/persistence/Farmstead.java) | Farmstead / Supply / Neighbors | satchel, ascend, register, hot, feed, nutrients, eat, gesture, tend, herd, Neighbors, group, clear |
| [FarmWork.java](src/main/java/dev/wildbonds/persistence/FarmWork.java) | FarmWork / Pending / State | Pending, reach, id, busy, type, say, valid, register, near, free, linked, begin, command, stop, transfer, plant, move, graze, done, hunting, fish, pickup, seek, room, deliver, tick |
| [FerrabrasCabin.java](src/main/java/dev/wildbonds/persistence/FerrabrasCabin.java) | FerrabrasCabin | FerrabrasCabin, register, behind, prompt, enter, linking, contacts, clear |
| [FieldCatalog.java](src/main/java/dev/wildbonds/persistence/FieldCatalog.java) | Uma única aba. O cliente filtra as pilhas, o servidor resolve a linhagem. | FieldCatalog, form, brood, register |
| [FieldEffects.java](src/main/java/dev/wildbonds/persistence/FieldEffects.java) | Single bursts at the action boundary. No per-animal tick or particle trail. | FieldEffects, birth, power |
| [FieldTips.java](src/main/java/dev/wildbonds/persistence/FieldTips.java) | FieldTips | register, show, once, replay |
| [FirstSteps.java](src/main/java/dev/wildbonds/persistence/FirstSteps.java) | A eclosão é a apresentação do filhote já registrado. Não há uma segunda entidade ou um segundo nascimento. | growing, time, of, register, begin, mature, beat |
| [Flight.java](src/main/java/dev/wildbonds/persistence/Flight.java) | Flight | accelerate, register, below, input, axis, note, release, destination, suitable, find, land, approaching, tick |
| [FlightGear.java](src/main/java/dev/wildbonds/persistence/FlightGear.java) | FlightGear | register, small, ready, size, drop, open |
| [FlightSkills.java](src/main/java/dev/wildbonds/persistence/FlightSkills.java) | FlightSkills | FlightSkills, use, pollinate |
| [Genome.java](src/main/java/dev/wildbonds/persistence/Genome.java) | Dezesseis pares de alelos. A ficha familiar fica apenas no servidor. | rarePalette, expanded, frame, applyFrame, sample, read, Genome, founder, cross, register, inherited, of, value, unit, copies, pigment, eye, inheritedHue, individualHue, albino, rarity, rarityName, hue, degrees, stature, label, ancestor, generation, conceive, hatch, breed, convert, archive, preview, row, card |
| [GlacierIce.java](src/main/java/dev/wildbonds/persistence/GlacierIce.java) | The original ground travels with the ice in the chunk. No transient global list or chunk tickets. | register, GlacierIce, appendProperties, scheduledTick, freeze, cover |
| [GreatFlightForm.java](src/main/java/dev/wildbonds/persistence/GreatFlightForm.java) | GreatFlightForm | GreatFlightForm, register, active, sunning, seatHeight, bask |
| [GroundForage.java](src/main/java/dev/wildbonds/persistence/GroundForage.java) | Passos de baixa altura para voadores com patas. Sem teleporte nem troca de navegador. | GroundForage, canWalk, available, safe, path, idle, follow, settle, step |
| [GroundMounts.java](src/main/java/dev/wildbonds/persistence/GroundMounts.java) | O servidor controla o inventário e o movimento. Os clientes recebem a sela e a orientação visual. | GroundMounts, key, init, saddled, loaded, take, onDeath, onConversion, gesture, interact, resume, begin, passage, align, approachFloor, approaching, leave, input, accelerate, flightInput, dive, orientDolphin, drive, swimDolphin, swimTurtle, keepPandaPartlySubmerged, active, constrain |
| [GrowthCurve.java](src/main/java/dev/wildbonds/persistence/GrowthCurve.java) | A escala física depende da linhagem. A progressão das habilidades continua em cinco etapas. | size, stage, label, format |
| [Harvest.java](src/main/java/dev/wildbonds/persistence/Harvest.java) | Uma ação deliberada por vez. Sem mineração genérica de blocos com dados ou inventários. | ore, collect, ready, plan, loaded, allowed, yieldRate, take, reachable, run, tap, effect, report, work, crop |
| [HarvestPlan.java](src/main/java/dev/wildbonds/persistence/HarvestPlan.java) | Mesma seleção de blocos no contorno e no servidor. A prévia nunca dispara eventos de quebra. | Cell, Cut, reach, ore, stone, loaded, breaks, breaksBlocks, crackPos, targeted, aim, stillAimed, select, start, passage, lateralCenter, excavate, mineable, tree, stillTree, field |
| [HybridEgg.java](src/main/java/dev/wildbonds/persistence/HybridEgg.java) | Os híbridos compartilham EntityType com os pais. Cada ovo tem seu próprio item para não tomar o lugar do ovo vanilla no mapa global de SpawnEggItem. | HybridEgg, cross, color, all, register, appendTooltip, useOnBlock, use, summon |
| [IronSpider.java](src/main/java/dev/wildbonds/persistence/IronSpider.java) | Variante de modelo persistente. O vínculo, a sela e o movimento continuam sendo da aranha. | IronSpider, register, is, mark |
| [LedgerRecipe.java](src/main/java/dev/wildbonds/persistence/LedgerRecipe.java) | A bancada tradicional testa a quantidade antes de liberar o resultado. | register, LedgerRecipe, cost, valid, matches, fits, craft, getSerializer |
| [Lineages.java](src/main/java/dev/wildbonds/persistence/Lineages.java) | A versão natural usa os mesmos controles e a mesma linhagem da épica. | Variant, variant, recipient, offspring, Diet, diet, ingredient, aquaticParent, Cross, expanded, cross, byId |
| [MarineEpic.java](src/main/java/dev/wildbonds/persistence/MarineEpic.java) | As ofertas escolhem um épico sem alterar o resultado normal da cruza. | of, byId, forOffering, choose, cost |
| [MetalDetector.java](src/main/java/dev/wildbonds/persistence/MetalDetector.java) | Sensor do chassis. Varre em lotes e nunca requisita o carregamento de uma região. | Offset, offsets, identify, tick |
| [MountArmor.java](src/main/java/dev/wildbonds/persistence/MountArmor.java) | O servidor conserva a peça inteira. Cada espécie sincroniza apenas o índice do metal. | forType, id, accepts, of, register, equipped, portrait, actual, apply, refresh, gesture, interact, release |
| [MountBenefits.java](src/main/java/dev/wildbonds/persistence/MountBenefits.java) | Os valores de coleta e recarga também alimentam a ficha do animal. | MountBenefits, units, cooldown, webTicks, webDelay, clawDelay, headbuttDelay, factor, describe, seconds |
| [MountCargo.java](src/main/java/dev/wildbonds/persistence/MountCargo.java) | MountCargo | MountCargo, register, of, capacity, level, collect, occupied, transfer, drop, open |
| [MountSkills.java](src/main/java/dev/wildbonds/persistence/MountSkills.java) | MountSkills / Pending | MountSkills, syncedClock, actionWait, flightWait, Pending, clearWork, impact, register, supported, valid, owns, pilot, message, use, attack, webbed, line, cancelWork, release, airborne, leaping, dash, passive, travelBonus, jumpBonus, wool, pasture, hunt |
| [MountStep.java](src/main/java/dev/wildbonds/persistence/MountStep.java) | The vehicle owns movement throughout. Ground, stirrup and seat are all in feet coordinates. | MountStep, steady, Request, seeking, exposed, nativeMount, supported, moving, of, on, gesture, ramp, advanceClock, phase, travel, down, high, across, feet, anchor, shape, clear, firm, water, supportedAt, sweep, warn, create, board, prepare, landing, exit, release, cancel, terminal, tick, register |
| [Mutation.java](src/main/java/dev/wildbonds/persistence/Mutation.java) | Forma visual atribuída pelo servidor. A entidade base conserva o comportamento dos pais escolhidos. | register, basic, byId, of, abissal, walking, adultScale, epicSize, mark |
| [NestPlan.java](src/main/java/dev/wildbonds/persistence/NestPlan.java) | Centro no nível do piso. A projeção nunca coloca blocos nem gera tickets de chunk. | NestPlan, register, center, use, cancel, useOnBlock, Cell, missing |
| [Nursery.java](src/main/java/dev/wildbonds/persistence/Nursery.java) | Nursery | register, water, safe, layingSpot, spawnEgg, occupied, nest, demo, pick, place, tick, small, size, birth, newborn, find, child, putDown, roomForAdult, grow |
| [Physique.java](src/main/java/dev/wildbonds/persistence/Physique.java) | Five loci. Alleles and experience are deliberately kept in separate vectors. | genes, pass, conceive, hatch, express, forecast, vector, rank, points, epic, learn, train, bonus, apply, resist, cooldown, sample, describe |
| [Powers.java](src/main/java/dev/wildbonds/persistence/Powers.java) | A recarga pertence ao animal. A execução só existe durante uma sessão válida de pilotagem. | key, clock, point, bearing, rollAge, age, sinceLaunch, splash, grips, breach, breachLift, braking, Powers, form, remaining, cooldown, overload, bursting, fist, winding, frostTime, huntTime, frenzy, pose, register, damage, front, depth, pace, basePace, snowy, special, input, target, launch, stop, tick, wantsSpace, animate, act, boost, finish, refund, hit, strike, steer, seaImpact, trample, enemy, foes, hurt, push, wave, effect, ring, particles |
| [PowerScale.java](src/main/java/dev/wildbonds/persistence/PowerScale.java) | PowerScale | at, cooldown, firstTick, radius, charge, duration |
| [Progress.java](src/main/java/dev/wildbonds/persistence/Progress.java) | Progress | care |
| [SafeRecall.java](src/main/java/dev/wildbonds/persistence/SafeRecall.java) | O servidor escolhe e revalida o ponto. A câmera do dono pode vetar a chegada. | Offer, cancel, offer, confirm, radius, safe |
| [Scent.java](src/main/java/dev/wildbonds/persistence/Scent.java) | Scent | sniff, debris |
| [SeaHunt.java](src/main/java/dev/wildbonds/persistence/SeaHunt.java) | Uma instância por uso. Soltar a montaria descarta a lista sem prender entidades. | consume, nearby, move, limited, center, orientation, Grip, grip, claw, occupied, squid, perpendicular, shark |
| [SharedRide.java](src/main/java/dev/wildbonds/persistence/SharedRide.java) | Reserva de uma viagem. A lista de passageiros nativa continua sendo a fonte de ocupação. | SharedRide, Invitation, init, guest, pilot, seat, owner, result, invite, swap, waiting, board, leave, brake |
| [ShellPortal.java](src/main/java/dev/wildbonds/persistence/ShellPortal.java) | A única chave fica no bloco enquanto o portal estiver colocado. | ShellPortal, register, createBlockEntity, bond, place, matches, tick, getOutlineShape, calcBlockBreakingDelta, onStateReplaced, randomDisplayTick |
| [ShellRooms.java](src/main/java/dev/wildbonds/persistence/ShellRooms.java) | O endereço segue o vínculo, nunca o nome da entidade. Os blocos ficam no save normal da dimensão. | Pull, load, writeNbt, center, request, begin, pull, workshop, ownsKey, bindCreative, drop, register, tell, enter, visit, leave, travel, landing, build |
| [SocialLife.java](src/main/java/dev/wildbonds/persistence/SocialLife.java) | SocialLife | trait, energy, describe, affection, pet, ally, sample, play, battle, hurt |
| [Talents.java](src/main/java/dev/wildbonds/persistence/Talents.java) | A linhagem vem da entidade, nunca do pacote enviado pelo piloto. | register, waitTicks, pace, Skill, get, radius, cooldown, stats, trait, buff, Talents, use, both, apply, push, parent, field |
| [Taming.java](src/main/java/dev/wildbonds/persistence/Taming.java) | Taming | offer, required, clear, unload, bag, drop, interact, tick, attract |
| [TestSpawns.java](src/main/java/dev/wildbonds/persistence/TestSpawns.java) | TestSpawns | command, spawn, error |
| [Training.java](src/main/java/dev/wildbonds/persistence/Training.java) | Preços da próxima sessão e intervalo até a seguinte, em ticks do servidor. | Training, portions, waitAfter |
| [Trust.java](src/main/java/dev/wildbonds/persistence/Trust.java) | Tempo em ticks do mundo. Só a amostragem de convivência aumenta o tempo ativo. | start, score, phase, calming, expired, canOffer, gift, visit, fail, Book |
| [WildField.java](src/main/java/dev/wildbonds/persistence/WildField.java) | WildField | WildField, cook, friendly, passive, available, pickup, gather, allowed, terrain, obstacles, clearPath, spring, echo |
| [WinterShot.java](src/main/java/dev/wildbonds/persistence/WinterShot.java) | Granizo com núcleo de aço. O servidor testa o segmento inteiro antes de avançar. | register, launch, fireAt, WinterShot, step |
| [WorldBondIndex.java](src/main/java/dev/wildbonds/persistence/WorldBondIndex.java) | Índice global, inclusive quando o chunk está descarregado. Não possui inventário. | Entry, of, load, writeNbt, insert, count, owned, free, matches, deceased, deceasedOwnedBy, reassign, create, update, convert |

### src/main/java/dev/wildbonds/profile

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [Baseline.java](src/main/java/dev/wildbonds/profile/Baseline.java) | Matriz independente dos datapacks, auditada com o Yarn 1.21.1. | Entry, read, Baseline |
| [Catalog.java](src/main/java/dev/wildbonds/profile/Catalog.java) | Catalog / Row | Row, inspect, compare, export |
| [ProfileReader.java](src/main/java/dev/wildbonds/profile/ProfileReader.java) | Esquema fechado. Rejeita também chaves repetidas e coerções como "1" para 1. | require, read, ProfileReader |
| [Profiles.java](src/main/java/dev/wildbonds/profile/Profiles.java) | Profiles | current, clear, getFabricId, reload |
| [ProfileSet.java](src/main/java/dev/wildbonds/profile/ProfileSet.java) | ProfileSet | ProfileSet, profiles, checksum |

### src/client/java/dev/wildbonds/client

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [ActionMotion.java](src/client/java/dev/wildbonds/client/ActionMotion.java) | Dois relógios por criatura. Uma mudança de câmera não repete o bocejo nem o ataque. | hitTick, swingSide, strike, cancel, fighting, tick, attackAge, window, sample |
| [AnatomyResolver.java](src/client/java/dev/wildbonds/client/AnatomyResolver.java) | Executado ao criar a trilha, nunca por junta ou por quadro. | AnatomyResolver, resolve |
| [AnimalGesture.java](src/client/java/dev/wildbonds/client/AnimalGesture.java) | Coreografia aditiva na pose já resolvida da espécie. Ângulos em graus e distâncias em pixels do modelo. A envoltória comum fecha com posição e velocidade nulas. | wave, pulse, move, rotate, head, reach, chest, ears, tail, paw, wings, arms, whiskers, fins, flippers, spider, swim, wakeUp, strike, special, perform |
| [AnimalRepertoire.java](src/client/java/dev/wildbonds/client/AnimalRepertoire.java) | Para cada anatomia, a primeira fila reage à chegada, ao alimento, à correria e à água. A segunda explora o ambiente. A terceira também pode acontecer em repouso profundo. O ritmo e o alcance variam com o peso e as proporções de cada espécie | of |
| [AnimalRoutine.java](src/client/java/dev/wildbonds/client/AnimalRoutine.java) | Uma decisão por tick. Os quadros intermediários apenas amostram o gesto já escolhido. | create, AnimalRoutine, cue, notice, choose, tick, sample, activity, draw, smooth |
| [AtlasScreen.java](src/client/java/dev/wildbonds/client/AtlasScreen.java) | AtlasScreen / Hot / Entry | lay, hatch, register, volume, open, Hot, Entry, epic, matches, locked, focusKin, exitKin, close, name, food, clean, AtlasScreen, shouldPause, renderBackground, init, hidden, filter, go, select, add, percent, where, describe, parent, skills, text, over, hit, button, flip, save, book, crossGuide, padlock, blueprint, diagram, sprig, miniature, renderAnimal, mystery, portrait, render, mouseClicked, mouseDragged, mouseScrolled |
| [BatClips.java](src/client/java/dev/wildbonds/client/BatClips.java) | BatClips | curve |
| [BatFlight.java](src/client/java/dev/wildbonds/client/BatFlight.java) | Fase contínua, amortecimento por tick e articulação distal atrasada. | matches, tick, sin, sample |
| [BearArmorLayer.java](src/client/java/dev/wildbonds/client/BearArmorLayer.java) | Os flancos acompanham o tronco mesmo quando o urso se ergue sobre as patas traseiras. | BearArmorLayer, register, align, render, spike, cover |
| [BearPlates.java](src/client/java/dev/wildbonds/client/BearPlates.java) | Gerado por scripts/bear_art.py em conjunto com os mapas de textura. | build |
| [BeeClips.java](src/client/java/dev/wildbonds/client/BeeClips.java) | BeeClips | curve |
| [BeeFlight.java](src/client/java/dev/wildbonds/client/BeeFlight.java) | BeeFlight | matches, tick, sin, sample |
| [BirthView.java](src/client/java/dev/wildbonds/client/BirthView.java) | Apenas o dono que estiver olhando de perto recebe a tomada de câmera. | register, ready, active, watch, arc, lift, where, camera, transform, shade |
| [BoardScreen.java](src/client/java/dev/wildbonds/client/BoardScreen.java) | A mesma leitura de ficha do Atlas em uma folha única, sem navegar pela biblioteca. | init, sound, lift, removed, pose, close, tick, select, add, mouseClicked, mouseScrolled, keyPressed, fontScale, print, field, button, meter, summary, frame, render, hands |
| [BreederBook.java](src/client/java/dev/wildbonds/client/BreederBook.java) | BreederBook | indexY, indexChapter, normalize, resultName, find, search, scrollResults, results, register, init, go, link, mouseClicked, mouseScrolled, keyPressed, renderBackground, render, fill, print, center, heading, text, note, over, item, art, egg, cow, heart, arrow, marinePage, drawPage, binding, animal, diets, crosses, tile, water, pickle, post, hay, landPlan, landSide, waterPlan, waterSide |
| [ChickenClips.java](src/client/java/dev/wildbonds/client/ChickenClips.java) | ChickenClips | curve |
| [ChickenMotion.java](src/client/java/dev/wildbonds/client/ChickenMotion.java) | Passada presa à fase da IK. A batida só ganha força quando perde o apoio. | matches, tick, sin, sample |
| [CoatPreview.java](src/client/java/dev/wildbonds/client/CoatPreview.java) | Paleta calculada uma vez por entidade, independente dos ModelParts compartilhados. | CoatPreview, forEntity, multiply, overlay, pigment, rotate, eye, filter, extremities, body, proportions, color |
| [CompanionAnimator.java](src/client/java/dev/wildbonds/client/CompanionAnimator.java) | Movimento aditivo sobre a pose nativa. Y cresce para baixo, o focinho aponta para -Z. | CompanionAnimator, apply, layer, anchorLegs, change, angle, animate, look, torso, Build, build, quadruped, biped, spider, air, dolphin, paddle, turtle, pet |
| [CompanionEyes.java](src/client/java/dev/wildbonds/client/CompanionEyes.java) | Pupilas sobre a área dos olhos originais dos companheiros adultos, em pixels do modelo. | Socket, draw, pixel |
| [CompanionList.java](src/client/java/dev/wildbonds/client/CompanionList.java) | CompanionList | label, rowHeight, top, init, page, shouldPause, renderBackground, line, render |
| [CompanionMotion.java](src/client/java/dev/wildbonds/client/CompanionMotion.java) | Uma linha do tempo por criatura. O número de renderizações de um quadro não altera a simulação. | courtship, pulse, pairPose, notice, register, CompanionMotion, busy, ground, terrain, strike, tick, gesture, read, tilt, current, rendered |
| [CompanionRig.java](src/client/java/dev/wildbonds/client/CompanionRig.java) | A ordem é sempre traseiras, dianteiras e, no farejador, o par do meio. | of, child, CompanionRig, follow |
| [CompanionWheel.java](src/client/java/dev/wildbonds/client/CompanionWheel.java) | CompanionWheel | preview, init, local, mouseClicked, bound, CompanionWheel, register, shouldPause, renderBackground, radius, selection, selected, confirm, keyReleased, mouseReleased, tick, render, band, vertex |
| [CornerEye.java](src/client/java/dev/wildbonds/client/CornerEye.java) | Uma única órbita por lado. As metades compartilham a aresta do focinho e o reflexo no canto. Nenhum plano gira para acompanhar a câmera. | CornerEye, render, patch |
| [CourierBags.java](src/client/java/dev/wildbonds/client/CourierBags.java) | CourierBags | build, draw |
| [CradleView.java](src/client/java/dev/wildbonds/client/CradleView.java) | Interpola a última posição no mundo até o colo. A montaria real pertence ao servidor. | CradleView, register, visible, scene, inHand, hidden, Hold, caress, stroke, bend, camera, crouch, hands |
| [CreativeShelf.java](src/client/java/dev/wildbonds/client/CreativeShelf.java) | Mesmas famílias da animação, inclusive nos híbridos cuja IA usa outro corpo. | CreativeShelf, family, category, emblem, index, filter |
| [DiveKey.java](src/client/java/dev/wildbonds/client/DiveKey.java) | DiveKey | register, held, label |
| [DolphinView.java](src/client/java/dev/wildbonds/client/DolphinView.java) | A atitude é acumulada nos eixos do próprio golfinho, inclusive ao cruzar a vertical. | DolphinView, register, release, active, tick, turn, moveMouse, apply, level, camera |
| [EdgeMetal.java](src/client/java/dev/wildbonds/client/EdgeMetal.java) | Frisos em baixo-relevo na própria face da placa. Nenhum cubo sobreposto. Usa os UVs da malha original e conserva os quatro vértices externos. | on, size, tone, point, vertex, color, texture, overlay, light, normal |
| [EpicCalves.java](src/client/java/dev/wildbonds/client/EpicCalves.java) | Mesmas malhas, pigmentos e UV durante a eclosão, o colo, o passeio e o crescimento. As raízes juvenis recebem a passada e o apoio já calculados pelo berçário. | draw, EpicCalves, at, pitch, show, face, support, legs, breath, foal, bear, ram, sniffer, water, spider, segment |
| [EpicFeet.java](src/client/java/dev/wildbonds/client/EpicFeet.java) | Terrain sampling for rigs with their own rigid segments. Values are in authored pixels. | support |
| [EpicPose.java](src/client/java/dev/wildbonds/client/EpicPose.java) | Local translations in pixels, Y down. Head is relative to the trunk. The saddle reads the same curves. | of, root |
| [EpicRider.java](src/client/java/dev/wildbonds/client/EpicRider.java) | EpicRider | EpicRider, whalePitch, standing, settle, ground, aquatic, pose |
| [FaceWindow.java](src/client/java/dev/wildbonds/client/FaceWindow.java) | Janela retangular visível de uma face. Em cada eixo da caixa que a cobre, a posição projetada é o + u s + v t. Uma faixa só sai se as duas pontas e todo o intervalo entre elas estiverem dentro do volume opaco. O resultado tem no máximo um q | reset, plane, empty, full, trim, trimAxis |
| [FamilyMotion.java](src/client/java/dev/wildbonds/client/FamilyMotion.java) | Uma trilha por animal, sem referências fortes a entidades ou ao mundo. | roof, ground, tick, valid, inspect, sample |
| [FamilyPlate.java](src/client/java/dev/wildbonds/client/FamilyPlate.java) | Retratos da página aberta. Não adiciona entidades ao mundo ou ao índice de vínculos. | art, stamp, Member, member, relative, center, face, fit, edge, fork, tile, draw |
| [FerrabrasHud.java](src/client/java/dev/wildbonds/client/FerrabrasHud.java) | A projeção é a mesma do mundo, inclusive com FOV dinâmico. Não altera o alvo nem a rotação. | contacts, register, clear, read, invite, tick, visible, color, draw, crt, mark, corners, sensor |
| [FerrabrasModel.java](src/client/java/dev/wildbonds/client/FerrabrasModel.java) | Mecanismos do Ferrabrás. As peças são imutáveis, cada junta usa o próprio sistema local. | inside, cockpit, move, pitch, yaw, roll, draw, braceOffset, forearm, finger, thumb, hands |
| [FerrabrasView.java](src/client/java/dev/wildbonds/client/FerrabrasView.java) | Só a câmera percorre a entrada. O passageiro já ocupa o encaixe validado pelo servidor. | FerrabrasView, register, blackout, reset, tick, piloting, time, outside, boarding, ease, View, camera, hands |
| [FieldGuide.java](src/client/java/dev/wildbonds/client/FieldGuide.java) | FieldGuide / Line | Line, word, register, shouldPause, line, section, init, move, mouseScrolled, renderBackground, render |
| [FieldTooltips.java](src/client/java/dev/wildbonds/client/FieldTooltips.java) | FieldTooltips | FieldTooltips, register |
| [FinBones.java](src/client/java/dev/wildbonds/client/FinBones.java) | Articulações terrestres com os mesmos recortes de textura das nadadeiras do Abissal. |  |
| [FittedArmor.java](src/client/java/dev/wildbonds/client/FittedArmor.java) | Encontra uma única vez o cubo do tórax. As placas seguem a cadeia original de juntas. | FittedArmor, relic, scan, render, tile |
| [FlierGestures.java](src/client/java/dev/wildbonds/client/FlierGestures.java) | Direção de gestos por indivíduo. Só o estado visual vive aqui. | ambient, start, tick, pose, blend, wave, pulse, bat, hawk, bee, allay |
| [FlierWalk.java](src/client/java/dev/wildbonds/client/FlierWalk.java) | Ciclo de solo em unidades da escultura (24 por altura do animal). | smooth, arc, advance, surface, sample, move, wing, curl, movement, support, foot |
| [FlightKeys.java](src/client/java/dev/wildbonds/client/FlightKeys.java) | FlightKeys | riding, yawKey, controls, register |
| [FlightMesh.java](src/client/java/dev/wildbonds/client/FlightMesh.java) | Geometria e UV geradas por scripts/flight_materials.py. | FlightMesh, bat, hawk, bee, allay, scale |
| [FlightSculpture.java](src/client/java/dev/wildbonds/client/FlightSculpture.java) | As juntas usam a referência da sela. As peças usam o sistema nativo de pixels do ModelPart. | draw |
| [FlyingChips.java](src/client/java/dev/wildbonds/client/FlyingChips.java) | Detritos locais. Sem entidades, colisão de jogo, alterações de bloco ou itens. | FlyingChips, register, clear, launch, tick, step, draw |
| [FrogClips.java](src/client/java/dev/wildbonds/client/FrogClips.java) | Camada aditiva. Distâncias em pixels do modelo adulto, rotações em radianos. | next, play, tick, done, sample, curve, finish |
| [FrogLeap.java](src/client/java/dev/wildbonds/client/FrogLeap.java) | Relógio de salto em ticks. A amostragem não avança a animação. | matches, tick, grip, planted, ease, soft, window, pulse, sample |
| [Gaze.java](src/client/java/dev/wildbonds/client/Gaze.java) | Sinais locais no espaço da cabeça. X positivo para a esquerda do animal, Y para baixo. | ease, blink, read |
| [GlacierModel.java](src/client/java/dev/wildbonds/client/GlacierModel.java) | Glaciarca only. The ordinary Montês still uses the quadruped renderer. | GlacierModel, adult, cub, paint, begin, rock, draw, face, vapor, grips, stand, follow |
| [GolemArmorLayer.java](src/client/java/dev/wildbonds/client/GolemArmorLayer.java) | A armadura acompanha os ossos já animados, inclusive durante os golpes de mineração. | GolemArmorLayer, register, render, spike, cover, arm |
| [GolemPlates.java](src/client/java/dev/wildbonds/client/GolemPlates.java) | Gerado por scripts/golem_art.py em conjunto com os mapas de textura. | build |
| [GreatFliers.java](src/client/java/dev/wildbonds/client/GreatFliers.java) | GreatFliers / Motion | texture, translate, x, y, z, sin, draw, leg, face |
| [GroundGait.java](src/client/java/dev/wildbonds/client/GroundGait.java) | Apoios em coordenadas do mundo, independentes da câmera e do FPS. | phase, power, sprint, influence, camera, supports, terrain, begin, smooth, sweep, Sole, shape, index, limb, bend, toeAngle, equipment, armor, model, renderLeg |
| [GroupClips.java](src/client/java/dev/wildbonds/client/GroupClips.java) | Partitura de ações compartilhada. A anatomia muda o encadeamento, alcance e tempo. | curve |
| [GroupStyle.java](src/client/java/dev/wildbonds/client/GroupStyle.java) | O grupo visual prevalece sobre a classe usada pela IA. | of, web, water, accent |
| [GrowthView.java](src/client/java/dev/wildbonds/client/GrowthView.java) | O tamanho físico já foi validado. O salto e a troca de silhueta afetam somente o desenho. | GrowthView, arc, lift, hiccup, relative, squash, transform, camera, head |
| [HarvestDisplay.java](src/client/java/dev/wildbonds/client/HarvestDisplay.java) | O contorno é local e respeita a profundidade. Só o recibo do servidor alimenta o resumo. | register, reset, tick, canRepeat, begin, contact, receive, kick, visible, hud, label, outline |
| [HarvestHands.java](src/client/java/dev/wildbonds/client/HarvestHands.java) | Usa a geometria e a textura ativas do animal, sem mover a câmera durante o golpe. | HarvestHands, draw, cube, render, piece |
| [HarvestMotion.java](src/client/java/dev/wildbonds/client/HarvestMotion.java) | A mesma batida anima o modelo externo e a parte vista pelo piloto. | view, inside, hit, cameraKick, Beat, smooth, pulse, beat, Parts, apply |
| [HerdArmorLayer.java](src/client/java/dev/wildbonds/client/HerdArmorLayer.java) | As placas são rígidas. Os ossos animados do modelo ativo fornecem o movimento. | Binding, HerdArmorLayer, plates, register, render, bind, child, quadruped, single |
| [HerdPlates.java](src/client/java/dev/wildbonds/client/HerdPlates.java) | Gerado por scripts/herd_art.py. | build, cow, mooshroom, panda, hoglin, spider, ravager, sniffer, sheep, goat, turtle, dolphin, horse, camel, pig, strider |
| [HeritageMesh.java](src/client/java/dev/wildbonds/client/HeritageMesh.java) | O adulto e o filhote compartilham o atlas, cada osso conserva seu próprio pivô. | membrane, atlas |
| [HeritagePose.java](src/client/java/dev/wildbonds/client/HeritagePose.java) | As malhas são imutáveis. Cada animal lê o relógio do jogo e a trilha de movimento que lhe pertence. | mesh, HeritagePose, sin, translate, rot, draw, adult, cub, paint, drawHull, head, face, beeWings, batWings, parrotWings, chickenWings, wings, paddle, fins, arms, tail, feet, wall |
| [HeritageShape.java](src/client/java/dev/wildbonds/client/HeritageShape.java) | Desenho dos dois estágios em unidades de modelo. O exportador usa a mesma ordem de UV do jogo. | releaseUV, Region, Spot, Piece, dye, box, reserve, fitted, rad, both, estuary, torso, mantle, head, limbs, tail, contours, kit |
| [HybridSurfaces.java](src/client/java/dev/wildbonds/client/HybridSurfaces.java) | Complementa o relevo fixo de superficies.py. A sela, as juntas e os olhos só têm um espaço comum depois de ModelPart aplicar a pose do quadro atual. Usado apenas durante o desenho síncrono dos cuboides de um único híbrido. | vertex, color, texture, overlay, light, normal |
| [IronSpiderModel.java](src/client/java/dev/wildbonds/client/IronSpiderModel.java) | Articulações do Aracnogolem. O modelo usa Y para baixo e a frente em -Z. | texture, material, part, spike, crown, amberEye, draw, segment |
| [Library.java](src/client/java/dev/wildbonds/client/Library.java) | Library | hint, ingredients, read, keys |
| [LimbMesh.java](src/client/java/dev/wildbonds/client/LimbMesh.java) | Secciona as faces existentes nos dois pivôs. A costura compartilha posições e UVs, sem uma segunda caixa, folga ou textura sobreposta. | points, bind, center, prepare, skin, clip |
| [MarineModels.java](src/client/java/dev/wildbonds/client/MarineModels.java) | Malhas estáticas por espécie, com transformação local por articulação. -Z é a frente. | Skin, create, MarineModels, draw, baby, part, glow, joint, wave, head, skull, paddle, tail, mosasaur, shark, whale, squid, mix, cradle, nautilus, gear |
| [MeshFinish.java](src/client/java/dev/wildbonds/client/MeshFinish.java) | Acabamento na criação da malha. Não altera pivôs, poses, dimensões de IK ou atlas. | MeshFinish, finish, sheets, visit, numbered, solid, Surface, conflicts |
| [MeshRelief.java](src/client/java/dev/wildbonds/client/MeshRelief.java) | Separa faces paralelas uma vez na montagem, no referencial de cada osso. | Plane, Fit, fit |
| [MotionStyle.java](src/client/java/dev/wildbonds/client/MotionStyle.java) | Medidas relativas ao esqueleto. Não alteram velocidade nem alcance da entidade. | ease, offset |
| [MountKeys.java](src/client/java/dev/wildbonds/client/MountKeys.java) | MountKeys | key, hintY, register, horse, display, riding, clear, send, draw |
| [MutationModels.java](src/client/java/dev/wildbonds/client/MutationModels.java) | Reaproveita a pose já calculada pelo renderizador da espécie. Nenhuma junta compartilhada é alterada. | Skin, naturalSkin, skin, MutationModels, horseArmor, replaceHorseArmor, part, glow, plate, body, pivot, plume, ears, face, supportedFoot, foot, signature, head, joint, customEquipment, draw, quadruped, feet, camel, furnace, ravager, dolphin, walkFins, sniffer, spider, pivotAbdomen, fists, charge |
| [NestOverlay.java](src/client/java/dev/wildbonds/client/NestOverlay.java) | NestOverlay | register, visible, render, box |
| [NurseryModels.java](src/client/java/dev/wildbonds/client/NurseryModels.java) | Silhuetas juvenis. A carapaça, barbatanas e patas se articulam em torno do tronco. | box, boxMesh, NurseryModels, block, joint, hatch, hearts, firstLook, shellTop, band, shellColor, egg, Coat, Litter, coat, mushroom, eye, tint, markings, spiderLens, foalEye, toes, listen, camelCoat, breathing, swimStroke, inheritedTuck, inheritedShell, tuck, support, fold, firstBroodCoat, inheritedColors, baby, juvenileContours, juvenileCheeks, hatchling, littleFurnace, calf, ridge, cradle, kisses, sparkles, showGrowth, draw, rest |
| [ParrotClips.java](src/client/java/dev/wildbonds/client/ParrotClips.java) | ParrotClips | curve |
| [ParrotFlight.java](src/client/java/dev/wildbonds/client/ParrotFlight.java) | Ciclo contínuo em ticks. O planeio depende da trajetória, não da câmera. | matches, tick, sin, sample |
| [PigmentLayer.java](src/client/java/dev/wildbonds/client/PigmentLayer.java) | Uma camada por textura original. A matiz viaja no vértice e não separa lotes por indivíduo. | PigmentLayer, register, skin |
| [RelicModels.java](src/client/java/dev/wildbonds/client/RelicModels.java) | RelicModels / Skin / Draw | Skin, matches, adult, cub, draw, sin, cos, positive, smooth, pulse, Draw |
| [RideBars.java](src/client/java/dev/wildbonds/client/RideBars.java) | RideBars | RideBars, replaces, draw, bar |
| [SaddleLayer.java](src/client/java/dev/wildbonds/client/SaddleLayer.java) | Manta de lã, couro com costura, arções e fivelas. Nenhuma textura extraída do jogo. | SaddleLayer, register, render |
| [SaddleModel.java](src/client/java/dev/wildbonds/client/SaddleModel.java) | Sela em unidades de um pixel. A frente aponta para -Z e o dorso começa em Y=0. | create, side |
| [ShellPop.java](src/client/java/dev/wildbonds/client/ShellPop.java) | A trajetória termina nos pés autorizados pelo servidor. A colisão continua no lugar seguro. | measure, air, feet, shadow, pose, limbs, camera, effects |
| [ShellView.java](src/client/java/dev/wildbonds/client/ShellView.java) | O giro é do corpo. O horizonte fica estável até o pequeno balanço da chegada. | Spin, ease, bell, time, active, local, register, reset, tick, flail, Shade, shadow, spin, View, camera, curtain, hands |
| [ShoulderView.java](src/client/java/dev/wildbonds/client/ShoulderView.java) | Só desloca a câmera local. A mira de interação e a posição do piloto continuam no servidor. | available, blocked, position |
| [SilkRenderer.java](src/client/java/dev/wildbonds/client/SilkRenderer.java) | Um fio fino e contínuo, no espaço do mundo, com oclusão pelos blocos. | register, render, face, vertex |
| [SleepLetters.java](src/client/java/dev/wildbonds/client/SleepLetters.java) | Letras no espaço do mundo. O teste de profundidade esconde o sono atrás das paredes. | SleepLetters, after, draw |
| [SleepStyle.java](src/client/java/dev/wildbonds/client/SleepStyle.java) | A linhagem herda as articulações do corpo que a sustenta. Ângulos em radianos. | forMob, pulse, sample, settle |
| [SolarRider.java](src/client/java/dev/wildbonds/client/SolarRider.java) | SolarRider / Motion | SolarRider, drawingHands, register, input, pulse, facing, turn, pose, hands |
| [SpiderLimbs.java](src/client/java/dev/wildbonds/client/SpiderLimbs.java) | Segmentos próprios no material da aranha em uso, acompanhando também os pacotes de recursos. | register, SpiderLimbs, render, segment |
| [SpiderSurfaces.java](src/client/java/dev/wildbonds/client/SpiderSurfaces.java) | Faces reais das formas de colisão perto das patas. Oito buscas compartilham a mesma vizinhança. | Solid, Anchor, inside, nearest, read, face, outside, support, obstructed, Wall, wall |
| [StirrupJoints.java](src/client/java/dev/wildbonds/client/StirrupJoints.java) | Same skin areas as the player. Replace only free, unarmored limbs for the duration of the ride. | limb, StirrupJoints, clear, bind, parts, aim |
| [StrikeEffects.java](src/client/java/dev/wildbonds/client/StrikeEffects.java) | Os contornos acompanham o alcance real dos golpes. Partículas e lascas não decidem acertos. | StrikeEffects, dust, register, dot, radial, side, halo, spray, scatter, shock, strand, step |
| [TrailHud.java](src/client/java/dev/wildbonds/client/TrailHud.java) | TrailHud / Options | hideName, level, ring, save, register, track, notice, draw |
| [WallGait.java](src/client/java/dev/wildbonds/client/WallGait.java) | Apoios no mundo. A orientação aplicada ao corpo é também a usada para resolver cada pata. | mutant, enabled, scale, NaturalPose, natural, visual, Frame, Chain, WallGait, group, orient, update, sample, pose, solve |
| [WallView.java](src/client/java/dev/wildbonds/client/WallView.java) | Mantém o mouse no referencial da sela e envia ao jogo a direção real da mira. | WallView, register, key, update, reset, orient, aim, moveMouse, active, surface, camera, sight |
| [WildBondsClient.java](src/client/java/dev/wildbonds/client/WildBondsClient.java) | WildBondsClient | onInitializeClient |
| [WingFlight.java](src/client/java/dev/wildbonds/client/WingFlight.java) | Mesma interface de pose para a IK, com ciclos de asa independentes. | sample |

Peças geradas disponíveis neste diretório — AbissalParts.java, AlazulParts.java, AlgodaoParts.java, AlpacaParts.java, AltaneiroParts.java, AmanitaParts.java, AnemonaParts.java, AracnolulaParts.java, AranquelParts.java, ArieteParts.java, BambuiParts.java, BambursoParts.java, BarrancoParts.java, BarrigudoParts.java, BasaltoParts.java, BastiaoParts.java, BigornaParts.java, BisaoParts.java, BoiadeiroParts.java, BorealParts.java, BotoParts.java, BraseiroParts.java, BrasinoParts.java, BrumosoParts.java, CabranhaParts.java, CacharonteParts.java, CagadoParts.java, CaldeiraParts.java, CampinoParts.java, CamurcaParts.java, CanelaParts.java, CanteiroParts.java, CapriaoParts.java, CapuchoParts.java, CarameloParts.java, CaravanaParts.java, CarneiraoParts.java, CascoteParts.java, CascursoParts.java, CerdosoParts.java, ChifrudoParts.java, CofrinhoParts.java, CogursoParts.java, ColossoParts.java, CoralumeParts.java, CornamarParts.java, CotaParts.java, CouracadoParts.java, CouracaParts.java, CupimParts.java, DominoParts.java, DromodonteParts.java, DromursoParts.java, DunaParts.java, DunarioParts.java, EremitaParts.java, EscudoParts.java, EspumaParts.java, EstopaParts.java, FaiscaParts.java, FerrabrasParts.java, FerrugemParts.java, FiandeiraParts.java, FlocoParts.java, FloronteParts.java, FogueiraParts.java, FornalhaParts.java, FortalezaParts.java, FucudoParts.java, GeiserParts.java, GeleiraParts.java, GeleiroParts.java, GlaciarcaParts.java, GoiabaParts.java, GuardaParts.java, HipocampoParts.java, InferocinoParts.java, IronSpiderParts.java, JabuboiParts.java, JardineiroParts.java, JavardoParts.java, JavrinaParts.java, LanursoParts.java, MagmauroParts.java, MalhadoParts.java, MalhaParts.java, MalocaParts.java, MangueParts.java, MarfimParts.java, MarinhoParts.java, MerengueParts.java, MicelionParts.java, MimosoParts.java, MiragemParts.java, MonteParts.java, MontesParts.java, MorsaParts.java, MosassauroParts.java, MusganteParts.java, MusgosoParts.java, NautilarcaParts.java, NavalhaParts.java, NevascaParts.java, NoveloParts.java, OasisParts.java, OrquideaParts.java, PaquinhaParts.java, PavioParts.java, PeluciaParts.java, PimentaParts.java, PintadoParts.java, PompomParts.java, PorciniParts.java, QuebrantaParts.java, QueixadaParts.java, QuelinaParts.java, QuilhaParts.java, RasgamarParts.java, RebiteParts.java, RelicParts.java, RochedoParts.java, RuaoParts.java, RubromboParts.java, SamambaiaParts.java, SargacoParts.java, SerranoParts.java, SinoParts.java, SolarcaParts.java, SuspiroParts.java, TamaraParts.java, TascoParts.java, TenazParts.java, TerrarioParts.java, ToninhaParts.java, TorresminhoParts.java, TorresmoParts.java, TroncoParts.java, TrotadoraParts.java, TrovaoParts.java, TrufaoParts.java, TrufinhaParts.java, UrsabrasaParts.java, UrucumParts.java, VeludoParts.java, ZangaoParts.java, ZinabreParts.java.

### src/client/java/dev/wildbonds/client/mixin

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [AnimalParts.java](src/client/java/dev/wildbonds/client/mixin/AnimalParts.java) | Mixin em AnimalModel →  |  |
| [CompanionLayers.java](src/client/java/dev/wildbonds/client/mixin/CompanionLayers.java) | Mixin em FeatureRenderer → renderModel | wildbonds$follow |
| [CreativeGroups.java](src/client/java/dev/wildbonds/client/mixin/CreativeGroups.java) | Mixin em CreativeInventoryScreen → setSelectedTab, drawForeground, render, mouseClicked, mouseReleased | wildbonds$list, wildbonds$title, wildbonds$draw, wildbonds$pick, wildbonds$release |
| [CubeFaces.java](src/client/java/dev/wildbonds/client/mixin/CubeFaces.java) | Mixin em ModelPart.Cuboid →  |  |
| [FlightKeyboard.java](src/client/java/dev/wildbonds/client/mixin/FlightKeyboard.java) | Mixin em Keyboard → onKey | wildbonds$yaw |
| [GolemSeat.java](src/client/java/dev/wildbonds/client/mixin/GolemSeat.java) | Mixin em IronGolemEntityRenderer → setupTransforms(Lnet/minecraft/entity/passive/IronGolemEntity;Lnet/minecraft/client/util/math/MatrixStack;FFFF)V | wildbonds$steady |
| [GroundLegs.java](src/client/java/dev/wildbonds/client/mixin/GroundLegs.java) | Mixin em ModelPart → render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumer;III)V | wildbonds$ground |
| [HarvestHand.java](src/client/java/dev/wildbonds/client/mixin/HarvestHand.java) | Mixin em HeldItemRenderer → renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/network/ClientPlayerEntity;I)V | wildbonds$paws |
| [HarvestRenderer.java](src/client/java/dev/wildbonds/client/mixin/HarvestRenderer.java) | Mixin em LivingEntityRenderer → render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V | wildbonds$inside, wildbonds$strike, wildbonds$form, wildbonds$golemLayer, wildbonds$restore |
| [HorseLayers.java](src/client/java/dev/wildbonds/client/mixin/HorseLayers.java) | Mixin em HorseArmorFeatureRenderer → render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/entity/passive/HorseEntity;FFFFFF)V | wildbonds$follow |
| [HorsePortrait.java](src/client/java/dev/wildbonds/client/mixin/HorsePortrait.java) | Mixin em HorseScreen → drawBackground | wildbonds$fixed |
| [LlamaParts.java](src/client/java/dev/wildbonds/client/mixin/LlamaParts.java) | Mixin em LlamaEntityModel →  |  |
| [PartCubes.java](src/client/java/dev/wildbonds/client/mixin/PartCubes.java) | Mixin em ModelPart →  |  |
| [RideHearts.java](src/client/java/dev/wildbonds/client/mixin/RideHearts.java) | Mixin em InGameHud → getHeartCount | wildbonds$bars |
| [ShellHud.java](src/client/java/dev/wildbonds/client/mixin/ShellHud.java) | Mixin em InGameHud → setOverlayMessage, render | wildbonds$shortNotice, wildbonds$curtain |
| [ShellInput.java](src/client/java/dev/wildbonds/client/mixin/ShellInput.java) | Mixin em KeyboardInput → tick | wildbonds$pause |
| [ShellShadow.java](src/client/java/dev/wildbonds/client/mixin/ShellShadow.java) | Mixin em EntityRenderDispatcher → render | wildbonds$shadow |
| [ShellTerrain.java](src/client/java/dev/wildbonds/client/mixin/ShellTerrain.java) | Mixin em DownloadingTerrainScreen → render | wildbonds$crossing |
| [WallCamera.java](src/client/java/dev/wildbonds/client/mixin/WallCamera.java) | Mixin em Camera → update | wildbonds$impact, wildbonds$distance, wildbonds$seated, wildbonds$front, wildbonds$view |
| [WallLegs.java](src/client/java/dev/wildbonds/client/mixin/WallLegs.java) | Mixin em SpiderEntityModel → setAngles(Lnet/minecraft/entity/Entity;FFFFF)V | wildbonds$feet |
| [WallLook.java](src/client/java/dev/wildbonds/client/mixin/WallLook.java) | Mixin em Entity → getCameraPosVec, changeLookDirection, getRotationVec(F)Lnet/minecraft/util/math/Vec3d; | wildbonds$workEye, wildbonds$mouse, wildbonds$ray |
| [WallRenderer.java](src/client/java/dev/wildbonds/client/mixin/WallRenderer.java) | Mixin em LivingEntityRenderer → render(Lnet/minecraft/entity/LivingEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V, hasLabel(Lnet/minecraft/entity/LivingEntity;)Z, setupTransforms | WallRenderer, wildbonds$clearView, wildbonds$sceneLabel, wildbonds$pose |
| [WallRider.java](src/client/java/dev/wildbonds/client/mixin/WallRider.java) | Mixin em PlayerEntityModel → getBodyParts, setAngles(Lnet/minecraft/entity/LivingEntity;FFFFF)V | wildbonds$limbs, wildbonds$unseat, wildbonds$head |

### src/gametest/java/dev/wildbonds/persistence

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [BondGameTests.java](src/gametest/java/dev/wildbonds/persistence/BondGameTests.java) | BondGameTests / ClimbTrial | craftingLedger131, fieldCatalog130, rareCoats126, resources128, orders126, fieldNotes125, recipes125, fieldLibrary, epicFootprints, glacierMount, winterShotTargetsHostiles, threeExclusivePairs, completeHeritage, heritageLifeCycle, individualHue, vanillaPairKeepsDirectBirth, sameHybridFamily, twins126, family126, foxAndWolfOffers, newParents, seaHuntHitsOnlyHostilesAndHealsOnKill, shellDimensionResource, marineEpicRegistryAndBirth, marineOfferingSelectsOnlyMatchingPair, ownerLimitBeforeConsumption, delegatedCare, conversion, noBypass, player, use, gentleTaming, survivalEconomy, sharedGuardSearch, give, complete, cowAndRival, rivalTrust, vanillaWolf, hostile, zombie, spider, golem, dolphin, capacityAndDeath, breedingParent, breeder, pairWalksAndStaysVisible, wallAndLostOfferCancelCleanly, shorePairWithTwoOwners, floor, hand, saddleAndAccess, terrestrialPilots, largeGroundPilots, privateRearSeat, seatReservationEndsWithTrip, seatExclusions, familyMountPaths, checkPath, wallPilot, spiderInnerCorner, spiderOuterCorner, spiderFollowsAimOnWall, spiderFollowsAimOnCeiling, corner, spiderContactAndRelease, spiderLosesSupport, spiderWaterBreaksGrip, spiderBackOverEdge, vanillaSaddles |
| [FoundationGameTests.java](src/gametest/java/dev/wildbonds/persistence/FoundationGameTests.java) | FoundationGameTests | registryCoverage, vanillaCow, storageRoundTrip |
| [RanchTests.java](src/gametest/java/dev/wildbonds/persistence/RanchTests.java) | RanchTests | owner, inheritance, logistics, ranch, collectionAndGrazing, fishing |

### src/test/java/dev/wildbonds/client

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [BatMotionTest.java](src/test/java/dev/wildbonds/client/BatMotionTest.java) | BatMotionTest | pose |
| [BeeMotionTest.java](src/test/java/dev/wildbonds/client/BeeMotionTest.java) | BeeMotionTest | pose |
| [ChickenMotionTest.java](src/test/java/dev/wildbonds/client/ChickenMotionTest.java) | ChickenMotionTest | pose |
| [FaceWindowTest.java](src/test/java/dev/wildbonds/client/FaceWindowTest.java) | FaceWindowTest | cover |
| [FrogMotionTest.java](src/test/java/dev/wildbonds/client/FrogMotionTest.java) | FrogMotionTest | values |
| [GroupStyleTest.java](src/test/java/dev/wildbonds/client/GroupStyleTest.java) | GroupStyleTest |  |
| [HeritageShapeTest.java](src/test/java/dev/wildbonds/client/HeritageShapeTest.java) | HeritageShapeTest |  |
| [MotionStyleTest.java](src/test/java/dev/wildbonds/client/MotionStyleTest.java) | MotionStyleTest |  |
| [ParrotMotionTest.java](src/test/java/dev/wildbonds/client/ParrotMotionTest.java) | ParrotMotionTest | pose |

### src/test/java/dev/wildbonds/mount

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [EpicTimingTest.java](src/test/java/dev/wildbonds/mount/EpicTimingTest.java) | EpicTimingTest |  |
| [SteeringTest.java](src/test/java/dev/wildbonds/mount/SteeringTest.java) | SteeringTest |  |

### src/test/java/dev/wildbonds/persistence

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [BreedingPaceTest.java](src/test/java/dev/wildbonds/persistence/BreedingPaceTest.java) | BreedingPaceTest |  |
| [GrowthCurveTest.java](src/test/java/dev/wildbonds/persistence/GrowthCurveTest.java) | GrowthCurveTest |  |
| [PowerScaleTest.java](src/test/java/dev/wildbonds/persistence/PowerScaleTest.java) | PowerScaleTest |  |
| [SurvivalBalanceTest.java](src/test/java/dev/wildbonds/persistence/SurvivalBalanceTest.java) | SurvivalBalanceTest |  |
| [TrustTest.java](src/test/java/dev/wildbonds/persistence/TrustTest.java) | TrustTest | complete |

### src/test/java/dev/wildbonds/profile

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [FoundationTest.java](src/test/java/dev/wildbonds/profile/FoundationTest.java) | FoundationTest | json, read, modesLocked, noExtraOrDuplicate, rejectInvalidNumber |

### src/bench/java/dev/wildbonds/lab

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [DemoClient.java](src/bench/java/dev/wildbonds/lab/DemoClient.java) | Cliente separado dos testes de domínio. Envia os pacotes pelo gerenciador real. | click, capture, register |
| [DemoServer.java](src/bench/java/dev/wildbonds/lab/DemoServer.java) | Relógio e critérios da demonstração. O vínculo é criado pelo cliente via interação normal. | register |
| [Telemetry.java](src/bench/java/dev/wildbonds/lab/Telemetry.java) | Telemetry | onInitializeClient |
| [WorldFixture.java](src/bench/java/dev/wildbonds/lab/WorldFixture.java) | Exclusivo do mod de laboratório, ausente no JAR de distribuição. | allocated, writer, onInitialize, prepare, populate, tick |

### src/bench/java/dev/wildbonds/lab/wall

| Arquivo | Responsabilidade ou alvo | Símbolos de busca |
|---|---|---|
| [WallFrame.java](src/bench/java/dev/wildbonds/lab/wall/WallFrame.java) | Experimento isolado. Eixos locais X para a direita, Y para fora e Z para a frente. O amostrador consulta somente a face que encosta em cada uma das oito patas. | WallFrame, floor, up, forward, rider, contacts, solve, cameraUp, velocity |
| [WallPreview.java](src/bench/java/dev/wildbonds/lab/wall/WallPreview.java) | Geometria sintética em blocos. Não inicializa jogo, renderizador ou servidor. | plane, main |

## 17 · Rede e persistência em detalhe

### 17.1 · Pacotes e referências externas à própria declaração

O nome do pacote aparece nas classes que o registram, enviam ou recebem. As referências abaixo são textuais. Para saber a direção definitiva, confira PayloadTypeRegistry.playC2S ou playS2C e o receptor correspondente.

| Pacote | Campos ou assinatura | Referências |
|---|---|---|
| Cockpit | Ver codec | FerrabrasCabin, FerrabrasHud, FerrabrasView, MetalDetector |
| DiveInput | int vehicleId, boolean held | DiveKey, WildBonds |
| DolphinInput | int vehicleId, long orientation | DolphinView, WildBonds |
| FlightInput | int mount, int keys | FlightKeys, WildBonds |
| GuideCard | String base,String form,int level,int slots,Text name,Text care,Text stats,Text progress | BondCommands, FieldGuide |
| Handbook | Ver codec | BreederBook, WildBonds |
| Hello | int protocol, int schema, int count, String digest | WildBonds, WildBondsClient |
| ImpactFx | Kind kind,int caster,Vec3d origin,Vec3d target,float radius,int duration,int material | ActionMotion, AnimalGesture, CompanionMotion, Harvest, MountSkills, Powers, StrikeEffects, WildBonds |
| MountAction | Kind action, boolean animalView | CompanionWheel, Harvest, HarvestDisplay, HarvestMotion, MountKeys, MountSkills, Powers, Scent, Talents, WildField |
| SaddleInput | int mount, int keys | MountStep, SolarRider |
| ShellScene | int player, Phase phase, Vec3d point | ShellRooms, ShellView, WildBonds |
| Whistle | Ver codec | CompanionList, CompanionOrders, CompanionWheel, SafeRecall |

### 17.2 · Anexos de entidade

Somente declarações encontradas estaticamente. Resolva a função auxiliar quando a política for indireta. Persistência e sincronização são independentes.

| Classe | Campo | Tipo | Criação detectada |
|---|---|---|---|
| CoatPreview | CACHE | CoatPreview | transitório |
| DolphinPose | POSE | Long | sincronizado |
| DolphinPose | VISUAL | Visual | transitório |
| HarvestPose | REQUIRED | Integer | sincronizado |
| HarvestPose | PILOT | Integer | sincronizado |
| SpiderSilk | ANCHOR | Vec3d | sincronizado |
| SpiderSilk | TETHER | SpiderSilk | transitório |
| WallPose | POSE | Integer | sincronizado |
| WallPose | HISTORY | History | transitório |
| Atlas | COMPANION | Boolean | sincronizado |
| Atlas | READING | Long | sincronizado |
| AttachmentStorage | RECORD | BondRecord | persistente |
| BondGrowth | WAITING | Boolean | transitório |
| Bonds | CARE_AFTER | Long | transitório |
| Bonds | TRUST | Trust.Book | persistente |
| Bonds | PROGRESS | Progress | persistente |
| CompanionLife | LIFE | NbtCompound | persistente |
| CompanionLife | MOOD | Mood | transitório |
| CompanionLife | NOTICE | Long | transitório |
| CompanionOrders | ORDER | Order | persistente |
| CompanionOrders | MOVEMENT | Movement | transitório |
| CompanionOrders | LAST | Long | transitório |
| CompanionOrders | INSPECTED | Long | transitório |
| CompanionOrders | POSTURE | Integer | sincronizado |
| CompanionOrders | STILL | Long | transitório |
| CompanionOrders | STRIKE | Long | sincronizado |
| CompanionOrders | RESCUE | Long | transitório |
| Family | DATA | NbtCompound | persistente |
| Family | POSE | Integer | sincronizado |
| Farmstead | SATCHEL | Boolean | sincronizado |
| Farmstead | GESTURE | Long | sincronizado |
| FarmWork | LINK | Pending | transitório |
| FarmWork | CLAIM | String | persistente |
| FarmWork | CARGO | ItemStack | persistente |
| FarmWork | STATE | State | transitório |
| FerrabrasCabin | LINK | Long | sincronizado |
| FieldTips | READ | Integer | persistente |
| FirstSteps | SCENE | FirstSteps | sincronizado |
| Flight | UNDER | Boolean | sincronizado |
| FlightGear | WORN | ItemStack | persistente |
| Genome | DNA | Genome | persistente, sincronizado |
| Genome | FAMILY | NbtCompound | persistente |
| GreatFlightForm | SUN | Boolean | sincronizado |
| GroundMounts | SADDLE | ItemStack | persistente |
| GroundMounts | TRAIN_AFTER | Long | persistente |
| GroundMounts | VISIBLE | Boolean | sincronizado |
| GroundMounts | SESSION | Session | transitório |
| IronSpider | MUTANT | Boolean | persistente, sincronizado |
| MountCargo | CARGO | MountCargo | persistente |
| MountSkills | ALERT | Long | ver transientKey |
| MountSkills | LAST | Long | ver transientKey |
| MountSkills | NEXT | Long | ver syncedClock |
| MountSkills | FLIGHT_READY | Long | sincronizado |
| MountSkills | OTHER | Long | ver syncedClock |
| MountSkills | WEB | Long | ver transientKey |
| MountSkills | DASH | Long | ver transientKey |
| MountSkills | PREVIOUS | Vec3d | ver transientKey |
| MountSkills | AIR | Boolean | sincronizado |
| MountSkills | AIR_UNTIL | Long | ver transientKey |
| MountSkills | PACE | Integer | sincronizado |
| MountSkills | PENDING | Pending | ver transientKey |
| MountStep | STEP | MountStep | sincronizado |
| MountStep | SIDE | Integer | ver AttachmentRegistry.<Integer>builder |
| MountStep | RETRY | Long | ver AttachmentRegistry.<Long>builder |
| MountStep | REQUEST | Request | transitório |
| Mutation | FORM | String | persistente, sincronizado |
| NestPlan | ANCHOR | GlobalPos | persistente, sincronizado |
| Powers | READY | Long | persistente, sincronizado |
| Powers | START | Long | ver clock |
| Powers | RUN | Powers | transitório |
| Powers | ICE | Long | transitório |
| Powers | STILL | Integer | transitório |
| Powers | BEARING | Long | ver clock |
| Powers | LAUNCH | Long | ver clock |
| SafeRecall | PENDING | Map<Integer,Offer> | transitório |
| SafeRecall | ACTIVE | Integer | transitório |
| SharedRide | INVITE | Invitation | transitório |
| SharedRide | GUEST | UUID | sincronizado |
| SharedRide | RIGHT | Boolean | sincronizado |
| SharedRide | NEXT | Long | transitório |
| ShellPortal | STANDING | Boolean | transitório |
| ShellRooms | RETURN | NbtCompound | persistente |
| ShellRooms | PULL | Pull | transitório |
| Talents | READY | Long | persistente, sincronizado |
| Talents | GALLOP | Long | sincronizado |

## 18 · Recursos e ferramentas

A tabela conta arquivos do conjunto indicado, incluindo subpastas. Compare o ID nos dados, no registro de jogo e na tradução pt_br. A presença de um JSON isolado não garante que seu item ou serializer esteja registrado.

| Caminho | Arquivos |
|---|---|
| src/main/resources/assets/wildbonds/blockstates | 12 |
| src/main/resources/assets/wildbonds/lang | 1 |
| src/main/resources/assets/wildbonds/models | 773 |
| src/main/resources/assets/wildbonds/textures | 870 |
| src/main/resources/data/wildbonds/advancement | 102 |
| src/main/resources/data/wildbonds/dimension | 1 |
| src/main/resources/data/wildbonds/loot_table | 9 |
| src/main/resources/data/wildbonds/recipe | 145 |
| src/main/resources/data/wildbonds/species | 82 |
| src/client/resources | 4 |
| docs/galeria | 3 |

### 18.1 · Receitas por ID e tipo

**minecraft:crafting_shaped** — camel_armor_diamond, camel_armor_gold, camel_armor_iron, cow_armor_diamond, cow_armor_gold, cow_armor_iron, dolphin_armor_diamond, dolphin_armor_gold, dolphin_armor_iron, egg_basket, flex_armor_diamond, flex_armor_gold, flex_armor_iron, goat_armor_diamond, goat_armor_gold, goat_armor_iron, golem_armor_diamond, golem_armor_gold, golem_armor_iron, growth_band, hoglin_armor_diamond, hoglin_armor_gold, hoglin_armor_iron, horse_armor_diamond, horse_armor_gold, horse_armor_iron, mooshroom_armor_diamond, mooshroom_armor_gold, mooshroom_armor_iron, panda_armor_diamond, panda_armor_gold, panda_armor_iron, pig_armor_diamond, pig_armor_gold, pig_armor_iron, polar_bear_armor_diamond, polar_bear_armor_gold, polar_bear_armor_iron, ravager_armor_diamond, ravager_armor_gold, ravager_armor_iron, sheep_armor_diamond, sheep_armor_gold, sheep_armor_iron, sniffer_armor_diamond, sniffer_armor_gold, sniffer_armor_iron, spider_armor_diamond, spider_armor_gold, spider_armor_iron, strider_armor_diamond, strider_armor_gold, strider_armor_iron, turtle_armor_diamond, turtle_armor_gold, turtle_armor_iron.

**minecraft:crafting_shapeless** — animal_bed, atlas, bancada, bestiario, blueprint_ninho, bussola, camel_armor_dawn, camel_armor_tide, certificado, cesta_bambu, compendio, cow_armor_dawn, cow_armor_tide, diario, dolphin_armor_dawn, dolphin_armor_tide, estojo, feed_trough, flex_armor_dawn, flex_armor_tide, genetica, goat_armor_dawn, goat_armor_tide, golem_armor_dawn, golem_armor_tide, guia_criador, hay_rack, hoglin_armor_dawn, hoglin_armor_tide, horse_armor_dawn, horse_armor_tide, incubator, lente, lupa, manejo, manual, marcador, marcador_flor, mineral_lick, montarias, mooshroom_armor_dawn, mooshroom_armor_tide, moss_nest, ovoscopio, panda_armor_dawn, panda_armor_tide, pena, pena_tinta, pig_armor_dawn, pig_armor_tide, polar_bear_armor_dawn, polar_bear_armor_tide, prancheta, primordiais, ravager_armor_dawn, ravager_armor_tide, regua, sheep_armor_dawn, sheep_armor_tide, sniffer_armor_dawn, sniffer_armor_tide, spider_armor_dawn, spider_armor_tide, straw_nest, strider_armor_dawn, strider_armor_tide, sun_crown, turtle_armor_dawn, turtle_armor_tide, water_trough.

**minecraft:smithing_transform** — camel_armor_netherite, cow_armor_netherite, dolphin_armor_netherite, flex_armor_netherite, goat_armor_netherite, golem_armor_netherite, hoglin_armor_netherite, horse_armor_netherite, mooshroom_armor_netherite, panda_armor_netherite, pig_armor_netherite, polar_bear_armor_netherite, ravager_armor_netherite, sheep_armor_netherite, sniffer_armor_netherite, spider_armor_netherite, strider_armor_netherite, turtle_armor_netherite.

**wildbonds:prancheta_atualizada** — prancheta_atualizada.

### 18.2 · Ferramentas e rotinas offline

Leia cada ferramenta e os caminhos que ela escreve antes da execução. Scripts de gerações passadas podem substituir arte atual. Trabalhe sobre uma cópia e compare o resultado. Alguns dependem de Python, Pillow, JDK ou FFmpeg. A pasta de scripts é de desenvolvimento e não é carregada pelo cliente de jogo.

- **scripts** — aracnogolem.py, atlas74.py, bear_art.py, camelos.py, check_alpha02.py, ci.ps1, epicos123.py, Export74.java, expressao.py, fichas74.py, flight_materials.py, glaciarca123.py, golem_art.py, guia74.py, handbook_art.py, herd_art.py, legado77.py, linhagens113.py, linhagens33.py, linhagens35.py, linhagens36.py, linhagens74.py, marine_art.py, measure.py, mutations.py, naturalista81.py, naturalista82.py, naturalista83.py, origens76.py, pelagem.py, relic118.py, saddle_art.py, superficies.py, verify.py, wb.ps1
- **scripts/apiario75** — clip.py, qa.gradle
- **scripts/atlas81** — gallery.py, qa.gradle
- **scripts/atlas82** — check.py, gallery.py, qa.gradle, README.md
- **scripts/atlas83** — check.py, gallery.py
- **scripts/atlas84** — gallery.py, qa.gradle
- **scripts/batcheck** — qa.gradle
- **scripts/beecheck** — qa.gradle
- **scripts/chickencheck** — qa.gradle
- **scripts/courtcheck** — movie.py, qa.gradle, README.md
- **scripts/crowd73** — qa.gradle
- **scripts/epic124** — qa.gradle
- **scripts/epicos123** — qa.gradle
- **scripts/familyaudit** — galeria.py, qa.gradle
- **scripts/frogcheck** — qa.gradle
- **scripts/genetics78** — gallery.py, qa.gradle
- **scripts/glacier123** — qa.gradle
- **scripts/groupcheck** — qa.gradle
- **scripts/heritage74** — clip.py, qa.gradle
- **scripts/meshcheck** — AtlasGeometry.java, catalog.py, check116.py, check117.py, compare116.py, legacy116.py, polish.py, qa.gradle, reel117.py, reel118.py, review.py, skin116.py
- **scripts/paircheck** — gallery.py, grid.py, project.py, qa.gradle, README.md, scan.py, stats.py, turns.py, verify_pairs.py
- **scripts/parrotcheck** — qa.gradle
- **scripts/playcheck** — qa.gradle, README.md

## 19 · Fechamento para a próxima manutenção

Um relatório de mudança útil contém versão, arquivos alterados, efeito observável no jogo, cobertura real e limitações. Se o requisito for “todos”, calcule a população a partir do registro e inclua exceções fora do enum. Para esta cópia, compare o cadastro de formas neste guia, as medições por ID e o código de registro. A autoridade final sobre a mecânica continua sendo a revisão compilada desta pasta.
