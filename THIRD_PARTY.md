# Inventário de terceiros · Wild Bonds

O JAR distribuído não contém JARs aninhados, arquivos do Minecraft ou implementações de outros mods. O usuário precisa de uma instalação legítima de Minecraft Java. Os arquivos do jogo e os mundos locais de ensaio nunca fazem parte dos pacotes de código.

| Projeto | Versão | Uso e licença | Origem |
|---|---|---|---|
| Minecraft Java | 1.21.1 | Execução externa sob EULA da Mojang | https://www.minecraft.net/ |
| Fabric Loader | 0.16.14 | Carregador externo, Apache-2.0 conferida no JAR | https://maven.fabricmc.net/net/fabricmc/fabric-loader/0.16.14/ |
| Fabric API | 0.115.6+1.21.1 | API externa, Apache-2.0 conferida no JAR | https://maven.fabricmc.net/net/fabricmc/fabric-api/fabric-api/0.115.6+1.21.1/ |
| Fabric Loom | 1.10.5 | Plugin de build, projeto MIT | https://maven.fabricmc.net/net/fabricmc/fabric-loom/1.10.5/ |
| Yarn | 1.21.1+build.3 | Mapeamentos de desenvolvimento, CC0-1.0 | https://github.com/FabricMC/yarn |
| Fabric Example Mod | ramo 1.21.1 | Estrutura de referência CC0-1.0. Build adaptado ao Loom 1.10.5 e Yarn | https://github.com/FabricMC/fabric-example-mod/tree/1.21.1 |
| Gradle Wrapper | 8.12.1 | Scripts e wrapper oficiais incluídos nas fontes, Apache-2.0. Acompanham licença e avisos em docs | https://github.com/gradle/gradle/tree/v8.12.1 |
| JUnit Jupiter | 5.12.2 | Apenas testes, EPL-2.0 | https://docs.junit.org/5.12.2/user-guide/ |
| Amazon Corretto | 21.0.13.1 | JDK externo, GPLv2 com exceções conforme a distribuição | https://github.com/corretto/corretto-21 |
| Gson e DFU | fornecidos por Minecraft | JSON e codecs, sem redistribuição | https://github.com/google/gson e https://github.com/Mojang/DataFixerUpper |

O Wrapper usa o hash oficial da distribuição. O arquivo gradle.lockfile registra a resolução do classpath de testes. O inventário docs/DEPENDENCIAS.tsv registra os JARs obtidos pelo Gradle em um levantamento histórico de desenvolvimento, incluindo auxiliares de build, mapeamentos e transitivas. A presença na tabela não implica redistribuição. O Loom, as bibliotecas do Minecraft e os módulos Fabric são resolvidos dos repositórios correspondentes. O Loader fornece Mixin e MixinExtras. O Wild Bonds usa mixins próprios para alvos, condução, segurança e assentos. O protótipo geométrico usa a JOML do classpath de desenvolvimento, já inventariada em docs/DEPENDENCIAS.tsv. O JAR do mod não embute a biblioteca. A instrumentação de CPU do laboratório usa a extensão de gerenciamento do JDK, sem dependência adicional.

Use o Wrapper canônico com gradle/wrapper/gradle-wrapper.jar (SHA-256 2db75c40782f5e8ba1fc278a5574bab070adccb2d21ca5a6e5ed840888448046). As classes de testes, ferramentas de análise, o JDK e o jogo não são dependências para instalar o JAR.
Não foram adotados CCA, AWCAPI, bibliotecas de animação ou otimização. Não houve empacotamento de componentes de terceiros além do Wrapper no projeto de desenvolvimento.


Os arquivos originais do projeto seguem a [Wild Bonds Community License 1.0](LICENSE) e seu [anexo](ASSETS_LICENSE.md). As licenças independentes desta lista continuam em vigor. As licenças e os avisos do Wrapper acompanham os arquivos de desenvolvimento em docs/GRADLE-LICENSE.txt e docs/GRADLE-NOTICE.txt.
