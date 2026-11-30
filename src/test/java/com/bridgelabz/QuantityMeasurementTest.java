package com.bridgelabz;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class QuantityMeasurementTest {
    @Test void comparesEquivalentValuesAcrossSupportedUnits() {
        assertEquals(new Length(3.0, Length.LengthUnit.FEET), new Length(1.0, Length.LengthUnit.YARDS));
        assertEquals(new Length(3.0, Length.LengthUnit.FEET), new Length(1.0, Length.LengthUnit.YARDS));
    }
    @Test void extendedUnitsExposeTheirExpectedFactors() {
        assertEquals(36.0, Length.LengthUnit.YARDS.getConversionFactor(), 0.0);
        assertEquals(0.393701, Length.LengthUnit.CENTIMETERS.getConversionFactor(), 0.000001);
    }
    @Test void rejectsUnequalPhysicalLengths() {
        assertNotEquals(new Length(1.0, Length.LengthUnit.FEET), new Length(12.1, Length.LengthUnit.INCHES));
    }
}
