"""Juntas de expressão para os modelos da bancada. Medidas em pixels de modelo."""
from math import pi

# Faixas pequenas, em vez de uma placa branca na frente do pelo.
IRIS = {
    'mel':      '38202b 754333 af6534 dc9648 f8cb78',
    'castanha': '271c29 553131 86493c b57349 e7a566',
    'verde':    '14272e 255347 408064 76a963 bcd883',
    'ardosia':  '192033 344662 4e7496 7fa3be b8d4df',
    'lagoa':    '0d2534 17455a 227482 45aba0 96d9bb',
    'cobre':    '361a29 683035 a54533 dc7141 f5b358',
}
def palette(form,herd,glow,epic):
    row=herd.get(form,{})
    family={row.get('base'),row.get('par')}
    if epic: shades=glow.split()[1:6]
    else:
        if 'dolphin' in family or form in ('marinho','cornamar','marfim'): tint='lagoa'
        elif 'polar_bear' in family or form in ('lanurso','montes','bamburso'): tint='ardosia'
        elif 'strider' in family or 'hoglin' in family: tint='cobre'
        elif family.intersection(('sniffer','turtle')) or form in ('aranquel','floronte','cascurso'): tint='verde'
        else: tint=('mel','castanha','mel','verde','castanha')[sum(map(ord,form))%5]
        shades=IRIS[tint].split()
    return dict(zip("abcde",shades),ink='16141b',ivory='eee9de',flash='fff7e5')

def paint(finish,face,x,y,w,h):
    if not finish.startswith(('orbit_','focusL_','focusR_')):return None
    layer,style=finish.split('_')
    if face!='front':return 'ink'
    if layer=='orbit':
        if style in ('field','profile','bull'):return 'ivory'
        if style=='fire':return 'd' if y<h//2 else 'c'
        if style=='silk':return 'b'
        return 'a'
    if style=='bull':return 'b'
    if style in ('field','profile'):
        return 'a' if y>=h*2//3 else 'ink'
    if style=='fire':return 'ink'
    # Um só quadradinho claro na pupila dos olhos escuros.
    u=x if layer=='focusL' else w-1-x
    if u<w//3 and y<h//3:return 'flash'
    return 'ink'

def socket(form,parts,transforms,herd):
    # Preserva as fileiras auxiliares dos aracnídeos. Só o primeiro par recebe pupilas.
    slots=[k for k,(parent,pose) in transforms.items() if parent=='eyes']
    eyes=parts['eyes']
    if slots:
        key=slots[1]
        finish,_,_,_,w,h,d=parts[key][0]
        x,y,z,_,_,roll=transforms[key][1]
        for k in slots:
            del parts[k],transforms[k]
    else:
        finish,x,y,z,w,h,d=eyes[1]
        x,y,z,roll=x+w/2,y+h/2,z+d/2,0
        del eyes[:2]
    side=finish in ('equine_eye','side_eye')
    if side:
        x-=.075
        w,h,d=2.,1.5,.18
    base=herd.get(form,{}).get('base')
    if finish not in ('wild_iris','equine_eye','side_eye') or form in ('altaneiro','inferocino'):
        style='fire'
        pw,ph=(.31,.92) if w>=3 else (.46,.86)
    elif side:
        style='profile'
        h,pw,ph=1.18,.59,.9
    elif base in ('goat','cow','sheep','mooshroom','pig') or form=='fornalha':
        style='field'
        h,pw,ph=1.15,.55,.92
    elif base=='ravager' or form in ('rochedo','rubrombo'):
        style='bull'
        h,pw,ph=1.34,.5,.92
    elif base=='spider' or form in ('fiandeira','aranquel'):
        style='silk'
        w,h,pw,ph=2.55,2.55,.65,.8
    else:
        style='soft'
        w,h,pw,ph=w*.86,h*.78,.69,.81
    if finish=='wild_iris' and (base in ('polar_bear','sniffer','panda') or form in
            ('bamburso','lanurso','cascurso','montes','floronte','trufao')):
        h=1.65
        if base=='sniffer' or form in ('floronte','trufao'):w,h=2.92,1.92
    if finish=='wild_iris' and base in ('cow','mooshroom','pig','sheep','goat','panda','turtle'):
        # Encaixe do olho na pele. A frente da caixa fica só 0,06 pixel acima dela.
        plane={'cow':-6.7,'mooshroom':-6.7,'pig':-7.85,'sheep':-6.68,
               'goat':-11.27,'panda':-7.01,'turtle':-7.64}[base]
        z,d=round(plane+.265,3),.65
    parts['socket']=[]
    transforms['socket']=('root',(x,y,z,0,-pi/2 if side else 0,roll))
    parts['orbit']=[('orbit_'+style,-4,-4,-.5,8,8,1)]
    for key in ('focusL','focusR'):
        parts[key]=[(key+'_'+style,-3,-3,-.981,6,6,1)]
    def inset(a,b,c):
        return ',new Dilation('+','.join(str(round(n,4))+'f' for n in (a,b,c))+')'
    pupil=inset((pw-6)/2,(ph-6)/2,-.442)
    return (w,h,d),{'orbit_'+style:inset(-3.5,-3.5,0),'focusL_'+style:pupil,'focusR_'+style:pupil}

def digit(group,finish,x,y,z,w,h,d,rx):
    if group not in ('hind','front','leg'):return False
    # Peças que já formavam garras, dedos metálicos ou a proteção de uma garra.
    return (finish in ('wild_claw','claw') or
            finish=='bone' and (w,h,d) in ((1,2,3),(2,2,2),(3,3,4)) or
            finish=='felt' and (w,h,d)==(1,1,2) and rx==-11 or
            finish=='wild_edge' and (w,h,d)==(1,2,3) and rx==-17 or
            group=='front' and ((finish=='iron' and y==31.4) or (finish=='second' and y==35.2)))

def relief(key,finish,face,x,y,w,h):
    if min(w,h)<5 or face not in ('front','left','right','back') or not key[-1].isdigit():return key
    shift=0
    if finish in ('wild_pelt','wild_shoulder','wild_hind','pelt','fur','coat','wild_mane','felt','mane'):
        # Grupos de dois a três pixels seguem a direção do pelo.
        tip=(x+3*(y//4))%7
        if y==0 or (y%5==1 and tip in (1,2)):shift=1
        elif y==h-1 or (y%5==3 and tip==3):shift=-1
    elif finish in ('wild_scute','scale','wild_shell','shell','wild_sea','fin'):
        a=(x+2*(y//4))%6
        if y%4==2 and a in (2,3,4):shift=-1
        elif y%4==3 and a in (2,3):shift=1
    elif finish in ('iron','plate','wild_cast','steel','jade','cliff','porcelain'):
        if x>1 and y>1 and x<w-2 and y<h-2 and (x+y//2)%13 in (1,2):shift=1
    return key[:-1]+str(max(0,min(6,int(key[-1])+shift))) if shift else key
