package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class QuantityMeasurementAppTest {
    @Test
    void feetWithEqualValuesAreEqual() {
        assertEquals(new QuantityMeasurementApp.Feet(1.0), new QuantityMeasurementApp.Feet(1.0));
    }

    @Test
    void feetWithDifferentValuesAreNotEqual() {
        assertNotEquals(new QuantityMeasurementApp.Feet(1.0), new QuantityMeasurementApp.Feet(2.0));
    }
}
