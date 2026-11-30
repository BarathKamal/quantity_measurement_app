package com.bridgelabz;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class QuantityMeasurementTest {
    @Test void temperatureConversionHandlesDifferentScales() {
        Quantity<TemperatureUnit> freezing = new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT);
        assertEquals(0.0, freezing.convertTo(TemperatureUnit.CELSIUS).getValue(), 0.001);
        assertEquals(273.15, freezing.convertTo(TemperatureUnit.KELVIN).getValue(), 0.001);
    }
    @Test void temperatureRejectsArithmeticOperations() {
        assertFalse(TemperatureUnit.CELSIUS.supportsArithmetic());
        assertThrows(UnsupportedOperationException.class, () -> new Quantity<>(20.0, TemperatureUnit.CELSIUS).add(new Quantity<>(5.0, TemperatureUnit.CELSIUS)));
    }
}
