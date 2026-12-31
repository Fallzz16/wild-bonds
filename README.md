<div align="center">

# Wild Bonds

**Crie linhagens, acompanhe os filhotes e explore o mundo com seus companheiros.**

Minecraft Java 1.21.1 · Fabric · Java 21 · Alpha 137

[Instalação](#instalação) · [Contribuir](CONTRIBUTING.md) · [Manual técnico](LEIA-ME-LLM.md) · [Roadmap](ROADMAP.md) · [Licença](LICENSE)

</div>

| Melado | Abismo | Cabranha |
|:---:|:---:|:---:|
| ![Estudos do Melado em quatro ângulos](docs/galeria/melado.png) | ![Estudos do Abismo em quatro ângulos](docs/galeria/abismo.png) | ![Estudos da Cabranha em quatro ângulos](docs/galeria/cabranha.png) |
| Vaca × abelha | Cabra × morcego | Aranha × cabra |

*Estudos visuais do atlas do projeto. A aparência no jogo varia conforme a versão e a genética.*

Wild Bonds acrescenta vínculos, reprodução, genética, trabalho e montarias ao Minecraft Java. Uma vaca e uma abelha podem gerar um Melado. Duas criaturas da mesma linhagem podem transmitir características aos descendentes. A prancheta mostra a ficha do animal e o Atlas acompanha as descobertas.

- **Criação** com cortejo, gestação, incubação, filhotes e crescimento.
- **Genética** com variações individuais e atributos físicos. O treino é individual.
- **Manejo** com equipamentos, ações de cuidado, tarefas e entrega de recursos.
- **Exploração** por terra, água, paredes e ar, com apoios e movimentos por anatomia.
- **Épicos** com habilidades e formas próprias de montar. O Nautilarca leva uma sala dentro da concha.

A Alpha 137 tem 605 formas cadastradas. No ensaio de trajetória, 575 aceitaram a montaria em condições preparadas. Isso não garante que um animal selvagem, jovem ou sem equipamento aceite um piloto. Veja o [índice de formas e a cobertura](LEIA-ME-LLM.md).

## Instalação

1. Faça backup do mundo. Use Minecraft Java **1.21.1**, Java **21**, Fabric Loader **0.16.14** e Fabric API **0.115.6+1.21.1** como versões de referência.
2. Na seção **Releases** deste repositório, baixe o JAR de jogo do lançamento desejado. Se ainda não houver release, siga a compilação abaixo.
3. Coloque o JAR e o Fabric API em `mods/`. Use a mesma versão do Wild Bonds no cliente e no servidor. Mantenha apenas uma cópia do mod.
4. Experimente primeiro em um mundo de teste. Consulte **Opções → Controles** para conferir as teclas do Wild Bonds.

## Compilar

Na raiz do projeto, com JDK 21 disponível, escolha o comando do seu sistema.

```powershell
.\gradlew.bat test remapJar
```

```sh
./gradlew test remapJar
```

O JAR de jogo fica em `build/libs/`. O comando também executa os testes unitários e inicia um servidor temporário para os GameTests do Fabric. A primeira execução requer internet. Bibliotecas e jogo são resolvidos pelas ferramentas de desenvolvimento. Não envie caches, saves, dependências ou versões modificadas do jogo.

## Participar

Use **Issues → New issue** para relatar um problema, propor uma melhoria ou solicitar permissão de uso. Para contribuir com código, arte, tradução ou documentação, leia [CONTRIBUTING.md](CONTRIBUTING.md), [o acordo de contribuição](CLA.md) e o [código de conduta](CODE_OF_CONDUCT.md). Para falhas de segurança, use [o canal privado](SECURITY.md).

## Direitos de uso

A [Wild Bonds Community License 1.0](LICENSE) permite jogar, estudar, contribuir, fazer modificações privadas e usar o JAR oficial intacto em modpacks gratuitos com créditos e link oficial. A [licença de recursos criativos](ASSETS_LICENSE.md) detalha vídeos, transmissões e uso de arte. Republicação avulsa, venda e distribuição pública de versões modificadas exigem autorização, ressalvadas as permissões independentes aplicáveis.

[Créditos](CREDITS.md) · [Componentes de terceiros](THIRD_PARTY.md) · [Histórico](CHANGELOG.md)

**PROJETO NÃO OFICIAL DE MINECRAFT. NÃO APROVADO PELA MOJANG OU MICROSOFT NEM ASSOCIADO A ELAS.** Consulte a [EULA](https://www.minecraft.net/eula) e as [diretrizes de uso](https://www.minecraft.net/usage-guidelines).
