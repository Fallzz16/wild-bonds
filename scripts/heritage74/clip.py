"""Monta as passagens do laboratório a partir da sequência gravada no jogo."""
from pathlib import Path
import subprocess,sys

directory=Path(sys.argv[1]).resolve()
output=Path(sys.argv[2]).resolve()
names=['Guará','Micélia','Pégaso','Fênix','Jaguaranha','Selva','Sentinela']
rows=[s.split(' | ') for s in Path('docs/CRUZAS-74.md').read_text('utf8').splitlines() if s.startswith('| ')]
parents={r[1]:r[2].replace('-de-ferro',' de ferro').replace('-das-cavernas',' das cavernas') for r in rows if len(r)>3}
sequence=['ffconcat version 1.0']
filters=[
    'drawbox=x=42:y=675:w=615:h=103:color=0x10291F@0.88:t=fill',
    'drawbox=x=42:y=675:w=6:h=103:color=0xEFC578:t=fill',
]
def label(x,y,size,text,color='FFFFFF',bold=False,extra=''):
    font='segoeuib' if bold else 'segoeui'
    filters.append(f"drawtext=fontfile='C\\:/Windows/Fonts/{font}.ttf':fontsize={size}:x={x}:y={y}:fontcolor=0x{color}:text='{text}'{extra}")
count=0
for num,name in enumerate(names,32):
    frames=sorted(directory.glob(f'passo-{num}-*.png'))
    if len(frames)<18:raise ValueError(f'{name} com apenas {len(frames)} quadros')
    available={int(p.stem.split('-')[-1]):p.name for p in frames}
    start=count
    for n in range(9,58):
        key=min(available,key=lambda i:abs(i-n))
        sequence.append(f"file '{available[key]}'")
        count+=1
    when=f":enable='between(n,{start},{count-1})'"
    label(73,692,36,name,'FFF6DE',True,when)
    label(75,739,23,parents[name],'FFD68D',False,when)
    label(586,702,17,f'0{num-31} / 07','D6E0D2',True,when)
    print(name,len(frames))
(directory/'lista.ffconcat').write_text('\n'.join(sequence)+'\n','utf8')
subprocess.run(['ffmpeg','-hide_banner','-loglevel','error','-nostdin','-y',
    '-r','20','-f','concat','-safe','1','-i','lista.ffconcat','-vf',','.join(filters),
    '-an','-pix_fmt','yuv420p','-c:v','libx264','-threads','4','-preset','veryfast','-crf','16','-movflags','+faststart',str(output)],
    cwd=directory,check=True)
