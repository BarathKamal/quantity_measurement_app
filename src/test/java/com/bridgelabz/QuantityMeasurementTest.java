package com.bridgelabz;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class QuantityMeasurementTest {
    @Test void subtractionAndDivisionOperateAcrossUnits() {
        Quantity<LengthUnit> twoFeet = new Quantity<>(2.0, LengthUnit.FEET);
        Quantity<LengthUnit> twelveInches = new Quantity<>(12.0, LengthUnit.INCHES);
        assertEquals(1.0, twoFeet.subtract(twelveInches).getValue(), 0.001);
        assertEquals(2.0, twoFeet.divide(twelveInches), 0.001);
    }
    @Test void divisionByZeroIsRejected() {
        assertThrows(ArithmeticException.class, () -> new Quantity<>(1.0, LengthUnit.FEET).divide(new Quantity<>(0.0, LengthUnit.INCHES)));
    }
}
