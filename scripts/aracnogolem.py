"""Geometria, articulações e atlas originais do Aracnogolem. Execute com Python 3."""
from golem_art import assets,client,layout,source,png,texture,metals

# X lateral, Y para baixo e -Z para a frente. As unidades correspondem a um pixel do modelo.
parts={}
def box(node,finish,x,y,z,w,h,d):
    parts.setdefault(node,[]).append((finish,x,y,z,w,h,d))
def mid(node,finish,y,z,w,h,d):
    box(node,finish,-w/2,y,z,w,h,d)
def pair(node,finish,x,y,z,w,h,d):
    for xx in (x,-x-w):
        box(node,finish,xx,y,z,w,h,d)

# Tórax. Os encaixes das oito patas terminam sob as longarinas laterais.
mid("chassis","basalt",-11.8,-6.4,12,8,13)
mid("chassis","ash",-10.4,-5,14,6,10)
mid("chassis","steel",-6.3,-5.82,11,3,11)
mid("chassis","trim",-4.15,-4,9,1,8)
mid("chassis","strap",-12.43,-4.55,11,2,9)
pair("chassis","brass",5.11,-12.81,-5.7,2,3,11)
for j in range(4):
    pair("chassis","gear",5.44,-10.34,-5.97+j*3.28,2,4,3)
    pair("chassis","vine",6.37,-7.13,-5.13+j*3.2,1,2,2)

# Assento rebaixado, arções de bronze e estribos. A peça sai ao desequipar a sela.
mid("saddle","red",-13,-5.16,12,1,11)
mid("saddle","leather",-13.44,-4.5,10,1,9)
mid("saddle","red",-13.68,-3.2,8,1,7)
mid("saddle","brass",-14.3,-5.47,10,2,2)
mid("saddle","leather",-15.22,3.84,11,3,2)
mid("saddle","trim",-15.75,3.72,9,1,2)
for j in (0,1):
    pair("saddle","brass",4.27,-14.58,-5.34+9*j,2,2,2)
pair("saddle","red",5.71,-13.52,-3.72,1,6,8)
pair("saddle","strap",6.64,-13.18,-1.23,1,7,3)
pair("saddle","gear",6.89,-12.83,-1.43,1,3,3)
pair("saddle","trim",6.84,-6.9,-1.8,1,1,4)
mid("bare","carving",-12.87,-4.6,10,1,9)
mid("bare","brass",-13.13,-2.68,5,1,5)

# Máscara de ferro. Uma lente azul e duas lentes laranja de cada lado.
mid("skull","ash",-4.48,-4.66,14,9,9)
mid("skull","basalt",-3.16,-5.18,15,7,4)
mid("skull","steel",-5.38,-4.23,13,2,8)
mid("skull","ridge",-6.25,-2.83,7,1,7)
mid("skull","trim",-4.21,-5.6,15,2,2)
pair("skull","steel",6.52,-3.74,-4.63,2,6,8)
pair("skull","ash",7.22,-2.89,-3.62,2,5,6)
pair("skull","gear",7.51,-2.67,-3.04,2,4,4)
pair("skull","trim",5.35,2.3,-5.32,3,2,6)
pair("skull","vine",6.05,1.23,-5.54,2,3,2)
mid("skull","brass",-3.27,-5.82,6,6,2)
mid("skull","basalt",-2.8,-5.93,5,5,1)
mid("skull","steel",1.93,-5.77,4,2,2)
mid("skull","trim",2.34,-6.3,2,2,2)
mid("lens","lens",-2.28,-6.045,4,4,1)
mid("focus","pupil",-1.74,-6.16,1,3,1)
# Uma peça local reutilizada nas quatro órbitas. As fixações ficam na máscara rígida.
mid("amber","ember",-1,-5.59,2,2,1)
mid("amberFocus","slit",-.5,-5.665,1,1,1)
box("skull","basalt",-.98,-5.72,-4.42,2,2,2)
box("skull","brass",-.53,-5.44,-4.58,1,1,1)
# Rachadura reparada com grapas e um ramo de papoulas na têmpora.
for i in range(3):
    box("skull","vine",-6.46+i,-5.57,-4.45+i,2,1,2)
box("skull","petal",-6.56,-6.37,-2.89,3,1,3)
box("skull","gold",-5.61,-6.85,-1.9,1,1,1)
box("skull","vine",-7.16,-4.86,-4.67,2,4,1)
box("skull","steel",2.67,-5.18,-5.47,4,2,3)

# Boca e quelíceras. Cada metade tem seu próprio pivô na lateral da cabeça.
mid("jaw","basalt",0,-4.77,10,3,5)
mid("jaw","trim",1.68,-5.01,8,2,3)
mid("maw","heat",.07,-4.96,7,1,1)
for x in (-3.5,-1.5,.5,2.5):
    box("jaw","tip",x,-.59,-5.13,1,2,1)
for s,part in [(-1,"claw_r"),(1,"claw_l")]:
    def claw(t,x,y,z,w,h,d): box(part,t,x if s>0 else -x-w,y,z,w,h,d)
    claw("gear",-1.55,-1.95,-2.28,4,4,5)
    claw("steel",-.64,-.65,-5.92,3,4,6)
    claw("ash",-.8,.16,-6.74,3,3,2)
    claw("brass",-.9,-.54,-4.83,4,2,2)
    claw("steel",-1.62,1.1,-7.85,3,3,2)
    claw("edge",-2.66,1.92,-8.36,2,2,2)
    claw("tip",-4.28,2.17,-8.56,2,1,1)
pair("skull","edge",2.86,2.1,-6,1,3,2)
pair("skull","tip",2.86,4.75,-6.05,1,1,1)

# Câmara de fundição no abdômen. A grelha recobre fendas incandescentes.
mid("hull","basalt",-5.65,-6.66,15,11,14)
mid("hull","ash",-4.48,-5.38,17,9,12)
mid("hull","steel",-6.56,-5.86,13,4,12)
mid("hull","ridge",-7.32,-4.25,9,2,9)
mid("hull","brass",-7.66,-4.41,3,2,10)
mid("hull","trim",3.88,-4.18,13,2,10)
mid("hull","basalt",4.82,-3.23,10,2,8)
mid("hull","steel",-3.81,6.78,12,8,2)
mid("hull","gear",-3.28,7.68,8,7,2)
mid("hull","basalt",-2.24,8.76,5,5,1)
mid("hot","lens",-1.81,8.9,4,4,1)
mid("hull","ridge",4.15,5.7,8,2,4)
for j in range(3):
    z=-5.85+4.24*j
    pair("hull","steel",6.6,-5.34-.2*j,z,3,5,4)
    pair("hull","brass",7.44,-1.74-.2*j,z-.12,2,2,4)
    pair("hot","heat",8.04,.22,z+.38,1,3,3)
    pair("hull","ash",8.28,0,z-.23,1,4,1)
    pair("hull","trim",7.65,3.05,z-.14,2,2,4)
pair("hull","vine",8.55,-4.45,3.62,2,4,2)
pair("hull","petal",9.47,-3.68,2.33,1,3,3)

# Espinhos com encaixe de latão e cinco degraus. Eixo local em -Y.
mid("spine","gear",-1.15,-2.51,5,2,5)
mid("spine","brass",-2.29,-2,4,2,4)
mid("spine","edge",-5.13,-1.5,3,3,3)
mid("spine","steel",-7.04,-1,2,2,2)
mid("spine","tip",-9.04,-.5,1,2,1)
# Osso proximal e tíbia. O eixo +X acompanha o comprimento fornecido pela IK.
box("upper","basalt",0,-1.5,-1.5,8,3,3)
box("upper","brass",.58,-1.78,-1.96,2,4,4)
box("upper","steel",2.08,-2.19,-1.95,5,4,4)
box("upper","trim",4.53,-2.53,-2.45,2,5,5)
box("knee","basalt",-2.26,-2.27,-2.25,5,5,5)
box("knee","steel",-2.41,-3.13,-2.41,5,4,5)
mid("knee","trim",-3.37,-1.6,4,1,4)
mid("knee","gear",-1.88,-2.75,4,4,1)
box("shin","basalt",0,-1.31,-1.5,12,3,3)
box("shin","steel",1.03,-1.85,-1.92,6,4,4)
box("shin","brass",.81,-1.98,-2.07,2,4,4)
box("shin","ridge",5.55,-2.26,-1.95,2,4,4)
box("shin","edge",7.27,-1.56,-1.5,3,3,3)
box("shin","brass",10.32,-1.39,-1.43,1,3,3)
box("toe","ash",0,-1,-1,1,2,2)
box("toe","tip",.98,-.5,-.5,1,1,1)
# Placas adicionais aplicadas somente ao equipar a armadura de aranha.
mid("guard","metal",-3.77,-3.01,6,3,6)
mid("guard","brass",-3.98,-1.92,4,1,4)
pair("helmet","metal",2.5,-5.89,-5.28,5,2,6)
pair("helmet","metal",7.65,-3.64,-4.74,2,6,7)
pair("carapace","metal",4.5,-6.91,-5.52,4,3,12)
pair("carapace","metal",8.84,-4.98,-5.64,2,4,12)

# Posição e inclinação de cada ponta no espaço da peça.
dorsal=[(0,-7.24,1.25,-24,0,1.2)]
brow=[]
for s in (-1,1):
    dorsal += [(s*4.75,-6,-2.48,-20,s*19,.86),(s*5.3,-5.4,3.54,-38,s*26,1.08),
               (s*8.45,-3.65,.23,-18,s*54,.83),(s*7.2,-2.48,5.81,-52,s*55,.71)]
    brow.append((s*6.22,-4.3,.94,-37,s*34,.81))

# Ferro antigo, metal escurecido, bronze, musgo e esmalte vermelho.
palette={
 '0':'0c121d','1':'172230','2':'2e3b48','3':'303f50','4':'445967','5':'617886','6':'849dad','7':'b3c3c6','8':'dfede9',
 'b':'503224','o':'846036','g':'bd904f','h':'efca79','i':'fff2ba',
 'x':'2d111f','r':'771e2b','s':'b63733','v':'ef5440','f':'ff862f','p':'ffd891',
 'k':'113033','j':'235940','l':'4d8850','m':'8dae4b','n':'cbcf64',
 'z':'072936','a':'006175','c':'00bec5','t':'26fff3','u':'e8ffff',
 'w':'f52c15','q':'ff5816','d':'3b2722','e':'87472f','y':'bb6c3d'
}
def paint(material,finish,face,x,y,w,h):
    edge=x in (0,w-1)
    corner=edge and y in (0,h-1)
    upper=face=="top"
    light=upper or y==0
    seed=(23*x+37*y+13*x*y+17*w+3*h)%43
    if finish=="lens":
        if face in ("front","back"):
            return ["zccz","cttc","cttc","zaaz"][y][x]
        return "a"
    if finish=="pupil": return "u" if y==0 and face=="front" else "z"
    if finish=="ember": return ("f" if y==0 else "q") if face=="front" else "o"
    if finish=="slit": return "x"
    if finish=="heat": return "p" if y==0 and x%2 else "q" if y<h-1 else "w"
    if finish=="tip": return "8" if light or x==0 else "6"
    if finish=="gold": return "i" if light else "g"
    if finish=="petal": return "v" if light and seed%2 else "s" if seed%3 else "r"
    if finish=="vine": return ("nlmm" if light else "jllm")[seed%4]
    if finish in ("strap","leather","red"):
        if corner:return "g" if finish=="red" else "b"
        if finish=="strap":return "e" if x==1 else "d"
        if finish=="leather":return "y" if light else "e" if seed%3 else "b"
        return "h" if edge and y%3==1 else "v" if light else "r" if edge else "s"
    if finish=="carving":return "a" if abs(w//2-x)+abs(h//2-y)==3 else "2"
    if finish=="gear" and min(w,h)>=3:
        if corner: return "1"
        if edge or y in (0,h-1): return "h" if y==0 else "o" if y==h-1 else "g"
        if x in (w//2,(w-1)//2) and y in (h//2,(h-1)//2):return "6"
        return "2"
    if finish in ("brass","gear"):
        if corner: return "b"
        if light: return "i" if seed%4==0 else "h"
        return "o" if edge or y==h-1 else "g"
    if finish=="trim":
        if corner: return "2"
        if x%4==1 and y==0:return "h"
        return "g" if light else "b" if y==h-1 else "o"
    if finish in ("ash","basalt"):
        tone=1 if finish=="basalt" else 2
        if corner:return "0"
        if light:return str(tone+1+int(upper))
        if edge or y==h-1:return str(tone-1)
        if h>5 and y%4==0:return "0"
        return str(tone+int(seed%7==0))
    if min(w,h)>=5 and x in (1,w-2) and y in (1,h-2):return "h" if y==1 else "o"
    if corner: shade=3
    elif y==0:shade=7
    elif y==h-1:shade=3
    elif edge:shade=6 if x==0 else 4
    else:
        shade=5+int(upper or y<h/3)+int((x+y)%11 in (1,2))-int(seed<4)
        if w>=8 and h>=4 and x==w//2 and seed%3!=0:shade-=2
    if finish=="edge":shade-=1
    if finish=="ridge":shade+=int(y==1)
    if finish=="steel" and w>=6 and h>=4 and x<3 and y>=h-2 and seed%2: return "l" if seed%3 else "j"
    return str(max(1,min(7,shade)))

def colors(material):
    return dict(palette,**dict(zip("ABCDEFGH",metals[material].split()[:8])))
def finish(material,kind,face,x,y,w,h):
    k=paint(material,kind,face,x,y,w,h)
    if kind=="metal" and k.isdigit(): return "ABCDEFGH"[min(int(k),7)]
    return k

# Escudos das juntas, canais do respirador e rebites da caixa traseira.
for j in range(3):
    pair("hull","basalt",8.95,-3.27+j*1.42,-3.34,1,1,6)
    pair("hull","trim",9.34,-3.4+j*1.42,-3.45,1,1,5)
    pair("skull","basalt",8.87,-2.62+j*1.53,-2.9,1,1,4)
for z in (-4.43,3.54):
    pair("hull","brass",8.73,-4.12,z,1,2,2)
    pair("hull","gear",9.01,-3.91,z+.41,1,1,1)
box("upper","basalt",2.53,-2.63,-1.3,2,1,3)
box("shin","trim",3.05,-2.26,-1.25,3,1,3)
mid("knee","brass",-.92,-3.03,2,2,1)
mid("knee","basalt",-.58,-3.27,1,1,1)
# Bielas externas e encaixes do arnês. Manter os comprimentos 8/12/2 da IK.
box("shin","basalt",2.04,-1.01,1.77,7,2,1)
box("shin","brass",3.11,-.61,2.44,5,1,1)
box("upper","ridge",1.34,-2.34,-1.1,5,1,2)
box("knee","brass",-1.42,-1.36,2.22,3,3,1)
box("knee","gear",-.86,-.71,2.81,2,2,1)
pair("hull","basalt",6.25,-5.51,-2.1,3,10,8)
pair("hull","trim",6.47,-5.87,-1.32,3,2,9)
for z in (-1.16,1.08,3.32):
    pair("hull","brass",7.58,-3.86,z,1,5,1)
pair("chassis","steel",6.63,-10.82,-4.92,2,5,9)
pair("chassis","gear",7.33,-9.72,-3.74,1,4,4)
size=256
try:regions=layout(parts,size)
except ValueError:
    size=512
    regions=layout(parts,size)
folder=assets/"entity/aracnogolem"
if __name__=="__main__":
    from superficies import offsets
    source(parts,regions,size,"IronSpiderParts","aracnogolem.py",offsets(parts,{}))
    java=client/"IronSpiderParts.java"
    lines=[]
    for key,places in [("DORSAL",dorsal),("BROW",brow)]:
        lines.append("    static final float[][] "+key+"={")
        for place in places: lines.append("        {"+",".join(str(x)+"f" for x in place)+"},")
        lines.append("    };")
    java.write_text(java.read_text("utf8").rstrip()[:-1]+"\n".join(lines)+"\n}\n","utf8",newline="\n")
    png(folder/"body.png",texture("iron",regions,size,finish),colors("iron"))
    for metal in metals:
        png(folder/(metal+".png"),texture(metal,regions,size,finish),colors(metal))
