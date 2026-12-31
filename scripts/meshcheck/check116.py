"""Compare as versões distribuídas com o Atlas congelado, incluindo as peles juvenis compartilhadas."""
from pathlib import Path
from io import BytesIO
from zipfile import ZipFile
from PIL import Image
import json

root=Path(__file__).resolve().parents[2]
atlas=root/"docs/atlas-ia-115"
rows=json.loads((atlas/"catalogo.json").read_text("utf8"))
jar=root/"build/libs"
client="dev/wildbonds/client/"
allowed={client+name+".class" for name in ("HeritageShape","MeshFinish","MeshFinish$Box",
                                        "MeshFinish$Surface","NurseryModels")}
allowed.add("fabric.mod.json")
for row in rows:
    if row["geometria"].endswith("Parts.java"):
        allowed.add(client+Path(row["geometria"]).stem+".class")
with ZipFile(jar/"wildbonds-0.4.0-alpha.115.jar") as old, ZipFile(jar/"wildbonds-0.4.0-alpha.116.jar") as new:
    assert set(old.namelist())==set(new.namelist()),"Lista de recursos alterada"
    changed={key for key in new.namelist() if old.read(key)!=new.read(key)}
    for row in rows:
        key=row["id"]
        skin="aracnogolem/body.png" if key=="aracnogolem" else "mutations/"+key+".png"
        path="assets/wildbonds/textures/entity/"+skin
        assert path in changed,key
        changed.remove(path)
        assert new.read(path)==(root/"src/main/resources"/path).read_bytes(),key
        with Image.open(BytesIO(old.read(path))) as a,Image.open(BytesIO(new.read(path))) as b:
            a,b=a.convert("RGBA"),b.convert("RGBA")
            assert a.size==b.size and a.tobytes()!=b.tobytes(),key
            assert a.getchannel("A").tobytes()==b.getchannel("A").tobytes(),key
    assert not changed-allowed,sorted(changed-allowed)
    print(len(rows),"peles verificadas. Nenhuma classe fora da lista de modelagem mudou.")
