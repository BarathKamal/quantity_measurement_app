package com.bridgelabz;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests the console conversion examples in the quantity application.
 * Covers both conversion overloads and the main entry point output.
 */
class QuantityMeasurementAppTest {

    // Verifies that the static conversion example prints feet as inches.
    @Test
    void demonstratesFeetToInchesConversion() {
        assertEquals("1.0 FEET = 12.0 INCHES" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthConversion(
                        1.0, Length.LengthUnit.FEET, Length.LengthUnit.INCHES)));
    }

    // Verifies that the object conversion example prints the converted value.
    @Test
    void demonstratesLengthObjectConversion() {
        assertEquals("Converted measurement: 60.0 INCHES" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthConversion(
                        new Length(5.0, Length.LengthUnit.FEET), Length.LengthUnit.INCHES)));
    }

    // Verifies that the static conversion example supports yards and feet.
    @Test
    void demonstratesYardsToFeetConversion() {
        assertEquals("3.0 YARDS = 9.0 FEET" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthConversion(
                        3.0, Length.LengthUnit.YARDS, Length.LengthUnit.FEET)));
    }

    // Verifies that the static conversion example supports centimeters and inches.
    @Test
    void demonstratesCentimetersToInchesConversion() {
        assertEquals("1.0 CENTIMETERS = 0.393701 INCHES" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthConversion(
                        1.0, Length.LengthUnit.CENTIMETERS, Length.LengthUnit.INCHES)));
    }

    // Verifies that the application entry point prints all five conversion examples.
    @Test
    void mainPrintsAllConversionExamples() {
        String newline = System.lineSeparator();
        String expected = "1.0 FEET = 12.0 INCHES" + newline
                + "3.0 YARDS = 9.0 FEET" + newline
                + "36.0 INCHES = 1.0 YARDS" + newline
                + "1.0 CENTIMETERS = 0.393701 INCHES" + newline
                + "Converted measurement: 60.0 INCHES" + newline;
        assertEquals(expected, captureOutput(() -> QuantityMeasurementApp.main(new String[0])));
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
