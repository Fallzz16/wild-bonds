# Cortejo em WB-A01

Use somente uma cópia limpa do instantâneo do laboratório em `run-lab/NOME/snapshot/WB-A01`, com nome de execução inédito. O controlador confere a pasta, a seed e o mundo antes de criar o cenário. O teste usa o JDK 21 e o Wrapper descritos em BUILD.md.

```
.\gradlew.bat --offline -I scripts/courtcheck/qa.gradle runBenchmark -PwbRun=NOME -PwbQuick=true -Pquality=1 "-Pcases=floresta curral margem asas colmeia guara"
```

A câmera, a posição inicial, o vínculo, os sexos, os alimentos e a interação dos adultos são automatizados. As entidades respondem pelo controlador de produção. O ensaio usa o jogador em criativo e chama o evento de uso no servidor. Os GameTests conferem o custo em sobrevivência. A câmera externa fica no cliente e não direciona os animais.

Cada `WBPAIR` informa cena, tick, etapas dos dois, posições relativas ao cenário e ângulos do corpo. `WBRESULT` informa o tick de confirmação (zero para falha) e se os dois continuavam vivos antes da troca de cena. A confirmação das cruzas de espécies diferentes marca o início da gestação. No caso de formas híbridas iguais, ela marca o nascimento direto.

O perfil 0 registra até um quadro a cada quatro ticks. O perfil 1 registra até um por tick. As capturas ficam em `mod/screenshots`. Use `movie.py` com FFmpeg, o caminho da execução, um destino MP4 e segmentos `cena:inicio:fim`. O vídeo utiliza o quadro mais próximo quando o cliente perde um tick, sem interpolação artificial. O laboratório roda com o som desabilitado.

Para validar a retomada do cavalo, inclua `curral` na seleção. No tick 28 o cenário ativa a pastagem por uma vez. `WBGRAZE resumedCourtship=true` indica que dois ticks depois a pastagem estava desativada e o par continuava no encontro. Este estímulo pertence apenas ao laboratório.
