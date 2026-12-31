"""Sprites nativos de 16 px e encadernação do Atlas."""
from pathlib import Path
from PIL import Image,ImageDraw
from random import Random
import math
base=Path('src/main/resources/assets/wildbonds/textures')
gui=base/'gui/atlas'
ids='atlas manual bestiario genetica compendio montarias diario primordiais manejo lupa lente bussola certificado pena ovoscopio regua estojo marcador prancheta'.split()
def start(w=16,h=16):
 global im,R,L,D,E,P
 im=Image.new("RGBA",(w,h))
 g=ImageDraw.Draw(im)
 R,L,D,E,P=g.rectangle,g.line,g.point,g.ellipse,g.polygon
def save(i):
 im.save(base/'item'/(ids[i]+'.png'))
 if sheet is not None:
  ox=(i if i<9 else i-9)*112+(72 if i<9 else 16)
  oy=16 if i<9 else 132
  for y in range(16):
   for x in range(16):
    pixel=im.getpixel((x,y))
    if pixel[3]:sheet.rectangle((ox+x*6,oy+y*6,ox+x*6+5,oy+y*6+5),pixel)
sheet=None
if __name__=='__main__':
 import sys
 if len(sys.argv)==2:
  preview=Image.new('RGB',(1136,244),'#e7ce9d')
  sheet=ImageDraw.Draw(preview)
  sheet.rectangle((2,2,1133,241),outline='#9c663b',width=3)
  sheet.line((24,121,1111,121),'#c29b67',2)
ink='#241b21';dark='#4b2926';wood='#965331';gold='#f1b94d';hi='#fff1aa';brass='#c47a31';cream='#fff0cc';red='#b93239';wine='#652131';sea='#20646b';aqua='#59c4ba';blue='#16354b'
def box(x,y,u,v,c,b):
 R((x,y,u,v),c);R((x+1,y+1,u-1,v-1),b)
# Escuro, sombra, meio tom, couro, luz e desgaste
leathers=[
'123338 165051 196766 278179 47998c 87bd9e',
'303522 48522b 627234 809347 9ba959 c6ca7a',
'531f27 7d292b a03a2e b85236 d76d42 ed9b5f',
'322340 47315d 614283 77559c 936eb2 bd96ca',
'1a3248 204b69 25638a 367da0 599bb6 87c4d1',
'462523 683622 86472a a35f36 bf824d e8aa68',
'1e3830 30513a 436948 55855c 77a26f a3bf83',
'181f37 222e50 2d4372 38568b 5574a5 839fbe',
'5b321f 84451e a96126 c18135 dc9e4d f1c479']
for i,pal in enumerate(leathers):
 start()
 a,b,c,d,e,f=['#'+v for v in pal.split()]
 rng=Random(83+i)
 R((1,2,14,13),ink);R((2,1,13,14),ink)
 R((2,2,13,13),a)
 L((3,13,13,13),wood)
 R((4,11,13,12),'#ce9556')
 L((5,11,13,11),cream);L((6,12,11,12),'#edcd8a')
 D((5,12),'#b47a42');D((8,11),'#f4d692')
 x=9+i%3
 R((x,12,x+1,15),wine);L((x,12,x,14),red)
 R((2,2,13,10),a);R((5,2,13,9),c)
 for y in range(3,10):
  for x in range(5,14):
   tone=3+(x+y<11)-(x+y>18)+rng.choice([0,0,0,-1,1])
   D((x,y),[a,b,c,d,e,f][tone])
 L((5,2,12,2),e);L((5,3,5,8),d)
 L((6,3,8,3),f);D((6,4),e)
 L((13,4,13,8),b);L((9,9,12,9),b)
 L((2,3,2,10),d);L((3,2,3,9),b)
 for y in (3,8):
  L((2,y,3,y),brass);D((2,y),hi if i%3!=1 else gold)
  L((2,y+1,3,y+1),a)
 for y,k in [(2,1),(9,-1)]:
  D((12,y),gold);D((13,y),hi if k>0 else brass);D((13,y+k),gold)
 D((3,11),b);D((3,12),c)
 save(i)
def lens(x,y):
 for j,col in enumerate([ink,brass,gold,sea,aqua]):
  r=5-j;E((x-r,y-r,x+r,y+r),col)
 R((x-1,y-1,x+1,y+1),aqua);D((x+1,y+1),sea)
 L((x-3,y,x-2,y-2,x,y-3),cream);D((x+2,y+1),'#92edef');D((x-3,y-3),hi)
def screw(x,y):
 R((x,y,x+1,y+1),brass);D((x,y),hi)
def tick(x,y,c): L((x,y,x+1,y),c)
for i in range(9,19):
 start()
 if i==9:
  L((1,14,8,7),ink,4);L((1,14,8,7),wood,2);L((1,13,7,7),brass)
  lens(10,5);screw(2,12)
 if i==10:
  lens(8,5);box(3,12,13,15,ink,wood);box(5,9,11,13,dark,brass)
  L((6,10,10,10),gold);screw(7,12)
 if i==11:
  E((5,0,10,5),outline=brass,width=2)
  for j,col in enumerate([ink,brass,gold,blue,sea]):
   E((1+j,2+j,14-j,15-j),col)
  for x,y in [(3,8),(12,8),(7,4),(8,13)]:D((x,y),hi)
  P([(6,8),(10,4),(9,9)],red);P([(6,8),(5,13),(9,9)],cream);D((8,8),gold)
 if i==12:
  box(2,2,13,13,dark,cream)
  for y in (1,11):
   box(1,y,14,y+3,dark,gold);L((2,y+1,12,y+1),hi);D((12,y+2),wood)
  for y in (6,8,10):L((4,y,10-y%3,y),wood)
  R((10,11,12,15),wine);E((8,8,14,13),wine);E((9,9,13,12),red);screw(10,10)
 if i==13:
  colors=dict(k=ink,b=blue,s=sea,t=aqua,h='#acf2d4',g=gold,w=hi)
  rows=[
   "............kkkk",
   ".........kkkhtsk",
   ".......kkhhttgsk",
   "......khhttwgssk",
   ".....khttwwssbk.",
   "....khttwwsbkk..",
   "....kttwwskkbk..",
   ".....kwwsssbk...",
   "...ktwwsssbk....",
   "...kwgssbkk.....",
   "...kgsskk.......",
   "...gkkk.........",
   "..gk............",
   ".gk.............",
   "gk..............",
   "k..............."]
  for y,row in enumerate(rows):
   for x,v in enumerate(row):
    if v!='.':D((x,y),colors[v])
 if i==14:
  box(3,2,12,14,ink,wood);R((5,3,10,12),blue)
  E((5,5,10,11),sea);E((6,4,9,10),aqua);L((7,5,7,7),cream);D((9,8),sea)
  for y in (1,12):
   box(2,y,13,y+3,ink,brass);L((3,y+1,11,y+1),gold);D((4,y+1),hi)
 if i==15:
  P([(0,11),(11,0),(15,4),(4,15)],dark)
  P([(1,11),(11,1),(14,4),(4,14)],brass)
  L((2,11,11,2),gold,2);L((2,10,10,2),hi)
  for x in range(3,12,2):
   y=13-x
   D((x,y),dark)
   if x%4==3:D((x+1,y+1),dark)
   D((x+1,y),hi)
  L((5,13,13,5),'#a65c29')
  D((4,12),ink)
 if i==16:
  box(4,1,11,6,ink,brass);R((6,3,9,4),(0,0,0,0))
  box(0,6,15,13,ink,wood);box(2,4,13,14,ink,'#7c3926')
  R((3,5,12,8),'#af572b');L((3,5,12,5),'#db8f48');L((3,9,12,9),dark)
  for x in (4,10):
   R((x,5,x+1,12),dark);screw(x,8);D((x,11),wood)
  tick(7,7,gold)
 if i==17:
  P([(4,1),(11,1),(11,15),(8,13),(4,15)],ink)
  R((5,3,10,13),wine);R((6,3,9,12),red);L((6,4,6,11),'#f06340')
  box(3,1,12,4,dark,brass);L((4,2,10,2),gold);D((5,2),hi)
 if i==18:
  box(2,1,13,15,ink,wood);R((4,3,11,13),cream)
  for y in (6,8,10,12):D((5,y),sea);L((7,y,10,y),brass)
  box(5,0,10,4,dark,gold);tick(7,1,hi)
  L((8,14,15,7),ink,3);L((8,14,15,7),aqua);D((8,14),gold)
 save(i)

rng=Random(83)
def shade(rgb,k):
 return tuple(max(0,min(255,int(v+k))) for v in rgb)
start(432,240)
for y in range(240):
 for x in range(432):
  edge=min(x,431-x,y,239-y)
  wave=2*math.sin(x*.09+y*.14)+2*math.cos(y*.23+math.sin(x*.25))+math.cos(x*.57+y*.4)
  wear=max(0,16-edge)*.65+max(0,6-edge)*2.6
  D((x,y),shade((245,228-wear*.23,191-wear*.65),wave+rng.choice([0,0,-1,-4,2,1])-wear))
for _ in range(1750):
 x=rng.randrange(432);y=rng.randrange(240)
 k=rng.choice([-11,-7,7,6,-4])
 col=shade(im.getpixel((x,y))[:3],k)
 L((x,y,x+rng.choice([0,1,2,4]),y),col)
for _ in range(330):
 x=rng.randrange(432);y=rng.randrange(240)
 if min(x,431-x,y,239-y)<15:
  tick(x,y,'#d6b47f');D((x,y+1),'#f3d7a1')
for i,color in enumerate(['#946033','#c58e52','#ebc887','#ffedbc']):
 R((i,i,431-i,239-i),outline=color)
im.save(gui/'vellum.png')
start(460,260)
for y in range(260):
 for x in range(460):
  s=min(x,459-x,y,259-y)
  c=[(63,33,27),(139,72,36),(205,135,62),(107,51,28),(91,44,31),(49,34,27)][s] if s<6 else (28,73,66)
  n=math.sin(x*.31+y*.19)*4+rng.randint(-7,6)
  D((x,y),shade(c,n))
for u in range(6,454,5):
 for v in (2,257):tick(u,v,'#edb660')
for v in range(6,254,5):
 for u in (2,457):L((u,v,u,v+1),'#efb969')
im.save(gui/'couro.png')

if sheet is not None:preview.save(sys.argv[1])
