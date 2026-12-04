package com.app.quantitymeasurement.exception;

import org.junit.jupiter.api.Test;

import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

/** Tests database-specific failure construction.
 * Verifies database messages and causes remain available to callers.
 */
class DatabaseExceptionTest {

    // Verifies that the message-only constructor retains its message.
    @Test
    void preservesMessage() {
        assertEquals("database unavailable", new DatabaseException("database unavailable").getMessage());
    }

    // Verifies that the cause constructor retains its message.
    @Test
    void preservesMessageWithCause() {
        SQLException cause = new SQLException("connection refused");
        assertEquals("connection failed", new DatabaseException("connection failed", cause).getMessage());
    }

    // Verifies that a JDBC-related cause remains accessible.
    @Test
    void preservesDatabaseCause() {
        SQLException cause = new SQLException("connection refused");
        assertSame(cause, new DatabaseException("connection failed", cause).getCause());
    }

    // Verifies that database exceptions inherit the application exception type.
    @Test
    void extendsQuantityMeasurementException() {
        assertEquals(true, QuantityMeasurementException.class.isAssignableFrom(DatabaseException.class));
    }

    // Verifies that database exceptions are unchecked.
    @Test
    void isUnchecked() {
        assertEquals(true, RuntimeException.class.isAssignableFrom(DatabaseException.class));
    }

}
