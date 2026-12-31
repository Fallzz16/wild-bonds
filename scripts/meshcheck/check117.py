"""Conferir as duas idades e os modos de cada família e limitar o delta do JAR à arte."""
import json,sys
from pathlib import Path
from zipfile import ZipFile
from collections import Counter

rows=json.loads(Path('docs/atlas-ia-115/catalogo.json').read_text('utf8'))
expected=set()
for row in rows:
    group=row['grupo']
    modes={'walk','run'}
    if group in ('bat','parrot','bee','chicken'):modes.add('fly')
    if group=='turtle':modes.add('swim')
    if group=='dolphin' or row['id'] in ('aracnolula','nautilarca'):modes={'swim'}
    for baby in ('false','true'):
        for mode in modes:expected.add((row['id'],baby,mode))

def scan(run):
    data={}
    for line in Path(run+'.log').read_text('utf8',errors='replace').splitlines():
        if 'WBMOVE ' not in line:continue
        name,age,mode,frames,changes,hits,bad,example=line.split('WBMOVE ')[1].split()
        key=(name,age,mode)
        assert key not in data and frames=='24' and changes=='23',key
        data[key]=int(hits)
    return data
a,b=scan('motion117a'),scan(sys.argv[1])
assert b.keys()==expected,(expected-b.keys(),b.keys()-expected)
common=set(a)&set(b)
print(len(b)*24,Counter(k[2] for k in b))
for data in (a,b):
    print(len(common),sum(data[k] for k in common),sum(data[k]>0 for k in common))
print('total',sum(b.values()),Counter({k:n for k,n in b.items() if n}).most_common(12))
if len(sys.argv)>2:
    root=Path('build/libs')
    allowed=set('ArieteParts CaldeiraParts CanteiroParts CapuchoParts EscudoParts OasisParts EremitaParts AlgodaoParts CampinoParts ChifrudoParts FloronteParts JardineiroParts JavardoParts MusganteParts TerrarioParts TroncoParts TrufaoParts UrucumParts HeritageShape NurseryModels HybridSurfaces'.split())
    with ZipFile(root/'wildbonds-0.4.0-alpha.116.jar') as prev,ZipFile(root/'wildbonds-0.4.0-alpha.117.jar') as now:
        assert set(prev.namelist())==set(now.namelist())
        for key in now.namelist():
            if key=='fabric.mod.json' or now.read(key)==prev.read(key):continue
            assert key.startswith('dev/wildbonds/client/') and Path(key).stem.split('$')[0] in allowed,key
        print('PASS animation, IK, textures & server binary identity')
