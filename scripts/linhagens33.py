"""Modelagem das cinquenta linhagens naturais, em pixels no referencial de cada osso."""
def build(api):
    b,pair,arch,beam,saddle,write=[api[k] for k in ('b','pair','arch','beam','saddle','write')]
    herd,paints,shades=api['herd'],api['paints'],api['shades']
    for name,desc in herd.items():
        paints[name]=[shades(desc[t]) for t in ('pelo','marca','detalhe','detalhe')]

    def antlers(points,thick=2,barley=False):
        # Os dois lados compartilham a curva, com a ponta mais estreita que a base.
        segments=[]
        for i in range(len(points)-1):
            size=max(1,thick-(i+1)*thick//len(points))
            segments.append(('wild_bib' if barley else 'wild_tip' if size==1 else 'wild_horn',size,size))
        arch('head',points,segments)

    def petals(group,x,y,z,color='wild_bib',size=3):
        b(group,'leaf',x,y-2,z,1,3,1)
        b(group,color,x,y-2.2,z,size,1,1)
        b(group,color,x,y-2.25,z,1,1,size)
        b(group,'brass',x,y-2.65,z,1,1,1)

    def fern(group,x,y,z,height,lean):
        beam(group,'wild_mane',(x,y,z),(x+lean,y-height,z+1),1,1)
        for j in range(3):
            h=(.24+j*.27)
            for side in (-1,1):
                at=(x+h*lean,y-height*h,z+h)
                beam(group,'leaf' if j!=2 else 'wild_rim',at,
                     (at[0]+(3-j*.6)*side,at[1]-1.2,at[2]+.46),1,2)

    def button(group,x,y,z,w=4,cap='wild_capspot'):
        b(group,'wild_bib',x,y-2,z,1 if w<5 else 2,3,2)
        b(group,cap,x,y-3.1,z,w,2,w)
        b(group,cap,x,y-3.83,z,w-2,1,w-2)

    def shell(group,top,z,span,length):
        # Borda contínua e três fileiras de placas desencontradas.
        b(group,'wild_rim',0,top+2.8,z,span,2,length)
        b(group,'wild_shell',0,top+1.4,z,span-1,3,length-1)
        d=max(2,(length-1)//3)
        for j in (-1,0,1):
            b(group,'wild_scute',0,top-.58+.56*abs(j),z+j*(d+.13),span//2,3,d)
            pair(group,'wild_scute',span*.32,top+.63+.49*abs(j),z+j*(d+.1),max(2,span//3),3,d,0,0,22)

    def whiskers(x,y,z,width):
        for i in range(2):
            arch('head',[(x,y+i*.59,z),(x+width,y+.2+i*1.2,z-1)], [('wild_bib',1,1)])

    def ears(x,y,z,size,tilt=26,color='wild_pelt'):
        pair('ear',color,x,y,z,size,size+1,2,-7,0,tilt)
        pair('ear','wild_ear',x+.12,y+.46,z-.75,size-1,size-1,1,-7,0,tilt)

    def boot(group,x,y,z,w,h,hoof=True,coat='wild_pelt'):
        b(group,coat,x,y-.44,z,w,h-1,w+1)
        b(group,'wild_sock',x,y+h-4.41,z,w,3,w)
        if hoof:
            b(group,'wild_hoof',x,y+h-2,z-.33,w,2,w+1)
            b(group,'wild_nostril',x,y+h-1.92,z-w/2-.68,1,2,1)
        else:
            b(group,'wild_mane',x,y+h-2.74,z-.25,w+1,3,w+2)
            for dx in (-1,0,1): b(group,'wild_claw',x+dx*1.7,y+h-1.3,z-w/2-1.34,1,1,1,-9)

    def trunk(x,y,z,w,h,d,girth=0):
        b('body','wild_pelt',x,y,z,w,h,d)
        b('body','wild_belly',x,y+h-2.14,z,w-2,3,d-4)
        b('body','wild_shoulder',x,y-.32,z-d*.33,w+1,h,round(d*.36),4)
        b('body','wild_hind',x,y+.31,z+d*.34,w+1,h-1,round(d*.35),-5)
        pair('armor','steel',w*.5+.59,y+.34,z,2,h-3,d-5)
        saddle(y-.35,z,w+2+girth,max(4,h//2)+1)

    def mask(x,y,z,outer=4):
        pair('head','wild_mane',x,y-1.13,z+.58,outer,4,1,0,0,-24)

    def eyes(x,y,z):
        pair('eyes','wild_iris',x,y,z,2,2,1)

    def nose(z,y,width,h=3,part='wild_ear'):
        b('head',part,0,y,z,width,h,3)
        pair('head','wild_nostril',width*.235,y+.72,z-1.24,1,1 if h<4 else 2,1)

    def tail(y,z,bristle=False,curled=False):
        if curled:
            b('tail','wild_ear',0,y,z,2,3,3,18)
            b('tail','wild_ear',0,y-.68,z+1.7,2,2,2)
            b('tail','wild_ear',0,y-.94,z+.53,1,1,2)
        else:
            b('tail','wild_pelt',0,y,z,2,6 if bristle else 3,2,16)
            b('tail','wild_tail' if bristle else 'wild_bib',0,y+(4.72 if bristle else 1.26),z+1,3,3,3,8)

    def cow_frame(k):
        trunk(0,-2.43,-1.8,12,10,19,1 if k in ("malhado","novelo","jabuboi") else 0)
        b('head','wild_pelt',0,-4.2,-3.2,9,9,7)
        b('head','wild_bib',0,.64,-6.47,7,4,3)
        ears(5.33,-4.34,-2.84,3,75 if k=='malhado' else 57,'wild_mane')
        eyes(3,-1.97,-6.69)
        nose(-7.68,.47,6 if k!='malhado' else 5,4,'wild_nose' if k in ('capriao','jabuboi','cupim') else 'wild_ear')
        tail(.84,8.19,k!='malhado',k=='malhado')
        for leg in ('front','hind'): boot(leg,0,0,0,4,12)
        b('helmet','steel',0,-5.06,-4.2,9,2,5)
        b('guard','steel',0,3,0,5,3,6)

    def cow(k):
        cow_frame(k)
        if k=='novelo':
            b('body','wild_ruff',0,-3.6,-8,15,12,8,-5)
            b('body','wild_ruff',0,-2.67,5.09,14,10,7)
            b('head','wild_ruff',0,-5.72,-3.48,10,4,7)
            b('head','wild_ruff',-.94,-4.46,-6.4,4,3,3,0,0,12)
            antlers([(3,-4,0),(5,-6,-1),(6,-4,-3),(5,-2,-3)],2)
            for leg in ('front','hind'): b(leg,'wild_ruff',0,1.4,0,5,5,6)
        elif k=='capriao':
            antlers([(2.74,-3,-3),(4.13,-8,-2),(4.87,-10,.9),(5,-10.6,5.31)],3)
            pair('head','wild_mane',1,3.8,-5.87,2,5,2,14,0,-5)
            b('head','wild_bib',0,-3.95,-6.48,2,5,1)
            b('body','wild_mane',0,-4.3,-9,6,4,7)
        elif k=='malhado':
            pair('head','wild_ear',4.46,-3.51,-4.42,3,5,2,13,0,-22)
            antlers([(2.8,-3,-2.6),(3.26,-5.9,-3)],2)
            b('body','wild_cheek',0,2.15,-1.76,13,7,13)
            b('head','wild_blaze',0,-4.38,-6.45,2,4,1)
        elif k=='jabuboi':
            shell('body',-3.15,4.84,15,9)
            pair('body','wild_scute',6.15,-1.82,-7.04,3,7,7,0,0,12)
            b('head','wild_scute',0,-5.2,-2.5,8,2,6)
            pair('head','wild_rim',4,.1,-4.12,2,2,5)
            for leg in ('front','hind'): b(leg,'wild_rim',0,10.21,0,5,1,7)
        elif k=='cupim':
            b('body','wild_ruff',0,-6.45,-9.1,11,9,7,-8)
            b('body','wild_mane',0,-7.8,-9.67,7,3,5,-6)
            b('body','wild_bib',0,1.29,-11.54,7,11,4,11)
            b('body','wild_bib',0,9.82,-10.37,4,5,3,16)
            antlers([(3,-3.2,-2),(6,-4,-3),(7.75,-5.7,-4)],2)
            pair('head','wild_mane',3,-2.9,-6.77,3,1,1,0,0,6)

    def pig_frame(k):
        trunk(0,-.24,-2,10,8,16,2 if k=="couraca" else 0)
        b('head','wild_pelt',0,-4,-3.85,9,8,8)
        b('head','wild_cheek',0,.46,-6,9,4,5)
        ears(3.91,-5.46,-2.8,3,39 if k!='queixada' else 12)
        eyes(2.99,-1.97,-7.73)
        nose(-8.87,.22,5,3)
        for leg in ('front','hind'): boot(leg,0,0,0,4,6)
        b('helmet','steel',0,-4.68,-4.4,9,2,7)
        b('guard','steel',0,.2,0,5,3,6)
        tail(1.3,6.49,False,k!='queixada')

    def pig(k):
        pig_frame(k)
        if k=='pompom':
            b('head','wild_ruff',0,-5.75,-4.72,10,4,7)
            pair('head','wild_ruff',4.26,-1.44,-4.24,3,6,6,0,0,14)
            b('body','wild_ruff',0,-1.54,3.28,12,10,7)
            b('body','wild_ruff',0,-1.04,-8.25,13,11,6)
            b('tail','wild_ruff',0,-.47,8.53,4,4,4)
        elif k=='torresmo':
            antlers([(2.52,-3,-5),(3,-6.24,-4),(3.73,-7.59,-1),(4.7,-6.7,1.56)],3)
            pair('head','bone',3.32,1.28,-8.43,1,3,2,-12,0,18)
            b('head','wild_mane',0,3.24,-7.65,3,3,2,22)
            b('body','wild_mane',0,-1.3,-8.65,4,3,6,-11)
        elif k=='couraca':
            shell('body',-1.18,-2,13,17)
            b('head','wild_scute',0,-4.69,-4.37,9,2,6)
            pair('head','wild_rim',4.34,.3,-5,1,3,4)
            for leg in ('front','hind'): b(leg,'wild_rim',0,4.94,-.25,5,1,6)
        elif k=='pintado':
            button('body',-3.18,-.35,3.56,5)
            button('body',3,.1,4,4)
            button('head',-1.83,-3.92,-2.68,4)
            b('head','wild_bib',.5,-4.38,-6.72,4,2,3,0,0,-12)
            pair('head','wild_horn',3.82,-4.7,-5.52,1,3,1,8,0,26)
        else:
            b('head','wild_mane',0,1.78,-6.96,10,4,7)
            b('head','wild_pelt',0,-2.61,-9.12,6,5,5)
            nose(-11.65,-1.8,6,4,'wild_nose')
            antlers([(3.4,3,-8),(5.9,2,-10),(6.3,-3.6,-11)],3,True)
            b('head','wild_mane',0,-6,-3.26,3,4,8,9)
            b('body','wild_mane',0,-2,.99,4,3,12,4)


    def goat_frame(k):
        trunk(0,-17.34,-.68,10,10,16)
        b('head','wild_pelt',0,-11.32,-7.27,7,8,8)
        b('head','wild_cheek',0,-7.4,-10.1,6,6,6,21)
        b('head','wild_bib',0,-2.46,-10.63,3,3,3,14)
        nose(-12.35,-5.22,5,3,'wild_nose')
        ears(4.31,-10.36,-5.33,3,75 if k=='floco' else 38,'wild_mane')
        eyes(2.42,-8.34,-11.21)
        for leg in ('front','hind'): boot(leg,1,0,1.41,3,10)
        b('helmet','steel',0,-11.91,-8.2,7,2,6)
        b('guard','steel',1,3,1.4,4,3,5)
        tail(-15.65,7.6)

    def goat(k):
        goat_frame(k)
        if k=='floco':
            b('body','wild_ruff',0,-18.17,4.8,12,12,7)
            b('body','wild_ruff',0,-18.31,-6.74,13,12,6)
            b('head','wild_ruff',0,-12.65,-7.05,8,4,8)
            antlers([(2.4,-10,-7),(4.85,-13,-7),(6,-13,-4),(6.5,-9,-3),(6,-8,-6)],3)
            b('head','wild_ruff',0,-2,-10.5,4,4,3,9)
        elif k=='bambui':
            mask(2.3,-8.34,-11.21,3)
            b('body','wild_mane',0,-17.62,-5.52,11,11,5)
            antlers([(2.3,-11,-7),(2.63,-13,-6),(3.2,-14.56,-4.23)],2)
            for leg in ('front','hind'): b(leg,'wild_mane',1,3.53,1.5,4,5,5)
            b('head','wild_mane',0,-2.29,-10.94,2,3,2)
        elif k=='quelina':
            shell('body',-17.97,4.79,12,8)
            b('head','wild_scute',0,-12.23,-6,8,3,7)
            for j in range(3):
                pair('body','wild_scute',4.86,-16.66+j*.92,-6+j*3.08,3,5,3,0,0,13)
            antlers([(2,-11,-8),(3,-13,-6),(4,-13,-2)],2)
        elif k=='amanita':
            antlers([(2.4,-10.1,-7.04),(3.75,-14,-5.1),(5.67,-15.9,-2)],3,True)
            button('head',-.55,-10.69,-8.58,6)
            button('body',2.35,-16.9,5.76,4)
            button('body',-2.02,-16.9,5.53,5)
            b('head','wild_bib',0,-11.34,-10.81,2,5,1)
        else:
            b('body','wild_pelt',0,-20.34,4.46,9,7,6,-10)
            b('body','wild_mane',0,-21.47,4.35,6,2,4,-13)
            b('head','wild_ruff',0,-8.97,-4.3,6,9,6,-14)
            b('head','wild_bib',0,-3.86,-8,4,6,4,17)
            antlers([(2,-10,-8),(3,-13,-7),(3.81,-14.2,-4.8)],2)
            pair('head','wild_mane',2.53,-9.31,-11.16,3,1,1,0,0,13)

    def panda_frame(k):
        trunk(0,-5.79,0,18,15,26,2 if k=="cagado" else 0)
        b('head','wild_pelt',0,-5,-1.4,14,11,10)
        pair('head','wild_cheek',5.76,.47,-4.14,4,6,6,0,0,14)
        ears(6.22,-7.32,-.32,4,34,'wild_mane')
        mask(3.58,-1.97,-6.96,5)
        eyes(3.93,-2.54,-6.96)
        b('head','wild_bib',0,-.25,-7.15,7,5,4)
        nose(-8.46,.2,6 if k in ('goiaba','mimoso') else 4,3,'wild_ear' if k in ('mimoso','goiaba') else 'wild_nose')
        for leg in ('front','hind'): boot(leg,0,0,0,6,9,False,'wild_mane')
        b('helmet','steel',0,-5.91,-3,13,2,7)
        b('guard','steel',0,1.16,0,8,3,9)
        tail(-1.5,13.67,False,k=='goiaba')

    def panda(k):
        panda_frame(k)
        if k=='mimoso':
            antlers([(4,-4,-3.7),(6,-7,-4.2),(7.8,-8.27,-3.7)],3)
            b('body','wild_mane',0,-5.85,-9.61,19,16,8)
            b('head','wild_blaze',0,-5.3,-5.76,3,4,2)
            b('body','wild_bib',0,1.44,-12.5,11,9,5,11)
        elif k=='goiaba':
            pair('head','wild_ear',6.26,-5.64,-2.43,4,4,3,14,0,-36)
            b('body','wild_belly',0,4.1,-1.36,19,7,15)
            b('head','wild_ear',0,-.85,-8.14,7,4,3)
            whiskers(5,2,-6.68,3)
        elif k=='merengue':
            b('body','wild_ruff',0,-6.41,-9.67,20,17,10)
            b('body','wild_ruff',0,-6.17,9.47,20,16,10)
            b('head','wild_ruff',0,-7.44,-2.8,13,4,8)
            b('head','wild_ruff',-1.27,-8.58,-3.16,6,3,6)
            for leg in ('front','hind'): b(leg,'wild_ruff',0,.48,0,8,4,8)
        elif k=='cagado':
            shell('body',-6.43,0,21,27)
            b('head','wild_scute',0,-6.27,-.8,11,3,8)
            pair('head','wild_rim',6.48,1.56,-4,2,2,6)
            for leg in ('front','hind'): b(leg,'wild_scute',0,.15,0,8,5,8)
        else:
            b('body','wild_ruff',0,-6.23,-10,19,16,8)
            button('body',5,-5.6,9.36,6,'wild_rim')
            button('body',-3,-5.6,10.32,7,'wild_rim')
            button('head',1,-5,-1.34,5,'wild_rim')
            b('head','wild_blaze',0,-4.89,-6.12,2,3,1)

    def horse(k):
        api['equine_frame']()
        if k!='samambaia':
            nose(-7.95,-8.85,5,4,'wild_nose')
        if k not in ('samambaia','cascote'): api['equine_tail']()
        if k in ('ruao','boreal'): api['equine_mane']()
        if k=='ruao':
            button('body',-2.52,-7.69,2.36,5)
            button('body',3.51,-7.63,3.12,4)
            button('head',-.2,-11.43,-1.42,4)
            antlers([(2.24,-10.41,-2),(4.9,-11.4,-3),(6,-13,-2.7)],2,True)
            b('head','wild_bib',0,-10.43,-4.82,2,3,1)
        elif k=='domino':
            pair('ear','wild_mane',3.41,-13.64,2.48,3,4,3,-7,0,27)
            pair('mane','wild_mane',1.35,-11.23,5.21,2,15,3,-5,0,5)
            b('head','wild_mane',0,-12.35,-.56,3,2,7)
            b('body','wild_mane',0,-7.67,-12.73,12,11,6)
            for leg in ('front','hind'): b(leg,'wild_mane',0,3,.58,4,5,4)
        elif k=='cascote':
            for j in range(4):
                b('mane','wild_scute',0,-11.84+j*3.46,4.84+.24*j,5,4,3,-12)
            pair('body','wild_scute',5.12,-7.91,-12.54,3,7,8,8,0,14)
            shell('body',-8.61,2.87,13,7)
            b('tail','wild_shell',0,0,2.71,5,9,3,-9)
            b('tail','wild_rim',0,8,2.34,4,5,2,11)
            b('head','wild_scute',0,-11.8,-.5,7,2,7)
        elif k=='boreal':
            b('body','wild_ruff',0,-9.32,-13.47,14,13,9,6)
            b('head','wild_ruff',0,-5.72,1.08,8,10,8,-6)
            pair('ear','wild_pelt',3.4,-12.83,2.26,3,4,3,0,0,25)
            b('head','wild_bib',0,-5.42,-6.03,5,3,5,11)
            for leg in ('front','hind'):
                b(leg,'wild_ruff',0,4.2,.6,6,5,6)
                for x in (-1.6,0,1.6): b(leg,'wild_claw',x,8.58,-2.43,1,1,2)
        else:
            b('head','wild_rim',0,-8.68,-8.52,6,6,5,10)
            pair('head','wild_nostril',1.46,-7.42,-10.74,1,2,1)
            b('mane','wild_mane',0,-11.83,5.22,5,16,4,-4)
            for j in range(4):
                pair('mane','leaf',2.48,-11.44+3.27*j,5.42,2,5,3,-19,0,22)
            fern('body',-2.72,-7.5,2.63,5,-1.5)
            petals('body',2.21,-7.79,3.82,'wild_rim')
            b('tail','wild_mane',0,0,2.36,4,10,4)
            pair('tail','leaf',1.47,7.34,2.38,2,6,3,8,0,14)


    def bear(k):
        api['bear_frame']()
        api['bear_feet']()
        api['bear_ears']()
        saddle(1.27,-1.45,18,8)
        if k=='bisao':
            b('body','wild_mane',0,-1.27,-10.13,20,18,10,-6)
            b('body','wild_ruff',0,-3.21,-10.74,14,5,8)
            b('head','wild_ruff',0,-7.93,-3.29,13,5,8)
            b('head','wild_mane',0,3,-6.42,7,7,5,12)
            antlers([(4,-2,-2),(7.53,-2.82,-4),(10,-5,-4.41),(10.6,-8.72,-4.72)],3)
            nose(-10,-.31,6,4)
        elif k=='cogurso':
            b('body','wild_ruff',0,1.14,-11.53,19,16,8)
            for x,z in [(-8,-10),(8,-10),(5,9),(-4,11)]:
                button('body',x,1.74,z,6 if x<0 else 5)
            pair('head','wild_horn',4.21,-6.12,-2.59,2,3,2,-12,0,32)
            b('head','wild_bib',0,-5,-6.8,2,5,1)
        elif k=='dromurso':
            b('body','wild_pelt',0,-3.57,9.75,14,9,11,-7)
            b('body','wild_mane',0,-5.81,10,10,4,7,-9)
            b('body','wild_bib',0,1.82,-12.41,15,17,7,5)
            b('head','wild_bib',0,1,-9.53,6,4,5,8)
            pair('head','wild_mane',3.55,-4.03,-6.57,3,1,1,0,0,9)
            b('head','wild_ruff',0,4,-7,4,4,4,14)
        elif k=='fucudo':
            nose(-10.85,-1.18,7,5)
            b('head','wild_pelt',0,.24,-7.94,9,5,4)
            antlers([(3.19,3.17,-8.1),(4.78,2.64,-10.17),(5.37,.02,-11.69)],2,True)
            pair('ear','wild_ear',4.93,-6.46,.35,4,4,2,-19,0,35)
            b('body','wild_mane',0,.47,-10,6,4,8,13)
            tail(3.83,16.76,False,True)
        else:
            b('body','wild_mane',0,1,9.35,17,6,13)
            b('body','wild_mane',0,.82,-10.19,18,7,10)
            for x,z,h in [(4,11,6),(-4,8,4),(-5,-11,4)]:
                fern('plume',x,1.53,z,h,x*.48)
            petals('plume',-.2,.61,11,'wild_rim')
            nose(-10.24,-.83,7,4,'wild_rim')
            b('head','wild_mane',0,-6.38,-.72,11,4,8)

    def spider(k):
        api['weaver']()
        if k=='pelucia':
            ears(4.73,-6.97,1,3,29,'wild_mane')
            b('head','wild_pelt',0,-5.48,-.37,12,3,8)
            b('head','wild_bib',0,.31,-4.74,5,3,3)
            b('head','wild_nose',0,.43,-5.95,2,1,1)
            b('abdomen','wild_mane',0,-5.42,-2.63,16,12,6)
            b('abdomen','wild_ruff',0,-6.62,3.28,16,14,10)
            b('shin','wild_ruff',4,-2,0,5,4,4)
        elif k=='malha':
            ears(5.87,-3.39,.9,3,73)
            antlers([(3,-4,-2.6),(5.7,-5,-2),(6.93,-7.39,-2.4)],2)
            nose(-4.93,.47,5,3)
            b('abdomen','wild_hind',0,-6.86,.8,14,13,14)
            b('abdomen','wild_bib',0,-2.6,7.92,9,6,2)
            b('shin','wild_sock',7.13,-1.61,0,4,3,3)
            b('toe','wild_hoof',1,-1.28,0,2,3,2)
        elif k=='navalha':
            antlers([(2.64,3.28,-3.37),(5.38,3.93,-6),(6.53,1.61,-8),(6.63,-2.93,-9)],3,True)
            b('head','wild_pelt',0,-4.8,.5,12,3,7)
            nose(-5.61,.12,6,3,'wild_nose')
            b('abdomen','wild_mane',0,-6.69,2.29,6,4,11)
            for j in range(3):
                b('abdomen','wild_mane',0,-10+j*.66,1.64+3*j,3,5,3,-29)
            b('knee','wild_horn',0,-3.96,.34,3,4,3,-17)
            b('shin','wild_horn',5,-1.88,-.23,8,4,2)
        elif k=='nevasca':
            ears(4.42,-6,1.41,3,22)
            pair('head','wild_ruff',4.68,-4.32,-.03,4,8,7,0,0,14)
            b('head','wild_bib',0,.35,-4.88,5,4,4)
            b('head','wild_nose',0,.18,-6.54,3,2,1)
            b('abdomen','wild_ruff',0,-6,.4,17,14,14)
            b('abdomen','wild_ruff',0,-4.3,7.71,12,9,5)
            b('upper','wild_pelt',4.17,-1.94,0,7,4,4)
            b('shin','wild_ruff',4,-2.42,0,7,5,5)
        else:
            ears(3.83,-7.57,1.71,3,17)
            b('head','wild_mane',0,-6.73,.59,3,3,7)
            b('head','wild_bib',0,.47,-5.15,5,4,4)
            nose(-6.76,1.24,4,2,'wild_nose')
            b('abdomen','wild_mane',0,-6.73,3.84,4,4,9)
            b('abdomen','wild_tail',0,-4.87,9.58,4,9,5,24)
            b('shin','wild_sock',9.62,-1.54,0,4,3,3)
            b('toe','wild_hoof',1,-1.38,0,3,3,3)

    def brute(k):
        api['heavy']()
        if k=='barranco':
            b('horn','wild_horn',0,-2.49,-1,5,6,8)
            b('horn','bone',0,-3.61,-8.26,4,5,9,12)
            b('horn','wild_tip',0,-7.81,-13,3,7,3,29)
            b('body','wild_ruff',0,-12.19,13.76,20,14,13,-4)
            b('neck','wild_bib',0,6.63,-12.23,12,12,8,12)
            nose(-17.03,-5.98,8,5)
            b('head','wild_bib',0,-20.57,-12,4,8,3)
        elif k=='carneirao':
            b('head','wild_ruff',0,-22.8,-6.39,18,8,15)
            b('head','wild_bib',0,-1,-12.75,8,7,6,14)
            pair('body','wild_ruff',8.53,-13.2,-6.9,7,17,12,0,0,8)
            for y,z,h,d,a in [(-5,-1,8,6,0),(-10,-4.5,7,5,26),(-10,-9,5,8,-7),(-8,-14,8,4,-18),(-2,-13.32,6,4,23),(2,-10,3,6,0)]:
                b('horn','wild_horn' if y<0 else 'bone',0,y,z,5 if y<0 else 3,h,d,a)
        elif k=='quebranta':
            b('horn','wild_horn',0,-1.87,-1.55,6,6,9)
            b('horn','wild_tip',0,-1.92,-7.81,4,4,7,-8)
            b('head','wild_mane',0,-3.15,-13,17,7,13)
            antlers([(5.5,1.4,-15),(10,2,-18.6),(12,-3,-23.6),(13,-10,-24.52)],5,True)
            b('head','wild_pelt',0,-10.2,-17.86,11,8,8)
            nose(-21.49,-8.54,10,6,'wild_nose')
            b('head','wild_mane',0,-24.6,-4.55,6,7,15,6)
            for j in range(3): b('body','wild_mane',0,-16+j*.71,6.7+j*5,5,6,5,-21)
        elif k=='brumoso':
            b('horn','wild_mane',0,-5,-.22,6,8,6,11)
            b('horn','wild_ear',0,-3.66,-3.25,4,4,1)
            b('horn','wild_horn',0,-2,-5.3,3,4,5,19)
            b('body','wild_mane',0,-13.14,-7,21,24,11)
            pair('head','wild_mane',5.27,-13.67,-12.5,6,8,3,0,0,-18)
            b('head','wild_bib',0,-7.6,-14.18,14,8,8)
            b('head','wild_nose',0,-6.38,-17.78,7,4,2)
            b('front','wild_mane',0,11,0,12,18,12)
        else:
            b('horn','wild_pelt',0,-4,-1,6,8,7)
            b('horn','wild_horn',0,-4,-6.27,4,4,7,18)
            b('horn','bone',0,-7.58,-10.3,3,6,3,24)
            b('head','wild_ruff',0,-20.86,-2,19,17,14)
            b('head','wild_bib',0,-8.2,-14.68,12,9,10)
            b('head','wild_nose',0,-8.4,-19.17,8,4,3)
            for leg in ('front','hind'):
                b(leg,'wild_ruff',0,22,0,12,11,12)
                for x in (-3.4,0,3.4): b(leg,'wild_claw',x,34,-6.72,2,3,4,-12)


    def forager(k):
        api['forager']()
        if k=='algodao':
            b('body','wild_ruff',0,-16.12,11.6,29,17,16,-4)
            b('body','wild_ruff',0,-16.34,-14.25,30,18,14,7)
            b('head','wild_ruff',0,-13,-5.8,22,7,14)
            b('head','wild_ruff',1,-12.35,-11.83,9,7,6,0,0,-7)
            pair('head','wild_mane',5.73,-6.26,-11.46,7,7,3,0,0,-17)
            b('leg','wild_ruff',0,-1,0,9,6,10)
            antlers([(8,-8,-6),(11,-12,-7),(14,-11,-3),(14,-7,-1),(13,-5,-5)],4)
        elif k=='chifrudo':
            antlers([(6,-7,-7),(7.82,-13,-6),(9.37,-18,-1.94),(10.2,-20,4.57),(11.5,-18,9.1)],5)
            pair('beak','wild_mane',1.48,2.6,-5.3,3,7,4,17,0,10)
            b('beak','wild_bib',0,8,-3.83,3,4,3,-6)
            b('head','wild_blaze',0,-10.15,-11.31,4,8,3)
            b('body','wild_ruff',0,-16.79,-14.63,23,11,11)
            b('body','wild_ruff',0,-16.22,11,26,11,14)
        elif k=='terrario':
            shell('body',-15.68,.26,31,39)
            pair('head','wild_scute',8,-9.6,-2,6,8,10)
            b('head','wild_scute',0,-11.55,-4.4,15,4,12)
            b('leg','wild_scute',0,-.35,0,9,6,10)
            fern('plume',-7,-15,9,6,-2.2)
            fern('plume',5,-15.3,13,4,1.55)
            petals('plume',-1,-15.97,11)
            petals('plume',8,-15,-12,'wild_rim')
        elif k=='campino':
            antlers([(7,-8,-6),(12,-10,-7),(16,-11,-8),(18,-15,-9)],4)
            b('body','wild_hind',0,-15.84,11,27,11,15)
            b('body','wild_shoulder',0,-16,-13,28,13,13)
            b('head','wild_bib',0,-10.17,-11.48,5,7,3)
            b('beak','wild_ear',0,-5.93,-8.56,13,8,5)
            pair('beak','wild_nostril',3.12,-4.58,-10.93,2,3,1)
            tail(-1,20,True)
        else:
            b('head','wild_mane',0,-15.3,-5.1,7,7,13,-10)
            b('body','wild_pelt',0,-15.74,11.75,26,10,15)
            b('body','wild_ruff',0,-16.33,-14,27,15,13,6)
            for j in range(3):
                b('body','wild_mane',0,-19.29+j*.58,5.5+j*4.39,5,7,4,-19)
            arch('beak',[(4,2,-5),(8,3,-9),(10,-2,-12),(11,-7,-13)],[('bone',4,4),('wild_bib',3,3),('wild_bib',2,2)])
            b('beak','wild_mane',0,1.63,-6.72,16,6,11)
            b('nose','wild_ear',0,-2.42,-3.94,9,3,8)

    def marine(k):
        api['sea']()
        if k=='toninha':
            b('head','wild_mane',0,-3.77,-.14,9,5,7)
            pair('head','wild_bib',4.26,-2.53,-1.68,1,2,3,11)
            b('head','wild_sea',0,-.18,-4.2,6,3,4)
            b('head','wild_nose',0,-.01,-5.92,4,1,2)
            b('body','wild_mane',0,-7.27,3.32,10,6,8)
            b('body','wild_mane',0,-13.26,11.64,2,6,4,-13)
            pair('fluke','wild_mane',5.99,-.8,3.37,4,1,4,4,-21)
        elif k=='hipocampo':
            api['rostrum']()
            b('head','wild_rim',0,-5,.28,3,3,6,-14)
            pair('head','wild_flipper',2.37,-6,1.72,2,4,2,-31,0,23)
            for j in range(3):
                b('tail','wild_rim',0,-5.11+.63*j,1.66+j*2.57,1,4,3,-37)
            pair('fluke','wild_rim',4.68,-.48,4.39,6,1,2,0,-20)
            b('head','wild_blaze',0,-3.97,-3.24,2,4,1)
        elif k=='boto':
            b('head','wild_sea',0,-.27,-4.72,6,3,5)
            nose(-6.91,-.11,5,3)
            b('head','wild_bib',0,2.74,-5.19,5,1,5)
            pair('head','wild_ear',3.74,-3.95,.76,2,3,2,-27,0,41)
            b('tail','wild_rim',0,-2.26,6.78,6,4,4,-6)
            b('body','wild_sea',0,-6.16,5.91,10,6,10)
        elif k=='espuma':
            b('head','wild_ruff',0,-4.79,.82,10,4,5)
            b('head','wild_ruff',0,-5.62,-1.23,6,3,4)
            b('head','wild_bib',0,.44,-4.33,6,3,4)
            pair('head','wild_horn',4.32,-3.87,.03,2,3,3,21,0,32)
            b('body','wild_ruff',0,-7.32,.59,11,8,5)
            pair('fluke','wild_bib',5.82,-.65,3.06,4,1,4,4,-21)
        else:
            b('head','wild_rim',0,-.43,-4.98,6,4,5)
            pair('head','wild_nostril',1.48,.56,-7.29,1,2,1)
            b('head','wild_mane',0,-4.64,-.3,8,3,6)
            whiskers(2.64,1,-5.11,3.2)
            for s,g in ((-1,'finR'),(1,'finL')):
                for j in range(3):
                    b(g,'wild_rim' if j==1 else 'wild_mane',s*(3.3+j*1.91),-.57,6.06+j,1,1,7,4,-18*s)
            pair('tail','wild_mane',2.61,-3,5,2,3,9,-6)

    bases={'cow':cow,'pig':pig,'panda':panda,'goat':goat,'spider':spider,'polar_bear':bear,
           'ravager':brute,'sniffer':forager,'horse':horse,'dolphin':marine}
    for name,spec in herd.items():
        if name in api['additions'] or name in api['final_pairs']: continue
        bases[spec['base']](name)
        write(name)

    from linhagens35 import build as extend
    extend(api,{'cow':cow_frame,'goat':goat_frame,'pig':pig_frame,'panda':panda_frame},
           antlers,ears,eyes,nose,boot,tail,petals,fern,button,whiskers)
