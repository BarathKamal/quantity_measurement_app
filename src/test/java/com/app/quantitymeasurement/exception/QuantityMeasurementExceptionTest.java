package com.app.quantitymeasurement.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

/** Tests the base unchecked quantity measurement exception.
 * Covers message and cause handling for both constructors.
 */
class QuantityMeasurementExceptionTest {

    // Verifies that the message-only constructor retains its message.
    @Test
    void preservesMessage() {
        assertEquals("invalid measurement", new QuantityMeasurementException("invalid measurement").getMessage());
    }

    // Verifies that the message-and-cause constructor retains its message.
    @Test
    void preservesMessageWithCause() {
        RuntimeException cause = new RuntimeException("cause");
        assertEquals("operation failed", new QuantityMeasurementException("operation failed", cause).getMessage());
    }

    // Verifies that the original cause remains accessible.
    @Test
    void preservesCause() {
        RuntimeException cause = new RuntimeException("cause");
        assertSame(cause, new QuantityMeasurementException("operation failed", cause).getCause());
    }

    // Verifies that the custom exception is an unchecked exception.
    @Test
    void extendsRuntimeException() {
        assertEquals(true, RuntimeException.class.isAssignableFrom(QuantityMeasurementException.class));
    }

    // Verifies that a null cause remains null.
    @Test
    void supportsNullCause() {
        assertNull(new QuantityMeasurementException("failed", null).getCause());
    }
}
