package com.app.quantitymeasurement.entity;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

/** Verifies conversion of persisted operations to API responses.
 * Covers mapped fields, normalized operation names, and timestamps.
 */
class QuantityMeasurementDTOTest {
    // Copies operation values from a persisted entity
    @Test void mapsEntityFields() { QuantityMeasurementEntity entity = new QuantityMeasurementEntity(); entity.setId(7L); entity.setThisValue(2); entity.setThisUnit("FEET"); entity.setOperation("ADD"); entity.setResultValue(3.0); QuantityMeasurementDTO dto = QuantityMeasurementDTO.fromEntity(entity); assertEquals(7L, dto.getId()); assertEquals(2.0, dto.getThisValue()); assertEquals(3.0, dto.getResultValue()); }
    // Normalizes operation names to lowercase
    @Test void normalizesOperation() { QuantityMeasurementEntity entity = new QuantityMeasurementEntity(); entity.setOperation("SUBTRACT"); assertEquals("subtract", QuantityMeasurementDTO.fromEntity(entity).getOperation()); }
    // Preserves a null operation
    @Test void preservesNullOperation() { assertNull(QuantityMeasurementDTO.fromEntity(new QuantityMeasurementEntity()).getOperation()); }
    // Copies error fields from the entity
    @Test void mapsErrorDetails() { QuantityMeasurementEntity entity = new QuantityMeasurementEntity(); entity.setError(true); entity.setErrorMessage("invalid"); QuantityMeasurementDTO dto = QuantityMeasurementDTO.fromEntity(entity); assertTrue(dto.isError()); assertEquals("invalid", dto.getErrorMessage()); }
    // Copies the creation timestamp and result text
    @Test void mapsTimestampAndText() { QuantityMeasurementEntity entity = new QuantityMeasurementEntity(); LocalDateTime time = LocalDateTime.now(); entity.setCreatedAt(time); entity.setResultString("true"); QuantityMeasurementDTO dto = QuantityMeasurementDTO.fromEntity(entity); assertEquals(time, dto.getCreatedAt()); assertEquals("true", dto.getResultString()); }
}
