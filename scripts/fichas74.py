"""Ficha por animal, vinculada às capturas e à ordem de Lineages."""
from linhagens74 import pairs, base, pt, slug
from pathlib import Path

out="""# Wild Bonds · Animação das 300 linhagens da prévia 74

## Direção e leitura das fichas

`HeritageShape` separa a geometria do adulto e a do filhote. A cabeça do filhote ocupa uma fração maior do corpo, as pernas são mais curtas e a pupila é maior. A colocação dos olhos junto ao rosto, o reflexo, a piscada e a direção do olhar usam `Gaze` e as cores de `expressao.py`. A textura de cada par reúne as duas idades e usa os tons de `pelagem.py`.

O campo **Base** indica quem controla a física e as opções de montaria. As asas decorativas de uma forma terrestre não habilitam voo. Os estados são combinados em `HeritagePose` com o ritmo de deslocamento e o porte do animal. A parada reduz a amplitude dos membros. A cauda, a respiração, a mandíbula e as orelhas acompanham o repouso, o olhar e a ação. A fase da respiração varia por indivíduo. O colo recolhe os membros e a cabeça do bebê. A eclosão e o salto de crescimento seguem os relógios de `FirstSteps`.

| Movimento | Entrada e saída | Conferir durante a partida |
|---|---|---|
| Passos | Alternância por lado e fileira de patas. O apoio usa GroundGait quando disponível. | Curvas, degraus, galope, selas e carga. |
| Saltos | Impulso nas patas de trás e inclinação do corpo durante o deslocamento. | Contato e recuperação no pouso. |
| Voo | Asas abrem no ar. As pontas acompanham com atraso. O morcego bate mais devagar que a abelha. | Decolagem, pouso e faixa de voo. |
| Aranha | O adulto acompanha as cadeias de WallGait. O pequeno usa articulações mais curtas. | Passagem do chão para a parede e o teto. |
| Nado | Corpo e cauda ondulam com fases diferentes. | Curva, superfície e retorno à água. |
| Tartaruga | As nadadeiras dianteiras e traseiras alternam braçadas. | Mudança entre terra e água. |

## Conferência por par

Cada linha corresponde a dois modelos conferidos no cliente e ao ciclo de nascimento e crescimento exercitado no servidor. A foto indica a cena de grupo no laboratório WB-A01. A fileira da frente ocupa as posições 1 a 5 e a do fundo 6 a 10, da esquerda para a direita. A conferência de estrutura verifica articulações, limites e cobertura de textura. Os demais estados da tabela acima ainda precisam de observação individual em partida.

| Nº | Nome | Pais | Base | Movimento | Porte e ritmo | Foto e posição |
|---:|---|---|---|---|---|---|
"""
for i,(a,b,n) in enumerate(pairs):
    s={a,b}
    mode=('Nado' if 'dolphin' in s else 'Aranha' if s&{'spider','cave_spider'} else
          'Voo' if s&{'bat','bee','parrot'} else 'Tartaruga' if 'turtle' in s else
          'Saltos' if s&{'rabbit','frog'} else 'Passos')
    rhythm=('Coelho, rápido' if 'rabbit' in s else 'Pesado, lento' if s&{'polar_bear','panda','iron_golem','ravager'}
            else 'Felino, rápido' if 'ocelot' in s else 'Alto, amplo' if mode in ('Passos','Saltos') and s&{'llama','camel','horse'}
            else 'Sapo, pausado' if 'frog' in s else 'Regular')
    out+=f'| {136+i} | {n} | {pt[a]} × {pt[b]} | {pt[base(a,b)]} | {mode} | {rhythm} | {2+i//10} · {1+i%10} |\n'
Path('docs/animation/FICHAS-74.md').write_text(out,encoding='utf8')
