package com.bridgelabz;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

/** Tests the repository storage contract with a small in-memory implementation.
 * Covers saved records, ordering, and snapshot isolation.
 */
class IQuantityMeasurementRepositoryTest {

    // Verifies that a new repository has no saved records.
    @Test
    void startsWithNoMeasurements() {
        assertEquals(0, new InMemoryRepository().getAllMeasurements().size());
    }

    // Verifies that the repository returns the saved entity.
    @Test
    void returnsSavedEntity() {
        InMemoryRepository repository = new InMemoryRepository();
        QuantityMeasurementEntity entity = entity("ADD");
        repository.save(entity);
        assertSame(entity, repository.getAllMeasurements().get(0));
    }

    // Verifies that multiple entities are retained in insertion order.
    @Test
    void preservesInsertionOrder() {
        InMemoryRepository repository = new InMemoryRepository();
        QuantityMeasurementEntity first = entity("ADD");
        QuantityMeasurementEntity second = entity("SUBTRACT");
        repository.save(first);
        repository.save(second);
        assertSame(first, repository.getAllMeasurements().get(0));
        assertSame(second, repository.getAllMeasurements().get(1));
    }

    // Verifies that each call returns a separate list snapshot.
    @Test
    void returnsIndependentSnapshots() {
        InMemoryRepository repository = new InMemoryRepository();
        assertNotSame(repository.getAllMeasurements(), repository.getAllMeasurements());
    }

    // Verifies that modifying a snapshot does not alter stored records.
    @Test
    void snapshotChangesDoNotChangeRepository() {
        InMemoryRepository repository = new InMemoryRepository();
        repository.save(entity("COMPARE"));
        repository.getAllMeasurements().clear();
        assertEquals(1, repository.getAllMeasurements().size());
    }

    // Creates an entity representing a simple quantity operation.
    private QuantityMeasurementEntity entity(String operation) {
        QuantityModel<LengthUnit> operand = new QuantityModel<>(1.0, LengthUnit.FEET);
        return new QuantityMeasurementEntity(operand, null, operation, 1.0);
    }

    // Provides an isolated repository implementation for contract tests.
    private static class InMemoryRepository implements IQuantityMeasurementRepository {
        private final List<QuantityMeasurementEntity> entities = new ArrayList<>();

        // Saves an entity in the in-memory list.
        @Override
        public void save(QuantityMeasurementEntity entity) {
            entities.add(entity);
        }

        // Returns a copy of the in-memory list.
        @Override
        public List<QuantityMeasurementEntity> getAllMeasurements() {
            return new ArrayList<>(entities);
        }
    }
}
