package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests the functional arithmetic capability contract.
 * Verifies fixed and unit-provided capability implementations.
 */
class SupportsArithmeticTest {

    // Verifies that a true capability lambda reports arithmetic support.
    @Test
    void trueLambdaReportsSupport() {
        SupportsArithmetic capability = () -> true;
        assertTrue(capability.isSupported());
    }

    // Verifies that a false capability lambda rejects arithmetic support.
    @Test
    void falseLambdaReportsNoSupport() {
        SupportsArithmetic capability = () -> false;
        assertFalse(capability.isSupported());
    }

    // Verifies that the length unit capability reports support.
    @Test
    void lengthUnitCapabilityReportsSupport() {
        SupportsArithmetic capability = LengthUnit.FEET::supportsArithmetic;
        assertTrue(capability.isSupported());
    }

    // Verifies that the temperature unit capability reports no support.
    @Test
    void temperatureUnitCapabilityReportsNoSupport() {
        SupportsArithmetic capability = TemperatureUnit.CELSIUS::supportsArithmetic;
        assertFalse(capability.isSupported());
    }

    // Verifies that a capability lambda can reflect a changed state.
    @Test
    void capabilityCanReadUpdatedState() {
        boolean[] enabled = {false};
        SupportsArithmetic capability = () -> enabled[0];
        assertFalse(capability.isSupported());
        enabled[0] = true;
        assertTrue(capability.isSupported());
    }
}
