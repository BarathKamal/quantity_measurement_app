package com.app.quantitymeasurement.service;

import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Method;
import org.junit.jupiter.api.Test;

/** Verifies the quantity service contract.
 * Covers the operations and history methods exposed to callers.
 */
class IQuantityMeasurementServiceTest {
    // Exposes the add operation
    @Test void declaresAdd() throws Exception { assertNotNull(IQuantityMeasurementService.class.getMethod("add", com.app.quantitymeasurement.entity.QuantityInputDTO.class)); }
    // Exposes the conversion operation
    @Test void declaresConvert() throws Exception { assertNotNull(IQuantityMeasurementService.class.getMethod("convert", com.app.quantitymeasurement.entity.QuantityInputDTO.class)); }
    // Exposes history retrieval
    @Test void declaresHistory() throws Exception { assertNotNull(IQuantityMeasurementService.class.getMethod("getAllMeasurements")); }
    // Exposes filtered history retrieval
    @Test void declaresOperationHistory() throws Exception { assertNotNull(IQuantityMeasurementService.class.getMethod("getMeasurementsByOperation", String.class)); }
    // Exposes operation count and history deletion
    @Test void declaresCountAndDelete() throws Exception { Method count = IQuantityMeasurementService.class.getMethod("getCountByOperation", String.class); Method delete = IQuantityMeasurementService.class.getMethod("deleteAllMeasurements"); assertEquals(long.class, count.getReturnType()); assertEquals(void.class, delete.getReturnType()); }
}
