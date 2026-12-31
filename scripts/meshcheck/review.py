"""Compare duas varreduras WB-A01 feitas com a mesma câmera e os mesmos clipes."""
from pathlib import Path
from concurrent.futures import ThreadPoolExecutor
from PIL import Image
import numpy as np
import sys

def report(run):
    log = Path(run + ".log").read_text(encoding="utf8", errors="replace")
    meshes = [line.split("WBMESH ")[1].split() for line in log.splitlines() if "WBMESH " in line]
    shots = Path("run-lab") / run / "mod/screenshots"
    assert meshes and shots.is_dir()
    return meshes, {p.name:p for p in shots.glob("*.png")}

def frame(path):
    with Image.open(path) as im:
        pix = np.asarray(im.convert("RGB"))
    # Fundo chapado por linha, com uma faixa diferente para o chão.
    mask = (pix[:,:,0] != pix[:,0:1,0]) | (pix[:,:,1] != pix[:,0:1,1]) | (pix[:,:,2] != pix[:,0:1,2])
    return mask, pix

def main(base,current):
    ref,a = report(base)
    result,b = report(current)
    assert len(a)==len(b) and a.keys()==b.keys(), sorted(a.keys()^b.keys())[:10]
    assert sorted(r[0] for r in ref)==sorted(r[0] for r in result)
    assert len([p for p in a if "-baby." in p]) == 603
    def compare(key):
        x,l = frame(a[key])
        y,r = frame(b[key])
        area = np.count_nonzero(x)
        assert area>0 and np.count_nonzero(y)>0,key
        assert not (y[0].any() or y[-1].any() or y[:,0].any() or y[:,-1].any()) or (x[0].any() or x[-1].any() or x[:,0].any() or x[:,-1].any()),key
        shared = x & y
        delta = np.abs(l[shared].astype(np.int16)-r[shared].astype(np.int16))
        return (float((np.count_nonzero(y)-area)*100/area),float(np.count_nonzero(x^y)*100/area),
                float(np.count_nonzero(delta.max(axis=1)>24)*100/area),key)
    with ThreadPoolExecutor(4) as pool:
        rows=list(pool.map(compare,sorted(a)))
    fields = np.array([[int(x) for x in row[1:]] for row in result]).sum(axis=0)
    before = sum(int(r[4]) for r in ref)
    print("faces removidas antes / agora",before,fields[3],"adicionais",fields[3]-before)
    print("faces recortadas",fields[5],"internas eliminadas",fields[6],"pares quase coplanares antes / depois",fields[7:])
    print("modelos e ângulos",len(rows),"medianas de área, silhueta e cor (%)",np.median([row[:3] for row in rows],axis=0))
    for group in ["-baby.","-turn","adult"]:
        changes=[r for r in rows if group in r[3] or (group=="adult" and "-" not in r[3])]
        print(group, "maiores mudanças de silhueta", [(k,round(n,2)) for _,n,_,k in sorted(changes,key=lambda x:-x[1])[:4]])
    print("restantes",[(r[0],r[-1]) for r in result if int(r[-1])][:12])

if __name__=="__main__":
    main(*sys.argv[1:])
