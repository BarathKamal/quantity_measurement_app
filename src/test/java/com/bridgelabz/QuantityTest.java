package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests generic quantity conversion and selective arithmetic support.
 * Covers temperature behavior and continued length arithmetic.
 */
class QuantityTest {

    // Verifies that temperature quantities convert between scales.
    @Test
    void convertsTemperatureQuantityToTargetScale() {
        Quantity<TemperatureUnit> converted = new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT)
                .convertTo(TemperatureUnit.CELSIUS);
        assertEquals(0.0, converted.getValue(), 0.0);
        assertEquals(TemperatureUnit.CELSIUS, converted.getUnit());
    }

    // Verifies that equivalent temperature values compare as equal quantities.
    @Test
    void equivalentTemperatureScalesCompareEqual() {
        assertEquals(new Quantity<>(0.0, TemperatureUnit.CELSIUS),
                new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT));
    }

    // Verifies that temperature addition is rejected.
    @Test
    void rejectsTemperatureAddition() {
        assertThrows(UnsupportedOperationException.class,
                () -> new Quantity<>(20.0, TemperatureUnit.CELSIUS)
                        .add(new Quantity<>(5.0, TemperatureUnit.CELSIUS)));
    }

    // Verifies that temperature subtraction is rejected.
    @Test
    void rejectsTemperatureSubtraction() {
        assertThrows(UnsupportedOperationException.class,
                () -> new Quantity<>(20.0, TemperatureUnit.CELSIUS)
                        .subtract(new Quantity<>(5.0, TemperatureUnit.CELSIUS)));
    }

    // Verifies that temperature division is rejected.
    @Test
    void rejectsTemperatureDivision() {
        assertThrows(UnsupportedOperationException.class,
                () -> new Quantity<>(20.0, TemperatureUnit.CELSIUS)
                        .divide(new Quantity<>(5.0, TemperatureUnit.CELSIUS)));
    }

    // Verifies that arithmetic remains available for length quantities.
    @Test
    void lengthAdditionRemainsSupported() {
        Quantity<LengthUnit> total = new Quantity<>(1.0, LengthUnit.FEET)
                .add(new Quantity<>(12.0, LengthUnit.INCHES));
        assertEquals(2.0, total.getValue(), 0.0);
    }

    // Verifies that non-finite temperature measurements are rejected.
    @Test
    void rejectsNonFiniteTemperatureQuantity() {
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(Double.POSITIVE_INFINITY, TemperatureUnit.KELVIN));
    }
}
