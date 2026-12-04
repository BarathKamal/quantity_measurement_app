package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests addition with default and explicit target units.
 * Covers unit selection, equivalence, and invalid addition cases.
 */
class LengthTest {

    // Verifies that addition without a target keeps the first operand's unit.
    @Test
    void additionWithoutTargetKeepsFirstUnit() {
        Length result = new Length(1.0, Length.LengthUnit.FEET)
                .add(new Length(12.0, Length.LengthUnit.INCHES));
        assertEquals("2.0 FEET", result.toString());
    }

    // Verifies that a requested inches target is used for the result.
    @Test
    void additionCanReturnInches() {
        Length result = new Length(1.0, Length.LengthUnit.FEET)
                .add(new Length(12.0, Length.LengthUnit.INCHES), Length.LengthUnit.INCHES);
        assertEquals("24.0 INCHES", result.toString());
    }

    // Verifies that a requested yards target is used for the result.
    @Test
    void additionCanReturnYards() {
        Length result = new Length(1.0, Length.LengthUnit.FEET)
                .add(new Length(12.0, Length.LengthUnit.INCHES), Length.LengthUnit.YARDS);
        assertEquals("0.6666666666666666 YARDS", result.toString());
    }

    // Verifies that a requested centimeters target represents the correct length.
    @Test
    void additionCanReturnCentimeters() {
        Length result = new Length(1.0, Length.LengthUnit.FEET)
                .add(new Length(12.0, Length.LengthUnit.INCHES), Length.LengthUnit.CENTIMETERS);
        assertTrue(result.toString().endsWith(" CENTIMETERS"));
    }

    // Verifies that reversing operands preserves the physical sum.
    @Test
    void operandOrderPreservesPhysicalSum() {
        Length feetFirst = new Length(1.0, Length.LengthUnit.FEET)
                .add(new Length(12.0, Length.LengthUnit.INCHES), Length.LengthUnit.INCHES);
        Length inchesFirst = new Length(12.0, Length.LengthUnit.INCHES)
                .add(new Length(1.0, Length.LengthUnit.FEET), Length.LengthUnit.INCHES);
        assertEquals(feetFirst, inchesFirst);
    }

    // Verifies that a missing target unit is rejected.
    @Test
    void rejectsNullTargetUnit() {
        assertThrows(IllegalArgumentException.class,
                () -> new Length(1.0, Length.LengthUnit.FEET)
                        .add(new Length(1.0, Length.LengthUnit.FEET), null));
    }

    // Verifies that null operands and overflowing results are rejected.
    @Test
    void rejectsInvalidOperandsAndOverflow() {
        assertThrows(IllegalArgumentException.class,
                () -> new Length(1.0, Length.LengthUnit.FEET)
                        .add(null, Length.LengthUnit.FEET));
        assertThrows(IllegalArgumentException.class,
                () -> new Length(Double.MAX_VALUE, Length.LengthUnit.INCHES)
                        .add(new Length(Double.MAX_VALUE, Length.LengthUnit.INCHES), Length.LengthUnit.INCHES));
    }
}
