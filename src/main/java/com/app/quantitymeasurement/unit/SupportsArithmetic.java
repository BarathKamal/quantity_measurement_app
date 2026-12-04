
package com.app.quantitymeasurement.unit;


// uc14: temperature measurement with selective arithmetic support and IMeasurable refactoring

/** Defines the SupportsArithmetic quantity measurement component.
 * Provides the implementation and public behavior for this source file.
 */
@FunctionalInterface
public interface SupportsArithmetic {

    // Indicates whether arithmetic operations are supported
    boolean isSupported();
}
