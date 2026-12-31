package dev.wildbonds.client;

import org.junit.jupiter.api.Test;
import java.util.*;
import java.nio.file.*;
import static org.junit.jupiter.api.Assertions.*;

class BatMotionTest {
    @Test void forms()throws Exception{
        var line=Files.readAllLines(Path.of("scripts/familyaudit/grupos.txt")).stream()
            .filter(s->s.startsWith("bat ")).findFirst().orElseThrow();
        assertEquals(Set.of(line.substring(4).split(" ")),BatFlight.FORMS);
        assertEquals(52,BatFlight.FORMS.size());
        assertTrue(BatFlight.matches("noturno"));
        assertFalse(BatFlight.matches("nevoa"));
    }
    static List<Float> pose(FrogClips.Pose p){
        return List.of(p.lower,p.advance,p.lean,p.twist,p.nod,p.look,p.cant,p.open,p.puff,p.blink,p.paw,p.spread,p.squeeze,p.trail);
    }
    @Test void gestures(){
        var clips=new FrogClips(90,false,true);
        Set<List<Float>> unique=new HashSet<>();
        for(int group=0;group<5;group++){
            Set<Integer> seen=new HashSet<>();
            for(int j=0;j<10;j++){
                int id=clips.next(group);
                assertTrue(seen.add(id));assertEquals(group,id/10);
                clips.play(id,-1);
                var trace=new ArrayList<Float>();
                for(int k=0;k<115;k++){
                    clips.sample(.6f);trace.addAll(pose(clips.pose));clips.tick();
                }
                assertTrue(trace.stream().allMatch(Float::isFinite));
                assertTrue(unique.add(trace));
                assertTrue(pose(clips.pose).stream().allMatch(x->x==0));
            }
        }
        assertEquals(50,unique.size());
    }
    @Test void launchTurnGlideAndLand(){
        for(String id:BatFlight.FORMS)for(boolean baby:new boolean[]{true,false}){
            var f=new BatFlight(id,baby,23,false,false);
            float peak=0,glide=0,prev=0;
            for(int i=0;i<150;i++){
                f.tick(.32f,i<15?.16f:0,i<23?15:0,true,false,false);
                f.sample(.4f);float w=f.wrist;
                f.sample(.4f);assertEquals(w,f.wrist);
                assertTrue(Math.abs(f.flight-prev)<.53f);
                prev=f.flight;peak=Math.max(peak,Math.abs(f.beat));
                glide=Math.max(glide,f.glide.value);
                if(i==20)assertTrue(f.bank>.4f);
            }
            assertTrue(glide>.93f&&peak>.64f);
            for(int i=0;i<21;i++)f.tick(0,0,0,false,false,false);
            f.sample(1);assertEquals(0,f.flight,.001f);
            for(int i=0;i<28;i++)f.tick(0,0,0,false,true,false);
            f.sample(1);assertEquals(1,f.hang,.001f);
        }
    }
}
