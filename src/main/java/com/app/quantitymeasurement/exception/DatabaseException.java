package com.app.quantitymeasurement.exception;

// uc16: represents failures while acquiring or using a database connection
public class DatabaseException extends QuantityMeasurementException {

    public DatabaseException(String message, Throwable cause) {
        super(message, cause);
    }

    public DatabaseException(String message) {
        super(message);
    }
}
