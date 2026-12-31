"""Exporta o guia de consulta local a partir dos dados de reprodução e dos recursos do mod."""
from linhagens74 import *
import sys

lines=(p/'Lineages.java').read_text(encoding='utf8')
lang=json.loads((assets/'lang/pt_br.json').read_text(encoding='utf8'))
foodnames='Trigo|Cogumelo vermelho|Trigo|Cenoura|Cenoura dourada|Trigo|Erva marinha|Cacto|Sementes de flor-tocha|Bacalhau cru|Salmão cru|Bambu|Fungo distorcido|Olho de aranha|Barra de ferro|Fungo carmesim|Fardo de feno|Carne bovina crua|Bacalhau cru|Bagas doces|Cenoura|Sementes de trigo|Dente-de-leão|Olho de aranha|Sementes de melancia|Fardo de feno|Salmão cru|Frango cru|Bola de slime|Olho de aranha fermentado'.split('|')
food=dict(zip(species,foodnames))
offer={
'glaciarca':('Urso-montês','8 blocos de gelo azul para o urso-polar'),
'altaneiro':('Cavalo-serrano','48 penas para o cavalo'),
'coralume':('Golfinho-de-casco','24 fragmentos de prismarinho para o golfinho')}
sea={'ravager':('mosassauro','1 coração do mar'),'polar_bear':('cacharonte','4 fragmentos de eco'),'spider':('aracnolula','32 bolsas de tinta brilhante'),'hoglin':('rasgamar','24 cristais de prismarinho'),'turtle':('nautilarca','8 conchas de náutilo')}
rows=[]
for key,a,b,g,h,t in re.findall(r'new Cross\("(\w+)","(\w+)","(\w+)",(\d),(\d),(\d)\)',lines):
    label=lang['entity.wildbonds.'+key]
    note=''
    if key in offer:
        normal,gift=offer[key]
        note=label+' · '+gift
        label=normal
    wet='dolphin' in (a,b)
    other=a if b=='dolphin' else b
    if wet and other in sea:
        epic,req=sea[other]
        note=lang['entity.wildbonds.'+epic]+' · '+req+' para o golfinho · 3 / 4 / 5 dias'
    rows.append([label,pt[a],pt[b],food[a],food[b],'Piscina' if wet else 'Cercado',f'{g} / {h} / {t}',key,note])
assert len(rows)==435 and len(food)==30
html="""<!doctype html><html lang="pt-BR"><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Wild Bonds · Guia das cruzas</title>
<style>
*{box-sizing:border-box}body{margin:auto;background:#f7f1df;color:#24352d;font:16px/1.5 system-ui}main{max-width:1140px;margin:auto;padding:24px}header{background:#17382e;color:#fff7dd;border-bottom:6px solid #dba049}header b{letter-spacing:.17em;color:#ffce7e;font-size:13px}h1{font:700 clamp(30px,5vw,54px)/1.1 Georgia;margin:13px 0}p{max-width:870px;margin:8px 0}nav{display:flex;gap:10px;flex-wrap:wrap;margin:0 0 15px}input,select,button{padding:12px 14px;border:1px solid #988b68;background:#fffcf1;color:#182d24;border-radius:5px;font:inherit}input{flex:1;min-width:200px}button{cursor:pointer;background:#306044;color:white}article{display:grid;grid-template-columns:minmax(140px,1fr) 1fr 1fr 120px;gap:15px;background:#fffdf6;padding:17px;margin:9px 0;border-left:5px solid #8ba36c;border-radius:4px}small{display:block;color:#66573d;font-size:13px}strong{font:700 20px Georgia}aside{grid-column:1/-1;color:#874b13}article.wet{border-color:#499296}output{display:block;font-weight:700}details{margin:20px 0}summary{cursor:pointer} @media(max-width:760px){article{grid-template-columns:1fr 1fr}main{padding:14px}}
</style>
<header><main><b>WILD BONDS　 /　 ALPHA 74</b><h1>Guia das cruzas</h1>
<p>Encontre um par entre 30 espécies. Cada ficha mostra o alimento dos dois pais e os dias de gestação, incubação e crescimento, nessa ordem.</p></main></header>
<main><nav><input type="search" id="busca" placeholder="Nome, pais ou ingredientes" aria-label="Filtrar cruzas">
<select id="pai" aria-label="Espécie"><option value="">Todas as espécies</option></select>
<select id="tipo" aria-label="Grupo"><option value="">Todos os pares</option><option>Novos</option><option>Piscina</option><option>Cercado</option><option>Com forma épica</option></select>
<button id="limpar">Limpar</button></nav>
<details><summary>Como criar um filhote</summary>
<p>Escolha dois adultos comuns vinculados, macho e fêmea, até oito blocos um do outro. Confira o sexo agachado com a mão vazia. Em pé, dê o ingrediente de cada um em até 30 s, mantendo o primeiro item no mesmo espaço do inventário. Para uma forma épica, entregue a oferta antes dos alimentos.</p>
<p>Use a cesta para levar o ovo ao cercado de 7 × 7 com feno ou musgo, ou à piscina de 5 × 5 × 5 com pepinos-do-mar. Mantenha a mãe a até seis blocos. Nos novos pares aquáticos e nas formas épicas marinhas, a mãe terrestre fica na borda seca. Os prazos contam com a área carregada.</p></details>
<output id="total"></output><section id="result"></section></main>
<script>
const rows=DATA,el=id=>document.getElementById(id),input=el('busca'),animal=el('pai'),kind=el('tipo');
const norm=s=>s.normalize('NFD').replace(/[\u0300-\u036f]/g,'').toLowerCase();
[...new Set(rows.flatMap(x=>x.slice(1,3)))].sort((a,b)=>a.localeCompare(b,'pt')).forEach(x=>animal.add(new Option(x,x)));
function show(){
const terms=norm(input.value).split(/[ +,]+/);let count=0,html='';
rows.forEach(([name,a,b,x,y,where,days,id,extra],j)=>{
if(animal.value&&![a,b].includes(animal.value))return;
if(kind.value==='Novos'&&j<135||kind.value==='Com forma épica'&&!extra||[2,3].includes(kind.selectedIndex)&&kind.value!==where)return;
const all=norm([name,a,b,x,y,id,extra].join(' '));
if(!terms.every(t=>all.includes(t)))return;
count++;
html+='<article class="'+(where==='Piscina'?'wet':'')+'"><div><small>'+(j+1)+' · '+where+(j>=135?' · Nova':'')+'</small><strong>'+name+'</strong></div><div>'+a+'<small>'+x+'</small></div><div>'+b+'<small>'+y+'</small></div><div>'+days+'<small>dias de jogo</small></div>'+(extra?'<aside>Forma épica　'+extra+'</aside>':'')+'</article>';
});
el('result').innerHTML=html;el('total').textContent=count+' de 435 cruzas';
}
for(const a of [input,animal,kind])a.oninput=show;
el('limpar').onclick=()=>{input.value=animal.value=kind.value='';show()};show();
</script></html>"""
html=html.replace('DATA',json.dumps(rows,ensure_ascii=False))


if len(sys.argv)>2:
    import base64
    photos=Path(sys.argv[2])
    frames=[]
    for index in range(1,39):
        image=(photos/f'pares-{index}.png').read_bytes()
        assert image[:8]==b'\x89PNG\r\n\x1a\n'
        frames.append('data:image/png;base64,'+base64.b64encode(image).decode('ascii'))
    html=html.replace('</style>',"""
dialog{width:min(1200px,94vw);max-width:94vw;max-height:95vh;box-sizing:border-box;color:inherit;background:#fffcf1;border:none;border-radius:10px;padding:15px}dialog::backdrop{background:#08231ad9}
dialog nav{align-items:center;margin:0 0 7px}dialog strong{margin-right:auto}
dialog img{width:100%;max-height:68vh;object-fit:contain;display:block;background:#17382e}
#descricao{font-size:15px;line-height:1.5}#descricao b{background:#ffdf92;padding:1px 5px}
.foto{margin-top:8px;display:block;padding:3px 9px;font-size:13px;background:#ecf1de;color:#305439;border-color:#95a489}
#abrir{background:#f4cb7c;color:#18392e;font-weight:700;margin-top:10px}
button:hover{filter:brightness(.92)}
</style>""").replace('</main></header>',"""
<button id="abrir">Ver adultos e filhotes　↗</button></main></header>""")
    html=html.replace('<output id="total">',"""
<dialog id="galeria" aria-labelledby="titulo"><nav><strong id="titulo"></strong>
<button id="antes" aria-label="Foto anterior">←</button><button id="depois" aria-label="Próxima foto">→</button>
<button id="fechar">Fechar</button></nav><img id="cena" alt=""><p id="descricao"></p></dialog>
<output id="total">""")
    html=html.replace("'+name+'</strong></div>", """'+name+'</strong>'+(j>=135?'<button class="foto" data-row="'+j+'">Ver na foto</button>':'')+'</div>""")
    html=html.replace('</script>',"""
const frames=FOTOS;
const destaque=['guara','micelia','pegaso','fenix','jaguaranha','selva','sentinela'];
const gal=el('galeria');
let atual=32;
function foto(i,marcado=-1){
  atual=(i+37)%38+1;
  const cena=el('cena');
  cena.src=frames[atual-1];
  let leg='',titulo='';
  if(atual>=32){
    const [n,a,b]=rows.find(x=>x[7]===destaque[atual-32]);
    titulo=n+' · '+a+' × '+b;
    leg='Adulto à esquerda e filhote à direita.';
  }else if(atual===1){
    titulo='Encontro no campo';
    leg='Da esquerda para a direita, Guará, Pégaso e Jaguaranha com os filhotes.';
  }else{
    const start=135+(atual-2)*10;
    const nomes=(base)=>rows.slice(base,base+5).map(([n],k)=>base+k===marcado?'<b>'+n+'</b>':n).join('　·　');
    titulo=marcado>=0?rows[marcado][0]+' · '+((marcado-start)%5+1)+'º par da esquerda, '+(marcado-start<5?'na frente':'ao fundo'):'Cruzas '+(start+1)+' a '+(start+10);
    leg='Ao fundo　'+nomes(start+5)+'<br>Na frente　'+nomes(start);
  }
  el('titulo').textContent=titulo;
  cena.alt=titulo+' — adultos e filhotes no Wild Bonds';
  el('descricao').innerHTML=leg;
  if(!gal.open)gal.showModal();
}
function localizar(j){
  const pos=destaque.indexOf(rows[j][7]);
  foto(pos<0?2+Math.floor((j-135)/10):32+pos,j);
}
el('abrir').onclick=()=>foto(32);
el('result').onclick=e=>{if(e.target.dataset.row!==undefined)localizar(Number(e.target.dataset.row))};
el('fechar').onclick=()=>gal.close();
el('antes').onclick=()=>foto(atual-1);
el('depois').onclick=()=>foto(atual+1);
gal.onkeydown=e=>{if(e.key==='ArrowLeft')foto(atual-1);if(e.key==='ArrowRight')foto(atual+1)};
</script>""".replace('FOTOS',json.dumps(frames)))
Path(sys.argv[1]).write_text(html,encoding='utf8')
