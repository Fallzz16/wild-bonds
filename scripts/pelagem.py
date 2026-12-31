"""Pinceladas e rampas das linhagens originais e expandidas."""
def shades(color):
    channels=bytes.fromhex(color)
    def stop(value):
        return ''.join(f'{round(c+(255-c)*value if value>0 else c*(1+value)):02x}' for c in channels)
    return ' '.join(map(stop,(-.49,-.32,-.14,0,.14,.28,.44)))

def natural(form,material,face,x,y,w,h,seed,herd):
    top=face=='top'
    bottom=face=='bottom'
    wall=not top and not bottom
    # Pinceladas curtas, com pouco contraste, seguindo a direção da pelagem.
    patch=((x//3)*27+(y//2)*13+x//2*y//3)%19
    tone=3+int(top)-int(bottom)+(seed<77)-(seed>854)+(patch==7)-(patch==13)
    ramp='main'
    if material in ('cast','edge','enamel','bristle','bud'):
        if material=='bud':
            return 'cream5' if (x//2+y*3)%7==1 and not bottom else 'accent'+str(4+int(top)-int(bottom))
        if material=='bristle': return 'accent'+str(3+(x%2==0)-(y>h*.7)+int(top))
        rim=min(x,w-1-x,y,h-1-y)
        if material=='enamel':
            return 'accent'+str(4+int(top)-int(bottom)-(y==h-1))
        if material=='edge': return 'second'+str(3+int(top)+(x==0)-(y==h-1))
        if bottom:return 'second1'
        if rim==0 and min(w,h)>3: return 'second4' if y==0 or x==0 else 'second2'
        return 'main'+str(3+(x*2+y==w)+(seed<80)+int(top)-(y>h*.6))
    if material in ('belly','bib','sock','blaze'):
        ramp='cream'
        tone+=int(material=='blaze')-int(material=='sock' and y==h-1)
    elif material in ('nose','nostril','hoof','claw'):
        ramp='charcoal'
        tone=1 if material=='nostril' else (3+int(top)-int(bottom)-(y==h-1)+(seed<132))
    elif material=='iris':
        # O pequeno reflexo também escurece à noite.
        return 'cream6' if top or (wall and face=='front' and x==0 and y==0 and w>1) else 'charcoal0'
    elif material=='lid':
        ramp,tone='charcoal',2
    elif material=='ear':
        ramp,tone='inner',3+(y==0)-(y==h-1)
    elif material in ('horn','tip'):
        ramp='keratin'
        tone=3+int(top)-int(bottom)+(seed<120)-(seed>844)+(x==0 and w>1)
        if material=='horn' and wall: tone-=(y==h-1)
        if material=='tip': tone-=1
    elif material in ('mane','tail'):
        ramp='second'
        tone=3+(x%3==0)-(x%4==2)+(seed<74)-(seed>800)+int(top)
        if wall: tone-=(y>h*.8)
    elif material in ('pelt','cheek','shoulder','hind'):
        if wall:
            tone+=(y<h*.22)-(y>h*.7)
            if y>=h-1-(x//2)%2: tone-=1
            if material=='cheek' and y>h*.62: ramp='cream'
            if material=='hind' and h>=7 and 1<y<h-2 and (x+2*y)%11==3: tone+=1
            if form=='serrano' and material=='pelt' and y>=h-2+(x//3)%2:
                ramp,tone='cream',2+(seed%2)
        if top and form=='altaneiro' and abs(x-w/2)<1.1: ramp,tone='second',4
    elif material=='ruff':
        tone+=int(top)-(wall and y>h*.6)
        if wall and y>=h-1-(x//2)%3: ramp,tone='accent',4+seed%2
    elif material in ('sea','flipper'):
        tone=3+int(top)-int(bottom)+(seed<66)-(seed>868)
        if wall and h>=4:
            if y>=(h*3)//4+(x//4)%2: ramp,tone='cream',3
            elif y==0: tone-=1
        if material=='flipper' and top and min(x,y,w-x-1,h-y-1)==0: tone-=1
        if bottom: ramp,tone='cream',2
    elif material in ('scute','rim','shell'):
        ramp='second'
        edge=min(x,y,w-1-x,h-1-y)
        tone=3+(seed<112)-(seed>809)+int(top)-int(bottom)
        if material=='scute':
            if edge==0: tone=1+(seed%3==0)
            elif edge==1: tone=3+(seed%4==0)
            else: tone=4+(seed%5==2)
        if material=='rim': ramp,tone='accent',3+int(top)+(seed<155)-(seed>808)
    if material in ('shoulder','hind','pelt','ruff') and wall:
        # Manchas grandes de bovino, listras quebradas de leitão e cachos curtos de lã.
        u=x*16//w
        v=y*12//h
        if form in ('boiadeiro','floronte','rubrombo'):
            if ((u-3)**2+(v-3)**2<13 or (u-12)**2+(v-8)**2<17 or
                    (v>=10 and u<7)): ramp,tone='cream',3+(seed%5==0)
        if form in ('cerdoso','trufao') and material!='ruff' and h>6:
            if (y+(x//3)%2)%5==1 and 1<x<w-2: ramp='accent'
        if form in ('veludo','lanurso','fiandeira'):
            curl=(x+2*(y//3%2))%5
            tone=3+(y%3==0 and curl<3)-(y%3==2 and curl>1)-(seed<90)
    if form in herd and material in ('pelt','ruff','shoulder','hind','sea','flipper','cheek'):
        style=herd[form]['padrao']
        u=x*20//w
        v=y*16//h
        if wall and w>=4 and h>=3:
            if style=='fleece':
                # Pequenas mechas, cada fileira deslocada meia volta.
                curl=(x+2*(y//3%2))%5
                tone=3+(y%3==0 and curl<3)-(y%3==2 and curl>1)-(seed<103)+(x//5%3==0 and y==1)
                if v>13 and curl<3: tone-=1
            elif style=='dapple' and ((u+v//4*3)%7-3)**2+(v%6-3)**2<5:
                ramp,tone=('cream',3) if (u//7+v//6)%2 else ('accent',4)
            elif style=='mail':
                f=(x+2*(y//3))%5
                if y%3==2 and 1<=f<=3: ramp,tone='second',3
                elif y%3==0: tone=4
            elif style=='garden' and (v<5+(u//3)%4 or (x*2+y)%17==0):
                ramp,tone=('accent',4) if seed<71 else ('second',3+(seed<290))
            elif style=='ember':
                if y>=h-1-(x//2)%3: ramp,tone='second',3
                elif (3*x-y+(y//3))%13<2 and y>1: ramp,tone='accent',3+(seed<300)
            elif style=='pied' and (min((u-4)**2+(v-3)**2,(u-16)**2+(v-10)**2)<23 or v>13 and u<10):
                ramp,tone='cream',3+(seed<87)-(seed>845)
            elif style=='saddle' and (v+(u//4)%3<6 and material!='cheek' or v>13 and material=='shoulder'):
                ramp='second'
            elif style=='bib' and material in ('shoulder','flipper'):
                ramp='second'
            elif style=='winter':
                if v>10+(x//2)%3:ramp='cream'
                if seed<97:tone+=1
            elif style=='spots' and (x//2+7*(y//2)+((y//4)%3))%9==1:
                ramp='accent'
            elif style=='streak' and 2<u<18 and (v+(u//4)%2)%6==2:
                ramp='accent'
            elif style=='dunes' and v>8+(u//3)%3:
                ramp='accent'
            elif style=='scutes' and v<6 and material in ('hind','shoulder'):
                ramp='second'
                tone-=int((x+y//3)%4==0 or y%4==0)
            elif style=='moss' and v<4+(x//2)%5:
                ramp='second'
                tone+=(seed%4==2)-(seed%4==0)
    if material=='capspot':
        ramp='cream' if face=='top' and (x*7+y*3)%13<2 else 'flower'
    return ramp+str(max(0,min(6,tone)))
