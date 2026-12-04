package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests generic quantity subtraction and dimensionless division.
 * Covers unit conversion, target units, negative results, and errors.
 */
class QuantityTest {

    // Verifies that subtraction defaults to the first operand's unit.
    @Test
    void subtractsAcrossLengthUnitsInFirstUnit() {
        Quantity<LengthUnit> difference = new Quantity<>(2.0, LengthUnit.FEET)
                .subtract(new Quantity<>(12.0, LengthUnit.INCHES));
        assertEquals(1.0, difference.getValue(), 0.0);
        assertEquals(LengthUnit.FEET, difference.getUnit());
    }

    // Verifies that subtraction can return a result in a specified unit.
    @Test
    void subtractionCanReturnInches() {
        Quantity<LengthUnit> difference = new Quantity<>(10.0, LengthUnit.FEET)
                .subtract(new Quantity<>(6.0, LengthUnit.INCHES), LengthUnit.INCHES);
        assertEquals(114.0, difference.getValue(), 0.0);
        assertEquals(LengthUnit.INCHES, difference.getUnit());
    }

    // Verifies that subtraction can produce a negative result.
    @Test
    void subtractionCanProduceNegativeValue() {
        Quantity<LengthUnit> difference = new Quantity<>(5.0, LengthUnit.FEET)
                .subtract(new Quantity<>(10.0, LengthUnit.FEET));
        assertEquals(-5.0, difference.getValue(), 0.0);
    }

    // Verifies that subtraction works for volumes in different units.
    @Test
    void subtractsVolumesAcrossUnits() {
        Quantity<VolumeUnit> difference = new Quantity<>(5.0, VolumeUnit.LITRE)
                .subtract(new Quantity<>(500.0, VolumeUnit.MILLILITRE));
        assertEquals(4.5, difference.getValue(), 0.0);
    }

    // Verifies that division returns a ratio for quantities in the same unit.
    @Test
    void dividesQuantitiesInSameUnit() {
        assertEquals(5.0,
                new Quantity<>(10.0, LengthUnit.FEET).divide(new Quantity<>(2.0, LengthUnit.FEET)), 0.0);
    }

    // Verifies that division converts units before calculating the ratio.
    @Test
    void dividesQuantitiesAcrossLengthUnits() {
        assertEquals(2.0,
                new Quantity<>(2.0, LengthUnit.FEET).divide(new Quantity<>(12.0, LengthUnit.INCHES)), 0.0);
    }

    // Verifies that zero divisors and incompatible operands are rejected.
    @Test
    void rejectsInvalidSubtractionAndDivision() {
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(1.0, LengthUnit.FEET).subtract(null));
        assertThrows(ArithmeticException.class,
                () -> new Quantity<>(1.0, LengthUnit.FEET).divide(new Quantity<>(0.0, LengthUnit.INCHES)));
    }
}
