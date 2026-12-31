from stats import *
import math
slip=[];err=[]
for key,log in motion.items():
    entry=ends.get(key)
    if not entry:continue
    for t,row in log.items():
        if row[0]!=8 or t<int(entry[0])+14:continue
        _,x,y,z,X,Y,Z,l,r,*rest=row
        target=math.degrees(math.atan2(x-X,Z-z))
        dy=max(abs((target-l+180)%360-180),abs((target-r)%360-180))
        if dy>29:err.append((key,round(dy)));break
        if abs(Z-z)>.82:slip.append((key,round(abs(Z-z),1)));break
print('wrong orientation',len(err),err[:20])
print('sideways',len(slip),slip[:20])
