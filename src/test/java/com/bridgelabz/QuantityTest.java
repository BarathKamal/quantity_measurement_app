package com.bridgelabz;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests quantity conversion and arithmetic across measurable units.
 * Covers generic length, volume, and temperature behavior.
 */
class QuantityTest {

    // Verifies that a quantity exposes its value and unit.
    @Test
    void returnsValueAndUnit() {
        Quantity<LengthUnit> quantity = new Quantity<>(2.0, LengthUnit.FEET);
        assertEquals(2.0, quantity.getValue(), 0.0);
        assertEquals(LengthUnit.FEET, quantity.getUnit());
    }

    // Verifies that conversion returns a quantity in the requested unit.
    @Test
    void convertsLengthToTargetUnit() {
        Quantity<LengthUnit> converted = new Quantity<>(1.0, LengthUnit.FEET)
                .convertTo(LengthUnit.INCHES);
        assertEquals(12.0, converted.getValue(), 0.0);
    }

    // Verifies that addition returns the sum in the first unit.
    @Test
    void addsLengthsInFirstUnit() {
        Quantity<LengthUnit> total = new Quantity<>(1.0, LengthUnit.FEET)
                .add(new Quantity<>(12.0, LengthUnit.INCHES));
        assertEquals(2.0, total.getValue(), 0.0);
        assertEquals(LengthUnit.FEET, total.getUnit());
    }

    // Verifies that subtraction can return a requested target unit.
    @Test
    void subtractsLengthsInTargetUnit() {
        Quantity<LengthUnit> result = new Quantity<>(2.0, LengthUnit.FEET)
                .subtract(new Quantity<>(12.0, LengthUnit.INCHES), LengthUnit.INCHES);
        assertEquals(12.0, result.getValue(), 0.0);
    }

    // Verifies that division returns a dimensionless cross-unit ratio.
    @Test
    void dividesAcrossUnits() {
        assertEquals(2.0,
                new Quantity<>(2.0, LengthUnit.FEET).divide(new Quantity<>(12.0, LengthUnit.INCHES)), 0.0);
    }

    // Verifies that temperature conversion uses its nonlinear scale rules.
    @Test
    void convertsTemperatureQuantity() {
        Quantity<TemperatureUnit> converted = new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT)
                .convertTo(TemperatureUnit.CELSIUS);
        assertEquals(0.0, converted.getValue(), 0.0);
    }

    // Verifies that unsupported temperature arithmetic and zero division fail.
    @Test
    void rejectsUnsupportedArithmetic() {
        assertThrows(UnsupportedOperationException.class,
                () -> new Quantity<>(20.0, TemperatureUnit.CELSIUS)
                        .add(new Quantity<>(10.0, TemperatureUnit.CELSIUS)));
        assertThrows(ArithmeticException.class,
                () -> new Quantity<>(1.0, LengthUnit.FEET).divide(new Quantity<>(0.0, LengthUnit.INCHES)));
    }
}
