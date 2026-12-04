package com.app.quantitymeasurement.quantity;

import com.app.quantitymeasurement.unit.LengthUnit;
import com.app.quantitymeasurement.unit.TemperatureUnit;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Tests unit-aware quantity conversion and arithmetic.
 * Covers cross-unit calculations and temperature capability rules.
 */
class QuantityTest {

    // Verifies that a quantity exposes its value and unit.
    @Test
    void returnsValueAndUnit() {
        Quantity<LengthUnit> quantity = new Quantity<>(1.0, LengthUnit.FEET);
        assertEquals(1.0, quantity.getValue(), 0.0);
        assertEquals(LengthUnit.FEET, quantity.getUnit());
    }

    // Verifies that conversion returns the requested unit.
    @Test
    void convertsLengthToInches() {
        Quantity<LengthUnit> converted = new Quantity<>(1.0, LengthUnit.FEET)
                .convertTo(LengthUnit.INCHES);
        assertEquals(12.0, converted.getValue(), 0.0);
    }

    // Verifies that equivalent measurements compare equal across units.
    @Test
    void comparesEquivalentLengthUnits() {
        assertEquals(new Quantity<>(1.0, LengthUnit.FEET),
                new Quantity<>(12.0, LengthUnit.INCHES));
    }

    // Verifies that addition can return its result in a target unit.
    @Test
    void addsInTargetUnit() {
        Quantity<LengthUnit> result = new Quantity<>(1.0, LengthUnit.FEET)
                .add(new Quantity<>(12.0, LengthUnit.INCHES), LengthUnit.INCHES);
        assertEquals(24.0, result.getValue(), 0.0);
    }

    // Verifies that subtraction converts unlike units before calculating.
    @Test
    void subtractsAcrossLengthUnits() {
        Quantity<LengthUnit> result = new Quantity<>(2.0, LengthUnit.FEET)
                .subtract(new Quantity<>(12.0, LengthUnit.INCHES));
        assertEquals(1.0, result.getValue(), 0.0);
    }

    // Verifies that division returns a dimensionless cross-unit ratio.
    @Test
    void dividesAcrossLengthUnits() {
        assertEquals(2.0,
                new Quantity<>(2.0, LengthUnit.FEET).divide(new Quantity<>(12.0, LengthUnit.INCHES)), 0.0);
    }

    // Verifies that temperature conversion works and arithmetic remains disabled.
    @Test
    void convertsTemperatureAndRejectsAddition() {
        assertEquals(0.0, new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT)
                .convertTo(TemperatureUnit.CELSIUS).getValue(), 0.0);
        assertThrows(UnsupportedOperationException.class,
                () -> new Quantity<>(20.0, TemperatureUnit.CELSIUS)
                        .add(new Quantity<>(10.0, TemperatureUnit.CELSIUS)));
    }
}
