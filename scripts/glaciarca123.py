'''Glaciarca. Pixels de modelo, Y para cima, -Z para a frente. Duas amostras UV por pixel.'''
from pathlib import Path
from PIL import Image
from collections import defaultdict
import math
out=Path('src/client/java/dev/wildbonds/client/GlaciarcaParts.java')
tex=Path('src/main/resources/assets/wildbonds/textures/entity/mutations/glaciarca.png')
atlas=Image.new('RGBA',(512,512))
parts=defaultdict(list)
u=v=row=0
fur='ffffff f6fcff e9f6ff d6eafc bddaf5 9cbee3 779bc5 557ba6 355880 284463'.split()
horn='183649 24516a 337793 59a2b7 88c8d5 b5eaef e0ffff'.split()
materials={'nose':'182734','mouth':'271c2c','tongue':'a45662','tooth':'ffefcb','pupil':'071523',
 'lid':'253245','light':'73ffff','metal':'a6b1c2','pad':'533933','facing':'8e5941','strap':'372933',
 'stitch':'d9a65e','claw':'324766','ice':'8ed4e8','white':'ffffff','ear':'67809f','spot':'abdfe9'}
def pixel(k,side,x,y,w,h,seed):
 shade=[1.03,.73,.94,1,.94,.89][side]
 cluster=(seed+x//3*5+y//3*7)%11
 alpha=255
 if k in ('down','silk','coat','ruff','leg','shade','lock','pelt','lace'):
  base={'down':0,'silk':1,'coat':2,'ruff':1,'leg':2,'shade':4,'lock':2,'pelt':3,'lace':1}[k]
  # Franges de pelos longos, com separações em degraus e sombras agrupadas.
  stripe=(x+seed+(y//6 if side not in (2,4) else -y//7))%13
  fringe=(1,0,0,1,3,4,2,1,0,1,2,2,1)[stripe]
  if k=='lace':
   if y>h-2-fringe or (x%7==0 and y>h*.55):alpha=0
  if side<2:t=base-(side==0)+(cluster in (2,5))
  else:
   t=base+int(y>h*.36+fringe)+int(y>h*.68-fringe*.6)
   t+=int(side!=3 and y>2)+int(y>=h-1-fringe*.62)
   if k in ('ruff','lock','lace','pelt'):
    t+=int(stripe in (4,5,11) and y>h*.23)
    if stripe in (1,2,8) and y<h*.68:t-=1
   if y<2 and x>0:t-=1
   if cluster in (2,5) and y%3!=2 and x%3!=0:t-=1
   elif cluster==7 and y>h*.4:t+=1
   if k=='leg' and y>=h-3:t+=1
  color=fur[max(0,min(t,9))]
  shade=1 if side!=1 else .9
 elif k in ('horn','frost','tip','root'):
  ridge=(y+(x//6 if side>1 else 0))%6
  t={'horn':2,'frost':3,'root':1,'tip':4}[k]+(side==0)-(side==1)
  if side>=2:
   t+=(1 if x<w*.38 else 0)+(1 if x==1 else 0)
   t+=(1 if ridge==1 else -1 if ridge==0 else 0)
   if y<2:t+=1
   if y==h-1:t-=1
   if cluster==2 and x%3:t+=1
  color=horn[min(6,max(0,t))]
 elif k=='iris':
  color=('203b56' if y<2 else '388fa4' if y<h-1 else '8adeee')
 else:
  color=materials[k]
  if k in ('metal','facing','claw','pad','nose','ear','strap','ice'):
   if y==0:shade*=1.22
   elif y==h-1:shade*=.7
   elif cluster==2:shade*=.88
   if k=='facing' and y==h-3 and x%4<2:color='e7b572'
  if k=='ice' and side>1 and y>h-x%3-1:alpha=0
 return tuple(min(255,round(c*shade)) for c in bytes.fromhex(color))+(alpha,)
def box(b,k,x,y,z,w,h,d,p=0,r=0,t=0):
 global u,v,row
 W,H,D=[round(n*2) for n in (w,h,d)]
 if u+2*(W+D)>512:u=0;v+=row;row=0
 assert v+H+D<=512,(b,k,v)
 seed=len(parts[b])*3+round((abs(x)+y+z)*2)
 for j,(a,q,l,n) in enumerate(((D,0,W,D),(D+W,0,W,D),(0,D,D,H),(D,D,W,H),(D+W,D,D,H),(2*D+W,D,W,H))):
  for X in range(l):
   for Y in range(n):atlas.putpixel((u+a+X,v+q+Y),pixel(k,j,X,Y,l,n,seed))
 args=','.join(f'{round(i,5)}f' for i in (x,-y,z,math.radians(p),math.radians(t),math.radians(r)))
 parts[b].append(f'        {b}.addChild("facet{len(parts[b])}", ModelPartBuilder.create().uv({u},{v}).cuboid({-W/2}f,{-H/2}f,{-D/2}f,{W},{H},{D}),ModelTransform.of({args}));')
 u+=2*(W+D); row=max(row,D+H)
B='body'; H='head'
# Dorso e peito. A parte central fica livre para os pés.
box(B,'coat',0,15.2,1,16,14,25)
box(B,'ruff',0,15.8,-7.6,18,15,12)
box(B,'silk',0,20.4,4.1,14,5,17)
box(B,'coat',0,15.56,11.85,15,12,6)
box(B,'pelt',0,9.12,1.8,13,4,18)
box(B,'silk',0,17.36,-12.28,14,14,7,-13)
box(B,'ruff',0,13.41,-14.35,9,11,5,-17)
box(B,'lace',0,8.5,-15.41,8,6,0,-19)
box('tail','coat',0,-1.12,1.76,5,6,5,-29)
box('tail','down',0,-2.84,3.62,4,4,4,-29)
for s in (-1,1):
 box(B,'coat',s*6.7,15,8,5,11,12,0,s*5)
 box(B,'silk',s*7.53,18.28,7.2,4,6,9,6,s*11)
 box(B,'pelt',s*7.42,11.35,1.47,3,6,10)
 box(B,'lace',s*8.71,10,.28,10,6,0,0,0,s*90)
 box(B,'ruff',s*7.6,19.16,-7.3,6,9,10,7,-s*13)
 box(B,'lock',s*7.54,13.05,-10.86,6,10,6,-12,-s*21)
 box(B,'silk',s*6.2,15.95,-13.5,5,9,5,-18,-s*25)
 # Separately pivoted shoulder locks, inner planes not painted as blocks.
 b='maneL' if s>0 else 'maneR'
 box(b,'ruff',s*1.29,-2.3,1.82,6,8,8,17,-s*18)
 box(b,'down',s*1,-.51,.2,5,5,7,16,-s*17)
 box(b,'lock',s*3.42,-5.8,3.02,4,7,6,19,-s*12)
 box(b,'silk',s*2.08,-4.4,-2.25,5,9,5,4,-s*19)
 box(b,'lace',s*3.21,-8.38,-3.25,6,7,0,8,-s*16,10*s)
 box(b,'lace',s*5.25,-7.56,2.1,7,7,0,12,-s*12,74*s)
 box(b,'ice',s*5.32,-3.31,2,3,3,0,7,-s*19,75*s)
# Standing pad and fitted barding
box('saddle','strap',0,22.65,-2.32,14,2,11)
box('saddle','pad',0,23.49,-3,11,1,8)
for s in (-1,1):
 box('saddle','facing',s*7.32,21.32,-1.1,2,4,9,0,s*19)
 box('saddle','strap',s*8.42,16.5,.38,1,9,2)
 box('saddle','stitch',s*8.86,18.56,.36,1,2,2)
 box('armor','metal',s*9.13,16.92,5.84,2,8,10,0,s*8)
 box('armor','metal',s*10.26,16.38,-6.68,3,6,7,0,-s*14)
box('helmet','metal',0,5.36,-3.8,8,2,6,9)
# Broad wedge skull, dark lip, articulated jaw, heavy cheek fur.
box(H,'coat',0,.17,-.44,12,11,11)
box(H,'silk',0,1.87,-3.8,11,8,7)
box(H,'down',0,4.7,-.14,9,4,9)
box(H,'coat',0,-.76,-6.62,7,5,6)
box(H,'silk',0,-1.39,-9.21,7,3,4)
box(H,'nose',0,-.27,-10.73,5,2,2)
box(H,'lid',0,-1.36,-11.33,1,1,1)
box(H,'mouth',0,-3.07,-7.51,6,1,7)
box('jaw','shade',0,-1.16,-2.37,6,2,7)
box('jaw','mouth',0,-.41,-2.2,5,1,7)
box('jaw','tongue',0,.01,-3.03,4,1,4)
box('jaw','ruff',0,-2.24,-1.29,4,3,4,-23)
box('jaw','lace',0,-4.02,-1.6,4,4,0,-23)
for s in (-1,1):
 box(H,'pupil',s*1.62,-.39,-11.75,1,1,.5)
 box(H,'tooth',s*2.36,-3.9,-9.11,1,2,1)
 box(H,'silk',s*4.83,-1.61,-4.57,4,5,5,0,s*18)
 box(H,'ruff',s*5.82,-2.22,-1.67,4,8,7,-2,-s*15)
 box(H,'lock',s*5.53,-5.62,-2.14,3,4,4,-9,-s*11)
 box(H,'lace',s*6.43,-5.6,-4.24,4,6,0,0,-s*14)
 box(H,'lid',s*4.08,1.12,-7.16,3,2.5,1,0,-s*8)
 box(H,'silk',s*4.28,2.81,-7.07,4,1.5,2,0,-s*17)
 box(H,'down',s*2.42,4.53,-6.28,4,2,3,9,-s*22)
 box(H,'ruff',s*2.04,6.22,-3.47,3,3,6,18,-s*16)
 b='earL' if s>0 else 'earR'
 box(b,'shade',s*1.3,1,0,3,4,2,0,s*39)
 box(b,'ear',s*1.43,1.29,-.98,2,2,.5,0,s*39)
 # Ram horns run in a broad stepped spiral. Rings have a darker ventral edge.
 b='horns'
 box(b,'root',s*5.42,4.83,-.5,4,5,5,0,s*23)
 for j,(y1,z1,y2,z2,w) in enumerate([(5,-1,9,2,4.5),(9,2,10,6,4.5),(10,6,8,10,4),(8,10,3,12,4),(3,12,-1,11,3.5),(-1,11,-3,7,3),(-3,7,-1,4,2.5),(-1,4,2,3,2),(2,3,3,4,1.5)]):
  length=math.hypot(y2-y1,z2-z1)
  tilt=math.degrees(math.atan2(z2-z1,y1-y2))
  x=s*[7.2,8.9,10.31,11.51,12.3,12.56,12.72,12.75,12.79][j]
  box(b,['root','horn','frost','horn','horn','frost','frost','tip','tip'][j],x,(y1+y2)/2,(z1+z2)/2,w,round(length)+1,w,tilt)
  if j in (1,3,5):
   box(b,'frost',x,(y1+y2)/2,(z1+z2)/2,w+.5,.5,w+.5,tilt)
 box('buds','horn',s*5.18,5.65,.52,3,4,3,23,s*22)
 box('buds','tip',s*5.98,7.48,1.76,2,2,2,35,s*13)
box('grip','horn',0,-.5,0,2,1,2)
box('ring','frost',0,0,0,2.5,1.5,2.5)
box('knob','tip',0,0,0,2,2,2)
box('orbit','iris',0,0,0,2,1.5,.5)
box('focus','pupil',0,0,-.31,1,1.5,.5)
box('focus','white',.38,.45,-.67,.5,.5,.5)
box('aurora','light',0,0,-.13,2.5,2,.5)
box('vapor','white',0,0,0,1,1,1)
# Feet share the native ten-pixel IK chain.
for b in ('hind','front'):
 f=b=='front'
 box(b,'leg',0,-2,.1,7,7,7)
 box(b,'silk',0,-.77,.28,8,5,8)
 box(b,'ruff',0,-4.06,-.3,7,4,8)
 box(b,'lace',0,-5.58,-4.42,7,4,0,-3)
 box(b,'shade',0,-7.01,.22,6,4,6)
 box(b,'leg',0,-8.49,-.69,7 if f else 6.5,3,9 if f else 8)
 box(b,'nose',0,-9.79,.68,4,0.5,3)
 box(b,'silk',0,-7.56,-2.35,6,2,6)
 for x in (-2.28,0,2.28):
  box(b,'coat',x,-8.39,-4.16,2,2,3,-9)
  box(b,'lid',x,-9.8,-2.6,1.5,.5,2)
  box(b,'claw',x,-9.15,-5.57,2 if f else 1.5,1.5,2,-6)
box('guard','metal',0,-4.62,-.2,8,3,9)
src=['package dev.wildbonds.client;','import net.minecraft.client.model.*;',
     '// Generated by scripts/glaciarca123.py. The natural variant uses MontesParts.',
     'final class GlaciarcaParts {','    static ModelPart build(){','        var data=new ModelData();']
for name,lines in parts.items():
 src.append(f'        var {name}=data.getRoot().addChild("{name}",ModelPartBuilder.create(),ModelTransform.NONE);')
 src.extend(lines)
 src.append('')
src+=['        var model=TexturedModelData.of(data,512,512).createModel();']
# UV resolution is double, without moving the parent joint.
for name,lines in parts.items():
 src.append(f'        half(model.getChild("{name}"),{len(lines)});')
src+=['        return model;','    }','    private static void half(ModelPart part,int count){',
      '        for(int i=0;i<count;i++){var c=part.getChild("facet"+i);c.xScale=c.yScale=c.zScale=.5f;}','    }','}']
out.write_text('\n'.join(src)+'\n','utf8')
atlas.save(tex)
print('Glaciarca',sum(map(len,parts.values())),'parts',v+row,'atlas rows')
