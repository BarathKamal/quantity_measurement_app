package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests length equality, conversion, and addition behavior.
 * Covers standalone units and invalid measurement inputs.
 */
class LengthTest {

    // Verifies that equivalent feet and yards compare as equal.
    @Test
    void equivalentUnitsCompareEqual() {
        assertEquals(new Length(3.0, LengthUnit.FEET), new Length(1.0, LengthUnit.YARDS));
    }

    // Verifies that a length converts into the selected unit.
    @Test
    void convertsFeetToInches() {
        assertEquals("24.0 INCHES", new Length(2.0, LengthUnit.FEET).convertTo(LengthUnit.INCHES).toString());
    }

    // Verifies that length addition accepts a selected target unit.
    @Test
    void addsLengthsInTargetUnit() {
        Length total = new Length(1.0, LengthUnit.FEET)
                .add(new Length(12.0, LengthUnit.INCHES), LengthUnit.INCHES);
        assertEquals(new Length(24.0, LengthUnit.INCHES), total);
    }

    // Verifies that different physical lengths are not equal.
    @Test
    void differentLengthsAreNotEqual() {
        org.junit.jupiter.api.Assertions.assertNotEquals(
                new Length(1.0, LengthUnit.FEET), new Length(13.0, LengthUnit.INCHES));
    }

    // Verifies that invalid length values and units are rejected.
    @Test
    void rejectsInvalidLengthInputs() {
        assertThrows(IllegalArgumentException.class, () -> new Length(Double.NaN, LengthUnit.FEET));
        assertThrows(IllegalArgumentException.class, () -> new Length(1.0, null));
        assertThrows(IllegalArgumentException.class, () -> Length.convert(1.0, LengthUnit.FEET, null));
    }
}
