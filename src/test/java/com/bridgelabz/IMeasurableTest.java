package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests the measurable unit contract across supported categories.
 * Covers unit factors, base conversions, and display names.
 */
class IMeasurableTest {

    // Verifies that length units expose a base conversion factor.
    @Test
    void exposesLengthConversionFactor() {
        IMeasurable unit = LengthUnit.FEET;
        assertEquals(12.0, unit.getConversionFactor(), 0.0);
    }

    // Verifies that weight units convert values to the base unit.
    @Test
    void convertsWeightToBaseUnit() {
        IMeasurable unit = WeightUnit.KILOGRAM;
        assertEquals(1000.0, unit.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that volume units convert values from the base unit.
    @Test
    void convertsVolumeFromBaseUnit() {
        IMeasurable unit = VolumeUnit.MILLILITRE;
        assertEquals(1000.0, unit.convertFromBaseUnit(1.0), 0.0);
    }

    // Verifies that units expose their enum names.
    @Test
    void returnsUnitNames() {
        assertEquals("FEET", LengthUnit.FEET.getUnitName());
        assertEquals("GRAM", WeightUnit.GRAM.getUnitName());
        assertEquals("LITRE", VolumeUnit.LITRE.getUnitName());
    }

    // Verifies that volume units convert values into the base unit.
    @Test
    void convertsVolumeToBaseUnit() {
        IMeasurable unit = VolumeUnit.MILLILITRE;
        assertEquals(1.0, unit.convertToBaseUnit(1000.0), 0.0);
    }
}
