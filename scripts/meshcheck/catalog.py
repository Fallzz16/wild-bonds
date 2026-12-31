"""Execute na raiz do Wild Bonds com Python, Pillow, NumPy e JAVA_HOME do JDK 21."""
from pathlib import Path
from collections import Counter
from concurrent.futures import ThreadPoolExecutor
from PIL import Image
import hashlib,json,os,numpy as np,re,shutil,subprocess,sys,zipfile

run=sys.argv[1]
root=Path('docs/atlas-ia-115')
src=Path('src')
c=src/'client/java/dev/wildbonds/client'
p=src/'main/java/dev/wildbonds/persistence'
a=src/'main/resources/assets/wildbonds'
lab=Path('run-lab')/run/'mod/screenshots'
def read(f):return f.read_text(encoding='utf8')
def write(f,s):f.write_text(s,encoding='utf8')
def dump(f,d):write(f,json.dumps(d,ensure_ascii=False,indent=2)+'\n')
for sub in ('fotos','texturas','geometria','codigo/cliente','codigo/regras','codigo/geradores','codigo/lab','fichas'):
    (root/sub).mkdir(parents=True,exist_ok=True)
log=read(Path(run+'.log'))
assert 'BUILD SUCCESSFUL' in log and 'GALLERY PASS 920' in log and 'EYE CHECK 11040 blocked 0' in log and 'WBEDGE ' not in log
labels=json.loads(read(a/'lang/pt_br.json'))
s=read(p/'Lineages.java')
lines={i:[u,v,int(g),int(h),int(t)] for i,u,v,g,h,t in re.findall(r'new Cross\("(\w+)","(\w+)","(\w+)",(\d+),(\d+),(\d+)\)',s)}
assert len(lines)==595
shared=set(re.findall(r'new Cross\("(\w+)"',s.split('// <linhagens74>')[1].split('// WB113 end')[0]))
assert len(shared)==460
extras={};origins={}
for epic,normal,parent,item in re.findall(r'new Variant\("(\w+)","(\w+)","(\w+)",(\w+)\)',s):
    origins[normal]=epic
    lines[normal]=lines[epic]
    extras[epic]=item.lower()
marine=set()
for id,partner,item in re.findall(r'\(Mutation\.(\w+), "(\w+)", Items\.(\w+),',read(p/'MarineEpic.java')):
    id=id.lower()
    lines[id]=['dolphin',partner,3,4,5]
    extras[id]=item.lower()
    marine.add(id)
groups={id:line.split()[0] for line in read(Path('scripts/familyaudit/grupos.txt')).splitlines() for id in line.split()[1:]}
bases={(id,baby):base for id,baby,base in re.findall(r'WBREF (\w+) (true|false) minecraft:(\w+)',log)}
assert len(lines)==603 and set(lines)==set(groups) and len(bases)==1206
temp=Path('build/qa/atlas-ia-115')
temp.mkdir(parents=True,exist_ok=True)
jdk=Path(os.environ['JAVA_HOME'])/'bin'
subprocess.run([jdk/'javac','-encoding','UTF-8','-d',temp,'src/main/java/dev/wildbonds/mount/HeritageFrame.java',c/'HeritageShape.java','scripts/meshcheck/AtlasGeometry.java'],check=True)
subprocess.run([jdk/'java','-cp',temp,'dev.wildbonds.client.AtlasGeometry',root/'geometria'],input=''.join(' '.join([i,*lines[i][:2]])+'\n' for i in sorted(shared)),text=True,check=True)
client='HeritageShape HeritageMesh HeritagePose MeshFinish MeshRelief FaceWindow CornerEye Gaze HybridSurfaces CoatPreview PigmentLayer MutationModels MarineModels IronSpiderModel NurseryModels FerrabrasModel CompanionMotion CompanionAnimator FamilyMotion GroundGait WallGait MotionStyle GroupStyle FrogLeap WingFlight BatFlight BeeFlight ParrotFlight ChickenMotion AnimalGesture AnimalRoutine AnimalRepertoire'.split()
for file in [c/(name+'.java') for name in client]+list(c.glob('*Parts.java'))+list(c.glob('*Clips.java')):
    shutil.copyfile(file,root/'codigo/cliente'/file.name)
for name in 'Lineages Mutation MarineEpic Genome Family Nursery Atlas Breeding Courtship'.split():
    shutil.copyfile(p/(name+'.java'),root/'codigo/regras'/(name+'.java'))
for name in 'linhagens74.py linhagens113.py Export74.java atlas74.py expressao.py pelagem.py mutations.py superficies.py origens76.py legado77.py camelos.py golem_art.py marine_art.py linhagens33.csv linhagens35.csv linhagens36.csv familyaudit/grupos.txt'.split():
    shutil.copyfile(Path('scripts')/name,root/'codigo/geradores'/Path(name).name)
for name in 'meshcheck/java/GroupStudio.java meshcheck/java/Telemetry.java meshcheck/java/Audit.java meshcheck/AtlasGeometry.java meshcheck/catalog.py meshcheck/qa.gradle heritage74/java/EyeCheck.java heritage74/java/VerifyMesh.java'.split():
    shutil.copyfile(Path('scripts')/name,root/'codigo/lab'/Path(name).name)
def row(i):
    u,v,g,h,t=lines[i]
    title=labels['entity.wildbonds.'+i]
    base=bases[i,'true']
    assert base==bases[i,'false']
    adult='fotos/'+i+'.png'
    baby='fotos/'+i+'-baby.png'
    for photo in [adult,baby]:
        f=lab/Path(photo).name
        with Image.open(f) as im:
            assert im.size==(640,480)
            ar=np.asarray(im.convert('RGB'))
            mask=np.any(ar!=ar[0,0],axis=2).reshape(2,240,2,320).transpose(0,2,1,3)
            assert mask.sum((2,3)).min()>200 and not mask[:,:,[0,-1],:].any() and not mask[:,:,:,[0,-1]].any(),i
        shutil.copyfile(f,root/photo)
    tex='texturas/'+i+'.png'
    if i=='aracnogolem':
        shutil.copytree(a/'textures/entity/aracnogolem',root/'texturas/aracnogolem',dirs_exist_ok=True)
        tex='texturas/aracnogolem/body.png'
    else:shutil.copyfile(a/'textures/entity/mutations'/Path(tex).name,root/tex)
    with Image.open(root/tex) as im:
        size=im.size
        colors=['#%02X%02X%02X'%rgb[:3] for n,rgb in sorted(im.convert('RGBA').getcolors(1<<24),reverse=True) if rgb[3]==255][:8]
    model='HeritageShape' if i in shared else 'IronSpiderParts' if i=='aracnogolem' else i.capitalize()+'Parts'
    rig='HeritagePose' if i in shared else 'IronSpiderModel' if i=='aracnogolem' else 'MarineModels' if i in marine else 'MutationModels'
    geo='geometria/'+i+'.json' if i in shared else 'codigo/cliente/'+model+'.java'
    js='codigo/cliente/'+rig+'.java'
    jr=js if i in marine else 'codigo/cliente/NurseryModels.java'
    assert (root/geo).is_file() and (root/js).is_file()
    kind='marinho épico' if i in marine else 'variante natural' if i in origins else 'cruza'
    tags={}
    if i in shared:
        data=json.loads(read(root/geo))
        for age,pieces in data.items():
            tags[age]=dict(Counter(q[0] for q in pieces))
    item=extras.get(i)
    note=' • Oferta especial de '+item if item else ''
    card=f"""# {title} · `{i}`

{u} × {v} · {kind}{note}\x20\x20
Linhagem `{origins.get(i,i)}` · Base de entidade `{base}` · Movimento `{groups[i]}`\x20\x20
Gestação, incubação e crescimento em dias de jogo — {g} / {h} / {t}

## Adulto

![Adulto](../{adult})

## Filhote

![Filhote](../{baby})

Leia em ordem de quadrantes — frente, três quartos frontal, perfil e três quartos traseiro elevado. A escala varia entre idades. Compare proporções internas.

[Geometria](../{geo}) · [Pose adulta](../{js}) · [Filhote](../{jr}) · [Textura {size[0]} × {size[1]}](../{tex})\x20\x20
Cores opacas frequentes no PNG original — {' · '.join(colors)}

[Guia de construção](../README.md) · [Índice](../INDICE.md)
"""
    write(root/'fichas'/(i+'.md'),card)
    return dict(id=i,nome=title,tipo=kind,linhagem=origins.get(i,i),pais=[u,v],oferta=item,base=base,grupo=groups[i],dias=dict(gestacao=g,incubacao=h,crescimento=t),adulto=adult,filhote=baby,textura=tex,resolucao=size,paleta=colors,geometria=geo,pose=js,juvenil=jr,pecas=tags)
with ThreadPoolExecutor(5) as pool:rows=list(pool.map(row,sorted(lines)))
dump(root/'catalogo.json',rows)
idx=['# Wild Bonds · 603 formas','', '[Guia](README.md) · [Catálogo para leitura por código](catalogo.json)','']
for group in sorted(set(groups.values())):
    idx.extend(['## '+group,'','| Referência | Pais | ID |','|---|---|---|'])
    for d in rows:
        if d['grupo']==group:idx.append('| [{nome}](fichas/{id}.md) | {pais[0]} × {pais[1]} | `{id}` |'.format(**d))
    idx.append('')
write(root/'INDICE.md','\n'.join(idx))
print('OK',len(rows),Counter(r['tipo'] for r in rows))
