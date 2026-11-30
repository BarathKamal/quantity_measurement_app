package com.bridgelabz;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class QuantityMeasurementTest {
    @Test void genericQuantityConvertsAndAddsLengths() {
        Quantity<LengthUnit> oneFoot = new Quantity<>(1.0, LengthUnit.FEET);
        assertEquals(12.0, oneFoot.convertTo(LengthUnit.INCHES).getValue(), 0.001);
        assertEquals(2.0, oneFoot.add(new Quantity<>(12.0, LengthUnit.INCHES)).getValue(), 0.001);
    }
    @Test void measurementCategoriesRemainIndependent() {
        assertNotEquals(new Quantity<>(1.0, LengthUnit.FEET), new Quantity<>(1.0, WeightUnit.KILOGRAM));
    }
}
