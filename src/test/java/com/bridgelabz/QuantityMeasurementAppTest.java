package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/** Tests equality behavior for feet and inches measurements.
 * Covers matching values, differing values, and null comparisons.
 */
class QuantityMeasurementAppTest {

    // Verifies that Feet instances with the same measurement are equal.
    @Test
    void feetWithEqualValuesAreEqual() {
        assertEquals(new QuantityMeasurementApp.Feet(3.5), new QuantityMeasurementApp.Feet(3.5));
    }

    // Verifies that Feet instances with different measurements are not equal.
    @Test
    void feetWithDifferentValuesAreNotEqual() {
        assertNotEquals(new QuantityMeasurementApp.Feet(3.5), new QuantityMeasurementApp.Feet(4.0));
    }

    // Verifies that Inches instances with the same measurement are equal.
    @Test
    void inchesWithEqualValuesAreEqual() {
        assertEquals(new QuantityMeasurementApp.Inches(12.0), new QuantityMeasurementApp.Inches(12.0));
    }

    // Verifies that Inches instances with different measurements are not equal.
    @Test
    void inchesWithDifferentValuesAreNotEqual() {
        assertNotEquals(new QuantityMeasurementApp.Inches(12.0), new QuantityMeasurementApp.Inches(6.0));
    }

    // Verifies that a Feet measurement is not equal to null.
    @Test
    void feetMeasurementIsNotEqualToNull() {
        assertNotEquals(null, new QuantityMeasurementApp.Feet(1.0));
    }

    // Verifies that an Inches measurement is not equal to null.
    @Test
    void inchesMeasurementIsNotEqualToNull() {
        assertNotEquals(null, new QuantityMeasurementApp.Inches(1.0));
    }

    // Verifies that Feet and Inches measurements are different types.
    @Test
    void feetAndInchesWithTheSameValueAreNotEqual() {
        assertNotEquals(new QuantityMeasurementApp.Feet(1.0), new QuantityMeasurementApp.Inches(1.0));
    }
}
