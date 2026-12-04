package com.app.quantitymeasurement.exception;

// uc16: represents failures while acquiring or using a database connection
/** Reports failures while connecting to or using the measurement database.
 * Retains the original cause for database troubleshooting.
 */
public class DatabaseException extends QuantityMeasurementException {

    public DatabaseException(String message, Throwable cause) {
        super(message, cause);
    }

    public DatabaseException(String message) {
        super(message);
    }
}
