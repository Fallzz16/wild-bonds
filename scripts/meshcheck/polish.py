"""Triagem de volume por osso, sem alterar o jogo ou os PNGs."""
from pathlib import Path
import json,re,math,shutil
from collections import defaultdict,Counter
D=Path('docs/atlas-ia-115')
def read(f):return f.read_text('utf8')
def save(f,s):f.write_text(s,encoding='utf8')
def java(f):
    s=read(f)
    for parent,node,content in re.findall(r'(\w+)\.addChild\("([^"]+)"\s*,(.*?);',s,re.S):
        joint=node if parent=='root' else parent
        trans=re.search(r'ModelTransform.of\(([^()]+)\)',content)
        pivot=[0]*3 if parent=='root' or not trans else values(trans[1])[:3]
        for dims in re.findall(r'\.cuboid\(([^)]+)',content):
            a=values(dims.split('new ')[0])[:6]
            if len(a)==6:yield joint,[pivot[i]+a[i]+a[i+3]/2 for i in range(3)],a[3:]
def values(s):return [float(x) for x in re.findall(r'-?\d+(?:\.\d+)?',s)]
def inspect(parts):
    by=defaultdict(list)
    for bone,pt,sz in parts:
        if bone.lower() in ['eyes','iris','orbit','focusl','focusr','harness','saddle','armor','rider','bridle','socket','lens','sensor','hinge','pollen','jaw','jewels','guard']:continue
        if min(sz)<=0:continue
        by[bone].append((pt,sz))
    result={}
    for bone,boxes in by.items():
        links=[]
        for j,(p,a) in enumerate(boxes):
            if min(a)>3:continue
            for k,(q,b) in enumerate(boxes[:j]):
                if min(b)<=3 and math.dist(p,q)<=.50*(math.hypot(*a)+math.hypot(*b)):
                    links.append((j,k))
        if links:result[bone]=len(links)
    return dict(sorted(result.items(),key=lambda e:-e[1])[:4])
def advice(r):
    parents=set(r['pais'])
    tips=[]
    for candidates,tip in [
        ('bee','Unificar o tufo da gola por lado. Pintar a transição clara, preservar a dobradiça, as nervuras e o ferrão.'),
        ('wolf fox cat ocelot sheep polar_bear panda llama','Resolver a pelagem em massas largas e reservar uma ponta para a mudança de direção do pelo.'),
        ('horse donkey camel','Ligar a crina à curva do pescoço. Manter a base das orelhas livre ao abaixar a cabeça.'),
        ('cow mooshroom goat hoglin ravager','Separar bem a raiz de cada chifre ou presa. Marcar os anéis na pintura.'),
        ('turtle armadillo iron_golem','Escolher uma placa principal e pintar as juntas internas. Manter o recorte externo e a leitura da armadura.'),
        ('squid glow_squid axolotl dolphin','Afinar a união da nadadeira ou do apêndice com o tronco. Pintar marcas repetidas e preservar os segmentos móveis.'),
        ('parrot chicken bat allay','Agrupar penas ou membranas por plano. Preservar a abertura do punho e a borda que muda durante o voo.'),
        ('spider cave_spider','Manter espaço negativo entre as patas. Pintar anéis das juntas sem engrossar os segmentos da IK.'),
        ('pig rabbit frog','Manter o focinho e o contorno do olho livres. Pintar a transição entre bochecha e mandíbula.'),
        ('sniffer strider','Agrupar tufos por direção de crescimento e pintar os fios intermediários.')]:
        if parents.intersection(candidates.split()):tips.append(tip)
    if r['tipo']=='marinho épico':tips=['Conservar a escala e a silhueta do épico. Rever só o relevo secundário entre articulações.']
    return tips
rows=json.loads(read(D/'catalogo.json'))
index=['# Triagem de relevo por forma','','[Como interpretar](POLIMENTO.md) · [Guia](README.md)','','A contagem estima proximidade local. Um número alto pede inspeção, sem determinar uma remoção. As colunas indicam o osso com mais pares próximos.','','| Forma | Grupo | Adulto | Filhote |','|---|---|---|---|']
def label(v):return next((f"{k} ({n})" for k,n in v.items()),'—') if v is not None else 'Ver foto'
for r in rows:
    f=D/r['geometria']
    if f.suffix=='.json':
        checks={age:inspect((q[0],q[6:9],[q[3+i]*q[12+i] for i in range(3)]) for q in pieces if q[15]=='cubo') for age,pieces in json.loads(read(f)).items()}
    else:checks={'adulto':inspect(java(f)),'filhote':None}
    r['triagem']=checks
    r['sugestoes']=advice(r)
    assert r['sugestoes']
    title=f"[{r['nome']}](fichas/{r['id']}.md)"
    index.append(f"| {title} | {r['grupo']} | {label(checks['adulto'])} | {label(checks['filhote'])} |")
    card=D/'fichas'/(r['id']+'.md')
    s=read(card).split('## Revisão de relevo')[0]+'## Revisão de relevo\n\n'
    for age,v in checks.items():
        text='Consultar a foto e a rotina juvenil.' if v is None else ', '.join(f'{k} ({n})' for k,n in v.items()) or 'Sem pares na triagem'
        s+=f"- **{age.capitalize()}** · {text}\n"
    s+='\n[Propostas para avaliar](../POLIMENTO.md) · A contagem indica proximidade, não defeitos confirmados.\n\n'
    save(card,s+'\n'.join('- '+t for t in r['sugestoes'])+'\n')
save(D/'catalogo.json',json.dumps(rows,ensure_ascii=False,indent=2)+'\n')
save(D/'TRIAGEM.md','\n'.join(index)+'\n')
shutil.copyfile('scripts/aracnogolem.py',D/'codigo/geradores/aracnogolem.py')
shutil.copyfile(__file__,D/'codigo/lab/polish.py')
print(len(rows),rows[1]['triagem'],Counter(k for r in rows for k in list(r['triagem']['adulto'])[:1]).most_common(10))
