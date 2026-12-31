// Wild Bonds · sprites originais 16 × 16, em coordenadas inteiras. Execute da raiz do projeto.
const fs=require('node:fs'),z=require('node:zlib'),root='src/main/resources/assets/wildbonds/';
function uint(n){const b=Buffer.alloc(4);b.writeUInt32BE(n>>>0);return b}
function chunk(k,d){let b=Buffer.concat([Buffer.from(k),d]);return Buffer.concat([uint(d.length),b,uint(z.crc32(b))])}
function png(path,w,h,get){
 let pixels=Buffer.alloc((w*4+1)*h)
 for(let y=0;y<h;y++)for(let x=0;x<w;x++){let c=get(x,y);if(c)pixels.writeUInt32BE((parseInt(c,16)*256+255)>>>0,y*(w*4+1)+1+4*x)}
 fs.writeFileSync(path,Buffer.concat([Buffer.from('89504e470d0a1a0a','hex'),chunk('IHDR',Buffer.concat([uint(w),uint(h),Buffer.from([8,6,0,0,0])])),chunk('IDAT',z.deflateSync(pixels)),chunk('IEND',Buffer.alloc(0))]))
}
const save=(f,v)=>fs.writeFileSync(root+f+'.json',JSON.stringify(v)+'\n')
const colors={k:'281c20',w:'fff8df',s:'8b6645',o:'57301f',l:'945029',h:'c58241',j:'f5b957',y:'ffe595',p:'efcd8b',e:'fff0bc',c:'be995d',r:'a52b33',v:'5f1a30',a:'3c7147',b:'83bb56',g:'cbe379',u:'28788a',f:'6edecb',t:'195160',n:'354159',i:'85979c',m:'c6d1c7',q:'f4fffd',z:'764985',x:'dda3e7'}
const ramps={
iron:'242733 535965 868a94 b9bfc2 e2e6df fffff6',gold:'471e0d 9c4a0f d58514 f7b623 ffe469 fffac0',diamond:'092f36 086873 0ca7a3 23d8c7 75f5de e4fffe',
netherite:'18151e 382932 51404b 685865 95828b c5afb0',dawn:'501625 962e22 ce5017 f48b20 ffc548 fff296',tide:'101e39 1b4063 226b83 2b9b99 60d6b2 c1ffda'}
const cards={}
function sprite(id,rows,pal={},layer=true){
 let grid=Array.from({length:16},()=>Array(16).fill(null))
 rows=rows.filter(Boolean)
 if(rows.length>16||rows.some(r=>r.length>16))throw Error(id+': '+rows.filter(r=>r.length>16))
 let oy=Math.floor((17-rows.length)/2)
 rows.forEach((r,y)=>[...r].forEach((ch,x)=>{if(ch!=='.')grid[oy+y][Math.floor((16-r.length)/2)+x]=pal[ch]||colors[ch]||(()=>{throw Error(id+ch)})()}))
 cards[id]=grid
 png(root+'textures/item/'+id+'.png',16,16,(x,y)=>grid[y][x])
 if(layer)save('models/item/'+id,{parent:'minecraft:item/generated',textures:{layer0:'wildbonds:item/'+id}})
}
const half={
horse:['..00....','..040.00','..0430ol','..0453lh','.054432o','.0430023','043210o4','0420..04','030..043','00...042','.....030','.....00.'],
camel:['..00....','.0450...','..043000','..054334','.0542000','0431.kol','0320.khj','020..kol','00...043','....0432','....0200','....00..'],
pig:['........','..00....','.0430000','.0544443','04321123','0320..03','032.0034','.0203544','..020232','..043010','...03210','....0012','......00'],
cow:['.0......','040.....','040..000','04300454','.0324432','..00320o','.05430.l','04320..0','0320..04','010..043','.0...032','......02','.......0'],
mooshroom:['...000..','..04530.','.0544340','00433200','04000olh','04300443','.0324320','..00320o','.05430.l','04320..0','0320..04','010..043','.0....02','.......0'],
goat:['..00....','.0450...','0420..00','030..043','.0304321','.04320ol','..020.lh','..040.ko','.0430..0','.0320.04','..020.03','...00..0','.......0'],
golem:['..0000..','.0454300','05443210','043300ol','0420.0hh','0320.004','010..054','.0..0432','....0310','....0432','....0321','.....020','......00'],
polar_bear:['..000...','.0543000','.0432321','00432200','054430ol','04320.lh','0420..ko','0320..04','020..043','.0..0432','....0320','.....020','......00'],
sheep:['....0000','..00wwme','.04500mw','05443300','043220ol','03210.lh','.020..ko','..00.0me','....0wem','....0432','.....032','......00'],
spider:['.00.....','.040..00','..030043','.0040432','04320210','020.0olh','.0.04300','..043054','.0430432','.020.021','..0.0432','....0200','....0...'],
ravager:['00......','040..000','04300453','.0434432','.0032100','05440olh','04320ko0','0430..04','0320.043','010..042','.0..0432','....0200','....00..'],
hoglin:['.....00.','...00430','..054432','.0433200','043210ol','0320..lh','020...ko','0.0..043','.0400432','.0430321','..032020','...00000'],
sniffer:['..000...','.05430..','04322000','03210454','020.0433','.0..0320','...0430l','..0430oh','..0320ol','...02004','...04332','....0210','.....00.'],
dolphin:['......00','.....045','....0432','...04310','.00430ol','054320lh','.0430.ko','..020.04','...0.043','....0432','....0201','....0.00'],
turtle:['....0000','..005443','.0543223','04320334','03204332','02043210','02032104','03201032','.0320021','.0212032','..012001','...00000'],
panda:['.000....','05430000','04320043','03204332','.0043210','..04320o','.04320.l','.0320..0','..020.04','...0.043','.....032','......00'],
strider:['..000...','.0453000','04323443','03204321','020.020o','.0.khlol','...kolhh','...0ko00','..043043','..032032','...02021','....0000'],
flex:['..000...','.0453000','.0432olh','043210lo','0320..00','020..045','.0..0432','...04320','..04320o','..0321oh','...010lo','....0000']
}
// Reflexos no canto superior esquerdo.
for(const [fit,shape]of Object.entries(half))for(const [metal,range]of Object.entries(ramps)){
 let rows=shape.map((left,y)=>{
  let right=[...left].reverse().map(c=>c>='3'&&c<='5'?String(+c-1):c==='h'?'l':c).join('')
  return left+right
 })
 // Couro, fecho e frisos.
 const trim=metal==='dawn'?'y':metal==='tide'?'f':'j'
 rows=rows.map((s,y)=>s.replace(/lhhl|lhll|hlll/g,'h'+trim+'ho').replace(/olll/g,'ohlo'))
 if(metal==='tide'||metal==='dawn'){
  rows=rows.map((row,y)=>y%3===0?row.replace(/32/g,metal==='tide'?'f3':'y3'):row)
 }
 // As correias ligam as ombreiras ao peitoral, mesmo nos moldes estreitos.
 rows=rows.map((r,y)=>y<3||y>=rows.length-3?r:r.replace(/(?<=[0-5])\.{1,4}(?=[0-5])/g,m=>['','o','ol','olo','ollo'][m.length]))
 sprite(fit+'_armor_'+metal,rows,range.split(' '))
}
const books={atlas:'132834 19444a 176462 298f7d 56b9a1',manual:'272717 394223 53692c 74913b a9bf56',bestiario:'381a19 672820 913622 b94929 e67b42',genetica:'241a37 392859 564385 7960ab b290e1',compendio:'17263d 254464 22658b 398aad 64b9d6',montarias:'361a13 682d1c 8f4723 b9662a e9974a',diario:'122b2a 254d46 2e7058 4c9462 88c685',primordiais:'121b38 1a3258 26497c 336aa0 549cc0',manejo:'3c2817 664323 956128 c38739 deb966',guia_criador:'2b1820 531d34 7c2d45 a54151 d86063'}
for(const [id,r] of Object.entries(books)){
 sprite(id,['....0000000000','..0043333333320','.0421433222320','0yj01323222320','02201322222220','03201322222320','03201322232310','02101222322210','0yj01222221100','021001111100ck','010p000000pewk','0cewepewwvrcsk','0hcppccskrvook','.0000000krk00.','........kvk...'],r.split(' '))
}
sprite('prancheta',['.....nnnnn.....','..kkknmqmnkkk..','.khhhniniihhlk.','.khewmmmmweplk.','.khewweewweplk.','.khenniweeaplk.','.kheweeeaaaplk.','.kheiiwwaabplk.','.khewewaabgplk.','.khewwabuwwplk.','.khewabwiiwplk.','.kheebweeeepok.','.khppppppccook.','.kllllllooook.','..kkkkkkkkkkk..'])
sprite('prancheta_atualizada',['.....ttttt.....','..nnntqfftinn..','.nffutftfutin.','.ntqemmmmeeqtn.','.ntweeewewett n.'.replace(' ',''),'.nteeiiteweftn.','.ntweeeweawutn.','.nteiiwwagbttn.','.nteweeagbfutn.','.ntwewagbweutn.','.ntewabwiieutn.','.ntwabeweepttn.','.nufppppccfutn.','.ntuttttttuttn.','..nnnnnnnnnnn..'])
sprite('blueprint_ninho',['...nnnnnnnnnn..','..nqfffuuufqfn.','.nmnnnnnnnnmtn.','.nfutttttttunn.','.nutfwffwfuun..','.nutfuttuhtun..','.nufmuepufuun..','.nutfuppufu tn..'.replace(' ',''),'.nufwffwfutt n..'.replace(' ',''),'.nuutttttttun..','nmfffffffqfftn.','nquunttttnquun.','.nntnnnnnnntn..','..nn.......n...'])
sprite('egg_basket',['.....kkkkk.....','....khhjjlk....','...khlkkkhok...','..khlkkk.khlk..','..kokewekpkkk..','..kkewwecewek..','.kkkewepewepok.','khjjpepcppephlk','kolhhjjhjjhhook','.klolololololk.','.khjjhhhjhhlok.','..khlolololok..','..klhhhhllook..','...kkkkkkkkk...'])
sprite('growth_band',['.....kkkkkk....','...kkhjhhhlk...','..khhlokkohlk..','.khlok....kok..','.kllk...knnxnk.','.kook..knxqxzk.','.khlkkknxqxzkn.','.klhhoknxxzkn..','..klllhjzznhk..','...kkooyjhhlk..','.....kkooolok..','.......kkkkk...'])
sprite('concha_nautilarca',['.....nnnnn.....','...nnqwwwemnn..','..nqqeyyjeewmn.','.nqwjjoohhcemn.','.nwjohnnnnlcmn.','nmwohntffutnsin','nqehnufqtutnmnn','nmchnuftntnuein','niemntutnnuhcin','.ncecntuuthpnn.','.nnmepjhhpmnn..','..ntnmeeminn...','..nffttnnn.....','...ntun........','....nn.........'])
sprite('sun_crown',['.......k.......','......kyk......','.k....kjk....k.','kyk..kywyk..kyk','kjyk.kyjjk.kyjk','kohykyjhjkyyhok','.kjhyjhhhjyhjk.','.khjhktftkhjok.','.koyhyfqfyjhok.','..koyjtf tjhok..'.replace(' ',''),'..khhoohoohok..','...kkkkkkkkk...'])

if(process.argv.includes('--preview')){
const ids=Object.keys(cards);png('build/wb131.png', 12*18*4, Math.ceil(ids.length/12)*18*4,(x,y)=>{x=x>>2;y=y>>2;return cards[ids[Math.floor(y/18)*12+Math.floor(x/18)]]?.[y%18-1]?.[x%18-1]||'979797'})}

// Peças em unidades de 1/16, com UV local aos materiais do jogo.
function box(x,y,z,X,Y,Z,t){
 return {from:[x,y,z],to:[X,Y,Z],faces:Object.fromEntries(['north','south','east','west','up','down'].map(k=>[k,{texture:'#'+t}]))}
}
const mats={wood:'spruce_planks',foot:'stripped_dark_oak_log',oak:'oak_planks',trim:'stripped_spruce_log',band:'dark_oak_planks',cloth:'cyan_wool',paper:'birch_planks',iron:'iron_block',brass:'gold_block',clay:'terracotta',copper:'cut_copper',aged:'weathered_cut_copper',black:'polished_blackstone',obs:'obsidian',gem:'diamond_block',hay:'hay_block_top',straw:'hay_block_side',moss:'moss_block',green:'lime_wool',bone:'bone_block_side',salt:'calcite',water:'blue_ice',grain:'honeycomb_block',linen:'white_wool',red:'red_wool',heat:'shroomlight',coal:'coal_block',stone:'polished_deepslate'}
function model(name,els,extra={}){
 const textures={particle:'minecraft:block/'+mats[els[0].faces.up.texture.slice(1)]}
 for(const b of els)for(const f of Object.values(b.faces)){
   let t=f.texture.slice(1)
   if(!mats[t])throw Error(t)
   textures[t]='minecraft:block/'+mats[t]
 }
 save('models/'+name,{parent:'minecraft:block/block',textures,elements:els,...extra})
}
for(const deluxe of [false,true]){
 let id=deluxe?'prancheta_atualizada':'prancheta'
 let base=deluxe?'obs':'wood',rim=deluxe?'brass':'trim',metal=deluxe?'gem':'iron'
 let e=[box(1,.5,7,15,15,8,base),box(1.8,1.4,8,14.2,14.3,8.22,'linen'),
 box(5.2,13.35,8.22,10.8,14.8,8.9,metal),box(6.5,14.8,7.3,9.5,15.9,8.8,metal),
 box(7.4,15,8.8,8.6,15.5,8.9,'black'),box(2.7,11.6,8.22,13.3,12.9,8.27,deluxe?'aged':'cloth')]
 for(const x of [1,13])for(const y of [.5,13.5])e.push(box(x,y,6.88,x+2,y+1.5,7,rim),box(x,y,8.23,x+2,y+1.5,8.49,rim))
 for(let j=0;j<4;j++){
  let y=9.8-j*2.15
  e.push(box(3,y-.55,8.22,4,y+.45,8.28,j===3?'red':'aged'),box(4.9,y-.26,8.22,[12,10.2,11.4,8.7][j],y+.16,8.27,'foot'))
 }
 if(deluxe)e.push(box(12.6,2.5,8.22,13.35,10.65,8.76,'obs'),box(12.6,9,8.76,13.35,10,8.82,'gem'))
 const held={rotation:[-20,-17,7],translation:[0,1.8,-1.6],scale:[.64,.64,.64]},third={rotation:[-55,0,0],translation:[0,3,1],scale:[.54,.54,.54]}
 model('item/'+id,e,{gui_light:'front',display:{gui:{rotation:[8,-14,-6],scale:[.96,.96,.96]},firstperson_righthand:held,firstperson_lefthand:held,thirdperson_righthand:third,thirdperson_lefthand:third,fixed:{rotation:[0,180,0]},ground:{scale:[.42,.42,.42],translation:[0,2,0]}}})
}
function ring(y,Y,t,o=0,d=1){
 return [box(o,y,o,16-o,Y,o+d,t),box(o,y,16-o-d,16-o,Y,16-o,t),box(o,y,o+d,o+d,Y,16-o-d,t),box(16-o-d,y,o+d,16-o,Y,16-o-d,t)]
}
function legs(y,Y,t,o=0,d=2){
 return [o,16-o-d].flatMap(x=>[o,16-o-d].map(z=>box(x,y,z,x+d,Y,z+d,t)))
}
const block=(name,e)=>model('block/'+name,e)
block('animal_bed',[...legs(0,1,'foot'),box(0,1,0,16,2,16,'trim'),box(.4,2,.4,15.6,3.8,15.6,'red'),box(1.4,3.8,1,14.6,4.45,5.6,'linen'),box(.3,3.8,6,15.7,4,15.7,'cloth'),box(.3,4,12,15.7,4.1,13,'hay')])
block('bancada',[...legs(0,13,'foot',.6,2.4),box(2,2,2,14,3,14,'wood'),box(3,3,4,7,8,12,'cloth'),box(7,3,4.5,9,7.5,11,'red'),box(9,3,4,13,8,12,'straw'),
 box(1,8,1,15,14,15,'wood'),...ring(13,14,'band',.6),box(0,14,0,16,16,16,'trim'),box(.8,16,.8,15.2,16.14,15.2,'cloth'),box(2,16.14,3,11,16.32,13,'linen'),box(3,16.32,4,9,16.39,5,'aged'),box(3,16.32,6,7,16.39,6.5,'foot'),box(12,16.14,3,14.5,18,5.5,'black'),box(12.3,18,3.3,14.2,18.4,5.2,'brass'),box(13,18.4,4,13.6,20,4.5,'linen'),
 ...[.3,15].flatMap(z=>[box(3,9,z,13,12.5,z+.7,'oak'),box(7,10,z===15?15.7:0,9,11,z===15?16:.3,'brass')])])
for(const m of [false,true]){
 block(m?'moss_nest':'straw_nest',[box(0,0,0,16,12,16,m?'moss':'straw'),...ring(3,4,'trim',-.045,.045),...ring(10,11,'band',-.045,.045),...ring(12,16,m?'moss':'hay',0,2),box(2,12,2,14,15.8,14,m?'green':'hay'),...legs(16,16.55,m?'green':'straw',.3,1.6)])
}
for(let i=0;i<4;i++){
 for(const water of [false,true]){
 let t=water?'aged':'trim'
 block((water?'water_trough':'feed_trough')+(i?'_'+i:''),[...legs(0,2,'foot',1),box(.5,2,.5,15.5,3,15.5,'band'),...ring(3,8,'wood',.5,1.5),...ring(8,9,t,0,2),...ring(3.5,4.35,t,.36,.14),...legs(4.35,8,t,.25,1.75),...(i?[box(2,3,2,14,3+i*1.78,14,water?'water':'grain')]:[])])
 }
 let stand=[box(0,0,0,16,2,16,'band'),...legs(3,13,'trim'),...ring(2,3,'wood',0,2),...ring(13,14,'wood',0,2),box(0,14,0,16,16,16,'wood')]
 block('hay_rack'+i,[...stand,...[4,7.5,11].flatMap(x=>[.25,14.75].flatMap(z=>[box(x,3,z,x+1,13,z+1,'oak'),box(z,3,x,z+1,13,x+1,'oak')])),...(i?[box(1.5,2,1.5,14.5,2+i*3.9,14.5,'straw')]:[])])
 block('mineral_lick'+i,[...stand,box(3,2,3,13,4,13,'clay'),box(5,4,5,11,14,11,'foot'),...Array.from({length:i},(_,j)=>box(2,4+j*3.2,2,14,7+j*3.2,14,j===1?'bone':'salt'))])
 block('incubator'+i,[box(0,0,0,16,2,16,'stone'),box(1,2,1,15,14,15,'coal'),...legs(2,3,'copper'),...legs(4,10,'copper'),...ring(3,4,'black'),...ring(10,11,'black'),...ring(11,14,'copper'),box(0,14,0,16,16,16,'stone'),...ring(16,16.25,'aged',1),box(2,16,2,14,16.1,14,'hay'),
 ...[3,7,11].flatMap((x,j)=>[.7,15].flatMap(z=>[box(x,5,z,x+2,9,z+.3,j<i?'heat':'stone'),box(z,5,x,z+.3,9,x+2,j<i?'heat':'stone')]))])
}

sprite('ovo_gestacao',['.....0000.....','....044430....','...05444330...','..0555543320..','..0554434330..','.045534432230.','.054444433320.','05544433423320','05443334333320','04443343322220','03444433232110','02343333222110','.023332221110.','..0112211110..','....000000....'],['342833','825858','ba9181','e8cba7','fff0cd','fffef1'])
const lens=['......kkkkkk..','.....kjyyjjhk.','....kjwfffujhk','....kyqffuutlk','....kjffuutfok','....khfuuutfok','....kluuuuujok','....kkhjjhlok.','...kikkllook..']
sprite('lupa',[...lens,'..kymkkk......','.khjlk........','khlok.........','klok..........','.kk...........'])
sprite('lente',[...lens,'...kkhhjhlk...','.....khhlk....','....kossolk...','...khhyyhhlk..','...koolllook..','....kkkkkkk...'])
sprite('bussola',['.....kkkk.....','....kjyyhk....','....kolllk....','..kkhjjjjhkk..','.kjykkttkkjhk.','khykttuutrklok','kjkttuutrrtkok','kjktuttrrtukok','kjktttmmtttkok','khkttmmttutkok','khktwwtutttkok','kokwwttttttklk','.klkttttttklk.','..klkkkkkklk..','...kollllok...','....kkkkkk....'])
sprite('certificado',['.kkkkkkkkkkkkk','kewwwwwwweeepk','kppppppppppcck','.kweeeeeepckk.','.kweoosssppk..','.kweeeeeepck..','.kweossssepk..','.kweosseepck..','.kweeeeevvvk..','kewwwwevrjrvk.','kppppppvrrrvk.','.kkkkkkkvvvk..','.......krvrk..','.......kvkvk..'])
sprite('pena',['...........kkk','.........kkfgk','.......kkffbtk','......kffgbutk','.....kffgbuutk','....kqfgbutkk.','....kffbtkutk.','...kffbuuutk..','...kfbutttk...','..kgbtttkk....','..kbttkk......','.khkkk........','kjk...........','kk............'])
sprite('ovoscopio',['..kkkkkkkkk..','..khjjjjjhk..','..ktttttttk..','..ktuwqwutk..','..ktqffqutk..','..kuqbfwtuk..','..kuwgbwutk..','..ktfgffutk..','..kttuutttk..','.kkhjjjjjhkk.','khlhhjyhhllok','koolllhlllook','kkkkkkkkkkkkk'])
sprite('regua',['..........kk..','.........kyhk.','........kyjlhk','.......khjjlok','......kyjhhok.','.....kyjhhok..','....khjjlok...','...kyjjhok....','..kyjhhok.....','.khjjlok......','kyjjhok.......','khjhok........','.khok.........','..kk..........'])
sprite('estojo',['....kkkkkk....','...khjjjjhk...','...khkkkkhk...','.kkkhkkkkhkkk.','khlhhhhhhhhllk','kylhyhhhhhhlok','kjlhhhhhhhhlok','klllookkoollok','kolookyjhklook','khlhlkjhlkllok','khlhlokkolllok','klolllllllolok','kookooooookook','.kkkkkkkkkkkk.'])
sprite('marcador',['kkkkkkkkkkk','kjyyyyjjjhk','kllhhhhllok','.krrrrrrvk.','.krjryjrvk.','.krrjjrrvk.','.krrjrrrvk.','.krrjrrrvk.','.krrrrrrvk.','.krrrvrrvk.','.krrvkvvvk.','.krvk.kvvk.','.kvk...kvk.','.kk.....kk.'])
