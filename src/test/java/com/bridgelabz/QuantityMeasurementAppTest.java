package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

/** Tests application singleton construction and dependency wiring.
 * Verifies that controller and repository references remain stable.
 */
class QuantityMeasurementAppTest {

    // Verifies that the application returns a singleton instance.
    @Test
    void returnsSingletonApplication() {
        assertSame(QuantityMeasurementApp.getInstance(), QuantityMeasurementApp.getInstance());
    }

    // Verifies that the application exposes a controller.
    @Test
    void exposesController() {
        assertNotNull(QuantityMeasurementApp.getInstance().getController());
    }

    // Verifies that the application exposes a repository.
    @Test
    void exposesRepository() {
        assertNotNull(QuantityMeasurementApp.getInstance().getRepository());
    }

    // Verifies that repeated calls return the same controller dependency.
    @Test
    void controllerReferenceIsStable() {
        QuantityMeasurementApp app = QuantityMeasurementApp.getInstance();
        assertSame(app.getController(), app.getController());
    }

    // Verifies that repeated calls return the same repository dependency.
    @Test
    void repositoryReferenceIsStable() {
        QuantityMeasurementApp app = QuantityMeasurementApp.getInstance();
        assertSame(app.getRepository(), app.getRepository());
    }
}
