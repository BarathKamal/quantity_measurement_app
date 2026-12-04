package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests the measurable unit contract using its concrete unit enums.
 * Covers length, weight, and volume base-unit conversions.
 */
class IMeasurableTest {

    // Verifies that length units expose their conversion factor.
    @Test
    void lengthUnitExposesConversionFactor() {
        IMeasurable unit = LengthUnit.FEET;
        assertEquals(12.0, unit.getConversionFactor(), 0.0);
    }

    // Verifies that weight units convert to their base unit.
    @Test
    void weightUnitConvertsToBaseUnit() {
        IMeasurable unit = WeightUnit.KILOGRAM;
        assertEquals(1000.0, unit.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that volume units convert from their base unit.
    @Test
    void volumeUnitConvertsFromBaseUnit() {
        IMeasurable unit = VolumeUnit.MILLILITRE;
        assertEquals(1000.0, unit.convertFromBaseUnit(1.0), 0.0);
    }

    // Verifies that measurable units expose their readable names.
    @Test
    void measurableUnitsExposeNames() {
        assertEquals("FEET", LengthUnit.FEET.getUnitName());
        assertEquals("GRAM", WeightUnit.GRAM.getUnitName());
        assertEquals("LITRE", VolumeUnit.LITRE.getUnitName());
    }

    // Verifies that volume units convert values into the base unit.
    @Test
    void volumeUnitConvertsToBaseUnit() {
        IMeasurable unit = VolumeUnit.MILLILITRE;
        assertEquals(1.0, unit.convertToBaseUnit(1000.0), 0.0);
    }
}
