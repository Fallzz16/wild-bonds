package dev.wildbonds.client;

import java.nio.file.*;
import java.util.HashSet;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HeritageShapeTest {
    @Test void allSurfacesFitThePaintedAtlas() throws Exception {
        var source=Files.readString(Path.of("src/main/java/dev/wildbonds/persistence/Lineages.java"));
        var lines=source.substring(source.indexOf("// <linhagens74>"),source.indexOf("// WB113 end"));
        var rows=Pattern.compile("new Cross\\(\"(\\w+)\",\"(\\w+)\",\"(\\w+)\"").matcher(lines);
        int count=0;
        while(rows.find()){
            String id=rows.group(1),a=rows.group(2),b=rows.group(3);
            var atlas=new HeritageShape.Atlas();
            var adult=new HeritageShape(a,b,false,atlas);
            var baby=new HeritageShape(a,b,true,atlas);
            var texture=ImageIO.read(Path.of("src/main/resources/assets/wildbonds/textures/entity/mutations",id+".png").toFile());
            assertEquals(512,texture.getWidth(),id);
            assertEquals(512,texture.getHeight(),id);
            assertTrue(baby.skull/(double)baby.depth > adult.skull/(double)adult.depth,id);
            for(var entry:atlas.slots.entrySet()){
                var r=entry.getKey();
                var uv=entry.getValue();
                assertTrue(uv.u()+2*(r.w()+r.d())<=512 && uv.v()+r.h()+r.d()<=512,id);
                if(r.color()==27||r.color()==28){
                    int pixels=0;
                    for(int y=0;y<r.d();y++)for(int x=0;x<r.w();x++)
                        if(texture.getRGB(uv.u()+r.d()+x,uv.v()+y)>>>24==255)pixels++;
                    assertTrue(pixels>r.d()*r.w()/3 && pixels<r.d()*r.w()*.9,id);
                    continue;
                }
                for(int y=0;y<r.d()+r.h();y++){
                    int from=y<r.d()?r.d():0;
                    int to=y<r.d()?r.d()+2*r.w():2*(r.w()+r.d());
                    for(int x=from;x<to;x++)if(texture.getRGB(uv.u()+x,uv.v()+y)>>>24!=255)
                        fail("UV transparente "+id+" "+r+" "+x+","+y);
                }
            }
            for(var shape:new HeritageShape[]{adult,baby}){
                var joints=new HashSet<String>();
                for(var piece:shape.pieces)joints.add(piece.part());
                assertTrue(joints.contains("eyes")&&joints.contains("iris"),id);
                if(shape.web)assertTrue(joints.containsAll(java.util.List.of("upper","shin","toe","knee")),id);
                if(shape.has("bee"))assertTrue(joints.containsAll(java.util.List.of("wing","rearWing","sensor","hinge")),id);
                else if(shape.air)assertTrue(joints.containsAll(java.util.List.of("wing","quills")),id);
                if(shape.ceph)assertTrue(joints.containsAll(java.util.List.of("armRoot","armBend","armEnd")),id);
                if(shape.has("axolotl"))assertTrue(joints.contains("gill"),id);
                if(shape.has("donkey"))assertTrue(joints.contains("ear"),id);
                if(shape.water)assertTrue(joints.containsAll(java.util.List.of("fin","tail","tip")),id);
            }
            count++;
        }
        assertEquals(460,count);
    }
}
