package com.app.quantitymeasurement.repository;

import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.app.quantitymeasurement.util.ApplicationConfig;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class QuantityMeasurementDatabaseRepositoryTest {
    private QuantityMeasurementDatabaseRepository repository;

    @BeforeEach
    void setUp() {
        System.setProperty("db.url", "jdbc:h2:mem:uc16tests;DB_CLOSE_DELAY=-1");
        repository = new QuantityMeasurementDatabaseRepository(ApplicationConfig.load());
        repository.deleteAll();
    }

    @AfterEach
    void tearDown() {
        repository.releaseResources();
        System.clearProperty("db.url");
    }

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
}
