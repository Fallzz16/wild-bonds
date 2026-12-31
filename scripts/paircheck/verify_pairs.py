"""Verifica a varredura completa após scan.py, sem executar o jogo."""
from stats import *
from itertools import combinations
import math
size={'legacy':435,'estuary':160,'full':595}[sys.argv[2] if len(sys.argv)>2 else 'full']
assert len(pairs)==len(ends)==size and set(pairs)==set(ends)
types={sp for row in pairs.values() for sp in row[2:]}
assert len(types)==(30 if size==435 else 35)
new={'axolotl','donkey','squid','glow_squid','allay'}
expected={ab for ab in combinations(sorted(types),2) if size!=160 or new.intersection(ab)}
assert expected=={tuple(sorted(v[2:])) for v in pairs.values()}
assert log.count("WBEND ")==size and f"WBCOMPLETE {size}" in log
assert "BUILD SUCCESSFUL" in log
frames={}
for f in (base/'masks').glob('*.json'):
    frames.update(json.loads(f.read_text()))
assert set(frames)==set(pairs)
hits=[]; reverse=[]; contact=[]; samples=0; yaws=[]; before=[]
for key,(batch,index,l,r) in pairs.items():
    start,end,resets,alive,other,form,paid=ends[key]
    assert (resets,alive,other,form,paid)==('0','true','true',key,'true'),(key,ends[key])
    start,end=int(start),int(end)
    assert 0<start<end<=205 and end-start==49,(key,start,end)
    moving=[(t,v) for t,v in motion[key].items() if v[0] in (7,8)]
    assert len(moving)>=16
    estimates=[]
    for t,(s,x,y,z,X,Y,Z,lrot,rrot,_,_,hit) in moving:
        samples+=1
        estimates.append(math.hypot(X-x,Z-z))
        if hit=='true':hits.append((key,t))
        if s==8 and t>=start+14:
            target=math.degrees(math.atan2(x-X,Z-z))
            err=max(abs((target-lrot+180)%360-180),abs((target-rrot)%360-180))
            yaws.append(err)
            assert err<=29 and abs(z-Z)<=.82,(key,t,err)
    if estimates[-1]-estimates[0]>.10:reverse.append(key)
    exchange=[v for v in frames[key] if start<=v[0]<=end]
    assert len(exchange)>=4,(key,len(exchange))
    if any(row[1] for row in exchange):contact.append((key,max(row[1] for row in exchange)))
    if any(row[1] and row[0]<start for row in frames[key]):before.append(key)
print(f'{size} confirmed. Steps back',len(reverse),'orientation max',round(max(yaws),1))
print('server samples',samples,'box overlaps',len(hits),hits[:12])
print('rendered samples',sum(map(len,frames.values())),'exchange',sum(int(ends[k][0])<=v[0]<=int(ends[k][1]) for k,values in frames.items() for v in values))
print('overlap during exchange',len(contact),contact[:30])
print('before',len(before),before[:25])
assert not hits
