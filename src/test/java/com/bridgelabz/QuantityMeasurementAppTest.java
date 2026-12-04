package com.bridgelabz;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests console demonstrations for the quantity measurement application.
 * Checks comparisons across the supported length units and main entry point.
 */
class QuantityMeasurementAppTest {

    // Verifies that equivalent yards and feet are reported as equal.
    @Test
    void demonstratesEquivalentYardsAndFeet() {
        assertEquals("Are both lengths equal? true" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthEquality(
                        new Length(1.0, Length.LengthUnit.YARDS),
                        new Length(3.0, Length.LengthUnit.FEET))));
    }

    // Verifies that unequal physical lengths are reported as unequal.
    @Test
    void demonstratesUnequalPhysicalLengths() {
        assertEquals("Are both lengths equal? false" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthEquality(
                        new Length(1.0, Length.LengthUnit.YARDS),
                        new Length(35.0, Length.LengthUnit.INCHES))));
    }

    // Verifies that equivalent centimeters and inches are reported as equal.
    @Test
    void demonstratesEquivalentCentimetersAndInches() {
        assertEquals("Are both lengths equal? true" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthEquality(
                        new Length(1.0, Length.LengthUnit.CENTIMETERS),
                        new Length(0.393701, Length.LengthUnit.INCHES))));
    }

    // Verifies that equivalent feet and inches are reported as equal.
    @Test
    void demonstratesEquivalentFeetAndInches() {
        assertEquals("Are both lengths equal? true" + System.lineSeparator(),
                captureOutput(() -> QuantityMeasurementApp.demonstrateLengthEquality(
                        new Length(1.0, Length.LengthUnit.FEET),
                        new Length(12.0, Length.LengthUnit.INCHES))));
    }

    // Verifies that the application entry point reports all sample comparisons.
    @Test
    void mainReportsFourEquivalentComparisons() {
        String expected = "Are both lengths equal? true" + System.lineSeparator()
                + "Are both lengths equal? true" + System.lineSeparator()
                + "Are both lengths equal? true" + System.lineSeparator()
                + "Are both lengths equal? true" + System.lineSeparator();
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
