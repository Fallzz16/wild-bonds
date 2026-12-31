"""Pintura dos épicos da ficha 122. Os desenhos respeitam UV e materiais das juntas existentes."""
PALETTE={
'altaneiro':('576986 93adcc c6d8eb e6effa f6fbff fcfeff ffffff','213651 446181 7593b0 a1bbd8 c4dff5 e1f3ff ffffff','19273c 3c5269 70879e a5b8c7 cbdfef e6f6ff ffffff','297aaa 41a8ce 61d8f7 93ecff c6f6ff e4fbff ffffff'),
'coralume':('0e2847 194878 2476a0 499ec6 70bcd6 9ed8e6 d1ecfc','554666 717197 8dacca b4cfe5 e5dbec fde9dd fffaf2','6e2742 9c3c55 cf5b69 e78076 f7a485 ffccab fff4cc','228b9a 45bac2 77d3e5 99f2f2 c7ffef f0ffff ffffff'),
'bastiao':('1a2431 364253 535f6e 798490 a4adb5 c7cdd3 f5f4ef','1e1619 3b2421 61362a 84503c af7652 dcaa6d fce1ae','351f18 614232 916342 b18d5d dbb371 ffe5b1 fff3df','7a3318 d55c17 e48c25 fbb34f ffe294 fff4cc fffff1'),
'ursabrasa':('100f18 171620 27222c 34303a 4b4145 65514e 987660', '120b14 25141b 3a1f25 582b25 844437 ad6445 d49767', None,None),
'cabranha':(None,'071838 102e5b 1b467e 2261a8 408acf 80c5f0 d4faff',None,None),
'abissal':(None,'051923 072a37 0b4246 125856 218271 45ad91 86ddbf','0c2e42 195864 167766 2fa582 66cc94 abefaf deffdd','115043 268260 58c98c 7af4af 98ffd5 bfffdf f5fff5'),
'colosso':('19202b 2e3539 4a5151 656963 888876 a6aa96 d3cdb3','152328 20392b 365238 527241 779752 aabd68 e1eaa2','171921 2b2522 504038 6e5c45 9a8661 cbb88b ebdcb7',None),
'micelion':('110c1d 22101e 391425 52202d 702839 954450 ac6565','340c1c 570c1a 871523 ad2429 d43b35 e85a47 fc9067','543a37 80543d a57854 d7ae7d ecd6a6 ffe6c9 fffaf4','88371b c46426 df9235 f8b84c ffe279 ffefae fffedb'),
'eremita':('4b271f 75422e 9d5833 bb7846 d1935b eeb670 fbe4b0','251c16 422918 634022 815c32 b37d4c d89956 ffdfa0','794333 a36342 c98354 e5b071 ebca95 ffe0bc fff3de','2e1611 4b241a 763820 995530 c77c39 edb65f ffe4b8'),
'inferocino':('100f17 18151c 281f21 342626 4f3330 724037 a55e41',None,None,None),
'ferrabras':('111824 232c36 384452 536273 7b8893 a9b2b5 dbdee0','070b11 101520 18222a 25303c 32414e 4c606a 687e86','33271c 61402b 805d38 a38248 c3a461 e7d190 fff3c5',None)}
FORMS=frozenset(PALETTE)|{'musgante'}
SILVER='18263c 38516b 59718b 90abc0 bad5e6 e8f4ff ffffff'
def colors(form,ramps):
    for key,value in zip(('main','second','accent','glow'),PALETTE.get(form,())):
        if value:ramps[key]=value
    if form=='altaneiro':
        ramps.update(brass=SILVER,bone=ramps['main'],dark='19263e 334a64 51657d 698399 98b0c2 aec3d3 e0fbff')
    if form=='coralume':ramps['bone']=ramps['second']
    if form=='colosso':ramps['brass']=ramps['accent']
    if form=='ferrabras':
        ramps.update(brass=ramps['accent'],ruby=ramps['accent'],oxide=ramps['second'])
def ink(form,mat,face,x,y,w,h):
    if form not in FORMS:return
    sun=1 if face=='top' else -1 if face=='bottom' else 0
    edge=min(x,y,w-1-x,h-1-y)
    # Aglomerados de dois a cinco pixels, com poucos brilhos isolados.
    tuft=(0,0,1,2,3,3,1,0,1,2,1,0,0,2,3,1,0)[(x+y//7+w*3)%17]
    c=((x+tuft//2)//4*3+(y//3)*7+w+h)%13
    base=3+sun+int(y<h*.24)-int(y>h*.71)+int(c==4)-int(c==8)
    def hue(k,i):return k+str(max(0,min(6,i)))
    if mat in ('whisker','pearl','stitch123','reed','silver123','shale','palm123','coal123','root123'):
        key={'whisker':'bone','pearl':'second','stitch123':'hide','reed':'leaf','silver123':'accent','shale':'main','palm123':'dark','coal123':'second','root123':'accent'}[mat]
        if mat=='pearl':base+=int((x+y//2)%9<2)
        if mat=='silver123':base+=int((x+y//2)%7<2)+int(y==0)
        return hue(key,base+(y==0)-(y==h-1))
    if form=='musgante':return
    if form=='bastiao' and mat=='second':
        return hue('second',base-(edge==0)+(edge==1 and x%4==0))
    if form=='inferocino' and mat=='fire':
        return hue('accent',base+int(tuft>1)-int(y>h*.78))
    if form=='eremita' and mat=='line':
        return hue('accent',base)
    if mat in ('cap','gills') and form=='micelion':
        if mat=='gills':return hue('accent',4+sun-(x%4<1)+(x%4==1))
        if face!='bottom':
            a=(x+y//6)%13;b=(y+x//9)%10
            if (1<a<7 and 2<b<7 and not(a in (2,6) and b in (3,6))) or (8<a<12 and b in (0,1,9)):return hue('bone',5+sun-(b==6))
        return hue('second',base+int(y==0))
    if mat=='lava':
        t=(x+y//3+(y//5)%2-w)%12
        return hue('accent',4+int(t==1)) if t==1 or (t==2 and y%9<4) else hue('second',base-1)
    if mat in ('fur','tuft','mane','pelt','wool','coat','ash','felt','sand') and form not in ('abissal','micelion','colosso','ferrabras'):
        k={'tuft':'dark','mane':'second','felt':'second','ash':'second','sand':'accent'}.get(mat,'main')
        val=base+(y<2)-(y>=h-1-tuft)-(tuft==3 and y>2)+(tuft==0 and c<5)
        if form=='altaneiro':val+=1
        if form=='ursabrasa' and mat=='tuft':k='second'
        if form=='inferocino' and y>=h-2 and tuft>1 and h>7:k='second'
        return hue(k,val)
    if mat in ('scale','tile') and form=='coralume':
        t=(x+2*y//3)%11
        if mat=='scale':return hue('main',base+(t<2 and c==3))
        return hue('second',base+int(t<3)+int(edge==1)-2*(edge==0))
    if form=='colosso' and mat in ('cliff','shell','jade','onyx'):
        seam=(x+y//5+tuft//3)%10==2 and c<4
        k='second' if mat=='jade' or (mat=='shell' and y<tuft+2) else 'accent' if mat=='onyx' else 'main'
        return hue(k,base+(edge==1)-(edge==0)-int(seam))
    if form in ('bastiao','ferrabras') and mat in ('iron','rim','plate','porcelain','rimIron','hatch','joint','piston','gilded','copper'):
        k='accent' if mat in ('rim','gilded','copper') else 'second' if mat in ('joint','hatch') else 'main'
        v=3+sun+(mat in ('rimIron','porcelain','piston'))+int((x+y//3)%17<3)-int(c==1)
        if edge==0:v=5 if x==0 or y==0 else 1
        if edge==1 and min(w,h)>6:v=1 if y==1 else 4
        if min(w,h)>9 and x in (2,w-3) and y in (2,h-3):v=6
        if mat=='piston' and x%4==1:v=6
        return hue(k,v)

def uv(parts,layout,atlas):
    # Mais pixels nos detalhes. A dilatação negativa conserva as dimensões físicas e pivôs.
    for threshold in (64,26,20,16,13,10,8,6,4,0):
        dims={}
        for boxes in parts.values():
            for mat,x,y,z,w,h,d in boxes:
                k=2 if max(w,h,d)<=threshold and min(w,h,d)>0 and not mat.startswith(('orbit_','focusL_','focusR_')) and mat not in ('orbit','iris','equine_eye','focus','glow','light','star','socket') else 1
                dims[mat,w,h,d]=mat,w*k,h*k,d*k
        if len(set(dims.values()))!=len(dims):continue
        try:
            m=layout({'all':[(mat,0,0,0,w,h,d) for mat,w,h,d in dims.values()]},atlas)
            return m,dims
        except ValueError:pass
    raise ValueError("UV dos épicos")
def sculpt(form,b,pair):
    if form=='altaneiro':
        # Ganachas, cernelha e leque da cauda do corredor.
        pair('head','fur',2.86,-8.04,-1.91,2,5,5,-12,0,-9)
        b('head','second',0,-6.07,-6.83,5,1,4,-3)
        b('head','fur',0,-9.97,-6.1,4,2,6,9)
        pair('body','fur',4.32,-7.64,-11.26,3,9,8,17,0,-6)
        pair('body','second',4.38,-7.24,2.92,3,8,6,-10,0,6)
        pair('mane','silver123',2.11,-11.54,5.14,2,11,4,-19,0,5)
        pair('mane','mane',2.22,-4.52,7.8,1,6,4,-30,0,7)
        pair('tail','silver123',1.77,6.72,2.2,1,9,3,11,0,6)
        b('tail','mane',0,12.8,4.35,3,7,2,26)
        for k,z in [('front',0),('hind',1)]:
            b(k,'second',0,.39,z+1.37,4,5,3,12)
            b(k,'silver123',0,7.01,z-.61,4,2,5)
            b(k,'dark',0,9.17,z-.59,4,1,5)
    if form=='coralume':
        b('head','scale',0,-4.66,-1.25,7,4,6,8)
        b('head','pearl',0,.74,-9.55,4,2,6,-2)
        b('head','dark',0,2.43,-9.94,3,1,6,-2)
        b('head','bone',0,2.82,-9.36,4,1,6,-2)
        b('head','main',0,.51,-12.46,3,2,2)
        for side,scale in [(-1,1),(1,-1)]:
            for j in range(3):
                x=side*(4.34+j*1.54)
                y=-12.52+scale*.92+j*.92
                z=9.1-j*2.48
                b('reef','pearl',x,y+2.32,z,3,3,3,16,0,side*22)
                b('reef','accent',x,y,z,1,4,2,9,0,side*23)
                b('reef','accent',x+side*.93,y-.35,z,2,1,1,0,0,side*19)
                b('stars','glow',x+side*1.62,y-.93,z,1,1,1)
        pair('fluke','pearl',8.6,-.23,5.31,2,1,4,4,-23)
    if form=='bastiao':
        b('horn','iron',0,-5.27,-6.83,7,10,6,-7)
        b('horn','rim',0,-7.43,-7.71,6,3,5,12)
        b('horn','second',0,3.26,-7.05,5,4,4,-13)
        b('horn','iron',0,-3.15,-10,5,6,3,-16)
        pair('body','stitch123',9.26,-8.9,12.45,3,15,4,-13,0,6)
        pair('head','iron',8.52,-13.34,-7,4,10,11,0,0,-9)
        for k in ('front','hind'):
            pair(k,'iron',4.42,18,-1,2,6,9,0,0,-6)
            b(k,'rim',0,18.76,-5.21,7,1,1)
        for x in (-3.45,0,3.45):
            b('hind','iron',x,31.46,-4.03,3,5,6)
            b('hind','second',x,35.26,-4.16,3,2,6)
    if form=='cabranha':
        pair('abdomen','fur',6.66,-5.1,3.72,4,9,8,-21,0,13)
        pair('abdomen','scale',5.71,-4.91,7.19,4,8,5,-33,0,18)
        pair('head','second',9.28,-12,9.57,2,5,2,23,0,-4)
        pair('head','ice',9.08,-8.44,8.6,2,2,3,21)
        pair('head','silver123',8.97,-7.4,7.41,1,1,2,14)
        pair('head','fur',5.3,.86,-2.24,2,5,4,-14,0,-11)
        b('knee','ice',0,-1.71,0,4,3,5,0,0,23)
        b('upper','second',5.33,-1.87,0,2,4,4)
    if form=='ursabrasa':
        for x,y,z,w,h,d,tilt in [(6.74,1.3,-9.93,4,9,9,-23),(8.21,3.41,-5,4,9,8,-26),(8.12,4.88,1.3,3,7,7,-22)]:
            pair('body','lava',x,y,z,w,h,d,tilt,0,12)
            pair('body','coal123',x+.73,y-.86,z+.4,w-1,4,d-1,tilt,0,10)
        pair('head','lava',5.52,-2.67,1.36,3,8,6,13,0,19)
        pair('head','bone',6.07,-5.86,-7.15,2,3,2,-23,0,-14)
        pair('head','bone',5.62,-6.94,-6.01,1,2,2,-44,0,-22)
        b('front','coal123',0,7.16,-2.09,7,2,4)
        b('front','palm123',0,9.21,1.37,4,1,4)
    if form=='musgante':
        b('leg','palm123',0,8.13,.53,5,1,5)
        for x in (-2.84,0,2.84):b('leg','coal123',x,8.22,-3.6,2,1,2)
        pair('body','moss',12.75,-6.8,10.37,3,6,7,16,0,-6)
    if form=='abissal':
        # Lamela de brânquia atrás do olho, mandíbula e antenas da linha lateral.
        for i in range(3):
            pair('head','felt',5.78,-3.3+i*.23,-2.22+1.93*i,2,6,2,14,-16,13)
            pair('head','line',6.86,-2.91+i*.23,-2.69+1.93*i,1,4,1,14,-16,13)
        pair('head','teeth',3.69,1.17,-8.35,1,3,1,-6,0,12)
        pair('head','fin',4.51,-5.74,.73,2,3,6,-29,-23,15)
        pair('body','jade',5.74,-6.89,8.32,2,6,9,-10,-9,9)
        pair('fluke','fin',5.12,-.53,4.14,2,1,5,8,-23)
    if form=='colosso':
        for j,(x,y,z,w,d) in enumerate([(9.72,-11.01,-7,7,7),(10.76,-10.81,1.71,7,9),(10.42,-10.29,11.21,7,9)]):
            pair('body','shale',x,y,z,w,6,d,0,0,21)
            pair('body','jade',x-.3,y-.83,z,5,2,d-1,0,0,21)
        b('horn','shale',0,-4.05,-4.61,7,8,3,-12)
        b('horn','cliff',0,-5.84,-10.61,5,7,3,21)
        b('horn','onyx',0,-12.32,-14.21,3,4,4,32)
        b('horn','bone',0,-14.77,-12.65,2,4,2,39)
        pair('head','jade',7.32,-19.29,-10.48,5,6,7,-9,0,13)
    if form=='inferocino':
        pair('body','ash',4.96,-5.72,-12.42,4,10,9,-14,0,11)
        pair('body','coat',4.62,-7.17,2.32,3,10,6,21,0,-7)
        pair('calfTusks','teeth',3.88,-5.6,-7.28,2,2,2,14,0,26)
        b('calfMane','ash',0,-12.83,5.27,4,15,4,-7)
        b('calfTail','ash',0,0,2.32,4,6,5,9)
        b('calfTail','coat',0,3.51,3.6,4,12,4,14)
        pair('head','fire',1.77,-7.31,-11.12,1,1,1)
        pair('head','felt',3.47,-7.49,-2.36,3,5,6,12,0,-11)
        pair('mane','ash',1.72,-11.96,6.63,3,11,4,-9,0,16)
        for k,z in [('front',0),('hind',1)]:
            b(k,'ash',0,1.59,z+.81,4,4,3,12)
            pair(k,'dark',1.16,8.03,z-.62,2,2,5)
            pair(k,'fire',1.21,8.93,z-2.66,2,1,1)
    if form=='micelion':
        # Lamelas radiais sob um chapéu assimétrico.
        b('plume','cap',0,-14.32,4.46,23,2,16)
        b('plume','gills',0,-12.87,4.47,22,1,15)
        b('plume','cap',0,-16.08,4.56,20,2,15)
        for i in range(5):
            pair('plume','gills',4.65+i,-12.94,1+i*1.83,5,2,1,0,26-i*11,6)
        for x,y,z in [(-8,-12.5,1),(-8.67,-12.3,6.33),(9.87,-12.4,3.6)]:
            b('plume','root123',x,y,z,1,4,1,0,0,7)
        pair('head','bone',5.86,-6.16,1.28,3,5,3,-10,0,18)
        pair('head','teeth',6.73,-7.79,1.92,2,3,2,-22)
        b('shin','root',5.11,-1.34,.23,7,1,2,-7)
    if form=='eremita':
        pair('beard','whisker',2.13,3.45,-7.84,3,5,4,-13,0,-9)
        for x,y in [(-3,7),(-1,8),(1,7),(3,6)]:
            b('beard','whisker',x,y,-7.77,1,3,1,12,0,-x*4)
        pair('head','dark',6.75,-5.63,-14.8,4,1,1,0,0,-7)
        pair('saddle','hide',11.05,-4.19,1.34,4,8,9,0,0,-4)
        pair('saddle','stitch123',11.7,-5.2,1.23,4,4,10,0,0,-7)
        pair('saddle','brass',13.63,-2.67,1.22,1,2,2)
        pair('leg','palm123',2.12,6.52,-.43,4,2,9)
        pair('leg','sand',2.18,4.64,-1.37,4,3,8,6)
    if form=='ferrabras':
        b('head','black',0,-9.18,-9.98,14,5,2)
        b('head','rimIron',0,-10.71,-10.41,16,2,4)
        b('head','plate',0,-4.94,-10.21,15,2,3)
        pair('head','vents',6.36,-3.1,-10.04,3,4,2)
        pair('leg','piston',5.27,-.42,3.53,3,13,3)
        pair('leg','joint',5.42,6.76,3.65,4,7,4)
        pair('fore','piston',6.8,-1.21,5.91,3,15,3)
        pair('fore','hatch',6.8,6.3,6.21,4,8,4)
        b('fore','rimIron',0,10.17,-9.68,16,3,3)
        b('palm','plate',0,3.31,-6.51,14,3,2)
        b('tip','joint',0,1.68,-.03,3,1,4)
