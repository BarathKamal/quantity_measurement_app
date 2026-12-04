package com.app.quantitymeasurement;

import com.app.quantitymeasurement.entity.QuantityDTO;
import com.app.quantitymeasurement.repository.QuantityMeasurementCacheRepository;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** Tests application singleton wiring and repository lifecycle delegation.
 * Uses the cache implementation to avoid opening a persistent database.
 */
class QuantityMeasurementAppTest {

    // Selects cache storage before the application singleton is initialized.
    @BeforeAll
    static void useCacheRepository() {
        System.setProperty("repository.type", "cache");
    }

    // Clears test configuration overrides after the application tests.
    @AfterAll
    static void clearRepositoryOverride() {
        System.clearProperty("repository.type");
    }

    // Clears shared cache records before each application case.
    @BeforeEach
    void clearHistory() {
        QuantityMeasurementCacheRepository.getInstance().deleteAll();
    }

    // Verifies that application access returns one singleton object.
    @Test
    void returnsSingletonApplication() {
        assertSame(QuantityMeasurementApp.getInstance(), QuantityMeasurementApp.getInstance());
    }

    // Verifies that the singleton exposes a controller.
    @Test
    void exposesController() {
        assertNotNull(QuantityMeasurementApp.getInstance().getController());
    }

    // Verifies that the singleton uses the configured cache repository.
    @Test
    void exposesSelectedRepository() {
        assertSame(QuantityMeasurementCacheRepository.getInstance(),
                QuantityMeasurementApp.getInstance().getRepository());
    }

    // Verifies that application dependency references remain stable.
    @Test
    void keepsDependenciesStable() {
        QuantityMeasurementApp app = QuantityMeasurementApp.getInstance();
        assertSame(app.getController(), app.getController());
        assertSame(app.getRepository(), app.getRepository());
    }

    // Verifies that application cleanup delegates to the service layer.
    @Test
    void deletesMeasurementsThroughApplication() {
        QuantityMeasurementApp app = QuantityMeasurementApp.getInstance();
        app.getController().performComparison(
                new QuantityDTO(1.0, "FEET", "LengthUnit"),
                new QuantityDTO(12.0, "INCHES", "LengthUnit"));
        app.deleteAllMeasurements();
        assertEquals(0L, app.getRepository().getTotalCount());
    }
}
