package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests generic quantities for volume and other measurable categories.
 * Covers equality, conversion, addition, and category validation.
 */
class QuantityTest {

    // Verifies that a quantity returns its value and unit.
    @Test
    void returnsQuantityValueAndUnit() {
        Quantity<VolumeUnit> quantity = new Quantity<>(1.0, VolumeUnit.LITRE);
        assertEquals(1.0, quantity.getValue(), 0.0);
        assertEquals(VolumeUnit.LITRE, quantity.getUnit());
    }

    // Verifies that one litre equals one thousand millilitres.
    @Test
    void litreEqualsOneThousandMillilitres() {
        assertEquals(new Quantity<>(1.0, VolumeUnit.LITRE),
                new Quantity<>(1000.0, VolumeUnit.MILLILITRE));
    }

    // Verifies that one litre compares equal to its gallon equivalent.
    @Test
    void litreEqualsItsGallonEquivalent() {
        assertEquals(new Quantity<>(1.0, VolumeUnit.LITRE),
                new Quantity<>(0.264172, VolumeUnit.GALLON));
    }

    // Verifies that a volume converts into the requested unit.
    @Test
    void convertsLitresToMillilitres() {
        Quantity<VolumeUnit> converted = new Quantity<>(1.0, VolumeUnit.LITRE)
                .convertTo(VolumeUnit.MILLILITRE);
        assertEquals(1000.0, converted.getValue(), 0.0);
        assertEquals(VolumeUnit.MILLILITRE, converted.getUnit());
    }

    // Verifies that volume addition defaults to the first operand's unit.
    @Test
    void addsVolumesInFirstUnit() {
        Quantity<VolumeUnit> total = new Quantity<>(1.0, VolumeUnit.LITRE)
                .add(new Quantity<>(1000.0, VolumeUnit.MILLILITRE));
        assertEquals(2.0, total.getValue(), 0.0);
        assertEquals(VolumeUnit.LITRE, total.getUnit());
    }

    // Verifies that volume addition can return a result in gallons.
    @Test
    void addsVolumesInRequestedUnit() {
        Quantity<VolumeUnit> total = new Quantity<>(1.0, VolumeUnit.LITRE)
                .add(new Quantity<>(1000.0, VolumeUnit.MILLILITRE), VolumeUnit.GALLON);
        assertEquals(2.0 / 3.78541, total.getValue(), 0.00001);
        assertEquals(VolumeUnit.GALLON, total.getUnit());
    }

    // Verifies that incompatible categories and invalid quantities are rejected.
    @Test
    void rejectsInvalidAndIncompatibleQuantities() {
        assertNotEquals(new Quantity<>(1.0, VolumeUnit.LITRE), new Quantity<>(1.0, LengthUnit.FEET));
        assertThrows(IllegalArgumentException.class, () -> new Quantity<>(Double.NaN, VolumeUnit.LITRE));
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(1.0, VolumeUnit.LITRE).convertTo(null));
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(1.0, VolumeUnit.LITRE).add(null));
    }
}
