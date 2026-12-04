package com.app.quantitymeasurement.unit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests the measurable unit contract across supported categories.
 * Covers conversion, category names, and arithmetic capabilities.
 */
class IMeasurableTest {

    // Verifies that length units report their measurement category.
    @Test
    void reportsLengthCategory() {
        assertEquals("LengthUnit", LengthUnit.FEET.getMeasurementType());
    }

    // Verifies that measurable units convert values into their base unit.
    @Test
    void convertsValueToBaseUnit() {
        IMeasurable unit = LengthUnit.FEET;
        assertEquals(12.0, unit.convertToBaseUnit(1.0), 0.0);
    }

    // Verifies that measurable units convert values out of their base unit.
    @Test
    void convertsValueFromBaseUnit() {
        IMeasurable unit = WeightUnit.KILOGRAM;
        assertEquals(1.0, unit.convertFromBaseUnit(1000.0), 0.0);
    }

    // Verifies that temperature units disable arithmetic support.
    @Test
    void reportsTemperatureArithmeticCapability() {
        assertFalse(TemperatureUnit.CELSIUS.supportsArithmetic());
    }

    // Verifies that ordinary units support arithmetic by default.
    @Test
    void reportsDefaultArithmeticCapability() {
        assertTrue(VolumeUnit.LITRE.supportsArithmetic());
    }
}
