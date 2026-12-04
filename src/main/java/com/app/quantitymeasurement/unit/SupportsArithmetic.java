
package com.app.quantitymeasurement.unit;


// uc14: temperature measurement with selective arithmetic support and IMeasurable refactoring

/** Reports whether a measurement category supports arithmetic operations.
 * Allows unit capabilities to be supplied as a functional policy.
 */
@FunctionalInterface
public interface SupportsArithmetic {

    // Indicates whether arithmetic operations are supported
    boolean isSupported();
}

