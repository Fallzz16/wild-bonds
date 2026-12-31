package dev.wildbonds.client;

import org.junit.jupiter.api.Test;
import java.util.*;
import java.nio.file.*;
import static org.junit.jupiter.api.Assertions.*;

class ChickenMotionTest {
    @Test void forms()throws Exception{
        var line=Files.readAllLines(Path.of("scripts/familyaudit/grupos.txt")).stream()
            .filter(s->s.startsWith("chicken ")).findFirst().orElseThrow();
        assertEquals(Set.of(line.substring(8).split(" ")),ChickenMotion.FORMS);
        assertEquals(8,ChickenMotion.FORMS.size());
        assertFalse(ChickenMotion.matches("cacatua"));
        assertFalse(ChickenMotion.matches("apiario"));
        assertTrue(ChickenMotion.matches("girassol"));
    }
    static List<Float> pose(FrogClips.Pose p){
        return List.of(p.lower,p.advance,p.lean,p.twist,p.nod,p.look,p.cant,p.open,p.puff,p.blink,p.paw,p.spread,p.squeeze,p.trail);
    }
    @Test void gestures(){
        var clips=new FrogClips(90,false,FrogClips.Kind.CHICKEN);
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
    @Test void walkingAndTouchdown(){
        for(String id:ChickenMotion.FORMS)for(boolean young:new boolean[]{true,false}){
            var f=new ChickenMotion(id,young,19,false);
            assertEquals(id.equals("vulcao"),f.four);
            float min=0,max=0,neck=0;
            for(int i=0;i<40;i++){
                f.tick(.12f,0,0,false,false,(i%10)/10f,1,.2f);
                f.sample(.4f);
                min=Math.min(min,f.stride);max=Math.max(max,f.stride);
                neck=Math.max(neck,Math.abs(f.neck));
                assertEquals(0,f.flight);
                assertEquals(0,f.beat,1e-6f);
            }
            assertTrue(min<-.9f&&max>.9f&&neck>.37f);
            float peak=0;
            for(int i=0;i<30;i++){
                f.tick(.22f,i<12?.21f:-.24f,10,true,false,.9f,0,0);
                f.sample(.5f);
                float w=f.wrist;
                f.sample(.5f);
                assertEquals(w,f.wrist);
                peak=Math.max(peak,Math.abs(w-f.beat));
            }
            assertTrue(f.flight>.99f&&f.brake>.62f&&peak>.4f&&f.walk<.01f);
            f.tick(.08f,0,0,false,false,0,1,.2f);
            f.sample(1);assertTrue(f.landing>.5f);
            for(int i=0;i<36;i++)f.tick(0,0,0,false,false,0,0,0);
            f.sample(1);
            assertEquals(0,f.flight,.001f);
            assertEquals(0,f.landing,.001f);
            assertEquals(0,f.neck,.001f);
        }
    }
    @Test void wrapStepPhase(){
        var f=new ChickenMotion("casca",false,0,false);
        for(int i=0;i<20;i++)f.tick(.1f,0,0,false,false,.95f,1,0);
        f.tick(.1f,0,0,false,false,.05f,1,0);
        f.sample(.5f);
        assertEquals(0,f.stride,.001f);
        f.sample(.75f);assertTrue(f.stride>0);
    }
    @Test void interruption(){
        var track=new FrogClips(42,false,FrogClips.Kind.CHICKEN);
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
