package com.app.quantitymeasurement.util;

import com.app.quantitymeasurement.exception.DatabaseException;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.HikariPoolMXBean;
import java.sql.Connection;
import java.sql.SQLException;

// uc16: provides pooled JDBC connections and pool monitoring
/** Manages pooled JDBC connections and exposes pool statistics.
 * Uses configured HikariCP settings and closes resources explicitly.
 */
public final class ConnectionPool implements AutoCloseable {

    private final HikariDataSource dataSource;

    public ConnectionPool(ApplicationConfig config) {
        HikariConfig hikariConfig = new HikariConfig();
        hikariConfig.setPoolName(config.getPoolName());
        hikariConfig.setDriverClassName(config.getDatabaseDriver());
        hikariConfig.setJdbcUrl(config.getDatabaseUrl());
        hikariConfig.setUsername(config.getDatabaseUsername());
        hikariConfig.setPassword(config.getDatabasePassword());
        hikariConfig.setMaximumPoolSize(config.getMaximumPoolSize());
        hikariConfig.setMinimumIdle(Math.min(
                config.getMinimumIdle(), config.getMaximumPoolSize()));
        hikariConfig.setConnectionTimeout(config.getConnectionTimeout());
        hikariConfig.setIdleTimeout(config.getIdleTimeout());
        hikariConfig.setMaxLifetime(config.getMaximumLifetime());
        hikariConfig.setConnectionTestQuery("SELECT 1");
        try {
            dataSource = new HikariDataSource(hikariConfig);
        } catch (RuntimeException exception) {
            throw new DatabaseException("Unable to initialize JDBC connection pool", exception);
        }
    }

    public Connection getConnection() {
        try {
            return dataSource.getConnection();
        } catch (SQLException exception) {
            throw new DatabaseException("Unable to acquire a database connection", exception);
        }
    }

    public String getStatistics() {
        HikariPoolMXBean pool = dataSource.getHikariPoolMXBean();
        if (pool == null) {
            return "Connection pool is starting or closed";
        }
        return "active=" + pool.getActiveConnections()
                + ", idle=" + pool.getIdleConnections()
                + ", total=" + pool.getTotalConnections()
                + ", waiting=" + pool.getThreadsAwaitingConnection();
    }

    @Override
    public void close() {
        dataSource.close();
    }
}
