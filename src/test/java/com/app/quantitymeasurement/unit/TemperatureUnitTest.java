package com.app.quantitymeasurement.unit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/** Verifies temperature conversions and arithmetic restrictions.
 * Covers scale conversion, unit lookup, and rejected arithmetic.
 */
class TemperatureUnitTest {
    // Converts Celsius to Fahrenheit
    @Test void convertsCelsiusToFahrenheit() { assertEquals(32.0, TemperatureUnit.CELSIUS.convertTo(0, TemperatureUnit.FAHRENHEIT)); }
    // Converts Fahrenheit to Celsius
    @Test void convertsFahrenheitToCelsius() { assertEquals(0.0, TemperatureUnit.FAHRENHEIT.convertTo(32, TemperatureUnit.CELSIUS)); }
    // Converts Celsius to Kelvin
    @Test void convertsCelsiusToKelvin() { assertEquals(273.15, TemperatureUnit.CELSIUS.convertTo(0, TemperatureUnit.KELVIN)); }
    // Reports that arithmetic is unsupported
    @Test void doesNotSupportArithmetic() { assertFalse(TemperatureUnit.CELSIUS.supportsArithmetic()); }
    // Rejects arithmetic with an explanatory message
    @Test void rejectsArithmetic() { assertTrue(assertThrows(UnsupportedOperationException.class, () -> TemperatureUnit.CELSIUS.validateOperationSupport("ADD")).getMessage().contains("add")); }
    // Rejects a null target unit
    @Test void rejectsNullTarget() { assertThrows(IllegalArgumentException.class, () -> TemperatureUnit.CELSIUS.convertTo(0, null)); }
    // Looks up temperature units without case sensitivity
    @Test void looksUpUnitIgnoringCase() { assertSame(TemperatureUnit.KELVIN, TemperatureUnit.CELSIUS.getUnitInstance("kelvin")); }
}
