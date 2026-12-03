package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/** Tests equality behavior for the Feet measurement value object.
 * Covers matching, differing, and boundary comparison cases.
 */
class QuantityMeasurementAppTest {

    // Verifies that Feet instances with the same value are equal.
    @Test
    void feetWithEqualValuesAreEqual() {
        assertEquals(new QuantityMeasurementApp.Feet(1.0), new QuantityMeasurementApp.Feet(1.0));
    }

    // Verifies that Feet instances with different values are not equal.
    @Test
    void feetWithDifferentValuesAreNotEqual() {
        assertNotEquals(new QuantityMeasurementApp.Feet(1.0), new QuantityMeasurementApp.Feet(2.0));
    }

    // Verifies that a Feet instance is equal to itself.
    @Test
    void feetInstanceIsEqualToItself() {
        QuantityMeasurementApp.Feet feet = new QuantityMeasurementApp.Feet(3.5);
        assertEquals(feet, feet);
    }

    // Verifies that a Feet instance is not equal to null.
    @Test
    void feetIsNotEqualToNull() {
        assertNotEquals(null, new QuantityMeasurementApp.Feet(1.0));
    }

    // Verifies that equal negative measurements compare as equal.
    @Test
    void equalNegativeFeetValuesAreEqual() {
        assertEquals(new QuantityMeasurementApp.Feet(-4.25), new QuantityMeasurementApp.Feet(-4.25));
    }

    // Verifies that positive and negative zero are treated as different values.
    @Test
    void positiveAndNegativeZeroFeetAreNotEqual() {
        assertNotEquals(new QuantityMeasurementApp.Feet(0.0), new QuantityMeasurementApp.Feet(-0.0));
    }
}
