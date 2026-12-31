from pathlib import Path
import base64, json, sys, re
from shutil import copyfile

here = Path(__file__).resolve().parent
before, after, out = map(Path, sys.argv[1:4])
hue = "--hue" in sys.argv[4:]
def shot(directory, index):
    return directory / 'mod' / 'screenshots' / f'pares-{index}.png'

photos = [['data:image/png;base64,' + base64.b64encode(shot(d, i).read_bytes()).decode()
           for d in (before, after)] for i in range(32, 39)]
template = (here / 'caderno.html.in').read_text('utf8')
version = 79 if hue else 78
if hue:
    template = (template.replace("ALPHA 78", "ALPHA 79").replace("Protocolo 48", "Protocolo 49")
        .replace("Sem variações", "Textura base").replace("Com variações", "Matiz herdada")
        .replace("um exemplar melânico, um natural e um albino", "três exemplares de pigmentação natural com −34°, 0° e +34° de rotação de matiz")
        .replace("Caderno de linhagens", "Matizes e linhagens")
        .replace("<section>", """<section style="margin-bottom:16px"><h2>Da primeira cruza à próxima geração</h2>
<p>Lobo × raposa → ovo de guará. Guará × guará → nascimento direto de um guará.</p>
Use <code>/vinculos dna</code> para encontrar um macho e uma fêmea adultos da mesma espécie. Aproxime os dois a até oito blocos e ofereça a cada um o alimento indicado em até 30 segundos, sem Shift. Deixe a primeira porção na mesma posição do inventário até o par confirmar.</section><section>"""))
if "--samples" in sys.argv:
    version=80
    log=Path(sys.argv[sys.argv.index("--samples")+1]).read_text("utf8",errors="replace")
    rows=re.findall(r"WB_HUE (\d+) (\d+) (-?\d+) (-?\d+) (-?\d+)",log)
    samples=[[None]*3 for _ in range(7)]
    for row in rows:
        stage,pos,base,shift,angle=map(int,row)
        assert base+shift==angle and abs(angle)<=28
        samples[stage-32][pos]=[base,shift,angle]
    assert all(all(row) for row in samples)
    template=template.replace("ALPHA 79","ALPHA 80").replace("Protocolo 49","Protocolo 50")
    template=template.replace("Três exemplares selecionados por pigmentação","Três indivíduos aleatórios")
    template=template.replace("Matiz herdada","Matiz individual")
    start=template.index("<p>Arraste")
    end=template.index("</p>",start)
    template=template[:start]+"""<div id="values" style="display:grid;grid-template-columns:repeat(3,1fr);text-align:center;margin-top:12px;gap:8px"></div>
<p>As colunas seguem a ordem dos animais na foto com as variações ligadas. Cada um recebeu uma identidade aleatória, sem seleção pela cor. Arraste a barra para ver a textura de referência em outros exemplares da mesma espécie.</p>
<p>O tom de família vem dos genes. O sorteio individual favorece diferenças pequenas e permanece fixo. O limite total é de 28° em cada direção."""+template[end:]
    template=template.replace("function select(i){","""const samples="""+json.dumps(samples)+""";
const deg=n=>(n>0?'+':'')+n+'°';
function select(i){
el('#values').innerHTML=samples[i].map(([base,shift,total])=>'<section><b>'+deg(total)+'</b><br>Base '+deg(base)+'<br>Sorteio '+deg(shift)+'</section>').join('');
""")
out.mkdir(exist_ok=True)
(out / f'Linhagens-{version}.html').write_text(template.replace("PHOTOS", json.dumps(photos)), encoding='utf8')
copyfile(shot(after, 32), out / f'Guara-{version}.png')
