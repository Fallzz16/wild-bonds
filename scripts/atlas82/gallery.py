from pathlib import Path
import base64, json, sys
folder=Path(sys.argv[1])/'mod/screenshots'
out=Path(sys.argv[2])
pages=[
('arvore','Linhagem de Luna','J → Meus animais → Árvore. Os avós ficam no alto. Brasa e Amora são os pais da Luna. A última fileira reúne os filhotes dela.'),
('filhote','Ramo de Lume','Um clique no retrato do Lume abre o ramo dele. Use Voltar para retornar à Luna ou Ver ficha para consultar os dados do filhote.'),
('sombra','Pista I','No modo Descobrir, cada espécie desconhecida tem um número e uma pista sobre os pais. A silhueta vem do próprio modelo do híbrido.'),
('asas','Pista II','Mire no animal e abra o Atlas com J para descobrir a espécie. Se o catálogo inteiro já estiver visível, clique em Completo para ativar a descoberta.'),
('pegaso','Pista III','As descobertas são individuais. Os registros acompanham o jogador ao fechar e abrir o Atlas.'),
('concha','Mar I','As cinco espécies primordiais também têm silhuetas próprias. Procure por primordiais na busca do Atlas para consultar o grupo.'),
('rasgamar','Mar II','A grande barbatana dorsal já entrega uma parte do mistério. A miniatura à esquerda usa o mesmo modelo da página.'),
('aracnolula','Mar III','Observe os tentáculos junto ao reflexo do sol. Cada recorte acompanha a forma do animal.'),
('mosassauro','Mar IV','O perfil do focinho e da cauda ajuda a distinguir os grandes predadores.'),
('cacharonte','Mar V','O ajuste de escala vale só para a página do Atlas. No oceano, o animal conserva o tamanho original.'),
('ficha','Ficha','Ao abrir a ficha de um dos seus companheiros, o retrato mostra a pelagem e a fase de vida registradas.'),
('livros','Biblioteca','Cada livro recebeu um emblema próprio. Os volumes de referência podem ser consultados no Atlas.'),
('estojo','Instrumentos','A biblioteca também explica como usar as ferramentas de campo.')]
icons=[]
for id in 'atlas manual bestiario genetica compendio montarias diario primordiais manejo lupa lente bussola certificado pena ovoscopio regua estojo marcador prancheta'.split():
    path=Path(__file__).resolve().parents[2]/'src/main/resources/assets/wildbonds/textures/item'/(id+'.png')
    icons.append('<img alt="'+id+'" src="data:image/png;base64,'+base64.b64encode(path.read_bytes()).decode()+'">')
template="""<!doctype html><html lang="pt-BR"><meta charset="utf-8"><meta name="viewport" content="width=device-width, initial-scale=1"><title>Wild Bonds • Atlas 82</title>
<style>
*{box-sizing:border-box}body{margin:0;background:#102523;color:#f8e9cc;font:16px/1.5 system-ui}main{width:min(1150px,94vw);margin:22px auto}header,nav{display:flex;gap:7px;flex-wrap:wrap;align-items:center}header{justify-content:space-between}small{color:#eabd78;font-weight:700;letter-spacing:.15em}h1{font:clamp(32px,5vw,52px) Georgia;margin:9px 0 16px}button{border:1px solid #506259;background:#203d37;color:inherit;font:inherit;padding:6px 12px;cursor:pointer;border-radius:5px}button:hover,button[aria-pressed=true]{background:#e9c184;color:#1b2a22}img{display:block;width:100%;border:1px solid #957c53;margin:14px 0 0}p{margin:0;padding:14px;background:#19332e;color:#f1e3c6}footer{margin:12px 0;color:#a4bfaf;font-size:14px}section{display:flex;flex-wrap:wrap;gap:6px;justify-content:center;padding:15px;background:#e0c796}section img{width:48px;border:0;image-rendering:pixelated;margin:0;transition:transform .12s}section img:hover{transform:scale(1.65);background:#e0c796}h2{font:24px Georgia;margin:20px 0 10px}</style>
<main><header><small>WILD BONDS  /  ALPHA 82</small><small id="count"></small></header><h1>Atlas do Naturalista</h1>
<nav></nav><img alt=""><p></p><h2>Livros e instrumentos</h2><section>ICONS</section><footer>Capturas do laboratório WB-A01 • Use as setas do teclado para trocar de página.</footer></main>
<script>const pages=DATA;let active=0;const e=s=>document.querySelector(s);function pick(i){active=(i+pages.length)%pages.length;let [title,text,url]=pages[active];e("img").src=url;e("img").alt=title;e("p").textContent=text;e("#count").textContent=(active+1)+" / "+pages.length;document.querySelectorAll("button").forEach((b,j)=>b.setAttribute("aria-pressed",active===j))}
pages.forEach(([name],i)=>{let b=document.createElement("button");b.textContent=name;b.onclick=()=>pick(i);e("nav").append(b)});document.onkeydown=ev=>{if(ev.key==="ArrowLeft")pick(active-1);if(ev.key==="ArrowRight")pick(active+1)};pick(0);</script></html>"""
data=[[title,text,"data:image/png;base64,"+base64.b64encode((folder/(id+".png")).read_bytes()).decode()] for id,title,text in pages]
(out/'Atlas-82.html').write_text(template.replace("ICONS","".join(icons),1).replace("const pages=DATA;","const pages="+json.dumps(data)+";",1),encoding='utf8')
