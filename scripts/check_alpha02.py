"""Verifica a correspondência das provas da Alpha 0.2 sem depender do ambiente do jogo."""
from pathlib import Path
import argparse
import hashlib
import json
import re
import xml.etree.ElementTree as trees
from zipfile import ZipFile
from measure import load

ROOT = Path(__file__).resolve().parents[1]

def require(condition, explanation):
    if not condition:
        raise ValueError(explanation)

def main():
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument("evidence", nargs="?", type=Path, default=ROOT/"evidence"/"alpha02")
    parser.add_argument("--jar",type=Path,default=ROOT/"distribuicao"/"wildbonds-0.2.0-alpha.jar")
    args=parser.parse_args()
    ev=args.evidence
    def read(name):
        return (ev/name).read_text("utf-8")
    checksum=hashlib.sha256(args.jar.read_bytes()).hexdigest()
    require(checksum in read("verify.txt"),"O JAR diverge da inspeção arquivada")
    with ZipFile(args.jar) as z:
        cfg=json.loads(z.read('wildbonds.mixins.json'))
        mapped=json.loads(z.read(cfg['refmap']))["mappings"]
        for name in cfg["mixins"]:
            impl=cfg["package"].replace(".","/")+"/"+name
            require(impl+".class" in z.namelist() and mapped.get(impl),"Mixin sem mapeamento")
        require(z.testzip() is None,"CRC do JAR")
        require(not any("/lab/" in n or "GameTests" in n or n.endswith(".jar") for n in z.namelist()),"Conteúdo de desenvolvimento no JAR")
        require(json.loads(z.read("wildbonds/bonds.json"))["species"]["cow"]["active_ticks"]==24000,"Ensaio acelerado no JAR")
    print("PASS",args.jar.name,checksum)
    build=read("build.log")
    require("All 14 required tests passed" in build and "BUILD SUCCESSFUL" in build, "GameTests sem confirmação")
    suites=[trees.parse(f).getroot() for f in (ev/"junit").glob("TEST-*.xml")]
    n=sum(int(s.get("tests")) for s in suites)
    require(n==35 and all(s.get(k)=="0" for s in suites for k in ("errors","failures","skipped")), "JUnit incompleto")
    print("PASS 35 JUnit e 14 Fabric GameTests")
    server=read("server.log")
    require(all(token in server for token in ("127.0.0.1:0","WB-LAB SNAPSHOT OK","All dimensions are saved","BUILD SUCCESSFUL","Divergências: 0")), "Dedicado incompleto")
    identities=[]
    for action,filename in (("CREATE","create.log"),("REOPEN","reopen.log")):
        content=read(filename)
        match=re.search("WB-DEMO PASS "+action+r" entity=([0-9a-f-]{36}) bond=([0-9a-f-]{36}) revision=(\d+) owned=1 wheat=0",content)
        require(match and "BUILD SUCCESSFUL" in content and "protocolo 2" in content, action+" incompleto")
        identities.append(match.groups())
    require(identities[0]==identities[1],"Divergência de identidade após reinício")
    for name in ("trust","guide","bond","reopen"):
        raw=(ev/("WB-"+name+".png")).read_bytes()
        require(raw[:8]==b"\x89PNG\r\n\x1a\n" and len(raw)>10000, "Captura ausente ou inválida")
    print("PASS dedicado, demonstração e reabertura")
    if not (ev/"summary.json").exists():
        print("INCOMPLETO: faltam as medições pareadas da Alpha 0.2")
        return
    saved=json.loads(read("summary.json"))
    for side in ("base","mod"):
        raw=read(side+".log")
        expected="true" if side=="mod" else "false"
        require("WB-LAB target="+side+" loaded="+expected+" snapshot=false" in raw, "Classpath incorreto")
        require("WB-LAB COMPLETE "+side in raw and "BUILD SUCCESSFUL" in raw, "Execução interrompida")
        resolution,series=load(ev/side/"telemetry",60,100,3)
        require(list(resolution)==[1920,1080] and list(resolution)==saved[side]["resolution"],"Resolução incorreta")
        require(series==saved[side]["measurements"],"O resumo não corresponde aos CSVs")
        require(all(m["focus"]==1 for m in series),"Janela sem foco")
        print("PASS",side,len(series),"janelas",sum(m["frames"] for m in series),"quadros",sum(m["ticks"] for m in series),"ticks")
    import statistics as st
    for key,row in saved["summary"].items():
        for metric in ("fps","mspt"):
            for side in ("base","mod"):
                subset=[v[metric] for v in saved[side]["measurements"] if v["count"]==int(key)]
                expected=round(st.median(subset),5)
                require(expected==row[side][metric],"Mediana incorreta")
            pct=round(100*(row["mod"][metric]/row["base"][metric]-1),2)
            require(row[metric+"_pct"]==pct,"Variação incorreta")
        within=row["fps_pct"]>=-5 and row["mspt_pct"]<=5 and row["mod"]["fps"]>=60
        print("META" if within else "REVISAR",key,"vacas",row["fps_pct"],"% FPS",row["mspt_pct"],"% MSPT")
if __name__=="__main__":
    main()
