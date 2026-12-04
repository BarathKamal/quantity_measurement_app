package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests length unit conversion factors and lookup behavior.
 * Covers the unit operations used by the layered service.
 */
class LengthUnitTest {

    // Verifies that one foot converts to twelve inches.
    @Test
    void feetConvertToBaseInches() {
        assertEquals(12.0, LengthUnit.FEET.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that twelve base inches convert to one foot.
    @Test
    void baseInchesConvertToFeet() {
        assertEquals(1.0, LengthUnit.FEET.convertFromBaseUnit(12.0), 0.0);
    }

    // Verifies that one yard converts to thirty-six inches.
    @Test
    void yardsConvertToInches() {
        assertEquals(36.0, LengthUnit.YARDS.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that the enum name is exposed for DTO conversion.
    @Test
    void returnsUnitName() {
        assertEquals("CENTIMETERS", LengthUnit.CENTIMETERS.getUnitName());
    }

    // Verifies that length units use the expected base factor.
    @Test
    void returnsConversionFactor() {
        assertEquals(12.0, LengthUnit.FEET.getConversionFactor(), 0.0);
    }
}
