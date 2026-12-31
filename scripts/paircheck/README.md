# Varredura de cortejo

Use o ambiente de BUILD.md com uma cópia descartável e exclusiva de WB-A01 em `run-lab/<nome>/snapshot/WB-A01`. Os dados de mundo são locais. O laboratório recusa outros mundos e servidores dedicados. Cada execução precisa de uma pasta nova, inclusive depois de corrigir o código. Os arquivos de monitoramento e as classes em bench ficam fora do mod.

No PowerShell, a partir da raiz do projeto, substitua `verpares` pelo nome da nova pasta. Use Java 21 e o cache do projeto. Para testar só uma seleção, acrescente por exemplo `"-Pcases=guara algodao"` e omita a verificação integral e o vídeo completo.

```powershell
.\gradlew.bat --offline --console=plain -I scripts/paircheck/qa.gradle runBenchmark -PwbRun=verpares -PwbQuick=true -Pquality=0 *> verpares.log
python -X utf8 scripts/paircheck/scan.py verpares
python -X utf8 scripts/paircheck/turns.py verpares
python -X utf8 scripts/paircheck/verify_pairs.py verpares
python -X utf8 scripts/paircheck/grid.py verpares
python -X utf8 scripts/paircheck/gallery.py video-verpares.mp4 verpares
```

O processamento usa Python, Pillow, NumPy, a fonte Bahnschrift do Windows e FFmpeg. O scanner guarda as medições por lote em masks. Aguarde o final da gravação antes de analisar. Nomes de execuções adicionais no fim do comando gallery substituem as entradas correspondentes pelos casos posteriores bem-sucedidos.

O servidor usa as 435 entradas de Lineages.ALL. Há até 30 duplas por lote, com um tutor simulado por dupla, ofertas pelo evento normal e posições preparadas. O campo tem piso plano e uma margem com dois blocos de água para as combinações com golfinho. Um em cada quatro índices terrestres começa mais perto. As posições, os ângulos e as caixas vêm do servidor a cada três ticks. A confirmação verifica os dois adultos vivos, as duas porções consumidas e a forma registrada no início da gestação.

O cliente renderiza os mesmos adultos sincronizados em duas camadas ortográficas, com escala e centro comuns. O monitor amostra a partir de quatro ticks por captura. O scanner recompõe as silhuetas, conta pixels comuns e mede a separação em cada linha. As folhas contacts mostram o maior contato ou uma pose intermediária por dupla. A galeria sincroniza aproximação e resposta de cada dupla para comparação. A filmagem em perspectiva usa outro laboratório, em scripts/courtcheck.

A projeção lateral detecta risco de sobreposição. Uma asa passando à frente de um focinho pode cobrir o mesmo pixel sem tocar nele em três dimensões. Uma caixa livre tampouco prova que as pontas da malha estão livres. Revise esses casos visualmente.
