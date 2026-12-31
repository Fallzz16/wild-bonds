"""Expansão 113. Executar da raiz com JAVA_HOME apontando ao JDK 21."""
import json, re, sys, hashlib
from pathlib import Path
from itertools import combinations
from linhagens74 import species, palette, slug, pt, rgb, mix, p, assets, atlas74
# Colunas na ordem histórica (linhagens74.species), depois as desta expansão.
rows="""
axolotl TROPICAL_FISH 5 f28f9d 80364e ffd995 Axolote
Atol Carminato Flutuã Porcolote Potro-d'água Serraguelra Cágaxol Dromeduna Turfeiro Axomar Geleira-rosa Bambrosa Caldeirinha Branquiar Ferro-lótus Navalote Rebentação Lobolote Mialote Rubiguelra Pingo-rosa Cristalina Zumbrânquia Escamote Plumágua Guirlanda Pintalote Sonolote Anuro Véu-de-gruta
donkey GOLDEN_CARROT 5 938073 423638 ecd5aa Burro
Carreiro Boletim Veludo-pardo Tranqueira Almocreve Alpinista Casco-duro Arrieiro Raizeiro Balseiro Nevoeiro Mascavo Escória Cangalha Tropeiro Queixudo Pedreira Guardião-pardo Soneca Astúcia Lebreiro Esporim Melgueiro Couraceiro Cantador Serrilha Jaguarete Cavernoso Brejinho Tecelão-pardo Guelreiro
squid INK_SAC 6 465979 202338 dd926f Lula
Mugimar Chapéu-marinho Novemar Tinteiro Hipotinta Tridente Escudo-marinho Reservatório Lodo-fundo Esguicho Barba-de-gelo Monge-azul Fumarola Oitamar Âncora Presamar Naufrágio Uivo-azul Ronrom-de-mar Raposépia Orelha-de-mar Cristamar Mel-de-tinta Couraça-azul Tucamar Borla Onça-marinha Abissino Sapotinta Gruta-marinha Pluma-de-sal Burramar
glow_squid GLOW_INK_SAC 6 138990 123150 9fffe2 Lula-brilhante
Lucerna Rubiluz Lã-de-lua Opalino Maré-alta Farol Carapaça-lunar Miraluz Recife-luz Douramar Boreália Máscara-lunar Magmaluz Oito-luzes Estaleiro Presa-luz Relâmpago Sirilume Olho-de-lua Faguluz Lebre-lunar Facho Vitral Granada Penas-de-luz Véu-lunar Pintaluz Noctiluca Pirilampo Cristal-de-gruta Anêmona-luz Luarino Lusco-fusco
allay AMETHYST_SHARD 6 4fcadf 26477e c6fff2 Allay
Sino-de-vento Amanhecer Nimbo Assobio Zéfiro Cume-azul Casco-celeste Brisa-quente Orvalho Canto-de-mar Nevada Harmonia Estrela-de-fogo Harpista Diapasão Clarim Estrondo-azul Uivento Serenata Vulpaluz Algodão-do-céu Alvorada Zunido Casulo-azul Arco-íris Carilhões Jaguavento Sussurro Canto-de-chuva Ressonante Flor-de-vento Mensageiro Marulho Constelação
""".replace("Potro-d'água","Potro-dágua")
pairs=[]
diets={}
for attr,labels in zip(*[iter(rows.strip().splitlines())]*2):
    b,item,count,*colors,name=attr.split()
    assert len(species)==len(labels.split()),(b,len(labels.split()))
    diets[b]=(item,count)
    palette[b]=':'.join(colors);pt[b]=name
    pairs.extend((a,b,n) for a,n in zip(species,labels.split()))
    species.append(b)
water={'dolphin','axolotl','squid','glow_squid'}
def body(a,b):
    if {a,b}&water:return 'dolphin','dolphin'
    if a in ('cave_spider','spider'):return 'spider',a
    if a in ('parrot','bee','bat'):return a,a
    if b=='allay':return 'bat','bat'
    if a in ('frog','rabbit','turtle'):return a,a
    return 'horse','horse'
def write(f,s):
    f.write_text(s,encoding='utf8')
def insert(f,marker,anchor,data):
    s=f.read_text('utf8')
    tag='    // '+marker
    s=re.sub(tag+' begin\n.*?'+tag+' end\n','',s,flags=re.S)
    assert s.count(anchor)==1,(f,anchor)
    write(f,s.replace(anchor,tag+' begin\n'+data+'\n'+tag+' end\n'+anchor))
client=Path('src/client/java/dev/wildbonds/client')
groups=Path('scripts/familyaudit/grupos.txt')
tests=Path('src/test/java/dev/wildbonds/client')
def main():
    old=(p/'Lineages.java').read_text('utf8').split('// WB113 begin')[0]
    existing=re.findall(r'new Cross\("(\w+)","(\w+)","(\w+)"',old)
    keys=[slug(n) for a,b,n in pairs]
    assert len(existing)==435 and len(set(keys))==160
    collision=set(keys)&{i for i,a,b in existing}
    assert not collision,collision
    assert {tuple(sorted((a,b))) for _,a,b in existing}|{tuple(sorted((a,b))) for a,b,n in pairs}==set(combinations(sorted(species),2))
    if '--list' in sys.argv:return
    layouts=atlas74.regions(pairs,slug)
    lng=assets/'lang/pt_br.json';lang=json.loads(lng.read_text('utf8'))
    entries=[];types=[];colors=[];skills=[];traits={}
    guide=['# As 160 cruzas da prévia 113', '', 'Esta atualização leva o Wild Bonds a 35 progenitores e 595 cruzas comuns. Os cinco épicos marinhos continuam separados. O peixe tropical é alimento do axolote.', '', '| Progenitor | Item de cortejo | Doma ou vínculo padrão |', '|---|---|---|', '| Axolote | Peixe tropical | 5 porções |', '| Burro | Cenoura dourada | Montaria até aceitar o cavaleiro |', '| Lula | Bolsa de tinta | 6 porções |', '| Lula-brilhante | Bolsa de tinta brilhante | 6 porções |', '| Allay | Fragmento de ametista | 6 presentes de aproximação |', '', 'Para axolotes e lulas, examine o adulto atordoado com a mão vazia e ofereça as porções. Para pares de terra e água, aproxime os adultos em uma margem baixa. Oitamar é a cruza comum de aranha com lula. Aracnolula continua épica.']
    guide+=['','Ofereça o item a cada adulto vinculado, sem agachar. Use a cesta para recolher o ovo e coloque-o no ninho indicado. A mãe precisa ficar livre e a até seis blocos do ninho durante a incubação.','','O cortejo usa uma porção de cada adulto. Os prazos abaixo contam dias de jogo com a área carregada.','','| Nº | Híbrido | Pais | Ninho | Gestação / incubação / crescimento | Identificador |','|---:|---|---|---|---|---|']
    for index,(a,b,n) in enumerate(pairs):
        i=slug(n)
        kind,group=body(a,b)
        traits.setdefault(group,[]).append(i)
        g=2 if a in ('ravager','iron_golem','hoglin','sniffer','polar_bear','cave_spider') else 1
        h=2 if g==2 or kind not in ('rabbit','frog','turtle') else 1
        if a in ('squid','glow_squid') or i=='oitamar':h=3
        t=h+1
        types.append(f'    {i.upper()}("{i}", EntityType.{kind.upper()}, true),')
        entries.append(f'        ,new Cross("{i}","{a}","{b}",{g},{h},{t})')
        A,D,T=map(rgb,palette[a].split(':'));B,E,U=map(rgb,palette[b].split(':'))
        salt=hashlib.sha256(i.encode()).digest()
        main=mix(A,B,.30+salt[0]*.0013)
        bib=mix(mix(T,U,.45),rgb('ffeacf'),.54)
        accent=U if b in ('glow_squid','allay') else mix(T,U,.32)
        atlas74.render(i,a,b,layouts[i],palette,body,main,bib,accent,assets)
        colors.append(f'            Map.entry("{i}",0x{bytes(main+accent).hex()}L),')
        focus={'axolotl':'HAG','squid':'ANI','glow_squid':'LAV','donkey':'GSV','allay':'FLH'}[b][salt[1]%3]
        skills.append(f'        Map.entry("{i}",new Skill("Dom de {n}",Focus.{focus})),')
        lang['entity.wildbonds.'+i]=n
        lang[f'item.wildbonds.{i}_spawn_egg']='Ovo gerador de '+n
        write(assets/'models/item'/f'{i}_spawn_egg.json','{"parent":"minecraft:item/template_spawn_egg"}\n')
        guide.append(f'| {436+index} | {n} | {pt[a]} × {pt[b]} | {"Piscina" if kind=="dolphin" else "Terra"} | {g} / {h} / {t} | {i} |')
    insert(p/'Lineages.java','WB113diet','        Map.entry("cow",new Diet','\n'.join(f'        Map.entry("{k}",new Diet({food},{cost})),' for k,(food,cost) in diets.items()))
    for target,anchor,lines in [('Lineages','        /* Fim da lista */',entries),('Mutation','    NAUTILARCA(',types),('HybridEgg','            Map.entry("geiser"',colors),('Talents','        Map.entry("geiser"',skills)]:
        insert(p/(target+'.java'),'WB113',anchor,'\n'.join(lines))
    write(lng,json.dumps(lang,ensure_ascii=False,indent=2)+'\n')
    write(Path('docs/CRUZAS-113.md'),'\n'.join(guide)+'\n')
    lines=groups.read_text('utf8').splitlines()
    for j,line in enumerate(lines):
        group,*before=line.split()
        if group not in traits:continue
        before=[x for x in before if x not in keys]
        names=before+traits[group]
        lines[j]=' '.join([group,*names])
        clip=dict(bat='BatFlight',bee='BeeFlight',parrot='ParrotFlight',frog='FrogLeap').get(group)
        if clip:
            f=client/(clip+'.java')
            write(f,re.sub(r'(?s)FORMS=Set.of\(.*?\);','FORMS=Set.of('+','.join(map(json.dumps,names))+');',f.read_text('utf8')))
            f=tests/(group.title()+'MotionTest.java')
            write(f,re.sub(r'assertEquals\(\d+,'+clip+r'\.FORMS.size\(\)\)',f'assertEquals({len(names)},{clip}.FORMS.size())',f.read_text('utf8')))
        else:
            f=client/'GroupStyle.java'
            write(f,re.sub(r'(^    '+group.upper()+r'\(.*?,")([^"]+)',lambda m:m[1]+' '.join(names),f.read_text('utf8'),flags=re.M))
    write(groups,'\n'.join(lines)+'\n')
    print('160 atlas, 595 pares', {k:len(v) for k,v in traits.items()})
if __name__=='__main__':main()
