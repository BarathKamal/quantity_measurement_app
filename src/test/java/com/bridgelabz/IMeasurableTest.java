package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests the measurable unit contract and arithmetic capability behavior.
 * Covers temperature overrides and default support for other units.
 */
class IMeasurableTest {

    // Verifies that length units support arithmetic by default.
    @Test
    void lengthUnitsSupportArithmeticByDefault() {
        IMeasurable unit = LengthUnit.FEET;
        assertTrue(unit.supportsArithmetic());
    }

    // Verifies that temperature units can disable arithmetic support.
    @Test
    void temperatureUnitsCanDisableArithmetic() {
        IMeasurable unit = TemperatureUnit.CELSIUS;
        assertFalse(unit.supportsArithmetic());
    }

    // Verifies that default unit validation allows supported addition.
    @Test
    void defaultValidationAcceptsArithmetic() {
        LengthUnit.FEET.validateOperationSupport("ADD");
        assertTrue(LengthUnit.FEET.supportsArithmetic());
    }

    // Verifies that measurable units still convert through the base unit.
    @Test
    void unitConversionsRemainAvailable() {
        assertEquals(12.0, LengthUnit.FEET.convertToBaseUnit(1.0), 0.0);
        assertEquals(1.0, VolumeUnit.MILLILITRE.convertFromBaseUnit(0.001), 0.0);
    }

    // Verifies that measurable implementations expose their unit names.
    @Test
    void returnsTemperatureUnitName() {
        assertEquals("KELVIN", TemperatureUnit.KELVIN.getUnitName());
    }
}
