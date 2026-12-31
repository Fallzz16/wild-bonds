"""Monta as capturas integrais da bancada WB-A01, sem interpolação."""
import sys,subprocess
from pathlib import Path
from PIL import Image,ImageFont,ImageDraw,ImageChops
import imageio_ffmpeg
out=Path(sys.argv[2])
folder=Path('run-lab')/sys.argv[1]/'mod/screenshots'
bg=(214,228,222)
def font(size):
    return ImageFont.truetype('C:/Windows/Fonts/segoeuib.ttf',size)
big,small,label=font(36),font(22),font(18)
def render():
    for idx,(name,title,pair) in enumerate([('nevastro','Nevastro','Golem de neve × Golem de ferro'),
            ('morte','Morte','Cavalo-esqueleto × Golem de ferro'),('vigilia','Vigília','Cavalo-zumbi × Cavalo')]):
        board=Image.new('RGB',(1280,720),'#142e2b')
        g=ImageDraw.Draw(board)
        g.text((36,22),title,font=big,fill='#fff0c9')
        g.text((1240,40),pair,font=small,anchor='rm',fill='#9be1c4')
        for x,text in [(0,'Adulto'),(640,'Filhote')]:
            g.text((x+320,608),text,font=small,anchor='mm',fill='#f0eacb')
        g.text((36,675),'WILD BONDS    /    118                  WB-A01    •    Estudo de movimento    •    Escalas independentes',font=label,anchor='lm',fill='#a3cfbb')
        g.text((1240,675),f'{idx+1:02d}   /   03',font=label,anchor='rm',fill='#a3cfbb')
        for i in range(100):
            for x,suffix in [(0,''),(640,'-baby')]:
                im=Image.open(folder/f'{name}{suffix}-{i}.png').convert('RGB')
                l,t,r,b=ImageChops.difference(im,Image.new('RGB',im.size,bg)).getbbox()
                assert l>0 and t>0 and r<640 and b<480,(name,suffix,i,l,t,r,b)
                board.paste(im,(x,86))
            g.rectangle((0,715,round(1280*(100*idx+i+1)/300),719),fill='#72c7a7')
            yield board.tobytes()
dest=out/'Wild-Bonds-118.mp4'
with subprocess.Popen([imageio_ffmpeg.get_ffmpeg_exe(),'-loglevel','error','-y','-f','rawvideo','-pix_fmt','rgb24','-s','1280x720','-r','20','-i','-','-an','-vcodec','libx264','-threads','4','-crf','15','-pix_fmt','yuv420p','-movflags','+faststart',str(dest)],stdin=subprocess.PIPE) as enc:
    for frame in render():enc.stdin.write(frame)
    enc.stdin.close()
    assert enc.wait()==0

# Frente e três quartos capturados pelo cliente, na resolução de origem.
sheet=Image.new('RGB',(1280,564),'#142e2b')
draw=ImageDraw.Draw(sheet)
for x,name,title,i in [(0,'nevastro','Nevastro',4),(640,'morte','Morte',1)]:
    sheet.paste(Image.open(folder/f'{name}-{i}.png'),(x,84))
    draw.text((x+320,40),title,anchor='mm',font=big,fill='#fff0c9')
sheet.save(out/'Nevastro-e-Morte-118.png')
