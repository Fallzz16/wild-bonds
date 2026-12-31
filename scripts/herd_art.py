"""Gera os 15 conjuntos de armadura do Wild Bonds. Execute com Python 3 a partir desta pasta."""
import json
from golem_art import root,assets,client,metals,layout,texel,png,texture,palette

# Espécie, nome em português, componente central, cor do esmalte, emblema bordado.
specs = {
    "cow": ("vaca","wheat","ffb331","00100 10100 01101 00110 00100"),
    "mooshroom": ("coguvaca","red_mushroom","ff5147","01110 11011 11111 00100 01110"),
    "panda": ("panda","bamboo","58d996","00111 10100 11101 00111 00100"),
    "hoglin": ("hoglin","crimson_fungus","ff5241","10001 10101 01110 00100 01110"),
    "spider": ("aranha","string","e55bff","10101 01110 11111 01110 10101"),
    "ravager": ("devastador","emerald","f04e38","10101 11111 01110 01010 00100"),
    "sniffer": ("farejador","torchflower_seeds","ff9952","01010 11111 01110 10101 01110"),
    "sheep": ("ovelha","white_wool","ffa0cc","01110 10001 10101 10011 01100"),
    "goat": ("cabra","goat_horn","68dfff","00100 01110 11011 10001 11111"),
    "turtle": ("tartaruga","turtle_scute","47ec96","01110 10001 10101 10001 01110"),
    "dolphin": ("golfinho","prismarine_crystals","48eafa","00011 00100 10101 01010 00000"),
    "horse": ("cavalo","golden_carrot","627fff","10001 10001 10101 10001 01110"),
    "camel": ("camelo","cactus","ef7953","00100 01110 11011 01110 00100"),
    "pig": ("porco","carrot","ff8c52","01011 00110 01110 11100 10000"),
    "strider": ("strider","warped_fungus","ff751e","00010 01110 01101 11011 01110")
}
# Perfis dos ícones da aba Combate, em pixels. Chifres, orelhas e coroas mudam a silhueta.
outlines = {
    "cow":["..H......H..","..HMMMMMMH..","MMSSSSSSSSMM","..SDDDDDD..."],
    "mooshroom":["..RRR..RRR..",".RHRRRRRRHR.","..SSSMMSSS..","MMSSSSSSSSMM"],
    "panda":[".DDD....DDD.",".DSDMMMMDSD.","..MSSSSSSM..",".MSSDDDDSSM."],
    "hoglin":["M..........M","SM..RRRR..MS","DSMMMMMMMMSD",".DSSSSSSSSD."],
    "spider":["M...M..M...M",".MM.MMMM.MM.","DSSSSSSSSSSD",".DDRRRRRRDD."],
    "ravager":["H..........H","MM..MMMM..MM","SSMMSSSSMMSS","DDSSDDDDSSDD"],
    "sniffer":["...R.RR.R...","..RRRMMRRR..","RRSSSSSSSSRR","SSSDDDDDDSSS"],
    "sheep":["....MMMM....","..MMSSSSMM..",".MSSMMMMSSM.","MSSMDDDDMSSM"],
    "goat":["..H......H..","..MM....MM..","...MS..SM...","..MMSSSSMM.."],
    "turtle":["....MMMM....","..MMMRRMMM..",".MRRMMMMRRM.","MSSSSSSSSSSM"],
    "dolphin":[".....M......",".....MM.....","....MSSM....","...MSSSSM..."],
    "horse":["..M......M..","..SM.RR.MS..","..DMRRRRMD..","...SMRRMS..."],
    "camel":["...M....M...","..MSM..MSM..",".MSSSMMSSSM.",".DSDDRRDDSD."],
    "pig":[".MM......MM.",".MSSMMMMSSM.","..SSSRRSSS..","..DSSSSSSD.."],
    "strider":["....R..R....",".M.RRMRRR.M.","..MSSSSSSM..","SMSSDDDDSSMS"]
}
def icon(kind):
    glyph=specs[kind][3].split()
    field=outlines[kind]+[".MSSDDDDDSS."]
    field+=[".SS"+("D" if i in (0,4) else "S")+line.replace("0","D").replace("1","R")+"SS." for i,line in enumerate(glyph)]
    field+=["..DSMMMMSSD.","...SSRRSS...","....SDDS....",".....DD....."]
    grid=[list("................")]+[list(".."+line+"..") for line in field]+[list("................")]
    assert all(len(line)==16 for line in grid)
    colors={"M":"6","D":"1","S":"4","R":"a","H":"7"}
    out=[]
    for y,row in enumerate(grid):
        pixels=[]
        for x,c in enumerate(row):
            if c==".":
                border=any(0<=i<16 and 0<=j<16 and grid[j][i]!="." for i,j in [(y-1,x),(y,x+1),(y+1,x),(y,x-1)])
                pixels.append("X" if border else ".")
            else:
                k=colors[c]
                if c=="S" and x<6: k="5"
                if c=="S" and x>=10: k="3"
                if c=="M" and x<7: k="7"
                if c=="R" and x<6: k="c"
                pixels.append(k)
        out.append(pixels)
    return out

def colors(kind,metal):
    c=palette(metal)
    rgb=bytes.fromhex(specs[kind][2])
    c['a']=specs[kind][2]
    c['c']=bytes(min(255,round(t*.65+95)) for t in rgb).hex()
    c['e']=bytes(round(t*.47) for t in rgb).hex()
    return c

def paint(kind):
    glyph=specs[kind][3].split()
    def pixel(metal,finish,face,x,y,w,h):
        if finish=="badge" and w==7 and h==7:
            if x in (0,6) or y in (0,6): return "g" if (x+y)%3 else "h"
            return "a" if glyph[y-1][x-1]=="1" else "0"
        if finish=="lining":
            if x in (0,w-1): return "e"
            if y==0: return "o"
            return "c" if (x+y)%5==0 else "a"
        if finish=="trim":
            if h==1: return "6" if x%3 else "g"
            if y==0: return "g" if x%4==1 else "5"
            if y==h-1: return "1"
            return "a" if x%3 else "e"
        if finish=="gem" and min(w,h)>=3:
            if x==0 or x==w-1 or y==0 or y==h-1: return "h" if y==0 else "o"
            return "c" if x==1 else "a"
        if finish=="scale" and w>=5 and h>=3:
            if y==h-1: return "1"
            if x%4==0: return "2"
            return "6" if (x+y)%4==2 else "4"
        return texel(metal,finish,face,x,y,w,h)
    return pixel

# Unidades em pixels locais da articulação. Nos troncos de quadrúpedes o eixo Z aponta para a cauda.
def forge(kind):
    parts={}
    def box(name,finish,x,y,z,w,h,d):
        parts.setdefault(name,[]).append((finish,round(x,3),round(y,3),round(z,3),w,h,d))
    def pair(name,finish,x,y,z,w,h,d):
        for a in (x,-x-w): box(name,finish,a,y,z,w,h,d)
    def center(name,finish,y,z,w,h,d):
        box(name,finish,-w/2,y,z,w,h,d)
    def helm(width,y,z,depth,drop,band="head"):
        # Testeira com abertura central para olhos, orelhas e focinho.
        center(band,"steel",y-1.16,z-.28,width+1,2,depth)
        center(band,"edge",y-.45,z-.8,width+2,1,2)
        center(band,"gem",y-1.56,z-1.08,3,3,1)
        pair(band,"steel",width/2-.09,y+.38,z+1.25,1,drop,max(2,depth-2))
        pair(band,"trim",width/2+.04,y+drop-.55,z+1,1,2,max(2,depth-1))
    def cuff(name,w,d,y,h,x=0,z=0):
        box(name,"steel",x-w/2-.5,y,z-d/2-.5,w+1,h,d+1)
        box(name,"edge",x-w/2-.65,y-.4,z-d/2-.58,w+1,h//3+1,d+1)
        box(name,"lining",x-w/2-.5,y+h-.01,z-d/2-.65,w+1,1,d+1)
        box(name,"gem",x-1.5,y+.32,z-d/2-1,3,3,1)
    def sides(w,top,front,length,h,span=5,band="body",gap=0,badge=True):
        # Ombros, peitoral e quartos separados por uma cinta abaixo dos estribos.
        r=w/2
        pair(band,"belt",r-.36,top+h*.4,front+.15,1,max(3,h//2),length)
        for i,z in enumerate((front,front+length-span)):
            pair(band,"dark",r-.42,top+.1,z,1,h,span)
            pair(band,"steel",r+.28,top+.62,z-.08,1,h-2,span)
            pair(band,"trim",r+.48,top+h-2.28,z-.23,1,2,span)
            pair(band,"ridge",r-1.65,top-.52,z+.02,3,2,span)
            if i==1 and span>=7 and badge:
                pair(band,"badge",r+.65,top+(h-7)*.5,z+(span-7)/2,1,7,7)
        center(band,"dark",top+.5,front-.5,w,h-1,1)
        center(band,"steel",top+1.05,front-.9,w-1,h-2,1)
        center(band,"trim",top+h-2,front-1.08,w+1,2,1)
        if h>=7: center(band,"badge",top+(h-7)/2,front-1.42,7,7,1)
        center(band,"ridge",top-.55,front+length-span+.1,w,1,span)
        center(band,"edge",top+1,front+length-.55,w,2,1)
        for z in range(front+span+gap,front+length-span,4):
            pair(band,"scale",r+.03,top+h-3.5,z,1,4,4)
    def plume(band,y,z,n=3):
        for i in range(n): center(band,"lining",y-i*.65,z+i*1.5,2,2+i,2)
    def bosses(band,x,y,z):
        pair(band,"edge",x,y,z,2,3,4)
        pair(band,"gem",x+1.12,y+.15,z+.23,1,3,3)
    if kind in ("cow","mooshroom"):
        # Peitoral campestre com sino ou baldaquinos de cogumelo nos quadris.
        sides(12,-3,-10,18,10,5)
        helm(8,-4,-6,5,4)
        cuff("leg",4,4,4,5)
        pair("head","edge",4.02,-4.15,-4.25,1,2,2)
        if kind=="cow":
            center("body","belt",5,-10.75,2,3,1)
            center("body","gem",7.4,-11.5,4,3,3)
            pair("body","lining",6.04,1,4,1,7,3)
            pair("body","edge",6.32,6,4,1,2,3)
        else:
            for z in (-8,5):
                pair("body","lining",6.6,-2.55,z-1,2,2,4)
                pair("body","gem",7,-1.42,z-.5,1,3,3)
            center("body","badge",-.5,7.6,7,7,1)
    elif kind=="sheep":
        # A lã altera a largura do colete e da testeira quando a ovelha é tosquiada.
        sides(8,1,-10,16,6,5)
        sides(12,-.9,-11,19,10,6,"wool")
        helm(6,-4,-6,6,3)
        helm(7,-4.6,-6,6,3,"hood")
        cuff("leg",4,4,6.7,4)
        for name,w,y in [("body",4,4),("wool",6,6)]:
            for i in range(4):
                pair(name,"lining",w+.22,y+i%2,-8+4*i,1,3,3)
                pair(name,"edge",w+.38,y+2.6+i%2,-7.5+4*i,1,1,2)
    elif kind=="goat":
        # Elmo de investida entre os chifres. O protetor do focinho acompanha o osso inclinado.
        sides(11,-17.8,-8,16,13,5)
        center("body","ridge",-18.82,-8,9,2,5)
        pair("body","edge",5.25,-14.65,-8.4,2,4,5)
        pair("body","gem",6.35,-14.18,-8,1,3,3)
        box("nose","steel",-3.44,-4.7,-8.5,6,2,6)
        box("nose","edge",-3.95,-4.82,-8.86,7,2,2)
        box("nose","gem",-2,-5.3,-9.02,3,3,1)
        box("head","trim",-4,-12.2,-8.4,7,2,4)
        cuff("front",3,3,3.5,4,1.5,1.5)
        cuff("hind",3,3,5,3,1.5,1.5)
    elif kind=="panda":
        # Espaldeiras de lâminas, faixa de jade e braçadeiras de bambu.
        sides(19,-6.5,-13,26,13,7)
        helm(13,-5,-4,6,5)
        center("head","ridge",-6.62,-2.7,7,1,4)
        for i in range(3):
            pair("body","scale",9.88+.22*i,-4+i*3,-13.4+.6*i,2,4,7)
            pair("body","lining",10.15+.22*i,-1+i*3,-13.41+.6*i,2,1,7)
        cuff("leg",6,6,2,5)
        pair("head","lining",6.67,-4,.15,1,6,2)
    elif kind=="hoglin":
        # Evite a crina central. Bandas nas presas e lâminas do focinho.
        sides(16,-7,-13,26,14,7)
        pair("body","ridge",3,-8.7,-12.7,4,2,6)
        for j in range(3):
            pair("body","scale",8.45,-4+j*3,-12.9+j*.5,2,4,7)
            pair("head","trim",1.3,-4.2,-18.25+4*j,5,2,3)
        center("head","steel",-3.72,-19.52,14,2,7)
        center("head","edge",-3.4,-19.7,15,2,2)
        center("head","gem",-4.34,-17.75,5,1,4)
        center("horn","trim",-6.4,-1.47,3,4,3)
        cuff("front",6,6,6.2,6)
        cuff("hind",5,5,4,5)
    elif kind=="ravager":
        # Aríete de duas camadas. Marque a base e a ponta de cada chifre.
        sides(14,-13,-10,16,20,6)
        sides(12,-11,6,13,18,5,"rump")
        center("rump","badge",-3,18.6,7,7,1)
        center("neck","scale",-.6,-15,11,8,10)
        helm(16,-20,-14,12,9)
        center("head","ridge",-21.96,-13.5,11,2,8)
        center("head","badge",-21.85,-15.2,7,7,1)
        for i in range(3):
            pair("head","steel",7.85+i*.36,-11+i*2.8,-13.5+i,2,4,9)
            pair("head","edge",8.06+i*.36,-8+i*2.8,-13.6+i,2,1,9)
        for y in (-12.5,-5.5): box("horn","trim",-.5,y,-2.5,3,3,5)
        cuff("leg",8,8,22,11)
        center("leg","badge",23.6,-5.35,7,7,1)
        center("leg","ridge",12,-4.5,9,5,9)
    elif kind=="sniffer":
        # Seis polainas, franjas de folhas e moldura do dorso. Deixe o bico solto.
        sides(26,-14,-20,40,28,10)
        for i in range(7):
            z=-18+5*i
            pair("body","scale",13.2,-11+i%2,1+z,1,12,5)
            pair("body","lining",13.36,-.5+i%2,1+z,1,6,5)
            pair("body","edge",13.55,5+i%2,2+z,1,2,3)
        center("body","badge",1.65,19.8,7,7,2)
        center("head","steel",-8.4,-12,14,2,10)
        center("head","trim",-7.85,-12.45,15,2,3)
        center("head","gem",-8.85,-12.84,5,3,2)
        pair("head","ridge",4.7,-9.5,-11.55,2,2,8)
        cuff("leg",7,8,2,5)
    elif kind=="horse":
        # Barda de torneio com caparazão, testeira, gola articulada e pluma.
        sides(10,-8,-17,22,10,6)
        for z in (-16,0):
            pair("body","lining",5.48,-4.7,z,1,9,5)
            pair("body","steel",5.71,-4.85,z+.4,1,6,4)
            pair("body","gem",5.87,-3.8,z+.95,1,3,3)
            pair("body","edge",5.54,3.8,z+1,1,1,3)
        center("head","steel",-12.12,-3.35,7,2,6)
        center("head","ridge",-11.8,-6.55,4,2,5)
        center("head","gem",-12.4,-6.82,3,3,1)
        plume("head",-13.4,.2)
        for j in range(3): pair("head","scale",1.96,-5.55+3*j,-1.9+j*.55,1,4,6)
        for i,x in enumerate((1,-1)):
            cuff("hind"+str(i),4,4,3,5,x,1)
            cuff("front"+str(i),4,4,3,5,x,.1)
    elif kind=="camel":
        # Proteções sob as duas selas e franjas nos lados do pescoço.
        sides(15,-12,-23,26,12,7)
        for i in range(5):
            pair("body","lining",7.85,-3.25,-22+i*5,1,6+i%2,4)
            pair("body","edge",7.95,2.4+i%2,-21.5+i*5,1,1,3)
        for i in range(4): pair("head","scale",3.27,-16.4+i*3,-15.27,1,4,8)
        center("head","steel",-22.15,-16.4,8,2,6)
        center("head","trim",-21.9,-18.85,7,2,4)
        center("head","gem",-22.3,-19,3,3,1)
        cuff("leg",5,5,13,7)
    elif kind=="pig":
        sides(10,-1,-10,16,8,5)
        helm(8,-4,-8,6,4)
        center("head","ridge",-5.62,-7.65,4,1,5)
        pair("muzzle","edge",2,.55,-9.25,1,3,2)
        center("muzzle","trim",2.65,-9.12,5,1,1)
        bosses("body",5.15,1,-9.76)
        cuff("leg",4,4,1.25,3)
    elif kind=="strider":
        # Viseira basáltica e caneleiras com juntas cor de brasa. Área das cerdas livre.
        center("body","steel",-7.18,-8.6,17,3,4)
        center("body","trim",-5.4,-8.84,18,2,2)
        center("body","gem",-7.4,-9.15,4,3,1)
        center("body","ridge",-7.03,5.2,17,3,4)
        center("body","scale",-4.3,7.55,16,11,2)
        center("body","badge",-.64,8.9,7,7,1)
        pair("body","edge",6.45,-4.25,-8.48,2,11,2)
        center("body","trim",6.3,-8.63,16,2,2)
        cuff("leg",4,4,3.08,9)
        center("leg","trim",9.7,-2.75,5,3,5)
    elif kind=="spider":
        # Carapaça em anéis, olhos livres e joelheiras ligadas à cadeia procedural.
        helm(8,-4,-8,6,4)
        pair("head","lining",3.65,1.2,-7.73,1,4,2)
        center("thorax","trim",-3.55,-2.4,7,7,4)
        for i in range(3):
            center("body","scale",-4.45-i*.27,-5.74+4*i,11,2,4)
            pair("body","steel",4.85+i*.19,-3.5,-5.9+4*i,1,6,4)
            pair("body","lining",5+.19*i,1.8,-5.9+4*i,1,1,4)
        center("body","badge",-3.65,5.58,7,7,1)
        center("joint","trim",-1.55,-1.5,3,3,3)
        for side in (-1,1):
            box("right" if side<0 else "left","trim",-9 if side<0 else 5,-1.5,-1.5,4,3,3)
    elif kind=="dolphin":
        # Bordas curvas em degraus, sem cobrir o espiráculo, o bico ou a nadadeira dorsal.
        for i in range(3):
            pair("body","steel",3.61,-6.5+i*.23,i*4+.4,1,5,4)
            pair("body","lining",3.69,-2.15+i*.23,i*4+.4,1,1,4)
        center("body","ridge",-.7,1.35,8,1,9)
        center("head","steel",-3.86,-3.13,8,2,5)
        center("head","gem",-4.1,-3.49,3,3,1)
        pair("head","edge",3.86,-2.5,-.8,1,4,3)
        for z in (1.45,5.45):
            center("tail","trim",-2.83,z,5,6,2)
        pair("fin","ridge",1,-.8,1,4,2,2)
        center("fin","gem",-1.03,1,3,2,3)
    elif kind=="turtle":
        # Mosaico na borda do casco. Centro livre para a sela e a barriga livre para os ovos.
        for i in range(5):
            z=3.16+i*4
            pair("body","scale",8.96,3.8,z,2,6,4)
            pair("body","steel",6.3,3.17,z-.08,4,2,4)
            pair("body","gem",9.19,4.47,z+.3,2,3,3)
        for z in (2.65,21.35):
            center("body","trim",3.3,z,19,6,2)
            center("body","ridge",3.16,z-.07,11,2,3)
        center("body","badge",3.13,22.38,7,7,1)
        center("head","steel",-1.81,-3.1,7,1,6)
        center("head","gem",-2.5,-2.4,3,1,3)
        box("right","trim",-9,-.48,-2.4,4,2,6)
        box("left","trim",5,-.48,-2.4,4,2,6)
        center("hind","edge",-.52,2.2,5,2,3)
    return parts

def save(path,data):
    path.parent.mkdir(parents=True,exist_ok=True)
    path.write_text(json.dumps(data,ensure_ascii=False,indent=2)+"\n",encoding="utf8",newline="\n")

def generate():
    resources=root/"src/main/resources"
    data=resources/"data/wildbonds"
    lang=resources/"assets/wildbonds/lang/pt_br.json"
    pt=json.loads(lang.read_text("utf8"))
    pt["wildbonds.armor.equip_mount"]="Use na montaria vinculada e sem piloto • %s"
    pt["wildbonds.bond.armor_horse"]="Retire primeiro a armadura do inventário do cavalo."
    java=["package dev.wildbonds.client;", "", "import dev.wildbonds.persistence.MountArmor;",
          "import net.minecraft.client.model.*;", "", "/** Gerado por scripts/herd_art.py. */",
          "final class HerdPlates {", "    static ModelPart build(MountArmor fit) {",
          "        return switch (fit) {"]
    for kind in specs:
        java.append(f"            case {kind.upper()} -> {kind}();")
    java+=['            default -> throw new IllegalArgumentException(fit.name());','        };','    }']
    for kind,(name,ingredient,_,_) in specs.items():
        parts=forge(kind)
        size=256 if kind=="sniffer" else 128
        try: regions=layout(parts,size)
        except ValueError:
            size=256
            regions=layout(parts,size)
        java+=['',f'    private static ModelPart {kind}() {{','        var data=new ModelData();','        var root=data.getRoot();']
        for joint,cubes in parts.items():
            java.append(f'        root.addChild("{joint}",ModelPartBuilder.create()')
            for finish,x,y,z,w,h,d in cubes:
                u,v=regions[finish,w,h,d]
                java.append(f"            .uv({u},{v}).cuboid({x}f,{y}f,{z}f,{w},{h},{d})")
            java[-1]+=",ModelTransform.NONE);"
        java+= [f"        return TexturedModelData.of(data,{size},{size}).createModel();","    }"]
        for metal in metals:
            id=kind+"_armor_"+metal
            label=pt["item.wildbonds.golem_armor_"+metal].removesuffix("golem")+name
            pt["item.wildbonds."+id]=label
            png(assets/("entity/"+kind+"_armor")/(metal+".png"),texture(metal,regions,size,paint(kind)),colors(kind,metal))
            png(assets/"item"/(id+".png"),icon(kind),colors(kind,metal))
            save(resources/"assets/wildbonds/models/item"/(id+".json"),{"parent":"minecraft:item/generated","textures":{"layer0":"wildbonds:item/"+id}})
            for folder in ["recipe","advancement/recipes/combat"]:
                original=data/folder/("polar_bear_armor_"+metal+".json")
                result=json.loads(original.read_text("utf8").replace("polar_bear_armor_",kind+"_armor_"))
                if folder=="recipe" and metal!="netherite":
                    result["key"]["L"]["item"]="minecraft:"+ingredient
                save(data/folder/(id+".json"),result)
    java+=["}",""]
    (client/"HerdPlates.java").write_text("\n".join(java),encoding="utf8",newline="\n")
    save(lang,pt)

if __name__=="__main__":
    generate()
