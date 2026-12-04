
package com.bridgelabz;

// uc14: temperature measurement with selective arithmetic support and IMeasurable refactoring

/** Reports whether a measurement unit supports arithmetic operations.
 * Allows a unit to provide its arithmetic capability as a lambda.
 */
@FunctionalInterface
public interface SupportsArithmetic {

    // Indicates whether arithmetic operations are supported
    boolean isSupported();
}

