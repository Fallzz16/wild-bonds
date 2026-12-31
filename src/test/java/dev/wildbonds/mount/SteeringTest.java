package dev.wildbonds.mount;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class SteeringTest {
    @Test void badInputAndSilence() {
        Steering s=new Steering();
        s.sample(1,Float.NaN,1,true);
        s.sample(2,0,Float.POSITIVE_INFINITY,true);
        s.sample(3,0,1.1f,true);
        s.advance(3);
        assertEquals(0,s.forward());
        assertFalse(s.takeJump(3,true));
        s.sample(4,1,1,true);
        s.sample(4,-1,-1,false);
        s.advance(4);
        assertTrue(s.forward()>0 && s.side()>0 && Math.hypot(s.forward(),s.side())<=.201);
        assertTrue(s.takeJump(4,true));
        s.sample(5,1,1,true);
        s.advance(5);
        assertFalse(s.takeJump(5,true));
        s.advance(15);
        assertEquals(0,s.forward());
        assertEquals(0,s.side());
        s.sample(16,0,1,true);
        s.advance(16);
        assertFalse(s.takeJump(16,false));
        assertFalse(s.takeJump(17,true));
    }
}
