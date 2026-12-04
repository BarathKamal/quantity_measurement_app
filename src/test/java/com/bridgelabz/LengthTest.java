package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/** Tests equality and hashing for length measurements.
 * Covers unit conversion and common object equality cases.
 */
class LengthTest {

    // Verifies that one foot equals twelve inches.
    @Test
    void oneFootEqualsTwelveInches() {
        assertEquals(new Length(1.0, Length.LengthUnit.FEET), new Length(12.0, Length.LengthUnit.INCHES));
    }

    // Verifies that lengths with different base measurements are unequal.
    @Test
    void differentBaseMeasurementsAreNotEqual() {
        assertNotEquals(new Length(1.0, Length.LengthUnit.FEET), new Length(13.0, Length.LengthUnit.INCHES));
    }

    // Verifies that equal measurements have the same hash code.
    @Test
    void equivalentUnitsHaveTheSameHashCode() {
        Length oneFoot = new Length(1.0, Length.LengthUnit.FEET);
        Length twelveInches = new Length(12.0, Length.LengthUnit.INCHES);
        assertEquals(oneFoot.hashCode(), twelveInches.hashCode());
    }

    // Verifies that a length is equal to itself.
    @Test
    void lengthIsEqualToItself() {
        Length length = new Length(2.5, Length.LengthUnit.FEET);
        assertEquals(length, length);
    }

    // Verifies that a length is not equal to null.
    @Test
    void lengthIsNotEqualToNull() {
        assertNotEquals(null, new Length(1.0, Length.LengthUnit.FEET));
    }

    // Verifies that zero feet equals zero inches.
    @Test
    void zeroFeetEqualsZeroInches() {
        assertEquals(new Length(0.0, Length.LengthUnit.FEET), new Length(0.0, Length.LengthUnit.INCHES));
    }
}
