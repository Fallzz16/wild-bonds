# Como contribuir com o Wild Bonds

Uma boa primeira contribuição é reproduzir um erro com uma única criatura ou corrigir uma tradução. Modeladores podem começar propondo um desenho de frente e de perfil. Abra uma proposta antes de alterar uma linhagem, o salvamento, a rede, a licença ou um sistema inteiro.

## Do fork ao pull request

1. Leia a [licença](LICENSE), o [anexo de arte](ASSETS_LICENSE.md), o [CLA](CLA.md) e o [código de conduta](CODE_OF_CONDUCT.md). Se só quer relatar um erro, use Issues.
2. Faça um fork do repositório original pelo GitHub, clone o seu fork e crie uma branch a partir de `main`. Por exemplo, `git switch -c fix/apoio-lagoa`.
3. Mantenha uma mudança por pedido. Use UTF-8. Confira o diff, inclusive de arquivos gerados. Não altere a versão para um ajuste comum.
4. Execute os testes aplicáveis. Faça commits com descrição clara e publique a branch no seu fork. Exemplo de envio — `git push -u origin fix/apoio-lagoa`.
5. Abra um pull request para `main` no original. Descreva a mudança, como reproduzir, riscos e limitações. Identifique autores, fontes, direitos, uso de IA e crédito desejado. Marque a declaração somente se concordar. Cada coautor que detenha direitos também aceita em comentário próprio.
6. Aguarde a revisão. A manutenção escolhe o que integrar e quando lançar. Corrija a mesma branch em vez de abrir um pedido duplicado. Não publique um JAR do seu fork.

## Onde trabalhar

| Mudança | Ponto de partida | Evidência útil |
|---|---|---|
| Novas formas | `Lineages`, `Mutation`, `HybridEgg` e `Nursery` | Pais nas duas ordens, nascimento e fase adulta |
| Genética | `Genome`, `Physique`, `BondGrowth` | Herança e recarga sem duplicar modificadores |
| Modelos | `HeritageShape`, `HeritageMesh`, gerador ou classe própria | Frente, perfil, costas, filhote e adulto |
| Animação e IK | `HeritagePose`, `MountStep`, `RideForm`, `SolarRider` | Vídeo curto com apoio, movimento e cancelamento |
| Poderes e trabalho | `Powers`, `MountSkills`, `FarmWork` | Condições inválidas e aplicação única do efeito |
| Interface e tradução | `AtlasScreen`, `BoardScreen`, recursos de idioma | Duas escalas de GUI e textos longos |
| Desempenho | Identifique o caminho executado por tick ou quadro | Mesmo cenário, hardware, quantidade de entidades e medições antes/depois |

O [manual técnico](LEIA-ME-LLM.md) inclui caminhos, classes e perfis. Preserve as chaves públicas, a compatibilidade dos dados e a distinção entre cliente e servidor. Não confie em comandos do cliente para decidir propriedade, dano, entrega ou inventário. Evite criar objetos pesados a cada quadro.

## Verificações locais

Use o Wrapper e JDK 21. No Windows substitua `./gradlew` por `.\gradlew.bat` e `python3` por `python` se necessário.

```sh
./gradlew test remapJar
python3 .github/check_release.py
git diff --check
```

Para reproduzir visualmente, use `./gradlew runClient` com um mundo descartável. O comando de testes já inclui os GameTests do Fabric em um servidor temporário. O laboratório visual de gameplay depende de uma preparação própria. Não é necessário enviar mundos para colaborar. Mudanças de texto podem ser verificadas por leitura, links e visualização do Markdown. Indique honestamente o que não foi testado.

## Arte, direitos e privacidade

Use material original ou com permissão documentada para este projeto e sua distribuição. Não copie arquivos do jogo, outros mods ou catálogos sem autorização. Declare ferramentas, recursos externos e fontes. Deixe os créditos em [CREDITS.md](CREDITS.md) e os avisos de terceiros em [THIRD_PARTY.md](THIRD_PARTY.md) quando necessário. Não envie credenciais, saves, logs privados, diretórios de execução ou JARs de terceiros.

## Revisão pela manutenção

Confirme origem e aceite de todos os autores no histórico do pedido. Confira se a versão do acordo na base corresponde à declaração. O check automatizado só verifica a presença da frase. Revise manualmente toda alteração de workflow, Wrapper, Gradle e scripts antes de autorizar execução de código externo. Use revisão independente para mudanças sensíveis, preserve os créditos e não publique artefatos de branches de terceiros como oficiais.
