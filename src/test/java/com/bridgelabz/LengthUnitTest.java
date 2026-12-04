package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests length unit conversion factors and base-unit operations.
 * Verifies the measurable contract for feet, inches, yards, and centimeters.
 */
class LengthUnitTest {

    // Verifies that feet convert using twelve inches per foot.
    @Test
    void feetConversionFactorIsTwelve() {
        assertEquals(12.0, LengthUnit.FEET.getConversionFactor(), 0.0);
    }

    // Verifies that one foot converts to twelve inches.
    @Test
    void feetConvertToBaseInches() {
        assertEquals(12.0, LengthUnit.FEET.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that twelve inches convert from the base unit to one foot.
    @Test
    void baseInchesConvertToFeet() {
        assertEquals(1.0, LengthUnit.FEET.convertFromBaseUnit(12.0), 0.0);
    }

    // Verifies that one yard converts to thirty-six inches.
    @Test
    void yardsConvertToBaseInches() {
        assertEquals(36.0, LengthUnit.YARDS.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that the length unit returns its readable name.
    @Test
    void returnsUnitName() {
        assertEquals("CENTIMETERS", LengthUnit.CENTIMETERS.getUnitName());
    }
}
