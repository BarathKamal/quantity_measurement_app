package com.app.quantitymeasurement.unit;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests the functional arithmetic capability policy.
 * Covers fixed decisions and unit-provided policy values.
 */
class SupportsArithmeticTest {

    // Verifies that an enabled policy reports arithmetic support.
    @Test
    void enabledPolicyReportsSupport() {
        SupportsArithmetic policy = () -> true;
        assertTrue(policy.isSupported());
    }

    // Verifies that a disabled policy reports no arithmetic support.
    @Test
    void disabledPolicyReportsNoSupport() {
        SupportsArithmetic policy = () -> false;
        assertFalse(policy.isSupported());
    }

    // Verifies that a length unit supplies an enabled policy.
    @Test
    void lengthUnitPolicyIsEnabled() {
        SupportsArithmetic policy = LengthUnit.FEET::supportsArithmetic;
        assertTrue(policy.isSupported());
    }

    // Verifies that a temperature unit supplies a disabled policy.
    @Test
    void temperatureUnitPolicyIsDisabled() {
        SupportsArithmetic policy = TemperatureUnit.CELSIUS::supportsArithmetic;
        assertFalse(policy.isSupported());
    }

    // Verifies that a policy can read changing capability state.
    @Test
    void policyReadsCurrentState() {
        boolean[] enabled = {false};
        SupportsArithmetic policy = () -> enabled[0];
        assertFalse(policy.isSupported());
        enabled[0] = true;
        assertTrue(policy.isSupported());
    }
}
