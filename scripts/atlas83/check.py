from pathlib import Path
from zipfile import ZipFile
from io import BytesIO
from PIL import Image
import re,sys
assets=Path('src/main/resources/assets/wildbonds/textures')
folder=Path(sys.argv[1])
version=re.search(r'^mod_version=(\S+)',Path('gradle.properties').read_text('utf8'),re.M)[1]
ids=re.search("ids='([^']+)'",Path('scripts/naturalista83.py').read_text('utf8'))[1].split()
with ZipFile('build/libs/wildbonds-'+version+'.jar') as z:
    icons=set()
    for f in list((assets/'gui/atlas').glob('*.png'))+[assets/'item'/(id+'.png') for id in ids]:
        blob=z.read(f.relative_to("src/main/resources").as_posix())
        assert blob==f.read_bytes(), f
        im=Image.open(BytesIO(blob))
        if f.parent.name=='item':
            assert im.size==(16,16) and len(im.getcolors())>=(16 if f.stem in ids[:9] else 7) and im.mode=='RGBA', f
            icons.add(blob)
    assert len(icons)==19
    print("PASS Atlas",len(icons),"ícones diferentes em 16x16 e",len(list((assets/'gui/atlas').glob('*.png'))),"desenhos de interface")
log=Path(sys.argv[2]).read_text("utf8",errors="replace")
for marker in ["Lume","Luna","ATLAS nota recuperada","ATLAS miniaturas 440","BUILD SUCCESSFUL"]:
    assert marker in log,marker
for name in ['arvore','filhote','sombra','asas','pegaso','estojo','livros','ficha','concha','mosassauro','cacharonte','aracnolula','rasgamar']:
    with Image.open(folder/'mod/screenshots'/(name+'.png')) as im:
        assert im.size==(1440,810)
        im.verify()
print("PASS retratos, navegação, notas, catálogo e capturas")
