package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests length construction, equality, conversion, and addition.
 * Covers valid measurements and rejects invalid measurement inputs.
 */
class LengthTest {

    // Verifies that equivalent values compare equal across standalone units.
    @Test
    void equivalentUnitValuesAreEqual() {
        assertEquals(new Length(3.0, LengthUnit.FEET), new Length(1.0, LengthUnit.YARDS));
    }

    // Verifies that different physical lengths are not equal.
    @Test
    void differentPhysicalLengthsAreNotEqual() {
        assertNotEquals(new Length(1.0, LengthUnit.FEET), new Length(13.0, LengthUnit.INCHES));
    }

    // Verifies that conversion returns the requested unit.
    @Test
    void convertsLengthToTargetUnit() {
        assertEquals("24.0 INCHES", new Length(2.0, LengthUnit.FEET).convertTo(LengthUnit.INCHES).toString());
    }

    // Verifies that addition can return its result in a selected target unit.
    @Test
    void addsMeasurementsInTargetUnit() {
        Length total = new Length(1.0, LengthUnit.FEET)
                .add(new Length(12.0, LengthUnit.INCHES), LengthUnit.INCHES);
        assertEquals(new Length(24.0, LengthUnit.INCHES), total);
    }

    // Verifies that equivalent values have matching hash codes.
    @Test
    void equivalentUnitsHaveTheSameHashCode() {
        assertEquals(new Length(3.0, LengthUnit.FEET).hashCode(),
                new Length(1.0, LengthUnit.YARDS).hashCode());
    }

    // Verifies that invalid construction and conversion inputs are rejected.
    @Test
    void rejectsInvalidMeasurementsAndConversions() {
        assertThrows(IllegalArgumentException.class, () -> new Length(Double.NaN, LengthUnit.FEET));
        assertThrows(IllegalArgumentException.class, () -> new Length(Double.POSITIVE_INFINITY, LengthUnit.FEET));
        assertThrows(IllegalArgumentException.class, () -> new Length(1.0, null));
        assertThrows(IllegalArgumentException.class, () -> Length.convert(1.0, LengthUnit.FEET, null));
    }
}
