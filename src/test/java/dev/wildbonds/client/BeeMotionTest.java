package dev.wildbonds.client;

import org.junit.jupiter.api.Test;
import java.util.*;
import java.nio.file.*;
import static org.junit.jupiter.api.Assertions.*;

class BeeMotionTest {
    @Test void forms()throws Exception{
        var line=Files.readAllLines(Path.of("scripts/familyaudit/grupos.txt")).stream()
            .filter(s->s.startsWith("bee ")).findFirst().orElseThrow();
        assertEquals(Set.of(line.substring(4).split(" ")),BeeFlight.FORMS);
        assertEquals(28,BeeFlight.FORMS.size());
        assertFalse(BeeFlight.matches("noturno"));
        assertTrue(BeeFlight.matches("nevoa"));
    }
    static List<Float> pose(FrogClips.Pose p){
        return List.of(p.lower,p.advance,p.lean,p.twist,p.nod,p.look,p.cant,p.open,p.puff,p.blink,p.paw,p.spread,p.squeeze,p.trail);
    }
    @Test void gestures(){
        var clips=new FrogClips(90,false,false,true);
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
    @Test void hoverTurnAndTouchdown(){
        for(String id:BeeFlight.FORMS)for(boolean young:new boolean[]{true,false}){
            var f=new BeeFlight(id,young,23,false);
            float peak=0,prev=0,drift=0;
            for(int i=0;i<126;i++){
                f.tick(i<72?0:.32f,i<10?.21f:0,i<72?0:14,true,false);
                f.sample(.5f);
                assertTrue(Math.abs(f.flight-prev)<.53f);
                prev=f.flight;
                if(i>22&&i<70){
                    peak=Math.max(peak,Math.abs(f.beat-f.rear));
                    drift=Math.max(drift,Math.abs(f.drift));
                }
                float r=f.rear;
                f.sample(.5f);
                assertEquals(r,f.rear);
            }
            assertTrue(peak>.22f&&drift>.53f&&f.bank>.42f);
            f.tick(0,-.15f,0,false,false);
            f.sample(1);assertTrue(f.brake>.3f);
            for(int i=0;i<30;i++)f.tick(0,0,0,false,false);
            f.sample(1);
            assertEquals(0,f.flight,.001f);
            assertEquals(0,f.beat,.001f);
            assertEquals(0,f.drift,.001f);
        }
    }
    @Test void interruption(){
        var track=new FrogClips(42,false,false,true);
        for(int i=0;i<50;i++){
            track.play(i,1);
            for(int j=0;j<8;j++)track.tick();
            track.sample(0);var before=pose(track.pose);
            track.play((i+31)%50,-1);
            track.sample(0);var after=pose(track.pose);
            for(int j=0;j<before.size();j++)assertEquals(before.get(j),after.get(j),1e-6f);
        }
    }
}
