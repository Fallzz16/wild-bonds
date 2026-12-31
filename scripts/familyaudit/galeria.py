"""Cruzas lidas do cliente, com os grupos definidos na revisão das fotografias."""
from pathlib import Path
from collections import Counter
import base64, csv, io, json, re, sys
here = Path(__file__).resolve().parent
root = here.parents[1]
folder = Path(sys.argv[1]).resolve() / 'mod' / 'screenshots'
out = Path(sys.argv[2]).resolve()
out.mkdir(exist_ok=True, parents=True)
docs = root / 'docs' / 'animation'
code = root / 'src/main/java/dev/wildbonds/persistence'
lang = json.loads((root/'src/main/resources/assets/wildbonds/lang/pt_br.json').read_text('utf8'))
def title(k):
    return lang['entity.wildbonds.' + k]

# Nome no Atlas, linguagem corporal e sugestão de movimento.
profiles = {}
for row in """armadillo|Tatu|Placas sobre o dorso e corpo compacto|Passos baixos
bat|Morcego|Asa de membrana com dedos longos e orelhas altas|Voo de membrana
bee|Abelha|Abdômen largo, antenas e asas translúcidas com nervuras|Voo pairado
camel|Camelo|Pernas altas e dorso com corcova|Passada longa
cat|Gato|Perfil felino curto e cauda que acompanha a curva|Passo flexível
cave_spider|Aranha das cavernas|Oito patas articuladas e placas de tom mineral|Oito apoios ágeis
chicken|Galinha|Bico e postura de ave com pernas finas|Passo bípede
cow|Vaca|Tronco retangular no alto de quatro pernas retas|Marcha de casco
dolphin|Golfinho|Perfil hidrodinâmico, nadadeiras laterais e cauda|Nado caudal
fox|Raposa|Cauda volumosa e focinho fino sobre patas leves|Corrida baixa
frog|Sapo|Olhos altos, maxilar largo e pernas traseiras dobradas sob o corpo|Salto em terra
goat|Cabra|Perfil compacto, fronte marcada e cascos firmes|Passo em desnível
hoglin|Hoglin|Cabeça baixa e presas que projetam o peso à frente|Investida baixa
horse|Cavalo|Pescoço destacado, linha dorsal comprida e pernas altas|Passo, trote e galope
iron_golem|Golem de ferro|Placas pesadas e tronco maciço com juntas marcadas|Marcha com inércia
llama|Lhama|Porte alto, pescoço erguido e membros compridos|Marcha alta
mooshroom|Coguvaca|Volume bovino com cogumelos no dorso|Marcha de casco
ocelot|Jaguatirica|Silhueta felina alongada, apoio leve e cauda de equilíbrio|Passo furtivo
panda|Panda|Corpo arredondado e patas largas sob um dorso baixo|Balanço lateral
parrot|Papagaio|Asas de penas, face de ave e cauda de leme|Voo de penas
pig|Porco|Corpo baixo e focinho largo à frente das patas curtas|Trote curto
polar_bear|Urso-polar|Ombros largos e quatro patas pesadas sob o tronco longo|Marcha de urso
rabbit|Coelho|Traseiras recolhidas, corpo compacto e orelhas longas|Salto elástico
ravager|Devastador|Ombros altos, fronte robusta e quatro apoios grossos|Marcha pesada
sheep|Ovelha|Manto espesso e patas estreitas sob o tronco|Passo ovino
sniffer|Farejador|Dorso extenso e focinho projetado perto do solo|Marcha de farejo
spider|Aranha|Tronco suspenso entre quatro pares de patas laterais|Oito apoios
strider|Lavagante|Tronco em bloco acima de duas pernas|Passada alta
turtle|Tartaruga|Carapaça rente ao chão e nadadeiras em leque|Braçada e arrasto
wolf|Lobo|Focinho canino, orelhas triangulares e postura de trote|Trote canino""".splitlines():
    key, name, feature, gait = row.split('|')
    profiles[key]=dict(name=name,feature=feature,gait=gait)

notes = {
    'vulcao':'O bico, as asas e a crista dão a expressão da galinha. A marcha precisa de quatro apoios.',
    'fornalha':'O corpo blindado fica sobre duas pernas. A silhueta alta mantém os apoios do lavagante.',
    'bule':'O bico e a crista acompanham um tronco blindado com quatro patas grossas.',
    'rebiteiro':'As orelhas e a dobra traseira lembram o coelho. As placas e o tronco pesado sugerem marcha com impulsos curtos.',
    'algodinho':'Patas grandes e ombros altos de urso. Orelhas e dobra dos pés traseiros lembram o coelho.',
    'pelucio':'O volume do panda domina a silhueta baixa, com pés traseiros longos e orelhas eretas.',
    'saltito':'O apoio central em duas pernas finas é de ave. Rever o impulso de coelho na passagem para o passo.',
    'tremor':'Ombros de devastador sobre quatro extremidades robustas. As orelhas ficam como traço do coelho.',
    'xampim':'Quatro patas sob o corpo volumoso com cogumelos. Considerar o peso do dorso ao sair do repouso.',
    'aracnogolem':'A couraça é de ferro. As oito patas sustentam o tronco entre duas fileiras laterais.',
    'bastiao':'A armadura lembra um golem. O peso desce em quatro pernas grossas e há chifres à frente.',
    'coralume':'Por baixo do casco e dos corais há um focinho comprido, duas nadadeiras e uma cauda propulsora.',
    'marinho':'A carapaça acompanha o dorso de um nadador com focinho longo e nadadeira caudal.',
    'abissal':'A cauda comanda o nado. Na margem, as patas laterais exigem outro esquema de apoio.',
    'altaneiro':'Chifres em espiral sobre um pescoço alto. Pernas compridas e cauda de equino.',
    'serrano':'Pescoço erguido e crina comprida. Os pequenos chifres ficam como detalhe da cabra.',
    'glaciarca':'Patas largas com garras e ombros de urso, sob uma coroa de gelo.',
    'montes':'Apoios baixos com garras largas, dorso longo e chifres de cabra.',
    'cerdoso':'O focinho lembra o porco. O pescoço alto, os cascos e a cauda favorecem o galope.',
    'bamburso':'O focinho curto, os ombros redondos e a máscara unem o volume do urso ao perfil do panda.',
    'malhado':'Focinho suíno sobre pernas altas e retas com cascos. O corpo sugere uma passada bovina.',
    'boiuna':'Orelhas em ponta, patas largas e cauda de lobo. A pelagem malhada vem da vaca.',
    'micelia':'Manchas bovinas sob uma fileira de cogumelos bem visível no dorso.',
    'vespa':'Oito patas abertas sustentam o corpo. Listras, antenas e asas ficam como detalhes de abelha.',
    'pegaso':'Asas de nervuras claras e abdômen listrado dominam a silhueta. A crina vem do cavalo.',
    'guara':'A cauda em pincel e o focinho afilado pesam a favor da raposa. A estrutura também admite trote canino.',
    'nevoa':'Abdômen listrado e membranas transparentes. A cabeça preserva as orelhas de morcego.',
    'noturno':'As orelhas altas e as asas largas com nervuras lembram o morcego. Bico e penacho vêm do papagaio.',
    'tecela':'Oito apoios e placas azuladas típicas das formas cavernícolas. Os pais têm a mesma estrutura de marcha.',
    'aracnolula':'Os braços longos e articulados sugerem gestos de aranha. O deslocamento é aquático e exige animação própria.',
    'nautilarca':'O casco define a referência visual. A concha em espiral avança de costas e os tentáculos ficam livres.',
    'mosassauro':'Cabeça alongada, nadadeiras e cauda comprida. A propulsão lateral exige uma curva própria.',
    'cacharonte':'Cabeça volumosa, peitorais curtas e cauda horizontal. O corpo pede ondulação de grande amplitude.',
    'rasgamar':'Barbatana dorsal alta, cauda vertical e mandíbula larga. O impulso é lateral.',
    'brejo':'Os olhos ficam acima da boca larga e as traseiras estão dobradas. As orelhas bovinas acompanham o salto.',
    'sapomelo':'A traseira dobrada, os olhos altos e a boca larga sustentam o salto mesmo com os cogumelos no dorso.',
    'nuvem':'Sob a lã há um corpo baixo com traseiras dobradas, cabeça achatada e olhos altos.',
    'charco':'O tronco baixo termina em pernas traseiras dobradas. A cabeça achatada domina o perfil do porco.',
    'pantano':'O rosto é de sapo, mas as pernas altas e o pescoço comprido favorecem a marcha equina. Rever o salto automático.',
    'salto':'Os chifres acompanham o crânio achatado. As traseiras dobradas concentram a impulsão.',
    'lagoa':'As nadadeiras achatadas e o casco rente ao chão favorecem braçadas. O sapo aparece nos olhos.',
    'oasis_verde':'Corcova e pernas compridas mantêm a linha do camelo. A mandíbula e os olhos são de sapo.',
    'vitoria':'Dorso de jardim e três pares de apoios. A boca larga é de sapo. Preservar os apoios centrais durante a marcha.',
    'nacar':'A cauda e as nadadeiras comandam a silhueta. A cabeça de sapo segue o eixo de nado.',
    'degelo':'Traseiras dobradas e maxilar largo sob um tronco pesado. Aterrissagem com absorção longa.',
    'nenufar':'Máscara de panda sobre a boca larga. A traseira está recolhida para o impulso.',
    'magma':'As franjas laterais acompanham o quadril baixo. As traseiras dobram para o impulso.',
    'tarantula':'Oito patas laterais formam a base. A cabeça de sapo não muda a sequência de contatos.',
    'sucata':'A couraça metálica acompanha uma postura agachada. O impulso precisa acomodar o volume maior.',
    'brejal':'As presas emolduram a boca larga e a traseira recolhida favorece um salto baixo.',
    'abalo':'O corpo maciço cobre pernas traseiras dobradas. Usar salto pesado com recuperação longa.',
    'latido':'Cauda comprida de lobo, mas focinho achatado e patas dobradas junto ao ventre.',
    'miado':'Orelhas curtas de gato sobre olhos salientes. Traseiras comprimidas sob um dorso baixo.',
    'fogo_fatuo':'A cauda de raposa equilibra o salto. O corpo fica comprimido sobre os pés traseiros.',
    'trampolim':'Os dois pais saltam. A cabeça larga e a postura baixa favorecem o ciclo do sapo.',
    'girassol':'Duas pernas finas e asas curtas pedem apoio de ave. O focinho largo permanece um detalhe.',
    'melzinho':'Abdômen listrado e asas com nervuras dominam o corpo. O maxilar e os olhos são de sapo.',
    'rolinho':'As placas acompanham a curvatura do dorso. Os pés largos e a dobra traseira favorecem o salto.',
    'arara':'As asas de penas e o penacho orientam os gestos. A cabeça baixa guarda o traço anfíbio.',
    'lima':'Pescoço erguido, pernas altas e linha de dorso de lhama. O rosto do sapo fica como acento.',
    'jaguata':'A cauda delgada acompanha o quadril baixo. As traseiras dobradas sustentam o salto.',
    'eco':'Orelhas altas e membranas largas dão o contorno do morcego. Os olhos altos preservam o sapo.',
    'curare':'Oito patas e placas em arco dominam a leitura da cabeça de sapo. Manter os contatos de aranha.',
}

from zipfile import ZipFile, ZIP_DEFLATED
from itertools import combinations

def label(k):
    return profiles[k]['name']

def family(k):
    return ('golem' if k=='iron_golem' else k.replace('_','-'))+'-like'

foods = dict(BEEF='Carne bovina crua',COD='Bacalhau cru',SWEET_BERRIES='Bagas doces',
    CARROT='Cenoura',WHEAT_SEEDS='Sementes de trigo',DANDELION='Dente-de-leão',
    SPIDER_EYE='Olho de aranha',MELON_SEEDS='Sementes de melancia',HAY_BLOCK='Fardo de feno',
    SALMON='Salmão cru',CHICKEN='Frango cru',SLIME_BALL='Bola de slime',
    FERMENTED_SPIDER_EYE='Olho de aranha fermentado',WHEAT='Trigo',GOLDEN_CARROT='Cenoura dourada',
    SEAGRASS='Erva marinha',CACTUS='Cacto',TORCHFLOWER_SEEDS='Sementes de flor-tocha',
    BAMBOO='Bambu',WARPED_FUNGUS='Fungo distorcido',IRON_INGOT='Barra de ferro',
    CRIMSON_FUNGUS='Fungo carmesim')
gifts = dict(BLUE_ICE='8 blocos de gelo azul', FEATHER='48 penas', PRISMARINE_SHARD='24 fragmentos de prismarinho',
    HEART_OF_THE_SEA='1 coração do mar', ECHO_SHARD='4 fragmentos de eco', GLOW_INK_SAC='32 bolsas de tinta brilhante',
    PRISMARINE_CRYSTALS='24 cristais de prismarinho', NAUTILUS_SHELL='8 conchas de náutilo')
lin=(code/'Lineages.java').read_text('utf8')
mar=(code/'MarineEpic.java').read_text('utf8')
pairs={k:(a,b) for k,a,b in re.findall(r'new Cross\("(\w+)","(\w+)","(\w+)",',lin)}
assert len(pairs)==435 and {frozenset(p) for p in pairs.values()}==set(map(frozenset,combinations(profiles,2)))
for k,f in re.findall(r'Map.entry\("(\w+)",new Diet\((\w+),',lin):
    profiles[k]['food']='Cogumelo vermelho' if k=='mooshroom' else foods[f]
    profiles[k]['family']=family(k)
assert all('food' in p for p in profiles.values())
variants={}
offers={}
for key,common,parent,gift in re.findall(r'new Variant\("(\w+)","(\w+)","(\w+)",(\w+)\)',lin):
    variants[common]=key
    offers[key]=(parent,gifts[gift])
marine=set()
for name,b,g in re.findall(r'\b(\w+)\(Mutation\.\w+, "(\w+)", Items\.(\w+),',mar):
    key=name.lower()
    marine.add(key)
    pairs[key]=('dolphin',b)
    offers[key]=('dolphin',gifts[g])
assert len(variants)==3 and len(offers)==8 and len(marine)==5 and len(pairs)==440

groups={}
for line in (here/'grupos.txt').read_text('utf8').splitlines():
    group,*ids=line.split()
    for key in ids:
        assert key not in groups, key
        assert group in pairs[variants.get(key,key)], key
        groups[key]=group
assert set(groups)==set(pairs)|set(variants)
assert set(groups.values())==set(profiles)
assert set(notes)<=set(groups),set(notes)-set(groups)
with (folder/'fotos.tsv').open(encoding='utf8') as f:
    shots=list(csv.DictReader(f,delimiter='\t'))
index={s['arquivo']:s for s in shots}
references=[*profiles,'ferrabras']
pics={}
entries=[]
overrides={'aracnolula':'Nado com braços articulados','nautilarca':'Nado de costas com a concha à frente',
    'mosassauro':'Nado com ondulação lateral','cacharonte':'Nado com batida vertical da cauda',
    'rasgamar':'Nado com impulso lateral','vulcao':'Passada com quatro apoios','abissal':'Nado e apoio lateral na margem'}
for i,key in enumerate([*pairs,*variants,*references],1):
    form=variants.get(key,key)
    p=pairs.get(form,())
    category=('Progenitor' if key in profiles else 'Mecânico' if not p else
        'Natural' if key in variants else 'Épico marinho' if key in marine else
        'Épico' if key in offers else 'Comum')
    g=groups.get(key,key if key in profiles else '')
    base=index[key]['base']
    name=label(key) if key in profiles else title(key)
    for young in ([False,True] if p else [False]):
        for front in [False,True]:
            file=key+('-filhote' if young else '')+('-frente' if front else '')
            s=index[file]
            assert (s['forma'],s['natural'],s['filhote'],s['pai_a'],s['pai_b'],s['base'])==(
                form,str(key in variants).lower(),str(young).lower(),*(p or ('','')),base),file
            assert int(s['margem'])>0,file
            png=(folder/(file+'.png')).read_bytes()
            assert png[16:24]==bytes.fromhex('00000280000001e0') and png[-8:-4]==b'IEND',file
            pics[file]=png
    # Triagem estática de HeritageShape, aplicável às linhagens expandidas com sapo ou coelho.
    hop=bool(set(p)&{'frog','rabbit'}) and not set(p)&{'dolphin','spider','cave_spider','parrot','bat','bee','turtle'}
    review=hop and g not in ('frog','rabbit')
    gift=''
    if key in offers:
        recipient,item=offers[key]
        gift=f'{label(recipient)} · {item}'
    elif any(set(p)==set(pairs[k]) for k in offers):
        gift='Sem oferta especial'
    note=notes.get(key,'')
    if key=='abissal':
        note+=' Algumas pontas finas parecem soltas na vista oblíqua.'
    if key in ('trovim','dourado','bombom','geada'):
        note='Na vista oblíqua há uma fresta entre os segmentos das patas dianteiras. Conferir as juntas em movimento.'
    if key=='ferrabras':
        note='Montaria mecânica. Fora das cruzas e dos 30 grupos biológicos.'
    entries.append(dict(i=i,key=key,id=form,name=name,group=g,base=base,parents=p,
        cross=' × '.join(map(label,p)),category=category,check=key in ('abissal','trovim','dourado','bombom','geada'),gift=gift,note=note,review=review,
        gait=overrides.get(key,profiles[g]['gait'] if g else 'Marcha mecânica')))
assert set(pics)==set(index) and len(pics)==len(shots)==1834
hybrids=[e for e in entries if e['parents']]
byGroup={g:[e for e in hybrids if e['group']==g] for g in profiles}
assert {e['key'] for e in hybrids if e['review'] and 'frog' in e['parents']}=={'vitoria','lima','girassol','pantano','oasis_verde'}
print(len(hybrids),'fichas,',len(pics),'fotos. Menor margem',min(int(s['margem']) for s in shots))
print('Rever salto',[(e['name'],e['group'])for e in entries if e['review']])
print('Grupos',Counter(groups.values()))

rows=io.StringIO(newline='')
w=csv.writer(rows,delimiter=';')
w.writerow(['Nº','Nome','ID da foto','ID de registro','Tipo','Grupo visual','Família','Progenitor A','Ingrediente A',
    'Progenitor B','Ingrediente B','Oferta antes da cruza','Base do retrato','Movimento sugerido',
    'Rever salto','Conferir encaixe','Observação individual','Adulto ¾','Adulto frontal','Filhote ¾','Filhote frontal'])
def subdir(e):
    return ('Hibridos/'+family(e['group']) if e['parents'] else 'Referencias')+'/'
for e in hybrids:
    a,b=e['parents']
    w.writerow([e['i'],e['name'],e['key'],e['id'],e['category'],label(e['group']),family(e['group']),
        label(a),profiles[a]['food'],label(b),profiles[b]['food'],e['gift'],e['base'],e['gait'],
        'Sim' if e['review'] else '', 'Sim' if e['check'] else '',e['note'],
        *[subdir(e)+e['key']+s+'.png' for s in ['','-frente','-filhote','-filhote-frente']]])
table=rows.getvalue().encode('utf-8-sig')
intro="""# Wild Bonds · Famílias visuais

## O que foi fotografado

O laboratório WB-A01 registrou **1.834 fotos de 474 fichas**. Há 435 pares distintos entre 30 progenitores, mais cinco épicos marinhos com registro próprio. Três registros também têm formas naturais com outro nome. Isso dá **440 IDs e 443 aparências de híbridos**. Cada aparência tem duas vistas de adulto e duas de filhote. Os 30 progenitores adultos e o Ferrabrás mecânico têm duas fotos de referência cada.

O cliente montou cada retrato com `Atlas.portrait` e ajustou a escala individualmente para caber em 640 × 480. As imagens mostram proporções do corpo, sem uma escala comum de altura. É uma amostra por idade e forma nomeada. As variações individuais de cor, sexo, equipamento e postura não foram enumeradas.

## Como ler os grupos

A primeira pista foi o que sustenta ou impulsiona o corpo, como patas, asas e nadadeiras. Em seguida vieram o volume do tronco, a postura, a cabeça e a cauda. A cruza vem de `Lineages` e `MarineEpic`. Os ingredientes seguem `Lineages.ingredient`. O tipo de entidade que o cliente usa no retrato aparece à parte no CSV.

O grupo é uma sugestão de repertório visual para o [plano das 50 animações por família](PLANO-50-ANIMACOES-POR-FAMILIA.md). O movimento precisa respeitar os apoios e o meio de cada modelo. Por exemplo, os braços da Aracnolula lembram os da aranha, mas ela nada. O Nautilarca fica com os animais de casco e requer nado de costas. A classificação não altera o jogo.

## Grupos

| Família | Progenitor visual | IDs | Fichas | Traço de referência |
|---|---|---:|---:|---|"""
lines=[intro]
for g,animals in byGroup.items():
    lines.append(f"| {family(g)} | {label(g)} | {len(set(e['id'] for e in animals))} | {len(animals)} | {profiles[g]['feature']} |")
lines+=['','## Saltos a conferir','',
    'Das 29 cruzas com sapo, 17 têm postura de salto de sapo. As outras 12 têm outra anatomia predominante. A regra de `HeritageShape.hopper` inclui sapo e coelho quando não há voo, nado, casco de tartaruga ou marcha de aranha. `HeritagePose` usa uma meia onda de seno e exclui esses modelos de um trecho da marcha com IK. Isso sugere onde investigar os saltos curtos. As fotos estáticas não medem o ciclo nem validam os contatos em movimento.','']
for parent in ['frog','rabbit']:
    lines.append('- **'+label(parent)+'** · '+', '.join(e['name'] for e in hybrids if e['review'] and parent in e['parents'])+'.')
lines+=['','## Encaixes a conferir','',
    'Na vista oblíqua adulta, Bombom, Dourado, Geada e Trovim mostram pequenas frestas entre segmentos das patas. No Abissal, algumas pontas finas parecem soltas. São observações de projeção e pose que exigem outra vista ou movimento para confirmar a causa.','',
    '## O mesmo casal pode gerar aparências diferentes','',
    'Em pé, dê a oferta especial ao adulto indicado antes de alimentar o par. Para o resultado comum ou natural, use os ingredientes da cruza sem uma oferta reservada. Os ingredientes de cada pai estão no CSV e nas fichas da galeria.','',
    '| Par | Resultado | Oferta |','|---|---|---|']
for e in sorted((e for e in hybrids if e['gift']),key=lambda e:(sorted(e['parents']),e['key'] in offers)):
    lines.append(f"| {e['cross']} | {e['name']} | {e['gift']} |")
lines+=['','## Fichas por família','','Cada linha agrupa os dois estágios do mesmo modelo. O número corresponde à galeria e ao [CSV](FAMILIAS-VISUAIS.csv).']
for g,animals in byGroup.items():
    lines+=['',f'### {label(g)} · {len(animals)}','',profiles[g]['feature']+'.','',
        '| Nº | Modelo | Cruza | Movimento sugerido | Observação |','|---:|---|---|---|---|']
    for e in animals:
        obs=e['note']+(' Rever a seleção do salto.' if e['review'] else '')
        lines.append(f"| {e['i']:03} | {e['name']} (`{e['key']}`) | {e['cross']} | {e['gait']} | {obs.strip()} |")
summary='\n'.join(lines)+'\n'
portable=summary.replace('[plano das 50 animações por família](PLANO-50-ANIMACOES-POR-FAMILIA.md)','plano das 50 animações por família')
for dest in [docs,out]:
    (dest/'FAMILIAS-VISUAIS.csv').write_bytes(table)
    (dest/'FAMILIAS-VISUAIS.md').write_text(summary if dest==docs else portable,encoding='utf8')
with ZipFile(out/'Fotos-Wild-Bonds.zip','w',compression=ZIP_DEFLATED,compresslevel=1) as z:
    z.writestr('FAMILIAS-VISUAIS.csv',table)
    z.writestr('FAMILIAS-VISUAIS.md',portable)
    z.write(folder/'fotos.tsv','fotos.tsv')
    locations={e['key']:subdir(e) for e in entries}
    for file,photo in pics.items():
        z.writestr(locations[file.split('-')[0]]+file+'.png',photo)

template=(here/'galeria.html').read_text('utf8')
def asjs(obj):
    return json.dumps(obj,ensure_ascii=False,separators=(',',':')).replace('<','\\u003c')
page=template.replace('/*FICHAS*/',asjs(entries)).replace('/*GRUPOS*/',asjs(profiles))
head,tail=page.split('<!--FOTOS-->')
with (out/'Familias-Wild-Bonds.html').open('w',encoding='utf8') as f:
    f.write(head)
    for k,png in pics.items():
        f.write(f'<script type="text/plain" id="png-{k}">'+base64.b64encode(png).decode()+'</script>\n')
    f.write(tail)
