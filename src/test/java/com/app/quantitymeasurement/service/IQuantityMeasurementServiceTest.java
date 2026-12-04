package com.app.quantitymeasurement.service;

import com.app.quantitymeasurement.entity.QuantityDTO;
import com.app.quantitymeasurement.repository.QuantityMeasurementCacheRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests the service interface through its production implementation.
 * Covers comparison, conversion, arithmetic, and dimensionless division.
 */
class IQuantityMeasurementServiceTest {
    private final IQuantityMeasurementService service = new QuantityMeasurementServiceImpl(
            QuantityMeasurementCacheRepository.getInstance());

    // Clears cached history before each service contract case.
    @BeforeEach
    void clearHistory() {
        service.deleteAllMeasurements();
    }

    // Verifies that equivalent quantities compare as equal.
    @Test
    void comparesEquivalentMeasurements() {
        assertTrue(service.compare(dto(1.0, "FEET"), dto(12.0, "INCHES")));
    }

    // Verifies that the service converts a quantity into its requested unit.
    @Test
    void convertsMeasurement() {
        QuantityDTO converted = service.convert(dto(1.0, "FEET"), dto(0.0, "INCHES"));
        assertEquals(12.0, converted.getValue(), 0.0);
        assertEquals("INCHES", converted.getUnit());
    }

    // Verifies that service addition returns the first operand's unit.
    @Test
    void addsMeasurements() {
        QuantityDTO result = service.add(dto(1.0, "FEET"), dto(12.0, "INCHES"));
        assertEquals(2.0, result.getValue(), 0.0);
        assertEquals("FEET", result.getUnit());
    }

    // Verifies that service subtraction works across units.
    @Test
    void subtractsMeasurements() {
        QuantityDTO result = service.subtract(dto(2.0, "FEET"), dto(12.0, "INCHES"));
        assertEquals(1.0, result.getValue(), 0.0);
    }

    // Verifies that service division returns a dimensionless ratio.
    @Test
    void dividesMeasurements() {
        assertEquals(2.0, service.divide(dto(2.0, "FEET"), dto(12.0, "INCHES")), 0.0);
    }

    // Creates a DTO representing a length quantity.
    private QuantityDTO dto(double value, String unit) {
        return new QuantityDTO(value, unit, "LengthUnit");
    }
}
