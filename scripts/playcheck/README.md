# Testes no mundo WB-A01

Use uma cópia limpa de WB-A01 em run-lab/NOME/snapshot/WB-A01 para cada execução. O teste modifica a cópia e exige o seed do laboratório. Execute na raiz do projeto com Java 21.

```
.\gradlew.bat --offline -I scripts/playcheck/qa.gradle runBenchmark -PwbRun=NOME -PwbQuick=true
```

A lista padrão percorre os 30 grupos e casos extras. Para selecionar cenários, acrescente por exemplo `"-Pcases=saltador ride-fiandeira swim-boto"`. Use `-Prider=true` para terceira pessoa nas montarias. O modo de câmera externa não mostra o jogador local.

As capturas vêm do framebuffer do mundo. WBPOS registra, a cada cinco ticks, a cena, o tick, x, altura relativa à pista, z, água, presença do piloto, vida do alvo e instante do golpe. WBFRAME registra cena, tick, clipe, influência da IK de solo, chão, água, apoios e passageiro. Valores negativos de clipe indicam inatividade ou ausência de trilha. O valor -1 de apoios indica ausência do controlador genérico naquele quadro. Aranhas adultas usam o sistema próprio.

Os comandos são automatizados. Há auxílio de velocidade para aproximar o animal e dano de contato atribuído ao animal se ele não tiver ataque nativo ou se a tentativa falhar. Isso exercita a sincronização visual, sem avaliar a autonomia da IA ou o balanceamento de dano. O controlador de câmera e a leitura dos apoios ficam apenas no conjunto bench.
