"""Modelos e mapas UV dos quatro voadores. Use python scripts/flight_materials.py."""
from math import radians, sin, cos, atan2, hypot
from golem_art import assets, client, layout, texture, png
from collections import defaultdict
from dataclasses import dataclass
import superficies

# Espaço da sela, Y para cima e Z para a frente. Um pixel de desenho por unidade.
@dataclass
class Box:
    part: str
    finish: str
    center: tuple
    size: tuple
    angles: tuple

class Sculpture:
    def __init__(self,name,shoulder,wrist,neck,hip,tail,eye_y):
        self.name=name
        self.anchors=shoulder,wrist,neck,hip,tail
        self.eye_y=eye_y
        self.boxes=[]

    def box(self,part,finish,x,y,z,w,h,d,rx=0,ry=0,rz=0):
        self.boxes.append(Box(part,finish,(x,y,z),(w,h,d),(rx,ry,rz)))

    def pair(self,part,finish,x,y,z,w,h,d,rx=0,ry=0,rz=0):
        for s in (-1,1):
            self.box(part,finish,s*x,y,z,w,h,d,rx,s*ry,s*rz)

    def beam(self,part,finish,start,end,width,height):
        x,y,z=start
        dx,dy,dz=(b-a for a,b in zip(start,end))
        h=hypot(dx,dz)
        self.box(part,finish,x+dx/2,y+dy/2,z+dz/2,width,height,hypot(h,dy)+.18,
                 -atan2(dy,h)*180/3.14159265,atan2(dx,dz)*180/3.14159265)

    def feelers(self,finish,*coords):
        self.pair('sensors',finish,*coords)
        self.boxes[-2].part='sensorR'
        self.boxes[-1].part='sensorL'

    def eyes(self,x,z,iris='amber',w=1.8,h=1.62):
        y=self.eye_y
        self.pair('eyes',iris,x,y,z,w,h,.17)
        self.pair('pupils','ink',x,y,z+.115,.84,h*.84,.12)
        for s in (-1,1):
            self.box('pupils','light',s*x-.22,y+.34,z+.195,.36,.36,.1)

    def saddle(self,top,radius,cloth):
        # Freio, coxim e manta acompanham a seção de cada dorso.
        self.box('tack',cloth,0,top-1.34,0,radius*2+.48,1.26,7.63)
        self.box('tack','leather',0,top-.8,0,7.4,1.17,6.84)
        self.box('tack','hide',0,top-.33,0,6.2,.66,5.23)
        self.box('tack','leather',0,top+.17,-2.88,7.4,1.76,1.36,-14)
        self.box('tack','leather',0,top+.13,2.79,6.3,1.51,1.41,14)
        self.box('tack','gold',0,top+.74,2.93,2.35,.57,1.34,14)
        for s in (-1,1):
            self.box('tack',cloth,s*radius,top-2.72,0,.87,4.27,6.92,0,0,s*5)
            self.box('tack','gold',s*(radius+.45),top-4.45,0,.38,.51,6.96)
            self.box('tack','leather',s*(radius+.54),top-3.56,0,.54,5.47,1.56)
            self.box('tack','gold',s*(radius+.85),top-4.16,0,.33,1.73,2.28)
            self.box('tack','dark',s*(radius+1.03),top-4.16,0,.14,.84,1.37)
            for z in (-2.93,2.93):
                self.box('tack','gold',s*3.21,top+.38,z,.65,1.18,1.42)
                self.box('tack','gold',s*(radius+.47),top-1.57,z,.52,.66,.74)

    def talons(self,fur):
        self.box('feet',fur,0,-1.09,0,2.93,4.46,3.86,22)
        self.box('feet','ankle',.24,-4.43,-.49,1.47,4.35,1.77,-19)
        self.box('feet','ankle',.24,-6.32,.13,2.05,1.1,1.83)
        for i in (-1,0,1):
            self.box('toes','ankle',.24+i*.91,-6.59,1.46-abs(i)*.3,.82,.81,2.34,6,16*i)
            self.box('toes','horn',.24+i*1.23,-7.03,2.61-abs(i)*.34,.68,1.27,.76,-22,12*i)
        self.box('feet','horn',.24,-6.68,-.97,.81,1.53,.85,29)

def bat():
    m=Sculpture('bat',(4.1,14.3,2.1),(15,1.4,3.3),(0,14.44,7),(2.6,7.68,-4),(0,10,-6),1.22)
    b,p=m.box,m.pair
    b('trunk','fur',0,12,0,9.85,8.82,14,-9)
    b('trunk','belly',0,9.67,.49,7.63,4.02,12,-11)
    b('trunk','mane',0,13.08,6.36,10.96,9.33,5.49,11)
    b('trunk','bib',0,11.63,8.25,6.6,6.6,2.61,-17)
    p('trunk','mane',4.4,13.31,5.35,3.11,7.2,5.45,19,13,11)
    for i in range(3):
        p('trunk',['rust','mane','brown'][i],4.03+.48*i,11.76+i*.79,7.84-i*1.33,
          1.96,5.26-i*.45,1.98,25,6,19)
    b('head','brown',0,1.04,1.82,8.03,7.24,6.75)
    b('head','rust',0,3.73,1.31,6.87,2.11,5.76,-8)
    b('head','brown',0,.54,5.75,4.55,3.29,3.14,9)
    b('head','muzzle',0,-.47,7.05,4.03,2.26,3.51)
    b('head','dark',0,.04,8.6,3.78,1.68,1.25,-8)
    p('head','ink',.95,.22,9.239,.68,.42,.12)
    b('jaw','jaw',0,-1.61,6.35,3.29,1.49,4.34,-8)
    p('head','bone',1.69,-1.67,8.16,.72,1.92,.85,8,0,-6)
    p('head','bone',1.57,-2.72,7.99,.45,.73,.62,16,0,-9)
    p('head','brown',3.7,.05,2.96,2.13,3.08,4.78,14,-9,16)
    p('head','dark',2.83,1.3,5.086,2.65,2.56,.61)
    p('head','mane',2.89,2.73,5.23,2.86,.88,1.01,-3,-8,14)
    p('head','honey',2.45,3.14,5.67,1.35,.47,.36,0,0,14)
    m.feelers('rust',3.43,5.85,.29,3.24,5.97,2.29,6,9,-18)
    m.feelers('dark',4.63,9.14,-.04,2.34,4.46,1.98,6,9,-14)
    m.feelers('fur',5.05,11.54,-.36,1.51,1.69,1.46,6,9,-12)
    m.feelers('ear',3.57,6.6,1.39,1.89,4.79,.47,6,9,-18)
    m.feelers('ear',4.57,9.13,1.02,1.08,2.73,.34,6,9,-14)
    m.eyes(2.86,5.52,'amber',2.13,1.76)
    # Membrana contínua com recortes entre os dedos. Os ossos cruzam o punho.
    for i in range(15):
        front=1.65-.34*i if i<7 else -.77+.54*(i-7)
        back=-10.7+2.3*sin(i*.41)-i*.085
        b('wing','film',i+.44,0,(front+back)/2,1.009,.48+.012*i,front-back+.78)
    # A dobra fica coberta mesmo no ponto de maior flexão do punho.
    b('wing','film',14.74,.04,-2.75,1.83,.72,11.87)
    m.beam('wing','rib',(6.88,.26,-.88),(9.7,.26,-11.87),.59,.69)
    m.beam('wing','rib',(2,.28,1.06),(3.73,.25,-8.74),.42,.63)
    for part,a,c,w in [('wing',(0,.43,1.5),(6.94,.25,-.84),2.11),
                       ('wing',(6.66,.26,-.83),(15,1.4,3.3),1.58),
                       ('tip',(0,0,0),(9.61,-.33,1.16),1.14),
                       ('tip',(9.45,-.35,1.17),(21.14,-1.24,-4.9),.85)]:
        m.beam(part,'brown',a,c,w,w*.91)
    b('wing','fur',1.87,.14,.31,5.51,3.32,4.18,0,17,-6)
    b('wing','rust',6.72,.13,-.87,2.43,1.76,2.09)
    b('tip','muzzle',0,.09,.28,2.42,1.82,2.71)
    b('tip','bone',.25,.56,2.05,.91,1.13,2.01,-23)
    b('tip','bone',.25,.51,3.15,.69,1.17,.8,24)
    for i in range(21):
        x=i+.49
        front=.132*x if x<10 else 1.32-.53*(x-10)
        back=-16+.5*x+2.16*abs(sin(x*.474))
        b('tip','film',x,-1.36-.018*i,(front+back)/2,1.01,.55,front-back+.47)
    for i,(x,z) in enumerate([(1,-15.8),(6.65,-12.8),(13.23,-9.4),(19.36,-6.31)]):
        a=(0,-.57,0);elbow=(x*.61,-.96,z*.43)
        m.beam('tip','rib',a,elbow,.78,.83)
        m.beam('tip','rib',elbow,(x,-1.38,z),.58,.69)
        b('tip','rust',*elbow,.92,.83,.94)
    b('tail','fur',0,.22,-2,6.6,3.86,5.38,-12)
    b('tail','dark',0,-.61,-5,2.43,1.89,3.27,-11)
    m.talons('fur')
    m.saddle(17.9,4.97,'wine')
    return m

def wings(m,angel=False):
    """Ombro, coberteiras e rémiges. Duas camadas de penas recobrem a dobra da asa."""
    b=m.box
    mantle='snow' if angel else 'crest'
    cover='ivory' if angel else 'golden'
    primary='plume' if angel else 'flight'
    edge='snow' if angel else 'navy'
    b('wing',primary,5.8,0,-1.75,14.23,1.53,6.37)
    b('wing',primary,11.52,-.39,-4.7,3.06,1.68,7.39)
    b('wing',mantle,6.71,1.16,.9,13.12,1.78,3.85,6,-4,3)
    b('wing',mantle,1.82,1.04,.46,6.6,3.22,5.17,11,3,9)
    b('tip',primary,4.28,-.04,-2.7,11.42,1.21,6.61,0,5)
    for i in range(7):
        # Secondaries form a continuous trailing edge, shortened at the shoulder.
        l=8.6+i*.61
        x=.57+i*1.96
        b('wing',primary,x,-.55-.09*i,-l*.5+1.7,2.43,1.09,l,-5,-10)
        b('wing',edge,x+.89,-.16-.13*i,-l+.93,2.13,1.14,1.37,-5,-10)
        b('wing',cover,x+.39,.38-.032*i,-1.95-i*.29,2.48,1.27,5.32+i*.45,-7,-8)
        b('wing',mantle,x+.15,1.29+.021*i,-.17-.072*i,2.41,1.35,4.13+1.2*(i%2),-12,-6)
        if i%2==0:
            b('wing','gold' if angel else 'scarlet',x+.21,1.69+.025*i,.45,1.36,1.15,2.62,-14,-5)
    # Primary tips fan backwards from one shared wrist. Never place a gap at the hinge.
    for i in range(8):
        spread=3+4.9*i
        length=16.71-i*.98 if angel else 17.28-1.05*i
        start=(-.67, .77-i*.18, .52-i*.97)
        pos=lambda distance: (start[0]+cos(radians(spread))*distance,
                              start[1]-.032*distance,start[2]-sin(radians(spread))*distance)
        b('tip',primary,*pos(length*.49),length+1.12,1.21,2.33,0,spread,-1.9)
        b('tip',edge,*pos(length-.48),2.58,1.27,1.97,0,spread,-1.9)
        b('tip','aqua' if angel else 'sky',*pos(length-2.28),1.18,1.31,2.13,0,spread,-1.9)
        cap=7.5-i*.56
        x,y,z=pos(cap*.48)
        b('tip',cover,x,y+.72,z,cap+1.9,1.04,2.32,0,spread,-2)
        if i<6:
            b('tip',mantle,1.36,1.62-.12*i,.31-i*.97,5.36-i*.36,1.33,2.17,0,spread*.75,-6)
    if angel:
        b('wing','gold',3.18,1.34,2.48,3.04,2.62,1.35,0,0,11)
        b('wing','aqua',3.21,1.34,3.21,1.36,1.28,.61,0,0,11)

def hawk():
    m=Sculpture('hawk',(4.1,14.32,2.54),(12,0,0),(0,15.55,6.32),(2.54,7.82,.92),(0,10.48,-5.1),1.92)
    b,p=m.box,m.pair
    b('trunk','crest',0,12.24,.54,9.88,8.26,13.67,-10)
    b('trunk','golden',0,11.95,5.68,8.57,7.12,6.68,6)
    b('trunk','cream',0,10.38,5.4,6.2,4.82,6.88,-21)
    p('trunk','crest',4.41,12.91,4.11,2.47,6.65,6.63,-19,13,12)
    for i in range(3):
        p('trunk','scarlet',1.23+i*1.28,13.71+i*.61,8.57-.4*i,1.56,3.11,1.38,-19,4,14)
    b('head','crest',0,1.63,1.53,7.72,6.48,7.19)
    b('head','scarlet',0,4.44,1.18,6.43,2.17,6.39,-9)
    b('head','golden',0,2.17,5.37,4.33,2.31,1.9,9)
    b('head','bone',0,1.1,6.51,3.46,2.42,2.69,11)
    b('head','horn',0,.08,7.97,2.71,2.46,1.68,16)
    b('head','ink',0,-1.4,7.98,1.84,1.46,1.17,-18)
    b('jaw','dark',0,-.73,6.09,2.95,1.21,2.53,-4)
    p('head','cream',3.47,.29,3.23,1.55,3.48,4.39,19,-9,9)
    p('head','navy',2.84,1.91,5.19,2.43,2.23,.83)
    p('head','navy',3.81,1.62,3.01,.62,1.43,4.62,-11)
    p('head','golden',2.91,3.42,5.22,3.07,.85,1.39,0,-8,16)
    p('head','scarlet',3.66,3.85,2.05,1.05,1.64,6.86,13,0,-6)
    p('crest','flight',2.45,4.94,-1.89,1.82,1.41,6.84,19,-9)
    p('crest','scarlet',1.31,5.43,-1.85,1.87,1.91,7.98,23,-4)
    b('crest','golden',0,5.71,-1.97,1.22,1.34,6.46,25)
    m.eyes(2.83,5.65,'amber',1.88,1.63)
    for i in range(-3,4):
        length=16.9-abs(i)*2.04
        a=i*5.1
        group='fanR' if i<0 else 'fanL' if i>0 else 'tail'
        for name,t,sz in [('flight',length/2,length),('golden',length-1.93,1.32),('navy',length-.48,1.78)]:
            b(group,name,i*.93+t*sin(radians(a)),.34-abs(i)*.38,-t*cos(radians(a)),2.04,1.13 if name=='flight' else 1.31,sz,0,-a)
        b('tail','crest',i*1.11,1.1-abs(i)*.31,-2.82,1.78,1.53,7.21-abs(i)*.77,0,-a)
    wings(m)
    m.talons('crest')
    m.saddle(17.35,4.99,'navy')
    return m

def bee():
    m=Sculpture('bee',(4.52,16.5,2.11),(0,0,0),(0,12.53,5.97),(4.37,8.79,.24),(0,11.51,-3.3),.4)
    b,p=m.box,m.pair
    b('trunk','fuzz',0,12.25,.44,11.75,10.23,10.62,-5)
    b('trunk','honey',0,13,4.15,12.56,9.77,5.66,8)
    b('trunk','pollen',0,11.7,5.73,10.76,7.99,4.52,13)
    for i in range(4):
        p('trunk','honey' if i%2 else 'pollen',6.04,12.02+.56*(i%2),1.59+1.34*i,
          1.51,6.57-i*.52,1.69,13,0,-14)
    for i,(finish,width,height) in enumerate([('fuzz',11.2,8.81),('honey',11.47,9.17),('fuzz',10.61,8.51),('pollen',8.94,7.15),('cream',6.76,5.72)]):
        b('tail',finish,0,-.29*sin(i),-1.2-2.43*i,width,height,2.76,3)
    b('tail','dark',0,.31,-12.29,3.34,3.42,2.41,8)
    b('tail','horn',0,.55,-14.15,1.38,1.19,2.23,9)
    b('head','fuzz',0,.11,2.03,9.42,7.73,5.72)
    b('head','muzzle',0,-1.01,4.59,4.03,3.24,1.67)
    # Olho composto contínuo, sem íris, pupila ou pálpebra.
    p('head','beeEye',3.36,.36,4.22,3.03,4.69,2.27,0,8,0)
    p('head','beeEye',4.41,.39,2.86,1.13,3.91,2.44,0,8,0)
    p('head','honey',3.05,3.02,3.57,3.53,1.41,3.03,7,-3,-9)
    p('jaw','jaw',1.12,-2.43,5.53,1.51,1.31,1.81,19,-7,10)
    p('jaw','horn',.85,-2.96,6.24,.7,.87,.78,20,-7,19)
    m.feelers('fuzz',2.11,4.84,2.03,.94,3.59,.98,18,0,-18)
    m.feelers('dark',3.11,6.62,3.52,.87,.94,3.73,-11,19)
    m.feelers('pollen',3.65,6.93,5.05,1.23,1.28,1.46)
    b('head','honey',0,3.88,2.73,3.28,1.74,3.21,6)
    for i,leg in enumerate(('forelegs','feet','hindlegs')):
        z=3.61-3.29*i
        m.beam(leg,'fuzz',(-.54,.53,z),(2.56,-1.86,z-.31),1.72,1.84)
        m.beam(leg,'dark',(2.48,-1.51,z-.21),(3.01,-5.17,z-1.35),1.11,1.19)
        b(leg,'horn',3.04,-5.36,z-.5,1.2,.98,2.69,-9)
        if i==2:
            b(leg,'honey',3.4,-3.42,z-1,2.65,3.31,2.86,15)
            b(leg,'pollen',4.32,-3.4,z-.82,1.36,2.73,2.21,13)
    for part,count in [('wing',6),('rearWing',5)]:
        for i in range(count):
            width=3.18
            chord=[2.53,4.45,6.16,7.08,6.19,3.97][i] if count==6 else [2.44,4.71,5.91,4.53,2.51][i]
            mid=-.68*i
            b(part,'glass',i*width+1.58,0,mid,width,.24,chord)
            for sign in (-1,1):
                b(part,'vein',i*width+1.58,0,mid+sign*chord*.49,width,.39,.34)
        m.beam(part,'vein',(0,.1,0),(count*3.08,.1,-count*.64),.31,.26)
    m.saddle(18.48,5.93,'petrol')
    return m

def allay():
    m=Sculpture('allay',(3.21,15.11,-2.03),(12,0,0),(0,17.02,.41),(3.44,15.34,0),(0,11.6,-.35),1.59)
    b,p=m.box,m.pair
    b('trunk','indigo',0,13.59,0,7.73,7.46,5.98)
    b('trunk','mantle',0,16.03,0,9.16,2.52,6.86)
    b('trunk','dark',0,11.71,0,8.1,1.52,6.22)
    b('trunk','gold',0,11.74,3.2,2.36,1.98,.56)
    b('trunk','aqua',0,11.74,3.55,1.18,1.13,.35,0,0,45)
    p('trunk','mantle',2.09,15.26,3.23,2.11,5.41,.85,0,0,-29)
    p('trunk','gold',1.56,15.62,3.81,.47,5.07,.49,0,0,-29)
    p('trunk','ivory',4.07,16.29,.12,3.65,1.87,6.71,0,0,-17)
    p('trunk','gold',4.45,15.54,.16,3.61,.7,6.82,0,0,-17)
    b('glow','light',0,14.05,4.09,1.15,1.16,.55,0,0,45)
    # Capuz profundo. A janela frontal só contém os olhos azuis.
    b('head','ink',0,1.3,.24,5.86,5.04,5.32)
    b('head','indigo',0,1.93,-2.78,6.53,4.51,3.83,-15)
    b('head','mantle',0,4.07,-.34,7.42,1.64,7.91,-4)
    b('head','mist',0,4.13,3.14,4.32,1.44,1.98,5)
    p('head','mantle',3.32,1.21,.28,1.72,5.33,6.69,0,0,8)
    p('head','mist',2.86,1.33,3.57,.94,4.74,.98,0,0,9)
    p('head','gold',2.23,3.52,3.94,2.58,.52,.63,0,0,-23)
    p('head','gold',3.29,.08,3.93,.44,2.34,.46,0,0,9)
    b('head','gold',0,3.69,4.29,1.3,1.27,.47,0,0,45)
    b('head','aqua',0,3.69,4.55,.76,.77,.18,0,0,45)
    p('eyes','aqua',1.29,m.eye_y,2.96,1.49,1.11,.16)
    p('pupils','light',1.29,m.eye_y,3.09,.78,1.04,.16)
    b('feet','mantle',1.1,-2.21,.17,2.46,5.01,3.49,-8,0,11)
    b('feet','indigo',1.85,-5.43,.76,3.11,3.67,4.23,-14,0,6)
    b('feet','gold',1.96,-6.48,1.05,3.23,.68,4.43,-14,0,6)
    b('feet','mist',2.02,-7.17,1.29,3.41,.91,4.57,-14,0,6)
    b('hands','aqua',2.06,-7.98,1.61,1.75,1.86,1.95,-14)
    b('hands','light',1.16,-7.88,2.17,.66,.93,1.21,-11)
    b('tail','indigo',0,-4.71,0,7.94,9.72,5.93)
    b('tail','petrol',0,-5.82,2.88,4.16,9.88,1.21)
    b('tail','gold',0,-9.99,3.55,2.03,2.02,.35,0,0,45)
    b('tail','aqua',0,-9.99,3.78,1.24,1.24,.18,0,0,45)
    for i in range(3):
        p('tail','mantle' if i==0 else 'indigo',2.54+i*1.08,-5.2,.22-i*1.61,
          2.79,10.76-i*.51,6.18,6+i*7,0,8+i*3)
    p('tail','gold',1.98,-5.44,3.46,.56,10.5,.53,6,0,8)
    p('tail','mist',3.94,-10.31,-.44,3.25,1.16,6.63,7,0,8)
    p('tail','gold',4.08,-10.8,-.45,3.31,.56,6.66,7,0,8)
    wings(m,True)
    # Elos de ouro claro num aro octogonal com quatro engastes.
    for i in range(8):
        angle=i*45
        x,z=sin(radians(angle)),cos(radians(angle))
        b('halo','halo',4.56*x,22.83,4.56*z,3.88,.45,.65,0,angle)
        b('halo','gold',4.56*x,22.53,4.56*z,3.85,.22,.69,0,angle)
        if i%2==0:
            b('halo','gold',4.57*x,22.84,4.57*z,1.22,1.26,.93,0,angle,45)
            b('halo','aqua',5.07*x,22.84,5.07*z,.69,.71,.24,0,angle,45)
    p('tack','gold',3.39,23.48,0,2.91,.54,1.12,0,0,-27)
    b('tack','gold',0,23.93,0,5.51,.42,4.55)
    b('tack','petrol',0,24.42,0,5.02,.64,4.26)
    b('tack','indigo',0,24.96,-1.94,5.19,1.39,.85,-9)
    p('tack','gold',2.13,25.16,-1.92,.55,1.35,.93,-9)
    return m

# Cores por material em sete níveis, como nas linhagens terrestres.
ramps={
'ink':'070a15 0b0f1c 101325 14182b 182237 243045 2d4353',
'dark':'11101f 191b29 262738 33374a 46495a 656275 898398',
'gold':'582431 84402e ad5f2c de9033 fbbc54 ffda8a fff3c7',
'leather':'321527 552329 73322c a6482d bf6936 e39653 f1be74',
'hide':'481e22 6a2b29 984433 bf6234 de8548 efa961 f8d592',
'fur':'140e22 211529 2e2033 463042 62404b 865050 b07156',
'brown':'271622 3c1d28 582732 763731 995036 c07144 e8a760',
'rust':'321325 5a2529 8a3926 b3502b d47031 ee9b4c ffd987',
'mane':'532026 7c3021 ae4a21 db722f f7963d ffb966 ffe9ae',
'ear':'3d182c 66273b 903d49 b75b56 da8069 efa182 ffd1a6',
'belly':'21152d 331e33 45293b 65404c 885451 a57062 d59c76',
'bib':'743f33 a75f35 cd8148 e9a863 f9c77e ffe6a6 fff3cb',
'muzzle':'271620 41202a 61343a 834e44 aa7153 c18c67 e3b582',
'jaw':'291829 512c33 764440 a86349 d88b60 ecac78 ffdeab',
'bone':'744942 a26d52 c29668 e4b881 f1d4a1 ffe8c0 fff6dc',
'horn':'110f21 1b1727 2c253a 40364b 625668 8a8080 bab2a6',
'ankle':'502536 7e372c a7562d d4833c f3ac49 ffd269 fff0a7',
'film':'130f21 24142e 3b213d 512b48 673552 914355 bb5e64',
'rib':'291b2a 472536 703142 97493d bd6741 d18455 e8b275',
'amber':'91251d bd4013 de6312 fba216 ffd451 ffee91 fffacb',
'fuzz':'0d0e1e 181727 272332 362e3a 504043 695050 916654',
'pollen':'9d481c cc6c13 ee9321 fbc131 ffdf58 ffee89 fff6c7',
'honey':'602420 933916 c45a10 e9881b ffac26 ffcb50 ffec8c',
'cream':'97644c b28359 cca474 eac793 f5dfae fff3d0 fffff3',
'beeEye':'080913 0d101d 121829 1b2435 293849 516478 90b9bf',
'glass':'65999ea4 91b5bc88 b0d8d79b cce5d988 e2f0dfa8 fff8d5bc fffdeef5',
'vein':'715436 976a3f bd8c50 d3ad6c e6cb84 f9ecae fffad2',
'petrol':'092039 0b3447 10535f 1a737d 389891 7fc7aa afe4c8',
'indigo':'0c1122 101831 1b2543 253656 385379 55769b 7c9cb6',
'mantle':'142034 23345b 2a5273 356c8a 4c91a4 7ebfce baf3ec',
'mist':'244357 335d71 428995 68b3b8 9cd4cc c4eee0 ecfffa',
'ivory':'657681 839599 abbebd d6dfcc f6ebce fff9e6 ffffff',
'snow':'788ea9 99afbc c0d1d1 e6eddf f9f7e5 fffbef ffffff',
'plume':'31485e 4a7186 6896ac 8fb5c6 b3d3dd e0edef fdfdf5',
'aqua':'10455d 0a7890 0ba4bb 17dbdf 7affee d4fffd ffffff',
'light':'99ddef bdeef0 e5faf8 f6fff6 fffef3 ffffff ffffff',
'halo':'a45e2b dc9130 ffc356 ffde87 fff5b9 fffadb fffff4',
'wine':'300f2a 52132f 761f37 982d3a c24342 dd6653 f79b73'
}

parrots=[
    ('c52f32','f9b429','1c78aa','272647','e94d35','49c2ca'),
    ('235da5','60c6cb','354699','171f4d','398ee3','a2e8ec'),
    ('429049','b5c345','147275','183b40','93bd45','57bc9b'),
    ('168f9c','ffb438','275497','182a54','32c7bf','6fb8ed'),
    ('838795','efc866','566076','272b40','bdbabe','aabcca')]

def gradient(rgb):
    channels=bytes.fromhex(rgb)
    tones=[]
    for light in [.32,.56,.78,1,1.18,1.34,1.62]:
        color=bytes(min(255,round(c*light+max(0,light-1)*70+max(0,1-light)*tint))
                    for c,tint in zip(channels,(12,8,33)))
        tones.append(color.hex())
    return ' '.join(tones)

def pigment(form,f,face,x,y,w,h):
    seed=(x*3643+y*2797+x*y*167+w*311+h*7)%941
    edge=min(x,y,w-1-x,h-1-y)
    top=face=='top'
    side=face not in ('top','bottom')
    tone=3+int(top)-int(face=='bottom')+int(seed<163)-int(seed>789)
    if f=='beeEye':
        tone=1+int(y<h*.52)+int((x+2*y)%4==0)
        if top:tone=3
        if face=='front' and w>=4:
            if y==1 and x==1:tone=6
            elif (x,y) in ((2,1),(1,2)):tone=4
    elif f in ('amber','aqua'):
        tone=3+(y*2>=h)+(x==0)-(y==0)
    elif f in ('ink','light'):
        tone=3+(seed<63)
    elif f in ('leather','gold','hide','halo'):
        if edge==0:
            tone=5 if y==0 or x==0 else 1
        elif edge==1 and min(w,h)>4 and x in (1,w-2) and y in (1,h-2):
            tone=6
        if min(w,h)<=2:tone=4+int(top)-(seed<144)
        if f=='halo':tone+=1
    elif f in ('fur','brown','rust','mane','fuzz','honey','pollen','bib','muzzle','belly','cream','jaw'):
        if side:
            tone+=int(y<h*.24)-int(y>h*.68)
            if y>=h-1-(x//2)%2:tone-=1
            if f in ('honey','pollen','fuzz','mane') and seed%5==1:tone+=1
            if f=='rust' and face=='front' and abs(x-w/2)<max(.6,w*.16-y*.23):f='mane'
            if f=='muzzle' and y>=h*.52:f='bib'
            if f=='honey' and y>=h-1-(x//2)%3:f='fuzz'
            if f=='fuzz' and y<2 and seed%4==1:f='brown'
    elif f in ('mantle','indigo','petrol','wine','mist'):
        if side:
            tone+=(x%4==1)-(x%4==3)-(y>=h-2)
            if h>=6 and w>=4 and y in (1,h-2):f='gold' if x%3 else 'mist'
            if h>=8 and w>=4 and y>=h-4 and (x+y)%3==0:f='mist'
            if h>=5 and w>=5 and x in (0,w-1):tone-=1
    elif f in ('plume','snow','ivory','flight','sky','crest','scarlet','golden','navy'):
        # As barbas se afastam da haste central; cor mais fechada na ponta.
        a,b,l,t=(x,y,w,h) if w>=h else (y,x,h,w)
        if t>=3 and l>t:
            tone+=int(b==t//2)-int(b in (0,t-1))
            if (a+abs(b-t//2))%4==0:tone-=1
        if a>=l-1 and l>4:tone-=1
        if side and h>=4:
            tone+=(y<h*.27)-(y>h*.68)
            if y>=h-1-x%2:tone-=1
        if f=='flight' and l>=8 and a==l-3:f='sky'
        if f=='plume' and l>=9 and a==l-3:f='ivory'
        if f in ('snow','ivory','plume') and top:tone-=1
    elif f=='film':
        tone=2+int(top)+int(y>h*.71)-int(y<2)
        if y>=h-1:tone-=2
        elif y==h-2:tone+=1
        if seed%19==1:tone+=1
        if y>h-2:tone-=1
    elif f=='glass':
        tone=3+int(seed<142)
        if edge==0:tone=5
        if (x+y//2)%5==0:tone-=1
    elif f=='ear':
        tone+=int(y>h*.62)-int(edge==0)
    elif f in ('bone','horn','ankle','rib'):
        tone+=int(y==0)-int(y==h-1)
    return f+str(max(0,min(6,tone)))

def tex_size(cube):
    return tuple(max(1,round(v*1.5)) for v in cube.size)

def atlas(model,regions,variant):
    import struct,zlib
    colors=ramps.copy()
    if model.name=='hawk':
        colors.update(zip(('crest','golden','flight','navy','scarlet','sky'),map(gradient,parrots[variant])))
    pixels=texture(model.name,regions,512,pigment)
    path=assets/'entity'/'great_fliers'/(model.name+(str(variant) if model.name=='hawk' else '')+'.png')
    palette={k+str(i):c for k,s in colors.items() for i,c in enumerate(s.split())}
    if model.name!='bee':
        png(path,pixels,{k:v[:6] for k,v in palette.items()})
        return
    # Translucidez apenas nos painéis da mamangava.
    table={k:bytes.fromhex(v if len(v)==8 else v+'ff') for k,v in palette.items()}
    table['.']=bytes(4)
    raw=b''.join(bytes(1)+b''.join(table[c] for c in row) for row in pixels)
    def chunk(tag,data):
        return struct.pack('>I',len(data))+tag+data+struct.pack('>I',zlib.crc32(tag+data))
    path.parent.mkdir(parents=True,exist_ok=True)
    path.write_bytes(bytes.fromhex('89504e470d0a1a0a')+chunk(b'IHDR',struct.pack('>IIBBBBB',512,512,8,6,0,0,0))
                     +chunk(b'IDAT',zlib.compress(raw,9))+chunk(b'IEND',b''))

def relief_for(model):
    # Compara no mesmo espaço as peças que partem juntas, inclusive os adornos.
    groups = {'trunk':'body','tack':'saddle','glow':'body','halo':'body',
              'eyes':'head','pupils':'head','sensorL':'head','sensorR':'head',
              'crest':'head','jaw':'head','hands':'feet','toes':'feet',
              'forelegs':'feet','hindlegs':'feet','fanR':'tail','fanL':'tail'}
    pieces={}
    transforms={}
    for i,c in enumerate(model.boxes):
        name='piece'+str(i)
        w,h,d=c.size
        pieces[name]=[(c.finish,-w/2,-h/2,-d/2,w,h,d)]
        transforms[name]=(groups.get(c.part,c.part),(*c.center,*map(radians,c.angles)))
    return superficies.offsets(pieces,transforms)

def generate():
    lines=['package dev.wildbonds.client;', '', 'import net.minecraft.client.model.*;',
           'import org.joml.Vector3f;', '', '/** Geometria e UV geradas por scripts/flight_materials.py. */',
           'final class FlightMesh {','    private FlightMesh() {}']
    def floats(seq):
        return ', '.join(f'{round(n,6)}f' for n in seq)
    for m in (bat(),hawk(),bee(),allay()):
        parts=defaultdict(list)
        for cube in m.boxes:
            parts[cube.part].append((cube.finish,0,0,0,*tex_size(cube)))
        regions=layout(parts,512)
        for variant in range(5 if m.name=='hawk' else 1):
            atlas(m,regions,variant)
        lines+=['',f'    static FlightSculpture {m.name}() {{',
                '        var data = new ModelData();','        var root = data.getRoot();']
        relief=relief_for(m)
        print(m.name,len(relief),'peças com ajuste de relevo')
        for part in dict.fromkeys(c.part for c in m.boxes):
            lines.append(f'        var {part} = root.addChild("{part}", ModelPartBuilder.create(), ModelTransform.NONE);')
        for i,c in enumerate(m.boxes):
            x,y,z=c.center
            w,h,d=tex_size(c)
            u,v=regions[c.finish,w,h,d]
            rx,ry,rz=map(radians,c.angles)
            lines.append(f'        {c.part}.addChild("box{i}", ModelPartBuilder.create().uv({u}, {v})'
                         f'.cuboid({floats((-w/2,-h/2,-d/2))}, {w}, {h}, {d}),')
            lines.append('            ModelTransform.of('+floats((x,-y,-z,rx,-ry,-rz))+'));')
        lines.append('        var model = TexturedModelData.of(data, 512, 512).createModel();')
        for i,c in enumerate(m.boxes):
            bias=relief.get(('piece'+str(i),0),(0,0,0))
            ratio=tuple((n+2*pad)/k for n,k,pad in zip(c.size,tex_size(c),bias))
            lines.append(f'        scale(model.getChild("{c.part}").getChild("box{i}"), {floats(ratio)});')
        anchors=',\n            '.join('new Vector3f('+floats(v)+')' for v in m.anchors)
        lines+=['        return new FlightSculpture(model,',f'            {anchors}, {m.eye_y}f);','    }']
    lines+=['','    private static void scale(ModelPart part, float x, float y, float z) {',
            '        part.xScale = x;','        part.yScale = y;','        part.zScale = z;','    }','}']
    (client/'FlightMesh.java').write_text('\n'.join(lines)+'\n',encoding='utf8')

if __name__=='__main__':
    generate()
