package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/** Tests the generic quantity demonstrations in the application.
 * Covers equality, conversion, addition, and category separation.
 */
class QuantityMeasurementAppTest {

    // Verifies that equivalent measurements are reported as equal.
    @Test
    void demonstratesEquivalentQuantityEquality() {
        assertEquals(true, QuantityMeasurementApp.demonstrateEquality(
                new Quantity<>(1.0, LengthUnit.FEET), new Quantity<>(12.0, LengthUnit.INCHES)));
    }

    // Verifies that different categories are reported as unequal.
    @Test
    void demonstratesCrossCategoryInequality() {
        assertFalse(QuantityMeasurementApp.demonstrateEquality(
                new Quantity<>(1.0, LengthUnit.FEET), new Quantity<>(1.0, WeightUnit.KILOGRAM)));
    }

    // Verifies that the conversion demonstration returns the target quantity.
    @Test
    void demonstratesQuantityConversion() {
        Quantity<LengthUnit> converted = QuantityMeasurementApp.demonstrateConversion(
                new Quantity<>(1.0, LengthUnit.FEET), LengthUnit.INCHES);
        assertEquals(new Quantity<>(12.0, LengthUnit.INCHES), converted);
    }

    // Verifies that the default addition demonstration returns the first unit.
    @Test
    void demonstratesDefaultQuantityAddition() {
        Quantity<LengthUnit> total = QuantityMeasurementApp.demonstrateAddition(
                new Quantity<>(1.0, LengthUnit.FEET), new Quantity<>(12.0, LengthUnit.INCHES));
        assertEquals(new Quantity<>(2.0, LengthUnit.FEET), total);
    }

    // Verifies that addition with a target unit returns that unit.
    @Test
    void demonstratesTargetUnitAddition() {
        Quantity<WeightUnit> total = QuantityMeasurementApp.demonstrateAddition(
                new Quantity<>(1.0, WeightUnit.KILOGRAM),
                new Quantity<>(1000.0, WeightUnit.GRAM), WeightUnit.GRAM);
        assertEquals(new Quantity<>(2000.0, WeightUnit.GRAM), total);
    }
}
