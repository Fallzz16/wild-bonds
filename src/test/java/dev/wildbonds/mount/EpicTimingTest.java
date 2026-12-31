package dev.wildbonds.mount;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

final class EpicTimingTest {
    @Test void rollFinishesUpright(){
        float last=0;
        for(int i=-100;i<3000;i++){
            float n=EpicTiming.turns(i/8f);
            assertTrue(Float.isFinite(n)&&n>=last&&n-last<=.016f);
            last=n;
        }
        assertEquals(0f,EpicTiming.turns(0));
        assertEquals(2f,EpicTiming.turns(18));
        assertEquals(4f,EpicTiming.turns(36));
        assertEquals(4f,last);
    }
    @Test void anticipationAndRecovery(){
        for(String id:"altaneiro inferocino cabranha coralume ursabrasa bastiao micelion nevastro morte eremita glaciarca musgante abissal vigilia colosso ferrabras aracnogolem".split(" ")){
            int t=EpicTiming.impact(id);
            assertTrue(t>=8 && t<=31);
            assertEquals(0f,EpicTiming.pulse(-1,0,t,t+8));
            assertEquals(1f,EpicTiming.pulse(t,0,t,t+8));
            assertEquals(0f,EpicTiming.pulse(t+8,0,t,t+8));
            assertTrue(EpicTiming.pulse(t-.1f,0,t,t+8)>.99f);
        }
    }
}
