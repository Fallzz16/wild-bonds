from pathlib import Path
from PIL import Image,ImageDraw,ImageFont,ImageChops
import json,sys,zipfile,io
from concurrent.futures import ThreadPoolExecutor
root=Path('docs/atlas-ia-115')
out=Path(sys.argv[2])
out.mkdir(exist_ok=True,parents=True)
current=Path('run-lab')/sys.argv[1]/'mod/screenshots'
rows=json.loads((root/'catalogo.json').read_text('utf8'))
def compose(inputs,single=False):
    h=240 if single else 480
    w=320 if single else 640
    board=Image.new('RGB',(w*2+4,(h+34)*len(inputs)),(25,45,43))
    g=ImageDraw.Draw(board)
    font=ImageFont.truetype('C:/Windows/Fonts/segoeuib.ttf',16)
    for index,(row,baby,q) in enumerate(inputs):
        key=row['filhote' if baby else 'adulto']
        top=(34+h)*index
        for col,path in enumerate([root/key,current/Path(key).name]):
            left=col*(w+4)
            with Image.open(path) as pic:
                assert pic.size==(640,480)
                if single:
                    x,y=q%2*320,q//2*240
                    pic=pic.crop((x,y,x+w,y+h))
                board.paste(pic,(left,top+34))
            label=row['nome']+('  /  Filhote' if baby else '  /  Adulto')
            g.text((left+10,top+5),label,font=font,fill='#fff2c8')
            g.text((left+w-10,top+5),('Antes   115','Depois   116')[col],font=font,anchor='ra',fill=('#cedbd7','#95ead8')[col])
    return board
def compare(row):
    problems=[]
    for stage in ['adulto','filhote']:
        path=root/row[stage]
        with Image.open(path) as a,Image.open(current/path.name) as b:
            if not ImageChops.difference(a.convert('RGB'),b.convert('RGB')).getbbox():problems.append(path.stem)
            for x in (0,320):
                for y in (0,240):
                    frame=b.crop((x,y,x+320,y+240)).convert('RGB')
                    area=ImageChops.difference(frame,Image.new('RGB',frame.size,frame.getpixel((0,0)))).getbbox()
                    if not area or area[0]==0 or area[1]==0 or area[2]==320 or area[3]==240:
                        problems.append('edge:'+path.stem)
    return problems
def sheet(row):
    data=io.BytesIO()
    compose([(row,False,0),(row,True,0)]).save(data,'PNG',compress_level=2)
    return row['id']+'.png',data.getvalue()
names={r['id']:r for r in rows}
for name,items in [('Abelhara',[('abelhara',False,2),('abelhara',True,1)]),
                   ('Detalhes',[('novelo',False,1),('abismo',False,3),('cacador',False,2)])]:
    pic=compose([(names[k],b,q) for k,b,q in items],True)
    pic.resize((pic.width*2,pic.height*2),Image.Resampling.NEAREST).save(out/(name+'-116.png'))
with ThreadPoolExecutor(4) as pool:
    problems=sum(pool.map(compare,rows),[])
    print(len(problems),problems[:45],flush=True)
    if len(sys.argv)>3:
        with zipfile.ZipFile(out/'Wild-Bonds-115-116.zip','w') as z:
            for key,data in pool.map(sheet,rows):z.writestr(key,data)
        print(len(z.namelist()))
