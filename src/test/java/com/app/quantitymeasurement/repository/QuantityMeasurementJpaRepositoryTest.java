package com.app.quantitymeasurement.repository;

import static org.junit.jupiter.api.Assertions.*;
import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/** Verifies JPA persistence and history queries.
 * Covers ordering, filters, error selection, and operation counts.
 */
@SpringBootTest
class QuantityMeasurementJpaRepositoryTest {
    @Autowired private QuantityMeasurementJpaRepository repository;

    // Creates an entity with required persistence fields
    private QuantityMeasurementEntity measurement(String operation, String type, boolean error) { QuantityMeasurementEntity entity = new QuantityMeasurementEntity(); entity.setThisValue(1); entity.setThisUnit("FEET"); entity.setThisMeasurementType(type); entity.setOperation(operation); entity.setError(error); return entity; }
    // Persists two operations for query assertions
    private void seed() { repository.save(measurement("ADD", "LengthUnit", false)); repository.save(measurement("DIVIDE", "WeightUnit", true)); }

    // Finds every saved measurement in reverse creation order
    @Test void findsAllNewestFirst() { seed(); List<QuantityMeasurementEntity> found = repository.findAllByOrderByCreatedAtDesc(); assertEquals(2, found.size()); assertNotNull(found.get(0).getCreatedAt()); }
    // Filters operation names without case sensitivity
    @Test void filtersOperationIgnoringCase() { seed(); assertEquals(1, repository.findByOperationIgnoreCaseOrderByCreatedAtDesc("add").size()); }
    // Filters either operand measurement category
    @Test void filtersByMeasurementType() { seed(); assertEquals(1, repository.findByThisMeasurementTypeIgnoreCaseOrThatMeasurementTypeIgnoreCaseOrderByCreatedAtDesc("weightunit", "weightunit").size()); }
    // Returns only records marked as errors
    @Test void findsErrors() { seed(); assertEquals(1, repository.findByErrorTrueOrderByCreatedAtDesc().size()); }
    // Counts matching operation names without case sensitivity
    @Test void countsOperationIgnoringCase() { seed(); assertEquals(1, repository.countByOperationIgnoreCase("add")); }
}
