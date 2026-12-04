package com.bridgelabz;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests console examples for addition with selected result units.
 * Checks output values and the application's main entry point.
 */
class QuantityMeasurementAppTest {

    // Verifies that addition can be printed in feet.
    @Test
    void demonstratesAdditionInFeet() {
        assertEquals("Addition result: 2.0 FEET" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthAddition(
                        new Length(1.0, Length.LengthUnit.FEET),
                        new Length(12.0, Length.LengthUnit.INCHES), Length.LengthUnit.FEET)));
    }

    // Verifies that addition can be printed in inches.
    @Test
    void demonstratesAdditionInInches() {
        assertEquals("Addition result: 24.0 INCHES" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthAddition(
                        new Length(1.0, Length.LengthUnit.FEET),
                        new Length(12.0, Length.LengthUnit.INCHES), Length.LengthUnit.INCHES)));
    }

    // Verifies that addition can be printed in yards.
    @Test
    void demonstratesAdditionInYards() {
        assertEquals("Addition result: 0.6666666666666666 YARDS" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthAddition(
                        new Length(1.0, Length.LengthUnit.FEET),
                        new Length(12.0, Length.LengthUnit.INCHES), Length.LengthUnit.YARDS)));
    }

    // Verifies that the demonstration returns a result in the requested unit.
    @Test
    void returnsAdditionInRequestedUnit() {
        Length result = QuantityMeasurementApp.demonstrateLengthAddition(
                new Length(1.0, Length.LengthUnit.YARDS),
                new Length(3.0, Length.LengthUnit.FEET), Length.LengthUnit.INCHES);
        assertEquals("72.0 INCHES", result.toString());
    }

    // Verifies that the main entry point prints five target-unit results.
    @Test
    void mainPrintsFiveTargetUnitResults() {
        String output = captureOutput(() -> QuantityMeasurementApp.main(new String[0]));
        assertEquals(5, output.lines().count());
        assertTrue(output.contains("Addition result: 2.0 FEET"));
        assertTrue(output.contains("Addition result: 24.0 INCHES"));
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
