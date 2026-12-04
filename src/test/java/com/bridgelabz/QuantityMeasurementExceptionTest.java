package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

/** Tests the custom unchecked quantity measurement exception.
 * Covers message and cause preservation across both constructors.
 */
class QuantityMeasurementExceptionTest {

    // Verifies that the message-only constructor preserves its message.
    @Test
    void preservesMessage() {
        QuantityMeasurementException exception = new QuantityMeasurementException("invalid quantity");
        assertEquals("invalid quantity", exception.getMessage());
    }

    // Verifies that the cause constructor preserves its message.
    @Test
    void preservesMessageWithCause() {
        RuntimeException cause = new RuntimeException("cause");
        QuantityMeasurementException exception = new QuantityMeasurementException("operation failed", cause);
        assertEquals("operation failed", exception.getMessage());
    }

    // Verifies that the cause constructor preserves the original cause.
    @Test
    void preservesUnderlyingCause() {
        RuntimeException cause = new RuntimeException("cause");
        QuantityMeasurementException exception = new QuantityMeasurementException("operation failed", cause);
        assertSame(cause, exception.getCause());
    }

    // Verifies that the custom exception is unchecked.
    @Test
    void isAnUncheckedException() {
        assertEquals(true, RuntimeException.class.isAssignableFrom(QuantityMeasurementException.class));
    }

    // Verifies that a null cause is retained as null.
    @Test
    void supportsNullCause() {
        QuantityMeasurementException exception = new QuantityMeasurementException("failure", null);
        assertNull(exception.getCause());
    }
}
