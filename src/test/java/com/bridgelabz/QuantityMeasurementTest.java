package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class QuantityMeasurementTest {
    @Test
    void feetEqualityUsesTheMeasurementValue() {
        assertEquals(new QuantityMeasurementApp.Feet(3.5), new QuantityMeasurementApp.Feet(3.5));
        assertNotEquals(new QuantityMeasurementApp.Feet(3.5), new QuantityMeasurementApp.Feet(4.0));
    }

    @Test
    void inchesEqualityUsesTheMeasurementValue() {
        assertEquals(new QuantityMeasurementApp.Inches(12.0), new QuantityMeasurementApp.Inches(12.0));
        assertNotEquals(new QuantityMeasurementApp.Inches(12.0), new QuantityMeasurementApp.Inches(6.0));
    }
}
