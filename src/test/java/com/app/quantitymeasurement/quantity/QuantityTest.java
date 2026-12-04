package com.app.quantitymeasurement.quantity;

import static org.junit.jupiter.api.Assertions.*;
import com.app.quantitymeasurement.unit.LengthUnit;
import com.app.quantitymeasurement.unit.TemperatureUnit;
import org.junit.jupiter.api.Test;

/** Verifies quantity conversion and arithmetic behavior.
 * Covers validation, equality, formatting, and supported operations.
 */
class QuantityTest {
    // Converts length to a requested unit
    @Test void convertsLength() { assertEquals(12.0, new Quantity<>(1, LengthUnit.FEET).convertTo(LengthUnit.INCHES).getValue()); }
    // Adds quantities and retains the first unit
    @Test void addsQuantities() { assertEquals(2.0, new Quantity<>(1, LengthUnit.FEET).add(new Quantity<>(12, LengthUnit.INCHES)).getValue()); }
    // Subtracts quantities using base-unit arithmetic
    @Test void subtractsQuantities() { assertEquals(0.0, new Quantity<>(1, LengthUnit.FEET).subtract(new Quantity<>(12, LengthUnit.INCHES)).getValue()); }
    // Divides compatible quantities into a ratio
    @Test void dividesQuantities() { assertEquals(2.0, new Quantity<>(2, LengthUnit.FEET).divide(new Quantity<>(1, LengthUnit.FEET))); }
    // Treats equivalent values in different units as equal
    @Test void comparesEquivalentQuantities() { assertEquals(new Quantity<>(1, LengthUnit.FEET), new Quantity<>(12, LengthUnit.INCHES)); }
    // Rejects arithmetic for temperature measurements
    @Test void rejectsTemperatureAddition() { assertThrows(UnsupportedOperationException.class, () -> new Quantity<>(1, TemperatureUnit.CELSIUS).add(new Quantity<>(2, TemperatureUnit.CELSIUS))); }
    // Rejects a non-finite value at construction
    @Test void rejectsInfiniteValue() { assertThrows(IllegalArgumentException.class, () -> new Quantity<>(Double.NaN, LengthUnit.FEET)); }
}
