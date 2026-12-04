package com.app.quantitymeasurement.repository;

import com.app.quantitymeasurement.exception.QuantityMeasurementException;
import com.app.quantitymeasurement.util.ApplicationConfig;
import java.util.Locale;
import java.util.logging.Logger;

// uc16: selects the configured repository without coupling the service to storage
/** Creates a repository implementation from application configuration.
 * Selects database or cache storage for measurement history.
 */
public final class QuantityMeasurementRepositoryFactory {

    private static final Logger LOGGER = Logger.getLogger(
            QuantityMeasurementRepositoryFactory.class.getName());

    private QuantityMeasurementRepositoryFactory() {
    }

    public static IQuantityMeasurementRepository create(
            ApplicationConfig config) {
        String repositoryType = config.getRepositoryType()
                .trim().toLowerCase(Locale.ROOT);
        if ("cache".equals(repositoryType) || "memory".equals(repositoryType)) {
            LOGGER.info("Using the in-memory quantity repository");
            return QuantityMeasurementCacheRepository.getInstance();
        }
        if ("database".equals(repositoryType) || "jdbc".equals(repositoryType)) {
            LOGGER.info("Using the H2 JDBC quantity repository");
            return new QuantityMeasurementDatabaseRepository(config);
        }
        throw new QuantityMeasurementException(
                "Unsupported repository.type: " + repositoryType);
    }
}
