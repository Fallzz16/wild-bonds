"""Geometria, UV e pintura dos híbridos. Coordenadas em pixels relativas às juntas dos pais."""
from math import radians
import sys
import expressao
from pelagem import natural,shades
import superficies
import origens76
import legado77
import camelos
import epicos123
from golem_art import assets, client, layout, texture, png

# Cada faixa avança da sombra para a luz. Os materiais de cada linhagem compartilham as sombras.
paints = {
    "bastiao": [
        "293235 455253 737e79 a0a69c c9cabb eee9cf fff7da", # ferro antigo
        "11262c 163b3e 1c5651 26746b 419685 76c298 a9dcb2", # azinhavre
        "361c19 6a3827 a05a30 c58a42 e8b257 fbd680 fff3b7",
        "063737 00765d 0eaa72 37de83 81ffb2 c9ffcc f5fff0"],
    "cabranha": [
        "2f4262 506884 85a4ba b3ccde dcecf3 eafaff fffeff", # lã
        "0a122d 171d41 2c376b 3a5487 4f78a1 7692be a7bef0",
        "184775 177da8 2eb5cb 60ddeb 98eff4 cefbff f5ffff",
        "2832a4 135bec 0e9bff 22daff 7dfbff d1ffff ffffff"],
    "coralume": [
        "082433 0b4355 106577 158b94 2bb4ae 71dccc b3f4d6", # laguna
        "081729 0a283b 0d414d 185b5a 218467 50ad76 92d788",
        "551b38 8f2346 c93853 f46363 ff9179 ffc49a ffe7ba",
        "af5225 f49524 ffc731 ffe557 fff389 fffbb7 fffff0"],
    "ursabrasa": [
        "493647 816267 ab8d85 d1b8a8 efdeca fff4e0 fffbef", # neve e cinza
        "0f0d19 1b1825 292335 433443 60414a 87504a b97058",
        "300f21 6c1e27 ad3025 e25520 fa8827 ffbd45 ffe37d",
        "a01008 e43109 ff5a0c ff9313 ffd14d fff696 ffffd3"],
    "altaneiro": [
        "17192e 292945 423c64 615582 82739a b19ec3 d5cbe4", # tempestade
        "272050 4a338e 7154c6 9f77ed c8aaff e6d6ff fffaff",
        "422025 74422e a26840 c69158 eeb85e ffdb92 fff5be",
        "4326cb 7745f9 a75aff c785ff e4afff f7deff ffffff"],
    "musgante": [
        "3d3c38 706557 968971 c8b99a ece0bb fff1cf fffae3", # panda
        "0d2825 173e30 2c5b34 548435 82a73b aad757 dbf492",
        "331f20 5a3728 885432 b2763a de9940 ffca56 ffed94",
        "235131 408235 72b63e a6eb42 e0ff69 f8ff9a ffffdc"]
}
base = dict(dark="080816 111320 1c2029 2b2d36 37404a 515866 747f87",
            hide="211322 412027 71302b 984635 bf6a3c dc9557 f1bc86",
            brass="45232b 77422b a26733 cd8c33 f4b849 ffdb82 fff0b5",
            bone="594249 916e61 b49377 d9b385 eacd9f ffe4bf fffcea",
            steel="23232b 3e3e47 676770 94949a bbbcc2 e0e0e3 ffffff",
            flower="5a1333 912133 c33941 ec4750 ff8564 ffc17d ffecbc",
            leaf="122929 22432f 3b652e 578438 85aa37 a5cf52 daee8b")

def paint(form, finish, face, x, y, w, h):
    eye=expressao.paint(finish,face,x,y,w,h)
    if eye:return eye
    if form=="domino" and finish=="wild_pelt" and face in ("left","right") and (w,h)==(9,7):
        # A máscara do panda acompanha a pele, sem uma placa na frente do olho.
        col=w-1-x if face=="left" else x
        if (y==1 and col in (1,2,3)) or (y in (2,3,4) and col<4) or (y==5 and col in (2,3)):
            return "second2" if y<4 else "second3"
    seed = (x*3643 + y*2797 + x*y*167 + w*311 + h*7) % 941
    if finish.startswith("wild_"):
        return natural(form,finish[5:],face,x,y,w,h,seed,herd)
    if finish in ('coat','felt','shell','jade','onyx','cliff','frost','sand','fire','silk','cap',
                  'gills','wool','pelt','line','root','rune','ash','teeth','snow','fin','light','star'):
        return pigment(finish,face,x,y,w,h,seed)
    if form=="ferrabras":
        color=foundry(finish,face,x,y,w,h,seed)
        if color: return color
    edge = min(x, y, w-1-x, h-1-y)
    sun = 1 if face == 'top' else (-1 if face == 'bottom' else 0)
    ramp = {'fur':'main','iron':'main','tile':'second','scale':'main',
            'moss':'second','lava':'second','mane':'second','ice':'accent',
            'wood':'accent','horn':'accent','rim':'brass','tuft':'dark'}.get(finish,finish)
    v = 3 + (seed < 161) - (seed > 790) + sun
    if finish in ('iron','steel','rim','tile','hide','brass'):
        if edge == 0:
            v = (5 if x == 0 or y == 0 else 1) + sun
            if min(w,h) > 4 and (x==w-1 or y==h-1): v=0
        elif edge == 1 and x in (1,w-2) and y in (1,h-2) and min(w,h)>4:
            v = 5
        elif finish == 'tile':
            v += (min(x,w-1-x,y,h-y) >= 2) + ((x+y)%6==1)
        elif finish != 'hide':
            v += ((x+y//2)%9 in (1,2)) - (y*3>h*2)
        if min(w,h)==1: v=4+sun-(seed<170)
    elif finish in ('fur','tuft','mane'):
        v += (y==0) - (y>h*.76) + ((x*3-y//3)%7==0)
        if y==h-1 and seed<390: v-=1
    elif finish == 'ice':
        v += 2*((x+y//2)%5==0) + (y<h//3) - (y>h*.72)
        if x==w-1: v=5
    elif finish == 'horn':
        v += (x==0) - (x==w-1) + (y==0) - (y%4==3)
    elif finish == 'moss':
        v += (seed%4==0) + (y<h*.35) - (y>h*.65)
        if face != 'top' and y>=h-1-seed%3: v-=1
        if edge>=1 and seed%103==0: ramp,v='glow',4
    elif finish == 'wood':
        v += ((x+y//4)%3==0) - ((x-y//5)%4==1)
    elif finish == 'lava':
        v -= 1
        if (x+y//2+(y%5==2)+w)%8==2 or (y-x//2)%10==5:
            ramp,v='accent',2+seed%3
    elif finish == 'scale':
        v += ((x+y//2)%4==0) - (y*3>h*2)
        if seed%31==0: ramp,v='glow',4
    elif finish == 'glow':
        v=5 if y==0 or x*2==w-1 else 3
    elif finish=='bone':
        v += 1 - (y==h-1)
    return ramp+str(max(0,min(6,v)))

parts, transforms = {}, {}
def b(group, finish, x, y, z, w, h, d, rx=0, ry=0, rz=0):
    """X e Z centrais. Y na borda superior. Inclinação ao redor do centro da caixa."""
    if group == "ear":
        group = "earL" if x > 0 else "earR"
    if expressao.digit(group,finish,x,y,z,w,h,d,rx):
        name=group+('Left' if x>0 else 'Right' if x<0 else 'Middle')
        if name not in transforms:
            transforms[name]='root',(x,y+h*.5,z+d*.4,0,0,0)
        px,py,pz=transforms[name][1][:3]
        x,y,z,group=x-px,y-py,z-pz,name
    parts.setdefault(group,[])
    if rx or ry or rz:
        key = 'facet'+str(len(transforms))
        transforms[key] = group,(x,y+h/2,z,radians(rx),radians(ry),radians(rz))
        x,y,z,group = 0,-h/2,0,key
    parts.setdefault(group,[]).append((finish,round(x-w/2,3),round(y,3),round(z-d/2,3),w,h,d))

def pair(group,finish,x,y,z,w,h,d,rx=0,ry=0,rz=0):
    for side in (-1,1):
        b(group,finish,x*side,y,z,w,h,d,rx,ry*side,rz*side)

def saddle(y,z,span,hang):
    # Friso, costura, arção, cantle e correias seguem a largura do tronco.
    b("saddle","hide",0,y-.5,z,span,2,10)
    b("saddle","dark",0,y-1,z,8,1,8)
    b("saddle","hide",0,y-1.38,z,7,1,7)
    b("saddle","hide",0,y-2.25,z+4,9,3,2,-12)
    b("saddle","hide",0,y-1.85,z-4,8,2,2,14)
    b("saddle","rim",0,y-2.3,z-4,3,1,2)
    pair("saddle","hide",span/2-.45,y,z,1,hang,7)
    pair("saddle","dark",span/2-.1,y,z,1,hang+2,2)
    pair("saddle","brass",span/2+.1,y+hang-1,z,1,2,3)
    pair("saddle","rim",span/2-.12,y+.22,z+3.5,1,hang,1)

# Paleta de cada ninhada. O primeiro tom é o pelo, o segundo é a marca e o terceiro o detalhe.
broods={
    "boiadeiro": ("aa6041", "412f2e", "f4e7cc"),
    "veludo": ("e7d6b9", "704e43", "b59172"),
    "dunario": ("ce9252", "503932", "f1ce8e"),
    "cerdoso": ("875342", "372932", "d9a076"),
    "bamburso": ("ede3cb", "353039", "a7806b"),
    "lanurso": ("f4e9d5", "63534c", "b99b78"),
    "cascurso": ("cfb488", "4a6851", "c5984e"),
    "rochedo": ("847772", "3d3840", "dbbf98"),
    "rubrombo": ("833637", "493337", "f3ddc8"),
    "cornamar": ("518498", "33526d", "f5e2bf"),
    "marfim": ("dce9e9", "526578", "9cb9cc"),
    "floronte": ("974539", "526c3d", "ffce77"),
    "trufao": ("865347", "493439", "e9ae83"),
    "fiandeira": ("f2e7ce", "544250", "ba8869"),
    "aranquel": ("4d8575", "305545", "d0a957"),
}

import csv
from pathlib import Path
with Path(__file__).with_name('linhagens33.csv').open(encoding='utf8') as source:
    herd={row['id']:row for row in csv.DictReader(source,delimiter=';')}

with Path(__file__).with_name('linhagens35.csv').open(encoding='utf8') as source:
    additions={row['id']:row for row in csv.DictReader(source,delimiter=';')}
herd.update(additions)
with Path(__file__).with_name('linhagens36.csv').open(encoding='utf8') as source:
    final_pairs={row['id']:row for row in csv.DictReader(source,delimiter=';')}
herd.update(final_pairs)

def equine_eyes(half_width=3.5,z=-3.69):
    # O centro da lâmina coincide com a face lateral do crânio.
    pair("eyes","equine_eye",half_width,-9.5,z,1,3,4)

def write(form):
    revised=form in epicos123.FORMS
    if '--epicos123' in sys.argv and not revised:
        parts.clear()
        transforms.clear()
        return
    legacy=form in herd or form in broods
    if "--legado77" in sys.argv and not legacy:
        parts.clear()
        transforms.clear()
        return
    if "--origens76" in sys.argv and form not in origens76.FORMS:
        parts.clear()
        transforms.clear()
        return
    if "--equines" in sys.argv and not any(box[0]=="equine_eye" for box in parts.get("eyes",())):
        parts.clear()
        transforms.clear()
        return
    if "--new36" in sys.argv and form not in final_pairs:
        parts.clear()
        transforms.clear()
        return
    if "--new35" in sys.argv and form not in additions:
        parts.clear()
        transforms.clear()
        return
    if "--new33" in sys.argv and (form not in herd or form in additions or form in final_pairs):
        parts.clear()
        transforms.clear()
        return
    if "--new31" in sys.argv and form not in broods:
        parts.clear()
        transforms.clear()
        return
    if "--natural" in sys.argv and form not in ("serrano","montes","marinho"):
        parts.clear()
        transforms.clear()
        return
    if revised: epicos123.sculpt(form,b,pair)
    origens76.sculpt(form,b,pair)
    if legacy:legado77.anatomy(form,herd,parts,b,pair)
    model=form.capitalize()+'Parts'
    atlas=512 if revised or form in herd or form in broods or form in ("colosso","eremita","ferrabras") else 256
    scale,insets=expressao.socket(form,parts,transforms,herd)
    relief={} if form=="ferrabras" else superficies.offsets(parts,transforms)
    try:
        if revised:regions,dims=epicos123.uv(parts,layout,atlas)
        else:regions=layout(parts,atlas)
    except ValueError:
        if form not in origens76.FORMS:raise
        atlas=512
        regions=layout(parts,atlas)
    ramps=dict(base, **dict(zip(('main','second','accent','glow'),paints[form])))
    if revised:epicos123.colors(form,ramps)
    colors={k+str(i):c for k,s in ramps.items() for i,c in enumerate(s.split())}
    epic=form not in herd and form not in broods and form not in ('serrano','montes','marinho')
    colors.update(expressao.palette(form,herd,ramps.get('glow'),epic))
    def surface(form,finish,face,x,y,w,h):
        if revised:
            pigment123=epicos123.ink(form,finish,face,x,y,w,h)
            if pigment123:return pigment123
        detail=camelos.paint(form,finish,face,x,y,w,h)
        if detail:return detail
        ink=expressao.relief(paint(form,finish,face,x,y,w,h),finish,face,x,y,w,h)
        if legacy:return legado77.relief(finish,face,x,y,w,h,ink)
        return origens76.finish(form,finish,face,x,y,w,h,ink)
    png(assets/'entity/mutations'/(form+'.png'),texture(form,regions,atlas,surface),colors)
    lines=['package dev.wildbonds.client;', '', 'import net.minecraft.client.model.*;', '',
           '/** Gerado com as texturas por scripts/mutations.py. */',
           f'final class {model} {{','    static ModelPart build() {',
           '        var data=new ModelData();','        var root=data.getRoot();']
    if form=='ferrabras':
        lines.insert(6,f'    static final int CREST={frame_start};')
    parents={t[0] for t in transforms.values()}
    for key,cubes in parts.items():
        parent,pose=transforms.get(key,('root',None))
        trans='ModelTransform.NONE' if not pose else 'ModelTransform.of('+','.join(f'{round(i,5)}f' for i in pose)+')'
        store=f'var {key}=' if key in parents else ''
        lines.append(f'        {store}{parent}.addChild("{key}",ModelPartBuilder.create()')
        for index,(finish,x,y,z,w,h,d) in enumerate(cubes):
            key_uv=dims[finish,w,h,d] if revised else (finish,w,h,d)
            u,v=regions[key_uv]
            inset=insets.get(finish) or superficies.dilation(relief.get((key,index)))
            if key_uv[1:]!=(w,h,d) and finish not in insets:
                bias=relief.get((key,index),(0,0,0))
                inset=superficies.dilation(tuple(a-n*.5 for a,n in zip(bias,(w,h,d))))
                x,y,z=round(x-w*.5,4),round(y-h*.5,4),round(z-d*.5,4)
                w,h,d=key_uv[1:]
            lines.append(f'            .uv({u},{v}).cuboid({x}f,{y}f,{z}f,{w},{h},{d}{inset})')
        lines[-1]+=f',{trans});'
    w,h,d=scale
    lines.extend([f'        var model=TexturedModelData.of(data,{atlas},{atlas}).createModel();',
                  '        var socket=model.getChild("socket");',
                  f'        socket.xScale={w}f; socket.yScale={h}f; socket.zScale={d}f;',
                  '        return model;' ,'    }','}','',''])
    (client/(model+'.java')).write_text('\n'.join(lines).rstrip()+'\n',encoding='utf8',newline='\n')
    parts.clear()
    transforms.clear()

# Bastião. Ferro, cobre oxidado, trepadeiras e o coração de uma forja.
b("body","second",0,-10,5,17,19,30)
b("body","iron",0,-12.65,3,16,9,28)
b("body","dark",0,3,3,14,9,26)
b("body","iron",0,-11.6,16,19,17,10)
b("body","rim",0,-10.3,20.5,14,13,2)
b("body","second",0,-9.6,21.2,12,11,2)
b("body","brass",0,-6.5,22.35,4,5,1)
for z in (-5,2,9):
    pair("body","iron",8.4,-7,z,3,13,6,0,0,7)
    pair("body","brass",9.68,1,z,1,2,3)
for x,z in ((6,11),(6.4,17)):
    pair("body","second",x,-15,z,4,6,5,-18,0,12)
    pair("body","accent",x+.9,-19,z+1,2,6,3,-22,0,14)
b("neck","dark",0,-1,-9,11,11,19)
for z in (-13,-8,-3):
    b("neck","second",0,-2.1,z,13,12,3)
b("head","iron",0,-20,-5,16,19,15)
b("head","second",0,-20.8,-7,17,6,14)
b("head","rim",0,-16,-14,16,2,2)
b("head","dark",0,-13.75,-13,15,5,2)
pair("head","iron",4,-15.4,-14.7,8,3,2,0,0,-9)
pair("eyes","glow",4.52,-11.95,-14.1,4,2,1)
pair("eyes","glow",1.94,-10.8,-14.2,1,2,1)
b("head","iron",0,-12,-14.85,4,12,5)
b("head","accent",0,-3.6,-15.2,5,2,5)
b("head","dark",0,-5.5,-11,14,4,5)
b("head","second",0,-2.5,-9,15,4,12)
pair("head","bone",5.6,-5.8,-14.1,2,5,2,8,0,7)


pair("head","rim",8.4,-11,-5,2,5,5)
pair("jewels","glow",6.38,-17.36,-14.31,2,1,1)
# Cada chifre é reutilizado na animação da investida em primeira pessoa.
b("horn","second",0,-2,-1,6,6,7,8)
b("horn","rim",0,-2.5,-4,5,6,3,12)
b("horn","iron",0,-4,-8,4,5,8,-19)
b("horn","accent",0,-7,-12,3,6,4,28)
b("horn","bone",0,-10,-13.5,2,5,2,20)
b("horn","bone",0,-12,-14,1,3,1)
for leg in ("front","hind"):
    b(leg,"dark",0,1,0,7,34,7)
    b(leg,"iron",0,.5,0,10,14,11)
    b(leg,"second",0,12,0,9,5,9)
    b(leg,"brass",0,15.5,0,8,2,8)
    b(leg,"iron",0,19,0,8,11,9)
    b(leg,"second",0,28,0,9,4,10)
    b(leg,"rim",0,31.56,0,9,1,10)
b("front","second",0,-1.4,0,12,7,12)
b("front","iron",0,-3,0,10,4,10)
b("front","accent",0,-6,0,6,4,6)
b("front","iron",0,22,-.5,10,9,11)
b("front","dark",0,31.7,-1,10,5,11)
for x in (-3.45,0,3.45):
    b("front","iron",x,31.4,-5.7,3,5,5)
    b("front","second",x,35.2,-5,3,2,6)

pair("hind","dark",2.25,32,-1,4,5,11)
b("helmet","steel",0,-22,-8,18,4,11)
pair("helmet","steel",8.7,-14,-11,2,9,6)
b("guard","steel",0,-1,0,13,6,13)
b("guard","steel",0,25,0,11,5,13)
pair("armor","steel",9.5,-10,5.7,3,14,11)
saddle(-13.4,-3.9,17,7)
write("bastiao")

# Cabranha. Carapaça azul, juba de cabra, estalactites e oito olhos em duas fileiras.
b("body","second",0,-12,0,12,8,13)
b("body","fur",0,-12.65,-2,13,6,9)
pair("body","fur",5.6,-10,-4.5,3,7,5,12,0,-12)
pair("body","ice",5.8,-8,1,2,4,6,0,0,-17)
b("abdomen","second",0,-5.2,.5,15,12,14)
b("abdomen","fur",0,-6,0,13,6,13)
b("abdomen","ice",0,-6.8,4,8,5,9,-10)
b("abdomen","second",0,-3,8,10,7,5)
pair("abdomen","bone",2.5,1.5,10,2,5,3,-25,0,8)
for x,y,z,l in ((0,-14,5,9),(3.7,-11.2,2,8),(6.4,-8,5,8),(7,-4,1,6)):
    for s in ((-1,1) if x else (1,)):
        b("abdomen","ice",s*x,y,z,3,l,4,-27,0,s*x*4)
        b("abdomen","accent",s*(x+x*.25),y-1.8,z+1.6,2,4,2,-25,0,s*x*4)
for z in (-3,1,5):
    pair("stars","glow",7.42,-1.8,z,1,2,2,45)
b("head","fur",0,-4.8,0,12,9,10)
b("head","second",0,-3.7,-4,11,6,4)
b("head","fur",0,-5.45,-1.7,10,3,7)
pair("head","fur",5.6,-4.1,0,3,8,5,-10,0,-14)
pair("ear","fur",7,-3.9,2.5,5,2,3,0,-14,-19)
pair("ear","ice",8,-3.2,1.35,3,1,1,0,-14,-19)
pair("eyes","glow",2.08,-1.85,-6.05,2,2,1)
pair("eyes","glow",4.15,-2.32,-6.03,1,1,1)
pair("eyes","glow",4.12,-.58,-6,1,1,1)
pair("eyes","glow",2.6,-3.4,-5.98,1,1,1)
b("head","fur",0,.43,-5.6,5,3,4)
b("head","dark",0,1,-7.4,4,2,1)
pair("head","bone",1,1.43,-7.6,1,1,1)
b("head","fur",0,2.5,-4.2,4,4,4,10)
b("head","fur",0,5,-3.85,2,3,2,9)
pair("head","second",4.4,1.35,-4.6,3,3,3,0,0,12)
pair("head","ice",4.1,3,-5.7,2,4,2,-13,0,14)
pair("head","ice",3.45,6,-5.96,1,2,1,14,0,28)
# Chifres de íbex em arco voltados para trás e para fora da sela.
pair("head","second",4.6,-7,-.4,4,4,4,0,0,16)
pair("head","ice",5.9,-11,-.6,3,6,3,9,0,22)
pair("head","ice",7.45,-14,1.45,3,5,4,-44,0,24)
pair("head","accent",8.55,-14.36,4.2,2,3,5,10,0,12)
pair("head","ice",9,-13.8,7,2,2,4,-33)
pair("head","ice",9.18,-12.45,8.75,1,3,2,16)
pair("head","second",6.25,-10,0,4,1,4,10,0,21)
b("upper","second",4,-1.48,0,8,3,3)
b("upper","fur",2,-1.96,0,4,4,4)
b("upper","ice",5.3,-1.9,0,1,4,4)
b("knee","fur",0,-2.5,0,5,5,5)
b("knee","ice",0,-4.9,.5,2,4,3,-19)
b("knee","ice",0,-6.26,1,1,2,1,-17)
b("shin","second",5,-1.48,0,10,3,3)
b("shin","ice",3.5,-1.96,0,5,4,4)
b("shin","accent",10,-1,0,4,2,2)
b("shin","fur",10.5,-1.49,0,3,3,3)
for z in (-.6,.6): b("toe","dark",1,-1,z,2,2,1)
b("helmet","steel",0,-6,-2,8,2,6)
pair("armor","steel",7,-4,.4,3,7,12)
b("guard","steel",0,-2.8,0,6,3,6)
saddle(-12.7,0,13,5)
write("cabranha")

# Coralume. Casco de tartaruga com escudos individuais e duas colônias de coral.
b("body","scale",0,-7,6.25,9,7,14)
b("body","bone",0,-2,5.45,8,3,12)
b("body","second",0,-7,6,14,4,13)
b("body","bone",0,-5.2,6,15,2,11)
b("body","second",0,-8.9,6.25,12,5,15)
b("body","tile",0,-10.15,6.15,7,4,14)
for z in (1.5,6.1,10.7):
    b("body","tile",0,-10.85,z,5,2,4)
    pair("body","tile",4.75,-9.74,z,4,4,4,0,0,21)
    pair("body","scale",6.8,-6.9,z,2,2,4,0,0,15)
    pair("stars","glow",7.72,-6.28,z,1,1,2)
pair("reef","accent",5.3,-13.26,10.8,2,6,2,-9,0,15)
pair("reef","accent",6.67,-12.7,10.65,3,1,2,0,0,-20)
pair("reef","accent",7.98,-15.2,10.76,1,3,1,0,0,12)
pair("reef","accent",5.88,-15.98,11.29,1,4,1,-10,0,-6)
pair("reef","accent",5.63,-14,12.72,1,1,3,16)
pair("reef","accent",5.69,-16,13.8,1,3,1,-8)
pair("stars","glow",6.1,-16.48,11.62,1,1,1)
pair("stars","glow",8.22,-15.67,10.76,1,1,1)
b("body","scale",0,-9.1,13.4,2,5,3,-28)
b("body","scale",0,-10.9,15,1,3,3,-33)
b("head","main",0,-3.5,-.18,9,7,7)
b("head","scale",0,-4.13,.25,7,3,6)
b("head","bone",0,1.3,-1.5,8,3,6)
b("head","main",0,-.1,-5.3,5,3,5)
b("head","dark",0,2.58,-5.71,4,1,5)
b("head","bone",0,2.98,-5.3,4,1,5)
b("head","second",0,1,-7.54,4,2,2)
pair("head","dark",3.48,-1.92,-3.4,2,3,2)
pair("eyes","glow",3.47,-1.16,-4.16,1,2,1)
pair("eyes","glow",4.48,-.87,-3.35,1,1,1)
pair("head","accent",3,-2.8,-3.36,3,1,1,0,0,-15)
pair("head","accent",4.93,-2.6,1.5,2,2,5,-13,-18)
pair("jewels","glow",4.4,.1,1.22,1,1,1)
pair("jewels","glow",4.32,.62,-.35,1,1,1)
b("tail","scale",0,-2.7,5,5,5,10,-4)
b("tail","bone",0,.71,4.6,4,2,9,-4)
pair("tail","scale",3.35,-.15,4.95,4,1,5,8,18)
pair("tail","accent",4.28,-.18,6.75,2,1,3,5,12)
pair("fluke","scale",3.16,-.95,1.6,7,2,4,2,-16)
pair("fluke","main",5.9,-.46,3.16,4,1,4,4,-21)
pair("fluke","accent",7.13,-.43,4.57,2,1,3,8,-24)
pair("fluke","bone",2.4,-.08,3.52,3,1,2)
# Nadadeiras espalmadas, articuladas individualmente.
for side,group in ((-1,"finR"),(1,"finL")):
    b(group,"scale",side*2.45,-1,1,6,2,5,0,-16*side)
    b(group,"main",side*5.48,-.99,3,4,2,5,0,-32*side)
    b(group,"accent",side*7.49,-.56,5.42,3,1,4,0,-32*side)
    b(group,"bone",side*3,-.24,2,5,1,5,0,-18*side)
    for x,z in ((2,0),(4,1),(5.5,2.4)):
        b(group,"glow",side*x,-1.15,z,1,1,1)
pair("armor","steel",6.86,-9.2,5,2,5,9,0,0,12)
b("helmet","steel",0,-4.93,-.9,7,2,5)
b("guard","steel",0,-3.37,5,6,4,4)
saddle(-11.24,5.56,10,4)
write("coralume")

# Ursabrasa. Uma crista de basalto separa o pelo dos veios de lava.
b("body","fur",0,4,2.5,15,14,24)
b("body","fur",0,3,-8,16,14,12)
b("body","tuft",0,12,-4,13,6,17)
b("body","fur",0,2,0,12,6,19)
pair("body","fur",7,5,7,3,9,12,10,0,7)
pair("body","lava",6.2,1.2,-8.25,6,11,11,12,0,-17)
pair("body","accent",6.88,.88,-9.1,3,9,10,15,0,-21)
pair("body","lava",7.88,1,-7.86,4,9,11,12,0,-17)
for y,z,w,h in ((-4,-11.5,3,9),(-3,-7,3,7),(-1,-3,2,6)):
    pair("body","lava",7.63,y,z,w,h,3,-27,0,22)
    pair("body","accent",8.76,y-1.26,z+1.32,w-1,3,2,-27,0,22)
    pair("stars","glow",9.14,y-1.94,z+1.66,1,2,1,-27,0,22)
for z,h in ((7,4),(10,6),(13,5)):
    b("body","lava",0,4-h,z,3,h+2,4,-30)
    b("body","accent",0,2.5-h,z+1.6,1,3,2,-35)
b("body","fur",0,6,15.1,4,4,4,20)
b("head","fur",0,-4.4,0,10,9,9)
b("head","fur",0,-2.6,-3.5,9,7,5)
pair("ear","fur",3.8,-6.1,1.96,3,4,3,0,0,19)
pair("ear","dark",4.13,-5.9,.98,2,2,2)
pair("head","lava",4.64,-1.6,-2,3,5,5,14,0,15)
b("head","lava",0,-4.6,-3.9,8,3,5)
pair("head","dark",3.13,-2.42,-5.8,3,3,1)
pair("head","lava",2.77,-4.15,-6.14,4,2,1,0,0,-17)
pair("eyes","glow",3.52,-1.69,-6.33,2,1,1)
b("head","fur",0,-.4,-6,6,5,5)
b("head","dark",0,.16,-8,6,3,2)
pair("head","accent",1.46,.93,-8.7,1,1,1)
b("head","tuft",0,3.4,-6.76,5,2,4)
pair("head","lava",4.21,2.1,-6,3,3,5,0,17)
pair("head","accent",5.46,.28,-8.03,3,5,3,9,0,27)
pair("head","bone",6.65,-3,-8.35,2,5,2,-3,0,11)
pair("head","bone",6.74,-5,-7.82,1,3,1,-18,0,-7)
pair("jewels","glow",5.73,.68,-9.37,1,3,1,9,0,27)
for leg,z in (("front",.8),("hind",1.7)):
    b(leg,"fur",0,-1,z,6,8,7)
    b(leg,"tuft",0,5,z,6,5,7)
    b(leg,"lava",0,5.4,z-.25,7,3,7)
    b(leg,"accent",0,7.64,z-3.23,6,1,2)
    for x in (-2,0,2): b(leg,"bone",x,8,z-3.9,1,2,3)
b("front","lava",0,.1,.52,7,5,8,9)
b("front","accent",0,3,.6,7,1,8,9)
pair("armor","steel",8.07,4,5.7,3,9,15)
b("helmet","steel",0,-5.4,-2.95,8,2,6)
b("guard","steel",0,2.2,.9,8,3,9)
saddle(1.77,-1.93,16,7)
write("ursabrasa")

# Altaneiro. Espirais douradas, cascos fendidos e a crina de uma tempestade.
b("body","fur",0,-8,-6,10,11,22)
b("body","fur",0,-7,-13,11,10,8,8)
b("body","fur",0,-7.87,1.35,11,10,8,-6)
b("body","tuft",0,-1.2,-5,9,5,17)
pair("body","mane",4.9,-6.76,-13.4,2,8,7,-18,0,7)
pair("body","mane",5.04,-5.7,1.7,2,6,6,18)
for x,y,z,l in ((5.9,-5,-14,4),(5.95,-3.8,-11,5),(5.79,-2.82,-8.14,3),
                (5.62,-4.3,-1.25,3),(6,-5.54,1.48,4)):
    pair("stars","glow",x,y,z,1,1,l,-22 if z< -3 else 23)
b("body","rim",0,-5,-17.1,7,5,2,13)

b("head","fur",0,-6,1.67,5,13,7)
b("head","fur",0,-11,-.6,7,7,9)
b("head","fur",0,-10,-5.47,5,5,5)
b("head","bone",0,-9.2,-6.58,5,4,4)
b("head","tuft",0,-8.86,-8.49,5,3,1)
pair("head","dark",1.45,-8.37,-8.76,1,1,1)
equine_eyes()
pair("head","bone",2.44,-10.44,-4.28,2,1,2,0,0,-12)
pair("ear","fur",2.72,-14.38,2.96,2,5,2,-14,0,21)
pair("ear","second",3.2,-14.1,2.4,1,3,1,-14,0,21)
b("head","mane",0,-5.55,-5.5,4,4,3,15)
b("head","bone",0,-3.4,-4.9,2,5,2,20)
b("head","mane",0,-11.6,-3.95,3,5,3,-10)

# Dois arcos de prata retornam até o dorso. O potro nasce sem eles.
for x,y,z,w,h,d,t in [(3.75,-12.4,.81,3,4,4,-14),(5.31,-14.6,3.18,3,4,5,-26),
                       (6.23,-15.47,7.26,3,3,5,8),(6.36,-15.43,11.53,2,3,5,1),
                       (5.91,-15.2,15.12,2,2,4,-5),(5.55,-16.2,17.36,2,3,2,11)]:
    pair("matureHead","silver123",x,y,z,w,h,d,t)
pair("jewels","glow",5.56,-16.52,17.52,1,1,2)

b("head","mane",0,-14.13,2.55,3,8,6,-11)
for i in range(5):
    b("mane","mane",0,-12+i*3,6.14,4,5,5,-28)
    b("mane","second",0,-13.7+i*3,8.35,2,4,3,-40)
    b("maneLight","glow",0,-14.57+i*3,9.33,1,3,2,-42)
b("tail","mane",0,.43,2.38,4,12,4,-4)
b("tail","second",0,8,2.2,3,7,4,11)
b("tail","mane",0,13,3.2,2,4,2,17)
pair("tail","mane",1.62,3,3.72,2,9,3,16,0,5)
b("tail","bone",0,2,2.43,5,2,5)
for leg,z in (("front",0),("hind",1)):
    b(leg,"fur",0,-2,z,4,7,4)
    b(leg,"dark",0,3,z,3,5,3)
    b(leg,"mane",0,4.2,z+.7,4,4,5,12)
    b(leg,"brass",0,6.53,z,4,1,4)
    pair(leg,"tuft",1.12,7,z-.5,2,3,5)
    pair(leg,"accent",1.17,8.28,z-2.57,2,1,1)
pair("armor","steel",5.63,-7,-12,2,7,8,13)
pair("armor","steel",5.82,-8,1,2,6,7,-14)
b("helmet","steel",0,-11.68,-1.55,8,2,8)
b("guard","steel",0,1.64,.43,5,3,5)
saddle(-8.15,-5.52,12,7)
pair("bridle","hide",3.37,-9.8,-2.5,1,6,1,-25)
pair("bridle","brass",3.41,-6.55,-4.46,1,2,2)
b("bridle","hide",0,-10.54,-6.28,6,2,2)
write("altaneiro")

# Musgante. Um panda de seis patas fareja com o focinho articulado sob um bosque de bambus.
b("body","fur",0,-10,1,25,23,35)
b("body","tuft",0,-10,-13.88,26,24,13)
b("body","tuft",0,-7.8,14,26,20,12)
b("body","moss",0,-12,0,28,10,40)
b("body","moss",0,-14.74,0,23,8,35)
b("body","leaf",0,-15.85,1.5,18,4,28)
b("body","fur",0,1,20,7,7,6,21)
for z,h in ((-16,9),(-9,6),(-3,10),(4,8),(10,5),(16,11)):
    pair("body","moss",12.24,-12.7,z,5,h,6,0,0,8)
    pair("body","wood",13.24,-6.4,z,2,h,3,-15,0,11)
    pair("body","wood",12.97,h-8,z-1,2,4,2,19,0,-10)
    pair("body","leaf",14.66,-8.12,z-.43,2,3,4,0,0,22)
    pair("stars","glow",15.45,-7.75,z-.3,1,2,2,0,0,22)
# As hastes têm alturas diferentes e deixam o centro do dorso livre.
for x,y,z in ((-8,-25,11),(-5,-22,14),(-9,-20,6),(7,-26,13),(9,-22,8),(3,-20,15)):
    side=1 if x>0 else -1
    b("plume","leaf",x,y,z,2,-y-12,2)
    b("plume","wood",x,y+2,z,3,1,3)
    b("plume","moss",x+side*2,y+.58,z,5,1,3,0,-10*side,-29*side)
    b("plume","leaf",x-side*1.39,y+2.94,z,4,1,2,0,25*side,24*side)
    b("plumeLight","glow",x,y-.6,z,2,1,2)
for x,y,z in ((-9,-15,-12),(7,-16,-13),(11,-13,1),(-4,-16,7),(4,-16,11)):
    b("body","leaf",x,y-1,z,1,4,1)
    b("body","flower",x,y-2,z,5,1,3)
    b("body","flower",x,y-1.91,z,3,1,5)
    b("stars","glow",x,y-2.65,z,2,1,2)
b("head","fur",0,-10,-5,20,19,14)
b("head","fur",0,-6,-9,21,13,8)
pair("ear","tuft",8.7,-15.25,-5,7,8,5,0,0,26)
pair("ear","dark",9.04,-14.3,-7.12,4,5,2,0,0,26)
pair("head","tuft",7.21,-6.1,-12.62,6,8,3,0,0,-20)
pair("eyes","glow",8.21,-4.17,-13.83,3,2,1)
pair("head","bone",6,-7.43,-13.65,5,1,2,0,0,-16)
b("head","moss",0,-11.74,-5.4,14,4,9)
b("head","leaf",0,-14.54,-7,2,5,2)
pair("head","moss",2.18,-15.68,-7,5,2,3,0,0,-23)
b("jewels","glow",0,-12.15,-10.18,3,2,2,0,0,45)
b("beak","bone",0,-6.35,-3.38,13,11,10)
b("beak","wood",0,-5.36,-7.42,12,7,4)
b("beak","dark",0,-6.12,-8.34,10,5,4)
pair("beak","accent",2.72,-4.74,-10.14,2,2,1)
b("beak","tuft",0,1.5,-6.95,10,1,4)
pair("beak","bone",6.33,.21,-5.8,2,5,2,19,0,12)
b("nose","wood",0,-1.58,-4.32,9,3,9,-4)
b("nose","moss",0,-2.34,-2.74,5,2,6)
b("leg","tuft",0,-2,0,8,10,9)
b("leg","dark",0,5,-.3,9,4,10)
for x in (-3,0,3): b("leg","bone",x,6.35,-5.36,2,2,2)
b("leg","wood",0,3,0,9,2,9)
pair("armor","steel",14,-2,0,3,9,28)
b("helmet","steel",0,-10.6,-10.6,17,3,6)
b("guard","steel",0,1.5,0,10,3,10)
saddle(-16,-2.88,23,7)
write("musgante")

# A segunda leva usa áreas amplas de cor. A textura concentra o detalhe nas bordas.
paints.update({
    "abissal":[
        "050a1a 0a1327 101e38 182d4d 214467 2d5e7c 48889d",
        "071227 0b233a 103757 124f73 14688c 278dad 4cafa8",
        "183355 24577d 237da4 309dbd 55c8df 85ebee b7ffff",
        "043a8c 075bd5 068ffa 04caff 30faff adfffe ffffff"],
    "colosso":[
        "171725 242633 333943 465154 5d6d69 7d8c7c 9ba790",
        "0a151c 0c232b 143638 20524e 357064 578e73 89b595",
        "0e0c1f 18152b 2a2343 473462 7858a3 ae8fdb e3dfff",
        "9a301c bf4916 e88021 ffb523 ffda50 fff091 fffedf"],
    "inferocino":[
        "0e0b17 191320 271923 39202a 522632 7a3430 a24a3b",
        "130c1a 20121e 311926 55202b 8a2825 c43a1e e95418",
        "62111a 9e1717 d13212 f5560e ff8420 ffbb39 ffdd69",
        "a81e0d e93b08 ff6105 ff9116 ffc53e ffe770 fffacf"],
    "glaciarca":[
        "314663 546e8b 7f9bb2 abc4d1 d0e2eb eaf3fa ffffff",
        "0c1836 12294a 244673 3c6f98 5a98b1 8ac6d4 bde7ed",
        "133976 155897 227fbe 36adde 65d2f4 9be8fc dffbff",
        "0366c4 009bdb 26cefc 73f3ff bcffff f4ffff ffffff"],
    "micelion":[
        "171126 2a1830 412238 603442 814351 a45e5d c58264",
        "2b091e 4b0d23 85142c b82037 e13c41 f56856 ff9c6e",
        "30203a 48304c 734565 9f6678 d39793 f1c7ad fdeac9",
        "4d108b 781dd9 aa31ff cc57ff ef96ff f4c9ff ffffff"],
    "eremita":[
        "452532 6b3930 925036 b86c3d d68c4a edaf64 ffdb88",
        "071e2e 113647 155056 1b6c6b 318987 62b9a4 9ce5c3",
        "794132 9e5f3c bc7f50 dca361 eec284 ffdfa0 fff2c9",
        "005970 008a97 00c7bc 1ef7d8 6fffe0 bdffef ffffff"]
})

def pigment(f,face,x,y,w,h,seed):
    edge=min(x,w-x-1,y,h-y-1)
    top=face=='top'
    side=face not in ('top','bottom')
    val=3+int(top)-int(face=='bottom')+(seed<92)-(seed>862)
    if side and h>=4: val+=(y==0)-(y>h*.78)
    ramp={'coat':'main','felt':'second','shell':'second','jade':'second',
          'onyx':'accent','cliff':'main','frost':'accent','sand':'accent',
          'fire':'accent','silk':'second','cap':'second','gills':'bone',
          'wool':'main','pelt':'main','line':'accent','root':'main',
          'rune':'second','ash':'dark','teeth':'bone','snow':'main',
          'fin':'second','light':'glow','star':'glow'}.get(f,f)
    if f=='coat':
        if side and y>h*.65 and h>5: val-=1
    elif f in ('snow','pelt','wool'):
        val+=1
        if side and (x+y//3)%6==1 and y>=h//2: val-=1
        if f=='wool' and side and y>h*.62: val+=1
    elif f=='cliff':
        if side and (y+(x//6)%2)%6==5: val-=1
        if seed<42: val+=1
    elif f in ('shell','jade','onyx'):
        if edge==0 and min(w,h)>2:
            val=4 if x==0 or y==0 else 1
        elif f=='shell' and edge==1 and min(w,h)>4: val=2
        elif f=='onyx': val=1+((x+y//3)%5==0)+(x==0)+top
        elif f=='shell': val+=int(edge>2)
    elif f=='frost':
        val+=1+(x==0)-(x==w-1)+((x+y//2)%7==1)
        if side and h>3: val+=(y<h*.28)-(y>h*.7)
    elif f=='fire':
        val=2+int(3*(1-y/max(h,1)))+top+(x==w//2)-(x==0)
    elif f=='cap':
        # Pintas em grupos, sem relevo extra na copa dos cogumelos.
        val+=top
        if (top or side) and min(w,h)>=2:
            a=(x+3*(y//5)+w)%8
            b=(y+2*(x//7)+h)%6
            if (a in (1,2) and b in (1,2)) or (a==5 and b==3):
                ramp,val='bone',5
    elif f=='gills':
        val=3+((x if face in ('front','back') else y)%2)
    elif f=='root':
        if (x+y//3)%6==0: ramp,val='accent',3
        elif (x+y//3)%6==1: val=1
    elif f=='sand':
        if side: val+=((y+x//5)%7==2)-(y==h-1)
    elif f in ('rune','silk'):
        # Losangos em degraus no tecido e na pedra entalhada.
        if side:
            m=abs(4-(x+1)%9)+abs(y-h//2)
            if y in (0,h-1): ramp,val='brass',4
            elif m==3: ramp,val='accent',5
            elif m<2: ramp,val='glow',3
    elif f=='fin':
        if y==h-1 or x%4==0: val+=1
    elif f=='teeth': val=5-(y==h-1)+top
    elif f in ('light','star'):
        val=3+(y==0)+(x==w//2) if f=='light' else 2+(y==0)
    return ramp+str(max(0,min(6,val)))

from math import atan2, degrees, hypot
def beam(group,finish,start,end,width,depth,extra=.28):
    """Une as pontas de um segmento no espaço do osso pai, sem degraus entre elas."""
    a,c=sorted((start,end),key=lambda p:p[1])
    x,y,z=[j-i for i,j in zip(a,c)]
    length=max(1,round(hypot(x,y,z)+extra))
    b(group,finish,(a[0]+c[0])/2,(a[1]+c[1]-length)/2,(a[2]+c[2])/2,
      width,length,depth,degrees(atan2(z,hypot(x,y))),0,degrees(atan2(-x,y)))

def arch(group,points,sections):
    for i,(finish,w,d) in enumerate(sections):
        for sign in (-1,1):
            a,c=points[i:i+2]
            beam(group,finish,(sign*a[0],*a[1:]),(sign*c[0],*c[1:]),w,d)

# Abissal. Quatro pares de remos em onda e um órgão de luz sobre a mandíbula.
b("body","coat",0,-7.8,5.6,10,8,15)
b("body","felt",0,-2,5,8,3,14)
b("body","coat",0,-9,4,8,3,12)
pair("body","felt",4.4,-6.7,4.8,2,4,12)
pair("stars","star",5.15,-4.6,4.8,1,1,11)
for z in (0,2.25,4.5):
    pair("body","line",5.08,-6.6,z,1,3,1,-29)
# A crista fica atrás da sela. Um recorte em V separa as pontas da cauda.
b("body","coat",0,-10.2,13,2,7,5,-27)
b("body","felt",0,-13.55,15.48,2,6,3,-35)
b("stars","star",0,-15.3,17.91,1,4,2,-38)
b("tail","coat",0,-3.55,3.9,6,6,9)
b("tail","felt",0,-2.8,8.7,4,4,6)
pair("tail","line",2.81,-1.13,3.84,1,1,8)
pair("fluke","coat",3.67,-1.57,2.53,9,2,4,0,-26)
pair("fluke","fin",7.64,-1.35,5.25,5,2,3,0,-41)
pair("fluke","line",9.84,-1.14,7.35,3,1,2,0,-45)
# As oito patas dobram no cotovelo e se estreitam como lâminas.
for side,g in ((1,"finL"),(-1,"finR")):
    b(g,"coat",side*2.7,-1.48,0,6,3,2,0,8*side,side*-12)
    b(g,"felt",side*5.68,-2.4,.14,3,3,3,0,-20*side)
    b(g,"fin",side*8.68,-.98,2.34,8,2,3,0,-33*side,side*12)
    b(g,"coat",side*12.37,.31,5.68,5,1,2,0,-54*side,side*8)
    b(g,"line",side*14.04,.68,8.19,3,1,1,0,-65*side)
    b(g,"light",side*5.77,-2.86,.11,2,1,2,0,-20*side)
b("head","coat",0,-4.52,-1.2,11,8,8)
b("head","felt",0,-5.3,-1.35,8,3,7)
b("head","ash",0,-3.24,-4.65,10,4,3)
b("head","coat",0,-.78,-6.83,8,2,5,6)
b("head","dark",0,.82,-6.18,8,3,5)
b("head","felt",0,3.54,-6.16,8,2,6,7)
pair("head","line",4.33,1,-5.96,1,4,5,14)
pair("eyes","light",2.36,-2.86,-6.21,2,2,1)
for x,y,z in ((4.12,-2.53,-6),(4.34,-.94,-5.97),(5.33,-1.78,-4.26)):
    pair("eyes","star",x,y,z,1,1,1)
pair("head","teeth",2.78,.94,-8.82,1,2,1,-12)
pair("head","teeth",1.48,2.56,-8.66,1,2,1,13)
arch("head",[(4,0,-6),(5.26,1.1,-8.48),(4.63,3.46,-10.8),(3.48,4.33,-11.1)],
     [("felt",2,2),("line",2,2),("teeth",1,1)])
# Barbilhões voltados para trás da cabeça, separados das nadadeiras.
arch("head",[(4,3,-5),(5.5,6.8,-3.6),(5.6,8.4,-.2),(5,7.98,3.68)],
     [("felt",1,1),("line",1,1),("star",1,1)])
beam("lure","coat",(0,-4,-1),(0,-9.1,-2.6),1,1)
beam("lure","felt",(0,-9.1,-2.6),(0,-10.45,-6.53),1,1)
beam("lure","line",(0,-10.45,-6.53),(0,-9.15,-8.47),1,1)
b("lureLight","light",0,-9.66,-8.6,2,2,2)
b("helmet","steel",0,-5.66,-.22,8,2,4)
pair("armor","steel",4.22,-8.28,6,3,3,9,0,0,16)
b("guard","steel",0,-3.82,5,7,4,3)
saddle(-9.76,5.52,11,4)
write("abissal")

# Colosso. Casco abaulado de basalto, borda de cobre e escudos de jade.
b("body","coat",0,-5.3,5,21,17,30)
b("body","cliff",0,4,5.2,18,10,29)
b("body","dark",0,-5,5,29,6,34)
b("body","brass",0,-5.74,5,30,3,35)
b("body","jade",0,-8.2,5,27,4,32)
b("body","shell",0,-10.5,5,23,5,29)
b("body","shell",0,-13.31,3.82,18,6,24)
for z in (-5.68,4.6,14.88):
    pair("body","shell",11.12,-11.05,z,8,5,10,0,0,31)
    pair("body","cliff",14.47,-4.2,z,3,5,9,0,0,9)
    pair("body","brass",15.65,-3.12,z,1,3,3,45)
    pair("stars","light",16,-2.21,z,1,1,1)
b("body","jade",0,-10.81,18.33,15,6,8,21)
b("body","cliff",0,-4,22.49,20,5,3)
b("body","shell",0,-13.77,8.6,14,3,10)
# Os veios de ametista ficam em uma só área, atrás do assento.
for x,y,z,w,h,t in ((0,-23,14,5,12,0),(5,-19,13,4,9,19),(8.4,-16.6,15.6,3,9,33)):
    for side in ((1,-1) if x else (1,)):
        b("body","line",x*side,y,z,w,h,w,-19,0,side*t)
        b("body","horn",side*(x+t*.065),y-1,z+1,w-1,3,w-1,-19,0,side*t)
        b("body","line",side*(x+t*.09),y-2,z+1.42,w-2,2,w-2,-19,0,side*t)
b("neck","coat",0,-1.6,-8,13,13,19)
b("neck","cliff",0,-2.44,-12,14,14,5)
b("head","cliff",0,-18.38,-5,17,16,15)
b("head","jade",0,-19.7,-5.98,18,6,16)
b("head","shell",0,-20.72,-10.65,11,6,9)

b("head","dark",0,-13.8,-12.2,16,6,4)
pair("head","jade",4.78,-15.6,-14.06,8,3,3,0,0,-14)
pair("eyes","light",4.99,-11.92,-14.24,4,2,1,0,0,-9)
pair("head","cliff",7.34,-9.25,-9.32,4,8,10,0,0,9)
b("head","cliff",0,-11,-13.73,5,7,6)
b("head","bone",0,-8.27,-15.1,10,5,6)
b("head","dark",0,-4.42,-14.31,11,3,6)
b("head","bone",0,-4.73,-17.34,4,3,3,-14)
pair("head","dark",2.65,-7.46,-17.91,2,1,1)
b("head","cliff",0,-2.9,-11.89,14,5,10)
b("head","bone",0,-2.66,-15.5,10,3,4)
# A base dos chifres corresponde ao ponto usado na investida em primeira pessoa.
b("horn","cliff",0,-3,-.5,7,7,7)
b("horn","brass",0,-3.27,-3.4,6,7,3,-5)
b("horn","onyx",0,-2.62,-7.52,5,6,8,-9)
b("horn","onyx",0,-5.33,-12.84,4,6,5,29)
b("horn","onyx",0,-10.29,-14.87,3,7,3,16)
b("horn","line",0,-12.27,-15.49,2,3,2,9)
for leg,w in (("front",12),("hind",11)):
    b(leg,"coat",0,7,0,w-2,26,10)
    b(leg,"cliff",0,12,.1,w,10,12)
    b(leg,"jade",0,19,0,w+1,5,13)
    b(leg,"brass",0,23.3,.3,w,2,12)
    b(leg,"cliff",0,25,-.44,w,9,12)
    b(leg,"coat",0,32,-1,w+1,5,14)
    for x in (-3.65,0,3.65):
        b(leg,"bone",x,33.53,-7.91,3,3,4,-10)
b("front","shell",0,9,-3.58,11,10,8,12)
b("front","brass",0,13.42,-7.59,4,4,1,9,0,45)
b("front","jade",0,14.34,-7.97,2,2,1,9,0,45)
b("guard","steel",0,24,0,13,6,13)
b("helmet","steel",0,-21.25,-6.33,19,3,12)
pair("armor","steel",14.65,-9,4.67,4,9,11,0,0,17)
saddle(-13.93,-3.9,18,5)
write("colosso")

# Inferocino. A linha rubra do focinho à cauda contrasta com a caixa torácica carbonizada.
b("body","coat",0,-7.92,-5.75,10,10,22)
b("body","ash",0,-6.8,-13,11,11,9,8)
b("body","coat",0,-7.88,1.6,11,11,8,-6)
b("body","felt",0,-1,-6.25,9,5,16)
pair("body","felt",4.92,-5.86,-6.53,2,7,14)
pair("stars","star",5.62,-2.86,-6,1,2,12)
# Três costelas contínuas em cada lado. O intervalo deixa a brasa aparecer.
for j in range(3):
    z=-11.65+4.38*j
    pair("body","ash",5.72,-6.8,z,2,7,3,13,0,-6)
    pair("body","ash",5.38,-.49,z+.93,2,4,2,-23,0,16)
    pair("body","felt",6.2,-6.93,z-.6,2,2,3,14)
pair("body","coat",5.3,-6.73,-13.69,3,8,7,7)
pair("body","ash",5.93,-6.1,-14.12,3,5,6,-16)
pair("stars","star",6.97,-2.43,-14.12,1,1,5,-16)
b("head","coat",0,-6.45,1.77,6,13,8)
b("head","felt",0,-10.17,.58,7,6,8)
b("head","coat",0,-11.41,-1.6,8,7,8)
b("head","ash",0,-9.84,-5.27,7,6,5)
b("head","coat",0,-9.36,-7.68,6,5,5)
b("head","felt",0,-8.6,-9.92,7,4,2)
pair("head","dark",1.61,-7.65,-10.79,1,2,1)
b("head","dark",0,-4.78,-6.51,6,2,6)
equine_eyes(4,-4.13)
pair("head","ash",3.19,-11.26,-4.81,2,2,5,-8,0,-10)
pair("ear","coat",3.68,-13.84,2.33,2,5,3,-14,0,29)
pair("ear","line",4.24,-13.24,1.23,1,3,1,-14,0,29)
# Presas da mandíbula do hoglin sobem por fora dos olhos.
arch("matureHead",[(2.77,-4.7,-6),(5.25,-4.85,-7.59),(6.57,-7.85,-9.11),(6.4,-11.22,-8.67),(5.77,-12.4,-7.71)],
     [("ash",3,3),("bone",2,3),("teeth",2,2),("teeth",1,1)])
# A crina se afina em três línguas de fogo voltadas para trás.
b("head","felt",0,-12.16,3.73,5,16,5,-9)
b("head","fire",0,-13.69,5.46,4,16,5,3)
b("mane","fire",0,-15.42,1.26,3,6,3,-23)
b("maneLight","star",0,-17.32,2.73,1,4,2,-35)
for i in range(3):
    y=-13+i*5.04
    b("mane","fire",0,y,8.3+i*.36,3,5,4,-34-i*5)
    b("maneLight","star",0,y-1.3,10.54+i*.36,2,4,2,-39)
    b("maneLight","light",0,y-1.94,12.24+i*.36,1,3,2,-53)
    pair("maneLight","star",2.28,y+1.45,4.89,1,4,2,-42)
b("tail","coat",0,0,2.32,4,6,5,9)
b("tail","fire",0,3.7,3.59,5,9,5,14)
b("tail","fire",0,9.25,6.64,3,8,4,34)
b("embers","star",0,14.58,9.9,2,6,2,41)
b("embers","light",0,18.39,12.11,1,3,1,53)
pair("embers","star",2.24,5.99,4.88,1,7,2,25)
for leg,z in (("front",0),("hind",1)):
    b(leg,"coat",0,-3,z,4,7,5)
    b(leg,"ash",0,2.12,z,3,5,3)
    b(leg,"line",0,6.23,z-.27,4,1,4)
    b(leg,"dark",0,7.23,z-.52,4,3,5,-5)
    b(leg,"fire",0,8,z-2.67,1,2,1)
    b(leg,"fire",0,4.24,z+1.59,2,4,2,-31)
pair("armor","steel",6.44,-7,-13.58,3,6,9,8)
pair("armor","steel",5.5,-7.64,1.95,2,6,7,-8)
b("helmet","steel",0,-12.12,-2.77,9,3,7)
b("guard","steel",0,1.83,.4,6,3,6)
saddle(-8.15,-5.83,13,4)
b("bridle","hide",0,-10.25,-7.43,7,2,2)
pair("bridle","brass",3.64,-9.85,-7.44,1,2,2)
write("inferocino")

# Glaciarca. A lã forma uma gola clara sob o arco dos chifres.
b("body","snow",0,3.2,3,16,14,24)
b("body","pelt",0,1.23,-7,17,16,14)
b("body","felt",0,11.36,-2,14,7,20)
b("body","snow",0,2.21,4,13,5,16)
b("body","wool",0,6,15.46,5,4,4,24)
pair("body","wool",7.21,5,7.6,4,10,12,8,0,5)
pair("body","pelt",7.15,4.31,-9,5,12,9,-16,0,-17)
pair("body","felt",8.32,1.85,-7.34,5,9,9,14,0,-16)
# Duas pontas por ombro. Uma fileira mais baixa acompanha a coluna.
for x,y,z,h,w,tilt in ((9.12,-4.82,-2,12,4,22),(10.32,-.83,1.3,9,3,30)):
    pair("body","frost",x,y,z,w,h,w,-28,0,tilt)
    pair("body","frost",x+1.81,y-1.57,z+2.26,w-2,5,w-2,-28,0,tilt)
    pair("stars","light",x+2.43,y-2.24,z+3,1,3,1,-28,0,tilt)
pair("body","wool",9.33,6,-6.6,3,7,7,23,0,-16)
for z,y in ((6.5,-.6),(10,-3.03),(13,-1.21)):
    b("body","frost",0,y,z,3,7,4,-29)
    b("body","frost",0,y-1.38,z+1.36,2,4,2,-26)
b("head","wool",0,-5.2,.42,12,11,10)
b("head","pelt",0,-3.44,-3.8,10,9,6)
pair("head","wool",5.18,-3.5,-1.78,4,9,6,10,0,12)
pair("ear","wool",3.78,-7.18,1.18,3,4,3,0,0,22)
pair("ear","felt",4,-6.83,.14,2,2,2)
pair("head","felt",3.25,-2.62,-6.17,4,4,2,0,0,-12)
pair("eyes","light",3.79,-2.06,-6.95,2,1,1,0,0,-12)
pair("head","snow",3.16,-4.82,-6.22,5,2,3,0,0,-18)
b("head","wool",0,-.73,-6.89,6,5,6)
b("head","dark",0,-.81,-9.44,5,2,2)
b("head","felt",0,3.1,-8.01,5,1,4)
b("head","wool",0,3.8,-6.35,6,4,5,5)
b("head","frost",0,6.07,-5.87,4,3,4,11)
b("head","wool",0,8.16,-5.32,3,3,3,15)
b("head","snow",0,10.22,-4.62,1,2,2,19)
pair("head","wool",4.9,3.75,-2.7,3,4,4,15,0,13)
b("head","felt",0,-5.34,-5,4,4,2,0,0,45)
b("jewels","light",0,-4.45,-5.97,2,2,1,0,0,45)
# A espiral deixa uma abertura entre a ponta e a base para leitura de perfil.
arch("head",[(4.7,-3.38,-1.14),(6.74,-7.92,-1.54),(8.45,-10.79,1.62),
             (9.6,-10.12,5.84),(10.59,-6.24,8.08),(11.31,-1.93,7.39),
             (11.97,1.31,4.4),(12.3,.51,.67),(12.41,-2.9,-.61),
             (12.61,-4.75,1.4),(12.59,-4.76,3.24)],
     [("felt",5,5),("line",4,4),("frost",4,4),("line",3,4),("line",3,3),
      ("felt",3,3),("line",2,2),("frost",2,2),("frost",1,1),("light",1,1)])
for leg,z in (("front",.46),("hind",1.78)):
    b(leg,"pelt",0,-1.12,z,6,8,7)
    b(leg,"felt",0,4.63,z,7,2,8)
    b(leg,"frost",0,6.1,z-.18,8,1,8)
    b(leg,"wool",0,6.98,z-.6,6,3,9)
    for x in (-2.3,0,2.3): b(leg,"felt",x,8.46,z-5.44,1,1,2,-11)
pair("armor","steel",8.6,4,6.74,3,9,13)
b("helmet","steel",0,-5.84,-.71,10,2,6)
b("guard","steel",0,2.26,1.02,8,4,9)
saddle(1.27,-1.94,16,6)
# The epic now has its own UV layout. Never overwrite it with the legacy polar bear.
parts.clear()
transforms.clear()

# Micélion. O micélio se ramifica nas patas e reaparece nas lamelas da copa.
b("body","coat",0,-12,0,12,8,13)
b("body","felt",0,-12.83,-.4,11,6,11)
pair("body","root",5.64,-11.24,0,2,6,11)
b("abdomen","coat",0,-5.64,1,16,12,16)
b("abdomen","felt",0,-6.67,1,14,7,15)
b("abdomen","root",0,-3.46,8,12,8,6)
pair("abdomen","bone",7.44,-2.97,1.66,2,5,8,9,0,9)
pair("abdomen","root",8.22,-3.8,3.37,1,6,2,28)
pair("stars","star",8.33,-2.27,-1.35,1,2,2,0,0,-9)
pair("stars","light",8.19,1.2,4.5,1,1,1)
# A copa cheia cresce para trás e deixa o centro do dorso para o piloto.
b("plume","bone",0,-13.36,3.83,5,8,5, -12)
b("plume","gills",0,-10,3.32,7,2,7)
b("plumeLight","star",0,-11.71,4.26,11,1,10)
b("plume","gills",0,-13.35,4.41,16,2,12)
b("plume","cap",0,-15.67,4.55,18,3,14)
b("plume","cap",0,-17.62,4.55,14,3,12)
b("plume","cap",0,-19.43,4.55,10,2,8)
for x,y,z,s in ((-7,-9.86,.4,-1),(7.33,-7.98,6.86,1)):
    b("sprouts","bone",x,y,z,2,7,2,0,0,19*s)
    b("stars","star",x+s,y-.42,z,5,1,5,0,0,15*s)
    b("sprouts","cap",x+s,y-1.95,z,7,2,6,0,0,15*s)
    b("sprouts","cap",x+1.42*s,y-3.34,z,4,2,4,0,0,15*s)
b("head","felt",0,-5.17,-.44,13,10,10)
b("head","coat",0,-4.28,-3.83,12,8,5)
b("head","bone",0,-5.59,-4,4,5,4)
b("head","bone",0,-3.86,-5.56,2,4,2)
pair("head","ash",3.72,-3.14,-5.89,5,4,2)
pair("eyes","light",2.73,-1.78,-6.81,2,2,1)
pair("eyes","star",4.52,-2.73,-6.78,1,1,1)
pair("eyes","star",5.11,-1.19,-6.78,1,1,1)
pair("eyes","star",6.12,-1.67,-4.81,1,1,1)
pair("ear","cap",6.87,-2.91,.51,6,3,3,0,-11,-14)
pair("ear","line",7.88,-2.42,-.54,3,2,2,0,-11,-14)
arch("head",[(4.53,-3.58,-2.1),(8.45,-5.66,-1.9),(9.63,-9.21,-1.44),(9.08,-10.66,-1.06)],
     [("bone",3,3),("teeth",2,2),("teeth",1,1)])
b("head","line",0,.77,-6.46,8,4,4)
pair("head","ash",2.23,1.78,-8.41,2,1,1)
b("head","dark",0,4.07,-6.84,7,1,3)
pair("head","root",4.36,1.14,-5.23,3,4,3,0,0,-8)
pair("head","teeth",4.48,3.49,-6.94,2,3,2,-21,0,13)
pair("head","teeth",3.74,5.86,-7.39,1,2,1,4,0,27)
b("upper","root",4,-1.5,0,8,3,3)
b("upper","coat",2,-2,0,4,4,4)
b("upper","line",5.17,-1.96,0,1,4,4)
b("knee","coat",0,-2.42,0,4,5,4)
b("knee","cap",0,-3.32,0,5,2,5)
b("knee","star",0,-2.56,-2.58,2,1,1)
b("shin","root",5,-1.45,0,10,3,3)
b("shin","coat",2.36,-2.02,0,4,4,4)
b("shin","line",4.73,-1.89,0,1,4,4)
b("shin","coat",10,-1,0,4,2,2)
b("toe","ash",1,-1,0,2,2,2)
b("helmet","steel",0,-6.05,-.7,10,3,6)
pair("armor","steel",7.72,-4.7,1.28,3,4,12)
b("guard","steel",0,-3.64,0,6,3,6)
saddle(-12.86,0,13,5)
write("micelion")

# Eremita. Dois dorsos de arenito enquadram a sela e duas faixas tecidas descem nas laterais.
b("body","pelt",0,-10.85,.56,21,12,35)
b("body","coat",0,-6.11,.5,19,9,32)
b("body","pelt",0,-9.63,-13.22,22,13,11)
b("body","pelt",0,-8.81,13.68,22,12,11)
b("body","sand",0,-13.06,-.18,20,6,33)
b("body","felt",0,-15.36,-2.88,19,4,14)
pair("body","felt",9.34,-14.22,-2.88,3,8,11,0,0,-8)

for z,y in ((-12.83,-18.88),(10.08,-21.44)):
    b("humps","sand",0,-14.12,z,18,6,11)
    b("humps","sand",0,y+2,z,14,8,9)
    b("humps","line",0,y,z,9,3,6)
    pair("humps","pelt",8.83,-9.1,z,4,7,10,0,0,-14)

# Uma pequena agave enraizada no segundo cume.
for side in (-1,1):
    b("plume","leaf",side*2.05,-25.67,10.7,2,6,3,-14,0,side*41)
    b("plume","leaf",side*1.03,-24.31,9.46,2,5,2,44,0,side*21)
b("plume","leaf",0,-27.17,10.47,2,7,2,-12)
b("plume","flower",0,-28.36,11.16,3,3,3)
b("body","coat",0,-2.71,19.58,3,9,3,19)
b("body","felt",0,5.12,21.11,4,4,4,9)
# O pescoço continua até o pivô da cabeça do farejador, inclusive ao farejar.
b("head","coat",0,-1.65,4.65,11,15,12,17)
b("head","pelt",0,-6.21,.57,12,16,11,8)
b("head","felt",0,5.77,1.16,13,4,12,9)

b("head","pelt",0,-9,-5.4,15,15,14)
b("head","sand",0,-8.06,-11.8,11,9,6)
pair("ear","coat",5.94,-14.66,-1.47,4,8,4,-12,0,23)
pair("ear","felt",6.58,-13.35,-3.02,2,5,2,-12,0,23)
b("head","felt",0,-10.36,-6.29,16,4,11)

pair("head","dark",6.02,-5.63,-12.39,5,4,5)
pair("eyes","light",6.44,-4.41,-15.12,3,2,1)
pair("head","felt",5.69,-7.22,-13.27,6,2,5,0,0,-9)
b("beak","bone",0,-5.37,-3.68,12,10,10)
b("beak","coat",0,-3.8,-8.61,13,6,5)
b("beak","dark",0,1.16,-8.76,11,1,5)
b("beak","bone",0,2.03,-7.5,11,3,6)
pair("beak","dark",3.06,-2.51,-10.72,3,2,1,0,0,10)
b("nose","sand",0,-1.87,-4.46,10,4,10,-4)
b("nose","line",0,-.82,-9.28,10,3,3)

b("leg","coat",0,-9.08,0,6,10,7)
b("leg","sand",0,.23,0,5,7,5)
b("leg","felt",0,4.34,0,6,2,6)
b("leg","brass",0,6.24,0,7,1,7)
pair("leg","coat",1.94,6.17,-1,3,3,8)
pair("armor","steel",10.77,-9,9.91,3,8,11)
b("helmet","steel",0,-11.32,-7.71,16,3,9)
b("guard","steel",0,-3.28,0,7,6,8)
saddle(-15.92,-2.88,18,5)
write("eremita")

# Ferrabrás. Metal envelhecido, cerâmica de ferro, cobre e luz fria.
paints["ferrabras"]=[
    "292c37 424850 727878 989e97 bfc3b3 e0e0ca fff6d9",
    "0a101b 171f2d 253142 344455 486074 74919e a6bdc8",
    "421b1c 743027 a0472a cd602b ed8734 ffb54f ffe18d",
    "01425d 006b8c 009cbb 00dfe6 56fffe b5ffff f5ffff"]
base.update(oxide="0c242b 153439 19474a 206060 337f74 539884 85b59a",
            ruby="310f23 51151e 872321 b83624 dc4930 fa7644 ffad5b",
            amber="8c270a c03909 f7680c ff9419 ffc041 ffe58a fffbc9")

def foundry(f,face,x,y,w,h,seed):
    metal={'porcelain':'main','rimIron':'main','plate':'second','joint':'second',
           'hatch':'oxide','copper':'accent','warning':'accent','ember':'amber',
           'vents':'second','rivet':'brass','black':'second','scarlet':'ruby',
           'piston':'main','tooth':'main','plasma':'glow','glass':'glow',
           'grip':'second','sail':'accent','gilded':'brass','sword':'second',
           'claw':'main','lens':'glow','suit':'steel','sigil':'ruby'}
    if f not in metal: return None
    key=metal[f]
    sun=(face=='top')-(face=='bottom')
    i,j=min(x,w-1-x),min(y,h-1-y)
    edge=min(i,j)
    v=3+sun+(seed<43)-(seed>866)
    if f in ('porcelain','rimIron','hatch','plate','copper','scarlet','gilded','suit','grip','sigil'):
        v+=int(f in ('porcelain','rimIron'))-int(f=='grip')
        if min(w,h)>2 and edge==0:
            v=(5 if x==0 or y==0 else 2)+sun
        elif min(w,h)>=6 and i==j==1 and f not in ('rimIron','grip'):
            key='second'
            v=1 if x<w/2 else 4
        elif f=='rimIron' and edge==1: v=3
        elif min(w,h)>5:
            v+=((x+y//3)%17==4 and y<h*.41)-(y>h*.8)
            if (seed%37==0 and edge<3): key,v='second',3
        if f=='sigil' and face in ('front','left','right') and abs(x-w//2)+abs(y-h//2)<=min(w,h)//3:
            key,v='main',5
    elif f in ('joint','black'):
        v=1+sun+(seed%13==0)+(edge==0 and f=='joint')
    elif f=='warning':
        v=4+sun
        if (x+y)%6<3: key,v='second',1
    elif f=='vents':
        key='second'
        v=1 if y%3 or edge==0 else 4
    elif f=='piston':
        v=(1,3,5,4)[x%4]+sun
    elif f in ('plasma','ember','lens','glass'):
        v=(1 if f=='glass' else 3)+(y==0)+(x==w//2)+(f=='lens')
    elif f=='sail':
        v=2+(y<h*.66)+(y<h*.32)+(x==0)+sun
        if y>h*.85: key,v='ruby',2
    elif f in ('claw','sword','tooth'):
        v=2+(x==0)*2+(y==0)+sun+(f=='tooth')*2+(f=='claw')-(x==w-1)
        if y==h-1 and min(w,h)>1: v-=1
    else: v=4+sun
    return key+str(min(6,max(0,v)))

# Carcaça em unidades locais. O piso está em Y=24. A cabine é oca de Z=0 até a porta.
b("frame","black",0,-22,-4,29,21,9)
b("frame","joint",0,-23.5,.2,28,4,18)
b("frame","hatch",0,-24,2.1,24,3,15)
pair("frame","plate",11.6,-21.77,4,8,22,15)
pair("frame","porcelain",13.14,-20.74,1,6,15,19,0,0,-6)
b("frame","joint",0,-2.23,1.9,23,5,18)
# Peitoral em cunha com o núcleo suspenso em três engastes.
pair("frame","plate",8.4,-21.43,-8.8,16,13,6,0,0,-9)
pair("frame","porcelain",9.52,-22.65,-10.03,13,8,6,0,0,-13)
pair("frame","rimIron",9.34,-16.14,-9.86,12,5,5,0,0,-15)
pair("frame","hatch",8.3,-10.23,-8.91,9,5,4,0,0,-18)
pair("frame","gilded",9.31,-15.27,-12.54,11,1,2,0,0,-14)
pair("frame","vents",7.12,-6.55,-8.39,7,6,3)
b("frame","black",0,-17.1,-11.29,12,12,6,0,0,45)
b("frame","copper",0,-16.08,-13.17,10,10,4,0,0,45)
b("frame","joint",0,-15.22,-14.42,8,8,3,0,0,45)
b("frame","hatch",0,-14.21,-15.18,6,6,3,0,0,45)
b("reactor","plasma",0,-13.3,-16.53,4,4,2,0,0,45)
b("reactor","lens",0,-12.11,-17.54,2,2,1,0,0,45)
for x,y in ((0,-17.35),(0,-4.94),(-6.2,-11.11),(6.2,-11.11)):
    b("frame","rivet",x,y-1,-15.3,2,2,2,0,0,45)
b("frame","plate",0,-.73,-.7,24,7,15)
b("frame","joint",0,2.43,0,18,5,12)
b("frame","gilded",0,-.04,-8.12,21,2,2)
b("frame","hatch",0,-.32,-9,8,7,3,7)
b("frame","rivet",0,1.79,-10.56,3,3,1,7,0,45)
pair("frame","rimIron",9.61,.06,-6.97,7,6,4,0,0,14)
# Têmporas de devastador, testa maciça e nariz vertical do golem.
b("head","plate",0,-13.21,-1,16,15,14)
b("head","porcelain",0,-14.33,-1.76,15,7,14)
b("head","rimIron",0,-15.22,-.71,11,2,11)
b("head","black",0,-9.47,-8.07,16,6,4)
# Viseira contínua sob a pala, sem os chifres do modelo anterior.
pair("eyes","plasma",3.04,-7.47,-11.21,6,2,1)
pair("eyes","lens",5.67,-7.32,-11.54,1,2,1)
b("head","black",0,-3.54,-8.04,13,6,5)
b("head","plate",0,1.1,-8.09,12,3,6)
pair("head","joint",8.19,-12,-2.65,5,8,8)
pair("head","copper",10.02,-11.77,-2.94,3,7,7,0,0,9)

# Crista dorsal em leque. Espinhos contínuos no topo e dois trilhos laterais junto à escotilha.
b("frame","joint",0,-26.87,7.8,11,6,12)
b("frame","hatch",0,-27.5,8.7,8,5,11)
frame_start=len(transforms)
for i,(z,dy,dz,w) in enumerate(((3,10,0,4),(6,13,4.9,4),(9,16,9.1,5),(12,13,15.1,5),(13,10,20,4),(13,7,21,3))):
    y=-23+max(0,i-3)*.37
    p=(0,y,z)
    q=(0,y-dy,z+dz)
    def along(u): return (0,y-dy*u,z+dz*u)
    beam("frame","plate",p,along(.39),w+2,6)
    beam("frame","sail",along(.32),along(.79),w,5)
    beam("frame","sword",along(.74),along(.91),w-1,3)
    beam("frame","tooth",along(.89),q,max(1,w-3),2)
    for side in (-1,1):
        beam("frame","sword",(side*w*.49,y-dy*.32,z+dz*.32),(side*w*.49,y-dy*.85,z+dz*.85),1,1)
for i,(y,n) in enumerate(((-19,11),(-12,8),(-5,6))):
    arch("frame",[(12.65,y,8),(14.61,y-2.5,12),(16.94,y-n*.71,10+n),(17.25,y-n*.85,12+n)],
        [("copper",5,5),("sword",4,4),("tooth",2,2)])
# Ombreiras em camadas. A marca vermelha assimétrica identifica o braço esquerdo.
b("arm","joint",0,-4,0,10,19,10)
b("arm","plate",0,-6.66,0,15,13,16)
b("arm","porcelain",0,-8.3,-.36,16,11,17)
b("arm","rimIron",0,-10.09,-.31,12,3,13)
b("arm","hatch",0,1.84,-.58,16,4,17)
b("arm","gilded",0,4.64,-.54,15,2,16)
b("arm","joint",0,10,0,12,7,12)
b("arm","vents",0,-6.17,8.08,10,6,2)
b("arm","gilded",0,-.86,8.11,10,1,2)
pair("arm","piston",3.31,6.38,-4.93,2,7,2)
b("arm","plate",0,11.4,-5.17,8,5,3)
b("mark","scarlet",0,-9,-5.46,5,2,7)
b("mark","scarlet",0,-8.23,-9.04,5,10,1)
b("mark","tooth",0,-5.47,-9.48,3,3,1,0,0,45)
b("mark","joint",0,-4.49,-9.96,1,1,1)
b("badge","hatch",0,-6.95,-8.94,6,6,1,0,0,45)
b("badge","rivet",0,-5.42,-9.43,3,3,1,0,0,45)
# Antebraço e amortecedores, girando a partir do cotovelo.
b("fore","joint",0,-1.17,0,11,14,11)
b("fore","hatch",0,.67,0,16,10,15)
b("fore","plate",0,.12,-.28,17,4,16)
b("fore","porcelain",0,2.96,-1.03,18,8,16)
b("fore","plate",0,9.53,-.68,17,4,16)
b("fore","gilded",0,10.74,-.77,18,2,17)
b("fore","joint",0,11.6,0,12,4,11)
b("fore","plate",0,3.25,-8.49,10,7,3)
b("fore","copper",0,4.06,-9.41,8,5,2)
b("fore","black",0,4.82,-10.21,7,3,1)
b("pulse","plasma",0,5.98,-10.56,6,1,1)
pair("fore","rivet",6.94,5.21,-8.97,2,2,1)
pair("fore","vents",5.72,3.11,6.93,5,6,1)
for side,name in ((1,"L"),(-1,"R")):
    b("shield"+name,"plate",side*8.85,1.88,-1,2,10,12)
    b("shield"+name,"hatch",side*9.81,2.51,-1,1,8,9,45)
    b("shield"+name,"copper",side*10.33,4.11,-1,1,5,5,45)
    b("shield"+name,"joint",side*10.84,5.16,-1,1,3,3,45)
# A origem da mão é o pulso. Falanges compartilhadas, pose independente em cada junta.
b("palm","joint",0,-.5,0,14,8,9)
b("palm","plate",0,.22,-2.35,15,6,7)
b("palm","rimIron",0,1,-5.27,14,5,3)
b("palm","gilded",0,1.84,-6.56,10,1,1)
b("palm","grip",0,1,4.21,12,5,2)
for x in (-5.25,-1.75,1.75,5.25):
    b("palm","black",x,4.27,-4.42,3,3,4)
b("proximal","joint",0,-.43,.47,3,4,3)
b("proximal","claw",0,-.12,-2.14,3,4,2,-4)
b("middle","plate",0,-.4,0,3,4,4)
b("middle","copper",0,1.83,-1.9,3,1,1)
b("tip","grip",0,-.36,.22,3,3,3)
b("tip","rimIron",0,.06,-1.03,3,2,2,14)
b("thumb","plate",0,-.67,0,5,5,5)
b("thumb","rimIron",0,.13,-1,4,4,4)
b("thumbEnd","joint",0,-.2,0,4,5,4)
b("thumbEnd","claw",0,.4,-1.16,3,4,3,9)
# Patas com calcanhar, sola e três biqueiras.
b("leg","joint",0,-2.68,0,9,13,10)
b("leg","hatch",0,-1.09,0,11,6,12)
b("leg","plate",0,4.39,0,12,10,13)
b("leg","porcelain",0,5.17,-1.13,13,8,13)
b("leg","joint",0,2.44,-6.33,10,8,5)
b("leg","rimIron",0,2.73,-8.46,8,6,3,6)
b("leg","hatch",0,6.79,-9.84,6,2,1)
b("leg","gilded",0,12.06,-.46,14,2,14)
b("leg","joint",0,13.21,0,11,4,12)
b("leg","black",0,17.93,-2.77,15,2,20)
b("leg","plate",0,14.02,-2.38,14,4,19)
b("leg","hatch",0,13.66,-4.73,13,4,13,-9)
for x in (-4.51,0,4.51):
    b("leg","claw",x,15.46,-11.23,4,4,6,-8)
b("leg","vents",0,5.42,6.09,8,6,2)
b("leg","warning",0,15.43,7.04,10,2,1)
# As placas de equipamento deixam o eixo da porta e as articulações livres.
b("helmet","suit",0,-15.75,-2.77,16,3,11)
pair("armor","suit",11.53,-22.82,-10.86,8,6,6,0,0,-13)
b("gauntlet","suit",0,.18,.13,18,3,17)
b("guard","suit",0,3.03,-9.27,10,4,3)
# Baia do piloto. O batente e o piso formam parte da estrutura, mesmo sem sela.
b("frame","black",0,-20,.61,16,18,2)
b("frame","plate",0,-22.34,9.11,19,3,8)
b("frame","gilded",0,-20.34,12,17,1,2)
pair("frame","plate",9.03,-20,9.31,3,19,6)
pair("frame","piston",7.94,-19.33,10.62,1,17,2)
b("frame","plate",0,-2.34,10.1,19,3,8)
b("frame","warning",0,-1.93,14.26,14,2,1)
b("frame","joint",0,.54,10,15,3,9)
pair("frame","gilded",7.21,-1.72,14.71,1,4,1)
pair("reactor","amber",5.8,-21.81,13.49,3,1,1)
# A sela vira uma poltrona com manche duplo, arnês e mostradores.
b("seat","plate",0,-5.23,5.43,10,3,8)
b("seat","warning",0,-4.67,9.6,9,1,1)
b("seat","hide",0,-6.22,6.13,9,2,7)
b("seat","hide",0,-14.27,2.49,9,9,3,-6)
b("seat","joint",0,-17.3,2.82,7,4,3)
b("seat","hide",0,-16.73,4.12,6,3,2)
pair("seat","black",2.23,-13.64,4.16,1,8,1,-8,0,13)
b("seat","gilded",0,-8.41,5.1,3,2,1)
pair("seat","plate",5.72,-10.37,6.89,3,8,7)
pair("seat","piston",5.78,-13.22,8.44,1,4,1,12)
pair("seat","ruby",5.72,-13.66,8.24,2,2,2)
pair("instruments","plasma",5.79,-8.57,10.34,2,1,1)
pair("instruments","amber",5.79,-6.91,10.41,2,1,1)
b("seat","hatch",0,-19.1,6.11,12,2,5)
b("instruments","plasma",0,-18.74,8.53,8,1,1)
for side,name in ((1,"doorL"),(-1,"doorR")):
    x=-4*side
    b(name,"plate",x,-19.29,0,8,17,2)
    b(name,"hatch",x,-18.86,1,7,16,2)
    b(name,"porcelain",x,-17.95,1.89,6,5,2)
    b(name,"vents",x,-7.91,2.04,6,5,1)
    b(name,"warning",x,-13.04,2.68,6,2,1)
    b(name,"gilded",x-side*2.84,-11.35,2.28,1,5,1)
    b(name,"joint",x,-17.88,-1.22,6,14,1)
    b(name,"warning",x,-16.91,-1.7,5,2,1)
    b(name,"hatch",x,-13.93,-1.66,4,7,1)
    b(name,"copper",x,-12.91,-2.2,1,5,1)
    for y in (-18.13,-6.94):
        b(name,"gilded",0,y,.12,2,4,3)
write("ferrabras")

# Formas naturais. As versões de origem continuam disponíveis no mesmo atlas de cada linhagem épica.
paints.update({
    "serrano":["543625 7e5133 9f6940 bc8651 d5a36a eabd87 f7d6ab",
               "1b1618 2a1d18 352520 463026 584032 704e38 876647"],
    "montes":["948475 b2a390 c7baa4 ded3bb ece4cf f7f1df fffbeb",
              "322822 443a33 554c41 77695b 95816f ab9882 cdb7a1",
              "7a644f 927d66 a28d77 b29f89 c5b39b d4c4ad e8dbc6"],
    "marinho":["213442 354d58 506d76 6d8990 89a4aa a5bcbd cdd9d8",
               "263622 374a32 485c36 5c7043 758451 939960 acae76",
               "4e4b2d 6c6138 927d4a ae955a c4aa6c d3c28d e5d7b3"]
})
# Materiais orgânicos. Não dependem da luz máxima das gemas das outras linhagens.
base.update(cream="99856d b9aa90 d1c4a9 e5d9bd f2e8d1 f9f1de fff9ed",
            inner="764d43 906354 a97664 bf8c79 d8a791 e6bd9b f1d4b6",
            charcoal="17161a 252227 353033 484044 5c5352 766c69 948679",
            keratin="312928 463b35 5f5146 7d6c58 9d8b71 bda886 d8c7a4")

def equine_frame():
    b("body","wild_pelt",0,-8,-6,10,11,22)
    b("body","wild_shoulder",0,-7.72,-13,11,11,8,6)
    b("body","wild_hind",0,-7.91,1.35,11,11,8,-4)
    b("body","wild_belly",0,.34,-5.9,9,4,15)
    b("body","wild_bib",0,-4.9,-16.4,7,7,3,-8)
    b("head","wild_pelt",0,-6.25,1.71,6,13,7)
    b("head","wild_bib",0,-3.38,-1.31,4,9,2,4)
    b("head","wild_pelt",0,-11,-.6,7,7,9)
    b("head","wild_cheek",0,-9.5,-5.35,5,5,5)
    pair("ear","wild_pelt",3.62,-12.58,2.77,2,4,2,-11,0,49)
    pair("ear","wild_ear",3.92,-12.22,2.16,1,3,1,-11,0,49)
    equine_eyes()
    for leg,z in (("front",0),("hind",1)):
        b(leg,"wild_shoulder",0,-2,z,4,6,4)
        b(leg,"wild_sock",0,3.7,z,3,5,3)
        b(leg,"wild_sock",0,6.58,z+.25,4,2,4,9)
        pair(leg,"wild_hoof",1.07,8,z-.39,2,2,4,0,-3)
    pair("armor","steel",5.63,-7,-12,2,7,8,13)
    pair("armor","steel",5.82,-8,1,2,6,7,-14)
    b("helmet","steel",0,-11.68,-1.55,8,2,8)
    b("guard","steel",0,1.64,.43,5,3,5)
    saddle(-8.15,-5.52,12,7)
    pair("bridle","hide",3.37,-9.8,-2.5,1,6,1,-25)
    pair("bridle","brass",3.41,-6.55,-4.46,1,2,2)
    b("bridle","hide",0,-10.01,-6.51,6,2,1)


def equine_tail():
    b("tail","wild_tail",0,.25,2.35,4,9,4,-4)
    b("tail","wild_tail",0,7.42,2.63,3,7,3,8)
    b("tail","wild_tail",0,13,3.28,2,3,2,13)


def equine_mane():
    # Topete e crina curta, articulada junto ao pescoço.
    b("head","wild_mane",0,-11.76,-.09,2,2,8,2)
    b("mane","wild_mane",0,-11.62,4.81,3,8,3,-5)
    b("mane","wild_mane",0,-5.44,5.42,3,11,3,-5)

# Altaneiro. Baio de montanha, faixa na testa e dois chifres de íbex voltados para trás.
equine_frame()
equine_mane()
equine_tail()
b("head","wild_blaze",0,-10.85,-4.84,2,3,1)
b("head","wild_blaze",0,-9.61,-6.55,1,1,3)
b("head","wild_nose",0,-8.83,-7.8,5,4,3)
pair("head","wild_nostril",1.46,-7.97,-9.04,1,1,1)
b("head","wild_bib",0,-5.4,-6.1,4,1,4)
b("head","wild_bib",0,-4.9,-5.47,2,3,2,14)
# Em vez de aros em torno das orelhas, dois arcos afilados.
pair("head","wild_horn",2.17,-13.69,-.75,2,4,2,-19,0,12)
pair("head","wild_horn",2.86,-16.32,.74,2,4,2,-39,0,11)
pair("head","wild_tip",3.33,-17.55,3.25,1,4,1,-63,0,10)
write("serrano")


def bear_frame():
    b("body","wild_pelt",0,3.2,3,16,14,24)
    b("body","wild_shoulder",0,1.36,-7,17,16,14)
    b("body","wild_belly",0,11.36,-2,14,7,20)
    b("body","wild_hind",0,2.08,6,14,9,16)
    b("body","wild_ruff",0,6,15.28,4,4,4,19)
    b("head","wild_pelt",0,-5.2,.42,12,11,10)
    b("head","wild_cheek",0,-3.74,-3.8,10,9,6)
    pair("head","wild_ruff",5.16,-2.9,-1.84,3,8,6,8,0,9)
    pair("eyes","wild_iris",3.78,-2.73,-6.47,2,2,1)
    b("head","wild_bib",0,-.64,-7.22,6,5,6)
    b("head","wild_nose",0,-.94,-9.65,4,2,2)
    b("head","wild_nostril",0,2.57,-9.82,4,1,1)
    b("head","wild_bib",0,3,-7.43,5,2,5)
    pair("armor","steel",8.6,4,6.74,3,9,13)
    b("helmet","steel",0,-5.84,-.71,10,2,6)
    b("guard","steel",0,2.26,1.02,8,4,9)


def bear_ears():
    pair("ear","wild_pelt",4.57,-7.04,1.7,3,4,2,-8,0,27)
    pair("ear","wild_ear",4.77,-6.55,1.02,2,2,1,-8,0,27)


def bear_feet():
    for leg,z in (("front",.46),("hind",1.78)):
        b(leg,"wild_pelt",0,-1.12,z,6,9,7)
        b(leg,"wild_ruff",0,3.36,z,7,4,8)
        b(leg,"wild_sock",0,6.98,z-.51,6,3,9)
        for x in (-2,0,2): b(leg,"wild_claw",x,8.62,z-5.26,1,1,1,-11)

# Urso-montês. Linha limpa dos ombros até a garupa e gola de pelo mais comprido.
bear_frame()
bear_ears()
bear_feet()
b("body","wild_ruff",0,1.16,-11.21,18,15,8,-8)
b("body","wild_bib",0,6,-14,12,10,5,9)
pair("body","wild_ruff",7.85,4.3,-10,4,10,7,-9,0,-9)
b("head","wild_ruff",0,4.36,-6.22,4,3,4,10)
b("head","wild_ruff",0,6.46,-5.71,2,2,3,12)
# Chifres canelados de cabra, baixos junto às orelhas arredondadas de urso.
arch("head",[(3.27,-4.04,-2.86),(4.41,-7.9,-2.19),(5.76,-10.46,.63),
             (6.63,-10.92,4.28),(6.96,-9.57,6.38)],
     [("wild_horn",3,3),("wild_horn",2,3),("wild_horn",2,2),("wild_tip",1,1)])
saddle(1.27,-1.45,18,7)
write("montes")


def swimmer():
    b("body","wild_sea",0,-7,6.25,9,7,14)
    b("body","wild_belly",0,-2,5.45,8,3,12)
    b("head","wild_sea",0,-3.5,-.18,9,7,7)
    b("head","wild_sea",0,-4.11,-.47,7,4,6)
    b("head","wild_belly",0,1.23,-1.5,8,3,6)
    pair("eyes","wild_iris",3.48,-1.25,-3.25,2,2,1)
    b("tail","wild_sea",0,-2.7,5,5,5,10,-4)
    b("tail","wild_belly",0,.72,4.6,4,2,9,-4)
    pair("fluke","wild_flipper",3.16,-.95,1.6,7,2,4,2,-16)
    pair("fluke","wild_flipper",5.9,-.46,3.16,4,1,4,4,-21)
    for side,group in ((-1,"finR"),(1,"finL")):
        b(group,"wild_flipper",side*2.45,-1,1,6,2,5,0,-16*side)
        b(group,"wild_flipper",side*5.49,-.92,3,4,2,5,0,-32*side)
        b(group,"wild_flipper",side*7.49,-.46,5.39,3,1,4,0,-32*side)
    b("helmet","steel",0,-4.93,-.9,7,2,5)
    b("guard","steel",0,-3.37,5,6,4,4)


def rostrum():
    b("head","wild_sea",0,-.1,-5.3,5,3,6)
    b("head","wild_nose",0,2.38,-5.71,4,1,6)
    b("head","wild_belly",0,2.83,-5.59,4,1,6)

# Golfinho-de-casco. Focinho cinza, ventre claro e placas de tartaruga verde.
swimmer()
rostrum()
b("body","wild_rim",0,-5.8,6.1,15,2,13)
b("body","wild_shell",0,-8.37,6.04,14,4,14)
b("body","wild_shell",0,-9.7,6.15,11,4,15)
for i,z in enumerate((1.2,6.12,11.04)):
    b("body","wild_scute",0,-10.74+(i!=1)*.54,z,6,2,5)
    pair("body","wild_scute",4.93,-9.28+(i!=1)*.42,z,4,3,5,0,0,19)
pair("armor","steel",6.86,-9.2,5,2,5,9,0,0,12)
saddle(-11.24,5.56,11,3)
# O tirante segue a curvatura do casco até a fivela na borda.
pair("saddle","hide",6.21,-10.76,5.56,2,4,2,0,0,-28)
pair("saddle","dark",7.14,-8.19,5.56,1,4,2)
pair("saddle","brass",7.36,-6.84,5.56,1,2,3)
write("marinho")


# Quinze novas cruzas. A mesma base geométrica conserva os pivôs das articulações.
for name,tones in broods.items():
    paints[name]=[shades(t) for t in (*tones,tones[2])]

def crown(group,x,y,z,size):
    b(group,"wild_bib",x,y-4,z,2,5,2)
    b(group,"wild_capspot",x,y-5,z,size,2,size)
    b(group,"wild_capspot",x,y-6,z,size-3,2,size-3)

# Boiadeiro. Longos chifres abertos de gado e cauda terminada em pincel.
equine_frame()
equine_mane()
arch("head",[(2,-10,0),(5.2,-11.4,-.6),(9,-12,-1.4),(10.6,-14.6,-2)],
     [("wild_horn",3,3),("bone",2,2),("wild_tip",1,1)])
b("head","wild_blaze",0,-10.9,-4.89,3,3,1)
b("head","wild_ear",0,-8.83,-7.71,6,4,4)
pair("head","wild_nostril",1.68,-7.74,-9.61,1,2,1)
b("head","wild_bib",0,-5.08,-6,5,1,4)
b("tail","wild_pelt",0,.2,2,2,12,2)
b("tail","wild_tail",0,10.5,2.45,3,5,3,9)
write("boiadeiro")

# Veludo. A lã cresce ao redor do peitoral, canelas e franja.
equine_frame()
b("head","wild_nose",0,-8.6,-7.4,5,4,3)
b("head","wild_ruff",0,-12.35,-1.44,8,3,8)
b("mane","wild_ruff",0,-11,4.7,6,16,5,-5)
b("body","wild_ruff",0,-9.24,-13.9,13,12,8,9)
b("body","wild_ruff",0,-8.4,2.3,12,12,7,-6)
b("tail","wild_ruff",0,0,2.7,5,6,5,12)
for leg in ("front","hind"):
    b(leg,"wild_ruff",0,4.59,.5,5,3,5)
arch("head",[(3,-10,1),(5,-11,-.5),(5.5,-9,-3),(5.5,-7,-2)],
     [("wild_horn",2,2),("wild_horn",2,2),("wild_tip",1,1)])
write("veludo")

# Dunário. A corcova fica na garupa e o colo se afina até a franja.
equine_frame()
equine_tail()
b("body","wild_pelt",0,-10.65,2.36,9,7,7,-11)
b("body","wild_mane",0,-12.39,2.73,6,3,5,-8)
b("mane","wild_mane",0,-10.6,4.72,2,16,3,-6)
b("head","wild_mane",0,-12.2,.54,4,3,6)
b("head","wild_bib",0,-8.92,-7.61,6,4,4)
pair("head","wild_nostril",1.38,-8.02,-9.54,1,1,1)
b("head","wild_nose",0,-5.63,-7.8,5,1,4)
b("head","wild_bib",0,-5,-7.3,5,2,4)
pair("head","wild_mane",3.06,-9.98,-3.61,1,1,3,0,0,4)
for leg in ("front","hind"):
    b(leg,"wild_horn",0,8.84,.33,5,1,6)
write("dunario")

# Cerdoso. Crina em escova e presas ao lado do focinho achatado.
equine_frame()
b("head","wild_ear",0,-8.93,-8,6,4,3)
pair("head","wild_nostril",1.35,-8,-9.21,1,2,1)
arch("head",[(2,-5,-6.7),(3.78,-6,-7.7),(4.2,-8.6,-8.3)],[("bone",2,2),("wild_bib",1,1)])
b("mane","wild_mane",0,-11.7,5,4,16,4,-6)
b("head","wild_mane",0,-13,.4,3,4,8,5)
b("body","wild_mane",0,-9.2,-13.4,4,4,9,9)
b("tail","wild_pelt",0,0,2,2,4,3)
b("tail","wild_ear",0,2,4.2,2,2,3)
b("tail","wild_ear",0,1,5.4,2,2,1)
write("cerdoso")

# Bamburso. Máscara de panda e uma faixa de pelo escura que continua nos braços.
bear_frame()
pair("ear","wild_mane",4.63,-7.32,1.6,4,4,3,-8,0,23)
pair("head","wild_mane",3.58,-3.88,-6.38,4,5,1,0,0,-23)
pair("head","wild_bib",3.74,-3.43,-6.42,2,1,1)
b("body","wild_mane",0,1.02,-9.41,18,17,9)
b("body","wild_bib",0,5.1,-13.23,12,10,4)
for leg in ("front","hind"):
    b(leg,"wild_mane",0,-1,.84,7,9,8)
    b(leg,"wild_nose",0,6.69,.46,7,3,10)
    for x in (-2,0,2): b(leg,"wild_claw",x,8.5,-4.7,1,1,1)
saddle(1.27,-1.45,18,7)
write("bamburso")

# Lanurso. Grande gola de lã e um par de espirais de carneiro.
bear_frame()
bear_feet()
pair("ear","wild_mane",5.64,-4.8,1.9,4,3,2,-5,0,13)
b("body","wild_ruff",0,.21,-10.8,20,18,10,-6)
b("body","wild_ruff",0,1.74,9,18,16,11,-5)
b("head","wild_mane",0,-3.86,-5.63,10,8,2)
b("head","wild_ruff",0,-6.65,-2.14,12,4,8)
arch("head",[(4,-4,-2),(7,-7,-1),(9,-6,3),(9,0,4),(8,2,0),(7.6,.4,-2.7)],
     [("wild_horn",3,3),("wild_horn",3,3),("wild_horn",3,3),("bone",2,2),("wild_tip",1,1)])
saddle(1.14,-1.45,19,7)
write("lanurso")

# Cascurso. É possível distinguir as placas de tartaruga de perfil e de cima.
bear_frame()
bear_ears()
bear_feet()
b("body","wild_rim",0,5.1,1.1,21,3,27)
b("body","wild_shell",0,1.04,1.1,20,6,26)
for z in (-7.21,1.12,9.45):
    lift=0 if z==1.12 else 1.16
    b("body","wild_scute",0,-1.3+lift,z,9,4,8)
    pair("body","wild_scute",7.05,.14+lift,z,6,4,8,0,0,23)
pair("head","wild_scute",5.76,-3.56,-.95,2,5,6)
for leg in ("front","hind"): b(leg,"wild_scute",0,-.6,1.1,7,5,8)
saddle(-1.65,-1.45,20,8)
write("cascurso")

# Devastadores. Os chifres usam a mesma articulação da investida.
def heavy():
    b("body","wild_pelt",0,-11,5,18,21,31)
    b("body","wild_shoulder",0,-13,-5,20,24,14)
    b("body","wild_hind",0,-10.7,15.5,19,21,12)
    b("body","wild_mane",0,1,21.68,4,9,4,17)
    b("neck","wild_mane",0,-1,-9,12,12,20)
    b("neck","wild_ruff",0,-2,-10,14,14,11)
    b("head","wild_pelt",0,-20,-5,16,19,15)
    b("head","wild_mane",0,-14,-12,15,6,3)
    pair("head","wild_ruff",4.3,-15.6,-13.76,8,3,3,0,0,-11)
    pair("eyes","wild_iris",4.52,-12,-13.75,4,2,1)
    b("head","wild_pelt",0,-13,-14.5,5,12,5)
    b("head","wild_nose",0,-4.6,-15,8,4,6)
    pair("head","wild_nostril",2.3,-4,-17.8,2,2,1)
    b("head","wild_mane",0,-2,-9,13,4,12)
    pair("head","wild_bib",6,-5,-14,2,6,2,-13,0,8)
    for leg in ("front","hind"):
        b(leg,"wild_shoulder",0,6.28,0,9,12,10)
        b(leg,"wild_mane",0,14,0,8,18,9)
        b(leg,"wild_ruff",0,26,0,9,6,10)
        pair(leg,"wild_hoof",2.28,31,-1,4,6,11)
    b("helmet","steel",0,-22,-8,18,4,11)
    b("guard","steel",0,8,0,11,6,12)
    pair("armor","steel",10,-10,5.7,3,14,11)
    saddle(-13.65,-3.9,22,7)
    # O couro contorna a espádua, com fivela no vão entre os pares de pernas.
    pair("saddle","hide",10.33,-12.96,1.71,2,6,7)
    pair("saddle","dark",10.19,-11.2,3.71,1,13,3)
    pair("saddle","brass",10.73,-3.56,3.71,1,3,4)

heavy()
b("body","wild_mane",0,-13.5,10,6,6,20)
b("head","wild_bib",0,-.4,-10.7,8,9,7,12)
b("head","wild_bib",0,7,-9,4,5,3,16)
b("head","wild_ruff",0,-22,-7,13,5,10)
b("horn","wild_horn",0,-3,-.4,6,7,8)
for a,z,h,d,angle in ((-7,-4.8,8,5,23),(-13,-5,8,5,-17),(-18,-2.1,7,4,-39),(-20,2.8,5,3,-68)):
    b("horn","wild_horn",0,a,z,d,h,d,angle)
b("horn","wild_tip",0,-19.95,6.8,2,5,2,-96)
write("rochedo")

heavy()
b("head","wild_blaze",0,-20.83,-9,6,6,8)
b("horn","wild_horn",0,-2,-1,6,6,8)
b("horn","bone",0,-3,-7.26,5,5,7,-12)
b("horn","wild_tip",0,-6.84,-11.2,3,6,3,26)
for x,y,z,size in ((-5,-10,14,10),(4,-10,10,7),(3,-10,18,6)):
    crown("body",x,y,z,size)
crown("head",-3,-19.32,-3,7)
pair("body","wild_bib",9.48,-4.42,-5,2,9,7)
write("rubrombo")

# Cetáceos. A base da dorsal nasce atrás do arção.
def sea():
    swimmer()
    b("body","wild_sea",0,-8,5.45,8,4,12)
    b("body","wild_sea",0,-10,11.13,2,5,4,-26)
    b("body","wild_flipper",0,-11.67,12.72,1,4,2,-41)
    pair("armor","steel",4.3,-7.6,5,2,5,9,0,0,12)
    saddle(-8.27,5.1,10,5)

sea()
rostrum()
arch("head",[(2.37,-2.52,-1.66),(3.46,-5.9,.3),(4.7,-7.4,3.9),(5.56,-7.9,6.62)],
     [("bone",2,2),("bone",2,2),("wild_tip",1,1)])
pair("body","wild_rim",4.37,-4.72,6.42,1,1,11,4)
pair("fluke","wild_rim",6.9,-.55,3.66,2,1,3,0,-20)
write("cornamar")

sea()
b("head","wild_sea",0,-4.58,-1.7,8,5,7)
b("head","wild_bib",0,.23,-4.98,6,4,5)
b("head","wild_nose",0,-.25,-6.73,4,2,2)
pair("head","wild_sea",3.36,-5.41,1.07,2,3,2,0,0,25)
pair("head","wild_ear",3.44,-4.84,.28,1,2,1,0,0,25)
for sign,group in ((-1,"finR"),(1,"finL")):
    b(group,"wild_mane",sign*7.96,-.63,5.95,3,1,4,0,-32*sign)
b("body","wild_sea",0,-6.91,2,10,6,6)
write("marfim")

# Farejadores. O focinho inteiro acompanha a animação de escavar.
def forager():
    b("body","wild_pelt",0,-10,1,25,23,35)
    b("body","wild_shoulder",0,-10,-13.88,26,24,13)
    b("body","wild_hind",0,-7.8,14,26,20,12)
    b("body","wild_mane",0,-13,0,27,8,39)
    b("body","wild_mane",0,-15.7,.4,23,6,33)
    b("head","wild_pelt",0,-10,-5,20,19,14)
    b("head","wild_cheek",0,-6,-9,21,13,8)
    pair("ear","wild_pelt",9.55,-13.46,-4.4,7,7,4,0,0,32)
    pair("ear","wild_ear",10.32,-12.5,-6.19,4,4,1,0,0,32)
    pair("eyes","wild_iris",8.63,-4.16,-12.68,3,2,1)
    pair("head","wild_ruff",7.55,-7.32,-12.55,5,2,2,0,0,-13)
    b("beak","wild_bib",0,-6.35,-3.38,13,11,10)
    b("beak","wild_rim",0,-5.77,-7.91,12,8,5)
    pair("beak","wild_nostril",2.72,-4.74,-10.24,2,3,1)
    b("beak","wild_nose",0,2,-7,10,1,4)
    b("nose","wild_rim",0,-1.58,-4.32,9,3,9,-4)
    b("leg","wild_pelt",0,-2,0,8,10,9)
    b("leg","wild_hoof",0,5,-.3,9,4,10)
    pair("armor","steel",14,-2,0,3,9,28)
    b("helmet","steel",0,-10.6,-10.6,17,3,6)
    b("guard","steel",0,1.5,0,10,3,10)
    saddle(-16,-2.88,28,9)

forager()
for x,y,z,w in ((-6,-15,12,10),(2,-15.2,7,7),(7,-15,14,9),(-9,-15,-13,6)):
    crown("plume",x,y,z,w)
for x,z in ((9,4),(-8,4),(1,14),(-6,-12),(6,-13)):
    b("plume","leaf",x,-19,z,1,4,1)
    b("plume","wild_bib",x,-19.5,z,5,1,2)
    b("plume","wild_bib",x,-19.54,z,2,1,5)
    b("plume","accent",x,-20,z,2,1,2)
b("head","wild_mane",0,-11.4,-5,17,4,11)
pair("head","wild_horn",6.18,-13.8,-7.7,3,6,3,-24,0,31)
write("floronte")

forager()
b("head","wild_mane",0,-12.68,-3,8,5,12)
b("body","wild_pelt",0,1,20.9,4,7,5,15)
b("body","wild_ear",0,1,24.3,4,4,4)
pair("beak","bone",6.54,-2.88,-7.68,3,6,3,-15,0,19)
pair("body","wild_ruff",12.74,-12,10,4,10,14,0,0,7)
b("nose","wild_ear",0,-2.52,-4,8,3,8)
write("trufao")

# Aranhas. 8, 12 e 2 são os comprimentos de repouso da cadeia de apoio.
def weaver():
    b("body","wild_mane",0,-12,0,12,8,13)
    b("abdomen","wild_pelt",0,-5,.5,15,12,15)
    b("head","wild_mane",0,-5,.48,11,10,9)
    pair("eyes","wild_iris",2.02,-2.83,-4,3,3,1)
    pair("eyes","wild_iris",4.51,-2,-4,1,2,1)
    pair("eyes","wild_iris",3.64,-4.32,-4,1,1,1)
    pair("eyes","wild_iris",5.31,-2.16,-2.07,1,2,1)
    pair("head","wild_horn",2.16,1.68,-4,2,4,2,-11,0,9)
    b("upper","wild_mane",4,-1.5,0,8,3,3)
    b("knee","wild_pelt",0,-2.5,0,5,5,5)
    b("shin","wild_mane",5,-1.48,0,10,3,3)
    b("shin","wild_rim",9.82,-1,0,4,2,2)
    b("toe","wild_hoof",1,-1,0,2,2,2)
    b("helmet","steel",0,-6,-2,8,2,6)
    pair("armor","steel",7,-4,.4,3,7,12)
    b("guard","steel",0,-2.8,0,6,3,6)
    saddle(-12.7,0,13,5)

weaver()
b("abdomen","wild_ruff",0,-7.36,1,13,15,13)
b("abdomen","wild_ruff",0,-5.46,2.1,17,12,12)
b("abdomen","wild_ruff",0,-4.76,8,11,10,6)
b("head","wild_ruff",0,-6.16,.46,12,3,8)
pair("ear","wild_pelt",6,-4,.6,5,3,3,0,0,18)
pair("ear","wild_ear",6.84,-3.32,-.61,3,1,1,0,0,18)
b("shin","wild_ruff",3.51,-2.06,0,5,4,4)
pair("abdomen","wild_bib",2.13,.63,10.92,2,4,3,-15)
write("fiandeira")

weaver()
b("abdomen","wild_rim",0,-1.5,1,19,3,18)
b("abdomen","wild_shell",0,-5.54,1,18,5,17)
for z in (-4.49,1,6.49):
    b("abdomen","wild_scute",0,-7.2+.14*abs(z-1),z,7,4,5)
    pair("abdomen","wild_scute",5.64,-6+.12*abs(z-1),z,5,4,5,0,0,21)
b("head","wild_scute",0,-5.53,.57,11,2,8)
pair("head","wild_rim",5,1,-1,2,2,6)
b("shin","wild_scute",3.22,-1.93,0,6,4,4)
b("knee","wild_scute",0,-2.93,0,4,2,4)
write("aranquel")


if "--epicos123" not in sys.argv and "--origens76" not in sys.argv and "--new31" not in sys.argv and "--natural" not in sys.argv:
    from linhagens33 import build
    from linhagens36 import build as finish_pairs
    build(globals())
    finish_pairs(globals())
