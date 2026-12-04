package com.app.quantitymeasurement.exception;

import static org.junit.jupiter.api.Assertions.*;
import java.time.Instant;
import org.junit.jupiter.api.Test;

/** Verifies the structured REST error record.
 * Covers all response fields and record value semantics.
 */
class ApiErrorTest {
    // Retains the error timestamp
    @Test void returnsTimestamp() { Instant now = Instant.now(); assertEquals(now, new ApiError(now, 400, "Bad Request", "bad", "/api").timestamp()); }
    // Retains the HTTP status
    @Test void returnsStatus() { assertEquals(404, new ApiError(Instant.EPOCH, 404, "Not Found", "missing", "/x").status()); }
    // Retains the error label
    @Test void returnsErrorLabel() { assertEquals("Bad Request", new ApiError(Instant.EPOCH, 400, "Bad Request", "bad", "/x").error()); }
    // Retains the detail message and request path
    @Test void returnsDetails() { ApiError error = new ApiError(Instant.EPOCH, 400, "Bad Request", "bad", "/x"); assertEquals("bad", error.message()); assertEquals("/x", error.path()); }
    // Uses record value equality
    @Test void comparesByValue() { ApiError a = new ApiError(Instant.EPOCH, 400, "Bad", "bad", "/x"); assertEquals(a, new ApiError(Instant.EPOCH, 400, "Bad", "bad", "/x")); }
}
