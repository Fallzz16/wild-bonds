"""Três silhuetas de camelo, dois javalis, uma fornalha ambulante e um cetáceo."""
def build(api):
    b,pair,arch,beam,saddle,write=[api[k] for k in ('b','pair','arch','beam','saddle','write')]
    fur,mane,sock='wild_pelt','wild_mane','wild_sock'
    plate,edge,brass='wild_cast','wild_edge','wild_enamel'
    beard,bone,hoof='wild_bristle','wild_bib','wild_hoof'

    def flared_tusks(x,y,z,span,h,bound=False,black=False):
        points=[(x,y,z),(x+span,y+.26,z-1.55),(x+span+1.31,y-h*.52,z-3),
                (x+span+.83,y-h*.88,z-4.18),(x+span-.24,y-h,z-4.93)]
        arch('head',points,[(edge if black else 'wild_horn',4,4),
                           (mane if black else 'bone',3,3),(edge if black else bone,2,2),
                           (brass if black else bone,1,1)])
        if bound:
            pair('head',brass,x+span+.38,y-h*.28,z-2.19,4,2,4,-12,0,10)

    def shield(x,y,z,h,d):
        pair('body',edge,x,y,z,3,h,d)
        pair('body',plate,x+.82,y-.45,z,3,h-1,d-1,0,0,6)
        pair('body',brass,x+2.21,y+h-3.03,z,1,1,d-1)
        for sign in (-1,1):
            pair('body',brass,x+2.48,y+1,z+sign*(d/2-1.43),1,1,1)

    def camel(k):
        # Os dois bancos acompanham as costas do camelo quando ele se senta.
        steel=k=='fortaleza'
        b('body',fur,0,-11.84,-9.96,15,16,26)
        b('body','wild_shoulder',0,-11.32,-19.78,16,16,9,6)
        b('body','wild_hind',0,-11.53,-.24,16,15,9,-6)
        b('body',bone,0,1.4,-9.45,13,4,20)
        b('body','wild_ruff',0,-15.16,-9.74,12,7,9)
        b('body',mane,0,-16.25,-9.38,8,4,6)
        # Pescoço curvo, com a mandíbula fina e os olhos nivelados com a pelagem.
        beam('head',fur,(0,.14,-.84),(0,-11.2,-5.78),8,9)
        beam('head',fur,(0,-9.54,-4.9),(0,-17.62,-11.24),7,8)
        beam('head',bone,(0,-2.14,-5.56),(0,-14.17,-11.31),5,4)
        b('head',fur,0,-21.04,-11.61,8,8,10)
        b('head','wild_cheek',0,-19.32,-17.21,7,6,6,8)
        b('head',bone,0,-16.06,-18.52,7,4,7,-4)
        b('head','wild_nose',0,-17.67,-20.81,6,3,4)
        pair('head','wild_nostril',1.65,-17.12,-22.59,1,1,1)
        b('head',mane,0,-14.82,-21.91,5,1,1)
        pair('eyes','side_eye',4,-19.51,-14.18,1,3,4)
        pair('ear',mane,3.58,-23.54,-8.98,3,5,3,-13,0,27)
        pair('ear','wild_ear',3.97,-22.85,-10.18,2,3,1,-13,0,27)
        b('tail',fur,0,-9.15,4.91,3,12,3,14)
        b('tail',mane,0,1.2,6.47,4,6,4,11)
        for g in ('hind','front'):
            b(g,fur,0,-.55,0,5,12,6)
            b(g,'wild_shoulder',0,9.12,.04,5,5,5)
            b(g,fur,0,13.1,.31,4,8,4)
            b(g,sock,0,18.84,0,5,3,5)
            b(g,hoof,0,21,-.52,6,2,7)
            if k=='dromodonte':
                b(g,'wild_ruff',0,1,.12,6,9,7)
                b(g,'wild_nostril',0,21.13,-3.89,1,2,1)
            elif steel:
                b(g,plate,0,10.55,0,6,7,6)
                b(g,brass,0,15.66,0,7,1,7)
            else:
                b(g,mane,0,13.47,0,5,5,5)
                b(g,beard,0,13.38,1.96,5,7,2,16)
        pair('armor','steel',7.93,-11.54,-10.53,2,11,23)
        b('helmet','steel',0,-21.77,-12.02,9,2,9)
        b('guard','steel',0,11.33,0,7,5,7)
        # Manta corrida com dois assentos separados pela corcova.
        b('saddle','hide',0,-12.69,-10.23,17,2,23)
        for z in (-16.74,-3.58):
            b('saddle','dark',0,-13.63,z,12,2,8)
            b('saddle','hide',0,-14.07,z,9,2,7)
            pair('saddle','hide',8.12,-12.43,z,1,6,7)
            pair('saddle','dark',8.49,-12.34,z,1,9,2)
            pair('saddle','brass',8.62,-6.47,z,1,2,3)
        for z in (-20.45,.3):
            b('saddle','hide',0,-15.19,z,10,3,2)
            b('saddle','rim',0,-15.61,z,7,1,2)
        pair('bridle','hide',3.96,-20.38,-11.56,1,7,1,-8)
        pair('bridle','brass',3.87,-15,-12.06,1,2,2)
        b('bridle','hide',0,-19.26,-18.87,8,2,2)
        if k=='dromodonte':
            flared_tusks(2.7,-13.64,-16.99,3.94,6.55)
            b('head',mane,0,-22.56,-10.87,4,3,9)
            for j in range(5):
                b('head',mane,0,-21.47+3.64*j,-5.52+j*2.14,4,6,4,-21)
            pair('head','wild_ruff',3,-13.6,-5.74,4,12,8,24,0,12)
            b('body',mane,0,-13.16,-21.61,17,12,7,-8)
            b('body',fur,0,-16.66,-9,8,4,6)
        elif steel:
            b('body',plate,0,-16.52,-9.86,15,7,7)
            b('body',edge,0,-17.42,-9.87,12,2,6)
            for x in (-5,0,5): b('body',plate,x,-18.13,-9.87,3,2,5)
            shield(7.44,-11.6,-20.64,13,8)
            shield(7.33,-11.91,.37,12,8)
            for j in range(4):
                pair('head',plate,3.29,-15.49+3.52*j,-7.44+j*1.94,3,5,8,-19)
                pair('head',brass,4.84,-12.36+3.52*j,-8.29+j*1.94,1,1,6,-19)
            b('head',edge,0,-21.75,-11.84,9,2,10)
            b('head',brass,0,-21.39,-16.87,2,3,1)
            b('body','leaf',-9.97,-9.62,-20,1,9,1)
            for j in range(4):
                b('body','leaf',-10,-9.4+2*j,-20+(-1)**j,1,2,2,25*(-1)**j)
            b('body','flower',-10.4,-3.77,-19.94,1,3,3)
            b('body','brass',-10.62,-2.71,-19.94,1,1,1)
        else:
            b('head',mane,0,-21.88,-11.81,8,2,8)
            b('head',beard,0,-22.37,-14.17,4,2,4)
            for j in range(4):
                arch('veil',[(3.84,-15,-14+j*1.76),(5.64,-10.66,-13+j*2.02),
                             (6.69,-7.45+1.06*j,-12.57+j*2.21)],[(mane,1,1),(beard,1,1)])
            for j in range(3):
                pair('body',mane,7.14,-12.38,-11.78+2.19*j,2,10,3,0,0,7)
                pair('body',beard,7.61,-3.17,-11.78+2.19*j,2,4+j,2)
            b('tail',beard,0,4.81,7,3,4,3,12)

    def boar(k):
        iron=k=='couracado'
        b('body',fur,0,-6.56,0,16,14,26)
        b('body','wild_shoulder',0,-7.78,-8,18,16,12,7)
        b('body','wild_hind',0,-5.81,9,15,13,9,-5)
        b('body',mane,0,3.91,-2,15,5,19)
        b('head',fur,0,-3.21,-7.95,14,12,16)
        b('head',mane,0,-1.52,-14.61,13,10,8)
        b('head',fur,0,.3,-17.15,10,8,7)
        b('head','wild_nose',0,1.29,-20,11,6,4)
        pair('head','wild_nostril',2.83,2.58,-21.97,2,3,1)
        b('head',mane,0,7.27,-16.8,12,3,8)
        pair('ear',mane,7.26,-4.27,-4.29,5,5,3,4,0,41)
        pair('ear','wild_ear',7.83,-3.34,-5.43,3,3,1,4,0,41)
        pair('eyes','side_eye',7,-.38,-12.53,1,3,4)
        pair('head',edge,6.26,-2.26,-12.71,2,2,6,-7,0,-7)
        flared_tusks(5.28,5.79,-12.63,4.26,12.79,iron,not iron)
        b('tail',mane,0,.42,14.11,3,5,3,29)
        for g,w,h in [('front',6,14),('hind',5,11)]:
            b(g,fur,0,-1,0,w,h-1,w+1)
            b(g,edge,0,h-5,-.32,w,5,w+1)
            pair(g,hoof,w*.23,h-2.84,-.78,3,3,w+1)
            b(g,plate if iron else mane,0,2.52,0,w+1,h-6,w+2)
            b(g,brass,0,h-5,0,w+1,1,w+2)
        b('helmet','steel',0,-4,-12.3,15,2,9)
        pair('armor','steel',8.21,-6.34,0,3,11,20)
        b('guard','steel',0,3.16,0,8,5,9)
        saddle(-7.86,1.13,19,9)
        if iron:
            shield(8.33,-8.13,-8.72,14,10)
            b('head',plate,0,-4.06,-9,14,3,14)
            b('head',edge,0,-3.36,-15.63,9,3,6,-9)
            b('head',brass,0,-3.52,-15.88,3,2,5,-9)
            for j in range(3):
                b('body',plate,0,-7.52+j*.4,7.46+j*2.37,16-j,5,3,-8)
            pair('head',plate,6.2,3,-5,4,6,9,-9,0,13)
        else:
            b('head',mane,0,-4.5,-8.31,6,4,14)
            for j in range(4):
                b('head',edge,0,-6.06-j*.91,-13.93+j*3.38,4,5+j,3,-18)
                b('head',brass,0,-5.42-j*.89,-15.17+j*3.38,2,2,1,-18)
            for z in (-11,-7,8,11):
                b('body',edge,0,-11.31,z,6,6,4,-18)
                b('body',beard,0,-11.83,z+.74,3,1,3)
            for j in range(3):
                arch('veil',[(6.65,5,-7.21+2*j),(9.38,8.37,-6.26+2*j),
                             (10.18,11.44,-4.66+2*j)],[(mane,1,1),(beard,1,1)])

    def furnace():
        # A grelha fica abaixo da linha dos olhos e pulsa junto com o tronco.
        b('body',mane,0,-6.82,0,16,15,15)
        b('body',plate,0,-6.65,0,17,13,13)
        b('body',edge,0,-6.06,-7.46,16,14,2)
        b('body',plate,0,-7.34,-7.04,17,3,4)
        b('body',brass,0,-5.18,-8.89,15,1,1)
        b('body',plate,0,-4.29,-8.72,3,5,2)
        pair('eyes','wild_iris',4.14,-3.32,-8.17,3,2,1)
        pair('body',brass,6.93,-3.24,-8.42,1,1,1)
        b('body',plate,0,1.19,-7.9,15,6,2)
        b('stars','glow',0,1.93,-8.89,11,4,1)
        for j in range(-2,3): b('body',edge,j*2.31,1.51,-9.38,1,5,1)
        b('body',edge,0,6.11,-8.93,14,2,2)
        b('body',edge,0,-5.41,7.03,16,12,2)
        for j in (-1,0,1): b('body',plate,0,.07+j*3,8.22,12,2,2,-11)
        for side in (-1,1):
            group='fanL' if side>0 else 'fanR'
            for j in range(3):
                x=side*8.13
                beam(group,brass,(x,-3+3*j,-2.24),(side*13.73,-6.1+5*j,-1.74),1,2)
                beam(group,edge,(x,-3+3*j,2.1),(side*14.71,-5.4+5*j,2.68),1,2)
                b(group,brass,side*14.49,-6.14+j*5,2.41,2,1,2)
            b('body',edge,side*7.02,-8.81,4.97,4,6,4)
            b('body',brass,side*7.02,-9.38,4.97,4,2,4)
            b('body','dark',side*7.02,-9.76,4.97,3,1,3)
        b('leg',mane,0,-.21,0,4,15,5)
        b('leg',plate,0,4,-.47,5,8,6)
        b('leg',brass,0,9.7,-.47,6,1,6)
        b('leg',edge,0,12.51,-.65,6,3,7)
        b('leg',hoof,0,15,-.96,6,1,8)
        b('guard','steel',0,4.7,-.34,6,5,7)
        b('armor','steel',0,-6.94,7.09,17,12,4)
        saddle(-7.52,-1.06,18,5)

    def geyser():
        api['sea']()
        api['rostrum']()
        # Duas chaminés curtas atrás do assento, com bordas de cobre.
        for side,group in ((-1,'finR'),(1,'finL')):
            b('body',mane,side*2.96,-10.27,10.94,3,5,4,-12,0,9*side)
            b('body',brass,side*3.21,-11.31,11.35,3,2,4,-12,0,9*side)
            b('body','dark',side*3.32,-11.68,11.58,2,1,3,-12,0,9*side)
            for j in range(3):
                b(group,beard if j==1 else mane,side*(3.42+2.53*j),-.63,4.49+j,2,1,7-j,5,-side*(13+10*j))
                beam('veil',beard if j!=1 else mane,(side*3.58,1.52,-3.36+j),(side*(7.3-j*.41),2.66+j*.73,-2.81+j*1.92),1,1)
        b('head',mane,0,-4.46,-.44,6,2,6)
        b('head',bone,0,-4.09,-2.73,2,2,3)
        b('head',brass,0,-.31,-6.61,4,1,3)
        pair('head',hoof,1.05,-.46,-7.23,1,1,1)
        pair('tail',mane,2.49,-2,5,2,3,7,-7,0,5)
        pair('fluke',beard,6.71,-.91,4.35,3,1,6,3,-21)
        pair('fluke',mane,3.64,-.82,4.47,3,1,6,4,-13)

    for name,row in api['final_pairs'].items():
        if row['base']=='camel': camel(name)
        elif row['base']=='hoglin': boar(name)
        elif row['base']=='strider': furnace()
        elif row['base']=='dolphin': geyser()
        else: raise ValueError(name)
        write(name)
