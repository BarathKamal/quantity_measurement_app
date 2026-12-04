package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests addition of length measurements across supported units.
 * Covers result units, conversions, zero values, and invalid inputs.
 */
class LengthTest {

    // Verifies that two feet measurements add in feet.
    @Test
    void addsFeetMeasurements() {
        assertEquals(new Length(3.0, Length.LengthUnit.FEET),
                new Length(1.0, Length.LengthUnit.FEET).add(new Length(2.0, Length.LengthUnit.FEET)));
    }

    // Verifies that feet and inches add with the first operand's unit.
    @Test
    void addsInchesToFeetAndReturnsFeet() {
        assertEquals(new Length(2.0, Length.LengthUnit.FEET),
                new Length(1.0, Length.LengthUnit.FEET).add(new Length(12.0, Length.LengthUnit.INCHES)));
    }

    // Verifies that feet and inches add with inches as the first operand's unit.
    @Test
    void addsFeetToInchesAndReturnsInches() {
        assertEquals(new Length(24.0, Length.LengthUnit.INCHES),
                new Length(12.0, Length.LengthUnit.INCHES).add(new Length(1.0, Length.LengthUnit.FEET)));
    }

    // Verifies that equivalent yard and feet measurements add correctly.
    @Test
    void addsYardsAndFeet() {
        assertEquals(new Length(2.0, Length.LengthUnit.YARDS),
                new Length(1.0, Length.LengthUnit.YARDS).add(new Length(3.0, Length.LengthUnit.FEET)));
    }

    // Verifies that zero in another unit does not change the measurement.
    @Test
    void addingZeroInchesPreservesFeetValue() {
        assertEquals(new Length(5.0, Length.LengthUnit.FEET),
                new Length(5.0, Length.LengthUnit.FEET).add(new Length(0.0, Length.LengthUnit.INCHES)));
    }

    // Verifies that negative measurements are included in the sum.
    @Test
    void addsNegativeFeetMeasurement() {
        assertEquals(new Length(3.0, Length.LengthUnit.FEET),
                new Length(5.0, Length.LengthUnit.FEET).add(new Length(-2.0, Length.LengthUnit.FEET)));
    }

    // Verifies that null, non-finite, and overflowing additions are rejected.
    @Test
    void rejectsInvalidAdditionInputsAndResults() {
        assertThrows(IllegalArgumentException.class,
                () -> new Length(1.0, Length.LengthUnit.FEET).add(null));
        assertThrows(IllegalArgumentException.class,
                () -> new Length(Double.NaN, Length.LengthUnit.FEET).add(new Length(1.0, Length.LengthUnit.FEET)));
        assertThrows(IllegalArgumentException.class,
                () -> new Length(Double.MAX_VALUE, Length.LengthUnit.INCHES)
                        .add(new Length(Double.MAX_VALUE, Length.LengthUnit.INCHES)));
    }
}
