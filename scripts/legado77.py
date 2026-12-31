"""Camadas anatômicas dos pares 14 a 135. As juntas e seus eixos são os originais."""
EARLY=dict(zip("boiadeiro veludo dunario cerdoso bamburso lanurso cascurso rochedo rubrombo cornamar marfim floronte trufao fiandeira aranquel".split(),zip(
    "horse horse horse horse polar_bear polar_bear polar_bear ravager ravager dolphin dolphin sniffer sniffer spider spider".split(),
    "cow sheep camel pig panda sheep turtle goat mooshroom goat polar_bear mooshroom pig sheep turtle".split())))

def anatomy(name,herd,parts,b,pair):
    if name in EARLY:base,other=EARLY[name]
    else:base,other=herd[name]['base'],herd[name]['par']
    traits={base,other}
    def core(group):
        # Caixa principal no espaço local. Y parte do alto da peça.
        _,x,y,z,w,h,d=max(parts[group],key=lambda t:t[4]*t[5]*t[6])
        return w*.5,y,z,h,d
    x,y,z,h,d=core('body')
    wool='sheep' in traits
    armor='iron_golem' in traits
    shell='turtle' in traits
    shoulder='wild_cast' if armor else 'wild_ruff' if wool else 'wild_shoulder'
    flank='wild_scute' if shell else 'wild_hind'
    accent='wild_edge' if armor else 'wild_mane' if 'panda' in traits else 'wild_ruff'
    if base=='spider':
        # Tergitos laterais. Os comprimentos das patas permanecem iguais.
        for i in range(3):
            pair('abdomen',flank if i==1 else shoulder,7.38-.21*abs(i-1),-3.84+.54*i,-3.54+4.21*i,3,7,5,-13,9+i*3,-16)
            pair('abdomen',accent,8.39-.2*abs(i-1),.26+.5*i,-3.22+4.21*i,2,2,4,-14,12,-22)
        b('upper',shoulder,2.03,-2.18,.04,4,4,4,0,0,8)
        b('shin',flank,3.54,-1.74,-.04,5,4,4,0,0,-9)
        b('knee',accent,0,-2.94,.08,3,2,4,0,0,12)
        pair('body','wild_mane',5.71,-10.36,-3,3,5,6,18,14,8)
    elif base=='dolphin':
        # A faixa lateral se afina em direção ao pedúnculo.
        pair('body','wild_sea',4.19,-5.77,2.38,3,5,6,9,11,-13)
        for i in range(3):
            pair('body','wild_flipper' if i==0 else 'wild_sea',4.61-i*.31,-4.52+.39*i,3.13+3.68*i,2,3-i,5,7,10,-9)
        pair('body','wild_belly',3.24,-1.71,4.21,3,2,7,7,6,19)
        if 'strider' in traits:
            for i in range(3):pair('body','wild_bristle',5.29,-4.63+i*.29,1.16+i*1.27,1,2,1,-19)
    elif base=='turtle':
        for j in range(4):
            pair('body','wild_scute',x-.35-.66*abs(j-1.5),y-.79+.44*abs(j-1.5),z+2.87+4.45*j,4,4,5,-6,8*j-12,24)
            pair('body','wild_rim',x-.19-.62*abs(j-1.5),y+2.11,z+2.94+4.45*j,3,2,5,0,8*j-12,11)
        b('front','wild_flipper',3.58,-1.48,-2.34,6,2,3,4,-12,6)
    elif base=='strider':
        for i in range(4):
            pair('body','wild_cast',7.72,-5.98+i*2.87,.72,3,4,10,-6,4,-11)
            pair('body','wild_bristle',8.82,-3.4+i*2.87,.81,1,1,7,-6)
        b('leg','wild_edge',0,1.37,0,5,4,6,7)
        return
    else:
        massive=base in ('ravager','sniffer','hoglin','polar_bear','panda')
        tall=base in ('camel','horse','goat')
        w=5 if massive else 3
        # Escápula inclinada, plano do tríceps e coxa arredondada por trás da costela.
        pair('body',shoulder,x-.51,y+h*.13,z+.21*d,w,round(.71*h),round(.32*d),16,9,10)
        pair('body',accent,x-.81,y+h*.42,z+.135*d,w,round(.47*h),round(.21*d),-14,12,-10)
        pair('body',flank,x-.56,y+h*.15,z+.82*d,w,round(.73*h),round(.31*d),-13,9,-11)
        if base in ('pig','cow','mooshroom','sheep','goat'):
            pair('body','wild_belly',x*.68,y+h*.72,z+d*.44,3,3,round(d*.48),4,6,12)
        if tall:
            pair('body','wild_bib',x*.55,y+.43*h,z+.44,3,round(.57*h),5,19,12,13)
        if base=='ravager':
            pair('neck',shoulder,5.71,1.15,-9.1,4,9,11,14,6,11)
            b('front',accent,0,13.16,-3.67,8,8,4,9)
        if base=='sniffer':
            for j in range(4):
                pair('body',accent,x+.19,y+.19+j%2*1.56,z+6+6.81*j,4,6,8,-21,13,19)
                pair('body','wild_bud' if j%2 else 'wild_ruff',x+1.38,y+4.14+j%2*1.56,z+6.8+6.81*j,2,3,4,-24,9,17)
        elif base in ('panda','polar_bear'):
            b('front',accent,0,-.46,-2.76,6,5,3,-14)
            pair('body','wild_bib',x*.62,y+.51*h,z+.28,4,round(.46*h),4,-17,8,24)
        if wool or 'polar_bear' in traits or 'camel' in traits:
            for j in range(3):
                pair('body',accent if j==1 else 'wild_pelt',x+.22-j*.32,y+h*(.12+j*.21),z+d*.16-j*.52,3,4 if not massive else 6,5,-19,15,16-j*11)
        elif armor or 'ravager' in traits or 'hoglin' in traits or 'strider' in traits:
            for j in range(3):
                pair('body',shoulder if j!=1 else accent,x+w*.36,y+h*.16+j*h*.14,z+d*(.18+j*.105),2,round(.35*h),round(d*.22),-16,8,11)
        elif 'mooshroom' in traits:
            for side in (-1,1):
                b('body','wild_bib',side*(x+.29),y+h*.24,z+d*.74,3,1,4,9,0,side*17)
                b('body','wild_capspot',side*(x+.41),y+h*.24-.87,z+d*.74,3,1,4,9,0,side*17)
    # Losangos laterais atrás do plano dos olhos. Preserva o eixo da mandíbula.
    if not parts.get('head'):return
    hx,hy,hz,hh,hd=core('head')
    if base in ('horse','camel','goat'):
        pair('head','wild_cheek',hx-.24,hy+.3*hh,hz+hd*.71,2,max(3,round(hh*.44)),4,14,7,-9)
        if base=='horse':
            for i in range(3):pair('head','wild_mane',1.58,-4.81+i*2.61,4.59+i*.19,2,4,3,22,9,11)
    elif base in ('turtle','dolphin'):
        pair('head','wild_sea' if base=='dolphin' else 'wild_scute',hx-.33,hy+.39*hh,hz+hd*.74,2,3,4,10,12,-14)
    else:
        tuft=base in ('sniffer','panda','polar_bear') or wool
        for j in range(2 if tuft else 1):
            pair('head',accent if j else 'wild_cheek',hx-.21+j*.36,hy+hh*(.35+j*.22),hz+hd*.69-j*.52,3 if hx>5 else 2,max(3,round(hh*.42)),max(3,round(hd*.56)),-16,12,14-j*19)

def relief(material,face,x,y,w,h,ink):
    if min(w,h)<4 or face in ('top','bottom') or ink[-1:] not in '0123456':return ink
    u=min(x,w-1-x) if face in ('front','back') else x
    if material in ('wild_sea','wild_flipper'):
        line=h//2+(u//4)%2
        change=int(y==line)-int(y==line+1)
    elif material in ('wild_scute','wild_cast','wild_shell'):
        change=int(y==1 or u==1)-int(y==h-2)
    elif material in ('wild_shoulder','wild_hind','wild_cheek','wild_ruff','wild_pelt'):
        strand=(u*11+u//3+h)%5
        change=int(y==1+strand//2)-int(y==h-2-strand//2)
    else:return ink
    return ink[:-1]+str(max(0,min(6,int(ink[-1])+change)))
