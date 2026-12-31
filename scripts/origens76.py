"""Relevo anatômico da primeira coleção. Mantém os referenciais do modelo original."""
FORMS=set("bastiao cabranha coralume ursabrasa altaneiro musgante abissal colosso inferocino glaciarca micelion eremita serrano montes marinho".split())

def sculpt(name,b,pair):
    if name in ('bastiao','colosso'):
        iron=name=='bastiao'
        plate,edge,base=('iron','brass','second') if iron else ('cliff','jade','shell')
        x=8.56 if iron else 10.52
        # Escápulas em camadas acima dos membros anteriores.
        for j in range(3):
            pair('body',plate if j!=1 else base,x+.38-j*.21,-6.1+j*2.84,-6.8+j*1.46,4,6,9,-18,9,13-j*8)
            pair('body',edge,x+2.18-j*.22,-4.2+j*2.8,-6.3+j*1.46,1,2,5,-18,8,12)
        pair('head',plate,x-.33,-13.05,-7.33,3,7,7,11,8,9)
        pair('head',base,x+.68,-10.34,-6.29,2,4,5,17,9,12)
        pair('neck',base,5.76,.87,-8,3,7,10,16,6,11)
        for j in range(3):
            b('front',plate,0,9.8+j*4,-(3.49 if iron else 4.89),7 if iron else 9,5,2,9)
        if not iron:
            for i in range(3):pair('body','jade',10.73,-5.4+i*.57,4+i*5,3,5,5,8,6,24)
    elif name in ('cabranha','micelion'):
        goat=name=='cabranha'
        coat,guard,light=('fur','second','bone') if goat else ('coat','root','gills')
        for i in range(3):
            pair('abdomen',coat if i!=1 else guard,7.29+.35*(not goat)-i*.32,-3.9+i*.61,-3+i*4,3,7,5,-12,12,-14)
            pair('abdomen',light,8.39+.35*(not goat)-i*.32,-1.3+i*.61,-3+i*4,1,2,3,-16,8,-12)
        pair('head',coat,5.91,-1.4,-.5,3,5,5,-21,11,17)
        pair('head',guard,5.24,1.75,-3.52,2,3,4,-24,13,15)
        b('upper',guard,2.23,-2.04,0,4,4,4,0,0,-7)
        b('shin',coat,3.68,-1.98,0,5,4,4,0,0,9)
        if goat:
            for j in range(3):b('head','fur',(j-1)*1.13,3.2,-3.11,2,4-abs(j-1),2,-12,0,(j-1)*12)
        else:
            for x,y,z in ((7.63,-3.9,2.82),(-7.48,-2.9,4.87)):
                b('abdomen','gills',x,y,z,4,1,4,8,0,13)
                b('abdomen','cap',x,y-.83,z,4,1,4,8,0,13)
                b('abdomen','cap',x,y-1.55,z,2,1,2,9)
    elif name in ('coralume','marinho','abissal'):
        hide,rim,belly={'coralume':('main','tile','scale'),'marinho':('wild_sea','wild_scute','wild_belly'),'abissal':('coat','fin','felt')}[name]
        x={'coralume':5.89,'marinho':4.46,'abissal':4.94}[name]
        pair('head',hide,4.17 if name!='abissal' else 5.19,-1.18,1.27,2,4,4,12,12,-14)
        pair('body',hide,x-.29,-5.44,3.57,3,5,8,9,11,-14)
        for j in range(3):
            pair('body',rim,x+.31-j*.19,-6.29+j*.48,4.5+j*3.24,2,3,4,10,13,-21)
        pair('body',belly,x*.68,-2.51,6.11,3,2,9,7,9,14)
        if name=='abissal':
            for j in range(3):pair('body','line',x+1.01,-4.72+j*.32,1.16+j*1.45,1,2,1,-23,0,-12)
    elif name in ('altaneiro','serrano','inferocino'):
        hair,coat,shade={'altaneiro':('mane','fur','tuft'),'serrano':('wild_mane','wild_shoulder','wild_hind'),'inferocino':('felt','coat','ash')}[name]
        pair('body',coat,4.66,-6.97,-12.75,3,9,7,16,8,9)
        pair('body',shade,4.62,-6.82,1.47,3,8,6,-13,6,-9)
        pair('body',coat,3.89,-1.46,-14.43,3,5,5,17,10,-14)
        pair('head',coat,2.57,-3.72,1.72,2,6,5,14,6,-8)
        for i in range(3):
            pair('head',hair,1.64,-5.65+i*2.97,4.78+i*.31,2,4,3,22,8,14)
        b('front',coat,0,-.37,-1.27,4,5,3,-9)
        b('hind',shade,0,.38,2.11,4,5,3,14)
    elif name in ('ursabrasa','glaciarca','montes'):
        base,ruff,shade={'ursabrasa':('fur','tuft','accent'),'glaciarca':('pelt','wool','snow'),'montes':('wild_pelt','wild_ruff','wild_bib')}[name]
        pair('body',base,7.08,4.78,-4.86,5,12,10,12,9,8)
        pair('body',base,7.19,6.1,10.5,4,11,8,-12,10,-8)
        for i in range(3):
            pair('body',ruff,6.69+i*.58,4.65+i*2.81,-7.61+i*.68,4,6,6,-19,8,19-i*8)
            pair('head',ruff,(4.92 if name=='ursabrasa' else 5.77)-i*.34,-2.41+i*1.62,.81-i*.41,3,4,4,-19,12,18)
        pair('body',shade,4.43,11.34,-8.56,3,5,4,-14,5,24)
        b('front',ruff,0,-.65,-2.34,6,5,3,-12)
    elif name in ('musgante','eremita'):
        forest=name=='musgante'
        coat,leaf,shade=('fur','moss','tuft') if forest else ('pelt','leaf','sand')
        x=12.46 if forest else 10.43
        pair('body',coat,x-.78,-8.16,-9.82,5,13 if forest else 9,11,11,6,9)
        for i in range(4):
            pair('body',leaf if i%2==0 else shade,x+.31,-9.36+i%2*1.6,-8.9+i*6,4,6-i%2,7,-22,14,21)
            pair('body',shade,x+1.12,-5.61+i%2*1.64,-7.36+i*6,2,4,4,-19,12,16)
        for i in range(3):
            pair('head',shade if i==1 else coat,9.78 if forest else 7.27,-6.21+i*3.42,-3.29,4,6,7,-16,11,14)
        b('leg',coat,0,-.88 if forest else -6.26,-3.16,7 if forest else 5,6,4,-9)

def finish(name,material,face,x,y,w,h,ink):
    if name not in FORMS or face not in ('left','right','front','back') or min(w,h)<4:return ink
    if material not in ('fur','tuft','cliff','iron','coat','wool','snow','pelt','felt','moss','tile','scale','wild_pelt','wild_sea','wild_ruff','wild_shoulder'):return ink
    if ink[-1:] not in '0123456':return ink
    col=min(x,w-1-x) if face in ('front','back') else x
    if material in ('cliff','iron','scale','tile'):
        delta=1 if y==1 or col==1 else -1 if y==h-2 else 0
    else:
        strand=(col*7+col//3+len(name))%5
        delta=1 if y==strand+1 else -1 if y==h-2-strand//2 else 0
    return ink[:-1]+str(max(0,min(6,int(ink[-1])+delta)))
