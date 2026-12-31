"""Aplique aos Parts da 115, preservando ilhas, articulações e índices das demais peças."""
import re,math,json
from pathlib import Path
from collections import Counter

base=Path("docs/atlas-ia-115")
out=Path("src/client/java/dev/wildbonds/client")
facet=re.compile(r'(?m)^ +(\w+)\.addChild\("facet\d+",ModelPartBuilder\.create\(\)\s*\.uv\([^)]+\)\.cuboid\(([^)]+)\),ModelTransform.of\(([^)]+)\)\);\n')
counts=Counter()
def clean(m):
    bone,box,pose=m.groups()
    a=[float(x.strip('f')) for x in pose.split(',')]
    p,y,r=[round(math.degrees(v)) for v in a[3:]]
    y,r=abs(y),abs(r)
    w,h,d=map(int,box.split(',')[3:6])
    # Peças decorativas identificadas pelas assinaturas das séries de legado77 e origens76.
    if bone=='head' and (p,y,r)==(-16,12,5):return ''
    if bone not in ('body','abdomen'):return m[0]
    if (p,y,r)==(-14,12,10) and w in (3,5):return '' # segunda escápula
    if (p,y)==(-19,15) and d==5 and r in (16,6):return '' # gola de três mechas
    if (p,y)==(-19,8) and d==6 and r in (19,3):return ''
    if (p,y,r)==(4,6,12) and w==h==3:return '' # sombreado ventral
    if (p,y,r)==(-16,8,11) and w==2:
        # Manter as placas, reduzindo a altura para separar as arestas.
        return size(m,w,h,d,.83,.70,.95)
    if (p,y,r) in ((16,9,10),(-13,9,11),(9,11,13),(-13,9,16),(-13,12,16),(-13,15,16),
                    (-12,12,14),(-22,14,21),(-21,13,19),(-18,9,13),(-18,9,5),(-18,9,3)):
        return size(m,w,h,d,.87,.94,.91)
    if (p,y,r) in ((7,10,9),(10,13,21),(0,4,11),(-6,4,11),(0,12,11),(0,4,11),(-6,12,24),(-6,4,24)):
        return size(m,w,h,d,.89,.93,.88)
    return m[0]

def size(m,w,h,d,x,y,z):
    delta=','.join(f'{v*(k-1)*.5:.4f}f' for v,k in zip((w,h,d),(x,y,z)))
    return m[0].replace('),ModelTransform.of',',new Dilation('+delta+')),ModelTransform.of')

for row in json.loads((base/'catalogo.json').read_text('utf8')):
    f=base/row['geometria']
    if f.suffix!='.java':continue
    old=f.read_text('utf8')
    new=facet.sub(clean,old)
    if new!=old:
        target=out/f.name
        assert target.read_text('utf8') in (old,new),f
        target.write_text(new,encoding='utf8')
        counts['forms']+=1
        counts['removed']+=old.count('.cuboid(')-new.count('.cuboid(')
        counts['tuned']+=new.count('new Dilation(')-old.count('new Dilation(')
print(counts)
