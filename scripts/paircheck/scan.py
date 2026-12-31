from stats import *
if not (base/'masks').exists(): (base/'masks').mkdir()
dest=base/'masks'
groups=collections.defaultdict(list)
for key,(num,i,l,r) in pairs.items():
    if key in ends: groups[num].append(key)
results={}
for batch,keys in groups.items():
    if (dest/f'{batch}.json').exists():
        results.update(json.loads((dest/f'{batch}.json').read_text()))
        continue
    measured=collections.defaultdict(list)
    files=sorted(shots.glob(f'batch-{batch}-*.png'),key=lambda f:int(f.stem.split('-')[-1]))
    for path in files:
        frame=int(path.stem.split('-')[-1])
        if frame>120:continue
        pic=np.asarray(Image.open(path).convert('RGB'),dtype=np.uint8)
        bg=pic[0,0,:]
        alltiles=pic.reshape(5,2,120,6,280,3).transpose(0,3,1,2,4,5).reshape(30,2,120,280,3)
        masks=alltiles[:,:,:,:,1]!=bg[1]
        masks |= alltiles[:,:,:,:,0]!=bg[0]
        for k in keys:
            i=pairs[k][1]
            start,stop=map(int,ends[k][:2])
            if frame>stop+9 and stop:continue
            l,r=masks[i]
            size=min(int(l.sum()),int(r.sum()))
            if size<30:continue
            hit=int((l&r).sum())
            # Margem por linha da silhueta, em vez dos extremos em alturas diferentes.
            gap=int(np.min(np.where(l.any(1)&r.any(1),l.argmax(1)+r[:,::-1].argmax(1)-279,999)))
            if gap==999:gap=int(np.where(l)[1].min()-np.where(r)[1].max())
            measured[k].append((frame,round(hit/size,4),gap,hit))
            arr=alltiles[i,0].copy()
            arr[r]=alltiles[i,1][r]
            # Keep original pixels for the comparison reel.
            Image.fromarray(arr).save(dest/(k+'-'+str(frame)+'.png'),compress_level=1)
    (dest/f'{batch}.json').write_text(json.dumps(measured))
    results.update(measured)
rows=[]
for k,cases in results.items():
    a,b=map(int,ends[k][:2])
    middle=[c for c in cases if a+5<=c[0]<=b+2] or cases
    t,h,g,count=max(middle,key=lambda k:k[1])
    rows.append((h,k,*pairs[k][2:],count,min(e[2] for e in middle),t,len(middle)))
print('measured,missing',len(results),set(ends)-set(results))
print('short',[(r[1],r[-1]) for r in rows if r[-1]<4])
print('overlap',sum(r[0]>0 for r in rows),'over1%',sum(r[0]>.01 for r in rows),'over5%',sum(r[0]>.05 for r in rows))
for row in sorted(rows,reverse=True)[:24]:
    if row[0]>0: print(*row)
print('largest gap',[(r[1],r[-3]) for r in sorted(rows,key=lambda r:-r[-3])[:10]])
(base/'rows.json').write_text(json.dumps(rows))
