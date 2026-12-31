import io,sys,subprocess,json,re
from pathlib import Path
from PIL import Image,ImageDraw,ImageFont
import numpy as np
out=Path(sys.argv[1])
items={}
for folder in sys.argv[2:]:
    root=Path('run-lab')/folder
    log=Path(folder+'.log').read_text('utf8',errors='replace')
    measurements={}
    for f in (root/'masks').glob('*.json'):measurements.update(json.loads(f.read_text()))
    entries=re.findall(r'WBSTART \d+ \d+ (\w+) (\w+) (\w+) \d+ \d+',log)
    for k,l,r in entries:
        result=re.search('WBEND '+k+r' (\d+) ([1-9]\d*) \d+ true true '+k+' true',log)
        if result and k in measurements: items[k]=(root,r,l,int(result[1]),int(result[2]),measurements[k])
order=re.findall(r'new Cross\("(\w+)"',''.join(Path('src/main/java/dev/wildbonds/persistence/Lineages.java').read_text('utf8').split('public static final List<Cross> ALL =')[1:]))
assert len(order)==len(set(order))==435
assert set(items)==set(order),set(order)-set(items)
lang=json.loads(Path('src/main/resources/assets/wildbonds/lang/pt_br.json').read_text('utf8'))
names=dict(zip('wolf cat fox rabbit chicken bee armadillo parrot llama ocelot bat frog cave_spider cow mooshroom sheep pig horse goat turtle camel sniffer dolphin polar_bear panda strider spider iron_golem hoglin ravager'.split(),'Lobo|Gato|Raposa|Coelho|Galinha|Abelha|Tatu|Papagaio|Lhama|Jaguatirica|Morcego|Sapo|Aranha da caverna|Vaca|Coguvaca|Ovelha|Porco|Cavalo|Cabra|Tartaruga|Camelo|Farejador|Golfinho|Urso-polar|Panda|Lavagante|Aranha|Golem de ferro|Hoglin|Devastador'.split('|')))
def font(n):return ImageFont.truetype('C:/Windows/Fonts/bahnschrift.ttf',n)
big,medium,small,micro=map(font,(25,19,16,14))
def title(k):
    return {'glaciarca':'Urso-montês','altaneiro':'Cavalo-serrano','coralume':'Golfinho-de-casco'}.get(k,lang['entity.wildbonds.'+k])
chapters=Path('run-lab')/sys.argv[2]/'chapters.txt'
with chapters.open('w',encoding='utf8') as file:
    print(';FFMETADATA1',file=file)
    for page,lo in enumerate(range(0,len(order),12)):
        hi=min(lo+12,len(order))
        print('[CHAPTER]','TIMEBASE=1/1000',f'START={page*4200}',f'END={(page+1)*4200}',f'title={lo+1:03d}–{hi:03d}  {title(order[lo])} a {title(order[hi-1])}',sep=chr(10),file=file)
proc=subprocess.Popen(['ffmpeg','-v','error','-y','-f','rawvideo','-video_size','1152x648','-pixel_format','rgb24','-framerate','5','-i','-','-f','ffmetadata','-i',str(chapters),'-map','0:v','-map_chapters','1','-vf','fps=20','-threads','4','-c:v','libx264','-preset','veryfast','-crf','17','-pix_fmt','yuv420p','-movflags','+faststart',str(out)],stdin=subprocess.PIPE)
ink='#12352f'
for page,lo in enumerate(range(0,len(order),12)):
    paper=Image.new('RGB',(1152,648),'#103433')
    pen=ImageDraw.Draw(paper)
    pen.text((20,12),'WILD BONDS',fill='#f3c884',font=big)
    pen.text((202,17),'Cortejos   /   435 cruzas',fill='white',font=medium)
    pen.text((1130,18),f'WB-A01     /     {page+1:02d} de 37',fill='#f6e4be',font=medium,anchor='ra')
    cells=[]
    for j,k in enumerate(order[lo:lo+12]):
        x=8+285*(j%4)+(142 if lo==432 else 0);y=54+195*(j//4)+(195 if lo==432 else 0)
        root,l,r,hit,stop,hist=items[k]
        pen.rectangle((x,y,x+279,y+189),fill='#fbefd4')
        pen.text((x+10,y+125),f'{1+lo+j:03d}',font=medium,fill='#9b5b31')
        label=title(k)
        pen.text((x+53,y+125),label,font=medium,fill=ink)
        pair=names[l]+'  ×  '+names[r]
        pen.text((x+11,y+156),pair,font=small if small.getlength(pair)<257 else micro,fill='#495c4b')
        cells.append((x,y,root,k,hit,stop,hist))
    for n in range(21):
        for x,y,root,k,hit,stop,hist in cells:
            t=round(np.interp(n,[0,6,19,20],[5,hit+3,stop+2,stop+7]))
            actual=min(hist,key=lambda r:abs(t-r[0]))[0]
            tile=Image.open(root/'masks'/f'{k}-{actual}.png')
            paper.paste(tile,(x,y))
        pen.rectangle((8,646,8+int(1135*(n+1)/21),647),fill='#dcad68')
        proc.stdin.write(paper.tobytes())
    if page%5==0: print(page+1,'/37',flush=True)
proc.stdin.close()
assert proc.wait()==0
print(out.stat().st_size)