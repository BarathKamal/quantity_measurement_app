package com.app.quantitymeasurement.exception;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/** Verifies application exception constructors.
 * Covers message and cause preservation for failures.
 */
class QuantityMeasurementExceptionTest {
    // Preserves the supplied exception message
    @Test void storesMessage() { assertEquals("invalid quantity", new QuantityMeasurementException("invalid quantity").getMessage()); }
    // Preserves a supplied cause
    @Test void storesCause() { RuntimeException cause = new RuntimeException("cause"); assertSame(cause, new QuantityMeasurementException("failed", cause).getCause()); }
    // Keeps the message when a cause is present
    @Test void storesMessageWithCause() { assertEquals("failed", new QuantityMeasurementException("failed", new RuntimeException()).getMessage()); }
    // Allows a null message when one is supplied
    @Test void permitsNullMessage() { assertNull(new QuantityMeasurementException(null).getMessage()); }
    // Identifies the application exception type
    @Test void isRuntimeException() { assertInstanceOf(RuntimeException.class, new QuantityMeasurementException("failed")); }
}
