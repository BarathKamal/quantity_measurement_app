package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests application demonstrations for temperature and other quantities.
 * Covers conversion, equality, selective arithmetic, and console output.
 */
class QuantityMeasurementAppTest {

    // Verifies that temperature equality works across scales.
    @Test
    void demonstratesTemperatureEquality() {
        assertEquals(true, QuantityMeasurementApp.demonstrateEquality(
                new Quantity<>(0.0, TemperatureUnit.CELSIUS),
                new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT)));
    }

    // Verifies that temperature conversion returns the requested scale.
    @Test
    void demonstratesTemperatureConversion() {
        Quantity<TemperatureUnit> converted = QuantityMeasurementApp.demonstrateConversion(
                new Quantity<>(100.0, TemperatureUnit.CELSIUS), TemperatureUnit.FAHRENHEIT);
        assertEquals(212.0, converted.getValue(), 0.0);
    }

    // Verifies that the application addition wrapper respects unit capabilities.
    @Test
    void demonstratesUnsupportedTemperatureAddition() {
        assertThrows(UnsupportedOperationException.class,
                () -> QuantityMeasurementApp.demonstrateAddition(
                        new Quantity<>(20.0, TemperatureUnit.CELSIUS),
                        new Quantity<>(5.0, TemperatureUnit.CELSIUS)));
    }

    // Verifies that the application subtraction wrapper respects unit capabilities.
    @Test
    void demonstratesUnsupportedTemperatureSubtraction() {
        assertThrows(UnsupportedOperationException.class,
                () -> QuantityMeasurementApp.demonstrateSubtraction(
                        new Quantity<>(20.0, TemperatureUnit.CELSIUS),
                        new Quantity<>(5.0, TemperatureUnit.CELSIUS)));
    }

    // Verifies that the application division wrapper respects unit capabilities.
    @Test
    void demonstratesUnsupportedTemperatureDivision() {
        assertThrows(UnsupportedOperationException.class,
                () -> QuantityMeasurementApp.demonstrateDivision(
                        new Quantity<>(20.0, TemperatureUnit.CELSIUS),
                        new Quantity<>(5.0, TemperatureUnit.CELSIUS)));
    }

    // Verifies that main reports conversions, rejected arithmetic, and unit capabilities.
    @Test
    void mainReportsTemperatureExamples() {
        String output = captureOutput(() -> QuantityMeasurementApp.main(new String[0]));
        assertTrue(output.contains("Temperature equality: true"));
        assertTrue(output.contains("Celsius to Fahrenheit: Quantity(212.0, FAHRENHEIT)"));
        assertTrue(output.contains("Addition error: Temperature does not support add operation"));
        assertTrue(output.contains("Temperature arithmetic supported: false"));
        assertTrue(output.contains("Length arithmetic supported: true"));
    }

    // Captures standard output produced by the given action.
    private String captureOutput(Runnable action) {
        java.io.PrintStream originalOut = System.out;
        java.io.ByteArrayOutputStream output = new java.io.ByteArrayOutputStream();
        try (java.io.PrintStream capture = new java.io.PrintStream(output)) {
            System.setOut(capture);
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return output.toString();
    }
}
