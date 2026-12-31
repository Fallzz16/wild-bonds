from stats import *
by=collections.defaultdict(dict)
for k,t,size,dx,ya,yb in re.findall(r'WBPX (\w+) (\d+) ([\d.]+) ([\-\d.]+) ([\-\d.]+) ([\-\d.]+)',log):
    by[k][int(t)]=(float(size),float(dx))
counts=collections.defaultdict(list)
for f in shots.glob('batch-*.png'):
    batch,t=map(int,f.stem.split('-')[1:])
    if t<29 or t>88:continue
    samples=[(k,i,l,r) for k,(b,i,l,r) in pairs.items() if b==batch and k in ends and int(ends[k][0])+6<=t<=int(ends[k][1]) and t in by[k]]
    if not samples:continue
    img=np.asarray(Image.open(f))
    for k,i,l,r in samples:
        scale,dx=by[k][t]
        for j,sp in enumerate((l,r)):
            x=i%6*280;y=i//6*240+j*120
            a=img[y:y+120,x:x+280,:3]
            if j:a=a[:,::-1]
            mask=np.any(a!=[206,225,221],axis=2)
            cols=np.where(mask.sum(0)>=2)[0]
            if len(cols) and cols.min()>1:counts[sp].append((140-cols.min())/scale-dx)
for sp,h in sorted(counts.items()):print(sp,len(h),np.round(np.percentile(h,[10,50,85,95,99]),2))