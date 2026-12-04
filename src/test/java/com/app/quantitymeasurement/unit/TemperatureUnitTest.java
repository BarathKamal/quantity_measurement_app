package com.app.quantitymeasurement.unit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests temperature scale conversions and arithmetic restrictions.
 * Covers Celsius, Fahrenheit, Kelvin, and invalid conversion inputs.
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

    // Verifies that Kelvin measurements convert back to Celsius.
    @Test
    void convertsKelvinToCelsius() {
        assertEquals(0.0, TemperatureUnit.KELVIN.convertTo(273.15, TemperatureUnit.CELSIUS), 0.0);
    }

    // Verifies that temperature units do not support arithmetic.
    @Test
    void disablesArithmetic() {
        assertFalse(TemperatureUnit.CELSIUS.supportsArithmetic());
    }

    // Verifies that invalid conversions and arithmetic requests are rejected.
    @Test
    void rejectsInvalidOperations() {
        assertThrows(IllegalArgumentException.class,
                () -> TemperatureUnit.CELSIUS.convertTo(Double.NaN, TemperatureUnit.FAHRENHEIT));
        assertThrows(UnsupportedOperationException.class,
                () -> TemperatureUnit.CELSIUS.validateOperationSupport("ADD"));
    }
}
