"""Modelos originais dos cinco épicos aquáticos. Execute python scripts/marine_art.py.
O desenho usa os eixos de ModelPart (frente em -Z). Dois texels por unidade
acompanham a escala dos gigantes. Articulações móveis ficam em MarineModels.
"""
from collections import defaultdict
from math import atan2, cos, hypot, pi, radians, sin
from golem_art import assets, client, layout, png, texture

# Rampas de sete tons, como em mutations.py. Separar a cor local da luz da cena.
COMMON = {
    "ink": "070914 0e1020 17182a 24253a 364259 596376 909eb0",
    "bone": "764957 a27065 c79777 e6b990 ffddaf fff2cf fffff0",
    "mouth": "190e21 310f29 55132e 7e2339 b44448 ea7462 ffb587",
    "hide": "32192a 58242b 7e3828 a9502c cf763e e79756 ffbf7b",
    "brass": "65362f 955137 bd7637 ea9c40 ffd16a ffeba1 fffbd9",
    "cloth": "12192b 152940 21445a 276070 37898c 65bda9 98ebce",
    "metal": "50415c 735f7a 918699 bab4b9 dedada f2ede8 ffffff",
}
COLORS = {
    "mosassauro": [
        "0b1e32 123145 124858 156368 208583 38a68e 78d0a0",
        "305450 57866a 7dae78 b1ce84 d6e69b eff5bb fffff0",
        "153332 316142 629544 98be48 d4d54d f7df79 fff8ba",
        "ac4523 f07c21 ffb51f ffda34 fff182 fff4b9 ffffff"],
    "cacharonte": [
        "15192d 232844 313c5c 425578 566f8e 7992aa 9daec0",
        "41445d 696d88 9099ad b4bacc d1d8db eae9e2 fffff2",
        "373252 605678 907896 bb96a3 e4bba9 ffd6b5 fff1d0",
        "a72122 d93d26 ff6928 ff9a44 ffcc66 ffe6b5 fff6ed"],
    "rasgamar": [
        "0a162c 152744 243c61 375780 50779b 75a2bd aed6de",
        "536481 758da6 9aafbe c1d0d2 e6e4cf fff6dd fffff3",
        "5e1b35 91253a c5363c ef5941 ff8b4b ffbc77 fff2be",
        "b01016 e31d17 ff3624 ff6640 ffaf61 ffe4ab ffffff"],
    "aracnolula": [
        "160f2c 2f1746 56205f 822b74 b33880 db5689 fc8590",
        "622049 94315d c74b73 f17980 ffa082 ffd4a5 fff8d3",
        "123250 134a66 127486 18b6b1 45e8ca 97ffe0 e2fff3",
        "007288 12bda9 2feac4 6affce a1ffea dbfff9 ffffff"],
    "nautilarca": [
        "122039 193954 175766 197e80 32a697 68ceaa abf6c6",
        "733537 994738 c4683b ec8c45 ffaf60 ffd68b fff1bd",
        "862d31 ae442d da6532 f78f40 fbbf6e ffdf9f fff8cb",
        "016c75 20aba5 4ee7c5 82ffd1 c5ffdc efffef ffffff"],
}

# Paletas da ficha dos épicos.
COLORS["mosassauro"][:3]=["0a201f 10332a 194c37 31674a 568257 8ea66c c0c78a",
    "413e2d 73623a 998654 b49e67 d6c388 eaddab fff5d1","132b1f 253e2e 48552c 71813c 9da655 cbce75 fff3a9"]
COLORS["cacharonte"][:3]=["071323 0b223a 143457 204569 345d86 5480a6 89aec9",
    "575965 86817a b8afa3 d3ccb9 e4dec8 f8efd6 fffbee","172e4a 203b5d 355579 527592 7392a3 94aeb9 b2c6cc"]
COLORS["rasgamar"][:3]=["0f1723 1c2837 34404f 4a5664 657484 8494a2 a1aeb7",
    "434f5f 667788 8b99a8 acb6bc d3d8d7 e7ebe9 f8f6f2","261521 41232b 693138 84444a a86365 cd8380 edaba0"]
COLORS["aracnolula"][:3]=["160e21 28152d 462039 642b50 874068 a75e7c c9859b",
    "452036 76394b 9d525e be7076 d48b8a ecaf9d ffd3b8","392035 5d3348 874158 af5c70 d98284 f7a899 ffedc2"]
COLORS["nautilarca"][1:3]=["442526 6c3930 954e37 b96944 d79265 f3c395 ffe1b7",
    "133438 235852 33766c 539885 83b7a5 adddbe e4f9d8"]

def tone(ramp, value):
    return ramp + str(max(0, min(6, int(value))))


def paint(name, mat, face, x, y, w, h):
    # As faces laterais têm sentidos UV opostos. u cresce da cabeça para a cauda.
    u = w-1-x if face == "left" else x
    side = face in ("left", "right")
    edge = min(x, y, w-1-x, h-1-y)
    row = (y+.5)/h
    seed = (u*937 + y*821 + (y+9)*(u+13)*167 + w*47 + h*31) % 997
    grain=((u//4+y//3*5+w)%13==4)-((u//4+y//3*5+w)%13==9)
    light = int(face == "top") - int(face == "bottom")
    value = 3 + light + grain
    if mat == "spiral":
        if not side: return "."
        # A linha clara inteira está no mesmo mapa, sem emendas de cubos.
        dx, dy = (u+.5-w*.5)*.89, y+.5-h*.5
        r, a = hypot(dx,dy), atan2(dy,dx)
        if r>11.91: return "."
        if r>10.85: return tone("bone",5+grain)
        if r>10.21: return "accent0"
        turn = (r*1.05-a+1.4) % (2*pi)
        if r < 1.35: return "glow5"
        if turn < 1.77: return tone("bone", 6+grain)
        if turn > 5.6 or turn < 2.5: return "accent0"
        return tone("belly" if turn>3.6 else "accent", 2+(turn>3.6)+((a*2.4+r*.12)%1<.29)+grain)
    if mat in ("porcelain","rust","rib"):
        t = {"porcelain":5, "rust":2, "rib":4}[mat]
        if side:
            t += (x==0) - (x==w-1) - (y>h*.72)
        elif face == "top":
            t += int(y==0) - int(y==h-1) - int(min(x,w-x-1)<2)
        return tone("accent" if mat=="rib" else "belly",t+grain)
    if mat in ("hide","cloth","brass","metal"):
        if edge == 0:
            value = (5 if x==0 or y==0 else 1) + light
        elif edge == 1 and min(w,h)>5:
            value = 1 if mat=="metal" else 2
        elif mat == "cloth" and y%4 == 0:
            value += 1
        elif mat in ("metal","brass"):
            value += ((x+y//2)%9 < 2) - (row>.75)
        return tone(mat, value)
    if mat == "cup":
        return tone("belly", 1 if edge>0 else 5+grain)
    if mat == "fang":
        return tone("bone", 4 + light + (x==0) - (x==w-1) + (seed<220))
    if mat in ("ink","mouth","bone","belly","accent","glow"):
        return tone(mat, value + (mat=="bone") - (mat=="ink") + (y==0) - (y==h-1))
    if mat == "fin":
        rim = min(x,w-1-x) == 0
        return tone("skin", 2 + light + grain + rim + ((u+int(y*.5))%5==0))
    if mat == "scute":
        return tone("accent", value + (y==0) - (y>=h-1) - (x==w-1))
    if mat == "arm":
        if y==0 or (y==1 and seed<300): return tone("belly",4+grain)
        if side and u%7 in (4,5) and row<.6: return tone("skin", 1+grain)
        if face=="bottom": return tone("belly",2+grain)
        return tone("skin", value-(row>.7))
    if mat in ("skin","flank","skull","back","nose","tail"):
        if mat=="back": value -= 1
        if face=="bottom" and mat in ("flank","tail","nose"): return tone("belly", 3+grain)
        if side or face=="front":
            value += (row>.48) - (row<.19)
            tide = .71 + .045*sin(u*.8) + .047*sin(u*.37) + .018*grain
            if mat in ("flank","tail","nose") and row>tide:
                return tone("belly",3+grain+(row>tide+.09))
            if name=="mosassauro":
                if mat!="nose" and (u-y//3+int(2*sin(y*.45)))%17 in (0,1,2,3,4,5) and row<.43+.1*sin(u*.48):
                    value -= 2
                if mat in ("flank","tail") and abs(row-.55-.055*sin(u*.67))<.067:
                    return tone("accent", 3+grain+(row<.55))
                if mat=="skull" and face=="right" and w//3<=u<w//3+8 and y+u//2 in (10,11):
                    return "belly2"
            elif name=="cacharonte":
                # Dorso índigo uniforme, dobras largas e discretas na testa.
                value += int(mat=="skull" and row>.5 and y%6==1 and u<w*.25)
                value -= int(row<.4)

            elif name=="rasgamar":
                # Contrassombreamento em degraus. Não há marcas ou placas.
                value += int(row>.36)+int(row>.58)-int(row<.16)
            elif name=="aracnolula":
                value += int(row>.47)-int(row<.2)
                if mat=="flank" and w>12 and u>6 and u<11 and y-u//3 in (2,3):return "belly2"
            else:
                value += int((u+y//4)%12<3 and row<.5)

        if face=="top":
            value -= (min(x,w-1-x)<2)
            if name in ("mosassauro","nautilarca") and mat in ("flank","back","skull","tail"):
                value -= ((y+abs(w//2-x)//2)%10<3)
                value += ((y+abs(w//2-x)//2)%10==4 and seed<670)
        return tone("skin",value)
    raise ValueError(mat)


class Model:
    def __init__(self,name):
        self.name = name
        self.parts = defaultdict(list)
        self.boxes = []

    def box(self,part,mat,x,y,z,w,h,d,rx=0,ry=0,rz=0):
        # Alongar o tronco sem esticar olhos, dentes ou padrões da face.
        if self.name in ("mosassauro","cacharonte") and part in ("head","iris"):
            z -= 5
        if self.name=="cacharonte" and part in ("head","iris","jaw"):
            x *= .895
            w *= .895
        density = {"mosassauro":2.55, "cacharonte":2.55, "rasgamar":2.7}.get(self.name,2)
        size = tuple(max(1,round(n*density)) for n in (w,h,d))
        self.parts[part].append((mat,x,y,z,*size))
        self.boxes.append((part,mat,(x,y,z),size,(w,h,d),(rx,ry,rz)))

    def pair(self,part,mat,x,y,z,w,h,d,rx=0,ry=0,rz=0):
        for s in (-1,1):
            self.box(part,mat,x*s,y,z,w,h,d,rx,ry*s,rz*s)

    def save(self):
        atlas = 512
        uv = layout(self.parts,atlas)
        colors = dict(COMMON, **dict(zip(("skin","belly","accent","glow"),COLORS[self.name])))
        palette = {k+str(i):v for k,s in colors.items() for i,v in enumerate(s.split())}
        png(assets/"entity/mutations"/(self.name+".png"),texture(self.name,uv,atlas,paint),palette)
        model = self.name.capitalize()+"Parts"
        lines = ["package dev.wildbonds.client;", "", "import net.minecraft.client.model.*;", "",
                 "/** Geometria e UV geradas por scripts/marine_art.py. */", f"final class {model} {{",
                 "    static ModelPart build() {","        var data = new ModelData();","        var root = data.getRoot();"]
        for part in self.parts:
            lines.append(f'        var {part} = root.addChild("{part}", ModelPartBuilder.create(), ModelTransform.NONE);')
        def values(seq):
            return ", ".join(f"{round(n,6)}f" for n in seq)
        for i,(part,mat,center,size,actual,angles) in enumerate(self.boxes):
            u,v = uv[mat,*size]
            # Dilation muda só o volume, preservando o recorte inteiro da textura.
            pad = tuple(a-d*.5 for a,d in zip(actual,size))
            extra = "" if not any(pad) else ", new Dilation("+values(pad)+")"
            cube = values(-d/2 for d in size)+", "+", ".join(map(str,size))+extra
            pose = values([2*n for n in center]+[radians(n) for n in angles])
            lines.extend([f'        {part}.addChild("c{i}", ModelPartBuilder.create().uv({u}, {v}).cuboid({cube}),',
                          f"            ModelTransform.of({pose}));"])
        lines.extend([f"        return TexturedModelData.of(data, {atlas}, {atlas}).createModel();","    }","}",""])
        (client/(model+".java")).write_text("\n".join(lines),"utf8")
        print(self.name, len(self.boxes), "cubos,",len(self.parts),"grupos,",len(uv),"regioes UV")


def harness(m, radius, drop=0):
    # O mesmo assento para as cinco formas, com correias na largura de cada dorso.
    b,p = m.box,m.pair
    b("saddle","cloth",0,-5.65,0,8,.74,6.8)
    b("saddle","hide",0,-6.14,0,5.65,.65,5.63)
    b("saddle","hide",0,-6.54,0,4.68,.31,4.78)
    for z in (-2.35,2.35):
        b("saddle","hide",0,-6.61,z,5.1,.87,.95)
        p("saddle","brass",2.37,-6.65,z,.46,.84,1.02)
    p("saddle","hide",(radius+3)/2,-5.57+drop*.5,0,radius-2.76,.57,1.66,0,0,drop*11)
    # A concha deixa o centro da espiral livre. A correia termina com o fecho no aro.
    buckle = -3.42 if m.name=="nautilarca" else -1.03
    strap = 3.42 if m.name=="nautilarca" else 8.72
    p("saddle","hide",radius,-5.61+(strap+drop)*.5,0,.58,strap-drop,1.65)
    p("saddle","brass",radius+.32,buckle,0,.45,2.03,2.24)
    p("saddle","cloth",radius+.58,buckle,0,.15,1.1,1.2)
    p("saddle","brass",radius+.66,buckle,-.4,.21,.43,1.19)
    p("armor","metal",radius*.69,-5.28+drop*.5,1.27,radius*.67,1.28,8.5,0,0,6+drop*10)
    for i in range(3):
        p("armor","metal",radius+.13+i*.066,-2.75+.35*i+drop,-2.3+3.09*i,1.3,5.45-.5*i,3.34,9,0,-6)
    p("armor","brass",radius+.87,-2.1+drop,1.12,.47,.67,8.73, -6)


def eyes(m,x,y,z,size,tilt=0):
    p=m.pair
    p("head","ink",x,y,z,.75,size*1.21,size*1.46,tilt)
    p("head","back",x-.14,y-.61*size,z+.12,1.44,.76,1.95*size,tilt+4)
    # As peças abaixo têm origem na altura da íris para o piscar.
    p("iris","glow",x+.388,0,z-.09,.18,size*.88,size*1.16,tilt)
    p("iris","ink",x+.505,0,z-.25,.12,size*.75,size*.49)
    p("iris","bone",x+.59,-size*.25,z-.25-size*.21,.13,size*.27,size*.28)


def flippers(m,span,depth):
    # Metacarpo grosso e bordo de fuga progressivamente mais fino.
    for s,part in ((-1,"finR"),(1,"finL")):
        def blade(mat,t,z,w,h,d,angle):
            m.box(part,mat,s*t*span,.09*t,z,w*span,h,d*depth,0,-s*angle)
        blade("skin",.17,0,.48,2.49,1,6)
        blade("fin",.45,.42,.37,1.96,.94,14)
        blade("skin",.67,1.1,.31,1.57,.69,22)
        blade("fin",.84,2.09,.23,1.15,.47,30)
        blade("belly",.945,2.86,.16,.83,.28,34)
        blade("back",.41,-depth*.31,.45,2.07,.22,13)


def crescent(m, shark):
    b=m.box
    for s in (-1,1):
        # O lobo maior é ventral no réptil e dorsal no tubarão.
        span = (11.4 if s<0 else 7.6) if shark else (5.2 if s<0 else 8.4)
        for t,z,w,h,d,angle,mat in [
            (.16,.55,2.51,.47,5.65,21,"skin"),(.47,1.86,2.01,.41,4.41,29,"fin"),
            (.72,3.53,1.52,.32,2.93,36,"fin"),(.94,5.23,1.08,.26,1.67,44,"belly" if shark else "scute")]:
            b("fluke",mat,0,s*t*span,z*span/9,w,h*span,d,s*angle)


def mosasaur():
    m=Model("mosassauro")
    b,p=m.box,m.pair
    b("body","flank",0,-.24,.5,12.7,10.45,32.6)
    b("body","belly",0,3.88,0,10.23,3.34,31.3)
    b("body","back",0,-4.63,.5,9.35,2.02,31.4)
    b("body","flank",0,-.25,16.2,10.43,9.3,8.7,-3)
    b("body","flank",0,-.5,-15.3,11.18,9.13,7.65,6)
    p("body","scute",5.9,-3.7,0,1.15,1.55,29.84,0,0,-29)
    for z in (-15,-12.5,-10,-7.35,-4.85,4.9,7.4,9.95,12.5,15,17.5):
        p("body","fin",3.51,-5.53 if -14<z<15.5 else -4.69,z,1.85,1.73,2.57,-27,0,16)
        p("body","scute",3.87,-6.2 if -14<z<15.5 else -5.29,z+.75,1.07,1.72,1.43,-42,0,19)
    # Face achatada, placas da nuca e arcada superior em degraus.
    b("head","skull",0,-1.37,-14.68,11.85,7.16,8.87)
    b("head","back",0,-4.2,-15.13,8.92,2.5,7.07,7)
    b("head","skin",0,-1.36,-20.4,9.81,5.31,7.89,6)
    b("head","skin",0,-.89,-25.23,8.21,4.34,5.63,3)
    b("head","back",0,-.91,-28,7.06,3.58,2.52)
    b("head","mouth",0,1.18,-20.54,9.12,1.02,8.79)
    b("head","mouth",0,1.15,-26.4,7.63,.87,4.39)
    p("head","scute",2.28,-2.86,-26.24,2.31,1.24,3.49,8)
    p("head","ink",2.32,-3.47,-26.49,1.08,.28,1.42,8)
    p("head","back",5.46,-1.62,-13.55,2.17,5.7,4.68,21,11,4)
    p("head","scute",5.93,-4.29,-15.86,2.06,1.45,6.45,21,7,8)
    p("head","scute",6.13,-4.57,-12.42,1.51,1.79,4.64,33,12,9)
    p("head","bone",6.59,-6.06,-10.73,1.03,1.13,2.94,38,12)
    eyes(m,6.02,-2.06,-17.24,1.57,14)
    # Têmporas largas, placa jugal e uma linha de escamas sob o olho.
    p("head","flank",5.37,.13,-14.09,2.58,4.23,6.31,-13,9)
    p("head","belly",5.67,1.21,-15.42,1.53,1.66,6.62,6,12)
    p("body","flank",5.38,.38,-11.73,3.13,8.92,11.07,-5,7,8)
    for j in range(3):
        p("body","scute",6.62-j*.37,-2.67,-12.21+j*3.43,1.38,2.57,3.6,-15,8,14)
    b("head","back",0,-2.11,-28.17,4.52,1.7,2.69,6)
    p("head","fang",2.84,1.96,-27.75,.87,2.04,.87,8,0,-6)
    p("jaw","belly",3.85,1.94,-4.6,2.14,2,8.48,-9)
    # Pivô da mandíbula em (0,1.67,-14.1).
    b("jaw","belly",0,1.38,-3.65,10.29,3.1,8.61,-3)
    b("jaw","belly",0,1.15,-10.55,8.2,2.56,6.45)
    b("jaw","belly",0,1.02,-13.67,6.92,2.26,1.69)
    b("jaw","mouth",0,-.15,-4.15,9.75,.73,8.29)
    b("jaw","mouth",0,-.22,-10.84,7.89,.61,6.49)
    for i in range(9):
        x = 4.85 if i<2 else 4.46 if i<6 else 3.74
        z = -16.65-i*1.42
        length = (1.65,1.28,1.92,1.29,1.07,1.46,1.02,1.75,1.15)[i]
        p("head","fang",x,1.37+length*.19,z,.76,length,.83,11,0,-7)
        p("jaw","fang",x-.57,-.61,z+13.83,.68,1.42,.67,-8)
    p("head","fang",1.89,1.39,-28.42,.86,1.58,.76,6)
    p("jaw","fang",1.12,-.53,-13.85,.72,1.38,.66,-7)
    b("tail","tail",0,.08,5.7,8.78,8.18,13.62)
    b("tail","back",0,-3.61,5.19,5.33,2.13,12.1,-6)
    b("tip","tail",0,.3,3.98,5.92,6.35,10.01,-5)
    b("tip","fin",0,.7,8.25,3.95,5.02,5.95,-4)
    for part,z,y in (("tail",1,-4.4),("tail",4,-4.19),("tail",7,-3.96),("tail",10,-3.67),("tip",1,-2.97),("tip",4,-2.82)):
        b(part,"scute",0,y,z,1.71,1.84,3.25,-23)
    crescent(m,False)
    flippers(m,11,5.45)
    harness(m,6.43)
    return m


def shark():
    m=Model("rasgamar")
    b,p=m.box,m.pair
    b("body","flank",0,-.02,-1.4,14.24,11.37,19.8)
    b("body","belly",0,3.68,-2.02,12.13,3.78,18.96)
    b("body","back",0,-4.57,-1,11.96,2.54,19)
    b("body","tail",0,.08,8.96,11.57,8.96,8.2,-2)
    # Dorsal separada da sela e nadadeiras pélvicas.
    b("dorsal","back",0,-1.19,1,3.08,4.35,7.45,-14)
    b("dorsal","fin",0,-4.36,1.92,2.56,5.16,6.22,-28)
    b("dorsal","fin",0,-7.84,3.46,1.79,4.62,3.8,-34)
    b("dorsal","belly",0,-10.16,4.88,1.13,2.39,1.81,-45)
    p("body","fin",5.49,3.83,9.41,2.25,1.39,5.47,15,24,24)
    for i in range(5):
        p("body","ink",7.19,-.45-i*.15,-9.45+i*1.29,.41,5.36-.48*i,.66,-16)
        p("body","accent",7.33,-.48-i*.15,-9.21+i*1.29,.25,4.04-.4*i,.26,-16)
    b("head","skull",0,-1.64,-13.06,13.44,7.01,7.72,6)
    b("head","back",0,-4.04,-13.12,10.54,2.67,8.39,11)
    b("head","nose",0,-1.32,-17.94,12.04,5.16,6.95,11)
    b("head","nose",0,-.91,-21.47,9.83,3.85,4.98,9)
    b("head","nose",0,-.65,-23.99,6.52,2.69,2.77,7)
    p("head","ink",3.87,.25,-23.68,1.47,.63,.86,0,21)
    p("head","belly",6.41,1.49,-13.13,1.4,3.59,5.67,12,-5,-12)
    p("head","back",6.49,-2.54,-14.95,1.88,1.89,5.24,18)
    eyes(m,6.91,-1.27,-15.31,1.44,15)
    p("body","flank",5.63,.46,2.53,3.42,8.29,11.64,-4,-7,5)
    p("body","belly",5.2,3.87,1.82,2.91,2.54,12.31,-4,-5,9)
    p("head","nose",5.74,-.24,-16.32,2.16,3.92,5.44,7,12)
    p("head","mouth",5.54,1.84,-15.85,1.63,1.21,7.26,5,7,7)
    p("head","fang",3.52,2.15,-21.99,1.33,1.89,1.12,13)
    p("head","fang",3.52,3.25,-21.72,.65,.95,.78,18)
    p("jaw","belly",4.88,2.17,-5.83,2.74,2.71,6.49,-11,10)
    b("head","mouth",0,1.13,-16.39,11.85,1.42,9.03)
    b("head","mouth",0,1.07,-21.55,9.04,.94,2.91)
    b("jaw","belly",0,1.64,-3.51,12.26,3.47,8.62,1)
    b("jaw","belly",0,1.39,-8.54,10.29,2.94,4.22,-6)
    b("jaw","belly",0,1.07,-10.74,7.6,2.43,2.22,-9)
    b("jaw","mouth",0,-.16,-3.78,11.83,.83,7.87)
    b("jaw","mouth",0,-.19,-8.99,9.74,.73,4.33)
    for i in range(6):
        z=-14.34-i*1.43
        x=5.89 if i<4 else 5.27 if i==4 else 4.34
        p("head","fang",x,1.66,z,1.03,1.36,1.16,12)
        p("head","fang",x,2.72,z+.19,.62,1.32,.59,12)
        p("jaw","fang",x-.56,-.63,z+10.63,.87,1.63,.94,-9)
    for x in (.78,2.45):
        p("head","fang",x,1.86,-22.38,1.22,1.65,.93,9)
        p("jaw","fang",x+.52,-.71,-10.80,.79,1.85,.74)
    b("tail","tail",0,.04,3.37,8.42,7.81,9.01)
    b("tail","fin",0,-4.45,5.68,1.61,3.43,3.97,-26)
    b("tail","belly",0,4.16,5.73,1.64,2.76,3.12,24)
    b("tip","tail",0,0,3.1,5.56,5.47,8.36)
    p("tip","fin",2.78,.13,4.19,1.63,.98,5.57,0,9)
    crescent(m,True)
    flippers(m,12.5,6.27)
    harness(m,7.02)
    return m


def whale():
    m=Model("cacharonte")
    b,p=m.box,m.pair
    b("body","flank",0,-.11,.5,17.41,10.97,34.4)
    b("body","belly",0,4.2,.9,15.13,3.98,34.03)
    b("body","back",0,-4.63,1.63,13.71,2,29.31)
    b("body","tail",0,.05,19.74,14.48,9.69,12.01,-4)
    b("body","back",0,-4.88,16.64,4.16,2.79,6.39,-18)
    b("body","skin",0,-5.74,17.91,2.74,1.82,3.41,-21)
    b("body","skin",0,-3.96,-13.61,15.61,3.66,6.79,4)
    # Perfil baixo, espiráculo deslocado e comissura baixa.
    b("head","skull",0,-.91,-17.64,18.02,10.04,17.88,1)
    b("head","back",0,-5.56,-17.07,15.35,1.66,16.43,1)
    b("head","skin",0,-.96,-26.56,16.3,8.01,3.87,3)
    b("head","skin",0,-4.79,-25.36,14.73,2.32,4.36,19)
    b("head","fin",0,-.87,-28.37,13.74,6.21,1.84)
    b("head","back",-3.71,-6.30,-22.17,3.86,.85,4.61,3,12)
    b("head","ink",-3.83,-6.79,-22.17,1.9,.3,3.27,3,12)
    p("head","back",8.98,.44,-12.69,1.16,4.08,5.99,9)
    eyes(m,9.47,.58,-13.12,1.42,8)
    # Frente baixa, sopro assimétrico e prega limpa na base da mandíbula.
    b("head","skin",0,-1.78,-28.66,12.33,5.37,2.61,2)
    b("head","back",0,-4.51,-27.61,12.28,1.55,3.42,13)
    b("head","skin",-3.55,-6.11,-21.67,4.78,.84,6.22,5,12)
    p("head","skin",8.25,1.25,-20.25,1.77,4.11,10.17,-6)
    p("head","belly",7.41,3.16,-19.61,1.81,1.39,11.87,3,4)
    p("body","flank",7.6,-.31,-5.43,2.39,8.31,16.24,-4)
    for j in range(3):
        p("jaw","belly",5.63-j*.37,2.05+j*.39,-6.21,1.46,1.12,9.97,-6,5)

    b("head","mouth",0,3.83,-18.63,15.76,1.34,15.86)
    b("head","mouth",0,2.98,-26.47,12.61,1.15,3.01)
    b("jaw","belly",0,1.37,-5.15,14.97,3.14,11.79,-2)
    b("jaw","belly",0,.94,-13.1,11.99,2.71,6.91,-7)
    b("jaw","belly",0,.56,-16.88,8.63,2.38,2.69,-7)
    b("jaw","mouth",0,-.13,-5.56,14.52,.81,11.03)
    b("jaw","mouth",0,-.45,-13.52,11.32,.83,6.07,-6)
    for i in range(8):
        x=7.43 if i<5 else 5.91
        p("jaw","fang",x+.15,-.58-.07*i,-3.45-i*1.75,1.23,2.44+.36*(i%3),1.18,-9,0,11)
    b("tail","tail",0,.19,6.63,11.93,8.1,15.64,-4)
    for i in range(3):
        b("tail","fin",0,-3.93+i*.11,1.46+i*4.66,2.29,2.31-i*.37,3.05,-21)
    b("tip","tail",0,.19,2.98,8.71,6.34,8.09)
    b("tip","fin",0,.18,6.53,5.77,4.82,5.98)
    p("fluke","skin",3.99,0,.43,8.74,2.89,7.33,0,-14,3)
    p("fluke","fin",8.23,.33,1.46,6.62,2.31,6.55,0,-28,1)
    p("fluke","skin",11.64,.2,3.51,4.78,1.69,4.2,0,-40,-7)
    p("fluke","belly",13.86,-.14,5.36,2.83,1.12,2.29,0,-43,-7)
    flippers(m,12.5,6.44)
    harness(m,8.79)
    return m


def squid():
    m=Model("aracnolula")
    b,p=m.box,m.pair
    # Manto coniforme, abas em losango e colar chitinizado.
    b("body","flank",0,-.22,1.09,14.57,10.59,13.32)
    b("body","back",0,-4.86,1.34,11.5,1.55,11.61)
    b("body","back",0,-.46,-4.96,15.42,11.02,3.57,5)
    p("body","scute",6.95,-3.8,-5.16,2.34,2.51,4.23,11,0,31)
    b("mantle","tail",0,-.13,4.61,12.37,9.22,10.56,3)
    b("mantle","skin",0,-.27,10.85,9.76,7.4,6.37,1)
    b("mantle","back",0,-.46,15.14,6.69,5.1,4.64)
    b("mantle","scute",0,-.49,17.48,3.41,2.92,3.08)
    for s,part in ((-1,"finR"),(1,"finL")):
        b(part,"skin",s*2.62,0,4.65,6.99,2.1,12.33,0,21*s)
        b(part,"belly",s*6.08,-.13,6.08,4.2,1.48,9.52,0,23*s)
        b(part,"scute",s*7.83,-.25,8.84,3.45,.93,4.72,0,30*s)
    b("head","skull",0,-.31,-8.17,13.29,8.88,7.19)
    b("head","back",0,-.64,-11.14,11.31,6.41,4.4)
    b("head","back",0,-4.12,-8.95,9.85,2.19,6.35,11)
    p("head","back",5.65,-2.73,-10.07,3.45,2.71,5.37,12,14,19)
    eyes(m,6.67,-.6,-9.72,3.68,12)
    for x,y,z,size in ((2.12,-1.18,-13.26,2.55),(4.85,-2.22,-13.19,1.38),(3.87,.72,-13.18,1.13)):
        p("head","ink",x,y,z,size*1.28,size*1.29,.85)
        p("ocelli","glow",x,y,z-.41,size,size,.42)
        p("ocelli","ink",x,y,z-.68,size*.54,size*.62,.21)
        p("ocelli","bone",x-.21*size,y-.21*size,z-.84,.26*size,.26*size,.15)
    # Quelíceras curvadas para dentro.
    p("fangs","skin",1.88,.5,-.72,2.53,2.85,2.76,-14,-15)
    p("fangs","bone",2.34,1.96,-1.66,1.2,2.69,1.26,-32,0,12)
    p("fangs","fang",1.63,3.12,-1.9,.91,1.89,.87,13,0,48)
    b("fangs","ink",0,.87,-.4,4.21,2.94,2.67,-21)
    b("fangs","fin",0,2.26,-1.17,2.58,2.39,2.19,-36)
    b("fangs","bone",0,3.17,-2.02,1.11,1.45,1.31,-24)
    p("head","flank",4.34,2.71,-10.82,3.94,4.51,4.39,-21,14,12)
    b("mantle","back",0,-3.82,8.14,7.46,1.85,8.85,7)
    # Oito braços reutilizam estas quatro seções com poses independentes.
    b("coxa","back",0,0,-2.31,3.29,3.08,5.65)
    b("coxa","scute",0,0,-4.72,3.4,3.21,1.24)
    b("thigh","arm",0,0,-3.52,2.82,2.76,8.36)
    b("thigh","back",0,-.18,-7.14,3.07,3.2,2.81,19)
    b("thigh","scute",0,-1.38,-7.47,1.69,2.32,1.67,25)
    b("shin","arm",0,0,-4.26,2.13,2.15,9.69)
    for i in range(4):
        b("shin","cup",0,1.12,-1.32-1.95*i,1.46,.66,1.54)
    b("wrist","skin",0,0,-2.54,1.46,1.58,5.99)
    b("wrist","scute",0,-.04,-4.82,1.6,1.61,1.19)
    b("hook","fin",0,0,-1.51,1.16,1.21,3.94)
    b("hook","bone",0,-.28,-3.84,.8,.93,2.21,-23)
    b("coxa","arm",0,.19,-1.73,3.62,3.51,3.32)
    b("thigh","arm",0,.24,-4.74,3.06,2.87,3.74)
    b("shin","scute",0,-.28,-.39,2.48,2.43,1.74)
    b("wrist","arm",0,0,-.72,1.82,1.92,2.62)
    for j in range(3):
        b("wrist","cup",0,.82,-.91-j*1.63,1.23,.47,1.19)
    b("hook","bone",0,-1.04,-5.14,.63,.69,1.64,-39)
    # Duas hastes flexíveis de captura, com ventosas na ponta alargada.
    b("stalk","arm",0,0,-2.94,1.37,1.52,6.79)
    b("club","belly",0,0,-2.56,2.07,1.67,6.08)
    b("club","scute",0,-.23,-5.35,1.54,1.12,2.48,-14)
    for i in range(3):
        b("club","cup",0,.92,-1.03-1.54*i,1.62,.41,1.45)
    harness(m,7.38)
    return m


def nautilus():
    m=Model("nautilarca")
    b,p=m.box,m.pair
    # Volume central e costelas tangentes à elipse. O assento fica na parte plana.
    b("body","fin",0,3.42,-1.41,12.58,8.69,16.6)
    b("body","rust",0,1.67,2.68,14.03,13.46,16.89)
    b("body","porcelain",0,-4.58,1.75,12.37,2.12,9.76)
    for i in range(18):
        a = i*pi/9
        y,z = 1.83+6.48*sin(a), 2.65+8.42*cos(a)
        angle = -atan2(8.42*sin(a),6.48*cos(a))*180/pi
        mat = ("rust","rib","porcelain","porcelain","rust","porcelain")[i%6]
        b("body",mat,0,y,z,14.38+(i%3)*.06,3.65,4.65,angle)
        p("body",mat,6.96,y,z,1.54,3.78,3.73,angle)
    # As faces da espiral ficam salientes em relação à cinta da concha.
    b("body","spiral",0,1.6,2.62,15.74,12.51,14.41)
    # Câmaras de cobre com junções em verdete. O centro da espira permanece livre.
    for j in range(12):
        a=2*pi*j/12
        y,z=1.65+5.89*sin(a),2.62+7.03*cos(a)
        angle=-atan2(7.03*sin(a),5.89*cos(a))*180/pi
        p("body","rib" if j%3 else "rust",7.76,y,z,.73,1.15,2.16,angle)
    p("body","rust",5.97,1.44,9.06,3.12,8.11,6.18,13,0,8)
    b("body","porcelain",0,-1.68,10.35,11.22,6.44,4.91,18)
    b("body","porcelain",0,-1.35,-6.72,14.5,5.64,4.66,22)
    p("body","rib",6.17,2.47,-6.39,2.39,9.21,3.06,12,0,7)
    b("head","skin",0,.02,-2.21,12.72,7.13,7.92)
    b("head","skull",0,-2.05,-4.16,13.22,4.38,6.13,-7)
    b("head","back",0,-3.62,-3.35,10.52,2.69,6.81,9)
    b("head","scute",0,-3.54,-7.03,8.47,1.36,2.57,14)
    p("head","scute",4.82,-3.28,-6.04,2.07,1.76,3.25,0,20,14)
    eyes(m,6.81,-.26,-5.39,2.47,9)
    b("head","fin",0,3.55,-3.08,4.72,3.23,6.33,13)
    b("head","ink",0,4.24,-6.21,3.21,1.86,.49,13)
    b("tendril","skin",0,0,-2.17,1.49,1.64,5.15)
    b("curl","scute",0,0,-1.91,1.17,1.19,4.51)
    b("curl","fin",0,0,-3.61,1.23,1.31,.88)
    b("finger","bone",0,0,-1.25,.88,.91,3.01)
    b("finger","accent",0,-.36,-2.98,.63,.68,1.54,-28)
    b("tendril","belly",0,.61,-1.5,1.19,.68,3.94)
    b("curl","skin",0,.23,-2.18,1.33,1.17,2.97)
    b("finger","accent",0,-.99,-4.23,.52,.64,1.7,-27)
    harness(m,7.93,.05)
    return m


if __name__ == "__main__":
    for build in (mosasaur,whale,squid,shark,nautilus):
        build().save()
