package com.app.quantitymeasurement.unit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/** Verifies the arithmetic capability functional interface.
 * Covers true and false capability providers.
 */
class SupportsArithmeticTest {
    // Reads a positive capability value
    @Test void reportsSupportedCapability() { assertTrue(((SupportsArithmetic) () -> true).isSupported()); }
    // Reads a negative capability value
    @Test void reportsUnsupportedCapability() { assertFalse(((SupportsArithmetic) () -> false).isSupported()); }
    // Confirms length units support arithmetic
    @Test void lengthSupportsArithmetic() { assertTrue(LengthUnit.FEET.supportsArithmetic()); }
    // Confirms volume units support arithmetic
    @Test void volumeSupportsArithmetic() { assertTrue(VolumeUnit.LITRE.supportsArithmetic()); }
    // Confirms temperature units reject arithmetic
    @Test void temperatureRejectsArithmetic() { assertFalse(TemperatureUnit.CELSIUS.supportsArithmetic()); }
}
