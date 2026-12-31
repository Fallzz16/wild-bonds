from pathlib import Path
import sys, subprocess
run=Path(sys.argv[1])
dst=Path(sys.argv[2]).resolve()
data=run/'mod/screenshots'
entries=sys.argv[3:]
names={'ondinha':('Coelho e golfinho','Ondinha'),'cabranha':('Aranha e cabra','Cabranha'),'musgante':('Panda e farejador','Musgante'),'campo':('Cavalo e lhama','Andino'),'cacatua':('Galinha e papagaio','Cacatua'),'voo':('Morcego e abelha','Névoa'),'floresta':('Raposa e lobo','Guará'),'pasto':('Vaca e ovelha','Novelo'),'margem':('Tartaruga e golfinho','Golfinho-de-casco'),'asas':('Abelha e papagaio','Aramel'),'curral':('Cavalo e vaca','Boiadeiro'),'guara':('Guará e guará','Nascimento direto'),'colmeia':('Dois Colmeias','Nascimento direto'),'salto':('Sapo e coelho','Trampolim'),'suinos':('Dois porcos','Nascimento direto'),'favo':('Dois Favos','Nascimento direto'),'novelo':('Dois Novelos','Nascimento direto')}
ass=['''[Script Info]
ScriptType: v4.00+
PlayResX: 960
PlayResY: 540
ScaledBorderAndShadow: yes

[V4+ Styles]
Format: Name, Fontname, Fontsize, PrimaryColour, SecondaryColour, OutlineColour, BackColour, Bold, Italic, Underline, StrikeOut, ScaleX, ScaleY, Spacing, Angle, BorderStyle, Outline, Shadow, Alignment, MarginL, MarginR, MarginV, Encoding
Style: Info,Bahnschrift,14,&H009CE5FF,&H00000000,&H00000000,&H00000000,-1,0,0,0,100,100,1,0,1,0,0,7,0,0,0,1
Style: Text,Bahnschrift,23,&H00F4FCFF,&H00000000,&H00000000,&H00000000,-1,0,0,0,100,100,0,0,1,0,0,7,0,0,0,1

[Events]
Format: Layer, Start, End, Style, Name, MarginL, MarginR, MarginV, Effect, Text''']
paths=[]
def stamp(t):
    return f'{t//72000}:{t//1200%60:02d}:{t//20%60:02d}.{t%20*5:02d}'
for i,e in enumerate(entries):
    key,low,high=e.split(':')
    folder=data
    if '/' in key:
        source,key=key.split('/')
        folder=run.parent/source/'mod/screenshots'
    frames={int(f.stem.split('-')[-1]):f for f in folder.glob(key+'-*.png')}
    start=len(paths)
    lo=max(int(low),min(frames))
    hi=min(int(high),max(frames))
    for t in range(lo,hi+1):
        k=min(frames,key=lambda x:abs(t-x))
        if abs(k-t)<=1: paths.append(frames[k])
    print(key,lo,hi,len([k for k in frames if lo<=k<=hi]),flush=True)
    end=len(paths)
    name,desc=names[key]
    def line(layer,style,txt):
        ass.append(f'Dialogue: {layer},{stamp(start)},{stamp(end)},{style},,0,0,0,,'+r'{\fad(170,190)}'+txt)
    line(0,'Text',r'{\pos(24,460)\1c&H211711&\1a&H30&\p1}m 0 0 l 289 0 289 58 0 58')
    line(1,'Info',r'{\pos(24,460)\p1}m 0 0 l 4 0 4 58 0 58')
    line(2,'Info',r'{\pos(41,468)}'+f'{i+1:02d}    /    '+desc.upper())
    line(2,'Text',r'{\pos(40,485)}'+name)
    line(2,'Info',r'{\an9\pos(933,21)\bord1.25\3c&H221D10&\3a&H58&\1c&HFDFFFF&}WILD BONDS    /    110')
(run/'review.ass').write_text('\n'.join(ass),encoding='utf8')
with subprocess.Popen(['ffmpeg','-hide_banner','-loglevel','error','-y','-f','image2pipe','-vcodec','png','-framerate','20','-i','-','-vf',f'scale=960:540:flags=lanczos,ass=review.ass,fade=t=in:d=0.25,fade=t=out:st={len(paths)/20-.38}:d=.35'.replace('d=.35','d=0.35'),'-pix_fmt','yuv420p','-c:v','libx264','-preset','fast','-crf','18','-movflags','+faststart',str(dst)],cwd=run,stdin=subprocess.PIPE) as proc:
    for path in paths: proc.stdin.write(path.read_bytes())
    proc.stdin.close()
    assert proc.wait()==0
print(dst, len(paths)/20, dst.stat().st_size)