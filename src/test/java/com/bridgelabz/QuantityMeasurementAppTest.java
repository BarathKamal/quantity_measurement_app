package com.bridgelabz;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests the application's console demonstrations for length addition.
 * Checks sample sums and the result returned by the demonstration method.
 */
class QuantityMeasurementAppTest {

    // Verifies that adding two feet prints a three-foot result.
    @Test
    void demonstratesAdditionInFeet() {
        assertEquals("Addition result: 3.0 FEET" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthAddition(
                        new Length(1.0, Length.LengthUnit.FEET),
                        new Length(2.0, Length.LengthUnit.FEET))));
    }

    // Verifies that adding inches to feet returns and prints feet.
    @Test
    void demonstratesInchesAddedToFeet() {
        assertEquals("Addition result: 2.0 FEET" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthAddition(
                        new Length(1.0, Length.LengthUnit.FEET),
                        new Length(12.0, Length.LengthUnit.INCHES))));
    }

    // Verifies that adding feet to inches returns and prints inches.
    @Test
    void demonstratesFeetAddedToInches() {
        assertEquals("Addition result: 24.0 INCHES" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthAddition(
                        new Length(12.0, Length.LengthUnit.INCHES),
                        new Length(1.0, Length.LengthUnit.FEET))));
    }

    // Verifies that the demonstration returns the calculated Length result.
    @Test
    void returnsAdditionResult() {
        Length result = QuantityMeasurementApp.demonstrateLengthAddition(
                new Length(1.0, Length.LengthUnit.YARDS),
                new Length(3.0, Length.LengthUnit.FEET));
        assertEquals(new Length(2.0, Length.LengthUnit.YARDS), result);
    }

    // Verifies that the main entry point prints seven addition examples.
    @Test
    void mainPrintsSevenAdditionExamples() {
        String output = captureOutput(() -> QuantityMeasurementApp.main(new String[0]));
        assertEquals(7, output.lines().count());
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
