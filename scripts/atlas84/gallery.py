from pathlib import Path
import base64, json, sys
folder=Path(sys.argv[1])/'mod/screenshots'
out=Path(sys.argv[2])
pages=[
('oficina','Primeiro passo','Antes de fabricar o Atlas, J abre a oficina. Combine um livro, uma pena e uma bola de argila no inventário.'),
('receita','Receita','O Atlas já está pronto. Consulte o que falta para o Tratado de Genética. A grade de 2×2 serve para os nove livros.'),
('genetica','Primeiro volume','Depois de fabricar o tratado, a leitura fica disponível mesmo quando o livro está guardado.'),
('legado','Livro recebido','Use um exemplar que você já possui para registrá-lo. Vale também para livros recebidos de outro jogador.'),
('diario','Diário','O diário pede uma bolsa de tinta e papel, além do livro comum. Procure lulas e cana-de-açúcar num rio.'),
('acervo','Acervo completo','Os oito volumes podem ser fabricados em qualquer ordem. O registro de leitura é pessoal e fica salvo no mundo.')]
icons=[]
for id in 'atlas manual bestiario genetica compendio montarias diario primordiais manejo lupa lente bussola certificado pena ovoscopio regua estojo marcador prancheta'.split():
    path=Path(__file__).resolve().parents[2]/'src/main/resources/assets/wildbonds/textures/item'/(id+'.png')
    icons.append('<img alt="'+id+'" src="data:image/png;base64,'+base64.b64encode(path.read_bytes()).decode()+'">')
from html import escape
manual=(Path(__file__).resolve().parents[2]/'00_COMECE_AQUI.md').read_text('utf8')
rows=manual.split('## Oficina de livros',1)[1].split('## ',1)[0].splitlines()
table='<table>'
for j,line in enumerate(r for r in rows if r.startswith('|') and not r.startswith('| ---')):
    tag='td' if j else 'th'
    table+='<tr>'+''.join('<'+tag+'>'+escape(cell.strip())+'</'+tag+'>' for cell in line.split('|')[1:-1])+'</tr>'
table+='</table>'
template="""<!doctype html><html lang="pt-BR"><meta charset="utf-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Wild Bonds • Atlas 84</title>
<style>
*{box-sizing:border-box}body{margin:0;background:#102523;color:#f8e9cc;font:16px/1.5 system-ui}main{width:min(1150px,94vw);margin:22px auto}header,nav{display:flex;gap:7px;flex-wrap:wrap;align-items:center}header{justify-content:space-between}small{color:#eabd78;font-weight:700;letter-spacing:.15em}h1{font:clamp(32px,5vw,52px) Georgia;margin:9px 0 16px}button{border:1px solid #506259;background:#203d37;color:inherit;font:inherit;padding:6px 12px;cursor:pointer;border-radius:5px}button:hover,button[aria-pressed=true]{background:#e9c184;color:#1b2a22}img{display:block;width:100%;border:1px solid #957c53;margin:14px 0 0}p{margin:0;padding:14px;background:#19332e;color:#f1e3c6}footer{margin:12px 0;color:#a4bfaf;font-size:14px}section{display:flex;flex-wrap:wrap;gap:16px;justify-content:center;padding:15px;background:#e0c796}section img{width:64px;border:0;image-rendering:pixelated;margin:0;transition:transform .12s}section img:hover{transform:scale(1.65);background:#e0c796}h2{font:24px Georgia;margin:20px 0 10px}table{border-collapse:collapse;width:100%;text-align:left}th,td{border-bottom:1px solid #415751;padding:6px}th{color:#eabd78}tr:hover{background:#19332e}article{overflow:auto}section img{width:48px}</style>
<main><header><small>WILD BONDS  /  ALPHA 84</small><small id="count"></small></header><h1>Oficina de livros</h1>
<nav></nav><img alt=""><p></p><h2>Receitas da grade 2×2</h2><p>Junte um livro comum aos dois materiais indicados, em qualquer ordem.</p><article>TABLE</article><h2>Livros e instrumentos · 16×16</h2><section>ICONS</section><footer>Capturas do laboratório WB-A01 • Use as setas do teclado para trocar de página.</footer></main>
<script>const pages=DATA;let active=0;const e=s=>document.querySelector(s);function pick(i){active=(i+pages.length)%pages.length;let [title,text,url]=pages[active];e("img").src=url;e("img").alt=title;e("p").textContent=text;e("#count").textContent=(active+1)+" / "+pages.length;document.querySelectorAll("button").forEach((b,j)=>b.setAttribute("aria-pressed",active===j))}
pages.forEach(([name],i)=>{let b=document.createElement("button");b.textContent=name;b.onclick=()=>pick(i);e("nav").append(b)});document.onkeydown=ev=>{if(ev.key==="ArrowLeft")pick(active-1);if(ev.key==="ArrowRight")pick(active+1)};pick(0);</script></html>"""
data=[[title,text,"data:image/png;base64,"+base64.b64encode((folder/(id+".png")).read_bytes()).decode()] for id,title,text in pages]
(out/'Atlas-84.html').write_text(template.replace("TABLE",table,1).replace("ICONS","".join(icons[:9])+"</section><section>"+"".join(icons[9:]),1).replace("const pages=DATA;","const pages="+json.dumps(data)+";",1),encoding='utf8')
