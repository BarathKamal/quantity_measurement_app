package com.app.quantitymeasurement.repository;

import com.app.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.app.quantitymeasurement.exception.DatabaseException;
import com.app.quantitymeasurement.util.ApplicationConfig;
import com.app.quantitymeasurement.util.ConnectionPool;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

// uc16: persists and queries measurement history with JDBC and HikariCP
/** Persists measurement history in H2 through JDBC and HikariCP.
 * Supports queries, transactional saves, and explicit resource cleanup.
 */
public class QuantityMeasurementDatabaseRepository
        implements IQuantityMeasurementRepository {

    private static final Logger LOGGER = Logger.getLogger(
            QuantityMeasurementDatabaseRepository.class.getName());
    private static final String TABLE = "quantity_measurement_entity";
    private static final String COLUMNS = "id, this_value, this_unit, "
            + "this_measurement_type, that_value, that_unit, "
            + "that_measurement_type, operation, result_value, result_unit, "
            + "result_measurement_type, result_string, is_error, error_message, "
            + "created_at, updated_at";
    private static final String INSERT_SQL = "INSERT INTO " + TABLE + " ("
            + "this_value, this_unit, this_measurement_type, that_value, "
            + "that_unit, that_measurement_type, operation, result_value, "
            + "result_unit, result_measurement_type, result_string, is_error, "
            + "error_message) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String SELECT_ALL_SQL = "SELECT " + COLUMNS
            + " FROM " + TABLE + " ORDER BY id";

    private final ConnectionPool connectionPool;

    public QuantityMeasurementDatabaseRepository(ApplicationConfig config) {
        connectionPool = new ConnectionPool(config);
        initializeSchema();
        LOGGER.info("JDBC repository initialized with H2");
    }

    @Override
    public void save(QuantityMeasurementEntity entity) {
        try (Connection connection = connectionPool.getConnection()) {
            connection.setAutoCommit(false);
            try {
                try (PreparedStatement statement = connection.prepareStatement(
                        INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {
                    bindEntity(statement, entity);
                    statement.executeUpdate();
                    try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                        if (generatedKeys.next()) {
                            entity.id = generatedKeys.getLong(1);
                        }
                    }
                }
                if (entity.id == null) {
                    throw new SQLException("Database did not return a generated id");
                }
                saveHistoryRow(connection, entity.id);
                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            }
        } catch (SQLException exception) {
            LOGGER.log(Level.SEVERE, "Unable to save measurement", exception);
            throw new DatabaseException("Unable to save measurement", exception);
        }
    }

    @Override
    public List<QuantityMeasurementEntity> getAllMeasurements() {
        return query(SELECT_ALL_SQL, (String[]) null);
    }

    @Override
    public List<QuantityMeasurementEntity> findByOperation(String operation) {
        return query(SELECT_ALL_SQL.replace(" ORDER BY id",
                " WHERE UPPER(operation) = UPPER(?) ORDER BY id"), operation);
    }

    @Override
    public List<QuantityMeasurementEntity> findByMeasurementType(
            String measurementType) {
        String sql = SELECT_ALL_SQL.replace(" ORDER BY id",
                " WHERE UPPER(this_measurement_type) = UPPER(?) "
                        + "OR UPPER(that_measurement_type) = UPPER(?) ORDER BY id");
        return query(sql, measurementType, measurementType);
    }

    @Override
    public long getTotalCount() {
        String sql = "SELECT COUNT(*) FROM " + TABLE;
        try (Connection connection = connectionPool.getConnection();
             Statement statement = connection.createStatement();
             ResultSet results = statement.executeQuery(sql)) {
            return results.next() ? results.getLong(1) : 0L;
        } catch (SQLException exception) {
            throw databaseFailure("Unable to count measurements", exception);
        }
    }

    @Override
    public void deleteAll() {
        try (Connection connection = connectionPool.getConnection()) {
            connection.setAutoCommit(false);
            try (Statement statement = connection.createStatement()) {
                statement.executeUpdate("DELETE FROM quantity_measurement_history");
                statement.executeUpdate("DELETE FROM " + TABLE);
                connection.commit();
            } catch (SQLException exception) {
                connection.rollback();
                throw exception;
            }
        } catch (SQLException exception) {
            throw databaseFailure("Unable to delete measurement history", exception);
        }
    }

    @Override
    public String getPoolStatistics() {
        return connectionPool.getStatistics();
    }

    @Override
    public void releaseResources() {
        connectionPool.close();
    }

    private List<QuantityMeasurementEntity> query(String sql,
                                                   String... parameters) {
        List<QuantityMeasurementEntity> measurements = new ArrayList<>();
        try (Connection connection = connectionPool.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            for (int i = 0; parameters != null && i < parameters.length; i++) {
                statement.setString(i + 1, parameters[i]);
            }
            try (ResultSet results = statement.executeQuery()) {
                while (results.next()) {
                    measurements.add(mapRow(results));
                }
            }
            return measurements;
        } catch (SQLException exception) {
            throw databaseFailure("Unable to retrieve measurement history", exception);
        }
    }

    private static QuantityMeasurementEntity mapRow(ResultSet results)
            throws SQLException {
        Timestamp createdAt = results.getTimestamp("created_at");
        Timestamp updatedAt = results.getTimestamp("updated_at");
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity(
                results.getDouble("this_value"),
                results.getString("this_unit"),
                results.getString("this_measurement_type"),
                nullableDouble(results, "that_value"),
                results.getString("that_unit"),
                results.getString("that_measurement_type"),
                results.getString("operation"),
                nullableDouble(results, "result_value"),
                results.getString("result_unit"),
                results.getString("result_measurement_type"),
                results.getString("result_string"),
                results.getBoolean("is_error"),
                results.getString("error_message"),
                createdAt == null ? null : createdAt.toLocalDateTime(),
                updatedAt == null ? null : updatedAt.toLocalDateTime());
        entity.id = results.getLong("id");
        return entity;
    }

    private static void bindEntity(PreparedStatement statement,
                                   QuantityMeasurementEntity entity)
            throws SQLException {
        statement.setDouble(1, entity.thisValue);
        statement.setString(2, entity.thisUnit);
        statement.setString(3, entity.thisMeasurementType);
        setNullableDouble(statement, 4, entity.thatUnit, entity.thatValue);
        statement.setString(5, entity.thatUnit);
        statement.setString(6, entity.thatMeasurementType);
        statement.setString(7, entity.operation);
        if (entity.resultUnit == null && entity.resultString != null) {
            statement.setNull(8, Types.DOUBLE);
        } else {
            statement.setDouble(8, entity.resultValue);
        }
        statement.setString(9, entity.resultUnit);
        statement.setString(10, entity.resultMeasurementType);
        statement.setString(11, entity.resultString);
        statement.setBoolean(12, entity.isError);
        statement.setString(13, entity.errorMessage);
    }

    private static void setNullableDouble(PreparedStatement statement,
                                          int index,
                                          String unit,
                                          double value) throws SQLException {
        if (unit == null) {
            statement.setNull(index, Types.DOUBLE);
        } else {
            statement.setDouble(index, value);
        }
    }

    private static Double nullableDouble(ResultSet results, String column)
            throws SQLException {
        double value = results.getDouble(column);
        return results.wasNull() ? null : value;
    }

    private void initializeSchema() {
        try (InputStream stream = getClass().getClassLoader()
                .getResourceAsStream("db/schema.sql")) {
            if (stream == null) {
                connectionPool.close();
                throw new DatabaseException("Database schema resource is missing");
            }
            StringBuilder sql = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                    stream, StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    sql.append(line).append('\n');
                }
            }
            try (Connection connection = connectionPool.getConnection();
                 Statement statement = connection.createStatement()) {
                for (String command : sql.toString().split(";")) {
                    if (!command.isBlank()) {
                        statement.execute(command);
                    }
                }
            }
        } catch (IOException | SQLException exception) {
            connectionPool.close();
            throw databaseFailure("Unable to initialize the H2 schema", exception);
        }
    }

    private static void saveHistoryRow(Connection connection, Long entityId)
            throws SQLException {
        String sql = "INSERT INTO quantity_measurement_history "
                + "(entity_id, operation_count) VALUES (?, 1)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, entityId);
            statement.executeUpdate();
        }
    }

    private static DatabaseException databaseFailure(String message,
                                                     Exception cause) {
        LOGGER.log(Level.SEVERE, message, cause);
        return new DatabaseException(message, cause);
    }
}
