package dev.wildbonds.client;

import org.junit.jupiter.api.Test;
import java.util.*;
import java.nio.file.*;
import static org.junit.jupiter.api.Assertions.*;

class ParrotMotionTest {
    @Test void forms()throws Exception{
        var line=Files.readAllLines(Path.of("scripts/familyaudit/grupos.txt")).stream()
            .filter(s->s.startsWith("parrot ")).findFirst().orElseThrow();
        assertEquals(Set.of(line.substring(7).split(" ")),ParrotFlight.FORMS);
        assertEquals(26,ParrotFlight.FORMS.size());
        assertFalse(ParrotFlight.matches("noturno"));
        assertFalse(ParrotFlight.matches("aramel"));
        assertTrue(ParrotFlight.matches("arara"));
    }
    static List<Float> pose(FrogClips.Pose p){
        return List.of(p.lower,p.advance,p.lean,p.twist,p.nod,p.look,p.cant,p.open,p.puff,p.blink,p.paw,p.spread,p.squeeze,p.trail);
    }
    @Test void gestures(){
        var clips=new FrogClips(90,false,FrogClips.Kind.PARROT);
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
    @Test void climbTurnGlideAndLand(){
        for(String id:ParrotFlight.FORMS)for(boolean young:new boolean[]{true,false}){
            var f=new ParrotFlight(id,young,17,false);
            float peak=0,prev=0;
            for(int i=0;i<60;i++){
                f.tick(.3f,i<13?.19f:0,i<30?14:0,true,false);
                f.sample(.5f);
                assertTrue(Math.abs(f.flight-prev)<.55f);
                prev=f.flight;
                float w=f.wrist;
                f.sample(.5f);
                assertEquals(w,f.wrist);
                peak=Math.max(peak,Math.abs(w-f.beat));
                if(i==27)assertTrue(f.bank>.57f&&f.rudder<-.35f);
            }
            assertTrue(peak>.48f&&f.glide>.95f&&Math.abs(f.beat)<.08f);
            for(int i=0;i<12;i++)f.tick(.3f,0,0,true,true);
            f.sample(1);assertTrue(f.glide<.01f);
            f.tick(0,-.18f,0,true,false);f.sample(1);
            assertTrue(f.brake>.36f&&f.tuck<.7f&&f.fan>.5f);
            for(int i=0;i<36;i++)f.tick(0,0,0,false,false);
            f.sample(1);
            assertEquals(0,f.flight,.001f);
            assertEquals(0,f.beat,.001f);
            assertEquals(1,f.fold,.001f);
        }
    }
    @Test void interruption(){
        var track=new FrogClips(42,false,FrogClips.Kind.PARROT);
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
