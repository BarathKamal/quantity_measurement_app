package com.app.quantitymeasurement.repository;

import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests the selectable in-memory measurement repository.
 * Covers singleton behavior, queries, snapshots, and cleanup.
 */
class QuantityMeasurementCacheRepositoryTest {
    private final QuantityMeasurementCacheRepository repository =
            QuantityMeasurementCacheRepository.getInstance();

    // Clears shared records before each cache repository case.
    @BeforeEach
    void clearRepository() {
        repository.deleteAll();
    }

    // Verifies that cache repository access returns a singleton.
    @Test
    void returnsSingletonInstance() {
        assertSame(repository, QuantityMeasurementCacheRepository.getInstance());
    }

    // Verifies that saved records are included in the total count.
    @Test
    void savesAndCountsEntities() {
        repository.save(entity("ADD", "LengthUnit"));
        assertEquals(1L, repository.getTotalCount());
    }

    // Verifies that query results are immutable snapshots.
    @Test
    void returnsImmutableSnapshot() {
        repository.save(entity("COMPARE", "LengthUnit"));
        assertThrows(UnsupportedOperationException.class,
                () -> repository.getAllMeasurements().clear());
    }

    // Verifies that operation queries match without case sensitivity.
    @Test
    void queriesByOperation() {
        repository.save(entity("SUBTRACT", "LengthUnit"));
        assertEquals(1, repository.findByOperation("subtract").size());
    }

    // Verifies that measurement type queries match saved operands.
    @Test
    void queriesByMeasurementType() {
        repository.save(entity("CONVERT", "WeightUnit"));
        assertEquals(1, repository.findByMeasurementType("weightunit").size());
    }

    // Creates an entity for cache repository cases.
    private QuantityMeasurementEntity entity(String operation, String type) {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity();
        entity.operation = operation;
        entity.thisMeasurementType = type;
        return entity;
    }
}
