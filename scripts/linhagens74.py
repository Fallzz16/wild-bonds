"""Gera as combinações da prévia 74. Execute na raiz do projeto com Python e Pillow."""
from pathlib import Path
from itertools import combinations
import atlas74
import json,random,re,unicodedata
p=Path('src/main/java/dev/wildbonds/persistence')
assets=Path('src/main/resources/assets/wildbonds')
old='cow mooshroom sheep pig horse goat turtle camel sniffer dolphin polar_bear panda strider spider iron_golem hoglin ravager'.split()
# Nomes em ordem de espécie anterior. Cada linha acrescenta uma coluna à tabela triangular.
raw="""
wolf BEEF 8 8996ab 303344 d7edea | Boiuna Amanital Lãobo Rosnado Galopim Penhasco Cascão Dunal Musgolobo Uivamar Neveiro Bicolor Centelha Teialobo Sentinela Presa Alcateia
cat COD 6 d99859 58343b f9e4ab | Mimosa Micolino Felpudo Rosado Félix Cabrito Quelino Areia Catnip Ronromar Nevado Xadrez Faúlha Gatunha Latão Javaliço Carranca Lince
fox SWEET_BERRIES 8 d55b2e 472938 fff1cd | Pintas Cantarelo Novilha Goiabada Trote Rupi Litoral Vulpes Outono Rapomar Ártica Carvão Fagulha Seda Cobre Espinho Zorra Guará Travesso
rabbit CARROT 5 c6a489 59404a f6dbca | Saltador Xampim Pompete Rosquinha Lebrão Pirueta Jabulebre Orelhudo Brotinho Ondinha Algodinho Pelúcio Brasa Rendinha Rebiteiro Dentuço Tremor Lupino Mingau Astuto
chicken WHEAT_SEEDS 5 ebdabb 753532 ffb434 | Carijó Cristela Penugem Torresmim Hipogalo Cocorico Casquinha Dromedário Plântula Marola Glacinho Dominica Vulcão Tecelão Bule Cristudo Estrondo Uivador Miau Penedo Saltito
bee DANDELION 6 e6a52e 422734 a2eee3 | Melado Esporinha Favo Melito Pégaso Ferrão Colmeia Néctar Pólen Espirro Geada Bombom Âmbar Vespa Dourado Lanceta Trovim Melobo Zumbido Melosa Dente-de-mel Apiário
armadillo SPIDER_EYE 8 bb7754 543940 e7ab76 | Tatuí Chapéu Carretel Bolota Cascavel Pedregulho Redoma Cantil Semente Arrebento Glacito Trufa Obsidiana Armadilha Blindado Couraçudo Cataclismo Guardião Bigode Castanha Bolinha Casca Cera
parrot MELON_SEEDS 7 d64345 243958 3dd6ae | Aramim Escarlate Pluma Goiabinha Aralazão Pico Arrecife Tucano Primavera Aramar Aurora Bambuara Fênix Aracara Araliga Arapresa Cacique Papalobo Penas Guariba Periquito Cacatua Aramel Aratu
llama HAY_BLOCK 6 d5b78f 704436 f5dfc2 | Cordilheira Morchela Caxemira Pingo Andino Cume Coralina Cáfila Jardim Brisa Alasca Monge Calor Fiapo Estanho Espora Cordão Aullama Linho Ruiva Velo Galharda Própolis Casulo Aralhama
ocelot SALMON 7 e1ac54 48302c a9cf65 | Malhação Pintarroxa Veludoz Roseta Jaguara Montara Jandaia Saara Selva Jaguamar Nival Yin Labareda Emboscada Bronze Feral Ruína Caçador Manchinha Rapintada Pulinho Plumagem Abelhara Tatuara Jaguari Suri
bat CHICKEN 8 685476 292139 ca81a3 | Noitinha Morcegal Luar Morcepor Alado Abismo Crepúsculo Mirante Sombra Sonar Eclipse Meia-noite Fumaça Viúva Ressonância Vampiro Terror Lua Morcê Morcefox Vesper Asa Névoa Caverna Noturno Capuz Pantera
frog SLIME_BALL 6 77ab61 284746 f5cd78 | Brejo Sapomelo Nuvem Charco Pântano Salto Lagoa Oásis-verde Vitória Nácar Degelo Nenúfar Magma Tarântula Sucata Brejal Abalo Latido Miado Fogo-fátuo Trampolim Girassol Melzinho Rolinho Ararã Lima Jaguatã Eco
cave_spider FERMENTED_SPIDER_EYE 10 33697a 19243f 70edd2 | Estalactite Bolor Fiação Farpa Pesadelo Agulha Caranguejo Ampulheta Líquen Medusa Cristal Nanquim Cinzas Tecelã Hematita Cutelo Ruptura Matilha Felina Furtiva Lebranha Ciscadora Marimbondo Carrapato Esmeralda Cordame Jaguaranha Penumbra Curare
"""
species=old.copy()
palette=dict(zip(old,"926345:382931:f2ddb8 bd3734:57252e:ffe3ad ebdcc6:755650:eee9d9 e59989:783847:ffc4ad 97603b:422838:efc981 e2d2ae:493739:be9062 659254:214d47:d2c762 d29654:6f3927:f4ce84 8d4132:405333:98c442 5ca3b7:244368:aee9de d6e4ef:364463:a4dcef e6dfcd:272333:8bc25d c44c38:462237:ffb642 50495b:20182e:ff4341 aebbb8:384550:d5ab45 96503d:422733:f9d18f 6a6766:262532:7ca7b2".split()))
diets={}
pairs=[('cow','mooshroom','Micélia')]
for line in raw.strip().splitlines():
    info,names=line.split('|')
    key,item,cost,*colors=info.split()
    diets[key]=(item,int(cost))
    palette[key]=':'.join(colors)
    assert len(names.split())==len(species),key
    pairs.extend((a,key,n) for a,n in zip(species,names.split()))
    species.append(key)
pt=dict(zip(species,'Vaca Coguvaca Ovelha Porco Cavalo Cabra Tartaruga Camelo Farejador Golfinho Urso-polar Panda Lavagante Aranha Golem-de-ferro Hoglin Devastador Lobo Gato Raposa Coelho Galinha Abelha Tatu Papagaio Lhama Jaguatirica Morcego Sapo Aranha-das-cavernas'.split()))
def slug(n):
    return unicodedata.normalize('NFD',n).encode('ascii','ignore').decode().lower().replace('-','_')
def rgb(s):return tuple(bytes.fromhex(s))
def mix(a,b,f):return tuple(round(x*(1-f)+y*f) for x,y in zip(a,b))
def atlas(key,a,b):
    rng=random.Random(key)
    A,D,T=map(rgb,palette[a].split(':'))
    B,E,U=map(rgb,palette[b].split(':'))
    dark=mix(D,E,.5)
    main=mix(A,B,rng.uniform(.34,.6))
    bib=mix(mix(T,U,.45),rgb('ffeacf'),.54)
    accent=U if b in ['cave_spider','bat','parrot','bee','frog'] else T
    atlas74.render(key,a,b,layouts[key],palette,base,main,bib,accent,assets)
    return bytes(main+accent).hex()

def base(a,b):
    parents=(a,b)
    if 'dolphin' in parents:return 'dolphin'
    if 'spider' in parents or 'cave_spider' in parents:return 'spider'
    for key in ('parrot','bee','bat'):
        if key in parents:return key
    if a in ('iron_golem','ravager'):return 'ravager'
    if a in ('camel','horse','sniffer'):return 'horse'
    if a=='mooshroom':return 'cow'
    if a in ('strider','hoglin'):return 'pig'
    if a=='turtle':return 'turtle'
    if a in old:return a
    if 'llama' in parents:return 'llama'
    for key in ('frog','rabbit','chicken','armadillo','wolf','ocelot','cat','fox'):
        if key in parents:return key
    raise ValueError(parents)
def inject(path,anchor,lines):
    f=p/(path+'.java')
    src=f.read_text(encoding='utf8')
    marker='    // <linhagens74'+('dietas' if 'Diet' in anchor else '')+'>'
    end='    // </linhagens74>'
    if marker in src:
        src=src[:src.index(marker)]+src[src.index(end,src.index(marker))+len(end)+1:]
    assert src.count(anchor)==1,anchor
    src=src.replace(anchor,marker+'\n'+'\n'.join(lines)+'\n'+end+'\n'+anchor)
    f.write_text(src,encoding='utf8')

def main():
    global layouts
    layouts=atlas74.regions(pairs,slug)
    lng=assets/'lang/pt_br.json'
    lang=json.loads(lng.read_text(encoding='utf8'))
    entries=[];types=[];colors=[];skills=[]
    existing=re.findall(r'new Cross\("(\w+)","(\w+)","(\w+)",(\d),(\d),(\d)\)',(p/'Lineages.java').read_text(encoding='utf8'))[:135]
    assert len(existing)==135
    ids={i for i,*_ in existing}
    allpairs={tuple(sorted(row[1:3])) for row in existing}
    guide=['# Guia das 435 cruzas · Wild Bonds 0.4.0-alpha.74','',
           'Use dois adultos comuns vinculados, macho e fêmea, a até oito blocos. Em pé, ofereça um ingrediente a cada um em até 30 segundos. Mantenha o primeiro ingrediente no mesmo espaço. A ordem dos pais é livre. A família de quem deu o primeiro item precisa ter vaga.','',
           'Para os novos pares com golfinho, a mãe terrestre fica na borda seca, a até seis blocos do ovo. A mãe golfinho permanece na água. Use a cesta para levar o ovo ao ninho. Os prazos contam dias com a área carregada. Os 30 pares da mesma espécie dão filhotes comuns e ficam fora da tabela.','',
           '## Novos progenitores','','| Animal | Doma | Ingrediente da cruza |','|---|---:|---|']
    foods='Carne-bovina-crua Bacalhau-cru Bagas-doces Cenoura Sementes-de-trigo Dente-de-leão Olho-de-aranha Sementes-de-melancia Fardo-de-feno Salmão-cru Frango-cru Bola-de-slime Olho-de-aranha-fermentado'.split()
    for (key,(item,cost)),food in zip(diets.items(),foods):
        guide.append(f'| {pt[key]} | {cost} | {food.replace("-"," ")} |')
    guide+=['','## Pares e prazos','','| Nº | Nome | Pais | Ninho | Gestação / incubação / crescimento | ID |','|---:|---|---|---|---|---|']
    def row(i,a,b,g,h,t):
        name=lang['entity.wildbonds.'+i]
        if i in ('altaneiro','glaciarca','coralume'):name={'altaneiro':'Cavalo-serrano','glaciarca':'Urso-montês','coralume':'Golfinho-de-casco'}[i]+' / '+name
        guide.append(f'| {len(guide)-start+1} | {name} | {pt[a]} × {pt[b]} | {"Piscina" if "dolphin" in (a,b) else "Terra"} | {g} / {h} / {t} | {i} |')
    start=len(guide)
    for line in existing:row(*line)
    for a,b,n in pairs:
        i=slug(n)
        assert i not in ids and tuple(sorted((a,b))) not in allpairs,i
        allpairs.add(tuple(sorted((a,b)))); ids.add(i)
        kind=base(a,b)
        g=2 if a in ('ravager','iron_golem','hoglin','sniffer') or b=='cave_spider' else 1
        h=2 if g==2 or kind in ('bat','parrot','bee','dolphin','spider','horse','polar_bear','panda') else 1
        t=h+1
        types.append(f'    {i.upper()}("{i}", EntityType.{kind.upper()}, true),')
        entries.append(f'        new Cross("{i}","{a}","{b}",{g},{h},{t})')
        colors.append(f'            Map.entry("{i}",0x{atlas(i,a,b)}L),')
        focus={'dolphin':'A','spider':'N','bat':'L','bee':'H','parrot':'F','ravager':'B'}.get(kind,'GISVBL'[(species.index(a)+species.index(b))%6])
        skills.append(f'        Map.entry("{i}",new Skill("Dom de {n}",Focus.{focus})),')
        lang['entity.wildbonds.'+i]=n
        lang[f'item.wildbonds.{i}_spawn_egg']='Ovo gerador de '+n
        (assets/'models/item'/f'{i}_spawn_egg.json').write_text('{"parent":"minecraft:item/template_spawn_egg"}\n')
        row(i,a,b,g,h,t)
    assert allpairs==set(combinations(sorted(species),2))
    inject("Lineages",'        Map.entry("cow",new Diet',[f'        Map.entry("{k}",new Diet({food},{cost})),' for k,(food,cost) in diets.items()])
    inject("Lineages",'        /* Fim da lista */',[',\n'.join(entries)])
    inject("Mutation",'    NAUTILARCA(',types)
    inject("HybridEgg",'            Map.entry("geiser"',colors)
    inject("Talents",'        Map.entry("geiser"',skills)
    lng.write_text(json.dumps(lang,ensure_ascii=False,indent=2)+'\n',encoding='utf8')
    Path('docs/CRUZAS-74.md').write_text('\n'.join(guide)+'\n',encoding='utf8')
    print('OK',len(ids),'linhagens |',len(pairs),'novas')
if __name__=='__main__': main()
