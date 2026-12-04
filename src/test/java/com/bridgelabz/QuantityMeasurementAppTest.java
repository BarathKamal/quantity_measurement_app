package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests the application's generic subtraction and division demonstrations.
 * Covers implicit and explicit units plus the console entry point.
 */
class QuantityMeasurementAppTest {

    // Verifies that the subtraction demonstration keeps the first unit.
    @Test
    void demonstratesSubtractionInFirstUnit() {
        Quantity<LengthUnit> difference = QuantityMeasurementApp.demonstrateSubtraction(
                new Quantity<>(2.0, LengthUnit.FEET), new Quantity<>(12.0, LengthUnit.INCHES));
        assertEquals(new Quantity<>(1.0, LengthUnit.FEET), difference);
    }

    // Verifies that the subtraction demonstration accepts a target unit.
    @Test
    void demonstratesSubtractionInTargetUnit() {
        Quantity<LengthUnit> difference = QuantityMeasurementApp.demonstrateSubtraction(
                new Quantity<>(10.0, LengthUnit.FEET), new Quantity<>(6.0, LengthUnit.INCHES),
                LengthUnit.INCHES);
        assertEquals(new Quantity<>(114.0, LengthUnit.INCHES), difference);
    }

    // Verifies that the division demonstration returns a dimensionless ratio.
    @Test
    void demonstratesQuantityDivision() {
        assertEquals(5.0, QuantityMeasurementApp.demonstrateDivision(
                new Quantity<>(10.0, LengthUnit.FEET), new Quantity<>(2.0, LengthUnit.FEET)), 0.0);
    }

    // Verifies that division handles different units in one category.
    @Test
    void demonstratesCrossUnitDivision() {
        assertEquals(2.0, QuantityMeasurementApp.demonstrateDivision(
                new Quantity<>(2.0, LengthUnit.FEET), new Quantity<>(12.0, LengthUnit.INCHES)), 0.0);
    }

    // Verifies that the main entry point prints five subtractions and four ratios.
    @Test
    void mainPrintsAllArithmeticExamples() {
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
