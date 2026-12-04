package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/** Tests the measurable contract and unit lookup implementations.
 * Covers measurement categories and case-insensitive unit resolution.
 */
class IMeasurableTest {

    // Verifies that measurable units report their category name.
    @Test
    void reportsMeasurementType() {
        assertEquals("LengthUnit", LengthUnit.FEET.getMeasurementType());
        assertEquals("WeightUnit", WeightUnit.GRAM.getMeasurementType());
    }

    // Verifies that length units can be looked up without case sensitivity.
    @Test
    void resolvesLengthUnitByName() {
        assertSame(LengthUnit.FEET, LengthUnit.FEET.getUnitInstance("feet"));
    }

    // Verifies that weight units can be looked up by name.
    @Test
    void resolvesWeightUnitByName() {
        assertSame(WeightUnit.KILOGRAM, WeightUnit.GRAM.getUnitInstance("KILOGRAM"));
    }

    // Verifies that volume units can be looked up by name.
    @Test
    void resolvesVolumeUnitByName() {
        assertSame(VolumeUnit.LITRE, VolumeUnit.LITRE.getUnitInstance("litre"));
    }

    // Verifies that temperature units can be looked up by name.
    @Test
    void resolvesTemperatureUnitByName() {
        assertSame(TemperatureUnit.CELSIUS, TemperatureUnit.CELSIUS.getUnitInstance("celsius"));
    }
}
