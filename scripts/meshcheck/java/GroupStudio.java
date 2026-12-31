package dev.wildbonds.client;

import dev.wildbonds.persistence.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Poses controladas em uma cópia de WB-A01. Nenhuma entidade é inserida no mundo. */
public final class GroupStudio extends Screen {
    final Path folder;
    public boolean finished;
    final String[] representatives={"obsidiana","dunal","mimosa","agulha","malhado","boto","fagulha","cabrito","presa","alazul","bronze","linho","micelia","labareda","caramelo","rosado","glaciarca","saltador","bastiao","felpudo","trufao","fiandeira","fornalha","capucho","cacador","morce","favo","fenix","uivador","brejo","mosassauro","cacharonte","nautilarca","aracnolula","rasgamar"};
    final List<String> all=FilesHelper.ids();
    int index=Integer.getInteger("wb.start",0),tick,elapsed,span;
    MobEntity model;
    public GroupStudio(Path folder){
        super(Text.literal("WB-A01"));
        this.folder=folder;
        try{Files.createDirectories(folder);}catch(IOException e){throw new UncheckedIOException(e);}
    }
    static class FilesHelper{
        static List<String> ids(){
            if(Boolean.getBoolean("wb.relics"))return List.of("morte","nevastro","vigilia");
            var ids=new TreeSet<String>();
            for(var style:GroupStyle.values())ids.addAll(List.of(style.forms.split(" ")));
            ids.addAll(ChickenMotion.FORMS);ids.addAll(FrogLeap.FORMS);ids.addAll(BatFlight.FORMS);
            ids.addAll(BeeFlight.FORMS);ids.addAll(ParrotFlight.FORMS);
            return List.copyOf(ids);
        }
    }
    private final String[] looks={"atol","tropeiro","oitamar","constelacao","brejinho","zefiro",
        "ancora","mialote","arrieiro","queixudo","veludo_pardo","carminato","anuro","bambrosa","marulho","tecelao_pardo","pegaso","nectar","propolis",
        "degelo","nenufar","sucata","abalo","rolinho"};
    private final float[] sizes=new float[6],ox=new float[6],oy=new float[6];
    private float zoom;
    private boolean mountedPreview, horseSeat, snowSeat;
    // Run on fresh geometry so the captured portraits keep their bind poses.
    private static void checkDigits(net.minecraft.client.model.ModelPart root,String... hands){
        var seen=Collections.newSetFromMap(new IdentityHashMap<net.minecraft.client.model.ModelPart,Boolean>());
        for(var hand:hands){
            for(var digit:List.of("thumb","index","middle","ring","little")){
                var a=root.getChild(hand).getChild(digit);
                var b=a.getChild("middle");
                var c=b.getChild("tip");
                for(var joint:List.of(a,b,c)){
                    if(!seen.add(joint))throw new AssertionError("Shared finger joint "+hand);
                    var original=joint.pitch;
                    var rest=endpoint(a,b,c);
                    joint.pitch+=.34f;
                    if(endpoint(a,b,c).distanceSquared(rest)<1e-6)throw new AssertionError("Rigid "+hand+" "+digit);
                    joint.resetTransform();
                    if(joint.pitch!=original||endpoint(a,b,c).distanceSquared(rest)>1e-8)
                        throw new AssertionError("Rest pose lost "+hand);
                }
            }
        }
        System.out.println("WBRIG "+seen.size()+" independent pivots "+Arrays.toString(hands));
    }
    private static org.joml.Vector3f endpoint(net.minecraft.client.model.ModelPart... chain){
        var matrices=new net.minecraft.client.util.math.MatrixStack();
        for(var part:chain)part.rotate(matrices);
        return matrices.peek().getPositionMatrix().transformPosition(new org.joml.Vector3f(0,.10f,0));
    }

    private final float[] dx=new float[4],dy=new float[4];
    private void catalog(DrawContext g){
        String id=all.get((index%(2*all.size()))/2),key=id;
        boolean cub=(index&1)==1;
        if(model==null){
            var n=new NbtCompound();
            for(var variant:Lineages.VARIANTS)if(variant.natural().equals(id)){
                n.putBoolean("natural",true); key=variant.epic();
            }
            model=Objects.requireNonNull(Atlas.portrait(client.world,key,n,cub,new UUID(91,id.hashCode())));
            model.setPosition(client.player.getX(),client.player.getY(),client.player.getZ());
            if(model instanceof net.minecraft.entity.passive.BatEntity bat)bat.setRoosting(false);
            model.setOnGround(!(model instanceof net.minecraft.entity.passive.DolphinEntity));
            model.prevX=model.getX();model.prevY=model.getY();model.prevZ=model.getZ();
            zoom=MarineEpic.byId(key)!=null?12:cub?96:55;
            Arrays.fill(dx,0);Arrays.fill(dy,42);tick=0;
            if(index>=2*all.size()){zoom=sizes[index-6];dx[0]=ox[index-6];dy[0]=oy[index-6];}
            System.out.println("WBREF "+id+" "+cub+" "+net.minecraft.registry.Registries.ENTITY_TYPE.getId(model.getType()));
        }
        g.fill(0,0,width,height,0xffd6e4de);g.draw();
        if(Boolean.getBoolean("wb.relics")&&((index==6&&!mountedPreview)||
                (index==8&&Boolean.getBoolean("wb.stills")&&!snowSeat))){
            boolean snow=index==8;
            if(!snow&&Boolean.getBoolean("wb.stills")){
                checkDigits(RelicParts.morte(),"knuckles","grip","palm");
                checkDigits(RelicParts.nevastro(),"fistL","fistR");
            }
            var rider=new net.minecraft.client.network.OtherClientPlayerEntity(client.world,
                new com.mojang.authlib.GameProfile(new UUID(118,1),"WB"));
            try{
                var field=GroundMounts.class.getDeclaredField("VISIBLE");
                field.setAccessible(true);
                model.setAttached((net.fabricmc.fabric.api.attachment.v1.AttachmentType<Boolean>)field.get(null),true);
            }catch(ReflectiveOperationException ex){throw new IllegalStateException(ex);}
            if(!rider.startRiding(model,true))throw new IllegalStateException("Assento indisponível");
            g.fill(0,0,width,height,0xffd6e4de);g.draw();
            model.setYaw(180);model.prevYaw=model.headYaw=model.prevHeadYaw=model.bodyYaw=model.prevBodyYaw=180;
            rider.setYaw(180);rider.prevYaw=rider.headYaw=rider.prevHeadYaw=rider.bodyYaw=rider.prevBodyYaw=180;
            g.getMatrices().push();g.getMatrices().translate(0,0,365);
            var tilt=new org.joml.Quaternionf().rotateX(-.06f);
            var angle=new org.joml.Quaternionf().rotateZ((float)Math.PI).mul(tilt);
            float size=zoom*(snow?1.56f:1.82f);
            InventoryScreen.drawEntity(g,320,440,size,new org.joml.Vector3f(),angle,tilt,model);
            var pos=model.getPassengerRidingPos(rider).subtract(model.getPos()).subtract(rider.getVehicleAttachmentPos(model));
            System.out.println("WBSEAT "+pos+" offset "+rider.getVehicleAttachmentPos(model));
            var seat=new org.joml.Vector3f((float)-pos.x,(float)pos.y,(float)-pos.z);
            g.getMatrices().translate(0,0,100);
            InventoryScreen.drawEntity(g,320+size*seat.x,440-size*(seat.y+.06f*seat.z),size,new org.joml.Vector3f(),angle,tilt,rider);
            g.getMatrices().pop();g.draw();
            try(var image=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
                image.writeTo(folder.resolve(snow?"nevastro-topo.png":"morte-palma.png"));
            }catch(IOException ex){throw new UncheckedIOException(ex);}
            rider.stopRiding();
            if(snow)snowSeat=true;else mountedPreview=true;
            model=null;
            return;
        }
        if(index>=2*all.size()){
            if(Boolean.getBoolean("wb.stills")&&id.equals("vigilia")&&!cub&&!horseSeat){
                var rider=new net.minecraft.client.network.OtherClientPlayerEntity(client.world,
                    new com.mojang.authlib.GameProfile(new UUID(120,1),"WB"));
                if(!rider.startRiding(model,true))throw new IllegalStateException("Dorso indisponível");
                model.setYaw(90);model.prevYaw=model.headYaw=model.prevHeadYaw=model.bodyYaw=model.prevBodyYaw=90;
                rider.setYaw(90);rider.prevYaw=rider.headYaw=rider.prevHeadYaw=rider.bodyYaw=rider.prevBodyYaw=90;
                g.getMatrices().push();g.getMatrices().translate(0,0,365);
                var tilt=new org.joml.Quaternionf();
                var angle=new org.joml.Quaternionf().rotateZ((float)Math.PI);
                float size=zoom*1.68f;
                InventoryScreen.drawEntity(g,294,424,size,new org.joml.Vector3f(),angle,tilt,model);
                var pos=model.getPassengerRidingPos(rider).subtract(model.getPos()).subtract(rider.getVehicleAttachmentPos(model));
                System.out.println("WBHORSE "+pos+" offset "+rider.getVehicleAttachmentPos(model)+" scale "+model.getScale()+" zoom "+size);
                g.getMatrices().translate(0,0,100);
                InventoryScreen.drawEntity(g,294-size*(float)pos.x,424-size*(float)pos.y,size,new org.joml.Vector3f(),angle,tilt,rider);
                g.getMatrices().pop();g.draw();
                try(var image=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
                    image.writeTo(folder.resolve("vigilia-dorso.png"));
                }catch(IOException ex){throw new UncheckedIOException(ex);}
                rider.stopRiding();
                horseSeat=true;model=null;
                return;
            }
            if(Boolean.getBoolean("wb.stills")){
                boolean reaper=id.equals("morte")&&!cub&&tick>=6;
                boolean puff=id.equals("nevastro") && !cub && tick>=6;
                float yaw=reaper?180+39*(float)Math.sin((tick-6)*Math.PI/48):puff ? 163-25*(float)Math.sin((tick-6)*Math.PI/48) : id.equals("vigilia") ? new float[]{180,133,90,238,26,144}[tick] : new float[]{180,148,113,224,26,163}[tick];
                model.setYaw(yaw);model.prevYaw=model.headYaw=model.prevHeadYaw=model.bodyYaw=model.prevBodyYaw=yaw;
                model.age=reaper?tick+110:puff?110+tick-6:id.equals("nevastro") && tick==5?133:116;
                g.getMatrices().push();g.getMatrices().translate(0,0,365);
                var tilt=new org.joml.Quaternionf().rotateX(tick==4?-.28f:-.085f);
                var angle=new org.joml.Quaternionf().rotateZ((float)Math.PI).mul(tilt);
                float close=puff?net.minecraft.util.math.MathHelper.clamp((tick-37)/30f,0,1):0;
                close=close*close*(3-2*close);
                float size=puff?2.03f+1.6f*close:tick==5?2.75f:1.88f;
                InventoryScreen.drawEntity(g,320+((id.equals("morte") && tick==4 ? 39f : id.equals("vigilia") ? (tick==5 ? -41f : tick==2 ? -16f : 0f) : 0f)+dx[0])*size,240+dy[0]*size*(tick==5?1.42f:1+.49f*close),
                    zoom*size,new org.joml.Vector3f(),angle,tilt,model);
                g.getMatrices().pop();g.draw();
                try(var photo=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
                    photo.writeTo(folder.resolve(id+(cub?"-baby":"")+"-pose"+tick+".png"));
                }catch(IOException ex){throw new UncheckedIOException(ex);}
                if(++tick==((id.equals("nevastro")||id.equals("morte"))&&!cub?102:6)){model=null;finished=++index==4*all.size();}
                return;
            }
            model.age=100+tick;
            float yaw=166-56*(float)Math.sin(tick*.0305f);
            model.setYaw(yaw);model.prevYaw=model.bodyYaw=model.prevBodyYaw=yaw;
            model.headYaw=model.prevHeadYaw=yaw+(float)(14*Math.sin(model.age*.108));
            model.limbAnimator.updateLimbs(tick<12||tick>74?0:tick<46?.48f:.86f,.38f);
            if(!cub&&tick>=78&&tick<92){
                try{
                    var field=Powers.class.getDeclaredField("END");
                    field.setAccessible(true);
                    model.setAttached((net.fabricmc.fabric.api.attachment.v1.AttachmentType<Long>)field.get(null),client.world.getTime()+92L-tick);
                }catch(ReflectiveOperationException ex){throw new IllegalStateException(ex);}
            }
            g.getMatrices().push();g.getMatrices().translate(0,0,365);
            var tilt=new org.joml.Quaternionf().rotateX(-.105f);
            var angle=new org.joml.Quaternionf().rotateZ((float)Math.PI).mul(tilt);
            InventoryScreen.drawEntity(g,320+dx[0]*1.71f,240+dy[0]*1.71f,zoom*1.71f,new org.joml.Vector3f(),angle,tilt,model);
            g.getMatrices().pop();g.draw();
            try(var image=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
                image.writeTo(folder.resolve(id+(cub?"-baby":"")+"-"+tick+".png"));
            }catch(IOException ex){throw new UncheckedIOException(ex);}
            if(++tick==100){model=null;finished=++index==4*all.size();}
            return;
        }
        for(int i=0;i<4;i++){
            float yaw=new float[]{180,129,90,-47}[i];
            model.setYaw(yaw);model.headYaw=model.prevHeadYaw=model.bodyYaw=model.prevBodyYaw=yaw;
            int x=i%2*320,y=i/2*240;
            g.enableScissor(x,y,x+320,y+240);
            g.getMatrices().push();g.getMatrices().translate(0,0,365);
            var tilt=new org.joml.Quaternionf().rotateX(i==3?-.41f:-.08f);
            var angle=new org.joml.Quaternionf().rotateZ((float)Math.PI).mul(tilt);
            InventoryScreen.drawEntity(g,x+160+dx[i],y+120+dy[i],zoom,new org.joml.Vector3f(),angle,tilt,model);
            g.getMatrices().pop();g.draw();g.disableScissor();
        }
        try(var image=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
            int bg=image.getColor(0,0);
            float factor=5;
            boolean clipped=false;
            float[] cx=new float[4],cy=new float[4];
            for(int i=0;i<4;i++){
                int x=i%2*320,y=i/2*240,l=320,r=-1,t=240,b=-1;
                for(int v=0;v<240;v++)for(int u=0;u<320;u++){
                    if(image.getColor(x+u,y+v)==bg)continue;
                    l=Math.min(l,u);r=Math.max(r,u);t=Math.min(t,v);b=Math.max(b,v);
                }
                if(r<0||l<=2||r>=317||t<=2||b>=237)clipped=true;
                factor=Math.min(factor,Math.min(286f/(r-l+1),206f/(b-t+1)));
                cx[i]=(l+r+1)*.5f-160;cy[i]=(t+b+1)*.5f-120;
            }
            if(++tick<9&&(clipped||factor>1.09f||factor<.92f||tick==1)){
                if(clipped)factor=.56f;
                for(int i=0;i<4;i++){
                    dx[i]=(dx[i]-cx[i])*factor;dy[i]=(dy[i]-cy[i])*factor;
                }
                zoom*=factor;
                return;
            }
            if(clipped)System.out.println("WBEDGE "+id+" "+cub);
            image.writeTo(folder.resolve(id+(cub?"-baby":"")+".png"));
        }catch(IOException ex){throw new UncheckedIOException(ex);}
        model=null;
        if(Boolean.getBoolean("wb.relics")){
            sizes[index]=zoom;ox[index]=dx[0];oy[index]=dy[0];
        }
        finished=++index==all.size()*2&&!Boolean.getBoolean("wb.relics");
        if(finished)VerifyMesh.run();
    }
    private final MotionScan scan=new MotionScan();
    private final String[] reel={"cacador","latido","abelhara","aralazao","abismo","borealia","mosassauro","novelo","catnip","ariete","aracnogolem","brotinho"};
    private static final String[] modes={"walk","run","fly","swim"};
    private int clip;
    private void motion(DrawContext g) throws Exception{
        boolean movie=index>=all.size()*2;
        boolean cub=(index&1)!=0;
        int seq=index/2-all.size();
        String id=movie?reel[seq]:all.get(index/2);
        if(model==null){
            var n=new NbtCompound();
            String key=id;
            for(var variant:Lineages.VARIANTS)if(variant.natural().equals(id)){
                n.putBoolean("natural",true);key=variant.epic();
            }
            model=Objects.requireNonNull(Atlas.portrait(client.world,key,n,cub,new UUID(91,id.hashCode())));
            model.setPosition(client.player.getX(),client.player.getY(),client.player.getZ());
            if(model instanceof net.minecraft.entity.passive.BatEntity bat)bat.setRoosting(false);
            var group=GroupStyle.of(id);
            boolean wet=group==GroupStyle.DOLPHIN||MarineEpic.byId(key)!=null;
            boolean air=BeeFlight.matches(id)||BatFlight.matches(id)||ParrotFlight.matches(id)||ChickenMotion.matches(id);
            if(movie)clip=wet?3:air?2:seq>=7?0:1;
            else if(clip==0&&wet)clip=3;
            span=wet?3:air?2:group==GroupStyle.TURTLE?3:1;
            model.age=130;
            MotionScan.water(model,clip==3);
            model.setOnGround(clip<2);
            tick=0;
            scan.begin();
            for(int i=0;i<18;i++)advance(116);
        }
        if(!movie){
            for(int j=0;j<24;j++){
                advance(116);
                var s=new net.minecraft.client.util.math.MatrixStack();
                s.translate(0,0,-4);
                scan.frame();
                client.getEntityRenderDispatcher().getRenderer(model).render(model,116,1,s,layer->scan,15728880);
                scan.end();
            }
            scan.report(id,cub,modes[clip]);
            if(clip<span){clip=span==3&&clip==1?3:clip+1;model=null;return;}
            clip=0;
        }else{
            float yaw=(float)(115+27*Math.sin(tick*.078));
            advance(yaw);
            g.fill(0,0,width,height,0xffd6e4de);g.draw();
            g.getMatrices().push();g.getMatrices().translate(0,0,365);
            var tilt=new org.joml.Quaternionf().rotateX(-.15f);
            var angle=new org.joml.Quaternionf().rotateZ((float)Math.PI).mul(tilt);
            InventoryScreen.drawEntity(g,320,clip>=2?290:348,(seq==6?22:cub?162:108),new org.joml.Vector3f(),angle,tilt,model);
            g.getMatrices().pop();g.draw();
            try(var image=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
                image.writeTo(folder.resolve(id+(cub?"-baby":"")+"-"+tick+".png"));
            }
            if(++tick<48)return;
        }
        model=null;
        finished=++index==(all.size()+(Boolean.getBoolean("wb.auditOnly")?0:reel.length))*2;
        if(finished)VerifyMesh.run();
    }
    private void advance(float yaw) throws Exception{
        model.age++;
        double speed=clip==0?.094:clip==1?.274:.215,vy=clip>=2?.07*Math.sin(.19*model.age):0;
        double x=-Math.sin(Math.toRadians(yaw))*speed,z=Math.cos(Math.toRadians(yaw))*speed;
        model.setVelocity(x,vy,z);
        model.prevX=model.getX()-x;model.prevY=model.getY()-vy;model.prevZ=model.getZ()-z;
        model.setYaw(yaw);model.prevYaw=model.bodyYaw=model.prevBodyYaw=yaw;
        model.headYaw=model.prevHeadYaw=yaw+(float)(18*Math.sin(model.age*.25));
        model.limbAnimator.updateLimbs((float)Math.min(1,speed*4),.5f);
        var f=CompanionMotion.read(model,1);
        if(f==null||f.family==null)throw new IllegalStateException("No motion "+index);
        MotionScan.drive(model,f);
    }
    private void eyes(DrawContext g){
        String id=looks[index/2];
        boolean cub=(index&1)==1;
        var line=Lineages.byId(id);
        var model=Atlas.portrait(client.world,id,new NbtCompound(),cub,new UUID(91,17));
        model.setPosition(client.player.getX(),client.player.getY(),client.player.getZ());
        if(model instanceof net.minecraft.entity.passive.BatEntity bat)bat.setRoosting(false);
        model.setOnGround(!line.wet());
        // Semente 2 normalmente cai no meio da primeira piscada.
        var preview=Atlas.portrait(client.world,id,new NbtCompound(),cub,new UUID(0,2));
        if(Gaze.read(preview,0,null,cub).closed()!=0)throw new AssertionError("Retrato fechado "+id);
        preview.age=1;
        if(Gaze.read(preview,0,null,cub).closed()<.5f)throw new AssertionError("Piscada interrompida "+id);
        model.age=55;
        model.prevX=model.getX();model.prevY=model.getY();model.prevZ=model.getZ();
        g.fill(0,0,width,height,0xffd6e4de);g.draw();
        float scale=cub?210:line.wet()?138:model instanceof net.minecraft.entity.passive.AbstractHorseEntity?90:105;
        for(int i=0;i<4;i++){
            float yaw=new float[]{180,131,90,-104}[i];
            model.setYaw(yaw);model.headYaw=model.prevHeadYaw=model.bodyYaw=model.prevBodyYaw=yaw;
            int x=i%2*320,y=i/2*240;
            g.enableScissor(x,y,x+320,y+240);
            g.getMatrices().push();g.getMatrices().translate(0,0,330);
            var tilt=new org.joml.Quaternionf().rotateX(-.07f);
            var angle=new org.joml.Quaternionf().rotateZ((float)Math.PI).mul(tilt);
            InventoryScreen.drawEntity(g,x+160-(i==0?0:i==3?-69:69),y+(cub?186:line.wet()?165:205),scale,new org.joml.Vector3f(),angle,tilt,model);
            g.getMatrices().pop();g.draw();g.disableScissor();
        }
        try(var image=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
            image.writeTo(folder.resolve(id+(cub?"-baby":"")+".png"));
        }catch(IOException ex){throw new UncheckedIOException(ex);}
        finished=++index==2*looks.length;
        if(finished)VerifyMesh.run();
    }
    @Override public void render(DrawContext g,int x,int y,float delta){
        if(finished||client.getOverlay()!=null||width<200)return;
        if(Boolean.getBoolean("wb.motion")){
            try{motion(g);}catch(Exception ex){throw new RuntimeException(ex);}
            return;
        }
        if(Boolean.getBoolean("wb.catalog")){catalog(g);return;}
        if(Boolean.getBoolean("wb.eyes")){eyes(g);return;}
        boolean check=index<all.size()*2;
        int n=Math.max(0,index-all.size()*2);
        int group=n,category=4;
        boolean young=check&&(index&1)!=0;
        String id=check?all.get(index/2):representatives[group];
        int slot=check?31:category*10+(group*3+category)%10;
        if(model==null){
            System.out.println("WB-GROUP "+index+" "+id);
            String key=id;
            var data=new NbtCompound();
            for(var variant:Lineages.VARIANTS)if(variant.natural().equals(id)){
                data.putBoolean("natural",true);
                key=variant.epic();
            }
            model=Objects.requireNonNull(Atlas.portrait(client.world,key,data,young,new UUID(91,id.hashCode())));
            model.setPosition(client.player.getX(),client.player.getY(),client.player.getZ());
            model.age=150;model.bodyYaw=model.prevBodyYaw=142;
            model.setYaw(142);model.headYaw=model.prevHeadYaw=142;
            model.setOnGround(true);
        }
        if(!check)model.bodyYaw=model.prevBodyYaw=model.headYaw=model.prevHeadYaw=110+tick*5;
        model.age++;model.prevX=model.getX();model.prevY=model.getY();model.prevZ=model.getZ();
        var f=CompanionMotion.read(model,1);
        if(f==null||f.family==null)throw new IllegalStateException("sem grupo "+id);
        var clips=f.family.clips;
        if(tick==0){
            clips.play(slot,1);
            elapsed=0;
            while(!clips.done()&&elapsed<160){clips.tick();elapsed++;}
            span=elapsed;
            clips.play(slot,1);elapsed=0;
        }
        int target=check?span/2:Math.round(tick*span/23f);
        while(elapsed<target){clips.tick();elapsed++;}
        if(f.gait!=null)f.gait.terrain(model);
        g.fill(0,0,width,height,0xffe0e5d6);
        g.fill(0,(int)(height*.79),width,height,0xffc2cdb9);
        g.draw();
        g.getMatrices().push();g.getMatrices().translate(0,0,350);
        var tilt=new org.joml.Quaternionf().rotateX(-.16f);
        var angle=new org.joml.Quaternionf().rotateZ((float)Math.PI).mul(tilt);
        float scale=check?Math.clamp((young?83f:55f)/model.getType().getHeight(),17,78):Math.clamp(64f/model.getType().getHeight(),19,72);
        boolean swim=model instanceof net.minecraft.entity.passive.DolphinEntity;
        InventoryScreen.drawEntity(g,width/2,(int)(height*(swim?.58:.79)),scale,new org.joml.Vector3f(),angle,tilt,model);
        g.getMatrices().pop();g.draw();
        if(check||tick%6==3)try(var image=ScreenshotRecorder.takeScreenshot(client.getFramebuffer())){
            image.writeTo(folder.resolve(id+(check?(young?"-baby":""):"-turn"+tick)+".png"));
        }catch(IOException ex){throw new UncheckedIOException(ex);}
        if(++tick>=(check?1:24)){
            index++;model=null;tick=0;finished=index==all.size()*2+representatives.length;
        }
    }
}
