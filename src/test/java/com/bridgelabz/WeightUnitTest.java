package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests weight unit factors and base-unit conversion behavior.
 * Verifies weight arithmetic remains supported with temperature units added.
 */
class WeightUnitTest {

    // Verifies that kilograms use one thousand grams as their factor.
    @Test
    void kilogramConversionFactorIsOneThousand() {
        assertEquals(1000.0, WeightUnit.KILOGRAM.getConversionFactor(), 0.0);
    }

    // Verifies that one kilogram converts to one thousand base grams.
    @Test
    void kilogramsConvertToBaseGrams() {
        assertEquals(1000.0, WeightUnit.KILOGRAM.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that one thousand base grams convert to one kilogram.
    @Test
    void baseGramsConvertToKilograms() {
        assertEquals(1.0, WeightUnit.KILOGRAM.convertFromBaseUnit(1000.0), 0.0);
    }

    // Verifies that tonnes convert to one million base grams.
    @Test
    void tonneConvertsToBaseGrams() {
        assertEquals(1_000_000.0, WeightUnit.TONNE.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that weight arithmetic remains enabled.
    @Test
    void weightUnitsSupportArithmetic() {
        assertEquals(true, WeightUnit.GRAM.supportsArithmetic());
    }
}
