
package com.bridgelabz;

// uc14: temperature measurement with selective arithmetic support and IMeasurable refactoring

/** Reports whether a unit supports arithmetic operations.
 * Allows measurement categories to define capability with a lambda.
 */
@FunctionalInterface
public interface SupportsArithmetic {

    // Indicates whether arithmetic operations are supported
    boolean isSupported();
}

