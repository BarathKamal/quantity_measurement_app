package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests conversions between supported length units.
 * Covers static conversion, instance conversion, and invalid inputs.
 */
class LengthTest {

    // Verifies that one foot converts to twelve inches.
    @Test
    void convertsFeetToInches() {
        assertEquals(12.0, Length.convert(1.0, Length.LengthUnit.FEET, Length.LengthUnit.INCHES), 0.001);
    }

    // Verifies that three yards convert to nine feet.
    @Test
    void convertsYardsToFeet() {
        assertEquals(9.0, Length.convert(3.0, Length.LengthUnit.YARDS, Length.LengthUnit.FEET), 0.001);
    }

    // Verifies that thirty-six inches convert to one yard.
    @Test
    void convertsInchesToYards() {
        assertEquals(1.0, Length.convert(36.0, Length.LengthUnit.INCHES, Length.LengthUnit.YARDS), 0.001);
    }

    // Verifies that centimeters convert to their inch equivalent.
    @Test
    void convertsCentimetersToInches() {
        assertEquals(0.393701, Length.convert(1.0, Length.LengthUnit.CENTIMETERS, Length.LengthUnit.INCHES), 0.000001);
    }

    // Verifies that instance conversion returns a measurement in the target unit.
    @Test
    void convertsLengthObjectToTargetUnit() {
        Length converted = new Length(2.0, Length.LengthUnit.FEET).convertTo(Length.LengthUnit.INCHES);
        assertEquals(new Length(24.0, Length.LengthUnit.INCHES), converted);
    }

    // Verifies that non-finite values and missing units are rejected.
    @Test
    void rejectsInvalidConversionInputs() {
        assertThrows(IllegalArgumentException.class,
                () -> Length.convert(Double.NaN, Length.LengthUnit.FEET, Length.LengthUnit.INCHES));
        assertThrows(IllegalArgumentException.class,
                () -> Length.convert(Double.POSITIVE_INFINITY, Length.LengthUnit.FEET, Length.LengthUnit.INCHES));
        assertThrows(IllegalArgumentException.class,
                () -> Length.convert(1.0, null, Length.LengthUnit.INCHES));
        assertThrows(IllegalArgumentException.class,
                () -> Length.convert(1.0, Length.LengthUnit.FEET, null));
    }

    // Verifies that conversions with an unrepresentable result are rejected.
    @Test
    void rejectsConversionResultOutsideFiniteRange() {
        assertThrows(IllegalArgumentException.class,
                () -> Length.convert(Double.MAX_VALUE, Length.LengthUnit.FEET, Length.LengthUnit.INCHES));
    }
}
