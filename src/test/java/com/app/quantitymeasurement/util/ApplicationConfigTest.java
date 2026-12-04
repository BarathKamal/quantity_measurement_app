package com.app.quantitymeasurement.util;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests application property loading and runtime overrides.
 * Covers defaults, system properties, and typed configuration values.
 */
class ApplicationConfigTest {

    // Clears system property overrides after each configuration case.
    @AfterEach
    void clearOverrides() {
        System.clearProperty("repository.type");
        System.clearProperty("db.url");
        System.clearProperty("db.hikari.maximum-pool-size");
    }

    // Verifies that the repository type is loaded from application properties.
    @Test
    void loadsRepositoryType() {
        assertEquals("database", ApplicationConfig.load().getRepositoryType());
    }

    // Verifies that the default database URL selects H2.
    @Test
    void loadsH2DatabaseUrl() {
        assertTrue(ApplicationConfig.load().getDatabaseUrl().startsWith("jdbc:h2:"));
    }

    // Verifies that system properties override application properties.
    @Test
    void systemPropertyOverridesRepositoryType() {
        System.setProperty("repository.type", "cache");
        assertEquals("cache", ApplicationConfig.load().getRepositoryType());
    }

    // Verifies that numeric pool settings are parsed from system properties.
    @Test
    void readsMaximumPoolSizeOverride() {
        System.setProperty("db.hikari.maximum-pool-size", "4");
        assertEquals(4, ApplicationConfig.load().getMaximumPoolSize());
    }

    // Verifies that invalid numeric configuration fails clearly.
    @Test
    void rejectsNonNumericPoolSize() {
        System.setProperty("db.hikari.maximum-pool-size", "many");
        assertThrows(NumberFormatException.class,
                () -> ApplicationConfig.load().getMaximumPoolSize());
    }
}
