"""Separa faces coincidentes na geração dos cuboides. Nenhum custo por quadro."""
from collections import defaultdict
from math import cos, sin

# Duas faces separadas por menos de 1/32 de pixel podem cintilar à distância.
GAP = .03125
XYZ = ((1.,0.,0.),(0.,1.,0.),(0.,0.,1.))
def dot(a,b):
    return a[0]*b[0]+a[1]*b[1]+a[2]*b[2]

def rotate(angles):
    # ModelPart.rotate usa Z, Y, X. Cada vetor é uma coluna da matriz.
    a,b,c=angles
    A,B,C=cos(a),cos(b),cos(c)
    x,y,z=sin(a),sin(b),sin(c)
    return ((C*B,z*B,-y),(C*y*x-z*A,z*y*x+C*A,B*x),(C*y*A+z*x,z*y*A-C*x,B*A))

def apply(basis,point):
    return tuple(sum(basis[j][i]*point[j] for j in range(3)) for i in range(3))

def space(name):
    # Só se comparam grupos no mesmo referencial de desenho, inclusive sela e armadura.
    if name in ('head','skull','helmet','bridle','jewels','earL','earR','mane','maneLight','veil','lure','lureLight','eyes'):
        return 'head'
    if name in ('body','armor','fleece','plume','plumeLight','stars','saddle','chassis','bare','frame','reactor'):
        return 'body'
    if name in ('hull','hot','carapace'):return 'hull'
    if name in ('jaw','maw'):return 'jaw'
    for limb in ('front','hind','leg'):
        if name in (limb+'Right',limb+'Left',limb+'Middle'):return limb
    return name

def boxes(parts,transforms):
    for name,cubes in parts.items():
        if name in ('socket','orbit','focusL','focusR','amber','amberFocus','focus','lens'):continue
        for i,(material,x,y,z,w,h,d) in enumerate(cubes):
            center=(x+w/2,y+h/2,z+d/2)
            axes=XYZ
            group=name
            while group in transforms:
                parent,pose=transforms[group]
                rot=rotate(pose[3:])
                center=tuple(a+b for a,b in zip(pose,apply(rot,center)))
                axes=tuple(apply(rot,axis) for axis in axes)
                if parent=='root':break
                group=parent
            yield (name,i),group,center,axes,(w/2,h/2,d/2)

def overlap(delta,a,b):
    # Separação por projeção nos dois eixos de cada retângulo, mesmo em peças giradas.
    for own,rest in ((a,b),(b,a)):
        for axis,half in own:
            radius=half+sum(r*abs(dot(axis,u)) for u,r in rest)
            if abs(dot(delta,axis))>=radius-1.e-5:return False
    return True

def offsets(parts,transforms):
    items=list(boxes(parts,transforms))
    # Tronco e peças grandes primeiro. A menor camada recebe o relevo, nunca a textura UV.
    items.sort(key=lambda item: (item[1] in ('saddle','armor','guard','helmet','bridle'),
                                -item[4][0]*item[4][1]*item[4][2]))
    result={}
    groups=defaultdict(list)
    for key,group,center,axes,half in items:
        owners=[space(group)]
        if group=='guard':owners=['front','hind','leg','guard','knee']
        for owner in owners:groups[owner].append((key,center,axes,half))
    # Primeiro resolve interseções grandes, depois bordas expostas pelo próprio relevo.
    for iteration in range(20):
        changed=False
        for items in groups.values():
            planes=defaultdict(list)
            for key,center,axes,half in items:
                bias=list(result.get(key,(0.,0.,0.)))
                for i,n in enumerate(axes):
                    if half[i]==0:continue
                    others=[j for j in range(3) if j!=i]
                    tangents=tuple((axes[j],half[j]+bias[j]) for j in others)
                    # Eixos paralelos, mesmo que o cubo tenha sido espelhado.
                    flip=1 if n[max(range(3),key=lambda j:abs(n[j]))]>0 else -1
                    normal=tuple(round(t*flip,5) for t in n)
                    pos=dot(n,center)*flip
                    for sign in (-1,1):
                        plane=pos+sign*(half[i]+bias[i])
                        for coord,old,uv in planes[normal,sign]:
                            if abs(plane-coord)>=GAP-1.e-6:continue
                            if overlap(tuple(x-y for x,y in zip(center,old)),tangents,uv):
                                bias[i]+=GAP
                                changed=True
                                break
                    for sign in (-1,1):
                        planes[normal,sign].append((pos+sign*(half[i]+bias[i]),center,tangents))
                if any(bias):result[key]=tuple(bias)
        if not changed:return result
    raise ValueError('Não foi possível separar todas as superfícies')

def dilation(bias):
    if not bias:return ''
    return ',new Dilation('+','.join(f'{x}f' for x in bias)+')'
