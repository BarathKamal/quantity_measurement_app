package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests length unit conversion factors and base-unit behavior.
 * Verifies existing length units remain usable with temperature support.
 */
class LengthUnitTest {

    // Verifies that feet use twelve inches as their conversion factor.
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

    // Verifies that length arithmetic remains enabled.
    @Test
    void lengthUnitsSupportArithmetic() {
        assertEquals(true, LengthUnit.CENTIMETERS.supportsArithmetic());
    }
}
