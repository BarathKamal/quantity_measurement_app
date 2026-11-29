package com.app.quantitymeasurement.exception;

import java.time.Instant;

// uc17: consistent error body returned by the REST API
public record ApiError(Instant timestamp, int status, String error,
                       String message, String path) {
}
