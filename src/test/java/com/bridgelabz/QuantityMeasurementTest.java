package com.bridgelabz;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class QuantityMeasurementTest {
    @Test void convertsBetweenEverySupportedLengthUnit() {
        assertEquals(12.0, Length.convert(1.0, Length.LengthUnit.FEET, Length.LengthUnit.INCHES), 0.001);
        assertEquals(new Length(24.0, Length.LengthUnit.INCHES), new Length(2.0, Length.LengthUnit.FEET).convertTo(Length.LengthUnit.INCHES));
    }
    @Test void rejectsInvalidConversionInputs() {
        assertThrows(IllegalArgumentException.class, () -> Length.convert(Double.NaN, Length.LengthUnit.FEET, Length.LengthUnit.INCHES));
    }
}
