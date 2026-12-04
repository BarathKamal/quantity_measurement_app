package com.bridgelabz;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests the quantity service interface using its concrete implementation.
 * Covers the core operations exposed to controllers.
 */
class IQuantityMeasurementServiceTest {

    // Verifies that the service contract supports measurement comparison.
    @Test
    void comparesMeasurements() {
        assertTrue(service().compare(dto(1.0, "FEET"), dto(12.0, "INCHES")));
    }

    // Verifies that the service contract supports unit conversion.
    @Test
    void convertsMeasurements() {
        QuantityDTO result = service().convert(dto(1.0, "FEET"), dto(0.0, "INCHES"));
        assertEquals(12.0, result.getValue(), 0.0);
    }

    // Verifies that the service contract supports quantity addition.
    @Test
    void addsMeasurements() {
        QuantityDTO result = service().add(dto(1.0, "FEET"), dto(12.0, "INCHES"));
        assertEquals(2.0, result.getValue(), 0.0);
    }

    // Verifies that the service contract supports quantity subtraction.
    @Test
    void subtractsMeasurements() {
        QuantityDTO result = service().subtract(dto(2.0, "FEET"), dto(12.0, "INCHES"));
        assertEquals(1.0, result.getValue(), 0.0);
    }

    // Verifies that the service contract supports division into a ratio.
    @Test
    void dividesMeasurements() {
        assertEquals(2.0, service().divide(dto(2.0, "FEET"), dto(12.0, "INCHES")), 0.0);
    }

    // Creates an implementation of the service contract with a memory repository.
    private IQuantityMeasurementService service() {
        return new QuantityMeasurementServiceImpl(new InMemoryRepository());
    }

    // Creates a DTO representing a length measurement.
    private QuantityDTO dto(double value, String unit) {
        return new QuantityDTO(value, unit, "LengthUnit");
    }

    // Provides an in-memory repository for service contract operations.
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
