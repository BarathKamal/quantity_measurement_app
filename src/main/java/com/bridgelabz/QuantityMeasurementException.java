
package com.bridgelabz;

// uc15: n-tier architecture refactoring

/** Represents an unchecked error in quantity measurement operations.
 * Supports exception messages with an optional underlying cause.
 */
public class QuantityMeasurementException extends RuntimeException {

    // Initializes an exception with an error message
    public QuantityMeasurementException(String message) {
        super(message);
    }

    // Initializes an exception with a message and cause
    public QuantityMeasurementException(String message, Throwable cause) {
        super(message, cause);
    }
}
