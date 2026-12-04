package com.app.quantitymeasurement.exception;

import java.time.Instant;

// uc17: consistent error body returned by the REST API
/** Defines the ApiError quantity measurement component.
 * Provides the implementation and public behavior for this source file.
 */
public record ApiError(Instant timestamp, int status, String error,
                       String message, String path) {
}
