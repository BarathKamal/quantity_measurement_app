package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests measurement entity construction, equality, and display formatting.
 * Covers successful operations and stored error details.
 */
class QuantityMeasurementEntityTest {

    // Verifies that a string result is stored and displayed.
    @Test
    void storesStringResult() {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity(
                feet(1.0), feet(2.0), "COMPARE", "Equal");
        assertEquals("Equal", entity.resultString);
        assertEquals("COMPARE: 1.0 FEET and 2.0 FEET = Equal", entity.toString());
    }

    // Verifies that a model result stores value, unit, and category.
    @Test
    void storesQuantityModelResult() {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity(
                feet(1.0), feet(2.0), "ADD", feet(3.0));
        assertEquals(3.0, entity.resultValue, 0.0);
        assertEquals("FEET", entity.resultUnit);
        assertEquals("LengthUnit", entity.resultMeasurementType);
    }

    // Verifies that a numeric result is stored for dimensionless operations.
    @Test
    void storesNumericResult() {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity(
                feet(2.0), feet(1.0), "DIVIDE", 2.0);
        assertEquals(2.0, entity.resultValue, 0.0);
        assertTrue(entity.toString().contains("DIVIDE: 2.0 FEET and 1.0 FEET = 2.0"));
    }

    // Verifies that an error result sets the error state and display text.
    @Test
    void storesOperationError() {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity(
                feet(1.0), null, "CONVERT", "invalid unit", true);
        assertTrue(entity.isError);
        assertEquals("Error: invalid unit", entity.toString());
    }

    // Verifies that equivalent entity records compare equal.
    @Test
    void comparesEntityFieldsForEquality() {
        QuantityMeasurementEntity first = new QuantityMeasurementEntity(
                feet(1.0), feet(2.0), "COMPARE", "Equal");
        QuantityMeasurementEntity second = new QuantityMeasurementEntity(
                feet(1.0), feet(2.0), "COMPARE", "Equal");
        assertEquals(first, second);
    }

    // Creates a model for a length measurement in feet.
    private QuantityModel<LengthUnit> feet(double value) {
        return new QuantityModel<>(value, LengthUnit.FEET);
    }
}
