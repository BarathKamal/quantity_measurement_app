package com.bridgelabz;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests the application's console demonstrations for length measurements.
 * Covers equality, conversion, addition, and the main entry point.
 */
class QuantityMeasurementAppTest {

    // Verifies that equivalent feet and yards are reported as equal.
    @Test
    void demonstratesEqualMeasurements() {
        assertEquals("Are both lengths equal? true" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthEquality(
                        new Length(3.0, LengthUnit.FEET), new Length(1.0, LengthUnit.YARDS))));
    }

    // Verifies that raw conversion output uses standalone unit names.
    @Test
    void demonstratesRawUnitConversion() {
        assertEquals("1.0 FEET = 12.0 INCHES" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthConversion(
                        1.0, LengthUnit.FEET, LengthUnit.INCHES)));
    }

    // Verifies that object conversion output shows the converted measurement.
    @Test
    void demonstratesLengthObjectConversion() {
        assertEquals("Converted measurement: 60.0 INCHES" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthConversion(
                        new Length(5.0, LengthUnit.FEET), LengthUnit.INCHES)));
    }

    // Verifies that addition output uses the explicitly requested unit.
    @Test
    void demonstratesAdditionInTargetUnit() {
        assertEquals("Addition result: 24.0 INCHES" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthAddition(
                        new Length(1.0, LengthUnit.FEET), new Length(12.0, LengthUnit.INCHES),
                        LengthUnit.INCHES)));
    }

    // Verifies that the main entry point prints five addition results.
    @Test
    void mainPrintsFiveAdditionResults() {
        String output = captureOutput(() -> QuantityMeasurementApp.main(new String[0]));
        assertEquals(5, output.lines().count());
        assertTrue(output.contains("Addition result: 2.0 FEET"));
    }

    // Captures standard output produced by the given action.
    private String captureOutput(Runnable action) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream capture = new PrintStream(output)) {
            System.setOut(capture);
            action.run();
        } finally {
            System.setOut(originalOut);
        }
        return output.toString();
    }
}
