package com.bridgelabz;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementTest {
    @Test void equalityNormalizesDifferentLengthUnits() {
        assertEquals(new Length(3.0, Length.LengthUnit.FEET), new Length(1.0, Length.LengthUnit.YARDS));
    }
    @Test void conversionPreservesPhysicalLength() {
        assertEquals(12.0, Length.convert(1.0, Length.LengthUnit.FEET, Length.LengthUnit.INCHES), 0.001);
        assertEquals(new Length(24.0, Length.LengthUnit.INCHES), new Length(2.0, Length.LengthUnit.FEET).convertTo(Length.LengthUnit.INCHES));
    }
    @Test void additionCombinesDifferentUnits() {
        Length result = new Length(1.0, Length.LengthUnit.FEET).add(new Length(12.0, Length.LengthUnit.INCHES));
        assertEquals(new Length(2.0, Length.LengthUnit.FEET), result);
    }
    @Test void additionCanReturnSpecifiedTargetUnit() {
        Length result = new Length(1.0, Length.LengthUnit.FEET).add(new Length(12.0, Length.LengthUnit.INCHES), Length.LengthUnit.INCHES);
        assertEquals(new Length(24.0, Length.LengthUnit.INCHES), result);
    }
}
