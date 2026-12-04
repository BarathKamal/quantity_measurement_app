package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests weight unit conversion factors and base-unit operations.
 * Verifies the weight measurable implementation remains functional.
 */
class WeightUnitTest {

    // Verifies that kilograms use one thousand grams as their factor.
    @Test
    void kilogramConversionFactorIsOneThousand() {
        assertEquals(1000.0, WeightUnit.KILOGRAM.getConversionFactor(), 0.0);
    }

    // Verifies that one kilogram converts to one thousand base grams.
    @Test
    void kilogramConvertsToBaseGrams() {
        assertEquals(1000.0, WeightUnit.KILOGRAM.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that one thousand base grams convert to one kilogram.
    @Test
    void baseGramsConvertToKilograms() {
        assertEquals(1.0, WeightUnit.KILOGRAM.convertFromBaseUnit(1000.0), 0.0);
    }

    // Verifies that one tonne converts to one million base grams.
    @Test
    void tonneConvertsToBaseGrams() {
        assertEquals(1_000_000.0, WeightUnit.TONNE.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that weight units expose their readable names.
    @Test
    void returnsWeightUnitName() {
        assertEquals("POUND", WeightUnit.POUND.getUnitName());
    }
}
