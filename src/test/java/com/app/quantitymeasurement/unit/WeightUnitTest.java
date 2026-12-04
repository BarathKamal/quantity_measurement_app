package com.app.quantitymeasurement.unit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/** Tests weight unit conversions, names, and category lookup.
 * Covers grams, kilograms, pounds, and ounces.
 */
class WeightUnitTest {

    // Verifies that one kilogram converts to one thousand grams.
    @Test
    void convertsKilogramsToGrams() {
        assertEquals(1000.0, WeightUnit.KILOGRAM.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that one thousand grams convert to one kilogram.
    @Test
    void convertsGramsToKilograms() {
        assertEquals(1.0, WeightUnit.KILOGRAM.convertFromBaseUnit(1000.0), 0.0);
    }

    // Verifies that pounds convert to their configured gram value.
    @Test
    void convertsPoundsToGrams() {
        assertEquals(453.592, WeightUnit.POUND.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that weight units resolve names without case sensitivity.
    @Test
    void resolvesWeightUnitName() {
        assertSame(WeightUnit.GRAM, WeightUnit.GRAM.getUnitInstance("gram"));
    }

    // Verifies that weight units report their measurement category.
    @Test
    void reportsWeightMeasurementType() {
        assertEquals("WeightUnit", WeightUnit.OUNCE.getMeasurementType());
    }
}
