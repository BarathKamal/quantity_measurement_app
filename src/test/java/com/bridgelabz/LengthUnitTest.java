package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests conversion factors and base-unit conversion methods.
 * Verifies each standalone unit converts to and from feet correctly.
 */
class LengthUnitTest {

    // Verifies the feet unit uses one foot as its conversion factor.
    @Test
    void feetConversionFactorIsOne() {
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

    // Verifies that thirty point four eight centimeters convert to one foot.
    @Test
    void centimetersConvertToOneFoot() {
        assertEquals(1.0, LengthUnit.CENTIMETERS.convertToBaseUnit(30.48), 0.000000001);
    }

    // Verifies that one foot converts to twelve inches.
    @Test
    void oneFootConvertsToTwelveInches() {
        assertEquals(12.0, LengthUnit.INCHES.convertFromBaseUnit(1.0), 0.0);
    }
}
