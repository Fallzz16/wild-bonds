"""Pixel art do Atlas. Gerar depois dos recursos básicos de naturalista81."""
from PIL import Image,ImageDraw
import math,random
from pathlib import Path
rand=random.Random(82)
root=Path('src/main/resources/assets/wildbonds/textures')
gui=root/'gui/atlas'
gui.mkdir(exist_ok=True,parents=True)
def init(w,h,color=None):
 global im,g,R,L,P,D,E
 im=Image.new('RGBA',(w,h),color or (0,0,0,0))
 g=ImageDraw.Draw(im)
 R=g.rectangle;L=g.line;P=g.polygon;D=g.point;E=g.ellipse
def tint(c,k):
 return tuple(max(0,min(255,int(c[i:i+2],16)+k)) for i in (1,3,5))
def stroke(coords,c,w=1):L(coords,c,w)
ink='#271b20';dark='#482929';bronze='#97522b';copper='#c47b34';gold='#ebae4f';shine='#fff0a3';paper='#fff0c5';teal='#215052'
def blade(x,y,dx,dy,cl):
 pts=[(x,y),(x+dx*.35+dy*.23,y+dy*.35-dx*.23),(x+dx,y+dy),(x+dx*.54-dy*.23,y+dy*.54+dx*.23)]
 P(pts,cl[0]);P(pts[:3],cl[1]);L([(x,y),(x+dx*.7,y+dy*.7)],cl[2])
sage=['#315346','#608057','#a6af64']
olive=['#7d572e','#b07831','#edb74f']
def stem(x,y,s,mirror=1):
 points=[(x+int((j*.58+math.sin(j*.12)*2)*mirror),y-j) for j in range(s)]
 L(points,'#694328')
 for j in range(3,s,4):
  a,b=points[j];sign=-1 if (j//4)%2==0 else 1
  blade(a,b,mirror*(7 if sign>0 else -4),-3 if sign>0 else -8,sage if j%3 else olive)
def rosette(x,y):
 for a,b in [(0,-2),(-2,0),(2,0),(0,2)]:R((x+a-1,y+b-1,x+a+1,y+b+1),'#ab4932')
 R((x-1,y-1,x+1,y+1),gold);D((x,y),shine)
init(432,240)
for y in range(240):
 for x in range(432):
  edge=min(x,431-x,y,239-y)
  n=rand.choices([0,1,-2,-5,-9],[55,24,15,5,1])[0]+int(1.3*math.sin(y*.13)+1.4*math.sin(x*.1+math.sin(y*.27)))-max(0,9-edge)*2
  D((x,y),tint('#f4e3bb',n))
for _ in range(560):
 x=rand.randrange(432);y=rand.randrange(240)
 L((x,y,x+rand.randint(1,4),y),rand.choice(['#e8d3a8','#fbeac1','#f0dbb5']))
for x in (1,430):L((x,1,x,238),'#b9955d')
for y in (1,238):L((1,y,430,y),'#c8a369')
im.save(gui/'vellum.png')
init(120,10)
for side in (-1,1):
 for j in range(4):
  x=60+side*(7+j*6)
  blade(x,5,side*7,-4,olive if j==0 else sage)
  blade(x,5,side*6,4,sage)
 L((60,5,60+side*58,5),'#8f602f')
 for j in (35,40,44):D((60+side*j,3),'#bc7c3a')
P([(55,5),(60,0),(65,5),(60,9)],teal);R((59,4,61,6),gold)
im.save(gui/'ramo.png')
init(20,20)
for x,y in [(3,8),(7,4),(13,4),(17,8)]:
 E((x-2,y-3,x+1,y+1),dark);L((x-1,y-2,x,y-2),copper)
P([(4,15),(7,10),(12,10),(16,15),(14,18),(10,16),(6,18)],dark)
L((6,15,8,11,12,11),copper)
im.save(gui/'pegada.png')
init(96,96)
for radius,color in [(45,dark),(44,bronze),(43,shine),(42,copper),(40,'#203d39'),(37,gold),(36,'#7e6440'),(35,'#f1d69f')]:
 E((48-radius,48-radius,48+radius,48+radius),color)
for i in range(48):
 a=i*math.pi/24
 def at(r):return (48+round(math.sin(a)*r),48+round(math.cos(a)*r))
 L((at(38),at(40 if i%3 else 42)),gold if i%3 else shine)
for i in range(33):
 angle=math.pi*i/32
 L((48+int(math.cos(angle)*30),48+int(math.sin(angle)*30),48+int(math.cos(angle)*34),48+int(math.sin(angle)*34)),'#dfb876')
stem(1,48,38);stem(94,48,38,-1)
for s in (1,-1):
 for i in range(9):
  x=48+s*(8+i*4);y=92-int(i**1.65)
  blade(x,y,s*8,-2,sage)
  blade(x,y,-s*2,-8,olive if i%3==0 else sage)
 rosette(48+s*27,75);rosette(48+s*33,68)
P([(41,88),(48,82),(55,88),(48,95)],dark);P([(43,88),(48,84),(53,88),(48,93)],gold);R((47,87,49,89),teal)
im.save(gui/'moldura.png')
def pine(x,y,h,col):
 L((x,y-h,x,y),col)
 for j in range(3,h):
  w=int(j*.21*(.56+.44*((j+1)%5)/4))
  L((x-w,y-h+j,x+w,y-h+j),col)
def vista(dusk):
 init(252,116)
 stops=[(0,'#365062'),(15,'#616981'),(25,'#a17976'),(34,'#d08c70'),(40,'#e69f68'),(48,'#f7be79'),(62,'#ffdc98')] if dusk else [(0,'#9cbaa2'),(23,'#bec9a9'),(36,'#e2d5aa'),(48,'#f7dfac'),(66,'#ffedbc')]
 for y,c in stops:
  R((0,y,251,115),c)
  for x in range(0,252,2):
   if rand.random()<.68:D((x,y-1),c)
 for j in range(33):
  x=rand.randrange(240);y=rand.randrange(3,40)
  L((x,y,x+rand.randrange(6,32),y),'#f6b57f' if dusk else '#efe3be')
 if dusk:
  for j in range(55):
   x,y=rand.randrange(252),rand.randrange(23)
   D((x,y),shine)
   if j%11==0:L((x-1,y,x+1,y),paper);L((x,y-2,x,y+2),paper)
 for rad,color in [(38,'#ffd58b'),(35,'#ffe6a2'),(33,'#fff0ba')]:E((126-rad,52-rad,126+rad,52+rad),color)
 for x,y in [(61,29),(69,26),(74,32),(181,31),(192,26)]:
  L([(x-3,y),(x-1,y+1),(x,y+2),(x+1,y+1),(x+3,y)],'#71483d')
 for k,col in enumerate(['#ad7264','#815a59','#524454'] if dusk else ['#b6b48a','#879c7e','#597c6c']):
  for x in range(252):
   z=abs(x-126)/126
   y=int(66+10*k-z*(22+6*k)+math.sin(x*.067+2*k)*6+math.cos(x*.18)*2+rand.random()*2)
   L((x,y,x,115),col)
   if k and rand.random()<.32:pine(x,y+4,rand.randrange(5,19),col)
 for y in range(76,116):
  w=int(105-(y-76)*.8+math.sin(y*.5)*7)
  L((126-w,y,126+w,y),'#b77964' if dusk else '#a6bd9f')
  for _ in range(7):
   x=rand.randint(126-w,126+w)
   L((x,y,x+rand.randint(2,13),y),'#efaf72' if dusk else '#d0cf9b')
 for i in range(76):
  x=rand.randrange(252);y=rand.randrange(77,105)
  L((x,y,x+rand.randrange(3,15),y),'#805663' if dusk else '#81a597')
 forest=['#3c3645','#252939','#141d26'] if dusk else ['#4d7162','#335546','#264338']
 for side in (-1,1):
  for k,col in enumerate(forest):
   for i in range(61-k*12):
    x=126+side*(125-i)
    y=85+8*k-int((70-i)*.2)
    L((x,y,x,116),col)
    if i%5==0:pine(x,y,rand.randrange(10,30)+(52-i)//2,col)
   pine(126+side*(108+k*7),97,72+k*7,col)
 for x in range(252):
  y=round(98-6*(abs(126-x)/126)**2+math.cos(x*.135)+rand.random())
  L((x,y,x,115),forest[-1])
  if rand.random()<.42:L((x,y,x-1,y-rand.randrange(6)),forest[-1])
 for j in range(100):
  x=rand.randrange(252);y=rand.randrange(100,116)
  L((x,y,x+rand.randrange(1,6),y),forest[rand.randrange(2)])
 for x in (1,9,221,245):
  stem(x,115,rand.randrange(14,27),1 if x<100 else -1)
 for x in (22,29,41,210,225):rosette(x,rand.randrange(99,111))
 im.save(gui/('crepusculo.png' if dusk else 'bosque.png'))
vista(True);vista(False)

# Miniaturas de inventário. Uma paleta de couro por caderno.
ids='atlas manual bestiario genetica compendio montarias diario primordiais manejo lupa lente bussola certificado pena ovoscopio regua estojo marcador prancheta'.split()
def brass(box):
 x,y,u,v=box
 R(box,dark); R((x+1,y+1,u-1,v-1),bronze)
 L((x+1,v-2,x+1,y+1,u-1,y+1),gold);D((x+1,y+1),shine)
def stud(x,y):
 E((x-2,y-2,x+2,y+2),dark); E((x-1,y-1,x+1,y+1),gold); D((x,y-1),shine);D((x+1,y),copper)
def feather(x,y):
 for j in range(10):
  a=x+j;b=y-j
  if j in (3,7):continue
  k=min(4,1+j,10-j)
  L((a-k,b+1,a-k+1,b-k+1,a,b), '#68b0a1',2)
  L((a,b,a+k,b-k+1,a+k-1,b+1),'#347e81',2)
  D((a-k,b),'#acdbb0')
 L((x-3,y+3,x+10,y-10),gold);D((x+10,y-10),shine)
def egg(x,y):
 P([(x-2,y-6),(x+2,y-6),(x+5,y),(x+5,y+4),(x+2,y+6),(x-2,y+6),(x-5,y+4),(x-5,y)],dark)
 E((x-4,y-4,x+4,y+5),'#529a87');E((x-3,y-5,x+2,y+3),'#ade0ae')
 L((x-2,y,x-1,y-3,x,y-3),paper)
 for a,b in ((-2,2),(2,-1),(0,1),(2,3)):D((x+a,y+b),teal)
def compass(x,y,r):
 for i,c in enumerate([ink,bronze,gold,teal,'#173239']):
  u=r-i;E((x-u,y-u,x+u,y+u),c)
 for i in range(8):
  ang=i*math.pi/4;D((x+round((r-3)*math.cos(ang)),y+round((r-3)*math.sin(ang))),shine)
 P([(x-2,y-1),(x+r//2,y-r+2),(x+2,y+1)],'#f16a45')
 P([(x-2,y-1),(x-r//2,y+r-2),(x+2,y+1)],paper)
 D((x,y),gold)
def book(i,c):
 # leather, page block, spine and bookmarks
 R((3,4,27,29),ink);R((5,2,26,30),ink);R((4,5,28,28),ink)
 R((5,22,27,28),tint(c,-30))
 R((7,23,27,27),bronze);R((8,24,26,26),paper)
 L((11,25,19,25),'#d7aa64');L((21,26,25,26),'#b57847')
 P([(20,23),(24,23),(24,31),(22,29),(20,31)],'#72243c')
 R((21,24,22,28),'#cf4541')
 R((4,3,27,23),ink);R((6,2,26,23),ink);R((5,3,26,22),c);R((6,3,25,3),tint(c,49))
 for j in range(47):
  x=rand.randint(10,25);y=rand.randint(4,21)
  L((x,y,x+rand.randrange(2),y),tint(c,rand.choice([-10,-16,14,20])))
 R((4,5,7,26),tint(c,-23));L((5,4,5,24),tint(c,33));L((8,4,8,22),ink)
 for y in (5,18,23):brass((3,y,8,y+3))
 R((10,5,24,20),outline=tint(c,-38))
 for x in range(11,24,3):
  D((x,5),gold);D((x,20),copper)
 for x,y,u,v in [(10,4,1,1),(25,4,-1,1),(10,21,1,-1),(25,21,-1,-1)]:
  L((x+3*u,y,x,y,x,y+3*v),gold);D((x+u,y+v),copper);D((x,y),shine)
 if i==0:compass(17,13,7)
 if i==1:
  blade(14,16,5,-10,sage);blade(15,16,8,-4,sage);blade(15,16,-3,-7,sage);L((13,18,19,9),shine)
 if i==2:
  for x,y in [(12,11),(15,8),(19,8),(22,11)]:
   E((x-1,y-1,x+1,y+2),gold);D((x,y-1),paper)
  E((13,13,21,18),copper);E((14,12,20,16),shine);L((15,16,19,16),gold)
 if i==3:
  for y in range(7,20,2):L((14,y,20,y),bronze)
  for y in range(7,20):
   dx=round(math.sin((y-5)*.64)*4)
   L((17+dx,y,18+dx,y),shine);L((16-dx,y,17-dx,y),'#58dbbc')
 if i==4:egg(17,13)
 if i==5:
  P([(12,18),(16,13),(14,13),(11,14),(11,11),(15,8),(15,6),(18,8),(21,9),(23,16),(20,18)],gold)
  L((18,8,20,12,20,16),bronze,2);L((11,12,15,9),shine);D((15,11),ink)
 if i==6:feather(13,17)
 if i==7:
  E((14,7,20,14),'#64c5b5'); L((15,11,19,11),teal);D((17,11),gold)
  for a in (-1,1):
   L((17+a,13,17+a*3,17,17+a*5,16,17+a*6,14),'#74cbbb',2)
   L((17+a,14,17+a,18,17+a*2,19),shine)
 if i==8:
  R((13,12,21,18),gold);R((16,14,18,18),dark)
  L((11,13,17,7,23,13),shine,2);L((13,17,13,14),bronze)
for i,c in enumerate(['#21635c','#687037','#943e2b','#53477b','#236381','#8c532d','#3a5d47','#183e62','#9c6538']):
 init(32,32);book(i,c);im.save(root/'item'/(ids[i]+'.png'))

for i in range(9,len(ids)):
 init(32,32)
 if i in (9,10):
  if i==9:
   L((4,28,15,17),ink,7);L((4,28,15,17),bronze,5);L((3,27,14,16),copper,2)
   for x in (5,10,12):L((x-2,30-x,x+2,34-x),gold,2)
  for k,c in enumerate([ink,bronze,copper,gold,dark,teal,'#39788d','#5fa798']):
   E((8+k,1+k,30-k,23-k),c)
  L((11,10,13,6,16,4,21,4),shine);L((15,13,18,9,20,9),paper,2)
  if i==10:
   L((8,27,10,25,13,25,13,21,20,21,24,25,24,30,8,30,8,27),dark,3)
   R((9,26,23,29),bronze);brass((13,21,21,27));stud(16,25)
   P([(18,11),(20,6),(22,10),(26,12),(22,14),(20,18),(18,14),(14,12)],'#c4e7fc');D((20,12),shine)
 if i==11:
  E((11,0,20,9),outline=bronze,width=3);E((12,1,19,8),outline=gold);compass(16,17,13);stud(16,17)
 if i==12:
  for x,y,u,v,cl in [(5,5,25,26,ink),(6,6,24,25,copper),(8,6,24,25,paper)]:R((x,y,u,v),cl)
  for y in (3,23):
   R((3,y,27,y+5),dark);R((4,y+1,26,y+4),gold);L((5,y+1,25,y+1),paper);L((6,y+3,24,y+3),'#d28c50')
  for y in (11,14,17,20):L((10,y,rand.randint(14,22),y),bronze)
  P([(18,22),(24,22),(26,31),(21,28),(17,30)],'#7e2734')
  E((16,16,26,26),dark);E((17,17,25,25),'#b73538');stud(21,21)
 if i==13:
  P([(3,30),(6,19),(8,16),(9,11),(21,4),(29,2),(26,13),(22,16),(22,19),(11,23)],ink)
  for j in range(19):
   x=8+j;y=23-j
   for a,cl in ((1,['#205150','#317775','#6bac96']),(-1,['#478e77','#7fb493','#bcd58f'])):
    u=min(6,2+j,19-j)-(3 if j in ([6,13] if a==1 else [3,11]) else 0)
    for k in range(u):D((x+a*k,y+a*k),cl[min(2,3*k//u)])
  L((3,29,25,6),gold,2);L((5,26,23,7),shine)
 if i==14:
  brass((9,1,23,6));brass((7,4,25,26));R((9,7,23,22),teal)
  egg(16,14);brass((5,23,27,29));stud(16,26)
  for x in (9,22):L((x,7,x,21),gold)
 if i==15:
  P([(1,23),(23,1),(30,8),(8,30)],ink)
  P([(2,23),(23,2),(29,8),(8,29)],copper)
  L((4,23,23,4),gold,4);L((3,23,23,3),shine)
  for j in range(4,24,2):
   n=3 if j%4==0 else 1;L((j,26-j,j+n,26-j+n),dark)
  L((8,28,28,8),'#975127')
  for j in (9,15,21):
   L((j,34-j,j+2,32-j),'#ec9945')
   D((j+2,31-j),'#ffd376')
  E((6,23,9,26),dark);D((7,24),shine);D((8,25),'#824227')
 if i==16:
  for k,cl in enumerate([ink,bronze,copper]):
   R((10+k,2+k,22-k,11),outline=cl)
  for x in (1,24):brass((x,14,x+6,26))
  R((4,9,27,28),ink);R((5,10,26,27),'#703625')
  R((6,10,25,25),'#984b2d');R((4,8,27,17),dark);R((5,9,26,16),'#ba6935')
  L((6,9,25,9),gold);L((6,15,25,15),bronze)
  for x in (9,20):
   R((x-2,8,x+2,26),dark);R((x-1,9,x+1,25),bronze)
   brass((x-2,15,x+2,20));D((x,18),gold)
  for x in range(7,26,2):D((x,24),gold)
  stud(15,12)
 if i==17:
  P([(9,4),(22,4),(22,30),(16,25),(9,30)],ink)
  P([(10,5),(21,5),(21,28),(16,23),(10,28)],'#953444')
  for x in (11,20):L((x,5,x,25),gold)
  brass((8,2,23,7));stud(16,5)
  blade(15,21,2,-12,olive);L((15,20,18,11),shine)
 if i==18:
  brass((4,4,27,30));R((7,6,24,27),paper)
  for y in range(11,26,4):
   R((9,y,11,y+2),outline=bronze);L((14,y+1,21,y+1),copper)
  brass((10,2,21,8));stud(16,4);feather(17,20)
 im.save(root/'item'/(ids[i]+'.png'))

# Gravura botânica gravada nas bordas dos retratos
init(90,32)
for side in [1,-1]:
 x=3 if side>0 else 86
 for j in range(4):
  L((x,28-j*2,x+side*(18-j*4),28-j*2),'#d9bd7a')
 for a,b in ((1,14),(8,5),(14,7),(17,19),(4,9)):D((x+side*a,b),'#d8b874')
 stem(x,28,17,side)
 blade(x+side*2,27,side*3,-15,olive)
 blade(x+side*6,28,side*11,-7,sage)
 for a,b in ((9,12),(13,17)):
  E((x+side*a-1,b-1,x+side*a+1,b+1),'#a9532c');D((x+side*a,b-1),gold)
im.save(gui/'herbario.png')

import runpy
runpy.run_path(str(Path(__file__).with_name("naturalista83.py")))
