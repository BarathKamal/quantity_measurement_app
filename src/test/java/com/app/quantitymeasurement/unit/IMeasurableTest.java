package com.app.quantitymeasurement.unit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/** Verifies the shared measurable unit contract.
 * Covers default behavior and the concrete length implementation.
 */
class IMeasurableTest {
    // Checks the conversion factor exposed by a concrete unit
    @Test void exposesConversionFactor() { assertEquals(12.0, LengthUnit.FEET.getConversionFactor()); }
    // Checks conversion into a unit's base measurement
    @Test void convertsIntoBaseUnit() { assertEquals(24.0, LengthUnit.FEET.convertToBaseUnit(2)); }
    // Checks conversion from a unit's base measurement
    @Test void convertsFromBaseUnit() { assertEquals(2.0, LengthUnit.FEET.convertFromBaseUnit(24)); }
    // Checks the default arithmetic support
    @Test void supportsArithmeticByDefault() { assertTrue(LengthUnit.FEET.supportsArithmetic()); }
    // Checks that unit lookup is provided by the contract implementation
    @Test void looksUpUnitInstance() { assertSame(LengthUnit.INCHES, LengthUnit.FEET.getUnitInstance("inches")); }
}
