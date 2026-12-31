"""Pranchas de movimento. Preserva os pixels e mantém o mesmo enquadramento em cada tomada."""
import sys,subprocess
from pathlib import Path
from PIL import Image,ImageFont,ImageDraw,ImageChops
import imageio_ffmpeg
out=Path(sys.argv[2])
run=sys.argv[1]
samples=[
('catnip-baby','Catnip','Filhote   /   Caminhada'),
('ariete','Aríete','Adulto   /   Caminhada'),
('brotinho-baby','Brotinho','Filhote   /   Caminhada'),
('novelo','Novelo','Caminhada'),
('cacador','Caçador','Corrida'),
('latido','Latido','Salto em corrida'),
('abelhara','Abelhara','Voo'),
('aralazao','Aralazão','Voo'),
('abismo','Abismo','Voo'),
('borealia','Boreália','Natação'),
('mosassauro','Mosassauro Abissal','Natação')]
def frames(name,lab):
    return [Image.open(Path('run-lab')/lab/'mod/screenshots'/f'{name}-{i}.png').convert('RGB') for i in range(48)]
bg=(214,228,222)
def window(images):
    boxes=[ImageChops.difference(im,Image.new('RGB',im.size,bg)).getbbox() for im in images]
    l,t,r,b=[(min if i<2 else max)(p[i] for p in boxes) for i in range(4)]
    assert 0<l<r<640 and 0<t<b<480,(l,t,r,b)
    return l,t,r,b
def font(size):
    return ImageFont.truetype('C:/Windows/Fonts/segoeuib.ttf',size)
big,small,label=font(36),font(22),font(18)
def render():
    for idx,(name,title,mode) in enumerate(samples):
        compare=idx<3
        a=frames(name,'motion117ref' if compare else run)
        b=frames(name if compare else name+'-baby',run)
        wa=window(a+b if compare else a)
        wb=wa if compare else window(b)
        board=Image.new('RGB',(1280,720),'#142e2b')
        g=ImageDraw.Draw(board)
        g.text((36,22),title,font=big,fill='#fff0c9')
        g.text((1240,40),mode,font=small,anchor='rm',fill='#9be1c4')
        for x,text in [(0,'Antes   /   116' if compare else 'Adulto'),(640,'Depois   /   117' if compare else 'Filhote')]:
            g.text((x+320,610),text,font=small,anchor='mm',fill='#f0eacb')
        g.text((36,675),'WILD BONDS    /    117                                     WB-A01    •    Laboratório de movimento',font=label,anchor='lm',fill='#a3cfbb')
        g.text((1240,675),f'{idx+1:02d}   /   {len(samples):02d}',font=label,anchor='rm',fill='#a3cfbb')
        for i in range(48):
            for col,(im,(l,t,r,bottom)) in enumerate([(a[i],wa),(b[i],wb)]):
                z=min(560/(r-l),406/(bottom-t))
                panel=im.crop((l,t,r,bottom)).resize((round((r-l)*z),round((bottom-t)*z)),Image.Resampling.NEAREST)
                x=640*col
                g.rectangle((x+3,90,x+636,564),fill=bg)
                board.paste(panel,(x+320-panel.width//2,327-panel.height//2))
            g.rectangle((0,715,round(1280*(48*idx+i+1)/(48*len(samples))),719),fill='#72c7a7')
            if i==34 and idx in (0,1,6):board.save(out/f'{name}-117.png')
            yield board.tobytes()
dest=out/'Wild-Bonds-117.mp4'
with subprocess.Popen([imageio_ffmpeg.get_ffmpeg_exe(),'-loglevel','error','-y','-f','rawvideo','-pix_fmt','rgb24','-s','1280x720','-r','20','-i','-','-an','-vcodec','libx264','-threads','4','-crf','15','-pix_fmt','yuv420p','-movflags','+faststart',str(dest)],stdin=subprocess.PIPE) as proc:
    for buf in render():proc.stdin.write(buf)
    proc.stdin.close()
    assert proc.wait()==0
print(imageio_ffmpeg.count_frames_and_secs(str(dest)))
