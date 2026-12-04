package com.app.quantitymeasurement.entity;

import com.app.quantitymeasurement.unit.LengthUnit;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests entity constructors and persistence-row representation.
 * Covers successful results, errors, timestamps, and formatting.
 */
class QuantityMeasurementEntityTest {

    // Verifies that the no-argument constructor initializes default values.
    @Test
    void createsEmptyEntity() {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity();
        assertEquals(0.0, entity.thisValue, 0.0);
        assertNull(entity.operation);
    }

    // Verifies that the database row constructor preserves values and timestamps.
    @Test
    void reconstructsDatabaseRow() {
        LocalDateTime now = LocalDateTime.of(2025, 1, 1, 12, 0);
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity(
                1.0, "FEET", "LengthUnit", 12.0, "INCHES", "LengthUnit",
                "COMPARE", 0.0, null, null, "Equal", false, null, now, now);
        assertEquals("FEET", entity.thisUnit);
        assertEquals(12.0, entity.thatValue, 0.0);
        assertEquals(now, entity.createdAt);
    }

    // Verifies that the single-operation constructor stores a string result.
    @Test
    void storesStringResult() {
        QuantityModel<LengthUnit> operand = feet(1.0);
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity(
                operand, feet(12.0), "COMPARE", "Equal");
        assertEquals("Equal", entity.resultString);
        assertTrue(entity.toString().contains("= Equal"));
    }

    // Verifies that an arithmetic result model supplies result fields.
    @Test
    void storesQuantityModelResult() {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity(
                feet(1.0), feet(2.0), "ADD", feet(3.0));
        assertEquals(3.0, entity.resultValue, 0.0);
        assertEquals("FEET", entity.resultUnit);
        assertEquals("LengthUnit", entity.resultMeasurementType);
    }

    // Verifies that error entities display their stored error message.
    @Test
    void formatsOperationError() {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity(
                feet(1.0), null, "CONVERT", "invalid target", true);
        assertTrue(entity.isError);
        assertEquals("Error: invalid target", entity.toString());
    }

    // Creates a model for a length measurement in feet.
    private QuantityModel<LengthUnit> feet(double value) {
        return new QuantityModel<>(value, LengthUnit.FEET);
    }
}
