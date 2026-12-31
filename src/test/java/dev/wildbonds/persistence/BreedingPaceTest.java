package dev.wildbonds.persistence;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BreedingPaceTest {
    @Test void standardTimers(){
        assertEquals(24000,BreedingPace.PADRAO.lay(1));
        assertEquals("1,7",BreedingPace.days(BreedingPace.PADRAO.lay(2)));
        assertEquals("1,6",BreedingPace.days(BreedingPace.PADRAO.hatch(2)));
        assertEquals("1,5%",BreedingPace.PADRAO.rate());
    }
    @Test void sessions(){
        for(int day=1;day<=12;day++){
            assertEquals(24000*day,BreedingPace.CLASSICO.lay(day));
            assertEquals(24000*day,BreedingPace.CLASSICO.hatch(day));
            assertTrue(BreedingPace.TRANQUILO.lay(day)<BreedingPace.PADRAO.lay(day));
            assertTrue(BreedingPace.DESAFIO.hatch(day)>BreedingPace.PADRAO.hatch(day));
            for(var p:BreedingPace.values()){
                assertEquals(0,p.lay(day)%20);
                assertEquals(0,p.hatch(day)%20);
            }
        }
        assertEquals("0,7%",BreedingPace.DESAFIO.rate());
    }
}
