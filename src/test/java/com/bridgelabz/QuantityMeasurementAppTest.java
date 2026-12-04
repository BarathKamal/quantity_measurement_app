package com.bridgelabz;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests the application's weight equality, conversion, and addition examples.
 * Checks demonstration results and output from the main entry point.
 */
class QuantityMeasurementAppTest {

    // Verifies that equivalent weights are reported as equal.
    @Test
    void demonstratesWeightEquality() {
        assertEquals(true, QuantityMeasurementApp.demonstrateWeightEquality(
                new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                new QuantityWeight(1000.0, WeightUnit.GRAM)));
    }

    // Verifies that the conversion demonstration returns kilograms.
    @Test
    void demonstratesWeightConversion() {
        assertEquals(new QuantityWeight(0.907184, WeightUnit.KILOGRAM),
                QuantityMeasurementApp.demonstrateWeightConversion(2.0, WeightUnit.POUND, WeightUnit.KILOGRAM));
    }

    // Verifies that the object conversion demonstration uses its target unit.
    @Test
    void demonstratesObjectWeightConversion() {
        QuantityWeight converted = QuantityMeasurementApp.demonstrateWeightConversion(
                new QuantityWeight(1.0, WeightUnit.KILOGRAM), WeightUnit.GRAM);
        assertEquals("1000.0 GRAM", converted.toString());
    }

    // Verifies that both weight addition demonstrations calculate the sum.
    @Test
    void demonstratesWeightAdditionWithBothTargetOptions() {
        QuantityWeight first = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight second = new QuantityWeight(1000.0, WeightUnit.GRAM);
        assertEquals("2.0 KILOGRAM", QuantityMeasurementApp.demonstrateWeightAddition(first, second).toString());
        assertEquals("2000.0 GRAM",
                QuantityMeasurementApp.demonstrateWeightAddition(first, second, WeightUnit.GRAM).toString());
    }

    // Verifies that the main entry point prints all four weight results.
    @Test
    void mainPrintsFourWeightResults() {
        String output = captureOutput(() -> QuantityMeasurementApp.main(new String[0]));
        assertEquals(4, output.lines().count());
        assertTrue(output.contains("Weight equality: true"));
        assertTrue(output.contains("Weight addition: 2.0 KILOGRAM"));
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
