# Conferência do Atlas 82

Use o Java 21 e o ambiente Gradle do projeto. O laboratório usa uma cópia descartável do cenário WB-A01, separada da instância de jogo. Antes de executar, defina o nome de uma nova pasta em `$rodada` e copie o cenário de referência para `run-lab/$rodada/snapshot/WB-A01`. A partir da raiz do projeto, no PowerShell 7, execute

```powershell
.\gradlew.bat --offline --console=plain build runBenchmark -I scripts/atlas82/qa.gradle -PwbBench=mod "-PwbRun=$rodada" *> "run-lab/$rodada/atlas.log"
python -X utf8 scripts/verify.py "run-lab/$rodada/atlas.log"
python -X utf8 scripts/atlas82/check.py "run-lab/$rodada" "run-lab/$rodada/atlas.log"
python -X utf8 scripts/atlas82/gallery.py "run-lab/$rodada" "run-lab/$rodada"
```

O cenário cria uma família de demonstração com dois ramos conhecidos para Luna e um ramo incompleto para Lume. O cliente clica no filhote, retorna à mãe, consulta os registros, relê uma nota e percorre a lista por páginas após a renderização. As capturas ficam em `mod/screenshots`. A varredura da lista confirma que o cliente conseguiu percorrê-la. Confira o enquadramento visualmente nas capturas.

Para reproduzir os desenhos da interface e as miniaturas de inventário, execute `python -X utf8 scripts/naturalista82.py` com Pillow instalado. A semente é fixa. O gerador da prévia 81 chama esse mesmo arquivo após gerar a bancada, os volumes e as receitas.
