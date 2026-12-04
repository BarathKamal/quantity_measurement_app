package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests temperature conversion, unit lookup, and arithmetic restrictions.
 * Covers Celsius, Fahrenheit, and Kelvin scales.
 */
class TemperatureUnitTest {

    // Verifies that zero Celsius converts to thirty-two Fahrenheit.
    @Test
    void convertsCelsiusToFahrenheit() {
        assertEquals(32.0, TemperatureUnit.CELSIUS.convertTo(0.0, TemperatureUnit.FAHRENHEIT), 0.0);
    }

    // Verifies that thirty-two Fahrenheit converts to zero Celsius.
    @Test
    void convertsFahrenheitToCelsius() {
        assertEquals(0.0, TemperatureUnit.FAHRENHEIT.convertTo(32.0, TemperatureUnit.CELSIUS), 0.0);
    }

    // Verifies that one hundred Celsius converts to 212 Fahrenheit.
    @Test
    void convertsBoilingPointToFahrenheit() {
        assertEquals(212.0, TemperatureUnit.CELSIUS.convertTo(100.0, TemperatureUnit.FAHRENHEIT), 0.0);
    }

    // Verifies that zero Celsius converts to 273.15 Kelvin.
    @Test
    void convertsCelsiusToKelvin() {
        assertEquals(273.15, TemperatureUnit.CELSIUS.convertTo(0.0, TemperatureUnit.KELVIN), 0.0);
    }

    // Verifies that Kelvin units can be looked up by name.
    @Test
    void resolvesKelvinUnit() {
        assertEquals(TemperatureUnit.KELVIN, TemperatureUnit.CELSIUS.getUnitInstance("kelvin"));
    }

    // Verifies that temperature units do not support arithmetic.
    @Test
    void temperatureArithmeticIsDisabled() {
        assertFalse(TemperatureUnit.CELSIUS.supportsArithmetic());
    }

    // Verifies that invalid conversions and arithmetic are rejected.
    @Test
    void rejectsInvalidOperations() {
        assertThrows(IllegalArgumentException.class,
                () -> TemperatureUnit.CELSIUS.convertTo(Double.NaN, TemperatureUnit.FAHRENHEIT));
        assertThrows(UnsupportedOperationException.class,
                () -> TemperatureUnit.CELSIUS.validateOperationSupport("ADD"));
    }
}
