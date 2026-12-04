package com.bridgelabz;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests service operations and repository event recording.
 * Covers DTO conversion, arithmetic overloads, and error validation.
 */
class QuantityMeasurementServiceImplTest {

    // Verifies that comparison returns a result and records the operation.
    @Test
    void comparesAndRecordsMeasurements() {
        RecordingRepository repository = new RecordingRepository();
        QuantityMeasurementServiceImpl service = new QuantityMeasurementServiceImpl(repository);
        assertTrue(service.compare(dto(1.0, "FEET"), dto(12.0, "INCHES")));
        assertEquals("COMPARE", repository.last().operation);
        assertEquals("Equal", repository.last().resultString);
    }

    // Verifies that conversion returns a DTO using the target unit.
    @Test
    void convertsAndRecordsMeasurement() {
        RecordingRepository repository = new RecordingRepository();
        QuantityDTO result = new QuantityMeasurementServiceImpl(repository)
                .convert(dto(1.0, "FEET"), dto(0.0, "INCHES"));
        assertEquals(12.0, result.getValue(), 0.0);
        assertEquals("INCHES", result.getUnit());
        assertEquals("CONVERT", repository.last().operation);
    }

    // Verifies that addition returns the first unit by default.
    @Test
    void addsInFirstUnit() {
        QuantityDTO result = new QuantityMeasurementServiceImpl(new RecordingRepository())
                .add(dto(1.0, "FEET"), dto(12.0, "INCHES"));
        assertEquals(2.0, result.getValue(), 0.0);
        assertEquals("FEET", result.getUnit());
    }

    // Verifies that addition supports an explicit target unit.
    @Test
    void addsInRequestedUnit() {
        QuantityDTO result = new QuantityMeasurementServiceImpl(new RecordingRepository())
                .add(dto(1.0, "FEET"), dto(12.0, "INCHES"), dto(0.0, "INCHES"));
        assertEquals(24.0, result.getValue(), 0.0);
        assertEquals("INCHES", result.getUnit());
    }

    // Verifies that subtraction returns the first unit by default.
    @Test
    void subtractsInFirstUnit() {
        QuantityDTO result = new QuantityMeasurementServiceImpl(new RecordingRepository())
                .subtract(dto(2.0, "FEET"), dto(12.0, "INCHES"));
        assertEquals(1.0, result.getValue(), 0.0);
        assertEquals("FEET", result.getUnit());
    }

    // Verifies that subtraction supports an explicit target unit.
    @Test
    void subtractsInRequestedUnit() {
        QuantityDTO result = new QuantityMeasurementServiceImpl(new RecordingRepository())
                .subtract(dto(2.0, "FEET"), dto(12.0, "INCHES"), dto(0.0, "INCHES"));
        assertEquals(12.0, result.getValue(), 0.0);
        assertEquals("INCHES", result.getUnit());
    }

    // Verifies that division returns a ratio, records it, and rejects unknown categories.
    @Test
    void dividesAndValidatesMeasurementType() {
        RecordingRepository repository = new RecordingRepository();
        QuantityMeasurementServiceImpl service = new QuantityMeasurementServiceImpl(repository);
        assertEquals(2.0, service.divide(dto(2.0, "FEET"), dto(12.0, "INCHES")), 0.0);
        assertEquals("DIVIDE", repository.last().operation);
        assertThrows(IllegalArgumentException.class,
                () -> service.compare(new QuantityDTO(1.0, "UNKNOWN", "UnknownUnit"), dto(1.0, "FEET")));
    }

    // Creates a string-based DTO for a length measurement.
    private QuantityDTO dto(double value, String unit) {
        return new QuantityDTO(value, unit, "LengthUnit");
    }

    // Provides a repository that records entities in memory.
    private static class RecordingRepository implements IQuantityMeasurementRepository {
        private final List<QuantityMeasurementEntity> entities = new ArrayList<>();

        // Saves an entity in the in-memory list.
        @Override
        public void save(QuantityMeasurementEntity entity) {
            entities.add(entity);
        }

        // Returns a copy of all recorded entities.
        @Override
        public List<QuantityMeasurementEntity> getAllMeasurements() {
            return new ArrayList<>(entities);
        }

        // Returns the latest entity saved by the service.
        private QuantityMeasurementEntity last() {
            return entities.get(entities.size() - 1);
        }
    }
}
