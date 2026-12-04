package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests weight unit conversion factors and conversion methods.
 * Verifies conversions to and from kilograms for each supported unit.
 */
class WeightUnitTest {

    // Verifies that kilograms use one as the base unit factor.
    @Test
    void kilogramFactorIsOne() {
        assertEquals(1.0, WeightUnit.KILOGRAM.getConversionFactor(), 0.0);
    }

    // Verifies that one thousand grams convert to one kilogram.
    @Test
    void gramsConvertToKilogram() {
        assertEquals(1.0, WeightUnit.GRAM.convertToBaseUnit(1000.0), 0.0);
    }

    // Verifies that one pound converts using the configured factor.
    @Test
    void poundConvertsToKilograms() {
        assertEquals(0.453592, WeightUnit.POUND.convertToBaseUnit(1.0), 0.000001);
    }

    // Verifies that one kilogram converts to one thousand grams.
    @Test
    void kilogramConvertsToGrams() {
        assertEquals(1000.0, WeightUnit.GRAM.convertFromBaseUnit(1.0), 0.0);
    }

    // Verifies that kilograms convert to pounds using the configured factor.
    @Test
    void kilogramConvertsToPounds() {
        assertEquals(1.0 / 0.453592, WeightUnit.POUND.convertFromBaseUnit(1.0), 0.000001);
    }
}
