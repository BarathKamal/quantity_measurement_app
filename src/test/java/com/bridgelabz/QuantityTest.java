package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests centralized arithmetic for generic quantities.
 * Covers addition, subtraction, division, and operation validation.
 */
class QuantityTest {

    // Verifies that centralized addition preserves the first unit.
    @Test
    void addsAcrossLengthUnitsInFirstUnit() {
        Quantity<LengthUnit> total = new Quantity<>(1.0, LengthUnit.FEET)
                .add(new Quantity<>(12.0, LengthUnit.INCHES));
        assertEquals(2.0, total.getValue(), 0.0);
        assertEquals(LengthUnit.FEET, total.getUnit());
    }

    // Verifies that centralized addition converts to the requested unit.
    @Test
    void addsInRequestedTargetUnit() {
        Quantity<LengthUnit> total = new Quantity<>(1.0, LengthUnit.FEET)
                .add(new Quantity<>(12.0, LengthUnit.INCHES), LengthUnit.INCHES);
        assertEquals(24.0, total.getValue(), 0.0);
    }

    // Verifies that centralized subtraction converts unlike units before subtracting.
    @Test
    void subtractsAcrossLengthUnits() {
        Quantity<LengthUnit> difference = new Quantity<>(2.0, LengthUnit.FEET)
                .subtract(new Quantity<>(12.0, LengthUnit.INCHES));
        assertEquals(1.0, difference.getValue(), 0.0);
    }

    // Verifies that subtraction works for volume quantities in unlike units.
    @Test
    void subtractsVolumesAcrossUnits() {
        Quantity<VolumeUnit> difference = new Quantity<>(5.0, VolumeUnit.LITRE)
                .subtract(new Quantity<>(500.0, VolumeUnit.MILLILITRE));
        assertEquals(4.5, difference.getValue(), 0.0);
    }

    // Verifies that centralized division returns a dimensionless ratio.
    @Test
    void dividesAcrossLengthUnits() {
        assertEquals(2.0,
                new Quantity<>(2.0, LengthUnit.FEET).divide(new Quantity<>(12.0, LengthUnit.INCHES)), 0.0);
    }

    // Verifies that addition works for weight quantities in unlike units.
    @Test
    void addsWeightQuantities() {
        Quantity<WeightUnit> total = new Quantity<>(1.0, WeightUnit.KILOGRAM)
                .add(new Quantity<>(500.0, WeightUnit.GRAM));
        assertEquals(1.5, total.getValue(), 0.0);
    }

    // Verifies that zero division and invalid operands are rejected.
    @Test
    void rejectsInvalidArithmeticOperands() {
        assertThrows(ArithmeticException.class,
                () -> new Quantity<>(1.0, LengthUnit.FEET).divide(new Quantity<>(0.0, LengthUnit.INCHES)));
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(1.0, LengthUnit.FEET).add(null));
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(1.0, LengthUnit.FEET).subtract(null));
    }
}
