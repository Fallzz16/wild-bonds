"""Malha modular e atlas das quatro armaduras. Execute com Python 3 para gerar os recursos do cliente."""
from pathlib import Path
import struct
import zlib

root = Path(__file__).resolve().parents[1]
assets = root/"src/main/resources/assets/wildbonds/textures"
client = root/"src/client/java/dev/wildbonds/client"

# Coordenadas locais de cada articulação, em pixels. Os dois braços compartilham a mesma manopla.
parts = {}
def plate(part, finish, x, y, z, w, h, d):
    parts.setdefault(part, []).append((finish,x,y,z,w,h,d))


# Viseira aberta para os olhos e o nariz. As placas da nuca acompanham a rotação da cabeça.
plate("helm","steel",-5,-13.3,-6,10,4,9)
plate("helm","ridge",-3,-14.3,-5,6,1,7)
plate("helm","edge",-5.5,-10.4,-7,11,2,2)
plate("helm","lock",-1.5,-11.3,-7.55,3,3,1)
plate("helm","dark",-4.5,-9.4,2.1,9,6,2)
for sign in [-1,1]:
    def pair(part, finish, a, y, z, w, h, d):
        plate(part,finish,a if sign>0 else -a-w,y,z,w,h,d)
    pair("helm","steel",3.55,-9.3,-5.85,2,6,7)
    pair("helm","edge",4.5,-10.3,-4,2,5,4)
    pair("helm","dark",3.6,-8.35,-6.4,2,5,1)

# Couraça, peitoral sobreposto, medalhão, cinto e proteção da cintura.
plate("torso","dark",-9.5,-2.45,-6.6,19,13,12)
plate("torso","steel",-9,-1.85,-7.55,18,7,2)
plate("torso","ridge",-8,5.15,-7.25,16,3,2)
plate("torso","edge",-8,8.15,-7,16,2,2)
plate("torso","dark",-5.5,10.55,-4.6,11,4,9)
plate("torso","belt",-6,10.55,-5,12,2,10)
plate("torso","lock",-2,10,-5.9,4,3,1)
plate("torso","cloth",-2.5,12.55,-4.85,5,6,1)
for sign in [-1,1]:
    pair("torso","edge",3.1,-2.4,-8,6,3,2)
    pair("torso","steel",3,12.55,-5.16,4,4,2)
plate("torso","crest",-3.5,-1.15,-8.7,7,8,2)
plate("torso","back",-9,-1.85,5.3,18,12,2)
plate("torso","ridge",-1.5,-2.85,5.75,3,13,2)

# Espinhos piramidais em dois níveis, inclinados para cima e para fora do dorso.
for name, length in [("spine",5), ("thorn",3)]:
    plate(name,"base",-2.5,-2.5,-.75,5,5,2)
    plate(name,"point",-1.5,-1.5,1.25,3,3,length)
    plate(name,"tip",-.5,-.5,1.25+length,1,1,3 if name=="spine" else 2)

# Ombreiras e braçadeiras. A tampa superior esquerda sai ao colocar a sela.
plate("arm","dark",-2.5,-2.65,-3.5,5,17,7)
plate("arm","steel",-3.5,1.25,-4.5,7,4,9)
plate("arm","edge",-3,5.25,-4,6,2,8)
plate("arm","belt",-3,10,-4,6,2,8)
plate("cap","steel",-4,-3.75,-5,8,5,10)
plate("cap","ridge",-3.5,-4.75,-4.5,7,1,9)
plate("cap","edge",-4.5,-.75,-5.5,9,2,11)
plate("cap","lock",-1.5,-3.3,-5.9,3,3,1)
plate("glove","steel",-3,-12.85,-4,6,13,8)
plate("glove","edge",-3.5,-13.7,-4.5,7,3,9)
plate("glove","bracer",-3.5,-9.7,-4.5,7,6,9)
plate("glove","dark",-3.5,-2.7,-4.5,7,3,9)
plate("glove","ridge",-3,-2.6,-5,6,3,3)

# Joelheira e greva se movem junto à perna. A sola termina junto ao chão.
plate("boot","dark",-3.5,-3,-3,7,15,6)
plate("boot","steel",-4,1,-3.5,8,7,7)
plate("boot","ridge",-3.5,.5,-4.6,7,5,2)
plate("boot","edge",-4,8,-4,8,2,8)
plate("boot","steel",-4,10,-5,8,2,9)
plate("boot","dark",-4,12,-5.06,8,1,9)

# Cada tipo de placa tem a própria região UV. Cubos iguais reutilizam os mesmos pixels.
def layout(parts,atlas):
    regions = {}
    for cubes in parts.values():
        for finish,_,_,_,w,h,d in cubes:
            regions[finish,w,h,d] = None
    x=y=row=0
    for key in sorted(regions,key=lambda k: -(k[2]+k[3])):
        _,w,h,d = key
        if x+2*(w+d)>atlas:
            x=0
            y+=row
            row=0
        regions[key]=(x,y)
        row=max(row,h+d)
        x+=2*(w+d)
    if y+row>atlas:
        raise ValueError("O atlas precisa de mais espaço")
    return regions


def source(parts,regions,atlas,model,script,relief=None):
    from superficies import dilation
    lines = ["package dev.wildbonds.client;", "", "import net.minecraft.client.model.*;", "",
        f"/** Gerado por scripts/{script} em conjunto com os mapas de textura. */",
        f"final class {model} {{", "    static ModelPart build() {", "        var data=new ModelData();",
        "        var root=data.getRoot();"]
    for name, cubes in parts.items():
        lines.append(f'        root.addChild("{name}",ModelPartBuilder.create()')
        for index,(finish,x,y,z,w,h,d) in enumerate(cubes):
            inset=dilation(relief.get((name,index))) if relief else ""
            u,v=regions[finish,w,h,d]
            lines.append(f"            .uv({u},{v}).cuboid({x}f,{y}f,{z}f,{w},{h},{d}{inset})")
        lines[-1]+=",ModelTransform.NONE);"
    lines.extend([f"        return TexturedModelData.of(data,{atlas},{atlas}).createModel();","    }","}",""])
    (client/(model+".java")).write_text(chr(10).join(lines),encoding="utf8",newline=chr(10))


# Do aço em sombra até as quinas polidas, seguidas de duas cores da gema.
metals = {
    "iron": "242535 394052 545e71 727f8c 9faab0 bdc9ca dfe5df fff8df c64420 ffb03e",
    "gold": "341d29 64301c 96501a c7791a eb9e21 ffc949 ffe785 fffbcb a71e24 ff5242",
    "diamond": "092234 07384e 09647a 0a8b99 1db5b4 40dfce 8ef9e4 e3ffff 582acb eb85ff",
    "netherite": "100f19 211b29 312739 48354b 554754 73616c 98818a c1a395 d34922 ffab39",
}
trim = {"X":"16131d","l":"351b22","r":"77292a","s":"b44737","t":"de7345","b":"523338",
        "o":"a56032","g":"e3a447","h":"ffe699","f":"fff8da",".":"000000"}
def palette(name):
    return {**trim,**dict(zip("0123456789",metals[name].split()))}


def texel(material,finish,face,x,y,w,h):
    # Luz do canto superior esquerdo.
    n=(x*23+y*47+x*y*7+w*5+h*9)%37
    bright=int(n in (0,7,15))-int(n in (9,17,19))
    top=face=="top"
    edge=x==0 or x==w-1
    if finish=="crest" and face in ("front","back"):
        return ["1556551","4500054","303g303","10g9g01","1038301","310g013","5410145","2346432"][y][x]
    if finish=="lock" and face in ("front","back"):
        if y==0: return "h" if not edge else "g"
        if y==h-1: return "o" if not edge else "b"
        return "g" if edge else "8"
    if finish=="cloth":
        if h<=1: return "l"
        if y==h-1 or edge: return "o" if y!=h-1 or not edge else "b"
        return "s" if (y==h-2 or x==w//2) else "r"
    if finish=="belt":
        if h<=2: return "b" if y==0 else "l"
        return "o" if edge else "b"
    if finish=="tip": return "7" if top or face=="front" or x==w-1 else "6"
    if finish=="point":
        if top: return "7" if x==w//2 else "5"
        return "6" if y==0 else ("3" if y==h-1 else "5")
    if finish=="base":
        return "g" if (edge or y in (0,h-1)) and face=="back" else "2"
    if finish=="dark":
        return "0" if edge or y==h-1 else str(max(1,2+bright))
    if finish=="back" and not edge and 0<y<h-1:
        return "1" if (x%5==1 or y in (5,6)) else str(3+bright)
    if finish=="edge":
        if face=="bottom": return "1"
        if top: return "5" if not edge else "3"
        if w>=5 and x in (1,w-2) and y==0: return "h"
        if material=="netherite" and y==0: return "o" if edge else "g"
        return ("5" if y==0 else "2") if not edge else "1"
    if finish=="bracer" and w>=6 and h==6:
        if y in (1,3) and 1<=x<w-1:
            return "2" if x==w//2 else "1"
        if y in (2,4) and 1<=x<w-1: return "5"
    if y==0: return "5" if edge else "6"
    if y==h-1: return "1" if edge else "2"
    if edge: return "3" if x else "5"
    if w>=6 and h>=5 and x in (1,w-2) and y in (1,h-2): return "h" if y==1 else "o"
    if finish=="ridge" and y==1: return "6"
    if finish=="ridge" and y==h-2: return "3"
    if face=="bottom": return "2"
    sheen=1 if (x+y)%11 in (3,4) else 0
    return str(min(6,4+bright+sheen-int(y>h*.66)))


def texture(name,regions,atlas,paint=texel):
    pix=[["."]*atlas for _ in range(atlas)]
    for (finish,w,h,d),(u,v) in regions.items():
        for face,x,y,a,b in [("top",d,0,w,d),("bottom",d+w,0,w,d),("left",0,d,d,h),
                             ("front",d,d,w,h),("right",d+w,d,d,h),("back",2*d+w,d,w,h)]:
            for j in range(b):
                for i in range(a):
                    pix[v+y+j][u+x+i]=paint(name,finish,face,i,j,a,b)
    return pix


icon = [
    "................",
    "...X........X...",
    "..X7X......X7X..",
    ".X65X.XXXX.X65X.",
    "X7655X2222X5567X",
    "X6h6456666546h6X",
    "X43323444432334X",
    ".XXX43g00g34XXX.",
    "...X54oggo45X...",
    "...X44099o34X...",
    "...X33088033X...",
    "...X443oo344X...",
    "...X23344332X...",
    "....XbboobbX....",
    ".....XXXXXX.....",
    "................",
]


def png(path,rows,colors):
    def chunk(tag,data):
        return struct.pack(">I",len(data))+tag+data+struct.pack(">I",zlib.crc32(tag+data))
    palette={k:bytes.fromhex(v+"ff") for k,v in colors.items()}
    palette["."]=bytes(4)
    raw=b"".join(bytes(1)+b"".join(palette[c] for c in row) for row in rows)
    path.parent.mkdir(parents=True,exist_ok=True)
    header=struct.pack(">IIBBBBB",len(rows[0]),len(rows),8,6,0,0,0)
    path.write_bytes(bytes.fromhex("89504e470d0a1a0a")+chunk(b"IHDR",header)
                     +chunk(b"IDAT",zlib.compress(raw,9))+chunk(b"IEND",b""))


if __name__=="__main__":
    atlas=128
    regions=layout(parts,atlas)
    source(parts,regions,atlas,"GolemPlates","golem_art.py")
    for name in metals:
        png(assets/"entity/golem_armor"/(name+".png"),texture(name,regions,atlas),palette(name))
        png(assets/"item"/("golem_armor_"+name+".png"),icon,palette(name))
