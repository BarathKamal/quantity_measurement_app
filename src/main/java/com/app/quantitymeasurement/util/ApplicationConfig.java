package com.app.quantitymeasurement.util;

import com.app.quantitymeasurement.exception.QuantityMeasurementException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

// uc16: centralizes repository and JDBC configuration with runtime overrides
/** Loads database and repository settings from properties and environment.
 * Provides typed accessors with explicit fallback values.
 */
public final class ApplicationConfig {

    private final Properties properties = new Properties();

    private ApplicationConfig() {
        try (InputStream input = ApplicationConfig.class.getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException exception) {
            throw new QuantityMeasurementException(
                    "Unable to load application.properties", exception);
        }
    }

    public static ApplicationConfig load() {
        return new ApplicationConfig();
    }

    public String getRepositoryType() {
        return get("repository.type", "REPOSITORY_TYPE", "database");
    }

    public String getDatabaseUrl() {
        return get("db.url", "DB_URL",
                "jdbc:h2:./quantitymeasurementdb;AUTO_SERVER=TRUE");
    }

    public String getDatabaseDriver() {
        return get("db.driver", "DB_DRIVER", "org.h2.Driver");
    }

    public String getDatabaseUsername() {
        return get("db.username", "DB_USERNAME", "sa");
    }

    public String getDatabasePassword() {
        return get("db.password", "DB_PASSWORD", "");
    }

    public int getMaximumPoolSize() {
        return getInt("db.hikari.maximum-pool-size", "DB_POOL_MAXIMUM_SIZE", 10);
    }

    public int getMinimumIdle() {
        return getInt("db.hikari.minimum-idle", "DB_POOL_MINIMUM_IDLE", 2);
    }

    public long getConnectionTimeout() {
        return getLong("db.hikari.connection-timeout", "DB_CONNECTION_TIMEOUT", 30000L);
    }

    public long getIdleTimeout() {
        return getLong("db.hikari.idle-timeout", "DB_IDLE_TIMEOUT", 600000L);
    }

    public long getMaximumLifetime() {
        return getLong("db.hikari.max-lifetime", "DB_MAX_LIFETIME", 1800000L);
    }

    public String getPoolName() {
        return get("db.hikari.pool-name", "DB_POOL_NAME",
                "QuantityMeasurementPool");
    }

    private String get(String property, String environment, String fallback) {
        String systemValue = System.getProperty(property);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue;
        }
        String environmentValue = System.getenv(environment);
        if (environmentValue != null && !environmentValue.isBlank()) {
            return environmentValue;
        }
        return properties.getProperty(property, fallback);
    }

    private int getInt(String property, String environment, int fallback) {
        return Integer.parseInt(get(property, environment,
                Integer.toString(fallback)));
    }

    private long getLong(String property, String environment, long fallback) {
        return Long.parseLong(get(property, environment,
                Long.toString(fallback)));
    }
}
