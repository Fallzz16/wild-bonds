"""Formas naturais das páginas 41 a 50 do Guia do Criador."""

def build(api,frames,antlers,ears,eyes,nose,boot,tail,petals,fern,button,whiskers):
    b,pair,arch,beam,saddle,write=[api[k] for k in ('b','pair','arch','beam','saddle','write')]
    fur,mane,cream,tuft='wild_pelt','wild_mane','wild_bib','wild_ruff'
    plate,trim,brass='wild_cast','wild_edge','wild_enamel'
    hair,bud,hoof='wild_bristle','wild_bud','wild_hoof'

    def tusks(x,y,z,reach=3,lift=4,size=2):
        arch('head',[(x,y,z),(x+reach,y+.35,z-1.42),(x+reach+.7,y-lift*.55,z-2.33),
                     (x+reach,y-lift,z-2.86)],
             [('wild_horn',size+1,size+1),('bone',size,size),(cream,max(1,size-1),max(1,size-1))])

    def fringe(group,x,y,z,length,spread=3,color=hair):
        for j in range(3):
            arch(group,[(x,y,z+j*1.24),(x+spread-.41*j,y+length-j*.81,z+j*1.5+.8)],
                 [(mane if j==1 else color,1,1)])

    def crest(group,z,y,count,w,dy=0,color=mane):
        for j in range(count):
            h=max(2,round(w*(1-j*.1)))
            b(group,color,0,y+j*dy-h,z+2.2*j,w,h+1,3,-24)
            b(group,hair,0,y+j*dy-h-1,z+2.2*j+.9,max(1,w-2),2,2,-24)

    def shoulder(x,y,z,h,d):
        pair('body',trim,x,y,z,3,h,d)
        pair('body',plate,x+.52,y-.45,z,3,h-2,d+1,0,0,6)
        for j in (-1,1):
            pair('body',brass,x+2.14,y+1.01,z+j*(d*.5-1.2),1,1,1)
        pair('body',brass,x+1.68,y+h-2,z,1,1,d-2)

    def vine(group,x,y,z,drop):
        b(group,'leaf',x,y,z,1,drop,1)
        for j in range(1,drop,2):
            sign=(-1)**(j//2)
            b(group,'leaf',x+sign*.82,y+j,z-.1,2,1,1,0,0,-24*sign)

    def hump(y,z,w,h,d):
        b('body',fur,0,y-h+1,z,w,h,d,-6)
        b('body',tuft,0,y-h+.2,z+.36,w-2,max(2,h//2),d-2,-8)
        b('body',mane,0,y-h-.61,z+1.1,max(2,w//2),2,max(2,d//2),-13)

    def pony(k):
        api['equine_frame']()
        api['equine_tail']()
        nose(-7.74,-8.87,6 if k=='trovao' else 5,4,'wild_nose')
        b('head','wild_blaze',0,-10.87,-4.96,2,3,1)
        if k=='brasino':
            # Crina longa caída para um lado, com três pontas soltas.
            b('mane',mane,0,-11.7,4.51,4,17,4,-7)
            for j in range(5):
                b('mane',hair if j%2 else 'wild_rim',2.15,-12+j*3.24,4.4,2,6,7,-26,0,-18)
            fringe('head',2.33,-5.21,-7.24,4,2)
            for g in ('front','hind'):
                b(g,mane,0,5.4,.11,5,3,5)
                b(g,hair,0,5.63,2.52,3,3,2,-27)
            b('tail',hair,0,6.53,3.95,3,7,2,15)
        elif k=='alazul':
            b('head',plate,0,-11.51,-2,7,2,6)
            b('head',trim,0,-11.19,-5.13,3,4,1)
            b('head',brass,0,-10.9,-5.73,1,3,1)
            for j in range(5):
                b('mane',plate,0,-11.7+j*3.24,4.57,5,4,4,-12)
                b('mane',trim,0,-10.02+j*3.24,6.61,4,1,2,-12)
            shoulder(5.4,-7,-13,8,6)
            vine('body',-3.8,-5.29,-17.49,6)
            b('tail',brass,0,1.32,2.07,4,2,4)
            for g in ('front','hind'): b(g,plate,0,4.5,.08,4,3,5)
        else:
            api['equine_mane']()
            antlers([(2.46,-10,.23),(5.51,-11,-.66),(8.1,-9.12,-1.19),
                     (10.11,-10,-2.32),(10.74,-13.4,-3.14)],4)
            b('head',mane,0,-11.9,-1.87,8,2,6)
            b('head',tuft,0,-5.36,-5.12,5,3,4,16)
            b('body',tuft,0,-8.9,-13.62,14,13,8,9)
            b('body',mane,0,-4.71,-17.32,9,9,4,16)
            for g in ('front','hind'):
                b(g,tuft,0,-.5,0,5,7,6)
                b(g,hoof,0,7.54,-.17,5,2,6)

    def ursine(k):
        api['bear_frame']()
        api['bear_feet']()
        api['bear_ears']()
        saddle(1.27,-1.45,18,8)
        if k=='fogueira':
            b('body',tuft,0,-.75,-9.67,20,16,9,9)
            b('body',mane,0,3.51,-12.16,16,13,7,13)
            fringe('head',5.28,.65,-4.19,7,4)
            pair('head',tuft,5.11,-5.12,-.66,5,9,7,4,0,18)
            crest('body',7,2,4,4,.31)
            for g in ('front','hind'): b(g,mane,0,3.7,.34,8,4,8)
        else:
            shoulder(8.31,1.16,-9.1,13,9)
            b('head',plate,0,-6.09,-1.91,12,3,9)
            b('head',trim,0,-4.52,-6.34,4,3,2)
            b('head',brass,0,-4.08,-7.34,2,2,1)
            pair('body',plate,7.2,3.41,9,3,8,10,0,0,9)
            for g in ('front','hind'):
                b(g,plate,0,4.4,1.03,8,4,9)
                for x in (-2,0,2):b(g,trim,x,8.02,-4.36,1,2,3,-17)

    def panda(k):
        frames['panda'](k)
        if k=='caramelo':
            hump(-5.5,8.36,13,7,10)
            pair('head',cream,6.45,-6.31,.6,4,5,3,14,0,39)
            b('head',tuft,0,-6.59,-3.49,8,3,5)
            b('head',cream,0,2.36,-8,7,3,4)
            b('body',cream,0,-2.35,-12.71,12,10,4,14)
        elif k=='pimenta':
            fringe('head',5.22,1.27,-6,6,4)
            crest('head',-3.72,-4.74,3,4,.37)
            pair('body',mane,8.13,-5.97,-8,4,13,8,-6)
            for g in ('front','hind'): b(g,hair,0,3.19,0,7,1,8)
        elif k=='guarda':
            shoulder(9.17,-5.1,-8.97,12,8)
            b('head',plate,0,-5.69,-3.8,14,3,7)
            b('head',brass,0,-5.33,-7.4,2,3,1)
            pair('head',trim,6.61,-3.65,-3.25,2,6,6)
            b('front',plate,0,1.07,-.8,8,7,9)
            b('front',trim,0,4.66,-1,9,2,9)
            vine('body',4,-3.5,-13.46,9)
        else:
            tusks(2.91,3.53,-7.09,3.1,5)
            crest('body',-11.63,-5.39,3,5)
            b('head',mane,0,-5.97,-2.38,5,3,7)
            pair('head',mane,6.14,-.22,-3.73,4,8,6,12,0,13)
            b('body',tuft,0,5.29,.68,19,6,20)

    def pig(k):
        frames['pig'](k)
        if k=='paquinha':
            hump(.36,3.08,8,5,7)
            pair('head',tuft,5.21,-4.18,-2.98,3,5,2,10,0,29)
            pair('head','wild_ear',5.62,-3.67,-3.69,2,3,1,10,0,29)
            b('head',cream,0,-4.78,-5.42,4,2,4)
            b('head',cream,0,-3.87,-7.45,2,4,1)
        elif k=='torresminho':
            fringe('head',3.92,-.05,-6.98,4,2)
            crest('head',-5.73,-3.8,3,2)
            crest('body',1.42,-.36,3,3,.36)
            for g in ('front','hind'): b(g,mane,0,2.51,0,5,2,5)
        else:
            b('head',plate,0,-4.61,-3.29,9,2,7)
            nose(-9.94,.35,5,3,brass)
            b('body',plate,0,-1.1,3.22,11,7,6)
            b('body',trim,0,-1.65,3.57,5,1,1)
            shoulder(4.92,-.56,-7.61,7,5)
            b('tail',brass,0,1.5,8,3,2,2)

    def goat(k):
        frames['goat'](k)
        if k=='faisca':
            antlers([(2,-10,-7),(3,-15,-6),(4.5,-17.5,-2),(4,-19,.82)],3)
            fringe('head',1.64,-2.88,-11.64,6,1.2)
            pair('body',mane,4,-18.69,-5.43,5,10,7,11,0,13)
            crest('body',2.63,-17.03,3,3,.43)
            b('head',hair,0,-11.79,-10,2,4,3,10)
        elif k=='bigorna':
            arch('head',[(2,-10.5,-6.77),(5.3,-14.49,-5),(6.54,-14.02,-.83),(6,-16,1.27)],
                 [(trim,3,3),(plate,3,3),(brass,2,2)])
            b('head',plate,0,-12.18,-8.47,8,3,6)
            b('head',brass,0,-11.92,-11.54,2,3,1)
            shoulder(5.38,-17.65,-6.01,9,5)
            b('body',plate,0,-14.3,-8.92,8,6,3,12)
            pair('body',brass,2.8,-12,-10.61,1,1,1)
        else:
            tusks(2.27,-2.55,-10.91,2.7,4.28,1)
            antlers([(2,-10,-7),(4.8,-14.81,-5),(6.81,-13,-1),(7,-9.89,-1.73)],3)
            crest('body',-7,-17.22,3,3,.4)
            b('head',mane,0,-13.2,-6.16,4,4,8)
            pair('head',tuft,3.03,-6,-7.71,3,5,6,-8,0,16)

    def cattle(k):
        frames['cow'](k)
        if k=='ferrugem':
            antlers([(2.7,-3,-1),(6,-6,-1),(6.34,-8,-1.6)],2)
            fringe('head',4.11,-.18,-5.07,5,3.5)
            b('head',tuft,0,-6.17,-4.72,9,4,5)
            crest('body',-10,-2.25,3,4,.41)
            b('tail',hair,0,5.57,9.4,4,4,4,12)
        elif k=='sino':
            arch('head',[(2.7,-3,-2.4),(6.8,-5,-2.1),(7.95,-7.9,-3)],[(plate,3,3),(brass,2,2)])
            shoulder(6,-2.49,-8.76,9,6)
            b('head',plate,0,-4.98,-3.69,9,2,6)
            b('body',trim,0,-.17,-10.88,12,3,4)
            b('body',brass,0,2.19,-12.69,4,4,3)
            b('body',brass,0,5.69,-12.72,5,1,4)
            b('body',trim,0,6.61,-12.81,1,1,1)
        else:
            tusks(2.82,3,-7.55,3.02,5.5)
            antlers([(2.35,-3,-3),(6.37,-4.63,-4.43),(8,-7.6,-5.88)],3)
            b('body',mane,0,-5.11,-9.57,15,13,8,13)
            crest('body',-10,-4.6,3,4,.16)
            b('head',tuft,0,-5.45,-3.71,10,3,5)

    def mushroom(k):
        frames['cow'](k)
        if k=='suspiro':
            b('body',tuft,0,-3.74,-8.38,15,12,7,6)
            b('body',tuft,0,-3.09,4.88,14,11,7,-8)
            b('head',tuft,0,-5.94,-3.87,10,4,7)
            antlers([(3,-3,-1),(5,-6,-1),(6,-5,-4),(5,-2,-4)],2)
            for g in ('front','hind'): b(g,tuft,0,1,0,5,5,6)
            button('body',-2.19,-3.06,4.8,4,bud)
            button('head',1.24,-5.52,-2.5,4,bud)
        elif k=='tamara':
            hump(-2,4.62,11,6,7)
            for i in (-1,0,1):button('body',3.46*i,-7.8+abs(i)*1.34,4.93,4 if i else 5,bud)
            b('head',mane,0,-5.62,-2.31,6,3,5)
            b('body',cream,0,2.41,-11.33,6,8,4,13)
        elif k=='braseiro':
            fringe('head',4.21,-.1,-5.29,6)
            b('body',mane,0,-4.51,-8.6,14,11,7)
            for x,y,z in ((-2,-4.4,-8),(2.4,-3.81,-9),(.45,-2.16,5.26)):
                button('body',x,y,z,5,bud)
                b('body',trim,x,y-3.21,z,4,1,5)
            b('head',hair,0,-5.41,-3.41,6,2,5)
        elif k=='zinabre':
            shoulder(6.2,-3.19,-8.71,10,6)
            b('head',plate,0,-4.74,-4.1,9,2,6)
            antlers([(2.7,-3,-3),(4.91,-5,-2.4),(5.33,-7,-1)],2)
            for sign in (-1,1):
                button('body',3.21*sign,-2,4.91,5,brass)
                vine('body',sign*6.61,.46,4.13,6)
            button('head',-.54,-4.34,-2.4,3,brass)
        else:
            tusks(2.6,3,-7.46,3,5.41)
            b('body',tuft,0,-4.5,-9,14,14,8,-5)
            for g,x,y,z,w in [('body',0,-3.88,-9,6),('head',-1,-3.48,-3,5),('body',2,-2.25,5,4)]:
                button(g,x,y,z,w,mane)
                b(g,brass,x-.55,y-4.22,z,2,1,1)
            pair('head',mane,4.33,.77,-4.01,3,5,5,9,0,14)

    def wool(k):
        # A lã usa o osso do tronco e desaparece ao tosquiar.
        b('body',fur,0,-1,0,9,9,16)
        b('body',cream,0,5.9,.3,8,3,14)
        b('fleece',tuft,0,-2,-5.46,12,11,7,5)
        b('fleece',tuft,0,-1.87,5.51,12,11,7,-4)
        b('fleece',tuft,0,-1.36,0,11,11,9)
        b('head',fur,0,-4,-3.18,7,7,7)
        b('head',tuft,0,-4.98,-2.41,8,3,7)
        ears(4.34,-3.76,-1.48,2,68,mane)
        eyes(2.29,-1.95,-6.73)
        nose(-7.25,.38,4,3,'wild_ear')
        for g in ('front','hind'):boot(g,0,0,0,4,12)
        b('helmet','steel',0,-5.5,-2.98,8,2,6)
        pair('armor','steel',5.83,-1.59,0,2,8,12)
        b('guard','steel',0,1.02,0,5,4,6)
        saddle(-2.26,0,13,7)
        tail(1,8.52)
        if k=='alpaca':
            hump(-1.54,5.46,8,4,6)
            b('body',tuft,0,-5.3,-6.92,9,9,6,8)
            b('head',tuft,0,-3.29,1.61,9,9,6,14)
            pair('head',cream,2.36,-7.44,-.22,2,4,2,-12,0,22)
            b('head',tuft,0,-5.48,-4.42,6,3,5)
        elif k=='tasco':
            tusks(2,2.53,-5.8,2.9,4.24)
            b('head',mane,0,-6.06,-2.63,4,3,6)
            antlers([(2,-3,-.3),(4.49,-5,-2),(5.32,-3.44,-4.82)],2)
            b('body',mane,0,-3.12,-6.3,7,5,6)
        elif k=='estopa':
            fringe('head',3.11,-.04,-4.99,4.65)
            crest('head',-4,-4.74,3,3,.41)
            for j in (5,-5):fringe('fleece',5.39,4.1,j-1,6,1.7)
            b('tail',hair,0,1.7,9.27,4,4,4,21)
        else:
            b('head',plate,0,-5.71,-2.8,8,3,7)
            b('head',brass,0,-5.09,-6.53,2,2,1)
            arch('head',[(2,-4,-.81),(4.58,-6.21,-1.1),(5.27,-5,-3.1)],[(trim,2,2),(plate,2,2)])
            for j in range(3):
                pair('body',plate,5.85-j*.11,-2+2.5*j,-5.53,2,4,6,0,0,7)
                pair('body',brass,6.89-j*.11,-.3+2.5*j,-5.84,1,1,1)

    def spider(k):
        api['weaver']()
        if k=='trufinha':
            ears(4.14,-6.67,.16,3,36,fur)
            nose(-5.06,.45,5,3)
            b('abdomen',fur,0,-6.34,1.34,15,12,14)
            b('abdomen','wild_ear',0,-2.53,9.23,3,3,3)
            b('abdomen','wild_ear',1,-3.74,10.27,2,2,2)
            b('shin',cream,8.61,-1.73,0,4,3,3)
            b('toe',hoof,1,-1.3,0,2,3,2)
        elif k=='caravana':
            ears(4.02,-6.23,.78,3,19)
            b('head',cream,0,.14,-4.75,7,4,4)
            nose(-6.47,.73,5,3,'wild_nose')
            for z in (-2.46,4.57):
                b('abdomen',tuft,0,-8.1,z,14,7,7)
                b('abdomen',mane,0,-9.53,z+.57,8,3,5,-9)
            b('upper',fur,4,-1.63,0,7,4,4)
            b('toe',cream,.72,-1.54,0,3,3,4)
        elif k=='orquidea':
            b('abdomen',mane,0,-6.31,1.48,16,10,15)
            for sign in (-1,1):
                for j in range(3):
                    b('abdomen',bud,sign*(2.9+j*.33),-8.4,2.07+(j-1)*3.59,7,2,5,-19+19*j,0,-24*sign)
            b('abdomen','brass',0,-9.4,2.1,4,4,4)
            antlers([(2,-4,-2.14),(4.4,-7.9,-2.33),(6.74,-8.84,-4.2)],1)
            pair('head',bud,6.74,-9.92,-4.2,2,2,2)
            b('head',hair,0,.31,-5.48,7,4,5)
            pair('head',hoof,1.51,.87,-7.89,1,2,1)
            b('knee','leaf',0,-3.16,0,5,3,6)
        elif k=='pavio':
            for i in range(-2,3):
                beam('abdomen',hair,(i*2,-4,4),(i*4.25,-11+abs(i)*1.43,7.61),2,2)
            fringe('head',4.6,1,-2.61,4,3.91)
            b('knee',trim,0,-2.65,0,6,5,5)
            for n in (3.27,7.45):b('shin',brass,n,-1.64,0,2,3,4)
        else:
            antlers([(4.19,1,-3.37),(7.32,2,-5.14),(7.17,2.66,-9.36),(4.5,1.08,-11.82)],4,True)
            antlers([(4,-3.62,-1.2),(7,-5.51,-3),(8,-6.5,-8.4)],3)
            b('head',fur,0,-6.3,-.22,11,2,7)
            for j in (-1,0,1):
                b('abdomen',mane if j else fur,0,-6.2+.5*abs(j),.65+j*4.93,16,11,5,-8*j)
            b('upper',tuft,3.9,-2.04,0,7,5,5)
            b('knee','wild_scute',0,-3.48,0,6,6,6)

    def brute(k):
        api['heavy']()
        if k=='mangue':
            b('horn',mane,0,-2,-1,4,5,6)
            b('horn',cream,0,-4,-4,3,6,3,24)
            pair('ear','wild_ear',9.24,-18,-3.16,6,10,3,13,0,-26)
            nose(-17.61,-7.42,11,6)
            tusks(4,-1.85,-12.5,4.63,6.3,3)
            b('body',tuft,0,-12.81,14.37,21,20,14)
            b('body','wild_ear',0,-3.15,23.49,4,4,6)
            b('body','wild_ear',1.34,-5.29,25.83,3,4,3)
        elif k=='monte':
            b('horn','wild_horn',0,-2.85,-3,5,6,12,9)
            b('horn','bone',0,-7.74,-10,4,8,4,27)
            b('horn','wild_tip',0,-9.7,-12.5,2,4,4,31)
            hump(-10,13.9,17,12,14)
            b('neck',tuft,0,-11.09,-7.66,15,16,13,10)
            b('neck',mane,0,-12.14,-7.71,8,6,9,13)
            b('head',cream,0,-5.62,-15.81,12,7,5)
            nose(-18.19,-5.67,7,4,'wild_nose')
            b('head',mane,0,1,-12.94,7,6,4,9)
        else:
            b('horn',trim,0,-3.24,-3.7,6,7,12,8)
            b('horn',brass,0,-4.37,-9.06,5,6,3,11)
            b('horn',mane,0,-7.07,-12.78,4,7,6,31)
            crest('head',-10.14,-19.72,5,5)
            crest('body',4,-10.28,6,7,.18)
            fringe('head',7.11,-5.37,-9.12,11,6)
            for g in ('front','hind'):
                b(g,trim,0,19.61,0,10,10,11)
                b(g,brass,0,26.45,0,10,2,12)

    def forager(k):
        api['forager']()
        if k=='urucum':
            for x,y,z in ((-7,-15,9),(6,-15,12),(-2,-15,14),(5,-15,-13),(-6,-15,-11)):
                b('body','leaf',x,y-3,z,2,5,2)
                b('body',bud,x,y-6,z,5,5,5,-12)
                b('body',mane,x,y-6.43,z-1,1,4,4,-12)
                b('body',hair,x,y-7,z,3,2,3)
            fringe('beak',5.83,1.2,-6.73,7,5)
            b('head',tuft,0,-13.41,-6.53,19,8,12)
            b('leg',trim,0,4.03,.21,9,3,10)
        elif k=='jardineiro':
            for z in (-12.38,10.87):
                b('body',plate,0,-16.32,z,29,11,12)
                b('body',trim,0,-17.5,z,30,2,13)
                b('body','leaf',0,-18.04,z,27,2,11)
                for j in (-1,0,1):
                    petals('body',j*7-1,-18.18,z+1.51*j,bud if j else cream,5)
                for side in (-1,1):
                    vine('body',side*14.91,-16.72,z,10 if side<0 else 7)
            b('head',plate,0,-11.47,-6.5,21,5,14)
            b('head',trim,0,-10.72,-13.17,6,6,2)
            b('head',brass,0,-9.41,-14.24,3,3,1)
            b('leg',plate,0,.91,0,9,5,10)
        else:
            antlers([(7,-8,-7),(13,-13,-10),(16,-17,-12),(15,-22,-13)],5)
            antlers([(13,-13,-10),(18,-14,-8),(20,-17,-7)],3)
            b('head',mane,0,-12.03,-7.93,22,7,14)
            b('head',tuft,0,-9,.72,20,9,8)
            b('beak',mane,0,-7.89,-3,15,6,9)
            pair('head',cream,8.02,2.81,-13.64,3,7,4,-18)
            for x,z in [(-7,11.1),(6,-12.3),(7,14.2)]:
                fern('body',x,-15.02,z,7,x*.35)
            b('leg',tuft,0,-3,0,10,9,11)

    def turtle(k):
        # O dorso se articula em (0,11,-10). As nadadeiras seguem os quatro pivôs.
        b('body',cream,0,6.1,11,15,6,20)
        b('body',brass,0,6.57,11,20,2,19)
        b('body','wild_shell',0,2.96,11,19,5,19)
        b('body','wild_scute',0,.11,11,14,5,16)
        for j in (-1,0,1):
            pair('body',plate if k=='escudo' else 'wild_scute',7.21,1.65+.49*abs(j),11+5.94*j,5,5,6,0,0,26)
            b('body',plate if k=='escudo' else fur,0,-.37+.52*abs(j),11+5.85*j,10,3,6)
        b('body',fur,0,7,22.68,4,3,6,-12)
        b('head',fur,0,-3.08,-3.64,8,7,8)
        b('head',cream,0,1.35,-4.37,7,3,8)
        b('head',mane,0,-.05,-7.67,5,2,3)
        pair('head',hoof,1.37,-.41,-8.8,1,1,1)
        eyes(2.81,-1.99,-7.57)
        b('front',fur,6,-.31,0,13,3,6,0,-9)
        b('front',mane,12,.2,1.48,6,2,5,0,-23)
        b('front',brass,9.4,-.5,-1.52,4,1,2,0,-14)
        b('hind',fur,1.13,-.35,3.23,7,2,8,0,-8)
        b('hind',mane,1.85,-.23,6.39,6,2,4,0,-11)
        b('helmet','steel',0,-3.69,-3.7,9,2,7)
        pair('armor','steel',9.36,1.45,11,2,6,17)
        b('guard','steel',1.8,-.96,.26,6,2,5)
        saddle(-.81,10.27,21,7)
        if k=='capucho':
            b('head',tuft,0,-4.51,-3.91,10,3,8)
            pair('head',tuft,4.08,-3.67,-1.43,3,6,5)
            for z in (4.44,17.4):b('body',tuft,0,-1.6,z,19,6,6)
            b('front',tuft,3.31,-1.17,0,7,4,7)
        elif k=='oasis':
            for z in (4.19,17.42):hump(2.83,z,12,6,7)
            ears(4.21,-3.25,-2.1,2,46)
            b('head',tuft,0,-4,-4,6,3,6)
            b('front',cream,10.71,.47,2,9,2,6,0,-23)
        elif k=='canteiro':
            for x,z,w in ((-4,17.45,5),(2.5,18.41,4),(5,4.17,4),(-4,4.28,3)):
                button('body',x,.45,z,w,bud)
                petals('body',x+2,.39,z+1.1,cream,2)
            b('head',tuft,0,-3.77,-3.82,8,2,7)
            button('head',1.65,-3.67,-3.56,3,bud)
        elif k=='caldeira':
            fringe('head',3.48,.18,-5.73,4,3.31)
            for z in (4.01,17.82):
                b('body',mane,0,-1.31,z,12,3,6)
                for j in (-1,0,1):b('body',trim,3.45*j,-3.35+abs(j),z,3,4,4,0,0,12*j)
            b('front',trim,8.71,-.54,.38,6,3,6,0,-17)
        elif k=='escudo':
            for z in (4.13,17.43):
                b('body',trim,0,-.76,z,12,2,3)
                pair('body',brass,3.2,-1.3,z,2,1,2)
            b('head',plate,0,-3.78,-4,9,2,8)
            b('head',brass,0,-3.39,-7.9,2,2,1)
            b('front',plate,6,-.83,0,10,3,6,0,-9)
        else:
            tusks(2.87,2.48,-6.43,3,4.5)
            b('head',mane,0,-4.49,-4.18,4,3,7)
            for z in (4.41,17.32):
                pair('body',mane,4.51,-4,z,3,6,5,-21,0,17)
                pair('body',cream,5.43,-5.04,z+1.35,2,3,3,-21,0,17)
            b('front',mane,4.07,-.82,0,7,3,6,0,-9)

    def aquatic(k):
        api['sea']()
        if k=='maloca':
            antlers([(2.51,-2.57,-1),(5,-4.23,-2),(6.18,-6.31,-2.32)],2)
            nose(-5.28,.13,6,3)
            b('head',cream,0,-3.92,-3.56,2,4,1)
            pair('body',mane,3.67,-6.43,1.04,3,6,6,13)
            pair('fluke',cream,5.4,-1.01,3.27,5,1,4,3,-24)
        elif k=='anemona':
            api['rostrum']()
            b('head',tuft,0,-4.52,-.73,8,3,6)
            button('head',1.72,-4.08,-1.21,3,bud)
            for sign,group in ((-1,'finR'),(1,'finL')):
                for j in range(3):
                    b(group,bud if j!=1 else cream,sign*(3+j*2.05),-.71,j+4,2,1,7,6,-sign*(8+17*j))
                button('body',sign*2.46,-7.38,10.44,3,bud)
        elif k=='duna':
            api['rostrum']()
            b('head',cream,0,.05,-7.5,4,3,5)
            nose(-9.35,.15,4,2,'wild_nose')
            ears(3.91,-4.49,.21,2,46)
            b('body',fur,0,-9.74,.48,7,4,5,13)
            b('body',tuft,0,-10.36,11.41,6,5,6,-6)
            b('tail',mane,0,-4.39,5.31,3,4,5,-18)
        elif k=='rebite':
            b('head',plate,0,-4.49,-.46,9,3,7)
            b('head',plate,0,.21,-6,6,3,7)
            b('head',brass,0,.66,-9.51,5,2,1)
            for j in range(3):
                b('tail',plate,0,-3.14+.29*j,1.78+3.12*j,7-j,5-j//2,3,-5)
            for sign,group in ((-1,'finR'),(1,'finL')):
                b(group,trim,sign*3.07,-1.36,1.06,7,2,6,0,-16*sign)
                b(group,plate,sign*6.49,-1.13,3.12,5,2,5,0,-31*sign)
                b(group,brass,sign*4.19,-1.83,1.12,1,1,1)
        elif k=='morsa':
            b('head',tuft,0,.12,-4,8,4,5)
            b('head','wild_nose',0,.04,-6.32,4,2,2)
            whiskers(2.38,1.43,-6.37,3.42)
            arch('head',[(2.42,2,-5.41),(3.39,5.27,-6.82),(3.07,8.16,-7.29)],
                 [('bone',2,2),(cream,1,1)])
            b('body',tuft,0,-7.51,.22,11,10,7,8)
            b('tail',mane,0,-3,4.17,6,3,6,-8)
        else:
            pair('head',fur,5.91,-3.15,-1.65,6,5,4)
            api['parts']['eyes'].clear()
            pair('eyes','wild_iris',7.5,-1.3,-3.73,2,2,1)
            b('head',mane,0,-4.16,-1.01,11,3,6)
            b('head',cream,0,1.71,-4.11,7,3,5)
            pair('head','wild_horn',5.18,-5.11,1.47,3,4,6,-25,18)
            pair('fluke',fur,7.25,-1.09,4.57,4,2,8,0,28)
            b('body',mane,0,-13.31,11.72,2,7,5,-32)

    recipes={'horse':pony,'polar_bear':ursine,'pig':pig,'goat':goat,'panda':panda,
             'cow':cattle,'mooshroom':mushroom,'sheep':wool,'spider':spider,'ravager':brute,
             'sniffer':forager,'turtle':turtle,'dolphin':aquatic}
    for name,row in api['additions'].items():
        recipes[row['base']](name)
        write(name)
