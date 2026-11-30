package com.bridgelabz;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class QuantityMeasurementTest {
    @Test void equivalentWeightsCompareEqualAcrossUnits() {
        assertEquals(new QuantityWeight(1.0, WeightUnit.KILOGRAM), new QuantityWeight(1000.0, WeightUnit.GRAM));
    }
    @Test void weightConversionAndTargetUnitAdditionAreCorrect() {
        assertEquals(new QuantityWeight(2.204622621848776, WeightUnit.POUND), new QuantityWeight(1.0, WeightUnit.KILOGRAM).convertTo(WeightUnit.POUND));
        QuantityWeight total = new QuantityWeight(1.0, WeightUnit.KILOGRAM).add(new QuantityWeight(500.0, WeightUnit.GRAM), WeightUnit.GRAM);
        assertEquals("1500.0 GRAM", total.toString());
    }
}
