"""Pixel art original do Guia do Criador. Coordenadas em pixels da interface, sem arquivos de entrada."""
from pathlib import Path
from random import Random
from struct import pack
from zlib import compress,crc32
out=Path(__file__).resolve().parents[1]/'src/main/resources/assets/wildbonds/textures'
def canvas(w,h):
 global pixels,W,H
 W,H=w,h
 pixels=[[0]*w for _ in range(h)]
def save(path):
 def chunk(k,d): return pack('>I',len(d))+k+d+pack('>I',crc32(k+d))
 raw=b''.join(b'\x00'+b''.join(pack('>I',v) for v in line) for line in pixels)
 path=out/path
 path.parent.mkdir(parents=True,exist_ok=True)
 path.write_bytes(b'\x89PNG\r\n\x1a\n'+chunk(b'IHDR',pack('>IIBBBBB',W,H,8,6,0,0,0))+chunk(b'IDAT',compress(raw,9))+chunk(b'IEND',b''))
def rect(x,y,w,h,c):
 for j in range(max(y,0),min(H,y+h)):
  for i in range(max(x,0),min(W,x+w)): pixels[j][i]=(c<<8)+255
def stamp(x,y,rows,palette,scale=1,flip=False):
 for j,row in enumerate(rows):
  for i,k in enumerate(row[::-1] if flip else row):
   if k!='.': rect(x+i*scale,y+j*scale,scale,scale,palette[k])
def panel(x,y,w,h,c,r=1):
 rect(x+r,y,w-2*r,h,c)
 rect(x,y+r,w,h-2*r,c)
rng=Random(529)
canvas(16,16)
stamp(0,0,[
'........kk......',
'......kkgtk.....',
'....kkgtttgk....',
'..kkgttwwttgk...',
'.kggttwccwttgk..',
'.kbgttwwwwtttgk.',
'.kbbgtwcfwttgsk.',
'.kwbbgtwwttgssk.',
'..kwwbgtttgsswk.',
'...krwbgtgsswpk.',
'...krkwbgsswpbk.',
'...rr.kwswpbkk..',
'...r...kpbkk....',
'........kk......',
'................',
'................'],dict(k=0x241925,g=0xf0b64f,t=0x22716c,b=0x744028,s=0x124949,w=0xffefbc,p=0xc7975a,c=0x79b597,f=0xdb9053,r=0xce3933))
save('item/guia_criador.png')
canvas(312,206)
# Couro, costura, borda das folhas e lombada
panel(0,2,312,198,0x331d19,3)
panel(2,3,308,194,0x784031,2)
for x in range(6,308,6):
 rect(x,5,3,1,0xd58948);rect(x,194,3,1,0xca8248)
for x in (3,298):
 for y in (4,184):
  panel(x,y,11,11,0x482b1d);panel(x+1,y+1,9,9,0xce8b35);rect(x+2,y+2,7,2,0xffcf72)
for side in (0,1):
 x=6+side*150
 for y,c in [(9,0x503321),(8,0xd1a367),(6,0x95603a),(5,0xffe1a3),(4,0xa9794e),(2,0xe6c088),(0,0xffedbf)]:
  panel(x,5+y,150,181,c,2)
  panel(x+4,3+y,142,185,c,2)
 for i,c in enumerate([0xebcd95,0xf5da9e,0xffe7ad,0xffe9b5,0xffebba]):
  rect(x+(149-i if not side else i),7,1,179,c)
 for y in (6,184):
  rect(x+9,y,132,1,0xf3d8a1)
 for i in range(360):
  a,b=rng.randrange(x+3,x+145),rng.randrange(8,184)
  rect(a,b,rng.randrange(1,4),1,rng.choice((0xfff3cf,0xfbe5b6,0xf8e1b1)))
 for y in range(12,181,11):
  rect((x+1 if not side else x+148),y,1,rng.randrange(2,9),0xeed09a)
rect(155,5,2,183,0xba8655)
for y in [20,94,170]:
 for i in (0,5):
  rect(153,y+i,6,2,0x8d5738);rect(154,y+i,4,1,0xe5b574)
# Marcador de tecido
for i in range(14):
 h=24-min(i,13-i)
 rect(149+i,182,1,h,0x691b1a if i in (0,13) else 0xa62527 if i<5 else 0xc3332c)
rect(151,183,1,18,0xee6244);rect(160,183,1,18,0x8e1d20)
for i in range(7):rect(152+i,187+abs(i-3),2,7-2*abs(i-3),0xf4bf57)
save('gui/handbook.png')
canvas(128,128)
# Paisagem da primeira página
sky=0x99cfce
panel(0,0,128,76,0x765034,3); panel(1,1,126,74,0xdeaa64,2);panel(2,2,124,71,sky,2)
for y,col in [(19,0xbce0cd),(26,0xd8e6bb),(33,0xffe2a6)]:rect(2,y,124,40-y,col)
panel(85,7,13,13,0xffedb2,2);rect(87,8,9,10,0xfff7d9)
for x,y in [(9,12),(53,6),(95,17)]:
 rect(x,y+4,20,3,0xfdf6d3);rect(x+4,y+2,10,2,0xfdf6d3);rect(x+8,y,6,2,0xfdf6d3)
for x,y in [(63,18),(70,15),(75,20)]:
 rect(x,y,2,1,0x4e6760);rect(x+2,y+1,1,1,0x4e6760);rect(x+3,y,2,1,0x4e6760)
for x in range(2,126):
 h=min(37,15+(abs(x-43)//4)*3,22+(abs(x-76)//5)*3,11+(abs(x-117)//4)*4)
 rect(x,h,1,43-h,0x759b95 if x<43 or 59<x<76 or 90<x<117 else 0x587e7d)
 if h<=22:rect(x,h,1,rng.choice([2,3,4]),0xf8f5cf)
for x in range(2,126,4):
 h=rng.randint(31,38);rect(x,h,4,49-h,0x538364);rect(x,h,4,2,0x84a65a)
for y,col in [(42,0xa5b94e),(47,0x839d3c),(53,0x9db644),(68,0x869c36)]:
 rect(2,y,124,73-y,col)
for i in range(124):
 x=rng.randint(3,120);y=rng.randint(43,71)
 rect(x,y,rng.randint(1,4),1,rng.choice([0xc5cd57,0x759835,0x607d32]))
for x in (8,95):
 rect(x,43,26,3,0x663719);rect(x,43,26,1,0xcc8642)
 rect(x,49,26,2,0x754324)
 for ox in [0,12,24]:
  rect(x+ox,40,4,15,0x8c5429);rect(x+ox,40,4,2,0xeab45d)
rect(16,24,7,31,0x683719);rect(17,24,2,30,0x935929)
for x,y,w in [(7,18,21),(3,23,17),(17,19,19),(8,11,21),(14,8,11)]:
 rect(x,y,w,13,0x345e36);rect(x,y,w-2,9,0x55883d);rect(x,y,w-3,4,0x8bb13b)
 for i in range(8):rect(x+rng.randrange(1,w-2),y+rng.randrange(2,8),2,2,rng.choice([0xaec349,0x729e41]))
for x,y in [(6,63),(18,68),(109,61),(117,66),(100,69),(24,57)]:
 rect(x,y-4,1,5,0x44652f);rect(x-1,y-5,3,2,0xffdf60 if x%2 else 0xff7040);rect(x,y-6,1,2,0xffedbe)
palette=dict(k=0x37222a,b=0x654033,h=0x9f6740,w=0xfff0d2,s=0xd6af87,p=0xe59b86,n=0x814746,r=0xe73336,l=0xff9679)
cow=[
'.............s....s.',
'............kwwbbwsk',
'............kwhbbwbk',
'..kkkkkkkkkkkbbwhbbk',
'.khhhwwwbbwbkwkwwkwk',
'.kbbhwwbbbwbkbwbbwbk',
'kkwwbhbbwwbbkkppppkk',
'kbwwwwwbwwbbkknppnkk',
'kkswwbbwssbbkkkkkkk.',
'k.kkkkkkkkkkkkk.....',
'..kwk.kbk.kbkws.....',
'..ksk.kbk.kskbs.....',
'..kkk.kkk.kkkkk.....']
heart=['.kk.kk.','kllkrrk','klrrrrk','krrrrrk','.krrrk.','..krk..','...k...']
egg=['...kkk...','..kwwwk..','.kwwttwk.','.kwtwwwk.','kwwwwwwwk','kwttwwtwk','kswwwttsk','.ksswssk.','..kkkkk..']
palette['t']=0x4d9480
panel(29,58,42,5,0x5d7933);stamp(30,35,cow,palette,2)
panel(74,61,21,4,0x5d7933);stamp(75,50,cow,palette,1,True)
stamp(68,29,heart,palette);stamp(78,26,heart,palette)
stamp(0,80,cow,palette);stamp(22,80,cow,palette,1,True);stamp(44,80,heart,palette);stamp(53,80,egg,palette)
# Aranha de olhos brilhantes, mãe nos exemplos de postura e incubação
palette.update(g=0x687887,f=0xb1c2bf,a=0xf4963e)
stamp(64,80,[
'......kkkkkkkk......','..k..kffgffgffk..k..','.kgkkkggggggggkkkgk.','..kgkfffffffffgkgk..','...kkfgggggggfkkk...','.kkgkggkkggkkgkgkk..','kgggkgkwakkkwakggggk','kgkkkgkaakgkaakkkkgk','kk.gkkggggggggkkg.kk','..kg.kkkkkkkkkk.gk..','..kk..kk....kk..kk..'],dict(palette,g=0x493638,f=0x765448,a=0xf72918))
# Pequeno criador segurando o filhote
stamp(87,80,[
'....kkkkkkkk....','....khhhbbbk....','....khbbbbbk....','....ksshhssk....','....kwksskwk....','....kssssssk....','....ksnnnnsk....','...kkkkkkkkkk...','..kttttwwttttk..','..kttkkkkkkttk..','..ktskggggkstk..','..ksskwkkwkssk..','..kksskffksskk..','....kkkkkkkk....','....kggkkggk....','....kggkkggk....','....kkk..kkk....'],palette)
save('gui/handbook_art.png')
