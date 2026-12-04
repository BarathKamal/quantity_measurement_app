package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests the application's centralized arithmetic demonstrations.
 * Covers wrapper results and the console entry point output.
 */
class QuantityMeasurementAppTest {

    // Verifies that the addition demonstration returns the expected quantity.
    @Test
    void demonstratesAddition() {
        Quantity<LengthUnit> total = QuantityMeasurementApp.demonstrateAddition(
                new Quantity<>(1.0, LengthUnit.FEET), new Quantity<>(12.0, LengthUnit.INCHES));
        assertEquals(new Quantity<>(2.0, LengthUnit.FEET), total);
    }

    // Verifies that the subtraction demonstration returns the expected quantity.
    @Test
    void demonstratesSubtraction() {
        Quantity<LengthUnit> difference = QuantityMeasurementApp.demonstrateSubtraction(
                new Quantity<>(2.0, LengthUnit.FEET), new Quantity<>(12.0, LengthUnit.INCHES));
        assertEquals(new Quantity<>(1.0, LengthUnit.FEET), difference);
    }

    // Verifies that subtraction can return a result in a specified unit.
    @Test
    void demonstratesSubtractionInTargetUnit() {
        Quantity<LengthUnit> difference = QuantityMeasurementApp.demonstrateSubtraction(
                new Quantity<>(2.0, LengthUnit.FEET), new Quantity<>(12.0, LengthUnit.INCHES),
                LengthUnit.INCHES);
        assertEquals(new Quantity<>(12.0, LengthUnit.INCHES), difference);
    }

    // Verifies that the division demonstration returns a ratio.
    @Test
    void demonstratesDivision() {
        assertEquals(2.0, QuantityMeasurementApp.demonstrateDivision(
                new Quantity<>(2.0, LengthUnit.FEET), new Quantity<>(12.0, LengthUnit.INCHES)), 0.0);
    }

    // Verifies that the main entry point prints all nine arithmetic examples.
    @Test
    void mainPrintsNineArithmeticExamples() {
        String output = captureOutput(() -> QuantityMeasurementApp.main(new String[0]));
        assertEquals(9, output.lines().count());
        assertEquals(true, output.contains("Negative subtraction: Quantity(-5.0, FEET)"));
        assertEquals(true, output.contains("Cross-unit division: 2.0"));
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
