package com.app.quantitymeasurement.controller;

import com.app.quantitymeasurement.entity.QuantityDTO;
import com.app.quantitymeasurement.repository.QuantityMeasurementCacheRepository;
import com.app.quantitymeasurement.service.QuantityMeasurementServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests controller forwarding to the service layer.
 * Covers comparison, conversion, arithmetic, and division requests.
 */
class QuantityMeasurementControllerTest {
    private final QuantityMeasurementCacheRepository repository =
            QuantityMeasurementCacheRepository.getInstance();
    private QuantityMeasurementController controller;

    // Creates a fresh service-backed controller before each request case.
    @BeforeEach
    void setUp() {
        repository.deleteAll();
        controller = new QuantityMeasurementController(
                new QuantityMeasurementServiceImpl(repository));
    }

    // Verifies that the controller forwards comparison requests.
    @Test
    void forwardsComparison() {
        assertTrue(controller.performComparison(dto(1.0, "FEET"), dto(12.0, "INCHES")));
    }

    // Verifies that the controller forwards conversion requests.
    @Test
    void forwardsConversion() {
        QuantityDTO result = controller.performConversion(dto(1.0, "FEET"), dto(0.0, "INCHES"));
        assertEquals(12.0, result.getValue(), 0.0);
        assertEquals("INCHES", result.getUnit());
    }

    // Verifies that the controller forwards default addition requests.
    @Test
    void forwardsAddition() {
        assertEquals(2.0,
                controller.performAddition(dto(1.0, "FEET"), dto(12.0, "INCHES")).getValue(), 0.0);
    }

    // Verifies that the controller forwards target-unit subtraction requests.
    @Test
    void forwardsSubtractionWithTargetUnit() {
        QuantityDTO result = controller.performSubtraction(
                dto(2.0, "FEET"), dto(12.0, "INCHES"), dto(0.0, "INCHES"));
        assertEquals(12.0, result.getValue(), 0.0);
    }

    // Verifies that the controller forwards division requests.
    @Test
    void forwardsDivision() {
        assertEquals(2.0,
                controller.performDivision(dto(2.0, "FEET"), dto(12.0, "INCHES")), 0.0);
    }

    // Creates a DTO representing a length measurement.
    private QuantityDTO dto(double value, String unit) {
        return new QuantityDTO(value, unit, "LengthUnit");
    }
}
