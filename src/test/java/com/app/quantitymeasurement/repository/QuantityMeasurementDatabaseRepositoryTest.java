package com.app.quantitymeasurement.repository;

import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.app.quantitymeasurement.util.ApplicationConfig;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests JDBC persistence, queries, history cleanup, and pool reporting.
 * Uses an isolated in-memory H2 database for each test case.
 */
class QuantityMeasurementDatabaseRepositoryTest {
    private QuantityMeasurementDatabaseRepository repository;

    // Creates a repository with a clean in-memory database for each case.
    @BeforeEach
    void setUp() {
        System.setProperty("db.url", "jdbc:h2:mem:uc16tests;DB_CLOSE_DELAY=-1");
        repository = new QuantityMeasurementDatabaseRepository(ApplicationConfig.load());
        repository.deleteAll();
    }

    // Releases the Hikari pool and clears the database URL override.
    @AfterEach
    void tearDown() {
        repository.releaseResources();
        System.clearProperty("db.url");
    }

    // Verifies that saved measurements can be queried by operation and category.
    @Test
    void persistsMeasurementAndQueriesByOperationAndType() {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity();
        entity.thisValue = 1.0;
        entity.thisUnit = "FEET";
        entity.thisMeasurementType = "LENGTH";
        entity.thatValue = 12.0;
        entity.thatUnit = "INCHES";
        entity.thatMeasurementType = "LENGTH";
        entity.operation = "COMPARE";
        entity.resultString = "equal";

        repository.save(entity);

        assertNotNull(entity.id);
        assertEquals(1L, repository.getTotalCount());
        assertEquals(1, repository.getAllMeasurements().size());
        assertEquals(1, repository.findByOperation("compare").size());
        assertEquals(1, repository.findByMeasurementType("length").size());
        assertEquals("equal", repository.getAllMeasurements().get(0).resultString);
    }

    // Verifies that deleting records also clears measurement history.
    @Test
    void deleteAllClearsMeasurementHistory() {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity();
        entity.thisValue = 2.0;
        entity.thisUnit = "KILOGRAM";
        entity.thisMeasurementType = "WEIGHT";
        entity.operation = "CONVERT";
        entity.resultValue = 2000.0;
        entity.resultUnit = "GRAM";
        entity.resultMeasurementType = "WEIGHT";
        repository.save(entity);

        repository.deleteAll();

        assertEquals(0L, repository.getTotalCount());
        assertEquals(0, repository.getAllMeasurements().size());
    }

    // Verifies that a new repository starts with no saved records.
    @Test
    void startsWithEmptyDatabase() {
        assertEquals(0L, repository.getTotalCount());
        assertTrue(repository.getAllMeasurements().isEmpty());
    }

    // Verifies that pool monitoring returns statistics after initialization.
    @Test
    void reportsConnectionPoolStatistics() {
        assertNotNull(repository.getPoolStatistics());
        assertTrue(repository.getPoolStatistics().contains("active="));
    }

    // Verifies that optional operand fields persist as SQL null values.
    @Test
    void persistsOptionalOperandFieldsAsNull() {
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity();
        entity.thisValue = 20.0;
        entity.thisUnit = "CELSIUS";
        entity.thisMeasurementType = "TEMPERATURE";
        entity.operation = "CONVERT";
        entity.resultString = "68.0 FAHRENHEIT";
        repository.save(entity);

        QuantityMeasurementEntity stored = repository.getAllMeasurements().get(0);
        assertNull(stored.thatUnit);
        assertNull(stored.resultUnit);
        assertEquals("68.0 FAHRENHEIT", stored.resultString);
    }
}
