package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests the measurable unit contract through its unit implementations.
 * Covers base factors, conversions, and readable unit names.
 */
class IMeasurableTest {

    // Verifies that length units expose their configured base factor.
    @Test
    void lengthUnitExposesConversionFactor() {
        IMeasurable unit = LengthUnit.FEET;
        assertEquals(12.0, unit.getConversionFactor(), 0.0);
    }

    // Verifies that length units convert values to their base unit.
    @Test
    void lengthUnitConvertsToBaseUnit() {
        IMeasurable unit = LengthUnit.FEET;
        assertEquals(12.0, unit.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that weight units convert values from their base unit.
    @Test
    void weightUnitConvertsFromBaseUnit() {
        IMeasurable unit = WeightUnit.KILOGRAM;
        assertEquals(1.0, unit.convertFromBaseUnit(1000.0), 0.0);
    }

    // Verifies that measurable units return their enum name.
    @Test
    void measurableUnitsExposeTheirNames() {
        assertEquals("INCHES", LengthUnit.INCHES.getUnitName());
        assertEquals("GRAM", WeightUnit.GRAM.getUnitName());
    }

    // Verifies that milligrams convert to grams through the base unit.
    @Test
    void milligramsConvertToGrams() {
        IMeasurable unit = WeightUnit.MILLIGRAM;
        assertEquals(1.0, unit.convertToBaseUnit(1000.0), 0.0);
    }
}
