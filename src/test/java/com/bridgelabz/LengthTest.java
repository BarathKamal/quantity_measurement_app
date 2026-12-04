package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/** Tests conversion, equality, and hashing for supported length units.
 * Covers feet, inches, yards, and centimeters measurements.
 */
class LengthTest {

    // Verifies that one yard equals three feet.
    @Test
    void oneYardEqualsThreeFeet() {
        assertEquals(new Length(1.0, Length.LengthUnit.YARDS), new Length(3.0, Length.LengthUnit.FEET));
    }

    // Verifies that one yard equals thirty-six inches.
    @Test
    void oneYardEqualsThirtySixInches() {
        assertEquals(new Length(1.0, Length.LengthUnit.YARDS), new Length(36.0, Length.LengthUnit.INCHES));
    }

    // Verifies that the centimeter conversion factor is used for equality.
    @Test
    void centimeterEqualsItsInchEquivalent() {
        assertEquals(new Length(1.0, Length.LengthUnit.CENTIMETERS),
                new Length(0.393701, Length.LengthUnit.INCHES));
    }

    // Verifies that different physical lengths are unequal.
    @Test
    void differentPhysicalLengthsAreNotEqual() {
        assertNotEquals(new Length(1.0, Length.LengthUnit.FEET), new Length(12.1, Length.LengthUnit.INCHES));
    }

    // Verifies that equal physical lengths have the same hash code.
    @Test
    void equivalentUnitsHaveTheSameHashCode() {
        Length oneYard = new Length(1.0, Length.LengthUnit.YARDS);
        Length threeFeet = new Length(3.0, Length.LengthUnit.FEET);
        assertEquals(oneYard.hashCode(), threeFeet.hashCode());
    }

    // Verifies that zero values are equal across supported units.
    @Test
    void zeroValuesAreEqualAcrossUnits() {
        assertEquals(new Length(0.0, Length.LengthUnit.YARDS), new Length(0.0, Length.LengthUnit.CENTIMETERS));
    }

    // Verifies that a length measurement is not equal to null.
    @Test
    void lengthIsNotEqualToNull() {
        assertNotEquals(null, new Length(1.0, Length.LengthUnit.INCHES));
    }
}
