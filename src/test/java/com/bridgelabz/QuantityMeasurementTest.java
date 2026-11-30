package com.bridgelabz;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class QuantityMeasurementTest {
    @Test void quantityOperationsRetainCrossUnitBehavior() {
        Quantity<LengthUnit> foot = new Quantity<>(1.0, LengthUnit.FEET);
        assertEquals(12.0, foot.convertTo(LengthUnit.INCHES).getValue(), 0.001);
        assertEquals(2.0, foot.add(new Quantity<>(12.0, LengthUnit.INCHES)).getValue(), 0.001);
        assertEquals(1.0, new Quantity<>(2.0, LengthUnit.FEET).subtract(new Quantity<>(12.0, LengthUnit.INCHES)).getValue(), 0.001);
        assertEquals(2.0, new Quantity<>(2.0, LengthUnit.FEET).divide(new Quantity<>(12.0, LengthUnit.INCHES)), 0.001);
    }
    @Test void temperatureIsConvertibleButNotArithmetic() {
        assertEquals(0.0, TemperatureUnit.FAHRENHEIT.convertTo(32.0, TemperatureUnit.CELSIUS), 0.001);
        assertThrows(UnsupportedOperationException.class, () -> new Quantity<>(20.0, TemperatureUnit.CELSIUS).add(new Quantity<>(5.0, TemperatureUnit.CELSIUS)));
    }
}
