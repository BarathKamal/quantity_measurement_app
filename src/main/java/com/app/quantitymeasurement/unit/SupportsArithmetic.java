
package com.app.quantitymeasurement.unit;


// uc14: temperature measurement with selective arithmetic support and IMeasurable refactoring

@FunctionalInterface
public interface SupportsArithmetic {

    // Indicates whether arithmetic operations are supported
    boolean isSupported();
}

