"""Pelagens das dezesseis linhagens de camelo. Os desenhos seguem o pelo nas duas laterais."""

MOTIFS={
    'cupim':'saddle', 'camurca':'sable', 'dromurso':'honey', 'caramelo':'mask',
    'paquinha':'spots','alpaca':'wool','tamara':'rosette','caravana':'chevron',
    'monte':'shag','oasis':'lagoon','duna':'wave','dromodonte':'brindle',
    'fortaleza':'alloy','miragem':'sunset','dunario':'dapple','eremita':'woven'
}

def paint(form,finish,face,x,y,w,h):
    style=MOTIFS.get(form)
    if not style:return
    f=finish.removeprefix('wild_')
    if face=='left':x=w-1-x
    top=face=='top'
    side=face in ('left','right')
    wall=side or face in ('front','back')
    edge=min(x,w-1-x,y,h-1-y)
    if face=='bottom':return
    def color(ramp,shade):
        return ramp+str(max(0,min(6,shade)))
    # Pequenas placas com rebites, friso e faixas de luz no aço escovado.
    if style=='alloy' and f in ('cast','edge','enamel'):
        if f=='enamel':return color('accent',3+(y==0)+(x%5==1)-(y==h-1))
        if min(w,h)<3:return
        if edge==0:return color('second',4 if top or y==0 or x==0 else 1)
        if x in (1,w-2) and y in (1,h-2):return 'accent5'
        if w>=7 and h>=6 and y==h-3:return 'accent3'
        band=(x+y//2)%9
        return color('main' if f=='cast' else 'second',3+(band in (1,2))-(band==5)+top-(y*4>3*h))
    if style=='woven' and f in ('felt','rune') and min(w,h)>=4:
        d=abs((x+1)%6-3)+abs((y+1)%6-3)
        if edge==0:return 'accent3'
        if d==2:return 'accent5'
        return color('second',2+(d<2)+top)
    if style=='lagoon' and f in ('shell','scute','rim'):
        if min(w,h)<3:return
        if edge==0:return 'second1'
        if edge==1:return 'accent3'
        return color('second',3+top+(y<h//2))
    if f in ('mane','tail','bristle'):
        if min(w,h)<2:return
        strand=(x+(y//4 if wall else 0))%5
        return color('accent' if f=='bristle' else 'second',
                     3+top+(strand==1)-(strand==3)+(y==0)-(y==h-1))
    if f not in ('pelt','shoulder','hind','ruff','cheek','sea','flipper','coat','sand'):return
    if min(w,h)<3:return
    u,v=x*24//w,y*16//h
    ripple=(0,0,1,2,2,1,1,0,0,-1,-1,0)[u//2]
    # Mechas de dois pixels em grupos alternados, sem ruído de pixel isolado.
    clump=(x//2*11+(y//3)*7+w+2*h)%13
    tufts=(x+3*(y//3))%7
    ramp='main'
    tone=3+(y==0 or top)-(wall and v>11)+(clump==3)-(clump==9)
    if wall and y%3==1 and tufts<=1:tone+=1
    if f=='ruff':
        tone+=int(v<5)
        if wall and y>=h-1-(x//2)%3:ramp,tone='accent',3+(tufts==0)
    if top:
        if f in ('pelt','shoulder','hind') and w>=7 and abs(2*x-w+1)<=1+(y//3)%2:
            tone-=2
        return color('accent' if f=='sand' else ramp,tone)
    if f=='cheek':
        if v>=9+ripple:return color('cream' if style!='woven' else 'accent',3+(v<13))
        if side and 3<=u<=8 and v in (5,6):return 'accent4'
        return color('main',tone)
    if not side and face=='front' and f=='pelt' and w>=6:
        # Raia curta na testa, sem pintar sobre a área da pupila.
        if v<6 and abs(2*x-w+1)<=max(1,3-v//2) and style in ('sable','dapple','sunset','honey','saddle'):
            return 'accent4'
    if w<5 or h<4:return color(ramp,tone)
    if style=='saddle':
        if v<4+ripple or (u<5 and v<9):tone-=2
        if v>11+ripple:ramp,tone='accent',3
    elif style=='sable':
        if u<5 and v<9:tone-=1
        if v==8+ripple:ramp,tone='second',4
        if v>9+ripple:ramp,tone='accent',3+(v<12)
    elif style=='honey':
        if f=='shoulder' and v<9+ripple:tone-=2
        if v>10+ripple:ramp,tone='accent',3-(v>13)
    elif style=='mask':
        if f in ('hind','shoulder') and v>5+ripple:ramp,tone='second',3+(v<9)
        if v<3+ripple:tone+=1
    elif style in ('dapple','spots','rosette'):
        spot=min((u-a)**2+(v-b)**2 for a,b in ((4,5),(12,9),(19,4),(21,14)))
        if style=='rosette' and spot<12:ramp,tone=('accent',4) if spot<5 else ('second',3)
        elif spot<(12 if style=='spots' else 6):ramp,tone='accent',3+(spot<3)
    elif style=='wool':
        curl=(x+2*(y//3))%5
        tone=3+(y%3==0 and curl<4)-(y%3==2 and curl>=1)+(v<4)-(v>12)
        if v>12+ripple:ramp='cream'
    elif style=='chevron':
        if abs(v-abs(u-12)//2-3)<=1:ramp,tone='second',3
        elif v==abs(u-12)//2+5:ramp,tone='accent',4
    elif style=='shag':
        length=(1,3,2,1,2,4)[(x//2)%6]
        if v<=length+2:tone-=2
        if v>=14-length:ramp,tone='accent',3-(v>=14)
    elif style=='lagoon':
        if v>9+ripple:ramp,tone='accent',3-(v>12)
    elif style=='wave':
        if v>9+ripple:ramp,tone='cream',3-(v>13)
        elif v<4+ripple:tone-=2
        elif v==8+ripple:ramp,tone='accent',4
    elif style=='brindle':
        k=(u+v//3)%8
        if k<2 and 1<v<11-u//6:tone-=2
        if v>12+ripple:ramp,tone='accent',2
    elif style=='alloy':
        if v>10+ripple:ramp,tone='second',4-(v>13)
    elif style=='sunset':
        if v<=3+ripple:ramp,tone='second',3+(v>=2)
        if v>8+ripple:ramp,tone='accent',4-(v>11)-(v>14)
    elif style=='woven':
        if f=='sand':ramp='accent'
        if v>11+ripple:tone-=1
    return color(ramp,tone)
