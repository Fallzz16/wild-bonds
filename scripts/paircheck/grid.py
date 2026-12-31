import json,sys
from pathlib import Path
from PIL import Image,ImageDraw,ImageFont
base=Path('run-lab')/sys.argv[1]
rows=json.loads((base/'rows.json').read_text())
font=ImageFont.truetype("C:/Windows/Fonts/bahnschrift.ttf",13)
data={}
for f in (base/'masks').glob('*.json'): data.update(json.loads(f.read_text()))
names=[r[1] for r in rows]
if len(sys.argv)>2: names=sys.argv[2:]
for i in range(0,len(names),110):
    out=Image.new("RGB",(1500,11*78),"#1b3a38")
    draw=ImageDraw.Draw(out)
    for j,k in enumerate(names[i:i+110]):
        history=data[k]
        row=next(r for r in rows if r[1]==k)
        when=row[-2] if row[0]>0 else history[int(len(history)*.58)][0]
        tile=Image.open(base/'masks'/f'{k}-{when}.png')
        x=(j%10)*150;y=(j//10)*78
        out.paste(tile.resize((148,63)),(x,y))
        draw.text((x+4,y+63),k,font=font,fill='#ffcb97' if row[0] else 'white')
    out.save(base/f'contacts-{i//110}.jpg',quality=91)