package com.app.quantitymeasurement.entity;

import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

/** Verifies fields and lifecycle timestamps on persisted operations.
 * Covers entity accessors and the JPA creation callback.
 */
class QuantityMeasurementEntityTest {
    // Stores and reads the first operand value
    @Test void storesFirstValue() { QuantityMeasurementEntity entity = new QuantityMeasurementEntity(); entity.setThisValue(3); assertEquals(3.0, entity.getThisValue()); }
    // Stores and reads the operation name
    @Test void storesOperation() { QuantityMeasurementEntity entity = new QuantityMeasurementEntity(); entity.setOperation("ADD"); assertEquals("ADD", entity.getOperation()); }
    // Stores an error state and message
    @Test void storesErrorDetails() { QuantityMeasurementEntity entity = new QuantityMeasurementEntity(); entity.setError(true); entity.setErrorMessage("invalid"); assertTrue(entity.isError()); assertEquals("invalid", entity.getErrorMessage()); }
    // Stores the result and result unit
    @Test void storesResultDetails() { QuantityMeasurementEntity entity = new QuantityMeasurementEntity(); entity.setResultValue(2.0); entity.setResultUnit("FEET"); assertEquals(2.0, entity.getResultValue()); assertEquals("FEET", entity.getResultUnit()); }
    // Initializes creation and update timestamps on persist callback
    @Test void initializesTimestampsOnCreate() throws Exception { QuantityMeasurementEntity entity = new QuantityMeasurementEntity(); var callback = QuantityMeasurementEntity.class.getDeclaredMethod("onCreate"); callback.setAccessible(true); callback.invoke(entity); assertNotNull(entity.getCreatedAt()); assertEquals(entity.getCreatedAt(), entity.getUpdatedAt()); }
}
