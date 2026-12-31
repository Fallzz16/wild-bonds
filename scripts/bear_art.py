"""Armadura articulada para urso polar. Geometria e pixel art originais do Wild Bonds."""
from golem_art import assets, layout, metals, palette, png, source, texel, texture

parts = {}
def plate(part, finish, x, y, z, w, h, d):
    parts.setdefault(part, []).append((finish,x,y,z,w,h,d))

def pair(finish,x,y,z,w,h,d):
    for a in (x,-x-w):
        plate("body",finish,a,y,z,w,h,d)

# Capacete aberto. A faixa central passa entre as orelhas. O focinho fica livre.
plate("helm","steel",-4,-4.4,-3.75,8,2,3)
plate("helm","ridge",-2.5,-4.6,-1.5,5,2,5)
plate("helm","edge",-4.5,-3.25,-4.1,9,1,2)
plate("helm","jewel",-1.5,-4.65,-4.4,3,3,1)
for sign in (-1,1):
    plate("helm","steel",3.35 if sign>0 else -4.35,-2.65,-3.3,1,5,4)
    plate("helm","edge",3.54 if sign>0 else -4.54,1.3,-2.8,1,1,4)

# Frente em -Z. As placas do tronco usam as coordenadas da pose em repouso.
plate("body","dark",-6.5,5.35,-13.4,13,10,9)
plate("body","steel",-7,4.4,-13.65,14,4,6)
plate("body","ridge",-5,3.45,-12.7,10,1,4)
plate("body","edge",-6.5,8.35,-13.9,13,2,3)
plate("body","steel",-5.5,10.2,-13.6,11,5,2)
plate("body","polar",-3.5,8.2,-14.15,7,8,1)
plate("body","dark",-7.5,4.6,2.5,15,11,11)
plate("body","steel",-7,3.85,4.35,14,4,9)
plate("body","ridge",-5,3.1,5.0,10,1,7)
plate("body","edge",-7,7.7,11.8,14,2,2)
plate("body","steel",-6.5,9.6,12,13,5,2)
plate("body","polar",-3.5,6,13.4,7,8,1)
# Ombreiras, flancos e saias escalonadas com rebites e forro vermelho.
pair("belt",5.9,6.4,-7.7,2,8,12)
pair("steel",6.25,4.65,-13.05,2,7,6)
pair("edge",6.7,10.65,-13.25,2,2,7)
pair("steel",6.3,12.58,-12.6,2,3,6)
pair("cloth",6.4,15.45,-11.95,1,1,5)
pair("steel",6.2,6.2,-7.15,2,5,12)
pair("ridge",6.5,10.9,-6.8,2,4,12)
pair("edge",6.6,14.6,-6.6,2,1,12)
pair("steel",7.05,4.8,4.4,2,7,8)
pair("edge",7.3,10.7,4.25,2,2,9)
pair("steel",6.8,12.6,4.85,2,3,8)
pair("cloth",7.1,15.35,5.2,1,1,7)
# Sob a sela, acolchoamento. Sem a sela, faixa de placas sobre o lombo.
plate("pad","belt",-6.5,1.8,-7.9,13,5,12)
plate("pad","cloth",-7,2.6,-7.85,14,3,12)
plate("back","steel",-6.5,4.15,-7.95,13,3,13)
for z in (-7.7,-3.7,.3):
    plate("back","ridge",-5.5,3.5,z,11,1,3)

# Os espinhos têm uma base cravejada, um cone em degraus e uma ponta clara.
for key,length in (("long_spike",3),("short_spike",2)):
    plate(key,"socket",-2,-2,-.6,4,4,2)
    plate(key,"point",-1.5,-1.5,1.4,3,3,length)
    plate(key,"point",-1,-1,1.4+length,2,2,1)
    plate(key,"tip",-.5,-.5,2.4+length,1,1,2)
# Grevas com fivelas. O último pixel da pata permanece visível.
for leg,depth in (("front",7),("hind",9)):
    plate(leg,"dark",-2.5,1.35,-2.5,5,7,depth)
    plate(leg,"steel",-3,2.12,-3,6,5,depth+1)
    plate(leg,"edge",-3,7.12,-3.1,6,1,depth+1)
    plate(leg,"ridge",-2.5,5.8,-3.4,5,3,2)
    plate(leg,"jewel",-1.5,2.45,-3.42,3,3,1)

# Marca da pata gravada em metal nos medalhões.
def paint(material,finish,face,x,y,w,h):
    if finish=="polar" and face in ("front","back"):
        return ["1566651","50h0h04","4h030h3","4035303","1349431","1398931","310g013","2311132"][y][x]
    if finish=="jewel" and face in ("front","back"):
        return ["1h1","g9g","1o1"][y][x]
    if finish=="socket":
        if face=="back": return "g" if x in (0,w-1) or y in (0,h-1) else "1"
        return "o" if y==0 else "1"
    if finish=="point" and face in ("left","right") and y==h-1: return "2"
    return texel(material,finish,face,x,y,w,h)

icon = [
    "................",
    "....XX....XX....",
    "...X65XXXX65X...",
    "...X45677654X...",
    ".X.X446hh644X.X.",
    "X7XX23g99g32XX7X",
    ".X65X412214X56X.",
    "..X564fXXf465X..",
    "X7X34ff00ff43X7X",
    ".X64Xff22ffX46X.",
    "..X43XffffX34X..",
    "...X3sXooXs3X...",
    "...X54XggX45X...",
    "...X32X..X23X...",
    "....XX....XX....",
    "................",
]

if __name__=="__main__":
    atlas=128
    regions=layout(parts,atlas)
    source(parts,regions,atlas,"BearPlates","bear_art.py")
    for name in metals:
        png(assets/"entity/polar_bear_armor"/(name+".png"),texture(name,regions,atlas,paint),palette(name))
        png(assets/"item"/("polar_bear_armor_"+name+".png"),icon,palette(name))
