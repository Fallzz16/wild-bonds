package dev.wildbonds.client;

import dev.wildbonds.persistence.*;
import java.util.*;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;

final class RelicModels {
    private record Skin(ModelPart root,RenderLayer layer,RenderLayer fire){}
    private static final Map<String,Skin> skins=new HashMap<>();
    static boolean matches(String id){
        return "nevastro".equals(id)||"morte".equals(id)||"vigilia".equals(id);
    }
    static void adult(MobEntity mob,String id,MatrixStack s,VertexConsumerProvider buffers,int light,int overlay,float dt){
        s.push();
        s.translate(0,1.501,0);
        // 60 pixels from sole to snow cap, aligned to the vanilla golem's 2.7 block frame.
        if(id.equals("nevastro")) s.scale(.72f,.72f,.72f);
        if(id.equals("morte"))s.scale(.68f,.88f,.76f);
        draw(id,s,buffers,light,overlay,mob.age+dt,mob.limbAnimator.getPos(dt),mob.limbAnimator.getSpeed(dt),
            false,MathHelper.clamp(MathHelper.wrapDegrees(mob.headYaw-mob.bodyYaw),-42,42)*.0115f,
            Powers.age(mob,dt),mob.hasPassengers(),mob,dt);
        s.pop();
    }
    static void cub(String id,MatrixStack s,VertexConsumerProvider buffers,int light,float t,float step,float speed){
        s.push();
        float scale=id.equals("vigilia")?9.2f:7.6f;
        s.scale(scale,-scale,scale);
        if(id.equals("morte"))s.scale(.82f,1,.88f);
        draw(id,s,buffers,light,OverlayTexture.DEFAULT_UV,t,step,speed,true,0,-100,false,null,0);
        s.pop();
    }
    private static void draw(String id,MatrixStack s,VertexConsumerProvider buffers,int light,int overlay,
                             float t,float step,float speed,boolean cub,float yaw,float action,boolean mounted,MobEntity mob,float dt){
        var skin=skins.computeIfAbsent(id,key->{
            var texture=Identifier.of("wildbonds","textures/entity/mutations/"+key+".png");
            var root=switch(key){
                case "morte"->RelicParts.morte();case "vigilia"->RelicParts.vigilia();
                default->RelicParts.nevastro();
            };
            return new Skin(MeshFinish.finish(root,texture),PigmentLayer.skin(texture),
                key.equals("nevastro")?RenderLayer.getEntityTranslucentEmissive(texture,false):
                key.equals("morte")?RenderLayer.getEntityTranslucent(texture):null);
        });
        var d=new Draw(s,new HybridSurfaces(buffers.getBuffer(skin.layer)),skin.root,light,overlay);
        var armor=cub||mob==null?null:MountArmor.equipped(mob);
        float stride=Math.min(1,Math.max(0,speed)),breath=sin(t*.106f);
        float phase=step*(id.equals("morte")?.51f:id.equals("vigilia")?.73f:.59f);
        float swing=sin(phase)*stride;
        float contact=dev.wildbonds.mount.EpicTiming.impact(id);
        float cock=pulse(action,0,contact-4,contact);
        float hit=pulse(action,contact-4,contact+.45f,contact+11);
        float settle=pulse(action,contact+4,contact+10,contact+16);
        float transfer=pulse(action,1,contact-6,contact-1);
        float drive=pulse(action,contact-6,contact-1,contact+8);
        float weight=stride*(.5f+.5f*sin(phase*2-.9f));
        var boarding=mounted && mob!=null && mob.getFirstPassenger()!=null?MountStep.on(mob.getFirstPassenger(),mob):null;
        float beat=boarding==null?22:boarding.phase(mob,dt);
        switch(id){
            case "morte" -> {
                float offer=MountStep.ramp(0,4,beat)-MountStep.travel(7,21,beat);
                float drift=-8.1f*offer+.71f+breath*.48f+weight*.18f+.63f*transfer-1.23f*drive+.44f*settle;
                for(int side=-1;side<=1;side+=2){
                    float a=side*swing*.27f;
                    d.part("leg",side*2.8f,7*cos(a),0,a,0,0);
                    d.part(side<0?"hemL":"hemR",0,21.6f+drift,0,.032f*breath+.18f*stride+side*sin(t*.145f-1.46f)*.062f-.082f*settle,0,-.016f*side*hit);
                }
                d.part("cape",0,33.7f+drift,4.1f,.14f*offer+.035f+.03f*sin(t*.103f-1)+stride*.16f+.18f*hit,.06f*swing+.14f*settle-.11f*drive,0);
                d.begin(0,drift,0,0,.052f*swing-.22f*transfer+.24f*drive-.051f*settle,.03f*drive);
                d.paint("body");
                if(armor!=null){
                    FittedArmor.relic(skin.root.getChild("body"),armor,s,buffers,light);
                    d=new Draw(s,new HybridSurfaces(buffers.getBuffer(skin.layer)),skin.root,light,overlay);
                }
                s.pop();
                d.head(0,33.3f+drift,-.55f-2*offer,.12f+.27f*offer+.04f*sin(t*.106f-.4f)+.17f*hit,yaw,-.03f*breath,cub);
                // A single wrist frame drives the weapon and the lower grip.
                float ax=-8.6f-2*cock+4*hit,ay=31.4f+drift+.54f*sin(t*.106f-.6f)+2*cock-3*hit;
                float az=-12.6f-.42f*swing-7*hit,roll=.13f+.028f*breath-.15f*cock+.29f*hit;
                float sweep=.056f*swing-.72f*cock+1.53f*hit-.11f*settle;
                float elbow=-12-1.8f*cock+2.9f*drive;
                float rear=-4+4.5f*cock-5.1f*drive;
                ax+=2.2f*drive;ay+=2.3f*settle;az+=3.8f*cock;
                roll+=.22f*drive-.13f*settle;
                d.link("sleeve",-8,31+drift,0,elbow,23+drift,rear);
                d.link("cuff",elbow,23+drift,rear,ax,ay,az);
                d.begin(ax,ay,az,0,sweep,roll);
                d.paint("scythe");d.paint("knuckles");
                s.pop();
                float hold=mounted?MountStep.ramp(0,3.6f,beat):0;
                float ex=7+hold*5+2*offer,ey=22+drift-2.1f*offer,ez=-6+hold*4-6.8f*offer;
                d.link("sleeve",8,31+drift,0,ex,ey,ez);
                if(mounted&&hold>0){
                    var point=dev.wildbonds.mount.RideForm.palm(mob,beat).multiply(16/mob.getScale());
                    float x=(float)point.x/.68f,y=(float)point.y/.88f,z=-(float)point.z/.76f;
                    float grip=-7.4f*sin(roll);
                    x=MathHelper.lerp(hold,ax+grip*cos(sweep),x);
                    y=MathHelper.lerp(hold,ay-7.4f*cos(roll),y);
                    z=MathHelper.lerp(hold,az-grip*sin(sweep),z);
                    d.link("cuff",ex,ey,ez,x,y-1.5f,z);
                    d.part("palm",x,y,z,0,sweep*(1-hold),roll*(1-hold));
                }else{
                    float dx=-7.4f*sin(roll);
                    float gx=ax+dx*cos(sweep),gy=ay-7.4f*cos(roll),gz=az-dx*sin(sweep);
                    d.link("cuff",ex,ey,ez,gx+1,gy,gz);
                    d.part("grip",gx,gy,gz,0,sweep,roll);
                }
                var setting=net.minecraft.client.MinecraftClient.getInstance().options.getParticles().getValue();
                int wisps=switch(setting){case MINIMAL->0;case DECREASED->8;default->16;};
                if(wisps>0){
                    var fog=buffers.getBuffer(skin.fire);
                    float slash=pulse(action,contact-3,contact+1,contact+6);
                    if(slash>.01f)for(int j=0;j<wisps;j++){
                        float u=(float)j/wisps;
                        float a=sweep-1.78f*u;
                        d.begin(ax+12*cos(a),ay+17-6*u,az-12*sin(a),0,a,roll);
                        float size=(1-u)*slash;
                        s.scale(2*size,.42f*size,.84f*size);
                        skin.root.getChild("mist").render(s,fog,light,OverlayTexture.DEFAULT_UV,0x8a493954);
                        s.pop();
                    }
                    for(int i=0;i<wisps;i++){
                        float u=((t+i*17)%43)/43, a=i*2.4f+.35f*u;
                        float size=.42f+u*.72f;
                        d.begin((11+6*u)*cos(a),1.42f+u*u*(4+2*cos(i*3.7f)),(7+5*u)*sin(a),0,a,0);
                        s.scale(size,.32f+u*.55f,size);
                        int alpha=(int)(106*sin(3.14159f*u));
                        skin.root.getChild("mist").render(s,fog,light,OverlayTexture.DEFAULT_UV,(alpha<<24)|0xffffff);
                        s.pop();
                    }
                }
            }
            case "nevastro" -> {
                float drop=1.15f*weight-.26f*breath+2.46f*transfer+.34f*drive+.94f*hit-.35f*settle;
                float twist=(.091f*swing-.39f*transfer+.43f*drive-.059f*settle);
                float lean=.043f+.05f*stride-.13f*transfer+.15f*drive-.035f*settle;
                float help=MountStep.ramp(0,4,beat)-MountStep.ramp(6,14,beat);
                drop+=help*4.5f;
                lean+=help*.19f;
                d.begin(0,16-drop,0,lean,twist,.032f*swing);
                d.begin(0,-16,0,0,0,0);
                d.paint("body");
                if(armor!=null){
                    FittedArmor.relic(skin.root.getChild("body"),armor,s,buffers,light);
                    d=new Draw(s,new HybridSurfaces(buffers.getBuffer(skin.layer)),skin.root,light,overlay);
                }
                s.pop();
                for(int side=-1;side<=1;side+=2){
                    if(boarding!=null && boarding.side()==side)continue;
                    boolean throwing=side<0;
                    float extension=throwing?cock*1.27f-hit*1.64f+.25f*settle:-.81f*transfer+.53f*drive;
                    d.begin(20*side,16.8f,-.05f,-side*swing*.43f+.14f+extension,0,
                        -side*(.084f+.026f*breath+(throwing?.46f*cock:.12f*hit)));
                    d.paint("arm");
                    d.begin(0,-11,0,-.42f+.061f*sin(t*.11f-1)+side*.18f*sin(phase-.6f)*stride
                        -(throwing?.5f*cock-.27f*hit:.36f*cock),0,side*.12f);
                    s.scale(1.18f,1.18f,1.18f);
                    d.paint(side<0?"fistL":"fistR");
                    if(throwing&&action>0&&action<contact)d.part("ball",0,-12,-10,0,0,0);
                    s.pop();s.pop();
                }
                s.pop();
                for(int side=-1;side<=1;side+=2){
                    if(boarding!=null && boarding.side()==side){
                        var pad=dev.wildbonds.mount.RideForm.snowHand(mob,beat,side).multiply(16/(.72*mob.getScale()));
                        float x=(float)pad.x,y=(float)pad.y,z=-(float)pad.z;
                        float handoff=MountStep.ramp(4,14,beat)-MountStep.ramp(18,22,beat);
                        float shoulder=32.8f-drop;
                        float ey=shoulder-10.8f+8.4f*handoff;
                        float ez=-3.5f-7.2f*handoff;
                        d.link("arm",side*20,shoulder,-.05f,side*20,ey,ez);
                        d.link(side<0?"fistL":"fistR",side*20,ey,ez,x,y-3,z);
                    }
                    float a=phase+(side>0?0:3.141593f);
                    float lift=positive(cos(a))*stride;
                    float reach=stride*5.7f*sin(a)+side*1.84f*transfer;
                    float floor=EpicFeet.support(mob,side<0?0:1,dt,6.8f*side,reach,.72f);
                    d.leg(6.8f*side,16-drop,0,7,9,reach,3.8f*lift+floor,1,"leg","shin");
                }
                // Keep the crown level for the passenger. The shoulders can still turn below it.
                d.begin(0,mounted?38:38-drop,mounted?0:-1.2f,
                    mounted?0:.045f+.035f*breath-.05f*weight,yaw,mounted?0:-.035f*breath);
                if(cub)s.scale(1.13f,1.13f,1.13f);
                d.paint("head");
                // Draw after all opaque parts. Emission is independent of the sun and coat dye.
                var fire=new Draw(s,buffers.getBuffer(skin.fire),skin.root,
                    LightmapTextureManager.MAX_LIGHT_COORDINATE,OverlayTexture.DEFAULT_UV);
                fire.paint("ember");
                fire.breathe(t);
                s.pop();
            }
            default -> {
                float fast=smooth(.58f,.99f,stride);
                float bounce=weight*(.6f+.65f*fast)+breath*.14f;
                float rear=-.044f*transfer+.043f*drive;
                bounce+=.78f*transfer-.28f*hit;
                d.begin(0,-bounce+9*sin(rear),0,-rear+.035f*stride*sin(phase*2),0,.02f*swing);
                d.paint("body");
                if(armor!=null){
                    FittedArmor.relic(skin.root.getChild("body"),armor,s,buffers,light);
                    d=new Draw(s,new HybridSurfaces(buffers.getBuffer(skin.layer)),skin.root,light,overlay);
                }
                d.begin(0,23.9f,-11.9f,.023f*breath+stride*.103f*sin(2*phase-.4f)+.14f*cock-.32f*hit+.034f*settle,
                    yaw+.19f*settle,.023f*swing);
                if(cub)s.scale(1.13f,1.13f,1.13f);
                d.alert(t,drive,hit,settle);
                s.pop();
                d.begin(0,22.1f,16.42f,.28f*stride+.06f*breath,.27f*breath+.26f*swing,0);
                d.paint("tail");
                d.part("tip",0,-9.9f,2.87f,.19f+.16f*sin(t*.12f-1)+.23f*stride,.23f*sin(phase-.7f),0);
                s.pop();s.pop();
                for(int side=-1;side<=1;side+=2)for(int pair=-1;pair<=1;pair+=2){
                    float a=phase+(side*pair<0?3.141593f:0)+fast*(side*.37f+pair*.55f);
                    float lift=positive(cos(a))*stride;
                    float rootY=17.5f-bounce+(pair<0?16:1)*sin(rear);
                    float reach=7.8f*stride*sin(a)-rear*7;
                    float floor=EpicFeet.support(mob,(side<0?0:1)+(pair<0?0:2),dt,side*4.62f,pair*11.67f+reach,1);
                    d.leg(side*4.62f,rootY,pair*11.67f,7.8f,9.7f,reach,
                          lift*(3.4f+fast*2)+floor,-pair,
                          pair<0?"legFore":"legHind",pair<0?"shinFore":"shinHind");
                }
            }
        }
    }
    private static float sin(float x){return MathHelper.sin(x);}
    private static float cos(float x){return MathHelper.cos(x);}
    private static float positive(float x){return Math.max(0,x);}
    private static float smooth(float a,float b,float x){
        float v=MathHelper.clamp((x-a)/(b-a),0,1);return v*v*(3-2*v);
    }
    private static float pulse(float x,float a,float b,float c){return smooth(a,b,x)-smooth(b,c,x);}
    private record Draw(MatrixStack s,VertexConsumer v,ModelPart root,int light,int overlay){
        void paint(String key){root.getChild(key).render(s,v,light,overlay);}
        // Four local emitters. Use the head matrix for the entire particle lifetime, even
        // on portraits and babies. No world spawns, networking, or render-rate-dependent RNG.
        void alert(float time,float lift,float flash,float follow){
            var skull=root.getChild("head");
            for(int side=-1;side<=1;side+=2){
                int base=side<0?49:64;
                float flick=.163f*pulse((time+(side<0?0:7))%87,2,5,13)+.29f*lift-.15f*follow;
                for(int i=base;i<base+3;i++){
                    var part=skull.getChild("facet"+i);
                    part.pitch+=flick;part.yaw+=side*lift*.28f;
                }
            }
            if(flash>.2f)for(int i=42;i<=57;i+=15)skull.getChild("facet"+i).visible=false;
            try{paint("head");}
            finally{
                for(int i=42;i<=57;i+=15)skull.getChild("facet"+i).visible=true;
                for(int base=49;base<=64;base+=15)for(int i=base;i<base+3;i++)skull.getChild("facet"+i).resetTransform();
            }
            if(flash>.2f)for(int i=42;i<=57;i+=15)
                skull.getChild("facet"+i).render(s,v,LightmapTextureManager.MAX_LIGHT_COORDINATE,overlay,0xff91ffcf);
        }
        void breathe(float t){
            var setting=net.minecraft.client.MinecraftClient.getInstance().options.getParticles().getValue();
            int count=switch(setting){case MINIMAL->0;case DECREASED->2;default->4;};
            float exhale=(t+22)%48;
            if(exhale>23)return;
            for(int side=-1;side<=1;side+=2)for(int socket=0;socket<2;socket++){
                boolean eye=socket==0;
                for(int i=0;i<count;i++){
                    float u=(exhale-2.4f*i-(eye?0:3)-(side<0?.8f:0))/11;
                    if(u<=0||u>=1)continue;
                    float x=side*((eye?5:8)+(eye?1.9f:4.5f)*u+.64f*sin(i*2.4f+4*u));
                    float y=(eye?12.4f:7.7f)+(eye?6.4f:3.9f)*u*u+.52f*cos(i*5+side+t*.18f);
                    float z=-12.15f-(eye?3.8f:6f)*u;
                    float size=(eye?.92f:1.12f)*(1-.12f*i)*sin(u*3.14159f);
                    begin(x,y,z,.2f*sin(t*.3f+i),0,side*.24f);
                    s.scale(size,size,size);
                    paint("spark");
                    s.pop();
                }
            }
        }
        void begin(float x,float y,float z,float pitch,float yaw,float roll){
            s.push();
            s.translate(x/16,-y/16,z/16);
            if(yaw!=0)s.multiply(RotationAxis.POSITIVE_Y.rotation(yaw));
            if(pitch!=0)s.multiply(RotationAxis.POSITIVE_X.rotation(pitch));
            if(roll!=0)s.multiply(RotationAxis.POSITIVE_Z.rotation(roll));
        }
        void part(String key,float x,float y,float z,float p,float t,float r){
            begin(x,y,z,p,t,r);paint(key);s.pop();
        }
        void head(float x,float y,float z,float p,float t,float r,boolean cub){
            begin(x,y,z,p,t,r);
            if(cub)s.scale(1.13f,1.13f,1.13f);
            paint("head");s.pop();
        }
        void link(String key,float x,float y,float z,float tx,float ty,float tz){
            float dx=tx-x,dy=y-ty,dz=tz-z;
            float flat=MathHelper.sqrt(dx*dx+dz*dz);
            begin(x,y,z,(float)Math.atan2(flat,dy),(float)Math.atan2(dx,dz),0);
            s.scale(1,MathHelper.sqrt(flat*flat+dy*dy)/(key.equals("cuff")?12:10),1);
            paint(key);s.pop();
        }
        // Inverse kinematics in the sagittal plane. Preserve the sole height on stance.
        void leg(float x,float y,float z,float upper,float lower,float reach,float lift,int bend,String thighPart,String shinPart){
            lower-=2; // articulation to ankle, sole is two pixels below it
            y-=2;
            float strideY=MathHelper.sqrt(positive((upper+lower)*(upper+lower)-reach*reach*.68f));
            y=Math.min(y,strideY+lift);
            float vertical=Math.max(1,y-lift);
            float limit=MathHelper.sqrt(positive((upper+lower)*(upper+lower)-vertical*vertical));
            // Let the hip travel fore and aft when the foot would overextend.
            float hip=reach*.18f;
            float dz=MathHelper.clamp(reach-hip,-limit,limit);
            float distance=MathHelper.sqrt(vertical*vertical+dz*dz);
            float knee=(float)Math.acos(MathHelper.clamp((distance*distance-upper*upper-lower*lower)/(2*upper*lower),-1,1))*bend;
            float thigh=(float)(Math.atan2(dz,vertical)-Math.atan2(lower*sin(knee),upper+lower*cos(knee)));
            begin(x,y,z+hip,thigh,0,0);paint(thighPart);
            begin(0,-upper,0,knee,0,0);
            paint(shinPart);
            // Keep the sole flat while planted. Release the ankle during swing.
            float heel=lower;
            float toe=-(thigh+knee)*(1-.55f*smooth(.25f,2.6f,lift));
            part("foot",0,-heel,0,toe,0,0);
            s.pop();
            s.pop();
        }
    }
}
