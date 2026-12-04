package com.bridgelabz;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests console output from the quantity measurement application.
 * Covers the length comparison demonstration and application entry point.
 */
class QuantityMeasurementAppTest {

    // Verifies that equivalent lengths are reported as equal.
    @Test
    void demonstratesEquivalentLengthsAsEqual() {
        assertEquals("Are both lengths equal? true" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthEquality(
                        new Length(1.0, Length.LengthUnit.FEET),
                        new Length(12.0, Length.LengthUnit.INCHES))));
    }

    // Verifies that different lengths are reported as unequal.
    @Test
    void demonstratesDifferentLengthsAsUnequal() {
        assertEquals("Are both lengths equal? false" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthEquality(
                        new Length(1.0, Length.LengthUnit.FEET),
                        new Length(13.0, Length.LengthUnit.INCHES))));
    }

    // Verifies that equal measurements in the same unit are reported as equal.
    @Test
    void demonstratesEqualMeasurementsInSameUnit() {
        assertEquals("Are both lengths equal? true" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthEquality(
                        new Length(5.0, Length.LengthUnit.INCHES),
                        new Length(5.0, Length.LengthUnit.INCHES))));
    }

    // Verifies that the application entry point reports equivalent lengths.
    @Test
    void mainReportsEquivalentFeetAndInches() {
        assertEquals("Are both lengths equal? true" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.main(new String[0])));
    }

    // Verifies that negative lengths are compared after unit conversion.
    @Test
    void demonstratesEquivalentNegativeLengthsAsEqual() {
        assertEquals("Are both lengths equal? true" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthEquality(
                        new Length(-1.0, Length.LengthUnit.FEET),
                        new Length(-12.0, Length.LengthUnit.INCHES))));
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
