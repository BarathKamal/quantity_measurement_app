package com.app.quantitymeasurement.repository;

import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests the repository interface through its cache implementation.
 * Covers persistence, filters, counts, and cleanup behavior.
 */
class IQuantityMeasurementRepositoryTest {
    private final IQuantityMeasurementRepository repository =
            QuantityMeasurementCacheRepository.getInstance();

    // Clears the shared cache before each repository contract case.
    @BeforeEach
    void clearRepository() {
        repository.deleteAll();
    }

    // Verifies that a saved entity can be retrieved.
    @Test
    void savesAndRetrievesMeasurement() {
        QuantityMeasurementEntity entity = entity("ADD", "LengthUnit", "LengthUnit");
        repository.save(entity);
        assertEquals(List.of(entity), repository.getAllMeasurements());
    }

    // Verifies that operation lookup ignores letter case.
    @Test
    void filtersByOperationCaseInsensitively() {
        repository.save(entity("COMPARE", "LengthUnit", "LengthUnit"));
        assertEquals(1, repository.findByOperation("compare").size());
    }

    // Verifies that type lookup finds either operand's category.
    @Test
    void filtersByEitherMeasurementType() {
        repository.save(entity("CONVERT", "LengthUnit", "WeightUnit"));
        assertEquals(1, repository.findByMeasurementType("weightunit").size());
    }

    // Verifies that the repository reports its saved measurement count.
    @Test
    void reportsTotalCount() {
        repository.save(entity("ADD", "LengthUnit", "LengthUnit"));
        repository.save(entity("SUBTRACT", "LengthUnit", "LengthUnit"));
        assertEquals(2L, repository.getTotalCount());
    }

    // Verifies that deleting all records empties the repository.
    @Test
    void deletesAllMeasurements() {
        repository.save(entity("ADD", "LengthUnit", "LengthUnit"));
        repository.deleteAll();
        assertTrue(repository.getAllMeasurements().isEmpty());
    }

    // Creates a small entity for repository contract cases.
    private QuantityMeasurementEntity entity(String operation, String firstType, String secondType) {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity();
        entity.operation = operation;
        entity.thisMeasurementType = firstType;
        entity.thatMeasurementType = secondType;
        return entity;
    }
}
