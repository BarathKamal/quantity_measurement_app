package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests the measurable unit contract using its concrete unit enums.
 * Covers conversion factors, base conversions, and unit names.
 */
class IMeasurableTest {

    // Verifies that volume units expose their base conversion factor.
    @Test
    void volumeUnitExposesConversionFactor() {
        IMeasurable unit = VolumeUnit.LITRE;
        assertEquals(1.0, unit.getConversionFactor(), 0.0);
    }

    // Verifies that millilitres convert to litres through the interface.
    @Test
    void volumeUnitConvertsToBaseUnit() {
        IMeasurable unit = VolumeUnit.MILLILITRE;
        assertEquals(1.0, unit.convertToBaseUnit(1000.0), 0.0);
    }

    // Verifies that litres convert to millilitres through the interface.
    @Test
    void volumeUnitConvertsFromBaseUnit() {
        IMeasurable unit = VolumeUnit.MILLILITRE;
        assertEquals(1000.0, unit.convertFromBaseUnit(1.0), 0.0);
    }

    // Verifies that measurable units return their enum names.
    @Test
    void measurableUnitsExposeNames() {
        assertEquals("LITRE", VolumeUnit.LITRE.getUnitName());
        assertEquals("FEET", LengthUnit.FEET.getUnitName());
    }

    // Verifies that weight units also implement the measurable contract.
    @Test
    void weightUnitConvertsToBaseUnit() {
        IMeasurable unit = WeightUnit.KILOGRAM;
        assertEquals(1000.0, unit.convertToBaseUnit(1.0), 0.0);
    }
}
