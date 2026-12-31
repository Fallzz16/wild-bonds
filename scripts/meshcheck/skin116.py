"""Pintura por ilhas UV da Alpha 116. Rodar na raiz sobre a referência imutável 115."""
from pathlib import Path
import json,re
from PIL import Image

atlas=Path('docs/atlas-ia-115')
dest=Path('src/main/resources/assets/wildbonds/textures/entity')
cube=re.compile(r'\.uv\(\s*(\d+),\s*(\d+)\)\.cuboid\([^,]+,[^,]+,[^,]+,\s*(\d+),\s*(\d+),\s*(\d+)')
def parts(row):
    p=atlas/row['geometria']
    if p.suffix=='.json':
        for stage in json.loads(p.read_text()).values():
            for q in stage:
                yield q[:6]
    else:
        for block in re.split(r'(?=\b\w+\.addChild\(")',p.read_text('utf8')):
            m=re.match(r'(\w+)\.addChild\("(\w+)"',block)
            if m:
                bone=m[2] if m[1]=='root' else m[1]
                for uv in cube.findall(block):
                    yield (bone,*map(int,uv))

def mix(a,b,t):
    return tuple(round(i+(j-i)*t) for i,j in zip(a[:3],b[:3]))+(a[3],)

def paint(row):
    name=row['id']
    src=atlas/'texturas'/(name+'.png' if name!='aracnogolem' else 'aracnogolem/body.png')
    dst=dest/('mutations/'+src.name if name!='aracnogolem' else 'aracnogolem/body.png')
    im=Image.open(src).convert('RGBA')
    before=im.tobytes()
    pixels=im.load()
    seen=set()
    parents=set(row['pais'])
    feline=bool({'cat','ocelot'}&parents)
    piebald=bool({'cow','panda','mooshroom'}&parents)
    wool=bool({'sheep','llama','polar_bear'}&parents)
    marine=bool({'dolphin','squid','glow_squid','axolotl'}&parents)
    for bone,u,v,w,h,d in parts(row):
        if bone not in ('body','head','chassis','rump','ruff','ruffFace','ring','tail','quills','hind','fore','mantle','shell'):continue
        if (u,v) in seen:continue
        seen.add((u,v))
        collar=bone in ('ruff','ruffFace')
        if not collar and max(w,h,d)<4:continue
        for k,(dx,dy,ww,hh) in enumerate(((d,0,w,d),(d+w,0,w,d),(0,d,d,h),(d,d,w,h),(d+w,d,d,h),(2*d+w,d,w,h))):
            if min(ww,hh)<2:continue
            side=k in (2,4)
            for j in range(hh):
                for i in range(ww):
                    x,y=u+dx+i,v+dy+j
                    a=pixels[x,y]
                    if a[3]!=255 or max(a[:3])<28:continue
                    s=ww-1-i if k==4 else i
                    # Luz quente no dorso, sombra fria escalonada embaixo.
                    step=(s//3)%2 if ww>5 else 0
                    light=.055 if k==0 else -.085 if k==1 else -.145 if j==hh-1 else -.077 if j>=hh* .71-step*.45 else .06 if j==0 else 0
                    if collar:
                        light=[-.16,.04,.16][min(2,j)] if k>=2 else light
                        if j==1 and s%3==1:light=.15
                        a=mix(a,(231,221,171),.24 if j else .08)
                        if bone=='ruffFace' and k>=2:
                            # A pelagem se abre em duas pontas sob o olho, sem engrossar o maxilar.
                            tone=(159,193,179) if j==0 or j==2 and s==1 else (251,238,193)
                            a=mix(a,tone,.78 if feline else .41)
                            light=-.09 if j==0 else .055
                    if side and bone in ('body','rump','chassis') and ww>=5 and hh>=4:
                        if feline and j in (1+s%2,2+s%2) and s%5 in (1,2):light=-.33
                        elif piebald and (s*5//ww,j*4//hh) in ((1,1),(2,1),(1,2),(4,0),(4,1)):
                            light=-.23 if 'panda' in parents else .19
                        elif wool and j==hh//2+step:light=.13
                        elif marine and j==int(.65*hh)-step:light=.16
                    if bone=='head' and k==3 and ww>=7 and hh>=6:
                        if j==1 and min(i,ww-1-i) in (1,2):light=.095
                        if j==hh-2 and min(i,ww-1-i)<2:light=.105
                    if bone=='quills' and k==0:light=.12 if i==0 else -.14 if j>hh-3 else -.04
                    pixels[x,y]=mix(a,(255,239,189) if light>0 else (24,20,38),abs(light))
    if before==im.tobytes():return name
    im.save(dst)
    return None

if __name__=='__main__':
    rows=json.loads((atlas/'catalogo.json').read_text('utf8'))
    print("Sem pintura",list(filter(None,map(paint,rows))))
