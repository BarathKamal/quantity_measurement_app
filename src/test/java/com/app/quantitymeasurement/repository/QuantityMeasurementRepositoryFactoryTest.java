package com.app.quantitymeasurement.repository;

import com.app.quantitymeasurement.exception.QuantityMeasurementException;
import com.app.quantitymeasurement.util.ApplicationConfig;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests repository selection from application configuration.
 * Covers cache aliases, database aliases, and unsupported values.
 */
class QuantityMeasurementRepositoryFactoryTest {

    // Clears repository configuration overrides after each factory case.
    @AfterEach
    void clearOverrides() {
        System.clearProperty("repository.type");
        System.clearProperty("db.url");
    }

    // Verifies that the cache type selects the shared cache repository.
    @Test
    void createsCacheRepository() {
        System.setProperty("repository.type", "cache");
        assertSame(QuantityMeasurementCacheRepository.getInstance(),
                QuantityMeasurementRepositoryFactory.create(ApplicationConfig.load()));
    }

    // Verifies that the memory alias selects the shared cache repository.
    @Test
    void createsMemoryRepositoryAlias() {
        System.setProperty("repository.type", "memory");
        assertSame(QuantityMeasurementCacheRepository.getInstance(),
                QuantityMeasurementRepositoryFactory.create(ApplicationConfig.load()));
    }

    // Verifies that the database type creates a JDBC repository.
    @Test
    void createsDatabaseRepository() {
        System.setProperty("repository.type", "database");
        System.setProperty("db.url", "jdbc:h2:mem:factorydb;DB_CLOSE_DELAY=-1");
        IQuantityMeasurementRepository repository =
                QuantityMeasurementRepositoryFactory.create(ApplicationConfig.load());
        assertTrue(repository instanceof QuantityMeasurementDatabaseRepository);
        repository.releaseResources();
    }

    // Verifies that the JDBC alias creates a database repository.
    @Test
    void createsJdbcRepositoryAlias() {
        System.setProperty("repository.type", "jdbc");
        System.setProperty("db.url", "jdbc:h2:mem:factoryjdbc;DB_CLOSE_DELAY=-1");
        IQuantityMeasurementRepository repository =
                QuantityMeasurementRepositoryFactory.create(ApplicationConfig.load());
        assertTrue(repository instanceof QuantityMeasurementDatabaseRepository);
        repository.releaseResources();
    }

    // Verifies that unsupported repository types fail with a domain exception.
    @Test
    void rejectsUnsupportedRepositoryType() {
        System.setProperty("repository.type", "unknown");
        assertThrows(QuantityMeasurementException.class,
                () -> QuantityMeasurementRepositoryFactory.create(ApplicationConfig.load()));
    }
}
