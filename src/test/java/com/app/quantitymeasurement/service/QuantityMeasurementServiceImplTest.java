package com.app.quantitymeasurement.service;

import com.app.quantitymeasurement.entity.QuantityDTO;
import com.app.quantitymeasurement.repository.QuantityMeasurementCacheRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests service arithmetic and measurement history handling.
 * Covers DTO mapping, result units, filtering, and validation.
 */
class QuantityMeasurementServiceImplTest {
    private final QuantityMeasurementServiceImpl service = new QuantityMeasurementServiceImpl(
            QuantityMeasurementCacheRepository.getInstance());

    // Clears shared cache history before each service case.
    @BeforeEach
    void clearHistory() {
        service.deleteAllMeasurements();
    }

    // Verifies that comparison saves a result in measurement history.
    @Test
    void comparesAndRecordsMeasurements() {
        assertTrue(service.compare(dto(1.0, "FEET"), dto(12.0, "INCHES")));
        assertEquals("Equal", service.getAllMeasurements().get(0).resultString);
    }

    // Verifies that conversion returns and records the target unit.
    @Test
    void convertsAndRecordsMeasurement() {
        QuantityDTO result = service.convert(dto(1.0, "FEET"), dto(0.0, "INCHES"));
        assertEquals(12.0, result.getValue(), 0.0);
        assertEquals("INCHES", result.getUnit());
        assertEquals("CONVERT", service.getAllMeasurements().get(0).operation);
    }

    // Verifies default and target-unit addition results.
    @Test
    void addsWithDefaultAndTargetUnits() {
        QuantityDTO defaultResult = service.add(dto(1.0, "FEET"), dto(12.0, "INCHES"));
        QuantityDTO targetResult = service.add(dto(1.0, "FEET"), dto(12.0, "INCHES"), dto(0.0, "INCHES"));
        assertEquals(2.0, defaultResult.getValue(), 0.0);
        assertEquals("FEET", defaultResult.getUnit());
        assertEquals(24.0, targetResult.getValue(), 0.0);
        assertEquals("INCHES", targetResult.getUnit());
    }

    // Verifies default and target-unit subtraction results.
    @Test
    void subtractsWithDefaultAndTargetUnits() {
        QuantityDTO defaultResult = service.subtract(dto(2.0, "FEET"), dto(12.0, "INCHES"));
        QuantityDTO targetResult = service.subtract(dto(2.0, "FEET"), dto(12.0, "INCHES"), dto(0.0, "INCHES"));
        assertEquals(1.0, defaultResult.getValue(), 0.0);
        assertEquals(12.0, targetResult.getValue(), 0.0);
    }

    // Verifies division returns a ratio and writes a history record.
    @Test
    void dividesAndRecordsResult() {
        assertEquals(2.0, service.divide(dto(2.0, "FEET"), dto(12.0, "INCHES")), 0.0);
        assertEquals("DIVIDE", service.getAllMeasurements().get(0).operation);
    }

    // Verifies that history can be filtered by operation and measurement type.
    @Test
    void filtersHistory() {
        service.compare(dto(1.0, "FEET"), dto(12.0, "INCHES"));
        service.divide(dto(2.0, "FEET"), dto(1.0, "FEET"));
        assertEquals(1, service.getMeasurementsByOperation("compare").size());
        assertEquals(2, service.getMeasurementsByType("LengthUnit").size());
    }

    // Verifies that invalid DTOs fail and history can be cleared.
    @Test
    void rejectsInvalidDtoAndClearsHistory() {
        assertThrows(IllegalArgumentException.class,
                () -> service.compare(new QuantityDTO(1.0, "BAD", "UnknownUnit"), dto(1.0, "FEET")));
        service.compare(dto(1.0, "FEET"), dto(12.0, "INCHES"));
        service.deleteAllMeasurements();
        assertEquals(0L, service.getTotalCount());
    }

    // Creates a DTO representing a length quantity.
    private QuantityDTO dto(double value, String unit) {
        return new QuantityDTO(value, unit, "LengthUnit");
    }
}
