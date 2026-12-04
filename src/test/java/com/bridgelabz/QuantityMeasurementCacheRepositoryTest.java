package com.bridgelabz;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

/** Tests cache repository access and snapshot behavior.
 * Avoids saving entities so persisted application data is not changed.
 */
class QuantityMeasurementCacheRepositoryTest {

    // Verifies that repository access returns its singleton instance.
    @Test
    void returnsSingletonRepository() {
        assertSame(QuantityMeasurementCacheRepository.getInstance(),
                QuantityMeasurementCacheRepository.getInstance());
    }

    // Verifies that the repository exposes its serialized file name.
    @Test
    void exposesSerializedFilename() {
        assertEquals("quantity_measurement_repo.ser", QuantityMeasurementCacheRepository.FILE_NAME);
    }

    // Verifies that the repository returns a non-null measurement list.
    @Test
    void returnsMeasurementList() {
        assertNotNull(QuantityMeasurementCacheRepository.getInstance().getAllMeasurements());
    }

    // Verifies that repeated reads return distinct list snapshots.
    @Test
    void returnsDistinctSnapshots() {
        List<QuantityMeasurementEntity> first = QuantityMeasurementCacheRepository.getInstance().getAllMeasurements();
        List<QuantityMeasurementEntity> second = QuantityMeasurementCacheRepository.getInstance().getAllMeasurements();
        assertNotSame(first, second);
    }

    // Verifies that clearing a snapshot leaves cached records unchanged.
    @Test
    void snapshotMutationDoesNotChangeStoredMeasurements() {
        QuantityMeasurementCacheRepository repository = QuantityMeasurementCacheRepository.getInstance();
        int sizeBefore = repository.getAllMeasurements().size();
        repository.getAllMeasurements().clear();
        assertEquals(sizeBefore, repository.getAllMeasurements().size());
    }
}
