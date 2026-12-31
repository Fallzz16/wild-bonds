from PIL import Image,ImageDraw,ImageFont
from pathlib import Path
import sys,re,numpy as np,collections,json
run=sys.argv[1]
base=Path('run-lab')/run
shots=base/'mod/screenshots'
log=Path(run+'.log').read_text('utf8',errors='replace')
pairs={}
ends={}
motion=collections.defaultdict(dict)
for s in log.splitlines():
    if 'WBSTART ' in s:
        b,i,k,l,r,a,c=s.split('WBSTART ')[1].split()
        pairs[k]=(int(b),int(i),l,r)
    if 'WBEND ' in s:
        fields=s.split('WBEND ')[1].split(' ')
        ends[fields[0]]=fields[1:]
    if s.startswith('WBM '):
        _,k,t,state,*tail=s.split()
        motion[k][int(t)]=[int(state),*map(float,tail[:8]),*tail[8:]]
print('pairs,done',len(pairs),len(ends),'failed',[k for k,v in ends.items() if v[1]=='0' or v[4]!='true' or v[5]!=k or v[6]!='true'])
print('slow',[k for k,v in ends.items() if int(v[1])>110], 'reset',[k for k,v in ends.items() if int(v[2])>0])
print('box hits', [k for k,h in motion.items() if any(x[-1]=='true' and x[0] in (7,8) for x in h.values())])
