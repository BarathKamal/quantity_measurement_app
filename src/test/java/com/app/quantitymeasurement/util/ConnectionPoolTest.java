package com.app.quantitymeasurement.util;

import com.app.quantitymeasurement.exception.DatabaseException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests JDBC connection acquisition and Hikari pool lifecycle.
 * Uses a separate in-memory H2 database for each case.
 */
class ConnectionPoolTest {
    private ConnectionPool pool;

    // Creates a pool connected to an isolated in-memory H2 database.
    @BeforeEach
    void setUp() {
        System.setProperty("db.url", "jdbc:h2:mem:pool" + System.nanoTime() + ";DB_CLOSE_DELAY=-1");
        pool = new ConnectionPool(ApplicationConfig.load());
    }

    // Closes the pool and clears the database URL override.
    @AfterEach
    void tearDown() {
        pool.close();
        System.clearProperty("db.url");
    }

    // Verifies that a borrowed connection is open and valid.
    @Test
    void acquiresValidConnection() throws Exception {
        try (Connection connection = pool.getConnection()) {
            assertTrue(connection.isValid(1));
        }
    }

    // Verifies that a borrowed connection can execute a simple query.
    @Test
    void executesDatabaseQuery() throws Exception {
        try (Connection connection = pool.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery("SELECT 1")) {
            assertTrue(result.next());
            assertEquals(1, result.getInt(1));
        }
    }

    // Verifies that pool statistics include connection counts.
    @Test
    void reportsPoolStatistics() {
        assertTrue(pool.getStatistics().contains("active="));
        assertTrue(pool.getStatistics().contains("idle="));
    }

    // Verifies that the pool supports sequential connection borrows.
    @Test
    void reusesConnectionsAfterClose() throws Exception {
        try (Connection first = pool.getConnection()) {
            assertTrue(first.isValid(1));
        }
        try (Connection second = pool.getConnection()) {
            assertTrue(second.isValid(1));
        }
    }

    // Verifies that a closed pool rejects new connection requests.
    @Test
    void rejectsConnectionRequestsAfterClose() {
        pool.close();
        assertThrows(DatabaseException.class, pool::getConnection);
    }
}
