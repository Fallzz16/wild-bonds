from pathlib import Path
import json,re
from PIL import Image,ImageDraw
root=Path('src/main/resources')
a=root/'assets/wildbonds'
data=root/'data/wildbonds'
src=Path('src/main/java/dev/wildbonds/persistence/Atlas.java').read_text('utf8')
def values(k):return re.search(k+r'=\{(.*?)\};',src)[1].replace('"','').split(',')
ids,names=values('IDS'),values('NAMES')
def save(file,obj):
 file.parent.mkdir(parents=True,exist_ok=True)
 file.write_text(json.dumps(obj,ensure_ascii=False,indent=2)+'\n','utf8')
d=a/'textures/item'
d.mkdir(parents=True,exist_ok=True)
colors='185a55 49643e 893f31 215470 ad612a 684333 59413e 40395f 9a743f'.split()
gold='#ffc76c'; light='#ffedac'; ink='#281b22'; copper='#a75b32';mint='#75e4ce'
marks=['0111001010111110101001110','0001100111011101110010000','0101010101000000111011111','1000101110001000111010001','0010001110011101101111111','0000100010001001100001100','0000100011001110111010100','0010001010111110101000100','0010001110111110101001110']
for i,id in enumerate(ids):
 im=Image.new('RGBA',(16,16))
 g=ImageDraw.Draw(im)
 R=g.rectangle;L=g.line;P=g.polygon
 if i<9 or i in (12,16,18):
  R((1,1,13,14),ink);R((2,2,14,13),ink);R((3,12,13,13),'#e5c487')
  R((2,2,13,11),'#'+(colors[i] if i<9 else '774433'))
  L((3,2,3,11),copper);L((4,2,4,11),ink);L((5,2,12,2),gold)
  for x in [2,12]:
   for y in [2,10]:R((x,y,x+1,y+1),gold)
  if i<9:
   for k,v in enumerate(marks[i]):
    if v=='1':g.point((6+k%5,4+k//5),mint if i in (0,3,7) else light)
   L((10,12,10,15), '#ce4733')
  elif i==12:R((5,3,12,10),light);L((6,5,10,5),copper);g.ellipse((8,7,11,11),'#c73936')
  elif i==16:R((2,6,13,8),ink);R((6,6,9,9),gold);R((7,7,8,8),ink)
  else:R((5,3,12,10),light);R((7,1,10,3),'#a5a69d');[L((6,y,10,y),ink) for y in (5,7,9)]
 elif i in (9,10,11,14):
  if i==9:L((2,14,10,6),ink,4);L((2,14,10,6),copper,2)
  if i==14:R((3,11,12,14),ink);R((4,11,11,13),gold)
  x,y=(10,5) if i==9 else (8,7)
  for rr,cl in [(5 if i==9 else 6,ink),(4 if i==9 else 5,gold),(3 if i==9 else 4,'#205062'),(2 if i==9 else 3,[mint,'#c382fd','#354659',0,0,light][i-9])]:g.ellipse((x-rr,y-rr,x+rr,y+rr),cl)
  L((x-2,y,x,y-2),'white')
  if i==11:P([(5,10),(8,6),(11,4),(9,9)],'#ff6043')
  if i==10:L((6,5,10,9,6,9,10,5),light)
 elif i==13:P([(2,14),(5,5),(13,1),(12,8)],mint,ink);L((2,14,11,4),copper)
 elif i==15:
  L((2,13,13,2),ink,6);L((2,13,13,2),gold,4)
  for k in range(3,14,2):L((k,14-k,k+1,15-k),copper)
 elif i==17:P([(5,1),(11,1),(11,15),(8,12),(5,15)],'#c34530',ink);R((6,3,10,5),gold)
 else:continue
 im.save(d/(id+'.png'))
 save(a/f'models/item/{id}.json',dict(parent='minecraft:item/generated',textures={'layer0':'wildbonds:item/'+id}))
volumes=['feather clay_ball','dandelion wheat_seeds','bone leather','copper_ingot lapis_lazuli',
         'wheat egg','flint leather','ink_sac paper','kelp cod','brick stick']
tools="glass_pane tinted_glass redstone paper glow_ink_sac torch stick rabbit_hide string oak_slab crafting_table".split()
for i,id in enumerate(ids):
 items=['book',*volumes[i].split()] if i<9 else ['copper_ingot',tools[i-9]]
 if i==19:items+=['book','oak_slab']
 save(data/f'recipe/{id}.json',dict(type='minecraft:crafting_shapeless',category='misc',ingredients=[{'item':'minecraft:'+s} for s in items],result=dict(id='wildbonds:'+id,count=1)))
 if i<9:
  # Registra a receita no livro vanilla. O acesso ao texto depende do item real.
  recipe='wildbonds:'+id
  save(data/f'advancement/recipes/misc/{id}.json',dict(parent='minecraft:recipes/root',
    criteria=dict(book=dict(trigger='minecraft:inventory_changed',conditions=dict(items=[dict(items='minecraft:book')])),
                  known=dict(trigger='minecraft:recipe_unlocked',conditions=dict(recipe=recipe))),
    requirements=[['book','known']],rewards=dict(recipes=[recipe])))
for lang in ['pt_br']:
 f=a/f'lang/{lang}.json'
 obj=json.loads(f.read_text('utf8')) if f.exists() else {}
 for id,name in zip(ids,names):obj[('block' if id=='bancada' else 'item')+'.wildbonds.'+id]=name
 obj['key.wildbonds.atlas']='Abrir Atlas de Wild Bonds'
 save(f,obj)
def box(x,y,z,u,v,w,t):
 return dict(zip(['from','to','faces'],[[x,y,z],[u,v,w],{side:{'texture':'#'+t} for side in 'up down north south east west'.split()}]))
elements=[box(x,0,z,x+3,12,z+3,'wood') for x in (1,12) for z in (1,12)]
elements+=[box(0,11,0,16,13,16,'oak'),box(1,6,1,15,11,15,'wood'),box(2,7,0,14,10,16,'oak'),box(6,8,0,10,9,16,'metal'),box(2,13,3,9,14,12,'red'),box(3,14,4,9,15,11,'paper'),box(2,15,3,9,16,12,'red'),box(11,13,9,14,15,12,'metal'),box(12,15,10,13,16,11,'blue')]
save(a/'models/block/bancada.json',dict(parent='minecraft:block/block',textures={k:'minecraft:block/'+v for k,v in dict(particle='spruce_planks',wood='dark_oak_planks',oak='spruce_planks',metal='cut_copper',red='red_terracotta',paper='birch_planks',blue='prismarine').items()},elements=elements))
save(a/'blockstates/bancada.json',{'variants':{'':{'model':'wildbonds:block/bancada'}}})
save(a/'models/item/bancada.json',{'parent':'wildbonds:block/bancada'})
save(data/'loot_table/blocks/bancada.json',{'type':'minecraft:block','pools':[{'rolls':1,'entries':[{'type':'minecraft:item','name':'wildbonds:bancada'}],'conditions':[{'condition':'minecraft:survives_explosion'}]}]})

# O gerador de 32 px também repõe os ícones dos volumes e instrumentos.
import runpy
runpy.run_path(str(Path(__file__).with_name('naturalista82.py')))
