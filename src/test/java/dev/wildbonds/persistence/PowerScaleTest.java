package dev.wildbonds.persistence;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PowerScaleTest {
    @Test void affinity() {
        int[] seconds={60,50,40,36,30}, strength={50,65,80,85,95};
        for (int i=1;i<=5;i++) {
            var s=PowerScale.at(i);
            assertEquals(seconds[i-1]*20,s.cooldown());
            assertEquals(strength[i-1],Math.round(s.strength()*100));
            assertEquals(3+i,s.radius());
        }
        assertThrows(IllegalArgumentException.class,()->PowerScale.at(0));
        assertThrows(IllegalArgumentException.class,()->PowerScale.at(6));
    }
    @Test void releaseAndCap() {
        for(int i=1;i<=5;i++) {
            var s=PowerScale.at(i);
            assertTrue(s.charge(0)>0 && s.charge(12)>s.charge(0));
            assertEquals(s.strength(),s.charge(24),.0001);
            assertEquals(s.charge(24),s.charge(250));
        }
    }
    @Test void leapReleaseBetweenTicks() {
        assertEquals(108,PowerScale.firstTick(100,100,false));
        assertEquals(108,PowerScale.firstTick(100,103,true));
        assertEquals(109,PowerScale.firstTick(100,108,true));
        assertEquals(119,PowerScale.firstTick(100,118,true));
        assertEquals(124,PowerScale.firstTick(100,124,false));
    }
    @Test void marineActions() {
        for (int level=1;level<=5;level++) {
            var scale=PowerScale.at(level);
            assertEquals(300,scale.duration("rasgamar",false));
            assertTrue(scale.duration("aracnolula",true)>=SeaHunt.THROW+SeaHunt.WAVE);
        }
    }
    @Test void windows() {
        var s=PowerScale.at(5);
        assertEquals(228,s.duration("ferrabras",false));
        assertEquals(152,s.duration("altaneiro",false));
        assertEquals(228,s.duration("altaneiro",true));
        assertEquals(114,s.duration("bastiao",false));
        assertEquals(26,s.duration("cabranha",false));
        assertEquals(120,PowerScale.at(1).duration("ferrabras",false));
    }
}
