package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/** Tests volume operations exposed by the quantity measurement application.
 * Covers equality, conversion, addition, and the main entry point.
 */
class QuantityMeasurementAppTest {

    // Verifies that equivalent litres and millilitres compare equal.
    @Test
    void demonstratesVolumeEquality() {
        assertEquals(true, QuantityMeasurementApp.demonstrateEquality(
                new Quantity<>(1.0, VolumeUnit.LITRE),
                new Quantity<>(1000.0, VolumeUnit.MILLILITRE)));
    }

    // Verifies that a litre and its gallon equivalent compare equal.
    @Test
    void demonstratesCrossUnitVolumeEquality() {
        assertEquals(true, QuantityMeasurementApp.demonstrateEquality(
                new Quantity<>(1.0, VolumeUnit.LITRE),
                new Quantity<>(0.264172, VolumeUnit.GALLON)));
    }

    // Verifies that volume conversion returns the requested unit.
    @Test
    void demonstratesVolumeConversion() {
        Quantity<VolumeUnit> converted = QuantityMeasurementApp.demonstrateConversion(
                new Quantity<>(1.0, VolumeUnit.LITRE), VolumeUnit.MILLILITRE);
        assertEquals(new Quantity<>(1000.0, VolumeUnit.MILLILITRE), converted);
    }

    // Verifies that volume addition defaults to the first operand's unit.
    @Test
    void demonstratesVolumeAddition() {
        Quantity<VolumeUnit> total = QuantityMeasurementApp.demonstrateAddition(
                new Quantity<>(1.0, VolumeUnit.LITRE),
                new Quantity<>(1000.0, VolumeUnit.MILLILITRE));
        assertEquals(new Quantity<>(2.0, VolumeUnit.LITRE), total);
    }

    // Verifies that volume addition can use gallons as its target unit.
    @Test
    void demonstratesAdditionInGallons() {
        Quantity<VolumeUnit> total = QuantityMeasurementApp.demonstrateAddition(
                new Quantity<>(1.0, VolumeUnit.LITRE),
                new Quantity<>(1000.0, VolumeUnit.MILLILITRE), VolumeUnit.GALLON);
        assertEquals(2.0 / 3.78541, total.getValue(), 0.00001);
    }

    // Verifies that the main entry point prints all five volume results.
    @Test
    void mainPrintsFiveVolumeResults() {
        String output = captureOutput(() -> QuantityMeasurementApp.main(new String[0]));
        assertEquals(5, output.lines().count());
        assertEquals(true, output.contains("Volume equality: true"));
        assertFalse(output.contains("Volume equality: false"));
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
