package dev.wildbonds.persistence;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GrowthCurveTest {
    @Test void normalGrowthUsesFiveDistinctStages() {
        float[] expected={1,1.1f,1.2f,1.35f,1.5f};
        for (int i=0;i<expected.length;i++) {
            float value=GrowthCurve.NORMAL.size(i+1);
            assertEquals(expected[i],value);
            assertEquals(i+1,GrowthCurve.NORMAL.stage(1+(value-1)));
        }
        assertEquals(1.5f,GrowthCurve.NORMAL.size(20));
        assertEquals("1,35×",GrowthCurve.NORMAL.label(4));
        assertEquals("1,5×",GrowthCurve.NORMAL.label(5));
    }

    @Test void mutantsKeepTheirOwnStages() {
        float[] expected={1,1.25f,1.5f,2,2.5f};
        for (int i=0;i<expected.length;i++) {
            assertEquals(expected[i],GrowthCurve.MUTANT.size(i+1));
            assertEquals(i+1,GrowthCurve.MUTANT.stage(expected[i]));
        }
        assertEquals(3,GrowthCurve.MUTANT.stage(1.5f));
        assertEquals(5,GrowthCurve.NORMAL.stage(1.5f));
    }

    @Test void sizeDoesNotReduceTunnelDepth() {
        var max=new HarvestPlan.Cut(4,4,6);
        assertEquals(new HarvestPlan.Cut(4,5,6),HarvestPlan.passage(max,2.52,4.05));
    }
}
