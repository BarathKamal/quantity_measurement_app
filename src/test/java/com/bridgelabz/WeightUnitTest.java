package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests weight unit conversion factors and lookup behavior.
 * Covers grams, kilograms, pounds, and tonnes.
 */
class WeightUnitTest {

    // Verifies that one kilogram converts to one thousand grams.
    @Test
    void kilogramsConvertToGrams() {
        assertEquals(1000.0, WeightUnit.KILOGRAM.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that one thousand grams convert to one kilogram.
    @Test
    void gramsConvertToKilograms() {
        assertEquals(1.0, WeightUnit.KILOGRAM.convertFromBaseUnit(1000.0), 0.0);
    }

    // Verifies that one pound converts to its configured gram value.
    @Test
    void poundsConvertToGrams() {
        assertEquals(453.592, WeightUnit.POUND.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that the weight enum name is available to DTOs.
    @Test
    void returnsUnitName() {
        assertEquals("TONNE", WeightUnit.TONNE.getUnitName());
    }

    // Verifies that the weight unit factor is exposed.
    @Test
    void returnsConversionFactor() {
        assertEquals(0.001, WeightUnit.MILLIGRAM.getConversionFactor(), 0.0);
    }
}
