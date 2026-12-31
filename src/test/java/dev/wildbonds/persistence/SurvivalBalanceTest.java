package dev.wildbonds.persistence;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SurvivalBalanceTest {
    @Test void sessions() {
        for(String id:new String[]{"cow","ghast"}) {
            int cost=0,wait=0;
            for(int lv=1;lv<5;lv++) {
                cost+=Training.portions(id,lv);
                wait+=Training.waitAfter(lv+1,false);
            }
            assertEquals(id.equals("cow")?10:6,cost);
            assertEquals(480*20,wait);
            assertEquals(0,Training.portions(id,5));
        }
        assertEquals(405*20,Training.waitAfter(4,true));
    }
    @Test void workRewards() {
        for(double limit:new double[]{1.25,1.5,2,2.5,3}) {
            assertEquals(40,MountBenefits.units(1,limit));
            for(int lv=2;lv<=5;lv++) {
                int reward=MountBenefits.units(lv,limit);
                assertTrue(reward>MountBenefits.units(lv-1,limit));
                assertTrue(reward<limit*40);
            }
        }
    }
    @Test void controlHasDowntime() {
        for(int lv=1;lv<=5;lv++) {
            assertTrue(MountBenefits.webDelay(lv)>=2*MountBenefits.webTicks(lv));
            var profile=PowerScale.at(lv);
            assertTrue(profile.cooldown("rasgamar")>=4*SeaHunt.BOOST);
            assertTrue(profile.cooldown("aracnolula")>profile.cooldown("mosassauro"));
            assertTrue(profile.cooldown("cacharonte")>0);
        }
    }
    @Test void noInfiniteHealing() {
        for(int lv=1;lv<=5;lv++) {
            var hunt=new SeaHunt();
            int sum=0;
            for(int i=0;i<100;i++) sum+=hunt.consume(lv);
            assertEquals(6+3*lv,sum);
            assertEquals(0,hunt.consume(lv));
            assertEquals(1+lv,new SeaHunt().consume(lv));
        }
    }
}
