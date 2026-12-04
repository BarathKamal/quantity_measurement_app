package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests the functional arithmetic capability contract.
 * Verifies support policies for temperature and ordinary units.
 */
class SupportsArithmeticTest {

    // Verifies that a true lambda reports arithmetic support.
    @Test
    void trueCapabilityReportsSupport() {
        SupportsArithmetic capability = () -> true;
        assertTrue(capability.isSupported());
    }

    // Verifies that a false lambda reports no arithmetic support.
    @Test
    void falseCapabilityReportsNoSupport() {
        SupportsArithmetic capability = () -> false;
        assertFalse(capability.isSupported());
    }

    // Verifies that length units use an enabled arithmetic policy.
    @Test
    void lengthCapabilityIsEnabled() {
        SupportsArithmetic capability = LengthUnit.FEET::supportsArithmetic;
        assertTrue(capability.isSupported());
    }

    // Verifies that temperature units use a disabled arithmetic policy.
    @Test
    void temperatureCapabilityIsDisabled() {
        SupportsArithmetic capability = TemperatureUnit.CELSIUS::supportsArithmetic;
        assertFalse(capability.isSupported());
    }

    // Verifies that a policy lambda can reflect mutable state.
    @Test
    void capabilityReadsCurrentState() {
        boolean[] enabled = {false};
        SupportsArithmetic capability = () -> enabled[0];
        assertFalse(capability.isSupported());
        enabled[0] = true;
        assertTrue(capability.isSupported());
    }
}
