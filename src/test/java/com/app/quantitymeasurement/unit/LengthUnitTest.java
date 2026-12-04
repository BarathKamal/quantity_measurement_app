package com.app.quantitymeasurement.unit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests length unit conversion and lookup operations.
 * Covers base-unit factors, names, and invalid unit labels.
 */
class LengthUnitTest {

    // Verifies that one foot converts to twelve inches.
    @Test
    void convertsFeetToInches() {
        assertEquals(12.0, LengthUnit.FEET.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that twelve inches convert back to one foot.
    @Test
    void convertsInchesToFeet() {
        assertEquals(1.0, LengthUnit.FEET.convertFromBaseUnit(12.0), 0.0);
    }

    // Verifies that unit lookup ignores letter case.
    @Test
    void resolvesUnitNameCaseInsensitively() {
        assertSame(LengthUnit.INCHES, LengthUnit.FEET.getUnitInstance("inches"));
    }

    // Verifies that length units report their base conversion factor.
    @Test
    void exposesConversionFactor() {
        assertEquals(36.0, LengthUnit.YARDS.getConversionFactor(), 0.0);
    }

    // Verifies that unknown unit names are rejected.
    @Test
    void rejectsUnknownUnitName() {
        assertThrows(IllegalArgumentException.class,
                () -> LengthUnit.FEET.getUnitInstance("unknown"));
    }
}
