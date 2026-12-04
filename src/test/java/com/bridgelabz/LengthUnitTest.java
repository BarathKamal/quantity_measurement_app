package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests standalone length unit factors and conversion methods.
 * Verifies conversion to and from feet for the supported units.
 */
class LengthUnitTest {

    // Verifies that feet use one as the base unit factor.
    @Test
    void feetFactorIsOne() {
        assertEquals(1.0, LengthUnit.FEET.getConversionFactor(), 0.0);
    }

    // Verifies that twelve inches convert to one foot.
    @Test
    void inchesConvertToOneFoot() {
        assertEquals(1.0, LengthUnit.INCHES.convertToBaseUnit(12.0), 0.0);
    }

    // Verifies that one yard converts to three feet.
    @Test
    void yardsConvertToThreeFeet() {
        assertEquals(3.0, LengthUnit.YARDS.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that centimeters convert to feet using the unit factor.
    @Test
    void centimetersConvertToFeet() {
        assertEquals(1.0, LengthUnit.CENTIMETERS.convertToBaseUnit(30.48), 0.000000001);
    }

    // Verifies that one foot converts to twelve inches.
    @Test
    void oneFootConvertsToTwelveInches() {
        assertEquals(12.0, LengthUnit.INCHES.convertFromBaseUnit(1.0), 0.0);
    }
}
