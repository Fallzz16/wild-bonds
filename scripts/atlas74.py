"""As 300 pelagens novas usam as mesmas rampas, pinceladas, pupilas e UV das anteriores."""
import os, tempfile, subprocess
from pathlib import Path
from functools import lru_cache
from PIL import Image
import expressao
from pelagem import natural, shades

def regions(pairs,slug):
    java=Path(os.environ['JAVA_HOME'])/'bin'
    Path('build').mkdir(exist_ok=True)
    with tempfile.TemporaryDirectory(dir='build') as build:
        subprocess.run([str(java/'javac'),'-encoding','UTF-8','-d',build,
            'src/main/java/dev/wildbonds/mount/HeritageFrame.java','src/client/java/dev/wildbonds/client/HeritageShape.java','scripts/Export74.java'],check=True)
        layout=subprocess.run([str(java/'java'),'-cp',build,'dev.wildbonds.client.Export74'],
            input=''.join(f'{slug(n)} {a} {b}\n' for a,b,n in pairs),text=True,capture_output=True)
        if layout.returncode:raise RuntimeError(layout.stderr)
        return dict((line.split()[0],line.split()[1:]) for line in layout.stdout.splitlines())

def style_of(a,b,key):
    for animal,pattern in [('armadillo','mail'),('ocelot','spots'),('spider','streak'),('cave_spider','streak'),('turtle','scutes'),
        ('sniffer','garden'),('strider','ember'),('sheep','fleece'),('polar_bear','winter'),('llama','fleece'),
        ('cow','pied'),('mooshroom','pied'),('pig','bib'),('camel','dunes'),('panda','bib'),('iron_golem','mail'),('wolf','saddle')]:
        if animal in (a,b):return pattern
    return ('saddle','spots','streak','bib','winter','dapple')[sum(map(ord,key))%6]

@lru_cache(maxsize=50000)
def color_index(pattern,material,face,x,y,w,h):
    seed=(x*3643+y*2797+x*y*167+w*311+h*7)%941
    t=natural('coat',material,face,x,y,w,h,seed,{'coat':{'padrao':pattern}})
    return expressao.relief(t,'wild_'+material,face,x,y,w,h)

def render(key,a,b,layout,palette,base,main,bib,accent,assets):
    A,D,T=map(bytes.fromhex,palette[a].split(':'))
    B,E,U=map(bytes.fromhex,palette[b].split(':'))
    def mix(x,y,v):return bytes(round(i*(1-v)+j*v) for i,j in zip(x,y))
    parents=(a,b)
    pattern=style_of(a,b,key)
    tone=mix(D,E,.48)
    # O lombo, a anca e as bochechas passam por uma cor comum.
    if 'fox' in parents:main=mix(main,bytes.fromhex('d96931'),.48)
    if 'wolf' in parents and 'fox' not in parents:main=mix(main,bytes.fromhex('91867d'),.18)
    if 'parrot' in parents:main=mix(main,B if b=='parrot' else A,.32)
    if 'mooshroom' in parents:main=mix(main,bytes.fromhex('ab392f'),.3)
    if 'dolphin' in parents:main=mix(main,A,.43)
    if 'cave_spider' in parents:main=mix(main,B,.4)
    pale=mix(bib,bytes.fromhex('fce6bd'),.47)
    inks=[main,tone,pale,accent,mix(A,main,.46),mix(B,main,.44),D,E,
          bytes.fromhex('28212a'),bytes.fromhex('e8e4d2'),bytes.fromhex('e6a140'),bytes.fromhex('865037'),
          mix(main,tone,.51),mix(main,pale,.44),T,U,accent,bytes.fromhex('ae8256'),bytes.fromhex('624636'),bytes.fromhex('d08a76')]
    inks.extend([ink for ink in (tone,accent)])
    inks.extend([bytes.fromhex('578044'),bytes.fromhex('eb6b51')])
    inks.extend(map(bytes.fromhex,('392626','bb7833','eac483')))
    ramps=[list(map(bytes.fromhex,shades(bytes(c).hex()).split())) for c in inks]
    iris=expressao.palette(key,{key:{'base':a,'par':b}},None,False)
    if 'cave_spider' in parents:iris.update(zip('abcde',expressao.IRIS['lagoa'].split()))
    if 'ocelot' in parents or 'cat' in parents:iris.update(zip('abcde',expressao.IRIS['verde'].split()))
    iris={k:bytes.fromhex(c) for k,c in iris.items()}
    def pixel(group,c,side,x,y,w,h):
        if group in ('armRoot','armEnd','armBend','paw','gill'):
            v=3+(side=='top')-(side=='bottom')+(x==0 and y==0)
            if group=='gill' and c==19:v+=1
            if group.startswith('arm') and 'glow_squid' in parents and (x+y*3)%5==4:
                return ramps[15][5]
            return ramps[c][min(6,v)]
        if 'allay' in parents and group in ('wing','quills') and c not in (27,28):
            if (x+2*y)%9==0:return ramps[2][5]
            return ramps[15 if y==0 and c!=7 else c][3+(side=='top')+(x==w-1)]
        if group=='body' and w>6 and h>4 and side in ('left','right'):
            if 'glow_squid' in parents and (x-2*(y//2))%7 in (1,2) and y%4==2:
                return ramps[15][4+x%2]
            if 'axolotl' in parents and y<3 and (x-y)%6 in (1,2):return ramps[5][3+y]
            if 'donkey' in parents and (x==w//3 or y==0):return ramps[6][3]
        if c in (27,28):
            if side not in ('top','bottom'):return (0,0,0,0)
            # Veias radiais, aro de âmbar e células de cor herdada.
            t=x/(w-1)
            p=(y if side=='top' else h-1-y)
            mid=h*(.22+.31*t)
            rad=h*(.105+.32*(max(0,1-((t-.58)/.58)**2)**.6))*min(1,(1-t)*7+.16)
            dist=rad-abs(p-mid)
            if dist<0:return (0,0,0,0)
            if dist<1.1:return ramps[24 if p>mid else 25][4 if x%6 else 5]
            v=(p-mid)/rad
            if t<.09 or (.68<t<.84 and v<-.53):return ramps[25][3+(x+p)%2]
            vein=abs(v+.33)<.095 or abs(v-.28-.26*t)<.1 or abs((x+p*.63)%9-4.5)<.57
            if vein:return bytes.fromhex('536260') if c==27 else bytes.fromhex('60574a')
            if (x+p)%17==1:return bytes.fromhex('fffce6')
            return mix(bytes.fromhex('bed2c9' if c==27 else 'd5cbb2'),U if a=='bee' else T,.14+.22*t)
        if c in (24,25,26):
            if group=='ring':
                edge=(side in ('left','right') and x==0) or (side=='top' and y==0)
                base=ramps[c][max(1, min(5, 3+(side=='top')-(side=='bottom')-edge+((x*5+y*7)%11<2)))]
                return mix(base,A if b=='bee' else B,.16)
            return ramps[c][max(1,min(6,3+(side=='top')+(y==0)-(y==h-1)+((x*3+y)%7==1)))]
        if c in (20,21):
            if c==20:
                if side!='front':return iris['ink']
                return iris['ink' if y==0 else 'a' if y<3 else 'b' if y<6 else 'c' if y==6 else 'd']
            return iris[expressao.paint('focusL_soft',side,x,y,w,h)]
        if c==16:return iris['d' if x+y==0 else 'a']
        if c==8:return ramps[8][1 if side=='bottom' else 3 if side=='top' else 2]
        mat={0:'pelt',1:'mane',2:'bib',3:'enamel',4:'shoulder',5:'hind',6:'mane',7:'tail',9:'sock',10:'enamel',
             11:'ear',12:'pelt',13:'ruff',14:'tip',15:'bud',17:'horn',18:'tip',19:'ear'}.get(c,'pelt')
        if group=='fin' or 'dolphin' in parents and c in (0,4):mat='sea'
        if group=='body' and c in (4,5,12) and ('turtle' in parents or 'armadillo' in parents):mat='scute'
        if group in ('armor','saddle') or 'iron_golem' in parents and c==4:mat='cast'
        if group=='ear' and c!=19:mat='mane'
        if group=='head' and c==0:mat='cheek'
        tint=color_index(pattern if group=='body' else 'plain',mat,side,x,y,w,h)
        level=int(tint[-1]); r=tint[:-1]
        if r=='cream' and c not in (9,19):c=2
        elif r=='second' and mat in ('shoulder','hind','pelt','cheek','sea'):c=1
        elif r=='accent' and c in (0,4,5,12,13):c=3
        if group in ('wing','quills'):
            if y==h-1:c=1 if 'bee' not in parents else 15
            elif (x+y)%5==1:level+=1
            if 'bat' in parents and min(x,w-1-x)==0:level-=1
        if group=='body' and 'mooshroom' in parents and max(w,h)<=4 and c in (4,5):
            c=2 if (x+2*y)%5==1 else 4 if a=='mooshroom' else 5
        if group=='body' and side in ('left','right') and w>5 and h>=5:
            if 'ocelot' in parents:
                u=(x+y//4*3)%6;v=y%5
                if u<=2 and v in (1,2,3) and (u!=1 or v!=2):c=1;level=3
            elif 'cat' in parents and y<h*.63 and (x-y//3)%5 in (0,1):
                c=12;level=2
            if 'fox' in parents and y>=h-2+(x//3)%2:c=2
        if group=='head' and h>=7 and side=='front':
            u=min(x,w-1-x)
            # Máscaras, sobrancelhas e linha do focinho pintadas na pele.
            c=0;level=3+(y==0)-(y>=h-2)+((x*7+y*5)%13==0)
            if (u+y*3)%7==3:level-=1
            if u<2 and y==h//2+1:level+=1
            if y>=h-2-(u<2):c=2
            if u<2 and 1<=y<=2:c=13
            if u in (1,2) and y==1:c=12
            if 'panda' in parents or 'bat' in parents or 'cave_spider' in parents:
                if (u-1)**2+(y-h*.39)**2<=4.7:c=1
            if 'fox' in parents or 'wolf' in parents:
                if y>=h*.56+u*.41:c=2
                if u==0 and y in (2,3):c=12
                if u==2 and y==1:c=2
            if 'cow' in parents or 'horse' in parents or 'llama' in parents:
                if u>=w//2-1 and y<3:c=2
            if 'ocelot' in parents or 'cat' in parents:
                if (y==0 and u%2==0) or (y==1 and u==w//2):c=1
                if y==h-2 and u in (0,2):c=12
            if 'bee' in parents and u==0 and y>1:c=1
            if 'bee' in parents and y==1 and u in (1,2):c=1
            if 'bee' in parents and y==h-2 and u==1:c=13
            if 'parrot' in parents and u<3 and 1<y<h-2:c=2
        if group=='head' and side in ('left','right') and h>=7 and w>=6:
            if y>=h-2-(x//3)%2:c=2
            if 'parrot' in parents and y<2:c=3
            if 'ocelot' in parents and (x+y//2*2)%5<2 and y%4==2:c=1
        if group=='head' and c in (2,4,10) and side=='front' and w>=4 and h<=3:
            level=3+int(y==0)-int(y==h-1)+int(x==1 and y==0)-int((x+y*3)%5==0)
        if group in ('fore','hind') and c==6 and side!='top' and y==h-1:level-=1
        return ramps[c][min(6,max(0,level))]
    image=Image.new('RGBA',(512,512))
    pix=image.load()
    for slot in layout:
        group,*data=slot.split(',')
        c,w,h,d,u,v=map(int,data)
        for face,x,y,n,m in [('top',d,0,w,d),('bottom',d+w,0,w,d),('left',0,d,d,h),
                              ('front',d,d,w,h),('right',d+w,d,d,h),('back',2*d+w,d,w,h)]:
            for j in range(m):
                for i in range(n):
                    pix[u+x+i,v+y+j]=tuple(pixel(group,c,face,i,j,n,m))
    image.save(assets/'textures/entity/mutations'/f'{key}.png',compress_level=5)
