package com.bridgelabz;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests controller forwarding to the service layer.
 * Covers comparison, conversion, arithmetic, and division calls.
 */
class QuantityMeasurementControllerTest {

    // Verifies that the controller forwards comparison requests.
    @Test
    void forwardsComparison() {
        assertTrue(controller().performComparison(dto(1.0, "FEET"), dto(12.0, "INCHES")));
    }

    // Verifies that the controller forwards conversion requests.
    @Test
    void forwardsConversion() {
        assertEquals(12.0, controller().performConversion(dto(1.0, "FEET"), dto(0.0, "INCHES")).getValue(), 0.0);
    }

    // Verifies that the controller forwards addition requests.
    @Test
    void forwardsAddition() {
        assertEquals(2.0, controller().performAddition(dto(1.0, "FEET"), dto(12.0, "INCHES")).getValue(), 0.0);
    }

    // Verifies that the controller forwards target-unit subtraction requests.
    @Test
    void forwardsTargetUnitSubtraction() {
        QuantityDTO result = controller().performSubtraction(
                dto(2.0, "FEET"), dto(12.0, "INCHES"), dto(0.0, "INCHES"));
        assertEquals(12.0, result.getValue(), 0.0);
        assertEquals("INCHES", result.getUnit());
    }

    // Verifies that the controller forwards division requests.
    @Test
    void forwardsDivision() {
        assertEquals(2.0, controller().performDivision(dto(2.0, "FEET"), dto(12.0, "INCHES")), 0.0);
    }

    // Creates a controller backed by an isolated service and repository.
    private QuantityMeasurementController controller() {
        return new QuantityMeasurementController(
                new QuantityMeasurementServiceImpl(new InMemoryRepository()));
    }

    // Creates a DTO representing a length measurement.
    private QuantityDTO dto(double value, String unit) {
        return new QuantityDTO(value, unit, "LengthUnit");
    }

    // Provides an in-memory repository for controller tests.
    private static class InMemoryRepository implements IQuantityMeasurementRepository {
        private final List<QuantityMeasurementEntity> entities = new ArrayList<>();

        // Saves an entity in memory.
        @Override
        public void save(QuantityMeasurementEntity entity) {
            entities.add(entity);
        }

        // Returns a copy of the in-memory records.
        @Override
        public List<QuantityMeasurementEntity> getAllMeasurements() {
            return new ArrayList<>(entities);
        }
    }
}
