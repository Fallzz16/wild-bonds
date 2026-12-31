package dev.wildbonds.client;

import org.junit.jupiter.api.Test;
import java.util.*;
import java.nio.file.*;
import static org.junit.jupiter.api.Assertions.*;

class GroupStyleTest {
    @Test void catalog() throws Exception {
        var ids=new HashSet<String>();
        for(String line:Files.readAllLines(Path.of("scripts/familyaudit/grupos.txt"))){
            String[] row=line.split(" ");
            Set<String> expected=Set.of(Arrays.copyOfRange(row,1,row.length));
            for(String id:expected)assertTrue(ids.add(id));
            var forms=switch(row[0]){
                case "frog" -> FrogLeap.FORMS;
                case "chicken" -> ChickenMotion.FORMS;
                case "bee" -> BeeFlight.FORMS;
                case "bat" -> BatFlight.FORMS;
                case "parrot" -> ParrotFlight.FORMS;
                default -> Set.of(GroupStyle.valueOf(row[0].toUpperCase(Locale.ROOT)).forms.split(" "));
            };
            assertEquals(expected,forms);
        }
        assertEquals(603,ids.size());
        assertEquals(25,GroupStyle.values().length);
        assertNull(GroupStyle.of(null));assertNull(GroupStyle.of("horse"));
    }
    @Test void curves(){
        for(boolean young:new boolean[]{false,true}){
            var traces=new HashSet<List<Float>>();
            for(GroupStyle style:GroupStyle.values()){
                var track=new FrogClips(13,young,FrogClips.Kind.GROUP,style);
                for(int k=0;k<5;k++){
                    var seen=new HashSet<Integer>();
                    for(int i=0;i<10;i++){
                        int id=track.next(k);
                        assertEquals(k,id/10);assertTrue(seen.add(id));
                        var trace=new ArrayList<Float>();
                        track.play(id,1);
                        for(int j=0;j<148;j++){
                            track.sample(.5f);
                            if(j%3==0)trace.addAll(BatMotionTest.pose(track.pose));
                            track.tick();
                        }
                        assertTrue(trace.stream().allMatch(Float::isFinite));
                        assertTrue(traces.add(trace),style+" "+id);
                        assertTrue(BatMotionTest.pose(track.pose).stream().allMatch(v->v==0));
                    }
                }
            }
            assertEquals(1250,traces.size());
        }
    }
    @Test void interruptions(){
        for(GroupStyle style:GroupStyle.values()){
            var track=new FrogClips(43,false,FrogClips.Kind.GROUP,style);
            for(int i=0;i<50;i++){
                track.play(i,-1);
                for(int j=0;j<9;j++)track.tick();
                track.sample(0);var before=BatMotionTest.pose(track.pose);
                track.play((i+33)%50,1);
                track.sample(0);var after=BatMotionTest.pose(track.pose);
                for(int j=0;j<before.size();j++)assertEquals(before.get(j),after.get(j),1e-6f);
            }
        }
    }
}
