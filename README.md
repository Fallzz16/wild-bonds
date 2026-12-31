<div align="center">

<img src="src/main/resources/assets/wildbonds/textures/item/atlas.png" alt="" width="64">

# Wild Bonds

**Crie híbridos, acompanhe gerações e explore o mundo montado nas suas criaturas.**

Minecraft Java 1.21.1 · Fabric · Java 21

[**Baixar a Alpha 137**](https://github.com/Fallzz16/wild-bonds/releases/tag/v0.4.0-alpha.137) · [**Encontrar uma primeira tarefa**](#primeiras-tarefas) · [Manual técnico](LEIA-ME-LLM.md)

[![Wild Bonds CI](https://github.com/Fallzz16/wild-bonds/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/Fallzz16/wild-bonds/actions/workflows/ci.yml)

</div>

| Melado | Abismo | Cabranha |
|:---:|:---:|:---:|
| ![Modelo do Melado em quatro ângulos](docs/galeria/melado.png) | ![Modelo do Abismo em quatro ângulos](docs/galeria/abismo.png) | ![Modelo da Cabranha em quatro ângulos](docs/galeria/cabranha.png) |
| Vaca × abelha | Cabra × morcego | Aranha × cabra |

## Da primeira cruza à sua própria linhagem

- **Crie e acompanhe.** Escolha os pais, prepare o ninho e acompanhe o cortejo, a incubação e o crescimento. As linhagens passam atributos e variações aos filhotes.
- **Conheça seus animais.** Consulte a ficha individual com a prancheta e acompanhe descobertas, retratos e parentescos no Atlas.
- **Explore e trabalhe com seus companheiros.** Monte criaturas por terra, ar, água e paredes. Use equipamentos e organize tarefas dos animais, como pesca e entrega de recursos.
- **Descubra os épicos.** Cada um tem uma habilidade própria. O Nautilarca leva até uma sala dentro da concha.

A Alpha 137 registra **605 formas**. Em um ensaio com adultos equipados e em condições preparadas, **575** aceitaram a montaria. Confira os perfis e a cobertura no [índice de formas](LEIA-ME-LLM.md).

## Instalação

1. Configure **Minecraft Java 1.21.1**, **Java 21**, **Fabric Loader 0.16.14** e **Fabric API 0.115.6+1.21.1**.
2. Baixe o **JAR** na [página da Alpha 137](https://github.com/Fallzz16/wild-bonds/releases/tag/v0.4.0-alpha.137) e coloque-o junto da Fabric API em `mods/`. Use a mesma versão no servidor e nos clientes. Remova JARs antigos do Wild Bonds.
3. Faça uma cópia de segurança do seu mundo antes de atualizar. Experimente a prévia em um mundo de teste e veja os atalhos em **Opções → Controles**.

## Primeiras tarefas

| Área | Por onde começar |
|---|---|
| Código | [Cobrir níveis fora da faixa em GrowthCurve](https://github.com/Fallzz16/wild-bonds/issues/1) |
| Modelo | [Simplificar um detalhe do abdômen da Cabranha](https://github.com/Fallzz16/wild-bonds/issues/2) |
| Animação | [Suavizar o fim do pouso do Arara](https://github.com/Fallzz16/wild-bonds/issues/3) |
| Tradução | [Traduzir oito controles para inglês](https://github.com/Fallzz16/wild-bonds/issues/4) |

Veja quais [tarefas para iniciantes ainda estão abertas](https://github.com/Fallzz16/wild-bonds/issues?q=is%3Aissue%20is%3Aopen%20label%3A%22good%20first%20issue%22). Ao escolher uma, deixe um comentário na issue para facilitar a coordenação. Depois, faça um fork e abra um pull request seguindo o [guia de contribuição](CONTRIBUTING.md), o [CLA](CLA.md) e o [código de conduta](CODE_OF_CONDUCT.md).

[Relatar um problema ou propor uma melhoria](https://github.com/Fallzz16/wild-bonds/issues/new/choose) · [Conversar com a comunidade](https://github.com/Fallzz16/wild-bonds/discussions) · [Relatar uma vulnerabilidade em particular](SECURITY.md)

<details>
<summary><strong>Compilar e testar com JDK 21</strong></summary>

**Windows**

```powershell
.\gradlew.bat test remapJar
```

**Linux e macOS**

```sh
./gradlew test remapJar
```

O JAR fica em `build/libs/`. O comando executa os testes unitários e os GameTests do Fabric em um servidor temporário. A primeira compilação precisa de internet para resolver o jogo e as dependências.

[Manual técnico](LEIA-ME-LLM.md) · [Planejamento](ROADMAP.md) · [Histórico](CHANGELOG.md)

</details>

## Direitos de uso

A [Wild Bonds Community License 1.0](LICENSE) permite jogar, estudar, contribuir, fazer modificações privadas e incluir o JAR oficial intacto em modpacks gratuitos com créditos e link oficial. O [anexo de recursos criativos](ASSETS_LICENSE.md) detalha o uso de arte, capturas e vídeos. A republicação avulsa, a venda e a distribuição de versões modificadas exigem autorização, ressalvadas as permissões independentes aplicáveis.

[Créditos](CREDITS.md) · [Componentes de terceiros](THIRD_PARTY.md)

**PROJETO NÃO OFICIAL DE MINECRAFT. NÃO APROVADO PELA MOJANG OU MICROSOFT NEM ASSOCIADO A ELAS.** Consulte a [EULA](https://www.minecraft.net/eula) e as [diretrizes de uso](https://www.minecraft.net/usage-guidelines).
