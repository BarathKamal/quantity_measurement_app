package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests length unit factors and base-unit conversions.
 * Verifies supported units continue to work alongside volume units.
 */
class LengthUnitTest {

    // Verifies that feet convert using twelve inches per foot.
    @Test
    void feetConversionFactorIsTwelve() {
        assertEquals(12.0, LengthUnit.FEET.getConversionFactor(), 0.0);
    }

    // Verifies that one foot converts to twelve base inches.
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
    void yardsConvertToBaseInches() {
        assertEquals(36.0, LengthUnit.YARDS.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that length units expose their readable names.
    @Test
    void returnsLengthUnitName() {
        assertEquals("CENTIMETERS", LengthUnit.CENTIMETERS.getUnitName());
    }
}
