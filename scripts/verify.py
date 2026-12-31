"""Confere a entrega da fundação, os resultados do JUnit e o catálogo do jogo."""
import hashlib
import json
import csv
import re
import sys
import xml.etree.ElementTree as ET
from pathlib import Path
from zipfile import ZipFile

def check(ok, why):
    if not ok:
        raise ValueError(why)

root = Path(__file__).resolve().parents[1]
version = re.search(r'^mod_version=(\S+)', (root/'gradle.properties').read_text('utf8'), re.M)[1]
jar = root / f'build/libs/wildbonds-{version}.jar'
with ZipFile(jar) as z:
    names = z.namelist()
    check(len(names) == len(set(names)), 'JAR com entradas duplicadas')
    check(z.testzip() is None, 'CRC')
    meta = json.loads(z.read('fabric.mod.json'))
    check(meta['version']==version and meta['id']=='wildbonds', 'Identidade')
    check(meta['depends']['minecraft']=='1.21.1', 'Versão incorreta')
    check(not any(n.endswith('.jar') or '/lab/' in n or 'GameTest' in n or '/test/' in n or n.startswith('net/minecraft/') for n in names), 'Conteúdo indevido no JAR')
    for endpoints in meta['entrypoints'].values():
        for endpoint in endpoints:
            check(endpoint.replace('.','/')+'.class' in names, 'Entrypoint ausente')
    data=[json.loads(z.read(file)) for file in names if file.startswith('data/wildbonds/species/') and file.endswith('.json')]
    check(len(data)==len({p['entity'] for p in data})==82, 'Perfis incompletos')
    check({p['entity'] for p in data if p['mode']=='X'} == {'minecraft:ender_dragon','minecraft:wither'}, 'Exclusões')
    check({p['entity'] for p in data if p['mode']=='E'} == {'minecraft:warden','minecraft:elder_guardian'}, 'Extremos')
    check(set(n for n in names if '/lang/' in n and n.endswith('.json')) == {'assets/wildbonds/lang/pt_br.json'},'Idioma')
    for marine in ('mosassauro','cacharonte','aracnolula','rasgamar','nautilarca'):
        atlas = z.read(f'assets/wildbonds/textures/entity/mutations/{marine}.png')
        check(atlas.startswith(bytes.fromhex('89504e470d0a1a0a')) and atlas[16:24]==bytes.fromhex('0000020000000200'),
              f'Atlas 512x512 inválido para {marine}')
        check(f'dev/wildbonds/client/{marine.capitalize()}Parts.class' in names, f'Modelo ausente para {marine}')
    lineages=(root/'src/main/java/dev/wildbonds/persistence/Lineages.java').read_text('utf8')
    section=lineages.split('// <linhagens74>')[1].split('// WB113 end')[0]
    keys=re.findall(r'new Cross\("(\w+)"',section)
    check(len(set(keys))==len(keys)==460,'Faltam linhagens novas')
    translations=json.loads(z.read('assets/wildbonds/lang/pt_br.json'))
    skins=set()
    for key in keys:
        name=f'assets/wildbonds/textures/entity/mutations/{key}.png'
        atlas=z.read(name)
        check(atlas.startswith(bytes.fromhex('89504e470d0a1a0a')) and atlas[16:24]==bytes.fromhex('0000020000000200'),
              f'Textura inválida para {key}')
        check(atlas==(root/'src/main/resources'/name).read_bytes(),f'Textura desatualizada para {key}')
        skins.add(hashlib.sha256(atlas).digest())
        check(translations.get('entity.wildbonds.'+key) and translations.get(f'item.wildbonds.{key}_spawn_egg')
              and f'assets/wildbonds/models/item/{key}_spawn_egg.json' in names, f'Ovo ou nome ausente para {key}')
    check(len(skins)==460,'Textura repetida')
    for key in ('nevastro','vigilia','morte'):
        name=f'assets/wildbonds/textures/entity/mutations/{key}.png'
        atlas=z.read(name)
        check(atlas==(root/'src/main/resources'/name).read_bytes() and atlas[16:24]==bytes.fromhex('0000020000000200'), f'Atlas exclusivo incorreto para {key}')
        check(translations.get('entity.wildbonds.'+key) and translations.get('wildbonds.power.'+key)
              and translations.get(f'item.wildbonds.{key}_spawn_egg') and f'assets/wildbonds/models/item/{key}_spawn_egg.json' in names, f'Falta texto ou ovo para {key}')
        skins.add(hashlib.sha256(atlas).digest())
    check(len(skins)==463 and all(f'dev/wildbonds/client/Relic{part}.class' in names for part in ('Parts','Models')), 'Formas exclusivas incompletas')
    print('PASS três malhas exclusivas, texturas, poderes e ovos')
    check(all(f'dev/wildbonds/client/Heritage{part}.class' in names for part in ('Pose','Mesh','Shape')), 'Renderizador incompleto')
    check(not any(name.endswith(('/Audit.class','/VerifyMesh.class','/Telemetry.class')) for name in names),'Laboratório no JAR')
    print('PASS 460 texturas distintas 512 × 512, nomes e ovos')
    check(b'net/minecraft/class_' in z.read('dev/wildbonds/core/WildBonds.class'), 'Não remapeado')
    for m in meta["mixins"]:
        rule=json.loads(z.read(m["config"] if isinstance(m,dict) else m))
        for impl in rule.get("mixins", []) + rule.get("client", []):
            check((rule["package"]+"."+impl).replace(".","/")+".class" in names, "Mixin ausente")
    check(json.loads(z.read("wildbonds/bonds.json"))==json.loads((root/"config-examples/wildbonds-bonds.json").read_text("utf8")), "Perfil alterado")
    check(json.loads(z.read("wildbonds/bonds.json"))["species"]["cow"]["active_ticks"]==24000,"Configuração acelerada no JAR")
    print('PASS JAR',jar.name,jar.stat().st_size,hashlib.sha256(jar.read_bytes()).hexdigest())
rows=json.loads((root/'mob_catalog.json').read_text('utf8'))
with (root/'mob_coverage.csv').open(encoding='utf8') as f:
    csv_rows=list(csv.DictReader(f))
check(not rows['issues'] and len(rows['rows'])==len(csv_rows)==130, 'Divergências do registro')
check(all(r['present'] for r in rows['rows']), 'Entidade ausente')
check([r['id'] for r in rows['rows']]==[r['id'] for r in csv_rows], 'Exportações divergentes')
check(sum(r['status']=='PROPOSED' for r in csv_rows)==80, 'Status de jogo')
check({r['id'] for r in rows['rows'] if r.get('profile')}=={p['entity'] for p in data}, 'Registro e perfis divergentes')
print('PASS 130 entradas, 82 mobs, 80 propostas, 2 chefes e 48 não-mobs')
suites=[ET.parse(file).getroot() for file in (root/'build/test-results/test').glob('TEST-*.xml')]
count=sum(int(s.get('tests')) for s in suites)
check(count>=40 and all(s.get(k)=='0' for s in suites for k in ('errors','failures','skipped')), 'JUnit falhou ou não executou')
print('PASS JUnit',count)
if len(sys.argv)>1:
    log=Path(sys.argv[1]).read_text('utf8',errors='replace')
    expected=sum(len(re.findall(r'^\s*@GameTest\b', f.read_text('utf8'), re.M))
                 for f in (root/'src/gametest/java').rglob('*.java'))
    check(expected>=20 and f'All {expected} required tests passed' in log and 'BUILD SUCCESSFUL' in log,'GameTest sem confirmação')
    print(f'PASS GameTest {expected} e build')
